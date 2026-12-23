package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzank extends zzanm {
    private final byte[] zzb;
    private final int zzc;
    private final int zzd;

    zzank(byte[] bArr, int i, int i2) {
        super(null);
        zzk(i, i + i2, bArr.length);
        this.zzb = bArr;
        this.zzc = i;
        this.zzd = i2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    final byte zza(int i) {
        return this.zzb[this.zzc + i];
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final int zzc(int i, int i2, int i3) {
        return zzaoy.zzb(i, this.zzb, this.zzc, i3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final int zzd() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final zzanp zze(int i, int i2) {
        int iZzk = zzk(i, i2, this.zzd);
        return iZzk == 0 ? zzanp.zza : new zzank(this.zzb, this.zzc + i, iZzk);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    public final zzant zzf() {
        return zzant.zzE(this.zzb, this.zzc, this.zzd, true);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final void zzg(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.zzb, this.zzc, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    final void zzh(zzanh zzanhVar) throws IOException {
        zzanhVar.zza(this.zzb, this.zzc, this.zzd);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzanp
    protected final boolean zzi(zzanp zzanpVar) {
        boolean z = zzanpVar instanceof zzann;
        if (!z && !(zzanpVar instanceof zzank)) {
            return zzanpVar.zzi(this);
        }
        int i = this.zzd;
        if (i > zzanpVar.zzd()) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > zzanpVar.zzd()) {
            throw new IllegalArgumentException("Ran off end of other: 0, " + i + ", " + zzanpVar.zzd());
        }
        if (z) {
            return zzanp.zzo(this.zzb, this.zzc, ((zzann) zzanpVar).zzb, 0, i);
        }
        if (zzanpVar instanceof zzank) {
            zzank zzankVar = (zzank) zzanpVar;
            return zzanp.zzo(this.zzb, this.zzc, zzankVar.zzb, zzankVar.zzc, i);
        }
        zzanp zzanpVarZze = zzanpVar.zze(0, i);
        int i2 = this.zzc;
        return zzanpVarZze.equals(zze(i2, i + i2));
    }
}
