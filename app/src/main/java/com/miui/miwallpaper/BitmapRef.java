package com.miui.miwallpaper;

import android.graphics.Bitmap;
import java.util.concurrent.atomic.AtomicInteger;

/* loaded from: classes2.dex */
public class BitmapRef {
    public Bitmap mBitmap = null;
    public final AtomicInteger mCount = new AtomicInteger(0);

    public String toString() {
        return "BitmapRef{" + this.mBitmap + ", " + this.mCount + '}';
    }
}
