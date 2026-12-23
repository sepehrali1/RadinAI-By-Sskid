package com.example.ui.components;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.compose.foundation.BackgroundKt;
import androidx.compose.foundation.BorderKt;
import androidx.compose.foundation.CanvasKt;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.BoxScopeInstance;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.shape.RoundedCornerShapeKt;
import androidx.compose.material.icons.Icons;
import androidx.compose.material.icons.rounded.AbcKt;
import androidx.compose.material.icons.rounded.AnalyticsKt;
import androidx.compose.material.icons.rounded.AutoAwesomeKt;
import androidx.compose.material.icons.rounded.AutoStoriesKt;
import androidx.compose.material.icons.rounded.BiotechKt;
import androidx.compose.material.icons.rounded.BoltKt;
import androidx.compose.material.icons.rounded.BrushKt;
import androidx.compose.material.icons.rounded.BubbleChartKt;
import androidx.compose.material.icons.rounded.BusinessCenterKt;
import androidx.compose.material.icons.rounded.CodeKt;
import androidx.compose.material.icons.rounded.EditNoteKt;
import androidx.compose.material.icons.rounded.EngineeringKt;
import androidx.compose.material.icons.rounded.ExploreKt;
import androidx.compose.material.icons.rounded.FitnessCenterKt;
import androidx.compose.material.icons.rounded.FlightTakeoffKt;
import androidx.compose.material.icons.rounded.ForumKt;
import androidx.compose.material.icons.rounded.FunctionsKt;
import androidx.compose.material.icons.rounded.GamepadKt;
import androidx.compose.material.icons.rounded.HistoryEduKt;
import androidx.compose.material.icons.rounded.Inventory2Kt;
import androidx.compose.material.icons.rounded.LayersKt;
import androidx.compose.material.icons.rounded.LightbulbKt;
import androidx.compose.material.icons.rounded.LocalFireDepartmentKt;
import androidx.compose.material.icons.rounded.ManageSearchKt;
import androidx.compose.material.icons.rounded.MemoryKt;
import androidx.compose.material.icons.rounded.MenuBookKt;
import androidx.compose.material.icons.rounded.MovieKt;
import androidx.compose.material.icons.rounded.MusicNoteKt;
import androidx.compose.material.icons.rounded.NewspaperKt;
import androidx.compose.material.icons.rounded.PaletteKt;
import androidx.compose.material.icons.rounded.PianoKt;
import androidx.compose.material.icons.rounded.PsychologyKt;
import androidx.compose.material.icons.rounded.PublicKt;
import androidx.compose.material.icons.rounded.RecordVoiceOverKt;
import androidx.compose.material.icons.rounded.RocketLaunchKt;
import androidx.compose.material.icons.rounded.SchoolKt;
import androidx.compose.material.icons.rounded.ScienceKt;
import androidx.compose.material.icons.rounded.SelfImprovementKt;
import androidx.compose.material.icons.rounded.ShieldKt;
import androidx.compose.material.icons.rounded.SmartToyKt;
import androidx.compose.material.icons.rounded.SportsEsportsKt;
import androidx.compose.material.icons.rounded.TouchAppKt;
import androidx.compose.material.icons.rounded.TranslateKt;
import androidx.compose.material3.IconKt;
import androidx.compose.runtime.Applier;
import androidx.compose.runtime.ComposablesKt;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.CompositionLocalMap;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.ScopeUpdateScope;
import androidx.compose.runtime.Updater;
import androidx.compose.ui.Alignment;
import androidx.compose.ui.ComposedModifierKt;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.draw.ClipKt;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.Size;
import androidx.compose.ui.graphics.Brush;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorKt;
import androidx.compose.ui.graphics.drawscope.DrawScope;
import androidx.compose.ui.graphics.drawscope.Stroke;
import androidx.compose.ui.graphics.vector.ImageVector;
import androidx.compose.ui.layout.MeasurePolicy;
import androidx.compose.ui.node.ComposeUiNode;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.Dp;
import com.example.data.model.RadinPersonality;
import io.ktor.client.utils.CacheControl;
import io.ktor.http.ContentDisposition;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: PersonalityAvatar.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000N\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001f\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0003\u001a=\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u0011H\u0007b\u0002\b\u0014b\f\b\u0015\u0012\b\b\u0016\u0012\u0004\b\b(\u0017¢\u0006\u0004\b\u0012\u0010\u0013\"\u0017\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"#\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u001d0\u0019¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001b¨\u0006\u001f"}, d2 = {"parseHexColor", "Landroidx/compose/ui/graphics/Color;", "hex", "", "fallback", "parseHexColor-4WTKRHQ", "(Ljava/lang/String;J)J", "personalityIconForKey", "Landroidx/compose/ui/graphics/vector/ImageVector;", "key", "PersonalityAvatar", "", "personality", "Lcom/example/data/model/RadinPersonality;", ContentDisposition.Parameters.Size, "Landroidx/compose/ui/unit/Dp;", "modifier", "Landroidx/compose/ui/Modifier;", "PersonalityAvatar-uFdPcIQ", "(Lcom/example/data/model/RadinPersonality;FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/Composer;II)V", "Landroidx/compose/runtime/Composable;", "Landroidx/compose/runtime/ComposableTarget;", "applier", "androidx.compose.ui.UiComposable", "PERSONALITY_ICON_CHOICES", "", "getPERSONALITY_ICON_CHOICES", "()Ljava/util/List;", "PERSONALITY_COLOR_PRESETS", "Lkotlin/Pair;", "getPERSONALITY_COLOR_PRESETS", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class PersonalityAvatarKt {
    private static final List<String> PERSONALITY_ICON_CHOICES = CollectionsKt.listOf((Object[]) new String[]{"sparkles", "code", "science", "school", "psychology", "shield", "palette", "movie", "music_note", "rocket_launch", "bolt", CacheControl.PUBLIC, "sports_esports", "translate", "lightbulb", "fitness_center", "forum", "auto_stories"});
    private static final List<Pair<String, String>> PERSONALITY_COLOR_PRESETS = CollectionsKt.listOf((Object[]) new Pair[]{TuplesKt.to("#00D4FF", "#1E6FFF"), TuplesKt.to("#A855F7", "#4F46E5"), TuplesKt.to("#10B981", "#0284C7"), TuplesKt.to("#F472B6", "#9333EA"), TuplesKt.to("#F59E0B", "#EF4444"), TuplesKt.to("#2DD4BF", "#0F766E"), TuplesKt.to("#60A5FA", "#1E3A8A"), TuplesKt.to("#FB7185", "#BE185D")});

    static final Unit PersonalityAvatar_uFdPcIQ$lambda$0(RadinPersonality radinPersonality, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8671PersonalityAvataruFdPcIQ(radinPersonality, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    static final Unit PersonalityAvatar_uFdPcIQ$lambda$2(RadinPersonality radinPersonality, float f, Modifier modifier, int i, int i2, Composer composer, int i3) {
        m8671PersonalityAvataruFdPcIQ(radinPersonality, f, modifier, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1), i2);
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: parseHexColor-4WTKRHQ$default, reason: not valid java name */
    public static /* synthetic */ long m8673parseHexColor4WTKRHQ$default(String str, long j, int i, Object obj) {
        if ((i & 2) != 0) {
            j = ColorKt.Color(4278244607L);
        }
        return m8672parseHexColor4WTKRHQ(str, j);
    }

    /* JADX INFO: renamed from: parseHexColor-4WTKRHQ, reason: not valid java name */
    public static final long m8672parseHexColor4WTKRHQ(String hex, long j) {
        Object objM9345constructorimpl;
        long jColor;
        Intrinsics.checkNotNullParameter(hex, "hex");
        try {
            Result.Companion companion = Result.INSTANCE;
            String strRemovePrefix = StringsKt.removePrefix(StringsKt.trim((CharSequence) hex).toString(), (CharSequence) "#");
            int length = strRemovePrefix.length();
            if (length == 6) {
                jColor = ColorKt.Color(Long.parseLong("FF" + strRemovePrefix, CharsKt.checkRadix(16)));
            } else {
                jColor = length != 8 ? j : ColorKt.Color(Long.parseLong(strRemovePrefix, CharsKt.checkRadix(16)));
            }
            objM9345constructorimpl = Result.m9345constructorimpl(Color.m5302boximpl(jColor));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM9345constructorimpl = Result.m9345constructorimpl(ResultKt.createFailure(th));
        }
        Color colorM5302boximpl = Color.m5302boximpl(j);
        if (Result.m9351isFailureimpl(objM9345constructorimpl)) {
            objM9345constructorimpl = colorM5302boximpl;
        }
        return ((Color) objM9345constructorimpl).m5322unboximpl();
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static final ImageVector personalityIconForKey(String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        switch (key.hashCode()) {
            case -1866190585:
                if (key.equals("edit_note")) {
                    return EditNoteKt.getEditNote(Icons.Rounded.INSTANCE);
                }
                break;
            case -1693017210:
                if (key.equals("analytics")) {
                    return AnalyticsKt.getAnalytics(Icons.Rounded.INSTANCE);
                }
                break;
            case -1637132693:
                if (key.equals("bubble_chart")) {
                    return BubbleChartKt.getBubbleChart(Icons.Rounded.INSTANCE);
                }
                break;
            case -1528249305:
                if (key.equals("local_fire_department")) {
                    return LocalFireDepartmentKt.getLocalFireDepartment(Icons.Rounded.INSTANCE);
                }
                break;
            case -1527291447:
                if (key.equals("menu_book")) {
                    return MenuBookKt.getMenuBook(Icons.Rounded.INSTANCE);
                }
                break;
            case -1443726872:
                if (key.equals("smart_toy")) {
                    return SmartToyKt.getSmartToy(Icons.Rounded.INSTANCE);
                }
                break;
            case -1309148525:
                if (key.equals("explore")) {
                    return ExploreKt.getExplore(Icons.Rounded.INSTANCE);
                }
                break;
            case -1216036753:
                if (key.equals("record_voice_over")) {
                    return RecordVoiceOverKt.getRecordVoiceOver(Icons.Rounded.INSTANCE);
                }
                break;
            case -1109732030:
                if (key.equals("layers")) {
                    return LayersKt.getLayers(Icons.Rounded.INSTANCE);
                }
                break;
            case -1077756671:
                if (key.equals("memory")) {
                    return MemoryKt.getMemory(Icons.Rounded.INSTANCE);
                }
                break;
            case -1055034935:
                if (key.equals("psychology")) {
                    return PsychologyKt.getPsychology(Icons.Rounded.INSTANCE);
                }
                break;
            case -977423767:
                if (key.equals(CacheControl.PUBLIC)) {
                    return PublicKt.getPublic(Icons.Rounded.INSTANCE);
                }
                break;
            case -907977868:
                if (key.equals("school")) {
                    return SchoolKt.getSchool(Icons.Rounded.INSTANCE);
                }
                break;
            case -903340183:
                if (key.equals("shield")) {
                    return ShieldKt.getShield(Icons.Rounded.INSTANCE);
                }
                break;
            case -891774254:
                if (key.equals("stylus")) {
                    return EditNoteKt.getEditNote(Icons.Rounded.INSTANCE);
                }
                break;
            case -798910853:
                if (key.equals("palette")) {
                    return PaletteKt.getPalette(Icons.Rounded.INSTANCE);
                }
                break;
            case -780170804:
                if (key.equals("music_note")) {
                    return MusicNoteKt.getMusicNote(Icons.Rounded.INSTANCE);
                }
                break;
            case -581250636:
                if (key.equals("business_center")) {
                    return BusinessCenterKt.getBusinessCenter(Icons.Rounded.INSTANCE);
                }
                break;
            case -470860273:
                if (key.equals("inventory_2")) {
                    return Inventory2Kt.getInventory2(Icons.Rounded.INSTANCE);
                }
                break;
            case -385578909:
                if (key.equals("self_improvement")) {
                    return SelfImprovementKt.getSelfImprovement(Icons.Rounded.INSTANCE);
                }
                break;
            case -195590303:
                if (key.equals("gamepad")) {
                    return GamepadKt.getGamepad(Icons.Rounded.INSTANCE);
                }
                break;
            case -170350748:
                if (key.equals("sports_esports")) {
                    return SportsEsportsKt.getSportsEsports(Icons.Rounded.INSTANCE);
                }
                break;
            case -140572773:
                if (key.equals("functions")) {
                    return FunctionsKt.getFunctions(Icons.Rounded.INSTANCE);
                }
                break;
            case -106824802:
                if (key.equals("biotech")) {
                    return BiotechKt.getBiotech(Icons.Rounded.INSTANCE);
                }
                break;
            case 96354:
                if (key.equals("abc")) {
                    return AbcKt.getAbc(Icons.Rounded.INSTANCE);
                }
                break;
            case 3029653:
                if (key.equals("bolt")) {
                    return BoltKt.getBolt(Icons.Rounded.INSTANCE);
                }
                break;
            case 3059181:
                if (key.equals("code")) {
                    return CodeKt.getCode(Icons.Rounded.INSTANCE);
                }
                break;
            case 94017338:
                if (key.equals("brush")) {
                    return BrushKt.getBrush(Icons.Rounded.INSTANCE);
                }
                break;
            case 97619233:
                if (key.equals("forum")) {
                    return ForumKt.getForum(Icons.Rounded.INSTANCE);
                }
                break;
            case 104087344:
                if (key.equals("movie")) {
                    return MovieKt.getMovie(Icons.Rounded.INSTANCE);
                }
                break;
            case 106004554:
                if (key.equals("orbit")) {
                    return AutoAwesomeKt.getAutoAwesome(Icons.Rounded.INSTANCE);
                }
                break;
            case 106659145:
                if (key.equals("piano")) {
                    return PianoKt.getPiano(Icons.Rounded.INSTANCE);
                }
                break;
            case 235455939:
                if (key.equals("auto_stories")) {
                    return AutoStoriesKt.getAutoStories(Icons.Rounded.INSTANCE);
                }
                break;
            case 284940738:
                if (key.equals("manage_search")) {
                    return ManageSearchKt.getManageSearch(Icons.Rounded.INSTANCE);
                }
                break;
            case 316232345:
                if (key.equals("newspaper")) {
                    return NewspaperKt.getNewspaper(Icons.Rounded.INSTANCE);
                }
                break;
            case 352334219:
                if (key.equals("history_edu")) {
                    return HistoryEduKt.getHistoryEdu(Icons.Rounded.INSTANCE);
                }
                break;
            case 364106017:
                if (key.equals("touch_app")) {
                    return TouchAppKt.getTouchApp(Icons.Rounded.INSTANCE);
                }
                break;
            case 686099231:
                if (key.equals("lightbulb")) {
                    return LightbulbKt.getLightbulb(Icons.Rounded.INSTANCE);
                }
                break;
            case 735331198:
                if (key.equals("rocket_launch")) {
                    return RocketLaunchKt.getRocketLaunch(Icons.Rounded.INSTANCE);
                }
                break;
            case 1052832078:
                if (key.equals("translate")) {
                    return TranslateKt.getTranslate(Icons.Rounded.INSTANCE);
                }
                break;
            case 1054944908:
                if (key.equals("fitness_center")) {
                    return FitnessCenterKt.getFitnessCenter(Icons.Rounded.INSTANCE);
                }
                break;
            case 1255805625:
                if (key.equals("flight_takeoff")) {
                    return FlightTakeoffKt.getFlightTakeoff(Icons.Rounded.INSTANCE);
                }
                break;
            case 1706610451:
                if (key.equals("engineering")) {
                    return EngineeringKt.getEngineering(Icons.Rounded.INSTANCE);
                }
                break;
            case 1918081636:
                if (key.equals("science")) {
                    return ScienceKt.getScience(Icons.Rounded.INSTANCE);
                }
                break;
        }
        return AutoAwesomeKt.getAutoAwesome(Icons.Rounded.INSTANCE);
    }

    /* JADX WARN: Code duplicated, block: B:26:0x0051  */
    /* JADX WARN: Code duplicated, block: B:27:0x0054  */
    /* JADX WARN: Code duplicated, block: B:29:0x0058  */
    /* JADX WARN: Code duplicated, block: B:31:0x0060  */
    /* JADX WARN: Code duplicated, block: B:32:0x0063  */
    /* JADX WARN: Code duplicated, block: B:37:0x0071  */
    /* JADX WARN: Code duplicated, block: B:38:0x0073  */
    /* JADX WARN: Code duplicated, block: B:41:0x007c A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:42:0x007e  */
    /* JADX WARN: Code duplicated, block: B:43:0x0085  */
    /* JADX WARN: Code duplicated, block: B:45:0x0088  */
    /* JADX WARN: Code duplicated, block: B:46:0x008d  */
    /* JADX WARN: Code duplicated, block: B:49:0x0094  */
    /* JADX WARN: Code duplicated, block: B:52:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:54:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:57:0x00d5  */
    /* JADX WARN: Code duplicated, block: B:60:0x00e0  */
    /* JADX WARN: Code duplicated, block: B:62:0x01fa  */
    /* JADX WARN: Code duplicated, block: B:65:0x0206  */
    /* JADX WARN: Code duplicated, block: B:66:0x020a  */
    /* JADX WARN: Code duplicated, block: B:69:0x0270  */
    /* JADX WARN: Code duplicated, block: B:71:0x0278  */
    /* JADX WARN: Code duplicated, block: B:74:0x02c2  */
    /* JADX WARN: Code duplicated, block: B:76:0x02c7  */
    /* JADX WARN: Code duplicated, block: B:79:0x02d3  */
    /* JADX WARN: Code duplicated, block: B:80:0x02e0 A[ORIG_RETURN, RETURN] */
    /* JADX WARN: Code duplicated, block: B:81:? A[RETURN, SYNTHETIC] */
    /* JADX INFO: renamed from: PersonalityAvatar-uFdPcIQ, reason: not valid java name */
    public static final void m8671PersonalityAvataruFdPcIQ(final RadinPersonality personality, float f, Modifier modifier, Composer composer, final int i, final int i2) {
        int i3;
        float f2;
        int i4;
        Modifier modifier2;
        int i5;
        boolean z;
        Composer composer2;
        final float f3;
        final Modifier modifier3;
        ScopeUpdateScope scopeUpdateScopeEndRestartGroup;
        Function2<? super Composer, ? super Integer, Unit> function2;
        float fM8124constructorimpl;
        Modifier.Companion companion;
        final long jM8672parseHexColor4WTKRHQ;
        Function0<ComposeUiNode> constructor;
        boolean zChanged;
        Object objRememberedValue;
        final float f4;
        final Modifier modifier4;
        Intrinsics.checkNotNullParameter(personality, "personality");
        Composer composerStartRestartGroup = composer.startRestartGroup(1855996224);
        ComposerKt.sourceInformation(composerStartRestartGroup, "C(PersonalityAvatar)N(personality,size:c#ui.unit.Dp,modifier)138@6155L1186:PersonalityAvatar.kt#qonjpd");
        if ((i & 6) == 0) {
            i3 = ((i & 8) == 0 ? composerStartRestartGroup.changed(personality) : composerStartRestartGroup.changedInstance(personality) ? 4 : 2) | i;
        } else {
            i3 = i;
        }
        int i6 = i2 & 2;
        if (i6 == 0) {
            if ((i & 48) == 0) {
                f2 = f;
                i3 |= composerStartRestartGroup.changed(f2) ? 32 : 16;
            }
            i4 = i2 & 4;
            if (i4 != 0) {
                if ((i & 384) == 0) {
                    modifier2 = modifier;
                    if (composerStartRestartGroup.changed(modifier2)) {
                        i5 = 256;
                    } else {
                        i5 = 128;
                    }
                    i3 |= i5;
                }
                if ((i3 & 147) != 146) {
                    z = true;
                } else {
                    z = false;
                }
                if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                    if (i6 != 0) {
                        fM8124constructorimpl = Dp.m8124constructorimpl(44.0f);
                    } else {
                        fM8124constructorimpl = f2;
                    }
                    if (i4 != 0) {
                        companion = Modifier.INSTANCE;
                    } else {
                        companion = modifier2;
                    }
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventStart(1855996224, i3, -1, "com.example.ui.components.PersonalityAvatar (PersonalityAvatar.kt:129)");
                    }
                    if (Intrinsics.areEqual(personality.getIconKey(), "panther")) {
                        composerStartRestartGroup.startReplaceGroup(-1425296892);
                        ComposerKt.sourceInformation(composerStartRestartGroup, "131@5862L63");
                        RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(fM8124constructorimpl, true, companion, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | (i3 & 896), 0);
                        f4 = fM8124constructorimpl;
                        modifier4 = companion;
                        composerStartRestartGroup.endReplaceGroup();
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                        if (scopeUpdateScopeEndRestartGroup != null) {
                            return;
                        } else {
                            function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda0
                                @Override // kotlin.jvm.functions.Function2
                                public final Object invoke(Object obj, Object obj2) {
                                    return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$0(personality, f4, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                                }
                            };
                        }
                    } else {
                        float f5 = fM8124constructorimpl;
                        modifier2 = companion;
                        composerStartRestartGroup.startReplaceGroup(-1425206558);
                        composerStartRestartGroup.endReplaceGroup();
                        jM8672parseHexColor4WTKRHQ = m8672parseHexColor4WTKRHQ(personality.getColorHex(), ColorKt.Color(4278244607L));
                        long jM8672parseHexColor4WTKRHQ2 = m8672parseHexColor4WTKRHQ(personality.getSecondaryColorHex(), ColorKt.Color(4280184831L));
                        ImageVector imageVectorPersonalityIconForKey = personalityIconForKey(personality.getIconKey());
                        Modifier modifierM298borderziNgDLE = BorderKt.m298borderziNgDLE(BackgroundKt.background$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(modifier2, f5), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278653478L)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ2, 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ, 0.25f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m8124constructorimpl(1.6f), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(jM8672parseHexColor4WTKRHQ), Color.m5302boximpl(jM8672parseHexColor4WTKRHQ2)}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                        Alignment center = Alignment.INSTANCE.getCenter();
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                        MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy = BoxKt.maybeCachedBoxMeasurePolicy(center, false);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                        int iHashCode = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                        CompositionLocalMap currentCompositionLocalMap = composerStartRestartGroup.getCurrentCompositionLocalMap();
                        Modifier modifierMaterializeModifier = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM298borderziNgDLE);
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
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954612765, "C154@6708L436,154@6669L475,166@7153L182:PersonalityAvatar.kt#qonjpd");
                        Modifier modifierM1114size3ABfNKs = SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, f5);
                        ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 246301722, "CC(remember):PersonalityAvatar.kt#9igjgp");
                        zChanged = composerStartRestartGroup.changed(jM8672parseHexColor4WTKRHQ);
                        objRememberedValue = composerStartRestartGroup.rememberedValue();
                        if (zChanged || objRememberedValue == Composer.INSTANCE.getEmpty()) {
                            objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                                }
                            };
                            composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                        }
                        ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                        CanvasKt.Canvas(modifierM1114size3ABfNKs, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                        IconKt.m2604Iconww6aTOc(imageVectorPersonalityIconForKey, personality.getName(), SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(0.48f * f5)), Color.INSTANCE.m5349getWhite0d7_KjU(), composerStartRestartGroup, 3072, 0);
                        composer2 = composerStartRestartGroup;
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        composer2.endNode();
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        ComposerKt.sourceInformationMarkerEnd(composer2);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                        f3 = f5;
                    }
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
                composer2 = composerStartRestartGroup;
                composer2.skipToGroupEnd();
                f3 = f2;
                modifier3 = modifier2;
                scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda2
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$2(personality, f3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                    scopeUpdateScopeEndRestartGroup.updateScope(function2);
                }
            }
            i3 |= 384;
            modifier2 = modifier;
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i6 != 0) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(44.0f);
                } else {
                    fM8124constructorimpl = f2;
                }
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855996224, i3, -1, "com.example.ui.components.PersonalityAvatar (PersonalityAvatar.kt:129)");
                }
                if (Intrinsics.areEqual(personality.getIconKey(), "panther")) {
                    composerStartRestartGroup.startReplaceGroup(-1425296892);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "131@5862L63");
                    RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(fM8124constructorimpl, true, companion, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | (i3 & 896), 0);
                    f4 = fM8124constructorimpl;
                    modifier4 = companion;
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$0(personality, f4, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    float f6 = fM8124constructorimpl;
                    modifier2 = companion;
                    composerStartRestartGroup.startReplaceGroup(-1425206558);
                    composerStartRestartGroup.endReplaceGroup();
                    jM8672parseHexColor4WTKRHQ = m8672parseHexColor4WTKRHQ(personality.getColorHex(), ColorKt.Color(4278244607L));
                    long jM8672parseHexColor4WTKRHQ3 = m8672parseHexColor4WTKRHQ(personality.getSecondaryColorHex(), ColorKt.Color(4280184831L));
                    ImageVector imageVectorPersonalityIconForKey2 = personalityIconForKey(personality.getIconKey());
                    Modifier modifierM298borderziNgDLE2 = BorderKt.m298borderziNgDLE(BackgroundKt.background$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(modifier2, f6), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278653478L)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ3, 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ, 0.25f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m8124constructorimpl(1.6f), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(jM8672parseHexColor4WTKRHQ), Color.m5302boximpl(jM8672parseHexColor4WTKRHQ3)}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                    Alignment center2 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy2 = BoxKt.maybeCachedBoxMeasurePolicy(center2, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode2 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap2 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier2 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM298borderziNgDLE2);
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
                    Composer composerM4432constructorimpl2 = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl2, measurePolicyMaybeCachedBoxMeasurePolicy2, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl2, currentCompositionLocalMap2, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl2, Integer.valueOf(iHashCode2), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl2, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl2, modifierMaterializeModifier2, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance2 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954612765, "C154@6708L436,154@6669L475,166@7153L182:PersonalityAvatar.kt#qonjpd");
                    Modifier modifierM1114size3ABfNKs2 = SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, f6);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 246301722, "CC(remember):PersonalityAvatar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(jM8672parseHexColor4WTKRHQ);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierM1114size3ABfNKs2, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    IconKt.m2604Iconww6aTOc(imageVectorPersonalityIconForKey2, personality.getName(), SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(0.48f * f6)), Color.INSTANCE.m5349getWhite0d7_KjU(), composerStartRestartGroup, 3072, 0);
                    composer2 = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = f6;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            f3 = f2;
            modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$2(personality, f3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
        }
        i3 |= 48;
        f2 = f;
        i4 = i2 & 4;
        if (i4 != 0) {
            if ((i & 384) == 0) {
                modifier2 = modifier;
                if (composerStartRestartGroup.changed(modifier2)) {
                    i5 = 256;
                } else {
                    i5 = 128;
                }
                i3 |= i5;
            }
            if ((i3 & 147) != 146) {
                z = true;
            } else {
                z = false;
            }
            if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
                if (i6 != 0) {
                    fM8124constructorimpl = Dp.m8124constructorimpl(44.0f);
                } else {
                    fM8124constructorimpl = f2;
                }
                if (i4 != 0) {
                    companion = Modifier.INSTANCE;
                } else {
                    companion = modifier2;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(1855996224, i3, -1, "com.example.ui.components.PersonalityAvatar (PersonalityAvatar.kt:129)");
                }
                if (Intrinsics.areEqual(personality.getIconKey(), "panther")) {
                    composerStartRestartGroup.startReplaceGroup(-1425296892);
                    ComposerKt.sourceInformation(composerStartRestartGroup, "131@5862L63");
                    RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(fM8124constructorimpl, true, companion, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | (i3 & 896), 0);
                    f4 = fM8124constructorimpl;
                    modifier4 = companion;
                    composerStartRestartGroup.endReplaceGroup();
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                    if (scopeUpdateScopeEndRestartGroup != null) {
                        return;
                    } else {
                        function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda0
                            @Override // kotlin.jvm.functions.Function2
                            public final Object invoke(Object obj, Object obj2) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$0(personality, f4, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                            }
                        };
                    }
                } else {
                    float f7 = fM8124constructorimpl;
                    modifier2 = companion;
                    composerStartRestartGroup.startReplaceGroup(-1425206558);
                    composerStartRestartGroup.endReplaceGroup();
                    jM8672parseHexColor4WTKRHQ = m8672parseHexColor4WTKRHQ(personality.getColorHex(), ColorKt.Color(4278244607L));
                    long jM8672parseHexColor4WTKRHQ4 = m8672parseHexColor4WTKRHQ(personality.getSecondaryColorHex(), ColorKt.Color(4280184831L));
                    ImageVector imageVectorPersonalityIconForKey3 = personalityIconForKey(personality.getIconKey());
                    Modifier modifierM298borderziNgDLE3 = BorderKt.m298borderziNgDLE(BackgroundKt.background$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(modifier2, f7), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278653478L)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ4, 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ, 0.25f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m8124constructorimpl(1.6f), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(jM8672parseHexColor4WTKRHQ), Color.m5302boximpl(jM8672parseHexColor4WTKRHQ4)}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                    Alignment center3 = Alignment.INSTANCE.getCenter();
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                    MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy3 = BoxKt.maybeCachedBoxMeasurePolicy(center3, false);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                    int iHashCode3 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                    CompositionLocalMap currentCompositionLocalMap3 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                    Modifier modifierMaterializeModifier3 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM298borderziNgDLE3);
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
                    Composer composerM4432constructorimpl3 = Updater.m4432constructorimpl(composerStartRestartGroup);
                    Updater.m4440setimpl(composerM4432constructorimpl3, measurePolicyMaybeCachedBoxMeasurePolicy3, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                    Updater.m4440setimpl(composerM4432constructorimpl3, currentCompositionLocalMap3, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                    Updater.m4440setimpl(composerM4432constructorimpl3, Integer.valueOf(iHashCode3), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                    Updater.m4438reconcileimpl(composerM4432constructorimpl3, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                    Updater.m4440setimpl(composerM4432constructorimpl3, modifierMaterializeModifier3, ComposeUiNode.INSTANCE.getSetModifier());
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                    BoxScopeInstance boxScopeInstance3 = BoxScopeInstance.INSTANCE;
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954612765, "C154@6708L436,154@6669L475,166@7153L182:PersonalityAvatar.kt#qonjpd");
                    Modifier modifierM1114size3ABfNKs3 = SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, f7);
                    ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 246301722, "CC(remember):PersonalityAvatar.kt#9igjgp");
                    zChanged = composerStartRestartGroup.changed(jM8672parseHexColor4WTKRHQ);
                    objRememberedValue = composerStartRestartGroup.rememberedValue();
                    if (zChanged) {
                        objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    } else {
                        objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                            }
                        };
                        composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                    }
                    ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                    CanvasKt.Canvas(modifierM1114size3ABfNKs3, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                    IconKt.m2604Iconww6aTOc(imageVectorPersonalityIconForKey3, personality.getName(), SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(0.48f * f7)), Color.INSTANCE.m5349getWhite0d7_KjU(), composerStartRestartGroup, 3072, 0);
                    composer2 = composerStartRestartGroup;
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    composer2.endNode();
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    ComposerKt.sourceInformationMarkerEnd(composer2);
                    if (ComposerKt.isTraceInProgress()) {
                        ComposerKt.traceEventEnd();
                    }
                    f3 = f7;
                }
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
            composer2 = composerStartRestartGroup;
            composer2.skipToGroupEnd();
            f3 = f2;
            modifier3 = modifier2;
            scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
            if (scopeUpdateScopeEndRestartGroup != null) {
                function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda2
                    @Override // kotlin.jvm.functions.Function2
                    public final Object invoke(Object obj, Object obj2) {
                        return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$2(personality, f3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                    }
                };
                scopeUpdateScopeEndRestartGroup.updateScope(function2);
            }
        }
        i3 |= 384;
        modifier2 = modifier;
        if ((i3 & 147) != 146) {
            z = true;
        } else {
            z = false;
        }
        if (composerStartRestartGroup.shouldExecute(z, i3 & 1)) {
            if (i6 != 0) {
                fM8124constructorimpl = Dp.m8124constructorimpl(44.0f);
            } else {
                fM8124constructorimpl = f2;
            }
            if (i4 != 0) {
                companion = Modifier.INSTANCE;
            } else {
                companion = modifier2;
            }
            if (ComposerKt.isTraceInProgress()) {
                ComposerKt.traceEventStart(1855996224, i3, -1, "com.example.ui.components.PersonalityAvatar (PersonalityAvatar.kt:129)");
            }
            if (Intrinsics.areEqual(personality.getIconKey(), "panther")) {
                composerStartRestartGroup.startReplaceGroup(-1425296892);
                ComposerKt.sourceInformation(composerStartRestartGroup, "131@5862L63");
                RadinWidgetsKt.m8676RadinPantherLogoKz89ssw(fM8124constructorimpl, true, companion, composerStartRestartGroup, ((i3 >> 3) & 14) | 48 | (i3 & 896), 0);
                f4 = fM8124constructorimpl;
                modifier4 = companion;
                composerStartRestartGroup.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                scopeUpdateScopeEndRestartGroup = composerStartRestartGroup.endRestartGroup();
                if (scopeUpdateScopeEndRestartGroup != null) {
                    return;
                } else {
                    function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda0
                        @Override // kotlin.jvm.functions.Function2
                        public final Object invoke(Object obj, Object obj2) {
                            return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$0(personality, f4, modifier4, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                        }
                    };
                }
            } else {
                float f8 = fM8124constructorimpl;
                modifier2 = companion;
                composerStartRestartGroup.startReplaceGroup(-1425206558);
                composerStartRestartGroup.endReplaceGroup();
                jM8672parseHexColor4WTKRHQ = m8672parseHexColor4WTKRHQ(personality.getColorHex(), ColorKt.Color(4278244607L));
                long jM8672parseHexColor4WTKRHQ5 = m8672parseHexColor4WTKRHQ(personality.getSecondaryColorHex(), ColorKt.Color(4280184831L));
                ImageVector imageVectorPersonalityIconForKey4 = personalityIconForKey(personality.getIconKey());
                Modifier modifierM298borderziNgDLE4 = BorderKt.m298borderziNgDLE(BackgroundKt.background$default(ClipKt.clip(SizeKt.m1114size3ABfNKs(modifier2, f8), RoundedCornerShapeKt.getCircleShape()), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(ColorKt.Color(4278653478L)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ5, 0.55f, 0.0f, 0.0f, 0.0f, 14, null)), Color.m5302boximpl(Color.m5311copywmQWz5c$default(jM8672parseHexColor4WTKRHQ, 0.25f, 0.0f, 0.0f, 0.0f, 14, null))}), 0L, 0L, 0, 14, (Object) null), null, 0.0f, 6, null), Dp.m8124constructorimpl(1.6f), Brush.Companion.m5261linearGradientmHitzGk$default(Brush.INSTANCE, CollectionsKt.listOf((Object[]) new Color[]{Color.m5302boximpl(jM8672parseHexColor4WTKRHQ), Color.m5302boximpl(jM8672parseHexColor4WTKRHQ5)}), 0L, 0L, 0, 14, (Object) null), RoundedCornerShapeKt.getCircleShape());
                Alignment center4 = Alignment.INSTANCE.getCenter();
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1042775818, "CC(Box)N(modifier,contentAlignment,propagateMinConstraints,content)71@3424L131:Box.kt#2w3rfo");
                MeasurePolicy measurePolicyMaybeCachedBoxMeasurePolicy4 = BoxKt.maybeCachedBoxMeasurePolicy(center4, false);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -1159599143, "CC(Layout)N(content,modifier,measurePolicy)81@3355L27,84@3521L415:Layout.kt#80mrfh");
                int iHashCode4 = Long.hashCode(ComposablesKt.getCurrentCompositeKeyHashCode(composerStartRestartGroup, 0));
                CompositionLocalMap currentCompositionLocalMap4 = composerStartRestartGroup.getCurrentCompositionLocalMap();
                Modifier modifierMaterializeModifier4 = ComposedModifierKt.materializeModifier(composerStartRestartGroup, modifierM298borderziNgDLE4);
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
                Composer composerM4432constructorimpl4 = Updater.m4432constructorimpl(composerStartRestartGroup);
                Updater.m4440setimpl(composerM4432constructorimpl4, measurePolicyMaybeCachedBoxMeasurePolicy4, ComposeUiNode.INSTANCE.getSetMeasurePolicy());
                Updater.m4440setimpl(composerM4432constructorimpl4, currentCompositionLocalMap4, ComposeUiNode.INSTANCE.getSetResolvedCompositionLocals());
                Updater.m4440setimpl(composerM4432constructorimpl4, Integer.valueOf(iHashCode4), ComposeUiNode.INSTANCE.getSetCompositeKeyHash());
                Updater.m4438reconcileimpl(composerM4432constructorimpl4, ComposeUiNode.INSTANCE.getApplyOnDeactivatedNodeAssertion());
                Updater.m4440setimpl(composerM4432constructorimpl4, modifierMaterializeModifier4, ComposeUiNode.INSTANCE.getSetModifier());
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 1833054614, "C72@3469L9:Box.kt#2w3rfo");
                BoxScopeInstance boxScopeInstance4 = BoxScopeInstance.INSTANCE;
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, -954612765, "C154@6708L436,154@6669L475,166@7153L182:PersonalityAvatar.kt#qonjpd");
                Modifier modifierM1114size3ABfNKs4 = SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, f8);
                ComposerKt.sourceInformationMarkerStart(composerStartRestartGroup, 246301722, "CC(remember):PersonalityAvatar.kt#9igjgp");
                zChanged = composerStartRestartGroup.changed(jM8672parseHexColor4WTKRHQ);
                objRememberedValue = composerStartRestartGroup.rememberedValue();
                if (zChanged) {
                    objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                } else {
                    objRememberedValue = new Function1() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$1$0$0(jM8672parseHexColor4WTKRHQ, (DrawScope) obj);
                        }
                    };
                    composerStartRestartGroup.updateRememberedValue(objRememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composerStartRestartGroup);
                CanvasKt.Canvas(modifierM1114size3ABfNKs4, (Function1) objRememberedValue, composerStartRestartGroup, 0);
                IconKt.m2604Iconww6aTOc(imageVectorPersonalityIconForKey4, personality.getName(), SizeKt.m1114size3ABfNKs(Modifier.INSTANCE, Dp.m8124constructorimpl(0.48f * f8)), Color.INSTANCE.m5349getWhite0d7_KjU(), composerStartRestartGroup, 3072, 0);
                composer2 = composerStartRestartGroup;
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                composer2.endNode();
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                ComposerKt.sourceInformationMarkerEnd(composer2);
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
                f3 = f8;
            }
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
        composer2 = composerStartRestartGroup;
        composer2.skipToGroupEnd();
        f3 = f2;
        modifier3 = modifier2;
        scopeUpdateScopeEndRestartGroup = composer2.endRestartGroup();
        if (scopeUpdateScopeEndRestartGroup != null) {
            function2 = new Function2() { // from class: com.example.ui.components.PersonalityAvatarKt$$ExternalSyntheticLambda2
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return PersonalityAvatarKt.PersonalityAvatar_uFdPcIQ$lambda$2(personality, f3, modifier3, i, i2, (Composer) obj, ((Integer) obj2).intValue());
                }
            };
            scopeUpdateScopeEndRestartGroup.updateScope(function2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit PersonalityAvatar_uFdPcIQ$lambda$1$0$0(long j, DrawScope Canvas) {
        Intrinsics.checkNotNullParameter(Canvas, "$this$Canvas");
        long jM5311copywmQWz5c$default = Color.m5311copywmQWz5c$default(j, 0.22f, 0.0f, 0.0f, 0.0f, 14, null);
        float fM5135getMinDimensionimpl = 0.36f * Size.m5135getMinDimensionimpl(Canvas.mo5886getSizeNHjbRc());
        float fIntBitsToFloat = Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() >> 32)) * 0.72f;
        DrawScope.m5867drawCircleVaOC9Bg$default(Canvas, jM5311copywmQWz5c$default, fM5135getMinDimensionimpl, Offset.m5059constructorimpl((((long) Float.floatToRawIntBits(Float.intBitsToFloat((int) (Canvas.mo5886getSizeNHjbRc() & 4294967295L)) * 0.28f)) & 4294967295L) | (Float.floatToRawIntBits(fIntBitsToFloat) << 32)), 0.0f, null, null, 0, 120, null);
        DrawScope.m5867drawCircleVaOC9Bg$default(Canvas, Color.m5311copywmQWz5c$default(Color.INSTANCE.m5349getWhite0d7_KjU(), 0.14f, 0.0f, 0.0f, 0.0f, 14, null), Size.m5135getMinDimensionimpl(Canvas.mo5886getSizeNHjbRc()) * 0.42f, 0L, 0.0f, new Stroke(1.2f, 0.0f, 0, 0, null, 30, null), null, 0, AppCompatDelegate.FEATURE_SUPPORT_ACTION_BAR, null);
        return Unit.INSTANCE;
    }

    public static final List<String> getPERSONALITY_ICON_CHOICES() {
        return PERSONALITY_ICON_CHOICES;
    }

    public static final List<Pair<String, String>> getPERSONALITY_COLOR_PRESETS() {
        return PERSONALITY_COLOR_PRESETS;
    }
}
