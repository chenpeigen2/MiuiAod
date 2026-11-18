package miui.app.backup;

import android.app.backup.FullBackupDataOutput;
import android.content.Context;
import android.os.ParcelFileDescriptor;

public class FullBackupAgent {
    public FullBackupAgent() {
    }

    public void onCreate() {
    }

    public void onDestroy() {
    }

    public int getVersion(int feature) {
        return 0;
    }

    public int onFullBackup(ParcelFileDescriptor fd, int feature) {
        return 0;
    }

    public int tarAttaches(String dir, FullBackupDataOutput output, int feature) {
        return 0;
    }

    public int onDataRestore(BackupMeta meta, ParcelFileDescriptor fd) {
        return 0;
    }

    public int onRestoreEnd(BackupMeta meta) {
        return 0;
    }

    public void addAttachedFile(String path) {
    }

    public int onAttachRestore(BackupMeta meta, ParcelFileDescriptor fd, String path) {
        return 0;
    }

    public Context getApplicationContext() {
        return null;
    }
}
