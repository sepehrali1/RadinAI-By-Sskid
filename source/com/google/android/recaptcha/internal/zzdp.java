package com.google.android.recaptcha.internal;

import android.app.Application;
import android.content.ContentResolver;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.play.core.integrity.IntegrityManagerFactory;
import com.google.android.play.core.integrity.StandardIntegrityManager;
import kotlin.collections.CollectionsKt;

/* JADX INFO: compiled from: com.google.android.recaptcha:recaptcha@@18.7.1 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzdp {
    /* JADX WARN: Multi-variable type inference failed */
    public static final void zza(Application application) {
        int i = zzby.zza;
        Application application2 = application;
        zzbz[] zzbzVarArr = {new zzbz("com.google.android.recaptcha.internal.zzcc".hashCode(), new zzcc(null, 1, null)), new zzbz("com.google.android.recaptcha.internal.zziq".hashCode(), new zziq()), new zzbz("com.google.android.recaptcha.internal.zzch".hashCode(), new zzch()), new zzbz("com.google.android.recaptcha.internal.zzmb".hashCode(), new zzmb()), new zzbz("com.google.android.recaptcha.internal.zzcy".hashCode(), new zzcy("https://www.recaptcha.net/recaptcha/api3")), new zzbz("com.google.android.recaptcha.internal.zzhm".hashCode(), new zzhm(null, 1, null)), new zzbz("com.google.android.recaptcha.internal.zzig".hashCode(), new zzig(true)), new zzbz(Application.class.getName().hashCode(), application), new zzbz("com.google.android.recaptcha.internal.zzci".hashCode(), new zzci(application2)), new zzbz("com.google.android.recaptcha.internal.zzif".hashCode(), new zzif()), new zzbz("com.google.android.recaptcha.internal.zzbt".hashCode(), new zzcq(application2)), new zzbz("com.google.android.recaptcha.internal.zzhn".hashCode(), new zzhp()), new zzbz("com.google.android.recaptcha.internal.zzht".hashCode(), new zzht()), new zzbz("com.google.android.recaptcha.internal.zzib".hashCode(), new zzib()), new zzbz("com.google.android.recaptcha.internal.zzda".hashCode(), new zzcz(GoogleApiAvailabilityLight.getInstance())), new zzbz("com.google.android.recaptcha.internal.zzcr".hashCode(), new zzcm()), new zzbz("com.google.android.recaptcha.internal.zzha".hashCode(), new zzhc()), new zzbz("com.google.android.recaptcha.internal.zzgs".hashCode(), new zzgz(application2)), new zzbz(ContentResolver.class.getName().hashCode(), application.getContentResolver()), new zzbz(StandardIntegrityManager.class.getName().hashCode(), IntegrityManagerFactory.createStandard(application2)), new zzbz("com.google.android.recaptcha.internal.zzi".hashCode(), new zzi(CollectionsKt.listOf((Object[]) new zzg[]{new zzaj(null, 1, 0 == true ? 1 : 0), new zzu(0 == true ? 1 : 0, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0), new zzly()}))), new zzbz("com.google.android.recaptcha.internal.zzdk".hashCode(), new zzdk()), new zzbz("com.google.android.recaptcha.internal.zzgh".hashCode(), new zzgh()), new zzbz("com.google.android.recaptcha.internal.zzq".hashCode(), new zzq()), new zzbz("com.google.android.recaptcha.internal.zzbr".hashCode(), new zzbr(new zza())), new zzbz("com.google.android.recaptcha.internal.zzbq".hashCode(), new zzbq())};
        for (int i2 = 0; i2 < 26; i2++) {
            zzbz zzbzVar = zzbzVarArr[i2];
            if (!zzby.zzc.containsKey(Integer.valueOf(zzbzVar.zza()))) {
                zzby.zzc.put(Integer.valueOf(zzbzVar.zza()), zzbzVar);
            }
        }
    }
}
