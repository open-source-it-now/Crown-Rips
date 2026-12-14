package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwy implements InterfaceC5488k {
    final /* synthetic */ zzws zza;
    final /* synthetic */ InterfaceC5488k zzb;

    zzwy(zzws zzwsVar, InterfaceC5488k interfaceC5488k) {
        this.zza = zzwsVar;
        this.zzb = interfaceC5488k;
    }

    @Override // com.google.common.util.concurrent.InterfaceC5488k
    public final ListenableFuture apply(Object obj) {
        zzws zzwsVar = this.zza;
        Intrinsics.m34619d(zzwsVar);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVarZzc = zzvy.zzc(zzwqVarZzd, zzwsVar);
        try {
            ListenableFuture listenableFutureApply = this.zzb.apply(obj);
            if (listenableFutureApply == null) {
                throw new IllegalStateException("AsyncFunction should return a ListenableFuture instead of null.");
            }
            zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
            return listenableFutureApply;
        } catch (Throwable th) {
            try {
                zzvu.zza(th);
                throw th;
            } catch (Throwable th2) {
                zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
                throw th2;
            }
        }
    }

    public final String toString() {
        InterfaceC5488k interfaceC5488k = this.zzb;
        StringBuilder sb2 = new StringBuilder(interfaceC5488k.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(interfaceC5488k);
        sb2.append("]");
        return sb2.toString();
    }
}
