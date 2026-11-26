package com.miui.clock.module;

public abstract class RotateFontStyle extends BaseFontStyle {
   public int[][][] rotateMinus;
   public int[][][] rotatePlus;

   public int[] getFontRotateValue(int var1, float var2) {
      int[][] var14;
      if (var2 < 0.0F) {
         int[][][] var5 = this.rotateMinus;
         if (var5 == null || var5.length < var1) {
            return null;
         }

         var14 = var5[var1];
      } else {
         int[][][] var15 = this.rotatePlus;
         if (var15 == null || var15.length < var1) {
            return null;
         }

         var14 = var15[var1];
      }

      if (var14 == null) {
         return null;
      } else {
         var1 = Math.abs((int)var2);
         var2 = Math.abs(var2) - (float)var1;
         if (var2 != 0.0F) {
            int var3 = var14.length;
            int var4 = var1 + 1;
            if (var3 > var4 && var14[0].length >= 2) {
               int[] var6 = var14[var4];
               var3 = var6[0];
               int[] var16 = var14[var1];
               var1 = var16[0];
               var4 = (int)((float)(var3 - var1) * var2 + (float)var1);
               var3 = var6[1];
               var1 = var16[1];
               return new int[]{var4, (int)(var2 * (float)(var3 - var1) + (float)var1)};
            } else {
               return null;
            }
         } else {
            return var14.length > var1 ? var14[var1] : null;
         }
      }
   }
}
