package com.miui.keyguard.editor.data.db;

import android.util.Log;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorDatabase.kt */
@Metadata
/* loaded from: classes2.dex */
public final class MIGRATION {
    public static final MIGRATION INSTANCE = new MIGRATION();
    public static final Lazy migration2_3$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration2_3_delegate$lambda$0;
            migration2_3_delegate$lambda$0 = MIGRATION.migration2_3_delegate$lambda$0();
            return migration2_3_delegate$lambda$0;
        }
    });
    public static final Lazy migration3_4$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration3_4_delegate$lambda$1;
            migration3_4_delegate$lambda$1 = MIGRATION.migration3_4_delegate$lambda$1();
            return migration3_4_delegate$lambda$1;
        }
    });
    public static final Lazy migration4_5$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration4_5_delegate$lambda$2;
            migration4_5_delegate$lambda$2 = MIGRATION.migration4_5_delegate$lambda$2();
            return migration4_5_delegate$lambda$2;
        }
    });
    public static final Lazy migration5_6$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration5_6_delegate$lambda$3;
            migration5_6_delegate$lambda$3 = MIGRATION.migration5_6_delegate$lambda$3();
            return migration5_6_delegate$lambda$3;
        }
    });
    public static final Lazy migration6_7$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration6_7_delegate$lambda$4;
            migration6_7_delegate$lambda$4 = MIGRATION.migration6_7_delegate$lambda$4();
            return migration6_7_delegate$lambda$4;
        }
    });
    public static final Lazy migration7_8$delegate = LazyKt.lazy(new Function0() { // from class: com.miui.keyguard.editor.data.db.MIGRATION$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            androidx.room.migration.Migration migration7_8_delegate$lambda$5;
            migration7_8_delegate$lambda$5 = MIGRATION.migration7_8_delegate$lambda$5();
            return migration7_8_delegate$lambda$5;
        }
    });

    public final Migration getMigration2_3() {
        return (Migration) migration2_3$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration2_3_delegate$lambda$0() {
        return new androidx.room.migration.Migration(2, 3) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("editor", "migrate: 2 to 3");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN isCurrent INTEGER not null default 0");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN templateName TEXT");
                db.execSQL("CREATE TABLE IF NOT EXISTS `preset_templates` (`templateName` TEXT, `hideParam` INTEGER NOT NULL, `version` INTEGER NOT NULL, `id` INTEGER PRIMARY KEY AUTOINCREMENT NOT NULL)");
            }
        };
    }

    public final Migration getMigration3_4() {
        return (Migration) migration3_4$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration3_4_delegate$lambda$1() {
        return new androidx.room.migration.Migration(3, 4) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("EditorDatabase", "migrate: 3 to 4");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN smallWallpaperScreenshotUri TEXT");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN largePortWallpaperScreenshotUri TEXT");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN largeLandWallpaperScreenshotUri TEXT");
            }
        };
    }

    public final Migration getMigration4_5() {
        return (Migration) migration4_5$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration4_5_delegate$lambda$2() {
        return new androidx.room.migration.Migration(4, 5) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("EditorDatabase", "migrate: 4 to 5");
                db.execSQL("ALTER TABLE preset_templates ADD COLUMN templateId TEXT DEFAULT 'UNDEFINE'");
                db.execSQL("ALTER TABLE preset_templates ADD COLUMN systemVersion TEXT DEFAULT 'UNDEFINE'");
            }
        };
    }

    public final Migration getMigration5_6() {
        return (Migration) migration5_6$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration5_6_delegate$lambda$3() {
        return new androidx.room.migration.Migration(5, 6) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("EditorDatabase", "migrate: 5 to 6");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN hideFlag INTEGER not null default 0");
            }
        };
    }

    public final Migration getMigration6_7() {
        return (Migration) migration6_7$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration6_7_delegate$lambda$4() {
        return new androidx.room.migration.Migration(6, 7) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("EditorDatabase", "migrate: 6 to 7");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN magicType INTEGER not null default 0");
            }
        };
    }

    public final Migration getMigration7_8() {
        return (Migration) migration7_8$delegate.getValue();
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [com.miui.keyguard.editor.data.db.androidx.room.migration.Migration] */
    public static final androidx.room.migration.Migration migration7_8_delegate$lambda$5() {
        return new androidx.room.migration.Migration(7, 8) { // from class: com.miui.keyguard.editor.data.db.androidx.room.migration.Migration
            @Override // androidx.room.migration.Migration
            public void migrate(SupportSQLiteDatabase db) {
                Intrinsics.checkNotNullParameter(db, "db");
                Log.i("EditorDatabase", "migrate: 7 to 8");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN isDarkWallpaper INTEGER not null default 0");
                db.execSQL("ALTER TABLE template_history_config ADD COLUMN isAiGenerated INTEGER not null default 0");
            }
        };
    }
}
