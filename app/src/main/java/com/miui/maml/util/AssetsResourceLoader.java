package com.miui.maml.util;

import android.content.Context;
import android.text.TextUtils;
import com.miui.maml.ResourceLoader;
import java.io.IOException;
import java.io.InputStream;

/* loaded from: classes2.dex */
public class AssetsResourceLoader extends ResourceLoader {
    private static final String LOG_TAG = "AssetsResourceLoader";
    private Context mContext;
    private String mResourcePath;

    public AssetsResourceLoader(Context context, String str) {
        this.mContext = context.getApplicationContext();
        this.mResourcePath = str;
    }

    @Override // com.miui.maml.ResourceLoader
    public boolean resourceExists(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        try {
            InputStream open = this.mContext.getAssets().open(this.mResourcePath + "/" + str);
            if (open == null) {
                return false;
            }
            try {
                open.close();
                return true;
            } catch (Exception e) {
                e.printStackTrace();
                return false;
            }
        } catch (IOException unused) {
            MamlLog.d(LOG_TAG, "resource " + str + " do not exists");
            return false;
        }
    }

    @Override // com.miui.maml.ResourceLoader
    public InputStream getInputStream(String str, long[] jArr) {
        InputStream inputStream = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                inputStream = this.mContext.getAssets().open(this.mResourcePath + "/" + str);
                if (jArr != null && jArr.length > 0) {
                    jArr[0] = inputStream.available();
                }
                return inputStream;
            } catch (IOException unused) {
                MamlLog.d(LOG_TAG, "resource " + str + " do not exists");
            }
        }
        return inputStream;
    }

    @Override // com.miui.maml.ResourceLoader
    public String getID() {
        return LOG_TAG + this.mResourcePath;
    }

    public String getAssetsPath(String str) {
        return this.mResourcePath + "/" + str;
    }
}
