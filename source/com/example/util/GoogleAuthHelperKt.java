package com.example.util;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.ClearCredentialStateRequest;
import androidx.credentials.CredentialManager;
import androidx.credentials.GetCredentialRequest;
import com.example.R;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.android.libraries.identity.googleid.GetGoogleIdOption;
import com.google.android.libraries.identity.googleid.GetSignInWithGoogleOption;
import com.google.api.Publishing;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.NonCancellable;

/* JADX INFO: compiled from: GoogleAuthHelper.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u0004\u0018\u00010\u0002H\u0086\u0010\u001a:\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b\u001aN\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00040\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b\u001a&\u0010\u0012\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b¨\u0006\u0014"}, d2 = {"findActivity", "Landroid/app/Activity;", "Landroid/content/Context;", "attemptAutoSignIn", "", "context", "credentialManager", "Landroidx/credentials/CredentialManager;", "scope", "Lkotlinx/coroutines/CoroutineScope;", "onAuthSuccess", "Lkotlin/Function0;", "onUnauthenticated", "onGoogleSignInClicked", "onAuthError", "Lkotlin/Function1;", "", "onAuthCancelled", "performGoogleSignOut", "onComplete", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class GoogleAuthHelperKt {
    public static final Activity findActivity(Context context) {
        while (!(context instanceof Activity)) {
            if (!(context instanceof ContextWrapper)) {
                return null;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (Activity) context;
    }

    public static final void attemptAutoSignIn(Context context, CredentialManager credentialManager, CoroutineScope scope, Function0<Unit> onAuthSuccess, Function0<Unit> onUnauthenticated) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(credentialManager, "credentialManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onAuthSuccess, "onAuthSuccess");
        Intrinsics.checkNotNullParameter(onUnauthenticated, "onUnauthenticated");
        if (AuthKt.getAuth(Firebase.INSTANCE).getCurrentUser() != null) {
            onAuthSuccess.invoke();
            return;
        }
        Activity activityFindActivity = findActivity(context);
        if (activityFindActivity == null) {
            onUnauthenticated.invoke();
            return;
        }
        try {
            String string = context.getString(R.string.default_web_client_id);
            Intrinsics.checkNotNull(string);
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass1(credentialManager, activityFindActivity, new GetCredentialRequest.Builder().addCredentialOption(new GetGoogleIdOption.Builder().setFilterByAuthorizedAccounts(true).setServerClientId(string).setAutoSelectEnabled(true).build()).build(), onAuthSuccess, onUnauthenticated, null), 3, null);
        } catch (Exception unused) {
            onUnauthenticated.invoke();
        }
    }

    /* JADX INFO: renamed from: com.example.util.GoogleAuthHelperKt$attemptAutoSignIn$1, reason: invalid class name */
    /* JADX INFO: compiled from: GoogleAuthHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.GoogleAuthHelperKt$attemptAutoSignIn$1", f = "GoogleAuthHelper.kt", i = {1, 1}, l = {64, 67}, m = "invokeSuspend", n = {"cred", "token"}, nl = {RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH, 68}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ CredentialManager $credentialManager;
        final /* synthetic */ Function0<Unit> $onAuthSuccess;
        final /* synthetic */ Function0<Unit> $onUnauthenticated;
        final /* synthetic */ GetCredentialRequest $request;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass1(CredentialManager credentialManager, Activity activity, GetCredentialRequest getCredentialRequest, Function0<Unit> function0, Function0<Unit> function1, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$credentialManager = credentialManager;
            this.$activity = activity;
            this.$request = getCredentialRequest;
            this.$onAuthSuccess = function0;
            this.$onUnauthenticated = function1;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass1(this.$credentialManager, this.$activity, this.$request, this.$onAuthSuccess, this.$onUnauthenticated, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x008a, code lost:
        
            if (kotlinx.coroutines.tasks.TasksKt.await(r3, r6) == r0) goto L23;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
                int r1 = r6.label
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L26
                if (r1 == r3) goto L22
                if (r1 != r2) goto L1a
                java.lang.Object r0 = r6.L$1
                java.lang.String r0 = (java.lang.String) r0
                java.lang.Object r0 = r6.L$0
                androidx.credentials.Credential r0 = (androidx.credentials.Credential) r0
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                goto L8d
            L1a:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r7)
                throw r6
            L22:
                kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                goto L3d
            L26:
                kotlin.ResultKt.throwOnFailure(r7)
                androidx.credentials.CredentialManager r7 = r6.$credentialManager     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                android.app.Activity r1 = r6.$activity     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                android.content.Context r1 = (android.content.Context) r1     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                androidx.credentials.GetCredentialRequest r4 = r6.$request     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r5 = r6
                kotlin.coroutines.Continuation r5 = (kotlin.coroutines.Continuation) r5     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r6.label = r3     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.Object r7 = r7.getCredential(r1, r4, r5)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                if (r7 != r0) goto L3d
                goto L8c
            L3d:
                androidx.credentials.GetCredentialResponse r7 = (androidx.credentials.GetCredentialResponse) r7     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                androidx.credentials.Credential r7 = r7.getCredential()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                boolean r1 = r7 instanceof androidx.credentials.CustomCredential     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                if (r1 == 0) goto L93
                java.lang.String r1 = r7.getType()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.String r3 = "com.google.android.libraries.identity.googleid.TYPE_GOOGLE_ID_TOKEN_CREDENTIAL"
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                if (r1 == 0) goto L93
                com.google.android.libraries.identity.googleid.GoogleIdTokenCredential$Companion r1 = com.google.android.libraries.identity.googleid.GoogleIdTokenCredential.INSTANCE     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                android.os.Bundle r3 = r7.getData()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                com.google.android.libraries.identity.googleid.GoogleIdTokenCredential r1 = r1.createFrom(r3)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.String r1 = r1.getZzb()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                com.google.firebase.Firebase r3 = com.google.firebase.Firebase.INSTANCE     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                com.google.firebase.auth.FirebaseAuth r3 = com.google.firebase.auth.AuthKt.getAuth(r3)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r4 = 0
                com.google.firebase.auth.AuthCredential r4 = com.google.firebase.auth.GoogleAuthProvider.getCredential(r1, r4)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                com.google.android.gms.tasks.Task r3 = r3.signInWithCredential(r4)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.String r4 = "signInWithCredential(...)"
                kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r3, r4)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r4 = r6
                kotlin.coroutines.Continuation r4 = (kotlin.coroutines.Continuation) r4     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r7)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r6.L$0 = r7     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.Object r7 = kotlin.coroutines.jvm.internal.SpillingKt.nullOutSpilledVariable(r1)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r6.L$1 = r7     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r6.label = r2     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                java.lang.Object r7 = kotlinx.coroutines.tasks.TasksKt.await(r3, r4)     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                if (r7 != r0) goto L8d
            L8c:
                return r0
            L8d:
                kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.$onAuthSuccess     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r7.invoke()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                goto L9e
            L93:
                kotlin.jvm.functions.Function0<kotlin.Unit> r7 = r6.$onUnauthenticated     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                r7.invoke()     // Catch: java.lang.Exception -> L99 java.util.concurrent.CancellationException -> La1
                goto L9e
            L99:
                kotlin.jvm.functions.Function0<kotlin.Unit> r6 = r6.$onUnauthenticated
                r6.invoke()
            L9e:
                kotlin.Unit r6 = kotlin.Unit.INSTANCE
                return r6
            La1:
                r6 = move-exception
                throw r6
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.util.GoogleAuthHelperKt.AnonymousClass1.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final void onGoogleSignInClicked(Context context, CredentialManager credentialManager, CoroutineScope scope, Function0<Unit> onAuthSuccess, Function1<? super String, Unit> onAuthError, Function0<Unit> onAuthCancelled) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(credentialManager, "credentialManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onAuthSuccess, "onAuthSuccess");
        Intrinsics.checkNotNullParameter(onAuthError, "onAuthError");
        Intrinsics.checkNotNullParameter(onAuthCancelled, "onAuthCancelled");
        Activity activityFindActivity = findActivity(context);
        if (activityFindActivity == null) {
            onAuthError.invoke("Unable to launch Google Sign-In without an Activity context.");
            return;
        }
        try {
            String string = context.getString(R.string.default_web_client_id);
            Intrinsics.checkNotNull(string);
            BuildersKt__Builders_commonKt.launch$default(scope, null, null, new C05001(credentialManager, activityFindActivity, new GetCredentialRequest.Builder().addCredentialOption(new GetSignInWithGoogleOption.Builder(string).build()).build(), onAuthSuccess, onAuthError, onAuthCancelled, null), 3, null);
        } catch (Exception unused) {
            onAuthError.invoke("Google Sign-In configuration missing: default_web_client_id not found.");
        }
    }

    /* JADX INFO: renamed from: com.example.util.GoogleAuthHelperKt$onGoogleSignInClicked$1, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: GoogleAuthHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.GoogleAuthHelperKt$onGoogleSignInClicked$1", f = "GoogleAuthHelper.kt", i = {1, 1}, l = {104, Publishing.ORGANIZATION_FIELD_NUMBER}, m = "invokeSuspend", n = {"cred", "token"}, nl = {Publishing.CODEOWNER_GITHUB_TEAMS_FIELD_NUMBER, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR}, s = {"L$0", "L$1"}, v = 2)
    static final class C05001 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ Activity $activity;
        final /* synthetic */ CredentialManager $credentialManager;
        final /* synthetic */ Function0<Unit> $onAuthCancelled;
        final /* synthetic */ Function1<String, Unit> $onAuthError;
        final /* synthetic */ Function0<Unit> $onAuthSuccess;
        final /* synthetic */ GetCredentialRequest $request;
        Object L$0;
        Object L$1;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        C05001(CredentialManager credentialManager, Activity activity, GetCredentialRequest getCredentialRequest, Function0<Unit> function0, Function1<? super String, Unit> function1, Function0<Unit> function2, Continuation<? super C05001> continuation) {
            super(2, continuation);
            this.$credentialManager = credentialManager;
            this.$activity = activity;
            this.$request = getCredentialRequest;
            this.$onAuthSuccess = function0;
            this.$onAuthError = function1;
            this.$onAuthCancelled = function2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new C05001(this.$credentialManager, this.$activity, this.$request, this.$onAuthSuccess, this.$onAuthError, this.$onAuthCancelled, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((C05001) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
        
            if (kotlinx.coroutines.tasks.TasksKt.await(r4, r7) == r0) goto L27;
         */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                Method dump skipped, instruction units count: 220
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: com.example.util.GoogleAuthHelperKt.C05001.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static /* synthetic */ void performGoogleSignOut$default(CredentialManager credentialManager, CoroutineScope coroutineScope, Function0 function0, int i, Object obj) {
        if ((i & 4) != 0) {
            function0 = new Function0() { // from class: com.example.util.GoogleAuthHelperKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.INSTANCE;
                }
            };
        }
        performGoogleSignOut(credentialManager, coroutineScope, function0);
    }

    /* JADX INFO: renamed from: com.example.util.GoogleAuthHelperKt$performGoogleSignOut$2, reason: invalid class name */
    /* JADX INFO: compiled from: GoogleAuthHelper.kt */
    @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.util.GoogleAuthHelperKt$performGoogleSignOut$2", f = "GoogleAuthHelper.kt", i = {}, l = {130}, m = "invokeSuspend", n = {}, nl = {140}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
        final /* synthetic */ CredentialManager $credentialManager;
        final /* synthetic */ Function0<Unit> $onComplete;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        AnonymousClass2(CredentialManager credentialManager, Function0<Unit> function0, Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
            this.$credentialManager = credentialManager;
            this.$onComplete = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new AnonymousClass2(this.$credentialManager, this.$onComplete, continuation);
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        /* JADX INFO: renamed from: com.example.util.GoogleAuthHelperKt$performGoogleSignOut$2$1, reason: invalid class name */
        /* JADX INFO: compiled from: GoogleAuthHelper.kt */
        @Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\n"}, d2 = {"<anonymous>", "", "Lkotlinx/coroutines/CoroutineScope;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
        @DebugMetadata(c = "com.example.util.GoogleAuthHelperKt$performGoogleSignOut$2$1", f = "GoogleAuthHelper.kt", i = {}, l = {132}, m = "invokeSuspend", n = {}, nl = {136}, s = {}, v = 2)
        static final class AnonymousClass1 extends SuspendLambda implements Function2<CoroutineScope, Continuation<? super Unit>, Object> {
            final /* synthetic */ CredentialManager $credentialManager;
            final /* synthetic */ Function0<Unit> $onComplete;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            AnonymousClass1(CredentialManager credentialManager, Function0<Unit> function0, Continuation<? super AnonymousClass1> continuation) {
                super(2, continuation);
                this.$credentialManager = credentialManager;
                this.$onComplete = function0;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
                return new AnonymousClass1(this.$credentialManager, this.$onComplete, continuation);
            }

            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(CoroutineScope coroutineScope, Continuation<? super Unit> continuation) {
                return ((AnonymousClass1) create(coroutineScope, continuation)).invokeSuspend(Unit.INSTANCE);
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r5v3, types: [kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0<kotlin.Unit>] */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            public final Object invokeSuspend(Object obj) {
                Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                int i = this.label;
                try {
                    if (i == 0) {
                        ResultKt.throwOnFailure(obj);
                        this.label = 1;
                        if (this.$credentialManager.clearCredentialState(new ClearCredentialStateRequest(null, 1, null), this) == coroutine_suspended) {
                            return coroutine_suspended;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        ResultKt.throwOnFailure(obj);
                    }
                } catch (Exception e) {
                    Log.w("Auth", "Failed to clear credential state: " + e.getMessage());
                } finally {
                    AuthKt.getAuth(Firebase.INSTANCE).signOut();
                    this.$onComplete.invoke();
                }
                return Unit.INSTANCE;
            }
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i = this.label;
            if (i == 0) {
                ResultKt.throwOnFailure(obj);
                this.label = 1;
                if (BuildersKt.withContext(NonCancellable.INSTANCE, new AnonymousClass1(this.$credentialManager, this.$onComplete, null), this) == coroutine_suspended) {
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

    public static final void performGoogleSignOut(CredentialManager credentialManager, CoroutineScope scope, Function0<Unit> onComplete) {
        Intrinsics.checkNotNullParameter(credentialManager, "credentialManager");
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(onComplete, "onComplete");
        BuildersKt__Builders_commonKt.launch$default(scope, null, null, new AnonymousClass2(credentialManager, onComplete, null), 3, null);
    }
}
