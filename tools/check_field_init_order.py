#!/usr/bin/env python3
"""检查 jadx 常见错误：把构造器内的赋值提升成字段初始化器。

Java 里 `field = expr` 的初始化器会在 `super()` 之后、构造器语句体之前执行。
jadx 有时把 smali 构造器里"晚于某个赋值"的语句提到字段初始化器，于是运行期
顺序被改变——典型症状是字段初始化器调用了 `getWritableDatabase()` 这类依赖
`this.context` 的方法，而 `context` 还没赋值，触发 NullPointerException。

判定规则（两层过滤，避免误报）：
  1. 只看类体第一层（花括号深度为 1）的字段初始化器，排除方法内的局部变量；
  2. 初始化器调用的无参 `getXxx()` 必须是本类方法，且该方法读取了构造器里
     才赋值的字段。这种情况下初始化器一定早于赋值执行，属于顺序错误。

用法：
    python tools/check_field_init_order.py app/src/main/java
"""

import argparse
import re
import sys
from pathlib import Path

FIELD_INIT = re.compile(
    r"(?:public|private|protected|static|final|volatile|transient|\s)*"
    r"[A-Za-z_$][\w$<>\[\], ?.]*\s+([A-Za-z_$][\w$]*)\s*=\s*(.+?);"
)
CTOR = re.compile(
    r"(?:public|private|protected)\s+([A-Za-z_$][\w$]*)\s*\(([^)]*)\)\s*(?:throws [\w, .]+)?\{"
)
GETTER_CALL = re.compile(r"\b(get[A-Z][A-Za-z0-9_$]*)\s*\(\s*\)")
GETTER_DEF = re.compile(
    r"(?:public|private|protected)\s+[\w$<>\[\], ?.]+\s+(get[A-Z][A-Za-z0-9_$]*)\s*\(\s*\)\s*\{"
)


def strip_comments(text):
    text = re.sub(r"/\*.*?\*/", "", text, flags=re.DOTALL)
    return re.sub(r"//[^\n]*", "", text)


def depth_map(text):
    """返回每个字符位置的花括号深度（已忽略字符串与字符字面量）。"""
    depth = [0] * (len(text) + 1)
    level = 0
    i = 0
    while i < len(text):
        ch = text[i]
        if ch == '"' or ch == "'":
            quote = ch
            i += 1
            while i < len(text):
                if text[i] == "\\":
                    i += 2
                    continue
                if text[i] == quote:
                    break
                i += 1
            depth[i] = level
        elif ch == "{":
            level += 1
        elif ch == "}":
            level -= 1
        depth[i] = level
        i += 1
    return depth


def method_body(text, match):
    """从方法签名后的 `{` 起，返回配对花括号内的文本。"""
    start = match.end() - 1
    level = 0
    for i in range(start, len(text)):
        if text[i] == "{":
            level += 1
        elif text[i] == "}":
            level -= 1
            if level == 0:
                return text[start + 1 : i]
    return ""


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("root")
    args = parser.parse_args()

    findings = []
    for path in Path(args.root).rglob("*.java"):
        text = strip_comments(path.read_text(encoding="utf-8", errors="replace"))
        depth = depth_map(text)
        ctor = CTOR.search(text)
        if not ctor:
            continue
        params = {p.split()[-1].lstrip(".") for p in ctor.group(2).split(",") if p.strip()}
        ctor_body = method_body(text, ctor)
        # `this.x = ...` 一定是字段赋值（即使参数同名）；裸 `x = ...` 才需要排除参数。
        assigned = set(re.findall(r"\bthis\.([A-Za-z_$][\w$]*)\s*=", ctor_body))
        assigned |= {
            name
            for name in re.findall(r"(?<![\w$.])([A-Za-z_$][\w$]*)\s*=", ctor_body)
            if name not in params
        }
        if not assigned:
            continue

        # 本类 getter -> 它读取的字段
        getters = {}
        for g in GETTER_DEF.finditer(text):
            body = method_body(text, g)
            fields = set()
            for ref in re.finditer(r"\bthis\.([A-Za-z_$][\w$]*)", body):
                fields.add(ref.group(1))
            if not fields:
                for ref in re.finditer(r"(?<![\w$.])([a-z][\w$]*)\b(?!\s*\()", body):
                    fields.add(ref.group(1))
            getters[g.group(1)] = fields

        for match in FIELD_INIT.finditer(text):
            # 字段初始化器位于类体第一层；行首缩进为 4 个空格的才算字段，
            # 方法体内的语句深度同样是 1，所以额外要求声明出现在构造器之前。
            if depth[match.start()] != 1 or match.start() > ctor.start():
                continue
            field, expr = match.group(1), match.group(2)
            if field in params:
                continue
            for call in GETTER_CALL.findall(expr):
                if call not in getters:
                    continue
                dependency = getters[call] & assigned
                if dependency:
                    findings.append(
                        (
                            path,
                            field,
                            expr.strip(),
                            f"{call}() reads {','.join(sorted(dependency))}, "
                            f"assigned only in the constructor body",
                        )
                    )
                    break

    for path, field, expr, why in findings:
        rel = path.relative_to(Path(args.root).parent.parent.parent.parent)
        print(f"{rel}: field `{field}` = {expr}")
        print(f"    -> {why}")

    print(f"\nchecked files: {len(list(Path(args.root).rglob('*.java')))}")
    print(f"suspicious   : {len(findings)}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
