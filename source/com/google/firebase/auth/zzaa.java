package com.google.firebase.auth;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.internal.zzbs;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
final class zzaa extends zzbs {
    final /* synthetic */ String zza;
    final /* synthetic */ boolean zzb;
    final /* synthetic */ FirebaseUser zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ FirebaseAuth zzf;

    zzaa(FirebaseAuth firebaseAuth, String str, boolean z, FirebaseUser firebaseUser, String str2, String str3) {
        this.zza = str;
        this.zzb = z;
        this.zzc = firebaseUser;
        this.zzd = str2;
        this.zze = str3;
        Objects.requireNonNull(firebaseAuth);
        this.zzf = firebaseAuth;
    }

    @Override // com.google.firebase.auth.internal.zzbs
    public final Task zza(String str) {
        boolean zIsEmpty = TextUtils.isEmpty(str);
        String str2 = this.zza;
        if (zIsEmpty) {
            Log.i("FirebaseAuth", "Logging in as " + str2 + " with empty reCAPTCHA token");
        } else {
            Log.i("FirebaseAuth", "Got reCAPTCHA token for login with email ".concat(String.valueOf(str2)));
        }
        boolean z = this.zzb;
        FirebaseAuth firebaseAuth = this.zzf;
        if (!z) {
            return firebaseAuth.zzd.zzF(firebaseAuth.zzj, this.zza, this.zzd, this.zze, str, new zzad(firebaseAuth));
        }
        return firebaseAuth.zzd.zzt(firebaseAuth.zzj, (FirebaseUser) Preconditions.checkNotNull(this.zzc), this.zza, this.zzd, this.zze, str, new zzae(firebaseAuth));
    }
}
