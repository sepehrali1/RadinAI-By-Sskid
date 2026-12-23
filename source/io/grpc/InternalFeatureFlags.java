package io.grpc;

/* JADX INFO: loaded from: classes6.dex */
public class InternalFeatureFlags {
    public static boolean setRfc3986UrisEnabled(boolean z) {
        return FeatureFlags.setRfc3986UrisEnabled(z);
    }

    public static boolean getRfc3986UrisEnabled() {
        return FeatureFlags.getRfc3986UrisEnabled();
    }

    public static boolean getFlag(String str, boolean z) {
        return FeatureFlags.getFlag(str, z);
    }

    private InternalFeatureFlags() {
    }
}
