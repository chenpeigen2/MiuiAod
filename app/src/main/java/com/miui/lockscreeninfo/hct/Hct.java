package com.miui.lockscreeninfo.hct;

/* loaded from: classes2.dex */
public final class Hct {
    public int argb;
    public double chroma;
    public double hue;
    public double tone;

    public static Hct fromInt(int i) {
        return new Hct(i);
    }

    public Hct(int i) {
        setInternalState(i);
    }

    public double getHue() {
        return this.hue;
    }

    public double getChroma() {
        return this.chroma;
    }

    public double getTone() {
        return this.tone;
    }

    public final void setInternalState(int i) {
        this.argb = i;
        Cam16 fromInt = Cam16.fromInt(i);
        this.hue = fromInt.getHue();
        this.chroma = fromInt.getChroma();
        this.tone = ColorUtils.lstarFromArgb(i);
    }
}
