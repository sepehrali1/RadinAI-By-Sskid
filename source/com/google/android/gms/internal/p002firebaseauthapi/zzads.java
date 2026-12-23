package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.Objects;
import javax.crypto.Mac;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzads extends ThreadLocal {
    final /* synthetic */ zzadt zza;

    zzads(zzadt zzadtVar) {
        Objects.requireNonNull(zzadtVar);
        this.zza = zzadtVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.lang.ThreadLocal
    /* JADX INFO: renamed from: zza, reason: merged with bridge method [inline-methods] */
    public final Mac initialValue() {
        try {
            zzadg zzadgVar = zzadg.zzb;
            zzadt zzadtVar = this.zza;
            Mac mac = (Mac) zzadgVar.zzb(zzadtVar.zzb, Collections.emptyList());
            mac.init(zzadtVar.zzc);
            return mac;
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }
}
