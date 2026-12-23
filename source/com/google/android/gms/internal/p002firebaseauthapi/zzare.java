package com.google.android.gms.internal.p002firebaseauthapi;

import java.lang.reflect.Method;
import java.util.logging.Logger;
import javax.annotation.Nullable;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzare {
    public static final /* synthetic */ int zza = 0;
    private static final Logger zzb = Logger.getLogger(zzare.class.getName());
    private static final ThreadLocal zzc;

    static {
        zzaqk zzaqkVarZzc = zzaqm.zzc();
        zzaqkVarZzc.zzb(-62135596800L);
        zzaqkVarZzc.zza(0);
        zzaqk zzaqkVarZzc2 = zzaqm.zzc();
        zzaqkVarZzc2.zzb(253402300799L);
        zzaqkVarZzc2.zza(999999999);
        zzaqk zzaqkVarZzc3 = zzaqm.zzc();
        zzaqkVarZzc3.zzb(0L);
        zzaqkVarZzc3.zza(0);
        zzc = new zzard();
        zzc("now");
        zzc("getEpochSecond");
        zzc("getNano");
    }

    private zzare() {
    }

    public static zzaqm zza(zzaqm zzaqmVar) {
        long jZzb = zzaqmVar.zzb();
        boolean zZzd = zzd(jZzb);
        int iZza = zzaqmVar.zza();
        if (zZzd && iZza >= 0 && iZza < 1000000000) {
            return zzaqmVar;
        }
        throw new IllegalArgumentException("Timestamp is not valid. See proto definition for valid values. Seconds (" + jZzb + ") must be in range [-62,135,596,800, +253,402,300,799]. Nanos (" + iZza + ") must be in range [0, +999,999,999].");
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r0v29 ??, new type: boolean
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    public static com.google.android.gms.internal.p002firebaseauthapi.zzaqm zzb(java.lang.String r17) throws java.text.ParseException {
        /*
            Method dump skipped, instruction units count: 525
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzare.zzb(java.lang.String):com.google.android.gms.internal.firebase-auth-api.zzaqm");
    }

    @Nullable
    private static Method zzc(String str) {
        try {
            return Class.forName("java.time.Instant").getMethod(str, new Class[0]);
        } catch (Exception unused) {
            return null;
        }
    }

    private static boolean zzd(long j) {
        return j >= -62135596800L && j <= 253402300799L;
    }
}
