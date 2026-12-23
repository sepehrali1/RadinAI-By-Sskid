package com.example.ui.screens;

import android.content.Context;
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
import androidx.compose.material.icons.rounded.AutoAwesomeKt;
import androidx.compose.material.icons.rounded.BoltKt;
import androidx.compose.material.icons.rounded.CloudDoneKt;
import androidx.compose.material.icons.rounded.KeyKt;
import androidx.compose.material.icons.rounded.PaletteKt;
import androidx.compose.material3.ButtonColors;
import androidx.compose.material3.ButtonDefaults;
import androidx.compose.material3.ButtonKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.OutlinedTextFieldDefaults;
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
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.TestTagKt;
import androidx.compose.ui.res.PainterResources_androidKt;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.text.style.TextAlign;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.TextUnitKt;
import androidx.credentials.CredentialManager;
import androidx.window.core.layout.WindowSizeClass;
import com.example.R;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import com.example.util.GoogleAuthHelperKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.CoroutineScope;

/* JADX INFO: compiled from: AuthScreen.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001ac\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00010\u00072\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00010\t2\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00010\tH\u0007b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0002\u0010\u000b\u001aC\u0010\u0010\u001a\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\u0016\u001a\u00020\u0017H\u0003b\u0002\b\fb\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a²\u0006\n\u0010\u001b\u001a\u00020\u0003X\u008a\u008e\u0002²\u0006\f\u0010\u001c\u001a\u0004\u0018\u00010\u0005X\u008a\u008e\u0002²\u0006\n\u0010\u001d\u001a\u00020\u0005X\u008a\u008e\u0002"}, d2 = {"AuthScreen", "", "isFa", "", "initialReferralCode", "", "onSavePendingReferral", "Lkotlin/Function1;", "onToggleLanguage", "Lkotlin/Function0;", "onAuthSuccess", "(ZLjava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "AuthBadge", "icon", "Landroidx/compose/ui/graphics/vector/ImageVector;", "label", "accent", "Landroidx/compose/ui/graphics/Color;", "modifier", "Landroidx/compose/ui/Modifier;", "AuthBadge-cf5BqRc", "(Landroidx/compose/ui/graphics/vector/ImageVector;Ljava/lang/String;JLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "app", "isLoading", "errorMessage", "referralCode"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AuthScreenKt {
    static final Unit AuthBadge_cf5BqRc$lambda$1(ImageVector imageVector, String str, long j, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8700AuthBadgecf5BqRc(imageVector, str, j, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit AuthScreen$lambda$13(boolean z, String str, Function1 function1, Function0 function0, Function0 function2, int i, int i2, Composer composer, int i3) {
        AuthScreen(z, str, function1, function0, function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$0$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0461  */
    /* JADX WARN: Code duplicated, block: B:103:0x046d  */
    /* JADX WARN: Code duplicated, block: B:104:0x0471  */
    /* JADX WARN: Code duplicated, block: B:107:0x050c  */
    /* JADX WARN: Code duplicated, block: B:110:0x0518  */
    /* JADX WARN: Code duplicated, block: B:111:0x051c  */
    /* JADX WARN: Code duplicated, block: B:114:0x06f9  */
    /* JADX WARN: Code duplicated, block: B:115:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:118:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:121:0x07b3  */
    /* JADX WARN: Code duplicated, block: B:122:0x07b7  */
    /* JADX WARN: Code duplicated, block: B:125:0x080c  */
    /* JADX WARN: Code duplicated, block: B:126:0x080f  */
    /* JADX WARN: Code duplicated, block: B:129:0x0834  */
    /* JADX WARN: Code duplicated, block: B:130:0x0837  */
    /* JADX WARN: Code duplicated, block: B:133:0x085d  */
    /* JADX WARN: Code duplicated, block: B:134:0x0860  */
    /* JADX WARN: Code duplicated, block: B:137:0x0967  */
    /* JADX WARN: Code duplicated, block: B:138:0x0972  */
    /* JADX WARN: Code duplicated, block: B:141:0x0a01  */
    /* JADX WARN: Code duplicated, block: B:142:0x0a79  */
    /* JADX WARN: Code duplicated, block: B:145:0x0ae0  */
    /* JADX WARN: Code duplicated, block: B:146:0x0ae2  */
    /* JADX WARN: Code duplicated, block: B:149:0x0afe  */
    /* JADX WARN: Code duplicated, block: B:150:0x0b00  */
    /* JADX WARN: Code duplicated, block: B:153:0x0b08  */
    /* JADX WARN: Code duplicated, block: B:157:0x0b17  */
    /* JADX WARN: Code duplicated, block: B:160:0x0b6f  */
    /* JADX WARN: Code duplicated, block: B:161:0x0b72  */
    /* JADX WARN: Code duplicated, block: B:164:0x0bf1  */
    /* JADX WARN: Code duplicated, block: B:166:0x0bf9  */
    /* JADX WARN: Code duplicated, block: B:169:0x0c04  */
    /* JADX WARN: Code duplicated, block: B:171:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:23:0x0051  */
    /* JADX WARN: Code duplicated, block: B:24:0x0054  */
    /* JADX WARN: Code duplicated, block: B:26:0x0058  */
    /* JADX WARN: Code duplicated, block: B:28:0x0060  */
    /* JADX WARN: Code duplicated, block: B:29:0x0063  */
    /* JADX WARN: Code duplicated, block: B:34:0x006d  */
    /* JADX WARN: Code duplicated, block: B:36:0x0073  */
    /* JADX WARN: Code duplicated, block: B:37:0x0076  */
    /* JADX WARN: Code duplicated, block: B:41:0x007f  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:44:0x0087  */
    /* JADX WARN: Code duplicated, block: B:48:0x0090  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:52:0x009b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:53:0x009d  */
    /* JADX WARN: Code duplicated, block: B:54:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:57:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:59:0x00b8  */
    /* JADX WARN: Code duplicated, block: B:61:0x00c8  */
    /* JADX WARN: Code duplicated, block: B:64:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:67:0x0109  */
    /* JADX WARN: Code duplicated, block: B:70:0x0130  */
    /* JADX WARN: Code duplicated, block: B:73:0x0165  */
    /* JADX WARN: Code duplicated, block: B:76:0x0189  */
    /* JADX WARN: Code duplicated, block: B:79:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:82:0x01d8  */
    /* JADX WARN: Code duplicated, block: B:83:0x01db  */
    /* JADX WARN: Code duplicated, block: B:86:0x01e5  */
    /* JADX WARN: Code duplicated, block: B:90:0x01f6  */
    /* JADX WARN: Code duplicated, block: B:93:0x02b7  */
    /* JADX WARN: Code duplicated, block: B:96:0x02c3  */
    /* JADX WARN: Code duplicated, block: B:97:0x02c7  */
    public static final void AuthScreen(final boolean z, String str, Function1<? super String, Unit> function1, final Function0<Unit> onToggleLanguage, final Function0<Unit> onAuthSuccess, Composer composer, final int i, final int i2) {
        int i3;
        String str2;
        int i4;
        Function1<? super String, Unit> function2;
        int i5;
        boolean z2;
        final String str3;
        final Function1<? super String, Unit> function3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        String str4;
        Function1<? super String, Unit> function4;
        Context context;
        Object objRememberedValue;
        final CoroutineScope coroutineScope;
        Object objRememberedValue2;
        CredentialManager credentialManager;
        Object objRememberedValue3;
        int i6;
        MutableState mutableState;
        Object objRememberedValue4;
        MutableState mutableState2;
        Object objRememberedValue5;
        MutableState mutableState3;
        Unit unit;
        int i7;
        boolean z3;
        boolean z4;
        CredentialManager credentialManager2;
        Context context2;
        MutableState mutableState4;
        String str5;
        Unit unit2;
        AuthScreenKt$AuthScreen$2$1 authScreenKt$AuthScreen$2$1;
        Function0<ComposeUiNode> constructor;
        final MutableState mutableState5;
        final Context context3;
        final CredentialManager credentialManager3;
        Function0<ComposeUiNode> constructor2;
        Function0<ComposeUiNode> constructor3;
        String str6;
        Function0<ComposeUiNode> constructor4;
        String str7;
        String str8;
        String str9;
        Object objRememberedValue6;
        final MutableState mutableState6;
        final MutableState mutableState7;
        MutableState mutableState8;
        boolean z5;
        boolean z6;
        boolean z7;
        Object objRememberedValue7;
        final boolean z8;
        final MutableState mutableState9;
        Function1<? super String, Unit> function5;
        String str10;
        Object objRememberedValue8;
        int i8;
        int i9;
        Intrinsics.checkNotNullParameter(onToggleLanguage, "onToggleLanguage");
        Intrinsics.checkNotNullParameter(onAuthSuccess, "onAuthSuccess");
        Composer composerStartRestartGroup = composer.startRestartGroup(-1187425312);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AuthScreen)N(isFa,initialReferralCode,onSavePendingReferral,onToggleLanguage,onAuthSuccess)72@3247L2,76@3351L7,77@3375L24,78@3428L46,79@3508L7,81@3538L34,82@3597L42,83@3664L48,85@3739L232,85@3718L253,95@3977L9842:AuthScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i10 = i2 & 2;
        if (i10 == 0) {
            if ((i & 48) == 0) {
                str2 = str;
                i3 |= composerStartRestartGroup.changed(str2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    function2 = function1;
                    if (composerStartRestartGroup.changedInstance(function2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i & 3072) == 0) {
                    if (composerStartRestartGroup.changedInstance(onToggleLanguage)) {
                        i9 = 2048;
                    } else {
                        i9 = 1024;
                    }
                    i3 |= i9;
                }
                if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changedInstance(onAuthSuccess)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i3 |= i8;
                }
                if ((i3 & 9363) != 9362) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                    composerStartRestartGroup.skipToGroupEnd();
                    str3 = str2;
                    function3 = function2;
                } else {
                    if (i10 != 0) {
                        str4 = "";
                    } else {
                        str4 = str2;
                    }
                    if (i4 != 0) {
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345579714, "CC(remember):AuthScreen.kt#9igjgp");
                        objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                        if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda8
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return AuthScreenKt.AuthScreen$lambda$0$0((String) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        function4 = (Function1) objRememberedValue8;
                    } else {
                        function4 = function2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1187425312, i3, -1, "com.example.ui.screens.AuthScreen (AuthScreen.kt:75)");
                    }
                    ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume = composerStartRestartGroup.consume(localContext);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    context = (Context) objConsume;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    coroutineScope = (CoroutineScope) objRememberedValue;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345585550, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue2 = CredentialManager.INSTANCE.create(context);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                    }
                    credentialManager = (CredentialManager) objRememberedValue2;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                    Object objConsume2 = composerStartRestartGroup.consume(localRadinColors);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume2;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345589058, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                    i6 = i3;
                    if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                    }
                    mutableState = (MutableState) objRememberedValue3;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345590954, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                    }
                    mutableState2 = (MutableState) objRememberedValue4;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345593104, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                    }
                    mutableState3 = (MutableState) objRememberedValue5;
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    unit = Unit.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345595688, "CC(remember):AuthScreen.kt#9igjgp");
                    boolean zChangedInstance = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(credentialManager) | composerStartRestartGroup.changedInstance(coroutineScope);
                    i7 = i6 & 57344;
                    if (i7 == 16384) {
                        z3 = true;
                    } else {
                        z3 = false;
                    }
                    z4 = zChangedInstance | z3;
                    Object objRememberedValue9 = composerStartRestartGroup.rememberedValue();
                    if (!z4 || objRememberedValue9 == Composer.INSTANCE.getEmpty()) {
                        credentialManager2 = credentialManager;
                        context2 = context;
                        mutableState4 = mutableState2;
                        str5 = "CC(remember):AuthScreen.kt#9igjgp";
                        unit2 = unit;
                        authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                        composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
                    } else {
                        str5 = "CC(remember):AuthScreen.kt#9igjgp";
                        authScreenKt$AuthScreen$2$1 = objRememberedValue9;
                        unit2 = unit;
                        context2 = context;
                        mutableState4 = mutableState2;
                        credentialManager2 = credentialManager;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) authScreenKt$AuthScreen$2$1, composerStartRestartGroup, 6);
                    Modifier modifierBackground$default = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278322706L)), Color.m5302boximpl(ColorKt.Color(4278521120L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2103810495, "C105@4264L64,104@4235L382,114@4626L466,136@5313L21,130@5102L8711:AuthScreen.kt#2thlc2");
                    mutableState5 = mutableState4;
                    String str11 = str4;
                    context3 = context2;
                    credentialManager3 = credentialManager2;
                    String str12 = str5;
                    ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.radin_auth_banner_1798013592200, composerStartRestartGroup, 0), "RADIN BOT Blue Neon Panther", boxScopeInstance.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.55f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 221232, 72);
                    BoxKt.Box(BackgroundKt.background$default(boxScopeInstance.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(Color.INSTANCE.m5347getTransparent0d7_KjU()), Color.m5302boximpl(ColorKt.Color(2852457760L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                    Modifier modifierAlign = boxScopeInstance.align(SizeKt.m1121widthInVpY3zN4$default(PaddingKt.m1048paddingVpY3zN4(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)))), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(24.0f), Dp.m8124constructorimpl(16.0f)), 0.0f, Dp.m8124constructorimpl(520.0f), 1, null), Alignment.INSTANCE.getCenter());
                    Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                    MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally, composerStartRestartGroup, 48);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlign);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1336176532, "C142@5568L907,164@6489L38,168@6621L10,166@6541L316,175@6870L40,178@7020L10,176@6923L296,184@7232L41,190@7604L10,185@7286L443,195@7743L41,197@7798L938,221@8750L41,247@9854L310,226@8982L21,228@9064L211,234@9307L242,240@9581L220,224@8893L1462,260@10369L41,304@12113L136,281@11170L812,312@12427L839,280@11136L2130,333@13280L41,339@13625L10,334@13334L415,343@13762L41:AuthScreen.kt#2thlc2");
                    Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.Horizontal end = Arrangement.INSTANCE.getEnd();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(end, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default);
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
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1122510920, "C154@6130L331,146@5714L747:AuthScreen.kt#2thlc2");
                    SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, onToggleLanguage, 15, null), "auth_language_toggle"), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(146211909, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda9
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                    TextKt.m3156TextNvy7gAk("RADIN BOT", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getDisplayLarge(), 0L, TextUnitKt.getSp(36), null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777053, null), composerStartRestartGroup, 390, 0, 131066);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
                    TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(1.6d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777055, null), composerStartRestartGroup, 6, 0, 131066);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                    if (z) {
                        str6 = "دستیار هوش مصنوعی چندمنظوره و استودیوی خلاقیت با موتور واقعی Gemini و همگام\u200cسازی امن ابری.";
                    } else {
                        str6 = "Ultimate AI assistant and creative studio powered by Gemini with secure cloud sync.";
                    }
                    TextKt.m3156TextNvy7gAk(str6, null, ColorKt.Color(4290233823L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 384, 0, 130042);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), composerStartRestartGroup, 6);
                    Modifier modifierFillMaxWidth$default2 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                    Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                    MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default2);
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
                    Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                    RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -353941764, "C201@7956L240,207@8213L247,213@8477L245:AuthScreen.kt#2thlc2");
                    ImageVector bolt = BoltKt.getBolt(Icons.Rounded.INSTANCE);
                    if (z) {
                        str7 = "سرعت سه\u200cگانه";
                    } else {
                        str7 = "3x Speed";
                    }
                    m8700AuthBadgecf5BqRc(bolt, str7, radinExtraColors.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                    ImageVector palette = PaletteKt.getPalette(Icons.Rounded.INSTANCE);
                    if (z) {
                        str8 = "استودیو ۷ ابزار";
                    } else {
                        str8 = "7 Studios";
                    }
                    m8700AuthBadgecf5BqRc(palette, str8, radinExtraColors.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                    ImageVector cloudDone = CloudDoneKt.getCloudDone(Icons.Rounded.INSTANCE);
                    if (z) {
                        str9 = "همگام ابری";
                    } else {
                        str9 = "Cloud Sync";
                    }
                    m8700AuthBadgecf5BqRc(cloudDone, str9, radinExtraColors.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    composerStartRestartGroup.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, 6);
                    String strAuthScreen$lambda$9 = AuthScreen$lambda$9(mutableState3);
                    TextFieldColors textFieldColorsM2792colors0hiis_0 = OutlinedTextFieldDefaults.INSTANCE.m2792colors0hiis_0(Color.INSTANCE.m5349getWhite0d7_KjU(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, radinExtraColors.m8900getAccent0d7_KjU(), 0L, null, radinExtraColors.m8900getAccent0d7_KjU(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 0, 0, 3072, 2147477244, 4095);
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                    Modifier modifierTestTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "auth_referral_input");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757911815, str12);
                    objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                        mutableState6 = mutableState3;
                        objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda10
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AuthScreenKt.AuthScreen$lambda$12$0$2$0(mutableState6, (String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                    } else {
                        mutableState6 = mutableState3;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    mutableState7 = mutableState6;
                    OutlinedTextFieldKt.OutlinedTextField(strAuthScreen$lambda$9, (Function1<? super String, Unit>) objRememberedValue6, modifierTestTag, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-411549174, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda11
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-242297589, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda12
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$4(z, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-73046004, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda13
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$5(radinExtraColors, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_4, textFieldColorsM2792colors0hiis_0, composerStartRestartGroup, 114819504, 12582912, 0, 1965624);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                    if (AuthScreen$lambda$6(mutableState5) != null) {
                        composerStartRestartGroup.startReplaceGroup(1340801886);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "265@10574L11,269@10761L347,263@10468L640");
                        RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_5 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f));
                        long jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null);
                        ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-467803538, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda14
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return AuthScreenKt.AuthScreen$lambda$12$0$6(mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        }, composerStartRestartGroup, 54);
                        mutableState8 = mutableState5;
                        SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1051paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(14.0f), 7, null), roundedCornerShapeM1377RoundedCornerShape0680j_5, jM5311copywmQWz5c$default, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda, composerStartRestartGroup, 12582918, 120);
                        composerStartRestartGroup.endReplaceGroup();
                    } else {
                        mutableState8 = mutableState5;
                        composerStartRestartGroup.startReplaceGroup(1341430814);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    boolean z9 = !AuthScreen$lambda$3(mutableState);
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_6 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                    ButtonColors buttonColorsM2207buttonColorsro_MJ88 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
                    Modifier modifierTestTag2 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(56.0f)), "google_sign_in_button");
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757841008, str12);
                    if ((i6 & 896) == 256) {
                        z5 = true;
                    } else {
                        z5 = false;
                    }
                    boolean zChangedInstance2 = composerStartRestartGroup.changedInstance(context3) | z5 | composerStartRestartGroup.changedInstance(credentialManager3) | composerStartRestartGroup.changedInstance(coroutineScope);
                    if (i7 == 16384) {
                        z6 = true;
                    } else {
                        z6 = false;
                    }
                    z7 = zChangedInstance2 | z6;
                    objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                    if (!z7 || objRememberedValue7 == Composer.INSTANCE.getEmpty()) {
                        z8 = z;
                        final MutableState mutableState10 = mutableState8;
                        final Function1<? super String, Unit> function6 = function4;
                        mutableState9 = mutableState;
                        Function0 function0 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function6, context3, credentialManager3, coroutineScope, mutableState10, mutableState9, mutableState7, onAuthSuccess);
                            }
                        };
                        function5 = function6;
                        composerStartRestartGroup.updateRememberedValue(function0);
                        objRememberedValue7 = function0;
                    } else {
                        z8 = z;
                        function5 = function4;
                        mutableState9 = mutableState;
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag2, z9, roundedCornerShapeM1377RoundedCornerShape0680j_6, buttonColorsM2207buttonColorsro_MJ88, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-200389772, true, new Function3() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function3
                        public final Object invoke(Object obj, Object obj2, Object obj3) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$8(z8, mutableState9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                        }
                    }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                    if (z) {
                        str10 = "اطلاعات گفتگوها و پروژه\u200cهای شما فقط در حساب شخصی خودتان ذخیره می\u200cشود.";
                    } else {
                        str10 = "Your conversations and projects stay strictly private to your Google account.";
                    }
                    TextKt.m3156TextNvy7gAk(str10, null, ColorKt.Color(4286287274L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 384, 0, 130042);
                    composerStartRestartGroup = composerStartRestartGroup;
                    SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composerStartRestartGroup, 6);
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
                    function3 = function5;
                    str3 = str11;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda3
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$13(z, str3, function3, onToggleLanguage, onAuthSuccess, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            function2 = function1;
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onToggleLanguage)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onAuthSuccess)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                function3 = function2;
            } else {
                if (i10 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345579714, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AuthScreenKt.AuthScreen$lambda$0$0((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function4 = (Function1) objRememberedValue8;
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1187425312, i3, -1, "com.example.ui.screens.AuthScreen (AuthScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext2 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume3 = composerStartRestartGroup.consume(localContext2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume3;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345585550, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = CredentialManager.INSTANCE.create(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                credentialManager = (CredentialManager) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<RadinExtraColors> localRadinColors2 = ThemeKt.getLocalRadinColors();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume4 = composerStartRestartGroup.consume(localRadinColors2);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final RadinExtraColors radinExtraColors2 = (RadinExtraColors) objConsume4;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345589058, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                i6 = i3;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345590954, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345593104, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState3 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345595688, "CC(remember):AuthScreen.kt#9igjgp");
                boolean zChangedInstance3 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(credentialManager) | composerStartRestartGroup.changedInstance(coroutineScope);
                i7 = i6 & 57344;
                if (i7 == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChangedInstance3 | z3;
                Object objRememberedValue10 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    credentialManager2 = credentialManager;
                    context2 = context;
                    mutableState4 = mutableState2;
                    str5 = "CC(remember):AuthScreen.kt#9igjgp";
                    unit2 = unit;
                    authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                    composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
                } else {
                    credentialManager2 = credentialManager;
                    context2 = context;
                    mutableState4 = mutableState2;
                    str5 = "CC(remember):AuthScreen.kt#9igjgp";
                    unit2 = unit;
                    authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                    composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) authScreenKt$AuthScreen$2$1, composerStartRestartGroup, 6);
                Modifier modifierBackground$default2 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278322706L)), Color.m5302boximpl(ColorKt.Color(4278521120L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode5 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap5 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier5 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default2);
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
                Updater.m4440setimpl(composerM4432constructorimpl5, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl5, currentCompositionLocalMap5, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl5, Integer.valueOf(iHashCode5), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl5, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl5, modifierMaterializeModifier5, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2103810495, "C105@4264L64,104@4235L382,114@4626L466,136@5313L21,130@5102L8711:AuthScreen.kt#2thlc2");
                mutableState5 = mutableState4;
                String str13 = str4;
                context3 = context2;
                credentialManager3 = credentialManager2;
                String str14 = str5;
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.radin_auth_banner_1798013592200, composerStartRestartGroup, 0), "RADIN BOT Blue Neon Panther", boxScopeInstance2.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.55f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 221232, 72);
                BoxKt.Box(BackgroundKt.background$default(boxScopeInstance2.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(Color.INSTANCE.m5347getTransparent0d7_KjU()), Color.m5302boximpl(ColorKt.Color(2852457760L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                Modifier modifierAlign2 = boxScopeInstance2.align(SizeKt.m1121widthInVpY3zN4$default(PaddingKt.m1048paddingVpY3zN4(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)))), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(24.0f), Dp.m8124constructorimpl(16.0f)), 0.0f, Dp.m8124constructorimpl(520.0f), 1, null), Alignment.INSTANCE.getCenter());
                Alignment.Horizontal centerHorizontally2 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy2 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally2, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode6 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap6 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier6 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlign2);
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
                Composer composerM4432constructorimpl6 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl6, measurePolicyColumnMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl6, currentCompositionLocalMap6, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl6, Integer.valueOf(iHashCode6), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl6, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl6, modifierMaterializeModifier6, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance2 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1336176532, "C142@5568L907,164@6489L38,168@6621L10,166@6541L316,175@6870L40,178@7020L10,176@6923L296,184@7232L41,190@7604L10,185@7286L443,195@7743L41,197@7798L938,221@8750L41,247@9854L310,226@8982L21,228@9064L211,234@9307L242,240@9581L220,224@8893L1462,260@10369L41,304@12113L136,281@11170L812,312@12427L839,280@11136L2130,333@13280L41,339@13625L10,334@13334L415,343@13762L41:AuthScreen.kt#2thlc2");
                Modifier modifierFillMaxWidth$default3 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal end2 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy3 = RowKt.rowMeasurePolicy(end2, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode7 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap7 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier7 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default3);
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
                Composer composerM4432constructorimpl7 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl7, measurePolicyRowMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl7, currentCompositionLocalMap7, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl7, Integer.valueOf(iHashCode7), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl7, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl7, modifierMaterializeModifier7, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance3 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1122510920, "C154@6130L331,146@5714L747:AuthScreen.kt#2thlc2");
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors2.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, onToggleLanguage, 15, null), "auth_language_toggle"), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(146211909, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance2, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                TextKt.m3156TextNvy7gAk("RADIN BOT", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getDisplayLarge(), 0L, TextUnitKt.getSp(36), null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777053, null), composerStartRestartGroup, 390, 0, 131066);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
                TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors2.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(1.6d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777055, null), composerStartRestartGroup, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (z) {
                    str6 = "دستیار هوش مصنوعی چندمنظوره و استودیوی خلاقیت با موتور واقعی Gemini و همگام\u200cسازی امن ابری.";
                } else {
                    str6 = "Ultimate AI assistant and creative studio powered by Gemini with secure cloud sync.";
                }
                TextKt.m3156TextNvy7gAk(str6, null, ColorKt.Color(4290233823L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 384, 0, 130042);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default4 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_5 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy4 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_5, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode8 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap8 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier8 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default4);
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
                Composer composerM4432constructorimpl8 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl8, measurePolicyRowMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl8, currentCompositionLocalMap8, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl8, Integer.valueOf(iHashCode8), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl8, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl8, modifierMaterializeModifier8, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance4 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -353941764, "C201@7956L240,207@8213L247,213@8477L245:AuthScreen.kt#2thlc2");
                ImageVector bolt2 = BoltKt.getBolt(Icons.Rounded.INSTANCE);
                if (z) {
                    str7 = "سرعت سه\u200cگانه";
                } else {
                    str7 = "3x Speed";
                }
                m8700AuthBadgecf5BqRc(bolt2, str7, radinExtraColors2.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ImageVector palette2 = PaletteKt.getPalette(Icons.Rounded.INSTANCE);
                if (z) {
                    str8 = "استودیو ۷ ابزار";
                } else {
                    str8 = "7 Studios";
                }
                m8700AuthBadgecf5BqRc(palette2, str8, radinExtraColors2.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ImageVector cloudDone2 = CloudDoneKt.getCloudDone(Icons.Rounded.INSTANCE);
                if (z) {
                    str9 = "همگام ابری";
                } else {
                    str9 = "Cloud Sync";
                }
                m8700AuthBadgecf5BqRc(cloudDone2, str9, radinExtraColors2.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, 6);
                String strAuthScreen$lambda$10 = AuthScreen$lambda$9(mutableState3);
                TextFieldColors textFieldColorsM2792colors0hiis_1 = OutlinedTextFieldDefaults.INSTANCE.m2792colors0hiis_0(Color.INSTANCE.m5349getWhite0d7_KjU(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, radinExtraColors2.m8900getAccent0d7_KjU(), 0L, null, radinExtraColors2.m8900getAccent0d7_KjU(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 0, 0, 3072, 2147477244, 4095);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_7 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                Modifier modifierTestTag3 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "auth_referral_input");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757911815, str14);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState3;
                    objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$2$0(mutableState6, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableState6 = mutableState3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState7 = mutableState6;
                OutlinedTextFieldKt.OutlinedTextField(strAuthScreen$lambda$10, (Function1<? super String, Unit>) objRememberedValue6, modifierTestTag3, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-411549174, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-242297589, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$4(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-73046004, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$5(radinExtraColors2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_7, textFieldColorsM2792colors0hiis_1, composerStartRestartGroup, 114819504, 12582912, 0, 1965624);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (AuthScreen$lambda$6(mutableState5) != null) {
                    composerStartRestartGroup.startReplaceGroup(1340801886);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "265@10574L11,269@10761L347,263@10468L640");
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_8 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f));
                    long jM5311copywmQWz5c$default2 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null);
                    ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-467803538, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$6(mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState8 = mutableState5;
                    SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1051paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(14.0f), 7, null), roundedCornerShapeM1377RoundedCornerShape0680j_8, jM5311copywmQWz5c$default2, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda2, composerStartRestartGroup, 12582918, 120);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    mutableState8 = mutableState5;
                    composerStartRestartGroup.startReplaceGroup(1341430814);
                    composerStartRestartGroup.endReplaceGroup();
                }
                boolean z10 = !AuthScreen$lambda$3(mutableState);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_9 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                ButtonColors buttonColorsM2207buttonColorsro_MJ89 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors2.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
                Modifier modifierTestTag4 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(56.0f)), "google_sign_in_button");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757841008, str14);
                if ((i6 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zChangedInstance4 = composerStartRestartGroup.changedInstance(context3) | z5 | composerStartRestartGroup.changedInstance(credentialManager3) | composerStartRestartGroup.changedInstance(coroutineScope);
                if (i7 == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChangedInstance4 | z6;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    z8 = z;
                    final MutableState mutableState11 = mutableState8;
                    final Function1 function7 = function4;
                    mutableState9 = mutableState;
                    Function0 function8 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function7, context3, credentialManager3, coroutineScope, mutableState11, mutableState9, mutableState7, onAuthSuccess);
                        }
                    };
                    function5 = function7;
                    composerStartRestartGroup.updateRememberedValue(function8);
                    objRememberedValue7 = function8;
                } else {
                    z8 = z;
                    final MutableState mutableState12 = mutableState8;
                    final Function1 function9 = function4;
                    mutableState9 = mutableState;
                    Function0 function10 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function9, context3, credentialManager3, coroutineScope, mutableState12, mutableState9, mutableState7, onAuthSuccess);
                        }
                    };
                    function5 = function9;
                    composerStartRestartGroup.updateRememberedValue(function10);
                    objRememberedValue7 = function10;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag4, z10, roundedCornerShapeM1377RoundedCornerShape0680j_9, buttonColorsM2207buttonColorsro_MJ89, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-200389772, true, new Function3() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$8(z8, mutableState9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (z) {
                    str10 = "اطلاعات گفتگوها و پروژه\u200cهای شما فقط در حساب شخصی خودتان ذخیره می\u200cشود.";
                } else {
                    str10 = "Your conversations and projects stay strictly private to your Google account.";
                }
                TextKt.m3156TextNvy7gAk(str10, null, ColorKt.Color(4286287274L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 384, 0, 130042);
                composerStartRestartGroup = composerStartRestartGroup;
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composerStartRestartGroup, 6);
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
                function3 = function5;
                str3 = str13;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$13(z, str3, function3, onToggleLanguage, onAuthSuccess, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        str2 = str;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                function2 = function1;
                if (composerStartRestartGroup.changedInstance(function2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i & 3072) == 0) {
                if (composerStartRestartGroup.changedInstance(onToggleLanguage)) {
                    i9 = 2048;
                } else {
                    i9 = 1024;
                }
                i3 |= i9;
            }
            if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changedInstance(onAuthSuccess)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i3 |= i8;
            }
            if ((i3 & 9363) != 9362) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
                composerStartRestartGroup.skipToGroupEnd();
                str3 = str2;
                function3 = function2;
            } else {
                if (i10 != 0) {
                    str4 = "";
                } else {
                    str4 = str2;
                }
                if (i4 != 0) {
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345579714, "CC(remember):AuthScreen.kt#9igjgp");
                    objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                    if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                        objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda8
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return AuthScreenKt.AuthScreen$lambda$0$0((String) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    function4 = (Function1) objRememberedValue8;
                } else {
                    function4 = function2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1187425312, i3, -1, "com.example.ui.screens.AuthScreen (AuthScreen.kt:75)");
                }
                ProvidableCompositionLocal<Context> localContext3 = AndroidCompositionLocals_androidKt.getLocalContext();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume5 = composerStartRestartGroup.consume(localContext3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                context = (Context) objConsume5;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                coroutineScope = (CoroutineScope) objRememberedValue;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345585550, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue2 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue2 = CredentialManager.INSTANCE.create(context);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
                }
                credentialManager = (CredentialManager) objRememberedValue2;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ProvidableCompositionLocal<RadinExtraColors> localRadinColors3 = ThemeKt.getLocalRadinColors();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
                Object objConsume6 = composerStartRestartGroup.consume(localRadinColors3);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                final RadinExtraColors radinExtraColors3 = (RadinExtraColors) objConsume6;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345589058, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue3 = composerStartRestartGroup.rememberedValue();
                i6 = i3;
                if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
                }
                mutableState = (MutableState) objRememberedValue3;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345590954, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue4 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
                }
                mutableState2 = (MutableState) objRememberedValue4;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345593104, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue5 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
                }
                mutableState3 = (MutableState) objRememberedValue5;
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                unit = Unit.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345595688, "CC(remember):AuthScreen.kt#9igjgp");
                boolean zChangedInstance5 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(credentialManager) | composerStartRestartGroup.changedInstance(coroutineScope);
                i7 = i6 & 57344;
                if (i7 == 16384) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                z4 = zChangedInstance5 | z3;
                Object objRememberedValue11 = composerStartRestartGroup.rememberedValue();
                if (z4) {
                    credentialManager2 = credentialManager;
                    context2 = context;
                    mutableState4 = mutableState2;
                    str5 = "CC(remember):AuthScreen.kt#9igjgp";
                    unit2 = unit;
                    authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                    composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
                } else {
                    credentialManager2 = credentialManager;
                    context2 = context;
                    mutableState4 = mutableState2;
                    str5 = "CC(remember):AuthScreen.kt#9igjgp";
                    unit2 = unit;
                    authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                    composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) authScreenKt$AuthScreen$2$1, composerStartRestartGroup, 6);
                Modifier modifierBackground$default3 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278322706L)), Color.m5302boximpl(ColorKt.Color(4278521120L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode9 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap9 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier9 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default3);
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
                Composer composerM4432constructorimpl9 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl9, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl9, currentCompositionLocalMap9, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl9, Integer.valueOf(iHashCode9), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl9, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl9, modifierMaterializeModifier9, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2103810495, "C105@4264L64,104@4235L382,114@4626L466,136@5313L21,130@5102L8711:AuthScreen.kt#2thlc2");
                mutableState5 = mutableState4;
                String str15 = str4;
                context3 = context2;
                credentialManager3 = credentialManager2;
                String str16 = str5;
                ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.radin_auth_banner_1798013592200, composerStartRestartGroup, 0), "RADIN BOT Blue Neon Panther", boxScopeInstance3.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.55f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 221232, 72);
                BoxKt.Box(BackgroundKt.background$default(boxScopeInstance3.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(Color.INSTANCE.m5347getTransparent0d7_KjU()), Color.m5302boximpl(ColorKt.Color(2852457760L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
                Modifier modifierAlign3 = boxScopeInstance3.align(SizeKt.m1121widthInVpY3zN4$default(PaddingKt.m1048paddingVpY3zN4(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)))), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(24.0f), Dp.m8124constructorimpl(16.0f)), 0.0f, Dp.m8124constructorimpl(520.0f), 1, null), Alignment.INSTANCE.getCenter());
                Alignment.Horizontal centerHorizontally3 = Alignment.INSTANCE.getCenterHorizontally();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
                MeasurePolicy measurePolicyColumnMeasurePolicy3 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally3, composerStartRestartGroup, 48);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode10 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap10 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier10 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlign3);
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
                Composer composerM4432constructorimpl10 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl10, measurePolicyColumnMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl10, currentCompositionLocalMap10, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl10, Integer.valueOf(iHashCode10), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl10, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl10, modifierMaterializeModifier10, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
                ColumnScopeInstance columnScopeInstance3 = ColumnScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1336176532, "C142@5568L907,164@6489L38,168@6621L10,166@6541L316,175@6870L40,178@7020L10,176@6923L296,184@7232L41,190@7604L10,185@7286L443,195@7743L41,197@7798L938,221@8750L41,247@9854L310,226@8982L21,228@9064L211,234@9307L242,240@9581L220,224@8893L1462,260@10369L41,304@12113L136,281@11170L812,312@12427L839,280@11136L2130,333@13280L41,339@13625L10,334@13334L415,343@13762L41:AuthScreen.kt#2thlc2");
                Modifier modifierFillMaxWidth$default5 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.Horizontal end3 = Arrangement.INSTANCE.getEnd();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy5 = RowKt.rowMeasurePolicy(end3, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode11 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap11 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier11 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default5);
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
                Composer composerM4432constructorimpl11 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl11, measurePolicyRowMeasurePolicy5, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl11, currentCompositionLocalMap11, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl11, Integer.valueOf(iHashCode11), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl11, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl11, modifierMaterializeModifier11, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance5 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1122510920, "C154@6130L331,146@5714L747:AuthScreen.kt#2thlc2");
                SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors3.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, onToggleLanguage, 15, null), "auth_language_toggle"), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(146211909, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda9
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance3, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
                TextKt.m3156TextNvy7gAk("RADIN BOT", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getDisplayLarge(), 0L, TextUnitKt.getSp(36), null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777053, null), composerStartRestartGroup, 390, 0, 131066);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
                TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors3.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(1.6d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777055, null), composerStartRestartGroup, 6, 0, 131066);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (z) {
                    str6 = "دستیار هوش مصنوعی چندمنظوره و استودیوی خلاقیت با موتور واقعی Gemini و همگام\u200cسازی امن ابری.";
                } else {
                    str6 = "Ultimate AI assistant and creative studio powered by Gemini with secure cloud sync.";
                }
                TextKt.m3156TextNvy7gAk(str6, null, ColorKt.Color(4290233823L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 384, 0, 130042);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), composerStartRestartGroup, 6);
                Modifier modifierFillMaxWidth$default6 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_6 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                MeasurePolicy measurePolicyRowMeasurePolicy6 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_6, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode12 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap12 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier12 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default6);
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
                Composer composerM4432constructorimpl12 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl12, measurePolicyRowMeasurePolicy6, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl12, currentCompositionLocalMap12, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl12, Integer.valueOf(iHashCode12), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl12, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl12, modifierMaterializeModifier12, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                RowScopeInstance rowScopeInstance6 = RowScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -353941764, "C201@7956L240,207@8213L247,213@8477L245:AuthScreen.kt#2thlc2");
                ImageVector bolt3 = BoltKt.getBolt(Icons.Rounded.INSTANCE);
                if (z) {
                    str7 = "سرعت سه\u200cگانه";
                } else {
                    str7 = "3x Speed";
                }
                m8700AuthBadgecf5BqRc(bolt3, str7, radinExtraColors3.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ImageVector palette3 = PaletteKt.getPalette(Icons.Rounded.INSTANCE);
                if (z) {
                    str8 = "استودیو ۷ ابزار";
                } else {
                    str8 = "7 Studios";
                }
                m8700AuthBadgecf5BqRc(palette3, str8, radinExtraColors3.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ImageVector cloudDone3 = CloudDoneKt.getCloudDone(Icons.Rounded.INSTANCE);
                if (z) {
                    str9 = "همگام ابری";
                } else {
                    str9 = "Cloud Sync";
                }
                m8700AuthBadgecf5BqRc(cloudDone3, str9, radinExtraColors3.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance6, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                composerStartRestartGroup.endNode();
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, 6);
                String strAuthScreen$lambda$11 = AuthScreen$lambda$9(mutableState3);
                TextFieldColors textFieldColorsM2792colors0hiis_2 = OutlinedTextFieldDefaults.INSTANCE.m2792colors0hiis_0(Color.INSTANCE.m5349getWhite0d7_KjU(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, radinExtraColors3.m8900getAccent0d7_KjU(), 0L, null, radinExtraColors3.m8900getAccent0d7_KjU(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 0, 0, 3072, 2147477244, 4095);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_10 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
                Modifier modifierTestTag5 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "auth_referral_input");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757911815, str16);
                objRememberedValue6 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                    mutableState6 = mutableState3;
                    objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda10
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$2$0(mutableState6, (String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
                } else {
                    mutableState6 = mutableState3;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                mutableState7 = mutableState6;
                OutlinedTextFieldKt.OutlinedTextField(strAuthScreen$lambda$11, (Function1<? super String, Unit>) objRememberedValue6, modifierTestTag5, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-411549174, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda11
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-242297589, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda12
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$4(z, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-73046004, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda13
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$5(radinExtraColors3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_10, textFieldColorsM2792colors0hiis_2, composerStartRestartGroup, 114819504, 12582912, 0, 1965624);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (AuthScreen$lambda$6(mutableState5) != null) {
                    composerStartRestartGroup.startReplaceGroup(1340801886);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "265@10574L11,269@10761L347,263@10468L640");
                    RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_11 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f));
                    long jM5311copywmQWz5c$default3 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null);
                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-467803538, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda14
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return AuthScreenKt.AuthScreen$lambda$12$0$6(mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    }, composerStartRestartGroup, 54);
                    mutableState8 = mutableState5;
                    SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1051paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(14.0f), 7, null), roundedCornerShapeM1377RoundedCornerShape0680j_11, jM5311copywmQWz5c$default3, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda3, composerStartRestartGroup, 12582918, 120);
                    composerStartRestartGroup.endReplaceGroup();
                } else {
                    mutableState8 = mutableState5;
                    composerStartRestartGroup.startReplaceGroup(1341430814);
                    composerStartRestartGroup.endReplaceGroup();
                }
                boolean z11 = !AuthScreen$lambda$3(mutableState);
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_12 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
                ButtonColors buttonColorsM2207buttonColorsro_MJ810 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors3.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
                Modifier modifierTestTag6 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(56.0f)), "google_sign_in_button");
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757841008, str16);
                if ((i6 & 896) == 256) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                boolean zChangedInstance6 = composerStartRestartGroup.changedInstance(context3) | z5 | composerStartRestartGroup.changedInstance(credentialManager3) | composerStartRestartGroup.changedInstance(coroutineScope);
                if (i7 == 16384) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                z7 = zChangedInstance6 | z6;
                objRememberedValue7 = composerStartRestartGroup.rememberedValue();
                if (z7) {
                    z8 = z;
                    final MutableState mutableState13 = mutableState8;
                    final Function1 function11 = function4;
                    mutableState9 = mutableState;
                    Function0 function12 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function11, context3, credentialManager3, coroutineScope, mutableState13, mutableState9, mutableState7, onAuthSuccess);
                        }
                    };
                    function5 = function11;
                    composerStartRestartGroup.updateRememberedValue(function12);
                    objRememberedValue7 = function12;
                } else {
                    z8 = z;
                    final MutableState mutableState14 = mutableState8;
                    final Function1 function13 = function4;
                    mutableState9 = mutableState;
                    Function0 function14 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function13, context3, credentialManager3, coroutineScope, mutableState14, mutableState9, mutableState7, onAuthSuccess);
                        }
                    };
                    function5 = function13;
                    composerStartRestartGroup.updateRememberedValue(function14);
                    objRememberedValue7 = function14;
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag6, z11, roundedCornerShapeM1377RoundedCornerShape0680j_12, buttonColorsM2207buttonColorsro_MJ810, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-200389772, true, new Function3() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function3
                    public final Object invoke(Object obj, Object obj2, Object obj3) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$8(z8, mutableState9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                    }
                }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
                if (z) {
                    str10 = "اطلاعات گفتگوها و پروژه\u200cهای شما فقط در حساب شخصی خودتان ذخیره می\u200cشود.";
                } else {
                    str10 = "Your conversations and projects stay strictly private to your Google account.";
                }
                TextKt.m3156TextNvy7gAk(str10, null, ColorKt.Color(4286287274L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 384, 0, 130042);
                composerStartRestartGroup = composerStartRestartGroup;
                SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composerStartRestartGroup, 6);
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
                function3 = function5;
                str3 = str15;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda3
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$13(z, str3, function3, onToggleLanguage, onAuthSuccess, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        function2 = function1;
        if ((i & 3072) == 0) {
            if (composerStartRestartGroup.changedInstance(onToggleLanguage)) {
                i9 = 2048;
            } else {
                i9 = 1024;
            }
            i3 |= i9;
        }
        if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changedInstance(onAuthSuccess)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i3 |= i8;
        }
        if ((i3 & 9363) != 9362) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z2, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
            str3 = str2;
            function3 = function2;
        } else {
            if (i10 != 0) {
                str4 = "";
            } else {
                str4 = str2;
            }
            if (i4 != 0) {
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345579714, "CC(remember):AuthScreen.kt#9igjgp");
                objRememberedValue8 = composerStartRestartGroup.rememberedValue();
                if (objRememberedValue8 == Composer.INSTANCE.getEmpty()) {
                    objRememberedValue8 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda8
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return AuthScreenKt.AuthScreen$lambda$0$0((String) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue8);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                function4 = (Function1) objRememberedValue8;
            } else {
                function4 = function2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1187425312, i3, -1, "com.example.ui.screens.AuthScreen (AuthScreen.kt:75)");
            }
            ProvidableCompositionLocal<Context> localContext4 = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume7 = composerStartRestartGroup.consume(localContext4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            context = (Context) objConsume7;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 773894976, "CC(rememberCoroutineScope)N(getContext)616@28039L68:Effects.kt#9igjgp");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 683736516, "CC(remember):Effects.kt#9igjgp");
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = EffectsKt.createCompositionCoroutineScope(EmptyCoroutineContext.INSTANCE, composerStartRestartGroup);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            coroutineScope = (CoroutineScope) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345585550, "CC(remember):AuthScreen.kt#9igjgp");
            objRememberedValue2 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue2 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue2 = CredentialManager.INSTANCE.create(context);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue2);
            }
            credentialManager = (CredentialManager) objRememberedValue2;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors4 = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume8 = composerStartRestartGroup.consume(localRadinColors4);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors4 = (RadinExtraColors) objConsume8;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345589058, "CC(remember):AuthScreen.kt#9igjgp");
            objRememberedValue3 = composerStartRestartGroup.rememberedValue();
            i6 = i3;
            if (objRememberedValue3 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue3 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(false, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue3);
            }
            mutableState = (MutableState) objRememberedValue3;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345590954, "CC(remember):AuthScreen.kt#9igjgp");
            objRememberedValue4 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue4 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue4 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(null, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue4);
            }
            mutableState2 = (MutableState) objRememberedValue4;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345593104, "CC(remember):AuthScreen.kt#9igjgp");
            objRememberedValue5 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue5 == Composer.INSTANCE.getEmpty()) {
                objRememberedValue5 = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(str4, null, 2, null);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue5);
            }
            mutableState3 = (MutableState) objRememberedValue5;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            unit = Unit.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1345595688, "CC(remember):AuthScreen.kt#9igjgp");
            boolean zChangedInstance7 = composerStartRestartGroup.changedInstance(context) | composerStartRestartGroup.changedInstance(credentialManager) | composerStartRestartGroup.changedInstance(coroutineScope);
            i7 = i6 & 57344;
            if (i7 == 16384) {
                z3 = true;
            } else {
                z3 = false;
            }
            z4 = zChangedInstance7 | z3;
            Object objRememberedValue12 = composerStartRestartGroup.rememberedValue();
            if (z4) {
                credentialManager2 = credentialManager;
                context2 = context;
                mutableState4 = mutableState2;
                str5 = "CC(remember):AuthScreen.kt#9igjgp";
                unit2 = unit;
                authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
            } else {
                credentialManager2 = credentialManager;
                context2 = context;
                mutableState4 = mutableState2;
                str5 = "CC(remember):AuthScreen.kt#9igjgp";
                unit2 = unit;
                authScreenKt$AuthScreen$2$1 = new AuthScreenKt$AuthScreen$2$1(context2, credentialManager2, coroutineScope, onAuthSuccess, null);
                composerStartRestartGroup.updateRememberedValue(authScreenKt$AuthScreen$2$1);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            EffectsKt.LaunchedEffect(unit2, (Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object>) authScreenKt$AuthScreen$2$1, composerStartRestartGroup, 6);
            Modifier modifierBackground$default4 = BackgroundKt.background$default(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278322706L)), Color.m5302boximpl(ColorKt.Color(4278521120L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
            MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(Alignment.INSTANCE.getTopStart(), false);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode13 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap13 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier13 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierBackground$default4);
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
            Updater.m4440setimpl(composerM4432constructorimpl13, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl13, currentCompositionLocalMap13, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl13, Integer.valueOf(iHashCode13), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl13, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl13, modifierMaterializeModifier13, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
            BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2103810495, "C105@4264L64,104@4235L382,114@4626L466,136@5313L21,130@5102L8711:AuthScreen.kt#2thlc2");
            mutableState5 = mutableState4;
            String str17 = str4;
            context3 = context2;
            credentialManager3 = credentialManager2;
            String str18 = str5;
            ImageKt.Image(PainterResources_androidKt.painterResource(R.drawable.radin_auth_banner_1798013592200, composerStartRestartGroup, 0), "RADIN BOT Blue Neon Panther", boxScopeInstance4.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), (Alignment) null, ContentScale.INSTANCE.getCrop(), 0.55f, (ColorFilter) null, composerStartRestartGroup, Painter.$stable | 221232, 72);
            BoxKt.Box(BackgroundKt.background$default(boxScopeInstance4.align(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(420.0f)), Alignment.INSTANCE.getTopCenter()), Brush.Companion.m5267verticalGradient8A3gB4$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(Color.INSTANCE.m5347getTransparent0d7_KjU()), Color.m5302boximpl(ColorKt.Color(2852457760L)), Color.m5302boximpl(ColorKt.Color(4278388498L))}), 0.0f, 0.0f, 0, 14, (Object) null), null, 0.0f, 6, null), composerStartRestartGroup, 0);
            Modifier modifierAlign4 = boxScopeInstance4.align(SizeKt.m1121widthInVpY3zN4$default(PaddingKt.m1048paddingVpY3zN4(ScrollKt.verticalScroll$default(WindowInsetsPadding_androidKt.imePadding(WindowInsetsPadding_androidKt.navigationBarsPadding(WindowInsetsPadding_androidKt.statusBarsPadding(SizeKt.fillMaxSize$default(Modifier.INSTANCE, 0.0f, 1, null)))), ScrollKt.rememberScrollState(0, composerStartRestartGroup, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(24.0f), Dp.m8124constructorimpl(16.0f)), 0.0f, Dp.m8124constructorimpl(520.0f), 1, null), Alignment.INSTANCE.getCenter());
            Alignment.Horizontal centerHorizontally4 = Alignment.INSTANCE.getCenterHorizontally();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy4 = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), centerHorizontally4, composerStartRestartGroup, 48);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode14 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap14 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier14 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierAlign4);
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
            Updater.m4440setimpl(composerM4432constructorimpl14, measurePolicyColumnMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl14, currentCompositionLocalMap14, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl14, Integer.valueOf(iHashCode14), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl14, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl14, modifierMaterializeModifier14, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2093002350, "C89@4557L9:Column.kt#2w3rfo");
            ColumnScopeInstance columnScopeInstance4 = ColumnScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1336176532, "C142@5568L907,164@6489L38,168@6621L10,166@6541L316,175@6870L40,178@7020L10,176@6923L296,184@7232L41,190@7604L10,185@7286L443,195@7743L41,197@7798L938,221@8750L41,247@9854L310,226@8982L21,228@9064L211,234@9307L242,240@9581L220,224@8893L1462,260@10369L41,304@12113L136,281@11170L812,312@12427L839,280@11136L2130,333@13280L41,339@13625L10,334@13334L415,343@13762L41:AuthScreen.kt#2thlc2");
            Modifier modifierFillMaxWidth$default7 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.Horizontal end4 = Arrangement.INSTANCE.getEnd();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy7 = RowKt.rowMeasurePolicy(end4, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode15 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap15 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier15 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default7);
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
            Updater.m4440setimpl(composerM4432constructorimpl15, measurePolicyRowMeasurePolicy7, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl15, currentCompositionLocalMap15, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl15, Integer.valueOf(iHashCode15), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl15, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl15, modifierMaterializeModifier15, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance7 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1122510920, "C154@6130L331,146@5714L747:AuthScreen.kt#2thlc2");
            SurfaceKt.m3013SurfaceT9BRK9s(TestTagKt.testTag(ClickableKt.m320clickableoSLSa3U$default(ClipKt.clip(BorderKt.m296borderxT4_qwU(Modifier.INSTANCE, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(radinExtraColors4.m8900getAccent0d7_KjU(), 0.4f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.getCircleShape()), RoundedCornerShapeKt.getCircleShape()), false, null, null, null, onToggleLanguage, 15, null), "auth_language_toggle"), RoundedCornerShapeKt.getCircleShape(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.1f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(146211909, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda9
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthScreen$lambda$12$0$0$0(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 12583296, 120);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(ColumnScope.weight$default(columnScopeInstance4, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0);
            TextKt.m3156TextNvy7gAk("RADIN BOT", null, Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getDisplayLarge(), 0L, TextUnitKt.getSp(36), null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(2), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777053, null), composerStartRestartGroup, 390, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(6.0f)), composerStartRestartGroup, 6);
            TextKt.m3156TextNvy7gAk("THINK SMARTER. WITH RADIN.", null, radinExtraColors4.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getLabelLarge(), 0L, 0L, null, null, null, TypeKt.getSpaceGroteskFontFamily(), null, TextUnitKt.getSp(1.6d), null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777055, null), composerStartRestartGroup, 6, 0, 131066);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
            if (z) {
                str6 = "دستیار هوش مصنوعی چندمنظوره و استودیوی خلاقیت با موتور واقعی Gemini و همگام\u200cسازی امن ابری.";
            } else {
                str6 = "Ultimate AI assistant and creative studio powered by Gemini with secure cloud sync.";
            }
            TextKt.m3156TextNvy7gAk(str6, null, ColorKt.Color(4290233823L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodyMedium(), composerStartRestartGroup, 384, 0, 130042);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(24.0f)), composerStartRestartGroup, 6);
            Modifier modifierFillMaxWidth$default8 = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_7 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(10.0f));
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy8 = RowKt.rowMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_7, Alignment.INSTANCE.getTop(), composerStartRestartGroup, 6);
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode16 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
            CompositionLocalMap currentCompositionLocalMap16 = composerStartRestartGroup.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier16 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierFillMaxWidth$default8);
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
            Updater.m4440setimpl(composerM4432constructorimpl16, measurePolicyRowMeasurePolicy8, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
            Updater.m4440setimpl(composerM4432constructorimpl16, currentCompositionLocalMap16, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
            Updater.m4440setimpl(composerM4432constructorimpl16, Integer.valueOf(iHashCode16), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
            Updater.m4438reconcileimpl(composerM4432constructorimpl16, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
            Updater.m4440setimpl(composerM4432constructorimpl16, modifierMaterializeModifier16, ComposeUiNode.INSTANCE.getSetModifier());
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance8 = RowScopeInstance.INSTANCE;
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -353941764, "C201@7956L240,207@8213L247,213@8477L245:AuthScreen.kt#2thlc2");
            ImageVector bolt4 = BoltKt.getBolt(Icons.Rounded.INSTANCE);
            if (z) {
                str7 = "سرعت سه\u200cگانه";
            } else {
                str7 = "3x Speed";
            }
            m8700AuthBadgecf5BqRc(bolt4, str7, radinExtraColors4.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
            ImageVector palette4 = PaletteKt.getPalette(Icons.Rounded.INSTANCE);
            if (z) {
                str8 = "استودیو ۷ ابزار";
            } else {
                str8 = "7 Studios";
            }
            m8700AuthBadgecf5BqRc(palette4, str8, radinExtraColors4.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
            ImageVector cloudDone4 = CloudDoneKt.getCloudDone(Icons.Rounded.INSTANCE);
            if (z) {
                str9 = "همگام ابری";
            } else {
                str9 = "Cloud Sync";
            }
            m8700AuthBadgecf5BqRc(cloudDone4, str9, radinExtraColors4.m8900getAccent0d7_KjU(), RowScope.weight$default(rowScopeInstance8, Modifier.INSTANCE, 1.0f, false, 2, null), composerStartRestartGroup, 0, 0);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            composerStartRestartGroup.endNode();
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), composerStartRestartGroup, 6);
            String strAuthScreen$lambda$12 = AuthScreen$lambda$9(mutableState3);
            TextFieldColors textFieldColorsM2792colors0hiis_3 = OutlinedTextFieldDefaults.INSTANCE.m2792colors0hiis_0(Color.INSTANCE.m5349getWhite0d7_KjU(), Color.INSTANCE.m5349getWhite0d7_KjU(), 0L, 0L, 0L, 0L, 0L, 0L, radinExtraColors4.m8900getAccent0d7_KjU(), 0L, null, radinExtraColors4.m8900getAccent0d7_KjU(), Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.22f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, 0L, composerStartRestartGroup, 54, 384, 0, 0, 3072, 2147477244, 4095);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_13 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(18.0f));
            Modifier modifierTestTag7 = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "auth_referral_input");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757911815, str18);
            objRememberedValue6 = composerStartRestartGroup.rememberedValue();
            if (objRememberedValue6 == Composer.INSTANCE.getEmpty()) {
                mutableState6 = mutableState3;
                objRememberedValue6 = new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda10
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$2$0(mutableState6, (String) obj);
                    }
                };
                composerStartRestartGroup.updateRememberedValue(objRememberedValue6);
            } else {
                mutableState6 = mutableState3;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            mutableState7 = mutableState6;
            OutlinedTextFieldKt.OutlinedTextField(strAuthScreen$lambda$12, (Function1<? super String, Unit>) objRememberedValue6, modifierTestTag7, false, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-411549174, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda11
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthScreen$lambda$12$0$3(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-242297589, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda12
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthScreen$lambda$12$0$4(z, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(-73046004, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda13
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthScreen$lambda$12$0$5(radinExtraColors4, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, false, (VisualTransformation) null, (KeyboardOptions) null, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) roundedCornerShapeM1377RoundedCornerShape0680j_13, textFieldColorsM2792colors0hiis_3, composerStartRestartGroup, 114819504, 12582912, 0, 1965624);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
            if (AuthScreen$lambda$6(mutableState5) != null) {
                composerStartRestartGroup.startReplaceGroup(1340801886);
                ComposerKt.sourceInformation(composerStartRestartGroup, "265@10574L11,269@10761L347,263@10468L640");
                RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_14 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f));
                long jM5311copywmQWz5c$default4 = Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composerStartRestartGroup, 6).getError(), 0.16f, 0.0f, 0.0f, 0.0f, 14, null);
                ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-467803538, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda14
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthScreen$lambda$12$0$6(mutableState5, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54);
                mutableState8 = mutableState5;
                SurfaceKt.m3013SurfaceT9BRK9s(PaddingKt.m1051paddingqDBjuR0$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), 0.0f, 0.0f, 0.0f, Dp.m8124constructorimpl(14.0f), 7, null), roundedCornerShapeM1377RoundedCornerShape0680j_14, jM5311copywmQWz5c$default4, 0L, 0.0f, 0.0f, null, composableLambdaRememberComposableLambda4, composerStartRestartGroup, 12582918, 120);
                composerStartRestartGroup.endReplaceGroup();
            } else {
                mutableState8 = mutableState5;
                composerStartRestartGroup.startReplaceGroup(1341430814);
                composerStartRestartGroup.endReplaceGroup();
            }
            boolean z12 = !AuthScreen$lambda$3(mutableState);
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_15 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(28.0f));
            ButtonColors buttonColorsM2207buttonColorsro_MJ811 = ButtonDefaults.INSTANCE.m2207buttonColorsro_MJ88(radinExtraColors4.m8900getAccent0d7_KjU(), ColorKt.Color(4278322186L), 0L, 0L, composerStartRestartGroup, 24624, 12);
            Modifier modifierTestTag8 = TestTagKt.testTag(SizeKt.m1100height3ABfNKs(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(56.0f)), "google_sign_in_button");
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1757841008, str18);
            if ((i6 & 896) == 256) {
                z5 = true;
            } else {
                z5 = false;
            }
            boolean zChangedInstance8 = composerStartRestartGroup.changedInstance(context3) | z5 | composerStartRestartGroup.changedInstance(credentialManager3) | composerStartRestartGroup.changedInstance(coroutineScope);
            if (i7 == 16384) {
                z6 = true;
            } else {
                z6 = false;
            }
            z7 = zChangedInstance8 | z6;
            objRememberedValue7 = composerStartRestartGroup.rememberedValue();
            if (z7) {
                z8 = z;
                final MutableState mutableState15 = mutableState8;
                final Function1 function15 = function4;
                mutableState9 = mutableState;
                Function0 function16 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function15, context3, credentialManager3, coroutineScope, mutableState15, mutableState9, mutableState7, onAuthSuccess);
                    }
                };
                function5 = function15;
                composerStartRestartGroup.updateRememberedValue(function16);
                objRememberedValue7 = function16;
            } else {
                z8 = z;
                final MutableState mutableState16 = mutableState8;
                final Function1 function17 = function4;
                mutableState9 = mutableState;
                Function0 function18 = new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return AuthScreenKt.AuthScreen$lambda$12$0$7$0(function17, context3, credentialManager3, coroutineScope, mutableState16, mutableState9, mutableState7, onAuthSuccess);
                    }
                };
                function5 = function17;
                composerStartRestartGroup.updateRememberedValue(function18);
                objRememberedValue7 = function18;
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ButtonKt.Button((Function0) objRememberedValue7, modifierTestTag8, z12, roundedCornerShapeM1377RoundedCornerShape0680j_15, buttonColorsM2207buttonColorsro_MJ811, null, null, null, null, ComposableLambdaKt.rememberComposableLambda(-200389772, true, new Function3() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function3
                public final Object invoke(Object obj, Object obj2, Object obj3) {
                    return AuthScreenKt.AuthScreen$lambda$12$0$8(z8, mutableState9, (RowScope) obj, (Composer) obj2, ((Integer) obj3).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, 805306416, WindowSizeClass.HEIGHT_DP_MEDIUM_LOWER_BOUND);
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(14.0f)), composerStartRestartGroup, 6);
            if (z) {
                str10 = "اطلاعات گفتگوها و پروژه\u200cهای شما فقط در حساب شخصی خودتان ذخیره می\u200cشود.";
            } else {
                str10 = "Your conversations and projects stay strictly private to your Google account.";
            }
            TextKt.m3156TextNvy7gAk(str10, null, ColorKt.Color(4286287274L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composerStartRestartGroup, 6).getBodySmall(), composerStartRestartGroup, 384, 0, 130042);
            composerStartRestartGroup = composerStartRestartGroup;
            SpacerKt.Spacer(SizeKt.m1100height3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), composerStartRestartGroup, 6);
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
            function3 = function5;
            str3 = str17;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthScreen$lambda$13(z, str3, function3, onToggleLanguage, onAuthSuccess, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    private static final boolean AuthScreen$lambda$3(MutableState<Boolean> mutableState) {
        return mutableState.getValue().booleanValue();
    }

    private static final void AuthScreen$lambda$4(MutableState<Boolean> mutableState, boolean z) {
        mutableState.setValue(Boolean.valueOf(z));
    }

    private static final String AuthScreen$lambda$6(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    private static final String AuthScreen$lambda$9(MutableState<String> mutableState) {
        return mutableState.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$0$0(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C157@6264L10,155@6152L291:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(146211909, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:155)");
            }
            String str = z ? "EN" : "فارسی";
            String str2 = str;
            TextKt.m3156TextNvy7gAk(str2, PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(16.0f), Dp.m8124constructorimpl(8.0f)), Color.INSTANCE.m5349getWhite0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelLarge(), composer, 432, 0, 131064);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$2$0(MutableState mutableState, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        mutableState.setValue(it);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$3(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C229@9086L171:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-411549174, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:229)");
            }
            TextKt.m3156TextNvy7gAk(z ? "کد معرف (Referral Code)" : "Referral Code (Optional)", null, ColorKt.Color(4290233823L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$4(boolean z, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C235@9329L202:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-242297589, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:235)");
            }
            TextKt.m3156TextNvy7gAk(z ? "اختیاری — برای کاربران عادی خالی بگذارید" : "Optional — leave blank for 5-day trial", null, ColorKt.Color(4285234590L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, composer, 384, 0, 262138);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$5(RadinExtraColors radinExtraColors, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C241@9603L180:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-73046004, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:241)");
            }
            IconKt.m2604Iconww6aTOc(KeyKt.getKey(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, radinExtraColors.m8900getAccent0d7_KjU(), composer, 48, 4);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$6(MutableState mutableState, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C272@10882L10,270@10783L307:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-467803538, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:270)");
            }
            String strAuthScreen$lambda$6 = AuthScreen$lambda$6(mutableState);
            Intrinsics.checkNotNull(strAuthScreen$lambda$6);
            TextKt.m3156TextNvy7gAk(strAuthScreen$lambda$6, PaddingKt.m1047padding3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(12.0f)), ColorKt.Color(4294948020L), null, 0L, null, null, null, 0L, null, TextAlign.m7995boximpl(TextAlign.INSTANCE.m8002getCentere0LSkKk()), 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), composer, 432, 0, 130040);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$7$0(Function1 function1, Context context, CredentialManager credentialManager, CoroutineScope coroutineScope, final MutableState mutableState, final MutableState mutableState2, MutableState mutableState3, final Function0 function0) {
        mutableState.setValue(null);
        AuthScreen$lambda$4(mutableState2, true);
        function1.invoke(StringsKt.trim((CharSequence) AuthScreen$lambda$9(mutableState3)).toString());
        GoogleAuthHelperKt.onGoogleSignInClicked(context, credentialManager, coroutineScope, new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthScreenKt.AuthScreen$lambda$12$0$7$0$0(function0, mutableState2);
            }
        }, new Function1() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda6
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return AuthScreenKt.AuthScreen$lambda$12$0$7$0$1(mutableState2, mutableState, (String) obj);
            }
        }, new Function0() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda7
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AuthScreenKt.AuthScreen$lambda$12$0$7$0$2(mutableState2);
            }
        });
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$7$0$0(Function0 function0, MutableState mutableState) {
        AuthScreen$lambda$4(mutableState, false);
        function0.invoke();
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$7$0$1(MutableState mutableState, MutableState mutableState2, String msg) {
        Intrinsics.checkNotNullParameter(msg, "msg");
        AuthScreen$lambda$4(mutableState, false);
        mutableState2.setValue(msg);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$7$0$2(MutableState mutableState) {
        AuthScreen$lambda$4(mutableState, false);
        return Unit.INSTANCE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit AuthScreen$lambda$12$0$8(boolean z, MutableState mutableState, RowScope Button, Composer composer, int i) {
        Intrinsics.checkNotNullParameter(Button, "$this$Button");
        ComposerKt.sourceInformation(composer, "C:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 17) != 16, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-200389772, i, -1, "com.example.ui.screens.AuthScreen.<anonymous>.<anonymous>.<anonymous> (AuthScreen.kt:313)");
            }
            if (AuthScreen$lambda$3(mutableState)) {
                composer.startReplaceGroup(192884028);
                ComposerKt.sourceInformation(composer, "314@12482L202");
                ProgressIndicatorKt.m2811CircularProgressIndicator4lLiAd8(SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(22.0f)), ColorKt.Color(4278322186L), Dp.m8124constructorimpl(2.5f), 0L, 0, 0.0f, composer, 438, 56);
                composer.endReplaceGroup();
            } else {
                composer.startReplaceGroup(193139406);
                ComposerKt.sourceInformation(composer, "320@12730L200,325@12951L40,328@13154L10,326@13012L222");
                IconKt.m2604Iconww6aTOc(AutoAwesomeKt.getAutoAwesome(Icons.Rounded.INSTANCE), (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), 0L, composer, 432, 8);
                SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f)), composer, 6);
                TextKt.m3156TextNvy7gAk(z ? "ورود با حساب گوگل" : "Continue with Google", null, 0L, null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 0, 0, 131070);
                composer.endReplaceGroup();
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x0069  */
    /* JADX WARN: Code duplicated, block: B:38:0x006b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0074 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x0076  */
    /* JADX WARN: Code duplicated, block: B:43:0x007c  */
    /* JADX WARN: Code duplicated, block: B:46:0x0083  */
    /* JADX WARN: Code duplicated, block: B:49:0x0102  */
    /* JADX WARN: Code duplicated, block: B:50:0x0106  */
    /* JADX WARN: Code duplicated, block: B:53:0x0112  */
    /* JADX WARN: Code duplicated, block: B:55:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: AuthBadge-cf5BqRc, reason: not valid java name */
    private static final void m8700AuthBadgecf5BqRc(final ImageVector imageVector, final String str, final long j, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        boolean z;
        Composer composer2;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier modifier4;
        Composer composerStartRestartGroup = composer.startRestartGroup(2114251662);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(AuthBadge)N(icon,label,accent:c#ui.graphics.Color,modifier)359@14171L557,355@13962L766:AuthScreen.kt#2thlc2");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(imageVector) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(str) ? 32 : 16;
        }
        if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(j) ? 256 : 128;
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
                    ComposerKt.traceEventStart(2114251662, i3, -1, "com.example.ui.screens.AuthBadge (AuthScreen.kt:354)");
                }
                composer2 = composerStartRestartGroup;
                modifier3 = modifier4;
                SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(modifier4, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j, 0.25f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(ColorKt.Color(4278916136L), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1168232237, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda4
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthBadge_cf5BqRc$lambda$0(imageVector, j, str, (Composer) obj, ((Integer) obj2).intValue());
                    }
                }, composerStartRestartGroup, 54), composer2, 12583296, 120);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return AuthScreenKt.AuthBadge_cf5BqRc$lambda$1(imageVector, str, j, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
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
                ComposerKt.traceEventStart(2114251662, i3, -1, "com.example.ui.screens.AuthBadge (AuthScreen.kt:354)");
            }
            composer2 = composerStartRestartGroup;
            modifier3 = modifier4;
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(modifier4, Dp.m8124constructorimpl(1.0f), Color.m5311copywmQWz5c$default(j, 0.25f, 0.0f, 0.0f, 0.0f, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f))), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(16.0f)), Color.m5311copywmQWz5c$default(ColorKt.Color(4278916136L), 0.9f, 0.0f, 0.0f, 0.0f, 14, null), 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(-1168232237, true, new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthBadge_cf5BqRc$lambda$0(imageVector, j, str, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composer2, 12583296, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.screens.AuthScreenKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return AuthScreenKt.AuthBadge_cf5BqRc$lambda$1(imageVector, str, j, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit AuthBadge_cf5BqRc$lambda$0(ImageVector imageVector, long j, String str, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C360@14181L541:AuthScreen.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1168232237, i, -1, "com.example.ui.screens.AuthBadge.<anonymous> (AuthScreen.kt:360)");
            }
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(Modifier.INSTANCE, Dp.m8124constructorimpl(8.0f), Dp.m8124constructorimpl(12.0f));
            Alignment.Horizontal centerHorizontally = Alignment.INSTANCE.getCenterHorizontally();
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(6.0f));
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, centerHorizontally, composer, 54);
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
            ComposerKt.sourceInformationMarkerStart(composer, 1236699283, "C365@14417L99,368@14603L10,366@14529L183:AuthScreen.kt#2thlc2");
            IconKt.m2604Iconww6aTOc(imageVector, (String) null, SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(20.0f)), j, composer, 432, 0);
            TextKt.m3156TextNvy7gAk(str, null, ColorKt.Color(4293258490L), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 1, 0, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), composer, 384, 24576, 114682);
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
}
