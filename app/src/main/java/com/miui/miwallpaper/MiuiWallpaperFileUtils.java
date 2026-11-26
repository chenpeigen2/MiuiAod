package com.miui.miwallpaper;

import android.graphics.Bitmap;
import android.graphics.ImageDecoder;
import android.os.ParcelFileDescriptor;
import android.system.ErrnoException;
import android.system.Os;
import android.text.TextUtils;
import android.util.Log;
import com.miui.keyguard.editor.view.AutoBottomSheetKt;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.List;

/* loaded from: classes2.dex */
public class MiuiWallpaperFileUtils {
    public static boolean copyFile(String str, String str2) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2)) {
            Log.e("MiuiWallpaperFileUtils", "copyFile fail, param error: oriPath = " + str + ", copyPath = " + str2);
            return false;
        }
        if (new File(str2).exists()) {
            removeFile(str2);
        }
        try {
            FileInputStream fileInputStream = new FileInputStream(str);
            try {
                copyStreamToWallpaperFile(fileInputStream, str2);
                fileInputStream.close();
                return true;
            } finally {
            }
        } catch (IOException e) {
            Log.e("MiuiWallpaperFileUtils", "Failed to copy( " + str + " to + " + str2 + " ): " + e);
            return false;
        }
    }

    public static boolean copyStreamToWallpaperFile(InputStream inputStream, String str) {
        if (inputStream == null || str == null) {
            Log.e("MiuiWallpaperFileUtils", "copyStreamToWallpaperFile fail, param error: inputStream = " + inputStream + ", outPath = " + str);
            return false;
        }
        File file = new File(str);
        if (file.exists()) {
            removeFile(str);
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean chmod = chmod(str, 511);
                Class<?> cls = Class.forName("android.os.FileUtils");
                Method method = cls.getMethod("copy", InputStream.class, OutputStream.class);
                long currentTimeMillis = System.currentTimeMillis();
                method.invoke(cls, inputStream, fileOutputStream);
                if (!chmod) {
                    chmod(str, 511);
                }
                long currentTimeMillis2 = System.currentTimeMillis();
                fileOutputStream.getFD().sync();
                Log.i("MiuiWallpaperFileUtils", "copyStreamToWallpaperFile: outPath=" + str + " cpCost=" + (System.currentTimeMillis() - currentTimeMillis) + " sCost=" + (currentTimeMillis - currentTimeMillis2) + ", chmod=" + chmod);
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e) {
            Log.e("MiuiWallpaperFileUtils", "WriteToFile fail : ", e);
            return false;
        }
    }

    public static boolean writeToFile(Bitmap bitmap, String str) {
        if (bitmap == null) {
            Log.e("MiuiWallpaperFileUtils", "writeToFile fail, bitmap is null");
            return false;
        }
        File file = new File(str);
        file.delete();
        if (file.getParent() != null) {
            File file2 = new File(file.getParent());
            if (!file2.exists()) {
                mkdirs(file2, 511);
                Log.d("MiuiWallpaperFileUtils", "writeToFile, path = " + file.getAbsolutePath());
                chmod(file2, 511);
            }
        }
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file);
            try {
                boolean chmod = chmod(str, 511);
                Bitmap.Config config = bitmap.getConfig();
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                int i = 100;
                if (config == Bitmap.Config.ALPHA_8) {
                    ByteBuffer allocate = ByteBuffer.allocate(bitmap.getWidth() * bitmap.getHeight());
                    bitmap.copyPixelsToBuffer(allocate);
                    fileOutputStream.write(allocate.array());
                } else {
                    if (config == Bitmap.Config.ARGB_8888) {
                        compressFormat = Bitmap.CompressFormat.WEBP_LOSSLESS;
                        i = 0;
                    }
                    bitmap.compress(compressFormat, i, fileOutputStream);
                }
                Log.d("MiuiWallpaperFileUtils", "writeToFile: config=" + config + ", format=" + compressFormat + ", quality=" + i + ", chmod=" + chmod);
                if (!chmod) {
                    chmod(str, 511);
                }
                fileOutputStream.getFD().sync();
                fileOutputStream.close();
                return true;
            } finally {
            }
        } catch (Exception e) {
            Log.e("MiuiWallpaperFileUtils", "WriteToFile fail : ", e);
            return false;
        }
    }

    public static Bitmap readFromFile(ParcelFileDescriptor parcelFileDescriptor) {
        if (parcelFileDescriptor == null) {
            return null;
        }
        try {
            BufferedInputStream bufferedInputStream = new BufferedInputStream(new ParcelFileDescriptor.AutoCloseInputStream(parcelFileDescriptor));
            try {
                ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
                byte[] bArr = new byte[AutoBottomSheetKt.ALIGN_SCREEN_END];
                while (bufferedInputStream.read(bArr) != -1) {
                    byteArrayOutputStream.write(bArr);
                }
                Bitmap decodeBitmap = ImageDecoder.decodeBitmap(ImageDecoder.createSource(byteArrayOutputStream.toByteArray()), new ImageDecoder.OnHeaderDecodedListener() { // from class: com.miui.miwallpaper.MiuiWallpaperFileUtils$$ExternalSyntheticLambda0
                    @Override // android.graphics.ImageDecoder.OnHeaderDecodedListener
                    public final void onHeaderDecoded(ImageDecoder imageDecoder, ImageDecoder.ImageInfo imageInfo, ImageDecoder.Source source) {
                        imageDecoder.setMutableRequired(true);
                    }
                });
                bufferedInputStream.close();
                return decodeBitmap;
            } finally {
            }
        } catch (Exception e) {
            Log.w("MiuiWallpaperFileUtils", "Can't decode file", e);
            return null;
        }
    }

    public static void removeFile(List list) {
        for (int i = 0; i < list.size(); i++) {
            removeFile((String) list.get(i));
        }
    }

    public static void removeFile(String str) {
        try {
            File file = new File(str);
            if (file.exists() && file.isFile()) {
                file.delete();
            }
        } catch (Exception e) {
            Log.e("MiuiWallpaperFileUtils", "removeFile failed: ", e);
        }
    }

    public static boolean mkdirs(File file, int i) {
        if (file.exists()) {
            return file.isDirectory();
        }
        boolean z = false;
        if (!mkdirs(file.getParentFile(), i)) {
            return false;
        }
        try {
            z = file.mkdir();
            Log.d("MiuiWallpaperFileUtils", "mkdirs::result = " + z + " file = " + file);
            chmod(file, i);
            return z;
        } catch (Exception e) {
            Log.e("MiuiWallpaperFileUtils", "mkdirs failed: ", e);
            return z;
        }
    }

    public static boolean chmod(File file, int i) {
        if (!file.exists()) {
            Log.e("MiuiWallpaperFileUtils", "chmod param error file does not exist: file = " + file);
            return false;
        }
        return chmod(file.getPath(), i);
    }

    public static boolean chmod(String str, int i) {
        if (str.length() < 1) {
            Log.e("MiuiWallpaperFileUtils", "chmod param error: path = " + str);
            return false;
        }
        try {
            Os.chmod(str, i);
            return true;
        } catch (ErrnoException e) {
            Log.e("MiuiWallpaperFileUtils", "chmod fail: mode = " + i, e);
            return false;
        }
    }
}
