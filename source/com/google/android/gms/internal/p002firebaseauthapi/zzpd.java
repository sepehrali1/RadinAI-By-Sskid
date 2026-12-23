package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpd implements zzbd {
    private static final byte[] zza = new byte[0];
    private final zzph zzb;
    private final zzpg zzc;
    private final zzpf zzd;
    private final zzpb zze;
    private final int zzf;
    private final byte[] zzg;

    private zzpd(zzph zzphVar, zzpg zzpgVar, zzpf zzpfVar, zzpb zzpbVar, int i, zzadz zzadzVar) {
        this.zzb = zzphVar;
        this.zzc = zzpgVar;
        this.zzd = zzpfVar;
        this.zze = zzpbVar;
        this.zzf = i;
        this.zzg = zzadzVar.zzc();
    }

    public static zzbd zzb(zzmq zzmqVar) throws GeneralSecurityException {
        int i;
        zzmp zzmpVarZzd = zzmqVar.zzd();
        if (zzmpVarZzd.zze() == zzmm.zzg) {
            return zzqg.zzb(zzmqVar);
        }
        zzpg zzpgVarZzc = zzpk.zzc(zzmpVarZzd.zze());
        zzpf zzpfVarZzb = zzpk.zzb(zzmpVarZzd.zzd());
        zzpb zzpbVarZza = zzpk.zza(zzmpVarZzd.zzb());
        zzmm zzmmVarZze = zzmpVarZzd.zze();
        zzmm zzmmVar = zzmm.zzf;
        if (zzmmVarZze.equals(zzmmVar)) {
            i = 32;
        } else if (zzmmVarZze.equals(zzmm.zza)) {
            i = 65;
        } else if (zzmmVarZze.equals(zzmm.zzb)) {
            i = 97;
        } else {
            if (!zzmmVarZze.equals(zzmm.zzc)) {
                throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
            }
            i = 133;
        }
        int i2 = i;
        zzmm zzmmVarZze2 = zzmqVar.zzd().zze();
        if (zzmmVarZze2.equals(zzmmVar) || zzmmVarZze2.equals(zzmm.zza) || zzmmVarZze2.equals(zzmm.zzb) || zzmmVarZze2.equals(zzmm.zzc)) {
            return new zzpd(new zzph(zzadz.zzb(zzmqVar.zzg().zzd(zzbf.zza())), zzmqVar.zzf().zze()), zzpgVarZzc, zzpfVarZzb, zzpbVarZza, i2, zzmqVar.zzf().zzf());
        }
        throw new GeneralSecurityException("Unrecognized or not NIST HPKE KEM identifier");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        byte[] bArr3 = this.zzg;
        int length2 = bArr3.length;
        int i = this.zzf + length2;
        if (length < i) {
            throw new GeneralSecurityException("Ciphertext is too short.");
        }
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length2, i);
        zzph zzphVar = this.zzb;
        zzpg zzpgVar = this.zzc;
        zzpf zzpfVar = this.zzd;
        zzpb zzpbVar = this.zze;
        byte[] bArrZza = zzpgVar.zza(bArrCopyOfRange, zzphVar);
        return zzpc.zza(zzpp.zza, bArrCopyOfRange, bArrZza, zzpgVar, zzpfVar, zzpbVar, new byte[0]).zzb(bArr, i, zza);
    }
}
