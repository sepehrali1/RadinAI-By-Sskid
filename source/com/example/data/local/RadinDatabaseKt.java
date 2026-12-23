package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.migration.Migration;
import androidx.sqlite.db.SupportSQLiteDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, d2 = {"MIGRATION_1_2", "Landroidx/room/migration/Migration;", "getMIGRATION_1_2", "()Landroidx/room/migration/Migration;", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinDatabaseKt {
    private static final Migration MIGRATION_1_2 = new Migration() { // from class: com.example.data.local.RadinDatabaseKt$MIGRATION_1_2$1
        @Override // androidx.room.migration.Migration
        public void migrate(SupportSQLiteDatabase db) {
            Intrinsics.checkNotNullParameter(db, "db");
            db.execSQL("ALTER TABLE conversations ADD COLUMN personalityId TEXT NOT NULL DEFAULT 'radin_default'");
            db.execSQL("CREATE TABLE IF NOT EXISTS custom_personalities (\n    id TEXT NOT NULL PRIMARY KEY,\n    userId TEXT NOT NULL,\n    name TEXT NOT NULL,\n    nameFa TEXT NOT NULL,\n    shortDesc TEXT NOT NULL,\n    category TEXT NOT NULL,\n    tone TEXT NOT NULL,\n    responseLength TEXT NOT NULL,\n    formality INTEGER NOT NULL,\n    writingStyle TEXT NOT NULL,\n    systemPrompt TEXT NOT NULL,\n    languagePref TEXT NOT NULL,\n    colorHex TEXT NOT NULL,\n    secondaryColorHex TEXT NOT NULL,\n    iconKey TEXT NOT NULL,\n    isGlobalAdmin INTEGER NOT NULL,\n    createdAt INTEGER NOT NULL,\n    updatedAt INTEGER NOT NULL\n)");
        }
    };

    public static final Migration getMIGRATION_1_2() {
        return MIGRATION_1_2;
    }
}
