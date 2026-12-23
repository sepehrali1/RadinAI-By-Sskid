package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.EmailAuthCredential;
import com.google.firebase.auth.UserProfileChangeRequest;
import com.google.firebase.auth.internal.zzap;
import com.google.firebase.auth.zzd;
import io.ktor.http.auth.AuthScheme;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaga {
    private final zzaji zza;

    public zzaga(zzaji zzajiVar) {
        this.zza = (zzaji) Preconditions.checkNotNull(zzajiVar);
    }

    private final void zzQ(String str, zzajh zzajhVar) {
        Preconditions.checkNotNull(zzajhVar);
        Preconditions.checkNotEmpty(str);
        zzalh zzalhVarZzd = zzalh.zzd(str);
        if (zzalhVarZzd.zzj()) {
            zzajhVar.zzb(zzalhVarZzd);
        } else {
            this.zza.zzg(new zzakv(zzalhVarZzd.zzf()), new zzafz(this, zzajhVar));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzR(zzakj zzakjVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzakjVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzd(zzakjVar, new zzaei(this, zzahzVar));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzS(zzalh zzalhVar, String str, String str2, Boolean bool, zzd zzdVar, zzahz zzahzVar, zzajg zzajgVar) {
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(zzajgVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzh(new zzakw(zzalhVar.zze()), new zzael(this, zzajgVar, str2, str, bool, zzdVar, zzahzVar, zzalhVar));
    }

    private final void zzT(zzala zzalaVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzalaVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzi(zzalaVar, new zzafr(this, zzahzVar));
    }

    static /* bridge */ /* synthetic */ void zzd(zzaga zzagaVar, zzamp zzampVar, zzahz zzahzVar, zzajg zzajgVar) {
        if (!zzampVar.zzp()) {
            zzagaVar.zzS(new zzalh(zzampVar.zzj(), zzampVar.zzf(), Long.valueOf(zzampVar.zzb()), AuthScheme.Bearer), zzampVar.zzi(), zzampVar.zzh(), Boolean.valueOf(zzampVar.zzo()), zzampVar.zzc(), zzahzVar, zzajgVar);
            return;
        }
        zzahzVar.zze(new zzaed(zzampVar.zzn() ? new Status(FirebaseError.ERROR_ACCOUNT_EXISTS_WITH_DIFFERENT_CREDENTIAL) : zzap.zza(zzampVar.zze()), zzampVar.zzc(), zzampVar.zzd(), zzampVar.zzk()));
    }

    static /* bridge */ /* synthetic */ void zze(zzaga zzagaVar, zzahz zzahzVar, zzama zzamaVar, zzajg zzajgVar) {
        Preconditions.checkNotNull(zzahzVar);
        Preconditions.checkNotNull(zzamaVar);
        Preconditions.checkNotNull(zzajgVar);
        zzagaVar.zza.zzr(zzamaVar, new zzaeu(zzagaVar, zzahzVar, zzajgVar));
    }

    static /* bridge */ /* synthetic */ void zzf(zzaga zzagaVar, zzahz zzahzVar, zzalh zzalhVar, zzalx zzalxVar, zzajg zzajgVar) {
        Preconditions.checkNotNull(zzahzVar);
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(zzalxVar);
        Preconditions.checkNotNull(zzajgVar);
        zzagaVar.zza.zzh(new zzakw(zzalhVar.zze()), new zzaej(zzagaVar, zzajgVar, zzahzVar, zzalhVar, zzalxVar));
    }

    static /* bridge */ /* synthetic */ void zzg(zzaga zzagaVar, zzahz zzahzVar, zzalh zzalhVar, zzaky zzakyVar, zzalx zzalxVar, zzajg zzajgVar) {
        Preconditions.checkNotNull(zzahzVar);
        Preconditions.checkNotNull(zzalhVar);
        Preconditions.checkNotNull(zzakyVar);
        Preconditions.checkNotNull(zzalxVar);
        Preconditions.checkNotNull(zzajgVar);
        zzagaVar.zza.zzp(zzalxVar, new zzaek(zzagaVar, zzalxVar, zzakyVar, zzahzVar, zzalhVar, zzajgVar));
    }

    public final void zzA(zzala zzalaVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(zzalaVar.zzi());
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzi(zzalaVar, new zzaen(this, zzahzVar));
    }

    public final void zzB(zzalv zzalvVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(zzalvVar.zzd());
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzo(zzalvVar, new zzaer(this, zzahzVar));
    }

    public final void zzC(String str, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzq(str, new zzafq(this, zzahzVar));
    }

    public final void zzD(String str, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzr(new zzama(str), new zzafu(this, zzahzVar));
    }

    public final void zzE(zzamn zzamnVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzamnVar);
        Preconditions.checkNotNull(zzahzVar);
        zzamnVar.zzd(true);
        this.zza.zzu(zzamnVar, new zzafs(this, zzahzVar));
    }

    public final void zzF(zzamq zzamqVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzamqVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzv(zzamqVar, new zzafe(this, zzahzVar));
    }

    public final void zzG(String str, String str2, String str3, String str4, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzw(new zzams(str, str2, str3, str4), new zzaeg(this, zzahzVar));
    }

    public final void zzH(EmailAuthCredential emailAuthCredential, String str, zzahz zzahzVar) {
        Preconditions.checkNotNull(emailAuthCredential);
        Preconditions.checkNotNull(zzahzVar);
        if (emailAuthCredential.zzh()) {
            zzQ(emailAuthCredential.zzc(), new zzaeh(this, emailAuthCredential, str, zzahzVar));
        } else {
            zzR(new zzakj(emailAuthCredential, null, str), zzahzVar);
        }
    }

    public final void zzI(zzamu zzamuVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzamuVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzx(zzamuVar, new zzaes(this, zzahzVar));
    }

    public final void zzJ(zzamc zzamcVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzamcVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzs(zzamcVar, new zzaff(this, zzamcVar, zzahzVar));
    }

    public final void zzK(zzame zzameVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzameVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzt(zzameVar, new zzafj(this, zzahzVar));
    }

    public final void zzL(String str, String str2, String str3, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafd(this, str2, str3, zzahzVar));
    }

    public final void zzM(String str, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzaez(this, zzahzVar));
    }

    public final void zzN(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str2, new zzafb(this, str, zzahzVar));
    }

    public final void zzO(String str, UserProfileChangeRequest userProfileChangeRequest, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(userProfileChangeRequest);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafv(this, userProfileChangeRequest, zzahzVar));
    }

    public final void zzP(zzala zzalaVar, zzahz zzahzVar) {
        zzT(zzalaVar, zzahzVar);
    }

    public final void zzh(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        zzalx zzalxVar = new zzalx();
        zzalxVar.zzf(str);
        zzalxVar.zzi(str2);
        this.zza.zzp(zzalxVar, new zzafy(this, zzahzVar));
    }

    public final void zzi(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafw(this, str2, zzahzVar));
    }

    public final void zzj(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafx(this, str2, zzahzVar));
    }

    public final void zzk(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzm(new zzalq(str, null, str2), new zzaeo(this, zzahzVar));
    }

    public final void zzl(zzalq zzalqVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(zzalqVar.zzb());
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzm(zzalqVar, new zzaeq(this, zzahzVar));
    }

    public final void zzm(String str, String str2, String str3, String str4, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzr(new zzama(str, str2, null, str3, str4, null), new zzaef(this, zzahzVar));
    }

    public final void zzn(String str, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafp(this, zzahzVar));
    }

    public final void zzo(zzakl zzaklVar, String str, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzaklVar);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafh(this, zzaklVar, zzahzVar));
    }

    public final void zzp(zzakn zzaknVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzaknVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzf(zzaknVar, new zzafi(this, zzahzVar));
    }

    public final void zzq(String str, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzg(new zzakv(str), new zzaep(this, zzahzVar));
    }

    public final void zzr(zzalc zzalcVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzalcVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzj(zzalcVar, new zzafl(this, zzahzVar));
    }

    public final void zzs(String str, String str2, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzb(new zzakg(str, str2), new zzaem(this, zzahzVar));
    }

    public final void zzt(zzalf zzalfVar, zzahz zzahzVar) {
        Preconditions.checkNotNull(zzalfVar);
        Preconditions.checkNotNull(zzahzVar);
        this.zza.zzk(zzalfVar, new zzafk(this, zzahzVar));
    }

    public final void zzu(String str, String str2, String str3, String str4, String str5, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        Preconditions.checkNotEmpty(str3);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str3, new zzaet(this, str, str2, str4, str5, zzahzVar));
    }

    public final void zzv(String str, zzamn zzamnVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzamnVar);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzaey(this, zzamnVar, zzahzVar));
    }

    public final void zzw(String str, zzamu zzamuVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzamuVar);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzaew(this, zzamuVar, zzahzVar));
    }

    public final void zzx(String str, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(zzahzVar);
        zzQ(str, new zzafn(this, zzahzVar));
    }

    public final void zzy(zzalt zzaltVar, zzahz zzahzVar) {
        this.zza.zzn(zzaltVar, new zzaft(this, zzahzVar));
    }

    public final void zzz(zzala zzalaVar, zzahz zzahzVar) {
        Preconditions.checkNotEmpty(zzalaVar.zzj());
        Preconditions.checkNotNull(zzahzVar);
        zzT(zzalaVar, zzahzVar);
    }
}
