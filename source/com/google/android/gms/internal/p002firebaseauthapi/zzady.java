package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzady implements zzax {
    private final zzju zza;
    private final byte[] zzb;

    private zzady(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        this.zza = new zzju(bArr);
        this.zzb = bArr2;
    }

    public static zzax zzc(zzic zzicVar) throws GeneralSecurityException {
        return new zzady(zzicVar.zzf().zzd(zzbf.zza()), zzicVar.zzc().zzc());
    }

    private final byte[] zzd(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        int length = bArr.length;
        if (length < 40) {
            throw new GeneralSecurityException("ciphertext too short");
        }
        return this.zza.zzc(ByteBuffer.wrap(bArr, 24, length - 24), Arrays.copyOf(bArr, 24), null);
    }

    private final byte[] zze(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        ByteBuffer byteBufferAllocate = ByteBuffer.allocate(bArr.length + 40);
        byte[] bArrZzb = zzty.zzb(24);
        byteBufferAllocate.put(bArrZzb);
        this.zza.zzb(byteBufferAllocate, bArrZzb, bArr, null);
        return byteBufferAllocate.array();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        if (length == 0) {
            return zzd(bArr, null);
        }
        if (zzuf.zzb(bArr3, bArr)) {
            return zzd(Arrays.copyOfRange(bArr, length, bArr.length), null);
        }
        throw new GeneralSecurityException("Decryption failed (OutputPrefix mismatch).");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        byte[] bArr3 = this.zzb;
        int length = bArr3.length;
        byte[] bArrZze = zze(bArr, null);
        return length == 0 ? bArrZze : zzacx.zzb(bArr3, bArrZze);
    }
}
