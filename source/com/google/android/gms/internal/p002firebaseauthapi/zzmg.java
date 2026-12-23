package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;
import java.security.spec.ECParameterSpec;
import java.security.spec.ECPoint;
import java.util.Arrays;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmg extends zzob {
    private final zzmh zza;

    @Nullable
    private final zzaea zzb;

    @Nullable
    private final zzaeb zzc;

    private zzmg(zzmh zzmhVar, @Nullable zzaea zzaeaVar, @Nullable zzaeb zzaebVar) {
        this.zza = zzmhVar;
        this.zzb = zzaeaVar;
        this.zzc = zzaebVar;
    }

    public static zzmg zze(zzmh zzmhVar, zzaeb zzaebVar) throws GeneralSecurityException {
        if (zzmhVar.zzg() == null) {
            throw new GeneralSecurityException("ECIES private key for X25519 curve cannot be constructed with NIST-curve public key");
        }
        byte[] bArrZzd = zzaebVar.zzd(zzbf.zza());
        byte[] bArrZzc = zzmhVar.zzg().zzc();
        if (bArrZzd.length != 32) {
            throw new GeneralSecurityException("Private key bytes length for X25519 curve must be 32");
        }
        if (Arrays.equals(zzadx.zzb(bArrZzd), bArrZzc)) {
            return new zzmg(zzmhVar, null, zzaebVar);
        }
        throw new GeneralSecurityException("Invalid private key for public key.");
    }

    public static zzmg zzf(zzmh zzmhVar, zzaea zzaeaVar) throws GeneralSecurityException {
        if (zzmhVar.zzh() == null) {
            throw new GeneralSecurityException("ECIES private key for NIST curve cannot be constructed with X25519-curve public key");
        }
        BigInteger bigIntegerZzb = zzaeaVar.zzb(zzbf.zza());
        ECPoint eCPointZzh = zzmhVar.zzh();
        zzma zzmaVarZzd = zzmhVar.zzc().zzd();
        BigInteger order = zzk(zzmaVarZzd).getOrder();
        if (bigIntegerZzb.signum() <= 0 || bigIntegerZzb.compareTo(order) >= 0) {
            throw new GeneralSecurityException("Invalid private value");
        }
        if (zzqx.zze(bigIntegerZzb, zzk(zzmaVarZzd)).equals(eCPointZzh)) {
            return new zzmg(zzmhVar, zzaeaVar, null);
        }
        throw new GeneralSecurityException("Invalid private value");
    }

    private static ECParameterSpec zzk(zzma zzmaVar) {
        if (zzmaVar == zzma.zza) {
            return zzqx.zza;
        }
        if (zzmaVar == zzma.zzb) {
            return zzqx.zzb;
        }
        if (zzmaVar == zzma.zzc) {
            return zzqx.zzc;
        }
        throw new IllegalArgumentException("Unable to determine NIST curve type for ".concat(String.valueOf(String.valueOf(zzmaVar))));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza.zzc();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob, com.google.android.gms.internal.p002firebaseauthapi.zzcb
    public final /* synthetic */ zzbg zzc() {
        return this.zza;
    }

    public final zzmf zzd() {
        return this.zza.zzc();
    }

    public final zzmh zzg() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzob
    public final /* synthetic */ zzoc zzh() {
        return this.zza;
    }

    @Nullable
    public final zzaea zzi() {
        return this.zzb;
    }

    @Nullable
    public final zzaeb zzj() {
        return this.zzc;
    }
}
