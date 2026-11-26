package com.miui.clock;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.provider.Settings.Secure;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.miui.clock.module.ClockStyleInfo;
import com.miui.clock.module.ClockViewType;
import com.miui.clock.utils.DateFormatUtils;
import java.util.Locale;
import java.util.TimeZone;
import miuix.pickerwidget.date.Calendar;

public class MiuiBaseClock extends LinearLayout implements MiuiClockController.IClockView {
   public boolean m24HourFormat;
   public Calendar mCalendar;
   public int mCalendarDayOfWeek;
   public Context mContext;
   public TextView mCurrentDate;
   public int mDensityDpi;
   public float mFontScale;
   public boolean mFontScaleChanged;
   public boolean mHasTopMargin;
   public String mLanguage;
   public TextView mLunarCalendarInfo;
   public TextView mOwnerInfo;
   public Resources mResources = null;
   public float mScaleRatio;
   public boolean mShowLunarCalendar;

   public MiuiBaseClock(Context var1) {
      this(var1, null);
   }

   public MiuiBaseClock(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mHasTopMargin = true;
      this.mScaleRatio = 1.0F;
      this.mContext = var1;
      this.mResources = var1.getResources();
      this.updateHourFormat();
   }

   @Override
   public int getClockHeight() {
      return this.getHeight() > 0 ? this.getHeight() : 0;
   }

   @Override
   public float getClockVisibleHeight() {
      return this.getHeight() > 0 ? (float)this.getHeight() : 0.0F;
   }

   @Override
   public View getIClockView(ClockViewType var1) {
      return this;
   }

   public View getLunarCalendarView() {
      return this.mLunarCalendarInfo;
   }

   @Override
   public int getNotificationClockBottom() {
      return this.getBottom() + this.getResources().getDimensionPixelSize(R.dimen.notification_margin_top);
   }

   @Override
   public float getTopMargin() {
      return 0.0F;
   }

   @Override
   public boolean hasOverlappingRendering() {
      return false;
   }

   public boolean isApplyFace() {
      return Secure.getInt(this.mContext.getContentResolver(), "face_unlcok_apply_for_lock", 0) != 0;
   }

   @Override
   public void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.updateViewsLayoutParams();
      this.updateViewsTextSize();
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      float var2 = var1.fontScale;
      if (this.mFontScale != var2) {
         this.mFontScaleChanged = true;
         this.updateViewsTextSize();
         this.mFontScale = var2;
      }

      int var3 = var1.densityDpi;
      if (this.mDensityDpi != var3) {
         this.mFontScaleChanged = true;
         this.updateViewsTextSize();
         this.updateViewsLayoutParams();
         this.mDensityDpi = var3;
      }

      String var4 = var1.locale.getLanguage();
      if (!TextUtils.isEmpty(var4) && !var4.equals(this.mLanguage)) {
         this.mLanguage = var4;
         this.onLanguageChanged(var4);
      }
   }

   @Override
   public void onFinishInflate() {
      super.onFinishInflate();
      this.mCurrentDate = this.findViewById(R.id.current_date);
      this.mLunarCalendarInfo = this.findViewById(R.id.unlock_screen_lunar_calendar_info);
      this.mOwnerInfo = this.findViewById(R.id.unlock_screen_owner_info);
      this.mCalendar = new Calendar();
      this.updateLunarCalendarInfo();
   }

   public void onLanguageChanged(String var1) {
   }

   @Override
   public void setClockAlpha(float var1) {
      this.setAlpha(var1);
   }

   @Override
   public void setClockStyleInfo(ClockStyleInfo var1) {
   }

   public void setFontStyleTextView(boolean var1, TextView var2) {
      Typeface var3 = Typeface.create("miclock-time-thin", 0);
      Typeface var4 = Typeface.create("miclock-time", 0);
      if (var1) {
         var3 = var4;
      }

      var2.setTypeface(var3);
   }

   public void setInfoDarkMode(int var1) {
      this.mCurrentDate.setTextColor(var1);
      this.mLunarCalendarInfo.setTextColor(var1);
   }

   public void setIs24HourFormat(boolean var1) {
      this.m24HourFormat = var1;
   }

   @Override
   public void setMagazineInfoVisible(boolean var1) {
   }

   @Override
   public void setOwnerInfo(String var1) {
      if (TextUtils.isEmpty(var1)) {
         this.mOwnerInfo.setVisibility(8);
      } else {
         this.mOwnerInfo.setVisibility(0);
         this.mOwnerInfo.setText(var1);
      }
   }

   @Override
   public void setScaleRatio(float var1) {
      this.mScaleRatio = var1;
      this.updateViewsTextSize();

      try {
         this.updateViewsLayoutParams();
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   @Override
   public void setShowLunarCalendar(boolean var1) {
      this.mShowLunarCalendar = var1;
      this.updateLunarCalendarInfo();
   }

   @Override
   public void setTextColorDark(boolean var1) {
      int var2;
      if (var1) {
         var2 = this.getContext().getResources().getColor(R.color.miui_owner_info_dark_text_color);
      } else {
         var2 = this.getContext().getResources().getColor(R.color.miui_owner_info_light_text_color);
      }

      this.mOwnerInfo.setTextColor(var2);
      this.setTextFontDark(var1);
   }

   public void setTextFontDark(boolean var1) {
      Typeface var2 = Typeface.create("mipro-regular", 0);
      Typeface var3 = Typeface.create("mipro-medium", 0);
      if (var1) {
         var2 = var3;
      }

      this.mCurrentDate.setTypeface(var2);
      this.mLunarCalendarInfo.setTypeface(var2);
   }

   public void updateHourFormat() {
      this.m24HourFormat = DateFormatUtils.is24HourFormat(this.mContext);
   }

   public void updateLunarCalendarInfo() {
      if (Locale.CHINESE.getLanguage().equals(Locale.getDefault().getLanguage()) && this.mShowLunarCalendar) {
         Calendar var1 = new Calendar();
         this.mLunarCalendarInfo.setVisibility(0);
         this.mLunarCalendarInfo.setText(var1.format(this.mContext, "YY年 N月e"));
      } else {
         this.mLunarCalendarInfo.setVisibility(8);
      }
   }

   @Override
   public void updateResidentTimeZone(String var1) {
   }

   @Override
   public void updateTime() {
      this.mCalendar.setTimeInMillis(System.currentTimeMillis());
      int var1;
      if (this.m24HourFormat) {
         var1 = R.string.miui_lock_screen_date;
      } else {
         var1 = R.string.miui_lock_screen_date_12;
      }

      TextView var3 = this.mCurrentDate;
      Calendar var4 = this.mCalendar;
      Context var2 = this.mContext;
      var3.setText(var4.format(var2, var2.getString(var1)));
      var1 = this.mCalendar.get(14);
      if (var1 != this.mCalendarDayOfWeek) {
         this.updateLunarCalendarInfo();
         this.mCalendarDayOfWeek = var1;
      }
   }

   @Override
   public void updateTimeZone(String var1) {
      if (!TextUtils.isEmpty(var1)) {
         this.mCalendar = new Calendar(TimeZone.getTimeZone(var1));
         this.updateTime();
      }
   }

   @Override
   public void updateViewTopMargin(boolean var1) {
      this.mHasTopMargin = var1;

      try {
         this.updateViewsLayoutParams();
      } catch (Exception var3) {
         var3.printStackTrace();
      }
   }

   public void updateViewsLayoutParams() {
   }

   public void updateViewsTextSize() {
      Resources var4 = this.mContext.getResources();
      float var1 = this.mScaleRatio;
      int var2 = R.dimen.miui_clock_date_text_size;
      int var3 = (int)(var1 * (float)var4.getDimensionPixelSize(var2));
      TextView var5 = this.mCurrentDate;
      var1 = (float)var3;
      var5.setTextSize(0, var1);
      this.mLunarCalendarInfo.setTextSize(0, var1);
      var2 = (int)(this.mScaleRatio * (float)var4.getDimensionPixelSize(var2));
      this.mOwnerInfo.setTextSize(0, (float)var2);
   }
}
