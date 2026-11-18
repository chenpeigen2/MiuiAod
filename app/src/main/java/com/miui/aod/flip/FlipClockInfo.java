package com.miui.aod.flip;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: FlipClockInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class FlipClockInfo {
    public final int aodPrimaryColor;
    public final int blendColor;
    public final int blendColor180;
    public final boolean needInverseColor;
    public final int primaryColor;
    public final int primaryColor180;
    public final int style;
    public final String templateId;
    public final boolean wallpaperDark;
    public final boolean wallpaperDark180;

    public FlipClockInfo() {
        this.templateId = "";
        this.primaryColor = 0;
        this.primaryColor180 = 0;
        this.blendColor = 0;
        this.blendColor180 = 0;
        this.wallpaperDark = false;
        this.wallpaperDark180 = false;
        this.style = 0;
        this.aodPrimaryColor = 0;
        this.needInverseColor = false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FlipClockInfo)) {
            return false;
        }
        FlipClockInfo flipClockInfo = (FlipClockInfo) obj;
        return Intrinsics.areEqual(this.templateId, flipClockInfo.templateId) && this.primaryColor == flipClockInfo.primaryColor && this.primaryColor180 == flipClockInfo.primaryColor180 && this.blendColor == flipClockInfo.blendColor && this.blendColor180 == flipClockInfo.blendColor180 && this.wallpaperDark == flipClockInfo.wallpaperDark && this.wallpaperDark180 == flipClockInfo.wallpaperDark180 && this.style == flipClockInfo.style && this.aodPrimaryColor == flipClockInfo.aodPrimaryColor && this.needInverseColor == flipClockInfo.needInverseColor;
    }

    public int hashCode() {
        return (((((((((((((((((this.templateId.hashCode() * 31) + Integer.hashCode(this.primaryColor)) * 31) + Integer.hashCode(this.primaryColor180)) * 31) + Integer.hashCode(this.blendColor)) * 31) + Integer.hashCode(this.blendColor180)) * 31) + Boolean.hashCode(this.wallpaperDark)) * 31) + Boolean.hashCode(this.wallpaperDark180)) * 31) + Integer.hashCode(this.style)) * 31) + Integer.hashCode(this.aodPrimaryColor)) * 31) + Boolean.hashCode(this.needInverseColor);
    }

    public String toString() {
        return "FlipClockInfo(templateId=" + this.templateId + ", primaryColor=" + this.primaryColor + ", primaryColor180=" + this.primaryColor180 + ", blendColor=" + this.blendColor + ", blendColor180=" + this.blendColor180 + ", wallpaperDark=" + this.wallpaperDark + ", wallpaperDark180=" + this.wallpaperDark180 + ", style=" + this.style + ", aodPrimaryColor=" + this.aodPrimaryColor + ", needInverseColor=" + this.needInverseColor + ")";
    }

    public final int getPrimaryColor() {
        return this.primaryColor;
    }

    public final int getPrimaryColor180() {
        return this.primaryColor180;
    }

    public final int getBlendColor() {
        return this.blendColor;
    }

    public final int getBlendColor180() {
        return this.blendColor180;
    }

    public final boolean getWallpaperDark() {
        return this.wallpaperDark;
    }

    public final boolean getWallpaperDark180() {
        return this.wallpaperDark180;
    }

    public final int getStyle() {
        return this.style;
    }

    public final boolean getNeedInverseColor() {
        return this.needInverseColor;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterative(DepthRegionTraversal.java:31)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visit(SwitchOverStringVisitor.java:60)
     */
    public final FlipLinkageTemplateId getTemplate() {
        String str = this.templateId;
        switch (str.hashCode()) {
            case -1927105479:
                if (str.equals("splicing")) {
                    return FlipLinkageTemplateId.SPLICING;
                }
                break;
            case -1378241396:
                if (str.equals("bubble")) {
                    return FlipLinkageTemplateId.Bubble;
                }
                break;
            case -1326135015:
                if (str.equals("doodle")) {
                    return FlipLinkageTemplateId.Doodle;
                }
                break;
            case -1044620687:
                if (str.equals("interactive_pets")) {
                    return FlipLinkageTemplateId.Interactive_Pets;
                }
                break;
            case -1009223445:
                if (str.equals("ai_pets")) {
                    return FlipLinkageTemplateId.AI_Pets;
                }
                break;
            case 3437364:
                if (str.equals("pets")) {
                    return FlipLinkageTemplateId.Pets;
                }
                break;
            case 853620882:
                if (str.equals("classic")) {
                    return FlipLinkageTemplateId.Classic;
                }
                break;
        }
        return FlipLinkageTemplateId.SPLICING;
    }
}
