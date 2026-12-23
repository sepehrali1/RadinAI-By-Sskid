package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.Map;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzaoz implements Map.Entry {
    private final Map.Entry zza;

    @Override // java.util.Map.Entry
    public final Object getKey() {
        return this.zza.getKey();
    }

    @Override // java.util.Map.Entry
    public final Object getValue() {
        zzapc zzapcVar = (zzapc) this.zza.getValue();
        if (zzapcVar == null) {
            return null;
        }
        return zzapcVar.zzc();
    }

    @Override // java.util.Map.Entry
    public final Object setValue(Object obj) {
        if (!(obj instanceof zzapq)) {
            throw new IllegalArgumentException("Lazy field only supports MessageLite values.");
        }
        Map.Entry entry = this.zza;
        zzapq zzapqVar = ((zzapc) entry.getValue()).zza;
        entry.setValue(new zzapc((zzapq) obj));
        return zzapqVar;
    }

    public final zzapc zza() {
        return (zzapc) this.zza.getValue();
    }
}
