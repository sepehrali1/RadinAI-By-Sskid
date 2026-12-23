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
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.CloudDoneKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.MovieKt;
import androidx.compose.material.icons.outlined.MusicNoteKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.ChipKt;
import androidx.compose.material3.FloatingActionButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ScaffoldKt;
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
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import coil.compose.SingletonAsyncImageKt;
import com.example.data.local.ConversationEntity;
import com.example.data.local.LibraryItemEntity;
import com.example.data.local.MemoryEntity;
import com.example.data.local.ProjectEntity;
import com.example.data.local.RadinSettings;
import com.example.data.model.AppScreen;
import com.example.data.model.LibraryItemType;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.util.MediaStorageHelper;
import com.example.viewmodel.RadinViewModel;
import io.ktor.sse.ServerSentEventKt;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: LibraryProjectsScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000T\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\u000b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\f\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\r\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001a5\u0010\u000e\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006¨\u0006\u000f²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\u0010\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00140\u0013X\u008a\u0084\u0002²\u0006\f\u0010\u0015\u001a\u0004\u0018\u00010\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0017\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u001c\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\f\u0010\u001e\u001a\u0004\u0018\u00010\u0019X\u008a\u008e\u0002²\u0006\n\u0010\u001f\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010 \u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\u0010\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u0013X\u008a\u0084\u0002²\u0006\n\u0010#\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010$\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010%\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010&\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010'\u001a\u00020\u001dX\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0016X\u008a\u008e\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002²\u0006\n\u0010)\u001a\u00020\u0016X\u008a\u0084\u0002²\u0006\u0010\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0013X\u008a\u0084\u0002²\u0006\u0010\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00190\u0013X\u008a\u0084\u0002²\u0006\n\u0010\u0010\u001a\u00020\u0011X\u008a\u0084\u0002"}, d2 = {"LibraryScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onBack", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ProjectsScreen", "PersonalizationScreen", "RemoteSyncScreen", "ExploreScreen", "app", "settings", "Lcom/example/data/local/RadinSettings;", "items", "", "Lcom/example/data/local/LibraryItemEntity;", "selectedType", "", "search", "projects", "Lcom/example/data/local/ProjectEntity;", "conversations", "Lcom/example/data/local/ConversationEntity;", "showDialog", "", "editing", "nameInput", "descInput", "memories", "Lcom/example/data/local/MemoryEntity;", "assistantName", "tone", "length", "customInst", "memoryEnabled", "newMemory", "syncStatus"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class LibraryProjectsScreensKt {
    static final Unit ExploreScreen$lambda$2(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        ExploreScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit LibraryScreen$lambda$11(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        LibraryScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit PersonalizationScreen$lambda$21(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        PersonalizationScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$22(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        ProjectsScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit RemoteSyncScreen$lambda$5(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        RemoteSyncScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:159:0x01db A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:65:0x01d8  */
    public static final void LibraryScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        Composer composer2;
        MutableState mutableState;
        String str;
        Iterator it;
        MutableState mutableState2;
        String str2;
        boolean z;
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1232917635);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(LibraryScreen)N(viewModel,onBack)88@3883L28,89@3943L7,90@3990L29,91@4060L29,93@4164L7,95@4197L42,96@4258L31,97@4304L70,99@4395L318,110@4820L11,107@4719L6359:LibraryProjectsScreens.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1232917635, i2, -1, "com.example.ui.screens.LibraryScreen (LibraryProjectsScreens.kt:87)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume;
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getLibraryItems(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(LibraryScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
            String str3 = "CC(remember):LibraryProjectsScreens.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 577139175, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 577141116, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 577142627, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new SimpleDateFormat("yyyy/MM/dd HH:mm", Locale.getDefault());
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final SimpleDateFormat simpleDateFormat = (SimpleDateFormat) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            List<LibraryItemEntity> listLibraryScreen$lambda$1 = LibraryScreen$lambda$1(stateCollectAsStateWithLifecycle2);
            String strLibraryScreen$lambda$3 = LibraryScreen$lambda$3(mutableState4);
            String strLibraryScreen$lambda$6 = LibraryScreen$lambda$6(mutableState5);
            int i3 = i2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 577145787, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged = composerStartRestartGroup.changed(listLibraryScreen$lambda$1) | composerStartRestartGroup.changed(strLibraryScreen$lambda$3) | composerStartRestartGroup.changed(strLibraryScreen$lambda$6);
            ArrayList arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged && arrayListRememberedValue != Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState4;
                str = "CC(remember):LibraryProjectsScreens.kt#9igjgp";
            } else {
                List<LibraryItemEntity> listLibraryScreen$lambda$2 = LibraryScreen$lambda$1(stateCollectAsStateWithLifecycle2);
                ArrayList arrayList = new ArrayList();
                Iterator it2 = listLibraryScreen$lambda$2.iterator();
                while (it2.hasNext()) {
                    Object next = it2.next();
                    LibraryItemEntity libraryItemEntity = (LibraryItemEntity) next;
                    if (LibraryScreen$lambda$3(mutableState4) != null) {
                        it = it2;
                        mutableState2 = mutableState4;
                        if (!Intrinsics.areEqual(libraryItemEntity.getType(), LibraryScreen$lambda$3(mutableState2))) {
                            str2 = str3;
                        }
                        z = false;
                        if (z) {
                            arrayList.add(next);
                        }
                        it2 = it;
                        mutableState4 = mutableState2;
                        str3 = str2;
                    } else {
                        it = it2;
                        mutableState2 = mutableState4;
                    }
                    if (StringsKt.isBlank(LibraryScreen$lambda$6(mutableState5))) {
                        str2 = str3;
                    } else {
                        str2 = str3;
                        if (!StringsKt.contains((CharSequence) libraryItemEntity.getTitle(), (CharSequence) LibraryScreen$lambda$6(mutableState5), true) && !StringsKt.contains((CharSequence) libraryItemEntity.getPromptOrSummary(), (CharSequence) LibraryScreen$lambda$6(mutableState5), true)) {
                            z = false;
                        }
                        if (z) {
                            arrayList.add(next);
                        }
                        it2 = it;
                        mutableState4 = mutableState2;
                        str3 = str2;
                    }
                    z = true;
                    if (z) {
                        arrayList.add(next);
                    }
                    it2 = it;
                    mutableState4 = mutableState2;
                    str3 = str2;
                }
                mutableState = mutableState4;
                str = str3;
                arrayListRememberedValue = arrayList;
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            final List list = (List) arrayListRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -89555821, "C114@4931L212,120@5153L1248:LibraryProjectsScreens.kt#2thlc2");
            MutableState mutableState6 = mutableState;
            String str4 = str;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "کتابخانه RADIN" : "RADIN Library", LibraryScreen$lambda$1(stateCollectAsStateWithLifecycle2).size() + ServerSentEventKt.SPACE + (zAreEqual ? "مورد ذخیره شده" : "items"), onBack, null, null, composerStartRestartGroup, (i3 << 3) & 896, 24);
            composer2 = composerStartRestartGroup;
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), 0.0f, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1049paddingVpY3zN4$default);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 1884612522, "C123@5306L15,124@5353L67,121@5223L382,129@5618L40,131@5729L21,130@5671L720:LibraryProjectsScreens.kt#2thlc2");
            String strLibraryScreen$lambda$7 = LibraryScreen$lambda$6(mutableState5);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "library_search_input");
            ComposerKt.sourceInformationMarkerStart(composer2, 892079448, str4);
            Object objRememberedValue4 = composer2.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$0$0(mutableState5, (String) obj);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            final boolean z2 = zAreEqual;
            OutlinedTextFieldKt.OutlinedTextField(strLibraryScreen$lambda$7, (Function1<? super String, Unit>) objRememberedValue4, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-553035614, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$1(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composer2, 12583344, 12582912, 0, 6160248);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), composer2, 6);
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierHorizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer2, -1313197494, "C136@5948L23,137@6001L36,134@5853L203:LibraryProjectsScreens.kt#2thlc2");
            boolean z3 = LibraryScreen$lambda$3(mutableState6) == null;
            ComposerKt.sourceInformationMarkerStart(composer2, -1566379324, str4);
            Object objRememberedValue5 = composer2.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState6;
                objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$2$0$0(mutableState3);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue5);
            } else {
                mutableState3 = mutableState6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ChipKt.FilterChip(z3, (Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-701801408, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$2$1(z2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer2, 54), null, false, null, null, null, null, null, null, null, composer2, 432, 0, 4088);
            composer2.startReplaceGroup(-1566374299);
            ComposerKt.sourceInformation(composer2, "*142@6235L23,143@6292L44,140@6132L227");
            for (final LibraryItemType libraryItemType : LibraryItemType.getEntries()) {
                boolean zAreEqual2 = Intrinsics.areEqual(LibraryScreen$lambda$3(mutableState3), libraryItemType.getId());
                ComposerKt.sourceInformationMarkerStart(composer2, -1804629483, str4);
                boolean zChanged2 = composer2.changed(libraryItemType.ordinal());
                Object objRememberedValue6 = composer2.rememberedValue();
                if (zChanged2 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda19
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$2$2$0$0(libraryItemType, mutableState3);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue6, ComposableLambdaKt.rememberComposableLambda(1304794289, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda20
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LibraryProjectsScreensKt.LibraryScreen$lambda$10$0$2$2$1(z2, libraryItemType, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), null, false, null, null, null, null, null, null, null, composer2, 384, 0, 4088);
                z2 = z2;
                mutableState3 = mutableState3;
            }
            boolean z4 = z2;
            composer2.endReplaceGroup();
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
            if (list.isEmpty()) {
                composer2.startReplaceGroup(-88245080);
                ComposerKt.sourceInformation(composer2, "150@6449L271");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxSize$default);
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
                Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 74137550, "C153@6659L11,151@6513L193:LibraryProjectsScreens.kt#2thlc2");
                TextKt.m3156TextNvy7gAk(z4 ? "موردی در کتابخانه یافت نشد." : "Your library is empty.", null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer2, 0, 0, 262138);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-87821217);
                ComposerKt.sourceInformation(composer2, "160@6898L4164,157@6750L4312");
                PaddingValues paddingValuesM1040PaddingValues0680j_4 = PaddingKt.m1040PaddingValues0680j_4(Dp.m8124constructorimpl(16.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, 1659740055, str4);
                boolean zChangedInstance = composer2.changedInstance(list) | composer2.changedInstance(radinExtraColors) | composer2.changedInstance(simpleDateFormat) | composer2.changedInstance(context) | ((i3 & 14) == 4 || ((i3 & 8) != 0 && composer2.changedInstance(viewModel)));
                Object objRememberedValue7 = composer2.rememberedValue();
                if (zChangedInstance || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda21
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LibraryProjectsScreensKt.LibraryScreen$lambda$10$2$0(list, radinExtraColors, context, viewModel, simpleDateFormat, (LazyListScope) obj);
                        }
                    };
                    composer2.updateRememberedValue(function1);
                    objRememberedValue7 = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                LazyDslKt.LazyColumn(null, null, paddingValuesM1040PaddingValues0680j_4, false, horizontalOrVerticalM739spacedBy0680j_5, null, null, false, null, (Function1) objRememberedValue7, composer2, 24960, 491);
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
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.LibraryScreen$lambda$11(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final String LibraryScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String LibraryScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C124@5355L63:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-553035614, i, -1, "com.example.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:124)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجو در کتابخانه..." : "Search library...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$2$0$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$2$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C137@6003L32:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-701801408, i, -1, "com.example.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:137)");
            }
            TextKt.m3156TextNvy7gAk(z ? "همه" : "All", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$2$2$0$0(LibraryItemType libraryItemType, MutableState mutableState) {
        mutableState.setValue(libraryItemType.getId());
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$0$2$2$1(boolean z, LibraryItemType libraryItemType, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C143@6294L40:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1304794289, i, -1, "com.example.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:143)");
            }
            TextKt.m3156TextNvy7gAk(z ? libraryItemType.getLabelFa() : libraryItemType.getLabelEn(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit LibraryScreen$lambda$10$2$0(final List list, final RadinExtraColors radinExtraColors, final Context context, final RadinViewModel radinViewModel, final SimpleDateFormat simpleDateFormat, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LibraryProjectsScreensKt.LibraryScreen$lambda$10$2$0$0((LibraryItemEntity) obj);
            }
        };
        final LibraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$1 libraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(LibraryItemEntity libraryItemEntity) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((LibraryItemEntity) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return libraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$lambda$10$2$0$$inlined$items$default$4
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
                final LibraryItemEntity libraryItemEntity = (LibraryItemEntity) list.get(i);
                composer.startReplaceGroup(19529273);
                ComposerKt.sourceInformation(composer, "CN(item)*164@7093L11,168@7345L3685,162@6979L4051:LibraryProjectsScreens.kt#2thlc2");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                final RadinExtraColors radinExtraColors2 = radinExtraColors;
                final Context context2 = context;
                final RadinViewModel radinViewModel2 = radinViewModel;
                final SimpleDateFormat simpleDateFormat2 = simpleDateFormat;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(165327314, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$1$3$1$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        SimpleDateFormat simpleDateFormat3;
                        LibraryItemEntity libraryItemEntity2;
                        Context context3;
                        RadinViewModel radinViewModel3;
                        int i5;
                        String str;
                        int i6;
                        String str2;
                        int i7;
                        ImageVector graphicEq;
                        Composer composer3;
                        ComposerKt.sourceInformation(composer2, "C169@7371L3637:LibraryProjectsScreens.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(165327314, i4, -1, "com.example.ui.screens.LibraryScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:169)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
                        LibraryItemEntity libraryItemEntity3 = libraryItemEntity;
                        RadinExtraColors radinExtraColors3 = radinExtraColors2;
                        Context context4 = context2;
                        RadinViewModel radinViewModel4 = radinViewModel2;
                        SimpleDateFormat simpleDateFormat4 = simpleDateFormat2;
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 678647988, "C201@9390L549,207@10022L492,206@9968L730,218@10748L37,218@10727L255:LibraryProjectsScreens.kt#2thlc2");
                        if (libraryItemEntity3.getFilePath() != null && (Intrinsics.areEqual(libraryItemEntity3.getType(), LibraryItemType.IMAGE.getId()) || Intrinsics.areEqual(libraryItemEntity3.getType(), LibraryItemType.ENHANCED.getId()))) {
                            composer2.startReplaceGroup(678702454);
                            ComposerKt.sourceInformation(composer2, "175@7801L350");
                            libraryItemEntity2 = libraryItemEntity3;
                            context3 = context4;
                            radinViewModel3 = radinViewModel4;
                            simpleDateFormat3 = simpleDateFormat4;
                            SingletonAsyncImageKt.m8607AsyncImagegl8XCv8(new File(libraryItemEntity3.getFilePath()), libraryItemEntity3.getTitle(), ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(56.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f))), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composer2, 1572864, 0, 4024);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                            str2 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
                            str = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
                            i5 = 0;
                            i6 = -1159599143;
                            i7 = -553112988;
                        } else {
                            simpleDateFormat3 = simpleDateFormat4;
                            libraryItemEntity2 = libraryItemEntity3;
                            context3 = context4;
                            radinViewModel3 = radinViewModel4;
                            composer2.startReplaceGroup(679110910);
                            ComposerKt.sourceInformation(composer2, "182@8221L1110");
                            Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(56.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f))), Color.m5311copywmQWz5c$default(radinExtraColors3.m8900getAccent0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
                            Alignment center = Alignment.INSTANCE.getCenter();
                            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                            i5 = 0;
                            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                            str = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
                            i6 = -1159599143;
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM285backgroundbw27NRU$default);
                            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
                            str2 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
                            i7 = -553112988;
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
                            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                            BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 1237257806, "C189@8640L657:LibraryProjectsScreens.kt#2thlc2");
                            String type = libraryItemEntity2.getType();
                            if (Intrinsics.areEqual(type, LibraryItemType.VIDEO_PLAN.getId())) {
                                graphicEq = MovieKt.getMovie(Icons.Outlined.INSTANCE);
                            } else if (Intrinsics.areEqual(type, LibraryItemType.MUSIC_PLAN.getId())) {
                                graphicEq = MusicNoteKt.getMusicNote(Icons.Outlined.INSTANCE);
                            } else {
                                graphicEq = Intrinsics.areEqual(type, LibraryItemType.AUDIO.getId()) ? GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE) : ImageKt.getImage(Icons.Outlined.INSTANCE);
                            }
                            IconKt.m2604Iconww6aTOc(graphicEq, (String) null, (Modifier) null, radinExtraColors3.m8900getAccent0d7_KjU(), composer2, 48, 4);
                            composer3 = composer2;
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            ComposerKt.sourceInformationMarkerEnd(composer3);
                            composer3.endReplaceGroup();
                        }
                        Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
                        ComposerKt.sourceInformationMarkerStart(composer3, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                        MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer3, i5);
                        ComposerKt.sourceInformationMarkerStart(composer3, i6, str);
                        int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, i5));
                        CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierWeight$default);
                        Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                        ComposerKt.sourceInformationMarkerStart(composer3, i7, str2);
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
                        Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer3, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                        ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer3, -782758899, "C202@9502L10,202@9463L109,203@9654L10,203@9698L11,203@9605L136,204@9835L10,204@9880L11,204@9774L135:LibraryProjectsScreens.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(libraryItemEntity2.getTitle(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getTitleSmall(), composer2, 0, 24960, 110590);
                        TextKt.m3156TextNvy7gAk(libraryItemEntity2.getPromptOrSummary(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 24576, 114682);
                        String str3 = simpleDateFormat3.format(new Date(libraryItemEntity2.getCreatedAt()));
                        Intrinsics.checkNotNullExpressionValue(str3, "format(...)");
                        TextKt.m3156TextNvy7gAk(str3, null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 576154170, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                        final LibraryItemEntity libraryItemEntity4 = libraryItemEntity2;
                        final Context context5 = context3;
                        boolean zChangedInstance = composer2.changedInstance(libraryItemEntity4) | composer2.changedInstance(context5);
                        Object objRememberedValue = composer2.rememberedValue();
                        if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$1$3$1$2$1$1$3$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    String filePath = libraryItemEntity4.getFilePath();
                                    if (filePath != null && new File(filePath).exists()) {
                                        MediaStorageHelper mediaStorageHelper = MediaStorageHelper.INSTANCE;
                                        Context context6 = context5;
                                        File file = new File(filePath);
                                        String mimeType = libraryItemEntity4.getMimeType();
                                        if (mimeType == null) {
                                            mimeType = "*/*";
                                        }
                                        MediaStorageHelper.shareFile$default(mediaStorageHelper, context6, file, mimeType, null, 8, null);
                                        return;
                                    }
                                    MediaStorageHelper.shareText$default(MediaStorageHelper.INSTANCE, context5, libraryItemEntity4.getTitle() + "\n" + libraryItemEntity4.getPromptOrSummary(), null, 4, null);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$LibraryProjectsScreensKt.INSTANCE.getLambda$1027091216$app(), composer2, 1572864, 62);
                        ComposerKt.sourceInformationMarkerStart(composer2, 576176947, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                        final RadinViewModel radinViewModel5 = radinViewModel3;
                        boolean zChangedInstance2 = composer2.changedInstance(radinViewModel5) | composer2.changedInstance(libraryItemEntity4);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$LibraryScreen$1$3$1$2$1$1$4$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel5.deleteLibraryItem(libraryItemEntity4);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$LibraryProjectsScreensKt.INSTANCE.m8730getLambda$519207303$app(), composer2, 1572864, 62);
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
    public static final Object LibraryScreen$lambda$10$2$0$0(LibraryItemEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    public static final void ProjectsScreen(RadinViewModel radinViewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        final RadinViewModel viewModel = radinViewModel;
        onBack = onBack;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(1023579416);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ProjectsScreen)N(viewModel,onBack)234@11177L28,235@11245L29,236@11314L29,237@11393L29,239@11497L7,241@11528L34,242@11582L49,243@11653L31,244@11706L31,247@11792L11,248@11847L521,262@12376L3369,246@11743L4002:LibraryProjectsScreens.kt#2thlc2");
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
                ComposerKt.traceEventStart(1023579416, i2, -1, "com.example.ui.screens.ProjectsScreen (LibraryProjectsScreens.kt:233)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getProjects(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getConversations(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(ProjectsScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 112321914, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final MutableState mutableState = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 112323657, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 112325911, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            final MutableState mutableState3 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 112327607, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState4 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ScaffoldKt.m2849ScaffoldTvnljyQ(null, null, null, null, ComposableLambdaKt.rememberComposableLambda(1699555889, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$15(radinExtraColors, mutableState2, mutableState3, mutableState4, mutableState, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), 0, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), 0L, null, ComposableLambdaKt.rememberComposableLambda(-369199511, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$16(zAreEqual, onBack, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, radinExtraColors, viewModel, (PaddingValues) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805330944, 431);
            composerStartRestartGroup = composerStartRestartGroup;
            if (ProjectsScreen$lambda$4(mutableState)) {
                composerStartRestartGroup.startReplaceGroup(-808734729);
                ComposerKt.sourceInformation(composerStartRestartGroup, "328@15821L22,348@16812L376,359@17218L119,329@15865L51,330@15937L845,327@15777L1571");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 112459278, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda34
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.ProjectsScreen$lambda$17$0(mutableState);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                viewModel = radinViewModel;
                AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(187529189, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda35
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$18(viewModel, mutableState3, mutableState4, mutableState2, mutableState, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1586482791, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$19(mutableState, zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(-1309530903, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda37
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$20(zAreEqual, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(1537429546, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$21(mutableState3, zAreEqual, mutableState4, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                composerStartRestartGroup = composerStartRestartGroup;
                composerStartRestartGroup.endReplaceGroup();
            } else {
                viewModel = radinViewModel;
                composerStartRestartGroup.startReplaceGroup(-807209622);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$22(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean ProjectsScreen$lambda$4(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ProjectsScreen$lambda$5(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final ProjectEntity ProjectsScreen$lambda$7(MutableState<ProjectEntity> mutableState) {
        return mutableState.getValue();
    }

    private static final String ProjectsScreen$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String ProjectsScreen$lambda$13(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$15$0$0(MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        mutableState.setValue(null);
        mutableState2.setValue("");
        mutableState3.setValue("");
        ProjectsScreen$lambda$5(mutableState4, true);
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$15(RadinExtraColors radinExtraColors, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C250@11909L162,249@11861L497:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1699555889, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:249)");
            }
            long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
            Modifier modifierTestTag = TestTagKt.testTag(WindowInsetsPadding_androidKt.navigationBarsPadding(Modifier.INSTANCE), "add_project_fab");
            ComposerKt.sourceInformationMarkerStart(composer, 1185638995, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$15$0$0(mutableState, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            FloatingActionButtonKt.m2558FloatingActionButtonXz6DiA((Function0) objRememberedValue, modifierTestTag, null, jM8900getAccent0d7_KjU, 0L, null, null, ComposableSingletons$LibraryProjectsScreensKt.INSTANCE.getLambda$899785839$app(), composer, 12582918, 116);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$16(final boolean z, Function0 function0, final State state, final State state2, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, PaddingValues innerPadding, Composer composer, int i) {
        int i2;
        Intrinsics.checkNotNullParameter(innerPadding, "innerPadding");
        ComposerKt.sourceInformation(composer, "CN(innerPadding)263@12402L3337:LibraryProjectsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | (composer.changed(innerPadding) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-369199511, i2, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:263)");
            }
            Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(PaddingKt.padding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), innerPadding));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierStatusBarsPadding);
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
            ComposerKt.sourceInformationMarkerStart(composer, -67044847, "C269@12574L240:LibraryProjectsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(z ? "پروژه\u200cهای RADIN" : "RADIN Projects", z ? "مدیریت فضاهای کاری و گفتگوها" : "Workspaces & threads", function0, null, null, composer, 0, 24);
            if (ProjectsScreen$lambda$1(state).isEmpty()) {
                composer.startReplaceGroup(-66856461);
                ComposerKt.sourceInformation(composer, "276@12870L304");
                Modifier modifierFillMaxSize$default = SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null);
                Alignment center = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierFillMaxSize$default);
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
                ComposerKt.sourceInformationMarkerStart(composer, -1572298519, "C279@13105L11,277@12938L218:LibraryProjectsScreens.kt#2thlc2");
                TextKt.m3156TextNvy7gAk(z ? "اولین پروژه خود را بسازید." : "Create your first project workspace.", null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262138);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-66449028);
                ComposerKt.sourceInformation(composer, "286@13372L2343,283@13212L2503");
                PaddingValues paddingValuesM1040PaddingValues0680j_4 = PaddingKt.m1040PaddingValues0680j_4(Dp.m8124constructorimpl(16.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composer, -971969338, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                boolean zChanged = composer.changed(state) | composer.changed(state2) | composer.changedInstance(radinExtraColors) | composer.changedInstance(radinViewModel) | composer.changed(z);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    Function1 function1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda26
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return LibraryProjectsScreensKt.ProjectsScreen$lambda$16$0$1$0(state, radinExtraColors, radinViewModel, state2, z, (LazyListScope) obj);
                        }
                    };
                    composer.updateRememberedValue(function1);
                    objRememberedValue = function1;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                LazyDslKt.LazyColumn(null, null, paddingValuesM1040PaddingValues0680j_4, false, horizontalOrVerticalM739spacedBy0680j_4, null, null, false, null, (Function1) objRememberedValue, composer, 24960, 491);
                composer.endReplaceGroup();
            }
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
    public static final Unit ProjectsScreen$lambda$16$0$1$0(State state, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final State state2, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<ProjectEntity> listProjectsScreen$lambda$1 = ProjectsScreen$lambda$1(state);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda40
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return LibraryProjectsScreensKt.ProjectsScreen$lambda$16$0$1$0$0((ProjectEntity) obj);
            }
        };
        final LibraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$1 libraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ProjectEntity projectEntity) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ProjectEntity) obj);
            }
        };
        LazyColumn.items(listProjectsScreen$lambda$1.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listProjectsScreen$lambda$1.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return libraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$1.invoke(listProjectsScreen$lambda$1.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$lambda$16$0$1$0$$inlined$items$default$4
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
                int i4 = 0;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final ProjectEntity projectEntity = (ProjectEntity) listProjectsScreen$lambda$1.get(i);
                composer.startReplaceGroup(-216952881);
                ComposerKt.sourceInformation(composer, "CN(proj)*291@13667L11,296@13997L47,297@14072L1603,289@13545L2130:LibraryProjectsScreens.kt#2thlc2");
                List listProjectsScreen$lambda$2 = LibraryProjectsScreensKt.ProjectsScreen$lambda$2(state2);
                if (!(listProjectsScreen$lambda$2 instanceof Collection) || !listProjectsScreen$lambda$2.isEmpty()) {
                    Iterator it = listProjectsScreen$lambda$2.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((ConversationEntity) it.next()).getProjectId(), projectEntity.getId()) && (i4 = i4 + 1) < 0) {
                            CollectionsKt.throwCountOverflow();
                        }
                    }
                }
                final int i5 = i4;
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLow();
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(20.0f)));
                ComposerKt.sourceInformationMarkerStart(composer, 131563837, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(projectEntity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final RadinViewModel radinViewModel2 = radinViewModel;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$2$1$2$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            radinViewModel2.startNewChat(projectEntity.getId());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final RadinExtraColors radinExtraColors2 = radinExtraColors;
                final RadinViewModel radinViewModel3 = radinViewModel;
                final boolean z2 = z;
                SurfaceKt.m3013SurfaceT9BRK9s(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue, 15, null), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-174735767, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$2$1$2$1$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i6) {
                        ComposerKt.sourceInformation(composer2, "C298@14102L1547:LibraryProjectsScreens.kt#2thlc2");
                        if (!composer2.shouldExecute((i6 & 3) != 2, i6 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-174735767, i6, -1, "com.example.ui.screens.ProjectsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:298)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
                        RadinExtraColors radinExtraColors3 = radinExtraColors2;
                        final RadinViewModel radinViewModel4 = radinViewModel3;
                        final ProjectEntity projectEntity2 = projectEntity;
                        int i7 = i5;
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 1459607103, "C303@14404L108,304@14545L812,315@15411L36,315@15390L229:LibraryProjectsScreens.kt#2thlc2");
                        IconKt.m2604Iconww6aTOc(FolderKt.getFolder(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(28.0f)), radinExtraColors3.m8900getAccent0d7_KjU(), composer2, 432, 0);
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 793524599, "C305@14660L10,305@14622L61,311@15201L10,309@15004L319:LibraryProjectsScreens.kt#2thlc2");
                        TextKt.m3156TextNvy7gAk(projectEntity2.getName(), null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getTitleMedium(), composer2, 0, 0, 131070);
                        Composer composer3 = composer2;
                        if (!StringsKt.isBlank(projectEntity2.getDescription())) {
                            composer3.startReplaceGroup(793680559);
                            ComposerKt.sourceInformation(composer3, "307@14842L10,307@14886L11,307@14797L132");
                            TextKt.m3156TextNvy7gAk(projectEntity2.getDescription(), null, MaterialTheme.INSTANCE.getColorScheme(composer3, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getBodySmall(), composer2, 0, 24576, 114682);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(793845107);
                            composer3.endReplaceGroup();
                        }
                        TextKt.m3156TextNvy7gAk(i7 + ServerSentEventKt.SPACE + (z3 ? "گفتگو • لمس برای چت جدید" : "chats • Tap for new chat"), null, radinExtraColors3.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelSmall(), composer2, 0, 0, 131066);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, 47115145, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                        boolean zChangedInstance2 = composer2.changedInstance(radinViewModel4) | composer2.changedInstance(projectEntity2);
                        Object objRememberedValue2 = composer2.rememberedValue();
                        if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$ProjectsScreen$2$1$2$1$2$2$1$2$1
                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.INSTANCE;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    radinViewModel4.deleteProject(projectEntity2.getId());
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue2);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        IconButtonKt.IconButton((Function0) objRememberedValue2, null, false, null, null, null, ComposableSingletons$LibraryProjectsScreensKt.INSTANCE.getLambda$378516647$app(), composer2, 1572864, 62);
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
    public static final Object ProjectsScreen$lambda$16$0$1$0$0(ProjectEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$17$0(MutableState mutableState) {
        ProjectsScreen$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$20(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C329@15867L47:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1309530903, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:329)");
            }
            TextKt.m3156TextNvy7gAk(z ? "پروژه جدید" : "New Project", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$21(final MutableState mutableState, final boolean z, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C331@15955L813:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1537429546, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:331)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -623365064, "C334@16137L18,335@16189L51,332@16035L361,341@16519L18,342@16571L58,339@16417L333:LibraryProjectsScreens.kt#2thlc2");
            String strProjectsScreen$lambda$10 = ProjectsScreen$lambda$10(mutableState);
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "project_name_input");
            ComposerKt.sourceInformationMarkerStart(composer, 1642462002, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$21$0$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strProjectsScreen$lambda$10, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1732381370, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$21$0$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12582912, 0, 8257464);
            String strProjectsScreen$lambda$13 = ProjectsScreen$lambda$13(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1642474226, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$21$0$2$0(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strProjectsScreen$lambda$13, (Function1<? super String, Unit>) objRememberedValue2, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1960165489, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$21$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 3, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 100663296, 0, 8126392);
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
    public static final Unit ProjectsScreen$lambda$21$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$21$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C335@16191L47:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1732381370, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:335)");
            }
            TextKt.m3156TextNvy7gAk(z ? "نام پروژه" : "Project Name", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$21$0$2$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$21$0$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C342@16573L54:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1960165489, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:342)");
            }
            TextKt.m3156TextNvy7gAk(z ? "توضیحات (اختیاری)" : "Description", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$18(final RadinViewModel radinViewModel, final MutableState mutableState, final MutableState mutableState2, final MutableState mutableState3, final MutableState mutableState4, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C350@16868L157,355@17099L75,349@16830L344:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(187529189, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:349)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -173073854, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                Function0 function0 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda52
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$18$0$0(radinViewModel, mutableState, mutableState2, mutableState3, mutableState4);
                    }
                };
                composer.updateRememberedValue(function0);
                objRememberedValue = function0;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, !StringsKt.isBlank(ProjectsScreen$lambda$10(mutableState)), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1837920299, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda53
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$18$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 506);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$18$0$0(RadinViewModel radinViewModel, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4) {
        String strProjectsScreen$lambda$10 = ProjectsScreen$lambda$10(mutableState);
        String strProjectsScreen$lambda$13 = ProjectsScreen$lambda$13(mutableState2);
        ProjectEntity projectEntityProjectsScreen$lambda$7 = ProjectsScreen$lambda$7(mutableState3);
        radinViewModel.createOrUpdateProject(strProjectsScreen$lambda$10, strProjectsScreen$lambda$13, projectEntityProjectsScreen$lambda$7 != null ? projectEntityProjectsScreen$lambda$7.getId() : null);
        ProjectsScreen$lambda$5(mutableState4, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$18$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C356@17121L35:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1837920299, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:356)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ذخیره" : "Save", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit ProjectsScreen$lambda$19(final MutableState mutableState, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C360@17257L22,360@17281L42,360@17236L87:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1586482791, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous> (LibraryProjectsScreens.kt:360)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -103426659, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda24
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ProjectsScreen$lambda$19$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(714096676, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda25
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.ProjectsScreen$lambda$19$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$19$0$0(MutableState mutableState) {
        ProjectsScreen$lambda$5(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ProjectsScreen$lambda$19$1(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C360@17283L38:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 17) != 16, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(714096676, i, -1, "com.example.ui.screens.ProjectsScreen.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:360)");
            }
            TextKt.m3156TextNvy7gAk(z ? "انصراف" : "Cancel", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:165:0x0a67  */
    /* JADX WARN: Code duplicated, block: B:168:0x0ad6  */
    /* JADX WARN: Code duplicated, block: B:169:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:172:0x0b5f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0b6b  */
    /* JADX WARN: Code duplicated, block: B:176:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0be3  */
    /* JADX WARN: Code duplicated, block: B:180:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:189:0x0c55  */
    /* JADX WARN: Code duplicated, block: B:194:0x0c65  */
    /* JADX WARN: Code duplicated, block: B:198:0x0cd3 A[LOOP:2: B:196:0x0ccd->B:198:0x0cd3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:201:0x0d5d  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r51v3 */
    /* JADX WARN: Type inference failed for: r51v4 */
    /* JADX WARN: Type inference failed for: r51v5 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /* JADX WARN: Type inference failed for: r9v18, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r9v19 */
    public static final void PersonalizationScreen(RadinViewModel radinViewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        Composer composer2;
        RadinViewModel radinViewModel2;
        boolean zChanged;
        Object obj;
        ?? r9;
        float f;
        float f2;
        String str;
        Function0<ComposeUiNode> constructor;
        Object objRememberedValue;
        final MutableState mutableState;
        ?? r51;
        Object objRememberedValue2;
        final RadinViewModel viewModel = radinViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-2041674458);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonalizationScreen)N(viewModel,onBack)371@17460L28,372@17505L24,373@17569L29,374@17638L29,376@17742L7,378@17776L75,379@17868L73,380@17960L77,381@18060L85,382@18171L75,383@18268L31,388@18406L11,385@18305L5334:LibraryProjectsScreens.kt#2thlc2");
        int i2 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2041674458, i2, -1, "com.example.ui.screens.PersonalizationScreen (LibraryProjectsScreens.kt:370)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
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
            State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getMemories(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            String assistantName = PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getAssistantName();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750913201, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged2 = composerStartRestartGroup.changed(assistantName);
            Object objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getAssistantName(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            final MutableState mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String responseTone = PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getResponseTone();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750916143, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged3 = composerStartRestartGroup.changed(responseTone);
            Object objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (zChanged3 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getResponseTone(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            MutableState mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String responseLength = PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getResponseLength();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750919091, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged4 = composerStartRestartGroup.changed(responseLength);
            Object objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (zChanged4 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getResponseLength(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            MutableState mutableState4 = (MutableState) objRememberedValue6;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String customInstructions = PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getCustomInstructions();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750922299, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(customInstructions);
            Object objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (zChanged5 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getCustomInstructions(), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            }
            final MutableState mutableState5 = (MutableState) objRememberedValue7;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            boolean memoryEnabled = PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getMemoryEnabled();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750925841, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged6 = composerStartRestartGroup.changed(memoryEnabled);
            Object objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (zChanged6 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(Boolean.valueOf(PersonalizationScreen$lambda$0(stateCollectAsStateWithLifecycle).getMemoryEnabled()), null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue8 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState6 = (MutableState) objRememberedValue8;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 750928901, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue9);
            }
            MutableState mutableState7 = (MutableState) objRememberedValue9;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            int i3 = i2;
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 364474411, "C392@18517L213,401@18843L21,398@18740L4893:LibraryProjectsScreens.kt#2thlc2");
            MutableState mutableState8 = mutableState3;
            MutableState mutableState9 = mutableState4;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "شخصی\u200cسازی" : "Personalization", zAreEqual ? "سبک پاسخ\u200cگویی و حافظه" : "Instructions & Memory", onBack, null, null, composerStartRestartGroup, (i3 << 3) & 896, 24);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -287207455, "C407@19089L22,408@19137L54,405@18999L294,413@19373L10,413@19307L88,415@19466L21,414@19408L396,423@19890L10,423@19818L94,424@19925L262,432@20288L19,433@20333L93,430@20201L373,439@20588L428,449@21064L312,457@21566L87,448@21030L623,461@21667L40,462@21804L10,462@21720L107,463@21840L805,499@23582L41:LibraryProjectsScreens.kt#2thlc2");
            String strPersonalizationScreen$lambda$3 = PersonalizationScreen$lambda$3(mutableState2);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1394739800, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged7 = composerStartRestartGroup.changed(mutableState2);
            Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
            if (zChanged7 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue10 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$0$0(mutableState2, (String) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalizationScreen$lambda$3, (Function1<? super String, Unit>) objRememberedValue10, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(794001196, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$1(zAreEqual, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composerStartRestartGroup, 1573248, 12582912, 0, 8257464);
            TextKt.m3156TextNvy7gAk(zAreEqual ? "لحن پاسخ\u200cگویی" : "Tone", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), composerStartRestartGroup, 0, 0, 131070);
            Composer composer3 = composerStartRestartGroup;
            Modifier modifierHorizontalScroll$default = ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer3, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer3, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer3, 6);
            ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierHorizontalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer3, -769116987, "C:LibraryProjectsScreens.kt#2thlc2");
            composer3.startReplaceGroup(-578997384);
            ComposerKt.sourceInformation(composer3, "*419@19738L12,419@19760L11,419@19695L77");
            char c = 3;
            for (Iterator it = CollectionsKt.listOf((Object[]) new String[]{"professional", "friendly", "concise", "academic", "creative"}).iterator(); it.hasNext(); it = it) {
                final String str2 = (String) it.next();
                boolean zAreEqual2 = Intrinsics.areEqual(PersonalizationScreen$lambda$6(mutableState8), str2);
                ComposerKt.sourceInformationMarkerStart(composer3, -432582382, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                final MutableState mutableState10 = mutableState8;
                boolean zChanged8 = composer3.changed(mutableState10) | composer3.changed(str2);
                Object objRememberedValue11 = composer3.rememberedValue();
                if (zChanged8 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$2$0$0$0(str2, mutableState10);
                        }
                    };
                    composer3.updateRememberedValue(objRememberedValue11);
                }
                ComposerKt.sourceInformationMarkerEnd(composer3);
                Composer composer4 = composer3;
                ChipKt.FilterChip(zAreEqual2, (Function0) objRememberedValue11, ComposableLambdaKt.rememberComposableLambda(-2044582925, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$2$0$1(str2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer3, 54), null, false, null, null, null, null, null, null, null, composer4, 384, 0, 4088);
                mutableState8 = mutableState10;
                c = 3;
                composer3 = composer4;
            }
            final MutableState mutableState11 = mutableState8;
            composer3.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            composer3.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            ComposerKt.sourceInformationMarkerEnd(composer3);
            Composer composer5 = composer3;
            TextKt.m3156TextNvy7gAk(zAreEqual ? "طول پاسخ" : "Response Length", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer3, 6).getLabelLarge(), composer5, 0, 0, 131070);
            Composer composer6 = composer5;
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer6, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composer6, 6);
            ComposerKt.sourceInformationMarkerStart(composer6, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer6, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer6.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer6, companion);
            Function0<ComposeUiNode> constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer6, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer6.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer6.startReusableNode();
            if (composer6.getInserting()) {
                composer6.createNode(constructor5);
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
            ComposerKt.sourceInformationMarkerStart(composer6, 1808689800, "C:LibraryProjectsScreens.kt#2thlc2");
            composer6.startReplaceGroup(-1188579917);
            ComposerKt.sourceInformation(composer6, "*426@20119L14,426@20143L11,426@20074L81");
            Iterator it2 = CollectionsKt.listOf((Object[]) new String[]{"short", "balanced", "detailed"}).iterator();
            while (it2.hasNext()) {
                final String str3 = (String) it2.next();
                boolean zAreEqual3 = Intrinsics.areEqual(PersonalizationScreen$lambda$9(mutableState9), str3);
                ComposerKt.sourceInformationMarkerStart(composer6, 2077950795, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                final MutableState mutableState12 = mutableState9;
                boolean zChanged9 = composer6.changed(mutableState12) | composer6.changed(str3);
                Iterator it3 = it2;
                Object objRememberedValue12 = composer6.rememberedValue();
                if (zChanged9 || objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$3$0$0$0(str3, mutableState12);
                        }
                    };
                    composer6.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composer6);
                Composer composer7 = composer6;
                ChipKt.FilterChip(zAreEqual3, (Function0) objRememberedValue12, ComposableLambdaKt.rememberComposableLambda(433066090, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$3$0$1(str3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer6, 54), null, false, null, null, null, null, null, null, null, composer7, 384, 0, 4088);
                mutableState9 = mutableState12;
                composer6 = composer7;
                it2 = it3;
            }
            final MutableState mutableState13 = mutableState9;
            composer6.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            composer6.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            ComposerKt.sourceInformationMarkerEnd(composer6);
            String strPersonalizationScreen$lambda$12 = PersonalizationScreen$lambda$12(mutableState5);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer6, -1394701435, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged10 = composer6.changed(mutableState5);
            Object objRememberedValue13 = composer6.rememberedValue();
            if (zChanged10 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$4$0(mutableState5, (String) obj2);
                    }
                };
                composer6.updateRememberedValue(objRememberedValue13);
            }
            ComposerKt.sourceInformationMarkerEnd(composer6);
            Composer composer8 = composer6;
            OutlinedTextFieldKt.OutlinedTextField(strPersonalizationScreen$lambda$12, (Function1<? super String, Unit>) objRememberedValue13, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1008173411, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$5(zAreEqual, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer6, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, false, 0, 3, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composer8, 1573248, 805306368, 0, 5767096);
            Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer8, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer8, 54);
            ComposerKt.sourceInformationMarkerStart(composer8, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer8, 0));
            CompositionLocalMap currentCompositionLocalMap5 = composer8.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composer8, modifierFillMaxWidth$default3);
            Function0<ComposeUiNode> constructor6 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer8.startReusableNode();
            if (composer8.getInserting()) {
                composer8.createNode(constructor6);
            } else {
                composer8.useNode();
            }
            Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composer8);
            Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer8, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer8, -1191857998, "C444@20891L10,444@20807L105,445@20979L22,445@20929L73:LibraryProjectsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(zAreEqual ? "فعال\u200cسازی حافظه هوشمند" : "Enable Memory", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer8, 6).getBodyLarge(), composer8, 0, 0, 131070);
            boolean zPersonalizationScreen$lambda$15 = PersonalizationScreen$lambda$15(mutableState6);
            ComposerKt.sourceInformationMarkerStart(composer8, 1347031620, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChanged11 = composer8.changed(mutableState6);
            Object objRememberedValue14 = composer8.rememberedValue();
            if (zChanged11 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue14 = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$6$0$0(mutableState6, ((Boolean) obj2).booleanValue());
                    }
                };
                composer8.updateRememberedValue(objRememberedValue14);
            }
            ComposerKt.sourceInformationMarkerEnd(composer8);
            SwitchKt.Switch(zPersonalizationScreen$lambda$15, (Function1) objRememberedValue14, null, null, false, null, null, composer8, 0, 124);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            composer8.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ComposerKt.sourceInformationMarkerEnd(composer8);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(radinExtraColors.getButtonRadiusDp()));
            Modifier modifierTestTag = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(50.0f)), "save_personalization_button");
            ComposerKt.sourceInformationMarkerStart(composer8, -1394676310, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer8.changedInstance(coroutineScope);
            int i4 = i3 & 14;
            if (i4 != 4) {
                radinViewModel2 = radinViewModel;
                boolean z = (i3 & 8) != 0 && composer8.changedInstance(radinViewModel2);
                zChanged = zChangedInstance | z | composer8.changed(mutableState2) | composer8.changed(mutableState11) | composer8.changed(mutableState13) | composer8.changed(mutableState5) | composer8.changed(mutableState6) | composer8.changed(zAreEqual);
                Object objRememberedValue15 = composer8.rememberedValue();
                if (!zChanged || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                    r9 = 1;
                    f = 0.0f;
                    viewModel = radinViewModel2;
                    obj = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$7$0(coroutineScope, viewModel, zAreEqual, mutableState2, mutableState11, mutableState13, mutableState5, mutableState6);
                        }
                    };
                    composer8.updateRememberedValue(obj);
                } else {
                    viewModel = radinViewModel2;
                    obj = objRememberedValue15;
                    r9 = 1;
                    f = 0.0f;
                }
                ComposerKt.sourceInformationMarkerEnd(composer8);
                f2 = f;
                ButtonKt.Button((Function0) obj, modifierTestTag, false, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1495241470, r9, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$8(zAreEqual, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer8, r54), composer8, 805306416, 500);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer8, 6);
                if (zAreEqual) {
                    str = "موارد حافظه ذخیره\u200cشده";
                } else {
                    str = "Saved Memories";
                }
                TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer8, 6).getTitleMedium(), composer8, 0, 0, 131070);
                Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composer8, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, centerVertically2, composer8, 54);
                ComposerKt.sourceInformationMarkerStart(composer8, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer8, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composer8.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer8, companion2);
                constructor = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composer8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composer8.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composer8.startReusableNode();
                if (composer8.getInserting()) {
                    composer8.createNode(constructor);
                } else {
                    composer8.useNode();
                }
                Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer8);
                Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer8, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer8, 102575543, "C466@22056L18,467@22110L90,464@21962L348,472@22365L117,477@22556L75,471@22327L304:LibraryProjectsScreens.kt#2thlc2");
                String strPersonalizationScreen$lambda$18 = PersonalizationScreen$lambda$18(mutableState7);
                Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer8, -412330751, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                objRememberedValue = composer8.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    mutableState = mutableState7;
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda57
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$0$0(mutableState, (String) obj2);
                        }
                    };
                    composer8.updateRememberedValue(objRememberedValue);
                } else {
                    mutableState = mutableState7;
                }
                ComposerKt.sourceInformationMarkerEnd(composer8);
                OutlinedTextFieldKt.OutlinedTextField(strPersonalizationScreen$lambda$18, (Function1<? super String, Unit>) objRememberedValue, modifierWeight$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-836019992, r9, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda58
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$1(zAreEqual, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer8, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer8, 12582960, 12582912, 0, 8257400);
                ComposerKt.sourceInformationMarkerStart(composer8, -412320764, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
                if (i4 != 4 || ((i3 & 8) != 0 && composer8.changedInstance(viewModel))) {
                    r51 = r9;
                } else {
                    r51 = 0;
                }
                objRememberedValue2 = composer8.rememberedValue();
                if (r51 == 0 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$2$0(viewModel, mutableState);
                        }
                    };
                    composer8.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composer8);
                ButtonKt.Button((Function0) objRememberedValue2, null, !StringsKt.isBlank(PersonalizationScreen$lambda$18(mutableState)), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1703731553, r9, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$3(zAreEqual, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer8, 54), composer8, 805306368, 506);
                composer2 = composer8;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.startReplaceGroup(-1394624393);
                ComposerKt.sourceInformation(composer2, "*485@22807L11,487@22914L641,483@22701L854");
                for (final MemoryEntity memoryEntity : PersonalizationScreen$lambda$1(stateCollectAsStateWithLifecycle2)) {
                    Composer composer9 = composer2;
                    SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, r9, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(900865114, r9, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj2, Object obj3) {
                            return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$10$0(memoryEntity, viewModel, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer9, 12582918, 120);
                    composer2 = composer9;
                }
                composer2.endReplaceGroup();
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
                radinViewModel2 = radinViewModel;
            }
            zChanged = zChangedInstance | z | composer8.changed(mutableState2) | composer8.changed(mutableState11) | composer8.changed(mutableState13) | composer8.changed(mutableState5) | composer8.changed(mutableState6) | composer8.changed(zAreEqual);
            Object objRememberedValue16 = composer8.rememberedValue();
            if (zChanged) {
                r9 = 1;
                f = 0.0f;
                viewModel = radinViewModel2;
                obj = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$7$0(coroutineScope, viewModel, zAreEqual, mutableState2, mutableState11, mutableState13, mutableState5, mutableState6);
                    }
                };
                composer8.updateRememberedValue(obj);
            } else {
                r9 = 1;
                f = 0.0f;
                viewModel = radinViewModel2;
                obj = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$7$0(coroutineScope, viewModel, zAreEqual, mutableState2, mutableState11, mutableState13, mutableState5, mutableState6);
                    }
                };
                composer8.updateRememberedValue(obj);
            }
            ComposerKt.sourceInformationMarkerEnd(composer8);
            f2 = f;
            ButtonKt.Button((Function0) obj, modifierTestTag, false, roundedCornerShapeM1377RoundedCornerShape0680j_5, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1495241470, r9, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$8(zAreEqual, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer8, r54), composer8, 805306416, 500);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer8, 6);
            if (zAreEqual) {
                str = "موارد حافظه ذخیره\u200cشده";
            } else {
                str = "Saved Memories";
            }
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer8, 6).getTitleMedium(), composer8, 0, 0, 131070);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_8 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer8, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion3 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_8, centerVertically3, composer8, 54);
            ComposerKt.sourceInformationMarkerStart(composer8, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer8, 0));
            CompositionLocalMap currentCompositionLocalMap7 = composer8.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composer8, companion3);
            constructor = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer8, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer8.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer8.startReusableNode();
            if (composer8.getInserting()) {
                composer8.createNode(constructor);
            } else {
                composer8.useNode();
            }
            Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composer8);
            Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer8, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer8, 102575543, "C466@22056L18,467@22110L90,464@21962L348,472@22365L117,477@22556L75,471@22327L304:LibraryProjectsScreens.kt#2thlc2");
            String strPersonalizationScreen$lambda$19 = PersonalizationScreen$lambda$18(mutableState7);
            Modifier modifierWeight$default2 = RowScope.weight$default(rowScopeInstance5, Modifier.INSTANCE, 1.0f, false, 2, null);
            ComposerKt.sourceInformationMarkerStart(composer8, -412330751, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            objRememberedValue = composer8.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState = mutableState7;
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$0$0(mutableState, (String) obj2);
                    }
                };
                composer8.updateRememberedValue(objRememberedValue);
            } else {
                mutableState = mutableState7;
            }
            ComposerKt.sourceInformationMarkerEnd(composer8);
            OutlinedTextFieldKt.OutlinedTextField(strPersonalizationScreen$lambda$19, (Function1<? super String, Unit>) objRememberedValue, modifierWeight$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-836019992, r9, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda58
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$1(zAreEqual, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer8, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer8, 12582960, 12582912, 0, 8257400);
            ComposerKt.sourceInformationMarkerStart(composer8, -412320764, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            if (i4 != 4) {
                r51 = r9;
            } else {
                r51 = r9;
            }
            objRememberedValue2 = composer8.rememberedValue();
            if (r51 == 0) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$2$0(viewModel, mutableState);
                    }
                };
                composer8.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$2$0(viewModel, mutableState);
                    }
                };
                composer8.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer8);
            ButtonKt.Button((Function0) objRememberedValue2, null, !StringsKt.isBlank(PersonalizationScreen$lambda$18(mutableState)), null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1703731553, r9, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$9$3(zAreEqual, (RowScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer8, 54), composer8, 805306368, 506);
            composer2 = composer8;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.startReplaceGroup(-1394624393);
            ComposerKt.sourceInformation(composer2, "*485@22807L11,487@22914L641,483@22701L854");
            while (r0.hasNext()) {
                Composer composer10 = composer2;
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f2, r9, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(900865114, r9, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$10$0(memoryEntity, viewModel, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer10, 12582918, 120);
                composer2 = composer10;
            }
            composer2.endReplaceGroup();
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.PersonalizationScreen$lambda$21(viewModel, onBack, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$3(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final String PersonalizationScreen$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean PersonalizationScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void PersonalizationScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String PersonalizationScreen$lambda$18(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C408@19139L50:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(794001196, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:408)");
            }
            TextKt.m3156TextNvy7gAk(z ? "نام دستیار" : "Assistant Name", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$2$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$2$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C419@19762L7:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-2044582925, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:419)");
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
    public static final Unit PersonalizationScreen$lambda$20$0$3$0$0$0(String str, MutableState mutableState) {
        mutableState.setValue(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$3$0$1(String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C426@20145L7:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(433066090, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:426)");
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
    public static final Unit PersonalizationScreen$lambda$20$0$4$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$5(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C433@20335L89:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1008173411, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:433)");
            }
            TextKt.m3156TextNvy7gAk(z ? "دستورالعمل\u200cهای اختصاصی (Custom Instructions)" : "Custom Instructions", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$6$0$0(MutableState mutableState, boolean z) {
        PersonalizationScreen$lambda$16(mutableState, z);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$7$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, boolean z, MutableState mutableState, MutableState mutableState2, MutableState mutableState3, MutableState mutableState4, MutableState mutableState5) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LibraryProjectsScreensKt$PersonalizationScreen$1$1$8$1$1(radinViewModel, z, mutableState, mutableState2, mutableState3, mutableState4, mutableState5, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$8(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C458@21584L55:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1495241470, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:458)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ذخیره تغییرات" : "Save Preferences", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$9$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$9$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C467@22112L86:LibraryProjectsScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-836019992, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:467)");
            }
            TextKt.m3156TextNvy7gAk(z ? "مثلاً: من برنامه\u200cنویس اندروید هستم" : "e.g., I build Android apps", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$9$2$0(RadinViewModel radinViewModel, MutableState mutableState) {
        radinViewModel.addMemory(PersonalizationScreen$lambda$18(mutableState));
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$9$3(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C478@22578L35:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1703731553, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:478)");
            }
            TextKt.m3156TextNvy7gAk(z ? "افزودن" : "Add", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalizationScreen$lambda$20$0$10$0(final MemoryEntity memoryEntity, final RadinViewModel radinViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C488@22936L601:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(900865114, i, -1, "com.example.ui.screens.PersonalizationScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:488)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(10.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1048paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer, 945082938, "C492@23224L10,492@23152L94,493@23292L34,493@23271L244:LibraryProjectsScreens.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(memoryEntity.getContent(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), composer, 0, 0, 131068);
            ComposerKt.sourceInformationMarkerStart(composer, -1354982624, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(memoryEntity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.PersonalizationScreen$lambda$20$0$10$0$0$0$0(radinViewModel, memoryEntity);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$LibraryProjectsScreensKt.INSTANCE.getLambda$1392029916$app(), composer, 1572864, 62);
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
    public static final Unit PersonalizationScreen$lambda$20$0$10$0$0$0$0(RadinViewModel radinViewModel, MemoryEntity memoryEntity) {
        radinViewModel.deleteMemory(memoryEntity.getId());
        return Unit.INSTANCE;
    }

    public static final void RemoteSyncScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1065566497);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RemoteSyncScreen)N(viewModel,onBack)509@23740L28,510@23785L24,511@23849L29,512@23927L29,513@24006L29,514@24075L29,516@24179L7,521@24293L11,518@24192L2160:LibraryProjectsScreens.kt#2thlc2");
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
                ComposerKt.traceEventStart(-1065566497, i2, -1, "com.example.ui.screens.RemoteSyncScreen (LibraryProjectsScreens.kt:508)");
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
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getCloudSyncStatus(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getConversations(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getProjects(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(RemoteSyncScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1507221412, "C525@24404L188,533@24718L21,530@24601L1745:LibraryProjectsScreens.kt#2thlc2");
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "کنترل از راه دور و همگام\u200cسازی" : "Remote Sync", "Firebase Cloud Sync", onBack, null, null, composerStartRestartGroup, ((i2 << 3) & 896) | 48, 24);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), 0.0f, 2, null), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierVerticalScroll$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1146341267, "C536@24849L676,536@24829L696,552@25558L778,552@25538L798:LibraryProjectsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(-897134114, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$0(zAreEqual, radinExtraColors, stateCollectAsStateWithLifecycle2, coroutineScope, viewModel, stateCollectAsStateWithLifecycle, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 1);
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(1926163463, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$1(zAreEqual, viewModel, stateCollectAsStateWithLifecycle3, stateCollectAsStateWithLifecycle4, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$5(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$0(boolean z, RadinExtraColors radinExtraColors, State state, final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, final State state2, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C542@25143L2,544@25230L262,537@24867L644:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-897134114, i, -1, "com.example.ui.screens.RemoteSyncScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:537)");
            }
            ImageVector cloudDone = CloudDoneKt.getCloudDone(Icons.Outlined.INSTANCE);
            String str = z ? "وضعیت همگام\u200cسازی ابری" : "Cloud Sync Status";
            String strRemoteSyncScreen$lambda$1 = RemoteSyncScreen$lambda$1(state);
            long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, 1142552352, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return Unit.INSTANCE;
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(cloudDone, str, strRemoteSyncScreen$lambda$1, null, jM8900getAccent0d7_KjU, (Function0) objRememberedValue, "remote_sync_status", ComposableLambdaKt.rememberComposableLambda(-589492874, true, new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda22
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$0$1(coroutineScope, radinViewModel, state2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 14352384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$0$1(final CoroutineScope coroutineScope, final RadinViewModel radinViewModel, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C547@25375L68,545@25256L214:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-589492874, i, -1, "com.example.ui.screens.RemoteSyncScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:545)");
            }
            boolean cloudSyncEnabled = RemoteSyncScreen$lambda$0(state).getCloudSyncEnabled();
            ComposerKt.sourceInformationMarkerStart(composer, 433035866, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(coroutineScope) | composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$0$1$0$0(coroutineScope, radinViewModel, ((Boolean) obj).booleanValue());
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SwitchKt.Switch(cloudSyncEnabled, (Function1) objRememberedValue, null, null, false, null, null, composer, 0, 124);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$0$1$0$0(CoroutineScope coroutineScope, RadinViewModel radinViewModel, boolean z) {
        BuildersKt__Builders_commonKt.launch$default(coroutineScope, null, null, new LibraryProjectsScreensKt$RemoteSyncScreen$1$1$1$2$1$1$1(radinViewModel, z, null), 3, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$1(boolean z, final RadinViewModel radinViewModel, State state, State state2, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C557@25826L59,553@25576L379,564@26208L44,560@25972L350:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1926163463, i, -1, "com.example.ui.screens.RemoteSyncScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:553)");
            }
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            String str = z ? "گفتگوهای همگام\u200cشده" : "Synced Conversations";
            String strValueOf = String.valueOf(RemoteSyncScreen$lambda$2(state).size());
            ComposerKt.sourceInformationMarkerStart(composer, -87807998, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$1$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(autoAwesome, str, null, strValueOf, 0L, (Function0) objRememberedValue, "remote_conv_count", null, composer, 1572864, 148);
            ImageVector folder = FolderKt.getFolder(Icons.Outlined.INSTANCE);
            String str2 = z ? "پروژه\u200cهای همگام\u200cشده" : "Synced Projects";
            String strValueOf2 = String.valueOf(RemoteSyncScreen$lambda$3(state2).size());
            ComposerKt.sourceInformationMarkerStart(composer, -87795789, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda54
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.RemoteSyncScreen$lambda$4$0$1$1$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(folder, str2, null, strValueOf2, 0L, (Function0) objRememberedValue2, "remote_proj_count", null, composer, 1572864, 148);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$1$0$0(RadinViewModel radinViewModel) {
        radinViewModel.navigateTo(AppScreen.CHAT, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RemoteSyncScreen$lambda$4$0$1$1$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.PROJECTS, false, 2, null);
        return Unit.INSTANCE;
    }

    public static final void ExploreScreen(final RadinViewModel viewModel, final Function0<Unit> onBack, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onBack, "onBack");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1861322923);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ExploreScreen)N(viewModel,onBack)577@26450L28,578@26518L29,580@26622L7,585@26736L11,582@26635L1999:LibraryProjectsScreens.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2);
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(onBack) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1861322923, i2, -1, "com.example.ui.screens.ExploreScreen (LibraryProjectsScreens.kt:576)");
            }
            BackHandlerKt.BackHandler(false, onBack, composerStartRestartGroup, i2 & 112, 1);
            final boolean zAreEqual = Intrinsics.areEqual(ExploreScreen$lambda$0(FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7)).getLanguage(), "fa");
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 850817475, "C589@26847L169,597@27142L21,594@27025L1603:LibraryProjectsScreens.kt#2thlc2");
            composer2 = composerStartRestartGroup;
            RadinWidgetsKt.RadinSubScreenHeader(zAreEqual ? "کاوش ابزارها" : "Explore Tools", "RADIN Ecosystem", onBack, null, null, composer2, ((i2 << 3) & 896) | 48, 24);
            Modifier modifierVerticalScroll$default = ScrollKt.verticalScroll$default(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), 0.0f, 2, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierVerticalScroll$default);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, -1469840211, "C600@27273L1345,600@27253L1365:LibraryProjectsScreens.kt#2thlc2");
            RadinWidgetsKt.GroupedSettingsCard(null, ComposableLambdaKt.rememberComposableLambda(-848667466, true, new Function3() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return LibraryProjectsScreensKt.ExploreScreen$lambda$1$0$0(zAreEqual, radinExtraColors, viewModel, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 48, 1);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda51
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return LibraryProjectsScreensKt.ExploreScreen$lambda$2(viewModel, onBack, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploreScreen$lambda$1$0$0(boolean z, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, ColumnScope GroupedSettingsCard, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(GroupedSettingsCard, "$this$GroupedSettingsCard");
        ComposerKt.sourceInformation(composer, "C606@27575L46,601@27291L397,614@28041L46,609@27705L446,622@28492L46,617@28168L436:LibraryProjectsScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-848667466, i, -1, "com.example.ui.screens.ExploreScreen.<anonymous>.<anonymous>.<anonymous> (LibraryProjectsScreens.kt:601)");
            }
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            String str = z ? "۷ ابزار تولید محتوا" : "7 creative AI studios";
            long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, 474361124, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda41
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ExploreScreen$lambda$1$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(autoAwesome, "RADIN CREATE", str, null, jM8900getAccent0d7_KjU, (Function0) objRememberedValue, "explore_create", null, composer, 1572912, 136);
            ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
            String str2 = z ? "جستجوی وب و تحقیق" : "Web Research";
            String str3 = z ? "تحلیل موضوعات و گزارش ساختاریافته" : "Structured research analyst";
            long jM8900getAccent0d7_KjU2 = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, 474376036, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda42
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ExploreScreen$lambda$1$0$0$1$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(language, str2, str3, null, jM8900getAccent0d7_KjU2, (Function0) objRememberedValue2, "explore_web", null, composer, 1572864, 136);
            ImageVector graphicEq = GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
            String str4 = z ? "مکالمه صوتی زنده" : "Live Voice Chat";
            String str5 = z ? "گفتگوی دوطرفه با صدا" : "Real-time spoken dialogue";
            long jM8900getAccent0d7_KjU3 = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, 474390468, "CC(remember):LibraryProjectsScreens.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.LibraryProjectsScreensKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return LibraryProjectsScreensKt.ExploreScreen$lambda$1$0$0$2$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            RadinWidgetsKt.m8677SettingsRowItemNpZTi58(graphicEq, str4, str5, null, jM8900getAccent0d7_KjU3, (Function0) objRememberedValue3, "explore_voice", null, composer, 1572864, 136);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploreScreen$lambda$1$0$0$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.CREATE_HUB, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploreScreen$lambda$1$0$0$1$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.WEB_SEARCH, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExploreScreen$lambda$1$0$0$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.VOICE_LIVE, false, 2, null);
        return Unit.INSTANCE;
    }

    private static final RadinSettings LibraryScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final List<LibraryItemEntity> LibraryScreen$lambda$1(State<? extends List<LibraryItemEntity>> state) {
        return state.getValue();
    }

    private static final RadinSettings ProjectsScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final List<ProjectEntity> ProjectsScreen$lambda$1(State<? extends List<ProjectEntity>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<ConversationEntity> ProjectsScreen$lambda$2(State<? extends List<ConversationEntity>> state) {
        return state.getValue();
    }

    private static final RadinSettings PersonalizationScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final List<MemoryEntity> PersonalizationScreen$lambda$1(State<? extends List<MemoryEntity>> state) {
        return state.getValue();
    }

    private static final RadinSettings RemoteSyncScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    private static final String RemoteSyncScreen$lambda$1(State<String> state) {
        return state.getValue();
    }

    private static final List<ConversationEntity> RemoteSyncScreen$lambda$2(State<? extends List<ConversationEntity>> state) {
        return state.getValue();
    }

    private static final List<ProjectEntity> RemoteSyncScreen$lambda$3(State<? extends List<ProjectEntity>> state) {
        return state.getValue();
    }

    private static final RadinSettings ExploreScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }
}
