package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.InterfaceScheduledExecutorServiceC5469F;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzqf implements Runnable {
    final /* synthetic */ Runnable zza;
    final /* synthetic */ InterfaceScheduledExecutorServiceC5469F zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ TimeUnit zzd;

    zzqf(zzqi zzqiVar, Runnable runnable, InterfaceScheduledExecutorServiceC5469F interfaceScheduledExecutorServiceC5469F, long j10, TimeUnit timeUnit) {
        this.zza = runnable;
        this.zzb = interfaceScheduledExecutorServiceC5469F;
        this.zzc = j10;
        this.zzd = timeUnit;
        Objects.requireNonNull(zzqiVar);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza.run();
        zzpx.zza(this.zzb.schedule((Runnable) this, this.zzc, this.zzd));
    }
}
