package com.miui.keyguard.editor.homepage.view.viewpager;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.view.viewpager2.ViewPager2;

/* loaded from: classes2.dex */
public class HorizontalSpringTouchManager extends SpringTouchManager {
    public FloorHotspotDelegate floorHotspotDelegate;
    public int initialX;
    public int initialY;
    public int scrollFromEdge;

    public HorizontalSpringTouchManager(Context context, ViewGroup viewGroup) {
        super(context, viewGroup);
        View view = this.springLayoutContent;
        if (view != null) {
            this.floorHotspotDelegate = new FloorHotspotDelegate(view);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:8:0x000e, code lost:
    
        if (r0 != 3) goto L25;
     */
    @Override // com.miui.keyguard.editor.homepage.view.viewpager.ISpringTouch
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void onTouchEventDispatch(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action == 0) {
            this.initialX = (int) motionEvent.getX();
            this.initialY = (int) motionEvent.getY();
            this.shouldConsumeTouchEventBySelf = false;
        } else {
            if (action != 1) {
                if (action == 2) {
                    int x = (int) (motionEvent.getX() - this.initialX);
                    boolean z = Math.abs(x) > Math.abs((int) (motionEvent.getY() - ((float) this.initialY))) && Math.abs(x) > this.touchSlop;
                    if ((isLeftEnd(x) || isRightEnd(x)) && z) {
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

    @Override // com.miui.keyguard.editor.homepage.view.viewpager.ISpringTouch
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (this.floorHotspotDelegate == null) {
            return processTouchEventHorizontal(motionEvent);
        }
        boolean processTouchEventHorizontal = processTouchEventHorizontal(motionEvent);
        return processTouchEventHorizontal || ((motionEvent.getAction() != 2 || !processTouchEventHorizontal) ? this.floorHotspotDelegate.onTouchEvent(motionEvent) : false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:5:0x000c, code lost:
    
        if (r0 != 3) goto L23;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private boolean processTouchEventHorizontal(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                int x = (int) (motionEvent.getX() - this.initialX);
                boolean isLeftEnd = isLeftEnd(x);
                boolean isRightEnd = isRightEnd(x);
                if (isLeftEnd) {
                    this.scrollFromEdge = 1;
                } else if (isRightEnd) {
                    this.scrollFromEdge = 3;
                }
                if (!isLeftEnd && !isRightEnd) {
                    return false;
                }
                this.springLayoutHelper.springScrollX(this.scrollFromEdge, x);
                return true;
            }
        }
        if (this.springLayout.getTranslationX() != TextStyleCategoryInfo.MAX_TEXTSIZE) {
            this.springLayoutHelper.startSpringBackAnimation(this.scrollFromEdge);
        }
        this.scrollFromEdge = 0;
        return true;
    }

    private boolean isLeftEnd(int i) {
        return !isChildCanScrollHorizontally(-1) && i > 0;
    }

    private boolean isRightEnd(int i) {
        return !isChildCanScrollHorizontally(1) && i < 0;
    }

    private boolean isChildCanScrollHorizontally(int i) {
        ViewPager2.RecyclerViewImpl recyclerViewImpl;
        View view = this.springLayoutContent;
        if ((view instanceof ViewPager2) && (recyclerViewImpl = ((ViewPager2) view).getRecyclerViewImpl()) != null) {
            return recyclerViewImpl.canScrollHorizontally(i);
        }
        return this.springLayoutContent.canScrollHorizontally(i);
    }
}
