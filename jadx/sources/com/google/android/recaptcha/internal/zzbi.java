package com.google.android.recaptcha.internal;

import java.util.TimerTask;
import p190P9.AbstractC2007k;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzbi extends TimerTask {
    final /* synthetic */ zzbo zza;
    final /* synthetic */ zzhk zzb;

    public zzbi(zzbo zzboVar, zzhk zzhkVar) {
        this.zza = zzboVar;
        this.zzb = zzhkVar;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        zzbo zzboVar = this.zza;
        AbstractC2007k.m7755d(zzbo.zzb(zzboVar).zzc(), null, null, new zzbh(zzboVar, this.zzb, null), 3, null);
    }
}
