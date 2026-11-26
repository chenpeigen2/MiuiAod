/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.graphics.Bitmap
 *  android.graphics.Paint
 *  android.util.AttributeSet
 */
package com.miui.clock.tiny.pets;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.util.AttributeSet;
import com.miui.clock.tiny.pets.PagViewBase;

public class ChargePagView
extends PagViewBase {
    public boolean backgroundAlignLeft;
    public volatile Bitmap backgroundBitmap;
    public final Paint paint;
    public int peatCount = -1;
    public int peatFrame;

    public ChargePagView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        boolean bl = false;
        this.peatFrame = 0;
        this.backgroundBitmap = null;
        this.paint = new Paint();
        this.backgroundAlignLeft = false;
        if (this.mRotation == 0) {
            bl = true;
        }
        this.backgroundAlignLeft = bl;
    }
}

