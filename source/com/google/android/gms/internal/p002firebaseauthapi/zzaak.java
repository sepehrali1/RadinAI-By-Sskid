package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaak extends zzaot implements zzapr {
    private static final zzaak zza;
    private int zzd;
    private int zze;
    private int zzf;

    static {
        zzaak zzaakVar = new zzaak();
        zza = zzaakVar;
        zzaot.zzL(zzaak.class, zzaakVar);
    }

    private zzaak() {
    }

    public static zzaai zzd() {
        return (zzaai) zza.zzt();
    }

    public static zzaak zzf() {
        return zza;
    }

    public final zzaac zza() {
        zzaac zzaacVar;
        int i = this.zzf;
        if (i == 0) {
            zzaacVar = zzaac.AEAD_UNKNOWN;
        } else if (i == 1) {
            zzaacVar = zzaac.AES_128_GCM;
        } else if (i != 2) {
            zzaacVar = i != 3 ? null : zzaac.CHACHA20_POLY1305;
        } else {
            zzaacVar = zzaac.AES_256_GCM;
        }
        return zzaacVar == null ? zzaac.UNRECOGNIZED : zzaacVar;
    }

    public final zzaad zzb() {
        zzaad zzaadVar;
        int i = this.zze;
        if (i == 0) {
            zzaadVar = zzaad.KDF_UNKNOWN;
        } else if (i == 1) {
            zzaadVar = zzaad.HKDF_SHA256;
        } else if (i != 2) {
            zzaadVar = i != 3 ? null : zzaad.HKDF_SHA512;
        } else {
            zzaadVar = zzaad.HKDF_SHA384;
        }
        return zzaadVar == null ? zzaad.UNRECOGNIZED : zzaadVar;
    }

    public final zzaae zzc() {
        zzaae zzaaeVar;
        switch (this.zzd) {
            case 0:
                zzaaeVar = zzaae.KEM_UNKNOWN;
                break;
            case 1:
                zzaaeVar = zzaae.DHKEM_X25519_HKDF_SHA256;
                break;
            case 2:
                zzaaeVar = zzaae.DHKEM_P256_HKDF_SHA256;
                break;
            case 3:
                zzaaeVar = zzaae.DHKEM_P384_HKDF_SHA384;
                break;
            case 4:
                zzaaeVar = zzaae.DHKEM_P521_HKDF_SHA512;
                break;
            case 5:
                zzaaeVar = zzaae.X_WING;
                break;
            case 6:
                zzaaeVar = zzaae.ML_KEM768;
                break;
            case 7:
                zzaaeVar = zzaae.ML_KEM1024;
                break;
            default:
                zzaaeVar = null;
                break;
        }
        return zzaaeVar == null ? zzaae.UNRECOGNIZED : zzaaeVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaot
    protected final Object zzi(int i, Object obj, Object obj2) {
        int i2 = i - 1;
        if (i2 == 2) {
            return zzI(zza, "\u0000\u0003\u0000\u0000\u0001\u0003\u0003\u0000\u0000\u0000\u0001\f\u0002\f\u0003\f", new Object[]{"zzd", "zze", "zzf"});
        }
        if (i2 == 3) {
            return new zzaak();
        }
        zzaaj zzaajVar = null;
        if (i2 == 4) {
            return new zzaai(zzaajVar);
        }
        if (i2 != 5) {
            return null;
        }
        return zza;
    }
}
