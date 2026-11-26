package com.miui.maml.util;

import android.text.TextUtils;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes2.dex */
public class JSONPath {
    private static final String LOG_TAG = "JSONPath";
    private JSONObject mRoot;
    private JSONArray mRootArray;

    public JSONPath(JSONObject jSONObject) {
        this.mRoot = jSONObject;
    }

    public JSONPath(JSONArray jSONArray) {
        this.mRootArray = jSONArray;
    }

    public Object get(String str) {
        int i;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("/");
        Object obj = this.mRoot;
        if (obj == null) {
            obj = this.mRootArray;
        }
        if (obj == null) {
            return null;
        }
        for (int i2 = 0; i2 < split.length; i2++) {
            try {
                String str2 = split[i2];
                if (!TextUtils.isEmpty(str2)) {
                    int indexOf = str2.indexOf("[");
                    if (indexOf != -1) {
                        i = Integer.parseInt(str2.substring(indexOf + 1, str2.length() - 1));
                        str2 = str2.substring(0, indexOf);
                    } else {
                        i = -1;
                    }
                    if ((obj instanceof JSONObject) && !TextUtils.isEmpty(str2)) {
                        obj = ((JSONObject) obj).get(str2);
                    }
                    if (obj instanceof JSONArray) {
                        JSONArray jSONArray = (JSONArray) obj;
                        if (i == -1) {
                            return obj;
                        }
                        obj = jSONArray.get(i);
                    }
                    if (obj == null || obj == JSONObject.NULL) {
                        return null;
                    }
                }
            } catch (Exception e) {
                MamlLog.w(LOG_TAG, e.toString());
                return null;
            }
        }
        return obj;
    }
}
