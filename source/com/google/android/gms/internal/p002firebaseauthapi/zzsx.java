package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.function.Function;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzsx {
    private final Map zza = new HashMap();

    public final zzsx zza(zzadz zzadzVar, Object obj) throws GeneralSecurityException {
        Objects.requireNonNull(zzadzVar, "prefix must be non-null");
        Objects.requireNonNull(obj, "primitive must be non-null");
        if (zzadzVar.zza() != 0 && zzadzVar.zza() != 5) {
            throw new GeneralSecurityException("PrefixMap only supports 0 and 5 byte prefixes");
        }
        ((List) this.zza.computeIfAbsent(zzadzVar, new Function() { // from class: com.google.android.gms.internal.firebase-auth-api.zzsv
            @Override // java.util.function.Function
            public final Object apply(Object obj2) {
                return new ArrayList();
            }
        })).add(obj);
        return this;
    }

    public final zzta zzb() {
        Map map = this.zza;
        List list = (List) map.get(zzta.zza);
        List listUnmodifiableList = list != null ? Collections.unmodifiableList(new ArrayList(list)) : Collections.emptyList();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : map.entrySet()) {
            if (((zzadz) entry.getKey()).zza() == 5) {
                long jZzd = zzta.zzd(((zzadz) entry.getKey()).zzc());
                ArrayList arrayList2 = new ArrayList(((List) entry.getValue()).size() + listUnmodifiableList.size());
                arrayList2.addAll((Collection) entry.getValue());
                arrayList2.addAll(listUnmodifiableList);
                arrayList.add(new zzsy(jZzd, Collections.unmodifiableList(arrayList2)));
            }
        }
        arrayList.sort(new Comparator() { // from class: com.google.android.gms.internal.firebase-auth-api.zzsw
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return Long.compare(((zzsy) obj).zza, ((zzsy) obj2).zza);
            }
        });
        long[] jArr = new long[arrayList.size()];
        List[] listArr = new List[arrayList.size()];
        for (int i = 0; i < arrayList.size(); i++) {
            jArr[i] = ((zzsy) arrayList.get(i)).zza;
            listArr[i] = ((zzsy) arrayList.get(i)).zzb;
        }
        return new zzta(jArr, listArr, listUnmodifiableList, null);
    }
}
