package com.miui.keyguard.editor.data.db;

import android.content.Context;
import android.util.Log;
import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;
import com.miui.keyguard.editor.data.db.migrations.Migration1To2;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: EditorDatabase.kt */
@Database
@Metadata
/* loaded from: classes2.dex */
public abstract class EditorDatabase extends RoomDatabase {
    public static final Companion Companion = new Companion(null);
    public static EditorDatabase INSTANCE;

    public abstract PresetTemplateDao getPresetTemplateDao();

    public abstract TemplateHistoryDao getTemplateHistoryDao();

    /* compiled from: EditorDatabase.kt */
    @Metadata
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }

        public final EditorDatabase getInstance(Context context) {
            EditorDatabase editorDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            EditorDatabase editorDatabase2 = EditorDatabase.INSTANCE;
            if (editorDatabase2 != null) {
                return editorDatabase2;
            }
            synchronized (this) {
                editorDatabase = EditorDatabase.INSTANCE;
                if (editorDatabase == null) {
                    RoomDatabase.Builder databaseBuilder = Room.databaseBuilder(context, EditorDatabase.class, "editor.db");
                    Migration1To2 migration1To2 = new Migration1To2();
                    MIGRATION migration = MIGRATION.INSTANCE;
                    editorDatabase = (EditorDatabase) databaseBuilder.addMigrations(migration1To2, migration.getMigration2_3(), migration.getMigration3_4(), migration.getMigration4_5(), migration.getMigration5_6(), migration.getMigration6_7(), migration.getMigration7_8()).fallbackToDestructiveMigrationOnDowngrade().addCallback(new RoomDatabase.Callback() { // from class: com.miui.keyguard.editor.data.db.EditorDatabase$Companion$getInstance$1$1
                        @Override // androidx.room.RoomDatabase.Callback
                        public void onDestructiveMigration(SupportSQLiteDatabase db) {
                            Intrinsics.checkNotNullParameter(db, "db");
                            Log.w("EditorDatabase", "Database downgrade detected ,database version is " + db.getVersion());
                        }
                    }).fallbackToDestructiveMigration().build();
                }
            }
            return editorDatabase;
        }
    }
}
