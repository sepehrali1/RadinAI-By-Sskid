package com.example.ui.screens;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.layout.WindowInsetsPadding_androidKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.automirrored.rounded.LogoutKt;
import androidx.compose.material.icons.outlined.AdminPanelSettingsKt;
import androidx.compose.material.icons.outlined.AnalyticsKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.DeleteForeverKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.GroupsKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.LockKt;
import androidx.compose.material.icons.outlined.MemoryKt;
import androidx.compose.material.icons.outlined.NotificationsKt;
import androidx.compose.material.icons.outlined.PaletteKt;
import androidx.compose.material.icons.outlined.PersonKt;
import androidx.compose.material.icons.outlined.SupportAgentKt;
import androidx.compose.material.icons.outlined.SyncKt;
import androidx.compose.material.icons.outlined.TuneKt;
import androidx.compose.material.icons.outlined.WorkspacePremiumKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.EffectsKt;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.credentials.CredentialManager;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.data.local.RadinSettings;
import com.example.data.model.AppScreen;
import com.example.data.model.DualModelQuotaSnapshot;
import com.example.data.remote.AvailableModelInfo;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinAccent;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.util.GoogleAuthHelperKt;
import com.example.viewmodel.RadinViewModel;
import java.util.Arrays;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: SettingsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00004\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001aG\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\t\u001a5\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0014\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0015\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00010\bH\u0007b\u0002\b\nb\f\b\u000b\u0012\b\b\f\u0012\u0004\b\b(\r¢\u0006\u0002\u0010\u000f¨\u0006\u0016²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u001aX\u008a\u0084\u0002²\u0006\n\u0010\u001b\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0018X\u008a\u0084\u0002"}, d2 = {"SettingsHomeScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "userDisplayName", "", "userEmail", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AppearanceSettingsScreen", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "ModelsSettingsScreen", "UsageSettingsScreen", "VoiceSettingsScreen", "NotificationSettingsScreen", "SecuritySettingsScreen", "AboutSettingsScreen", "app", "settings", "Lcom/example/data/local/RadinSettings;", "dualQuota", "Lcom/example/data/model/DualModelQuotaSnapshot;", "search"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SettingsScreensKt {
    static final Unit AboutSettingsScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        AboutSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AppearanceSettingsScreen$lambda$3(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        AppearanceSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ModelsSettingsScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        ModelsSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit NotificationSettingsScreen$lambda$3(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        NotificationSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SecuritySettingsScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        SecuritySettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit SettingsHomeScreen$lambda$7(RadinViewModel radinViewModel, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        SettingsHomeScreen(radinViewModel, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit UsageSettingsScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        UsageSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VoiceSettingsScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        VoiceSettingsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void SettingsHomeScreen(final RadinViewModel viewModel, final String userDisplayName, final String str, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(userDisplayName, "userDisplayName");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1716778776);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SettingsHomeScreen)N(viewModel,userDisplayName,userEmail,onBack)100@4677L28,101@4737L7,102@4761L24,103@4825L29,104@4896L29,106@5000L7,107@5026L31,115@5294L11,112@5196L15869:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(userDisplayName) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1716778776, i2, -1, "com.example.ui.screens.SettingsHomeScreen (SettingsScreens.kt:99)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, (i2 >> 6) & 112, 1);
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
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getDualQuota(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(SettingsHomeScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 556977751, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 660245241, "C117@5335L14677,351@20168L11,360@20584L475,349@20092L967:SettingsScreens.kt#2thlc2");
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1826087350, "C126@5688L357,123@5545L515,139@6186L21,136@6074L13928:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "تنظیمات" : "Settings", null, onBack, ComposableLambdaKt.rememberComposableLambda(956701955, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$0(zAreEqual, viewModel, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), null, composerStartRestartGroup, ((i2 >> 3) & 896) | 3072, 18);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(16.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1183012143, "C144@6464L2831,144@6444L2851,190@9417L5299,190@9397L5319,267@14851L5079,267@14831L5099,344@19947L41:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(332040511, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$0(userDisplayName, str, zAreEqual, viewModel, radinExtraColors, context, coroutineScope, mutableState, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(1889563894, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda58
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1(zAreEqual, radinExtraColors, viewModel, mutableState, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(433150839, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda59
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2(zAreEqual, viewModel, radinExtraColors, coroutineScope, mutableState, stateCollectAsStateWithLifecycle, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(84.0f)), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomCenter()), 0.0f, 1, null))), Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f)), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, Dp.m8124constructorimpl(4.0f), null, ComposableLambdaKt.rememberComposableLambda(527129209, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda60
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$1(mutableState, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12779520, 88);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda61
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$7(viewModel, userDisplayName, str, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String SettingsHomeScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean SettingsHomeScreen$matches(MutableState<String> mutableState, String... strArr) {
        if (!StringsKt.isBlank(SettingsHomeScreen$lambda$3(mutableState))) {
            for (String str : strArr) {
                if (!StringsKt.contains((CharSequence) str, (CharSequence) SettingsHomeScreen$lambda$3(mutableState), true)) {
                }
            }
            return false;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$0(boolean z, final RadinViewModel radinViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C130@5896L50,127@5710L317:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(956701955, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:127)");
            }
            ImageVector info = InfoKt.getInfo(Icons.Outlined.INSTANCE);
            String str = z ? "درباره" : "About";
            ComposerKt.sourceInformationMarkerStart(composer, 267584117, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8675FloatingCircleButtonV9fs2A(info, str, (Function0) objRememberedValue, "settings_info_button", null, 0L, composer, 3072, 48);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$0$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_ABOUT, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$0(String str, String str2, boolean z, final RadinViewModel radinViewModel, RadinExtraColors radinExtraColors, final Context context, final CoroutineScope coroutineScope, MutableState mutableState, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        String str3;
        Object obj;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer2, "C158@7328L113,173@8293L113:SettingsScreens.kt#2thlc2");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(332040511, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:145)");
            }
            String[] strArr = new String[4];
            strArr[0] = "account";
            strArr[1] = "حساب";
            strArr[2] = str;
            strArr[3] = str2 == null ? "" : str2;
            if (SettingsHomeScreen$matches(mutableState, strArr)) {
                composer2.startReplaceGroup(509295060);
                ComposerKt.sourceInformation(composer2, "151@6909L53,146@6582L703");
                ImageVector person = PersonKt.getPerson(Icons.Outlined.INSTANCE);
                String str4 = z ? "حساب کاربری" : "Account";
                String str5 = str2 == null ? str : str2;
                String strTake = StringsKt.take(str, 16);
                ComposerKt.sourceInformationMarkerStart(composer2, 1263365460, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(radinViewModel);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$0$0$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str3 = "CC(remember):SettingsScreens.kt#9igjgp";
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(person, str4, str5, strTake, 0L, (Function0) objRememberedValue, "settings_account_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$610513388$app(), composer, 14155776, 16);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                str3 = "CC(remember):SettingsScreens.kt#9igjgp";
                composer2.startReplaceGroup(510016771);
                composer2.endReplaceGroup();
            }
            DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), 0.0f, r8, null), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
            if (SettingsHomeScreen$matches(mutableState, "switch", "تغییر حساب", "خروج", "sync")) {
                composer2.startReplaceGroup(510246574);
                ComposerKt.sourceInformation(composer2, "163@7754L170,160@7541L709");
                ImageVector sync = SyncKt.getSync(Icons.Outlined.INSTANCE);
                String str6 = z ? "تغییر حساب / همگام\u200cسازی" : "Switch Account / Sync";
                ComposerKt.sourceInformationMarkerStart(composer2, 1263392617, str3);
                boolean zChangedInstance2 = composer2.changedInstance(context) | composer2.changedInstance(coroutineScope);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$0$1$0(context, coroutineScope);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                obj = null;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(sync, str6, null, null, 0L, (Function0) objRememberedValue2, "settings_switch_account", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$655928469$app(), composer, 14155776, 28);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                obj = null;
                composer2.startReplaceGroup(510974051);
                composer2.endReplaceGroup();
            }
            DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), 0.0f, r8, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
            if (SettingsHomeScreen$matches(mutableState, "models", "gemini", "مدل", "سرعت")) {
                composer2.startReplaceGroup(511200289);
                ComposerKt.sourceInformation(composer2, "180@8882L51,175@8501L754");
                ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
                String str7 = z ? "مدل\u200cهای فعال Gemini" : "Available Gemini Models";
                String str8 = z ? "مشاهده فهرست واقعی مدل\u200cها" : "Inspect active model IDs";
                long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composer2, 1263428594, str3);
                boolean zChangedInstance3 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda70
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$0$2$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(autoAwesome, str7, str8, null, jM8900getAccent0d7_KjU, (Function0) objRememberedValue3, "settings_models_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1512578612$app(), composer2, 14155776, 8);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(511971011);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$0$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_SECURITY, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$0$1$0(Context context, CoroutineScope coroutineScope) {
        GoogleAuthHelperKt.performGoogleSignOut$default(CredentialManager.INSTANCE.create(context), coroutineScope, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$0$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_MODELS, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:101:0x0405  */
    /* JADX WARN: Code duplicated, block: B:68:0x02c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:71:0x02df  */
    /* JADX WARN: Code duplicated, block: B:73:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:74:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:79:0x0308  */
    /* JADX WARN: Code duplicated, block: B:81:0x0355  */
    /* JADX WARN: Code duplicated, block: B:84:0x037a  */
    /* JADX WARN: Code duplicated, block: B:86:0x0397  */
    /* JADX WARN: Code duplicated, block: B:87:0x039d  */
    /* JADX WARN: Code duplicated, block: B:90:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:91:0x03af  */
    /* JADX WARN: Code duplicated, block: B:96:0x03d1  */
    /* JADX WARN: Code duplicated, block: B:98:0x03f6  */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1(boolean z, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, MutableState mutableState, State state, State state2, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        char c;
        int i2;
        String str;
        Object obj;
        float f;
        String str2;
        char c2;
        String str3;
        String[] strArr;
        String str4;
        String[] strArr2;
        StringBuilder sb;
        String str5;
        boolean zChangedInstance;
        Object objRememberedValue;
        String str6;
        String str7;
        boolean zChangedInstance2;
        Object objRememberedValue2;
        String str8;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer2, "C:SettingsScreens.kt#2thlc2");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1889563894, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:191)");
            }
            if (SettingsHomeScreen$matches(mutableState, "subscription", "trial", "quota", "اشتراک", "سهمیه", "کد معرف")) {
                composer2.startReplaceGroup(-2138246364);
                ComposerKt.sourceInformation(composer2, "201@10204L48,192@9542L1038,207@10605L113");
                ImageVector workspacePremium = WorkspacePremiumKt.getWorkspacePremium(Icons.Outlined.INSTANCE);
                String str9 = z ? "اشتراک و سهمیه چرخشی" : "Subscription & Dual Quota";
                if (SettingsHomeScreen$lambda$1(state).isUnlimited()) {
                    str8 = z ? "اشتراک نامحدود فعال" : "Unlimited active";
                } else {
                    str8 = z ? "دوره آزمایشی ۵ روزه و کد معرف" : "5-day trial & referral code";
                }
                long jColor = SettingsHomeScreen$lambda$1(state).isUnlimited() ? ColorKt.Color(4279286145L) : radinExtraColors.m8900getAccent0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composer2, -900238842, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda50
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$0$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                long j = jColor;
                f = 0.0f;
                i2 = 2;
                str = "CC(remember):SettingsScreens.kt#9igjgp";
                c = 6;
                obj = null;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(workspacePremium, str9, str8, null, j, (Function0) objRememberedValue3, "settings_subscription_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8735getLambda$1080940957$app(), composer2, 14155776, 8);
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), 0.0f, 2, null), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                c = 6;
                i2 = 2;
                str = "CC(remember):SettingsScreens.kt#9igjgp";
                obj = null;
                f = 0.0f;
                composer2.startReplaceGroup(-2137070100);
                composer2.endReplaceGroup();
            }
            String[] strArr3 = new String[3];
            strArr3[r14] = "personalities";
            strArr3[r15] = "شخصیت";
            strArr3[i2] = "persona";
            if (SettingsHomeScreen$matches(mutableState, strArr3)) {
                composer2.startReplaceGroup(-2136971241);
                ComposerKt.sourceInformation(composer2, "215@11190L49,210@10837L731,221@11593L113");
                ImageVector groups = GroupsKt.getGroups(Icons.Outlined.INSTANCE);
                String str10 = z ? "۴۵+ شخصیت هوش مصنوعی و سازنده شخصیت" : "45+ AI personas & custom builder";
                long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
                String str11 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, -900207289, str11);
                boolean zChangedInstance4 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$1$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str2 = str11;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(groups, "RADIN PERSONALITIES", str10, null, jM8900getAccent0d7_KjU, (Function0) objRememberedValue4, "settings_personalities_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8740getLambda$386721076$app(), composer2, 14155824, 8);
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                str2 = str;
                composer2.startReplaceGroup(-2136090004);
                composer2.endReplaceGroup();
            }
            if (SettingsHomeScreen$lambda$1(state).isAdmin()) {
                String[] strArr4 = new String[3];
                strArr4[0] = "admin";
                strArr4[1] = "مدیریت";
                strArr4[i2] = "پنل";
                if (SettingsHomeScreen$matches(mutableState, strArr4)) {
                    composer2.startReplaceGroup(-2135981194);
                    ComposerKt.sourceInformation(composer2, "229@12199L47,224@11835L732,235@12592L113");
                    ImageVector adminPanelSettings = AdminPanelSettingsKt.getAdminPanelSettings(Icons.Outlined.INSTANCE);
                    String str12 = z ? "کاربران، سهمیه\u200cها، کدها و گزارش\u200cها" : "Users, quotas, referrals & logs";
                    long jM8901getAccentSecondary0d7_KjU = radinExtraColors.m8901getAccentSecondary0d7_KjU();
                    String str13 = str2;
                    ComposerKt.sourceInformationMarkerStart(composer2, -900175003, str13);
                    boolean zChangedInstance5 = composer2.changedInstance(radinViewModel);
                    Object objRememberedValue5 = composer2.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda52
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$2$0(radinViewModel);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    c2 = 3;
                    str3 = str13;
                    RadinWidgetsKt.m8677SettingsRowItemNpZTi58(adminPanelSettings, "RADIN ADMIN", str12, null, jM8901getAccentSecondary0d7_KjU, (Function0) objRememberedValue5, "settings_admin_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8737getLambda$1779654485$app(), composer2, 14155824, 8);
                    DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    c2 = 3;
                }
                strArr = new String[7];
                strArr[r14] = "support";
                strArr[r15] = "creator";
                strArr[i2] = "telegram";
                strArr[c2] = "پشتیبانی";
                strArr[r7] = "سازنده";
                strArr[5] = "تلگرام";
                strArr[c] = "ارتباط";
                if (SettingsHomeScreen$matches(mutableState, strArr)) {
                    composer2.startReplaceGroup(-2134960891);
                    ComposerKt.sourceInformation(composer2, "243@13246L43,238@12863L749,249@13637L113");
                    ImageVector supportAgent = SupportAgentKt.getSupportAgent(Icons.Outlined.INSTANCE);
                    if (z) {
                        str6 = "پشتیبانی (SUPPORT)";
                    } else {
                        str6 = "SUPPORT";
                    }
                    if (z) {
                        str7 = "سازنده، هویت رسمی و ارتباط در تلگرام";
                    } else {
                        str7 = "Creator info & Telegram contact";
                    }
                    long jM8900getAccent0d7_KjU2 = radinExtraColors.m8900getAccent0d7_KjU();
                    String str14 = str3;
                    ComposerKt.sourceInformationMarkerStart(composer2, -900141503, str14);
                    zChangedInstance2 = composer2.changedInstance(radinViewModel);
                    objRememberedValue2 = composer2.rememberedValue();
                    if (!zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda53
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$3$0(radinViewModel);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    str4 = str14;
                    RadinWidgetsKt.m8677SettingsRowItemNpZTi58(supportAgent, str6, str7, null, jM8900getAccent0d7_KjU2, (Function0) objRememberedValue2, "settings_support_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1122379402$app(), composer2, 14155776, 8);
                    DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    str4 = str3;
                    composer2.startReplaceGroup(-2134062356);
                    composer2.endReplaceGroup();
                }
                strArr2 = new String[4];
                strArr2[r14] = "personalization";
                strArr2[r15] = "شخصی";
                strArr2[i2] = "حافظه";
                strArr2[c2] = "custom";
                if (SettingsHomeScreen$matches(mutableState, strArr2)) {
                    composer2.startReplaceGroup(-2133956770);
                    ComposerKt.sourceInformation(composer2, "257@14294L51,252@13878L798");
                    ImageVector tune = TuneKt.getTune(Icons.Outlined.INSTANCE);
                    String assistantName = SettingsHomeScreen$lambda$0(state2).getAssistantName();
                    if (z) {
                        sb = new StringBuilder("سفارشی\u200cسازی ");
                    } else {
                        sb = new StringBuilder("Personalize ");
                    }
                    String string = sb.append(assistantName).toString();
                    if (z) {
                        str5 = "شخصیت، لحن، حافظه و دستورالعمل\u200cها";
                    } else {
                        str5 = "Tone, instructions, memory";
                    }
                    long jM8900getAccent0d7_KjU3 = radinExtraColors.m8900getAccent0d7_KjU();
                    ComposerKt.sourceInformationMarkerStart(composer2, -900107959, str4);
                    zChangedInstance = composer2.changedInstance(radinViewModel);
                    objRememberedValue = composer2.rememberedValue();
                    if (!zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$4$0(radinViewModel);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    RadinWidgetsKt.m8677SettingsRowItemNpZTi58(tune, string, str5, null, jM8900getAccent0d7_KjU3, (Function0) objRememberedValue, "settings_personalization_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8738getLambda$270554007$app(), composer, 14155776, 8);
                    composer.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-2133143764);
                    composer2.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                c2 = 3;
            }
            str3 = str2;
            composer2.startReplaceGroup(-2135098996);
            composer2.endReplaceGroup();
            strArr = new String[7];
            strArr[r14] = "support";
            strArr[r15] = "creator";
            strArr[i2] = "telegram";
            strArr[c2] = "پشتیبانی";
            strArr[r7] = "سازنده";
            strArr[5] = "تلگرام";
            strArr[c] = "ارتباط";
            if (SettingsHomeScreen$matches(mutableState, strArr)) {
                composer2.startReplaceGroup(-2134960891);
                ComposerKt.sourceInformation(composer2, "243@13246L43,238@12863L749,249@13637L113");
                ImageVector supportAgent2 = SupportAgentKt.getSupportAgent(Icons.Outlined.INSTANCE);
                if (z) {
                    str6 = "پشتیبانی (SUPPORT)";
                } else {
                    str6 = "SUPPORT";
                }
                if (z) {
                    str7 = "سازنده، هویت رسمی و ارتباط در تلگرام";
                } else {
                    str7 = "Creator info & Telegram contact";
                }
                long jM8900getAccent0d7_KjU4 = radinExtraColors.m8900getAccent0d7_KjU();
                String str15 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, -900141503, str15);
                zChangedInstance2 = composer2.changedInstance(radinViewModel);
                objRememberedValue2 = composer2.rememberedValue();
                if (!zChangedInstance2) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda53
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$3$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda53
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$3$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str4 = str15;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(supportAgent2, str6, str7, null, jM8900getAccent0d7_KjU4, (Function0) objRememberedValue2, "settings_support_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1122379402$app(), composer2, 14155776, 8);
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                str4 = str3;
                composer2.startReplaceGroup(-2134062356);
                composer2.endReplaceGroup();
            }
            strArr2 = new String[4];
            strArr2[r14] = "personalization";
            strArr2[r15] = "شخصی";
            strArr2[i2] = "حافظه";
            strArr2[c2] = "custom";
            if (SettingsHomeScreen$matches(mutableState, strArr2)) {
                composer2.startReplaceGroup(-2133956770);
                ComposerKt.sourceInformation(composer2, "257@14294L51,252@13878L798");
                ImageVector tune2 = TuneKt.getTune(Icons.Outlined.INSTANCE);
                String assistantName2 = SettingsHomeScreen$lambda$0(state2).getAssistantName();
                if (z) {
                    sb = new StringBuilder("سفارشی\u200cسازی ");
                } else {
                    sb = new StringBuilder("Personalize ");
                }
                String string2 = sb.append(assistantName2).toString();
                if (z) {
                    str5 = "شخصیت، لحن، حافظه و دستورالعمل\u200cها";
                } else {
                    str5 = "Tone, instructions, memory";
                }
                long jM8900getAccent0d7_KjU5 = radinExtraColors.m8900getAccent0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composer2, -900107959, str4);
                zChangedInstance = composer2.changedInstance(radinViewModel);
                objRememberedValue = composer2.rememberedValue();
                if (!zChangedInstance) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$4$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$1$4$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(tune2, string2, str5, null, jM8900getAccent0d7_KjU5, (Function0) objRememberedValue, "settings_personalization_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8738getLambda$270554007$app(), composer, 14155776, 8);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-2133143764);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SUBSCRIPTION, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1$1$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.PERSONALITIES, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.ADMIN_PANEL, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1$3$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SUPPORT, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$1$4$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.PERSONALIZATION, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2(final boolean z, final RadinViewModel radinViewModel, RadinExtraColors radinExtraColors, final CoroutineScope coroutineScope, MutableState mutableState, State state, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Object obj;
        int i2;
        float f;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer2, "C:SettingsScreens.kt#2thlc2");
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(433150839, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:268)");
            }
            if (SettingsHomeScreen$matches(mutableState, "appearance", "theme", "ظاهر", "رنگ", "تم")) {
                composer2.startReplaceGroup(1914993301);
                ComposerKt.sourceInformation(composer2, "273@15275L55,269@14956L700,279@15681L113");
                ImageVector palette = PaletteKt.getPalette(Icons.Outlined.INSTANCE);
                String str6 = z ? "ظاهر و تم" : "Appearance";
                String str7 = z ? "رنگ نئونی، فونت، پس\u200cزمینه و پیش\u200cنمایش" : "Theme, accent, font, wallpaper";
                ComposerKt.sourceInformationMarkerStart(composer2, -353857810, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance = composer2.changedInstance(radinViewModel);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda25
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$0$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                obj = null;
                str = "CC(remember):SettingsScreens.kt#9igjgp";
                i2 = 2;
                f = 0.0f;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(palette, str6, str7, null, 0L, (Function0) objRememberedValue, "settings_appearance_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1757613284$app(), composer, 14155776, 24);
                composer2 = composer;
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), 0.0f, 2, null), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
                composer2.endReplaceGroup();
            } else {
                obj = null;
                i2 = 2;
                f = 0.0f;
                str = "CC(remember):SettingsScreens.kt#9igjgp";
                composer2.startReplaceGroup(1915844747);
                composer2.endReplaceGroup();
            }
            String[] strArr = new String[5];
            strArr[0] = "language";
            strArr[1] = "زبان";
            strArr[i2] = "فارسی";
            strArr[3] = "english";
            strArr[4] = "rtl";
            if (SettingsHomeScreen$matches(mutableState, strArr)) {
                composer2.startReplaceGroup(1915948969);
                ComposerKt.sourceInformation(composer2, "286@16204L210,282@15923L584,293@16532L113");
                ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
                String str8 = z ? "زبان برنامه" : "Language";
                String str9 = z ? "فارسی (RTL)" : "English (LTR)";
                String str10 = str;
                ComposerKt.sourceInformationMarkerStart(composer2, -353827927, str10);
                boolean zChangedInstance2 = composer2.changedInstance(coroutineScope) | composer2.changedInstance(radinViewModel) | composer2.changed(z);
                Object objRememberedValue2 = composer2.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$1$0(coroutineScope, radinViewModel, z);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str2 = str10;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(language, str8, null, str9, 0L, (Function0) objRememberedValue2, "settings_language_toggle", null, composer, 1572864, 148);
                composer2 = composer;
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
                composer2.endReplaceGroup();
            } else {
                str2 = str;
                composer2.startReplaceGroup(1916688939);
                composer2.endReplaceGroup();
            }
            String[] strArr2 = new String[3];
            strArr2[0] = "usage";
            strArr2[1] = "مصرف";
            strArr2[i2] = "آمار";
            if (SettingsHomeScreen$matches(mutableState, strArr2)) {
                composer2.startReplaceGroup(1916773321);
                ComposerKt.sourceInformation(composer2, "300@17029L50,296@16752L648,306@17425L113");
                ImageVector analytics = AnalyticsKt.getAnalytics(Icons.Outlined.INSTANCE);
                String str11 = z ? "میزان استفاده" : "Usage & Limits";
                String strValueOf = String.valueOf(SettingsHomeScreen$lambda$0(state).getTotalChatRequests());
                String str12 = str2;
                ComposerKt.sourceInformationMarkerStart(composer2, -353801687, str12);
                boolean zChangedInstance3 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue3 = composer2.rememberedValue();
                if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda27
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$2$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str3 = str12;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(analytics, str11, null, strValueOf, 0L, (Function0) objRememberedValue3, "settings_usage_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1058899756$app(), composer, 14155776, 20);
                composer2 = composer;
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
                composer2.endReplaceGroup();
            } else {
                str3 = str2;
                composer2.startReplaceGroup(1917574795);
                composer2.endReplaceGroup();
            }
            String[] strArr3 = new String[i2];
            strArr3[0] = "notifications";
            strArr3[1] = "اعلان";
            if (SettingsHomeScreen$matches(mutableState, strArr3)) {
                composer2.startReplaceGroup(1917658247);
                ComposerKt.sourceInformation(composer2, "312@17845L58,309@17646L586,318@18257L113");
                ImageVector notifications = NotificationsKt.getNotifications(Icons.Outlined.INSTANCE);
                String str13 = z ? "اعلان\u200cها" : "Notifications";
                String str14 = str3;
                ComposerKt.sourceInformationMarkerStart(composer2, -353775567, str14);
                boolean zChangedInstance4 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue4 = composer2.rememberedValue();
                if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda28
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$3$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str4 = str14;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(notifications, str13, null, null, 0L, (Function0) objRememberedValue4, "settings_notifications_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8739getLambda$334033653$app(), composer, 14155776, 28);
                composer2 = composer;
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
                composer2.endReplaceGroup();
            } else {
                str4 = str3;
                composer2.startReplaceGroup(1918400139);
                composer2.endReplaceGroup();
            }
            String[] strArr4 = new String[3];
            strArr4[0] = "voice";
            strArr4[1] = "صدا";
            strArr4[i2] = "گوینده";
            if (SettingsHomeScreen$matches(mutableState, strArr4)) {
                composer2.startReplaceGroup(1918483095);
                ComposerKt.sourceInformation(composer2, "324@18677L50,321@18478L570,330@19073L113");
                ImageVector graphicEq = GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
                String str15 = z ? "صدا و گفتار" : "Voice & Speech";
                String str16 = str4;
                ComposerKt.sourceInformationMarkerStart(composer2, -353748951, str16);
                boolean zChangedInstance5 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue5 = composer2.rememberedValue();
                if (zChangedInstance5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$4$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                str5 = str16;
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(graphicEq, str15, null, null, 0L, (Function0) objRememberedValue5, "settings_voice_row", ComposableSingletons$SettingsScreensKt.INSTANCE.m8736getLambda$1726967062$app(), composer, 14155776, 28);
                composer2 = composer;
                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f), f, i2, obj), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), composer2, 6, 2);
                composer2.endReplaceGroup();
            } else {
                str5 = str4;
                composer2.startReplaceGroup(1919209611);
                composer2.endReplaceGroup();
            }
            String[] strArr5 = new String[4];
            strArr5[0] = "security";
            strArr5[1] = "privacy";
            strArr5[i2] = "امنیت";
            strArr5[3] = "حریم";
            if (SettingsHomeScreen$matches(mutableState, strArr5)) {
                composer2.startReplaceGroup(1919302549);
                ComposerKt.sourceInformation(composer2, "336@19513L53,333@19308L582");
                ImageVector lock = LockKt.getLock(Icons.Outlined.INSTANCE);
                String str17 = z ? "امنیت و حریم خصوصی" : "Security & Privacy";
                ComposerKt.sourceInformationMarkerStart(composer2, -353722196, str5);
                boolean zChangedInstance6 = composer2.changedInstance(radinViewModel);
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChangedInstance6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.SettingsHomeScreen$lambda$6$0$1$2$5$0(radinViewModel);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                RadinWidgetsKt.m8677SettingsRowItemNpZTi58(lock, str17, null, null, 0L, (Function0) objRememberedValue6, "settings_security_row", ComposableSingletons$SettingsScreensKt.INSTANCE.getLambda$1175066825$app(), composer, 14155776, 28);
                composer.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1919907979);
                composer2.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_APPEARANCE, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$1$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$SettingsHomeScreen$1$1$2$3$2$1$1(radinViewModel, z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_USAGE, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$3$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_NOTIFICATIONS, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$4$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_VOICE, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$0$1$2$5$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SETTINGS_SECURITY, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$1(final MutableState mutableState, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C363@20681L15,364@20728L59,361@20598L451:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(527129209, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous> (SettingsScreens.kt:361)");
            }
            String strSettingsHomeScreen$lambda$3 = SettingsHomeScreen$lambda$3(mutableState);
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "settings_search_input");
            ComposerKt.sourceInformationMarkerStart(composer, -234967960, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.SettingsHomeScreen$lambda$6$1$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strSettingsHomeScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1090165152, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.SettingsHomeScreen$lambda$6$1$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$SettingsScreensKt.INSTANCE.m8741getLambda$98627422$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) circleShape, (TextFieldColors) null, composer, 817889712, 12582912, 0, 6159736);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$1$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SettingsHomeScreen$lambda$6$1$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C364@20730L55:SettingsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1090165152, i, -1, "com.example.ui.screens.SettingsHomeScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:364)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجوی تنظیمات" : "Search settings", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:105:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:108:0x04ff  */
    /* JADX WARN: Code duplicated, block: B:305:0x0509 A[SYNTHETIC] */
    public static final void AppearanceSettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        final RadinViewModel radinViewModel;
        final RadinViewModel radinViewModel2;
        boolean z;
        boolean zChanged;
        Object objRememberedValue;
        String str;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-527237101);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AppearanceSettingsScreen)N(viewModel,onBack)379@21174L28,380@21219L24,381@21283L29,383@21387L7,387@21513L116,385@21422L207,396@21736L11,393@21635L6685:SettingsScreens.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            radinViewModel = viewModel;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-527237101, i2, -1, "com.example.ui.screens.AppearanceSettingsScreen (SettingsScreens.kt:378)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(AppearanceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 131300807, "CC(remember):SettingsScreens.kt#9igjgp");
            int i3 = i2 & 14;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | (i3 == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel)));
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$1$0(coroutineScope, viewModel, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) objRememberedValue3, composerStartRestartGroup, 0);
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 792267447, "C400@21847L218,408@22177L21,405@22074L6240:SettingsScreens.kt#2thlc2");
            int i4 = i2;
            CoroutineScope coroutineScope2 = coroutineScope;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "تنظیمات ظاهری" : "Appearance", zAreEqual ? "ذخیره خودکار در DataStore" : "Persisted automatically", onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 24);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 136518354, "C415@22482L11,419@22728L898,413@22366L1260,440@23696L10,440@23640L78,441@23731L522,451@24339L10,451@24267L94,453@24432L21,452@24374L717,468@25162L10,468@25105L79,469@25197L480,479@25812L10,479@25691L143,482@25931L61,480@25847L203,486@26136L10,486@26064L94,487@26171L460,497@26766L10,497@26645L143,500@26886L62,498@26801L204,504@27019L488,516@27521L729,531@28263L41:SettingsScreens.kt#2thlc2");
            State state = stateCollectAsStateWithLifecycle;
            boolean z2 = zAreEqual;
            ManagedActivityResultLauncher managedActivityResultLauncher = managedActivityResultLauncherRememberLauncherForActivityResult;
            boolean z3 = true;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.5f), radinExtraColors.m8900getAccent0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp())), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1529746586, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$0(zAreEqual, radinExtraColors, stateCollectAsStateWithLifecycle, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            TextKt.m3156TextNvy7gAk(z2 ? "تم" : "Theme", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Composer composer2 = composerStartRestartGroup;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            String str2 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor3);
            } else {
                composer2.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str3 = "C:SettingsScreens.kt#2thlc2";
            ComposerKt.sourceInformationMarkerStart(composer2, -1692161266, "C:SettingsScreens.kt#2thlc2");
            composer2.startReplaceGroup(361060334);
            ComposerKt.sourceInformation(composer2, "*445@24090L61,446@24185L13,443@23983L238");
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("dark", z2 ? "تاریک" : "Dark");
            pairArr[1] = TuplesKt.to("light", z2 ? "روشن" : "Light");
            pairArr[2] = TuplesKt.to("system", z2 ? "سیستم" : "System");
            for (Pair pair : CollectionsKt.listOf((Object[]) pairArr)) {
                final String str4 = (String) pair.component1();
                final String str5 = (String) pair.component2();
                boolean zAreEqual2 = Intrinsics.areEqual(AppearanceSettingsScreen$lambda$0(state).getThemeMode(), str4);
                ComposerKt.sourceInformationMarkerStart(composer2, -1409856071, "CC(remember):SettingsScreens.kt#9igjgp");
                final CoroutineScope coroutineScope3 = coroutineScope2;
                boolean zChangedInstance2 = composer2.changedInstance(coroutineScope3);
                if (i3 != 4) {
                    radinViewModel2 = viewModel;
                    if ((i4 & 8) == 0 || !composer2.changedInstance(radinViewModel2)) {
                        z = false;
                    }
                    zChanged = zChangedInstance2 | z | composer2.changed(str4);
                    State state2 = state;
                    objRememberedValue = composer2.rememberedValue();
                    if (zChanged) {
                        str = str3;
                    } else {
                        str = str3;
                        if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        Composer composer3 = composer2;
                        ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1942429015, z3, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$1(str5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), null, false, null, null, null, null, null, null, null, composer3, 384, 0, 4088);
                        str3 = str;
                        str2 = str2;
                        composer2 = composer3;
                        state = state2;
                        managedActivityResultLauncher = managedActivityResultLauncher;
                        z2 = z2;
                        z3 = true;
                        coroutineScope2 = coroutineScope3;
                    }
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$0$0(coroutineScope3, radinViewModel2, str4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer4 = composer2;
                    ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1942429015, z3, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$1(str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), null, false, null, null, null, null, null, null, null, composer4, 384, 0, 4088);
                    str3 = str;
                    str2 = str2;
                    composer2 = composer4;
                    state = state2;
                    managedActivityResultLauncher = managedActivityResultLauncher;
                    z2 = z2;
                    z3 = true;
                    coroutineScope2 = coroutineScope3;
                } else {
                    radinViewModel2 = viewModel;
                }
                z = z3;
                zChanged = zChangedInstance2 | z | composer2.changed(str4);
                State state3 = state;
                objRememberedValue = composer2.rememberedValue();
                if (zChanged) {
                    str = str3;
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer5 = composer2;
                    ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1942429015, z3, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$1(str5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), null, false, null, null, null, null, null, null, null, composer5, 384, 0, 4088);
                    str3 = str;
                    str2 = str2;
                    composer2 = composer5;
                    state = state3;
                    managedActivityResultLauncher = managedActivityResultLauncher;
                    z2 = z2;
                    z3 = true;
                    coroutineScope2 = coroutineScope3;
                } else {
                    str = str3;
                }
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$0$0(coroutineScope3, radinViewModel2, str4);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer6 = composer2;
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-1942429015, z3, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$1$0$1(str5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer6, 384, 0, 4088);
                str3 = str;
                str2 = str2;
                composer2 = composer6;
                state = state3;
                managedActivityResultLauncher = managedActivityResultLauncher;
                z2 = z2;
                z3 = true;
                coroutineScope2 = coroutineScope3;
            }
            final boolean z4 = z2;
            final ManagedActivityResultLauncher managedActivityResultLauncher2 = managedActivityResultLauncher;
            String str6 = str3;
            String str7 = str2;
            final CoroutineScope coroutineScope4 = coroutineScope2;
            State state4 = state;
            radinViewModel = viewModel;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer7 = composer2;
            TextKt.m3156TextNvy7gAk(z4 ? "رنگ اختصاصی" : "Accent Color", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelLarge(), composer7, 0, 0, 131070);
            Composer composer8 = composer7;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer8, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer8, 844473419, str7);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer8, 6);
            ComposerKt.sourceInformationMarkerStart(composer8, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer8, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer8.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer8, modifierHorizontalScroll$default);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer8.startReusableNode();
            if (composer8.getInserting()) {
                composer8.createNode(constructor4);
            } else {
                composer8.useNode();
            }
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer8);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer8, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer8, -1483420928, str6);
            composer8.startReplaceGroup(-1017682993);
            ComposerKt.sourceInformation(composer8, "*459@24723L64,460@24821L48,461@24909L127,457@24613L446");
            for (Iterator<RadinAccent> it = RadinAccent.getEntries().iterator(); it.hasNext(); it = it) {
                final RadinAccent next = it.next();
                boolean zAreEqual3 = Intrinsics.areEqual(AppearanceSettingsScreen$lambda$0(state4).getAccentId(), next.getId());
                ComposerKt.sourceInformationMarkerStart(composer8, -1951900601, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance3 = composer8.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer8.changedInstance(radinViewModel))) | composer8.changed(next.ordinal());
                Object objRememberedValue4 = composer8.rememberedValue();
                if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$2$0$0$0(coroutineScope4, radinViewModel, next);
                        }
                    };
                    composer8.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composer8);
                Composer composer9 = composer8;
                ChipKt.FilterChip(zAreEqual3, (Function0) objRememberedValue4, ComposableLambdaKt.rememberComposableLambda(-1258521830, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$2$0$1(z4, next, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer8, 54), null, false, ComposableLambdaKt.rememberComposableLambda(-654795939, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$2$0$2(next, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer8, 54), null, null, null, null, null, null, composer9, 196992, 0, 4056);
                composer8 = composer9;
            }
            composer8.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            composer8.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            Composer composer10 = composer8;
            TextKt.m3156TextNvy7gAk(z4 ? "فونت" : "Font", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer8, 6).getLabelLarge(), composer10, 0, 0, 131070);
            Composer composer11 = composer10;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer11, 844473419, str7);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer11, 6);
            ComposerKt.sourceInformationMarkerStart(composer11, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer11, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer11.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer11, companion2);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer11, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer11.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer11.startReusableNode();
            if (composer11.getInserting()) {
                composer11.createNode(constructor5);
            } else {
                composer11.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer11);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer11, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer11, -889936256, str6);
            composer11.startReplaceGroup(248389864);
            ComposerKt.sourceInformation(composer11, "*473@25513L62,474@25609L13,471@25405L240");
            for (Iterator it2 = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("vazirmatn", "Vazirmatn"), TuplesKt.to("space_grotesk", "Space"), TuplesKt.to("jetbrains_mono", "Mono")}).iterator(); it2.hasNext(); it2 = it2) {
                Pair pair2 = (Pair) it2.next();
                final String str8 = (String) pair2.component1();
                final String str9 = (String) pair2.component2();
                boolean zAreEqual4 = Intrinsics.areEqual(AppearanceSettingsScreen$lambda$0(state4).getFontChoice(), str8);
                ComposerKt.sourceInformationMarkerStart(composer11, -794658286, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance4 = composer11.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer11.changedInstance(radinViewModel))) | composer11.changed(str8);
                Object objRememberedValue5 = composer11.rememberedValue();
                if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$3$0$0$0(coroutineScope4, radinViewModel, str8);
                        }
                    };
                    composer11.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composer11);
                Composer composer12 = composer11;
                ChipKt.FilterChip(zAreEqual4, (Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(131560865, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$3$0$1(str9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer11, 54), null, false, null, null, null, null, null, null, null, composer12, 384, 0, 4088);
                composer11 = composer12;
            }
            composer11.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer11);
            ComposerKt.sourceInformationMarkerEnd(composer11);
            composer11.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer11);
            ComposerKt.sourceInformationMarkerEnd(composer11);
            ComposerKt.sourceInformationMarkerEnd(composer11);
            String str10 = z4 ? "اندازه متن" : "Font Scale";
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str11 = String.format("%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(AppearanceSettingsScreen$lambda$0(state4).getFontScale())}, 1));
            Intrinsics.checkNotNullExpressionValue(str11, "format(...)");
            Composer composer13 = composer11;
            TextKt.m3156TextNvy7gAk(str10 + ": " + str11, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer11, 6).getLabelLarge(), composer13, 0, 0, 131070);
            float fontScale = AppearanceSettingsScreen$lambda$0(state4).getFontScale();
            ComposerKt.sourceInformationMarkerStart(composer13, -826771972, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance5 = composer13.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer13.changedInstance(radinViewModel)));
            Object objRememberedValue6 = composer13.rememberedValue();
            if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$4$0(coroutineScope4, radinViewModel, ((Float) obj).floatValue());
                    }
                };
                composer13.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer13);
            SliderKt.Slider(fontScale, (Function1) objRememberedValue6, null, false, RangesKt.rangeTo(0.85f, 1.3f), 0, null, null, null, composer13, 0, 492);
            TextKt.m3156TextNvy7gAk(z4 ? "شکل دکمه\u200cها" : "Button Shape", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer13, 6).getLabelLarge(), composer13, 0, 0, 131070);
            Composer composer14 = composer13;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_8 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer14, 844473419, str7);
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer14, 6);
            ComposerKt.sourceInformationMarkerStart(composer14, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer14, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer14.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer14, companion3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer14, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer14.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer14.startReusableNode();
            if (composer14.getInserting()) {
                composer14.createNode(constructor6);
            } else {
                composer14.useNode();
            }
            Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer14);
            Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer14, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer14, -296448205, str6);
            composer14.startReplaceGroup(1514459947);
            ComposerKt.sourceInformation(composer14, "*491@26466L63,492@26563L13,489@26357L242");
            for (Pair pair3 : CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("pill", "Pill"), TuplesKt.to("rounded", "Rounded"), TuplesKt.to("sharp", "Sharp")})) {
                final String str12 = (String) pair3.component1();
                final String str13 = (String) pair3.component2();
                boolean zAreEqual5 = Intrinsics.areEqual(AppearanceSettingsScreen$lambda$0(state4).getButtonStyle(), str12);
                ComposerKt.sourceInformationMarkerStart(composer14, 471412532, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance6 = composer14.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer14.changedInstance(radinViewModel))) | composer14.changed(str12);
                Object objRememberedValue7 = composer14.rememberedValue();
                if (zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$5$0$0$0(coroutineScope4, radinViewModel, str12);
                        }
                    };
                    composer14.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer14);
                Composer composer15 = composer14;
                ChipKt.FilterChip(zAreEqual5, (Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-2016839966, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$5$0$1(str13, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer14, 54), null, false, null, null, null, null, null, null, null, composer15, 384, 0, 4088);
                composer14 = composer15;
            }
            composer14.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            composer14.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            ComposerKt.sourceInformationMarkerEnd(composer14);
            Composer composer16 = composer14;
            TextKt.m3156TextNvy7gAk((z4 ? "شفافیت پنل\u200cها" : "Panel Opacity") + ": " + ((int) (AppearanceSettingsScreen$lambda$0(state4).getPanelAlpha() * 100.0f)) + "%", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer14, 6).getLabelLarge(), composer16, 0, 0, 131070);
            float panelAlpha = AppearanceSettingsScreen$lambda$0(state4).getPanelAlpha();
            ComposerKt.sourceInformationMarkerStart(composer16, -826741411, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance7 = composer16.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer16.changedInstance(radinViewModel)));
            Object objRememberedValue8 = composer16.rememberedValue();
            if (zChangedInstance7 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$6$0(coroutineScope4, radinViewModel, ((Float) obj).floatValue());
                    }
                };
                composer16.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer16);
            SliderKt.Slider(panelAlpha, (Function1) objRememberedValue8, null, false, RangesKt.rangeTo(0.7f, 1.0f), 0, null, null, null, composer16, 0, 492);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer16, 844473419, str7);
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer16, 54);
            ComposerKt.sourceInformationMarkerStart(composer16, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer16, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer16.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer16, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer16, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer16.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer16.startReusableNode();
            if (composer16.getInserting()) {
                composer16.createNode(constructor7);
            } else {
                composer16.useNode();
            }
            Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composer16);
            Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer16, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer16, 297036839, "C509@27238L46,512@27405L69,510@27301L192:SettingsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z4 ? "انیمیشن\u200cها" : "Animations", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer16, 0, 0, 262142);
            boolean animationsEnabled = AppearanceSettingsScreen$lambda$0(state4).getAnimationsEnabled();
            ComposerKt.sourceInformationMarkerStart(composer16, -1514433662, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance8 = composer16.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composer16.changedInstance(radinViewModel)));
            Object objRememberedValue9 = composer16.rememberedValue();
            if (zChangedInstance8 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$7$0$0(coroutineScope4, radinViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                composer16.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer16);
            SwitchKt.Switch(animationsEnabled, (Function1) objRememberedValue9, null, null, false, null, null, composer16, 0, 124);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            composer16.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer16);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            ComposerKt.sourceInformationMarkerEnd(composer16);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_9 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer16, 844473419, str7);
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_9, Alignment.INSTANCE.getTop(), composer16, 6);
            ComposerKt.sourceInformationMarkerStart(composer16, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer16, 0));
            CompositionLocalMap currentCompositionLocalMap8 = composer16.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer16, companion4);
            Function0<ComposeUiNode> constructor8 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer16, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer16.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer16.startReusableNode();
            if (composer16.getInserting()) {
                composer16.createNode(constructor8);
            } else {
                composer16.useNode();
            }
            Composer composerM4432constructorimpl8 = Updater.m4432constructorimpl(composer16);
            Updater.m4440setimpl(composerM4432constructorimpl8, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer16, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer16, 890537445, "C518@27642L101,520@27815L98,517@27596L317:SettingsScreens.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer16, -248366717, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance9 = composer16.changedInstance(managedActivityResultLauncher2);
            Object objRememberedValue10 = composer16.rememberedValue();
            if (zChangedInstance9 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$8$0$0(managedActivityResultLauncher2);
                    }
                };
                composer16.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composer16);
            ButtonKt.OutlinedButton((Function0) objRememberedValue10, RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-723094256, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda66
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$8$1(z4, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer16, 54), composer16, 805306368, 508);
            composerStartRestartGroup = composer16;
            String wallpaperUri = AppearanceSettingsScreen$lambda$0(state4).getWallpaperUri();
            if (!(wallpaperUri == null || StringsKt.isBlank(wallpaperUri))) {
                composerStartRestartGroup.startReplaceGroup(890900702);
                ComposerKt.sourceInformation(composerStartRestartGroup, "525@28046L66,526@28136L82,524@27996L222");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -248353824, "CC(remember):SettingsScreens.kt#9igjgp");
                boolean zChangedInstance10 = composerStartRestartGroup.changedInstance(coroutineScope4) | (i3 == 4 || ((i4 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel)));
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (zChangedInstance10 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda75
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$8$2$0(coroutineScope4, radinViewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.OutlinedButton((Function0) objRememberedValue11, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1626532075, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return SettingsScreensKt.AppearanceSettingsScreen$lambda$2$0$8$3(z4, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306368, 510);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(891152484);
                composerStartRestartGroup.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda77
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.AppearanceSettingsScreen$lambda$3(radinViewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$1$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, Uri uri) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$wallpaperPicker$1$1$1(radinViewModel, uri, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$0(boolean z, RadinExtraColors radinExtraColors, State state, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C420@22746L866:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1529746586, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:420)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1047padding3ABfNKs);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 973643823, "C425@22988L30,426@23039L555:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(Dp.m8124constructorimpl(44.0f), false, null, composer, 6, 6);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor2);
            } else {
                composer.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composer);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1519517745, "C429@23237L10,427@23072L264,434@23482L10,432@23361L211:SettingsScreens.kt#2thlc2");
            if (z) {
                str = "پیش\u200cنمایش زنده " + AppearanceSettingsScreen$lambda$0(state).getAssistantName();
            } else {
                str = "Live Preview";
            }
            TextKt.m3156TextNvy7gAk(str, null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 0, 0, 131066);
            TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 6, 0, 131070);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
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
    public static final Unit AppearanceSettingsScreen$lambda$2$0$1$0$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$2$1$1$1$1(radinViewModel, str, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$1$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C446@24187L9:SettingsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1942429015, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:446)");
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$2$0$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, RadinAccent radinAccent) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$3$1$1$1$1(radinViewModel, radinAccent, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$2$0$1(boolean z, RadinAccent radinAccent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C460@24823L44:SettingsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1258521830, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:460)");
            }
            TextKt.m3156TextNvy7gAk(z ? radinAccent.getLabelFa() : radinAccent.getLabelEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$2$0$2(RadinAccent radinAccent, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C462@24939L71:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-654795939, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:462)");
            }
            BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), RoundedCornerShapeKt.getCircleShape()), radinAccent.getPrimaryDark(), null, 2, null), composer, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$3$0$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$4$1$1$1$1(radinViewModel, str, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$3$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C474@25611L9:SettingsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(131560865, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:474)");
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$4$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$5$1$1(radinViewModel, f, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$5$0$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, String str) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$6$1$1$1$1(radinViewModel, str, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$5$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C492@26565L9:SettingsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2016839966, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:492)");
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$6$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$7$1$1(radinViewModel, f, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$7$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$8$1$1$1(radinViewModel, z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$8$0$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$8$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C521@27837L58:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-723094256, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:521)");
            }
            TextKt.m3156TextNvy7gAk(z ? "انتخاب پس\u200cزمینه چت" : "Pick Wallpaper", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$8$2$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$AppearanceSettingsScreen$1$1$9$3$1$1(radinViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AppearanceSettingsScreen$lambda$2$0$8$3(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C527@28162L34:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1626532075, i, -1, "com.example.ui.screens.AppearanceSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:527)");
            }
            TextKt.m3156TextNvy7gAk(z ? "حذف" : "Clear", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void ModelsSettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1863686733);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ModelsSettingsScreen)N(viewModel,onBack)538@28414L28,539@28482L29,541@28586L7,543@28662L11,542@28598L1488:SettingsScreens.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1863686733, i2, -1, "com.example.ui.screens.ModelsSettingsScreen (SettingsScreens.kt:537)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            final boolean zAreEqual = Intrinsics.areEqual(ModelsSettingsScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -751528534, "C545@28746L190,550@28976L21,550@28945L1135:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "مدل\u200cهای فعال Gemini" : "Gemini Models", "Firebase AI Logic • App Check", onBack, null, null, composerStartRestartGroup, ((i2 << 3) & 896) | 48, 24);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(ScrollKt.verticalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            int i3 = 6;
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1222783308, "C:SettingsScreens.kt#2thlc2");
            composerStartRestartGroup.startReplaceGroup(316540310);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*554@29250L11,556@29417L639,552@29144L912");
            for (final AvailableModelInfo availableModelInfo : viewModel.getGemini().getAvailableModels()) {
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1657284757, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return SettingsScreensKt.ModelsSettingsScreen$lambda$1$0$0$0(availableModelInfo, radinExtraColors, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                zAreEqual = zAreEqual;
                radinExtraColors = radinExtraColors;
                i3 = 6;
            }
            composerStartRestartGroup = composerStartRestartGroup;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.ModelsSettingsScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ModelsSettingsScreen$lambda$1$0$0$0(AvailableModelInfo availableModelInfo, RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C557@29439L599:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1657284757, i, -1, "com.example.ui.screens.ModelsSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:557)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1047padding3ABfNKs);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1590354445, "C558@29582L10,558@29547L80,559@29685L10,559@29652L97,560@29835L10,560@29774L82,561@29942L10,561@29987L11,561@29881L135:SettingsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(availableModelInfo.getName(), null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 0, 0, 131066);
            TextKt.m3156TextNvy7gAk(availableModelInfo.getId(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131070);
            TextKt.m3156TextNvy7gAk(z ? availableModelInfo.getRoleFa() : availableModelInfo.getRoleEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131070);
            TextKt.m3156TextNvy7gAk("Thinking: " + availableModelInfo.getThinkingSupport(), null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 0, 0, 131066);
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

    public static final void UsageSettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-327609902);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UsageSettingsScreen)N(viewModel,onBack)571@30179L28,572@30224L24,573@30288L29,575@30418L11,575@30363L1582:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-327609902, i2, -1, "com.example.ui.screens.UsageSettingsScreen (SettingsScreens.kt:570)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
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
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(UsageSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            int i3 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -578293179, "C576@30497L86,577@30592L1347:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "میزان استفاده" : "Usage & Limits", null, onBack, null, null, composerStartRestartGroup, (i3 << 3) & 896, 26);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            boolean z = false;
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1345891771, "C578@30709L996,578@30689L1016,585@31743L57,585@31838L91,585@31718L211:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(1783266385, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.UsageSettingsScreen$lambda$1$0$0(zAreEqual, stateCollectAsStateWithLifecycle, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1757731999, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope);
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                z = true;
            }
            boolean z2 = zChangedInstance | z;
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.UsageSettingsScreen$lambda$1$0$1$0(coroutineScope, viewModel);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1073404084, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.UsageSettingsScreen$lambda$1$0$2(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 508);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.UsageSettingsScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageSettingsScreen$lambda$1$0$0(boolean z, State state, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C579@30878L2,579@30727L178,580@31076L2,580@30922L180,581@31269L2,581@31119L178,582@31465L2,582@31314L180,583@31663L2,583@31511L180:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1783266385, i, -1, "com.example.ui.screens.UsageSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:579)");
            }
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            String str = z ? "درخواست\u200cهای چت" : "Chat Requests";
            String strValueOf = String.valueOf(UsageSettingsScreen$lambda$0(state).getTotalChatRequests());
            ComposerKt.sourceInformationMarkerStart(composer, 27050291, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(autoAwesome, str, null, strValueOf, 0L, (Function0) objRememberedValue, "usage_chat", null, composer, 1769472, 148);
            ImageVector palette = PaletteKt.getPalette(Icons.Outlined.INSTANCE);
            String str2 = z ? "تصاویر تولیدشده" : "Images Generated";
            String strValueOf2 = String.valueOf(UsageSettingsScreen$lambda$0(state).getTotalImagesGenerated());
            ComposerKt.sourceInformationMarkerStart(composer, 27056627, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda63
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(palette, str2, null, strValueOf2, 0L, (Function0) objRememberedValue2, "usage_img", null, composer, 1769472, 148);
            ImageVector graphicEq = GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
            String str3 = z ? "فایل\u200cهای صوتی" : "Audio Exports";
            String strValueOf3 = String.valueOf(UsageSettingsScreen$lambda$0(state).getTotalAudioGenerated());
            ComposerKt.sourceInformationMarkerStart(composer, 27062803, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda64
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(graphicEq, str3, null, strValueOf3, 0L, (Function0) objRememberedValue3, "usage_audio", null, composer, 1769472, 148);
            ImageVector memory = MemoryKt.getMemory(Icons.Outlined.INSTANCE);
            String str4 = z ? "تحلیل\u200cهای تصویر" : "Vision Analyses";
            String strValueOf4 = String.valueOf(UsageSettingsScreen$lambda$0(state).getTotalVisionRequests());
            ComposerKt.sourceInformationMarkerStart(composer, 27069075, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda65
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(memory, str4, null, strValueOf4, 0L, (Function0) objRememberedValue4, "usage_vision", null, composer, 1769472, 148);
            ImageVector analytics = AnalyticsKt.getAnalytics(Icons.Outlined.INSTANCE);
            String str5 = z ? "کل کاراکترها" : "Total Characters";
            String strValueOf5 = String.valueOf(UsageSettingsScreen$lambda$0(state).getTotalCharsProcessed());
            ComposerKt.sourceInformationMarkerStart(composer, 27075411, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue5 = composer.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(analytics, str5, null, strValueOf5, 0L, (Function0) objRememberedValue5, "usage_chars", null, composer, 1769472, 148);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageSettingsScreen$lambda$1$0$1$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$UsageSettingsScreen$1$1$2$1$1(radinViewModel, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UsageSettingsScreen$lambda$1$0$2(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C586@31856L59:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1073404084, i, -1, "com.example.ui.screens.UsageSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:586)");
            }
            TextKt.m3156TextNvy7gAk(z ? "صفر کردن شمارنده\u200cها" : "Reset Counters", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void VoiceSettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1531280351);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VoiceSettingsScreen)N(viewModel,onBack)594@32038L28,595@32083L24,596@32147L29,598@32277L11,598@32222L1330:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1531280351, i2, -1, "com.example.ui.screens.VoiceSettingsScreen (SettingsScreens.kt:593)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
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
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            boolean zAreEqual = Intrinsics.areEqual(VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -442692846, "C599@32356L84,600@32449L1097:SettingsScreens.kt#2thlc2");
            int i3 = i2;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "صدا و گفتار" : "Voice & Speech", null, onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 26);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(14.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1210291376, "C601@32546L99,602@32709L113,602@32658L190,603@32861L96,604@33022L112,604@32970L190,605@33173L363:SettingsScreens.kt#2thlc2");
            String str = zAreEqual ? "سرعت گفتار" : "Speech Rate";
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str2 = String.format("%.2fx", Arrays.copyOf(new Object[]{Float.valueOf(VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoiceRate())}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            TextKt.m3156TextNvy7gAk(str + ": " + str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262142);
            float voiceRate = VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoiceRate();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 376604678, "CC(remember):SettingsScreens.kt#9igjgp");
            int i4 = i3 & 14;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.VoiceSettingsScreen$lambda$1$0$0$0(coroutineScope, viewModel, stateCollectAsStateWithLifecycle, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SliderKt.Slider(voiceRate, (Function1) objRememberedValue2, null, false, RangesKt.rangeTo(0.5f, 2.0f), 0, null, null, null, composerStartRestartGroup, 0, 492);
            String str3 = zAreEqual ? "زیر و بمی صدا" : "Pitch";
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str4 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoicePitch())}, 1));
            Intrinsics.checkNotNullExpressionValue(str4, "format(...)");
            TextKt.m3156TextNvy7gAk(str3 + ": " + str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262142);
            float voicePitch = VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoicePitch();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 376614693, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(coroutineScope) | (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.VoiceSettingsScreen$lambda$1$0$1$0(coroutineScope, viewModel, stateCollectAsStateWithLifecycle, ((Float) obj).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SliderKt.Slider(voicePitch, (Function1) objRememberedValue3, null, false, RangesKt.rangeTo(0.6f, 1.5f), 0, null, null, null, composerStartRestartGroup, 0, 492);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor3);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 626197594, "C606@33274L62,607@33415L106,607@33353L169:SettingsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(zAreEqual ? "پخش خودکار پاسخ\u200cها" : "Auto-speak replies", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262142);
            boolean autoSpeakReplies = VoiceSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getAutoSpeakReplies();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1365269029, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(coroutineScope) | (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance3 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.VoiceSettingsScreen$lambda$1$0$2$0$0(coroutineScope, viewModel, stateCollectAsStateWithLifecycle, ((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SwitchKt.Switch(autoSpeakReplies, (Function1) objRememberedValue4, null, null, false, null, null, composerStartRestartGroup, 0, 124);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda40
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.VoiceSettingsScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSettingsScreen$lambda$1$0$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$VoiceSettingsScreen$1$1$1$1$1(radinViewModel, f, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSettingsScreen$lambda$1$0$1$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, float f) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$VoiceSettingsScreen$1$1$2$1$1(radinViewModel, f, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VoiceSettingsScreen$lambda$1$0$2$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$VoiceSettingsScreen$1$1$3$1$1$1(radinViewModel, z, state, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void NotificationSettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1819140564);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(NotificationSettingsScreen)N(viewModel,onBack)615@33652L28,616@33697L24,617@33761L29,619@33931L2,619@33852L81,620@33993L11,620@33938L1891:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1819140564, i2, -1, "com.example.ui.screens.NotificationSettingsScreen (SettingsScreens.kt:614)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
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
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(NotificationSettingsScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -142380914, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.NotificationSettingsScreen$lambda$1$0(((Boolean) obj).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue2, composerStartRestartGroup, 48);
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1908341654, "C621@34072L80,622@34161L1662:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "اعلان\u200cها" : "Notifications", null, onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 26);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -742542728, "C623@34278L1535,623@34258L1555:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(-571820339, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult, coroutineScope, viewModel, stateCollectAsStateWithLifecycle, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda73
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.NotificationSettingsScreen$lambda$3(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$1$0(boolean z) {
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0(boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, final State state, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C624@34412L2,624@34453L492,624@34296L650,632@35072L2,632@35112L269,632@34963L419,637@35491L2,637@35529L269,637@35399L400:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-571820339, i, -1, "com.example.ui.screens.NotificationSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:624)");
            }
            ImageVector notifications = NotificationsKt.getNotifications(Icons.Outlined.INSTANCE);
            String str = z ? "فعال\u200cسازی اعلان\u200cها" : "Enable Notifications";
            ComposerKt.sourceInformationMarkerStart(composer, 236472399, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(notifications, str, null, null, 0L, (Function0) objRememberedValue, "notif_master", ComposableLambdaKt.rememberComposableLambda(-1091849163, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$1(managedActivityResultLauncher, coroutineScope, radinViewModel, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14352384, 28);
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            String str2 = z ? "تکمیل تولید رسانه" : "Media Completion";
            ComposerKt.sourceInformationMarkerStart(composer, 236493519, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(autoAwesome, str2, null, null, 0L, (Function0) objRememberedValue2, "notif_media", ComposableLambdaKt.rememberComposableLambda(330669726, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$3(coroutineScope, radinViewModel, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14352384, 28);
            ImageVector info = InfoKt.getInfo(Icons.Outlined.INSTANCE);
            String str3 = z ? "هشدار خطاها" : "Error Alerts";
            ComposerKt.sourceInformationMarkerStart(composer, 236506927, "CC(remember):SettingsScreens.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(info, str3, null, null, 0L, (Function0) objRememberedValue3, "notif_err", ComposableLambdaKt.rememberComposableLambda(-328396355, true, new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$5(coroutineScope, radinViewModel, state, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14352384, 28);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$1(final ManagedActivityResultLauncher managedActivityResultLauncher, final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C625@34541L385,625@34475L452:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1091849163, i, -1, "com.example.ui.screens.NotificationSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:625)");
            }
            boolean notificationsEnabled = NotificationSettingsScreen$lambda$0(state).getNotificationsEnabled();
            ComposerKt.sourceInformationMarkerStart(composer, -1295022218, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(coroutineScope) | composer.changedInstance(radinViewModel) | composer.changed(state);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$1$0$0(managedActivityResultLauncher, coroutineScope, radinViewModel, state, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(notificationsEnabled, (Function1) objRememberedValue, null, null, false, null, null, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$1$0$0(ManagedActivityResultLauncher managedActivityResultLauncher, CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, boolean z) {
        if (z && Build.VERSION.SDK_INT >= 33) {
            managedActivityResultLauncher.launch("android.permission.POST_NOTIFICATIONS");
        }
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$NotificationSettingsScreen$1$1$1$2$1$1$1(radinViewModel, z, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$3(final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C633@35199L163,633@35134L229:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(330669726, i, -1, "com.example.ui.screens.NotificationSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:633)");
            }
            boolean notifyMediaComplete = NotificationSettingsScreen$lambda$0(state).getNotifyMediaComplete();
            ComposerKt.sourceInformationMarkerStart(composer, -53970271, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(radinViewModel) | composer.changed(state);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$3$0$0(coroutineScope, radinViewModel, state, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(notifyMediaComplete, (Function1) objRememberedValue, null, null, false, null, null, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$3$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$NotificationSettingsScreen$1$1$1$4$1$1$1(radinViewModel, z, state, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$5(final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, final State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C638@35609L170,638@35551L229:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-328396355, i, -1, "com.example.ui.screens.NotificationSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:638)");
            }
            boolean notifyErrors = NotificationSettingsScreen$lambda$0(state).getNotifyErrors();
            ComposerKt.sourceInformationMarkerStart(composer, -2056281817, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(radinViewModel) | composer.changed(state);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return SettingsScreensKt.NotificationSettingsScreen$lambda$2$0$0$5$0$0(coroutineScope, radinViewModel, state, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(notifyErrors, (Function1) objRememberedValue, null, null, false, null, null, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit NotificationSettingsScreen$lambda$2$0$0$5$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, State state, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new SettingsScreensKt$NotificationSettingsScreen$1$1$1$6$1$1$1(radinViewModel, z, state, null), 3, null);
        return Unit.INSTANCE;
    }

    public static final void SecuritySettingsScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1195186633);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(SecuritySettingsScreen)N(viewModel,onBack)649@35925L28,650@35985L7,651@36009L24,652@36073L29,654@36203L11,654@36148L1737:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1195186633, i2, -1, "com.example.ui.screens.SecuritySettingsScreen (SettingsScreens.kt:648)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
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
            final boolean zAreEqual = Intrinsics.areEqual(SecuritySettingsScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)).getLanguage(), "fa");
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1302634791, "C655@36282L95,656@36386L1493:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "امنیت و حریم خصوصی" : "Security & Privacy", null, onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 26);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1936900118, "C657@36503L773,657@36483L793,677@37511L11,677@37467L62,674@37323L102,679@37647L222,673@37289L580:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(1304098648, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.SecuritySettingsScreen$lambda$1$0$0(zAreEqual, viewModel, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), 0L, 0L, 0L, composerStartRestartGroup, 24576, 14);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(50.0f)), "security_sign_out_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 201053577, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(coroutineScope);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.SecuritySettingsScreen$lambda$1$0$1$0(context, coroutineScope);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue2, modifierTestTag, false, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2023300333, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.SecuritySettingsScreen$lambda$1$0$2(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 492);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.SecuritySettingsScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuritySettingsScreen$lambda$1$0$0(boolean z, final RadinViewModel radinViewModel, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C661@36736L11,662@36785L31,658@36521L370,668@37107L11,669@37156L31,665@36908L354:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1304098648, i, -1, "com.example.ui.screens.SecuritySettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:658)");
            }
            ImageVector deleteForever = DeleteForeverKt.getDeleteForever(Icons.Outlined.INSTANCE);
            String str = z ? "حذف تمام تاریخچه گفتگوها" : "Clear All Chat History";
            long error = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError();
            ComposerKt.sourceInformationMarkerStart(composer, -891640649, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.SecuritySettingsScreen$lambda$1$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(deleteForever, str, null, null, error, (Function0) objRememberedValue, "security_clear_history", null, composer, 1572864, 140);
            ImageVector deleteForever2 = DeleteForeverKt.getDeleteForever(Icons.Outlined.INSTANCE);
            String str2 = z ? "پاک\u200cسازی کتابخانه" : "Clear Library";
            long error2 = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError();
            ComposerKt.sourceInformationMarkerStart(composer, -891628777, "CC(remember):SettingsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.SecuritySettingsScreen$lambda$1$0$0$1$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(deleteForever2, str2, null, null, error2, (Function0) objRememberedValue2, "security_clear_library", null, composer, 1572864, 140);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuritySettingsScreen$lambda$1$0$0$0$0(RadinViewModel radinViewModel) {
        radinViewModel.clearAllHistory();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuritySettingsScreen$lambda$1$0$0$1$0(RadinViewModel radinViewModel) {
        radinViewModel.clearAllLibrary();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuritySettingsScreen$lambda$1$0$1$0(Context context, CoroutineScope coroutineScope) {
        GoogleAuthHelperKt.performGoogleSignOut$default(CredentialManager.INSTANCE.create(context), coroutineScope, null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit SecuritySettingsScreen$lambda$1$0$2(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C680@37665L66,681@37748L39,682@37804L51:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2023300333, i, -1, "com.example.ui.screens.SecuritySettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:680)");
            }
            IconKt.m2604Iconww6aTOc(LogoutKt.getLogout(Icons.AutoMirrored.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "خروج از حساب گوگل" : "Sign Out", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    public static final void AboutSettingsScreen(final RadinViewModel viewModel, Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final Function0<Unit> function0;
        Composer composer2;
        String str;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(525471334);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AboutSettingsScreen)N(viewModel,onBack)690@37978L28,691@38046L29,693@38150L7,694@38217L11,694@38162L2135:SettingsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            function0 = onBack;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(525471334, i2, -1, "com.example.ui.screens.AboutSettingsScreen (SettingsScreens.kt:689)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            final boolean zAreEqual = Intrinsics.areEqual(AboutSettingsScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 243335208, "C695@38296L90,696@38395L1896:SettingsScreens.kt#2thlc2");
            int i3 = i2;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "درباره RADIN BOT" : "About RADIN BOT", null, onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 26);
            function0 = onBack;
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerHorizontally, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor2);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -524267383, "C701@38617L30,702@38700L10,702@38660L108,703@38838L10,703@38781L143,709@39370L10,710@39431L11,704@38937L537,712@39487L40,716@39728L136,714@39574L43,721@39978L303,713@39540L741:SettingsScreens.kt#2thlc2");
            RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(Dp.m8124constructorimpl(90.0f), false, null, composerStartRestartGroup, 6, 6);
            boolean z = false;
            TextKt.m3156TextNvy7gAk("RADIN BOT", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composerStartRestartGroup, 6, 0, 131070);
            TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composerStartRestartGroup, 6, 0, 131066);
            if (zAreEqual) {
                str = "نسخه ۲.۰ — دستیار هوش مصنوعی چندمنظوره و استودیوی خلاقیت با ۴۵+ شخصیت، سیستم سهمیه چرخشی دو مدل، پنل مدیریت امن و همگام\u200cسازی ابری Firestore.";
            } else {
                str = "Version 2.0 — Blue Neon Panther AI Assistant & Creative Studio with 45+ personalities, dual-model rotating quota, admin console, and Firestore sync.";
            }
            TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composerStartRestartGroup, 6);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(48.0f)), "about_support_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1230043141, "CC(remember):SettingsScreens.kt#9igjgp");
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                z = true;
            }
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return SettingsScreensKt.AboutSettingsScreen$lambda$1$0$0$0(viewModel);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag, false, roundedCornerShapeM1377RoundedCornerShape0680j_4, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1559142154, true, new Function3() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return SettingsScreensKt.AboutSettingsScreen$lambda$1$0$1(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 484);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.SettingsScreensKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return SettingsScreensKt.AboutSettingsScreen$lambda$2(viewModel, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutSettingsScreen$lambda$1$0$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SUPPORT, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AboutSettingsScreen$lambda$1$0$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C722@39996L93,723@40106L39,724@40162L105:SettingsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1559142154, i, -1, "com.example.ui.screens.AboutSettingsScreen.<anonymous>.<anonymous>.<anonymous> (SettingsScreens.kt:722)");
            }
            IconKt.m2604Iconww6aTOc(SupportAgentKt.getSupportAgent(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "پشتیبانی و ارتباط با سازنده" : "SUPPORT & Creator Info", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final RadinSettings SettingsHomeScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final DualModelQuotaSnapshot SettingsHomeScreen$lambda$1(State<DualModelQuotaSnapshot> state) {
        return state.getValue();
    }

    private static final RadinSettings AppearanceSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings ModelsSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings UsageSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinSettings VoiceSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinSettings NotificationSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings SecuritySettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings AboutSettingsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }
}
