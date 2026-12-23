package com.example.data.local;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: RadinDatabase.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\bg\u0018\u00002\u00020\u0001J*\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u00032\u0006\u0010\u0006\u001a\u00020\u0007H'b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\nJ*\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\fJ$\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0005H§@b\f\b\u0011\u0012\b\b\u0012\u0012\u0004\b\u0003\u0010\u0002¢\u0006\u0002\u0010\u0010J,\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0017¢\u0006\u0002\u0010\u0016J,\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u001aH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u001c¢\u0006\u0002\u0010\u001bJ,\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001fH§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(!¢\u0006\u0002\u0010 J$\u0010\"\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(#¢\u0006\u0002\u0010\fJ$\u0010$\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u0007H§@b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(&¢\u0006\u0002\u0010\fÊ\u0001\u0002\b(¨\u0006'À\u0006\u0003"}, d2 = {"Lcom/example/data/local/MessageDao;", "", "observeMessages", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/local/MessageEntity;", "conversationId", "", "Landroidx/room/Query;", Values.VECTOR_MAP_VECTORS_KEY, "SELECT * FROM messages WHERE conversationId = :conversationId ORDER BY createdAt ASC", "getMessages", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "upsert", "", ContentType.Message.TYPE, "(Lcom/example/data/local/MessageEntity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/room/Insert;", "onConflict", "updateText", "id", ContentType.Text.TYPE, "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UPDATE messages SET text = :text WHERE id = :id", "updateReaction", "reaction", "", "(Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "UPDATE messages SET reaction = :reaction WHERE id = :id", "deleteAfter", "afterTimestamp", "", "(Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DELETE FROM messages WHERE conversationId = :conversationId AND createdAt > :afterTimestamp", "deleteForConversation", "DELETE FROM messages WHERE conversationId = :conversationId", "deleteAllForUser", "userId", "DELETE FROM messages WHERE conversationId IN (SELECT id FROM conversations WHERE userId = :userId)", "app", "Landroidx/room/Dao;"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public interface MessageDao {
    Object deleteAfter(String str, long j, Continuation<? super Unit> continuation);

    Object deleteAllForUser(String str, Continuation<? super Unit> continuation);

    Object deleteForConversation(String str, Continuation<? super Unit> continuation);

    Object getMessages(String str, Continuation<? super List<MessageEntity>> continuation);

    Flow<List<MessageEntity>> observeMessages(String conversationId);

    Object updateReaction(String str, int i, Continuation<? super Unit> continuation);

    Object updateText(String str, String str2, Continuation<? super Unit> continuation);

    Object upsert(MessageEntity messageEntity, Continuation<? super Unit> continuation);
}
