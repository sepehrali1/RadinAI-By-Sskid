package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzaoa extends zzanh {
    Object zza;

    private zzaoa() {
        throw null;
    }

    /* synthetic */ zzaoa(zzanz zzanzVar) {
    }

    public final void zzB() {
        if (zzb() > 0) {
            throw new IllegalStateException("Did not write as much data as expected.");
        }
        if (zzb() < 0) {
            throw new IllegalStateException("Wrote more data than expected.");
        }
    }

    public abstract int zzb();

    public abstract void zzc() throws IOException;

    public abstract void zzd(byte b) throws IOException;

    public abstract void zzf(int i, boolean z) throws IOException;

    public abstract void zzg(int i, zzanp zzanpVar) throws IOException;

    public abstract void zzh(int i, int i2) throws IOException;

    public abstract void zzi(int i) throws IOException;

    public abstract void zzj(int i, long j) throws IOException;

    public abstract void zzk(long j) throws IOException;

    public abstract void zzl(int i, int i2) throws IOException;

    public abstract void zzm(int i) throws IOException;

    public abstract void zzn(int i, zzapq zzapqVar) throws IOException;

    public abstract void zzo(int i, zzanp zzanpVar) throws IOException;

    public abstract void zzp(int i, String str) throws IOException;

    public abstract void zzr(int i, int i2) throws IOException;

    public abstract void zzs(int i, int i2) throws IOException;

    public abstract void zzt(int i) throws IOException;

    public abstract void zzu(int i, long j) throws IOException;

    public abstract void zzv(long j) throws IOException;
}
