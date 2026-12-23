package com.google.android.gms.internal.p002firebaseauthapi;

import com.google.android.gms.internal.p002firebaseauthapi.zzamz;
import com.google.android.gms.internal.p002firebaseauthapi.zzana;
import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public abstract class zzana<MessageType extends zzana<MessageType, BuilderType>, BuilderType extends zzamz<MessageType, BuilderType>> implements zzapq {
    protected transient int zzb = 0;

    private final String zzS(String str) {
        return "Serializing " + getClass().getName() + " to a " + str + " threw an IOException (should never happen).";
    }

    int zzn(zzaqb zzaqbVar) {
        throw null;
    }

    @Override // com.google.android.gms.internal.p002firebaseauthapi.zzapq
    public final zzanp zzo() {
        try {
            int iZzs = zzs();
            zzanp zzanpVar = zzanp.zza;
            byte[] bArr = new byte[iZzs];
            zzanv zzanvVar = new zzanv(bArr, 0, iZzs, null);
            zzN(zzanvVar);
            zzanvVar.zzB();
            return new zzann(bArr);
        } catch (IOException e) {
            throw new RuntimeException(zzS("ByteString"), e);
        }
    }

    public final void zzp(OutputStream outputStream) throws IOException {
        int iZzs = zzs();
        if (iZzs > 4096) {
            iZzs = 4096;
        }
        zzany zzanyVar = new zzany(outputStream, iZzs);
        zzN(zzanyVar);
        zzanyVar.zzc();
    }

    public final byte[] zzq() {
        try {
            int iZzs = zzs();
            if (iZzs == 0) {
                return zzaoy.zza;
            }
            byte[] bArr = new byte[iZzs];
            zzanv zzanvVar = new zzanv(bArr, 0, iZzs, null);
            zzN(zzanvVar);
            zzanvVar.zzB();
            return bArr;
        } catch (IOException e) {
            throw new RuntimeException(zzS("byte array"), e);
        }
    }
}
