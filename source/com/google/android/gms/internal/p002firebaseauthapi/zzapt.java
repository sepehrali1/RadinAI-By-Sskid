package com.google.android.gms.internal.p002firebaseauthapi;

import androidx.compose.runtime.composer.linkbuffer.GroupFlagsKt;
import androidx.compose.ui.spatial.RectListKt;
import androidx.compose.ui.tooling.preview.AndroidUiModes;
import com.google.android.gms.fido.u2f.api.common.RegisterRequest;
import com.google.firebase.firestore.index.FirestoreIndexValueWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import sun.misc.Unsafe;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzapt<T> implements zzaqb<T> {
    private static final int[] zza = new int[0];
    private static final Unsafe zzb = zzaqv.zzg();
    private final int[] zzc;
    private final Object[] zzd;
    private final int zze;
    private final int zzf;
    private final zzapq zzg;
    private final boolean zzh;
    private final boolean zzi;
    private final int[] zzj;
    private final int zzk;
    private final int zzl;
    private final zzaqo zzm;
    private final zzaog zzn;

    private zzapt(int[] iArr, Object[] objArr, int i, int i2, zzapq zzapqVar, boolean z, int[] iArr2, int i3, int i4, zzapv zzapvVar, zzaph zzaphVar, zzaqo zzaqoVar, zzaog zzaogVar, zzapm zzapmVar) {
        this.zzc = iArr;
        this.zzd = objArr;
        this.zze = i;
        this.zzf = i2;
        this.zzi = zzapqVar instanceof zzaot;
        boolean z2 = false;
        if (zzaogVar != null && (zzapqVar instanceof zzaoq)) {
            z2 = true;
        }
        this.zzh = z2;
        this.zzj = iArr2;
        this.zzk = i3;
        this.zzl = i4;
        this.zzm = zzaqoVar;
        this.zzn = zzaogVar;
        this.zzg = zzapqVar;
    }

    private static void zzA(Object obj) {
        if (!zzN(obj)) {
            throw new IllegalArgumentException("Mutating immutable message: ".concat(String.valueOf(String.valueOf(obj))));
        }
    }

    private final void zzB(Object obj, Object obj2, int i) {
        if (zzK(obj2, i)) {
            int iZzr = zzr(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzr;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + this.zzc[i] + " is present but null: " + obj2.toString());
            }
            zzaqb zzaqbVarZzu = zzu(i);
            if (!zzK(obj, i)) {
                if (zzN(object)) {
                    Object objZze = zzaqbVarZzu.zze();
                    zzaqbVarZzu.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzE(obj, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzN(object2)) {
                Object objZze2 = zzaqbVarZzu.zze();
                zzaqbVarZzu.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaqbVarZzu.zzg(object2, object);
        }
    }

    private final void zzC(Object obj, Object obj2, int i) {
        int[] iArr = this.zzc;
        int i2 = iArr[i];
        if (zzP(obj2, i2, i)) {
            int iZzr = zzr(i) & 1048575;
            Unsafe unsafe = zzb;
            long j = iZzr;
            Object object = unsafe.getObject(obj2, j);
            if (object == null) {
                throw new IllegalStateException("Source subfield " + iArr[i] + " is present but null: " + obj2.toString());
            }
            zzaqb zzaqbVarZzu = zzu(i);
            if (!zzP(obj, i2, i)) {
                if (zzN(object)) {
                    Object objZze = zzaqbVarZzu.zze();
                    zzaqbVarZzu.zzg(objZze, object);
                    unsafe.putObject(obj, j, objZze);
                } else {
                    unsafe.putObject(obj, j, object);
                }
                zzF(obj, i2, i);
                return;
            }
            Object object2 = unsafe.getObject(obj, j);
            if (!zzN(object2)) {
                Object objZze2 = zzaqbVarZzu.zze();
                zzaqbVarZzu.zzg(objZze2, object2);
                unsafe.putObject(obj, j, objZze2);
                object2 = objZze2;
            }
            zzaqbVarZzu.zzg(object2, object);
        }
    }

    private final void zzD(Object obj, int i, zzanu zzanuVar) throws IOException {
        long j = i & 1048575;
        if (zzJ(i)) {
            zzaqv.zzp(obj, j, zzanuVar.zzs());
        } else if (this.zzi) {
            zzaqv.zzp(obj, j, zzanuVar.zzr());
        } else {
            zzaqv.zzp(obj, j, zzanuVar.zzp());
        }
    }

    private final void zzE(Object obj, int i) {
        int iZzp = zzp(i);
        long j = 1048575 & iZzp;
        if (j == 1048575) {
            return;
        }
        zzaqv.zzn(obj, j, (1 << (iZzp >>> 20)) | zzaqv.zzc(obj, j));
    }

    private final void zzF(Object obj, int i, int i2) {
        zzaqv.zzn(obj, zzp(i2) & 1048575, i);
    }

    private final void zzG(Object obj, int i, Object obj2) {
        zzb.putObject(obj, zzr(i) & 1048575, obj2);
        zzE(obj, i);
    }

    private final void zzH(Object obj, int i, int i2, Object obj2) {
        zzb.putObject(obj, zzr(i2) & 1048575, obj2);
        zzF(obj, i, i2);
    }

    private final boolean zzI(Object obj, Object obj2, int i) {
        return zzK(obj, i) == zzK(obj2, i);
    }

    private static boolean zzJ(int i) {
        return (i & GroupFlagsKt.HasMovableContentFlag) != 0;
    }

    private final boolean zzK(Object obj, int i) {
        int iZzp = zzp(i);
        long j = iZzp & 1048575;
        if (j != 1048575) {
            return ((1 << (iZzp >>> 20)) & zzaqv.zzc(obj, j)) != 0;
        }
        int iZzr = zzr(i);
        long j2 = iZzr & 1048575;
        switch ((iZzr >>> 20) & 255) {
            case 0:
                return Double.doubleToRawLongBits(zzaqv.zza(obj, j2)) != 0;
            case 1:
                return Float.floatToRawIntBits(zzaqv.zzb(obj, j2)) != 0;
            case 2:
                return zzaqv.zzd(obj, j2) != 0;
            case 3:
                return zzaqv.zzd(obj, j2) != 0;
            case 4:
                return zzaqv.zzc(obj, j2) != 0;
            case 5:
                return zzaqv.zzd(obj, j2) != 0;
            case 6:
                return zzaqv.zzc(obj, j2) != 0;
            case 7:
                return zzaqv.zzt(obj, j2);
            case 8:
                Object objZzf = zzaqv.zzf(obj, j2);
                if (objZzf instanceof String) {
                    return !((String) objZzf).isEmpty();
                }
                if (objZzf instanceof zzanp) {
                    return !zzanp.zza.equals(objZzf);
                }
                return zzQ();
            case 9:
                return zzaqv.zzf(obj, j2) != null;
            case 10:
                return !zzanp.zza.equals(zzaqv.zzf(obj, j2));
            case 11:
                return zzaqv.zzc(obj, j2) != 0;
            case 12:
                return zzaqv.zzc(obj, j2) != 0;
            case 13:
                return zzaqv.zzc(obj, j2) != 0;
            case 14:
                return zzaqv.zzd(obj, j2) != 0;
            case 15:
                return zzaqv.zzc(obj, j2) != 0;
            case 16:
                return zzaqv.zzd(obj, j2) != 0;
            case 17:
                return zzaqv.zzf(obj, j2) != null;
            default:
                return zzQ();
        }
    }

    private final boolean zzL(Object obj, int i, int i2, int i3, int i4) {
        if (i2 == 1048575) {
            return zzK(obj, i);
        }
        return (i3 & i4) != 0;
    }

    private static boolean zzM(Object obj, int i, zzaqb zzaqbVar) {
        return zzaqbVar.zzl(zzaqv.zzf(obj, i & 1048575));
    }

    private static boolean zzN(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj instanceof zzaot) {
            return ((zzaot) obj).zzP();
        }
        return true;
    }

    private final boolean zzO(Object obj, Object obj2, int i) {
        long jZzp = zzp(i) & 1048575;
        return zzaqv.zzc(obj, jZzp) == zzaqv.zzc(obj2, jZzp);
    }

    private final boolean zzP(Object obj, int i, int i2) {
        return zzaqv.zzc(obj, (long) (zzp(i2) & 1048575)) == i;
    }

    private boolean zzQ() {
        throw new IllegalArgumentException();
    }

    private static final void zzR(int i, Object obj, zzaob zzaobVar) throws IOException {
        if (obj instanceof String) {
            zzaobVar.zzG(i, (String) obj);
        } else {
            zzaobVar.zzd(i, (zzanp) obj);
        }
    }

    static zzaqp zzd(Object obj) {
        zzaot zzaotVar = (zzaot) obj;
        zzaqp zzaqpVar = zzaotVar.zzc;
        if (zzaqpVar != zzaqp.zzc()) {
            return zzaqpVar;
        }
        zzaqp zzaqpVarZzf = zzaqp.zzf();
        zzaotVar.zzc = zzaqpVarZzf;
        return zzaqpVarZzf;
    }

    /* JADX WARN: Code duplicated, block: B:127:0x025f  */
    /* JADX WARN: Code duplicated, block: B:128:0x0262  */
    /* JADX WARN: Code duplicated, block: B:131:0x0280  */
    /* JADX WARN: Code duplicated, block: B:132:0x0283  */
    static zzapt zzm(Class cls, zzapo zzapoVar, zzapv zzapvVar, zzaph zzaphVar, zzaqo zzaqoVar, zzaog zzaogVar, zzapm zzapmVar) {
        int i;
        int iCharAt;
        int i2;
        int[] iArr;
        int i3;
        int i4;
        int i5;
        int i6;
        int i7;
        char cCharAt;
        int i8;
        int i9;
        char cCharAt2;
        int i10;
        char cCharAt3;
        int i11;
        char cCharAt4;
        int i12;
        char cCharAt5;
        int i13;
        char cCharAt6;
        int i14;
        char cCharAt7;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int iObjectFieldOffset;
        int iObjectFieldOffset2;
        int i20;
        int i21;
        Field fieldZzz;
        int i22;
        char cCharAt8;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28;
        Object obj;
        Field fieldZzz2;
        int i29;
        Object obj2;
        Field fieldZzz3;
        int i30;
        char cCharAt9;
        int i31;
        char cCharAt10;
        int i32;
        char cCharAt11;
        int i33;
        char cCharAt12;
        Unsafe unsafe = zzb;
        if (unsafe == null) {
            throw new RuntimeException("Lite gencode is primarily intended for Android use and uses sun.misc.Unsafe which is not available in the current environment. To run in this environment, you may need to switch to standard gencode.");
        }
        if (!(zzapoVar instanceof zzaqa)) {
            throw null;
        }
        zzaqa zzaqaVar = (zzaqa) zzapoVar;
        String strZzd = zzaqaVar.zzd();
        int length = strZzd.length();
        int i34 = 0;
        char c = 55296;
        if (strZzd.charAt(0) >= 55296) {
            int i35 = 1;
            while (true) {
                i = i35 + 1;
                if (strZzd.charAt(i35) < 55296) {
                    break;
                }
                i35 = i;
            }
        } else {
            i = 1;
        }
        int i36 = i + 1;
        int iCharAt2 = strZzd.charAt(i);
        if (iCharAt2 >= 55296) {
            int i37 = iCharAt2 & 8191;
            int i38 = 13;
            while (true) {
                i33 = i36 + 1;
                cCharAt12 = strZzd.charAt(i36);
                if (cCharAt12 < 55296) {
                    break;
                }
                i37 |= (cCharAt12 & 8191) << i38;
                i38 += 13;
                i36 = i33;
            }
            iCharAt2 = i37 | (cCharAt12 << i38);
            i36 = i33;
        }
        if (iCharAt2 == 0) {
            iCharAt = 0;
            i5 = 0;
            i6 = 0;
            i2 = 0;
            i4 = 0;
            iArr = zza;
            i3 = 0;
        } else {
            int i39 = i36 + 1;
            int iCharAt3 = strZzd.charAt(i36);
            if (iCharAt3 >= 55296) {
                int i40 = iCharAt3 & 8191;
                int i41 = 13;
                while (true) {
                    i14 = i39 + 1;
                    cCharAt7 = strZzd.charAt(i39);
                    if (cCharAt7 < 55296) {
                        break;
                    }
                    i40 |= (cCharAt7 & 8191) << i41;
                    i41 += 13;
                    i39 = i14;
                }
                iCharAt3 = i40 | (cCharAt7 << i41);
                i39 = i14;
            }
            int i42 = i39 + 1;
            int iCharAt4 = strZzd.charAt(i39);
            if (iCharAt4 >= 55296) {
                int i43 = iCharAt4 & 8191;
                int i44 = 13;
                while (true) {
                    i13 = i42 + 1;
                    cCharAt6 = strZzd.charAt(i42);
                    if (cCharAt6 < 55296) {
                        break;
                    }
                    i43 |= (cCharAt6 & 8191) << i44;
                    i44 += 13;
                    i42 = i13;
                }
                iCharAt4 = i43 | (cCharAt6 << i44);
                i42 = i13;
            }
            int i45 = i42 + 1;
            int iCharAt5 = strZzd.charAt(i42);
            if (iCharAt5 >= 55296) {
                int i46 = iCharAt5 & 8191;
                int i47 = 13;
                while (true) {
                    i12 = i45 + 1;
                    cCharAt5 = strZzd.charAt(i45);
                    if (cCharAt5 < 55296) {
                        break;
                    }
                    i46 |= (cCharAt5 & 8191) << i47;
                    i47 += 13;
                    i45 = i12;
                }
                iCharAt5 = i46 | (cCharAt5 << i47);
                i45 = i12;
            }
            int i48 = i45 + 1;
            int iCharAt6 = strZzd.charAt(i45);
            if (iCharAt6 >= 55296) {
                int i49 = iCharAt6 & 8191;
                int i50 = 13;
                while (true) {
                    i11 = i48 + 1;
                    cCharAt4 = strZzd.charAt(i48);
                    if (cCharAt4 < 55296) {
                        break;
                    }
                    i49 |= (cCharAt4 & 8191) << i50;
                    i50 += 13;
                    i48 = i11;
                }
                iCharAt6 = i49 | (cCharAt4 << i50);
                i48 = i11;
            }
            int i51 = i48 + 1;
            iCharAt = strZzd.charAt(i48);
            if (iCharAt >= 55296) {
                int i52 = iCharAt & 8191;
                int i53 = 13;
                while (true) {
                    i10 = i51 + 1;
                    cCharAt3 = strZzd.charAt(i51);
                    if (cCharAt3 < 55296) {
                        break;
                    }
                    i52 |= (cCharAt3 & 8191) << i53;
                    i53 += 13;
                    i51 = i10;
                }
                iCharAt = i52 | (cCharAt3 << i53);
                i51 = i10;
            }
            int i54 = i51 + 1;
            int iCharAt7 = strZzd.charAt(i51);
            if (iCharAt7 >= 55296) {
                int i55 = iCharAt7 & 8191;
                int i56 = 13;
                while (true) {
                    i9 = i54 + 1;
                    cCharAt2 = strZzd.charAt(i54);
                    if (cCharAt2 < 55296) {
                        break;
                    }
                    i55 |= (cCharAt2 & 8191) << i56;
                    i56 += 13;
                    i54 = i9;
                }
                iCharAt7 = i55 | (cCharAt2 << i56);
                i54 = i9;
            }
            int i57 = i54 + 1;
            if (strZzd.charAt(i54) >= 55296) {
                while (true) {
                    i8 = i57 + 1;
                    if (strZzd.charAt(i57) < 55296) {
                        break;
                    }
                    i57 = i8;
                }
                i57 = i8;
            }
            int i58 = i57 + 1;
            int iCharAt8 = strZzd.charAt(i57);
            if (iCharAt8 >= 55296) {
                int i59 = iCharAt8 & 8191;
                int i60 = 13;
                while (true) {
                    i7 = i58 + 1;
                    cCharAt = strZzd.charAt(i58);
                    if (cCharAt < 55296) {
                        break;
                    }
                    i59 |= (cCharAt & 8191) << i60;
                    i60 += 13;
                    i58 = i7;
                }
                iCharAt8 = i59 | (cCharAt << i60);
                i58 = i7;
            }
            i2 = iCharAt3 + iCharAt3 + iCharAt4;
            i34 = iCharAt3;
            iArr = new int[iCharAt8 + iCharAt7 + iCharAt3];
            i3 = iCharAt7;
            i36 = i58;
            i4 = iCharAt8;
            i5 = iCharAt5;
            i6 = iCharAt6;
        }
        Object[] objArrZze = zzaqaVar.zze();
        Class<?> cls2 = zzaqaVar.zza().getClass();
        int i61 = i4 + i3;
        int i62 = iCharAt + iCharAt;
        int[] iArr2 = new int[iCharAt * 3];
        Object[] objArr = new Object[i62];
        int i63 = i4;
        int i64 = i61;
        int i65 = 0;
        int i66 = 0;
        while (i36 < length) {
            int i67 = i36 + 1;
            int iCharAt9 = strZzd.charAt(i36);
            if (iCharAt9 >= c) {
                int i68 = iCharAt9 & 8191;
                int i69 = i67;
                int i70 = 13;
                while (true) {
                    i32 = i69 + 1;
                    cCharAt11 = strZzd.charAt(i69);
                    if (cCharAt11 < c) {
                        break;
                    }
                    i68 |= (cCharAt11 & 8191) << i70;
                    i70 += 13;
                    i69 = i32;
                }
                iCharAt9 = i68 | (cCharAt11 << i70);
                i15 = i32;
            } else {
                i15 = i67;
            }
            int i71 = i15 + 1;
            int iCharAt10 = strZzd.charAt(i15);
            if (iCharAt10 >= c) {
                int i72 = iCharAt10 & 8191;
                int i73 = i71;
                int i74 = 13;
                while (true) {
                    i31 = i73 + 1;
                    cCharAt10 = strZzd.charAt(i73);
                    if (cCharAt10 < c) {
                        break;
                    }
                    i72 |= (cCharAt10 & 8191) << i74;
                    i74 += 13;
                    i73 = i31;
                }
                iCharAt10 = i72 | (cCharAt10 << i74);
                i16 = i31;
            } else {
                i16 = i71;
            }
            if ((iCharAt10 & 1024) != 0) {
                iArr[i65] = i66;
                i65++;
            }
            int i75 = iCharAt10 & 255;
            zzaqa zzaqaVar2 = zzaqaVar;
            int i76 = iCharAt10 & 2048;
            if (i75 >= 51) {
                int i77 = i16 + 1;
                int iCharAt11 = strZzd.charAt(i16);
                char c2 = 55296;
                if (iCharAt11 >= 55296) {
                    int i78 = iCharAt11 & 8191;
                    int i79 = i77;
                    int i80 = 13;
                    while (true) {
                        i30 = i79 + 1;
                        cCharAt9 = strZzd.charAt(i79);
                        if (cCharAt9 < c2) {
                            break;
                        }
                        i78 |= (cCharAt9 & 8191) << i80;
                        i80 += 13;
                        i79 = i30;
                        c2 = 55296;
                    }
                    iCharAt11 = i78 | (cCharAt9 << i80);
                    i25 = i30;
                } else {
                    i25 = i77;
                }
                int i81 = i25;
                int i82 = i75 - 51;
                i17 = length;
                if (i82 == 9 || i82 == 17) {
                    i26 = i2 + 1;
                    int i83 = i66 / 3;
                    objArr[i83 + i83 + 1] = objArrZze[i2];
                } else {
                    if (i82 != 12) {
                        i27 = i76;
                    } else if (zzaqaVar2.zzc() == 1 || i76 != 0) {
                        i26 = i2 + 1;
                        int i84 = i66 / 3;
                        objArr[i84 + i84 + 1] = objArrZze[i2];
                    } else {
                        i27 = 0;
                    }
                    i28 = iCharAt11 + iCharAt11;
                    obj = objArrZze[i28];
                    int i85 = i27;
                    if (obj instanceof Field) {
                        fieldZzz2 = (Field) obj;
                    } else {
                        fieldZzz2 = zzz(cls2, (String) obj);
                        objArrZze[i28] = fieldZzz2;
                        iArr[i64] = i66;
                        i64++;
                    }
                    int i86 = i34;
                    int iObjectFieldOffset3 = (int) unsafe.objectFieldOffset(fieldZzz2);
                    i29 = i28 + 1;
                    obj2 = objArrZze[i29];
                    i18 = i86;
                    if (obj2 instanceof Field) {
                        fieldZzz3 = (Field) obj2;
                    } else {
                        fieldZzz3 = zzz(cls2, (String) obj2);
                        objArrZze[i29] = fieldZzz3;
                    }
                    i16 = i81;
                    i21 = 0;
                    i19 = i2;
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                    iObjectFieldOffset = iObjectFieldOffset3;
                    i20 = i85;
                }
                i2 = i26;
                i27 = i76;
                i28 = iCharAt11 + iCharAt11;
                obj = objArrZze[i28];
                int i87 = i27;
                if (obj instanceof Field) {
                    fieldZzz2 = (Field) obj;
                } else {
                    fieldZzz2 = zzz(cls2, (String) obj);
                    objArrZze[i28] = fieldZzz2;
                    iArr[i64] = i66;
                    i64++;
                }
                int i88 = i34;
                int iObjectFieldOffset4 = (int) unsafe.objectFieldOffset(fieldZzz2);
                i29 = i28 + 1;
                obj2 = objArrZze[i29];
                i18 = i88;
                if (obj2 instanceof Field) {
                    fieldZzz3 = (Field) obj2;
                } else {
                    fieldZzz3 = zzz(cls2, (String) obj2);
                    objArrZze[i29] = fieldZzz3;
                }
                i16 = i81;
                i21 = 0;
                i19 = i2;
                iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz3);
                iObjectFieldOffset = iObjectFieldOffset4;
                i20 = i87;
            } else {
                i17 = length;
                i18 = i34;
                int i89 = i2 + 1;
                Field fieldZzz4 = zzz(cls2, (String) objArrZze[i2]);
                if (i75 == 9 || i75 == 17) {
                    i19 = i89;
                    int i90 = i66 / 3;
                    objArr[i90 + i90 + 1] = fieldZzz4.getType();
                } else {
                    if (i75 == 27) {
                        i23 = 1;
                        i24 = i2 + 2;
                    } else if (i75 == 49) {
                        i24 = i2 + 2;
                        i23 = 1;
                    } else if (i75 == 12 || i75 == 30 || i75 == 44) {
                        i19 = i89;
                        if (zzaqaVar2.zzc() == 1 || i76 != 0) {
                            i24 = i2 + 2;
                            int i91 = i66 / 3;
                            objArr[i91 + i91 + 1] = objArrZze[i19];
                            i19 = i24;
                        } else {
                            i76 = 0;
                        }
                    } else if (i75 == 50) {
                        int i92 = i2 + 2;
                        int i93 = i63 + 1;
                        iArr[i63] = i66;
                        int i94 = i66 / 3;
                        int i95 = i94 + i94;
                        objArr[i95] = objArrZze[i89];
                        if (i76 != 0) {
                            i89 = i2 + 3;
                            objArr[i95 + 1] = objArrZze[i92];
                            i63 = i93;
                            i19 = i89;
                        } else {
                            i63 = i93;
                            i76 = 0;
                            i19 = i92;
                        }
                    } else {
                        i19 = i89;
                    }
                    int i96 = i66 / 3;
                    objArr[i96 + i96 + i23] = objArrZze[i89];
                    i19 = i24;
                }
                iObjectFieldOffset = (int) unsafe.objectFieldOffset(fieldZzz4);
                iObjectFieldOffset2 = 1048575;
                if ((iCharAt10 & 4096) == 0 || i75 > 17) {
                    i20 = i76;
                    i21 = 0;
                } else {
                    int i97 = i16 + 1;
                    int iCharAt12 = strZzd.charAt(i16);
                    if (iCharAt12 >= 55296) {
                        int i98 = iCharAt12 & 8191;
                        int i99 = 13;
                        while (true) {
                            i22 = i97 + 1;
                            cCharAt8 = strZzd.charAt(i97);
                            if (cCharAt8 < 55296) {
                                break;
                            }
                            i98 |= (cCharAt8 & 8191) << i99;
                            i99 += 13;
                            i97 = i22;
                        }
                        iCharAt12 = i98 | (cCharAt8 << i99);
                        i97 = i22;
                    }
                    int i100 = i18 + i18 + (iCharAt12 / 32);
                    Object obj3 = objArrZze[i100];
                    if (obj3 instanceof Field) {
                        fieldZzz = (Field) obj3;
                    } else {
                        fieldZzz = zzz(cls2, (String) obj3);
                        objArrZze[i100] = fieldZzz;
                    }
                    iObjectFieldOffset2 = (int) unsafe.objectFieldOffset(fieldZzz);
                    i21 = iCharAt12 % 32;
                    i20 = i76;
                    iObjectFieldOffset = iObjectFieldOffset;
                    i16 = i97;
                }
            }
            int i101 = i66 + 1;
            iArr2[i66] = iCharAt9;
            int i102 = i66 + 2;
            iArr2[i101] = ((iCharAt10 & 512) != 0 ? GroupFlagsKt.HasMovableContentFlag : 0) | ((iCharAt10 & 256) != 0 ? GroupFlagsKt.IsMovableContentFlag : 0) | (i20 != 0 ? Integer.MIN_VALUE : 0) | (i75 << 20) | iObjectFieldOffset;
            i66 += 3;
            iArr2[i102] = (i21 << 20) | iObjectFieldOffset2;
            i36 = i16;
            zzaqaVar = zzaqaVar2;
            i2 = i19;
            strZzd = strZzd;
            length = i17;
            i34 = i18;
            c = 55296;
        }
        return new zzapt(iArr2, objArr, i5, i6, zzaqaVar.zza(), false, iArr, i4, i61, zzapvVar, zzaphVar, zzaqoVar, zzaogVar, zzapmVar);
    }

    private static int zzn(Object obj, long j) {
        return ((Integer) zzaqv.zzf(obj, j)).intValue();
    }

    private final int zzo(int i) {
        if (i < this.zze || i > this.zzf) {
            return -1;
        }
        return zzq(i, 0);
    }

    private final int zzp(int i) {
        return this.zzc[i + 2];
    }

    private final int zzq(int i, int i2) {
        int[] iArr = this.zzc;
        int length = (iArr.length / 3) - 1;
        while (i2 <= length) {
            int i3 = (length + i2) >>> 1;
            int i4 = i3 * 3;
            int i5 = iArr[i4];
            if (i == i5) {
                return i4;
            }
            if (i < i5) {
                length = i3 - 1;
            } else {
                i2 = i3 + 1;
            }
        }
        return -1;
    }

    private final int zzr(int i) {
        return this.zzc[i + 1];
    }

    private static long zzs(Object obj, long j) {
        return ((Long) zzaqv.zzf(obj, j)).longValue();
    }

    private final zzaow zzt(int i) {
        int i2 = i / 3;
        return (zzaow) this.zzd[i2 + i2 + 1];
    }

    private final zzaqb zzu(int i) {
        Object[] objArr = this.zzd;
        int i2 = i / 3;
        int i3 = i2 + i2;
        zzaqb zzaqbVar = (zzaqb) objArr[i3];
        if (zzaqbVar != null) {
            return zzaqbVar;
        }
        zzaqb zzaqbVarZzb = zzapy.zza().zzb((Class) objArr[i3 + 1]);
        objArr[i3] = zzaqbVarZzb;
        return zzaqbVarZzb;
    }

    private final Object zzv(Object obj, int i, Object obj2, zzaqo zzaqoVar, Object obj3) {
        int i2 = this.zzc[i];
        Object objZzf = zzaqv.zzf(obj, zzr(i) & 1048575);
        if (objZzf == null || zzt(i) == null) {
            return obj2;
        }
        throw null;
    }

    private final Object zzw(int i) {
        int i2 = i / 3;
        return this.zzd[i2 + i2];
    }

    private final Object zzx(Object obj, int i) {
        zzaqb zzaqbVarZzu = zzu(i);
        int iZzr = zzr(i) & 1048575;
        if (!zzK(obj, i)) {
            return zzaqbVarZzu.zze();
        }
        Object object = zzb.getObject(obj, iZzr);
        if (zzN(object)) {
            return object;
        }
        Object objZze = zzaqbVarZzu.zze();
        if (object != null) {
            zzaqbVarZzu.zzg(objZze, object);
        }
        return objZze;
    }

    private final Object zzy(Object obj, int i, int i2) {
        zzaqb zzaqbVarZzu = zzu(i2);
        if (!zzP(obj, i, i2)) {
            return zzaqbVarZzu.zze();
        }
        Object object = zzb.getObject(obj, zzr(i2) & 1048575);
        if (zzN(object)) {
            return object;
        }
        Object objZze = zzaqbVarZzu.zze();
        if (object != null) {
            zzaqbVarZzu.zzg(objZze, object);
        }
        return objZze;
    }

    private static Field zzz(Class cls, String str) {
        try {
            return cls.getDeclaredField(str);
        } catch (NoSuchFieldException e) {
            Field[] declaredFields = cls.getDeclaredFields();
            for (Field field : declaredFields) {
                if (str.equals(field.getName())) {
                    return field;
                }
            }
            throw new RuntimeException("Field " + str + " for " + cls.getName() + " not found. Known fields are " + Arrays.toString(declaredFields), e);
        }
    }

    /* JADX WARN: Code duplicated, block: B:143:0x040f  */
    /* JADX WARN: Code duplicated, block: B:209:0x0600  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final int zza(Object obj) {
        int i;
        int iNumberOfLeadingZeros;
        int iNumberOfLeadingZeros2;
        int iNumberOfLeadingZeros3;
        int iNumberOfLeadingZeros4;
        int iNumberOfLeadingZeros5;
        int iNumberOfLeadingZeros6;
        int iZzb;
        int iNumberOfLeadingZeros7;
        int iNumberOfLeadingZeros8;
        int iZzn;
        int iNumberOfLeadingZeros9;
        int iNumberOfLeadingZeros10;
        int iNumberOfLeadingZeros11;
        int i2;
        int i3;
        int iZza;
        int iZzf;
        int size;
        int iZzj;
        int iNumberOfLeadingZeros12;
        int iZzb2;
        int iNumberOfLeadingZeros13;
        int iZzb3;
        int iNumberOfLeadingZeros14;
        int iNumberOfLeadingZeros15;
        int iNumberOfLeadingZeros16;
        int i4;
        int size2;
        int iNumberOfLeadingZeros17;
        int iNumberOfLeadingZeros18;
        int iZza2;
        int iNumberOfLeadingZeros19;
        int iNumberOfLeadingZeros20;
        int iNumberOfLeadingZeros21;
        int iNumberOfLeadingZeros22;
        int iNumberOfLeadingZeros23;
        int iNumberOfLeadingZeros24;
        int i5;
        zzapt<T> zzaptVar = this;
        Unsafe unsafe = zzb;
        int i6 = 0;
        int i7 = 0;
        int iNumberOfLeadingZeros25 = 0;
        int i8 = 1048575;
        while (true) {
            int[] iArr = zzaptVar.zzc;
            if (i6 >= iArr.length) {
                int iZza3 = iNumberOfLeadingZeros25 + ((zzaot) obj).zzc.zza();
                if (!zzaptVar.zzh) {
                    return iZza3;
                }
                zzaqh zzaqhVar = ((zzaoq) obj).zza.zza;
                int size3 = zzaqhVar.size();
                int iZza4 = 0;
                for (int i9 = 0; i9 < size3; i9++) {
                    Map.Entry entryZzc = zzaqhVar.zzc(i9);
                    iZza4 += zzaok.zza(((zzaqd) entryZzc).zza(), entryZzc.getValue());
                }
                return iZza3 + iZza4;
            }
            int iZzr = zzaptVar.zzr(i6);
            int i10 = iArr[i6];
            int i11 = iArr[i6 + 2];
            int i12 = i11 & 1048575;
            int i13 = (iZzr >>> 20) & 255;
            if (i13 <= 17) {
                if (i12 != i8) {
                    i7 = i12 == 1048575 ? 0 : unsafe.getInt(obj, i12);
                    i8 = i12;
                }
                i = 1 << (i11 >>> 20);
            } else {
                i = 0;
            }
            int i14 = iZzr & 1048575;
            if (i13 >= zzaol.DOUBLE_LIST_PACKED.zza()) {
                zzaol.SINT64_LIST_PACKED.zza();
            }
            long j = i14;
            switch (i13) {
                case 0:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros25 += ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 8;
                    }
                    i6 += 3;
                    break;
                case 1:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 2:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        long j2 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j2);
                        i2 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 3:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        long j3 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(j3);
                        i2 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 4:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i15 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(i15);
                        i2 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 5:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i10 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros4 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 6:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 7:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros5 = ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 1;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 8:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i16 = i10 << 3;
                        Object object = unsafe.getObject(obj, j);
                        if (object instanceof zzanp) {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i16) * 9;
                            iZzb = ((zzanp) object).zzd();
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        } else {
                            iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i16) * 9;
                            iZzb = zzara.zzb((String) object);
                            iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        }
                        iNumberOfLeadingZeros5 = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 9:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i17 = i10 << 3;
                        Object object2 = unsafe.getObject(obj, j);
                        zzaqb zzaqbVarZzu = zzaptVar.zzu(i6);
                        int i18 = zzaqc.zza;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i17) * 9;
                        iZzn = ((zzana) object2).zzn(zzaqbVarZzu);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzn);
                        iZza = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iZzn;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 10:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        zzanp zzanpVar = (zzanp) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros6 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iZzb = zzanpVar.zzd();
                        iNumberOfLeadingZeros7 = Integer.numberOfLeadingZeros(iZzb);
                        iNumberOfLeadingZeros5 = ((352 - iNumberOfLeadingZeros6) >>> 6) + ((352 - (iNumberOfLeadingZeros7 * 9)) >>> 6) + iZzb;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 11:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i19 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros(i19);
                        i2 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 12:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i20 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros(i20);
                        i2 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 13:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros = Integer.numberOfLeadingZeros(i10 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 14:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iNumberOfLeadingZeros4 = Integer.numberOfLeadingZeros(i10 << 3);
                        iNumberOfLeadingZeros5 = ((352 - (iNumberOfLeadingZeros4 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 15:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        int i21 = unsafe.getInt(obj, j);
                        iNumberOfLeadingZeros10 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros11 = Integer.numberOfLeadingZeros((i21 >> 31) ^ (i21 + i21));
                        i2 = (352 - iNumberOfLeadingZeros10) >>> 6;
                        i3 = 352 - (iNumberOfLeadingZeros11 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 16:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        long j4 = unsafe.getLong(obj, j);
                        iNumberOfLeadingZeros2 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros3 = Long.numberOfLeadingZeros((j4 >> 63) ^ (j4 + j4));
                        i2 = (352 - iNumberOfLeadingZeros2) >>> 6;
                        i3 = 640 - (iNumberOfLeadingZeros3 * 9);
                        iNumberOfLeadingZeros5 = i2 + (i3 >>> 6);
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros5;
                    }
                    zzaptVar = this;
                    i6 += 3;
                    break;
                case 17:
                    if (zzaptVar.zzL(obj, i6, i8, i7, i)) {
                        iZza = zzaqc.zza(i10, (zzapq) unsafe.getObject(obj, j), zzaptVar.zzu(i6));
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 18:
                    iZza = zzaqc.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 19:
                    iZza = zzaqc.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 20:
                    List list = (List) unsafe.getObject(obj, j);
                    int i22 = zzaqc.zza;
                    if (list.size() == 0) {
                        iZzf = 0;
                    } else {
                        iZzf = zzaqc.zzf(list) + (list.size() * ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6));
                    }
                    iNumberOfLeadingZeros25 += iZzf;
                    i6 += 3;
                    break;
                case 21:
                    List list2 = (List) unsafe.getObject(obj, j);
                    int i23 = zzaqc.zza;
                    size = list2.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zzj(list2);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 22:
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i24 = zzaqc.zza;
                    size = list3.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zze(list3);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 23:
                    iZza = zzaqc.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 24:
                    iZza = zzaqc.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 25:
                    List list4 = (List) unsafe.getObject(obj, j);
                    int i25 = zzaqc.zza;
                    int size4 = list4.size();
                    if (size4 == 0) {
                        iZza = 0;
                    } else {
                        iZza = size4 * (((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 1);
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 26:
                    List list5 = (List) unsafe.getObject(obj, j);
                    int i26 = zzaqc.zza;
                    int size5 = list5.size();
                    if (size5 == 0) {
                        iZzf = 0;
                    } else {
                        iZzf = ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) * size5;
                        if (list5 instanceof zzapg) {
                            zzapg zzapgVar = (zzapg) list5;
                            for (int i27 = 0; i27 < size5; i27++) {
                                Object objZzb = zzapgVar.zzb();
                                if (objZzb instanceof zzanp) {
                                    iZzb3 = ((zzanp) objZzb).zzd();
                                    iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(iZzb3);
                                } else {
                                    iZzb3 = zzara.zzb((String) objZzb);
                                    iNumberOfLeadingZeros14 = Integer.numberOfLeadingZeros(iZzb3);
                                }
                                iZzf += ((352 - (iNumberOfLeadingZeros14 * 9)) >>> 6) + iZzb3;
                            }
                        } else {
                            for (int i28 = 0; i28 < size5; i28++) {
                                Object obj2 = list5.get(i28);
                                if (obj2 instanceof zzanp) {
                                    iZzb2 = ((zzanp) obj2).zzd();
                                    iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(iZzb2);
                                } else {
                                    iZzb2 = zzara.zzb((String) obj2);
                                    iNumberOfLeadingZeros13 = Integer.numberOfLeadingZeros(iZzb2);
                                }
                                iZzf += ((352 - (iNumberOfLeadingZeros13 * 9)) >>> 6) + iZzb2;
                            }
                        }
                    }
                    iNumberOfLeadingZeros25 += iZzf;
                    i6 += 3;
                    break;
                case 27:
                    List list6 = (List) unsafe.getObject(obj, j);
                    zzaqb zzaqbVarZzu2 = zzaptVar.zzu(i6);
                    int i29 = zzaqc.zza;
                    int size6 = list6.size();
                    if (size6 == 0) {
                        iNumberOfLeadingZeros15 = 0;
                    } else {
                        iNumberOfLeadingZeros15 = ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) * size6;
                        for (int i30 = 0; i30 < size6; i30++) {
                            int iZzn2 = ((zzana) list6.get(i30)).zzn(zzaqbVarZzu2);
                            iNumberOfLeadingZeros15 += ((352 - (Integer.numberOfLeadingZeros(iZzn2) * 9)) >>> 6) + iZzn2;
                        }
                    }
                    iNumberOfLeadingZeros25 += iNumberOfLeadingZeros15;
                    i6 += 3;
                    break;
                case 28:
                    List list7 = (List) unsafe.getObject(obj, j);
                    int i31 = zzaqc.zza;
                    int size7 = list7.size();
                    if (size7 == 0) {
                        iNumberOfLeadingZeros16 = 0;
                    } else {
                        iNumberOfLeadingZeros16 = size7 * ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6);
                        for (int i32 = 0; i32 < list7.size(); i32++) {
                            int iZzd = ((zzanp) list7.get(i32)).zzd();
                            iNumberOfLeadingZeros16 += ((352 - (Integer.numberOfLeadingZeros(iZzd) * 9)) >>> 6) + iZzd;
                        }
                    }
                    iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    i6 += 3;
                    break;
                case 29:
                    List list8 = (List) unsafe.getObject(obj, j);
                    int i33 = zzaqc.zza;
                    size = list8.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zzi(list8);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 30:
                    List list9 = (List) unsafe.getObject(obj, j);
                    int i34 = zzaqc.zza;
                    size = list9.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zzb(list9);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 31:
                    iZza = zzaqc.zzc(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 32:
                    iZza = zzaqc.zzd(i10, (List) unsafe.getObject(obj, j), false);
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 33:
                    List list10 = (List) unsafe.getObject(obj, j);
                    int i35 = zzaqc.zza;
                    size = list10.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zzg(list10);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 34:
                    List list11 = (List) unsafe.getObject(obj, j);
                    int i36 = zzaqc.zza;
                    size = list11.size();
                    if (size == 0) {
                        iZza = 0;
                    } else {
                        iZzj = zzaqc.zzh(list11);
                        iNumberOfLeadingZeros12 = Integer.numberOfLeadingZeros(i10 << 3);
                        i4 = size * ((352 - (iNumberOfLeadingZeros12 * 9)) >>> 6);
                        iZza = iZzj + i4;
                    }
                    iNumberOfLeadingZeros25 += iZza;
                    i6 += 3;
                    break;
                case 35:
                    List list12 = (List) unsafe.getObject(obj, j);
                    int i37 = zzaqc.zza;
                    size2 = list12.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 36:
                    List list13 = (List) unsafe.getObject(obj, j);
                    int i38 = zzaqc.zza;
                    size2 = list13.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 37:
                    size2 = zzaqc.zzf((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 38:
                    size2 = zzaqc.zzj((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 39:
                    size2 = zzaqc.zze((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 40:
                    List list14 = (List) unsafe.getObject(obj, j);
                    int i39 = zzaqc.zza;
                    size2 = list14.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 41:
                    List list15 = (List) unsafe.getObject(obj, j);
                    int i40 = zzaqc.zza;
                    size2 = list15.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 42:
                    List list16 = (List) unsafe.getObject(obj, j);
                    int i41 = zzaqc.zza;
                    size2 = list16.size();
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 43:
                    size2 = zzaqc.zzi((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 44:
                    size2 = zzaqc.zzb((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 45:
                    List list17 = (List) unsafe.getObject(obj, j);
                    int i42 = zzaqc.zza;
                    size2 = list17.size() * 4;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 46:
                    List list18 = (List) unsafe.getObject(obj, j);
                    int i43 = zzaqc.zza;
                    size2 = list18.size() * 8;
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 47:
                    size2 = zzaqc.zzg((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                    size2 = zzaqc.zzh((List) unsafe.getObject(obj, j));
                    if (size2 > 0) {
                        iNumberOfLeadingZeros17 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros18 = Integer.numberOfLeadingZeros(size2);
                        iNumberOfLeadingZeros16 = ((352 - iNumberOfLeadingZeros17) >>> 6) + ((352 - (iNumberOfLeadingZeros18 * 9)) >>> 6) + size2;
                        iNumberOfLeadingZeros25 += iNumberOfLeadingZeros16;
                    }
                    i6 += 3;
                    break;
                case 49:
                    List list19 = (List) unsafe.getObject(obj, j);
                    zzaqb zzaqbVarZzu3 = zzaptVar.zzu(i6);
                    int i44 = zzaqc.zza;
                    int size8 = list19.size();
                    if (size8 == 0) {
                        iZza2 = 0;
                    } else {
                        iZza2 = 0;
                        for (int i45 = 0; i45 < size8; i45++) {
                            iZza2 += zzaqc.zza(i10, (zzapq) list19.get(i45), zzaqbVarZzu3);
                        }
                    }
                    iNumberOfLeadingZeros25 += iZza2;
                    i6 += 3;
                    break;
                case 50:
                    zzapl zzaplVar = (zzapl) unsafe.getObject(obj, j);
                    if (zzaplVar.isEmpty()) {
                        continue;
                    } else {
                        Iterator it = zzaplVar.entrySet().iterator();
                        if (it.hasNext()) {
                            Map.Entry entry = (Map.Entry) it.next();
                            entry.getKey();
                            entry.getValue();
                            throw null;
                        }
                    }
                    i6 += 3;
                case 51:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 52:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        long jZzs = zzs(obj, j);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(jZzs);
                        iZzj = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i5 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 54:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        long jZzs2 = zzs(obj, j);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(jZzs2);
                        iZzj = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i5 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int iZzn3 = zzn(obj, j);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(iZzn3);
                        iZzj = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i5 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 56:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 57:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 58:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iZza = ((352 - (Integer.numberOfLeadingZeros(i10 << 3) * 9)) >>> 6) + 1;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 59:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int i46 = i10 << 3;
                        Object object3 = unsafe.getObject(obj, j);
                        if (object3 instanceof zzanp) {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i46) * 9;
                            iZzn = ((zzanp) object3).zzd();
                            iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzn);
                        } else {
                            iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i46) * 9;
                            iZzn = zzara.zzb((String) object3);
                            iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzn);
                        }
                        iZza = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iZzn;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 60:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int i47 = i10 << 3;
                        Object object4 = unsafe.getObject(obj, j);
                        zzaqb zzaqbVarZzu4 = zzaptVar.zzu(i6);
                        int i48 = zzaqc.zza;
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i47) * 9;
                        iZzn = ((zzana) object4).zzn(zzaqbVarZzu4);
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzn);
                        iZza = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iZzn;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 61:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        zzanp zzanpVar2 = (zzanp) unsafe.getObject(obj, j);
                        iNumberOfLeadingZeros8 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iZzn = zzanpVar2.zzd();
                        iNumberOfLeadingZeros9 = Integer.numberOfLeadingZeros(iZzn);
                        iZza = ((352 - iNumberOfLeadingZeros8) >>> 6) + ((352 - (iNumberOfLeadingZeros9 * 9)) >>> 6) + iZzn;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case RectListKt.BitOffsetForGesturable /* 62 */:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int iZzn4 = zzn(obj, j);
                        iNumberOfLeadingZeros23 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros24 = Integer.numberOfLeadingZeros(iZzn4);
                        iZzj = (352 - iNumberOfLeadingZeros23) >>> 6;
                        i5 = 352 - (iNumberOfLeadingZeros24 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 63:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int iZzn5 = zzn(obj, j);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros(iZzn5);
                        iZzj = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i5 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 64:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros20 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros20 * 9)) >>> 6) + 4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iNumberOfLeadingZeros19 = Integer.numberOfLeadingZeros(i10 << 3);
                        iZza = ((352 - (iNumberOfLeadingZeros19 * 9)) >>> 6) + 8;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 66:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        int iZzn6 = zzn(obj, j);
                        iNumberOfLeadingZeros23 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros24 = Integer.numberOfLeadingZeros((iZzn6 >> 31) ^ (iZzn6 + iZzn6));
                        iZzj = (352 - iNumberOfLeadingZeros23) >>> 6;
                        i5 = 352 - (iNumberOfLeadingZeros24 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 67:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        long jZzs3 = zzs(obj, j);
                        iNumberOfLeadingZeros21 = Integer.numberOfLeadingZeros(i10 << 3) * 9;
                        iNumberOfLeadingZeros22 = Long.numberOfLeadingZeros((jZzs3 >> 63) ^ (jZzs3 + jZzs3));
                        iZzj = (352 - iNumberOfLeadingZeros21) >>> 6;
                        i5 = 640 - (iNumberOfLeadingZeros22 * 9);
                        i4 = i5 >>> 6;
                        iZza = iZzj + i4;
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                case 68:
                    if (zzaptVar.zzP(obj, i10, i6)) {
                        iZza = zzaqc.zza(i10, (zzapq) unsafe.getObject(obj, j), zzaptVar.zzu(i6));
                        iNumberOfLeadingZeros25 += iZza;
                    }
                    i6 += 3;
                    break;
                default:
                    i6 += 3;
                    break;
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final int zzb(Object obj) {
        int i;
        long jDoubleToLongBits;
        int iFloatToIntBits;
        int i2;
        int iHashCode = 0;
        for (int i3 = 0; i3 < this.zzc.length; i3 += 3) {
            int iZzr = zzr(i3);
            int i4 = (iZzr >>> 20) & 255;
            if (i4 <= 50 || i4 >= 69) {
                long j = iZzr & 1048575;
                int iHashCode2 = 37;
                switch (i4) {
                    case 0:
                        i = iHashCode * 53;
                        jDoubleToLongBits = Double.doubleToLongBits(zzaqv.zza(obj, j));
                        byte[] bArr = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 1:
                        i = iHashCode * 53;
                        iFloatToIntBits = Float.floatToIntBits(zzaqv.zzb(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 2:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzaqv.zzd(obj, j);
                        byte[] bArr2 = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 3:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzaqv.zzd(obj, j);
                        byte[] bArr3 = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 4:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 5:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzaqv.zzd(obj, j);
                        byte[] bArr4 = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 6:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 7:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaoy.zza(zzaqv.zzt(obj, j));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 8:
                        i = iHashCode * 53;
                        iFloatToIntBits = ((String) zzaqv.zzf(obj, j)).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 9:
                        i2 = iHashCode * 53;
                        Object objZzf = zzaqv.zzf(obj, j);
                        if (objZzf != null) {
                            iHashCode2 = objZzf.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 10:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 11:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 12:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 13:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 14:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzaqv.zzd(obj, j);
                        byte[] bArr5 = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 15:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzc(obj, j);
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 16:
                        i = iHashCode * 53;
                        jDoubleToLongBits = zzaqv.zzd(obj, j);
                        byte[] bArr6 = zzaoy.zza;
                        iFloatToIntBits = (int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32));
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 17:
                        i2 = iHashCode * 53;
                        Object objZzf2 = zzaqv.zzf(obj, j);
                        if (objZzf2 != null) {
                            iHashCode2 = objZzf2.hashCode();
                        }
                        iHashCode = i2 + iHashCode2;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                    case 49:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                    case 50:
                        i = iHashCode * 53;
                        iFloatToIntBits = zzaqv.zzf(obj, j).hashCode();
                        iHashCode = i + iFloatToIntBits;
                        break;
                }
            }
        }
        int i5 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i5 >= iArr.length) {
                int iHashCode3 = (iHashCode * 53) + ((zzaot) obj).zzc.hashCode();
                return this.zzh ? (iHashCode3 * 53) + ((zzaoq) obj).zza.zza.hashCode() : iHashCode3;
            }
            int i6 = iArr[i5];
            if (!zzP(obj, 0, i6)) {
                iHashCode = (iHashCode * 53) + zzaqv.zzf(obj, zzr(i6) & 1048575).hashCode();
            }
            i5++;
        }
    }

    /*  JADX ERROR: Type inference failed
        jadx.core.utils.exceptions.JadxOverflowException: Type inference error: updates count limit reached with updateSeq = 33681. Try increasing type updates limit count.
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        	at jadx.core.dex.visitors.typeinference.TypeInferenceVisitor.visit(TypeInferenceVisitor.java:79)
        */
    final int zzc(java.lang.Object r32, byte[] r33, int r34, int r35, int r36, com.google.android.gms.internal.p002firebaseauthapi.zzane r37) throws java.io.IOException {
        /*
            Method dump skipped, instruction units count: 3368
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.p002firebaseauthapi.zzapt.zzc(java.lang.Object, byte[], int, int, int, com.google.android.gms.internal.firebase-auth-api.zzane):int");
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final Object zze() {
        return ((zzaot) this.zzg).zzy();
    }

    /* JADX WARN: Code duplicated, block: B:26:0x006f  */
    /* JADX WARN: Code duplicated, block: B:28:0x0075  */
    /* JADX WARN: Code duplicated, block: B:41:0x0082 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzf(Object obj) {
        if (zzN(obj)) {
            if (obj instanceof zzaot) {
                zzaot zzaotVar = (zzaot) obj;
                zzaotVar.zzM(Integer.MAX_VALUE);
                zzaotVar.zzb = 0;
                zzaotVar.zzK();
            }
            int[] iArr = this.zzc;
            for (int i = 0; i < iArr.length; i += 3) {
                int iZzr = zzr(i);
                int i2 = 1048575 & iZzr;
                int i3 = (iZzr >>> 20) & 255;
                long j = i2;
                if (i3 != 9) {
                    if (i3 != 60 && i3 != 68) {
                        switch (i3) {
                            case 17:
                                if (zzK(obj, i)) {
                                    zzu(i).zzf(zzb.getObject(obj, j));
                                }
                                break;
                            case 18:
                            case 19:
                            case 20:
                            case 21:
                            case 22:
                            case 23:
                            case 24:
                            case 25:
                            case 26:
                            case 27:
                            case 28:
                            case 29:
                            case 30:
                            case 31:
                            case 32:
                            case 33:
                            case 34:
                            case 35:
                            case 36:
                            case 37:
                            case 38:
                            case 39:
                            case 40:
                            case 41:
                            case 42:
                            case 43:
                            case 44:
                            case 45:
                            case 46:
                            case 47:
                            case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                            case 49:
                                ((zzaox) zzaqv.zzf(obj, j)).zzb();
                                break;
                            case 50:
                                Unsafe unsafe = zzb;
                                Object object = unsafe.getObject(obj, j);
                                if (object != null) {
                                    ((zzapl) object).zzc();
                                    unsafe.putObject(obj, j, object);
                                }
                                break;
                        }
                    } else if (zzP(obj, iArr[i], i)) {
                        zzu(i).zzf(zzb.getObject(obj, j));
                    }
                } else if (zzK(obj, i)) {
                    zzu(i).zzf(zzb.getObject(obj, j));
                }
            }
            ((zzaot) obj).zzc.zzh();
            if (this.zzh) {
                ((zzaoq) obj).zza.zzd();
            }
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzg(Object obj, Object obj2) {
        zzA(obj);
        obj2.getClass();
        int i = 0;
        while (true) {
            int[] iArr = this.zzc;
            if (i >= iArr.length) {
                zzaqc.zzo(this.zzm, obj, obj2);
                if (this.zzh) {
                    zzaqc.zzn(this.zzn, obj, obj2);
                    return;
                }
                return;
            }
            int iZzr = zzr(i);
            int i2 = iArr[i];
            long j = 1048575 & iZzr;
            switch ((iZzr >>> 20) & 255) {
                case 0:
                    if (zzK(obj2, i)) {
                        zzaqv.zzl(obj, j, zzaqv.zza(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 1:
                    if (zzK(obj2, i)) {
                        zzaqv.zzm(obj, j, zzaqv.zzb(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 2:
                    if (zzK(obj2, i)) {
                        zzaqv.zzo(obj, j, zzaqv.zzd(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 3:
                    if (zzK(obj2, i)) {
                        zzaqv.zzo(obj, j, zzaqv.zzd(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 4:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 5:
                    if (zzK(obj2, i)) {
                        zzaqv.zzo(obj, j, zzaqv.zzd(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 6:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 7:
                    if (zzK(obj2, i)) {
                        zzaqv.zzk(obj, j, zzaqv.zzt(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 8:
                    if (zzK(obj2, i)) {
                        zzaqv.zzp(obj, j, zzaqv.zzf(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 9:
                    zzB(obj, obj2, i);
                    break;
                case 10:
                    if (zzK(obj2, i)) {
                        zzaqv.zzp(obj, j, zzaqv.zzf(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 11:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 12:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 13:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 14:
                    if (zzK(obj2, i)) {
                        zzaqv.zzo(obj, j, zzaqv.zzd(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 15:
                    if (zzK(obj2, i)) {
                        zzaqv.zzn(obj, j, zzaqv.zzc(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 16:
                    if (zzK(obj2, i)) {
                        zzaqv.zzo(obj, j, zzaqv.zzd(obj2, j));
                        zzE(obj, i);
                    }
                    break;
                case 17:
                    zzB(obj, obj2, i);
                    break;
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                case 25:
                case 26:
                case 27:
                case 28:
                case 29:
                case 30:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                case 37:
                case 38:
                case 39:
                case 40:
                case 41:
                case 42:
                case 43:
                case 44:
                case 45:
                case 46:
                case 47:
                case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                case 49:
                    zzaox zzaoxVarZzd = (zzaox) zzaqv.zzf(obj, j);
                    zzaox zzaoxVar = (zzaox) zzaqv.zzf(obj2, j);
                    int size = zzaoxVarZzd.size();
                    int size2 = zzaoxVar.size();
                    if (size > 0 && size2 > 0) {
                        if (!zzaoxVarZzd.zzc()) {
                            zzaoxVarZzd = zzaoxVarZzd.zzd(size2 + size);
                        }
                        zzaoxVarZzd.addAll(zzaoxVar);
                    }
                    if (size > 0) {
                        zzaoxVar = zzaoxVarZzd;
                    }
                    zzaqv.zzp(obj, j, zzaoxVar);
                    break;
                case 50:
                    int i3 = zzaqc.zza;
                    zzaqv.zzp(obj, j, zzapm.zzb(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j)));
                    break;
                case 51:
                case 52:
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                case 54:
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                case 56:
                case 57:
                case 58:
                case 59:
                    if (zzP(obj2, i2, i)) {
                        zzaqv.zzp(obj, j, zzaqv.zzf(obj2, j));
                        zzF(obj, i2, i);
                    }
                    break;
                case 60:
                    zzC(obj, obj2, i);
                    break;
                case 61:
                case RectListKt.BitOffsetForGesturable /* 62 */:
                case 63:
                case 64:
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                case 66:
                case 67:
                    if (zzP(obj2, i2, i)) {
                        zzaqv.zzp(obj, j, zzaqv.zzf(obj2, j));
                        zzF(obj, i2, i);
                    }
                    break;
                case 68:
                    zzC(obj, obj2, i);
                    break;
            }
            i += 3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:191:0x0599 A[LOOP:2: B:189:0x0595->B:191:0x0599, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:193:0x05a6  */
    /* JADX WARN: Code duplicated, block: B:195:0x05ae  */
    /* JADX WARN: Code duplicated, block: B:205:0x05c2 A[LOOP:1: B:203:0x05be->B:205:0x05c2, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:207:0x05cf  */
    /* JADX WARN: Code duplicated, block: B:218:0x0589 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:311:0x0593 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:320:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:321:? A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzh(Object obj, zzanu zzanuVar, zzaof zzaofVar) throws Throwable {
        zzapt<T> zzaptVar;
        Object obj2;
        Throwable th;
        int i;
        zzaqo zzaqoVar;
        Object obj3;
        Object obj4;
        int i2;
        zzaofVar.getClass();
        zzA(obj);
        zzaqo zzaqoVar2 = this.zzm;
        Object objZzj = null;
        while (true) {
            try {
                int iZzc = zzanuVar.zzc();
                int iZzo = this.zzo(iZzc);
                if (iZzo >= 0) {
                    obj4 = obj;
                    zzaqoVar = zzaqoVar2;
                    obj3 = objZzj;
                    try {
                        int iZzr = this.zzr(iZzo);
                        switch ((iZzr >>> 20) & 255) {
                            case 0:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzl(obj2, iZzr & 1048575, zzanuVar.zza());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 1:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzm(obj2, iZzr & 1048575, zzanuVar.zzb());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 2:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzo(obj2, iZzr & 1048575, zzanuVar.zzl());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 3:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzo(obj2, iZzr & 1048575, zzanuVar.zzo());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 4:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzn(obj2, iZzr & 1048575, zzanuVar.zzg());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 5:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzo(obj2, iZzr & 1048575, zzanuVar.zzk());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 6:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzn(obj2, iZzr & 1048575, zzanuVar.zzf());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 7:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzk(obj2, iZzr & 1048575, zzanuVar.zzN());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 8:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                this.zzD(obj2, iZzr, zzanuVar);
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 9:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzapq zzapqVar = (zzapq) this.zzx(obj2, iZzo);
                                zzanuVar.zzu(zzapqVar, this.zzu(iZzo), zzaofVar);
                                this.zzG(obj2, iZzo, zzapqVar);
                                obj = obj2;
                                break;
                            case 10:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzp(obj2, iZzr & 1048575, zzanuVar.zzp());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 11:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzn(obj2, iZzr & 1048575, zzanuVar.zzj());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 12:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                int iZze = zzanuVar.zze();
                                zzaow zzaowVarZzt = this.zzt(iZzo);
                                if (zzaowVarZzt == null || zzaowVarZzt.zza()) {
                                    zzaqv.zzn(obj2, iZzr & 1048575, iZze);
                                    this.zzE(obj2, iZzo);
                                } else {
                                    objZzj = zzaqc.zzm(obj2, iZzc, iZze, objZzj, zzaqoVar2);
                                }
                                obj = obj2;
                                break;
                            case 13:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzn(obj2, iZzr & 1048575, zzanuVar.zzh());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 14:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzo(obj2, iZzr & 1048575, zzanuVar.zzm());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 15:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzn(obj2, iZzr & 1048575, zzanuVar.zzi());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 16:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzaqv.zzo(obj2, iZzr & 1048575, zzanuVar.zzn());
                                this.zzE(obj2, iZzo);
                                obj = obj2;
                                break;
                            case 17:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzapq zzapqVar2 = (zzapq) this.zzx(obj2, iZzo);
                                zzanuVar.zzt(zzapqVar2, this.zzu(iZzo), zzaofVar);
                                this.zzG(obj2, iZzo, zzapqVar2);
                                obj = obj2;
                                break;
                            case 18:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzx(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 19:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzB(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 20:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzE(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 21:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzM(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 22:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzD(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 23:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzA(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 24:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzz(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 25:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzv(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 26:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                if (zzJ(iZzr)) {
                                    zzanuVar.zzK(zzaph.zza(obj2, iZzr & 1048575), true);
                                } else {
                                    zzanuVar.zzK(zzaph.zza(obj2, iZzr & 1048575), false);
                                }
                                obj = obj2;
                                break;
                            case 27:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzF(zzaph.zza(obj2, iZzr & 1048575), this.zzu(iZzo), zzaofVar);
                                obj = obj2;
                                break;
                            case 28:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzw(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 29:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzL(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 30:
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                try {
                                    List listZza = zzaph.zza(obj4, iZzr & 1048575);
                                    zzanuVar.zzy(listZza);
                                    objZzj = zzaqc.zzl(obj4, iZzc, listZza, this.zzt(iZzo), objZzj, zzaqoVar2);
                                    obj2 = obj4;
                                    zzaqoVar2 = zzaqoVar2;
                                } catch (zzapd unused) {
                                    obj2 = obj4;
                                    zzaptVar = this;
                                    if (objZzj == null) {
                                        try {
                                            objZzj = zzaqq.zzj(obj2);
                                        } catch (Throwable th2) {
                                            th = th2;
                                            th = th;
                                            for (i = zzaptVar.zzk; i < zzaptVar.zzl; i++) {
                                                zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                            }
                                            if (objZzj != null) {
                                                throw th;
                                            }
                                            ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                            throw th;
                                        }
                                    }
                                    if (!zzaqoVar2.zzh(objZzj, zzanuVar, 0)) {
                                        for (i2 = zzaptVar.zzk; i2 < zzaptVar.zzl; i2++) {
                                            zzaptVar.zzv(obj2, zzaptVar.zzj[i2], objZzj, zzaqoVar2, obj2);
                                        }
                                        if (objZzj != null) {
                                            ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                        }
                                    }
                                    this = zzaptVar;
                                } catch (Throwable th3) {
                                    th = th3;
                                    obj2 = obj4;
                                    th = th;
                                    zzaptVar = this;
                                    while (i < zzaptVar.zzl) {
                                        zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                    }
                                    if (objZzj != null) {
                                        throw th;
                                    }
                                    ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                    throw th;
                                }
                                obj = obj2;
                                break;
                            case 31:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzG(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 32:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzH(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 33:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzI(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 34:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzJ(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 35:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzx(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 36:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzB(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 37:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzE(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 38:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzM(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 39:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzD(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 40:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzA(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 41:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzz(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 42:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzv(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 43:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                zzanuVar.zzL(zzaph.zza(obj2, iZzr & 1048575));
                                obj = obj2;
                                break;
                            case 44:
                                try {
                                    List listZza2 = zzaph.zza(obj4, iZzr & 1048575);
                                    zzanuVar.zzy(listZza2);
                                    try {
                                        objZzj = zzaqc.zzl(obj4, iZzc, listZza2, this.zzt(iZzo), obj3, zzaqoVar);
                                        obj2 = obj4;
                                        zzaqoVar2 = zzaqoVar;
                                    } catch (zzapd unused2) {
                                        obj2 = obj4;
                                        objZzj = obj3;
                                        zzaqoVar2 = zzaqoVar;
                                        zzaptVar = this;
                                        if (objZzj == null) {
                                            objZzj = zzaqq.zzj(obj2);
                                        }
                                        if (!zzaqoVar2.zzh(objZzj, zzanuVar, 0)) {
                                            while (i2 < zzaptVar.zzl) {
                                                zzaptVar.zzv(obj2, zzaptVar.zzj[i2], objZzj, zzaqoVar2, obj2);
                                            }
                                            if (objZzj != null) {
                                                ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                            }
                                        }
                                        this = zzaptVar;
                                    } catch (Throwable th4) {
                                        th = th4;
                                        obj2 = obj4;
                                        objZzj = obj3;
                                        zzaqoVar2 = zzaqoVar;
                                        th = th;
                                        zzaptVar = this;
                                        while (i < zzaptVar.zzl) {
                                            zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                        }
                                        if (objZzj != null) {
                                            throw th;
                                        }
                                        ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                        throw th;
                                    }
                                    obj = obj2;
                                } catch (Throwable th5) {
                                    th = th5;
                                    obj2 = obj4;
                                }
                                break;
                            case 45:
                                zzanuVar.zzG(zzaph.zza(obj4, iZzr & 1048575));
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 46:
                                zzanuVar.zzH(zzaph.zza(obj4, iZzr & 1048575));
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 47:
                                zzanuVar.zzI(zzaph.zza(obj4, iZzr & 1048575));
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                                zzanuVar.zzJ(zzaph.zza(obj4, iZzr & 1048575));
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 49:
                                zzanuVar.zzC(zzaph.zza(obj4, iZzr & 1048575), this.zzu(iZzo), zzaofVar);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 50:
                                Object objZzw = this.zzw(iZzo);
                                long jZzr = this.zzr(iZzo) & 1048575;
                                Object objZzf = zzaqv.zzf(obj4, jZzr);
                                if (objZzf == null) {
                                    objZzf = zzapl.zza().zzb();
                                    zzaqv.zzp(obj4, jZzr, objZzf);
                                } else if (zzapm.zza(objZzf)) {
                                    Object objZzb = zzapl.zza().zzb();
                                    zzapm.zzb(objZzb, objZzf);
                                    zzaqv.zzp(obj4, jZzr, objZzb);
                                    objZzf = objZzb;
                                }
                                throw null;
                            case 51:
                                zzaqv.zzp(obj4, iZzr & 1048575, Double.valueOf(zzanuVar.zza()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 52:
                                zzaqv.zzp(obj4, iZzr & 1048575, Float.valueOf(zzanuVar.zzb()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                                zzaqv.zzp(obj4, iZzr & 1048575, Long.valueOf(zzanuVar.zzl()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 54:
                                zzaqv.zzp(obj4, iZzr & 1048575, Long.valueOf(zzanuVar.zzo()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(zzanuVar.zzg()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 56:
                                zzaqv.zzp(obj4, iZzr & 1048575, Long.valueOf(zzanuVar.zzk()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 57:
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(zzanuVar.zzf()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 58:
                                zzaqv.zzp(obj4, iZzr & 1048575, Boolean.valueOf(zzanuVar.zzN()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 59:
                                this.zzD(obj4, iZzr, zzanuVar);
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 60:
                                zzapq zzapqVar3 = (zzapq) this.zzy(obj4, iZzc, iZzo);
                                zzanuVar.zzu(zzapqVar3, this.zzu(iZzo), zzaofVar);
                                this.zzH(obj4, iZzc, iZzo, zzapqVar3);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 61:
                                zzaqv.zzp(obj4, iZzr & 1048575, zzanuVar.zzp());
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case RectListKt.BitOffsetForGesturable /* 62 */:
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(zzanuVar.zzj()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 63:
                                int iZze2 = zzanuVar.zze();
                                zzaow zzaowVarZzt2 = this.zzt(iZzo);
                                if (zzaowVarZzt2 != null && !zzaowVarZzt2.zza()) {
                                    objZzj = zzaqc.zzm(obj4, iZzc, iZze2, obj3, zzaqoVar);
                                    obj = obj4;
                                    zzaqoVar2 = zzaqoVar;
                                }
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(iZze2));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 64:
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(zzanuVar.zzh()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                                zzaqv.zzp(obj4, iZzr & 1048575, Long.valueOf(zzanuVar.zzm()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 66:
                                zzaqv.zzp(obj4, iZzr & 1048575, Integer.valueOf(zzanuVar.zzi()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 67:
                                zzaqv.zzp(obj4, iZzr & 1048575, Long.valueOf(zzanuVar.zzn()));
                                this.zzF(obj4, iZzc, iZzo);
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                obj = obj2;
                                break;
                            case 68:
                                try {
                                    try {
                                        zzapq zzapqVar4 = (zzapq) this.zzy(obj4, iZzc, iZzo);
                                        zzanuVar.zzt(zzapqVar4, this.zzu(iZzo), zzaofVar);
                                        this.zzH(obj4, iZzc, iZzo, zzapqVar4);
                                        obj2 = obj4;
                                        objZzj = obj3;
                                        zzaqoVar2 = zzaqoVar;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        zzaptVar = this;
                                        obj2 = obj4;
                                        objZzj = obj3;
                                        zzaqoVar2 = zzaqoVar;
                                        while (i < zzaptVar.zzl) {
                                            zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                        }
                                        if (objZzj != null) {
                                            throw th;
                                        }
                                        ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                        throw th;
                                    }
                                } catch (zzapd unused3) {
                                    obj2 = obj4;
                                    objZzj = obj3;
                                    zzaqoVar2 = zzaqoVar;
                                    zzaptVar = this;
                                    if (objZzj == null) {
                                        objZzj = zzaqq.zzj(obj2);
                                    }
                                    if (!zzaqoVar2.zzh(objZzj, zzanuVar, 0)) {
                                        while (i2 < zzaptVar.zzl) {
                                            zzaptVar.zzv(obj2, zzaptVar.zzj[i2], objZzj, zzaqoVar2, obj2);
                                        }
                                        if (objZzj != null) {
                                            ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                        }
                                    }
                                    this = zzaptVar;
                                    break;
                                }
                                obj = obj2;
                                break;
                            default:
                                obj2 = obj4;
                                objZzj = obj3;
                                zzaqoVar2 = zzaqoVar;
                                if (objZzj == null) {
                                    try {
                                        try {
                                            objZzj = zzaqq.zzj(obj2);
                                        } catch (Throwable th7) {
                                            th = th7;
                                            th = th;
                                            zzaptVar = this;
                                            while (i < zzaptVar.zzl) {
                                                zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                            }
                                            if (objZzj != null) {
                                                throw th;
                                            }
                                            ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                            throw th;
                                        }
                                    } catch (zzapd unused4) {
                                        zzaptVar = this;
                                        if (objZzj == null) {
                                            objZzj = zzaqq.zzj(obj2);
                                        }
                                        if (!zzaqoVar2.zzh(objZzj, zzanuVar, 0)) {
                                            while (i2 < zzaptVar.zzl) {
                                                zzaptVar.zzv(obj2, zzaptVar.zzj[i2], objZzj, zzaqoVar2, obj2);
                                            }
                                            if (objZzj != null) {
                                                ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                            }
                                        }
                                        this = zzaptVar;
                                    }
                                }
                                try {
                                    if (!zzaqoVar2.zzh(objZzj, zzanuVar, 0)) {
                                        for (int i3 = this.zzk; i3 < this.zzl; i3++) {
                                            this.zzv(obj2, this.zzj[i3], objZzj, zzaqoVar2, obj2);
                                        }
                                    }
                                    obj = obj2;
                                } catch (Throwable th8) {
                                    th = th8;
                                    zzaptVar = this;
                                    th = th;
                                    while (i < zzaptVar.zzl) {
                                        zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                                    }
                                    if (objZzj != null) {
                                        throw th;
                                    }
                                    ((zzaot) obj2).zzc = (zzaqp) objZzj;
                                    throw th;
                                }
                                break;
                        }
                    } catch (Throwable th9) {
                        th = th9;
                        zzaptVar = this;
                        obj2 = obj4;
                        objZzj = obj3;
                        zzaqoVar2 = zzaqoVar;
                    }
                } else if (iZzc == Integer.MAX_VALUE) {
                    int i4 = this.zzk;
                    while (i4 < this.zzl) {
                        zzapt<T> zzaptVar2 = this;
                        Object obj5 = obj;
                        zzaptVar2.zzv(obj5, this.zzj[i4], objZzj, zzaqoVar2, obj);
                        i4++;
                        obj = obj5;
                        this = zzaptVar2;
                        zzaqoVar2 = zzaqoVar2;
                    }
                    obj2 = obj;
                } else {
                    zzaptVar = this;
                    Object obj6 = obj;
                    zzaqoVar = zzaqoVar2;
                    obj3 = objZzj;
                    try {
                        if ((!zzaptVar.zzh ? null : zzaofVar.zzb(zzaptVar.zzg, iZzc)) != null) {
                            throw null;
                        }
                        if (obj3 == null) {
                            try {
                                objZzj = zzaqq.zzj(obj6);
                            } catch (Throwable th10) {
                                th = th10;
                                obj2 = obj6;
                                objZzj = obj3;
                            }
                        } else {
                            objZzj = obj3;
                        }
                        try {
                            if (zzaqoVar.zzh(objZzj, zzanuVar, 0)) {
                                obj4 = obj6;
                                this = zzaptVar;
                                obj = obj4;
                                zzaqoVar2 = zzaqoVar;
                            } else {
                                int i5 = zzaptVar.zzk;
                                while (i5 < zzaptVar.zzl) {
                                    zzaqo zzaqoVar3 = zzaqoVar;
                                    Object obj7 = obj6;
                                    zzaptVar.zzv(obj7, zzaptVar.zzj[i5], objZzj, zzaqoVar3, obj6);
                                    zzaqoVar = zzaqoVar3;
                                    i5++;
                                    obj6 = obj7;
                                }
                                obj2 = obj6;
                            }
                        } catch (Throwable th11) {
                            th = th11;
                            obj2 = obj6;
                        }
                    } catch (Throwable th12) {
                        obj4 = obj6;
                        th = th12;
                        obj2 = obj4;
                        objZzj = obj3;
                        zzaqoVar2 = zzaqoVar;
                        while (i < zzaptVar.zzl) {
                            zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
                        }
                        if (objZzj != null) {
                            throw th;
                        }
                        ((zzaot) obj2).zzc = (zzaqp) objZzj;
                        throw th;
                    }
                }
                zzaqoVar2 = zzaqoVar;
            } catch (Throwable th13) {
                th = th13;
                zzaptVar = this;
                obj2 = obj;
            }
            while (i < zzaptVar.zzl) {
                zzaptVar.zzv(obj2, zzaptVar.zzj[i], objZzj, zzaqoVar2, obj2);
            }
            if (objZzj != null) {
                throw th;
            }
            ((zzaot) obj2).zzc = (zzaqp) objZzj;
            throw th;
        }
        if (objZzj != null) {
            ((zzaot) obj2).zzc = (zzaqp) objZzj;
        }
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzi(Object obj, byte[] bArr, int i, int i2, zzane zzaneVar) throws IOException {
        zzc(obj, bArr, i, i2, 0, zzaneVar);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0023  */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final void zzj(Object obj, zzaob zzaobVar) throws IOException {
        Map.Entry entry;
        int i;
        zzapt<T> zzaptVar = this;
        if (zzaptVar.zzh) {
            zzaok zzaokVar = ((zzaoq) obj).zza;
            if (zzaokVar.zza.isEmpty()) {
                entry = null;
            } else {
                entry = (Map.Entry) zzaokVar.zzc().next();
            }
        } else {
            entry = null;
        }
        int[] iArr = zzaptVar.zzc;
        Unsafe unsafe = zzb;
        int i2 = 1048575;
        int i3 = 1048575;
        int i4 = 0;
        int i5 = 0;
        while (i4 < iArr.length) {
            int iZzr = zzaptVar.zzr(i4);
            int i6 = iArr[i4];
            int i7 = (iZzr >>> 20) & 255;
            if (i7 <= 17) {
                int i8 = iArr[i4 + 2];
                int i9 = i8 & i2;
                if (i9 != i3) {
                    i5 = i9 == i2 ? 0 : unsafe.getInt(obj, i9);
                    i3 = i9;
                }
                i = 1 << (i8 >>> 20);
            } else {
                i = 0;
            }
            if (entry != null) {
                throw null;
            }
            long j = iZzr & i2;
            switch (i7) {
                case 0:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzf(i6, zzaqv.zza(obj, j));
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 1:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzo(i6, zzaqv.zzb(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 2:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzt(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 3:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzK(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 4:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzr(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 5:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzm(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 6:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzk(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 7:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzb(i6, zzaqv.zzt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 8:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzR(i6, unsafe.getObject(obj, j), zzaobVar);
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 9:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzv(i6, unsafe.getObject(obj, j), zzaptVar.zzu(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 10:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzd(i6, (zzanp) unsafe.getObject(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 11:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzI(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 12:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzi(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 13:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzx(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 14:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzz(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 15:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzB(i6, unsafe.getInt(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 16:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzD(i6, unsafe.getLong(obj, j));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 17:
                    if (zzaptVar.zzL(obj, i4, i3, i5, i)) {
                        zzaobVar.zzq(i6, unsafe.getObject(obj, j), zzaptVar.zzu(i4));
                    } else {
                        continue;
                    }
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 18:
                    zzaqc.zzq(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 19:
                    zzaqc.zzu(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 20:
                    zzaqc.zzw(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 21:
                    zzaqc.zzC(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 22:
                    zzaqc.zzv(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 23:
                    zzaqc.zzt(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 24:
                    zzaqc.zzs(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 25:
                    zzaqc.zzp(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 26:
                    int i10 = iArr[i4];
                    List list = (List) unsafe.getObject(obj, j);
                    int i11 = zzaqc.zza;
                    if (list != null && !list.isEmpty()) {
                        zzaobVar.zzH(i10, list);
                    }
                    break;
                case 27:
                    int i12 = iArr[i4];
                    List list2 = (List) unsafe.getObject(obj, j);
                    zzaqb zzaqbVarZzu = zzaptVar.zzu(i4);
                    int i13 = zzaqc.zza;
                    if (list2 != null && !list2.isEmpty()) {
                        for (int i14 = 0; i14 < list2.size(); i14++) {
                            zzaobVar.zzv(i12, list2.get(i14), zzaqbVarZzu);
                        }
                    }
                    break;
                case 28:
                    int i15 = iArr[i4];
                    List list3 = (List) unsafe.getObject(obj, j);
                    int i16 = zzaqc.zza;
                    if (list3 != null && !list3.isEmpty()) {
                        zzaobVar.zze(i15, list3);
                    }
                    break;
                case 29:
                    zzaqc.zzB(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 30:
                    zzaqc.zzr(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 31:
                    zzaqc.zzx(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 32:
                    zzaqc.zzy(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 33:
                    zzaqc.zzz(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 34:
                    zzaqc.zzA(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, false);
                    continue;
                    i4 += 3;
                    i2 = 1048575;
                    zzaptVar = this;
                    break;
                case 35:
                    zzaqc.zzq(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 36:
                    zzaqc.zzu(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 37:
                    zzaqc.zzw(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 38:
                    zzaqc.zzC(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 39:
                    zzaqc.zzv(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 40:
                    zzaqc.zzt(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 41:
                    zzaqc.zzs(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 42:
                    zzaqc.zzp(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 43:
                    zzaqc.zzB(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 44:
                    zzaqc.zzr(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 45:
                    zzaqc.zzx(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 46:
                    zzaqc.zzy(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 47:
                    zzaqc.zzz(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                    zzaqc.zzA(iArr[i4], (List) unsafe.getObject(obj, j), zzaobVar, true);
                    break;
                case 49:
                    int i17 = iArr[i4];
                    List list4 = (List) unsafe.getObject(obj, j);
                    zzaqb zzaqbVarZzu2 = zzaptVar.zzu(i4);
                    int i18 = zzaqc.zza;
                    if (list4 != null && !list4.isEmpty()) {
                        for (int i19 = 0; i19 < list4.size(); i19++) {
                            zzaobVar.zzq(i17, list4.get(i19), zzaqbVarZzu2);
                        }
                    }
                    break;
                case 50:
                    if (unsafe.getObject(obj, j) != null) {
                        throw null;
                    }
                    break;
                case 51:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzf(i6, ((Double) zzaqv.zzf(obj, j)).doubleValue());
                    }
                    break;
                case 52:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzo(i6, ((Float) zzaqv.zzf(obj, j)).floatValue());
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzt(i6, zzs(obj, j));
                    }
                    break;
                case 54:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzK(i6, zzs(obj, j));
                    }
                    break;
                case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzr(i6, zzn(obj, j));
                    }
                    break;
                case 56:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzm(i6, zzs(obj, j));
                    }
                    break;
                case 57:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzk(i6, zzn(obj, j));
                    }
                    break;
                case 58:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzb(i6, ((Boolean) zzaqv.zzf(obj, j)).booleanValue());
                    }
                    break;
                case 59:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzR(i6, unsafe.getObject(obj, j), zzaobVar);
                    }
                    break;
                case 60:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzv(i6, unsafe.getObject(obj, j), zzaptVar.zzu(i4));
                    }
                    break;
                case 61:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzd(i6, (zzanp) unsafe.getObject(obj, j));
                    }
                    break;
                case RectListKt.BitOffsetForGesturable /* 62 */:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzI(i6, zzn(obj, j));
                    }
                    break;
                case 63:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzi(i6, zzn(obj, j));
                    }
                    break;
                case 64:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzx(i6, zzn(obj, j));
                    }
                    break;
                case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzz(i6, zzs(obj, j));
                    }
                    break;
                case 66:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzB(i6, zzn(obj, j));
                    }
                    break;
                case 67:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzD(i6, zzs(obj, j));
                    }
                    break;
                case 68:
                    if (zzaptVar.zzP(obj, i6, i4)) {
                        zzaobVar.zzq(i6, unsafe.getObject(obj, j), zzaptVar.zzu(i4));
                    }
                    break;
            }
            i4 += 3;
            i2 = 1048575;
            zzaptVar = this;
        }
        if (entry != null) {
            throw null;
        }
        ((zzaot) obj).zzc.zzl(zzaobVar);
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final boolean zzk(Object obj, Object obj2) {
        boolean zZzD;
        for (int i = 0; i < this.zzc.length; i += 3) {
            int iZzr = zzr(i);
            int i2 = (iZzr >>> 20) & 255;
            if (i2 <= 50 || i2 >= 69) {
                long j = iZzr & 1048575;
                switch (i2) {
                    case 0:
                        if (!zzI(obj, obj2, i) || Double.doubleToLongBits(zzaqv.zza(obj, j)) != Double.doubleToLongBits(zzaqv.zza(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 1:
                        if (!zzI(obj, obj2, i) || Float.floatToIntBits(zzaqv.zzb(obj, j)) != Float.floatToIntBits(zzaqv.zzb(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 2:
                        if (!zzI(obj, obj2, i) || zzaqv.zzd(obj, j) != zzaqv.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 3:
                        if (!zzI(obj, obj2, i) || zzaqv.zzd(obj, j) != zzaqv.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 4:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 5:
                        if (!zzI(obj, obj2, i) || zzaqv.zzd(obj, j) != zzaqv.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 6:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 7:
                        if (!zzI(obj, obj2, i) || zzaqv.zzt(obj, j) != zzaqv.zzt(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 8:
                        if (!zzI(obj, obj2, i) || !zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 9:
                        if (!zzI(obj, obj2, i) || !zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 10:
                        if (!zzI(obj, obj2, i) || !zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 11:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 12:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 13:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 14:
                        if (!zzI(obj, obj2, i) || zzaqv.zzd(obj, j) != zzaqv.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 15:
                        if (!zzI(obj, obj2, i) || zzaqv.zzc(obj, j) != zzaqv.zzc(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 16:
                        if (!zzI(obj, obj2, i) || zzaqv.zzd(obj, j) != zzaqv.zzd(obj2, j)) {
                            return false;
                        }
                        continue;
                        break;
                    case 17:
                        if (!zzI(obj, obj2, i) || !zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    case 18:
                    case 19:
                    case 20:
                    case 21:
                    case 22:
                    case 23:
                    case 24:
                    case 25:
                    case 26:
                    case 27:
                    case 28:
                    case 29:
                    case 30:
                    case 31:
                    case 32:
                    case 33:
                    case 34:
                    case 35:
                    case 36:
                    case 37:
                    case 38:
                    case 39:
                    case 40:
                    case 41:
                    case 42:
                    case 43:
                    case 44:
                    case 45:
                    case 46:
                    case 47:
                    case AndroidUiModes.UI_MODE_NIGHT_MASK /* 48 */:
                    case 49:
                        zZzD = zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j));
                        break;
                    case 50:
                        zZzD = zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j));
                        break;
                    case 51:
                    case 52:
                    case FirestoreIndexValueWriter.INDEX_TYPE_VECTOR /* 53 */:
                    case 54:
                    case FirestoreIndexValueWriter.INDEX_TYPE_MAP /* 55 */:
                    case 56:
                    case 57:
                    case 58:
                    case 59:
                    case 60:
                    case 61:
                    case RectListKt.BitOffsetForGesturable /* 62 */:
                    case 63:
                    case 64:
                    case RegisterRequest.U2F_V1_CHALLENGE_BYTE_LENGTH /* 65 */:
                    case 66:
                    case 67:
                    case 68:
                        if (!zzO(obj, obj2, i) || !zzaqc.zzD(zzaqv.zzf(obj, j), zzaqv.zzf(obj2, j))) {
                            return false;
                        }
                        continue;
                        break;
                    default:
                        continue;
                }
                if (!zZzD) {
                    return false;
                }
            }
        }
        int i3 = this.zzl;
        while (true) {
            int[] iArr = this.zzj;
            if (i3 >= iArr.length) {
                if (!((zzaot) obj).zzc.equals(((zzaot) obj2).zzc)) {
                    return false;
                }
                if (this.zzh) {
                    return ((zzaoq) obj).zza.equals(((zzaoq) obj2).zza);
                }
                return true;
            }
            int i4 = iArr[i3];
            if (!zzO(obj, obj2, i4)) {
                return false;
            }
            if (!zzP(obj, 0, i4)) {
                long jZzr = zzr(i4) & 1048575;
                if (!zzaqc.zzD(zzaqv.zzf(obj, jZzr), zzaqv.zzf(obj2, jZzr))) {
                    return false;
                }
            }
            i3++;
        }
    }

    /* JADX WARN: Code duplicated, block: B:42:0x008b  */
    /* JADX WARN: Code duplicated, block: B:44:0x009a  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a5  */
    /* JADX WARN: Code duplicated, block: B:50:0x00b0 A[LOOP:1: B:45:0x009f->B:50:0x00b0, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:67:0x00af A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:0x00c4 A[SYNTHETIC] */
    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzaqb
    public final boolean zzl(Object obj) {
        int i;
        int i2;
        List list;
        zzaqb zzaqbVarZzu;
        int i3;
        int i4 = 0;
        int i5 = 0;
        int i6 = 1048575;
        while (i4 < this.zzk) {
            int i7 = this.zzj[i4];
            int iZzr = this.zzr(i7);
            int[] iArr = this.zzc;
            int i8 = iArr[i7 + 2];
            int i9 = i8 & 1048575;
            int i10 = 1 << (i8 >>> 20);
            if (i9 != i6) {
                if (i9 != 1048575) {
                    i5 = zzb.getInt(obj, i9);
                }
                i2 = i5;
                i = i9;
            } else {
                i = i6;
                i2 = i5;
            }
            zzapt<T> zzaptVar = this;
            Object obj2 = obj;
            if ((268435456 & iZzr) != 0 && !zzaptVar.zzL(obj2, i7, i, i2, i10)) {
                return false;
            }
            int i11 = (iZzr >>> 20) & 255;
            if (i11 == 9 || i11 == 17) {
                if (zzaptVar.zzL(obj2, i7, i, i2, i10) && !zzM(obj2, iZzr, zzaptVar.zzu(i7))) {
                    return false;
                }
            } else if (i11 == 27) {
                list = (List) zzaqv.zzf(obj2, iZzr & 1048575);
                if (list.isEmpty()) {
                    continue;
                } else {
                    zzaqbVarZzu = zzaptVar.zzu(i7);
                    for (i3 = 0; i3 < list.size(); i3++) {
                        if (!zzaqbVarZzu.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                }
            } else if (i11 == 60 || i11 == 68) {
                if (zzaptVar.zzP(obj2, iArr[i7], i7) && !zzM(obj2, iZzr, zzaptVar.zzu(i7))) {
                    return false;
                }
            } else if (i11 == 49) {
                list = (List) zzaqv.zzf(obj2, iZzr & 1048575);
                if (list.isEmpty()) {
                    zzaqbVarZzu = zzaptVar.zzu(i7);
                    while (i3 < list.size()) {
                        if (!zzaqbVarZzu.zzl(list.get(i3))) {
                            return false;
                        }
                    }
                } else {
                    continue;
                }
            } else if (i11 == 50 && !((zzapl) zzaqv.zzf(obj2, iZzr & 1048575)).isEmpty()) {
                throw null;
            }
            i4++;
            this = zzaptVar;
            obj = obj2;
            i6 = i;
            i5 = i2;
        }
        return !this.zzh || ((zzaoq) obj).zza.zze();
    }
}
