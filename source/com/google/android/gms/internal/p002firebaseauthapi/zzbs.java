package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbs implements zzbt {
    private final List zza;
    private final Map zzb;

    @Nullable
    private final zzbs zzc;

    private zzbs(List list, Map map) throws GeneralSecurityException {
        this.zza = list;
        this.zzb = map;
        this.zzc = null;
    }

    private zzbs(List list, Map map, zzbs zzbsVar) {
        this.zza = list;
        this.zzb = map;
        this.zzc = zzbsVar;
    }

    static final zzbs zzf(zzabf zzabfVar, zzbb zzbbVar) throws GeneralSecurityException {
        zzq(zzabfVar);
        List<zzbq> listZzp = zzp(zzabfVar, zzbbVar);
        if (zzs(zzbbVar)) {
            HashSet hashSet = new HashSet();
            boolean zZzi = false;
            for (zzbq zzbqVar : listZzp) {
                if (hashSet.contains(Integer.valueOf(zzbqVar.zzb()))) {
                    throw new GeneralSecurityException("KeyID " + zzbqVar.zzb() + " is duplicated in the keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
                }
                hashSet.add(Integer.valueOf(zzbqVar.zzb()));
                zZzi |= zzbqVar.zzi();
            }
            if (!zZzi) {
                throw new GeneralSecurityException("Primary key id not found in keyset, and Tink is configured to reject such keysets with the flag validateKeysetsOnParsing.");
            }
        }
        return new zzbs(listZzp, new HashMap());
    }

    @Deprecated
    public static final zzbs zzg(zzbj zzbjVar) throws GeneralSecurityException {
        zzca zzcaVarZzb = zzbjVar.zzb();
        zzbb zzbbVarZza = zzcm.zza();
        zzbn zzbnVar = new zzbn();
        zzbnVar.zzb(zzbbVarZza);
        zzbl zzblVar = new zzbl(zzcaVarZzb, null);
        zzblVar.zzd();
        zzblVar.zzc();
        zzbnVar.zza(zzblVar);
        return zzbnVar.zzc();
    }

    static zzbs zzl(zzaz zzazVar, zzax zzaxVar, byte[] bArr, zzbb zzbbVar) throws GeneralSecurityException, IOException {
        zzzr zzzrVarZza = zzazVar.zza();
        if (zzzrVarZza == null || zzzrVarZza.zzd().zzd() == 0) {
            throw new GeneralSecurityException("empty keyset");
        }
        try {
            zzabf zzabfVarZzf = zzabf.zzf(zzaxVar.zza(zzzrVarZza.zzd().zzp(), bArr), zzaof.zza());
            zzq(zzabfVarZzf);
            return zzf(zzabfVarZzf, zzbbVar);
        } catch (zzape unused) {
            throw new GeneralSecurityException("invalid keyset, corrupted key material");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static zzbs zzm(final zzbs zzbsVar) {
        final zzru zzruVar = (zzru) zzbsVar.zzb(zzru.class);
        if (zzruVar == null) {
            return zzbsVar;
        }
        zzbp zzbpVar = new zzbp() { // from class: com.google.android.gms.internal.firebase-auth-api.zzbk
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbp
            public final void zza(zzbq zzbqVar) {
                zzsf.zzb().zza().zza(this.zza, zzruVar, "keyset_handle", "get_key");
            }
        };
        List<zzbq> list = zzbsVar.zza;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzbq zzbqVar : list) {
            arrayList.add(new zzbq(zzbqVar.zzb, zzbqVar.zzh, zzbqVar.zzd, zzbqVar.zze, zzbqVar.zzf, zzbpVar, null));
        }
        return new zzbs(arrayList, zzbsVar.zzb, zzbsVar);
    }

    private final zzbs zzn() {
        zzbs zzbsVar = this.zzc;
        return zzbsVar == null ? this : zzbsVar;
    }

    private static zzcf zzo(zzabd zzabdVar) throws GeneralSecurityException {
        return zzcf.zzc(zzabdVar.zzb().zze(), zzabdVar.zzb().zzd(), zztw.zzb(zzabdVar.zzb().zzh()), zztw.zzc(zzabdVar.zzh()), zzabdVar.zzh() == 5 ? null : Integer.valueOf(zzabdVar.zza()));
    }

    private static List zzp(zzabf zzabfVar, zzbb zzbbVar) throws GeneralSecurityException {
        zzbg zzrqVar;
        boolean z;
        ArrayList arrayList = new ArrayList(zzabfVar.zza());
        for (zzabd zzabdVar : zzabfVar.zzg()) {
            int iZza = zzabdVar.zza();
            try {
                zzcf zzcfVarZzo = zzo(zzabdVar);
                zzcg zzcgVar = (zzcg) zzbbVar.zzb(zzcg.class);
                if (zzcgVar == null) {
                    throw new GeneralSecurityException("Passed in configuration cannot be used to serialize into proto keyset format.");
                }
                zzrqVar = zzcgVar.zza(zzcfVarZzo, zzcn.zza());
                z = false;
            } catch (GeneralSecurityException e) {
                if (zzs(zzbbVar)) {
                    throw e;
                }
                zzrqVar = new zzrq(zzo(zzabdVar), zzcn.zza());
                z = true;
            }
            if (zzs(zzbbVar) && !zzt(zzabdVar.zzg())) {
                throw new GeneralSecurityException("Parsing of a single key failed (wrong status) and Tink is configured via validateKeysetsOnParsing to reject such keysets.");
            }
            arrayList.add(new zzbq(zzrqVar, zzabdVar.zzg(), iZza, iZza == zzabfVar.zzb(), z, zzbq.zza, null));
        }
        return Collections.unmodifiableList(arrayList);
    }

    private static void zzq(zzabf zzabfVar) throws GeneralSecurityException {
        if (zzabfVar == null || zzabfVar.zza() <= 0) {
            throw new GeneralSecurityException("empty keyset");
        }
    }

    private static void zzr(zzbg zzbgVar, int i) throws GeneralSecurityException {
        Integer numZzb = zzbgVar.zzb();
        if (numZzb != null && numZzb.intValue() != i) {
            throw new GeneralSecurityException("Wrong ID set for key with ID requirement");
        }
    }

    private static boolean zzs(zzbb zzbbVar) {
        return zzbbVar.zzb(zzuc.class) == null;
    }

    private static boolean zzt(int i) {
        int i2 = i - 2;
        return i2 == 1 || i2 == 2 || i2 == 3;
    }

    public final String toString() {
        return zzj().toString();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbt
    public final int zza() {
        return this.zza.size();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzbt
    @Nullable
    public final zzay zzb(Class cls) {
        return (zzay) this.zzb.get(cls);
    }

    public final zzbq zzc(int i) {
        if (i < 0 || i >= zza()) {
            throw new IndexOutOfBoundsException("Invalid index " + i + " for keyset of size " + zza());
        }
        List list = this.zza;
        zzbq zzbqVar = (zzbq) list.get(i);
        if (!zzt(zzbqVar.zzh)) {
            throw new IllegalStateException("Keyset-Entry at position " + i + " has wrong status");
        }
        if (!zzbqVar.zzf) {
            return (zzbq) list.get(i);
        }
        throw new IllegalStateException("Keyset-Entry at position " + i + " didn't parse correctly");
    }

    public final zzbq zzd() {
        for (zzbq zzbqVar : this.zza) {
            if (zzbqVar != null && zzbqVar.zzi()) {
                if (zzbqVar.zze() == zzbi.zza) {
                    return zzbqVar;
                }
                throw new IllegalStateException("Keyset has primary which isn't enabled");
            }
        }
        throw new IllegalStateException("Keyset has no valid primary");
    }

    public final zzbs zzh() throws GeneralSecurityException {
        zzbg zzbgVarZzc;
        List<zzbq> list = this.zza;
        ArrayList arrayList = new ArrayList(list.size());
        for (zzbq zzbqVar : list) {
            if (zzbqVar.zzd() instanceof zzcb) {
                zzbgVarZzc = ((zzcb) zzbqVar.zzd()).zzc();
            } else {
                if (!(zzbqVar.zzd() instanceof zzrq)) {
                    throw new GeneralSecurityException("Cannot get Public Key for key of type ".concat(String.valueOf(String.valueOf(zzbqVar.zzd().getClass()))));
                }
                zzbgVarZzc = ((zzrq) zzbqVar.zzd()).zzc();
            }
            zzbg zzbgVar = zzbgVarZzc;
            zzbq zzbqVar2 = new zzbq(zzbgVar, zzbqVar.zzh, zzbqVar.zzb(), zzbqVar.zzi(), false, zzbq.zza, null);
            zzr(zzbgVar, zzbqVar.zzb());
            arrayList.add(zzbqVar2);
        }
        return zzm(new zzbs(arrayList, this.zzb));
    }

    final zzabf zzi(zzbb zzbbVar) throws GeneralSecurityException {
        List<zzbq> list = this.zza;
        zzabb zzabbVarZzc = zzabf.zzc();
        for (zzbq zzbqVar : list) {
            zzbg zzbgVarZzd = zzbqVar.zzd();
            int i = zzbqVar.zzh;
            int iZzb = zzbqVar.zzb();
            zzcg zzcgVar = (zzcg) zzbbVar.zzb(zzcg.class);
            if (zzcgVar == null) {
                throw new GeneralSecurityException("Passed in configuration cannot be used to parse and serialize proto keysets.");
            }
            zzcf zzcfVarZzc = zzcgVar.zzc(zzbgVarZzd, zzcn.zza());
            zzr(zzbgVarZzd, iZzb);
            zzabc zzabcVarZzc = zzabd.zzc();
            zzaar zzaarVarZza = zzaat.zza();
            zzaarVarZza.zza(zzcfVarZzc.zzf());
            zzaarVarZza.zzb(zzcfVarZzc.zzd());
            zzaarVarZza.zzc(zztw.zzd(zzcfVarZzc.zza()));
            zzabcVarZzc.zza(zzaarVarZza);
            zzabcVarZzc.zzd(i);
            zzabcVarZzc.zzb(iZzb);
            zzabcVarZzc.zzc(zztw.zze(zzcfVarZzc.zzb()));
            zzabbVarZzc.zza((zzabd) zzabcVarZzc.zzh());
            if (zzbqVar.zzi()) {
                zzabbVarZzc.zzb(zzbqVar.zzb());
            }
        }
        return (zzabf) zzabbVarZzc.zzh();
    }

    @Deprecated
    final zzabk zzj() {
        try {
            return zzcp.zza(zzi(zzcm.zza()));
        } catch (GeneralSecurityException e) {
            throw new IllegalArgumentException("Cannot get keyset info: key cannot be serialized", e);
        }
    }

    public final Object zzk(zzbb zzbbVar, Class cls) throws GeneralSecurityException {
        for (int i = 0; i < zza(); i++) {
            List list = this.zza;
            zzbi zzbiVarZze = ((zzbq) list.get(i)).zze();
            zzbi zzbiVar = zzbi.zza;
            if (zzbiVarZze == zzbiVar) {
                for (int i2 = 0; i2 < zza(); i2++) {
                    if (((zzbq) list.get(i2)).zzf || !zzt(((zzbq) list.get(i2)).zzh)) {
                        zzbg zzbgVar = ((zzbq) list.get(i2)).zzb;
                        throw new GeneralSecurityException("Key parsing of key with index " + i2 + " and type_url " + (zzbgVar instanceof zzrq ? ((zzrq) zzbgVar).zzd(zzcn.zza()).zzf() : "(unknown)") + " failed, unable to get primitive");
                    }
                }
                zzbs zzbsVarZzn = zzn();
                int i3 = zzcp.zza;
                boolean z = false;
                for (int i4 = 0; i4 < zzbsVarZzn.zza(); i4++) {
                    zzbq zzbqVarZzc = zzbsVarZzn.zzc(i4);
                    if (zzbqVarZzc.zze() == zzbiVar && zzbqVarZzc.zzi()) {
                        if (z) {
                            throw new GeneralSecurityException("keyset contains multiple primary keys");
                        }
                        z = true;
                    }
                }
                return zzbbVar.zza(zzn(), cls);
            }
        }
        throw new GeneralSecurityException("keyset must contain at least one ENABLED key");
    }
}
