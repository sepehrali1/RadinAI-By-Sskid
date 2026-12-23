package com.example.ui.components;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.ContentCopyKt;
import androidx.compose.material3.IconKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* JADX INFO: compiled from: MarkdownRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$MarkdownRendererKt {
    public static final ComposableSingletons$MarkdownRendererKt INSTANCE = new ComposableSingletons$MarkdownRendererKt();
    private static Function2<Composer, Integer, Unit> lambda$2072211684 = ComposableLambdaKt.composableLambdaInstance(2072211684, false, new Function2() { // from class: com.example.ui.components.ComposableSingletons$MarkdownRendererKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$MarkdownRendererKt.lambda_2072211684$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    public final Function2<Composer, Integer, Unit> getLambda$2072211684$app() {
        return lambda$2072211684;
    }

    static final Unit lambda_2072211684$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C305@14535L11,301@14208L402:MarkdownRenderer.kt#qonjpd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2072211684, i, -1, "com.example.ui.components.ComposableSingletons$MarkdownRendererKt.lambda$2072211684.<anonymous> (MarkdownRenderer.kt:301)");
            }
            IconKt.m2604Iconww6aTOc(ContentCopyKt.getContentCopy(Icons.Rounded.INSTANCE), "Copy code", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurfaceVariant(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
