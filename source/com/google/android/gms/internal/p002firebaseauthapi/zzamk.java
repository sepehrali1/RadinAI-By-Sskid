package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.common.util.Strings;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzamk {
    private List zza;

    public zzamk() {
        throw null;
    }

    public zzamk(int i, List list) {
        if (list.isEmpty()) {
            this.zza = Collections.emptyList();
            return;
        }
        for (int i2 = 0; i2 < list.size(); i2++) {
            list.set(i2, Strings.emptyToNull((String) list.get(i2)));
        }
        this.zza = Collections.unmodifiableList(list);
    }

    public final List zza() {
        return this.zza;
    }

    public zzamk(List list) {
        this.zza = new ArrayList();
    }
}
