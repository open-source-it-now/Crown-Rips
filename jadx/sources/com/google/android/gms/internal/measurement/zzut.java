package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.C5495r;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Executor;
import p546s5.C8988q;
import p546s5.InterfaceC8976e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class zzut {
    private final String zza;
    private final ListenableFuture zzb;
    private final zzuv zzc;
    private final zzvm zze;
    private final zzvm zzf = new zzvm(new zzul(this, null), AbstractC5470G.m24063a());
    private final Object zzg = new Object();
    private List zzi = new ArrayList();
    private final C5495r zzd = C5495r.m24161d();
    private final zzwb zzh = zzwb.zzb();

    zzut(zzuv zzuvVar, zzvc zzvcVar, ListenableFuture listenableFuture, boolean z10, String str) {
        this.zzc = zzuvVar;
        this.zzb = listenableFuture;
        this.zza = zzuvVar.zzc();
        final zzui zzuiVar = (zzui) zzuvVar;
        this.zze = new zzvm(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzuh
            @Override // com.google.common.util.concurrent.InterfaceC5487j
            public final /* synthetic */ ListenableFuture call() {
                return zzuiVar.zzd();
            }
        }, AbstractC5470G.m24063a());
        zza(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzuq
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zzc((zzth) obj);
            }
        });
    }

    public final void zza(InterfaceC5488k interfaceC5488k) {
        synchronized (this.zzg) {
            this.zzi.add(interfaceC5488k);
        }
    }

    public final ListenableFuture zzb(final InterfaceC8976e interfaceC8976e, final Executor executor) {
        final InterfaceC5488k interfaceC5488kZzc = zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzuo
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return AbstractC5502y.m24180g(interfaceC8976e.apply(obj));
            }
        });
        C8988q.m38532c(zzxh.zza());
        zzwi zzwiVarZza = this.zzh.zza("Update ".concat(String.valueOf(this.zza)), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            final ListenableFuture listenableFutureZza = this.zzf.zza();
            C5495r c5495r = this.zzd;
            c5495r.m24162e(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzum
                @Override // com.google.common.util.concurrent.InterfaceC5487j
                public final /* synthetic */ ListenableFuture call() {
                    return listenableFutureZza;
                }
            }, AbstractC5470G.m24063a());
            ListenableFuture listenableFutureM24162e = c5495r.m24162e(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zzun
                @Override // com.google.common.util.concurrent.InterfaceC5487j
                public final /* synthetic */ ListenableFuture call() {
                    final zzut zzutVar = this.zza;
                    final InterfaceC5488k interfaceC5488k = interfaceC5488kZzc;
                    final Executor executor2 = executor;
                    return AbstractC5502y.m24186m(listenableFutureZza, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzup
                        @Override // com.google.common.util.concurrent.InterfaceC5488k
                        public final /* synthetic */ ListenableFuture apply(Object obj) {
                            return zzutVar.zzd(interfaceC5488k, executor2, obj);
                        }
                    }), AbstractC5470G.m24063a());
                }
            }), AbstractC5470G.m24063a());
            AbstractC5502y.propagateCancellation(listenableFutureM24162e, listenableFutureZza);
            AbstractC5502y.m24182i(this.zzb);
            ListenableFuture listenableFutureZza2 = zzuy.zza(listenableFutureM24162e);
            zzwiVarZza.zza(listenableFutureZza2);
            zzwiVarZza.close();
            return listenableFutureZza2;
        } catch (Throwable th) {
            try {
                zzwiVarZza.close();
            } catch (Throwable th2) {
                th.addSuppressed(th2);
            }
            throw th;
        }
    }

    final /* synthetic */ ListenableFuture zzc(zzth zzthVar) {
        return this.zze.zza();
    }

    final /* synthetic */ ListenableFuture zzd(InterfaceC5488k interfaceC5488k, Executor executor, Object obj) {
        return this.zzc.zzb(interfaceC5488k, executor, null);
    }

    final /* synthetic */ String zze() {
        return this.zza;
    }

    final /* synthetic */ zzuv zzf() {
        return this.zzc;
    }

    final /* synthetic */ zzvm zzg() {
        return this.zze;
    }

    final /* synthetic */ Object zzh() {
        return this.zzg;
    }

    final /* synthetic */ zzwb zzi() {
        return this.zzh;
    }

    final /* synthetic */ List zzj() {
        return this.zzi;
    }

    final /* synthetic */ void zzk(List list) {
        this.zzi = list;
    }
}
