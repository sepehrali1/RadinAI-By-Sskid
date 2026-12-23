package com.google.firebase.firestore.pipeline;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.v1.Pipeline;
import com.google.firestore.v1.Value;
import java.util.Arrays;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001)B=\b\u0000\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fB;\b\u0010\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\u000eJ\u0015\u0010\u0016\u001a\u00020\u00002\u0006\u0010\t\u001a\u00020\nH\u0010¢\u0006\u0002\b\u0017J\r\u0010\u0018\u001a\u00020\u0006H\u0010¢\u0006\u0002\b\u0019J\u001b\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001c0\u001b2\u0006\u0010\u001d\u001a\u00020\u001eH\u0010¢\u0006\u0002\b\u001fJ\u0015\u0010 \u001a\u00020!2\u0006\u0010\u001d\u001a\u00020\u001eH\u0010¢\u0006\u0002\b\"J\u0013\u0010#\u001a\u00020$2\b\u0010%\u001a\u0004\u0018\u00010&H\u0096\u0002J\b\u0010'\u001a\u00020(H\u0016R\u0018\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u000fR\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u001c\u0010\r\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u00038@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0015¨\u0006*"}, d2 = {"Lcom/google/firebase/firestore/pipeline/UpsertStage;", "Lcom/google/firebase/firestore/pipeline/Stage;", "fields", "", "Lcom/google/firebase/firestore/pipeline/Selectable;", "collectionPath", "", "documentIdExpression", "Lcom/google/firebase/firestore/pipeline/Expression;", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "<init>", "([Lcom/google/firebase/firestore/pipeline/Selectable;Ljava/lang/String;Lcom/google/firebase/firestore/pipeline/Expression;Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "additionalFields", "(Ljava/lang/String;Lcom/google/firebase/firestore/pipeline/Expression;[Lcom/google/firebase/firestore/pipeline/Selectable;Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "[Lcom/google/firebase/firestore/pipeline/Selectable;", "getCollectionPath$com_google_firebase_firebase_firestore", "()Ljava/lang/String;", "getDocumentIdExpression$com_google_firebase_firebase_firestore", "()Lcom/google/firebase/firestore/pipeline/Expression;", "getAdditionalFields$com_google_firebase_firebase_firestore", "()[Lcom/google/firebase/firestore/pipeline/Selectable;", "self", "self$com_google_firebase_firebase_firestore", "canonicalId", "canonicalId$com_google_firebase_firebase_firestore", "args", "Lkotlin/sequences/Sequence;", "Lcom/google/firestore/v1/Value;", "userDataReader", "Lcom/google/firebase/firestore/UserDataReader;", "args$com_google_firebase_firebase_firestore", "toProtoStage", "Lcom/google/firestore/v1/Pipeline$Stage;", "toProtoStage$com_google_firebase_firebase_firestore", "equals", "", "other", "", "hashCode", "", "Companion", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class UpsertStage extends Stage<UpsertStage> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String collectionPath;
    private final Expression documentIdExpression;
    private final Selectable[] fields;

    public UpsertStage() {
        this((Selectable[]) null, (String) null, (Expression) null, (InternalOptions) null, 15, (DefaultConstructorMarker) null);
    }

    public /* synthetic */ UpsertStage(Selectable[] selectableArr, String str, Expression expression, InternalOptions internalOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Selectable[0] : selectableArr, (i & 2) != 0 ? null : str, (i & 4) != 0 ? null : expression, (i & 8) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX INFO: renamed from: getCollectionPath$com_google_firebase_firebase_firestore, reason: from getter */
    public final String getCollectionPath() {
        return this.collectionPath;
    }

    /* JADX INFO: renamed from: getDocumentIdExpression$com_google_firebase_firebase_firestore, reason: from getter */
    public final Expression getDocumentIdExpression() {
        return this.documentIdExpression;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsertStage(Selectable[] fields, String str, Expression expression, InternalOptions options) {
        super("upsert", INSTANCE.buildOptions(str, options), null);
        Intrinsics.checkNotNullParameter(fields, "fields");
        Intrinsics.checkNotNullParameter(options, "options");
        this.fields = fields;
        this.collectionPath = str;
        this.documentIdExpression = expression;
    }

    /* JADX INFO: renamed from: getAdditionalFields$com_google_firebase_firebase_firestore, reason: from getter */
    public final Selectable[] getFields() {
        return this.fields;
    }

    public /* synthetic */ UpsertStage(String str, Expression expression, Selectable[] selectableArr, InternalOptions internalOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? null : expression, (i & 4) != 0 ? new Selectable[0] : selectableArr, (i & 8) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public UpsertStage(String str, Expression expression, Selectable[] additionalFields, InternalOptions options) {
        this(additionalFields, str, expression, options);
        Intrinsics.checkNotNullParameter(additionalFields, "additionalFields");
        Intrinsics.checkNotNullParameter(options, "options");
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public UpsertStage self$com_google_firebase_firebase_firestore(InternalOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new UpsertStage(this.fields, this.collectionPath, this.documentIdExpression, options);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return "upsert(" + this.collectionPath + ')';
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public Sequence<Value> args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        return SequencesKt.sequenceOf((Object[]) new Value[]{Values.encodeValue((Map<String, Value>) StageKt.associateWithoutDuplications(this.fields, userDataReader))});
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public Pipeline.Stage toProtoStage$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        InternalOptions options$com_google_firebase_firebase_firestore = getOptions();
        Expression expression = this.documentIdExpression;
        if (expression != null) {
            options$com_google_firebase_firebase_firestore = options$com_google_firebase_firebase_firestore.with$com_google_firebase_firebase_firestore("document_id", expression.toProto$com_google_firebase_firebase_firestore(userDataReader));
        }
        return Stage.INSTANCE.toProtoStage$com_google_firebase_firebase_firestore(getName(), args$com_google_firebase_firebase_firestore(userDataReader), options$com_google_firebase_firebase_firestore, userDataReader);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpsertStage)) {
            return false;
        }
        UpsertStage upsertStage = (UpsertStage) other;
        if (Arrays.equals(this.fields, upsertStage.fields) && Intrinsics.areEqual(this.collectionPath, upsertStage.collectionPath) && Intrinsics.areEqual(this.documentIdExpression, upsertStage.documentIdExpression)) {
            return Intrinsics.areEqual(getOptions(), upsertStage.getOptions());
        }
        return false;
    }

    public int hashCode() {
        int iHashCode = Arrays.hashCode(this.fields) * 31;
        String str = this.collectionPath;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        Expression expression = this.documentIdExpression;
        return ((iHashCode2 + (expression != null ? expression.hashCode() : 0)) * 31) + getOptions().hashCode();
    }

    /* JADX INFO: compiled from: stage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\t"}, d2 = {"Lcom/google/firebase/firestore/pipeline/UpsertStage$Companion;", "", "<init>", "()V", "buildOptions", "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "collectionPath", "", "baseOptions", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Companion() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final InternalOptions buildOptions(String collectionPath, InternalOptions baseOptions) {
            if (collectionPath == null) {
                return baseOptions;
            }
            if (!StringsKt.startsWith$default(collectionPath, DomExceptionUtils.SEPARATOR, false, 2, (Object) null)) {
                collectionPath = DomExceptionUtils.SEPARATOR + collectionPath;
            }
            Value valueBuild = Value.newBuilder().setReferenceValue(collectionPath).build();
            Intrinsics.checkNotNullExpressionValue(valueBuild, "build(...)");
            return baseOptions.with$com_google_firebase_firebase_firestore("collection", valueBuild);
        }
    }
}
