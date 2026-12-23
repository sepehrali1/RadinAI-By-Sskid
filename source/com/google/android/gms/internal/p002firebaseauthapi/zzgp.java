package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.BufferUnderflowException;
import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgp implements zzax {
    public static final /* synthetic */ int zza = 0;
    private static final byte[] zzb = new byte[0];
    private static final Set zzc;
    private final String zzd;
    private final zzca zze;
    private final zzax zzf;

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.ChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.XChaCha20Poly1305Key");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesCtrHmacAeadKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesGcmSivKey");
        hashSet.add("type.googleapis.com/google.crypto.tink.AesEaxKey");
        zzc = Collections.unmodifiableSet(hashSet);
    }

    @Deprecated
    zzgp(zzaax zzaaxVar, zzax zzaxVar) throws GeneralSecurityException {
        if (!zzc.contains(zzaaxVar.zzg())) {
            throw new IllegalArgumentException("Unsupported DEK key type: " + zzaaxVar.zzg() + ". Only Tink AEAD key types are supported.");
        }
        this.zzd = zzaaxVar.zzg();
        zzaav zzaavVarZzb = zzaax.zzb(zzaaxVar);
        zzaavVarZzb.zzc(5);
        this.zze = zzco.zza(((zzaax) zzaavVarZzb.zzh()).zzq(), zzcm.zza());
        this.zzf = zzaxVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zza(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        try {
            ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
            int i = byteBufferWrap.getInt();
            if (i <= 0 || i > 4096 || i > bArr.length - 4) {
                throw new GeneralSecurityException("length of encrypted DEK too large");
            }
            byte[] bArr3 = new byte[i];
            byteBufferWrap.get(bArr3, 0, i);
            byte[] bArr4 = new byte[byteBufferWrap.remaining()];
            byteBufferWrap.get(bArr4, 0, byteBufferWrap.remaining());
            byte[] bArrZza = this.zzf.zza(bArr3, zzb);
            String str = this.zzd;
            zzanp zzanpVar = zzanp.zza;
            return ((zzax) zzsh.zza().zzb(zzsl.zze().zza(zzcf.zzc(str, zzanp.zzl(bArrZza, 0, bArrZza.length), zzcd.zzb, zzce.zzd, null), zzbf.zza()), zzax.class)).zza(bArr4, null);
        } catch (IndexOutOfBoundsException | NegativeArraySizeException | BufferUnderflowException e) {
            throw new GeneralSecurityException("invalid ciphertext", e);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzax
    public final byte[] zzb(byte[] bArr, byte[] bArr2) throws GeneralSecurityException {
        zzbg zzbgVarZza = zzsa.zzb().zza(this.zze, null);
        byte[] bArrZzb = this.zzf.zzb(zzsl.zze().zzc(zzbgVarZza, zzbf.zza()).zzd().zzp(), zzb);
        int length = bArrZzb.length;
        if (length > 4096) {
            throw new GeneralSecurityException("length of encrypted DEK too large");
        }
        byte[] bArrZzb2 = ((zzax) zzsh.zza().zzb(zzbgVarZza, zzax.class)).zzb(bArr, null);
        return ByteBuffer.allocate(length + 4 + bArrZzb2.length).putInt(length).put(bArrZzb).put(bArrZzb2).array();
    }
}
