package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.ExecutionException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzpx {
    static void zza(final ListenableFuture listenableFuture) {
        listenableFuture.addListener(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpw
            @Override // java.lang.Runnable
            public final /* synthetic */ void run() {
                try {
                    AbstractC5502y.m24177d(listenableFuture);
                } catch (ExecutionException e10) {
                    zzrn.zzb().post(new Runnable() { // from class: com.google.android.gms.internal.measurement.zzpv
                        @Override // java.lang.Runnable
                        public final /* synthetic */ void run() {
                            throw new RuntimeException(e10.getCause());
                        }
                    });
                }
            }
        }, AbstractC5470G.m24063a());
    }
}
