package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzby {
    public static void zza(zzbs zzbsVar, zzbv zzbvVar, zzax zzaxVar, byte[] bArr, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        zzabf zzabfVarZzi = zzbsVar.zzi(zzbbVar);
        byte[] bArrZzb = zzaxVar.zzb(zzabfVarZzi.zzq(), bArr);
        int length = bArrZzb.length;
        zzzp zzzpVarZza = zzzr.zza();
        zzzpVarZza.zza(zzanp.zzl(bArrZzb, 0, length));
        zzzpVarZza.zzb(zzcp.zza(zzabfVarZzi));
        zzbvVar.zzb((zzzr) zzzpVarZza.zzh());
    }

    public static void zzc(zzbs zzbsVar, zzbv zzbvVar, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        String str;
        zzabf zzabfVarZzi = zzbsVar.zzi(zzbbVar);
        for (zzabd zzabdVar : zzabfVarZzi.zzg()) {
            if (zzabdVar.zzb().zzh() == 2 || zzabdVar.zzb().zzh() == 3 || zzabdVar.zzb().zzh() == 4) {
                int iZzh = zzabdVar.zzb().zzh();
                if (iZzh == 2) {
                    str = "UNKNOWN_KEYMATERIAL";
                } else if (iZzh == 3) {
                    str = "SYMMETRIC";
                } else if (iZzh == 4) {
                    str = "ASYMMETRIC_PRIVATE";
                } else if (iZzh != 5) {
                    str = iZzh != 6 ? "UNRECOGNIZED" : "REMOTE";
                } else {
                    str = "ASYMMETRIC_PUBLIC";
                }
                throw new GeneralSecurityException(String.format("keyset contains key material of type %s for type url %s", str, zzabdVar.zzb().zze()));
            }
        }
        zzbvVar.zzc(zzabfVarZzi);
    }

    public static zzbs zzd(zzaz zzazVar, zzax zzaxVar, byte[] bArr, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        return zzbs.zzl(zzazVar, zzaxVar, bArr, zzbbVar);
    }

    public static zzbs zze(zzaz zzazVar, zzcn zzcnVar, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        return zzbs.zzf(zzazVar.zzb(), zzbbVar);
    }

    @Deprecated
    public static void zzb(zzbs zzbsVar, zzbv zzbvVar, zzcn zzcnVar) throws IOException {
        try {
            zzbvVar.zzc(zzbsVar.zzi(zzcm.zza()));
        } catch (GeneralSecurityException e) {
            throw new IOException("Cannot write keyset: key cannot be serialized", e);
        }
    }
}
