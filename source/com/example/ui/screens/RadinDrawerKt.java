package com.example.ui.screens;

import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AdminPanelSettingsKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.CollectionsKt;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material.icons.outlined.DevicesKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.outlined.EditNoteKt;
import androidx.compose.material.icons.outlined.FolderKt;
import androidx.compose.material.icons.outlined.GridViewKt;
import androidx.compose.material.icons.outlined.GroupsKt;
import androidx.compose.material.icons.outlined.PhotoLibraryKt;
import androidx.compose.material.icons.outlined.SupportAgentKt;
import androidx.compose.material.icons.outlined.TuneKt;
import androidx.compose.material.icons.outlined.WorkspacePremiumKt;
import androidx.compose.material3.AndroidAlertDialog_androidKt;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.NavigationDrawerKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.example.data.local.ConversationEntity;
import com.example.data.model.AppScreen;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: RadinDrawer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000X\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001aÕ\u0001\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\u0010\f\u001a\u0004\u0018\u00010\u00052\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010\u000e2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0018\u0010\u0013\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00142\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u000e2\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00010\u0012H\u0007b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b¢\u0006\u0002\u0010\u0017\u001aQ\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00052\b\b\u0002\u0010 \u001a\u00020!2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00010\u00122\u0006\u0010#\u001a\u00020\u0005H\u0003b\u0002\b\u0018b\f\b\u0019\u0012\b\b\u001a\u0012\u0004\b\b(\u001b¢\u0006\u0004\b$\u0010%¨\u0006&²\u0006\n\u0010'\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\n\u0010(\u001a\u00020\u0005X\u008a\u008e\u0002²\u0006\f\u0010)\u001a\u0004\u0018\u00010\u000bX\u008a\u008e\u0002²\u0006\n\u0010*\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"RadinDrawerContent", "", "isFa", "", "assistantName", "", "userDisplayName", "isAdmin", "subscriptionBadge", "conversations", "", "Lcom/example/data/local/ConversationEntity;", "activeConversationId", "onNavigate", "Lkotlin/Function1;", "Lcom/example/data/model/AppScreen;", "onSelectConversation", "onNewChat", "Lkotlin/Function0;", "onRenameConversation", "Lkotlin/Function2;", "onDeleteConversation", "onCloseDrawer", "(ZLjava/lang/String;Ljava/lang/String;ZLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "DrawerNavRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "iconTint", "Landroidx/compose/ui/graphics/Color;", "onClick", "testTag", "DrawerNavRow-T042LqI", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLkotlin/jvm/functions/Function0;Ljava/lang/String;Landroidx/compose/runtime/Composer;II)V", "app", "showSearch", "searchQuery", "editingConv", "renameText"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class RadinDrawerKt {
    static final Unit DrawerNavRow_T042LqI$lambda$1(ImageVector imageVector, String str, long j, Function0 function0, String str2, int i, int i2, Composer composer, int i3) {
        m8828DrawerNavRowT042LqI(imageVector, str, j, function0, str2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit RadinDrawerContent$lambda$15(boolean z, String str, String str2, boolean z2, String str3, List list, String str4, Function1 function1, Function1 function2, Function0 function0, Function2 function3, Function1 function4, Function0 function5, int i, int i2, int i3, Composer composer, int i4) {
        RadinDrawerContent(z, str, str2, z2, str3, list, str4, function1, function2, function0, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x0159  */
    /* JADX WARN: Code duplicated, block: B:104:0x0160  */
    /* JADX WARN: Code duplicated, block: B:108:0x0172  */
    /* JADX WARN: Code duplicated, block: B:112:0x017c  */
    /* JADX WARN: Code duplicated, block: B:115:0x0185 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:116:0x0187  */
    /* JADX WARN: Code duplicated, block: B:117:0x018a  */
    /* JADX WARN: Code duplicated, block: B:120:0x018f  */
    /* JADX WARN: Code duplicated, block: B:121:0x0191  */
    /* JADX WARN: Code duplicated, block: B:124:0x0199  */
    /* JADX WARN: Code duplicated, block: B:127:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:130:0x01f5  */
    /* JADX WARN: Code duplicated, block: B:133:0x0216  */
    /* JADX WARN: Code duplicated, block: B:136:0x0238  */
    /* JADX WARN: Code duplicated, block: B:139:0x0256  */
    /* JADX WARN: Code duplicated, block: B:143:0x0260  */
    /* JADX WARN: Code duplicated, block: B:146:0x026e  */
    /* JADX WARN: Code duplicated, block: B:148:0x0276  */
    /* JADX WARN: Code duplicated, block: B:150:0x0282  */
    /* JADX WARN: Code duplicated, block: B:151:0x0284  */
    /* JADX WARN: Code duplicated, block: B:154:0x0298  */
    /* JADX WARN: Code duplicated, block: B:156:0x02b6  */
    /* JADX WARN: Code duplicated, block: B:162:0x033e  */
    /* JADX WARN: Code duplicated, block: B:163:0x034b  */
    /* JADX WARN: Code duplicated, block: B:165:0x036a  */
    /* JADX WARN: Code duplicated, block: B:169:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:171:0x03eb  */
    /* JADX WARN: Code duplicated, block: B:174:0x03f9  */
    /* JADX WARN: Code duplicated, block: B:178:0x02b9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:179:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:37:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:38:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:40:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:42:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:43:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:51:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:54:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:58:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:60:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:61:0x00f5  */
    /* JADX WARN: Code duplicated, block: B:65:0x00ff  */
    /* JADX WARN: Code duplicated, block: B:67:0x0105  */
    /* JADX WARN: Code duplicated, block: B:68:0x0108  */
    /* JADX WARN: Code duplicated, block: B:72:0x0112  */
    /* JADX WARN: Code duplicated, block: B:74:0x0118  */
    /* JADX WARN: Code duplicated, block: B:75:0x011b  */
    /* JADX WARN: Code duplicated, block: B:79:0x0125  */
    /* JADX WARN: Code duplicated, block: B:81:0x012b  */
    /* JADX WARN: Code duplicated, block: B:82:0x012e  */
    /* JADX WARN: Code duplicated, block: B:86:0x0136  */
    /* JADX WARN: Code duplicated, block: B:88:0x013c  */
    /* JADX WARN: Code duplicated, block: B:89:0x013f  */
    /* JADX WARN: Code duplicated, block: B:91:0x0144  */
    /* JADX WARN: Code duplicated, block: B:94:0x014a  */
    /* JADX WARN: Code duplicated, block: B:97:0x0151  */
    public static final void RadinDrawerContent(final boolean z, final String assistantName, final String userDisplayName, boolean z2, String str, final List<ConversationEntity> conversations, final String str2, final Function1<? super AppScreen, Unit> onNavigate, final Function1<? super String, Unit> onSelectConversation, final Function0<Unit> onNewChat, final Function2<? super String, ? super String, Unit> onRenameConversation, final Function1<? super String, Unit> onDeleteConversation, final Function0<Unit> onCloseDrawer, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int i8;
        boolean z4;
        boolean z5;
        Composer composer2;
        final String str3;
        final boolean z6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        final boolean z7;
        String str4;
        Object objRememberedValue;
        Object objRememberedValue2;
        final MutableState mutableState;
        Object objRememberedValue3;
        final MutableState mutableState2;
        Object objRememberedValue4;
        final MutableState mutableState3;
        boolean zChanged;
        ArrayList arrayListRememberedValue;
        ArrayList arrayList;
        Iterator it;
        Object next;
        final ConversationEntity conversationEntityRadinDrawerContent$lambda$7;
        Object objRememberedValue5;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        boolean zChangedInstance;
        int i14;
        Intrinsics.checkNotNullParameter(assistantName, "assistantName");
        Intrinsics.checkNotNullParameter(userDisplayName, "userDisplayName");
        Intrinsics.checkNotNullParameter(conversations, "conversations");
        Intrinsics.checkNotNullParameter(onNavigate, "onNavigate");
        Intrinsics.checkNotNullParameter(onSelectConversation, "onSelectConversation");
        Intrinsics.checkNotNullParameter(onNewChat, "onNewChat");
        Intrinsics.checkNotNullParameter(onRenameConversation, "onRenameConversation");
        Intrinsics.checkNotNullParameter(onDeleteConversation, "onDeleteConversation");
        Intrinsics.checkNotNullParameter(onCloseDrawer, "onCloseDrawer");
        Composer composerStartRestartGroup = composer.startRestartGroup(2090191668);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(RadinDrawerContent)N(isFa,assistantName,userDisplayName,isAdmin,subscriptionBadge,conversations,activeConversationId,onNavigate,onSelectConversation,onNewChat,onRenameConversation,onDeleteConversation,onCloseDrawer)91@4147L7,92@4177L34,93@4235L31,94@4290L54,95@4367L31,97@4432L181,106@4767L11,108@4831L14100,102@4619L14312:RadinDrawer.kt#2thlc2");
        if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changed(assistantName) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i4 |= composerStartRestartGroup.changed(userDisplayName) ? 256 : 128;
        }
        int i15 = i3 & 8;
        if (i15 == 0) {
            if ((i & 3072) == 0) {
                z3 = z2;
                i4 |= composerStartRestartGroup.changed(z3) ? 2048 : 1024;
            }
            i5 = i3 & 16;
            if (i5 != 0) {
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(str)) {
                        i6 = 16384;
                    } else {
                        i6 = 8192;
                    }
                    i4 |= i6;
                }
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if ((i & 262144) == 0) {
                        zChangedInstance = composerStartRestartGroup.changed(conversations);
                    } else {
                        zChangedInstance = composerStartRestartGroup.changedInstance(conversations);
                    }
                    if (zChangedInstance) {
                        i14 = 131072;
                    } else {
                        i14 = 65536;
                    }
                    i4 |= i14;
                }
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(str2)) {
                        i13 = 1048576;
                    } else {
                        i13 = 524288;
                    }
                    i4 |= i13;
                }
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(onNavigate)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(onSelectConversation)) {
                        i11 = 67108864;
                    } else {
                        i11 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i11;
                }
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(onNewChat)) {
                        i10 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i10 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i10;
                }
                if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(onRenameConversation)) {
                        i9 = 4;
                    } else {
                        i9 = 2;
                    }
                    i7 = i2 | i9;
                } else {
                    i7 = i2;
                }
                if ((i2 & 48) == 0) {
                    i7 |= composerStartRestartGroup.changedInstance(onDeleteConversation) ? 32 : 16;
                }
                if ((i2 & 384) == 0) {
                    i7 |= composerStartRestartGroup.changedInstance(onCloseDrawer) ? 256 : 128;
                }
                i8 = i7;
                z4 = false;
                if ((i4 & 306783379) == 306783378 || (i8 & 147) != 146) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i4 & 1)) {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    str3 = str;
                } else {
                    if (i15 != 0) {
                        z7 = false;
                    } else {
                        z7 = z3;
                    }
                    if (i5 != 0) {
                        str4 = "";
                    } else {
                        str4 = str;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(2090191668, i4, i8, "com.example.ui.screens.RadinDrawerContent (RadinDrawer.kt:90)");
                    }
                    ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localRadinColors);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370484042, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                        objRememberedValue = mutableStateMutableStateOf$default;
                    }
                    final MutableState mutableState4 = (MutableState) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370482189, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    final String str5 = str4;
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    mutableState = (MutableState) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370480406, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState2 = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370477965, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState3 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String strRadinDrawerContent$lambda$4 = RadinDrawerContent$lambda$4(mutableState);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370475735, "CC(remember):RadinDrawer.kt#9igjgp");
                    if ((458752 & i4) != 131072 || ((i4 & 262144) != 0 && composerStartRestartGroup.changed(conversations))) {
                        z4 = true;
                    }
                    zChanged = z4 | composerStartRestartGroup.changed(strRadinDrawerContent$lambda$4);
                    arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                        if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                            arrayListRememberedValue = conversations;
                        } else {
                            arrayList = new ArrayList();
                            it = conversations.iterator();
                            while (it.hasNext()) {
                                next = it.next();
                                Iterator it2 = it;
                                if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                                    arrayList.add(next);
                                }
                                it = it2;
                            }
                            arrayListRememberedValue = arrayList;
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                    }
                    final List list = (List) arrayListRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    Modifier modifierFillMaxHeight$default = SizeKt.fillMaxHeight$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(316.0f)), 0.0f, 1, null);
                    long surface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                    float fM8124constructorimpl = Dp.m8124constructorimpl(2.0f);
                    Function3 function3 = new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda38
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$13(str5, z, onCloseDrawer, onNavigate, radinExtraColors, z7, list, str2, onSelectConversation, assistantName, mutableState4, mutableState, mutableState2, mutableState3, onNewChat, userDisplayName, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    };
                    z3 = z7;
                    NavigationDrawerKt.m2731ModalDrawerSheetafqeVBk(modifierFillMaxHeight$default, null, surface, 0L, fM8124constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(2107337688, true, function3, composerStartRestartGroup, 54), composerStartRestartGroup, 1597446, 42);
                    conversationEntityRadinDrawerContent$lambda$7 = RadinDrawerContent$lambda$7(mutableState2);
                    if (conversationEntityRadinDrawerContent$lambda$7 == null) {
                        composerStartRestartGroup.startReplaceGroup(479377191);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*401@19018L22,425@20249L298,435@20577L155,402@19062L61,403@19144L1075,400@18974L1769");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1153799169, "CC(remember):RadinDrawer.kt#9igjgp");
                        objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return RadinDrawerKt.RadinDrawerContent$lambda$14$0$0(mutableState2);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1591574797, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda2
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$1(onRenameConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1681368181, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda3
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$2(mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(659343863, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$3(z, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(148331704, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda5
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$4(onDeleteConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, z, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                        composer2 = composerStartRestartGroup;
                        composer2.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(479377190);
                        composerStartRestartGroup.endReplaceGroup();
                        composer2 = composerStartRestartGroup;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    str3 = str5;
                }
                z6 = z3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda6
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$15(z, assistantName, userDisplayName, z6, str3, conversations, str2, onNavigate, onSelectConversation, onNewChat, onRenameConversation, onDeleteConversation, onCloseDrawer, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 24576;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if ((i & 262144) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(conversations);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(conversations);
                }
                if (zChangedInstance) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i4 |= i14;
            }
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(onNavigate)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onSelectConversation)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i11;
            }
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onNewChat)) {
                    i10 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i10 = GroupFlagsKt.IsMovableContentFlag;
                }
                i4 |= i10;
            }
            if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(onRenameConversation)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i7 = i2 | i9;
            } else {
                i7 = i2;
            }
            if ((i2 & 48) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onDeleteConversation) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onCloseDrawer) ? 256 : 128;
            }
            i8 = i7;
            z4 = false;
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i4 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str;
            } else {
                if (i15 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i5 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2090191668, i4, i8, "com.example.ui.screens.RadinDrawerContent (RadinDrawer.kt:90)");
                }
                ProvidableCompositionLocal<RadinExtraColors> localRadinColors2 = ThemeKt.getLocalRadinColors();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume2 = composerStartRestartGroup.consume(localRadinColors2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final RadinExtraColors radinExtraColors2 = (RadinExtraColors) objConsume2;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370484042, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default2);
                    objRememberedValue = mutableStateMutableStateOf$default2;
                }
                final MutableState mutableState5 = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370482189, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                final String str6 = str4;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370480406, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370477965, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String strRadinDrawerContent$lambda$5 = RadinDrawerContent$lambda$4(mutableState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370475735, "CC(remember):RadinDrawer.kt#9igjgp");
                if ((458752 & i4) != 131072) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                zChanged = z4 | composerStartRestartGroup.changed(strRadinDrawerContent$lambda$5);
                arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                        arrayListRememberedValue = conversations;
                    } else {
                        arrayList = new ArrayList();
                        it = conversations.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            Iterator it3 = it;
                            if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                                arrayList.add(next);
                            }
                            it = it3;
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                } else {
                    if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                        arrayListRememberedValue = conversations;
                    } else {
                        arrayList = new ArrayList();
                        it = conversations.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            Iterator it4 = it;
                            if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                                arrayList.add(next);
                            }
                            it = it4;
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                }
                final List list2 = (List) arrayListRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFillMaxHeight$default2 = SizeKt.fillMaxHeight$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(316.0f)), 0.0f, 1, null);
                long surface2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                float fM8124constructorimpl2 = Dp.m8124constructorimpl(2.0f);
                Function3 function4 = new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13(str6, z, onCloseDrawer, onNavigate, radinExtraColors2, z7, list2, str2, onSelectConversation, assistantName, mutableState5, mutableState, mutableState2, mutableState3, onNewChat, userDisplayName, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                z3 = z7;
                NavigationDrawerKt.m2731ModalDrawerSheetafqeVBk(modifierFillMaxHeight$default2, null, surface2, 0L, fM8124constructorimpl2, null, ComposableLambdaKt.rememberComposableLambda(2107337688, true, function4, composerStartRestartGroup, 54), composerStartRestartGroup, 1597446, 42);
                conversationEntityRadinDrawerContent$lambda$7 = RadinDrawerContent$lambda$7(mutableState2);
                if (conversationEntityRadinDrawerContent$lambda$7 == null) {
                    composerStartRestartGroup.startReplaceGroup(479377191);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*401@19018L22,425@20249L298,435@20577L155,402@19062L61,403@19144L1075,400@18974L1769");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1153799169, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$0$0(mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1591574797, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$1(onRenameConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1681368181, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$2(mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(659343863, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$3(z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(148331704, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$4(onDeleteConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, z, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(479377190);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str6;
            }
            z6 = z3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$15(z, assistantName, userDisplayName, z6, str3, conversations, str2, onNavigate, onSelectConversation, onNewChat, onRenameConversation, onDeleteConversation, onCloseDrawer, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z3 = z2;
        i5 = i3 & 16;
        if (i5 != 0) {
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(str)) {
                    i6 = 16384;
                } else {
                    i6 = 8192;
                }
                i4 |= i6;
            }
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if ((i & 262144) == 0) {
                    zChangedInstance = composerStartRestartGroup.changed(conversations);
                } else {
                    zChangedInstance = composerStartRestartGroup.changedInstance(conversations);
                }
                if (zChangedInstance) {
                    i14 = 131072;
                } else {
                    i14 = 65536;
                }
                i4 |= i14;
            }
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(str2)) {
                    i13 = 1048576;
                } else {
                    i13 = 524288;
                }
                i4 |= i13;
            }
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(onNavigate)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(onSelectConversation)) {
                    i11 = 67108864;
                } else {
                    i11 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i11;
            }
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(onNewChat)) {
                    i10 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i10 = GroupFlagsKt.IsMovableContentFlag;
                }
                i4 |= i10;
            }
            if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(onRenameConversation)) {
                    i9 = 4;
                } else {
                    i9 = 2;
                }
                i7 = i2 | i9;
            } else {
                i7 = i2;
            }
            if ((i2 & 48) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onDeleteConversation) ? 32 : 16;
            }
            if ((i2 & 384) == 0) {
                i7 |= composerStartRestartGroup.changedInstance(onCloseDrawer) ? 256 : 128;
            }
            i8 = i7;
            z4 = false;
            if ((i4 & 306783379) == 306783378) {
                z5 = true;
            } else {
                z5 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i4 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                str3 = str;
            } else {
                if (i15 != 0) {
                    z7 = false;
                } else {
                    z7 = z3;
                }
                if (i5 != 0) {
                    str4 = "";
                } else {
                    str4 = str;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(2090191668, i4, i8, "com.example.ui.screens.RadinDrawerContent (RadinDrawer.kt:90)");
                }
                ProvidableCompositionLocal<RadinExtraColors> localRadinColors3 = ThemeKt.getLocalRadinColors();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localRadinColors3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final RadinExtraColors radinExtraColors3 = (RadinExtraColors) objConsume3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370484042, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    MutableState mutableStateMutableStateOf$default3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default3);
                    objRememberedValue = mutableStateMutableStateOf$default3;
                }
                final MutableState mutableState6 = (MutableState) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370482189, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                final String str7 = str4;
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                mutableState = (MutableState) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370480406, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState2 = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370477965, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState3 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String strRadinDrawerContent$lambda$6 = RadinDrawerContent$lambda$4(mutableState);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370475735, "CC(remember):RadinDrawer.kt#9igjgp");
                if ((458752 & i4) != 131072) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                zChanged = z4 | composerStartRestartGroup.changed(strRadinDrawerContent$lambda$6);
                arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged) {
                    if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                        arrayListRememberedValue = conversations;
                    } else {
                        arrayList = new ArrayList();
                        it = conversations.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            Iterator it5 = it;
                            if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                                arrayList.add(next);
                            }
                            it = it5;
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                } else {
                    if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                        arrayListRememberedValue = conversations;
                    } else {
                        arrayList = new ArrayList();
                        it = conversations.iterator();
                        while (it.hasNext()) {
                            next = it.next();
                            Iterator it6 = it;
                            if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                                arrayList.add(next);
                            }
                            it = it6;
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                }
                final List list3 = (List) arrayListRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                Modifier modifierFillMaxHeight$default3 = SizeKt.fillMaxHeight$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(316.0f)), 0.0f, 1, null);
                long surface3 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
                float fM8124constructorimpl3 = Dp.m8124constructorimpl(2.0f);
                Function3 function5 = new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13(str7, z, onCloseDrawer, onNavigate, radinExtraColors3, z7, list3, str2, onSelectConversation, assistantName, mutableState6, mutableState, mutableState2, mutableState3, onNewChat, userDisplayName, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                };
                z3 = z7;
                NavigationDrawerKt.m2731ModalDrawerSheetafqeVBk(modifierFillMaxHeight$default3, null, surface3, 0L, fM8124constructorimpl3, null, ComposableLambdaKt.rememberComposableLambda(2107337688, true, function5, composerStartRestartGroup, 54), composerStartRestartGroup, 1597446, 42);
                conversationEntityRadinDrawerContent$lambda$7 = RadinDrawerContent$lambda$7(mutableState2);
                if (conversationEntityRadinDrawerContent$lambda$7 == null) {
                    composerStartRestartGroup.startReplaceGroup(479377191);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*401@19018L22,425@20249L298,435@20577L155,402@19062L61,403@19144L1075,400@18974L1769");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1153799169, "CC(remember):RadinDrawer.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return RadinDrawerKt.RadinDrawerContent$lambda$14$0$0(mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1591574797, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$1(onRenameConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1681368181, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$2(mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(659343863, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda4
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$3(z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(148331704, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda5
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$4(onDeleteConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, z, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                    composer2 = composerStartRestartGroup;
                    composer2.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(479377190);
                    composerStartRestartGroup.endReplaceGroup();
                    composer2 = composerStartRestartGroup;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                str3 = str7;
            }
            z6 = z3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$15(z, assistantName, userDisplayName, z6, str3, conversations, str2, onNavigate, onSelectConversation, onNewChat, onRenameConversation, onDeleteConversation, onCloseDrawer, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 24576;
        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if ((i & 262144) == 0) {
                zChangedInstance = composerStartRestartGroup.changed(conversations);
            } else {
                zChangedInstance = composerStartRestartGroup.changedInstance(conversations);
            }
            if (zChangedInstance) {
                i14 = 131072;
            } else {
                i14 = 65536;
            }
            i4 |= i14;
        }
        if ((i & 1572864) == 0) {
            if (composerStartRestartGroup.changed(str2)) {
                i13 = 1048576;
            } else {
                i13 = 524288;
            }
            i4 |= i13;
        }
        if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(onNavigate)) {
                i12 = 8388608;
            } else {
                i12 = 4194304;
            }
            i4 |= i12;
        }
        if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(onSelectConversation)) {
                i11 = 67108864;
            } else {
                i11 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i4 |= i11;
        }
        if ((i & 805306368) == 0) {
            if (composerStartRestartGroup.changedInstance(onNewChat)) {
                i10 = GroupFlagsKt.HasMovableContentFlag;
            } else {
                i10 = GroupFlagsKt.IsMovableContentFlag;
            }
            i4 |= i10;
        }
        if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(onRenameConversation)) {
                i9 = 4;
            } else {
                i9 = 2;
            }
            i7 = i2 | i9;
        } else {
            i7 = i2;
        }
        if ((i2 & 48) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(onDeleteConversation) ? 32 : 16;
        }
        if ((i2 & 384) == 0) {
            i7 |= composerStartRestartGroup.changedInstance(onCloseDrawer) ? 256 : 128;
        }
        i8 = i7;
        z4 = false;
        if ((i4 & 306783379) == 306783378) {
            z5 = true;
        } else {
            z5 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i4 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            str3 = str;
        } else {
            if (i15 != 0) {
                z7 = false;
            } else {
                z7 = z3;
            }
            if (i5 != 0) {
                str4 = "";
            } else {
                str4 = str;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2090191668, i4, i8, "com.example.ui.screens.RadinDrawerContent (RadinDrawer.kt:90)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors4 = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume4 = composerStartRestartGroup.consume(localRadinColors4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors4 = (RadinExtraColors) objConsume4;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370484042, "CC(remember):RadinDrawer.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default4);
                objRememberedValue = mutableStateMutableStateOf$default4;
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370482189, "CC(remember):RadinDrawer.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            final String str8 = str4;
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            mutableState = (MutableState) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370480406, "CC(remember):RadinDrawer.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState2 = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370477965, "CC(remember):RadinDrawer.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState3 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String strRadinDrawerContent$lambda$7 = RadinDrawerContent$lambda$4(mutableState);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1370475735, "CC(remember):RadinDrawer.kt#9igjgp");
            if ((458752 & i4) != 131072) {
                z4 = true;
            } else {
                z4 = true;
            }
            zChanged = z4 | composerStartRestartGroup.changed(strRadinDrawerContent$lambda$7);
            arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!zChanged) {
                if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                    arrayListRememberedValue = conversations;
                } else {
                    arrayList = new ArrayList();
                    it = conversations.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        Iterator it7 = it;
                        if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                            arrayList.add(next);
                        }
                        it = it7;
                    }
                    arrayListRememberedValue = arrayList;
                }
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            } else {
                if (StringsKt.isBlank(RadinDrawerContent$lambda$4(mutableState))) {
                    arrayListRememberedValue = conversations;
                } else {
                    arrayList = new ArrayList();
                    it = conversations.iterator();
                    while (it.hasNext()) {
                        next = it.next();
                        Iterator it8 = it;
                        if (StringsKt.contains((CharSequence) ((ConversationEntity) next).getTitle(), (CharSequence) RadinDrawerContent$lambda$4(mutableState), true)) {
                            arrayList.add(next);
                        }
                        it = it8;
                    }
                    arrayListRememberedValue = arrayList;
                }
                composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
            }
            final List list4 = (List) arrayListRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Modifier modifierFillMaxHeight$default4 = SizeKt.fillMaxHeight$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(316.0f)), 0.0f, 1, null);
            long surface4 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurface();
            float fM8124constructorimpl4 = Dp.m8124constructorimpl(2.0f);
            Function3 function6 = new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda38
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$13(str8, z, onCloseDrawer, onNavigate, radinExtraColors4, z7, list4, str2, onSelectConversation, assistantName, mutableState7, mutableState, mutableState2, mutableState3, onNewChat, userDisplayName, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            };
            z3 = z7;
            NavigationDrawerKt.m2731ModalDrawerSheetafqeVBk(modifierFillMaxHeight$default4, null, surface4, 0L, fM8124constructorimpl4, null, ComposableLambdaKt.rememberComposableLambda(2107337688, true, function6, composerStartRestartGroup, 54), composerStartRestartGroup, 1597446, 42);
            conversationEntityRadinDrawerContent$lambda$7 = RadinDrawerContent$lambda$7(mutableState2);
            if (conversationEntityRadinDrawerContent$lambda$7 == null) {
                composerStartRestartGroup.startReplaceGroup(479377191);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*401@19018L22,425@20249L298,435@20577L155,402@19062L61,403@19144L1075,400@18974L1769");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1153799169, "CC(remember):RadinDrawer.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RadinDrawerKt.RadinDrawerContent$lambda$14$0$0(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidAlertDialog_androidKt.m2149AlertDialogOix01E0((Function0) objRememberedValue5, ComposableLambdaKt.rememberComposableLambda(-1591574797, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$1(onRenameConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(1681368181, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$2(mutableState2, z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, ComposableLambdaKt.rememberComposableLambda(659343863, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$3(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), ComposableLambdaKt.rememberComposableLambda(148331704, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$4(onDeleteConversation, conversationEntityRadinDrawerContent$lambda$7, mutableState3, z, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), null, 0L, 0L, 0L, 0L, 0.0f, null, composerStartRestartGroup, 1772598, 0, 16276);
                composer2 = composerStartRestartGroup;
                composer2.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(479377190);
                composerStartRestartGroup.endReplaceGroup();
                composer2 = composerStartRestartGroup;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            str3 = str8;
        }
        z6 = z3;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda6
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$15(z, assistantName, userDisplayName, z6, str3, conversations, str2, onNavigate, onSelectConversation, onNewChat, onRenameConversation, onDeleteConversation, onCloseDrawer, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean RadinDrawerContent$lambda$1(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void RadinDrawerContent$lambda$2(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String RadinDrawerContent$lambda$4(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final ConversationEntity RadinDrawerContent$lambda$7(MutableState<ConversationEntity> mutableState) {
        return mutableState.getValue();
    }

    private static final String RadinDrawerContent$lambda$10(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
        jadx.core.utils.exceptions.JadxRuntimeException: Code variable not set in r3v0 java.lang.Object
        	at jadx.core.dex.instructions.args.SSAVar.getCodeVar(SSAVar.java:236)
        	at jadx.core.dex.visitors.ModVisitor.anonymousCallArgMod(ModVisitor.java:535)
        	at java.base/java.util.ArrayList.forEach(Unknown Source)
        	at jadx.core.dex.visitors.ModVisitor.processAnonymousConstructor(ModVisitor.java:528)
        	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:111)
        	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
        */
    static final kotlin.Unit RadinDrawerContent$lambda$13(java.lang.String r80, final boolean r81, final kotlin.jvm.functions.Function0 r82, kotlin.jvm.functions.Function1 r83, final com.example.ui.theme.RadinExtraColors r84, boolean r85, java.util.List r86, java.lang.String r87, kotlin.jvm.functions.Function1 r88, java.lang.String r89, final androidx.compose.runtime.MutableState r90, final androidx.compose.runtime.MutableState r91, androidx.compose.runtime.MutableState r92, androidx.compose.runtime.MutableState r93, final kotlin.jvm.functions.Function0 r94, final java.lang.String r95, androidx.compose.foundation.layout.ColumnScope r96, androidx.compose.runtime.Composer r97, int r98) {
        /*
            Method dump skipped, instruction units count: 2239
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.ui.screens.RadinDrawerKt.RadinDrawerContent$lambda$13(java.lang.String, boolean, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function1, com.example.ui.theme.RadinExtraColors, boolean, java.util.List, java.lang.String, kotlin.jvm.functions.Function1, java.lang.String, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, androidx.compose.runtime.MutableState, kotlin.jvm.functions.Function0, java.lang.String, androidx.compose.foundation.layout.ColumnScope, androidx.compose.runtime.Composer, int):kotlin.Unit");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$0$1$0(MutableState mutableState, MutableState mutableState2) {
        RadinDrawerContent$lambda$2(mutableState, !RadinDrawerContent$lambda$1(mutableState));
        if (!RadinDrawerContent$lambda$1(mutableState)) {
            mutableState2.setValue("");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$1(final MutableState mutableState, final boolean z, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C160@7126L20,161@7182L110,158@7030L655:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(40850726, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:158)");
            }
            String strRadinDrawerContent$lambda$4 = RadinDrawerContent$lambda$4(mutableState);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f));
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1049paddingVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(8.0f), 1, null), "drawer_search_input");
            ComposerKt.sourceInformationMarkerStart(composer, 602845690, "CC(remember):RadinDrawer.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda30
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$1$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strRadinDrawerContent$lambda$4, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-1481015841, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$13$0$1$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$RadinDrawerKt.INSTANCE.m8734getLambda$1330874498$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 113246640, 12582912, 0, 6159992);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$1$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$1$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C162@7208L62:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1481015841, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:162)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجو در تاریخچه..." : "Search history...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0(final List list, final boolean z, final Function0 function0, final Function1 function1, final RadinExtraColors radinExtraColors, final String str, final boolean z2, final String str2, final Function1 function2, final MutableState mutableState, final MutableState mutableState2, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        LazyListScope.item$default(LazyColumn, null, null, ComposableLambdaKt.composableLambdaInstance(127735203, true, new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda36
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0(z, function0, function1, radinExtraColors, str, z2, list, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
            }
        }), 3, null);
        final Function1 function3 = new Function1() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda37
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$1((ConversationEntity) obj);
            }
        };
        final RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$1 radinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(ConversationEntity conversationEntity) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((ConversationEntity) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function3.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return radinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                long jM5347getTransparent0d7_KjU;
                RadinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$4 radinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$4;
                Object obj;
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
                final ConversationEntity conversationEntity = (ConversationEntity) list.get(i);
                composer.startReplaceGroup(183171974);
                ComposerKt.sourceInformation(composer, "CN(conv)*280@13367L141,272@12953L2013:RadinDrawer.kt#2thlc2");
                boolean zAreEqual = Intrinsics.areEqual(conversationEntity.getId(), str2);
                Modifier modifierClip = ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f)));
                if (zAreEqual) {
                    composer.startReplaceGroup(-271177137);
                    ComposerKt.sourceInformation(composer, "277@13210L11");
                    jM5347getTransparent0d7_KjU = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerHigh();
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-271175098);
                    composer.endReplaceGroup();
                    jM5347getTransparent0d7_KjU = Color.INSTANCE.m5347getTransparent0d7_KjU();
                }
                Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(modifierClip, jM5347getTransparent0d7_KjU, null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composer, -271172376, "CC(remember):RadinDrawer.kt#9igjgp");
                boolean zChanged = composer.changed(function0) | composer.changed(function2) | composer.changedInstance(conversationEntity);
                Object objRememberedValue = composer.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final Function0 function4 = function0;
                    final Function1 function5 = function2;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$1$1$3$1$3$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            function4.invoke();
                            function5.invoke(conversationEntity.getId());
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1050paddingqDBjuR0(ClickableKt.m320clickableoSLSa3U$default(modifierM285backgroundbw27NRU$default, false, null, null, null, (Function0) objRememberedValue, 15, null), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(4.0f), Dp.m8124constructorimpl(4.0f), Dp.m8124constructorimpl(4.0f)), "drawer_conv_" + conversationEntity.getId());
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
                ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
                CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierTestTag);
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
                ComposerKt.sourceInformationMarkerStart(composer, -529085756, "C290@13887L10,293@14100L11,288@13784L528,299@14387L138,303@14553L391,298@14337L607:RadinDrawer.kt#2thlc2");
                TextKt.m3156TextNvy7gAk(conversationEntity.getTitle(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), 0L, 0L, zAreEqual ? FontWeight.INSTANCE.getSemiBold() : FontWeight.INSTANCE.getNormal(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 24960, 110584);
                ComposerKt.sourceInformationMarkerStart(composer, 1645518977, "CC(remember):RadinDrawer.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(conversationEntity);
                Object objRememberedValue2 = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    radinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$4 = this;
                    final MutableState mutableState3 = mutableState;
                    final MutableState mutableState4 = mutableState2;
                    obj = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$1$1$3$1$3$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            mutableState3.setValue(conversationEntity);
                            mutableState4.setValue(conversationEntity.getTitle());
                        }
                    };
                    composer.updateRememberedValue(obj);
                } else {
                    obj = objRememberedValue2;
                    radinDrawerKt$RadinDrawerContent$lambda$13$0$2$0$$inlined$items$default$4 = this;
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                final boolean z3 = z;
                IconButtonKt.IconButton((Function0) obj, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-1474023623, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.RadinDrawerKt$RadinDrawerContent$1$1$3$1$3$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C307@14794L11,304@14583L335:RadinDrawer.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1474023623, i4, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:304)");
                        }
                        IconKt.m2604Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), z3 ? "ویرایش" : "Edit", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), composer2, 384, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), composer, 1572864, 62);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0(boolean z, final Function0 function0, final Function1 function1, RadinExtraColors radinExtraColors, String str, boolean z2, List list, LazyItemScope item, Composer composer, int i) {
        String str2;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C179@7898L40,183@8132L55,180@7959L302,189@8459L50,186@8282L302,195@8783L58,192@8605L319,201@9117L51,198@8945L299,207@9449L54,204@9265L312,213@9767L50,210@9598L294,220@10117L53,216@9913L335,227@10475L56,223@10269L343,237@11085L55,230@10633L587,253@11935L50,249@11699L361,256@12081L203:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(127735203, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:179)");
            }
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            ImageVector collections = CollectionsKt.getCollections(Icons.Outlined.INSTANCE);
            String str3 = z ? "تصاویر" : "Images";
            ComposerKt.sourceInformationMarkerStart(composer, -1800513254, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda7
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$0$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(collections, str3, 0L, (Function0) objRememberedValue, "drawer_images", composer, 24576, 4);
            ImageVector photoLibrary = PhotoLibraryKt.getPhotoLibrary(Icons.Outlined.INSTANCE);
            String str4 = z ? "کتابخانه" : "Library";
            ComposerKt.sourceInformationMarkerStart(composer, -1800502795, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged2 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$1$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(photoLibrary, str4, 0L, (Function0) objRememberedValue2, "drawer_library", composer, 24576, 4);
            ImageVector tune = TuneKt.getTune(Icons.Outlined.INSTANCE);
            String str5 = z ? "شخصی\u200cسازی" : "Personalization";
            ComposerKt.sourceInformationMarkerStart(composer, -1800492419, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged3 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChanged3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$2$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(tune, str5, 0L, (Function0) objRememberedValue3, "drawer_personalization", composer, 24576, 4);
            ImageVector folder = FolderKt.getFolder(Icons.Outlined.INSTANCE);
            String str6 = z ? "پروژه\u200cها" : "Projects";
            ComposerKt.sourceInformationMarkerStart(composer, -1800481738, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged4 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$3$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(folder, str6, 0L, (Function0) objRememberedValue4, "drawer_projects", composer, 24576, 4);
            ImageVector devices = DevicesKt.getDevices(Icons.Outlined.INSTANCE);
            String str7 = z ? "کنترل از راه دور" : "Remote Sync";
            ComposerKt.sourceInformationMarkerStart(composer, -1800471111, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged5 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue5 = composer.rememberedValue();
            if (zChanged5 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$4$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(devices, str7, 0L, (Function0) objRememberedValue5, "drawer_remote", composer, 24576, 4);
            ImageVector gridView = GridViewKt.getGridView(Icons.Outlined.INSTANCE);
            String str8 = z ? "کاوش" : "Explore";
            ComposerKt.sourceInformationMarkerStart(composer, -1800460939, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged6 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue6 = composer.rememberedValue();
            if (zChanged6 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$5$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(gridView, str8, 0L, (Function0) objRememberedValue6, "drawer_explore", composer, 24576, 4);
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            long jM8900getAccent0d7_KjU = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, -1800449736, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged7 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue7 = composer.rememberedValue();
            if (zChanged7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda15
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$6$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue7);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(autoAwesome, "RADIN CREATE", jM8900getAccent0d7_KjU, (Function0) objRememberedValue7, "drawer_create_hub", composer, 24624, 0);
            ImageVector groups = GroupsKt.getGroups(Icons.Outlined.INSTANCE);
            long jM8900getAccent0d7_KjU2 = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer, -1800438277, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged8 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue8 = composer.rememberedValue();
            if (zChanged8 || objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda16
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$7$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(groups, "RADIN PERSONALITIES", jM8900getAccent0d7_KjU2, (Function0) objRememberedValue8, "drawer_personalities", composer, 24624, 0);
            ImageVector workspacePremium = WorkspacePremiumKt.getWorkspacePremium(Icons.Outlined.INSTANCE);
            if (z) {
                str2 = !StringsKt.isBlank(str) ? "اشتراک (" + str + ")" : "اشتراک و سهمیه";
            } else {
                str2 = !StringsKt.isBlank(str) ? "Subscription (" + str + ")" : "Subscription";
            }
            ComposerKt.sourceInformationMarkerStart(composer, -1800418758, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged9 = composer.changed(function0) | composer.changed(function1);
            Object objRememberedValue9 = composer.rememberedValue();
            if (zChanged9 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue9 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda17
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$8$0(function0, function1);
                    }
                };
                composer.updateRememberedValue(objRememberedValue9);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            m8828DrawerNavRowT042LqI(workspacePremium, str2, 0L, (Function0) objRememberedValue9, "drawer_subscription", composer, 24576, 4);
            Composer composer2 = composer;
            if (z2) {
                composer2.startReplaceGroup(21772439);
                ComposerKt.sourceInformation(composer2, "245@11515L54,241@11280L376");
                ImageVector adminPanelSettings = AdminPanelSettingsKt.getAdminPanelSettings(Icons.Outlined.INSTANCE);
                long jM8901getAccentSecondary0d7_KjU = radinExtraColors.m8901getAccentSecondary0d7_KjU();
                ComposerKt.sourceInformationMarkerStart(composer2, -1800404999, "CC(remember):RadinDrawer.kt#9igjgp");
                boolean zChanged10 = composer2.changed(function0) | composer2.changed(function1);
                Object objRememberedValue10 = composer2.rememberedValue();
                if (zChanged10 || objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda18
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$9$0(function0, function1);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue10);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                m8828DrawerNavRowT042LqI(adminPanelSettings, "RADIN ADMIN", jM8901getAccentSecondary0d7_KjU, (Function0) objRememberedValue10, "drawer_admin_panel", composer, 24624, 0);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(22179903);
                composer2.endReplaceGroup();
            }
            ImageVector supportAgent = SupportAgentKt.getSupportAgent(Icons.Outlined.INSTANCE);
            String str9 = z ? "پشتیبانی (SUPPORT)" : "SUPPORT";
            long jM8900getAccent0d7_KjU3 = radinExtraColors.m8900getAccent0d7_KjU();
            ComposerKt.sourceInformationMarkerStart(composer2, -1800391563, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged11 = composer2.changed(function0) | composer2.changed(function1);
            Object objRememberedValue11 = composer2.rememberedValue();
            if (zChanged11 || objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$13$0$2$0$0$10$0(function0, function1);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue11);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            m8828DrawerNavRowT042LqI(supportAgent, str9, jM8900getAccent0d7_KjU3, (Function0) objRememberedValue11, "drawer_support", composer2, 24576, 0);
            DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f), Dp.m8124constructorimpl(10.0f)), 0.0f, Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), composer, 6, 2);
            if (list.isEmpty()) {
                composer.startReplaceGroup(22876225);
                ComposerKt.sourceInformation(composer, "263@12528L10,264@12600L11,261@12368L382");
                TextKt.m3156TextNvy7gAk(z ? "هنوز گفتگویی ذخیره نشده است" : "No conversations yet", PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 48, 0, 131064);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(23265151);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$0$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.STUDIO_IMAGE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$1$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.LIBRARY);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$2$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.PERSONALIZATION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$3$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.PROJECTS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$4$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.REMOTE_SYNC);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$5$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.EXPLORE);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$6$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.CREATE_HUB);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$7$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.PERSONALITIES);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$8$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.SUBSCRIPTION);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$9$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.ADMIN_PANEL);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$2$0$0$10$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.SUPPORT);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object RadinDrawerContent$lambda$13$0$2$0$1(ConversationEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$3$0$0$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.SETTINGS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$3$0$1$0(Function0 function0, Function1 function1) {
        function0.invoke();
        function1.invoke(AppScreen.SETTINGS);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:29:0x01d4  */
    public static final Unit RadinDrawerContent$lambda$13$0$3$0$2(RadinExtraColors radinExtraColors, String str, Composer composer, int i) {
        String upperCase;
        ComposerKt.sourceInformation(composer, "C342@16424L1379:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-345303896, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:342)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f), Dp.m8124constructorimpl(6.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, 782413869, "C347@16735L713,362@17602L10,363@17679L11,360@17477L300:RadinDrawer.kt#2thlc2");
            Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), RoundedCornerShapeKt.getCircleShape()), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.2f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null);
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
            ComposerKt.sourceInformationMarkerStart(composer, 854285746, "C356@17269L10,354@17111L307:RadinDrawer.kt#2thlc2");
            Character chFirstOrNull = StringsKt.firstOrNull(str);
            if (chFirstOrNull != null) {
                String strValueOf = String.valueOf(chFirstOrNull.charValue());
                Intrinsics.checkNotNull(strValueOf, "null cannot be cast to non-null type java.lang.String");
                upperCase = strValueOf.toUpperCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
                if (upperCase == null) {
                    upperCase = "R";
                }
            } else {
                upperCase = "R";
            }
            TextKt.m3156TextNvy7gAk(upperCase, null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3156TextNvy7gAk(StringsKt.take(str, 10), null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 0, 24576, 114682);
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
    public static final Unit RadinDrawerContent$lambda$13$0$3$1$0(Function0 function0, Function0 function1) {
        function0.invoke();
        function1.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$13$0$3$2(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C384@18449L198,389@18668L39,392@18839L10,390@18728L155:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1643945383, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:384)");
            }
            IconKt.m2604Iconww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(19.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "چت" : "Chat", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 0, 0, 131070);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$0$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C402@19064L57:RadinDrawer.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(659343863, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous> (RadinDrawer.kt:402)");
            }
            TextKt.m3156TextNvy7gAk(z ? "مدیریت گفتگو" : "Manage Conversation", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$4(final Function1 function1, final ConversationEntity conversationEntity, final MutableState mutableState, final boolean z, final MutableState mutableState2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C404@19162L1043:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(148331704, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous> (RadinDrawer.kt:404)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -602850364, "C407@19345L19,408@19398L46,405@19242L328,413@19637L134,417@19867L11,417@19821L64,418@19909L278,412@19591L596:RadinDrawer.kt#2thlc2");
            String strRadinDrawerContent$lambda$10 = RadinDrawerContent$lambda$10(mutableState);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, 1088934241, "CC(remember):RadinDrawer.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$4$0$0$0(mutableState, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strRadinDrawerContent$lambda$10, (Function1<? super String, Unit>) objRememberedValue, modifierFillMaxWidth$default, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(347950920, true, new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$14$4$0$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1573296, 12582912, 0, 8257464);
            ComposerKt.sourceInformationMarkerStart(composer, 1088943700, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged = composer.changed(function1) | composer.changedInstance(conversationEntity);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChanged || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$4$0$2$0(function1, conversationEntity, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue2, null, false, null, ButtonDefaults.INSTANCE.m2218textButtonColorsro_MJ88(0L, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), 0L, 0L, composer, 24576, 13), null, null, null, null, ComposableLambdaKt.rememberComposableLambda(948149227, true, new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda32
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$14$4$0$3(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 494);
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
    public static final Unit RadinDrawerContent$lambda$14$4$0$0$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$4$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C408@19400L42:RadinDrawer.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(347950920, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:408)");
            }
            TextKt.m3156TextNvy7gAk(z ? "عنوان گفتگو" : "Title", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$4$0$2$0(Function1 function1, ConversationEntity conversationEntity, MutableState mutableState) {
        function1.invoke(conversationEntity.getId());
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$4$0$3(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C419@19935L87,420@20047L39,421@20111L54:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(948149227, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:419)");
            }
            IconKt.m2604Iconww6aTOc(DeleteKt.getDelete(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "حذف گفتگو" : "Delete Conversation", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$1(final Function2 function2, final ConversationEntity conversationEntity, final MutableState mutableState, final MutableState mutableState2, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C427@20305L134,431@20458L75,426@20267L266:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1591574797, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous> (RadinDrawer.kt:426)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, -495020615, "CC(remember):RadinDrawer.kt#9igjgp");
            boolean zChanged = composer.changed(function2) | composer.changedInstance(conversationEntity);
            Object objRememberedValue = composer.rememberedValue();
            if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda19
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$1$0$0(function2, conversationEntity, mutableState, mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.Button((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(13377251, true, new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$14$1$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$1$0$0(Function2 function2, ConversationEntity conversationEntity, MutableState mutableState, MutableState mutableState2) {
        function2.invoke(conversationEntity.getId(), RadinDrawerContent$lambda$10(mutableState));
        mutableState2.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$1$1(boolean z, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C432@20480L35:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(13377251, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:432)");
            }
            TextKt.m3156TextNvy7gAk(z ? "ذخیره" : "Save", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$2(final MutableState mutableState, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C436@20616L22,436@20640L78,436@20595L123:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1681368181, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous> (RadinDrawer.kt:436)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 887119915, "CC(remember):RadinDrawer.kt#9igjgp");
            Object objRememberedValue = composer.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return RadinDrawerKt.RadinDrawerContent$lambda$14$2$0$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(936255410, true, new Function3() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return RadinDrawerKt.RadinDrawerContent$lambda$14$2$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306374, 510);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$2$0$0(MutableState mutableState) {
        mutableState.setValue(null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit RadinDrawerContent$lambda$14$2$1(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C437@20662L38:RadinDrawer.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(936255410, i, -1, "com.example.ui.screens.RadinDrawerContent.<anonymous>.<anonymous>.<anonymous> (RadinDrawer.kt:437)");
            }
            TextKt.m3156TextNvy7gAk(z ? "انصراف" : "Cancel", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: DrawerNavRow-T042LqI, reason: not valid java name */
    private static final void m8828DrawerNavRowT042LqI(final ImageVector imageVector, final String str, long j, final Function0<Unit> function0, final String str2, Composer composer, final int i, final int i2) {
        int i3;
        String str3;
        final long onSurface;
        Function0<Unit> function1;
        Composer composerStartRestartGroup = composer.startRestartGroup(1342944792);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DrawerNavRow)N(icon,label,iconTint:c#ui.graphics.Color,onClick,testTag)452@20946L725:RadinDrawer.kt#2thlc2");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            str3 = str;
            i3 |= composerStartRestartGroup.changed(str3) ? 32 : 16;
        } else {
            str3 = str;
        }
        if ((i & 384) == 0) {
            if ((i2 & 4) == 0) {
                onSurface = j;
                int i4 = composerStartRestartGroup.changed(onSurface) ? 256 : 128;
                i3 |= i4;
            } else {
                onSurface = j;
            }
            i3 |= i4;
        } else {
            onSurface = j;
        }
        if ((i & 3072) == 0) {
            function1 = function0;
            i3 |= composerStartRestartGroup.changedInstance(function1) ? 2048 : 1024;
        } else {
            function1 = function0;
        }
        if ((i & 24576) == 0) {
            i3 |= composerStartRestartGroup.changed(str2) ? 16384 : 8192;
        }
        if (composerStartRestartGroup.shouldExecute((i3 & 9363) != 9362, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "448@20869L11");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 4) != 0) {
                    i3 &= -897;
                }
            } else if ((i2 & 4) != 0) {
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurface();
                i3 &= -897;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1342944792, i3, -1, "com.example.ui.screens.DrawerNavRow (RadinDrawer.kt:451)");
            }
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1048paddingVpY3zN4(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f))), false, null, null, null, function1, 15, null), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(12.0f)), str2);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierTestTag);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1183062122, "C461@21256L160,467@21425L40,470@21540L10,471@21633L11,468@21474L191:RadinDrawer.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(imageVector, (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), onSurface, composerStartRestartGroup, (i3 & 14) | 432 | ((i3 << 3) & 7168), 0);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
            TextKt.m3156TextNvy7gAk(str3, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyLarge(), 0L, 0L, FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composerStartRestartGroup, (i3 >> 3) & 14, 0, 131066);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.RadinDrawerKt$$ExternalSyntheticLambda33
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return RadinDrawerKt.DrawerNavRow_T042LqI$lambda$1(imageVector, str, onSurface, function0, str2, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
