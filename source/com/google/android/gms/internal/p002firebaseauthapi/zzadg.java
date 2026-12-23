package com.google.android.gms.internal.p002firebaseauthapi;

import java.security.GeneralSecurityException;
import java.security.Provider;
import java.security.Security;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzadg {
    public static final zzadg zza = new zzadg(new zzadh());
    public static final zzadg zzb = new zzadg(new zzadl());
    public static final zzadg zzc = new zzadg(new zzadi());
    public static final zzadg zzd = new zzadg(new zzadk());
    public static final zzadg zze = new zzadg(new zzadj());
    private final zzadm zzf;

    public zzadg(zzadm zzadmVar) {
        this.zzf = zzadmVar;
    }

    public static List zzc(String... strArr) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            Provider provider = Security.getProvider(str);
            if (provider != null) {
                arrayList.add(provider);
            }
        }
        return arrayList;
    }

    public final Object zza(String str) throws GeneralSecurityException {
        return zzb(str, Collections.emptyList());
    }

    final Object zzb(String str, List list) throws GeneralSecurityException {
        if (zzku.zzb()) {
            list = zzc("AndroidOpenSSL", "GmsCore_OpenSSL", "Conscrypt");
        } else if (zzadv.zza()) {
            list = zzc("AndroidOpenSSL", "GmsCore_OpenSSL");
        }
        Iterator it = list.iterator();
        GeneralSecurityException generalSecurityException = null;
        while (it.hasNext()) {
            try {
                return this.zzf.zza(str, (Provider) it.next());
            } catch (GeneralSecurityException e) {
                if (generalSecurityException == null) {
                    generalSecurityException = e;
                }
            }
        }
        if (zzku.zzb()) {
            throw new GeneralSecurityException("No good Provider found.", generalSecurityException);
        }
        return this.zzf.zza(str, null);
    }
}
