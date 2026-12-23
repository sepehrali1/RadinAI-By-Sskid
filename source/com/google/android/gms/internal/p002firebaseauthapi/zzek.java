package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzek {
    public static final zzaax zza = zzc(16);
    public static final zzaax zzb = zzc(32);
    public static final zzaax zzc;

    static {
        zzb(16, 16);
        zzb(32, 16);
        zzc = zza(16, 16, 32, 16, zzzs.SHA256);
        zza(32, 16, 32, 32, zzzs.SHA256);
        zzaav zzaavVarZza = zzaax.zza();
        int i = zzgj.zza;
        zzaavVarZza.zza("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        zzaavVarZza.zzc(3);
        zzaav zzaavVarZza2 = zzaax.zza();
        int i2 = zzig.zza;
        zzaavVarZza2.zza("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        zzaavVarZza2.zzc(3);
    }

    public static zzaax zza(int i, int i2, int i3, int i4, zzzs zzzsVar) {
        zzxi zzxiVarZzb = zzxk.zzb();
        zzxl zzxlVarZzb = zzxn.zzb();
        zzxlVarZzb.zza(16);
        zzxiVarZzb.zzb((zzxn) zzxlVarZzb.zzh());
        zzxiVarZzb.zza(i);
        zzxk zzxkVar = (zzxk) zzxiVarZzb.zzh();
        zzzw zzzwVarZzc = zzzy.zzc();
        zzzz zzzzVarZzc = zzaab.zzc();
        zzzzVarZzc.zza(zzzsVar);
        zzzzVarZzc.zzb(i4);
        zzzwVarZzc.zzb((zzaab) zzzzVarZzc.zzh());
        zzzwVarZzc.zza(32);
        zzzy zzzyVar = (zzzy) zzzwVarZzc.zzh();
        zzxc zzxcVarZza = zzxe.zza();
        zzxcVarZza.zza(zzxkVar);
        zzxcVarZza.zzb(zzzyVar);
        zzxe zzxeVar = (zzxe) zzxcVarZza.zzh();
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zzb(zzxeVar.zzo());
        int i5 = zzeu.zza;
        zzaavVarZza.zza("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        zzaavVarZza.zzc(3);
        return (zzaax) zzaavVarZza.zzh();
    }

    public static zzaax zzb(int i, int i2) {
        zzxr zzxrVarZzb = zzxt.zzb();
        zzxrVarZzb.zza(i);
        zzxu zzxuVarZzb = zzxw.zzb();
        zzxuVarZzb.zza(16);
        zzxrVarZzb.zzb((zzxw) zzxuVarZzb.zzh());
        zzxt zzxtVar = (zzxt) zzxrVarZzb.zzh();
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zzb(zzxtVar.zzo());
        int i3 = zzff.zza;
        zzaavVarZza.zza("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzaavVarZza.zzc(3);
        return (zzaax) zzaavVarZza.zzh();
    }

    public static zzaax zzc(int i) {
        zzya zzyaVarZzc = zzyc.zzc();
        zzyaVarZzc.zza(i);
        zzyc zzycVar = (zzyc) zzyaVarZzc.zzh();
        zzaav zzaavVarZza = zzaax.zza();
        zzaavVarZza.zzb(zzycVar.zzo());
        int i2 = zzfq.zza;
        zzaavVarZza.zza("type.googleapis.com/google.crypto.tink.AesGcmKey");
        zzaavVarZza.zzc(3);
        return (zzaax) zzaavVarZza.zzh();
    }
}
