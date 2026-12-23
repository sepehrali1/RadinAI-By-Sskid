package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaob {
    private final zzaoa zza;

    private zzaob(zzaoa zzaoaVar) {
        this.zza = zzaoaVar;
        zzaoaVar.zza = this;
    }

    public static zzaob zza(zzaoa zzaoaVar) {
        Object obj = zzaoaVar.zza;
        return obj != null ? (zzaob) obj : new zzaob(zzaoaVar);
    }

    public final void zzB(int i, int i2) throws IOException {
        zzaoa zzaoaVar = this.zza;
        zzaoaVar.zzs(i, (i2 >> 31) ^ (i2 + i2));
    }

    public final void zzD(int i, long j) throws IOException {
        zzaoa zzaoaVar = this.zza;
        zzaoaVar.zzu(i, (j >> 63) ^ (j + j));
    }

    @Deprecated
    public final void zzF(int i) throws IOException {
        this.zza.zzr(i, 3);
    }

    public final void zzG(int i, String str) throws IOException {
        this.zza.zzp(i, str);
    }

    public final void zzI(int i, int i2) throws IOException {
        this.zza.zzs(i, i2);
    }

    public final void zzK(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    public final void zzb(int i, boolean z) throws IOException {
        this.zza.zzf(i, z);
    }

    public final void zzd(int i, zzanp zzanpVar) throws IOException {
        this.zza.zzg(i, zzanpVar);
    }

    public final void zze(int i, List list) throws IOException {
        for (int i2 = 0; i2 < list.size(); i2++) {
            this.zza.zzg(i, (zzanp) list.get(i2));
        }
    }

    public final void zzf(int i, double d) throws IOException {
        this.zza.zzj(i, Double.doubleToRawLongBits(d));
    }

    @Deprecated
    public final void zzh(int i) throws IOException {
        this.zza.zzr(i, 4);
    }

    public final void zzi(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    public final void zzk(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    public final void zzm(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    public final void zzo(int i, float f) throws IOException {
        this.zza.zzh(i, Float.floatToRawIntBits(f));
    }

    public final void zzq(int i, Object obj, zzaqb zzaqbVar) throws IOException {
        zzaoa zzaoaVar = this.zza;
        zzaoaVar.zzr(i, 3);
        zzaqbVar.zzj((zzana) obj, this);
        zzaoaVar.zzr(i, 4);
    }

    public final void zzr(int i, int i2) throws IOException {
        this.zza.zzl(i, i2);
    }

    public final void zzt(int i, long j) throws IOException {
        this.zza.zzu(i, j);
    }

    public final void zzv(int i, Object obj, zzaqb zzaqbVar) throws IOException {
        zzaoa zzaoaVar = this.zza;
        zzana zzanaVar = (zzana) obj;
        zzaoaVar.zzr(i, 2);
        zzaoaVar.zzt(zzanaVar.zzn(zzaqbVar));
        zzaqbVar.zzj(zzanaVar, this);
    }

    public final void zzw(int i, Object obj) throws IOException {
        boolean z = obj instanceof zzanp;
        zzaoa zzaoaVar = this.zza;
        if (z) {
            zzaoaVar.zzo(i, (zzanp) obj);
        } else {
            zzaoaVar.zzn(i, (zzapq) obj);
        }
    }

    public final void zzx(int i, int i2) throws IOException {
        this.zza.zzh(i, i2);
    }

    public final void zzz(int i, long j) throws IOException {
        this.zza.zzj(i, j);
    }

    public final void zzH(int i, List list) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapg)) {
            while (i2 < list.size()) {
                this.zza.zzp(i, (String) list.get(i2));
                i2++;
            }
            return;
        }
        zzapg zzapgVar = (zzapg) list;
        while (i2 < list.size()) {
            Object objZzb = zzapgVar.zzb();
            boolean z = objZzb instanceof String;
            zzaoa zzaoaVar = this.zza;
            if (z) {
                zzaoaVar.zzp(i, (String) objZzb);
            } else {
                zzaoaVar.zzg(i, (zzanp) objZzb);
            }
            i2++;
        }
    }

    public final void zzl(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                this.zza.zzh(i, zzaouVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzaouVar.size(); i6++) {
            zzaouVar.zze(i6);
            i5 += 4;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzaouVar.size()) {
            zzaoaVar2.zzi(zzaouVar.zze(i2));
            i2++;
        }
    }

    public final void zzn(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzapj zzapjVar = (zzapj) list;
        if (!z) {
            while (i2 < zzapjVar.size()) {
                this.zza.zzj(i, zzapjVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzapjVar.size(); i6++) {
            zzapjVar.zze(i6);
            i5 += 8;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzapjVar.size()) {
            zzaoaVar2.zzk(zzapjVar.zze(i2));
            i2++;
        }
    }

    public final void zzJ(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzs(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzaoaVar.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzaoaVar.zzt(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                this.zza.zzs(i, zzaouVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzaouVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros(zzaouVar.zze(i4)) * 9)) >>> 6;
        }
        zzaoaVar2.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzaouVar.size()) {
            zzaoaVar2.zzt(zzaouVar.zze(i2));
            i2++;
        }
    }

    public final void zzL(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            zzaoaVar.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzaoaVar.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzapj zzapjVar = (zzapj) list;
        if (!z) {
            while (i2 < zzapjVar.size()) {
                this.zza.zzu(i, zzapjVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzapjVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzapjVar.zze(i4)) * 9)) >>> 6;
        }
        zzaoaVar2.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzapjVar.size()) {
            zzaoaVar2.zzv(zzapjVar.zze(i2));
            i2++;
        }
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    public final void zzc(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzang)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzf(i, ((Boolean) list.get(i2)).booleanValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Boolean) list.get(i4)).booleanValue();
                i3++;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzd(((Boolean) list.get(i2)).booleanValue() ? (byte) 1 : (byte) 0);
                i2++;
            }
            return;
        }
        zzang zzangVar = (zzang) list;
        if (!z) {
            while (i2 < zzangVar.size()) {
                this.zza.zzf(i, zzangVar.zzf(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzangVar.size(); i6++) {
            zzangVar.zzf(i6);
            i5++;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzangVar.size()) {
            zzaoaVar2.zzd(zzangVar.zzf(i2) ? (byte) 1 : (byte) 0);
            i2++;
        }
    }

    public final void zzs(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzaoaVar.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzaoaVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                this.zza.zzl(i, zzaouVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzaouVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzaouVar.zze(i4)) * 9)) >>> 6;
        }
        zzaoaVar2.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzaouVar.size()) {
            zzaoaVar2.zzm(zzaouVar.zze(i2));
            i2++;
        }
    }

    public final void zzA(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Long) list.get(i4)).longValue();
                i3 += 8;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzk(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzapj zzapjVar = (zzapj) list;
        if (!z) {
            while (i2 < zzapjVar.size()) {
                this.zza.zzj(i, zzapjVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzapjVar.size(); i6++) {
            zzapjVar.zze(i6);
            i5 += 8;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzapjVar.size()) {
            zzaoaVar2.zzk(zzapjVar.zze(i2));
            i2++;
        }
    }

    public final void zzg(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaoc)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzj(i, Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Double) list.get(i4)).doubleValue();
                i3 += 8;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzk(Double.doubleToRawLongBits(((Double) list.get(i2)).doubleValue()));
                i2++;
            }
            return;
        }
        zzaoc zzaocVar = (zzaoc) list;
        if (!z) {
            while (i2 < zzaocVar.size()) {
                this.zza.zzj(i, Double.doubleToRawLongBits(zzaocVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzaocVar.size(); i6++) {
            zzaocVar.zze(i6);
            i5 += 8;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzaocVar.size()) {
            zzaoaVar2.zzk(Double.doubleToRawLongBits(zzaocVar.zze(i2)));
            i2++;
        }
    }

    public final void zzp(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaom)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Float) list.get(i4)).floatValue();
                i3 += 4;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzi(Float.floatToRawIntBits(((Float) list.get(i2)).floatValue()));
                i2++;
            }
            return;
        }
        zzaom zzaomVar = (zzaom) list;
        if (!z) {
            while (i2 < zzaomVar.size()) {
                this.zza.zzh(i, Float.floatToRawIntBits(zzaomVar.zze(i2)));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzaomVar.size(); i6++) {
            zzaomVar.zze(i6);
            i5 += 4;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzaomVar.size()) {
            zzaoaVar2.zzi(Float.floatToRawIntBits(zzaomVar.zze(i2)));
            i2++;
        }
    }

    public final void zzy(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzh(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int i3 = 0;
            for (int i4 = 0; i4 < list.size(); i4++) {
                ((Integer) list.get(i4)).intValue();
                i3 += 4;
            }
            zzaoaVar.zzt(i3);
            while (i2 < list.size()) {
                zzaoaVar.zzi(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                this.zza.zzh(i, zzaouVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int i5 = 0;
        for (int i6 = 0; i6 < zzaouVar.size(); i6++) {
            zzaouVar.zze(i6);
            i5 += 4;
        }
        zzaoaVar2.zzt(i5);
        while (i2 < zzaouVar.size()) {
            zzaoaVar2.zzi(zzaouVar.zze(i2));
            i2++;
        }
    }

    public final void zzC(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzaoa zzaoaVar = this.zza;
                    int iIntValue = ((Integer) list.get(i2)).intValue();
                    zzaoaVar.zzs(i, (iIntValue >> 31) ^ (iIntValue + iIntValue));
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar2 = this.zza;
            zzaoaVar2.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                int iIntValue2 = ((Integer) list.get(i3)).intValue();
                iNumberOfLeadingZeros += (352 - (Integer.numberOfLeadingZeros((iIntValue2 >> 31) ^ (iIntValue2 + iIntValue2)) * 9)) >>> 6;
            }
            zzaoaVar2.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                int iIntValue3 = ((Integer) list.get(i2)).intValue();
                zzaoaVar2.zzt((iIntValue3 >> 31) ^ (iIntValue3 + iIntValue3));
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                zzaoa zzaoaVar3 = this.zza;
                int iZze = zzaouVar.zze(i2);
                zzaoaVar3.zzs(i, (iZze >> 31) ^ (iZze + iZze));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar4 = this.zza;
        zzaoaVar4.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzaouVar.size(); i4++) {
            int iZze2 = zzaouVar.zze(i4);
            iNumberOfLeadingZeros2 += (352 - (Integer.numberOfLeadingZeros((iZze2 >> 31) ^ (iZze2 + iZze2)) * 9)) >>> 6;
        }
        zzaoaVar4.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzaouVar.size()) {
            int iZze3 = zzaouVar.zze(i2);
            zzaoaVar4.zzt((iZze3 >> 31) ^ (iZze3 + iZze3));
            i2++;
        }
    }

    public final void zzE(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapj)) {
            if (!z) {
                while (i2 < list.size()) {
                    zzaoa zzaoaVar = this.zza;
                    long jLongValue = ((Long) list.get(i2)).longValue();
                    zzaoaVar.zzu(i, (jLongValue >> 63) ^ (jLongValue + jLongValue));
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar2 = this.zza;
            zzaoaVar2.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                long jLongValue2 = ((Long) list.get(i3)).longValue();
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros((jLongValue2 >> 63) ^ (jLongValue2 + jLongValue2)) * 9)) >>> 6;
            }
            zzaoaVar2.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                long jLongValue3 = ((Long) list.get(i2)).longValue();
                zzaoaVar2.zzv((jLongValue3 >> 63) ^ (jLongValue3 + jLongValue3));
                i2++;
            }
            return;
        }
        zzapj zzapjVar = (zzapj) list;
        if (!z) {
            while (i2 < zzapjVar.size()) {
                zzaoa zzaoaVar3 = this.zza;
                long jZze = zzapjVar.zze(i2);
                zzaoaVar3.zzu(i, (jZze >> 63) ^ (jZze + jZze));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar4 = this.zza;
        zzaoaVar4.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzapjVar.size(); i4++) {
            long jZze2 = zzapjVar.zze(i4);
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros((jZze2 >> 63) ^ (jZze2 + jZze2)) * 9)) >>> 6;
        }
        zzaoaVar4.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzapjVar.size()) {
            long jZze3 = zzapjVar.zze(i2);
            zzaoaVar4.zzv((jZze3 >> 63) ^ (jZze3 + jZze3));
            i2++;
        }
    }

    public final void zzj(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzaou)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzl(i, ((Integer) list.get(i2)).intValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Integer) list.get(i3)).intValue()) * 9)) >>> 6;
            }
            zzaoaVar.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzaoaVar.zzm(((Integer) list.get(i2)).intValue());
                i2++;
            }
            return;
        }
        zzaou zzaouVar = (zzaou) list;
        if (!z) {
            while (i2 < zzaouVar.size()) {
                this.zza.zzl(i, zzaouVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzaouVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzaouVar.zze(i4)) * 9)) >>> 6;
        }
        zzaoaVar2.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzaouVar.size()) {
            zzaoaVar2.zzm(zzaouVar.zze(i2));
            i2++;
        }
    }

    public final void zzu(int i, List list, boolean z) throws IOException {
        int i2 = 0;
        if (!(list instanceof zzapj)) {
            if (!z) {
                while (i2 < list.size()) {
                    this.zza.zzu(i, ((Long) list.get(i2)).longValue());
                    i2++;
                }
                return;
            }
            zzaoa zzaoaVar = this.zza;
            zzaoaVar.zzr(i, 2);
            int iNumberOfLeadingZeros = 0;
            for (int i3 = 0; i3 < list.size(); i3++) {
                iNumberOfLeadingZeros += (640 - (Long.numberOfLeadingZeros(((Long) list.get(i3)).longValue()) * 9)) >>> 6;
            }
            zzaoaVar.zzt(iNumberOfLeadingZeros);
            while (i2 < list.size()) {
                zzaoaVar.zzv(((Long) list.get(i2)).longValue());
                i2++;
            }
            return;
        }
        zzapj zzapjVar = (zzapj) list;
        if (!z) {
            while (i2 < zzapjVar.size()) {
                this.zza.zzu(i, zzapjVar.zze(i2));
                i2++;
            }
            return;
        }
        zzaoa zzaoaVar2 = this.zza;
        zzaoaVar2.zzr(i, 2);
        int iNumberOfLeadingZeros2 = 0;
        for (int i4 = 0; i4 < zzapjVar.size(); i4++) {
            iNumberOfLeadingZeros2 += (640 - (Long.numberOfLeadingZeros(zzapjVar.zze(i4)) * 9)) >>> 6;
        }
        zzaoaVar2.zzt(iNumberOfLeadingZeros2);
        while (i2 < zzapjVar.size()) {
            zzaoaVar2.zzv(zzapjVar.zze(i2));
            i2++;
        }
    }
}
