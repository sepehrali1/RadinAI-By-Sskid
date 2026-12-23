package com.google.android.gms.internal.p002firebaseauthapi;

import android.os.RemoteException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.PhoneAuthCredential;
import com.google.firebase.auth.internal.zzap;
import com.google.firebase.auth.internal.zzav;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaiz implements zzahy {
    final /* synthetic */ zzajc zza;

    zzaiz(zzajc zzajcVar) {
        Objects.requireNonNull(zzajcVar);
        this.zza = zzajcVar;
    }

    private final void zzt(zzaja zzajaVar) {
        this.zza.zzm.execute(new zzaiy(this, zzajaVar));
    }

    private final void zzu(Status status, AuthCredential authCredential, String str, String str2) {
        zzajc zzajcVar = this.zza;
        zzajc.zzj(zzajcVar, status);
        zzajcVar.zzr = authCredential;
        zzajcVar.zzs = str;
        zzajcVar.zzt = str2;
        zzav zzavVar = zzajcVar.zzj;
        if (zzavVar != null) {
            zzavVar.zzb(status);
        }
        zzajcVar.zzk(status);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zza(String str) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 8, sb.toString());
        zzajcVar.zzy = true;
        zzt(new zzaiw(this, str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzb(String str) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        int i = this.zza.zze;
        sb.append(i);
        Preconditions.checkState(i == 8, sb.toString());
        zzt(new zzaiu(this, str));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzc(zzakh zzakhVar) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 3, sb.toString());
        zzajcVar.zzp = zzakhVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzd() throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 5, sb.toString());
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zze(zzaed zzaedVar) {
        zzu(zzaedVar.zza(), zzaedVar.zzb(), zzaedVar.zzc(), zzaedVar.zzd());
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzf(zzaee zzaeeVar) {
        zzajc zzajcVar = this.zza;
        zzajcVar.zzu = zzaeeVar;
        zzajcVar.zzk(zzap.zza("REQUIRES_SECOND_FACTOR_AUTH"));
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzg(Status status, PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        int i = this.zza.zze;
        sb.append(i);
        Preconditions.checkState(i == 2, sb.toString());
        zzu(status, phoneAuthCredential, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzh(Status status) throws RemoteException {
        String statusMessage = status.getStatusMessage();
        if (statusMessage != null) {
            if (statusMessage.contains("MISSING_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17081);
            } else if (statusMessage.contains("MISSING_MFA_ENROLLMENT_ID")) {
                status = new Status(17082);
            } else if (statusMessage.contains("INVALID_MFA_PENDING_CREDENTIAL")) {
                status = new Status(17083);
            } else if (statusMessage.contains("MFA_ENROLLMENT_NOT_FOUND")) {
                status = new Status(17084);
            } else if (statusMessage.contains("ADMIN_ONLY_OPERATION")) {
                status = new Status(17085);
            } else if (statusMessage.contains("UNVERIFIED_EMAIL")) {
                status = new Status(17086);
            } else if (statusMessage.contains("SECOND_FACTOR_EXISTS")) {
                status = new Status(17087);
            } else if (statusMessage.contains("SECOND_FACTOR_LIMIT_EXCEEDED")) {
                status = new Status(17088);
            } else if (statusMessage.contains("UNSUPPORTED_FIRST_FACTOR")) {
                status = new Status(17089);
            } else if (statusMessage.contains("EMAIL_CHANGE_NEEDS_VERIFICATION")) {
                status = new Status(17090);
            }
        }
        zzajc zzajcVar = this.zza;
        if (zzajcVar.zze == 8) {
            zzajcVar.zzy = true;
            zzt(new zzaix(this, status));
        } else {
            zzajc.zzj(zzajcVar, status);
            zzajcVar.zzk(status);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzi(zzald zzaldVar) throws RemoteException {
        zzajc zzajcVar = this.zza;
        zzajcVar.zzw = zzaldVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzj(zzalg zzalgVar) throws RemoteException {
        zzajc zzajcVar = this.zza;
        zzajcVar.zzv = zzalgVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzk(zzalh zzalhVar, zzaky zzakyVar) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type: ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 2, sb.toString());
        zzajcVar.zzn = zzalhVar;
        zzajcVar.zzo = zzakyVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzl(zzalr zzalrVar) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 4, sb.toString());
        zzajcVar.zzq = zzalrVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzm(zzalu zzaluVar) throws RemoteException {
        zzajc.zzi(this.zza);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzn() throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 6, sb.toString());
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzo(String str) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 7, sb.toString());
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzp() throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 9, sb.toString());
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzq(zzamd zzamdVar) throws RemoteException {
        zzajc zzajcVar = this.zza;
        zzajcVar.zzx = zzamdVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzr(zzalh zzalhVar) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type: ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 1, sb.toString());
        zzajcVar.zzn = zzalhVar;
        zzajc.zzi(zzajcVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzahy
    public final void zzs(PhoneAuthCredential phoneAuthCredential) throws RemoteException {
        StringBuilder sb = new StringBuilder("Unexpected response type ");
        zzajc zzajcVar = this.zza;
        int i = zzajcVar.zze;
        sb.append(i);
        Preconditions.checkState(i == 8, sb.toString());
        zzajcVar.zzy = true;
        zzt(new zzaiv(this, phoneAuthCredential));
    }
}
