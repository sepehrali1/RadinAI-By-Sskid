package com.google.android.gms.internal.p002firebaseauthapi;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.LibraryVersion;
import java.util.List;
import kotlin.time.DurationKt;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
public final class zzaio {
    private final int zza;

    /* JADX WARN: Multi-variable type inference failed */
    public zzaio(String str) {
        int i = -1;
        try {
            List listZzc = zzw.zzb("[.-]").zzc(str);
            if (listZzc.size() == 1) {
                i = Integer.parseInt(str);
                str = str;
            } else {
                str = str;
                if (listZzc.size() >= 3) {
                    int i2 = (Integer.parseInt((String) listZzc.get(0)) * DurationKt.NANOS_IN_MILLIS) + (Integer.parseInt((String) listZzc.get(1)) * 1000);
                    int i3 = Integer.parseInt((String) listZzc.get(2));
                    i = i2 + i3;
                    str = i3;
                }
            }
        } catch (IllegalArgumentException e) {
            if (Log.isLoggable("LibraryVersionContainer", 3)) {
                Log.d("LibraryVersionContainer", String.format("Version code parsing failed for: %s with exception %s.", str, e));
            }
        }
        this.zza = i;
    }

    public static zzaio zza() throws Throwable {
        String version = LibraryVersion.getInstance().getVersion("firebase-auth");
        if (TextUtils.isEmpty(version) || version.equals("UNKNOWN")) {
            version = "-1";
        }
        return new zzaio(version);
    }

    public final String zzb() {
        return String.format("X%s", Integer.toString(this.zza));
    }
}
