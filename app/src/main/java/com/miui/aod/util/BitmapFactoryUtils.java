package com.miui.aod.util;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.gifdecoder.GifDecoder;
import com.bumptech.glide.load.resource.gif.GifDrawable;
import java.io.FileOutputStream;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BitmapFactoryUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class BitmapFactoryUtils {
    public static final BitmapFactoryUtils INSTANCE = new BitmapFactoryUtils();

    public final int getGifDuration(GifDrawable gifDrawable) {
        Object fieldFromSuperClass;
        Intrinsics.checkNotNullParameter(gifDrawable, "gifDrawable");
        Drawable.ConstantState constantState = gifDrawable.getConstantState();
        if (constantState != null && (fieldFromSuperClass = ReflectUtil.getFieldFromSuperClass(constantState, "frameLoader")) != null) {
            Object fieldFromSuperClass2 = ReflectUtil.getFieldFromSuperClass(fieldFromSuperClass, "gifDecoder");
            if (fieldFromSuperClass2 instanceof GifDecoder) {
                int frameCount = gifDrawable.getFrameCount();
                int i = 0;
                for (int i2 = 0; i2 < frameCount; i2++) {
                    i += ((GifDecoder) fieldFromSuperClass2).getDelay(i2);
                }
                return i;
            }
        }
        return 0;
    }

    @lombok.SneakyThrows
    public final boolean saveToFile(Bitmap bitmap, String str, boolean z) {
        if (bitmap == null) {
            return false;
        }
        FileOutputStream fileOutputStream = new FileOutputStream(str);
        try {
            boolean compress = bitmap.compress(z ? Bitmap.CompressFormat.PNG : Bitmap.CompressFormat.JPEG, 100, fileOutputStream);
            CloseableKt.closeFinally(fileOutputStream, null);
            return compress;
        } finally {
        }
    }
}
