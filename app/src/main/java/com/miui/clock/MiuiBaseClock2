package com.miui.clock;

import android.content.Context;
import android.content.res.Configuration;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.ClockViewType;
import com.miui.clock.utils.ClockEffectUtils;
import com.miui.clock.utils.DateFormatUtils;
import com.miui.clock.utils.DeviceConfig;
import com.miui.clock.utils.MiuiBlurUtils;
import com.miui.clock.utils.MutiDeviceDimenAdapter;
import java.util.Locale;
import java.util.TimeZone;
import miuix.pickerwidget.date.Calendar;

public abstract class MiuiBaseClock2 extends ConstraintLayout implements MiuiClockController.IClockView {
   public ClockStyleInfo clockStyleInfo;
   public boolean isSystemUI;
   public boolean m24HourFormat;
   public Calendar mCalendar;
   public Configuration mConfiguration;
   public Context mContext;
   public boolean mHandlingRelayoutAfterShown;
   public String mLanguage;
   public int mLastFrameworkOrientation;
   public int mOrientation;
   public View mOutBackgroundBlurContainer;
   public int mScreenHeight;
   public int mScreenWidth;
   public int mSmallestScreenWidth;
   public int mViewHeight;
   public int mViewWidth;
   public boolean needRelayoutAfterShown = false;

   public MiuiBaseClock2(Context var1) {
      super(var1);
      this.mLastFrameworkOrientation = 0;
      this.init(var1);
   }

   public MiuiBaseClock2(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mLastFrameworkOrientation = 0;
      this.init(var1);
   }

   public MiuiBaseClock2(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mLastFrameworkOrientation = 0;
      this.init(var1);
   }

   private int getDisplayOrientation() {
      if (DeviceConfig.isPhoneDevice()) {
         return 1;
      } else if (this.getDisplay() == null) {
         return 0;
      } else {
         int var1 = this.getDisplay().getRotation();
         return var1 != 1 && var1 != 3 ? 1 : 2;
      }
   }

   @Override
   public void checkNeedRelayoutAfterShown() {
      if (this.needRelayoutAfterShown && this.isParentShown()) {
         Configuration var3 = this.getResources().getConfiguration();
         int var2 = var3.orientation;
         int var1 = this.mLastFrameworkOrientation;
         if (var1 != 0) {
            if (var2 != var1) {
               StringBuilder var7 = new StringBuilder();
               var7.append("checkNeedRelayoutAfterShown skip transient orientation, config:");
               var7.append(var3);
               var7.append(" target:");
               var7.append(this.mLastFrameworkOrientation);
               Log.d("MiuiBaseClock2", var7.toString());
               return;
            }

            this.needRelayoutAfterShown = false;
            StringBuilder var4 = new StringBuilder();
            var4.append("checkNeedRelayoutAfterShown orientation change, config:");
            var4.append(var3);
            var4.append(" change:");
            var4.append(this.mOrientation);
            var4.append(" --> ");
            var4.append(var2);
            Log.d("MiuiBaseClock2", var4.toString());
            this.mHandlingRelayoutAfterShown = true;

            try {
               this.onConfigurationChanged(var3);
            } finally {
               this.mHandlingRelayoutAfterShown = false;
            }

            return;
         }
      }
   }

   @Override
   public View getBackgroundBlurContainer() {
      return this.mOutBackgroundBlurContainer;
   }

   @Override
   public int getClockHeight() {
      return Math.max(this.getHeight(), 0);
   }

   @Override
   public ClockStyleInfo getClockStyleInfo() {
      return this.clockStyleInfo;
   }

   @Override
   public float getClockVisibleHeight() {
      return (float)Math.max(this.getHeight(), 0);
   }

   public int getDimen(int var1) {
      return (int)((float)this.getResources().getDimensionPixelSize(var1) * DeviceConfig.calculateScale(this.getContext()));
   }

   @Override
   public View getIClockView(ClockViewType var1) {
      if (var1 == ClockViewType.BLUR_CONTAINER) {
         return this.getBackgroundBlurContainer();
      } else {
         return var1 == ClockViewType.ALL_VIEW ? this : null;
      }
   }

   @Override
   public int getNotificationClockTop() {
      return 0;
   }

   public View getNotificationClockTopView() {
      return null;
   }

   @Override
   public TextView getTimeView() {
      return null;
   }

   @Override
   public String getTimeZone() {
      return this.mCalendar.getTimeZone().getID();
   }

   @Override
   public float getTopMargin() {
      return 0.0F;
   }

   @Override
   public boolean hasOverlappingRendering() {
      return false;
   }

   public void init(Context var1) {
      this.mContext = var1;
      this.isSystemUI = DateFormatUtils.isSystemUI(var1);
      Configuration var3 = new Configuration(var1.getResources().getConfiguration());
      this.mConfiguration = var3;
      this.mOrientation = var3.orientation;
      StringBuilder var4 = new StringBuilder();
      var4.append("init mOrientation: ");
      var4.append(this.mOrientation);
      Log.d("MiuiBaseClock2", var4.toString());
      if (this.isParentShown()) {
         int var2 = this.getDisplayOrientation();
         if (var2 != 0) {
            this.updateLastFrameworkOrientation("init", var2);
         }
      }

      this.mCalendar = new Calendar();
      this.updateHourFormat();
      this.mLanguage = Locale.getDefault().getLanguage();
   }

   public final void initFrameworkOrientationIfShown(String var1) {
      if (this.mLastFrameworkOrientation == 0 && this.isParentShown()) {
         int var2 = this.getDisplayOrientation();
         if (var2 != 0) {
            this.updateLastFrameworkOrientation(var1, var2);
         }
      }
   }

   public final boolean isParentShown() {
      return this.getParent() instanceof ViewGroup ? ((ViewGroup)this.getParent()).isShown() : false;
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      MutiDeviceDimenAdapter.clearIdentifierCache();
      String var6 = var1.locale.getLanguage();
      int var5 = this.mConfiguration.updateFrom(var1);
      if ((var5 & 4) != 0) {
         Log.d("MiuiBaseClock2", "language changed!");
         this.getResources().updateConfiguration(var1, this.getResources().getDisplayMetrics());
         this.mLanguage = var6;
         this.onLanguageChanged();
      }

      int var3 = var1.orientation;
      if (!this.mHandlingRelayoutAfterShown) {
         this.updateLastFrameworkOrientation("onConfigurationChanged", var3);
      }

      int var2 = this.mOrientation;
      boolean var4 = false;
      boolean var8;
      if (var3 != var2) {
         var8 = true;
      } else {
         var8 = false;
      }

      if (var8) {
         StringBuilder var7 = new StringBuilder();
         var7.append("orientation changed: ");
         var7.append(this.mOrientation);
         var7.append("--> ");
         var7.append(var3);
         Log.d("MiuiBaseClock2", var7.toString());
         this.mOrientation = var3;
         this.onOrientationChange(var3);
      }

      boolean var9;
      if ((var5 & 256) != 0) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var9) {
         this.onScreenLayoutChanged();
      }

      if ((var5 & 4096) != 0) {
         var4 = true;
      }

      if (var8 || var9 || var4 || this.mHandlingRelayoutAfterShown) {
         this.updateViewsLayoutParams();
      }

      this.updateTime();
   }

   @Override
   public void onFinishInflate() {
      super.onFinishInflate();
      this.updateSmallestScreenWidth(this.mContext);
   }

   public void onLanguageChanged() {
   }

   public void onOrientationChange(int var1) {
      this.updateSmallestScreenWidth(this.mContext);
   }

   public void onScreenLayoutChanged() {
      this.updateSmallestScreenWidth(this.mContext);
   }

   public void onTimeZoneUpdate(TimeZone var1) {
   }

   @Override
   public void onVisibilityAggregated(boolean var1) {
      super.onVisibilityAggregated(var1);
      if (var1) {
         this.initFrameworkOrientationIfShown("onVisibilityAggregated");
         if (this.getResources().getConfiguration().orientation != this.mOrientation && this.mLastFrameworkOrientation != 0) {
            this.needRelayoutAfterShown = true;
         }
      }
   }

   @Override
   public void onWindowVisibilityChanged(int var1) {
      super.onWindowVisibilityChanged(var1);
      if (var1 == 0) {
         boolean var2 = DateFormatUtils.is24HourFormat(this.mContext);
         if (var2 != this.m24HourFormat) {
            this.m24HourFormat = var2;
            this.updateTime();
         }

         if (this.clockStyleInfo != null) {
            this.queryDataAsync();
         }
      }
   }

   public void queryDataAsync() {
   }

   @Override
   public void setBackgroundBlurContainer(View var1) {
      this.mOutBackgroundBlurContainer = var1;
   }

   @Override
   public void setClockAlpha(float var1) {
      this.setAlpha(var1);
   }

   @Override
   public void setClockStyleInfo(ClockStyleInfo var1) {
      this.clockStyleInfo = var1;
      this.updateHourFormat();
   }

   public void setIs24HourFormat(boolean var1) {
      this.m24HourFormat = var1;
   }

   @Override
   public void setMagazineInfoVisible(boolean var1) {
   }

   @Override
   public void setOwnerInfo(String var1) {
   }

   @Override
   public void setScaleRatio(float var1) {
   }

   @Override
   public void setShowLunarCalendar(boolean var1) {
   }

   @Override
   public void setTextColorDark(boolean var1) {
   }

   public void updateHourFormat() {
      this.m24HourFormat = DateFormatUtils.is24HourFormat(this.mContext);
   }

   public final void updateLastFrameworkOrientation(String var1, int var2) {
      int var3;
      if (DeviceConfig.isPhoneDevice()) {
         var3 = 1;
      } else {
         var3 = var2;
      }

      int var4 = this.mLastFrameworkOrientation;
      this.mLastFrameworkOrientation = var3;
      StringBuilder var5 = new StringBuilder();
      var5.append("updateLastFrameworkOrientation source=");
      var5.append(var1);
      var5.append(" orientation=");
      var5.append(var4);
      var5.append(" --> ");
      var5.append(var3);
      var5.append(" rawOrientation=");
      var5.append(var2);
      var5.append(" mOrientation=");
      var5.append(this.mOrientation);
      var5.append(" config=");
      var5.append(this.getResources().getConfiguration());
      Log.d("MiuiBaseClock2", var5.toString());
   }

   @Override
   public void updateResidentTimeZone(String var1) {
   }

   public void updateSmallestScreenWidth(Context var1) {
      Context var6 = var1;
      if (var1 == null) {
         Log.d("MiuiBaseClock2", "getSmallestScreenWidth context is null");
         var6 = this.getContext();
      }

      Configuration var7 = var6.getResources().getConfiguration();
      float var2 = (float)var7.densityDpi * 1.0F / 160.0F;
      int var5 = (int)((float)var7.screenHeightDp * var2);
      int var4 = (int)((float)var7.screenWidthDp * var2);
      int var3 = (int)(var2 * (float)var7.smallestScreenWidthDp);
      this.mScreenWidth = var4;
      this.mScreenHeight = var5;
      if (DateFormatUtils.isSystemUI(this.getContext())) {
         this.mViewHeight = var5;
         this.mViewWidth = var4;
      }

      this.mSmallestScreenWidth = var3;
      StringBuilder var8 = new StringBuilder();
      var8.append("updateSmallestScreenWidth mScreenWidth=");
      var8.append(this.mScreenWidth);
      var8.append(" mScreenHeight=");
      var8.append(this.mScreenHeight);
      var8.append(" mSmallestScreenWidth=");
      var8.append(this.mSmallestScreenWidth);
      Log.d("MiuiBaseClock2", var8.toString());
   }

   @Override
   public void updateTime() {
      this.mCalendar.setTimeInMillis(System.currentTimeMillis());
   }

   @Override
   public void updateTimeZone(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         DateFormatUtils.clearCache();
         StringBuilder var2 = new StringBuilder();
         var2.append("update clock time zone: ");
         var2.append(var1);
         Log.d("MiuiClock", var2.toString());
         TimeZone var3 = TimeZone.getTimeZone(var1);
         this.mCalendar.setTimeZone(var3);
         this.onTimeZoneUpdate(var3);
         this.updateTime();
      }
   }

   public void updateViewBackgroundBlurContainer(View var1, int var2, View... var3) {
      ClockStyleInfo var7 = this.getClockStyleInfo();
      if (var7 != null) {
         boolean var6 = ClockStyleInfo.isAODType(var7.getDisplayType());
         boolean var5 = ClockStyleInfo.isFullAODType(var7.getDisplayType());
         if (this.mOutBackgroundBlurContainer == null) {
            Log.w("MiuiBaseClock2", "not blend background view container");
            ClockEffectUtils.setClockEffectsContainer(var1, var2, var7, var6, var5);
         } else {
            MiuiBlurUtils.clearContainerPassBlur(var1);
            ClockEffectUtils.setClockEffectsContainer(this.mOutBackgroundBlurContainer, var2, var7, var6, var5);
            var1 = this.mOutBackgroundBlurContainer;
         }

         for (View var9 : var3) {
            if (var9 != null) {
               MiuiBlurUtils.chooseBackgroundBlurContainer(var9, var1);
            }
         }
      }
   }

   @Override
   public void updateViewTopMargin(boolean var1) {
   }

   public void updateViewsLayoutParams() {
      if (this.mOrientation != this.getResources().getConfiguration().orientation && this.getParent() != null && !this.isParentShown()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("updateViewsLayoutParams error mOrientation: ");
         var1.append(this.mOrientation);
         var1.append("， config : ");
         var1.append(this.getResources().getConfiguration());
         Log.w("MiuiBaseClock2", var1.toString());
         if (this.mLastFrameworkOrientation != 0) {
            this.needRelayoutAfterShown = true;
         } else {
            var1 = new StringBuilder();
            var1.append("updateViewsLayoutParams skip compensation: mLastFrameworkOrientation UNDEFINED displayOrientation=");
            var1.append(this.getDisplayOrientation());
            var1.append(" configOrientation=");
            var1.append(this.getResources().getConfiguration().orientation);
            var1.append(" mOrientation=");
            var1.append(this.mOrientation);
            Log.w("MiuiBaseClock2", var1.toString());
         }
      } else {
         this.needRelayoutAfterShown = false;
      }
   }
}
