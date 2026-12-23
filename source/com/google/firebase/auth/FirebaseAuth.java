package com.google.firebase.auth;

import android.app.Activity;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.internal.p002firebaseauthapi.zzahx;
import com.google.android.gms.internal.p002firebaseauthapi.zzaib;
import com.google.android.gms.internal.p002firebaseauthapi.zzaig;
import com.google.android.gms.internal.p002firebaseauthapi.zzair;
import com.google.android.gms.internal.p002firebaseauthapi.zzajp;
import com.google.android.gms.internal.p002firebaseauthapi.zzajz;
import com.google.android.gms.internal.p002firebaseauthapi.zzalh;
import com.google.android.gms.internal.p002firebaseauthapi.zzalv;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.recaptcha.RecaptchaAction;
import com.google.firebase.FirebaseApp;
import com.google.firebase.FirebaseError;
import com.google.firebase.FirebaseException;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.auth.internal.zzbh;
import com.google.firebase.auth.internal.zzbw;
import com.google.firebase.auth.internal.zzcb;
import com.google.firebase.auth.internal.zzce;
import com.google.firebase.auth.internal.zzcg;
import com.google.firebase.auth.internal.zzci;
import com.google.firebase.inject.Provider;
import com.google.firebase.internal.InternalTokenResult;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public abstract class FirebaseAuth implements InternalAuthProvider {
    public static final /* synthetic */ int zzi = 0;
    private final Executor zzA;
    private String zzB;
    protected final List zza;
    protected final List zzb;
    protected final List zzc;
    protected final zzahx zzd;
    final RecaptchaAction zze;
    final RecaptchaAction zzf;
    protected final zzcb zzg;
    protected final Executor zzh;
    private final FirebaseApp zzj;
    private FirebaseUser zzk;
    private final com.google.firebase.auth.internal.zzad zzl;
    private final Object zzm;
    private String zzn;
    private final Object zzo;
    private String zzp;
    private zzbw zzq;
    private final RecaptchaAction zzr;
    private final RecaptchaAction zzs;
    private final RecaptchaAction zzt;
    private final RecaptchaAction zzu;
    private final zzci zzv;
    private final com.google.firebase.auth.internal.zzh zzw;
    private final Provider zzx;
    private zzce zzy;
    private final Executor zzz;

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
    public interface AuthStateListener {
        void onAuthStateChanged(FirebaseAuth firebaseAuth);
    }

    /* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
    public interface IdTokenListener {
        void onIdTokenChanged(FirebaseAuth firebaseAuth);
    }

    public FirebaseAuth(FirebaseApp firebaseApp, Provider provider, Provider provider2, Executor executor, Executor executor2, Executor executor3, ScheduledExecutorService scheduledExecutorService, Executor executor4) {
        zzahx zzahxVar = new zzahx(firebaseApp, executor2, scheduledExecutorService);
        zzcb zzcbVar = new zzcb(firebaseApp.getApplicationContext(), firebaseApp.getPersistenceKey());
        zzci zzciVarZzc = zzci.zzc();
        com.google.firebase.auth.internal.zzh zzhVarZzb = com.google.firebase.auth.internal.zzh.zzb();
        this.zza = new CopyOnWriteArrayList();
        this.zzb = new CopyOnWriteArrayList();
        this.zzc = new CopyOnWriteArrayList();
        this.zzm = new Object();
        this.zzo = new Object();
        this.zzr = RecaptchaAction.custom("getOobCode");
        this.zzs = RecaptchaAction.custom("signInWithPassword");
        this.zzt = RecaptchaAction.custom("signUpPassword");
        this.zzu = RecaptchaAction.custom("sendVerificationCode");
        this.zze = RecaptchaAction.custom("mfaSmsEnrollment");
        this.zzf = RecaptchaAction.custom("mfaSmsSignIn");
        this.zzj = (FirebaseApp) Preconditions.checkNotNull(firebaseApp);
        this.zzd = (zzahx) Preconditions.checkNotNull(zzahxVar);
        this.zzg = (zzcb) Preconditions.checkNotNull(zzcbVar);
        this.zzl = new com.google.firebase.auth.internal.zzad();
        this.zzv = (zzci) Preconditions.checkNotNull(zzciVarZzc);
        this.zzw = (com.google.firebase.auth.internal.zzh) Preconditions.checkNotNull(zzhVarZzb);
        this.zzx = provider;
        this.zzz = executor2;
        this.zzA = executor3;
        this.zzh = executor4;
        zzL();
    }

    public static FirebaseAuth getInstance() {
        return ((zzag) Preconditions.checkNotNull(zzag.zzd(FirebaseApp.getInstance()))).zzb();
    }

    public static zzce zzC(FirebaseAuth firebaseAuth) {
        if (firebaseAuth.zzy == null) {
            firebaseAuth.zzy = new zzce((FirebaseApp) Preconditions.checkNotNull(firebaseAuth.zzj));
        }
        return firebaseAuth.zzy;
    }

    public static void zzN(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            Log.d("FirebaseAuth", "Notifying auth state listeners about user ( " + firebaseUser.getUid() + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying auth state listeners about a sign-out event.");
        }
        firebaseAuth.zzh.execute(new zzx(firebaseAuth));
    }

    public static void zzO(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser) {
        if (firebaseUser != null) {
            Log.d("FirebaseAuth", "Notifying id token listeners about user ( " + firebaseUser.getUid() + " ).");
        } else {
            Log.d("FirebaseAuth", "Notifying id token listeners about a sign-out event.");
        }
        firebaseAuth.zzh.execute(new zzw(firebaseAuth, new InternalTokenResult(firebaseUser != null ? firebaseUser.zze() : null)));
    }

    static void zzP(FirebaseAuth firebaseAuth, FirebaseUser firebaseUser, zzalh zzalhVar, boolean z, boolean z2) {
        boolean z3;
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(zzalhVar);
        boolean z4 = true;
        boolean z5 = firebaseAuth.zzk != null && firebaseUser.getUid().equals(firebaseAuth.zzk.getUid());
        if (z5 || !z2) {
            FirebaseUser firebaseUser2 = firebaseAuth.zzk;
            if (firebaseUser2 == null) {
                z3 = true;
            } else {
                boolean z6 = (z5 && firebaseUser2.zzd().zze().equals(zzalhVar.zze())) ? false : true;
                z3 = true ^ z5;
                z4 = z6;
            }
            Preconditions.checkNotNull(firebaseUser);
            if (firebaseAuth.zzk == null || !firebaseUser.getUid().equals(firebaseAuth.getUid())) {
                firebaseAuth.zzk = firebaseUser;
            } else {
                firebaseAuth.zzk.zzc(firebaseUser.getProviderData());
                if (!firebaseUser.isAnonymous()) {
                    firebaseAuth.zzk.zzb();
                }
                List<MultiFactorInfo> enrolledFactors = firebaseUser.getMultiFactor().getEnrolledFactors();
                List listZzg = firebaseUser.zzg();
                firebaseAuth.zzk.zzk(enrolledFactors);
                firebaseAuth.zzk.zzj(listZzg);
            }
            if (z) {
                firebaseAuth.zzg.zze(firebaseAuth.zzk);
            }
            if (z4) {
                FirebaseUser firebaseUser3 = firebaseAuth.zzk;
                if (firebaseUser3 != null) {
                    firebaseUser3.zzi(zzalhVar);
                }
                zzO(firebaseAuth, firebaseAuth.zzk);
            }
            if (z3) {
                zzN(firebaseAuth, firebaseAuth.zzk);
            }
            if (z) {
                firebaseAuth.zzg.zzf(firebaseUser, zzalhVar);
            }
            FirebaseUser firebaseUser4 = firebaseAuth.zzk;
            if (firebaseUser4 != null) {
                zzC(firebaseAuth).zze(firebaseUser4.zzd());
            }
        }
    }

    public static final void zzU(final FirebaseException firebaseException, PhoneAuthOptions phoneAuthOptions, String str) {
        Log.e("FirebaseAuth", "Invoking verification failure callback for phone number/uid - ".concat(String.valueOf(str)));
        final PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZza = zzajp.zza(str, phoneAuthOptions.zze(), null);
        phoneAuthOptions.zzi().execute(new Runnable() { // from class: com.google.firebase.auth.zzh
            @Override // java.lang.Runnable
            public final void run() {
                int i = FirebaseAuth.zzi;
                onVerificationStateChangedCallbacksZza.onVerificationFailed(firebaseException);
            }
        });
    }

    private final Task zzV(FirebaseUser firebaseUser, EmailAuthCredential emailAuthCredential, boolean z) {
        return new zzac(this, z, firebaseUser, emailAuthCredential).zzb(this, this.zzp, z ? this.zzr : this.zzs, "EMAIL_PASSWORD_PROVIDER");
    }

    private final Task zzW(String str, String str2, String str3, FirebaseUser firebaseUser, boolean z) {
        return new zzaa(this, str, z, firebaseUser, str2, str3).zzb(this, str3, this.zzs, "EMAIL_PASSWORD_PROVIDER");
    }

    private final Task zzX(EmailAuthCredential emailAuthCredential, FirebaseUser firebaseUser, boolean z) {
        return new zzab(this, z, firebaseUser, emailAuthCredential).zzb(this, this.zzp, this.zzr, "EMAIL_PASSWORD_PROVIDER");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final PhoneAuthProvider.OnVerificationStateChangedCallbacks zzY(String str, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks) {
        com.google.firebase.auth.internal.zzad zzadVar = this.zzl;
        return (zzadVar.zzd() && str != null && str.equals(zzadVar.zza())) ? new zzk(this, onVerificationStateChangedCallbacks) : onVerificationStateChangedCallbacks;
    }

    private final boolean zzZ(String str) {
        ActionCodeUrl link = ActionCodeUrl.parseLink(str);
        return (link == null || TextUtils.equals(this.zzp, link.zza())) ? false : true;
    }

    public static FirebaseAuth zzv(FirebaseApp firebaseApp, zzaw zzawVar) {
        Preconditions.checkNotNull(firebaseApp, "firebaseApp cannot be null");
        Preconditions.checkNotNull(zzawVar, "tenantConfig cannot be null");
        return ((zzag) Preconditions.checkNotNull(zzag.zzd(firebaseApp))).zzc(zzawVar);
    }

    public void addAuthStateListener(AuthStateListener authStateListener) {
        this.zzb.add(authStateListener);
        this.zzh.execute(new zzv(this, authStateListener));
    }

    public void addIdTokenListener(IdTokenListener idTokenListener) {
        this.zza.add(idTokenListener);
        this.zzh.execute(new zzs(this, idTokenListener));
    }

    public Task<Void> applyActionCode(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzd.zza(this.zzj, str, this.zzp);
    }

    public Task<ActionCodeResult> checkActionCode(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzb(this.zzj, str, this.zzp);
    }

    public Task<Void> confirmPasswordReset(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return this.zzd.zzc(this.zzj, str, str2, this.zzp);
    }

    public Task<AuthResult> createUserWithEmailAndPassword(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return new zzn(this, str, str2).zzb(this, this.zzp, this.zzt, "EMAIL_PASSWORD_PROVIDER");
    }

    @Deprecated
    public Task<SignInMethodQueryResult> fetchSignInMethodsForEmail(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzf(this.zzj, str, this.zzp);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public Task getAccessToken(boolean z) {
        return zzb(this.zzk, z);
    }

    public FirebaseApp getApp() {
        return this.zzj;
    }

    public FirebaseUser getCurrentUser() {
        return this.zzk;
    }

    public String getCustomAuthDomain() {
        return this.zzB;
    }

    public FirebaseAuthSettings getFirebaseAuthSettings() {
        return this.zzl;
    }

    public String getLanguageCode() {
        String str;
        synchronized (this.zzm) {
            str = this.zzn;
        }
        return str;
    }

    public Task<AuthResult> getPendingAuthResult() {
        return this.zzv.zza();
    }

    public String getTenantId() {
        String str;
        synchronized (this.zzo) {
            str = this.zzp;
        }
        return str;
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider, com.google.firebase.internal.InternalTokenProvider
    public String getUid() {
        FirebaseUser firebaseUser = this.zzk;
        if (firebaseUser == null) {
            return null;
        }
        return firebaseUser.getUid();
    }

    public Task<Void> initializeRecaptchaConfig() {
        if (this.zzq == null) {
            this.zzq = new zzbw(this.zzj, this);
        }
        return this.zzq.zzc(this.zzp, false).continueWithTask(new zzz(this));
    }

    public boolean isSignInWithEmailLink(String str) {
        return EmailAuthCredential.zzi(str);
    }

    public void removeAuthStateListener(AuthStateListener authStateListener) {
        this.zzb.remove(authStateListener);
    }

    public void removeIdTokenListener(IdTokenListener idTokenListener) {
        this.zza.remove(idTokenListener);
    }

    public Task<Void> revokeAccessToken(String str) {
        Preconditions.checkNotEmpty(str);
        FirebaseUser currentUser = getCurrentUser();
        Preconditions.checkNotNull(currentUser);
        return currentUser.getIdToken(false).continueWithTask(new zzu(this, str));
    }

    public Task<Void> sendPasswordResetEmail(String str) {
        Preconditions.checkNotEmpty(str);
        return sendPasswordResetEmail(str, null);
    }

    public Task<Void> sendSignInLinkToEmail(String str, ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(actionCodeSettings);
        if (!actionCodeSettings.canHandleCodeInApp()) {
            throw new IllegalArgumentException("You must set canHandleCodeInApp in your ActionCodeSettings to true for Email-Link Sign-in.");
        }
        String str2 = this.zzn;
        if (str2 != null) {
            actionCodeSettings.zzf(str2);
        }
        return new zzp(this, str, actionCodeSettings).zzb(this, this.zzp, this.zzr, "EMAIL_PASSWORD_PROVIDER");
    }

    public void setCustomAuthDomain(String str) {
        Preconditions.checkNotEmpty(str);
        if (str.startsWith("chrome-extension://")) {
            this.zzB = str;
            return;
        }
        try {
            this.zzB = (String) Preconditions.checkNotNull(new URI(str.contains("://") ? str : "http://".concat(String.valueOf(str))).getHost());
        } catch (URISyntaxException e) {
            if (Log.isLoggable("FirebaseAuth", 4)) {
                Log.i("FirebaseAuth", "Error parsing URL: '" + str + "', " + e.getMessage());
            }
            this.zzB = str;
        }
    }

    public Task<Void> setFirebaseUIVersion(String str) {
        return this.zzd.zzB(str);
    }

    public void setLanguageCode(String str) {
        Preconditions.checkNotEmpty(str);
        synchronized (this.zzm) {
            this.zzn = str;
        }
    }

    public void setTenantId(String str) {
        Preconditions.checkNotEmpty(str);
        synchronized (this.zzo) {
            this.zzp = str;
        }
    }

    public Task<AuthResult> signInAnonymously() {
        FirebaseUser firebaseUser = this.zzk;
        if (firebaseUser == null || !firebaseUser.isAnonymous()) {
            return this.zzd.zzC(this.zzj, new zzad(this), this.zzp);
        }
        com.google.firebase.auth.internal.zzae zzaeVar = (com.google.firebase.auth.internal.zzae) this.zzk;
        zzaeVar.zzs(false);
        return Tasks.forResult(new com.google.firebase.auth.internal.zzy(zzaeVar));
    }

    public Task<AuthResult> signInWithCredential(AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            if (authCredentialZza instanceof PhoneAuthCredential) {
                return this.zzd.zzH(this.zzj, (PhoneAuthCredential) authCredentialZza, this.zzp, new zzad(this));
            }
            return this.zzd.zzD(this.zzj, authCredentialZza, this.zzp, new zzad(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if (emailAuthCredential.zzg()) {
            return zzZ(Preconditions.checkNotEmpty(emailAuthCredential.zzf())) ? Tasks.forException(zzaib.zza(new Status(17072))) : zzX(emailAuthCredential, null, false);
        }
        return zzW(emailAuthCredential.zzd(), (String) Preconditions.checkNotNull(emailAuthCredential.zze()), this.zzp, null, false);
    }

    public Task<AuthResult> signInWithCustomToken(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzE(this.zzj, str, this.zzp, new zzad(this));
    }

    public Task<AuthResult> signInWithEmailAndPassword(String str, String str2) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        return zzW(str, str2, this.zzp, null, false);
    }

    public Task<AuthResult> signInWithEmailLink(String str, String str2) {
        return signInWithCredential(EmailAuthProvider.getCredentialWithLink(str, str2));
    }

    public void signOut() {
        zzI();
        zzce zzceVar = this.zzy;
        if (zzceVar != null) {
            zzceVar.zzc();
        }
    }

    public Task<AuthResult> startActivityForSignInWithProvider(Activity activity, FederatedAuthProvider federatedAuthProvider) {
        Preconditions.checkNotNull(federatedAuthProvider);
        Preconditions.checkNotNull(activity);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzci zzciVar = this.zzv;
        if (!zzciVar.zzi(activity, taskCompletionSource, this)) {
            return Tasks.forException(zzaib.zza(new Status(17057)));
        }
        zzciVar.zzg(activity.getApplicationContext(), this);
        federatedAuthProvider.zzc(activity);
        return taskCompletionSource.getTask();
    }

    public void useAppLanguage() {
        synchronized (this.zzm) {
            this.zzn = zzair.zza();
        }
    }

    public void useEmulator(String str, int i) {
        Preconditions.checkNotEmpty(str);
        boolean z = false;
        if (i >= 0 && i <= 65535) {
            z = true;
        }
        Preconditions.checkArgument(z, "Port number must be in the range 0-65535");
        zzajz.zzg(this.zzj, str, i);
    }

    public Task<String> verifyPasswordResetCode(String str) {
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzS(this.zzj, str, this.zzp);
    }

    public final synchronized zzbw zzA() {
        return this.zzq;
    }

    public final synchronized zzce zzB() {
        return zzC(this);
    }

    public final Provider zzD() {
        return this.zzx;
    }

    public final Executor zzG() {
        return this.zzz;
    }

    public final Executor zzH() {
        return this.zzA;
    }

    public void zzI() {
        zzcb zzcbVar = this.zzg;
        Preconditions.checkNotNull(zzcbVar);
        FirebaseUser firebaseUser = this.zzk;
        if (firebaseUser != null) {
            zzcbVar.zzd(firebaseUser);
            this.zzk = null;
        }
        zzcbVar.zzc();
        zzK(null);
        zzJ(null);
    }

    public void zzJ(FirebaseUser firebaseUser) {
        zzN(this, null);
    }

    public void zzK(FirebaseUser firebaseUser) {
        zzO(this, null);
    }

    protected void zzL() {
        zzalh zzalhVarZzb;
        zzcb zzcbVar = this.zzg;
        FirebaseUser firebaseUserZza = zzcbVar.zza();
        this.zzk = firebaseUserZza;
        if (firebaseUserZza != null && (zzalhVarZzb = zzcbVar.zzb(firebaseUserZza)) != null) {
            zzP(this, this.zzk, zzalhVarZzb, false, false);
        }
        this.zzv.zze(this);
    }

    public final synchronized void zzM(zzbw zzbwVar) {
        this.zzq = zzbwVar;
    }

    public final void zzQ(PhoneAuthOptions phoneAuthOptions) {
        String strCheckNotEmpty;
        String phoneNumber;
        if (!phoneAuthOptions.zzo()) {
            FirebaseAuth firebaseAuthZzb = phoneAuthOptions.zzb();
            String strCheckNotEmpty2 = Preconditions.checkNotEmpty(phoneAuthOptions.zzh());
            if (phoneAuthOptions.zzd() == null && zzajp.zzd(strCheckNotEmpty2, phoneAuthOptions.zze(), phoneAuthOptions.zza(), phoneAuthOptions.zzi())) {
                return;
            }
            firebaseAuthZzb.zzw.zza(firebaseAuthZzb, strCheckNotEmpty2, phoneAuthOptions.zza(), firebaseAuthZzb.zzT(), phoneAuthOptions.zzl(), phoneAuthOptions.zzn(), firebaseAuthZzb.zzu).addOnCompleteListener(new zzi(firebaseAuthZzb, phoneAuthOptions, strCheckNotEmpty2));
            return;
        }
        FirebaseAuth firebaseAuthZzb2 = phoneAuthOptions.zzb();
        com.google.firebase.auth.internal.zzan zzanVar = (com.google.firebase.auth.internal.zzan) Preconditions.checkNotNull(phoneAuthOptions.zzc());
        if (zzanVar.zzf()) {
            phoneNumber = Preconditions.checkNotEmpty(phoneAuthOptions.zzh());
            strCheckNotEmpty = phoneNumber;
        } else {
            PhoneMultiFactorInfo phoneMultiFactorInfo = (PhoneMultiFactorInfo) Preconditions.checkNotNull(phoneAuthOptions.zzf());
            strCheckNotEmpty = Preconditions.checkNotEmpty(phoneMultiFactorInfo.getUid());
            phoneNumber = phoneMultiFactorInfo.getPhoneNumber();
        }
        if (phoneAuthOptions.zzd() == null || !zzajp.zzd(strCheckNotEmpty, phoneAuthOptions.zze(), phoneAuthOptions.zza(), phoneAuthOptions.zzi())) {
            firebaseAuthZzb2.zzw.zza(firebaseAuthZzb2, phoneNumber, phoneAuthOptions.zza(), firebaseAuthZzb2.zzT(), phoneAuthOptions.zzl(), phoneAuthOptions.zzn(), zzanVar.zzf() ? firebaseAuthZzb2.zze : firebaseAuthZzb2.zzf).addOnCompleteListener(new zzj(firebaseAuthZzb2, phoneAuthOptions, strCheckNotEmpty));
        }
    }

    public final void zzR(PhoneAuthOptions phoneAuthOptions, com.google.firebase.auth.internal.zzj zzjVar) {
        PhoneAuthOptions phoneAuthOptions2;
        long jLongValue = phoneAuthOptions.zzg().longValue();
        if (jLongValue < 0 || jLongValue > 120) {
            throw new IllegalArgumentException("We only support 0-120 seconds for sms-auto-retrieval timeout");
        }
        String strCheckNotEmpty = Preconditions.checkNotEmpty(phoneAuthOptions.zzh());
        String strZzc = zzjVar.zzc();
        String strZzb = zzjVar.zzb();
        String strZzd = zzjVar.zzd();
        if (com.google.android.gms.internal.p002firebaseauthapi.zzx.zzd(strZzc) && zzA() != null && zzA().zze("PHONE_PROVIDER")) {
            strZzc = "NO_RECAPTCHA";
        }
        String str = strZzc;
        zzalv zzalvVar = new zzalv(strCheckNotEmpty, jLongValue, phoneAuthOptions.zzd() != null, this.zzn, this.zzp, strZzd, strZzb, str, zzT());
        PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacksZzY = zzY(strCheckNotEmpty, phoneAuthOptions.zze());
        if (TextUtils.isEmpty(zzjVar.zzd())) {
            com.google.firebase.auth.internal.zzi zziVarZza = com.google.firebase.auth.internal.zzj.zza();
            zziVarZza.zzc(strZzd);
            zziVarZza.zzb(str);
            zziVarZza.zza(strZzb);
            phoneAuthOptions2 = phoneAuthOptions;
            onVerificationStateChangedCallbacksZzY = zzy(phoneAuthOptions2, onVerificationStateChangedCallbacksZzY, zziVarZza.zzd());
        } else {
            phoneAuthOptions2 = phoneAuthOptions;
        }
        this.zzd.zzU(this.zzj, zzalvVar, onVerificationStateChangedCallbacksZzY, phoneAuthOptions2.zza(), phoneAuthOptions2.zzi());
    }

    public boolean zzS() {
        return getCurrentUser() != null;
    }

    final boolean zzT() {
        return zzaig.zza(getApp().getApplicationContext());
    }

    public final Task zza(FirebaseUser firebaseUser, MultiFactorAssertion multiFactorAssertion, String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(multiFactorAssertion);
        if (multiFactorAssertion instanceof PhoneMultiFactorAssertion) {
            return this.zzd.zzg(this.zzj, (PhoneMultiFactorAssertion) multiFactorAssertion, firebaseUser, str, new zzad(this));
        }
        return multiFactorAssertion instanceof TotpMultiFactorAssertion ? this.zzd.zzh(this.zzj, (TotpMultiFactorAssertion) multiFactorAssertion, firebaseUser, str, this.zzp, new zzad(this)) : Tasks.forException(zzaib.zza(new Status(FirebaseError.ERROR_INTERNAL_ERROR)));
    }

    public final Task zzb(FirebaseUser firebaseUser, boolean z) {
        if (firebaseUser == null) {
            return Tasks.forException(zzaib.zza(new Status(FirebaseError.ERROR_NO_SIGNED_IN_USER)));
        }
        zzalh zzalhVarZzd = firebaseUser.zzd();
        return (!zzalhVarZzd.zzj() || z) ? this.zzd.zzk(this.zzj, firebaseUser, zzalhVarZzd.zzf(), new zzy(this)) : Tasks.forResult(zzbh.zza(zzalhVarZzd.zze()));
    }

    public final Task zzc() {
        return this.zzd.zzl();
    }

    public final Task zzd(String str) {
        return this.zzd.zzm(this.zzp, "RECAPTCHA_ENTERPRISE");
    }

    public final Task zze(FirebaseUser firebaseUser, AuthCredential authCredential) {
        Preconditions.checkNotNull(authCredential);
        Preconditions.checkNotNull(firebaseUser);
        return authCredential instanceof EmailAuthCredential ? new zzm(this, firebaseUser, (EmailAuthCredential) authCredential.zza()).zzb(this, firebaseUser.getTenantId(), this.zzt, "EMAIL_PASSWORD_PROVIDER") : this.zzd.zzn(this.zzj, firebaseUser, authCredential.zza(), null, new zzae(this));
    }

    public final Task zzf(FirebaseUser firebaseUser, AuthCredential authCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            boolean z = authCredentialZza instanceof PhoneAuthCredential;
            zzahx zzahxVar = this.zzd;
            return z ? zzahxVar.zzu(this.zzj, firebaseUser, (PhoneAuthCredential) authCredentialZza, this.zzp, new zzae(this)) : zzahxVar.zzo(this.zzj, firebaseUser, authCredentialZza, firebaseUser.getTenantId(), new zzae(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if ("password".equals(emailAuthCredential.getSignInMethod())) {
            return zzV(firebaseUser, emailAuthCredential, false);
        }
        return zzZ(Preconditions.checkNotEmpty(emailAuthCredential.zzf())) ? Tasks.forException(zzaib.zza(new Status(17072))) : zzV(firebaseUser, emailAuthCredential, true);
    }

    public final Task zzg(FirebaseUser firebaseUser, AuthCredential authCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(authCredential);
        AuthCredential authCredentialZza = authCredential.zza();
        if (!(authCredentialZza instanceof EmailAuthCredential)) {
            boolean z = authCredentialZza instanceof PhoneAuthCredential;
            zzahx zzahxVar = this.zzd;
            return z ? zzahxVar.zzv(this.zzj, firebaseUser, (PhoneAuthCredential) authCredentialZza, this.zzp, new zzae(this)) : zzahxVar.zzp(this.zzj, firebaseUser, authCredentialZza, firebaseUser.getTenantId(), new zzae(this));
        }
        EmailAuthCredential emailAuthCredential = (EmailAuthCredential) authCredentialZza;
        if ("password".equals(emailAuthCredential.getSignInMethod())) {
            return zzW(emailAuthCredential.zzd(), Preconditions.checkNotEmpty(emailAuthCredential.zze()), firebaseUser.getTenantId(), firebaseUser, true);
        }
        return zzZ(Preconditions.checkNotEmpty(emailAuthCredential.zzf())) ? Tasks.forException(zzaib.zza(new Status(17072))) : zzX(emailAuthCredential, firebaseUser, true);
    }

    public final Task zzh(FirebaseUser firebaseUser, zzcg zzcgVar) {
        Preconditions.checkNotNull(firebaseUser);
        return this.zzd.zzw(this.zzj, firebaseUser, zzcgVar);
    }

    public final Task zzi(MultiFactorAssertion multiFactorAssertion, com.google.firebase.auth.internal.zzan zzanVar, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(multiFactorAssertion);
        Preconditions.checkNotNull(zzanVar);
        if (multiFactorAssertion instanceof PhoneMultiFactorAssertion) {
            return this.zzd.zzi(this.zzj, firebaseUser, (PhoneMultiFactorAssertion) multiFactorAssertion, Preconditions.checkNotEmpty(zzanVar.zze()), new zzad(this));
        }
        if (multiFactorAssertion instanceof TotpMultiFactorAssertion) {
            return this.zzd.zzj(this.zzj, firebaseUser, (TotpMultiFactorAssertion) multiFactorAssertion, Preconditions.checkNotEmpty(zzanVar.zze()), this.zzp, new zzad(this));
        }
        throw new IllegalArgumentException("multiFactorAssertion must be either PhoneMultiFactorAssertion or TotpMultiFactorAssertion.");
    }

    public final Task zzj(ActionCodeSettings actionCodeSettings, String str) {
        Preconditions.checkNotEmpty(str);
        if (this.zzn != null) {
            if (actionCodeSettings == null) {
                actionCodeSettings = ActionCodeSettings.zzb();
            }
            actionCodeSettings.zzf(this.zzn);
        }
        return this.zzd.zzy(this.zzj, actionCodeSettings, str);
    }

    public final Task zzk(Activity activity, FederatedAuthProvider federatedAuthProvider, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(federatedAuthProvider);
        Preconditions.checkNotNull(firebaseUser);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzci zzciVar = this.zzv;
        if (!zzciVar.zzj(activity, taskCompletionSource, this, firebaseUser)) {
            return Tasks.forException(zzaib.zza(new Status(17057)));
        }
        zzciVar.zzh(activity.getApplicationContext(), this, firebaseUser);
        federatedAuthProvider.zza(activity);
        return taskCompletionSource.getTask();
    }

    public final Task zzl(Activity activity, FederatedAuthProvider federatedAuthProvider, FirebaseUser firebaseUser) {
        Preconditions.checkNotNull(activity);
        Preconditions.checkNotNull(federatedAuthProvider);
        Preconditions.checkNotNull(firebaseUser);
        TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
        zzci zzciVar = this.zzv;
        if (!zzciVar.zzj(activity, taskCompletionSource, this, firebaseUser)) {
            return Tasks.forException(zzaib.zza(new Status(17057)));
        }
        zzciVar.zzh(activity.getApplicationContext(), this, firebaseUser);
        federatedAuthProvider.zzb(activity);
        return taskCompletionSource.getTask();
    }

    public final Task zzm(com.google.firebase.auth.internal.zzan zzanVar) {
        Preconditions.checkNotNull(zzanVar);
        return this.zzd.zzJ(zzanVar, this.zzp).continueWithTask(new zzt(this));
    }

    public final Task zzn(FirebaseUser firebaseUser, String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzL(this.zzj, firebaseUser, str, this.zzp, new zzae(this)).continueWithTask(new zzq(this));
    }

    public final Task zzo(FirebaseUser firebaseUser, String str) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotNull(firebaseUser);
        return this.zzd.zzM(this.zzj, firebaseUser, str, new zzae(this));
    }

    public final Task zzp(FirebaseUser firebaseUser, String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzN(this.zzj, firebaseUser, str, new zzae(this));
    }

    public final Task zzq(FirebaseUser firebaseUser, String str) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotEmpty(str);
        return this.zzd.zzO(this.zzj, firebaseUser, str, new zzae(this));
    }

    public final Task zzr(FirebaseUser firebaseUser, PhoneAuthCredential phoneAuthCredential) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(phoneAuthCredential);
        return this.zzd.zzP(this.zzj, firebaseUser, phoneAuthCredential.clone(), new zzae(this));
    }

    public final Task zzs(FirebaseUser firebaseUser, UserProfileChangeRequest userProfileChangeRequest) {
        Preconditions.checkNotNull(firebaseUser);
        Preconditions.checkNotNull(userProfileChangeRequest);
        return this.zzd.zzQ(this.zzj, firebaseUser, userProfileChangeRequest, new zzae(this));
    }

    public final Task zzt(String str, String str2, ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        Preconditions.checkNotEmpty(str2);
        if (actionCodeSettings == null) {
            actionCodeSettings = ActionCodeSettings.zzb();
        }
        String str3 = this.zzn;
        if (str3 != null) {
            actionCodeSettings.zzf(str3);
        }
        return this.zzd.zzR(str, str2, actionCodeSettings);
    }

    final PhoneAuthProvider.OnVerificationStateChangedCallbacks zzy(PhoneAuthOptions phoneAuthOptions, PhoneAuthProvider.OnVerificationStateChangedCallbacks onVerificationStateChangedCallbacks, com.google.firebase.auth.internal.zzj zzjVar) {
        return phoneAuthOptions.zzl() ? onVerificationStateChangedCallbacks : new zzl(this, phoneAuthOptions, zzjVar, onVerificationStateChangedCallbacks);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider
    public void removeIdTokenListener(com.google.firebase.auth.internal.IdTokenListener idTokenListener) {
        Preconditions.checkNotNull(idTokenListener);
        List list = this.zzc;
        list.remove(idTokenListener);
        zzB().zzd(list.size());
    }

    public Task<Void> updateCurrentUser(FirebaseUser firebaseUser) {
        String str;
        if (firebaseUser == null) {
            throw new IllegalArgumentException("Cannot update current user with null user!");
        }
        String tenantId = firebaseUser.getTenantId();
        if ((tenantId != null && !tenantId.equals(this.zzp)) || ((str = this.zzp) != null && !str.equals(tenantId))) {
            return Tasks.forException(zzaib.zza(new Status(17072)));
        }
        String apiKey = firebaseUser.zza().getOptions().getApiKey();
        FirebaseApp firebaseApp = this.zzj;
        String apiKey2 = firebaseApp.getOptions().getApiKey();
        if (!firebaseUser.zzd().zzj() || !apiKey2.equals(apiKey)) {
            return zzh(firebaseUser, new zzaf(this));
        }
        zzP(this, com.google.firebase.auth.internal.zzae.zzm(firebaseApp, firebaseUser), firebaseUser.zzd(), true, false);
        return Tasks.forResult(null);
    }

    @Override // com.google.firebase.auth.internal.InternalAuthProvider
    public void addIdTokenListener(com.google.firebase.auth.internal.IdTokenListener idTokenListener) {
        Preconditions.checkNotNull(idTokenListener);
        List list = this.zzc;
        list.add(idTokenListener);
        zzB().zzd(list.size());
    }

    public Task<Void> sendPasswordResetEmail(String str, ActionCodeSettings actionCodeSettings) {
        Preconditions.checkNotEmpty(str);
        if (actionCodeSettings == null) {
            actionCodeSettings = ActionCodeSettings.zzb();
        }
        String str2 = this.zzn;
        if (str2 != null) {
            actionCodeSettings.zzf(str2);
        }
        actionCodeSettings.zzg(1);
        return new zzo(this, str, actionCodeSettings).zzb(this, this.zzp, this.zzr, "EMAIL_PASSWORD_PROVIDER");
    }

    public static FirebaseAuth getInstance(FirebaseApp firebaseApp) {
        return ((zzag) Preconditions.checkNotNull(zzag.zzd(firebaseApp))).zzb();
    }
}
