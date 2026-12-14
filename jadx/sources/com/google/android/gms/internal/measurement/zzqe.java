package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.util.Log;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import p546s5.AbstractC8985n;
import p546s5.InterfaceC8990s;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzqe {
    private final Context zza;
    private final InterfaceC8990s zzb;
    private final InterfaceC8990s zzc;
    private final InterfaceC8990s zzd;
    private volatile int zze = 0;
    private final CopyOnWriteArrayList zzf = new CopyOnWriteArrayList();
    private final Object zzg = new Object();
    private volatile ListenableFuture zzh = null;

    public zzqe(Context context, InterfaceC8990s interfaceC8990s, InterfaceC8990s interfaceC8990s2, InterfaceC8990s interfaceC8990s3) {
        this.zza = context;
        this.zzb = interfaceC8990s;
        this.zzc = interfaceC8990s2;
        this.zzd = interfaceC8990s3;
    }

    public final ListenableFuture zza(zzabz zzabzVar, boolean z10, zzqc zzqcVar) {
        final ListenableFuture listenableFutureM24186m;
        final zzqm zzqmVar = (zzqm) this.zzc.get();
        if (zzqmVar == null && !z10) {
            return AbstractC5502y.m24181h();
        }
        int iZza = zzabzVar.zza();
        AbstractC8985n.m38498d(true);
        int i10 = 1 << iZza;
        if ((this.zze & i10) == 0) {
            CopyOnWriteArrayList copyOnWriteArrayList = this.zzf;
            synchronized (copyOnWriteArrayList) {
                try {
                    int i11 = this.zze;
                    if ((i11 & i10) == 0) {
                        copyOnWriteArrayList.add(zzqcVar);
                        this.zze = i10 | i11;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        ListenableFuture listenableFuture = this.zzh;
        if (listenableFuture != null) {
            return listenableFuture;
        }
        synchronized (this.zzg) {
            try {
                listenableFutureM24186m = this.zzh;
                if (listenableFutureM24186m == null) {
                    if (zzqmVar == null) {
                        zzqmVar = zzqb.zza;
                    }
                    Context context = this.zza;
                    if (zzky.zzb(context)) {
                        zzpz zzpzVar = zzpz.zza;
                        InterfaceC8990s interfaceC8990s = this.zzb;
                        listenableFutureM24186m = AbstractC5502y.m24186m(zzky.zzd(context, Executors.callable(zzpzVar, null), (Executor) interfaceC8990s.get()), new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzqa
                            @Override // com.google.common.util.concurrent.InterfaceC5488k
                            public final /* synthetic */ ListenableFuture apply(Object obj) {
                                return this.zza.zzb(zzqmVar, (Void) obj);
                            }
                        }, (Executor) interfaceC8990s.get());
                        this.zzh = listenableFutureM24186m;
                    } else {
                        listenableFutureM24186m = (ListenableFuture) AbstractC8985n.m38504j(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
                        this.zzh = listenableFutureM24186m;
                    }
                    listenableFutureM24186m.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpy
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            try {
                                AbstractC5502y.m24177d(listenableFutureM24186m);
                            } catch (Exception e10) {
                                Log.w("PhFlagUpdateRegistry", "Failed to register flag update listener which may lead to stale flags.", e10);
                            }
                        }
                    }, (Executor) this.zzb.get());
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return listenableFutureM24186m;
    }

    final /* synthetic */ ListenableFuture zzb(zzqm zzqmVar, Void r10) {
        return (ListenableFuture) AbstractC8985n.m38504j(((zzmj) this.zzd.get()).zze(new zzqd(this, zzqmVar)));
    }

    final /* synthetic */ CopyOnWriteArrayList zzc() {
        return this.zzf;
    }
}
