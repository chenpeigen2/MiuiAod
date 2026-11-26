package com.miui.keyguard.editor.edit.aiwapper;

import com.miui.maml.folme.AnimatedPropertyType;
import kotlin.Metadata;

/* compiled from: AiWallPaperStatus.kt */
@Metadata
/* loaded from: classes2.dex */
public final class AiWallPaperStatus {
    public static final AiWallPaperStatus INSTANCE = new AiWallPaperStatus();
    public static final int[] DISABLE_ERROR_CODE_ARRAY = {1016, 1019, AnimatedPropertyType.PIVOT_Z, AnimatedPropertyType.TINT_COLOR, 20010, 20030, 20040, 40012, 40013, 1024};
    public static final int[] DISABLE_ERROR_CODE_ARRAY_REMOTE = {1016, 1019, AnimatedPropertyType.PIVOT_Z, AnimatedPropertyType.TINT_COLOR, 1024};
    public static final int[] NEED_ALTER_ERROR_CODE_ARRAY = {4600, AnimatedPropertyType.PIVOT_Z};

    public final int[] getDISABLE_ERROR_CODE_ARRAY() {
        return DISABLE_ERROR_CODE_ARRAY;
    }

    public final int[] getDISABLE_ERROR_CODE_ARRAY_REMOTE() {
        return DISABLE_ERROR_CODE_ARRAY_REMOTE;
    }

    public final int[] getNEED_ALTER_ERROR_CODE_ARRAY() {
        return NEED_ALTER_ERROR_CODE_ARRAY;
    }
}
