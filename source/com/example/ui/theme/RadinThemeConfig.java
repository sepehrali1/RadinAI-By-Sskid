package com.example.ui.theme;

import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: Theme.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001BW\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0007HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J\t\u0010!\u001a\u00020\fHÆ\u0003JY\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0014\u0010#\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010%\u001a\u00020&HÖ\u0081\u0004J\n\u0010'\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019Ê\u0001\f\b)\u0012\b\b*\u0012\u0004\b\u0003\u0010\u0002¨\u0006("}, d2 = {"Lcom/example/ui/theme/RadinThemeConfig;", "", "themeMode", "", "accentId", "language", "fontScale", "", "fontChoice", "buttonStyle", "panelAlpha", "animationsEnabled", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;FZ)V", "getThemeMode", "()Ljava/lang/String;", "getAccentId", "getLanguage", "getFontScale", "()F", "getFontChoice", "getButtonStyle", "getPanelAlpha", "getAnimationsEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class RadinThemeConfig {
    public static final int $stable = 0;
    private final String accentId;
    private final boolean animationsEnabled;
    private final String buttonStyle;
    private final String fontChoice;
    private final float fontScale;
    private final String language;
    private final float panelAlpha;
    private final String themeMode;

    public RadinThemeConfig() {
        this(null, null, null, 0.0f, null, null, 0.0f, false, 255, null);
    }

    public static /* synthetic */ RadinThemeConfig copy$default(RadinThemeConfig radinThemeConfig, String str, String str2, String str3, float f, String str4, String str5, float f2, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = radinThemeConfig.themeMode;
        }
        if ((i & 2) != 0) {
            str2 = radinThemeConfig.accentId;
        }
        if ((i & 4) != 0) {
            str3 = radinThemeConfig.language;
        }
        if ((i & 8) != 0) {
            f = radinThemeConfig.fontScale;
        }
        if ((i & 16) != 0) {
            str4 = radinThemeConfig.fontChoice;
        }
        if ((i & 32) != 0) {
            str5 = radinThemeConfig.buttonStyle;
        }
        if ((i & 64) != 0) {
            f2 = radinThemeConfig.panelAlpha;
        }
        if ((i & 128) != 0) {
            z = radinThemeConfig.animationsEnabled;
        }
        float f3 = f2;
        boolean z2 = z;
        String str6 = str4;
        String str7 = str5;
        return radinThemeConfig.copy(str, str2, str3, f, str6, str7, f3, z2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThemeMode() {
        return this.themeMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccentId() {
        return this.accentId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final float getFontScale() {
        return this.fontScale;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getFontChoice() {
        return this.fontChoice;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getButtonStyle() {
        return this.buttonStyle;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final float getPanelAlpha() {
        return this.panelAlpha;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }

    public final RadinThemeConfig copy(String themeMode, String accentId, String language, float fontScale, String fontChoice, String buttonStyle, float panelAlpha, boolean animationsEnabled) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(accentId, "accentId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fontChoice, "fontChoice");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        return new RadinThemeConfig(themeMode, accentId, language, fontScale, fontChoice, buttonStyle, panelAlpha, animationsEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadinThemeConfig)) {
            return false;
        }
        RadinThemeConfig radinThemeConfig = (RadinThemeConfig) other;
        return Intrinsics.areEqual(this.themeMode, radinThemeConfig.themeMode) && Intrinsics.areEqual(this.accentId, radinThemeConfig.accentId) && Intrinsics.areEqual(this.language, radinThemeConfig.language) && Float.compare(this.fontScale, radinThemeConfig.fontScale) == 0 && Intrinsics.areEqual(this.fontChoice, radinThemeConfig.fontChoice) && Intrinsics.areEqual(this.buttonStyle, radinThemeConfig.buttonStyle) && Float.compare(this.panelAlpha, radinThemeConfig.panelAlpha) == 0 && this.animationsEnabled == radinThemeConfig.animationsEnabled;
    }

    public int hashCode() {
        return (((((((((((((this.themeMode.hashCode() * 31) + this.accentId.hashCode()) * 31) + this.language.hashCode()) * 31) + Float.hashCode(this.fontScale)) * 31) + this.fontChoice.hashCode()) * 31) + this.buttonStyle.hashCode()) * 31) + Float.hashCode(this.panelAlpha)) * 31) + Boolean.hashCode(this.animationsEnabled);
    }

    public String toString() {
        return "RadinThemeConfig(themeMode=" + this.themeMode + ", accentId=" + this.accentId + ", language=" + this.language + ", fontScale=" + this.fontScale + ", fontChoice=" + this.fontChoice + ", buttonStyle=" + this.buttonStyle + ", panelAlpha=" + this.panelAlpha + ", animationsEnabled=" + this.animationsEnabled + ")";
    }

    public RadinThemeConfig(String themeMode, String accentId, String language, float f, String fontChoice, String buttonStyle, float f2, boolean z) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(accentId, "accentId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fontChoice, "fontChoice");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        this.themeMode = themeMode;
        this.accentId = accentId;
        this.language = language;
        this.fontScale = f;
        this.fontChoice = fontChoice;
        this.buttonStyle = buttonStyle;
        this.panelAlpha = f2;
        this.animationsEnabled = z;
    }

    public /* synthetic */ RadinThemeConfig(String str, String str2, String str3, float f, String str4, String str5, float f2, boolean z, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? "dark" : str, (i & 2) != 0 ? "neon_blue" : str2, (i & 4) != 0 ? "fa" : str3, (i & 8) != 0 ? 1.0f : f, (i & 16) != 0 ? "vazirmatn" : str4, (i & 32) != 0 ? "pill" : str5, (i & 64) != 0 ? 0.96f : f2, (i & 128) != 0 ? true : z);
    }

    public final String getThemeMode() {
        return this.themeMode;
    }

    public final String getAccentId() {
        return this.accentId;
    }

    public final String getLanguage() {
        return this.language;
    }

    public final float getFontScale() {
        return this.fontScale;
    }

    public final String getFontChoice() {
        return this.fontChoice;
    }

    public final String getButtonStyle() {
        return this.buttonStyle;
    }

    public final float getPanelAlpha() {
        return this.panelAlpha;
    }

    public final boolean getAnimationsEnabled() {
        return this.animationsEnabled;
    }
}
