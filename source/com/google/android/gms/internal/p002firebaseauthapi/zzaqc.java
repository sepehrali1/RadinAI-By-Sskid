package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaqc {
    public static final /* synthetic */ int zza = 0;
    private static final zzaqo zzb = new zzaqq();

    public static void zzA(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzE(i, list, z);
    }

    public static void zzB(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzJ(i, list, z);
    }

    public static void zzC(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzL(i, list, z);
    }

    static boolean zzD(Object obj, Object obj2) {
        if (obj != obj2) {
            return obj != null && obj.equals(obj2);
        }
        return true;
    }

    @Deprecated
    static int zza(int i, zzapq zzapqVar, zzaqb zzaqbVar) {
        int iNumberOfLeadingZeros = (352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6;
        return iNumberOfLeadingZeros + iNumberOfLeadingZeros + ((zzana) zzapqVar).zzn(zzaqbVar);
    }

    static int zzb(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaou)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzaou zzaouVar = (zzaou) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzaouVar.zze(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzc(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6) + 4);
    }

    static int zzd(int i, List list, boolean z) {
        int size = list.size();
        if (size == 0) {
            return 0;
        }
        return size * (((352 - (Integer.numberOfLeadingZeros(i << 3) * 9)) >>> 6) + 8);
    }

    static int zze(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaou)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzaou zzaouVar = (zzaou) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzaouVar.zze(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzf(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapj)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzapj zzapjVar = (zzapj) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzapjVar.zze(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzg(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaou)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                int iIntValue = ((Integer) list.get(i)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue >> 31) ^ (iIntValue + iIntValue)) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzaou zzaouVar = (zzaou) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            int iZze = zzaouVar.zze(i);
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros((iZze >> 31) ^ (iZze + iZze)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzh(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapj)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                long jLongValue = ((Long) list.get(i)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue >> 63) ^ (jLongValue + jLongValue)) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzapj zzapjVar = (zzapj) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            long jZze = zzapjVar.zze(i);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jZze >> 63) ^ (jZze + jZze)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzi(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzaou)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i)).intValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzaou zzaouVar = (zzaou) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(zzaouVar.zze(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    static int zzj(List list) {
        int size = list.size();
        int i = 0;
        if (size == 0) {
            return 0;
        }
        if (!(list instanceof zzapj)) {
            int iNumberOfLeadingZeros = 0;
            while (i < size) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i)).longValue()) * 9)) >>> 6;
                i++;
            }
            return iNumberOfLeadingZeros;
        }
        zzapj zzapjVar = (zzapj) list;
        int iNumberOfLeadingZeros2 = 0;
        while (i < size) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzapjVar.zze(i)) * 9)) >>> 6;
            i++;
        }
        return iNumberOfLeadingZeros2;
    }

    public static zzaqo zzk() {
        return zzb;
    }

    static Object zzl(Object obj, int i, List list, zzaow zzaowVar, Object obj2, zzaqo zzaqoVar) {
        if (zzaowVar == null) {
            return obj2;
        }
        if (!(list instanceof RandomAccess)) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                int iIntValue = ((Integer) it.next()).intValue();
                if (!zzaowVar.zza()) {
                    obj2 = zzm(obj, i, iIntValue, obj2, zzaqoVar);
                    it.remove();
                }
            }
            return obj2;
        }
        int size = list.size();
        int i2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            int iIntValue2 = ((Integer) list.get(i3)).intValue();
            if (zzaowVar.zza()) {
                if (i3 != i2) {
                    list.set(i2, Integer.valueOf(iIntValue2));
                }
                i2++;
            } else {
                obj2 = zzm(obj, i, iIntValue2, obj2, zzaqoVar);
            }
        }
        if (i2 != size) {
            list.subList(i2, size).clear();
        }
        return obj2;
    }

    static Object zzm(Object obj, int i, int i2, Object obj2, zzaqo zzaqoVar) {
        if (obj2 == null) {
            obj2 = zzaqq.zzj(obj);
        }
        zzaqq.zzi((zzaqp) obj2, i, i2);
        return obj2;
    }

    static void zzn(zzaog zzaogVar, Object obj, Object obj2) {
        if (((zzaoq) obj2).zza.zza.isEmpty()) {
            return;
        }
        throw null;
    }

    static void zzo(zzaqo zzaqoVar, Object obj, Object obj2) {
        zzaot zzaotVar = (zzaot) obj;
        zzaqp zzaqpVarZze = zzaotVar.zzc;
        zzaqp zzaqpVar = ((zzaot) obj2).zzc;
        if (!zzaqp.zzc().equals(zzaqpVar)) {
            if (zzaqp.zzc().equals(zzaqpVarZze)) {
                zzaqpVarZze = zzaqp.zze(zzaqpVarZze, zzaqpVar);
            } else {
                zzaqpVarZze.zzd(zzaqpVar);
            }
        }
        zzaotVar.zzc = zzaqpVarZze;
    }

    public static void zzp(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzc(i, list, z);
    }

    public static void zzq(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzg(i, list, z);
    }

    public static void zzr(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzj(i, list, z);
    }

    public static void zzs(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzl(i, list, z);
    }

    public static void zzt(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzn(i, list, z);
    }

    public static void zzu(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzp(i, list, z);
    }

    public static void zzv(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzs(i, list, z);
    }

    public static void zzw(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzu(i, list, z);
    }

    public static void zzx(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzy(i, list, z);
    }

    public static void zzy(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzA(i, list, z);
    }

    public static void zzz(int i, List list, zzaob zzaobVar, boolean z) throws IOException {
        if (list == null || list.isEmpty()) {
            return;
        }
        zzaobVar.zzC(i, list, z);
    }
}
