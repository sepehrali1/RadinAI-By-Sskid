package com.google.android.gms.internal.p002firebaseauthapi;

import java.io.IOException;
import java.util.List;

/* JADX INFO: compiled from: com.google.firebase:firebase-auth@@25.0.0 */
/* JADX INFO: loaded from: classes4.dex */
final class zzanu {
    private final zzant zza;
    private int zzb;
    private int zzc;
    private int zzd = 0;

    private zzanu(zzant zzantVar) {
        this.zza = zzantVar;
        zzantVar.zzd = this;
    }

    private final void zzO(Object obj, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        zzant zzantVar = this.zza;
        zzantVar.zzF();
        int i = this.zzc;
        this.zzc = ((this.zzb >>> 3) << 3) | 4;
        zzantVar.zzb++;
        try {
            zzaqbVar.zzh(obj, this, zzaofVar);
            if (this.zzb != this.zzc) {
                throw new zzape("Failed to parse the message.");
            }
            this.zza.zzb--;
            this.zzc = i;
        } catch (Throwable th) {
            this.zza.zzb--;
            this.zzc = i;
            throw th;
        }
    }

    private final void zzP(Object obj, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        zzant zzantVar = this.zza;
        int iZzj = zzantVar.zzj();
        zzantVar.zzF();
        int iZze = zzantVar.zze(iZzj);
        zzantVar.zza++;
        zzaqbVar.zzh(obj, this, zzaofVar);
        zzantVar.zzy(0);
        zzantVar.zza--;
        if (zzantVar.zzc() != 0) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
        zzantVar.zzz(iZze);
    }

    private final void zzQ(int i) throws IOException {
        if (this.zza.zzd() != i) {
            throw new zzape("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private final void zzR(int i) throws IOException {
        if ((this.zzb & 7) != i) {
            throw new zzapd("Protocol message tag had invalid wire type.");
        }
    }

    private static final void zzS(int i) throws IOException {
        if ((i & 3) != 0) {
            throw new zzape("Failed to parse the message.");
        }
    }

    private static final void zzT(int i) throws IOException {
        if ((i & 7) != 0) {
            throw new zzape("Failed to parse the message.");
        }
    }

    public static zzanu zzq(zzant zzantVar) {
        Object obj = zzantVar.zzd;
        return obj != null ? (zzanu) obj : new zzanu(zzantVar);
    }

    public final void zzA(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzapj) {
            zzapj zzapjVar = (zzapj) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzT(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzapjVar.zzf(zzantVar.zzo());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzapjVar.zzf(zzantVar2.zzo());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzT(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Long.valueOf(zzantVar3.zzo()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Long.valueOf(zzantVar4.zzo()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzB(List list) throws IOException {
        int iZzm;
        if (list instanceof zzaom) {
            zzaom zzaomVar = (zzaom) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzS(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzaomVar.zzf(zzantVar.zzb());
                }
                zzQ(iZzd);
                return;
            }
            if (i != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaomVar.zzf(zzantVar2.zzb());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar2.zzm();
                }
            } while (iZzm == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzS(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Float.valueOf(zzantVar3.zzb()));
                }
                zzQ(iZzd2);
                return;
            }
            if (i2 != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Float.valueOf(zzantVar4.zzb()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
        }
        this.zzd = iZzm;
    }

    @Deprecated
    public final void zzC(List list, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        int iZzm;
        int i = this.zzb;
        if ((i & 7) != 3) {
            throw new zzapd("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZze = zzaqbVar.zze();
            zzO(objZze, zzaqbVar, zzaofVar);
            zzaqbVar.zzf(objZze);
            list.add(objZze);
            zzant zzantVar = this.zza;
            if (zzantVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZzm = zzantVar.zzm();
            }
        } while (iZzm == i);
        this.zzd = iZzm;
    }

    public final void zzD(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzh());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzh());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzh()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzh()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzE(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzapj) {
            zzapj zzapjVar = (zzapj) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzapjVar.zzf(zzantVar.zzp());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzapjVar.zzf(zzantVar2.zzp());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Long.valueOf(zzantVar3.zzp()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Long.valueOf(zzantVar4.zzp()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzF(List list, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        int iZzm;
        int i = this.zzb;
        if ((i & 7) != 2) {
            throw new zzapd("Protocol message tag had invalid wire type.");
        }
        do {
            Object objZze = zzaqbVar.zze();
            zzP(objZze, zzaqbVar, zzaofVar);
            zzaqbVar.zzf(objZze);
            list.add(objZze);
            zzant zzantVar = this.zza;
            if (zzantVar.zzA() || this.zzd != 0) {
                return;
            } else {
                iZzm = zzantVar.zzm();
            }
        } while (iZzm == i);
        this.zzd = iZzm;
    }

    public final void zzG(List list) throws IOException {
        int iZzm;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzS(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzk());
                }
                zzQ(iZzd);
                return;
            }
            if (i != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzk());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar2.zzm();
                }
            } while (iZzm == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzS(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzk()));
                }
                zzQ(iZzd2);
                return;
            }
            if (i2 != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzk()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
        }
        this.zzd = iZzm;
    }

    public final void zzH(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzapj) {
            zzapj zzapjVar = (zzapj) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzT(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzapjVar.zzf(zzantVar.zzs());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzapjVar.zzf(zzantVar2.zzs());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzT(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Long.valueOf(zzantVar3.zzs()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Long.valueOf(zzantVar4.zzs()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzI(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzl());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzl());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzl()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzl()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzJ(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzapj) {
            zzapj zzapjVar = (zzapj) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzapjVar.zzf(zzantVar.zzt());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzapjVar.zzf(zzantVar2.zzt());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Long.valueOf(zzantVar3.zzt()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Long.valueOf(zzantVar4.zzt()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzK(List list, boolean z) throws IOException {
        int iZzm;
        int iZzm2;
        if ((this.zzb & 7) != 2) {
            throw new zzapd("Protocol message tag had invalid wire type.");
        }
        if ((list instanceof zzapg) && !z) {
            zzapg zzapgVar = (zzapg) list;
            do {
                zzp();
                zzapgVar.zza();
                zzant zzantVar = this.zza;
                if (zzantVar.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            do {
                list.add(z ? zzs() : zzr());
                zzant zzantVar2 = this.zza;
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar2.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzL(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzn());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzn());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzn()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzn()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzM(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzapj) {
            zzapj zzapjVar = (zzapj) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzapjVar.zzf(zzantVar.zzu());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzapjVar.zzf(zzantVar2.zzu());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Long.valueOf(zzantVar3.zzu()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Long.valueOf(zzantVar4.zzu()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final boolean zzN() throws IOException {
        zzR(0);
        return this.zza.zzB();
    }

    public final double zza() throws IOException {
        zzR(1);
        return this.zza.zza();
    }

    public final float zzb() throws IOException {
        zzR(5);
        return this.zza.zzb();
    }

    public final int zzc() throws IOException {
        int iZzm = this.zzd;
        if (iZzm != 0) {
            this.zzb = iZzm;
            this.zzd = 0;
        } else {
            iZzm = this.zza.zzm();
            this.zzb = iZzm;
        }
        if (iZzm == 0 || iZzm == this.zzc) {
            return Integer.MAX_VALUE;
        }
        return iZzm >>> 3;
    }

    public final int zzd() {
        return this.zzb;
    }

    public final int zze() throws IOException {
        zzR(0);
        return this.zza.zzf();
    }

    public final int zzf() throws IOException {
        zzR(5);
        return this.zza.zzg();
    }

    public final int zzg() throws IOException {
        zzR(0);
        return this.zza.zzh();
    }

    public final int zzh() throws IOException {
        zzR(5);
        return this.zza.zzk();
    }

    public final int zzi() throws IOException {
        zzR(0);
        return this.zza.zzl();
    }

    public final int zzj() throws IOException {
        zzR(0);
        return this.zza.zzn();
    }

    public final long zzk() throws IOException {
        zzR(1);
        return this.zza.zzo();
    }

    public final long zzl() throws IOException {
        zzR(0);
        return this.zza.zzp();
    }

    public final long zzm() throws IOException {
        zzR(1);
        return this.zza.zzs();
    }

    public final long zzn() throws IOException {
        zzR(0);
        return this.zza.zzt();
    }

    public final long zzo() throws IOException {
        zzR(0);
        return this.zza.zzu();
    }

    public final zzanp zzp() throws IOException {
        zzR(2);
        return this.zza.zzv();
    }

    public final String zzr() throws IOException {
        zzR(2);
        return this.zza.zzw();
    }

    public final String zzs() throws IOException {
        zzR(2);
        return this.zza.zzx();
    }

    public final void zzt(Object obj, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        zzR(3);
        zzO(obj, zzaqbVar, zzaofVar);
    }

    public final void zzu(Object obj, zzaqb zzaqbVar, zzaof zzaofVar) throws IOException {
        zzR(2);
        zzP(obj, zzaqbVar, zzaofVar);
    }

    public final void zzv(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzang) {
            zzang zzangVar = (zzang) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzangVar.zze(zzantVar.zzB());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzangVar.zze(zzantVar2.zzB());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Boolean.valueOf(zzantVar3.zzB()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Boolean.valueOf(zzantVar4.zzB()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzx(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzaoc) {
            zzaoc zzaocVar = (zzaoc) list;
            int i = this.zzb & 7;
            if (i != 1) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzT(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzaocVar.zzf(zzantVar.zza());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaocVar.zzf(zzantVar2.zza());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 1) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzT(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Double.valueOf(zzantVar3.zza()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Double.valueOf(zzantVar4.zza()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzy(List list) throws IOException {
        int iZzm;
        int iZzm2;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i != 0) {
                if (i != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar = this.zza;
                int iZzd = zzantVar.zzd() + zzantVar.zzn();
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzf());
                }
                zzQ(iZzd);
                return;
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzf());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm2 = zzantVar2.zzm();
                }
            } while (iZzm2 == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 != 0) {
                if (i2 != 2) {
                    throw new zzapd("Protocol message tag had invalid wire type.");
                }
                zzant zzantVar3 = this.zza;
                int iZzd2 = zzantVar3.zzd() + zzantVar3.zzn();
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzf()));
                }
                zzQ(iZzd2);
                return;
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzf()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
            iZzm2 = iZzm;
        }
        this.zzd = iZzm2;
    }

    public final void zzz(List list) throws IOException {
        int iZzm;
        if (list instanceof zzaou) {
            zzaou zzaouVar = (zzaou) list;
            int i = this.zzb & 7;
            if (i == 2) {
                zzant zzantVar = this.zza;
                int iZzn = zzantVar.zzn();
                zzS(iZzn);
                int iZzd = zzantVar.zzd() + iZzn;
                while (zzantVar.zzd() < iZzd) {
                    zzaouVar.zzf(zzantVar.zzg());
                }
                zzQ(iZzd);
                return;
            }
            if (i != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar2 = this.zza;
                zzaouVar.zzf(zzantVar2.zzg());
                if (zzantVar2.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar2.zzm();
                }
            } while (iZzm == this.zzb);
        } else {
            int i2 = this.zzb & 7;
            if (i2 == 2) {
                zzant zzantVar3 = this.zza;
                int iZzn2 = zzantVar3.zzn();
                zzS(iZzn2);
                int iZzd2 = zzantVar3.zzd() + iZzn2;
                while (zzantVar3.zzd() < iZzd2) {
                    list.add(Integer.valueOf(zzantVar3.zzg()));
                }
                zzQ(iZzd2);
                return;
            }
            if (i2 != 5) {
                throw new zzapd("Protocol message tag had invalid wire type.");
            }
            do {
                zzant zzantVar4 = this.zza;
                list.add(Integer.valueOf(zzantVar4.zzg()));
                if (zzantVar4.zzA()) {
                    return;
                } else {
                    iZzm = zzantVar4.zzm();
                }
            } while (iZzm == this.zzb);
        }
        this.zzd = iZzm;
    }

    public final void zzw(List list) throws IOException {
        int iZzm;
        if ((this.zzb & 7) != 2) {
            throw new zzapd("Protocol message tag had invalid wire type.");
        }
        do {
            list.add(zzp());
            zzant zzantVar = this.zza;
            if (zzantVar.zzA()) {
                return;
            } else {
                iZzm = zzantVar.zzm();
            }
        } while (iZzm == this.zzb);
        this.zzd = iZzm;
    }
}
