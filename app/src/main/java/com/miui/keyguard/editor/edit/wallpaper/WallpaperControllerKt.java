package com.miui.keyguard.editor.edit.wallpaper;

import java.util.HashSet;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import kotlin.jvm.functions.Function0;

/* compiled from: WallpaperController.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WallpaperControllerKt {
    public static final Lazy APPLY_WITH_CLOCK_STYLE_TEMPLATE$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.edit.wallpaper.WallpaperControllerKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            HashSet APPLY_WITH_CLOCK_STYLE_TEMPLATE_delegate$lambda$0;
            APPLY_WITH_CLOCK_STYLE_TEMPLATE_delegate$lambda$0 = WallpaperControllerKt.APPLY_WITH_CLOCK_STYLE_TEMPLATE_delegate$lambda$0();
            return APPLY_WITH_CLOCK_STYLE_TEMPLATE_delegate$lambda$0;
        }
    });

    public static final HashSet getAPPLY_WITH_CLOCK_STYLE_TEMPLATE() {
        return (HashSet) APPLY_WITH_CLOCK_STYLE_TEMPLATE$delegate.getValue();
    }

    public static final HashSet APPLY_WITH_CLOCK_STYLE_TEMPLATE_delegate$lambda$0() {
        return SetsKt.hashSetOf("magazine_a", "eastern_a", "eastern_b", "eastern_c");
    }
}
