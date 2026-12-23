package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.BorderStroke;
import androidx.compose.foundation.interaction.FocusInteractionKt;
import androidx.compose.foundation.interaction.InteractionSource;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.PaddingValues;
import androidx.compose.foundation.text.input.OutputTransformation;
import androidx.compose.foundation.text.input.TextFieldBuffer;
import androidx.compose.foundation.text.input.TextFieldDecorator;
import androidx.compose.foundation.text.input.TextFieldLineLimits;
import androidx.compose.foundation.text.input.TextFieldState;
import androidx.compose.foundation.text.selection.TextSelectionColors;
import androidx.compose.foundation.text.selection.TextSelectionColorsKt;
import androidx.compose.material3.internal.TextFieldImplKt;
import androidx.compose.material3.internal.TextFieldType;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
import androidx.compose.material3.tokens.OutlinedTextFieldTokens;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.State;
import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shape;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.input.TransformedText;
import androidx.compose.ui.text.input.VisualTransformation;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.profileinstaller.ProfileVerifier;
import com.google.firebase.firestore.model.Values;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference0Impl;
import okhttp3.internal.ws.WebSocketProtocol;

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0002\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2 \b\u0002\u0010!\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\b\b\u0002\u0010.\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u0002022\u0013\b\u0002\u00103\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%H\u0007¢\u0006\u0002\u00104JY\u00105\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tH\u0007¢\u0006\u0004\b:\u0010;J\u009c\u0002\u0010<\u001a\u00020$2\u0006\u0010=\u001a\u00020>2\u0011\u0010?\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010@\u001a\u00020\u00182\u0006\u0010A\u001a\u00020B2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010.\u001a\u00020\u00182\u0015\b\u0002\u0010!\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u0002022\u0013\b\u0002\u00103\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%H\u0007¢\u0006\u0002\u0010CJ5\u00101\u001a\u0002022\b\b\u0002\u0010D\u001a\u00020\t2\b\b\u0002\u0010E\u001a\u00020\t2\b\b\u0002\u0010F\u001a\u00020\t2\b\b\u0002\u0010G\u001a\u00020\t¢\u0006\u0004\bH\u0010IJ\r\u0010/\u001a\u000200H\u0007¢\u0006\u0002\u0010JJ¿\u0003\u0010/\u001a\u0002002\b\b\u0002\u0010K\u001a\u00020L2\b\b\u0002\u0010M\u001a\u00020L2\b\b\u0002\u0010N\u001a\u00020L2\b\b\u0002\u0010O\u001a\u00020L2\b\b\u0002\u0010P\u001a\u00020L2\b\b\u0002\u0010Q\u001a\u00020L2\b\b\u0002\u0010R\u001a\u00020L2\b\b\u0002\u0010S\u001a\u00020L2\b\b\u0002\u0010T\u001a\u00020L2\b\b\u0002\u0010U\u001a\u00020L2\n\b\u0002\u0010V\u001a\u0004\u0018\u00010W2\b\b\u0002\u0010X\u001a\u00020L2\b\b\u0002\u0010Y\u001a\u00020L2\b\b\u0002\u0010Z\u001a\u00020L2\b\b\u0002\u0010[\u001a\u00020L2\b\b\u0002\u0010\\\u001a\u00020L2\b\b\u0002\u0010]\u001a\u00020L2\b\b\u0002\u0010^\u001a\u00020L2\b\b\u0002\u0010_\u001a\u00020L2\b\b\u0002\u0010`\u001a\u00020L2\b\b\u0002\u0010a\u001a\u00020L2\b\b\u0002\u0010b\u001a\u00020L2\b\b\u0002\u0010c\u001a\u00020L2\b\b\u0002\u0010d\u001a\u00020L2\b\b\u0002\u0010e\u001a\u00020L2\b\b\u0002\u0010f\u001a\u00020L2\b\b\u0002\u0010g\u001a\u00020L2\b\b\u0002\u0010h\u001a\u00020L2\b\b\u0002\u0010i\u001a\u00020L2\b\b\u0002\u0010j\u001a\u00020L2\b\b\u0002\u0010k\u001a\u00020L2\b\b\u0002\u0010l\u001a\u00020L2\b\b\u0002\u0010m\u001a\u00020L2\b\b\u0002\u0010n\u001a\u00020L2\b\b\u0002\u0010o\u001a\u00020L2\b\b\u0002\u0010p\u001a\u00020L2\b\b\u0002\u0010q\u001a\u00020L2\b\b\u0002\u0010r\u001a\u00020L2\b\b\u0002\u0010s\u001a\u00020L2\b\b\u0002\u0010t\u001a\u00020L2\b\b\u0002\u0010u\u001a\u00020L2\b\b\u0002\u0010v\u001a\u00020L2\b\b\u0002\u0010w\u001a\u00020LH\u0007¢\u0006\u0004\bx\u0010yJP\u0010~\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tH\u0007¢\u0006\u0005\b\u007f\u0010\u0080\u0001R\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\r\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u000f\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0011\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000bR\u0018\u0010z\u001a\u000200*\u00020{8AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b|\u0010}¨\u0006\u0081\u0001"}, d2 = {"Landroidx/compose/material3/OutlinedTextFieldDefaults;", "", "<init>", "()V", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "getMinHeight-D9Ej5fM", "()F", "F", "MinWidth", "getMinWidth-D9Ej5fM", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM", "FocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM", "decorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "enabled", "", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "labelPosition", "Landroidx/compose/material3/TextFieldLabelPosition;", "label", "Lkotlin/Function1;", "Landroidx/compose/material3/TextFieldLabelScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "placeholder", "Lkotlin/Function0;", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "colors", "Landroidx/compose/material3/TextFieldColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "container", "(Landroidx/compose/foundation/text/input/TextFieldState;ZLandroidx/compose/foundation/text/input/TextFieldLineLimits;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldLabelPosition;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)Landroidx/compose/foundation/text/input/TextFieldDecorator;", TextFieldImplKt.ContainerId, "modifier", "Landroidx/compose/ui/Modifier;", "focusedBorderThickness", "unfocusedBorderThickness", "Container-4EFweAY", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "DecorationBox", Values.VECTOR_MAP_VECTORS_KEY, "", "innerTextField", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "start", "top", "end", "bottom", "contentPadding-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedBorderColor", "unfocusedBorderColor", "disabledBorderColor", "errorBorderColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "colors-0hiis_0", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", "defaultOutlinedTextFieldColors", "Landroidx/compose/material3/ColorScheme;", "getDefaultOutlinedTextFieldColors", "(Landroidx/compose/material3/ColorScheme;Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "ContainerBox", "ContainerBox-nbWgWpA", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "material3"}, k = 1, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class OutlinedTextFieldDefaults {
    public static final int $stable = 0;
    public static final OutlinedTextFieldDefaults INSTANCE = new OutlinedTextFieldDefaults();
    private static final float MinHeight = Dp.m8124constructorimpl(56.0f);
    private static final float MinWidth = Dp.m8124constructorimpl(280.0f);
    private static final float UnfocusedBorderThickness = Dp.m8124constructorimpl(1.0f);
    private static final float FocusedBorderThickness = Dp.m8124constructorimpl(2.0f);

    static final Unit ContainerBox_nbWgWpA$lambda$7(OutlinedTextFieldDefaults outlinedTextFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, int i, int i2, Composer composer, int i3) {
        outlinedTextFieldDefaults.m2791ContainerBoxnbWgWpA(z, z2, interactionSource, textFieldColors, shape, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Container_4EFweAY$lambda$0(OutlinedTextFieldDefaults outlinedTextFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f, float f2, int i, int i2, Composer composer, int i3) {
        outlinedTextFieldDefaults.m2790Container4EFweAY(z, z2, interactionSource, modifier, textFieldColors, shape, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit DecorationBox$lambda$3(OutlinedTextFieldDefaults outlinedTextFieldDefaults, String str, Function2 function2, boolean z, boolean z2, VisualTransformation visualTransformation, InteractionSource interactionSource, boolean z3, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function10, int i, int i2, int i3, Composer composer, int i4) {
        outlinedTextFieldDefaults.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z3, function3, function4, function5, function6, function7, function8, function9, textFieldColors, paddingValues, function10, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    private OutlinedTextFieldDefaults() {
    }

    public final Shape getShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1066756961, "C(<get-shape>)887@46101L5:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1066756961, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-shape> (TextFieldDefaults.kt:887)");
        }
        Shape value = ShapesKt.getValue(OutlinedTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return value;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m2795getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m2796getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2797getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m2794getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: androidx.compose.material3.OutlinedTextFieldDefaults$decorator$2, reason: invalid class name */
    /* JADX INFO: compiled from: TextFieldDefaults.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0011\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00010\u0003¢\u0006\u0002\b\u0004H\n"}, d2 = {"<anonymous>", "", "innerTextField", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;"}, k = 3, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class AnonymousClass2 implements TextFieldDecorator {
        final /* synthetic */ TextFieldColors $colors;
        final /* synthetic */ Function2<Composer, Integer, Unit> $container;
        final /* synthetic */ PaddingValues $contentPadding;
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ InteractionSource $interactionSource;
        final /* synthetic */ boolean $isError;
        final /* synthetic */ Function3<TextFieldLabelScope, Composer, Integer, Unit> $label;
        final /* synthetic */ TextFieldLabelPosition $labelPosition;
        final /* synthetic */ Function2<Composer, Integer, Unit> $leadingIcon;
        final /* synthetic */ TextFieldLineLimits $lineLimits;
        final /* synthetic */ OutputTransformation $outputTransformation;
        final /* synthetic */ Function2<Composer, Integer, Unit> $placeholder;
        final /* synthetic */ Function2<Composer, Integer, Unit> $prefix;
        final /* synthetic */ TextFieldState $state;
        final /* synthetic */ Function2<Composer, Integer, Unit> $suffix;
        final /* synthetic */ Function2<Composer, Integer, Unit> $supportingText;
        final /* synthetic */ Function2<Composer, Integer, Unit> $trailingIcon;

        /* JADX WARN: Multi-variable type inference failed */
        AnonymousClass2(OutputTransformation outputTransformation, TextFieldState textFieldState, TextFieldLineLimits textFieldLineLimits, TextFieldLabelPosition textFieldLabelPosition, Function3<? super TextFieldLabelScope, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, boolean z, boolean z2, InteractionSource interactionSource, PaddingValues paddingValues, TextFieldColors textFieldColors, Function2<? super Composer, ? super Integer, Unit> function9) {
            this.$outputTransformation = outputTransformation;
            this.$state = textFieldState;
            this.$lineLimits = textFieldLineLimits;
            this.$labelPosition = textFieldLabelPosition;
            this.$label = function3;
            this.$placeholder = function2;
            this.$leadingIcon = function4;
            this.$trailingIcon = function5;
            this.$prefix = function6;
            this.$suffix = function7;
            this.$supportingText = function8;
            this.$enabled = z;
            this.$isError = z2;
            this.$interactionSource = interactionSource;
            this.$contentPadding = paddingValues;
            this.$colors = textFieldColors;
            this.$container = function9;
        }

        static final Unit Decoration$lambda$2(AnonymousClass2 anonymousClass2, Function2 function2, int i, Composer composer, int i2) {
            anonymousClass2.Decoration(function2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
            return Unit.INSTANCE;
        }

        @Override // androidx.compose.foundation.text.input.TextFieldDecorator
        public final void Decoration(final Function2<? super Composer, ? super Integer, Unit> function2, Composer composer, final int i) {
            int i2;
            Composer composer2;
            TextFieldBuffer textFieldBuffer;
            CharSequence charSequenceAsCharSequence;
            Composer composerStartRestartGroup = composer.startRestartGroup(794272399);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(Decoration)N(innerTextField)1006@52904L720:TextFieldDefaults.kt#uh7d8r");
            if ((i & 6) == 0) {
                i2 = i | (composerStartRestartGroup.changedInstance(function2) ? 4 : 2);
            } else {
                i2 = i;
            }
            if ((i & 48) == 0) {
                i2 |= composerStartRestartGroup.changed(this) ? 32 : 16;
            }
            if (!composerStartRestartGroup.shouldExecute((i2 & 19) != 18, i2 & 1)) {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
            } else {
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(794272399, i2, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:994)");
                }
                OutputTransformation outputTransformation = this.$outputTransformation;
                TextFieldState textFieldState = this.$state;
                if (outputTransformation == null) {
                    charSequenceAsCharSequence = textFieldState.getText();
                } else {
                    TextFieldBuffer textFieldBufferStartEdit = textFieldState.startEdit();
                    try {
                        textFieldState.commitEdit(textFieldBufferStartEdit);
                        textFieldState.finishEditing();
                        OutputTransformation outputTransformation2 = this.$outputTransformation;
                        if (textFieldBufferStartEdit == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("buffer");
                            textFieldBuffer = null;
                        } else {
                            textFieldBuffer = textFieldBufferStartEdit;
                        }
                        outputTransformation2.transformOutput(textFieldBuffer);
                        charSequenceAsCharSequence = textFieldBufferStartEdit.asCharSequence();
                    } catch (Throwable th) {
                        textFieldState.finishEditing();
                        throw th;
                    }
                }
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Outlined, charSequenceAsCharSequence, function2, this.$labelPosition, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE), this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, composer2, ((i2 << 6) & 896) | 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$decorator$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.AnonymousClass2.Decoration$lambda$2(this.f$0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    public final TextFieldDecorator decorator(TextFieldState textFieldState, boolean z, TextFieldLineLimits textFieldLineLimits, OutputTransformation outputTransformation, InteractionSource interactionSource, TextFieldLabelPosition textFieldLabelPosition, Function3<? super TextFieldLabelScope, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, boolean z2, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function9, Composer composer, int i, int i2, int i3) {
        OutlinedTextFieldDefaults outlinedTextFieldDefaults;
        final TextFieldColors textFieldColorsColors;
        final boolean z3;
        final InteractionSource interactionSource2;
        Function2<? super Composer, ? super Integer, Unit> function2RememberComposableLambda;
        ComposerKt.sourceInformationMarkerStart(composer, -449059361, "C(decorator)N(state,enabled,lineLimits,outputTransformation,interactionSource,labelPosition,label,placeholder,leadingIcon,trailingIcon,prefix,suffix,supportingText,isError,colors,contentPadding,container)980@51820L8,982@51932L371:TextFieldDefaults.kt#uh7d8r");
        TextFieldLabelPosition attached = (i3 & 32) != 0 ? new TextFieldLabelPosition.Attached(false, null, null, 7, null) : textFieldLabelPosition;
        Function3<? super TextFieldLabelScope, ? super Composer, ? super Integer, Unit> function10 = (i3 & 64) != 0 ? null : function3;
        Function2<? super Composer, ? super Integer, Unit> function11 = (i3 & 128) != 0 ? null : function2;
        Function2<? super Composer, ? super Integer, Unit> function12 = (i3 & 256) != 0 ? null : function4;
        Function2<? super Composer, ? super Integer, Unit> function13 = (i3 & 512) != 0 ? null : function5;
        Function2<? super Composer, ? super Integer, Unit> function14 = (i3 & 1024) != 0 ? null : function6;
        Function2<? super Composer, ? super Integer, Unit> function15 = (i3 & 2048) != 0 ? null : function7;
        Function2<? super Composer, ? super Integer, Unit> function16 = (i3 & 4096) != 0 ? null : function8;
        final boolean z4 = (i3 & 8192) != 0 ? false : z2;
        if ((i3 & 16384) != 0) {
            outlinedTextFieldDefaults = this;
            textFieldColorsColors = outlinedTextFieldDefaults.colors(composer, (i2 >> 21) & 14);
        } else {
            outlinedTextFieldDefaults = this;
            textFieldColorsColors = textFieldColors;
        }
        PaddingValues paddingValuesM2789contentPaddinga9UjIt4$default = (32768 & i3) != 0 ? m2789contentPaddinga9UjIt4$default(outlinedTextFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null) : paddingValues;
        if ((i3 & 65536) != 0) {
            z3 = z;
            interactionSource2 = interactionSource;
            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-163468598, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.decorator.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    ComposerKt.sourceInformation(composer2, "C988@52139L5,983@51946L347:TextFieldDefaults.kt#uh7d8r");
                    if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-163468598, i4, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator.<anonymous> (TextFieldDefaults.kt:983)");
                    }
                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z3, z4, interactionSource2, null, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer2, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer2, 114819072, 8);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                }
            }, composer, 54);
        } else {
            z3 = z;
            interactionSource2 = interactionSource;
            function2RememberComposableLambda = function9;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-449059361, i, i2, "androidx.compose.material3.OutlinedTextFieldDefaults.decorator (TextFieldDefaults.kt:993)");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(outputTransformation, textFieldState, textFieldLineLimits, attached, function10, function11, function12, function13, function14, function15, function16, z3, z4, interactionSource2, paddingValuesM2789contentPaddinga9UjIt4$default, textFieldColorsColors, function2RememberComposableLambda);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return anonymousClass2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010c  */
    /* JADX WARN: Code duplicated, block: B:101:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0117  */
    /* JADX WARN: Code duplicated, block: B:122:0x0158 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x015a  */
    /* JADX WARN: Code duplicated, block: B:124:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x0164  */
    /* JADX WARN: Code duplicated, block: B:128:0x016f  */
    /* JADX WARN: Code duplicated, block: B:131:0x0174  */
    /* JADX WARN: Code duplicated, block: B:132:0x017d  */
    /* JADX WARN: Code duplicated, block: B:135:0x0182  */
    /* JADX WARN: Code duplicated, block: B:136:0x0187  */
    /* JADX WARN: Code duplicated, block: B:139:0x018c  */
    /* JADX WARN: Code duplicated, block: B:140:0x0197  */
    /* JADX WARN: Code duplicated, block: B:144:0x01a6  */
    /* JADX WARN: Code duplicated, block: B:147:0x021c  */
    /* JADX WARN: Code duplicated, block: B:149:0x0225  */
    /* JADX WARN: Code duplicated, block: B:152:0x0234  */
    /* JADX WARN: Code duplicated, block: B:154:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0083  */
    /* JADX WARN: Code duplicated, block: B:50:0x008b  */
    /* JADX WARN: Code duplicated, block: B:51:0x008e  */
    /* JADX WARN: Code duplicated, block: B:54:0x0094  */
    /* JADX WARN: Code duplicated, block: B:57:0x009b  */
    /* JADX WARN: Code duplicated, block: B:59:0x009f  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:62:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:65:0x00b0  */
    /* JADX WARN: Code duplicated, block: B:68:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:70:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c3  */
    /* JADX WARN: Code duplicated, block: B:73:0x00c6  */
    /* JADX WARN: Code duplicated, block: B:76:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:79:0x00d3  */
    /* JADX WARN: Code duplicated, block: B:81:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:83:0x00df  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:87:0x00e8  */
    /* JADX WARN: Code duplicated, block: B:90:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f3  */
    /* JADX WARN: Code duplicated, block: B:93:0x00f7  */
    /* JADX WARN: Code duplicated, block: B:95:0x00fd  */
    /* JADX WARN: Code duplicated, block: B:96:0x0100  */
    /* JADX INFO: renamed from: Container-4EFweAY, reason: not valid java name */
    public final void m2790Container4EFweAY(final boolean z, final boolean z2, final InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        TextFieldColors textFieldColors2;
        Shape shape2;
        float f3;
        float f4;
        int i4;
        boolean z3;
        Composer composer2;
        final Modifier modifier3;
        final TextFieldColors textFieldColors3;
        final Shape shape3;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Modifier.Companion companion;
        TextFieldColors textFieldColorsColors;
        Shape shape4;
        float f7;
        Modifier modifier4;
        int i5;
        TextFieldColors textFieldColors4;
        Shape shape5;
        float f8;
        float f9;
        Composer composerStartRestartGroup = composer.startRestartGroup(1035477640);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Container)N(enabled,isError,interactionSource,modifier,colors,shape,focusedBorderThickness:c#ui.unit.Dp,unfocusedBorderThickness:c#ui.unit.Dp)1055@55084L25,1057@55155L222,1069@55662L7,1067@55495L189,1071@55693L153:TextFieldDefaults.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
        } else if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(z) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(z2) ? 32 : 16;
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
        } else if ((i & 384) == 0) {
            i3 |= composerStartRestartGroup.changed(interactionSource) ? 256 : 128;
        }
        int i6 = i2 & 8;
        if (i6 == 0) {
            if ((i & 3072) == 0) {
                modifier2 = modifier;
                i3 |= composerStartRestartGroup.changed(modifier2) ? 2048 : 1024;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    textFieldColors2 = textFieldColors;
                    int i7 = composerStartRestartGroup.changed(textFieldColors2) ? 16384 : 8192;
                    i3 |= i7;
                } else {
                    textFieldColors2 = textFieldColors;
                }
                i3 |= i7;
            } else {
                textFieldColors2 = textFieldColors;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shape2 = shape;
                    int i8 = composerStartRestartGroup.changed(shape2) ? 131072 : 65536;
                    i3 |= i8;
                } else {
                    shape2 = shape;
                }
                i3 |= i8;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i9 = composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
                    i3 |= i9;
                } else {
                    f3 = f;
                }
                i3 |= i9;
            } else {
                f3 = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i10 = composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
                    i3 |= i10;
                } else {
                    f4 = f2;
                }
                i3 |= i10;
            } else {
                f4 = f2;
            }
            if ((i2 & 256) != 0) {
                i3 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i4 = 67108864;
                } else {
                    i4 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i3 |= i4;
            }
            if ((38347923 & i3) != 38347922) {
                z3 = true;
            } else {
                z3 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1050@54844L8,1051@54903L5");
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if ((i2 & 16) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                        i3 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors2;
                    }
                    if ((i2 & 32) != 0) {
                        shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        shape4 = shape2;
                    }
                    if ((i2 & 64) != 0) {
                        f7 = FocusedBorderThickness;
                        i3 &= -3670017;
                    } else {
                        f7 = f3;
                    }
                    if ((i2 & 128) != 0) {
                        shape5 = shape4;
                        f9 = UnfocusedBorderThickness;
                        modifier4 = companion;
                        i5 = i3 & (-29360129);
                        textFieldColors4 = textFieldColorsColors;
                        f8 = f7;
                    } else {
                        modifier4 = companion;
                        i5 = i3;
                        textFieldColors4 = textFieldColorsColors;
                        shape5 = shape4;
                        f8 = f7;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                    }
                    int i11 = i5 >> 6;
                    boolean zBooleanValue = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i11 & 14).getValue().booleanValue();
                    State<BorderStroke> stateM3539animateBorderStrokeAsStateNuRrP5Q = TextFieldImplKt.m3539animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue, textFieldColors4, f8, f9, composerStartRestartGroup, (i11 & 458752) | ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i11));
                    Modifier modifier5 = modifier4;
                    Shape shape6 = shape5;
                    final State<Color> stateM155animateColorAsStateeuL9pac = SingleValueAnimationKt.m155animateColorAsStateeuL9pac(textFieldColors4.m3071containerColorXeAY9LY$material3(z, z2, zBooleanValue), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6), null, null, composerStartRestartGroup, 0, 12);
                    composer2 = composerStartRestartGroup;
                    BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier5, stateM3539animateBorderStrokeAsStateNuRrP5Q.getValue(), shape6), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM155animateColorAsStateeuL9pac) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                        @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                        public Object get() {
                            return ((State) this.receiver).getValue();
                        }
                    }), shape6), composer2, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f5 = f8;
                    f6 = f9;
                    shape3 = shape6;
                    textFieldColors3 = textFieldColors4;
                    modifier3 = modifier5;
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    if ((i2 & 16) != 0) {
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        i3 &= -3670017;
                    }
                    if ((i2 & 128) != 0) {
                        i3 &= -29360129;
                    }
                    i5 = i3;
                    textFieldColors4 = textFieldColors2;
                    f8 = f3;
                    shape5 = shape2;
                    modifier4 = modifier2;
                }
                f9 = f4;
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
                }
                int i12 = i5 >> 6;
                boolean zBooleanValue2 = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i12 & 14).getValue().booleanValue();
                State<BorderStroke> stateM3539animateBorderStrokeAsStateNuRrP5Q2 = TextFieldImplKt.m3539animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue2, textFieldColors4, f8, f9, composerStartRestartGroup, (i12 & 458752) | ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i12));
                Modifier modifier6 = modifier4;
                Shape shape7 = shape5;
                final Object stateM155animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m155animateColorAsStateeuL9pac(textFieldColors4.m3071containerColorXeAY9LY$material3(z, z2, zBooleanValue2), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6), null, null, composerStartRestartGroup, 0, 12);
                composer2 = composerStartRestartGroup;
                BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier6, stateM3539animateBorderStrokeAsStateNuRrP5Q2.getValue(), shape7), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM155animateColorAsStateeuL9pac2) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((State) this.receiver).getValue();
                    }
                }), shape7), composer2, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f5 = f8;
                f6 = f9;
                shape3 = shape7;
                textFieldColors3 = textFieldColors4;
                modifier3 = modifier6;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                modifier3 = modifier2;
                textFieldColors3 = textFieldColors2;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.Container_4EFweAY$lambda$0(this.f$0, z, z2, interactionSource, modifier3, textFieldColors3, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                textFieldColors2 = textFieldColors;
                if (composerStartRestartGroup.changed(textFieldColors2)) {
                }
                i3 |= i7;
            } else {
                textFieldColors2 = textFieldColors;
            }
            i3 |= i7;
        } else {
            textFieldColors2 = textFieldColors;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i8;
            } else {
                shape2 = shape;
            }
            i3 |= i8;
        } else {
            shape2 = shape;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f3 = f;
                if (composerStartRestartGroup.changed(f3)) {
                }
                i3 |= i9;
            } else {
                f3 = f;
            }
            i3 |= i9;
        } else {
            f3 = f;
        }
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
                f4 = f2;
                if (composerStartRestartGroup.changed(f4)) {
                }
                i3 |= i10;
            } else {
                f4 = f2;
            }
            i3 |= i10;
        } else {
            f4 = f2;
        }
        if ((i2 & 256) != 0) {
            i3 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i4 = 67108864;
            } else {
                i4 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i3 |= i4;
        }
        if ((38347923 & i3) != 38347922) {
            z3 = true;
        } else {
            z3 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z3, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "1050@54844L8,1051@54903L5");
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 16) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors2;
                }
                if ((i2 & 32) != 0) {
                    shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    shape4 = shape2;
                }
                if ((i2 & 64) != 0) {
                    f7 = FocusedBorderThickness;
                    i3 &= -3670017;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    shape5 = shape4;
                    f9 = UnfocusedBorderThickness;
                    modifier4 = companion;
                    i5 = i3 & (-29360129);
                    textFieldColors4 = textFieldColorsColors;
                    f8 = f7;
                } else {
                    modifier4 = companion;
                    i5 = i3;
                    textFieldColors4 = textFieldColorsColors;
                    shape5 = shape4;
                    f8 = f7;
                    f9 = f4;
                }
            } else {
                if (i6 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if ((i2 & 16) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors2;
                }
                if ((i2 & 32) != 0) {
                    shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    shape4 = shape2;
                }
                if ((i2 & 64) != 0) {
                    f7 = FocusedBorderThickness;
                    i3 &= -3670017;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    shape5 = shape4;
                    f9 = UnfocusedBorderThickness;
                    modifier4 = companion;
                    i5 = i3 & (-29360129);
                    textFieldColors4 = textFieldColorsColors;
                    f8 = f7;
                } else {
                    modifier4 = companion;
                    i5 = i3;
                    textFieldColors4 = textFieldColorsColors;
                    shape5 = shape4;
                    f8 = f7;
                    f9 = f4;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1035477640, i5, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.Container (TextFieldDefaults.kt:1054)");
            }
            int i13 = i5 >> 6;
            boolean zBooleanValue3 = FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, i13 & 14).getValue().booleanValue();
            State<BorderStroke> stateM3539animateBorderStrokeAsStateNuRrP5Q3 = TextFieldImplKt.m3539animateBorderStrokeAsStateNuRrP5Q(z, z2, zBooleanValue3, textFieldColors4, f8, f9, composerStartRestartGroup, (i13 & 458752) | ((i5 >> 3) & 7168) | (i5 & WebSocketProtocol.PAYLOAD_SHORT) | (57344 & i13));
            Modifier modifier7 = modifier4;
            Shape shape8 = shape5;
            final Object stateM155animateColorAsStateeuL9pac3 = SingleValueAnimationKt.m155animateColorAsStateeuL9pac(textFieldColors4.m3071containerColorXeAY9LY$material3(z, z2, zBooleanValue3), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6), null, null, composerStartRestartGroup, 0, 12);
            composer2 = composerStartRestartGroup;
            BoxKt.Box(TextFieldImplKt.textFieldBackground(BorderKt.border(modifier7, stateM3539animateBorderStrokeAsStateNuRrP5Q3.getValue(), shape8), new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM155animateColorAsStateeuL9pac3) { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape8), composer2, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            f5 = f8;
            f6 = f9;
            shape3 = shape8;
            textFieldColors3 = textFieldColors4;
            modifier3 = modifier7;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            modifier3 = modifier2;
            textFieldColors3 = textFieldColors2;
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OutlinedTextFieldDefaults.Container_4EFweAY$lambda$0(this.f$0, z, z2, interactionSource, modifier3, textFieldColors3, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX WARN: Code duplicated, block: B:101:0x012d  */
    /* JADX WARN: Code duplicated, block: B:103:0x0137  */
    /* JADX WARN: Code duplicated, block: B:104:0x013a  */
    /* JADX WARN: Code duplicated, block: B:109:0x0147  */
    /* JADX WARN: Code duplicated, block: B:110:0x0150  */
    /* JADX WARN: Code duplicated, block: B:112:0x0154  */
    /* JADX WARN: Code duplicated, block: B:114:0x015e  */
    /* JADX WARN: Code duplicated, block: B:115:0x0161  */
    /* JADX WARN: Code duplicated, block: B:117:0x0166  */
    /* JADX WARN: Code duplicated, block: B:120:0x0170  */
    /* JADX WARN: Code duplicated, block: B:121:0x0175  */
    /* JADX WARN: Code duplicated, block: B:123:0x0179  */
    /* JADX WARN: Code duplicated, block: B:125:0x0183  */
    /* JADX WARN: Code duplicated, block: B:126:0x0186  */
    /* JADX WARN: Code duplicated, block: B:128:0x018b  */
    /* JADX WARN: Code duplicated, block: B:131:0x0195  */
    /* JADX WARN: Code duplicated, block: B:132:0x0198  */
    /* JADX WARN: Code duplicated, block: B:134:0x019e  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a7  */
    /* JADX WARN: Code duplicated, block: B:139:0x01ae  */
    /* JADX WARN: Code duplicated, block: B:142:0x01b8  */
    /* JADX WARN: Code duplicated, block: B:143:0x01bd  */
    /* JADX WARN: Code duplicated, block: B:145:0x01c3  */
    /* JADX WARN: Code duplicated, block: B:148:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:153:0x01d7  */
    /* JADX WARN: Code duplicated, block: B:155:0x01db  */
    /* JADX WARN: Code duplicated, block: B:158:0x01e6 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:160:0x01eb  */
    /* JADX WARN: Code duplicated, block: B:163:0x01f1  */
    /* JADX WARN: Code duplicated, block: B:165:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:168:0x0203  */
    /* JADX WARN: Code duplicated, block: B:170:0x0208  */
    /* JADX WARN: Code duplicated, block: B:173:0x020e  */
    /* JADX WARN: Code duplicated, block: B:174:0x0213  */
    /* JADX WARN: Code duplicated, block: B:176:0x0219  */
    /* JADX WARN: Code duplicated, block: B:178:0x021f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0222  */
    /* JADX WARN: Code duplicated, block: B:183:0x022c  */
    /* JADX WARN: Code duplicated, block: B:184:0x022f  */
    /* JADX WARN: Code duplicated, block: B:186:0x0233  */
    /* JADX WARN: Code duplicated, block: B:188:0x0239  */
    /* JADX WARN: Code duplicated, block: B:189:0x023c  */
    /* JADX WARN: Code duplicated, block: B:193:0x024e  */
    /* JADX WARN: Code duplicated, block: B:197:0x025c  */
    /* JADX WARN: Code duplicated, block: B:200:0x0265  */
    /* JADX WARN: Code duplicated, block: B:202:0x0271  */
    /* JADX WARN: Code duplicated, block: B:212:0x02ad A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:213:0x02af  */
    /* JADX WARN: Code duplicated, block: B:215:0x02b3  */
    /* JADX WARN: Code duplicated, block: B:216:0x02b5  */
    /* JADX WARN: Code duplicated, block: B:218:0x02b9  */
    /* JADX WARN: Code duplicated, block: B:219:0x02bb  */
    /* JADX WARN: Code duplicated, block: B:221:0x02bf  */
    /* JADX WARN: Code duplicated, block: B:222:0x02c1  */
    /* JADX WARN: Code duplicated, block: B:224:0x02c5  */
    /* JADX WARN: Code duplicated, block: B:225:0x02c8  */
    /* JADX WARN: Code duplicated, block: B:227:0x02cc  */
    /* JADX WARN: Code duplicated, block: B:228:0x02cf  */
    /* JADX WARN: Code duplicated, block: B:230:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:231:0x02d6  */
    /* JADX WARN: Code duplicated, block: B:233:0x02da  */
    /* JADX WARN: Code duplicated, block: B:234:0x02dd  */
    /* JADX WARN: Code duplicated, block: B:237:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:238:0x02f1  */
    /* JADX WARN: Code duplicated, block: B:241:0x02fa  */
    /* JADX WARN: Code duplicated, block: B:242:0x031e  */
    /* JADX WARN: Code duplicated, block: B:244:0x0322  */
    /* JADX WARN: Code duplicated, block: B:245:0x0353  */
    /* JADX WARN: Code duplicated, block: B:248:0x037d  */
    /* JADX WARN: Code duplicated, block: B:251:0x0392  */
    /* JADX WARN: Code duplicated, block: B:252:0x0395  */
    /* JADX WARN: Code duplicated, block: B:255:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:258:0x03ab  */
    /* JADX WARN: Code duplicated, block: B:262:0x03b8  */
    /* JADX WARN: Code duplicated, block: B:265:0x03f5  */
    /* JADX WARN: Code duplicated, block: B:266:0x0402  */
    /* JADX WARN: Code duplicated, block: B:269:0x0491  */
    /* JADX WARN: Code duplicated, block: B:26:0x0059  */
    /* JADX WARN: Code duplicated, block: B:271:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:274:0x04c3  */
    /* JADX WARN: Code duplicated, block: B:276:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:27:0x005c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0060  */
    /* JADX WARN: Code duplicated, block: B:31:0x0066  */
    /* JADX WARN: Code duplicated, block: B:32:0x0069  */
    /* JADX WARN: Code duplicated, block: B:36:0x0074  */
    /* JADX WARN: Code duplicated, block: B:37:0x0077  */
    /* JADX WARN: Code duplicated, block: B:39:0x007b  */
    /* JADX WARN: Code duplicated, block: B:41:0x0083  */
    /* JADX WARN: Code duplicated, block: B:42:0x0086  */
    /* JADX WARN: Code duplicated, block: B:47:0x0093  */
    /* JADX WARN: Code duplicated, block: B:48:0x0096  */
    /* JADX WARN: Code duplicated, block: B:50:0x009a  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a0  */
    /* JADX WARN: Code duplicated, block: B:53:0x00a3  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ae  */
    /* JADX WARN: Code duplicated, block: B:58:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:60:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:62:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:63:0x00be  */
    /* JADX WARN: Code duplicated, block: B:67:0x00c7  */
    /* JADX WARN: Code duplicated, block: B:68:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:70:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d8  */
    /* JADX WARN: Code duplicated, block: B:73:0x00db  */
    /* JADX WARN: Code duplicated, block: B:77:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:78:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:80:0x00f0  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f6  */
    /* JADX WARN: Code duplicated, block: B:83:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:87:0x0103  */
    /* JADX WARN: Code duplicated, block: B:88:0x0106  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0114  */
    /* JADX WARN: Code duplicated, block: B:93:0x0117  */
    /* JADX WARN: Code duplicated, block: B:98:0x0126  */
    /* JADX WARN: Code duplicated, block: B:99:0x0129  */
    public final void DecorationBox(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z, final boolean z2, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z3, final Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, Function2<? super Composer, ? super Integer, Unit> function9, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        int i5;
        boolean z4;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        final boolean z5;
        int i11;
        int i12;
        int i13;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        int i29;
        int i30;
        boolean z6;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function11;
        final Function2<? super Composer, ? super Integer, Unit> function12;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final Function2<? super Composer, ? super Integer, Unit> function15;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues2;
        final Function2<? super Composer, ? super Integer, Unit> function16;
        final boolean z7;
        final Function2<? super Composer, ? super Integer, Unit> function17;
        final Function2<? super Composer, ? super Integer, Unit> function18;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function19;
        Function2<? super Composer, ? super Integer, Unit> function20;
        Function2<? super Composer, ? super Integer, Unit> function21;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Function2<? super Composer, ? super Integer, Unit> function23;
        Function2<? super Composer, ? super Integer, Unit> function24;
        Function2<? super Composer, ? super Integer, Unit> function25;
        final TextFieldColors textFieldColorsColors;
        PaddingValues paddingValuesM2789contentPaddinga9UjIt4$default;
        PaddingValues paddingValues3;
        Function2<? super Composer, ? super Integer, Unit> function26;
        Function2<? super Composer, ? super Integer, Unit> function27;
        int i31;
        Function2<? super Composer, ? super Integer, Unit> function28;
        Function2<? super Composer, ? super Integer, Unit> function29;
        TextFieldColors textFieldColors3;
        Function2<? super Composer, ? super Integer, Unit> function30;
        boolean z8;
        Function2<? super Composer, ? super Integer, Unit> function31;
        boolean z9;
        boolean z10;
        boolean z11;
        Object objRememberedValue;
        ComposableLambda composableLambdaRememberComposableLambda;
        int i32;
        Composer composerStartRestartGroup = composer.startRestartGroup(-1732281618);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,prefix,suffix,supportingText,colors,contentPadding,container)1170@61544L129,1176@61727L751:TextFieldDefaults.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) == 0) {
            if ((i & 48) == 0) {
                i4 |= composerStartRestartGroup.changedInstance(function2) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                i4 |= 384;
            } else if ((i & 384) == 0) {
                if (composerStartRestartGroup.changed(z)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i3 & 8) != 0) {
                if ((i & 3072) == 0) {
                    z4 = z2;
                    if (composerStartRestartGroup.changed(z4)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                i7 = 8192;
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i8 = 16384;
                    } else {
                        i8 = 8192;
                    }
                    i4 |= i8;
                }
                if ((i3 & 32) != 0) {
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    if (composerStartRestartGroup.changed(interactionSource)) {
                        i9 = 131072;
                    } else {
                        i9 = 65536;
                    }
                    i4 |= i9;
                }
                i10 = i3 & 64;
                if (i10 != 0) {
                    i4 |= 1572864;
                    z5 = z3;
                } else {
                    z5 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z5)) {
                            i11 = 1048576;
                        } else {
                            i11 = 524288;
                        }
                        i4 |= i11;
                    }
                }
                i12 = i3 & 128;
                if (i12 != 0) {
                    i4 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function3)) {
                        i13 = 8388608;
                    } else {
                        i13 = 4194304;
                    }
                    i4 |= i13;
                }
                i14 = i3 & 256;
                if (i14 != 0) {
                    if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i15 = 67108864;
                        } else {
                            i15 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i15;
                    }
                    i16 = i3 & 512;
                    if (i16 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function5)) {
                                i17 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i17 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i17;
                        }
                        i18 = i3 & 1024;
                        if (i18 != 0) {
                            i19 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i20 = 4;
                            } else {
                                i20 = 2;
                            }
                            i19 = i2 | i20;
                        } else {
                            i19 = i2;
                        }
                        i21 = i3 & 2048;
                        if (i21 != 0) {
                            i19 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i22 = 32;
                            } else {
                                i22 = 16;
                            }
                            i19 |= i22;
                        }
                        i23 = i19;
                        i24 = i3 & 4096;
                        if (i24 != 0) {
                            i25 = i23 | 384;
                        } else if ((i2 & 384) == 0) {
                            i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                        } else {
                            i25 = i23;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i27 = i25;
                            if ((i2 & 3072) == 0) {
                                i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                            }
                            if ((i2 & 24576) != 0) {
                                if ((i3 & 16384) == 0 && composerStartRestartGroup.changed(textFieldColors)) {
                                    i7 = 16384;
                                }
                                i27 |= i7;
                            }
                            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                                if ((i3 & 32768) == 0 || !composerStartRestartGroup.changed(paddingValues)) {
                                    i32 = 65536;
                                } else {
                                    i32 = 131072;
                                }
                                i27 |= i32;
                            }
                            i28 = i3 & 65536;
                            if (i28 != 0) {
                                i27 |= 1572864;
                            } else if ((i2 & 1572864) == 0) {
                                if (composerStartRestartGroup.changedInstance(function10)) {
                                    i29 = 1048576;
                                } else {
                                    i29 = 524288;
                                }
                                i27 |= i29;
                            }
                            if ((i3 & 131072) != 0) {
                                i27 |= 12582912;
                            } else if ((i2 & 12582912) == 0) {
                                if (composerStartRestartGroup.changed(this)) {
                                    i30 = 8388608;
                                } else {
                                    i30 = 4194304;
                                }
                                i27 |= i30;
                            }
                            if ((i4 & 306783379) == 306783378 || (i27 & 4793491) != 4793490) {
                                z6 = true;
                            } else {
                                z6 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                                composerStartRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i10 != 0) {
                                        z5 = false;
                                    }
                                    if (i12 != 0) {
                                        function19 = null;
                                    } else {
                                        function19 = function3;
                                    }
                                    if (i14 != 0) {
                                        function20 = null;
                                    } else {
                                        function20 = function4;
                                    }
                                    if (i16 != 0) {
                                        function21 = null;
                                    } else {
                                        function21 = function5;
                                    }
                                    if (i18 != 0) {
                                        function22 = null;
                                    } else {
                                        function22 = function6;
                                    }
                                    if (i21 != 0) {
                                        function23 = null;
                                    } else {
                                        function23 = function7;
                                    }
                                    if (i24 != 0) {
                                        function24 = null;
                                    } else {
                                        function24 = function8;
                                    }
                                    if (i26 != 0) {
                                        function25 = null;
                                    } else {
                                        function25 = function9;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                        i27 &= -57345;
                                    } else {
                                        textFieldColorsColors = textFieldColors;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        i27 &= -458753;
                                    } else {
                                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                    }
                                    if (i28 != 0) {
                                        PaddingValues paddingValues4 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                        Function2<? super Composer, ? super Integer, Unit> function32 = function19;
                                        TextFieldColors textFieldColors4 = textFieldColorsColors;
                                        ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i33) {
                                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                                if (!composer3.shouldExecute((i33 & 3) != 2, i33 & 1)) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(-896270173, i33, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                                }
                                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        }, composerStartRestartGroup, 54);
                                        paddingValues3 = paddingValues4;
                                        function26 = function21;
                                        function27 = function24;
                                        i31 = i27;
                                        function28 = function25;
                                        function29 = function23;
                                        textFieldColors3 = textFieldColors4;
                                        function30 = composableLambdaRememberComposableLambda2;
                                        z8 = z5;
                                        function31 = function22;
                                        z9 = true;
                                        function3 = function32;
                                    } else {
                                        TextFieldColors textFieldColors5 = textFieldColorsColors;
                                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                        function3 = function19;
                                        function26 = function21;
                                        function27 = function24;
                                        i31 = i27;
                                        function28 = function25;
                                        function29 = function23;
                                        textFieldColors3 = textFieldColors5;
                                        function30 = function10;
                                        z8 = z5;
                                        function31 = function22;
                                        z9 = true;
                                    }
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 16384) != 0) {
                                        i27 &= -57345;
                                    }
                                    if ((32768 & i3) != 0) {
                                        i27 &= -458753;
                                    }
                                    function3 = function3;
                                    function20 = function4;
                                    function26 = function5;
                                    function29 = function7;
                                    function27 = function8;
                                    function28 = function9;
                                    paddingValues3 = paddingValues;
                                    function30 = function10;
                                    z8 = z5;
                                    i31 = i27;
                                    z9 = true;
                                    function31 = function6;
                                    textFieldColors3 = textFieldColors;
                                }
                                composerStartRestartGroup.endDefaults();
                                Function2<? super Composer, ? super Integer, Unit> function33 = function27;
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                                }
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                                if ((i4 & 14) == 4) {
                                    z10 = z9;
                                } else {
                                    z10 = r19;
                                }
                                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z11 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                String text = ((TransformedText) objRememberedValue).getText().getText();
                                TextFieldType textFieldType = TextFieldType.Outlined;
                                TextFieldLabelPosition.Attached attached = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                                if (function3 == null) {
                                    composerStartRestartGroup.startReplaceGroup(1927058812);
                                    composerStartRestartGroup.endReplaceGroup();
                                    composableLambdaRememberComposableLambda = null;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(1927058813);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                            invoke(textFieldLabelScope, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i33) {
                                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i33 & 17) != 16, i33 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-1459717586, i33, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                            }
                                            function3.invoke(composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    composerStartRestartGroup.endReplaceGroup();
                                }
                                int i33 = i4 >> 9;
                                int i34 = i31 << 21;
                                int i35 = ((i4 << 3) & 896) | 6 | (458752 & i33) | (3670016 & i33) | (i34 & 29360128) | (i34 & 234881024) | (i34 & 1879048192);
                                int i36 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i33 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                                composer2 = composerStartRestartGroup;
                                Function2<? super Composer, ? super Integer, Unit> function34 = function20;
                                TextFieldImplKt.CommonDecorationBox(textFieldType, text, function2, attached, composableLambdaRememberComposableLambda, function34, function26, function31, function29, function33, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i35, i36);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                function14 = function33;
                                function15 = function28;
                                paddingValues2 = paddingValues3;
                                function16 = function30;
                                function12 = function31;
                                function13 = function29;
                                function17 = function34;
                                function11 = function26;
                                z7 = z8;
                                textFieldColors2 = textFieldColors3;
                            } else {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                function11 = function5;
                                function12 = function6;
                                function13 = function7;
                                function14 = function8;
                                function15 = function9;
                                textFieldColors2 = textFieldColors;
                                paddingValues2 = paddingValues;
                                function16 = function10;
                                z7 = z5;
                                function17 = function4;
                            }
                            function18 = function3;
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i27 = i25 | 3072;
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0) {
                                i7 = 16384;
                            }
                            i27 |= i7;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i32 = 65536;
                            } else {
                                i32 = 65536;
                            }
                            i27 |= i32;
                        }
                        i28 = i3 & 65536;
                        if (i28 != 0) {
                            i27 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i29 = 1048576;
                            } else {
                                i29 = 524288;
                            }
                            i27 |= i29;
                        }
                        if ((i3 & 131072) != 0) {
                            i27 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i27 |= i30;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                            if ((i & 1) != 0) {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues5 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function35 = function19;
                                    TextFieldColors textFieldColors6 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i37) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i37 & 3) != 2, i37 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i37, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues5;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors6;
                                    function30 = composableLambdaRememberComposableLambda3;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function35;
                                } else {
                                    TextFieldColors textFieldColors7 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors7;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            } else {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues6 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function36 = function19;
                                    TextFieldColors textFieldColors8 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i37) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i37 & 3) != 2, i37 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i37, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues6;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors8;
                                    function30 = composableLambdaRememberComposableLambda4;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function36;
                                } else {
                                    TextFieldColors textFieldColors9 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors9;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            Function2<? super Composer, ? super Integer, Unit> function37 = function27;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z10 = z9;
                            } else {
                                z10 = r19;
                            }
                            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z11) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text2 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType2 = TextFieldType.Outlined;
                            TextFieldLabelPosition.Attached attached2 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function3 == null) {
                                composerStartRestartGroup.startReplaceGroup(1927058812);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambdaRememberComposableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1927058813);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i37) {
                                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i37 & 17) != 16, i37 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1459717586, i37, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                        }
                                        function3.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            int i37 = i4 >> 9;
                            int i38 = i31 << 21;
                            int i39 = ((i4 << 3) & 896) | 6 | (458752 & i37) | (3670016 & i37) | (i38 & 29360128) | (i38 & 234881024) | (i38 & 1879048192);
                            int i310 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i37 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                            composer2 = composerStartRestartGroup;
                            Function2<? super Composer, ? super Integer, Unit> function38 = function20;
                            TextFieldImplKt.CommonDecorationBox(textFieldType2, text2, function2, attached2, composableLambdaRememberComposableLambda, function38, function26, function31, function29, function37, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i39, i310);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function14 = function37;
                            function15 = function28;
                            paddingValues2 = paddingValues3;
                            function16 = function30;
                            function12 = function31;
                            function13 = function29;
                            function17 = function38;
                            function11 = function26;
                            z7 = z8;
                            textFieldColors2 = textFieldColors3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function11 = function5;
                            function12 = function6;
                            function13 = function7;
                            function14 = function8;
                            function15 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function16 = function10;
                            z7 = z5;
                            function17 = function4;
                        }
                        function18 = function3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i18 = i3 & 1024;
                    if (i18 != 0) {
                        i19 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i2 | i20;
                    } else {
                        i19 = i2;
                    }
                    i21 = i3 & 2048;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i19 |= i22;
                    }
                    i23 = i19;
                    i24 = i3 & 4096;
                    if (i24 != 0) {
                        i25 = i23 | 384;
                    } else if ((i2 & 384) == 0) {
                        i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                    } else {
                        i25 = i23;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i27 = i25;
                        if ((i2 & 3072) == 0) {
                            i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                        }
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0) {
                                i7 = 16384;
                            }
                            i27 |= i7;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i32 = 65536;
                            } else {
                                i32 = 65536;
                            }
                            i27 |= i32;
                        }
                        i28 = i3 & 65536;
                        if (i28 != 0) {
                            i27 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i29 = 1048576;
                            } else {
                                i29 = 524288;
                            }
                            i27 |= i29;
                        }
                        if ((i3 & 131072) != 0) {
                            i27 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i27 |= i30;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                            if ((i & 1) != 0) {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues7 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function39 = function19;
                                    TextFieldColors textFieldColors10 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i311) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i311 & 3) != 2, i311 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i311, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues7;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors10;
                                    function30 = composableLambdaRememberComposableLambda5;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function39;
                                } else {
                                    TextFieldColors textFieldColors11 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors11;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            } else {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues8 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function310 = function19;
                                    TextFieldColors textFieldColors12 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i311) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i311 & 3) != 2, i311 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i311, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues8;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors12;
                                    function30 = composableLambdaRememberComposableLambda6;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function310;
                                } else {
                                    TextFieldColors textFieldColors13 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors13;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            Function2<? super Composer, ? super Integer, Unit> function311 = function27;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z10 = z9;
                            } else {
                                z10 = r19;
                            }
                            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z11) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text3 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType3 = TextFieldType.Outlined;
                            TextFieldLabelPosition.Attached attached3 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function3 == null) {
                                composerStartRestartGroup.startReplaceGroup(1927058812);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambdaRememberComposableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1927058813);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311) {
                                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311 & 17) != 16, i311 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1459717586, i311, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                        }
                                        function3.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            int i311 = i4 >> 9;
                            int i312 = i31 << 21;
                            int i313 = ((i4 << 3) & 896) | 6 | (458752 & i311) | (3670016 & i311) | (i312 & 29360128) | (i312 & 234881024) | (i312 & 1879048192);
                            int i314 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                            composer2 = composerStartRestartGroup;
                            Function2<? super Composer, ? super Integer, Unit> function312 = function20;
                            TextFieldImplKt.CommonDecorationBox(textFieldType3, text3, function2, attached3, composableLambdaRememberComposableLambda, function312, function26, function31, function29, function311, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i313, i314);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function14 = function311;
                            function15 = function28;
                            paddingValues2 = paddingValues3;
                            function16 = function30;
                            function12 = function31;
                            function13 = function29;
                            function17 = function312;
                            function11 = function26;
                            z7 = z8;
                            textFieldColors2 = textFieldColors3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function11 = function5;
                            function12 = function6;
                            function13 = function7;
                            function14 = function8;
                            function15 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function16 = function10;
                            z7 = z5;
                            function17 = function4;
                        }
                        function18 = function3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 = i25 | 3072;
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues9 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function313 = function19;
                                TextFieldColors textFieldColors14 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i315) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i315 & 3) != 2, i315 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i315, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues9;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors14;
                                function30 = composableLambdaRememberComposableLambda7;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function313;
                            } else {
                                TextFieldColors textFieldColors15 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors15;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues10 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function314 = function19;
                                TextFieldColors textFieldColors16 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i315) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i315 & 3) != 2, i315 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i315, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues10;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors16;
                                function30 = composableLambdaRememberComposableLambda8;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function314;
                            } else {
                                TextFieldColors textFieldColors17 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors17;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function315 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text4 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType4 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached4 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i315) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i315 & 17) != 16, i315 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i315, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i315 = i4 >> 9;
                        int i316 = i31 << 21;
                        int i317 = ((i4 << 3) & 896) | 6 | (458752 & i315) | (3670016 & i315) | (i316 & 29360128) | (i316 & 234881024) | (i316 & 1879048192);
                        int i318 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i315 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function316 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType4, text4, function2, attached4, composableLambdaRememberComposableLambda, function316, function26, function31, function29, function315, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i317, i318);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function315;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function316;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 100663296;
                i16 = i3 & 512;
                if (i16 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i17 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i17 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 1024;
                    if (i18 != 0) {
                        i19 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i2 | i20;
                    } else {
                        i19 = i2;
                    }
                    i21 = i3 & 2048;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i19 |= i22;
                    }
                    i23 = i19;
                    i24 = i3 & 4096;
                    if (i24 != 0) {
                        i25 = i23 | 384;
                    } else if ((i2 & 384) == 0) {
                        i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                    } else {
                        i25 = i23;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i27 = i25;
                        if ((i2 & 3072) == 0) {
                            i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                        }
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0) {
                                i7 = 16384;
                            }
                            i27 |= i7;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i32 = 65536;
                            } else {
                                i32 = 65536;
                            }
                            i27 |= i32;
                        }
                        i28 = i3 & 65536;
                        if (i28 != 0) {
                            i27 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i29 = 1048576;
                            } else {
                                i29 = 524288;
                            }
                            i27 |= i29;
                        }
                        if ((i3 & 131072) != 0) {
                            i27 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i27 |= i30;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                            if ((i & 1) != 0) {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues11 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function317 = function19;
                                    TextFieldColors textFieldColors18 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i319) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i319 & 3) != 2, i319 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i319, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues11;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors18;
                                    function30 = composableLambdaRememberComposableLambda9;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function317;
                                } else {
                                    TextFieldColors textFieldColors19 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors19;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            } else {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues12 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function318 = function19;
                                    TextFieldColors textFieldColors110 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i319) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i319 & 3) != 2, i319 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i319, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues12;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors110;
                                    function30 = composableLambdaRememberComposableLambda10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function318;
                                } else {
                                    TextFieldColors textFieldColors111 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors111;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            Function2<? super Composer, ? super Integer, Unit> function319 = function27;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z10 = z9;
                            } else {
                                z10 = r19;
                            }
                            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z11) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text5 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType5 = TextFieldType.Outlined;
                            TextFieldLabelPosition.Attached attached5 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function3 == null) {
                                composerStartRestartGroup.startReplaceGroup(1927058812);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambdaRememberComposableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1927058813);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i319) {
                                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i319 & 17) != 16, i319 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1459717586, i319, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                        }
                                        function3.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            int i319 = i4 >> 9;
                            int i3110 = i31 << 21;
                            int i3111 = ((i4 << 3) & 896) | 6 | (458752 & i319) | (3670016 & i319) | (i3110 & 29360128) | (i3110 & 234881024) | (i3110 & 1879048192);
                            int i3112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i319 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                            composer2 = composerStartRestartGroup;
                            Function2<? super Composer, ? super Integer, Unit> function3110 = function20;
                            TextFieldImplKt.CommonDecorationBox(textFieldType5, text5, function2, attached5, composableLambdaRememberComposableLambda, function3110, function26, function31, function29, function319, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111, i3112);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function14 = function319;
                            function15 = function28;
                            paddingValues2 = paddingValues3;
                            function16 = function30;
                            function12 = function31;
                            function13 = function29;
                            function17 = function3110;
                            function11 = function26;
                            z7 = z8;
                            textFieldColors2 = textFieldColors3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function11 = function5;
                            function12 = function6;
                            function13 = function7;
                            function14 = function8;
                            function15 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function16 = function10;
                            z7 = z5;
                            function17 = function4;
                        }
                        function18 = function3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 = i25 | 3072;
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues13 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111 = function19;
                                TextFieldColors textFieldColors112 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3113 & 3) != 2, i3113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues13;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors112;
                                function30 = composableLambdaRememberComposableLambda11;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3111;
                            } else {
                                TextFieldColors textFieldColors113 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors113;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues14 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3112 = function19;
                                TextFieldColors textFieldColors114 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3113 & 3) != 2, i3113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues14;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors114;
                                function30 = composableLambdaRememberComposableLambda12;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3112;
                            } else {
                                TextFieldColors textFieldColors115 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors115;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function3113 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text6 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType6 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached6 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3113) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3113 & 17) != 16, i3113 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i3113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i3113 = i4 >> 9;
                        int i3114 = i31 << 21;
                        int i3115 = ((i4 << 3) & 896) | 6 | (458752 & i3113) | (3670016 & i3113) | (i3114 & 29360128) | (i3114 & 234881024) | (i3114 & 1879048192);
                        int i3116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function3114 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType6, text6, function2, attached6, composableLambdaRememberComposableLambda, function3114, function26, function31, function29, function3113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3115, i3116);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function3113;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function3114;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues15 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3115 = function19;
                                TextFieldColors textFieldColors116 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3117) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3117 & 3) != 2, i3117 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues15;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors116;
                                function30 = composableLambdaRememberComposableLambda13;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3115;
                            } else {
                                TextFieldColors textFieldColors117 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors117;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues16 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3116 = function19;
                                TextFieldColors textFieldColors118 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3117) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3117 & 3) != 2, i3117 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues16;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors118;
                                function30 = composableLambdaRememberComposableLambda14;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3116;
                            } else {
                                TextFieldColors textFieldColors119 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors119;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function3117 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text7 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType7 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached7 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3117) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3117 & 17) != 16, i3117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i3117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i3117 = i4 >> 9;
                        int i3118 = i31 << 21;
                        int i3119 = ((i4 << 3) & 896) | 6 | (458752 & i3117) | (3670016 & i3117) | (i3118 & 29360128) | (i3118 & 234881024) | (i3118 & 1879048192);
                        int i31110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function3118 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType7, text7, function2, attached7, composableLambdaRememberComposableLambda, function3118, function26, function31, function29, function3117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3119, i31110);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function3117;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function3118;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues17 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3119 = function19;
                            TextFieldColors textFieldColors1110 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111 & 3) != 2, i31111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i31111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues17;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1110;
                            function30 = composableLambdaRememberComposableLambda15;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3119;
                        } else {
                            TextFieldColors textFieldColors1111 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues18 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31110 = function19;
                            TextFieldColors textFieldColors1112 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda16 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111 & 3) != 2, i31111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i31111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues18;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1112;
                            function30 = composableLambdaRememberComposableLambda16;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function31110;
                        } else {
                            TextFieldColors textFieldColors1113 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1113;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function31111 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text8 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType8 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached8 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111 & 17) != 16, i31111 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i31111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i31111 = i4 >> 9;
                    int i31112 = i31 << 21;
                    int i31113 = ((i4 << 3) & 896) | 6 | (458752 & i31111) | (3670016 & i31111) | (i31112 & 29360128) | (i31112 & 234881024) | (i31112 & 1879048192);
                    int i31114 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function31112 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType8, text8, function2, attached8, composableLambdaRememberComposableLambda, function31112, function26, function31, function29, function31111, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31113, i31114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function31111;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function31112;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z4 = z2;
            i7 = 8192;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(interactionSource)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            i10 = i3 & 64;
            if (i10 != 0) {
                i4 |= 1572864;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
            }
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i4 |= i13;
            }
            i14 = i3 & 256;
            if (i14 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i15 = 67108864;
                    } else {
                        i15 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 512;
                if (i16 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i17 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i17 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 1024;
                    if (i18 != 0) {
                        i19 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i2 | i20;
                    } else {
                        i19 = i2;
                    }
                    i21 = i3 & 2048;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i19 |= i22;
                    }
                    i23 = i19;
                    i24 = i3 & 4096;
                    if (i24 != 0) {
                        i25 = i23 | 384;
                    } else if ((i2 & 384) == 0) {
                        i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                    } else {
                        i25 = i23;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i27 = i25;
                        if ((i2 & 3072) == 0) {
                            i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                        }
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0) {
                                i7 = 16384;
                            }
                            i27 |= i7;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i32 = 65536;
                            } else {
                                i32 = 65536;
                            }
                            i27 |= i32;
                        }
                        i28 = i3 & 65536;
                        if (i28 != 0) {
                            i27 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i29 = 1048576;
                            } else {
                                i29 = 524288;
                            }
                            i27 |= i29;
                        }
                        if ((i3 & 131072) != 0) {
                            i27 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i27 |= i30;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                            if ((i & 1) != 0) {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues19 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function31113 = function19;
                                    TextFieldColors textFieldColors1114 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda17 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31115) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31115 & 3) != 2, i31115 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i31115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1114;
                                    function30 = composableLambdaRememberComposableLambda17;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function31113;
                                } else {
                                    TextFieldColors textFieldColors1115 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1115;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            } else {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues110 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function31114 = function19;
                                    TextFieldColors textFieldColors1116 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda18 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31115) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31115 & 3) != 2, i31115 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i31115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues110;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1116;
                                    function30 = composableLambdaRememberComposableLambda18;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function31114;
                                } else {
                                    TextFieldColors textFieldColors1117 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1117;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            Function2<? super Composer, ? super Integer, Unit> function31115 = function27;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z10 = z9;
                            } else {
                                z10 = r19;
                            }
                            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z11) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text9 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType9 = TextFieldType.Outlined;
                            TextFieldLabelPosition.Attached attached9 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function3 == null) {
                                composerStartRestartGroup.startReplaceGroup(1927058812);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambdaRememberComposableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1927058813);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31115) {
                                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31115 & 17) != 16, i31115 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1459717586, i31115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                        }
                                        function3.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            int i31115 = i4 >> 9;
                            int i31116 = i31 << 21;
                            int i31117 = ((i4 << 3) & 896) | 6 | (458752 & i31115) | (3670016 & i31115) | (i31116 & 29360128) | (i31116 & 234881024) | (i31116 & 1879048192);
                            int i31118 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31115 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                            composer2 = composerStartRestartGroup;
                            Function2<? super Composer, ? super Integer, Unit> function31116 = function20;
                            TextFieldImplKt.CommonDecorationBox(textFieldType9, text9, function2, attached9, composableLambdaRememberComposableLambda, function31116, function26, function31, function29, function31115, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31117, i31118);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function14 = function31115;
                            function15 = function28;
                            paddingValues2 = paddingValues3;
                            function16 = function30;
                            function12 = function31;
                            function13 = function29;
                            function17 = function31116;
                            function11 = function26;
                            z7 = z8;
                            textFieldColors2 = textFieldColors3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function11 = function5;
                            function12 = function6;
                            function13 = function7;
                            function14 = function8;
                            function15 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function16 = function10;
                            z7 = z5;
                            function17 = function4;
                        }
                        function18 = function3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 = i25 | 3072;
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues111 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31117 = function19;
                                TextFieldColors textFieldColors1118 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda19 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31119) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31119 & 3) != 2, i31119 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i31119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues111;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors1118;
                                function30 = composableLambdaRememberComposableLambda19;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function31117;
                            } else {
                                TextFieldColors textFieldColors1119 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors1119;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues112 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31118 = function19;
                                TextFieldColors textFieldColors11110 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda110 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31119) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31119 & 3) != 2, i31119 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i31119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues112;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11110;
                                function30 = composableLambdaRememberComposableLambda110;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function31118;
                            } else {
                                TextFieldColors textFieldColors11111 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function31119 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text10 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType10 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached10 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31119) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31119 & 17) != 16, i31119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i31119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i31119 = i4 >> 9;
                        int i311110 = i31 << 21;
                        int i311111 = ((i4 << 3) & 896) | 6 | (458752 & i31119) | (3670016 & i31119) | (i311110 & 29360128) | (i311110 & 234881024) | (i311110 & 1879048192);
                        int i311112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31119 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function311110 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType10, text10, function2, attached10, composableLambdaRememberComposableLambda, function311110, function26, function31, function29, function31119, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111, i311112);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function31119;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function311110;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues113 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111 = function19;
                                TextFieldColors textFieldColors11112 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda111 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311113 & 3) != 2, i311113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues113;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11112;
                                function30 = composableLambdaRememberComposableLambda111;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311111;
                            } else {
                                TextFieldColors textFieldColors11113 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11113;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues114 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311112 = function19;
                                TextFieldColors textFieldColors11114 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda112 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311113 & 3) != 2, i311113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues114;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11114;
                                function30 = composableLambdaRememberComposableLambda112;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311112;
                            } else {
                                TextFieldColors textFieldColors11115 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11115;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function311113 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text11 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType11 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached11 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311113) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311113 & 17) != 16, i311113 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i311113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i311113 = i4 >> 9;
                        int i311114 = i31 << 21;
                        int i311115 = ((i4 << 3) & 896) | 6 | (458752 & i311113) | (3670016 & i311113) | (i311114 & 29360128) | (i311114 & 234881024) | (i311114 & 1879048192);
                        int i311116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function311114 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType11, text11, function2, attached11, composableLambdaRememberComposableLambda, function311114, function26, function31, function29, function311113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311115, i311116);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function311113;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function311114;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues115 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311115 = function19;
                            TextFieldColors textFieldColors11116 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda113 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311117 & 3) != 2, i311117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues115;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11116;
                            function30 = composableLambdaRememberComposableLambda113;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311115;
                        } else {
                            TextFieldColors textFieldColors11117 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11117;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues116 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311116 = function19;
                            TextFieldColors textFieldColors11118 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda114 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311117 & 3) != 2, i311117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues116;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11118;
                            function30 = composableLambdaRememberComposableLambda114;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311116;
                        } else {
                            TextFieldColors textFieldColors11119 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11119;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function311117 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text12 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType12 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached12 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311117) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311117 & 17) != 16, i311117 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i311117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i311117 = i4 >> 9;
                    int i311118 = i31 << 21;
                    int i311119 = ((i4 << 3) & 896) | 6 | (458752 & i311117) | (3670016 & i311117) | (i311118 & 29360128) | (i311118 & 234881024) | (i311118 & 1879048192);
                    int i3111110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function311118 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType12, text12, function2, attached12, composableLambdaRememberComposableLambda, function311118, function26, function31, function29, function311117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311119, i3111110);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function311117;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function311118;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i16 = i3 & 512;
            if (i16 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i17 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i17 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues117 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311119 = function19;
                                TextFieldColors textFieldColors111110 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda115 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111111) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111111 & 3) != 2, i3111111 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues117;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111110;
                                function30 = composableLambdaRememberComposableLambda115;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311119;
                            } else {
                                TextFieldColors textFieldColors111111 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111111;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues118 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111110 = function19;
                                TextFieldColors textFieldColors111112 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda116 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111111) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111111 & 3) != 2, i3111111 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues118;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111112;
                                function30 = composableLambdaRememberComposableLambda116;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3111110;
                            } else {
                                TextFieldColors textFieldColors111113 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111113;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function3111111 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text13 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType13 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached13 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111 & 17) != 16, i3111111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i3111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i3111111 = i4 >> 9;
                        int i3111112 = i31 << 21;
                        int i3111113 = ((i4 << 3) & 896) | 6 | (458752 & i3111111) | (3670016 & i3111111) | (i3111112 & 29360128) | (i3111112 & 234881024) | (i3111112 & 1879048192);
                        int i3111114 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function3111112 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType13, text13, function2, attached13, composableLambdaRememberComposableLambda, function3111112, function26, function31, function29, function3111111, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111113, i3111114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function3111111;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function3111112;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues119 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111113 = function19;
                            TextFieldColors textFieldColors111114 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda117 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111115) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111115 & 3) != 2, i3111115 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues119;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111114;
                            function30 = composableLambdaRememberComposableLambda117;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111113;
                        } else {
                            TextFieldColors textFieldColors111115 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111115;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues1110 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111114 = function19;
                            TextFieldColors textFieldColors111116 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda118 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111115) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111115 & 3) != 2, i3111115 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues1110;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111116;
                            function30 = composableLambdaRememberComposableLambda118;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111114;
                        } else {
                            TextFieldColors textFieldColors111117 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111117;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function3111115 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text14 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType14 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached14 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111115) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111115 & 17) != 16, i3111115 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i3111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i3111115 = i4 >> 9;
                    int i3111116 = i31 << 21;
                    int i3111117 = ((i4 << 3) & 896) | 6 | (458752 & i3111115) | (3670016 & i3111115) | (i3111116 & 29360128) | (i3111116 & 234881024) | (i3111116 & 1879048192);
                    int i3111118 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111115 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function3111116 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType14, text14, function2, attached14, composableLambdaRememberComposableLambda, function3111116, function26, function31, function29, function3111115, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111117, i3111118);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function3111115;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function3111116;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i2 | i20;
            } else {
                i19 = i2;
            }
            i21 = i3 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i3 & 4096;
            if (i24 != 0) {
                i25 = i23 | 384;
            } else if ((i2 & 384) == 0) {
                i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
            } else {
                i25 = i23;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i27 = i25;
                if ((i2 & 3072) == 0) {
                    i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues1111 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111117 = function19;
                            TextFieldColors textFieldColors111118 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda119 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111119) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111119 & 3) != 2, i3111119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues1111;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111118;
                            function30 = composableLambdaRememberComposableLambda119;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111117;
                        } else {
                            TextFieldColors textFieldColors111119 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111119;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues1112 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111118 = function19;
                            TextFieldColors textFieldColors1111110 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda1110 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111119) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111119 & 3) != 2, i3111119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues1112;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111110;
                            function30 = composableLambdaRememberComposableLambda1110;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111118;
                        } else {
                            TextFieldColors textFieldColors1111111 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111111;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function3111119 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text15 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType15 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached15 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111119) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111119 & 17) != 16, i3111119 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i3111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i3111119 = i4 >> 9;
                    int i31111110 = i31 << 21;
                    int i31111111 = ((i4 << 3) & 896) | 6 | (458752 & i3111119) | (3670016 & i3111119) | (i31111110 & 29360128) | (i31111110 & 234881024) | (i31111110 & 1879048192);
                    int i31111112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111119 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function31111110 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType15, text15, function2, attached15, composableLambdaRememberComposableLambda, function31111110, function26, function31, function29, function3111119, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111, i31111112);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function3111119;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function31111110;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 = i25 | 3072;
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i7 = 16384;
                }
                i27 |= i7;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i27 |= i32;
            }
            i28 = i3 & 65536;
            if (i28 != 0) {
                i27 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i27 |= i29;
            }
            if ((i3 & 131072) != 0) {
                i27 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i27 |= i30;
            }
            if ((i4 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1113 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111 = function19;
                        TextFieldColors textFieldColors1111112 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda1111 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111113) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111113 & 3) != 2, i31111113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1113;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111112;
                        function30 = composableLambdaRememberComposableLambda1111;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111111;
                    } else {
                        TextFieldColors textFieldColors1111113 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111113;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1114 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111112 = function19;
                        TextFieldColors textFieldColors1111114 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda1112 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111113) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111113 & 3) != 2, i31111113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1114;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111114;
                        function30 = composableLambdaRememberComposableLambda1112;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111112;
                    } else {
                        TextFieldColors textFieldColors1111115 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111115;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                }
                composerStartRestartGroup.endDefaults();
                Function2<? super Composer, ? super Integer, Unit> function31111113 = function27;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z10 = z9;
                } else {
                    z10 = r19;
                }
                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z11) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text16 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType16 = TextFieldType.Outlined;
                TextFieldLabelPosition.Attached attached16 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1927058812);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1927058813);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111113) {
                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111113 & 17) != 16, i31111113 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1459717586, i31111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                            }
                            function3.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i31111113 = i4 >> 9;
                int i31111114 = i31 << 21;
                int i31111115 = ((i4 << 3) & 896) | 6 | (458752 & i31111113) | (3670016 & i31111113) | (i31111114 & 29360128) | (i31111114 & 234881024) | (i31111114 & 1879048192);
                int i31111116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                composer2 = composerStartRestartGroup;
                Function2<? super Composer, ? super Integer, Unit> function31111114 = function20;
                TextFieldImplKt.CommonDecorationBox(textFieldType16, text16, function2, attached16, composableLambdaRememberComposableLambda, function31111114, function26, function31, function29, function31111113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111115, i31111116);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function31111113;
                function15 = function28;
                paddingValues2 = paddingValues3;
                function16 = function30;
                function12 = function31;
                function13 = function29;
                function17 = function31111114;
                function11 = function26;
                z7 = z8;
                textFieldColors2 = textFieldColors3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function11 = function5;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                function15 = function9;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function16 = function10;
                z7 = z5;
                function17 = function4;
            }
            function18 = function3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        if ((i3 & 4) != 0) {
            i4 |= 384;
        } else if ((i & 384) == 0) {
            if (composerStartRestartGroup.changed(z)) {
                i5 = 256;
            } else {
                i5 = 128;
            }
            i4 |= i5;
        }
        if ((i3 & 8) != 0) {
            if ((i & 3072) == 0) {
                z4 = z2;
                if (composerStartRestartGroup.changed(z4)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            i7 = 8192;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i8 = 16384;
                } else {
                    i8 = 8192;
                }
                i4 |= i8;
            }
            if ((i3 & 32) != 0) {
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                if (composerStartRestartGroup.changed(interactionSource)) {
                    i9 = 131072;
                } else {
                    i9 = 65536;
                }
                i4 |= i9;
            }
            i10 = i3 & 64;
            if (i10 != 0) {
                i4 |= 1572864;
                z5 = z3;
            } else {
                z5 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z5)) {
                        i11 = 1048576;
                    } else {
                        i11 = 524288;
                    }
                    i4 |= i11;
                }
            }
            i12 = i3 & 128;
            if (i12 != 0) {
                i4 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function3)) {
                    i13 = 8388608;
                } else {
                    i13 = 4194304;
                }
                i4 |= i13;
            }
            i14 = i3 & 256;
            if (i14 != 0) {
                if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i15 = 67108864;
                    } else {
                        i15 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i15;
                }
                i16 = i3 & 512;
                if (i16 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i17 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i17 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i17;
                    }
                    i18 = i3 & 1024;
                    if (i18 != 0) {
                        i19 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i20 = 4;
                        } else {
                            i20 = 2;
                        }
                        i19 = i2 | i20;
                    } else {
                        i19 = i2;
                    }
                    i21 = i3 & 2048;
                    if (i21 != 0) {
                        i19 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i22 = 32;
                        } else {
                            i22 = 16;
                        }
                        i19 |= i22;
                    }
                    i23 = i19;
                    i24 = i3 & 4096;
                    if (i24 != 0) {
                        i25 = i23 | 384;
                    } else if ((i2 & 384) == 0) {
                        i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                    } else {
                        i25 = i23;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i27 = i25;
                        if ((i2 & 3072) == 0) {
                            i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                        }
                        if ((i2 & 24576) != 0) {
                            if ((i3 & 16384) == 0) {
                                i7 = 16384;
                            }
                            i27 |= i7;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i32 = 65536;
                            } else {
                                i32 = 65536;
                            }
                            i27 |= i32;
                        }
                        i28 = i3 & 65536;
                        if (i28 != 0) {
                            i27 |= 1572864;
                        } else if ((i2 & 1572864) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i29 = 1048576;
                            } else {
                                i29 = 524288;
                            }
                            i27 |= i29;
                        }
                        if ((i3 & 131072) != 0) {
                            i27 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i27 |= i30;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z6 = true;
                        } else {
                            z6 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                            if ((i & 1) != 0) {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues1115 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function31111115 = function19;
                                    TextFieldColors textFieldColors1111116 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda1113 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31111117) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31111117 & 3) != 2, i31111117 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i31111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues1115;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1111116;
                                    function30 = composableLambdaRememberComposableLambda1113;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function31111115;
                                } else {
                                    TextFieldColors textFieldColors1111117 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1111117;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            } else {
                                if (i10 != 0) {
                                    z5 = false;
                                }
                                if (i12 != 0) {
                                    function19 = null;
                                } else {
                                    function19 = function3;
                                }
                                if (i14 != 0) {
                                    function20 = null;
                                } else {
                                    function20 = function4;
                                }
                                if (i16 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function5;
                                }
                                if (i18 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function6;
                                }
                                if (i21 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function7;
                                }
                                if (i24 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function8;
                                }
                                if (i26 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                    i27 &= -57345;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 32768) != 0) {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    i27 &= -458753;
                                } else {
                                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                                }
                                if (i28 != 0) {
                                    PaddingValues paddingValues1116 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function31111116 = function19;
                                    TextFieldColors textFieldColors1111118 = textFieldColorsColors;
                                    ComposableLambda composableLambdaRememberComposableLambda1114 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31111117) {
                                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31111117 & 3) != 2, i31111117 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(-896270173, i31111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                            }
                                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    paddingValues3 = paddingValues1116;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1111118;
                                    function30 = composableLambdaRememberComposableLambda1114;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                    function3 = function31111116;
                                } else {
                                    TextFieldColors textFieldColors1111119 = textFieldColorsColors;
                                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                    function3 = function19;
                                    function26 = function21;
                                    function27 = function24;
                                    i31 = i27;
                                    function28 = function25;
                                    function29 = function23;
                                    textFieldColors3 = textFieldColors1111119;
                                    function30 = function10;
                                    z8 = z5;
                                    function31 = function22;
                                    z9 = true;
                                }
                            }
                            composerStartRestartGroup.endDefaults();
                            Function2<? super Composer, ? super Integer, Unit> function31111117 = function27;
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z10 = z9;
                            } else {
                                z10 = r19;
                            }
                            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z11) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text17 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType17 = TextFieldType.Outlined;
                            TextFieldLabelPosition.Attached attached17 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function3 == null) {
                                composerStartRestartGroup.startReplaceGroup(1927058812);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambdaRememberComposableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(1927058813);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111117) {
                                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31111117 & 17) != 16, i31111117 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-1459717586, i31111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                        }
                                        function3.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                            }
                            int i31111117 = i4 >> 9;
                            int i31111118 = i31 << 21;
                            int i31111119 = ((i4 << 3) & 896) | 6 | (458752 & i31111117) | (3670016 & i31111117) | (i31111118 & 29360128) | (i31111118 & 234881024) | (i31111118 & 1879048192);
                            int i311111110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                            composer2 = composerStartRestartGroup;
                            Function2<? super Composer, ? super Integer, Unit> function31111118 = function20;
                            TextFieldImplKt.CommonDecorationBox(textFieldType17, text17, function2, attached17, composableLambdaRememberComposableLambda, function31111118, function26, function31, function29, function31111117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111119, i311111110);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function14 = function31111117;
                            function15 = function28;
                            paddingValues2 = paddingValues3;
                            function16 = function30;
                            function12 = function31;
                            function13 = function29;
                            function17 = function31111118;
                            function11 = function26;
                            z7 = z8;
                            textFieldColors2 = textFieldColors3;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function11 = function5;
                            function12 = function6;
                            function13 = function7;
                            function14 = function8;
                            function15 = function9;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function16 = function10;
                            z7 = z5;
                            function17 = function4;
                        }
                        function18 = function3;
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i27 = i25 | 3072;
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues1117 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111119 = function19;
                                TextFieldColors textFieldColors11111110 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda1115 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311111111) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311111111 & 3) != 2, i311111111 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues1117;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111110;
                                function30 = composableLambdaRememberComposableLambda1115;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function31111119;
                            } else {
                                TextFieldColors textFieldColors11111111 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111111;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues1118 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111110 = function19;
                                TextFieldColors textFieldColors11111112 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda1116 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311111111) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311111111 & 3) != 2, i311111111 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues1118;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111112;
                                function30 = composableLambdaRememberComposableLambda1116;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311111110;
                            } else {
                                TextFieldColors textFieldColors11111113 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111113;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function311111111 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text18 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType18 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached18 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311111111) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111111 & 17) != 16, i311111111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i311111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i311111111 = i4 >> 9;
                        int i311111112 = i31 << 21;
                        int i311111113 = ((i4 << 3) & 896) | 6 | (458752 & i311111111) | (3670016 & i311111111) | (i311111112 & 29360128) | (i311111112 & 234881024) | (i311111112 & 1879048192);
                        int i311111114 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311111111 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function311111112 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType18, text18, function2, attached18, composableLambdaRememberComposableLambda, function311111112, function26, function31, function29, function311111111, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111113, i311111114);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function311111111;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function311111112;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues1119 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111113 = function19;
                                TextFieldColors textFieldColors11111114 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda1117 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311111115) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311111115 & 3) != 2, i311111115 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues1119;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111114;
                                function30 = composableLambdaRememberComposableLambda1117;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311111113;
                            } else {
                                TextFieldColors textFieldColors11111115 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111115;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues11110 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111114 = function19;
                                TextFieldColors textFieldColors11111116 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda1118 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311111115) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311111115 & 3) != 2, i311111115 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i311111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues11110;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111116;
                                function30 = composableLambdaRememberComposableLambda1118;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function311111114;
                            } else {
                                TextFieldColors textFieldColors11111117 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111117;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function311111115 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text19 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType19 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached19 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311111115) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111115 & 17) != 16, i311111115 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i311111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i311111115 = i4 >> 9;
                        int i311111116 = i31 << 21;
                        int i311111117 = ((i4 << 3) & 896) | 6 | (458752 & i311111115) | (3670016 & i311111115) | (i311111116 & 29360128) | (i311111116 & 234881024) | (i311111116 & 1879048192);
                        int i311111118 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311111115 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function311111116 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType19, text19, function2, attached19, composableLambdaRememberComposableLambda, function311111116, function26, function31, function29, function311111115, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111117, i311111118);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function311111115;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function311111116;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11111 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111117 = function19;
                            TextFieldColors textFieldColors11111118 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda1119 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111119) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111119 & 3) != 2, i311111119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11111;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111118;
                            function30 = composableLambdaRememberComposableLambda1119;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111117;
                        } else {
                            TextFieldColors textFieldColors11111119 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111119;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11112 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111118 = function19;
                            TextFieldColors textFieldColors111111110 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda11110 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111119) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111119 & 3) != 2, i311111119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11112;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111110;
                            function30 = composableLambdaRememberComposableLambda11110;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111118;
                        } else {
                            TextFieldColors textFieldColors111111111 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111111;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function311111119 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text110 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType110 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached110 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311111119) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311111119 & 17) != 16, i311111119 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i311111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i311111119 = i4 >> 9;
                    int i3111111110 = i31 << 21;
                    int i3111111111 = ((i4 << 3) & 896) | 6 | (458752 & i311111119) | (3670016 & i311111119) | (i3111111110 & 29360128) | (i3111111110 & 234881024) | (i3111111110 & 1879048192);
                    int i3111111112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311111119 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function3111111110 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType110, text110, function2, attached110, composableLambdaRememberComposableLambda, function3111111110, function26, function31, function29, function311111119, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111111111, i3111111112);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function311111119;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function3111111110;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 100663296;
            i16 = i3 & 512;
            if (i16 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i17 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i17 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues11113 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111 = function19;
                                TextFieldColors textFieldColors111111112 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda11111 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111111113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111111113 & 3) != 2, i3111111113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues11113;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111111112;
                                function30 = composableLambdaRememberComposableLambda11111;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3111111111;
                            } else {
                                TextFieldColors textFieldColors111111113 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111111113;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues11114 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111112 = function19;
                                TextFieldColors textFieldColors111111114 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda11112 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111111113) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111111113 & 3) != 2, i3111111113 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i3111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues11114;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111111114;
                                function30 = composableLambdaRememberComposableLambda11112;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function3111111112;
                            } else {
                                TextFieldColors textFieldColors111111115 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors111111115;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function3111111113 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text111 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType111 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached111 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111113) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111113 & 17) != 16, i3111111113 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i3111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i3111111113 = i4 >> 9;
                        int i3111111114 = i31 << 21;
                        int i3111111115 = ((i4 << 3) & 896) | 6 | (458752 & i3111111113) | (3670016 & i3111111113) | (i3111111114 & 29360128) | (i3111111114 & 234881024) | (i3111111114 & 1879048192);
                        int i3111111116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function3111111114 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType111, text111, function2, attached111, composableLambdaRememberComposableLambda, function3111111114, function26, function31, function29, function3111111113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111111115, i3111111116);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function3111111113;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function3111111114;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11115 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111115 = function19;
                            TextFieldColors textFieldColors111111116 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda11113 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111111117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111117 & 3) != 2, i3111111117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11115;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111116;
                            function30 = composableLambdaRememberComposableLambda11113;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111111115;
                        } else {
                            TextFieldColors textFieldColors111111117 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111117;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11116 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111116 = function19;
                            TextFieldColors textFieldColors111111118 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda11114 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111111117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111117 & 3) != 2, i3111111117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11116;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111118;
                            function30 = composableLambdaRememberComposableLambda11114;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111111116;
                        } else {
                            TextFieldColors textFieldColors111111119 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111119;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function3111111117 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text112 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType112 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached112 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111117) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111117 & 17) != 16, i3111111117 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i3111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i3111111117 = i4 >> 9;
                    int i3111111118 = i31 << 21;
                    int i3111111119 = ((i4 << 3) & 896) | 6 | (458752 & i3111111117) | (3670016 & i3111111117) | (i3111111118 & 29360128) | (i3111111118 & 234881024) | (i3111111118 & 1879048192);
                    int i31111111110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function3111111118 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType112, text112, function2, attached112, composableLambdaRememberComposableLambda, function3111111118, function26, function31, function29, function3111111117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111111119, i31111111110);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function3111111117;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function3111111118;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i2 | i20;
            } else {
                i19 = i2;
            }
            i21 = i3 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i3 & 4096;
            if (i24 != 0) {
                i25 = i23 | 384;
            } else if ((i2 & 384) == 0) {
                i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
            } else {
                i25 = i23;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i27 = i25;
                if ((i2 & 3072) == 0) {
                    i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11117 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111119 = function19;
                            TextFieldColors textFieldColors1111111110 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda11115 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111111111) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111111111 & 3) != 2, i31111111111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i31111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11117;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111111110;
                            function30 = composableLambdaRememberComposableLambda11115;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111111119;
                        } else {
                            TextFieldColors textFieldColors1111111111 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111111111;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues11118 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111110 = function19;
                            TextFieldColors textFieldColors1111111112 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda11116 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111111111) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111111111 & 3) != 2, i31111111111 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i31111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues11118;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111111112;
                            function30 = composableLambdaRememberComposableLambda11116;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function31111111110;
                        } else {
                            TextFieldColors textFieldColors1111111113 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors1111111113;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function31111111111 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text113 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType113 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached113 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111111111) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111111111 & 17) != 16, i31111111111 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i31111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i31111111111 = i4 >> 9;
                    int i31111111112 = i31 << 21;
                    int i31111111113 = ((i4 << 3) & 896) | 6 | (458752 & i31111111111) | (3670016 & i31111111111) | (i31111111112 & 29360128) | (i31111111112 & 234881024) | (i31111111112 & 1879048192);
                    int i31111111114 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111111111 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function31111111112 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType113, text113, function2, attached113, composableLambdaRememberComposableLambda, function31111111112, function26, function31, function29, function31111111111, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111113, i31111111114);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function31111111111;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function31111111112;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 = i25 | 3072;
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i7 = 16384;
                }
                i27 |= i7;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i27 |= i32;
            }
            i28 = i3 & 65536;
            if (i28 != 0) {
                i27 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i27 |= i29;
            }
            if ((i3 & 131072) != 0) {
                i27 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i27 |= i30;
            }
            if ((i4 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues11119 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111113 = function19;
                        TextFieldColors textFieldColors1111111114 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda11117 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111111115) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111111115 & 3) != 2, i31111111115 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues11119;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111114;
                        function30 = composableLambdaRememberComposableLambda11117;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111111113;
                    } else {
                        TextFieldColors textFieldColors1111111115 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111115;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues111110 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111114 = function19;
                        TextFieldColors textFieldColors1111111116 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda11118 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111111115) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111111115 & 3) != 2, i31111111115 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues111110;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111116;
                        function30 = composableLambdaRememberComposableLambda11118;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111111114;
                    } else {
                        TextFieldColors textFieldColors1111111117 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111117;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                }
                composerStartRestartGroup.endDefaults();
                Function2<? super Composer, ? super Integer, Unit> function31111111115 = function27;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z10 = z9;
                } else {
                    z10 = r19;
                }
                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z11) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text114 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType114 = TextFieldType.Outlined;
                TextFieldLabelPosition.Attached attached114 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1927058812);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1927058813);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111111115) {
                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111111115 & 17) != 16, i31111111115 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1459717586, i31111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                            }
                            function3.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i31111111115 = i4 >> 9;
                int i31111111116 = i31 << 21;
                int i31111111117 = ((i4 << 3) & 896) | 6 | (458752 & i31111111115) | (3670016 & i31111111115) | (i31111111116 & 29360128) | (i31111111116 & 234881024) | (i31111111116 & 1879048192);
                int i31111111118 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111111115 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                composer2 = composerStartRestartGroup;
                Function2<? super Composer, ? super Integer, Unit> function31111111116 = function20;
                TextFieldImplKt.CommonDecorationBox(textFieldType114, text114, function2, attached114, composableLambdaRememberComposableLambda, function31111111116, function26, function31, function29, function31111111115, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111117, i31111111118);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function31111111115;
                function15 = function28;
                paddingValues2 = paddingValues3;
                function16 = function30;
                function12 = function31;
                function13 = function29;
                function17 = function31111111116;
                function11 = function26;
                z7 = z8;
                textFieldColors2 = textFieldColors3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function11 = function5;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                function15 = function9;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function16 = function10;
                z7 = z5;
                function17 = function4;
            }
            function18 = function3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z4 = z2;
        i7 = 8192;
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changed(visualTransformation)) {
                i8 = 16384;
            } else {
                i8 = 8192;
            }
            i4 |= i8;
        }
        if ((i3 & 32) != 0) {
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        } else if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
            if (composerStartRestartGroup.changed(interactionSource)) {
                i9 = 131072;
            } else {
                i9 = 65536;
            }
            i4 |= i9;
        }
        i10 = i3 & 64;
        if (i10 != 0) {
            i4 |= 1572864;
            z5 = z3;
        } else {
            z5 = z3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z5)) {
                    i11 = 1048576;
                } else {
                    i11 = 524288;
                }
                i4 |= i11;
            }
        }
        i12 = i3 & 128;
        if (i12 != 0) {
            i4 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function3)) {
                i13 = 8388608;
            } else {
                i13 = 4194304;
            }
            i4 |= i13;
        }
        i14 = i3 & 256;
        if (i14 != 0) {
            if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i15 = 67108864;
                } else {
                    i15 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i15;
            }
            i16 = i3 & 512;
            if (i16 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i17 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i17 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i17;
                }
                i18 = i3 & 1024;
                if (i18 != 0) {
                    i19 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i20 = 4;
                    } else {
                        i20 = 2;
                    }
                    i19 = i2 | i20;
                } else {
                    i19 = i2;
                }
                i21 = i3 & 2048;
                if (i21 != 0) {
                    i19 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i22 = 32;
                    } else {
                        i22 = 16;
                    }
                    i19 |= i22;
                }
                i23 = i19;
                i24 = i3 & 4096;
                if (i24 != 0) {
                    i25 = i23 | 384;
                } else if ((i2 & 384) == 0) {
                    i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
                } else {
                    i25 = i23;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i27 = i25;
                    if ((i2 & 3072) == 0) {
                        i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                    }
                    if ((i2 & 24576) != 0) {
                        if ((i3 & 16384) == 0) {
                            i7 = 16384;
                        }
                        i27 |= i7;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i32 = 65536;
                        } else {
                            i32 = 65536;
                        }
                        i27 |= i32;
                    }
                    i28 = i3 & 65536;
                    if (i28 != 0) {
                        i27 |= 1572864;
                    } else if ((i2 & 1572864) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i29 = 1048576;
                        } else {
                            i29 = 524288;
                        }
                        i27 |= i29;
                    }
                    if ((i3 & 131072) != 0) {
                        i27 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i27 |= i30;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z6 = true;
                    } else {
                        z6 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                        if ((i & 1) != 0) {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues111111 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111111117 = function19;
                                TextFieldColors textFieldColors1111111118 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda11119 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31111111119) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31111111119 & 3) != 2, i31111111119 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i31111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues111111;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors1111111118;
                                function30 = composableLambdaRememberComposableLambda11119;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function31111111117;
                            } else {
                                TextFieldColors textFieldColors1111111119 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors1111111119;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        } else {
                            if (i10 != 0) {
                                z5 = false;
                            }
                            if (i12 != 0) {
                                function19 = null;
                            } else {
                                function19 = function3;
                            }
                            if (i14 != 0) {
                                function20 = null;
                            } else {
                                function20 = function4;
                            }
                            if (i16 != 0) {
                                function21 = null;
                            } else {
                                function21 = function5;
                            }
                            if (i18 != 0) {
                                function22 = null;
                            } else {
                                function22 = function6;
                            }
                            if (i21 != 0) {
                                function23 = null;
                            } else {
                                function23 = function7;
                            }
                            if (i24 != 0) {
                                function24 = null;
                            } else {
                                function24 = function8;
                            }
                            if (i26 != 0) {
                                function25 = null;
                            } else {
                                function25 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                                i27 &= -57345;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 32768) != 0) {
                                paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                i27 &= -458753;
                            } else {
                                paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                            }
                            if (i28 != 0) {
                                PaddingValues paddingValues111112 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111111118 = function19;
                                TextFieldColors textFieldColors11111111110 = textFieldColorsColors;
                                ComposableLambda composableLambdaRememberComposableLambda111110 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31111111119) {
                                        ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31111111119 & 3) != 2, i31111111119 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(-896270173, i31111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                        }
                                        OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                paddingValues3 = paddingValues111112;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111111110;
                                function30 = composableLambdaRememberComposableLambda111110;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                                function3 = function31111111118;
                            } else {
                                TextFieldColors textFieldColors11111111111 = textFieldColorsColors;
                                paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                                function3 = function19;
                                function26 = function21;
                                function27 = function24;
                                i31 = i27;
                                function28 = function25;
                                function29 = function23;
                                textFieldColors3 = textFieldColors11111111111;
                                function30 = function10;
                                z8 = z5;
                                function31 = function22;
                                z9 = true;
                            }
                        }
                        composerStartRestartGroup.endDefaults();
                        Function2<? super Composer, ? super Integer, Unit> function31111111119 = function27;
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z10 = z9;
                        } else {
                            z10 = r19;
                        }
                        z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z11) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text115 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType115 = TextFieldType.Outlined;
                        TextFieldLabelPosition.Attached attached115 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function3 == null) {
                            composerStartRestartGroup.startReplaceGroup(1927058812);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambdaRememberComposableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(1927058813);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                            composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111111119) {
                                    ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111111119 & 17) != 16, i31111111119 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-1459717586, i31111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                    }
                                    function3.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                        }
                        int i31111111119 = i4 >> 9;
                        int i311111111110 = i31 << 21;
                        int i311111111111 = ((i4 << 3) & 896) | 6 | (458752 & i31111111119) | (3670016 & i31111111119) | (i311111111110 & 29360128) | (i311111111110 & 234881024) | (i311111111110 & 1879048192);
                        int i311111111112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111111119 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                        composer2 = composerStartRestartGroup;
                        Function2<? super Composer, ? super Integer, Unit> function311111111110 = function20;
                        TextFieldImplKt.CommonDecorationBox(textFieldType115, text115, function2, attached115, composableLambdaRememberComposableLambda, function311111111110, function26, function31, function29, function31111111119, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111111111, i311111111112);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function14 = function31111111119;
                        function15 = function28;
                        paddingValues2 = paddingValues3;
                        function16 = function30;
                        function12 = function31;
                        function13 = function29;
                        function17 = function311111111110;
                        function11 = function26;
                        z7 = z8;
                        textFieldColors2 = textFieldColors3;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function11 = function5;
                        function12 = function6;
                        function13 = function7;
                        function14 = function8;
                        function15 = function9;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function16 = function10;
                        z7 = z5;
                        function17 = function4;
                    }
                    function18 = function3;
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i27 = i25 | 3072;
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues111113 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111 = function19;
                            TextFieldColors textFieldColors11111111112 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111111 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111111113) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111111113 & 3) != 2, i311111111113 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues111113;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111112;
                            function30 = composableLambdaRememberComposableLambda111111;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111111111;
                        } else {
                            TextFieldColors textFieldColors11111111113 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111113;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues111114 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111112 = function19;
                            TextFieldColors textFieldColors11111111114 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111112 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111111113) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111111113 & 3) != 2, i311111111113 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues111114;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111114;
                            function30 = composableLambdaRememberComposableLambda111112;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111111112;
                        } else {
                            TextFieldColors textFieldColors11111111115 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111115;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function311111111113 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text116 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType116 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached116 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311111111113) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311111111113 & 17) != 16, i311111111113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i311111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i311111111113 = i4 >> 9;
                    int i311111111114 = i31 << 21;
                    int i311111111115 = ((i4 << 3) & 896) | 6 | (458752 & i311111111113) | (3670016 & i311111111113) | (i311111111114 & 29360128) | (i311111111114 & 234881024) | (i311111111114 & 1879048192);
                    int i311111111116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311111111113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function311111111114 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType116, text116, function2, attached116, composableLambdaRememberComposableLambda, function311111111114, function26, function31, function29, function311111111113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111111115, i311111111116);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function311111111113;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function311111111114;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i2 | i20;
            } else {
                i19 = i2;
            }
            i21 = i3 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i3 & 4096;
            if (i24 != 0) {
                i25 = i23 | 384;
            } else if ((i2 & 384) == 0) {
                i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
            } else {
                i25 = i23;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i27 = i25;
                if ((i2 & 3072) == 0) {
                    i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues111115 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111115 = function19;
                            TextFieldColors textFieldColors11111111116 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111113 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111111117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111111117 & 3) != 2, i311111111117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues111115;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111116;
                            function30 = composableLambdaRememberComposableLambda111113;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111111115;
                        } else {
                            TextFieldColors textFieldColors11111111117 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111117;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues111116 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111116 = function19;
                            TextFieldColors textFieldColors11111111118 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111114 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311111111117) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311111111117 & 3) != 2, i311111111117 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i311111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues111116;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111118;
                            function30 = composableLambdaRememberComposableLambda111114;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function311111111116;
                        } else {
                            TextFieldColors textFieldColors11111111119 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors11111111119;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function311111111117 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text117 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType117 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached117 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311111111117) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311111111117 & 17) != 16, i311111111117 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i311111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i311111111117 = i4 >> 9;
                    int i311111111118 = i31 << 21;
                    int i311111111119 = ((i4 << 3) & 896) | 6 | (458752 & i311111111117) | (3670016 & i311111111117) | (i311111111118 & 29360128) | (i311111111118 & 234881024) | (i311111111118 & 1879048192);
                    int i3111111111110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i311111111117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function311111111118 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType117, text117, function2, attached117, composableLambdaRememberComposableLambda, function311111111118, function26, function31, function29, function311111111117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i311111111119, i3111111111110);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function311111111117;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function311111111118;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 = i25 | 3072;
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i7 = 16384;
                }
                i27 |= i7;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i27 |= i32;
            }
            i28 = i3 & 65536;
            if (i28 != 0) {
                i27 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i27 |= i29;
            }
            if ((i3 & 131072) != 0) {
                i27 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i27 |= i30;
            }
            if ((i4 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues111117 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111119 = function19;
                        TextFieldColors textFieldColors111111111110 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda111115 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111111111111) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111111111 & 3) != 2, i3111111111111 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i3111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues111117;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111110;
                        function30 = composableLambdaRememberComposableLambda111115;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function311111111119;
                    } else {
                        TextFieldColors textFieldColors111111111111 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111111;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues111118 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111110 = function19;
                        TextFieldColors textFieldColors111111111112 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda111116 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111111111111) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111111111 & 3) != 2, i3111111111111 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i3111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues111118;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111112;
                        function30 = composableLambdaRememberComposableLambda111116;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function3111111111110;
                    } else {
                        TextFieldColors textFieldColors111111111113 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111113;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                }
                composerStartRestartGroup.endDefaults();
                Function2<? super Composer, ? super Integer, Unit> function3111111111111 = function27;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z10 = z9;
                } else {
                    z10 = r19;
                }
                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z11) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text118 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType118 = TextFieldType.Outlined;
                TextFieldLabelPosition.Attached attached118 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1927058812);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1927058813);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111111111) {
                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i3111111111111 & 17) != 16, i3111111111111 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1459717586, i3111111111111, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                            }
                            function3.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i3111111111111 = i4 >> 9;
                int i3111111111112 = i31 << 21;
                int i3111111111113 = ((i4 << 3) & 896) | 6 | (458752 & i3111111111111) | (3670016 & i3111111111111) | (i3111111111112 & 29360128) | (i3111111111112 & 234881024) | (i3111111111112 & 1879048192);
                int i3111111111114 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111111111 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                composer2 = composerStartRestartGroup;
                Function2<? super Composer, ? super Integer, Unit> function3111111111112 = function20;
                TextFieldImplKt.CommonDecorationBox(textFieldType118, text118, function2, attached118, composableLambdaRememberComposableLambda, function3111111111112, function26, function31, function29, function3111111111111, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111111111113, i3111111111114);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function3111111111111;
                function15 = function28;
                paddingValues2 = paddingValues3;
                function16 = function30;
                function12 = function31;
                function13 = function29;
                function17 = function3111111111112;
                function11 = function26;
                z7 = z8;
                textFieldColors2 = textFieldColors3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function11 = function5;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                function15 = function9;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function16 = function10;
                z7 = z5;
                function17 = function4;
            }
            function18 = function3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 100663296;
        i16 = i3 & 512;
        if (i16 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i17 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i17 = GroupFlagsKt.IsMovableContentFlag;
                }
                i4 |= i17;
            }
            i18 = i3 & 1024;
            if (i18 != 0) {
                i19 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i20 = 4;
                } else {
                    i20 = 2;
                }
                i19 = i2 | i20;
            } else {
                i19 = i2;
            }
            i21 = i3 & 2048;
            if (i21 != 0) {
                i19 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i22 = 32;
                } else {
                    i22 = 16;
                }
                i19 |= i22;
            }
            i23 = i19;
            i24 = i3 & 4096;
            if (i24 != 0) {
                i25 = i23 | 384;
            } else if ((i2 & 384) == 0) {
                i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
            } else {
                i25 = i23;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i27 = i25;
                if ((i2 & 3072) == 0) {
                    i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
                }
                if ((i2 & 24576) != 0) {
                    if ((i3 & 16384) == 0) {
                        i7 = 16384;
                    }
                    i27 |= i7;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i32 = 65536;
                    } else {
                        i32 = 65536;
                    }
                    i27 |= i32;
                }
                i28 = i3 & 65536;
                if (i28 != 0) {
                    i27 |= 1572864;
                } else if ((i2 & 1572864) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i29 = 1048576;
                    } else {
                        i29 = 524288;
                    }
                    i27 |= i29;
                }
                if ((i3 & 131072) != 0) {
                    i27 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i27 |= i30;
                }
                if ((i4 & 306783379) == 306783378) {
                    z6 = true;
                } else {
                    z6 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                    if ((i & 1) != 0) {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues111119 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111113 = function19;
                            TextFieldColors textFieldColors111111111114 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111117 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111111111115) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111111115 & 3) != 2, i3111111111115 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues111119;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111111114;
                            function30 = composableLambdaRememberComposableLambda111117;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111111111113;
                        } else {
                            TextFieldColors textFieldColors111111111115 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111111115;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    } else {
                        if (i10 != 0) {
                            z5 = false;
                        }
                        if (i12 != 0) {
                            function19 = null;
                        } else {
                            function19 = function3;
                        }
                        if (i14 != 0) {
                            function20 = null;
                        } else {
                            function20 = function4;
                        }
                        if (i16 != 0) {
                            function21 = null;
                        } else {
                            function21 = function5;
                        }
                        if (i18 != 0) {
                            function22 = null;
                        } else {
                            function22 = function6;
                        }
                        if (i21 != 0) {
                            function23 = null;
                        } else {
                            function23 = function7;
                        }
                        if (i24 != 0) {
                            function24 = null;
                        } else {
                            function24 = function8;
                        }
                        if (i26 != 0) {
                            function25 = null;
                        } else {
                            function25 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                            i27 &= -57345;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 32768) != 0) {
                            paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            i27 &= -458753;
                        } else {
                            paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                        }
                        if (i28 != 0) {
                            PaddingValues paddingValues1111110 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111114 = function19;
                            TextFieldColors textFieldColors111111111116 = textFieldColorsColors;
                            ComposableLambda composableLambdaRememberComposableLambda111118 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111111111115) {
                                    ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111111111115 & 3) != 2, i3111111111115 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(-896270173, i3111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                    }
                                    OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            paddingValues3 = paddingValues1111110;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111111116;
                            function30 = composableLambdaRememberComposableLambda111118;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                            function3 = function3111111111114;
                        } else {
                            TextFieldColors textFieldColors111111111117 = textFieldColorsColors;
                            paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                            function3 = function19;
                            function26 = function21;
                            function27 = function24;
                            i31 = i27;
                            function28 = function25;
                            function29 = function23;
                            textFieldColors3 = textFieldColors111111111117;
                            function30 = function10;
                            z8 = z5;
                            function31 = function22;
                            z9 = true;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    Function2<? super Composer, ? super Integer, Unit> function3111111111115 = function27;
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z10 = z9;
                    } else {
                        z10 = r19;
                    }
                    z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z11) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text119 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType119 = TextFieldType.Outlined;
                    TextFieldLabelPosition.Attached attached119 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function3 == null) {
                        composerStartRestartGroup.startReplaceGroup(1927058812);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambdaRememberComposableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(1927058813);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                        composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111111115) {
                                ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111111115 & 17) != 16, i3111111111115 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-1459717586, i3111111111115, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                                }
                                function3.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                    }
                    int i3111111111115 = i4 >> 9;
                    int i3111111111116 = i31 << 21;
                    int i3111111111117 = ((i4 << 3) & 896) | 6 | (458752 & i3111111111115) | (3670016 & i3111111111115) | (i3111111111116 & 29360128) | (i3111111111116 & 234881024) | (i3111111111116 & 1879048192);
                    int i3111111111118 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111111115 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                    composer2 = composerStartRestartGroup;
                    Function2<? super Composer, ? super Integer, Unit> function3111111111116 = function20;
                    TextFieldImplKt.CommonDecorationBox(textFieldType119, text119, function2, attached119, composableLambdaRememberComposableLambda, function3111111111116, function26, function31, function29, function3111111111115, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i3111111111117, i3111111111118);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function14 = function3111111111115;
                    function15 = function28;
                    paddingValues2 = paddingValues3;
                    function16 = function30;
                    function12 = function31;
                    function13 = function29;
                    function17 = function3111111111116;
                    function11 = function26;
                    z7 = z8;
                    textFieldColors2 = textFieldColors3;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function11 = function5;
                    function12 = function6;
                    function13 = function7;
                    function14 = function8;
                    function15 = function9;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function16 = function10;
                    z7 = z5;
                    function17 = function4;
                }
                function18 = function3;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i27 = i25 | 3072;
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i7 = 16384;
                }
                i27 |= i7;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i27 |= i32;
            }
            i28 = i3 & 65536;
            if (i28 != 0) {
                i27 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i27 |= i29;
            }
            if ((i3 & 131072) != 0) {
                i27 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i27 |= i30;
            }
            if ((i4 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1111111 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111117 = function19;
                        TextFieldColors textFieldColors111111111118 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda111119 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111111111119) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111111119 & 3) != 2, i3111111111119 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i3111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1111111;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111118;
                        function30 = composableLambdaRememberComposableLambda111119;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function3111111111117;
                    } else {
                        TextFieldColors textFieldColors111111111119 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors111111111119;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1111112 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111118 = function19;
                        TextFieldColors textFieldColors1111111111110 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda1111110 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111111111119) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111111111119 & 3) != 2, i3111111111119 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i3111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1111112;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111110;
                        function30 = composableLambdaRememberComposableLambda1111110;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function3111111111118;
                    } else {
                        TextFieldColors textFieldColors1111111111111 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111111;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                }
                composerStartRestartGroup.endDefaults();
                Function2<? super Composer, ? super Integer, Unit> function3111111111119 = function27;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z10 = z9;
                } else {
                    z10 = r19;
                }
                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z11) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text1110 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType1110 = TextFieldType.Outlined;
                TextFieldLabelPosition.Attached attached1110 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1927058812);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1927058813);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111111111119) {
                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i3111111111119 & 17) != 16, i3111111111119 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1459717586, i3111111111119, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                            }
                            function3.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i3111111111119 = i4 >> 9;
                int i31111111111110 = i31 << 21;
                int i31111111111111 = ((i4 << 3) & 896) | 6 | (458752 & i3111111111119) | (3670016 & i3111111111119) | (i31111111111110 & 29360128) | (i31111111111110 & 234881024) | (i31111111111110 & 1879048192);
                int i31111111111112 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i3111111111119 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                composer2 = composerStartRestartGroup;
                Function2<? super Composer, ? super Integer, Unit> function31111111111110 = function20;
                TextFieldImplKt.CommonDecorationBox(textFieldType1110, text1110, function2, attached1110, composableLambdaRememberComposableLambda, function31111111111110, function26, function31, function29, function3111111111119, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111111111, i31111111111112);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function3111111111119;
                function15 = function28;
                paddingValues2 = paddingValues3;
                function16 = function30;
                function12 = function31;
                function13 = function29;
                function17 = function31111111111110;
                function11 = function26;
                z7 = z8;
                textFieldColors2 = textFieldColors3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function11 = function5;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                function15 = function9;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function16 = function10;
                z7 = z5;
                function17 = function4;
            }
            function18 = function3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i18 = i3 & 1024;
        if (i18 != 0) {
            i19 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function6)) {
                i20 = 4;
            } else {
                i20 = 2;
            }
            i19 = i2 | i20;
        } else {
            i19 = i2;
        }
        i21 = i3 & 2048;
        if (i21 != 0) {
            i19 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerStartRestartGroup.changedInstance(function7)) {
                i22 = 32;
            } else {
                i22 = 16;
            }
            i19 |= i22;
        }
        i23 = i19;
        i24 = i3 & 4096;
        if (i24 != 0) {
            i25 = i23 | 384;
        } else if ((i2 & 384) == 0) {
            i25 = i23 | (composerStartRestartGroup.changedInstance(function8) ? 256 : 128);
        } else {
            i25 = i23;
        }
        i26 = i3 & 8192;
        if (i26 != 0) {
            i27 = i25;
            if ((i2 & 3072) == 0) {
                i27 |= composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024;
            }
            if ((i2 & 24576) != 0) {
                if ((i3 & 16384) == 0) {
                    i7 = 16384;
                }
                i27 |= i7;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i32 = 65536;
                } else {
                    i32 = 65536;
                }
                i27 |= i32;
            }
            i28 = i3 & 65536;
            if (i28 != 0) {
                i27 |= 1572864;
            } else if ((i2 & 1572864) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i29 = 1048576;
                } else {
                    i29 = 524288;
                }
                i27 |= i29;
            }
            if ((i3 & 131072) != 0) {
                i27 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i27 |= i30;
            }
            if ((i4 & 306783379) == 306783378) {
                z6 = true;
            } else {
                z6 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
                if ((i & 1) != 0) {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1111113 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111 = function19;
                        TextFieldColors textFieldColors1111111111112 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda1111111 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111111111113) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111111111113 & 3) != 2, i31111111111113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1111113;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111112;
                        function30 = composableLambdaRememberComposableLambda1111111;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111111111111;
                    } else {
                        TextFieldColors textFieldColors1111111111113 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111113;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                } else {
                    if (i10 != 0) {
                        z5 = false;
                    }
                    if (i12 != 0) {
                        function19 = null;
                    } else {
                        function19 = function3;
                    }
                    if (i14 != 0) {
                        function20 = null;
                    } else {
                        function20 = function4;
                    }
                    if (i16 != 0) {
                        function21 = null;
                    } else {
                        function21 = function5;
                    }
                    if (i18 != 0) {
                        function22 = null;
                    } else {
                        function22 = function6;
                    }
                    if (i21 != 0) {
                        function23 = null;
                    } else {
                        function23 = function7;
                    }
                    if (i24 != 0) {
                        function24 = null;
                    } else {
                        function24 = function8;
                    }
                    if (i26 != 0) {
                        function25 = null;
                    } else {
                        function25 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                        i27 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 32768) != 0) {
                        paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        i27 &= -458753;
                    } else {
                        paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                    }
                    if (i28 != 0) {
                        PaddingValues paddingValues1111114 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111112 = function19;
                        TextFieldColors textFieldColors1111111111114 = textFieldColorsColors;
                        ComposableLambda composableLambdaRememberComposableLambda1111112 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111111111113) {
                                ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111111111113 & 3) != 2, i31111111111113 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(-896270173, i31111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                                }
                                OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        paddingValues3 = paddingValues1111114;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111114;
                        function30 = composableLambdaRememberComposableLambda1111112;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                        function3 = function31111111111112;
                    } else {
                        TextFieldColors textFieldColors1111111111115 = textFieldColorsColors;
                        paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                        function3 = function19;
                        function26 = function21;
                        function27 = function24;
                        i31 = i27;
                        function28 = function25;
                        function29 = function23;
                        textFieldColors3 = textFieldColors1111111111115;
                        function30 = function10;
                        z8 = z5;
                        function31 = function22;
                        z9 = true;
                    }
                }
                composerStartRestartGroup.endDefaults();
                Function2<? super Composer, ? super Integer, Unit> function31111111111113 = function27;
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z10 = z9;
                } else {
                    z10 = r19;
                }
                z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z11) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text1111 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType1111 = TextFieldType.Outlined;
                TextFieldLabelPosition.Attached attached1111 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function3 == null) {
                    composerStartRestartGroup.startReplaceGroup(1927058812);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambdaRememberComposableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(1927058813);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                    composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111111111113) {
                            ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111111111113 & 17) != 16, i31111111111113 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-1459717586, i31111111111113, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                            }
                            function3.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                }
                int i31111111111113 = i4 >> 9;
                int i31111111111114 = i31 << 21;
                int i31111111111115 = ((i4 << 3) & 896) | 6 | (458752 & i31111111111113) | (3670016 & i31111111111113) | (i31111111111114 & 29360128) | (i31111111111114 & 234881024) | (i31111111111114 & 1879048192);
                int i31111111111116 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111111111113 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
                composer2 = composerStartRestartGroup;
                Function2<? super Composer, ? super Integer, Unit> function31111111111114 = function20;
                TextFieldImplKt.CommonDecorationBox(textFieldType1111, text1111, function2, attached1111, composableLambdaRememberComposableLambda, function31111111111114, function26, function31, function29, function31111111111113, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111111115, i31111111111116);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function14 = function31111111111113;
                function15 = function28;
                paddingValues2 = paddingValues3;
                function16 = function30;
                function12 = function31;
                function13 = function29;
                function17 = function31111111111114;
                function11 = function26;
                z7 = z8;
                textFieldColors2 = textFieldColors3;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function11 = function5;
                function12 = function6;
                function13 = function7;
                function14 = function8;
                function15 = function9;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function16 = function10;
                z7 = z5;
                function17 = function4;
            }
            function18 = function3;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i27 = i25 | 3072;
        if ((i2 & 24576) != 0) {
            if ((i3 & 16384) == 0) {
                i7 = 16384;
            }
            i27 |= i7;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            if ((i3 & 32768) == 0) {
                i32 = 65536;
            } else {
                i32 = 65536;
            }
            i27 |= i32;
        }
        i28 = i3 & 65536;
        if (i28 != 0) {
            i27 |= 1572864;
        } else if ((i2 & 1572864) == 0) {
            if (composerStartRestartGroup.changedInstance(function10)) {
                i29 = 1048576;
            } else {
                i29 = 524288;
            }
            i27 |= i29;
        }
        if ((i3 & 131072) != 0) {
            i27 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i30 = 8388608;
            } else {
                i30 = 4194304;
            }
            i27 |= i30;
        }
        if ((i4 & 306783379) == 306783378) {
            z6 = true;
        } else {
            z6 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z6, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "1154@60977L8,1156@61089L408");
            if ((i & 1) != 0) {
                if (i10 != 0) {
                    z5 = false;
                }
                if (i12 != 0) {
                    function19 = null;
                } else {
                    function19 = function3;
                }
                if (i14 != 0) {
                    function20 = null;
                } else {
                    function20 = function4;
                }
                if (i16 != 0) {
                    function21 = null;
                } else {
                    function21 = function5;
                }
                if (i18 != 0) {
                    function22 = null;
                } else {
                    function22 = function6;
                }
                if (i21 != 0) {
                    function23 = null;
                } else {
                    function23 = function7;
                }
                if (i24 != 0) {
                    function24 = null;
                } else {
                    function24 = function8;
                }
                if (i26 != 0) {
                    function25 = null;
                } else {
                    function25 = function9;
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                    i27 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i27 &= -458753;
                } else {
                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i28 != 0) {
                    PaddingValues paddingValues1111115 = paddingValuesM2789contentPaddinga9UjIt4$default;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111115 = function19;
                    TextFieldColors textFieldColors1111111111116 = textFieldColorsColors;
                    ComposableLambda composableLambdaRememberComposableLambda1111113 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i31111111111117) {
                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111111111117 & 3) != 2, i31111111111117 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-896270173, i31111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                            }
                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    paddingValues3 = paddingValues1111115;
                    function26 = function21;
                    function27 = function24;
                    i31 = i27;
                    function28 = function25;
                    function29 = function23;
                    textFieldColors3 = textFieldColors1111111111116;
                    function30 = composableLambdaRememberComposableLambda1111113;
                    z8 = z5;
                    function31 = function22;
                    z9 = true;
                    function3 = function31111111111115;
                } else {
                    TextFieldColors textFieldColors1111111111117 = textFieldColorsColors;
                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                    function3 = function19;
                    function26 = function21;
                    function27 = function24;
                    i31 = i27;
                    function28 = function25;
                    function29 = function23;
                    textFieldColors3 = textFieldColors1111111111117;
                    function30 = function10;
                    z8 = z5;
                    function31 = function22;
                    z9 = true;
                }
            } else {
                if (i10 != 0) {
                    z5 = false;
                }
                if (i12 != 0) {
                    function19 = null;
                } else {
                    function19 = function3;
                }
                if (i14 != 0) {
                    function20 = null;
                } else {
                    function20 = function4;
                }
                if (i16 != 0) {
                    function21 = null;
                } else {
                    function21 = function5;
                }
                if (i18 != 0) {
                    function22 = null;
                } else {
                    function22 = function6;
                }
                if (i21 != 0) {
                    function23 = null;
                } else {
                    function23 = function7;
                }
                if (i24 != 0) {
                    function24 = null;
                } else {
                    function24 = function8;
                }
                if (i26 != 0) {
                    function25 = null;
                } else {
                    function25 = function9;
                }
                if ((i3 & 16384) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i27 >> 21) & 14);
                    i27 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 32768) != 0) {
                    paddingValuesM2789contentPaddinga9UjIt4$default = m2789contentPaddinga9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    i27 &= -458753;
                } else {
                    paddingValuesM2789contentPaddinga9UjIt4$default = paddingValues;
                }
                if (i28 != 0) {
                    PaddingValues paddingValues1111116 = paddingValuesM2789contentPaddinga9UjIt4$default;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111116 = function19;
                    TextFieldColors textFieldColors1111111111118 = textFieldColorsColors;
                    ComposableLambda composableLambdaRememberComposableLambda1111114 = ComposableLambdaKt.rememberComposableLambda(-896270173, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i31111111111117) {
                            ComposerKt.sourceInformation(composer3, "C1163@61333L5,1157@61103L384:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111111111117 & 3) != 2, i31111111111117 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(-896270173, i31111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:1157)");
                            }
                            OutlinedTextFieldDefaults.INSTANCE.m2790Container4EFweAY(z, z5, interactionSource, Modifier.INSTANCE, textFieldColorsColors, OutlinedTextFieldDefaults.INSTANCE.getShape(composer3, 6), OutlinedTextFieldDefaults.INSTANCE.m2794getFocusedBorderThicknessD9Ej5fM(), OutlinedTextFieldDefaults.INSTANCE.m2797getUnfocusedBorderThicknessD9Ej5fM(), composer3, 114822144, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    paddingValues3 = paddingValues1111116;
                    function26 = function21;
                    function27 = function24;
                    i31 = i27;
                    function28 = function25;
                    function29 = function23;
                    textFieldColors3 = textFieldColors1111111111118;
                    function30 = composableLambdaRememberComposableLambda1111114;
                    z8 = z5;
                    function31 = function22;
                    z9 = true;
                    function3 = function31111111111116;
                } else {
                    TextFieldColors textFieldColors1111111111119 = textFieldColorsColors;
                    paddingValues3 = paddingValuesM2789contentPaddinga9UjIt4$default;
                    function3 = function19;
                    function26 = function21;
                    function27 = function24;
                    i31 = i27;
                    function28 = function25;
                    function29 = function23;
                    textFieldColors3 = textFieldColors1111111111119;
                    function30 = function10;
                    z8 = z5;
                    function31 = function22;
                    z9 = true;
                }
            }
            composerStartRestartGroup.endDefaults();
            Function2<? super Composer, ? super Integer, Unit> function31111111111117 = function27;
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1732281618, i4, i31, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox (TextFieldDefaults.kt:1168)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1724716623, "CC(remember):TextFieldDefaults.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z10 = z9;
            } else {
                z10 = r19;
            }
            z11 = z10 | ((57344 & i4) == 16384 ? z9 : false);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z11) {
                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String text1112 = ((TransformedText) objRememberedValue).getText().getText();
            TextFieldType textFieldType1112 = TextFieldType.Outlined;
            TextFieldLabelPosition.Attached attached1112 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
            if (function3 == null) {
                composerStartRestartGroup.startReplaceGroup(1927058812);
                composerStartRestartGroup.endReplaceGroup();
                composableLambdaRememberComposableLambda = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(1927058813);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*1182@62008L15");
                composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(-1459717586, z9, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$DecorationBox$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                        invoke(textFieldLabelScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111111111117) {
                        ComposerKt.sourceInformation(composer3, "C1182@62013L8:TextFieldDefaults.kt#uh7d8r");
                        if (!composer3.shouldExecute((i31111111111117 & 17) != 16, i31111111111117 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(-1459717586, i31111111111117, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:1182)");
                        }
                        function3.invoke(composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
            }
            int i31111111111117 = i4 >> 9;
            int i31111111111118 = i31 << 21;
            int i31111111111119 = ((i4 << 3) & 896) | 6 | (458752 & i31111111111117) | (3670016 & i31111111111117) | (i31111111111118 & 29360128) | (i31111111111118 & 234881024) | (i31111111111118 & 1879048192);
            int i311111111111110 = (i4 & 896) | ((i31 >> 9) & 14) | ((i4 >> 6) & 112) | (i31111111111117 & 7168) | ((i4 >> 3) & 57344) | (i31 & 458752) | ((i31 << 6) & 3670016) | ((i31 << 3) & 29360128);
            composer2 = composerStartRestartGroup;
            Function2<? super Composer, ? super Integer, Unit> function31111111111118 = function20;
            TextFieldImplKt.CommonDecorationBox(textFieldType1112, text1112, function2, attached1112, composableLambdaRememberComposableLambda, function31111111111118, function26, function31, function29, function31111111111117, function28, z4, z, z8, interactionSource, paddingValues3, textFieldColors3, function30, composer2, i31111111111119, i311111111111110);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function14 = function31111111111117;
            function15 = function28;
            paddingValues2 = paddingValues3;
            function16 = function30;
            function12 = function31;
            function13 = function29;
            function17 = function31111111111118;
            function11 = function26;
            z7 = z8;
            textFieldColors2 = textFieldColors3;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function11 = function5;
            function12 = function6;
            function13 = function7;
            function14 = function8;
            function15 = function9;
            textFieldColors2 = textFieldColors;
            paddingValues2 = paddingValues;
            function16 = function10;
            z7 = z5;
            function17 = function4;
        }
        function18 = function3;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OutlinedTextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z7, function18, function17, function11, function12, function13, function14, function15, textFieldColors2, paddingValues2, function16, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: contentPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m2789contentPaddinga9UjIt4$default(OutlinedTextFieldDefaults outlinedTextFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldImplKt.getTextFieldPadding();
        }
        return outlinedTextFieldDefaults.m2793contentPaddinga9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: contentPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m2793contentPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return PaddingKt.m1043PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    public final TextFieldColors colors(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -471651810, "C(colors)1215@63265L11,1215@63277L30:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-471651810, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1215)");
        }
        TextFieldColors defaultOutlinedTextFieldColors = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i << 3) & 112);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return defaultOutlinedTextFieldColors;
    }

    /* JADX INFO: renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m2792colors0hiis_0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        ComposerKt.sourceInformationMarkerStart(composer, 1767617725, "C(colors)N(focusedTextColor:c#ui.graphics.Color,unfocusedTextColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,errorTextColor:c#ui.graphics.Color,focusedContainerColor:c#ui.graphics.Color,unfocusedContainerColor:c#ui.graphics.Color,disabledContainerColor:c#ui.graphics.Color,errorContainerColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,selectionColors,focusedBorderColor:c#ui.graphics.Color,unfocusedBorderColor:c#ui.graphics.Color,disabledBorderColor:c#ui.graphics.Color,errorBorderColor:c#ui.graphics.Color,focusedLeadingIconColor:c#ui.graphics.Color,unfocusedLeadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,focusedTrailingIconColor:c#ui.graphics.Color,unfocusedTrailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,focusedPlaceholderColor:c#ui.graphics.Color,unfocusedPlaceholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color,errorPlaceholderColor:c#ui.graphics.Color,focusedSupportingTextColor:c#ui.graphics.Color,unfocusedSupportingTextColor:c#ui.graphics.Color,disabledSupportingTextColor:c#ui.graphics.Color,errorSupportingTextColor:c#ui.graphics.Color,focusedPrefixColor:c#ui.graphics.Color,unfocusedPrefixColor:c#ui.graphics.Color,disabledPrefixColor:c#ui.graphics.Color,errorPrefixColor:c#ui.graphics.Color,focusedSuffixColor:c#ui.graphics.Color,unfocusedSuffixColor:c#ui.graphics.Color,disabledSuffixColor:c#ui.graphics.Color,errorSuffixColor:c#ui.graphics.Color)1317@70088L11,1317@70100L30:TextFieldDefaults.kt#uh7d8r");
        long jM5348getUnspecified0d7_KjU = (i6 & 1) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j;
        long jM5348getUnspecified0d7_KjU2 = (i6 & 2) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j2;
        long jM5348getUnspecified0d7_KjU3 = (i6 & 4) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j3;
        long jM5348getUnspecified0d7_KjU4 = (i6 & 8) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j4;
        long jM5348getUnspecified0d7_KjU5 = (i6 & 16) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j5;
        long jM5348getUnspecified0d7_KjU6 = (i6 & 32) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j6;
        long jM5348getUnspecified0d7_KjU7 = (i6 & 64) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j7;
        long jM5348getUnspecified0d7_KjU8 = (i6 & 128) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j8;
        long jM5348getUnspecified0d7_KjU9 = (i6 & 256) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j9;
        long jM5348getUnspecified0d7_KjU10 = (i6 & 512) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j10;
        TextSelectionColors textSelectionColors2 = (i6 & 1024) != 0 ? null : textSelectionColors;
        long jM5348getUnspecified0d7_KjU11 = (i6 & 2048) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j11;
        long jM5348getUnspecified0d7_KjU12 = (i6 & 4096) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j12;
        long jM5348getUnspecified0d7_KjU13 = (i6 & 8192) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j13;
        long jM5348getUnspecified0d7_KjU14 = (i6 & 16384) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j14;
        long jM5348getUnspecified0d7_KjU15 = (32768 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j15;
        long jM5348getUnspecified0d7_KjU16 = (65536 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j16;
        long jM5348getUnspecified0d7_KjU17 = (131072 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j17;
        long jM5348getUnspecified0d7_KjU18 = (262144 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j18;
        long jM5348getUnspecified0d7_KjU19 = (524288 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j19;
        long jM5348getUnspecified0d7_KjU20 = (1048576 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j20;
        long jM5348getUnspecified0d7_KjU21 = (2097152 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j21;
        long jM5348getUnspecified0d7_KjU22 = (4194304 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j22;
        long jM5348getUnspecified0d7_KjU23 = (8388608 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j23;
        long jM5348getUnspecified0d7_KjU24 = (16777216 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j24;
        long jM5348getUnspecified0d7_KjU25 = (33554432 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j25;
        long jM5348getUnspecified0d7_KjU26 = (67108864 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j26;
        long jM5348getUnspecified0d7_KjU27 = (134217728 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j27;
        long jM5348getUnspecified0d7_KjU28 = (268435456 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j28;
        long jM5348getUnspecified0d7_KjU29 = (536870912 & i6) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j29;
        long jM5348getUnspecified0d7_KjU30 = (i6 & 1073741824) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j30;
        long jM5348getUnspecified0d7_KjU31 = (i7 & 1) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j31;
        long jM5348getUnspecified0d7_KjU32 = (i7 & 2) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j32;
        long jM5348getUnspecified0d7_KjU33 = (i7 & 4) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j33;
        long jM5348getUnspecified0d7_KjU34 = (i7 & 8) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j34;
        long jM5348getUnspecified0d7_KjU35 = (i7 & 16) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j35;
        long jM5348getUnspecified0d7_KjU36 = (i7 & 32) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j36;
        long jM5348getUnspecified0d7_KjU37 = (i7 & 64) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j37;
        long jM5348getUnspecified0d7_KjU38 = (i7 & 128) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j38;
        long jM5348getUnspecified0d7_KjU39 = (i7 & 256) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j39;
        long jM5348getUnspecified0d7_KjU40 = (i7 & 512) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j40;
        long jM5348getUnspecified0d7_KjU41 = (i7 & 1024) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j41;
        long jM5348getUnspecified0d7_KjU42 = (i7 & 2048) != 0 ? Color.INSTANCE.m5348getUnspecified0d7_KjU() : j42;
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1767617725, i, i2, "androidx.compose.material3.OutlinedTextFieldDefaults.colors (TextFieldDefaults.kt:1317)");
        }
        TextFieldColors textFieldColorsM3072copyejIjP34 = getDefaultOutlinedTextFieldColors(MaterialTheme.INSTANCE.getColorScheme(composer, 6), composer, (i5 >> 6) & 112).m3072copyejIjP34(jM5348getUnspecified0d7_KjU, jM5348getUnspecified0d7_KjU2, jM5348getUnspecified0d7_KjU3, jM5348getUnspecified0d7_KjU4, jM5348getUnspecified0d7_KjU5, jM5348getUnspecified0d7_KjU6, jM5348getUnspecified0d7_KjU7, jM5348getUnspecified0d7_KjU8, jM5348getUnspecified0d7_KjU9, jM5348getUnspecified0d7_KjU10, textSelectionColors2, jM5348getUnspecified0d7_KjU11, jM5348getUnspecified0d7_KjU12, jM5348getUnspecified0d7_KjU13, jM5348getUnspecified0d7_KjU14, jM5348getUnspecified0d7_KjU15, jM5348getUnspecified0d7_KjU16, jM5348getUnspecified0d7_KjU17, jM5348getUnspecified0d7_KjU18, jM5348getUnspecified0d7_KjU19, jM5348getUnspecified0d7_KjU20, jM5348getUnspecified0d7_KjU21, jM5348getUnspecified0d7_KjU22, jM5348getUnspecified0d7_KjU23, jM5348getUnspecified0d7_KjU24, jM5348getUnspecified0d7_KjU25, jM5348getUnspecified0d7_KjU26, jM5348getUnspecified0d7_KjU27, jM5348getUnspecified0d7_KjU28, jM5348getUnspecified0d7_KjU29, jM5348getUnspecified0d7_KjU30, jM5348getUnspecified0d7_KjU31, jM5348getUnspecified0d7_KjU32, jM5348getUnspecified0d7_KjU33, jM5348getUnspecified0d7_KjU34, jM5348getUnspecified0d7_KjU35, jM5348getUnspecified0d7_KjU36, jM5348getUnspecified0d7_KjU37, jM5348getUnspecified0d7_KjU38, jM5348getUnspecified0d7_KjU39, jM5348getUnspecified0d7_KjU40, jM5348getUnspecified0d7_KjU41, jM5348getUnspecified0d7_KjU42);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColorsM3072copyejIjP34;
    }

    public final TextFieldColors getDefaultOutlinedTextFieldColors(ColorScheme colorScheme, Composer composer, int i) {
        TextFieldColors textFieldColors;
        ComposerKt.sourceInformationMarkerStart(composer, -292363577, "C(<get-defaultOutlinedTextFieldColors>):TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-292363577, i, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.<get-defaultOutlinedTextFieldColors> (TextFieldDefaults.kt:1365)");
        }
        TextFieldColors defaultOutlinedTextFieldColorsCached = colorScheme.getDefaultOutlinedTextFieldColorsCached();
        if (defaultOutlinedTextFieldColorsCached == null) {
            composer.startReplaceGroup(390452338);
            composer.endReplaceGroup();
            textFieldColors = null;
        } else {
            composer.startReplaceGroup(390452339);
            ComposerKt.sourceInformation(composer, "*1367@72895L7");
            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composer.consume(localTextSelectionColors);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextSelectionColors textSelectionColors = (TextSelectionColors) objConsume;
            if (!Intrinsics.areEqual(defaultOutlinedTextFieldColorsCached.getTextSelectionColors(), textSelectionColors)) {
                defaultOutlinedTextFieldColorsCached = defaultOutlinedTextFieldColorsCached.m3072copyejIjP34(((-1025) & 1) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTextColor : 0L, ((-1025) & 2) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTextColor : 0L, ((-1025) & 4) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTextColor : 0L, ((-1025) & 8) != 0 ? defaultOutlinedTextFieldColorsCached.errorTextColor : 0L, ((-1025) & 16) != 0 ? defaultOutlinedTextFieldColorsCached.focusedContainerColor : 0L, ((-1025) & 32) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedContainerColor : 0L, ((-1025) & 64) != 0 ? defaultOutlinedTextFieldColorsCached.disabledContainerColor : 0L, ((-1025) & 128) != 0 ? defaultOutlinedTextFieldColorsCached.errorContainerColor : 0L, ((-1025) & 256) != 0 ? defaultOutlinedTextFieldColorsCached.cursorColor : 0L, ((-1025) & 512) != 0 ? defaultOutlinedTextFieldColorsCached.errorCursorColor : 0L, ((-1025) & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.textSelectionColors : textSelectionColors, ((-1025) & 2048) != 0 ? defaultOutlinedTextFieldColorsCached.focusedIndicatorColor : 0L, ((-1025) & 4096) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedIndicatorColor : 0L, ((-1025) & 8192) != 0 ? defaultOutlinedTextFieldColorsCached.disabledIndicatorColor : 0L, ((-1025) & 16384) != 0 ? defaultOutlinedTextFieldColorsCached.errorIndicatorColor : 0L, ((-1025) & 32768) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLeadingIconColor : 0L, ((-1025) & 65536) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLeadingIconColor : 0L, ((-1025) & 131072) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLeadingIconColor : 0L, ((-1025) & 262144) != 0 ? defaultOutlinedTextFieldColorsCached.errorLeadingIconColor : 0L, ((-1025) & 524288) != 0 ? defaultOutlinedTextFieldColorsCached.focusedTrailingIconColor : 0L, ((-1025) & 1048576) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedTrailingIconColor : 0L, ((-1025) & 2097152) != 0 ? defaultOutlinedTextFieldColorsCached.disabledTrailingIconColor : 0L, ((-1025) & 4194304) != 0 ? defaultOutlinedTextFieldColorsCached.errorTrailingIconColor : 0L, ((-1025) & 8388608) != 0 ? defaultOutlinedTextFieldColorsCached.focusedLabelColor : 0L, ((-1025) & 16777216) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedLabelColor : 0L, ((-1025) & GroupFlagsKt.HasAuxSlotFlag) != 0 ? defaultOutlinedTextFieldColorsCached.disabledLabelColor : 0L, ((-1025) & 67108864) != 0 ? defaultOutlinedTextFieldColorsCached.errorLabelColor : 0L, ((-1025) & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPlaceholderColor : 0L, ((-1025) & GroupFlagsKt.IsMovableContentFlag) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPlaceholderColor : 0L, ((-1025) & GroupFlagsKt.HasMovableContentFlag) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPlaceholderColor : 0L, ((-1025) & 1073741824) != 0 ? defaultOutlinedTextFieldColorsCached.errorPlaceholderColor : 0L, ((-1025) & Integer.MIN_VALUE) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSupportingTextColor : 0L, (2047 & 1) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSupportingTextColor : 0L, (2047 & 2) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSupportingTextColor : 0L, (2047 & 4) != 0 ? defaultOutlinedTextFieldColorsCached.errorSupportingTextColor : 0L, (2047 & 8) != 0 ? defaultOutlinedTextFieldColorsCached.focusedPrefixColor : 0L, (2047 & 16) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedPrefixColor : 0L, (2047 & 32) != 0 ? defaultOutlinedTextFieldColorsCached.disabledPrefixColor : 0L, (2047 & 64) != 0 ? defaultOutlinedTextFieldColorsCached.errorPrefixColor : 0L, (2047 & 128) != 0 ? defaultOutlinedTextFieldColorsCached.focusedSuffixColor : 0L, (2047 & 256) != 0 ? defaultOutlinedTextFieldColorsCached.unfocusedSuffixColor : 0L, (2047 & 512) != 0 ? defaultOutlinedTextFieldColorsCached.disabledSuffixColor : 0L, (2047 & 1024) != 0 ? defaultOutlinedTextFieldColorsCached.errorSuffixColor : 0L);
                colorScheme.setDefaultOutlinedTextFieldColorsCached$material3(defaultOutlinedTextFieldColorsCached);
            }
            composer.endReplaceGroup();
            textFieldColors = defaultOutlinedTextFieldColorsCached;
        }
        if (textFieldColors != null) {
            composer.startReplaceGroup(-1788515437);
            composer.endReplaceGroup();
        } else {
            composer.startReplaceGroup(-1788321191);
            ComposerKt.sourceInformation(composer, "1389@74318L7");
            long jFromToken = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusInputColor());
            long jFromToken2 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputColor());
            long jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null);
            long jFromToken3 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorInputColor());
            long jM5347getTransparent0d7_KjU = Color.INSTANCE.m5347getTransparent0d7_KjU();
            long jM5347getTransparent0d7_KjU2 = Color.INSTANCE.m5347getTransparent0d7_KjU();
            long jM5347getTransparent0d7_KjU3 = Color.INSTANCE.m5347getTransparent0d7_KjU();
            long jM5347getTransparent0d7_KjU4 = Color.INSTANCE.m5347getTransparent0d7_KjU();
            long jFromToken4 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getCaretColor());
            long jFromToken5 = ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorFocusCaretColor());
            ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors2 = TextSelectionColorsKt.getLocalTextSelectionColors();
            ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composer.consume(localTextSelectionColors2);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextFieldColors textFieldColors2 = new TextFieldColors(jFromToken, jFromToken2, jM5311copywmQWz5c$default, jFromToken3, jM5347getTransparent0d7_KjU, jM5347getTransparent0d7_KjU2, jM5347getTransparent0d7_KjU3, jM5347getTransparent0d7_KjU4, jFromToken4, jFromToken5, (TextSelectionColors) objConsume2, ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusOutlineColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getOutlineColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledOutlineColor()), 0.12f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorOutlineColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getLeadingIconColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledLeadingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getTrailingIconColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledTrailingIconColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusLabelColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getLabelColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledLabelColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorLabelColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledInputColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getFocusSupportingColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getSupportingColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getDisabledSupportingColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getErrorSupportingColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), 0.38f, 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, OutlinedTextFieldTokens.INSTANCE.getInputSuffixColor()), null);
            colorScheme.setDefaultOutlinedTextFieldColorsCached$material3(textFieldColors2);
            composer.endReplaceGroup();
            textFieldColors = textFieldColors2;
        }
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColors;
    }

    /* JADX WARN: Code duplicated, block: B:112:0x0139  */
    /* JADX WARN: Code duplicated, block: B:114:0x013d  */
    /* JADX WARN: Code duplicated, block: B:117:0x014b  */
    /* JADX WARN: Code duplicated, block: B:120:0x0158  */
    /* JADX WARN: Code duplicated, block: B:123:0x015f  */
    /* JADX WARN: Code duplicated, block: B:127:0x016b  */
    /* JADX WARN: Code duplicated, block: B:130:0x01af  */
    /* JADX WARN: Code duplicated, block: B:131:0x01b3  */
    /* JADX WARN: Code duplicated, block: B:134:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:136:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:26:0x0052  */
    /* JADX WARN: Code duplicated, block: B:27:0x0055  */
    /* JADX WARN: Code duplicated, block: B:29:0x0059  */
    /* JADX WARN: Code duplicated, block: B:31:0x0061  */
    /* JADX WARN: Code duplicated, block: B:32:0x0064  */
    /* JADX WARN: Code duplicated, block: B:37:0x006e  */
    /* JADX WARN: Code duplicated, block: B:39:0x0072  */
    /* JADX WARN: Code duplicated, block: B:41:0x007a  */
    /* JADX WARN: Code duplicated, block: B:42:0x007d  */
    /* JADX WARN: Code duplicated, block: B:45:0x0083  */
    /* JADX WARN: Code duplicated, block: B:48:0x0089  */
    /* JADX WARN: Code duplicated, block: B:50:0x008d  */
    /* JADX WARN: Code duplicated, block: B:52:0x0095  */
    /* JADX WARN: Code duplicated, block: B:53:0x0098  */
    /* JADX WARN: Code duplicated, block: B:56:0x009e  */
    /* JADX WARN: Code duplicated, block: B:59:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:61:0x00a9  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:64:0x00b4  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ba  */
    /* JADX WARN: Code duplicated, block: B:70:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:72:0x00c5  */
    /* JADX WARN: Code duplicated, block: B:74:0x00cd  */
    /* JADX WARN: Code duplicated, block: B:75:0x00d0  */
    /* JADX WARN: Code duplicated, block: B:78:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:81:0x00de  */
    /* JADX WARN: Code duplicated, block: B:82:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:84:0x00e4  */
    /* JADX WARN: Code duplicated, block: B:86:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:87:0x00ed  */
    /* JADX WARN: Code duplicated, block: B:91:0x00f9  */
    /* JADX WARN: Code duplicated, block: B:92:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:95:0x0104  */
    /* JADX WARN: Code duplicated, block: B:97:0x0119  */
    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to OutlinedTextFieldDefaults.Container", replaceWith = @ReplaceWith(expression = "Container(\n    enabled = enabled,\n    isError = isError,\n    interactionSource = interactionSource,\n    colors = colors,\n    shape = shape,\n    focusedBorderThickness = focusedBorderThickness,\n    unfocusedBorderThickness = unfocusedBorderThickness,\n)", imports = {}))
    /* JADX INFO: renamed from: ContainerBox-nbWgWpA, reason: not valid java name */
    public final void m2791ContainerBoxnbWgWpA(final boolean z, final boolean z2, final InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        InteractionSource interactionSource2;
        int i4;
        TextFieldColors textFieldColorsColors;
        Shape shape2;
        float f3;
        float f4;
        int i5;
        boolean z5;
        final TextFieldColors textFieldColors2;
        final Shape shape3;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Composer composerStartRestartGroup = composer.startRestartGroup(1461761386);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContainerBox)N(enabled,isError,interactionSource,colors,shape,focusedBorderThickness:c#ui.unit.Dp,unfocusedBorderThickness:c#ui.unit.Dp)1482@80172L348:TextFieldDefaults.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            z3 = z;
        } else if ((i & 6) == 0) {
            z3 = z;
            i3 = (composerStartRestartGroup.changed(z3) ? 4 : 2) | i;
        } else {
            z3 = z;
            i3 = i;
        }
        if ((i2 & 2) == 0) {
            if ((i & 48) == 0) {
                z4 = z2;
                i3 |= composerStartRestartGroup.changed(z4) ? 32 : 16;
            }
            if ((i2 & 4) != 0) {
                if ((i & 384) == 0) {
                    interactionSource2 = interactionSource;
                    if (composerStartRestartGroup.changed(interactionSource2)) {
                        i4 = 256;
                    } else {
                        i4 = 128;
                    }
                    i3 |= i4;
                }
                if ((i & 3072) == 0) {
                    if ((i2 & 8) == 0) {
                        textFieldColorsColors = textFieldColors;
                        int i6 = composerStartRestartGroup.changed(textFieldColorsColors) ? 2048 : 1024;
                        i3 |= i6;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    i3 |= i6;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i & 24576) == 0) {
                    if ((i2 & 16) == 0) {
                        shape2 = shape;
                        int i7 = composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                        i3 |= i7;
                    } else {
                        shape2 = shape;
                    }
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                if ((196608 & i) == 0) {
                    if ((i2 & 32) == 0) {
                        f3 = f;
                        int i8 = composerStartRestartGroup.changed(f3) ? 131072 : 65536;
                        i3 |= i8;
                    } else {
                        f3 = f;
                    }
                    i3 |= i8;
                } else {
                    f3 = f;
                }
                if ((1572864 & i) == 0) {
                    if ((i2 & 64) == 0) {
                        f4 = f2;
                        int i9 = composerStartRestartGroup.changed(f4) ? 1048576 : 524288;
                        i3 |= i9;
                    } else {
                        f4 = f2;
                    }
                    i3 |= i9;
                } else {
                    f4 = f2;
                }
                if ((i2 & 128) != 0) {
                    i3 |= 12582912;
                } else if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i5 = 8388608;
                    } else {
                        i5 = 4194304;
                    }
                    i3 |= i5;
                }
                if ((4793491 & i3) != 4793490) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "1477@79964L8,1478@80023L5");
                    if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                        if ((i2 & 8) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            f3 = FocusedBorderThickness;
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            f4 = UnfocusedBorderThickness;
                            i3 &= -3670017;
                        }
                    } else {
                        composerStartRestartGroup.skipToGroupEnd();
                        if ((i2 & 8) != 0) {
                            i3 &= -7169;
                        }
                        if ((i2 & 16) != 0) {
                            i3 &= -57345;
                        }
                        if ((i2 & 32) != 0) {
                            i3 &= -458753;
                        }
                        if ((i2 & 64) != 0) {
                            i3 &= -3670017;
                        }
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1461761386, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1482)");
                    }
                    int i10 = (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896);
                    int i11 = i3 << 3;
                    int i12 = (i11 & 234881024) | i10 | (57344 & i11) | (458752 & i11) | (3670016 & i11) | (29360128 & i11);
                    InteractionSource interactionSource3 = interactionSource2;
                    textFieldColors2 = textFieldColorsColors;
                    shape3 = shape2;
                    f5 = f3;
                    f6 = f4;
                    m2790Container4EFweAY(z3, z4, interactionSource3, Modifier.INSTANCE, textFieldColors2, shape3, f5, f6, composerStartRestartGroup, i12, 0);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                } else {
                    composerStartRestartGroup.skipToGroupEnd();
                    textFieldColors2 = textFieldColorsColors;
                    shape3 = shape2;
                    f5 = f3;
                    f6 = f4;
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return OutlinedTextFieldDefaults.ContainerBox_nbWgWpA$lambda$7(this.f$0, z, z2, interactionSource, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i3 |= 384;
            interactionSource2 = interactionSource;
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    textFieldColorsColors = textFieldColors;
                    if (composerStartRestartGroup.changed(textFieldColorsColors)) {
                    }
                    i3 |= i6;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                i3 |= i6;
            } else {
                textFieldColorsColors = textFieldColors;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    f3 = f;
                    if (composerStartRestartGroup.changed(f3)) {
                    }
                    i3 |= i8;
                } else {
                    f3 = f;
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f4 = f2;
                    if (composerStartRestartGroup.changed(f4)) {
                    }
                    i3 |= i9;
                } else {
                    f4 = f2;
                }
                i3 |= i9;
            } else {
                f4 = f2;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if ((4793491 & i3) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1477@79964L8,1478@80023L5");
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        f3 = FocusedBorderThickness;
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        f4 = UnfocusedBorderThickness;
                        i3 &= -3670017;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        f3 = FocusedBorderThickness;
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        f4 = UnfocusedBorderThickness;
                        i3 &= -3670017;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1461761386, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1482)");
                }
                int i13 = (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896);
                int i14 = i3 << 3;
                int i15 = (i14 & 234881024) | i13 | (57344 & i14) | (458752 & i14) | (3670016 & i14) | (29360128 & i14);
                InteractionSource interactionSource4 = interactionSource2;
                textFieldColors2 = textFieldColorsColors;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
                m2790Container4EFweAY(z3, z4, interactionSource4, Modifier.INSTANCE, textFieldColors2, shape3, f5, f6, composerStartRestartGroup, i15, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                textFieldColors2 = textFieldColorsColors;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.ContainerBox_nbWgWpA$lambda$7(this.f$0, z, z2, interactionSource, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 48;
        z4 = z2;
        if ((i2 & 4) != 0) {
            if ((i & 384) == 0) {
                interactionSource2 = interactionSource;
                if (composerStartRestartGroup.changed(interactionSource2)) {
                    i4 = 256;
                } else {
                    i4 = 128;
                }
                i3 |= i4;
            }
            if ((i & 3072) == 0) {
                if ((i2 & 8) == 0) {
                    textFieldColorsColors = textFieldColors;
                    if (composerStartRestartGroup.changed(textFieldColorsColors)) {
                    }
                    i3 |= i6;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                i3 |= i6;
            } else {
                textFieldColorsColors = textFieldColors;
            }
            if ((i & 24576) == 0) {
                if ((i2 & 16) == 0) {
                    shape2 = shape;
                    if (composerStartRestartGroup.changed(shape2)) {
                    }
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    f3 = f;
                    if (composerStartRestartGroup.changed(f3)) {
                    }
                    i3 |= i8;
                } else {
                    f3 = f;
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f4 = f2;
                    if (composerStartRestartGroup.changed(f4)) {
                    }
                    i3 |= i9;
                } else {
                    f4 = f2;
                }
                i3 |= i9;
            } else {
                f4 = f2;
            }
            if ((i2 & 128) != 0) {
                i3 |= 12582912;
            } else if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i5 = 8388608;
                } else {
                    i5 = 4194304;
                }
                i3 |= i5;
            }
            if ((4793491 & i3) != 4793490) {
                z5 = true;
            } else {
                z5 = false;
            }
            if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "1477@79964L8,1478@80023L5");
                if ((i & 1) != 0) {
                    if ((i2 & 8) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        f3 = FocusedBorderThickness;
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        f4 = UnfocusedBorderThickness;
                        i3 &= -3670017;
                    }
                } else {
                    if ((i2 & 8) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                        i3 &= -7169;
                    }
                    if ((i2 & 16) != 0) {
                        shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -57345;
                    }
                    if ((i2 & 32) != 0) {
                        f3 = FocusedBorderThickness;
                        i3 &= -458753;
                    }
                    if ((i2 & 64) != 0) {
                        f4 = UnfocusedBorderThickness;
                        i3 &= -3670017;
                    }
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1461761386, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1482)");
                }
                int i16 = (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896);
                int i17 = i3 << 3;
                int i18 = (i17 & 234881024) | i16 | (57344 & i17) | (458752 & i17) | (3670016 & i17) | (29360128 & i17);
                InteractionSource interactionSource5 = interactionSource2;
                textFieldColors2 = textFieldColorsColors;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
                m2790Container4EFweAY(z3, z4, interactionSource5, Modifier.INSTANCE, textFieldColors2, shape3, f5, f6, composerStartRestartGroup, i18, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                textFieldColors2 = textFieldColorsColors;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return OutlinedTextFieldDefaults.ContainerBox_nbWgWpA$lambda$7(this.f$0, z, z2, interactionSource, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 384;
        interactionSource2 = interactionSource;
        if ((i & 3072) == 0) {
            if ((i2 & 8) == 0) {
                textFieldColorsColors = textFieldColors;
                if (composerStartRestartGroup.changed(textFieldColorsColors)) {
                }
                i3 |= i6;
            } else {
                textFieldColorsColors = textFieldColors;
            }
            i3 |= i6;
        } else {
            textFieldColorsColors = textFieldColors;
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                if (composerStartRestartGroup.changed(shape2)) {
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            i3 |= i7;
        } else {
            shape2 = shape;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
                f3 = f;
                if (composerStartRestartGroup.changed(f3)) {
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            i3 |= i8;
        } else {
            f3 = f;
        }
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
                f4 = f2;
                if (composerStartRestartGroup.changed(f4)) {
                }
                i3 |= i9;
            } else {
                f4 = f2;
            }
            i3 |= i9;
        } else {
            f4 = f2;
        }
        if ((i2 & 128) != 0) {
            i3 |= 12582912;
        } else if ((i & 12582912) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i5 = 8388608;
            } else {
                i5 = 4194304;
            }
            i3 |= i5;
        }
        if ((4793491 & i3) != 4793490) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (composerStartRestartGroup.shouldExecute(z5, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "1477@79964L8,1478@80023L5");
            if ((i & 1) != 0) {
                if ((i2 & 8) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    f3 = FocusedBorderThickness;
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    f4 = UnfocusedBorderThickness;
                    i3 &= -3670017;
                }
            } else {
                if ((i2 & 8) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 21) & 14);
                    i3 &= -7169;
                }
                if ((i2 & 16) != 0) {
                    shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -57345;
                }
                if ((i2 & 32) != 0) {
                    f3 = FocusedBorderThickness;
                    i3 &= -458753;
                }
                if ((i2 & 64) != 0) {
                    f4 = UnfocusedBorderThickness;
                    i3 &= -3670017;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1461761386, i3, -1, "androidx.compose.material3.OutlinedTextFieldDefaults.ContainerBox (TextFieldDefaults.kt:1482)");
            }
            int i19 = (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896);
            int i110 = i3 << 3;
            int i111 = (i110 & 234881024) | i19 | (57344 & i110) | (458752 & i110) | (3670016 & i110) | (29360128 & i110);
            InteractionSource interactionSource6 = interactionSource2;
            textFieldColors2 = textFieldColorsColors;
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
            m2790Container4EFweAY(z3, z4, interactionSource6, Modifier.INSTANCE, textFieldColors2, shape3, f5, f6, composerStartRestartGroup, i111, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            textFieldColors2 = textFieldColorsColors;
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
        }
        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.OutlinedTextFieldDefaults$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return OutlinedTextFieldDefaults.ContainerBox_nbWgWpA$lambda$7(this.f$0, z, z2, interactionSource, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }
}
