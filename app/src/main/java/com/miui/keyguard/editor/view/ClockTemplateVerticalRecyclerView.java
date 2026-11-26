package com.miui.keyguard.editor.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import miuix.recyclerview.widget.RecyclerView;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* compiled from: ClockTemplateVerticalRecyclerView.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ClockTemplateVerticalRecyclerView extends RecyclerView {
    public float initialX;
    public float initialY;
    public boolean settlingOnDown;
    public final int touchSlop;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClockTemplateVerticalRecyclerView(@NotNull Context context) {
        this(context, null, 0, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClockTemplateVerticalRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, null);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public /* synthetic */ ClockTemplateVerticalRecyclerView(Context context, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public ClockTemplateVerticalRecyclerView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.touchSlop = ViewConfiguration.get(context).getScaledTouchSlop();
    }

    /* JADX WARN: Code restructure failed: missing block: B:6:0x0013, code lost:
    
        if (r0 != 3) goto L29;
     */
    @Override // androidx.recyclerview.widget.SpringRecyclerView, androidx.recyclerview.widget.RemixRecyclerView, androidx.recyclerview.widget.RecyclerView, android.view.ViewGroup
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public boolean onInterceptTouchEvent(MotionEvent e) {
        Intrinsics.checkNotNullParameter(e, "e");
        int actionMasked = e.getActionMasked();
        if (actionMasked == 0) {
            this.initialX = e.getX();
            this.initialY = e.getY();
            if (getScrollState() == 2) {
                this.settlingOnDown = true;
                return false;
            }
            this.settlingOnDown = false;
        } else {
            if (actionMasked != 1) {
                if (actionMasked == 2) {
                    if (this.settlingOnDown) {
                        float abs = Math.abs(e.getX() - this.initialX);
                        float abs2 = Math.abs(e.getY() - this.initialY);
                        int i = this.touchSlop;
                        if (abs2 <= i || abs2 <= abs) {
                            if (abs > i && abs > abs2) {
                                this.settlingOnDown = false;
                            }
                            return false;
                        }
                        this.settlingOnDown = false;
                        MotionEvent obtain = MotionEvent.obtain(e.getDownTime(), e.getEventTime(), 0, this.initialX, this.initialY, 0);
                        super.onInterceptTouchEvent(obtain);
                        obtain.recycle();
                        return super.onInterceptTouchEvent(e);
                    }
                }
            }
            this.settlingOnDown = false;
        }
        return super.onInterceptTouchEvent(e);
    }
}
