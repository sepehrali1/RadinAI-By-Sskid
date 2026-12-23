package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.InvalidationTracker;
import androidx.room.RoomMasterTable;
import androidx.room.RoomOpenDelegate;
import androidx.room.migration.AutoMigrationSpec;
import androidx.room.migration.Migration;
import androidx.room.util.DBUtil;
import androidx.room.util.TableInfo;
import androidx.sqlite.SQLite;
import androidx.sqlite.SQLiteConnection;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;

/* JADX INFO: compiled from: RadinDatabase_Impl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\b\u0010\u0011\u001a\u00020\u0012H\u0014J\b\u0010\u0013\u001a\u00020\u0014H\u0014J\b\u0010\u0015\u001a\u00020\u0016H\u0016J\"\u0010\u0017\u001a\u001c\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0019\u0012\u000e\u0012\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00190\u001a0\u0018H\u0014J\u0016\u0010\u001b\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u00190\u001cH\u0016J*\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001a2\u001a\u0010 \u001a\u0016\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00020\u001d0\u0019\u0012\u0004\u0012\u00020\u001d0\u0018H\u0016J\b\u0010!\u001a\u00020\u0006H\u0016J\b\u0010\"\u001a\u00020\bH\u0016J\b\u0010#\u001a\u00020\nH\u0016J\b\u0010$\u001a\u00020\fH\u0016J\b\u0010%\u001a\u00020\u000eH\u0016J\b\u0010&\u001a\u00020\u0010H\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\u0005X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b(\u0012\b\b)\u0012\u0004\b\u0003\u0010\u0000¨\u0006'"}, d2 = {"Lcom/example/data/local/RadinDatabase_Impl;", "Lcom/example/data/local/RadinDatabase;", "<init>", "()V", "_conversationDao", "Lkotlin/Lazy;", "Lcom/example/data/local/ConversationDao;", "_messageDao", "Lcom/example/data/local/MessageDao;", "_projectDao", "Lcom/example/data/local/ProjectDao;", "_libraryDao", "Lcom/example/data/local/LibraryDao;", "_memoryDao", "Lcom/example/data/local/MemoryDao;", "_customPersonalityDao", "Lcom/example/data/local/CustomPersonalityDao;", "createOpenDelegate", "Landroidx/room/RoomOpenDelegate;", "createInvalidationTracker", "Landroidx/room/InvalidationTracker;", "clearAllTables", "", "getRequiredTypeConverterClasses", "", "Lkotlin/reflect/KClass;", "", "getRequiredAutoMigrationSpecClasses", "", "Landroidx/room/migration/AutoMigrationSpec;", "createAutoMigrations", "Landroidx/room/migration/Migration;", "autoMigrationSpecs", "conversationDao", "messageDao", "projectDao", "libraryDao", "memoryDao", "customPersonalityDao", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinDatabase_Impl extends RadinDatabase {
    public static final int $stable = RadinDatabase.$stable;
    private final Lazy<ConversationDao> _conversationDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._conversationDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<MessageDao> _messageDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._messageDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<ProjectDao> _projectDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._projectDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<LibraryDao> _libraryDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda3
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._libraryDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<MemoryDao> _memoryDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda4
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._memoryDao$lambda$0(this.f$0);
        }
    });
    private final Lazy<CustomPersonalityDao> _customPersonalityDao = LazyKt.lazy(new Function0() { // from class: com.example.data.local.RadinDatabase_Impl$$ExternalSyntheticLambda5
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RadinDatabase_Impl._customPersonalityDao$lambda$0(this.f$0);
        }
    });

    static final ConversationDao_Impl _conversationDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new ConversationDao_Impl(radinDatabase_Impl);
    }

    static final MessageDao_Impl _messageDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new MessageDao_Impl(radinDatabase_Impl);
    }

    static final ProjectDao_Impl _projectDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new ProjectDao_Impl(radinDatabase_Impl);
    }

    static final LibraryDao_Impl _libraryDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new LibraryDao_Impl(radinDatabase_Impl);
    }

    static final MemoryDao_Impl _memoryDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new MemoryDao_Impl(radinDatabase_Impl);
    }

    static final CustomPersonalityDao_Impl _customPersonalityDao$lambda$0(RadinDatabase_Impl radinDatabase_Impl) {
        return new CustomPersonalityDao_Impl(radinDatabase_Impl);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // androidx.room.RoomDatabase
    public RoomOpenDelegate createOpenDelegate() {
        return new RoomOpenDelegate() { // from class: com.example.data.local.RadinDatabase_Impl$createOpenDelegate$_openDelegate$1
            @Override // androidx.room.RoomOpenDelegate
            public void onCreate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPostMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
            }

            {
                super(2, "1b46b77e104b24428fd82bbc6e697488", "18eef2fa4fc9415e5ac220f38f0b7197");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void createAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `conversations` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `title` TEXT NOT NULL, `speedMode` TEXT NOT NULL, `projectId` TEXT, `personalityId` TEXT NOT NULL, `category` TEXT NOT NULL, `messageCount` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `messages` (`id` TEXT NOT NULL, `conversationId` TEXT NOT NULL, `role` TEXT NOT NULL, `text` TEXT NOT NULL, `speedMode` TEXT NOT NULL, `attachmentName` TEXT, `attachmentMime` TEXT, `attachmentLocalPath` TEXT, `reaction` INTEGER NOT NULL, `isError` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `projects` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `name` TEXT NOT NULL, `description` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `library_items` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `type` TEXT NOT NULL, `title` TEXT NOT NULL, `promptOrSummary` TEXT NOT NULL, `filePath` TEXT, `mimeType` TEXT, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `memories` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `content` TEXT NOT NULL, `createdAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, "CREATE TABLE IF NOT EXISTS `custom_personalities` (`id` TEXT NOT NULL, `userId` TEXT NOT NULL, `name` TEXT NOT NULL, `nameFa` TEXT NOT NULL, `shortDesc` TEXT NOT NULL, `category` TEXT NOT NULL, `tone` TEXT NOT NULL, `responseLength` TEXT NOT NULL, `formality` INTEGER NOT NULL, `writingStyle` TEXT NOT NULL, `systemPrompt` TEXT NOT NULL, `languagePref` TEXT NOT NULL, `colorHex` TEXT NOT NULL, `secondaryColorHex` TEXT NOT NULL, `iconKey` TEXT NOT NULL, `isGlobalAdmin` INTEGER NOT NULL, `createdAt` INTEGER NOT NULL, `updatedAt` INTEGER NOT NULL, PRIMARY KEY(`id`))");
                SQLite.execSQL(connection, RoomMasterTable.CREATE_QUERY);
                SQLite.execSQL(connection, "INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, '1b46b77e104b24428fd82bbc6e697488')");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void dropAllTables(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `conversations`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `messages`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `projects`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `library_items`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `memories`");
                SQLite.execSQL(connection, "DROP TABLE IF EXISTS `custom_personalities`");
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onOpen(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                this.this$0.internalInitInvalidationTracker(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public void onPreMigrate(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                DBUtil.dropFtsSyncTriggers(connection);
            }

            @Override // androidx.room.RoomOpenDelegate
            public RoomOpenDelegate.ValidationResult onValidateSchema(SQLiteConnection connection) {
                Intrinsics.checkNotNullParameter(connection, "connection");
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                linkedHashMap.put(LinkHeader.Parameters.Title, new TableInfo.Column(LinkHeader.Parameters.Title, "TEXT", true, 0, null, 1));
                linkedHashMap.put("speedMode", new TableInfo.Column("speedMode", "TEXT", true, 0, null, 1));
                linkedHashMap.put("projectId", new TableInfo.Column("projectId", "TEXT", false, 0, null, 1));
                linkedHashMap.put("personalityId", new TableInfo.Column("personalityId", "TEXT", true, 0, null, 1));
                linkedHashMap.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, 1));
                linkedHashMap.put("messageCount", new TableInfo.Column("messageCount", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                linkedHashMap.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo = new TableInfo("conversations", linkedHashMap, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo2 = TableInfo.INSTANCE.read(connection, "conversations");
                if (!tableInfo.equals(tableInfo2)) {
                    return new RoomOpenDelegate.ValidationResult(false, "conversations(com.example.data.local.ConversationEntity).\n Expected:\n" + tableInfo + "\n Found:\n" + tableInfo2);
                }
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap2.put("conversationId", new TableInfo.Column("conversationId", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("role", new TableInfo.Column("role", "TEXT", true, 0, null, 1));
                linkedHashMap2.put(ContentType.Text.TYPE, new TableInfo.Column(ContentType.Text.TYPE, "TEXT", true, 0, null, 1));
                linkedHashMap2.put("speedMode", new TableInfo.Column("speedMode", "TEXT", true, 0, null, 1));
                linkedHashMap2.put("attachmentName", new TableInfo.Column("attachmentName", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("attachmentMime", new TableInfo.Column("attachmentMime", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("attachmentLocalPath", new TableInfo.Column("attachmentLocalPath", "TEXT", false, 0, null, 1));
                linkedHashMap2.put("reaction", new TableInfo.Column("reaction", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("isError", new TableInfo.Column("isError", "INTEGER", true, 0, null, 1));
                linkedHashMap2.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo3 = new TableInfo("messages", linkedHashMap2, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo4 = TableInfo.INSTANCE.read(connection, "messages");
                if (!tableInfo3.equals(tableInfo4)) {
                    return new RoomOpenDelegate.ValidationResult(false, "messages(com.example.data.local.MessageEntity).\n Expected:\n" + tableInfo3 + "\n Found:\n" + tableInfo4);
                }
                LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                linkedHashMap3.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap3.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("description", new TableInfo.Column("description", "TEXT", true, 0, null, 1));
                linkedHashMap3.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                linkedHashMap3.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo5 = new TableInfo("projects", linkedHashMap3, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo6 = TableInfo.INSTANCE.read(connection, "projects");
                if (!tableInfo5.equals(tableInfo6)) {
                    return new RoomOpenDelegate.ValidationResult(false, "projects(com.example.data.local.ProjectEntity).\n Expected:\n" + tableInfo5 + "\n Found:\n" + tableInfo6);
                }
                LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                linkedHashMap4.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap4.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                linkedHashMap4.put("type", new TableInfo.Column("type", "TEXT", true, 0, null, 1));
                linkedHashMap4.put(LinkHeader.Parameters.Title, new TableInfo.Column(LinkHeader.Parameters.Title, "TEXT", true, 0, null, 1));
                linkedHashMap4.put("promptOrSummary", new TableInfo.Column("promptOrSummary", "TEXT", true, 0, null, 1));
                linkedHashMap4.put("filePath", new TableInfo.Column("filePath", "TEXT", false, 0, null, 1));
                linkedHashMap4.put("mimeType", new TableInfo.Column("mimeType", "TEXT", false, 0, null, 1));
                linkedHashMap4.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo7 = new TableInfo("library_items", linkedHashMap4, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo8 = TableInfo.INSTANCE.read(connection, "library_items");
                if (!tableInfo7.equals(tableInfo8)) {
                    return new RoomOpenDelegate.ValidationResult(false, "library_items(com.example.data.local.LibraryItemEntity).\n Expected:\n" + tableInfo7 + "\n Found:\n" + tableInfo8);
                }
                LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                linkedHashMap5.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap5.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("content", new TableInfo.Column("content", "TEXT", true, 0, null, 1));
                linkedHashMap5.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo9 = new TableInfo("memories", linkedHashMap5, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo10 = TableInfo.INSTANCE.read(connection, "memories");
                if (!tableInfo9.equals(tableInfo10)) {
                    return new RoomOpenDelegate.ValidationResult(false, "memories(com.example.data.local.MemoryEntity).\n Expected:\n" + tableInfo9 + "\n Found:\n" + tableInfo10);
                }
                LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                linkedHashMap6.put("id", new TableInfo.Column("id", "TEXT", true, 1, null, 1));
                linkedHashMap6.put("userId", new TableInfo.Column("userId", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("name", new TableInfo.Column("name", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("nameFa", new TableInfo.Column("nameFa", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("shortDesc", new TableInfo.Column("shortDesc", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("category", new TableInfo.Column("category", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("tone", new TableInfo.Column("tone", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("responseLength", new TableInfo.Column("responseLength", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("formality", new TableInfo.Column("formality", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("writingStyle", new TableInfo.Column("writingStyle", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("systemPrompt", new TableInfo.Column("systemPrompt", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("languagePref", new TableInfo.Column("languagePref", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("colorHex", new TableInfo.Column("colorHex", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("secondaryColorHex", new TableInfo.Column("secondaryColorHex", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("iconKey", new TableInfo.Column("iconKey", "TEXT", true, 0, null, 1));
                linkedHashMap6.put("isGlobalAdmin", new TableInfo.Column("isGlobalAdmin", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("createdAt", new TableInfo.Column("createdAt", "INTEGER", true, 0, null, 1));
                linkedHashMap6.put("updatedAt", new TableInfo.Column("updatedAt", "INTEGER", true, 0, null, 1));
                TableInfo tableInfo11 = new TableInfo("custom_personalities", linkedHashMap6, new LinkedHashSet(), new LinkedHashSet());
                TableInfo tableInfo12 = TableInfo.INSTANCE.read(connection, "custom_personalities");
                if (!tableInfo11.equals(tableInfo12)) {
                    return new RoomOpenDelegate.ValidationResult(false, "custom_personalities(com.example.data.local.CustomPersonalityEntity).\n Expected:\n" + tableInfo11 + "\n Found:\n" + tableInfo12);
                }
                return new RoomOpenDelegate.ValidationResult(true, null);
            }
        };
    }

    @Override // androidx.room.RoomDatabase
    protected InvalidationTracker createInvalidationTracker() {
        return new InvalidationTracker(this, new LinkedHashMap(), new LinkedHashMap(), "conversations", "messages", "projects", "library_items", "memories", "custom_personalities");
    }

    @Override // androidx.room.RoomDatabase
    public void clearAllTables() {
        super.performClear(false, "conversations", "messages", "projects", "library_items", "memories", "custom_personalities");
    }

    @Override // androidx.room.RoomDatabase
    protected Map<KClass<?>, List<KClass<?>>> getRequiredTypeConverterClasses() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ConversationDao.class), ConversationDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(MessageDao.class), MessageDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(ProjectDao.class), ProjectDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(LibraryDao.class), LibraryDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(MemoryDao.class), MemoryDao_Impl.INSTANCE.getRequiredConverters());
        linkedHashMap.put(Reflection.getOrCreateKotlinClass(CustomPersonalityDao.class), CustomPersonalityDao_Impl.INSTANCE.getRequiredConverters());
        return linkedHashMap;
    }

    @Override // androidx.room.RoomDatabase
    public Set<KClass<? extends AutoMigrationSpec>> getRequiredAutoMigrationSpecClasses() {
        return new LinkedHashSet();
    }

    @Override // androidx.room.RoomDatabase
    public List<Migration> createAutoMigrations(Map<KClass<? extends AutoMigrationSpec>, ? extends AutoMigrationSpec> autoMigrationSpecs) {
        Intrinsics.checkNotNullParameter(autoMigrationSpecs, "autoMigrationSpecs");
        return new ArrayList();
    }

    @Override // com.example.data.local.RadinDatabase
    public ConversationDao conversationDao() {
        return this._conversationDao.getValue();
    }

    @Override // com.example.data.local.RadinDatabase
    public MessageDao messageDao() {
        return this._messageDao.getValue();
    }

    @Override // com.example.data.local.RadinDatabase
    public ProjectDao projectDao() {
        return this._projectDao.getValue();
    }

    @Override // com.example.data.local.RadinDatabase
    public LibraryDao libraryDao() {
        return this._libraryDao.getValue();
    }

    @Override // com.example.data.local.RadinDatabase
    public MemoryDao memoryDao() {
        return this._memoryDao.getValue();
    }

    @Override // com.example.data.local.RadinDatabase
    public CustomPersonalityDao customPersonalityDao() {
        return this._customPersonalityDao.getValue();
    }
}
