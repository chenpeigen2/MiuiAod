package com.miui.keyguard.editor.track;

import com.xiaomi.onetrack.api.am;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;

/* compiled from: TrackConstants.kt */
@Metadata
/* loaded from: classes2.dex */
public final class TrackValues {
    public static final Map ENTER_EDITOR_MAP;
    public static final TrackValues INSTANCE = new TrackValues();

    static {
        Map createMapBuilder = MapsKt.createMapBuilder();
        createMapBuilder.put("homepage", "个性化设置_主页");
        createMapBuilder.put("my_match", "个性化设置_我的搭配");
        createMapBuilder.put("wallpaper", "个性化设置_壁纸");
        createMapBuilder.put(am.s, "个性化设置_负一卡");
        createMapBuilder.put("desktop", "桌面设置");
        createMapBuilder.put("fileexplorer", "文件管理");
        createMapBuilder.put("lock_negative_one", "十字楼_负一卡");
        createMapBuilder.put("cross_match", "十字楼_我的搭配");
        createMapBuilder.put("cross_recommend", "十字楼_推荐层");
        createMapBuilder.put("store", "主题商店");
        createMapBuilder.put("gallery", "相册");
        createMapBuilder.put("dynamic", "动态壁纸");
        ENTER_EDITOR_MAP = MapsKt.build(createMapBuilder);
    }

    public final Map getENTER_EDITOR_MAP() {
        return ENTER_EDITOR_MAP;
    }
}
