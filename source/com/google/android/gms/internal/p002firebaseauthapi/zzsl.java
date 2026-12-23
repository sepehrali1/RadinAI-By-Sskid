package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.concurrent.atomic.AtomicReference;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsl {
    private static final zzsl zza = (zzsl) zzue.zza(new zzud() { // from class: com.google.android.gms.internal.firebase-auth-api.zzsi
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzud
        public final Object zza() throws GeneralSecurityException {
            zzsl zzslVar = new zzsl();
            zzslVar.zzg(new zzri(zzrq.class, new zzrj() { // from class: com.google.android.gms.internal.firebase-auth-api.zzsj
                @Override // com.google.android.gms.internal.p002firebaseauthapi.zzrj
                public final zzcf zza(zzbg zzbgVar, zzcn zzcnVar) {
                    return ((zzrq) zzbgVar).zzd(zzcnVar);
                }
            }));
            zzslVar.zzi(new zzsr(zzrr.class, zzch.class, new zzss() { // from class: com.google.android.gms.internal.firebase-auth-api.zzsk
                @Override // com.google.android.gms.internal.p002firebaseauthapi.zzss
                public final zzch zza(zzca zzcaVar) {
                    return ((zzrr) zzcaVar).zzb();
                }
            }));
            return zzslVar;
        }
    });
    private final AtomicReference zzb = new AtomicReference(new zzub(new zztz(), null));

    public static zzsl zze() {
        return zza;
    }

    public final zzbg zza(zzcf zzcfVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        return ((zzub) this.zzb.get()).zza(zzcfVar, zzcnVar);
    }

    public final zzca zzb(zzch zzchVar) throws GeneralSecurityException {
        return ((zzub) this.zzb.get()).zzb(zzchVar);
    }

    public final zzcf zzc(zzbg zzbgVar, @Nullable zzcn zzcnVar) throws GeneralSecurityException {
        return ((zzub) this.zzb.get()).zzc(zzbgVar, zzcnVar);
    }

    public final zzch zzd(zzca zzcaVar) throws GeneralSecurityException {
        return ((zzub) this.zzb.get()).zzd(zzcaVar);
    }

    public final synchronized void zzf(zzrh zzrhVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztz zztzVar = new zztz((zzub) atomicReference.get());
        zztzVar.zza(zzrhVar);
        atomicReference.set(new zzub(zztzVar, null));
    }

    public final synchronized void zzg(zzrl zzrlVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztz zztzVar = new zztz((zzub) atomicReference.get());
        zztzVar.zzb(zzrlVar);
        atomicReference.set(new zzub(zztzVar, null));
    }

    public final synchronized void zzh(zzsq zzsqVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztz zztzVar = new zztz((zzub) atomicReference.get());
        zztzVar.zzc(zzsqVar);
        atomicReference.set(new zzub(zztzVar, null));
    }

    public final synchronized void zzi(zzsu zzsuVar) throws GeneralSecurityException {
        AtomicReference atomicReference = this.zzb;
        zztz zztzVar = new zztz((zzub) atomicReference.get());
        zztzVar.zzd(zzsuVar);
        atomicReference.set(new zzub(zztzVar, null));
    }

    public final boolean zzj(zzcf zzcfVar) {
        return ((zzub) this.zzb.get()).zzi(zzcfVar);
    }

    public final boolean zzk(zzch zzchVar) {
        return ((zzub) this.zzb.get()).zzj(zzchVar);
    }
}
