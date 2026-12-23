package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.exifinterface.media.ExifInterface;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.Json;

/* JADX INFO: compiled from: GenerateObjectResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0002B7\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006\u0012\u0012\b\u0002\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u0013\u001a\u0004\u0018\u00018\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001c\u0010\u0005\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR$\u0010\u0007\u001a\f\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\bX\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/ai/type/GenerateObjectResponse;", ExifInterface.GPS_DIRECTION_TRUE, "", "response", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "schema", "Lcom/google/firebase/ai/type/JsonSchema;", "instances", "", "<init>", "(Lcom/google/firebase/ai/type/GenerateContentResponse;Lcom/google/firebase/ai/type/JsonSchema;Ljava/util/List;)V", "getResponse", "()Lcom/google/firebase/ai/type/GenerateContentResponse;", "getSchema$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/JsonSchema;", "getInstances$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/List;", "setInstances$com_google_firebase_ai_logic_firebase_ai", "(Ljava/util/List;)V", "getObject", "candidateIndex", "", "(I)Ljava/lang/Object;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerateObjectResponse<T> {
    private List<T> instances;
    private final GenerateContentResponse response;
    private final JsonSchema<T> schema;

    public GenerateObjectResponse(GenerateContentResponse response, JsonSchema<T> jsonSchema, List<T> list) {
        Intrinsics.checkNotNullParameter(response, "response");
        this.response = response;
        this.schema = jsonSchema;
        this.instances = list;
    }

    public /* synthetic */ GenerateObjectResponse(GenerateContentResponse generateContentResponse, JsonSchema jsonSchema, List list, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(generateContentResponse, (i & 2) != 0 ? null : jsonSchema, (i & 4) != 0 ? null : list);
    }

    public final GenerateContentResponse getResponse() {
        return this.response;
    }

    public final JsonSchema<T> getSchema$com_google_firebase_ai_logic_firebase_ai() {
        return this.schema;
    }

    public final List<T> getInstances$com_google_firebase_ai_logic_firebase_ai() {
        return this.instances;
    }

    public final void setInstances$com_google_firebase_ai_logic_firebase_ai(List<T> list) {
        this.instances = list;
    }

    public static /* synthetic */ Object getObject$default(GenerateObjectResponse generateObjectResponse, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = 0;
        }
        return generateObjectResponse.getObject(i);
    }

    public final T getObject(int candidateIndex) {
        T t;
        T t2;
        synchronized (this) {
            ArrayList arrayList = this.instances;
            if (arrayList != null && (t2 = (T) CollectionsKt.getOrNull(arrayList, candidateIndex)) != null) {
                return t2;
            }
            if (this.schema == null) {
                return null;
            }
            Candidate candidate = (Candidate) CollectionsKt.getOrNull(this.response.getCandidates(), candidateIndex);
            if (candidate == null) {
                return null;
            }
            List<Part> parts = candidate.getContent().getParts();
            ArrayList arrayList2 = new ArrayList();
            for (T t3 : parts) {
                if (!((Part) t3).getIsThought()) {
                    arrayList2.add(t3);
                }
            }
            ArrayList arrayList3 = new ArrayList();
            for (T t4 : arrayList2) {
                if (t4 instanceof TextPart) {
                    arrayList3.add(t4);
                }
            }
            String strJoinToString$default = CollectionsKt.joinToString$default(arrayList3, ServerSentEventKt.SPACE, null, null, 0, null, new Function1() { // from class: com.google.firebase.ai.type.GenerateObjectResponse$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return GenerateObjectResponse.getObject$lambda$0$2((TextPart) obj);
                }
            }, 30, null);
            if (strJoinToString$default.length() == 0) {
                t = null;
            } else {
                try {
                    t = (T) Json.INSTANCE.decodeFromString(this.schema.getSerializer(), strJoinToString$default);
                } catch (Exception unused) {
                    t = null;
                }
            }
            if (arrayList == null) {
                int size = this.response.getCandidates().size();
                ArrayList arrayList4 = new ArrayList(size);
                for (int i = 0; i < size; i++) {
                    arrayList4.add(null);
                }
                arrayList = arrayList4;
                this.instances = arrayList;
            }
            if (candidateIndex < arrayList.size()) {
                arrayList.set(candidateIndex, t);
            }
            return t;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence getObject$lambda$0$2(TextPart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }
}
