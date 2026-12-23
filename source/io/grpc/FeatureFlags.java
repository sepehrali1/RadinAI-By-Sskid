package io.grpc;

import com.google.common.base.Strings;

/* JADX INFO: loaded from: classes6.dex */
class FeatureFlags {
    private static boolean enableRfc3986Uris = getFlag("GRPC_ENABLE_RFC3986_URIS", true);

    static boolean setRfc3986UrisEnabled(boolean z) {
        boolean z2 = enableRfc3986Uris;
        enableRfc3986Uris = z;
        return z2;
    }

    static boolean getRfc3986UrisEnabled() {
        return enableRfc3986Uris;
    }

    static boolean getFlag(String str, boolean z) {
        String strTrim = System.getenv(str);
        if (strTrim == null) {
            strTrim = System.getProperty(str);
        }
        if (strTrim != null) {
            strTrim = strTrim.trim();
        }
        if (z) {
            return Strings.isNullOrEmpty(strTrim) || Boolean.parseBoolean(strTrim);
        }
        return !Strings.isNullOrEmpty(strTrim) && Boolean.parseBoolean(strTrim);
    }

    private FeatureFlags() {
    }
}
