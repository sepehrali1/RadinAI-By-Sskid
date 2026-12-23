package com.google.android.gms.internal.p002firebaseauthapi;

import java.nio.charset.Charset;
import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzbn {
    private final List zza = new ArrayList();
    private zzbb zzb;
    private final Map zzc;
    private boolean zzd;

    public zzbn() {
        this.zzb = zzkr.zzb.zza() ? null : zze();
        this.zzc = new HashMap();
        this.zzd = false;
    }

    private static zzbb zze() {
        try {
            return zzcm.zza();
        } catch (GeneralSecurityException e) {
            throw new IllegalStateException(e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void zzf() {
        Iterator it = this.zza.iterator();
        while (it.hasNext()) {
            ((zzbl) it.next()).zza = false;
        }
    }

    public final zzbn zza(zzbl zzblVar) {
        if (zzblVar.zzf != null) {
            throw new IllegalStateException("Entry has already been added to a KeysetHandle.Builder");
        }
        if (zzblVar.zza) {
            zzf();
        }
        zzblVar.zzf = this;
        this.zza.add(zzblVar);
        return this;
    }

    public final zzbn zzb(zzbb zzbbVar) {
        this.zzb = zzbbVar;
        return this;
    }

    public final zzbs zzc() throws GeneralSecurityException {
        int i;
        if (this.zzd) {
            throw new GeneralSecurityException("KeysetHandle.Builder#build must only be called once");
        }
        this.zzd = true;
        List<zzbl> list = this.zza;
        ArrayList arrayList = new ArrayList(list.size());
        int i2 = 0;
        while (i2 < list.size() - 1) {
            int i3 = i2 + 1;
            if (((zzbl) list.get(i2)).zze == zzbm.zza && ((zzbl) list.get(i3)).zze != zzbm.zza) {
                throw new GeneralSecurityException("Entries with 'withRandomId()' may only be followed by other entries with 'withRandomId()'.");
            }
            i2 = i3;
        }
        HashSet hashSet = new HashSet();
        Integer num = null;
        for (zzbl zzblVar : list) {
            zzbi unused = zzblVar.zzb;
            if (zzblVar.zze == null) {
                throw new GeneralSecurityException("No ID was set (with withFixedId or withRandomId)");
            }
            int i4 = 3;
            if (zzblVar.zze == zzbm.zza) {
                int i5 = 0;
                while (true) {
                    if (i5 != 0 && !hashSet.contains(Integer.valueOf(i5))) {
                        break;
                    }
                    Charset charset = zzuf.zza;
                    i5 = 0;
                    while (i5 == 0) {
                        byte[] bArrZzb = zzty.zzb(4);
                        i5 = (bArrZzb[3] & 255) | ((bArrZzb[0] & 255) << 24) | ((bArrZzb[1] & 255) << 16) | ((bArrZzb[2] & 255) << 8);
                    }
                }
                i = i5;
            } else {
                zzbm unused2 = zzblVar.zze;
                i = 0;
            }
            Integer numValueOf = Integer.valueOf(i);
            if (hashSet.contains(numValueOf)) {
                throw new GeneralSecurityException("Id " + i + " is used twice in the keyset");
            }
            hashSet.add(numValueOf);
            zzbl.zza(zzblVar);
            if (this.zzb == null) {
                throw new GeneralSecurityException("Cannot build keyset: a target Configuration is required to generate a key from Parameters. Use Builder#setConfiguration.");
            }
            zzbg zzbgVarZza = zzsa.zzb().zza(zzblVar.zzd, true != zzblVar.zzd.zza() ? null : numValueOf);
            zzbi zzbiVar = zzblVar.zzb;
            zzbi zzbiVar2 = zzbi.zza;
            if (!zzbiVar2.equals(zzbiVar)) {
                if (zzbi.zzb.equals(zzbiVar)) {
                    i4 = 4;
                } else {
                    if (!zzbi.zzc.equals(zzbiVar)) {
                        throw new IllegalStateException("Unknown key status");
                    }
                    i4 = 5;
                }
            }
            zzbq zzbqVar = new zzbq(zzbgVarZza, i4, i, zzblVar.zza, false, zzbq.zza, null);
            if (zzblVar.zza) {
                if (num != null) {
                    throw new GeneralSecurityException("Two primaries were set");
                }
                if (zzblVar.zzb != zzbiVar2) {
                    throw new GeneralSecurityException("Primary key is not enabled");
                }
                num = numValueOf;
            }
            arrayList.add(zzbqVar);
        }
        if (num != null) {
            return zzbs.zzm(new zzbs(arrayList, this.zzc));
        }
        throw new GeneralSecurityException("No primary was set");
    }
}
