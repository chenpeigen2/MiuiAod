package com.miui.aod.util;

import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import androidx.core.content.res.ResourcesCompat;
import com.bumptech.glide.Glide;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.request.target.CustomTarget;
import com.bumptech.glide.request.transition.Transition;
import com.miui.aod.Utils;
import com.miui.aod.resource.DrawableCache;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ImageUtils.kt */
@Metadata
/* loaded from: classes.dex */
public final class ImageUtils {
    public static final boolean DEBUG = false;
    public static final ImageUtils INSTANCE = new ImageUtils();

    public static final void loadAsBackground(View view, int i, int i2) {
        loadAsBackground(view, i, true, i2);
    }

    public static final void loadAsBackground(final View view, int i, boolean z, int i2) {
        if (view != null) {
            loadDrawable(view, i, z, i2, new CustomTarget<Drawable>() { // from class: com.miui.aod.util.ImageUtils$loadAsBackground$1$1
                @Override // com.bumptech.glide.request.target.CustomTarget, com.bumptech.glide.request.target.Target
                public void onLoadStarted(Drawable drawable) {
                    view.setBackground(null);
                }

                @Override // com.bumptech.glide.request.target.Target
                public void onResourceReady(Object resource, Transition transition) {
                    Drawable drawable = (Drawable) resource;
                    Intrinsics.checkNotNullParameter(drawable, "resource");
                    view.setBackground(drawable);
                }

                @Override // com.bumptech.glide.request.target.Target
                public void onLoadCleared(Drawable drawable) {
                    view.setBackground(null);
                }
            });
        }
    }

    public static final void loadDrawable(View view, int i, boolean z, int i2, CustomTarget callBack) {
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        if (view == null) {
            return;
        }
        try {
            if (Utils.isAodProcess()) {
                Intrinsics.checkNotNull(Glide.with(view.getContext()).load(Integer.valueOf(i)).into(callBack));
            } else {
                INSTANCE.loadDrawableFallBack(view, i, z, i2, callBack);
            }
        } catch (Exception e) {
            Log.e("ImageUtils", "loadDrawable error for " + view, e);
            INSTANCE.loadDrawableFallBack(view, i, z, i2, callBack);
        }
    }

    public final void loadDrawableFallBack(View view, int i, boolean z, int i2, CustomTarget customTarget) {
        Drawable drawable;
        if (view != null) {
            customTarget.onLoadStarted(null);
            try {
                if (z) {
                    drawable = DrawableCache.getInstance(view.getContext()).getDrawable(i, i2);
                } else {
                    drawable = ResourcesCompat.getDrawable(view.getContext().getResources(), i, null);
                }
                if (drawable != null) {
                    customTarget.onResourceReady(drawable, null);
                } else {
                    customTarget.onLoadFailed(null);
                }
            } catch (Exception e) {
                Log.e("ImageUtils", "loadDrawableFallBack error for " + view, e);
                customTarget.onLoadFailed(null);
            }
        }
    }

    public static final void loadIntoImage(ImageView imageView, int i) {
        loadIntoImage(imageView, i, -1, -1, true, 1);
    }

    public static final void loadIntoImage(ImageView imageView, int i, int i2) {
        loadIntoImage(imageView, i, -1, -1, true, i2);
    }

    public static final void loadIntoImage(ImageView imageView, int i, int i2, int i3, boolean z, int i4) {
        if (imageView != null) {
            if (i == 0) {
                if (DEBUG) {
                    Log.w("ImageUtils", "loadImage error for " + imageView + ", resId is 0");
                }
                imageView.setImageDrawable(null);
                return;
            }
            try {
                if (Utils.isAodProcess()) {
                    Intrinsics.checkNotNull(((RequestBuilder) Glide.with(imageView.getContext()).load(Integer.valueOf(i)).override(i2, i3)).into(imageView));
                } else {
                    INSTANCE.loadIntoImageFallBack(imageView, i, z, i4);
                }
            } catch (Exception e) {
                Log.e("ImageUtils", "loadImage error for " + imageView, e);
                INSTANCE.loadIntoImageFallBack(imageView, i, z, i4);
            }
        }
    }

    public final void loadIntoImageFallBack(ImageView imageView, int i, boolean z, int i2) {
        Drawable drawable;
        if (imageView != null) {
            try {
                if (z) {
                    drawable = DrawableCache.getInstance(imageView.getContext()).getDrawable(i, i2);
                } else {
                    drawable = ResourcesCompat.getDrawable(imageView.getContext().getResources(), i, null);
                }
                imageView.setImageDrawable(drawable);
            } catch (Exception e) {
                Log.e("ImageUtils", "loadIntoImageFallBack error for " + imageView, e);
                imageView.setImageDrawable(null);
            }
        }
    }
}
