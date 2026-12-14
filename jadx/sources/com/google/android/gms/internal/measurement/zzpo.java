package com.google.android.gms.internal.measurement;

import java.util.concurrent.atomic.AtomicReferenceArray;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpo {
    private final AtomicReferenceArray zza;
    private final zzog zzb;

    public zzpo(zzog zzogVar, int i10) {
        this.zzb = zzogVar;
        this.zza = new AtomicReferenceArray(i10);
    }

    public final zzom zza(int i10, String str, boolean z10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZza = this.zzb.zza(str, z10);
        return !AbstractC5128a.m22358a(atomicReferenceArray, i10, null, zzomVarZza) ? (zzom) AbstractC8985n.m38504j((zzom) atomicReferenceArray.get(i10)) : zzomVarZza;
    }

    public final zzom zzb(int i10, String str, long j10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzb = this.zzb.zzb(str, j10);
        return !AbstractC5128a.m22358a(atomicReferenceArray, i10, null, zzomVarZzb) ? (zzom) AbstractC8985n.m38504j((zzom) atomicReferenceArray.get(i10)) : zzomVarZzb;
    }

    public final zzom zzc(int i10, String str, double d10) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(2);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzc = this.zzb.zzc("measurement.test.double_flag", -3.0d);
        return !AbstractC5128a.m22358a(atomicReferenceArray, 2, null, zzomVarZzc) ? (zzom) AbstractC8985n.m38504j((zzom) atomicReferenceArray.get(2)) : zzomVarZzc;
    }

    public final zzom zzd(int i10, String str, String str2) {
        AtomicReferenceArray atomicReferenceArray = this.zza;
        zzom zzomVar = (zzom) atomicReferenceArray.get(i10);
        if (zzomVar != null) {
            return zzomVar;
        }
        zzom zzomVarZzd = this.zzb.zzd(str, str2);
        return !AbstractC5128a.m22358a(atomicReferenceArray, i10, null, zzomVarZzd) ? (zzom) AbstractC8985n.m38504j((zzom) atomicReferenceArray.get(i10)) : zzomVarZzd;
    }
}
