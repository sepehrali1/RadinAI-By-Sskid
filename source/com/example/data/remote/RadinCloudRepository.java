package com.example.data.remote;

import android.content.Context;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.example.R;
import com.example.data.model.CloudConversation;
import com.example.data.model.CloudMemory;
import com.example.data.model.CloudMessage;
import com.example.data.model.CloudProject;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthKt;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.DocumentSnapshot;
import com.google.firebase.firestore.FieldValue;
import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.FirebaseFirestoreException;
import com.google.firebase.firestore.FirestoreKt;
import com.google.firebase.firestore.MetadataChanges;
import com.google.firebase.firestore.QuerySnapshot;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;
import org.json.JSONException;

/* JADX INFO: compiled from: RadinCloudRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002JB\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0013\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\fH\u0086@¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\u00190\u0018JL\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010\u001f\u001a\u0004\u0018\u00010\f2\u0006\u0010 \u001a\u00020!2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b#\u0010$J\u001e\u0010%\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001c\u001a\u00020\fH\u0086@¢\u0006\u0004\b&\u0010'JH\u0010(\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001c\u001a\u00020\f2\u0006\u0010)\u001a\u00020\f2\u0006\u0010*\u001a\u00020\f2\u0006\u0010+\u001a\u00020\f2\u0006\u0010\u001e\u001a\u00020\f2\b\u0010,\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b-\u0010.J$\u0010/\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002000\u00190\u000e2\u0006\u0010\u001c\u001a\u00020\fH\u0086@¢\u0006\u0004\b1\u0010'J\u0012\u00102\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002030\u00190\u0018J.\u00104\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001f\u001a\u00020\f2\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\fH\u0086@¢\u0006\u0004\b7\u00108J\u001e\u00109\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u001f\u001a\u00020\fH\u0086@¢\u0006\u0004\b:\u0010'J\u0012\u0010;\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020<0\u00190\u0018J&\u0010=\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\fH\u0086@¢\u0006\u0004\b@\u0010AJ\u001e\u0010B\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010>\u001a\u00020\fH\u0086@¢\u0006\u0004\bC\u0010'R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bE\u0012\b\bF\u0012\u0004\b\u0003\u0010\u0000¨\u0006D"}, d2 = {"Lcom/example/data/remote/RadinCloudRepository;", "", "db", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "requireUserId", "", "syncUserProfile", "Lkotlin/Result;", "", "displayName", "email", "photoUrl", "preferredLanguage", "assistantName", "syncUserProfile-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeConversations", "Lkotlinx/coroutines/flow/Flow;", "", "Lcom/example/data/model/CloudConversation;", "upsertConversation", "conversationId", LinkHeader.Parameters.Title, "speedMode", "projectId", "messageCount", "", "personalityId", "upsertConversation-bMdYcbs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteConversation", "deleteConversation-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveMessage", "messageId", "role", ContentType.Text.TYPE, "attachmentName", "saveMessage-bMdYcbs", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMessages", "Lcom/example/data/model/CloudMessage;", "fetchMessages-gIAlu-s", "observeProjects", "Lcom/example/data/model/CloudProject;", "upsertProject", "name", "description", "upsertProject-BWLJW6A", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteProject", "deleteProject-gIAlu-s", "observeMemories", "Lcom/example/data/model/CloudMemory;", "addMemory", "memoryId", "content", "addMemory-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteMemory", "deleteMemory-gIAlu-s", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinCloudRepository {
    public static final int $stable = 8;
    private final FirebaseAuth auth;
    private final FirebaseFirestore db;

    public RadinCloudRepository(FirebaseFirestore db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
        this.auth = AuthKt.getAuth(Firebase.INSTANCE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RadinCloudRepository(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        FirebaseFirestore firebaseFirestore = FirebaseFirestore.getInstance(context.getApplicationContext().getString(R.string.firestore_database_id));
        Intrinsics.checkNotNullExpressionValue(firebaseFirestore, "getInstance(...)");
        this(firebaseFirestore);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String requireUserId() {
        String uid;
        FirebaseUser currentUser = this.auth.getCurrentUser();
        if (currentUser == null || (uid = currentUser.getUid()) == null) {
            throw new IllegalStateException("User must be signed in with Google before accessing cloud sync.");
        }
        return uid;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: syncUserProfile-hUnOzRk, reason: not valid java name */
    public final Object m8653syncUserProfilehUnOzRk(String str, String str2, String str3, String str4, String str5, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$syncUserProfile$1 radinCloudRepository$syncUserProfile$1;
        String strRequireUserId;
        DocumentReference documentReferenceDocument;
        String path;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12 = "en";
        if (continuation instanceof RadinCloudRepository$syncUserProfile$1) {
            radinCloudRepository$syncUserProfile$1 = (RadinCloudRepository$syncUserProfile$1) continuation;
            if ((radinCloudRepository$syncUserProfile$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$syncUserProfile$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$syncUserProfile$1 = new RadinCloudRepository$syncUserProfile$1(this, continuation);
            }
        } else {
            radinCloudRepository$syncUserProfile$1 = new RadinCloudRepository$syncUserProfile$1(this, continuation);
        }
        Object objAwait = radinCloudRepository$syncUserProfile$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$syncUserProfile$1.label;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(objAwait);
                        try {
                            strRequireUserId = requireUserId();
                            documentReferenceDocument = this.db.collection("users").document(strRequireUserId);
                            Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                            path = documentReferenceDocument.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            try {
                                Task<DocumentSnapshot> task = documentReferenceDocument.get();
                                Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                                str6 = str;
                                radinCloudRepository$syncUserProfile$1.L$0 = str6;
                                str7 = str2;
                                radinCloudRepository$syncUserProfile$1.L$1 = str7;
                                str8 = str3;
                                radinCloudRepository$syncUserProfile$1.L$2 = str8;
                                str9 = str4;
                                radinCloudRepository$syncUserProfile$1.L$3 = str9;
                                radinCloudRepository$syncUserProfile$1.L$4 = str5;
                                radinCloudRepository$syncUserProfile$1.L$5 = path;
                                radinCloudRepository$syncUserProfile$1.L$6 = strRequireUserId;
                                radinCloudRepository$syncUserProfile$1.L$7 = documentReferenceDocument;
                                radinCloudRepository$syncUserProfile$1.label = 1;
                                objAwait = TasksKt.await(task, radinCloudRepository$syncUserProfile$1);
                                if (objAwait != coroutine_suspended) {
                                    str10 = path;
                                    str11 = str5;
                                }
                                return coroutine_suspended;
                            } catch (Exception e) {
                                e = e;
                                str12 = path;
                                Exception exc = e;
                                FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str12);
                                Result.Companion companion = Result.INSTANCE;
                                return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str12 = "users/unknown";
                            Exception exc2 = e;
                            FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str12);
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                        }
                    }
                    if (i != 1) {
                        if (i == 2) {
                            str12 = (String) radinCloudRepository$syncUserProfile$1.L$5;
                            ResultKt.throwOnFailure(objAwait);
                            Result.Companion companion3 = Result.INSTANCE;
                            return Result.m9345constructorimpl(Unit.INSTANCE);
                        }
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str12 = (String) radinCloudRepository$syncUserProfile$1.L$5;
                        ResultKt.throwOnFailure(objAwait);
                        Result.Companion companion4 = Result.INSTANCE;
                        return Result.m9345constructorimpl(Unit.INSTANCE);
                    }
                    documentReferenceDocument = (DocumentReference) radinCloudRepository$syncUserProfile$1.L$7;
                    strRequireUserId = (String) radinCloudRepository$syncUserProfile$1.L$6;
                    str10 = (String) radinCloudRepository$syncUserProfile$1.L$5;
                    str11 = (String) radinCloudRepository$syncUserProfile$1.L$4;
                    String str13 = (String) radinCloudRepository$syncUserProfile$1.L$3;
                    String str14 = (String) radinCloudRepository$syncUserProfile$1.L$2;
                    String str15 = (String) radinCloudRepository$syncUserProfile$1.L$1;
                    String str16 = (String) radinCloudRepository$syncUserProfile$1.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwait);
                        str9 = str13;
                        str6 = str16;
                        str8 = str14;
                        str7 = str15;
                    } catch (Exception e3) {
                        e = e3;
                        str12 = str10;
                        Exception exc3 = e;
                        FirestoreErrorKt.handleFirestoreError(exc3, OperationType.WRITE, str12);
                        Result.Companion companion5 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc3));
                    }
                    DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
                    String str17 = str6;
                    if (StringsKt.isBlank(str17)) {
                        str17 = "RADIN User";
                    }
                    String strTake = StringsKt.take(str17, 100);
                    if (!Intrinsics.areEqual(str9, "en")) {
                        str12 = "fa";
                    }
                    String str18 = str11;
                    if (StringsKt.isBlank(str18)) {
                        str18 = "RADIN BOT";
                    }
                    String strTake2 = StringsKt.take(str18, 60);
                    String str19 = str11;
                    String str20 = str6;
                    String str21 = str9;
                    String str22 = strRequireUserId;
                    if (documentSnapshot.exists()) {
                        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                        mapCreateMapBuilder.put("displayName", strTake);
                        String str23 = str7;
                        if (str23 != null && !StringsKt.isBlank(str23)) {
                            mapCreateMapBuilder.put("email", StringsKt.take(str7, 200));
                        }
                        String str24 = str8;
                        if (str24 != null && !StringsKt.isBlank(str24)) {
                            mapCreateMapBuilder.put("photoUrl", StringsKt.take(str8, 500));
                        }
                        mapCreateMapBuilder.put("preferredLanguage", str12);
                        mapCreateMapBuilder.put("assistantName", strTake2);
                        FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                        mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp);
                        Map<String, Object> mapBuild = MapsKt.build(mapCreateMapBuilder);
                        Task<Void> taskUpdate = documentReferenceDocument.update(mapBuild);
                        Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                        radinCloudRepository$syncUserProfile$1.L$0 = SpillingKt.nullOutSpilledVariable(str20);
                        radinCloudRepository$syncUserProfile$1.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                        radinCloudRepository$syncUserProfile$1.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                        radinCloudRepository$syncUserProfile$1.L$3 = SpillingKt.nullOutSpilledVariable(str21);
                        radinCloudRepository$syncUserProfile$1.L$4 = SpillingKt.nullOutSpilledVariable(str19);
                        radinCloudRepository$syncUserProfile$1.L$5 = str10;
                        radinCloudRepository$syncUserProfile$1.L$6 = SpillingKt.nullOutSpilledVariable(str22);
                        radinCloudRepository$syncUserProfile$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$syncUserProfile$1.L$8 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                        radinCloudRepository$syncUserProfile$1.L$9 = SpillingKt.nullOutSpilledVariable(strTake);
                        radinCloudRepository$syncUserProfile$1.L$10 = SpillingKt.nullOutSpilledVariable(str12);
                        radinCloudRepository$syncUserProfile$1.L$11 = SpillingKt.nullOutSpilledVariable(strTake2);
                        radinCloudRepository$syncUserProfile$1.L$12 = SpillingKt.nullOutSpilledVariable(mapBuild);
                        radinCloudRepository$syncUserProfile$1.label = 2;
                        objAwait = TasksKt.await(taskUpdate, radinCloudRepository$syncUserProfile$1);
                        coroutine_suspended = coroutine_suspended;
                        if (objAwait != coroutine_suspended) {
                            str12 = str10;
                            Result.Companion companion6 = Result.INSTANCE;
                            return Result.m9345constructorimpl(Unit.INSTANCE);
                        }
                    } else {
                        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
                        String str25 = str10;
                        try {
                            RadinCloudRepository$syncUserProfile$1 radinCloudRepository$syncUserProfile$2 = radinCloudRepository$syncUserProfile$1;
                            mapCreateMapBuilder2.put("userId", str22);
                            mapCreateMapBuilder2.put("displayName", strTake);
                            String str26 = str7;
                            if (str26 != null) {
                                try {
                                    if (!StringsKt.isBlank(str26)) {
                                        mapCreateMapBuilder2.put("email", StringsKt.take(str7, 200));
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    str12 = str25;
                                    Exception exc4 = e;
                                    FirestoreErrorKt.handleFirestoreError(exc4, OperationType.WRITE, str12);
                                    Result.Companion companion7 = Result.INSTANCE;
                                    return Result.m9345constructorimpl(ResultKt.createFailure(exc4));
                                }
                            }
                            String str27 = str8;
                            if (str27 != null && !StringsKt.isBlank(str27)) {
                                mapCreateMapBuilder2.put("photoUrl", StringsKt.take(str8, 500));
                            }
                            mapCreateMapBuilder2.put("preferredLanguage", str12);
                            mapCreateMapBuilder2.put("assistantName", strTake2);
                            FieldValue fieldValueServerTimestamp2 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp2, "serverTimestamp(...)");
                            mapCreateMapBuilder2.put("createdAt", fieldValueServerTimestamp2);
                            FieldValue fieldValueServerTimestamp3 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp3, "serverTimestamp(...)");
                            mapCreateMapBuilder2.put("updatedAt", fieldValueServerTimestamp3);
                            Map mapBuild2 = MapsKt.build(mapCreateMapBuilder2);
                            Task<Void> task2 = documentReferenceDocument.set(mapBuild2);
                            Intrinsics.checkNotNullExpressionValue(task2, "set(...)");
                            radinCloudRepository$syncUserProfile$2.L$0 = SpillingKt.nullOutSpilledVariable(str20);
                            radinCloudRepository$syncUserProfile$2.L$1 = SpillingKt.nullOutSpilledVariable(str7);
                            radinCloudRepository$syncUserProfile$2.L$2 = SpillingKt.nullOutSpilledVariable(str8);
                            radinCloudRepository$syncUserProfile$2.L$3 = SpillingKt.nullOutSpilledVariable(str21);
                            radinCloudRepository$syncUserProfile$2.L$4 = SpillingKt.nullOutSpilledVariable(str19);
                            path = str25;
                            radinCloudRepository$syncUserProfile$2.L$5 = path;
                            radinCloudRepository$syncUserProfile$2.L$6 = SpillingKt.nullOutSpilledVariable(str22);
                            radinCloudRepository$syncUserProfile$2.L$7 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                            radinCloudRepository$syncUserProfile$2.L$8 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                            radinCloudRepository$syncUserProfile$2.L$9 = SpillingKt.nullOutSpilledVariable(strTake);
                            radinCloudRepository$syncUserProfile$2.L$10 = SpillingKt.nullOutSpilledVariable(str12);
                            radinCloudRepository$syncUserProfile$2.L$11 = SpillingKt.nullOutSpilledVariable(strTake2);
                            radinCloudRepository$syncUserProfile$2.L$12 = SpillingKt.nullOutSpilledVariable(mapBuild2);
                            radinCloudRepository$syncUserProfile$2.label = 3;
                            objAwait = TasksKt.await(task2, radinCloudRepository$syncUserProfile$2);
                            coroutine_suspended = coroutine_suspended;
                            if (objAwait != coroutine_suspended) {
                                str12 = path;
                                Result.Companion companion8 = Result.INSTANCE;
                                return Result.m9345constructorimpl(Unit.INSTANCE);
                            }
                        } catch (Exception e5) {
                            e = e5;
                            path = str25;
                            str12 = path;
                            Exception exc5 = e;
                            FirestoreErrorKt.handleFirestoreError(exc5, OperationType.WRITE, str12);
                            Result.Companion companion9 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc5));
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e6) {
                    e = e6;
                    path = str10;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (CancellationException e8) {
            throw e8;
        }
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeConversations$1, reason: invalid class name */
    /* JADX INFO: compiled from: RadinCloudRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudConversation;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeConversations$1", f = "RadinCloudRepository.kt", i = {0, 0, 0}, l = {88}, m = "invokeSuspend", n = {"$this$flow", "uid", "path"}, nl = {AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudConversation>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = RadinCloudRepository.this.new AnonymousClass1(continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudConversation>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudConversation>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudConversation>> flowCollector, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRequireUserId = RadinCloudRepository.this.requireUserId();
                String str = "users/" + strRequireUserId + "/conversations";
                CollectionReference collectionReferenceCollection = RadinCloudRepository.this.db.collection("users").document(strRequireUserId).collection("conversations");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinCloudRepository$observeConversations$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(RadinCloudRepository.this, strRequireUserId, str, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeConversations$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinCloudRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudConversation;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeConversations$1$2", f = "RadinCloudRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudConversation>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $uid;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RadinCloudRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(RadinCloudRepository radinCloudRepository, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = radinCloudRepository;
                this.$uid = str;
                this.$path = str2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudConversation>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$uid, this.$path, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinCloudRepository$observeConversations$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((Throwable) obj2).getCause();
                    }
                }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinCloudRepository$observeConversations$1$2$invokeSuspend$$inlined$filterIsInstance$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object obj2) {
                        return Boolean.valueOf(obj2 instanceof FirebaseFirestoreException);
                    }
                });
                Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                FirebaseFirestoreException firebaseFirestoreException = (FirebaseFirestoreException) SequencesKt.firstOrNull(sequenceFilter);
                if (firebaseFirestoreException == null && (th instanceof CancellationException)) {
                    throw th;
                }
                FirebaseUser currentUser = this.this$0.auth.getCurrentUser();
                if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, this.$uid)) {
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, this.$path);
                    throw th;
                }
                throw th;
            }
        }
    }

    public final Flow<List<CloudConversation>> observeConversations() {
        return FlowKt.flow(new AnonymousClass1(null));
    }

    /* JADX INFO: renamed from: upsertConversation-bMdYcbs$default, reason: not valid java name */
    public static /* synthetic */ Object m8646upsertConversationbMdYcbs$default(RadinCloudRepository radinCloudRepository, String str, String str2, String str3, String str4, int i, String str5, Continuation continuation, int i2, Object obj) {
        if ((i2 & 32) != 0) {
            str5 = null;
        }
        return radinCloudRepository.m8654upsertConversationbMdYcbs(str, str2, str3, str4, i, str5, continuation);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: upsertConversation-bMdYcbs, reason: not valid java name */
    public final Object m8654upsertConversationbMdYcbs(String str, String str2, String str3, String str4, int i, String str5, Continuation<? super Result<Unit>> continuation) throws JSONException {
        RadinCloudRepository$upsertConversation$1 radinCloudRepository$upsertConversation$1;
        int i2;
        String path;
        String str6;
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        DocumentReference documentReference;
        int i3;
        String str14;
        String str15 = str;
        String str16 = "SMART";
        if (continuation instanceof RadinCloudRepository$upsertConversation$1) {
            radinCloudRepository$upsertConversation$1 = (RadinCloudRepository$upsertConversation$1) continuation;
            if ((radinCloudRepository$upsertConversation$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$upsertConversation$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$upsertConversation$1 = new RadinCloudRepository$upsertConversation$1(this, continuation);
            }
        } else {
            radinCloudRepository$upsertConversation$1 = new RadinCloudRepository$upsertConversation$1(this, continuation);
        }
        Object objAwait = radinCloudRepository$upsertConversation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i4 = radinCloudRepository$upsertConversation$1.label;
        try {
            try {
                try {
                    if (i4 == 0) {
                        i2 = 2;
                        ResultKt.throwOnFailure(objAwait);
                        String str17 = "users/unknown/conversations/" + str15;
                        try {
                            String strRequireUserId = requireUserId();
                            DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("conversations").document(str15);
                            Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                            path = documentReferenceDocument.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            try {
                                String str18 = str2;
                                if (StringsKt.isBlank(str18)) {
                                    str18 = "گفتگوی جدید";
                                }
                                String strTake = StringsKt.take(str18, 120);
                                str6 = str3;
                                String str19 = CollectionsKt.listOf((Object[]) new String[]{"FAST", "SMART", "DEEP"}).contains(str6) ? str6 : null;
                                if (str19 != null) {
                                    str16 = str19;
                                }
                                Task<DocumentSnapshot> task = documentReferenceDocument.get();
                                Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                                radinCloudRepository$upsertConversation$1.L$0 = SpillingKt.nullOutSpilledVariable(str15);
                                radinCloudRepository$upsertConversation$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                                radinCloudRepository$upsertConversation$1.L$2 = SpillingKt.nullOutSpilledVariable(str6);
                                str7 = str4;
                                radinCloudRepository$upsertConversation$1.L$3 = str7;
                                str8 = str5;
                                radinCloudRepository$upsertConversation$1.L$4 = str8;
                                radinCloudRepository$upsertConversation$1.L$5 = path;
                                radinCloudRepository$upsertConversation$1.L$6 = strRequireUserId;
                                radinCloudRepository$upsertConversation$1.L$7 = documentReferenceDocument;
                                radinCloudRepository$upsertConversation$1.L$8 = strTake;
                                radinCloudRepository$upsertConversation$1.L$9 = str16;
                                radinCloudRepository$upsertConversation$1.I$0 = i;
                                radinCloudRepository$upsertConversation$1.label = 1;
                                Object objAwait2 = TasksKt.await(task, radinCloudRepository$upsertConversation$1);
                                if (objAwait2 != coroutine_suspended) {
                                    str9 = path;
                                    str10 = str15;
                                    str11 = str16;
                                    str12 = strTake;
                                    objAwait = objAwait2;
                                    str13 = strRequireUserId;
                                    documentReference = documentReferenceDocument;
                                    i3 = i;
                                    str14 = str2;
                                }
                                return coroutine_suspended;
                            } catch (Exception e) {
                                e = e;
                                str15 = path;
                                Exception exc = e;
                                FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str15);
                                Result.Companion companion = Result.INSTANCE;
                                return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                            }
                        } catch (Exception e2) {
                            e = e2;
                            str15 = str17;
                            Exception exc2 = e;
                            FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str15);
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                        }
                    }
                    if (i4 != 1) {
                        if (i4 == 2) {
                            int i5 = radinCloudRepository$upsertConversation$1.I$0;
                            str15 = (String) radinCloudRepository$upsertConversation$1.L$5;
                            ResultKt.throwOnFailure(objAwait);
                            Result.Companion companion3 = Result.INSTANCE;
                            return Result.m9345constructorimpl(Unit.INSTANCE);
                        }
                        if (i4 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = radinCloudRepository$upsertConversation$1.I$0;
                        str15 = (String) radinCloudRepository$upsertConversation$1.L$5;
                        ResultKt.throwOnFailure(objAwait);
                        Result.Companion companion4 = Result.INSTANCE;
                        return Result.m9345constructorimpl(Unit.INSTANCE);
                    }
                    i3 = radinCloudRepository$upsertConversation$1.I$0;
                    str11 = (String) radinCloudRepository$upsertConversation$1.L$9;
                    str12 = (String) radinCloudRepository$upsertConversation$1.L$8;
                    documentReference = (DocumentReference) radinCloudRepository$upsertConversation$1.L$7;
                    str13 = (String) radinCloudRepository$upsertConversation$1.L$6;
                    str9 = (String) radinCloudRepository$upsertConversation$1.L$5;
                    String str20 = (String) radinCloudRepository$upsertConversation$1.L$4;
                    str7 = (String) radinCloudRepository$upsertConversation$1.L$3;
                    String str21 = (String) radinCloudRepository$upsertConversation$1.L$2;
                    str14 = (String) radinCloudRepository$upsertConversation$1.L$1;
                    i2 = 2;
                    str10 = (String) radinCloudRepository$upsertConversation$1.L$0;
                    try {
                        ResultKt.throwOnFailure(objAwait);
                        str8 = str20;
                        str6 = str21;
                    } catch (Exception e3) {
                        e = e3;
                        str15 = str9;
                        Exception exc3 = e;
                        FirestoreErrorKt.handleFirestoreError(exc3, OperationType.WRITE, str15);
                        Result.Companion companion5 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc3));
                    }
                    DocumentSnapshot documentSnapshot = (DocumentSnapshot) objAwait;
                    String str22 = str10;
                    String str23 = str6;
                    String str24 = str14;
                    String str25 = str13;
                    if (documentSnapshot.exists()) {
                        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                        mapCreateMapBuilder.put(LinkHeader.Parameters.Title, str12);
                        mapCreateMapBuilder.put("speedMode", str11);
                        String str26 = str7;
                        if (str26 != null && !StringsKt.isBlank(str26)) {
                            mapCreateMapBuilder.put("projectId", StringsKt.take(str7, 128));
                        }
                        String str27 = str8;
                        if (str27 != null && !StringsKt.isBlank(str27)) {
                            mapCreateMapBuilder.put("personalityId", StringsKt.take(str8, 128));
                        }
                        mapCreateMapBuilder.put("messageCount", Boxing.boxInt(RangesKt.coerceIn(i3, 0, 50000)));
                        FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                        mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp);
                        Map<String, Object> mapBuild = MapsKt.build(mapCreateMapBuilder);
                        Task<Void> taskUpdate = documentReference.update(mapBuild);
                        Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                        radinCloudRepository$upsertConversation$1.L$0 = SpillingKt.nullOutSpilledVariable(str22);
                        radinCloudRepository$upsertConversation$1.L$1 = SpillingKt.nullOutSpilledVariable(str24);
                        radinCloudRepository$upsertConversation$1.L$2 = SpillingKt.nullOutSpilledVariable(str23);
                        radinCloudRepository$upsertConversation$1.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                        radinCloudRepository$upsertConversation$1.L$4 = SpillingKt.nullOutSpilledVariable(str8);
                        radinCloudRepository$upsertConversation$1.L$5 = str9;
                        radinCloudRepository$upsertConversation$1.L$6 = SpillingKt.nullOutSpilledVariable(str25);
                        radinCloudRepository$upsertConversation$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReference);
                        radinCloudRepository$upsertConversation$1.L$8 = SpillingKt.nullOutSpilledVariable(str12);
                        radinCloudRepository$upsertConversation$1.L$9 = SpillingKt.nullOutSpilledVariable(str11);
                        radinCloudRepository$upsertConversation$1.L$10 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                        radinCloudRepository$upsertConversation$1.L$11 = SpillingKt.nullOutSpilledVariable(mapBuild);
                        radinCloudRepository$upsertConversation$1.I$0 = i3;
                        radinCloudRepository$upsertConversation$1.label = i2;
                        objAwait = TasksKt.await(taskUpdate, radinCloudRepository$upsertConversation$1);
                        coroutine_suspended = coroutine_suspended;
                        if (objAwait != coroutine_suspended) {
                            str15 = str9;
                            Result.Companion companion6 = Result.INSTANCE;
                            return Result.m9345constructorimpl(Unit.INSTANCE);
                        }
                    } else {
                        Map mapCreateMapBuilder2 = MapsKt.createMapBuilder();
                        String str28 = str9;
                        try {
                            RadinCloudRepository$upsertConversation$1 radinCloudRepository$upsertConversation$2 = radinCloudRepository$upsertConversation$1;
                            mapCreateMapBuilder2.put("userId", str25);
                            mapCreateMapBuilder2.put(LinkHeader.Parameters.Title, str12);
                            mapCreateMapBuilder2.put("speedMode", str11);
                            String str29 = str7;
                            if (str29 != null) {
                                try {
                                    if (!StringsKt.isBlank(str29)) {
                                        mapCreateMapBuilder2.put("projectId", StringsKt.take(str7, 128));
                                    }
                                } catch (Exception e4) {
                                    e = e4;
                                    str15 = str28;
                                    Exception exc4 = e;
                                    FirestoreErrorKt.handleFirestoreError(exc4, OperationType.WRITE, str15);
                                    Result.Companion companion7 = Result.INSTANCE;
                                    return Result.m9345constructorimpl(ResultKt.createFailure(exc4));
                                }
                            }
                            String str30 = str8;
                            if (str30 != null && !StringsKt.isBlank(str30)) {
                                mapCreateMapBuilder2.put("personalityId", StringsKt.take(str8, 128));
                            }
                            mapCreateMapBuilder2.put("messageCount", Boxing.boxInt(RangesKt.coerceIn(i3, 0, 50000)));
                            FieldValue fieldValueServerTimestamp2 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp2, "serverTimestamp(...)");
                            mapCreateMapBuilder2.put("createdAt", fieldValueServerTimestamp2);
                            FieldValue fieldValueServerTimestamp3 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp3, "serverTimestamp(...)");
                            mapCreateMapBuilder2.put("updatedAt", fieldValueServerTimestamp3);
                            Map mapBuild2 = MapsKt.build(mapCreateMapBuilder2);
                            Task<Void> task2 = documentReference.set(mapBuild2);
                            Intrinsics.checkNotNullExpressionValue(task2, "set(...)");
                            radinCloudRepository$upsertConversation$2.L$0 = SpillingKt.nullOutSpilledVariable(str22);
                            radinCloudRepository$upsertConversation$2.L$1 = SpillingKt.nullOutSpilledVariable(str24);
                            radinCloudRepository$upsertConversation$2.L$2 = SpillingKt.nullOutSpilledVariable(str23);
                            radinCloudRepository$upsertConversation$2.L$3 = SpillingKt.nullOutSpilledVariable(str7);
                            radinCloudRepository$upsertConversation$2.L$4 = SpillingKt.nullOutSpilledVariable(str8);
                            path = str28;
                            radinCloudRepository$upsertConversation$2.L$5 = path;
                            radinCloudRepository$upsertConversation$2.L$6 = SpillingKt.nullOutSpilledVariable(str25);
                            radinCloudRepository$upsertConversation$2.L$7 = SpillingKt.nullOutSpilledVariable(documentReference);
                            radinCloudRepository$upsertConversation$2.L$8 = SpillingKt.nullOutSpilledVariable(str12);
                            radinCloudRepository$upsertConversation$2.L$9 = SpillingKt.nullOutSpilledVariable(str11);
                            radinCloudRepository$upsertConversation$2.L$10 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                            radinCloudRepository$upsertConversation$2.L$11 = SpillingKt.nullOutSpilledVariable(mapBuild2);
                            radinCloudRepository$upsertConversation$2.I$0 = i3;
                            radinCloudRepository$upsertConversation$2.label = 3;
                            objAwait = TasksKt.await(task2, radinCloudRepository$upsertConversation$2);
                            coroutine_suspended = coroutine_suspended;
                            if (objAwait != coroutine_suspended) {
                                str15 = path;
                                Result.Companion companion8 = Result.INSTANCE;
                                return Result.m9345constructorimpl(Unit.INSTANCE);
                            }
                        } catch (Exception e5) {
                            e = e5;
                            path = str28;
                            str15 = path;
                            Exception exc5 = e;
                            FirestoreErrorKt.handleFirestoreError(exc5, OperationType.WRITE, str15);
                            Result.Companion companion9 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc5));
                        }
                    }
                    return coroutine_suspended;
                } catch (Exception e6) {
                    e = e6;
                    path = str9;
                }
            } catch (Exception e7) {
                e = e7;
            }
        } catch (CancellationException e8) {
            throw e8;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: deleteConversation-gIAlu-s, reason: not valid java name */
    public final Object m8648deleteConversationgIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$deleteConversation$1 radinCloudRepository$deleteConversation$1;
        String str2;
        if (continuation instanceof RadinCloudRepository$deleteConversation$1) {
            radinCloudRepository$deleteConversation$1 = (RadinCloudRepository$deleteConversation$1) continuation;
            if ((radinCloudRepository$deleteConversation$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$deleteConversation$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$deleteConversation$1 = new RadinCloudRepository$deleteConversation$1(this, continuation);
            }
        } else {
            radinCloudRepository$deleteConversation$1 = new RadinCloudRepository$deleteConversation$1(this, continuation);
        }
        Object obj = radinCloudRepository$deleteConversation$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$deleteConversation$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "users/unknown/conversations/" + str;
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("conversations").document(str);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Task<Void> taskDelete = documentReferenceDocument.delete();
                        Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                        radinCloudRepository$deleteConversation$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$deleteConversation$1.L$1 = path;
                        radinCloudRepository$deleteConversation$1.L$2 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$deleteConversation$1.L$3 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$deleteConversation$1.label = 1;
                        if (TasksKt.await(taskDelete, radinCloudRepository$deleteConversation$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        str2 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.DELETE, str2);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinCloudRepository$deleteConversation$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.DELETE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0022  */
    /* JADX INFO: renamed from: saveMessage-bMdYcbs, reason: not valid java name */
    public final Object m8652saveMessagebMdYcbs(String str, String str2, String str3, String str4, String str5, String str6, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$saveMessage$1 radinCloudRepository$saveMessage$1;
        String str7;
        String str8 = "SMART";
        String str9 = "model";
        if (continuation instanceof RadinCloudRepository$saveMessage$1) {
            radinCloudRepository$saveMessage$1 = (RadinCloudRepository$saveMessage$1) continuation;
            if ((radinCloudRepository$saveMessage$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$saveMessage$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$saveMessage$1 = new RadinCloudRepository$saveMessage$1(this, continuation);
            }
        } else {
            radinCloudRepository$saveMessage$1 = new RadinCloudRepository$saveMessage$1(this, continuation);
        }
        Object obj = radinCloudRepository$saveMessage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$saveMessage$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str10 = "users/unknown/conversations/" + str + "/messages/" + str2;
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("conversations").document(str).collection("messages").document(str2);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        if (!Intrinsics.areEqual(str3, "model")) {
                            str9 = "user";
                        }
                        String str11 = CollectionsKt.listOf((Object[]) new String[]{"FAST", "SMART", "DEEP"}).contains(str5) ? str5 : null;
                        if (str11 != null) {
                            str8 = str11;
                        }
                        String str12 = str4;
                        if (StringsKt.isBlank(str12)) {
                            str12 = ServerSentEventKt.SPACE;
                        }
                        String strTake = StringsKt.take(str12, 120000);
                        Map mapCreateMapBuilder = MapsKt.createMapBuilder();
                        mapCreateMapBuilder.put("userId", strRequireUserId);
                        mapCreateMapBuilder.put("role", str9);
                        mapCreateMapBuilder.put(ContentType.Text.TYPE, strTake);
                        mapCreateMapBuilder.put("speedMode", str8);
                        String str13 = str6;
                        if (str13 != null && !StringsKt.isBlank(str13)) {
                            mapCreateMapBuilder.put("attachmentName", StringsKt.take(str6, 260));
                        }
                        FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                        mapCreateMapBuilder.put("createdAt", fieldValueServerTimestamp);
                        Map mapBuild = MapsKt.build(mapCreateMapBuilder);
                        Task<Void> task = documentReferenceDocument.set(mapBuild);
                        Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                        radinCloudRepository$saveMessage$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$saveMessage$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        radinCloudRepository$saveMessage$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                        radinCloudRepository$saveMessage$1.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                        radinCloudRepository$saveMessage$1.L$4 = SpillingKt.nullOutSpilledVariable(str5);
                        radinCloudRepository$saveMessage$1.L$5 = SpillingKt.nullOutSpilledVariable(str6);
                        radinCloudRepository$saveMessage$1.L$6 = path;
                        radinCloudRepository$saveMessage$1.L$7 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$saveMessage$1.L$8 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$saveMessage$1.L$9 = SpillingKt.nullOutSpilledVariable(str9);
                        radinCloudRepository$saveMessage$1.L$10 = SpillingKt.nullOutSpilledVariable(str8);
                        radinCloudRepository$saveMessage$1.L$11 = SpillingKt.nullOutSpilledVariable(strTake);
                        radinCloudRepository$saveMessage$1.L$12 = SpillingKt.nullOutSpilledVariable(mapBuild);
                        radinCloudRepository$saveMessage$1.label = 1;
                        if (TasksKt.await(task, radinCloudRepository$saveMessage$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                        str7 = path;
                    } catch (Exception e) {
                        e = e;
                        str7 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.CREATE, str7);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str7 = str10;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str7 = (String) radinCloudRepository$saveMessage$1.L$6;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.CREATE, str7);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: fetchMessages-gIAlu-s, reason: not valid java name */
    public final Object m8651fetchMessagesgIAlus(String str, Continuation<? super Result<? extends List<CloudMessage>>> continuation) {
        RadinCloudRepository$fetchMessages$1 radinCloudRepository$fetchMessages$1;
        String str2;
        if (continuation instanceof RadinCloudRepository$fetchMessages$1) {
            radinCloudRepository$fetchMessages$1 = (RadinCloudRepository$fetchMessages$1) continuation;
            if ((radinCloudRepository$fetchMessages$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$fetchMessages$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$fetchMessages$1 = new RadinCloudRepository$fetchMessages$1(this, continuation);
            }
        } else {
            radinCloudRepository$fetchMessages$1 = new RadinCloudRepository$fetchMessages$1(this, continuation);
        }
        Object objAwait = radinCloudRepository$fetchMessages$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$fetchMessages$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(objAwait);
                String str3 = "users/unknown/conversations/" + str + "/messages";
                try {
                    String strRequireUserId = requireUserId();
                    CollectionReference collectionReferenceCollection = this.db.collection("users").document(strRequireUserId).collection("conversations").document(str).collection("messages");
                    Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                    String path = collectionReferenceCollection.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Task<QuerySnapshot> task = collectionReferenceCollection.get();
                        Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                        radinCloudRepository$fetchMessages$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$fetchMessages$1.L$1 = path;
                        radinCloudRepository$fetchMessages$1.L$2 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$fetchMessages$1.L$3 = SpillingKt.nullOutSpilledVariable(collectionReferenceCollection);
                        radinCloudRepository$fetchMessages$1.label = 1;
                        objAwait = TasksKt.await(task, radinCloudRepository$fetchMessages$1);
                        if (objAwait == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        str2 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.LIST, str2);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinCloudRepository$fetchMessages$1.L$1;
                try {
                    ResultKt.throwOnFailure(objAwait);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.LIST, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(((QuerySnapshot) objAwait).toObjects(CloudMessage.class, DocumentSnapshot.ServerTimestampBehavior.ESTIMATE));
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeProjects$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinCloudRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudProject;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeProjects$1", f = "RadinCloudRepository.kt", i = {0, 0, 0}, l = {238}, m = "invokeSuspend", n = {"$this$flow", "uid", "path"}, nl = {258}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C04921 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudProject>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C04921(Continuation<? super C04921> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04921 c04921 = RadinCloudRepository.this.new C04921(continuation);
            c04921.L$0 = obj;
            return c04921;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudProject>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudProject>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudProject>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04921) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRequireUserId = RadinCloudRepository.this.requireUserId();
                String str = "users/" + strRequireUserId + "/projects";
                CollectionReference collectionReferenceCollection = RadinCloudRepository.this.db.collection("users").document(strRequireUserId).collection("projects");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinCloudRepository$observeProjects$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(RadinCloudRepository.this, strRequireUserId, str, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeProjects$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinCloudRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudProject;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeProjects$1$2", f = "RadinCloudRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudProject>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $uid;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RadinCloudRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(RadinCloudRepository radinCloudRepository, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = radinCloudRepository;
                this.$uid = str;
                this.$path = str2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudProject>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$uid, this.$path, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinCloudRepository$observeProjects$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((Throwable) obj2).getCause();
                    }
                }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinCloudRepository$observeProjects$1$2$invokeSuspend$$inlined$filterIsInstance$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object obj2) {
                        return Boolean.valueOf(obj2 instanceof FirebaseFirestoreException);
                    }
                });
                Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                FirebaseFirestoreException firebaseFirestoreException = (FirebaseFirestoreException) SequencesKt.firstOrNull(sequenceFilter);
                if (firebaseFirestoreException == null && (th instanceof CancellationException)) {
                    throw th;
                }
                FirebaseUser currentUser = this.this$0.auth.getCurrentUser();
                if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, this.$uid)) {
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, this.$path);
                    throw th;
                }
                throw th;
            }
        }
    }

    public final Flow<List<CloudProject>> observeProjects() {
        return FlowKt.flow(new C04921(null));
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0137  */
    /* JADX WARN: Code duplicated, block: B:40:0x0160 A[Catch: Exception -> 0x0262, CancellationException -> 0x0276, TRY_ENTER, TryCatch #3 {Exception -> 0x0262, blocks: (B:34:0x0122, B:37:0x0139, B:40:0x0160, B:42:0x0170, B:43:0x0173, B:49:0x01d3, B:51:0x01ea, B:52:0x01ed, B:29:0x00d0), top: B:73:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:42:0x0170 A[Catch: Exception -> 0x0262, CancellationException -> 0x0276, TryCatch #3 {Exception -> 0x0262, blocks: (B:34:0x0122, B:37:0x0139, B:40:0x0160, B:42:0x0170, B:43:0x0173, B:49:0x01d3, B:51:0x01ea, B:52:0x01ed, B:29:0x00d0), top: B:73:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:46:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:49:0x01d3 A[Catch: Exception -> 0x0262, CancellationException -> 0x0276, TRY_ENTER, TryCatch #3 {Exception -> 0x0262, blocks: (B:34:0x0122, B:37:0x0139, B:40:0x0160, B:42:0x0170, B:43:0x0173, B:49:0x01d3, B:51:0x01ea, B:52:0x01ed, B:29:0x00d0), top: B:73:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:51:0x01ea A[Catch: Exception -> 0x0262, CancellationException -> 0x0276, TryCatch #3 {Exception -> 0x0262, blocks: (B:34:0x0122, B:37:0x0139, B:40:0x0160, B:42:0x0170, B:43:0x0173, B:49:0x01d3, B:51:0x01ea, B:52:0x01ed, B:29:0x00d0), top: B:73:0x00d0 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0252  */
    /* JADX WARN: Code duplicated, block: B:7:0x001a  */
    /* JADX INFO: renamed from: upsertProject-BWLJW6A, reason: not valid java name */
    public final Object m8655upsertProjectBWLJW6A(String str, String str2, String str3, Continuation<? super Result<Unit>> continuation) throws JSONException {
        RadinCloudRepository$upsertProject$1 radinCloudRepository$upsertProject$1;
        String strRequireUserId;
        DocumentReference documentReferenceDocument;
        String str4;
        Object obj;
        String str5;
        String str6;
        DocumentSnapshot documentSnapshot;
        String string;
        String strTake;
        String strTake2;
        Map mapCreateMapBuilder;
        Object objAwait;
        Map mapCreateMapBuilder2;
        Object objAwait2;
        String str7 = str;
        if (continuation instanceof RadinCloudRepository$upsertProject$1) {
            radinCloudRepository$upsertProject$1 = (RadinCloudRepository$upsertProject$1) continuation;
            if ((radinCloudRepository$upsertProject$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$upsertProject$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$upsertProject$1 = new RadinCloudRepository$upsertProject$1(this, continuation);
            }
        } else {
            radinCloudRepository$upsertProject$1 = new RadinCloudRepository$upsertProject$1(this, continuation);
        }
        Object obj2 = radinCloudRepository$upsertProject$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$upsertProject$1.label;
        try {
            try {
                if (i == 0) {
                    ResultKt.throwOnFailure(obj2);
                    try {
                        strRequireUserId = requireUserId();
                        documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("projects").document(str7);
                        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                        String path = documentReferenceDocument.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        try {
                            Task<DocumentSnapshot> task = documentReferenceDocument.get();
                            Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                            radinCloudRepository$upsertProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str7);
                            radinCloudRepository$upsertProject$1.L$1 = str2;
                            str4 = str3;
                            radinCloudRepository$upsertProject$1.L$2 = str4;
                            radinCloudRepository$upsertProject$1.L$3 = path;
                            radinCloudRepository$upsertProject$1.L$4 = strRequireUserId;
                            radinCloudRepository$upsertProject$1.L$5 = documentReferenceDocument;
                            radinCloudRepository$upsertProject$1.label = 1;
                            Object objAwait3 = TasksKt.await(task, radinCloudRepository$upsertProject$1);
                            if (objAwait3 != coroutine_suspended) {
                                obj = objAwait3;
                                str5 = path;
                                str6 = str2;
                                documentSnapshot = (DocumentSnapshot) obj;
                                string = StringsKt.trim((CharSequence) str6).toString();
                                if (StringsKt.isBlank(string)) {
                                    string = "New Project";
                                }
                                strTake = StringsKt.take(string, 100);
                                strTake2 = StringsKt.take(StringsKt.trim((CharSequence) str4).toString(), 1000);
                                if (documentSnapshot.exists()) {
                                    mapCreateMapBuilder2 = MapsKt.createMapBuilder();
                                    mapCreateMapBuilder2.put("name", strTake);
                                    if (!StringsKt.isBlank(strTake2)) {
                                        mapCreateMapBuilder2.put("description", strTake2);
                                    }
                                    FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                                    Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                                    mapCreateMapBuilder2.put("updatedAt", fieldValueServerTimestamp);
                                    Map<String, Object> mapBuild = MapsKt.build(mapCreateMapBuilder2);
                                    Task<Void> taskUpdate = documentReferenceDocument.update(mapBuild);
                                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                                    radinCloudRepository$upsertProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str7);
                                    radinCloudRepository$upsertProject$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                    radinCloudRepository$upsertProject$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    radinCloudRepository$upsertProject$1.L$3 = str5;
                                    radinCloudRepository$upsertProject$1.L$4 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                                    radinCloudRepository$upsertProject$1.L$5 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                                    radinCloudRepository$upsertProject$1.L$6 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinCloudRepository$upsertProject$1.L$7 = SpillingKt.nullOutSpilledVariable(strTake);
                                    radinCloudRepository$upsertProject$1.L$8 = SpillingKt.nullOutSpilledVariable(strTake2);
                                    radinCloudRepository$upsertProject$1.L$9 = SpillingKt.nullOutSpilledVariable(mapBuild);
                                    radinCloudRepository$upsertProject$1.label = 2;
                                    objAwait2 = TasksKt.await(taskUpdate, radinCloudRepository$upsertProject$1);
                                    if (objAwait2 != coroutine_suspended) {
                                        str7 = str5;
                                        obj2 = objAwait2;
                                    }
                                } else {
                                    mapCreateMapBuilder = MapsKt.createMapBuilder();
                                    String str8 = str7;
                                    mapCreateMapBuilder.put("userId", strRequireUserId);
                                    mapCreateMapBuilder.put("name", strTake);
                                    if (!StringsKt.isBlank(strTake2)) {
                                        mapCreateMapBuilder.put("description", strTake2);
                                    }
                                    FieldValue fieldValueServerTimestamp2 = FieldValue.serverTimestamp();
                                    Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp2, "serverTimestamp(...)");
                                    mapCreateMapBuilder.put("createdAt", fieldValueServerTimestamp2);
                                    FieldValue fieldValueServerTimestamp3 = FieldValue.serverTimestamp();
                                    Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp3, "serverTimestamp(...)");
                                    mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp3);
                                    Map mapBuild2 = MapsKt.build(mapCreateMapBuilder);
                                    Task<Void> task2 = documentReferenceDocument.set(mapBuild2);
                                    Intrinsics.checkNotNullExpressionValue(task2, "set(...)");
                                    radinCloudRepository$upsertProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str8);
                                    radinCloudRepository$upsertProject$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                    radinCloudRepository$upsertProject$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                    radinCloudRepository$upsertProject$1.L$3 = str5;
                                    radinCloudRepository$upsertProject$1.L$4 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                                    radinCloudRepository$upsertProject$1.L$5 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                                    radinCloudRepository$upsertProject$1.L$6 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinCloudRepository$upsertProject$1.L$7 = SpillingKt.nullOutSpilledVariable(strTake);
                                    radinCloudRepository$upsertProject$1.L$8 = SpillingKt.nullOutSpilledVariable(strTake2);
                                    radinCloudRepository$upsertProject$1.L$9 = SpillingKt.nullOutSpilledVariable(mapBuild2);
                                    radinCloudRepository$upsertProject$1.label = 3;
                                    objAwait = TasksKt.await(task2, radinCloudRepository$upsertProject$1);
                                    if (objAwait != coroutine_suspended) {
                                        str7 = str5;
                                        obj2 = objAwait;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e) {
                            e = e;
                            str7 = path;
                            Exception exc = e;
                            FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str7);
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str7 = "users/unknown/projects/" + str7;
                    }
                } else {
                    if (i == 1) {
                        documentReferenceDocument = (DocumentReference) radinCloudRepository$upsertProject$1.L$5;
                        String str9 = (String) radinCloudRepository$upsertProject$1.L$4;
                        String str10 = (String) radinCloudRepository$upsertProject$1.L$3;
                        String str11 = (String) radinCloudRepository$upsertProject$1.L$2;
                        str6 = (String) radinCloudRepository$upsertProject$1.L$1;
                        String str12 = (String) radinCloudRepository$upsertProject$1.L$0;
                        try {
                            ResultKt.throwOnFailure(obj2);
                            str4 = str11;
                            obj = obj2;
                            str5 = str10;
                            strRequireUserId = str9;
                            str7 = str12;
                            documentSnapshot = (DocumentSnapshot) obj;
                            string = StringsKt.trim((CharSequence) str6).toString();
                            if (StringsKt.isBlank(string)) {
                                string = "New Project";
                            }
                            strTake = StringsKt.take(string, 100);
                            strTake2 = StringsKt.take(StringsKt.trim((CharSequence) str4).toString(), 1000);
                            if (documentSnapshot.exists()) {
                                mapCreateMapBuilder2 = MapsKt.createMapBuilder();
                                mapCreateMapBuilder2.put("name", strTake);
                                if (!StringsKt.isBlank(strTake2)) {
                                    mapCreateMapBuilder2.put("description", strTake2);
                                }
                                FieldValue fieldValueServerTimestamp4 = FieldValue.serverTimestamp();
                                Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp4, "serverTimestamp(...)");
                                mapCreateMapBuilder2.put("updatedAt", fieldValueServerTimestamp4);
                                Map<String, Object> mapBuild3 = MapsKt.build(mapCreateMapBuilder2);
                                Task<Void> taskUpdate2 = documentReferenceDocument.update(mapBuild3);
                                Intrinsics.checkNotNullExpressionValue(taskUpdate2, "update(...)");
                                radinCloudRepository$upsertProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str7);
                                radinCloudRepository$upsertProject$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                radinCloudRepository$upsertProject$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                radinCloudRepository$upsertProject$1.L$3 = str5;
                                radinCloudRepository$upsertProject$1.L$4 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                                radinCloudRepository$upsertProject$1.L$5 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                                radinCloudRepository$upsertProject$1.L$6 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                radinCloudRepository$upsertProject$1.L$7 = SpillingKt.nullOutSpilledVariable(strTake);
                                radinCloudRepository$upsertProject$1.L$8 = SpillingKt.nullOutSpilledVariable(strTake2);
                                radinCloudRepository$upsertProject$1.L$9 = SpillingKt.nullOutSpilledVariable(mapBuild3);
                                radinCloudRepository$upsertProject$1.label = 2;
                                objAwait2 = TasksKt.await(taskUpdate2, radinCloudRepository$upsertProject$1);
                                if (objAwait2 != coroutine_suspended) {
                                    str7 = str5;
                                    obj2 = objAwait2;
                                }
                            } else {
                                mapCreateMapBuilder = MapsKt.createMapBuilder();
                                String str13 = str7;
                                mapCreateMapBuilder.put("userId", strRequireUserId);
                                mapCreateMapBuilder.put("name", strTake);
                                if (!StringsKt.isBlank(strTake2)) {
                                    mapCreateMapBuilder.put("description", strTake2);
                                }
                                FieldValue fieldValueServerTimestamp5 = FieldValue.serverTimestamp();
                                Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp5, "serverTimestamp(...)");
                                mapCreateMapBuilder.put("createdAt", fieldValueServerTimestamp5);
                                FieldValue fieldValueServerTimestamp6 = FieldValue.serverTimestamp();
                                Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp6, "serverTimestamp(...)");
                                mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp6);
                                Map mapBuild4 = MapsKt.build(mapCreateMapBuilder);
                                Task<Void> task3 = documentReferenceDocument.set(mapBuild4);
                                Intrinsics.checkNotNullExpressionValue(task3, "set(...)");
                                radinCloudRepository$upsertProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str13);
                                radinCloudRepository$upsertProject$1.L$1 = SpillingKt.nullOutSpilledVariable(str6);
                                radinCloudRepository$upsertProject$1.L$2 = SpillingKt.nullOutSpilledVariable(str4);
                                radinCloudRepository$upsertProject$1.L$3 = str5;
                                radinCloudRepository$upsertProject$1.L$4 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                                radinCloudRepository$upsertProject$1.L$5 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                                radinCloudRepository$upsertProject$1.L$6 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                radinCloudRepository$upsertProject$1.L$7 = SpillingKt.nullOutSpilledVariable(strTake);
                                radinCloudRepository$upsertProject$1.L$8 = SpillingKt.nullOutSpilledVariable(strTake2);
                                radinCloudRepository$upsertProject$1.L$9 = SpillingKt.nullOutSpilledVariable(mapBuild4);
                                radinCloudRepository$upsertProject$1.label = 3;
                                objAwait = TasksKt.await(task3, radinCloudRepository$upsertProject$1);
                                if (objAwait != coroutine_suspended) {
                                    str7 = str5;
                                    obj2 = objAwait;
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e3) {
                            e = e3;
                            str7 = str10;
                            Exception exc2 = e;
                            FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str7);
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                        }
                    }
                    if (i == 2) {
                        str7 = (String) radinCloudRepository$upsertProject$1.L$3;
                        ResultKt.throwOnFailure(obj2);
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        str7 = (String) radinCloudRepository$upsertProject$1.L$3;
                        ResultKt.throwOnFailure(obj2);
                    }
                }
                Result.Companion companion3 = Result.INSTANCE;
                return Result.m9345constructorimpl(Unit.INSTANCE);
            } catch (Exception e4) {
                e = e4;
            }
        } catch (CancellationException e5) {
            throw e5;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: deleteProject-gIAlu-s, reason: not valid java name */
    public final Object m8650deleteProjectgIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$deleteProject$1 radinCloudRepository$deleteProject$1;
        String str2;
        if (continuation instanceof RadinCloudRepository$deleteProject$1) {
            radinCloudRepository$deleteProject$1 = (RadinCloudRepository$deleteProject$1) continuation;
            if ((radinCloudRepository$deleteProject$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$deleteProject$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$deleteProject$1 = new RadinCloudRepository$deleteProject$1(this, continuation);
            }
        } else {
            radinCloudRepository$deleteProject$1 = new RadinCloudRepository$deleteProject$1(this, continuation);
        }
        Object obj = radinCloudRepository$deleteProject$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$deleteProject$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "users/unknown/projects/" + str;
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("projects").document(str);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Task<Void> taskDelete = documentReferenceDocument.delete();
                        Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                        radinCloudRepository$deleteProject$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$deleteProject$1.L$1 = path;
                        radinCloudRepository$deleteProject$1.L$2 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$deleteProject$1.L$3 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$deleteProject$1.label = 1;
                        if (TasksKt.await(taskDelete, radinCloudRepository$deleteProject$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        str2 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.DELETE, str2);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinCloudRepository$deleteProject$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.DELETE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeMemories$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinCloudRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudMemory;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeMemories$1", f = "RadinCloudRepository.kt", i = {0, 0, 0}, l = {314}, m = "invokeSuspend", n = {"$this$flow", "uid", "path"}, nl = {334}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C04911 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudMemory>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C04911(Continuation<? super C04911> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04911 c04911 = RadinCloudRepository.this.new C04911(continuation);
            c04911.L$0 = obj;
            return c04911;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudMemory>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudMemory>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudMemory>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04911) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRequireUserId = RadinCloudRepository.this.requireUserId();
                String str = "users/" + strRequireUserId + "/memories";
                CollectionReference collectionReferenceCollection = RadinCloudRepository.this.db.collection("users").document(strRequireUserId).collection("memories");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinCloudRepository$observeMemories$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(RadinCloudRepository.this, strRequireUserId, str, null)), this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        /* JADX INFO: renamed from: com.example.data.remote.RadinCloudRepository$observeMemories$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinCloudRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudMemory;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinCloudRepository$observeMemories$1$2", f = "RadinCloudRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudMemory>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $uid;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RadinCloudRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(RadinCloudRepository radinCloudRepository, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = radinCloudRepository;
                this.$uid = str;
                this.$path = str2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudMemory>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$uid, this.$path, continuation);
                anonymousClass2.L$0 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                Throwable th = (Throwable) this.L$0;
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                if (this.label != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
                Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinCloudRepository$observeMemories$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((Throwable) obj2).getCause();
                    }
                }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinCloudRepository$observeMemories$1$2$invokeSuspend$$inlined$filterIsInstance$1
                    /* JADX WARN: Can't rename method to resolve collision */
                    @Override // kotlin.jvm.functions.Function1
                    public final Boolean invoke(Object obj2) {
                        return Boolean.valueOf(obj2 instanceof FirebaseFirestoreException);
                    }
                });
                Intrinsics.checkNotNull(sequenceFilter, "null cannot be cast to non-null type kotlin.sequences.Sequence<R of kotlin.sequences.SequencesKt___SequencesKt.filterIsInstance>");
                FirebaseFirestoreException firebaseFirestoreException = (FirebaseFirestoreException) SequencesKt.firstOrNull(sequenceFilter);
                if (firebaseFirestoreException == null && (th instanceof CancellationException)) {
                    throw th;
                }
                FirebaseUser currentUser = this.this$0.auth.getCurrentUser();
                if (Intrinsics.areEqual(currentUser != null ? currentUser.getUid() : null, this.$uid)) {
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, this.$path);
                    throw th;
                }
                throw th;
            }
        }
    }

    public final Flow<List<CloudMemory>> observeMemories() {
        return FlowKt.flow(new C04911(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: addMemory-0E7RQCE, reason: not valid java name */
    public final Object m8647addMemory0E7RQCE(String str, String str2, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$addMemory$1 radinCloudRepository$addMemory$1;
        String str3;
        if (continuation instanceof RadinCloudRepository$addMemory$1) {
            radinCloudRepository$addMemory$1 = (RadinCloudRepository$addMemory$1) continuation;
            if ((radinCloudRepository$addMemory$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$addMemory$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$addMemory$1 = new RadinCloudRepository$addMemory$1(this, continuation);
            }
        } else {
            radinCloudRepository$addMemory$1 = new RadinCloudRepository$addMemory$1(this, continuation);
        }
        Object obj = radinCloudRepository$addMemory$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$addMemory$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str4 = "users/unknown/memories/" + str;
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("memories").document(str);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Map mapMapOf = MapsKt.mapOf(TuplesKt.to("userId", strRequireUserId), TuplesKt.to("content", StringsKt.take(StringsKt.trim((CharSequence) str2).toString(), 500)), TuplesKt.to("createdAt", FieldValue.serverTimestamp()));
                        Task<Void> task = documentReferenceDocument.set(mapMapOf);
                        Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                        radinCloudRepository$addMemory$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$addMemory$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                        radinCloudRepository$addMemory$1.L$2 = path;
                        radinCloudRepository$addMemory$1.L$3 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$addMemory$1.L$4 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$addMemory$1.L$5 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                        radinCloudRepository$addMemory$1.label = 1;
                        if (TasksKt.await(task, radinCloudRepository$addMemory$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        str3 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.CREATE, str3);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str3 = str4;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str3 = (String) radinCloudRepository$addMemory$1.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.CREATE, str3);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e4) {
            throw e4;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: deleteMemory-gIAlu-s, reason: not valid java name */
    public final Object m8649deleteMemorygIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        RadinCloudRepository$deleteMemory$1 radinCloudRepository$deleteMemory$1;
        String str2;
        if (continuation instanceof RadinCloudRepository$deleteMemory$1) {
            radinCloudRepository$deleteMemory$1 = (RadinCloudRepository$deleteMemory$1) continuation;
            if ((radinCloudRepository$deleteMemory$1.label & Integer.MIN_VALUE) != 0) {
                radinCloudRepository$deleteMemory$1.label -= Integer.MIN_VALUE;
            } else {
                radinCloudRepository$deleteMemory$1 = new RadinCloudRepository$deleteMemory$1(this, continuation);
            }
        } else {
            radinCloudRepository$deleteMemory$1 = new RadinCloudRepository$deleteMemory$1(this, continuation);
        }
        Object obj = radinCloudRepository$deleteMemory$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinCloudRepository$deleteMemory$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "users/unknown/memories/" + str;
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("users").document(strRequireUserId).collection("memories").document(str);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Task<Void> taskDelete = documentReferenceDocument.delete();
                        Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                        radinCloudRepository$deleteMemory$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinCloudRepository$deleteMemory$1.L$1 = path;
                        radinCloudRepository$deleteMemory$1.L$2 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinCloudRepository$deleteMemory$1.L$3 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinCloudRepository$deleteMemory$1.label = 1;
                        if (TasksKt.await(taskDelete, radinCloudRepository$deleteMemory$1) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } catch (Exception e) {
                        e = e;
                        str2 = path;
                        Exception exc = e;
                        FirestoreErrorKt.handleFirestoreError(exc, OperationType.DELETE, str2);
                        Result.Companion companion = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                    }
                } catch (Exception e2) {
                    e = e2;
                    str2 = str3;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinCloudRepository$deleteMemory$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e3) {
                    e = e3;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.DELETE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e4) {
            throw e4;
        }
    }
}
