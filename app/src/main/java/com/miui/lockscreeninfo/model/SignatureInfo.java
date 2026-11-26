package com.miui.lockscreeninfo.model;

import com.miui.aod.category.TextStyleCategoryInfo;

/* loaded from: classes2.dex */
public class SignatureInfo {
    public int aodBlendColor;
    public int aodPrimaryColor;
    public int blendColor;
    public int clockEffect;
    public int displayType;
    public String fontFamily;
    public int fullAodBlendColor;
    public int fullAodPrimaryColor;
    public int height;
    public float letterSpaceUnit;
    public float letterSpaceValue;
    public float lineSpaceUnit;
    public float lineSpaceValue;
    public int lines;
    public boolean mMultiWindowBlur;
    public int templateFontType;
    public String templateId;
    public boolean textDark;
    public int textSizeState;
    public float textsize;
    public boolean verticalMode;
    public int width;
    public String content = "";
    public int primaryColor = -1;
    public int alignment = 103;
    public boolean isAutoPrimaryColor = false;

    public static boolean isFullAODType(int i) {
        return (i & 32) == 32;
    }

    public void initData() {
    }

    public int getDisplayType() {
        return this.displayType;
    }

    public SignatureInfo(String str) {
        boolean z = this.verticalMode;
        this.letterSpaceValue = z ? 0.8f : TextStyleCategoryInfo.MAX_TEXTSIZE;
        this.lineSpaceValue = z ? 28.0f : -21.0f;
        this.lines = Integer.MAX_VALUE;
        this.blendColor = -1;
        this.aodBlendColor = -1;
        this.textDark = false;
        this.templateId = str;
        initData();
    }

    public String getTemplateId() {
        return this.templateId;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public int getPrimaryColor() {
        return this.primaryColor;
    }

    public void setPrimaryColor(int i) {
        this.primaryColor = i;
    }

    public boolean isAutoPrimaryColor() {
        return this.isAutoPrimaryColor;
    }

    public void setAutoPrimaryColor(boolean z) {
        this.isAutoPrimaryColor = z;
    }

    public int getAlignment() {
        return this.alignment;
    }

    public void setAlignment(int i) {
        this.alignment = i;
        this.verticalMode = i <= 102;
        initData();
    }

    public boolean isMultiWindowBlur() {
        return this.mMultiWindowBlur;
    }

    public float getTextsize() {
        return this.textsize;
    }

    public boolean isVerticalMode() {
        return this.verticalMode;
    }

    public int getLines() {
        return this.lines;
    }

    public int getBlendColor() {
        return this.blendColor;
    }

    public void setBlendColor(int i) {
        this.blendColor = i;
    }

    public int getAodBlendColor() {
        return this.aodBlendColor;
    }

    public void setAodBlendColor(int i) {
        this.aodBlendColor = i;
    }

    public boolean isTextDark() {
        return this.textDark;
    }

    public void setTextDark(boolean z) {
        this.textDark = z;
    }

    public int getFullAodBlendColor() {
        return this.fullAodBlendColor;
    }

    public void setFullAodBlendColor(int i) {
        this.fullAodBlendColor = i;
    }

    public void setAodPrimaryColor(int i) {
        this.aodPrimaryColor = i;
    }

    public int getClockEffect() {
        return this.clockEffect;
    }

    public void setClockEffect(int i) {
        this.clockEffect = i;
    }

    public int getTemplateFontType() {
        return this.templateFontType;
    }

    public void setTemplateFontType(int i) {
        this.templateFontType = i;
    }

    public float getLetterSpaceUnit() {
        return this.letterSpaceUnit;
    }

    public void setLetterSpaceUnit(float f) {
        this.letterSpaceUnit = f;
    }

    public float getLineSpaceUnit() {
        return this.lineSpaceUnit;
    }

    public void setLineSpaceUnit(float f) {
        this.lineSpaceUnit = f;
    }

    public int getTextSizeState() {
        return this.textSizeState;
    }

    public void setTextSizeState(int i) {
        this.textSizeState = i;
    }

    public float getLetterSpaceValue() {
        return this.letterSpaceValue;
    }

    public void setLetterSpaceValue(float f) {
        this.letterSpaceValue = f;
    }

    public float getLineSpaceValue() {
        return this.lineSpaceValue;
    }

    public void setLineSpaceValue(float f) {
        this.lineSpaceValue = f;
    }

    public void setTextsize(float f) {
        this.textsize = f;
    }

    public String toString() {
        return "SignatureInfo{templateId='" + this.templateId + "', content='" + this.content + "', primaryColor=" + this.primaryColor + ", alignment=" + this.alignment + ", isAutoPrimaryColor=" + this.isAutoPrimaryColor + ", width=" + this.width + ", height=" + this.height + ", textsize=" + this.textsize + ", verticalMode=" + this.verticalMode + ", letterSpaceValue=" + this.letterSpaceValue + ", lineSpaceValue=" + this.lineSpaceValue + ", fontFamily='" + this.fontFamily + "', lines=" + this.lines + ", blendColor=" + this.blendColor + ", aodBlendColor=" + this.aodBlendColor + ", textDark=" + this.textDark + ", clockEffect=" + this.clockEffect + ", aodPrimaryColor=" + this.aodPrimaryColor + ", fullAodBlendColor=" + this.fullAodBlendColor + ", letterSpaceUnit=" + this.letterSpaceUnit + ", lineSpaceUnit=" + this.lineSpaceUnit + ", textSizeState=" + this.textSizeState + ", templateFontType=" + this.templateFontType + '}';
    }

    public int getFullAodPrimaryColor() {
        return this.fullAodPrimaryColor;
    }

    public void setFullAodPrimaryColor(int i) {
        this.fullAodPrimaryColor = i;
    }

    public void setDisplayType(int i) {
        this.displayType = i;
    }
}
