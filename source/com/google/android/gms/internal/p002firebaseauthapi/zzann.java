package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzann extends zzanm {
    private final byte[] zzb;

    zzann(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.zzb = bArr;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    final byte zza(int i) {
        return this.zzb[i];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final int zzc(int i, int i2, int i3) {
        return zzaoy.zzb(i, this.zzb, 0, i3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final int zzd() {
        return this.zzb.length;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final zzanp zze(int i, int i2) {
        byte[] bArr = this.zzb;
        int iZzk = zzk(0, i2, bArr.length);
        return iZzk == 0 ? zzanp.zza : new zzank(bArr, 0, iZzk);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final zzant zzf() {
        byte[] bArr = this.zzb;
        return zzant.zzE(bArr, 0, bArr.length, true);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final void zzg(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    final void zzh(zzanh zzanhVar) throws IOException {
        byte[] bArr = this.zzb;
        zzanhVar.zza(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final boolean zzi(zzanp zzanpVar) {
        boolean z = zzanpVar instanceof zzann;
        if (z) {
            return Arrays.equals(this.zzb, ((zzann) zzanpVar).zzb);
        }
        boolean z2 = zzanpVar instanceof zzank;
        if (!z2) {
            return zzanpVar.zzi(this);
        }
        byte[] bArr = this.zzb;
        int iZzd = zzanpVar.zzd();
        int length = bArr.length;
        if (length > iZzd) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length <= zzanpVar.zzd()) {
            if (z) {
                return zzanp.zzo(bArr, 0, ((zzann) zzanpVar).zzb, 0, length);
            }
            if (!z2) {
                return zzanpVar.zze(0, length).equals(zze(0, length));
            }
            zzank zzankVar = (zzank) zzanpVar;
            return zzanp.zzo(bArr, 0, zzankVar.zzb, zzankVar.zzc, length);
        }
        throw new IllegalArgumentException("Ran off end of other: 0, " + length + ", " + zzanpVar.zzd());
    }
}
