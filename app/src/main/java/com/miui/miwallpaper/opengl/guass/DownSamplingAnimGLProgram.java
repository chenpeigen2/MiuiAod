/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.content.Context
 *  android.opengl.GLES30
 *  com.miui.miwallpaper.opengl.GlassAnimGLProgram
 *  com.miui.miwallpaper.opengl.ImageGLProgram
 *  com.miui.miwallpaper.opengl.guass.DownSamplingAnimGLWallpaper
 *  com.miui.miwallpaper.opengl.ordinary.AnimImageGLProgram
 *  com.miui.miwallpaper.opengl.ordinary.AnimImageGLWallpaper
 *  effect_engine.utils.FBO
 */
package com.miui.miwallpaper.opengl.guass;

import android.content.Context;
import android.opengl.GLES30;
import com.miui.miwallpaper.opengl.GlassAnimGLProgram;
import com.miui.miwallpaper.opengl.ImageGLProgram;
import com.miui.miwallpaper.opengl.guass.DownSamplingAnimGLWallpaper;
import com.miui.miwallpaper.opengl.ordinary.AnimImageGLProgram;
import com.miui.miwallpaper.opengl.ordinary.AnimImageGLWallpaper;
import com.miui.wallpaperglassshader.jar.R;
import effect_engine.utils.FBO;

public class DownSamplingAnimGLProgram
extends GlassAnimGLProgram {
    public boolean isNeedReverse = true;
    public DownSamplingAnimGLWallpaper mDownSamplingAnimGLWallpaper;
    public FBO mFBO1;
    public float mScale;

    public DownSamplingAnimGLProgram(Context context) {
        super(context);
    }

    public void commonDraw(boolean bl, int n, boolean bl2) {
        this.useCreateGLProgram();
        GLES30.glClear((int)16384);
        GLES30.glUniformMatrix4fv((int)this.mDownSamplingAnimGLWallpaper.uMVPMatrix, (int)1, (boolean)false, (float[])((AnimImageGLProgram)this).mMVPMatrix, (int)0);
        int n2 = this.mDownSamplingAnimGLWallpaper.uScaleOffset;
        float f = ((AnimImageGLProgram)this).mScaleX;
        float f2 = 1.0f;
        float f3 = f;
        if (f <= 0.0f) {
            f3 = 1.0f;
        }
        if (!((f = ((AnimImageGLProgram)this).mScaleY) <= 0.0f)) {
            f2 = f;
        }
        GLES30.glUniform4f((int)n2, (float)f3, (float)f2, (float)((AnimImageGLProgram)this).mTranslateX, (float)((AnimImageGLProgram)this).mTranslateY);
        GLES30.glUniform1f((int)this.mDownSamplingAnimGLWallpaper.uScale, (float)this.mScale);
        FBO fBO = this.mFBO1;
        if (fBO != null) {
            GLES30.glUniform2f((int)this.mDownSamplingAnimGLWallpaper.uResolution, (float)fBO.getWidth(), (float)this.mFBO1.getHeight());
        } else {
            GLES30.glUniform2f((int)this.mDownSamplingAnimGLWallpaper.uResolution, (float)((AnimImageGLProgram)this).mScreenSize.width(), (float)((AnimImageGLProgram)this).mScreenSize.height());
        }
        this.useTexture(n, false);
        if (bl) {
            GLES30.glUniform1i((int)this.mDownSamplingAnimGLWallpaper.uIsNeedReverse, (int)1);
        } else {
            GLES30.glUniform1i((int)this.mDownSamplingAnimGLWallpaper.uIsNeedReverse, (int)0);
        }
        if (bl && (fBO = this.mFBO1) != null) {
            fBO.bind();
        }
        this.draw();
        if (bl && (fBO = this.mFBO1) != null) {
            fBO.unbind();
        }
    }

    public void disposeTexture() {
        super.disposeTexture();
        FBO fBO = this.mFBO1;
        if (fBO != null) {
            fBO.destroy();
        }
    }

    public int getFBOTexture() {
        FBO fBO = this.mFBO1;
        if (fBO != null) {
            return fBO.getFboTexture();
        }
        return 0;
    }

    public int getFragmentShader() {
        return R.raw.down;
    }

    public AnimImageGLWallpaper getImageGLWallpaper() {
        DownSamplingAnimGLWallpaper downSamplingAnimGLWallpaper;
        this.mDownSamplingAnimGLWallpaper = downSamplingAnimGLWallpaper = new DownSamplingAnimGLWallpaper((ImageGLProgram)this);
        return downSamplingAnimGLWallpaper;
    }

    public int getVertexShader() {
        return R.raw.vertex_shader;
    }

    public void setFBO(FBO fBO) {
        this.mFBO1 = fBO;
    }

    public void setScale(float f) {
        this.mScale = f;
    }
}

