package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;
import java.util.Objects;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzabf extends zzaot implements zzapr {
    private static final zzabf zza;
    private int zzd;
    private zzaox zze = zzD();

    static {
        zzabf zzabfVar = new zzabf();
        zza = zzabfVar;
        zzaot.zzL(zzabf.class, zzabfVar);
    }

    private zzabf() {
    }

    public static zzabb zzc() {
        return (zzabb) zza.zzt();
    }

    public static zzabf zze(InputStream inputStream, zzaof zzaofVar) throws IOException {
        return (zzabf) zzaot.zzA(zza, inputStream, zzaofVar);
    }

    public static zzabf zzf(byte[] bArr, zzaof zzaofVar) throws zzape {
        return (zzabf) zzaot.zzB(zza, bArr, zzaofVar);
    }

    static /* synthetic */ void zzh(zzabf zzabfVar, zzabd zzabdVar) {
        Objects.requireNonNull(zzabdVar);
        zzaox zzaoxVar = zzabfVar.zze;
        if (!zzaoxVar.zzc()) {
            zzabfVar.zze = zzaot.zzE(zzaoxVar);
        }
        zzabfVar.zze.add(zzabdVar);
    }

    public final int zza() {
        return this.zze.size();
    }

    public final int zzb() {
        return this.zzd;
    }

    public final List zzg() {
        return this.zze;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0001\u0000\u0001\u000b\u0002\u001b", new Object[]{"zzd", "zze", zzabd.class});
        }
        if (i2 == 3) {
            return new zzabf();
        }
        zzabe zzabeVar = null;
        if (i2 == 4) {
            return new zzabb(zzabeVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
