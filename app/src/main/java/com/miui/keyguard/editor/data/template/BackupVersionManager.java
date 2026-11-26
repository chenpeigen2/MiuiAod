package com.miui.keyguard.editor.data.template;

import java.util.Set;

import android.util.Log;
import com.miui.keyguard.editor.data.template.TemplateFilePathGenerator;
import com.miui.keyguard.editor.utils.DeviceUtil;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* compiled from: BackupVersionManager.kt */
@Metadata
/* loaded from: classes2.dex */
public final class BackupVersionManager {
    public static final BackupVersionManager INSTANCE = new BackupVersionManager();
    public static final Map legacyVersionNames = MapsKt.mapOf(TuplesKt.to(2, TemplateFilePathGenerator.TemplateBackupFileType.BACKUP_ZIP.getFileName()), TuplesKt.to(3, TemplateFilePathGenerator.TemplateBackupFileType.NEW_BACKUP_ZIP.getFileName()));

    public final String generateZipFileName(int i) {
        String str = (String) legacyVersionNames.get(Integer.valueOf(i));
        if (str != null) {
            return str;
        }
        return "template_backup_os" + i + "_zip";
    }

    public final Integer extractVersionFromPath(String str) {
        List groupValues;
        String str2;
        Integer num = null;
        if (str != null && !StringsKt.isBlank(str)) {
            for (Map.Entry entry : (Set<Map.Entry>) legacyVersionNames.entrySet()) {
                int intValue = ((Number) entry.getKey()).intValue();
                if (StringsKt.endsWith(str, (String) entry.getValue(), false)) {
                    Log.d("Keyguard-Editor-BackupVersionManager", "extractVersionFromPath: matched legacy, version=" + intValue);
                    return Integer.valueOf(intValue);
                }
            }
            MatchResult find$default = (new Regex("template_backup_os(\\d+)_zip$")).find(str, 0);
            if (find$default != null && (groupValues = find$default.getGroupValues()) != null && (str2 = (String) groupValues.get(1)) != null) {
                num = StringsKt.toIntOrNull(str2);
            }
            Log.d("Keyguard-Editor-BackupVersionManager", "extractVersionFromPath: path=" + str + ", version=" + num);
        }
        return num;
    }

    public final boolean canCurrentVersionAccept(int i) {
        int osVersion = DeviceUtil.INSTANCE.osVersion();
        boolean z = osVersion >= i;
        Log.d("Keyguard-Editor-BackupVersionManager", "canCurrentVersionAccept: current=" + osVersion + ", backup=" + i + ", result=" + z);
        return z;
    }
}
