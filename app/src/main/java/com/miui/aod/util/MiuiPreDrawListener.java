package com.miui.aod.util;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.RequiresApi;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: ViewUtils.kt */
@RequiresApi
@Metadata
/* loaded from: classes.dex */
public final class MiuiPreDrawListener implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
    public static final Companion Companion = new Companion(null);
    public final Function1 onPreDraw;
    public final View view;
    public ViewTreeObserver viewTreeObserver;

    public /* synthetic */ MiuiPreDrawListener(View view, Function1 function1, DefaultConstructorMarker defaultConstructorMarker) {
        this(view, function1);
    }

    public MiuiPreDrawListener(View view, Function1 function1) {
        this.view = view;
        this.onPreDraw = function1;
        this.viewTreeObserver = view.getViewTreeObserver();
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        return ((Boolean) this.onPreDraw.invoke(this)).booleanValue();
    }

    public final void removeListener() {
        if (this.viewTreeObserver.isAlive()) {
            this.viewTreeObserver.removeOnPreDrawListener(this);
        } else {
            this.view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.view.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        this.viewTreeObserver = v.getViewTreeObserver();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        removeListener();
    }

    /* compiled from: ViewUtils.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final MiuiPreDrawListener add(View view, Function1 onPreDraw) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(onPreDraw, "onPreDraw");
            MiuiPreDrawListener miuiPreDrawListener = new MiuiPreDrawListener(view, onPreDraw, null);
            view.getViewTreeObserver().addOnPreDrawListener(miuiPreDrawListener);
            view.addOnAttachStateChangeListener(miuiPreDrawListener);
            return miuiPreDrawListener;
        }
    }
}
