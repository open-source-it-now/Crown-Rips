package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Objects;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzus implements zzth {
    final /* synthetic */ zzut zza;

    /* synthetic */ zzus(zzut zzutVar, byte[] bArr) {
        Objects.requireNonNull(zzutVar);
        this.zza = zzutVar;
    }

    @Override // com.google.android.gms.internal.measurement.zzth
    public final ListenableFuture zza(final InterfaceC5488k interfaceC5488k, final Executor executor) {
        return zzuy.zza(AbstractC5502y.m24186m(AbstractC5502y.m24182i(this.zza.zzg().zza()), zzxa.zzc(new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzur
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) {
                return this.zza.zza.zzf().zzb(interfaceC5488k, executor, null);
            }
        }), AbstractC5470G.m24063a()));
    }
}
