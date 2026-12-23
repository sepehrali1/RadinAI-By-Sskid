package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzaoo;
import com.google.android.gms.internal.p002firebaseauthapi.zzaot;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzaot<MessageT extends zzaot<MessageT, BuilderT>, BuilderT extends zzaoo<MessageT, BuilderT>> extends zzana<MessageT, BuilderT> {
    private static final ConcurrentMap zza = new ConcurrentHashMap();
    private int zzd = -1;
    protected zzaqp zzc = zzaqp.zzc();

    protected static zzaot zzA(zzaot zzaotVar, InputStream inputStream, zzaof zzaofVar) throws zzape {
        int i = zzant.zze;
        zzaot zzaotVarZzC = zzC(zzaotVar, new zzanr(inputStream, 4096, null), zzaofVar);
        zzb(zzaotVarZzC);
        return zzaotVarZzC;
    }

    protected static zzaot zzB(zzaot zzaotVar, byte[] bArr, zzaof zzaofVar) throws zzape {
        zzaot zzaotVarZzc = zzc(zzaotVar, bArr, 0, bArr.length, zzaofVar);
        zzb(zzaotVarZzc);
        return zzaotVarZzc;
    }

    static zzaot zzC(zzaot zzaotVar, zzant zzantVar, zzaof zzaofVar) throws zzape {
        zzaot zzaotVarZzy = zzaotVar.zzy();
        try {
            zzaqb zzaqbVarZzb = zzapy.zza().zzb(zzaotVarZzy.getClass());
            zzaqbVarZzb.zzh(zzaotVarZzy, zzanu.zzq(zzantVar), zzaofVar);
            zzaqbVarZzb.zzf(zzaotVarZzy);
            return zzaotVarZzy;
        } catch (zzape e) {
            if (e.zzb()) {
                throw new zzape(e);
            }
            throw e;
        } catch (zzaqn e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzape) {
                throw ((zzape) e3.getCause());
            }
            throw new zzape(e3);
        } catch (RuntimeException e4) {
            if (e4.getCause() instanceof zzape) {
                throw ((zzape) e4.getCause());
            }
            throw e4;
        }
    }

    protected static zzaox zzD() {
        return zzapz.zze();
    }

    protected static zzaox zzE(zzaox zzaoxVar) {
        int size = zzaoxVar.size();
        return zzaoxVar.zzd(size + size);
    }

    public static <T extends zzaot<T, ?>> zzapx<T> zzG(Class<T> cls) {
        ConcurrentMap concurrentMap = zza;
        Object obj = concurrentMap.get(cls);
        if (obj == null) {
            zzw(cls);
            obj = concurrentMap.get(cls);
        }
        if (obj == null) {
            throw new IllegalStateException("Default instance cannot be null.");
        }
        if (obj instanceof zzapx) {
            return (zzapx) obj;
        }
        zzaop zzaopVar = new zzaop((zzaot) obj);
        return concurrentMap.replace(cls, obj, zzaopVar) ? zzaopVar : (zzapx) concurrentMap.get(cls);
    }

    static Object zzH(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e);
        } catch (InvocationTargetException e2) {
            Throwable cause = e2.getCause();
            if (cause instanceof RuntimeException) {
                throw ((RuntimeException) cause);
            }
            if (cause instanceof Error) {
                throw ((Error) cause);
            }
            throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
        }
    }

    protected static Object zzI(zzapq zzapqVar, String str, Object[] objArr) {
        return new zzaqa(zzapqVar, str, objArr);
    }

    protected static void zzL(Class cls, zzaot zzaotVar) {
        zzaotVar.zzK();
        zza.put(cls, zzaotVar);
    }

    private final int zza(zzaqb zzaqbVar) {
        if (zzaqbVar != null) {
            return zzaqbVar.zza(this);
        }
        return zzapy.zza().zzb(getClass()).zza(this);
    }

    private static zzaot zzb(zzaot zzaotVar) throws zzape {
        if (zzaotVar == null || zzd(zzaotVar, true)) {
            return zzaotVar;
        }
        throw new zzaqn(zzaotVar).zza();
    }

    private static zzaot zzc(zzaot zzaotVar, byte[] bArr, int i, int i2, zzaof zzaofVar) throws zzape {
        if (i2 == 0) {
            return zzaotVar;
        }
        zzaot zzaotVarZzy = zzaotVar.zzy();
        try {
            zzaqb zzaqbVarZzb = zzapy.zza().zzb(zzaotVarZzy.getClass());
            zzaqbVarZzb.zzi(zzaotVarZzy, bArr, 0, i2, new zzane(zzaofVar));
            zzaqbVarZzb.zzf(zzaotVarZzy);
            return zzaotVarZzy;
        } catch (zzape e) {
            if (e.zzb()) {
                throw new zzape(e);
            }
            throw e;
        } catch (zzaqn e2) {
            throw e2.zza();
        } catch (IOException e3) {
            if (e3.getCause() instanceof zzape) {
                throw ((zzape) e3.getCause());
            }
            throw new zzape(e3);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean zzd(zzaot zzaotVar, boolean z) {
        Object objZzi = zzaotVar.zzi(1, null, null);
        if (objZzi == null) {
            return true;
        }
        if (objZzi instanceof Byte) {
            byte bByteValue = ((Byte) objZzi).byteValue();
            if (bByteValue == 1) {
                return true;
            }
            if (bByteValue == 0) {
                return false;
            }
        }
        boolean zZzl = zzapy.zza().zzb(zzaotVar.getClass()).zzl(zzaotVar);
        if (z) {
            zzaotVar.zzi(2, true != zZzl ? null : zzaotVar, null);
        }
        return zZzl;
    }

    static <T extends zzaot> T zzw(Class<T> cls) {
        ConcurrentMap concurrentMap = zza;
        Object objZzR = concurrentMap.get(cls);
        if (objZzR == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                objZzR = concurrentMap.get(cls);
            } catch (ClassNotFoundException e) {
                throw new IllegalStateException("Class initialization cannot fail.", e);
            }
        }
        if (objZzR == null) {
            objZzR = ((zzaot) zzaqv.zze(cls)).zzR();
            if (objZzR == null) {
                throw new IllegalStateException();
            }
            concurrentMap.put(cls, objZzR);
        }
        return objZzR instanceof zzaot ? (T) objZzR : (T) ((zzaop) objZzR).zza;
    }

    protected static zzaot zzz(zzaot zzaotVar, zzanp zzanpVar, zzaof zzaofVar) throws zzape {
        zzant zzantVarZzf = zzanpVar.zzf();
        zzaot zzaotVarZzC = zzC(zzaotVar, zzantVarZzf, zzaofVar);
        zzantVarZzf.zzy(0);
        zzb(zzaotVarZzC);
        return zzaotVarZzC;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzapy.zza().zzb(getClass()).zzk(this, (zzaot) obj);
    }

    public final int hashCode() {
        if (zzP()) {
            return zzr();
        }
        int i = this.zzb;
        if (i != 0) {
            return i;
        }
        int iZzr = zzr();
        this.zzb = iZzr;
        return iZzr;
    }

    public final String toString() {
        return zzaps.zza(this, super.toString());
    }

    protected final void zzJ() {
        zzapy.zza().zzb(getClass()).zzf(this);
        zzK();
    }

    final void zzK() {
        this.zzd &= Integer.MAX_VALUE;
    }

    final void zzM(int i) {
        if (i >= 0) {
            this.zzd = i | (this.zzd & Integer.MIN_VALUE);
        } else {
            throw new IllegalStateException("serialized size must be non-negative, was " + i);
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapq
    public final void zzN(zzaoa zzaoaVar) throws IOException {
        zzapy.zza().zzb(getClass()).zzj(this, zzaob.zza(zzaoaVar));
    }

    final boolean zzP() {
        return this.zzd < 0;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapr
    public final boolean zzQ() {
        return zzd(this, true);
    }

    protected abstract Object zzi(int i, Object obj, Object obj2);

    final int zzr() {
        return zzapy.zza().zzb(getClass()).zzb(this);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapq
    public final int zzs() {
        return zzn(null);
    }

    protected final zzaoo zzt() {
        return (zzaoo) zzi(5, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapq
    /* JADX INFO: renamed from: zzu, reason: merged with bridge method [inline-methods] */
    public final zzaoo zzF() {
        return (zzaoo) zzi(5, null, null);
    }

    public final zzaoo zzv() {
        zzaoo zzaooVar = (zzaoo) zzi(5, null, null);
        zzaooVar.zzg(this);
        return zzaooVar;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapr
    /* JADX INFO: renamed from: zzx, reason: merged with bridge method [inline-methods] */
    public final zzaot zzR() {
        return (zzaot) zzi(6, null, null);
    }

    final zzaot zzy() {
        return (zzaot) zzi(4, null, null);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzana
    final int zzn(zzaqb zzaqbVar) {
        if (zzP()) {
            int iZza = zza(zzaqbVar);
            if (iZza >= 0) {
                return iZza;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + iZza);
        }
        int i = this.zzd & Integer.MAX_VALUE;
        if (i != Integer.MAX_VALUE) {
            return i;
        }
        int iZza2 = zza(zzaqbVar);
        zzM(iZza2);
        return iZza2;
    }
}
