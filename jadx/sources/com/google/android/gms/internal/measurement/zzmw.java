package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC5436F;
import com.google.common.collect.AbstractC5447j;
import com.google.common.collect.AbstractC5449l;
import com.google.common.collect.AbstractC5455r;
import java.util.HashMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzmw {
    private static final zzmw zza = new zzmw(AbstractC5449l.m23990L());
    private final AbstractC5449l zzb;

    zzmw(AbstractC5449l abstractC5449l) {
        this.zzb = abstractC5449l;
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0109  */
    public static zzmw zza(zzmw zzmwVar, AbstractC5447j abstractC5447j) {
        long j10;
        if (abstractC5447j.isEmpty()) {
            return zzmwVar;
        }
        HashMap mapM24024c = AbstractC5455r.m24024c(abstractC5447j);
        AbstractC5449l abstractC5449l = zzmwVar.zzb;
        AbstractC5449l.a aVarM23989K = AbstractC5449l.m23989K();
        AbstractC5436F it = abstractC5449l.iterator();
        while (it.hasNext()) {
            zzmv zzmvVar = (zzmv) it.next();
            Object objRemove = mapM24024c.remove(zzmvVar.zza());
            if (objRemove == null) {
                aVarM23989K.mo23918a(zzmvVar);
            } else if (objRemove instanceof String) {
                aVarM23989K.mo23918a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 4, 0L, objRemove));
            } else if (objRemove instanceof byte[]) {
                aVarM23989K.mo23918a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 5, 0L, objRemove));
            } else if (objRemove instanceof Boolean) {
                aVarM23989K.mo23918a(new zzmv(zzmvVar.zza, zzmvVar.zzb, ((Boolean) objRemove).booleanValue() ? 1 : 0, 0L, null));
            } else if (objRemove instanceof Long) {
                aVarM23989K.mo23918a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 2, ((Long) objRemove).longValue(), null));
            } else {
                if (!(objRemove instanceof Double)) {
                    String strZza = zzmvVar.zza();
                    String string = objRemove.toString();
                    StringBuilder sb2 = new StringBuilder(String.valueOf(strZza).length() + 46 + string.length());
                    sb2.append("Cannot serialize override for existing flag ");
                    sb2.append(strZza);
                    sb2.append(": ");
                    sb2.append(string);
                    throw new IllegalStateException(sb2.toString());
                }
                aVarM23989K.mo23918a(new zzmv(zzmvVar.zza, zzmvVar.zzb, 3, Double.doubleToRawLongBits(((Double) objRemove).doubleValue()), null));
            }
        }
        for (String str : mapM24024c.keySet()) {
            Object obj = mapM24024c.get(str);
            int length = str.length();
            if (length > 19 || length == 0) {
                j10 = 0;
                break;
            }
            boolean z10 = false;
            long jCharAt = str.charAt(0) - '0';
            if (jCharAt < 1 || jCharAt > 9) {
                j10 = 0;
                break;
            }
            int i10 = 1;
            while (true) {
                if (i10 >= length) {
                    if (jCharAt >= 0 && jCharAt <= 2305843009213693951L) {
                        j10 = jCharAt;
                        break;
                    }
                    break;
                }
                int iCharAt = str.charAt(i10) - '0';
                if (!((iCharAt > 9) | (iCharAt < 0 ? true : z10))) {
                    jCharAt = (jCharAt * 10) + ((long) iCharAt);
                    i10++;
                    z10 = false;
                }
                j10 = 0;
                break;
            }
            String str2 = j10 == 0 ? str : null;
            if (obj instanceof String) {
                aVarM23989K.mo23918a(new zzmv(j10, str2, 4, 0L, obj));
            } else if (obj instanceof byte[]) {
                aVarM23989K.mo23918a(new zzmv(j10, str2, 5, 0L, obj));
            } else if (obj instanceof Boolean) {
                aVarM23989K.mo23918a(new zzmv(j10, str2, ((Boolean) obj).booleanValue() ? 1 : 0, 0L, null));
            } else if (obj instanceof Long) {
                aVarM23989K.mo23918a(new zzmv(j10, str2, 2, ((Long) obj).longValue(), null));
            } else {
                if (!(obj instanceof Double)) {
                    String strValueOf = String.valueOf(obj);
                    StringBuilder sb3 = new StringBuilder(str.length() + 28 + strValueOf.length());
                    sb3.append("Cannot serialize override ");
                    sb3.append(str);
                    sb3.append(": ");
                    sb3.append(strValueOf);
                    throw new IllegalStateException(sb3.toString());
                }
                aVarM23989K.mo23918a(new zzmv(j10, str2, 3, Double.doubleToRawLongBits(((Double) obj).doubleValue()), null));
            }
        }
        return new zzmw(aVarM23989K.m24006m());
    }

    public static zzmw zzb() {
        return zza;
    }

    public static zzmw zzd(zzacv zzacvVar) throws zzaeh {
        long j10;
        String strZzl;
        zzmv zzmvVar;
        int iZzx = zzacvVar.zzx();
        if (iZzx < 0) {
            throw new zzaeh("Negative number of flags");
        }
        AbstractC5449l.a aVarM23989K = AbstractC5449l.m23989K();
        long j11 = 0;
        for (int i10 = 0; i10 < iZzx; i10++) {
            long jZzz = zzacvVar.zzz();
            int i11 = (int) jZzz;
            long j12 = jZzz >>> 3;
            if (j12 == 0) {
                j10 = 0;
                strZzl = zzacvVar.zzl();
            } else {
                long j13 = j12 + j11;
                if (j13 > 2305843009213693951L) {
                    throw new zzaeh("Flag name larger than max size");
                }
                j10 = j13;
                strZzl = null;
            }
            int i12 = i11 & 7;
            if (i12 == 0 || i12 == 1) {
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, null);
            } else if (i12 == 2) {
                zzmvVar = new zzmv(j10, strZzl, i12, zzacvVar.zzz(), null);
            } else if (i12 == 3) {
                zzmvVar = new zzmv(j10, strZzl, i12, Double.doubleToRawLongBits(zzacvVar.zzd()), null);
            } else if (i12 == 4) {
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, zzacvVar.zzl());
            } else {
                if (i12 != 5) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i12).length() + 23);
                    sb2.append("Unrecognized flag type ");
                    sb2.append(i12);
                    throw new zzaeh(sb2.toString());
                }
                zzmvVar = new zzmv(j10, strZzl, i12, 0L, zzacvVar.zzo());
            }
            long j14 = zzmvVar.zza;
            if (j14 != 0) {
                j11 = j14;
            }
            aVarM23989K.mo23918a(zzmvVar);
        }
        return new zzmw(aVarM23989K.m24006m());
    }

    public final boolean equals(Object obj) {
        if (obj instanceof zzmw) {
            return this.zzb.equals(((zzmw) obj).zzb);
        }
        return false;
    }

    public final int hashCode() {
        return this.zzb.hashCode();
    }

    public final void zzc(AbstractC5447j.a aVar) {
        AbstractC5436F it = this.zzb.iterator();
        while (it.hasNext()) {
            zzmv zzmvVar = (zzmv) it.next();
            aVar.m23964f(zzmvVar.zza(), zzmvVar.zzb());
        }
    }

    public final AbstractC5449l zze() {
        return this.zzb;
    }

    public final int zzf() {
        return this.zzb.size();
    }
}
