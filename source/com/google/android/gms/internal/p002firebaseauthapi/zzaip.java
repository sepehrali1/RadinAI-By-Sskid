package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.zzag;
import com.google.firebase.auth.zzaw;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaip extends zzaji implements zzajy {
    zzaij zza;
    zzaik zzb;
    zzajm zzc;
    zzaii zzd;
    zzaiq zze;
    private final zzaio zzf;
    private final FirebaseApp zzg;
    private final String zzh;

    zzaip(FirebaseApp firebaseApp, zzaio zzaioVar, zzajm zzajmVar, zzaij zzaijVar, zzaik zzaikVar, zzaii zzaiiVar) {
        this.zzg = firebaseApp;
        String apiKey = firebaseApp.getOptions().getApiKey();
        this.zzh = apiKey;
        firebaseApp.getOptions().getProjectId();
        this.zzf = (zzaio) Preconditions.checkNotNull(zzaioVar);
        zzz(null, null, null, null);
        zzajz.zzf(apiKey, this);
    }

    private final void zzz(zzajm zzajmVar, zzaij zzaijVar, zzaik zzaikVar, zzaii zzaiiVar) {
        this.zzc = null;
        this.zza = null;
        this.zzb = null;
        this.zzd = null;
        String strZza = zzajw.zza("firebear.secureToken");
        if (TextUtils.isEmpty(strZza)) {
            strZza = zzajz.zze(this.zzh);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for secureToken URL: ".concat(String.valueOf(strZza)));
        }
        if (this.zzc == null) {
            this.zzc = new zzajm(strZza, zza());
        }
        String strZza2 = zzajw.zza("firebear.identityToolkit");
        if (TextUtils.isEmpty(strZza2)) {
            strZza2 = zzajz.zzc(this.zzh);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkit URL: ".concat(String.valueOf(strZza2)));
        }
        if (this.zza == null) {
            this.zza = new zzaij(strZza2, zza());
        }
        String strZza3 = zzajw.zza("firebear.identityToolkitV2");
        if (TextUtils.isEmpty(strZza3)) {
            strZza3 = zzajz.zzd(this.zzh);
        } else {
            Log.e("LocalClient", "Found hermetic configuration for identityToolkitV2 URL: ".concat(String.valueOf(strZza3)));
        }
        if (this.zzb == null) {
            this.zzb = new zzaik(strZza3, zza());
        }
        zzaw zzawVarZze = zzag.zzd(this.zzg).zze();
        if (zzawVarZze != null) {
            String strZza4 = zzajw.zza("firebear.identityPlatformV2");
            if (TextUtils.isEmpty(strZza4)) {
                strZza4 = zzajz.zzb(this.zzh, zzawVarZze.zza());
            } else {
                Log.e("LocalClient", "Found hermetic configuration for identityPlatformV2 URL: ".concat(String.valueOf(strZza4)));
            }
            if (this.zzd == null) {
                this.zzd = new zzaii(strZza4, zza());
            }
        }
    }

    final zzaiq zza() {
        if (this.zze == null) {
            FirebaseApp firebaseApp = this.zzg;
            this.zze = new zzaiq(firebaseApp.getApplicationContext(), firebaseApp, this.zzf.zzb());
        }
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzb(zzakg zzakgVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzakgVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/createAuthUri", this.zzh), zzakgVar, zzajhVar, new zzakh(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzc(zzaki zzakiVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzakiVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/deleteAccount", this.zzh), zzakiVar, zzajhVar, null, zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzd(zzakj zzakjVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzakjVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/emailLinkSignin", this.zzh), zzakjVar, zzajhVar, new zzakk(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zze(zzakl zzaklVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzaklVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts/mfaEnrollment:finalize", this.zzh), zzaklVar, zzajhVar, new zzakm(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzf(zzakn zzaknVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzaknVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts/mfaSignIn:finalize", this.zzh), zzaknVar, zzajhVar, new zzako(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzg(zzakv zzakvVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzakvVar);
        Preconditions.checkNotNull(zzajhVar);
        zzajm zzajmVar = this.zzc;
        zzajj.zzb(zzajmVar.zza("/token", this.zzh), zzakvVar, zzajhVar, new zzalh(), zzajmVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzh(zzakw zzakwVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzakwVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/getAccountInfo", this.zzh), zzakwVar, zzajhVar, new zzakx(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzi(zzala zzalaVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalaVar);
        Preconditions.checkNotNull(zzajhVar);
        if (zzalaVar.zzb() != null) {
            zza().zzc(zzalaVar.zzb().zze());
        }
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/getOobConfirmationCode", this.zzh), zzalaVar, zzajhVar, new zzalb(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzj(zzalc zzalcVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalcVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zza(zzaijVar.zza("/getRecaptchaParam", this.zzh), zzajhVar, new zzald(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzk(zzalf zzalfVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalfVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaik zzaikVar = this.zzb;
        String str = zzaikVar.zza("/recaptchaConfig", this.zzh) + "&clientType=" + zzalfVar.zzc() + "&version=" + zzalfVar.zzd();
        if (!zzx.zzd(zzalfVar.zze())) {
            str = str + "&tenantId=" + zzalfVar.zze();
        }
        zzajj.zza(str, zzajhVar, new zzalg(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzajy
    public final void zzl() {
        zzz(null, null, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzm(zzalq zzalqVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalqVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/resetPassword", this.zzh), zzalqVar, zzajhVar, new zzalr(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzn(zzalt zzaltVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzaltVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts:revokeToken", this.zzh), zzaltVar, zzajhVar, new zzalu(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzo(zzalv zzalvVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalvVar);
        Preconditions.checkNotNull(zzajhVar);
        if (!TextUtils.isEmpty(zzalvVar.zzc())) {
            zza().zzc(zzalvVar.zzc());
        }
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/sendVerificationCode", this.zzh), zzalvVar, zzajhVar, new zzalw(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzp(zzalx zzalxVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzalxVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/setAccountInfo", this.zzh), zzalxVar, zzajhVar, new zzaly(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzq(String str, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzajhVar);
        zza().zzb(str);
        ((zzafq) zzajhVar).zza.zzp();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzr(zzama zzamaVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamaVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/signupNewUser", this.zzh), zzamaVar, zzajhVar, new zzamb(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzs(zzamc zzamcVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamcVar);
        Preconditions.checkNotNull(zzajhVar);
        if (zzamcVar instanceof zzamg) {
            zzamg zzamgVar = (zzamg) zzamcVar;
            if (!TextUtils.isEmpty(zzamgVar.zzc())) {
                zza().zzc(zzamgVar.zzc());
            }
        }
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts/mfaEnrollment:start", this.zzh), zzamcVar, zzajhVar, new zzamd(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzt(zzame zzameVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzameVar);
        Preconditions.checkNotNull(zzajhVar);
        if (!TextUtils.isEmpty(zzameVar.zzc())) {
            zza().zzc(zzameVar.zzc());
        }
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts/mfaSignIn:start", this.zzh), zzameVar, zzajhVar, new zzamf(), zzaikVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzu(zzamn zzamnVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamnVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/verifyAssertion", this.zzh), zzamnVar, zzajhVar, new zzamp(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzv(zzamq zzamqVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamqVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/verifyCustomToken", this.zzh), zzamqVar, zzajhVar, new zzamr(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzw(zzams zzamsVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamsVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/verifyPassword", this.zzh), zzamsVar, zzajhVar, new zzamt(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzx(zzamu zzamuVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamuVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaij zzaijVar = this.zza;
        zzajj.zzb(zzaijVar.zza("/verifyPhoneNumber", this.zzh), zzamuVar, zzajhVar, new zzamv(), zzaijVar.zzb);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaji
    public final void zzy(zzamw zzamwVar, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzamwVar);
        Preconditions.checkNotNull(zzajhVar);
        zzaik zzaikVar = this.zzb;
        zzajj.zzb(zzaikVar.zza("/accounts/mfaEnrollment:withdraw", this.zzh), zzamwVar, zzajhVar, new zzamx(), zzaikVar.zzb);
    }
}
