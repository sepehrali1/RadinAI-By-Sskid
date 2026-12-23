package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.logging.Logger;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.MultiFactorAssertion;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.PhoneMultiFactorAssertion;
import com.google.firebase.auth.PhoneMultiFactorInfo;
import com.google.firebase.auth.TotpMultiFactorAssertion;
import com.google.firebase.auth.TotpSecret;
import com.google.firebase.auth.UserProfileChangeRequest;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaia {
    private static final Logger zza = new Logger("FirebaseAuth", "FirebaseAuthFallback:");
    private final zzaga zzb;
    private final zzajv zzc;

    zzaia(FirebaseApp firebaseApp, ScheduledExecutorService scheduledExecutorService) {
        Preconditions.checkNotNull(firebaseApp);
        Context applicationContext = firebaseApp.getApplicationContext();
        Preconditions.checkNotNull(applicationContext);
        this.zzb = new zzaga(new zzaip(firebaseApp, zzaio.zza(), null, null, null, null));
        this.zzc = new zzajv(applicationContext, scheduledExecutorService);
    }

    private static boolean zzK(long j, boolean z) {
        if (j > 0 && z) {
            return true;
        }
        zza.w("App hash will not be appended to the request.", new Object[0]);
        return false;
    }

    public final void zzA(zzakj zzakjVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzahyVar);
        Preconditions.checkNotNull(zzakjVar.zzb());
        this.zzb.zzH(zzakjVar.zzb(), zzakjVar.zzc(), new zzahz(zzahyVar, zza));
    }

    public final void zzB(PhoneAuthCredential phoneAuthCredential, String str, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzahyVar);
        Preconditions.checkNotNull(phoneAuthCredential);
        zzamu zzamuVarZza = zzajl.zza(phoneAuthCredential);
        zzamuVarZza.zze(str);
        this.zzb.zzI(zzamuVarZza, new zzahz(zzahyVar, zza));
    }

    public final void zzC(String str, String str2, String str3, long j, boolean z, boolean z2, String str4, String str5, String str6, boolean z3, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str, "idToken should not be empty.");
        Preconditions.checkNotNull(zzahyVar);
        zzahz zzahzVar = new zzahz(zzahyVar, zza);
        zzajv zzajvVar = this.zzc;
        if (zzajvVar.zzl(str2)) {
            if (!z) {
                zzajvVar.zzi(zzahzVar, str2);
                return;
            }
            zzajvVar.zzj(str2);
        }
        zzamg zzamgVarZzb = zzamg.zzb(str, str2, str3, str4, str5, str6, null);
        if (zzK(j, z3)) {
            zzamgVarZzb.zzd(new zzaka(zzajvVar.zzc()));
        }
        zzajvVar.zzk(str2, zzahzVar, j, z3);
        this.zzb.zzJ(zzamgVarZzb, new zzajs(zzajvVar, zzahzVar, str2));
    }

    public final void zzD(PhoneMultiFactorInfo phoneMultiFactorInfo, String str, String str2, long j, boolean z, boolean z2, String str3, String str4, String str5, boolean z3, zzahy zzahyVar) {
        Preconditions.checkNotNull(phoneMultiFactorInfo);
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        String phoneNumber = phoneMultiFactorInfo.getPhoneNumber();
        zzahz zzahzVar = new zzahz(zzahyVar, zza);
        zzajv zzajvVar = this.zzc;
        if (zzajvVar.zzl(phoneNumber)) {
            if (!z) {
                zzajvVar.zzi(zzahzVar, phoneNumber);
                return;
            }
            zzajvVar.zzj(phoneNumber);
        }
        zzame zzameVarZzb = zzame.zzb(str, phoneMultiFactorInfo.getUid(), phoneMultiFactorInfo.getPhoneNumber(), str2, str3, str4, str5);
        if (zzK(j, z3)) {
            zzameVarZzb.zzd(new zzaka(zzajvVar.zzc()));
        }
        zzajvVar.zzk(phoneNumber, zzahzVar, j, z3);
        this.zzb.zzK(zzameVarZzb, new zzajs(zzajvVar, zzahzVar, phoneNumber));
    }

    public final void zzE(zzami zzamiVar, zzahy zzahyVar) {
        this.zzb.zzJ(zzamiVar, new zzahz((zzahy) Preconditions.checkNotNull(zzahyVar), zza));
    }

    public final void zzF(String str, String str2, String str3, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str, "cachedTokenState should not be empty.");
        Preconditions.checkNotEmpty(str2, "uid should not be empty.");
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzL(str, str2, str3, new zzahz(zzahyVar, zza));
    }

    public final void zzG(String str, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzM(str, new zzahz(zzahyVar, zza));
    }

    public final void zzH(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzN(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zzI(String str, UserProfileChangeRequest userProfileChangeRequest, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(userProfileChangeRequest);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzO(str, userProfileChangeRequest, new zzahz(zzahyVar, zza));
    }

    public final void zzJ(zzala zzalaVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalaVar);
        this.zzb.zzP(zzalaVar, new zzahz(zzahyVar, zza));
    }

    public final void zza(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzh(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zzb(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzi(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zzc(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzj(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zzd(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzk(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zze(zzalq zzalqVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalqVar);
        Preconditions.checkNotEmpty(zzalqVar.zzb());
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzl(zzalqVar, new zzahz(zzahyVar, zza));
    }

    public final void zzf(String str, String str2, String str3, String str4, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzm(str, str2, str3, str4, new zzahz(zzahyVar, zza));
    }

    public final void zzg(String str, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzn(str, new zzahz(zzahyVar, zza));
    }

    public final void zzh(MultiFactorAssertion multiFactorAssertion, String str, String str2, String str3, zzahy zzahyVar) {
        zzakl zzaklVarZzc;
        Preconditions.checkNotNull(multiFactorAssertion);
        Preconditions.checkNotEmpty(str, "cachedTokenState should not be empty.");
        Preconditions.checkNotNull(zzahyVar);
        if (multiFactorAssertion instanceof PhoneMultiFactorAssertion) {
            PhoneAuthCredential phoneAuthCredentialZza = ((PhoneMultiFactorAssertion) multiFactorAssertion).zza();
            zzaklVarZzc = zzakp.zzc(str, (String) Preconditions.checkNotNull(phoneAuthCredentialZza.zzg()), (String) Preconditions.checkNotNull(phoneAuthCredentialZza.getSmsCode()), str2, str3);
        } else {
            if (!(multiFactorAssertion instanceof TotpMultiFactorAssertion)) {
                throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
            }
            TotpMultiFactorAssertion totpMultiFactorAssertion = (TotpMultiFactorAssertion) multiFactorAssertion;
            zzaklVarZzc = zzakr.zzc(str, Preconditions.checkNotEmpty(str2), Preconditions.checkNotEmpty(((TotpSecret) Preconditions.checkNotNull(totpMultiFactorAssertion.zza())).getSessionInfo()), Preconditions.checkNotEmpty(totpMultiFactorAssertion.zzc()), str3);
        }
        this.zzb.zzo(zzaklVarZzc, str, new zzahz(zzahyVar, zza));
    }

    public final void zzi(String str, MultiFactorAssertion multiFactorAssertion, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(multiFactorAssertion);
        Preconditions.checkNotNull(zzahyVar);
        if (multiFactorAssertion instanceof PhoneMultiFactorAssertion) {
            PhoneAuthCredential phoneAuthCredentialZza = ((PhoneMultiFactorAssertion) multiFactorAssertion).zza();
            this.zzb.zzp(zzakq.zzb(str, (String) Preconditions.checkNotNull(phoneAuthCredentialZza.zzg()), (String) Preconditions.checkNotNull(phoneAuthCredentialZza.getSmsCode()), str2), new zzahz(zzahyVar, zza));
        } else {
            if (!(multiFactorAssertion instanceof TotpMultiFactorAssertion)) {
                throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
            }
            TotpMultiFactorAssertion totpMultiFactorAssertion = (TotpMultiFactorAssertion) multiFactorAssertion;
            this.zzb.zzp(zzaks.zzb(str, Preconditions.checkNotEmpty(totpMultiFactorAssertion.zzc()), str2, Preconditions.checkNotEmpty(totpMultiFactorAssertion.zzb())), new zzahz(zzahyVar, zza));
        }
    }

    public final void zzj(String str, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzq(str, new zzahz(zzahyVar, zza));
    }

    public final void zzk(zzalc zzalcVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalcVar);
        this.zzb.zzr(zzalcVar, new zzahz(zzahyVar, zza));
    }

    public final void zzl(String str, String str2, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        this.zzb.zzs(str, str2, new zzahz(zzahyVar, zza));
    }

    public final void zzm(zzalf zzalfVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalfVar);
        this.zzb.zzt(zzalfVar, new zzahz(zzahyVar, zza));
    }

    public final void zzn(String str, String str2, String str3, String str4, String str5, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzu(str, str2, str3, str4, str5, new zzahz(zzahyVar, zza));
    }

    public final void zzo(String str, zzamn zzamnVar, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzamnVar);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzv(str, zzamnVar, new zzahz(zzahyVar, zza));
    }

    public final void zzp(zzall zzallVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzahyVar);
        Preconditions.checkNotNull(zzallVar);
        this.zzb.zzw(Preconditions.checkNotEmpty(zzallVar.zzb()), zzallVar.zza(), new zzahz(zzahyVar, zza));
    }

    public final void zzq(String str, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzx(str, new zzahz(zzahyVar, zza));
    }

    public final void zzr(zzalt zzaltVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzaltVar);
        this.zzb.zzy(zzaltVar, new zzahz(zzahyVar, zza));
    }

    public final void zzs(zzala zzalaVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalaVar);
        Preconditions.checkNotEmpty(zzalaVar.zzj());
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzz(zzalaVar, new zzahz(zzahyVar, zza));
    }

    public final void zzt(zzala zzalaVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalaVar);
        Preconditions.checkNotEmpty(zzalaVar.zzi());
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzA(zzalaVar, new zzahz(zzahyVar, zza));
    }

    public final void zzu(zzalv zzalvVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzahyVar);
        Preconditions.checkNotNull(zzalvVar);
        String strZzd = zzalvVar.zzd();
        zzahz zzahzVar = new zzahz(zzahyVar, zza);
        zzajv zzajvVar = this.zzc;
        if (zzajvVar.zzl(strZzd)) {
            if (!zzalvVar.zzf()) {
                zzajvVar.zzi(zzahzVar, strZzd);
                return;
            }
            zzajvVar.zzj(strZzd);
        }
        long jZzb = zzalvVar.zzb();
        boolean zZzg = zzalvVar.zzg();
        if (zzK(jZzb, zZzg)) {
            zzalvVar.zze(new zzaka(zzajvVar.zzc()));
        }
        zzajvVar.zzk(strZzd, zzahzVar, jZzb, zZzg);
        this.zzb.zzB(zzalvVar, new zzajs(zzajvVar, zzahzVar, strZzd));
    }

    public final void zzv(zzalz zzalzVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzalzVar);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzC(zzalzVar.zza(), new zzahz(zzahyVar, zza));
    }

    public final void zzw(String str, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzD(str, new zzahz(zzahyVar, zza));
    }

    public final void zzx(zzamn zzamnVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzamnVar);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzE(zzamnVar, new zzahz(zzahyVar, zza));
    }

    public final void zzy(zzamq zzamqVar, zzahy zzahyVar) {
        Preconditions.checkNotNull(zzamqVar);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzF(zzamqVar, new zzahz(zzahyVar, zza));
    }

    public final void zzz(String str, String str2, String str3, String str4, zzahy zzahyVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahyVar);
        Preconditions.checkNotNull(zzahyVar);
        this.zzb.zzG(str, str2, str3, str4, new zzahz(zzahyVar, zza));
    }
}
