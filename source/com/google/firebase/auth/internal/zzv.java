package com.google.firebase.auth.internal;

import com.google.android.gms.internal.p002firebaseauthapi.zzalr;
import com.google.firebase.auth.ActionCodeInfo;
import com.google.firebase.auth.ActionCodeResult;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzv implements ActionCodeResult {
    private final int zza;
    private final String zzb;
    private final String zzc;
    private final ActionCodeInfo zzd;

    public zzv(zzalr zzalrVar) {
        int i;
        this.zzb = zzalrVar.zzh() ? zzalrVar.zzd() : zzalrVar.zzc();
        this.zzc = zzalrVar.zzc();
        ActionCodeInfo zztVar = null;
        if (!zzalrVar.zzi()) {
            this.zza = 3;
            this.zzd = null;
            return;
        }
        switch (zzalrVar.zze()) {
            case "REVERT_SECOND_FACTOR_ADDITION":
                i = 6;
                break;
            case "PASSWORD_RESET":
                i = 0;
                break;
            case "VERIFY_EMAIL":
                i = 1;
                break;
            case "VERIFY_AND_CHANGE_EMAIL":
                i = 5;
                break;
            case "EMAIL_SIGNIN":
                i = 4;
                break;
            case "RECOVER_EMAIL":
                i = 2;
                break;
            default:
                i = 3;
                break;
        }
        this.zza = i;
        if (i != 4 && i != 3) {
            if (zzalrVar.zzg()) {
                zztVar = new zzu(zzalrVar.zzc(), zzbj.zza(zzalrVar.zzb()));
            } else if (zzalrVar.zzh()) {
                zztVar = new zzs(zzalrVar.zzd(), zzalrVar.zzc());
            } else if (zzalrVar.zzf()) {
                zztVar = new zzt(zzalrVar.zzc());
            }
        }
        this.zzd = zztVar;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final String getData(int i) {
        if (this.zza == 4) {
            return null;
        }
        if (i == 0) {
            return this.zzb;
        }
        if (i != 1) {
            return null;
        }
        return this.zzc;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final ActionCodeInfo getInfo() {
        return this.zzd;
    }

    @Override // com.google.firebase.auth.ActionCodeResult
    public final int getOperation() {
        return this.zza;
    }
}
