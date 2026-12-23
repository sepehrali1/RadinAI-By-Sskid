package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzaoo;
import com.google.android.gms.internal.p002firebaseauthapi.zzaot;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public class zzaoo<MessageT extends zzaot<MessageT, BuilderT>, BuilderT extends zzaoo<MessageT, BuilderT>> extends zzamz<MessageT, BuilderT> {
    protected zzaot zza;
    private final zzaot zzb;

    protected zzaoo(MessageT messaget) {
        this.zzb = messaget;
        if (messaget.zzP()) {
            throw new IllegalArgumentException("Default instance must be immutable.");
        }
        this.zza = messaget.zzy();
    }

    private static void zza(zzaot zzaotVar, zzaot zzaotVar2) {
        zzapy.zza().zzb(zzaotVar.getClass()).zzg(zzaotVar, zzaotVar2);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapr
    public final boolean zzQ() {
        return zzaot.zzd(this.zza, false);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapr
    public final /* bridge */ /* synthetic */ zzapq zzR() {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzamz
    /* JADX INFO: renamed from: zzf, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public final zzaoo zze() {
        zzaoo zzaooVarZzF = this.zzb.zzF();
        zzaooVarZzF.zza = zzj();
        return zzaooVarZzF;
    }

    public final zzaoo zzg(zzaot zzaotVar) {
        if (zzaotVar != null && !this.zzb.getClass().isInstance(zzaotVar)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        if (this.zzb.equals(zzaotVar)) {
            return this;
        }
        zzl();
        zza(this.zza, zzaotVar);
        return this;
    }

    public final MessageT zzh() {
        MessageT messaget = (MessageT) zzj();
        if (messaget.zzQ()) {
            return messaget;
        }
        throw new zzaqn(messaget);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapp
    /* JADX INFO: renamed from: zzi, reason: merged with bridge method [inline-methods] */
    public MessageT zzj() {
        boolean zZzP = this.zza.zzP();
        MessageT messaget = (MessageT) this.zza;
        if (!zZzP) {
            return messaget;
        }
        messaget.zzJ();
        return (MessageT) this.zza;
    }

    protected final void zzl() {
        if (this.zza.zzP()) {
            return;
        }
        zzm();
    }

    protected void zzm() {
        zzaot zzaotVarZzy = this.zzb.zzy();
        zza(zzaotVarZzy, this.zza);
        this.zza = zzaotVarZzy;
    }
}
