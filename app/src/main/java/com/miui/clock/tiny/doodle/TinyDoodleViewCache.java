package com.miui.clock.tiny.doodle;

import android.graphics.drawable.Drawable;
import kotlin.Metadata;

/* compiled from: TinyDoodleViewCache.kt */
@Metadata
/* loaded from: classes.dex */
public final class TinyDoodleViewCache {
    public Drawable bgDrawable0;
    public Drawable bgDrawable2;
    public Drawable filament0;
    public Drawable filament2;
    public boolean isInit;
    public Drawable textBgCn0;
    public Drawable textBgCn2;
    public Drawable textBgEn0;
    public Drawable textBgEn2;

    public final boolean isInit() {
        return this.isInit;
    }

    public final Drawable getBgDrawable(int i) {
        if (i != 2) {
            return this.bgDrawable0;
        }
        return this.bgDrawable2;
    }

    public final Drawable getTextBg(int i, int i2) {
        if (i2 == 1) {
            if (i != 2) {
                return this.textBgCn0;
            }
            return this.textBgCn2;
        }
        if (i != 2) {
            return this.textBgEn0;
        }
        return this.textBgEn2;
    }

    public final Drawable getFilament(int i) {
        if (i != 2) {
            return this.filament0;
        }
        return this.filament2;
    }
}
