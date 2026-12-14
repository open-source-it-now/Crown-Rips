package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5490m;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzto implements InterfaceC5488k {
    public static final /* synthetic */ int zza = 0;
    private final List zzb;
    private final Executor zzc;

    private zzto(List list, Executor executor) {
        this.zzb = list;
        this.zzc = executor;
    }

    public static zzto zza(List list, Executor executor) {
        return new zzto(list, executor);
    }

    @Override // com.google.common.util.concurrent.InterfaceC5488k
    public final /* bridge */ /* synthetic */ ListenableFuture apply(Object obj) {
        List list = this.zzb;
        zzth zzthVar = (zzth) obj;
        final int size = list.size();
        final ArrayList arrayList = new ArrayList(size);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((zztj) it.next()).zza());
        }
        return AbstractC5502y.m24186m(zzthVar.zza(zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zztn
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzb(arrayList, size, (zzafc) obj2);
            }
        }), AbstractC5470G.m24063a()), zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zztk
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj2) {
                return this.zza.zzc(size, arrayList, obj2);
            }
        }), AbstractC5470G.m24063a());
    }

    final /* synthetic */ ListenableFuture zzb(final List list, final int i10, final zzafc zzafcVar) {
        return AbstractC5502y.m24187n(list).m24190b(zzxa.zzb(new InterfaceC5487j() { // from class: com.google.android.gms.internal.measurement.zztl
            @Override // com.google.common.util.concurrent.InterfaceC5487j
            public final /* synthetic */ ListenableFuture call() {
                return this.zza.zzd(zzafcVar, i10, list);
            }
        }), this.zzc);
    }

    final /* synthetic */ ListenableFuture zzc(int i10, List list, Object obj) {
        ArrayList arrayList = new ArrayList(i10);
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) AbstractC5502y.m24177d((Future) list.get(i11))).booleanValue()) {
                arrayList.add(((zztj) this.zzb.get(i11)).zzb());
            }
        }
        return AbstractC5502y.m24188o(arrayList).m24189a(AbstractC5490m.m24151b(null), AbstractC5470G.m24063a());
    }

    final /* synthetic */ ListenableFuture zzd(zzafc zzafcVar, int i10, List list) {
        ListenableFuture listenableFutureM24180g = AbstractC5502y.m24180g(zzafcVar);
        for (int i11 = 0; i11 < i10; i11++) {
            if (((Boolean) AbstractC5502y.m24177d((Future) list.get(i11))).booleanValue()) {
                final zztj zztjVar = (zztj) this.zzb.get(i11);
                listenableFutureM24180g = AbstractC5502y.m24186m(listenableFutureM24180g, zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zztm
                    @Override // com.google.common.util.concurrent.InterfaceC5488k
                    public final /* synthetic */ ListenableFuture apply(Object obj) {
                        return zztjVar.zzc();
                    }
                }), AbstractC5470G.m24063a());
            }
        }
        return listenableFutureM24180g;
    }
}
