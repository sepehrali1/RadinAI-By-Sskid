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
import kotlinx.serialization.internal.SerializationConstructorMarker;

/* JADX INFO: compiled from: TemplateTool.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B=\b\u0000\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u0018\b\u0002\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\t\u0010\nJ\r\u0010\u0010\u001a\u00020\u0011H\u0000¢\u0006\u0002\b\u0012R\u001c\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR$\u0010\u0005\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\u0006\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0015"}, d2 = {"Lcom/google/firebase/ai/type/TemplateTool;", "", "functionDeclarations", "", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration;", "autoFunctionDeclarations", "Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps;", "<init>", "(Ljava/util/List;Ljava/util/List;Lcom/google/firebase/ai/type/GoogleMaps;)V", "getFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai", "()Ljava/util/List;", "getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai", "getGoogleMaps$com_google_firebase_ai_logic_firebase_ai", "()Lcom/google/firebase/ai/type/GoogleMaps;", "toInternal", "Lcom/google/firebase/ai/type/TemplateTool$Internal;", "toInternal$com_google_firebase_ai_logic_firebase_ai", "Internal", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TemplateTool {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final List<TemplateAutoFunctionDeclaration<?, ?>> autoFunctionDeclarations;
    private final List<TemplateFunctionDeclaration> functionDeclarations;
    private final GoogleMaps googleMaps;

    @JvmStatic
    public static final TemplateTool functionDeclarations(List<? extends TemplateFunctionDeclaration> list, List<? extends TemplateAutoFunctionDeclaration<?, ?>> list2) {
        return INSTANCE.functionDeclarations(list, list2);
    }

    @JvmStatic
    public static final TemplateTool googleMaps() {
        return INSTANCE.googleMaps();
    }

    @JvmStatic
    public static final TemplateTool googleMaps(GoogleMaps googleMaps) {
        return INSTANCE.googleMaps(googleMaps);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TemplateTool(List<? extends TemplateFunctionDeclaration> list, List<? extends TemplateAutoFunctionDeclaration<?, ?>> list2, GoogleMaps googleMaps) {
        this.functionDeclarations = list;
        this.autoFunctionDeclarations = list2;
        this.googleMaps = googleMaps;
    }

    public /* synthetic */ TemplateTool(List list, List list2, GoogleMaps googleMaps, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i & 2) != 0 ? null : list2, googleMaps);
    }

    public final List<TemplateFunctionDeclaration> getFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai() {
        return this.functionDeclarations;
    }

    public final List<TemplateAutoFunctionDeclaration<?, ?>> getAutoFunctionDeclarations$com_google_firebase_ai_logic_firebase_ai() {
        return this.autoFunctionDeclarations;
    }

    /* JADX INFO: renamed from: getGoogleMaps$com_google_firebase_ai_logic_firebase_ai, reason: from getter */
    public final GoogleMaps getGoogleMaps() {
        return this.googleMaps;
    }

    public final Internal toInternal$com_google_firebase_ai_logic_firebase_ai() {
        List listCreateListBuilder = CollectionsKt.createListBuilder();
        List<TemplateFunctionDeclaration> list = this.functionDeclarations;
        if (list != null) {
            List<TemplateFunctionDeclaration> list2 = list;
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list2, 10));
            Iterator<T> it = list2.iterator();
            while (it.hasNext()) {
                arrayList.add(((TemplateFunctionDeclaration) it.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            listCreateListBuilder.addAll(arrayList);
        }
        List<TemplateAutoFunctionDeclaration<?, ?>> list3 = this.autoFunctionDeclarations;
        if (list3 != null) {
            List<TemplateAutoFunctionDeclaration<?, ?>> list4 = list3;
            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list4, 10));
            Iterator<T> it2 = list4.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((TemplateAutoFunctionDeclaration) it2.next()).toInternal$com_google_firebase_ai_logic_firebase_ai());
            }
            listCreateListBuilder.addAll(arrayList2);
        }
        List listBuild = CollectionsKt.build(listCreateListBuilder);
        GoogleMaps googleMaps = this.googleMaps;
        return new Internal(listBuild, googleMaps != null ? googleMaps.toInternal$com_google_firebase_ai_logic_firebase_ai() : null);
    }

    /* JADX INFO: compiled from: TemplateTool.kt */
    @Metadata(d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0081\b\u0018\u0000 $2\u00020\u0001:\u0002#$B%\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u0007\u0010\rJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0006HÆ\u0003J'\u0010\u0014\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0014\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u0018\u001a\u00020\nHÖ\u0081\u0004J\n\u0010\u0019\u001a\u00020\u001aHÖ\u0081\u0004J%\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0001¢\u0006\u0002\b\"R\u0019\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011¨\u0006%"}, d2 = {"Lcom/google/firebase/ai/type/TemplateTool$Internal;", "", "templateFunctions", "", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration$Internal;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps$Internal;", "<init>", "(Ljava/util/List;Lcom/google/firebase/ai/type/GoogleMaps$Internal;)V", "seen0", "", "serializationConstructorMarker", "Lkotlinx/serialization/internal/SerializationConstructorMarker;", "(ILjava/util/List;Lcom/google/firebase/ai/type/GoogleMaps$Internal;Lkotlinx/serialization/internal/SerializationConstructorMarker;)V", "getTemplateFunctions", "()Ljava/util/List;", "getGoogleMaps", "()Lcom/google/firebase/ai/type/GoogleMaps$Internal;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "write$Self", "", "self", "output", "Lkotlinx/serialization/encoding/CompositeEncoder;", "serialDesc", "Lkotlinx/serialization/descriptors/SerialDescriptor;", "write$Self$com_google_firebase_ai_logic_firebase_ai", "$serializer", "Companion", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    @Serializable
    public static final /* data */ class Internal {
        private final GoogleMaps.Internal googleMaps;
        private final List<TemplateFunctionDeclaration.Internal> templateFunctions;

        /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
        public static final Companion INSTANCE = new Companion(null);
        private static final Lazy<KSerializer<Object>>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.google.firebase.ai.type.TemplateTool$Internal$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TemplateTool.Internal._childSerializers$_anonymous_();
            }
        }), null};

        /* JADX WARN: Multi-variable type inference failed */
        public Internal() {
            this((List) null, (GoogleMaps.Internal) (0 == true ? 1 : 0), 3, (DefaultConstructorMarker) (0 == true ? 1 : 0));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final /* synthetic */ KSerializer _childSerializers$_anonymous_() {
            return new ArrayListSerializer(TemplateFunctionDeclaration$Internal$$serializer.INSTANCE);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Internal copy$default(Internal internal, List list, GoogleMaps.Internal internal2, int i, Object obj) {
            if ((i & 1) != 0) {
                list = internal.templateFunctions;
            }
            if ((i & 2) != 0) {
                internal2 = internal.googleMaps;
            }
            return internal.copy(list, internal2);
        }

        public final List<TemplateFunctionDeclaration.Internal> component1() {
            return this.templateFunctions;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final GoogleMaps.Internal getGoogleMaps() {
            return this.googleMaps;
        }

        public final Internal copy(List<TemplateFunctionDeclaration.Internal> templateFunctions, GoogleMaps.Internal googleMaps) {
            return new Internal(templateFunctions, googleMaps);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Internal)) {
                return false;
            }
            Internal internal = (Internal) other;
            return Intrinsics.areEqual(this.templateFunctions, internal.templateFunctions) && Intrinsics.areEqual(this.googleMaps, internal.googleMaps);
        }

        public int hashCode() {
            List<TemplateFunctionDeclaration.Internal> list = this.templateFunctions;
            int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
            GoogleMaps.Internal internal = this.googleMaps;
            return iHashCode + (internal != null ? internal.hashCode() : 0);
        }

        public String toString() {
            return "Internal(templateFunctions=" + this.templateFunctions + ", googleMaps=" + this.googleMaps + ')';
        }

        /* JADX INFO: compiled from: TemplateTool.kt */
        @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¨\u0006\u0007"}, d2 = {"Lcom/google/firebase/ai/type/TemplateTool$Internal$Companion;", "", "<init>", "()V", "serializer", "Lkotlinx/serialization/KSerializer;", "Lcom/google/firebase/ai/type/TemplateTool$Internal;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }

            public final KSerializer<Internal> serializer() {
                return TemplateTool$Internal$$serializer.INSTANCE;
            }
        }

        public /* synthetic */ Internal(int i, List list, GoogleMaps.Internal internal, SerializationConstructorMarker serializationConstructorMarker) {
            if ((i & 1) == 0) {
                this.templateFunctions = null;
            } else {
                this.templateFunctions = list;
            }
            if ((i & 2) == 0) {
                this.googleMaps = null;
            } else {
                this.googleMaps = internal;
            }
        }

        public Internal(List<TemplateFunctionDeclaration.Internal> list, GoogleMaps.Internal internal) {
            this.templateFunctions = list;
            this.googleMaps = internal;
        }

        @JvmStatic
        public static final /* synthetic */ void write$Self$com_google_firebase_ai_logic_firebase_ai(Internal self, CompositeEncoder output, SerialDescriptor serialDesc) {
            Lazy<KSerializer<Object>>[] lazyArr = $childSerializers;
            if (output.shouldEncodeElementDefault(serialDesc, 0) || self.templateFunctions != null) {
                output.encodeNullableSerializableElement(serialDesc, 0, lazyArr[0].getValue(), self.templateFunctions);
            }
            if (!output.shouldEncodeElementDefault(serialDesc, 1) && self.googleMaps == null) {
                return;
            }
            output.encodeNullableSerializableElement(serialDesc, 1, GoogleMaps$Internal$$serializer.INSTANCE, self.googleMaps);
        }

        public /* synthetic */ Internal(List list, GoogleMaps.Internal internal, int i, DefaultConstructorMarker defaultConstructorMarker) {
            this((i & 1) != 0 ? null : list, (i & 2) != 0 ? null : internal);
        }

        public final List<TemplateFunctionDeclaration.Internal> getTemplateFunctions() {
            return this.templateFunctions;
        }

        public final GoogleMaps.Internal getGoogleMaps() {
            return this.googleMaps;
        }
    }

    /* JADX INFO: compiled from: TemplateTool.kt */
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J0\u0010\u0004\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0018\b\u0002\u0010\b\u001a\u0012\u0012\f\u0012\n\u0012\u0002\b\u0003\u0012\u0002\b\u00030\t\u0018\u00010\u0006H\u0007J\u0012\u0010\n\u001a\u00020\u00052\b\b\u0002\u0010\n\u001a\u00020\u000bH\u0007¨\u0006\f"}, d2 = {"Lcom/google/firebase/ai/type/TemplateTool$Companion;", "", "<init>", "()V", "functionDeclarations", "Lcom/google/firebase/ai/type/TemplateTool;", "", "Lcom/google/firebase/ai/type/TemplateFunctionDeclaration;", "autoFunctionDeclarations", "Lcom/google/firebase/ai/type/TemplateAutoFunctionDeclaration;", "googleMaps", "Lcom/google/firebase/ai/type/GoogleMaps;", "com.google.firebase-ai-logic-firebase-ai"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @JvmStatic
        public final TemplateTool googleMaps() {
            return googleMaps$default(this, null, 1, null);
        }

        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ TemplateTool functionDeclarations$default(Companion companion, List list, List list2, int i, Object obj) {
            if ((i & 2) != 0) {
                list2 = null;
            }
            return companion.functionDeclarations(list, list2);
        }

        @JvmStatic
        public final TemplateTool functionDeclarations(List<? extends TemplateFunctionDeclaration> functionDeclarations, List<? extends TemplateAutoFunctionDeclaration<?, ?>> autoFunctionDeclarations) {
            Intrinsics.checkNotNullParameter(functionDeclarations, "functionDeclarations");
            return new TemplateTool(functionDeclarations, autoFunctionDeclarations, null);
        }

        public static /* synthetic */ TemplateTool googleMaps$default(Companion companion, GoogleMaps googleMaps, int i, Object obj) {
            if ((i & 1) != 0) {
                googleMaps = new GoogleMaps();
            }
            return companion.googleMaps(googleMaps);
        }

        @JvmStatic
        public final TemplateTool googleMaps(GoogleMaps googleMaps) {
            Intrinsics.checkNotNullParameter(googleMaps, "googleMaps");
            return new TemplateTool(null, null, googleMaps);
        }
    }
}
