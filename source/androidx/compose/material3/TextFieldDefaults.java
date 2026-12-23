package androidx.compose.material3;

import androidx.compose.animation.SingleValueAnimationKt;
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
import androidx.compose.material3.tokens.FilledTextFieldTokens;
import androidx.compose.material3.tokens.MotionSchemeKeyTokens;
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

/* JADX INFO: compiled from: TextFieldDefaults.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000¢\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b#\n\u0002\u0018\u0002\n\u0002\b\u0019\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0002\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020 2 \b\u0002\u0010!\u001a\u001a\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020$\u0018\u00010\"¢\u0006\u0002\b%¢\u0006\u0002\b&2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\b\b\u0002\u0010.\u001a\u00020\u00182\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u0002022\u0013\b\u0002\u00103\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%H\u0007¢\u0006\u0002\u00104JY\u00105\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u0002072\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tH\u0007¢\u0006\u0004\b:\u0010;JU\u0010<\u001a\u000207*\u0002072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\n\b\u0002\u0010/\u001a\u0004\u0018\u0001002\n\b\u0002\u0010=\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\t¢\u0006\u0004\b>\u0010?J¦\u0002\u0010@\u001a\u00020$2\u0006\u0010A\u001a\u00020B2\u0011\u0010C\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010D\u001a\u00020\u00182\u0006\u0010E\u001a\u00020F2\u0006\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010.\u001a\u00020\u00182\u0015\b\u0002\u0010!\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010'\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010)\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010*\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\u0015\b\u0002\u0010-\u001a\u000f\u0012\u0004\u0012\u00020$\u0018\u00010(¢\u0006\u0002\b%2\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010/\u001a\u0002002\b\b\u0002\u00101\u001a\u0002022\u0013\b\u0002\u00103\u001a\r\u0012\u0004\u0012\u00020$0(¢\u0006\u0002\b%H\u0007¢\u0006\u0002\u0010GJ5\u0010H\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\t¢\u0006\u0004\bM\u0010NJ5\u0010O\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\t¢\u0006\u0004\bP\u0010NJ7\u0010Q\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\tH\u0000¢\u0006\u0004\bR\u0010NJ\r\u0010/\u001a\u000200H\u0007¢\u0006\u0002\u0010SJÂ\u0003\u0010/\u001a\u0002002\b\b\u0002\u0010T\u001a\u00020U2\b\b\u0002\u0010V\u001a\u00020U2\b\b\u0002\u0010W\u001a\u00020U2\b\b\u0002\u0010X\u001a\u00020U2\b\b\u0002\u0010Y\u001a\u00020U2\b\b\u0002\u0010Z\u001a\u00020U2\b\b\u0002\u0010[\u001a\u00020U2\b\b\u0002\u0010\\\u001a\u00020U2\b\b\u0002\u0010]\u001a\u00020U2\b\b\u0002\u0010^\u001a\u00020U2\n\b\u0002\u0010_\u001a\u0004\u0018\u00010`2\b\b\u0002\u0010a\u001a\u00020U2\b\b\u0002\u0010b\u001a\u00020U2\b\b\u0002\u0010c\u001a\u00020U2\b\b\u0002\u0010d\u001a\u00020U2\b\b\u0002\u0010e\u001a\u00020U2\b\b\u0002\u0010f\u001a\u00020U2\b\b\u0002\u0010g\u001a\u00020U2\b\b\u0002\u0010h\u001a\u00020U2\b\b\u0002\u0010i\u001a\u00020U2\b\b\u0002\u0010j\u001a\u00020U2\b\b\u0002\u0010k\u001a\u00020U2\b\b\u0002\u0010l\u001a\u00020U2\b\b\u0002\u0010m\u001a\u00020U2\b\b\u0002\u0010n\u001a\u00020U2\b\b\u0002\u0010o\u001a\u00020U2\b\b\u0002\u0010p\u001a\u00020U2\b\b\u0002\u0010q\u001a\u00020U2\b\b\u0002\u0010r\u001a\u00020U2\b\b\u0002\u0010s\u001a\u00020U2\b\b\u0002\u0010t\u001a\u00020U2\b\b\u0002\u0010u\u001a\u00020U2\b\b\u0002\u0010v\u001a\u00020U2\b\b\u0002\u0010w\u001a\u00020U2\b\b\u0002\u0010x\u001a\u00020U2\b\b\u0002\u0010y\u001a\u00020U2\b\b\u0002\u0010z\u001a\u00020U2\b\b\u0002\u0010{\u001a\u00020U2\b\b\u0002\u0010|\u001a\u00020U2\b\b\u0002\u0010}\u001a\u00020U2\b\b\u0002\u0010~\u001a\u00020U2\b\b\u0002\u0010\u007f\u001a\u00020U2\t\b\u0002\u0010\u0080\u0001\u001a\u00020UH\u0007¢\u0006\u0006\b\u0081\u0001\u0010\u0082\u0001J\u001d\u0010\u0083\u0001\u001a\u000200*\u00030\u0084\u00012\u0007\u0010\u0085\u0001\u001a\u00020`H\u0000¢\u0006\u0003\b\u0086\u0001JI\u0010<\u001a\u000207*\u0002072\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010/\u001a\u0002002\b\b\u0002\u00108\u001a\u00020\t2\b\b\u0002\u00109\u001a\u00020\tH\u0007¢\u0006\u0006\b\u0087\u0001\u0010\u0088\u0001J9\u0010\u0089\u0001\u001a\u00020$2\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010.\u001a\u00020\u00182\u0006\u0010\u001d\u001a\u00020\u001e2\u0006\u0010/\u001a\u0002002\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u0007¢\u0006\u0003\u0010\u008a\u0001J9\u0010\u0097\u0001\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\tH\u0007¢\u0006\u0005\b\u0098\u0001\u0010NJ9\u0010\u0099\u0001\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\tH\u0007¢\u0006\u0005\b\u009a\u0001\u0010NJ9\u0010\u009b\u0001\u001a\u0002022\b\b\u0002\u0010I\u001a\u00020\t2\b\b\u0002\u0010K\u001a\u00020\t2\b\b\u0002\u0010J\u001a\u00020\t2\b\b\u0002\u0010L\u001a\u00020\tH\u0007¢\u0006\u0005\b\u009c\u0001\u0010NR\u0011\u0010\u0004\u001a\u00020\u00058G¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\b\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\r\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000e\u0010\u000bR\u0013\u0010\u000f\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0010\u0010\u000bR\u0013\u0010\u0011\u001a\u00020\t¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u0012\u0010\u000bR\u001d\u0010\u008b\u0001\u001a\u00020\u00058GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u008c\u0001\u0010\u0003\u001a\u0005\b\u008d\u0001\u0010\u0007R\u001d\u0010\u008e\u0001\u001a\u00020\u00058GX\u0087\u0004¢\u0006\u000e\u0012\u0005\b\u008f\u0001\u0010\u0003\u001a\u0005\b\u0090\u0001\u0010\u0007R!\u0010\u0091\u0001\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0002\u0010\f\u0012\u0005\b\u0092\u0001\u0010\u0003\u001a\u0005\b\u0093\u0001\u0010\u000bR!\u0010\u0094\u0001\u001a\u00020\t8\u0006X\u0087\u0004¢\u0006\u0012\n\u0002\u0010\f\u0012\u0005\b\u0095\u0001\u0010\u0003\u001a\u0005\b\u0096\u0001\u0010\u000b¨\u0006\u009d\u0001"}, d2 = {"Landroidx/compose/material3/TextFieldDefaults;", "", "<init>", "()V", "shape", "Landroidx/compose/ui/graphics/Shape;", "getShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "MinHeight", "Landroidx/compose/ui/unit/Dp;", "getMinHeight-D9Ej5fM", "()F", "F", "MinWidth", "getMinWidth-D9Ej5fM", "UnfocusedIndicatorThickness", "getUnfocusedIndicatorThickness-D9Ej5fM", "FocusedIndicatorThickness", "getFocusedIndicatorThickness-D9Ej5fM", "decorator", "Landroidx/compose/foundation/text/input/TextFieldDecorator;", "state", "Landroidx/compose/foundation/text/input/TextFieldState;", "enabled", "", "lineLimits", "Landroidx/compose/foundation/text/input/TextFieldLineLimits;", "outputTransformation", "Landroidx/compose/foundation/text/input/OutputTransformation;", "interactionSource", "Landroidx/compose/foundation/interaction/InteractionSource;", "labelPosition", "Landroidx/compose/material3/TextFieldLabelPosition;", "label", "Lkotlin/Function1;", "Landroidx/compose/material3/TextFieldLabelScope;", "", "Landroidx/compose/runtime/Composable;", "Lkotlin/ExtensionFunctionType;", "placeholder", "Lkotlin/Function0;", "leadingIcon", "trailingIcon", "prefix", "suffix", "supportingText", "isError", "colors", "Landroidx/compose/material3/TextFieldColors;", "contentPadding", "Landroidx/compose/foundation/layout/PaddingValues;", "container", "(Landroidx/compose/foundation/text/input/TextFieldState;ZLandroidx/compose/foundation/text/input/TextFieldLineLimits;Landroidx/compose/foundation/text/input/OutputTransformation;Landroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldLabelPosition;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;ZLandroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)Landroidx/compose/foundation/text/input/TextFieldDecorator;", TextFieldImplKt.ContainerId, "modifier", "Landroidx/compose/ui/Modifier;", "focusedIndicatorLineThickness", "unfocusedIndicatorLineThickness", "Container-4EFweAY", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/ui/Modifier;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FFLandroidx/compose/runtime/Composer;II)V", "indicatorLine", "textFieldShape", "indicatorLine-AWlRVLg", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;FF)Landroidx/compose/ui/Modifier;", "DecorationBox", Values.VECTOR_MAP_VECTORS_KEY, "", "innerTextField", "singleLine", "visualTransformation", "Landroidx/compose/ui/text/input/VisualTransformation;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function2;ZZLandroidx/compose/ui/text/input/VisualTransformation;Landroidx/compose/foundation/interaction/InteractionSource;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/layout/PaddingValues;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/Composer;III)V", "contentPaddingWithLabel", "start", "end", "top", "bottom", "contentPaddingWithLabel-a9UjIt4", "(FFFF)Landroidx/compose/foundation/layout/PaddingValues;", "contentPaddingWithoutLabel", "contentPaddingWithoutLabel-a9UjIt4", "supportingTextPadding", "supportingTextPadding-a9UjIt4$material3", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "Landroidx/compose/ui/graphics/Color;", "unfocusedTextColor", "disabledTextColor", "errorTextColor", "focusedContainerColor", "unfocusedContainerColor", "disabledContainerColor", "errorContainerColor", "cursorColor", "errorCursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedIndicatorColor", "unfocusedIndicatorColor", "disabledIndicatorColor", "errorIndicatorColor", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "errorLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "errorTrailingIconColor", "focusedLabelColor", "unfocusedLabelColor", "disabledLabelColor", "errorLabelColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "disabledPlaceholderColor", "errorPlaceholderColor", "focusedSupportingTextColor", "unfocusedSupportingTextColor", "disabledSupportingTextColor", "errorSupportingTextColor", "focusedPrefixColor", "unfocusedPrefixColor", "disabledPrefixColor", "errorPrefixColor", "focusedSuffixColor", "unfocusedSuffixColor", "disabledSuffixColor", "errorSuffixColor", "colors-0hiis_0", "(JJJJJJJJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJJLandroidx/compose/runtime/Composer;IIIIIII)Landroidx/compose/material3/TextFieldColors;", "defaultTextFieldColors", "Landroidx/compose/material3/ColorScheme;", "localTextSelectionColors", "defaultTextFieldColors$material3", "indicatorLine-gv0btCI", "(Landroidx/compose/ui/Modifier;ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;FF)Landroidx/compose/ui/Modifier;", "ContainerBox", "(ZZLandroidx/compose/foundation/interaction/InteractionSource;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/ui/graphics/Shape;Landroidx/compose/runtime/Composer;II)V", "outlinedShape", "getOutlinedShape$annotations", "getOutlinedShape", "filledShape", "getFilledShape$annotations", "getFilledShape", "UnfocusedBorderThickness", "getUnfocusedBorderThickness-D9Ej5fM$annotations", "getUnfocusedBorderThickness-D9Ej5fM", "FocusedBorderThickness", "getFocusedBorderThickness-D9Ej5fM$annotations", "getFocusedBorderThickness-D9Ej5fM", "textFieldWithLabelPadding", "textFieldWithLabelPadding-a9UjIt4", "textFieldWithoutLabelPadding", "textFieldWithoutLabelPadding-a9UjIt4", "outlinedTextFieldPadding", "outlinedTextFieldPadding-a9UjIt4", "material3"}, k = 1, mv = {2, 0, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TextFieldDefaults {
    public static final int $stable = 0;
    private static final float FocusedBorderThickness;
    private static final float FocusedIndicatorThickness;
    public static final TextFieldDefaults INSTANCE = new TextFieldDefaults();
    private static final float MinHeight = Dp.m8124constructorimpl(56.0f);
    private static final float MinWidth = Dp.m8124constructorimpl(280.0f);
    private static final float UnfocusedBorderThickness;
    private static final float UnfocusedIndicatorThickness;

    static final Unit ContainerBox$lambda$7(TextFieldDefaults textFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, int i, int i2, Composer composer, int i3) {
        textFieldDefaults.ContainerBox(z, z2, interactionSource, textFieldColors, shape, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit Container_4EFweAY$lambda$0(TextFieldDefaults textFieldDefaults, boolean z, boolean z2, InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f, float f2, int i, int i2, Composer composer, int i3) {
        textFieldDefaults.m3135Container4EFweAY(z, z2, interactionSource, modifier, textFieldColors, shape, f, f2, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit DecorationBox$lambda$3(TextFieldDefaults textFieldDefaults, String str, Function2 function2, boolean z, boolean z2, VisualTransformation visualTransformation, InteractionSource interactionSource, boolean z3, Function2 function3, Function2 function4, Function2 function5, Function2 function6, Function2 function7, Function2 function8, Function2 function9, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2 function10, int i, int i2, int i3, Composer composer, int i4) {
        textFieldDefaults.DecorationBox(str, function2, z, z2, visualTransformation, interactionSource, z3, function3, function4, function5, function6, function7, function8, function9, shape, textFieldColors, paddingValues, function10, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), RecomposeScopeImplKt.updateChangedFlags(i2), i3);
        return Unit.INSTANCE;
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.shape`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.shape", imports = {}))
    public static /* synthetic */ void getFilledShape$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Split into `TextFieldDefaults.FocusedIndicatorThickness` and `OutlinedTextFieldDefaults.FocusedBorderThickness`. Please update as appropriate.", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.FocusedIndicatorThickness", imports = {}))
    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m3127getFocusedBorderThicknessD9Ej5fM$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `OutlinedTextFieldDefaults.shape`", replaceWith = @ReplaceWith(expression = "OutlinedTextFieldDefaults.shape", imports = {"androidx.compose.material.OutlinedTextFieldDefaults"}))
    public static /* synthetic */ void getOutlinedShape$annotations() {
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Split into `TextFieldDefaults.UnfocusedIndicatorThickness` and `OutlinedTextFieldDefaults.UnfocusedBorderThickness`. Please update as appropriate.", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.UnfocusedIndicatorThickness", imports = {}))
    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM$annotations, reason: not valid java name */
    public static /* synthetic */ void m3128getUnfocusedBorderThicknessD9Ej5fM$annotations() {
    }

    private TextFieldDefaults() {
    }

    public final Shape getShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -1941327459, "C(<get-shape>)68@3251L5:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-1941327459, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-shape> (TextFieldDefaults.kt:68)");
        }
        Shape value = ShapesKt.getValue(FilledTextFieldTokens.INSTANCE.getContainerShape(), composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return value;
    }

    /* JADX INFO: renamed from: getMinHeight-D9Ej5fM, reason: not valid java name */
    public final float m3141getMinHeightD9Ej5fM() {
        return MinHeight;
    }

    /* JADX INFO: renamed from: getMinWidth-D9Ej5fM, reason: not valid java name */
    public final float m3142getMinWidthD9Ej5fM() {
        return MinWidth;
    }

    /* JADX INFO: renamed from: getUnfocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m3144getUnfocusedIndicatorThicknessD9Ej5fM() {
        return UnfocusedIndicatorThickness;
    }

    /* JADX INFO: renamed from: getFocusedIndicatorThickness-D9Ej5fM, reason: not valid java name */
    public final float m3140getFocusedIndicatorThicknessD9Ej5fM() {
        return FocusedIndicatorThickness;
    }

    /* JADX INFO: renamed from: androidx.compose.material3.TextFieldDefaults$decorator$2, reason: invalid class name */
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
            Composer composerStartRestartGroup = composer.startRestartGroup(-94654579);
            ComposerKt.sourceInformation(composerStartRestartGroup, "C(Decoration)N(innerTextField)191@10152L718:TextFieldDefaults.kt#uh7d8r");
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
                    ComposerKt.traceEventStart(-94654579, i2, -1, "androidx.compose.material3.TextFieldDefaults.decorator.<no name provided>.Decoration (TextFieldDefaults.kt:179)");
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
                TextFieldImplKt.CommonDecorationBox(TextFieldType.Filled, charSequenceAsCharSequence, function2, this.$labelPosition, this.$label, this.$placeholder, this.$leadingIcon, this.$trailingIcon, this.$prefix, this.$suffix, this.$supportingText, Intrinsics.areEqual(this.$lineLimits, TextFieldLineLimits.SingleLine.INSTANCE), this.$enabled, this.$isError, this.$interactionSource, this.$contentPadding, this.$colors, this.$container, composer2, ((i2 << 6) & 896) | 6, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
            ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$decorator$2$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.AnonymousClass2.Decoration$lambda$2(this.f$0, function2, i, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
    }

    public final TextFieldDecorator decorator(TextFieldState textFieldState, boolean z, TextFieldLineLimits textFieldLineLimits, OutputTransformation outputTransformation, InteractionSource interactionSource, TextFieldLabelPosition textFieldLabelPosition, Function3<? super TextFieldLabelScope, ? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function2, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, boolean z2, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function9, Composer composer, int i, int i2, int i3) {
        TextFieldDefaults textFieldDefaults;
        final TextFieldColors textFieldColorsColors;
        PaddingValues paddingValues2;
        final boolean z3;
        final InteractionSource interactionSource2;
        Function2<? super Composer, ? super Integer, Unit> function2RememberComposableLambda;
        PaddingValues paddingValuesM3126contentPaddingWithoutLabela9UjIt4$default;
        ComposerKt.sourceInformationMarkerStart(composer, 320881373, "C(decorator)N(state,enabled,lineLimits,outputTransformation,interactionSource,labelPosition,label,placeholder,leadingIcon,trailingIcon,prefix,suffix,supportingText,isError,colors,contentPadding,container)160@8861L8,167@9160L391:TextFieldDefaults.kt#uh7d8r");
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
            textFieldDefaults = this;
            textFieldColorsColors = textFieldDefaults.colors(composer, (i2 >> 21) & 14);
        } else {
            textFieldDefaults = this;
            textFieldColorsColors = textFieldColors;
        }
        if ((32768 & i3) != 0) {
            if (function10 == null || (attached instanceof TextFieldLabelPosition.Above)) {
                paddingValuesM3126contentPaddingWithoutLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            } else {
                paddingValuesM3126contentPaddingWithoutLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(textFieldDefaults, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
            }
            paddingValues2 = paddingValuesM3126contentPaddingWithoutLabela9UjIt4$default;
        } else {
            paddingValues2 = paddingValues;
        }
        if ((i3 & 65536) != 0) {
            z3 = z;
            interactionSource2 = interactionSource;
            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(245572296, true, new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.decorator.1
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                    invoke(composer2, num.intValue());
                    return Unit.INSTANCE;
                }

                public final void invoke(Composer composer2, int i4) {
                    ComposerKt.sourceInformation(composer2, "C173@9367L5,168@9174L367:TextFieldDefaults.kt#uh7d8r");
                    if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                        composer2.skipToGroupEnd();
                        return;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(245572296, i4, -1, "androidx.compose.material3.TextFieldDefaults.decorator.<anonymous> (TextFieldDefaults.kt:168)");
                    }
                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z3, z4, interactionSource2, null, textFieldColorsColors, TextFieldDefaults.INSTANCE.getShape(composer2, 6), TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer2, 114819072, 8);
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
            ComposerKt.traceEventStart(320881373, i, i2, "androidx.compose.material3.TextFieldDefaults.decorator (TextFieldDefaults.kt:178)");
        }
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(outputTransformation, textFieldState, textFieldLineLimits, attached, function10, function11, function12, function13, function14, function15, function16, z3, z4, interactionSource2, paddingValues2, textFieldColorsColors, function2RememberComposableLambda);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return anonymousClass2;
    }

    /* JADX WARN: Code duplicated, block: B:100:0x010c  */
    /* JADX WARN: Code duplicated, block: B:101:0x010e  */
    /* JADX WARN: Code duplicated, block: B:104:0x0117  */
    /* JADX WARN: Code duplicated, block: B:122:0x015b A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:123:0x015d  */
    /* JADX WARN: Code duplicated, block: B:126:0x0166  */
    /* JADX WARN: Code duplicated, block: B:127:0x0171  */
    /* JADX WARN: Code duplicated, block: B:130:0x0177  */
    /* JADX WARN: Code duplicated, block: B:131:0x0180  */
    /* JADX WARN: Code duplicated, block: B:134:0x0185  */
    /* JADX WARN: Code duplicated, block: B:135:0x018a  */
    /* JADX WARN: Code duplicated, block: B:138:0x018f  */
    /* JADX WARN: Code duplicated, block: B:139:0x019d  */
    /* JADX WARN: Code duplicated, block: B:142:0x01af  */
    /* JADX WARN: Code duplicated, block: B:145:0x020d  */
    /* JADX WARN: Code duplicated, block: B:147:0x0218  */
    /* JADX WARN: Code duplicated, block: B:150:0x022a  */
    /* JADX WARN: Code duplicated, block: B:152:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:46:0x007f  */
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
    public final void m3135Container4EFweAY(final boolean z, final boolean z2, final InteractionSource interactionSource, Modifier modifier, TextFieldColors textFieldColors, Shape shape, float f, float f2, Composer composer, final int i, final int i2) {
        int i3;
        Modifier modifier2;
        Shape shape2;
        float f3;
        float f4;
        int i4;
        boolean z3;
        final TextFieldColors textFieldColors2;
        final Modifier modifier3;
        Composer composer2;
        final Shape shape3;
        final float f5;
        final float f6;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        TextFieldColors textFieldColorsColors;
        Shape shape4;
        float f7;
        TextFieldColors textFieldColors3;
        Modifier modifier4;
        float f8;
        int i5;
        float f9;
        Composer composerStartRestartGroup = composer.startRestartGroup(-818661242);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(Container)N(enabled,isError,interactionSource,modifier,colors,shape,focusedIndicatorLineThickness:c#ui.unit.Dp,unfocusedIndicatorLineThickness:c#ui.unit.Dp)242@12387L25,247@12703L7,245@12536L189,249@12734L540:TextFieldDefaults.kt#uh7d8r");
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
            if ((i & 24576) != 0) {
                i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(textFieldColors)) ? 8192 : 16384;
            }
            if ((196608 & i) == 0) {
                if ((i2 & 32) == 0) {
                    shape2 = shape;
                    int i7 = composerStartRestartGroup.changed(shape2) ? 131072 : 65536;
                    i3 |= i7;
                } else {
                    shape2 = shape;
                }
                i3 |= i7;
            } else {
                shape2 = shape;
            }
            if ((1572864 & i) == 0) {
                if ((i2 & 64) == 0) {
                    f3 = f;
                    int i8 = composerStartRestartGroup.changed(f3) ? 1048576 : 524288;
                    i3 |= i8;
                } else {
                    f3 = f;
                }
                i3 |= i8;
            } else {
                f3 = f;
            }
            if ((12582912 & i) == 0) {
                if ((i2 & 128) == 0) {
                    f4 = f2;
                    int i9 = composerStartRestartGroup.changed(f4) ? 8388608 : 4194304;
                    i3 |= i9;
                } else {
                    f4 = f2;
                }
                i3 |= i9;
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
                ComposerKt.sourceInformation(composerStartRestartGroup, "237@12135L8,238@12186L5");
                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                    if (i6 != 0) {
                        modifier2 = Modifier.INSTANCE;
                    }
                    if ((i2 & 16) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                        i3 &= -57345;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i2 & 32) != 0) {
                        shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i3 &= -458753;
                    } else {
                        shape4 = shape2;
                    }
                    if ((i2 & 64) != 0) {
                        f7 = FocusedIndicatorThickness;
                        i3 &= -3670017;
                    } else {
                        f7 = f3;
                    }
                    if ((i2 & 128) != 0) {
                        int i10 = i3 & (-29360129);
                        textFieldColors3 = textFieldColorsColors;
                        modifier4 = modifier2;
                        f8 = f7;
                        i5 = i10;
                        f9 = UnfocusedIndicatorThickness;
                    } else {
                        int i11 = i3;
                        textFieldColors3 = textFieldColorsColors;
                        modifier4 = modifier2;
                        f8 = f7;
                        i5 = i11;
                        f9 = f4;
                    }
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
                    modifier4 = modifier2;
                    shape4 = shape2;
                    f8 = f3;
                    f9 = f4;
                    i5 = i3;
                    textFieldColors3 = textFieldColors;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(-818661242, i5, -1, "androidx.compose.material3.TextFieldDefaults.Container (TextFieldDefaults.kt:241)");
                }
                final State<Color> stateM155animateColorAsStateeuL9pac = SingleValueAnimationKt.m155animateColorAsStateeuL9pac(textFieldColors3.m3071containerColorXeAY9LY$material3(z, z2, FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, (i5 >> 6) & 14).getValue().booleanValue()), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6), null, null, composerStartRestartGroup, 0, 12);
                Modifier modifierTextFieldBackground = TextFieldImplKt.textFieldBackground(modifier4, new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM155animateColorAsStateeuL9pac) { // from class: androidx.compose.material3.TextFieldDefaults$Container$1
                    @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                    public Object get() {
                        return ((State) this.receiver).getValue();
                    }
                }), shape4);
                Modifier modifier5 = modifier4;
                TextFieldColors textFieldColors4 = textFieldColors3;
                Shape shape5 = shape4;
                float f10 = f8;
                float f11 = f9;
                BoxKt.Box(m3145indicatorLineAWlRVLg(modifierTextFieldBackground, z, z2, interactionSource, textFieldColors4, shape5, f10, f11), composerStartRestartGroup, 0);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                composer2 = composerStartRestartGroup;
                f6 = f11;
                f5 = f10;
                shape3 = shape5;
                textFieldColors2 = textFieldColors4;
                modifier3 = modifier5;
            } else {
                composerStartRestartGroup.skipToGroupEnd();
                textFieldColors2 = textFieldColors;
                modifier3 = modifier2;
                composer2 = composerStartRestartGroup;
                shape3 = shape2;
                f5 = f3;
                f6 = f4;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.Container_4EFweAY$lambda$0(this.f$0, z, z2, interactionSource, modifier3, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i3 |= 3072;
        modifier2 = modifier;
        if ((i & 24576) != 0) {
            i3 |= ((i2 & 16) == 0 || !composerStartRestartGroup.changed(textFieldColors)) ? 8192 : 16384;
        }
        if ((196608 & i) == 0) {
            if ((i2 & 32) == 0) {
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
        if ((1572864 & i) == 0) {
            if ((i2 & 64) == 0) {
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
        if ((12582912 & i) == 0) {
            if ((i2 & 128) == 0) {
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
            ComposerKt.sourceInformation(composerStartRestartGroup, "237@12135L8,238@12186L5");
            if ((i & 1) != 0) {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i2 & 32) != 0) {
                    shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    shape4 = shape2;
                }
                if ((i2 & 64) != 0) {
                    f7 = FocusedIndicatorThickness;
                    i3 &= -3670017;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    int i12 = i3 & (-29360129);
                    textFieldColors3 = textFieldColorsColors;
                    modifier4 = modifier2;
                    f8 = f7;
                    i5 = i12;
                    f9 = UnfocusedIndicatorThickness;
                } else {
                    int i13 = i3;
                    textFieldColors3 = textFieldColorsColors;
                    modifier4 = modifier2;
                    f8 = f7;
                    i5 = i13;
                    f9 = f4;
                }
            } else {
                if (i6 != 0) {
                    modifier2 = Modifier.INSTANCE;
                }
                if ((i2 & 16) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i3 >> 24) & 14);
                    i3 &= -57345;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i2 & 32) != 0) {
                    shape4 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i3 &= -458753;
                } else {
                    shape4 = shape2;
                }
                if ((i2 & 64) != 0) {
                    f7 = FocusedIndicatorThickness;
                    i3 &= -3670017;
                } else {
                    f7 = f3;
                }
                if ((i2 & 128) != 0) {
                    int i14 = i3 & (-29360129);
                    textFieldColors3 = textFieldColorsColors;
                    modifier4 = modifier2;
                    f8 = f7;
                    i5 = i14;
                    f9 = UnfocusedIndicatorThickness;
                } else {
                    int i15 = i3;
                    textFieldColors3 = textFieldColorsColors;
                    modifier4 = modifier2;
                    f8 = f7;
                    i5 = i15;
                    f9 = f4;
                }
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-818661242, i5, -1, "androidx.compose.material3.TextFieldDefaults.Container (TextFieldDefaults.kt:241)");
            }
            final Object stateM155animateColorAsStateeuL9pac2 = SingleValueAnimationKt.m155animateColorAsStateeuL9pac(textFieldColors3.m3071containerColorXeAY9LY$material3(z, z2, FocusInteractionKt.collectIsFocusedAsState(interactionSource, composerStartRestartGroup, (i5 >> 6) & 14).getValue().booleanValue()), MotionSchemeKt.value(MotionSchemeKeyTokens.FastEffects, composerStartRestartGroup, 6), null, null, composerStartRestartGroup, 0, 12);
            Modifier modifierTextFieldBackground2 = TextFieldImplKt.textFieldBackground(modifier4, new TextFieldDefaults$sam$androidx_compose_ui_graphics_ColorProducer$0(new PropertyReference0Impl(stateM155animateColorAsStateeuL9pac2) { // from class: androidx.compose.material3.TextFieldDefaults$Container$1
                @Override // kotlin.jvm.internal.PropertyReference0Impl, kotlin.reflect.KProperty0
                public Object get() {
                    return ((State) this.receiver).getValue();
                }
            }), shape4);
            Modifier modifier6 = modifier4;
            TextFieldColors textFieldColors5 = textFieldColors3;
            Shape shape6 = shape4;
            float f12 = f8;
            float f13 = f9;
            BoxKt.Box(m3145indicatorLineAWlRVLg(modifierTextFieldBackground2, z, z2, interactionSource, textFieldColors5, shape6, f12, f13), composerStartRestartGroup, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            composer2 = composerStartRestartGroup;
            f6 = f13;
            f5 = f12;
            shape3 = shape6;
            textFieldColors2 = textFieldColors5;
            modifier3 = modifier6;
        } else {
            composerStartRestartGroup.skipToGroupEnd();
            textFieldColors2 = textFieldColors;
            modifier3 = modifier2;
            composer2 = composerStartRestartGroup;
            shape3 = shape2;
            f5 = f3;
            f6 = f4;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldDefaults.Container_4EFweAY$lambda$0(this.f$0, z, z2, interactionSource, modifier3, textFieldColors2, shape3, f5, f6, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: indicatorLine-AWlRVLg$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3129indicatorLineAWlRVLg$default(TextFieldDefaults textFieldDefaults, Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2, int i, Object obj) {
        if ((i & 8) != 0) {
            textFieldColors = null;
        }
        if ((i & 16) != 0) {
            shape = null;
        }
        if ((i & 32) != 0) {
            f = FocusedIndicatorThickness;
        }
        if ((i & 64) != 0) {
            f2 = UnfocusedIndicatorThickness;
        }
        return textFieldDefaults.m3145indicatorLineAWlRVLg(modifier, z, z2, interactionSource, textFieldColors, shape, f, f2);
    }

    /* JADX INFO: renamed from: indicatorLine-AWlRVLg, reason: not valid java name */
    public final Modifier m3145indicatorLineAWlRVLg(Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, Shape shape, float f, float f2) {
        return modifier.then(new IndicatorLineElement(z, z2, interactionSource, textFieldColors, shape, f, f2, null));
    }

    /* JADX WARN: Code duplicated, block: B:100:0x0126  */
    /* JADX WARN: Code duplicated, block: B:102:0x012a  */
    /* JADX WARN: Code duplicated, block: B:104:0x0134  */
    /* JADX WARN: Code duplicated, block: B:105:0x0137  */
    /* JADX WARN: Code duplicated, block: B:110:0x0144  */
    /* JADX WARN: Code duplicated, block: B:111:0x014d  */
    /* JADX WARN: Code duplicated, block: B:113:0x0151  */
    /* JADX WARN: Code duplicated, block: B:115:0x015b  */
    /* JADX WARN: Code duplicated, block: B:116:0x015e  */
    /* JADX WARN: Code duplicated, block: B:118:0x0163  */
    /* JADX WARN: Code duplicated, block: B:121:0x016d  */
    /* JADX WARN: Code duplicated, block: B:122:0x0172  */
    /* JADX WARN: Code duplicated, block: B:124:0x0176  */
    /* JADX WARN: Code duplicated, block: B:126:0x0180  */
    /* JADX WARN: Code duplicated, block: B:127:0x0183  */
    /* JADX WARN: Code duplicated, block: B:129:0x0188  */
    /* JADX WARN: Code duplicated, block: B:132:0x0194  */
    /* JADX WARN: Code duplicated, block: B:133:0x0197  */
    /* JADX WARN: Code duplicated, block: B:135:0x019d  */
    /* JADX WARN: Code duplicated, block: B:137:0x01a5  */
    /* JADX WARN: Code duplicated, block: B:138:0x01a8  */
    /* JADX WARN: Code duplicated, block: B:140:0x01af  */
    /* JADX WARN: Code duplicated, block: B:143:0x01b9  */
    /* JADX WARN: Code duplicated, block: B:144:0x01c0  */
    /* JADX WARN: Code duplicated, block: B:146:0x01c6  */
    /* JADX WARN: Code duplicated, block: B:149:0x01cf  */
    /* JADX WARN: Code duplicated, block: B:151:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:154:0x01dc  */
    /* JADX WARN: Code duplicated, block: B:156:0x01e0  */
    /* JADX WARN: Code duplicated, block: B:159:0x01eb A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:162:0x01f2  */
    /* JADX WARN: Code duplicated, block: B:165:0x01f8  */
    /* JADX WARN: Code duplicated, block: B:167:0x0201  */
    /* JADX WARN: Code duplicated, block: B:170:0x020a  */
    /* JADX WARN: Code duplicated, block: B:172:0x020f  */
    /* JADX WARN: Code duplicated, block: B:175:0x0217  */
    /* JADX WARN: Code duplicated, block: B:177:0x021d  */
    /* JADX WARN: Code duplicated, block: B:180:0x0226  */
    /* JADX WARN: Code duplicated, block: B:182:0x022b  */
    /* JADX WARN: Code duplicated, block: B:185:0x0233  */
    /* JADX WARN: Code duplicated, block: B:186:0x0238  */
    /* JADX WARN: Code duplicated, block: B:188:0x023e  */
    /* JADX WARN: Code duplicated, block: B:190:0x0244  */
    /* JADX WARN: Code duplicated, block: B:191:0x0247  */
    /* JADX WARN: Code duplicated, block: B:195:0x0251  */
    /* JADX WARN: Code duplicated, block: B:196:0x0254  */
    /* JADX WARN: Code duplicated, block: B:198:0x0258  */
    /* JADX WARN: Code duplicated, block: B:200:0x025e  */
    /* JADX WARN: Code duplicated, block: B:201:0x0261  */
    /* JADX WARN: Code duplicated, block: B:205:0x0273  */
    /* JADX WARN: Code duplicated, block: B:209:0x0281  */
    /* JADX WARN: Code duplicated, block: B:212:0x028a  */
    /* JADX WARN: Code duplicated, block: B:214:0x0297  */
    /* JADX WARN: Code duplicated, block: B:227:0x02da A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:228:0x02dc  */
    /* JADX WARN: Code duplicated, block: B:230:0x02e0  */
    /* JADX WARN: Code duplicated, block: B:232:0x02e3  */
    /* JADX WARN: Code duplicated, block: B:233:0x02e5  */
    /* JADX WARN: Code duplicated, block: B:235:0x02e9  */
    /* JADX WARN: Code duplicated, block: B:236:0x02eb  */
    /* JADX WARN: Code duplicated, block: B:238:0x02ef  */
    /* JADX WARN: Code duplicated, block: B:239:0x02f2  */
    /* JADX WARN: Code duplicated, block: B:241:0x02f6  */
    /* JADX WARN: Code duplicated, block: B:242:0x02f9  */
    /* JADX WARN: Code duplicated, block: B:244:0x02fd  */
    /* JADX WARN: Code duplicated, block: B:245:0x0300  */
    /* JADX WARN: Code duplicated, block: B:247:0x0304  */
    /* JADX WARN: Code duplicated, block: B:248:0x0307  */
    /* JADX WARN: Code duplicated, block: B:251:0x030d  */
    /* JADX WARN: Code duplicated, block: B:252:0x0319  */
    /* JADX WARN: Code duplicated, block: B:255:0x0322  */
    /* JADX WARN: Code duplicated, block: B:256:0x0332  */
    /* JADX WARN: Code duplicated, block: B:259:0x033a A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:260:0x033c  */
    /* JADX WARN: Code duplicated, block: B:261:0x035b  */
    /* JADX WARN: Code duplicated, block: B:263:0x037f  */
    /* JADX WARN: Code duplicated, block: B:265:0x0383  */
    /* JADX WARN: Code duplicated, block: B:266:0x03b7  */
    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:270:0x03da  */
    /* JADX WARN: Code duplicated, block: B:271:0x03e5  */
    /* JADX WARN: Code duplicated, block: B:274:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:275:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:278:0x0402  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:281:0x040c  */
    /* JADX WARN: Code duplicated, block: B:285:0x0419  */
    /* JADX WARN: Code duplicated, block: B:288:0x0455  */
    /* JADX WARN: Code duplicated, block: B:289:0x0465  */
    /* JADX WARN: Code duplicated, block: B:292:0x04f9  */
    /* JADX WARN: Code duplicated, block: B:294:0x0511  */
    /* JADX WARN: Code duplicated, block: B:297:0x0532  */
    /* JADX WARN: Code duplicated, block: B:299:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0072  */
    /* JADX WARN: Code duplicated, block: B:38:0x0075  */
    /* JADX WARN: Code duplicated, block: B:40:0x0079  */
    /* JADX WARN: Code duplicated, block: B:42:0x0081  */
    /* JADX WARN: Code duplicated, block: B:43:0x0084  */
    /* JADX WARN: Code duplicated, block: B:48:0x008f  */
    /* JADX WARN: Code duplicated, block: B:49:0x0092  */
    /* JADX WARN: Code duplicated, block: B:51:0x0096  */
    /* JADX WARN: Code duplicated, block: B:53:0x009c  */
    /* JADX WARN: Code duplicated, block: B:54:0x009f  */
    /* JADX WARN: Code duplicated, block: B:58:0x00aa  */
    /* JADX WARN: Code duplicated, block: B:59:0x00ad  */
    /* JADX WARN: Code duplicated, block: B:61:0x00b1  */
    /* JADX WARN: Code duplicated, block: B:63:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:64:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:69:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:70:0x00ce  */
    /* JADX WARN: Code duplicated, block: B:72:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:74:0x00da  */
    /* JADX WARN: Code duplicated, block: B:75:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:79:0x00e7  */
    /* JADX WARN: Code duplicated, block: B:80:0x00ec  */
    /* JADX WARN: Code duplicated, block: B:82:0x00f2  */
    /* JADX WARN: Code duplicated, block: B:84:0x00f8  */
    /* JADX WARN: Code duplicated, block: B:85:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:89:0x0105  */
    /* JADX WARN: Code duplicated, block: B:90:0x010a  */
    /* JADX WARN: Code duplicated, block: B:92:0x0110  */
    /* JADX WARN: Code duplicated, block: B:94:0x0116  */
    /* JADX WARN: Code duplicated, block: B:95:0x0119  */
    /* JADX WARN: Code duplicated, block: B:99:0x0123  */
    public final void DecorationBox(final String str, final Function2<? super Composer, ? super Integer, Unit> function2, final boolean z, final boolean z2, final VisualTransformation visualTransformation, final InteractionSource interactionSource, boolean z3, Function2<? super Composer, ? super Integer, Unit> function3, Function2<? super Composer, ? super Integer, Unit> function4, Function2<? super Composer, ? super Integer, Unit> function5, Function2<? super Composer, ? super Integer, Unit> function6, Function2<? super Composer, ? super Integer, Unit> function7, Function2<? super Composer, ? super Integer, Unit> function8, Function2<? super Composer, ? super Integer, Unit> function9, Shape shape, TextFieldColors textFieldColors, PaddingValues paddingValues, Function2<? super Composer, ? super Integer, Unit> function10, Composer composer, final int i, final int i2, final int i3) {
        int i4;
        Function2<? super Composer, ? super Integer, Unit> function11;
        boolean z4;
        int i5;
        boolean z5;
        int i6;
        int i7;
        InteractionSource interactionSource2;
        int i8;
        int i9;
        boolean z6;
        int i10;
        int i11;
        Function2<? super Composer, ? super Integer, Unit> function12;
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
        int i31;
        boolean z7;
        Composer composer2;
        final Function2<? super Composer, ? super Integer, Unit> function13;
        final Function2<? super Composer, ? super Integer, Unit> function14;
        final Function2<? super Composer, ? super Integer, Unit> function15;
        final Function2<? super Composer, ? super Integer, Unit> function16;
        final Shape shape2;
        final TextFieldColors textFieldColors2;
        final PaddingValues paddingValues2;
        final Function2<? super Composer, ? super Integer, Unit> function17;
        final Function2<? super Composer, ? super Integer, Unit> function18;
        final boolean z8;
        final Function2<? super Composer, ? super Integer, Unit> function19;
        final Function2<? super Composer, ? super Integer, Unit> function20;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function21;
        Function2<? super Composer, ? super Integer, Unit> function22;
        Function2<? super Composer, ? super Integer, Unit> function23;
        Function2<? super Composer, ? super Integer, Unit> function24;
        Function2<? super Composer, ? super Integer, Unit> function25;
        Function2<? super Composer, ? super Integer, Unit> function26;
        Shape shape3;
        TextFieldColors textFieldColorsColors;
        PaddingValues paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
        Shape shape4;
        TextFieldColors textFieldColors3;
        Function2<? super Composer, ? super Integer, Unit> function27;
        PaddingValues paddingValues3;
        Function2<? super Composer, ? super Integer, Unit> function2RememberComposableLambda;
        final Function2<? super Composer, ? super Integer, Unit> function28;
        Shape shape5;
        Function2<? super Composer, ? super Integer, Unit> function29;
        Function2<? super Composer, ? super Integer, Unit> function30;
        Function2<? super Composer, ? super Integer, Unit> function31;
        boolean z9;
        boolean z10;
        Object objRememberedValue;
        ComposableLambda composableLambda;
        int i32;
        int i33;
        Composer composerStartRestartGroup = composer.startRestartGroup(1806980801);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(DecorationBox)N(value,innerTextField,enabled,singleLine,visualTransformation,interactionSource,isError,label,placeholder,leadingIcon,trailingIcon,prefix,suffix,supportingText,shape,colors,contentPadding,container)403@21131L129,409@21314L749:TextFieldDefaults.kt#uh7d8r");
        if ((i3 & 1) != 0) {
            i4 = i | 6;
        } else if ((i & 6) == 0) {
            i4 = (composerStartRestartGroup.changed(str) ? 4 : 2) | i;
        } else {
            i4 = i;
        }
        if ((i3 & 2) == 0) {
            if ((i & 48) == 0) {
                function11 = function2;
                i4 |= composerStartRestartGroup.changedInstance(function11) ? 32 : 16;
            }
            if ((i3 & 4) != 0) {
                if ((i & 384) == 0) {
                    z4 = z;
                    if (composerStartRestartGroup.changed(z4)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i4 |= i5;
                }
                if ((i3 & 8) != 0) {
                    if ((i & 3072) == 0) {
                        z5 = z2;
                        if (composerStartRestartGroup.changed(z5)) {
                            i6 = 2048;
                        } else {
                            i6 = 1024;
                        }
                        i4 |= i6;
                    }
                    if ((i3 & 16) != 0) {
                        i4 |= 24576;
                    } else if ((i & 24576) == 0) {
                        if (composerStartRestartGroup.changed(visualTransformation)) {
                            i7 = 16384;
                        } else {
                            i7 = 8192;
                        }
                        i4 |= i7;
                    }
                    if ((i3 & 32) != 0) {
                        if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                            interactionSource2 = interactionSource;
                            if (composerStartRestartGroup.changed(interactionSource2)) {
                                i8 = 131072;
                            } else {
                                i8 = 65536;
                            }
                            i4 |= i8;
                        }
                        i9 = i3 & 64;
                        if (i9 != 0) {
                            i4 |= 1572864;
                            z6 = z3;
                        } else {
                            z6 = z3;
                            if ((i & 1572864) == 0) {
                                if (composerStartRestartGroup.changed(z6)) {
                                    i10 = 1048576;
                                } else {
                                    i10 = 524288;
                                }
                                i4 |= i10;
                            }
                        }
                        i11 = i3 & 128;
                        if (i11 != 0) {
                            i4 |= 12582912;
                            function12 = function3;
                        } else {
                            function12 = function3;
                            if ((i & 12582912) == 0) {
                                if (composerStartRestartGroup.changedInstance(function12)) {
                                    i12 = 8388608;
                                } else {
                                    i12 = 4194304;
                                }
                                i4 |= i12;
                            }
                        }
                        i13 = i3 & 256;
                        if (i13 != 0) {
                            i4 |= 100663296;
                        } else if ((i & 100663296) == 0) {
                            if (composerStartRestartGroup.changedInstance(function4)) {
                                i14 = 67108864;
                            } else {
                                i14 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i4 |= i14;
                        }
                        i15 = i3 & 512;
                        if (i15 != 0) {
                            if ((i & 805306368) == 0) {
                                if (composerStartRestartGroup.changedInstance(function5)) {
                                    i16 = GroupFlagsKt.HasMovableContentFlag;
                                } else {
                                    i16 = GroupFlagsKt.IsMovableContentFlag;
                                }
                                i4 |= i16;
                            }
                            i17 = i3 & 1024;
                            if (i17 != 0) {
                                i18 = i2 | 6;
                            } else if ((i2 & 6) == 0) {
                                if (composerStartRestartGroup.changedInstance(function6)) {
                                    i19 = 4;
                                } else {
                                    i19 = 2;
                                }
                                i18 = i2 | i19;
                            } else {
                                i18 = i2;
                            }
                            i20 = i3 & 2048;
                            if (i20 != 0) {
                                i18 |= 48;
                            } else if ((i2 & 48) != 0) {
                                if (composerStartRestartGroup.changedInstance(function7)) {
                                    i21 = 32;
                                } else {
                                    i21 = 16;
                                }
                                i18 |= i21;
                            }
                            i22 = i18;
                            i23 = i3 & 4096;
                            if (i23 != 0) {
                                i24 = i22 | 384;
                            } else if ((i2 & 384) == 0) {
                                if (composerStartRestartGroup.changedInstance(function8)) {
                                    i25 = 256;
                                } else {
                                    i25 = 128;
                                }
                                i24 = i22 | i25;
                            } else {
                                i24 = i22;
                            }
                            i26 = i3 & 8192;
                            if (i26 != 0) {
                                i28 = i24 | 3072;
                            } else {
                                i27 = i24;
                                if ((i2 & 3072) == 0) {
                                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                                } else {
                                    i28 = i27;
                                }
                            }
                            if ((i2 & 24576) != 0) {
                                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                            }
                            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                                if ((i3 & 32768) == 0 || !composerStartRestartGroup.changed(textFieldColors)) {
                                    i33 = 65536;
                                } else {
                                    i33 = 131072;
                                }
                                i28 |= i33;
                            }
                            if ((i2 & 1572864) != 0) {
                                if ((i3 & 65536) == 0 || !composerStartRestartGroup.changed(paddingValues)) {
                                    i32 = 524288;
                                } else {
                                    i32 = 1048576;
                                }
                                i28 |= i32;
                            }
                            i29 = i3 & 131072;
                            if (i29 != 0) {
                                i28 |= 12582912;
                            } else if ((i2 & 12582912) == 0) {
                                if (composerStartRestartGroup.changedInstance(function10)) {
                                    i30 = 8388608;
                                } else {
                                    i30 = 4194304;
                                }
                                i28 |= i30;
                            }
                            if ((i3 & 262144) != 0) {
                                i28 |= 100663296;
                            } else if ((i2 & 100663296) == 0) {
                                if (composerStartRestartGroup.changed(this)) {
                                    i31 = 67108864;
                                } else {
                                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                                }
                                i28 |= i31;
                            }
                            if ((i4 & 306783379) == 306783378 || (i28 & 38347923) != 38347922) {
                                z7 = true;
                            } else {
                                z7 = false;
                            }
                            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                                composerStartRestartGroup.startDefaults();
                                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                                if ((i & 1) != 0 || composerStartRestartGroup.getDefaultsInvalid()) {
                                    if (i9 != 0) {
                                        z6 = false;
                                    }
                                    if (i11 != 0) {
                                        function12 = null;
                                    }
                                    if (i13 != 0) {
                                        function21 = null;
                                    } else {
                                        function21 = function4;
                                    }
                                    if (i15 != 0) {
                                        function22 = null;
                                    } else {
                                        function22 = function5;
                                    }
                                    if (i17 != 0) {
                                        function23 = null;
                                    } else {
                                        function23 = function6;
                                    }
                                    if (i20 != 0) {
                                        function24 = null;
                                    } else {
                                        function24 = function7;
                                    }
                                    if (i23 != 0) {
                                        function25 = null;
                                    } else {
                                        function25 = function8;
                                    }
                                    if (i26 != 0) {
                                        function26 = null;
                                    } else {
                                        function26 = function9;
                                    }
                                    if ((i3 & 16384) != 0) {
                                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                        i28 &= -57345;
                                    } else {
                                        shape3 = shape;
                                    }
                                    if ((i3 & 32768) != 0) {
                                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                        i28 &= -458753;
                                    } else {
                                        textFieldColorsColors = textFieldColors;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        if (function12 == null) {
                                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        } else {
                                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                        }
                                        i28 &= -3670017;
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                    }
                                    if (i29 != 0) {
                                        final TextFieldColors textFieldColors4 = textFieldColorsColors;
                                        final Shape shape6 = shape3;
                                        final boolean z11 = z4;
                                        final InteractionSource interactionSource3 = interactionSource2;
                                        final boolean z12 = z6;
                                        Function2<Composer, Integer, Unit> function32 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                            @Override // kotlin.jvm.functions.Function2
                                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                                invoke(composer3, num.intValue());
                                                return Unit.INSTANCE;
                                            }

                                            public final void invoke(Composer composer3, int i34) {
                                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                                if (!composer3.shouldExecute((i34 & 3) != 2, i34 & 1)) {
                                                    composer3.skipToGroupEnd();
                                                    return;
                                                }
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventStart(417908150, i34, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                                }
                                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11, z12, interactionSource3, Modifier.INSTANCE, textFieldColors4, shape6, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                                if (ComposerKt.isTraceInProgress()) {
                                                    ComposerKt.traceEventEnd();
                                                }
                                            }
                                        };
                                        shape4 = shape6;
                                        PaddingValues paddingValues4 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                        Function2<? super Composer, ? super Integer, Unit> function33 = function26;
                                        textFieldColors3 = textFieldColors4;
                                        function27 = function33;
                                        paddingValues3 = paddingValues4;
                                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function32, composerStartRestartGroup, 54);
                                    } else {
                                        shape4 = shape3;
                                        Function2<? super Composer, ? super Integer, Unit> function34 = function26;
                                        textFieldColors3 = textFieldColorsColors;
                                        function27 = function34;
                                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                        function2RememberComposableLambda = function10;
                                    }
                                    function28 = function12;
                                    shape5 = shape4;
                                    function29 = function23;
                                    function30 = function21;
                                    function31 = function22;
                                } else {
                                    composerStartRestartGroup.skipToGroupEnd();
                                    if ((i3 & 16384) != 0) {
                                        i28 &= -57345;
                                    }
                                    if ((32768 & i3) != 0) {
                                        i28 &= -458753;
                                    }
                                    if ((i3 & 65536) != 0) {
                                        i28 &= -3670017;
                                    }
                                    function31 = function5;
                                    function29 = function6;
                                    function24 = function7;
                                    function25 = function8;
                                    shape5 = shape;
                                    textFieldColors3 = textFieldColors;
                                    function2RememberComposableLambda = function10;
                                    function28 = function12;
                                    i28 = i28;
                                    function30 = function4;
                                    function27 = function9;
                                    paddingValues3 = paddingValues;
                                }
                                composerStartRestartGroup.endDefaults();
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                                }
                                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                                if ((i4 & 14) == 4) {
                                    z9 = true;
                                } else {
                                    z9 = false;
                                }
                                z10 = z9 | ((57344 & i4) == 16384);
                                objRememberedValue = composerStartRestartGroup.rememberedValue();
                                if (!z10 || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                                }
                                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                                String text = ((TransformedText) objRememberedValue).getText().getText();
                                TextFieldType textFieldType = TextFieldType.Filled;
                                TextFieldLabelPosition.Attached attached = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                                if (function28 == null) {
                                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                                    composerStartRestartGroup.endReplaceGroup();
                                    composableLambda = null;
                                } else {
                                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                    ComposableLambda composableLambdaRememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                        @Override // kotlin.jvm.functions.Function3
                                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                            invoke(textFieldLabelScope, composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i34) {
                                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i34 & 17) != 16, i34 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(1110058497, i34, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                            }
                                            function28.invoke(composer3, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    }, composerStartRestartGroup, 54);
                                    composerStartRestartGroup.endReplaceGroup();
                                    composableLambda = composableLambdaRememberComposableLambda;
                                }
                                int i34 = i4 >> 9;
                                int i35 = i28 << 21;
                                boolean z13 = z6;
                                Function2<? super Composer, ? super Integer, Unit> function35 = function24;
                                PaddingValues paddingValues5 = paddingValues3;
                                boolean z14 = z5;
                                ComposableLambda composableLambda2 = composableLambda;
                                composer2 = composerStartRestartGroup;
                                TextFieldImplKt.CommonDecorationBox(textFieldType, text, function11, attached, composableLambda2, function30, function31, function29, function35, function25, function27, z14, z, z13, interactionSource, paddingValues5, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i34) | (3670016 & i34) | (i35 & 29360128) | (i35 & 234881024) | (i35 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i34 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                                function18 = function28;
                                function13 = function30;
                                function14 = function31;
                                function19 = function29;
                                function15 = function35;
                                function16 = function25;
                                function20 = function27;
                                z8 = z13;
                                paddingValues2 = paddingValues5;
                                textFieldColors2 = textFieldColors3;
                                function17 = function2RememberComposableLambda;
                                shape2 = shape5;
                            } else {
                                composer2 = composerStartRestartGroup;
                                composer2.skipToGroupEnd();
                                function13 = function4;
                                function14 = function5;
                                function15 = function7;
                                function16 = function8;
                                shape2 = shape;
                                textFieldColors2 = textFieldColors;
                                paddingValues2 = paddingValues;
                                function17 = function10;
                                function18 = function12;
                                z8 = z6;
                                function19 = function6;
                                function20 = function9;
                            }
                            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                            if (scopeUpdateScopeEndRestartGroup != null) {
                                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                });
                            }
                        }
                        i4 |= 805306368;
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i24 = i22 | 384;
                        } else if ((i2 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i25 = 256;
                            } else {
                                i25 = 128;
                            }
                            i24 = i22 | i25;
                        } else {
                            i24 = i22;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i28 = i24 | 3072;
                        } else {
                            i27 = i24;
                            if ((i2 & 3072) == 0) {
                                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                            } else {
                                i28 = i27;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i33 = 65536;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 65536) == 0) {
                                i32 = 524288;
                            } else {
                                i32 = 524288;
                            }
                            i28 |= i32;
                        }
                        i29 = i3 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i28 |= i30;
                        }
                        if ((i3 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i31 = 67108864;
                            } else {
                                i31 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i28 |= i31;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                            if ((i & 1) != 0) {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors5 = textFieldColorsColors;
                                    final Shape shape7 = shape3;
                                    final boolean z15 = z4;
                                    final InteractionSource interactionSource4 = interactionSource2;
                                    final boolean z16 = z6;
                                    Function2<Composer, Integer, Unit> function36 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i36) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i36 & 3) != 2, i36 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i36, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z15, z16, interactionSource4, Modifier.INSTANCE, textFieldColors5, shape7, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape7;
                                    PaddingValues paddingValues6 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function37 = function26;
                                    textFieldColors3 = textFieldColors5;
                                    function27 = function37;
                                    paddingValues3 = paddingValues6;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function36, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function38 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function38;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            } else {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors6 = textFieldColorsColors;
                                    final Shape shape8 = shape3;
                                    final boolean z17 = z4;
                                    final InteractionSource interactionSource5 = interactionSource2;
                                    final boolean z18 = z6;
                                    Function2<Composer, Integer, Unit> function39 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i36) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i36 & 3) != 2, i36 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i36, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z17, z18, interactionSource5, Modifier.INSTANCE, textFieldColors6, shape8, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape8;
                                    PaddingValues paddingValues7 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function310 = function26;
                                    textFieldColors3 = textFieldColors6;
                                    function27 = function310;
                                    paddingValues3 = paddingValues7;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function39, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function311 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function311;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((57344 & i4) == 16384);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z10) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text2 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType2 = TextFieldType.Filled;
                            TextFieldLabelPosition.Attached attached2 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function28 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1353131191);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1353131190);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                ComposableLambda composableLambdaRememberComposableLambda2 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i36) {
                                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i36 & 17) != 16, i36 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1110058497, i36, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                        }
                                        function28.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda2;
                            }
                            int i36 = i4 >> 9;
                            int i37 = i28 << 21;
                            boolean z19 = z6;
                            Function2<? super Composer, ? super Integer, Unit> function312 = function24;
                            PaddingValues paddingValues8 = paddingValues3;
                            boolean z110 = z5;
                            ComposableLambda composableLambda3 = composableLambda;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(textFieldType2, text2, function11, attached2, composableLambda3, function30, function31, function29, function312, function25, function27, z110, z, z19, interactionSource, paddingValues8, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i36) | (3670016 & i36) | (i37 & 29360128) | (i37 & 234881024) | (i37 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i36 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function18 = function28;
                            function13 = function30;
                            function14 = function31;
                            function19 = function29;
                            function15 = function312;
                            function16 = function25;
                            function20 = function27;
                            z8 = z19;
                            paddingValues2 = paddingValues8;
                            textFieldColors2 = textFieldColors3;
                            function17 = function2RememberComposableLambda;
                            shape2 = shape5;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function17 = function10;
                            function18 = function12;
                            z8 = z6;
                            function19 = function6;
                            function20 = function9;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                    interactionSource2 = interactionSource;
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        z6 = z3;
                    } else {
                        z6 = z3;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z6)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        i4 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function12)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 512;
                    if (i15 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function5)) {
                                i16 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i16 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i24 = i22 | 384;
                        } else if ((i2 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i25 = 256;
                            } else {
                                i25 = 128;
                            }
                            i24 = i22 | i25;
                        } else {
                            i24 = i22;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i28 = i24 | 3072;
                        } else {
                            i27 = i24;
                            if ((i2 & 3072) == 0) {
                                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                            } else {
                                i28 = i27;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i33 = 65536;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 65536) == 0) {
                                i32 = 524288;
                            } else {
                                i32 = 524288;
                            }
                            i28 |= i32;
                        }
                        i29 = i3 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i28 |= i30;
                        }
                        if ((i3 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i31 = 67108864;
                            } else {
                                i31 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i28 |= i31;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                            if ((i & 1) != 0) {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors7 = textFieldColorsColors;
                                    final Shape shape9 = shape3;
                                    final boolean z111 = z4;
                                    final InteractionSource interactionSource6 = interactionSource2;
                                    final boolean z112 = z6;
                                    Function2<Composer, Integer, Unit> function313 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i38) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i38 & 3) != 2, i38 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i38, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111, z112, interactionSource6, Modifier.INSTANCE, textFieldColors7, shape9, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape9;
                                    PaddingValues paddingValues9 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function314 = function26;
                                    textFieldColors3 = textFieldColors7;
                                    function27 = function314;
                                    paddingValues3 = paddingValues9;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function313, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function315 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function315;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            } else {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors8 = textFieldColorsColors;
                                    final Shape shape10 = shape3;
                                    final boolean z113 = z4;
                                    final InteractionSource interactionSource7 = interactionSource2;
                                    final boolean z114 = z6;
                                    Function2<Composer, Integer, Unit> function316 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i38) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i38 & 3) != 2, i38 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i38, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z113, z114, interactionSource7, Modifier.INSTANCE, textFieldColors8, shape10, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape10;
                                    PaddingValues paddingValues10 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function317 = function26;
                                    textFieldColors3 = textFieldColors8;
                                    function27 = function317;
                                    paddingValues3 = paddingValues10;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function316, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function318 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function318;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((57344 & i4) == 16384);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z10) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text3 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType3 = TextFieldType.Filled;
                            TextFieldLabelPosition.Attached attached3 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function28 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1353131191);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1353131190);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                ComposableLambda composableLambdaRememberComposableLambda3 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i38) {
                                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i38 & 17) != 16, i38 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1110058497, i38, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                        }
                                        function28.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda3;
                            }
                            int i38 = i4 >> 9;
                            int i39 = i28 << 21;
                            boolean z115 = z6;
                            Function2<? super Composer, ? super Integer, Unit> function319 = function24;
                            PaddingValues paddingValues11 = paddingValues3;
                            boolean z116 = z5;
                            ComposableLambda composableLambda4 = composableLambda;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(textFieldType3, text3, function11, attached3, composableLambda4, function30, function31, function29, function319, function25, function27, z116, z, z115, interactionSource, paddingValues11, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i38) | (3670016 & i38) | (i39 & 29360128) | (i39 & 234881024) | (i39 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i38 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function18 = function28;
                            function13 = function30;
                            function14 = function31;
                            function19 = function29;
                            function15 = function319;
                            function16 = function25;
                            function20 = function27;
                            z8 = z115;
                            paddingValues2 = paddingValues11;
                            textFieldColors2 = textFieldColors3;
                            function17 = function2RememberComposableLambda;
                            shape2 = shape5;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function17 = function10;
                            function18 = function12;
                            z8 = z6;
                            function19 = function6;
                            function20 = function9;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors9 = textFieldColorsColors;
                                final Shape shape11 = shape3;
                                final boolean z117 = z4;
                                final InteractionSource interactionSource8 = interactionSource2;
                                final boolean z118 = z6;
                                Function2<Composer, Integer, Unit> function3110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i310) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i310 & 3) != 2, i310 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i310, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z117, z118, interactionSource8, Modifier.INSTANCE, textFieldColors9, shape11, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11;
                                PaddingValues paddingValues12 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111 = function26;
                                textFieldColors3 = textFieldColors9;
                                function27 = function3111;
                                paddingValues3 = paddingValues12;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3110, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3112 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3112;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors10 = textFieldColorsColors;
                                final Shape shape12 = shape3;
                                final boolean z119 = z4;
                                final InteractionSource interactionSource9 = interactionSource2;
                                final boolean z1110 = z6;
                                Function2<Composer, Integer, Unit> function3113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i310) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i310 & 3) != 2, i310 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i310, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z119, z1110, interactionSource9, Modifier.INSTANCE, textFieldColors10, shape12, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape12;
                                PaddingValues paddingValues13 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3114 = function26;
                                textFieldColors3 = textFieldColors10;
                                function27 = function3114;
                                paddingValues3 = paddingValues13;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3113, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3115 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3115;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text4 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType4 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached4 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda4 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i310) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i310 & 17) != 16, i310 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i310, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda4;
                        }
                        int i310 = i4 >> 9;
                        int i311 = i28 << 21;
                        boolean z1111 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function3116 = function24;
                        PaddingValues paddingValues14 = paddingValues3;
                        boolean z1112 = z5;
                        ComposableLambda composableLambda5 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType4, text4, function11, attached4, composableLambda5, function30, function31, function29, function3116, function25, function27, z1112, z, z1111, interactionSource, paddingValues14, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i310) | (3670016 & i310) | (i311 & 29360128) | (i311 & 234881024) | (i311 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i310 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function3116;
                        function16 = function25;
                        function20 = function27;
                        z8 = z1111;
                        paddingValues2 = paddingValues14;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 3072;
                z5 = z2;
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i3 & 32) != 0) {
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        interactionSource2 = interactionSource;
                        if (composerStartRestartGroup.changed(interactionSource2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        z6 = z3;
                    } else {
                        z6 = z3;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z6)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        i4 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function12)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 512;
                    if (i15 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function5)) {
                                i16 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i16 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i24 = i22 | 384;
                        } else if ((i2 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i25 = 256;
                            } else {
                                i25 = 128;
                            }
                            i24 = i22 | i25;
                        } else {
                            i24 = i22;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i28 = i24 | 3072;
                        } else {
                            i27 = i24;
                            if ((i2 & 3072) == 0) {
                                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                            } else {
                                i28 = i27;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i33 = 65536;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 65536) == 0) {
                                i32 = 524288;
                            } else {
                                i32 = 524288;
                            }
                            i28 |= i32;
                        }
                        i29 = i3 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i28 |= i30;
                        }
                        if ((i3 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i31 = 67108864;
                            } else {
                                i31 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i28 |= i31;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                            if ((i & 1) != 0) {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors11 = textFieldColorsColors;
                                    final Shape shape13 = shape3;
                                    final boolean z1113 = z4;
                                    final InteractionSource interactionSource10 = interactionSource2;
                                    final boolean z1114 = z6;
                                    Function2<Composer, Integer, Unit> function3117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i312) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i312 & 3) != 2, i312 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i312, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1113, z1114, interactionSource10, Modifier.INSTANCE, textFieldColors11, shape13, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape13;
                                    PaddingValues paddingValues15 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function3118 = function26;
                                    textFieldColors3 = textFieldColors11;
                                    function27 = function3118;
                                    paddingValues3 = paddingValues15;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3117, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function3119 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function3119;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            } else {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors12 = textFieldColorsColors;
                                    final Shape shape14 = shape3;
                                    final boolean z1115 = z4;
                                    final InteractionSource interactionSource11 = interactionSource2;
                                    final boolean z1116 = z6;
                                    Function2<Composer, Integer, Unit> function31110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i312) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i312 & 3) != 2, i312 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i312, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1115, z1116, interactionSource11, Modifier.INSTANCE, textFieldColors12, shape14, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape14;
                                    PaddingValues paddingValues16 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function31111 = function26;
                                    textFieldColors3 = textFieldColors12;
                                    function27 = function31111;
                                    paddingValues3 = paddingValues16;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31110, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function31112 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function31112;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((57344 & i4) == 16384);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z10) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text5 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType5 = TextFieldType.Filled;
                            TextFieldLabelPosition.Attached attached5 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function28 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1353131191);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1353131190);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                ComposableLambda composableLambdaRememberComposableLambda5 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i312) {
                                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i312 & 17) != 16, i312 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1110058497, i312, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                        }
                                        function28.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda5;
                            }
                            int i312 = i4 >> 9;
                            int i313 = i28 << 21;
                            boolean z1117 = z6;
                            Function2<? super Composer, ? super Integer, Unit> function31113 = function24;
                            PaddingValues paddingValues17 = paddingValues3;
                            boolean z1118 = z5;
                            ComposableLambda composableLambda6 = composableLambda;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(textFieldType5, text5, function11, attached5, composableLambda6, function30, function31, function29, function31113, function25, function27, z1118, z, z1117, interactionSource, paddingValues17, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i312) | (3670016 & i312) | (i313 & 29360128) | (i313 & 234881024) | (i313 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i312 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function18 = function28;
                            function13 = function30;
                            function14 = function31;
                            function19 = function29;
                            function15 = function31113;
                            function16 = function25;
                            function20 = function27;
                            z8 = z1117;
                            paddingValues2 = paddingValues17;
                            textFieldColors2 = textFieldColors3;
                            function17 = function2RememberComposableLambda;
                            shape2 = shape5;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function17 = function10;
                            function18 = function12;
                            z8 = z6;
                            function19 = function6;
                            function20 = function9;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors13 = textFieldColorsColors;
                                final Shape shape15 = shape3;
                                final boolean z1119 = z4;
                                final InteractionSource interactionSource12 = interactionSource2;
                                final boolean z11110 = z6;
                                Function2<Composer, Integer, Unit> function31114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i314) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i314 & 3) != 2, i314 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i314, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1119, z11110, interactionSource12, Modifier.INSTANCE, textFieldColors13, shape15, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape15;
                                PaddingValues paddingValues18 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31115 = function26;
                                textFieldColors3 = textFieldColors13;
                                function27 = function31115;
                                paddingValues3 = paddingValues18;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31114, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31116 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31116;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors14 = textFieldColorsColors;
                                final Shape shape16 = shape3;
                                final boolean z11111 = z4;
                                final InteractionSource interactionSource13 = interactionSource2;
                                final boolean z11112 = z6;
                                Function2<Composer, Integer, Unit> function31117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i314) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i314 & 3) != 2, i314 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i314, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111, z11112, interactionSource13, Modifier.INSTANCE, textFieldColors14, shape16, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape16;
                                PaddingValues paddingValues19 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31118 = function26;
                                textFieldColors3 = textFieldColors14;
                                function27 = function31118;
                                paddingValues3 = paddingValues19;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31117, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31119 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31119;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text6 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType6 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached6 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda6 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i314) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i314 & 17) != 16, i314 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i314, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda6;
                        }
                        int i314 = i4 >> 9;
                        int i315 = i28 << 21;
                        boolean z11113 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function311110 = function24;
                        PaddingValues paddingValues110 = paddingValues3;
                        boolean z11114 = z5;
                        ComposableLambda composableLambda7 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType6, text6, function11, attached6, composableLambda7, function30, function31, function29, function311110, function25, function27, z11114, z, z11113, interactionSource, paddingValues110, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i314) | (3670016 & i314) | (i315 & 29360128) | (i315 & 234881024) | (i315 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i314 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function311110;
                        function16 = function25;
                        function20 = function27;
                        z8 = z11113;
                        paddingValues2 = paddingValues110;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                interactionSource2 = interactionSource;
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors15 = textFieldColorsColors;
                                final Shape shape17 = shape3;
                                final boolean z11115 = z4;
                                final InteractionSource interactionSource14 = interactionSource2;
                                final boolean z11116 = z6;
                                Function2<Composer, Integer, Unit> function311111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i316) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i316 & 3) != 2, i316 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i316, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11115, z11116, interactionSource14, Modifier.INSTANCE, textFieldColors15, shape17, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape17;
                                PaddingValues paddingValues111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311112 = function26;
                                textFieldColors3 = textFieldColors15;
                                function27 = function311112;
                                paddingValues3 = paddingValues111;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311113 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311113;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors16 = textFieldColorsColors;
                                final Shape shape18 = shape3;
                                final boolean z11117 = z4;
                                final InteractionSource interactionSource15 = interactionSource2;
                                final boolean z11118 = z6;
                                Function2<Composer, Integer, Unit> function311114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i316) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i316 & 3) != 2, i316 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i316, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11117, z11118, interactionSource15, Modifier.INSTANCE, textFieldColors16, shape18, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape18;
                                PaddingValues paddingValues112 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311115 = function26;
                                textFieldColors3 = textFieldColors16;
                                function27 = function311115;
                                paddingValues3 = paddingValues112;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311114, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311116 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311116;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text7 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType7 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached7 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda7 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i316) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i316 & 17) != 16, i316 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i316, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda7;
                        }
                        int i316 = i4 >> 9;
                        int i317 = i28 << 21;
                        boolean z11119 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function311117 = function24;
                        PaddingValues paddingValues113 = paddingValues3;
                        boolean z111110 = z5;
                        ComposableLambda composableLambda8 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType7, text7, function11, attached7, composableLambda8, function30, function31, function29, function311117, function25, function27, z111110, z, z11119, interactionSource, paddingValues113, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i316) | (3670016 & i316) | (i317 & 29360128) | (i317 & 234881024) | (i317 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i316 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function311117;
                        function16 = function25;
                        function20 = function27;
                        z8 = z11119;
                        paddingValues2 = paddingValues113;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors17 = textFieldColorsColors;
                            final Shape shape19 = shape3;
                            final boolean z111111 = z4;
                            final InteractionSource interactionSource16 = interactionSource2;
                            final boolean z111112 = z6;
                            Function2<Composer, Integer, Unit> function311118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i318) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i318 & 3) != 2, i318 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i318, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111, z111112, interactionSource16, Modifier.INSTANCE, textFieldColors17, shape19, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape19;
                            PaddingValues paddingValues114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311119 = function26;
                            textFieldColors3 = textFieldColors17;
                            function27 = function311119;
                            paddingValues3 = paddingValues114;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311118, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111110 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111110;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors18 = textFieldColorsColors;
                            final Shape shape110 = shape3;
                            final boolean z111113 = z4;
                            final InteractionSource interactionSource17 = interactionSource2;
                            final boolean z111114 = z6;
                            Function2<Composer, Integer, Unit> function3111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i318) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i318 & 3) != 2, i318 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i318, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111113, z111114, interactionSource17, Modifier.INSTANCE, textFieldColors18, shape110, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape110;
                            PaddingValues paddingValues115 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111112 = function26;
                            textFieldColors3 = textFieldColors18;
                            function27 = function3111112;
                            paddingValues3 = paddingValues115;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111113 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111113;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text8 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType8 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached8 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda8 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i318) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i318 & 17) != 16, i318 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i318, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda8;
                    }
                    int i318 = i4 >> 9;
                    int i319 = i28 << 21;
                    boolean z111115 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function3111114 = function24;
                    PaddingValues paddingValues116 = paddingValues3;
                    boolean z111116 = z5;
                    ComposableLambda composableLambda9 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType8, text8, function11, attached8, composableLambda9, function30, function31, function29, function3111114, function25, function27, z111116, z, z111115, interactionSource, paddingValues116, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i318) | (3670016 & i318) | (i319 & 29360128) | (i319 & 234881024) | (i319 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i318 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function3111114;
                    function16 = function25;
                    function20 = function27;
                    z8 = z111115;
                    paddingValues2 = paddingValues116;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 384;
            z4 = z;
            if ((i3 & 8) != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i3 & 32) != 0) {
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        interactionSource2 = interactionSource;
                        if (composerStartRestartGroup.changed(interactionSource2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        z6 = z3;
                    } else {
                        z6 = z3;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z6)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        i4 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function12)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 512;
                    if (i15 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function5)) {
                                i16 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i16 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i24 = i22 | 384;
                        } else if ((i2 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i25 = 256;
                            } else {
                                i25 = 128;
                            }
                            i24 = i22 | i25;
                        } else {
                            i24 = i22;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i28 = i24 | 3072;
                        } else {
                            i27 = i24;
                            if ((i2 & 3072) == 0) {
                                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                            } else {
                                i28 = i27;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i33 = 65536;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 65536) == 0) {
                                i32 = 524288;
                            } else {
                                i32 = 524288;
                            }
                            i28 |= i32;
                        }
                        i29 = i3 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i28 |= i30;
                        }
                        if ((i3 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i31 = 67108864;
                            } else {
                                i31 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i28 |= i31;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                            if ((i & 1) != 0) {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors19 = textFieldColorsColors;
                                    final Shape shape111 = shape3;
                                    final boolean z111117 = z4;
                                    final InteractionSource interactionSource18 = interactionSource2;
                                    final boolean z111118 = z6;
                                    Function2<Composer, Integer, Unit> function3111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i3110) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i3110 & 3) != 2, i3110 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i3110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111117, z111118, interactionSource18, Modifier.INSTANCE, textFieldColors19, shape111, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape111;
                                    PaddingValues paddingValues117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function3111116 = function26;
                                    textFieldColors3 = textFieldColors19;
                                    function27 = function3111116;
                                    paddingValues3 = paddingValues117;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111115, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function3111117 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function3111117;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            } else {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors110 = textFieldColorsColors;
                                    final Shape shape112 = shape3;
                                    final boolean z111119 = z4;
                                    final InteractionSource interactionSource19 = interactionSource2;
                                    final boolean z1111110 = z6;
                                    Function2<Composer, Integer, Unit> function3111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i3110) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i3110 & 3) != 2, i3110 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i3110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111119, z1111110, interactionSource19, Modifier.INSTANCE, textFieldColors110, shape112, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape112;
                                    PaddingValues paddingValues118 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function3111119 = function26;
                                    textFieldColors3 = textFieldColors110;
                                    function27 = function3111119;
                                    paddingValues3 = paddingValues118;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111118, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function31111110 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function31111110;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((57344 & i4) == 16384);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z10) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text9 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType9 = TextFieldType.Filled;
                            TextFieldLabelPosition.Attached attached9 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function28 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1353131191);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1353131190);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                ComposableLambda composableLambdaRememberComposableLambda9 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3110) {
                                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3110 & 17) != 16, i3110 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1110058497, i3110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                        }
                                        function28.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda9;
                            }
                            int i3110 = i4 >> 9;
                            int i3111 = i28 << 21;
                            boolean z1111111 = z6;
                            Function2<? super Composer, ? super Integer, Unit> function31111111 = function24;
                            PaddingValues paddingValues119 = paddingValues3;
                            boolean z1111112 = z5;
                            ComposableLambda composableLambda10 = composableLambda;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(textFieldType9, text9, function11, attached9, composableLambda10, function30, function31, function29, function31111111, function25, function27, z1111112, z, z1111111, interactionSource, paddingValues119, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3110) | (3670016 & i3110) | (i3111 & 29360128) | (i3111 & 234881024) | (i3111 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3110 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function18 = function28;
                            function13 = function30;
                            function14 = function31;
                            function19 = function29;
                            function15 = function31111111;
                            function16 = function25;
                            function20 = function27;
                            z8 = z1111111;
                            paddingValues2 = paddingValues119;
                            textFieldColors2 = textFieldColors3;
                            function17 = function2RememberComposableLambda;
                            shape2 = shape5;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function17 = function10;
                            function18 = function12;
                            z8 = z6;
                            function19 = function6;
                            function20 = function9;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors111 = textFieldColorsColors;
                                final Shape shape113 = shape3;
                                final boolean z1111113 = z4;
                                final InteractionSource interactionSource110 = interactionSource2;
                                final boolean z1111114 = z6;
                                Function2<Composer, Integer, Unit> function31111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3112) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3112 & 3) != 2, i3112 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111113, z1111114, interactionSource110, Modifier.INSTANCE, textFieldColors111, shape113, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape113;
                                PaddingValues paddingValues1110 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111113 = function26;
                                textFieldColors3 = textFieldColors111;
                                function27 = function31111113;
                                paddingValues3 = paddingValues1110;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111112, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31111114 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31111114;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors112 = textFieldColorsColors;
                                final Shape shape114 = shape3;
                                final boolean z1111115 = z4;
                                final InteractionSource interactionSource111 = interactionSource2;
                                final boolean z1111116 = z6;
                                Function2<Composer, Integer, Unit> function31111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3112) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3112 & 3) != 2, i3112 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111115, z1111116, interactionSource111, Modifier.INSTANCE, textFieldColors112, shape114, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape114;
                                PaddingValues paddingValues1111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111116 = function26;
                                textFieldColors3 = textFieldColors112;
                                function27 = function31111116;
                                paddingValues3 = paddingValues1111;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111115, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31111117 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31111117;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text10 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType10 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached10 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda10 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3112) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3112 & 17) != 16, i3112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i3112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda10;
                        }
                        int i3112 = i4 >> 9;
                        int i3113 = i28 << 21;
                        boolean z1111117 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function31111118 = function24;
                        PaddingValues paddingValues1112 = paddingValues3;
                        boolean z1111118 = z5;
                        ComposableLambda composableLambda11 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType10, text10, function11, attached10, composableLambda11, function30, function31, function29, function31111118, function25, function27, z1111118, z, z1111117, interactionSource, paddingValues1112, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3112) | (3670016 & i3112) | (i3113 & 29360128) | (i3113 & 234881024) | (i3113 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3112 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function31111118;
                        function16 = function25;
                        function20 = function27;
                        z8 = z1111117;
                        paddingValues2 = paddingValues1112;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                interactionSource2 = interactionSource;
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors113 = textFieldColorsColors;
                                final Shape shape115 = shape3;
                                final boolean z1111119 = z4;
                                final InteractionSource interactionSource112 = interactionSource2;
                                final boolean z11111110 = z6;
                                Function2<Composer, Integer, Unit> function31111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3114) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3114 & 3) != 2, i3114 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111119, z11111110, interactionSource112, Modifier.INSTANCE, textFieldColors113, shape115, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape115;
                                PaddingValues paddingValues1113 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111110 = function26;
                                textFieldColors3 = textFieldColors113;
                                function27 = function311111110;
                                paddingValues3 = paddingValues1113;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111119, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311111111 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311111111;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors114 = textFieldColorsColors;
                                final Shape shape116 = shape3;
                                final boolean z11111111 = z4;
                                final InteractionSource interactionSource113 = interactionSource2;
                                final boolean z11111112 = z6;
                                Function2<Composer, Integer, Unit> function311111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3114) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3114 & 3) != 2, i3114 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111, z11111112, interactionSource113, Modifier.INSTANCE, textFieldColors114, shape116, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape116;
                                PaddingValues paddingValues1114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111113 = function26;
                                textFieldColors3 = textFieldColors114;
                                function27 = function311111113;
                                paddingValues3 = paddingValues1114;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111112, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311111114 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311111114;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text11 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType11 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached11 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda11 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3114) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3114 & 17) != 16, i3114 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i3114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda11;
                        }
                        int i3114 = i4 >> 9;
                        int i3115 = i28 << 21;
                        boolean z11111113 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function311111115 = function24;
                        PaddingValues paddingValues1115 = paddingValues3;
                        boolean z11111114 = z5;
                        ComposableLambda composableLambda12 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType11, text11, function11, attached11, composableLambda12, function30, function31, function29, function311111115, function25, function27, z11111114, z, z11111113, interactionSource, paddingValues1115, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3114) | (3670016 & i3114) | (i3115 & 29360128) | (i3115 & 234881024) | (i3115 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3114 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function311111115;
                        function16 = function25;
                        function20 = function27;
                        z8 = z11111113;
                        paddingValues2 = paddingValues1115;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors115 = textFieldColorsColors;
                            final Shape shape117 = shape3;
                            final boolean z11111115 = z4;
                            final InteractionSource interactionSource114 = interactionSource2;
                            final boolean z11111116 = z6;
                            Function2<Composer, Integer, Unit> function311111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3116 & 3) != 2, i3116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111115, z11111116, interactionSource114, Modifier.INSTANCE, textFieldColors115, shape117, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape117;
                            PaddingValues paddingValues1116 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111117 = function26;
                            textFieldColors3 = textFieldColors115;
                            function27 = function311111117;
                            paddingValues3 = paddingValues1116;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111116, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function311111118 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function311111118;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors116 = textFieldColorsColors;
                            final Shape shape118 = shape3;
                            final boolean z11111117 = z4;
                            final InteractionSource interactionSource115 = interactionSource2;
                            final boolean z11111118 = z6;
                            Function2<Composer, Integer, Unit> function311111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3116 & 3) != 2, i3116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111117, z11111118, interactionSource115, Modifier.INSTANCE, textFieldColors116, shape118, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape118;
                            PaddingValues paddingValues1117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111110 = function26;
                            textFieldColors3 = textFieldColors116;
                            function27 = function3111111110;
                            paddingValues3 = paddingValues1117;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111119, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111111111;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text12 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType12 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached12 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda12 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3116) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3116 & 17) != 16, i3116 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i3116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda12;
                    }
                    int i3116 = i4 >> 9;
                    int i3117 = i28 << 21;
                    boolean z11111119 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function3111111112 = function24;
                    PaddingValues paddingValues1118 = paddingValues3;
                    boolean z111111110 = z5;
                    ComposableLambda composableLambda13 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType12, text12, function11, attached12, composableLambda13, function30, function31, function29, function3111111112, function25, function27, z111111110, z, z11111119, interactionSource, paddingValues1118, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3116) | (3670016 & i3116) | (i3117 & 29360128) | (i3117 & 234881024) | (i3117 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3116 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function3111111112;
                    function16 = function25;
                    function20 = function27;
                    z8 = z11111119;
                    paddingValues2 = paddingValues1118;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z5 = z2;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i3 & 32) != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    interactionSource2 = interactionSource;
                    if (composerStartRestartGroup.changed(interactionSource2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors117 = textFieldColorsColors;
                                final Shape shape119 = shape3;
                                final boolean z111111111 = z4;
                                final InteractionSource interactionSource116 = interactionSource2;
                                final boolean z111111112 = z6;
                                Function2<Composer, Integer, Unit> function3111111113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3118) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3118 & 3) != 2, i3118 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111, z111111112, interactionSource116, Modifier.INSTANCE, textFieldColors117, shape119, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape119;
                                PaddingValues paddingValues1119 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111114 = function26;
                                textFieldColors3 = textFieldColors117;
                                function27 = function3111111114;
                                paddingValues3 = paddingValues1119;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111113, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3111111115 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3111111115;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors118 = textFieldColorsColors;
                                final Shape shape1110 = shape3;
                                final boolean z111111113 = z4;
                                final InteractionSource interactionSource117 = interactionSource2;
                                final boolean z111111114 = z6;
                                Function2<Composer, Integer, Unit> function3111111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3118) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3118 & 3) != 2, i3118 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111113, z111111114, interactionSource117, Modifier.INSTANCE, textFieldColors118, shape1110, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape1110;
                                PaddingValues paddingValues11110 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111117 = function26;
                                textFieldColors3 = textFieldColors118;
                                function27 = function3111111117;
                                paddingValues3 = paddingValues11110;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111116, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3111111118 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3111111118;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text13 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType13 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached13 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda13 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3118) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3118 & 17) != 16, i3118 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i3118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda13;
                        }
                        int i3118 = i4 >> 9;
                        int i3119 = i28 << 21;
                        boolean z111111115 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function3111111119 = function24;
                        PaddingValues paddingValues11111 = paddingValues3;
                        boolean z111111116 = z5;
                        ComposableLambda composableLambda14 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType13, text13, function11, attached13, composableLambda14, function30, function31, function29, function3111111119, function25, function27, z111111116, z, z111111115, interactionSource, paddingValues11111, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3118) | (3670016 & i3118) | (i3119 & 29360128) | (i3119 & 234881024) | (i3119 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3118 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function3111111119;
                        function16 = function25;
                        function20 = function27;
                        z8 = z111111115;
                        paddingValues2 = paddingValues11111;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors119 = textFieldColorsColors;
                            final Shape shape1111 = shape3;
                            final boolean z111111117 = z4;
                            final InteractionSource interactionSource118 = interactionSource2;
                            final boolean z111111118 = z6;
                            Function2<Composer, Integer, Unit> function31111111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31110) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31110 & 3) != 2, i31110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111117, z111111118, interactionSource118, Modifier.INSTANCE, textFieldColors119, shape1111, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1111;
                            PaddingValues paddingValues11112 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111 = function26;
                            textFieldColors3 = textFieldColors119;
                            function27 = function31111111111;
                            paddingValues3 = paddingValues11112;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111110, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111112 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111112;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors1110 = textFieldColorsColors;
                            final Shape shape1112 = shape3;
                            final boolean z111111119 = z4;
                            final InteractionSource interactionSource119 = interactionSource2;
                            final boolean z1111111110 = z6;
                            Function2<Composer, Integer, Unit> function31111111113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31110) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31110 & 3) != 2, i31110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111119, z1111111110, interactionSource119, Modifier.INSTANCE, textFieldColors1110, shape1112, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1112;
                            PaddingValues paddingValues11113 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111114 = function26;
                            textFieldColors3 = textFieldColors1110;
                            function27 = function31111111114;
                            paddingValues3 = paddingValues11113;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111113, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111115 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111115;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text14 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType14 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached14 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda14 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31110) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31110 & 17) != 16, i31110 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i31110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda14;
                    }
                    int i31110 = i4 >> 9;
                    int i31111 = i28 << 21;
                    boolean z1111111111 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function31111111116 = function24;
                    PaddingValues paddingValues11114 = paddingValues3;
                    boolean z1111111112 = z5;
                    ComposableLambda composableLambda15 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType14, text14, function11, attached14, composableLambda15, function30, function31, function29, function31111111116, function25, function27, z1111111112, z, z1111111111, interactionSource, paddingValues11114, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31110) | (3670016 & i31110) | (i31111 & 29360128) | (i31111 & 234881024) | (i31111 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31110 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function31111111116;
                    function16 = function25;
                    function20 = function27;
                    z8 = z1111111111;
                    paddingValues2 = paddingValues11114;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            interactionSource2 = interactionSource;
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function12)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors1111 = textFieldColorsColors;
                            final Shape shape1113 = shape3;
                            final boolean z1111111113 = z4;
                            final InteractionSource interactionSource1110 = interactionSource2;
                            final boolean z1111111114 = z6;
                            Function2<Composer, Integer, Unit> function31111111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31112) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31112 & 3) != 2, i31112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111113, z1111111114, interactionSource1110, Modifier.INSTANCE, textFieldColors1111, shape1113, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1113;
                            PaddingValues paddingValues11115 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111118 = function26;
                            textFieldColors3 = textFieldColors1111;
                            function27 = function31111111118;
                            paddingValues3 = paddingValues11115;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111117, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111119 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111119;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors1112 = textFieldColorsColors;
                            final Shape shape1114 = shape3;
                            final boolean z1111111115 = z4;
                            final InteractionSource interactionSource1111 = interactionSource2;
                            final boolean z1111111116 = z6;
                            Function2<Composer, Integer, Unit> function311111111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31112) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31112 & 3) != 2, i31112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111115, z1111111116, interactionSource1111, Modifier.INSTANCE, textFieldColors1112, shape1114, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1114;
                            PaddingValues paddingValues11116 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111 = function26;
                            textFieldColors3 = textFieldColors1112;
                            function27 = function311111111111;
                            paddingValues3 = paddingValues11116;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111110, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function311111111112 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function311111111112;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text15 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType15 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached15 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda15 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31112) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31112 & 17) != 16, i31112 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i31112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda15;
                    }
                    int i31112 = i4 >> 9;
                    int i31113 = i28 << 21;
                    boolean z1111111117 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function311111111113 = function24;
                    PaddingValues paddingValues11117 = paddingValues3;
                    boolean z1111111118 = z5;
                    ComposableLambda composableLambda16 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType15, text15, function11, attached15, composableLambda16, function30, function31, function29, function311111111113, function25, function27, z1111111118, z, z1111111117, interactionSource, paddingValues11117, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31112) | (3670016 & i31112) | (i31113 & 29360128) | (i31113 & 234881024) | (i31113 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31112 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function311111111113;
                    function16 = function25;
                    function20 = function27;
                    z8 = z1111111117;
                    paddingValues2 = paddingValues11117;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            if ((i2 & 24576) != 0) {
                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 65536) == 0) {
                    i32 = 524288;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            i29 = i3 & 131072;
            if (i29 != 0) {
                i28 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i28 |= i30;
            }
            if ((i3 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i31 = 67108864;
                } else {
                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i28 |= i31;
            }
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1113 = textFieldColorsColors;
                        final Shape shape1115 = shape3;
                        final boolean z1111111119 = z4;
                        final InteractionSource interactionSource1112 = interactionSource2;
                        final boolean z11111111110 = z6;
                        Function2<Composer, Integer, Unit> function311111111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31114) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31114 & 3) != 2, i31114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111119, z11111111110, interactionSource1112, Modifier.INSTANCE, textFieldColors1113, shape1115, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1115;
                        PaddingValues paddingValues11118 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111115 = function26;
                        textFieldColors3 = textFieldColors1113;
                        function27 = function311111111115;
                        paddingValues3 = paddingValues11118;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111114, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111116 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111116;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                } else {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1114 = textFieldColorsColors;
                        final Shape shape1116 = shape3;
                        final boolean z11111111111 = z4;
                        final InteractionSource interactionSource1113 = interactionSource2;
                        final boolean z11111111112 = z6;
                        Function2<Composer, Integer, Unit> function311111111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31114) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31114 & 3) != 2, i31114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111, z11111111112, interactionSource1113, Modifier.INSTANCE, textFieldColors1114, shape1116, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1116;
                        PaddingValues paddingValues11119 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111118 = function26;
                        textFieldColors3 = textFieldColors1114;
                        function27 = function311111111118;
                        paddingValues3 = paddingValues11119;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111117, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111119 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111119;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((57344 & i4) == 16384);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z10) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text16 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType16 = TextFieldType.Filled;
                TextFieldLabelPosition.Attached attached16 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function28 == null) {
                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                    ComposableLambda composableLambdaRememberComposableLambda16 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31114) {
                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31114 & 17) != 16, i31114 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1110058497, i31114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                            }
                            function28.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda16;
                }
                int i31114 = i4 >> 9;
                int i31115 = i28 << 21;
                boolean z11111111113 = z6;
                Function2<? super Composer, ? super Integer, Unit> function3111111111110 = function24;
                PaddingValues paddingValues111110 = paddingValues3;
                boolean z11111111114 = z5;
                ComposableLambda composableLambda17 = composableLambda;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(textFieldType16, text16, function11, attached16, composableLambda17, function30, function31, function29, function3111111111110, function25, function27, z11111111114, z, z11111111113, interactionSource, paddingValues111110, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31114) | (3670016 & i31114) | (i31115 & 29360128) | (i31115 & 234881024) | (i31115 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31114 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function18 = function28;
                function13 = function30;
                function14 = function31;
                function19 = function29;
                function15 = function3111111111110;
                function16 = function25;
                function20 = function27;
                z8 = z11111111113;
                paddingValues2 = paddingValues111110;
                textFieldColors2 = textFieldColors3;
                function17 = function2RememberComposableLambda;
                shape2 = shape5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function17 = function10;
                function18 = function12;
                z8 = z6;
                function19 = function6;
                function20 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 48;
        function11 = function2;
        if ((i3 & 4) != 0) {
            if ((i & 384) == 0) {
                z4 = z;
                if (composerStartRestartGroup.changed(z4)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i4 |= i5;
            }
            if ((i3 & 8) != 0) {
                if ((i & 3072) == 0) {
                    z5 = z2;
                    if (composerStartRestartGroup.changed(z5)) {
                        i6 = 2048;
                    } else {
                        i6 = 1024;
                    }
                    i4 |= i6;
                }
                if ((i3 & 16) != 0) {
                    i4 |= 24576;
                } else if ((i & 24576) == 0) {
                    if (composerStartRestartGroup.changed(visualTransformation)) {
                        i7 = 16384;
                    } else {
                        i7 = 8192;
                    }
                    i4 |= i7;
                }
                if ((i3 & 32) != 0) {
                    if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                        interactionSource2 = interactionSource;
                        if (composerStartRestartGroup.changed(interactionSource2)) {
                            i8 = 131072;
                        } else {
                            i8 = 65536;
                        }
                        i4 |= i8;
                    }
                    i9 = i3 & 64;
                    if (i9 != 0) {
                        i4 |= 1572864;
                        z6 = z3;
                    } else {
                        z6 = z3;
                        if ((i & 1572864) == 0) {
                            if (composerStartRestartGroup.changed(z6)) {
                                i10 = 1048576;
                            } else {
                                i10 = 524288;
                            }
                            i4 |= i10;
                        }
                    }
                    i11 = i3 & 128;
                    if (i11 != 0) {
                        i4 |= 12582912;
                        function12 = function3;
                    } else {
                        function12 = function3;
                        if ((i & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function12)) {
                                i12 = 8388608;
                            } else {
                                i12 = 4194304;
                            }
                            i4 |= i12;
                        }
                    }
                    i13 = i3 & 256;
                    if (i13 != 0) {
                        i4 |= 100663296;
                    } else if ((i & 100663296) == 0) {
                        if (composerStartRestartGroup.changedInstance(function4)) {
                            i14 = 67108864;
                        } else {
                            i14 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i4 |= i14;
                    }
                    i15 = i3 & 512;
                    if (i15 != 0) {
                        if ((i & 805306368) == 0) {
                            if (composerStartRestartGroup.changedInstance(function5)) {
                                i16 = GroupFlagsKt.HasMovableContentFlag;
                            } else {
                                i16 = GroupFlagsKt.IsMovableContentFlag;
                            }
                            i4 |= i16;
                        }
                        i17 = i3 & 1024;
                        if (i17 != 0) {
                            i18 = i2 | 6;
                        } else if ((i2 & 6) == 0) {
                            if (composerStartRestartGroup.changedInstance(function6)) {
                                i19 = 4;
                            } else {
                                i19 = 2;
                            }
                            i18 = i2 | i19;
                        } else {
                            i18 = i2;
                        }
                        i20 = i3 & 2048;
                        if (i20 != 0) {
                            i18 |= 48;
                        } else if ((i2 & 48) != 0) {
                            if (composerStartRestartGroup.changedInstance(function7)) {
                                i21 = 32;
                            } else {
                                i21 = 16;
                            }
                            i18 |= i21;
                        }
                        i22 = i18;
                        i23 = i3 & 4096;
                        if (i23 != 0) {
                            i24 = i22 | 384;
                        } else if ((i2 & 384) == 0) {
                            if (composerStartRestartGroup.changedInstance(function8)) {
                                i25 = 256;
                            } else {
                                i25 = 128;
                            }
                            i24 = i22 | i25;
                        } else {
                            i24 = i22;
                        }
                        i26 = i3 & 8192;
                        if (i26 != 0) {
                            i28 = i24 | 3072;
                        } else {
                            i27 = i24;
                            if ((i2 & 3072) == 0) {
                                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                            } else {
                                i28 = i27;
                            }
                        }
                        if ((i2 & 24576) != 0) {
                            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                        }
                        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                            if ((i3 & 32768) == 0) {
                                i33 = 65536;
                            } else {
                                i33 = 65536;
                            }
                            i28 |= i33;
                        }
                        if ((i2 & 1572864) != 0) {
                            if ((i3 & 65536) == 0) {
                                i32 = 524288;
                            } else {
                                i32 = 524288;
                            }
                            i28 |= i32;
                        }
                        i29 = i3 & 131072;
                        if (i29 != 0) {
                            i28 |= 12582912;
                        } else if ((i2 & 12582912) == 0) {
                            if (composerStartRestartGroup.changedInstance(function10)) {
                                i30 = 8388608;
                            } else {
                                i30 = 4194304;
                            }
                            i28 |= i30;
                        }
                        if ((i3 & 262144) != 0) {
                            i28 |= 100663296;
                        } else if ((i2 & 100663296) == 0) {
                            if (composerStartRestartGroup.changed(this)) {
                                i31 = 67108864;
                            } else {
                                i31 = GroupFlagsKt.HasAuxSlotFlag;
                            }
                            i28 |= i31;
                        }
                        if ((i4 & 306783379) == 306783378) {
                            z7 = true;
                        } else {
                            z7 = true;
                        }
                        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                            composerStartRestartGroup.startDefaults();
                            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                            if ((i & 1) != 0) {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors1115 = textFieldColorsColors;
                                    final Shape shape1117 = shape3;
                                    final boolean z11111111115 = z4;
                                    final InteractionSource interactionSource1114 = interactionSource2;
                                    final boolean z11111111116 = z6;
                                    Function2<Composer, Integer, Unit> function3111111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31116) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31116 & 3) != 2, i31116 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i31116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111115, z11111111116, interactionSource1114, Modifier.INSTANCE, textFieldColors1115, shape1117, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape1117;
                                    PaddingValues paddingValues111111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function3111111111112 = function26;
                                    textFieldColors3 = textFieldColors1115;
                                    function27 = function3111111111112;
                                    paddingValues3 = paddingValues111111;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function3111111111113 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function3111111111113;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            } else {
                                if (i9 != 0) {
                                    z6 = false;
                                }
                                if (i11 != 0) {
                                    function12 = null;
                                }
                                if (i13 != 0) {
                                    function21 = null;
                                } else {
                                    function21 = function4;
                                }
                                if (i15 != 0) {
                                    function22 = null;
                                } else {
                                    function22 = function5;
                                }
                                if (i17 != 0) {
                                    function23 = null;
                                } else {
                                    function23 = function6;
                                }
                                if (i20 != 0) {
                                    function24 = null;
                                } else {
                                    function24 = function7;
                                }
                                if (i23 != 0) {
                                    function25 = null;
                                } else {
                                    function25 = function8;
                                }
                                if (i26 != 0) {
                                    function26 = null;
                                } else {
                                    function26 = function9;
                                }
                                if ((i3 & 16384) != 0) {
                                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                    i28 &= -57345;
                                } else {
                                    shape3 = shape;
                                }
                                if ((i3 & 32768) != 0) {
                                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                    i28 &= -458753;
                                } else {
                                    textFieldColorsColors = textFieldColors;
                                }
                                if ((i3 & 65536) != 0) {
                                    if (function12 == null) {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    } else {
                                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                    }
                                    i28 &= -3670017;
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                                }
                                if (i29 != 0) {
                                    final TextFieldColors textFieldColors1116 = textFieldColorsColors;
                                    final Shape shape1118 = shape3;
                                    final boolean z11111111117 = z4;
                                    final InteractionSource interactionSource1115 = interactionSource2;
                                    final boolean z11111111118 = z6;
                                    Function2<Composer, Integer, Unit> function3111111111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                        @Override // kotlin.jvm.functions.Function2
                                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                            invoke(composer3, num.intValue());
                                            return Unit.INSTANCE;
                                        }

                                        public final void invoke(Composer composer3, int i31116) {
                                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                            if (!composer3.shouldExecute((i31116 & 3) != 2, i31116 & 1)) {
                                                composer3.skipToGroupEnd();
                                                return;
                                            }
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventStart(417908150, i31116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                            }
                                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111117, z11111111118, interactionSource1115, Modifier.INSTANCE, textFieldColors1116, shape1118, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                            if (ComposerKt.isTraceInProgress()) {
                                                ComposerKt.traceEventEnd();
                                            }
                                        }
                                    };
                                    shape4 = shape1118;
                                    PaddingValues paddingValues111112 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    Function2<? super Composer, ? super Integer, Unit> function3111111111115 = function26;
                                    textFieldColors3 = textFieldColors1116;
                                    function27 = function3111111111115;
                                    paddingValues3 = paddingValues111112;
                                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111114, composerStartRestartGroup, 54);
                                } else {
                                    shape4 = shape3;
                                    Function2<? super Composer, ? super Integer, Unit> function3111111111116 = function26;
                                    textFieldColors3 = textFieldColorsColors;
                                    function27 = function3111111111116;
                                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                    function2RememberComposableLambda = function10;
                                }
                                function28 = function12;
                                shape5 = shape4;
                                function29 = function23;
                                function30 = function21;
                                function31 = function22;
                            }
                            composerStartRestartGroup.endDefaults();
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                            }
                            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                            if ((i4 & 14) == 4) {
                                z9 = true;
                            } else {
                                z9 = false;
                            }
                            z10 = z9 | ((57344 & i4) == 16384);
                            objRememberedValue = composerStartRestartGroup.rememberedValue();
                            if (!z10) {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            } else {
                                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                            }
                            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                            String text17 = ((TransformedText) objRememberedValue).getText().getText();
                            TextFieldType textFieldType17 = TextFieldType.Filled;
                            TextFieldLabelPosition.Attached attached17 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                            if (function28 == null) {
                                composerStartRestartGroup.startReplaceGroup(-1353131191);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = null;
                            } else {
                                composerStartRestartGroup.startReplaceGroup(-1353131190);
                                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                                ComposableLambda composableLambdaRememberComposableLambda17 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                    @Override // kotlin.jvm.functions.Function3
                                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                        invoke(textFieldLabelScope, composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31116) {
                                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31116 & 17) != 16, i31116 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(1110058497, i31116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                        }
                                        function28.invoke(composer3, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                }, composerStartRestartGroup, 54);
                                composerStartRestartGroup.endReplaceGroup();
                                composableLambda = composableLambdaRememberComposableLambda17;
                            }
                            int i31116 = i4 >> 9;
                            int i31117 = i28 << 21;
                            boolean z11111111119 = z6;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111117 = function24;
                            PaddingValues paddingValues111113 = paddingValues3;
                            boolean z111111111110 = z5;
                            ComposableLambda composableLambda18 = composableLambda;
                            composer2 = composerStartRestartGroup;
                            TextFieldImplKt.CommonDecorationBox(textFieldType17, text17, function11, attached17, composableLambda18, function30, function31, function29, function3111111111117, function25, function27, z111111111110, z, z11111111119, interactionSource, paddingValues111113, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31116) | (3670016 & i31116) | (i31117 & 29360128) | (i31117 & 234881024) | (i31117 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31116 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                            function18 = function28;
                            function13 = function30;
                            function14 = function31;
                            function19 = function29;
                            function15 = function3111111111117;
                            function16 = function25;
                            function20 = function27;
                            z8 = z11111111119;
                            paddingValues2 = paddingValues111113;
                            textFieldColors2 = textFieldColors3;
                            function17 = function2RememberComposableLambda;
                            shape2 = shape5;
                        } else {
                            composer2 = composerStartRestartGroup;
                            composer2.skipToGroupEnd();
                            function13 = function4;
                            function14 = function5;
                            function15 = function7;
                            function16 = function8;
                            shape2 = shape;
                            textFieldColors2 = textFieldColors;
                            paddingValues2 = paddingValues;
                            function17 = function10;
                            function18 = function12;
                            z8 = z6;
                            function19 = function6;
                            function20 = function9;
                        }
                        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            });
                        }
                    }
                    i4 |= 805306368;
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors1117 = textFieldColorsColors;
                                final Shape shape1119 = shape3;
                                final boolean z111111111111 = z4;
                                final InteractionSource interactionSource1116 = interactionSource2;
                                final boolean z111111111112 = z6;
                                Function2<Composer, Integer, Unit> function3111111111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31118) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31118 & 3) != 2, i31118 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i31118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111, z111111111112, interactionSource1116, Modifier.INSTANCE, textFieldColors1117, shape1119, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape1119;
                                PaddingValues paddingValues111114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111119 = function26;
                                textFieldColors3 = textFieldColors1117;
                                function27 = function3111111111119;
                                paddingValues3 = paddingValues111114;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111118, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111110 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31111111111110;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors1118 = textFieldColorsColors;
                                final Shape shape11110 = shape3;
                                final boolean z111111111113 = z4;
                                final InteractionSource interactionSource1117 = interactionSource2;
                                final boolean z111111111114 = z6;
                                Function2<Composer, Integer, Unit> function31111111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i31118) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i31118 & 3) != 2, i31118 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i31118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111113, z111111111114, interactionSource1117, Modifier.INSTANCE, textFieldColors1118, shape11110, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11110;
                                PaddingValues paddingValues111115 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111112 = function26;
                                textFieldColors3 = textFieldColors1118;
                                function27 = function31111111111112;
                                paddingValues3 = paddingValues111115;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111113 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31111111111113;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text18 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType18 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached18 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda18 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31118) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31118 & 17) != 16, i31118 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i31118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda18;
                        }
                        int i31118 = i4 >> 9;
                        int i31119 = i28 << 21;
                        boolean z111111111115 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111114 = function24;
                        PaddingValues paddingValues111116 = paddingValues3;
                        boolean z111111111116 = z5;
                        ComposableLambda composableLambda19 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType18, text18, function11, attached18, composableLambda19, function30, function31, function29, function31111111111114, function25, function27, z111111111116, z, z111111111115, interactionSource, paddingValues111116, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31118) | (3670016 & i31118) | (i31119 & 29360128) | (i31119 & 234881024) | (i31119 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31118 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function31111111111114;
                        function16 = function25;
                        function20 = function27;
                        z8 = z111111111115;
                        paddingValues2 = paddingValues111116;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
                interactionSource2 = interactionSource;
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors1119 = textFieldColorsColors;
                                final Shape shape11111 = shape3;
                                final boolean z111111111117 = z4;
                                final InteractionSource interactionSource1118 = interactionSource2;
                                final boolean z111111111118 = z6;
                                Function2<Composer, Integer, Unit> function31111111111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311110) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311110 & 3) != 2, i311110 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i311110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111117, z111111111118, interactionSource1118, Modifier.INSTANCE, textFieldColors1119, shape11111, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11111;
                                PaddingValues paddingValues111117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111116 = function26;
                                textFieldColors3 = textFieldColors1119;
                                function27 = function31111111111116;
                                paddingValues3 = paddingValues111117;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111115, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111117 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function31111111111117;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors11110 = textFieldColorsColors;
                                final Shape shape11112 = shape3;
                                final boolean z111111111119 = z4;
                                final InteractionSource interactionSource1119 = interactionSource2;
                                final boolean z1111111111110 = z6;
                                Function2<Composer, Integer, Unit> function31111111111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311110) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311110 & 3) != 2, i311110 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i311110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111119, z1111111111110, interactionSource1119, Modifier.INSTANCE, textFieldColors11110, shape11112, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11112;
                                PaddingValues paddingValues111118 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function31111111111119 = function26;
                                textFieldColors3 = textFieldColors11110;
                                function27 = function31111111111119;
                                paddingValues3 = paddingValues111118;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111118, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311111111111110 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311111111111110;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text19 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType19 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached19 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda19 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311110) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311110 & 17) != 16, i311110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i311110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda19;
                        }
                        int i311110 = i4 >> 9;
                        int i311111 = i28 << 21;
                        boolean z1111111111111 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111 = function24;
                        PaddingValues paddingValues111119 = paddingValues3;
                        boolean z1111111111112 = z5;
                        ComposableLambda composableLambda110 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType19, text19, function11, attached19, composableLambda110, function30, function31, function29, function311111111111111, function25, function27, z1111111111112, z, z1111111111111, interactionSource, paddingValues111119, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i311110) | (3670016 & i311110) | (i311111 & 29360128) | (i311111 & 234881024) | (i311111 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i311110 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function311111111111111;
                        function16 = function25;
                        function20 = function27;
                        z8 = z1111111111111;
                        paddingValues2 = paddingValues111119;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11111 = textFieldColorsColors;
                            final Shape shape11113 = shape3;
                            final boolean z1111111111113 = z4;
                            final InteractionSource interactionSource11110 = interactionSource2;
                            final boolean z1111111111114 = z6;
                            Function2<Composer, Integer, Unit> function311111111111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311112) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311112 & 3) != 2, i311112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111113, z1111111111114, interactionSource11110, Modifier.INSTANCE, textFieldColors11111, shape11113, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape11113;
                            PaddingValues paddingValues1111110 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111113 = function26;
                            textFieldColors3 = textFieldColors11111;
                            function27 = function311111111111113;
                            paddingValues3 = paddingValues1111110;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111112, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111114 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function311111111111114;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11112 = textFieldColorsColors;
                            final Shape shape11114 = shape3;
                            final boolean z1111111111115 = z4;
                            final InteractionSource interactionSource11111 = interactionSource2;
                            final boolean z1111111111116 = z6;
                            Function2<Composer, Integer, Unit> function311111111111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311112) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311112 & 3) != 2, i311112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111115, z1111111111116, interactionSource11111, Modifier.INSTANCE, textFieldColors11112, shape11114, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape11114;
                            PaddingValues paddingValues1111111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111116 = function26;
                            textFieldColors3 = textFieldColors11112;
                            function27 = function311111111111116;
                            paddingValues3 = paddingValues1111111;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111115, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111117 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function311111111111117;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text110 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType110 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached110 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda110 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311112) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311112 & 17) != 16, i311112 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i311112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda110;
                    }
                    int i311112 = i4 >> 9;
                    int i311113 = i28 << 21;
                    boolean z1111111111117 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function311111111111118 = function24;
                    PaddingValues paddingValues1111112 = paddingValues3;
                    boolean z1111111111118 = z5;
                    ComposableLambda composableLambda111 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType110, text110, function11, attached110, composableLambda111, function30, function31, function29, function311111111111118, function25, function27, z1111111111118, z, z1111111111117, interactionSource, paddingValues1111112, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i311112) | (3670016 & i311112) | (i311113 & 29360128) | (i311113 & 234881024) | (i311113 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i311112 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function311111111111118;
                    function16 = function25;
                    function20 = function27;
                    z8 = z1111111111117;
                    paddingValues2 = paddingValues1111112;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 3072;
            z5 = z2;
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i3 & 32) != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    interactionSource2 = interactionSource;
                    if (composerStartRestartGroup.changed(interactionSource2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors11113 = textFieldColorsColors;
                                final Shape shape11115 = shape3;
                                final boolean z1111111111119 = z4;
                                final InteractionSource interactionSource11112 = interactionSource2;
                                final boolean z11111111111110 = z6;
                                Function2<Composer, Integer, Unit> function311111111111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311114) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311114 & 3) != 2, i311114 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i311114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111119, z11111111111110, interactionSource11112, Modifier.INSTANCE, textFieldColors11113, shape11115, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11115;
                                PaddingValues paddingValues1111113 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111110 = function26;
                                textFieldColors3 = textFieldColors11113;
                                function27 = function3111111111111110;
                                paddingValues3 = paddingValues1111113;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111119, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111111 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3111111111111111;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors11114 = textFieldColorsColors;
                                final Shape shape11116 = shape3;
                                final boolean z11111111111111 = z4;
                                final InteractionSource interactionSource11113 = interactionSource2;
                                final boolean z11111111111112 = z6;
                                Function2<Composer, Integer, Unit> function3111111111111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i311114) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i311114 & 3) != 2, i311114 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i311114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111, z11111111111112, interactionSource11113, Modifier.INSTANCE, textFieldColors11114, shape11116, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape11116;
                                PaddingValues paddingValues1111114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111113 = function26;
                                textFieldColors3 = textFieldColors11114;
                                function27 = function3111111111111113;
                                paddingValues3 = paddingValues1111114;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111112, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111114 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3111111111111114;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text111 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType111 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached111 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda111 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311114) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311114 & 17) != 16, i311114 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i311114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda111;
                        }
                        int i311114 = i4 >> 9;
                        int i311115 = i28 << 21;
                        boolean z11111111111113 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111115 = function24;
                        PaddingValues paddingValues1111115 = paddingValues3;
                        boolean z11111111111114 = z5;
                        ComposableLambda composableLambda112 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType111, text111, function11, attached111, composableLambda112, function30, function31, function29, function3111111111111115, function25, function27, z11111111111114, z, z11111111111113, interactionSource, paddingValues1111115, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i311114) | (3670016 & i311114) | (i311115 & 29360128) | (i311115 & 234881024) | (i311115 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i311114 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function3111111111111115;
                        function16 = function25;
                        function20 = function27;
                        z8 = z11111111111113;
                        paddingValues2 = paddingValues1111115;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11115 = textFieldColorsColors;
                            final Shape shape11117 = shape3;
                            final boolean z11111111111115 = z4;
                            final InteractionSource interactionSource11114 = interactionSource2;
                            final boolean z11111111111116 = z6;
                            Function2<Composer, Integer, Unit> function3111111111111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311116 & 3) != 2, i311116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111115, z11111111111116, interactionSource11114, Modifier.INSTANCE, textFieldColors11115, shape11117, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape11117;
                            PaddingValues paddingValues1111116 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111117 = function26;
                            textFieldColors3 = textFieldColors11115;
                            function27 = function3111111111111117;
                            paddingValues3 = paddingValues1111116;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111116, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111118 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111111111111118;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11116 = textFieldColorsColors;
                            final Shape shape11118 = shape3;
                            final boolean z11111111111117 = z4;
                            final InteractionSource interactionSource11115 = interactionSource2;
                            final boolean z11111111111118 = z6;
                            Function2<Composer, Integer, Unit> function3111111111111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311116 & 3) != 2, i311116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111117, z11111111111118, interactionSource11115, Modifier.INSTANCE, textFieldColors11116, shape11118, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape11118;
                            PaddingValues paddingValues1111117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111110 = function26;
                            textFieldColors3 = textFieldColors11116;
                            function27 = function31111111111111110;
                            paddingValues3 = paddingValues1111117;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111119, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111111 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111111111111;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text112 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType112 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached112 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda112 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311116) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311116 & 17) != 16, i311116 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i311116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda112;
                    }
                    int i311116 = i4 >> 9;
                    int i311117 = i28 << 21;
                    boolean z11111111111119 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111112 = function24;
                    PaddingValues paddingValues1111118 = paddingValues3;
                    boolean z111111111111110 = z5;
                    ComposableLambda composableLambda113 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType112, text112, function11, attached112, composableLambda113, function30, function31, function29, function31111111111111112, function25, function27, z111111111111110, z, z11111111111119, interactionSource, paddingValues1111118, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i311116) | (3670016 & i311116) | (i311117 & 29360128) | (i311117 & 234881024) | (i311117 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i311116 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function31111111111111112;
                    function16 = function25;
                    function20 = function27;
                    z8 = z11111111111119;
                    paddingValues2 = paddingValues1111118;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            interactionSource2 = interactionSource;
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function12)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11117 = textFieldColorsColors;
                            final Shape shape11119 = shape3;
                            final boolean z111111111111111 = z4;
                            final InteractionSource interactionSource11116 = interactionSource2;
                            final boolean z111111111111112 = z6;
                            Function2<Composer, Integer, Unit> function31111111111111113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311118) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311118 & 3) != 2, i311118 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111111, z111111111111112, interactionSource11116, Modifier.INSTANCE, textFieldColors11117, shape11119, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape11119;
                            PaddingValues paddingValues1111119 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111114 = function26;
                            textFieldColors3 = textFieldColors11117;
                            function27 = function31111111111111114;
                            paddingValues3 = paddingValues1111119;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111113, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111115 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111111111115;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors11118 = textFieldColorsColors;
                            final Shape shape111110 = shape3;
                            final boolean z111111111111113 = z4;
                            final InteractionSource interactionSource11117 = interactionSource2;
                            final boolean z111111111111114 = z6;
                            Function2<Composer, Integer, Unit> function31111111111111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i311118) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i311118 & 3) != 2, i311118 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i311118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111113, z111111111111114, interactionSource11117, Modifier.INSTANCE, textFieldColors11118, shape111110, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape111110;
                            PaddingValues paddingValues11111110 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111117 = function26;
                            textFieldColors3 = textFieldColors11118;
                            function27 = function31111111111111117;
                            paddingValues3 = paddingValues11111110;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111116, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111118 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111111111118;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text113 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType113 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached113 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda113 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i311118) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i311118 & 17) != 16, i311118 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i311118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda113;
                    }
                    int i311118 = i4 >> 9;
                    int i311119 = i28 << 21;
                    boolean z111111111111115 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111119 = function24;
                    PaddingValues paddingValues11111111 = paddingValues3;
                    boolean z111111111111116 = z5;
                    ComposableLambda composableLambda114 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType113, text113, function11, attached113, composableLambda114, function30, function31, function29, function31111111111111119, function25, function27, z111111111111116, z, z111111111111115, interactionSource, paddingValues11111111, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i311118) | (3670016 & i311118) | (i311119 & 29360128) | (i311119 & 234881024) | (i311119 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i311118 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function31111111111111119;
                    function16 = function25;
                    function20 = function27;
                    z8 = z111111111111115;
                    paddingValues2 = paddingValues11111111;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            if ((i2 & 24576) != 0) {
                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 65536) == 0) {
                    i32 = 524288;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            i29 = i3 & 131072;
            if (i29 != 0) {
                i28 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i28 |= i30;
            }
            if ((i3 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i31 = 67108864;
                } else {
                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i28 |= i31;
            }
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors11119 = textFieldColorsColors;
                        final Shape shape111111 = shape3;
                        final boolean z111111111111117 = z4;
                        final InteractionSource interactionSource11118 = interactionSource2;
                        final boolean z111111111111118 = z6;
                        Function2<Composer, Integer, Unit> function311111111111111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111110) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111110 & 3) != 2, i3111110 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i3111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111117, z111111111111118, interactionSource11118, Modifier.INSTANCE, textFieldColors11119, shape111111, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape111111;
                        PaddingValues paddingValues11111112 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111111 = function26;
                        textFieldColors3 = textFieldColors11119;
                        function27 = function311111111111111111;
                        paddingValues3 = paddingValues11111112;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111110, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111112 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111111111112;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                } else {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors111110 = textFieldColorsColors;
                        final Shape shape111112 = shape3;
                        final boolean z111111111111119 = z4;
                        final InteractionSource interactionSource11119 = interactionSource2;
                        final boolean z1111111111111110 = z6;
                        Function2<Composer, Integer, Unit> function311111111111111113 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111110) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111110 & 3) != 2, i3111110 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i3111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111119, z1111111111111110, interactionSource11119, Modifier.INSTANCE, textFieldColors111110, shape111112, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape111112;
                        PaddingValues paddingValues11111113 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111114 = function26;
                        textFieldColors3 = textFieldColors111110;
                        function27 = function311111111111111114;
                        paddingValues3 = paddingValues11111113;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111113, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111115 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111111111115;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((57344 & i4) == 16384);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z10) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text114 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType114 = TextFieldType.Filled;
                TextFieldLabelPosition.Attached attached114 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function28 == null) {
                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                    ComposableLambda composableLambdaRememberComposableLambda114 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111110) {
                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i3111110 & 17) != 16, i3111110 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1110058497, i3111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                            }
                            function28.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda114;
                }
                int i3111110 = i4 >> 9;
                int i3111111 = i28 << 21;
                boolean z1111111111111111 = z6;
                Function2<? super Composer, ? super Integer, Unit> function311111111111111116 = function24;
                PaddingValues paddingValues11111114 = paddingValues3;
                boolean z1111111111111112 = z5;
                ComposableLambda composableLambda115 = composableLambda;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(textFieldType114, text114, function11, attached114, composableLambda115, function30, function31, function29, function311111111111111116, function25, function27, z1111111111111112, z, z1111111111111111, interactionSource, paddingValues11111114, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3111110) | (3670016 & i3111110) | (i3111111 & 29360128) | (i3111111 & 234881024) | (i3111111 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3111110 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function18 = function28;
                function13 = function30;
                function14 = function31;
                function19 = function29;
                function15 = function311111111111111116;
                function16 = function25;
                function20 = function27;
                z8 = z1111111111111111;
                paddingValues2 = paddingValues11111114;
                textFieldColors2 = textFieldColors3;
                function17 = function2RememberComposableLambda;
                shape2 = shape5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function17 = function10;
                function18 = function12;
                z8 = z6;
                function19 = function6;
                function20 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 384;
        z4 = z;
        if ((i3 & 8) != 0) {
            if ((i & 3072) == 0) {
                z5 = z2;
                if (composerStartRestartGroup.changed(z5)) {
                    i6 = 2048;
                } else {
                    i6 = 1024;
                }
                i4 |= i6;
            }
            if ((i3 & 16) != 0) {
                i4 |= 24576;
            } else if ((i & 24576) == 0) {
                if (composerStartRestartGroup.changed(visualTransformation)) {
                    i7 = 16384;
                } else {
                    i7 = 8192;
                }
                i4 |= i7;
            }
            if ((i3 & 32) != 0) {
                if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                    interactionSource2 = interactionSource;
                    if (composerStartRestartGroup.changed(interactionSource2)) {
                        i8 = 131072;
                    } else {
                        i8 = 65536;
                    }
                    i4 |= i8;
                }
                i9 = i3 & 64;
                if (i9 != 0) {
                    i4 |= 1572864;
                    z6 = z3;
                } else {
                    z6 = z3;
                    if ((i & 1572864) == 0) {
                        if (composerStartRestartGroup.changed(z6)) {
                            i10 = 1048576;
                        } else {
                            i10 = 524288;
                        }
                        i4 |= i10;
                    }
                }
                i11 = i3 & 128;
                if (i11 != 0) {
                    i4 |= 12582912;
                    function12 = function3;
                } else {
                    function12 = function3;
                    if ((i & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function12)) {
                            i12 = 8388608;
                        } else {
                            i12 = 4194304;
                        }
                        i4 |= i12;
                    }
                }
                i13 = i3 & 256;
                if (i13 != 0) {
                    i4 |= 100663296;
                } else if ((i & 100663296) == 0) {
                    if (composerStartRestartGroup.changedInstance(function4)) {
                        i14 = 67108864;
                    } else {
                        i14 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i4 |= i14;
                }
                i15 = i3 & 512;
                if (i15 != 0) {
                    if ((i & 805306368) == 0) {
                        if (composerStartRestartGroup.changedInstance(function5)) {
                            i16 = GroupFlagsKt.HasMovableContentFlag;
                        } else {
                            i16 = GroupFlagsKt.IsMovableContentFlag;
                        }
                        i4 |= i16;
                    }
                    i17 = i3 & 1024;
                    if (i17 != 0) {
                        i18 = i2 | 6;
                    } else if ((i2 & 6) == 0) {
                        if (composerStartRestartGroup.changedInstance(function6)) {
                            i19 = 4;
                        } else {
                            i19 = 2;
                        }
                        i18 = i2 | i19;
                    } else {
                        i18 = i2;
                    }
                    i20 = i3 & 2048;
                    if (i20 != 0) {
                        i18 |= 48;
                    } else if ((i2 & 48) != 0) {
                        if (composerStartRestartGroup.changedInstance(function7)) {
                            i21 = 32;
                        } else {
                            i21 = 16;
                        }
                        i18 |= i21;
                    }
                    i22 = i18;
                    i23 = i3 & 4096;
                    if (i23 != 0) {
                        i24 = i22 | 384;
                    } else if ((i2 & 384) == 0) {
                        if (composerStartRestartGroup.changedInstance(function8)) {
                            i25 = 256;
                        } else {
                            i25 = 128;
                        }
                        i24 = i22 | i25;
                    } else {
                        i24 = i22;
                    }
                    i26 = i3 & 8192;
                    if (i26 != 0) {
                        i28 = i24 | 3072;
                    } else {
                        i27 = i24;
                        if ((i2 & 3072) == 0) {
                            i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                        } else {
                            i28 = i27;
                        }
                    }
                    if ((i2 & 24576) != 0) {
                        i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                    }
                    if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                        if ((i3 & 32768) == 0) {
                            i33 = 65536;
                        } else {
                            i33 = 65536;
                        }
                        i28 |= i33;
                    }
                    if ((i2 & 1572864) != 0) {
                        if ((i3 & 65536) == 0) {
                            i32 = 524288;
                        } else {
                            i32 = 524288;
                        }
                        i28 |= i32;
                    }
                    i29 = i3 & 131072;
                    if (i29 != 0) {
                        i28 |= 12582912;
                    } else if ((i2 & 12582912) == 0) {
                        if (composerStartRestartGroup.changedInstance(function10)) {
                            i30 = 8388608;
                        } else {
                            i30 = 4194304;
                        }
                        i28 |= i30;
                    }
                    if ((i3 & 262144) != 0) {
                        i28 |= 100663296;
                    } else if ((i2 & 100663296) == 0) {
                        if (composerStartRestartGroup.changed(this)) {
                            i31 = 67108864;
                        } else {
                            i31 = GroupFlagsKt.HasAuxSlotFlag;
                        }
                        i28 |= i31;
                    }
                    if ((i4 & 306783379) == 306783378) {
                        z7 = true;
                    } else {
                        z7 = true;
                    }
                    if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                        composerStartRestartGroup.startDefaults();
                        ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                        if ((i & 1) != 0) {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors111111 = textFieldColorsColors;
                                final Shape shape111113 = shape3;
                                final boolean z1111111111111113 = z4;
                                final InteractionSource interactionSource111110 = interactionSource2;
                                final boolean z1111111111111114 = z6;
                                Function2<Composer, Integer, Unit> function311111111111111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111112) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111112 & 3) != 2, i3111112 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111113, z1111111111111114, interactionSource111110, Modifier.INSTANCE, textFieldColors111111, shape111113, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape111113;
                                PaddingValues paddingValues11111115 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function311111111111111118 = function26;
                                textFieldColors3 = textFieldColors111111;
                                function27 = function311111111111111118;
                                paddingValues3 = paddingValues11111115;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111117, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function311111111111111119 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function311111111111111119;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        } else {
                            if (i9 != 0) {
                                z6 = false;
                            }
                            if (i11 != 0) {
                                function12 = null;
                            }
                            if (i13 != 0) {
                                function21 = null;
                            } else {
                                function21 = function4;
                            }
                            if (i15 != 0) {
                                function22 = null;
                            } else {
                                function22 = function5;
                            }
                            if (i17 != 0) {
                                function23 = null;
                            } else {
                                function23 = function6;
                            }
                            if (i20 != 0) {
                                function24 = null;
                            } else {
                                function24 = function7;
                            }
                            if (i23 != 0) {
                                function25 = null;
                            } else {
                                function25 = function8;
                            }
                            if (i26 != 0) {
                                function26 = null;
                            } else {
                                function26 = function9;
                            }
                            if ((i3 & 16384) != 0) {
                                shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                                i28 &= -57345;
                            } else {
                                shape3 = shape;
                            }
                            if ((i3 & 32768) != 0) {
                                textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                                i28 &= -458753;
                            } else {
                                textFieldColorsColors = textFieldColors;
                            }
                            if ((i3 & 65536) != 0) {
                                if (function12 == null) {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                } else {
                                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                                }
                                i28 &= -3670017;
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                            }
                            if (i29 != 0) {
                                final TextFieldColors textFieldColors111112 = textFieldColorsColors;
                                final Shape shape111114 = shape3;
                                final boolean z1111111111111115 = z4;
                                final InteractionSource interactionSource111111 = interactionSource2;
                                final boolean z1111111111111116 = z6;
                                Function2<Composer, Integer, Unit> function3111111111111111110 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                    @Override // kotlin.jvm.functions.Function2
                                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                        invoke(composer3, num.intValue());
                                        return Unit.INSTANCE;
                                    }

                                    public final void invoke(Composer composer3, int i3111112) {
                                        ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                        if (!composer3.shouldExecute((i3111112 & 3) != 2, i3111112 & 1)) {
                                            composer3.skipToGroupEnd();
                                            return;
                                        }
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventStart(417908150, i3111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                        }
                                        TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111115, z1111111111111116, interactionSource111111, Modifier.INSTANCE, textFieldColors111112, shape111114, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                        if (ComposerKt.isTraceInProgress()) {
                                            ComposerKt.traceEventEnd();
                                        }
                                    }
                                };
                                shape4 = shape111114;
                                PaddingValues paddingValues11111116 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111111111 = function26;
                                textFieldColors3 = textFieldColors111112;
                                function27 = function3111111111111111111;
                                paddingValues3 = paddingValues11111116;
                                function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111110, composerStartRestartGroup, 54);
                            } else {
                                shape4 = shape3;
                                Function2<? super Composer, ? super Integer, Unit> function3111111111111111112 = function26;
                                textFieldColors3 = textFieldColorsColors;
                                function27 = function3111111111111111112;
                                paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                                function2RememberComposableLambda = function10;
                            }
                            function28 = function12;
                            shape5 = shape4;
                            function29 = function23;
                            function30 = function21;
                            function31 = function22;
                        }
                        composerStartRestartGroup.endDefaults();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                        }
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                        if ((i4 & 14) == 4) {
                            z9 = true;
                        } else {
                            z9 = false;
                        }
                        z10 = z9 | ((57344 & i4) == 16384);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (!z10) {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        } else {
                            objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        String text115 = ((TransformedText) objRememberedValue).getText().getText();
                        TextFieldType textFieldType115 = TextFieldType.Filled;
                        TextFieldLabelPosition.Attached attached115 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                        if (function28 == null) {
                            composerStartRestartGroup.startReplaceGroup(-1353131191);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = null;
                        } else {
                            composerStartRestartGroup.startReplaceGroup(-1353131190);
                            ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                            ComposableLambda composableLambdaRememberComposableLambda115 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                                @Override // kotlin.jvm.functions.Function3
                                public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                    invoke(textFieldLabelScope, composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111112) {
                                    ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111112 & 17) != 16, i3111112 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(1110058497, i3111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                    }
                                    function28.invoke(composer3, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            }, composerStartRestartGroup, 54);
                            composerStartRestartGroup.endReplaceGroup();
                            composableLambda = composableLambdaRememberComposableLambda115;
                        }
                        int i3111112 = i4 >> 9;
                        int i3111113 = i28 << 21;
                        boolean z1111111111111117 = z6;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111111113 = function24;
                        PaddingValues paddingValues11111117 = paddingValues3;
                        boolean z1111111111111118 = z5;
                        ComposableLambda composableLambda116 = composableLambda;
                        composer2 = composerStartRestartGroup;
                        TextFieldImplKt.CommonDecorationBox(textFieldType115, text115, function11, attached115, composableLambda116, function30, function31, function29, function3111111111111111113, function25, function27, z1111111111111118, z, z1111111111111117, interactionSource, paddingValues11111117, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3111112) | (3670016 & i3111112) | (i3111113 & 29360128) | (i3111113 & 234881024) | (i3111113 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3111112 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        function18 = function28;
                        function13 = function30;
                        function14 = function31;
                        function19 = function29;
                        function15 = function3111111111111111113;
                        function16 = function25;
                        function20 = function27;
                        z8 = z1111111111111117;
                        paddingValues2 = paddingValues11111117;
                        textFieldColors2 = textFieldColors3;
                        function17 = function2RememberComposableLambda;
                        shape2 = shape5;
                    } else {
                        composer2 = composerStartRestartGroup;
                        composer2.skipToGroupEnd();
                        function13 = function4;
                        function14 = function5;
                        function15 = function7;
                        function16 = function8;
                        shape2 = shape;
                        textFieldColors2 = textFieldColors;
                        paddingValues2 = paddingValues;
                        function17 = function10;
                        function18 = function12;
                        z8 = z6;
                        function19 = function6;
                        function20 = function9;
                    }
                    scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        });
                    }
                }
                i4 |= 805306368;
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors111113 = textFieldColorsColors;
                            final Shape shape111115 = shape3;
                            final boolean z1111111111111119 = z4;
                            final InteractionSource interactionSource111112 = interactionSource2;
                            final boolean z11111111111111110 = z6;
                            Function2<Composer, Integer, Unit> function3111111111111111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111114) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111114 & 3) != 2, i3111114 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111119, z11111111111111110, interactionSource111112, Modifier.INSTANCE, textFieldColors111113, shape111115, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape111115;
                            PaddingValues paddingValues11111118 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111111115 = function26;
                            textFieldColors3 = textFieldColors111113;
                            function27 = function3111111111111111115;
                            paddingValues3 = paddingValues11111118;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111114, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111111116 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111111111111111116;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors111114 = textFieldColorsColors;
                            final Shape shape111116 = shape3;
                            final boolean z11111111111111111 = z4;
                            final InteractionSource interactionSource111113 = interactionSource2;
                            final boolean z11111111111111112 = z6;
                            Function2<Composer, Integer, Unit> function3111111111111111117 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111114) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111114 & 3) != 2, i3111114 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111111, z11111111111111112, interactionSource111113, Modifier.INSTANCE, textFieldColors111114, shape111116, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape111116;
                            PaddingValues paddingValues11111119 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111111118 = function26;
                            textFieldColors3 = textFieldColors111114;
                            function27 = function3111111111111111118;
                            paddingValues3 = paddingValues11111119;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111117, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111111119 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111111111111111119;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text116 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType116 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached116 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda116 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111114) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111114 & 17) != 16, i3111114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i3111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda116;
                    }
                    int i3111114 = i4 >> 9;
                    int i3111115 = i28 << 21;
                    boolean z11111111111111113 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111111110 = function24;
                    PaddingValues paddingValues111111110 = paddingValues3;
                    boolean z11111111111111114 = z5;
                    ComposableLambda composableLambda117 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType116, text116, function11, attached116, composableLambda117, function30, function31, function29, function31111111111111111110, function25, function27, z11111111111111114, z, z11111111111111113, interactionSource, paddingValues111111110, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3111114) | (3670016 & i3111114) | (i3111115 & 29360128) | (i3111115 & 234881024) | (i3111115 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3111114 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function31111111111111111110;
                    function16 = function25;
                    function20 = function27;
                    z8 = z11111111111111113;
                    paddingValues2 = paddingValues111111110;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            interactionSource2 = interactionSource;
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function12)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors111115 = textFieldColorsColors;
                            final Shape shape111117 = shape3;
                            final boolean z11111111111111115 = z4;
                            final InteractionSource interactionSource111114 = interactionSource2;
                            final boolean z11111111111111116 = z6;
                            Function2<Composer, Integer, Unit> function31111111111111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111116 & 3) != 2, i3111116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111115, z11111111111111116, interactionSource111114, Modifier.INSTANCE, textFieldColors111115, shape111117, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape111117;
                            PaddingValues paddingValues111111111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111111112 = function26;
                            textFieldColors3 = textFieldColors111115;
                            function27 = function31111111111111111112;
                            paddingValues3 = paddingValues111111111;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111111, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111111113 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111111111111113;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors111116 = textFieldColorsColors;
                            final Shape shape111118 = shape3;
                            final boolean z11111111111111117 = z4;
                            final InteractionSource interactionSource111115 = interactionSource2;
                            final boolean z11111111111111118 = z6;
                            Function2<Composer, Integer, Unit> function31111111111111111114 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i3111116) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i3111116 & 3) != 2, i3111116 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i3111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111117, z11111111111111118, interactionSource111115, Modifier.INSTANCE, textFieldColors111116, shape111118, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape111118;
                            PaddingValues paddingValues111111112 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111111115 = function26;
                            textFieldColors3 = textFieldColors111116;
                            function27 = function31111111111111111115;
                            paddingValues3 = paddingValues111111112;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111114, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function31111111111111111116 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function31111111111111111116;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text117 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType117 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached117 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda117 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111116) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111116 & 17) != 16, i3111116 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i3111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda117;
                    }
                    int i3111116 = i4 >> 9;
                    int i3111117 = i28 << 21;
                    boolean z11111111111111119 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111111117 = function24;
                    PaddingValues paddingValues111111113 = paddingValues3;
                    boolean z111111111111111110 = z5;
                    ComposableLambda composableLambda118 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType117, text117, function11, attached117, composableLambda118, function30, function31, function29, function31111111111111111117, function25, function27, z111111111111111110, z, z11111111111111119, interactionSource, paddingValues111111113, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3111116) | (3670016 & i3111116) | (i3111117 & 29360128) | (i3111117 & 234881024) | (i3111117 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3111116 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function31111111111111111117;
                    function16 = function25;
                    function20 = function27;
                    z8 = z11111111111111119;
                    paddingValues2 = paddingValues111111113;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            if ((i2 & 24576) != 0) {
                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 65536) == 0) {
                    i32 = 524288;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            i29 = i3 & 131072;
            if (i29 != 0) {
                i28 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i28 |= i30;
            }
            if ((i3 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i31 = 67108864;
                } else {
                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i28 |= i31;
            }
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors111117 = textFieldColorsColors;
                        final Shape shape111119 = shape3;
                        final boolean z111111111111111111 = z4;
                        final InteractionSource interactionSource111116 = interactionSource2;
                        final boolean z111111111111111112 = z6;
                        Function2<Composer, Integer, Unit> function31111111111111111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111118) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111118 & 3) != 2, i3111118 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i3111118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111111111, z111111111111111112, interactionSource111116, Modifier.INSTANCE, textFieldColors111117, shape111119, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape111119;
                        PaddingValues paddingValues111111114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111111119 = function26;
                        textFieldColors3 = textFieldColors111117;
                        function27 = function31111111111111111119;
                        paddingValues3 = paddingValues111111114;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111118, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111111110 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111111111111110;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                } else {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors111118 = textFieldColorsColors;
                        final Shape shape1111110 = shape3;
                        final boolean z111111111111111113 = z4;
                        final InteractionSource interactionSource111117 = interactionSource2;
                        final boolean z111111111111111114 = z6;
                        Function2<Composer, Integer, Unit> function311111111111111111111 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i3111118) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i3111118 & 3) != 2, i3111118 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i3111118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111111113, z111111111111111114, interactionSource111117, Modifier.INSTANCE, textFieldColors111118, shape1111110, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1111110;
                        PaddingValues paddingValues111111115 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111111112 = function26;
                        textFieldColors3 = textFieldColors111118;
                        function27 = function311111111111111111112;
                        paddingValues3 = paddingValues111111115;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111111111, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function311111111111111111113 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function311111111111111111113;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((57344 & i4) == 16384);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z10) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text118 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType118 = TextFieldType.Filled;
                TextFieldLabelPosition.Attached attached118 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function28 == null) {
                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                    ComposableLambda composableLambdaRememberComposableLambda118 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i3111118) {
                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i3111118 & 17) != 16, i3111118 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1110058497, i3111118, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                            }
                            function28.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda118;
                }
                int i3111118 = i4 >> 9;
                int i3111119 = i28 << 21;
                boolean z111111111111111115 = z6;
                Function2<? super Composer, ? super Integer, Unit> function311111111111111111114 = function24;
                PaddingValues paddingValues111111116 = paddingValues3;
                boolean z111111111111111116 = z5;
                ComposableLambda composableLambda119 = composableLambda;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(textFieldType118, text118, function11, attached118, composableLambda119, function30, function31, function29, function311111111111111111114, function25, function27, z111111111111111116, z, z111111111111111115, interactionSource, paddingValues111111116, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i3111118) | (3670016 & i3111118) | (i3111119 & 29360128) | (i3111119 & 234881024) | (i3111119 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i3111118 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function18 = function28;
                function13 = function30;
                function14 = function31;
                function19 = function29;
                function15 = function311111111111111111114;
                function16 = function25;
                function20 = function27;
                z8 = z111111111111111115;
                paddingValues2 = paddingValues111111116;
                textFieldColors2 = textFieldColors3;
                function17 = function2RememberComposableLambda;
                shape2 = shape5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function17 = function10;
                function18 = function12;
                z8 = z6;
                function19 = function6;
                function20 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 3072;
        z5 = z2;
        if ((i3 & 16) != 0) {
            i4 |= 24576;
        } else if ((i & 24576) == 0) {
            if (composerStartRestartGroup.changed(visualTransformation)) {
                i7 = 16384;
            } else {
                i7 = 8192;
            }
            i4 |= i7;
        }
        if ((i3 & 32) != 0) {
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                interactionSource2 = interactionSource;
                if (composerStartRestartGroup.changed(interactionSource2)) {
                    i8 = 131072;
                } else {
                    i8 = 65536;
                }
                i4 |= i8;
            }
            i9 = i3 & 64;
            if (i9 != 0) {
                i4 |= 1572864;
                z6 = z3;
            } else {
                z6 = z3;
                if ((i & 1572864) == 0) {
                    if (composerStartRestartGroup.changed(z6)) {
                        i10 = 1048576;
                    } else {
                        i10 = 524288;
                    }
                    i4 |= i10;
                }
            }
            i11 = i3 & 128;
            if (i11 != 0) {
                i4 |= 12582912;
                function12 = function3;
            } else {
                function12 = function3;
                if ((i & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function12)) {
                        i12 = 8388608;
                    } else {
                        i12 = 4194304;
                    }
                    i4 |= i12;
                }
            }
            i13 = i3 & 256;
            if (i13 != 0) {
                i4 |= 100663296;
            } else if ((i & 100663296) == 0) {
                if (composerStartRestartGroup.changedInstance(function4)) {
                    i14 = 67108864;
                } else {
                    i14 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i4 |= i14;
            }
            i15 = i3 & 512;
            if (i15 != 0) {
                if ((i & 805306368) == 0) {
                    if (composerStartRestartGroup.changedInstance(function5)) {
                        i16 = GroupFlagsKt.HasMovableContentFlag;
                    } else {
                        i16 = GroupFlagsKt.IsMovableContentFlag;
                    }
                    i4 |= i16;
                }
                i17 = i3 & 1024;
                if (i17 != 0) {
                    i18 = i2 | 6;
                } else if ((i2 & 6) == 0) {
                    if (composerStartRestartGroup.changedInstance(function6)) {
                        i19 = 4;
                    } else {
                        i19 = 2;
                    }
                    i18 = i2 | i19;
                } else {
                    i18 = i2;
                }
                i20 = i3 & 2048;
                if (i20 != 0) {
                    i18 |= 48;
                } else if ((i2 & 48) != 0) {
                    if (composerStartRestartGroup.changedInstance(function7)) {
                        i21 = 32;
                    } else {
                        i21 = 16;
                    }
                    i18 |= i21;
                }
                i22 = i18;
                i23 = i3 & 4096;
                if (i23 != 0) {
                    i24 = i22 | 384;
                } else if ((i2 & 384) == 0) {
                    if (composerStartRestartGroup.changedInstance(function8)) {
                        i25 = 256;
                    } else {
                        i25 = 128;
                    }
                    i24 = i22 | i25;
                } else {
                    i24 = i22;
                }
                i26 = i3 & 8192;
                if (i26 != 0) {
                    i28 = i24 | 3072;
                } else {
                    i27 = i24;
                    if ((i2 & 3072) == 0) {
                        i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                    } else {
                        i28 = i27;
                    }
                }
                if ((i2 & 24576) != 0) {
                    i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
                }
                if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                    if ((i3 & 32768) == 0) {
                        i33 = 65536;
                    } else {
                        i33 = 65536;
                    }
                    i28 |= i33;
                }
                if ((i2 & 1572864) != 0) {
                    if ((i3 & 65536) == 0) {
                        i32 = 524288;
                    } else {
                        i32 = 524288;
                    }
                    i28 |= i32;
                }
                i29 = i3 & 131072;
                if (i29 != 0) {
                    i28 |= 12582912;
                } else if ((i2 & 12582912) == 0) {
                    if (composerStartRestartGroup.changedInstance(function10)) {
                        i30 = 8388608;
                    } else {
                        i30 = 4194304;
                    }
                    i28 |= i30;
                }
                if ((i3 & 262144) != 0) {
                    i28 |= 100663296;
                } else if ((i2 & 100663296) == 0) {
                    if (composerStartRestartGroup.changed(this)) {
                        i31 = 67108864;
                    } else {
                        i31 = GroupFlagsKt.HasAuxSlotFlag;
                    }
                    i28 |= i31;
                }
                if ((i4 & 306783379) == 306783378) {
                    z7 = true;
                } else {
                    z7 = true;
                }
                if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                    composerStartRestartGroup.startDefaults();
                    ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                    if ((i & 1) != 0) {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors111119 = textFieldColorsColors;
                            final Shape shape1111111 = shape3;
                            final boolean z111111111111111117 = z4;
                            final InteractionSource interactionSource111118 = interactionSource2;
                            final boolean z111111111111111118 = z6;
                            Function2<Composer, Integer, Unit> function311111111111111111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111110) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111110 & 3) != 2, i31111110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111111117, z111111111111111118, interactionSource111118, Modifier.INSTANCE, textFieldColors111119, shape1111111, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1111111;
                            PaddingValues paddingValues111111117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111111111116 = function26;
                            textFieldColors3 = textFieldColors111119;
                            function27 = function311111111111111111116;
                            paddingValues3 = paddingValues111111117;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111111115, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111111111117 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function311111111111111111117;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    } else {
                        if (i9 != 0) {
                            z6 = false;
                        }
                        if (i11 != 0) {
                            function12 = null;
                        }
                        if (i13 != 0) {
                            function21 = null;
                        } else {
                            function21 = function4;
                        }
                        if (i15 != 0) {
                            function22 = null;
                        } else {
                            function22 = function5;
                        }
                        if (i17 != 0) {
                            function23 = null;
                        } else {
                            function23 = function6;
                        }
                        if (i20 != 0) {
                            function24 = null;
                        } else {
                            function24 = function7;
                        }
                        if (i23 != 0) {
                            function25 = null;
                        } else {
                            function25 = function8;
                        }
                        if (i26 != 0) {
                            function26 = null;
                        } else {
                            function26 = function9;
                        }
                        if ((i3 & 16384) != 0) {
                            shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                            i28 &= -57345;
                        } else {
                            shape3 = shape;
                        }
                        if ((i3 & 32768) != 0) {
                            textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                            i28 &= -458753;
                        } else {
                            textFieldColorsColors = textFieldColors;
                        }
                        if ((i3 & 65536) != 0) {
                            if (function12 == null) {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            } else {
                                paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                            }
                            i28 &= -3670017;
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                        }
                        if (i29 != 0) {
                            final TextFieldColors textFieldColors1111110 = textFieldColorsColors;
                            final Shape shape1111112 = shape3;
                            final boolean z111111111111111119 = z4;
                            final InteractionSource interactionSource111119 = interactionSource2;
                            final boolean z1111111111111111110 = z6;
                            Function2<Composer, Integer, Unit> function311111111111111111118 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                                @Override // kotlin.jvm.functions.Function2
                                public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                    invoke(composer3, num.intValue());
                                    return Unit.INSTANCE;
                                }

                                public final void invoke(Composer composer3, int i31111110) {
                                    ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                    if (!composer3.shouldExecute((i31111110 & 3) != 2, i31111110 & 1)) {
                                        composer3.skipToGroupEnd();
                                        return;
                                    }
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventStart(417908150, i31111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                    }
                                    TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z111111111111111119, z1111111111111111110, interactionSource111119, Modifier.INSTANCE, textFieldColors1111110, shape1111112, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                    if (ComposerKt.isTraceInProgress()) {
                                        ComposerKt.traceEventEnd();
                                    }
                                }
                            };
                            shape4 = shape1111112;
                            PaddingValues paddingValues111111118 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            Function2<? super Composer, ? super Integer, Unit> function311111111111111111119 = function26;
                            textFieldColors3 = textFieldColors1111110;
                            function27 = function311111111111111111119;
                            paddingValues3 = paddingValues111111118;
                            function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function311111111111111111118, composerStartRestartGroup, 54);
                        } else {
                            shape4 = shape3;
                            Function2<? super Composer, ? super Integer, Unit> function3111111111111111111110 = function26;
                            textFieldColors3 = textFieldColorsColors;
                            function27 = function3111111111111111111110;
                            paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                            function2RememberComposableLambda = function10;
                        }
                        function28 = function12;
                        shape5 = shape4;
                        function29 = function23;
                        function30 = function21;
                        function31 = function22;
                    }
                    composerStartRestartGroup.endDefaults();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                    }
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                    if ((i4 & 14) == 4) {
                        z9 = true;
                    } else {
                        z9 = false;
                    }
                    z10 = z9 | ((57344 & i4) == 16384);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (!z10) {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    String text119 = ((TransformedText) objRememberedValue).getText().getText();
                    TextFieldType textFieldType119 = TextFieldType.Filled;
                    TextFieldLabelPosition.Attached attached119 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                    if (function28 == null) {
                        composerStartRestartGroup.startReplaceGroup(-1353131191);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = null;
                    } else {
                        composerStartRestartGroup.startReplaceGroup(-1353131190);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                        ComposableLambda composableLambdaRememberComposableLambda119 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                            @Override // kotlin.jvm.functions.Function3
                            public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                                invoke(textFieldLabelScope, composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111110) {
                                ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111110 & 17) != 16, i31111110 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(1110058497, i31111110, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                                }
                                function28.invoke(composer3, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        }, composerStartRestartGroup, 54);
                        composerStartRestartGroup.endReplaceGroup();
                        composableLambda = composableLambdaRememberComposableLambda119;
                    }
                    int i31111110 = i4 >> 9;
                    int i31111111 = i28 << 21;
                    boolean z1111111111111111111 = z6;
                    Function2<? super Composer, ? super Integer, Unit> function3111111111111111111111 = function24;
                    PaddingValues paddingValues111111119 = paddingValues3;
                    boolean z1111111111111111112 = z5;
                    ComposableLambda composableLambda1110 = composableLambda;
                    composer2 = composerStartRestartGroup;
                    TextFieldImplKt.CommonDecorationBox(textFieldType119, text119, function11, attached119, composableLambda1110, function30, function31, function29, function3111111111111111111111, function25, function27, z1111111111111111112, z, z1111111111111111111, interactionSource, paddingValues111111119, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31111110) | (3670016 & i31111110) | (i31111111 & 29360128) | (i31111111 & 234881024) | (i31111111 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31111110 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    function18 = function28;
                    function13 = function30;
                    function14 = function31;
                    function19 = function29;
                    function15 = function3111111111111111111111;
                    function16 = function25;
                    function20 = function27;
                    z8 = z1111111111111111111;
                    paddingValues2 = paddingValues111111119;
                    textFieldColors2 = textFieldColors3;
                    function17 = function2RememberComposableLambda;
                    shape2 = shape5;
                } else {
                    composer2 = composerStartRestartGroup;
                    composer2.skipToGroupEnd();
                    function13 = function4;
                    function14 = function5;
                    function15 = function7;
                    function16 = function8;
                    shape2 = shape;
                    textFieldColors2 = textFieldColors;
                    paddingValues2 = paddingValues;
                    function17 = function10;
                    function18 = function12;
                    z8 = z6;
                    function19 = function6;
                    function20 = function9;
                }
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    });
                }
            }
            i4 |= 805306368;
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            if ((i2 & 24576) != 0) {
                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 65536) == 0) {
                    i32 = 524288;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            i29 = i3 & 131072;
            if (i29 != 0) {
                i28 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i28 |= i30;
            }
            if ((i3 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i31 = 67108864;
                } else {
                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i28 |= i31;
            }
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1111111 = textFieldColorsColors;
                        final Shape shape1111113 = shape3;
                        final boolean z1111111111111111113 = z4;
                        final InteractionSource interactionSource1111110 = interactionSource2;
                        final boolean z1111111111111111114 = z6;
                        Function2<Composer, Integer, Unit> function3111111111111111111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111112) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111112 & 3) != 2, i31111112 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111111113, z1111111111111111114, interactionSource1111110, Modifier.INSTANCE, textFieldColors1111111, shape1111113, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1111113;
                        PaddingValues paddingValues1111111110 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111111111113 = function26;
                        textFieldColors3 = textFieldColors1111111;
                        function27 = function3111111111111111111113;
                        paddingValues3 = paddingValues1111111110;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111111112, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111111111114 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function3111111111111111111114;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                } else {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1111112 = textFieldColorsColors;
                        final Shape shape1111114 = shape3;
                        final boolean z1111111111111111115 = z4;
                        final InteractionSource interactionSource1111111 = interactionSource2;
                        final boolean z1111111111111111116 = z6;
                        Function2<Composer, Integer, Unit> function3111111111111111111115 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111112) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111112 & 3) != 2, i31111112 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111111115, z1111111111111111116, interactionSource1111111, Modifier.INSTANCE, textFieldColors1111112, shape1111114, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1111114;
                        PaddingValues paddingValues1111111111 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111111111116 = function26;
                        textFieldColors3 = textFieldColors1111112;
                        function27 = function3111111111111111111116;
                        paddingValues3 = paddingValues1111111111;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111111115, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function3111111111111111111117 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function3111111111111111111117;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((57344 & i4) == 16384);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z10) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text1110 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType1110 = TextFieldType.Filled;
                TextFieldLabelPosition.Attached attached1110 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function28 == null) {
                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                    ComposableLambda composableLambdaRememberComposableLambda1110 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111112) {
                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111112 & 17) != 16, i31111112 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1110058497, i31111112, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                            }
                            function28.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1110;
                }
                int i31111112 = i4 >> 9;
                int i31111113 = i28 << 21;
                boolean z1111111111111111117 = z6;
                Function2<? super Composer, ? super Integer, Unit> function3111111111111111111118 = function24;
                PaddingValues paddingValues1111111112 = paddingValues3;
                boolean z1111111111111111118 = z5;
                ComposableLambda composableLambda1111 = composableLambda;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(textFieldType1110, text1110, function11, attached1110, composableLambda1111, function30, function31, function29, function3111111111111111111118, function25, function27, z1111111111111111118, z, z1111111111111111117, interactionSource, paddingValues1111111112, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31111112) | (3670016 & i31111112) | (i31111113 & 29360128) | (i31111113 & 234881024) | (i31111113 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31111112 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function18 = function28;
                function13 = function30;
                function14 = function31;
                function19 = function29;
                function15 = function3111111111111111111118;
                function16 = function25;
                function20 = function27;
                z8 = z1111111111111111117;
                paddingValues2 = paddingValues1111111112;
                textFieldColors2 = textFieldColors3;
                function17 = function2RememberComposableLambda;
                shape2 = shape5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function17 = function10;
                function18 = function12;
                z8 = z6;
                function19 = function6;
                function20 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
        interactionSource2 = interactionSource;
        i9 = i3 & 64;
        if (i9 != 0) {
            i4 |= 1572864;
            z6 = z3;
        } else {
            z6 = z3;
            if ((i & 1572864) == 0) {
                if (composerStartRestartGroup.changed(z6)) {
                    i10 = 1048576;
                } else {
                    i10 = 524288;
                }
                i4 |= i10;
            }
        }
        i11 = i3 & 128;
        if (i11 != 0) {
            i4 |= 12582912;
            function12 = function3;
        } else {
            function12 = function3;
            if ((i & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function12)) {
                    i12 = 8388608;
                } else {
                    i12 = 4194304;
                }
                i4 |= i12;
            }
        }
        i13 = i3 & 256;
        if (i13 != 0) {
            i4 |= 100663296;
        } else if ((i & 100663296) == 0) {
            if (composerStartRestartGroup.changedInstance(function4)) {
                i14 = 67108864;
            } else {
                i14 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i4 |= i14;
        }
        i15 = i3 & 512;
        if (i15 != 0) {
            if ((i & 805306368) == 0) {
                if (composerStartRestartGroup.changedInstance(function5)) {
                    i16 = GroupFlagsKt.HasMovableContentFlag;
                } else {
                    i16 = GroupFlagsKt.IsMovableContentFlag;
                }
                i4 |= i16;
            }
            i17 = i3 & 1024;
            if (i17 != 0) {
                i18 = i2 | 6;
            } else if ((i2 & 6) == 0) {
                if (composerStartRestartGroup.changedInstance(function6)) {
                    i19 = 4;
                } else {
                    i19 = 2;
                }
                i18 = i2 | i19;
            } else {
                i18 = i2;
            }
            i20 = i3 & 2048;
            if (i20 != 0) {
                i18 |= 48;
            } else if ((i2 & 48) != 0) {
                if (composerStartRestartGroup.changedInstance(function7)) {
                    i21 = 32;
                } else {
                    i21 = 16;
                }
                i18 |= i21;
            }
            i22 = i18;
            i23 = i3 & 4096;
            if (i23 != 0) {
                i24 = i22 | 384;
            } else if ((i2 & 384) == 0) {
                if (composerStartRestartGroup.changedInstance(function8)) {
                    i25 = 256;
                } else {
                    i25 = 128;
                }
                i24 = i22 | i25;
            } else {
                i24 = i22;
            }
            i26 = i3 & 8192;
            if (i26 != 0) {
                i28 = i24 | 3072;
            } else {
                i27 = i24;
                if ((i2 & 3072) == 0) {
                    i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
                } else {
                    i28 = i27;
                }
            }
            if ((i2 & 24576) != 0) {
                i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
            }
            if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
                if ((i3 & 32768) == 0) {
                    i33 = 65536;
                } else {
                    i33 = 65536;
                }
                i28 |= i33;
            }
            if ((i2 & 1572864) != 0) {
                if ((i3 & 65536) == 0) {
                    i32 = 524288;
                } else {
                    i32 = 524288;
                }
                i28 |= i32;
            }
            i29 = i3 & 131072;
            if (i29 != 0) {
                i28 |= 12582912;
            } else if ((i2 & 12582912) == 0) {
                if (composerStartRestartGroup.changedInstance(function10)) {
                    i30 = 8388608;
                } else {
                    i30 = 4194304;
                }
                i28 |= i30;
            }
            if ((i3 & 262144) != 0) {
                i28 |= 100663296;
            } else if ((i2 & 100663296) == 0) {
                if (composerStartRestartGroup.changed(this)) {
                    i31 = 67108864;
                } else {
                    i31 = GroupFlagsKt.HasAuxSlotFlag;
                }
                i28 |= i31;
            }
            if ((i4 & 306783379) == 306783378) {
                z7 = true;
            } else {
                z7 = true;
            }
            if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
                composerStartRestartGroup.startDefaults();
                ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
                if ((i & 1) != 0) {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1111113 = textFieldColorsColors;
                        final Shape shape1111115 = shape3;
                        final boolean z1111111111111111119 = z4;
                        final InteractionSource interactionSource1111112 = interactionSource2;
                        final boolean z11111111111111111110 = z6;
                        Function2<Composer, Integer, Unit> function3111111111111111111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111114) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111114 & 3) != 2, i31111114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z1111111111111111119, z11111111111111111110, interactionSource1111112, Modifier.INSTANCE, textFieldColors1111113, shape1111115, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1111115;
                        PaddingValues paddingValues1111111113 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111111111110 = function26;
                        textFieldColors3 = textFieldColors1111113;
                        function27 = function31111111111111111111110;
                        paddingValues3 = paddingValues1111111113;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function3111111111111111111119, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111111111111 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function31111111111111111111111;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                } else {
                    if (i9 != 0) {
                        z6 = false;
                    }
                    if (i11 != 0) {
                        function12 = null;
                    }
                    if (i13 != 0) {
                        function21 = null;
                    } else {
                        function21 = function4;
                    }
                    if (i15 != 0) {
                        function22 = null;
                    } else {
                        function22 = function5;
                    }
                    if (i17 != 0) {
                        function23 = null;
                    } else {
                        function23 = function6;
                    }
                    if (i20 != 0) {
                        function24 = null;
                    } else {
                        function24 = function7;
                    }
                    if (i23 != 0) {
                        function25 = null;
                    } else {
                        function25 = function8;
                    }
                    if (i26 != 0) {
                        function26 = null;
                    } else {
                        function26 = function9;
                    }
                    if ((i3 & 16384) != 0) {
                        shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                        i28 &= -57345;
                    } else {
                        shape3 = shape;
                    }
                    if ((i3 & 32768) != 0) {
                        textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                        i28 &= -458753;
                    } else {
                        textFieldColorsColors = textFieldColors;
                    }
                    if ((i3 & 65536) != 0) {
                        if (function12 == null) {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        } else {
                            paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                        }
                        i28 &= -3670017;
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                    }
                    if (i29 != 0) {
                        final TextFieldColors textFieldColors1111114 = textFieldColorsColors;
                        final Shape shape1111116 = shape3;
                        final boolean z11111111111111111111 = z4;
                        final InteractionSource interactionSource1111113 = interactionSource2;
                        final boolean z11111111111111111112 = z6;
                        Function2<Composer, Integer, Unit> function31111111111111111111112 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                                invoke(composer3, num.intValue());
                                return Unit.INSTANCE;
                            }

                            public final void invoke(Composer composer3, int i31111114) {
                                ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                                if (!composer3.shouldExecute((i31111114 & 3) != 2, i31111114 & 1)) {
                                    composer3.skipToGroupEnd();
                                    return;
                                }
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventStart(417908150, i31111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                                }
                                TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111111111, z11111111111111111112, interactionSource1111113, Modifier.INSTANCE, textFieldColors1111114, shape1111116, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                                if (ComposerKt.isTraceInProgress()) {
                                    ComposerKt.traceEventEnd();
                                }
                            }
                        };
                        shape4 = shape1111116;
                        PaddingValues paddingValues1111111114 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111111111113 = function26;
                        textFieldColors3 = textFieldColors1111114;
                        function27 = function31111111111111111111113;
                        paddingValues3 = paddingValues1111111114;
                        function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111111112, composerStartRestartGroup, 54);
                    } else {
                        shape4 = shape3;
                        Function2<? super Composer, ? super Integer, Unit> function31111111111111111111114 = function26;
                        textFieldColors3 = textFieldColorsColors;
                        function27 = function31111111111111111111114;
                        paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                        function2RememberComposableLambda = function10;
                    }
                    function28 = function12;
                    shape5 = shape4;
                    function29 = function23;
                    function30 = function21;
                    function31 = function22;
                }
                composerStartRestartGroup.endDefaults();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
                }
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
                if ((i4 & 14) == 4) {
                    z9 = true;
                } else {
                    z9 = false;
                }
                z10 = z9 | ((57344 & i4) == 16384);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (!z10) {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                String text1111 = ((TransformedText) objRememberedValue).getText().getText();
                TextFieldType textFieldType1111 = TextFieldType.Filled;
                TextFieldLabelPosition.Attached attached1111 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
                if (function28 == null) {
                    composerStartRestartGroup.startReplaceGroup(-1353131191);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = null;
                } else {
                    composerStartRestartGroup.startReplaceGroup(-1353131190);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                    ComposableLambda composableLambdaRememberComposableLambda1111 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                        @Override // kotlin.jvm.functions.Function3
                        public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                            invoke(textFieldLabelScope, composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111114) {
                            ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111114 & 17) != 16, i31111114 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1110058497, i31111114, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                            }
                            function28.invoke(composer3, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composerStartRestartGroup, 54);
                    composerStartRestartGroup.endReplaceGroup();
                    composableLambda = composableLambdaRememberComposableLambda1111;
                }
                int i31111114 = i4 >> 9;
                int i31111115 = i28 << 21;
                boolean z11111111111111111113 = z6;
                Function2<? super Composer, ? super Integer, Unit> function31111111111111111111115 = function24;
                PaddingValues paddingValues1111111115 = paddingValues3;
                boolean z11111111111111111114 = z5;
                ComposableLambda composableLambda1112 = composableLambda;
                composer2 = composerStartRestartGroup;
                TextFieldImplKt.CommonDecorationBox(textFieldType1111, text1111, function11, attached1111, composableLambda1112, function30, function31, function29, function31111111111111111111115, function25, function27, z11111111111111111114, z, z11111111111111111113, interactionSource, paddingValues1111111115, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31111114) | (3670016 & i31111114) | (i31111115 & 29360128) | (i31111115 & 234881024) | (i31111115 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31111114 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                function18 = function28;
                function13 = function30;
                function14 = function31;
                function19 = function29;
                function15 = function31111111111111111111115;
                function16 = function25;
                function20 = function27;
                z8 = z11111111111111111113;
                paddingValues2 = paddingValues1111111115;
                textFieldColors2 = textFieldColors3;
                function17 = function2RememberComposableLambda;
                shape2 = shape5;
            } else {
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                function13 = function4;
                function14 = function5;
                function15 = function7;
                function16 = function8;
                shape2 = shape;
                textFieldColors2 = textFieldColors;
                paddingValues2 = paddingValues;
                function17 = function10;
                function18 = function12;
                z8 = z6;
                function19 = function6;
                function20 = function9;
            }
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                    }
                });
            }
        }
        i4 |= 805306368;
        i17 = i3 & 1024;
        if (i17 != 0) {
            i18 = i2 | 6;
        } else if ((i2 & 6) == 0) {
            if (composerStartRestartGroup.changedInstance(function6)) {
                i19 = 4;
            } else {
                i19 = 2;
            }
            i18 = i2 | i19;
        } else {
            i18 = i2;
        }
        i20 = i3 & 2048;
        if (i20 != 0) {
            i18 |= 48;
        } else if ((i2 & 48) != 0) {
            if (composerStartRestartGroup.changedInstance(function7)) {
                i21 = 32;
            } else {
                i21 = 16;
            }
            i18 |= i21;
        }
        i22 = i18;
        i23 = i3 & 4096;
        if (i23 != 0) {
            i24 = i22 | 384;
        } else if ((i2 & 384) == 0) {
            if (composerStartRestartGroup.changedInstance(function8)) {
                i25 = 256;
            } else {
                i25 = 128;
            }
            i24 = i22 | i25;
        } else {
            i24 = i22;
        }
        i26 = i3 & 8192;
        if (i26 != 0) {
            i28 = i24 | 3072;
        } else {
            i27 = i24;
            if ((i2 & 3072) == 0) {
                i28 = i27 | (composerStartRestartGroup.changedInstance(function9) ? 2048 : 1024);
            } else {
                i28 = i27;
            }
        }
        if ((i2 & 24576) != 0) {
            i28 |= ((i3 & 16384) == 0 || !composerStartRestartGroup.changed(shape)) ? 8192 : 16384;
        }
        if ((i2 & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) != 0) {
            if ((i3 & 32768) == 0) {
                i33 = 65536;
            } else {
                i33 = 65536;
            }
            i28 |= i33;
        }
        if ((i2 & 1572864) != 0) {
            if ((i3 & 65536) == 0) {
                i32 = 524288;
            } else {
                i32 = 524288;
            }
            i28 |= i32;
        }
        i29 = i3 & 131072;
        if (i29 != 0) {
            i28 |= 12582912;
        } else if ((i2 & 12582912) == 0) {
            if (composerStartRestartGroup.changedInstance(function10)) {
                i30 = 8388608;
            } else {
                i30 = 4194304;
            }
            i28 |= i30;
        }
        if ((i3 & 262144) != 0) {
            i28 |= 100663296;
        } else if ((i2 & 100663296) == 0) {
            if (composerStartRestartGroup.changed(this)) {
                i31 = 67108864;
            } else {
                i31 = GroupFlagsKt.HasAuxSlotFlag;
            }
            i28 |= i31;
        }
        if ((i4 & 306783379) == 306783378) {
            z7 = true;
        } else {
            z7 = true;
        }
        if (composerStartRestartGroup.shouldExecute(z7, i4 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "381@20365L5,382@20406L8,389@20656L428");
            if ((i & 1) != 0) {
                if (i9 != 0) {
                    z6 = false;
                }
                if (i11 != 0) {
                    function12 = null;
                }
                if (i13 != 0) {
                    function21 = null;
                } else {
                    function21 = function4;
                }
                if (i15 != 0) {
                    function22 = null;
                } else {
                    function22 = function5;
                }
                if (i17 != 0) {
                    function23 = null;
                } else {
                    function23 = function6;
                }
                if (i20 != 0) {
                    function24 = null;
                } else {
                    function24 = function7;
                }
                if (i23 != 0) {
                    function25 = null;
                } else {
                    function25 = function8;
                }
                if (i26 != 0) {
                    function26 = null;
                } else {
                    function26 = function9;
                }
                if ((i3 & 16384) != 0) {
                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i28 &= -57345;
                } else {
                    shape3 = shape;
                }
                if ((i3 & 32768) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                    i28 &= -458753;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 65536) != 0) {
                    if (function12 == null) {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i28 &= -3670017;
                } else {
                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                }
                if (i29 != 0) {
                    final TextFieldColors textFieldColors1111115 = textFieldColorsColors;
                    final Shape shape1111117 = shape3;
                    final boolean z11111111111111111115 = z4;
                    final InteractionSource interactionSource1111114 = interactionSource2;
                    final boolean z11111111111111111116 = z6;
                    Function2<Composer, Integer, Unit> function31111111111111111111116 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i31111116) {
                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111116 & 3) != 2, i31111116 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(417908150, i31111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                            }
                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111111115, z11111111111111111116, interactionSource1111114, Modifier.INSTANCE, textFieldColors1111115, shape1111117, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    };
                    shape4 = shape1111117;
                    PaddingValues paddingValues1111111116 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111111111117 = function26;
                    textFieldColors3 = textFieldColors1111115;
                    function27 = function31111111111111111111117;
                    paddingValues3 = paddingValues1111111116;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111111116, composerStartRestartGroup, 54);
                } else {
                    shape4 = shape3;
                    Function2<? super Composer, ? super Integer, Unit> function31111111111111111111118 = function26;
                    textFieldColors3 = textFieldColorsColors;
                    function27 = function31111111111111111111118;
                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                    function2RememberComposableLambda = function10;
                }
                function28 = function12;
                shape5 = shape4;
                function29 = function23;
                function30 = function21;
                function31 = function22;
            } else {
                if (i9 != 0) {
                    z6 = false;
                }
                if (i11 != 0) {
                    function12 = null;
                }
                if (i13 != 0) {
                    function21 = null;
                } else {
                    function21 = function4;
                }
                if (i15 != 0) {
                    function22 = null;
                } else {
                    function22 = function5;
                }
                if (i17 != 0) {
                    function23 = null;
                } else {
                    function23 = function6;
                }
                if (i20 != 0) {
                    function24 = null;
                } else {
                    function24 = function7;
                }
                if (i23 != 0) {
                    function25 = null;
                } else {
                    function25 = function8;
                }
                if (i26 != 0) {
                    function26 = null;
                } else {
                    function26 = function9;
                }
                if ((i3 & 16384) != 0) {
                    shape3 = INSTANCE.getShape(composerStartRestartGroup, 6);
                    i28 &= -57345;
                } else {
                    shape3 = shape;
                }
                if ((i3 & 32768) != 0) {
                    textFieldColorsColors = colors(composerStartRestartGroup, (i28 >> 24) & 14);
                    i28 &= -458753;
                } else {
                    textFieldColorsColors = textFieldColors;
                }
                if ((i3 & 65536) != 0) {
                    if (function12 == null) {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3126contentPaddingWithoutLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    } else {
                        paddingValuesM3125contentPaddingWithLabela9UjIt4$default = m3125contentPaddingWithLabela9UjIt4$default(this, 0.0f, 0.0f, 0.0f, 0.0f, 15, null);
                    }
                    i28 &= -3670017;
                } else {
                    paddingValuesM3125contentPaddingWithLabela9UjIt4$default = paddingValues;
                }
                if (i29 != 0) {
                    final TextFieldColors textFieldColors1111116 = textFieldColorsColors;
                    final Shape shape1111118 = shape3;
                    final boolean z11111111111111111117 = z4;
                    final InteractionSource interactionSource1111115 = interactionSource2;
                    final boolean z11111111111111111118 = z6;
                    Function2<Composer, Integer, Unit> function31111111111111111111119 = new Function2<Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults.DecorationBox.1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer3, Integer num) {
                            invoke(composer3, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer3, int i31111116) {
                            ComposerKt.sourceInformation(composer3, "C390@20670L404:TextFieldDefaults.kt#uh7d8r");
                            if (!composer3.shouldExecute((i31111116 & 3) != 2, i31111116 & 1)) {
                                composer3.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(417908150, i31111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous> (TextFieldDefaults.kt:390)");
                            }
                            TextFieldDefaults.INSTANCE.m3135Container4EFweAY(z11111111111111111117, z11111111111111111118, interactionSource1111115, Modifier.INSTANCE, textFieldColors1111116, shape1111118, TextFieldDefaults.INSTANCE.m3140getFocusedIndicatorThicknessD9Ej5fM(), TextFieldDefaults.INSTANCE.m3144getUnfocusedIndicatorThicknessD9Ej5fM(), composer3, 114822144, 0);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    };
                    shape4 = shape1111118;
                    PaddingValues paddingValues1111111117 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                    Function2<? super Composer, ? super Integer, Unit> function311111111111111111111110 = function26;
                    textFieldColors3 = textFieldColors1111116;
                    function27 = function311111111111111111111110;
                    paddingValues3 = paddingValues1111111117;
                    function2RememberComposableLambda = ComposableLambdaKt.rememberComposableLambda(417908150, true, function31111111111111111111119, composerStartRestartGroup, 54);
                } else {
                    shape4 = shape3;
                    Function2<? super Composer, ? super Integer, Unit> function311111111111111111111111 = function26;
                    textFieldColors3 = textFieldColorsColors;
                    function27 = function311111111111111111111111;
                    paddingValues3 = paddingValuesM3125contentPaddingWithLabela9UjIt4$default;
                    function2RememberComposableLambda = function10;
                }
                function28 = function12;
                shape5 = shape4;
                function29 = function23;
                function30 = function21;
                function31 = function22;
            }
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1806980801, i4, i28, "androidx.compose.material3.TextFieldDefaults.DecorationBox (TextFieldDefaults.kt:401)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1341809442, "CC(remember):TextFieldDefaults.kt#9igjgp");
            if ((i4 & 14) == 4) {
                z9 = true;
            } else {
                z9 = false;
            }
            z10 = z9 | ((57344 & i4) == 16384);
            objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (!z10) {
                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            } else {
                objRememberedValue = visualTransformation.filter(new AnnotatedString(str, null, 2, null));
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            String text1112 = ((TransformedText) objRememberedValue).getText().getText();
            TextFieldType textFieldType1112 = TextFieldType.Filled;
            TextFieldLabelPosition.Attached attached1112 = new TextFieldLabelPosition.Attached(false, null, null, 7, null);
            if (function28 == null) {
                composerStartRestartGroup.startReplaceGroup(-1353131191);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = null;
            } else {
                composerStartRestartGroup.startReplaceGroup(-1353131190);
                ComposerKt.sourceInformation(composerStartRestartGroup, "*415@21593L15");
                ComposableLambda composableLambdaRememberComposableLambda1112 = ComposableLambdaKt.rememberComposableLambda(1110058497, true, new Function3<TextFieldLabelScope, Composer, Integer, Unit>() { // from class: androidx.compose.material3.TextFieldDefaults$DecorationBox$2$1
                    @Override // kotlin.jvm.functions.Function3
                    public /* bridge */ /* synthetic */ Unit invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, Integer num) {
                        invoke(textFieldLabelScope, composer3, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(TextFieldLabelScope textFieldLabelScope, Composer composer3, int i31111116) {
                        ComposerKt.sourceInformation(composer3, "C415@21598L8:TextFieldDefaults.kt#uh7d8r");
                        if (!composer3.shouldExecute((i31111116 & 17) != 16, i31111116 & 1)) {
                            composer3.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1110058497, i31111116, -1, "androidx.compose.material3.TextFieldDefaults.DecorationBox.<anonymous>.<anonymous> (TextFieldDefaults.kt:415)");
                        }
                        function28.invoke(composer3, 0);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composerStartRestartGroup, 54);
                composerStartRestartGroup.endReplaceGroup();
                composableLambda = composableLambdaRememberComposableLambda1112;
            }
            int i31111116 = i4 >> 9;
            int i31111117 = i28 << 21;
            boolean z11111111111111111119 = z6;
            Function2<? super Composer, ? super Integer, Unit> function311111111111111111111112 = function24;
            PaddingValues paddingValues1111111118 = paddingValues3;
            boolean z111111111111111111110 = z5;
            ComposableLambda composableLambda1113 = composableLambda;
            composer2 = composerStartRestartGroup;
            TextFieldImplKt.CommonDecorationBox(textFieldType1112, text1112, function11, attached1112, composableLambda1113, function30, function31, function29, function311111111111111111111112, function25, function27, z111111111111111111110, z, z11111111111111111119, interactionSource, paddingValues1111111118, textFieldColors3, function2RememberComposableLambda, composer2, ((i4 << 3) & 896) | 6 | (458752 & i31111116) | (3670016 & i31111116) | (i31111117 & 29360128) | (i31111117 & 234881024) | (i31111117 & 1879048192), ((i28 >> 9) & 14) | ((i4 >> 6) & 112) | (i4 & 896) | (i31111116 & 7168) | (57344 & (i4 >> 3)) | ((i28 >> 3) & 458752) | ((i28 << 3) & 3670016) | (29360128 & i28));
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            function18 = function28;
            function13 = function30;
            function14 = function31;
            function19 = function29;
            function15 = function311111111111111111111112;
            function16 = function25;
            function20 = function27;
            z8 = z11111111111111111119;
            paddingValues2 = paddingValues1111111118;
            textFieldColors2 = textFieldColors3;
            function17 = function2RememberComposableLambda;
            shape2 = shape5;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            function13 = function4;
            function14 = function5;
            function15 = function7;
            function16 = function8;
            shape2 = shape;
            textFieldColors2 = textFieldColors;
            paddingValues2 = paddingValues;
            function17 = function10;
            function18 = function12;
            z8 = z6;
            function19 = function6;
            function20 = function9;
        }
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldDefaults.DecorationBox$lambda$3(this.f$0, str, function2, z, z2, visualTransformation, interactionSource, z8, function18, function13, function14, function19, function15, function16, function20, shape2, textFieldColors2, paddingValues2, function17, i, i2, i3, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: renamed from: contentPaddingWithLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3125contentPaddingWithLabela9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults.m3137contentPaddingWithLabela9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: contentPaddingWithLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m3137contentPaddingWithLabela9UjIt4(float start, float end, float top, float bottom) {
        return PaddingKt.m1043PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: contentPaddingWithoutLabel-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3126contentPaddingWithoutLabela9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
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
        return textFieldDefaults.m3138contentPaddingWithoutLabela9UjIt4(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: contentPaddingWithoutLabel-a9UjIt4, reason: not valid java name */
    public final PaddingValues m3138contentPaddingWithoutLabela9UjIt4(float start, float top, float end, float bottom) {
        return PaddingKt.m1043PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3132supportingTextPaddinga9UjIt4$material3$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getSupportingTopPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 8) != 0) {
            f4 = Dp.m8124constructorimpl(0.0f);
        }
        return textFieldDefaults.m3148supportingTextPaddinga9UjIt4$material3(f, f2, f3, f4);
    }

    /* JADX INFO: renamed from: supportingTextPadding-a9UjIt4$material3, reason: not valid java name */
    public final PaddingValues m3148supportingTextPaddinga9UjIt4$material3(float start, float top, float end, float bottom) {
        return PaddingKt.m1043PaddingValuesa9UjIt4(start, top, end, bottom);
    }

    public final TextFieldColors colors(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 831731228, "C(colors)478@24135L11,478@24195L7:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(831731228, i, -1, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:478)");
        }
        ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composer, 6);
        ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localTextSelectionColors);
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextFieldColors textFieldColorsDefaultTextFieldColors$material3 = defaultTextFieldColors$material3(colorScheme, (TextSelectionColors) objConsume);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColorsDefaultTextFieldColors$material3;
    }

    /* JADX INFO: renamed from: colors-0hiis_0, reason: not valid java name */
    public final TextFieldColors m3136colors0hiis_0(long j, long j2, long j3, long j4, long j5, long j6, long j7, long j8, long j9, long j10, TextSelectionColors textSelectionColors, long j11, long j12, long j13, long j14, long j15, long j16, long j17, long j18, long j19, long j20, long j21, long j22, long j23, long j24, long j25, long j26, long j27, long j28, long j29, long j30, long j31, long j32, long j33, long j34, long j35, long j36, long j37, long j38, long j39, long j40, long j41, long j42, Composer composer, int i, int i2, int i3, int i4, int i5, int i6, int i7) {
        ComposerKt.sourceInformationMarkerStart(composer, 1513344955, "C(colors)N(focusedTextColor:c#ui.graphics.Color,unfocusedTextColor:c#ui.graphics.Color,disabledTextColor:c#ui.graphics.Color,errorTextColor:c#ui.graphics.Color,focusedContainerColor:c#ui.graphics.Color,unfocusedContainerColor:c#ui.graphics.Color,disabledContainerColor:c#ui.graphics.Color,errorContainerColor:c#ui.graphics.Color,cursorColor:c#ui.graphics.Color,errorCursorColor:c#ui.graphics.Color,selectionColors,focusedIndicatorColor:c#ui.graphics.Color,unfocusedIndicatorColor:c#ui.graphics.Color,disabledIndicatorColor:c#ui.graphics.Color,errorIndicatorColor:c#ui.graphics.Color,focusedLeadingIconColor:c#ui.graphics.Color,unfocusedLeadingIconColor:c#ui.graphics.Color,disabledLeadingIconColor:c#ui.graphics.Color,errorLeadingIconColor:c#ui.graphics.Color,focusedTrailingIconColor:c#ui.graphics.Color,unfocusedTrailingIconColor:c#ui.graphics.Color,disabledTrailingIconColor:c#ui.graphics.Color,errorTrailingIconColor:c#ui.graphics.Color,focusedLabelColor:c#ui.graphics.Color,unfocusedLabelColor:c#ui.graphics.Color,disabledLabelColor:c#ui.graphics.Color,errorLabelColor:c#ui.graphics.Color,focusedPlaceholderColor:c#ui.graphics.Color,unfocusedPlaceholderColor:c#ui.graphics.Color,disabledPlaceholderColor:c#ui.graphics.Color,errorPlaceholderColor:c#ui.graphics.Color,focusedSupportingTextColor:c#ui.graphics.Color,unfocusedSupportingTextColor:c#ui.graphics.Color,disabledSupportingTextColor:c#ui.graphics.Color,errorSupportingTextColor:c#ui.graphics.Color,focusedPrefixColor:c#ui.graphics.Color,unfocusedPrefixColor:c#ui.graphics.Color,disabledPrefixColor:c#ui.graphics.Color,errorPrefixColor:c#ui.graphics.Color,focusedSuffixColor:c#ui.graphics.Color,unfocusedSuffixColor:c#ui.graphics.Color,disabledSuffixColor:c#ui.graphics.Color,errorSuffixColor:c#ui.graphics.Color)580@31011L11,581@31084L7:TextFieldDefaults.kt#uh7d8r");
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
            ComposerKt.traceEventStart(1513344955, i, i2, "androidx.compose.material3.TextFieldDefaults.colors (TextFieldDefaults.kt:580)");
        }
        ColorScheme colorScheme = MaterialTheme.INSTANCE.getColorScheme(composer, 6);
        ProvidableCompositionLocal<TextSelectionColors> localTextSelectionColors = TextSelectionColorsKt.getLocalTextSelectionColors();
        ComposerKt.sourceInformationMarkerStart(composer, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
        Object objConsume = composer.consume(localTextSelectionColors);
        ComposerKt.sourceInformationMarkerEnd(composer);
        TextFieldColors textFieldColorsM3072copyejIjP34 = defaultTextFieldColors$material3(colorScheme, (TextSelectionColors) objConsume).m3072copyejIjP34(jM5348getUnspecified0d7_KjU, jM5348getUnspecified0d7_KjU2, jM5348getUnspecified0d7_KjU3, jM5348getUnspecified0d7_KjU4, jM5348getUnspecified0d7_KjU5, jM5348getUnspecified0d7_KjU6, jM5348getUnspecified0d7_KjU7, jM5348getUnspecified0d7_KjU8, jM5348getUnspecified0d7_KjU9, jM5348getUnspecified0d7_KjU10, textSelectionColors2, jM5348getUnspecified0d7_KjU11, jM5348getUnspecified0d7_KjU12, jM5348getUnspecified0d7_KjU13, jM5348getUnspecified0d7_KjU14, jM5348getUnspecified0d7_KjU15, jM5348getUnspecified0d7_KjU16, jM5348getUnspecified0d7_KjU17, jM5348getUnspecified0d7_KjU18, jM5348getUnspecified0d7_KjU19, jM5348getUnspecified0d7_KjU20, jM5348getUnspecified0d7_KjU21, jM5348getUnspecified0d7_KjU22, jM5348getUnspecified0d7_KjU23, jM5348getUnspecified0d7_KjU24, jM5348getUnspecified0d7_KjU25, jM5348getUnspecified0d7_KjU26, jM5348getUnspecified0d7_KjU27, jM5348getUnspecified0d7_KjU28, jM5348getUnspecified0d7_KjU29, jM5348getUnspecified0d7_KjU30, jM5348getUnspecified0d7_KjU31, jM5348getUnspecified0d7_KjU32, jM5348getUnspecified0d7_KjU33, jM5348getUnspecified0d7_KjU34, jM5348getUnspecified0d7_KjU35, jM5348getUnspecified0d7_KjU36, jM5348getUnspecified0d7_KjU37, jM5348getUnspecified0d7_KjU38, jM5348getUnspecified0d7_KjU39, jM5348getUnspecified0d7_KjU40, jM5348getUnspecified0d7_KjU41, jM5348getUnspecified0d7_KjU42);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return textFieldColorsM3072copyejIjP34;
    }

    public final TextFieldColors defaultTextFieldColors$material3(ColorScheme colorScheme, TextSelectionColors textSelectionColors) {
        TextFieldColors defaultTextFieldColorsCached = colorScheme.getDefaultTextFieldColorsCached();
        if (defaultTextFieldColorsCached != null) {
            if (!Intrinsics.areEqual(defaultTextFieldColorsCached.getTextSelectionColors(), textSelectionColors)) {
                defaultTextFieldColorsCached = defaultTextFieldColorsCached.m3072copyejIjP34(((-1025) & 1) != 0 ? defaultTextFieldColorsCached.focusedTextColor : 0L, ((-1025) & 2) != 0 ? defaultTextFieldColorsCached.unfocusedTextColor : 0L, ((-1025) & 4) != 0 ? defaultTextFieldColorsCached.disabledTextColor : 0L, ((-1025) & 8) != 0 ? defaultTextFieldColorsCached.errorTextColor : 0L, ((-1025) & 16) != 0 ? defaultTextFieldColorsCached.focusedContainerColor : 0L, ((-1025) & 32) != 0 ? defaultTextFieldColorsCached.unfocusedContainerColor : 0L, ((-1025) & 64) != 0 ? defaultTextFieldColorsCached.disabledContainerColor : 0L, ((-1025) & 128) != 0 ? defaultTextFieldColorsCached.errorContainerColor : 0L, ((-1025) & 256) != 0 ? defaultTextFieldColorsCached.cursorColor : 0L, ((-1025) & 512) != 0 ? defaultTextFieldColorsCached.errorCursorColor : 0L, ((-1025) & 1024) != 0 ? defaultTextFieldColorsCached.textSelectionColors : textSelectionColors, ((-1025) & 2048) != 0 ? defaultTextFieldColorsCached.focusedIndicatorColor : 0L, ((-1025) & 4096) != 0 ? defaultTextFieldColorsCached.unfocusedIndicatorColor : 0L, ((-1025) & 8192) != 0 ? defaultTextFieldColorsCached.disabledIndicatorColor : 0L, ((-1025) & 16384) != 0 ? defaultTextFieldColorsCached.errorIndicatorColor : 0L, ((-1025) & 32768) != 0 ? defaultTextFieldColorsCached.focusedLeadingIconColor : 0L, ((-1025) & 65536) != 0 ? defaultTextFieldColorsCached.unfocusedLeadingIconColor : 0L, ((-1025) & 131072) != 0 ? defaultTextFieldColorsCached.disabledLeadingIconColor : 0L, ((-1025) & 262144) != 0 ? defaultTextFieldColorsCached.errorLeadingIconColor : 0L, ((-1025) & 524288) != 0 ? defaultTextFieldColorsCached.focusedTrailingIconColor : 0L, ((-1025) & 1048576) != 0 ? defaultTextFieldColorsCached.unfocusedTrailingIconColor : 0L, ((-1025) & 2097152) != 0 ? defaultTextFieldColorsCached.disabledTrailingIconColor : 0L, ((-1025) & 4194304) != 0 ? defaultTextFieldColorsCached.errorTrailingIconColor : 0L, ((-1025) & 8388608) != 0 ? defaultTextFieldColorsCached.focusedLabelColor : 0L, ((-1025) & 16777216) != 0 ? defaultTextFieldColorsCached.unfocusedLabelColor : 0L, ((-1025) & GroupFlagsKt.HasAuxSlotFlag) != 0 ? defaultTextFieldColorsCached.disabledLabelColor : 0L, ((-1025) & 67108864) != 0 ? defaultTextFieldColorsCached.errorLabelColor : 0L, ((-1025) & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? defaultTextFieldColorsCached.focusedPlaceholderColor : 0L, ((-1025) & GroupFlagsKt.IsMovableContentFlag) != 0 ? defaultTextFieldColorsCached.unfocusedPlaceholderColor : 0L, ((-1025) & GroupFlagsKt.HasMovableContentFlag) != 0 ? defaultTextFieldColorsCached.disabledPlaceholderColor : 0L, ((-1025) & 1073741824) != 0 ? defaultTextFieldColorsCached.errorPlaceholderColor : 0L, ((-1025) & Integer.MIN_VALUE) != 0 ? defaultTextFieldColorsCached.focusedSupportingTextColor : 0L, (2047 & 1) != 0 ? defaultTextFieldColorsCached.unfocusedSupportingTextColor : 0L, (2047 & 2) != 0 ? defaultTextFieldColorsCached.disabledSupportingTextColor : 0L, (2047 & 4) != 0 ? defaultTextFieldColorsCached.errorSupportingTextColor : 0L, (2047 & 8) != 0 ? defaultTextFieldColorsCached.focusedPrefixColor : 0L, (2047 & 16) != 0 ? defaultTextFieldColorsCached.unfocusedPrefixColor : 0L, (2047 & 32) != 0 ? defaultTextFieldColorsCached.disabledPrefixColor : 0L, (2047 & 64) != 0 ? defaultTextFieldColorsCached.errorPrefixColor : 0L, (2047 & 128) != 0 ? defaultTextFieldColorsCached.focusedSuffixColor : 0L, (2047 & 256) != 0 ? defaultTextFieldColorsCached.unfocusedSuffixColor : 0L, (2047 & 512) != 0 ? defaultTextFieldColorsCached.disabledSuffixColor : 0L, (2047 & 1024) != 0 ? defaultTextFieldColorsCached.errorSuffixColor : 0L);
                colorScheme.setDefaultTextFieldColorsCached$material3(defaultTextFieldColorsCached);
            }
            if (defaultTextFieldColorsCached != null) {
                return defaultTextFieldColorsCached;
            }
        }
        TextFieldColors textFieldColors = new TextFieldColors(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusInputColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledInputColor()), FilledTextFieldTokens.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorInputColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getContainerColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getCaretColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorFocusCaretColor()), textSelectionColors, ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusActiveIndicatorColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getActiveIndicatorColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledActiveIndicatorColor()), FilledTextFieldTokens.INSTANCE.getDisabledActiveIndicatorOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorActiveIndicatorColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getLeadingIconColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledLeadingIconColor()), FilledTextFieldTokens.INSTANCE.getDisabledLeadingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorLeadingIconColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getTrailingIconColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledTrailingIconColor()), FilledTextFieldTokens.INSTANCE.getDisabledTrailingIconOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorTrailingIconColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusLabelColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getLabelColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledLabelColor()), FilledTextFieldTokens.INSTANCE.getDisabledLabelOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorLabelColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPlaceholderColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledInputColor()), FilledTextFieldTokens.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPlaceholderColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getFocusSupportingColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getSupportingColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getDisabledSupportingColor()), FilledTextFieldTokens.INSTANCE.getDisabledSupportingOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getErrorSupportingColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPrefixColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPrefixColor()), FilledTextFieldTokens.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputPrefixColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputSuffixColor()), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputSuffixColor()), Color.m5311copywmQWz5c$default(ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputSuffixColor()), FilledTextFieldTokens.INSTANCE.getDisabledInputOpacity(), 0.0f, 0.0f, 0.0f, 14, null), ColorSchemeKt.fromToken(colorScheme, FilledTextFieldTokens.INSTANCE.getInputSuffixColor()), null);
        colorScheme.setDefaultTextFieldColorsCached$material3(textFieldColors);
        return textFieldColors;
    }

    /* JADX INFO: renamed from: indicatorLine-gv0btCI$default, reason: not valid java name */
    public static /* synthetic */ Modifier m3130indicatorLinegv0btCI$default(TextFieldDefaults textFieldDefaults, Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2, int i, Object obj) {
        if ((i & 16) != 0) {
            f = FocusedIndicatorThickness;
        }
        return textFieldDefaults.m3146indicatorLinegv0btCI(modifier, z, z2, interactionSource, textFieldColors, f, (i & 32) != 0 ? UnfocusedIndicatorThickness : f2);
    }

    @Deprecated(level = DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility. Use overload with `textFieldShape`.")
    /* JADX INFO: renamed from: indicatorLine-gv0btCI, reason: not valid java name */
    public final /* synthetic */ Modifier m3146indicatorLinegv0btCI(Modifier modifier, boolean z, boolean z2, InteractionSource interactionSource, TextFieldColors textFieldColors, float f, float f2) {
        return m3145indicatorLineAWlRVLg(modifier, z, z2, interactionSource, textFieldColors, null, f, f2);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to TextFieldDefaults.Container", replaceWith = @ReplaceWith(expression = "Container(\n    enabled = enabled,\n    isError = isError,\n    interactionSource = interactionSource,\n    colors = colors,\n    shape = shape,\n)", imports = {}))
    public final void ContainerBox(final boolean z, final boolean z2, final InteractionSource interactionSource, final TextFieldColors textFieldColors, Shape shape, Composer composer, final int i, final int i2) {
        boolean z3;
        int i3;
        boolean z4;
        InteractionSource interactionSource2;
        TextFieldColors textFieldColors2;
        Shape shape2;
        TextFieldDefaults textFieldDefaults;
        Composer composer2;
        final Shape shape3;
        Composer composerStartRestartGroup = composer.startRestartGroup(918564008);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(ContainerBox)N(enabled,isError,interactionSource,colors,shape)761@41419L368:TextFieldDefaults.kt#uh7d8r");
        if ((i2 & 1) != 0) {
            i3 = i | 6;
            z3 = z;
        } else {
            z3 = z;
            if ((i & 6) == 0) {
                i3 = (composerStartRestartGroup.changed(z3) ? 4 : 2) | i;
            } else {
                i3 = i;
            }
        }
        if ((i2 & 2) != 0) {
            i3 |= 48;
            z4 = z2;
        } else {
            z4 = z2;
            if ((i & 48) == 0) {
                i3 |= composerStartRestartGroup.changed(z4) ? 32 : 16;
            }
        }
        if ((i2 & 4) != 0) {
            i3 |= 384;
            interactionSource2 = interactionSource;
        } else {
            interactionSource2 = interactionSource;
            if ((i & 384) == 0) {
                i3 |= composerStartRestartGroup.changed(interactionSource2) ? 256 : 128;
            }
        }
        if ((i2 & 8) != 0) {
            i3 |= 3072;
            textFieldColors2 = textFieldColors;
        } else {
            textFieldColors2 = textFieldColors;
            if ((i & 3072) == 0) {
                i3 |= composerStartRestartGroup.changed(textFieldColors2) ? 2048 : 1024;
            }
        }
        if ((i & 24576) == 0) {
            if ((i2 & 16) == 0) {
                shape2 = shape;
                int i4 = composerStartRestartGroup.changed(shape2) ? 16384 : 8192;
                i3 |= i4;
            } else {
                shape2 = shape;
            }
            i3 |= i4;
        } else {
            shape2 = shape;
        }
        if ((i2 & 32) != 0) {
            i3 |= ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE;
            textFieldDefaults = this;
        } else {
            textFieldDefaults = this;
            if ((i & ProfileVerifier.CompilationStatus.RESULT_CODE_ERROR_CANT_WRITE_PROFILE_VERIFICATION_RESULT_CACHE_FILE) == 0) {
                i3 |= composerStartRestartGroup.changed(textFieldDefaults) ? 131072 : 65536;
            }
        }
        if (composerStartRestartGroup.shouldExecute((74899 & i3) != 74898, i3 & 1)) {
            composerStartRestartGroup.startDefaults();
            ComposerKt.sourceInformation(composerStartRestartGroup, "759@41396L5");
            if ((i & 1) != 0 && !composerStartRestartGroup.getDefaultsInvalid()) {
                composerStartRestartGroup.skipToGroupEnd();
                if ((i2 & 16) != 0) {
                    i3 &= -57345;
                }
            } else if ((i2 & 16) != 0) {
                shape2 = INSTANCE.getShape(composerStartRestartGroup, 6);
                i3 &= -57345;
            }
            Shape shape4 = shape2;
            composerStartRestartGroup.endDefaults();
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(918564008, i3, -1, "androidx.compose.material3.TextFieldDefaults.ContainerBox (TextFieldDefaults.kt:761)");
            }
            int i5 = i3 << 3;
            composer2 = composerStartRestartGroup;
            textFieldDefaults.m3135Container4EFweAY(z3, z4, interactionSource2, Modifier.INSTANCE, textFieldColors2, shape4, FocusedIndicatorThickness, UnfocusedIndicatorThickness, composer2, (i3 & 14) | 3072 | (i3 & 112) | (i3 & 896) | (57344 & i5) | (i5 & 458752) | ((i3 << 9) & 234881024), 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
            shape3 = shape4;
        } else {
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            shape3 = shape2;
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: androidx.compose.material3.TextFieldDefaults$$ExternalSyntheticLambda1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return TextFieldDefaults.ContainerBox$lambda$7(this.f$0, z, z2, interactionSource, textFieldColors, shape3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    public final Shape getOutlinedShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, -584749279, "C(<get-outlinedShape>)782@42187L5:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(-584749279, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-outlinedShape> (TextFieldDefaults.kt:782)");
        }
        Shape shape = OutlinedTextFieldDefaults.INSTANCE.getShape(composer, 6);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return shape;
    }

    public final Shape getFilledShape(Composer composer, int i) {
        ComposerKt.sourceInformationMarkerStart(composer, 611926497, "C(<get-filledShape>)790@42434L5:TextFieldDefaults.kt#uh7d8r");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(611926497, i, -1, "androidx.compose.material3.TextFieldDefaults.<get-filledShape> (TextFieldDefaults.kt:790)");
        }
        Shape shape = getShape(composer, i & 14);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return shape;
    }

    /* JADX INFO: renamed from: getUnfocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m3143getUnfocusedBorderThicknessD9Ej5fM() {
        return UnfocusedBorderThickness;
    }

    /* JADX INFO: renamed from: getFocusedBorderThickness-D9Ej5fM, reason: not valid java name */
    public final float m3139getFocusedBorderThicknessD9Ej5fM() {
        return FocusedBorderThickness;
    }

    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3133textFieldWithLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
        if ((i & 1) != 0) {
            f = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 2) != 0) {
            f2 = TextFieldImplKt.getTextFieldPadding();
        }
        if ((i & 4) != 0) {
            f3 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        if ((i & 8) != 0) {
            f4 = TextFieldKt.getTextFieldWithLabelVerticalPadding();
        }
        return textFieldDefaults.m3149textFieldWithLabelPaddinga9UjIt4(f, f2, f3, f4);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.contentPaddingWithLabel`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.contentPaddingWithLabel(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {}))
    /* JADX INFO: renamed from: textFieldWithLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m3149textFieldWithLabelPaddinga9UjIt4(float start, float end, float top, float bottom) {
        return m3137contentPaddingWithLabela9UjIt4(start, end, top, bottom);
    }

    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3134textFieldWithoutLabelPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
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
        return textFieldDefaults.m3150textFieldWithoutLabelPaddinga9UjIt4(f, f2, f3, f4);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `TextFieldDefaults.contentPaddingWithoutLabel`", replaceWith = @ReplaceWith(expression = "TextFieldDefaults.contentPaddingWithoutLabel(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {}))
    /* JADX INFO: renamed from: textFieldWithoutLabelPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m3150textFieldWithoutLabelPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return m3138contentPaddingWithoutLabela9UjIt4(start, top, end, bottom);
    }

    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4$default, reason: not valid java name */
    public static /* synthetic */ PaddingValues m3131outlinedTextFieldPaddinga9UjIt4$default(TextFieldDefaults textFieldDefaults, float f, float f2, float f3, float f4, int i, Object obj) {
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
        return textFieldDefaults.m3147outlinedTextFieldPaddinga9UjIt4(f, f2, f3, f4);
    }

    @Deprecated(level = DeprecationLevel.WARNING, message = "Renamed to `OutlinedTextFieldDefaults.contentPadding`", replaceWith = @ReplaceWith(expression = "OutlinedTextFieldDefaults.contentPadding(\n        start = start,\n        top = top,\n        end = end,\n        bottom = bottom,\n    )", imports = {"androidx.compose.material.OutlinedTextFieldDefaults"}))
    /* JADX INFO: renamed from: outlinedTextFieldPadding-a9UjIt4, reason: not valid java name */
    public final PaddingValues m3147outlinedTextFieldPaddinga9UjIt4(float start, float top, float end, float bottom) {
        return OutlinedTextFieldDefaults.INSTANCE.m2793contentPaddinga9UjIt4(start, top, end, bottom);
    }

    static {
        float fM8124constructorimpl = Dp.m8124constructorimpl(1.0f);
        UnfocusedIndicatorThickness = fM8124constructorimpl;
        float fM8124constructorimpl2 = Dp.m8124constructorimpl(2.0f);
        FocusedIndicatorThickness = fM8124constructorimpl2;
        UnfocusedBorderThickness = fM8124constructorimpl;
        FocusedBorderThickness = fM8124constructorimpl2;
    }
}
