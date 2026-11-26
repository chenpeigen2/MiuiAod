package com.miui.keyguard.editor.homepage.view.viewpager;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;

/* loaded from: classes2.dex */
public class VerticalSpringTouchManager extends SpringTouchManager {
    public int initialX;
    public int initialY;
    public int scrollFromEdge;

    public VerticalSpringTouchManager(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r0 != 3) goto L27;
     */
    @Override // com.miui.keyguard.editor.homepage.view.viewpager.ISpringTouch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTouchEventDispatch(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.initialX = (int) motionEvent.getRawX();
            this.initialY = (int) motionEvent.getRawY();
            this.shouldConsumeTouchEventBySelf = false;
        } else {
            if (action != 1) {
                if (action == 2) {
                    int rawX = (int) (motionEvent.getRawX() - this.initialX);
                    int rawY = (int) (motionEvent.getRawY() - this.initialY);
                    boolean z = Math.abs(rawY) > Math.abs(rawX) && Math.abs(rawY) > this.touchSlop && Math.abs(rawX) < this.touchSlop;
                    if ((isBottomEnd(rawY) || isTopEnd(rawY)) && z) {
                        this.shouldConsumeTouchEventBySelf = true;
                    }
                }
            }
            this.shouldConsumeTouchEventBySelf = false;
        }
        if (this.shouldConsumeTouchEventBySelf) {
            this.springLayout.requestDisallowInterceptTouchEvent(false);
        }
    }

    public final boolean isBottomEnd(int i) {
        return !isChildCanScrollVertically(-1) && i > 0;
    }

    public final boolean isTopEnd(int i) {
        return !isChildCanScrollVertically(1) && i < 0;
    }

    public final boolean isChildCanScrollVertically(int i) {
        ViewPager2.RecyclerViewImpl recyclerViewImpl;
        View view = this.springLayoutContent;
        if ((view instanceof ViewPager2) && (recyclerViewImpl = ((ViewPager2) view).getRecyclerViewImpl()) != null) {
            return recyclerViewImpl.canScrollVertically(i);
        }
        return this.springLayoutContent.canScrollVertically(i);
    }

    @Override // com.miui.keyguard.editor.homepage.view.viewpager.ISpringTouch
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return processTouchEventVertically(motionEvent);
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x000d, code lost:
    
        if (r0 != 3) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean processTouchEventVertically(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.initialY = (int) motionEvent.getRawY();
        } else {
            if (action != 1) {
                if (action == 2) {
                    int rawY = (int) (motionEvent.getRawY() - this.initialY);
                    boolean isBottomEnd = isBottomEnd(rawY);
                    boolean isTopEnd = isTopEnd(rawY);
                    if (isBottomEnd) {
                        this.scrollFromEdge = 2;
                    } else if (isTopEnd) {
                        this.scrollFromEdge = 4;
                    }
                    if (isBottomEnd || isTopEnd) {
                        this.springLayoutHelper.springScrollY(this.scrollFromEdge, rawY);
                    }
                }
            }
            if (this.springLayout.getTranslationY() != TextStyleCategoryInfo.MAX_TEXTSIZE) {
                this.springLayoutHelper.startSpringBackAnimation(this.scrollFromEdge);
            }
            this.scrollFromEdge = 0;
        }
        return true;
    }
}
