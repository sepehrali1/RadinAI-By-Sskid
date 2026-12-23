package com.google.android.gms.internal.p002firebaseauthapi;

import java.math.BigInteger;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzpc {
    private static final byte[] zza = new byte[0];
    private final zzpb zzb;
    private final BigInteger zzc;
    private final byte[] zzd;
    private final byte[] zze;
    private BigInteger zzf = BigInteger.ZERO;

    private zzpc(byte[] bArr, byte[] bArr2, byte[] bArr3, BigInteger bigInteger, zzpb zzpbVar) {
        this.zzd = bArr2;
        this.zze = bArr3;
        this.zzc = bigInteger;
        this.zzb = zzpbVar;
    }

    static zzpc zza(byte[] bArr, byte[] bArr2, byte[] bArr3, zzpg zzpgVar, zzpf zzpfVar, zzpb zzpbVar, byte[] bArr4) throws GeneralSecurityException {
        byte[] bArrZzc = zzpp.zzc(zzpgVar.zzb(), zzpfVar.zzc(), zzpbVar.zzb());
        byte[] bArr5 = zzpp.zzl;
        byte[] bArr6 = zza;
        byte[] bArrZzb = zzacx.zzb(bArr, zzpfVar.zze(bArr5, bArr6, "psk_id_hash", bArrZzc), zzpfVar.zze(bArr5, bArr4, "info_hash", bArrZzc));
        byte[] bArrZze = zzpfVar.zze(bArr3, bArr6, "secret", bArrZzc);
        return new zzpc(bArr2, zzpfVar.zzd(bArrZze, bArrZzb, "key", bArrZzc, zzpbVar.zza()), zzpfVar.zzd(bArrZze, bArrZzb, "base_nonce", bArrZzc, 12), BigInteger.ONE.shiftLeft(96).subtract(BigInteger.ONE), zzpbVar);
    }

    private final synchronized byte[] zzc() throws GeneralSecurityException {
        byte[] bArrZzc;
        bArrZzc = zzacx.zzc(this.zze, zzqt.zzb(this.zzf, 12));
        if (this.zzf.compareTo(this.zzc) >= 0) {
            throw new GeneralSecurityException("message limit reached");
        }
        this.zzf = this.zzf.add(BigInteger.ONE);
        return bArrZzc;
    }

    final byte[] zzb(byte[] bArr, int i, byte[] bArr2) throws GeneralSecurityException {
        return this.zzb.zzc(this.zzd, zzc(), bArr, i, bArr2);
    }
}
