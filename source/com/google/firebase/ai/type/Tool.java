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
import kotlin.collections.MapsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.KSerializer;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.descriptors.SerialDescriptor;
import kotlinx.serialization.encoding.CompositeEncoder;
import kotlinx.serialization.internal.ArrayListSerializer;
import kotlinx.serialization.internal.SerializationConstructorMarker;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.JsonObjectSerializer;

/* JADX INFO: compiled from: Tool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000  2\u00020\u0001:\u0002\u001f BY\b\u0000\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0016\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u001c\u001a\u00020\u001dH\u0000¢\u0006\u0002\b\u001eR\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R$\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0016\u0010\t\u001a\u0004\u0018\u00010\nX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0016\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\r\u001a\u0004\u0018\u00010\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b¨\u0006!"}, d2 = {"Lcom/google/firebase/ai/type/Tool;", "", "functionDeclarations", "", "Lcom/google/firebase/ai/type/FunctionDeclaration;", "autoFunctionDeclarations", "Lcom/google/firebase/ai/type/AutoFunctionDeclaration;", "googleSearch", "Lcom/google/firebase/ai/type/GoogleSearch;", "codeExecution", "Lkotlinx/serialization/json/JsonObject;", "urlContext", "Lcom/google/firebase/ai/type/UrlContext;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/google/firebase/ai/type/GoogleSearch;Lkotlinx/serialization/json/JsonObject;Lcom/google/firebase/ai/type/UrlContext;Lcom/google/firebase/ai/type/GoogleMaps;)V", "getFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/List;", "getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai", "getGoogleSearch$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/GoogleSearch;", "getCodeExecution$com_google_firebase_ai_logic_firebase_ai", "()Lkotlinx/serialization/json/JsonObject;", "getUrlContext$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/UrlContext;", "getGoogleMaps$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/GoogleMaps;", "toInternal", "Lcom/google/firebase/ai/type/Tool$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Tool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private static final Lazy<Tool> codeExecutionInstance$delegate = LazyKt.lazy(new Function0() { // from class: com.google.firebase.ai.type.Tool$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return Tool.codeExecutionInstance_delegate$lambda$0();
        }
    });
    private final List<AutoFunctionDeclaration<?, ?>> autoFunctionDeclarations;
    private final JsonObject codeExecution;
    private final List<FunctionDeclaration> functionDeclarations;
    private final GoogleMaps googleMaps;
    private final GoogleSearch googleSearch;
    private final UrlContext urlContext;

    @JvmStatic
    public static final Tool codeExecution() {
        return INSTANCE.codeExecution();
    }

    @JvmStatic
    public static final Tool functionDeclarations(List<FunctionDeclaration> list) {
        return INSTANCE.functionDeclarations(list);
    }

    @JvmStatic
    public static final Tool functionDeclarations(List<FunctionDeclaration> list, List<? extends AutoFunctionDeclaration<?, ?>> list2) {
        return INSTANCE.functionDeclarations(list, list2);
    }

    @JvmStatic
    public static final Tool googleMaps() {
        return INSTANCE.googleMaps();
    }

    @JvmStatic
    public static final Tool googleMaps(GoogleMaps googleMaps) {
        return INSTANCE.googleMaps(googleMaps);
    }

    @JvmStatic
    public static final Tool googleSearch() {
        return INSTANCE.googleSearch();
    }

    @JvmStatic
    public static final Tool googleSearch(GoogleSearch googleSearch) {
        return INSTANCE.googleSearch(googleSearch);
    }

    @JvmStatic
    public static final Tool urlContext() {
        return INSTANCE.urlContext();
    }

    @JvmStatic
    public static final Tool urlContext(UrlContext urlContext) {
        return INSTANCE.urlContext(urlContext);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public Tool(List<FunctionDeclaration> list, List<? extends AutoFunctionDeclaration<?, ?>> list2, GoogleSearch googleSearch, JsonObject jsonObject, UrlContext urlContext, GoogleMaps googleMaps) {
        this.functionDeclarations = list;
        this.autoFunctionDeclarations = list2;
        this.googleSearch = googleSearch;
        this.codeExecution = jsonObject;
        this.urlContext = urlContext;
        this.googleMaps = googleMaps;
    }

    public final List<FunctionDeclaration> getFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai() {
        return this.functionDeclarations;
    }

    public final List<AutoFunctionDeclaration<?, ?>> getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai() {
        return this.autoFunctionDeclarations;
    }

    /* JADX INFO: renamed from: getGoogleSearch$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final GoogleSearch getGoogleSearch() {
        return this.googleSearch;
    }

    /* JADX INFO: renamed from: getCodeExecution$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final JsonObject getCodeExecution() {
        return this.codeExecution;
    }

    /* JADX INFO: renamed from: getUrlContext$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final UrlContext getUrlContext() {
        return this.urlContext;
    }

    /* JADX INFO: renamed from: getGoogleMaps$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final GoogleMaps getGoogleMaps() {
        return this.googleMaps;
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<FunctionDeclaration> list = this.functionDeclarations;
        if (list != null) {
            List<FunctionDeclaration> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((FunctionDeclaration) it.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            listCreateListBuilder.addAll(arrayList);
        }
        List<AutoFunctionDeclaration<?, ?>> list3 = this.autoFunctionDeclarations;
        if (list3 != null) {
            List<AutoFunctionDeclaration<?, ?>> list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((AutoFunctionDeclaration) it2.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            listCreateListBuilder.addAll(arrayList2);
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        GoogleSearch googleSearch = this.googleSearch;
        GoogleSearch.Internal internal$com_google_firebase_ai_logic_firebase_ai = googleSearch != null ? googleSearch.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
        JsonObject jsonObject = this.codeExecution;
        UrlContext urlContext = this.urlContext;
        UrlContext.Internal internal$com_google_firebase_ai_logic_firebase_ai2 = urlContext != null ? urlContext.toInternal$com_google_firebase_ai_logic_firebase_ai() : null;
        GoogleMaps googleMaps = this.googleMaps;
        return new Internal(listBuild, internal$com_google_firebase_ai_logic_firebase_ai, jsonObject, internal$com_google_firebase_ai_logic_firebase_ai2, googleMaps != null ? googleMaps.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }

    /* JADX INFO: compiled from: Tool.kt */
    @Metadata(d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 32\u00020\u0001:\u000223BI\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\r\u0010\u000eBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\r\u0010\u0013J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\bHÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\nHÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\fHÆ\u0003JK\u0010#\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fHÆ\u0001J\u0014\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010'\u001a\u00020\u0010HÖ\u0081\u0004J\n\u0010(\u001a\u00020)HÖ\u0081\u0004J%\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020\u00002\u0006\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u000200H\u0001¢\u0006\u0002\b1R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d¨\u00064"}, d2 = {"Lcom/google/firebase/ai/type/Tool$Internal;", "", "functionDeclarations", "", "Lcom/google/firebase/ai/type/FunctionDeclaration$Internal;", "googleSearch", "Lcom/google/firebase/ai/type/GoogleSearch$Internal;", "codeExecution", "Lkotlinx/serialization/json/JsonObject;", "urlContext", "Lcom/google/firebase/ai/type/UrlContext$Internal;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps$Internal;", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/type/GoogleSearch$Internal;Lkotlinx/serialization/json/JsonObject;Lcom/google/firebase/ai/type/UrlContext$Internal;Lcom/google/firebase/ai/type/GoogleMaps$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/google/firebase/ai/type/GoogleSearch$Internal;Lkotlinx/serialization/json/JsonObject;Lcom/google/firebase/ai/type/UrlContext$Internal;Lcom/google/firebase/ai/type/GoogleMaps$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getFunctionDeclarations", "()Ljava/util/List;", "getGoogleSearch", "()Lcom/google/firebase/ai/type/GoogleSearch$Internal;", "getCodeExecution", "()Lkotlinx/serialization/json/JsonObject;", "getUrlContext", "()Lcom/google/firebase/ai/type/UrlContext$Internal;", "getGoogleMaps", "()Lcom/google/firebase/ai/type/GoogleMaps$Internal;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final JsonObject codeExecution;
        private final List<FunctionDeclaration.Internal> functionDeclarations;
        private final GoogleMaps.Internal googleMaps;
        private final GoogleSearch.Internal googleSearch;
        private final UrlContext.Internal urlContext;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.Tool$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Tool.Internal._childSerializers$_anonymous_();
            }
        }), null, null, null, null};

        public Internal() {
            this((List) null, (GoogleSearch.Internal) null, (JsonObject) null, (UrlContext.Internal) null, (GoogleMaps.Internal) null, 31, (DefaultConstructorMarker) null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(FunctionDeclaration$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, List list, GoogleSearch.Internal internal2, JsonObject jsonObject, UrlContext.Internal internal3, GoogleMaps.Internal internal4, int i, Object obj) {
            if ((i & 1) != 0) {
                list = internal.functionDeclarations;
            }
            if ((i & 2) != 0) {
                internal2 = internal.googleSearch;
            }
            if ((i & 4) != 0) {
                jsonObject = internal.codeExecution;
            }
            if ((i & 8) != 0) {
                internal3 = internal.urlContext;
            }
            if ((i & 16) != 0) {
                internal4 = internal.googleMaps;
            }
            GoogleMaps.Internal internal5 = internal4;
            JsonObject jsonObject2 = jsonObject;
            return internal.copy(list, internal2, jsonObject2, internal3, internal5);
        }

        public final List<FunctionDeclaration.Internal> component1() {
            return this.functionDeclarations;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GoogleSearch.Internal getGoogleSearch() {
            return this.googleSearch;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final JsonObject getCodeExecution() {
            return this.codeExecution;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final UrlContext.Internal getUrlContext() {
            return this.urlContext;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final GoogleMaps.Internal getGoogleMaps() {
            return this.googleMaps;
        }

        public final Internal copy(List<FunctionDeclaration.Internal> functionDeclarations, GoogleSearch.Internal googleSearch, JsonObject codeExecution, UrlContext.Internal urlContext, GoogleMaps.Internal googleMaps) {
            return new Internal(functionDeclarations, googleSearch, codeExecution, urlContext, googleMaps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.functionDeclarations, internal.functionDeclarations) && Intrinsics.areEqual(this.googleSearch, internal.googleSearch) && Intrinsics.areEqual(this.codeExecution, internal.codeExecution) && Intrinsics.areEqual(this.urlContext, internal.urlContext) && Intrinsics.areEqual(this.googleMaps, internal.googleMaps);
        }

        public int hashCode() {
            List<FunctionDeclaration.Internal> list = this.functionDeclarations;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            GoogleSearch.Internal internal = this.googleSearch;
            int iHashCode2 = (iHashCode + (internal == null ? 0 : internal.hashCode())) * 31;
            JsonObject jsonObject = this.codeExecution;
            int iHashCode3 = (iHashCode2 + (jsonObject == null ? 0 : jsonObject.hashCode())) * 31;
            UrlContext.Internal internal2 = this.urlContext;
            int iHashCode4 = (iHashCode3 + (internal2 == null ? 0 : internal2.hashCode())) * 31;
            GoogleMaps.Internal internal3 = this.googleMaps;
            return iHashCode4 + (internal3 != null ? internal3.hashCode() : 0);
        }

        public String toString() {
            return "Internal(functionDeclarations=" + this.functionDeclarations + ", googleSearch=" + this.googleSearch + ", codeExecution=" + this.codeExecution + ", urlContext=" + this.urlContext + ", googleMaps=" + this.googleMaps + ')';
        }

        /* JADX INFO: compiled from: Tool.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/Tool$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/Tool$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return Tool$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, List list, GoogleSearch.Internal internal, JsonObject jsonObject, UrlContext.Internal internal2, GoogleMaps.Internal internal3, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.functionDeclarations = null;
            } else {
                this.functionDeclarations = list;
            }
            if ((i & 2) == 0) {
                this.googleSearch = null;
            } else {
                this.googleSearch = internal;
            }
            if ((i & 4) == 0) {
                this.codeExecution = null;
            } else {
                this.codeExecution = jsonObject;
            }
            if ((i & 8) == 0) {
                this.urlContext = null;
            } else {
                this.urlContext = internal2;
            }
            if ((i & 16) == 0) {
                this.googleMaps = null;
            } else {
                this.googleMaps = internal3;
            }
        }

        public Internal(List<FunctionDeclaration.Internal> list, GoogleSearch.Internal internal, JsonObject jsonObject, UrlContext.Internal internal2, GoogleMaps.Internal internal3) {
            this.functionDeclarations = list;
            this.googleSearch = internal;
            this.codeExecution = jsonObject;
            this.urlContext = internal2;
            this.googleMaps = internal3;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.functionDeclarations != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.functionDeclarations);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 1) || self.googleSearch != null) {
                output.encodeNullableSerializableElement(serialDesc, 1, GoogleSearch$Internal$$serializer.INSTANCE, self.googleSearch);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 2) || self.codeExecution != null) {
                output.encodeNullableSerializableElement(serialDesc, 2, JsonObjectSerializer.INSTANCE, self.codeExecution);
            }
            if (output.shouldEncodeElementDefault(serialDesc, 3) || self.urlContext != null) {
                output.encodeNullableSerializableElement(serialDesc, 3, UrlContext$Internal$$serializer.INSTANCE, self.urlContext);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 4) && self.googleMaps == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 4, GoogleMaps$Internal$$serializer.INSTANCE, self.googleMaps);
        }

        public /* synthetic */ Internal(List list, GoogleSearch.Internal internal, JsonObject jsonObject, UrlContext.Internal internal2, GoogleMaps.Internal internal3, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : internal, (i & 4) != 0 ? null : jsonObject, (i & 8) != 0 ? null : internal2, (i & 16) != 0 ? null : internal3);
        }

        public final List<FunctionDeclaration.Internal> getFunctionDeclarations() {
            return this.functionDeclarations;
        }

        public final GoogleSearch.Internal getGoogleSearch() {
            return this.googleSearch;
        }

        public final JsonObject getCodeExecution() {
            return this.codeExecution;
        }

        public final UrlContext.Internal getUrlContext() {
            return this.urlContext;
        }

        public final GoogleMaps.Internal getGoogleMaps() {
            return this.googleMaps;
        }
    }

    /* JADX INFO: compiled from: Tool.kt */
    @Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u000b\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u0007J2\u0010\u000b\u001a\u00020\u00052\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f2\u0016\u0010\u000e\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u000f\u0018\u00010\fH\u0007J\b\u0010\u0010\u001a\u00020\u0005H\u0007J\u0012\u0010\u0011\u001a\u00020\u00052\b\b\u0002\u0010\u0011\u001a\u00020\u0012H\u0007J\u0012\u0010\u0013\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0014H\u0007J\u0012\u0010\u0015\u001a\u00020\u00052\b\b\u0002\u0010\u0015\u001a\u00020\u0016H\u0007R!\u0010\u0004\u001a\u00020\u00058@X\u0080\u0084\u0002¢\u0006\u0012\n\u0004\b\t\u0010\n\u0012\u0004\b\u0006\u0010\u0003\u001a\u0004\b\u0007\u0010\b¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/ai/type/Tool$Companion;", "", "<init>", "()V", "codeExecutionInstance", "Lcom/google/firebase/ai/type/Tool;", "getCodeExecutionInstance$com_google_firebase_ai_logic_firebase_ai$annotations", "getCodeExecutionInstance$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/Tool;", "codeExecutionInstance$delegate", "Lkotlin/Lazy;", "functionDeclarations", "", "Lcom/google/firebase/ai/type/FunctionDeclaration;", "autoFunctionDeclarations", "Lcom/google/firebase/ai/type/AutoFunctionDeclaration;", "codeExecution", "urlContext", "Lcom/google/firebase/ai/type/UrlContext;", "googleSearch", "Lcom/google/firebase/ai/type/GoogleSearch;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public static /* synthetic */ void getCodeExecutionInstance$com_google_firebase_ai_logic_firebase_ai$annotations() {
        }

        @JvmStatic
        public final Tool googleMaps() {
            return googleMaps$default(this, null, 1, null);
        }

        @JvmStatic
        public final Tool googleSearch() {
            return googleSearch$default(this, null, 1, null);
        }

        @JvmStatic
        public final Tool urlContext() {
            return urlContext$default(this, null, 1, null);
        }

        private Companion() {
        }

        public final Tool getCodeExecutionInstance$com_google_firebase_ai_logic_firebase_ai() {
            return (Tool) Tool.codeExecutionInstance$delegate.getValue();
        }

        @JvmStatic
        public final Tool functionDeclarations(List<FunctionDeclaration> functionDeclarations) {
            Intrinsics.checkNotNullParameter(functionDeclarations, "functionDeclarations");
            return new Tool(functionDeclarations, null, null, null, null, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Tool functionDeclarations$default(Companion companion, List list, List list2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = null;
            }
            return companion.functionDeclarations(list, list2);
        }

        @JvmStatic
        public final Tool functionDeclarations(List<FunctionDeclaration> functionDeclarations, List<? extends AutoFunctionDeclaration<?, ?>> autoFunctionDeclarations) {
            return new Tool(functionDeclarations, autoFunctionDeclarations, null, null, null, null);
        }

        @JvmStatic
        public final Tool codeExecution() {
            return getCodeExecutionInstance$com_google_firebase_ai_logic_firebase_ai();
        }

        public static /* synthetic */ Tool urlContext$default(Companion companion, UrlContext urlContext, int i, Object obj) {
            if ((i & 1) != 0) {
                urlContext = new UrlContext();
            }
            return companion.urlContext(urlContext);
        }

        @JvmStatic
        public final Tool urlContext(UrlContext urlContext) {
            Intrinsics.checkNotNullParameter(urlContext, "urlContext");
            return new Tool(null, null, null, null, urlContext, null);
        }

        public static /* synthetic */ Tool googleSearch$default(Companion companion, GoogleSearch googleSearch, int i, Object obj) {
            if ((i & 1) != 0) {
                googleSearch = new GoogleSearch();
            }
            return companion.googleSearch(googleSearch);
        }

        @JvmStatic
        public final Tool googleSearch(GoogleSearch googleSearch) {
            Intrinsics.checkNotNullParameter(googleSearch, "googleSearch");
            return new Tool(null, null, googleSearch, null, null, null);
        }

        public static /* synthetic */ Tool googleMaps$default(Companion companion, GoogleMaps googleMaps, int i, Object obj) {
            if ((i & 1) != 0) {
                googleMaps = new GoogleMaps();
            }
            return companion.googleMaps(googleMaps);
        }

        @JvmStatic
        public final Tool googleMaps(GoogleMaps googleMaps) {
            Intrinsics.checkNotNullParameter(googleMaps, "googleMaps");
            return new Tool(null, null, null, null, null, googleMaps);
        }
    }

    static final Tool codeExecutionInstance_delegate$lambda$0() {
        return new Tool(null, null, null, new JsonObject(MapsKt.emptyMap()), null, null);
    }
}
