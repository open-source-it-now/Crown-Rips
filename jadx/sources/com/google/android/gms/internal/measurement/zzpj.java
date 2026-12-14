package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC5448k;
import p546s5.InterfaceC8976e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzpj {
    private final InterfaceC8976e zza;
    private final AbstractC5448k zzb = AbstractC5448k.m23976t();
    private boolean zzc = false;

    public zzpj(InterfaceC8976e interfaceC8976e) {
        this.zza = interfaceC8976e;
    }

    public final zzpj zza() {
        this.zzc = true;
        return this;
    }

    public final zzph zzb() {
        return new zzpi(new zzon(this.zza, false, false, this.zzc, false, this.zzb), null);
    }
}
