package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzapu implements zzaqb {
    private final zzapq zza;
    private final zzaqo zzb;
    private final boolean zzc;
    private final zzaog zzd;

    private zzapu(zzaqo zzaqoVar, zzaog zzaogVar, zzapq zzapqVar) {
        this.zzb = zzaqoVar;
        this.zzc = zzapqVar instanceof zzaoq;
        this.zzd = zzaogVar;
        this.zza = zzapqVar;
    }

    static zzapu zzc(zzaqo zzaqoVar, zzaog zzaogVar, zzapq zzapqVar) {
        return new zzapu(zzaqoVar, zzaogVar, zzapqVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final int zza(Object obj) {
        int iZza;
        int iZzb = ((zzaot) obj).zzc.zzb();
        if (!this.zzc) {
            return iZzb;
        }
        zzaqh zzaqhVar = ((zzaoq) obj).zza.zza;
        int size = zzaqhVar.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Map.Entry entryZzc = zzaqhVar.zzc(i2);
            zzaqd zzaqdVar = (zzaqd) entryZzc;
            zzaoj zzaojVarZza = zzaqdVar.zza();
            Object value = entryZzc.getValue();
            if (zzaojVarZza.zzc() != zzarc.MESSAGE || zzaojVarZza.zze() || zzaojVarZza.zzd()) {
                iZza = zzaok.zza(zzaojVarZza, value);
            } else if (value instanceof zzapc) {
                iZza = ((zzapc) value).zza(zzaqdVar.zza().zza());
            } else {
                int iZza2 = zzaqdVar.zza().zza();
                int iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(8) * 9;
                int iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(16) * 9;
                int iNumberOfLeadingZeros3 = Integer.numberOfLeadingZeros(iZza2) * 9;
                int iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(24) * 9;
                int iZzs = ((zzapq) value).zzs();
                int i3 = (352 - iNumberOfLeadingZeros) >>> 6;
                iZza = i3 + i3 + ((352 - iNumberOfLeadingZeros2) >>> 6) + ((352 - iNumberOfLeadingZeros3) >>> 6) + ((352 - iNumberOfLeadingZeros4) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(iZzs) * 9)) >>> 6) + iZzs;
            }
            i += iZza;
        }
        return iZzb + i;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final int zzb(Object obj) {
        int iHashCode = ((zzaot) obj).zzc.hashCode();
        return this.zzc ? (iHashCode * 53) + ((zzaoq) obj).zza.zza.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final Object zze() {
        zzapq zzapqVar = this.zza;
        return zzapqVar instanceof zzaot ? ((zzaot) zzapqVar).zzy() : zzapqVar.zzF().zzj();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzf(Object obj) {
        ((zzaot) obj).zzc.zzh();
        ((zzaoq) obj).zza.zzd();
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzg(Object obj, Object obj2) {
        zzaqc.zzo(this.zzb, obj, obj2);
        if (this.zzc) {
            zzaqc.zzn(this.zzd, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzh(Object obj, zzanu zzanuVar, zzaof zzaofVar) throws IOException {
        zzaqq.zzj(obj);
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzane zzaneVar) throws IOException {
        zzaot zzaotVar = (zzaot) obj;
        if (zzaotVar.zzc == zzaqp.zzc()) {
            zzaotVar.zzc = zzaqp.zzf();
        }
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzj(Object obj, zzaob zzaobVar) throws IOException {
        Iterator itZzc = ((zzaoq) obj).zza.zzc();
        while (itZzc.hasNext()) {
            Map.Entry entry = (Map.Entry) itZzc.next();
            zzaoj zzaojVar = (zzaoj) entry.getKey();
            if (zzaojVar.zzc() != zzarc.MESSAGE || zzaojVar.zze() || zzaojVar.zzd()) {
                throw new IllegalStateException("Found invalid MessageSet item.");
            }
            if (entry instanceof zzaoz) {
                zzaobVar.zzw(zzaojVar.zza(), ((zzaoz) entry).zza().zzb());
            } else {
                zzaobVar.zzw(zzaojVar.zza(), entry.getValue());
            }
        }
        ((zzaot) obj).zzc.zzk(zzaobVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final boolean zzk(Object obj, Object obj2) {
        if (!((zzaot) obj).zzc.equals(((zzaot) obj2).zzc)) {
            return false;
        }
        if (this.zzc) {
            return ((zzaoq) obj).zza.equals(((zzaoq) obj2).zza);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final boolean zzl(Object obj) {
        return ((zzaoq) obj).zza.zze();
    }
}
