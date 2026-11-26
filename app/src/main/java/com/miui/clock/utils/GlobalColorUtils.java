package com.miui.clock.utils;

import com.miui.clock.hct.Hct;
import com.miui.clock.hct.HctSolver;

/* loaded from: classes.dex */
public class GlobalColorUtils {
    public static int transformAodColor(int i) {
        Hct fromInt = Hct.fromInt(i);
        double tone = fromInt.getTone();
        double chroma = fromInt.getChroma();
        double cos = (Math.cos((tone * 0.052000001072883606d) - 5.199999809265137d) * 16.0d) + 72.0d;
        return HctSolver.solveToInt(fromInt.getHue(), chroma * 1.2000000476837158d, cos);
    }

    public static int transformFullAodColor(int i) {
        Hct fromInt = Hct.fromInt(i);
        double tone = fromInt.getTone();
        double chroma = fromInt.getChroma();
        double cos = (Math.cos((tone * 0.04800000041723251d) - 5.400000095367432d) * 20.0d) + 74.0d;
        return HctSolver.solveToInt(fromInt.getHue(), chroma * 1.2000000476837158d, cos);
    }

    public static int transformSmartFrameAodColor(int i) {
        Hct fromInt = Hct.fromInt(transformAodColor(i));
        return HctSolver.solveToInt(fromInt.getHue(), Math.log((fromInt.getChroma() * 3.0d) + 1.0d) * 8.0d, fromInt.getTone());
    }

    public static int addColorTone(int i, double d) {
        Hct fromInt = Hct.fromInt(i);
        fromInt.setTone(fromInt.getTone() + d);
        return fromInt.toInt();
    }

    public static int transformWithTone(int i, int i2) {
        Hct fromInt = Hct.fromInt(i);
        return HctSolver.solveToInt(fromInt.getHue(), fromInt.getChroma(), i2);
    }
}
