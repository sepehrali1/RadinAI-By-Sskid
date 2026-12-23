package com.example.data.remote;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.core.view.InputDeviceCompat;
import com.example.R;
import com.example.data.model.CloudPersonality;
import com.example.data.model.CloudReferralCode;
import com.example.data.model.CloudServiceLog;
import com.example.data.model.CloudSubscription;
import com.example.data.model.CloudSystemConfig;
import com.example.data.model.RadinCreatorIdentity;
import com.example.util.ReferralHashUtil;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Firebase;
import com.google.firebase.Timestamp;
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
import com.google.firebase.firestore.Query;
import com.google.firebase.firestore.Source;
import com.google.firebase.firestore.WriteBatch;
import io.ktor.http.ContentType;
import java.util.Date;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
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
import kotlin.time.DurationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;
import kotlinx.coroutines.tasks.TasksKt;

/* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\u0004\u0010\bJ\b\u0010\u000b\u001a\u00020\fH\u0002J\b\u0010\r\u001a\u00020\u000eH\u0002J4\u0010\u000f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u00130\u00110\u00102\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\fH\u0086@¢\u0006\u0004\b\u0016\u0010\u0017J\u000e\u0010\u0018\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00120\u0019J\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0019J8\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010\u001d\u001a\u00020\f2\u0006\u0010\u0014\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\f2\u0006\u0010\u001e\u001a\u00020\u000eH\u0086@¢\u0006\u0004\b\u001f\u0010 J6\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001b2\u0006\u0010&\u001a\u00020\u00132\u0006\u0010'\u001a\u00020\u0012H\u0086@¢\u0006\u0004\b(\u0010)J@\u0010*\u001a\u00020\"2\u0006\u0010+\u001a\u00020\f2\u0006\u0010,\u001a\u00020\f2\b\b\u0002\u0010-\u001a\u00020\f2\n\b\u0002\u0010.\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\u0012H\u0086@¢\u0006\u0002\u0010/J\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000202010\u0019J\u0012\u00103\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u000202010\u0019J\u008e\u0001\u00104\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\f2\u0006\u00108\u001a\u00020\f2\u0006\u00109\u001a\u00020\f2\u0006\u0010:\u001a\u00020\f2\u0006\u0010;\u001a\u00020\f2\u0006\u0010<\u001a\u00020\f2\u0006\u0010=\u001a\u00020$2\u0006\u0010>\u001a\u00020\f2\u0006\u0010?\u001a\u00020\f2\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\f2\u0006\u0010B\u001a\u00020\f2\u0006\u0010C\u001a\u00020\fH\u0086@¢\u0006\u0004\bD\u0010EJ&\u0010F\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u00105\u001a\u00020\f2\u0006\u00106\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bG\u0010HJ\u0012\u0010I\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u0012010\u0019J\u0012\u0010J\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020K010\u0019J\u0012\u0010L\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020M010\u0019J>\u0010N\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010O\u001a\u00020\f2\u0006\u0010P\u001a\u00020\f2\u0006\u0010Q\u001a\u00020\f2\u0006\u0010R\u001a\u00020\u00132\u0006\u0010S\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bT\u0010UJ\u001e\u0010V\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010%\u001a\u00020\u001bH\u0086@¢\u0006\u0004\bW\u0010XJ>\u0010Y\u001a\b\u0012\u0004\u0012\u00020\f0\u00102\u0006\u0010Z\u001a\u00020\f2\u0006\u0010[\u001a\u00020\f2\u0006\u0010\\\u001a\u00020\f2\u0006\u0010]\u001a\u00020\f2\u0006\u0010^\u001a\u00020\u0013H\u0086@¢\u0006\u0004\b_\u0010`J&\u0010a\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010b\u001a\u00020\f2\u0006\u0010c\u001a\u00020\u000eH\u0086@¢\u0006\u0004\bd\u0010HJ\u001e\u0010e\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010b\u001a\u00020\fH\u0086@¢\u0006\u0004\bf\u0010gJ\u001e\u0010h\u001a\b\u0012\u0004\u0012\u00020\"0\u00102\u0006\u0010i\u001a\u00020\fH\u0086@¢\u0006\u0004\bj\u0010gR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004¢\u0006\u0002\n\u0000Ê\u0001\f\bl\u0012\b\bm\u0012\u0004\b\u0003\u0010\u0000¨\u0006k"}, d2 = {"Lcom/example/data/remote/RadinSubscriptionRepository;", "", "db", "Lcom/google/firebase/firestore/FirebaseFirestore;", "<init>", "(Lcom/google/firebase/firestore/FirebaseFirestore;)V", "context", "Landroid/content/Context;", "(Landroid/content/Context;)V", "auth", "Lcom/google/firebase/auth/FirebaseAuth;", "requireUserId", "", "isPrimaryOwnerEmail", "", "ensureSubscriptionAndSyncClock", "Lkotlin/Result;", "Lkotlin/Pair;", "Lcom/example/data/model/CloudSubscription;", "", "displayName", "email", "ensureSubscriptionAndSyncClock-0E7RQCE", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeOwnSubscription", "Lkotlinx/coroutines/flow/Flow;", "observeSystemConfig", "Lcom/example/data/model/CloudSystemConfig;", "redeemReferralCode", "rawCode", "isFa", "redeemReferralCode-yxL6bBk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "recordModelUsage", "", "slot", "", "config", "serverOffsetMs", "currentSub", "recordModelUsage-yxL6bBk", "(ILcom/example/data/model/CloudSystemConfig;JLcom/example/data/model/CloudSubscription;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "logServiceError", "modelId", ContentType.Message.TYPE, "severity", "userEmail", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/model/CloudSubscription;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeUserCustomPersonalities", "", "Lcom/example/data/model/CloudPersonality;", "observeGlobalAdminPersonalities", "upsertPersonalityDoc", "id", "isGlobalAdmin", "name", "nameFa", "shortDesc", "category", "tone", "responseLength", "formality", "writingStyle", "systemPrompt", "languagePref", "colorHex", "secondaryColorHex", "iconKey", "upsertPersonalityDoc-Y5yfBNE", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deletePersonalityDoc", "deletePersonalityDoc-0E7RQCE", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "observeAllSubscriptionsForAdmin", "observeAllReferralCodesForAdmin", "Lcom/example/data/model/CloudReferralCode;", "observeServiceLogsForAdmin", "Lcom/example/data/model/CloudServiceLog;", "adminUpdateSubscription", "targetUserId", "role", "plan", "trialExtendedDays", "resetCooldowns", "adminUpdateSubscription-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminSaveConfig", "adminSaveConfig-gIAlu-s", "(Lcom/example/data/model/CloudSystemConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminCreateReferralCode", "rawSecretCode", "label", "grantsRole", "grantsPlan", "maxUses", "adminCreateReferralCode-hUnOzRk", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminToggleReferralCode", "codeHash", "active", "adminToggleReferralCode-0E7RQCE", "adminDeleteReferralCode", "adminDeleteReferralCode-gIAlu-s", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "adminDeleteServiceLog", "logId", "adminDeleteServiceLog-gIAlu-s", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinSubscriptionRepository {
    public static final int $stable = 8;
    private final FirebaseAuth auth;
    private final FirebaseFirestore db;

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$logServiceError$1, reason: invalid class name */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0, 0, 0, 0, 0, 0, 0, 1, 1, 1, 1, 1, 1, 1, 1, 1}, l = {350, 357}, m = "logServiceError", n = {"modelId", ContentType.Message.TYPE, "severity", "userEmail", "currentSub", "uid", "logId", "path", "payload", "modelId", ContentType.Message.TYPE, "severity", "userEmail", "currentSub", "uid", "logId", "path", "payload"}, nl = {351, 359}, s = {"L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8", "L$0", "L$1", "L$2", "L$3", "L$4", "L$5", "L$6", "L$7", "L$8"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        Object L$2;
        Object L$3;
        Object L$4;
        Object L$5;
        Object L$6;
        Object L$7;
        Object L$8;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return RadinSubscriptionRepository.this.logServiceError(null, null, null, null, null, this);
        }
    }

    public RadinSubscriptionRepository(FirebaseFirestore db) {
        Intrinsics.checkNotNullParameter(db, "db");
        this.db = db;
        this.auth = AuthKt.getAuth(Firebase.INSTANCE);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public RadinSubscriptionRepository(Context context) {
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
            throw new IllegalStateException("User must be signed in with Google first.");
        }
        return uid;
    }

    private final boolean isPrimaryOwnerEmail() {
        String email;
        FirebaseUser currentUser = this.auth.getCurrentUser();
        return currentUser != null && currentUser.isEmailVerified() && (email = currentUser.getEmail()) != null && StringsKt.equals(email, "Sanammoradii1399@gmail.com", true);
    }

    /* JADX WARN: Code duplicated, block: B:101:0x033b  */
    /* JADX WARN: Code duplicated, block: B:62:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:67:0x01ce  */
    /* JADX WARN: Code duplicated, block: B:75:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:76:0x01fe  */
    /* JADX WARN: Code duplicated, block: B:79:0x0205  */
    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX WARN: Code duplicated, block: B:80:0x0208  */
    /* JADX WARN: Code duplicated, block: B:85:0x02ac  */
    /* JADX WARN: Code duplicated, block: B:88:0x02b8  */
    /* JADX WARN: Code duplicated, block: B:97:0x02f2 A[Catch: Exception -> 0x00e1, CancellationException -> 0x03dc, TryCatch #1 {CancellationException -> 0x03dc, blocks: (B:16:0x0056, B:106:0x0383, B:108:0x0391, B:110:0x0397, B:112:0x039d, B:114:0x03a6, B:113:0x03a2, B:115:0x03ba, B:116:0x03c1, B:23:0x0086, B:102:0x0343, B:103:0x0345, B:26:0x00b2, B:86:0x02b4, B:31:0x00dc, B:63:0x01ad, B:64:0x01b0, B:68:0x01d0, B:70:0x01e9, B:73:0x01f0, B:77:0x0200, B:81:0x020a, B:89:0x02bc, B:91:0x02c8, B:94:0x02cf, B:95:0x02d8, B:97:0x02f2, B:98:0x02fc, B:36:0x00fd, B:52:0x016f, B:59:0x0181, B:41:0x0109, B:42:0x0127, B:45:0x013d, B:46:0x0145, B:48:0x0156), top: B:128:0x002e }] */
    /* JADX WARN: Code restructure failed: missing block: B:104:0x0380, code lost:
    
        if (r0 == r3) goto L105;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [com.example.data.remote.RadinSubscriptionRepository] */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v49 */
    /* JADX WARN: Type inference failed for: r1v5 */
    /* JADX INFO: renamed from: ensureSubscriptionAndSyncClock-0E7RQCE, reason: not valid java name */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object m8663ensureSubscriptionAndSyncClock0E7RQCE(java.lang.String r21, java.lang.String r22, kotlin.coroutines.Continuation<? super kotlin.Result<kotlin.Pair<com.example.data.model.CloudSubscription, java.lang.Long>>> r23) {
        /*
            Method dump skipped, instruction units count: 990
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.RadinSubscriptionRepository.m8663ensureSubscriptionAndSyncClock0E7RQCE(java.lang.String, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSubscription;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {122}, m = "invokeSuspend", n = {"$this$flow", "uid", "path"}, nl = {143}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C04961 extends SuspendLambda implements Function2<FlowCollector<? super CloudSubscription>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C04961(Continuation<? super C04961> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04961 c04961 = RadinSubscriptionRepository.this.new C04961(continuation);
            c04961.L$0 = obj;
            return c04961;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super CloudSubscription> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04961) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRequireUserId = RadinSubscriptionRepository.this.requireUserId();
                String str = "subscriptions/" + strRequireUserId;
                DocumentReference documentReferenceDocument = RadinSubscriptionRepository.this.db.collection("subscriptions").document(strRequireUserId);
                Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeOwnSubscription$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(documentReferenceDocument, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(RadinSubscriptionRepository.this, strRequireUserId, str, null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSubscription;", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1$2", f = "RadinSubscriptionRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super CloudSubscription>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $uid;
            /* synthetic */ Object L$0;
            int label;
            final /* synthetic */ RadinSubscriptionRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(RadinSubscriptionRepository radinSubscriptionRepository, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = radinSubscriptionRepository;
                this.$uid = str;
                this.$path = str2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super CloudSubscription> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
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
                Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ((Throwable) obj2).getCause();
                    }
                }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeOwnSubscription$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.GET, this.$path);
                    throw th;
                }
                throw th;
            }
        }
    }

    public final Flow<CloudSubscription> observeOwnSubscription() {
        return FlowKt.flow(new C04961(null));
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSystemConfig;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1", f = "RadinSubscriptionRepository.kt", i = {0, 0}, l = {148}, m = "invokeSuspend", n = {"$this$flow", "path"}, nl = {166}, s = {"L$0", "L$1"}, v = 2)
    static final class C04981 extends SuspendLambda implements Function2<FlowCollector<? super CloudSystemConfig>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04981(Continuation<? super C04981> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04981 c04981 = RadinSubscriptionRepository.this.new C04981(continuation);
            c04981.L$0 = obj;
            return c04981;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(FlowCollector<? super CloudSystemConfig> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04981) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RadinSubscriptionRepository.this.requireUserId();
                DocumentReference documentReferenceDocument = RadinSubscriptionRepository.this.db.collection("config").document("radin_settings");
                Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable("config/radin_settings");
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeSystemConfig$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(documentReferenceDocument, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2("config/radin_settings", null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\u0014\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u0004\u001a\u00020\u0005H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "Lcom/example/data/model/CloudSystemConfig;", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {163}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {164}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super CloudSystemConfig>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.$path = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super CloudSystemConfig> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$path, continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeSystemConfig$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.GET, this.$path);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(new CloudSystemConfig(null, null, null, 0L, null, null, 0L, 0L, 0L, null, null, null, null, 8191, null), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<CloudSystemConfig> observeSystemConfig() {
        return FlowKt.flow(new C04981(null));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0359  */
    /* JADX WARN: Code duplicated, block: B:107:0x0383  */
    /* JADX WARN: Code duplicated, block: B:121:0x048e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:122:0x0490  */
    /* JADX WARN: Code duplicated, block: B:123:0x0493  */
    /* JADX WARN: Code duplicated, block: B:124:0x0496 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:125:0x0498  */
    /* JADX WARN: Code duplicated, block: B:126:0x049b  */
    /* JADX WARN: Code duplicated, block: B:147:0x0285 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX WARN: Code duplicated, block: B:83:0x029a  */
    /* JADX WARN: Code duplicated, block: B:84:0x029d  */
    /* JADX WARN: Code duplicated, block: B:90:0x02ff A[Catch: Exception -> 0x04ac, CancellationException -> 0x04c5, TRY_ENTER, TRY_LEAVE, TryCatch #2 {Exception -> 0x04ac, blocks: (B:76:0x0285, B:78:0x028d, B:81:0x0294, B:85:0x029f, B:87:0x02ad, B:90:0x02ff, B:102:0x035b), top: B:147:0x0285 }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: redeemReferralCode-yxL6bBk, reason: not valid java name */
    public final Object m8665redeemReferralCodeyxL6bBk(String str, String str2, String str3, boolean z, Continuation<? super Result<String>> continuation) {
        RadinSubscriptionRepository$redeemReferralCode$1 radinSubscriptionRepository$redeemReferralCode$1;
        String str4;
        String str5;
        Object obj;
        String str6;
        DocumentReference documentReference;
        String str7;
        boolean z2;
        String str8;
        String str9;
        DocumentReference documentReference2;
        String str10;
        DocumentSnapshot documentSnapshot;
        String str11;
        Object obj2;
        DocumentReference documentReference3;
        DocumentReference documentReference4;
        String str12;
        CloudReferralCode cloudReferralCode;
        DocumentSnapshot documentSnapshot2;
        String string;
        String str13;
        WriteBatch writeBatchBatch;
        String str14;
        DocumentReference documentReference5;
        String str15;
        String path;
        String str16;
        Map mapCreateMapBuilder;
        String string2;
        String str17;
        String str18;
        Task<Void> taskCommit;
        boolean z3;
        String path2;
        String str19;
        String str20;
        String str21 = "document(...)";
        if (continuation instanceof RadinSubscriptionRepository$redeemReferralCode$1) {
            radinSubscriptionRepository$redeemReferralCode$1 = (RadinSubscriptionRepository$redeemReferralCode$1) continuation;
            if ((radinSubscriptionRepository$redeemReferralCode$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$redeemReferralCode$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$redeemReferralCode$1 = new RadinSubscriptionRepository$redeemReferralCode$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$redeemReferralCode$1 = new RadinSubscriptionRepository$redeemReferralCode$1(this, continuation);
        }
        Object obj3 = radinSubscriptionRepository$redeemReferralCode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$redeemReferralCode$1.label;
        int i2 = 3;
        try {
            try {
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj3);
                        String strNormalize = ReferralHashUtil.INSTANCE.normalize(str);
                        if (strNormalize.length() < 4) {
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalArgumentException(z ? "کد معرف واردشده نامعتبر است." : "Invalid referral code.")));
                        }
                        String strSha256Hex = ReferralHashUtil.INSTANCE.sha256Hex(strNormalize);
                        str4 = "referral_codes/" + strSha256Hex;
                        String strRequireUserId = requireUserId();
                        DocumentReference documentReferenceDocument = this.db.collection("referral_codes").document(strSha256Hex);
                        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                        DocumentReference documentReferenceDocument2 = this.db.collection("subscriptions").document(strRequireUserId);
                        Intrinsics.checkNotNullExpressionValue(documentReferenceDocument2, "document(...)");
                        Task<DocumentSnapshot> task = documentReferenceDocument.get(Source.SERVER);
                        Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                        radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        str5 = str2;
                        radinSubscriptionRepository$redeemReferralCode$1.L$1 = str5;
                        radinSubscriptionRepository$redeemReferralCode$1.L$2 = str3;
                        radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(strNormalize);
                        radinSubscriptionRepository$redeemReferralCode$1.L$4 = strSha256Hex;
                        radinSubscriptionRepository$redeemReferralCode$1.L$5 = str4;
                        radinSubscriptionRepository$redeemReferralCode$1.L$6 = strRequireUserId;
                        radinSubscriptionRepository$redeemReferralCode$1.L$7 = documentReferenceDocument;
                        radinSubscriptionRepository$redeemReferralCode$1.L$8 = documentReferenceDocument2;
                        radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z;
                        radinSubscriptionRepository$redeemReferralCode$1.label = 1;
                        Object objAwait = TasksKt.await(task, radinSubscriptionRepository$redeemReferralCode$1);
                        if (objAwait != coroutine_suspended) {
                            obj = objAwait;
                            str6 = str;
                            documentReference = documentReferenceDocument2;
                            str7 = str3;
                            z2 = z;
                            str8 = strRequireUserId;
                            str9 = strSha256Hex;
                            documentReference2 = documentReferenceDocument;
                            str10 = strNormalize;
                        }
                        return coroutine_suspended;
                    }
                    if (i == 1) {
                        boolean z4 = radinSubscriptionRepository$redeemReferralCode$1.Z$0;
                        DocumentReference documentReference6 = (DocumentReference) radinSubscriptionRepository$redeemReferralCode$1.L$8;
                        DocumentReference documentReference7 = (DocumentReference) radinSubscriptionRepository$redeemReferralCode$1.L$7;
                        String str22 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$6;
                        str4 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$5;
                        str9 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$4;
                        str10 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$3;
                        str7 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$2;
                        str5 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$1;
                        String str23 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$0;
                        ResultKt.throwOnFailure(obj3);
                        z2 = z4;
                        str6 = str23;
                        str8 = str22;
                        documentReference2 = documentReference7;
                        documentReference = documentReference6;
                        obj = obj3;
                    } else if (i == 2) {
                        boolean z5 = radinSubscriptionRepository$redeemReferralCode$1.Z$0;
                        CloudReferralCode cloudReferralCode2 = (CloudReferralCode) radinSubscriptionRepository$redeemReferralCode$1.L$10;
                        DocumentSnapshot documentSnapshot3 = (DocumentSnapshot) radinSubscriptionRepository$redeemReferralCode$1.L$9;
                        DocumentReference documentReference8 = (DocumentReference) radinSubscriptionRepository$redeemReferralCode$1.L$8;
                        DocumentReference documentReference9 = (DocumentReference) radinSubscriptionRepository$redeemReferralCode$1.L$7;
                        String str24 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$6;
                        i2 = 3;
                        str4 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$5;
                        str9 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$4;
                        str11 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$3;
                        String str25 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$2;
                        String str26 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$1;
                        String str27 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$0;
                        ResultKt.throwOnFailure(obj3);
                        documentSnapshot = documentSnapshot3;
                        str12 = str24;
                        str5 = str26;
                        obj2 = obj3;
                        z2 = z5;
                        str6 = str27;
                        cloudReferralCode = cloudReferralCode2;
                        documentReference3 = documentReference9;
                        str7 = str25;
                        documentReference4 = documentReference8;
                        try {
                            documentSnapshot2 = (DocumentSnapshot) obj2;
                            if (documentSnapshot2.exists()) {
                                try {
                                    string = documentSnapshot2.getString("redeemedCodeHash");
                                    if (string != null && !StringsKt.isBlank(string)) {
                                        Result.Companion companion2 = Result.INSTANCE;
                                        if (z2) {
                                            str13 = "قبلاً برای این حساب یک کد معرف ثبت شده است.";
                                        } else {
                                            str13 = "A referral code was already redeemed on this account.";
                                        }
                                        return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException(str13)));
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    str21 = str4;
                                    Exception exc = e;
                                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str21);
                                    Result.Companion companion3 = Result.INSTANCE;
                                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                                }
                            }
                            writeBatchBatch = this.db.batch();
                            Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                            str14 = str11;
                            writeBatchBatch.update(documentReference3, MapsKt.mapOf(TuplesKt.to("usedCount", Boxing.boxLong(cloudReferralCode.getUsedCount() + 1)), TuplesKt.to("updatedAt", FieldValue.serverTimestamp())));
                            documentReference5 = documentReference3;
                            str15 = str5;
                            if (documentSnapshot2.exists()) {
                                path2 = documentReference4.getPath();
                                Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                                try {
                                    Pair[] pairArr = new Pair[5];
                                    str19 = path2;
                                    try {
                                        pairArr[0] = TuplesKt.to("role", cloudReferralCode.getGrantsRole());
                                        pairArr[1] = TuplesKt.to("plan", cloudReferralCode.getGrantsPlan());
                                        pairArr[2] = TuplesKt.to("redeemedCodeHash", str9);
                                        pairArr[i2] = TuplesKt.to("lastServerSyncAt", FieldValue.serverTimestamp());
                                        pairArr[4] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                                        writeBatchBatch.update(documentReference4, MapsKt.mapOf(pairArr));
                                        str18 = str19;
                                        taskCommit = writeBatchBatch.commit();
                                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                                        radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$1 = SpillingKt.nullOutSpilledVariable(str15);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str14);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$5 = str18;
                                        radinSubscriptionRepository$redeemReferralCode$1.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReference5);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$8 = SpillingKt.nullOutSpilledVariable(documentReference4);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$9 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$10 = cloudReferralCode;
                                        radinSubscriptionRepository$redeemReferralCode$1.L$11 = SpillingKt.nullOutSpilledVariable(documentSnapshot2);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$12 = SpillingKt.nullOutSpilledVariable(writeBatchBatch);
                                        z3 = z2;
                                        radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z3;
                                        radinSubscriptionRepository$redeemReferralCode$1.label = i2;
                                        str21 = str18;
                                        if (TasksKt.await(taskCommit, radinSubscriptionRepository$redeemReferralCode$1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } catch (Exception e2) {
                                        e = e2;
                                        str21 = str19;
                                        Exception exc2 = e;
                                        FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str21);
                                        Result.Companion companion4 = Result.INSTANCE;
                                        return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                                    }
                                } catch (Exception e3) {
                                    e = e3;
                                    str19 = path2;
                                }
                            } else {
                                path = documentReference4.getPath();
                                Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                                try {
                                    mapCreateMapBuilder = MapsKt.createMapBuilder();
                                    str16 = path;
                                    try {
                                        mapCreateMapBuilder.put("userId", str12);
                                        string2 = StringsKt.trim((CharSequence) str15).toString();
                                        if (StringsKt.isBlank(string2)) {
                                            string2 = "RADIN User";
                                        }
                                        mapCreateMapBuilder.put("displayName", StringsKt.take(string2, 100));
                                        str17 = str7;
                                        if (str17 != null && !StringsKt.isBlank(str17)) {
                                            mapCreateMapBuilder.put("email", StringsKt.take(str7, 200));
                                        }
                                        mapCreateMapBuilder.put("role", cloudReferralCode.getGrantsRole());
                                        mapCreateMapBuilder.put("plan", cloudReferralCode.getGrantsPlan());
                                        FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                                        mapCreateMapBuilder.put("trialStartedAt", fieldValueServerTimestamp);
                                        mapCreateMapBuilder.put("trialExtendedDays", Boxing.boxLong(0L));
                                        mapCreateMapBuilder.put("model1Used", Boxing.boxLong(0L));
                                        mapCreateMapBuilder.put("model2Used", Boxing.boxLong(0L));
                                        mapCreateMapBuilder.put("totalMessagesUsed", Boxing.boxLong(0L));
                                        mapCreateMapBuilder.put("totalApiErrors", Boxing.boxLong(0L));
                                        mapCreateMapBuilder.put("redeemedCodeHash", str9);
                                        FieldValue fieldValueServerTimestamp2 = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp2, "serverTimestamp(...)");
                                        mapCreateMapBuilder.put("lastServerSyncAt", fieldValueServerTimestamp2);
                                        FieldValue fieldValueServerTimestamp3 = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp3, "serverTimestamp(...)");
                                        mapCreateMapBuilder.put("createdAt", fieldValueServerTimestamp3);
                                        FieldValue fieldValueServerTimestamp4 = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp4, "serverTimestamp(...)");
                                        mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp4);
                                        writeBatchBatch.set(documentReference4, MapsKt.build(mapCreateMapBuilder));
                                        str18 = str16;
                                        taskCommit = writeBatchBatch.commit();
                                        Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                                        radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$1 = SpillingKt.nullOutSpilledVariable(str15);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str14);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$5 = str18;
                                        radinSubscriptionRepository$redeemReferralCode$1.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReference5);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$8 = SpillingKt.nullOutSpilledVariable(documentReference4);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$9 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$10 = cloudReferralCode;
                                        radinSubscriptionRepository$redeemReferralCode$1.L$11 = SpillingKt.nullOutSpilledVariable(documentSnapshot2);
                                        radinSubscriptionRepository$redeemReferralCode$1.L$12 = SpillingKt.nullOutSpilledVariable(writeBatchBatch);
                                        z3 = z2;
                                        radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z3;
                                        radinSubscriptionRepository$redeemReferralCode$1.label = i2;
                                        str21 = str18;
                                        if (TasksKt.await(taskCommit, radinSubscriptionRepository$redeemReferralCode$1) == coroutine_suspended) {
                                            return coroutine_suspended;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        str21 = str16;
                                        Exception exc3 = e;
                                        FirestoreErrorKt.handleFirestoreError(exc3, OperationType.WRITE, str21);
                                        Result.Companion companion5 = Result.INSTANCE;
                                        return Result.m9345constructorimpl(ResultKt.createFailure(exc3));
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    str16 = path;
                                }
                            }
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } else {
                        if (i != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        z3 = radinSubscriptionRepository$redeemReferralCode$1.Z$0;
                        cloudReferralCode = (CloudReferralCode) radinSubscriptionRepository$redeemReferralCode$1.L$10;
                        String str28 = (String) radinSubscriptionRepository$redeemReferralCode$1.L$5;
                        ResultKt.throwOnFailure(obj3);
                        str21 = str28;
                    }
                    if (Intrinsics.areEqual(cloudReferralCode.getGrantsRole(), "admin")) {
                        if (z3) {
                            str20 = "حساب مدیر اصلی با اشتراک نامحدود فعال شد!";
                        } else {
                            str20 = "Main Admin unlimited access activated!";
                        }
                    } else if (z3) {
                        str20 = "کد معرف با موفقیت اعمال شد!";
                    } else {
                        str20 = "Referral code redeemed successfully!";
                    }
                    Result.Companion companion6 = Result.INSTANCE;
                    return Result.m9345constructorimpl(str20);
                    DocumentSnapshot documentSnapshot4 = (DocumentSnapshot) obj;
                    if (!documentSnapshot4.exists()) {
                        Result.Companion companion7 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalArgumentException(z2 ? "کد معرف یافت نشد یا اشتباه است." : "Referral code not found or incorrect.")));
                    }
                    String str29 = str10;
                    CloudReferralCode cloudReferralCode3 = (CloudReferralCode) documentSnapshot4.toObject(CloudReferralCode.class);
                    if (cloudReferralCode3 == null) {
                        Result.Companion companion8 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException("Invalid referral record.")));
                    }
                    if (!cloudReferralCode3.getActive()) {
                        Result.Companion companion9 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException(z2 ? "این کد معرف غیرفعال شده است." : "This referral code is inactive.")));
                    }
                    if (cloudReferralCode3.getUsedCount() >= cloudReferralCode3.getMaxUses()) {
                        Result.Companion companion10 = Result.INSTANCE;
                        return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException(z2 ? "ظرفیت استفاده از این کد معرف تکمیل شده است." : "Referral code usage limit reached.")));
                    }
                    documentSnapshot = documentSnapshot4;
                    Task<DocumentSnapshot> task2 = documentReference.get(Source.SERVER);
                    Intrinsics.checkNotNullExpressionValue(task2, "get(...)");
                    radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                    radinSubscriptionRepository$redeemReferralCode$1.L$1 = str5;
                    radinSubscriptionRepository$redeemReferralCode$1.L$2 = str7;
                    radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str29);
                    radinSubscriptionRepository$redeemReferralCode$1.L$4 = str9;
                    radinSubscriptionRepository$redeemReferralCode$1.L$5 = str4;
                    radinSubscriptionRepository$redeemReferralCode$1.L$6 = str8;
                    radinSubscriptionRepository$redeemReferralCode$1.L$7 = documentReference2;
                    radinSubscriptionRepository$redeemReferralCode$1.L$8 = documentReference;
                    radinSubscriptionRepository$redeemReferralCode$1.L$9 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                    radinSubscriptionRepository$redeemReferralCode$1.L$10 = cloudReferralCode3;
                    radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z2;
                    radinSubscriptionRepository$redeemReferralCode$1.label = 2;
                    Object objAwait2 = TasksKt.await(task2, radinSubscriptionRepository$redeemReferralCode$1);
                    if (objAwait2 != coroutine_suspended) {
                        str11 = str29;
                        obj2 = objAwait2;
                        documentReference3 = documentReference2;
                        documentReference4 = documentReference;
                        str12 = str8;
                        cloudReferralCode = cloudReferralCode3;
                        documentSnapshot2 = (DocumentSnapshot) obj2;
                        if (documentSnapshot2.exists()) {
                            string = documentSnapshot2.getString("redeemedCodeHash");
                            if (string != null) {
                                Result.Companion companion11 = Result.INSTANCE;
                                if (z2) {
                                    str13 = "قبلاً برای این حساب یک کد معرف ثبت شده است.";
                                } else {
                                    str13 = "A referral code was already redeemed on this account.";
                                }
                                return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalStateException(str13)));
                            }
                        }
                        writeBatchBatch = this.db.batch();
                        Intrinsics.checkNotNullExpressionValue(writeBatchBatch, "batch(...)");
                        str14 = str11;
                        writeBatchBatch.update(documentReference3, MapsKt.mapOf(TuplesKt.to("usedCount", Boxing.boxLong(cloudReferralCode.getUsedCount() + 1)), TuplesKt.to("updatedAt", FieldValue.serverTimestamp())));
                        documentReference5 = documentReference3;
                        str15 = str5;
                        if (documentSnapshot2.exists()) {
                            path2 = documentReference4.getPath();
                            Intrinsics.checkNotNullExpressionValue(path2, "getPath(...)");
                            Pair[] pairArr2 = new Pair[5];
                            str19 = path2;
                            pairArr2[0] = TuplesKt.to("role", cloudReferralCode.getGrantsRole());
                            pairArr2[1] = TuplesKt.to("plan", cloudReferralCode.getGrantsPlan());
                            pairArr2[2] = TuplesKt.to("redeemedCodeHash", str9);
                            pairArr2[i2] = TuplesKt.to("lastServerSyncAt", FieldValue.serverTimestamp());
                            pairArr2[4] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                            writeBatchBatch.update(documentReference4, MapsKt.mapOf(pairArr2));
                            str18 = str19;
                            taskCommit = writeBatchBatch.commit();
                            Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                            radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                            radinSubscriptionRepository$redeemReferralCode$1.L$1 = SpillingKt.nullOutSpilledVariable(str15);
                            radinSubscriptionRepository$redeemReferralCode$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                            radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str14);
                            radinSubscriptionRepository$redeemReferralCode$1.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                            radinSubscriptionRepository$redeemReferralCode$1.L$5 = str18;
                            radinSubscriptionRepository$redeemReferralCode$1.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            radinSubscriptionRepository$redeemReferralCode$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReference5);
                            radinSubscriptionRepository$redeemReferralCode$1.L$8 = SpillingKt.nullOutSpilledVariable(documentReference4);
                            radinSubscriptionRepository$redeemReferralCode$1.L$9 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                            radinSubscriptionRepository$redeemReferralCode$1.L$10 = cloudReferralCode;
                            radinSubscriptionRepository$redeemReferralCode$1.L$11 = SpillingKt.nullOutSpilledVariable(documentSnapshot2);
                            radinSubscriptionRepository$redeemReferralCode$1.L$12 = SpillingKt.nullOutSpilledVariable(writeBatchBatch);
                            z3 = z2;
                            radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z3;
                            radinSubscriptionRepository$redeemReferralCode$1.label = i2;
                            str21 = str18;
                            if (TasksKt.await(taskCommit, radinSubscriptionRepository$redeemReferralCode$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        } else {
                            path = documentReference4.getPath();
                            Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                            mapCreateMapBuilder = MapsKt.createMapBuilder();
                            str16 = path;
                            mapCreateMapBuilder.put("userId", str12);
                            string2 = StringsKt.trim((CharSequence) str15).toString();
                            if (StringsKt.isBlank(string2)) {
                                string2 = "RADIN User";
                            }
                            mapCreateMapBuilder.put("displayName", StringsKt.take(string2, 100));
                            str17 = str7;
                            if (str17 != null) {
                                mapCreateMapBuilder.put("email", StringsKt.take(str7, 200));
                            }
                            mapCreateMapBuilder.put("role", cloudReferralCode.getGrantsRole());
                            mapCreateMapBuilder.put("plan", cloudReferralCode.getGrantsPlan());
                            FieldValue fieldValueServerTimestamp5 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp5, "serverTimestamp(...)");
                            mapCreateMapBuilder.put("trialStartedAt", fieldValueServerTimestamp5);
                            mapCreateMapBuilder.put("trialExtendedDays", Boxing.boxLong(0L));
                            mapCreateMapBuilder.put("model1Used", Boxing.boxLong(0L));
                            mapCreateMapBuilder.put("model2Used", Boxing.boxLong(0L));
                            mapCreateMapBuilder.put("totalMessagesUsed", Boxing.boxLong(0L));
                            mapCreateMapBuilder.put("totalApiErrors", Boxing.boxLong(0L));
                            mapCreateMapBuilder.put("redeemedCodeHash", str9);
                            FieldValue fieldValueServerTimestamp6 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp6, "serverTimestamp(...)");
                            mapCreateMapBuilder.put("lastServerSyncAt", fieldValueServerTimestamp6);
                            FieldValue fieldValueServerTimestamp7 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp7, "serverTimestamp(...)");
                            mapCreateMapBuilder.put("createdAt", fieldValueServerTimestamp7);
                            FieldValue fieldValueServerTimestamp8 = FieldValue.serverTimestamp();
                            Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp8, "serverTimestamp(...)");
                            mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp8);
                            writeBatchBatch.set(documentReference4, MapsKt.build(mapCreateMapBuilder));
                            str18 = str16;
                            taskCommit = writeBatchBatch.commit();
                            Intrinsics.checkNotNullExpressionValue(taskCommit, "commit(...)");
                            radinSubscriptionRepository$redeemReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str6);
                            radinSubscriptionRepository$redeemReferralCode$1.L$1 = SpillingKt.nullOutSpilledVariable(str15);
                            radinSubscriptionRepository$redeemReferralCode$1.L$2 = SpillingKt.nullOutSpilledVariable(str7);
                            radinSubscriptionRepository$redeemReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str14);
                            radinSubscriptionRepository$redeemReferralCode$1.L$4 = SpillingKt.nullOutSpilledVariable(str9);
                            radinSubscriptionRepository$redeemReferralCode$1.L$5 = str18;
                            radinSubscriptionRepository$redeemReferralCode$1.L$6 = SpillingKt.nullOutSpilledVariable(str12);
                            radinSubscriptionRepository$redeemReferralCode$1.L$7 = SpillingKt.nullOutSpilledVariable(documentReference5);
                            radinSubscriptionRepository$redeemReferralCode$1.L$8 = SpillingKt.nullOutSpilledVariable(documentReference4);
                            radinSubscriptionRepository$redeemReferralCode$1.L$9 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                            radinSubscriptionRepository$redeemReferralCode$1.L$10 = cloudReferralCode;
                            radinSubscriptionRepository$redeemReferralCode$1.L$11 = SpillingKt.nullOutSpilledVariable(documentSnapshot2);
                            radinSubscriptionRepository$redeemReferralCode$1.L$12 = SpillingKt.nullOutSpilledVariable(writeBatchBatch);
                            z3 = z2;
                            radinSubscriptionRepository$redeemReferralCode$1.Z$0 = z3;
                            radinSubscriptionRepository$redeemReferralCode$1.label = i2;
                            str21 = str18;
                            if (TasksKt.await(taskCommit, radinSubscriptionRepository$redeemReferralCode$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                        }
                        if (Intrinsics.areEqual(cloudReferralCode.getGrantsRole(), "admin")) {
                            if (z3) {
                                str20 = "حساب مدیر اصلی با اشتراک نامحدود فعال شد!";
                            } else {
                                str20 = "Main Admin unlimited access activated!";
                            }
                        } else if (z3) {
                            str20 = "کد معرف با موفقیت اعمال شد!";
                        } else {
                            str20 = "Referral code redeemed successfully!";
                        }
                        Result.Companion companion12 = Result.INSTANCE;
                        return Result.m9345constructorimpl(str20);
                    }
                    return coroutine_suspended;
                } catch (Exception e7) {
                    e = e7;
                }
            } catch (Exception e8) {
                e = e8;
                str21 = 3;
            }
        } catch (CancellationException e9) {
            throw e9;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: recordModelUsage-yxL6bBk, reason: not valid java name */
    public final Object m8664recordModelUsageyxL6bBk(int i, CloudSystemConfig cloudSystemConfig, long j, CloudSubscription cloudSubscription, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$recordModelUsage$1 radinSubscriptionRepository$recordModelUsage$1;
        String str;
        Date date;
        Date date2;
        if (continuation instanceof RadinSubscriptionRepository$recordModelUsage$1) {
            radinSubscriptionRepository$recordModelUsage$1 = (RadinSubscriptionRepository$recordModelUsage$1) continuation;
            if ((radinSubscriptionRepository$recordModelUsage$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$recordModelUsage$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$recordModelUsage$1 = new RadinSubscriptionRepository$recordModelUsage$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$recordModelUsage$1 = new RadinSubscriptionRepository$recordModelUsage$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$recordModelUsage$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i2 = radinSubscriptionRepository$recordModelUsage$1.label;
        try {
            if (i2 == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    String strRequireUserId = requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("subscriptions").document(strRequireUserId);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        long jCurrentTimeMillis = System.currentTimeMillis() + j;
                        Pair[] pairArr = new Pair[3];
                        try {
                            pairArr[0] = TuplesKt.to("totalMessagesUsed", Boxing.boxLong(cloudSubscription.getTotalMessagesUsed() + 1));
                            pairArr[1] = TuplesKt.to("lastServerSyncAt", FieldValue.serverTimestamp());
                            pairArr[2] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                            Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
                            if (!cloudSubscription.isUnlimited()) {
                                try {
                                    long jCoerceAtLeast = RangesKt.coerceAtLeast(cloudSystemConfig.getCooldownHours(), 1L) * DurationKt.MILLIS_IN_HOUR;
                                    if (i == 1) {
                                        Timestamp model1CooldownUntil = cloudSubscription.getModel1CooldownUntil();
                                        long model1Used = ((((model1CooldownUntil == null || (date2 = model1CooldownUntil.toDate()) == null) ? 0L : date2.getTime()) > jCurrentTimeMillis || cloudSubscription.getModel1CooldownUntil() == null) ? cloudSubscription.getModel1Used() : 0L) + 1;
                                        if (model1Used >= cloudSystemConfig.getModel1QuotaLimit()) {
                                            mapMutableMapOf.put("model1Used", Boxing.boxLong(0L));
                                            mapMutableMapOf.put("model1CooldownUntil", new Timestamp(new Date(jCoerceAtLeast + jCurrentTimeMillis)));
                                        } else {
                                            mapMutableMapOf.put("model1Used", Boxing.boxLong(model1Used));
                                        }
                                    } else {
                                        Timestamp model2CooldownUntil = cloudSubscription.getModel2CooldownUntil();
                                        long model2Used = ((((model2CooldownUntil == null || (date = model2CooldownUntil.toDate()) == null) ? 0L : date.getTime()) > jCurrentTimeMillis || cloudSubscription.getModel2CooldownUntil() == null) ? cloudSubscription.getModel2Used() : 0L) + 1;
                                        if (model2Used >= cloudSystemConfig.getModel2QuotaLimit()) {
                                            mapMutableMapOf.put("model2Used", Boxing.boxLong(0L));
                                            mapMutableMapOf.put("model2CooldownUntil", new Timestamp(new Date(jCoerceAtLeast + jCurrentTimeMillis)));
                                        } else {
                                            mapMutableMapOf.put("model2Used", Boxing.boxLong(model2Used));
                                        }
                                    }
                                } catch (Exception e) {
                                    e = e;
                                    str = path;
                                    Exception exc = e;
                                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.UPDATE, str);
                                    Result.Companion companion = Result.INSTANCE;
                                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                                }
                            }
                            Task<Void> taskUpdate = documentReferenceDocument.update(mapMutableMapOf);
                            Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                            radinSubscriptionRepository$recordModelUsage$1.L$0 = SpillingKt.nullOutSpilledVariable(cloudSystemConfig);
                            radinSubscriptionRepository$recordModelUsage$1.L$1 = SpillingKt.nullOutSpilledVariable(cloudSubscription);
                            path = path;
                            radinSubscriptionRepository$recordModelUsage$1.L$2 = path;
                            radinSubscriptionRepository$recordModelUsage$1.L$3 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                            radinSubscriptionRepository$recordModelUsage$1.L$4 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                            radinSubscriptionRepository$recordModelUsage$1.L$5 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
                            radinSubscriptionRepository$recordModelUsage$1.I$0 = i;
                            radinSubscriptionRepository$recordModelUsage$1.J$0 = j;
                            radinSubscriptionRepository$recordModelUsage$1.J$1 = jCurrentTimeMillis;
                            radinSubscriptionRepository$recordModelUsage$1.label = 1;
                            if (TasksKt.await(taskUpdate, radinSubscriptionRepository$recordModelUsage$1) == coroutine_suspended) {
                                return coroutine_suspended;
                            }
                            str = path;
                        } catch (Exception e2) {
                            e = e2;
                            path = path;
                            str = path;
                            Exception exc2 = e;
                            FirestoreErrorKt.handleFirestoreError(exc2, OperationType.UPDATE, str);
                            Result.Companion companion2 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                        }
                    } catch (Exception e3) {
                        e = e3;
                    }
                } catch (Exception e4) {
                    e = e4;
                    str = "subscriptions/unknown";
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = radinSubscriptionRepository$recordModelUsage$1.J$1;
                long j3 = radinSubscriptionRepository$recordModelUsage$1.J$0;
                int i3 = radinSubscriptionRepository$recordModelUsage$1.I$0;
                str = (String) radinSubscriptionRepository$recordModelUsage$1.L$2;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e5) {
                    e = e5;
                    Exception exc3 = e;
                    FirestoreErrorKt.handleFirestoreError(exc3, OperationType.UPDATE, str);
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc3));
                }
            }
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:54:0x01c7 A[Catch: Exception -> 0x005c, CancellationException -> 0x024d, TRY_ENTER, TRY_LEAVE, TryCatch #0 {Exception -> 0x005c, blocks: (B:13:0x0057, B:54:0x01c7), top: B:67:0x002c }] */
    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x023e, code lost:
    
        if (kotlinx.coroutines.tasks.TasksKt.await(r0, r4) == r5) goto L56;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object logServiceError(java.lang.String r22, java.lang.String r23, java.lang.String r24, java.lang.String r25, com.example.data.model.CloudSubscription r26, kotlin.coroutines.Continuation<? super kotlin.Unit> r27) throws org.json.JSONException {
        /*
            Method dump skipped, instruction units count: 594
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.data.remote.RadinSubscriptionRepository.logServiceError(java.lang.String, java.lang.String, java.lang.String, java.lang.String, com.example.data.model.CloudSubscription, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static /* synthetic */ Object logServiceError$default(RadinSubscriptionRepository radinSubscriptionRepository, String str, String str2, String str3, String str4, CloudSubscription cloudSubscription, Continuation continuation, int i, Object obj) {
        if ((i & 4) != 0) {
            str3 = "ERROR";
        }
        return radinSubscriptionRepository.logServiceError(str, str2, str3, (i & 8) != 0 ? null : str4, (i & 16) != 0 ? null : cloudSubscription, continuation);
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {370}, m = "invokeSuspend", n = {"$this$flow", "uid", "path"}, nl = {390}, s = {"L$0", "L$1", "L$2"}, v = 2)
    static final class C04991 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudPersonality>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        Object L$2;
        int label;

        C04991(Continuation<? super C04991> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04991 c04991 = RadinSubscriptionRepository.this.new C04991(continuation);
            c04991.L$0 = obj;
            return c04991;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudPersonality>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudPersonality>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudPersonality>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04991) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strRequireUserId = RadinSubscriptionRepository.this.requireUserId();
                String str = "users/" + strRequireUserId + "/custom_personalities";
                CollectionReference collectionReferenceCollection = RadinSubscriptionRepository.this.db.collection("users").document(strRequireUserId).collection("custom_personalities");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                this.L$2 = SpillingKt.nullOutSpilledVariable(str);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeUserCustomPersonalities$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(RadinSubscriptionRepository.this, strRequireUserId, str, null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {387}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {388}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudPersonality>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            final /* synthetic */ String $uid;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;
            final /* synthetic */ RadinSubscriptionRepository this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(RadinSubscriptionRepository radinSubscriptionRepository, String str, String str2, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.this$0 = radinSubscriptionRepository;
                this.$uid = str;
                this.$path = str2;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, this.$uid, this.$path, continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeUserCustomPersonalities$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    }
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<List<CloudPersonality>> observeUserCustomPersonalities() {
        return FlowKt.flow(new C04991(null));
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1", f = "RadinSubscriptionRepository.kt", i = {0, 0}, l = {395}, m = "invokeSuspend", n = {"$this$flow", "path"}, nl = {413}, s = {"L$0", "L$1"}, v = 2)
    static final class C04951 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudPersonality>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        Object L$1;
        int label;

        C04951(Continuation<? super C04951> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04951 c04951 = RadinSubscriptionRepository.this.new C04951(continuation);
            c04951.L$0 = obj;
            return c04951;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudPersonality>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudPersonality>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudPersonality>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04951) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RadinSubscriptionRepository.this.requireUserId();
                CollectionReference collectionReferenceCollection = RadinSubscriptionRepository.this.db.collection("personalities");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.L$1 = SpillingKt.nullOutSpilledVariable("personalities");
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeGlobalAdminPersonalities$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2("personalities", null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudPersonality;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {410}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {411}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudPersonality>>, Throwable, Continuation<? super Unit>, Object> {
            final /* synthetic */ String $path;
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass2(String str, Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
                this.$path = str;
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudPersonality>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.$path, continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeGlobalAdminPersonalities$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, this.$path);
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<List<CloudPersonality>> observeGlobalAdminPersonalities() {
        return FlowKt.flow(new C04951(null));
    }

    /* JADX WARN: Code duplicated, block: B:101:0x04a1  */
    /* JADX WARN: Code duplicated, block: B:105:0x0534  */
    /* JADX WARN: Code duplicated, block: B:45:0x0262  */
    /* JADX WARN: Code duplicated, block: B:48:0x027f A[Catch: Exception -> 0x0540, CancellationException -> 0x055a, TryCatch #0 {Exception -> 0x0540, blocks: (B:43:0x023d, B:46:0x0264, B:48:0x027f, B:49:0x0294, B:52:0x02ac, B:55:0x02c5, B:58:0x02de, B:64:0x030b, B:67:0x032c, B:70:0x034f, B:76:0x037c, B:79:0x038d, B:81:0x03a1, B:82:0x03aa, B:85:0x03b8, B:88:0x03db, B:91:0x03e7, B:93:0x03f7, B:95:0x0400, B:102:0x04a5), top: B:119:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:51:0x02aa  */
    /* JADX WARN: Code duplicated, block: B:54:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:57:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:60:0x0304  */
    /* JADX WARN: Code duplicated, block: B:61:0x0306  */
    /* JADX WARN: Code duplicated, block: B:63:0x0309  */
    /* JADX WARN: Code duplicated, block: B:66:0x032a  */
    /* JADX WARN: Code duplicated, block: B:69:0x034d  */
    /* JADX WARN: Code duplicated, block: B:72:0x0375  */
    /* JADX WARN: Code duplicated, block: B:73:0x0377  */
    /* JADX WARN: Code duplicated, block: B:75:0x037a  */
    /* JADX WARN: Code duplicated, block: B:78:0x038b  */
    /* JADX WARN: Code duplicated, block: B:7:0x0024  */
    /* JADX WARN: Code duplicated, block: B:81:0x03a1 A[Catch: Exception -> 0x0540, CancellationException -> 0x055a, TryCatch #0 {Exception -> 0x0540, blocks: (B:43:0x023d, B:46:0x0264, B:48:0x027f, B:49:0x0294, B:52:0x02ac, B:55:0x02c5, B:58:0x02de, B:64:0x030b, B:67:0x032c, B:70:0x034f, B:76:0x037c, B:79:0x038d, B:81:0x03a1, B:82:0x03aa, B:85:0x03b8, B:88:0x03db, B:91:0x03e7, B:93:0x03f7, B:95:0x0400, B:102:0x04a5), top: B:119:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:84:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:88:0x03db A[Catch: Exception -> 0x0540, CancellationException -> 0x055a, TRY_ENTER, TryCatch #0 {Exception -> 0x0540, blocks: (B:43:0x023d, B:46:0x0264, B:48:0x027f, B:49:0x0294, B:52:0x02ac, B:55:0x02c5, B:58:0x02de, B:64:0x030b, B:67:0x032c, B:70:0x034f, B:76:0x037c, B:79:0x038d, B:81:0x03a1, B:82:0x03aa, B:85:0x03b8, B:88:0x03db, B:91:0x03e7, B:93:0x03f7, B:95:0x0400, B:102:0x04a5), top: B:119:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:90:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:93:0x03f7 A[Catch: Exception -> 0x0540, CancellationException -> 0x055a, TryCatch #0 {Exception -> 0x0540, blocks: (B:43:0x023d, B:46:0x0264, B:48:0x027f, B:49:0x0294, B:52:0x02ac, B:55:0x02c5, B:58:0x02de, B:64:0x030b, B:67:0x032c, B:70:0x034f, B:76:0x037c, B:79:0x038d, B:81:0x03a1, B:82:0x03aa, B:85:0x03b8, B:88:0x03db, B:91:0x03e7, B:93:0x03f7, B:95:0x0400, B:102:0x04a5), top: B:119:0x023d }] */
    /* JADX WARN: Code duplicated, block: B:94:0x03ff  */
    /* JADX WARN: Code duplicated, block: B:98:0x049c  */
    /* JADX INFO: renamed from: upsertPersonalityDoc-Y5yfBNE, reason: not valid java name */
    public final Object m8666upsertPersonalityDocY5yfBNE(String str, boolean z, String str2, String str3, String str4, String str5, String str6, String str7, int i, String str8, String str9, String str10, String str11, String str12, String str13, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$upsertPersonalityDoc$1 radinSubscriptionRepository$upsertPersonalityDoc$1;
        DocumentReference documentReferenceDocument;
        String str14;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        boolean z2;
        Object obj;
        String str22;
        String str23;
        DocumentReference documentReference;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        int i2;
        DocumentSnapshot documentSnapshot;
        String str29;
        Map mapCreateMapBuilder;
        String str30;
        String string;
        String str31;
        String str32;
        String string2;
        String str33;
        String str34;
        String str35;
        String str36;
        String string3;
        String str37;
        String str38;
        String str39;
        Map mapBuild;
        Timestamp timestamp;
        String string4;
        Object objServerTimestamp;
        String str40 = str;
        if (continuation instanceof RadinSubscriptionRepository$upsertPersonalityDoc$1) {
            radinSubscriptionRepository$upsertPersonalityDoc$1 = (RadinSubscriptionRepository$upsertPersonalityDoc$1) continuation;
            if ((radinSubscriptionRepository$upsertPersonalityDoc$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$upsertPersonalityDoc$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$upsertPersonalityDoc$1 = new RadinSubscriptionRepository$upsertPersonalityDoc$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$upsertPersonalityDoc$1 = new RadinSubscriptionRepository$upsertPersonalityDoc$1(this, continuation);
        }
        Object objAwait = radinSubscriptionRepository$upsertPersonalityDoc$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i3 = radinSubscriptionRepository$upsertPersonalityDoc$1.label;
        try {
            try {
                if (i3 == 0) {
                    ResultKt.throwOnFailure(objAwait);
                    String string5 = (z ? new StringBuilder("personalities/") : new StringBuilder("users/unknown/custom_personalities/")).append(str40).toString();
                    try {
                        String strRequireUserId = requireUserId();
                        FirebaseFirestore firebaseFirestore = this.db;
                        if (z) {
                            documentReferenceDocument = firebaseFirestore.collection("personalities").document(str40);
                        } else {
                            documentReferenceDocument = firebaseFirestore.collection("users").document(strRequireUserId).collection("custom_personalities").document(str40);
                        }
                        Intrinsics.checkNotNull(documentReferenceDocument);
                        String path = documentReferenceDocument.getPath();
                        Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                        try {
                            Task<DocumentSnapshot> task = documentReferenceDocument.get();
                            Intrinsics.checkNotNullExpressionValue(task, "get(...)");
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str40);
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$1 = str2;
                            str14 = str3;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$2 = str14;
                            str15 = str4;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$3 = str15;
                            str16 = str5;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$4 = str16;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$5 = str6;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$6 = str7;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$7 = str8;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$8 = str9;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$9 = str10;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$10 = str11;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$11 = str12;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$12 = str13;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$13 = path;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$14 = strRequireUserId;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.L$15 = documentReferenceDocument;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0 = z;
                            DocumentReference documentReference2 = documentReferenceDocument;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.I$0 = i;
                            radinSubscriptionRepository$upsertPersonalityDoc$1.label = 1;
                            Object objAwait2 = TasksKt.await(task, radinSubscriptionRepository$upsertPersonalityDoc$1);
                            if (objAwait2 != coroutine_suspended) {
                                str17 = str8;
                                str18 = str9;
                                str19 = str10;
                                str20 = str11;
                                str21 = str13;
                                z2 = z;
                                obj = objAwait2;
                                str22 = path;
                                str23 = str2;
                                documentReference = documentReference2;
                                str24 = str;
                                str25 = str6;
                                str26 = str7;
                                str27 = str12;
                                str28 = strRequireUserId;
                                i2 = i;
                                documentSnapshot = (DocumentSnapshot) obj;
                                str29 = str14;
                                mapCreateMapBuilder = MapsKt.createMapBuilder();
                                mapCreateMapBuilder.put("userId", str28);
                                str30 = str28;
                                string = StringsKt.trim((CharSequence) str23).toString();
                                if (StringsKt.isBlank(string)) {
                                    string = "Custom AI";
                                }
                                str31 = str15;
                                str32 = str16;
                                mapCreateMapBuilder.put("name", StringsKt.take(string, 80));
                                if (!StringsKt.isBlank(str29)) {
                                    mapCreateMapBuilder.put("nameFa", StringsKt.take(StringsKt.trim((CharSequence) str29).toString(), 80));
                                }
                                string2 = StringsKt.trim((CharSequence) str31).toString();
                                if (StringsKt.isBlank(string2)) {
                                    string2 = "Custom RADIN personality";
                                }
                                mapCreateMapBuilder.put("shortDesc", StringsKt.take(string2, 240));
                                str33 = str32;
                                if (StringsKt.isBlank(str33)) {
                                    str33 = "CUSTOM";
                                }
                                mapCreateMapBuilder.put("category", StringsKt.take(str33, 40));
                                str34 = str25;
                                if (StringsKt.isBlank(str34)) {
                                    str34 = "friendly";
                                }
                                mapCreateMapBuilder.put("tone", StringsKt.take(str34, 40));
                                if (CollectionsKt.listOf((Object[]) new String[]{"short", r6, "detailed"}).contains(str26)) {
                                    str35 = str26;
                                } else {
                                    str35 = null;
                                }
                                if (str35 == null) {
                                    str35 = "balanced";
                                }
                                mapCreateMapBuilder.put("responseLength", str35);
                                mapCreateMapBuilder.put("formality", Boxing.boxLong(RangesKt.coerceIn(i2, 1, 5)));
                                str36 = str17;
                                if (StringsKt.isBlank(str36)) {
                                    str36 = "structured";
                                }
                                mapCreateMapBuilder.put("writingStyle", StringsKt.take(str36, 80));
                                string3 = StringsKt.trim((CharSequence) str18).toString();
                                if (StringsKt.isBlank(string3)) {
                                    string3 = "Be helpful and clear.";
                                }
                                mapCreateMapBuilder.put("systemPrompt", StringsKt.take(string3, 4000));
                                if (CollectionsKt.listOf((Object[]) new String[]{r5, "fa", "en"}).contains(str19)) {
                                    str37 = str19;
                                } else {
                                    str37 = null;
                                }
                                if (str37 == null) {
                                    str37 = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                                }
                                mapCreateMapBuilder.put("languagePref", str37);
                                str38 = str20;
                                if (StringsKt.isBlank(str38)) {
                                    str38 = "#00D4FF";
                                }
                                mapCreateMapBuilder.put("colorHex", StringsKt.take(str38, 16));
                                if (!StringsKt.isBlank(str27)) {
                                    mapCreateMapBuilder.put("secondaryColorHex", StringsKt.take(str27, 16));
                                }
                                str39 = str21;
                                if (StringsKt.isBlank(str39)) {
                                    str39 = "sparkles";
                                }
                                mapCreateMapBuilder.put("iconKey", StringsKt.take(str39, 40));
                                FieldValue fieldValueServerTimestamp = FieldValue.serverTimestamp();
                                Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp, "serverTimestamp(...)");
                                mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp);
                                mapBuild = MapsKt.build(mapCreateMapBuilder);
                                if (documentSnapshot.exists()) {
                                    timestamp = documentSnapshot.getTimestamp("createdAt");
                                    string4 = documentSnapshot.getString("userId");
                                    if (string4 == null) {
                                        string4 = str30;
                                    }
                                    String str41 = str19;
                                    String str42 = str27;
                                    Pair[] pairArr = new Pair[2];
                                    pairArr[0] = TuplesKt.to("userId", string4);
                                    if (timestamp == null) {
                                        objServerTimestamp = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(objServerTimestamp, "serverTimestamp(...)");
                                    } else {
                                        objServerTimestamp = timestamp;
                                    }
                                    pairArr[1] = TuplesKt.to("createdAt", objServerTimestamp);
                                    Task<Void> taskUpdate = documentReference.update(MapsKt.plus(mapBuild, MapsKt.mapOf(pairArr)));
                                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str24);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$1 = SpillingKt.nullOutSpilledVariable(str23);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$2 = SpillingKt.nullOutSpilledVariable(str29);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$3 = SpillingKt.nullOutSpilledVariable(str31);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$4 = SpillingKt.nullOutSpilledVariable(str32);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$5 = SpillingKt.nullOutSpilledVariable(str25);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$6 = SpillingKt.nullOutSpilledVariable(str26);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$7 = SpillingKt.nullOutSpilledVariable(str17);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$8 = SpillingKt.nullOutSpilledVariable(str18);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$9 = SpillingKt.nullOutSpilledVariable(str41);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$10 = SpillingKt.nullOutSpilledVariable(str20);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$11 = SpillingKt.nullOutSpilledVariable(str42);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$12 = SpillingKt.nullOutSpilledVariable(str21);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$13 = str22;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$14 = SpillingKt.nullOutSpilledVariable(str30);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$15 = SpillingKt.nullOutSpilledVariable(documentReference);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$16 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$17 = SpillingKt.nullOutSpilledVariable(mapBuild);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$18 = SpillingKt.nullOutSpilledVariable(timestamp);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$19 = SpillingKt.nullOutSpilledVariable(string4);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0 = z2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.I$0 = i2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.label = 2;
                                    objAwait = TasksKt.await(taskUpdate, radinSubscriptionRepository$upsertPersonalityDoc$1);
                                    if (objAwait != coroutine_suspended) {
                                        str40 = str22;
                                    }
                                } else {
                                    String str43 = str19;
                                    String str44 = str27;
                                    Task<Void> task2 = documentReference.set(MapsKt.plus(mapBuild, MapsKt.mapOf(TuplesKt.to("createdAt", FieldValue.serverTimestamp()))));
                                    Intrinsics.checkNotNullExpressionValue(task2, "set(...)");
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str24);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$1 = SpillingKt.nullOutSpilledVariable(str23);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$2 = SpillingKt.nullOutSpilledVariable(str29);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$3 = SpillingKt.nullOutSpilledVariable(str31);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$4 = SpillingKt.nullOutSpilledVariable(str32);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$5 = SpillingKt.nullOutSpilledVariable(str25);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$6 = SpillingKt.nullOutSpilledVariable(str26);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$7 = SpillingKt.nullOutSpilledVariable(str17);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$8 = SpillingKt.nullOutSpilledVariable(str18);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$9 = SpillingKt.nullOutSpilledVariable(str43);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$10 = SpillingKt.nullOutSpilledVariable(str20);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$11 = SpillingKt.nullOutSpilledVariable(str44);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$12 = SpillingKt.nullOutSpilledVariable(str21);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$13 = str22;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$14 = SpillingKt.nullOutSpilledVariable(str30);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$15 = SpillingKt.nullOutSpilledVariable(documentReference);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$16 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$17 = SpillingKt.nullOutSpilledVariable(mapBuild);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0 = z2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.I$0 = i2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.label = 3;
                                    objAwait = TasksKt.await(task2, radinSubscriptionRepository$upsertPersonalityDoc$1);
                                    if (objAwait != coroutine_suspended) {
                                        str40 = str22;
                                    }
                                }
                            }
                            return coroutine_suspended;
                        } catch (Exception e) {
                            e = e;
                            str40 = path;
                            Exception exc = e;
                            FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str40);
                            Result.Companion companion = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                        }
                    } catch (Exception e2) {
                        e = e2;
                        str40 = string5;
                    }
                } else {
                    if (i3 == 1) {
                        int i4 = radinSubscriptionRepository$upsertPersonalityDoc$1.I$0;
                        z2 = radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0;
                        DocumentReference documentReference3 = (DocumentReference) radinSubscriptionRepository$upsertPersonalityDoc$1.L$15;
                        String str45 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$14;
                        String str46 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$13;
                        String str47 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$12;
                        String str48 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$11;
                        String str49 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$10;
                        String str50 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$9;
                        String str51 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$8;
                        str17 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$7;
                        String str52 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$6;
                        String str53 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$5;
                        String str54 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$4;
                        String str55 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$3;
                        String str56 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$2;
                        String str57 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$1;
                        String str58 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$0;
                        try {
                            ResultKt.throwOnFailure(objAwait);
                            str18 = str51;
                            str25 = str53;
                            obj = objAwait;
                            str20 = str49;
                            str22 = str46;
                            str21 = str47;
                            str26 = str52;
                            str16 = str54;
                            str15 = str55;
                            str23 = str57;
                            documentReference = documentReference3;
                            str28 = str45;
                            str27 = str48;
                            i2 = i4;
                            str24 = str58;
                            str19 = str50;
                            str14 = str56;
                            try {
                                documentSnapshot = (DocumentSnapshot) obj;
                                str29 = str14;
                                mapCreateMapBuilder = MapsKt.createMapBuilder();
                                mapCreateMapBuilder.put("userId", str28);
                                str30 = str28;
                                string = StringsKt.trim((CharSequence) str23).toString();
                                if (StringsKt.isBlank(string)) {
                                    string = "Custom AI";
                                }
                                str31 = str15;
                                str32 = str16;
                                mapCreateMapBuilder.put("name", StringsKt.take(string, 80));
                                if (!StringsKt.isBlank(str29)) {
                                    mapCreateMapBuilder.put("nameFa", StringsKt.take(StringsKt.trim((CharSequence) str29).toString(), 80));
                                }
                                string2 = StringsKt.trim((CharSequence) str31).toString();
                                if (StringsKt.isBlank(string2)) {
                                    string2 = "Custom RADIN personality";
                                }
                                mapCreateMapBuilder.put("shortDesc", StringsKt.take(string2, 240));
                                str33 = str32;
                                if (StringsKt.isBlank(str33)) {
                                    str33 = "CUSTOM";
                                }
                                mapCreateMapBuilder.put("category", StringsKt.take(str33, 40));
                                str34 = str25;
                                if (StringsKt.isBlank(str34)) {
                                    str34 = "friendly";
                                }
                                mapCreateMapBuilder.put("tone", StringsKt.take(str34, 40));
                                if (CollectionsKt.listOf((Object[]) new String[]{"short", r6, "detailed"}).contains(str26)) {
                                    str35 = str26;
                                } else {
                                    str35 = null;
                                }
                                if (str35 == null) {
                                    str35 = "balanced";
                                }
                                mapCreateMapBuilder.put("responseLength", str35);
                                mapCreateMapBuilder.put("formality", Boxing.boxLong(RangesKt.coerceIn(i2, 1, 5)));
                                str36 = str17;
                                if (StringsKt.isBlank(str36)) {
                                    str36 = "structured";
                                }
                                mapCreateMapBuilder.put("writingStyle", StringsKt.take(str36, 80));
                                string3 = StringsKt.trim((CharSequence) str18).toString();
                                if (StringsKt.isBlank(string3)) {
                                    string3 = "Be helpful and clear.";
                                }
                                mapCreateMapBuilder.put("systemPrompt", StringsKt.take(string3, 4000));
                                if (CollectionsKt.listOf((Object[]) new String[]{r5, "fa", "en"}).contains(str19)) {
                                    str37 = str19;
                                } else {
                                    str37 = null;
                                }
                                if (str37 == null) {
                                    str37 = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                                }
                                mapCreateMapBuilder.put("languagePref", str37);
                                str38 = str20;
                                if (StringsKt.isBlank(str38)) {
                                    str38 = "#00D4FF";
                                }
                                mapCreateMapBuilder.put("colorHex", StringsKt.take(str38, 16));
                                if (!StringsKt.isBlank(str27)) {
                                    mapCreateMapBuilder.put("secondaryColorHex", StringsKt.take(str27, 16));
                                }
                                str39 = str21;
                                if (StringsKt.isBlank(str39)) {
                                    str39 = "sparkles";
                                }
                                mapCreateMapBuilder.put("iconKey", StringsKt.take(str39, 40));
                                FieldValue fieldValueServerTimestamp2 = FieldValue.serverTimestamp();
                                Intrinsics.checkNotNullExpressionValue(fieldValueServerTimestamp2, "serverTimestamp(...)");
                                mapCreateMapBuilder.put("updatedAt", fieldValueServerTimestamp2);
                                mapBuild = MapsKt.build(mapCreateMapBuilder);
                                if (documentSnapshot.exists()) {
                                    timestamp = documentSnapshot.getTimestamp("createdAt");
                                    string4 = documentSnapshot.getString("userId");
                                    if (string4 == null) {
                                        string4 = str30;
                                    }
                                    String str410 = str19;
                                    String str411 = str27;
                                    Pair[] pairArr2 = new Pair[2];
                                    pairArr2[0] = TuplesKt.to("userId", string4);
                                    if (timestamp == null) {
                                        objServerTimestamp = FieldValue.serverTimestamp();
                                        Intrinsics.checkNotNullExpressionValue(objServerTimestamp, "serverTimestamp(...)");
                                    } else {
                                        objServerTimestamp = timestamp;
                                    }
                                    pairArr2[1] = TuplesKt.to("createdAt", objServerTimestamp);
                                    Task<Void> taskUpdate2 = documentReference.update(MapsKt.plus(mapBuild, MapsKt.mapOf(pairArr2)));
                                    Intrinsics.checkNotNullExpressionValue(taskUpdate2, "update(...)");
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str24);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$1 = SpillingKt.nullOutSpilledVariable(str23);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$2 = SpillingKt.nullOutSpilledVariable(str29);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$3 = SpillingKt.nullOutSpilledVariable(str31);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$4 = SpillingKt.nullOutSpilledVariable(str32);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$5 = SpillingKt.nullOutSpilledVariable(str25);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$6 = SpillingKt.nullOutSpilledVariable(str26);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$7 = SpillingKt.nullOutSpilledVariable(str17);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$8 = SpillingKt.nullOutSpilledVariable(str18);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$9 = SpillingKt.nullOutSpilledVariable(str410);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$10 = SpillingKt.nullOutSpilledVariable(str20);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$11 = SpillingKt.nullOutSpilledVariable(str411);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$12 = SpillingKt.nullOutSpilledVariable(str21);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$13 = str22;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$14 = SpillingKt.nullOutSpilledVariable(str30);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$15 = SpillingKt.nullOutSpilledVariable(documentReference);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$16 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$17 = SpillingKt.nullOutSpilledVariable(mapBuild);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$18 = SpillingKt.nullOutSpilledVariable(timestamp);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$19 = SpillingKt.nullOutSpilledVariable(string4);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0 = z2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.I$0 = i2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.label = 2;
                                    objAwait = TasksKt.await(taskUpdate2, radinSubscriptionRepository$upsertPersonalityDoc$1);
                                    if (objAwait != coroutine_suspended) {
                                        str40 = str22;
                                    }
                                } else {
                                    String str412 = str19;
                                    String str413 = str27;
                                    Task<Void> task3 = documentReference.set(MapsKt.plus(mapBuild, MapsKt.mapOf(TuplesKt.to("createdAt", FieldValue.serverTimestamp()))));
                                    Intrinsics.checkNotNullExpressionValue(task3, "set(...)");
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str24);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$1 = SpillingKt.nullOutSpilledVariable(str23);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$2 = SpillingKt.nullOutSpilledVariable(str29);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$3 = SpillingKt.nullOutSpilledVariable(str31);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$4 = SpillingKt.nullOutSpilledVariable(str32);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$5 = SpillingKt.nullOutSpilledVariable(str25);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$6 = SpillingKt.nullOutSpilledVariable(str26);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$7 = SpillingKt.nullOutSpilledVariable(str17);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$8 = SpillingKt.nullOutSpilledVariable(str18);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$9 = SpillingKt.nullOutSpilledVariable(str412);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$10 = SpillingKt.nullOutSpilledVariable(str20);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$11 = SpillingKt.nullOutSpilledVariable(str413);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$12 = SpillingKt.nullOutSpilledVariable(str21);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$13 = str22;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$14 = SpillingKt.nullOutSpilledVariable(str30);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$15 = SpillingKt.nullOutSpilledVariable(documentReference);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$16 = SpillingKt.nullOutSpilledVariable(documentSnapshot);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.L$17 = SpillingKt.nullOutSpilledVariable(mapBuild);
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0 = z2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.I$0 = i2;
                                    radinSubscriptionRepository$upsertPersonalityDoc$1.label = 3;
                                    objAwait = TasksKt.await(task3, radinSubscriptionRepository$upsertPersonalityDoc$1);
                                    if (objAwait != coroutine_suspended) {
                                        str40 = str22;
                                    }
                                }
                                return coroutine_suspended;
                            } catch (Exception e3) {
                                e = e3;
                                str40 = str22;
                                Exception exc2 = e;
                                FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str40);
                                Result.Companion companion2 = Result.INSTANCE;
                                return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                            }
                        } catch (Exception e4) {
                            e = e4;
                            str40 = str46;
                            Exception exc3 = e;
                            FirestoreErrorKt.handleFirestoreError(exc3, OperationType.WRITE, str40);
                            Result.Companion companion3 = Result.INSTANCE;
                            return Result.m9345constructorimpl(ResultKt.createFailure(exc3));
                        }
                    }
                    if (i3 == 2) {
                        int i5 = radinSubscriptionRepository$upsertPersonalityDoc$1.I$0;
                        boolean z3 = radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0;
                        str40 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$13;
                        ResultKt.throwOnFailure(objAwait);
                    } else {
                        if (i3 != 3) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        int i6 = radinSubscriptionRepository$upsertPersonalityDoc$1.I$0;
                        boolean z4 = radinSubscriptionRepository$upsertPersonalityDoc$1.Z$0;
                        str40 = (String) radinSubscriptionRepository$upsertPersonalityDoc$1.L$13;
                        ResultKt.throwOnFailure(objAwait);
                    }
                }
                Result.Companion companion4 = Result.INSTANCE;
                return Result.m9345constructorimpl(Unit.INSTANCE);
            } catch (Exception e5) {
                e = e5;
            }
        } catch (CancellationException e6) {
            throw e6;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: deletePersonalityDoc-0E7RQCE, reason: not valid java name */
    public final Object m8662deletePersonalityDoc0E7RQCE(String str, boolean z, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$deletePersonalityDoc$1 radinSubscriptionRepository$deletePersonalityDoc$1;
        String str2;
        DocumentReference documentReferenceDocument;
        if (continuation instanceof RadinSubscriptionRepository$deletePersonalityDoc$1) {
            radinSubscriptionRepository$deletePersonalityDoc$1 = (RadinSubscriptionRepository$deletePersonalityDoc$1) continuation;
            if ((radinSubscriptionRepository$deletePersonalityDoc$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$deletePersonalityDoc$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$deletePersonalityDoc$1 = new RadinSubscriptionRepository$deletePersonalityDoc$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$deletePersonalityDoc$1 = new RadinSubscriptionRepository$deletePersonalityDoc$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$deletePersonalityDoc$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$deletePersonalityDoc$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String string = (z ? new StringBuilder("personalities/") : new StringBuilder("users/unknown/custom_personalities/")).append(str).toString();
                try {
                    String strRequireUserId = requireUserId();
                    FirebaseFirestore firebaseFirestore = this.db;
                    if (z) {
                        documentReferenceDocument = firebaseFirestore.collection("personalities").document(str);
                    } else {
                        documentReferenceDocument = firebaseFirestore.collection("users").document(strRequireUserId).collection("custom_personalities").document(str);
                    }
                    Intrinsics.checkNotNull(documentReferenceDocument);
                    String path = documentReferenceDocument.getPath();
                    Intrinsics.checkNotNullExpressionValue(path, "getPath(...)");
                    try {
                        Task<Void> taskDelete = documentReferenceDocument.delete();
                        Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                        radinSubscriptionRepository$deletePersonalityDoc$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                        radinSubscriptionRepository$deletePersonalityDoc$1.L$1 = path;
                        radinSubscriptionRepository$deletePersonalityDoc$1.L$2 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                        radinSubscriptionRepository$deletePersonalityDoc$1.L$3 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                        radinSubscriptionRepository$deletePersonalityDoc$1.Z$0 = z;
                        radinSubscriptionRepository$deletePersonalityDoc$1.label = 1;
                        if (TasksKt.await(taskDelete, radinSubscriptionRepository$deletePersonalityDoc$1) == coroutine_suspended) {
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
                    str2 = string;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = radinSubscriptionRepository$deletePersonalityDoc$1.Z$0;
                str2 = (String) radinSubscriptionRepository$deletePersonalityDoc$1.L$1;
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

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudSubscription;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1", f = "RadinSubscriptionRepository.kt", i = {0}, l = {498}, m = "invokeSuspend", n = {"$this$flow"}, nl = {516}, s = {"L$0"}, v = 2)
    static final class C04941 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudSubscription>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C04941(Continuation<? super C04941> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04941 c04941 = RadinSubscriptionRepository.this.new C04941(continuation);
            c04941.L$0 = obj;
            return c04941;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudSubscription>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudSubscription>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudSubscription>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04941) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RadinSubscriptionRepository.this.requireUserId();
                CollectionReference collectionReferenceCollection = RadinSubscriptionRepository.this.db.collection("subscriptions");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*\u0016\u0012\u0012\u0012\u0010\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u00030\u00022\u0006\u0010\u0006\u001a\u00020\u0007H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudSubscription;", "kotlin.jvm.PlatformType", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {InputDeviceCompat.SOURCE_DPAD}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {514}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<? extends CloudSubscription>>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudSubscription>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                return invoke2((FlowCollector<? super List<CloudSubscription>>) flowCollector, th, continuation);
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final Object invoke2(FlowCollector<? super List<CloudSubscription>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeAllSubscriptionsForAdmin$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, "subscriptions");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<List<CloudSubscription>> observeAllSubscriptionsForAdmin() {
        return FlowKt.flow(new C04941(null));
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudReferralCode;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1", f = "RadinSubscriptionRepository.kt", i = {0}, l = {520}, m = "invokeSuspend", n = {"$this$flow"}, nl = {538}, s = {"L$0"}, v = 2)
    static final class C04931 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudReferralCode>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C04931(Continuation<? super C04931> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04931 c04931 = RadinSubscriptionRepository.this.new C04931(continuation);
            c04931.L$0 = obj;
            return c04931;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudReferralCode>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudReferralCode>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudReferralCode>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04931) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RadinSubscriptionRepository.this.requireUserId();
                CollectionReference collectionReferenceCollection = RadinSubscriptionRepository.this.db.collection("referral_codes");
                Intrinsics.checkNotNullExpressionValue(collectionReferenceCollection, "collection(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(collectionReferenceCollection, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudReferralCode;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {535}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {536}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudReferralCode>>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudReferralCode>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeAllReferralCodesForAdmin$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, "referral_codes");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<List<CloudReferralCode>> observeAllReferralCodesForAdmin() {
        return FlowKt.flow(new C04931(null));
    }

    /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
    @Metadata(d1 = {"\u0000\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudServiceLog;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1", f = "RadinSubscriptionRepository.kt", i = {0}, l = {542}, m = "invokeSuspend", n = {"$this$flow"}, nl = {562}, s = {"L$0"}, v = 2)
    static final class C04971 extends SuspendLambda implements Function2<FlowCollector<? super List<? extends CloudServiceLog>>, Continuation<? super Unit>, Object> {
        private /* synthetic */ Object L$0;
        int label;

        C04971(Continuation<? super C04971> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04971 c04971 = RadinSubscriptionRepository.this.new C04971(continuation);
            c04971.L$0 = obj;
            return c04971;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Object invoke(FlowCollector<? super List<? extends CloudServiceLog>> flowCollector, Continuation<? super Unit> continuation) {
            return invoke2((FlowCollector<? super List<CloudServiceLog>>) flowCollector, continuation);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final Object invoke2(FlowCollector<? super List<CloudServiceLog>> flowCollector, Continuation<? super Unit> continuation) {
            return ((C04971) create(flowCollector, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            FlowCollector flowCollector = (FlowCollector) this.L$0;
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                RadinSubscriptionRepository.this.requireUserId();
                Query queryLimit = RadinSubscriptionRepository.this.db.collection("service_logs").orderBy("createdAt", Query.Direction.DESCENDING).limit(100L);
                Intrinsics.checkNotNullExpressionValue(queryLimit, "limit(...)");
                this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                this.label = 1;
                if (FlowKt.emitAll(flowCollector, FlowKt.m10944catch(new RadinSubscriptionRepository$observeServiceLogsForAdmin$1$invokeSuspend$$inlined$map$1(FirestoreKt.snapshots$default(queryLimit, (MetadataChanges) null, 1, (Object) null)), new AnonymousClass2(null)), this) == coroutine_suspended) {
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

        /* JADX INFO: renamed from: com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1$2, reason: invalid class name */
        /* JADX INFO: compiled from: RadinSubscriptionRepository.kt */
        @Metadata(d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u0003\u0010\u0000\u001a\u00020\u0001*4\u00120\u0012.\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u0004 \u0005*\u0015\u0012\f\u0012\n \u0005*\u0004\u0018\u00010\u00040\u00040\u0007¢\u0006\u0002\b\u00060\u0003¢\u0006\u0002\b\u00060\u00022\u0006\u0010\b\u001a\u00020\tH\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lcom/example/data/model/CloudServiceLog;", "kotlin.jvm.PlatformType", "Lkotlin/jvm/internal/EnhancedNullability;", "", "error", ""}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1$2", f = "RadinSubscriptionRepository.kt", i = {0, 0, 0}, l = {559}, m = "invokeSuspend", n = {"$this$catch", "error", "fe"}, nl = {560}, s = {"L$0", "L$1", "L$2"}, v = 2)
        static final class AnonymousClass2 extends SuspendLambda implements Function3<FlowCollector<? super List<CloudServiceLog>>, Throwable, Continuation<? super Unit>, Object> {
            private /* synthetic */ Object L$0;
            /* synthetic */ Object L$1;
            Object L$2;
            int label;

            AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
                super(3, continuation);
            }

            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(FlowCollector<? super List<CloudServiceLog>> flowCollector, Throwable th, Continuation<? super Unit> continuation) {
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
                anonymousClass2.L$0 = flowCollector;
                anonymousClass2.L$1 = th;
                return anonymousClass2.invokeSuspend(Unit.INSTANCE);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) throws Throwable {
                FlowCollector flowCollector = (FlowCollector) this.L$0;
                Throwable th = (Throwable) this.L$1;
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                if (i == 0) {
                    ResultKt.throwOnFailure(obj);
                    Sequence sequenceFilter = SequencesKt.filter(SequencesKt.generateSequence(th, (Function1<? super Throwable, ? extends Throwable>) new Function1() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1$2$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ((Throwable) obj2).getCause();
                        }
                    }), new Function1<Object, Boolean>() { // from class: com.example.data.remote.RadinSubscriptionRepository$observeServiceLogsForAdmin$1$2$invokeSuspend$$inlined$filterIsInstance$1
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
                    FirestoreErrorKt.handleFirestoreError(firebaseFirestoreException != null ? firebaseFirestoreException : th, OperationType.LIST, "service_logs");
                    this.L$0 = SpillingKt.nullOutSpilledVariable(flowCollector);
                    this.L$1 = SpillingKt.nullOutSpilledVariable(th);
                    this.L$2 = SpillingKt.nullOutSpilledVariable(firebaseFirestoreException);
                    this.label = 1;
                    if (flowCollector.emit(CollectionsKt.emptyList(), this) == coroutine_suspended) {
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
        }
    }

    public final Flow<List<CloudServiceLog>> observeServiceLogsForAdmin() {
        return FlowKt.flow(new C04971(null));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0020  */
    /* JADX INFO: renamed from: adminUpdateSubscription-hUnOzRk, reason: not valid java name */
    public final Object m8661adminUpdateSubscriptionhUnOzRk(String str, String str2, String str3, long j, boolean z, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$adminUpdateSubscription$1 radinSubscriptionRepository$adminUpdateSubscription$1;
        String str4;
        String str5 = "trial";
        String str6 = "user";
        if (continuation instanceof RadinSubscriptionRepository$adminUpdateSubscription$1) {
            radinSubscriptionRepository$adminUpdateSubscription$1 = (RadinSubscriptionRepository$adminUpdateSubscription$1) continuation;
            if ((radinSubscriptionRepository$adminUpdateSubscription$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminUpdateSubscription$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminUpdateSubscription$1 = new RadinSubscriptionRepository$adminUpdateSubscription$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminUpdateSubscription$1 = new RadinSubscriptionRepository$adminUpdateSubscription$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminUpdateSubscription$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminUpdateSubscription$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str7 = "subscriptions/" + str;
                try {
                    requireUserId();
                    DocumentReference documentReferenceDocument = this.db.collection("subscriptions").document(str);
                    Intrinsics.checkNotNullExpressionValue(documentReferenceDocument, "document(...)");
                    Pair[] pairArr = new Pair[4];
                    String str8 = CollectionsKt.listOf((Object[]) new String[]{"user", "admin"}).contains(str2) ? str2 : null;
                    String str9 = "";
                    if (str8 == null) {
                        str8 = "";
                    }
                    String str10 = str8;
                    if (!StringsKt.isBlank(str10)) {
                        str6 = str10;
                    }
                    pairArr[0] = TuplesKt.to("role", str6);
                    String str11 = CollectionsKt.listOf((Object[]) new String[]{"trial", "unlimited", "suspended", "expired"}).contains(str3) ? str3 : null;
                    if (str11 != null) {
                        str9 = str11;
                    }
                    String str12 = str9;
                    if (!StringsKt.isBlank(str12)) {
                        str5 = str12;
                    }
                    pairArr[1] = TuplesKt.to("plan", str5);
                    pairArr[2] = TuplesKt.to("trialExtendedDays", Boxing.boxLong(RangesKt.coerceIn(j, 0L, 3650L)));
                    pairArr[3] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                    Map<String, Object> mapMutableMapOf = MapsKt.mutableMapOf(pairArr);
                    if (z) {
                        mapMutableMapOf.put("model1Used", Boxing.boxLong(0L));
                        mapMutableMapOf.put("model2Used", Boxing.boxLong(0L));
                        mapMutableMapOf.put("model1CooldownUntil", new Timestamp(new Date(0L)));
                        mapMutableMapOf.put("model2CooldownUntil", new Timestamp(new Date(0L)));
                    }
                    Task<Void> taskUpdate = documentReferenceDocument.update(mapMutableMapOf);
                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$3 = str7;
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$4 = SpillingKt.nullOutSpilledVariable(documentReferenceDocument);
                    radinSubscriptionRepository$adminUpdateSubscription$1.L$5 = SpillingKt.nullOutSpilledVariable(mapMutableMapOf);
                    radinSubscriptionRepository$adminUpdateSubscription$1.J$0 = j;
                    radinSubscriptionRepository$adminUpdateSubscription$1.Z$0 = z;
                    radinSubscriptionRepository$adminUpdateSubscription$1.label = 1;
                    if (TasksKt.await(taskUpdate, radinSubscriptionRepository$adminUpdateSubscription$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str4 = str7;
                } catch (Exception e) {
                    e = e;
                    str4 = str7;
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.UPDATE, str4);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = radinSubscriptionRepository$adminUpdateSubscription$1.Z$0;
                long j2 = radinSubscriptionRepository$adminUpdateSubscription$1.J$0;
                str4 = (String) radinSubscriptionRepository$adminUpdateSubscription$1.L$3;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.UPDATE, str4);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0018  */
    /* JADX INFO: renamed from: adminSaveConfig-gIAlu-s, reason: not valid java name */
    public final Object m8659adminSaveConfiggIAlus(CloudSystemConfig cloudSystemConfig, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$adminSaveConfig$1 radinSubscriptionRepository$adminSaveConfig$1;
        String str;
        if (continuation instanceof RadinSubscriptionRepository$adminSaveConfig$1) {
            radinSubscriptionRepository$adminSaveConfig$1 = (RadinSubscriptionRepository$adminSaveConfig$1) continuation;
            if ((radinSubscriptionRepository$adminSaveConfig$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminSaveConfig$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminSaveConfig$1 = new RadinSubscriptionRepository$adminSaveConfig$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminSaveConfig$1 = new RadinSubscriptionRepository$adminSaveConfig$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminSaveConfig$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminSaveConfig$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                try {
                    requireUserId();
                    String string = StringsKt.trim((CharSequence) cloudSystemConfig.getCreatorName()).toString();
                    if (StringsKt.isBlank(string)) {
                        string = RadinCreatorIdentity.DEFAULT_CREATOR_NAME;
                    }
                    String strTake = StringsKt.take(string, 100);
                    String str2 = RadinCreatorIdentity.INSTANCE.formattedHandle(cloudSystemConfig.getCreatorTelegram());
                    String str3 = RadinCreatorIdentity.INSTANCE.telegramUrlOrNull(str2) != null ? str2 : RadinCreatorIdentity.DEFAULT_CREATOR_TELEGRAM;
                    String string2 = StringsKt.trim((CharSequence) cloudSystemConfig.getCreatorOfficialMessage()).toString();
                    if (StringsKt.isBlank(string2)) {
                        string2 = RadinCreatorIdentity.DEFAULT_OFFICIAL_REPLY;
                    }
                    String strTake2 = StringsKt.take(string2, 1500);
                    Pair[] pairArr = new Pair[12];
                    String string3 = StringsKt.trim((CharSequence) cloudSystemConfig.getModel1Id()).toString();
                    if (StringsKt.isBlank(string3)) {
                        string3 = "gemini-4-hydrogen";
                    }
                    pairArr[0] = TuplesKt.to("model1Id", StringsKt.take(string3, 80));
                    String string4 = StringsKt.trim((CharSequence) cloudSystemConfig.getModel1Name()).toString();
                    if (StringsKt.isBlank(string4)) {
                        string4 = "Gemini 4 Hydrogen";
                    }
                    pairArr[1] = TuplesKt.to("model1Name", StringsKt.take(string4, 80));
                    pairArr[2] = TuplesKt.to("model1QuotaLimit", Boxing.boxLong(RangesKt.coerceIn(cloudSystemConfig.getModel1QuotaLimit(), 1L, 10000L)));
                    String string5 = StringsKt.trim((CharSequence) cloudSystemConfig.getModel2Id()).toString();
                    if (StringsKt.isBlank(string5)) {
                        string5 = "gemini-3.5-flash-lite";
                    }
                    pairArr[3] = TuplesKt.to("model2Id", StringsKt.take(string5, 80));
                    String string6 = StringsKt.trim((CharSequence) cloudSystemConfig.getModel2Name()).toString();
                    if (StringsKt.isBlank(string6)) {
                        string6 = "Gemini 3.5 Flash-Lite";
                    }
                    pairArr[4] = TuplesKt.to("model2Name", StringsKt.take(string6, 80));
                    pairArr[5] = TuplesKt.to("model2QuotaLimit", Boxing.boxLong(RangesKt.coerceIn(cloudSystemConfig.getModel2QuotaLimit(), 1L, 10000L)));
                    pairArr[6] = TuplesKt.to("cooldownHours", Boxing.boxLong(RangesKt.coerceIn(cloudSystemConfig.getCooldownHours(), 1L, 72L)));
                    pairArr[7] = TuplesKt.to("trialDays", Boxing.boxLong(RangesKt.coerceIn(cloudSystemConfig.getTrialDays(), 1L, 365L)));
                    pairArr[8] = TuplesKt.to("creatorName", strTake);
                    pairArr[9] = TuplesKt.to("creatorTelegram", str3);
                    pairArr[10] = TuplesKt.to("creatorOfficialMessage", strTake2);
                    pairArr[11] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                    Map mapMapOf = MapsKt.mapOf(pairArr);
                    Task<Void> task = this.db.collection("config").document("radin_settings").set(mapMapOf);
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    radinSubscriptionRepository$adminSaveConfig$1.L$0 = SpillingKt.nullOutSpilledVariable(cloudSystemConfig);
                    radinSubscriptionRepository$adminSaveConfig$1.L$1 = "config/radin_settings";
                    radinSubscriptionRepository$adminSaveConfig$1.L$2 = SpillingKt.nullOutSpilledVariable(strTake);
                    radinSubscriptionRepository$adminSaveConfig$1.L$3 = SpillingKt.nullOutSpilledVariable(str2);
                    radinSubscriptionRepository$adminSaveConfig$1.L$4 = SpillingKt.nullOutSpilledVariable(str3);
                    radinSubscriptionRepository$adminSaveConfig$1.L$5 = SpillingKt.nullOutSpilledVariable(strTake2);
                    radinSubscriptionRepository$adminSaveConfig$1.L$6 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                    radinSubscriptionRepository$adminSaveConfig$1.label = 1;
                    if (TasksKt.await(task, radinSubscriptionRepository$adminSaveConfig$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str = "config/radin_settings";
                } catch (Exception e) {
                    e = e;
                    str = "config/radin_settings";
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.WRITE, str);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str = (String) radinSubscriptionRepository$adminSaveConfig$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.WRITE, str);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x001c  */
    /* JADX INFO: renamed from: adminCreateReferralCode-hUnOzRk, reason: not valid java name */
    public final Object m8656adminCreateReferralCodehUnOzRk(String str, String str2, String str3, String str4, long j, Continuation<? super Result<String>> continuation) {
        RadinSubscriptionRepository$adminCreateReferralCode$1 radinSubscriptionRepository$adminCreateReferralCode$1;
        String str5;
        String str6;
        String str7 = "unlimited";
        String str8 = "admin";
        if (continuation instanceof RadinSubscriptionRepository$adminCreateReferralCode$1) {
            radinSubscriptionRepository$adminCreateReferralCode$1 = (RadinSubscriptionRepository$adminCreateReferralCode$1) continuation;
            if ((radinSubscriptionRepository$adminCreateReferralCode$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminCreateReferralCode$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminCreateReferralCode$1 = new RadinSubscriptionRepository$adminCreateReferralCode$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminCreateReferralCode$1 = new RadinSubscriptionRepository$adminCreateReferralCode$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminCreateReferralCode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminCreateReferralCode$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String strNormalize = ReferralHashUtil.INSTANCE.normalize(str);
                if (strNormalize.length() < 4) {
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(new IllegalArgumentException("Code must be at least 4 characters.")));
                }
                String strSha256Hex = ReferralHashUtil.INSTANCE.sha256Hex(strNormalize);
                String str9 = "referral_codes/" + strSha256Hex;
                try {
                    String strRequireUserId = requireUserId();
                    Pair[] pairArr = new Pair[10];
                    String string = StringsKt.trim((CharSequence) str2).toString();
                    if (StringsKt.isBlank(string)) {
                        string = "RADIN Code";
                    }
                    pairArr[0] = TuplesKt.to("label", StringsKt.take(string, 100));
                    pairArr[1] = TuplesKt.to("maskedHint", ReferralHashUtil.INSTANCE.maskCodeHint(strNormalize));
                    if (!Intrinsics.areEqual(str3, "admin")) {
                        str8 = "user";
                    }
                    pairArr[2] = TuplesKt.to("grantsRole", str8);
                    if (!Intrinsics.areEqual(str4, "unlimited")) {
                        str7 = "trial";
                    }
                    pairArr[3] = TuplesKt.to("grantsPlan", str7);
                    pairArr[4] = TuplesKt.to("maxUses", Boxing.boxLong(RangesKt.coerceIn(j, 1L, 100000L)));
                    pairArr[5] = TuplesKt.to("usedCount", Boxing.boxLong(0L));
                    pairArr[6] = TuplesKt.to("active", Boxing.boxBoolean(true));
                    pairArr[7] = TuplesKt.to("createdBy", strRequireUserId);
                    pairArr[8] = TuplesKt.to("createdAt", FieldValue.serverTimestamp());
                    pairArr[9] = TuplesKt.to("updatedAt", FieldValue.serverTimestamp());
                    Map mapMapOf = MapsKt.mapOf(pairArr);
                    Task<Void> task = this.db.collection("referral_codes").document(strSha256Hex).set(mapMapOf);
                    Intrinsics.checkNotNullExpressionValue(task, "set(...)");
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$1 = SpillingKt.nullOutSpilledVariable(str2);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$2 = SpillingKt.nullOutSpilledVariable(str3);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$3 = SpillingKt.nullOutSpilledVariable(str4);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$4 = strNormalize;
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$5 = SpillingKt.nullOutSpilledVariable(strSha256Hex);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$6 = str9;
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$7 = SpillingKt.nullOutSpilledVariable(strRequireUserId);
                    radinSubscriptionRepository$adminCreateReferralCode$1.L$8 = SpillingKt.nullOutSpilledVariable(mapMapOf);
                    radinSubscriptionRepository$adminCreateReferralCode$1.J$0 = j;
                    radinSubscriptionRepository$adminCreateReferralCode$1.label = 1;
                    if (TasksKt.await(task, radinSubscriptionRepository$adminCreateReferralCode$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                    str6 = strNormalize;
                    str5 = str9;
                } catch (Exception e) {
                    e = e;
                    str5 = str9;
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.CREATE, str5);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                long j2 = radinSubscriptionRepository$adminCreateReferralCode$1.J$0;
                str5 = (String) radinSubscriptionRepository$adminCreateReferralCode$1.L$6;
                str6 = (String) radinSubscriptionRepository$adminCreateReferralCode$1.L$4;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.CREATE, str5);
                    Result.Companion companion3 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion4 = Result.INSTANCE;
            return Result.m9345constructorimpl(ReferralHashUtil.INSTANCE.maskCodeHint(str6));
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: adminToggleReferralCode-0E7RQCE, reason: not valid java name */
    public final Object m8660adminToggleReferralCode0E7RQCE(String str, boolean z, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$adminToggleReferralCode$1 radinSubscriptionRepository$adminToggleReferralCode$1;
        String str2;
        if (continuation instanceof RadinSubscriptionRepository$adminToggleReferralCode$1) {
            radinSubscriptionRepository$adminToggleReferralCode$1 = (RadinSubscriptionRepository$adminToggleReferralCode$1) continuation;
            if ((radinSubscriptionRepository$adminToggleReferralCode$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminToggleReferralCode$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminToggleReferralCode$1 = new RadinSubscriptionRepository$adminToggleReferralCode$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminToggleReferralCode$1 = new RadinSubscriptionRepository$adminToggleReferralCode$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminToggleReferralCode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminToggleReferralCode$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "referral_codes/" + str;
                try {
                    requireUserId();
                    Task<Void> taskUpdate = this.db.collection("referral_codes").document(str).update(MapsKt.mapOf(TuplesKt.to("active", Boxing.boxBoolean(z)), TuplesKt.to("updatedAt", FieldValue.serverTimestamp())));
                    Intrinsics.checkNotNullExpressionValue(taskUpdate, "update(...)");
                    radinSubscriptionRepository$adminToggleReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    radinSubscriptionRepository$adminToggleReferralCode$1.L$1 = str3;
                    radinSubscriptionRepository$adminToggleReferralCode$1.Z$0 = z;
                    radinSubscriptionRepository$adminToggleReferralCode$1.label = 1;
                    if (TasksKt.await(taskUpdate, radinSubscriptionRepository$adminToggleReferralCode$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    e = e;
                    str2 = str3;
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.UPDATE, str2);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                boolean z2 = radinSubscriptionRepository$adminToggleReferralCode$1.Z$0;
                str2 = (String) radinSubscriptionRepository$adminToggleReferralCode$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.UPDATE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: adminDeleteReferralCode-gIAlu-s, reason: not valid java name */
    public final Object m8657adminDeleteReferralCodegIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$adminDeleteReferralCode$1 radinSubscriptionRepository$adminDeleteReferralCode$1;
        String str2;
        if (continuation instanceof RadinSubscriptionRepository$adminDeleteReferralCode$1) {
            radinSubscriptionRepository$adminDeleteReferralCode$1 = (RadinSubscriptionRepository$adminDeleteReferralCode$1) continuation;
            if ((radinSubscriptionRepository$adminDeleteReferralCode$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminDeleteReferralCode$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminDeleteReferralCode$1 = new RadinSubscriptionRepository$adminDeleteReferralCode$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminDeleteReferralCode$1 = new RadinSubscriptionRepository$adminDeleteReferralCode$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminDeleteReferralCode$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminDeleteReferralCode$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "referral_codes/" + str;
                try {
                    requireUserId();
                    Task<Void> taskDelete = this.db.collection("referral_codes").document(str).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    radinSubscriptionRepository$adminDeleteReferralCode$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    radinSubscriptionRepository$adminDeleteReferralCode$1.L$1 = str3;
                    radinSubscriptionRepository$adminDeleteReferralCode$1.label = 1;
                    if (TasksKt.await(taskDelete, radinSubscriptionRepository$adminDeleteReferralCode$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    e = e;
                    str2 = str3;
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.DELETE, str2);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinSubscriptionRepository$adminDeleteReferralCode$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.DELETE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e3) {
            throw e3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    /* JADX INFO: renamed from: adminDeleteServiceLog-gIAlu-s, reason: not valid java name */
    public final Object m8658adminDeleteServiceLoggIAlus(String str, Continuation<? super Result<Unit>> continuation) {
        RadinSubscriptionRepository$adminDeleteServiceLog$1 radinSubscriptionRepository$adminDeleteServiceLog$1;
        String str2;
        if (continuation instanceof RadinSubscriptionRepository$adminDeleteServiceLog$1) {
            radinSubscriptionRepository$adminDeleteServiceLog$1 = (RadinSubscriptionRepository$adminDeleteServiceLog$1) continuation;
            if ((radinSubscriptionRepository$adminDeleteServiceLog$1.label & Integer.MIN_VALUE) != 0) {
                radinSubscriptionRepository$adminDeleteServiceLog$1.label -= Integer.MIN_VALUE;
            } else {
                radinSubscriptionRepository$adminDeleteServiceLog$1 = new RadinSubscriptionRepository$adminDeleteServiceLog$1(this, continuation);
            }
        } else {
            radinSubscriptionRepository$adminDeleteServiceLog$1 = new RadinSubscriptionRepository$adminDeleteServiceLog$1(this, continuation);
        }
        Object obj = radinSubscriptionRepository$adminDeleteServiceLog$1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = radinSubscriptionRepository$adminDeleteServiceLog$1.label;
        try {
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                String str3 = "service_logs/" + str;
                try {
                    requireUserId();
                    Task<Void> taskDelete = this.db.collection("service_logs").document(str).delete();
                    Intrinsics.checkNotNullExpressionValue(taskDelete, "delete(...)");
                    radinSubscriptionRepository$adminDeleteServiceLog$1.L$0 = SpillingKt.nullOutSpilledVariable(str);
                    radinSubscriptionRepository$adminDeleteServiceLog$1.L$1 = str3;
                    radinSubscriptionRepository$adminDeleteServiceLog$1.label = 1;
                    if (TasksKt.await(taskDelete, radinSubscriptionRepository$adminDeleteServiceLog$1) == coroutine_suspended) {
                        return coroutine_suspended;
                    }
                } catch (Exception e) {
                    e = e;
                    str2 = str3;
                    Exception exc = e;
                    FirestoreErrorKt.handleFirestoreError(exc, OperationType.DELETE, str2);
                    Result.Companion companion = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc));
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str2 = (String) radinSubscriptionRepository$adminDeleteServiceLog$1.L$1;
                try {
                    ResultKt.throwOnFailure(obj);
                } catch (Exception e2) {
                    e = e2;
                    Exception exc2 = e;
                    FirestoreErrorKt.handleFirestoreError(exc2, OperationType.DELETE, str2);
                    Result.Companion companion2 = Result.INSTANCE;
                    return Result.m9345constructorimpl(ResultKt.createFailure(exc2));
                }
            }
            Result.Companion companion3 = Result.INSTANCE;
            return Result.m9345constructorimpl(Unit.INSTANCE);
        } catch (CancellationException e3) {
            throw e3;
        }
    }
}
