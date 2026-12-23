package com.example.ui.theme;

import androidx.compose.material3.Typography;
import androidx.compose.ui.graphics.Shadow;
import androidx.compose.ui.graphics.drawscope.DrawStyle;
import androidx.compose.ui.text.PlatformTextStyle;
import androidx.compose.ui.text.TextStyle;
import androidx.compose.ui.text.font.FontFamily;
import androidx.compose.ui.text.font.FontFamilyKt;
import androidx.compose.ui.text.font.FontKt;
import androidx.compose.ui.text.font.FontStyle;
import androidx.compose.ui.text.font.FontSynthesis;
import androidx.compose.ui.text.font.FontWeight;
import androidx.compose.ui.text.intl.LocaleList;
import androidx.compose.ui.text.style.BaselineShift;
import androidx.compose.ui.text.style.LineHeightStyle;
import androidx.compose.ui.text.style.TextDecoration;
import androidx.compose.ui.text.style.TextGeometricTransform;
import androidx.compose.ui.text.style.TextIndent;
import androidx.compose.ui.text.style.TextMotion;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.compose.ui.unit.TextUnitKt;
import com.example.R;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* JADX INFO: compiled from: Type.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u000e\n\u0000\u001a\u001a\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r\"\u0011\u0010\u0000\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0002\u0010\u0003\"\u0011\u0010\u0004\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0003\"\u0011\u0010\u0006\u001a\u00020\u0001¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\u0003¨\u0006\u000e"}, d2 = {"VazirmatnFontFamily", "Landroidx/compose/ui/text/font/FontFamily;", "getVazirmatnFontFamily", "()Landroidx/compose/ui/text/font/FontFamily;", "SpaceGroteskFontFamily", "getSpaceGroteskFontFamily", "JetBrainsMonoFontFamily", "getJetBrainsMonoFontFamily", "buildRadinTypography", "Landroidx/compose/material3/Typography;", "fontScale", "", "fontChoice", "", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class TypeKt {
    private static final FontFamily VazirmatnFontFamily = FontFamilyKt.FontFamily(FontKt.m7665FontYpTlLL0$default(R.font.vazirmatn, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.vazirmatn, FontWeight.INSTANCE.getMedium(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.vazirmatn, FontWeight.INSTANCE.getSemiBold(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.vazirmatn, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));
    private static final FontFamily SpaceGroteskFontFamily = FontFamilyKt.FontFamily(FontKt.m7665FontYpTlLL0$default(R.font.space_grotesk, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.space_grotesk, FontWeight.INSTANCE.getMedium(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.space_grotesk, FontWeight.INSTANCE.getSemiBold(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.space_grotesk, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));
    private static final FontFamily JetBrainsMonoFontFamily = FontFamilyKt.FontFamily(FontKt.m7665FontYpTlLL0$default(R.font.jetbrains_mono, FontWeight.INSTANCE.getNormal(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.jetbrains_mono, FontWeight.INSTANCE.getMedium(), 0, 0, 12, null), FontKt.m7665FontYpTlLL0$default(R.font.jetbrains_mono, FontWeight.INSTANCE.getBold(), 0, 0, 12, null));

    public static final FontFamily getVazirmatnFontFamily() {
        return VazirmatnFontFamily;
    }

    public static final FontFamily getSpaceGroteskFontFamily() {
        return SpaceGroteskFontFamily;
    }

    public static final FontFamily getJetBrainsMonoFontFamily() {
        return JetBrainsMonoFontFamily;
    }

    public static /* synthetic */ Typography buildRadinTypography$default(float f, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            f = 1.0f;
        }
        if ((i & 2) != 0) {
            str = "vazirmatn";
        }
        return buildRadinTypography(f, str);
    }

    public static final Typography buildRadinTypography(float f, String fontChoice) {
        FontFamily fontFamily;
        Intrinsics.checkNotNullParameter(fontChoice, "fontChoice");
        if (Intrinsics.areEqual(fontChoice, "space_grotesk")) {
            fontFamily = SpaceGroteskFontFamily;
        } else {
            fontFamily = Intrinsics.areEqual(fontChoice, "jetbrains_mono") ? JetBrainsMonoFontFamily : VazirmatnFontFamily;
        }
        FontFamily fontFamily2 = fontFamily;
        FontFamily fontFamily3 = Intrinsics.areEqual(fontChoice, "jetbrains_mono") ? JetBrainsMonoFontFamily : SpaceGroteskFontFamily;
        float fCoerceIn = RangesKt.coerceIn(f, 0.85f, 1.35f);
        float f2 = 22.0f * fCoerceIn;
        float f3 = 16.0f * fCoerceIn;
        float f4 = 14.0f * fCoerceIn;
        float f5 = 12.0f * fCoerceIn;
        return new Typography(new TextStyle(0L, TextUnitKt.getSp(32.0f * fCoerceIn), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, fontFamily3, (String) null, TextUnitKt.getSp(-0.5d), (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(40.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16645977, (DefaultConstructorMarker) null), null, null, null, new TextStyle(0L, TextUnitKt.getSp(f2), FontWeight.INSTANCE.getBold(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(30.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), null, new TextStyle(0L, TextUnitKt.getSp(19.0f * fCoerceIn), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(26.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(f3), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(24.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), null, new TextStyle(0L, TextUnitKt.getSp(15.5f * fCoerceIn), FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(25.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(f4), FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(f2), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(f5), FontWeight.INSTANCE.getNormal(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(18.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(f4), FontWeight.INSTANCE.getSemiBold(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(20.0f * fCoerceIn), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(f5), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(f3), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), new TextStyle(0L, TextUnitKt.getSp(11.0f * fCoerceIn), FontWeight.INSTANCE.getMedium(), (FontStyle) null, (FontSynthesis) null, fontFamily2, (String) null, 0L, (BaselineShift) null, (TextGeometricTransform) null, (LocaleList) null, 0L, (TextDecoration) null, (Shadow) null, (DrawStyle) null, 0, 0, TextUnitKt.getSp(f4), (TextIndent) null, (PlatformTextStyle) null, (LineHeightStyle) null, 0, 0, (TextMotion) null, 16646105, (DefaultConstructorMarker) null), 302, null);
    }
}
