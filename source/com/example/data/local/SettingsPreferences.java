package com.example.data.local;

import android.content.Context;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import androidx.credentials.CredentialOption;
import androidx.datastore.core.DataStore;
import androidx.datastore.preferences.core.MutablePreferences;
import androidx.datastore.preferences.core.Preferences;
import androidx.datastore.preferences.core.PreferencesKeys;
import androidx.datastore.preferences.core.PreferencesKt;
import com.google.firebase.firestore.model.Values;
import io.ktor.http.ContentType;
import io.ktor.http.LinkHeader;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SpillingKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.flow.Flow;

/* JADX INFO: compiled from: SettingsPreferences.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001:\u0001KB\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J$\u0010\u000b\u001a\u00020\f2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0011J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\u001a\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010\"\u001a\u00020\u00132\u0006\u0010#\u001a\u00020\u001cH\u0086@¢\u0006\u0002\u0010\u001dJ\u0016\u0010$\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010(\u001a\u00020\u00132\u0006\u0010!\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0018\u0010)\u001a\u00020\u00132\b\u0010*\u001a\u0004\u0018\u00010\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010+\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J6\u0010,\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u000f2\u0006\u0010.\u001a\u00020\u000f2\u0006\u0010/\u001a\u00020\u000f2\u0006\u00100\u001a\u00020\u000f2\u0006\u00101\u001a\u00020&H\u0086@¢\u0006\u0002\u00102J&\u00103\u001a\u00020\u00132\u0006\u00104\u001a\u00020\u001c2\u0006\u00105\u001a\u00020\u001c2\u0006\u00106\u001a\u00020&H\u0086@¢\u0006\u0002\u00107J&\u00108\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&2\u0006\u00109\u001a\u00020&2\u0006\u0010:\u001a\u00020&H\u0086@¢\u0006\u0002\u0010;J\u0016\u0010<\u001a\u00020\u00132\u0006\u0010%\u001a\u00020&H\u0086@¢\u0006\u0002\u0010'J\u0016\u0010=\u001a\u00020\u00132\u0006\u0010>\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u000e\u0010A\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010BJ\u000e\u0010C\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010BJ\u000e\u0010D\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010BJ\u000e\u0010E\u001a\u00020\u0013H\u0086@¢\u0006\u0002\u0010BJ\u0016\u0010F\u001a\u00020\u00132\u0006\u0010\u0017\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015J\u0016\u0010G\u001a\u00020\u00132\u0006\u0010H\u001a\u00020?H\u0086@¢\u0006\u0002\u0010@J\u0016\u0010I\u001a\u00020\u00132\u0006\u0010J\u001a\u00020\u000fH\u0086@¢\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nÊ\u0001\f\bM\u0012\b\bN\u0012\u0004\b\u0003\u0010\u0000¨\u0006L"}, d2 = {"Lcom/example/data/local/SettingsPreferences;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "settingsFlow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/example/data/local/RadinSettings;", "getSettingsFlow", "()Lkotlinx/coroutines/flow/Flow;", "updateString", "", "key", "Landroidx/datastore/preferences/core/Preferences$Key;", "", Values.VECTOR_MAP_VECTORS_KEY, "(Landroidx/datastore/preferences/core/Preferences$Key;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setThemeMode", "Landroidx/datastore/preferences/core/Preferences;", "mode", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setAccentId", "id", "setLanguage", "lang", "setFontScale", "scale", "", "(FLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setFontChoice", ContentType.Font.TYPE, "setButtonStyle", "style", "setPanelAlpha", "alpha", "setAnimationsEnabled", "enabled", "", "(ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setLogoStyle", "setWallpaperUri", "uri", "setSpeedMode", "setPersonalization", "assistantName", "tone", "length", "customInstructions", "memoryEnabled", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setVoiceSettings", "rate", "pitch", "autoSpeak", "(FFZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setNotifications", LinkHeader.Parameters.Media, "errors", "(ZZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setCloudSyncEnabled", "incrementChatUsage", "chars", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementImageUsage", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "incrementAudioUsage", "incrementVisionUsage", "resetUsage", "setSelectedPersonality", "setActiveModelSlot", "slot", "setPendingReferralCode", "code", "Keys", "app", "Landroidx/compose/runtime/internal/StabilityInferred;", "parameters"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class SettingsPreferences {
    public static final int $stable = 8;
    private final Context context;
    private final Flow<RadinSettings> settingsFlow;

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$updateString$1, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(k = 3, mv = {2, 4, 0}, xi = 560)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences", f = "SettingsPreferences.kt", i = {0, 0}, l = {122}, m = "updateString", n = {"key", Values.VECTOR_MAP_VECTORS_KEY}, nl = {123}, s = {"L$0", "L$1"}, v = 2)
    static final class AnonymousClass1 extends ContinuationImpl {
        Object L$0;
        Object L$1;
        int label;
        /* synthetic */ Object result;

        AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            this.result = obj;
            this.label |= Integer.MIN_VALUE;
            return SettingsPreferences.this.updateString(null, null, this);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b \n\u0002\u0010\b\n\u0002\b\u0010\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\bR\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\bR\u0017\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\bR\u0017\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\bR\u0017\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\bR\u0017\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\bR\u0017\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\bR\u0017\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\bR\u0017\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\bR\u0017\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b \u0010\bR\u0017\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010\bR\u0017\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b$\u0010\bR\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\b&\u0010\bR\u0017\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b(\u0010\bR\u0017\u0010)\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b*\u0010\bR\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020\u000e0\u0005¢\u0006\b\n\u0000\u001a\u0004\b,\u0010\bR\u0017\u0010-\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b.\u0010\bR\u0017\u0010/\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b0\u0010\bR\u0017\u00101\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b2\u0010\bR\u0017\u00103\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b4\u0010\bR\u0017\u00105\u001a\b\u0012\u0004\u0012\u00020\u00170\u0005¢\u0006\b\n\u0000\u001a\u0004\b6\u0010\bR\u0017\u00107\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\b9\u0010\bR\u0017\u0010:\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\b;\u0010\bR\u0017\u0010<\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\b=\u0010\bR\u0017\u0010>\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\b?\u0010\bR\u0017\u0010@\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\bA\u0010\bR\u0017\u0010B\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\bC\u0010\bR\u0017\u0010D\u001a\b\u0012\u0004\u0012\u0002080\u0005¢\u0006\b\n\u0000\u001a\u0004\bE\u0010\bR\u0017\u0010F\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\b\n\u0000\u001a\u0004\bG\u0010\b¨\u0006H"}, d2 = {"Lcom/example/data/local/SettingsPreferences$Keys;", "", "<init>", "()V", "THEME_MODE", "Landroidx/datastore/preferences/core/Preferences$Key;", "", "getTHEME_MODE", "()Landroidx/datastore/preferences/core/Preferences$Key;", "ACCENT_ID", "getACCENT_ID", "LANGUAGE", "getLANGUAGE", "FONT_SCALE", "", "getFONT_SCALE", "FONT_CHOICE", "getFONT_CHOICE", "BUTTON_STYLE", "getBUTTON_STYLE", "PANEL_ALPHA", "getPANEL_ALPHA", "ANIMATIONS_ENABLED", "", "getANIMATIONS_ENABLED", "LOGO_STYLE", "getLOGO_STYLE", "WALLPAPER_URI", "getWALLPAPER_URI", "SPEED_MODE", "getSPEED_MODE", "ASSISTANT_NAME", "getASSISTANT_NAME", "RESPONSE_TONE", "getRESPONSE_TONE", "RESPONSE_LENGTH", "getRESPONSE_LENGTH", "CUSTOM_INSTRUCTIONS", "getCUSTOM_INSTRUCTIONS", "MEMORY_ENABLED", "getMEMORY_ENABLED", "VOICE_RATE", "getVOICE_RATE", "VOICE_PITCH", "getVOICE_PITCH", "AUTO_SPEAK", "getAUTO_SPEAK", "NOTIF_ENABLED", "getNOTIF_ENABLED", "NOTIF_MEDIA", "getNOTIF_MEDIA", "NOTIF_ERRORS", "getNOTIF_ERRORS", "CLOUD_SYNC", "getCLOUD_SYNC", "TOTAL_CHATS", "", "getTOTAL_CHATS", "TOTAL_IMAGES", "getTOTAL_IMAGES", "TOTAL_AUDIO", "getTOTAL_AUDIO", "TOTAL_VISION", "getTOTAL_VISION", "TOTAL_CHARS", "getTOTAL_CHARS", "SELECTED_PERSONALITY", "getSELECTED_PERSONALITY", "ACTIVE_MODEL_SLOT", "getACTIVE_MODEL_SLOT", "PENDING_REFERRAL", "getPENDING_REFERRAL", "app"}, k = 1, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
    static final class Keys {
        public static final Keys INSTANCE = new Keys();
        private static final Preferences.Key<String> THEME_MODE = PreferencesKeys.stringKey("theme_mode");
        private static final Preferences.Key<String> ACCENT_ID = PreferencesKeys.stringKey("accent_id");
        private static final Preferences.Key<String> LANGUAGE = PreferencesKeys.stringKey("language");
        private static final Preferences.Key<Float> FONT_SCALE = PreferencesKeys.floatKey("font_scale");
        private static final Preferences.Key<String> FONT_CHOICE = PreferencesKeys.stringKey("font_choice");
        private static final Preferences.Key<String> BUTTON_STYLE = PreferencesKeys.stringKey("button_style");
        private static final Preferences.Key<Float> PANEL_ALPHA = PreferencesKeys.floatKey("panel_alpha");
        private static final Preferences.Key<Boolean> ANIMATIONS_ENABLED = PreferencesKeys.booleanKey("animations_enabled");
        private static final Preferences.Key<String> LOGO_STYLE = PreferencesKeys.stringKey("logo_style");
        private static final Preferences.Key<String> WALLPAPER_URI = PreferencesKeys.stringKey("wallpaper_uri");
        private static final Preferences.Key<String> SPEED_MODE = PreferencesKeys.stringKey("speed_mode");
        private static final Preferences.Key<String> ASSISTANT_NAME = PreferencesKeys.stringKey("assistant_name");
        private static final Preferences.Key<String> RESPONSE_TONE = PreferencesKeys.stringKey("response_tone");
        private static final Preferences.Key<String> RESPONSE_LENGTH = PreferencesKeys.stringKey("response_length");
        private static final Preferences.Key<String> CUSTOM_INSTRUCTIONS = PreferencesKeys.stringKey("custom_instructions");
        private static final Preferences.Key<Boolean> MEMORY_ENABLED = PreferencesKeys.booleanKey("memory_enabled");
        private static final Preferences.Key<Float> VOICE_RATE = PreferencesKeys.floatKey("voice_rate");
        private static final Preferences.Key<Float> VOICE_PITCH = PreferencesKeys.floatKey("voice_pitch");
        private static final Preferences.Key<Boolean> AUTO_SPEAK = PreferencesKeys.booleanKey("auto_speak");
        private static final Preferences.Key<Boolean> NOTIF_ENABLED = PreferencesKeys.booleanKey("notif_enabled");
        private static final Preferences.Key<Boolean> NOTIF_MEDIA = PreferencesKeys.booleanKey("notif_media");
        private static final Preferences.Key<Boolean> NOTIF_ERRORS = PreferencesKeys.booleanKey("notif_errors");
        private static final Preferences.Key<Boolean> CLOUD_SYNC = PreferencesKeys.booleanKey("cloud_sync");
        private static final Preferences.Key<Integer> TOTAL_CHATS = PreferencesKeys.intKey("total_chats");
        private static final Preferences.Key<Integer> TOTAL_IMAGES = PreferencesKeys.intKey("total_images");
        private static final Preferences.Key<Integer> TOTAL_AUDIO = PreferencesKeys.intKey("total_audio");
        private static final Preferences.Key<Integer> TOTAL_VISION = PreferencesKeys.intKey("total_vision");
        private static final Preferences.Key<Integer> TOTAL_CHARS = PreferencesKeys.intKey("total_chars");
        private static final Preferences.Key<String> SELECTED_PERSONALITY = PreferencesKeys.stringKey("selected_personality");
        private static final Preferences.Key<Integer> ACTIVE_MODEL_SLOT = PreferencesKeys.intKey("active_model_slot");
        private static final Preferences.Key<String> PENDING_REFERRAL = PreferencesKeys.stringKey("pending_referral");

        private Keys() {
        }

        public final Preferences.Key<String> getTHEME_MODE() {
            return THEME_MODE;
        }

        public final Preferences.Key<String> getACCENT_ID() {
            return ACCENT_ID;
        }

        public final Preferences.Key<String> getLANGUAGE() {
            return LANGUAGE;
        }

        public final Preferences.Key<Float> getFONT_SCALE() {
            return FONT_SCALE;
        }

        public final Preferences.Key<String> getFONT_CHOICE() {
            return FONT_CHOICE;
        }

        public final Preferences.Key<String> getBUTTON_STYLE() {
            return BUTTON_STYLE;
        }

        public final Preferences.Key<Float> getPANEL_ALPHA() {
            return PANEL_ALPHA;
        }

        public final Preferences.Key<Boolean> getANIMATIONS_ENABLED() {
            return ANIMATIONS_ENABLED;
        }

        public final Preferences.Key<String> getLOGO_STYLE() {
            return LOGO_STYLE;
        }

        public final Preferences.Key<String> getWALLPAPER_URI() {
            return WALLPAPER_URI;
        }

        public final Preferences.Key<String> getSPEED_MODE() {
            return SPEED_MODE;
        }

        public final Preferences.Key<String> getASSISTANT_NAME() {
            return ASSISTANT_NAME;
        }

        public final Preferences.Key<String> getRESPONSE_TONE() {
            return RESPONSE_TONE;
        }

        public final Preferences.Key<String> getRESPONSE_LENGTH() {
            return RESPONSE_LENGTH;
        }

        public final Preferences.Key<String> getCUSTOM_INSTRUCTIONS() {
            return CUSTOM_INSTRUCTIONS;
        }

        public final Preferences.Key<Boolean> getMEMORY_ENABLED() {
            return MEMORY_ENABLED;
        }

        public final Preferences.Key<Float> getVOICE_RATE() {
            return VOICE_RATE;
        }

        public final Preferences.Key<Float> getVOICE_PITCH() {
            return VOICE_PITCH;
        }

        public final Preferences.Key<Boolean> getAUTO_SPEAK() {
            return AUTO_SPEAK;
        }

        public final Preferences.Key<Boolean> getNOTIF_ENABLED() {
            return NOTIF_ENABLED;
        }

        public final Preferences.Key<Boolean> getNOTIF_MEDIA() {
            return NOTIF_MEDIA;
        }

        public final Preferences.Key<Boolean> getNOTIF_ERRORS() {
            return NOTIF_ERRORS;
        }

        public final Preferences.Key<Boolean> getCLOUD_SYNC() {
            return CLOUD_SYNC;
        }

        public final Preferences.Key<Integer> getTOTAL_CHATS() {
            return TOTAL_CHATS;
        }

        public final Preferences.Key<Integer> getTOTAL_IMAGES() {
            return TOTAL_IMAGES;
        }

        public final Preferences.Key<Integer> getTOTAL_AUDIO() {
            return TOTAL_AUDIO;
        }

        public final Preferences.Key<Integer> getTOTAL_VISION() {
            return TOTAL_VISION;
        }

        public final Preferences.Key<Integer> getTOTAL_CHARS() {
            return TOTAL_CHARS;
        }

        public final Preferences.Key<String> getSELECTED_PERSONALITY() {
            return SELECTED_PERSONALITY;
        }

        public final Preferences.Key<Integer> getACTIVE_MODEL_SLOT() {
            return ACTIVE_MODEL_SLOT;
        }

        public final Preferences.Key<String> getPENDING_REFERRAL() {
            return PENDING_REFERRAL;
        }
    }

    public SettingsPreferences(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.settingsFlow = new SettingsPreferences$special$$inlined$map$1(SettingsPreferencesKt.getRadinDataStore(context).getData());
    }

    public final Flow<RadinSettings> getSettingsFlow() {
        return this.settingsFlow;
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$updateString$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$updateString$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04872 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ Preferences.Key<String> $key;
        final /* synthetic */ String $value;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04872(Preferences.Key<String> key, String str, Continuation<? super C04872> continuation) {
            super(2, continuation);
            this.$key = key;
            this.$value = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04872 c04872 = new C04872(this.$key, this.$value, continuation);
            c04872.L$0 = obj;
            return c04872;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04872) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(this.$key, this.$value);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0014  */
    public final Object updateString(Preferences.Key<String> key, String str, Continuation<? super Unit> continuation) {
        AnonymousClass1 anonymousClass1;
        if (continuation instanceof AnonymousClass1) {
            anonymousClass1 = (AnonymousClass1) continuation;
            if ((anonymousClass1.label & Integer.MIN_VALUE) != 0) {
                anonymousClass1.label -= Integer.MIN_VALUE;
            } else {
                anonymousClass1 = new AnonymousClass1(continuation);
            }
        } else {
            anonymousClass1 = new AnonymousClass1(continuation);
        }
        Object obj = anonymousClass1.result;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i = anonymousClass1.label;
        if (i == 0) {
            ResultKt.throwOnFailure(obj);
            DataStore radinDataStore = SettingsPreferencesKt.getRadinDataStore(this.context);
            C04872 c04872 = new C04872(key, str, null);
            anonymousClass1.L$0 = SpillingKt.nullOutSpilledVariable(key);
            anonymousClass1.L$1 = SpillingKt.nullOutSpilledVariable(str);
            anonymousClass1.label = 1;
            if (PreferencesKt.edit(radinDataStore, c04872, anonymousClass1) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        return Unit.INSTANCE;
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setThemeMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setThemeMode$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04842 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mode;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04842(String str, Continuation<? super C04842> continuation) {
            super(2, continuation);
            this.$mode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04842 c04842 = new C04842(this.$mode, continuation);
            c04842.L$0 = obj;
            return c04842;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04842) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getTHEME_MODE(), this.$mode);
            return Unit.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setAccentId$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setAccentId$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04692 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04692(String str, Continuation<? super C04692> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04692 c04692 = new C04692(this.$id, continuation);
            c04692.L$0 = obj;
            return c04692;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04692) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getACCENT_ID(), this.$id);
            return Unit.INSTANCE;
        }
    }

    public final Object setThemeMode(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04842(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setLanguage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setLanguage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04762 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $lang;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04762(String str, Continuation<? super C04762> continuation) {
            super(2, continuation);
            this.$lang = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04762 c04762 = new C04762(this.$lang, continuation);
            c04762.L$0 = obj;
            return c04762;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04762) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getLANGUAGE(), this.$lang);
            return Unit.INSTANCE;
        }
    }

    public final Object setAccentId(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04692(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setFontScale$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setFontScale$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04752 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $scale;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04752(float f, Continuation<? super C04752> continuation) {
            super(2, continuation);
            this.$scale = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04752 c04752 = new C04752(this.$scale, continuation);
            c04752.L$0 = obj;
            return c04752;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04752) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getFONT_SCALE(), Boxing.boxFloat(this.$scale));
            return Unit.INSTANCE;
        }
    }

    public final Object setLanguage(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04762(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setFontChoice$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setFontChoice$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04742 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $font;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04742(String str, Continuation<? super C04742> continuation) {
            super(2, continuation);
            this.$font = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04742 c04742 = new C04742(this.$font, continuation);
            c04742.L$0 = obj;
            return c04742;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04742) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getFONT_CHOICE(), this.$font);
            return Unit.INSTANCE;
        }
    }

    public final Object setFontScale(float f, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04752(f, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setButtonStyle$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setButtonStyle$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04722 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $style;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04722(String str, Continuation<? super C04722> continuation) {
            super(2, continuation);
            this.$style = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04722 c04722 = new C04722(this.$style, continuation);
            c04722.L$0 = obj;
            return c04722;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04722) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getBUTTON_STYLE(), this.$style);
            return Unit.INSTANCE;
        }
    }

    public final Object setFontChoice(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04742(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setPanelAlpha$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setPanelAlpha$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04792 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ float $alpha;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04792(float f, Continuation<? super C04792> continuation) {
            super(2, continuation);
            this.$alpha = f;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04792 c04792 = new C04792(this.$alpha, continuation);
            c04792.L$0 = obj;
            return c04792;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04792) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getPANEL_ALPHA(), Boxing.boxFloat(this.$alpha));
            return Unit.INSTANCE;
        }
    }

    public final Object setButtonStyle(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04722(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setAnimationsEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setAnimationsEnabled$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04712 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04712(boolean z, Continuation<? super C04712> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04712 c04712 = new C04712(this.$enabled, continuation);
            c04712.L$0 = obj;
            return c04712;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04712) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getANIMATIONS_ENABLED(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }
    }

    public final Object setPanelAlpha(float f, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04792(f, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setLogoStyle$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setLogoStyle$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04772 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $style;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04772(String str, Continuation<? super C04772> continuation) {
            super(2, continuation);
            this.$style = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04772 c04772 = new C04772(this.$style, continuation);
            c04772.L$0 = obj;
            return c04772;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04772) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getLOGO_STYLE(), this.$style);
            return Unit.INSTANCE;
        }
    }

    public final Object setAnimationsEnabled(boolean z, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04712(z, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setWallpaperUri$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setWallpaperUri$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04862 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $uri;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04862(String str, Continuation<? super C04862> continuation) {
            super(2, continuation);
            this.$uri = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04862 c04862 = new C04862(this.$uri, continuation);
            c04862.L$0 = obj;
            return c04862;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04862) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            if (this.$uri == null) {
                mutablePreferences.remove(Keys.INSTANCE.getWALLPAPER_URI());
            } else {
                mutablePreferences.set(Keys.INSTANCE.getWALLPAPER_URI(), this.$uri);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object setLogoStyle(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04772(str, null), continuation);
    }

    public final Object setWallpaperUri(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04862(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setSpeedMode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setSpeedMode$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04832 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $mode;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04832(String str, Continuation<? super C04832> continuation) {
            super(2, continuation);
            this.$mode = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04832 c04832 = new C04832(this.$mode, continuation);
            c04832.L$0 = obj;
            return c04832;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04832) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getSPEED_MODE(), this.$mode);
            return Unit.INSTANCE;
        }
    }

    public final Object setSpeedMode(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04832(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setPersonalization$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setPersonalization$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04812 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $assistantName;
        final /* synthetic */ String $customInstructions;
        final /* synthetic */ String $length;
        final /* synthetic */ boolean $memoryEnabled;
        final /* synthetic */ String $tone;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04812(String str, String str2, String str3, String str4, boolean z, Continuation<? super C04812> continuation) {
            super(2, continuation);
            this.$assistantName = str;
            this.$tone = str2;
            this.$length = str3;
            this.$customInstructions = str4;
            this.$memoryEnabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04812 c04812 = new C04812(this.$assistantName, this.$tone, this.$length, this.$customInstructions, this.$memoryEnabled, continuation);
            c04812.L$0 = obj;
            return c04812;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04812) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<String> assistant_name = Keys.INSTANCE.getASSISTANT_NAME();
            String str = this.$assistantName;
            if (StringsKt.isBlank(str)) {
                str = "RADIN BOT";
            }
            mutablePreferences.set(assistant_name, StringsKt.take(str, 60));
            mutablePreferences.set(Keys.INSTANCE.getRESPONSE_TONE(), this.$tone);
            mutablePreferences.set(Keys.INSTANCE.getRESPONSE_LENGTH(), this.$length);
            mutablePreferences.set(Keys.INSTANCE.getCUSTOM_INSTRUCTIONS(), StringsKt.take(this.$customInstructions, CredentialOption.PRIORITY_DEFAULT));
            mutablePreferences.set(Keys.INSTANCE.getMEMORY_ENABLED(), Boxing.boxBoolean(this.$memoryEnabled));
            return Unit.INSTANCE;
        }
    }

    public final Object setPersonalization(String str, String str2, String str3, String str4, boolean z, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04812(str, str2, str3, str4, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setVoiceSettings$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setVoiceSettings$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04852 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $autoSpeak;
        final /* synthetic */ float $pitch;
        final /* synthetic */ float $rate;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04852(float f, float f2, boolean z, Continuation<? super C04852> continuation) {
            super(2, continuation);
            this.$rate = f;
            this.$pitch = f2;
            this.$autoSpeak = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04852 c04852 = new C04852(this.$rate, this.$pitch, this.$autoSpeak, continuation);
            c04852.L$0 = obj;
            return c04852;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04852) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getVOICE_RATE(), Boxing.boxFloat(RangesKt.coerceIn(this.$rate, 0.5f, 2.0f)));
            mutablePreferences.set(Keys.INSTANCE.getVOICE_PITCH(), Boxing.boxFloat(RangesKt.coerceIn(this.$pitch, 0.6f, 1.5f)));
            mutablePreferences.set(Keys.INSTANCE.getAUTO_SPEAK(), Boxing.boxBoolean(this.$autoSpeak));
            return Unit.INSTANCE;
        }
    }

    public final Object setVoiceSettings(float f, float f2, boolean z, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04852(f, f2, z, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setNotifications$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setNotifications$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04782 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        final /* synthetic */ boolean $errors;
        final /* synthetic */ boolean $media;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04782(boolean z, boolean z2, boolean z3, Continuation<? super C04782> continuation) {
            super(2, continuation);
            this.$enabled = z;
            this.$media = z2;
            this.$errors = z3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04782 c04782 = new C04782(this.$enabled, this.$media, this.$errors, continuation);
            c04782.L$0 = obj;
            return c04782;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04782) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getNOTIF_ENABLED(), Boxing.boxBoolean(this.$enabled));
            mutablePreferences.set(Keys.INSTANCE.getNOTIF_MEDIA(), Boxing.boxBoolean(this.$media));
            mutablePreferences.set(Keys.INSTANCE.getNOTIF_ERRORS(), Boxing.boxBoolean(this.$errors));
            return Unit.INSTANCE;
        }
    }

    public final Object setNotifications(boolean z, boolean z2, boolean z3, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04782(z, z2, z3, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setCloudSyncEnabled$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setCloudSyncEnabled$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04732 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ boolean $enabled;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04732(boolean z, Continuation<? super C04732> continuation) {
            super(2, continuation);
            this.$enabled = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04732 c04732 = new C04732(this.$enabled, continuation);
            c04732.L$0 = obj;
            return c04732;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04732) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getCLOUD_SYNC(), Boxing.boxBoolean(this.$enabled));
            return Unit.INSTANCE;
        }
    }

    public final Object setCloudSyncEnabled(boolean z, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04732(z, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$incrementChatUsage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$incrementChatUsage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04652 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $chars;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04652(int i, Continuation<? super C04652> continuation) {
            super(2, continuation);
            this.$chars = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04652 c04652 = new C04652(this.$chars, continuation);
            c04652.L$0 = obj;
            return c04652;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04652) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<Integer> total_chats = Keys.INSTANCE.getTOTAL_CHATS();
            Integer num = (Integer) mutablePreferences.get(Keys.INSTANCE.getTOTAL_CHATS());
            mutablePreferences.set(total_chats, Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
            Preferences.Key<Integer> total_chars = Keys.INSTANCE.getTOTAL_CHARS();
            Integer num2 = (Integer) mutablePreferences.get(Keys.INSTANCE.getTOTAL_CHARS());
            mutablePreferences.set(total_chars, Boxing.boxInt((num2 != null ? num2.intValue() : 0) + this.$chars));
            return Unit.INSTANCE;
        }
    }

    public final Object incrementChatUsage(int i, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04652(i, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$incrementImageUsage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$incrementImageUsage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04662 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04662(Continuation<? super C04662> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04662 c04662 = new C04662(continuation);
            c04662.L$0 = obj;
            return c04662;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04662) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<Integer> total_images = Keys.INSTANCE.getTOTAL_IMAGES();
            Integer num = (Integer) mutablePreferences.get(Keys.INSTANCE.getTOTAL_IMAGES());
            mutablePreferences.set(total_images, Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
            return Unit.INSTANCE;
        }
    }

    public final Object incrementImageUsage(Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04662(null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$incrementAudioUsage$2, reason: invalid class name */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$incrementAudioUsage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class AnonymousClass2 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        AnonymousClass2(Continuation<? super AnonymousClass2> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(continuation);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((AnonymousClass2) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<Integer> total_audio = Keys.INSTANCE.getTOTAL_AUDIO();
            Integer num = (Integer) mutablePreferences.get(Keys.INSTANCE.getTOTAL_AUDIO());
            mutablePreferences.set(total_audio, Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
            return Unit.INSTANCE;
        }
    }

    public final Object incrementAudioUsage(Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new AnonymousClass2(null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$incrementVisionUsage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$incrementVisionUsage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04672 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04672(Continuation<? super C04672> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04672 c04672 = new C04672(continuation);
            c04672.L$0 = obj;
            return c04672;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04672) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<Integer> total_vision = Keys.INSTANCE.getTOTAL_VISION();
            Integer num = (Integer) mutablePreferences.get(Keys.INSTANCE.getTOTAL_VISION());
            mutablePreferences.set(total_vision, Boxing.boxInt((num != null ? num.intValue() : 0) + 1));
            return Unit.INSTANCE;
        }
    }

    public final Object incrementVisionUsage(Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04672(null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$resetUsage$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$resetUsage$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04682 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        /* synthetic */ Object L$0;
        int label;

        C04682(Continuation<? super C04682> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04682 c04682 = new C04682(continuation);
            c04682.L$0 = obj;
            return c04682;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04682) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getTOTAL_CHATS(), Boxing.boxInt(0));
            mutablePreferences.set(Keys.INSTANCE.getTOTAL_IMAGES(), Boxing.boxInt(0));
            mutablePreferences.set(Keys.INSTANCE.getTOTAL_AUDIO(), Boxing.boxInt(0));
            mutablePreferences.set(Keys.INSTANCE.getTOTAL_VISION(), Boxing.boxInt(0));
            mutablePreferences.set(Keys.INSTANCE.getTOTAL_CHARS(), Boxing.boxInt(0));
            return Unit.INSTANCE;
        }
    }

    public final Object resetUsage(Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04682(null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setSelectedPersonality$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setSelectedPersonality$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04822 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $id;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04822(String str, Continuation<? super C04822> continuation) {
            super(2, continuation);
            this.$id = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04822 c04822 = new C04822(this.$id, continuation);
            c04822.L$0 = obj;
            return c04822;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04822) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            Preferences.Key<String> selected_personality = Keys.INSTANCE.getSELECTED_PERSONALITY();
            String str = this.$id;
            if (StringsKt.isBlank(str)) {
                str = "radin_default";
            }
            mutablePreferences.set(selected_personality, str);
            return Unit.INSTANCE;
        }
    }

    public final Object setSelectedPersonality(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04822(str, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setActiveModelSlot$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setActiveModelSlot$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04702 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ int $slot;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04702(int i, Continuation<? super C04702> continuation) {
            super(2, continuation);
            this.$slot = i;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04702 c04702 = new C04702(this.$slot, continuation);
            c04702.L$0 = obj;
            return c04702;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04702) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            mutablePreferences.set(Keys.INSTANCE.getACTIVE_MODEL_SLOT(), Boxing.boxInt(this.$slot != 2 ? 1 : 2));
            return Unit.INSTANCE;
        }
    }

    public final Object setActiveModelSlot(int i, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04702(i, null), continuation);
    }

    /* JADX INFO: renamed from: com.example.data.local.SettingsPreferences$setPendingReferralCode$2, reason: invalid class name and case insensitive filesystem */
    /* JADX INFO: compiled from: SettingsPreferences.kt */
    @Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, d2 = {"<anonymous>", "", "it", "Landroidx/datastore/preferences/core/MutablePreferences;"}, k = 3, mv = {2, 4, 0}, xi = 1328)
    @DebugMetadata(c = "com.example.data.local.SettingsPreferences$setPendingReferralCode$2", f = "SettingsPreferences.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, nl = {}, s = {}, v = 2)
    static final class C04802 extends SuspendLambda implements Function2<MutablePreferences, Continuation<? super Unit>, Object> {
        final /* synthetic */ String $code;
        /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C04802(String str, Continuation<? super C04802> continuation) {
            super(2, continuation);
            this.$code = str;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            C04802 c04802 = new C04802(this.$code, continuation);
            c04802.L$0 = obj;
            return c04802;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(MutablePreferences mutablePreferences, Continuation<? super Unit> continuation) {
            return ((C04802) create(mutablePreferences, continuation)).invokeSuspend(Unit.INSTANCE);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            MutablePreferences mutablePreferences = (MutablePreferences) this.L$0;
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            String string = StringsKt.trim((CharSequence) this.$code).toString();
            if (string.length() == 0) {
                mutablePreferences.remove(Keys.INSTANCE.getPENDING_REFERRAL());
            } else {
                mutablePreferences.set(Keys.INSTANCE.getPENDING_REFERRAL(), string);
            }
            return Unit.INSTANCE;
        }
    }

    public final Object setPendingReferralCode(String str, Continuation<? super Preferences> continuation) {
        return PreferencesKt.edit(SettingsPreferencesKt.getRadinDataStore(this.context), new C04802(str, null), continuation);
    }
}
