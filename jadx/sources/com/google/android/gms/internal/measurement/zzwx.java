package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.InterfaceC5487j;
import com.google.common.util.concurrent.ListenableFuture;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzwx implements InterfaceC5487j {
    final /* synthetic */ zzws zza;
    final /* synthetic */ InterfaceC5487j zzb;

    zzwx(zzws zzwsVar, InterfaceC5487j interfaceC5487j) {
        this.zza = zzwsVar;
        this.zzb = interfaceC5487j;
    }

    @Override // com.google.common.util.concurrent.InterfaceC5487j
    public final ListenableFuture call() {
        zzws zzwsVar = this.zza;
        Intrinsics.m34619d(zzwsVar);
        zzwq zzwqVarZzd = zzvy.zzd();
        zzws zzwsVarZzc = zzvy.zzc(zzwqVarZzd, zzwsVar);
        try {
            ListenableFuture listenableFutureCall = this.zzb.call();
            zzvy.zzc(zzwqVarZzd, zzwsVarZzc);
            Intrinsics.checkNotNullExpressionValue(listenableFutureCall, "wrapInTrace(...)");
            return listenableFutureCall;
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
        InterfaceC5487j interfaceC5487j = this.zzb;
        StringBuilder sb2 = new StringBuilder(interfaceC5487j.toString().length() + 14);
        sb2.append("propagating=[");
        sb2.append(interfaceC5487j);
        sb2.append("]");
        return sb2.toString();
    }
}
