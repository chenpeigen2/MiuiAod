package com.miui.aod.util;

import android.content.Context;
import android.net.Uri;
import android.util.Log;
import com.miui.aod.Utils;
import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.nio.channels.FileChannel;
import java.nio.charset.StandardCharsets;
import java.util.Calendar;
import java.util.Random;

/* loaded from: classes.dex */
public final class FileUtils {
    public static void closeStream(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (IOException e) {
                Log.wtf("FileUtils", "close error", e);
            }
        }
    }

    public static InputStream makeInputBuffered(InputStream inputStream) {
        return inputStream instanceof BufferedInputStream ? inputStream : new BufferedInputStream(inputStream, 524288);
    }

    public static void createNewFile(File file) {
        __createNewFile(file);
    }

    public static void makeSureFileExist(File file) {
        if (file.exists()) {
            return;
        }
        makeSureParentExist(file);
        createNewFile(file);
    }

    public static boolean __createNewFile(File file) {
        makeSureParentExist(file);
        if (file.exists()) {
            delete(file);
        }
        try {
            return file.createNewFile();
        } catch (IOException e) {
            Log.e("FileUtils", "error...", e);
            return false;
        }
    }

    @lombok.SneakyThrows
    public static void copy(File file, File file2) {
        makeSureParentExist(file2);
        copy(new FileInputStream(file), new FileOutputStream(file2));
    }

    public static void makeSureParentExist(File file) {
        File parentFile = file.getParentFile();
        if (parentFile == null || parentFile.exists()) {
            return;
        }
        parentFile.mkdirs();
    }

    @lombok.SneakyThrows
    public static void copy(InputStream inputStream, OutputStream outputStream) {
        try {
            byte[] bArr = new byte[524288];
            inputStream = makeInputBuffered(inputStream);
            outputStream = makeOutputBuffered(outputStream);
            while (true) {
                int read = inputStream.read(bArr);
                if (read == -1) {
                    return;
                }
                outputStream.write(bArr, 0, read);
                outputStream.flush();
            }
        } finally {
            closeStream(inputStream);
            closeStream(outputStream);
        }
    }

    public static OutputStream makeOutputBuffered(OutputStream outputStream) {
        return outputStream instanceof BufferedOutputStream ? outputStream : new BufferedOutputStream(outputStream, 524288);
    }

    public static void delete(File file) {
        if (file == null || !file.exists() || file.delete()) {
            return;
        }
        throw new RuntimeException(file.getAbsolutePath() + " doesn't be deleted!");
    }

    public static String generateRandomFilename() {
        int nextInt = new Random().nextInt();
        Calendar calendar = Calendar.getInstance();
        int i = calendar.get(13);
        int i2 = calendar.get(12);
        int i3 = calendar.get(10);
        int i4 = calendar.get(5);
        int i5 = calendar.get(2) + 1;
        String str = calendar.get(1) + "_" + i5 + "_" + i4 + "_" + i3 + "" + i2 + "" + i + "_";
        StringBuilder sb = new StringBuilder();
        sb.append(str);
        if (nextInt <= 0) {
            nextInt *= -1;
        }
        sb.append(nextInt);
        return sb.toString();
    }

    public static String parseStringFromFilePath(String str) {
        return parseStringFromFilePath(null, str);
    }

    public static String parseStringFromFilePath(Context context, String str) {
        InputStream fileInputStream;
        String str2 = null;
        try {
            if (Utils.isUri(str)) {
                fileInputStream = context.getContentResolver().openInputStream(Uri.parse(str));
            } else {
                fileInputStream = new FileInputStream(str);
            }
            try {
                str2 = parseStringFromInputStream(fileInputStream);
                if (fileInputStream != null) {
                    fileInputStream.close();
                }
                return str2;
            } finally {
            }
        } catch (IOException e) {
            Log.wtf("FileUtils", "parseStringFromFilePath error", e);
            return str2;
        }
    }

    public static String parseStringFromInputStream(InputStream inputStream) {
        String str = null;
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, StandardCharsets.UTF_8));
            try {
                StringBuilder sb = new StringBuilder();
                while (true) {
                    String readLine = bufferedReader.readLine();
                    if (readLine != null) {
                        sb.append(readLine);
                    } else {
                        str = sb.toString();
                        bufferedReader.close();
                        return str;
                    }
                }
            } finally {
            }
        } catch (IOException e) {
            Log.wtf("FileUtils", "parseStringFromInputStream error", e);
            return str;
        }
    }

    public static void fileCopy(String str, String str2) {
        try {
            FileChannel channel = new FileInputStream(str).getChannel();
            try {
                FileChannel channel2 = new FileOutputStream(str2).getChannel();
                try {
                    channel2.transferFrom(channel, 0L, channel.size());
                    channel2.close();
                    channel.close();
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.wtf("FileUtils", "error occur while copy", e);
        }
    }

    public static void fileCopyFromUri(Context context, Uri uri, String str) {
        try {
            InputStream openInputStream = context.getContentResolver().openInputStream(uri);
            try {
                FileOutputStream fileOutputStream = new FileOutputStream(str);
                try {
                    copy(openInputStream, fileOutputStream);
                    fileOutputStream.close();
                    if (openInputStream != null) {
                        openInputStream.close();
                    }
                } finally {
                }
            } finally {
            }
        } catch (Exception e) {
            Log.wtf("FileUtils", "error occur while copy", e);
        }
    }

    public static void deleteFileAll(File file) {
        if (file.exists()) {
            File[] listFiles = file.listFiles();
            if (listFiles == null) {
                file.delete();
                return;
            }
            for (File file2 : listFiles) {
                if (file2.isDirectory()) {
                    deleteFileAll(file2);
                } else {
                    file2.delete();
                }
            }
            file.delete();
        }
    }
}
