package com.google.firebase.auth;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class FirebaseAuthPasswordDoesNotMeetRequirementsException extends FirebaseAuthException {
    private final String zza;

    public FirebaseAuthPasswordDoesNotMeetRequirementsException(String str, String str2, String str3) {
        super(str, str2);
        this.zza = str3;
    }

    public String getReason() {
        return this.zza;
    }
}
