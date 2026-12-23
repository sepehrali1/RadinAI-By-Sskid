package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nJ$\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H§@b\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\u0003\u0010\u0002¢\u0006\u0002\u0010\u000eJ$\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0014¢\u0006\u0002\u0010\u0013Ê\u0001\u0002\b\u0016¨\u0006\u0015À\u0006\u0003"}, d2 = {"Lcom/example/data/local/CustomPersonalityDao;", "", "observeForUser", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/CustomPersonalityEntity;", "userId", "", "Landroidx/room/Query;", Values.VECTOR_MAP_VECTORS_KEY, "SELECT * FROM custom_personalities WHERE userId = :userId OR isGlobalAdmin = 1 ORDER BY updatedAt DESC", "upsert", "", "entity", "(Lcom/example/data/local/CustomPersonalityEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Insert;", "onConflict", "deleteById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DELETE FROM custom_personalities WHERE id = :id", "app", "Landroidx/room/Dao;"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface CustomPersonalityDao {
    Object deleteById(String str, Continuation<? super Unit> continuation);

    Flow<List<CustomPersonalityEntity>> observeForUser(String userId);

    Object upsert(CustomPersonalityEntity customPersonalityEntity, Continuation<? super Unit> continuation);
}
