package com.example.data.local;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b'\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0004\u001a\u00020\u0005H&J\b\u0010\u0006\u001a\u00020\u0007H&J\b\u0010\b\u001a\u00020\tH&J\b\u0010\n\u001a\u00020\u000bH&J\b\u0010\f\u001a\u00020\rH&J\b\u0010\u000e\u001a\u00020\u000fH&Ê\u0001B\b\u0012\u0012*\b\u0013\u0012&\b\fJ\u0004\b\t0\u0014J\u0004\b\t0\u0015J\u0004\b\t0\u0016J\u0004\b\t0\u0017J\u0004\b\t0\u0018J\u0004\b\t0\u0019\u0012\b\b\u001a\u0012\u0004\b\u0003\u0010\u0004\u0012\b\b\u001b\u0012\u0004\b\u0007\u0010\u0000Ê\u0001\f\b\u001c\u0012\b\b\u001d\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0011"}, d2 = {"Lcom/example/data/local/RadinDatabase;", "Landroidx/room/RoomDatabase;", "<init>", "()V", "conversationDao", "Lcom/example/data/local/ConversationDao;", "messageDao", "Lcom/example/data/local/MessageDao;", "projectDao", "Lcom/example/data/local/ProjectDao;", "libraryDao", "Lcom/example/data/local/LibraryDao;", "memoryDao", "Lcom/example/data/local/MemoryDao;", "customPersonalityDao", "Lcom/example/data/local/CustomPersonalityDao;", "Companion", "app", "Landroidx/room/Database;", "entities", "Lcom/example/data/local/ConversationEntity;", "Lcom/example/data/local/MessageEntity;", "Lcom/example/data/local/ProjectEntity;", "Lcom/example/data/local/LibraryItemEntity;", "Lcom/example/data/local/MemoryEntity;", "Lcom/example/data/local/CustomPersonalityEntity;", "version", "exportSchema", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public abstract class RadinDatabase extends RoomDatabase {
    private static volatile RadinDatabase INSTANCE;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public abstract ConversationDao conversationDao();

    public abstract CustomPersonalityDao customPersonalityDao();

    public abstract LibraryDao libraryDao();

    public abstract MemoryDao memoryDao();

    public abstract MessageDao messageDao();

    public abstract ProjectDao projectDao();

    /* JADX INFO: compiled from: RadinDatabase.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u000e\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\bR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\t"}, d2 = {"Lcom/example/data/local/RadinDatabase$Companion;", "", "<init>", "()V", "INSTANCE", "Lcom/example/data/local/RadinDatabase;", "getInstance", "context", "Landroid/content/Context;", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final RadinDatabase getInstance(Context context) {
            RadinDatabase radinDatabase;
            Intrinsics.checkNotNullParameter(context, "context");
            RadinDatabase radinDatabase2 = RadinDatabase.INSTANCE;
            if (radinDatabase2 != null) {
                return radinDatabase2;
            }
            synchronized (this) {
                radinDatabase = RadinDatabase.INSTANCE;
                if (radinDatabase == null) {
                    Context applicationContext = context.getApplicationContext();
                    Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                    RoomDatabase roomDatabaseBuild = Room.databaseBuilder(applicationContext, RadinDatabase.class, "radin_bot.db").addMigrations(RadinDatabaseKt.getMIGRATION_1_2()).fallbackToDestructiveMigration(true).build();
                    Companion companion = RadinDatabase.INSTANCE;
                    RadinDatabase.INSTANCE = (RadinDatabase) roomDatabaseBuild;
                    radinDatabase = (RadinDatabase) roomDatabaseBuild;
                }
            }
            return radinDatabase;
        }
    }
}
