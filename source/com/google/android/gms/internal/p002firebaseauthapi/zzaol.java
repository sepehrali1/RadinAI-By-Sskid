package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public enum zzaol {
    DOUBLE(0, 1, zzapf.DOUBLE),
    FLOAT(1, 1, zzapf.FLOAT),
    INT64(2, 1, zzapf.LONG),
    UINT64(3, 1, zzapf.LONG),
    INT32(4, 1, zzapf.INT),
    FIXED64(5, 1, zzapf.LONG),
    FIXED32(6, 1, zzapf.INT),
    BOOL(7, 1, zzapf.BOOLEAN),
    STRING(8, 1, zzapf.STRING),
    MESSAGE(9, 1, zzapf.MESSAGE),
    BYTES(10, 1, zzapf.BYTE_STRING),
    UINT32(11, 1, zzapf.INT),
    ENUM(12, 1, zzapf.ENUM),
    SFIXED32(13, 1, zzapf.INT),
    SFIXED64(14, 1, zzapf.LONG),
    SINT32(15, 1, zzapf.INT),
    SINT64(16, 1, zzapf.LONG),
    GROUP(17, 1, zzapf.MESSAGE),
    DOUBLE_LIST(18, 2, zzapf.DOUBLE),
    FLOAT_LIST(19, 2, zzapf.FLOAT),
    INT64_LIST(20, 2, zzapf.LONG),
    UINT64_LIST(21, 2, zzapf.LONG),
    INT32_LIST(22, 2, zzapf.INT),
    FIXED64_LIST(23, 2, zzapf.LONG),
    FIXED32_LIST(24, 2, zzapf.INT),
    BOOL_LIST(25, 2, zzapf.BOOLEAN),
    STRING_LIST(26, 2, zzapf.STRING),
    MESSAGE_LIST(27, 2, zzapf.MESSAGE),
    BYTES_LIST(28, 2, zzapf.BYTE_STRING),
    UINT32_LIST(29, 2, zzapf.INT),
    ENUM_LIST(30, 2, zzapf.ENUM),
    SFIXED32_LIST(31, 2, zzapf.INT),
    SFIXED64_LIST(32, 2, zzapf.LONG),
    SINT32_LIST(33, 2, zzapf.INT),
    SINT64_LIST(34, 2, zzapf.LONG),
    DOUBLE_LIST_PACKED(35, 3, zzapf.DOUBLE),
    FLOAT_LIST_PACKED(36, 3, zzapf.FLOAT),
    INT64_LIST_PACKED(37, 3, zzapf.LONG),
    UINT64_LIST_PACKED(38, 3, zzapf.LONG),
    INT32_LIST_PACKED(39, 3, zzapf.INT),
    FIXED64_LIST_PACKED(40, 3, zzapf.LONG),
    FIXED32_LIST_PACKED(41, 3, zzapf.INT),
    BOOL_LIST_PACKED(42, 3, zzapf.BOOLEAN),
    UINT32_LIST_PACKED(43, 3, zzapf.INT),
    ENUM_LIST_PACKED(44, 3, zzapf.ENUM),
    SFIXED32_LIST_PACKED(45, 3, zzapf.INT),
    SFIXED64_LIST_PACKED(46, 3, zzapf.LONG),
    SINT32_LIST_PACKED(47, 3, zzapf.INT),
    SINT64_LIST_PACKED(48, 3, zzapf.LONG),
    GROUP_LIST(49, 2, zzapf.MESSAGE),
    MAP(50, 4, zzapf.VOID);

    private static final zzaol[] zzZ;
    private final int zzab;

    static {
        zzaol[] zzaolVarArrValues = values();
        zzZ = new zzaol[zzaolVarArrValues.length];
        for (zzaol zzaolVar : zzaolVarArrValues) {
            zzZ[zzaolVar.zzab] = zzaolVar;
        }
    }

    zzaol(int i, int i2, zzapf zzapfVar) {
        this.zzab = i;
        int i3 = i2 - 1;
        if (i3 == 1 || i3 == 3) {
            zzapfVar.zza();
        }
        if (i2 == 1) {
            zzapf zzapfVar2 = zzapf.VOID;
            zzapfVar.ordinal();
        }
    }

    public final int zza() {
        return this.zzab;
    }
}
