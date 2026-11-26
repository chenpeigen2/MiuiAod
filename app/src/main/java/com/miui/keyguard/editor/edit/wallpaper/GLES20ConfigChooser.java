/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.opengl.GLSurfaceView$EGLConfigChooser
 *  javax.microedition.khronos.egl.EGL10
 *  javax.microedition.khronos.egl.EGLConfig
 *  javax.microedition.khronos.egl.EGLDisplay
 */
package com.miui.keyguard.editor.edit.wallpaper;

import android.opengl.GLSurfaceView;
import com.miui.keyguard.editor.edit.wallpaper.GLTextureView;
import javax.microedition.khronos.egl.EGL10;
import javax.microedition.khronos.egl.EGLConfig;
import javax.microedition.khronos.egl.EGLDisplay;

public class GLES20ConfigChooser
implements GLSurfaceView.EGLConfigChooser,
GLTextureView.EGLConfigChooser {
    public static int[] s_configAttribs2 = new int[]{12324, 4, 12323, 4, 12322, 4, 12352, 4, 12344};
    public int mAlphaSize;
    public int mBlueSize;
    public int mDepthSize;
    public int mGreenSize;
    public int mRedSize;
    public int mStencilSize;

    public GLES20ConfigChooser(int n, int n2, int n3, int n4, int n5, int n6) {
        this.mRedSize = n;
        this.mGreenSize = n2;
        this.mBlueSize = n3;
        this.mAlphaSize = n4;
        this.mDepthSize = n5;
        this.mStencilSize = n6;
    }

    @Override
    public EGLConfig chooseConfig(EGL10 eGL10, EGLDisplay eGLDisplay) {
        int[] nArray = new int[1];
        eGL10.eglChooseConfig(eGLDisplay, s_configAttribs2, null, 0, nArray);
        int n = nArray[0];
        if (n > 0) {
            EGLConfig[] eGLConfigArray = new EGLConfig[n];
            eGL10.eglChooseConfig(eGLDisplay, s_configAttribs2, eGLConfigArray, n, nArray);
            return this.chooseConfig(eGL10, eGLDisplay, eGLConfigArray);
        }
        throw new IllegalArgumentException("No configs match configSpec");
    }

    public EGLConfig chooseConfig(EGL10 eGL10, EGLDisplay eGLDisplay, EGLConfig[] eGLConfigArray) {
        int n = eGLConfigArray.length;
        GLES20ConfigChooser gLES20ConfigChooser = this;
        for (int i = 0; i < n; ++i) {
            EGLConfig eGLConfig = eGLConfigArray[i];
            int n2 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12325, 0);
            int n3 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12326, 0);
            if (n2 < gLES20ConfigChooser.mDepthSize || n3 < gLES20ConfigChooser.mStencilSize) continue;
            int n4 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12324, 0);
            n2 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12323, 0);
            n3 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12322, 0);
            int n5 = gLES20ConfigChooser.findConfigAttrib(eGL10, eGLDisplay, eGLConfig, 12321, 0);
            if (n4 != gLES20ConfigChooser.mRedSize || n2 != gLES20ConfigChooser.mGreenSize || n3 != gLES20ConfigChooser.mBlueSize || n5 != gLES20ConfigChooser.mAlphaSize) continue;
            return eGLConfig;
        }
        return null;
    }

    public final int findConfigAttrib(EGL10 eGL10, EGLDisplay eGLDisplay, EGLConfig eGLConfig, int n, int n2) {
        int[] nArray = new int[1];
        if (eGL10.eglGetConfigAttrib(eGLDisplay, eGLConfig, n, nArray)) {
            return nArray[0];
        }
        return n2;
    }
}

