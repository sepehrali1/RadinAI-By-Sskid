package com.google.firebase.auth;

import android.util.Log;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.Task;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.internal.IdTokenListener;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.auth.internal.zzbz;
import com.google.firebase.inject.Provider;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzag implements InternalAuthProvider {
    private final FirebaseApp zza;
    private final Provider zzb;
    private final Provider zzc;
    private final Executor zzd;
    private final Executor zze;
    private final Executor zzf;
    private final ScheduledExecutorService zzg;
    private final Executor zzh;
    private final ConcurrentHashMap zzi = new ConcurrentHashMap();
    private zzaw zzj;

    public zzag(FirebaseApp firebaseApp, Provider provider, Provider provider2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        this.zza = firebaseApp;
        this.zzb = provider;
        this.zzc = provider2;
        this.zzd = executor;
        this.zze = executor2;
        this.zzf = executor3;
        this.zzg = scheduledExecutorService;
        this.zzh = executor4;
    }

    public static zzag zzd(FirebaseApp firebaseApp) {
        return (zzag) firebaseApp.get(zzag.class);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider
    public final void addIdTokenListener(IdTokenListener idTokenListener) {
        zza().addIdTokenListener(idTokenListener);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public final Task getAccessToken(boolean z) {
        return zza().getAccessToken(z);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public final String getUid() {
        return zza().getUid();
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider
    public final void removeIdTokenListener(IdTokenListener idTokenListener) {
        zza().removeIdTokenListener(idTokenListener);
    }

    final FirebaseAuth zza() {
        ConcurrentHashMap concurrentHashMap = this.zzi;
        if (!concurrentHashMap.isEmpty()) {
            return (FirebaseAuth) concurrentHashMap.values().iterator().next();
        }
        Log.i("FirebaseAuthComponent", "getAuth() called before any FirebaseAuth instance was initialized.");
        Log.i("FirebaseAuthComponent", "Creating a default instance to use.");
        return zzb();
    }

    public final synchronized FirebaseAuth zzb() {
        ConcurrentHashMap concurrentHashMap = this.zzi;
        if (concurrentHashMap.containsKey("default")) {
            FirebaseAuth firebaseAuth = (FirebaseAuth) concurrentHashMap.get("default");
            if (firebaseAuth != null) {
                return firebaseAuth;
            }
            concurrentHashMap.remove("default");
        }
        if (!concurrentHashMap.isEmpty()) {
            throw new IllegalStateException("FirebaseAuth instance has already been instantiated with different configuration.");
        }
        com.google.firebase.auth.internal.zzac zzacVar = new com.google.firebase.auth.internal.zzac(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh);
        concurrentHashMap.put("default", zzacVar);
        return zzacVar;
    }

    public final synchronized FirebaseAuth zzc(zzaw zzawVar) {
        Preconditions.checkNotNull(zzawVar, "tenantConfig cannot be null");
        ConcurrentHashMap concurrentHashMap = this.zzi;
        if (concurrentHashMap.containsKey("regional")) {
            zzbz zzbzVar = (zzbz) concurrentHashMap.get("regional");
            if (zzbzVar == null) {
                concurrentHashMap.remove("regional");
            } else if (zzbzVar.zzV().equals(zzawVar)) {
                return zzbzVar;
            }
        }
        if (!concurrentHashMap.isEmpty()) {
            throw new IllegalStateException("FirebaseAuth instance has already been instantiated with different configuration.");
        }
        this.zzj = zzawVar;
        zzbz zzbzVar2 = new zzbz(this.zza, this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, this.zzh, zzawVar);
        concurrentHashMap.put("regional", zzbzVar2);
        return zzbzVar2;
    }

    public final zzaw zze() {
        return this.zzj;
    }

    public final Provider zzf() {
        return this.zzb;
    }

    public final Provider zzg() {
        return this.zzc;
    }
}
