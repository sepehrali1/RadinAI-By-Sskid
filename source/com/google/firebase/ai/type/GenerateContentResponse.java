package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.ai.InferenceSource;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: GenerateContentResponse.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001+B=\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u0003*\u00020\u0004H\u0002J\u0012\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u0003*\u00020\u0004H\u0002R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001a\u0010\u0018R!\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b\u001f\u0010\u0010R\u001d\u0010!\u001a\u0004\u0018\u00010\f8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001c\u001a\u0004\b\"\u0010\u0018R!\u0010$\u001a\b\u0012\u0004\u0012\u00020%0\u00038FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u001c\u001a\u0004\b&\u0010\u0010¨\u0006,"}, d2 = {"Lcom/google/firebase/ai/type/GenerateContentResponse;", "", "candidates", "", "Lcom/google/firebase/ai/type/Candidate;", "inferenceSource", "Lcom/google/firebase/ai/InferenceSource;", "promptFeedback", "Lcom/google/firebase/ai/type/PromptFeedback;", "usageMetadata", "Lcom/google/firebase/ai/type/UsageMetadata;", "modelVersion", "", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/InferenceSource;Lcom/google/firebase/ai/type/PromptFeedback;Lcom/google/firebase/ai/type/UsageMetadata;Ljava/lang/String;)V", "getCandidates", "()Ljava/util/List;", "getInferenceSource", "()Lcom/google/firebase/ai/InferenceSource;", "getPromptFeedback", "()Lcom/google/firebase/ai/type/PromptFeedback;", "getUsageMetadata", "()Lcom/google/firebase/ai/type/UsageMetadata;", "getModelVersion", "()Ljava/lang/String;", ContentType.Text.TYPE, "getText", "text$delegate", "Lkotlin/Lazy;", "functionCalls", "Lcom/google/firebase/ai/type/FunctionCallPart;", "getFunctionCalls", "functionCalls$delegate", "thoughtSummary", "getThoughtSummary", "thoughtSummary$delegate", "inlineDataParts", "Lcom/google/firebase/ai/type/InlineDataPart;", "getInlineDataParts", "inlineDataParts$delegate", "thoughtParts", "Lcom/google/firebase/ai/type/Part;", "nonThoughtParts", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GenerateContentResponse {
    private final List<Candidate> candidates;

    /* JADX INFO: renamed from: functionCalls$delegate, reason: from kotlin metadata */
    private final Lazy functionCalls;
    private final InferenceSource inferenceSource;

    /* JADX INFO: renamed from: inlineDataParts$delegate, reason: from kotlin metadata */
    private final Lazy inlineDataParts;
    private final String modelVersion;
    private final PromptFeedback promptFeedback;

    /* JADX INFO: renamed from: text$delegate, reason: from kotlin metadata */
    private final Lazy text;

    /* JADX INFO: renamed from: thoughtSummary$delegate, reason: from kotlin metadata */
    private final Lazy thoughtSummary;
    private final UsageMetadata usageMetadata;

    public GenerateContentResponse(List<Candidate> candidates, InferenceSource inferenceSource, PromptFeedback promptFeedback, UsageMetadata usageMetadata, String str) {
        Intrinsics.checkNotNullParameter(candidates, "candidates");
        Intrinsics.checkNotNullParameter(inferenceSource, "inferenceSource");
        this.candidates = candidates;
        this.inferenceSource = inferenceSource;
        this.promptFeedback = promptFeedback;
        this.usageMetadata = usageMetadata;
        this.modelVersion = str;
        this.text = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GenerateContentResponse.text_delegate$lambda$0(this.f$0);
            }
        });
        this.functionCalls = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GenerateContentResponse.functionCalls_delegate$lambda$0(this.f$0);
            }
        });
        this.thoughtSummary = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GenerateContentResponse.thoughtSummary_delegate$lambda$0(this.f$0);
            }
        });
        this.inlineDataParts = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GenerateContentResponse.inlineDataParts_delegate$lambda$0(this.f$0);
            }
        });
    }

    public final List<Candidate> getCandidates() {
        return this.candidates;
    }

    public final InferenceSource getInferenceSource() {
        return this.inferenceSource;
    }

    public final PromptFeedback getPromptFeedback() {
        return this.promptFeedback;
    }

    public final UsageMetadata getUsageMetadata() {
        return this.usageMetadata;
    }

    public final String getModelVersion() {
        return this.modelVersion;
    }

    public final String getText() {
        return (String) this.text.getValue();
    }

    static final String text_delegate$lambda$0(GenerateContentResponse generateContentResponse) {
        ArrayList arrayList;
        List<Part> listNonThoughtParts;
        Candidate candidate = (Candidate) CollectionsKt.firstOrNull((List) generateContentResponse.candidates);
        if (candidate == null || (listNonThoughtParts = generateContentResponse.nonThoughtParts(candidate)) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listNonThoughtParts) {
                if (obj instanceof TextPart) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        ArrayList arrayList3 = arrayList;
        if (arrayList3 == null || arrayList3.isEmpty()) {
            return null;
        }
        return CollectionsKt.joinToString$default(arrayList, ServerSentEventKt.SPACE, null, null, 0, null, new Function1() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GenerateContentResponse.text_delegate$lambda$0$0((TextPart) obj2);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence text_delegate$lambda$0$0(TextPart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final List<FunctionCallPart> getFunctionCalls() {
        return (List) this.functionCalls.getValue();
    }

    static final List functionCalls_delegate$lambda$0(GenerateContentResponse generateContentResponse) {
        ArrayList arrayList;
        List<Part> listNonThoughtParts;
        Candidate candidate = (Candidate) CollectionsKt.firstOrNull((List) generateContentResponse.candidates);
        if (candidate == null || (listNonThoughtParts = generateContentResponse.nonThoughtParts(candidate)) == null) {
            arrayList = null;
        } else {
            ArrayList arrayList2 = new ArrayList();
            for (Object obj : listNonThoughtParts) {
                if (obj instanceof FunctionCallPart) {
                    arrayList2.add(obj);
                }
            }
            arrayList = arrayList2;
        }
        return arrayList == null ? CollectionsKt.emptyList() : arrayList;
    }

    public final String getThoughtSummary() {
        return (String) this.thoughtSummary.getValue();
    }

    static final String thoughtSummary_delegate$lambda$0(GenerateContentResponse generateContentResponse) {
        List<Part> listThoughtParts;
        Candidate candidate = (Candidate) CollectionsKt.firstOrNull((List) generateContentResponse.candidates);
        if (candidate == null || (listThoughtParts = generateContentResponse.thoughtParts(candidate)) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listThoughtParts) {
            if (obj instanceof TextPart) {
                arrayList.add(obj);
            }
        }
        return CollectionsKt.joinToString$default(arrayList, ServerSentEventKt.SPACE, null, null, 0, null, new Function1() { // from class: com.google.firebase.ai.type.GenerateContentResponse$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return GenerateContentResponse.thoughtSummary_delegate$lambda$0$0((TextPart) obj2);
            }
        }, 30, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CharSequence thoughtSummary_delegate$lambda$0$0(TextPart it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getText();
    }

    public final List<InlineDataPart> getInlineDataParts() {
        return (List) this.inlineDataParts.getValue();
    }

    static final List inlineDataParts_delegate$lambda$0(GenerateContentResponse generateContentResponse) {
        List listPlus;
        List<Part> listNonThoughtParts;
        Candidate candidate = (Candidate) CollectionsKt.firstOrNull((List) generateContentResponse.candidates);
        if (candidate == null || (listNonThoughtParts = generateContentResponse.nonThoughtParts(candidate)) == null) {
            listPlus = null;
        } else {
            List<Part> list = listNonThoughtParts;
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (obj instanceof ImagePart) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = arrayList;
            ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList2, 10));
            Iterator it = arrayList2.iterator();
            while (it.hasNext()) {
                arrayList3.add(((ImagePart) it.next()).toInlineDataPart$com_google_firebase_ai_logic_firebase_ai());
            }
            ArrayList arrayList4 = arrayList3;
            ArrayList arrayList5 = new ArrayList();
            for (Object obj2 : list) {
                if (obj2 instanceof InlineDataPart) {
                    arrayList5.add(obj2);
                }
            }
            listPlus = CollectionsKt.plus((Collection) arrayList4, (Iterable) arrayList5);
        }
        return listPlus == null ? CollectionsKt.emptyList() : listPlus;
    }

    private final List<Part> thoughtParts(Candidate candidate) {
        List<Part> parts = candidate.getContent().getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (((Part) obj).getIsThought()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: compiled from: GenerateContentResponse.kt */
    @Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 12\u00020\u0001:\u000201B=\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000b\u0010\fBI\b\u0010\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u000b\u0010\u0011J\r\u0010\u001a\u001a\u00020\u001bH\u0000¢\u0006\u0002\b\u001cJ\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\nHÆ\u0003J?\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001J\u0014\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%HÖ\u0083\u0004J\n\u0010&\u001a\u00020\u000eHÖ\u0081\u0004J\n\u0010'\u001a\u00020\nHÖ\u0081\u0004J%\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020\u00002\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020.H\u0001¢\u0006\u0002\b/R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u00062"}, d2 = {"Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "Lcom/google/firebase/ai/type/Response;", "candidates", "", "Lcom/google/firebase/ai/type/Candidate$Internal;", "promptFeedback", "Lcom/google/firebase/ai/type/PromptFeedback$Internal;", "usageMetadata", "Lcom/google/firebase/ai/type/UsageMetadata$Internal;", "modelVersion", "", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/type/PromptFeedback$Internal;Lcom/google/firebase/ai/type/UsageMetadata$Internal;Ljava/lang/String;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/google/firebase/ai/type/PromptFeedback$Internal;Lcom/google/firebase/ai/type/UsageMetadata$Internal;Ljava/lang/String;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getCandidates", "()Ljava/util/List;", "getPromptFeedback", "()Lcom/google/firebase/ai/type/PromptFeedback$Internal;", "getUsageMetadata", "()Lcom/google/firebase/ai/type/UsageMetadata$Internal;", "getModelVersion", "()Ljava/lang/String;", "toPublic", "Lcom/google/firebase/ai/type/GenerateContentResponse;", "toPublic$com_google_firebase_ai_logic_firebase_ai", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal implements Response {
        private final List<Candidate.Internal> candidates;
        private final String modelVersion;
        private final PromptFeedback.Internal promptFeedback;
        private final UsageMetadata.Internal usageMetadata;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.GenerateContentResponse$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GenerateContentResponse.Internal._childSerializers$_anonymous_();
            }
        }), null, null, null};

        public Internal() {
            this((List) null, (PromptFeedback.Internal) null, (UsageMetadata.Internal) null, (String) null, 15, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(Candidate$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, List list, PromptFeedback.Internal internal2, UsageMetadata.Internal internal3, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                list = internal.candidates;
            }
            if ((i & 2) != 0) {
                internal2 = internal.promptFeedback;
            }
            if ((i & 4) != 0) {
                internal3 = internal.usageMetadata;
            }
            if ((i & 8) != 0) {
                str = internal.modelVersion;
            }
            return internal.copy(list, internal2, internal3, str);
        }

        public final List<Candidate.Internal> component1() {
            return this.candidates;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final PromptFeedback.Internal getPromptFeedback() {
            return this.promptFeedback;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final UsageMetadata.Internal getUsageMetadata() {
            return this.usageMetadata;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getModelVersion() {
            return this.modelVersion;
        }

        public final Internal copy(List<Candidate.Internal> candidates, PromptFeedback.Internal promptFeedback, UsageMetadata.Internal usageMetadata, String modelVersion) {
            return new Internal(candidates, promptFeedback, usageMetadata, modelVersion);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.candidates, internal.candidates) && Intrinsics.areEqual(this.promptFeedback, internal.promptFeedback) && Intrinsics.areEqual(this.usageMetadata, internal.usageMetadata) && Intrinsics.areEqual(this.modelVersion, internal.modelVersion);
        }

        public int hashCode() {
            List<Candidate.Internal> list = this.candidates;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            PromptFeedback.Internal internal = this.promptFeedback;
            int iHashCode2 = (iHashCode + (internal == null ? 0 : internal.hashCode())) * 31;
            UsageMetadata.Internal internal2 = this.usageMetadata;
            int iHashCode3 = (iHashCode2 + (internal2 == null ? 0 : internal2.hashCode())) * 31;
            String str = this.modelVersion;
            return iHashCode3 + (str != null ? str.hashCode() : 0);
        }

        public String toString() {
            return "Internal(candidates=" + this.candidates + ", promptFeedback=" + this.promptFeedback + ", usageMetadata=" + this.usageMetadata + ", modelVersion=" + this.modelVersion + ')';
        }

        /* JADX INFO: compiled from: GenerateContentResponse.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/GenerateContentResponse$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/GenerateContentResponse$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return GenerateContentResponse$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, List list, PromptFeedback.Internal internal, UsageMetadata.Internal internal2, String str, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.candidates = null;
            } else {
                this.candidates = list;
            }
            if ((i & 2) == 0) {
                this.promptFeedback = null;
            } else {
                this.promptFeedback = internal;
            }
            if ((i & 4) == 0) {
                this.usageMetadata = null;
            } else {
                this.usageMetadata = internal2;
            }
            if ((i & 8) == 0) {
                this.modelVersion = null;
            } else {
                this.modelVersion = str;
            }
        }

        public Internal(List<Candidate.Internal> list, PromptFeedback.Internal internal, UsageMetadata.Internal internal2, String str) {
            this.candidates = list;
            this.promptFeedback = internal;
            this.usageMetadata = internal2;
            this.modelVersion = str;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.candidates != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.candidates);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.promptFeedback != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, PromptFeedback$Internal$$serializer.INSTANCE, self.promptFeedback);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.usageMetadata != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, UsageMetadata$Internal$$serializer.INSTANCE, self.usageMetadata);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 3) && self.modelVersion == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 3, StringSerializer.INSTANCE, self.modelVersion);
        }

        public /* synthetic */ Internal(List list, PromptFeedback.Internal internal, UsageMetadata.Internal internal2, String str, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : internal, (i & 4) != 0 ? null : internal2, (i & 8) != 0 ? null : str);
        }

        public final List<Candidate.Internal> getCandidates() {
            return this.candidates;
        }

        public final PromptFeedback.Internal getPromptFeedback() {
            return this.promptFeedback;
        }

        public final UsageMetadata.Internal getUsageMetadata() {
            return this.usageMetadata;
        }

        public final String getModelVersion() {
            return this.modelVersion;
        }

        public final GenerateContentResponse toPublic$com_google_firebase_ai_logic_firebase_ai() {
            ArrayList arrayListEmptyList;
            List<Candidate.Internal> list = this.candidates;
            if (list != null) {
                List<Candidate.Internal> list2 = list;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
                Iterator<T> it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(((Candidate.Internal) it.next()).toPublic$com_google_firebase_ai_logic_firebase_ai());
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            List list3 = arrayListEmptyList;
            InferenceSource inferenceSource = InferenceSource.IN_CLOUD;
            PromptFeedback.Internal internal = this.promptFeedback;
            PromptFeedback public$com_google_firebase_ai_logic_firebase_ai = internal != null ? internal.toPublic$com_google_firebase_ai_logic_firebase_ai() : null;
            UsageMetadata.Internal internal2 = this.usageMetadata;
            return new GenerateContentResponse(list3, inferenceSource, public$com_google_firebase_ai_logic_firebase_ai, internal2 != null ? internal2.toPublic$com_google_firebase_ai_logic_firebase_ai() : null, this.modelVersion);
        }
    }

    private final List<Part> nonThoughtParts(Candidate candidate) {
        List<Part> parts = candidate.getContent().getParts();
        ArrayList arrayList = new ArrayList();
        for (Object obj : parts) {
            if (!((Part) obj).getIsThought()) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }
}
