package com.miui.support.cardview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Path.Direction;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewOutlineProvider;
import java.lang.reflect.InvocationTargetException;
import miuix.device.DeviceUtils;
import miuix.reflect.ReflectionHelper;
import miuix.smooth.SmoothContainerDrawableForCardView;

public class CardView extends androidx.cardview.widget.CardView {
   public Path mClipPath;
   public RectF mLayer = new RectF();
   public int mStrokeColor;
   public int mStrokeWidth;
   public boolean mUseSmooth;

   public CardView(Context var1) {
      this(var1, null);
   }

   public CardView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.cardViewStyle);
   }

   @SuppressLint({"CustomViewStyleable"})
   public CardView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mClipPath = new Path();
      TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.CardView, var3, 0);
      var3 = var6.getResourceId(R.styleable.CardView_outlineStyle, -1);
      if (var3 != -1) {
         TypedArray var5 = var1.obtainStyledAttributes(var3, R.styleable.OutlineProvider);
         String var4 = var5.getString(R.styleable.OutlineProvider_android_name);
         if (!TextUtils.isEmpty(var4)) {
            this.setOutlineProviderFromAttribute(var1, var4, var3);
         }

         var5.recycle();
      }

      this.mUseSmooth = var6.getBoolean(R.styleable.CardView_miuix_useSmooth, true);
      if (this.checkNeedSmooth()) {
         this.setSmoothCornerEnable(true);
      }

      this.setStrokeWidth(var6.getDimensionPixelSize(R.styleable.CardView_miuix_strokeWidth, 0));
      this.setStrokeColor(var6.getColor(R.styleable.CardView_miuix_strokeColor, 0));
      var6.recycle();
      this.updateBackground();
   }

   private boolean checkNeedSmooth() {
      return !this.isCommonLiteStrategy() && this.mUseSmooth;
   }

   private Drawable getOriginalBackground() {
      Drawable var2 = this.getBackground();
      Drawable var1 = var2;
      if (var2 instanceof SmoothContainerDrawableForCardView) {
         var1 = ((SmoothContainerDrawableForCardView)var2).getChildDrawable();
      }

      return var1;
   }

   private boolean isCommonLiteStrategy() {
      return DeviceUtils.isMiuiLiteV2() || DeviceUtils.isLiteV1StockPlus();
   }

   private void setOutlineProviderFromAttribute(Context var1, String var2, int var3) {
      Class var4;
      try {
         var4 = Class.forName(var2).asSubclass(ViewOutlineProvider.class);
      } catch (ClassNotFoundException var8) {
         throw new NoClassDefFoundError(var2);
      }

      try {
         this.setOutlineProvider((ViewOutlineProvider)var4.getConstructor(Context.class, int.class).newInstance(var1, var3));
      } catch (IllegalAccessException | NoSuchMethodException var6) {
         try {
            this.setOutlineProvider((ViewOutlineProvider)var4.getConstructor().newInstance());
         } catch (IllegalAccessException | InstantiationException | InvocationTargetException | NoSuchMethodException var5) {
            throw new RuntimeException(var5);
         }
      } catch (InvocationTargetException | InstantiationException var7) {
         throw new RuntimeException(var7);
      }
   }

   private void setSmoothCornerEnable(boolean var1) {
      try {
         ReflectionHelper.invoke(View.class, this, "setSmoothCornerEnabled", new Class[]{boolean.class}, var1);
      } catch (Exception var4) {
         StringBuilder var2 = new StringBuilder();
         var2.append("setSmoothCornerEnabled failed:");
         var2.append(var4.getMessage());
         Log.e("MiuiX.CardView", var2.toString());
      }
   }

   public int getStrokeColor() {
      return this.mStrokeColor;
   }

   public int getStrokeWidth() {
      return this.mStrokeWidth;
   }

   @Override
   public void onDraw(Canvas var1) {
      this.mClipPath.reset();
      this.mLayer.left = (float)this.getPaddingLeft();
      this.mLayer.top = (float)this.getPaddingTop();
      this.mLayer.right = (float)(this.getWidth() - this.getPaddingRight());
      this.mLayer.bottom = (float)(this.getHeight() - this.getPaddingBottom());
      this.mClipPath.addRoundRect(this.mLayer, this.getRadius(), this.getRadius(), Direction.CW);
      var1.clipPath(this.mClipPath);
      super.onDraw(var1);
   }

   @Override
   public void setRadius(float var1) {
      super.setRadius(var1);
      this.updateBackground();
   }

   public void setStrokeColor(int var1) {
      if (this.mStrokeColor != var1) {
         this.mStrokeColor = var1;
         this.updateBackground();
      }
   }

   public void setStrokeWidth(int var1) {
      if (this.mStrokeWidth != var1) {
         this.mStrokeWidth = var1;
         this.updateBackground();
      }
   }

   public final void updateBackground() {
      Drawable var2 = this.getOriginalBackground();
      SmoothContainerDrawableForCardView var1 = new SmoothContainerDrawableForCardView();
      var1.setChildDrawable(var2);
      var1.setCornerRadius(this.getRadius());
      var1.setStrokeWidth(this.getStrokeWidth());
      var1.setStrokeColor(this.getStrokeColor());
      this.setBackground(var1);
   }
}
