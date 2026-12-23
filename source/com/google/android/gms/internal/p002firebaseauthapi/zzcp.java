package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.charset.Charset;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzcp {
    public static final /* synthetic */ int zza = 0;

    static {
        Charset.forName("UTF-8");
    }

    public static zzabk zza(zzabf zzabfVar) {
        zzabg zzabgVarZza = zzabk.zza();
        zzabgVarZza.zzb(zzabfVar.zzb());
        for (zzabd zzabdVar : zzabfVar.zzg()) {
            zzabh zzabhVarZza = zzabi.zza();
            zzabhVarZza.zzb(zzabdVar.zzb().zze());
            zzabhVarZza.zzd(zzabdVar.zzg());
            zzabhVarZza.zzc(zzabdVar.zzh());
            zzabhVarZza.zza(zzabdVar.zza());
            zzabgVarZza.zza((zzabi) zzabhVarZza.zzh());
        }
        return (zzabk) zzabgVarZza.zzh();
    }
}
