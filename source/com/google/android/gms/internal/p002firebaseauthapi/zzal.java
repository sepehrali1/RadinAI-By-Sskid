package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Set;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzal extends zzad implements Set {
    private transient zzah zza;

    zzal() {
    }

    public static zzal zzh(Object obj) {
        return new zzau("global");
    }

    @Override // java.util.Collection, java.util.Set
    public final boolean equals(Object obj) {
        if (obj == this || obj == this) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            try {
                return size() == set.size() && containsAll(set);
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    @Override // java.util.Collection, java.util.Set
    public int hashCode() {
        return zzat.zza(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzad, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable
    /* JADX INFO: renamed from: zzd */
    public abstract zzav iterator();

    public final zzah zzf() {
        zzah zzahVar = this.zza;
        if (zzahVar != null) {
            return zzahVar;
        }
        zzah zzahVarZzg = zzg();
        this.zza = zzahVarZzg;
        return zzahVarZzg;
    }

    zzah zzg() {
        Object[] array = toArray();
        return zzah.zzg(array, array.length);
    }
}
