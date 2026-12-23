package com.google.firebase.firestore;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.core.FirestoreClient;
import com.google.firebase.firestore.model.DatabaseId;
import com.google.firebase.firestore.model.DocumentKey;
import com.google.firebase.firestore.model.Values;
import com.google.firebase.firestore.pipeline.AbstractOptions;
import com.google.firebase.firestore.pipeline.AddFieldsStage;
import com.google.firebase.firestore.pipeline.AggregateOptions;
import com.google.firebase.firestore.pipeline.AggregateStage;
import com.google.firebase.firestore.pipeline.AliasedAggregate;
import com.google.firebase.firestore.pipeline.AliasedExpression;
import com.google.firebase.firestore.pipeline.BooleanExpression;
import com.google.firebase.firestore.pipeline.DefineStage;
import com.google.firebase.firestore.pipeline.DeleteStage;
import com.google.firebase.firestore.pipeline.DistinctStage;
import com.google.firebase.firestore.pipeline.Expression;
import com.google.firebase.firestore.pipeline.Field;
import com.google.firebase.firestore.pipeline.FindNearestOptions;
import com.google.firebase.firestore.pipeline.FindNearestStage;
import com.google.firebase.firestore.pipeline.FunctionExpression;
import com.google.firebase.firestore.pipeline.InsertStage;
import com.google.firebase.firestore.pipeline.InternalOptions;
import com.google.firebase.firestore.pipeline.LimitStage;
import com.google.firebase.firestore.pipeline.OffsetStage;
import com.google.firebase.firestore.pipeline.Ordering;
import com.google.firebase.firestore.pipeline.RawStage;
import com.google.firebase.firestore.pipeline.RemoveFieldsStage;
import com.google.firebase.firestore.pipeline.ReplaceStage;
import com.google.firebase.firestore.pipeline.SampleStage;
import com.google.firebase.firestore.pipeline.SearchStage;
import com.google.firebase.firestore.pipeline.SelectStage;
import com.google.firebase.firestore.pipeline.Selectable;
import com.google.firebase.firestore.pipeline.SortStage;
import com.google.firebase.firestore.pipeline.Stage;
import com.google.firebase.firestore.pipeline.UnionStage;
import com.google.firebase.firestore.pipeline.UnnestOptions;
import com.google.firebase.firestore.pipeline.UnnestStage;
import com.google.firebase.firestore.pipeline.UpdateStage;
import com.google.firebase.firestore.pipeline.UpsertStage;
import com.google.firebase.firestore.pipeline.WhereStage;
import com.google.firebase.firestore.pipeline.evaluation.UtilsKt;
import com.google.firebase.firestore.util.Logger;
import com.google.firestore.v1.ExecutePipelineRequest;
import com.google.firestore.v1.StructuredPipeline;
import com.google.firestore.v1.Value;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.jvm.internal.markers.KMappedMarker;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* JADX INFO: compiled from: Pipeline.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003xyzB/\b\u0000\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007¢\u0006\u0004\b\t\u0010\nB)\b\u0010\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\b¢\u0006\u0004\b\t\u0010\fJ\u0014\u0010\r\u001a\u00020\u00002\n\u0010\u000b\u001a\u0006\u0012\u0002\b\u00030\bH\u0002J\u001f\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0012J\u0015\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0004\u001a\u00020\u0005H\u0000¢\u0006\u0002\b\u0015J\u0017\u0010\u0016\u001a\u00020\u00172\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u0018J\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aJ\u0014\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\u0006\u0010\u0010\u001a\u00020\u001cJ\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001a2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0000¢\u0006\u0002\b\u001dJ\u0015\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!H\u0000¢\u0006\u0002\b\"J\u000e\u0010#\u001a\u00020\u00002\u0006\u0010#\u001a\u00020$J'\u0010%\u001a\u00020\u00002\u0006\u0010&\u001a\u00020'2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0)\"\u00020'¢\u0006\u0002\u0010*J'\u0010+\u001a\u00020\u00002\u0006\u0010&\u001a\u00020,2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020,0)\"\u00020,¢\u0006\u0002\u0010-J'\u0010+\u001a\u00020\u00002\u0006\u0010&\u001a\u00020.2\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020.0)\"\u00020.¢\u0006\u0002\u0010/J'\u00100\u001a\u00020\u00002\u0006\u00101\u001a\u00020'2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010)\"\u00020\u0001¢\u0006\u0002\u00103J'\u00100\u001a\u00020\u00002\u0006\u00104\u001a\u00020.2\u0012\u00102\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010)\"\u00020\u0001¢\u0006\u0002\u00105J'\u00106\u001a\u00020\u00002\u0006\u00107\u001a\u0002082\u0012\u00109\u001a\n\u0012\u0006\b\u0001\u0012\u0002080)\"\u000208¢\u0006\u0002\u0010:J\u000e\u0010;\u001a\u00020\u00002\u0006\u0010<\u001a\u00020=J\u000e\u0010>\u001a\u00020\u00002\u0006\u0010>\u001a\u00020?J\u000e\u0010@\u001a\u00020\u00002\u0006\u0010@\u001a\u00020?J'\u0010A\u001a\u00020\u00002\u0006\u0010B\u001a\u00020'2\u0012\u0010C\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010)\"\u00020\u0001¢\u0006\u0002\u00103J'\u0010A\u001a\u00020\u00002\u0006\u0010D\u001a\u00020.2\u0012\u0010C\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00010)\"\u00020\u0001¢\u0006\u0002\u00105J'\u0010E\u001a\u00020\u00002\u0006\u0010F\u001a\u00020G2\u0012\u0010H\u001a\n\u0012\u0006\b\u0001\u0012\u00020G0)\"\u00020G¢\u0006\u0002\u0010IJ\u000e\u0010E\u001a\u00020\u00002\u0006\u0010J\u001a\u00020KJ\u0016\u0010E\u001a\u00020\u00002\u0006\u0010J\u001a\u00020K2\u0006\u0010\u0010\u001a\u00020LJ\u001e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020.2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RJ\u001e\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020,2\u0006\u0010O\u001a\u00020P2\u0006\u0010Q\u001a\u00020RJ&\u0010M\u001a\u00020\u00002\u0006\u0010N\u001a\u00020.2\u0006\u0010O\u001a\u00020S2\u0006\u0010Q\u001a\u00020R2\u0006\u0010\u0010\u001a\u00020TJ\u000e\u0010U\u001a\u00020\u00002\u0006\u0010&\u001a\u00020.J\u000e\u0010U\u001a\u00020\u00002\u0006\u0010V\u001a\u00020SJ\u000e\u0010W\u001a\u00020\u00002\u0006\u0010X\u001a\u00020?J\u000e\u0010W\u001a\u00020\u00002\u0006\u0010W\u001a\u00020YJ\u000e\u0010Z\u001a\u00020\u00002\u0006\u0010[\u001a\u00020\u0000J\u0016\u0010\\\u001a\u00020\u00002\u0006\u0010]\u001a\u00020.2\u0006\u0010^\u001a\u00020.J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010_\u001a\u00020'J\u0016\u0010\\\u001a\u00020\u00002\u0006\u0010_\u001a\u00020'2\u0006\u0010\u0010\u001a\u00020`J\u000e\u0010\\\u001a\u00020\u00002\u0006\u0010a\u001a\u00020bJ'\u0010c\u001a\u00020\u00002\u0006\u0010d\u001a\u00020e2\u0012\u0010f\u001a\n\u0012\u0006\b\u0001\u0012\u00020e0)\"\u00020e¢\u0006\u0002\u0010gJ\u0006\u0010h\u001a\u00020SJ\u0006\u0010i\u001a\u00020SJ\u0010\u0010j\u001a\u00020\u00002\u0006\u0010k\u001a\u00020lH\u0007J\u0006\u0010m\u001a\u00020\u0000J\u001f\u0010n\u001a\u00020\u00002\u0012\u0010o\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0)\"\u00020'¢\u0006\u0002\u0010pJ\u0006\u0010q\u001a\u00020\u0000J\u000e\u0010q\u001a\u00020\u00002\u0006\u0010r\u001a\u00020.J\u000e\u0010q\u001a\u00020\u00002\u0006\u0010s\u001a\u00020tJ\u000e\u0010q\u001a\u00020\u00002\u0006\u0010u\u001a\u00020SJ\u0016\u0010q\u001a\u00020\u00002\u0006\u0010r\u001a\u00020.2\u0006\u0010u\u001a\u00020SJ\u0016\u0010q\u001a\u00020\u00002\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020SJ\u001f\u0010v\u001a\u00020\u00002\u0012\u0010(\u001a\n\u0012\u0006\b\u0001\u0012\u00020'0)\"\u00020'¢\u0006\u0002\u0010pJ\u000e\u0010v\u001a\u00020\u00002\u0006\u0010r\u001a\u00020.J\u000e\u0010v\u001a\u00020\u00002\u0006\u0010s\u001a\u00020tJ\u0016\u0010v\u001a\u00020\u00002\u0006\u0010r\u001a\u00020.2\u0006\u0010u\u001a\u00020SJ\u0016\u0010v\u001a\u00020\u00002\u0006\u0010s\u001a\u00020t2\u0006\u0010u\u001a\u00020SJ\u0010\u0010w\u001a\u00020.2\u0006\u0010s\u001a\u00020tH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006{"}, d2 = {"Lcom/google/firebase/firestore/Pipeline;", "", "firestore", "Lcom/google/firebase/firestore/FirebaseFirestore;", "userDataReader", "Lcom/google/firebase/firestore/UserDataReader;", "stages", "", "Lcom/google/firebase/firestore/pipeline/Stage;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/firestore/UserDataReader;Ljava/util/List;)V", "stage", "(Lcom/google/firebase/firestore/FirebaseFirestore;Lcom/google/firebase/firestore/UserDataReader;Lcom/google/firebase/firestore/pipeline/Stage;)V", "append", "toStructuredPipelineProto", "Lcom/google/firestore/v1/StructuredPipeline;", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "toStructuredPipelineProto$com_google_firebase_firebase_firestore", "toPipelineProto", "Lcom/google/firestore/v1/Pipeline;", "toPipelineProto$com_google_firebase_firebase_firestore", "toExecutePipelineRequest", "Lcom/google/firestore/v1/ExecutePipelineRequest;", "toExecutePipelineRequest$com_google_firebase_firebase_firestore", "execute", "Lcom/google/android/gms/tasks/Task;", "Lcom/google/firebase/firestore/Pipeline$Snapshot;", "Lcom/google/firebase/firestore/Pipeline$ExecuteOptions;", "execute$com_google_firebase_firebase_firestore", "documentReference", "Lcom/google/firebase/firestore/DocumentReference;", "key", "Lcom/google/firebase/firestore/model/DocumentKey;", "documentReference$com_google_firebase_firebase_firestore", "rawStage", "Lcom/google/firebase/firestore/pipeline/RawStage;", "addFields", "field", "Lcom/google/firebase/firestore/pipeline/Selectable;", "additionalFields", "", "(Lcom/google/firebase/firestore/pipeline/Selectable;[Lcom/google/firebase/firestore/pipeline/Selectable;)Lcom/google/firebase/firestore/Pipeline;", "removeFields", "Lcom/google/firebase/firestore/pipeline/Field;", "(Lcom/google/firebase/firestore/pipeline/Field;[Lcom/google/firebase/firestore/pipeline/Field;)Lcom/google/firebase/firestore/Pipeline;", "", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/google/firebase/firestore/Pipeline;", "select", "selection", "additionalSelections", "(Lcom/google/firebase/firestore/pipeline/Selectable;[Ljava/lang/Object;)Lcom/google/firebase/firestore/Pipeline;", "fieldName", "(Ljava/lang/String;[Ljava/lang/Object;)Lcom/google/firebase/firestore/Pipeline;", "sort", "order", "Lcom/google/firebase/firestore/pipeline/Ordering;", "additionalOrders", "(Lcom/google/firebase/firestore/pipeline/Ordering;[Lcom/google/firebase/firestore/pipeline/Ordering;)Lcom/google/firebase/firestore/Pipeline;", "where", "condition", "Lcom/google/firebase/firestore/pipeline/BooleanExpression;", "offset", "", "limit", "distinct", "group", "additionalGroups", "groupField", "aggregate", "accumulator", "Lcom/google/firebase/firestore/pipeline/AliasedAggregate;", "additionalAccumulators", "(Lcom/google/firebase/firestore/pipeline/AliasedAggregate;[Lcom/google/firebase/firestore/pipeline/AliasedAggregate;)Lcom/google/firebase/firestore/Pipeline;", "aggregateStage", "Lcom/google/firebase/firestore/pipeline/AggregateStage;", "Lcom/google/firebase/firestore/pipeline/AggregateOptions;", "findNearest", "vectorField", "vectorValue", "", "distanceMeasure", "Lcom/google/firebase/firestore/pipeline/FindNearestStage$DistanceMeasure;", "Lcom/google/firebase/firestore/pipeline/Expression;", "Lcom/google/firebase/firestore/pipeline/FindNearestOptions;", "replaceWith", "mapValue", "sample", "documents", "Lcom/google/firebase/firestore/pipeline/SampleStage;", "union", "other", "unnest", "arrayField", "alias", "arrayWithAlias", "Lcom/google/firebase/firestore/pipeline/UnnestOptions;", "unnestStage", "Lcom/google/firebase/firestore/pipeline/UnnestStage;", "define", "aliasedExpression", "Lcom/google/firebase/firestore/pipeline/AliasedExpression;", "additionalExpressions", "(Lcom/google/firebase/firestore/pipeline/AliasedExpression;[Lcom/google/firebase/firestore/pipeline/AliasedExpression;)Lcom/google/firebase/firestore/Pipeline;", "toArrayExpression", "toScalarExpression", "search", "searchStage", "Lcom/google/firebase/firestore/pipeline/SearchStage;", "delete", "update", "fields", "([Lcom/google/firebase/firestore/pipeline/Selectable;)Lcom/google/firebase/firestore/Pipeline;", "insert", "collectionPath", "collection", "Lcom/google/firebase/firestore/CollectionReference;", "documentIdExpression", "upsert", "collectionPathOf", "ExecuteOptions", "Snapshot", "ObserverSnapshotTask", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class Pipeline {
    private final FirebaseFirestore firestore;
    private final List<Stage<?>> stages;
    private final UserDataReader userDataReader;

    /* JADX WARN: Multi-variable type inference failed */
    public Pipeline(FirebaseFirestore firebaseFirestore, UserDataReader userDataReader, List<? extends Stage<?>> stages) {
        Intrinsics.checkNotNullParameter(stages, "stages");
        this.firestore = firebaseFirestore;
        this.userDataReader = userDataReader;
        this.stages = stages;
    }

    /* JADX INFO: compiled from: Pipeline.kt */
    @Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000fB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\t\b\u0016¢\u0006\u0004\b\u0004\u0010\u0006J\u0015\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0003H\u0010¢\u0006\u0002\b\bJ\u000e\u0010\t\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u000bJ\u000e\u0010\f\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\u000e¨\u0006\u0010"}, d2 = {"Lcom/google/firebase/firestore/Pipeline$ExecuteOptions;", "Lcom/google/firebase/firestore/pipeline/AbstractOptions;", Values.RESERVED_REGEX_OPTIONS_KEY, "Lcom/google/firebase/firestore/pipeline/InternalOptions;", "<init>", "(Lcom/google/firebase/firestore/pipeline/InternalOptions;)V", "()V", "self", "self$com_google_firebase_firebase_firestore", "withIndexMode", "indexMode", "Lcom/google/firebase/firestore/Pipeline$ExecuteOptions$IndexMode;", "withAtomic", "atomic", "", "IndexMode", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class ExecuteOptions extends AbstractOptions<ExecuteOptions> {
        private ExecuteOptions(InternalOptions internalOptions) {
            super(internalOptions);
        }

        public ExecuteOptions() {
            this(InternalOptions.EMPTY);
        }

        @Override // com.google.firebase.firestore.pipeline.AbstractOptions
        public ExecuteOptions self$com_google_firebase_firebase_firestore(InternalOptions options) {
            Intrinsics.checkNotNullParameter(options, "options");
            return new ExecuteOptions(options);
        }

        /* JADX INFO: compiled from: Pipeline.kt */
        @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u0000 \b2\u00020\u0001:\u0001\bB\u0011\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\t"}, d2 = {"Lcom/google/firebase/firestore/Pipeline$ExecuteOptions$IndexMode;", "", Values.VECTOR_MAP_VECTORS_KEY, "", "<init>", "(Ljava/lang/String;)V", "getValue$com_google_firebase_firebase_firestore", "()Ljava/lang/String;", "Companion", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
        public static final class IndexMode {
            public static final IndexMode RECOMMENDED = new IndexMode("recommended");
            private final String value;

            private IndexMode(String str) {
                this.value = str;
            }

            /* JADX INFO: renamed from: getValue$com_google_firebase_firebase_firestore, reason: from getter */
            public final String getValue() {
                return this.value;
            }
        }

        public final ExecuteOptions withIndexMode(IndexMode indexMode) {
            Intrinsics.checkNotNullParameter(indexMode, "indexMode");
            return with("index_mode", indexMode.getValue());
        }

        public final ExecuteOptions withAtomic(boolean atomic) {
            return with("atomic", atomic);
        }
    }

    /* JADX INFO: compiled from: Pipeline.kt */
    @Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0007\n\u0002\u0010(\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u001f\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u0096\u0002J\b\u0010\u0015\u001a\u00020\u0016H\u0016R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0017"}, d2 = {"Lcom/google/firebase/firestore/Pipeline$Snapshot;", "", "Lcom/google/firebase/firestore/PipelineResult;", "executionTime", "Lcom/google/firebase/Timestamp;", "results", "", "<init>", "(Lcom/google/firebase/Timestamp;Ljava/util/List;)V", "getExecutionTime", "()Lcom/google/firebase/Timestamp;", "getResults", "()Ljava/util/List;", "iterator", "", "toString", "", "equals", "", "other", "", "hashCode", "", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final class Snapshot implements Iterable<PipelineResult>, KMappedMarker {
        private final Timestamp executionTime;
        private final List<PipelineResult> results;

        public Snapshot(Timestamp executionTime, List<PipelineResult> results) {
            Intrinsics.checkNotNullParameter(executionTime, "executionTime");
            Intrinsics.checkNotNullParameter(results, "results");
            this.executionTime = executionTime;
            this.results = results;
        }

        public final Timestamp getExecutionTime() {
            return this.executionTime;
        }

        public final List<PipelineResult> getResults() {
            return this.results;
        }

        @Override // java.lang.Iterable
        public Iterator<PipelineResult> iterator() {
            return this.results.iterator();
        }

        public String toString() {
            return "Snapshot{executionTime=" + this.executionTime + ", results=" + this.results + AbstractJsonLexerKt.END_OBJ;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!Intrinsics.areEqual(getClass(), other != null ? other.getClass() : null)) {
                return false;
            }
            Intrinsics.checkNotNull(other, "null cannot be cast to non-null type com.google.firebase.firestore.Pipeline.Snapshot");
            return Intrinsics.areEqual(this.results, ((Snapshot) other).results);
        }

        public int hashCode() {
            return this.results.hashCode();
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Pipeline(FirebaseFirestore firebaseFirestore, UserDataReader userDataReader, Stage<?> stage) {
        this(firebaseFirestore, userDataReader, (List<? extends Stage<?>>) CollectionsKt.listOf(stage));
        Intrinsics.checkNotNullParameter(stage, "stage");
    }

    private final Pipeline append(Stage<?> stage) {
        return new Pipeline(this.firestore, this.userDataReader, (List<? extends Stage<?>>) CollectionsKt.plus((Collection<? extends Stage<?>>) this.stages, stage));
    }

    public final StructuredPipeline toStructuredPipelineProto$com_google_firebase_firebase_firestore(InternalOptions options, UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        final StructuredPipeline.Builder builderNewBuilder = StructuredPipeline.newBuilder();
        builderNewBuilder.setPipeline(toPipelineProto$com_google_firebase_firebase_firestore(userDataReader));
        if (options != null) {
            options.forEach$com_google_firebase_firebase_firestore(new Function2() { // from class: com.google.firebase.firestore.Pipeline$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return Pipeline.toStructuredPipelineProto$lambda$0(builderNewBuilder, (String) obj, (Value) obj2);
                }
            });
        }
        StructuredPipeline structuredPipelineBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(structuredPipelineBuild, "build(...)");
        return structuredPipelineBuild;
    }

    static final Unit toStructuredPipelineProto$lambda$0(StructuredPipeline.Builder builder, String key, Value value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        if (!Intrinsics.areEqual(key, "atomic")) {
            builder.putOptions(key, value);
        }
        return Unit.INSTANCE;
    }

    public final com.google.firestore.v1.Pipeline toPipelineProto$com_google_firebase_firebase_firestore(UserDataReader userDataReader) {
        Intrinsics.checkNotNullParameter(userDataReader, "userDataReader");
        com.google.firestore.v1.Pipeline.Builder builderNewBuilder = com.google.firestore.v1.Pipeline.newBuilder();
        List<Stage<?>> list = this.stages;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((Stage) it.next()).toProtoStage$com_google_firebase_firebase_firestore(userDataReader));
        }
        com.google.firestore.v1.Pipeline pipelineBuild = builderNewBuilder.addAllStages(arrayList).build();
        Intrinsics.checkNotNullExpressionValue(pipelineBuild, "build(...)");
        return pipelineBuild;
    }

    public final ExecutePipelineRequest toExecutePipelineRequest$com_google_firebase_firebase_firestore(InternalOptions options) {
        FirebaseFirestore firebaseFirestore = this.firestore;
        if (firebaseFirestore == null) {
            throw new IllegalStateException("This pipeline was created without a database (e.g., as a subcollection pipeline) and cannot be executed directly. It can only be used as part of another pipeline.".toString());
        }
        DatabaseId databaseId = firebaseFirestore.getDatabaseId();
        Intrinsics.checkNotNullExpressionValue(databaseId, "getDatabaseId(...)");
        ExecutePipelineRequest.Builder builderNewBuilder = ExecutePipelineRequest.newBuilder();
        builderNewBuilder.setDatabase("projects/" + databaseId.getProjectId() + "/databases/" + databaseId.getDatabaseId());
        UserDataReader userDataReader = this.firestore.getUserDataReader();
        Intrinsics.checkNotNullExpressionValue(userDataReader, "getUserDataReader(...)");
        builderNewBuilder.setStructuredPipeline(toStructuredPipelineProto$com_google_firebase_firebase_firestore(options, userDataReader));
        if (options != null && options.hasAtomic$com_google_firebase_firebase_firestore()) {
            builderNewBuilder.setNewTransaction(com.google.firestore.v1.TransactionOptions.newBuilder().setReadWrite(com.google.firestore.v1.TransactionOptions.ReadWrite.newBuilder().setConcurrencyMode(com.google.firestore.v1.TransactionOptions.ConcurrencyMode.OPTIMISTIC).build()).build());
            builderNewBuilder.setAutoCommitTransaction(true);
        }
        ExecutePipelineRequest executePipelineRequestBuild = builderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(executePipelineRequestBuild, "build(...)");
        return executePipelineRequestBuild;
    }

    public final Task<Snapshot> execute() {
        return execute$com_google_firebase_firebase_firestore(null);
    }

    public final Task<Snapshot> execute(ExecuteOptions options) {
        Intrinsics.checkNotNullParameter(options, "options");
        return execute$com_google_firebase_firebase_firestore(options.getOptions());
    }

    public final Task<Snapshot> execute$com_google_firebase_firebase_firestore(InternalOptions options) {
        final ExecutePipelineRequest executePipelineRequest$com_google_firebase_firebase_firestore = toExecutePipelineRequest$com_google_firebase_firebase_firestore(options);
        final ObserverSnapshotTask observerSnapshotTask = new ObserverSnapshotTask();
        Logger.debug("Pipeline", "Executing pipeline: " + executePipelineRequest$com_google_firebase_firebase_firestore, new Object[0]);
        FirebaseFirestore firebaseFirestore = this.firestore;
        if (firebaseFirestore != null) {
        }
        return observerSnapshotTask.getTask();
    }

    static final Unit execute$lambda$0(ExecutePipelineRequest executePipelineRequest, ObserverSnapshotTask observerSnapshotTask, FirestoreClient firestoreClient) {
        Intrinsics.checkNotNull(firestoreClient);
        firestoreClient.executePipeline(executePipelineRequest, observerSnapshotTask);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: Pipeline.kt */
    @Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0017\u001a\u00020\r2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0015H\u0016J\u0010\u0010\u0019\u001a\u00020\r2\u0006\u0010\u001a\u001a\u00020\u001bH\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\b0\u001d8F¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, d2 = {"Lcom/google/firebase/firestore/Pipeline$ObserverSnapshotTask;", "Lcom/google/firebase/firestore/PipelineResultObserver;", "<init>", "(Lcom/google/firebase/firestore/Pipeline;)V", "userDataWriter", "Lcom/google/firebase/firestore/UserDataWriter;", "taskCompletionSource", "Lcom/google/android/gms/tasks/TaskCompletionSource;", "Lcom/google/firebase/firestore/Pipeline$Snapshot;", "results", "", "Lcom/google/firebase/firestore/PipelineResult;", "onDocument", "", "key", "Lcom/google/firebase/firestore/model/DocumentKey;", "data", "", "", "Lcom/google/firestore/v1/Value;", "createTime", "Lcom/google/firebase/Timestamp;", "updateTime", "onComplete", "executionTime", "onError", "exception", "Lcom/google/firebase/firestore/FirebaseFirestoreException;", "task", "Lcom/google/android/gms/tasks/Task;", "getTask", "()Lcom/google/android/gms/tasks/Task;", "com.google.firebase-firebase-firestore"}, k = 1, mv = {2, 1, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    final class ObserverSnapshotTask implements PipelineResultObserver {
        private final UserDataWriter userDataWriter;
        private final TaskCompletionSource<Snapshot> taskCompletionSource = new TaskCompletionSource<>();
        private final List<PipelineResult> results = new ArrayList();

        public ObserverSnapshotTask() {
            this.userDataWriter = new UserDataWriter(Pipeline.this.firestore, DocumentSnapshot.ServerTimestampBehavior.DEFAULT);
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onDocument(DocumentKey key, Map<String, Value> data, Timestamp createTime, Timestamp updateTime) {
            Intrinsics.checkNotNullParameter(data, "data");
            this.results.add(new PipelineResult(this.userDataWriter, key == null ? null : new DocumentReference(key, Pipeline.this.firestore), data, createTime, updateTime));
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onComplete(Timestamp executionTime) {
            TaskCompletionSource<Snapshot> taskCompletionSource = this.taskCompletionSource;
            if (executionTime == null) {
                executionTime = Timestamp.INSTANCE.now();
            }
            taskCompletionSource.setResult(new Snapshot(executionTime, this.results));
        }

        @Override // com.google.firebase.firestore.PipelineResultObserver
        public void onError(FirebaseFirestoreException exception) {
            Intrinsics.checkNotNullParameter(exception, "exception");
            this.taskCompletionSource.setException(exception);
        }

        public final Task<Snapshot> getTask() {
            Task<Snapshot> task = this.taskCompletionSource.getTask();
            Intrinsics.checkNotNullExpressionValue(task, "getTask(...)");
            return task;
        }
    }

    public final DocumentReference documentReference$com_google_firebase_firebase_firestore(DocumentKey key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new DocumentReference(key, this.firestore);
    }

    public final Pipeline rawStage(RawStage rawStage) {
        Intrinsics.checkNotNullParameter(rawStage, "rawStage");
        return append(rawStage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline addFields(Selectable field, Selectable... additionalFields) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(additionalFields, "additionalFields");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(field);
        spreadBuilder.addSpread(additionalFields);
        return append(new AddFieldsStage((Selectable[]) spreadBuilder.toArray(new Selectable[spreadBuilder.size()]), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline removeFields(Field field, Field... additionalFields) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(additionalFields, "additionalFields");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(field);
        spreadBuilder.addSpread(additionalFields);
        return append(new RemoveFieldsStage((Field[]) spreadBuilder.toArray(new Field[spreadBuilder.size()]), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline removeFields(String field, String... additionalFields) {
        Intrinsics.checkNotNullParameter(field, "field");
        Intrinsics.checkNotNullParameter(additionalFields, "additionalFields");
        int i = 2;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(Expression.INSTANCE.field(field));
        Expression.Companion companion = Expression.INSTANCE;
        ArrayList arrayList = new ArrayList(additionalFields.length);
        for (String str : additionalFields) {
            arrayList.add(companion.field(str));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Field[0]));
        return append(new RemoveFieldsStage((Field[]) spreadBuilder.toArray(new Field[spreadBuilder.size()]), null, i, 0 == true ? 1 : 0));
    }

    public final Pipeline select(Selectable selection, Object... additionalSelections) {
        Intrinsics.checkNotNullParameter(selection, "selection");
        Intrinsics.checkNotNullParameter(additionalSelections, "additionalSelections");
        return append(SelectStage.INSTANCE.of(selection, Arrays.copyOf(additionalSelections, additionalSelections.length)));
    }

    public final Pipeline select(String fieldName, Object... additionalSelections) {
        Intrinsics.checkNotNullParameter(fieldName, "fieldName");
        Intrinsics.checkNotNullParameter(additionalSelections, "additionalSelections");
        return append(SelectStage.INSTANCE.of(fieldName, Arrays.copyOf(additionalSelections, additionalSelections.length)));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline sort(Ordering order, Ordering... additionalOrders) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(additionalOrders, "additionalOrders");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(order);
        spreadBuilder.addSpread(additionalOrders);
        return append(new SortStage((Ordering[]) spreadBuilder.toArray(new Ordering[spreadBuilder.size()]), null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline where(BooleanExpression condition) {
        Intrinsics.checkNotNullParameter(condition, "condition");
        return append(new WhereStage(condition, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline offset(int offset) {
        return append(new OffsetStage(offset, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline limit(int limit) {
        return append(new LimitStage(limit, null, 2, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline distinct(Selectable group, Object... additionalGroups) {
        Intrinsics.checkNotNullParameter(group, "group");
        Intrinsics.checkNotNullParameter(additionalGroups, "additionalGroups");
        int i = 2;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(group);
        Selectable.Companion companion = Selectable.INSTANCE;
        ArrayList arrayList = new ArrayList(additionalGroups.length);
        for (Object obj : additionalGroups) {
            arrayList.add(companion.toSelectable(obj));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Selectable[0]));
        return append(new DistinctStage((Selectable[]) spreadBuilder.toArray(new Selectable[spreadBuilder.size()]), null, i, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline distinct(String groupField, Object... additionalGroups) {
        Intrinsics.checkNotNullParameter(groupField, "groupField");
        Intrinsics.checkNotNullParameter(additionalGroups, "additionalGroups");
        int i = 2;
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(Expression.INSTANCE.field(groupField));
        Selectable.Companion companion = Selectable.INSTANCE;
        ArrayList arrayList = new ArrayList(additionalGroups.length);
        for (Object obj : additionalGroups) {
            arrayList.add(companion.toSelectable(obj));
        }
        spreadBuilder.addSpread(arrayList.toArray(new Selectable[0]));
        return append(new DistinctStage((Selectable[]) spreadBuilder.toArray(new Selectable[spreadBuilder.size()]), null, i, 0 == true ? 1 : 0));
    }

    public final Pipeline aggregate(AliasedAggregate accumulator, AliasedAggregate... additionalAccumulators) {
        Intrinsics.checkNotNullParameter(accumulator, "accumulator");
        Intrinsics.checkNotNullParameter(additionalAccumulators, "additionalAccumulators");
        return append(AggregateStage.INSTANCE.withAccumulators(accumulator, (AliasedAggregate[]) Arrays.copyOf(additionalAccumulators, additionalAccumulators.length)));
    }

    public final Pipeline aggregate(AggregateStage aggregateStage) {
        Intrinsics.checkNotNullParameter(aggregateStage, "aggregateStage");
        return aggregate(aggregateStage, new AggregateOptions());
    }

    public final Pipeline aggregate(AggregateStage aggregateStage, AggregateOptions options) {
        Intrinsics.checkNotNullParameter(aggregateStage, "aggregateStage");
        Intrinsics.checkNotNullParameter(options, "options");
        return append(aggregateStage.withOptions$com_google_firebase_firebase_firestore(options));
    }

    public final Pipeline findNearest(String vectorField, double[] vectorValue, FindNearestStage.DistanceMeasure distanceMeasure) {
        Intrinsics.checkNotNullParameter(vectorField, "vectorField");
        Intrinsics.checkNotNullParameter(vectorValue, "vectorValue");
        Intrinsics.checkNotNullParameter(distanceMeasure, "distanceMeasure");
        return append(FindNearestStage.Companion.of$com_google_firebase_firebase_firestore$default(FindNearestStage.INSTANCE, vectorField, vectorValue, distanceMeasure, (FindNearestOptions) null, 8, (Object) null));
    }

    public final Pipeline findNearest(Field vectorField, double[] vectorValue, FindNearestStage.DistanceMeasure distanceMeasure) {
        Intrinsics.checkNotNullParameter(vectorField, "vectorField");
        Intrinsics.checkNotNullParameter(vectorValue, "vectorValue");
        Intrinsics.checkNotNullParameter(distanceMeasure, "distanceMeasure");
        return append(FindNearestStage.Companion.of$com_google_firebase_firebase_firestore$default(FindNearestStage.INSTANCE, vectorField, vectorValue, distanceMeasure, (FindNearestOptions) null, 8, (Object) null));
    }

    public final Pipeline findNearest(String vectorField, Expression vectorValue, FindNearestStage.DistanceMeasure distanceMeasure, FindNearestOptions options) {
        Intrinsics.checkNotNullParameter(vectorField, "vectorField");
        Intrinsics.checkNotNullParameter(vectorValue, "vectorValue");
        Intrinsics.checkNotNullParameter(distanceMeasure, "distanceMeasure");
        Intrinsics.checkNotNullParameter(options, "options");
        return append(FindNearestStage.INSTANCE.of$com_google_firebase_firebase_firestore(vectorField, vectorValue, distanceMeasure, options));
    }

    public final Pipeline replaceWith(String field) {
        Intrinsics.checkNotNullParameter(field, "field");
        return replaceWith(Expression.INSTANCE.field(field));
    }

    public final Pipeline replaceWith(Expression mapValue) {
        Intrinsics.checkNotNullParameter(mapValue, "mapValue");
        return append(new ReplaceStage(mapValue, ReplaceStage.Mode.INSTANCE.getFULL_REPLACE(), null, 4, null));
    }

    public final Pipeline sample(int documents) {
        return append(SampleStage.INSTANCE.withDocLimit(documents));
    }

    public final Pipeline sample(SampleStage sample) {
        Intrinsics.checkNotNullParameter(sample, "sample");
        return append(sample);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline union(Pipeline other) {
        Intrinsics.checkNotNullParameter(other, "other");
        return append(new UnionStage(other, null, 2, 0 == true ? 1 : 0));
    }

    public final Pipeline unnest(String arrayField, String alias) {
        Intrinsics.checkNotNullParameter(arrayField, "arrayField");
        Intrinsics.checkNotNullParameter(alias, "alias");
        return unnest(Expression.INSTANCE.field(arrayField).alias(alias));
    }

    public final Pipeline unnest(Selectable arrayWithAlias) {
        Intrinsics.checkNotNullParameter(arrayWithAlias, "arrayWithAlias");
        return unnest(arrayWithAlias, new UnnestOptions());
    }

    public final Pipeline unnest(Selectable arrayWithAlias, UnnestOptions options) {
        Intrinsics.checkNotNullParameter(arrayWithAlias, "arrayWithAlias");
        Intrinsics.checkNotNullParameter(options, "options");
        return append(new UnnestStage(arrayWithAlias, options.getOptions()));
    }

    public final Pipeline unnest(UnnestStage unnestStage) {
        Intrinsics.checkNotNullParameter(unnestStage, "unnestStage");
        return append(unnestStage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline define(AliasedExpression aliasedExpression, AliasedExpression... additionalExpressions) {
        Intrinsics.checkNotNullParameter(aliasedExpression, "aliasedExpression");
        Intrinsics.checkNotNullParameter(additionalExpressions, "additionalExpressions");
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.add(aliasedExpression);
        spreadBuilder.addSpread(additionalExpressions);
        return append(new DefineStage((AliasedExpression[]) spreadBuilder.toArray(new AliasedExpression[spreadBuilder.size()]), null, 2, 0 == true ? 1 : 0));
    }

    public final Expression toArrayExpression() {
        return new FunctionExpression("array", UtilsKt.getNotImplemented(), Expression.INSTANCE.toExprOrConstant$com_google_firebase_firebase_firestore(this));
    }

    public final Expression toScalarExpression() {
        return new FunctionExpression("scalar", UtilsKt.getNotImplemented(), Expression.INSTANCE.toExprOrConstant$com_google_firebase_firebase_firestore(this));
    }

    public final Pipeline search(SearchStage searchStage) {
        Intrinsics.checkNotNullParameter(searchStage, "searchStage");
        return append(searchStage);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline delete() {
        return append(new DeleteStage(null, 1, 0 == true ? 1 : 0));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Pipeline update(Selectable... fields) {
        Intrinsics.checkNotNullParameter(fields, "fields");
        return append(new UpdateStage(fields, null, 2, 0 == true ? 1 : 0));
    }

    public final Pipeline insert() {
        return append(new InsertStage(null, null, null, 4, null));
    }

    public final Pipeline insert(String collectionPath) {
        Intrinsics.checkNotNullParameter(collectionPath, "collectionPath");
        return append(new InsertStage(collectionPath, null, null, 4, null));
    }

    public final Pipeline insert(CollectionReference collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        return append(new InsertStage(collectionPathOf(collection), null, null, 4, null));
    }

    public final Pipeline insert(Expression documentIdExpression) {
        Intrinsics.checkNotNullParameter(documentIdExpression, "documentIdExpression");
        return append(new InsertStage(null, documentIdExpression, null, 4, null));
    }

    public final Pipeline insert(String collectionPath, Expression documentIdExpression) {
        Intrinsics.checkNotNullParameter(collectionPath, "collectionPath");
        Intrinsics.checkNotNullParameter(documentIdExpression, "documentIdExpression");
        return append(new InsertStage(collectionPath, documentIdExpression, null, 4, null));
    }

    public final Pipeline insert(CollectionReference collection, Expression documentIdExpression) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(documentIdExpression, "documentIdExpression");
        return append(new InsertStage(collectionPathOf(collection), documentIdExpression, null, 4, null));
    }

    public final Pipeline upsert(Selectable... additionalFields) {
        Intrinsics.checkNotNullParameter(additionalFields, "additionalFields");
        return append(new UpsertStage(additionalFields, (String) null, (Expression) null, (InternalOptions) null, 14, (DefaultConstructorMarker) null));
    }

    public final Pipeline upsert(String collectionPath) {
        Intrinsics.checkNotNullParameter(collectionPath, "collectionPath");
        return append(new UpsertStage(collectionPath, (Expression) null, (Selectable[]) null, (InternalOptions) null, 12, (DefaultConstructorMarker) null));
    }

    public final Pipeline upsert(CollectionReference collection) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        return append(new UpsertStage(collectionPathOf(collection), (Expression) null, (Selectable[]) null, (InternalOptions) null, 12, (DefaultConstructorMarker) null));
    }

    public final Pipeline upsert(String collectionPath, Expression documentIdExpression) {
        Intrinsics.checkNotNullParameter(collectionPath, "collectionPath");
        Intrinsics.checkNotNullParameter(documentIdExpression, "documentIdExpression");
        return append(new UpsertStage(collectionPath, documentIdExpression, (Selectable[]) null, (InternalOptions) null, 12, (DefaultConstructorMarker) null));
    }

    public final Pipeline upsert(CollectionReference collection, Expression documentIdExpression) {
        Intrinsics.checkNotNullParameter(collection, "collection");
        Intrinsics.checkNotNullParameter(documentIdExpression, "documentIdExpression");
        return append(new UpsertStage(collectionPathOf(collection), documentIdExpression, (Selectable[]) null, (InternalOptions) null, 12, (DefaultConstructorMarker) null));
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0041, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.areEqual(r0, r1) != false) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private final java.lang.String collectionPathOf(com.google.firebase.firestore.CollectionReference r3) {
        /*
            r2 = this;
            com.google.firebase.firestore.FirebaseFirestore r0 = r2.firestore
            if (r0 == 0) goto L4c
            com.google.firebase.firestore.FirebaseFirestore r0 = r3.firestore
            com.google.firebase.firestore.model.DatabaseId r0 = r0.getDatabaseId()
            com.google.firebase.firestore.FirebaseFirestore r1 = r2.firestore
            com.google.firebase.firestore.model.DatabaseId r1 = r1.getDatabaseId()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto L44
            com.google.firebase.firestore.FirebaseFirestore r0 = r3.firestore
            com.google.firebase.FirebaseApp r0 = r0.getApp()
            r1 = 0
            if (r0 == 0) goto L2a
            com.google.firebase.FirebaseOptions r0 = r0.getOptions()
            if (r0 == 0) goto L2a
            java.lang.String r0 = r0.getProjectId()
            goto L2b
        L2a:
            r0 = r1
        L2b:
            com.google.firebase.firestore.FirebaseFirestore r2 = r2.firestore
            com.google.firebase.FirebaseApp r2 = r2.getApp()
            if (r2 == 0) goto L3d
            com.google.firebase.FirebaseOptions r2 = r2.getOptions()
            if (r2 == 0) goto L3d
            java.lang.String r1 = r2.getProjectId()
        L3d:
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r2 == 0) goto L44
            goto L4c
        L44:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Invalid CollectionReference. The Firestore instance of the CollectionReference must match the Firestore instance of the Pipeline."
            r2.<init>(r3)
            throw r2
        L4c:
            java.lang.String r2 = r3.getPath()
            java.lang.String r3 = "getPath(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r3)
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.firestore.Pipeline.collectionPathOf(com.google.firebase.firestore.CollectionReference):java.lang.String");
    }
}
