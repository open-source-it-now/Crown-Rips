package com.google.android.gms.internal.measurement;

import androidx.collection.C3503q;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzwk extends zzwl {
    static final zzwl zza;
    static final zzwl zzb;

    static {
        zzwl zzwlVarZzb = new zzwk(null, new C3503q(0)).zzb();
        zza = zzwlVarZzb;
        zzwk zzwkVar = new zzwk(zzwlVarZzb, new C3503q(), null);
        boolean z10 = !zzwkVar.zzh();
        Boolean bool = Boolean.TRUE;
        AbstractC8985n.m38511q(z10, "Can't mutate after handing to trace");
        AbstractC8985n.m38504j(bool);
        zzwj zzwjVar = zzwl.zza;
        AbstractC8985n.m38511q(!zzwkVar.zzd(zzwjVar), "Key already present");
        zzwkVar.zzg().put(zzwjVar, bool);
        zzb = zzwkVar.zzb();
    }

    /* JADX WARN: Multi-variable type inference failed */
    private zzwk(zzwl zzwlVar, C3503q c3503q) {
        super(null, c3503q, 0 == true ? 1 : 0);
    }

    /* synthetic */ zzwk(zzwl zzwlVar, C3503q c3503q, byte[] bArr) {
        super(zzwlVar, c3503q, null);
    }
}
