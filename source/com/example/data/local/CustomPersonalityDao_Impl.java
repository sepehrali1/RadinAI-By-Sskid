package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.room.EntityInsertAdapter;
import androidx.room.RoomDatabase;
import androidx.room.coroutines.FlowUtil;
import androidx.room.util.DBUtil;
import androidx.room.util.SQLiteStatementUtil;
import androidx.sqlite.SQLiteConnection;
import androidx.sqlite.SQLiteStatement;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: CustomPersonalityDao_Impl.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\bH\u0096@¢\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0016J\u0016\u0010\u0012\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0011H\u0096@¢\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\u0003\u0010\u0000¨\u0006\u0016"}, d2 = {"Lcom/example/data/local/CustomPersonalityDao_Impl;", "Lcom/example/data/local/CustomPersonalityDao;", "__db", "Landroidx/room/RoomDatabase;", "<init>", "(Landroidx/room/RoomDatabase;)V", "__insertAdapterOfCustomPersonalityEntity", "Landroidx/room/EntityInsertAdapter;", "Lcom/example/data/local/CustomPersonalityEntity;", "upsert", "", "entity", "(Lcom/example/data/local/CustomPersonalityEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeForUser", "Lkotlinx/coroutines/flow/Flow;", "", "userId", "", "deleteById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CustomPersonalityDao_Impl implements CustomPersonalityDao {
    private final RoomDatabase __db;
    private final EntityInsertAdapter<CustomPersonalityEntity> __insertAdapterOfCustomPersonalityEntity;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    public CustomPersonalityDao_Impl(RoomDatabase __db) {
        Intrinsics.checkNotNullParameter(__db, "__db");
        this.__db = __db;
        this.__insertAdapterOfCustomPersonalityEntity = new EntityInsertAdapter<CustomPersonalityEntity>() { // from class: com.example.data.local.CustomPersonalityDao_Impl.1
            @Override // androidx.room.EntityInsertAdapter
            protected String createQuery() {
                return "INSERT OR REPLACE INTO `custom_personalities` (`id`,`userId`,`name`,`nameFa`,`shortDesc`,`category`,`tone`,`responseLength`,`formality`,`writingStyle`,`systemPrompt`,`languagePref`,`colorHex`,`secondaryColorHex`,`iconKey`,`isGlobalAdmin`,`createdAt`,`updatedAt`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            }

            /* JADX INFO: Access modifiers changed from: protected */
            @Override // androidx.room.EntityInsertAdapter
            public void bind(SQLiteStatement statement, CustomPersonalityEntity entity) {
                Intrinsics.checkNotNullParameter(statement, "statement");
                Intrinsics.checkNotNullParameter(entity, "entity");
                statement.mo8441bindText(1, entity.getId());
                statement.mo8441bindText(2, entity.getUserId());
                statement.mo8441bindText(3, entity.getName());
                statement.mo8441bindText(4, entity.getNameFa());
                statement.mo8441bindText(5, entity.getShortDesc());
                statement.mo8441bindText(6, entity.getCategory());
                statement.mo8441bindText(7, entity.getTone());
                statement.mo8441bindText(8, entity.getResponseLength());
                statement.mo8439bindLong(9, entity.getFormality());
                statement.mo8441bindText(10, entity.getWritingStyle());
                statement.mo8441bindText(11, entity.getSystemPrompt());
                statement.mo8441bindText(12, entity.getLanguagePref());
                statement.mo8441bindText(13, entity.getColorHex());
                statement.mo8441bindText(14, entity.getSecondaryColorHex());
                statement.mo8441bindText(15, entity.getIconKey());
                statement.mo8439bindLong(16, entity.isGlobalAdmin() ? 1L : 0L);
                statement.mo8439bindLong(17, entity.getCreatedAt());
                statement.mo8439bindLong(18, entity.getUpdatedAt());
            }
        };
    }

    @Override // com.example.data.local.CustomPersonalityDao
    public Object upsert(final CustomPersonalityEntity customPersonalityEntity, Continuation<? super Unit> continuation) {
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.example.data.local.CustomPersonalityDao_Impl$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomPersonalityDao_Impl.upsert$lambda$0(this.f$0, customPersonalityEntity, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    static final Unit upsert$lambda$0(CustomPersonalityDao_Impl customPersonalityDao_Impl, CustomPersonalityEntity customPersonalityEntity, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        customPersonalityDao_Impl.__insertAdapterOfCustomPersonalityEntity.insert(_connection, customPersonalityEntity);
        return Unit.INSTANCE;
    }

    @Override // com.example.data.local.CustomPersonalityDao
    public Flow<List<CustomPersonalityEntity>> observeForUser(final String userId) {
        Intrinsics.checkNotNullParameter(userId, "userId");
        final String str = "SELECT * FROM custom_personalities WHERE userId = ? OR isGlobalAdmin = 1 ORDER BY updatedAt DESC";
        return FlowUtil.createFlow(this.__db, false, new String[]{"custom_personalities"}, new Function1() { // from class: com.example.data.local.CustomPersonalityDao_Impl$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomPersonalityDao_Impl.observeForUser$lambda$0(str, userId, (SQLiteConnection) obj);
            }
        });
    }

    static final List observeForUser$lambda$0(String str, String str2, SQLiteConnection _connection) throws Throwable {
        SQLiteStatement sQLiteStatement;
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo8441bindText(1, str2);
            int columnIndexOrThrow = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "id");
            int columnIndexOrThrow2 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "userId");
            int columnIndexOrThrow3 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "name");
            int columnIndexOrThrow4 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "nameFa");
            int columnIndexOrThrow5 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "shortDesc");
            int columnIndexOrThrow6 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "category");
            int columnIndexOrThrow7 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "tone");
            int columnIndexOrThrow8 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "responseLength");
            int columnIndexOrThrow9 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "formality");
            int columnIndexOrThrow10 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "writingStyle");
            int columnIndexOrThrow11 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "systemPrompt");
            int columnIndexOrThrow12 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "languagePref");
            int columnIndexOrThrow13 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "colorHex");
            int columnIndexOrThrow14 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "secondaryColorHex");
            int columnIndexOrThrow15 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "iconKey");
            int columnIndexOrThrow16 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "isGlobalAdmin");
            int columnIndexOrThrow17 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "createdAt");
            int columnIndexOrThrow18 = SQLiteStatementUtil.getColumnIndexOrThrow(sQLiteStatementPrepare, "updatedAt");
            ArrayList arrayList = new ArrayList();
            while (sQLiteStatementPrepare.step()) {
                String text = sQLiteStatementPrepare.getText(columnIndexOrThrow);
                String text2 = sQLiteStatementPrepare.getText(columnIndexOrThrow2);
                String text3 = sQLiteStatementPrepare.getText(columnIndexOrThrow3);
                String text4 = sQLiteStatementPrepare.getText(columnIndexOrThrow4);
                String text5 = sQLiteStatementPrepare.getText(columnIndexOrThrow5);
                String text6 = sQLiteStatementPrepare.getText(columnIndexOrThrow6);
                String text7 = sQLiteStatementPrepare.getText(columnIndexOrThrow7);
                String text8 = sQLiteStatementPrepare.getText(columnIndexOrThrow8);
                int i = columnIndexOrThrow;
                int i2 = columnIndexOrThrow2;
                int i3 = (int) sQLiteStatementPrepare.getLong(columnIndexOrThrow9);
                String text9 = sQLiteStatementPrepare.getText(columnIndexOrThrow10);
                String text10 = sQLiteStatementPrepare.getText(columnIndexOrThrow11);
                String text11 = sQLiteStatementPrepare.getText(columnIndexOrThrow12);
                String text12 = sQLiteStatementPrepare.getText(columnIndexOrThrow13);
                String text13 = sQLiteStatementPrepare.getText(columnIndexOrThrow14);
                int i4 = columnIndexOrThrow15;
                String text14 = sQLiteStatementPrepare.getText(i4);
                int i5 = columnIndexOrThrow3;
                int i6 = columnIndexOrThrow16;
                int i7 = columnIndexOrThrow17;
                int i8 = columnIndexOrThrow18;
                sQLiteStatement = sQLiteStatementPrepare;
                try {
                    arrayList.add(new CustomPersonalityEntity(text, text2, text3, text4, text5, text6, text7, text8, i3, text9, text10, text11, text12, text13, text14, ((int) sQLiteStatementPrepare.getLong(i6)) != 0, sQLiteStatementPrepare.getLong(i7), sQLiteStatementPrepare.getLong(i8)));
                    columnIndexOrThrow18 = i8;
                    sQLiteStatementPrepare = sQLiteStatement;
                    columnIndexOrThrow3 = i5;
                    columnIndexOrThrow15 = i4;
                    columnIndexOrThrow16 = i6;
                    columnIndexOrThrow17 = i7;
                    columnIndexOrThrow = i;
                    columnIndexOrThrow2 = i2;
                } catch (Throwable th) {
                    th = th;
                    sQLiteStatement.close();
                    throw th;
                }
            }
            sQLiteStatementPrepare.close();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            sQLiteStatement = sQLiteStatementPrepare;
        }
    }

    @Override // com.example.data.local.CustomPersonalityDao
    public Object deleteById(final String str, Continuation<? super Unit> continuation) {
        final String str2 = "DELETE FROM custom_personalities WHERE id = ?";
        Object objPerformSuspending = DBUtil.performSuspending(this.__db, false, true, new Function1() { // from class: com.example.data.local.CustomPersonalityDao_Impl$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CustomPersonalityDao_Impl.deleteById$lambda$0(str2, str, (SQLiteConnection) obj);
            }
        }, continuation);
        return objPerformSuspending == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? objPerformSuspending : Unit.INSTANCE;
    }

    static final Unit deleteById$lambda$0(String str, String str2, SQLiteConnection _connection) {
        Intrinsics.checkNotNullParameter(_connection, "_connection");
        SQLiteStatement sQLiteStatementPrepare = _connection.prepare(str);
        try {
            sQLiteStatementPrepare.mo8441bindText(1, str2);
            sQLiteStatementPrepare.step();
            return Unit.INSTANCE;
        } finally {
            sQLiteStatementPrepare.close();
        }
    }

    /* JADX INFO: compiled from: CustomPersonalityDao_Impl.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/example/data/local/CustomPersonalityDao_Impl$Companion;", "", "<init>", "()V", "getRequiredConverters", "", "Lkotlin/reflect/KClass;", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        public final List<KClass<?>> getRequiredConverters() {
            return CollectionsKt.emptyList();
        }
    }
}
