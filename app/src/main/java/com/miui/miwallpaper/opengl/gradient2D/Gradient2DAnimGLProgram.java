package com.miui.miwallpaper.opengl.gradient2D;

import android.content.Context;
import android.opengl.GLES30;
import com.miui.miwallpaper.opengl.GlassAnimGLProgram;
import com.miui.miwallpaper.opengl.ordinary.AnimImageGLWallpaper;
import com.miui.wallpaperglassshader.jar.R;

public class Gradient2DAnimGLProgram extends GlassAnimGLProgram {
   public float animSpeed;
   public float[][][][] cColor;
   public float[][][] cOffset;
   public float[][][] cPos;
   public int col;
   public float colorChangeDuration;
   public float[][][] currentColor;
   public float globalStartTime;
   public Gradient2DAnimGLProgram.GridPoint[][] gridPoints;
   public float lightProgress;
   public Gradient2DAnimGLWallpaper mGradient2DGLWallpaper;
   public float offsetRange;
   public Gradient2DAnimGLProgram.Patch[][] patches;
   public int row;
   public float time;
   public float[] uPatchB;
   public float[] uPatchG;
   public float[] uPatchR;
   public float[] uPatchX;
   public float[] uPatchY;

   public Gradient2DAnimGLProgram(Context var1) {
      super(var1);
      float[] var2 = new float[]{0.39F, 0.42F};
      float[] var31 = new float[]{-0.52F, 1.06F};
      float[] var3 = new float[]{1.24F, 1.05F};
      this.cPos = new float[][][]{
         {{-0.14F, -0.03F}, {0.6F, -0.04F}, {1.08F, -0.05F}},
         {{-0.31F, 0.34F}, var2, {1.21F, 0.26F}},
         {{-0.13F, 0.66F}, {0.65F, 0.85F}, {1.3F, 0.66F}},
         {var31, {0.4F, 1.06F}, var3}
      };
      float[] var8 = hexToRgb("#D6DDFF");
      float[] var10 = hexToRgb("#B8C0FF");
      float[] var11 = hexToRgb("#FFE9E5");
      float[] var4 = hexToRgb("#FFD9CC");
      float[] var12 = hexToRgb("#FFB8C2");
      float[] var15 = hexToRgb("#FFF1E5");
      float[] var32 = hexToRgb("#CCDDFF");
      var3 = hexToRgb("#FFF8EB");
      var2 = hexToRgb("#FFDFD1");
      float[] var5 = hexToRgb("#FEE9DA");
      float[] var6 = hexToRgb("#FFEADB");
      float[] var14 = hexToRgb("#FFF2EB");
      float[] var16 = hexToRgb("#D6DDFF");
      float[] var24 = hexToRgb("#B8C0FF");
      float[] var23 = hexToRgb("#FFE9E5");
      float[] var17 = hexToRgb("#FFD9CC");
      float[] var21 = hexToRgb("#A3B2FF");
      float[] var22 = hexToRgb("#FFF1E5");
      float[] var13 = hexToRgb("#CCDDFF");
      float[] var9 = hexToRgb("#FFF8EB");
      float[] var7 = hexToRgb("#FFDFD1");
      float[] var18 = hexToRgb("#FEE9DA");
      float[] var19 = hexToRgb("#FFEADB");
      float[] var20 = hexToRgb("#FFF2EB");
      float[][] var45 = new float[][]{var16, var24, var23};
      float[][] var46 = new float[][]{var17, var21, var22};
      float[][] var52 = new float[][]{var18, var19, var20};
      var24 = hexToRgb("#FFBDDD");
      var21 = hexToRgb("#FFE8E0");
      var20 = hexToRgb("#E6DBFF");
      float[] var30 = hexToRgb("#FFD9CC");
      float[] var28 = hexToRgb("#D1B8FF");
      float[] var29 = hexToRgb("#FFF1E5");
      var18 = hexToRgb("#FFECE5");
      var19 = hexToRgb("#FFBAB3");
      var22 = hexToRgb("#FFDFD1");
      float[] var25 = hexToRgb("#FEE9DA");
      float[] var26 = hexToRgb("#FFEADB");
      float[] var27 = hexToRgb("#FFF2EB");
      float[][] var55 = new float[][]{var30, var28, var29};
      float[][] var54 = new float[][]{var25, var26, var27};
      this.cColor = new float[][][][]{
         {{var8, var10, var11}, {var4, var12, var15}, {var32, var3, var2}, {var5, var6, var14}},
         {var45, var46, {var13, var9, var7}, var52},
         {{var24, var21, var20}, var55, {var18, var19, var22}, var54}
      };
      var4 = new float[]{0.0F, 0.0F};
      var3 = new float[]{0.0F, 0.0F};
      var7 = new float[]{0.0F, 0.1F};
      var8 = new float[]{0.25F, 0.15F};
      var5 = new float[]{0.0F, 0.1F};
      var2 = new float[]{0.2F, 0.1F};
      float[] var33 = new float[]{0.0F, 0.1F};
      var6 = new float[]{0.1F, 0.0F};
      float[][] var43 = new float[][]{var7, var8, {0.0F, 0.1F}};
      float[][] var41 = new float[][]{{0.0F, 0.0F}, var6, {0.0F, 0.0F}};
      this.cOffset = new float[][][]{{var4, {0.1F, 0.0F}, var3}, var43, {var5, var2, var33}, var41};
      this.currentColor = new float[4][3][3];
      this.row = 4;
      this.col = 3;
      this.offsetRange = 0.6F;
      this.time = 0.0F;
      this.lightProgress = 1.0F;
      this.colorChangeDuration = 0.8F;
      this.animSpeed = 0.3F;
      this.globalStartTime = 0.0F;
      this.gridPoints = new Gradient2DAnimGLProgram.GridPoint[4][3];
      this.patches = new Gradient2DAnimGLProgram.Patch[4][3];
      this.uPatchX = new float[96];
      this.uPatchY = new float[96];
      this.uPatchR = new float[96];
      this.uPatchG = new float[96];
      this.uPatchB = new float[96];
      this.initParam();
      this.globalStartTime = (float)System.nanoTime();
   }

   public static float[] hexToRgb(String var0) {
      int var3 = Integer.parseInt(var0.substring(1, 3), 16);
      int var2 = Integer.parseInt(var0.substring(3, 5), 16);
      int var1 = Integer.parseInt(var0.substring(5, 7), 16);
      return new float[]{(float)var3 / 255.0F, (float)var2 / 255.0F, (float)var1 / 255.0F};
   }

   public static float lerp(float var0, float var1, float var2) {
      return var0 + var2 * (var1 - var0);
   }

   public static float sinInRange(float var0, float var1, float var2, float var3, float var4) {
      float var5 = (var1 - var0) / 2.0F;
      return (var1 + var0) / 2.0F + var5 * (float)Math.sin((double)(var4 * var3 + var2));
   }

   public void commonDraw(boolean var1, int var2, boolean var3) {
      this.useCreateGLProgram();
      GLES30.glClear(16384);
      float var4 = ((float)System.nanoTime() - this.globalStartTime) / 1.0E9F;
      this.computeColor(this.animSpeed * var4);
      this.computeGrid(var4 * this.animSpeed);
      this.getPatches();
      this.flattenArray(this.patches);
      GLES30.glUniformMatrix4fv(this.mGradient2DGLWallpaper.uPatchX, 6, false, this.uPatchX, 0);
      GLES30.glUniformMatrix4fv(this.mGradient2DGLWallpaper.uPatchY, 6, false, this.uPatchY, 0);
      GLES30.glUniformMatrix4fv(this.mGradient2DGLWallpaper.uPatchR, 6, false, this.uPatchR, 0);
      GLES30.glUniformMatrix4fv(this.mGradient2DGLWallpaper.uPatchG, 6, false, this.uPatchG, 0);
      GLES30.glUniformMatrix4fv(this.mGradient2DGLWallpaper.uPatchB, 6, false, this.uPatchB, 0);
      GLES30.glBindVertexArray(this.mGradient2DGLWallpaper.mVAO);
      GLES30.glDrawElements(4, this.mGradient2DGLWallpaper.index.length, 5125, 0);
      GLES30.glBindVertexArray(0);
   }

   public void computeColor(float var1) {
      var1 /= this.colorChangeDuration;
      int var5 = (int)Math.floor((double)var1) % 3;

      for (int var2 = 0; var2 < this.row; var2++) {
         for (int var3 = 0; var3 < this.col; var3++) {
            for (int var4 = 0; var4 < 3; var4++) {
               float[] var6 = this.currentColor[var2][var3];
               float[][][][] var7 = this.cColor;
               var6[var4] = lerp(var7[var5][var2][var3][var4], var7[(var5 + 1) % 3][var2][var3][var4], var1 % 1.0F);
            }
         }
      }
   }

   public void computeGrid(float var1) {
      float var4 = 1.0F / ((float)this.row - 1.0F);
      float var3 = 1.0F / ((float)this.col - 1.0F);

      for (int var14 = 0; var14 < this.row; var14++) {
         int var15 = 0;

         while (true) {
            int var16 = this.col;
            if (var15 >= var16) {
               break;
            }

            var16 = var16 * var14 + var15;
            float[] var19 = this.cPos[var14][var15];
            float[] var17 = this.currentColor[var14][var15];
            float[] var18 = this.cOffset[var14][var15];
            float var5 = var19[0];
            float var13 = this.offsetRange;
            float var9 = var18[0];
            float var10 = sinInRange(-1.0F, 1.0F, (float)(var16 + 50), 1.0F, var1);
            float var8 = this.lightProgress;
            float var12 = var19[1];
            float var2 = this.offsetRange;
            float var7 = var18[1];
            float var6 = sinInRange(-1.0F, 1.0F, (float)var16, 1.0F, 1.1F * var1);
            float var11 = this.lightProgress;
            this.gridPoints[var14][var15].set(var5 + var13 * var9 * var10 * var8, var12 + var2 * var7 * var6 * var11, var17[0], var17[1], var17[2], var4, var3);
            var15++;
         }
      }
   }

   public void flattenArray(Gradient2DAnimGLProgram.Patch[][] var1) {
      int var2 = 0;

      for (int var5 = 0; var2 < this.row - 1; var2++) {
         for (int var3 = 0; var3 < this.col - 1; var3++) {
            for (int var4 = 0; var4 < 4; var4++) {
               for (int var6 = 0; var6 < 4; var6++) {
                  float[] var8 = this.uPatchX;
                  Gradient2DAnimGLProgram.Patch var7 = var1[var2][var3];
                  var8[var5] = var7.x[var4][var6];
                  this.uPatchY[var5] = var7.y[var4][var6];
                  this.uPatchR[var5] = var7.r[var4][var6];
                  this.uPatchG[var5] = var7.g[var4][var6];
                  this.uPatchB[var5] = var7.b[var4][var6];
                  var5++;
               }
            }
         }
      }
   }

   public int getFragmentShader() {
      return R.raw.mesh_fragment_shader;
   }

   public AnimImageGLWallpaper getImageGLWallpaper() {
      Gradient2DAnimGLWallpaper var1 = new Gradient2DAnimGLWallpaper(this);
      this.mGradient2DGLWallpaper = var1;
      return var1;
   }

   public void getPatchAttribute(int var1, int var2) {
      Gradient2DAnimGLProgram.GridPoint[][] var13 = this.gridPoints;
      Gradient2DAnimGLProgram.GridPoint[] var14 = var13[var1];
      Gradient2DAnimGLProgram.GridPoint var12 = var14[var2];
      Gradient2DAnimGLProgram.GridPoint[] var16 = var13[var1 + 1];
      Gradient2DAnimGLProgram.GridPoint var38 = var16[var2];
      int var11 = var2 + 1;
      Gradient2DAnimGLProgram.GridPoint var15 = var14[var11];
      Gradient2DAnimGLProgram.GridPoint var17 = var16[var11];
      Gradient2DAnimGLProgram.Patch var39 = this.patches[var1][var2];
      float var8 = var12.x;
      float var6 = var38.x;
      float var5 = var15.x;
      float var9 = var17.x;
      float var4 = var12.dy;
      float var7 = var38.dy;
      float var10 = var15.dy;
      float var3 = var17.dy;
      var39.x = new float[][]{{var8, var6, 0.0F, 0.0F}, {var5, var9, 0.0F, 0.0F}, {var4, var7, 0.0F, 0.0F}, {var10, var3, 0.0F, 0.0F}};
      var8 = var12.y;
      var7 = var38.y;
      var4 = var12.dx;
      var10 = var38.dx;
      var5 = var15.y;
      var9 = var17.y;
      var3 = var15.dx;
      var6 = var17.dx;
      var39.y = new float[][]{{var8, var7, var4, var10}, {var5, var9, var3, var6}, {0.0F, 0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F, 0.0F}};
      var4 = var12.r;
      var3 = var38.r;
      float[] var40 = new float[]{var15.r, var17.r, 0.0F, 0.0F};
      float[] var18 = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      var39.r = new float[][]{{var4, var3, 0.0F, 0.0F}, var40, {0.0F, 0.0F, 0.0F, 0.0F}, var18};
      var4 = var12.g;
      var3 = var38.g;
      var6 = var15.g;
      var5 = var17.g;
      var39.g = new float[][]{{var4, var3, 0.0F, 0.0F}, {var6, var5, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F, 0.0F}, {0.0F, 0.0F, 0.0F, 0.0F}};
      var4 = var12.b;
      var6 = var38.b;
      var5 = var15.b;
      var3 = var17.b;
      float[] var37 = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
      var39.b = new float[][]{{var4, var6, 0.0F, 0.0F}, {var5, var3, 0.0F, 0.0F}, var37, {0.0F, 0.0F, 0.0F, 0.0F}};
   }

   public void getPatches() {
      for (int var1 = 0; var1 < this.row - 1; var1++) {
         for (int var2 = 0; var2 < this.col - 1; var2++) {
            this.getPatchAttribute(var1, var2);
         }
      }
   }

   public int getVertexShader() {
      return R.raw.mesh_vertex_shader;
   }

   public void initParam() {
      for (int var1 = 0; var1 < this.row; var1++) {
         for (int var2 = 0; var2 < this.col; var2++) {
            this.gridPoints[var1][var2] = new Gradient2DAnimGLProgram.GridPoint(Gradient2DAnimGLProgram.this);
            this.patches[var1][var2] = new Gradient2DAnimGLProgram.Patch(Gradient2DAnimGLProgram.this);
         }
      }
   }

   public class GridPoint {
      public float b;
      public float dx;
      public float dy;
      public float g;
      public float r;
      public final Gradient2DAnimGLProgram this$0;
      public float x;
      public float y;

      public GridPoint(Gradient2DAnimGLProgram var1) {
         this.this$0 = var1;
      }

      public void set(float var1, float var2, float var3, float var4, float var5, float var6, float var7) {
         this.x = var1;
         this.y = var2;
         this.r = var3;
         this.g = var4;
         this.b = var5;
         this.dx = var6;
         this.dy = var7;
      }
   }

   public class Patch {
      public float[][] b;
      public float[][] g;
      public float[][] r;
      public final Gradient2DAnimGLProgram this$0;
      public float[][] x;
      public float[][] y;

      public Patch(Gradient2DAnimGLProgram var1) {
         this.this$0 = var1;
      }
   }
}
