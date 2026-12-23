package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Iterator;
import java.util.NoSuchElementException;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqe implements Iterator {
    final /* synthetic */ zzaqh zza;
    private int zzb;

    /* synthetic */ zzaqe(zzaqh zzaqhVar, zzaqg zzaqgVar) {
        Objects.requireNonNull(zzaqhVar);
        this.zza = zzaqhVar;
        this.zzb = -1;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        zzaqh zzaqhVar = this.zza;
        zzaqhVar.zzk();
        return this.zzb + 1 < zzaqhVar.zzb;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        zzaqh zzaqhVar = this.zza;
        zzaqhVar.zzk();
        if (!hasNext()) {
            throw new NoSuchElementException();
        }
        Object[] objArr = zzaqhVar.zza;
        int i = this.zzb + 1;
        this.zzb = i;
        return (zzaqd) objArr[i];
    }
}
