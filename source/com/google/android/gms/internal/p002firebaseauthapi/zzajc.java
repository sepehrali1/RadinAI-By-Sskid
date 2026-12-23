package com.google.android.gms.internal.p002firebaseauthapi;

import android.app.Activity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.auth.PhoneAuthProvider;
import com.google.firebase.auth.internal.zzav;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzajc implements zzaje {
    protected final int zze;
    protected FirebaseApp zzg;
    protected FirebaseUser zzh;
    protected Object zzi;
    protected zzav zzj;
    protected zzais zzk;
    protected Executor zzm;
    protected zzalh zzn;
    protected zzaky zzo;
    protected zzakh zzp;
    protected zzalr zzq;
    protected AuthCredential zzr;
    protected String zzs;
    protected String zzt;
    protected zzaee zzu;
    protected zzalg zzv;
    protected zzald zzw;
    protected zzamd zzx;
    boolean zzy;
    protected final zzaiz zzf = new zzaiz(this);
    protected final List zzl = new ArrayList();

    public zzajc(int i) {
        this.zze = i;
    }

    static /* bridge */ /* synthetic */ void zzi(zzajc zzajcVar) {
        zzajcVar.zzb();
        Preconditions.checkState(zzajcVar.zzy, "no success or failure set on method implementation");
    }

    static /* bridge */ /* synthetic */ void zzj(zzajc zzajcVar, Status status) {
        zzav zzavVar = zzajcVar.zzj;
        if (zzavVar != null) {
            zzavVar.zzb(status);
        }
    }

    public abstract void zzb();

    public final zzajc zzd(Object obj) {
        this.zzi = Preconditions.checkNotNull(obj, "external callback cannot be null");
        return this;
    }

    public final zzajc zze(zzav zzavVar) {
        this.zzj = (zzav) Preconditions.checkNotNull(zzavVar, "external failure callback cannot be null");
        return this;
    }

    public final zzajc zzf(FirebaseApp firebaseApp) {
        this.zzg = (FirebaseApp) Preconditions.checkNotNull(firebaseApp, "firebaseApp cannot be null");
        return this;
    }

    public final zzajc zzg(FirebaseUser firebaseUser) {
        this.zzh = (FirebaseUser) Preconditions.checkNotNull(firebaseUser, "firebaseUser cannot be null");
        return this;
    }

    public final zzajc zzh(PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, Activity activity, Executor executor, String str) {
        List list = this.zzl;
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZza = zzajp.zza(str, onVerificationStateChangedCallbacks, this);
        synchronized (list) {
            list.add((PhoneAuthProvider.OnVerificationStateChangedCallbacks) Preconditions.checkNotNull(onVerificationStateChangedCallbacksZza));
        }
        if (activity != null) {
            zzait.zza(activity, this.zzl);
        }
        this.zzm = (Executor) Preconditions.checkNotNull(executor);
        return this;
    }

    public final void zzk(Status status) {
        this.zzy = true;
        this.zzk.zza(null, status);
    }

    public final void zzl(Object obj) {
        this.zzy = true;
        this.zzk.zza(obj, null);
    }
}
