package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaok {
    private static final zzaok zzd = new zzaok(true);
    final zzaqh zza = new zzaqh();
    boolean zzb;
    boolean zzc;

    private zzaok() {
    }

    public static int zza(zzaoj zzaojVar, Object obj) {
        zzaojVar.zzb();
        int iZza = zzaojVar.zza();
        if (!zzaojVar.zze()) {
            Integer.numberOfLeadingZeros(iZza << 3);
            zzarb zzarbVar = zzarb.DOUBLE;
            zzarc zzarcVar = zzarc.INT;
            throw null;
        }
        List list = (List) obj;
        int size = list.size();
        if (zzaojVar.zzd()) {
            if (!list.isEmpty()) {
                if (size <= 0) {
                    return ((352 - (Integer.numberOfLeadingZeros(iZza << 3) * 9)) >>> 6) + ((352 - (Integer.numberOfLeadingZeros(0) * 9)) >>> 6);
                }
                list.get(0);
                zzarb zzarbVar2 = zzarb.DOUBLE;
                zzarc zzarcVar2 = zzarc.INT;
                throw null;
            }
        } else if (size > 0) {
            list.get(0);
            Integer.numberOfLeadingZeros(iZza << 3);
            zzarb zzarbVar3 = zzarb.DOUBLE;
            zzarc zzarcVar3 = zzarc.INT;
            throw null;
        }
        return 0;
    }

    public static zzaok zzb() {
        return zzd;
    }

    private static boolean zzf(Object obj) {
        if (obj instanceof zzapr) {
            return ((zzapr) obj).zzQ();
        }
        if (obj instanceof zzapc) {
            return true;
        }
        throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:32:? A[RETURN, SYNTHETIC] */
    private static final void zzg(zzaoj zzaojVar, Object obj) {
        boolean z;
        zzaojVar.zzb();
        obj.getClass();
        zzarb zzarbVar = zzarb.DOUBLE;
        zzarc zzarcVar = zzarc.INT;
        switch (r0.zza()) {
            case INT:
                z = obj instanceof Integer;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case LONG:
                z = obj instanceof Long;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case FLOAT:
                z = obj instanceof Float;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case DOUBLE:
                z = obj instanceof Double;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case BOOLEAN:
                z = obj instanceof Boolean;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case STRING:
                z = obj instanceof String;
                if (z) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case BYTE_STRING:
                if ((obj instanceof zzanp) || (obj instanceof byte[])) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case ENUM:
                if ((obj instanceof Integer) || (obj instanceof zzaov)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            case MESSAGE:
                if ((obj instanceof zzapq) || (obj instanceof zzapc)) {
                    return;
                }
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
            default:
                throw new IllegalArgumentException(String.format("Wrong object type used with protocol message reflection.\nField number: %d, field java type: %s, value type: %s\n", Integer.valueOf(zzaojVar.zza()), zzaojVar.zzb().zza(), obj.getClass().getName()));
        }
    }

    public final /* bridge */ /* synthetic */ Object clone() throws CloneNotSupportedException {
        zzaok zzaokVar = new zzaok();
        zzaqh zzaqhVar = this.zza;
        int size = zzaqhVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryZzc = zzaqhVar.zzc(i);
            zzaoj zzaojVarZza = ((zzaqd) entryZzc).zza();
            Object value = entryZzc.getValue();
            if (!zzaojVarZza.zze()) {
                zzg(zzaojVarZza, value);
            } else {
                if (!(value instanceof List)) {
                    throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
                }
                List list = (List) value;
                int size2 = list.size();
                ArrayList arrayList = new ArrayList(size2);
                for (int i2 = 0; i2 < size2; i2++) {
                    Object obj = list.get(i2);
                    zzg(zzaojVarZza, obj);
                    arrayList.add(obj);
                }
                value = arrayList;
            }
            if (value instanceof zzapc) {
                zzaokVar.zzc = true;
            }
            zzaokVar.zza.zzb(zzaojVarZza, value);
        }
        zzaokVar.zzc = this.zzc;
        return zzaokVar;
    }

    public final boolean equals(Object obj) {
        boolean zEquals;
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zzaok)) {
            return false;
        }
        zzaqh zzaqhVar = this.zza;
        zzaqh zzaqhVar2 = ((zzaok) obj).zza;
        if (zzaqhVar.size() != zzaqhVar2.size() || !zzaqhVar.keySet().equals(zzaqhVar2.keySet())) {
            return false;
        }
        for (Map.Entry entry : zzaqhVar.entrySet()) {
            Object key = entry.getKey();
            Object value = entry.getValue();
            Object obj2 = zzaqhVar2.get(key);
            if (value == obj2) {
                zEquals = true;
            } else if (value == null || obj2 == null) {
                zEquals = false;
            } else if (value instanceof zzapc) {
                zEquals = value.equals(obj2);
            } else {
                zEquals = obj2 instanceof zzapc ? obj2.equals(value) : value.equals(obj2);
            }
            if (!zEquals) {
                return false;
            }
        }
        return true;
    }

    public final int hashCode() {
        return this.zza.hashCode();
    }

    public final Iterator zzc() {
        zzaqh zzaqhVar = this.zza;
        if (zzaqhVar.isEmpty()) {
            return Collections.emptyIterator();
        }
        return this.zzc ? new zzapa(zzaqhVar.entrySet().iterator()) : zzaqhVar.entrySet().iterator();
    }

    public final void zzd() {
        if (this.zzb) {
            return;
        }
        zzaqh zzaqhVar = this.zza;
        int size = zzaqhVar.size();
        for (int i = 0; i < size; i++) {
            Object value = zzaqhVar.zzc(i).getValue();
            if (value instanceof zzaot) {
                ((zzaot) value).zzJ();
            }
        }
        zzaqhVar.zzf();
        this.zzb = true;
    }

    public final boolean zze() {
        zzaqh zzaqhVar = this.zza;
        int size = zzaqhVar.size();
        for (int i = 0; i < size; i++) {
            Map.Entry entryZzc = zzaqhVar.zzc(i);
            zzaoj zzaojVarZza = ((zzaqd) entryZzc).zza();
            if (zzaojVarZza.zzc() == zzarc.MESSAGE) {
                if (zzaojVarZza.zze()) {
                    List list = (List) entryZzc.getValue();
                    int size2 = list.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        if (!zzf(list.get(i2))) {
                            return false;
                        }
                    }
                } else if (!zzf(entryZzc.getValue())) {
                    return false;
                }
            }
        }
        return true;
    }

    private zzaok(boolean z) {
        zzd();
        zzd();
    }
}
