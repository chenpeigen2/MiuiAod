/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  android.graphics.Color
 */
package com.miui.maml.util;

import android.graphics.Color;

public class ColorUtils {
    public static String ColorToHex(int n) {
        int n2 = Color.alpha((int)n);
        int n3 = Color.red((int)n);
        int n4 = Color.green((int)n);
        n = Color.blue((int)n);
        String string2 = ColorUtils.toHex(n2);
        String string3 = ColorUtils.toHex(n3);
        String string4 = ColorUtils.toHex(n4);
        String string5 = ColorUtils.toHex(n);
        StringBuilder stringBuilder = new StringBuilder("#");
        stringBuilder.append(string2);
        stringBuilder.append(string3);
        stringBuilder.append(string4);
        stringBuilder.append(string5);
        return stringBuilder.toString();
    }

    private static String toHex(int n) {
        String string2 = "00".concat(Integer.toHexString(n));
        return string2.substring(string2.length() - 2);
    }
}

