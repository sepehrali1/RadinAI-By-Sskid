package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.Collections;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzmf extends zzoa {
    public static final /* synthetic */ int zza = 0;
    private static final Set zzb = (Set) zzue.zza(new zzud() { // from class: com.google.android.gms.internal.firebase-auth-api.zzly
        @Override // com.google.android.gms.internal.p002firebaseauthapi.zzud
        public final Object zza() throws GeneralSecurityException {
            int i = zzmf.zza;
            HashSet hashSet = new HashSet();
            zzfr zzfrVarZzc = zzfu.zzc();
            zzfrVarZzc.zza(12);
            zzfrVarZzc.zzb(16);
            zzfrVarZzc.zzc(16);
            zzfs zzfsVar = zzfs.zzc;
            zzfrVarZzc.zzd(zzfsVar);
            hashSet.add(zzfrVarZzc.zze());
            zzfr zzfrVarZzc2 = zzfu.zzc();
            zzfrVarZzc2.zza(12);
            zzfrVarZzc2.zzb(32);
            zzfrVarZzc2.zzc(16);
            zzfrVarZzc2.zzd(zzfsVar);
            hashSet.add(zzfrVarZzc2.zze());
            zzev zzevVarZzf = zzez.zzf();
            zzevVarZzf.zza(16);
            zzevVarZzf.zzc(32);
            zzevVarZzf.zze(16);
            zzevVarZzf.zzd(16);
            zzew zzewVar = zzew.zzc;
            zzevVarZzf.zzb(zzewVar);
            zzex zzexVar = zzex.zzc;
            zzevVarZzf.zzf(zzexVar);
            hashSet.add(zzevVarZzf.zzg());
            zzev zzevVarZzf2 = zzez.zzf();
            zzevVarZzf2.zza(32);
            zzevVarZzf2.zzc(32);
            zzevVarZzf2.zze(32);
            zzevVarZzf2.zzd(16);
            zzevVarZzf2.zzb(zzewVar);
            zzevVarZzf2.zzf(zzexVar);
            hashSet.add(zzevVarZzf2.zzg());
            hashSet.add(zzii.zzc());
            zzlc zzlcVarZzc = zzlf.zzc();
            zzlcVarZzc.zza(64);
            zzlcVarZzc.zzb(zzld.zzc);
            hashSet.add(zzlcVarZzc.zzc());
            return Collections.unmodifiableSet(hashSet);
        }
    });
    private final zzma zzc;
    private final zzmb zzd;

    @Nullable
    private final zzmc zze;
    private final zzmd zzf;
    private final zzca zzg;

    @Nullable
    private final zzadz zzh;

    /* synthetic */ zzmf(zzma zzmaVar, zzmb zzmbVar, zzmc zzmcVar, zzca zzcaVar, zzmd zzmdVar, zzadz zzadzVar, zzme zzmeVar) {
        this.zzc = zzmaVar;
        this.zzd = zzmbVar;
        this.zze = zzmcVar;
        this.zzg = zzcaVar;
        this.zzf = zzmdVar;
        this.zzh = zzadzVar;
    }

    public static zzlz zzc() {
        return new zzlz(null);
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof zzmf)) {
            return false;
        }
        zzmf zzmfVar = (zzmf) obj;
        return Objects.equals(zzmfVar.zzc, this.zzc) && Objects.equals(zzmfVar.zzd, this.zzd) && Objects.equals(zzmfVar.zze, this.zze) && Objects.equals(zzmfVar.zzg, this.zzg) && Objects.equals(zzmfVar.zzf, this.zzf) && Objects.equals(zzmfVar.zzh, this.zzh);
    }

    public final int hashCode() {
        return Objects.hash(zzmf.class, this.zzc, this.zzd, this.zze, this.zzg, this.zzf, this.zzh);
    }

    public final String toString() {
        return String.format("EciesParameters(curveType=%s, hashType=%s, pointFormat=%s, demParameters=%s, variant=%s, salt=%s)", this.zzc, this.zzd, this.zze, this.zzg, this.zzf, this.zzh);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzca
    public final boolean zza() {
        return this.zzf != zzmd.zzc;
    }

    public final zzca zzb() {
        return this.zzg;
    }

    public final zzma zzd() {
        return this.zzc;
    }

    public final zzmb zze() {
        return this.zzd;
    }

    @Nullable
    public final zzmc zzf() {
        return this.zze;
    }

    public final zzmd zzg() {
        return this.zzf;
    }

    @Nullable
    public final zzadz zzh() {
        return this.zzh;
    }
}
