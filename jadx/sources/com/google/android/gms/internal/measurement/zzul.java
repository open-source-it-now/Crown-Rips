package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzul implements InterfaceC5487j {
    final /* synthetic */ zzut zza;
    private List zzb;

    /* synthetic */ zzul(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // com.google.common.util.concurrent.InterfaceC5487j
    public final ListenableFuture call() {
        zzut zzutVar = this.zza;
        zzwi zzwiVarZza = zzutVar.zzi().zza("Initialize ".concat(String.valueOf(zzutVar.zze())), zzxd.I_HAVE_PERMISSION_TO_USE_RESTRICTED_APIS);
        try {
            synchronized (zzutVar.zzh()) {
                try {
                    if (this.zzb == null) {
                        this.zzb = zzutVar.zzj();
                        zzutVar.zzk(Collections.EMPTY_LIST);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            ArrayList arrayList = new ArrayList(this.zzb.size());
            zzus zzusVar = new zzus(this.zza, null);
            Iterator it = this.zzb.iterator();
            while (it.hasNext()) {
                try {
                    arrayList.add(((InterfaceC5488k) it.next()).apply(zzusVar));
                } catch (Exception e10) {
                    arrayList.add(AbstractC5502y.m24179f(e10));
                }
            }
            ListenableFuture listenableFutureM24189a = AbstractC5502y.m24188o(arrayList).m24189a(new Callable() { // from class: com.google.android.gms.internal.measurement.zzuk
                @Override // java.util.concurrent.Callable
                public final /* synthetic */ Object call() {
                    this.zza.zza();
                    return null;
                }
            }, AbstractC5470G.m24063a());
            zzwiVarZza.zza(listenableFutureM24189a);
            zzwiVarZza.close();
            return listenableFutureM24189a;
        } catch (Throwable th2) {
            try {
                zzwiVarZza.close();
            } catch (Throwable th3) {
                th2.addSuppressed(th3);
            }
            throw th2;
        }
    }

    final /* synthetic */ Object zza() {
        synchronized (this.zza.zzh()) {
            this.zzb = null;
        }
        return null;
    }
}
