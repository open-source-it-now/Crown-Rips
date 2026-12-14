package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.InterfaceC5487j;
import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzvg implements Runnable {
    private InterfaceC5487j zza;
    private Executor zzb;

    zzvg(InterfaceC5487j interfaceC5487j, Executor executor) {
        this.zza = (InterfaceC5487j) AbstractC8985n.m38504j(interfaceC5487j);
        this.zzb = (Executor) AbstractC8985n.m38504j(executor);
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.zza = null;
        this.zzb = null;
    }

    final /* synthetic */ InterfaceC5487j zza() {
        return this.zza;
    }

    final /* synthetic */ Executor zzb() {
        return this.zzb;
    }
}
