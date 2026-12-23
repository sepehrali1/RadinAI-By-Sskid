package com.google.android.gms.internal.p002firebaseauthapi;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import android.util.Log;
import com.google.crypto.tink.integration.android.AndroidKeystoreKmsClient;
import java.io.CharConversionException;
import java.io.IOException;
import java.security.GeneralSecurityException;
import java.security.KeyStoreException;
import java.security.ProviderException;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzql {
    private Context zza = null;
    private String zzb = null;
    private String zzc = null;
    private String zzd = null;
    private zzax zze = null;
    private zzbj zzf = null;
    private zzaax zzg = null;
    private zzbu zzh;

    private final zzax zzi() throws GeneralSecurityException {
        int i = zzqn.zza;
        zzqr zzqrVar = new zzqr();
        try {
            boolean zZzc = zzqr.zzc(this.zzd);
            try {
                return zzqrVar.zza(this.zzd);
            } catch (GeneralSecurityException | ProviderException e) {
                if (!zZzc) {
                    throw new KeyStoreException(String.format("the master key %s exists but is unusable", this.zzd), e);
                }
                Log.w(zzqn.zzc, "cannot use Android Keystore, it'll be disabled", e);
                return null;
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            Log.w(zzqn.zzc, "cannot use Android Keystore, it'll be disabled", e2);
            return null;
        }
    }

    private final zzbu zzj(byte[] bArr) throws GeneralSecurityException, IOException {
        try {
            this.zze = new zzqr().zza(this.zzd);
            try {
                return zzbu.zzb(zzby.zzd(zzaz.zzc(bArr), this.zze, new byte[0], zzcm.zza()));
            } catch (IOException | GeneralSecurityException e) {
                try {
                    return zzk(bArr);
                } catch (IOException unused) {
                    throw e;
                }
            }
        } catch (GeneralSecurityException | ProviderException e2) {
            try {
                zzbu zzbuVarZzk = zzk(bArr);
                Log.w(zzqn.zzc, "cannot use Android Keystore, it'll be disabled", e2);
                return zzbuVarZzk;
            } catch (IOException unused2) {
                throw e2;
            }
        }
    }

    private static final zzbu zzk(byte[] bArr) throws GeneralSecurityException, IOException {
        return zzbu.zzb(zzby.zze(zzaz.zzc(bArr), zzbf.zza(), zzcm.zza()));
    }

    public final zzql zzc(zzaax zzaaxVar) {
        this.zzg = zzaaxVar;
        return this;
    }

    public final zzql zzd(String str) {
        if (!str.startsWith(AndroidKeystoreKmsClient.PREFIX)) {
            throw new IllegalArgumentException("key URI must start with android-keystore://");
        }
        this.zzd = str;
        return this;
    }

    public final zzql zze(Context context, String str, String str2) throws IOException {
        if (context == null) {
            throw new IllegalArgumentException("need an Android context");
        }
        this.zza = context;
        this.zzb = str;
        this.zzc = str2;
        return this;
    }

    public final synchronized zzqn zzf() throws GeneralSecurityException, IOException {
        zzqn zzqnVar;
        if (this.zzb == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        zzaax zzaaxVar = this.zzg;
        if (zzaaxVar != null && this.zzf == null) {
            this.zzf = zzbj.zza(zzco.zza(zzaaxVar.zzq(), zzcm.zza()));
        }
        synchronized (zzqn.zzb) {
            Context context = this.zza;
            String str = this.zzb;
            String str2 = this.zzc;
            if (str == null) {
                throw new IllegalArgumentException("keysetName cannot be null");
            }
            Context applicationContext = context.getApplicationContext();
            SharedPreferences defaultSharedPreferences = str2 == null ? PreferenceManager.getDefaultSharedPreferences(applicationContext) : applicationContext.getSharedPreferences(str2, 0);
            zzqm zzqmVar = null;
            try {
                String string = defaultSharedPreferences.getString(str, null);
                byte[] bArrZzb = string == null ? null : zzadn.zzb(string);
                String str3 = this.zzd;
                if (bArrZzb == null) {
                    if (str3 != null) {
                        this.zze = zzi();
                    }
                    zzbj zzbjVar = this.zzf;
                    if (zzbjVar == null) {
                        throw new GeneralSecurityException("cannot read or generate keyset");
                    }
                    zzbs zzbsVarZzg = zzbs.zzg(zzbjVar);
                    zzqs zzqsVar = new zzqs(this.zza, this.zzb, this.zzc);
                    zzax zzaxVar = this.zze;
                    try {
                        if (zzaxVar != null) {
                            zzby.zza(zzbsVarZzg, zzqsVar, zzaxVar, new byte[0], zzcm.zza());
                        } else {
                            zzby.zzb(zzbsVarZzg, zzqsVar, zzbf.zza());
                        }
                        this.zzh = zzbu.zzb(zzbsVarZzg);
                    } catch (IOException e) {
                        throw new GeneralSecurityException(e);
                    }
                } else if (str3 != null) {
                    this.zzh = zzj(bArrZzb);
                } else {
                    this.zzh = zzk(bArrZzb);
                }
                zzqnVar = new zzqn(this, zzqmVar);
            } catch (ClassCastException | IllegalArgumentException unused) {
                throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", str));
            }
        }
        return zzqnVar;
    }
}
