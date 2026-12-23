package com.google.firebase.firestore.pipeline;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import com.google.firebase.firestore.UserDataReader;
import com.google.firebase.firestore.model.Values;
import com.google.firestore.v1.Pipeline;
import com.google.firestore.v1.Value;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: stage.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0000\u0018\u0000 !2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001!B'\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0007H\u0010¢\u0006\u0002\b\u000fJ\r\u0010\u0010\u001a\u00020\u0003H\u0010¢\u0006\u0002\b\u0011J\u001b\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u00132\u0006\u0010\u0015\u001a\u00020\u0016H\u0010¢\u0006\u0002\b\u0017J\u0015\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0015\u001a\u00020\u0016H\u0010¢\u0006\u0002\b\u001aJ\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096\u0002J\b\u0010\u001f\u001a\u00020 H\u0016R\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\""}, d2 = {"Lcom/google/firebase/firestore/pipeline/InsertStage;", "Lcom/google/firebase/firestore/pipeline/Stage;", "collectionPath", "", "documentIdExpression", "Lcom/google/firebase/firestore/pipeline/Expression;", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "<init>", "(Ljava/lang/String;Lcom/google/firebase/firestore/pipeline/Expression;Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "getCollectionPath$com_google_firebase_firebase_firestore", "()Ljava/lang/String;", "getDocumentIdExpression$com_google_firebase_firebase_firestore", "()Lcom/google/firebase/firestore/pipeline/Expression;", "self", "self$com_google_firebase_firebase_firestore", "canonicalId", "canonicalId$com_google_firebase_firebase_firestore", "args", "Lkotlin/sequences/Sequence;", "Lcom/google/firestore/v1/Value;", "userDataReader", "Lcom/google/firebase/firestore/UserDataReader;", "args$com_google_firebase_firebase_firestore", "toProtoStage", "Lcom/google/firestore/v1/Pipeline$Stage;", "toProtoStage$com_google_firebase_firebase_firestore", "equals", "", "other", "", "hashCode", "", "Companion", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class InsertStage extends Stage<InsertStage> {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String collectionPath;
    private final Expression documentIdExpression;

    /* JADX INFO: renamed from: getCollectionPath$com_google_firebase_firebase_firestore, reason: from getter */
    public final String getCollectionPath() {
        return this.collectionPath;
    }

    /* JADX INFO: renamed from: getDocumentIdExpression$com_google_firebase_firebase_firestore, reason: from getter */
    public final Expression getDocumentIdExpression() {
        return this.documentIdExpression;
    }

    public /* synthetic */ InsertStage(String str, Expression expression, InternalOptions internalOptions, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, expression, (i & 4) != 0 ? InternalOptions.EMPTY : internalOptions);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public InsertStage(String str, Expression expression, InternalOptions options) {
        super("insert", INSTANCE.buildOptions(str, options), null);
        Intrinsics.checkNotNullParameter(options, "options");
        this.collectionPath = str;
        this.documentIdExpression = expression;
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public InsertStage self$com_google_firebase_firebase_firestore(InternalOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return new InsertStage(this.collectionPath, this.documentIdExpression, options);
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public String canonicalId$com_google_firebase_firebase_firestore() {
        return "insert(" + this.collectionPath + ')';
    }

    @Override // com.google.firebase.firestore.pipeline.Stage
    public Sequence<Value> args$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        return SequencesKt.emptySequence();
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
        if (!(other instanceof InsertStage)) {
            return false;
        }
        InsertStage insertStage = (InsertStage) other;
        if (Intrinsics.areEqual(this.collectionPath, insertStage.collectionPath) && Intrinsics.areEqual(this.documentIdExpression, insertStage.documentIdExpression)) {
            return Intrinsics.areEqual(getOptions(), insertStage.getOptions());
        }
        return false;
    }

    public int hashCode() {
        String str = this.collectionPath;
        int iHashCode = (str != null ? str.hashCode() : 0) * 31;
        Expression expression = this.documentIdExpression;
        return ((iHashCode + (expression != null ? expression.hashCode() : 0)) * 31) + getOptions().hashCode();
    }

    /* JADX INFO: compiled from: stage.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0006\u0010\b\u001a\u00020\u0005H\u0002¨\u0006\t"}, d2 = {"Lcom/google/firebase/firestore/pipeline/InsertStage$Companion;", "", "<init>", "()V", "buildOptions", "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "collectionPath", "", "baseOptions", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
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
