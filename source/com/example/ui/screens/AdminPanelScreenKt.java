package com.example.ui.screens;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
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
import androidx.compose.foundation.lazy.LazyDslKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.AddKt;
import androidx.compose.material.icons.rounded.AdminPanelSettingsKt;
import androidx.compose.material.icons.rounded.LockKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.SwitchKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableIntState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotIntStateKt;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.State;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.KeyboardType;
import androidx.compose.ui.text.input.PlatformImeOptions;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import coil.disk.DiskLruCache;
import com.example.data.local.RadinSettings;
import com.example.data.model.CloudReferralCode;
import com.example.data.model.CloudServiceLog;
import com.example.data.model.CloudSubscription;
import com.example.data.model.CloudSystemConfig;
import com.example.data.model.DualModelQuotaSnapshot;
import com.example.data.model.RadinCreatorIdentity;
import com.example.data.model.RadinPersonality;
import com.example.data.remote.AvailableModelInfo;
import com.example.ui.components.PersonalityAvatarKt;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.util.ReferralHashUtil;
import com.example.viewmodel.RadinViewModel;
import com.google.firebase.Timestamp;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: AdminPanelScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a/\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000e\u001a/\u0010\u000f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000e\u001a/\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000e\u001a/\u0010\u0011\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000e\u001a/\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\rH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u000e\u001aC\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00182\b\b\u0002\u0010\u0019\u001a\u00020\u001aH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0004\b\u001b\u0010\u001c¨\u0006\u001d²\u0006\n\u0010\u001e\u001a\u00020\u001fX\u008a\u0084\u0002²\u0006\n\u0010 \u001a\u00020!X\u008a\u0084\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u008a\u0084\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010/\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00100\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00101\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00102\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00103\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\u0010\u00104\u001a\b\u0012\u0004\u0012\u0002050%X\u008a\u0084\u0002²\u0006\n\u00106\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00107\u001a\u00020\u0015X\u008a\u008e\u0002²\u0006\n\u00108\u001a\u00020\rX\u008a\u008e\u0002²\u0006\u0010\u00109\u001a\b\u0012\u0004\u0012\u00020:0%X\u008a\u0084\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020<0%X\u008a\u0084\u0002²\u0006\u0010\u0010$\u001a\b\u0012\u0004\u0012\u00020&0%X\u008a\u0084\u0002"}, d2 = {"AdminPanelScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AdminUsersTab", "isFa", "", "(Lcom/example/viewmodel/RadinViewModel;ZLandroidx/compose/runtime/Composer;I)V", "AdminConfigTab", "AdminReferralsTab", "AdminPersonalitiesTab", "AdminLogsTab", "StatChipCard", "label", "", Values.VECTOR_MAP_VECTORS_KEY, "color", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "StatChipCard-cf5BqRc", "(Ljava/lang/String;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "settings", "Lcom/example/data/local/RadinSettings;", "dualQuota", "Lcom/example/data/model/DualModelQuotaSnapshot;", "tab", "", "users", "", "Lcom/example/data/model/CloudSubscription;", "cfg", "Lcom/example/data/model/CloudSystemConfig;", "m1Id", "m1Name", "m1Limit", "m2Id", "m2Name", "m2Limit", "cooldownH", "trialD", "creatorName", "creatorTelegram", "creatorMsg", "codes", "Lcom/example/data/model/CloudReferralCode;", "rawCode", "maxUses", "grantAdmin", "custom", "Lcom/example/data/model/RadinPersonality;", "logs", "Lcom/example/data/model/CloudServiceLog;"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AdminPanelScreenKt {
    static final Unit AdminConfigTab$lambda$36(RadinViewModel radinViewModel, boolean z, int i, Composer composer, int i2) {
        AdminConfigTab(radinViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminLogsTab$lambda$5(RadinViewModel radinViewModel, boolean z, int i, Composer composer, int i2) {
        AdminLogsTab(radinViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminPanelScreen$lambda$3(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        AdminPanelScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminPanelScreen$lambda$8(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        AdminPanelScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminPersonalitiesTab$lambda$3(RadinViewModel radinViewModel, boolean z, int i, Composer composer, int i2) {
        AdminPersonalitiesTab(radinViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminReferralsTab$lambda$14(RadinViewModel radinViewModel, boolean z, int i, Composer composer, int i2) {
        AdminReferralsTab(radinViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AdminUsersTab$lambda$2(RadinViewModel radinViewModel, boolean z, int i, Composer composer, int i2) {
        AdminUsersTab(radinViewModel, z, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit StatChipCard_cf5BqRc$lambda$1(String str, String str2, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8695StatChipCardcf5BqRc(str, str2, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    public static final void AdminPanelScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        List listListOf;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1314222244);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminPanelScreen)N(viewModel,onBack)71@3176L28,72@3244L29,73@3315L29,75@3419L7,108@4879L33,115@5187L11,112@5086L1553:AdminPanelScreen.kt#2thlc2");
        int i2 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1314222244, i2, -1, "com.example.ui.screens.AdminPanelScreen (AdminPanelScreen.kt:70)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getDualQuota(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            boolean zAreEqual = Intrinsics.areEqual(AdminPanelScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            int i3 = i2;
            char c = 2;
            if (!AdminPanelScreen$lambda$1(stateCollectAsStateWithLifecycle2).isAdmin()) {
                composerStartRestartGroup.startReplaceGroup(-926593664);
                ComposerKt.sourceInformation(composerStartRestartGroup, "81@3579L11,78@3466L1375");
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1941967317, "C85@3706L52,86@3771L1060:AdminPanelScreen.kt#2thlc2");
                RadinWidgetsKt.RadinSubScreenHeader("RADIN ADMIN", null, onBack, null, null, composerStartRestartGroup, ((i3 << 3) & 896) | 6, 26);
                Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(28.0f));
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composerStartRestartGroup, 54);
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
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -161879304, "C91@4076L11,91@4003L124,92@4144L41,95@4345L10,93@4202L218,97@4437L40,100@4705L10,101@4770L11,98@4494L323:AdminPanelScreen.kt#2thlc2");
                IconKt.m2604Iconww6aTOc(LockKt.getLock(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(56.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), composerStartRestartGroup, 432, 0);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composerStartRestartGroup, 6);
                TextKt.m3156TextNvy7gAk(zAreEqual ? "دسترسی محدود به مدیر اصلی" : "Admin Access Required", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composerStartRestartGroup, 0, 0, 131070);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
                TextKt.m3156TextNvy7gAk(zAreEqual ? "این بخش فقط برای حساب مدیر تأییدشده در سرور باز است." : "This console is restricted to verified backend administrators.", null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 0, 0, 131066);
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
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup == null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AdminPanelScreenKt.AdminPanelScreen$lambda$3(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                char c2 = 3;
                composerStartRestartGroup.startReplaceGroup(-925242498);
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 247248709, "CC(remember):AdminPanelScreen.kt#9igjgp");
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = SnapshotIntStateKt.mutableIntStateOf(0);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                MutableIntState mutableIntState = (MutableIntState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (zAreEqual) {
                    listListOf = CollectionsKt.listOf((Object[]) new String[]{"کاربران", "مدل و سهمیه", "کدهای معرف", "شخصیت\u200cها", "آمار و خطاها"});
                } else {
                    listListOf = CollectionsKt.listOf((Object[]) new String[]{"Users", "Models", "Referrals", "Personas", "Logs"});
                }
                List list = listListOf;
                Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null))));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierImePadding);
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
                Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1412972648, "C124@5539L154,120@5324L380,132@5817L21,129@5714L582,146@6306L40:AdminPanelScreen.kt#2thlc2");
                String str = zAreEqual ? "مدیریت کاربران، سهمیه\u200cها، کدها و سرویس" : "Backend Control Console";
                final MutableIntState mutableIntState2 = mutableIntState;
                String str2 = "CC(remember):AdminPanelScreen.kt#9igjgp";
                Composer composer2 = composerStartRestartGroup;
                boolean z = zAreEqual;
                int i4 = 6;
                boolean z2 = false;
                RadinWidgetsKt.RadinSubScreenHeader("RADIN ADMIN", str, onBack, ComposableLambdaKt.rememberComposableLambda(-2142636897, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdminPanelScreenKt.AdminPanelScreen$lambda$7$0(radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, composer2, ((i3 << 3) & 896) | 3078, 16);
                Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(4.0f));
                float f = 8.0f;
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierM1048paddingVpY3zN4);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor4);
                } else {
                    composer2.useNode();
                }
                Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer2);
                Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -294032718, "C:AdminPanelScreen.kt#2thlc2");
                composer2.startReplaceGroup(-563674100);
                ComposerKt.sourceInformation(composer2, "*139@6128L13,140@6171L15,137@6043L229");
                final int i5 = 0;
                for (Object obj : list) {
                    int i6 = i5 + 1;
                    if (i5 < 0) {
                        CollectionsKt.throwIndexOverflow();
                    }
                    final String str3 = (String) obj;
                    boolean z3 = AdminPanelScreen$lambda$5(mutableIntState2) == i5 ? true : z2;
                    ComposerKt.sourceInformationMarkerStart(composer2, -704928111, str2);
                    boolean zChanged = composer2.changed(i5);
                    Object objRememberedValue2 = composer2.rememberedValue();
                    if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdminPanelScreenKt.AdminPanelScreen$lambda$7$1$0$0$0(i5, mutableIntState2);
                            }
                        };
                        composer2.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer3 = composer2;
                    ChipKt.FilterChip(z3, (Function0) objRememberedValue2, ComposableLambdaKt.rememberComposableLambda(-449654895, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return AdminPanelScreenKt.AdminPanelScreen$lambda$7$1$0$1(str3, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), TestTagKt.testTag(Modifier.INSTANCE, "admin_tab_" + i5), false, null, null, null, null, null, null, null, composer3, 384, 0, 4080);
                    z = z;
                    str2 = str2;
                    i4 = 6;
                    i5 = i6;
                    mutableIntState2 = mutableIntState2;
                    composer2 = composer3;
                    f = f;
                    z2 = z2;
                    c = 2;
                    c2 = 3;
                }
                composerStartRestartGroup = composer2;
                boolean z4 = z;
                composerStartRestartGroup.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(f)), composerStartRestartGroup, i4);
                int iAdminPanelScreen$lambda$5 = AdminPanelScreen$lambda$5(mutableIntState2);
                if (iAdminPanelScreen$lambda$5 == 0) {
                    composerStartRestartGroup.startReplaceGroup(2032662924);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "149@6386L30");
                    AdminUsersTab(viewModel, z4, composerStartRestartGroup, RadinViewModel.$stable | (i3 & 14));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit = Unit.INSTANCE;
                } else if (iAdminPanelScreen$lambda$5 == 1) {
                    composerStartRestartGroup.startReplaceGroup(2032664461);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "150@6434L31");
                    AdminConfigTab(viewModel, z4, composerStartRestartGroup, RadinViewModel.$stable | (i3 & 14));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit2 = Unit.INSTANCE;
                } else if (iAdminPanelScreen$lambda$5 == 2) {
                    composerStartRestartGroup.startReplaceGroup(2032666032);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "151@6483L34");
                    AdminReferralsTab(viewModel, z4, composerStartRestartGroup, RadinViewModel.$stable | (i3 & 14));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit3 = Unit.INSTANCE;
                } else if (iAdminPanelScreen$lambda$5 == 3) {
                    composerStartRestartGroup.startReplaceGroup(2032667700);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "152@6535L38");
                    AdminPersonalitiesTab(viewModel, z4, composerStartRestartGroup, RadinViewModel.$stable | (i3 & 14));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit4 = Unit.INSTANCE;
                } else {
                    composerStartRestartGroup.startReplaceGroup(2032669579);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "153@6594L29");
                    AdminLogsTab(viewModel, z4, composerStartRestartGroup, RadinViewModel.$stable | (i3 & 14));
                    composerStartRestartGroup.endReplaceGroup();
                    Unit unit5 = Unit.INSTANCE;
                }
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
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminPanelScreen$lambda$8(viewModel, onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    private static final int AdminPanelScreen$lambda$5(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPanelScreen$lambda$7$0(RadinExtraColors radinExtraColors, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C125@5557L122:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2142636897, i, -1, "com.example.ui.screens.AdminPanelScreen.<anonymous>.<anonymous> (AdminPanelScreen.kt:125)");
            }
            IconKt.m2604Iconww6aTOc(AdminPanelSettingsKt.getAdminPanelSettings(Icons.Rounded.INSTANCE), (String) null, PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPanelScreen$lambda$7$1$0$0$0(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPanelScreen$lambda$7$1$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C140@6173L11:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-449654895, i, -1, "com.example.ui.screens.AdminPanelScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:140)");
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

    private static final void AdminUsersTab(final RadinViewModel radinViewModel, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1097796499);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminUsersTab)N(viewModel,isFa)160@6763L29,161@6826L7,166@6987L3584,163@6839L3732:AdminPanelScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel) : composerStartRestartGroup.changedInstance(radinViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = i2;
        boolean z2 = false;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1097796499, i3, -1, "com.example.ui.screens.AdminUsersTab (AdminPanelScreen.kt:159)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getAdminUsers(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1579505325, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | composerStartRestartGroup.changedInstance(radinExtraColors) | ((i3 & 112) == 32);
            if ((i3 & 14) == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel))) {
                z2 = true;
            }
            boolean z3 = zChanged | z2;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z3 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminUsersTab$lambda$1$0(stateCollectAsStateWithLifecycle, radinExtraColors, z, radinViewModel, (LazyListScope) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierM1049paddingVpY3zN4$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 24582, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminUsersTab$lambda$2(radinViewModel, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminUsersTab$lambda$1$0(State state, final RadinExtraColors radinExtraColors, final boolean z, final RadinViewModel radinViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<CloudSubscription> listAdminUsersTab$lambda$0 = AdminUsersTab$lambda$0(state);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda14
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdminPanelScreenKt.AdminUsersTab$lambda$1$0$0((CloudSubscription) obj);
            }
        };
        final AdminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$1 adminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(CloudSubscription cloudSubscription) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((CloudSubscription) obj);
            }
        };
        LazyColumn.items(listAdminUsersTab$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listAdminUsersTab$lambda$0.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return adminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$1.invoke(listAdminUsersTab$lambda$0.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$lambda$1$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final CloudSubscription cloudSubscription = (CloudSubscription) listAdminUsersTab$lambda$0.get(i);
                composer.startReplaceGroup(1487263097);
                ComposerKt.sourceInformation(composer, "CN(u)*170@7148L11,172@7307L3189,168@7050L3446:AdminPanelScreen.kt#2thlc2");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                final boolean z2 = z;
                final RadinExtraColors radinExtraColors2 = radinExtraColors;
                final RadinViewModel radinViewModel2 = radinViewModel;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1302646543, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        long jM8900getAccent0d7_KjU;
                        ComposerKt.sourceInformation(composer2, "C173@7325L3157:AdminPanelScreen.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1302646543, i4, -1, "com.example.ui.screens.AdminUsersTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:173)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                        final boolean z3 = z2;
                        final CloudSubscription cloudSubscription2 = cloudSubscription;
                        RadinExtraColors radinExtraColors3 = radinExtraColors2;
                        final RadinViewModel radinViewModel3 = radinViewModel2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1047padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1395072902, "C174@7440L920,187@8655L10,188@8766L11,185@8381L436,191@8904L21,190@8838L1626:AdminPanelScreen.kt#2thlc2");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 2140886240, "C175@7556L353,181@8074L10,179@7934L404:AdminPanelScreen.kt#2thlc2");
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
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
                        Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -937569822, "C176@7667L10,176@7625L99,177@7810L10,177@7854L11,177@7753L130:AdminPanelScreen.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(cloudSubscription2.getDisplayName(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getTitleSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer2, 0, 0, 131070);
                        String email = cloudSubscription2.getEmail();
                        if (email == null) {
                            email = StringsKt.take(cloudSubscription2.getUserId(), 12);
                        }
                        TextKt.m3156TextNvy7gAk(email, null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String upperCase = cloudSubscription2.getRole().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        String upperCase2 = cloudSubscription2.getPlan().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        String str = upperCase + " • " + upperCase2;
                        TextStyle textStyleM7585copyp1EtxEg$default = TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null);
                        if (cloudSubscription2.isAdmin()) {
                            composer2.startReplaceGroup(761817990);
                            composer2.endReplaceGroup();
                            jM8900getAccent0d7_KjU = ColorKt.Color(4279286145L);
                        } else if (cloudSubscription2.isSuspended()) {
                            composer2.startReplaceGroup(761820154);
                            ComposerKt.sourceInformation(composer2, "182@8276L11");
                            jM8900getAccent0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError();
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(761820699);
                            composer2.endReplaceGroup();
                            jM8900getAccent0d7_KjU = radinExtraColors3.m8900getAccent0d7_KjU();
                        }
                        TextKt.m3156TextNvy7gAk(str, null, jM8900getAccent0d7_KjU, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, textStyleM7585copyp1EtxEg$default, composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        String str2 = z3 ? "پیام\u200cها" : "Messages";
                        long totalMessagesUsed = cloudSubscription2.getTotalMessagesUsed();
                        String str3 = z3 ? "خطاها" : "Errors";
                        TextKt.m3156TextNvy7gAk(str2 + ": " + totalMessagesUsed + " • " + str3 + ": " + cloudSubscription2.getTotalApiErrors() + " • M1:" + cloudSubscription2.getModel1Used() + " M2:" + cloudSubscription2.getModel2Used() + " • +" + cloudSubscription2.getTrialExtendedDays() + "d", null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer2, 0, 0, 131066);
                        Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
                        Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor4);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 996653879, "C194@9077L180,196@9259L178,194@9052L385,199@9487L140,199@9462L234,204@9746L134,206@9882L107,204@9721L268,209@10039L232,212@10273L169,209@10014L428:AdminPanelScreen.kt#2thlc2");
                        ComposerKt.sourceInformationMarkerStart(composer2, -1076228942, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudSubscription2);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$1$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminUpdateUser(cloudSubscription2.getUserId(), cloudSubscription2.getRole(), Intrinsics.areEqual(cloudSubscription2.getPlan(), "unlimited") ? "trial" : "unlimited", cloudSubscription2.getTrialExtendedDays(), false);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1887504148, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$2
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope OutlinedButton, Composer composer3, int i5) {
                                String str4;
                                Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
                                ComposerKt.sourceInformation(composer3, "C197@9289L122:AdminPanelScreen.kt#2thlc2");
                                if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1887504148, i5, -1, "com.example.ui.screens.AdminUsersTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:197)");
                                }
                                boolean zAreEqual = Intrinsics.areEqual(cloudSubscription2.getPlan(), "unlimited");
                                boolean z4 = z3;
                                if (zAreEqual) {
                                    str4 = z4 ? "تبدیل به Trial" : "Set Trial";
                                } else {
                                    str4 = z4 ? "نامحدود" : "Unlimited";
                                }
                                TextKt.m3156TextNvy7gAk(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 262142);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 805306368, 510);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1076215862, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudSubscription2);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminUpdateUser(cloudSubscription2.getUserId(), cloudSubscription2.getRole(), cloudSubscription2.getPlan(), cloudSubscription2.getTrialExtendedDays() + 5, false);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue2, null, false, null, null, null, null, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.m8726getLambda$2075396843$app(), composer2, 805306368, 510);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1076207580, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance3 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudSubscription2);
                        Object objRememberedValue3 = composer2.rememberedValue();
                        if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$4$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminUpdateUser(cloudSubscription2.getUserId(), cloudSubscription2.getRole(), cloudSubscription2.getPlan(), cloudSubscription2.getTrialExtendedDays(), true);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue3);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue3, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1059176716, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$5
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope OutlinedButton, Composer composer3, int i5) {
                                Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
                                ComposerKt.sourceInformation(composer3, "C207@9912L51:AdminPanelScreen.kt#2thlc2");
                                if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1059176716, i5, -1, "com.example.ui.screens.AdminUsersTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:207)");
                                }
                                TextKt.m3156TextNvy7gAk(z3 ? "ریست انتظار" : "Reset Cooldown", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 262142);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 805306368, 510);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1076198106, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance4 = composer2.changedInstance(cloudSubscription2) | composer2.changedInstance(radinViewModel3);
                        Object objRememberedValue4 = composer2.rememberedValue();
                        if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$6$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminUpdateUser(cloudSubscription2.getUserId(), cloudSubscription2.getRole(), Intrinsics.areEqual(cloudSubscription2.getPlan(), "suspended") ? "trial" : "suspended", cloudSubscription2.getTrialExtendedDays(), false);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue4);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.OutlinedButton((Function0) objRememberedValue4, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-42956589, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminUsersTab$1$1$2$1$1$2$7
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope OutlinedButton, Composer composer3, int i5) {
                                String str4;
                                Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
                                ComposerKt.sourceInformation(composer3, "C213@10303L113:AdminPanelScreen.kt#2thlc2");
                                if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-42956589, i5, -1, "com.example.ui.screens.AdminUsersTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:213)");
                                }
                                boolean zAreEqual = Intrinsics.areEqual(cloudSubscription2.getPlan(), "suspended");
                                boolean z4 = z3;
                                if (zAreEqual) {
                                    str4 = z4 ? "رفع تعلیق" : "Unsuspend";
                                } else {
                                    str4 = z4 ? "تعلیق" : "Suspend";
                                }
                                TextKt.m3156TextNvy7gAk(str4, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 262142);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 805306368, 510);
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
                }, composer, 54), composer, 12582912, 120);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.m8725getLambda$1303030296$app(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AdminUsersTab$lambda$1$0$0(CloudSubscription it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getUserId();
    }

    /* JADX WARN: Code duplicated, block: B:222:0x0e05  */
    /* JADX WARN: Code duplicated, block: B:226:0x0e12  */
    /* JADX WARN: Code duplicated, block: B:229:0x0e70  */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private static final void AdminConfigTab(RadinViewModel radinViewModel, final boolean z, Composer composer, final int i) {
        RadinViewModel radinViewModel2;
        boolean z2;
        boolean zChanged;
        Object objRememberedValue;
        int i2;
        final RadinViewModel radinViewModel3 = radinViewModel;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1004575945);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminConfigTab)N(viewModel,isFa)225@10696L29,226@10759L7,227@10783L46,228@10848L48,229@10916L65,230@10998L46,231@11063L48,232@11131L65,233@11218L62,234@11299L58,235@11381L103,236@11512L111,237@11646L116,242@11950L21,241@11885L5149:AdminPanelScreen.kt#2thlc2");
        int i3 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel3) : composerStartRestartGroup.changedInstance(radinViewModel3) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i4 = i3;
        if (composerStartRestartGroup.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1004575945, i4, -1, "com.example.ui.screens.AdminConfigTab (AdminPanelScreen.kt:224)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel3.getSystemConfig(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$0 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970164517, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$0);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel1Id(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$1 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970166599, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$1);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel1Name(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$2 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970168792, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$2);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel1QuotaLimit()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$3 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970171397, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$3);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel2Id(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$4 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970173479, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$4);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel2Name(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$5 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970175672, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged7 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$5);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getModel2QuotaLimit()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue7 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$6 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970178453, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged8 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$6);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getCooldownHours()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue8 = mutableStateMutableStateOf$default2;
            }
            MutableState mutableState7 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$7 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970181041, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged9 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$7);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(String.valueOf(AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getTrialDays()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue9 = mutableStateMutableStateOf$default3;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$8 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970183710, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged10 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$8);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                String creatorName = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getCreatorName();
                if (StringsKt.isBlank(creatorName)) {
                    creatorName = RadinCreatorIdentity.DEFAULT_CREATOR_NAME;
                }
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(creatorName, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue10 = mutableStateMutableStateOf$default4;
            }
            MutableState mutableState9 = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$9 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970187910, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged11 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$9);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                String creatorTelegram = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getCreatorTelegram();
                if (StringsKt.isBlank(creatorTelegram)) {
                    creatorTelegram = RadinCreatorIdentity.DEFAULT_CREATOR_TELEGRAM;
                }
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(creatorTelegram, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                objRememberedValue11 = mutableStateMutableStateOf$default5;
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            CloudSystemConfig cloudSystemConfigAdminConfigTab$lambda$10 = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 970192203, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged12 = composerStartRestartGroup.changed(cloudSystemConfigAdminConfigTab$lambda$10);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged12 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                String creatorOfficialMessage = AdminConfigTab$lambda$0(stateCollectAsStateWithLifecycle).getCreatorOfficialMessage();
                if (StringsKt.isBlank(creatorOfficialMessage)) {
                    creatorOfficialMessage = RadinCreatorIdentity.DEFAULT_OFFICIAL_REPLY;
                }
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(creatorOfficialMessage, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                objRememberedValue12 = mutableStateMutableStateOf$default6;
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<AvailableModelInfo> availableModels = radinViewModel.getGemini().getAvailableModels();
            ArrayList arrayList = new ArrayList();
            Iterator it = availableModels.iterator();
            while (it.hasNext()) {
                Iterator it2 = it;
                Object next = it2.next();
                AvailableModelInfo availableModelInfo = (AvailableModelInfo) next;
                MutableState mutableState12 = mutableState11;
                MutableState mutableState13 = mutableState10;
                MutableState mutableState14 = mutableState7;
                MutableState mutableState15 = mutableState8;
                MutableState mutableState16 = mutableState9;
                if ((StringsKt.contains$default((CharSequence) availableModelInfo.getId(), (CharSequence) ContentType.Image.TYPE, false, 2, (Object) null) || StringsKt.contains$default((CharSequence) availableModelInfo.getId(), (CharSequence) "tts", false, 2, (Object) null)) ? false : true) {
                    arrayList.add(next);
                }
                it = it2;
                mutableState11 = mutableState12;
                mutableState10 = mutableState13;
                mutableState9 = mutableState16;
                mutableState8 = mutableState15;
                mutableState7 = mutableState14;
            }
            final MutableState mutableState17 = mutableState7;
            final MutableState mutableState18 = mutableState11;
            final MutableState mutableState19 = mutableState8;
            final MutableState mutableState20 = mutableState9;
            final MutableState mutableState21 = mutableState10;
            ArrayList arrayList2 = arrayList;
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1525302718, "C245@12174L10,245@12064L132,246@12246L21,246@12205L300,251@12565L16,251@12591L65,251@12514L250,253@12884L10,253@12774L132,254@12956L21,254@12915L300,259@13275L16,259@13301L65,259@13224L250,261@13484L566,266@14060L40,269@14284L10,267@14109L276,274@14474L20,276@14547L52,272@14394L300,281@14787L24,283@14864L71,279@14703L331,288@15122L19,291@15215L103,286@15043L373,295@15459L240,301@15765L104,294@15425L444,323@16718L77,306@15909L771,325@16905L123,305@15879L1149:AdminPanelScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "مدل اول (از فهرست واقعی Gemini)" : "Model Slot 1 (Real Gemini IDs)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1691154375, "C:AdminPanelScreen.kt#2thlc2");
            composerStartRestartGroup.startReplaceGroup(1301479697);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*248@12424L32,248@12466L14,248@12378L103");
            ArrayList<AvailableModelInfo> arrayList3 = arrayList2;
            for (final AvailableModelInfo availableModelInfo2 : arrayList3) {
                ArrayList arrayList4 = arrayList3;
                boolean zAreEqual = Intrinsics.areEqual(AdminConfigTab$lambda$2(mutableState), availableModelInfo2.getId());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 152698384, "CC(remember):AdminPanelScreen.kt#9igjgp");
                boolean zChanged13 = composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changedInstance(availableModelInfo2) | composerStartRestartGroup.changed(mutableState2);
                Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
                if (zChanged13 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdminPanelScreenKt.AdminConfigTab$lambda$35$0$0$0$0(availableModelInfo2, mutableState, mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ChipKt.FilterChip(zAreEqual, (Function0) objRememberedValue13, ComposableLambdaKt.rememberComposableLambda(832946627, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$0$0$1(availableModelInfo2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, false, null, null, null, null, null, null, null, composerStartRestartGroup, 384, 0, 4088);
                arrayList3 = arrayList4;
                mutableState2 = mutableState2;
            }
            final MutableState mutableState22 = mutableState2;
            ArrayList<AvailableModelInfo> arrayList5 = arrayList3;
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strAdminConfigTab$lambda$8 = AdminConfigTab$lambda$8(mutableState3);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7810getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366427599, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged14 = composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (zChanged14 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$1$0(mutableState3, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$8, (Function1<? super String, Unit>) objRememberedValue14, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1422621351, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$2(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 8355768);
            TextKt.m3156TextNvy7gAk(z ? "مدل دوم (از فهرست واقعی Gemini)" : "Model Slot 2 (Real Gemini IDs)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierHorizontalScroll$default2);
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
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -795359362, "C:AdminPanelScreen.kt#2thlc2");
            composerStartRestartGroup.startReplaceGroup(-1411129734);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*256@13134L32,256@13176L14,256@13088L103");
            for (final AvailableModelInfo availableModelInfo3 : arrayList5) {
                boolean zAreEqual2 = Intrinsics.areEqual(AdminConfigTab$lambda$11(mutableState4), availableModelInfo3.getId());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1584616775, "CC(remember):AdminPanelScreen.kt#9igjgp");
                boolean zChanged15 = composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changedInstance(availableModelInfo3) | composerStartRestartGroup.changed(mutableState5);
                Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
                if (zChanged15 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue15 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdminPanelScreenKt.AdminConfigTab$lambda$35$3$0$0$0(availableModelInfo3, mutableState4, mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue15, ComposableLambdaKt.rememberComposableLambda(1076966380, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$3$0$1(availableModelInfo3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, false, null, null, null, null, null, null, null, composerStartRestartGroup, 384, 0, 4088);
            }
            composerStartRestartGroup.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strAdminConfigTab$lambda$17 = AdminConfigTab$lambda$17(mutableState6);
            KeyboardOptions keyboardOptions2 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7810getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366404879, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged16 = composerStartRestartGroup.changed(mutableState6);
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (zChanged16 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$4$0(mutableState6, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$17, (Function1<? super String, Unit>) objRememberedValue16, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(818693072, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$5(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions2, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 8355768);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor4);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1680085063, "C262@13608L18,262@13636L55,262@13555L240,263@13858L15,263@13883L53,263@13808L232:AdminPanelScreen.kt#2thlc2");
            String strAdminConfigTab$lambda$20 = AdminConfigTab$lambda$20(mutableState17);
            KeyboardOptions keyboardOptions3 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7810getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1716763049, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged17 = composerStartRestartGroup.changed(mutableState17);
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (zChanged17 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda45
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$6$0$0(mutableState17, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$20, (Function1<? super String, Unit>) objRememberedValue17, modifierWeight$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-531190965, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$6$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions3, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1572864, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 8355768);
            String strAdminConfigTab$lambda$23 = AdminConfigTab$lambda$23(mutableState19);
            KeyboardOptions keyboardOptions4 = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7810getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1716755052, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged18 = composerStartRestartGroup.changed(mutableState19);
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (zChanged18 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$6$2$0(mutableState19, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$23, (Function1<? super String, Unit>) objRememberedValue18, modifierWeight$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1286922636, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$6$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions4, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1572864, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 0, 8355768);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
            TextKt.m3156TextNvy7gAk(z ? "اطلاعات رسمی سازنده و پشتیبانی (فقط مدیر اصلی)" : "Official Creator & Support Identity (Admin Only)", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getTitleSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composerStartRestartGroup, 0, 0, 131066);
            String strAdminConfigTab$lambda$26 = AdminConfigTab$lambda$26(mutableState20);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "admin_creator_name_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366366507, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged19 = composerStartRestartGroup.changed(mutableState20);
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (zChanged19 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$7$0(mutableState20, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$26, (Function1<? super String, Unit>) objRememberedValue19, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1765860015, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$8(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 12582912, 0, 8257464);
            String strAdminConfigTab$lambda$29 = AdminConfigTab$lambda$29(mutableState21);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "admin_creator_telegram_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366356487, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged20 = composerStartRestartGroup.changed(mutableState21);
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (zChanged20 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$9$0(mutableState21, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$29, (Function1<? super String, Unit>) objRememberedValue20, modifierTestTag2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1581940338, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$10(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 12582912, 0, 8257464);
            String strAdminConfigTab$lambda$32 = AdminConfigTab$lambda$32(mutableState18);
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "admin_creator_message_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366345772, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged21 = composerStartRestartGroup.changed(mutableState18);
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (zChanged21 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue21 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$11$0(mutableState18, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue21);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strAdminConfigTab$lambda$32, (Function1<? super String, Unit>) objRememberedValue21, modifierTestTag3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-634773395, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$12(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 905969664, 0, 7602104);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366334767, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged22 = composerStartRestartGroup.changed(mutableState20) | composerStartRestartGroup.changed(mutableState21) | composerStartRestartGroup.changed(mutableState18);
            Object objRememberedValue22 = composerStartRestartGroup.rememberedValue();
            if (zChanged22 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$13$0(mutableState20, mutableState21, mutableState18);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue22);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.TextButton((Function0) objRememberedValue22, columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1234476828, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$14(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306368, 508);
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
            Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(50.0f)), "admin_save_config_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -366319836, "CC(remember):AdminPanelScreen.kt#9igjgp");
            if ((i4 & 14) != 4) {
                if ((i4 & 8) != 0) {
                    radinViewModel2 = radinViewModel;
                    if (composerStartRestartGroup.changedInstance(radinViewModel2)) {
                    }
                    zChanged = z2 | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState22) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState5) | composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changed(mutableState17) | composerStartRestartGroup.changed(mutableState19) | composerStartRestartGroup.changed(mutableState20) | composerStartRestartGroup.changed(mutableState21) | composerStartRestartGroup.changed(mutableState18);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        radinViewModel3 = radinViewModel2;
                        i2 = 54;
                        Function0 function0 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda35
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AdminPanelScreenKt.AdminConfigTab$lambda$35$15$0(radinViewModel3, mutableState, mutableState22, mutableState3, mutableState4, mutableState5, mutableState6, mutableState17, mutableState19, mutableState20, mutableState21, mutableState18);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(function0);
                        objRememberedValue = function0;
                    } else {
                        radinViewModel3 = radinViewModel2;
                        i2 = 54;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierTestTag4, false, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2026871953, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return AdminPanelScreenKt.AdminConfigTab$lambda$35$16(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, i2), composerStartRestartGroup, 805306416, 492);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    radinViewModel2 = radinViewModel;
                }
                z2 = false;
                zChanged = z2 | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState22) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState5) | composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changed(mutableState17) | composerStartRestartGroup.changed(mutableState19) | composerStartRestartGroup.changed(mutableState20) | composerStartRestartGroup.changed(mutableState21) | composerStartRestartGroup.changed(mutableState18);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    radinViewModel3 = radinViewModel2;
                    i2 = 54;
                    Function0 function1 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdminPanelScreenKt.AdminConfigTab$lambda$35$15$0(radinViewModel3, mutableState, mutableState22, mutableState3, mutableState4, mutableState5, mutableState6, mutableState17, mutableState19, mutableState20, mutableState21, mutableState18);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    radinViewModel3 = radinViewModel2;
                    i2 = 54;
                    Function0 function2 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda35
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AdminPanelScreenKt.AdminConfigTab$lambda$35$15$0(radinViewModel3, mutableState, mutableState22, mutableState3, mutableState4, mutableState5, mutableState6, mutableState17, mutableState19, mutableState20, mutableState21, mutableState18);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(function2);
                    objRememberedValue = function2;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag4, false, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2026871953, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$16(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, i2), composerStartRestartGroup, 805306416, 492);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                radinViewModel2 = radinViewModel;
            }
            z2 = true;
            zChanged = z2 | composerStartRestartGroup.changed(mutableState) | composerStartRestartGroup.changed(mutableState22) | composerStartRestartGroup.changed(mutableState3) | composerStartRestartGroup.changed(mutableState4) | composerStartRestartGroup.changed(mutableState5) | composerStartRestartGroup.changed(mutableState6) | composerStartRestartGroup.changed(mutableState17) | composerStartRestartGroup.changed(mutableState19) | composerStartRestartGroup.changed(mutableState20) | composerStartRestartGroup.changed(mutableState21) | composerStartRestartGroup.changed(mutableState18);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                radinViewModel3 = radinViewModel2;
                i2 = 54;
                Function0 function3 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$15$0(radinViewModel3, mutableState, mutableState22, mutableState3, mutableState4, mutableState5, mutableState6, mutableState17, mutableState19, mutableState20, mutableState21, mutableState18);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function3);
                objRememberedValue = function3;
            } else {
                radinViewModel3 = radinViewModel2;
                i2 = 54;
                Function0 function4 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdminPanelScreenKt.AdminConfigTab$lambda$35$15$0(radinViewModel3, mutableState, mutableState22, mutableState3, mutableState4, mutableState5, mutableState6, mutableState17, mutableState19, mutableState20, mutableState21, mutableState18);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function4);
                objRememberedValue = function4;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag4, false, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(2026871953, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$35$16(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, i2), composerStartRestartGroup, 805306416, 492);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminConfigTab$lambda$36(radinViewModel3, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String AdminConfigTab$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$11(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$14(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$17(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$20(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$23(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$26(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$29(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminConfigTab$lambda$32(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$0$0$0$0(AvailableModelInfo availableModelInfo, MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(availableModelInfo.getId());
        mutableState2.setValue(availableModelInfo.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$0$0$1(AvailableModelInfo availableModelInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C248@12468L10:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(832946627, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:248)");
            }
            TextKt.m3156TextNvy7gAk(availableModelInfo.getId(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C251@12593L61:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1422621351, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:251)");
            }
            TextKt.m3156TextNvy7gAk(z ? "سهمیه پیام مدل ۱" : "Model 1 Quota Limit", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$3$0$0$0(AvailableModelInfo availableModelInfo, MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(availableModelInfo.getId());
        mutableState2.setValue(availableModelInfo.getName());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$3$0$1(AvailableModelInfo availableModelInfo, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C256@13178L10:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1076966380, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:256)");
            }
            TextKt.m3156TextNvy7gAk(availableModelInfo.getId(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$4$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$5(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C259@13303L61:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(818693072, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:259)");
            }
            TextKt.m3156TextNvy7gAk(z ? "سهمیه پیام مدل ۲" : "Model 2 Quota Limit", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$6$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$6$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C262@13638L51:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-531190965, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:262)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ساعت انتظار" : "Cooldown Hours", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$6$2$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$6$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C263@13885L49:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1286922636, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:263)");
            }
            TextKt.m3156TextNvy7gAk(z ? "روزهای رایگان" : "Trial Days", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$7$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$8(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C276@14549L48:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1765860015, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:276)");
            }
            TextKt.m3156TextNvy7gAk(z ? "نام سازنده" : "Creator Name", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$9$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$10(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C283@14866L67:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1581940338, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:283)");
            }
            TextKt.m3156TextNvy7gAk(z ? "آیدی تلگرام سازنده" : "Creator Telegram Handle", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$11$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$12(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C291@15217L99:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-634773395, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:291)");
            }
            TextKt.m3156TextNvy7gAk(z ? "متن ثابت پاسخ هوش مصنوعی و پشتیبانی" : "Official Support / AI Identity Message", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$13$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3) {
        mutableState.setValue(RadinCreatorIdentity.DEFAULT_CREATOR_NAME);
        mutableState2.setValue(RadinCreatorIdentity.DEFAULT_CREATOR_TELEGRAM);
        mutableState3.setValue(RadinCreatorIdentity.DEFAULT_OFFICIAL_REPLY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$14(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C302@15779L80:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1234476828, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:302)");
            }
            TextKt.m3156TextNvy7gAk(z ? "بازگردانی به متن پیش\u200cفرض رسمی" : "Reset to Official Default", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$15$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11) {
        String strAdminConfigTab$lambda$2 = AdminConfigTab$lambda$2(mutableState);
        String strAdminConfigTab$lambda$5 = AdminConfigTab$lambda$5(mutableState2);
        Long longOrNull = StringsKt.toLongOrNull(AdminConfigTab$lambda$8(mutableState3));
        long jLongValue = longOrNull != null ? longOrNull.longValue() : 15L;
        String strAdminConfigTab$lambda$11 = AdminConfigTab$lambda$11(mutableState4);
        String strAdminConfigTab$lambda$14 = AdminConfigTab$lambda$14(mutableState5);
        Long longOrNull2 = StringsKt.toLongOrNull(AdminConfigTab$lambda$17(mutableState6));
        long jLongValue2 = longOrNull2 != null ? longOrNull2.longValue() : 25L;
        Long longOrNull3 = StringsKt.toLongOrNull(AdminConfigTab$lambda$20(mutableState7));
        long jLongValue3 = longOrNull3 != null ? longOrNull3.longValue() : 3L;
        Long longOrNull4 = StringsKt.toLongOrNull(AdminConfigTab$lambda$23(mutableState8));
        radinViewModel.adminSaveSystemConfig(new CloudSystemConfig(null, strAdminConfigTab$lambda$2, strAdminConfigTab$lambda$5, jLongValue, strAdminConfigTab$lambda$11, strAdminConfigTab$lambda$14, jLongValue2, jLongValue3, longOrNull4 != null ? longOrNull4.longValue() : 5L, AdminConfigTab$lambda$26(mutableState9), AdminConfigTab$lambda$29(mutableState10), AdminConfigTab$lambda$32(mutableState11), null, FragmentTransaction.TRANSIT_FRAGMENT_OPEN, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminConfigTab$lambda$35$16(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C326@16919L99:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2026871953, i, -1, "com.example.ui.screens.AdminConfigTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:326)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ذخیره تنظیمات در Backend" : "Save Backend Config", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void AdminReferralsTab(final RadinViewModel radinViewModel, boolean z, Composer composer, final int i) {
        int i2;
        Object obj;
        final boolean z2 = z;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1174682139);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminReferralsTab)N(viewModel,isFa)333@17170L29,334@17233L7,335@17260L31,336@17309L31,337@17360L32,338@17415L33,343@17602L4525,340@17454L4673:AdminPanelScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel) : composerStartRestartGroup.changedInstance(radinViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        boolean z3 = false;
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1174682139, i2, -1, "com.example.ui.screens.AdminReferralsTab (AdminPanelScreen.kt:332)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getAdminReferralCodes(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 706869764, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 706871332, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 706872965, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(DiskLruCache.VERSION, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 706874726, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 706885202, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChangedInstance = ((i2 & 112) == 32) | composerStartRestartGroup.changedInstance(radinExtraColors);
            if ((i2 & 14) == 4 || ((i2 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel))) {
                z3 = true;
            }
            boolean zChanged = zChangedInstance | z3 | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                z2 = z;
                obj = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0(z2, radinExtraColors, radinViewModel, mutableState, mutableState2, mutableState3, mutableState4, stateCollectAsStateWithLifecycle, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue5;
                z2 = z;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierM1049paddingVpY3zN4$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_4, null, null, false, null, (Function1) obj, composerStartRestartGroup, 24582, 494);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$14(radinViewModel, z2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String AdminReferralsTab$lambda$2(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminReferralsTab$lambda$5(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AdminReferralsTab$lambda$8(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean AdminReferralsTab$lambda$11(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AdminReferralsTab$lambda$12(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0(final boolean z, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, State state, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1599790522, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda19
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0(z, radinExtraColors, radinViewModel, mutableState, mutableState2, mutableState3, mutableState4, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final List<CloudReferralCode> listAdminReferralsTab$lambda$0 = AdminReferralsTab$lambda$0(state);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda20
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$1((CloudReferralCode) obj);
            }
        };
        final AdminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$1 adminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(CloudReferralCode cloudReferralCode) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((CloudReferralCode) obj);
            }
        };
        LazyColumn.items(listAdminReferralsTab$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listAdminReferralsTab$lambda$0.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return adminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$1.invoke(listAdminReferralsTab$lambda$0.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$lambda$13$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final CloudReferralCode cloudReferralCode = (CloudReferralCode) listAdminReferralsTab$lambda$0.get(i);
                composer.startReplaceGroup(414328026);
                ComposerKt.sourceInformation(composer, "CN(c)*387@20720L11,389@20879L1173,385@20622L1430:AdminPanelScreen.kt#2thlc2");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                final RadinViewModel radinViewModel2 = radinViewModel;
                final RadinExtraColors radinExtraColors2 = radinExtraColors;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1505402286, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$1$1$3$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C390@20897L1141:AdminPanelScreen.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1505402286, i4, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:390)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                        final CloudReferralCode cloudReferralCode2 = cloudReferralCode;
                        final RadinViewModel radinViewModel3 = radinViewModel2;
                        RadinExtraColors radinExtraColors3 = radinExtraColors2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer2, 54);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1047padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -453023737, "C395@21138L543,403@21747L43,403@21702L89,404@21833L39,404@21812L208:AdminPanelScreen.kt#2thlc2");
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 1969747175, "C396@21262L10,396@21203L116,399@21519L10,397@21344L315:AdminPanelScreen.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(cloudReferralCode2.getLabel() + " (" + cloudReferralCode2.getMaskedHint() + ")", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getTitleSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer2, 0, 0, 131070);
                        String upperCase = cloudReferralCode2.getGrantsRole().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                        String upperCase2 = cloudReferralCode2.getGrantsPlan().toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(upperCase2, "toUpperCase(...)");
                        TextKt.m3156TextNvy7gAk(upperCase + " • " + upperCase2 + " • " + cloudReferralCode2.getUsedCount() + DomExceptionUtils.SEPARATOR + cloudReferralCode2.getMaxUses(), null, radinExtraColors3.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        boolean active = cloudReferralCode2.getActive();
                        ComposerKt.sourceInformationMarkerStart(composer2, 1093783637, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudReferralCode2);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function1) new Function1<Boolean, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$1$1$3$1$1$2$1
                                @Override // kotlin.jvm.functions.Function1
                                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                                    invoke(bool.booleanValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(boolean z2) {
                                    radinViewModel3.adminToggleReferral(cloudReferralCode2.getId(), z2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        SwitchKt.Switch(active, (Function1) objRememberedValue, null, null, false, null, null, composer2, 0, 124);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1093786385, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudReferralCode2);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminReferralsTab$1$1$3$1$1$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminDeleteReferral(cloudReferralCode2.getId());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.getLambda$1619068652$app(), composer2, 1572864, 62);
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
                }, composer, 54), composer, 12582912, 120);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(LazyColumn, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.getLambda$322858225$app(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0(final boolean z, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C345@17651L2902,345@17631L2922:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1599790522, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:345)");
            }
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(-510841361, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0(z, radinExtraColors, radinViewModel, mutableState, mutableState2, mutableState3, mutableState4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 48, 1);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0(final boolean z, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, MutableState mutableState4, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        final MutableState mutableState5;
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C346@17669L2870:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-510841361, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:346)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -471115943, "C349@17970L10,347@17784L265,351@18121L16,351@18166L79,351@18070L244,352@18384L14,352@18427L47,352@18335L176,353@18583L16,353@18628L58,353@18532L262,354@18815L368,373@20053L77,359@19246L695,375@20249L272,358@19204L1317:AdminPanelScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "ساخت کد معرف جدید (ذخیره به صورت هش SHA-256)" : "Create Secret Referral Code (SHA-256 Hashed)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            String strAdminReferralsTab$lambda$2 = AdminReferralsTab$lambda$2(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "admin_ref_code_input");
            ComposerKt.sourceInformationMarkerStart(composer, -1539209879, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strAdminReferralsTab$lambda$2, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1365538465, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12582912, 0, 8257464);
            String strAdminReferralsTab$lambda$5 = AdminReferralsTab$lambda$5(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1539201465, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$2$0(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strAdminReferralsTab$lambda$5, (Function1<? super String, Unit>) objRememberedValue2, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1313359432, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12582912, 0, 8257464);
            String strAdminReferralsTab$lambda$8 = AdminReferralsTab$lambda$8(mutableState3);
            KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7810getNumberPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1539195095, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue3 = composer.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$4$0(mutableState3, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strAdminReferralsTab$lambda$8, (Function1<? super String, Unit>) objRememberedValue3, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-19439769, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$5(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12779520, 0, 8224696);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default3);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 692222168, "C355@18979L90,356@19141L19,356@19094L67:AdminPanelScreen.kt#2thlc2");
            boolean z2 = false;
            TextKt.m3156TextNvy7gAk(z ? "اعطای سطح دسترسی مدیر اصلی + نامحدود" : "Grant Main Admin + Unlimited", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            boolean zAdminReferralsTab$lambda$11 = AdminReferralsTab$lambda$11(mutableState4);
            ComposerKt.sourceInformationMarkerStart(composer, -254759896, "CC(remember):AdminPanelScreen.kt#9igjgp");
            Object objRememberedValue4 = composer.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                mutableState5 = mutableState4;
                objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$6$0$0(mutableState5, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            } else {
                mutableState5 = mutableState4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(zAdminReferralsTab$lambda$11, (Function1) objRememberedValue4, null, null, false, null, null, composer, 48, 124);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (StringsKt.trim((CharSequence) AdminReferralsTab$lambda$2(mutableState)).toString().length() >= 4) {
                z2 = true;
            }
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composer, 24624, 12);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "admin_ref_create_button");
            ComposerKt.sourceInformationMarkerStart(composer, -1539173200, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState6 = mutableState5;
                Function0 function0 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$7$0(radinViewModel, mutableState, mutableState2, mutableState6, mutableState3);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue5 = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue5, modifierTestTag2, z2, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1048444105, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda55
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminReferralsTab$lambda$13$0$0$0$0$8(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 488);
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
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C351@18168L75:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1365538465, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:351)");
            }
            TextKt.m3156TextNvy7gAk(z ? "کد محرمانه (هرگز در APK ذخیره نمی\u200cشود)" : "Secret Code", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$2$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C352@18429L43:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1313359432, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:352)");
            }
            TextKt.m3156TextNvy7gAk(z ? "برچسب توضیحی" : TextFieldImplKt.LabelId, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$4$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$5(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C353@18630L54:AdminPanelScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-19439769, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:353)");
            }
            TextKt.m3156TextNvy7gAk(z ? "حداکثر تعداد استفاده" : "Max Uses", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$6$0$0(MutableState mutableState, boolean z) {
        AdminReferralsTab$lambda$12(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$7$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        if (StringsKt.trim((CharSequence) AdminReferralsTab$lambda$2(mutableState)).toString().length() >= 4) {
            String strAdminReferralsTab$lambda$2 = AdminReferralsTab$lambda$2(mutableState);
            String strAdminReferralsTab$lambda$5 = AdminReferralsTab$lambda$5(mutableState2);
            if (StringsKt.isBlank(strAdminReferralsTab$lambda$5)) {
                strAdminReferralsTab$lambda$5 = AdminReferralsTab$lambda$11(mutableState3) ? "Main Admin Key" : "VIP Pass";
            }
            String str = strAdminReferralsTab$lambda$5;
            String str2 = AdminReferralsTab$lambda$11(mutableState3) ? "admin" : "user";
            Long longOrNull = StringsKt.toLongOrNull(AdminReferralsTab$lambda$8(mutableState4));
            radinViewModel.adminCreateReferral(strAdminReferralsTab$lambda$2, str, str2, "unlimited", longOrNull != null ? longOrNull.longValue() : 1L);
            mutableState.setValue("");
            mutableState2.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminReferralsTab$lambda$13$0$0$0$0$8(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C376@20275L50,377@20350L38,378@20413L86:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1048444105, i, -1, "com.example.ui.screens.AdminReferralsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:376)");
            }
            IconKt.m2604Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ایجاد کد امن" : "Create Hashed Code", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AdminReferralsTab$lambda$13$0$1(CloudReferralCode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Code duplicated, block: B:79:0x027c  */
    /* JADX WARN: Code duplicated, block: B:83:0x0288  */
    /* JADX WARN: Code duplicated, block: B:86:0x02c0  */
    private static final void AdminPersonalitiesTab(final RadinViewModel radinViewModel, boolean z, Composer composer, final int i) {
        final RadinViewModel radinViewModel2;
        final boolean z2;
        Composer composer2;
        final boolean z3;
        boolean z4;
        boolean z5;
        Object objRememberedValue;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1039672689);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminPersonalitiesTab)N(viewModel,isFa)416@22269L29,417@22332L7,420@22398L2994:AdminPanelScreen.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel) : composerStartRestartGroup.changedInstance(radinViewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = i2;
        if (composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1039672689, i3, -1, "com.example.ui.screens.AdminPersonalitiesTab (AdminPanelScreen.kt:415)");
            }
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getCustomPersonalities(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            List<RadinPersonality> listAdminPersonalitiesTab$lambda$0 = AdminPersonalitiesTab$lambda$0(stateCollectAsStateWithLifecycle);
            ArrayList arrayList = new ArrayList();
            for (Object obj : listAdminPersonalitiesTab$lambda$0) {
                if (((RadinPersonality) obj).isGlobalAdmin()) {
                    arrayList.add(obj);
                }
            }
            final ArrayList arrayList2 = arrayList;
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1614352021, "C442@23471L77,422@22559L874,444@23608L255,421@22529L1334,450@23966L1420,450@23873L1513:AdminPanelScreen.kt#2thlc2");
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1610493137, "CC(remember):AdminPanelScreen.kt#9igjgp");
            int i4 = i3 & 14;
            int i5 = i3 & 112;
            boolean z6 = (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel))) | (i5 == 32);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (z6 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                z3 = z;
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$0$0(radinViewModel, z3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                z3 = z;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue2, modifierFillMaxWidth$default, false, null, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(259999733, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$1(z3, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 492);
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1610447567, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(arrayList2) | composerStartRestartGroup.changedInstance(radinExtraColors) | (i5 == 32);
            if (i4 != 4) {
                if ((i3 & 8) != 0) {
                    radinViewModel2 = radinViewModel;
                    if (composerStartRestartGroup.changedInstance(radinViewModel2)) {
                    }
                    z5 = zChangedInstance | z4;
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z5 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        z2 = z;
                        objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0(arrayList2, radinExtraColors, radinViewModel2, z2, (LazyListScope) obj2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        z2 = z;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    LazyDslKt.LazyColumn(modifierWeight$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_5, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 24576, 494);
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
                } else {
                    radinViewModel2 = radinViewModel;
                }
                z4 = false;
                z5 = zChangedInstance | z4;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (z5) {
                    z2 = z;
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0(arrayList2, radinExtraColors, radinViewModel2, z2, (LazyListScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    z2 = z;
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0(arrayList2, radinExtraColors, radinViewModel2, z2, (LazyListScope) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                LazyDslKt.LazyColumn(modifierWeight$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_5, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 24576, 494);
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
            } else {
                radinViewModel2 = radinViewModel;
            }
            z4 = true;
            z5 = zChangedInstance | z4;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z5) {
                z2 = z;
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0(arrayList2, radinExtraColors, radinViewModel2, z2, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                z2 = z;
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0(arrayList2, radinExtraColors, radinViewModel2, z2, (LazyListScope) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyDslKt.LazyColumn(modifierWeight$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_5, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 24576, 494);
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
        } else {
            radinViewModel2 = radinViewModel;
            z2 = z;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$3(radinViewModel2, z2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPersonalitiesTab$lambda$2$0$0(RadinViewModel radinViewModel, boolean z) {
        radinViewModel.saveCustomPersonality(null, "NEW GLOBAL PERSONA", "شخصیت عمومی جدید", z ? "ویرایش کنید" : "Edit description", "CORE", "professional", "balanced", 3, "structured", "Act as a specialist assistant published by RADIN ADMIN.", DebugKt.DEBUG_PROPERTY_VALUE_AUTO, "#00D4FF", "#1E6FFF", "sparkles", true, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPersonalitiesTab$lambda$2$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C445@23622L50,446@23685L38,447@23736L117:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(259999733, i, -1, "com.example.ui.screens.AdminPersonalitiesTab.<anonymous>.<anonymous> (AdminPanelScreen.kt:445)");
            }
            IconKt.m2604Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "افزودن شخصیت عمومی برای همه کاربران" : "Publish Global Personality", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminPersonalitiesTab$lambda$2$2$0(final List list, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda4
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdminPanelScreenKt.AdminPersonalitiesTab$lambda$2$2$0$0((RadinPersonality) obj);
            }
        };
        final AdminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$1 adminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RadinPersonality radinPersonality) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RadinPersonality) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return adminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$lambda$2$2$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final RadinPersonality radinPersonality = (RadinPersonality) list.get(i);
                composer.startReplaceGroup(-1320965804);
                ComposerKt.sourceInformation(composer, "CN(p)*454@24141L11,456@24308L1054,452@24035L1327:AdminPanelScreen.kt#2thlc2");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                final RadinViewModel radinViewModel2 = radinViewModel;
                final boolean z2 = z;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-159685243, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$1$3$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C457@24330L1014:AdminPanelScreen.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-159685243, i4, -1, "com.example.ui.screens.AdminPersonalitiesTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:457)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                        final RadinPersonality radinPersonality2 = radinPersonality;
                        final RadinViewModel radinViewModel3 = radinViewModel2;
                        boolean z3 = z2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer2, 54);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1047padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 435375137, "C458@24497L34,459@24556L319,463@24921L38,463@24900L171,466@25117L49,466@25096L226:AdminPanelScreen.kt#2thlc2");
                        PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(radinPersonality2, Dp.m8124constructorimpl(40.0f), null, composer2, RadinPersonality.$stable | 48, 4);
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1212676828, "C460@24625L66,461@24762L10,461@24806L11,461@24720L129:AdminPanelScreen.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(z3 ? radinPersonality2.getNameFa() : radinPersonality2.getName(), null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 1572864, 0, 262078);
                        TextKt.m3156TextNvy7gAk(radinPersonality2.getShortDescFa(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 24576, 114682);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1232868849, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(radinPersonality2);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$1$3$1$2$1$1$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.openPersonalityEditor(radinPersonality2);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.m8727getLambda$602214777$app(), composer2, 1572864, 62);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1232862566, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance2 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(radinPersonality2);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminPersonalitiesTab$1$3$1$2$1$1$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.deleteCustomPersonality(radinPersonality2.getId(), true);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.getLambda$1882351870$app(), composer2, 1572864, 62);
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
                }, composer, 54), composer, 12582912, 120);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AdminPersonalitiesTab$lambda$2$2$0$0(RadinPersonality it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    private static final void AdminLogsTab(final RadinViewModel radinViewModel, final boolean z, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(226028394);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AdminLogsTab)N(viewModel,isFa)478@25520L29,479@25588L29,480@25651L7,487@25923L2387,484@25775L2535:AdminPanelScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(radinViewModel) : composerStartRestartGroup.changedInstance(radinViewModel) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        int i3 = i2;
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(226028394, i3, -1, "com.example.ui.screens.AdminLogsTab (AdminPanelScreen.kt:477)");
            }
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getAdminServiceLogs(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(radinViewModel.getAdminUsers(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Iterator<T> it = AdminLogsTab$lambda$1(stateCollectAsStateWithLifecycle2).iterator();
            long totalMessagesUsed = 0;
            while (it.hasNext()) {
                totalMessagesUsed += ((CloudSubscription) it.next()).getTotalMessagesUsed();
            }
            Iterator<T> it2 = AdminLogsTab$lambda$1(stateCollectAsStateWithLifecycle2).iterator();
            long totalApiErrors = 0;
            while (it2.hasNext()) {
                totalApiErrors += ((CloudSubscription) it2.next()).getTotalApiErrors();
            }
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1830026851, "CC(remember):AdminPanelScreen.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | ((i3 & 112) == 32) | composerStartRestartGroup.changedInstance(radinExtraColors) | composerStartRestartGroup.changed(totalMessagesUsed) | composerStartRestartGroup.changed(totalApiErrors) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(radinViewModel)));
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                final long j = totalApiErrors;
                composer2 = composerStartRestartGroup;
                final long j2 = totalMessagesUsed;
                Function1 function1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AdminPanelScreenKt.AdminLogsTab$lambda$4$0(z, radinExtraColors, j2, j, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle, radinViewModel, (LazyListScope) obj);
                    }
                };
                composer2.updateRememberedValue(function1);
                objRememberedValue = function1;
            } else {
                composer2 = composerStartRestartGroup;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composerStartRestartGroup = composer2;
            LazyDslKt.LazyColumn(modifierM1049paddingVpY3zN4$default, null, null, false, horizontalOrVerticalM739spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue, composerStartRestartGroup, 24582, 494);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.AdminLogsTab$lambda$5(radinViewModel, z, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminLogsTab$lambda$4$0(final boolean z, final RadinExtraColors radinExtraColors, final long j, final long j2, final State state, State state2, final RadinViewModel radinViewModel, LazyListScope LazyColumn) {
        LazyListScope lazyListScope;
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(841319029, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda47
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return AdminPanelScreenKt.AdminLogsTab$lambda$4$0$0(z, radinExtraColors, j, j2, state, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        if (AdminLogsTab$lambda$0(state2).isEmpty()) {
            LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(688188474, true, new Function3() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AdminPanelScreenKt.AdminLogsTab$lambda$4$0$1(z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 3, null);
            lazyListScope = LazyColumn;
        } else {
            lazyListScope = LazyColumn;
        }
        final List<CloudServiceLog> listAdminLogsTab$lambda$0 = AdminLogsTab$lambda$0(state2);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda49
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AdminPanelScreenKt.AdminLogsTab$lambda$4$0$2((CloudServiceLog) obj);
            }
        };
        final AdminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$1 adminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(CloudServiceLog cloudServiceLog) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((CloudServiceLog) obj);
            }
        };
        lazyListScope.items(listAdminLogsTab$lambda$0.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listAdminLogsTab$lambda$0.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return adminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$1.invoke(listAdminLogsTab$lambda$0.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$lambda$4$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final CloudServiceLog cloudServiceLog = (CloudServiceLog) listAdminLogsTab$lambda$0.get(i);
                composer.startReplaceGroup(-1827041967);
                ComposerKt.sourceInformation(composer, "CN(log)*510@26962L11,511@27073L11,512@27154L1081,508@26864L1371:AdminPanelScreen.kt#2thlc2");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                final RadinViewModel radinViewModel2 = radinViewModel;
                final boolean z2 = z;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-753681796, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$1$1$4$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        Date date;
                        ComposerKt.sourceInformation(composer2, "C513@27172L1049:AdminPanelScreen.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-753681796, i4, -1, "com.example.ui.screens.AdminLogsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:513)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
                        Alignment.Vertical top = Alignment.INSTANCE.getTop();
                        final RadinViewModel radinViewModel3 = radinViewModel2;
                        final CloudServiceLog cloudServiceLog2 = cloudServiceLog;
                        final boolean z3 = z2;
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1047padding3ABfNKs);
                        Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, 256984701, "C514@27269L772,523@28083L36,523@28121L82,523@28062L141:AdminPanelScreen.kt#2thlc2");
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(3.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierWeight$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor2);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -926545518, "C515@27447L10,515@27565L11,515@27384L199,516@27648L10,516@27608L61,519@27891L10,520@27964L11,517@27694L325:AdminPanelScreen.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(cloudServiceLog2.getSeverity() + " • " + cloudServiceLog2.getModelId(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null), composer2, 0, 0, 131066);
                        TextKt.m3156TextNvy7gAk(cloudServiceLog2.getMessage(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 0, 131070);
                        String userEmail = cloudServiceLog2.getUserEmail();
                        if (userEmail == null) {
                            userEmail = StringsKt.take(cloudServiceLog2.getUserId(), 10);
                        }
                        ReferralHashUtil referralHashUtil = ReferralHashUtil.INSTANCE;
                        Timestamp createdAt = cloudServiceLog2.getCreatedAt();
                        TextKt.m3156TextNvy7gAk(userEmail + " • " + referralHashUtil.formatDate((createdAt == null || (date = createdAt.toDate()) == null) ? 0L : date.getTime()), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 1116693636, "CC(remember):AdminPanelScreen.kt#9igjgp");
                        boolean zChangedInstance = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(cloudServiceLog2);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$1$1$4$1$1$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel3.adminDeleteLog(cloudServiceLog2.getId());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-2053712611, true, new Function3<RowScope, Composer, Integer, Unit>() { // from class: com.example.ui.screens.AdminPanelScreenKt$AdminLogsTab$1$1$4$1$1$3
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(RowScope rowScope, Composer composer3, Integer num) {
                                invoke(rowScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(RowScope TextButton, Composer composer3, int i5) {
                                Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
                                ComposerKt.sourceInformation(composer3, "C524@28147L34:AdminPanelScreen.kt#2thlc2");
                                if (!composer3.shouldExecute((i5 & 17) != 16, i5 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-2053712611, i5, -1, "com.example.ui.screens.AdminLogsTab.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:524)");
                                }
                                TextKt.m3156TextNvy7gAk(z3 ? "حذف" : "Clear", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer3, 0, 0, 262142);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composer2, 54), composer2, 805306368, 510);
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
                }, composer, 54), composer, 12582912, 120);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        LazyListScope.item$default(lazyListScope, null, null, ComposableSingletons$AdminPanelScreenKt.INSTANCE.getLambda$999623902$app(), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AdminLogsTab$lambda$4$0$0(boolean z, RadinExtraColors radinExtraColors, long j, long j2, State state, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C489@25952L437:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(841319029, i, -1, "com.example.ui.screens.AdminLogsTab.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:489)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, companion);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2129217974, "C490@26027L98,491@26142L103,492@26336L11,492@26262L113:AdminPanelScreen.kt#2thlc2");
            m8695StatChipCardcf5BqRc(z ? "کاربران" : "Users", String.valueOf(AdminLogsTab$lambda$1(state).size()), radinExtraColors.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
            m8695StatChipCardcf5BqRc(z ? "پیام کل" : "Messages", String.valueOf(j), ColorKt.Color(4279286145L), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 384, 0);
            m8695StatChipCardcf5BqRc(z ? "خطاها" : "Errors", String.valueOf(j2), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composer, 0, 0);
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
    public static final Unit AdminLogsTab$lambda$4$0$1(boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C500@26612L10,501@26677L11,498@26466L314:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(688188474, i, -1, "com.example.ui.screens.AdminLogsTab.<anonymous>.<anonymous>.<anonymous> (AdminPanelScreen.kt:498)");
            }
            String str = z ? "هیچ خطایی در سرور ثبت نشده است." : "No service errors logged.";
            String str2 = str;
            TextKt.m3156TextNvy7gAk(str2, PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object AdminLogsTab$lambda$4$0$2(CloudServiceLog it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x00eb  */
    /* JADX WARN: Code duplicated, block: B:50:0x00ef  */
    /* JADX WARN: Code duplicated, block: B:53:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: StatChipCard-cf5BqRc, reason: not valid java name */
    private static final void m8695StatChipCardcf5BqRc(final String str, final String str2, long j, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        final long j2 = j;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1501054135);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(StatChipCard)N(label,value,color:c#ui.graphics.Color,modifier)539@28629L392,535@28432L589:AdminPanelScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j2) ? 256 : 128;
        }
        int i4 = i2 & 8;
        if (i4 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i3 & 1171) != 1170) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
            } else {
                if (i4 != 0) {
                    modifier4 = Modifier.INSTANCE;
                } else {
                    modifier4 = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1501054135, i3, -1, "com.example.ui.screens.StatChipCard (AdminPanelScreen.kt:534)");
                }
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
                long jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(j2, 0.14f, 0.0f, 0.0f, 0.0f, 14, null);
                j2 = j;
                composer2 = composerStartRestartGroup;
                modifier3 = modifier4;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(modifier4, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j2, 0.45f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, jM5311copywmQWz5c$default, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-561850866, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdminPanelScreenKt.StatChipCard_cf5BqRc$lambda$0(str2, j2, str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12582912, 120);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AdminPanelScreenKt.StatChipCard_cf5BqRc$lambda$1(str, str2, j2, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i3 & 1171) != 1170) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
        } else {
            if (i4 != 0) {
                modifier4 = Modifier.INSTANCE;
            } else {
                modifier4 = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1501054135, i3, -1, "com.example.ui.screens.StatChipCard (AdminPanelScreen.kt:534)");
            }
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
            long jM5311copywmQWz5c$default2 = Color.m5311copywmQWz5c$default(j2, 0.14f, 0.0f, 0.0f, 0.0f, 14, null);
            j2 = j;
            composer2 = composerStartRestartGroup;
            modifier3 = modifier4;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(modifier4, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j2, 0.45f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_5, jM5311copywmQWz5c$default2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-561850866, true, new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.StatChipCard_cf5BqRc$lambda$0(str2, j2, str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AdminPanelScreenKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AdminPanelScreenKt.StatChipCard_cf5BqRc$lambda$1(str, str2, j2, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit StatChipCard_cf5BqRc$lambda$0(String str, long j, String str2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C540@28639L376:AdminPanelScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-561850866, i, -1, "com.example.ui.screens.StatChipCard.<anonymous> (AdminPanelScreen.kt:540)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1813554210, "C541@28782L10,541@28748L143,542@28938L10,542@28983L11,542@28904L101:AdminPanelScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(str, null, j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null), composer, 0, 0, 131066);
            TextKt.m3156TextNvy7gAk(str2, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 0, 0, 131066);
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

    private static final RadinSettings AdminPanelScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final DualModelQuotaSnapshot AdminPanelScreen$lambda$1(State<DualModelQuotaSnapshot> state) {
        return state.getValue();
    }

    private static final List<CloudSubscription> AdminUsersTab$lambda$0(State<? extends List<CloudSubscription>> state) {
        return state.getValue();
    }

    private static final CloudSystemConfig AdminConfigTab$lambda$0(State<CloudSystemConfig> state) {
        return state.getValue();
    }

    private static final List<CloudReferralCode> AdminReferralsTab$lambda$0(State<? extends List<CloudReferralCode>> state) {
        return state.getValue();
    }

    private static final List<RadinPersonality> AdminPersonalitiesTab$lambda$0(State<? extends List<RadinPersonality>> state) {
        return state.getValue();
    }

    private static final List<CloudServiceLog> AdminLogsTab$lambda$0(State<? extends List<CloudServiceLog>> state) {
        return state.getValue();
    }

    private static final List<CloudSubscription> AdminLogsTab$lambda$1(State<? extends List<CloudSubscription>> state) {
        return state.getValue();
    }
}
