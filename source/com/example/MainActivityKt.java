package com.example;

import android.content.Context;
import android.net.Uri;
import androidx.compose.animation.CrossfadeKt;
import androidx.compose.animation.core.FiniteAnimationSpec;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.material3.DrawerState;
import androidx.compose.material3.DrawerValue;
import androidx.compose.material3.NavigationDrawerKt;
import androidx.compose.material3.SnackbarHostKt;
import androidx.compose.material3.SnackbarHostState;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.DisposableEffectResult;
import androidx.compose.runtime.DisposableEffectScope;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.HasDefaultViewModelProviderFactory;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.lifecycle.viewmodel.CreationExtras;
import androidx.lifecycle.viewmodel.compose.LocalViewModelStoreOwner;
import androidx.lifecycle.viewmodel.compose.ViewModelKt;
import com.example.data.local.ConversationEntity;
import com.example.data.local.RadinSettings;
import com.example.data.local.SettingsPreferences;
import com.example.data.model.AppScreen;
import com.example.data.model.DualModelQuotaSnapshot;
import com.example.ui.screens.AdminPanelScreenKt;
import com.example.ui.screens.AuthScreenKt;
import com.example.ui.screens.ChatScreenKt;
import com.example.ui.screens.CreateHubAndStudiosKt;
import com.example.ui.screens.LibraryProjectsScreensKt;
import com.example.ui.screens.PersonalitiesScreensKt;
import com.example.ui.screens.RadinDrawerKt;
import com.example.ui.screens.SettingsScreensKt;
import com.example.ui.screens.SubscriptionScreenKt;
import com.example.ui.screens.SupportScreenKt;
import com.example.ui.screens.VisionEnhanceTtsScreensKt;
import com.example.ui.screens.VoiceAndWebScreensKt;
import com.example.ui.theme.RadinThemeConfig;
import com.example.ui.theme.ThemeKt;
import com.example.viewmodel.RadinViewModel;
import com.google.firebase.Firebase;
import com.google.firebase.auth.AuthKt;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u0001H\u0003b\u0002\b\u0003b\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\u0010\u0002\u001a9\u0010\u0007\u001a\u00020\u00012\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0003b\u0002\b\u0003b\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006¢\u0006\u0002\u0010\r¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\f\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u0084\u0002²\u0006\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016X\u008a\u0084\u0002²\u0006\f\u0010\u0018\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\f\u0010\u0019\u001a\u0004\u0018\u00010\u000bX\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002"}, d2 = {"RadinRootApp", "", "(Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "RadinAuthenticatedShell", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "userDisplayName", "", "userEmail", "(Lcom/example/viewmodel/RadinViewModel;Ljava/lang/String;Ljava/lang/String;Landroidx/compose/runtime/Composer;I)V", "app", "settings", "Lcom/example/data/local/RadinSettings;", "currentUser", "Lcom/google/firebase/auth/FirebaseUser;", "currentScreen", "Lcom/example/data/model/AppScreen;", "conversations", "", "Lcom/example/data/local/ConversationEntity;", "activeConvId", "toastMessage", "dualQuota", "Lcom/example/data/model/DualModelQuotaSnapshot;"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MainActivityKt {

    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[AppScreen.values().length];
            try {
                iArr[AppScreen.CHAT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[AppScreen.CREATE_HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[AppScreen.STUDIO_IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[AppScreen.STUDIO_VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[AppScreen.STUDIO_MUSIC.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[AppScreen.STUDIO_TTS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[AppScreen.STUDIO_ENHANCE.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[AppScreen.STUDIO_VISION.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[AppScreen.VOICE_LIVE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[AppScreen.WEB_SEARCH.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[AppScreen.LIBRARY.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[AppScreen.PROJECTS.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[AppScreen.PERSONALIZATION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr[AppScreen.PERSONALITIES.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                iArr[AppScreen.PERSONALITY_EDITOR.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                iArr[AppScreen.SUBSCRIPTION.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
            try {
                iArr[AppScreen.ADMIN_PANEL.ordinal()] = 17;
            } catch (NoSuchFieldError unused17) {
            }
            try {
                iArr[AppScreen.SUPPORT.ordinal()] = 18;
            } catch (NoSuchFieldError unused18) {
            }
            try {
                iArr[AppScreen.REMOTE_SYNC.ordinal()] = 19;
            } catch (NoSuchFieldError unused19) {
            }
            try {
                iArr[AppScreen.EXPLORE.ordinal()] = 20;
            } catch (NoSuchFieldError unused20) {
            }
            try {
                iArr[AppScreen.SETTINGS.ordinal()] = 21;
            } catch (NoSuchFieldError unused21) {
            }
            try {
                iArr[AppScreen.SETTINGS_APPEARANCE.ordinal()] = 22;
            } catch (NoSuchFieldError unused22) {
            }
            try {
                iArr[AppScreen.SETTINGS_MODELS.ordinal()] = 23;
            } catch (NoSuchFieldError unused23) {
            }
            try {
                iArr[AppScreen.SETTINGS_USAGE.ordinal()] = 24;
            } catch (NoSuchFieldError unused24) {
            }
            try {
                iArr[AppScreen.SETTINGS_VOICE.ordinal()] = 25;
            } catch (NoSuchFieldError unused25) {
            }
            try {
                iArr[AppScreen.SETTINGS_NOTIFICATIONS.ordinal()] = 26;
            } catch (NoSuchFieldError unused26) {
            }
            try {
                iArr[AppScreen.SETTINGS_SECURITY.ordinal()] = 27;
            } catch (NoSuchFieldError unused27) {
            }
            try {
                iArr[AppScreen.SETTINGS_ABOUT.ordinal()] = 28;
            } catch (NoSuchFieldError unused28) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit RadinAuthenticatedShell$lambda$10(RadinViewModel radinViewModel, String str, String str2, int i, Composer composer, int i2) {
        RadinAuthenticatedShell(radinViewModel, str, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RadinRootApp$lambda$7(int i, Composer composer, int i2) {
        RadinRootApp(composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RadinRootApp(Composer composer, final int i) {
        Composer composerStartRestartGroup = composer.startRestartGroup(503975176);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadinRootApp)91@3770L7,92@3794L24,93@3843L60,94@3951L59,96@4035L54,97@4117L247,97@4094L270,116@4793L1408,116@4757L1444:MainActivity.kt#to5c3");
        if (!composerStartRestartGroup.shouldExecute(i != 0, i & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(503975176, i, -1, "com.example.RadinRootApp (MainActivity.kt:90)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1011156252, "CC(remember):MainActivity.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                Context applicationContext = context.getApplicationContext();
                Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
                objRememberedValue2 = new SettingsPreferences(applicationContext);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final SettingsPreferences settingsPreferences = (SettingsPreferences) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(settingsPreferences.getSettingsFlow(), new RadinSettings(null, null, null, 0.0f, null, null, 0.0f, false, null, null, null, null, null, null, null, false, 0.0f, 0.0f, false, false, false, false, false, 0, 0, 0, 0, 0, null, 0, null, Integer.MAX_VALUE, null), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, RadinSettings.$stable << 3, 14);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1011150114, "CC(remember):MainActivity.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AuthKt.getAuth(Firebase.INSTANCE).getCurrentUser(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Unit unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1011147297, "CC(remember):MainActivity.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.RadinRootApp$lambda$5$0(mutableState, (DisposableEffectScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.DisposableEffect(unit, (Function1<? super DisposableEffectScope, ? extends DisposableEffectResult>) objRememberedValue4, composerStartRestartGroup, 54);
            ThemeKt.RadinBotTheme(new RadinThemeConfig(RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getThemeMode(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getAccentId(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getLanguage(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getFontScale(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getFontChoice(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getButtonStyle(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getPanelAlpha(), RadinRootApp$lambda$1(stateCollectAsStateWithLifecycle).getAnimationsEnabled()), ComposableLambdaKt.rememberComposableLambda(2020620184, true, new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.RadinRootApp$lambda$6(coroutineScope, settingsPreferences, stateCollectAsStateWithLifecycle, context, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, RadinThemeConfig.$stable | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.RadinRootApp$lambda$7(i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final FirebaseUser RadinRootApp$lambda$3(MutableState<FirebaseUser> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisposableEffectResult RadinRootApp$lambda$5$0(final MutableState mutableState, DisposableEffectScope DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        final FirebaseAuth.AuthStateListener authStateListener = new FirebaseAuth.AuthStateListener() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda0
            @Override // com.google.firebase.auth.FirebaseAuth.AuthStateListener
            public final void onAuthStateChanged(FirebaseAuth firebaseAuth) {
                MainActivityKt.RadinRootApp$lambda$5$0$0(mutableState, firebaseAuth);
            }
        };
        AuthKt.getAuth(Firebase.INSTANCE).addAuthStateListener(authStateListener);
        return new DisposableEffectResult() { // from class: com.example.MainActivityKt$RadinRootApp$lambda$5$0$$inlined$onDispose$1
            @Override // androidx.compose.runtime.DisposableEffectResult
            public void dispose() {
                AuthKt.getAuth(Firebase.INSTANCE).removeAuthStateListener(authStateListener);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void RadinRootApp$lambda$5$0$0(MutableState mutableState, FirebaseAuth auth) {
        Intrinsics.checkNotNullParameter(auth, "auth");
        mutableState.setValue(auth.getCurrentUser());
    }

    static final Unit RadinRootApp$lambda$6(final CoroutineScope coroutineScope, final SettingsPreferences settingsPreferences, final State state, Context context, final MutableState mutableState, Composer composer, int i) {
        CreationExtras.Empty defaultViewModelCreationExtras;
        ComposerKt.sourceInformation(composer, "C:MainActivity.kt#to5c3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2020620184, i, -1, "com.example.RadinRootApp.<anonymous> (MainActivity.kt:117)");
            }
            FirebaseUser firebaseUserRadinRootApp$lambda$3 = RadinRootApp$lambda$3(mutableState);
            if (firebaseUserRadinRootApp$lambda$3 == null) {
                composer.startReplaceGroup(-1965641969);
                ComposerKt.sourceInformation(composer, "122@5036L107,125@5180L173,130@5387L43,119@4866L579");
                boolean zAreEqual = Intrinsics.areEqual(RadinRootApp$lambda$1(state).getLanguage(), "fa");
                String pendingReferralCode = RadinRootApp$lambda$1(state).getPendingReferralCode();
                ComposerKt.sourceInformationMarkerStart(composer, 490786915, "CC(remember):MainActivity.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(settingsPreferences);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function1() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return MainActivityKt.RadinRootApp$lambda$6$0$0(coroutineScope, settingsPreferences, (String) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                Function1 function1 = (Function1) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 490791589, "CC(remember):MainActivity.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(coroutineScope) | composer.changedInstance(settingsPreferences) | composer.changed(state);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda37
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.RadinRootApp$lambda$6$1$0(coroutineScope, settingsPreferences, state);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                Function0 function0 = (Function0) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 490798083, "CC(remember):MainActivity.kt#9igjgp");
                Object objRememberedValue3 = composer.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return MainActivityKt.RadinRootApp$lambda$6$2$0(mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                AuthScreenKt.AuthScreen(zAreEqual, pendingReferralCode, function1, function0, (Function0) objRememberedValue3, composer, 24576, 0);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-1965033780);
                ComposerKt.sourceInformation(composer, "");
                String uid = firebaseUserRadinRootApp$lambda$3.getUid();
                Intrinsics.checkNotNullExpressionValue(uid, "getUid(...)");
                composer.startMovableGroup(490802527, uid);
                ComposerKt.sourceInformation(composer, "135@5558L402,145@5977L194");
                RadinViewModel.Companion companion = RadinViewModel.INSTANCE;
                String displayName = firebaseUserRadinRootApp$lambda$3.getDisplayName();
                String str = displayName == null ? "RADIN User" : displayName;
                String email = firebaseUserRadinRootApp$lambda$3.getEmail();
                Uri photoUrl = firebaseUserRadinRootApp$lambda$3.getPhotoUrl();
                ViewModelProvider.Factory factoryProvideFactory = companion.provideFactory(context, uid, str, email, photoUrl != null ? photoUrl.toString() : null);
                composer.startReplaceableGroup(1729797275);
                ComposerKt.sourceInformation(composer, "CC(viewModel)P(3,2,1)*54@2502L7,64@2877L63:ViewModel.kt#3tja67");
                ViewModelStoreOwner current = LocalViewModelStoreOwner.INSTANCE.getCurrent(composer, 6);
                if (current == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner".toString());
                }
                if (current instanceof HasDefaultViewModelProviderFactory) {
                    defaultViewModelCreationExtras = ((HasDefaultViewModelProviderFactory) current).getDefaultViewModelCreationExtras();
                } else {
                    defaultViewModelCreationExtras = CreationExtras.Empty.INSTANCE;
                }
                ViewModel viewModel = ViewModelKt.viewModel((KClass<ViewModel>) Reflection.getOrCreateKotlinClass(RadinViewModel.class), current, uid, factoryProvideFactory, defaultViewModelCreationExtras, composer, 0, 0);
                composer.endReplaceableGroup();
                RadinViewModel radinViewModel = (RadinViewModel) viewModel;
                String displayName2 = firebaseUserRadinRootApp$lambda$3.getDisplayName();
                RadinAuthenticatedShell(radinViewModel, displayName2 != null ? displayName2 : "RADIN User", firebaseUserRadinRootApp$lambda$3.getEmail(), composer, RadinViewModel.$stable);
                composer.endMovableGroup();
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinRootApp$lambda$6$0$0(CoroutineScope coroutineScope, SettingsPreferences settingsPreferences, String code) {
        Intrinsics.checkNotNullParameter(code, "code");
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$RadinRootApp$2$1$1$1(settingsPreferences, code, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinRootApp$lambda$6$1$0(CoroutineScope coroutineScope, SettingsPreferences settingsPreferences, State state) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$RadinRootApp$2$2$1$1(settingsPreferences, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinRootApp$lambda$6$2$0(MutableState mutableState) {
        mutableState.setValue(AuthKt.getAuth(Firebase.INSTANCE).getCurrentUser());
        return Unit.INSTANCE;
    }

    private static final void RadinAuthenticatedShell(final RadinViewModel radinViewModel, final String str, final String str2, Composer composer, final int i) {
        int i2;
        final RadinViewModel radinViewModel2;
        final String str3;
        final String str4;
        String str5;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1774058952);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadinAuthenticatedShell)N(viewModel,userDisplayName,userEmail)161@6358L24,162@6405L39,163@6473L32,165@6546L29,166@6625L29,167@6704L29,168@6789L29,169@6866L29,170@6937L29,180@7261L138,180@7232L167,189@7546L830,206@8384L3551,186@7405L4530:MainActivity.kt#to5c3");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel) : composerStartRestartGroup.changedInstance(radinViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            radinViewModel2 = radinViewModel;
            str3 = str2;
            str4 = str;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1774058952, i2, -1, "com.example.RadinAuthenticatedShell (MainActivity.kt:160)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final DrawerState drawerStateRememberDrawerState = NavigationDrawerKt.rememberDrawerState(DrawerValue.Closed, null, composerStartRestartGroup, 6, 2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 231371608, "CC(remember):MainActivity.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new SnackbarHostState();
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final SnackbarHostState snackbarHostState = (SnackbarHostState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getCurrentScreen(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getConversations(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getActiveConversationId(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getToastMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getDualQuota(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(RadinAuthenticatedShell$lambda$1(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            if (RadinAuthenticatedShell$lambda$6(stateCollectAsStateWithLifecycle6).isAdmin()) {
                str5 = "ADMIN";
            } else if (RadinAuthenticatedShell$lambda$6(stateCollectAsStateWithLifecycle6).isUnlimited()) {
                str5 = "∞";
            } else if (RadinAuthenticatedShell$lambda$6(stateCollectAsStateWithLifecycle6).getTrialActive()) {
                str5 = zAreEqual ? "رایگان" : "Trial";
            } else {
                str5 = zAreEqual ? "پایان" : "Ended";
            }
            String strRadinAuthenticatedShell$lambda$5 = RadinAuthenticatedShell$lambda$5(stateCollectAsStateWithLifecycle5);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 231396930, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChanged = ((i2 & 14) == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel))) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle5);
            MainActivityKt$RadinAuthenticatedShell$1$1 mainActivityKt$RadinAuthenticatedShell$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || mainActivityKt$RadinAuthenticatedShell$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                mainActivityKt$RadinAuthenticatedShell$1$1RememberedValue = new MainActivityKt$RadinAuthenticatedShell$1$1(snackbarHostState, radinViewModel, stateCollectAsStateWithLifecycle5, null);
                composerStartRestartGroup.updateRememberedValue(mainActivityKt$RadinAuthenticatedShell$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(strRadinAuthenticatedShell$lambda$5, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) mainActivityKt$RadinAuthenticatedShell$1$1RememberedValue, composerStartRestartGroup, 0);
            boolean z = RadinAuthenticatedShell$lambda$2(stateCollectAsStateWithLifecycle2) == AppScreen.CHAT;
            final String str6 = str5;
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-65373679, true, new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.RadinAuthenticatedShell$lambda$8(zAreEqual, str, str6, radinViewModel, coroutineScope, drawerStateRememberDrawerState, stateCollectAsStateWithLifecycle, stateCollectAsStateWithLifecycle6, stateCollectAsStateWithLifecycle3, stateCollectAsStateWithLifecycle4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54);
            Function2 function2 = new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.RadinAuthenticatedShell$lambda$9(snackbarHostState, stateCollectAsStateWithLifecycle2, radinViewModel, coroutineScope, drawerStateRememberDrawerState, str, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            radinViewModel2 = radinViewModel;
            str4 = str;
            str3 = str2;
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(995845974, true, function2, composerStartRestartGroup, 54);
            composerStartRestartGroup = composerStartRestartGroup;
            NavigationDrawerKt.m2732ModalNavigationDrawerFHprtrg(composableLambdaRememberComposableLambda, null, drawerStateRememberDrawerState, z, 0L, composableLambdaRememberComposableLambda2, composerStartRestartGroup, 196614, 18);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MainActivityKt.RadinAuthenticatedShell$lambda$10(radinViewModel2, str4, str3, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit RadinAuthenticatedShell$lambda$8(boolean z, String str, String str2, final RadinViewModel radinViewModel, final CoroutineScope coroutineScope, final DrawerState drawerState, State state, State state2, State state3, State state4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C198@7936L28,199@8005L34,200@8069L28,201@8138L56,202@8235L42,203@8311L40,190@7560L806:MainActivity.kt#to5c3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-65373679, i, -1, "com.example.RadinAuthenticatedShell.<anonymous> (MainActivity.kt:190)");
            }
            String assistantName = RadinAuthenticatedShell$lambda$1(state).getAssistantName();
            boolean zIsAdmin = RadinAuthenticatedShell$lambda$6(state2).isAdmin();
            List<ConversationEntity> listRadinAuthenticatedShell$lambda$3 = RadinAuthenticatedShell$lambda$3(state3);
            String strRadinAuthenticatedShell$lambda$4 = RadinAuthenticatedShell$lambda$4(state4);
            ComposerKt.sourceInformationMarkerStart(composer, 1600416429, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$0$0(radinViewModel, (AppScreen) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            Function1 function1 = (Function1) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1600418643, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$1$0(radinViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            Function1 function2 = (Function1) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1600420685, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$2$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            Function0 function0 = (Function0) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1600422921, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(radinViewModel);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function2() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$3$0(radinViewModel, (String) obj, (String) obj2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            Function2 function3 = (Function2) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1600426011, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance5 = composer.changedInstance(radinViewModel);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$4$0(radinViewModel, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            Function1 function4 = (Function1) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerStart(composer, 1600428441, "CC(remember):MainActivity.kt#9igjgp");
            boolean zChangedInstance6 = composer.changedInstance(coroutineScope) | composer.changed(drawerState);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MainActivityKt.RadinAuthenticatedShell$lambda$8$5$0(coroutineScope, drawerState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinDrawerKt.RadinDrawerContent(z, assistantName, str, zIsAdmin, str2, listRadinAuthenticatedShell$lambda$3, strRadinAuthenticatedShell$lambda$4, function1, function2, function0, function3, function4, (Function0) objRememberedValue6, composer, 0, 0, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$0$0(RadinViewModel radinViewModel, AppScreen it) {
        Intrinsics.checkNotNullParameter(it, "it");
        RadinViewModel.navigateTo$default(radinViewModel, it, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$1$0(RadinViewModel radinViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        radinViewModel.openConversation(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.startNewChat$default(radinViewModel, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$3$0(RadinViewModel radinViewModel, String id, String title) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(title, "title");
        radinViewModel.renameConversation(id, title);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$4$0(RadinViewModel radinViewModel, String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        radinViewModel.deleteConversation(id);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$8$5$0(CoroutineScope coroutineScope, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$RadinAuthenticatedShell$2$6$1$1(drawerState, null), 3, null);
        return Unit.INSTANCE;
    }

    static final Unit RadinAuthenticatedShell$lambda$9(SnackbarHostState snackbarHostState, State state, final RadinViewModel radinViewModel, final CoroutineScope coroutineScope, final DrawerState drawerState, final String str, final String str2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C207@8394L3535:MainActivity.kt#to5c3");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(995845974, i, -1, "com.example.RadinAuthenticatedShell.<anonymous> (MainActivity.kt:207)");
            }
            Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor);
            } else {
                composer.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1768978647, "C208@8510L3143,208@8447L3206,244@11667L252:MainActivity.kt#to5c3");
            CrossfadeKt.Crossfade(RadinAuthenticatedShell$lambda$2(state), (Modifier) null, (FiniteAnimationSpec<Float>) null, "radin_screen", ComposableLambdaKt.rememberComposableLambda(390347424, true, new Function3() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0(radinViewModel, coroutineScope, drawerState, str, str2, (AppScreen) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 27648, 6);
            SnackbarHostKt.SnackbarHost(snackbarHostState, PaddingKt.m1051paddingqDBjuR0$default(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter())), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(86.0f), 7, null), null, composer, 6, 4);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0(final RadinViewModel radinViewModel, final CoroutineScope coroutineScope, final DrawerState drawerState, String str, String str2, AppScreen screen, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(screen, "screen");
        ComposerKt.sourceInformation(composer, "CN(screen):MainActivity.kt#to5c3");
        if ((i & 6) == 0) {
            i |= composer.changed(screen.ordinal()) ? 4 : 2;
        }
        if (!composer.shouldExecute((i & 19) != 18, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(390347424, i, -1, "com.example.RadinAuthenticatedShell.<anonymous>.<anonymous>.<anonymous> (MainActivity.kt:209)");
            }
            switch (WhenMappings.$EnumSwitchMapping$0[screen.ordinal()]) {
                case 1:
                    composer.startReplaceGroup(1461722496);
                    ComposerKt.sourceInformation(composer, "212@8690L39,210@8592L160");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461725511, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changed(drawerState);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$0$0(coroutineScope, drawerState);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ChatScreenKt.ChatScreen(radinViewModel, (Function0) objRememberedValue, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                    break;
                case 2:
                    composer.startReplaceGroup(1461728951);
                    ComposerKt.sourceInformation(composer, "214@8824L28,214@8797L55");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461729788, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda17
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$1$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CreateHubAndStudiosKt.CreateHubScreen(radinViewModel, (Function0) objRememberedValue2, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                    break;
                case 3:
                    composer.startReplaceGroup(1461732217);
                    ComposerKt.sourceInformation(composer, "215@8928L28,215@8899L57");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461733116, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda27
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$2$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CreateHubAndStudiosKt.ImageStudioScreen(radinViewModel, (Function0) objRememberedValue3, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                    break;
                case 4:
                    composer.startReplaceGroup(1461735545);
                    ComposerKt.sourceInformation(composer, "216@9032L28,216@9003L57");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461736444, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance4 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda28
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$3$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CreateHubAndStudiosKt.VideoStudioScreen(radinViewModel, (Function0) objRememberedValue4, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                    break;
                case 5:
                    composer.startReplaceGroup(1461738873);
                    ComposerKt.sourceInformation(composer, "217@9136L28,217@9107L57");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461739772, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance5 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda29
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$4$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    CreateHubAndStudiosKt.MusicStudioScreen(radinViewModel, (Function0) objRememberedValue5, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                    break;
                case 6:
                    composer.startReplaceGroup(1461742135);
                    ComposerKt.sourceInformation(composer, "218@9236L28,218@9209L55");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461742972, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance6 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda30
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$5$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    VisionEnhanceTtsScreensKt.TtsStudioScreen(radinViewModel, (Function0) objRememberedValue6, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit6 = Unit.INSTANCE;
                    break;
                case 7:
                    composer.startReplaceGroup(1461745467);
                    ComposerKt.sourceInformation(composer, "219@9344L28,219@9313L59");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461746428, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance7 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue7 = composer.rememberedValue();
                    if (zChangedInstance7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue7 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$6$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    VisionEnhanceTtsScreensKt.EnhanceStudioScreen(radinViewModel, (Function0) objRememberedValue7, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit7 = Unit.INSTANCE;
                    break;
                case 8:
                    composer.startReplaceGroup(1461748890);
                    ComposerKt.sourceInformation(composer, "220@9450L28,220@9420L58");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461749820, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance8 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue8 = composer.rememberedValue();
                    if (zChangedInstance8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda32
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$7$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    VisionEnhanceTtsScreensKt.VisionStudioScreen(radinViewModel, (Function0) objRememberedValue8, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit8 = Unit.INSTANCE;
                    break;
                case 9:
                    composer.startReplaceGroup(1461752183);
                    ComposerKt.sourceInformation(composer, "221@9550L28,221@9523L55");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461753020, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance9 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue9 = composer.rememberedValue();
                    if (zChangedInstance9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue9 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$8$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue9);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    VoiceAndWebScreensKt.VoiceLiveScreen(radinViewModel, (Function0) objRememberedValue9, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit9 = Unit.INSTANCE;
                    break;
                case 10:
                    composer.startReplaceGroup(1461755383);
                    ComposerKt.sourceInformation(composer, "222@9650L28,222@9623L55");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461756220, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance10 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue10 = composer.rememberedValue();
                    if (zChangedInstance10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue10 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$9$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue10);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    VoiceAndWebScreensKt.WebSearchScreen(radinViewModel, (Function0) objRememberedValue10, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit10 = Unit.INSTANCE;
                    break;
                case 11:
                    composer.startReplaceGroup(1461758485);
                    ComposerKt.sourceInformation(composer, "223@9745L28,223@9720L53");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461759260, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance11 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue11 = composer.rememberedValue();
                    if (zChangedInstance11 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue11 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda6
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$10$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue11);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LibraryProjectsScreensKt.LibraryScreen(radinViewModel, (Function0) objRememberedValue11, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit11 = Unit.INSTANCE;
                    break;
                case 12:
                    composer.startReplaceGroup(1461761558);
                    ComposerKt.sourceInformation(composer, "224@9842L28,224@9816L54");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461762364, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance12 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue12 = composer.rememberedValue();
                    if (zChangedInstance12 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda7
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$11$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LibraryProjectsScreensKt.ProjectsScreen(radinViewModel, (Function0) objRememberedValue12, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit12 = Unit.INSTANCE;
                    break;
                case 13:
                    composer.startReplaceGroup(1461764893);
                    ComposerKt.sourceInformation(composer, "225@9953L28,225@9920L61");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461765916, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance13 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue13 = composer.rememberedValue();
                    if (zChangedInstance13 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue13 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$12$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue13);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LibraryProjectsScreensKt.PersonalizationScreen(radinViewModel, (Function0) objRememberedValue13, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit13 = Unit.INSTANCE;
                    break;
                case 14:
                    composer.startReplaceGroup(1461768379);
                    ComposerKt.sourceInformation(composer, "226@10060L28,226@10029L59");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461769340, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance14 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue14 = composer.rememberedValue();
                    if (zChangedInstance14 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue14 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$13$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue14);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    PersonalitiesScreensKt.PersonalitiesScreen(radinViewModel, (Function0) objRememberedValue14, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit14 = Unit.INSTANCE;
                    break;
                case 15:
                    composer.startReplaceGroup(1461771967);
                    ComposerKt.sourceInformation(composer, "227@10176L28,227@10141L63");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461773052, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance15 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue15 = composer.rememberedValue();
                    if (zChangedInstance15 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue15 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$14$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue15);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    PersonalitiesScreensKt.PersonalityEditorScreen(radinViewModel, (Function0) objRememberedValue15, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit15 = Unit.INSTANCE;
                    break;
                case 16:
                    composer.startReplaceGroup(1461775482);
                    ComposerKt.sourceInformation(composer, "228@10281L28,228@10251L58");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461776412, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance16 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue16 = composer.rememberedValue();
                    if (zChangedInstance16 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue16 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$15$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue16);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SubscriptionScreenKt.SubscriptionScreen(radinViewModel, (Function0) objRememberedValue16, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit16 = Unit.INSTANCE;
                    break;
                case 17:
                    composer.startReplaceGroup(1461778808);
                    ComposerKt.sourceInformation(composer, "229@10383L28,229@10355L56");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461779676, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance17 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue17 = composer.rememberedValue();
                    if (zChangedInstance17 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue17 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda13
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$16$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue17);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    AdminPanelScreenKt.AdminPanelScreen(radinViewModel, (Function0) objRememberedValue17, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit17 = Unit.INSTANCE;
                    break;
                case 18:
                    composer.startReplaceGroup(1461781941);
                    ComposerKt.sourceInformation(composer, "230@10478L28,230@10453L53");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461782716, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance18 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue18 = composer.rememberedValue();
                    if (zChangedInstance18 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue18 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$17$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue18);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SupportScreenKt.SupportScreen(radinViewModel, (Function0) objRememberedValue18, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit18 = Unit.INSTANCE;
                    break;
                case 19:
                    composer.startReplaceGroup(1461785112);
                    ComposerKt.sourceInformation(composer, "231@10580L28,231@10552L56");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461785980, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance19 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue19 = composer.rememberedValue();
                    if (zChangedInstance19 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue19 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda15
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$18$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue19);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LibraryProjectsScreensKt.RemoteSyncScreen(radinViewModel, (Function0) objRememberedValue19, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit19 = Unit.INSTANCE;
                    break;
                case 20:
                    composer.startReplaceGroup(1461788245);
                    ComposerKt.sourceInformation(composer, "232@10675L28,232@10650L53");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461789020, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance20 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue20 = composer.rememberedValue();
                    if (zChangedInstance20 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue20 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda16
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$19$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue20);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    LibraryProjectsScreensKt.ExploreScreen(radinViewModel, (Function0) objRememberedValue20, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit20 = Unit.INSTANCE;
                    break;
                case 21:
                    composer.startReplaceGroup(1461791350);
                    ComposerKt.sourceInformation(composer, "233@10804L28,233@10746L86");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461793148, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance21 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue21 = composer.rememberedValue();
                    if (zChangedInstance21 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue21 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda18
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$20$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue21);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.SettingsHomeScreen(radinViewModel, str, str2, (Function0) objRememberedValue21, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit21 = Unit.INSTANCE;
                    break;
                case 22:
                    composer.startReplaceGroup(1461795808);
                    ComposerKt.sourceInformation(composer, "234@10922L28,234@10886L64");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461796924, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance22 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue22 = composer.rememberedValue();
                    if (zChangedInstance22 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue22 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda19
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$21$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue22);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.AppearanceSettingsScreen(radinViewModel, (Function0) objRememberedValue22, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit22 = Unit.INSTANCE;
                    break;
                case 23:
                    composer.startReplaceGroup(1461799452);
                    ComposerKt.sourceInformation(composer, "235@11032L28,235@11000L60");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461800444, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance23 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue23 = composer.rememberedValue();
                    if (zChangedInstance23 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue23 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda20
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$22$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue23);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.ModelsSettingsScreen(radinViewModel, (Function0) objRememberedValue23, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit23 = Unit.INSTANCE;
                    break;
                case 24:
                    composer.startReplaceGroup(1461802939);
                    ComposerKt.sourceInformation(composer, "236@11140L28,236@11109L59");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461803900, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance24 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue24 = composer.rememberedValue();
                    if (zChangedInstance24 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue24 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda21
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$23$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue24);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.UsageSettingsScreen(radinViewModel, (Function0) objRememberedValue24, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit24 = Unit.INSTANCE;
                    break;
                case 25:
                    composer.startReplaceGroup(1461806395);
                    ComposerKt.sourceInformation(composer, "237@11248L28,237@11217L59");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461807356, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance25 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue25 = composer.rememberedValue();
                    if (zChangedInstance25 || objRememberedValue25 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue25 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda23
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$24$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue25);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.VoiceSettingsScreen(radinViewModel, (Function0) objRememberedValue25, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit25 = Unit.INSTANCE;
                    break;
                case 26:
                    composer.startReplaceGroup(1461810114);
                    ComposerKt.sourceInformation(composer, "238@11371L28,238@11333L66");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461811292, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance26 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue26 = composer.rememberedValue();
                    if (zChangedInstance26 || objRememberedValue26 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue26 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda24
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$25$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue26);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.NotificationSettingsScreen(radinViewModel, (Function0) objRememberedValue26, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit26 = Unit.INSTANCE;
                    break;
                case 27:
                    composer.startReplaceGroup(1461813886);
                    ComposerKt.sourceInformation(composer, "239@11485L28,239@11451L62");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461814940, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance27 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue27 = composer.rememberedValue();
                    if (zChangedInstance27 || objRememberedValue27 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue27 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda25
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$26$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue27);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.SecuritySettingsScreen(radinViewModel, (Function0) objRememberedValue27, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit27 = Unit.INSTANCE;
                    break;
                case 28:
                    composer.startReplaceGroup(1461817435);
                    ComposerKt.sourceInformation(composer, "240@11593L28,240@11562L59");
                    ComposerKt.sourceInformationMarkerStart(composer, 1461818396, "CC(remember):MainActivity.kt#9igjgp");
                    boolean zChangedInstance28 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue28 = composer.rememberedValue();
                    if (zChangedInstance28 || objRememberedValue28 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue28 = new Function0() { // from class: com.example.MainActivityKt$$ExternalSyntheticLambda26
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return MainActivityKt.RadinAuthenticatedShell$lambda$9$0$0$27$0(radinViewModel);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue28);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    SettingsScreensKt.AboutSettingsScreen(radinViewModel, (Function0) objRememberedValue28, composer, RadinViewModel.$stable);
                    composer.endReplaceGroup();
                    Unit unit28 = Unit.INSTANCE;
                    break;
                default:
                    composer.startReplaceGroup(1461723709);
                    composer.endReplaceGroup();
                    throw new NoWhenBranchMatchedException();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$0$0(CoroutineScope coroutineScope, DrawerState drawerState) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new MainActivityKt$RadinAuthenticatedShell$3$1$1$1$1$1(drawerState, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$1$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$2$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$3$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$4$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$5$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$6$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$7$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$8$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$9$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$10$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$11$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$12$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$13$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$14$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$15$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$16$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$17$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$18$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$19$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$20$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$21$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$22$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$23$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$24$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$25$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$26$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinAuthenticatedShell$lambda$9$0$0$27$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateBack();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinSettings RadinRootApp$lambda$1(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings RadinAuthenticatedShell$lambda$1(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final AppScreen RadinAuthenticatedShell$lambda$2(State<? extends AppScreen> state) {
        return state.getValue();
    }

    private static final List<ConversationEntity> RadinAuthenticatedShell$lambda$3(State<? extends List<ConversationEntity>> state) {
        return state.getValue();
    }

    private static final String RadinAuthenticatedShell$lambda$4(State<String> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String RadinAuthenticatedShell$lambda$5(State<String> state) {
        return state.getValue();
    }

    private static final DualModelQuotaSnapshot RadinAuthenticatedShell$lambda$6(State<DualModelQuotaSnapshot> state) {
        return state.getValue();
    }
}
