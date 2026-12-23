package com.example.ui.screens;

import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScope;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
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
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.rounded.AddKt;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.SliderKt;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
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
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorFilter;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import com.example.R;
import com.example.data.local.RadinSettings;
import com.example.data.model.PersonalityCategory;
import com.example.data.model.RadinPersonalitiesKt;
import com.example.data.model.RadinPersonality;
import com.example.data.model.ToneOption;
import com.example.ui.components.PersonalityAvatarKt;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.viewmodel.RadinViewModel;
import io.ktor.http.ContentType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DebugKt;

/* JADX INFO: compiled from: PersonalitiesScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000P\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0006\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a1\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0004\b\u0010\u0010\u0011\u001a5\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u0013²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\u0010\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017X\u008a\u0084\u0002²\u0006\n\u0010\u0019\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\u001b\u001a\u00020\u001cX\u008a\u008e\u0002²\u0006\f\u0010\u001d\u001a\u0004\u0018\u00010\u0018X\u008a\u008e\u0002²\u0006\n\u0010\u0014\u001a\u00020\u0015X\u008a\u0084\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0018X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020%X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010)\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\rX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\rX\u008a\u008e\u0002"}, d2 = {"PersonalitiesScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PersonaBadge", ContentType.Text.TYPE, "", "color", "Landroidx/compose/ui/graphics/Color;", "PersonaBadge-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)V", "PersonalityEditorScreen", "app", "settings", "Lcom/example/data/local/RadinSettings;", "allPersonalities", "", "Lcom/example/data/model/RadinPersonality;", "activePersonality", "search", "selectedCategory", "Lcom/example/data/model/PersonalityCategory;", "previewTarget", "editing", "name", "nameFa", "desc", "tone", "length", "formality", "", "writingStyle", "systemPrompt", "langPref", "colorHex", "secondaryHex", "iconKey"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PersonalitiesScreensKt {

    /* JADX INFO: compiled from: PersonalitiesScreens.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 1328)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[PersonalityCategory.values().length];
            try {
                iArr[PersonalityCategory.ALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PersonalityCategory.CUSTOM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    static final Unit PersonaBadge_RPmYEkk$lambda$1(String str, long j, int i, Composer composer, int i2) {
        m8808PersonaBadgeRPmYEkk(str, j, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PersonalitiesScreen$lambda$15(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        PersonalitiesScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PersonalityEditorScreen$lambda$43(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        PersonalityEditorScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:154:0x0218 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:59:0x01ad  */
    /* JADX WARN: Code duplicated, block: B:77:0x0212  */
    /* JADX WARN: Code duplicated, block: B:79:0x0215  */
    public static final void PersonalitiesScreen(final RadinViewModel radinViewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        final Function0<Unit> function0;
        int i2;
        boolean zAreEqual;
        int i3;
        boolean z;
        boolean z2;
        StringBuilder sb;
        StringBuilder sbAppend;
        String str;
        final boolean z3;
        Object obj;
        Composer composer2;
        final MutableState mutableState;
        RadinExtraColors radinExtraColors;
        final RadinViewModel viewModel = radinViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-223421499);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonalitiesScreen)N(viewModel,onBack)89@4033L28,90@4101L29,91@4186L29,92@4273L29,94@4377L7,96@4404L31,97@4464L52,98@4542L52,100@4615L665,119@5384L11,116@5286L10990:PersonalitiesScreens.kt#2thlc2");
        int i4 = 2;
        int i5 = (i & 6) == 0 ? ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i5 & 19) != 18, i5 & 1)) {
            function0 = onBack;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-223421499, i5, -1, "com.example.ui.screens.PersonalitiesScreen (PersonalitiesScreens.kt:88)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i5 & 112, 1);
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getAllPersonalities(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getActivePersonality(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            boolean zAreEqual2 = Intrinsics.areEqual(PersonalitiesScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors2 = (RadinExtraColors) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 40318980, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 40320921, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PersonalityCategory.ALL, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 40323417, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<RadinPersonality> listPersonalitiesScreen$lambda$1 = PersonalitiesScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            String strPersonalitiesScreen$lambda$4 = PersonalitiesScreen$lambda$4(mutableState2);
            PersonalityCategory personalityCategoryPersonalitiesScreen$lambda$7 = PersonalitiesScreen$lambda$7(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 40326366, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(listPersonalitiesScreen$lambda$1) | composerStartRestartGroup.changed(strPersonalitiesScreen$lambda$4) | composerStartRestartGroup.changed(personalityCategoryPersonalitiesScreen$lambda$7.ordinal());
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                List<RadinPersonality> listPersonalitiesScreen$lambda$2 = PersonalitiesScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                ArrayList arrayList = new ArrayList();
                for (Object obj2 : listPersonalitiesScreen$lambda$2) {
                    RadinPersonality radinPersonality = (RadinPersonality) obj2;
                    int i6 = WhenMappings.$EnumSwitchMapping$0[PersonalitiesScreen$lambda$7(mutableState3).ordinal()];
                    if (i6 == 1) {
                        zAreEqual = true;
                    } else if (i6 == i4) {
                        if (radinPersonality.isCustom() || radinPersonality.isGlobalAdmin() || Intrinsics.areEqual(radinPersonality.getCategory(), "CUSTOM")) {
                            zAreEqual = true;
                        } else {
                            zAreEqual = false;
                        }
                    } else {
                        zAreEqual = Intrinsics.areEqual(radinPersonality.getCategory(), PersonalitiesScreen$lambda$7(mutableState3).getId());
                    }
                    if (StringsKt.isBlank(PersonalitiesScreen$lambda$4(mutableState2))) {
                        i3 = i5;
                    } else {
                        i3 = i5;
                        if (!StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) PersonalitiesScreen$lambda$4(mutableState2), true) && !StringsKt.contains((CharSequence) radinPersonality.getNameFa(), (CharSequence) PersonalitiesScreen$lambda$4(mutableState2), true) && !StringsKt.contains((CharSequence) radinPersonality.getShortDescFa(), (CharSequence) PersonalitiesScreen$lambda$4(mutableState2), true) && !StringsKt.contains((CharSequence) radinPersonality.getShortDescEn(), (CharSequence) PersonalitiesScreen$lambda$4(mutableState2), true)) {
                            z = false;
                        }
                        if (zAreEqual || !z) {
                            z2 = false;
                        } else {
                            z2 = true;
                        }
                        if (z2) {
                            arrayList.add(obj2);
                        }
                        i5 = i3;
                        i4 = 2;
                    }
                    z = true;
                    if (zAreEqual) {
                        z2 = false;
                    } else {
                        z2 = false;
                    }
                    if (z2) {
                        arrayList.add(obj2);
                    }
                    i5 = i3;
                    i4 = 2;
                }
                i2 = i5;
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            } else {
                i2 = i5;
            }
            final List list = (List) arrayListRememberedValue;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1496077915, "C121@5425L9921,306@15400L41,314@15743L527,305@15356L914:PersonalitiesScreens.kt#2thlc2");
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1853849607, "C127@5599L256,137@6102L9234,133@5869L9467:PersonalitiesScreens.kt#2thlc2");
            int size = PersonalitiesScreen$lambda$1(stateCollectAsStateWithLifecycle2).size();
            if (zAreEqual2) {
                sb = new StringBuilder();
                sbAppend = sb.append(size);
                str = " شخصیت هوش مصنوعی فعال";
            } else {
                sb = new StringBuilder();
                sbAppend = sb.append(size);
                str = " AI Personas Available";
            }
            int i7 = ((i2 << 3) & 896) | 6;
            int i8 = i2;
            Object obj3 = null;
            boolean z4 = false;
            RadinWidgetsKt.RadinSubScreenHeader("RADIN PERSONALITIES", sbAppend.append(str).toString(), onBack, null, null, composerStartRestartGroup, i7, 24);
            Modifier modifierWeight$default = ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            PaddingValues paddingValuesM1044PaddingValuesa9UjIt4$default = PaddingKt.m1044PaddingValuesa9UjIt4$default(Dp.m8124constructorimpl(16.0f), 0.0f, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(92.0f), 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1860901325, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            int i9 = i8 & 14;
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(radinExtraColors2) | composerStartRestartGroup.changed(zAreEqual2) | composerStartRestartGroup.changedInstance(list) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle3) | (i9 == 4 || ((i8 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel)));
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                z3 = zAreEqual2;
                composer2 = composerStartRestartGroup;
                obj = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0(list, radinExtraColors2, z3, mutableState2, mutableState3, stateCollectAsStateWithLifecycle3, mutableState4, viewModel, (LazyListScope) obj4);
                    }
                };
                mutableState = mutableState4;
                viewModel = viewModel;
                radinExtraColors = radinExtraColors2;
                composer2.updateRememberedValue(obj);
            } else {
                z3 = zAreEqual2;
                composer2 = composerStartRestartGroup;
                obj = objRememberedValue4;
                radinExtraColors = radinExtraColors2;
                mutableState = mutableState4;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer3 = composer2;
            LazyDslKt.LazyColumn(modifierWeight$default, null, paddingValuesM1044PaddingValuesa9UjIt4$default, false, horizontalOrVerticalM739spacedBy0680j_4, null, null, false, null, (Function1) obj, composer3, 24960, 490);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
            long jColor = ColorKt.Color(4278322186L);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1047padding3ABfNKs(WindowInsetsPadding_androidKt.navigationBarsPadding(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomEnd())), Dp.m8124constructorimpl(20.0f)), "create_personality_fab");
            ComposerKt.sourceInformationMarkerStart(composer3, -1891093676, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            if (i9 == 4 || ((i8 & 8) != 0 && composer3.changedInstance(viewModel))) {
                z4 = true;
            }
            Object objRememberedValue5 = composer3.rememberedValue();
            if (z4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$1$0(viewModel);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            FloatingActionButtonKt.m2558FloatingActionButtonXz6DiA((Function0) objRememberedValue5, modifierTestTag, null, jM8900getAccent0d7_KjU, jColor, null, null, ComposableLambdaKt.rememberComposableLambda(1184480717, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$2(z3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer3, 54), composer3, 12607488, 100);
            composerStartRestartGroup = composer3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinPersonality radinPersonalityPersonalitiesScreen$lambda$10 = PersonalitiesScreen$lambda$10(mutableState);
            if (radinPersonalityPersonalitiesScreen$lambda$10 != null) {
                composerStartRestartGroup.startReplaceGroup(1261849763);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*333@16481L24,393@19710L514,407@20254L154,334@16526L43,335@16591L467,345@17079L2601,332@16437L3982");
                for (Object obj4 : RadinPersonalitiesKt.getRADIN_TONE_OPTIONS()) {
                    if (Intrinsics.areEqual(((ToneOption) obj4).getId(), radinPersonalityPersonalitiesScreen$lambda$10.getTone())) {
                        obj3 = obj4;
                        break;
                    }
                }
                final ToneOption toneOption = (ToneOption) obj3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1586086114, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda7
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$1$0(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                Function0 function1 = (Function0) objRememberedValue6;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function0 = onBack;
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-645969454, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$2(viewModel, radinPersonalityPersonalitiesScreen$lambda$10, z3, onBack, mutableState, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1863594580, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$3(mutableState, z3, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-1176590699, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$4(radinPersonalityPersonalitiesScreen$lambda$10, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54);
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(78191318, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$5(z3, radinPersonalityPersonalitiesScreen$lambda$10, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                }, composerStartRestartGroup, 54);
                final boolean z5 = z3;
                final RadinExtraColors radinExtraColors3 = radinExtraColors;
                final MutableState mutableState5 = mutableState;
                Function2 function2 = new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj5, Object obj6) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6(z5, radinPersonalityPersonalitiesScreen$lambda$10, toneOption, radinExtraColors3, radinViewModel, mutableState5, (Composer) obj5, ((Integer) obj6).intValue());
                    }
                };
                viewModel = radinViewModel;
                AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0(function1, composableLambdaRememberComposableLambda, null, composableLambdaRememberComposableLambda2, composableLambdaRememberComposableLambda3, composableLambdaRememberComposableLambda4, ComposableLambdaKt.rememberComposableLambda(1332973335, true, function2, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1797174, 0, 16260);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(1261849762);
                composerStartRestartGroup.endReplaceGroup();
                function0 = onBack;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj5, Object obj6) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$15(viewModel, function0, i, (Composer) obj5, ((Integer) obj6).intValue());
                }
            });
        }
    }

    private static final String PersonalitiesScreen$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final PersonalityCategory PersonalitiesScreen$lambda$7(MutableState<PersonalityCategory> mutableState) {
        return mutableState.getValue();
    }

    private static final RadinPersonality PersonalitiesScreen$lambda$10(MutableState<RadinPersonality> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0(final List list, final RadinExtraColors radinExtraColors, final boolean z, final MutableState mutableState, final MutableState mutableState2, final State state, final MutableState mutableState3, final RadinViewModel radinViewModel, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(1487225686, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$0(radinExtraColors, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1461344819, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda11
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$1(mutableState, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(-1972356978, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda22
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$2(mutableState2, z, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda33
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$3((RadinPersonality) obj);
            }
        };
        final PersonalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$1 personalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RadinPersonality radinPersonality) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RadinPersonality) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return personalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$lambda$13$0$0$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                Object next;
                long surfaceContainerLow;
                float fM8124constructorimpl;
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
                composer.startReplaceGroup(1632208825);
                ComposerKt.sourceInformation(composer, "CN(p)*233@11189L21,235@11299L4005,222@10490L4814:PersonalitiesScreens.kt#2thlc2");
                final boolean zAreEqual = Intrinsics.areEqual(radinPersonality.getId(), PersonalitiesScreensKt.PersonalitiesScreen$lambda$2(state).getId());
                Iterator<T> it = RadinPersonalitiesKt.getRADIN_TONE_OPTIONS().iterator();
                do {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                } while (!Intrinsics.areEqual(((ToneOption) next).getId(), radinPersonality.getTone()));
                final ToneOption toneOption = (ToneOption) next;
                final long jM8672parseHexColor4WTKRHQ = PersonalityAvatarKt.m8672parseHexColor4WTKRHQ(radinPersonality.getColorHex(), radinExtraColors.m8900getAccent0d7_KjU());
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f));
                if (zAreEqual) {
                    composer.startReplaceGroup(606847311);
                    composer.endReplaceGroup();
                    surfaceContainerLow = Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ, 0.14f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    composer.startReplaceGroup(606848943);
                    ComposerKt.sourceInformation(composer, "224@10652L11");
                    surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                    composer.endReplaceGroup();
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (zAreEqual) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(1.6f);
                } else {
                    fM8124constructorimpl = Dp.m8124constructorimpl(1.0f);
                }
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(modifierFillMaxWidth$default, fM8124constructorimpl, zAreEqual ? jM8672parseHexColor4WTKRHQ : Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)));
                ComposerKt.sourceInformationMarkerStart(composer, 606865745, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(radinPersonality);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState4 = mutableState3;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$1$1$1$1$5$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState4.setValue(radinPersonality);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM320clickableoSLSa3U$default = ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue, 15, null);
                String id = radinPersonality.getId();
                final boolean z2 = z;
                final RadinExtraColors radinExtraColors2 = radinExtraColors;
                final RadinViewModel radinViewModel2 = radinViewModel;
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(modifierM320clickableoSLSa3U$default, "personality_card_" + id), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1559116609, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$1$1$1$1$5$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C236@11325L3957:PersonalitiesScreens.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1559116609, i4, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:236)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
                        final RadinPersonality radinPersonality2 = radinPersonality;
                        long j = jM8672parseHexColor4WTKRHQ;
                        boolean z3 = z2;
                        boolean z4 = zAreEqual;
                        ToneOption toneOption2 = toneOption;
                        RadinExtraColors radinExtraColors3 = radinExtraColors2;
                        final RadinViewModel radinViewModel3 = radinViewModel2;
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
                        ComposerKt.sourceInformationMarkerStart(composer2, -185093283, "C241@11607L48,242@11684L2835:PersonalitiesScreens.kt#2thlc2");
                        PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(radinPersonality2, Dp.m8124constructorimpl(48.0f), null, composer2, RadinPersonality.$stable | 48, 4);
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(3.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getStart(), composer2, 6);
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 571624973, "C246@11902L1129,267@13179L10,265@13064L265,272@13513L10,273@13593L11,270@13362L414,277@13809L680:PersonalitiesScreens.kt#2thlc2");
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier.Companion companion = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, centerVertically2, composer2, 54);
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
                        Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2088847402, "C252@12298L10,250@12151L370:PersonalitiesScreens.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(z3 ? radinPersonality2.getNameFa() : radinPersonality2.getName(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getTitleSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer2, 0, 24960, 110590);
                        Composer composer3 = composer2;
                        if (z4) {
                            composer3.startReplaceGroup(-2088401716);
                            ComposerKt.sourceInformation(composer3, "257@12616L343");
                            IconKt.m2604Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), "Active", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), j, composer2, 432, 0);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(-2088034397);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        TextKt.m3156TextNvy7gAk(radinPersonality2.getName(), null, j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer2, 0, 0, 131066);
                        TextKt.m3156TextNvy7gAk(z3 ? radinPersonality2.getShortDescFa() : radinPersonality2.getShortDescEn(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 24960, 110586);
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        Modifier.Companion companion2 = Modifier.INSTANCE;
                        MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer2, 6);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion2);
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
                        Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -2135577307, "C:PersonalitiesScreens.kt#2thlc2");
                        if (toneOption2 != null) {
                            composer2.startReplaceGroup(-2135569000);
                            ComposerKt.sourceInformation(composer2, "279@13966L68");
                            PersonalitiesScreensKt.m8808PersonaBadgeRPmYEkk(z3 ? toneOption2.getLabelFa() : toneOption2.getLabelEn(), j, composer2, 0);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-2135426772);
                            composer2.endReplaceGroup();
                        }
                        if (radinPersonality2.isCustom()) {
                            composer2.startReplaceGroup(-2135369484);
                            ComposerKt.sourceInformation(composer2, "282@14167L72");
                            PersonalitiesScreensKt.m8808PersonaBadgeRPmYEkk(z3 ? "ساخته شما" : "Custom", radinExtraColors3.m8901getAccentSecondary0d7_KjU(), composer2, 0);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-2135223412);
                            composer2.endReplaceGroup();
                        }
                        if (radinPersonality2.isGlobalAdmin()) {
                            composer2.startReplaceGroup(-2135162156);
                            ComposerKt.sourceInformation(composer2, "285@14377L40");
                            PersonalitiesScreensKt.m8808PersonaBadgeRPmYEkk("ADMIN", ColorKt.Color(4294286859L), composer2, 54);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-2135046836);
                            composer2.endReplaceGroup();
                        }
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
                        if (radinPersonality2.isCustom()) {
                            composer2.startReplaceGroup(-182251607);
                            ComposerKt.sourceInformation(composer2, "290@14598L628");
                            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                            Modifier.Companion companion3 = Modifier.INSTANCE;
                            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, companion3);
                            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                            if (!(composer2.getApplier() instanceof Applier)) {
                                ComposablesKt.invalidApplier();
                            }
                            composer2.startReusableNode();
                            if (composer2.getInserting()) {
                                composer2.createNode(constructor5);
                            } else {
                                composer2.useNode();
                            }
                            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer2);
                            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, -143633912, "C291@14664L38,291@14643L228,294@14929L50,294@14908L284:PersonalitiesScreens.kt#2thlc2");
                            ComposerKt.sourceInformationMarkerStart(composer2, -974464516, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                            boolean zChangedInstance2 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(radinPersonality2);
                            Object objRememberedValue2 = composer2.rememberedValue();
                            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$1$1$1$1$5$2$1$2$1$1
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
                                composer2.updateRememberedValue(objRememberedValue2);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$PersonalitiesScreensKt.INSTANCE.m8731getLambda$1419576684$app(), composer2, 1572864, 62);
                            ComposerKt.sourceInformationMarkerStart(composer2, -974456024, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                            boolean zChangedInstance3 = composer2.changedInstance(radinViewModel3) | composer2.changedInstance(radinPersonality2);
                            Object objRememberedValue3 = composer2.rememberedValue();
                            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.PersonalitiesScreensKt$PersonalitiesScreen$1$1$1$1$5$2$1$2$2$1
                                    @Override // kotlin.jvm.functions.Function0
                                    public /* bridge */ /* synthetic */ Unit invoke() {
                                        invoke2();
                                        return Unit.INSTANCE;
                                    }

                                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                    public final void invoke2() {
                                        radinViewModel3.deleteCustomPersonality(radinPersonality2.getId(), false);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue3);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            IconButtonKt.IconButton((Function0) objRememberedValue3, null, false, null, null, null, ComposableSingletons$PersonalitiesScreensKt.INSTANCE.m8732getLambda$44707061$app(), composer2, 1572864, 62);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        } else {
                            composer2.startReplaceGroup(-181586595);
                            composer2.endReplaceGroup();
                        }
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
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$0$0(boolean z, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C148@6604L2208:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2141138191, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:148)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1243078807, "C150@6722L69,149@6673L405,156@7107L419,165@7555L1231:PersonalitiesScreens.kt#2thlc2");
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.img_personalities_hero_1798019206361, composer, 0), "RADIN Personalities", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.72f, (ColorFilter) null, composer, 221616 | Painter.$stable, 72);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(Color.INSTANCE.m5347getTransparent0d7_KjU()), Color.m5302boximpl(ColorKt.Color(3707963154L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composer, 6);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getBottomStart()), Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1047padding3ABfNKs);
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
            ComposerKt.sourceInformationMarkerStart(composer, 661084482, "C173@8077L10,171@7880L346,181@8638L10,176@8259L497:PersonalitiesScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "۴۵ شخصیت تخصصی + سازنده شخصیت" : "45 Specialist Personas + Custom Builder", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 384, 0, 131066);
            if (z) {
                str = "هر شخصیت لحن، سبک نوشتار و دستورالعمل رفتاری واقعی و مستقل دارد.";
            } else {
                str = "Each persona changes tone, writing style, and reasoning behavior live.";
            }
            TextKt.m3156TextNvy7gAk(str, null, ColorKt.Color(4291548641L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 384, 0, 131066);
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
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$1(final MutableState mutableState, final boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C192@8996L15,196@9250L74,190@8897L606:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1461344819, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:190)");
            }
            String strPersonalitiesScreen$lambda$4 = PersonalitiesScreen$lambda$4(mutableState);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "personalities_search_input");
            ComposerKt.sourceInformationMarkerStart(composer, 101938620, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$1$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalitiesScreen$lambda$4, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1966390458, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda49
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$1$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$PersonalitiesScreensKt.INSTANCE.m8733getLambda$468944347$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 113246640, 12582912, 0, 6159992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$1$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$1$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C196@9252L70:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1966390458, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:196)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجو بین شخصیت\u200cها..." : "Search personalities...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$2(final MutableState mutableState, final boolean z, LazyItemScope item, Composer composer, int i) {
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer2, "C205@9632L21,204@9566L604:PersonalitiesScreens.kt#2thlc2");
        boolean z2 = true;
        boolean z3 = false;
        if (!composer2.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1972356978, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:204)");
            }
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -1091502559, "C:PersonalitiesScreens.kt#2thlc2");
            composer2.startReplaceGroup(-2113418874);
            ComposerKt.sourceInformation(composer2, "*211@9975L26,212@10043L48,209@9853L269");
            Iterator<PersonalityCategory> it = PersonalityCategory.getEntries().iterator();
            while (it.hasNext()) {
                final PersonalityCategory next = it.next();
                boolean z4 = PersonalitiesScreen$lambda$7(mutableState) == next ? z2 : z3;
                ComposerKt.sourceInformationMarkerStart(composer2, 1785755937, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                boolean zChanged = composer2.changed(next.ordinal());
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda50
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$2$0$0$0$0(next, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ChipKt.FilterChip(z4, (Function0) objRememberedValue, ComposableLambdaKt.rememberComposableLambda(-2043360358, z2, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$2$0$0$1(z, next, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer2, 384, 0, 4088);
                composer2 = composer;
                z2 = z2;
                z3 = z3;
            }
            composer.endReplaceGroup();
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
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$2$0$0$0$0(PersonalityCategory personalityCategory, MutableState mutableState) {
        mutableState.setValue(personalityCategory);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$2$0$0$1(boolean z, PersonalityCategory personalityCategory, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C212@10045L44:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2043360358, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:212)");
            }
            TextKt.m3156TextNvy7gAk(z ? personalityCategory.getLabelFa() : personalityCategory.getLabelEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object PersonalitiesScreen$lambda$13$0$0$0$3(RadinPersonality it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$1$0(RadinViewModel radinViewModel) {
        radinViewModel.openPersonalityEditor(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C315@15757L503:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1184480717, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:315)");
            }
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1049paddingVpY3zN4$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 510935251, "C320@15991L50,323@16171L10,321@16058L188:PersonalitiesScreens.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            TextKt.m3156TextNvy7gAk(z ? "ساخت شخصیت" : "CREATE", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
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
    public static final Unit PersonalitiesScreen$lambda$14$1$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$5(boolean z, RadinPersonality radinPersonality, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C336@16609L435:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(78191318, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:336)");
            }
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composer, 48);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 308495911, "C337@16690L76,340@16876L10,338@16787L239:PersonalitiesScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? radinPersonality.getNameFa() : radinPersonality.getName(), null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            TextKt.m3156TextNvy7gAk(radinPersonality.getName(), null, PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(radinPersonality.getColorHex(), 0L, 2, null), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131066);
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
    /* JADX WARN: Code duplicated, block: B:31:0x0156  */
    public static final Unit PersonalitiesScreen$lambda$14$6(final boolean z, final RadinPersonality radinPersonality, ToneOption toneOption, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final MutableState mutableState, Composer composer, int i) {
        String tone;
        ComposerKt.sourceInformation(composer, "C346@17097L2569:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1332973335, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:346)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1875713810, "C347@17257L10,347@17176L103,352@17680L10,348@17300L471,357@17906L11,358@17962L271,355@17792L441,365@18254L1394:PersonalitiesScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? radinPersonality.getShortDescFa() : radinPersonality.getShortDescEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), composer, 0, 0, 131070);
            String str = z ? "لحن" : "Tone";
            if (toneOption == null) {
                tone = radinPersonality.getTone();
            } else {
                tone = z ? toneOption.getLabelFa() : toneOption.getLabelEn();
                if (tone == null) {
                    tone = radinPersonality.getTone();
                }
            }
            TextKt.m3156TextNvy7gAk(str + ": " + tone + " • " + (z ? "رسمیت" : "Formality") + ": " + radinPersonality.getFormality() + "/5 • " + (z ? "طول" : "Length") + ": " + radinPersonality.getResponseLength(), null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 0, 131066);
            SurfaceKt.m3013SurfaceT9BRK9s(null, RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1518668328, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6$0$1(radinPersonality, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 121);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, companion2);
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
            ComposerKt.sourceInformationMarkerStart(composer, -69601176, "C367@18390L155,372@18633L279,366@18336L576:PersonalitiesScreens.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer, -1803359924, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(radinPersonality);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6$0$2$0$0(radinViewModel, radinPersonality, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-537763357, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda43
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6$0$2$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 508);
            if (radinPersonality.isCustom()) {
                composer.startReplaceGroup(-69003435);
                ComposerKt.sourceInformation(composer, "379@19046L168,384@19310L290,378@18988L612");
                ComposerKt.sourceInformationMarkerStart(composer, -1803338919, "CC(remember):PersonalitiesScreens.kt#9igjgp");
                boolean zChangedInstance2 = composer.changedInstance(radinViewModel) | composer.changedInstance(radinPersonality);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6$0$2$2$0(radinViewModel, radinPersonality, mutableState);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1469086850, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$6$0$2$3(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer, 54), composer, 805306368, 508);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-68361487);
                composer.endReplaceGroup();
            }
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
    public static final Unit PersonalitiesScreen$lambda$14$6$0$1(RadinPersonality radinPersonality, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C361@18100L10,359@17988L223:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1518668328, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:359)");
            }
            TextKt.m3156TextNvy7gAk(radinPersonality.getSystemPrompt(), PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f)), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 48, 0, 131068);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$6$0$2$0$0(RadinViewModel radinViewModel, RadinPersonality radinPersonality, MutableState mutableState) {
        radinViewModel.duplicatePersonality(radinPersonality);
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$6$0$2$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C373@18663L92,374@18784L39,375@18852L34:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-537763357, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:373)");
            }
            IconKt.m2604Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "کپی" : "Clone", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$6$0$2$2$0(RadinViewModel radinViewModel, RadinPersonality radinPersonality, MutableState mutableState) {
        mutableState.setValue(null);
        radinViewModel.openPersonalityEditor(radinPersonality);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$6$0$2$3(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C385@19344L85,386@19462L39,387@19534L36:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1469086850, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:385)");
            }
            IconKt.m2604Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ویرایش" : "Edit", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$2(final RadinViewModel radinViewModel, final RadinPersonality radinPersonality, final boolean z, final Function0 function0, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C395@19766L338,403@20123L87,394@19728L482:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-645969454, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:394)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1993614756, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(radinPersonality) | composer.changed(z) | composer.changed(function0);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function1 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$2$0$0(radinViewModel, radinPersonality, z, function0, mutableState);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1583141314, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$2$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$2$0$0(RadinViewModel radinViewModel, RadinPersonality radinPersonality, boolean z, Function0 function0, MutableState mutableState) {
        StringBuilder sbAppend;
        String str;
        radinViewModel.selectPersonality(radinPersonality.getId());
        mutableState.setValue(null);
        if (z) {
            sbAppend = new StringBuilder("شخصیت ").append(radinPersonality.getNameFa());
            str = " فعال شد";
        } else {
            sbAppend = new StringBuilder().append(radinPersonality.getName());
            str = " activated";
        }
        radinViewModel.showToast(sbAppend.append(str).toString());
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$2$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C404@20145L47:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1583141314, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:404)");
            }
            TextKt.m3156TextNvy7gAk(z ? "انتخاب و شروع" : "Activate", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$3(final MutableState mutableState, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C408@20293L24,408@20319L75,408@20272L122:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1863594580, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:408)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -86969780, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda47
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$3$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1364740369, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda48
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$14$3$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$3$0$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$3$1(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C409@20341L35:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1364740369, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:409)");
            }
            TextKt.m3156TextNvy7gAk(z ? "بستن" : "Close", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: PersonaBadge-RPmYEkk, reason: not valid java name */
    public static final void m8808PersonaBadgeRPmYEkk(final String str, final long j, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(458265710);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonaBadge)N(text,color:c#ui.graphics.Color)421@20587L217,418@20500L304:PersonalitiesScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(j) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(458265710, i2, -1, "com.example.ui.screens.PersonaBadge (PersonalitiesScreens.kt:417)");
            }
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3013SurfaceT9BRK9s(null, RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(j, 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1020137805, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonaBadge_RPmYEkk$lambda$0(str, j, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12582912, 121);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonaBadge_RPmYEkk$lambda$1(str, j, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit PersonaBadge_RPmYEkk$lambda$0(String str, long j, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C424@20662L10,422@20597L201:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1020137805, i, -1, "com.example.ui.screens.PersonaBadge.<anonymous> (PersonalitiesScreens.kt:422)");
            }
            TextKt.m3156TextNvy7gAk(str, PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f), Dp.m8124constructorimpl(2.0f)), j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public static final void PersonalityEditorScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        final Function0<Unit> function0;
        Composer composer2;
        final RadinViewModel radinViewModel;
        String tone;
        String responseLength;
        String writingStyle;
        String languagePref;
        String colorHex;
        String secondaryColorHex;
        String iconKey;
        String id;
        Composer composer3;
        long j;
        int i2;
        long surfaceContainerHigh;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1921774644);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonalityEditorScreen)N(viewModel,onBack)436@20912L28,437@20980L29,438@21058L29,440@21162L7,442@21187L61,443@21267L63,444@21347L68,445@21432L65,446@21516L75,447@21613L64,448@21702L75,449@21802L69,450@21892L69,451@21982L68,452@22075L77,453@22172L68,477@23019L11,474@22918L9384:PersonalitiesScreens.kt#2thlc2");
        int i3 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        int i4 = i3;
        if (!composerStartRestartGroup.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            function0 = onBack;
            composer2 = composerStartRestartGroup;
            radinViewModel = viewModel;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1921774644, i4, -1, "com.example.ui.screens.PersonalityEditorScreen (PersonalitiesScreens.kt:435)");
            }
            int i5 = i4 & 112;
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i5, 1);
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getEditingPersonality(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(PersonalityEditorScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$1 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10492591, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$1);
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$2 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                String name = radinPersonalityPersonalityEditorScreen$lambda$2 != null ? radinPersonalityPersonalityEditorScreen$lambda$2.getName() : null;
                if (name == null) {
                    name = "";
                }
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(name, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$3 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10490029, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$3);
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$4 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                String nameFa = radinPersonalityPersonalityEditorScreen$lambda$4 != null ? radinPersonalityPersonalityEditorScreen$lambda$4.getNameFa() : null;
                if (nameFa == null) {
                    nameFa = "";
                }
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(nameFa, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$5 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10487464, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$5);
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$6 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                String shortDescFa = radinPersonalityPersonalityEditorScreen$lambda$6 != null ? radinPersonalityPersonalityEditorScreen$lambda$6.getShortDescFa() : null;
                if (shortDescFa == null) {
                    shortDescFa = "";
                }
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(shortDescFa, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$7 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10484747, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$7);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$8 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$8 == null || (tone = radinPersonalityPersonalityEditorScreen$lambda$8.getTone()) == null) {
                    tone = "friendly";
                }
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(tone, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$9 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10482049, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$9);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$10 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$10 == null || (responseLength = radinPersonalityPersonalityEditorScreen$lambda$10.getResponseLength()) == null) {
                    responseLength = "balanced";
                }
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(responseLength, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue5 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState5 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$11 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10478956, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$11);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$12 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                objRememberedValue6 = SnapshotIntStateKt.mutableIntStateOf(radinPersonalityPersonalityEditorScreen$lambda$12 != null ? radinPersonalityPersonalityEditorScreen$lambda$12.getFormality() : 3);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$13 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10476097, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged7 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$13);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$14 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$14 == null || (writingStyle = radinPersonalityPersonalityEditorScreen$lambda$14.getWritingStyle()) == null) {
                    writingStyle = "structured";
                }
                MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(writingStyle, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                objRememberedValue7 = mutableStateMutableStateOf$default2;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$15 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10472903, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged8 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$15);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$16 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                String systemPrompt = radinPersonalityPersonalityEditorScreen$lambda$16 != null ? radinPersonalityPersonalityEditorScreen$lambda$16.getSystemPrompt() : null;
                MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(systemPrompt != null ? systemPrompt : "", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                objRememberedValue8 = mutableStateMutableStateOf$default3;
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$17 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10470023, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged9 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$17);
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (zChanged9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$18 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$18 == null || (languagePref = radinPersonalityPersonalityEditorScreen$lambda$18.getLanguagePref()) == null) {
                    languagePref = DebugKt.DEBUG_PROPERTY_VALUE_AUTO;
                }
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(languagePref, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue9 = mutableStateMutableStateOf$default4;
            }
            MutableState mutableState8 = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$19 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10467144, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged10 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$19);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$20 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$20 == null || (colorHex = radinPersonalityPersonalityEditorScreen$lambda$20.getColorHex()) == null) {
                    colorHex = "#00D4FF";
                }
                MutableState mutableStateMutableStateOf$default5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(colorHex, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default5);
                objRememberedValue10 = mutableStateMutableStateOf$default5;
            }
            final MutableState mutableState9 = (MutableState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$21 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10464159, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged11 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$21);
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (zChanged11 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$22 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$22 == null || (secondaryColorHex = radinPersonalityPersonalityEditorScreen$lambda$22.getSecondaryColorHex()) == null) {
                    secondaryColorHex = "#1E6FFF";
                }
                MutableState mutableStateMutableStateOf$default6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(secondaryColorHex, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default6);
                objRememberedValue11 = mutableStateMutableStateOf$default6;
            }
            MutableState mutableState10 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$23 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -10461064, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged12 = composerStartRestartGroup.changed(radinPersonalityPersonalityEditorScreen$lambda$23);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChanged12 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$24 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (radinPersonalityPersonalityEditorScreen$lambda$24 == null || (iconKey = radinPersonalityPersonalityEditorScreen$lambda$24.getIconKey()) == null) {
                    iconKey = "sparkles";
                }
                MutableState mutableStateMutableStateOf$default7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(iconKey, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default7);
                objRememberedValue12 = mutableStateMutableStateOf$default7;
            }
            MutableState mutableState11 = (MutableState) objRememberedValue12;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$25 = PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            if (radinPersonalityPersonalityEditorScreen$lambda$25 == null || (id = radinPersonalityPersonalityEditorScreen$lambda$25.getId()) == null) {
                id = "preview";
            }
            String str = id;
            String strPersonalityEditorScreen$lambda$3 = PersonalityEditorScreen$lambda$3(mutableState);
            if (StringsKt.isBlank(strPersonalityEditorScreen$lambda$3)) {
                strPersonalityEditorScreen$lambda$3 = "MY PERSONA";
            }
            String str2 = strPersonalityEditorScreen$lambda$3;
            String strPersonalityEditorScreen$lambda$6 = PersonalityEditorScreen$lambda$6(mutableState2);
            if (StringsKt.isBlank(strPersonalityEditorScreen$lambda$6)) {
                strPersonalityEditorScreen$lambda$6 = "شخصیت من";
            }
            String str3 = strPersonalityEditorScreen$lambda$6;
            String strPersonalityEditorScreen$lambda$9 = PersonalityEditorScreen$lambda$9(mutableState3);
            if (StringsKt.isBlank(strPersonalityEditorScreen$lambda$9)) {
                strPersonalityEditorScreen$lambda$9 = "توضیح کوتاه شخصیت سفارشی شما";
            }
            String str4 = strPersonalityEditorScreen$lambda$9;
            String strPersonalityEditorScreen$lambda$10 = PersonalityEditorScreen$lambda$9(mutableState3);
            if (StringsKt.isBlank(strPersonalityEditorScreen$lambda$10)) {
                strPersonalityEditorScreen$lambda$10 = "Your custom persona description";
            }
            final RadinPersonality radinPersonality = new RadinPersonality(str, str2, str3, str4, strPersonalityEditorScreen$lambda$10, "CUSTOM", PersonalityEditorScreen$lambda$12(mutableState4), PersonalityEditorScreen$lambda$15(mutableState5), PersonalityEditorScreen$lambda$18(mutableIntState), PersonalityEditorScreen$lambda$21(mutableState6), PersonalityEditorScreen$lambda$24(mutableState7), PersonalityEditorScreen$lambda$27(mutableState8), PersonalityEditorScreen$lambda$30(mutableState9), PersonalityEditorScreen$lambda$33(mutableState10), PersonalityEditorScreen$lambda$36(mutableState11), true, false, 65536, null);
            Modifier modifierImePadding = WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null))));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierImePadding);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1764104795, "C482@23156L269,491@23535L21,488@23435L8861:PersonalitiesScreens.kt#2thlc2");
            MutableState mutableState12 = mutableState8;
            MutableState mutableState13 = mutableState10;
            MutableState mutableState14 = mutableState11;
            MutableState mutableState15 = mutableState5;
            RadinWidgetsKt.RadinSubScreenHeader("CREATE YOUR PERSONALITY", PersonalityEditorScreen$lambda$1(stateCollectAsStateWithLifecycle2) != null ? zAreEqual ? "ویرایش شخصیت" : "Edit Personality" : zAreEqual ? "ساخت شخصیت اختصاصی" : "Build Custom Persona", onBack, null, null, composerStartRestartGroup, ((i4 << 3) & 896) | 6, 24);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1879212627, "C498@23824L11,502@24049L860,496@23726L1183,519@25004L13,520@25043L78,517@24923L331,526@25350L15,527@25391L57,524@25267L283,533@25644L13,534@25683L60,531@25563L247,538@25906L10,538@25824L104,540@25999L21,539@25941L1142,561@27173L10,561@27097L98,563@27266L21,562@27208L880,582@28176L10,582@28102L96,584@28269L21,583@28211L479,596@28776L10,596@28704L94,597@28811L382,603@29307L10,603@29207L122,606@29427L41,604@29342L205,611@29642L10,611@29561L103,612@29677L323,620@30103L21,621@30150L83,618@30014L321,628@30438L21,629@30485L84,626@30349L380,657@31790L77,636@30777L971,663@32094L138,635@30743L1489,666@32245L41:PersonalitiesScreens.kt#2thlc2");
            MutableState mutableState16 = mutableState4;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(PersonalityEditorScreen$lambda$30(mutableState9), 0L, 2, null), 0.6f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1223388475, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$0(radinPersonality, mutableState9, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            String strPersonalityEditorScreen$lambda$4 = PersonalityEditorScreen$lambda$3(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "persona_editor_name");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2138862093, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged13 = composerStartRestartGroup.changed(mutableState);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChanged13 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$1$0(mutableState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalityEditorScreen$lambda$4, (Function1<? super String, Unit>) objRememberedValue13, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(462483002, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$2(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 12582912, 0, 8257464);
            String strPersonalityEditorScreen$lambda$7 = PersonalityEditorScreen$lambda$6(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2138873167, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged14 = composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue14 = composerStartRestartGroup.rememberedValue();
            if (zChanged14 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$3$0(mutableState2, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalityEditorScreen$lambda$7, (Function1<? super String, Unit>) objRememberedValue14, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(676655217, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$4(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 12582912, 0, 8257464);
            String strPersonalityEditorScreen$lambda$11 = PersonalityEditorScreen$lambda$9(mutableState3);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2138882573, "CC(remember):PersonalitiesScreens.kt#9igjgp");
            boolean zChanged15 = composerStartRestartGroup.changed(mutableState3);
            Object objRememberedValue15 = composerStartRestartGroup.rememberedValue();
            if (zChanged15 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$5$0(mutableState3, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean z = zAreEqual;
            String str5 = "CC(remember):PersonalitiesScreens.kt#9igjgp";
            OutlinedTextFieldKt.OutlinedTextField(strPersonalityEditorScreen$lambda$11, (Function1<? super String, Unit>) objRememberedValue15, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1894934834, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$6(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 0, 0, 8388536);
            TextKt.m3156TextNvy7gAk(z ? "تصویر و آیکون پروفایل" : "Profile Icon", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Composer composer4 = composerStartRestartGroup;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer4, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            String str6 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer4, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            int i6 = 6;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer4, 6);
            String str7 = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, str7);
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer4, modifierHorizontalScroll$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            String str8 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str8);
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor3);
            } else {
                composer4.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer4);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            String str9 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str10 = "C:PersonalitiesScreens.kt#2thlc2";
            ComposerKt.sourceInformationMarkerStart(composer4, 1397169485, "C:PersonalitiesScreens.kt#2thlc2");
            composer4.startReplaceGroup(-1340402563);
            ComposerKt.sourceInformation(composer4, "*552@26725L17,553@26766L285,545@26230L821");
            for (final String str11 : PersonalityAvatarKt.getPERSONALITY_ICON_CHOICES()) {
                final boolean zAreEqual2 = Intrinsics.areEqual(PersonalityEditorScreen$lambda$36(mutableState14), str11);
                RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                if (zAreEqual2) {
                    composer4.startReplaceGroup(-1193982969);
                    composer4.endReplaceGroup();
                    j = 0;
                    i2 = 2;
                    surfaceContainerHigh = Color.m5311copywmQWz5c$default(PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(PersonalityEditorScreen$lambda$30(mutableState9), 0L, 2, null), 0.25f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    j = 0;
                    i2 = 2;
                    composer4.startReplaceGroup(-1193981336);
                    ComposerKt.sourceInformation(composer4, "547@26388L11");
                    surfaceContainerHigh = MaterialTheme.INSTANCE.getColorScheme(composer4, i6).getSurfaceContainerHigh();
                    composer4.endReplaceGroup();
                }
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(48.0f)), zAreEqual2 ? Dp.m8124constructorimpl(2.0f) : Dp.m8124constructorimpl(1.0f), zAreEqual2 ? PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(PersonalityEditorScreen$lambda$30(mutableState9), j, i2, null) : radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                String str12 = str5;
                ComposerKt.sourceInformationMarkerStart(composer4, -1193970939, str12);
                final MutableState mutableState17 = mutableState14;
                boolean zChanged16 = composer4.changed(mutableState17) | composer4.changed(str11);
                Object objRememberedValue16 = composer4.rememberedValue();
                if (zChanged16 || objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue16 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$7$0$0$0(str11, mutableState17);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue16);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                Composer composer5 = composer4;
                mutableState14 = mutableState17;
                SurfaceKt.m3013SurfaceT9BRK9s(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue16, 15, null), circleShape, surfaceContainerHigh, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(362482073, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$7$0$1(str11, zAreEqual2, mutableState9, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer4, 54), composer5, 12582912, 120);
                str8 = str8;
                str7 = str7;
                composer4 = composer5;
                i6 = 6;
                z = z;
                str10 = str10;
                str9 = str9;
                str6 = str6;
                str5 = str12;
            }
            final boolean z2 = z;
            String str13 = str9;
            String str14 = str6;
            String str15 = str7;
            int i7 = i6;
            String str16 = str10;
            String str17 = str8;
            MutableState mutableState18 = mutableState9;
            String str18 = str5;
            composer4.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            Composer composer6 = composer4;
            TextKt.m3156TextNvy7gAk(z2 ? "رنگ\u200cبندی اختصاصی" : "Color Theme", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer4, i7).getLabelLarge(), composer6, 0, 0, 131070);
            Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer6, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            String str19 = str14;
            ComposerKt.sourceInformationMarkerStart(composer6, 844473419, str19);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer6, 6);
            ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, str15);
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer6.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer6, modifierHorizontalScroll$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer6, -553112988, str17);
            if (!(composer6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer6.startReusableNode();
            if (composer6.getInserting()) {
                composer6.createNode(constructor4);
            } else {
                composer6.useNode();
            }
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer6);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer6, 1456264949, str13);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer6, -319998371, str16);
            composer6.startReplaceGroup(-1949984372);
            ComposerKt.sourceInformation(composer6, "*574@27907L127,568@27504L552");
            Iterator<T> it = PersonalityAvatarKt.getPERSONALITY_COLOR_PRESETS().iterator();
            while (it.hasNext()) {
                Pair pair = (Pair) it.next();
                final String str20 = (String) pair.component1();
                final String str21 = (String) pair.component2();
                boolean zAreEqual3 = Intrinsics.areEqual(PersonalityEditorScreen$lambda$30(mutableState18), str20);
                String str22 = str19;
                Modifier modifierM296borderxT4_qwU = BorderKt.m296borderxT4_qwU(BackgroundKt.background$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(44.0f)), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(str20, 0L, 2, null)), Color.m5302boximpl(PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(str21, 0L, 2, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), zAreEqual3 ? Dp.m8124constructorimpl(3.0f) : Dp.m8124constructorimpl(1.0f), zAreEqual3 ? Color.INSTANCE.m5349getWhite0d7_KjU() : Color.INSTANCE.m5347getTransparent0d7_KjU(), RoundedCornerShapeKt.getCircleShape());
                String str23 = str18;
                ComposerKt.sourceInformationMarkerStart(composer6, -44462189, str23);
                final MutableState mutableState19 = mutableState18;
                final MutableState mutableState20 = mutableState13;
                boolean zChanged17 = composer6.changed(mutableState19) | composer6.changed(str20) | composer6.changed(mutableState20) | composer6.changed(str21);
                Object objRememberedValue17 = composer6.rememberedValue();
                if (zChanged17 || objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue17 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda40
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$8$0$0$0(str20, str21, mutableState19, mutableState20);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue17);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                BoxKt.Box(ClickableKt.m320clickableoSLSa3U$default(modifierM296borderxT4_qwU, false, null, null, null, (Function0) objRememberedValue17, 15, null), composer6, 0);
                mutableState18 = mutableState19;
                str18 = str23;
                mutableState13 = mutableState20;
                str19 = str22;
            }
            String str24 = str19;
            final MutableState mutableState21 = mutableState18;
            final MutableState mutableState22 = mutableState13;
            String str25 = str18;
            composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            String str26 = str25;
            TextKt.m3156TextNvy7gAk(z2 ? "لحن صحبت" : "Conversation Tone", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer6, 6).getLabelLarge(), composer6, 0, 0, 131070);
            Composer composer7 = composer6;
            Modifier modifierHorizontalScroll$default3 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer7, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            String str27 = str24;
            ComposerKt.sourceInformationMarkerStart(composer7, 844473419, str27);
            int i8 = 6;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer7, 6);
            ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, str15);
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer7.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer7, modifierHorizontalScroll$default3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            String str28 = str17;
            ComposerKt.sourceInformationMarkerStart(composer7, -553112988, str28);
            if (!(composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer7.startReusableNode();
            if (composer7.getInserting()) {
                composer7.createNode(constructor5);
            } else {
                composer7.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer7);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            String str29 = str13;
            ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, str29);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            String str30 = str16;
            ComposerKt.sourceInformationMarkerStart(composer7, 974408076, str30);
            composer7.startReplaceGroup(585622436);
            ComposerKt.sourceInformation(composer7, "*590@28542L15,591@28591L44,588@28447L211");
            for (final ToneOption toneOption : RadinPersonalitiesKt.getRADIN_TONE_OPTIONS()) {
                boolean zAreEqual4 = Intrinsics.areEqual(PersonalityEditorScreen$lambda$12(mutableState16), toneOption.getId());
                String str31 = str26;
                ComposerKt.sourceInformationMarkerStart(composer7, 1449402769, str31);
                final MutableState mutableState23 = mutableState16;
                boolean zChanged18 = composer7.changed(mutableState23) | composer7.changedInstance(toneOption);
                Object objRememberedValue18 = composer7.rememberedValue();
                if (zChanged18 || objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue18 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$9$0$0$0(toneOption, mutableState23);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue18);
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer8 = composer7;
                mutableState16 = mutableState23;
                ChipKt.FilterChip(zAreEqual4, (Function0) objRememberedValue18, ComposableLambdaKt.rememberComposableLambda(-1182783697, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$9$0$1(z2, toneOption, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer7, 54), null, false, null, null, null, null, null, null, null, composer8, 384, 0, 4088);
                str27 = str27;
                i8 = i8;
                composer7 = composer8;
                str15 = str15;
                str30 = str30;
                str29 = str29;
                str28 = str28;
                str26 = str31;
            }
            String str32 = str15;
            String str33 = str29;
            String str34 = str27;
            int i9 = i8;
            String str35 = str30;
            String str36 = str28;
            final MutableState mutableState24 = mutableState16;
            String str37 = str26;
            composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            Composer composer9 = composer7;
            TextKt.m3156TextNvy7gAk(z2 ? "طول پاسخ" : "Response Length", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer7, i9).getLabelLarge(), composer9, 0, 0, 131070);
            Composer composer10 = composer9;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_8 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer10, 844473419, str34);
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer10, i9);
            String str38 = str32;
            ComposerKt.sourceInformationMarkerStart(composer10, -1159599143, str38);
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer10, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer10.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer10, companion);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            String str39 = str36;
            ComposerKt.sourceInformationMarkerStart(composer10, -553112988, str39);
            if (!(composer10.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer10.startReusableNode();
            if (composer10.getInserting()) {
                composer10.createNode(constructor6);
            } else {
                composer10.useNode();
            }
            Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer10);
            Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            String str40 = str33;
            ComposerKt.sourceInformationMarkerStart(composer10, 1456264949, str40);
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            String str41 = str35;
            ComposerKt.sourceInformationMarkerStart(composer10, -2026140032, str41);
            composer10.startReplaceGroup(-1173733425);
            ComposerKt.sourceInformation(composer10, "*599@29122L15,599@29147L13,599@29076L85");
            char c = 3;
            Pair[] pairArr = new Pair[3];
            pairArr[0] = TuplesKt.to("short", z2 ? "کوتاه" : "Short");
            pairArr[1] = TuplesKt.to("balanced", z2 ? "متعادل" : "Balanced");
            pairArr[2] = TuplesKt.to("detailed", z2 ? "مفصل" : "Detailed");
            for (Pair pair2 : CollectionsKt.listOf((Object[]) pairArr)) {
                final String str42 = (String) pair2.component1();
                final String str43 = (String) pair2.component2();
                boolean zAreEqual5 = Intrinsics.areEqual(PersonalityEditorScreen$lambda$15(mutableState15), str42);
                String str44 = str37;
                ComposerKt.sourceInformationMarkerStart(composer10, 731772421, str44);
                final MutableState mutableState25 = mutableState15;
                boolean zChanged19 = composer10.changed(mutableState25) | composer10.changed(str42);
                Object objRememberedValue19 = composer10.rememberedValue();
                if (zChanged19 || objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue19 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$10$0$0$0(str42, mutableState25);
                        }
                    };
                    composer10.updateRememberedValue(objRememberedValue19);
                }
                ComposerKt.sourceInformationMarkerEnd(composer10);
                Composer composer11 = composer10;
                mutableState15 = mutableState25;
                ChipKt.FilterChip(zAreEqual5, (Function0) objRememberedValue19, ComposableLambdaKt.rememberComposableLambda(419195779, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$10$0$1(str43, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer10, 54), null, false, null, null, null, null, null, null, null, composer11, 384, 0, 4088);
                composer10 = composer11;
                str41 = str41;
                str40 = str40;
                str39 = str39;
                str38 = str38;
                str37 = str44;
                c = 3;
            }
            String str45 = str40;
            String str46 = str38;
            String str47 = str41;
            String str48 = str39;
            final MutableState mutableState26 = mutableState15;
            String str49 = str37;
            composer10.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            composer10.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            ComposerKt.sourceInformationMarkerEnd(composer10);
            Composer composer12 = composer10;
            TextKt.m3156TextNvy7gAk((z2 ? "میزان رسمی بودن" : "Formality Level") + ": " + PersonalityEditorScreen$lambda$18(mutableIntState) + " / 5", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer10, i9).getLabelLarge(), composer12, 0, 0, 131070);
            float fPersonalityEditorScreen$lambda$18 = PersonalityEditorScreen$lambda$18(mutableIntState);
            ComposerKt.sourceInformationMarkerStart(composer12, 2139003657, str49);
            boolean zChanged20 = composer12.changed(mutableIntState);
            Object objRememberedValue20 = composer12.rememberedValue();
            if (zChanged20 || objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$11$0(mutableIntState, ((Float) obj).floatValue());
                    }
                };
                composer12.updateRememberedValue(objRememberedValue20);
            }
            ComposerKt.sourceInformationMarkerEnd(composer12);
            SliderKt.Slider(fPersonalityEditorScreen$lambda$18, (Function1) objRememberedValue20, null, false, RangesKt.rangeTo(1.0f, 5.0f), 3, null, null, null, composer12, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 460);
            String str50 = str49;
            TextKt.m3156TextNvy7gAk(z2 ? "زبان مکالمه" : "Conversation Language", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer12, i9).getLabelLarge(), composer12, 0, 0, 131070);
            Composer composer13 = composer12;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_9 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer13, 844473419, str34);
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_9, Alignment.INSTANCE.getTop(), composer13, i9);
            ComposerKt.sourceInformationMarkerStart(composer13, -1159599143, str46);
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer13, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer13.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer13, companion2);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer13, -553112988, str48);
            if (!(composer13.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer13.startReusableNode();
            if (composer13.getInserting()) {
                composer13.createNode(constructor7);
            } else {
                composer13.useNode();
            }
            Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composer13);
            Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer13, 1456264949, str45);
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer13, -731723014, str47);
            composer13.startReplaceGroup(1361871988);
            ComposerKt.sourceInformation(composer13, "*614@29927L17,614@29954L13,614@29879L89");
            Pair[] pairArr2 = new Pair[3];
            pairArr2[0] = TuplesKt.to(DebugKt.DEBUG_PROPERTY_VALUE_AUTO, z2 ? "خودکار" : "Auto");
            pairArr2[1] = TuplesKt.to("fa", "فارسی");
            pairArr2[2] = TuplesKt.to("en", "English");
            for (Iterator it2 = CollectionsKt.listOf((Object[]) pairArr2).iterator(); it2.hasNext(); it2 = it2) {
                Pair pair3 = (Pair) it2.next();
                final String str51 = (String) pair3.component1();
                final String str52 = (String) pair3.component2();
                boolean zAreEqual6 = Intrinsics.areEqual(PersonalityEditorScreen$lambda$27(mutableState12), str51);
                String str53 = str50;
                ComposerKt.sourceInformationMarkerStart(composer13, -1027587384, str53);
                final MutableState mutableState27 = mutableState12;
                boolean zChanged21 = composer13.changed(mutableState27) | composer13.changed(str51);
                Object objRememberedValue21 = composer13.rememberedValue();
                if (zChanged21 || objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue21 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$12$0$0$0(str51, mutableState27);
                        }
                    };
                    composer13.updateRememberedValue(objRememberedValue21);
                }
                ComposerKt.sourceInformationMarkerEnd(composer13);
                mutableState12 = mutableState27;
                Composer composer14 = composer13;
                ChipKt.FilterChip(zAreEqual6, (Function0) objRememberedValue21, ComposableLambdaKt.rememberComposableLambda(1637475396, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$12$0$1(str52, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer13, 54), null, false, null, null, null, null, null, null, null, composer14, 384, 0, 4088);
                str50 = str53;
                composer13 = composer14;
            }
            final MutableState mutableState28 = mutableState12;
            String str54 = str50;
            composer13.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer13);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            composer13.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer13);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            ComposerKt.sourceInformationMarkerEnd(composer13);
            String strPersonalityEditorScreen$lambda$21 = PersonalityEditorScreen$lambda$21(mutableState6);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer13, 2139025269, str54);
            boolean zChanged22 = composer13.changed(mutableState6);
            Object objRememberedValue22 = composer13.rememberedValue();
            if (zChanged22 || objRememberedValue22 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue22 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$13$0(mutableState6, (String) obj);
                    }
                };
                composer13.updateRememberedValue(objRememberedValue22);
            }
            ComposerKt.sourceInformationMarkerEnd(composer13);
            Composer composer15 = composer13;
            OutlinedTextFieldKt.OutlinedTextField(strPersonalityEditorScreen$lambda$21, (Function1<? super String, Unit>) objRememberedValue22, modifierFillMaxWidth$default3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1181752845, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$14(z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer13, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer15, 1573248, 12582912, 0, 8257464);
            String strPersonalityEditorScreen$lambda$24 = PersonalityEditorScreen$lambda$24(mutableState7);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "persona_editor_prompt");
            ComposerKt.sourceInformationMarkerStart(composer15, 2139035989, str54);
            boolean zChanged23 = composer15.changed(mutableState7);
            Object objRememberedValue23 = composer15.rememberedValue();
            if (zChanged23 || objRememberedValue23 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue23 = new Function1() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$15$0(mutableState7, (String) obj);
                    }
                };
                composer15.updateRememberedValue(objRememberedValue23);
            }
            ComposerKt.sourceInformationMarkerEnd(composer15);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalityEditorScreen$lambda$24, (Function1<? super String, Unit>) objRememberedValue23, modifierTestTag2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(36526772, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$16(z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer15, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 8, 4, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer15, 1573248, 905969664, 0, 7602104);
            ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composer15, 24624, 12);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f));
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(52.0f)), "persona_editor_save");
            ComposerKt.sourceInformationMarkerStart(composer15, 2139047787, str54);
            boolean zChanged24 = composer15.changed(stateCollectAsStateWithLifecycle2) | ((i4 & 14) == 4 || ((i4 & 8) != 0 && composer15.changedInstance(viewModel))) | composer15.changed(mutableState) | composer15.changed(mutableState2) | composer15.changed(mutableState3) | composer15.changed(mutableState24) | composer15.changed(mutableState26) | composer15.changed(mutableIntState) | composer15.changed(mutableState6) | composer15.changed(mutableState7) | composer15.changed(mutableState28) | composer15.changed(mutableState21) | composer15.changed(mutableState22);
            final MutableState mutableState29 = mutableState14;
            boolean zChanged25 = zChanged24 | composer15.changed(mutableState29) | (i5 == 32);
            Object objRememberedValue24 = composer15.rememberedValue();
            if (zChanged25 || objRememberedValue24 == Composer.INSTANCE.getEmpty()) {
                Function0 function1 = new Function0() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$17$0(viewModel, onBack, stateCollectAsStateWithLifecycle2, mutableState, mutableState2, mutableState3, mutableState24, mutableState26, mutableIntState, mutableState6, mutableState7, mutableState28, mutableState21, mutableState22, mutableState29);
                    }
                };
                radinViewModel = viewModel;
                function0 = onBack;
                composer3 = composer15;
                composer3.updateRememberedValue(function1);
                objRememberedValue24 = function1;
            } else {
                radinViewModel = viewModel;
                function0 = onBack;
                composer3 = composer15;
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer16 = composer3;
            ButtonKt.Button((Function0) objRememberedValue24, modifierTestTag3, false, roundedCornerShapeM1377RoundedCornerShape0680j_4, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1826759664, true, new Function3() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$42$0$18(z2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer16, 805306416, 484);
            composer2 = composer16;
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composer2, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalityEditorScreen$lambda$43(radinViewModel, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String PersonalityEditorScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$15(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int PersonalityEditorScreen$lambda$18(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final String PersonalityEditorScreen$lambda$21(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$24(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$30(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$33(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String PersonalityEditorScreen$lambda$36(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$0(RadinPersonality radinPersonality, MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C503@24067L828:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1223388475, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:503)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1586274644, "C508@24309L47,509@24377L500:PersonalitiesScreens.kt#2thlc2");
            PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(radinPersonality, Dp.m8124constructorimpl(56.0f), null, composer, RadinPersonality.$stable | 48, 4);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1385262107, "C510@24460L10,510@24410L108,511@24591L10,511@24543L145,512@24768L10,512@24812L11,512@24713L142:PersonalitiesScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(radinPersonality.getNameFa(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            TextKt.m3156TextNvy7gAk(radinPersonality.getName(), null, PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(PersonalityEditorScreen$lambda$30(mutableState), 0L, 2, null), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131066);
            TextKt.m3156TextNvy7gAk(radinPersonality.getShortDescFa(), null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 24576, 114682);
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
    public static final Unit PersonalityEditorScreen$lambda$42$0$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C520@25045L74:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(462483002, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:520)");
            }
            TextKt.m3156TextNvy7gAk(z ? "نام انگلیسی (مثلاً MY COACH)" : "Name (e.g. MY COACH)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$3$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$4(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C527@25393L53:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(676655217, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:527)");
            }
            TextKt.m3156TextNvy7gAk(z ? "نام فارسی" : "Display Label (FA)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$5$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$6(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C534@25685L56:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1894934834, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:534)");
            }
            TextKt.m3156TextNvy7gAk(z ? "توضیحات کوتاه" : "Short Description", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$7$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$7$0$1(String str, boolean z, MutableState mutableState, Composer composer, int i) {
        long onSurface;
        ComposerKt.sourceInformation(composer, "C554@26792L237:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(362482073, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:554)");
            }
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -762449224, "C555@26863L140:PersonalitiesScreens.kt#2thlc2");
            ImageVector imageVectorPersonalityIconForKey = PersonalityAvatarKt.personalityIconForKey(str);
            if (z) {
                composer.startReplaceGroup(-717329514);
                composer.endReplaceGroup();
                onSurface = PersonalityAvatarKt.m8673parseHexColor4WTKRHQ$default(PersonalityEditorScreen$lambda$30(mutableState), 0L, 2, null);
            } else {
                composer.startReplaceGroup(-717327768);
                ComposerKt.sourceInformation(composer, "555@26981L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface();
                composer.endReplaceGroup();
            }
            IconKt.m2604Iconww6aTOc(imageVectorPersonalityIconForKey, str, (Modifier) null, onSurface, composer, 0, 4);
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
    public static final Unit PersonalityEditorScreen$lambda$42$0$8$0$0$0(String str, String str2, MutableState mutableState, MutableState mutableState2) {
        mutableState.setValue(str);
        mutableState2.setValue(str2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$9$0$0$0(ToneOption toneOption, MutableState mutableState) {
        mutableState.setValue(toneOption.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$9$0$1(boolean z, ToneOption toneOption, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C591@28593L40:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1182783697, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:591)");
            }
            TextKt.m3156TextNvy7gAk(z ? toneOption.getLabelFa() : toneOption.getLabelEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$10$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$10$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C599@29149L9:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(419195779, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:599)");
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
    public static final Unit PersonalityEditorScreen$lambda$42$0$11$0(MutableIntState mutableIntState, float f) {
        mutableIntState.setIntValue(RangesKt.coerceIn((int) f, 1, 5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$12$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$12$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C614@29956L9:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1637475396, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:614)");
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
    public static final Unit PersonalityEditorScreen$lambda$42$0$13$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$14(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C621@30152L79:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1181752845, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:621)");
            }
            TextKt.m3156TextNvy7gAk(z ? "سبک نوشتار (مثلاً bullet-points، poetic)" : "Writing Style", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$15$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$16(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C629@30487L80:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(36526772, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:629)");
            }
            TextKt.m3156TextNvy7gAk(z ? "دستورالعمل اختصاصی شخصیت" : "Custom Behavioral Instructions", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$17$0(RadinViewModel radinViewModel, Function0 function0, State state, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5, MutableIntState mutableIntState, MutableState mutableState6, MutableState mutableState7, MutableState mutableState8, MutableState mutableState9, MutableState mutableState10, MutableState mutableState11) {
        RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$1 = PersonalityEditorScreen$lambda$1(state);
        String id = radinPersonalityPersonalityEditorScreen$lambda$1 != null ? radinPersonalityPersonalityEditorScreen$lambda$1.getId() : null;
        String strPersonalityEditorScreen$lambda$3 = PersonalityEditorScreen$lambda$3(mutableState);
        String strPersonalityEditorScreen$lambda$6 = PersonalityEditorScreen$lambda$6(mutableState2);
        String strPersonalityEditorScreen$lambda$9 = PersonalityEditorScreen$lambda$9(mutableState3);
        String strPersonalityEditorScreen$lambda$12 = PersonalityEditorScreen$lambda$12(mutableState4);
        String strPersonalityEditorScreen$lambda$15 = PersonalityEditorScreen$lambda$15(mutableState5);
        int iPersonalityEditorScreen$lambda$18 = PersonalityEditorScreen$lambda$18(mutableIntState);
        String strPersonalityEditorScreen$lambda$21 = PersonalityEditorScreen$lambda$21(mutableState6);
        String strPersonalityEditorScreen$lambda$24 = PersonalityEditorScreen$lambda$24(mutableState7);
        if (StringsKt.isBlank(strPersonalityEditorScreen$lambda$24)) {
            strPersonalityEditorScreen$lambda$24 = "Act according to your persona name and description thoughtfully.";
        }
        String str = strPersonalityEditorScreen$lambda$24;
        String strPersonalityEditorScreen$lambda$27 = PersonalityEditorScreen$lambda$27(mutableState8);
        String strPersonalityEditorScreen$lambda$30 = PersonalityEditorScreen$lambda$30(mutableState9);
        String strPersonalityEditorScreen$lambda$33 = PersonalityEditorScreen$lambda$33(mutableState10);
        String strPersonalityEditorScreen$lambda$36 = PersonalityEditorScreen$lambda$36(mutableState11);
        RadinPersonality radinPersonalityPersonalityEditorScreen$lambda$2 = PersonalityEditorScreen$lambda$1(state);
        radinViewModel.saveCustomPersonality(id, strPersonalityEditorScreen$lambda$3, strPersonalityEditorScreen$lambda$6, strPersonalityEditorScreen$lambda$9, "CUSTOM", strPersonalityEditorScreen$lambda$12, strPersonalityEditorScreen$lambda$15, iPersonalityEditorScreen$lambda$18, strPersonalityEditorScreen$lambda$21, str, strPersonalityEditorScreen$lambda$27, strPersonalityEditorScreen$lambda$30, strPersonalityEditorScreen$lambda$33, strPersonalityEditorScreen$lambda$36, radinPersonalityPersonalityEditorScreen$lambda$2 != null && radinPersonalityPersonalityEditorScreen$lambda$2.isGlobalAdmin(), true);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityEditorScreen$lambda$42$0$18(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C664@32112L106:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1826759664, i, -1, "com.example.ui.screens.PersonalityEditorScreen.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:664)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ذخیره و فعال\u200cسازی شخصیت" : "Save & Activate Personality", null, 0L, null, 0L, null, FontWeight.INSTANCE.getBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 1572864, 0, 262078);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final RadinSettings PersonalitiesScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final List<RadinPersonality> PersonalitiesScreen$lambda$1(State<? extends List<RadinPersonality>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinPersonality PersonalitiesScreen$lambda$2(State<RadinPersonality> state) {
        return state.getValue();
    }

    private static final RadinSettings PersonalityEditorScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinPersonality PersonalityEditorScreen$lambda$1(State<RadinPersonality> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$13$0$0$0$0(RadinExtraColors radinExtraColors, final boolean z, LazyItemScope item, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C147@6578L2256,140@6201L2633:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1487225686, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (PersonalitiesScreens.kt:140)");
            }
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(152.0f)), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.35f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(22.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(22.0f)), ColorKt.Color(4278521120L), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-2141138191, true, new Function2() { // from class: com.example.ui.screens.PersonalitiesScreensKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalitiesScreensKt.PersonalitiesScreen$lambda$13$0$0$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalitiesScreen$lambda$14$4(RadinPersonality radinPersonality, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C334@16528L39:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1176590699, i, -1, "com.example.ui.screens.PersonalitiesScreen.<anonymous>.<anonymous> (PersonalitiesScreens.kt:334)");
            }
            PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(radinPersonality, Dp.m8124constructorimpl(60.0f), null, composer, RadinPersonality.$stable | 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }
}
