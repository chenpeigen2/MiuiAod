package com.miui.clock.tiny.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Color;
import android.graphics.PorterDuff.Mode;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;
import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;
import com.miui.clock.tiny.R;
import com.miui.clock.tiny.Util;
import com.miui.clock.tiny.model.CameraBean;
import com.miui.clock.tiny.utils.DeviceConfig;
import com.miui.clock.tiny.utils.MiuiBlurUtils;

public class CameraView extends FrameLayout {
   public static final int DEFAULT_CAMERA_BG_COLOR = Color.parseColor("#ffffff");
   public static final int DEFAULT_CAMERA_ICON_COLOR_BLACK = Color.parseColor("#000000");
   public static final int DEFAULT_CAMERA_ICON_COLOR_WHITE = Color.parseColor("#ffffff");
   public static final int TINY_KG_EDIT_PAGE_DARK = Color.parseColor("#33000000");
   public static final int TINY_KG_EDIT_PAGE_WHITE = Color.parseColor("#33FFFFFF");
   public Configuration currentConfiguration;
   public CameraBean mCameraBean;
   public ImageView mCameraBg;
   public ImageView mCameraIcon;
   public ImageView mCameraTwoCircle;
   public Context mContext;
   public Drawable mDrawableCameraTwoCircle;
   public float mRadio = 1.0F;
   public int mRotation = 0;
   public int mType = 2;

   public CameraView(Context var1) {
      this(var1, null);
   }

   public CameraView(Context var1, @Nullable AttributeSet var2) {
      super(var1, var2);
      this.mContext = var1;
      this.currentConfiguration = this.getResources().getConfiguration();
      this.initView();
   }

   private int getCarmaResourceID() {
      return DeviceConfig.isN8() ? R.drawable.tiny_image_camera_n8 : R.drawable.tiny_image_camera_o8;
   }

   private int getCurrentRotation() {
      return this.mRotation;
   }

   private void setCameraTwoCircleStyle(int var1) {
      if (var1 == 3) {
         if (this.mRotation == 2) {
            this.mCameraTwoCircle.setImageDrawable(this.getResources().getDrawable(this.getCarmaResourceID()));
            this.mCameraTwoCircle.animate().rotation(180.0F).setDuration(0L);
         } else {
            this.mCameraTwoCircle.setImageDrawable(this.getResources().getDrawable(this.getCarmaResourceID()));
            this.mCameraTwoCircle.animate().rotation(0.0F).setDuration(0L);
         }
      } else {
         CameraBean var3 = this.mCameraBean;
         boolean var2;
         if (var3 != null) {
            var2 = var3.isCameraBlockAreaWallpaperDark();
         } else {
            var2 = false;
         }

         Drawable var5 = this.mDrawableCameraTwoCircle;
         if (var2) {
            var1 = TINY_KG_EDIT_PAGE_WHITE;
         } else {
            var1 = TINY_KG_EDIT_PAGE_DARK;
         }

         var5.setColorFilter(var1, Mode.SRC_IN);
         this.mCameraTwoCircle.setImageDrawable(this.mDrawableCameraTwoCircle);
      }
   }

   public void changeRotation(int var1) {
      if (this.mCameraTwoCircle != null) {
         this.mRotation = var1;
         this.updateCameraTwoCircleParams();
         this.setCameraTwoCircleStyle(this.getType());
         StringBuilder var2 = new StringBuilder();
         var2.append("camera view rotation changed to ");
         var2.append(this.mRotation);
         Log.d("TinyMiuiClockView.CameraView", var2.toString());
      }
   }

   public final void changeRotationIfNeed(int var1) {
      if (var1 != 0) {
         this.changeRotation(var1);
      }
   }

   public CameraBean getCameraBean() {
      return this.mCameraBean;
   }

   public final float getDimen(int var1) {
      return (float)this.mContext.getResources().getDimensionPixelSize(var1) * this.mRadio;
   }

   public int getType() {
      return this.mType;
   }

   public void init(CameraBean var1) {
      if (var1 != null) {
         this.mCameraBean = var1;
         this.setType(var1.getType());
         this.setScaleRadio(var1.getScale());
         this.setCameraTwoCircleStyle(this.getType());
         this.changeRotationIfNeed(this.mRotation);
         Log.d("TinyMiuiClockView.CameraView", var1.toString());
         MiuiBlurUtils.clearMemberBlendColor(this.mCameraBg);
         if (var1.isCameraIconBgBlur() && DeviceConfig.supportBackgroundBlur(this.getContext())) {
            MiuiBlurUtils.setContainerPassBlur(this, this.mContext.getResources().getDimensionPixelSize(R.dimen.tiny_camera_blur_radius));
            boolean var2 = var1.isDeepCameraWallpaper();
            this.mCameraIcon.getDrawable().setTint(var1.getCameraIconColor());
            if (Util.isPetsTemplate(var1.getTemplateId())) {
               MiuiBlurUtils.setCameraBlendColors(this.mCameraBg, Color.parseColor("#33878787"), 19, Color.parseColor("#4dffffff"), 3);
            } else if (var2) {
               MiuiBlurUtils.setCameraBlendColors(this.mCameraBg, Color.parseColor("#b2797979"), 18, Color.parseColor("#99ffffff"), 3);
            } else {
               MiuiBlurUtils.setCameraBlendColors(this.mCameraBg, Color.parseColor("#75737373"), 18, Color.parseColor("#8a262626"), 3);
            }
         } else {
            if (var1.getCameraIconColor() != 0) {
               this.mCameraIcon.getDrawable().setTint(var1.getCameraIconColor());
            } else {
               this.mCameraIcon.getDrawable().setTint(DEFAULT_CAMERA_ICON_COLOR_BLACK);
            }

            if (var1.getCameraIconBgColor() != 0) {
               this.mCameraBg.getDrawable().setTint(var1.getCameraIconBgColor());
            } else {
               this.mCameraBg.getDrawable().setTint(DEFAULT_CAMERA_BG_COLOR);
            }
         }
      }
   }

   public final void initLayoutParams() {
      FrameLayout.LayoutParams var5 = (FrameLayout.LayoutParams)this.mCameraBg.getLayoutParams();
      FrameLayout.LayoutParams var4 = (FrameLayout.LayoutParams)this.mCameraIcon.getLayoutParams();
      int var2 = R.dimen.camera_margin_bottom;
      var5.bottomMargin = (int)this.getDimen(var2);
      int var1 = R.dimen.camera_margin_start;
      var5.setMarginStart((int)this.getDimen(var1));
      int var3 = R.dimen.tiny_camera_icon_bg_size;
      var5.height = (int)this.getDimen(var3);
      var5.width = (int)this.getDimen(var3);
      var4.bottomMargin = (int)this.getDimen(var2);
      var4.setMarginStart((int)this.getDimen(var1));
      var4.height = (int)this.getDimen(var3);
      var4.width = (int)this.getDimen(var3);
      this.updateCameraTwoCircleParams();
      this.mCameraBg.setLayoutParams(var5);
      this.mCameraIcon.setLayoutParams(var4);
   }

   public final void initView() {
      this.removeAllViews();
      View var2 = LayoutInflater.from(this.mContext).inflate(R.layout.layout_camera_view, this, false);
      this.mCameraIcon = var2.findViewById(R.id.camera_icon);
      this.mCameraBg = var2.findViewById(R.id.camera_bg);
      ImageView var1 = var2.findViewById(R.id.camera_two_circle);
      this.mCameraTwoCircle = var1;
      var1.setScaleType(ScaleType.FIT_CENTER);
      this.mDrawableCameraTwoCircle = ContextCompat.getDrawable(this.mContext, R.drawable.shape_camera_two_circle);
      this.addView(var2);
      this.changeRotation(this.mRotation);
   }

   @Override
   public void onConfigurationChanged(Configuration var1) {
      super.onConfigurationChanged(var1);
      Configuration var2 = this.currentConfiguration;
      if (var2 != null && (var1.diff(var2) & 4096) != 0) {
         this.initView();
         this.init(this.mCameraBean);
      }
   }

   @Override
   public boolean onTouchEvent(MotionEvent var1) {
      return super.onTouchEvent(var1);
   }

   public void setScaleRadio(float var1) {
      this.mRadio = var1;
      if (var1 == 0.0F) {
         this.mRadio = 1.0F;
      }

      this.initLayoutParams();
   }

   public void setType(int var1) {
      this.mType = var1;
   }

   public final void updateCameraTwoCircleParams() {
      FrameLayout.LayoutParams var5 = (FrameLayout.LayoutParams)this.mCameraTwoCircle.getLayoutParams();
      int var1;
      if (DeviceConfig.isN8()) {
         var1 = R.dimen.camera_two_circle_margin_n8_top_bottom_0;
      } else {
         var1 = R.dimen.camera_two_circle_margin_o8_top_bottom_0;
      }

      int var2;
      if (DeviceConfig.isN8()) {
         var2 = R.dimen.tiny_camera_two_circle_n8_width;
      } else {
         var2 = R.dimen.tiny_camera_two_circle_o8_width;
      }

      int var3;
      if (DeviceConfig.isN8()) {
         var3 = R.dimen.tiny_camera_two_circle_n8_height;
      } else {
         var3 = R.dimen.tiny_camera_two_circle_o8_height;
      }

      int var4 = this.mRotation;
      if (var4 == 0) {
         var5.gravity = 8388659;
         var5.topMargin = (int)this.getDimen(var1);
         var5.setMarginStart((int)this.getDimen(R.dimen.camera_two_circle_margin_start_0));
      } else if (var4 == 2) {
         var5.gravity = 8388693;
         var5.bottomMargin = (int)this.getDimen(var1);
         var5.setMarginEnd((int)this.getDimen(R.dimen.camera_two_circle_margin_start_0));
      }

      var5.width = (int)this.getDimen(var2);
      var5.height = (int)this.getDimen(var3);
      this.mCameraTwoCircle.setLayoutParams(var5);
   }
}
