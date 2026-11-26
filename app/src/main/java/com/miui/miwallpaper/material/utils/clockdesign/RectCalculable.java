package com.miui.miwallpaper.material.utils.clockdesign;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.util.Log;
import com.miui.miwallpaper.material.utils.PartRectColorUtils;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo.ClassicDesign;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo.ClockDesign;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo.MagazineDesign;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo.OversizeACapsuleDesign;
import com.miui.miwallpaper.material.utils.clockdesign.ClockDesignInfo.RhombusDesign;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public enum RectCalculable {
   CLASSIC("classic") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         var7 = (float)((int)(var7 - var9));
         ClassicDesign var16 = ClockDesignInfo.CLASSIC_CLOCK_DESIGN;
         int var12 = (int)(var16.top * var7 / var11);
         var2 = (int)(var7 * var16.bottom / var11);
         int var13 = (int)((var6 - var8) * var16.width / var10);
         Rect var17 = new Rect(0, var12, var13, var2);
         if (var8 < 1.0F) {
            if (var9 > 1.0F) {
               int var14 = (int)(var9 / 2.0F);
               var17.set(0, var12 + var14, var13, var14 + var2);
            }
         } else {
            var13 = (int)(var8 / 2.0F);
            var17.set(var13, var12, (int)(var6 - (float)var13), var2);
         }

         PartRectColorUtils.setClockStyleRect(var1, var17);
      }
   },
   CLASSIC_MAX("classic_max") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         int[] var12 = RectCalculable.computeClassicMaxClockPosition(var1, var2, var6, var10, var11, var8, var9, var6 - var8, var7 - var9);
         PartRectColorUtils.setClockStyleRect(var1, new Rect(var12[0], var12[1], var12[2], var12[3]));
      }

      @Override
      public ClockDesign getDesignParams(int var1, boolean var2, int var3) {
         if (var1 != 2) {
            if (var1 != 4) {
               return ClockDesignInfo.CLASSIC_MAX_CLOCK_DESIGN;
            } else {
               return var2 ? ClockDesignInfo.CLASSIC_MAX_CLOCK_DESIGN_PAD_LANSCAPE : ClockDesignInfo.CLASSIC_MAX_CLOCK_DESIGN_PAD;
            }
         } else {
            return var2 ? ClockDesignInfo.CLASSIC_MAX_CLOCK_DESIGN_FOLD_LANSCAPE : ClockDesignInfo.CLASSIC_MAX_CLOCK_DESIGN_FOLD;
         }
      }
   },
   CLASSIC_PLUS("classic_plus") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         var7 = (float)((int)(var7 - var9));
         ClassicDesign var17 = ClockDesignInfo.CLASSIC_PLUS_DESIGN;
         int var12 = (int)(var17.top * var7 / var11);
         int var14 = (int)(var7 * var17.bottom / var11);
         var7 = (float)((int)((var6 - var8) * var17.width / var10));
         var2 = (int)(var6 - var7) / 2;
         int var13 = (int)(var6 + var7) / 2;
         Rect var18 = new Rect(var2, var12, var13, var14);
         if (var8 < 1.0F && var9 > 1.0F) {
            int var15 = (int)(var9 / 2.0F);
            var18.set(var2, var12 + var15, var13, var14 + var15);
         }

         PartRectColorUtils.setClockStyleRect(var1, var18);
      }
   },
   DEPTH_PETS("depth_pets") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   DOODLE("doodle") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         if (PartRectColorUtils.getWallpaperEffectType(var3, 2) == 0) {
            PartRectColorUtils.computeCommonStatusBarRect(var1, var6, var7, var8, var9, var10, var11, ClockDesignInfo.STATUS_BAR_DESIGN);
         }

         PartRectColorUtils.computeIconAndFingerPrintRect(var1, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeFullImageRect(var6, var7, var8, var9);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   EASTERN_A("eastern_a") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         RectCalculable.computeEasternImageRect(var1, var2, var5, var4, var6, var7, var8, var9, var10, var11);
      }

      @Override
      public ClockDesign getDesignParams(int var1, boolean var2, int var3) {
         if (var1 != 2) {
            if (var1 != 4) {
               return ClockDesignInfo.EASTERN_A_CLOCK_DESIGN;
            } else {
               return var2 ? ClockDesignInfo.EASTERN_A_CLOCK_DESIGN_PAD_LANDSCAPE : ClockDesignInfo.EASTERN_A_CLOCK_DESIGN_PAD;
            }
         } else {
            return var2 ? ClockDesignInfo.EASTERN_A_CLOCK_DESIGN_FOLD_LANDSCAPE : ClockDesignInfo.EASTERN_A_CLOCK_DESIGN_FOLD;
         }
      }
   },
   EASTERN_B("eastern_b") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         RectCalculable.computeEasternImageRect(var1, var2, var5, var4, var6, var7, var8, var9, var10, var11);
      }

      @Override
      public ClockDesign getDesignParams(int var1, boolean var2, int var3) {
         if (var1 != 2) {
            if (var1 != 4) {
               return ClockDesignInfo.EASTERN_B_CLOCK_DESIGN;
            } else {
               return var2 ? ClockDesignInfo.EASTERN_B_CLOCK_DESIGN_PAD_LANDSCAPE : ClockDesignInfo.EASTERN_B_CLOCK_DESIGN_PAD;
            }
         } else {
            return var2 ? ClockDesignInfo.EASTERN_B_CLOCK_DESIGN_FOLD_LANDSCAPE : ClockDesignInfo.EASTERN_B_CLOCK_DESIGN_FOLD;
         }
      }
   },
   EASTERN_C("eastern_c") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         RectCalculable.computeEasternImageRect(var1, var2, var5, var4, var6, var7, var8, var9, var10, var11);
      }

      @Override
      public ClockDesign getDesignParams(int var1, boolean var2, int var3) {
         StringBuilder var4 = new StringBuilder();
         var4.append("EASTERN_C getDesignParams: style");
         var4.append(var3);
         Log.d("RectCalculable", var4.toString());
         if (var3 == 1) {
            if (var1 != 2) {
               if (var1 != 4) {
                  return ClockDesignInfo.EASTERN_C_CLOCK_DESIGN;
               } else {
                  return var2 ? ClockDesignInfo.EASTERN_C_CLOCK_DESIGN_PAD_LANDSCAPE : ClockDesignInfo.EASTERN_C_CLOCK_DESIGN_PAD;
               }
            } else {
               return var2 ? ClockDesignInfo.EASTERN_C_CLOCK_DESIGN_FOLD_LANDSCAPE : ClockDesignInfo.EASTERN_C_CLOCK_DESIGN_FOLD;
            }
         } else if (var1 != 2) {
            if (var1 != 4) {
               return ClockDesignInfo.EASTERN_C_CLOCK_DESIGN2;
            } else {
               return var2 ? ClockDesignInfo.EASTERN_C_CLOCK_DESIGN2_PAD_LANDSCAPE : ClockDesignInfo.EASTERN_C_CLOCK_DESIGN2_PAD;
            }
         } else {
            return var2 ? ClockDesignInfo.EASTERN_C_CLOCK_DESIGN2_FOLD_LANDSCAPE : ClockDesignInfo.EASTERN_C_CLOCK_DESIGN2_FOLD;
         }
      }
   },
   MAGAZINE_A("magazine_a") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         int var17 = (int)(var6 - var8);
         int var16 = (int)(var7 - var9);
         int var15 = var5[0];
         int var14 = var5[1];
         if (var15 == -1 || var14 == -1) {
            int[] var20 = PartRectColorUtils.getCurrentLockScreenInfo(var3);
            var15 = var20[0];
            var14 = var20[1];
            StringBuilder var22 = new StringBuilder();
            var22.append("MAGAZINE_A computeImageRect: clockTypeInfo");
            var22.append(Arrays.toString(var20));
            Log.d("RectCalculable", var22.toString());
         }

         float var13 = (float)var17;
         float var12 = (float)var16;
         int[] var21 = RectCalculable.computeMagazineAPosition("clockStyle", var1, var2, var15, var6, var7, var10, var11, var13, var12);
         byte var25;
         switch (var14) {
            case 102:
            case 105:
               var25 = 3;
               break;
            case 103:
            default:
               var25 = 1;
               break;
            case 104:
            case 106:
               var25 = 2;
         }

         var5 = RectCalculable.computeMagazineAPosition("", var1, var2, var25, var6, var7, var10, var11, var13, var12);
         Rect var23 = new Rect(var21[0], var21[1], var21[2], var21[3]);
         Rect var18 = new Rect(var5[0], var5[1], var5[2], var5[3]);
         if (var8 < 1.0F && var9 > 1.0F) {
            var2 = (int)(var9 / 2.0F);
            var23.set(var21[0], var21[1] + var2, var21[2], var21[3] + var2);
            var18.set(var5[0], var5[1] + var2, var5[2], var5[3] + var2);
         }

         PartRectColorUtils.setMagazineScriptRect(var1, var18);
         PartRectColorUtils.setClockStyleRect(var1, var23);
      }
   },
   MAGAZINE_B("magazine_b") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         var2 = (int)(var7 - var9);
         int var15 = (int)(var6 - var8);
         var7 = (float)var2;
         MagazineDesign var22 = ClockDesignInfo.MAGAZINE_B_CLOCK_DESIGN;
         int var13 = (int)(var22.top * var7 / var11);
         int var14 = (int)(var22.height * var7 / var11) + var13;
         MagazineDesign var23 = ClockDesignInfo.MAGAZINE_B_SCRIPT_DESIGN;
         int var12 = (int)(var23.top * var7 / var11);
         var2 = var12;
         if (!var1) {
            var2 = var12;
            if (PartRectColorUtils.isPad()) {
               var2 = (int)(ClockDesignInfo.MAGAZINE_B_SCRIPT_DESIGN_PAD.top * var7 / var11);
            }
         }

         var12 = (int)(var7 * var23.height / var11) + var2;
         var7 = (float)((int)((float)var15 * var23.width / var10));
         int var16 = (int)((var6 - var7) / 2.0F);
         int var18 = (int)((var7 + var6) / 2.0F);
         var15 = (int)var6;
         Rect var24 = new Rect(0, var13, var15, var14);
         Rect var25 = new Rect(var16, var2, var18, var12);
         if (var8 < 1.0F) {
            if (var9 > 1.0F) {
               int var17 = (int)(var9 / 2.0F);
               var24.set(0, var13 + var17, var15, var14 + var17);
               var25.set(var16, var2 + var17, var18, var12 + var17);
            }
         } else {
            var2 = (int)(var8 / 2.0F);
            var24.set(var2, var13, (int)(var6 - (float)var2), var14);
         }

         PartRectColorUtils.setMagazineScriptRect(var1, var25);
         PartRectColorUtils.setClockStyleRect(var1, var24);
      }
   },
   MAGAZINE_C("magazine_c") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   OVERSIZE_A("oversize_a") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         var2 = (int)(var7 - var9);
         float var12 = (float)((int)(var6 - var8));
         OversizeACapsuleDesign var15 = ClockDesignInfo.OVERSIZE_A_CAPSULE_DESIGN;
         float var13 = (float)((int)(var12 * var15.width / var10));
         var12 = (float)((int)((float)var2 * var15.height / var11));
         PartRectColorUtils.setOversizeCapsuleRect(var1, new Rect((int)(var6 - var13), 0, (int)var6, (int)var12));
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   OVERSIZE_B("oversize_b") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   PAD_EXCLUSIVE_A("pad_exclusive_a") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   PAD_EXCLUSIVE_B("pad_exclusive_b") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   PAD_EXCLUSIVE_C("pad_exclusive_c") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   },
   RHOMBUS("rhombus") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         RhombusDesign var15 = ClockDesignInfo.RHOMBUS_CLOCK_DESIGN;
         var2 = (int)((var6 - var8) * var15.width / var10);
         var8 = (float)((int)((var7 - var9) * var15.height / var11));
         int var13 = (int)(var7 - var8) / 2;
         int var12 = (int)(var7 + var8) / 2;
         var7 = (float)var2;
         PartRectColorUtils.setClockStyleRect(var1, new Rect((int)(var6 - var7) / 2, var13, (int)(var6 + var7) / 2, var12));
      }
   },
   SMART_FRAME("smart_frame") {
      @Override
      public void computeImageRect(
         boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
      ) {
         super.computeImageRect(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
         PartRectColorUtils.computeCommonClockStyleRect(var1, var6, var7, var8, var9, var10, var11);
      }
   };

   public static final Map<String, RectCalculable> TYPE_CACHE = new HashMap<>(values().length);
   public final String type;

   static {
      int var0 = 0;
      RectCalculable[] var3 = values();

      for (int var1 = var3.length; var0 < var1; var0++) {
         RectCalculable var2 = var3[var0];
         TYPE_CACHE.put(var2.getType(), var2);
      }
   }

   RectCalculable(String var3) {
      this.type = var3;
   }

   public static int[] centerHorizontallyCalculable(
      String var0, boolean var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      ClockDesign var11 = fromType(var0).getDesignParams(var2, var1, var3);
      if (var11 == null) {
         return new int[0];
      } else {
         var7 = var11.top * var10 / var6;
         var8 /= 2.0F;
         var5 = (float)((int)(var9 * var11.width / var5));
         var6 = var11.bottom * var10 / var6;
         var2 = (int)((var4 - var5) / 2.0F);
         var3 = (int)((float)var2 + var5);
         return new int[]{var2, (int)(var7 + var8), var3, (int)(var6 + var8)};
      }
   }

   public static int[] computeClassicMaxClockPosition(
      boolean var0, int var1, float var2, float var3, float var4, float var5, float var6, float var7, float var8
   ) {
      return centerHorizontallyCalculable("classic_max", var0, var1, -1, var2, var3, var4, var5, var6, var7, var8);
   }

   public static int[] computeEasternClockPosition(
      String var0, boolean var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9, float var10
   ) {
      return centerHorizontallyCalculable(var0, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public static void computeEasternImageRect(
      boolean var0, int var1, int[] var2, String var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      int var10 = (int)(var5 - var7);
      int var11 = (int)(var4 - var6);
      var2 = computeEasternClockPosition(var3, var0, var1, var2[0], var4, var8, var9, var6, var7, (float)var11, (float)var10);
      PartRectColorUtils.setClockStyleRect(var0, new Rect(var2[0], var2[1], var2[2], var2[3]));
   }

   public static int[] computeMagazineAPosition(
      String var0, boolean var1, int var2, int var3, float var4, float var5, float var6, float var7, float var8, float var9
   ) {
      MagazineDesign var14 = ClockDesignInfo.MAGAZINE_A_SCRIPT_DESIGN;
      var5 = var14.top;
      float var10 = var14.height;
      float var11 = var14.width;
      if ("clockStyle".equals(var0)) {
         MagazineDesign var15 = ClockDesignInfo.MAGAZINE_A_CLOCK_DESIGN;
         var10 = var15.height;
         var11 = var15.width;
         if (var2 != 2) {
            if (var2 != 4) {
               var5 = var15.top;
            } else if (var1) {
               var5 = ClockDesignInfo.MAGAZINE_A_CLOCK_DESIGN_PAD_LANDSCAPE.top;
            } else {
               var5 = ClockDesignInfo.MAGAZINE_A_CLOCK_DESIGN_PAD.top;
            }
         } else if (var1) {
            var5 = ClockDesignInfo.MAGAZINE_A_CLOCK_DESIGN_FOLD_LANDSCAPE.top;
         } else {
            var5 = ClockDesignInfo.MAGAZINE_A_CLOCK_DESIGN_FOLD.top;
         }
      }

      var5 = var5 * var9 / var7;
      int var13 = (int)(var9 * var10 / var7 + var5);
      var6 = (float)((int)(var8 * var11 / var6));
      int var12 = (int)var4;
      if (var3 != 2) {
         if (var3 != 3) {
            var3 = (int)var6;
            var2 = 0;
         } else {
            var2 = (int)(var4 - var6);
            var3 = var12;
         }
      } else {
         var2 = (int)((var4 - var6) / 2.0F);
         var3 = (int)((var4 + var6) / 2.0F);
      }

      return new int[]{var2, (int)var5, var3, var13};
   }

   public static RectCalculable fromType(String var0) {
      return TextUtils.isEmpty(var0) ? CLASSIC : TYPE_CACHE.getOrDefault(var0, CLASSIC);
   }

   public void computeImageRect(
      boolean var1, int var2, Context var3, String var4, int[] var5, float var6, float var7, float var8, float var9, float var10, float var11
   ) {
      PartRectColorUtils.computeCommonStatusBarRect(var1, var6, var7, var8, var9, var10, var11, ClockDesignInfo.STATUS_BAR_DESIGN);
      PartRectColorUtils.computeIconAndFingerPrintRect(var1, var6, var7, var8, var9, var10, var11);
      PartRectColorUtils.computeFullImageRect(var6, var7, var8, var9);
   }

   public ClockDesign getDesignParams(int var1, boolean var2, int var3) {
      return null;
   }

   public String getType() {
      return this.type;
   }
}
