package com.google.android.gms.internal.measurement;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.C5475L;
import com.google.common.util.concurrent.InterfaceC5487j;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzkv extends BroadcastReceiver {
    final /* synthetic */ AtomicBoolean zza;
    final /* synthetic */ Context zzb;
    final /* synthetic */ C5475L zzc;
    final /* synthetic */ InterfaceC5487j zzd;
    final /* synthetic */ Executor zze;

    zzkv(AtomicBoolean atomicBoolean, Context context, C5475L c5475l, InterfaceC5487j interfaceC5487j, Executor executor) {
        this.zza = atomicBoolean;
        this.zzb = context;
        this.zzc = c5475l;
        this.zzd = interfaceC5487j;
        this.zze = executor;
    }

    @Override // android.content.BroadcastReceiver
    public final void onReceive(Context context, Intent intent) {
        if (this.zza.compareAndSet(false, true)) {
            zzky.zzh(this.zzb, this);
            this.zzc.setFuture(AbstractC5502y.m24184k(this.zzd, this.zze));
        }
    }
}
