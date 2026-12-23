package com.google.android.gms.internal.p002firebaseauthapi;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public enum zzarb {
    DOUBLE(zzarc.DOUBLE, 1),
    FLOAT(zzarc.FLOAT, 5),
    INT64(zzarc.LONG, 0),
    UINT64(zzarc.LONG, 0),
    INT32(zzarc.INT, 0),
    FIXED64(zzarc.LONG, 1),
    FIXED32(zzarc.INT, 5),
    BOOL(zzarc.BOOLEAN, 0),
    STRING(zzarc.STRING, 2),
    GROUP(zzarc.MESSAGE, 3),
    MESSAGE(zzarc.MESSAGE, 2),
    BYTES(zzarc.BYTE_STRING, 2),
    UINT32(zzarc.INT, 0),
    ENUM(zzarc.ENUM, 0),
    SFIXED32(zzarc.INT, 5),
    SFIXED64(zzarc.LONG, 1),
    SINT32(zzarc.INT, 0),
    SINT64(zzarc.LONG, 0);

    private final zzarc zzt;

    zzarb(zzarc zzarcVar, int i) {
        this.zzt = zzarcVar;
    }

    public final zzarc zza() {
        return this.zzt;
    }
}
