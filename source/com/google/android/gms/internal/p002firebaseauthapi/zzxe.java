package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzxe extends zzaot implements zzapr {
    private static final zzxe zza;
    private int zzd;
    private zzxk zze;
    private zzzy zzf;

    static {
        zzxe zzxeVar = new zzxe();
        zza = zzxeVar;
        zzaot.zzL(zzxe.class, zzxeVar);
    }

    private zzxe() {
    }

    public static zzxc zza() {
        return (zzxc) zza.zzt();
    }

    public static zzxe zzc(zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        return (zzxe) zzaot.zzz(zza, zzanpVar, zzaofVar);
    }

    static /* synthetic */ void zzf(zzxe zzxeVar, zzxk zzxkVar) {
        Objects.requireNonNull(zzxkVar);
        zzxeVar.zze = zzxkVar;
        zzxeVar.zzd |= 1;
    }

    static /* synthetic */ void zzg(zzxe zzxeVar, zzzy zzzyVar) {
        Objects.requireNonNull(zzzyVar);
        zzxeVar.zzf = zzzyVar;
        zzxeVar.zzd |= 2;
    }

    public final zzxk zzd() {
        zzxk zzxkVar = this.zze;
        return zzxkVar == null ? zzxk.zzd() : zzxkVar;
    }

    public final zzzy zze() {
        zzzy zzzyVar = this.zzf;
        return zzzyVar == null ? zzzy.zze() : zzzyVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzxe();
        }
        zzxd zzxdVar = null;
        if (i2 == 4) {
            return new zzxc(zzxdVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
