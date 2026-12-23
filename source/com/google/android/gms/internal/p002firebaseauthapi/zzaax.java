package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaax extends zzaot implements zzapr {
    private static final zzaax zza;
    private String zzd = "";
    private zzanp zze = zzanp.zza;
    private int zzf;

    static {
        zzaax zzaaxVar = new zzaax();
        zza = zzaaxVar;
        zzaot.zzL(zzaax.class, zzaaxVar);
    }

    private zzaax() {
    }

    public static zzaav zza() {
        return (zzaav) zza.zzt();
    }

    public static zzaav zzb(zzaax zzaaxVar) {
        zzaoo zzaooVarZzt = zza.zzt();
        zzaooVarZzt.zzg(zzaaxVar);
        return (zzaav) zzaooVarZzt;
    }

    public static zzaax zzd() {
        return zza;
    }

    public static zzaax zze(byte[] bArr, zzaof zzaofVar) throws zzape {
        return (zzaax) zzaot.zzB(zza, bArr, zzaofVar);
    }

    static /* synthetic */ void zzh(zzaax zzaaxVar, String str) {
        Objects.requireNonNull(str);
        zzaaxVar.zzd = str;
    }

    static /* synthetic */ void zzj(zzaax zzaaxVar, zzanp zzanpVar) {
        Objects.requireNonNull(zzanpVar);
        zzaaxVar.zze = zzanpVar;
    }

    public final zzanp zzf() {
        return this.zze;
    }

    public final String zzg() {
        return this.zzd;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001Ȉ\u0002\n\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzaax();
        }
        zzaaw zzaawVar = null;
        if (i2 == 4) {
            return new zzaav(zzaawVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }

    public final int zzk() {
        int iZza = zzabx.zza(this.zzf);
        if (iZza == 0) {
            return 1;
        }
        return iZza;
    }
}
