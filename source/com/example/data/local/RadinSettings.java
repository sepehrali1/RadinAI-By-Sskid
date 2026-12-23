package com.example.data.local;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: SettingsPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\bQ\n\u0002\u0018\u0002\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B¿\u0002\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0013\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0014\u001a\u00020\f\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0007\u0012\b\b\u0002\u0010\u0017\u001a\u00020\f\u0012\b\b\u0002\u0010\u0018\u001a\u00020\f\u0012\b\b\u0002\u0010\u0019\u001a\u00020\f\u0012\b\b\u0002\u0010\u001a\u001a\u00020\f\u0012\b\b\u0002\u0010\u001b\u001a\u00020\f\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u001d\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u001d\u0012\b\b\u0002\u0010 \u001a\u00020\u001d\u0012\b\b\u0002\u0010!\u001a\u00020\u001d\u0012\b\b\u0002\u0010\"\u001a\u00020\u0003\u0012\b\b\u0002\u0010#\u001a\u00020\u001d\u0012\b\b\u0002\u0010$\u001a\u00020\u0003¢\u0006\u0004\b%\u0010&J\t\u0010J\u001a\u00020\u0003HÆ\u0003J\t\u0010K\u001a\u00020\u0003HÆ\u0003J\t\u0010L\u001a\u00020\u0003HÆ\u0003J\t\u0010M\u001a\u00020\u0007HÆ\u0003J\t\u0010N\u001a\u00020\u0003HÆ\u0003J\t\u0010O\u001a\u00020\u0003HÆ\u0003J\t\u0010P\u001a\u00020\u0007HÆ\u0003J\t\u0010Q\u001a\u00020\fHÆ\u0003J\t\u0010R\u001a\u00020\u0003HÆ\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010T\u001a\u00020\u0003HÆ\u0003J\t\u0010U\u001a\u00020\u0003HÆ\u0003J\t\u0010V\u001a\u00020\u0003HÆ\u0003J\t\u0010W\u001a\u00020\u0003HÆ\u0003J\t\u0010X\u001a\u00020\u0003HÆ\u0003J\t\u0010Y\u001a\u00020\fHÆ\u0003J\t\u0010Z\u001a\u00020\u0007HÆ\u0003J\t\u0010[\u001a\u00020\u0007HÆ\u0003J\t\u0010\\\u001a\u00020\fHÆ\u0003J\t\u0010]\u001a\u00020\fHÆ\u0003J\t\u0010^\u001a\u00020\fHÆ\u0003J\t\u0010_\u001a\u00020\fHÆ\u0003J\t\u0010`\u001a\u00020\fHÆ\u0003J\t\u0010a\u001a\u00020\u001dHÆ\u0003J\t\u0010b\u001a\u00020\u001dHÆ\u0003J\t\u0010c\u001a\u00020\u001dHÆ\u0003J\t\u0010d\u001a\u00020\u001dHÆ\u0003J\t\u0010e\u001a\u00020\u001dHÆ\u0003J\t\u0010f\u001a\u00020\u0003HÆ\u0003J\t\u0010g\u001a\u00020\u001dHÆ\u0003J\t\u0010h\u001a\u00020\u0003HÆ\u0003JÁ\u0002\u0010i\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00072\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u00032\b\b\u0002\u0010\u0012\u001a\u00020\u00032\b\b\u0002\u0010\u0013\u001a\u00020\u00032\b\b\u0002\u0010\u0014\u001a\u00020\f2\b\b\u0002\u0010\u0015\u001a\u00020\u00072\b\b\u0002\u0010\u0016\u001a\u00020\u00072\b\b\u0002\u0010\u0017\u001a\u00020\f2\b\b\u0002\u0010\u0018\u001a\u00020\f2\b\b\u0002\u0010\u0019\u001a\u00020\f2\b\b\u0002\u0010\u001a\u001a\u00020\f2\b\b\u0002\u0010\u001b\u001a\u00020\f2\b\b\u0002\u0010\u001c\u001a\u00020\u001d2\b\b\u0002\u0010\u001e\u001a\u00020\u001d2\b\b\u0002\u0010\u001f\u001a\u00020\u001d2\b\b\u0002\u0010 \u001a\u00020\u001d2\b\b\u0002\u0010!\u001a\u00020\u001d2\b\b\u0002\u0010\"\u001a\u00020\u00032\b\b\u0002\u0010#\u001a\u00020\u001d2\b\b\u0002\u0010$\u001a\u00020\u0003HÆ\u0001J\u0014\u0010j\u001a\u00020\f2\b\u0010k\u001a\u0004\u0018\u00010\u0001HÖ\u0083\u0004J\n\u0010l\u001a\u00020\u001dHÖ\u0081\u0004J\n\u0010m\u001a\u00020\u0003HÖ\u0081\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b)\u0010(R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b*\u0010(R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b+\u0010,R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b-\u0010(R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b.\u0010(R\u0011\u0010\n\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b/\u0010,R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b0\u00101R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b2\u0010(R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b3\u0010(R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b4\u0010(R\u0011\u0010\u0010\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b5\u0010(R\u0011\u0010\u0011\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b6\u0010(R\u0011\u0010\u0012\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b7\u0010(R\u0011\u0010\u0013\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b8\u0010(R\u0011\u0010\u0014\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b9\u00101R\u0011\u0010\u0015\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b:\u0010,R\u0011\u0010\u0016\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b;\u0010,R\u0011\u0010\u0017\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b<\u00101R\u0011\u0010\u0018\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b=\u00101R\u0011\u0010\u0019\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b>\u00101R\u0011\u0010\u001a\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b?\u00101R\u0011\u0010\u001b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b@\u00101R\u0011\u0010\u001c\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bA\u0010BR\u0011\u0010\u001e\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bC\u0010BR\u0011\u0010\u001f\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bD\u0010BR\u0011\u0010 \u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bE\u0010BR\u0011\u0010!\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bF\u0010BR\u0011\u0010\"\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bG\u0010(R\u0011\u0010#\u001a\u00020\u001d¢\u0006\b\n\u0000\u001a\u0004\bH\u0010BR\u0011\u0010$\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\bI\u0010(Ê\u0001\f\bo\u0012\b\bp\u0012\u0004\b\u0003\u0010\u0002¨\u0006n"}, d2 = {"Lcom/example/data/local/RadinSettings;", "", "themeMode", "", "accentId", "language", "fontScale", "", "fontChoice", "buttonStyle", "panelAlpha", "animationsEnabled", "", "logoStyle", "wallpaperUri", "speedMode", "assistantName", "responseTone", "responseLength", "customInstructions", "memoryEnabled", "voiceRate", "voicePitch", "autoSpeakReplies", "notificationsEnabled", "notifyMediaComplete", "notifyErrors", "cloudSyncEnabled", "totalChatRequests", "", "totalImagesGenerated", "totalAudioGenerated", "totalVisionRequests", "totalCharsProcessed", "selectedPersonalityId", "activeModelSlot", "pendingReferralCode", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;FLjava/lang/String;Ljava/lang/String;FZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZFFZZZZZIIIIILjava/lang/String;ILjava/lang/String;)V", "getThemeMode", "()Ljava/lang/String;", "getAccentId", "getLanguage", "getFontScale", "()F", "getFontChoice", "getButtonStyle", "getPanelAlpha", "getAnimationsEnabled", "()Z", "getLogoStyle", "getWallpaperUri", "getSpeedMode", "getAssistantName", "getResponseTone", "getResponseLength", "getCustomInstructions", "getMemoryEnabled", "getVoiceRate", "getVoicePitch", "getAutoSpeakReplies", "getNotificationsEnabled", "getNotifyMediaComplete", "getNotifyErrors", "getCloudSyncEnabled", "getTotalChatRequests", "()I", "getTotalImagesGenerated", "getTotalAudioGenerated", "getTotalVisionRequests", "getTotalCharsProcessed", "getSelectedPersonalityId", "getActiveModelSlot", "getPendingReferralCode", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component29", "component30", "component31", "copy", "equals", "other", "hashCode", "toString", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final /* data */ class RadinSettings {
    public static final int $stable = 0;
    private final String accentId;
    private final int activeModelSlot;
    private final boolean animationsEnabled;
    private final String assistantName;
    private final boolean autoSpeakReplies;
    private final String buttonStyle;
    private final boolean cloudSyncEnabled;
    private final String customInstructions;
    private final String fontChoice;
    private final float fontScale;
    private final String language;
    private final String logoStyle;
    private final boolean memoryEnabled;
    private final boolean notificationsEnabled;
    private final boolean notifyErrors;
    private final boolean notifyMediaComplete;
    private final float panelAlpha;
    private final String pendingReferralCode;
    private final String responseLength;
    private final String responseTone;
    private final String selectedPersonalityId;
    private final String speedMode;
    private final String themeMode;
    private final int totalAudioGenerated;
    private final int totalCharsProcessed;
    private final int totalChatRequests;
    private final int totalImagesGenerated;
    private final int totalVisionRequests;
    private final float voicePitch;
    private final float voiceRate;
    private final String wallpaperUri;

    public RadinSettings() {
        this(null, null, null, 0.0f, null, null, 0.0f, false, null, null, null, null, null, null, null, false, 0.0f, 0.0f, false, false, false, false, false, 0, 0, 0, 0, 0, null, 0, null, Integer.MAX_VALUE, null);
    }

    public static /* synthetic */ RadinSettings copy$default(RadinSettings radinSettings, String str, String str2, String str3, float f, String str4, String str5, float f2, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z2, float f3, float f4, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, int i2, int i3, int i4, int i5, String str13, int i6, String str14, int i7, Object obj) {
        String str15;
        int i8;
        String str16 = (i7 & 1) != 0 ? radinSettings.themeMode : str;
        String str17 = (i7 & 2) != 0 ? radinSettings.accentId : str2;
        String str18 = (i7 & 4) != 0 ? radinSettings.language : str3;
        float f5 = (i7 & 8) != 0 ? radinSettings.fontScale : f;
        String str19 = (i7 & 16) != 0 ? radinSettings.fontChoice : str4;
        String str20 = (i7 & 32) != 0 ? radinSettings.buttonStyle : str5;
        float f6 = (i7 & 64) != 0 ? radinSettings.panelAlpha : f2;
        boolean z8 = (i7 & 128) != 0 ? radinSettings.animationsEnabled : z;
        String str21 = (i7 & 256) != 0 ? radinSettings.logoStyle : str6;
        String str22 = (i7 & 512) != 0 ? radinSettings.wallpaperUri : str7;
        String str23 = (i7 & 1024) != 0 ? radinSettings.speedMode : str8;
        String str24 = (i7 & 2048) != 0 ? radinSettings.assistantName : str9;
        String str25 = (i7 & 4096) != 0 ? radinSettings.responseTone : str10;
        String str26 = (i7 & 8192) != 0 ? radinSettings.responseLength : str11;
        String str27 = str16;
        String str28 = (i7 & 16384) != 0 ? radinSettings.customInstructions : str12;
        boolean z9 = (i7 & 32768) != 0 ? radinSettings.memoryEnabled : z2;
        float f7 = (i7 & 65536) != 0 ? radinSettings.voiceRate : f3;
        float f8 = (i7 & 131072) != 0 ? radinSettings.voicePitch : f4;
        boolean z10 = (i7 & 262144) != 0 ? radinSettings.autoSpeakReplies : z3;
        boolean z11 = (i7 & 524288) != 0 ? radinSettings.notificationsEnabled : z4;
        boolean z12 = (i7 & 1048576) != 0 ? radinSettings.notifyMediaComplete : z5;
        boolean z13 = (i7 & 2097152) != 0 ? radinSettings.notifyErrors : z6;
        boolean z14 = (i7 & 4194304) != 0 ? radinSettings.cloudSyncEnabled : z7;
        int i9 = (i7 & 8388608) != 0 ? radinSettings.totalChatRequests : i;
        int i10 = (i7 & 16777216) != 0 ? radinSettings.totalImagesGenerated : i2;
        int i11 = (i7 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? radinSettings.totalAudioGenerated : i3;
        int i12 = (i7 & 67108864) != 0 ? radinSettings.totalVisionRequests : i4;
        int i13 = (i7 & GroupFlagsKt.HasRecompositionRequiredFlag) != 0 ? radinSettings.totalCharsProcessed : i5;
        String str29 = (i7 & GroupFlagsKt.IsMovableContentFlag) != 0 ? radinSettings.selectedPersonalityId : str13;
        int i14 = (i7 & GroupFlagsKt.HasMovableContentFlag) != 0 ? radinSettings.activeModelSlot : i6;
        if ((i7 & 1073741824) != 0) {
            i8 = i14;
            str15 = radinSettings.pendingReferralCode;
        } else {
            str15 = str14;
            i8 = i14;
        }
        return radinSettings.copy(str27, str17, str18, f5, str19, str20, f6, z8, str21, str22, str23, str24, str25, str26, str28, z9, f7, f8, z10, z11, z12, z13, z14, i9, i10, i11, i12, i13, str29, i8, str15);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getThemeMode() {
        return this.themeMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getWallpaperUri() {
        return this.wallpaperUri;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getSpeedMode() {
        return this.speedMode;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getAssistantName() {
        return this.assistantName;
    }

    /* JADX INFO: renamed from: component13, reason: from getter */
    public final String getResponseTone() {
        return this.responseTone;
    }

    /* JADX INFO: renamed from: component14, reason: from getter */
    public final String getResponseLength() {
        return this.responseLength;
    }

    /* JADX INFO: renamed from: component15, reason: from getter */
    public final String getCustomInstructions() {
        return this.customInstructions;
    }

    /* JADX INFO: renamed from: component16, reason: from getter */
    public final boolean getMemoryEnabled() {
        return this.memoryEnabled;
    }

    /* JADX INFO: renamed from: component17, reason: from getter */
    public final float getVoiceRate() {
        return this.voiceRate;
    }

    /* JADX INFO: renamed from: component18, reason: from getter */
    public final float getVoicePitch() {
        return this.voicePitch;
    }

    /* JADX INFO: renamed from: component19, reason: from getter */
    public final boolean getAutoSpeakReplies() {
        return this.autoSpeakReplies;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAccentId() {
        return this.accentId;
    }

    /* JADX INFO: renamed from: component20, reason: from getter */
    public final boolean getNotificationsEnabled() {
        return this.notificationsEnabled;
    }

    /* JADX INFO: renamed from: component21, reason: from getter */
    public final boolean getNotifyMediaComplete() {
        return this.notifyMediaComplete;
    }

    /* JADX INFO: renamed from: component22, reason: from getter */
    public final boolean getNotifyErrors() {
        return this.notifyErrors;
    }

    /* JADX INFO: renamed from: component23, reason: from getter */
    public final boolean getCloudSyncEnabled() {
        return this.cloudSyncEnabled;
    }

    /* JADX INFO: renamed from: component24, reason: from getter */
    public final int getTotalChatRequests() {
        return this.totalChatRequests;
    }

    /* JADX INFO: renamed from: component25, reason: from getter */
    public final int getTotalImagesGenerated() {
        return this.totalImagesGenerated;
    }

    /* JADX INFO: renamed from: component26, reason: from getter */
    public final int getTotalAudioGenerated() {
        return this.totalAudioGenerated;
    }

    /* JADX INFO: renamed from: component27, reason: from getter */
    public final int getTotalVisionRequests() {
        return this.totalVisionRequests;
    }

    /* JADX INFO: renamed from: component28, reason: from getter */
    public final int getTotalCharsProcessed() {
        return this.totalCharsProcessed;
    }

    /* JADX INFO: renamed from: component29, reason: from getter */
    public final String getSelectedPersonalityId() {
        return this.selectedPersonalityId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getLanguage() {
        return this.language;
    }

    /* JADX INFO: renamed from: component30, reason: from getter */
    public final int getActiveModelSlot() {
        return this.activeModelSlot;
    }

    /* JADX INFO: renamed from: component31, reason: from getter */
    public final String getPendingReferralCode() {
        return this.pendingReferralCode;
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

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getLogoStyle() {
        return this.logoStyle;
    }

    public final RadinSettings copy(String themeMode, String accentId, String language, float fontScale, String fontChoice, String buttonStyle, float panelAlpha, boolean animationsEnabled, String logoStyle, String wallpaperUri, String speedMode, String assistantName, String responseTone, String responseLength, String customInstructions, boolean memoryEnabled, float voiceRate, float voicePitch, boolean autoSpeakReplies, boolean notificationsEnabled, boolean notifyMediaComplete, boolean notifyErrors, boolean cloudSyncEnabled, int totalChatRequests, int totalImagesGenerated, int totalAudioGenerated, int totalVisionRequests, int totalCharsProcessed, String selectedPersonalityId, int activeModelSlot, String pendingReferralCode) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(accentId, "accentId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fontChoice, "fontChoice");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(logoStyle, "logoStyle");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        Intrinsics.checkNotNullParameter(assistantName, "assistantName");
        Intrinsics.checkNotNullParameter(responseTone, "responseTone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(customInstructions, "customInstructions");
        Intrinsics.checkNotNullParameter(selectedPersonalityId, "selectedPersonalityId");
        Intrinsics.checkNotNullParameter(pendingReferralCode, "pendingReferralCode");
        return new RadinSettings(themeMode, accentId, language, fontScale, fontChoice, buttonStyle, panelAlpha, animationsEnabled, logoStyle, wallpaperUri, speedMode, assistantName, responseTone, responseLength, customInstructions, memoryEnabled, voiceRate, voicePitch, autoSpeakReplies, notificationsEnabled, notifyMediaComplete, notifyErrors, cloudSyncEnabled, totalChatRequests, totalImagesGenerated, totalAudioGenerated, totalVisionRequests, totalCharsProcessed, selectedPersonalityId, activeModelSlot, pendingReferralCode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RadinSettings)) {
            return false;
        }
        RadinSettings radinSettings = (RadinSettings) other;
        return Intrinsics.areEqual(this.themeMode, radinSettings.themeMode) && Intrinsics.areEqual(this.accentId, radinSettings.accentId) && Intrinsics.areEqual(this.language, radinSettings.language) && Float.compare(this.fontScale, radinSettings.fontScale) == 0 && Intrinsics.areEqual(this.fontChoice, radinSettings.fontChoice) && Intrinsics.areEqual(this.buttonStyle, radinSettings.buttonStyle) && Float.compare(this.panelAlpha, radinSettings.panelAlpha) == 0 && this.animationsEnabled == radinSettings.animationsEnabled && Intrinsics.areEqual(this.logoStyle, radinSettings.logoStyle) && Intrinsics.areEqual(this.wallpaperUri, radinSettings.wallpaperUri) && Intrinsics.areEqual(this.speedMode, radinSettings.speedMode) && Intrinsics.areEqual(this.assistantName, radinSettings.assistantName) && Intrinsics.areEqual(this.responseTone, radinSettings.responseTone) && Intrinsics.areEqual(this.responseLength, radinSettings.responseLength) && Intrinsics.areEqual(this.customInstructions, radinSettings.customInstructions) && this.memoryEnabled == radinSettings.memoryEnabled && Float.compare(this.voiceRate, radinSettings.voiceRate) == 0 && Float.compare(this.voicePitch, radinSettings.voicePitch) == 0 && this.autoSpeakReplies == radinSettings.autoSpeakReplies && this.notificationsEnabled == radinSettings.notificationsEnabled && this.notifyMediaComplete == radinSettings.notifyMediaComplete && this.notifyErrors == radinSettings.notifyErrors && this.cloudSyncEnabled == radinSettings.cloudSyncEnabled && this.totalChatRequests == radinSettings.totalChatRequests && this.totalImagesGenerated == radinSettings.totalImagesGenerated && this.totalAudioGenerated == radinSettings.totalAudioGenerated && this.totalVisionRequests == radinSettings.totalVisionRequests && this.totalCharsProcessed == radinSettings.totalCharsProcessed && Intrinsics.areEqual(this.selectedPersonalityId, radinSettings.selectedPersonalityId) && this.activeModelSlot == radinSettings.activeModelSlot && Intrinsics.areEqual(this.pendingReferralCode, radinSettings.pendingReferralCode);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.themeMode.hashCode() * 31) + this.accentId.hashCode()) * 31) + this.language.hashCode()) * 31) + Float.hashCode(this.fontScale)) * 31) + this.fontChoice.hashCode()) * 31) + this.buttonStyle.hashCode()) * 31) + Float.hashCode(this.panelAlpha)) * 31) + Boolean.hashCode(this.animationsEnabled)) * 31) + this.logoStyle.hashCode()) * 31;
        String str = this.wallpaperUri;
        return ((((((((((((((((((((((((((((((((((((((((((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.speedMode.hashCode()) * 31) + this.assistantName.hashCode()) * 31) + this.responseTone.hashCode()) * 31) + this.responseLength.hashCode()) * 31) + this.customInstructions.hashCode()) * 31) + Boolean.hashCode(this.memoryEnabled)) * 31) + Float.hashCode(this.voiceRate)) * 31) + Float.hashCode(this.voicePitch)) * 31) + Boolean.hashCode(this.autoSpeakReplies)) * 31) + Boolean.hashCode(this.notificationsEnabled)) * 31) + Boolean.hashCode(this.notifyMediaComplete)) * 31) + Boolean.hashCode(this.notifyErrors)) * 31) + Boolean.hashCode(this.cloudSyncEnabled)) * 31) + Integer.hashCode(this.totalChatRequests)) * 31) + Integer.hashCode(this.totalImagesGenerated)) * 31) + Integer.hashCode(this.totalAudioGenerated)) * 31) + Integer.hashCode(this.totalVisionRequests)) * 31) + Integer.hashCode(this.totalCharsProcessed)) * 31) + this.selectedPersonalityId.hashCode()) * 31) + Integer.hashCode(this.activeModelSlot)) * 31) + this.pendingReferralCode.hashCode();
    }

    public String toString() {
        return "RadinSettings(themeMode=" + this.themeMode + ", accentId=" + this.accentId + ", language=" + this.language + ", fontScale=" + this.fontScale + ", fontChoice=" + this.fontChoice + ", buttonStyle=" + this.buttonStyle + ", panelAlpha=" + this.panelAlpha + ", animationsEnabled=" + this.animationsEnabled + ", logoStyle=" + this.logoStyle + ", wallpaperUri=" + this.wallpaperUri + ", speedMode=" + this.speedMode + ", assistantName=" + this.assistantName + ", responseTone=" + this.responseTone + ", responseLength=" + this.responseLength + ", customInstructions=" + this.customInstructions + ", memoryEnabled=" + this.memoryEnabled + ", voiceRate=" + this.voiceRate + ", voicePitch=" + this.voicePitch + ", autoSpeakReplies=" + this.autoSpeakReplies + ", notificationsEnabled=" + this.notificationsEnabled + ", notifyMediaComplete=" + this.notifyMediaComplete + ", notifyErrors=" + this.notifyErrors + ", cloudSyncEnabled=" + this.cloudSyncEnabled + ", totalChatRequests=" + this.totalChatRequests + ", totalImagesGenerated=" + this.totalImagesGenerated + ", totalAudioGenerated=" + this.totalAudioGenerated + ", totalVisionRequests=" + this.totalVisionRequests + ", totalCharsProcessed=" + this.totalCharsProcessed + ", selectedPersonalityId=" + this.selectedPersonalityId + ", activeModelSlot=" + this.activeModelSlot + ", pendingReferralCode=" + this.pendingReferralCode + ")";
    }

    public RadinSettings(String themeMode, String accentId, String language, float f, String fontChoice, String buttonStyle, float f2, boolean z, String logoStyle, String str, String speedMode, String assistantName, String responseTone, String responseLength, String customInstructions, boolean z2, float f3, float f4, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, int i2, int i3, int i4, int i5, String selectedPersonalityId, int i6, String pendingReferralCode) {
        Intrinsics.checkNotNullParameter(themeMode, "themeMode");
        Intrinsics.checkNotNullParameter(accentId, "accentId");
        Intrinsics.checkNotNullParameter(language, "language");
        Intrinsics.checkNotNullParameter(fontChoice, "fontChoice");
        Intrinsics.checkNotNullParameter(buttonStyle, "buttonStyle");
        Intrinsics.checkNotNullParameter(logoStyle, "logoStyle");
        Intrinsics.checkNotNullParameter(speedMode, "speedMode");
        Intrinsics.checkNotNullParameter(assistantName, "assistantName");
        Intrinsics.checkNotNullParameter(responseTone, "responseTone");
        Intrinsics.checkNotNullParameter(responseLength, "responseLength");
        Intrinsics.checkNotNullParameter(customInstructions, "customInstructions");
        Intrinsics.checkNotNullParameter(selectedPersonalityId, "selectedPersonalityId");
        Intrinsics.checkNotNullParameter(pendingReferralCode, "pendingReferralCode");
        this.themeMode = themeMode;
        this.accentId = accentId;
        this.language = language;
        this.fontScale = f;
        this.fontChoice = fontChoice;
        this.buttonStyle = buttonStyle;
        this.panelAlpha = f2;
        this.animationsEnabled = z;
        this.logoStyle = logoStyle;
        this.wallpaperUri = str;
        this.speedMode = speedMode;
        this.assistantName = assistantName;
        this.responseTone = responseTone;
        this.responseLength = responseLength;
        this.customInstructions = customInstructions;
        this.memoryEnabled = z2;
        this.voiceRate = f3;
        this.voicePitch = f4;
        this.autoSpeakReplies = z3;
        this.notificationsEnabled = z4;
        this.notifyMediaComplete = z5;
        this.notifyErrors = z6;
        this.cloudSyncEnabled = z7;
        this.totalChatRequests = i;
        this.totalImagesGenerated = i2;
        this.totalAudioGenerated = i3;
        this.totalVisionRequests = i4;
        this.totalCharsProcessed = i5;
        this.selectedPersonalityId = selectedPersonalityId;
        this.activeModelSlot = i6;
        this.pendingReferralCode = pendingReferralCode;
    }

    public /* synthetic */ RadinSettings(String str, String str2, String str3, float f, String str4, String str5, float f2, boolean z, String str6, String str7, String str8, String str9, String str10, String str11, String str12, boolean z2, float f3, float f4, boolean z3, boolean z4, boolean z5, boolean z6, boolean z7, int i, int i2, int i3, int i4, int i5, String str13, int i6, String str14, int i7, DefaultConstructorMarker defaultConstructorMarker) {
        this((i7 & 1) != 0 ? "dark" : str, (i7 & 2) != 0 ? "neon_blue" : str2, (i7 & 4) != 0 ? "fa" : str3, (i7 & 8) != 0 ? 1.0f : f, (i7 & 16) != 0 ? "vazirmatn" : str4, (i7 & 32) != 0 ? "pill" : str5, (i7 & 64) != 0 ? 0.96f : f2, (i7 & 128) != 0 ? true : z, (i7 & 256) != 0 ? "panther_neon" : str6, (i7 & 512) != 0 ? null : str7, (i7 & 1024) != 0 ? "SMART" : str8, (i7 & 2048) != 0 ? "RADIN BOT" : str9, (i7 & 4096) != 0 ? "professional" : str10, (i7 & 8192) != 0 ? "balanced" : str11, (i7 & 16384) != 0 ? "" : str12, (i7 & 32768) != 0 ? true : z2, (i7 & 65536) != 0 ? 1.0f : f3, (i7 & 131072) != 0 ? 1.0f : f4, (i7 & 262144) != 0 ? false : z3, (i7 & 524288) != 0 ? true : z4, (i7 & 1048576) != 0 ? true : z5, (i7 & 2097152) != 0 ? true : z6, (i7 & 4194304) != 0 ? true : z7, (i7 & 8388608) != 0 ? 0 : i, (i7 & 16777216) != 0 ? 0 : i2, (i7 & GroupFlagsKt.HasAuxSlotFlag) != 0 ? 0 : i3, (i7 & 67108864) != 0 ? 0 : i4, (i7 & GroupFlagsKt.HasRecompositionRequiredFlag) == 0 ? i5 : 0, (i7 & GroupFlagsKt.IsMovableContentFlag) != 0 ? "radin_default" : str13, (i7 & GroupFlagsKt.HasMovableContentFlag) != 0 ? 1 : i6, (i7 & 1073741824) != 0 ? "" : str14);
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

    public final String getLogoStyle() {
        return this.logoStyle;
    }

    public final String getWallpaperUri() {
        return this.wallpaperUri;
    }

    public final String getSpeedMode() {
        return this.speedMode;
    }

    public final String getAssistantName() {
        return this.assistantName;
    }

    public final String getResponseTone() {
        return this.responseTone;
    }

    public final String getResponseLength() {
        return this.responseLength;
    }

    public final String getCustomInstructions() {
        return this.customInstructions;
    }

    public final boolean getMemoryEnabled() {
        return this.memoryEnabled;
    }

    public final float getVoiceRate() {
        return this.voiceRate;
    }

    public final float getVoicePitch() {
        return this.voicePitch;
    }

    public final boolean getAutoSpeakReplies() {
        return this.autoSpeakReplies;
    }

    public final boolean getNotificationsEnabled() {
        return this.notificationsEnabled;
    }

    public final boolean getNotifyMediaComplete() {
        return this.notifyMediaComplete;
    }

    public final boolean getNotifyErrors() {
        return this.notifyErrors;
    }

    public final boolean getCloudSyncEnabled() {
        return this.cloudSyncEnabled;
    }

    public final int getTotalChatRequests() {
        return this.totalChatRequests;
    }

    public final int getTotalImagesGenerated() {
        return this.totalImagesGenerated;
    }

    public final int getTotalAudioGenerated() {
        return this.totalAudioGenerated;
    }

    public final int getTotalVisionRequests() {
        return this.totalVisionRequests;
    }

    public final int getTotalCharsProcessed() {
        return this.totalCharsProcessed;
    }

    public final String getSelectedPersonalityId() {
        return this.selectedPersonalityId;
    }

    public final int getActiveModelSlot() {
        return this.activeModelSlot;
    }

    public final String getPendingReferralCode() {
        return this.pendingReferralCode;
    }
}
