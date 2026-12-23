package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzan extends zzah {
    static final zzah zza;
    static final zzaw zzb;
    final transient Object[] zzc;
    private final transient int zzd;

    static {
        zzan zzanVar = new zzan(new Object[0], 0);
        zza = zzanVar;
        zzb = new zzaf(zzanVar, 0);
    }

    zzan(Object[] objArr, int i) {
        this.zzc = objArr;
        this.zzd = i;
    }

    @Override // java.util.List
    public final Object get(int i) {
        zzp.zza(i, this.zzd, "index");
        return Objects.requireNonNull(this.zzc[i]);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzah, com.google.android.gms.internal.p002firebaseauthapi.zzad
    final int zza(Object[] objArr, int i) {
        Object[] objArr2 = this.zzc;
        int i2 = this.zzd;
        System.arraycopy(objArr2, 0, objArr, 0, i2);
        return i2;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad
    final int zzb() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad
    final int zzc() {
        return 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad
    final Object[] zze() {
        return this.zzc;
    }
}
