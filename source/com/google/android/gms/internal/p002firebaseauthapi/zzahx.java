package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.FirebaseAuthProvider;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.PhoneMultiFactorAssertion;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorAssertion;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzaa;
import com.google.firebase.auth.internal.zzae;
import com.google.firebase.auth.internal.zzag;
import com.google.firebase.auth.internal.zzan;
import com.google.firebase.auth.internal.zzau;
import com.google.firebase.auth.internal.zzbj;
import com.google.firebase.auth.internal.zzcg;
import com.google.firebase.auth.internal.zzk;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzahx extends zzajf {
    public zzahx(FirebaseApp firebaseApp, Executor executor, ScheduledExecutorService scheduledExecutorService) {
        this.zza = new zzaia(firebaseApp, scheduledExecutorService);
        this.zzb = executor;
    }

    static zzae zzT(FirebaseApp firebaseApp, zzaky zzakyVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(zzakyVar);
        ArrayList arrayList = new ArrayList();
        arrayList.add(new zzaa(zzakyVar, FirebaseAuthProvider.PROVIDER_ID));
        List listZzs = zzakyVar.zzs();
        if (listZzs != null && !listZzs.isEmpty()) {
            for (int i = 0; i < listZzs.size(); i++) {
                arrayList.add(new zzaa((zzaln) listZzs.get(i)));
            }
        }
        zzae zzaeVar = new zzae(firebaseApp, arrayList);
        zzaeVar.zzt(new zzag(zzakyVar.zzb(), zzakyVar.zza()));
        zzaeVar.zzs(zzakyVar.zzu());
        zzaeVar.zzr(zzakyVar.zze());
        zzaeVar.zzk(zzbj.zzb(zzakyVar.zzr()));
        zzaeVar.zzj(zzakyVar.zzd());
        return zzaeVar;
    }

    public final Task zzA(FirebaseApp firebaseApp, String str, ActionCodeSettings actionCodeSettings, String str2, String str3) {
        actionCodeSettings.zzg(6);
        zzahc zzahcVar = new zzahc(str, actionCodeSettings, str2, str3, "sendSignInLinkToEmail");
        zzahcVar.zzf(firebaseApp);
        return zzV(zzahcVar);
    }

    public final Task zzB(String str) {
        return zzV(new zzahd(str));
    }

    public final Task zzC(FirebaseApp firebaseApp, zzk zzkVar, String str) {
        zzahe zzaheVar = new zzahe(str);
        zzaheVar.zzf(firebaseApp);
        zzaheVar.zzd(zzkVar);
        return zzV(zzaheVar);
    }

    public final Task zzD(FirebaseApp firebaseApp, AuthCredential authCredential, String str, zzk zzkVar) {
        zzahf zzahfVar = new zzahf(authCredential, str);
        zzahfVar.zzf(firebaseApp);
        zzahfVar.zzd(zzkVar);
        return zzV(zzahfVar);
    }

    public final Task zzE(FirebaseApp firebaseApp, String str, String str2, zzk zzkVar) {
        zzahg zzahgVar = new zzahg(str, str2);
        zzahgVar.zzf(firebaseApp);
        zzahgVar.zzd(zzkVar);
        return zzV(zzahgVar);
    }

    public final Task zzF(FirebaseApp firebaseApp, String str, String str2, String str3, String str4, zzk zzkVar) {
        zzahh zzahhVar = new zzahh(str, str2, str3, str4);
        zzahhVar.zzf(firebaseApp);
        zzahhVar.zzd(zzkVar);
        return zzV(zzahhVar);
    }

    public final Task zzG(FirebaseApp firebaseApp, EmailAuthCredential emailAuthCredential, String str, zzk zzkVar) {
        zzahi zzahiVar = new zzahi(emailAuthCredential, str);
        zzahiVar.zzf(firebaseApp);
        zzahiVar.zzd(zzkVar);
        return zzV(zzahiVar);
    }

    public final Task zzH(FirebaseApp firebaseApp, PhoneAuthCredential phoneAuthCredential, String str, zzk zzkVar) {
        zzajp.zzc();
        zzahj zzahjVar = new zzahj(phoneAuthCredential, str);
        zzahjVar.zzf(firebaseApp);
        zzahjVar.zzd(zzkVar);
        return zzV(zzahjVar);
    }

    public final Task zzI(zzan zzanVar, String str, String str2, long j, boolean z, boolean z2, String str3, String str4, String str5, boolean z3, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Executor executor, Activity activity) {
        zzahk zzahkVar = new zzahk(zzanVar, str, str2, j, z, z2, str3, str4, str5, z3);
        zzahkVar.zzh(onVerificationStateChangedCallbacks, activity, executor, str);
        return zzV(zzahkVar);
    }

    public final Task zzJ(zzan zzanVar, String str) {
        return zzV(new zzahl(zzanVar, str));
    }

    public final Task zzK(zzan zzanVar, PhoneMultiFactorInfo phoneMultiFactorInfo, String str, long j, boolean z, boolean z2, String str2, String str3, String str4, boolean z3, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Executor executor, Activity activity) {
        zzahm zzahmVar = new zzahm(phoneMultiFactorInfo, Preconditions.checkNotEmpty(zzanVar.zze()), str, j, z, z2, str2, str3, str4, z3);
        zzahmVar.zzh(onVerificationStateChangedCallbacks, activity, executor, phoneMultiFactorInfo.getUid());
        return zzV(zzahmVar);
    }

    public final Task zzL(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, String str2, zzcg zzcgVar) {
        zzahn zzahnVar = new zzahn(firebaseUser.zzf(), str, str2);
        zzahnVar.zzf(firebaseApp);
        zzahnVar.zzg(firebaseUser);
        zzahnVar.zzd(zzcgVar);
        zzahnVar.zze(zzcgVar);
        return zzV(zzahnVar);
    }

    public final Task zzM(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, zzcg zzcgVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzcgVar);
        List listZzh = firebaseUser.zzh();
        if ((listZzh != null && !listZzh.contains(str)) || firebaseUser.isAnonymous()) {
            return Tasks.forException(zzaib.zza(new Status(FirebaseError.ERROR_NO_SUCH_PROVIDER, str)));
        }
        if (str.hashCode() == 1216985755 && str.equals("password")) {
            zzaho zzahoVar = new zzaho();
            zzahoVar.zzf(firebaseApp);
            zzahoVar.zzg(firebaseUser);
            zzahoVar.zzd(zzcgVar);
            zzahoVar.zze(zzcgVar);
            return zzV(zzahoVar);
        }
        zzahp zzahpVar = new zzahp(str);
        zzahpVar.zzf(firebaseApp);
        zzahpVar.zzg(firebaseUser);
        zzahpVar.zzd(zzcgVar);
        zzahpVar.zze(zzcgVar);
        return zzV(zzahpVar);
    }

    public final Task zzN(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, zzcg zzcgVar) {
        zzahq zzahqVar = new zzahq(str);
        zzahqVar.zzf(firebaseApp);
        zzahqVar.zzg(firebaseUser);
        zzahqVar.zzd(zzcgVar);
        zzahqVar.zze(zzcgVar);
        return zzV(zzahqVar);
    }

    public final Task zzO(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, zzcg zzcgVar) {
        zzahr zzahrVar = new zzahr(str);
        zzahrVar.zzf(firebaseApp);
        zzahrVar.zzg(firebaseUser);
        zzahrVar.zzd(zzcgVar);
        zzahrVar.zze(zzcgVar);
        return zzV(zzahrVar);
    }

    public final Task zzP(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, zzcg zzcgVar) {
        zzajp.zzc();
        zzahs zzahsVar = new zzahs(phoneAuthCredential);
        zzahsVar.zzf(firebaseApp);
        zzahsVar.zzg(firebaseUser);
        zzahsVar.zzd(zzcgVar);
        zzahsVar.zze(zzcgVar);
        return zzV(zzahsVar);
    }

    public final Task zzQ(FirebaseApp firebaseApp, FirebaseUser firebaseUser, UserProfileChangeRequest userProfileChangeRequest, zzcg zzcgVar) {
        zzaht zzahtVar = new zzaht(userProfileChangeRequest);
        zzahtVar.zzf(firebaseApp);
        zzahtVar.zzg(firebaseUser);
        zzahtVar.zzd(zzcgVar);
        zzahtVar.zze(zzcgVar);
        return zzV(zzahtVar);
    }

    public final Task zzR(String str, String str2, ActionCodeSettings actionCodeSettings) {
        actionCodeSettings.zzg(7);
        return zzV(new zzahu(str, str2, actionCodeSettings));
    }

    public final Task zzS(FirebaseApp firebaseApp, String str, String str2) {
        zzahv zzahvVar = new zzahv(str, str2);
        zzahvVar.zzf(firebaseApp);
        return zzV(zzahvVar);
    }

    public final void zzU(FirebaseApp firebaseApp, zzalv zzalvVar, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor) {
        zzahw zzahwVar = new zzahw(zzalvVar);
        zzahwVar.zzf(firebaseApp);
        zzahwVar.zzh(onVerificationStateChangedCallbacks, activity, executor, zzalvVar.zzd());
        zzV(zzahwVar);
    }

    public final Task zza(FirebaseApp firebaseApp, String str, String str2) {
        zzagc zzagcVar = new zzagc(str, str2);
        zzagcVar.zzf(firebaseApp);
        return zzV(zzagcVar);
    }

    public final Task zzb(FirebaseApp firebaseApp, String str, String str2) {
        zzagd zzagdVar = new zzagd(str, str2);
        zzagdVar.zzf(firebaseApp);
        return zzV(zzagdVar);
    }

    public final Task zzc(FirebaseApp firebaseApp, String str, String str2, String str3) {
        zzage zzageVar = new zzage(str, str2, str3);
        zzageVar.zzf(firebaseApp);
        return zzV(zzageVar);
    }

    public final Task zzd(FirebaseApp firebaseApp, String str, String str2, String str3, String str4, zzk zzkVar) {
        zzagf zzagfVar = new zzagf(str, str2, str3, str4);
        zzagfVar.zzf(firebaseApp);
        zzagfVar.zzd(zzkVar);
        return zzV(zzagfVar);
    }

    public final Task zze(FirebaseUser firebaseUser, zzau zzauVar) {
        zzagg zzaggVar = new zzagg();
        zzaggVar.zzg(firebaseUser);
        zzaggVar.zzd(zzauVar);
        zzaggVar.zze(zzauVar);
        return zzV(zzaggVar);
    }

    public final Task zzf(FirebaseApp firebaseApp, String str, String str2) {
        zzagh zzaghVar = new zzagh(str, str2);
        zzaghVar.zzf(firebaseApp);
        return zzV(zzaghVar);
    }

    public final Task zzg(FirebaseApp firebaseApp, PhoneMultiFactorAssertion phoneMultiFactorAssertion, FirebaseUser firebaseUser, String str, zzk zzkVar) {
        zzajp.zzc();
        zzagi zzagiVar = new zzagi(phoneMultiFactorAssertion, firebaseUser.zzf(), str, null);
        zzagiVar.zzf(firebaseApp);
        zzagiVar.zzd(zzkVar);
        return zzV(zzagiVar);
    }

    public final Task zzh(FirebaseApp firebaseApp, TotpMultiFactorAssertion totpMultiFactorAssertion, FirebaseUser firebaseUser, String str, String str2, zzk zzkVar) {
        zzagi zzagiVar = new zzagi(totpMultiFactorAssertion, firebaseUser.zzf(), str, str2);
        zzagiVar.zzf(firebaseApp);
        zzagiVar.zzd(zzkVar);
        return zzV(zzagiVar);
    }

    public final Task zzi(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneMultiFactorAssertion phoneMultiFactorAssertion, String str, zzk zzkVar) {
        zzajp.zzc();
        zzagj zzagjVar = new zzagj(phoneMultiFactorAssertion, str, null);
        zzagjVar.zzf(firebaseApp);
        zzagjVar.zzd(zzkVar);
        if (firebaseUser != null) {
            zzagjVar.zzg(firebaseUser);
        }
        return zzV(zzagjVar);
    }

    public final Task zzj(FirebaseApp firebaseApp, FirebaseUser firebaseUser, TotpMultiFactorAssertion totpMultiFactorAssertion, String str, String str2, zzk zzkVar) {
        zzagj zzagjVar = new zzagj(totpMultiFactorAssertion, str, str2);
        zzagjVar.zzf(firebaseApp);
        zzagjVar.zzd(zzkVar);
        if (firebaseUser != null) {
            zzagjVar.zzg(firebaseUser);
        }
        return zzV(zzagjVar);
    }

    public final Task zzk(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, zzcg zzcgVar) {
        zzagk zzagkVar = new zzagk(str);
        zzagkVar.zzf(firebaseApp);
        zzagkVar.zzg(firebaseUser);
        zzagkVar.zzd(zzcgVar);
        zzagkVar.zze(zzcgVar);
        return zzV(zzagkVar);
    }

    public final Task zzl() {
        return zzV(new zzagl());
    }

    public final Task zzm(String str, String str2) {
        return zzV(new zzagm(str, "RECAPTCHA_ENTERPRISE"));
    }

    public final Task zzn(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, String str, zzcg zzcgVar) {
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzcgVar);
        List listZzh = firebaseUser.zzh();
        if (listZzh != null && listZzh.contains(authCredential.getProvider())) {
            return Tasks.forException(zzaib.zza(new Status(FirebaseError.ERROR_PROVIDER_ALREADY_LINKED)));
        }
        if (authCredential instanceof EmailAuthCredential) {
            EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredential;
            if (emailAuthCredential.zzg()) {
                zzagq zzagqVar = new zzagq(emailAuthCredential);
                zzagqVar.zzf(firebaseApp);
                zzagqVar.zzg(firebaseUser);
                zzagqVar.zzd(zzcgVar);
                zzagqVar.zze(zzcgVar);
                return zzV(zzagqVar);
            }
            zzagn zzagnVar = new zzagn(emailAuthCredential, str);
            zzagnVar.zzf(firebaseApp);
            zzagnVar.zzg(firebaseUser);
            zzagnVar.zzd(zzcgVar);
            zzagnVar.zze(zzcgVar);
            return zzV(zzagnVar);
        }
        if (authCredential instanceof PhoneAuthCredential) {
            zzajp.zzc();
            zzagp zzagpVar = new zzagp((PhoneAuthCredential) authCredential);
            zzagpVar.zzf(firebaseApp);
            zzagpVar.zzg(firebaseUser);
            zzagpVar.zzd(zzcgVar);
            zzagpVar.zze(zzcgVar);
            return zzV(zzagpVar);
        }
        Preconditions.checkNotNull(firebaseApp);
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzcgVar);
        zzago zzagoVar = new zzago(authCredential);
        zzagoVar.zzf(firebaseApp);
        zzagoVar.zzg(firebaseUser);
        zzagoVar.zzd(zzcgVar);
        zzagoVar.zze(zzcgVar);
        return zzV(zzagoVar);
    }

    public final Task zzo(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, String str, zzcg zzcgVar) {
        zzagr zzagrVar = new zzagr(authCredential, str);
        zzagrVar.zzf(firebaseApp);
        zzagrVar.zzg(firebaseUser);
        zzagrVar.zzd(zzcgVar);
        zzagrVar.zze(zzcgVar);
        return zzV(zzagrVar);
    }

    public final Task zzp(FirebaseApp firebaseApp, FirebaseUser firebaseUser, AuthCredential authCredential, String str, zzcg zzcgVar) {
        zzags zzagsVar = new zzags(authCredential, str);
        zzagsVar.zzf(firebaseApp);
        zzagsVar.zzg(firebaseUser);
        zzagsVar.zzd(zzcgVar);
        zzagsVar.zze(zzcgVar);
        return zzV(zzagsVar);
    }

    public final Task zzq(FirebaseApp firebaseApp, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, String str, zzcg zzcgVar) {
        zzagt zzagtVar = new zzagt(emailAuthCredential, str);
        zzagtVar.zzf(firebaseApp);
        zzagtVar.zzg(firebaseUser);
        zzagtVar.zzd(zzcgVar);
        zzagtVar.zze(zzcgVar);
        return zzV(zzagtVar);
    }

    public final Task zzr(FirebaseApp firebaseApp, FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, String str, zzcg zzcgVar) {
        zzagu zzaguVar = new zzagu(emailAuthCredential, str);
        zzaguVar.zzf(firebaseApp);
        zzaguVar.zzg(firebaseUser);
        zzaguVar.zzd(zzcgVar);
        zzaguVar.zze(zzcgVar);
        return zzV(zzaguVar);
    }

    public final Task zzs(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, String str2, String str3, String str4, zzcg zzcgVar) {
        zzagv zzagvVar = new zzagv(str, str2, str3, str4);
        zzagvVar.zzf(firebaseApp);
        zzagvVar.zzg(firebaseUser);
        zzagvVar.zzd(zzcgVar);
        zzagvVar.zze(zzcgVar);
        return zzV(zzagvVar);
    }

    public final Task zzt(FirebaseApp firebaseApp, FirebaseUser firebaseUser, String str, String str2, String str3, String str4, zzcg zzcgVar) {
        zzagw zzagwVar = new zzagw(str, str2, str3, str4);
        zzagwVar.zzf(firebaseApp);
        zzagwVar.zzg(firebaseUser);
        zzagwVar.zzd(zzcgVar);
        zzagwVar.zze(zzcgVar);
        return zzV(zzagwVar);
    }

    public final Task zzu(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, zzcg zzcgVar) {
        zzajp.zzc();
        zzagx zzagxVar = new zzagx(phoneAuthCredential, str);
        zzagxVar.zzf(firebaseApp);
        zzagxVar.zzg(firebaseUser);
        zzagxVar.zzd(zzcgVar);
        zzagxVar.zze(zzcgVar);
        return zzV(zzagxVar);
    }

    public final Task zzv(FirebaseApp firebaseApp, FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential, String str, zzcg zzcgVar) {
        zzajp.zzc();
        zzagy zzagyVar = new zzagy(phoneAuthCredential, str);
        zzagyVar.zzf(firebaseApp);
        zzagyVar.zzg(firebaseUser);
        zzagyVar.zzd(zzcgVar);
        zzagyVar.zze(zzcgVar);
        return zzV(zzagyVar);
    }

    public final Task zzw(FirebaseApp firebaseApp, FirebaseUser firebaseUser, zzcg zzcgVar) {
        zzagz zzagzVar = new zzagz();
        zzagzVar.zzf(firebaseApp);
        zzagzVar.zzg(firebaseUser);
        zzagzVar.zzd(zzcgVar);
        zzagzVar.zze(zzcgVar);
        return zzV(zzagzVar);
    }

    public final Task zzx(String str, String str2, String str3, String str4) {
        return zzV(new zzaha(str, str2, "apple.com", str4));
    }

    public final Task zzy(FirebaseApp firebaseApp, ActionCodeSettings actionCodeSettings, String str) {
        zzahb zzahbVar = new zzahb(str, actionCodeSettings);
        zzahbVar.zzf(firebaseApp);
        return zzV(zzahbVar);
    }

    public final Task zzz(FirebaseApp firebaseApp, String str, ActionCodeSettings actionCodeSettings, String str2, String str3) {
        actionCodeSettings.zzg(1);
        zzahc zzahcVar = new zzahc(str, actionCodeSettings, str2, str3, "sendPasswordResetEmail");
        zzahcVar.zzf(firebaseApp);
        return zzV(zzahcVar);
    }
}
