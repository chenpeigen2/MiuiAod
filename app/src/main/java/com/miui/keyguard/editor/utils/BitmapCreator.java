package com.miui.keyguard.editor.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.ColorSpace;
import android.graphics.Matrix;
import android.util.Log;
import com.miui.maml.folme.AnimatedProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapCreator.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BitmapCreator {
    public static final BitmapCreator INSTANCE = new BitmapCreator();

    public final Bitmap createBitmap(Bitmap source, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Bitmap.createBitmap(source, i, i2, i3, i4);
    }

    public final Bitmap createBitmap(Bitmap source, int i, int i2, int i3, int i4, Matrix matrix, boolean z) {
        Intrinsics.checkNotNullParameter(source, "source");
        return Bitmap.createBitmap(source, i, i2, i3, i4, matrix, z);
    }

    public static /* synthetic */ Bitmap createBitmap$default(BitmapCreator bitmapCreator, int i, int i2, Bitmap.Config config, boolean z, boolean z2, int i3, Object obj) {
        if ((i3 & 8) != 0) {
            z = WideColorGamutManager.INSTANCE.supportWideColor();
        }
        boolean z3 = z;
        if ((i3 & 16) != 0) {
            z2 = false;
        }
        return bitmapCreator.createBitmap(i, i2, config, z3, z2);
    }

    public final Bitmap createBitmap(int i, int i2, Bitmap.Config config, boolean z, boolean z2) {
        Bitmap createBitmap;
        Intrinsics.checkNotNullParameter(config, "config");
        Log.d("BitmapCreator", "createBitmap: useBt2020=" + z2 + ", setWideGamut=" + z);
        if (z2) {
            createBitmap = Bitmap.createBitmap(i, i2, config, true, ColorSpace.get(ColorSpace.Named.BT2020));
        } else if (z) {
            createBitmap = Bitmap.createBitmap(i, i2, config, true, ColorSpace.get(ColorSpace.Named.DISPLAY_P3));
        } else {
            createBitmap = Bitmap.createBitmap(i, i2, config);
        }
        Log.d("BitmapCreator", "createBitmap: colorSpace=" + (createBitmap != null ? createBitmap.getColorSpace() : null));
        Intrinsics.checkNotNull(createBitmap);
        return createBitmap;
    }

    public static /* synthetic */ Bitmap decodeFile$default(BitmapCreator bitmapCreator, String str, BitmapFactory.Options options, int i, Object obj) {
        if ((i & 2) != 0) {
            options = null;
        }
        return bitmapCreator.decodeFile(str, options);
    }

    public final Bitmap decodeFile(String str, BitmapFactory.Options options) {
        if (options != null) {
            WideColorGamutManager.INSTANCE.trySetPreferredColorSpace(str, options);
        }
        Bitmap decodeFile = BitmapFactory.decodeFile(str, options);
        Log.d("BitmapCreator", "decodeFile: config=" + (decodeFile != null ? decodeFile.getConfig() : null) + ", colorSpace=" + (decodeFile != null ? decodeFile.getColorSpace() : null) + ", filePath=" + str);
        return ensureSoftwareBitmap(decodeFile);
    }

    public final Bitmap ensureSoftwareBitmap(Bitmap bitmap) {
        Bitmap.Config config;
        if (bitmap == null) {
            return null;
        }
        Bitmap.Config config2 = bitmap.getConfig();
        if (config2 != null && config2 != (config = Bitmap.Config.ARGB_8888) && config2 != Bitmap.Config.RGB_565) {
            Log.d("BitmapCreator", "ensureSoftwareBitmap: converting " + config2 + " bitmap to ARGB_8888, size=" + bitmap.getWidth() + AnimatedProperty.PROPERTY_NAME_X + bitmap.getHeight());
            Bitmap copy = bitmap.copy(config, true);
            if (copy != null) {
                bitmap.recycle();
                return copy;
            }
            Log.e("BitmapCreator", "ensureSoftwareBitmap: copy failed, fallback to " + config2 + " bitmap");
        }
        return bitmap;
    }
}
