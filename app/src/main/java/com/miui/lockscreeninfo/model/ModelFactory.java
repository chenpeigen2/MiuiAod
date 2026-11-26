package com.miui.lockscreeninfo.model;

import android.text.TextUtils;

/* loaded from: classes2.dex */
public class ModelFactory {
    public static SignatureInfo createModel(String str) {
        if (TextUtils.equals("magazine_a", str)) {
            return new MagazineA("magazine_a");
        }
        return new MagazineB("magazine_b");
    }
}
