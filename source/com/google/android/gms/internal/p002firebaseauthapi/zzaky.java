package com.google.android.gms.internal.p002firebaseauthapi;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.firebase.auth.zzd;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaky {
    private String zza;
    private String zzb;
    private boolean zzc;
    private String zzd;
    private String zze;
    private zzalo zzf;
    private String zzg;
    private long zzh;
    private long zzi;
    private boolean zzj;
    private zzd zzk;
    private List zzl;
    private zzah zzm;

    public zzaky() {
        this.zzf = new zzalo();
        this.zzm = zzah.zzh();
    }

    public final long zza() {
        return this.zzh;
    }

    public final long zzb() {
        return this.zzi;
    }

    public final Uri zzc() {
        if (TextUtils.isEmpty(this.zze)) {
            return null;
        }
        return Uri.parse(this.zze);
    }

    public final zzah zzd() {
        return this.zzm;
    }

    public final zzd zze() {
        return this.zzk;
    }

    public final zzaky zzf(zzd zzdVar) {
        this.zzk = zzdVar;
        return this;
    }

    public final zzaky zzg(String str) {
        this.zzd = str;
        return this;
    }

    public final zzaky zzh(String str) {
        this.zzb = str;
        return this;
    }

    public final zzaky zzi(boolean z) {
        this.zzj = z;
        return this;
    }

    public final zzaky zzj(zzah zzahVar) {
        Preconditions.checkNotNull(zzahVar);
        this.zzm = zzahVar;
        return this;
    }

    public final zzaky zzk(String str) {
        this.zze = str;
        return this;
    }

    public final zzaky zzl(List list) {
        Preconditions.checkNotNull(list);
        zzalo zzaloVar = new zzalo();
        this.zzf = zzaloVar;
        zzaloVar.zzc().addAll(list);
        return this;
    }

    public final zzalo zzm() {
        return this.zzf;
    }

    public final String zzn() {
        return this.zzd;
    }

    public final String zzo() {
        return this.zzb;
    }

    public final String zzp() {
        return this.zza;
    }

    public final String zzq() {
        return this.zzg;
    }

    public final List zzr() {
        return this.zzl;
    }

    public final List zzs() {
        return this.zzf.zzc();
    }

    public final boolean zzt() {
        return this.zzc;
    }

    public final boolean zzu() {
        return this.zzj;
    }

    public zzaky(String str, String str2, boolean z, String str3, String str4, zzalo zzaloVar, String str5, String str6, long j, long j2, boolean z2, zzd zzdVar, List list, zzah zzahVar) {
        this.zza = str;
        this.zzb = str2;
        this.zzc = z;
        this.zzd = str3;
        this.zze = str4;
        this.zzf = zzalo.zzb(zzaloVar);
        this.zzg = str6;
        this.zzh = j;
        this.zzi = j2;
        this.zzj = false;
        this.zzk = null;
        this.zzl = list;
        this.zzm = zzahVar;
    }
}
