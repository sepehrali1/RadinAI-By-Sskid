package com.google.firebase.ai.type;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.PluginExceptionsKt;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.internal.StringSerializer;

/* JADX INFO: compiled from: Candidate.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u00002\u00020\u0001:\u0001\u0015BK\b\u0000\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000f¨\u0006\u0016"}, d2 = {"Lcom/google/firebase/ai/type/GroundingMetadata;", "", "webSearchQueries", "", "", "searchEntryPoint", "Lcom/google/firebase/ai/type/SearchEntryPoint;", "retrievalQueries", "groundingChunks", "Lcom/google/firebase/ai/type/GroundingChunk;", "groundingSupports", "Lcom/google/firebase/ai/type/GroundingSupport;", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/type/SearchEntryPoint;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getWebSearchQueries", "()Ljava/util/List;", "getSearchEntryPoint", "()Lcom/google/firebase/ai/type/SearchEntryPoint;", "getRetrievalQueries", "getGroundingChunks", "getGroundingSupports", "Internal", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GroundingMetadata {
    private final List<GroundingChunk> groundingChunks;
    private final List<GroundingSupport> groundingSupports;
    private final List<String> retrievalQueries;
    private final SearchEntryPoint searchEntryPoint;
    private final List<String> webSearchQueries;

    public GroundingMetadata(List<String> webSearchQueries, SearchEntryPoint searchEntryPoint, List<String> retrievalQueries, List<GroundingChunk> groundingChunks, List<GroundingSupport> groundingSupports) {
        Intrinsics.checkNotNullParameter(webSearchQueries, "webSearchQueries");
        Intrinsics.checkNotNullParameter(retrievalQueries, "retrievalQueries");
        Intrinsics.checkNotNullParameter(groundingChunks, "groundingChunks");
        Intrinsics.checkNotNullParameter(groundingSupports, "groundingSupports");
        this.webSearchQueries = webSearchQueries;
        this.searchEntryPoint = searchEntryPoint;
        this.retrievalQueries = retrievalQueries;
        this.groundingChunks = groundingChunks;
        this.groundingSupports = groundingSupports;
    }

    public final List<String> getWebSearchQueries() {
        return this.webSearchQueries;
    }

    public final SearchEntryPoint getSearchEntryPoint() {
        return this.searchEntryPoint;
    }

    public final List<String> getRetrievalQueries() {
        return this.retrievalQueries;
    }

    public final List<GroundingChunk> getGroundingChunks() {
        return this.groundingChunks;
    }

    /* JADX INFO: compiled from: Candidate.kt */
    @Metadata(d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 32\u00020\u0001:\u000223BQ\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBe\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\f\u0010\u0012J\u0015\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eJ\u0011\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0011\u0010!\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\"\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0003J]\u0010$\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00032\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003HÆ\u0001J\u0014\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010(\u001a\u00020\u000fHÖ\u0081\u0004J\n\u0010)\u001a\u00020\u0004HÖ\u0081\u0004J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014R\u0019\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0014¨\u00064"}, d2 = {"Lcom/google/firebase/ai/type/GroundingMetadata$Internal;", "", "webSearchQueries", "", "", "searchEntryPoint", "Lcom/google/firebase/ai/type/SearchEntryPoint$Internal;", "retrievalQueries", "groundingChunks", "Lcom/google/firebase/ai/type/GroundingChunk$Internal;", "groundingSupports", "Lcom/google/firebase/ai/type/GroundingSupport$Internal;", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/type/SearchEntryPoint$Internal;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/google/firebase/ai/type/SearchEntryPoint$Internal;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getWebSearchQueries", "()Ljava/util/List;", "getSearchEntryPoint", "()Lcom/google/firebase/ai/type/SearchEntryPoint$Internal;", "getRetrievalQueries", "getGroundingChunks", "getGroundingSupports", "toPublic", "Lcom/google/firebase/ai/type/GroundingMetadata;", "content", "Lcom/google/firebase/ai/type/Content;", "toPublic$com_google_firebase_ai_logic_firebase_ai", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final List<GroundingChunk.Internal> groundingChunks;
        private final List<GroundingSupport.Internal> groundingSupports;
        private final List<String> retrievalQueries;
        private final SearchEntryPoint.Internal searchEntryPoint;
        private final List<String> webSearchQueries;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.GroundingMetadata$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GroundingMetadata.Internal._childSerializers$_anonymous_();
            }
        }), null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.GroundingMetadata$Internal$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GroundingMetadata.Internal._childSerializers$_anonymous_$0();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.GroundingMetadata$Internal$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GroundingMetadata.Internal._childSerializers$_anonymous_$1();
            }
        }), LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.GroundingMetadata$Internal$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return GroundingMetadata.Internal._childSerializers$_anonymous_$2();
            }
        })};

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$0() {
            return new ArrayListSerializer(StringSerializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$1() {
            return new ArrayListSerializer(GroundingChunk$Internal$$serializer.INSTANCE);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_$2() {
            return new ArrayListSerializer(GroundingSupport$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, List list, SearchEntryPoint.Internal internal2, List list2, List list3, List list4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = internal.webSearchQueries;
            }
            if ((i & 2) != 0) {
                internal2 = internal.searchEntryPoint;
            }
            if ((i & 4) != 0) {
                list2 = internal.retrievalQueries;
            }
            if ((i & 8) != 0) {
                list3 = internal.groundingChunks;
            }
            if ((i & 16) != 0) {
                list4 = internal.groundingSupports;
            }
            List list5 = list4;
            List list6 = list2;
            return internal.copy(list, internal2, list6, list3, list5);
        }

        public final List<String> component1() {
            return this.webSearchQueries;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final SearchEntryPoint.Internal getSearchEntryPoint() {
            return this.searchEntryPoint;
        }

        public final List<String> component3() {
            return this.retrievalQueries;
        }

        public final List<GroundingChunk.Internal> component4() {
            return this.groundingChunks;
        }

        public final List<GroundingSupport.Internal> component5() {
            return this.groundingSupports;
        }

        public final Internal copy(List<String> webSearchQueries, SearchEntryPoint.Internal searchEntryPoint, List<String> retrievalQueries, List<GroundingChunk.Internal> groundingChunks, List<GroundingSupport.Internal> groundingSupports) {
            return new Internal(webSearchQueries, searchEntryPoint, retrievalQueries, groundingChunks, groundingSupports);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.webSearchQueries, internal.webSearchQueries) && Intrinsics.areEqual(this.searchEntryPoint, internal.searchEntryPoint) && Intrinsics.areEqual(this.retrievalQueries, internal.retrievalQueries) && Intrinsics.areEqual(this.groundingChunks, internal.groundingChunks) && Intrinsics.areEqual(this.groundingSupports, internal.groundingSupports);
        }

        public int hashCode() {
            List<String> list = this.webSearchQueries;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            SearchEntryPoint.Internal internal = this.searchEntryPoint;
            int iHashCode2 = (iHashCode + (internal == null ? 0 : internal.hashCode())) * 31;
            List<String> list2 = this.retrievalQueries;
            int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
            List<GroundingChunk.Internal> list3 = this.groundingChunks;
            int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
            List<GroundingSupport.Internal> list4 = this.groundingSupports;
            return iHashCode4 + (list4 != null ? list4.hashCode() : 0);
        }

        public String toString() {
            return "Internal(webSearchQueries=" + this.webSearchQueries + ", searchEntryPoint=" + this.searchEntryPoint + ", retrievalQueries=" + this.retrievalQueries + ", groundingChunks=" + this.groundingChunks + ", groundingSupports=" + this.groundingSupports + ')';
        }

        /* JADX INFO: compiled from: Candidate.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/GroundingMetadata$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/GroundingMetadata$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return GroundingMetadata$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, List list, SearchEntryPoint.Internal internal, List list2, List list3, List list4, SerializationConstructorMarker serializationConstructorMarker) {
            if (31 != (i & 31)) {
                PluginExceptionsKt.throwMissingFieldException(i, 31, GroundingMetadata$Internal$$serializer.INSTANCE.getDescriptor());
            }
            this.webSearchQueries = list;
            this.searchEntryPoint = internal;
            this.retrievalQueries = list2;
            this.groundingChunks = list3;
            this.groundingSupports = list4;
        }

        public Internal(List<String> list, SearchEntryPoint.Internal internal, List<String> list2, List<GroundingChunk.Internal> list3, List<GroundingSupport.Internal> list4) {
            this.webSearchQueries = list;
            this.searchEntryPoint = internal;
            this.retrievalQueries = list2;
            this.groundingChunks = list3;
            this.groundingSupports = list4;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.webSearchQueries);
            output.encodeNullableSerializableElement(serialDesc, 1, SearchEntryPoint$Internal$$serializer.INSTANCE, self.searchEntryPoint);
            output.encodeNullableSerializableElement(serialDesc, 2, lazyArr[2].getValue(), self.retrievalQueries);
            output.encodeNullableSerializableElement(serialDesc, 3, lazyArr[3].getValue(), self.groundingChunks);
            output.encodeNullableSerializableElement(serialDesc, 4, lazyArr[4].getValue(), self.groundingSupports);
        }

        public final List<String> getWebSearchQueries() {
            return this.webSearchQueries;
        }

        public final SearchEntryPoint.Internal getSearchEntryPoint() {
            return this.searchEntryPoint;
        }

        public final List<String> getRetrievalQueries() {
            return this.retrievalQueries;
        }

        public final List<GroundingChunk.Internal> getGroundingChunks() {
            return this.groundingChunks;
        }

        public final List<GroundingSupport.Internal> getGroundingSupports() {
            return this.groundingSupports;
        }

        public final GroundingMetadata toPublic$com_google_firebase_ai_logic_firebase_ai(Content content) {
            ArrayList arrayListEmptyList;
            Intrinsics.checkNotNullParameter(content, "content");
            List<String> listEmptyList = this.webSearchQueries;
            if (listEmptyList == null) {
                listEmptyList = CollectionsKt.emptyList();
            }
            List<String> list = listEmptyList;
            SearchEntryPoint.Internal internal = this.searchEntryPoint;
            ArrayList arrayListEmptyList2 = null;
            SearchEntryPoint public$com_google_firebase_ai_logic_firebase_ai = internal != null ? internal.toPublic$com_google_firebase_ai_logic_firebase_ai() : null;
            List<String> listEmptyList2 = this.retrievalQueries;
            if (listEmptyList2 == null) {
                listEmptyList2 = CollectionsKt.emptyList();
            }
            List<String> list2 = listEmptyList2;
            List<GroundingChunk.Internal> list3 = this.groundingChunks;
            if (list3 != null) {
                List<GroundingChunk.Internal> list4 = list3;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
                Iterator<T> it = list4.iterator();
                while (it.hasNext()) {
                    arrayList.add(((GroundingChunk.Internal) it.next()).toPublic$com_google_firebase_ai_logic_firebase_ai());
                }
                arrayListEmptyList = arrayList;
            } else {
                arrayListEmptyList = null;
            }
            if (arrayListEmptyList == null) {
                arrayListEmptyList = CollectionsKt.emptyList();
            }
            List<GroundingSupport.Internal> list5 = this.groundingSupports;
            if (list5 != null) {
                List<GroundingSupport.Internal> list6 = list5;
                ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list6, 10));
                Iterator<T> it2 = list6.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((GroundingSupport.Internal) it2.next()).toPublic$com_google_firebase_ai_logic_firebase_ai(content));
                }
                arrayListEmptyList2 = arrayList2;
            }
            if (arrayListEmptyList2 == null) {
                arrayListEmptyList2 = CollectionsKt.emptyList();
            }
            return new GroundingMetadata(list, public$com_google_firebase_ai_logic_firebase_ai, list2, arrayListEmptyList, CollectionsKt.filterNotNull(arrayListEmptyList2));
        }
    }

    public final List<GroundingSupport> getGroundingSupports() {
        return this.groundingSupports;
    }
}
