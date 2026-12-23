package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.ByteBuffer;
import java.security.GeneralSecurityException;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzgt extends zzej {
    private final zzgv zza;
    private final zzadz zzb;

    @Nullable
    private final Integer zzc;

    private zzgt(zzgv zzgvVar, zzadz zzadzVar, @Nullable Integer num) {
        this.zza = zzgvVar;
        this.zzb = zzadzVar;
        this.zzc = num;
    }

    public static zzgt zzd(zzgv zzgvVar, @Nullable Integer num) throws GeneralSecurityException {
        zzadz zzadzVarZzb;
        if (zzgvVar.zzb() == zzgu.zza) {
            if (num == null) {
                throw new GeneralSecurityException("For given Variant TINK the value of idRequirement must be non-null");
            }
            zzadzVarZzb = zzadz.zzb(ByteBuffer.allocate(5).put((byte) 1).putInt(num.intValue()).array());
        } else {
            if (zzgvVar.zzb() != zzgu.zzb) {
                throw new GeneralSecurityException("Unknown Variant: ".concat(zzgvVar.zzb().toString()));
            }
            if (num != null) {
                throw new GeneralSecurityException("For given Variant NO_PREFIX the value of idRequirement must be null");
            }
            zzadzVarZzb = zzadz.zzb(new byte[0]);
        }
        return new zzgt(zzgvVar, zzadzVarZzb, num);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej, com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final /* synthetic */ zzca zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbg
    public final Integer zzb() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzej
    public final zzadz zzc() {
        return this.zzb;
    }

    public final zzgv zze() {
        return this.zza;
    }
}
