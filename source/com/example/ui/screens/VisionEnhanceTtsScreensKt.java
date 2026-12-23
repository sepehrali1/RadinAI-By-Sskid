package com.example.ui.screens;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.BackHandlerKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.ImageKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.ColumnKt;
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
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.AutoFixHighKt;
import androidx.compose.material.icons.outlined.DocumentScannerKt;
import androidx.compose.material.icons.outlined.DownloadKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.PlayArrowKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material.icons.outlined.StopKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.runtime.MutableFloatState;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.PrimitiveSnapshotStateKt;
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
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
import androidx.compose.ui.graphics.ClipOp;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ImageBitmap;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.drawscope.DrawContext;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.IntSize;
import androidx.core.view.PointerIconCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.data.local.RadinSettings;
import com.example.ui.components.MarkdownRendererKt;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.util.MediaStorageHelper;
import com.example.util.TtsController;
import com.example.viewmodel.RadinViewModel;
import com.example.viewmodel.ToolResultState;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
import java.io.File;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.ClosedFloatingPointRange;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import okhttp3.internal.ws.RealWebSocket;

/* JADX INFO: compiled from: VisionEnhanceTtsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000Z\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001aQ\u0010\f\u001a\u00020\u00012\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00122\u0012\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u00010\u0014H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0015\u001a5\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u0017²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010\u001e\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010\u001f\u001a\u00020\u001bX\u008a\u0084\u0002²\u0006\f\u0010 \u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\f\u0010!\u001a\u0004\u0018\u00010\u001dX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010#\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020(X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020(X\u008a\u0084\u0002²\u0006\n\u0010*\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010+\u001a\u00020\u000eX\u008a\u008e\u0002²\u0006\n\u0010,\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010-\u001a\u00020\u0010X\u008a\u008e\u0002²\u0006\n\u0010.\u001a\u00020(X\u008a\u008e\u0002²\u0006\f\u0010/\u001a\u0004\u0018\u000100X\u008a\u008e\u0002"}, d2 = {"VisionStudioScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "EnhanceStudioScreen", "EnhanceSlider", "label", "", Values.VECTOR_MAP_VECTORS_KEY, "", "range", "Lkotlin/ranges/ClosedFloatingPointRange;", "onChange", "Lkotlin/Function1;", "(Ljava/lang/String;FLkotlin/ranges/ClosedFloatingPointRange;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "TtsStudioScreen", "app", "settings", "Lcom/example/data/local/RadinSettings;", "state", "Lcom/example/viewmodel/ToolResultState;", "selectedBitmap", "Landroid/graphics/Bitmap;", "question", "aiState", "originalBmp", "enhancedBmp", "splitPos", "contrast", "brightness", "saturation", "sharpen", "upscale", "", "isSpeaking", ContentType.Text.TYPE, "voiceLang", "rate", "pitch", "isExporting", "lastFile", "Ljava/io/File;"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class VisionEnhanceTtsScreensKt {
    static final Unit EnhanceSlider$lambda$1(String str, float f, ClosedFloatingPointRange closedFloatingPointRange, Function1 function1, int i, Composer composer, int i2) {
        EnhanceSlider(str, f, closedFloatingPointRange, function1, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EnhanceStudioScreen$lambda$30(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        EnhanceStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit TtsStudioScreen$lambda$21(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        TtsStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VisionStudioScreen$lambda$10(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        VisionStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:102:0x064f  */
    /* JADX WARN: Code duplicated, block: B:104:0x0653  */
    /* JADX WARN: Code duplicated, block: B:105:0x06ab  */
    /* JADX WARN: Code duplicated, block: B:107:0x06af  */
    /* JADX WARN: Code duplicated, block: B:108:0x06fd  */
    /* JADX WARN: Code duplicated, block: B:111:0x0740  */
    /* JADX WARN: Code duplicated, block: B:89:0x051f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0527  */
    /* JADX WARN: Code duplicated, block: B:94:0x0566  */
    /* JADX WARN: Code duplicated, block: B:96:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:99:0x05cf  */
    public static final void VisionStudioScreen(RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final RadinViewModel radinViewModel;
        final MutableState mutableState;
        boolean z;
        Object objRememberedValue;
        final ToolResultState toolResultStateVisionStudioScreen$lambda$1;
        Function0<ComposeUiNode> constructor;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-309952186);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VisionStudioScreen)N(viewModel,onBack)85@3829L28,86@3889L7,87@3913L24,88@3977L29,89@4046L29,91@4150L7,93@4185L42,94@4248L31,98@4389L181,96@4298L272,109@4677L11,106@4576L5096:VisionEnhanceTtsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            radinViewModel = viewModel;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-309952186, i2, -1, "com.example.ui.screens.VisionStudioScreen (VisionEnhanceTtsScreens.kt:84)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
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
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getVisionState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(VisionStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1511293104, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1511291099, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1511286437, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$8$0(coroutineScope, context, mutableState2, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) objRememberedValue5, composerStartRestartGroup, 0);
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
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
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1394930247, "C113@4788L191,121@5091L21,118@4988L4678:VisionEnhanceTtsScreens.kt#2thlc2");
            int i3 = i2;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "تحلیل و مشاهده عکس" : "Image Vision", "Gemini Multimodal OCR & Analysis", onBack, null, null, composerStartRestartGroup, ((i2 << 3) & 896) | 48, 24);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4$default);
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
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -229139784, "C127@5345L11,132@5582L1027,125@5247L1362,155@6665L92,158@6930L215,154@6623L522,166@7244L17,167@7287L91,164@7159L370,173@7577L64,177@7912L218,172@7543L587,209@9615L41:VisionEnhanceTtsScreens.kt#2thlc2");
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(220.0f)), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(766414861, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$0(mutableState2, radinExtraColors, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "vision_pick_image_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1101028110, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$1$0(managedActivityResultLauncherRememberLauncherForActivityResult);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.OutlinedButton((Function0) objRememberedValue6, modifierTestTag, false, roundedCornerShapeM1377RoundedCornerShape0680j_4, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1268541404, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$2(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 500);
            String strVisionStudioScreen$lambda$6 = VisionStudioScreen$lambda$6(mutableState3);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "vision_question_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1101046563, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState3;
                objRememberedValue7 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$3$0(mutableState, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                mutableState = mutableState3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RoundedCornerShape roundedCornerShape = roundedCornerShapeM1377RoundedCornerShape0680j_5;
            final MutableState mutableState4 = mutableState;
            OutlinedTextFieldKt.OutlinedTextField(strVisionStudioScreen$lambda$6, (Function1<? super String, Unit>) objRememberedValue7, modifierTestTag2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-244431668, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$4(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShape, (TextFieldColors) null, composerStartRestartGroup, 1573296, 0, 0, 6291384);
            boolean z2 = (VisionStudioScreen$lambda$3(mutableState2) == null || (VisionStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading)) ? false : true;
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(52.0f)), "vision_analyze_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1101057266, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            if ((i3 & 14) != 4) {
                if ((i3 & 8) != 0) {
                    radinViewModel = viewModel;
                    if (composerStartRestartGroup.changedInstance(radinViewModel)) {
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda31
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$5$0(mutableState2, radinViewModel, mutableState4);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue, modifierTestTag3, z2, roundedCornerShapeM1377RoundedCornerShape0680j_6, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1645694942, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda32
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$6(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 496);
                    composerStartRestartGroup = composerStartRestartGroup;
                    toolResultStateVisionStudioScreen$lambda$1 = VisionStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                    if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                        composerStartRestartGroup.startReplaceGroup(1101077703);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "184@8213L149");
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                        Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composerStartRestartGroup);
                        Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                        BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 163951044, "C185@8297L47:VisionEnhanceTtsScreens.kt#2thlc2");
                        ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                        composerStartRestartGroup = composerStartRestartGroup;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                        composerStartRestartGroup.startReplaceGroup(-226082751);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "190@8549L11,192@8664L778,188@8435L1007");
                        SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1852819182, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda34
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$8(toolResultStateVisionStudioScreen$lambda$1, context, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                        composerStartRestartGroup.startReplaceGroup(1101118954);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "206@9543L11,206@9505L56");
                        TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateVisionStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-224972114);
                        composerStartRestartGroup.endReplaceGroup();
                    }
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
                } else {
                    radinViewModel = viewModel;
                }
                z = false;
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$5$0(mutableState2, radinViewModel, mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda31
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$5$0(mutableState2, radinViewModel, mutableState4);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag3, z2, roundedCornerShapeM1377RoundedCornerShape0680j_6, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1645694942, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$6(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 496);
                composerStartRestartGroup = composerStartRestartGroup;
                toolResultStateVisionStudioScreen$lambda$1 = VisionStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                    composerStartRestartGroup.startReplaceGroup(1101077703);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "184@8213L149");
                    Modifier modifierM1047padding3ABfNKs2 = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs2);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 163951044, "C185@8297L47:VisionEnhanceTtsScreens.kt#2thlc2");
                    ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                    composerStartRestartGroup.startReplaceGroup(-226082751);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "190@8549L11,192@8664L778,188@8435L1007");
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1852819182, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$8(toolResultStateVisionStudioScreen$lambda$1, context, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                    composerStartRestartGroup.startReplaceGroup(1101118954);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "206@9543L11,206@9505L56");
                    TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateVisionStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(-224972114);
                    composerStartRestartGroup.endReplaceGroup();
                }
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
            } else {
                radinViewModel = viewModel;
            }
            z = true;
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$5$0(mutableState2, radinViewModel, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$5$0(mutableState2, radinViewModel, mutableState4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag3, z2, roundedCornerShapeM1377RoundedCornerShape0680j_6, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1645694942, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$6(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, 496);
            composerStartRestartGroup = composerStartRestartGroup;
            toolResultStateVisionStudioScreen$lambda$1 = VisionStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                composerStartRestartGroup.startReplaceGroup(1101077703);
                ComposerKt.sourceInformation(composerStartRestartGroup, "184@8213L149");
                Modifier modifierM1047padding3ABfNKs3 = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs3);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 163951044, "C185@8297L47:VisionEnhanceTtsScreens.kt#2thlc2");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                composerStartRestartGroup.startReplaceGroup(-226082751);
                ComposerKt.sourceInformation(composerStartRestartGroup, "190@8549L11,192@8664L778,188@8435L1007");
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1852819182, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$8(toolResultStateVisionStudioScreen$lambda$1, context, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else if (toolResultStateVisionStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                composerStartRestartGroup.startReplaceGroup(1101118954);
                ComposerKt.sourceInformation(composerStartRestartGroup, "206@9543L11,206@9505L56");
                TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateVisionStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(-224972114);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$10(radinViewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final Bitmap VisionStudioScreen$lambda$3(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final String VisionStudioScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$8$0(CoroutineScope coroutineScope, Context context, MutableState mutableState, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VisionEnhanceTtsScreensKt$VisionStudioScreen$picker$1$1$1(context, uri, mutableState, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$0(MutableState mutableState, RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(766414861, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:133)");
            }
            Bitmap bitmapVisionStudioScreen$lambda$3 = VisionStudioScreen$lambda$3(mutableState);
            if (bitmapVisionStudioScreen$lambda$3 != null) {
                composer.startReplaceGroup(219084258);
                ComposerKt.sourceInformation(composer, "135@5680L275");
                ImageKt.m342Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(bitmapVisionStudioScreen$lambda$3), "Selected photo", PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(8.0f)), null, ContentScale.INSTANCE.getFit(), 0.0f, null, 0, composer, 25008, 232);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(219391437);
                ComposerKt.sourceInformation(composer, "142@6001L576");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer, 54);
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
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, 1329874727, "C147@6258L107,148@6390L40,149@6455L100:VisionEnhanceTtsScreens.kt#2thlc2");
                IconKt.m2604Iconww6aTOc(androidx.compose.material.icons.outlined.ImageKt.getImage(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(44.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
                TextKt.m3156TextNvy7gAk(z ? "یک عکس، نمودار یا اسکرین\u200cشات انتخاب کنید" : "Pick a photo, chart, or screenshot", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$1$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$2(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C159@6948L53,160@7018L39,161@7074L57:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1268541404, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:159)");
            }
            IconKt.m2604Iconww6aTOc(androidx.compose.material.icons.outlined.ImageKt.getImage(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "انتخاب تصویر از گالری" : "Pick Image", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$3$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$4(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C167@7289L87:VisionEnhanceTtsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-244431668, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:167)");
            }
            TextKt.m3156TextNvy7gAk(z ? "سؤال درباره عکس (اختیاری)" : "Question about this image (optional)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$5$0(MutableState mutableState, RadinViewModel radinViewModel, MutableState mutableState2) {
        Bitmap bitmapVisionStudioScreen$lambda$3 = VisionStudioScreen$lambda$3(mutableState);
        if (bitmapVisionStudioScreen$lambda$3 != null) {
            radinViewModel.analyzeImage(bitmapVisionStudioScreen$lambda$3, VisionStudioScreen$lambda$6(mutableState2));
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$6(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C178@7930L63,179@8010L39,180@8066L50:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1645694942, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:178)");
            }
            IconKt.m2604Iconww6aTOc(DocumentScannerKt.getDocumentScanner(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "تحلیل تصویر" : "Analyze Image", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$8(final ToolResultState toolResultState, final Context context, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C193@8690L730:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1852819182, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:193)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1465076665, "C194@8814L31,196@8932L49,198@9081L313,195@8874L520:VisionEnhanceTtsScreens.kt#2thlc2");
            MarkdownRendererKt.MarkdownText(((ToolResultState.TextSuccess) toolResultState).getText(), null, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 1753858025, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(toolResultState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$8$0$0$0(context, toolResultState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1188772870, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.VisionStudioScreen$lambda$9$0$8$0$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306416, 508);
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
    public static final Unit VisionStudioScreen$lambda$9$0$8$0$0$0(Context context, ToolResultState toolResultState) {
        MediaStorageHelper.shareText$default(MediaStorageHelper.INSTANCE, context, ((ToolResultState.TextSuccess) toolResultState).getText(), null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VisionStudioScreen$lambda$9$0$8$0$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C199@9115L86,200@9234L39,201@9306L58:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1188772870, i, -1, "com.example.ui.screens.VisionStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:199)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "اشتراک\u200cگذاری تحلیل" : "Share Analysis", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:186:0x0abc  */
    /* JADX WARN: Code duplicated, block: B:188:0x0ac4  */
    /* JADX WARN: Code duplicated, block: B:191:0x0b03  */
    /* JADX WARN: Code duplicated, block: B:194:0x0b0d  */
    /* JADX WARN: Code duplicated, block: B:197:0x0b31  */
    /* JADX WARN: Code duplicated, block: B:203:0x0b3e  */
    /* JADX WARN: Code duplicated, block: B:206:0x0b45  */
    /* JADX WARN: Code duplicated, block: B:208:0x0b4d  */
    /* JADX WARN: Code duplicated, block: B:211:0x0b9e  */
    /* JADX WARN: Code duplicated, block: B:213:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:216:0x0c05  */
    /* JADX WARN: Code duplicated, block: B:217:0x0c09  */
    /* JADX WARN: Code duplicated, block: B:220:0x0c8b  */
    /* JADX WARN: Code duplicated, block: B:221:0x0c8e  */
    /* JADX WARN: Code duplicated, block: B:223:0x0cd5  */
    /* JADX WARN: Code duplicated, block: B:225:0x0cdd  */
    /* JADX WARN: Code duplicated, block: B:226:0x0d32  */
    /* JADX WARN: Code duplicated, block: B:229:0x0d75  */
    public static final void EnhanceStudioScreen(RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final RadinViewModel radinViewModel;
        Composer composer2;
        Continuation continuation;
        String str;
        String str2;
        String str3;
        String str4;
        int i3;
        float f;
        int i4;
        final RadinViewModel radinViewModel2;
        boolean z;
        Object objRememberedValue;
        boolean z2;
        boolean z3;
        Object objRememberedValue2;
        Function0<ComposeUiNode> constructor;
        String str5;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(757067612);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EnhanceStudioScreen)N(viewModel,onBack)219@9776L28,220@9836L7,221@9860L24,222@9924L29,223@9996L29,225@10100L7,227@10132L42,228@10198L42,229@10261L38,230@10320L39,231@10382L39,232@10444L39,233@10503L39,234@10562L33,238@10705L385,236@10614L476,250@11176L174,250@11096L254,255@11380L147,255@11356L171,264@11634L11,261@11533L6719:VisionEnhanceTtsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            radinViewModel = viewModel;
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(757067612, i2, -1, "com.example.ui.screens.EnhanceStudioScreen (VisionEnhanceTtsScreens.kt:218)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final CoroutineScope coroutineScope = (CoroutineScope) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getEnhanceState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(EnhanceStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692516358, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692518470, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692520482, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.5f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            final MutableFloatState mutableFloatState = (MutableFloatState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692522371, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.12f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableFloatState mutableFloatState2 = (MutableFloatState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692524355, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.08f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            final MutableFloatState mutableFloatState3 = (MutableFloatState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692526339, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = PrimitiveSnapshotStateKt.mutableFloatStateOf(1.15f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            final MutableFloatState mutableFloatState4 = (MutableFloatState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692528227, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = PrimitiveSnapshotStateKt.mutableFloatStateOf(0.35f);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            final MutableFloatState mutableFloatState5 = (MutableFloatState) objRememberedValue10;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692530109, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(true, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue11;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692535037, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(coroutineScope) | composerStartRestartGroup.changedInstance(context);
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (zChangedInstance || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                continuation = null;
                Function1 function1 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$26$0(coroutineScope, context, mutableState, mutableFloatState2, mutableFloatState3, mutableFloatState4, mutableFloatState5, mutableState3, mutableState2, (Uri) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(function1);
                objRememberedValue12 = function1;
            } else {
                continuation = null;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) objRememberedValue12, composerStartRestartGroup, 0);
            Object[] objArr = {EnhanceStudioScreen$lambda$3(mutableState), Float.valueOf(EnhanceStudioScreen$lambda$12(mutableFloatState2)), Float.valueOf(EnhanceStudioScreen$lambda$15(mutableFloatState3)), Float.valueOf(EnhanceStudioScreen$lambda$18(mutableFloatState4)), Float.valueOf(EnhanceStudioScreen$lambda$21(mutableFloatState5)), Boolean.valueOf(EnhanceStudioScreen$lambda$24(mutableState3))};
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692549898, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            VisionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1 visionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (visionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                visionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1RememberedValue = new VisionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1(mutableState, mutableFloatState2, mutableFloatState3, mutableFloatState4, mutableFloatState5, mutableState3, mutableState2, null);
                composerStartRestartGroup.updateRememberedValue(visionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(objArr, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) visionEnhanceTtsScreensKt$EnhanceStudioScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            ToolResultState toolResultStateEnhanceStudioScreen$lambda$1 = EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1692556399, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2);
            VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1 visionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged || visionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                visionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1RememberedValue = new VisionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1(stateCollectAsStateWithLifecycle2, mutableState2, continuation);
                composerStartRestartGroup.updateRememberedValue(visionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1RememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(toolResultStateEnhanceStudioScreen$lambda$1, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) visionEnhanceTtsScreensKt$EnhanceStudioScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, continuation), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierNavigationBarsPadding);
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
            Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1297399576, "C268@11745L239,277@12097L21,274@11994L6252:VisionEnhanceTtsScreens.kt#2thlc2");
            int i5 = i2;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "افزایش کیفیت عکس" : "AI Image Enhancer", zAreEqual ? "مقایسه قبل و بعد + ارتقای هوشمند" : "Before / After & AI Restore", onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 24);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1049paddingVpY3zN4$default);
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
            Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1217486124, "C283@12351L11,288@12588L1735,281@12253L2070,331@14937L92,333@15128L208,330@14895L441,339@15423L17,339@15350L90,340@15535L19,340@15453L101,341@15646L19,341@15567L98,342@15751L16,342@15678L89,344@15781L383,353@16178L1262,390@18195L41:VisionEnhanceTtsScreens.kt#2thlc2");
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(260.0f)), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-235292299, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$0(mutableState, mutableState2, mutableFloatState, radinExtraColors, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            Composer composer3 = composerStartRestartGroup;
            if (EnhanceStudioScreen$lambda$3(mutableState) != null) {
                composer3.startReplaceGroup(-1215563381);
                ComposerKt.sourceInformation(composer3, "320@14380L411,327@14849L17,327@14808L59");
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composer3, 6);
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierFillMaxWidth$default);
                Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer3.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer3.startReusableNode();
                if (composer3.getInserting()) {
                    composer3.createNode(constructor4);
                } else {
                    composer3.useNode();
                }
                Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer3);
                Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                i3 = 1456264949;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer3, -141785420, "C324@14616L10,324@14551L87,325@14729L10,325@14659L114:VisionEnhanceTtsScreens.kt#2thlc2");
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                i4 = 844473419;
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
                f = 0.0f;
                TextKt.m3156TextNvy7gAk(zAreEqual ? "قبل (اصلی)" : "Before", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelSmall(), composer3, 0, 0, 131070);
                TextKt.m3156TextNvy7gAk(zAreEqual ? "بعد (بهبودیافته)" : "After", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelSmall(), composer3, 0, 0, 131066);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                composer3.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                ComposerKt.sourceInformationMarkerEnd(composer3);
                float fEnhanceStudioScreen$lambda$9 = EnhanceStudioScreen$lambda$9(mutableFloatState);
                ComposerKt.sourceInformationMarkerStart(composer3, 1069182017, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
                Object objRememberedValue13 = composer3.rememberedValue();
                if (objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda16
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$2$0(mutableFloatState, ((Float) obj).floatValue());
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue13);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                str4 = "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp";
                SliderKt.Slider(fEnhanceStudioScreen$lambda$9, (Function1) objRememberedValue13, null, false, null, 0, null, null, null, composer3, 48, 508);
                composer3 = composer3;
                composer3.endReplaceGroup();
            } else {
                str = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
                str2 = "C101@5233L9:Row.kt#2w3rfo";
                str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
                str4 = "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp";
                i3 = 1456264949;
                f = 0.0f;
                i4 = 844473419;
                composer3.startReplaceGroup(-1215064622);
                composer3.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart(composer3, 1069184908, str4);
            boolean zChangedInstance2 = composer3.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult);
            Object objRememberedValue14 = composer3.rememberedValue();
            if (zChangedInstance2 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$3$0(managedActivityResultLauncherRememberLauncherForActivityResult);
                    }
                };
                composer3.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer4 = composer3;
            ButtonKt.OutlinedButton((Function0) objRememberedValue14, TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), "enhance_pick_button"), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1105572926, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$4(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer3, 54), composer4, 805306416, 508);
            String str6 = zAreEqual ? "کنتراست" : ExifInterface.TAG_CONTRAST;
            int i6 = i3;
            float fEnhanceStudioScreen$lambda$12 = EnhanceStudioScreen$lambda$12(mutableFloatState2);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.8f, 1.6f);
            ComposerKt.sourceInformationMarkerStart(composer4, 1069200385, str4);
            Object objRememberedValue15 = composer4.rememberedValue();
            if (objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue15 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$5$0(mutableFloatState2, ((Float) obj).floatValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue15);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            String str7 = str4;
            String str8 = str3;
            int i7 = i4;
            String str9 = str;
            EnhanceSlider(str6, fEnhanceStudioScreen$lambda$12, closedFloatingPointRangeRangeTo, (Function1) objRememberedValue15, composer4, 3072);
            String str10 = zAreEqual ? "نور و روشنایی" : "Lighting";
            float fEnhanceStudioScreen$lambda$15 = EnhanceStudioScreen$lambda$15(mutableFloatState3);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(-0.5f, 0.7f);
            ComposerKt.sourceInformationMarkerStart(composer4, 1069203971, str7);
            Object objRememberedValue16 = composer4.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$6$0(mutableFloatState3, ((Float) obj).floatValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue16);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            EnhanceSlider(str10, fEnhanceStudioScreen$lambda$15, closedFloatingPointRangeRangeTo2, (Function1) objRememberedValue16, composer4, 3072);
            String str11 = zAreEqual ? "بهبود رنگ" : ExifInterface.TAG_SATURATION;
            float fEnhanceStudioScreen$lambda$18 = EnhanceStudioScreen$lambda$18(mutableFloatState4);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo3 = RangesKt.rangeTo(0.5f, 1.7f);
            ComposerKt.sourceInformationMarkerStart(composer4, 1069207523, str7);
            Object objRememberedValue17 = composer4.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$7$0(mutableFloatState4, ((Float) obj).floatValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue17);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            EnhanceSlider(str11, fEnhanceStudioScreen$lambda$18, closedFloatingPointRangeRangeTo3, (Function1) objRememberedValue17, composer4, 3072);
            String str12 = zAreEqual ? "وضوح و شارپنس" : "Sharpen";
            float fEnhanceStudioScreen$lambda$21 = EnhanceStudioScreen$lambda$21(mutableFloatState5);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo4 = RangesKt.rangeTo(f, 1.0f);
            ComposerKt.sourceInformationMarkerStart(composer4, 1069210880, str7);
            Object objRememberedValue18 = composer4.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$8$0(mutableFloatState5, ((Float) obj).floatValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue18);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            EnhanceSlider(str12, fEnhanceStudioScreen$lambda$21, closedFloatingPointRangeRangeTo4, (Function1) objRememberedValue18, composer4, 3072);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer4, i7, str8);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically, composer4, 54);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer4, modifierFillMaxWidth$default2);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str9);
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor5);
            } else {
                composer4.useNode();
            }
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer4);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            String str13 = str2;
            ComposerKt.sourceInformationMarkerStart(composer4, i6, str13);
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -401920159, "C349@16000L72,350@16133L16,350@16089L61:VisionEnhanceTtsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(zAreEqual ? "افزایش رزولوشن (1.5x)" : "Upscale Resolution (1.5x)", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer4, 0, 0, 262142);
            boolean zEnhanceStudioScreen$lambda$24 = EnhanceStudioScreen$lambda$24(mutableState3);
            ComposerKt.sourceInformationMarkerStart(composer4, 541228284, str7);
            Object objRememberedValue19 = composer4.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$9$0$0(mutableState3, ((Boolean) obj).booleanValue());
                    }
                };
                composer4.updateRememberedValue(objRememberedValue19);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            SwitchKt.Switch(zEnhanceStudioScreen$lambda$24, (Function1) objRememberedValue19, null, null, false, null, null, composer4, 48, 124);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            composer4.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ComposerKt.sourceInformationMarkerEnd(composer4);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer4, i7, str8);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer4, 6);
            ComposerKt.sourceInformationMarkerStart(composer4, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer4, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer4.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer4, modifierFillMaxWidth$default3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer4, -553112988, str9);
            if (!(composer4.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer4.startReusableNode();
            if (composer4.getInserting()) {
                composer4.createNode(constructor6);
            } else {
                composer4.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer4);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer4, 1456264949, str13);
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer4, -1011472596, "C358@16374L78,361@16606L245,357@16336L515,367@16914L56,370@17169L257,366@16868L558:VisionEnhanceTtsScreens.kt#2thlc2");
            boolean z4 = EnhanceStudioScreen$lambda$6(mutableState2) != null;
            Modifier modifierTestTag = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "enhance_save_button");
            ComposerKt.sourceInformationMarkerStart(composer4, -725364605, str7);
            int i8 = i5 & 14;
            if (i8 != 4) {
                if ((i5 & 8) != 0) {
                    radinViewModel2 = viewModel;
                    if (composer4.changedInstance(radinViewModel2)) {
                    }
                    objRememberedValue = composer4.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda9
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$0$0(mutableState2, radinViewModel2);
                            }
                        };
                        composer4.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    radinViewModel = viewModel;
                    ButtonKt.Button((Function0) objRememberedValue, modifierTestTag, z4, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1527387003, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$1(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer4, 54), composer4, 805306368, 504);
                    if (EnhanceStudioScreen$lambda$3(mutableState) != null || (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading)) {
                        z2 = false;
                    } else {
                        z2 = true;
                    }
                    Modifier modifierTestTag2 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "enhance_ai_restore_button");
                    ComposerKt.sourceInformationMarkerStart(composer4, -725347347, str7);
                    if (i8 != 4 || ((i5 & 8) != 0 && composer4.changedInstance(radinViewModel))) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    objRememberedValue2 = composer4.rememberedValue();
                    if (!z3 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda12
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$2$0(mutableState, radinViewModel);
                            }
                        };
                        composer4.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer4);
                    ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierTestTag2, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(463163587, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$3(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer4, 54), composer4, 805306368, 504);
                    composer2 = composer4;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading) {
                        composer2.startReplaceGroup(-1212456313);
                        ComposerKt.sourceInformation(composer2, "378@17512L491");
                        Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                        Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str8);
                        MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(center, centerVertically2, composer2, 54);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                        CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
                        constructor = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str9);
                        if (!(composer2.getApplier() instanceof Applier)) {
                            ComposablesKt.invalidApplier();
                        }
                        composer2.startReusableNode();
                        if (composer2.getInserting()) {
                            composer2.createNode(constructor);
                        } else {
                            composer2.useNode();
                        }
                        Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer2);
                        Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str13);
                        RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -136072167, "C383@17745L80,384@17846L39,385@17906L79:VisionEnhanceTtsScreens.kt#2thlc2");
                        ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composer2, 6, 60);
                        SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer2, 6);
                        if (zAreEqual) {
                            str5 = "در حال ترمیم هوشمند با Gemini...";
                        } else {
                            str5 = "Running AI restore...";
                        }
                        TextKt.m3156TextNvy7gAk(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
                        composer2 = composer2;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                    } else if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Error) {
                        composer2.startReplaceGroup(-1211906311);
                        ComposerKt.sourceInformation(composer2, "388@18150L11,388@18079L89");
                        ToolResultState toolResultStateEnhanceStudioScreen$lambda$2 = EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                        Intrinsics.checkNotNull(toolResultStateEnhanceStudioScreen$lambda$2, "null cannot be cast to non-null type com.example.viewmodel.ToolResultState.Error");
                        TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateEnhanceStudioScreen$lambda$2).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262138);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-1211790030);
                        composer2.endReplaceGroup();
                    }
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
                } else {
                    radinViewModel2 = viewModel;
                }
                z = false;
                objRememberedValue = composer4.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$0$0(mutableState2, radinViewModel2);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$0$0(mutableState2, radinViewModel2);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                radinViewModel = viewModel;
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag, z4, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1527387003, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$1(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer4, 54), composer4, 805306368, 504);
                if (EnhanceStudioScreen$lambda$3(mutableState) != null) {
                    z2 = false;
                } else {
                    z2 = false;
                }
                Modifier modifierTestTag3 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "enhance_ai_restore_button");
                ComposerKt.sourceInformationMarkerStart(composer4, -725347347, str7);
                if (i8 != 4) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                objRememberedValue2 = composer4.rememberedValue();
                if (!z3) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$2$0(mutableState, radinViewModel);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$2$0(mutableState, radinViewModel);
                        }
                    };
                    composer4.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer4);
                ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierTestTag3, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(463163587, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$3(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer4, 54), composer4, 805306368, 504);
                composer2 = composer4;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading) {
                    composer2.startReplaceGroup(-1212456313);
                    ComposerKt.sourceInformation(composer2, "378@17512L491");
                    Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical center2 = Arrangement.INSTANCE.getCenter();
                    Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                    ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str8);
                    MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(center2, centerVertically3, composer2, 54);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default5);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str9);
                    if (!(composer2.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composer2.startReusableNode();
                    if (composer2.getInserting()) {
                        composer2.createNode(constructor);
                    } else {
                        composer2.useNode();
                    }
                    Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composer2);
                    Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str13);
                    RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, -136072167, "C383@17745L80,384@17846L39,385@17906L79:VisionEnhanceTtsScreens.kt#2thlc2");
                    ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composer2, 6, 60);
                    SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer2, 6);
                    if (zAreEqual) {
                        str5 = "در حال ترمیم هوشمند با Gemini...";
                    } else {
                        str5 = "Running AI restore...";
                    }
                    TextKt.m3156TextNvy7gAk(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
                    composer2 = composer2;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endReplaceGroup();
                } else if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Error) {
                    composer2.startReplaceGroup(-1211906311);
                    ComposerKt.sourceInformation(composer2, "388@18150L11,388@18079L89");
                    ToolResultState toolResultStateEnhanceStudioScreen$lambda$3 = EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                    Intrinsics.checkNotNull(toolResultStateEnhanceStudioScreen$lambda$3, "null cannot be cast to non-null type com.example.viewmodel.ToolResultState.Error");
                    TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateEnhanceStudioScreen$lambda$3).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262138);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-1211790030);
                    composer2.endReplaceGroup();
                }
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
            } else {
                radinViewModel2 = viewModel;
            }
            z = true;
            objRememberedValue = composer4.rememberedValue();
            if (!z) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$0$0(mutableState2, radinViewModel2);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$0$0(mutableState2, radinViewModel2);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            radinViewModel = viewModel;
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag, z4, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1527387003, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda10
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$1(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, 805306368, 504);
            if (EnhanceStudioScreen$lambda$3(mutableState) != null) {
                z2 = false;
            } else {
                z2 = false;
            }
            Modifier modifierTestTag4 = TestTagKt.testTag(RowScope.weight$default(rowScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), "enhance_ai_restore_button");
            ComposerKt.sourceInformationMarkerStart(composer4, -725347347, str7);
            if (i8 != 4) {
                z3 = true;
            } else {
                z3 = true;
            }
            objRememberedValue2 = composer4.rememberedValue();
            if (!z3) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$2$0(mutableState, radinViewModel);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$2$0(mutableState, radinViewModel);
                    }
                };
                composer4.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer4);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, modifierTestTag4, z2, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(463163587, true, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$10$3(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, 805306368, 504);
            composer2 = composer4;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading) {
                composer2.startReplaceGroup(-1212456313);
                ComposerKt.sourceInformation(composer2, "378@17512L491");
                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center3 = Arrangement.INSTANCE.getCenter();
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str8);
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(center3, centerVertically4, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default6);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str9);
                if (!(composer2.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer2.startReusableNode();
                if (composer2.getInserting()) {
                    composer2.createNode(constructor);
                } else {
                    composer2.useNode();
                }
                Composer composerM4432constructorimpl8 = Updater.m4432constructorimpl(composer2);
                Updater.m4440setimpl(composerM4432constructorimpl8, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, str13);
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, -136072167, "C383@17745L80,384@17846L39,385@17906L79:VisionEnhanceTtsScreens.kt#2thlc2");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composer2, 6, 60);
                SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer2, 6);
                if (zAreEqual) {
                    str5 = "در حال ترمیم هوشمند با Gemini...";
                } else {
                    str5 = "Running AI restore...";
                }
                TextKt.m3156TextNvy7gAk(str5, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262142);
                composer2 = composer2;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else if (EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Error) {
                composer2.startReplaceGroup(-1211906311);
                ComposerKt.sourceInformation(composer2, "388@18150L11,388@18079L89");
                ToolResultState toolResultStateEnhanceStudioScreen$lambda$4 = EnhanceStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                Intrinsics.checkNotNull(toolResultStateEnhanceStudioScreen$lambda$4, "null cannot be cast to non-null type com.example.viewmodel.ToolResultState.Error");
                TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateEnhanceStudioScreen$lambda$4).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262138);
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-1211790030);
                composer2.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$30(radinViewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Bitmap EnhanceStudioScreen$lambda$3(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final Bitmap EnhanceStudioScreen$lambda$6(MutableState<Bitmap> mutableState) {
        return mutableState.getValue();
    }

    private static final float EnhanceStudioScreen$lambda$9(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EnhanceStudioScreen$lambda$12(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EnhanceStudioScreen$lambda$15(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EnhanceStudioScreen$lambda$18(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final float EnhanceStudioScreen$lambda$21(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean EnhanceStudioScreen$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void EnhanceStudioScreen$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$26$0(CoroutineScope coroutineScope, Context context, MutableState mutableState, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, MutableFloatState mutableFloatState3, MutableFloatState mutableFloatState4, MutableState mutableState2, MutableState mutableState3, Uri uri) {
        if (uri != null) {
            BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new VisionEnhanceTtsScreensKt$EnhanceStudioScreen$picker$1$1$1(context, uri, mutableState, mutableFloatState, mutableFloatState2, mutableFloatState3, mutableFloatState4, mutableState2, mutableState3, null), 3, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$0(MutableState mutableState, MutableState mutableState2, final MutableFloatState mutableFloatState, RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C:VisionEnhanceTtsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-235292299, i, -1, "com.example.ui.screens.EnhanceStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:289)");
            }
            Bitmap bitmapEnhanceStudioScreen$lambda$3 = EnhanceStudioScreen$lambda$3(mutableState);
            Bitmap bitmapEnhanceStudioScreen$lambda$6 = EnhanceStudioScreen$lambda$6(mutableState2);
            if (bitmapEnhanceStudioScreen$lambda$3 == null || bitmapEnhanceStudioScreen$lambda$6 == null) {
                composer.startReplaceGroup(-205132374);
                ComposerKt.sourceInformation(composer, "307@13720L571");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical center = Arrangement.INSTANCE.getCenter();
                Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(center, centerHorizontally, composer, 54);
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
                Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -129258448, "C312@13977L113,313@14115L40,314@14180L89:VisionEnhanceTtsScreens.kt#2thlc2");
                IconKt.m2604Iconww6aTOc(AutoFixHighKt.getAutoFixHigh(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(44.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
                TextKt.m3156TextNvy7gAk(z ? "یک عکس برای بهبود وضوح و نور انتخاب کنید" : "Pick a photo to enhance", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-206095203);
                ComposerKt.sourceInformation(composer, "292@12738L936");
                Modifier modifierClipToBounds = ClipKt.clipToBounds(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierClipToBounds);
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
                Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer, -1773500117, "C293@12832L39,294@12909L37,295@13013L639,295@12971L681:VisionEnhanceTtsScreens.kt#2thlc2");
                ComposerKt.sourceInformationMarkerStart(composer, 1328263293, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
                boolean zChanged = composer.changed(bitmapEnhanceStudioScreen$lambda$3);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = AndroidImageBitmap_androidKt.asImageBitmap(bitmapEnhanceStudioScreen$lambda$3);
                    composer.updateRememberedValue(objRememberedValue);
                }
                final ImageBitmap imageBitmap = (ImageBitmap) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerStart(composer, 1328265755, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
                boolean zChanged2 = composer.changed(bitmapEnhanceStudioScreen$lambda$6);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = AndroidImageBitmap_androidKt.asImageBitmap(bitmapEnhanceStudioScreen$lambda$6);
                    composer.updateRememberedValue(objRememberedValue2);
                }
                final ImageBitmap imageBitmap2 = (ImageBitmap) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierFillMaxSize$default2 = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                ComposerKt.sourceInformationMarkerStart(composer, 1328269685, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(imageBitmap2) | composer.changedInstance(imageBitmap);
                Object objRememberedValue3 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda36
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return VisionEnhanceTtsScreensKt.EnhanceStudioScreen$lambda$29$0$0$0$2$0(imageBitmap2, mutableFloatState, imageBitmap, (DrawScope) obj);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                CanvasKt.Canvas(modifierFillMaxSize$default2, (Function1) objRememberedValue3, composer, 6);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$0$0$2$0(ImageBitmap imageBitmap, MutableFloatState mutableFloatState, ImageBitmap imageBitmap2, DrawScope Canvas) throws Throwable {
        long j;
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jCoerceAtLeast = (((long) RangesKt.coerceAtLeast((int) Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() >> 32)), 1)) << 32) | (((long) RangesKt.coerceAtLeast((int) Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() & 4294967295L)), 1)) & 4294967295L);
        DrawScope.m5869drawImageAZ2fEMs$default(Canvas, imageBitmap, 0L, 0L, 0L, IntSize.m8290constructorimpl(jCoerceAtLeast), 0.0f, null, null, 0, 0, PointerIconCompat.TYPE_CELL, null);
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() >> 32)) * EnhanceStudioScreen$lambda$9(mutableFloatState);
        float fIntBitsToFloat2 = Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() & 4294967295L));
        int iM5301getIntersectrtfAjoo = ClipOp.INSTANCE.m5301getIntersectrtfAjoo();
        DrawContext drawContext = Canvas.getDrawContext();
        long jMo5807getSizeNHjbRc = drawContext.mo5807getSizeNHjbRc();
        drawContext.getCanvas().save();
        try {
            drawContext.getTransform().mo5810clipRectN_I0leg(0.0f, 0.0f, fIntBitsToFloat, fIntBitsToFloat2, iM5301getIntersectrtfAjoo);
            try {
                DrawScope.m5869drawImageAZ2fEMs$default(Canvas, imageBitmap2, 0L, 0L, 0L, IntSize.m8290constructorimpl(jCoerceAtLeast), 0.0f, null, null, 0, 0, PointerIconCompat.TYPE_CELL, null);
                drawContext.getCanvas().restore();
                drawContext.mo5808setSizeuvyYCjk(jMo5807getSizeNHjbRc);
                float fIntBitsToFloat3 = Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() >> 32)) * EnhanceStudioScreen$lambda$9(mutableFloatState);
                long jM5349getWhite0d7_KjU = Color.INSTANCE.m5349getWhite0d7_KjU();
                long jM5059constructorimpl = Offset.m5059constructorimpl((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(0.0f)) & 4294967295L));
                float fIntBitsToFloat4 = Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() & 4294967295L));
                DrawScope.m5872drawLineNGM6Ib0$default(Canvas, jM5349getWhite0d7_KjU, jM5059constructorimpl, Offset.m5059constructorimpl((((long) Float.floatToRawIntBits(fIntBitsToFloat3)) << 32) | (((long) Float.floatToRawIntBits(fIntBitsToFloat4)) & 4294967295L)), 4.0f, 0, null, 0.0f, null, 0, 496, null);
                return Unit.INSTANCE;
            } catch (Throwable th) {
                th = th;
                drawContext = drawContext;
                j = jMo5807getSizeNHjbRc;
                drawContext.getCanvas().restore();
                drawContext.mo5808setSizeuvyYCjk(j);
                throw th;
            }
        } catch (Throwable th2) {
            th = th2;
            j = jMo5807getSizeNHjbRc;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$2$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$3$0(ManagedActivityResultLauncher managedActivityResultLauncher) {
        managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$4(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C334@15146L53,335@15216L39,336@15272L50:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1105572926, i, -1, "com.example.ui.screens.EnhanceStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:334)");
            }
            IconKt.m2604Iconww6aTOc(androidx.compose.material.icons.outlined.ImageKt.getImage(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "انتخاب تصویر" : "Choose Image", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$5$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$6$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$7$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$8$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$9$0$0(MutableState mutableState, boolean z) {
        EnhanceStudioScreen$lambda$25(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$10$0$0(MutableState mutableState, RadinViewModel radinViewModel) {
        Bitmap bitmapEnhanceStudioScreen$lambda$6 = EnhanceStudioScreen$lambda$6(mutableState);
        if (bitmapEnhanceStudioScreen$lambda$6 != null) {
            radinViewModel.saveEnhancedToLibrary(bitmapEnhanceStudioScreen$lambda$6, "Enhanced Photo");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$10$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C362@16628L89,363@16738L39,364@16798L35:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1527387003, i, -1, "com.example.ui.screens.EnhanceStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:362)");
            }
            IconKt.m2604Iconww6aTOc(DownloadKt.getDownload(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ذخیره" : "Save", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$10$2$0(MutableState mutableState, RadinViewModel radinViewModel) {
        Bitmap bitmapEnhanceStudioScreen$lambda$3 = EnhanceStudioScreen$lambda$3(mutableState);
        if (bitmapEnhanceStudioScreen$lambda$3 != null) {
            radinViewModel.runAiSuperRestore(bitmapEnhanceStudioScreen$lambda$3);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EnhanceStudioScreen$lambda$29$0$10$3(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C371@17191L92,372@17304L39,373@17364L44:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(463163587, i, -1, "com.example.ui.screens.EnhanceStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:371)");
            }
            IconKt.m2604Iconww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ترمیم AI" : "AI Restore", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void EnhanceSlider(final String str, final float f, final ClosedFloatingPointRange<Float> closedFloatingPointRange, final Function1<? super Float, Unit> function1, Composer composer, final int i) {
        String str2;
        int i2;
        float f2;
        ClosedFloatingPointRange<Float> closedFloatingPointRange2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1580467120);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EnhanceSlider)N(label,value,range,onChange)402@18415L413:VisionEnhanceTtsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            str2 = str;
            i2 = (composerStartRestartGroup.changed(str2) ? 4 : 2) | i;
        } else {
            str2 = str;
            i2 = i;
        }
        if ((i & 48) == 0) {
            f2 = f;
            i2 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
        } else {
            f2 = f;
        }
        if ((i & 384) == 0) {
            closedFloatingPointRange2 = closedFloatingPointRange;
            i2 |= composerStartRestartGroup.changed(closedFloatingPointRange2) ? 256 : 128;
        } else {
            closedFloatingPointRange2 = closedFloatingPointRange;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1580467120, i2, -1, "com.example.ui.screens.EnhanceSlider (VisionEnhanceTtsScreens.kt:401)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1799937303, "C403@18432L314,407@18755L67:VisionEnhanceTtsScreens.kt#2thlc2");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 295690417, "C404@18570L10,404@18536L56,405@18662L10,405@18707L11,405@18605L131:VisionEnhanceTtsScreens.kt#2thlc2");
            composer2 = composerStartRestartGroup;
            TextKt.m3156TextNvy7gAk(str2, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composer2, i2 & 14, 0, 131070);
            StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
            String str3 = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(f2)}, 1));
            Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
            TextKt.m3156TextNvy7gAk(str3, null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), composer2, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SliderKt.Slider(f2, function1, null, false, closedFloatingPointRange2, 0, null, null, null, composer2, ((i2 >> 3) & 14) | ((i2 >> 6) & 112) | ((i2 << 6) & 57344), 492);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return VisionEnhanceTtsScreensKt.EnhanceSlider$lambda$1(str, f, closedFloatingPointRange, function1, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public static final void TtsStudioScreen(RadinViewModel radinViewModel, Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Object obj;
        final MutableState mutableState;
        final MutableState mutableState2;
        final MutableFloatState mutableFloatState;
        final MutableFloatState mutableFloatState2;
        final State state;
        Object obj2;
        final MutableState mutableState3;
        Object obj3;
        final MutableState mutableState4;
        final MutableState mutableState5;
        final RadinViewModel viewModel = radinViewModel;
        final Function0<Unit> onBack = function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(7288375);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(TtsStudioScreen)N(viewModel,onBack)416@18928L28,417@18988L7,418@19035L29,419@19112L29,421@19216L7,423@19241L31,424@19294L46,425@19357L52,426@19427L53,427@19504L34,428@19559L40,433@19706L11,430@19605L5634:VisionEnhanceTtsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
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
                ComposerKt.traceEventStart(7288375, i2, -1, "com.example.ui.screens.TtsStudioScreen (VisionEnhanceTtsScreens.kt:415)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getTts().isSpeaking(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(TtsStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585793482, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState6 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585791771, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(TtsStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585789749, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = PrimitiveSnapshotStateKt.mutableFloatStateOf(TtsStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoiceRate());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableFloatState mutableFloatState3 = (MutableFloatState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585787508, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = PrimitiveSnapshotStateKt.mutableFloatStateOf(TtsStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getVoicePitch());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableFloatState mutableFloatState4 = (MutableFloatState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585785063, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1585783297, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                obj = null;
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                obj = null;
            }
            MutableState mutableState9 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i3 = i2;
            Modifier modifierNavigationBarsPadding = WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, obj), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null)));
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -219795974, "C437@19817L224,446@20154L21,443@20051L5182:VisionEnhanceTtsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "تبدیل متن به صدا" : "Text to Speech", zAreEqual ? "پخش زنده و خروجی WAV" : "Live Narration & WAV Export", onBack, null, null, composerStartRestartGroup, (i3 << 3) & 896, 24);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1421606535, "C452@20391L13,453@20430L85,450@20310L379,459@20703L479,472@21272L13,472@21196L89,473@21379L14,473@21298L95,475@21407L2265,543@25182L41:VisionEnhanceTtsScreens.kt#2thlc2");
            String strTtsStudioScreen$lambda$3 = TtsStudioScreen$lambda$3(mutableState6);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "tts_text_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 877139960, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                objRememberedValue7 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$0$0(mutableState, (String) obj4);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                mutableState = mutableState6;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strTtsStudioScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue7, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1341419407, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$1(zAreEqual, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 5, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 1573296, 805306368, 0, 5767096);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1685554219, "C462@20869L20,460@20777L186,467@21072L20,465@20980L188:VisionEnhanceTtsScreens.kt#2thlc2");
            boolean zAreEqual2 = Intrinsics.areEqual(TtsStudioScreen$lambda$6(mutableState7), "fa");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1301296133, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                mutableState2 = mutableState7;
                objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$2$0$0(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            } else {
                mutableState2 = mutableState7;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue8, ComposableSingletons$VisionEnhanceTtsScreensKt.INSTANCE.m8745getLambda$168711532$app(), null, false, null, null, null, null, null, null, null, composerStartRestartGroup, 432, 0, 4088);
            boolean zAreEqual3 = Intrinsics.areEqual(TtsStudioScreen$lambda$6(mutableState2), "en");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1301289637, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda39
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$2$1$0(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ChipKt.FilterChip(zAreEqual3, (Function0) objRememberedValue9, ComposableSingletons$VisionEnhanceTtsScreensKt.INSTANCE.m8744getLambda$1589408643$app(), null, false, null, null, null, null, null, null, null, composerStartRestartGroup, 432, 0, 4088);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String str = zAreEqual ? "سرعت خواندن" : "Speech Rate";
            float fTtsStudioScreen$lambda$9 = TtsStudioScreen$lambda$9(mutableFloatState3);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo = RangesKt.rangeTo(0.5f, 2.0f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 877168152, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                mutableFloatState = mutableFloatState3;
                objRememberedValue10 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$3$0(mutableFloatState, ((Float) obj4).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            } else {
                mutableFloatState = mutableFloatState3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableState mutableState10 = mutableState2;
            final MutableState mutableState11 = mutableState;
            final MutableFloatState mutableFloatState5 = mutableFloatState;
            EnhanceSlider(str, fTtsStudioScreen$lambda$9, closedFloatingPointRangeRangeTo, (Function1) objRememberedValue10, composerStartRestartGroup, 3072);
            String str2 = zAreEqual ? "زیر و بمی صدا (Pitch)" : "Pitch";
            float fTtsStudioScreen$lambda$12 = TtsStudioScreen$lambda$12(mutableFloatState4);
            ClosedFloatingPointRange<Float> closedFloatingPointRangeRangeTo2 = RangesKt.rangeTo(0.6f, 1.5f);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 877171577, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                mutableFloatState2 = mutableFloatState4;
                objRememberedValue11 = new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj4) {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$4$0(mutableFloatState2, ((Float) obj4).floatValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
            } else {
                mutableFloatState2 = mutableFloatState4;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final MutableFloatState mutableFloatState6 = mutableFloatState2;
            EnhanceSlider(str2, fTtsStudioScreen$lambda$12, closedFloatingPointRangeRangeTo2, (Function1) objRememberedValue11, composerStartRestartGroup, 3072);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1230725990, "C480@21603L163,486@21942L396,479@21565L773,496@22402L826,512@23408L250,495@22356L1302:VisionEnhanceTtsScreens.kt#2thlc2");
            boolean z = !StringsKt.isBlank(TtsStudioScreen$lambda$3(mutableState11)) || TtsStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(52.0f)), "tts_play_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1345773197, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2);
            int i4 = i3 & 14;
            boolean z2 = zChanged | (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel)));
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (z2 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                state = stateCollectAsStateWithLifecycle2;
                obj2 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$5$0$0(viewModel, state, mutableState11, mutableState10, mutableFloatState5, mutableFloatState6);
                    }
                };
                mutableState3 = mutableState11;
                composerStartRestartGroup.updateRememberedValue(obj2);
            } else {
                state = stateCollectAsStateWithLifecycle2;
                obj2 = objRememberedValue12;
                mutableState3 = mutableState11;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1880895456, r5, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$5$1(zAreEqual, state, (RowScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, composerStartRestartGroup, 54);
            boolean z3 = false;
            final boolean z4 = zAreEqual;
            ButtonKt.Button((Function0) obj2, modifierTestTag2, z, null, null, null, null, null, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, 805306368, 504);
            boolean z5 = (StringsKt.isBlank(TtsStudioScreen$lambda$3(mutableState3)) || TtsStudioScreen$lambda$15(mutableState8)) ? false : true;
            Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(52.0f)), "tts_export_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1345746966, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance = composerStartRestartGroup.changedInstance(context);
            if (i4 == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                z3 = true;
            }
            boolean zChanged2 = zChangedInstance | z3 | composerStartRestartGroup.changed(z4);
            Object objRememberedValue13 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                mutableState4 = mutableState8;
                mutableState5 = mutableState9;
                obj3 = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$5$2$0(context, viewModel, mutableState4, mutableState3, mutableState10, mutableFloatState5, mutableFloatState6, z4, mutableState5);
                    }
                };
                context = context;
                viewModel = viewModel;
                z4 = z4;
                composerStartRestartGroup.updateRememberedValue(obj3);
            } else {
                obj3 = objRememberedValue13;
                mutableState4 = mutableState8;
                mutableState5 = mutableState9;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            onBack = function0;
            ButtonKt.OutlinedButton((Function0) obj3, modifierTestTag3, z5, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1663656734, r7, new Function3() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj4, Object obj5, Object obj6) {
                    return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$5$3(z4, mutableState4, (RowScope) obj4, (Composer) obj5, ((Integer) obj6).intValue());
                }
            }, composerStartRestartGroup, r5), composerStartRestartGroup, 805306368, 504);
            composerStartRestartGroup = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final File fileTtsStudioScreen$lambda$18 = TtsStudioScreen$lambda$18(mutableState5);
            if (fileTtsStudioScreen$lambda$18 != null) {
                composerStartRestartGroup.startReplaceGroup(1424858806);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*522@23832L11,524@24012L1143,520@23726L1429");
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-335701415, true, new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj4, Object obj5) {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$6$0(context, fileTtsStudioScreen$lambda$18, radinExtraColors, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                composerStartRestartGroup = composerStartRestartGroup;
                Unit unit = Unit.INSTANCE;
                composerStartRestartGroup.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composerStartRestartGroup.startReplaceGroup(1424858805);
                composerStartRestartGroup.endReplaceGroup();
            }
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj4, Object obj5) {
                    return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$21(viewModel, onBack, i, (Composer) obj4, ((Integer) obj5).intValue());
                }
            });
        }
    }

    private static final String TtsStudioScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String TtsStudioScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final float TtsStudioScreen$lambda$9(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final float TtsStudioScreen$lambda$12(MutableFloatState mutableFloatState) {
        return mutableFloatState.getFloatValue();
    }

    private static final boolean TtsStudioScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void TtsStudioScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final File TtsStudioScreen$lambda$18(MutableState<File> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C453@20432L81:VisionEnhanceTtsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1341419407, i, -1, "com.example.ui.screens.TtsStudioScreen.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:453)");
            }
            TextKt.m3156TextNvy7gAk(z ? "متن را برای خواندن وارد کنید..." : "Enter text to narrate...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$2$0$0(MutableState mutableState) {
        mutableState.setValue("fa");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$2$1$0(MutableState mutableState) {
        mutableState.setValue("en");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$3$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$4$0(MutableFloatState mutableFloatState, float f) {
        mutableFloatState.setFloatValue(f);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$5$0$0(RadinViewModel radinViewModel, State state, MutableState mutableState, MutableState mutableState2, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2) {
        if (TtsStudioScreen$lambda$1(state)) {
            radinViewModel.getTts().stop();
        } else {
            TtsController.speak$default(radinViewModel.getTts(), TtsStudioScreen$lambda$3(mutableState), TtsStudioScreen$lambda$6(mutableState2), TtsStudioScreen$lambda$9(mutableFloatState), TtsStudioScreen$lambda$12(mutableFloatState2), null, null, 48, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$5$1(boolean z, State state, RowScope Button, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C487@21964L183,491@22168L39,492@22228L92:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1880895456, i, -1, "com.example.ui.screens.TtsStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:487)");
            }
            IconKt.m2604Iconww6aTOc(TtsStudioScreen$lambda$1(state) ? StopKt.getStop(Icons.Outlined.INSTANCE) : PlayArrowKt.getPlayArrow(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            if (TtsStudioScreen$lambda$1(state)) {
                str = z ? "توقف" : "Stop";
            } else {
                str = z ? "پخش صدا" : "Speak";
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$5$2$0(Context context, final RadinViewModel radinViewModel, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, MutableFloatState mutableFloatState, MutableFloatState mutableFloatState2, final boolean z, final MutableState mutableState4) {
        TtsStudioScreen$lambda$16(mutableState, true);
        radinViewModel.getTts().synthesizeToFile(TtsStudioScreen$lambda$3(mutableState2), MediaStorageHelper.INSTANCE.createAudioOutputFile(context, "radin_tts"), TtsStudioScreen$lambda$6(mutableState3), TtsStudioScreen$lambda$9(mutableFloatState), TtsStudioScreen$lambda$12(mutableFloatState2), new Function1() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$5$2$0$0(mutableState, radinViewModel, z, mutableState4, mutableState2, (Result) obj);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$5$2$0$0(MutableState mutableState, RadinViewModel radinViewModel, boolean z, MutableState mutableState2, MutableState mutableState3, Result result) {
        TtsStudioScreen$lambda$16(mutableState, false);
        Object value = result.getValue();
        if (Result.m9352isSuccessimpl(value)) {
            File file = (File) value;
            mutableState2.setValue(file);
            radinViewModel.recordAudioExportToLibrary(file, TtsStudioScreen$lambda$3(mutableState3));
            radinViewModel.showToast(z ? "فایل WAV در کتابخانه ذخیره شد" : "WAV saved to Library");
        }
        Throwable thM9348exceptionOrNullimpl = Result.m9348exceptionOrNullimpl(value);
        if (thM9348exceptionOrNullimpl != null) {
            String localizedMessage = thM9348exceptionOrNullimpl.getLocalizedMessage();
            if (localizedMessage == null) {
                localizedMessage = "Export failed";
            }
            radinViewModel.showToast(localizedMessage);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$5$3(boolean z, MutableState mutableState, RowScope OutlinedButton, Composer composer, int i) {
        String str;
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C513@23430L56,514@23507L39,515@23567L73:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1663656734, i, -1, "com.example.ui.screens.TtsStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:513)");
            }
            IconKt.m2604Iconww6aTOc(DownloadKt.getDownload(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            if (TtsStudioScreen$lambda$15(mutableState)) {
                str = "...";
            } else {
                str = z ? "ذخیره WAV" : "Save WAV";
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit TtsStudioScreen$lambda$20$0$6$0(final Context context, final File file, RadinExtraColors radinExtraColors, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C525@24034L1103:VisionEnhanceTtsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-335701415, i, -1, "com.example.ui.screens.TtsStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (VisionEnhanceTtsScreens.kt:525)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -114256200, "C530@24293L568,537@24911L60,537@24886L229:VisionEnhanceTtsScreens.kt#2thlc2");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically2, composer, 54);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -378972038, "C531@24427L78,532@24534L301:VisionEnhanceTtsScreens.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, radinExtraColors.m8900getAccent0d7_KjU(), composer, 48, 4);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor3);
            } else {
                composer.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1987401886, "C533@24613L10,533@24575L94,534@24784L10,534@24702L103:VisionEnhanceTtsScreens.kt#2thlc2");
            String name = file.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            TextKt.m3156TextNvy7gAk(name, null, 0L, null, 0L, null, FontWeight.INSTANCE.getSemiBold(), null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 1572864, 0, 131006);
            TextKt.m3156TextNvy7gAk(RangesKt.coerceAtLeast(file.length() / RealWebSocket.DEFAULT_MINIMUM_DEFLATE_SIZE, 1L) + " KB • WAV", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131070);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1112045327, "CC(remember):VisionEnhanceTtsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(file);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.VisionEnhanceTtsScreensKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return VisionEnhanceTtsScreensKt.TtsStudioScreen$lambda$20$0$6$0$0$1$0(context, file);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableSingletons$VisionEnhanceTtsScreensKt.INSTANCE.m8743getLambda$1080868541$app(), composer, 805306368, 510);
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
    public static final Unit TtsStudioScreen$lambda$20$0$6$0$0$1$0(Context context, File file) {
        MediaStorageHelper.shareFile$default(MediaStorageHelper.INSTANCE, context, file, "audio/wav", null, 8, null);
        return Unit.INSTANCE;
    }

    private static final RadinSettings VisionStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final ToolResultState VisionStudioScreen$lambda$1(State<? extends ToolResultState> state) {
        return state.getValue();
    }

    private static final RadinSettings EnhanceStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ToolResultState EnhanceStudioScreen$lambda$1(State<? extends ToolResultState> state) {
        return state.getValue();
    }

    private static final RadinSettings TtsStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final boolean TtsStudioScreen$lambda$1(State<Boolean> state) {
        return state.getValue().booleanValue();
    }
}
