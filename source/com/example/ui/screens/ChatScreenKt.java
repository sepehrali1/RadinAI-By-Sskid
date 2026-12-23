package com.example.ui.screens;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import androidx.activity.compose.ActivityResultRegistryKt;
import androidx.activity.compose.ManagedActivityResultLauncher;
import androidx.activity.result.ActivityResult;
import androidx.activity.result.PickVisualMediaRequestKt;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.compose.animation.AnimatedVisibilityKt;
import androidx.compose.animation.AnimatedVisibilityScope;
import androidx.compose.animation.EnterTransition;
import androidx.compose.animation.ExitTransition;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ClickableKt;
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
import androidx.compose.foundation.lazy.LazyListState;
import androidx.compose.foundation.lazy.LazyListStateKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.BasicTextFieldKt;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.AttachFileKt;
import androidx.compose.material.icons.outlined.AutoAwesomeKt;
import androidx.compose.material.icons.outlined.CodeKt;
import androidx.compose.material.icons.outlined.ContentCopyKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.outlined.EditNoteKt;
import androidx.compose.material.icons.outlined.GraphicEqKt;
import androidx.compose.material.icons.outlined.ImageKt;
import androidx.compose.material.icons.outlined.LanguageKt;
import androidx.compose.material.icons.outlined.MenuKt;
import androidx.compose.material.icons.outlined.MicKt;
import androidx.compose.material.icons.outlined.MoreVertKt;
import androidx.compose.material.icons.outlined.RefreshKt;
import androidx.compose.material.icons.outlined.ShareKt;
import androidx.compose.material.icons.outlined.StopCircleKt;
import androidx.compose.material.icons.outlined.VolumeUpKt;
import androidx.compose.material.icons.rounded.AddKt;
import androidx.compose.material.icons.rounded.ArrowUpwardKt;
import androidx.compose.material.icons.rounded.CheckCircleKt;
import androidx.compose.material.icons.rounded.KeyboardArrowDownKt;
import androidx.compose.material.icons.rounded.ScheduleKt;
import androidx.compose.material.icons.rounded.StopKt;
import androidx.compose.material.icons.rounded.ThumbDownKt;
import androidx.compose.material.icons.rounded.ThumbUpKt;
import androidx.compose.material3.AndroidMenu_androidKt;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.ModalBottomSheetKt;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.ProgressIndicatorKt;
import androidx.compose.material3.SurfaceKt;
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
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.graphics.SolidColor;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.ContentScale;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.text.TextLayoutResult;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextOverflow;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import androidx.credentials.exceptions.publickeycredential.DomExceptionUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.compose.FlowExtKt;
import androidx.profileinstaller.ProfileVerifier;
import coil.compose.SingletonAsyncImageKt;
import com.example.data.local.MessageEntity;
import com.example.data.local.RadinSettings;
import com.example.data.model.AppScreen;
import com.example.data.model.DualModelQuotaSnapshot;
import com.example.data.model.ModelSlotStatus;
import com.example.data.model.PendingAttachment;
import com.example.data.model.RadinPersonality;
import com.example.data.model.SpeedMode;
import com.example.ui.components.MarkdownRendererKt;
import com.example.ui.components.PersonalityAvatarKt;
import com.example.ui.components.RadinWidgetsKt;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.util.MediaStorageHelper;
import com.example.util.ReferralHashUtil;
import com.example.util.TtsController;
import com.example.viewmodel.RadinViewModel;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: ChatScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a5\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0007b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u0006\u001au\u0010\u000b\u001a\u00020\u00012\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\r2\u0006\u0010\u0014\u001a\u00020\r2\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010\u001b\u001aE\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000f2\u0006\u0010 \u001a\u00020\u000f2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010!\u001a_\u0010\"\u001a\u00020\u00012\u0006\u0010#\u001a\u00020\u000f2\u0006\u0010$\u001a\u00020\u00182\u0012\u0010%\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00010&2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010)\u001a=\u0010*\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010$\u001a\u00020\u00182\f\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u0010.\u001a\u008b\u0001\u0010/\u001a\u00020\u00012\u0006\u0010+\u001a\u00020,2\u0006\u0010$\u001a\u00020\u00182\u0006\u00100\u001a\u00020\u00182\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00103\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00105\u001a\b\u0012\u0004\u0012\u00020\u00010\u00052\f\u00106\u001a\b\u0012\u0004\u0012\u00020\u00010\u0005H\u0003b\u0002\b\u0007b\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n¢\u0006\u0002\u00107¨\u00068²\u0006\n\u00109\u001a\u00020:X\u008a\u0084\u0002²\u0006\u0010\u0010;\u001a\b\u0012\u0004\u0012\u00020,0<X\u008a\u0084\u0002²\u0006\n\u0010=\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010>\u001a\u00020\u000fX\u008a\u0084\u0002²\u0006\f\u0010?\u001a\u0004\u0018\u00010\u000fX\u008a\u0084\u0002²\u0006\f\u0010@\u001a\u0004\u0018\u00010AX\u008a\u0084\u0002²\u0006\f\u0010B\u001a\u0004\u0018\u00010,X\u008a\u0084\u0002²\u0006\n\u00100\u001a\u00020\u0018X\u008a\u0084\u0002²\u0006\n\u0010C\u001a\u00020DX\u008a\u0084\u0002²\u0006\n\u0010E\u001a\u00020FX\u008a\u0084\u0002²\u0006\u0010\u0010G\u001a\b\u0012\u0004\u0012\u00020F0<X\u008a\u0084\u0002²\u0006\n\u0010H\u001a\u00020\u000fX\u008a\u008e\u0002²\u0006\n\u0010I\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010J\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010K\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010L\u001a\u00020\u0018X\u008a\u008e\u0002²\u0006\n\u0010M\u001a\u00020\u000fX\u008a\u008e\u0002"}, d2 = {"ChatScreen", "", "viewModel", "Lcom/example/viewmodel/RadinViewModel;", "onOpenDrawer", "Lkotlin/Function0;", "(Lcom/example/viewmodel/RadinViewModel;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "ModelSlotCard", "slotNumber", "", "modelName", "", "modelId", NotificationCompat.CATEGORY_STATUS, "Lcom/example/data/model/ModelSlotStatus;", "used", "limit", "remainingMs", "", "isUnlimited", "", "isSelected", "onClick", "(ILjava/lang/String;Ljava/lang/String;Lcom/example/data/model/ModelSlotStatus;IIJZZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AttachSheetRow", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", LinkHeader.Parameters.Title, "subtitle", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "EmptyChatWelcome", "assistantName", "isFa", "onPromptClick", "Lkotlin/Function1;", "onOpenCreate", "onOpenVoice", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "UserMessageBubble", ContentType.Message.TYPE, "Lcom/example/data/local/MessageEntity;", "onEdit", "(Lcom/example/data/local/MessageEntity;ZLkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "AssistantMessageBlock", "isSpeaking", "onCopy", "onShare", "onSpeak", "onLike", "onDislike", "onRegenerate", "(Lcom/example/data/local/MessageEntity;ZZLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "app", "settings", "Lcom/example/data/local/RadinSettings;", "messages", "", "isGenerating", "streamingText", "chatError", "pendingAttachment", "Lcom/example/data/model/PendingAttachment;", "editingMessage", "dualQuota", "Lcom/example/data/model/DualModelQuotaSnapshot;", "activePersonality", "Lcom/example/data/model/RadinPersonality;", "allPersonalities", "inputText", "showAttachSheet", "showOverflow", "showPersonaSheet", "showModelQuotaSheet", "personaSearch"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ChatScreenKt {
    static final Unit AssistantMessageBlock$lambda$1(MessageEntity messageEntity, boolean z, boolean z2, Function0 function0, Function0 function1, Function0 function2, Function0 function3, Function0 function4, Function0 function5, int i, Composer composer, int i2) {
        AssistantMessageBlock(messageEntity, z, z2, function0, function1, function2, function3, function4, function5, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit AttachSheetRow$lambda$1(ImageVector imageVector, String str, String str2, Function0 function0, int i, Composer composer, int i2) {
        AttachSheetRow(imageVector, str, str2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ChatScreen$lambda$43(RadinViewModel radinViewModel, Function0 function0, int i, Composer composer, int i2) {
        ChatScreen(radinViewModel, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit EmptyChatWelcome$lambda$1(String str, boolean z, Function1 function1, Function0 function0, Function0 function2, int i, Composer composer, int i2) {
        EmptyChatWelcome(str, z, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    static final Unit ModelSlotCard$lambda$1(int i, String str, String str2, ModelSlotStatus modelSlotStatus, int i2, int i3, long j, boolean z, boolean z2, Function0 function0, int i4, Composer composer, int i5) {
        ModelSlotCard(i, str, str2, modelSlotStatus, i2, i3, j, z, z2, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i4 | 1));
        return Unit.INSTANCE;
    }

    static final Unit UserMessageBubble$lambda$1(MessageEntity messageEntity, boolean z, Function0 function0, int i, Composer composer, int i2) {
        UserMessageBubble(messageEntity, z, function0, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:101:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:104:0x0428  */
    /* JADX WARN: Code duplicated, block: B:107:0x0434  */
    /* JADX WARN: Code duplicated, block: B:108:0x0438  */
    /* JADX WARN: Code duplicated, block: B:111:0x0490  */
    /* JADX WARN: Code duplicated, block: B:115:0x0499  */
    /* JADX WARN: Code duplicated, block: B:117:0x049c  */
    /* JADX WARN: Code duplicated, block: B:118:0x0515  */
    /* JADX WARN: Code duplicated, block: B:121:0x0575  */
    /* JADX WARN: Code duplicated, block: B:124:0x0581  */
    /* JADX WARN: Code duplicated, block: B:125:0x0585  */
    /* JADX WARN: Code duplicated, block: B:128:0x0635  */
    /* JADX WARN: Code duplicated, block: B:131:0x0641  */
    /* JADX WARN: Code duplicated, block: B:132:0x0645  */
    /* JADX WARN: Code duplicated, block: B:135:0x0699  */
    /* JADX WARN: Code duplicated, block: B:136:0x069c  */
    /* JADX WARN: Code duplicated, block: B:139:0x06d6  */
    /* JADX WARN: Code duplicated, block: B:145:0x06e3  */
    /* JADX WARN: Code duplicated, block: B:148:0x06ea  */
    /* JADX WARN: Code duplicated, block: B:150:0x06f2  */
    /* JADX WARN: Code duplicated, block: B:153:0x074d  */
    /* JADX WARN: Code duplicated, block: B:156:0x0759  */
    /* JADX WARN: Code duplicated, block: B:157:0x075d  */
    /* JADX WARN: Code duplicated, block: B:160:0x07cf  */
    /* JADX WARN: Code duplicated, block: B:161:0x07d4  */
    /* JADX WARN: Code duplicated, block: B:164:0x084a  */
    /* JADX WARN: Code duplicated, block: B:167:0x0937  */
    /* JADX WARN: Code duplicated, block: B:170:0x0943  */
    /* JADX WARN: Code duplicated, block: B:171:0x0947  */
    /* JADX WARN: Code duplicated, block: B:174:0x0a0f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0a1a  */
    /* JADX WARN: Code duplicated, block: B:178:0x0a89  */
    /* JADX WARN: Code duplicated, block: B:180:0x0a9d  */
    /* JADX WARN: Code duplicated, block: B:182:0x0aa7  */
    /* JADX WARN: Code duplicated, block: B:183:0x0ac0  */
    /* JADX WARN: Code duplicated, block: B:185:0x0acc  */
    /* JADX WARN: Code duplicated, block: B:186:0x0adf  */
    /* JADX WARN: Code duplicated, block: B:189:0x0afc  */
    /* JADX WARN: Code duplicated, block: B:190:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:192:0x0b0a  */
    /* JADX WARN: Code duplicated, block: B:193:0x0b1a  */
    /* JADX WARN: Code duplicated, block: B:195:0x0b26  */
    /* JADX WARN: Code duplicated, block: B:197:0x0b3b  */
    /* JADX WARN: Code duplicated, block: B:198:0x0b44  */
    /* JADX WARN: Code duplicated, block: B:200:0x0b6a  */
    /* JADX WARN: Code duplicated, block: B:202:0x0b7d  */
    /* JADX WARN: Code duplicated, block: B:203:0x0b86  */
    /* JADX WARN: Code duplicated, block: B:206:0x0b98  */
    /* JADX WARN: Code duplicated, block: B:207:0x0ba1  */
    /* JADX WARN: Code duplicated, block: B:211:0x0c28  */
    /* JADX WARN: Code duplicated, block: B:214:0x0ce3  */
    /* JADX WARN: Code duplicated, block: B:217:0x0cef  */
    /* JADX WARN: Code duplicated, block: B:218:0x0cf3  */
    /* JADX WARN: Code duplicated, block: B:221:0x0d49  */
    /* JADX WARN: Code duplicated, block: B:237:0x0d8d  */
    /* JADX WARN: Code duplicated, block: B:246:0x0db0  */
    /* JADX WARN: Code duplicated, block: B:251:0x0dbf  */
    /* JADX WARN: Code duplicated, block: B:260:0x0de2  */
    /* JADX WARN: Code duplicated, block: B:265:0x0df1  */
    /* JADX WARN: Code duplicated, block: B:267:0x0e15  */
    /* JADX WARN: Code duplicated, block: B:269:0x0e6e  */
    /* JADX WARN: Code duplicated, block: B:275:0x0e7b  */
    /* JADX WARN: Code duplicated, block: B:278:0x0ebd  */
    /* JADX WARN: Code duplicated, block: B:282:0x0ecd  */
    /* JADX WARN: Code duplicated, block: B:286:0x0f2c  */
    /* JADX WARN: Code duplicated, block: B:287:0x0f2e  */
    /* JADX WARN: Code duplicated, block: B:290:0x0f7f  */
    /* JADX WARN: Code duplicated, block: B:291:0x0f84  */
    /* JADX WARN: Code duplicated, block: B:294:0x105c  */
    /* JADX WARN: Code duplicated, block: B:296:0x1079  */
    /* JADX WARN: Code duplicated, block: B:298:0x10d5  */
    /* JADX WARN: Code duplicated, block: B:301:0x10e7  */
    /* JADX WARN: Code duplicated, block: B:303:0x110f  */
    /* JADX WARN: Code duplicated, block: B:305:0x1117  */
    /* JADX WARN: Code duplicated, block: B:307:0x1123  */
    /* JADX WARN: Code duplicated, block: B:308:0x112a  */
    /* JADX WARN: Code duplicated, block: B:311:0x1141  */
    /* JADX WARN: Code duplicated, block: B:313:0x115a  */
    /* JADX WARN: Code duplicated, block: B:321:0x1194  */
    /* JADX WARN: Code duplicated, block: B:328:0x11b7  */
    /* JADX WARN: Code duplicated, block: B:329:0x11c2  */
    /* JADX WARN: Code duplicated, block: B:331:0x1219  */
    /* JADX WARN: Code duplicated, block: B:334:0x122a  */
    /* JADX WARN: Code duplicated, block: B:336:0x1247  */
    /* JADX WARN: Code duplicated, block: B:337:0x1252  */
    /* JADX WARN: Code duplicated, block: B:339:0x12a2  */
    /* JADX WARN: Code duplicated, block: B:342:0x12b3  */
    /* JADX WARN: Code duplicated, block: B:348:0x1197 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:351:0x113b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:61:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x02c4  */
    /* JADX WARN: Code duplicated, block: B:68:0x02ec  */
    /* JADX WARN: Code duplicated, block: B:74:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:77:0x0300  */
    /* JADX WARN: Code duplicated, block: B:79:0x0308  */
    /* JADX WARN: Code duplicated, block: B:82:0x032a  */
    /* JADX WARN: Code duplicated, block: B:88:0x0337  */
    /* JADX WARN: Code duplicated, block: B:91:0x033e  */
    /* JADX WARN: Code duplicated, block: B:93:0x0346  */
    /* JADX WARN: Code duplicated, block: B:96:0x0371  */
    /* JADX WARN: Code duplicated, block: B:99:0x03a3  */
    public static final void ChatScreen(final RadinViewModel radinViewModel, final Function0<Unit> onOpenDrawer, Composer composer, final int i) {
        final Context context;
        boolean zChanged;
        ChatScreenKt$ChatScreen$2$1 chatScreenKt$ChatScreen$2$1RememberedValue;
        MutableState mutableState;
        int i2;
        boolean z;
        Object objRememberedValue;
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult;
        boolean z2;
        Object objRememberedValue2;
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult2;
        Object objRememberedValue3;
        final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult3;
        boolean zChanged2;
        Object objRememberedValue4;
        Function0<ComposeUiNode> constructor;
        String wallpaperUri;
        boolean z3;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> constructor3;
        String str;
        final MutableState mutableState2;
        boolean z4;
        Object objRememberedValue5;
        Function0<ComposeUiNode> constructor4;
        float fM8124constructorimpl;
        Object objRememberedValue6;
        Function0<ComposeUiNode> constructor5;
        Object objRememberedValue7;
        final MutableState mutableState3;
        final State state;
        MutableState mutableState4;
        long jColor;
        int model1Used;
        int model1Limit;
        final String remainingHms;
        long model1RemainingMs;
        Object objRememberedValue8;
        Composer composer2;
        Function0<ComposeUiNode> constructor6;
        final boolean z5;
        boolean z6;
        final RadinExtraColors radinExtraColors;
        boolean zChanged3;
        Object objRememberedValue9;
        boolean z7;
        final RadinViewModel radinViewModel2;
        final boolean z8;
        boolean z9;
        float fM8124constructorimpl2;
        final boolean z10;
        final RadinExtraColors radinExtraColors2;
        final boolean z11;
        int i3;
        RadinExtraColors radinExtraColors3;
        Object objRememberedValue10;
        final MutableState mutableState5;
        boolean zChanged4;
        ArrayList arrayListRememberedValue;
        ArrayList arrayList;
        RadinPersonality radinPersonality;
        boolean z12;
        Object objRememberedValue11;
        final MutableState mutableState6;
        Object objRememberedValue12;
        final RadinViewModel radinViewModel3;
        boolean z13;
        Object objRememberedValue13;
        boolean z14;
        Object objRememberedValue14;
        boolean z15;
        Object objRememberedValue15;
        final RadinViewModel viewModel = radinViewModel;
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(onOpenDrawer, "onOpenDrawer");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1434342844);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ChatScreen)N(viewModel,onOpenDrawer)120@5731L7,121@5778L29,122@5847L29,123@5924L29,124@6003L29,125@6074L29,126@6161L29,127@6242L29,128@6319L29,129@6390L29,130@6477L29,131@6562L29,135@6724L7,137@6754L31,138@6813L34,139@6872L34,140@6935L34,141@7001L34,142@7061L31,143@7113L23,145@7177L59,145@7142L94,149@7294L177,149@7242L229,158@7586L65,156@7495L156,164@7761L65,162@7673L153,170@7951L253,168@7853L351,179@8325L402,177@8232L495,192@8831L11,189@8733L27368:ChatScreen.kt#2thlc2");
        int i4 = (i & 6) == 0 ? i | ((i & 8) == 0 ? composerStartRestartGroup.changed(viewModel) : composerStartRestartGroup.changedInstance(viewModel) ? 4 : 2) : i;
        if ((i & 48) == 0) {
            i4 |= composerStartRestartGroup.changedInstance(onOpenDrawer) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i4 & 19) != 18, i4 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1434342844, i4, -1, "com.example.ui.screens.ChatScreen (ChatScreen.kt:119)");
            }
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            Context context2 = (Context) objConsume;
            final State stateCollectAsStateWithLifecycle = FlowExtKt.collectAsStateWithLifecycle(viewModel.getSettings(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle2 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getMessages(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle3 = FlowExtKt.collectAsStateWithLifecycle(viewModel.isGenerating(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle4 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getStreamingText(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle5 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getChatError(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle6 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getPendingAttachment(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle7 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getEditingMessage(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle8 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getTts().isSpeaking(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle9 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getDualQuota(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final State stateCollectAsStateWithLifecycle10 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getActivePersonality(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            State stateCollectAsStateWithLifecycle11 = FlowExtKt.collectAsStateWithLifecycle(viewModel.getAllPersonalities(), (LifecycleOwner) null, (Lifecycle.State) null, (CoroutineContext) null, composerStartRestartGroup, 0, 7);
            final boolean zAreEqual = Intrinsics.areEqual(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getLanguage(), "fa");
            final SpeedMode speedModeFromId = SpeedMode.INSTANCE.fromId(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getSpeedMode());
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors4 = (RadinExtraColors) objConsume2;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281065283, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue16 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue16 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue16 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue16);
            }
            final MutableState mutableState7 = (MutableState) objRememberedValue16;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281067174, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue17 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue17 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue17 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue17);
            }
            final MutableState mutableState8 = (MutableState) objRememberedValue17;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281069062, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue18 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue18 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue18 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue18);
            }
            MutableState mutableState9 = (MutableState) objRememberedValue18;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281071078, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue19 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue19 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue19 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue19);
            }
            MutableState mutableState10 = (MutableState) objRememberedValue19;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281073190, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue20 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue20 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue20 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue20);
            }
            final MutableState mutableState11 = (MutableState) objRememberedValue20;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281075107, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue21 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue21 == Composer.INSTANCE.getEmpty()) {
                MutableState mutableStateMutableStateOf$default = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default("", null, 2, null);
                composerStartRestartGroup.updateRememberedValue(mutableStateMutableStateOf$default);
                objRememberedValue21 = mutableStateMutableStateOf$default;
            }
            final MutableState mutableState12 = (MutableState) objRememberedValue21;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            LazyListState lazyListStateRememberLazyListState = LazyListStateKt.rememberLazyListState(0, 0, composerStartRestartGroup, 0, 3);
            MessageEntity messageEntityChatScreen$lambda$6 = ChatScreen$lambda$6(stateCollectAsStateWithLifecycle7);
            String id = messageEntityChatScreen$lambda$6 != null ? messageEntityChatScreen$lambda$6.getId() : null;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281078847, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChanged5 = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle7);
            ChatScreenKt$ChatScreen$1$1 chatScreenKt$ChatScreen$1$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged5) {
                context = context2;
            } else {
                context = context2;
                if (chatScreenKt$ChatScreen$1$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String str2 = id;
                int i5 = i4;
                EffectsKt.LaunchedEffect(str2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) chatScreenKt$ChatScreen$1$1RememberedValue, composerStartRestartGroup, 0);
                Integer numValueOf = Integer.valueOf(ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).size());
                Integer numValueOf2 = Integer.valueOf(ChatScreen$lambda$3(stateCollectAsStateWithLifecycle4).length());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281082709, "CC(remember):ChatScreen.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle3) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
                chatScreenKt$ChatScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    mutableState = mutableState9;
                } else {
                    mutableState = mutableState9;
                    if (chatScreenKt$ChatScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) chatScreenKt$ChatScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                    ActivityResultContracts.PickVisualMedia pickVisualMedia = new ActivityResultContracts.PickVisualMedia();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281091941, "CC(remember):ChatScreen.kt#9igjgp");
                    i2 = i5 & 14;
                    if (i2 != 4 || ((i5 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                        z = true;
                    } else {
                        z = false;
                    }
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    ActivityResultContracts.OpenDocument openDocument = new ActivityResultContracts.OpenDocument();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281097541, "CC(remember):ChatScreen.kt#9igjgp");
                    if (i2 != 4 || ((i5 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (!z2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                    ActivityResultContracts.StartActivityForResult startActivityForResult = new ActivityResultContracts.StartActivityForResult();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281103809, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda67
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$33$0(mutableState7, (ActivityResult) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult, (Function1) objRememberedValue3, composerStartRestartGroup, 48);
                    ActivityResultContracts.RequestPermission requestPermission = new ActivityResultContracts.RequestPermission();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281115926, "CC(remember):ChatScreen.kt#9igjgp");
                    zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (!zChanged2 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj).booleanValue());
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult4 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                    Modifier modifierM285backgroundbw27NRU$default = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default);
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
                    Composer composerM4432constructorimpl = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyMaybeCachedBoxMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551842620, "C209@9404L26691:ChatScreen.kt#2thlc2");
                    wallpaperUri = ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri();
                    if (wallpaperUri != null || StringsKt.isBlank(wallpaperUri)) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    if (!z3) {
                        composerStartRestartGroup.startReplaceGroup(1551057172);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "196@8976L216,205@9327L11,202@9205L179");
                        SingletonAsyncImageKt.m8607AsyncImagegl8XCv8(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri(), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composerStartRestartGroup, 1573296, 0, 4024);
                        BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1551472324);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    Modifier modifierStatusBarsPadding = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding);
                    constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1127764300, "C215@9606L4452,299@14166L4679,388@18915L4861,477@23871L1082,477@23823L1130,516@25726L10359,503@25044L11041:ChatScreen.kt#2thlc2");
                    Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(10.0f));
                    Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN4);
                    constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646201500, "C222@9913L251,232@10306L30,229@10182L173,236@10458L3586:ChatScreen.kt#2thlc2");
                    ImageVector menu = MenuKt.getMenu(Icons.Outlined.INSTANCE);
                    if (zAreEqual) {
                        str = "منو";
                    } else {
                        str = "Menu";
                    }
                    mutableState2 = mutableState;
                    RadinWidgetsKt.m8675FloatingCircleButtonV9fs2A(menu, str, onOpenDrawer, "chat_menu_button", null, 0L, composerStartRestartGroup, ((i5 << 3) & 896) | 3072, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1544874338, "CC(remember):ChatScreen.kt#9igjgp");
                    if (i2 != 4 || ((i5 & 8) != 0 && composerStartRestartGroup.changedInstance(viewModel))) {
                        z4 = true;
                    } else {
                        z4 = false;
                    }
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (!z4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    RadinWidgetsKt.SpeedModePill(speedModeFromId, zAreEqual, (Function1) objRememberedValue5, null, composerStartRestartGroup, 0, 8);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    Modifier.Companion companion = Modifier.INSTANCE;
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion);
                    constructor4 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -168728881, "C243@10878L1253,237@10484L1647,270@12259L24,271@12340L11,272@12392L1634,268@12153L1873:ChatScreen.kt#2thlc2");
                    RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
                    long jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(radinExtraColors4.m8903getPillBackground0d7_KjU(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                    float fM8124constructorimpl3 = Dp.m8124constructorimpl(2.0f);
                    if (radinExtraColors4.isDark()) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                    } else {
                        fM8124constructorimpl = Dp.m8124constructorimpl(3.0f);
                    }
                    SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), circleShape, jM5311copywmQWz5c$default, 0L, fM8124constructorimpl3, fM8124constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(1700978211, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda70
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0(viewModel, zAreEqual, mutableState2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 72);
                    boolean zChatScreen$lambda$18 = ChatScreen$lambda$18(mutableState2);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -836673578, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda71
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$35$0$0$1$1$0(mutableState2);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    AndroidMenu_androidKt.m2152DropdownMenuIlH_yew(zChatScreen$lambda$18, (Function0) objRememberedValue6, null, 0L, null, null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1785274663, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda72
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2(viewModel, zAreEqual, mutableState2, radinExtraColors4, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 1916);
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
                    Modifier modifierM1048paddingVpY3zN5 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(2.0f));
                    Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically2, composerStartRestartGroup, 54);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN5);
                    constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                    if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                        ComposablesKt.invalidApplier();
                    }
                    composerStartRestartGroup.startReusableNode();
                    if (composerStartRestartGroup.getInserting()) {
                        composerStartRestartGroup.createNode(constructor5);
                    } else {
                        composerStartRestartGroup.useNode();
                    }
                    Composer composerM4432constructorimpl5 = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -496194959, "C308@14566L11,313@14875L27,315@14980L1244,306@14474L1750,356@17403L11,360@17673L30,362@17781L1050,354@17311L1520:ChatScreen.kt#2thlc2");
                    RoundedCornerShape circleShape2 = RoundedCornerShapeKt.getCircleShape();
                    long jM5311copywmQWz5c$default2 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                    Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985829112, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        mutableState3 = mutableState10;
                        objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda73
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$35$0$1$0$0(mutableState3);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                    } else {
                        mutableState3 = mutableState10;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    state = stateCollectAsStateWithLifecycle3;
                    mutableState4 = mutableState3;
                    SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue7, 15, null), "chat_personality_chip"), circleShape2, jM5311copywmQWz5c$default2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1476206894, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda74
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$1(zAreEqual, stateCollectAsStateWithLifecycle10, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                        composerStartRestartGroup.startReplaceGroup(-985783010);
                        composerStartRestartGroup.endReplaceGroup();
                        jColor = ColorKt.Color(4279286145L);
                    } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                        composerStartRestartGroup.startReplaceGroup(-985780078);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "341@16396L11");
                        jColor = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError();
                        composerStartRestartGroup.endReplaceGroup();
                    } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                        composerStartRestartGroup.startReplaceGroup(-985777506);
                        composerStartRestartGroup.endReplaceGroup();
                        jColor = ColorKt.Color(4294286859L);
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-985776034);
                        composerStartRestartGroup.endReplaceGroup();
                        jColor = ColorKt.Color(4279286145L);
                    }
                    final long j = jColor;
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                        remainingHms = "PRO ∞";
                    } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                        remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getSoonestCooldownMs());
                    } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                        int activeSlot = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                        ReferralHashUtil referralHashUtil = ReferralHashUtil.INSTANCE;
                        if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                            model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2RemainingMs();
                        } else {
                            model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1RemainingMs();
                        }
                        remainingHms = "M" + activeSlot + ServerSentEventKt.SPACE + referralHashUtil.formatRemainingHms(model1RemainingMs);
                    } else {
                        int activeSlot2 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                        if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                            model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Used();
                        } else {
                            model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Used();
                        }
                        if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                            model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Limit();
                        } else {
                            model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Limit();
                        }
                        remainingHms = "M" + activeSlot2 + " • " + model1Used + DomExceptionUtils.SEPARATOR + model1Limit;
                    }
                    RoundedCornerShape circleShape3 = RoundedCornerShapeKt.getCircleShape();
                    long jM5311copywmQWz5c$default3 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                    Modifier modifierClip2 = ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985739573, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda49
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$35$0$1$2$0(mutableState11);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip2, false, null, null, null, (Function0) objRememberedValue8, 15, null), "chat_model_quota_pill"), circleShape3, jM5311copywmQWz5c$default3, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1875922811, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda50
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$3(j, remainingHms, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                    composer2 = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                    Alignment center = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                    ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                    CompositionLocalMap currentCompositionLocalMap6 = composer2.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                    constructor6 = ComposeUiNode.INSTANCE.getConstructor();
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
                    Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composer2);
                    Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composer2, 130308821, "C:ChatScreen.kt#2thlc2");
                    if (!ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).isEmpty() && !ChatScreen$lambda$2(state)) {
                        composer2.startReplaceGroup(130218424);
                        ComposerKt.sourceInformation(composer2, "398@19332L29,399@19402L46,400@19488L46,395@19173L384");
                        String assistantName = ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getAssistantName();
                        ComposerKt.sourceInformationMarkerStart(composer2, -272888673, "CC(remember):ChatScreen.kt#9igjgp");
                        if (i2 != 4) {
                            radinViewModel3 = radinViewModel;
                            z13 = (i5 & 8) != 0 && composer2.changedInstance(radinViewModel3);
                            objRememberedValue13 = composer2.rememberedValue();
                            if (!z13 || objRememberedValue13 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda51
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return ChatScreenKt.ChatScreen$lambda$35$0$2$0$0(radinViewModel3, (String) obj);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue13);
                            }
                            Function1 function1 = (Function1) objRememberedValue13;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerStart(composer2, -272886416, "CC(remember):ChatScreen.kt#9igjgp");
                            if (i2 != 4 || ((i5 & 8) != 0 && composer2.changedInstance(radinViewModel3))) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            objRememberedValue14 = composer2.rememberedValue();
                            if (!z14 || objRememberedValue14 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue14 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda52
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ChatScreenKt.ChatScreen$lambda$35$0$2$1$0(radinViewModel3);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue14);
                            }
                            Function0 function0 = (Function0) objRememberedValue14;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerStart(composer2, -272883664, "CC(remember):ChatScreen.kt#9igjgp");
                            if (i2 != 4 || ((i5 & 8) != 0 && composer2.changedInstance(radinViewModel3))) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            objRememberedValue15 = composer2.rememberedValue();
                            if (!z15 || objRememberedValue15 == Composer.INSTANCE.getEmpty()) {
                                objRememberedValue15 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda53
                                    @Override // kotlin.jvm.functions.Function0
                                    public final Object invoke() {
                                        return ChatScreenKt.ChatScreen$lambda$35$0$2$2$0(radinViewModel3);
                                    }
                                };
                                composer2.updateRememberedValue(objRememberedValue15);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            EmptyChatWelcome(assistantName, zAreEqual, function1, function0, (Function0) objRememberedValue15, composer2, 0);
                            composer2.endReplaceGroup();
                            radinExtraColors = radinExtraColors4;
                            radinViewModel2 = radinViewModel3;
                            z7 = false;
                            z8 = zAreEqual;
                        } else {
                            radinViewModel3 = radinViewModel;
                        }
                        objRememberedValue13 = composer2.rememberedValue();
                        if (!z13) {
                            objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda51
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$0$0(radinViewModel3, (String) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        } else {
                            objRememberedValue13 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda51
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$0$0(radinViewModel3, (String) obj);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue13);
                        }
                        Function1 function2 = (Function1) objRememberedValue13;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, -272886416, "CC(remember):ChatScreen.kt#9igjgp");
                        if (i2 != 4) {
                            z14 = true;
                        } else {
                            z14 = true;
                        }
                        objRememberedValue14 = composer2.rememberedValue();
                        if (!z14) {
                            objRememberedValue14 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda52
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$1$0(radinViewModel3);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue14);
                        } else {
                            objRememberedValue14 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda52
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$1$0(radinViewModel3);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue14);
                        }
                        Function0 function3 = (Function0) objRememberedValue14;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerStart(composer2, -272883664, "CC(remember):ChatScreen.kt#9igjgp");
                        if (i2 != 4) {
                            z15 = true;
                        } else {
                            z15 = true;
                        }
                        objRememberedValue15 = composer2.rememberedValue();
                        if (!z15) {
                            objRememberedValue15 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda53
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$2$0(radinViewModel3);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue15);
                        } else {
                            objRememberedValue15 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda53
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$2$0(radinViewModel3);
                                }
                            };
                            composer2.updateRememberedValue(objRememberedValue15);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        EmptyChatWelcome(assistantName, zAreEqual, function2, function3, (Function0) objRememberedValue15, composer2, 0);
                        composer2.endReplaceGroup();
                        radinExtraColors = radinExtraColors4;
                        radinViewModel2 = radinViewModel3;
                        z7 = false;
                        z8 = zAreEqual;
                    } else {
                        z5 = zAreEqual;
                        composer2.startReplaceGroup(130782035);
                        ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                        Modifier modifierM1121widthInVpY3zN4$default = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                        PaddingValues paddingValuesM1041PaddingValuesYgX7TsA = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                        ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                        boolean zChanged6 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                        if (i2 != 4 || ((i5 & 8) != 0 && composer2.changedInstance(radinViewModel))) {
                            z6 = true;
                        } else {
                            z6 = false;
                        }
                        context = context;
                        state = state;
                        radinExtraColors = radinExtraColors4;
                        zChanged3 = z6 | zChanged6 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                        objRememberedValue9 = composer2.rememberedValue();
                        if (!zChanged3 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                            Function1 function4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj);
                                }
                            };
                            z5 = z5;
                            composer2.updateRememberedValue(function4);
                            objRememberedValue9 = function4;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        z7 = false;
                        radinViewModel2 = radinViewModel;
                        z8 = z5;
                        LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA, false, horizontalOrVerticalM739spacedBy0680j_5, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                        composer2 = composer2;
                        composer2.endReplaceGroup();
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ChatScreen$lambda$4(stateCollectAsStateWithLifecycle5) != null) {
                        z9 = true;
                    } else {
                        z9 = z7;
                    }
                    AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, z9, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1432570384, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda56
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$3(radinViewModel2, stateCollectAsStateWithLifecycle5, z8, (AnimatedVisibilityScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composer2, 54), composer2, 1572870, 30);
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                    long jM5311copywmQWz5c$default4 = Color.m5311copywmQWz5c$default(radinExtraColors.m8902getComposerBackground0d7_KjU(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                    float fM8124constructorimpl4 = Dp.m8124constructorimpl(3.0f);
                    if (radinExtraColors.isDark()) {
                        fM8124constructorimpl2 = Dp.m8124constructorimpl(r11);
                    } else {
                        fM8124constructorimpl2 = Dp.m8124constructorimpl(4.0f);
                    }
                    RoundedCornerShape roundedCornerShape = roundedCornerShapeM1377RoundedCornerShape0680j_4;
                    z10 = z8;
                    radinExtraColors2 = radinExtraColors;
                    final Context context3 = context;
                    final State state2 = state;
                    Composer composer3 = composer2;
                    SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(columnScopeInstance.align(SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null), Alignment.INSTANCE.getCenterHorizontally()))), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(10.0f)), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f))), roundedCornerShape, jM5311copywmQWz5c$default4, 0L, fM8124constructorimpl4, fM8124constructorimpl2, null, ComposableLambdaKt.rememberComposableLambda(-1260870963, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda57
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$4(radinExtraColors2, stateCollectAsStateWithLifecycle7, z10, radinViewModel, mutableState7, stateCollectAsStateWithLifecycle6, mutableState8, context3, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult4, state2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composer2, 54), composer3, 12607488, 72);
                    composerStartRestartGroup = composer3;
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
                    if (ChatScreen$lambda$15(mutableState8)) {
                        composerStartRestartGroup.startReplaceGroup(152318742);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "705@36187L27,706@36259L11,707@36299L2775,704@36138L2936");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282007135, "CC(remember):ChatScreen.kt#9igjgp");
                        objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda58
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$36$0(mutableState8);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        i3 = 6;
                        z11 = z10;
                        ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue12, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2017246635, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda59
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj, Object obj2, Object obj3) {
                                return ChatScreenKt.ChatScreen$lambda$37(z11, managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, radinViewModel, mutableState8, (ColumnScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        z11 = z10;
                        i3 = 6;
                        composerStartRestartGroup.startReplaceGroup(155155614);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ChatScreen$lambda$21(mutableState4)) {
                        composerStartRestartGroup.startReplaceGroup(155396856);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "767@39185L421,777@39664L28,778@39737L11,779@39777L4847,776@39615L5009");
                        List<RadinPersonality> listChatScreen$lambda$10 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        String strChatScreen$lambda$27 = ChatScreen$lambda$27(mutableState12);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282103465, "CC(remember):ChatScreen.kt#9igjgp");
                        zChanged4 = composerStartRestartGroup.changed(listChatScreen$lambda$10) | composerStartRestartGroup.changed(strChatScreen$lambda$27);
                        arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!zChanged4 || arrayListRememberedValue == Composer.INSTANCE.getEmpty()) {
                            if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                                arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                            } else {
                                List<RadinPersonality> listChatScreen$lambda$11 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                                arrayList = new ArrayList();
                                for (Object obj : listChatScreen$lambda$11) {
                                    radinPersonality = (RadinPersonality) obj;
                                    if (!StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true) || StringsKt.contains((CharSequence) radinPersonality.getNameFa(), (CharSequence) ChatScreen$lambda$27(mutableState12), true) || StringsKt.contains((CharSequence) radinPersonality.getShortDescFa(), (CharSequence) ChatScreen$lambda$27(mutableState12), true) || StringsKt.contains((CharSequence) radinPersonality.getShortDescEn(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                        z12 = true;
                                    } else {
                                        z12 = z7;
                                    }
                                    if (z12) {
                                        arrayList.add(obj);
                                    }
                                }
                                arrayListRememberedValue = arrayList;
                            }
                            composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                        }
                        final List list = (List) arrayListRememberedValue;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282118400, "CC(remember):ChatScreen.kt#9igjgp");
                        objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                            mutableState6 = mutableState4;
                            objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda61
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$39$0(mutableState6);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                        } else {
                            mutableState6 = mutableState4;
                        }
                        Function0 function5 = (Function0) objRememberedValue11;
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        long surfaceContainer = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer();
                        final boolean z16 = z11;
                        final MutableState mutableState13 = mutableState6;
                        Function3 function6 = new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda62
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return ChatScreenKt.ChatScreen$lambda$40(list, stateCollectAsStateWithLifecycle10, radinExtraColors2, radinViewModel, z16, mutableState13, mutableState12, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        };
                        radinExtraColors3 = radinExtraColors2;
                        z11 = z16;
                        ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8(function5, null, null, 0.0f, false, null, surfaceContainer, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(206767636, true, function6, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        radinExtraColors3 = radinExtraColors2;
                        composerStartRestartGroup.startReplaceGroup(160661214);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ChatScreen$lambda$24(r14)) {
                        composerStartRestartGroup.startReplaceGroup(160881252);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "875@44767L31,876@44843L11,877@44883L4421,874@44718L4586");
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282281699, "CC(remember):ChatScreen.kt#9igjgp");
                        objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                            mutableState5 = mutableState11;
                            objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda63
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return ChatScreenKt.ChatScreen$lambda$41$0(mutableState5);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                        } else {
                            mutableState5 = r14;
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        final RadinExtraColors radinExtraColors5 = radinExtraColors3;
                        viewModel = radinViewModel;
                        ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue10, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(192517491, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda64
                            @Override // kotlin.jvm.functions.Function3
                            public final Object invoke(Object obj2, Object obj3, Object obj4) {
                                return ChatScreenKt.ChatScreen$lambda$42(z11, radinExtraColors5, radinViewModel, stateCollectAsStateWithLifecycle9, mutableState5, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                            }
                        }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        viewModel = radinViewModel;
                        composerStartRestartGroup.startReplaceGroup(165303774);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
                chatScreenKt$ChatScreen$2$1RememberedValue = new ChatScreenKt$ChatScreen$2$1(lazyListStateRememberLazyListState, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, null);
                composerStartRestartGroup.updateRememberedValue(chatScreenKt$ChatScreen$2$1RememberedValue);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(numValueOf, numValueOf2, (Function2) chatScreenKt$ChatScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                ActivityResultContracts.PickVisualMedia pickVisualMedia2 = new ActivityResultContracts.PickVisualMedia();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281091941, "CC(remember):ChatScreen.kt#9igjgp");
                i2 = i5 & 14;
                if (i2 != 4) {
                    z = true;
                } else {
                    z = true;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                ActivityResultContracts.OpenDocument openDocument2 = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281097541, "CC(remember):ChatScreen.kt#9igjgp");
                if (i2 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument2, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                ActivityResultContracts.StartActivityForResult startActivityForResult2 = new ActivityResultContracts.StartActivityForResult();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281103809, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$33$0(mutableState7, (ActivityResult) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult2, (Function1) objRememberedValue3, composerStartRestartGroup, 48);
                ActivityResultContracts.RequestPermission requestPermission2 = new ActivityResultContracts.RequestPermission();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281115926, "CC(remember):ChatScreen.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult5 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission2, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                Modifier modifierM285backgroundbw27NRU$default2 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default2);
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
                Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551842620, "C209@9404L26691:ChatScreen.kt#2thlc2");
                wallpaperUri = ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri();
                if (wallpaperUri != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    composerStartRestartGroup.startReplaceGroup(1551057172);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "196@8976L216,205@9327L11,202@9205L179");
                    SingletonAsyncImageKt.m8607AsyncImagegl8XCv8(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri(), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composerStartRestartGroup, 1573296, 0, 4024);
                    BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1551472324);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierStatusBarsPadding2 = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding2);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl8 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl8, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1127764300, "C215@9606L4452,299@14166L4679,388@18915L4861,477@23871L1082,477@23823L1130,516@25726L10359,503@25044L11041:ChatScreen.kt#2thlc2");
                Modifier modifierM1048paddingVpY3zN6 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(10.0f));
                Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween2 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(spaceBetween2, centerVertically3, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN6);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl9 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl9, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646201500, "C222@9913L251,232@10306L30,229@10182L173,236@10458L3586:ChatScreen.kt#2thlc2");
                ImageVector menu2 = MenuKt.getMenu(Icons.Outlined.INSTANCE);
                if (zAreEqual) {
                    str = "منو";
                } else {
                    str = "Menu";
                }
                mutableState2 = mutableState;
                RadinWidgetsKt.m8675FloatingCircleButtonV9fs2A(menu2, str, onOpenDrawer, "chat_menu_button", null, 0L, composerStartRestartGroup, ((i5 << 3) & 896) | 3072, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1544874338, "CC(remember):ChatScreen.kt#9igjgp");
                if (i2 != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                RadinWidgetsKt.SpeedModePill(speedModeFromId, zAreEqual, (Function1) objRememberedValue5, null, composerStartRestartGroup, 0, 8);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier.Companion companion2 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy5 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion2);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl10 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl10, measurePolicyMaybeCachedBoxMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance5 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -168728881, "C243@10878L1253,237@10484L1647,270@12259L24,271@12340L11,272@12392L1634,268@12153L1873:ChatScreen.kt#2thlc2");
                RoundedCornerShape circleShape4 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default5 = Color.m5311copywmQWz5c$default(radinExtraColors4.m8903getPillBackground0d7_KjU(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                float fM8124constructorimpl5 = Dp.m8124constructorimpl(2.0f);
                if (radinExtraColors4.isDark()) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                } else {
                    fM8124constructorimpl = Dp.m8124constructorimpl(3.0f);
                }
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), circleShape4, jM5311copywmQWz5c$default5, 0L, fM8124constructorimpl5, fM8124constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(1700978211, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0(viewModel, zAreEqual, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 72);
                boolean zChatScreen$lambda$19 = ChatScreen$lambda$18(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -836673578, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda71
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$1$1$0(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMenu_androidKt.m2152DropdownMenuIlH_yew(zChatScreen$lambda$19, (Function0) objRememberedValue6, null, 0L, null, null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1785274663, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda72
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2(viewModel, zAreEqual, mutableState2, radinExtraColors4, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 1916);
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
                Modifier modifierM1048paddingVpY3zN7 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(2.0f));
                Alignment.Vertical centerVertically4 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, centerVertically4, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN7);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4432constructorimpl11 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl11, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -496194959, "C308@14566L11,313@14875L27,315@14980L1244,306@14474L1750,356@17403L11,360@17673L30,362@17781L1050,354@17311L1520:ChatScreen.kt#2thlc2");
                RoundedCornerShape circleShape5 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default6 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                Modifier modifierClip3 = ClipKt.clip(BorderKt.m296borderxT4_qwU(RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985829112, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState10;
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda73
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$0$0(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState3 = mutableState10;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                state = stateCollectAsStateWithLifecycle3;
                mutableState4 = mutableState3;
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip3, false, null, null, null, (Function0) objRememberedValue7, 15, null), "chat_personality_chip"), circleShape5, jM5311copywmQWz5c$default6, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1476206894, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$1(zAreEqual, stateCollectAsStateWithLifecycle10, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                    composerStartRestartGroup.startReplaceGroup(-985783010);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4279286145L);
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                    composerStartRestartGroup.startReplaceGroup(-985780078);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "341@16396L11");
                    jColor = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError();
                    composerStartRestartGroup.endReplaceGroup();
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                    composerStartRestartGroup.startReplaceGroup(-985777506);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4294286859L);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-985776034);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4279286145L);
                }
                final long j2 = jColor;
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                    remainingHms = "PRO ∞";
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                    remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getSoonestCooldownMs());
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                    int activeSlot3 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                    ReferralHashUtil referralHashUtil2 = ReferralHashUtil.INSTANCE;
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2RemainingMs();
                    } else {
                        model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1RemainingMs();
                    }
                    remainingHms = "M" + activeSlot3 + ServerSentEventKt.SPACE + referralHashUtil2.formatRemainingHms(model1RemainingMs);
                } else {
                    int activeSlot4 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Used();
                    } else {
                        model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Used();
                    }
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Limit();
                    } else {
                        model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Limit();
                    }
                    remainingHms = "M" + activeSlot4 + " • " + model1Used + DomExceptionUtils.SEPARATOR + model1Limit;
                }
                RoundedCornerShape circleShape6 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default7 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                Modifier modifierClip4 = ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j2, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985739573, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$2$0(mutableState11);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip4, false, null, null, null, (Function0) objRememberedValue8, 15, null), "chat_model_quota_pill"), circleShape6, jM5311copywmQWz5c$default7, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1875922811, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$3(j2, remainingHms, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Alignment center2 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy6 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap12 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default2);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl12 = Updater.m4432constructorimpl(composer2);
                Updater.m4440setimpl(composerM4432constructorimpl12, measurePolicyMaybeCachedBoxMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance6 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 130308821, "C:ChatScreen.kt#2thlc2");
                if (!ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).isEmpty()) {
                    z5 = zAreEqual;
                    composer2.startReplaceGroup(130782035);
                    ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                    Modifier modifierM1121widthInVpY3zN4$default2 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                    PaddingValues paddingValuesM1041PaddingValuesYgX7TsA2 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChanged7 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                    if (i2 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    context = context;
                    state = state;
                    radinExtraColors = radinExtraColors4;
                    zChanged3 = z6 | zChanged7 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                    objRememberedValue9 = composer2.rememberedValue();
                    if (!zChanged3) {
                        Function1 function7 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function7);
                        objRememberedValue9 = function7;
                    } else {
                        Function1 function8 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function8);
                        objRememberedValue9 = function8;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    z7 = false;
                    radinViewModel2 = radinViewModel;
                    z8 = z5;
                    LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default2, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA2, false, horizontalOrVerticalM739spacedBy0680j_7, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                } else {
                    z5 = zAreEqual;
                    composer2.startReplaceGroup(130782035);
                    ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                    Modifier modifierM1121widthInVpY3zN4$default3 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                    PaddingValues paddingValuesM1041PaddingValuesYgX7TsA3 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_8 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChanged8 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                    if (i2 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    context = context;
                    state = state;
                    radinExtraColors = radinExtraColors4;
                    zChanged3 = z6 | zChanged8 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                    objRememberedValue9 = composer2.rememberedValue();
                    if (!zChanged3) {
                        Function1 function9 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function9);
                        objRememberedValue9 = function9;
                    } else {
                        Function1 function10 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function10);
                        objRememberedValue9 = function10;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    z7 = false;
                    radinViewModel2 = radinViewModel;
                    z8 = z5;
                    LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default3, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA3, false, horizontalOrVerticalM739spacedBy0680j_8, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ChatScreen$lambda$4(stateCollectAsStateWithLifecycle5) != null) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance2, z9, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1432570384, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$3(radinViewModel2, stateCollectAsStateWithLifecycle5, z8, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), composer2, 1572870, 30);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                long jM5311copywmQWz5c$default8 = Color.m5311copywmQWz5c$default(radinExtraColors.m8902getComposerBackground0d7_KjU(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                float fM8124constructorimpl6 = Dp.m8124constructorimpl(3.0f);
                if (radinExtraColors.isDark()) {
                    fM8124constructorimpl2 = Dp.m8124constructorimpl(r11);
                } else {
                    fM8124constructorimpl2 = Dp.m8124constructorimpl(4.0f);
                }
                RoundedCornerShape roundedCornerShape2 = roundedCornerShapeM1377RoundedCornerShape0680j_5;
                z10 = z8;
                radinExtraColors2 = radinExtraColors;
                final Context context4 = context;
                final State state3 = state;
                Composer composer4 = composer2;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(columnScopeInstance2.align(SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null), Alignment.INSTANCE.getCenterHorizontally()))), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(10.0f)), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f))), roundedCornerShape2, jM5311copywmQWz5c$default8, 0L, fM8124constructorimpl6, fM8124constructorimpl2, null, ComposableLambdaKt.rememberComposableLambda(-1260870963, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4(radinExtraColors2, stateCollectAsStateWithLifecycle7, z10, radinViewModel, mutableState7, stateCollectAsStateWithLifecycle6, mutableState8, context4, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult5, state3, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer4, 12607488, 72);
                composerStartRestartGroup = composer4;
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
                if (ChatScreen$lambda$15(mutableState8)) {
                    composerStartRestartGroup.startReplaceGroup(152318742);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "705@36187L27,706@36259L11,707@36299L2775,704@36138L2936");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282007135, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda58
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$36$0(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 = 6;
                    z11 = z10;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue12, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2017246635, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda59
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$37(z11, managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, radinViewModel, mutableState8, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    z11 = z10;
                    i3 = 6;
                    composerStartRestartGroup.startReplaceGroup(155155614);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ChatScreen$lambda$21(mutableState4)) {
                    composerStartRestartGroup.startReplaceGroup(155396856);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "767@39185L421,777@39664L28,778@39737L11,779@39777L4847,776@39615L5009");
                    List<RadinPersonality> listChatScreen$lambda$12 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                    String strChatScreen$lambda$28 = ChatScreen$lambda$27(mutableState12);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282103465, "CC(remember):ChatScreen.kt#9igjgp");
                    zChanged4 = composerStartRestartGroup.changed(listChatScreen$lambda$12) | composerStartRestartGroup.changed(strChatScreen$lambda$28);
                    arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                            arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        } else {
                            List<RadinPersonality> listChatScreen$lambda$13 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                radinPersonality = (RadinPersonality) obj;
                                if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                if (z12) {
                                    arrayList.add(obj);
                                }
                            }
                            arrayListRememberedValue = arrayList;
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                    } else {
                        if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                            arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        } else {
                            List<RadinPersonality> listChatScreen$lambda$14 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                radinPersonality = (RadinPersonality) obj;
                                if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                if (z12) {
                                    arrayList.add(obj);
                                }
                            }
                            arrayListRememberedValue = arrayList;
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                    }
                    final List list2 = (List) arrayListRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282118400, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        mutableState6 = mutableState4;
                        objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda61
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$39$0(mutableState6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        mutableState6 = mutableState4;
                    }
                    Function0 function11 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    long surfaceContainer2 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer();
                    final boolean z17 = z11;
                    final MutableState mutableState14 = mutableState6;
                    Function3 function12 = new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda62
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$40(list2, stateCollectAsStateWithLifecycle10, radinExtraColors2, radinViewModel, z17, mutableState14, mutableState12, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    };
                    radinExtraColors3 = radinExtraColors2;
                    z11 = z17;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8(function11, null, null, 0.0f, false, null, surfaceContainer2, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(206767636, true, function12, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    radinExtraColors3 = radinExtraColors2;
                    composerStartRestartGroup.startReplaceGroup(160661214);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ChatScreen$lambda$24(r14)) {
                    composerStartRestartGroup.startReplaceGroup(160881252);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "875@44767L31,876@44843L11,877@44883L4421,874@44718L4586");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282281699, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState11;
                        objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda63
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$41$0(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        mutableState5 = r14;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final RadinExtraColors radinExtraColors6 = radinExtraColors3;
                    viewModel = radinViewModel;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue10, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(192517491, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda64
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$42(z11, radinExtraColors6, radinViewModel, stateCollectAsStateWithLifecycle9, mutableState5, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    viewModel = radinViewModel;
                    composerStartRestartGroup.startReplaceGroup(165303774);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            chatScreenKt$ChatScreen$1$1RememberedValue = new ChatScreenKt$ChatScreen$1$1(stateCollectAsStateWithLifecycle7, mutableState7, null);
            composerStartRestartGroup.updateRememberedValue(chatScreenKt$ChatScreen$1$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String str3 = id;
            int i6 = i4;
            EffectsKt.LaunchedEffect(str3, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) chatScreenKt$ChatScreen$1$1RememberedValue, composerStartRestartGroup, 0);
            Integer numValueOf3 = Integer.valueOf(ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).size());
            Integer numValueOf4 = Integer.valueOf(ChatScreen$lambda$3(stateCollectAsStateWithLifecycle4).length());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281082709, "CC(remember):ChatScreen.kt#9igjgp");
            zChanged = composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle2) | composerStartRestartGroup.changed(stateCollectAsStateWithLifecycle3) | composerStartRestartGroup.changed(lazyListStateRememberLazyListState);
            chatScreenKt$ChatScreen$2$1RememberedValue = composerStartRestartGroup.rememberedValue();
            if (zChanged) {
                mutableState = mutableState9;
                if (chatScreenKt$ChatScreen$2$1RememberedValue == Composer.INSTANCE.getEmpty()) {
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(numValueOf3, numValueOf4, (Function2) chatScreenKt$ChatScreen$2$1RememberedValue, composerStartRestartGroup, 0);
                ActivityResultContracts.PickVisualMedia pickVisualMedia3 = new ActivityResultContracts.PickVisualMedia();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281091941, "CC(remember):ChatScreen.kt#9igjgp");
                i2 = i6 & 14;
                if (i2 != 4) {
                    z = true;
                } else {
                    z = true;
                }
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z) {
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                ActivityResultContracts.OpenDocument openDocument3 = new ActivityResultContracts.OpenDocument();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281097541, "CC(remember):ChatScreen.kt#9igjgp");
                if (i2 != 4) {
                    z2 = true;
                } else {
                    z2 = true;
                }
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (!z2) {
                    objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                } else {
                    objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument3, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
                ActivityResultContracts.StartActivityForResult startActivityForResult3 = new ActivityResultContracts.StartActivityForResult();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281103809, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda67
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$33$0(mutableState7, (ActivityResult) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult3, (Function1) objRememberedValue3, composerStartRestartGroup, 48);
                ActivityResultContracts.RequestPermission requestPermission3 = new ActivityResultContracts.RequestPermission();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281115926, "CC(remember):ChatScreen.kt#9igjgp");
                zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (!zChanged2) {
                    objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                } else {
                    objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult6 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission3, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
                Modifier modifierM285backgroundbw27NRU$default3 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy7 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default3);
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
                Composer composerM4432constructorimpl13 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance7 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551842620, "C209@9404L26691:ChatScreen.kt#2thlc2");
                wallpaperUri = ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri();
                if (wallpaperUri != null) {
                    z3 = true;
                } else {
                    z3 = true;
                }
                if (!z3) {
                    composerStartRestartGroup.startReplaceGroup(1551057172);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "196@8976L216,205@9327L11,202@9205L179");
                    SingletonAsyncImageKt.m8607AsyncImagegl8XCv8(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri(), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composerStartRestartGroup, 1573296, 0, 4024);
                    BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    composerStartRestartGroup.startReplaceGroup(1551472324);
                    composerStartRestartGroup.endReplaceGroup();
                }
                Modifier modifierStatusBarsPadding3 = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding3);
                constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl14 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl14, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1127764300, "C215@9606L4452,299@14166L4679,388@18915L4861,477@23871L1082,477@23823L1130,516@25726L10359,503@25044L11041:ChatScreen.kt#2thlc2");
                Modifier modifierM1048paddingVpY3zN8 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(10.0f));
                Alignment.Vertical centerVertically5 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical spaceBetween3 = Arrangement.INSTANCE.getSpaceBetween();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(spaceBetween3, centerVertically5, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN8);
                constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl15 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl15, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646201500, "C222@9913L251,232@10306L30,229@10182L173,236@10458L3586:ChatScreen.kt#2thlc2");
                ImageVector menu3 = MenuKt.getMenu(Icons.Outlined.INSTANCE);
                if (zAreEqual) {
                    str = "منو";
                } else {
                    str = "Menu";
                }
                mutableState2 = mutableState;
                RadinWidgetsKt.m8675FloatingCircleButtonV9fs2A(menu3, str, onOpenDrawer, "chat_menu_button", null, 0L, composerStartRestartGroup, ((i6 << 3) & 896) | 3072, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1544874338, "CC(remember):ChatScreen.kt#9igjgp");
                if (i2 != 4) {
                    z4 = true;
                } else {
                    z4 = true;
                }
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (!z4) {
                    objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                } else {
                    objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                RadinWidgetsKt.SpeedModePill(speedModeFromId, zAreEqual, (Function1) objRememberedValue5, null, composerStartRestartGroup, 0, 8);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                Modifier.Companion companion3 = Modifier.INSTANCE;
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy8 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion3);
                constructor4 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl16 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl16, measurePolicyMaybeCachedBoxMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance8 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -168728881, "C243@10878L1253,237@10484L1647,270@12259L24,271@12340L11,272@12392L1634,268@12153L1873:ChatScreen.kt#2thlc2");
                RoundedCornerShape circleShape7 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default9 = Color.m5311copywmQWz5c$default(radinExtraColors4.m8903getPillBackground0d7_KjU(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                float fM8124constructorimpl7 = Dp.m8124constructorimpl(2.0f);
                if (radinExtraColors4.isDark()) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
                } else {
                    fM8124constructorimpl = Dp.m8124constructorimpl(3.0f);
                }
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), circleShape7, jM5311copywmQWz5c$default9, 0L, fM8124constructorimpl7, fM8124constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(1700978211, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda70
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0(viewModel, zAreEqual, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 72);
                boolean zChatScreen$lambda$110 = ChatScreen$lambda$18(mutableState2);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -836673578, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda71
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$0$1$1$0(mutableState2);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                AndroidMenu_androidKt.m2152DropdownMenuIlH_yew(zChatScreen$lambda$110, (Function0) objRememberedValue6, null, 0L, null, null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1785274663, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda72
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2(viewModel, zAreEqual, mutableState2, radinExtraColors4, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 1916);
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
                Modifier modifierM1048paddingVpY3zN9 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(2.0f));
                Alignment.Vertical centerVertically6 = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_9 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_9, centerVertically6, composerStartRestartGroup, 54);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode17 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap17 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier17 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN9);
                constructor5 = ComposeUiNode.INSTANCE.getConstructor();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
                if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                    ComposablesKt.invalidApplier();
                }
                composerStartRestartGroup.startReusableNode();
                if (composerStartRestartGroup.getInserting()) {
                    composerStartRestartGroup.createNode(constructor5);
                } else {
                    composerStartRestartGroup.useNode();
                }
                Composer composerM4432constructorimpl17 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl17, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl17, currentCompositionLocalMap17, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl17, Integer.valueOf(iHashCode17), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl17, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl17, modifierMaterializeModifier17, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -496194959, "C308@14566L11,313@14875L27,315@14980L1244,306@14474L1750,356@17403L11,360@17673L30,362@17781L1050,354@17311L1520:ChatScreen.kt#2thlc2");
                RoundedCornerShape circleShape8 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default10 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                Modifier modifierClip5 = ClipKt.clip(BorderKt.m296borderxT4_qwU(RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985829112, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                    mutableState3 = mutableState10;
                    objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda73
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$0$0(mutableState3);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
                } else {
                    mutableState3 = mutableState10;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                state = stateCollectAsStateWithLifecycle3;
                mutableState4 = mutableState3;
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip5, false, null, null, null, (Function0) objRememberedValue7, 15, null), "chat_personality_chip"), circleShape8, jM5311copywmQWz5c$default10, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1476206894, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda74
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$1(zAreEqual, stateCollectAsStateWithLifecycle10, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                    composerStartRestartGroup.startReplaceGroup(-985783010);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4279286145L);
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                    composerStartRestartGroup.startReplaceGroup(-985780078);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "341@16396L11");
                    jColor = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError();
                    composerStartRestartGroup.endReplaceGroup();
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                    composerStartRestartGroup.startReplaceGroup(-985777506);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4294286859L);
                } else {
                    composerStartRestartGroup.startReplaceGroup(-985776034);
                    composerStartRestartGroup.endReplaceGroup();
                    jColor = ColorKt.Color(4279286145L);
                }
                final long j3 = jColor;
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                    remainingHms = "PRO ∞";
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                    remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getSoonestCooldownMs());
                } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                    int activeSlot5 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                    ReferralHashUtil referralHashUtil3 = ReferralHashUtil.INSTANCE;
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2RemainingMs();
                    } else {
                        model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1RemainingMs();
                    }
                    remainingHms = "M" + activeSlot5 + ServerSentEventKt.SPACE + referralHashUtil3.formatRemainingHms(model1RemainingMs);
                } else {
                    int activeSlot6 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Used();
                    } else {
                        model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Used();
                    }
                    if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                        model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Limit();
                    } else {
                        model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Limit();
                    }
                    remainingHms = "M" + activeSlot6 + " • " + model1Used + DomExceptionUtils.SEPARATOR + model1Limit;
                }
                RoundedCornerShape circleShape9 = RoundedCornerShapeKt.getCircleShape();
                long jM5311copywmQWz5c$default11 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                Modifier modifierClip6 = ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j3, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985739573, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda49
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$35$0$1$2$0(mutableState11);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip6, false, null, null, null, (Function0) objRememberedValue8, 15, null), "chat_model_quota_pill"), circleShape9, jM5311copywmQWz5c$default11, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1875922811, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda50
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$3(j3, remainingHms, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
                Alignment center3 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy9 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode18 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap18 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier18 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default3);
                constructor6 = ComposeUiNode.INSTANCE.getConstructor();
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
                Composer composerM4432constructorimpl18 = Updater.m4432constructorimpl(composer2);
                Updater.m4440setimpl(composerM4432constructorimpl18, measurePolicyMaybeCachedBoxMeasurePolicy9, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl18, currentCompositionLocalMap18, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl18, Integer.valueOf(iHashCode18), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl18, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl18, modifierMaterializeModifier18, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance9 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composer2, 130308821, "C:ChatScreen.kt#2thlc2");
                if (!ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).isEmpty()) {
                    z5 = zAreEqual;
                    composer2.startReplaceGroup(130782035);
                    ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                    Modifier modifierM1121widthInVpY3zN4$default4 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                    PaddingValues paddingValuesM1041PaddingValuesYgX7TsA4 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_10 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChanged9 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                    if (i2 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    context = context;
                    state = state;
                    radinExtraColors = radinExtraColors4;
                    zChanged3 = z6 | zChanged9 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                    objRememberedValue9 = composer2.rememberedValue();
                    if (!zChanged3) {
                        Function1 function13 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function13);
                        objRememberedValue9 = function13;
                    } else {
                        Function1 function14 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function14);
                        objRememberedValue9 = function14;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    z7 = false;
                    radinViewModel2 = radinViewModel;
                    z8 = z5;
                    LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default4, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA4, false, horizontalOrVerticalM739spacedBy0680j_10, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                } else {
                    z5 = zAreEqual;
                    composer2.startReplaceGroup(130782035);
                    ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                    Modifier modifierM1121widthInVpY3zN4$default5 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                    PaddingValues paddingValuesM1041PaddingValuesYgX7TsA5 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_11 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                    ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChanged10 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                    if (i2 != 4) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    context = context;
                    state = state;
                    radinExtraColors = radinExtraColors4;
                    zChanged3 = z6 | zChanged10 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                    objRememberedValue9 = composer2.rememberedValue();
                    if (!zChanged3) {
                        Function1 function15 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function15);
                        objRememberedValue9 = function15;
                    } else {
                        Function1 function16 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                            }
                        };
                        z5 = z5;
                        composer2.updateRememberedValue(function16);
                        objRememberedValue9 = function16;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    z7 = false;
                    radinViewModel2 = radinViewModel;
                    z8 = z5;
                    LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default5, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA5, false, horizontalOrVerticalM739spacedBy0680j_11, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                    composer2 = composer2;
                    composer2.endReplaceGroup();
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ChatScreen$lambda$4(stateCollectAsStateWithLifecycle5) != null) {
                    z9 = true;
                } else {
                    z9 = z7;
                }
                AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance3, z9, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1432570384, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda56
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$3(radinViewModel2, stateCollectAsStateWithLifecycle5, z8, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composer2, 54), composer2, 1572870, 30);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                long jM5311copywmQWz5c$default12 = Color.m5311copywmQWz5c$default(radinExtraColors.m8902getComposerBackground0d7_KjU(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
                float fM8124constructorimpl8 = Dp.m8124constructorimpl(3.0f);
                if (radinExtraColors.isDark()) {
                    fM8124constructorimpl2 = Dp.m8124constructorimpl(r11);
                } else {
                    fM8124constructorimpl2 = Dp.m8124constructorimpl(4.0f);
                }
                RoundedCornerShape roundedCornerShape3 = roundedCornerShapeM1377RoundedCornerShape0680j_6;
                z10 = z8;
                radinExtraColors2 = radinExtraColors;
                final Context context5 = context;
                final State state4 = state;
                Composer composer5 = composer2;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(columnScopeInstance3.align(SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null), Alignment.INSTANCE.getCenterHorizontally()))), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(10.0f)), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f))), roundedCornerShape3, jM5311copywmQWz5c$default12, 0L, fM8124constructorimpl8, fM8124constructorimpl2, null, ComposableLambdaKt.rememberComposableLambda(-1260870963, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda57
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4(radinExtraColors2, stateCollectAsStateWithLifecycle7, z10, radinViewModel, mutableState7, stateCollectAsStateWithLifecycle6, mutableState8, context5, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult6, state4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer5, 12607488, 72);
                composerStartRestartGroup = composer5;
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
                if (ChatScreen$lambda$15(mutableState8)) {
                    composerStartRestartGroup.startReplaceGroup(152318742);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "705@36187L27,706@36259L11,707@36299L2775,704@36138L2936");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282007135, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda58
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$36$0(mutableState8);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    i3 = 6;
                    z11 = z10;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue12, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2017246635, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda59
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$37(z11, managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, radinViewModel, mutableState8, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    z11 = z10;
                    i3 = 6;
                    composerStartRestartGroup.startReplaceGroup(155155614);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ChatScreen$lambda$21(mutableState4)) {
                    composerStartRestartGroup.startReplaceGroup(155396856);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "767@39185L421,777@39664L28,778@39737L11,779@39777L4847,776@39615L5009");
                    List<RadinPersonality> listChatScreen$lambda$15 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                    String strChatScreen$lambda$29 = ChatScreen$lambda$27(mutableState12);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282103465, "CC(remember):ChatScreen.kt#9igjgp");
                    zChanged4 = composerStartRestartGroup.changed(listChatScreen$lambda$15) | composerStartRestartGroup.changed(strChatScreen$lambda$29);
                    arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!zChanged4) {
                        if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                            arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        } else {
                            List<RadinPersonality> listChatScreen$lambda$16 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                radinPersonality = (RadinPersonality) obj;
                                if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                if (z12) {
                                    arrayList.add(obj);
                                }
                            }
                            arrayListRememberedValue = arrayList;
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                    } else {
                        if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                            arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        } else {
                            List<RadinPersonality> listChatScreen$lambda$17 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                            arrayList = new ArrayList();
                            while (r0.hasNext()) {
                                radinPersonality = (RadinPersonality) obj;
                                if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                    z12 = true;
                                } else {
                                    z12 = true;
                                }
                                if (z12) {
                                    arrayList.add(obj);
                                }
                            }
                            arrayListRememberedValue = arrayList;
                        }
                        composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                    }
                    final List list3 = (List) arrayListRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282118400, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                        mutableState6 = mutableState4;
                        objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda61
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$39$0(mutableState6);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                    } else {
                        mutableState6 = mutableState4;
                    }
                    Function0 function17 = (Function0) objRememberedValue11;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    long surfaceContainer3 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer();
                    final boolean z18 = z11;
                    final MutableState mutableState15 = mutableState6;
                    Function3 function18 = new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda62
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$40(list3, stateCollectAsStateWithLifecycle10, radinExtraColors2, radinViewModel, z18, mutableState15, mutableState12, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    };
                    radinExtraColors3 = radinExtraColors2;
                    z11 = z18;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8(function17, null, null, 0.0f, false, null, surfaceContainer3, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(206767636, true, function18, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    radinExtraColors3 = radinExtraColors2;
                    composerStartRestartGroup.startReplaceGroup(160661214);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ChatScreen$lambda$24(r14)) {
                    composerStartRestartGroup.startReplaceGroup(160881252);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "875@44767L31,876@44843L11,877@44883L4421,874@44718L4586");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282281699, "CC(remember):ChatScreen.kt#9igjgp");
                    objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                        mutableState5 = mutableState11;
                        objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda63
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return ChatScreenKt.ChatScreen$lambda$41$0(mutableState5);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                    } else {
                        mutableState5 = r14;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final RadinExtraColors radinExtraColors7 = radinExtraColors3;
                    viewModel = radinViewModel;
                    ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue10, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(192517491, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda64
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj2, Object obj3, Object obj4) {
                            return ChatScreenKt.ChatScreen$lambda$42(z11, radinExtraColors7, radinViewModel, stateCollectAsStateWithLifecycle9, mutableState5, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    viewModel = radinViewModel;
                    composerStartRestartGroup.startReplaceGroup(165303774);
                    composerStartRestartGroup.endReplaceGroup();
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                mutableState = mutableState9;
            }
            chatScreenKt$ChatScreen$2$1RememberedValue = new ChatScreenKt$ChatScreen$2$1(lazyListStateRememberLazyListState, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, null);
            composerStartRestartGroup.updateRememberedValue(chatScreenKt$ChatScreen$2$1RememberedValue);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(numValueOf3, numValueOf4, (Function2) chatScreenKt$ChatScreen$2$1RememberedValue, composerStartRestartGroup, 0);
            ActivityResultContracts.PickVisualMedia pickVisualMedia4 = new ActivityResultContracts.PickVisualMedia();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281091941, "CC(remember):ChatScreen.kt#9igjgp");
            i2 = i6 & 14;
            if (i2 != 4) {
                z = true;
            } else {
                z = true;
            }
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda48
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$31$0(viewModel, (Uri) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            managedActivityResultLauncherRememberLauncherForActivityResult = ActivityResultRegistryKt.rememberLauncherForActivityResult(pickVisualMedia4, (Function1) objRememberedValue, composerStartRestartGroup, 0);
            ActivityResultContracts.OpenDocument openDocument4 = new ActivityResultContracts.OpenDocument();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281097541, "CC(remember):ChatScreen.kt#9igjgp");
            if (i2 != 4) {
                z2 = true;
            } else {
                z2 = true;
            }
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (!z2) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            } else {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda60
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$32$0(viewModel, (Uri) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            managedActivityResultLauncherRememberLauncherForActivityResult2 = ActivityResultRegistryKt.rememberLauncherForActivityResult(openDocument4, (Function1) objRememberedValue2, composerStartRestartGroup, 0);
            ActivityResultContracts.StartActivityForResult startActivityForResult4 = new ActivityResultContracts.StartActivityForResult();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281103809, "CC(remember):ChatScreen.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda67
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$33$0(mutableState7, (ActivityResult) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            managedActivityResultLauncherRememberLauncherForActivityResult3 = ActivityResultRegistryKt.rememberLauncherForActivityResult(startActivityForResult4, (Function1) objRememberedValue3, composerStartRestartGroup, 48);
            ActivityResultContracts.RequestPermission requestPermission4 = new ActivityResultContracts.RequestPermission();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 281115926, "CC(remember):ChatScreen.kt#9igjgp");
            zChanged2 = composerStartRestartGroup.changed(zAreEqual) | composerStartRestartGroup.changedInstance(managedActivityResultLauncherRememberLauncherForActivityResult3);
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (!zChanged2) {
                objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            } else {
                objRememberedValue4 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda68
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$34$0(zAreEqual, managedActivityResultLauncherRememberLauncherForActivityResult3, ((Boolean) obj2).booleanValue());
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final ManagedActivityResultLauncher managedActivityResultLauncherRememberLauncherForActivityResult7 = ActivityResultRegistryKt.rememberLauncherForActivityResult(requestPermission4, (Function1) objRememberedValue4, composerStartRestartGroup, 0);
            Modifier modifierM285backgroundbw27NRU$default4 = BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), null, 2, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy10 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode19 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap19 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier19 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM285backgroundbw27NRU$default4);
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
            Composer composerM4432constructorimpl19 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl19, measurePolicyMaybeCachedBoxMeasurePolicy10, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl19, currentCompositionLocalMap19, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl19, Integer.valueOf(iHashCode19), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl19, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl19, modifierMaterializeModifier19, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance10 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1551842620, "C209@9404L26691:ChatScreen.kt#2thlc2");
            wallpaperUri = ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri();
            if (wallpaperUri != null) {
                z3 = true;
            } else {
                z3 = true;
            }
            if (!z3) {
                composerStartRestartGroup.startReplaceGroup(1551057172);
                ComposerKt.sourceInformation(composerStartRestartGroup, "196@8976L216,205@9327L11,202@9205L179");
                SingletonAsyncImageKt.m8607AsyncImagegl8XCv8(ChatScreen$lambda$0(stateCollectAsStateWithLifecycle).getWallpaperUri(), null, SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), null, null, null, ContentScale.INSTANCE.getCrop(), 0.0f, null, 0, false, null, composerStartRestartGroup, 1573296, 0, 4024);
                BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getBackground(), 0.72f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), composerStartRestartGroup, 0);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                composerStartRestartGroup.startReplaceGroup(1551472324);
                composerStartRestartGroup.endReplaceGroup();
            }
            Modifier modifierStatusBarsPadding4 = WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composerStartRestartGroup, 0);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode110 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap110 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier110 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierStatusBarsPadding4);
            constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4432constructorimpl110 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl110, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl110, currentCompositionLocalMap110, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl110, Integer.valueOf(iHashCode110), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl110, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl110, modifierMaterializeModifier110, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1127764300, "C215@9606L4452,299@14166L4679,388@18915L4861,477@23871L1082,477@23823L1130,516@25726L10359,503@25044L11041:ChatScreen.kt#2thlc2");
            Modifier modifierM1048paddingVpY3zN10 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(10.0f));
            Alignment.Vertical centerVertically7 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween4 = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(spaceBetween4, centerVertically7, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode111 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap111 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier111 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN10);
            constructor3 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4432constructorimpl111 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl111, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl111, currentCompositionLocalMap111, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl111, Integer.valueOf(iHashCode111), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl111, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl111, modifierMaterializeModifier111, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 646201500, "C222@9913L251,232@10306L30,229@10182L173,236@10458L3586:ChatScreen.kt#2thlc2");
            ImageVector menu4 = MenuKt.getMenu(Icons.Outlined.INSTANCE);
            if (zAreEqual) {
                str = "منو";
            } else {
                str = "Menu";
            }
            mutableState2 = mutableState;
            RadinWidgetsKt.m8675FloatingCircleButtonV9fs2A(menu4, str, onOpenDrawer, "chat_menu_button", null, 0L, composerStartRestartGroup, ((i6 << 3) & 896) | 3072, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1544874338, "CC(remember):ChatScreen.kt#9igjgp");
            if (i2 != 4) {
                z4 = true;
            } else {
                z4 = true;
            }
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (!z4) {
                objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            } else {
                objRememberedValue5 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda69
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$0$0(viewModel, (SpeedMode) obj2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinWidgetsKt.SpeedModePill(speedModeFromId, zAreEqual, (Function1) objRememberedValue5, null, composerStartRestartGroup, 0, 8);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            Modifier.Companion companion4 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy11 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode112 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap112 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier112 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, companion4);
            constructor4 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4432constructorimpl112 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl112, measurePolicyMaybeCachedBoxMeasurePolicy11, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl112, currentCompositionLocalMap112, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl112, Integer.valueOf(iHashCode112), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl112, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl112, modifierMaterializeModifier112, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance11 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -168728881, "C243@10878L1253,237@10484L1647,270@12259L24,271@12340L11,272@12392L1634,268@12153L1873:ChatScreen.kt#2thlc2");
            RoundedCornerShape circleShape10 = RoundedCornerShapeKt.getCircleShape();
            long jM5311copywmQWz5c$default13 = Color.m5311copywmQWz5c$default(radinExtraColors4.m8903getPillBackground0d7_KjU(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
            float fM8124constructorimpl9 = Dp.m8124constructorimpl(2.0f);
            if (radinExtraColors4.isDark()) {
                fM8124constructorimpl = Dp.m8124constructorimpl(0.0f);
            } else {
                fM8124constructorimpl = Dp.m8124constructorimpl(3.0f);
            }
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), circleShape10, jM5311copywmQWz5c$default13, 0L, fM8124constructorimpl9, fM8124constructorimpl, null, ComposableLambdaKt.rememberComposableLambda(1700978211, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda70
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0(viewModel, zAreEqual, mutableState2, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12607488, 72);
            boolean zChatScreen$lambda$111 = ChatScreen$lambda$18(mutableState2);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -836673578, "CC(remember):ChatScreen.kt#9igjgp");
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue6 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda71
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$1$0(mutableState2);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            AndroidMenu_androidKt.m2152DropdownMenuIlH_yew(zChatScreen$lambda$111, (Function0) objRememberedValue6, null, 0L, null, null, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1785274663, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda72
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2(viewModel, zAreEqual, mutableState2, radinExtraColors4, stateCollectAsStateWithLifecycle2, stateCollectAsStateWithLifecycle3, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 48, 48, 1916);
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
            Modifier modifierM1048paddingVpY3zN11 = PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(14.0f), Dp.m8124constructorimpl(2.0f));
            Alignment.Vertical centerVertically8 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_12 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_12, centerVertically8, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode113 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap113 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier113 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM1048paddingVpY3zN11);
            constructor5 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composerStartRestartGroup.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composerStartRestartGroup.startReusableNode();
            if (composerStartRestartGroup.getInserting()) {
                composerStartRestartGroup.createNode(constructor5);
            } else {
                composerStartRestartGroup.useNode();
            }
            Composer composerM4432constructorimpl113 = Updater.m4432constructorimpl(composerStartRestartGroup);
            Updater.m4440setimpl(composerM4432constructorimpl113, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl113, currentCompositionLocalMap113, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl113, Integer.valueOf(iHashCode113), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl113, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl113, modifierMaterializeModifier113, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -496194959, "C308@14566L11,313@14875L27,315@14980L1244,306@14474L1750,356@17403L11,360@17673L30,362@17781L1050,354@17311L1520:ChatScreen.kt#2thlc2");
            RoundedCornerShape circleShape11 = RoundedCornerShapeKt.getCircleShape();
            long jM5311copywmQWz5c$default14 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
            Modifier modifierClip7 = ClipKt.clip(BorderKt.m296borderxT4_qwU(RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8904getSubtleBorder0d7_KjU(), 0.65f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985829112, "CC(remember):ChatScreen.kt#9igjgp");
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState10;
                objRememberedValue7 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda73
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$0$0(mutableState3);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue7);
            } else {
                mutableState3 = mutableState10;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            state = stateCollectAsStateWithLifecycle3;
            mutableState4 = mutableState3;
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip7, false, null, null, null, (Function0) objRememberedValue7, 15, null), "chat_personality_chip"), circleShape11, jM5311copywmQWz5c$default14, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1476206894, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda74
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$1$1(zAreEqual, stateCollectAsStateWithLifecycle10, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                composerStartRestartGroup.startReplaceGroup(-985783010);
                composerStartRestartGroup.endReplaceGroup();
                jColor = ColorKt.Color(4279286145L);
            } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                composerStartRestartGroup.startReplaceGroup(-985780078);
                ComposerKt.sourceInformation(composerStartRestartGroup, "341@16396L11");
                jColor = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError();
                composerStartRestartGroup.endReplaceGroup();
            } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                composerStartRestartGroup.startReplaceGroup(-985777506);
                composerStartRestartGroup.endReplaceGroup();
                jColor = ColorKt.Color(4294286859L);
            } else {
                composerStartRestartGroup.startReplaceGroup(-985776034);
                composerStartRestartGroup.endReplaceGroup();
                jColor = ColorKt.Color(4279286145L);
            }
            final long j4 = jColor;
            if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).isUnlimited()) {
                remainingHms = "PRO ∞";
            } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getBothInCooldown()) {
                remainingHms = ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getSoonestCooldownMs());
            } else if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveStatus() == ModelSlotStatus.COOLDOWN) {
                int activeSlot7 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                ReferralHashUtil referralHashUtil4 = ReferralHashUtil.INSTANCE;
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                    model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2RemainingMs();
                } else {
                    model1RemainingMs = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1RemainingMs();
                }
                remainingHms = "M" + activeSlot7 + ServerSentEventKt.SPACE + referralHashUtil4.formatRemainingHms(model1RemainingMs);
            } else {
                int activeSlot8 = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot();
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                    model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Used();
                } else {
                    model1Used = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Used();
                }
                if (ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getActiveSlot() == 2) {
                    model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel2Limit();
                } else {
                    model1Limit = ChatScreen$lambda$8(stateCollectAsStateWithLifecycle9).getModel1Limit();
                }
                remainingHms = "M" + activeSlot8 + " • " + model1Used + DomExceptionUtils.SEPARATOR + model1Limit;
            }
            RoundedCornerShape circleShape12 = RoundedCornerShapeKt.getCircleShape();
            long jM5311copywmQWz5c$default15 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerLow(), radinExtraColors4.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
            Modifier modifierClip8 = ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j4, 0.55f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -985739573, "CC(remember):ChatScreen.kt#9igjgp");
            objRememberedValue8 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue8 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda49
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$1$2$0(mutableState11);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip8, false, null, null, null, (Function0) objRememberedValue8, 15, null), "chat_model_quota_pill"), circleShape12, jM5311copywmQWz5c$default15, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1875922811, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda50
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$1$3(j4, remainingHms, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            composer2 = composerStartRestartGroup;
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(ColumnScope.weight$default(columnScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), 0.0f, 1, null);
            Alignment center4 = Alignment.INSTANCE.getCenter();
            ComposerKt.sourceInformationMarkerStart(composer2, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy12 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode114 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap114 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier114 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default4);
            constructor6 = ComposeUiNode.INSTANCE.getConstructor();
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
            Composer composerM4432constructorimpl114 = Updater.m4432constructorimpl(composer2);
            Updater.m4440setimpl(composerM4432constructorimpl114, measurePolicyMaybeCachedBoxMeasurePolicy12, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl114, currentCompositionLocalMap114, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl114, Integer.valueOf(iHashCode114), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl114, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl114, modifierMaterializeModifier114, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer2, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance12 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer2, 130308821, "C:ChatScreen.kt#2thlc2");
            if (!ChatScreen$lambda$1(stateCollectAsStateWithLifecycle2).isEmpty()) {
                z5 = zAreEqual;
                composer2.startReplaceGroup(130782035);
                ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                Modifier modifierM1121widthInVpY3zN4$default6 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                PaddingValues paddingValuesM1041PaddingValuesYgX7TsA6 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_13 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                boolean zChanged11 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                if (i2 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                context = context;
                state = state;
                radinExtraColors = radinExtraColors4;
                zChanged3 = z6 | zChanged11 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                objRememberedValue9 = composer2.rememberedValue();
                if (!zChanged3) {
                    Function1 function19 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                        }
                    };
                    z5 = z5;
                    composer2.updateRememberedValue(function19);
                    objRememberedValue9 = function19;
                } else {
                    Function1 function110 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                        }
                    };
                    z5 = z5;
                    composer2.updateRememberedValue(function110);
                    objRememberedValue9 = function110;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z7 = false;
                radinViewModel2 = radinViewModel;
                z8 = z5;
                LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default6, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA6, false, horizontalOrVerticalM739spacedBy0680j_13, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                composer2 = composer2;
                composer2.endReplaceGroup();
            } else {
                z5 = zAreEqual;
                composer2.startReplaceGroup(130782035);
                ComposerKt.sourceInformation(composer2, "410@19988L3756,403@19603L4141");
                Modifier modifierM1121widthInVpY3zN4$default7 = SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null);
                PaddingValues paddingValuesM1041PaddingValuesYgX7TsA7 = PaddingKt.m1041PaddingValuesYgX7TsA(Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_14 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(18.0f));
                ComposerKt.sourceInformationMarkerStart(composer2, -272863954, "CC(remember):ChatScreen.kt#9igjgp");
                boolean zChanged12 = composer2.changed(stateCollectAsStateWithLifecycle2) | composer2.changed(z5);
                if (i2 != 4) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                context = context;
                state = state;
                radinExtraColors = radinExtraColors4;
                zChanged3 = z6 | zChanged12 | composer2.changed(stateCollectAsStateWithLifecycle8) | composer2.changedInstance(context) | composer2.changed(stateCollectAsStateWithLifecycle) | composer2.changed(state) | composer2.changed(stateCollectAsStateWithLifecycle4) | composer2.changed(speedModeFromId.ordinal()) | composer2.changedInstance(radinExtraColors);
                objRememberedValue9 = composer2.rememberedValue();
                if (!zChanged3) {
                    Function1 function111 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                        }
                    };
                    z5 = z5;
                    composer2.updateRememberedValue(function111);
                    objRememberedValue9 = function111;
                } else {
                    Function1 function112 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda54
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj2) {
                            return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0(stateCollectAsStateWithLifecycle2, z5, radinViewModel, context, stateCollectAsStateWithLifecycle8, stateCollectAsStateWithLifecycle, state, speedModeFromId, radinExtraColors, stateCollectAsStateWithLifecycle4, (LazyListScope) obj2);
                        }
                    };
                    z5 = z5;
                    composer2.updateRememberedValue(function112);
                    objRememberedValue9 = function112;
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                z7 = false;
                radinViewModel2 = radinViewModel;
                z8 = z5;
                LazyDslKt.LazyColumn(modifierM1121widthInVpY3zN4$default7, lazyListStateRememberLazyListState, paddingValuesM1041PaddingValuesYgX7TsA7, false, horizontalOrVerticalM739spacedBy0680j_14, null, null, false, null, (Function1) objRememberedValue9, composer2, 24966, 488);
                composer2 = composer2;
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            if (ChatScreen$lambda$4(stateCollectAsStateWithLifecycle5) != null) {
                z9 = true;
            } else {
                z9 = z7;
            }
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance4, z9, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-1432570384, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda56
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$3(radinViewModel2, stateCollectAsStateWithLifecycle5, z8, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer2, 54), composer2, 1572870, 30);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
            long jM5311copywmQWz5c$default16 = Color.m5311copywmQWz5c$default(radinExtraColors.m8902getComposerBackground0d7_KjU(), radinExtraColors.getPanelAlpha(), 0.0f, 0.0f, 0.0f, 14, null);
            float fM8124constructorimpl10 = Dp.m8124constructorimpl(3.0f);
            if (radinExtraColors.isDark()) {
                fM8124constructorimpl2 = Dp.m8124constructorimpl(r11);
            } else {
                fM8124constructorimpl2 = Dp.m8124constructorimpl(4.0f);
            }
            RoundedCornerShape roundedCornerShape4 = roundedCornerShapeM1377RoundedCornerShape0680j_7;
            z10 = z8;
            radinExtraColors2 = radinExtraColors;
            final Context context6 = context;
            final State state5 = state;
            Composer composer6 = composer2;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(columnScopeInstance4.align(SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(760.0f), 1, null), Alignment.INSTANCE.getCenterHorizontally()))), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(10.0f)), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.85f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f))), roundedCornerShape4, jM5311copywmQWz5c$default16, 0L, fM8124constructorimpl10, fM8124constructorimpl2, null, ComposableLambdaKt.rememberComposableLambda(-1260870963, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda57
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4(radinExtraColors2, stateCollectAsStateWithLifecycle7, z10, radinViewModel, mutableState7, stateCollectAsStateWithLifecycle6, mutableState8, context6, managedActivityResultLauncherRememberLauncherForActivityResult3, managedActivityResultLauncherRememberLauncherForActivityResult7, state5, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer6, 12607488, 72);
            composerStartRestartGroup = composer6;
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
            if (ChatScreen$lambda$15(mutableState8)) {
                composerStartRestartGroup.startReplaceGroup(152318742);
                ComposerKt.sourceInformation(composerStartRestartGroup, "705@36187L27,706@36259L11,707@36299L2775,704@36138L2936");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282007135, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue12 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue12 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue12 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda58
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$36$0(mutableState8);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue12);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                i3 = 6;
                z11 = z10;
                ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue12, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(2017246635, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda59
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$37(z11, managedActivityResultLauncherRememberLauncherForActivityResult, managedActivityResultLauncherRememberLauncherForActivityResult2, radinViewModel, mutableState8, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                z11 = z10;
                i3 = 6;
                composerStartRestartGroup.startReplaceGroup(155155614);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ChatScreen$lambda$21(mutableState4)) {
                composerStartRestartGroup.startReplaceGroup(155396856);
                ComposerKt.sourceInformation(composerStartRestartGroup, "767@39185L421,777@39664L28,778@39737L11,779@39777L4847,776@39615L5009");
                List<RadinPersonality> listChatScreen$lambda$18 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                String strChatScreen$lambda$210 = ChatScreen$lambda$27(mutableState12);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282103465, "CC(remember):ChatScreen.kt#9igjgp");
                zChanged4 = composerStartRestartGroup.changed(listChatScreen$lambda$18) | composerStartRestartGroup.changed(strChatScreen$lambda$210);
                arrayListRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!zChanged4) {
                    if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                        arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                    } else {
                        List<RadinPersonality> listChatScreen$lambda$19 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                            radinPersonality = (RadinPersonality) obj;
                            if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            if (z12) {
                                arrayList.add(obj);
                            }
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                } else {
                    if (StringsKt.isBlank(ChatScreen$lambda$27(mutableState12))) {
                        arrayListRememberedValue = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                    } else {
                        List<RadinPersonality> listChatScreen$lambda$110 = ChatScreen$lambda$10(stateCollectAsStateWithLifecycle11);
                        arrayList = new ArrayList();
                        while (r0.hasNext()) {
                            radinPersonality = (RadinPersonality) obj;
                            if (StringsKt.contains((CharSequence) radinPersonality.getName(), (CharSequence) ChatScreen$lambda$27(mutableState12), true)) {
                                z12 = true;
                            } else {
                                z12 = true;
                            }
                            if (z12) {
                                arrayList.add(obj);
                            }
                        }
                        arrayListRememberedValue = arrayList;
                    }
                    composerStartRestartGroup.updateRememberedValue(arrayListRememberedValue);
                }
                final List list4 = (List) arrayListRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282118400, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue11 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState4;
                    objRememberedValue11 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda61
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$39$0(mutableState6);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue11);
                } else {
                    mutableState6 = mutableState4;
                }
                Function0 function113 = (Function0) objRememberedValue11;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                long surfaceContainer4 = MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer();
                final boolean z19 = z11;
                final MutableState mutableState16 = mutableState6;
                Function3 function114 = new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda62
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$40(list4, stateCollectAsStateWithLifecycle10, radinExtraColors2, radinViewModel, z19, mutableState16, mutableState12, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                };
                radinExtraColors3 = radinExtraColors2;
                z11 = z19;
                ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8(function113, null, null, 0.0f, false, null, surfaceContainer4, 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(206767636, true, function114, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                radinExtraColors3 = radinExtraColors2;
                composerStartRestartGroup.startReplaceGroup(160661214);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ChatScreen$lambda$24(r14)) {
                composerStartRestartGroup.startReplaceGroup(160881252);
                ComposerKt.sourceInformation(composerStartRestartGroup, "875@44767L31,876@44843L11,877@44883L4421,874@44718L4586");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 282281699, "CC(remember):ChatScreen.kt#9igjgp");
                objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue10 == Composer.INSTANCE.getEmpty()) {
                    mutableState5 = mutableState11;
                    objRememberedValue10 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda63
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.ChatScreen$lambda$41$0(mutableState5);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue10);
                } else {
                    mutableState5 = r14;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final RadinExtraColors radinExtraColors8 = radinExtraColors3;
                viewModel = radinViewModel;
                ModalBottomSheetKt.m2694ModalBottomSheetYbuCTN8((Function0) objRememberedValue10, null, null, 0.0f, false, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, i3).getSurfaceContainer(), 0L, 0.0f, 0L, null, null, null, ComposableLambdaKt.rememberComposableLambda(192517491, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda64
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj2, Object obj3, Object obj4) {
                        return ChatScreenKt.ChatScreen$lambda$42(z11, radinExtraColors8, radinViewModel, stateCollectAsStateWithLifecycle9, mutableState5, (ColumnScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 6, 3072, 8126);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                viewModel = radinViewModel;
                composerStartRestartGroup.startReplaceGroup(165303774);
                composerStartRestartGroup.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda65
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$43(viewModel, onOpenDrawer, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    private static final String ChatScreen$lambda$12(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final boolean ChatScreen$lambda$15(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ChatScreen$lambda$16(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ChatScreen$lambda$18(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ChatScreen$lambda$19(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ChatScreen$lambda$21(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ChatScreen$lambda$22(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final boolean ChatScreen$lambda$24(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void ChatScreen$lambda$25(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String ChatScreen$lambda$27(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$31$0(RadinViewModel radinViewModel, Uri uri) {
        if (uri != null) {
            radinViewModel.attachFile(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$32$0(RadinViewModel radinViewModel, Uri uri) {
        if (uri != null) {
            radinViewModel.attachFile(uri);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$33$0(MutableState mutableState, ActivityResult result) {
        ArrayList<String> stringArrayListExtra;
        Intrinsics.checkNotNullParameter(result, "result");
        Intent data = result.getData();
        String str = (data == null || (stringArrayListExtra = data.getStringArrayListExtra("android.speech.extra.RESULTS")) == null) ? null : (String) CollectionsKt.firstOrNull((List) stringArrayListExtra);
        String str2 = str;
        if (str2 != null && !StringsKt.isBlank(str2)) {
            if (!StringsKt.isBlank(ChatScreen$lambda$12(mutableState))) {
                str = ChatScreen$lambda$12(mutableState) + ServerSentEventKt.SPACE + str;
            }
            mutableState.setValue(str);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$34$0(boolean z, ManagedActivityResultLauncher managedActivityResultLauncher, boolean z2) {
        if (z2) {
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", z ? "fa-IR" : "en-US");
            try {
                Result.Companion companion = Result.INSTANCE;
                managedActivityResultLauncher.launch(intent);
                Result.m9345constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                Result.m9345constructorimpl(ResultKt.createFailure(th));
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$0$0(RadinViewModel radinViewModel, SpeedMode it) {
        Intrinsics.checkNotNullParameter(it, "it");
        radinViewModel.setSpeedMode(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$0(final RadinViewModel radinViewModel, final boolean z, final MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C244@10904L1205:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1700978211, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:244)");
            }
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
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
            ComposerKt.sourceInformationMarkerStart(composer, 866043187, "C246@11040L28,248@11180L345,245@10986L539,256@11608L23,258@11748L335,255@11554L529:ChatScreen.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer, -941893789, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda25
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "chat_new_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-157075419, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda26
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0$0$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572912, 60);
            ComposerKt.sourceInformationMarkerStart(composer, -941875618, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda27
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0$0$2$0(mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "chat_overflow_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-24082916, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda28
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$0$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 1572918, 60);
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
    public static final Unit ChatScreen$lambda$35$0$0$1$0$0$0$0(RadinViewModel radinViewModel) {
        RadinViewModel.startNewChat$default(radinViewModel, null, 1, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$0$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C249@11214L281:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-157075419, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:249)");
            }
            IconKt.m2604Iconww6aTOc(EditNoteKt.getEditNote(Icons.Outlined.INSTANCE), z ? "گفتگوی جدید" : "New Chat", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), 0L, composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$0$0$2$0(MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$0$0$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C259@11782L271:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-24082916, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:259)");
            }
            IconKt.m2604Iconww6aTOc(MoreVertKt.getMoreVert(Icons.Outlined.INSTANCE), z ? "بیشتر" : "More", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), 0L, composer, 384, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$1$0(MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2(final RadinViewModel radinViewModel, final boolean z, final MutableState mutableState, final RadinExtraColors radinExtraColors, State state, State state2, ColumnScope DropdownMenu, Composer composer, int i) {
        boolean z2;
        Intrinsics.checkNotNullParameter(DropdownMenu, "$this$DropdownMenu");
        ComposerKt.sourceInformation(composer, "C274@12471L70,276@12709L68,275@12585L84,273@12418L386,279@12882L61,281@13088L68,278@12829L354,284@13261L51,286@13456L68,283@13208L343,289@13629L54,292@13917L60,288@13576L428:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1785274663, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:273)");
            }
            ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(666253993, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda75
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$0(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1956989827, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda76
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$1$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda, (Function0) objRememberedValue, null, ComposableLambdaKt.rememberComposableLambda(1118342892, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda78
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$2(radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), null, false, null, null, null, composer, 3078, 500);
            ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-365769568, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda79
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1956977699, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda80
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$4$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda2, (Function0) objRememberedValue2, null, ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$299965475$app(), null, false, null, null, null, composer, 3078, 500);
            ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-504554975, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda81
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$5(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1956965923, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda82
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$6$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda3, (Function0) objRememberedValue3, null, ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$161180068$app(), null, false, null, null, null, composer, 3078, 500);
            List<MessageEntity> listChatScreen$lambda$1 = ChatScreen$lambda$1(state);
            if (!(listChatScreen$lambda$1 instanceof Collection) || !listChatScreen$lambda$1.isEmpty()) {
                Iterator<T> it = listChatScreen$lambda$1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (Intrinsics.areEqual(((MessageEntity) it.next()).getRole(), "user")) {
                            if (!ChatScreen$lambda$2(state2)) {
                                z2 = true;
                                break;
                            }
                        }
                    }
                    z2 = false;
                    break;
                }
            }
            z2 = false;
            break;
            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-643340382, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda83
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$8(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1956951179, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(radinViewModel);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda84
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$0$1$2$9$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AndroidMenu_androidKt.DropdownMenuItem(composableLambdaRememberComposableLambda4, (Function0) objRememberedValue4, null, ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$22394661$app(), null, z2, null, null, null, composer, 3078, 468);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$0(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C274@12473L66:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(666253993, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:274)");
            }
            TextKt.m3156TextNvy7gAk(z ? "استودیوی RADIN CREATE" : "RADIN CREATE Studio", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$2(RadinExtraColors radinExtraColors, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C275@12587L80:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1118342892, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:275)");
            }
            IconKt.m2604Iconww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), (String) null, (Modifier) null, radinExtraColors.m8900getAccent0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$1$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.CREATE_HUB, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C279@12884L57:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-365769568, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:279)");
            }
            TextKt.m3156TextNvy7gAk(z ? "مکالمه صوتی زنده" : "Live Voice Chat", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$4$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.VOICE_LIVE, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$5(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C284@13263L47:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-504554975, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:284)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجوی وب" : "Web Research", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$6$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.WEB_SEARCH, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$8(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C289@13631L50:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-643340382, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:289)");
            }
            TextKt.m3156TextNvy7gAk(z ? "پاسخ مجدد" : "Regenerate Last", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$0$1$2$9$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$19(mutableState, false);
        radinViewModel.regenerateLastResponse();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$1$0$0(MutableState mutableState) {
        ChatScreen$lambda$22(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$1$1(boolean z, State state, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C316@15002L1204:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1476206894, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:316)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f), Dp.m8124constructorimpl(6.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 262497233, "C321@15292L64,324@15536L10,325@15646L11,322@15381L477,333@16068L11,330@15883L301:ChatScreen.kt#2thlc2");
            PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(ChatScreen$lambda$9(state), Dp.m8124constructorimpl(28.0f), null, composer, RadinPersonality.$stable | 48, 4);
            RadinPersonality radinPersonalityChatScreen$lambda$9 = ChatScreen$lambda$9(state);
            TextKt.m3156TextNvy7gAk(z ? radinPersonalityChatScreen$lambda$9.getNameFa() : radinPersonalityChatScreen$lambda$9.getName(), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), 0L, 0L, FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 24960, 110584);
            IconKt.m2604Iconww6aTOc(KeyboardArrowDownKt.getKeyboardArrowDown(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 432, 0);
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
    public static final Unit ChatScreen$lambda$35$0$1$2$0(MutableState mutableState) {
        ChatScreen$lambda$25(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$1$3(long j, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C363@17803L1010:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1875922811, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:363)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1470912460, "C368@18095L234,376@18457L10,380@18701L11,374@18354L437:ChatScreen.kt#2thlc2");
            BoxKt.Box(BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f)), RoundedCornerShapeKt.getCircleShape()), j, null, 2, null), composer, 0);
            TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, FontWeight.INSTANCE.getSemiBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null), composer, 0, 24576, 114682);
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
    public static final Unit ChatScreen$lambda$35$0$2$0$0(RadinViewModel radinViewModel, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        radinViewModel.sendMessage(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$2$1$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.CREATE_HUB, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$2$2$0(RadinViewModel radinViewModel) {
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.VOICE_LIVE, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$2$3$0(State state, final boolean z, final RadinViewModel radinViewModel, final Context context, final State state2, final State state3, State state4, final SpeedMode speedMode, final RadinExtraColors radinExtraColors, final State state5, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final List<MessageEntity> listChatScreen$lambda$1 = ChatScreen$lambda$1(state);
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda12
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0$0((MessageEntity) obj);
            }
        };
        final ChatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$1 chatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(MessageEntity messageEntity) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((MessageEntity) obj);
            }
        };
        LazyColumn.items(listChatScreen$lambda$1.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(listChatScreen$lambda$1.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return chatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$1.invoke(listChatScreen$lambda$1.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$35$0$2$3$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                Composer composer2;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = (composer.changed(lazyItemScope) ? 4 : 2) | i2;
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
                final MessageEntity messageEntity = (MessageEntity) listChatScreen$lambda$1.get(i);
                composer.startReplaceGroup(1984947122);
                ComposerKt.sourceInformation(composer, "CN(msg):ChatScreen.kt#2thlc2");
                if (Intrinsics.areEqual(messageEntity.getRole(), "user")) {
                    composer.startReplaceGroup(1984938224);
                    ComposerKt.sourceInformation(composer, "416@20306L38,413@20142L237");
                    boolean z2 = z;
                    ComposerKt.sourceInformationMarkerStart(composer, 895320331, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(messageEntity);
                    Object objRememberedValue = composer.rememberedValue();
                    if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        final RadinViewModel radinViewModel2 = radinViewModel;
                        objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$1$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                radinViewModel2.startEditingMessage(messageEntity);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ChatScreenKt.UserMessageBubble(messageEntity, z2, (Function0) objRememberedValue, composer, MessageEntity.$stable);
                    composer.endReplaceGroup();
                    composer2 = composer;
                } else {
                    composer.startReplaceGroup(1985265212);
                    ComposerKt.sourceInformation(composer, "423@20678L38,424@20764L51,425@20863L251,429@21161L36,430@21247L37,431@21337L38,419@20449L961");
                    boolean z3 = z;
                    boolean zChatScreen$lambda$7 = ChatScreenKt.ChatScreen$lambda$7(state2);
                    ComposerKt.sourceInformationMarkerStart(composer, 895332235, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance2 = composer.changedInstance(context) | composer.changedInstance(messageEntity);
                    Object objRememberedValue2 = composer.rememberedValue();
                    if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        final Context context2 = context;
                        objRememberedValue2 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$2$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MarkdownRendererKt.copyToClipboard$default(context2, messageEntity.getText(), null, 4, null);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue2);
                    }
                    Function0 function0 = (Function0) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 895335000, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance3 = composer.changedInstance(context) | composer.changedInstance(messageEntity);
                    Object objRememberedValue3 = composer.rememberedValue();
                    if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        final Context context3 = context;
                        objRememberedValue3 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$3$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                MediaStorageHelper.shareText$default(MediaStorageHelper.INSTANCE, context3, messageEntity.getText(), null, 4, null);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue3);
                    }
                    Function0 function2 = (Function0) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 895338368, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChanged = composer.changed(state2) | composer.changedInstance(radinViewModel) | composer.changedInstance(messageEntity) | composer.changed(state3);
                    Object objRememberedValue4 = composer.rememberedValue();
                    if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        final RadinViewModel radinViewModel3 = radinViewModel;
                        final State state6 = state2;
                        final State state7 = state3;
                        objRememberedValue4 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$4$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                boolean zChatScreen$lambda$8 = ChatScreenKt.ChatScreen$lambda$7(state6);
                                RadinViewModel radinViewModel4 = radinViewModel3;
                                if (!zChatScreen$lambda$8) {
                                    TtsController.speak$default(radinViewModel4.getTts(), messageEntity.getText(), ChatScreenKt.ChatScreen$lambda$0(state7).getLanguage(), ChatScreenKt.ChatScreen$lambda$0(state7).getVoiceRate(), ChatScreenKt.ChatScreen$lambda$0(state7).getVoicePitch(), null, null, 48, null);
                                } else {
                                    radinViewModel4.getTts().stop();
                                }
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue4);
                    }
                    Function0 function3 = (Function0) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 895347689, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance4 = composer.changedInstance(radinViewModel) | composer.changedInstance(messageEntity);
                    Object objRememberedValue5 = composer.rememberedValue();
                    if (zChangedInstance4 || objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        final RadinViewModel radinViewModel4 = radinViewModel;
                        objRememberedValue5 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$5$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                radinViewModel4.toggleReaction(messageEntity, 1);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue5);
                    }
                    Function0 function4 = (Function0) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 895350442, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance5 = composer.changedInstance(radinViewModel) | composer.changedInstance(messageEntity);
                    Object objRememberedValue6 = composer.rememberedValue();
                    if (zChangedInstance5 || objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        final RadinViewModel radinViewModel5 = radinViewModel;
                        objRememberedValue6 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$6$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                radinViewModel5.toggleReaction(messageEntity, -1);
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue6);
                    }
                    Function0 function5 = (Function0) objRememberedValue6;
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    ComposerKt.sourceInformationMarkerStart(composer, 895353323, "CC(remember):ChatScreen.kt#9igjgp");
                    boolean zChangedInstance6 = composer.changedInstance(radinViewModel);
                    Object objRememberedValue7 = composer.rememberedValue();
                    if (zChangedInstance6 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        final RadinViewModel radinViewModel6 = radinViewModel;
                        objRememberedValue7 = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$3$1$3$4$1$2$7$1
                            @Override // kotlin.jvm.functions.Function0
                            public /* bridge */ /* synthetic */ Unit invoke() {
                                invoke2();
                                return Unit.INSTANCE;
                            }

                            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                            public final void invoke2() {
                                radinViewModel6.regenerateLastResponse();
                            }
                        };
                        composer.updateRememberedValue(objRememberedValue7);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composer);
                    composer2 = composer;
                    ChatScreenKt.AssistantMessageBlock(messageEntity, z3, zChatScreen$lambda$7, function0, function2, function3, function4, function5, (Function0) objRememberedValue7, composer2, MessageEntity.$stable);
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        if (ChatScreen$lambda$2(state4)) {
            LazyListScope.item$default(LazyColumn, "streaming_bubble", null, ComposableLambdaKt.composableLambdaInstance(-1250107986, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$2$3$0$2(speedMode, z, radinExtraColors, state5, state3, (LazyItemScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }), 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Object ChatScreen$lambda$35$0$2$3$0$0(MessageEntity it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$2$3$0$2(SpeedMode speedMode, boolean z, RadinExtraColors radinExtraColors, State state, State state2, LazyItemScope item, Composer composer, int i) {
        String assistantName;
        Intrinsics.checkNotNullParameter(item, "$this$item");
        ComposerKt.sourceInformation(composer, "C438@21605L2061:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1250107986, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:438)");
            }
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -438306322, "C442@21843L1602:ChatScreen.kt#2thlc2");
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, centerVertically, composer, 54);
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
            Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -71069060, "C446@22108L43,455@22827L10,447@22192L766:ChatScreen.kt#2thlc2");
            RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(Dp.m8124constructorimpl(24.0f), true, null, composer, 54, 4);
            if (StringsKt.isBlank(ChatScreen$lambda$3(state))) {
                if (speedMode == SpeedMode.DEEP) {
                    assistantName = z ? "در حال تفکر عمیق..." : "Thinking deeply...";
                } else {
                    assistantName = z ? "در حال تولید پاسخ..." : "Generating...";
                }
            } else {
                assistantName = ChatScreen$lambda$0(state2).getAssistantName();
            }
            TextKt.m3156TextNvy7gAk(assistantName, null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 0, 131066);
            if (StringsKt.isBlank(ChatScreen$lambda$3(state))) {
                composer.startReplaceGroup(-70142037);
                ComposerKt.sourceInformation(composer, "459@23074L291");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), radinExtraColors.m8900getAccent0d7_KjU(), Dp.m8124constructorimpl(2.0f), 0L, 0, 0.0f, composer, 390, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-69820722);
                composer.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            if (!StringsKt.isBlank(ChatScreen$lambda$3(state))) {
                composer.startReplaceGroup(-436700492);
                ComposerKt.sourceInformation(composer, "467@23556L38");
                MarkdownRendererKt.MarkdownText(ChatScreen$lambda$3(state), null, composer, 0, 2);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-436587094);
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
    public static final Unit ChatScreen$lambda$35$0$3$0(final RadinViewModel radinViewModel, State state, final boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C485@24225L696:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(851414901, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:485)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(8.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, -1436871201, "C491@24552L10,492@24624L11,489@24440L288,495@24774L30,495@24806L93,495@24753L146:ChatScreen.kt#2thlc2");
            String strChatScreen$lambda$4 = ChatScreen$lambda$4(state);
            if (strChatScreen$lambda$4 == null) {
                strChatScreen$lambda$4 = "";
            }
            TextKt.m3156TextNvy7gAk(strChatScreen$lambda$4, RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131064);
            ComposerKt.sourceInformationMarkerStart(composer, -46340425, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda29
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$3$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-454504234, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda30
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$3$0$0$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 510);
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
    public static final Unit ChatScreen$lambda$35$0$3$0$0$0$0(RadinViewModel radinViewModel) {
        radinViewModel.clearChatError();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$3$0$0$1(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C496@24836L37:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-454504234, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:496)");
            }
            TextKt.m3156TextNvy7gAk(z ? "بستن" : "Dismiss", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4(final RadinExtraColors radinExtraColors, State state, final boolean z, final RadinViewModel radinViewModel, final MutableState mutableState, State state2, final MutableState mutableState2, final Context context, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, final State state3, Composer composer, int i) {
        int i2;
        Object obj;
        int i3;
        long onSurface;
        ComposerKt.sourceInformation(composer, "C517@25744L10327:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1260870963, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:517)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1351877280, "C519@25930L1322,519@25877L1375,583@29456L10,584@29533L11,582@29386L18,592@29945L513,580@29287L1194,604@30503L5550:ChatScreen.kt#2thlc2");
            AnimatedVisibilityKt.AnimatedVisibility(columnScopeInstance, ChatScreen$lambda$6(state) != null, (Modifier) null, (EnterTransition) null, (ExitTransition) null, (String) null, ComposableLambdaKt.rememberComposableLambda(-720050149, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda31
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4$0$0(radinExtraColors, z, radinViewModel, mutableState, (AnimatedVisibilityScope) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer, 54), composer, 1572870, 30);
            Composer composer2 = composer;
            final PendingAttachment pendingAttachmentChatScreen$lambda$5 = ChatScreen$lambda$5(state2);
            if (pendingAttachmentChatScreen$lambda$5 != null) {
                composer2.startReplaceGroup(1353065106);
                ComposerKt.sourceInformation(composer2, "*549@27491L11,551@27623L1620,547@27369L1874");
                i2 = 6;
                SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1051paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(8.0f), 7, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f)), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1360156819, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda32
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$1$0(pendingAttachmentChatScreen$lambda$5, radinExtraColors, radinViewModel, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer, 12582918, 120);
                composer2 = composer;
                Unit unit = Unit.INSTANCE;
                composer2.endReplaceGroup();
                Unit unit2 = Unit.INSTANCE;
            } else {
                composer2.startReplaceGroup(1353065105);
                composer2.endReplaceGroup();
                i2 = 6;
            }
            String strChatScreen$lambda$12 = ChatScreen$lambda$12(mutableState);
            TextStyle textStyleM7585copyp1EtxEg$default = TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, i2).getBodyLarge(), MaterialTheme.INSTANCE.getColorScheme(composer2, i2).getOnSurface(), 0L, null, null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777214, null);
            SolidColor solidColor = new SolidColor(radinExtraColors.m8900getAccent0d7_KjU(), null);
            Modifier modifierTestTag = TestTagKt.testTag(PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(6.0f), Dp.m8124constructorimpl(6.0f)), "chat_message_input");
            ComposerKt.sourceInformationMarkerStart(composer2, -1480309579, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue = composer2.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda34
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$2$0(mutableState, (String) obj2);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            BasicTextFieldKt.BasicTextField(strChatScreen$lambda$12, (Function1<? super String, Unit>) objRememberedValue, modifierTestTag, false, false, textStyleM7585copyp1EtxEg$default, (KeyboardOptions) null, (KeyboardActions) null, false, 6, 0, (VisualTransformation) null, (Function1<? super TextLayoutResult, Unit>) null, (MutableInteractionSource) null, (Brush) solidColor, (Function3<? super Function2<? super Composer, ? super Integer, Unit>, ? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-972258112, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda35
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj2, Object obj3, Object obj4) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4$0$3(z, mutableState, (Function2) obj2, (Composer) obj3, ((Integer) obj4).intValue());
                }
            }, composer2, 54), composer, 805306800, ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE, 15832);
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -656213561, "C609@30762L720,623@31508L4523:ChatScreen.kt#2thlc2");
            Alignment.Vertical centerVertically2 = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically2, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer, companion);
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
            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 628101492, "C611@30898L26,613@31039L417,610@30844L612:ChatScreen.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer, 712999141, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda36
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$0$0$0(mutableState2);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue2, TestTagKt.testTag(Modifier.INSTANCE, "chat_attach_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-159103959, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda37
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$0$1(z, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 1572918, 60);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Alignment.Vertical centerVertically3 = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(4.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion2 = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically3, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap4 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composer, companion2);
            Function0<ComposeUiNode> constructor4 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer, -553112988, "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp");
            if (!(composer.getApplier() instanceof Applier)) {
                ComposablesKt.invalidApplier();
            }
            composer.startReusableNode();
            if (composer.getInserting()) {
                composer.createNode(constructor4);
            } else {
                composer.useNode();
            }
            Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composer);
            Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            final RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, -1744498999, "C628@31779L999,643@32890L420,627@31725L1585,663@34011L628,675@34736L1269,653@33437L2568:ChatScreen.kt#2thlc2");
            ComposerKt.sourceInformationMarkerStart(composer, -749012375, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changed(z) | composer.changedInstance(managedActivityResultLauncher) | composer.changedInstance(managedActivityResultLauncher2);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                i3 = 6;
                obj = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda38
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$1$0$0(context, rowScopeInstance3, managedActivityResultLauncher2, z, managedActivityResultLauncher);
                    }
                };
                composer.updateRememberedValue(obj);
            } else {
                obj = objRememberedValue3;
                i3 = 6;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            int i4 = i3;
            IconButtonKt.IconButton((Function0) obj, TestTagKt.testTag(Modifier.INSTANCE, "chat_mic_button"), false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1506700320, r20, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda39
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$1$1(z, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, r14), composer, 1572912, 60);
            final boolean z2 = (StringsKt.isBlank(ChatScreen$lambda$12(mutableState)) && ChatScreen$lambda$5(state2) == null) ? false : true;
            RoundedCornerShape circleShape = RoundedCornerShapeKt.getCircleShape();
            if (ChatScreen$lambda$2(state3)) {
                composer.startReplaceGroup(-748954329);
                ComposerKt.sourceInformation(composer, "656@33612L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, i4).getError();
                composer.endReplaceGroup();
            } else if (z2) {
                composer.startReplaceGroup(-748952344);
                composer.endReplaceGroup();
                onSurface = radinExtraColors.m8900getAccent0d7_KjU();
            } else {
                composer.startReplaceGroup(-748949877);
                ComposerKt.sourceInformation(composer, "658@33751L11");
                onSurface = MaterialTheme.INSTANCE.getColorScheme(composer, i4).getOnSurface();
                composer.endReplaceGroup();
            }
            Modifier modifierClip = ClipKt.clip(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(44.0f)), RoundedCornerShapeKt.getCircleShape());
            ComposerKt.sourceInformationMarkerStart(composer, -748941322, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChanged = composer.changed(state3) | composer.changedInstance(radinViewModel) | composer.changed(z2);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChanged || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda40
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$1$2$0(radinViewModel, z2, state3, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue4, 15, null), "chat_send_button"), circleShape, onSurface, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1053307811, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda41
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$4$0$4$1$3(z2, state3, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 12582912, 120);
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
    public static final Unit ChatScreen$lambda$35$0$4$0$0(RadinExtraColors radinExtraColors, boolean z, final RadinViewModel radinViewModel, final MutableState mutableState, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C520@25956L1274:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-720050149, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:520)");
            }
            Modifier modifierM1051paddingqDBjuR0$default = PaddingKt.m1051paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(6.0f), 7, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer, 48);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer, modifierM1051paddingqDBjuR0$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1935447706, "C526@26246L106,527@26381L39,530@26610L10,528@26449L332,535@26864L155,534@26810L394:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composer, 6);
            TextKt.m3156TextNvy7gAk(z ? "ویرایش پیام قبلی" : "Editing previous message", RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 0, 131064);
            ComposerKt.sourceInformationMarkerStart(composer, -2140624806, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda85
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$0$0$0$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.m8728getLambda$301995747$app(), composer, 1572864, 62);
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
    public static final Unit ChatScreen$lambda$35$0$4$0$0$0$0$0(RadinViewModel radinViewModel, MutableState mutableState) {
        radinViewModel.cancelEditingMessage();
        mutableState.setValue("");
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$1$0(PendingAttachment pendingAttachment, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C552@27653L1564:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1360156819, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:552)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1072164255, "C557@27984L370,565@28511L10,563@28387L383,571@28861L31,570@28803L384:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(StringsKt.startsWith$default(pendingAttachment.getMimeType(), "image/", false, 2, (Object) null) ? ImageKt.getImage(Icons.Outlined.INSTANCE) : AttachFileKt.getAttachFile(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            TextKt.m3156TextNvy7gAk(pendingAttachment.getDisplayName(), rowScopeInstance.weight(Modifier.INSTANCE, 1.0f, false), 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelMedium(), composer, 0, 24960, 110588);
            ComposerKt.sourceInformationMarkerStart(composer, 1905103598, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$35$0$4$0$1$0$0$0$0(radinViewModel);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, TestTagKt.testTag(Modifier.INSTANCE, "remove_attachment_button"), false, null, null, null, ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$1913409233$app(), composer, 1572912, 60);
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
    public static final Unit ChatScreen$lambda$35$0$4$0$1$0$0$0$0(RadinViewModel radinViewModel) {
        radinViewModel.clearAttachment();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$2$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$3(boolean z, MutableState mutableState, Function2 inner, Composer composer, int i) {
        int i2;
        int i3;
        Composer composer2 = composer;
        Intrinsics.checkNotNullParameter(inner, "inner");
        ComposerKt.sourceInformation(composer2, "CN(inner)600@30425L7:ChatScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = i | (composer2.changedInstance(inner) ? 4 : 2);
        } else {
            i2 = i;
        }
        if (!composer2.shouldExecute((i2 & 19) != 18, i2 & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-972258112, i2, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:593)");
            }
            if (ChatScreen$lambda$12(mutableState).length() == 0) {
                composer2.startReplaceGroup(718136863);
                ComposerKt.sourceInformation(composer2, "596@30223L10,597@30303L11,594@30043L323");
                String str = z ? "هر سؤالی داری از رادین بپرس..." : "Ask RADIN anything...";
                i3 = i2;
                TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyLarge(), composer, 0, 0, 131066);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                i3 = i2;
                composer2.startReplaceGroup(718477026);
                composer2.endReplaceGroup();
            }
            inner.invoke(composer2, Integer.valueOf(i3 & 14));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$0$0$0(MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, true);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C617@31301L11,614@31073L353:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-159103959, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:614)");
            }
            IconKt.m2604Iconww6aTOc(AddKt.getAdd(Icons.Rounded.INSTANCE), z ? "افزودن فایل" : "Attach", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$1$0$0(Context context, RowScope rowScope, ManagedActivityResultLauncher managedActivityResultLauncher, boolean z, ManagedActivityResultLauncher managedActivityResultLauncher2) {
        Object objM9345constructorimpl;
        if (ContextCompat.checkSelfPermission(context, "android.permission.RECORD_AUDIO") == 0) {
            Intent intent = new Intent("android.speech.action.RECOGNIZE_SPEECH");
            intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "free_form");
            intent.putExtra("android.speech.extra.LANGUAGE", z ? "fa-IR" : "en-US");
            try {
                Result.Companion companion = Result.INSTANCE;
                managedActivityResultLauncher2.launch(intent);
                objM9345constructorimpl = Result.m9345constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM9345constructorimpl = Result.m9345constructorimpl(ResultKt.createFailure(th));
            }
            Result.m9344boximpl(objM9345constructorimpl);
        } else {
            managedActivityResultLauncher.launch("android.permission.RECORD_AUDIO");
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$1$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C647@33155L11,644@32924L356:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1506700320, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:644)");
            }
            IconKt.m2604Iconww6aTOc(MicKt.getMic(Icons.Outlined.INSTANCE), z ? "میکروفون" : "Voice input", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$1$2$0(RadinViewModel radinViewModel, boolean z, State state, MutableState mutableState) {
        if (ChatScreen$lambda$2(state)) {
            radinViewModel.stopGeneration();
        } else if (z) {
            String strChatScreen$lambda$12 = ChatScreen$lambda$12(mutableState);
            mutableState.setValue("");
            radinViewModel.sendMessage(strChatScreen$lambda$12);
        } else {
            RadinViewModel.navigateTo$default(radinViewModel, AppScreen.VOICE_LIVE, false, 2, null);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$4$0$4$1$3(boolean z, State state, Composer composer, int i) {
        ImageVector graphicEq;
        String str;
        long background;
        ComposerKt.sourceInformation(composer, "C676@34770L1205:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1053307811, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:676)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -1838772344, "C677@34849L1092:ChatScreen.kt#2thlc2");
            if (ChatScreen$lambda$2(state)) {
                graphicEq = StopKt.getStop(Icons.Rounded.INSTANCE);
            } else if (z) {
                graphicEq = ArrowUpwardKt.getArrowUpward(Icons.Rounded.INSTANCE);
            } else {
                graphicEq = GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE);
            }
            ImageVector imageVector = graphicEq;
            if (ChatScreen$lambda$2(state)) {
                str = "Stop";
            } else if (z) {
                str = "Send";
            } else {
                str = "Live Voice";
            }
            String str2 = str;
            if (z || !ChatScreen$lambda$2(state)) {
                composer.startReplaceGroup(-1838067126);
                ComposerKt.sourceInformation(composer, "");
                if (z) {
                    composer.startReplaceGroup(-59289888);
                    ComposerKt.sourceInformation(composer, "689@35663L11");
                    background = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnPrimary();
                    composer.endReplaceGroup();
                } else {
                    composer.startReplaceGroup(-59287167);
                    ComposerKt.sourceInformation(composer, "690@35748L11");
                    background = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getBackground();
                    composer.endReplaceGroup();
                }
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(-59285124);
                composer.endReplaceGroup();
                background = Color.INSTANCE.m5349getWhite0d7_KjU();
            }
            IconKt.m2604Iconww6aTOc(imageVector, str2, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), background, composer, 384, 0);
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
    public static final Unit ChatScreen$lambda$36$0(MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ChatScreen$lambda$37(boolean z, final ManagedActivityResultLauncher managedActivityResultLauncher, final ManagedActivityResultLauncher managedActivityResultLauncher2, final RadinViewModel radinViewModel, final MutableState mutableState, ColumnScope ModalBottomSheet, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C708@36313L2751:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2017246635, i, -1, "com.example.ui.screens.ChatScreen.<anonymous> (ChatScreen.kt:708)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m8124constructorimpl(20.0f), Dp.m8124constructorimpl(12.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 1777992341, "C717@36744L10,715@36605L215,723@37121L177,719@36837L461,731@37618L550,727@37315L853,748@38465L126,744@38185L406,756@38866L126,752@38608L384,760@39009L41:ChatScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "افزودن محتوا و ابزار" : "Add Attachment or Tool", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            ImageVector image = ImageKt.getImage(Icons.Outlined.INSTANCE);
            String str = z ? "انتخاب عکس از گالری" : "Choose Photo";
            String str2 = z ? "تحلیل تصویر، خواندن متن و اسکرین\u200cشات" : "Image vision, OCR & screenshots";
            ComposerKt.sourceInformationMarkerStart(composer, -1605199150, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(managedActivityResultLauncher);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda22
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$37$0$0$0(managedActivityResultLauncher, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AttachSheetRow(image, str, str2, (Function0) objRememberedValue, composer, 0);
            ImageVector attachFile = AttachFileKt.getAttachFile(Icons.Outlined.INSTANCE);
            String str3 = z ? "ارسال فایل (PDF, TXT, CSV, DOCX, XLSX)" : "Attach Document";
            String str4 = z ? "خلاصه\u200cسازی و تحلیل هوشمند فایل" : "Summarize & analyze documents";
            ComposerKt.sourceInformationMarkerStart(composer, -1605182873, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(managedActivityResultLauncher2);
            Object objRememberedValue2 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda33
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$37$0$1$0(managedActivityResultLauncher2, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AttachSheetRow(attachFile, str3, str4, (Function0) objRememberedValue2, composer, 0);
            ImageVector language = LanguageKt.getLanguage(Icons.Outlined.INSTANCE);
            String str5 = z ? "تحقیق و جستجوی وب" : "Web Research";
            String str6 = z ? "بررسی و خلاصه\u200cسازی عمیق اطلاعات" : "Research & structured briefings";
            ComposerKt.sourceInformationMarkerStart(composer, -1605156193, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance3 = composer.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda44
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$37$0$2$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AttachSheetRow(language, str5, str6, (Function0) objRememberedValue3, composer, 0);
            ImageVector autoAwesome = AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE);
            String str7 = z ? "ساخت عکس، ویدئو، موسیقی، صدا و ویرایش" : "Image, Video, Music, TTS & Enhancer";
            ComposerKt.sourceInformationMarkerStart(composer, -1605143361, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance4 = composer.changedInstance(radinViewModel);
            Object objRememberedValue4 = composer.rememberedValue();
            if (zChangedInstance4 || objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda55
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$37$0$3$0(radinViewModel, mutableState);
                    }
                };
                composer.updateRememberedValue(objRememberedValue4);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            AttachSheetRow(autoAwesome, "RADIN CREATE", str7, (Function0) objRememberedValue4, composer, 48);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composer, 6);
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
    public static final Unit ChatScreen$lambda$37$0$0$0(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, false);
        managedActivityResultLauncher.launch(PickVisualMediaRequestKt.PickVisualMediaRequest$default(ActivityResultContracts.PickVisualMedia.ImageOnly.INSTANCE, 0, false, null, 14, null));
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$37$0$1$0(ManagedActivityResultLauncher managedActivityResultLauncher, MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, false);
        managedActivityResultLauncher.launch(new String[]{"application/pdf", "text/plain", "text/csv", "application/vnd.openxmlformats-officedocument.wordprocessingml.document", "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet", "image/*"});
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$37$0$2$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.WEB_SEARCH, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$37$0$3$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$16(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.CREATE_HUB, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$39$0(MutableState mutableState) {
        ChatScreen$lambda$22(mutableState, false);
        return Unit.INSTANCE;
    }

    static final Unit ChatScreen$lambda$40(final List list, final State state, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final boolean z, MutableState mutableState, final MutableState mutableState2, ColumnScope ModalBottomSheet, Composer composer, int i) {
        final MutableState mutableState3;
        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C780@39791L4823:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(206767636, i, -1, "com.example.ui.screens.ChatScreen.<anonymous> (ChatScreen.kt:780)");
            }
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m8124constructorimpl(18.0f), 0.0f, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 180029474, "C787@40065L832,807@41012L22,809@41109L79,805@40914L497,820@41717L2883,814@41428L3172:ChatScreen.kt#2thlc2");
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, -301865674, "C794@40453L10,792@40304L229,797@40600L154,801@40777L102,796@40554L325:ChatScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "انتخاب شخصیت هوش مصنوعی" : "Choose AI Personality", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            ComposerKt.sourceInformationMarkerStart(composer, -563917880, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(radinViewModel);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                mutableState3 = mutableState;
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda6
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$40$0$0$0$0(radinViewModel, mutableState3);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            } else {
                mutableState3 = mutableState;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            ButtonKt.TextButton((Function0) objRememberedValue, null, false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-473105685, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda7
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$40$0$0$1(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer, 54), composer, 805306368, 510);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            String strChatScreen$lambda$27 = ChatScreen$lambda$27(mutableState2);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(24.0f));
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            ComposerKt.sourceInformationMarkerStart(composer, -1379640128, "CC(remember):ChatScreen.kt#9igjgp");
            Object objRememberedValue2 = composer.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda8
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$40$0$1$0(mutableState2, (String) obj);
                    }
                };
                composer.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            OutlinedTextFieldKt.OutlinedTextField(strChatScreen$lambda$27, (Function1<? super String, Unit>) objRememberedValue2, modifierFillMaxWidth$default2, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1826240195, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$40$0$2(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableSingletons$ChatScreenKt.INSTANCE.getLambda$2076341474$app(), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, (TextFieldColors) null, composer, 113246640, 12582912, 0, 6159992);
            Modifier modifierM1100height3ABfNKs = SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(380.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            PaddingValues paddingValuesM1044PaddingValuesa9UjIt4$default = PaddingKt.m1044PaddingValuesa9UjIt4$default(0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(16.0f), 7, null);
            Arrangement.HorizontalOrVertical horizontalOrVertical = horizontalOrVerticalM739spacedBy0680j_5;
            ComposerKt.sourceInformationMarkerStart(composer, -1379614707, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer.changedInstance(list) | composer.changed(state) | composer.changedInstance(radinExtraColors) | composer.changedInstance(radinViewModel) | composer.changed(z);
            Object objRememberedValue3 = composer.rememberedValue();
            if (zChangedInstance2 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                final MutableState mutableState4 = mutableState3;
                Function1 function1 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ChatScreenKt.ChatScreen$lambda$40$0$3$0(list, radinExtraColors, radinViewModel, state, mutableState4, z, (LazyListScope) obj);
                    }
                };
                composer.updateRememberedValue(function1);
                objRememberedValue3 = function1;
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            LazyDslKt.LazyColumn(modifierM1100height3ABfNKs, null, paddingValuesM1044PaddingValuesa9UjIt4$default, false, horizontalOrVertical, null, null, false, null, (Function1) objRememberedValue3, composer, 24966, 490);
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
    public static final Unit ChatScreen$lambda$40$0$0$0$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$22(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.PERSONALITIES, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$40$0$0$1(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C802@40803L54:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-473105685, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:802)");
            }
            TextKt.m3156TextNvy7gAk(z ? "مدیریت و ساخت" : "Manage / Create", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$40$0$1$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$40$0$2(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C809@41111L75:ChatScreen.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1826240195, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:809)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جستجو بین ۴۵+ شخصیت..." : "Search 45+ personalities...", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$40$0$3$0(final List list, final RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final State state, final MutableState mutableState, final boolean z, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda5
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ChatScreenKt.ChatScreen$lambda$40$0$3$0$0((RadinPersonality) obj);
            }
        };
        final ChatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$1 chatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$1 = new Function1() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(RadinPersonality radinPersonality) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((RadinPersonality) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return function1.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return chatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$1.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$lambda$40$0$3$0$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                long jM5311copywmQWz5c$default;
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
                composer.startReplaceGroup(415659617);
                ComposerKt.sourceInformation(composer, "CN(p)*834@42655L166,839@42914L1646,823@41881L2679:ChatScreen.kt#2thlc2");
                final boolean zAreEqual = Intrinsics.areEqual(radinPersonality.getId(), ChatScreenKt.ChatScreen$lambda$9(state).getId());
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f));
                if (zAreEqual) {
                    composer.startReplaceGroup(-679324392);
                    composer.endReplaceGroup();
                    jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null);
                } else {
                    composer.startReplaceGroup(-679322089);
                    ComposerKt.sourceInformation(composer, "825@42057L11");
                    jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerHigh(), 0.6f, 0.0f, 0.0f, 0.0f, 14, null);
                    composer.endReplaceGroup();
                }
                Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                if (zAreEqual) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(1.5f);
                } else {
                    fM8124constructorimpl = Dp.m8124constructorimpl(1.0f);
                }
                RadinExtraColors radinExtraColors2 = radinExtraColors;
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(modifierFillMaxWidth$default, fM8124constructorimpl, zAreEqual ? radinExtraColors2.m8900getAccent0d7_KjU() : Color.m5311copywmQWz5c$default(radinExtraColors2.m8904getSubtleBorder0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)));
                ComposerKt.sourceInformationMarkerStart(composer, -679303861, "CC(remember):ChatScreen.kt#9igjgp");
                boolean zChangedInstance = composer.changedInstance(radinViewModel) | composer.changedInstance(radinPersonality);
                Object objRememberedValue = composer.rememberedValue();
                if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    final RadinViewModel radinViewModel2 = radinViewModel;
                    final MutableState mutableState2 = mutableState;
                    objRememberedValue = (Function0) new Function0<Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$7$1$4$1$2$1$1
                        @Override // kotlin.jvm.functions.Function0
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.INSTANCE;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            radinViewModel2.selectPersonality(radinPersonality.getId());
                            ChatScreenKt.ChatScreen$lambda$22(mutableState2, false);
                        }
                    };
                    composer.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                Modifier modifierM320clickableoSLSa3U$default = ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue, 15, null);
                String id = radinPersonality.getId();
                final RadinExtraColors radinExtraColors3 = radinExtraColors;
                final boolean z2 = z;
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(modifierM320clickableoSLSa3U$default, "pick_persona_" + id), roundedCornerShapeM1377RoundedCornerShape0680j_4, jM5311copywmQWz5c$default, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-271332342, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.ui.screens.ChatScreenKt$ChatScreen$7$1$4$1$2$2
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        String name;
                        ComposerKt.sourceInformation(composer2, "C840@42944L1590:ChatScreen.kt#2thlc2");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-271332342, i4, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:840)");
                        }
                        Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f));
                        Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                        Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
                        RadinPersonality radinPersonality2 = radinPersonality;
                        boolean z3 = zAreEqual;
                        RadinExtraColors radinExtraColors4 = radinExtraColors3;
                        boolean z4 = z2;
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 331152619, "C845@43246L48,846@43327L977:ChatScreen.kt#2thlc2");
                        PersonalityAvatarKt.m8671PersonalityAvataruFdPcIQ(radinPersonality2, Dp.m8124constructorimpl(42.0f), null, composer2, RadinPersonality.$stable | 48, 4);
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
                        ComposerKt.sourceInformationMarkerStart(composer2, 725300285, "C849@43568L10,847@43404L391,855@43991L10,856@44075L11,853@43832L438:ChatScreen.kt#2thlc2");
                        if (z4) {
                            name = radinPersonality2.getNameFa() + " • " + radinPersonality2.getName();
                        } else {
                            name = radinPersonality2.getName();
                        }
                        TextKt.m3156TextNvy7gAk(name, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyMedium(), 0L, 0L, FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer2, 0, 24960, 110590);
                        TextKt.m3156TextNvy7gAk(z4 ? radinPersonality2.getShortDescFa() : radinPersonality2.getShortDescEn(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodySmall(), composer2, 0, 24960, 110586);
                        Composer composer3 = composer2;
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        if (z3) {
                            composer3.startReplaceGroup(332216445);
                            ComposerKt.sourceInformation(composer3, "862@44391L79");
                            IconKt.m2604Iconww6aTOc(CheckCircleKt.getCheckCircle(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, radinExtraColors4.m8900getAccent0d7_KjU(), composer2, 48, 4);
                            composer3 = composer2;
                            composer3.endReplaceGroup();
                        } else {
                            composer3.startReplaceGroup(332361556);
                            composer3.endReplaceGroup();
                        }
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        composer3.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
                        ComposerKt.sourceInformationMarkerEnd(composer3);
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
    public static final Object ChatScreen$lambda$40$0$3$0$0(RadinPersonality it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getId();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$41$0(MutableState mutableState) {
        ChatScreen$lambda$25(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static final Unit ChatScreen$lambda$42(final boolean z, RadinExtraColors radinExtraColors, final RadinViewModel radinViewModel, final State state, final MutableState mutableState, ColumnScope ModalBottomSheet, Composer composer, int i) {
        int i2;
        boolean z2;
        String str;
        boolean z3;
        int i3;
        Composer composer2;
        int i4;
        String str2;
        Intrinsics.checkNotNullParameter(ModalBottomSheet, "$this$ModalBottomSheet");
        ComposerKt.sourceInformation(composer, "C878@44897L4397:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(192517491, i, -1, "com.example.ui.screens.ChatScreen.<anonymous> (ChatScreen.kt:878)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(WindowInsetsPadding_androidKt.navigationBarsPadding(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null)), Dp.m8124constructorimpl(20.0f), Dp.m8124constructorimpl(10.0f));
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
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
            Updater.m4440setimpl(composerM4432constructorimpl, measurePolicyColumnMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl, currentCompositionLocalMap, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl, Integer.valueOf(iHashCode), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl, modifierMaterializeModifier, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composer, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composer, 855708319, "C887@45340L10,885@45189L227,915@46922L128,905@46346L723,930@47662L128,920@47086L723,955@48879L144,960@49105L117,954@48837L385,963@49239L41:ChatScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(z ? "وضعیت چرخشی دو مدل هوش مصنوعی" : "Dual-Model Rotation Quota", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            if (ChatScreen$lambda$8(state).isUnlimited()) {
                composer.startReplaceGroup(855882941);
                ComposerKt.sourceInformation(composer, "893@45736L10,890@45482L348");
                if (z) {
                    str2 = "حساب مدیر / اشتراک نامحدود فعال است — بدون انتظار و محدودیت پیام.";
                } else {
                    str2 = "Admin / Unlimited plan active — no cooldown or message caps.";
                }
                TextKt.m3156TextNvy7gAk(str2, null, ColorKt.Color(4279286145L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 384, 0, 131066);
                composer2 = composer;
                composer2.endReplaceGroup();
                i3 = 1;
                z3 = false;
            } else {
                composer.startReplaceGroup(856276455);
                ComposerKt.sourceInformation(composer, "900@46221L10,897@45876L434");
                if (z) {
                    i2 = 1;
                    str = "دوره آزمایشی ۵ روزه • باقی\u200cمانده: " + ReferralHashUtil.INSTANCE.formatRemainingDaysHours(ChatScreen$lambda$8(state).getTrialRemainingMs(), true);
                    z2 = false;
                } else {
                    i2 = 1;
                    z2 = false;
                    str = "5-Day Trial • Remaining: " + ReferralHashUtil.INSTANCE.formatRemainingDaysHours(ChatScreen$lambda$8(state).getTrialRemainingMs(), false);
                }
                z3 = z2;
                i3 = i2;
                TextKt.m3156TextNvy7gAk(str, null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
                composer2 = composer;
                composer2.endReplaceGroup();
            }
            String model1Name = ChatScreen$lambda$8(state).getModel1Name();
            String model1Id = ChatScreen$lambda$8(state).getModel1Id();
            ModelSlotStatus model1Status = ChatScreen$lambda$8(state).isUnlimited() ? ModelSlotStatus.AVAILABLE : ChatScreen$lambda$8(state).getModel1Status();
            int model1Used = ChatScreen$lambda$8(state).getModel1Used();
            int model1Limit = ChatScreen$lambda$8(state).getModel1Limit();
            long model1RemainingMs = ChatScreen$lambda$8(state).getModel1RemainingMs();
            boolean zIsUnlimited = ChatScreen$lambda$8(state).isUnlimited();
            boolean z4 = ChatScreen$lambda$8(state).getActiveSlot() == i3 ? i3 : z3;
            ComposerKt.sourceInformationMarkerStart(composer2, 2105864969, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance = composer2.changedInstance(radinViewModel);
            Object objRememberedValue = composer2.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda66
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$42$0$0$0(radinViewModel, mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ModelSlotCard(1, model1Name, model1Id, model1Status, model1Used, model1Limit, model1RemainingMs, zIsUnlimited, z4, (Function0) objRememberedValue, composer2, 6);
            String model2Name = ChatScreen$lambda$8(state).getModel2Name();
            String model2Id = ChatScreen$lambda$8(state).getModel2Id();
            ModelSlotStatus model2Status = ChatScreen$lambda$8(state).isUnlimited() ? ModelSlotStatus.AVAILABLE : ChatScreen$lambda$8(state).getModel2Status();
            int model2Used = ChatScreen$lambda$8(state).getModel2Used();
            int model2Limit = ChatScreen$lambda$8(state).getModel2Limit();
            long model2RemainingMs = ChatScreen$lambda$8(state).getModel2RemainingMs();
            boolean zIsUnlimited2 = ChatScreen$lambda$8(state).isUnlimited();
            boolean z5 = ChatScreen$lambda$8(state).getActiveSlot() == 2 ? true : z3;
            ComposerKt.sourceInformationMarkerStart(composer2, 2105888649, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance2 = composer2.changedInstance(radinViewModel);
            Object objRememberedValue2 = composer2.rememberedValue();
            if (zChangedInstance2 || objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda77
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$42$0$1$0(radinViewModel, mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue2);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ModelSlotCard(2, model2Name, model2Id, model2Status, model2Used, model2Limit, model2RemainingMs, zIsUnlimited2, z5, (Function0) objRememberedValue2, composer2, 6);
            if (ChatScreen$lambda$8(state).getBothInCooldown()) {
                composer2.startReplaceGroup(858278559);
                ComposerKt.sourceInformation(composer2, "939@47993L11,941@48114L687,937@47879L922");
                i4 = 6;
                SurfaceKt.m3013SurfaceT9BRK9s(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f)), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getError(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1932033194, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda87
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return ChatScreenKt.ChatScreen$lambda$42$0$2(z, state, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composer2, 54), composer, 12582918, 120);
                composer2 = composer;
                composer2.endReplaceGroup();
            } else {
                i4 = 6;
                composer2.startReplaceGroup(859182457);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerStart(composer2, 2105927609, "CC(remember):ChatScreen.kt#9igjgp");
            boolean zChangedInstance3 = composer2.changedInstance(radinViewModel);
            Object objRememberedValue3 = composer2.rememberedValue();
            if (zChangedInstance3 || objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda88
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ChatScreenKt.ChatScreen$lambda$42$0$3$0(radinViewModel, mutableState);
                    }
                };
                composer2.updateRememberedValue(objRememberedValue3);
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ButtonKt.TextButton((Function0) objRememberedValue3, columnScopeInstance.align(Modifier.INSTANCE, Alignment.INSTANCE.getEnd()), false, null, null, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(839648422, true, new Function3() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return ChatScreenKt.ChatScreen$lambda$42$0$4(z, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer2, 805306368, 508);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f)), composer2, i4);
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
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$42$0$0$0(RadinViewModel radinViewModel, MutableState mutableState) {
        radinViewModel.selectModelSlot(1);
        ChatScreen$lambda$25(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$42$0$1$0(RadinViewModel radinViewModel, MutableState mutableState) {
        radinViewModel.selectModelSlot(2);
        ChatScreen$lambda$25(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$42$0$2(boolean z, State state, Composer composer, int i) {
        String str;
        ComposerKt.sourceInformation(composer, "C947@48599L10,948@48671L11,942@48140L639:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1932033194, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:942)");
            }
            if (z) {
                str = "هر دو مدل موقتاً در حالت انتظار هستند. زمان بازگشت سریع\u200cترین مدل: " + ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(state).getSoonestCooldownMs());
            } else {
                str = "Both models are currently on cooldown. Soonest reset: " + ReferralHashUtil.INSTANCE.formatRemainingHms(ChatScreen$lambda$8(state).getSoonestCooldownMs());
            }
            TextKt.m3156TextNvy7gAk(str, PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 48, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$42$0$3$0(RadinViewModel radinViewModel, MutableState mutableState) {
        ChatScreen$lambda$25(mutableState, false);
        RadinViewModel.navigateTo$default(radinViewModel, AppScreen.SUBSCRIPTION, false, 2, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$42$0$4(boolean z, RowScope TextButton, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(TextButton, "$this$TextButton");
        ComposerKt.sourceInformation(composer, "C961@49127L77:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(839648422, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:961)");
            }
            TextKt.m3156TextNvy7gAk(z ? "جزئیات اشتراک و کد معرف" : "Subscription & Referral Code", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 0, 0, 262142);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    private static final void ModelSlotCard(final int i, final String str, final String str2, final ModelSlotStatus modelSlotStatus, final int i2, final int i3, final long j, final boolean z, final boolean z2, final Function0<Unit> function0, Composer composer, final int i4) {
        int i5;
        Function0<Unit> function1;
        Composer composer2;
        long jM5311copywmQWz5c$default;
        float fM8124constructorimpl;
        Composer composerStartRestartGroup = composer.startRestartGroup(252115783);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ModelSlotCard)N(slotNumber,modelName,modelId,status,used,limit,remainingMs,isUnlimited,isSelected,onClick)982@49614L7,999@50383L1889,986@49760L2512:ChatScreen.kt#2thlc2");
        if ((i4 & 6) == 0) {
            i5 = (composerStartRestartGroup.changed(i) ? 4 : 2) | i4;
        } else {
            i5 = i4;
        }
        if ((i4 & 48) == 0) {
            i5 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i4 & 384) == 0) {
            i5 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i4 & 3072) == 0) {
            i5 |= composerStartRestartGroup.changed(modelSlotStatus.ordinal()) ? 2048 : 1024;
        }
        if ((i4 & 24576) == 0) {
            i5 |= composerStartRestartGroup.changed(i2) ? 16384 : 8192;
        }
        if ((196608 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(i3) ? 131072 : 65536;
        }
        if ((1572864 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(j) ? 1048576 : 524288;
        }
        if ((12582912 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(z) ? 8388608 : 4194304;
        }
        if ((100663296 & i4) == 0) {
            i5 |= composerStartRestartGroup.changed(z2) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if ((805306368 & i4) == 0) {
            function1 = function0;
            i5 |= composerStartRestartGroup.changedInstance(function1) ? GroupFlagsKt.HasMovableContentFlag : GroupFlagsKt.IsMovableContentFlag;
        } else {
            function1 = function0;
        }
        if (!composerStartRestartGroup.shouldExecute((306783379 & i5) != 306783378, i5 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(252115783, i5, -1, "com.example.ui.screens.ModelSlotCard (ChatScreen.kt:981)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            boolean z3 = modelSlotStatus == ModelSlotStatus.AVAILABLE;
            final long jColor = ColorKt.Color(z3 ? 4279286145L : 4294286859L);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            if (z2) {
                composerStartRestartGroup.startReplaceGroup(1765115642);
                composerStartRestartGroup.endReplaceGroup();
                jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.12f, 0.0f, 0.0f, 0.0f, 14, null);
            } else {
                composerStartRestartGroup.startReplaceGroup(1765117945);
                ComposerKt.sourceInformation(composerStartRestartGroup, "988@49896L11");
                long jM5311copywmQWz5c$default2 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerHigh(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null);
                composerStartRestartGroup.endReplaceGroup();
                jM5311copywmQWz5c$default = jM5311copywmQWz5c$default2;
            }
            final boolean z4 = z3;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            if (z2) {
                fM8124constructorimpl = Dp.m8124constructorimpl(1.6f);
            } else {
                fM8124constructorimpl = Dp.m8124constructorimpl(1.0f);
            }
            long j2 = jM5311copywmQWz5c$default;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(modifierFillMaxWidth$default, fM8124constructorimpl, z2 ? radinExtraColors.m8900getAccent0d7_KjU() : Color.m5311copywmQWz5c$default(jColor, 0.45f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), false, null, null, null, function1, 15, null), "select_model_slot_" + i), roundedCornerShapeM1377RoundedCornerShape0680j_4, j2, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(925695202, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ModelSlotCard$lambda$0(z4, modelSlotStatus, jColor, i, str, str2, z, i2, i3, j, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ModelSlotCard$lambda$1(i, str, str2, modelSlotStatus, i2, i3, j, z, z2, function0, i4, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit ModelSlotCard$lambda$0(boolean z, ModelSlotStatus modelSlotStatus, long j, int i, String str, String str2, boolean z2, int i2, int i3, long j2, Composer composer, int i4) {
        ComposerKt.sourceInformation(composer, "C1000@50393L1873:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i4 & 3) != 2, i4 & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(925695202, i4, -1, "com.example.ui.screens.ModelSlotCard.<anonymous> (ChatScreen.kt:1000)");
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
            ComposerKt.sourceInformationMarkerStart(composer, 13867013, "C1005@50592L1449,1035@52054L202:ChatScreen.kt#2thlc2");
            Modifier modifierWeight$default = RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(2.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer, 6);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierWeight$default);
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
            ComposerKt.sourceInformationMarkerStart(composer, -950345269, "C1008@50811L10,1006@50699L331,1016@51147L10,1017@51211L11,1014@51047L204:ChatScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk("MODEL " + i + ": " + modelSlotStatus.name(), null, j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null), composer, 0, 0, 131066);
            TextKt.m3156TextNvy7gAk(str + " (" + str2 + ")", null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
            Composer composer2 = composer;
            if (!z2) {
                composer2.startReplaceGroup(-949781163);
                ComposerKt.sourceInformation(composer2, "");
                if (z) {
                    composer2.startReplaceGroup(-949730788);
                    ComposerKt.sourceInformation(composer2, "1023@51467L10,1024@51582L11,1021@51351L286");
                    TextKt.m3156TextNvy7gAk("QUOTA: " + i2 + " / " + i3, null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131066);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    composer2.startReplaceGroup(-949393198);
                    ComposerKt.sourceInformation(composer2, "1029@51853L10,1027@51691L296");
                    TextKt.m3156TextNvy7gAk("REMAINING TIME: " + ReferralHashUtil.INSTANCE.formatRemainingHms(j2), null, j, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131066);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                }
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(-949069062);
                composer2.endReplaceGroup();
            }
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            Icons.Rounded rounded = Icons.Rounded.INSTANCE;
            IconKt.m2604Iconww6aTOc(z ? CheckCircleKt.getCheckCircle(rounded) : ScheduleKt.getSchedule(rounded), modelSlotStatus.name(), (Modifier) null, j, composer2, 0, 4);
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

    private static final void AttachSheetRow(final ImageVector imageVector, final String str, final String str2, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1238895552);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AttachSheetRow)N(icon,title,subtitle,onClick)1051@52478L7,1054@52572L11,1059@52775L590,1052@52490L875:ChatScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(str2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 1171) != 1170, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1238895552, i2, -1, "com.example.ui.screens.AttachSheetRow (ChatScreen.kt:1050)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            composer2 = composerStartRestartGroup;
            SurfaceKt.m3013SurfaceT9BRK9s(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), false, null, null, null, function0, 15, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f)), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerHigh(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1148725083, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AttachSheetRow$lambda$0(radinExtraColors, imageVector, str, str2, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AttachSheetRow$lambda$1(imageVector, str, str2, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AttachSheetRow$lambda$0(RadinExtraColors radinExtraColors, ImageVector imageVector, String str, String str2, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1060@52785L574:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1148725083, i, -1, "com.example.ui.screens.AttachSheetRow.<anonymous> (ChatScreen.kt:1060)");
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
            ComposerKt.sourceInformationMarkerStart(composer, -910363838, "C1065@52987L91,1066@53091L258:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(imageVector, (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, -1179805849, "C1067@53150L10,1067@53116L92,1068@53262L10,1068@53306L11,1068@53225L110:ChatScreen.kt#2thlc2");
            TextKt.m3156TextNvy7gAk(str, null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyLarge(), 0L, 0L, FontWeight.INSTANCE.getMedium(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
            TextKt.m3156TextNvy7gAk(str2, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 0, 0, 131066);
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

    private static final void EmptyChatWelcome(final String str, final boolean z, final Function1<? super String, Unit> function1, final Function0<Unit> function0, final Function0<Unit> function2, Composer composer, final int i) {
        List listListOf;
        Composer composerStartRestartGroup = composer.startRestartGroup(1438854817);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(EmptyChatWelcome)N(assistantName,isFa,onPromptClick,onOpenCreate,onOpenVoice)1082@53590L7,1093@54108L4366:ChatScreen.kt#2thlc2");
        int i2 = (i & 6) == 0 ? (composerStartRestartGroup.changed(str) ? 4 : 2) | i : i;
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 16384 : 8192;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 9363) != 9362, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1438854817, i2, -1, "com.example.ui.screens.EmptyChatWelcome (ChatScreen.kt:1081)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            if (z) {
                listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CodeKt.getCode(Icons.Outlined.INSTANCE), "یک کد Kotlin تمیز برای تایمر بنویس"), TuplesKt.to(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), "۳ ایده استارتاپی هوشمند پیشنهاد بده"), TuplesKt.to(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), "یک برنامه یادگیری زبان انگلیسی ۳۰ روزه بساز")});
            } else {
                listListOf = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to(CodeKt.getCode(Icons.Outlined.INSTANCE), "Write a clean Kotlin Compose timer"), TuplesKt.to(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), "Suggest 3 innovative AI app ideas"), TuplesKt.to(LanguageKt.getLanguage(Icons.Outlined.INSTANCE), "Create a 30-day learning roadmap")});
            }
            List<Pair> list = listListOf;
            Modifier modifierM1049paddingVpY3zN4$default = PaddingKt.m1049paddingVpY3zN4$default(SizeKt.m1121widthInVpY3zN4$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, Dp.m8124constructorimpl(540.0f), 1, null), Dp.m8124constructorimpl(24.0f), 0.0f, 2, null);
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1523223255, "C1100@54325L43,1101@54377L41,1104@54525L10,1108@54705L11,1102@54427L310,1110@54746L40,1113@54884L10,1111@54795L198,1116@55002L41,1118@55053L1413,1149@56476L41,1150@56526L1942:ChatScreen.kt#2thlc2");
            RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(Dp.m8124constructorimpl(82.0f), true, null, composerStartRestartGroup, 54, 4);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), composerStartRestartGroup, 6);
            String str2 = str;
            if (StringsKt.isBlank(str2)) {
                str2 = "RADIN BOT";
            }
            TextKt.m3156TextNvy7gAk(str2, null, MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getHeadlineMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777179, null), composerStartRestartGroup, 0, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(4.0f)), composerStartRestartGroup, 6);
            TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelMedium(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composerStartRestartGroup, 6, 0, 131066);
            Composer composer2 = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), composer2, 6);
            Object obj = null;
            float f = 0.0f;
            int i3 = 1;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
            Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
            String str3 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 2105528194, "C:ChatScreen.kt#2thlc2");
            composer2.startReplaceGroup(899204536);
            ComposerKt.sourceInformation(composer2, "*1125@55355L11,1130@55664L25,1131@55709L733,1123@55249L1193");
            for (Pair pair : list) {
                final ImageVector imageVector = (ImageVector) pair.component1();
                final String str4 = (String) pair.component2();
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                long surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow();
                String str5 = str3;
                Modifier modifierClip = ClipKt.clip(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, f, i3, obj), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f)));
                ComposerKt.sourceInformationMarkerStart(composer2, 616223861, "CC(remember):ChatScreen.kt#9igjgp");
                boolean zChanged = ((i2 & 896) == 256) | composer2.changed(str4);
                Object objRememberedValue = composer2.rememberedValue();
                if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = new Function0() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda42
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return ChatScreenKt.EmptyChatWelcome$lambda$0$1$0$0$0(function1, str4);
                        }
                    };
                    composer2.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer2);
                Composer composer3 = composer2;
                SurfaceKt.m3013SurfaceT9BRK9s(ClickableKt.m320clickableoSLSa3U$default(modifierClip, false, null, null, null, (Function0) objRememberedValue, 15, null), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainerLow, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1436664343, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda43
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj2, Object obj3) {
                        return ChatScreenKt.EmptyChatWelcome$lambda$0$1$0$1(radinExtraColors, imageVector, str4, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composer2, 54), composer3, 12582912, 120);
                composer2 = composer3;
                obj = null;
                f = 0.0f;
                str3 = str5;
                i3 = 1;
            }
            composer2.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            composer2.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            ComposerKt.sourceInformationMarkerEnd(composer2);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), composer2, 6);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composer2, 6);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str3);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1027441902, "C1161@57001L543,1153@56620L924,1173@57641L11,1179@57933L525,1171@57557L901:ChatScreen.kt#2thlc2");
            Composer composer4 = composer2;
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, function0, 15, null), "welcome_create_chip"), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(94643020, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda45
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.EmptyChatWelcome$lambda$0$2$0(radinExtraColors, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer2, 54), composer4, 12582912, 120);
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, function2, 15, null), "welcome_voice_chip"), RoundedCornerShapeKt.getCircleShape(), MaterialTheme.INSTANCE.getColorScheme(composer4, 6).getSurfaceContainer(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1467447477, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda46
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.EmptyChatWelcome$lambda$0$2$1(z, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composer4, 54), composer4, 12582912, 120);
            composerStartRestartGroup = composer4;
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda47
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return ChatScreenKt.EmptyChatWelcome$lambda$1(str, z, function1, function0, function2, i, (Composer) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyChatWelcome$lambda$0$1$0$0$0(Function1 function1, String str) {
        function1.invoke(str);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit EmptyChatWelcome$lambda$0$1$0$1(RadinExtraColors radinExtraColors, ImageVector imageVector, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1132@55731L693:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1436664343, i, -1, "com.example.ui.screens.EmptyChatWelcome.<anonymous>.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1132)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(14.0f));
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(12.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 320728950, "C1137@56024L91,1140@56239L10,1141@56312L11,1138@56140L262:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(imageVector, (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            TextKt.m3156TextNvy7gAk(str, null, MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 2, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyMedium(), composer, 0, 24576, 114682);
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
    public static final Unit EmptyChatWelcome$lambda$0$2$0(RadinExtraColors radinExtraColors, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1162@57019L511:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(94643020, i, -1, "com.example.ui.screens.EmptyChatWelcome.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1162)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 1214378326, "C1167@57291L113,1168@57468L10,1168@57425L87:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer, 432, 0);
            TextKt.m3156TextNvy7gAk("RADIN CREATE", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 6, 0, 131066);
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
    public static final Unit EmptyChatWelcome$lambda$0$2$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1180@57951L493:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1467447477, i, -1, "com.example.ui.screens.EmptyChatWelcome.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1180)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(10.0f));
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
            ComposerKt.sourceInformationMarkerStart(composer, 837066271, "C1185@58223L90,1186@58404L10,1186@58334L92:ChatScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(GraphicEqKt.getGraphicEq(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), 0L, composer, 432, 8);
            TextKt.m3156TextNvy7gAk(z ? "مکالمه صوتی" : "Live Voice", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 0, 0, 131070);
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
    public static final void UserMessageBubble(final MessageEntity messageEntity, final boolean z, final Function0<Unit> function0, Composer composer, final int i) {
        int i2;
        Composer composerStartRestartGroup = composer.startRestartGroup(1646941708);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(UserMessageBubble)N(message,isFa,onEdit)1199@58629L7,1200@58641L2190:ChatScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(messageEntity) : composerStartRestartGroup.changedInstance(messageEntity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 256 : 128;
        }
        if (!composerStartRestartGroup.shouldExecute((i2 & 147) != 146, i2 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1646941708, i2, -1, "com.example.ui.screens.UserMessageBubble (ChatScreen.kt:1198)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Horizontal end = Alignment.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), end, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -583346186, "C1206@58844L11,1210@59056L1439,1204@58754L1741,1241@60533L292,1241@60504L321:ChatScreen.kt#2thlc2");
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.m1121widthInVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m8124constructorimpl(310.0f), 1, null), Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8904getSubtleBorder0d7_KjU(), 0.5f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(22.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(22.0f)), MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getSurfaceContainerHigh(), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1193335077, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda21
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.UserMessageBubble$lambda$0$0(messageEntity, radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12582912, 120);
            IconButtonKt.IconButton(function0, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-759507720, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda23
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.UserMessageBubble$lambda$0$1(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i2 >> 6) & 14) | 1572864, 62);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda24
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.UserMessageBubble$lambda$1(messageEntity, z, function0, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit UserMessageBubble$lambda$0$0(MessageEntity messageEntity, RadinExtraColors radinExtraColors, Composer composer, int i) {
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C1211@59070L1415:ChatScreen.kt#2thlc2");
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1193335077, i, -1, "com.example.ui.screens.UserMessageBubble.<anonymous>.<anonymous> (ChatScreen.kt:1211)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(12.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM1048paddingVpY3zN4);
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1910648661, "C1236@60367L10,1237@60431L11,1234@60278L193:ChatScreen.kt#2thlc2");
            String attachmentName = messageEntity.getAttachmentName();
            if (attachmentName != null && !StringsKt.isBlank(attachmentName)) {
                composer2.startReplaceGroup(1910705979);
                ComposerKt.sourceInformation(composer2, "1213@59229L1014");
                Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
                Modifier modifierM1051paddingqDBjuR0$default = PaddingKt.m1051paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(6.0f), 7, null);
                ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerVertically, composer2, 54);
                ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1051paddingqDBjuR0$default);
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
                ComposerKt.sourceInformationMarkerStart(composer2, -1425304384, "C1218@59498L381,1227@60019L10,1225@59904L317:ChatScreen.kt#2thlc2");
                String attachmentMime = messageEntity.getAttachmentMime();
                IconKt.m2604Iconww6aTOc((attachmentMime == null || !StringsKt.startsWith$default(attachmentMime, "image/", false, 2, (Object) null)) ? AttachFileKt.getAttachFile(Icons.Outlined.INSTANCE) : ImageKt.getImage(Icons.Outlined.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), radinExtraColors.m8900getAccent0d7_KjU(), composer2, 432, 0);
                TextKt.m3156TextNvy7gAk(messageEntity.getAttachmentName(), null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, TextOverflow.INSTANCE.m8060getEllipsisgIe3tQ8(), false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getLabelSmall(), composer, 0, 24960, 110586);
                composer2 = composer;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endReplaceGroup();
            } else {
                composer2.startReplaceGroup(1911698289);
                composer2.endReplaceGroup();
            }
            TextKt.m3156TextNvy7gAk(messageEntity.getText(), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyLarge(), composer, 0, 0, 131066);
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
    public static final Unit UserMessageBubble$lambda$0$1(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1245@60723L11,1242@60547L268:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-759507720, i, -1, "com.example.ui.screens.UserMessageBubble.<anonymous>.<anonymous> (ChatScreen.kt:1242)");
            }
            IconKt.m2604Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), z ? "ویرایش پیام" : "Edit message", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void AssistantMessageBlock(final MessageEntity messageEntity, final boolean z, final boolean z2, final Function0<Unit> function0, final Function0<Unit> function1, final Function0<Unit> function2, final Function0<Unit> function3, final Function0<Unit> function4, final Function0<Unit> function5, Composer composer, final int i) {
        int i2;
        Composer composer2;
        Composer composerStartRestartGroup = composer.startRestartGroup(58197016);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AssistantMessageBlock)N(message,isFa,isSpeaking,onCopy,onShare,onSpeak,onLike,onDislike,onRegenerate)1264@61146L7,1265@61158L2829:ChatScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i2 = ((i & 8) == 0 ? composerStartRestartGroup.changed(messageEntity) : composerStartRestartGroup.changedInstance(messageEntity) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 48) == 0) {
            i2 |= composerStartRestartGroup.changed(z) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i2 |= composerStartRestartGroup.changed(z2) ? 256 : 128;
        }
        if ((i & 3072) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function0) ? 2048 : 1024;
        }
        if ((i & 24576) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function1) ? 16384 : 8192;
        }
        if ((196608 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function2) ? 131072 : 65536;
        }
        if ((i & 1572864) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function3) ? 1048576 : 524288;
        }
        if ((12582912 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function4) ? 8388608 : 4194304;
        }
        if ((100663296 & i) == 0) {
            i2 |= composerStartRestartGroup.changedInstance(function5) ? 67108864 : GroupFlagsKt.HasAuxSlotFlag;
        }
        if (!composerStartRestartGroup.shouldExecute((38347923 & i2) != 38347922, i2 & 1)) {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(58197016, i2, -1, "com.example.ui.screens.AssistantMessageBlock (ChatScreen.kt:1263)");
            }
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            int i3 = i2;
            CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -146341960, "C1269@61284L37,1272@61386L2595:ChatScreen.kt#2thlc2");
            MarkdownRendererKt.MarkdownText(messageEntity.getText(), null, composerStartRestartGroup, 0, 2);
            Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            Arrangement.Horizontal start = Arrangement.INSTANCE.getStart();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(start, centerVertically, composerStartRestartGroup, 54);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2098454732, "C1277@61607L311,1277@61578L340,1285@61960L385,1285@61931L414,1293@62390L413,1293@62358L445,1301@62846L399,1301@62816L429,1309@63288L315,1309@63258L345,1317@63651L320,1317@63616L355:ChatScreen.kt#2thlc2");
            composer2 = composerStartRestartGroup;
            IconButtonKt.IconButton(function0, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(622995104, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda14
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 9) & 14) | 1572864, 62);
            IconButtonKt.IconButton(function3, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-972276599, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda15
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$1(messageEntity, radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 18) & 14) | 1572864, 62);
            IconButtonKt.IconButton(function4, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1366543784, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda16
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$2(messageEntity, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 21) & 14) | 1572864, 62);
            IconButtonKt.IconButton(function2, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-589603129, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda17
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$3(z2, z, radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 15) & 14) | 1572864, 62);
            IconButtonKt.IconButton(function1, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(1749217254, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda18
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$4(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 12) & 14) | 1572864, 62);
            IconButtonKt.IconButton(function5, null, false, null, null, null, ComposableLambdaKt.rememberComposableLambda(-206929659, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda19
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$0$0$5(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, ((i3 >> 24) & 14) | 1572864, 62);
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
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda20
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.AssistantMessageBlock$lambda$1(messageEntity, z, z2, function0, function1, function2, function3, function4, function5, i, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$0(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1281@61804L11,1278@61625L279:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(622995104, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1278)");
            }
            IconKt.m2604Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Outlined.INSTANCE), z ? "کپی" : "Copy", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$1(MessageEntity messageEntity, RadinExtraColors radinExtraColors, Composer composer, int i) {
        long onSurfaceVariant;
        ComposerKt.sourceInformation(composer, "C1286@61978L353:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-972276599, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1286)");
            }
            ImageVector thumbUp = messageEntity.getReaction() == 1 ? ThumbUpKt.getThumbUp(Icons.Rounded.INSTANCE) : androidx.compose.material.icons.outlined.ThumbUpKt.getThumbUp(Icons.Outlined.INSTANCE);
            if (messageEntity.getReaction() == 1) {
                composer.startReplaceGroup(1945066735);
                composer.endReplaceGroup();
                onSurfaceVariant = radinExtraColors.m8900getAccent0d7_KjU();
            } else {
                composer.startReplaceGroup(1945067961);
                ComposerKt.sourceInformation(composer, "1289@62231L11");
                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant();
                composer.endReplaceGroup();
            }
            IconKt.m2604Iconww6aTOc(thumbUp, "Like", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), onSurfaceVariant, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$2(MessageEntity messageEntity, Composer composer, int i) {
        long onSurfaceVariant;
        ComposerKt.sourceInformation(composer, "C1294@62408L381:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1366543784, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1294)");
            }
            ImageVector thumbDown = messageEntity.getReaction() == -1 ? ThumbDownKt.getThumbDown(Icons.Rounded.INSTANCE) : androidx.compose.material.icons.outlined.ThumbDownKt.getThumbDown(Icons.Outlined.INSTANCE);
            if (messageEntity.getReaction() == -1) {
                composer.startReplaceGroup(-1011407379);
                ComposerKt.sourceInformation(composer, "1297@62652L11");
                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError();
            } else {
                composer.startReplaceGroup(-1011406184);
                ComposerKt.sourceInformation(composer, "1297@62689L11");
                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant();
            }
            composer.endReplaceGroup();
            IconKt.m2604Iconww6aTOc(thumbDown, "Dislike", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), onSurfaceVariant, composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$3(boolean z, boolean z2, RadinExtraColors radinExtraColors, Composer composer, int i) {
        long onSurfaceVariant;
        ComposerKt.sourceInformation(composer, "C1302@62864L367:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-589603129, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1302)");
            }
            Icons.Outlined outlined = Icons.Outlined.INSTANCE;
            ImageVector stopCircle = z ? StopCircleKt.getStopCircle(outlined) : VolumeUpKt.getVolumeUp(outlined);
            String str = z2 ? "پخش صدا" : "Read aloud";
            if (z) {
                composer.startReplaceGroup(327084397);
                composer.endReplaceGroup();
                onSurfaceVariant = radinExtraColors.m8900getAccent0d7_KjU();
            } else {
                composer.startReplaceGroup(327085623);
                ComposerKt.sourceInformation(composer, "1305@63131L11");
                onSurfaceVariant = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant();
                composer.endReplaceGroup();
            }
            IconKt.m2604Iconww6aTOc(stopCircle, str, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(19.0f)), onSurfaceVariant, composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$4(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1313@63489L11,1310@63306L283:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1749217254, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1310)");
            }
            IconKt.m2604Iconww6aTOc(ShareKt.getShare(Icons.Outlined.INSTANCE), z ? "اشتراک\u200cگذاری" : "Share", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AssistantMessageBlock$lambda$0$0$5(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C1321@63857L11,1318@63669L288:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-206929659, i, -1, "com.example.ui.screens.AssistantMessageBlock.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:1318)");
            }
            IconKt.m2604Iconww6aTOc(RefreshKt.getRefresh(Icons.Outlined.INSTANCE), z ? "تولید مجدد" : "Regenerate", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 384, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinSettings ChatScreen$lambda$0(State<RadinSettings> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final List<MessageEntity> ChatScreen$lambda$1(State<? extends List<MessageEntity>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$2(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final String ChatScreen$lambda$3(State<String> state) {
        return state.getValue();
    }

    private static final String ChatScreen$lambda$4(State<String> state) {
        return state.getValue();
    }

    private static final PendingAttachment ChatScreen$lambda$5(State<PendingAttachment> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final MessageEntity ChatScreen$lambda$6(State<MessageEntity> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean ChatScreen$lambda$7(State<Boolean> state) {
        return state.getValue().booleanValue();
    }

    private static final DualModelQuotaSnapshot ChatScreen$lambda$8(State<DualModelQuotaSnapshot> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final RadinPersonality ChatScreen$lambda$9(State<RadinPersonality> state) {
        return state.getValue();
    }

    private static final List<RadinPersonality> ChatScreen$lambda$10(State<? extends List<RadinPersonality>> state) {
        return state.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ChatScreen$lambda$35$0$3(final RadinViewModel radinViewModel, final State state, final boolean z, AnimatedVisibilityScope AnimatedVisibility, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
        ComposerKt.sourceInformation(composer, "C480@23995L11,484@24203L736,478@23889L1050:ChatScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1432570384, i, -1, "com.example.ui.screens.ChatScreen.<anonymous>.<anonymous>.<anonymous> (ChatScreen.kt:478)");
            }
            SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1048paddingVpY3zN4(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(4.0f)), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(851414901, true, new Function2() { // from class: com.example.ui.screens.ChatScreenKt$$ExternalSyntheticLambda86
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ChatScreenKt.ChatScreen$lambda$35$0$3$0(radinViewModel, state, z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582918, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
