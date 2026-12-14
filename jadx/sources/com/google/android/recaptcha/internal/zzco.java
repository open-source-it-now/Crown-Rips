package com.google.android.recaptcha.internal;

import java.util.concurrent.ConcurrentHashMap;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzco {
    public static final /* synthetic */ int zza = 0;
    private static final ConcurrentHashMap zzb = new ConcurrentHashMap();

    public static final void zza(int i10, long j10) {
        ConcurrentHashMap concurrentHashMap = zzb;
        Integer numValueOf = Integer.valueOf(i10);
        Object zzcnVar = concurrentHashMap.get(numValueOf);
        if (zzcnVar == null) {
            zzcnVar = new zzcn();
        }
        zzcn zzcnVar2 = (zzcn) zzcnVar;
        zzcnVar2.zzg(zzcnVar2.zzb() + 1);
        zzcnVar2.zzf(zzcnVar2.zzd() + j10);
        zzcnVar2.zze(Math.max(j10, zzcnVar2.zzc()));
        concurrentHashMap.put(numValueOf, zzcnVar2);
    }
}
