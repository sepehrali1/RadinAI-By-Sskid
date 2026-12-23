package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.firebase.auth.PhoneMultiFactorInfo;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzahm extends zzajc {
    private final boolean zzA;
    private final String zzB;
    private final String zzC;
    private final String zzD;
    private final boolean zzE;
    private final PhoneMultiFactorInfo zza;
    private final String zzb;
    private final String zzc;
    private final long zzd;
    private final boolean zzz;

    public zzahm(PhoneMultiFactorInfo phoneMultiFactorInfo, String str, String str2, long j, boolean z, boolean z2, String str3, String str4, String str5, boolean z3) {
        super(8);
        this.zza = (PhoneMultiFactorInfo) Preconditions.checkNotNull(phoneMultiFactorInfo);
        this.zzb = Preconditions.checkNotEmpty(str);
        this.zzc = str2;
        this.zzd = j;
        this.zzz = z;
        this.zzA = z2;
        this.zzB = str3;
        this.zzC = str4;
        this.zzD = str5;
        this.zzE = z3;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final String zza() {
        return "startMfaSignInWithPhoneNumber";
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajc
    public final void zzb() {
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaje
    public final void zzc(TaskCompletionSource taskCompletionSource, zzaia zzaiaVar) {
        this.zzk = new zzajb(this, taskCompletionSource);
        zzaiaVar.zzD(this.zza, this.zzb, this.zzc, this.zzd, this.zzz, this.zzA, this.zzB, this.zzC, this.zzD, this.zzE, this.zzf);
    }
}
