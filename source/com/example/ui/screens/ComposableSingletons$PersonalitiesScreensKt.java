package com.example.ui.screens;

import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.outlined.DeleteKt;
import androidx.compose.material.icons.outlined.EditKt;
import androidx.compose.material.icons.rounded.SearchKt;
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

/* JADX INFO: compiled from: PersonalitiesScreens.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class ComposableSingletons$PersonalitiesScreensKt {
    public static final ComposableSingletons$PersonalitiesScreensKt INSTANCE = new ComposableSingletons$PersonalitiesScreensKt();

    /* JADX INFO: renamed from: lambda$-468944347, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f56lambda$468944347 = ComposableLambdaKt.composableLambdaInstance(-468944347, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt$$ExternalSyntheticLambda0
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PersonalitiesScreensKt.lambda__468944347$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-1419576684, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f54lambda$1419576684 = ComposableLambdaKt.composableLambdaInstance(-1419576684, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt$$ExternalSyntheticLambda1
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PersonalitiesScreensKt.lambda__1419576684$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: lambda$-44707061, reason: not valid java name */
    private static Function2<Composer, Integer, Unit> f55lambda$44707061 = ComposableLambdaKt.composableLambdaInstance(-44707061, false, new Function2() { // from class: com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt$$ExternalSyntheticLambda2
        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(Object obj, Object obj2) {
            return ComposableSingletons$PersonalitiesScreensKt.lambda__44707061$lambda$0((Composer) obj, ((Integer) obj2).intValue());
        }
    });

    /* JADX INFO: renamed from: getLambda$-1419576684$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8731getLambda$1419576684$app() {
        return f54lambda$1419576684;
    }

    /* JADX INFO: renamed from: getLambda$-44707061$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8732getLambda$44707061$app() {
        return f55lambda$44707061;
    }

    /* JADX INFO: renamed from: getLambda$-468944347$app, reason: not valid java name */
    public final Function2<Composer, Integer, Unit> m8733getLambda$468944347$app() {
        return f56lambda$468944347;
    }

    static final Unit lambda__468944347$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C195@9155L53:PersonalitiesScreens.kt#2thlc2");
        if (composer.shouldExecute((i & 3) != 2, i & 1)) {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-468944347, i, -1, "com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt.lambda$-468944347.<anonymous> (PersonalitiesScreens.kt:195)");
            }
            IconKt.m2604Iconww6aTOc(SearchKt.getSearch(Icons.Rounded.INSTANCE), (String) null, (Modifier) null, 0L, composer, 48, 12);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        } else {
            composer.skipToGroupEnd();
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__1419576684$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C292@14746L87:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-1419576684, i, -1, "com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt.lambda$-1419576684.<anonymous> (PersonalitiesScreens.kt:292)");
            }
            IconKt.m2604Iconww6aTOc(EditKt.getEdit(Icons.Outlined.INSTANCE), "Edit", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), 0L, composer, 432, 8);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }

    static final Unit lambda__44707061$lambda$0(Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C295@15103L11,295@15023L131:PersonalitiesScreens.kt#2thlc2");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-44707061, i, -1, "com.example.ui.screens.ComposableSingletons$PersonalitiesScreensKt.lambda$-44707061.<anonymous> (PersonalitiesScreens.kt:295)");
            }
            IconKt.m2604Iconww6aTOc(DeleteKt.getDelete(Icons.Outlined.INSTANCE), "Delete", SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(18.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getError(), composer, 432, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
