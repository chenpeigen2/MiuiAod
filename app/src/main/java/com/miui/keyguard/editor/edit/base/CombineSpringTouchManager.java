package com.miui.keyguard.editor.edit.base;

import android.graphics.Point;
import android.util.Log;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import android.widget.OverScroller;
import com.miui.aod.category.TextStyleCategoryInfo;
import com.miui.keyguard.editor.utils.ViewUtil;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CombineSpringTouchManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class CombineSpringTouchManager {
    public final WeakReference combineEditViewWeak;
    public float density;
    public float initialX;
    public float initialY;
    public boolean isWallpaperScale;
    public int lastOffsetX;
    public int lastOffsetY;
    public int mMaxFlingVelocity;
    public int mMinFlingVelocity;
    public volatile int mScrollState;
    public OverScroller mScroller;
    public VelocityTracker mVelocityTracker;
    public WallpaperScaleChangedListener onWallpaperScaleChangedListener;
    public int overOffsetX;
    public int selectViewPosition;
    public boolean shouldConsumeTouchEventBySelf;
    public final CombineEditSnapHelper snapHelper;
    public boolean startTouch;
    public int touchSlop;

    /* compiled from: CombineSpringTouchManager.kt */
    @Metadata
    public interface WallpaperScaleChangedListener {
        void onWallpaperScaleChanged(boolean z);
    }

    public CombineSpringTouchManager(WeakReference combineEditViewWeak) {
        Intrinsics.checkNotNullParameter(combineEditViewWeak, "combineEditViewWeak");
        this.combineEditViewWeak = combineEditViewWeak;
        this.density = 1.0f;
        CombineEditView combineEditView = (CombineEditView) combineEditViewWeak.get();
        if (combineEditView != null) {
            ViewConfiguration viewConfiguration = ViewConfiguration.get(combineEditView.getContext());
            this.touchSlop = (int) (viewConfiguration.getScaledTouchSlop() * 0.5d);
            this.mScroller = new OverScroller(combineEditView.getContext());
            this.mVelocityTracker = VelocityTracker.obtain();
            this.mMinFlingVelocity = viewConfiguration.getScaledMinimumFlingVelocity();
            this.mMaxFlingVelocity = viewConfiguration.getScaledMaximumFlingVelocity();
            this.density = combineEditView.getContext().getResources().getDisplayMetrics().density;
        }
        this.snapHelper = new CombineEditSnapHelper(combineEditViewWeak, this);
    }

    public final void setWallpaperScale(boolean z) {
        if (this.isWallpaperScale == z) {
            return;
        }
        this.isWallpaperScale = z;
        WallpaperScaleChangedListener wallpaperScaleChangedListener = this.onWallpaperScaleChangedListener;
        if (wallpaperScaleChangedListener != null) {
            wallpaperScaleChangedListener.onWallpaperScaleChanged(z);
        }
    }

    public final void setOnWallpaperScaleChangedListener(WallpaperScaleChangedListener wallpaperScaleChangedListener) {
        this.onWallpaperScaleChangedListener = wallpaperScaleChangedListener;
    }

    public final float getDensity() {
        return this.density;
    }

    public final int getMScrollState() {
        return this.mScrollState;
    }

    public final int getSelectViewPosition() {
        return this.selectViewPosition;
    }

    public final void setSelectViewPosition(int i) {
        this.selectViewPosition = i;
    }

    public final CombineEditSnapHelper getSnapHelper() {
        return this.snapHelper;
    }

    public final void onTouchEventDispatch(MotionEvent motionEvent, boolean z) {
        if (motionEvent == null || ((CombineEditView) this.combineEditViewWeak.get()) == null) {
            return;
        }
        int action = motionEvent.getAction();
        if (action == 0) {
            this.snapHelper.stopFling();
            this.startTouch = true;
            this.initialX = motionEvent.getX();
            this.initialY = motionEvent.getY();
            this.lastOffsetX = 0;
            this.lastOffsetY = 0;
            this.overOffsetX = 0;
            this.shouldConsumeTouchEventBySelf = false;
            setWallpaperScale(false);
            return;
        }
        if (action != 1) {
            if (action == 2) {
                if (this.startTouch) {
                    float x = motionEvent.getX() - this.initialX;
                    float y = motionEvent.getY() - this.initialY;
                    if ((Math.abs(x) <= this.touchSlop && Math.abs(y) <= this.touchSlop) || this.isWallpaperScale || z) {
                        return;
                    }
                    CombineEditView combineEditView = (CombineEditView) this.combineEditViewWeak.get();
                    if (combineEditView != null) {
                        combineEditView.requestDisallowInterceptTouchEvent(false);
                    }
                    updateScrollState(1);
                    this.shouldConsumeTouchEventBySelf = true;
                    return;
                }
                return;
            }
            if (action != 3) {
                if (action == 261 && !this.shouldConsumeTouchEventBySelf) {
                    setWallpaperScale(true);
                    return;
                }
                return;
            }
        }
        this.snapHelper.snapToTargetExistingView();
        if (this.mScrollState != 0) {
            updateScrollState(0);
        }
    }

    public final boolean isInterceptTouchEvent() {
        return this.shouldConsumeTouchEventBySelf;
    }

    public final boolean isWallpaperScale() {
        return this.isWallpaperScale;
    }

    public final boolean isValidTouch() {
        return this.startTouch;
    }

    public final void resetTouchFlow() {
        this.shouldConsumeTouchEventBySelf = false;
        setWallpaperScale(false);
        this.startTouch = false;
    }

    public final boolean isEditTouchEvent() {
        return this.shouldConsumeTouchEventBySelf || this.isWallpaperScale;
    }

    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return processTouchEventHorizontal(motionEvent);
    }

    public final void snapToSelectTemplate(int i) {
        this.snapHelper.snapToSelectView(i);
    }

    public final void updateScrollState(int i) {
        Log.d("CombineSpringTouchManager", "updateScrollState: status=" + i + " mScrollState=" + this.mScrollState);
        if (i != this.mScrollState) {
            if (i == 0) {
                if (this.snapHelper.snapToTargetExistingView()) {
                    return;
                }
                this.mScrollState = 0;
                EditViewHolder findSnapViewHolder = this.snapHelper.findSnapViewHolder();
                this.selectViewPosition = findSnapViewHolder != null ? findSnapViewHolder.getViewType() : 0;
                CombineEditView combineEditView = (CombineEditView) this.combineEditViewWeak.get();
                if (combineEditView != null) {
                    combineEditView.updateTemplateRect();
                    combineEditView.onScrollStatusChanged(i);
                    return;
                }
                return;
            }
            this.mScrollState = i;
            CombineEditView combineEditView2 = (CombineEditView) this.combineEditViewWeak.get();
            if (combineEditView2 != null) {
                combineEditView2.onScrollStatusChanged(i);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0018, code lost:
    
        if (r2 != 3) goto L35;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean processTouchEventHorizontal(MotionEvent motionEvent) {
        int i;
        if (motionEvent == null || !this.shouldConsumeTouchEventBySelf) {
            return false;
        }
        MotionEvent obtain = MotionEvent.obtain(motionEvent);
        int action = motionEvent.getAction();
        if (action != 1) {
            if (action == 2) {
                int x = (int) (motionEvent.getX() - this.initialX);
                int i2 = x - this.lastOffsetX;
                int horizontalRealOffset = getHorizontalRealOffset(i2);
                if (i2 != horizontalRealOffset) {
                    if ((horizontalRealOffset ^ i2) <= 0) {
                        horizontalRealOffset = 0;
                    }
                    int i3 = this.overOffsetX;
                    boolean z = i3 == this.lastOffsetX;
                    if (!z) {
                        x = (i3 + i2) - horizontalRealOffset;
                    }
                    int calculateScrollableOffset = calculateScrollableOffset(x);
                    if (z) {
                        i = calculateScrollableOffset - this.lastOffsetX;
                    } else {
                        i = (calculateScrollableOffset - this.overOffsetX) + horizontalRealOffset;
                    }
                    this.overOffsetX += i - horizontalRealOffset;
                } else {
                    i = x - this.lastOffsetX;
                }
                this.lastOffsetX += i;
                CombineEditView combineEditView = (CombineEditView) this.combineEditViewWeak.get();
                if (combineEditView != null) {
                    combineEditView.offsetLeftAndRight(i);
                }
            }
            VelocityTracker velocityTracker = this.mVelocityTracker;
            if (velocityTracker != null) {
                velocityTracker.addMovement(obtain);
            }
            obtain.recycle();
            return true;
        }
        VelocityTracker velocityTracker2 = this.mVelocityTracker;
        if (velocityTracker2 != null) {
            velocityTracker2.addMovement(obtain);
        }
        VelocityTracker velocityTracker3 = this.mVelocityTracker;
        if (velocityTracker3 != null) {
            velocityTracker3.computeCurrentVelocity(1000, this.mMaxFlingVelocity);
        }
        CombineEditView combineEditView2 = (CombineEditView) this.combineEditViewWeak.get();
        if (combineEditView2 == null) {
            obtain.recycle();
            return true;
        }
        Point screenSize = combineEditView2.getScreenSize();
        VelocityTracker velocityTracker4 = this.mVelocityTracker;
        float xVelocity = velocityTracker4 != null ? velocityTracker4.getXVelocity() : 0.0f;
        if (xVelocity != TextStyleCategoryInfo.MAX_TEXTSIZE && this.snapHelper.getFlingDistance((int) xVelocity) > screenSize.x / 5) {
            if (!ViewUtil.INSTANCE.isRtl(combineEditView2) ? xVelocity < TextStyleCategoryInfo.MAX_TEXTSIZE : xVelocity > TextStyleCategoryInfo.MAX_TEXTSIZE) {
                snapToSelectTemplate(1);
            } else {
                snapToSelectTemplate(0);
            }
        } else {
            updateScrollState(0);
        }
        resetScroll();
        obtain.recycle();
        return true;
    }

    public final int calculateScrollableOffset(int i) {
        CombineEditView combineEditView = (CombineEditView) this.combineEditViewWeak.get();
        if (combineEditView == null) {
            return 0;
        }
        return (int) (calculateFriction(i, combineEditView.getScreenSize().y) * 0.4f);
    }

    public final void resetScroll() {
        VelocityTracker velocityTracker = this.mVelocityTracker;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
    }

    public final float calculateFriction(int i, int i2) {
        if (i2 <= 0) {
            return TextStyleCategoryInfo.MAX_TEXTSIZE;
        }
        int i3 = i >= 0 ? 1 : -1;
        float min = (float) Math.min((Math.abs(i) * 1.0f) / i2, 1.0d);
        float f = min * min;
        return i3 * ((((f * min) / 3) - f) + min) * i2;
    }

    public final int getHorizontalRealOffset(int i) {
        CombineEditView combineEditView = (CombineEditView) this.combineEditViewWeak.get();
        if (combineEditView != null) {
            return combineEditView.getHorizontalRealOffset(i);
        }
        return 0;
    }
}
