package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zznz {
    public static final zzaax zza;
    private static final byte[] zzb;

    static {
        byte[] bArr = new byte[0];
        zzb = bArr;
        zza = zza(zzzo.NIST_P256, zzzs.SHA256, zzyv.UNCOMPRESSED, zzek.zza, 3, bArr);
        zza(zzzo.NIST_P256, zzzs.SHA256, zzyv.COMPRESSED, zzek.zza, 5, bArr);
        zza(zzzo.NIST_P256, zzzs.SHA256, zzyv.UNCOMPRESSED, zzek.zzc, 3, bArr);
    }

    @Deprecated
    static zzaax zza(zzzo zzzoVar, zzzs zzzsVar, zzyv zzyvVar, zzaax zzaaxVar, int i, byte[] bArr) {
        zzyz zzyzVarZza = zzzb.zza();
        zzzl zzzlVarZza = zzzn.zza();
        zzzlVarZza.zza(zzzoVar);
        zzzlVarZza.zzb(zzzsVar);
        zzzlVarZza.zzc(zzanp.zzl(bArr, 0, 0));
        zzzn zzznVar = (zzzn) zzzlVarZza.zzh();
        zzyw zzywVarZza = zzyy.zza();
        zzywVarZza.zza(zzaaxVar);
        zzyy zzyyVar = (zzyy) zzywVarZza.zzh();
        zzzc zzzcVarZzc = zzze.zzc();
        zzzcVarZzc.zzc(zzznVar);
        zzzcVarZzc.zza(zzyyVar);
        zzzcVarZzc.zzb(zzyvVar);
        zzyzVarZza.zza((zzze) zzzcVarZzc.zzh());
        zzzb zzzbVar = (zzzb) zzyzVarZza.zzh();
        zzaav zzaavVarZza = zzaax.zza();
        int i2 = zzlx.zza;
        zzaavVarZza.zza("type.googleapis.com/google.crypto.tink.EciesAeadHkdfPrivateKey");
        zzaavVarZza.zzc(i);
        zzaavVarZza.zzb(zzzbVar.zzo());
        return (zzaax) zzaavVarZza.zzh();
    }
}
