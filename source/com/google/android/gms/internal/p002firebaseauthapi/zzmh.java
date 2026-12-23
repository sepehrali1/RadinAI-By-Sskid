package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.spec.ECPoint;
import java.security.spec.EllipticCurve;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmh extends zzoc {
    private final zzmf zza;

    @Nullable
    private final ECPoint zzb;

    @Nullable
    private final zzadz zzc;
    private final zzadz zzd;

    @Nullable
    private final Integer zze;

    private zzmh(zzmf zzmfVar, @Nullable ECPoint eCPoint, @Nullable zzadz zzadzVar, zzadz zzadzVar2, @Nullable Integer num) {
        this.zza = zzmfVar;
        this.zzb = eCPoint;
        this.zzc = zzadzVar;
        this.zzd = zzadzVar2;
        this.zze = num;
    }

    public static zzmh zzd(zzmf zzmfVar, zzadz zzadzVar, @Nullable Integer num) throws GeneralSecurityException {
        if (!zzmfVar.zzd().equals(zzma.zzd)) {
            throw new GeneralSecurityException("createForCurveX25519 may only be called with parameters for curve X25519");
        }
        zzj(zzmfVar.zzg(), num);
        if (zzadzVar.zza() == 32) {
            return new zzmh(zzmfVar, null, zzadzVar, zzi(zzmfVar.zzg(), num), num);
        }
        throw new GeneralSecurityException("Encoded public point byte length for X25519 curve must be 32");
    }

    public static zzmh zze(zzmf zzmfVar, ECPoint eCPoint, @Nullable Integer num) throws GeneralSecurityException {
        EllipticCurve curve;
        if (zzmfVar.zzd().equals(zzma.zzd)) {
            throw new GeneralSecurityException("createForNistCurve may only be called with parameters for NIST curve");
        }
        zzj(zzmfVar.zzg(), num);
        zzma zzmaVarZzd = zzmfVar.zzd();
        if (zzmaVarZzd == zzma.zza) {
            curve = zzqx.zza.getCurve();
        } else if (zzmaVarZzd == zzma.zzb) {
            curve = zzqx.zzb.getCurve();
        } else {
            if (zzmaVarZzd != zzma.zzc) {
                throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(String.valueOf(zzmaVarZzd))));
            }
            curve = zzqx.zzc.getCurve();
        }
        zzqx.zzf(eCPoint, curve);
        return new zzmh(zzmfVar, eCPoint, null, zzi(zzmfVar.zzg(), num), num);
    }

    private static zzadz zzi(zzmd zzmdVar, @Nullable Integer num) {
        if (zzmdVar == zzmd.zzc) {
            return zzsm.zza;
        }
        if (num == null) {
            throw new IllegalStateException("idRequirement must be non-null for EciesParameters.Variant: ".concat(String.valueOf(String.valueOf(zzmdVar))));
        }
        if (zzmdVar == zzmd.zzb) {
            return zzsm.zza(num.intValue());
        }
        if (zzmdVar == zzmd.zza) {
            return zzsm.zzb(num.intValue());
        }
        throw new IllegalStateException("Unknown EciesParameters.Variant: ".concat(String.valueOf(String.valueOf(zzmdVar))));
    }

    private static void zzj(zzmd zzmdVar, @Nullable Integer num) throws GeneralSecurityException {
        zzmd zzmdVar2 = zzmd.zzc;
        if (zzmdVar.equals(zzmdVar2) || num != null) {
            if (zzmdVar.equals(zzmdVar2) && num != null) {
                throw new GeneralSecurityException("'idRequirement' must be null for NO_PREFIX variant.");
            }
        } else {
            throw new GeneralSecurityException("'idRequirement' must be non-null for " + String.valueOf(zzmdVar) + " variant.");
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoc, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    @Nullable
    public final Integer zzb() {
        return this.zze;
    }

    public final zzmf zzc() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzoc
    public final zzadz zzf() {
        return this.zzd;
    }

    @Nullable
    public final zzadz zzg() {
        return this.zzc;
    }

    @Nullable
    public final ECPoint zzh() {
        return this.zzb;
    }
}
