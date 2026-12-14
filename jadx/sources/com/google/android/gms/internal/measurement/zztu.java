package com.google.android.gms.internal.measurement;

import java.util.HashMap;
import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zztu {
    private Executor zza;
    private zzru zzb;
    private final zzvc zzd = zzvc.zza;
    private final HashMap zzc = new HashMap();

    public final zztu zza(Executor executor) {
        this.zza = executor;
        return this;
    }

    public final zztu zzb(zzru zzruVar) {
        this.zzb = zzruVar;
        return this;
    }

    public final zztu zzc(zzuw zzuwVar) {
        AbstractC8985n.m38504j(zzti.ALLOWED);
        HashMap map = this.zzc;
        AbstractC8985n.m38501g(!map.containsKey("singleproc"), "There is already a factory registered for the ID %s", "singleproc");
        map.put("singleproc", zzuwVar);
        return this;
    }

    public final zztt zzd() {
        return new zztt(this.zza, this.zzb, this.zzd, this.zzc, null);
    }
}
