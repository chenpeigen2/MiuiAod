package com.xiaomi.settingsdk.backup;

import android.content.Context;
import android.os.ParcelFileDescriptor;
import com.xiaomi.settingsdk.backup.data.DataPackage;

public class SettingsBackupHelper {
    public static DataPackage backupSettings(Context context, ParcelFileDescriptor fd, ICloudBackup backup) {
        return null;
    }

    public static void restoreSettings(Context context, ParcelFileDescriptor fd, ICloudBackup backup) {
    }
}
