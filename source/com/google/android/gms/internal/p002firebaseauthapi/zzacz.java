package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.interfaces.ECPrivateKey;
import java.security.spec.EllipticCurve;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzacz implements zzbd {
    private final ECPrivateKey zza;
    private final zzadb zzb;
    private final String zzc;
    private final byte[] zzd;
    private final zzadd zze;
    private final zzoi zzf;
    private final byte[] zzg;

    private zzacz(ECPrivateKey eCPrivateKey, byte[] bArr, String str, zzadd zzaddVar, zzoi zzoiVar, byte[] bArr2) {
        this.zza = eCPrivateKey;
        this.zzb = new zzadb(eCPrivateKey);
        this.zzd = bArr;
        this.zzc = str;
        this.zze = zzaddVar;
        this.zzf = zzoiVar;
        this.zzg = bArr2;
    }

    public static zzbd zzb(zzmg zzmgVar) throws GeneralSecurityException {
        ECPrivateKey eCPrivateKeyZzc = zzade.zzc((zzadc) zzada.zza.zzb(zzmgVar.zzd().zzd()), zzqt.zza(zzmgVar.zzi().zzb(zzbf.zza())));
        byte[] bArrZzc = new byte[0];
        if (zzmgVar.zzd().zzh() != null) {
            bArrZzc = zzmgVar.zzd().zzh().zzc();
        }
        return new zzacz(eCPrivateKeyZzc, bArrZzc, zzada.zzc(zzmgVar.zzd().zze()), (zzadd) zzada.zzb.zzb(zzmgVar.zzd().zzf()), zzoj.zza(zzmgVar.zzd()), zzmgVar.zzg().zzf().zzc());
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0039  */
    /* JADX WARN: Code duplicated, block: B:18:0x0053  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbd
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int i;
        int length;
        int i2;
        byte[] bArr3 = this.zzg;
        if (!zzuf.zzb(bArr3, bArr)) {
            throw new GeneralSecurityException("Invalid ciphertext (output prefix mismatch)");
        }
        EllipticCurve curve = this.zza.getParams().getCurve();
        zzadd zzaddVar = this.zze;
        int iZza = (zzade.zza(curve) + 7) / 8;
        int iOrdinal = zzaddVar.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal != 1) {
                if (iOrdinal != 2) {
                    throw new GeneralSecurityException("unknown EC point format");
                }
                i = iZza + iZza;
            }
            length = bArr3.length;
            i2 = i + length;
            if (bArr.length >= i2) {
                throw new GeneralSecurityException("ciphertext too short");
            }
            byte[] bArrCopyOfRange = Arrays.copyOfRange(bArr, length, i2);
            zzadb zzadbVar = this.zzb;
            String str = this.zzc;
            byte[] bArr4 = this.zzd;
            zzoi zzoiVar = this.zzf;
            return zzoiVar.zzb(zzadbVar.zza(bArrCopyOfRange, str, bArr4, null, zzoiVar.zza(), zzaddVar), bArr, i2);
        }
        iZza += iZza;
        i = iZza + 1;
        length = bArr3.length;
        i2 = i + length;
        if (bArr.length >= i2) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        byte[] bArrCopyOfRange2 = Arrays.copyOfRange(bArr, length, i2);
        zzadb zzadbVar2 = this.zzb;
        String str2 = this.zzc;
        byte[] bArr5 = this.zzd;
        zzoi zzoiVar2 = this.zzf;
        return zzoiVar2.zzb(zzadbVar2.zza(bArrCopyOfRange2, str2, bArr5, null, zzoiVar2.zza(), zzaddVar), bArr, i2);
    }
}
