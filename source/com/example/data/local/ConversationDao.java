package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.LinkHeader;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nJ2\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u0007H'b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\rJ&\u0010\u000e\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000f\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0011¢\u0006\u0002\u0010\u0010J$\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0005H§@b\f\b\u0016\u0012\b\b\u0017\u0012\u0004\b\u0003\u0010\u0002¢\u0006\u0002\u0010\u0015J4\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001d¢\u0006\u0002\u0010\u001cJ4\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b( ¢\u0006\u0002\u0010\u001cJ4\u0010!\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u00072\u0006\u0010\u001a\u001a\u00020\u001bH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(#¢\u0006\u0002\u0010\u001cJ6\u0010$\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u00072\b\u0010\f\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u001a\u001a\u00020\u001bH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(%¢\u0006\u0002\u0010\u001cJ$\u0010&\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b('¢\u0006\u0002\u0010\u0010J$\u0010(\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b()¢\u0006\u0002\u0010\u0010Ê\u0001\u0002\b+¨\u0006*À\u0006\u0003"}, d2 = {"Lcom/example/data/local/ConversationDao;", "", "observeConversations", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/ConversationEntity;", "userId", "", "Landroidx/room/Query;", Values.VECTOR_MAP_VECTORS_KEY, "SELECT * FROM conversations WHERE userId = :userId ORDER BY updatedAt DESC", "observeProjectConversations", "projectId", "SELECT * FROM conversations WHERE userId = :userId AND projectId = :projectId ORDER BY updatedAt DESC", "getById", "id", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "SELECT * FROM conversations WHERE id = :id LIMIT 1", "upsert", "", "conversation", "(Lcom/example/data/local/ConversationEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Insert;", "onConflict", "rename", LinkHeader.Parameters.Title, "updatedAt", "", "(Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UPDATE conversations SET title = :title, updatedAt = :updatedAt WHERE id = :id", "updateSpeedMode", "mode", "UPDATE conversations SET speedMode = :mode, updatedAt = :updatedAt WHERE id = :id", "updatePersonality", "personalityId", "UPDATE conversations SET personalityId = :personalityId, updatedAt = :updatedAt WHERE id = :id", "assignProject", "UPDATE conversations SET projectId = :projectId, updatedAt = :updatedAt WHERE id = :id", "deleteById", "DELETE FROM conversations WHERE id = :id", "deleteAllForUser", "DELETE FROM conversations WHERE userId = :userId", "app", "Landroidx/room/Dao;"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface ConversationDao {
    Object assignProject(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object deleteAllForUser(String str, Continuation<? super Unit> continuation);

    Object deleteById(String str, Continuation<? super Unit> continuation);

    Object getById(String str, Continuation<? super ConversationEntity> continuation);

    Flow<List<ConversationEntity>> observeConversations(String userId);

    Flow<List<ConversationEntity>> observeProjectConversations(String userId, String projectId);

    Object rename(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updatePersonality(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object updateSpeedMode(String str, String str2, long j, Continuation<? super Unit> continuation);

    Object upsert(ConversationEntity conversationEntity, Continuation<? super Unit> continuation);
}
