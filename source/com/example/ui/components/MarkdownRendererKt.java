package com.example.ui.components;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.widget.Toast;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.layout.Arrangement;
import androidx.compose.foundation.layout.ColumnKt;
import androidx.compose.foundation.layout.ColumnScopeInstance;
import androidx.compose.foundation.layout.PaddingKt;
import androidx.compose.foundation.layout.RowKt;
import androidx.compose.foundation.layout.RowScope;
import androidx.compose.foundation.layout.RowScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.layout.SpacerKt;
import androidx.compose.foundation.shape.RoundedCornerShape;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.foundation.text.selection.SelectionContainerKt;
import androidx.compose.material3.DividerKt;
import androidx.compose.material3.IconButtonKt;
import androidx.compose.material3.MaterialTheme;
import androidx.compose.material3.SurfaceKt;
import androidx.compose.material3.TextKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.ProvidableCompositionLocal;
import androidx.compose.runtime.ProvidedValue;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.ui.platform.CompositionLocalsKt;
import androidx.compose.ui.text.AnnotatedString;
import androidx.compose.ui.text.LinkAnnotation;
import androidx.compose.ui.text.PlatformSpanStyle;
import androidx.compose.ui.text.SpanStyle;
import androidx.compose.ui.text.TextLinkStyles;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import androidx.compose.ui.unit.LayoutDirection;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.data.model.RadinCreatorIdentity;
import com.example.ui.theme.RadinExtraColors;
import com.example.ui.theme.ThemeKt;
import com.example.ui.theme.TypeKt;
import io.ktor.http.ContentType;
import io.ktor.sse.ServerSentEventKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: MarkdownRenderer.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000D\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0016\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0004H\u0002\u001a1\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\tH\u0007b\u0002\b\u000bb\f\b\f\u0012\b\b\r\u0012\u0004\b\b(\u000e¢\u0006\u0002\u0010\n\u001a#\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0012\u001a\u00020\u0013H\u0003b\u0002\b\u000b¢\u0006\u0004\b\u0014\u0010\u0015\u001a \u0010\u0016\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0011\u001a\u00020\u00042\b\b\u0002\u0010\u0019\u001a\u00020\u0004¨\u0006\u001a"}, d2 = {"parseMarkdown", "", "Lcom/example/ui/components/MdBlock;", "raw", "", "MarkdownText", "", "markdown", "modifier", "Landroidx/compose/ui/Modifier;", "(Ljava/lang/String;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "formatInlineMarkdown", "Landroidx/compose/ui/text/AnnotatedString;", ContentType.Text.TYPE, "accent", "Landroidx/compose/ui/graphics/Color;", "formatInlineMarkdown-RPmYEkk", "(Ljava/lang/String;JLandroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/AnnotatedString;", "copyToClipboard", "context", "Landroid/content/Context;", "label", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class MarkdownRendererKt {
    static final Unit MarkdownText$lambda$2(String str, Modifier modifier, int i, int i2, Composer composer, int i3) {
        MarkdownText(str, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    private static final List<MdBlock> parseMarkdown(String str) {
        String strSubstring;
        int i;
        List listSplit$default = StringsKt.split$default((CharSequence) StringsKt.replace$default(str, ServerSentEventKt.END_OF_LINE, "\n", false, 4, (Object) null), new String[]{"\n"}, false, 0, 6, (Object) null);
        ArrayList arrayList = new ArrayList();
        int i2 = 0;
        while (i2 < listSplit$default.size()) {
            String string = StringsKt.trim((CharSequence) listSplit$default.get(i2)).toString();
            if (StringsKt.startsWith$default(string, "```", false, 2, (Object) null)) {
                String string2 = StringsKt.trim((CharSequence) StringsKt.removePrefix(string, (CharSequence) "```")).toString();
                StringBuilder sb = new StringBuilder();
                while (true) {
                    i2++;
                    if (i2 >= listSplit$default.size() || StringsKt.startsWith$default(StringsKt.trim((CharSequence) listSplit$default.get(i2)).toString(), "```", false, 2, (Object) null)) {
                        break;
                    }
                    if (sb.length() > 0) {
                        sb.append('\n');
                    }
                    sb.append((String) listSplit$default.get(i2));
                }
                String str2 = string2;
                if (StringsKt.isBlank(str2)) {
                    str2 = "code";
                }
                String string3 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string3, "toString(...)");
                arrayList.add(new MdBlock.CodeBlock(str2, string3));
            } else {
                String str3 = string;
                if (!StringsKt.isBlank(str3)) {
                    if (Intrinsics.areEqual(string, "---") || Intrinsics.areEqual(string, "***")) {
                        arrayList.add(MdBlock.Divider.INSTANCE);
                    } else if (!StringsKt.startsWith$default(string, "#", false, 2, (Object) null)) {
                        if (StringsKt.startsWith$default(string, ">", false, 2, (Object) null)) {
                            arrayList.add(new MdBlock.Quote(StringsKt.trim((CharSequence) StringsKt.removePrefix(string, (CharSequence) ">")).toString()));
                        } else if (StringsKt.contains$default((CharSequence) str3, (CharSequence) "|", false, 2, (Object) null) && (i = i2 + 1) < listSplit$default.size() && StringsKt.contains$default((CharSequence) StringsKt.trim((CharSequence) listSplit$default.get(i)).toString(), (CharSequence) "---", false, 2, (Object) null)) {
                            List listSplit$default2 = StringsKt.split$default((CharSequence) StringsKt.trim(string, '|'), new char[]{'|'}, false, 0, 6, (Object) null);
                            ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default2, 10));
                            Iterator it = listSplit$default2.iterator();
                            while (it.hasNext()) {
                                arrayList2.add(StringsKt.trim((CharSequence) it.next()).toString());
                            }
                            ArrayList arrayList3 = arrayList2;
                            i2 += 2;
                            ArrayList arrayList4 = new ArrayList();
                            while (i2 < listSplit$default.size() && StringsKt.contains$default((CharSequence) StringsKt.trim((CharSequence) listSplit$default.get(i2)).toString(), (CharSequence) "|", false, 2, (Object) null)) {
                                List listSplit$default3 = StringsKt.split$default((CharSequence) StringsKt.trim(StringsKt.trim((CharSequence) listSplit$default.get(i2)).toString(), '|'), new char[]{'|'}, false, 0, 6, (Object) null);
                                ArrayList arrayList5 = new ArrayList(CollectionsKt.collectionSizeOrDefault(listSplit$default3, 10));
                                Iterator it2 = listSplit$default3.iterator();
                                while (it2.hasNext()) {
                                    arrayList5.add(StringsKt.trim((CharSequence) it2.next()).toString());
                                }
                                arrayList4.add(arrayList5);
                                i2++;
                            }
                            arrayList.add(new MdBlock.Table(arrayList3, arrayList4));
                        } else {
                            MatchResult matchResultMatchEntire = new Regex("^(\\d+[.)])\\s+(.*)$").matchEntire(str3);
                            if (matchResultMatchEntire != null) {
                                arrayList.add(new MdBlock.BulletItem(matchResultMatchEntire.getGroupValues().get(1), matchResultMatchEntire.getGroupValues().get(2)));
                            } else if (StringsKt.startsWith$default(string, "- ", false, 2, (Object) null) || StringsKt.startsWith$default(string, "* ", false, 2, (Object) null) || StringsKt.startsWith$default(string, "• ", false, 2, (Object) null)) {
                                arrayList.add(new MdBlock.BulletItem("•", StringsKt.trim((CharSequence) StringsKt.drop(string, 2)).toString()));
                            } else {
                                arrayList.add(new MdBlock.Paragraph(string));
                            }
                        }
                    } else {
                        int length = string.length();
                        int i3 = 0;
                        while (true) {
                            if (i3 >= length) {
                                strSubstring = string;
                                break;
                            }
                            if (string.charAt(i3) != '#') {
                                strSubstring = string.substring(0, i3);
                                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                                break;
                            }
                            i3++;
                        }
                        int iCoerceIn = RangesKt.coerceIn(strSubstring.length(), 1, 3);
                        arrayList.add(new MdBlock.Heading(iCoerceIn, StringsKt.trim((CharSequence) StringsKt.drop(string, iCoerceIn)).toString()));
                    }
                }
            }
            i2++;
        }
        return arrayList;
    }

    public static final void MarkdownText(final String markdown, final Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        Intrinsics.checkNotNullParameter(markdown, "markdown");
        Composer composerStartRestartGroup = composer.startRestartGroup(1937442715);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(MarkdownText)N(markdown,modifier)147@5475L46,148@5561L7,149@5600L7,151@5653L9969,151@5613L10009:MarkdownRenderer.kt#qonjpd");
        if ((i & 6) == 0) {
            i3 = (composerStartRestartGroup.changed(markdown) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i4 = i2 & 2;
        if (i4 != 0) {
            i3 |= 48;
        } else if ((i & 48) == 0) {
            i3 |= composerStartRestartGroup.changed(modifier) ? 32 : 16;
        }
        if (!composerStartRestartGroup.shouldExecute((i3 & 19) != 18, i3 & 1)) {
            composerStartRestartGroup.skipToGroupEnd();
        } else {
            if (i4 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1937442715, i3, -1, "com.example.ui.components.MarkdownText (MarkdownRenderer.kt:146)");
            }
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -2133354231, "CC(remember):MarkdownRenderer.kt#9igjgp");
            boolean z = (i3 & 14) == 4;
            Object objRememberedValue = composerStartRestartGroup.rememberedValue();
            if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = parseMarkdown(markdown);
                composerStartRestartGroup.updateRememberedValue(objRememberedValue);
            }
            final List list = (List) objRememberedValue;
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            ProvidableCompositionLocal<RadinExtraColors> localRadinColors = ThemeKt.getLocalRadinColors();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume = composerStartRestartGroup.consume(localRadinColors);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final RadinExtraColors radinExtraColors = (RadinExtraColors) objConsume;
            ProvidableCompositionLocal<Context> localContext = AndroidCompositionLocals_androidKt.getLocalContext();
            ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 2023513938, "CC(<get-current>):CompositionLocal.kt#9igjgp");
            Object objConsume2 = composerStartRestartGroup.consume(localContext);
            ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
            final Context context = (Context) objConsume2;
            SelectionContainerKt.SelectionContainer(modifier, ComposableLambdaKt.rememberComposableLambda(-306642792, true, new Function2() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda4
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownRendererKt.MarkdownText$lambda$1(list, radinExtraColors, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composerStartRestartGroup, 54), composerStartRestartGroup, ((i3 >> 3) & 14) | 48, 0);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            scopeUpdateScopeEndRestartGroup.updateScope(new Function2() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda5
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownRendererKt.MarkdownText$lambda$2(markdown, modifier, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    static final Unit MarkdownText$lambda$1(List list, final RadinExtraColors radinExtraColors, final Context context, Composer composer, int i) {
        int i2;
        String str;
        String str2;
        int i3;
        int i4;
        byte b;
        byte b2;
        int i5;
        TextStyle textStyleM7585copyp1EtxEg$default;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C152@5663L9953:MarkdownRenderer.kt#qonjpd");
        int i6 = 1;
        int i7 = 0;
        int i8 = 2;
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer2.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(-306642792, i, -1, "com.example.ui.components.MarkdownText.<anonymous> (MarkdownRenderer.kt:152)");
            }
            Arrangement.HorizontalOrVertical horizontalOrVerticalM739spacedBy0680j_4 = Arrangement.INSTANCE.m739spacedBy0680j_4(Dp.m8124constructorimpl(8.0f));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            int i9 = 6;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(horizontalOrVerticalM739spacedBy0680j_4, Alignment.INSTANCE.getStart(), composer2, 6);
            byte b3 = -1159599143;
            String str3 = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, companion);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            byte b4 = -553112988;
            String str4 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1593680913, "C:MarkdownRenderer.kt#qonjpd");
            composer2.startReplaceGroup(467051275);
            ComposerKt.sourceInformation(composer2, "");
            Iterator it = list.iterator();
            while (it.hasNext()) {
                final MdBlock mdBlock = (MdBlock) it.next();
                if (mdBlock instanceof MdBlock.Heading) {
                    composer2.startReplaceGroup(239102619);
                    ComposerKt.sourceInformation(composer2, "157@5900L52,163@6423L11,156@5859L612");
                    MdBlock.Heading heading = (MdBlock.Heading) mdBlock;
                    AnnotatedString annotatedStringM8670formatInlineMarkdownRPmYEkk = m8670formatInlineMarkdownRPmYEkk(heading.getText(), radinExtraColors.m8900getAccent0d7_KjU(), composer2, i7);
                    int level = heading.getLevel();
                    if (level == i6) {
                        composer2.startReplaceGroup(-685017051);
                        ComposerKt.sourceInformation(composer2, "159@6062L10");
                        textStyleM7585copyp1EtxEg$default = TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, i9).getTitleLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null);
                        composer2.endReplaceGroup();
                    } else if (level == i8) {
                        composer2.startReplaceGroup(-685013563);
                        ComposerKt.sourceInformation(composer2, "160@6170L10");
                        textStyleM7585copyp1EtxEg$default = TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, i9).getTitleMedium(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null);
                        composer2.endReplaceGroup();
                    } else {
                        composer2.startReplaceGroup(-685010039);
                        ComposerKt.sourceInformation(composer2, "161@6282L10");
                        textStyleM7585copyp1EtxEg$default = TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, i9).getBodyLarge(), 0L, 0L, FontWeight.INSTANCE.getSemiBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null);
                        composer2.endReplaceGroup();
                    }
                    str = str3;
                    i4 = i7;
                    str2 = str4;
                    i2 = i8;
                    TextKt.m3157TextZ58ophY(annotatedStringM8670formatInlineMarkdownRPmYEkk, null, MaterialTheme.INSTANCE.getColorScheme(composer2, i9).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, textStyleM7585copyp1EtxEg$default, composer, 0, 0, 262138);
                    composer2 = composer;
                    composer2.endReplaceGroup();
                } else {
                    int i10 = i7;
                    i2 = i8;
                    str = str3;
                    str2 = str4;
                    if (mdBlock instanceof MdBlock.Paragraph) {
                        composer2.startReplaceGroup(239792214);
                        ComposerKt.sourceInformation(composer2, "169@6606L52,170@6710L10,171@6782L11,168@6565L265");
                        TextKt.m3157TextZ58ophY(m8670formatInlineMarkdownRPmYEkk(((MdBlock.Paragraph) mdBlock).getText(), radinExtraColors.m8900getAccent0d7_KjU(), composer2, i10), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyLarge(), composer, 0, 0, 262138);
                        composer2 = composer;
                        composer2.endReplaceGroup();
                        i4 = i10;
                    } else if (mdBlock instanceof MdBlock.BulletItem) {
                        composer2.startReplaceGroup(240145335);
                        ComposerKt.sourceInformation(composer2, "176@6925L920");
                        Modifier modifierFillMaxWidth$default = SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null);
                        Alignment.Vertical top = Alignment.INSTANCE.getTop();
                        ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                        MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), top, composer2, 48);
                        ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                        int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, i10));
                        CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierFillMaxWidth$default);
                        Function0<ComposeUiNode> constructor2 = ComposeUiNode.INSTANCE.getConstructor();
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
                        Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyRowMeasurePolicy, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                        Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                        Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                        Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                        Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                        ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                        RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
                        ComposerKt.sourceInformationMarkerStart(composer2, -1632249822, "C182@7226L10,180@7113L332,187@7519L52,188@7627L10,189@7703L11,186@7474L345:MarkdownRenderer.kt#qonjpd");
                        MdBlock.BulletItem bulletItem = (MdBlock.BulletItem) mdBlock;
                        str2 = str2;
                        TextKt.m3156TextNvy7gAk(bulletItem.getBullet(), PaddingKt.m1051paddingqDBjuR0$default(Modifier.INSTANCE, 0.0f, 0.0f, Dp.m8124constructorimpl(8.0f), 0.0f, 11, null), radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyLarge(), 0L, 0L, FontWeight.INSTANCE.getBold(), null, null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777211, null), composer, 48, 0, 131064);
                        i3 = 6;
                        TextKt.m3157TextZ58ophY(m8670formatInlineMarkdownRPmYEkk(bulletItem.getText(), radinExtraColors.m8900getAccent0d7_KjU(), composer, i10), RowScope.weight$default(rowScopeInstance, Modifier.INSTANCE, 1.0f, false, 2, null), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, MaterialTheme.INSTANCE.getTypography(composer, 6).getBodyLarge(), composer, 0, 0, 262136);
                        composer2 = composer;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endReplaceGroup();
                        str = str;
                        i5 = 1;
                        i4 = 0;
                        b = -553112988;
                        b2 = -1159599143;
                    } else {
                        i3 = 6;
                        if (mdBlock instanceof MdBlock.Quote) {
                            composer2.startReplaceGroup(241154974);
                            ComposerKt.sourceInformation(composer2, "200@8159L11,196@7935L1169");
                            Modifier modifierM1047padding3ABfNKs = PaddingKt.m1047padding3ABfNKs(BackgroundKt.m285backgroundbw27NRU$default(ClipKt.clip(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f))), MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainerLow(), null, 2, null), Dp.m8124constructorimpl(12.0f));
                            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
                            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
                            MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), centerVertically, composer2, 48);
                            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, str);
                            int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
                            CompositionLocalMap currentCompositionLocalMap3 = composer2.getCurrentCompositionLocalMap();
                            Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer2, modifierM1047padding3ABfNKs);
                            Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                            ComposerKt.sourceInformationMarkerStart(composer2, -553112988, str2);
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
                            Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                            Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                            Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                            Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                            Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
                            RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                            ComposerKt.sourceInformationMarkerStart(composer2, 789503906, "C204@8373L283,210@8685L40,212@8799L52,213@8907L10,214@9019L11,211@8754L324:MarkdownRenderer.kt#qonjpd");
                            SpacerKt.Spacer(BackgroundKt.m284backgroundbw27NRU(SizeKt.m1100height3ABfNKs(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(3.0f)), Dp.m8124constructorimpl(28.0f)), radinExtraColors.m8900getAccent0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(2.0f))), composer2, 0);
                            SpacerKt.Spacer(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(10.0f)), composer2, 6);
                            str = str;
                            b2 = -1159599143;
                            i4 = 0;
                            str2 = str2;
                            b = -553112988;
                            TextKt.m3157TextZ58ophY(m8670formatInlineMarkdownRPmYEkk(((MdBlock.Quote) mdBlock).getText(), radinExtraColors.m8900getAccent0d7_KjU(), composer2, 0), null, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getOnSurfaceVariant(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer2, 6).getBodyMedium(), 0L, 0L, null, FontStyle.m7681boximpl(FontStyle.INSTANCE.m7690getItalic_LCdwA()), null, null, null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777207, null), composer, 0, 0, 262138);
                            composer2 = composer;
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endNode();
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            ComposerKt.sourceInformationMarkerEnd(composer2);
                            composer2.endReplaceGroup();
                        } else {
                            str2 = str2;
                            str = str;
                            i4 = 0;
                            b = -553112988;
                            b2 = -1159599143;
                            if (mdBlock instanceof MdBlock.Divider) {
                                composer2.startReplaceGroup(242399531);
                                ComposerKt.sourceInformation(composer2, "220@9196L180");
                                DividerKt.m2483HorizontalDivider9IZ8Weo(PaddingKt.m1049paddingVpY3zN4$default(Modifier.INSTANCE, 0.0f, Dp.m8124constructorimpl(4.0f), 1, null), 0.0f, radinExtraColors.m8904getSubtleBorder0d7_KjU(), composer2, 6, 2);
                                composer2.endReplaceGroup();
                            } else if (mdBlock instanceof MdBlock.Table) {
                                composer2.startReplaceGroup(242721993);
                                ComposerKt.sourceInformation(composer2, "227@9542L2650,227@9466L2726");
                                CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(2049343142, true, new Function2() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda0
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MarkdownRendererKt.MarkdownText$lambda$1$0$0$2(radinExtraColors, mdBlock, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                composer2.endReplaceGroup();
                                i5 = 1;
                            } else {
                                if (!(mdBlock instanceof MdBlock.CodeBlock)) {
                                    composer2.startReplaceGroup(-685017125);
                                    composer2.endReplaceGroup();
                                    throw new NoWhenBranchMatchedException();
                                }
                                composer2.startReplaceGroup(245536173);
                                ComposerKt.sourceInformation(composer2, "274@12362L3190,274@12286L3266");
                                i5 = 1;
                                CompositionLocalKt.CompositionLocalProvider(CompositionLocalsKt.getLocalLayoutDirection().provides(LayoutDirection.Ltr), ComposableLambdaKt.rememberComposableLambda(243839847, true, new Function2() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda1
                                    @Override // kotlin.jvm.functions.Function2
                                    public final Object invoke(Object obj, Object obj2) {
                                        return MarkdownRendererKt.MarkdownText$lambda$1$0$0$3(radinExtraColors, mdBlock, context, (Composer) obj, ((Integer) obj2).intValue());
                                    }
                                }, composer2, 54), composer2, ProvidedValue.$stable | 48);
                                composer2.endReplaceGroup();
                            }
                        }
                        i5 = 1;
                    }
                    i9 = i3;
                    i6 = i5;
                    str3 = str;
                    i7 = i4;
                    str4 = str2;
                    i8 = i2;
                    b4 = b;
                    b3 = b2;
                }
                i3 = 6;
                i5 = 1;
                b = -553112988;
                b2 = -1159599143;
                i9 = i3;
                i6 = i5;
                str3 = str;
                i7 = i4;
                str4 = str2;
                i8 = i2;
                b4 = b;
                b3 = b2;
            }
            composer2.endReplaceGroup();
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
    public static final Unit MarkdownText$lambda$1$0$0$2(RadinExtraColors radinExtraColors, MdBlock mdBlock, Composer composer, int i) {
        int i2;
        long surfaceContainerLow;
        Composer composer2 = composer;
        ComposerKt.sourceInformation(composer2, "C231@9738L21,228@9572L2594:MarkdownRenderer.kt#qonjpd");
        boolean z = false;
        if (!composer2.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(2049343142, i, -1, "com.example.ui.components.MarkdownText.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MarkdownRenderer.kt:228)");
            }
            Modifier modifierM296borderxT4_qwU = BorderKt.m296borderxT4_qwU(ClipKt.clip(ScrollKt.horizontalScroll$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), ScrollKt.rememberScrollState(0, composer2, 0, 1), false, null, false, 14, null), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f))), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(12.0f)));
            ComposerKt.sourceInformationMarkerStart(composer2, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer2, 0);
            byte b = -1159599143;
            String str = "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh";
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composer2, modifierM296borderxT4_qwU);
            Function0<ComposeUiNode> constructor = ComposeUiNode.INSTANCE.getConstructor();
            byte b2 = -553112988;
            String str2 = "CC(ReusableComposeNode)N(factory,update,content)410@16187L9:Composables.kt#9igjgp";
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
            ComposerKt.sourceInformationMarkerStart(composer2, 1444310872, "C237@10124L11,235@9997L828,249@10858L51:MarkdownRenderer.kt#qonjpd");
            int i3 = 6;
            Modifier modifierM1048paddingVpY3zN4 = PaddingKt.m1048paddingVpY3zN4(BackgroundKt.m285backgroundbw27NRU$default(Modifier.INSTANCE, MaterialTheme.INSTANCE.getColorScheme(composer2, 6).getSurfaceContainer(), null, 2, null), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(8.0f));
            char c = 42059;
            String str3 = "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer2, 0);
            ComposerKt.sourceInformationMarkerStart(composer2, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer2, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer2.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer2, modifierM1048paddingVpY3zN4);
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
            String str4 = "C101@5233L9:Row.kt#2w3rfo";
            ComposerKt.sourceInformationMarkerStart(composer2, 1456264949, "C101@5233L9:Row.kt#2w3rfo");
            RowScopeInstance rowScopeInstance = RowScopeInstance.INSTANCE;
            String str5 = "C:MarkdownRenderer.kt#qonjpd";
            ComposerKt.sourceInformationMarkerStart(composer2, -1108621031, "C:MarkdownRenderer.kt#qonjpd");
            composer2.startReplaceGroup(-1282687524);
            ComposerKt.sourceInformation(composer2, "*243@10518L10,241@10387L366");
            MdBlock.Table table = (MdBlock.Table) mdBlock;
            Iterator<T> it = table.getHeaders().iterator();
            while (it.hasNext()) {
                TextKt.m3156TextNvy7gAk((String) it.next(), PaddingKt.m1051paddingqDBjuR0$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(116.0f)), 0.0f, 0.0f, Dp.m8124constructorimpl(8.0f), 0.0f, 11, null), radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, MaterialTheme.INSTANCE.getTypography(composer2, i3).getLabelLarge(), composer, 48, 0, 131064);
                composer2 = composer;
                str5 = str5;
                str4 = str4;
                str3 = str3;
                str2 = str2;
                str = str;
                i3 = 6;
                b = -1159599143;
                z = false;
                c = 42059;
                b2 = -553112988;
            }
            String str6 = str;
            String str7 = str3;
            String str8 = str4;
            String str9 = str2;
            String str10 = str5;
            composer.endReplaceGroup();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            Composer composer3 = composer;
            DividerKt.m2483HorizontalDivider9IZ8Weo(null, 0.0f, radinExtraColors.m8904getSubtleBorder0d7_KjU(), composer3, 0, 3);
            composer3.startReplaceGroup(1986282959);
            ComposerKt.sourceInformation(composer3, "*251@11018L1084");
            int i4 = 0;
            for (Object obj : table.getRows()) {
                int i5 = i4 + 1;
                if (i4 < 0) {
                    CollectionsKt.throwIndexOverflow();
                }
                List<String> list = (List) obj;
                Modifier.Companion companion = Modifier.INSTANCE;
                if (i4 % 2 == 0) {
                    composer3.startReplaceGroup(-1799180002);
                    ComposerKt.sourceInformation(composer3, "254@11220L11");
                    i2 = 6;
                    surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer3, 6).getSurface();
                    composer3.endReplaceGroup();
                } else {
                    i2 = 6;
                    composer3.startReplaceGroup(-1799177206);
                    ComposerKt.sourceInformation(composer3, "255@11307L11");
                    surfaceContainerLow = MaterialTheme.INSTANCE.getColorScheme(composer3, 6).getSurfaceContainerLow();
                    composer3.endReplaceGroup();
                }
                Modifier modifierM1048paddingVpY3zN5 = PaddingKt.m1048paddingVpY3zN4(BackgroundKt.m285backgroundbw27NRU$default(companion, surfaceContainerLow, null, 2, null), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(8.0f));
                String str11 = str7;
                char c2 = 42059;
                ComposerKt.sourceInformationMarkerStart(composer3, 844473419, str11);
                boolean z2 = false;
                MeasurePolicy measurePolicyRowMeasurePolicy2 = RowKt.rowMeasurePolicy(Arrangement.INSTANCE.getStart(), Alignment.INSTANCE.getTop(), composer3, 0);
                String str12 = str6;
                byte b3 = -1159599143;
                ComposerKt.sourceInformationMarkerStart(composer3, -1159599143, str12);
                int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer3, 0));
                CompositionLocalMap currentCompositionLocalMap3 = composer3.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composer3, modifierM1048paddingVpY3zN5);
                Function0<ComposeUiNode> constructor3 = ComposeUiNode.INSTANCE.getConstructor();
                String str13 = str9;
                byte b4 = -553112988;
                ComposerKt.sourceInformationMarkerStart(composer3, -553112988, str13);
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
                Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyRowMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                String str14 = str8;
                char c3 = 55029;
                ComposerKt.sourceInformationMarkerStart(composer3, 1456264949, str14);
                RowScopeInstance rowScopeInstance2 = RowScopeInstance.INSTANCE;
                String str15 = str10;
                ComposerKt.sourceInformationMarkerStart(composer3, -1679496588, str15);
                composer3.startReplaceGroup(361464811);
                ComposerKt.sourceInformation(composer3, "*262@11759L10,263@11851L11,260@11622L400");
                for (String str16 : list) {
                    TextStyle bodySmall = MaterialTheme.INSTANCE.getTypography(composer3, i2).getBodySmall();
                    TextKt.m3156TextNvy7gAk(str16, PaddingKt.m1051paddingqDBjuR0$default(SizeKt.m1119width3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(116.0f)), 0.0f, 0.0f, Dp.m8124constructorimpl(8.0f), 0.0f, 11, null), MaterialTheme.INSTANCE.getColorScheme(composer3, i2).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, bodySmall, composer, 48, 0, 131064);
                    composer3 = composer;
                    b3 = b3;
                    z2 = z2;
                    str11 = str11;
                    str14 = str14;
                    str15 = str15;
                    c3 = c3;
                    c2 = c2;
                    str13 = str13;
                    b4 = b4;
                    str12 = str12;
                    i2 = i2;
                }
                str6 = str12;
                str9 = str13;
                composer.endReplaceGroup();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                ComposerKt.sourceInformationMarkerEnd(composer);
                composer3 = composer;
                i4 = i5;
                str7 = str11;
                str8 = str14;
                str10 = str15;
            }
            composer.endReplaceGroup();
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
    public static final Unit MarkdownText$lambda$1$0$0$3$0(final MdBlock mdBlock, RadinExtraColors radinExtraColors, final Context context, Composer composer, int i) {
        ComposerKt.sourceInformation(composer, "C282@12902L2594:MarkdownRenderer.kt#qonjpd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1235174508, i, -1, "com.example.ui.components.MarkdownText.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MarkdownRenderer.kt:282)");
            }
            ComposerKt.sourceInformationMarkerStart(composer, 1341605231, "CC(Column)N(modifier,verticalArrangement,horizontalAlignment,content)87@4443L61,88@4509L134:Column.kt#2w3rfo");
            Modifier.Companion companion = Modifier.INSTANCE;
            MeasurePolicy measurePolicyColumnMeasurePolicy = ColumnKt.columnMeasurePolicy(Arrangement.INSTANCE.getTop(), Alignment.INSTANCE.getStart(), composer, 0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 830174126, "C286@13142L11,283@12947L1743,311@14854L10,316@15196L11,318@15341L21,309@14727L735:MarkdownRenderer.kt#qonjpd");
            Modifier modifierM1050paddingqDBjuR0 = PaddingKt.m1050paddingqDBjuR0(BackgroundKt.m285backgroundbw27NRU$default(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Color.m5311copywmQWz5c$default(MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerHigh(), 0.7f, 0.0f, 0.0f, 0.0f, 14, null), null, 2, null), Dp.m8124constructorimpl(12.0f), Dp.m8124constructorimpl(2.0f), Dp.m8124constructorimpl(4.0f), Dp.m8124constructorimpl(2.0f));
            Arrangement.HorizontalOrVertical spaceBetween = Arrangement.INSTANCE.getSpaceBetween();
            Alignment.Vertical centerVertically = Alignment.INSTANCE.getCenterVertically();
            ComposerKt.sourceInformationMarkerStart(composer, 844473419, "CC(Row)N(modifier,horizontalArrangement,verticalAlignment,content)99@5125L58,100@5188L131:Row.kt#2w3rfo");
            MeasurePolicy measurePolicyRowMeasurePolicy = RowKt.rowMeasurePolicy(spaceBetween, centerVertically, composer, 54);
            ComposerKt.sourceInformationMarkerStart(composer, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
            int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composer, 0));
            CompositionLocalMap currentCompositionLocalMap2 = composer.getCurrentCompositionLocalMap();
            Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composer, modifierM1050paddingqDBjuR0);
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
            ComposerKt.sourceInformationMarkerStart(composer, 2027873242, "C293@13700L10,291@13561L318,297@13986L132,296@13920L732:MarkdownRenderer.kt#qonjpd");
            MdBlock.CodeBlock codeBlock = (MdBlock.CodeBlock) mdBlock;
            TextKt.m3156TextNvy7gAk(codeBlock.getLanguage(), null, radinExtraColors.m8900getAccent0d7_KjU(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getLabelSmall(), 0L, 0L, null, null, null, TypeKt.getJetBrainsMonoFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, 0L, null, null, null, 0, 0, null, 16777183, null), composer, 0, 0, 131066);
            ComposerKt.sourceInformationMarkerStart(composer, -765856086, "CC(remember):MarkdownRenderer.kt#9igjgp");
            boolean zChangedInstance = composer.changedInstance(context) | composer.changedInstance(mdBlock);
            Object objRememberedValue = composer.rememberedValue();
            if (zChangedInstance || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                objRememberedValue = new Function0() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return MarkdownRendererKt.MarkdownText$lambda$1$0$0$3$0$0$0$0$0(context, mdBlock);
                    }
                };
                composer.updateRememberedValue(objRememberedValue);
            }
            ComposerKt.sourceInformationMarkerEnd(composer);
            IconButtonKt.IconButton((Function0) objRememberedValue, null, false, null, null, null, ComposableSingletons$MarkdownRendererKt.INSTANCE.getLambda$2072211684$app(), composer, 1572864, 62);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            composer.endNode();
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            ComposerKt.sourceInformationMarkerEnd(composer);
            TextKt.m3156TextNvy7gAk(codeBlock.getCode(), PaddingKt.m1047padding3ABfNKs(ScrollKt.horizontalScroll$default(Modifier.INSTANCE, ScrollKt.rememberScrollState(0, composer, 0, 1), false, null, false, 14, null), Dp.m8124constructorimpl(12.0f)), MaterialTheme.INSTANCE.getColorScheme(composer, 6).getOnSurface(), null, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, TextStyle.m7585copyp1EtxEg$default(MaterialTheme.INSTANCE.getTypography(composer, 6).getBodySmall(), 0L, TextUnitKt.getSp(12.5d), null, null, null, TypeKt.getJetBrainsMonoFontFamily(), null, 0L, null, null, null, 0L, null, null, null, 0, 0, TextUnitKt.getSp(19), null, null, null, 0, 0, null, 16646109, null), composer, 0, 0, 131064);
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
    public static final Unit MarkdownText$lambda$1$0$0$3$0$0$0$0$0(Context context, MdBlock mdBlock) {
        copyToClipboard$default(context, ((MdBlock.CodeBlock) mdBlock).getCode(), null, 4, null);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: formatInlineMarkdown-RPmYEkk, reason: not valid java name */
    private static final AnnotatedString m8670formatInlineMarkdownRPmYEkk(String str, long j, Composer composer, int i) {
        String str2;
        ComposerKt.sourceInformationMarkerStart(composer, 1034356273, "C(formatInlineMarkdown)N(text,accent:c#ui.graphics.Color)333@15752L2967:MarkdownRenderer.kt#qonjpd");
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventStart(1034356273, i, -1, "com.example.ui.components.formatInlineMarkdown (MarkdownRenderer.kt:333)");
        }
        ComposerKt.sourceInformationMarkerStart(composer, 1878939336, "CC(remember):MarkdownRenderer.kt#9igjgp");
        j = j;
        boolean z = ((((i & 112) ^ 48) > 32 && composer.changed(j)) || (i & 48) == 32) | ((((i & 14) ^ 6) > 4 && composer.changed(str)) || (i & 6) == 4);
        Object objRememberedValue = composer.rememberedValue();
        if (z || objRememberedValue == Composer.INSTANCE.getEmpty()) {
            String str3 = null;
            AnnotatedString.Builder builder = new AnnotatedString.Builder(0, 1, null);
            int i2 = 0;
            while (i2 < str.length()) {
                if (StringsKt.startsWith$default(str, "**", i2, false, 4, (Object) null)) {
                    int i3 = i2 + 2;
                    int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str, "**", i3, false, 4, (Object) null);
                    if (iIndexOf$default <= i3) {
                        builder.append("**");
                        i2 = i3;
                    } else {
                        int iPushStyle = builder.pushStyle(new SpanStyle(0L, 0L, FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65531, (DefaultConstructorMarker) null));
                        try {
                            String strSubstring = str.substring(i3, iIndexOf$default);
                            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                            builder.append(strSubstring);
                            Unit unit = Unit.INSTANCE;
                            builder.pop(iPushStyle);
                            i2 = iIndexOf$default + 2;
                        } catch (Throwable th) {
                            builder.pop(iPushStyle);
                            throw th;
                        }
                    }
                } else if (StringsKt.startsWith$default(str, "`", i2, false, 4, (Object) null)) {
                    int i4 = i2 + 1;
                    int iIndexOf$default2 = StringsKt.indexOf$default((CharSequence) str, '`', i4, false, 4, (Object) null);
                    i2 = i4;
                    if (iIndexOf$default2 <= i2) {
                        builder.append('`');
                        j = j;
                    } else {
                        str2 = str3;
                        int iPushStyle2 = builder.pushStyle(new SpanStyle(j, TextUnitKt.getSp(13), (FontWeight) null, (FontStyle) null, (FontSynthesis) null, TypeKt.getJetBrainsMonoFontFamily(), (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 65500, (DefaultConstructorMarker) null));
                        try {
                            String strSubstring2 = str.substring(i2, iIndexOf$default2);
                            Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                            builder.append(strSubstring2);
                            Unit unit2 = Unit.INSTANCE;
                            builder.pop(iPushStyle2);
                            i2 = iIndexOf$default2 + 1;
                            str3 = str2;
                        } catch (Throwable th2) {
                            builder.pop(iPushStyle2);
                            throw th2;
                        }
                    }
                } else {
                    str2 = str3;
                    if (str.charAt(i2) == '@') {
                        int i5 = i2 + 1;
                        int i6 = i5;
                        while (i6 < str.length() && (Character.isLetterOrDigit(str.charAt(i6)) || str.charAt(i6) == '_')) {
                            i6++;
                        }
                        String strSubstring3 = str.substring(i2, i6);
                        Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                        String strTelegramUrlOrNull = strSubstring3.length() >= 5 ? RadinCreatorIdentity.INSTANCE.telegramUrlOrNull(strSubstring3) : str2;
                        if (strTelegramUrlOrNull == null) {
                            builder.append('@');
                            i2 = i5;
                            str3 = str2;
                        } else {
                            int i7 = i6;
                            int iPushLink = builder.pushLink(new LinkAnnotation.Url(strTelegramUrlOrNull, new TextLinkStyles(new SpanStyle(j, 0L, FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, (FontFamily) null, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, TextDecoration.INSTANCE.getUnderline(), (Shadow) null, (PlatformSpanStyle) null, (DrawStyle) null, 61434, (DefaultConstructorMarker) null), null, null, null, 14, null), null, 4, null));
                            try {
                                builder.append(strSubstring3);
                                Unit unit3 = Unit.INSTANCE;
                                builder.pop(iPushLink);
                                j = j;
                                str3 = str2;
                                i2 = i7;
                            } catch (Throwable th3) {
                                builder.pop(iPushLink);
                                throw th3;
                            }
                        }
                    } else {
                        builder.append(str.charAt(i2));
                        i2++;
                        str3 = str2;
                    }
                }
            }
            objRememberedValue = builder.toAnnotatedString();
            composer.updateRememberedValue(objRememberedValue);
        }
        AnnotatedString annotatedString = (AnnotatedString) objRememberedValue;
        ComposerKt.sourceInformationMarkerEnd(composer);
        if (ComposerKt.isTraceInProgress()) {
            ComposerKt.traceEventEnd();
        }
        ComposerKt.sourceInformationMarkerEnd(composer);
        return annotatedString;
    }

    public static /* synthetic */ void copyToClipboard$default(Context context, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = "RADIN BOT";
        }
        copyToClipboard(context, str, str2);
    }

    public static final void copyToClipboard(Context context, String text, String label) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(label, "label");
        Object systemService = context.getSystemService("clipboard");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setPrimaryClip(ClipData.newPlainText(label, text));
        Toast.makeText(context, "Copied", 0).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit MarkdownText$lambda$1$0$0$3(final RadinExtraColors radinExtraColors, final MdBlock mdBlock, final Context context, Composer composer, int i) {
        long surfaceContainer;
        ComposerKt.sourceInformation(composer, "C281@12868L2658,275@12392L3134:MarkdownRenderer.kt#qonjpd");
        if (!composer.shouldExecute((i & 3) != 2, i & 1)) {
            composer.skipToGroupEnd();
        } else {
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(243839847, i, -1, "com.example.ui.components.MarkdownText.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MarkdownRenderer.kt:275)");
            }
            RoundedCornerShape roundedCornerShapeM1377RoundedCornerShape0680j_4 = RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f));
            if (radinExtraColors.isDark()) {
                composer.startReplaceGroup(-1893102019);
                ComposerKt.sourceInformation(composer, "277@12546L11");
                surfaceContainer = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainerLowest();
            } else {
                composer.startReplaceGroup(-1893100297);
                ComposerKt.sourceInformation(composer, "277@12600L11");
                surfaceContainer = MaterialTheme.INSTANCE.getColorScheme(composer, 6).getSurfaceContainer();
            }
            composer.endReplaceGroup();
            SurfaceKt.m3013SurfaceT9BRK9s(BorderKt.m296borderxT4_qwU(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), Dp.m8124constructorimpl(1.0f), radinExtraColors.m8904getSubtleBorder0d7_KjU(), RoundedCornerShapeKt.m1377RoundedCornerShape0680j_4(Dp.m8124constructorimpl(14.0f))), roundedCornerShapeM1377RoundedCornerShape0680j_4, surfaceContainer, 0L, 0.0f, 0.0f, null, ComposableLambdaKt.rememberComposableLambda(1235174508, true, new Function2() { // from class: com.example.ui.components.MarkdownRendererKt$$ExternalSyntheticLambda3
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return MarkdownRendererKt.MarkdownText$lambda$1$0$0$3$0(mdBlock, radinExtraColors, context, (Composer) obj, ((Integer) obj2).intValue());
                }
            }, composer, 54), composer, 12582912, 120);
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventEnd();
            }
        }
        return Unit.INSTANCE;
    }
}
