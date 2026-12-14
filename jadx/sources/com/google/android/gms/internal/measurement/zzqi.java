package com.google.android.gms.internal.measurement;

import android.os.Process;
import android.util.Log;
import com.google.common.util.concurrent.InterfaceScheduledExecutorServiceC5469F;
import java.util.concurrent.TimeUnit;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqi implements zzqm {
    private static boolean zza;
    private final InterfaceC8990s zzb;
    private final int zzc;
    private final InterfaceC8990s zzd;

    public zzqi(InterfaceC8990s interfaceC8990s, int i10) {
        zzqh zzqhVar = zzqh.zza;
        this.zzb = interfaceC8990s;
        this.zzc = Math.max(5, 10);
        this.zzd = zzqhVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzqm
    public final void zza() {
        synchronized (zzqi.class) {
            try {
                if (!zza) {
                    Runnable runnable = new Runnable() { // from class: com.google.android.gms.internal.measurement.zzqg
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            this.zza.zzb();
                        }
                    };
                    long j10 = this.zzc;
                    TimeUnit timeUnit = TimeUnit.MINUTES;
                    InterfaceScheduledExecutorServiceC5469F interfaceScheduledExecutorServiceC5469F = (InterfaceScheduledExecutorServiceC5469F) this.zzb.get();
                    zzpx.zza(interfaceScheduledExecutorServiceC5469F.schedule((Runnable) new zzqf(this, runnable, interfaceScheduledExecutorServiceC5469F, j10, timeUnit), j10, timeUnit));
                    zza = true;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    final /* synthetic */ void zzb() {
        if (((Boolean) this.zzd.get()).booleanValue()) {
            Log.i("PhenotypeProcessReaper", "Killing process to refresh experiment configuration");
            Process.killProcess(Process.myPid());
            System.exit(0);
        }
    }
}
