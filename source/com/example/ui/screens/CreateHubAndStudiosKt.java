package com.example.ui.screens;

import android.content.Context;
import androidx.activity.compose.BackHandlerKt;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.material.icons.outlined.ChatBubbleOutlineKt;
import androidx.compose.material.icons.outlined.DocumentScannerKt;
import androidx.compose.material.icons.outlined.DownloadKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material.icons.outlined.InfoKt;
import androidx.compose.material.icons.outlined.MovieKt;
import androidx.compose.material.icons.outlined.MusicNoteKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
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
import androidx.compose.ui.graphics.AndroidImageBitmap_androidKt;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import com.example.R;
import com.example.data.local.RadinSettings;
import com.example.data.model.AppScreen;
import com.example.data.remote.ImageAspectOption;
import com.example.data.remote.ImageModelOption;
import com.example.data.remote.ImageSizeOption;
import com.example.ui.components.MarkdownRendererKt;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.util.MediaStorageHelper;
import com.example.viewmodel.RadinViewModel;
import com.example.viewmodel.ToolResultState;
import io.ktor.http.LinkHeader;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: CreateHubAndStudios.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u000e²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0015\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u0016\u001a\u00020\u0017X\u008a\u008e\u0002²\u0006\n\u0010\u0018\u001a\u00020\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001a\u001a\u00020\u001bX\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001c\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u000f\u001a\u00020\u0010X\u008a\u0084\u0002²\u0006\n\u0010\u0011\u001a\u00020\u0012X\u008a\u0084\u0002²\u0006\n\u0010\u0013\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010!\u001a\u00020\u0014X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u001eX\u008a\u008e\u0002²\u0006\n\u0010\"\u001a\u00020#X\u008a\u008e\u0002"}, d2 = {"CreateHubScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ImageStudioScreen", "VideoStudioScreen", "MusicStudioScreen", "app", "settings", "Lcom/example/data/local/RadinSettings;", "state", "Lcom/example/viewmodel/ToolResultState;", "prompt", "", "selectedStyle", "selectedModel", "Lcom/example/data/remote/ImageModelOption;", "selectedAspect", "Lcom/example/data/remote/ImageAspectOption;", "selectedSize", "Lcom/example/data/remote/ImageSizeOption;", "style", "duration", "", "ratio", "genre", "mood", "instrumental", ""}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class CreateHubAndStudiosKt {
    static final Unit CreateHubScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        CreateHubScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ImageStudioScreen$lambda$18(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        ImageStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit MusicStudioScreen$lambda$18(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        MusicStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit VideoStudioScreen$lambda$15(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        VideoStudioScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    public static final void CreateHubScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(321980930);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(CreateHubScreen)N(viewModel,onBack)90@4068L28,91@4136L29,93@4240L7,158@6704L11,155@6603L4501:CreateHubAndStudios.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321980930, i2, -1, "com.example.ui.screens.CreateHubScreen (CreateHubAndStudios.kt:89)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            boolean zAreEqual = Intrinsics.areEqual(CreateHubScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            ToolCard[] toolCardArr = new ToolCard[7];
            toolCardArr[0] = new ToolCard(ImageKt.getImage(Icons.Outlined.INSTANCE), zAreEqual ? "ساخت عکس" : "Text to Image", zAreEqual ? "تولید تصویر واقعی تا کیفیت 4K و ۸ نسبت تصویر" : "Generate images up to 4K & 8 ratios", AppScreen.STUDIO_IMAGE, "studio_card_image");
            toolCardArr[1] = new ToolCard(MovieKt.getMovie(Icons.Outlined.INSTANCE), zAreEqual ? "ساخت فیلم" : "Text to Video", zAreEqual ? "کارگردانی استوری\u200cبورد و پرامپت صحنه\u200cبه\u200cصحنه Veo" : "Scene storyboard & Veo video prompts", AppScreen.STUDIO_VIDEO, "studio_card_video");
            toolCardArr[2] = new ToolCard(MusicNoteKt.getMusicNote(Icons.Outlined.INSTANCE), zAreEqual ? "تولید موسیقی" : "AI Music", zAreEqual ? "آهنگ\u200cسازی، شعر، آکورد، BPM و ساختار قطعه" : "Lyrics, chords, BPM & music blueprint", AppScreen.STUDIO_MUSIC, "studio_card_music");
            toolCardArr[3] = new ToolCard(GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE), zAreEqual ? "تبدیل متن به صدا" : "Text to Speech", zAreEqual ? "گویندگی فارسی و انگلیسی با ذخیره WAV" : "Persian & English TTS + WAV export", AppScreen.STUDIO_TTS, "studio_card_tts");
            toolCardArr[4] = new ToolCard(AutoFixHighKt.getAutoFixHigh(Icons.Outlined.INSTANCE), zAreEqual ? "افزایش کیفیت عکس" : "AI Enhancer", zAreEqual ? "بهبود نور، شارپنس، مقایسه قبل/بعد و ارتقای هوشمند" : "Before/After slider & AI super-restore", AppScreen.STUDIO_ENHANCE, "studio_card_enhance");
            toolCardArr[5] = new ToolCard(DocumentScannerKt.getDocumentScanner(Icons.Outlined.INSTANCE), zAreEqual ? "تحلیل و مشاهده عکس" : "Image Vision", zAreEqual ? "شناسایی اشیا، OCR فارسی/انگلیسی و تحلیل نمودار" : "Object detection, OCR & chart reading", AppScreen.STUDIO_VISION, "studio_card_vision");
            toolCardArr[6] = new ToolCard(ChatBubbleOutlineKt.getChatBubbleOutline(Icons.Outlined.INSTANCE), zAreEqual ? "چت هوش مصنوعی" : "AI Chat", zAreEqual ? "گفتگوی چندنوبتی با سه حالت سرعت" : "Multi-turn chat with 3 speed modes", AppScreen.CHAT, "studio_card_chat");
            List<ToolCard> listListOf = CollectionsKt.listOf((Object[]) toolCardArr);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1740364772, "C162@6815L193,171@7121L21,168@7018L4080:CreateHubAndStudios.kt#2thlc2");
            int i3 = i2;
            RadinWidgetsKt.RadinSubScreenHeader("RADIN CREATE", zAreEqual ? "استودیوی ۷ ابزار هوش مصنوعی" : "7-Tool AI Creative Studio", onBack, null, null, composerStartRestartGroup, ((i2 << 3) & 896) | 6, 24);
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(ScrollKt.verticalScroll$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1786995562, "C175@7277L1770,252@11047L41:CreateHubAndStudios.kt#2thlc2");
            Modifier modifierM296borderxT4_qwU = BorderKt.m296borderxT4_qwU(ClipKt.clip(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(144.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f))), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f)));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM296borderxT4_qwU);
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
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 705572892, "C183@7607L64,182@7570L298,188@7885L325,197@8227L806:CreateHubAndStudios.kt#2thlc2");
            float f = 0.0f;
            androidx.compose.foundation.ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.radin_studio_hero_1798013591293, composerStartRestartGroup, 0), "RADIN CREATE Studio Hero", SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.0f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 25008, 104);
            BoxKt.Box(BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5259horizontalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(3640854290L)), Color.m5302boximpl(ColorKt.Color(1711474450))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 6);
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(boxScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getCenterStart()), Dp.m8124constructorimpl(20.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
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
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1646580524, "C204@8509L10,202@8410L234,207@8665L40,210@8921L10,208@8726L289:CreateHubAndStudios.kt#2thlc2");
            TextKt.m3156TextNvy7gAk("RADIN CREATE", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composerStartRestartGroup, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(4.0f)), composerStartRestartGroup, 6);
            TextKt.m3156TextNvy7gAk(zAreEqual ? "ایده را به تصویر، صدا، فیلم و تحلیل تبدیل کن" : "Transform ideas into visuals, voice, and media", null, ColorKt.Color(4291814143L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 384, 0, 131066);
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
            composerStartRestartGroup.startReplaceGroup(-1050678203);
            ComposerKt.sourceInformation(composerStartRestartGroup, "*219@9204L11,224@9513L207,229@9780L1240,217@9098L1922");
            for (final ToolCard toolCard : listListOf) {
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow();
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 678391294, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged = composerStartRestartGroup.changed(toolCard) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel)));
                Object objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda17
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.CreateHubScreen$lambda$1$0$1$0$0(toolCard, viewModel);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Composer composer2 = composerStartRestartGroup;
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue, 15, null), toolCard.getTag()), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-887445430, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda18
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.CreateHubScreen$lambda$1$0$1$1(radinExtraColors, toolCard, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12582912, 120);
                composerStartRestartGroup = composer2;
                f = 0.0f;
            }
            composerStartRestartGroup.endReplaceGroup();
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), composerStartRestartGroup, 6);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.CreateHubScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: compiled from: CreateHubAndStudios.kt */
    @Metadata(d1 = {"\u00001\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002*\u0001\u0000\b\u008a\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0005¢\u0006\u0004\b\n\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\bHÆ\u0003J\t\u0010\u0018\u001a\u00020\u0005HÆ\u0003J@\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u0005HÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0014\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010\u001e\u001a\u00020\u001fHÖ\u0081\u0004J\n\u0010 \u001a\u00020\u0005HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000f¨\u0006!"}, d2 = {"com/example/ui/screens/CreateHubAndStudiosKt$CreateHubScreen$ToolCard", "", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", LinkHeader.Parameters.Title, "", "subtitle", "screen", "Lcom/example/data/model/AppScreen;", "tag", "<init>", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/model/AppScreen;Ljava/lang/String;)V", "getIcon", "()Landroidx/compose/ui/graphics/vector/ImageVector;", "getTitle", "()Ljava/lang/String;", "getSubtitle", "getScreen", "()Lcom/example/data/model/AppScreen;", "getTag", "component1", "component2", "component3", "component4", "component5", "copy", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lcom/example/data/model/AppScreen;Ljava/lang/String;)Lcom/example/ui/screens/CreateHubAndStudiosKt$CreateHubScreen$ToolCard;", "equals", "", "other", "hashCode", "", "toString", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    public static final /* data */ class ToolCard {
        private final ImageVector icon;
        private final AppScreen screen;
        private final String subtitle;
        private final String tag;
        private final String title;

        public static /* synthetic */ ToolCard copy$default(ToolCard toolCard, ImageVector imageVector, String str, String str2, AppScreen appScreen, String str3, int i, Object obj) {
            if ((i & 1) != 0) {
                imageVector = toolCard.icon;
            }
            if ((i & 2) != 0) {
                str = toolCard.title;
            }
            if ((i & 4) != 0) {
                str2 = toolCard.subtitle;
            }
            if ((i & 8) != 0) {
                appScreen = toolCard.screen;
            }
            if ((i & 16) != 0) {
                str3 = toolCard.tag;
            }
            String str4 = str3;
            String str5 = str2;
            return toolCard.copy(imageVector, str, str5, appScreen, str4);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final ImageVector getIcon() {
            return this.icon;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final AppScreen getScreen() {
            return this.screen;
        }

        /* JADX INFO: renamed from: component5, reason: from getter */
        public final String getTag() {
            return this.tag;
        }

        public final ToolCard copy(ImageVector icon, String title, String subtitle, AppScreen screen, String tag) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(screen, "screen");
            Intrinsics.checkNotNullParameter(tag, "tag");
            return new ToolCard(icon, title, subtitle, screen, tag);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ToolCard)) {
                return false;
            }
            ToolCard toolCard = (ToolCard) other;
            return Intrinsics.areEqual(this.icon, toolCard.icon) && Intrinsics.areEqual(this.title, toolCard.title) && Intrinsics.areEqual(this.subtitle, toolCard.subtitle) && this.screen == toolCard.screen && Intrinsics.areEqual(this.tag, toolCard.tag);
        }

        public int hashCode() {
            return (((((((this.icon.hashCode() * 31) + this.title.hashCode()) * 31) + this.subtitle.hashCode()) * 31) + this.screen.hashCode()) * 31) + this.tag.hashCode();
        }

        public String toString() {
            return "ToolCard(icon=" + this.icon + ", title=" + this.title + ", subtitle=" + this.subtitle + ", screen=" + this.screen + ", tag=" + this.tag + ")";
        }

        public ToolCard(ImageVector icon, String title, String subtitle, AppScreen screen, String tag) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(subtitle, "subtitle");
            Intrinsics.checkNotNullParameter(screen, "screen");
            Intrinsics.checkNotNullParameter(tag, "tag");
            this.icon = icon;
            this.title = title;
            this.subtitle = subtitle;
            this.screen = screen;
            this.tag = tag;
        }

        public final ImageVector getIcon() {
            return this.icon;
        }

        public final String getTitle() {
            return this.title;
        }

        public final String getSubtitle() {
            return this.subtitle;
        }

        public final AppScreen getScreen() {
            return this.screen;
        }

        public final String getTag() {
            return this.tag;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateHubScreen$lambda$1$0$1$0$0(ToolCard toolCard, RadinViewModel radinViewModel) {
        if (toolCard.getScreen() == AppScreen.CHAT) {
            radinViewModel.navigateTo(AppScreen.CHAT, true);
        } else {
            RadinViewModel.navigateTo$default(radinViewModel, toolCard.getScreen(), false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit CreateHubScreen$lambda$1$0$1$1(RadinExtraColors radinExtraColors, ToolCard toolCard, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C230@9802L1200:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-887445430, i, -1, "com.example.ui.screens.CreateHubScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:230)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(14.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -922919543, "C235@10064L482,244@10571L409:CreateHubAndStudios.kt#2thlc2");
            Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(48.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f))), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
            Alignment center = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM285backgroundbw27NRU$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1624007450, "C242@10427L93:CreateHubAndStudios.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(toolCard.getIcon(), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -851220455, "C245@10676L10,245@10722L11,245@10640L104,246@10773L40,247@10881L10,247@10925L11,247@10842L112:CreateHubAndStudios.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(toolCard.getTitle(), null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), composer, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(2.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(toolCard.getSubtitle(), null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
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

    /* JADX WARN: Code duplicated, block: B:187:0x0b27  */
    /* JADX WARN: Code duplicated, block: B:190:0x0b76  */
    /* JADX WARN: Code duplicated, block: B:191:0x0bd1  */
    /* JADX WARN: Code duplicated, block: B:193:0x0bd7  */
    /* JADX WARN: Code duplicated, block: B:194:0x0c70  */
    /* JADX WARN: Code duplicated, block: B:196:0x0c7a  */
    /* JADX WARN: Code duplicated, block: B:197:0x0cdd  */
    /* JADX WARN: Code duplicated, block: B:200:0x0d20  */
    public static final void ImageStudioScreen(final RadinViewModel radinViewModel, Function0<Unit> function0, Composer composer, final int i) {
        Composer composer2;
        final RadinViewModel radinViewModel2;
        Object objRememberedValue;
        final MutableState mutableState;
        final MutableState mutableState2;
        MutableState mutableState3;
        final ToolResultState toolResultStateImageStudioScreen$lambda$1;
        int i2;
        final MutableState mutableState4;
        final MutableState mutableState5;
        final MutableState mutableState6;
        final RadinViewModel viewModel = radinViewModel;
        final Function0<Unit> onBack = function0;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(234217162);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ImageStudioScreen)N(viewModel,onBack)262@11206L28,263@11266L7,264@11290L24,265@11354L29,266@11425L29,268@11529L7,270@11556L31,271@11613L40,272@11679L57,273@11763L53,274@11841L52,281@12104L11,278@12003L9761:CreateHubAndStudios.kt#2thlc2");
        int i3 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(234217162, i3, -1, "com.example.ui.screens.ImageStudioScreen (CreateHubAndStudios.kt:261)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i3 & 112, 1);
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
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getImageGenState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(ImageStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1744407273, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1744409106, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Realistic", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            MutableState mutableState8 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1744411235, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ImageModelOption.NANO_BANANA, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            final MutableState mutableState9 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1744413919, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ImageAspectOption.SQUARE, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1744416414, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(ImageSizeOption.SIZE_1K, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            MutableState mutableState11 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List listListOf = CollectionsKt.listOf((Object[]) new String[]{"Realistic", "Cinematic", "3D Render", "Cartoon", "Digital Art", "Commercial"});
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -813297208, "C285@12215L169,294@12497L21,291@12394L9364:CreateHubAndStudios.kt#2thlc2");
            int i4 = i3;
            MutableState mutableState12 = mutableState10;
            MutableState mutableState13 = mutableState8;
            MutableState mutableState14 = mutableState11;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "ساخت عکس" : "Text to Image", ImageStudioScreen$lambda$9(mutableState9).getModelId(), onBack, null, null, composerStartRestartGroup, (i3 << 3) & 896, 24);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 261025406, "C300@12736L15,301@12777L75,298@12653L419,309@13149L10,309@13086L85,311@13242L21,310@13184L450,323@13723L10,323@13648L97,325@13816L21,324@13758L497,337@14340L10,337@14269L93,339@14433L21,338@14375L477,351@14935L10,351@14866L91,352@14970L363,363@15381L131,372@15843L215,362@15347L711,478@21707L41:CreateHubAndStudios.kt#2thlc2");
            String strImageStudioScreen$lambda$3 = ImageStudioScreen$lambda$3(mutableState7);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "image_prompt_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1377059571, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$0$0(mutableState7, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RoundedCornerShape roundedCornerShape = roundedCornerShapeM1377RoundedCornerShape0680j_4;
            MutableState mutableState15 = mutableState7;
            OutlinedTextFieldKt.OutlinedTextField(strImageStudioScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue8, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(393707396, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$1(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) roundedCornerShape, (TextFieldColors) null, composerStartRestartGroup, 1573296, 805306368, 0, 5767096);
            TextKt.m3156TextNvy7gAk(zAreEqual ? "سبک تصویر" : "Style", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Composer composer3 = composerStartRestartGroup;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierHorizontalScroll$default);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer3, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer3.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer3.startReusableNode();
            if (composer3.getInserting()) {
                composer3.createNode(constructor3);
            } else {
                composer3.useNode();
            }
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer3);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str = "C:CreateHubAndStudios.kt#2thlc2";
            ComposerKt.sourceInformationMarkerStart(composer3, -86611509, "C:CreateHubAndStudios.kt#2thlc2");
            composer3.startReplaceGroup(-279888367);
            ComposerKt.sourceInformation(composer3, "*317@13511L22,318@13567L12,315@13409L193");
            Iterator it = listListOf.iterator();
            while (it.hasNext()) {
                final String str2 = (String) it.next();
                boolean zAreEqual2 = Intrinsics.areEqual(ImageStudioScreen$lambda$6(mutableState13), str2);
                ComposerKt.sourceInformationMarkerStart(composer3, -1367874560, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged = composer3.changed(str2);
                Object objRememberedValue9 = composer3.rememberedValue();
                if (zChanged || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState13;
                    objRememberedValue9 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$2$0$0$0(str2, mutableState6);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue9);
                } else {
                    mutableState6 = mutableState13;
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                mutableState13 = mutableState6;
                Composer composer4 = composer3;
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue9, ComposableLambdaKt.rememberComposableLambda(1664851101, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$2$0$1(str2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer3, 54), null, false, null, null, null, null, null, null, null, composer4, 384, 0, 4088);
                str = str;
                composer3 = composer4;
                it = it;
                mutableState15 = mutableState15;
            }
            MutableState mutableState16 = mutableState15;
            String str3 = str;
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer5 = composer3;
            TextKt.m3156TextNvy7gAk(zAreEqual ? "مدل تولید تصویر" : "Image Model", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelLarge(), composer5, 0, 0, 131070);
            Composer composer6 = composer5;
            Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer6, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer6, 6);
            ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer6.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer6, modifierHorizontalScroll$default2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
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
            ComposerKt.sourceInformationMarkerStart(composer6, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer6, -226592077, str3);
            composer6.startReplaceGroup(2070901335);
            ComposerKt.sourceInformation(composer6, "*331@14101L21,332@14156L44,329@14000L223");
            Iterator<ImageModelOption> it2 = ImageModelOption.getEntries().iterator();
            while (it2.hasNext()) {
                final ImageModelOption next = it2.next();
                boolean z = ImageStudioScreen$lambda$9(mutableState9) == next;
                ComposerKt.sourceInformationMarkerStart(composer6, 2056510486, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged2 = composer6.changed(next.ordinal());
                Object objRememberedValue10 = composer6.rememberedValue();
                if (zChanged2 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$3$0$0$0(next, mutableState9);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                Composer composer7 = composer6;
                ChipKt.FilterChip(z, (Function0) objRememberedValue10, ComposableLambdaKt.rememberComposableLambda(227191348, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$3$0$1(zAreEqual, next, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer6, 54), null, false, null, null, null, null, null, null, null, composer7, 384, 0, 4088);
                composer6 = composer7;
                zAreEqual = zAreEqual;
            }
            final boolean z2 = zAreEqual;
            composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            Composer composer8 = composer6;
            TextKt.m3156TextNvy7gAk(z2 ? "نسبت تصویر" : "Aspect Ratio", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer6, 6).getLabelLarge(), composer8, 0, 0, 131070);
            Composer composer9 = composer8;
            Modifier modifierHorizontalScroll$default3 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer9, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer9, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer9, 6);
            ComposerKt.sourceInformationMarkerStart(composer9, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer9, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer9.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer9, modifierHorizontalScroll$default3);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer9, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer9.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer9.startReusableNode();
            if (composer9.getInserting()) {
                composer9.createNode(constructor5);
            } else {
                composer9.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer9);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer9, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer9, 1919973768, str3);
            composer9.startReplaceGroup(1585956097);
            ComposerKt.sourceInformation(composer9, "*345@14722L23,346@14779L18,343@14619L201");
            for (Iterator<ImageAspectOption> it3 = ImageAspectOption.getEntries().iterator(); it3.hasNext(); it3 = it3) {
                final ImageAspectOption next2 = it3.next();
                boolean z3 = ImageStudioScreen$lambda$12(mutableState12) == next2;
                ComposerKt.sourceInformationMarkerStart(composer9, 40106056, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged3 = composer9.changed(next2.ordinal());
                Object objRememberedValue11 = composer9.rememberedValue();
                if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState12;
                    objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$4$0$0$0(next2, mutableState5);
                        }
                    };
                    composer9.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState5 = mutableState12;
                }
                ComposerKt.sourceInformationMarkerEnd(composer9);
                Composer composer10 = composer9;
                ChipKt.FilterChip(z3, (Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-1085926274, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$4$0$1(next2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer9, 54), null, false, null, null, null, null, null, null, null, composer10, 384, 0, 4088);
                mutableState12 = mutableState5;
                composer9 = composer10;
            }
            final MutableState mutableState17 = mutableState12;
            composer9.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            composer9.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            ComposerKt.sourceInformationMarkerEnd(composer9);
            Composer composer11 = composer9;
            TextKt.m3156TextNvy7gAk(z2 ? "وضوح خروجی" : "Resolution", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer9, 6).getLabelLarge(), composer11, 0, 0, 131070);
            Composer composer12 = composer11;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_8 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer12, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_8, Alignment.INSTANCE.getTop(), composer12, 6);
            ComposerKt.sourceInformationMarkerStart(composer12, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            boolean z4 = false;
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer12, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer12.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer12, companion);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer12, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer12.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer12.startReusableNode();
            if (composer12.getInserting()) {
                composer12.createNode(constructor6);
            } else {
                composer12.useNode();
            }
            Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer12);
            Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer12, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer12, -228427249, str3);
            composer12.startReplaceGroup(1101010780);
            ComposerKt.sourceInformation(composer12, "*356@15205L21,357@15260L18,354@15104L197");
            Iterator<ImageSizeOption> it4 = ImageSizeOption.getEntries().iterator();
            while (it4.hasNext()) {
                final ImageSizeOption next3 = it4.next();
                boolean z5 = ImageStudioScreen$lambda$15(mutableState14) == next3;
                ComposerKt.sourceInformationMarkerStart(composer12, 468520540, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged4 = composer12.changed(next3.ordinal());
                Object objRememberedValue12 = composer12.rememberedValue();
                if (zChanged4 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    mutableState4 = mutableState14;
                    objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$5$0$0$0(next3, mutableState4);
                        }
                    };
                    composer12.updateRememberedValue(objRememberedValue12);
                } else {
                    mutableState4 = mutableState14;
                }
                ComposerKt.sourceInformationMarkerEnd(composer12);
                Composer composer13 = composer12;
                ChipKt.FilterChip(z5, (Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(432471956, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$5$0$1(next3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer12, 54), null, false, null, null, null, null, null, null, null, composer13, 384, 0, 4088);
                mutableState14 = mutableState4;
                composer12 = composer13;
            }
            final MutableState mutableState18 = mutableState14;
            composer12.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            composer12.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            ComposerKt.sourceInformationMarkerEnd(composer12);
            boolean z6 = (StringsKt.isBlank(ImageStudioScreen$lambda$3(mutableState16)) || (ImageStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading)) ? false : true;
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(52.0f)), "generate_image_button");
            ComposerKt.sourceInformationMarkerStart(composer12, -1376974815, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            if ((i4 & 14) != 4) {
                radinViewModel2 = radinViewModel;
                if ((i4 & 8) != 0 && composer12.changedInstance(radinViewModel2)) {
                }
                objRememberedValue = composer12.rememberedValue();
                if (!z4 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState9;
                    final MutableState mutableState19 = mutableState13;
                    mutableState2 = mutableState16;
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda51
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$6$0(radinViewModel2, mutableState2, mutableState19, mutableState, mutableState17, mutableState18);
                        }
                    };
                    mutableState3 = mutableState17;
                    composer12.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState3 = mutableState17;
                    mutableState = mutableState9;
                    mutableState2 = mutableState16;
                }
                ComposerKt.sourceInformationMarkerEnd(composer12);
                Composer composer14 = composer12;
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z6, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1454429806, r2, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$7(z2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer12, 54), composer14, 805306416, 496);
                composer2 = composer14;
                toolResultStateImageStudioScreen$lambda$1 = ImageStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                    composer2.startReplaceGroup(264258240);
                    ComposerKt.sourceInformation(composer2, "382@16277L11,384@16392L831,380@16163L1060");
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, 0), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(952370091, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda53
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$8(radinExtraColors, z2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, 12582918, 120);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                    i2 = 6;
                    viewModel = radinViewModel;
                    onBack = function0;
                } else if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.ImageSuccess) {
                    composer2.startReplaceGroup(265481934);
                    ComposerKt.sourceInformation(composer2, "403@17429L11,407@17675L3310,401@17315L3670");
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f));
                    long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow();
                    Modifier modifierM296borderxT4_qwU = BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, r5), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)));
                    RoundedCornerShape roundedCornerShape2 = roundedCornerShapeM1377RoundedCornerShape0680j_6;
                    final MutableState mutableState20 = mutableState2;
                    final MutableState mutableState21 = mutableState;
                    final MutableState mutableState22 = mutableState13;
                    final MutableState mutableState23 = mutableState3;
                    Function2 function2 = new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9(toolResultStateImageStudioScreen$lambda$1, coroutineScope, context, radinViewModel, z2, mutableState20, mutableState22, mutableState21, mutableState23, mutableState18, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    viewModel = radinViewModel;
                    onBack = function0;
                    SurfaceKt.m3013SurfaceT9BRK9s(modifierM296borderxT4_qwU, roundedCornerShape2, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-319705054, r2, function2, composer2, 54), composer2, 12582912, 120);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                    i2 = 6;
                } else {
                    onBack = function0;
                    viewModel = radinViewModel;
                    if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                        composer2.startReplaceGroup(269110639);
                        ComposerKt.sourceInformation(composer2, "465@21184L11,467@21305L330,463@21070L565");
                        i2 = 6;
                        SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, r5), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(946365731, r2, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$10(toolResultStateImageStudioScreen$lambda$1, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composer2, 54), composer2, 12582918, 120);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                    } else {
                        i2 = 6;
                        composer2.startReplaceGroup(269696322);
                        composer2.endReplaceGroup();
                    }
                }
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composer2, i2);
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
                radinViewModel2 = radinViewModel;
            }
            z4 = true;
            objRememberedValue = composer12.rememberedValue();
            if (z4) {
                mutableState = mutableState9;
                final MutableState mutableState110 = mutableState13;
                mutableState2 = mutableState16;
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$6$0(radinViewModel2, mutableState2, mutableState110, mutableState, mutableState17, mutableState18);
                    }
                };
                mutableState3 = mutableState17;
                composer12.updateRememberedValue(objRememberedValue);
            } else {
                mutableState = mutableState9;
                final MutableState mutableState111 = mutableState13;
                mutableState2 = mutableState16;
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda51
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$6$0(radinViewModel2, mutableState2, mutableState111, mutableState, mutableState17, mutableState18);
                    }
                };
                mutableState3 = mutableState17;
                composer12.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer12);
            Composer composer15 = composer12;
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z6, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1454429806, r2, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda52
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$7(z2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer12, 54), composer15, 805306416, 496);
            composer2 = composer15;
            toolResultStateImageStudioScreen$lambda$1 = ImageStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                composer2.startReplaceGroup(264258240);
                ComposerKt.sourceInformation(composer2, "382@16277L11,384@16392L831,380@16163L1060");
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, 0), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(952370091, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda53
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$8(radinExtraColors, z2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer2, 12582918, 120);
                composer2 = composer2;
                composer2.endReplaceGroup();
                i2 = 6;
                viewModel = radinViewModel;
                onBack = function0;
            } else if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.ImageSuccess) {
                composer2.startReplaceGroup(265481934);
                ComposerKt.sourceInformation(composer2, "403@17429L11,407@17675L3310,401@17315L3670");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f));
                long surfaceContainerLow2 = MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow();
                Modifier modifierM296borderxT4_qwU2 = BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, r5), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)));
                RoundedCornerShape roundedCornerShape3 = roundedCornerShapeM1377RoundedCornerShape0680j_7;
                final MutableState mutableState24 = mutableState2;
                final MutableState mutableState25 = mutableState;
                final MutableState mutableState26 = mutableState13;
                final MutableState mutableState27 = mutableState3;
                Function2 function3 = new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9(toolResultStateImageStudioScreen$lambda$1, coroutineScope, context, radinViewModel, z2, mutableState24, mutableState26, mutableState25, mutableState27, mutableState18, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                viewModel = radinViewModel;
                onBack = function0;
                SurfaceKt.m3013SurfaceT9BRK9s(modifierM296borderxT4_qwU2, roundedCornerShape3, surfaceContainerLow2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-319705054, r2, function3, composer2, 54), composer2, 12582912, 120);
                composer2 = composer2;
                composer2.endReplaceGroup();
                i2 = 6;
            } else {
                onBack = function0;
                viewModel = radinViewModel;
                if (toolResultStateImageStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                    composer2.startReplaceGroup(269110639);
                    ComposerKt.sourceInformation(composer2, "465@21184L11,467@21305L330,463@21070L565");
                    i2 = 6;
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r2, r5), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(946365731, r2, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$10(toolResultStateImageStudioScreen$lambda$1, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer2, 12582918, 120);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                } else {
                    i2 = 6;
                    composer2.startReplaceGroup(269696322);
                    composer2.endReplaceGroup();
                }
            }
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composer2, i2);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.ImageStudioScreen$lambda$18(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String ImageStudioScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ImageStudioScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final ImageModelOption ImageStudioScreen$lambda$9(MutableState<ImageModelOption> mutableState) {
        return mutableState.getValue();
    }

    private static final ImageAspectOption ImageStudioScreen$lambda$12(MutableState<ImageAspectOption> mutableState) {
        return mutableState.getValue();
    }

    private static final ImageSizeOption ImageStudioScreen$lambda$15(MutableState<ImageSizeOption> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C301@12779L71:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(393707396, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:301)");
            }
            TextKt.m3156TextNvy7gAk(z ? "توصیف تصویر مورد نظر..." : "Describe your image...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$2$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$2$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C318@13569L8:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1664851101, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:318)");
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
    public static final Unit ImageStudioScreen$lambda$17$0$3$0$0$0(ImageModelOption imageModelOption, MutableState mutableState) {
        mutableState.setValue(imageModelOption);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$3$0$1(boolean z, ImageModelOption imageModelOption, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C332@14158L40:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(227191348, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:332)");
            }
            TextKt.m3156TextNvy7gAk(z ? imageModelOption.getLabelFa() : imageModelOption.getLabelEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$4$0$0$0(ImageAspectOption imageAspectOption, MutableState mutableState) {
        mutableState.setValue(imageAspectOption);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$4$0$1(ImageAspectOption imageAspectOption, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C346@14781L14:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1085926274, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:346)");
            }
            TextKt.m3156TextNvy7gAk(imageAspectOption.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$5$0$0$0(ImageSizeOption imageSizeOption, MutableState mutableState) {
        mutableState.setValue(imageSizeOption);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$5$0$1(ImageSizeOption imageSizeOption, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C357@15262L14:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(432471956, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:357)");
            }
            TextKt.m3156TextNvy7gAk(imageSizeOption.getLabel(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$6$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        radinViewModel.generateImage(ImageStudioScreen$lambda$3(mutableState), ImageStudioScreen$lambda$6(mutableState2), ImageStudioScreen$lambda$9(mutableState3), ImageStudioScreen$lambda$12(mutableState4), ImageStudioScreen$lambda$15(mutableState5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$7(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C373@15861L59,374@15937L39,375@15993L51:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1454429806, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:373)");
            }
            IconKt.m2604Iconww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "تولید تصویر" : "Generate Image", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$8(RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C385@16418L783:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(952370091, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:385)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(32.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -19591444, "C390@16705L47,394@17040L10,395@17116L11,391@16781L394:CreateHubAndStudios.kt#2thlc2");
            ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composer, 0, 61);
            if (z) {
                str = "در حال خلق تصویر با جمنای (ممکن است ۳۰ تا ۶۰ ثانیه زمان ببرد)...";
            } else {
                str = "Synthesizing image with Gemini (30-60s)...";
            }
            TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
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
    public static final Unit ImageStudioScreen$lambda$17$0$9(final ToolResultState toolResultState, final CoroutineScope coroutineScope, final Context context, final RadinViewModel radinViewModel, final boolean z, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final MutableState mutableState5, Composer composer, int i) {
        final boolean z2;
        ComposerKt.sourceInformation(composer, "C408@17701L3262:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-319705054, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:408)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 682758275, "C409@17825L420,417@18274L2663:CreateHubAndStudios.kt#2thlc2");
            androidx.compose.foundation.ImageKt.m342Image5hnEew(AndroidImageBitmap_androidKt.asImageBitmap(((ToolResultState.ImageSuccess) toolResultState).getBitmap()), "Generated Image", ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f))), null, ContentScale.INSTANCE.getFillWidth(), 0.0f, null, 0, composer, 24624, 232);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, 658258523, "C422@18557L812,436@19473L309,421@18495L1287,442@19877L148,446@20129L308,441@19815L622,452@20532L171,451@20470L437:CreateHubAndStudios.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer, -1918428120, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(context) | composer.changedInstance(toolResultState) | composer.changedInstance(radinViewModel) | composer.changed(z);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9$0$0$0$0(coroutineScope, context, toolResultState, radinViewModel, z);
                    }
                };
                z2 = z;
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            } else {
                z2 = z;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-882165010, r5, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9$0$0$1(z2, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 508);
            ComposerKt.sourceInformationMarkerStart(composer, -1918386544, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(context) | composer.changedInstance(toolResultState);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9$0$0$2$0(context, toolResultState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue2, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-992028827, true, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9$0$0$3(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 508);
            ComposerKt.sourceInformationMarkerStart(composer, -1918365561, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                Function0 function1 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.ImageStudioScreen$lambda$17$0$9$0$0$4$0(radinViewModel, mutableState, mutableState2, mutableState3, mutableState4, mutableState5);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue3, null, false, null, null, null, null, null, null, ComposableSingletons$CreateHubAndStudiosKt.INSTANCE.m8729getLambda$770117146$app(), composer, 805306368, 510);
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
    public static final Unit ImageStudioScreen$lambda$17$0$9$0$0$0$0(CoroutineScope coroutineScope, Context context, ToolResultState toolResultState, RadinViewModel radinViewModel, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new CreateHubAndStudiosKt$ImageStudioScreen$1$1$10$1$1$1$1$1(context, toolResultState, radinViewModel, z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$9$0$0$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C437@19511L89,438@19637L39,439@19713L35:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-882165010, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:437)");
            }
            IconKt.m2604Iconww6aTOc(DownloadKt.getDownload(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "گالری" : "Save", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$9$0$0$2$0(Context context, ToolResultState toolResultState) {
        MediaStorageHelper.shareFile$default(MediaStorageHelper.INSTANCE, context, new File(((ToolResultState.ImageSuccess) toolResultState).getFilePath()), "image/png", null, 8, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$9$0$0$3(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C447@20167L86,448@20290L39,449@20366L37:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-992028827, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:447)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "اشتراک" : "Share", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$9$0$0$4$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        radinViewModel.generateImage(ImageStudioScreen$lambda$3(mutableState), ImageStudioScreen$lambda$6(mutableState2), ImageStudioScreen$lambda$9(mutableState3), ImageStudioScreen$lambda$12(mutableState4), ImageStudioScreen$lambda$15(mutableState5));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ImageStudioScreen$lambda$17$0$10(ToolResultState toolResultState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C470@21433L10,471@21505L11,468@21331L282:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(946365731, i, -1, "com.example.ui.screens.ImageStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:468)");
            }
            TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultState).getMessage(), PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:134:0x0838  */
    /* JADX WARN: Code duplicated, block: B:137:0x0893  */
    /* JADX WARN: Code duplicated, block: B:139:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:142:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:143:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:145:0x0978  */
    /* JADX WARN: Code duplicated, block: B:147:0x097c  */
    /* JADX WARN: Code duplicated, block: B:148:0x09d2  */
    /* JADX WARN: Code duplicated, block: B:150:0x09d6  */
    /* JADX WARN: Code duplicated, block: B:151:0x0a26  */
    /* JADX WARN: Code duplicated, block: B:154:0x0a6b  */
    public static final void VideoStudioScreen(RadinViewModel radinViewModel, Function0<Unit> onBack, Composer composer, final int i) {
        final Function0<Unit> function0;
        boolean z;
        Object objRememberedValue;
        Object obj;
        Object obj2;
        final ToolResultState toolResultStateVideoStudioScreen$lambda$1;
        Function0<ComposeUiNode> constructor;
        final MutableState mutableState;
        final RadinViewModel viewModel = radinViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1969530966);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(VideoStudioScreen)N(viewModel,onBack)488@21866L28,489@21926L7,490@21973L29,491@22045L29,493@22149L7,495@22176L31,496@22225L40,497@22286L34,498@22338L35,503@22480L11,500@22379L5352:CreateHubAndStudios.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            function0 = onBack;
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1969530966, i2, -1, "com.example.ui.screens.VideoStudioScreen (CreateHubAndStudios.kt:487)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getVideoPlanState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(VideoStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1361331913, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1361333490, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Cinematic", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1361335436, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotIntStateKt.mutableIntStateOf(15);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableIntState mutableIntState = (MutableIntState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1361337101, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("16:9", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 196171521, "C507@22591L237,515@22940L21,512@22837L4888:CreateHubAndStudios.kt#2thlc2");
            int i3 = i2;
            MutableState mutableState5 = mutableState4;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "ساخت فیلم" : "Text to Video", zAreEqual ? "کارگردان استوری\u200cبورد و پرامپت صحنه\u200cها" : "Storyboard & Veo Scene Director", onBack, null, null, composerStartRestartGroup, (i2 << 3) & 896, 24);
            function0 = onBack;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1270492058, "C525@23394L895,519@23096L1193,541@24386L15,542@24427L79,539@24303L381,549@24756L21,548@24698L394,557@25106L435,567@25589L69,571@25931L235,566@25555L611,603@27674L41:CreateHubAndStudios.kt#2thlc2");
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1061623677, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda36
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$0(radinExtraColors, zAreEqual, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            String strVideoStudioScreen$lambda$3 = VideoStudioScreen$lambda$3(mutableState2);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "video_prompt_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1760095027, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$1$0(mutableState2, (String) obj3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strVideoStudioScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue6, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1810040732, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$2(zAreEqual, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 1573296, 805306368, 0, 5767096);
            Composer composer2 = composerStartRestartGroup;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            int i4 = 6;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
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
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 922992163, "C:CreateHubAndStudios.kt#2thlc2");
            composer2.startReplaceGroup(-662960798);
            ComposerKt.sourceInformation(composer2, "*553@25023L14,553@25047L12,553@24978L82");
            for (final String str : CollectionsKt.listOf((Object[]) new String[]{"Cinematic", "Realistic", "Animation", "3D", "Sci-Fi"})) {
                boolean zAreEqual2 = Intrinsics.areEqual(VideoStudioScreen$lambda$6(mutableState3), str);
                ComposerKt.sourceInformationMarkerStart(composer2, -1750950472, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged = composer2.changed(str);
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChanged || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$3$0$0$0(str, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue7);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer3 = composer2;
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue7, ComposableLambdaKt.rememberComposableLambda(-538897027, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$3$0$1(str, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer3, 384, 0, 4088);
                i4 = 6;
                composer2 = composer3;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, i4);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, companion);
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
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 783014757, "C:CreateHubAndStudios.kt#2thlc2");
            composer2.startReplaceGroup(1687827051);
            ComposerKt.sourceInformation(composer2, "*559@25284L14,559@25308L12,559@25239L82");
            for (Iterator it = CollectionsKt.listOf((Object[]) new String[]{"16:9", "9:16"}).iterator(); it.hasNext(); it = it) {
                final String str2 = (String) it.next();
                boolean zAreEqual3 = Intrinsics.areEqual(VideoStudioScreen$lambda$12(mutableState5), str2);
                ComposerKt.sourceInformationMarkerStart(composer2, -192863327, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged2 = composer2.changed(str2);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState5;
                    objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda45
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$4$0$0$0(str2, mutableState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue8);
                } else {
                    mutableState = mutableState5;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer4 = composer2;
                ChipKt.FilterChip(zAreEqual3, (Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(321532134, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda46
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$4$0$1(str2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer4, 384, 0, 4088);
                mutableState5 = mutableState;
                composer2 = composer4;
            }
            final MutableState mutableState6 = mutableState5;
            composer2.endReplaceGroup();
            composer2.startReplaceGroup(1687832571);
            ComposerKt.sourceInformation(composer2, "*562@25461L18,562@25489L19,562@25412L97");
            for (Iterator it2 = CollectionsKt.listOf((Object[]) new Integer[]{10, 15, 30}).iterator(); it2.hasNext(); it2 = it2) {
                final int iIntValue = ((Number) it2.next()).intValue();
                boolean z2 = VideoStudioScreen$lambda$9(mutableIntState) == iIntValue;
                ComposerKt.sourceInformationMarkerStart(composer2, -1059305114, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged3 = composer2.changed(iIntValue);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChanged3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda47
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$4$1$0$0(iIntValue, mutableIntState);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer5 = composer2;
                ChipKt.FilterChip(z2, (Function0) objRememberedValue9, ComposableLambdaKt.rememberComposableLambda(-239272831, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$4$1$1(iIntValue, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer5, 384, 0, 4088);
                composer2 = composer5;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            boolean z3 = (StringsKt.isBlank(VideoStudioScreen$lambda$3(mutableState2)) || (VideoStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading)) ? false : true;
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(52.0f)), "generate_video_plan_button");
            ComposerKt.sourceInformationMarkerStart(composer2, -1760056477, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            if ((i3 & 14) != 4) {
                viewModel = radinViewModel;
                z = (i3 & 8) != 0 && composer2.changedInstance(viewModel);
                objRememberedValue = composer2.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    obj = null;
                    Function0 function1 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$5$0(viewModel, mutableState2, mutableState3, mutableIntState, mutableState6);
                        }
                    };
                    composer2.updateRememberedValue(function1);
                    objRememberedValue = function1;
                } else {
                    obj = null;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer6 = composer2;
                obj2 = obj;
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z3, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-749318322, true, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj3, Object obj4, Object obj5) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$6(zAreEqual, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                    }
                }, composer2, 54), composer6, 805306416, 496);
                composerStartRestartGroup = composer6;
                toolResultStateVideoStudioScreen$lambda$1 = VideoStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                    composerStartRestartGroup.startReplaceGroup(-1760035277);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "578@26249L149");
                    Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), Dp.m8124constructorimpl(24.0f));
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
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
                    Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1559201932, "C579@26333L47:CreateHubAndStudios.kt#2thlc2");
                    ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                } else if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                    composerStartRestartGroup.startReplaceGroup(1273728798);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "584@26585L11,586@26700L801,582@26471L1030");
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1771514114, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj3, Object obj4) {
                            return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$8(toolResultStateVideoStudioScreen$lambda$1, context, zAreEqual, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                    composerStartRestartGroup.startReplaceGroup(-1759993290);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "600@27602L11,600@27564L56");
                    TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateVideoStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1274861538);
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
                viewModel = radinViewModel;
            }
            objRememberedValue = composer2.rememberedValue();
            if (z) {
                obj = null;
                Function0 function2 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$5$0(viewModel, mutableState2, mutableState3, mutableIntState, mutableState6);
                    }
                };
                composer2.updateRememberedValue(function2);
                objRememberedValue = function2;
            } else {
                obj = null;
                Function0 function3 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$5$0(viewModel, mutableState2, mutableState3, mutableIntState, mutableState6);
                    }
                };
                composer2.updateRememberedValue(function3);
                objRememberedValue = function3;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Composer composer7 = composer2;
            obj2 = obj;
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z3, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-749318322, true, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj3, Object obj4, Object obj5) {
                    return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$6(zAreEqual, (RowScope) obj3, (Composer) obj4, ((Integer) obj5).intValue());
                }
            }, composer2, 54), composer7, 805306416, 496);
            composerStartRestartGroup = composer7;
            toolResultStateVideoStudioScreen$lambda$1 = VideoStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                composerStartRestartGroup.startReplaceGroup(-1760035277);
                ComposerKt.sourceInformation(composerStartRestartGroup, "578@26249L149");
                Modifier modifierM1047padding3ABfNKs2 = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), Dp.m8124constructorimpl(24.0f));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs2);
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
                Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1559201932, "C579@26333L47:CreateHubAndStudios.kt#2thlc2");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
            } else if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                composerStartRestartGroup.startReplaceGroup(1273728798);
                ComposerKt.sourceInformation(composerStartRestartGroup, "584@26585L11,586@26700L801,582@26471L1030");
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, obj2), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1771514114, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj3, Object obj4) {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$8(toolResultStateVideoStudioScreen$lambda$1, context, zAreEqual, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else if (toolResultStateVideoStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                composerStartRestartGroup.startReplaceGroup(-1759993290);
                ComposerKt.sourceInformation(composerStartRestartGroup, "600@27602L11,600@27564L56");
                TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateVideoStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1274861538);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj3, Object obj4) {
                    return CreateHubAndStudiosKt.VideoStudioScreen$lambda$15(viewModel, function0, i, (Composer) obj3, ((Integer) obj4).intValue());
                }
            });
        }
    }

    private static final String VideoStudioScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String VideoStudioScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int VideoStudioScreen$lambda$9(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final String VideoStudioScreen$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$0(RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C526@23412L863:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1061623677, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:526)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, 411875426, "C527@23527L73,533@24145L10,534@24213L11,528@23621L636:CreateHubAndStudios.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, radinExtraColors.m8900getAccent0d7_KjU(), composer, 48, 4);
            if (z) {
                str = "این بخش با Gemini یک فیلمنامه، جدول صحنه\u200cها و پرامپت آماده Google Veo می\u200cسازد و در کتابخانه ذخیره می\u200cکند. رندر مستقیم فایل MP4 نیازمند سرور Backend متصل به API ویدئویی Veo است.";
            } else {
                str = "Generates a real Gemini cinematic storyboard, shot table, and Veo-ready prompt pack saved to Library. Direct MP4 rendering requires a server-side Veo API endpoint.";
            }
            TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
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
    public static final Unit VideoStudioScreen$lambda$14$0$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C542@24429L75:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1810040732, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:542)");
            }
            TextKt.m3156TextNvy7gAk(z ? "توضیح فیلم مورد نظر..." : "Describe the video scene...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$3$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$3$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C553@25049L8:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-538897027, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:553)");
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
    public static final Unit VideoStudioScreen$lambda$14$0$4$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$4$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C559@25310L8:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(321532134, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:559)");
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
    public static final Unit VideoStudioScreen$lambda$14$0$4$1$0$0(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$4$1$1(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C562@25491L15:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-239272831, i2, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:562)");
            }
            TextKt.m3156TextNvy7gAk(i + "s", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$5$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableIntState mutableIntState, MutableState mutableState3) {
        radinViewModel.generateVideoStoryboard(VideoStudioScreen$lambda$3(mutableState), VideoStudioScreen$lambda$6(mutableState2), VideoStudioScreen$lambda$9(mutableIntState), VideoStudioScreen$lambda$12(mutableState3));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$6(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C572@25949L53,573@26019L39,574@26075L77:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-749318322, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:572)");
            }
            IconKt.m2604Iconww6aTOc(MovieKt.getMovie(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ساخت استوری\u200cبورد و صحنه\u200cها" : "Generate Video Storyboard", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$8(final ToolResultState toolResultState, final Context context, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C587@26726L753:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1771514114, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:587)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 1692285904, "C588@26850L31,590@26968L69,592@27137L316,589@26910L543:CreateHubAndStudios.kt#2thlc2");
            MarkdownRendererKt.MarkdownText(((ToolResultState.TextSuccess) toolResultState).getText(), null, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, -776690883, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(toolResultState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$8$0$0$0(context, toolResultState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1267931926, true, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.VideoStudioScreen$lambda$14$0$8$0$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
    public static final Unit VideoStudioScreen$lambda$14$0$8$0$0$0(Context context, ToolResultState toolResultState) {
        MediaStorageHelper.INSTANCE.shareText(context, ((ToolResultState.TextSuccess) toolResultState).getText(), "RADIN Video Plan");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit VideoStudioScreen$lambda$14$0$8$0$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C593@27171L86,594@27290L39,595@27362L61:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1267931926, i, -1, "com.example.ui.screens.VideoStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:593)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "اشتراک\u200cگذاری سناریو" : "Share Storyboard", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:162:0x0aa1  */
    /* JADX WARN: Code duplicated, block: B:165:0x0af7  */
    /* JADX WARN: Code duplicated, block: B:167:0x0b4c  */
    /* JADX WARN: Code duplicated, block: B:170:0x0b58  */
    /* JADX WARN: Code duplicated, block: B:171:0x0b5c  */
    /* JADX WARN: Code duplicated, block: B:173:0x0bd9  */
    /* JADX WARN: Code duplicated, block: B:175:0x0bdd  */
    /* JADX WARN: Code duplicated, block: B:176:0x0c33  */
    /* JADX WARN: Code duplicated, block: B:178:0x0c38  */
    /* JADX WARN: Code duplicated, block: B:179:0x0c87  */
    /* JADX WARN: Code duplicated, block: B:182:0x0ccb  */
    public static final void MusicStudioScreen(RadinViewModel radinViewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        final MutableState mutableState;
        boolean z;
        Object objRememberedValue;
        int i2;
        int i3;
        final ToolResultState toolResultStateMusicStudioScreen$lambda$1;
        int i4;
        Function0<ComposeUiNode> constructor;
        final MutableIntState mutableIntState;
        MutableState mutableState2;
        final RadinViewModel viewModel = radinViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1597756608);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MusicStudioScreen)N(viewModel,onBack)613@27833L28,614@27893L7,615@27940L29,616@28012L29,618@28116L7,620@28143L31,621@28192L41,622@28250L41,623@28312L34,624@28371L34,629@28512L11,626@28411L5954:CreateHubAndStudios.kt#2thlc2");
        int i5 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i5 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i5 & 19) != 18, i5 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1597756608, i5, -1, "com.example.ui.screens.MusicStudioScreen (CreateHubAndStudios.kt:612)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i5 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getMusicPlanState(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(MusicStudioScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2140762913, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2140761335, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Electronic", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2140759479, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("Futuristic", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2140757502, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotIntStateKt.mutableIntStateOf(90);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableIntState mutableIntState2 = (MutableIntState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2140755614, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue6 = mutableStateMutableStateOf$default;
            }
            MutableState mutableState6 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -994567023, "C633@28623L236,641@28971L21,638@28868L5491:CreateHubAndStudios.kt#2thlc2");
            int i6 = i5;
            MutableIntState mutableIntState3 = mutableIntState2;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "تولید موسیقی" : "AI Music Studio", zAreEqual ? "آهنگ\u200cسازی، شعر و چیدمان آکورد" : "Composition, Lyrics & Arrangement", onBack, null, null, composerStartRestartGroup, (i5 << 3) & 896, 24);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 79753545, "C651@29425L821,645@29127L1119,666@30343L15,667@30384L79,664@30260L381,674@30713L21,673@30655L408,683@31135L21,682@31077L389,691@31480L422,700@31916L264,707@32228L76,711@32577L220,706@32194L603,743@34308L41:CreateHubAndStudios.kt#2thlc2");
            final MutableState mutableState7 = mutableState3;
            final MutableState mutableState8 = mutableState4;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.3f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-689849319, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$0(radinExtraColors, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            String strMusicStudioScreen$lambda$3 = MusicStudioScreen$lambda$3(mutableState7);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "music_prompt_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -967224925, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function1() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda26
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$1$0(mutableState7, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strMusicStudioScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue7, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1438266374, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda27
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$2(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composerStartRestartGroup, 1573296, 805306368, 0, 5767096);
            Composer composer2 = composerStartRestartGroup;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            String str = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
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
            Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str2 = "C:CreateHubAndStudios.kt#2thlc2";
            ComposerKt.sourceInformationMarkerStart(composer2, -267764609, "C:CreateHubAndStudios.kt#2thlc2");
            composer2.startReplaceGroup(129912244);
            ComposerKt.sourceInformation(composer2, "*678@30996L13,678@31019L11,678@30952L79");
            for (final String str3 : CollectionsKt.listOf((Object[]) new String[]{"Electronic", "Pop", "Ambient", "Orchestral", "Persian Fusion", "Lo-Fi"})) {
                boolean zAreEqual2 = Intrinsics.areEqual(MusicStudioScreen$lambda$6(mutableState8), str3);
                ComposerKt.sourceInformationMarkerStart(composer2, -958078067, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged = composer2.changed(str3);
                Object objRememberedValue8 = composer2.rememberedValue();
                if (zChanged) {
                    mutableState2 = mutableState7;
                } else {
                    mutableState2 = mutableState7;
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Composer composer3 = composer2;
                    ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(-167122669, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda29
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$3$0$1(str3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), null, false, null, null, null, null, null, null, null, composer3, 384, 0, 4088);
                    str2 = str2;
                    str = str;
                    composer2 = composer3;
                    mutableState7 = mutableState2;
                    mutableState8 = mutableState8;
                }
                objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda28
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$3$0$0$0(str3, mutableState8);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue8);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer4 = composer2;
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue8, ComposableLambdaKt.rememberComposableLambda(-167122669, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$3$0$1(str3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer4, 384, 0, 4088);
                str2 = str2;
                str = str;
                composer2 = composer4;
                mutableState7 = mutableState2;
                mutableState8 = mutableState8;
            }
            final MutableState mutableState9 = mutableState7;
            final MutableState mutableState10 = mutableState8;
            String str4 = str2;
            String str5 = str;
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierHorizontalScroll$default2 = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str5);
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default2);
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
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -407747223, str4);
            composer2.startReplaceGroup(-1814266501);
            ComposerKt.sourceInformation(composer2, "*687@31400L12,687@31422L11,687@31357L77");
            for (Iterator it = CollectionsKt.listOf((Object[]) new String[]{"Futuristic", "Energetic", "Calm", "Epic", "Emotional"}).iterator(); it.hasNext(); it = it) {
                final String str6 = (String) it.next();
                boolean zAreEqual3 = Intrinsics.areEqual(MusicStudioScreen$lambda$9(mutableState5), str6);
                ComposerKt.sourceInformationMarkerStart(composer2, 600009045, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged2 = composer2.changed(str6);
                Object objRememberedValue9 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue9 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda30
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$4$0$0$0(str6, mutableState5);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue9);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer5 = composer2;
                ChipKt.FilterChip(zAreEqual3, (Function0) objRememberedValue9, ComposableLambdaKt.rememberComposableLambda(693306492, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda31
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$4$0$1(str6, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer5, 384, 0, 4088);
                composer2 = composer5;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, str5);
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer2, 54);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer2.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer2.startReusableNode();
            if (composer2.getInserting()) {
                composer2.createNode(constructor6);
            } else {
                composer2.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1738819118, "C696@31779L10,696@31699L101,697@31866L21,697@31817L71:CreateHubAndStudios.kt#2thlc2");
            Composer composer6 = composer2;
            TextKt.m3156TextNvy7gAk(zAreEqual ? "موسیقی بی\u200cکلام" : "Instrumental Only", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyLarge(), composer6, 0, 0, 131070);
            boolean zMusicStudioScreen$lambda$15 = MusicStudioScreen$lambda$15(mutableState6);
            ComposerKt.sourceInformationMarkerStart(composer6, 1995758765, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            Object objRememberedValue10 = composer6.rememberedValue();
            if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState6;
                objRememberedValue10 = new Function1() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$5$0$0(mutableState, ((Boolean) obj).booleanValue());
                    }
                };
                composer6.updateRememberedValue(objRememberedValue10);
            } else {
                mutableState = mutableState6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            SwitchKt.Switch(zMusicStudioScreen$lambda$15, (Function1) objRememberedValue10, null, null, false, null, null, composer6, 48, 124);
            Composer composer7 = composer6;
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer7, 844473419, str5);
            Modifier.Companion companion = Modifier.INSTANCE;
            char c = 6;
            MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composer7, 6);
            ComposerKt.sourceInformationMarkerStart(composer7, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer7, 0));
            CompositionLocalMap currentCompositionLocalMap6 = composer7.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer7, companion);
            Function0<ComposeUiNode> constructor7 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer7, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer7.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer7.startReusableNode();
            if (composer7.getInserting()) {
                composer7.createNode(constructor7);
            } else {
                composer7.useNode();
            }
            Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer7);
            Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer7, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer7, -409582116, str4);
            composer7.startReplaceGroup(1510809071);
            ComposerKt.sourceInformation(composer7, "*702@32100L18,702@32128L19,702@32051L97");
            Iterator it2 = CollectionsKt.listOf((Object[]) new Integer[]{30, 60, 90, 180}).iterator();
            while (it2.hasNext()) {
                final int iIntValue = ((Number) it2.next()).intValue();
                boolean z2 = MusicStudioScreen$lambda$12(mutableIntState3) == iIntValue;
                ComposerKt.sourceInformationMarkerStart(composer7, -420684847, "CC(remember):CreateHubAndStudios.kt#9igjgp");
                boolean zChanged3 = composer7.changed(iIntValue);
                Object objRememberedValue11 = composer7.rememberedValue();
                if (zChanged3 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableIntState = mutableIntState3;
                    objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$6$0$0$0(iIntValue, mutableIntState);
                        }
                    };
                    composer7.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableIntState = mutableIntState3;
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                Composer composer8 = composer7;
                ChipKt.FilterChip(z2, (Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(894977260, true, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$6$0$1(iIntValue, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer7, 54), null, false, null, null, null, null, null, null, null, composer8, 384, 0, 4088);
                mutableIntState3 = mutableIntState;
                composer7 = composer8;
                c = c;
            }
            final MutableIntState mutableIntState4 = mutableIntState3;
            composer7.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            composer7.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposerKt.sourceInformationMarkerEnd(composer7);
            boolean z3 = (StringsKt.isBlank(MusicStudioScreen$lambda$3(mutableState9)) || (MusicStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2) instanceof ToolResultState.Loading)) ? false : true;
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(52.0f)), "generate_music_plan_button");
            ComposerKt.sourceInformationMarkerStart(composer7, -967164544, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            if ((i6 & 14) != 4) {
                viewModel = radinViewModel;
                z = (i6 & 8) != 0 && composer7.changedInstance(viewModel);
                objRememberedValue = composer7.rememberedValue();
                if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final MutableState mutableState11 = mutableState;
                    i2 = -553112988;
                    Function0 function0 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$7$0(viewModel, mutableState9, mutableState10, mutableState5, mutableIntState4, mutableState11);
                        }
                    };
                    composer7.updateRememberedValue(function0);
                    objRememberedValue = function0;
                } else {
                    i2 = -553112988;
                }
                ComposerKt.sourceInformationMarkerEnd(composer7);
                ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-377543964, r3, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda23
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$8(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer7, 54);
                Composer composer9 = composer7;
                i3 = i2;
                ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z3, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, composableLambdaRememberComposableLambda, composer9, 805306416, 496);
                composerStartRestartGroup = composer9;
                toolResultStateMusicStudioScreen$lambda$1 = MusicStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                    composerStartRestartGroup.startReplaceGroup(-967143607);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "718@32880L149");
                    Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs);
                    constructor = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i3, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1545008158, "C719@32964L47:CreateHubAndStudios.kt#2thlc2");
                    ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                    composerStartRestartGroup = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endReplaceGroup();
                    i4 = 6;
                } else if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                    composerStartRestartGroup.startReplaceGroup(83566885);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "724@33216L11,726@33331L804,722@33102L1033");
                    i4 = 6;
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r3, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(2143288472, r3, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda24
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$10(toolResultStateMusicStudioScreen$lambda$1, context, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    i4 = 6;
                    if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                        composerStartRestartGroup.startReplaceGroup(-967101524);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "740@34236L11,740@34198L56");
                        TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateMusicStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                        composerStartRestartGroup = composerStartRestartGroup;
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(84702508);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                }
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, i4);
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
                viewModel = radinViewModel;
            }
            objRememberedValue = composer7.rememberedValue();
            if (z) {
                final MutableState mutableState12 = mutableState;
                i2 = -553112988;
                Function0 function1 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$7$0(viewModel, mutableState9, mutableState10, mutableState5, mutableIntState4, mutableState12);
                    }
                };
                composer7.updateRememberedValue(function1);
                objRememberedValue = function1;
            } else {
                final MutableState mutableState13 = mutableState;
                i2 = -553112988;
                Function0 function2 = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda21
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$7$0(viewModel, mutableState9, mutableState10, mutableState5, mutableIntState4, mutableState13);
                    }
                };
                composer7.updateRememberedValue(function2);
                objRememberedValue = function2;
            }
            ComposerKt.sourceInformationMarkerEnd(composer7);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-377543964, r3, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$8(zAreEqual, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer7, 54);
            Composer composer10 = composer7;
            i3 = i2;
            ButtonKt.Button((Function0) objRememberedValue, modifierTestTag2, z3, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, composableLambdaRememberComposableLambda2, composer10, 805306416, 496);
            composerStartRestartGroup = composer10;
            toolResultStateMusicStudioScreen$lambda$1 = MusicStudioScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.Loading) {
                composerStartRestartGroup.startReplaceGroup(-967143607);
                ComposerKt.sourceInformation(composerStartRestartGroup, "718@32880L149");
                Modifier modifierM1047padding3ABfNKs2 = PaddingKt.m1047padding3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(24.0f));
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1047padding3ABfNKs2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, i3, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4432constructorimpl8 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl8, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1545008158, "C719@32964L47:CreateHubAndStudios.kt#2thlc2");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(null, radinExtraColors.m8900getAccent0d7_KjU(), 0.0f, 0L, 0, 0.0f, composerStartRestartGroup, 0, 61);
                composerStartRestartGroup = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endReplaceGroup();
                i4 = 6;
            } else if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.TextSuccess) {
                composerStartRestartGroup.startReplaceGroup(83566885);
                ComposerKt.sourceInformation(composerStartRestartGroup, "724@33216L11,726@33331L804,722@33102L1033");
                i4 = 6;
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, r3, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(2143288472, r3, new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$10(toolResultStateMusicStudioScreen$lambda$1, context, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582918, 120);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                i4 = 6;
                if (toolResultStateMusicStudioScreen$lambda$1 instanceof ToolResultState.Error) {
                    composerStartRestartGroup.startReplaceGroup(-967101524);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "740@34236L11,740@34198L56");
                    TextKt.m3156TextNvy7gAk(((ToolResultState.Error) toolResultStateMusicStudioScreen$lambda$1).getMessage(), null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composerStartRestartGroup, 0, 0, 262138);
                    composerStartRestartGroup = composerStartRestartGroup;
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(84702508);
                    composerStartRestartGroup.endReplaceGroup();
                }
            }
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, i4);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateHubAndStudiosKt.MusicStudioScreen$lambda$18(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String MusicStudioScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String MusicStudioScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String MusicStudioScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final int MusicStudioScreen$lambda$12(MutableIntState mutableIntState) {
        return mutableIntState.getIntValue();
    }

    private static final boolean MusicStudioScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void MusicStudioScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$0(RadinExtraColors radinExtraColors, boolean z, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C652@29443L789:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-689849319, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:652)");
            }
            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer, 6);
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
            ComposerKt.sourceInformationMarkerStart(composer, -778884074, "C653@29558L73,659@30171L10,654@29652L562:CreateHubAndStudios.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(InfoKt.getInfo(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, radinExtraColors.m8900getAccent0d7_KjU(), composer, 48, 4);
            if (z) {
                str = "طرح تولید کامل (شعر، BPM، گام، آکورد و پرامپت Lyria) توسط Gemini ساخته و در کتابخانه ذخیره می\u200cشود. رندر فایل صوتی موسیقی نیازمند Backend متصل به Lyria API است.";
            } else {
                str = "Gemini generates full track blueprints (lyrics, BPM, chords, instrumentation & Lyria prompt) saved to Library. Direct MP3/WAV music rendering requires a server-side Lyria API.";
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131070);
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
    public static final Unit MusicStudioScreen$lambda$17$0$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C667@30386L75:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1438266374, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:667)");
            }
            TextKt.m3156TextNvy7gAk(z ? "توصیف موسیقی و حس آن..." : "Describe your song idea...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$3$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$3$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C678@31021L7:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-167122669, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:678)");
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
    public static final Unit MusicStudioScreen$lambda$17$0$4$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$4$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C687@31424L7:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(693306492, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:687)");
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
    public static final Unit MusicStudioScreen$lambda$17$0$5$0$0(MutableState mutableState, boolean z) {
        MusicStudioScreen$lambda$16(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$6$0$0$0(int i, MutableIntState mutableIntState) {
        mutableIntState.setIntValue(i);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$6$0$1(int i, Composer composer, int i2) {
        ComposerKt.sourceInformation(composer, "C702@32130L15:CreateHubAndStudios.kt#2thlc2");
        if (composer.shouldExecute((i2 & 3) != 2, i2 & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(894977260, i2, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:702)");
            }
            TextKt.m3156TextNvy7gAk(i + "s", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$7$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableIntState mutableIntState, MutableState mutableState4) {
        radinViewModel.generateMusicPlan(MusicStudioScreen$lambda$3(mutableState), MusicStudioScreen$lambda$6(mutableState2), MusicStudioScreen$lambda$9(mutableState3), MusicStudioScreen$lambda$12(mutableIntState), MusicStudioScreen$lambda$15(mutableState4));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$8(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C712@32595L57,713@32669L39,714@32725L58:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-377543964, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:712)");
            }
            IconKt.m2604Iconww6aTOc(MusicNoteKt.getMusicNote(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ساخت طرح موسیقی" : "Compose Blueprint", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$10(final ToolResultState toolResultState, final Context context, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C727@33357L756:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2143288472, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:727)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 501528791, "C728@33481L31,730@33599L69,732@33768L319,729@33541L546:CreateHubAndStudios.kt#2thlc2");
            MarkdownRendererKt.MarkdownText(((ToolResultState.TextSuccess) toolResultState).getText(), null, composer, 0, 2);
            ComposerKt.sourceInformationMarkerStart(composer, 16181587, "CC(remember):CreateHubAndStudios.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(toolResultState);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$10$0$0$0(context, toolResultState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.OutlinedButton((Function0) objRememberedValue, SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-896157568, true, new Function3() { // from class: com.example.ui.screens.CreateHubAndStudiosKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return CreateHubAndStudiosKt.MusicStudioScreen$lambda$17$0$10$0$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
    public static final Unit MusicStudioScreen$lambda$17$0$10$0$0$0(Context context, ToolResultState toolResultState) {
        MediaStorageHelper.INSTANCE.shareText(context, ((ToolResultState.TextSuccess) toolResultState).getText(), "RADIN Music Plan");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MusicStudioScreen$lambda$17$0$10$0$1(boolean z, RowScope OutlinedButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(OutlinedButton, "$this$OutlinedButton");
        ComposerKt.sourceInformation(composer, "C733@33802L86,734@33921L39,735@33993L64:CreateHubAndStudios.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-896157568, i, -1, "com.example.ui.screens.MusicStudioScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (CreateHubAndStudios.kt:733)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "اشتراک\u200cگذاری طرح موسیقی" : "Share Blueprint", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final RadinSettings CreateHubScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final RadinSettings ImageStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final ToolResultState ImageStudioScreen$lambda$1(State<? extends ToolResultState> state) {
        return state.getValue();
    }

    private static final RadinSettings VideoStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final ToolResultState VideoStudioScreen$lambda$1(State<? extends ToolResultState> state) {
        return state.getValue();
    }

    private static final RadinSettings MusicStudioScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final ToolResultState MusicStudioScreen$lambda$1(State<? extends ToolResultState> state) {
        return state.getValue();
    }
}
