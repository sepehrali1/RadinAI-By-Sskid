package com.example;

import android.content.Context;
import android.content.Intent;
import android.util.Log;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.firebase.FirebaseApp;
import com.google.firebase.appcheck.FirebaseAppCheck;
import com.google.firebase.appcheck.recaptcha.RecaptchaAppCheckProviderFactory;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: compiled from: AppCheckInit.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001c\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u000b\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"}, d2 = {"TAG", "", "DEBUG_TOKEN_EXTRA", "DEBUG_STORE_PREFIX", "DEBUG_SECRET_KEY", "RECAPTCHA_SITE_KEY_RES", "configureAppCheck", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "app"}, k = 2, mv = {2, 4, 0}, xi = AndroidUiModes.UI_MODE_NIGHT_MASK)
public final class AppCheckInitKt {
    private static final String DEBUG_SECRET_KEY = "com.google.firebase.appcheck.debug.DEBUG_SECRET";
    private static final String DEBUG_STORE_PREFIX = "com.google.firebase.appcheck.debug.store.";
    private static final String DEBUG_TOKEN_EXTRA = "FIREBASE_APPCHECK_DEBUG_TOKEN";
    private static final String RECAPTCHA_SITE_KEY_RES = "recaptcha_site_key";
    private static final String TAG = "AppCheckInit";

    public static final void configureAppCheck(Context context, Intent intent) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            if (FirebaseApp.getApps(context).isEmpty()) {
                FirebaseApp.initializeApp(context);
            }
            int identifier = context.getResources().getIdentifier(RECAPTCHA_SITE_KEY_RES, "string", context.getPackageName());
            if (identifier != 0) {
                String string = context.getString(identifier);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                if (!StringsKt.isBlank(string)) {
                    FirebaseAppCheck.getInstance().installAppCheckProviderFactory(RecaptchaAppCheckProviderFactory.getInstance(string));
                    Log.d(TAG, "RecaptchaAppCheckProviderFactory installed.");
                    return;
                } else {
                    Log.e(TAG, "recaptcha_site_key resource string is blank.");
                    return;
                }
            }
            Log.e(TAG, "recaptcha_site_key string resource not found.");
        } catch (Exception e) {
            Log.e(TAG, "Failed to initialize Firebase App Check", e);
        }
    }
}
