package com.miui.clock.tiny.model;

/* loaded from: classes.dex */
public class CameraBean {
    public int cameraIconBgColor;
    public int cameraIconColor;
    public boolean isCameraBlockAreaWallpaperDark;
    public boolean isCameraIconBgBlur;
    public boolean isDeepCameraWallpaper;
    public float mScale;
    public int mType;
    public String templateId;

    public String toString() {
        return "CameraBean{cameraIconColor=" + this.cameraIconColor + ", cameraIconBgColor=" + this.cameraIconBgColor + ", isDeepCameraWallpaper=" + this.isDeepCameraWallpaper + ", isCameraIconBgBlur=" + this.isCameraIconBgBlur + ", isCameraBlockAreaWallpaperDark=" + this.isCameraBlockAreaWallpaperDark + ", mScale=" + this.mScale + ", mType=" + this.mType + '}';
    }

    public int getType() {
        return this.mType;
    }

    public float getScale() {
        return this.mScale;
    }

    public int getCameraIconColor() {
        return this.cameraIconColor;
    }

    public int getCameraIconBgColor() {
        return this.cameraIconBgColor;
    }

    public boolean isDeepCameraWallpaper() {
        return this.isDeepCameraWallpaper;
    }

    public boolean isCameraIconBgBlur() {
        return this.isCameraIconBgBlur;
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public boolean isCameraBlockAreaWallpaperDark() {
        return this.isCameraBlockAreaWallpaperDark;
    }
}
