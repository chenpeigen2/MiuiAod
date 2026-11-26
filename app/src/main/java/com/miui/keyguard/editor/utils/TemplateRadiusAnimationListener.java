package com.miui.keyguard.editor.utils;

import android.view.View;
import android.view.ViewOutlineProvider;
import com.miui.keyguard.editor.view.RoundOutlineProvider;
import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import miuix.animation.internal.AnimInfo;
import miuix.animation.listener.TransitionListener;
import miuix.animation.listener.UpdateInfo;

/* compiled from: Animator.kt */
@Metadata
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class TemplateRadiusAnimationListener extends TransitionListener {
    public final float[] radii;
    public final float radius;
    public final boolean revert;
    public final View view;
    public final String viewProperty;

    public TemplateRadiusAnimationListener(View view, float f, boolean z, String viewProperty) {
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(viewProperty, "viewProperty");
        this.view = view;
        this.radius = f;
        this.revert = z;
        this.viewProperty = viewProperty;
        this.radii = DeviceUtil.INSTANCE.screenRadii(view);
    }

    @Override // miuix.animation.listener.TransitionListener
    public void onUpdate(Object obj, Collection collection) {
        Object obj2;
        AnimInfo animInfo = null;
        if (collection != null) {
            Iterator it = collection.iterator();
            while (true) {
                if (!it.hasNext()) {
                    obj2 = null;
                    break;
                } else {
                    obj2 = it.next();
                    if (Intrinsics.areEqual(((UpdateInfo) obj2).property.getName(), this.viewProperty)) {
                        break;
                    }
                }
            }
            UpdateInfo updateInfo = (UpdateInfo) obj2;
            if (updateInfo != null) {
                animInfo = updateInfo.animInfo;
            }
        }
        if (animInfo != null) {
            updateViewCornerRadius(animInfo.value, animInfo.startValue, animInfo.targetValue);
        }
    }

    public final void updateViewCornerRadius(double d, double d2, double d3) {
        boolean z = true;
        if (!this.view.getClipToOutline()) {
            this.view.setClipToOutline(true);
        }
        ViewOutlineProvider outlineProvider = this.view.getOutlineProvider();
        if (!(outlineProvider instanceof RoundOutlineProvider)) {
            outlineProvider = new RoundOutlineProvider(cornerRadius(d, d2, d3));
            z = false;
        }
        ((RoundOutlineProvider) outlineProvider).setRadii(cornerRadius(d, d2, d3));
        if (z) {
            this.view.invalidateOutline();
        } else {
            this.view.setOutlineProvider(outlineProvider);
        }
    }

    public final float[] cornerRadius(double d, double d2, double d3) {
        if (d2 == d3) {
            return this.radii;
        }
        int length = this.radii.length;
        float[] fArr = new float[length];
        for (int i = 0; i < length; i++) {
            boolean z = this.revert;
            fArr[i] = (z ? this.radii[i] : this.radius) + ((float) ((Math.abs(d - d2) / Math.abs(d2 - d3)) * ((z ? this.radius : this.radii[i] ) - (z ? this.radii[i] : this.radius))));
        }
        return fArr;
    }
}
