package com.google.firebase.auth.internal;

import android.app.Activity;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseError;
import com.google.firebase.auth.ActionCodeResult;
import com.google.firebase.auth.ActionCodeSettings;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FederatedAuthProvider;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.InternalTokenResult;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzbz extends FirebaseAuth {
    private final com.google.firebase.auth.zzaw zzj;

    public zzbz(FirebaseApp firebaseApp, Provider provider, Provider provider2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4, com.google.firebase.auth.zzaw zzawVar) {
        super(firebaseApp, provider, provider2, executor, executor2, executor3, scheduledExecutorService, executor4);
        this.zzj = (com.google.firebase.auth.zzaw) Preconditions.checkNotNull(zzawVar, "tenantConfig cannot be null");
    }

    static /* synthetic */ void zzW(zzbz zzbzVar) {
        Iterator it = zzbzVar.zzb.iterator();
        while (it.hasNext()) {
            ((FirebaseAuth.AuthStateListener) it.next()).onAuthStateChanged(zzbzVar);
        }
    }

    static /* synthetic */ void zzX(zzbz zzbzVar, InternalTokenResult internalTokenResult) {
        Iterator it = zzbzVar.zzc.iterator();
        while (it.hasNext()) {
            ((IdTokenListener) it.next()).onIdTokenChanged(internalTokenResult);
        }
        Iterator it2 = zzbzVar.zza.iterator();
        while (it2.hasNext()) {
            ((FirebaseAuth.IdTokenListener) it2.next()).onIdTokenChanged(zzbzVar);
        }
    }

    public static void zzY(final zzbz zzbzVar) {
        Log.d("RegionalFirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        zzbzVar.zzh.execute(new Runnable() { // from class: com.google.firebase.auth.internal.zzby
            @Override // java.lang.Runnable
            public final void run() {
                zzbz.zzW(this.zza);
            }
        });
    }

    public static void zzZ(final zzbz zzbzVar) {
        Log.d("RegionalFirebaseAuth", "Notifying id token listeners about a sign-out event.");
        final InternalTokenResult internalTokenResult = new InternalTokenResult(null);
        zzbzVar.zzh.execute(new Runnable() { // from class: com.google.firebase.auth.internal.zzbx
            @Override // java.lang.Runnable
            public final void run() {
                zzbz.zzX(this.zza, internalTokenResult);
            }
        });
    }

    @Override // com.google.firebase.auth.FirebaseAuth, com.google.firebase.auth.internal.InternalAuthProvider
    public final void addIdTokenListener(IdTokenListener idTokenListener) {
        Preconditions.checkNotNull(idTokenListener);
        List list = this.zzc;
        list.add(idTokenListener);
        zzB().zzd(list.size());
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> applyActionCode(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<ActionCodeResult> checkActionCode(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> confirmPasswordReset(String str, String str2) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> createUserWithEmailAndPassword(String str, String str2) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth, com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public final Task getAccessToken(boolean z) {
        return Tasks.forException(zzaib.zza(new Status(FirebaseError.ERROR_NO_SIGNED_IN_USER)));
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final FirebaseUser getCurrentUser() {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> getPendingAuthResult() {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final String getTenantId() {
        return this.zzj.zzb();
    }

    @Override // com.google.firebase.auth.FirebaseAuth, com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public final String getUid() {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> initializeRecaptchaConfig() {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final boolean isSignInWithEmailLink(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth, com.google.firebase.auth.internal.InternalAuthProvider
    public final void removeIdTokenListener(IdTokenListener idTokenListener) {
        Preconditions.checkNotNull(idTokenListener);
        List list = this.zzc;
        list.remove(idTokenListener);
        zzB().zzd(list.size());
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> revokeAccessToken(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> sendPasswordResetEmail(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> sendSignInLinkToEmail(String str, ActionCodeSettings actionCodeSettings) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> setFirebaseUIVersion(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final void setTenantId(String str) {
        throw new UnsupportedOperationException("Setting tenantId dynamically is not supported when using regionalized FirebaseAuth. Instead, set tenantId directly in the constructor via TenantConfig.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> signInAnonymously() {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> signInWithCredential(AuthCredential authCredential) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> signInWithCustomToken(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> signInWithEmailAndPassword(String str, String str2) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> signInWithEmailLink(String str, String str2) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final void signOut() {
        zzI();
        zzB().zzc();
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<AuthResult> startActivityForSignInWithProvider(Activity activity, FederatedAuthProvider federatedAuthProvider) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> updateCurrentUser(FirebaseUser firebaseUser) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<String> verifyPasswordResetCode(String str) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final void zzI() {
        Preconditions.checkNotNull(this.zzg);
        zzZ(this);
        zzY(this);
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final void zzJ(FirebaseUser firebaseUser) {
        zzY(this);
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final void zzK(FirebaseUser firebaseUser) {
        zzZ(this);
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    protected final void zzL() {
        if (this.zzg == null) {
            return;
        }
        throw null;
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final boolean zzS() {
        return false;
    }

    public final com.google.firebase.auth.zzaw zzV() {
        return this.zzj;
    }

    @Override // com.google.firebase.auth.FirebaseAuth
    public final Task<Void> sendPasswordResetEmail(String str, ActionCodeSettings actionCodeSettings) {
        throw new UnsupportedOperationException("Regionalized functionality not yet supported for this method.");
    }
}
