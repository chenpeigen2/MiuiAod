package com.miui.maml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.MemoryFile;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.miui.maml.ResourceManager;
import com.miui.maml.util.MamlLog;
import com.miui.maml.util.Utils;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.Locale;
import javax.xml.parsers.DocumentBuilderFactory;
import miuix.core.util.IOUtils;
import org.w3c.dom.Element;

/* loaded from: classes2.dex */
public abstract class ResourceLoader {
    private static final String CONFIG_FILE_NAME = "config.xml";
    private static final String IMAGES_FOLDER_NAME = "images";
    private static final String LOG_TAG = "ResourceLoader";
    private static final String MANIFEST_FILE_NAME = "manifest.xml";
    protected String mLanguageCountrySuffix;
    protected String mLanguageSuffix;
    protected Locale mLocale;
    protected String mManifestName = MANIFEST_FILE_NAME;
    protected String mConfigName = CONFIG_FILE_NAME;

    public void finish() {
    }

    @Nullable
    public File getExtraFile(String str) {
        return null;
    }

    public abstract InputStream getInputStream(String str, long[] jArr);

    public void init() {
    }

    public abstract boolean resourceExists(String str);

    public ResourceLoader setLocal(Locale locale) {
        if (locale != null) {
            this.mLanguageSuffix = locale.getLanguage();
            String locale2 = locale.toString();
            this.mLanguageCountrySuffix = locale2;
            if (TextUtils.equals(this.mLanguageSuffix, locale2)) {
                this.mLanguageSuffix = null;
            }
        }
        this.mLocale = locale;
        return this;
    }

    public Locale getLocale() {
        return this.mLocale;
    }

    public MemoryFile getFile(String str) {
        long[] jArr = new long[1];
        InputStream inputStream = getInputStream(str, jArr);
        if (inputStream == null) {
            return null;
        }
        try {
            try {
                byte[] bArr = new byte[65536];
                MemoryFile memoryFile = new MemoryFile(str, (int) jArr[0]);
                int i = 0;
                while (true) {
                    int read = inputStream.read(bArr, 0, 65536);
                    if (read <= 0) {
                        break;
                    }
                    memoryFile.writeBytes(bArr, 0, i, read);
                    i += read;
                }
                if (memoryFile.length() > 0) {
                    IOUtils.closeQuietly(inputStream);
                    return memoryFile;
                }
            } catch (IOException | OutOfMemoryError e) {
                MamlLog.e(LOG_TAG, e.toString());
            }
            IOUtils.closeQuietly(inputStream);
            return null;
        } catch (Throwable th) {
            IOUtils.closeQuietly(inputStream);
            throw th;
        }
    }

    public ResourceManager.BitmapInfo getBitmapInfo(String str, BitmapFactory.Options options) {
        Rect rect = null;
        byte[] bytes = null;
        Bitmap decodeByteArray = null;
        String pathForLanguage = getPathForLanguage(str, IMAGES_FOLDER_NAME);
        if (pathForLanguage == null) {
            MamlLog.d(LOG_TAG, "TRY AGAIN to get getPathForLanguage: " + str);
            pathForLanguage = getPathForLanguage(str, IMAGES_FOLDER_NAME);
            if (pathForLanguage == null) {
                MamlLog.i(LOG_TAG, "fail to get getPathForLanguage: " + str);
                return null;
            }
        }
        InputStream inputStream = getInputStream(pathForLanguage);
        if (inputStream == null) {
            MamlLog.d(LOG_TAG, "TRY AGAIN to get InputStream: " + str);
            inputStream = getInputStream(pathForLanguage);
            if (inputStream == null) {
                MamlLog.i(LOG_TAG, "fail to get InputStream: " + str);
                return null;
            }
        }
        try {
            try {
                rect = new Rect();
                bytes = getBytes(inputStream);
                decodeByteArray = BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options);
            } catch (Exception | OutOfMemoryError e) {
                MamlLog.e(LOG_TAG, e.toString());
            }
            if (decodeByteArray == null) {
                MamlLog.d(LOG_TAG, "TRY AGAIN to decode bitmap: " + str);
                if (BitmapFactory.decodeByteArray(bytes, 0, bytes.length, options) == null) {
                    MamlLog.i(LOG_TAG, "fail to decode bitmap: " + str);
                    return null;
                }
                return null;
            }
            return new ResourceManager.BitmapInfo(decodeByteArray, rect);
        } finally {
            IOUtils.closeQuietly(inputStream);
        }
    }

    private byte[] getBytes(InputStream inputStream) throws Exception {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr);
            if (read != -1) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toByteArray();
            }
        }
    }

    public Element getManifestRoot() {
        return getXmlRoot(this.mManifestName);
    }

    public Element getConfigRoot() {
        return getXmlRoot(this.mConfigName);
    }

    private Element getXmlRoot(String str) {
        InputStream inputStream = getInputStream(getPathForLanguage(str));
        try {
            if (inputStream == null) {
                MamlLog.i(LOG_TAG, "getXmlRoot local inputStream is null");
                return null;
            }
            return DocumentBuilderFactory.newInstance().newDocumentBuilder().parse(inputStream).getDocumentElement();
        } catch (Exception | OutOfMemoryError e) {
            MamlLog.e(LOG_TAG, e.toString());
            return null;
        } finally {
            IOUtils.closeQuietly(inputStream);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:4:0x0013, code lost:
    
        if (resourceExists(r0) == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x002a, code lost:
    
        if (resourceExists(r0) == false) goto L14;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public String getPathForLanguage(String str) {
        String str2;
        String str3 = null;
        if (!TextUtils.isEmpty(this.mLanguageCountrySuffix)) {
            str2 = Utils.addFileNameSuffix(str, this.mLanguageCountrySuffix);
        }
        str2 = null;
        if (str2 == null && !TextUtils.isEmpty(this.mLanguageSuffix)) {
            str2 = Utils.addFileNameSuffix(str, this.mLanguageSuffix);
        }
        str3 = str2;
        return str3 != null ? str3 : str;
    }

    private String getPathForLanguage(String str, String str2) {
        if (!TextUtils.isEmpty(this.mLanguageCountrySuffix)) {
            String str3 = str2 + "_" + this.mLanguageCountrySuffix + "/" + str;
            if (resourceExists(str3)) {
                return str3;
            }
        }
        if (!TextUtils.isEmpty(this.mLanguageSuffix)) {
            String str4 = str2 + "_" + this.mLanguageSuffix + "/" + str;
            if (resourceExists(str4)) {
                return str4;
            }
        }
        if (!TextUtils.isEmpty(str2)) {
            String str5 = str2 + "/" + str;
            if (resourceExists(str5)) {
                return str5;
            }
        }
        if (resourceExists(str)) {
            return str;
        }
        return null;
    }

    public final InputStream getInputStream(String str) {
        return getInputStream(str, null);
    }

    public String getID() {
        return "";
    }
}
