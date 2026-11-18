"""最小可用的二进制 Android XML(AXML) 解析器。

只做比对需要的事：还原元素树、命名空间、属性名与属性值，并把
TYPE_REFERENCE 的数值 ID 交给调用方翻译成 type/name。

不依赖 aapt2，因此可以毫秒级解析几千个文件；aapt2 dump xmltree 每个文件
要起一次 JVM，5,567 个文件要跑十几分钟。
"""

import struct

RES_STRING_POOL_TYPE = 0x0001
RES_XML_TYPE = 0x0003
RES_XML_START_NAMESPACE_TYPE = 0x0100
RES_XML_END_NAMESPACE_TYPE = 0x0101
RES_XML_START_ELEMENT_TYPE = 0x0102
RES_XML_END_ELEMENT_TYPE = 0x0103
RES_XML_CDATA_TYPE = 0x0104

TYPE_REFERENCE = 0x01
TYPE_ATTRIBUTE = 0x02
TYPE_STRING = 0x03
TYPE_FLOAT = 0x04
TYPE_DIMENSION = 0x05
TYPE_FRACTION = 0x06
TYPE_INT_DEC = 0x10
TYPE_INT_HEX = 0x11
TYPE_INT_BOOLEAN = 0x12


def read_string_pool(data, start):
    header_size, _size = struct.unpack_from("<HI", data, start + 2)
    count, _style_count, flags, strings_start, _styles_start = struct.unpack_from(
        "<IIIII", data, start + 8
    )
    utf8 = bool(flags & 0x100)
    offsets = [
        struct.unpack_from("<I", data, start + header_size + i * 4)[0] for i in range(count)
    ]
    out = []
    for offset in offsets:
        pos = start + strings_start + offset
        if utf8:
            # 两个 varint：UTF-16 长度、UTF-8 字节长度
            for _ in range(2):
                while data[pos] & 0x80:
                    pos += 1
                pos += 1
            end = data.index(b"\x00", pos)
            out.append(data[pos:end].decode("utf-8", "replace"))
        else:
            length = struct.unpack_from("<H", data, pos)[0]
            pos += 2
            if length & 0x8000:
                low = length & 0x7FFF
                high = struct.unpack_from("<H", data, pos)[0]
                pos += 2
                length = (high << 16) | low
            out.append(data[pos : pos + length * 2].decode("utf-16-le", "replace"))
    return out


def typed_value(data_type, value, strings, resolve_ref):
    if data_type == TYPE_STRING:
        if 0 <= value < len(strings):
            return '"' + strings[value] + '"'
        return f'"<bad string {value}>"'
    if data_type == TYPE_REFERENCE:
        if value == 0:
            return "@null"
        return resolve_ref(value)
    if data_type == TYPE_ATTRIBUTE:
        return f"?0x{value:08x}"
    if data_type == TYPE_FLOAT:
        return f"float:{struct.unpack('<f', struct.pack('<I', value))[0]!r}"
    if data_type == TYPE_DIMENSION:
        return f"dim:0x{value:08x}"
    if data_type == TYPE_FRACTION:
        return f"frac:0x{value:08x}"
    if data_type == TYPE_INT_BOOLEAN:
        return "true" if value else "false"
    # 同一个字面量在原包里可能被编成 INT_DEC，重建后被编成 INT_HEX（或反之），
    # 语义完全相同，因此统一按十进制数值输出。
    if data_type in (TYPE_INT_HEX, TYPE_INT_DEC):
        return str(struct.unpack("<i", struct.pack("<I", value))[0])
    if 0x1C <= data_type <= 0x1F:
        return f"argb:0x{value:08x}"
    return f"t{data_type:02x}:0x{value:08x}"


def parse(data, resolve_ref=lambda rid: f"@0x{rid:08x}"):
    """返回按文档顺序展开的行列表，每行描述一个元素、属性或文本节点。"""
    chunk_type, header_size, total = struct.unpack_from("<HHI", data, 0)
    if chunk_type != RES_XML_TYPE:
        raise ValueError("not an AXML file")
    strings = []
    lines = []
    depth = 0
    offset = header_size
    while offset + 8 <= total:
        ctype, _chdr, csize = struct.unpack_from("<HHI", data, offset)
        if csize < 8:
            break
        if ctype == RES_STRING_POOL_TYPE:
            strings = read_string_pool(data, offset)
        elif ctype == RES_XML_START_NAMESPACE_TYPE:
            prefix = strings[struct.unpack_from("<I", data, offset + 16)[0]]
            uri = strings[struct.unpack_from("<I", data, offset + 20)[0]]
            lines.append(f"{'  ' * depth}N: {prefix}={uri}")
        elif ctype == RES_XML_END_NAMESPACE_TYPE:
            pass
        elif ctype == RES_XML_START_ELEMENT_TYPE:
            ns_index, name_index = struct.unpack_from("<II", data, offset + 16)
            attr_start, attr_size, attr_count = struct.unpack_from("<HHH", data, offset + 24)
            name = strings[name_index] if name_index < len(strings) else f"<bad {name_index}>"
            prefix = ""
            if ns_index != 0xFFFFFFFF and ns_index < len(strings):
                prefix = strings[ns_index] + ":"
            lines.append(f"{'  ' * depth}E: {prefix}{name}")
            attrs = []
            base = offset + 16 + attr_start
            for i in range(attr_count):
                pos = base + i * attr_size
                # ResXMLTree_attribute: ns(4) name(4) rawValue(4)
                #   typedValue{ size(2) res0(1) dataType(1) data(4) }
                ans, aname, _raw, _vsize, _res0, dtype, dvalue = struct.unpack_from(
                    "<IIIHBBI", data, pos
                )
                aname_s = strings[aname] if aname < len(strings) else f"<bad {aname}>"
                ans_s = strings[ans] + ":" if ans != 0xFFFFFFFF and ans < len(strings) else ""
                value = typed_value(dtype, dvalue, strings, resolve_ref)
                attrs.append(f"{'  ' * (depth + 1)}A: {ans_s}{aname_s}={value}")
            lines.extend(sorted(attrs))
            depth += 1
        elif ctype == RES_XML_END_ELEMENT_TYPE:
            depth = max(0, depth - 1)
        elif ctype == RES_XML_CDATA_TYPE:
            index = struct.unpack_from("<I", data, offset + 16)[0]
            if index < len(strings):
                lines.append(f"{'  ' * depth}C: {strings[index]}")
        offset += csize
    return lines
