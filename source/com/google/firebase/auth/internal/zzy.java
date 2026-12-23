package com.google.firebase.auth.internal;

import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.firebase.auth.AdditionalUserInfo;
import com.google.firebase.auth.AuthCredential;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseUser;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes5.dex */
public final class zzy implements AuthResult {
    public static final Parcelable.Creator<zzy> CREATOR = new zzz();
    private zzae zza;
    private zzw zzb;
    private com.google.firebase.auth.zzd zzc;

    public zzy(zzae zzaeVar) {
        zzae zzaeVar2 = (zzae) Preconditions.checkNotNull(zzaeVar);
        this.zza = zzaeVar2;
        List listZzq = zzaeVar2.zzq();
        this.zzb = null;
        for (int i = 0; i < listZzq.size(); i++) {
            if (!TextUtils.isEmpty(((zzaa) listZzq.get(i)).zza())) {
                this.zzb = new zzw(((zzaa) listZzq.get(i)).getProviderId(), ((zzaa) listZzq.get(i)).zza(), zzaeVar.zzu());
            }
        }
        if (this.zzb == null) {
            this.zzb = new zzw(zzaeVar.zzu());
        }
        this.zzc = zzaeVar.zzl();
    }

    zzy(zzae zzaeVar, zzw zzwVar, com.google.firebase.auth.zzd zzdVar) {
        this.zza = zzaeVar;
        this.zzb = zzwVar;
        this.zzc = zzdVar;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AdditionalUserInfo getAdditionalUserInfo() {
        return this.zzb;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final AuthCredential getCredential() {
        return this.zzc;
    }

    @Override // com.google.firebase.auth.AuthResult
    public final FirebaseUser getUser() {
        return this.zza;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeParcelable(parcel, 1, this.zza, i, false);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zzb, i, false);
        SafeParcelWriter.writeParcelable(parcel, 3, this.zzc, i, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }
}
