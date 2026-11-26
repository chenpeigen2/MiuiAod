package com.miui.clock.classic;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Typeface;
import android.graphics.Paint.Cap;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.View.MeasureSpec;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.miui.clock.R;
import com.miui.clock.utils.DateFormatUtils;
import com.miui.clock.utils.DeviceConfig;

public class SunMoveView extends View {
   public float arrowMarginStart;
   public float arrowMarginTop;
   public float arrowPx;
   public String desc;
   public boolean isRound;
   public boolean isRtl;
   public float line1Long;
   public float line1P0y;
   public float line1P1x;
   public float line1P1y;
   public float line1P2x;
   public float line1P2y;
   public float line1P3x;
   public float line1P3y;
   public float line1Width;
   public float line2Long;
   public float line2MarginStartX;
   public float line2MarginStartY;
   public float line2Width;
   public float lineBaseSize;
   public Drawable mArrowDown;
   public Drawable mArrowIcon;
   public Drawable mArrowUp;
   public Context mContext;
   public float mIconScale;
   public Paint mPaint;
   public Resources mResources;
   public int mainColor;
   public int minorColor;
   public float nowTime;
   public float p0xLarge;
   public float p0xSmall;
   public float p0y;
   public float p1y;
   public float p2y;
   public float p3y;
   public float p4y;
   public float p5y;
   public float p6y;
   public Path path;
   public float pointStartX;
   public int style;
   public float sunPadding;
   public float sunRadius;
   public String sunTimeText;
   public float sunTimeTextBaseLine;
   public float sunTimeTextMarginIcon;
   public float sunTimeTextWidth;
   public int sunriseTime;
   public int sunriseTomorrowTime;
   public int sunsetTime;

   public SunMoveView(Context var1) {
      super(var1);
      this.init(var1);
   }

   public SunMoveView(Context var1, @Nullable AttributeSet var2) {
      super(var1, var2);
      this.init(var1);
   }

   public SunMoveView(Context var1, @Nullable AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init(var1);
   }

   public final float getBezierCurveLocation(float var1, float var2, float var3, float var4) {
      float var5 = 1.0F - var1;
      return var2 * var5 * var5 + var3 * 2.0F * var5 * var1 + var4 * var1 * var1;
   }

   public String getDesc() {
      return this.desc;
   }

   public final float getDimen(int var1) {
      return this.mResources.getDimension(var1) * DeviceConfig.calculateScale(this.getContext());
   }

   public final int getDimenInt(int var1) {
      return (int)((float)this.mResources.getDimensionPixelSize(var1) * DeviceConfig.calculateScale(this.getContext()));
   }

   public final String getMinuteTime(int var1) {
      if (var1 == 0) {
         return "00";
      } else if (var1 < 10) {
         StringBuilder var2 = new StringBuilder();
         var2.append("0");
         var2.append(var1);
         return var2.toString();
      } else {
         return Integer.toString(var1);
      }
   }

   public final void init(Context var1) {
      this.mContext = var1;
      this.mPaint = new Paint();
      this.isRtl = DeviceConfig.isRTL();
   }

   public void initColor(int var1, int var2) {
      if (var1 != 0) {
         this.mainColor = var1;
      }

      if (var2 != 0) {
         this.minorColor = var2;
      }

      Drawable var3 = this.mArrowDown;
      if (var3 != null) {
         var3.setTint(var2);
      }

      var3 = this.mArrowUp;
      if (var3 != null) {
         var3.setTint(var2);
      }

      this.invalidate();
   }

   public void initData(int var1) {
      this.initData(this.sunriseTime, this.sunriseTomorrowTime, this.sunsetTime, var1);
   }

   public void initData(int var1, int var2, int var3, int var4) {
      if (this.mResources == null) {
         this.mResources = this.mContext.getResources();
         this.mPaint.setFontFeatureSettings("ss01");
         this.mPaint.setStyle(Style.FILL);
         if (this.mainColor == 0) {
            this.mainColor = this.mResources.getColor(R.color.classic_color_white);
         }

         if (this.minorColor == 0) {
            this.minorColor = this.mResources.getColor(R.color.classic_color_white_60);
         }

         this.mArrowUp = ContextCompat.getDrawable(this.mContext, R.drawable.weather_icon_sun_up);
         this.mArrowDown = ContextCompat.getDrawable(this.mContext, R.drawable.weather_icon_sun_down);
         Drawable var6 = this.mArrowUp;
         var6.setBounds(0, 0, var6.getIntrinsicWidth(), this.mArrowUp.getIntrinsicHeight());
         var6 = this.mArrowDown;
         var6.setBounds(0, 0, var6.getIntrinsicWidth(), this.mArrowDown.getIntrinsicHeight());
         this.readSize();
         this.path = new Path();
      }

      this.initStyleSize();
      this.sunriseTime = var1;
      this.sunsetTime = var3;
      this.sunriseTomorrowTime = var2;
      this.nowTime = (float)var4;
      if (var4 >= 0 && (var1 > 0 || var3 > 0 || var2 > 0)) {
         if (var4 >= var1 && var4 <= var3) {
            this.pointStartX = this.p0xSmall;
            if (DateFormatUtils.is24HourFormat(this.mContext)) {
               StringBuilder var15 = new StringBuilder();
               var15.append(var3 / 60);
               var15.append(":");
               var15.append(this.getMinuteTime(var3 % 60));
               this.sunTimeText = var15.toString();
            } else {
               StringBuilder var16 = new StringBuilder();
               var16.append(var3 / 60 - 12);
               var16.append(":");
               var16.append(this.getMinuteTime(var3 % 60));
               this.sunTimeText = var16.toString();
            }

            this.desc = this.getResources().getString(R.string.sunset_time_format_desc, this.sunTimeText);
            float var7 = this.mPaint.measureText(this.sunTimeText);
            this.sunTimeTextWidth = var7;
            Drawable var17 = this.mArrowDown;
            this.mArrowIcon = var17;
            this.arrowPx = this.line2MarginStartX + this.line2Long - var7 - this.sunTimeTextMarginIcon - (float)var17.getIntrinsicWidth() * this.mIconScale;
         } else {
            this.pointStartX = this.p0xLarge;
            if (var4 < var1) {
               StringBuilder var13 = new StringBuilder();
               var13.append(var1 / 60);
               var13.append(":");
               var13.append(this.getMinuteTime(var1 % 60));
               this.sunTimeText = var13.toString();
               this.desc = this.getResources().getString(R.string.sunrise_time_format_desc, this.sunTimeText);
            } else {
               StringBuilder var14 = new StringBuilder();
               var14.append(var2 / 60);
               var14.append(":");
               var14.append(this.getMinuteTime(var2 % 60));
               this.sunTimeText = var14.toString();
               this.desc = this.getResources().getString(R.string.sunrise_time_format_tomorrow_desc, this.sunTimeText);
            }

            this.arrowPx = this.arrowMarginStart;
            this.sunTimeTextWidth = this.mPaint.measureText(this.sunTimeText);
            this.mArrowIcon = this.mArrowUp;
         }
      } else {
         this.nowTime = -1.0F;
         this.pointStartX = this.p0xSmall;
         this.sunTimeText = "--:--";
         float var5 = this.mPaint.measureText("--:--");
         this.sunTimeTextWidth = var5;
         Drawable var12 = this.mArrowDown;
         this.mArrowIcon = var12;
         this.arrowPx = this.line2MarginStartX + this.line2Long - var5 - this.sunTimeTextMarginIcon - (float)var12.getIntrinsicWidth() * this.mIconScale;
         this.desc = this.getResources().getString(R.string.weather_no_data);
      }

      this.mArrowDown.setTint(this.minorColor);
      this.mArrowUp.setTint(this.minorColor);
      float var8 = this.line1P0y;
      this.p6y = var8;
      this.p0y = var8;
      var8 = this.line1P1y;
      this.p5y = var8;
      this.p1y = var8;
      var8 = this.line1P2y;
      this.p4y = var8;
      this.p2y = var8;
      this.p3y = this.line1P3y - this.lineBaseSize * 4.0F;
      this.requestLayout();
      this.invalidate();
   }

   public final void initStyleSize() {
      this.isRound = false;
      switch (this.style) {
         case 21:
         case 26:
            float var4 = this.lineBaseSize;
            this.sunRadius = 6.0F * var4;
            this.line1Width = 4.0F * var4;
            this.line2Width = var4 * 2.0F;
            return;
         case 22:
            float var3 = this.lineBaseSize;
            this.sunRadius = 5.0F * var3;
            this.line1Width = 3.0F * var3;
            this.line2Width = var3 * 1.5F;
            return;
         case 23:
            float var2 = this.lineBaseSize;
            this.sunRadius = 7.0F * var2;
            this.line1Width = 5.0F * var2;
            this.line2Width = var2 * 3.0F;
            return;
         case 24:
         case 25:
            this.isRound = true;
            float var1 = this.lineBaseSize;
            this.sunRadius = 7.0F * var1;
            this.line1Width = 5.0F * var1;
            this.line2Width = var1 * 3.0F;
            return;
      }
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      if (this.isRtl != DeviceConfig.isRTL()) {
         this.isRtl ^= true;
         this.requestLayout();
         this.invalidate();
      }
   }

   @Override
   public void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (this.mResources != null && this.getVisibility() != 8) {
         float var18;
         float var23;
         if (DeviceConfig.isRTL()) {
            float var3 = (float)this.getMeasuredWidth();
            var18 = this.line2MarginStartX;
            var23 = var3 - var18 - this.line2Long;
            var18 = var23 - var18 + this.pointStartX;
         } else {
            var23 = this.line2MarginStartX;
            var18 = this.pointStartX;
         }

         float var7 = this.line1P1x;
         float var5 = var18 + var7;
         float var6 = this.line1P2x;
         float var4 = var18 + var6;
         float var8 = var18 + this.line1P3x;
         float var9 = this.line1Long;
         var6 = var18 + var9 - var6;
         var7 = var18 + var9 - var7;
         var9 = var18 + var9;
         float var10 = this.arrowPx;
         float var11 = (float)this.mArrowIcon.getIntrinsicWidth();
         float var12 = this.sunTimeTextMarginIcon;
         float var13 = this.arrowPx;
         this.mPaint.setColor(this.minorColor);
         var1.save();
         var1.translate(var13, this.arrowMarginTop);
         var13 = this.mIconScale;
         var1.scale(var13, var13);
         this.mArrowIcon.draw(var1);
         var1.restore();
         Paint var16 = this.mPaint;
         Style var17 = Style.FILL;
         var16.setStyle(var17);
         var1.drawText(this.sunTimeText, var10 + var11 + var12, this.sunTimeTextBaseLine, this.mPaint);
         this.mPaint.setStyle(Style.STROKE);
         this.mPaint.setStrokeWidth(this.line1Width);
         this.mPaint.setColor(this.minorColor);
         this.path.reset();
         Cap var39;
         if (this.isRound) {
            var39 = this.mPaint.getStrokeCap();
            this.mPaint.setStrokeCap(Cap.ROUND);
         } else {
            var39 = null;
         }

         this.path.moveTo(var18, this.p0y);
         this.path.quadTo(var5, this.p1y, var4, this.p2y);
         var1.drawPath(this.path, this.mPaint);
         this.path.reset();
         this.path.moveTo(var6, this.p4y);
         this.path.quadTo(var7, this.p5y, var9, this.p6y);
         var1.drawPath(this.path, this.mPaint);
         this.mPaint.setColor(this.mainColor);
         this.mPaint.setStrokeWidth(this.line2Width);
         var10 = this.line2MarginStartY;
         var1.drawLine(var23, var10, this.line2Long + var23, var10, this.mPaint);
         if (this.isRound) {
            this.mPaint.setStrokeCap(var39);
         }

         this.mPaint.setStrokeWidth(this.line1Width);
         this.path.reset();
         this.path.moveTo(var4, this.p2y);
         this.path.quadTo(var8, this.p3y, var6, this.p4y);
         var1.drawPath(this.path, this.mPaint);
         var23 = this.nowTime;
         if (!(var23 < 0.0F)) {
            label53: {
               if (var23 >= 0.0F) {
                  int var14 = this.sunriseTime;
                  if (var23 <= (float)var14) {
                     var23 /= (float)var14;
                     var6 = var4 - var18;
                     var7 = this.sunPadding;
                     var6 = ((var6 - var7) * var23 + var7) / var6;
                     var23 = this.getBezierCurveLocation(var6, var18, var5, var4);
                     var18 = this.getBezierCurveLocation(var6, this.p0y, this.p1y, this.p2y);
                     break label53;
                  }
               }

               int var37 = this.sunriseTime;
               if (var23 > (float)var37) {
                  int var15 = this.sunsetTime;
                  if (var23 < (float)var15) {
                     var18 = (var23 - (float)var37) / (float)(var15 - var37);
                     var23 = this.getBezierCurveLocation(var18, var4, var8, var6);
                     var18 = this.getBezierCurveLocation(var18, this.p2y, this.p3y, this.p4y);
                     break label53;
                  }
               }

               var37 = this.sunsetTime;
               if (var23 >= (float)var37 && var23 < (float)1440) {
                  var18 = (var23 - (float)var37) / (float)(1440 - var37);
                  var23 = var9 - var6;
                  var18 = (var23 - this.sunPadding) * var18 / var23;
                  var23 = this.getBezierCurveLocation(var18, var6, var7, var9);
                  var18 = this.getBezierCurveLocation(var18, this.p4y, this.p5y, this.p6y);
               } else {
                  var4 = this.p0y;
                  var23 = var18;
                  var18 = var4;
               }
            }

            this.mPaint.setStyle(var17);
            var1.drawCircle(var23, var18, this.sunRadius, this.mPaint);
         }
      }
   }

   @Override
   public void onMeasure(int var1, int var2) {
      if (MeasureSpec.getMode(var1) != 1073741824) {
         var1 = this.getDimenInt(R.dimen.sun_move_width);
      } else {
         var1 = MeasureSpec.getSize(var1);
      }

      if (MeasureSpec.getMode(var2) != 1073741824) {
         var2 = this.getDimenInt(R.dimen.sun_move_height);
      } else {
         var2 = MeasureSpec.getSize(var2);
      }

      StringBuilder var3 = new StringBuilder();
      var3.append("w = ");
      var3.append(var1);
      var3.append(", h = ");
      var3.append(var2);
      Log.i("SunMoveView", var3.toString());
      this.setMeasuredDimension(var1, var2);
   }

   public void readSize() {
      this.lineBaseSize = this.getDimen(R.dimen.sun_move_style_size);
      this.line1Long = this.getDimen(R.dimen.sun_move_line_1_long);
      this.line1P1x = this.getDimen(R.dimen.sun_move_line_1_p1x);
      this.line1P2x = this.getDimen(R.dimen.sun_move_line_1_p2x);
      this.line1P3x = this.getDimen(R.dimen.sun_move_line_1_p3x);
      this.line1P0y = this.getDimen(R.dimen.sun_move_line_1_p0y);
      this.line1P1y = this.getDimen(R.dimen.sun_move_line_1_p1y);
      this.line1P2y = this.getDimen(R.dimen.sun_move_line_1_p2y);
      this.line1P3y = this.getDimen(R.dimen.sun_move_line_1_p3y);
      this.line2Long = this.getDimen(R.dimen.sun_move_line_2_long);
      this.line2MarginStartX = this.getDimen(R.dimen.sun_move_line_2_margin_start_x);
      this.line2MarginStartY = this.getDimen(R.dimen.sun_move_line_2_margin_start_y);
      this.sunPadding = this.lineBaseSize * 3.0F;
      this.arrowMarginTop = this.getDimen(R.dimen.sun_move_icon_arrow_margin_top);
      this.sunTimeTextBaseLine = this.getDimen(R.dimen.sun_move_sun_time_text_base_line);
      this.sunTimeTextMarginIcon = this.getDimen(R.dimen.sun_move_sun_time_text_margin_icon);
      this.mPaint.setTextSize(this.getDimen(R.dimen.sun_move_sun_time_text_size));
      this.mIconScale = this.getDimen(R.dimen.sun_move_arrow_icon_width) / (float)this.mArrowUp.getIntrinsicWidth();
      this.arrowMarginStart = this.getDimen(R.dimen.sun_move_icon_arrow_up_margin_start);
      this.p0xSmall = this.getDimen(R.dimen.sun_move_line_1_sunset_p0x);
      this.p0xLarge = this.getDimen(R.dimen.sun_move_line_1_sunrise_p0x);
   }

   public void setStyle(int var1) {
      this.style = var1;
   }

   public void setTypeface(Typeface var1) {
      this.mPaint.setTypeface(var1);
   }
}
