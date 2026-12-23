package com.google.android.gms.internal.p002firebaseauthapi;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzw {
    private final zzv zza;

    private zzw(zzv zzvVar) {
        int i = zzi.zzb;
        this.zza = zzvVar;
    }

    public static zzw zza(final zzj zzjVar) {
        return new zzw(new zzv() { // from class: com.google.android.gms.internal.firebase-auth-api.zzq
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzv
            public final Iterator zza(zzw zzwVar, CharSequence charSequence) {
                return new zzs(zzwVar, charSequence, zzjVar);
            }
        });
    }

    public static zzw zzb(String str) {
        final zzn zznVar = new zzn(Pattern.compile("[.-]"));
        if (((zzm) zznVar.zza("")).zza.matches()) {
            throw new IllegalArgumentException(zzx.zzb("The pattern may not match the empty string: %s", zznVar));
        }
        return new zzw(new zzv() { // from class: com.google.android.gms.internal.firebase-auth-api.zzr
            @Override // com.google.android.gms.internal.p002firebaseauthapi.zzv
            public final Iterator zza(zzw zzwVar, CharSequence charSequence) {
                return new zzt(zzwVar, charSequence, zznVar.zza(charSequence));
            }
        });
    }

    public final List zzc(CharSequence charSequence) {
        charSequence.getClass();
        Iterator itZza = this.zza.zza(this, charSequence);
        ArrayList arrayList = new ArrayList();
        while (itZza.hasNext()) {
            arrayList.add((String) itZza.next());
        }
        return Collections.unmodifiableList(arrayList);
    }
}
