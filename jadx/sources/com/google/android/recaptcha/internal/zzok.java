package com.google.android.recaptcha.internal;

import java.util.Comparator;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzok implements Comparator {
    zzok() {
    }

    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        zzoq zzoqVarZza = zzoq.zza(obj);
        zzoq zzoqVarZza2 = zzoq.zza(obj2);
        if (zzoqVarZza != zzoqVarZza2) {
            return zzoqVarZza.compareTo(zzoqVarZza2);
        }
        int iOrdinal = zzoqVarZza.ordinal();
        if (iOrdinal == 0) {
            return ((Boolean) obj).compareTo((Boolean) obj2);
        }
        if (iOrdinal == 1) {
            return ((String) obj).compareTo((String) obj2);
        }
        if (iOrdinal == 2) {
            return ((Long) obj).compareTo((Long) obj2);
        }
        if (iOrdinal == 3) {
            return ((Double) obj).compareTo((Double) obj2);
        }
        throw null;
    }
}
