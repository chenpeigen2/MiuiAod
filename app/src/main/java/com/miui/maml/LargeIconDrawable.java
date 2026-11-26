package com.miui.maml;

import android.graphics.drawable.Drawable;

/* loaded from: classes2.dex */
public class LargeIconDrawable extends MamlDrawable {
    public static final String DRAWABLE_TYPE_ANIMATING = "animating_icons";
    public static final String DRAWABLE_TYPE_FANCY = "fancy_icons";
    public static final String DRAWABLE_TYPE_LAYER_ANIMATING = "layer_animating_icons";
    public static final String DRAWABLE_TYPE_PAIR = "pair";
    public static final String DRAWABLE_TYPE_RES = "res";
    private int enableIconMask;
    private int isPairApp;
    private String localId;
    private String mActivityName;
    private Drawable mDrawable;
    private String mDrawableType;
    private String mPackageName;
    private String mType;
    private String uuid;

    public String getPackageName() {
        return this.mPackageName;
    }

    public void setPackageName(String str) {
        this.mPackageName = str;
    }

    public String getActivityName() {
        return this.mActivityName;
    }

    public void setActivityName(String str) {
        this.mActivityName = str;
    }

    public String getType() {
        return this.mType;
    }

    public void setType(String str) {
        this.mType = str;
    }

    public int isPairApp() {
        return this.isPairApp;
    }

    public void setPairApp(int i) {
        this.isPairApp = i;
    }

    public Drawable getDrawable() {
        return this.mDrawable;
    }

    public void setDrawable(Drawable drawable) {
        this.mDrawable = drawable;
    }

    public String getDrawableType() {
        return this.mDrawableType;
    }

    public void setDrawableType(String str) {
        this.mDrawableType = str;
    }

    public String getLocalId() {
        return this.localId;
    }

    public void setLocalId(String str) {
        this.localId = str;
    }

    public String getUuid() {
        return this.uuid;
    }

    public void setUuid(String str) {
        this.uuid = str;
    }

    public int getEnableIconMask() {
        return this.enableIconMask;
    }

    public void setEnableIconMask(int i) {
        this.enableIconMask = i;
    }
}
