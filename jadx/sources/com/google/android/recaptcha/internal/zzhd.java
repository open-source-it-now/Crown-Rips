package com.google.android.recaptcha.internal;

import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhd {
    public static final zzww zza(zzcs zzcsVar, zzcs zzcsVar2) {
        zzwu zzwuVarZzf = zzww.zzf();
        zzwuVarZzf.zzq(zzvl.zzb(zzcsVar.zzb()));
        TimeUnit timeUnit = TimeUnit.NANOSECONDS;
        zzwuVarZzf.zzr(zzvj.zza(zzcsVar.zza(timeUnit)));
        zzwuVarZzf.zze(zzvl.zzb(zzcsVar2.zzb()));
        zzwuVarZzf.zzf(zzvj.zza(zzcsVar2.zza(timeUnit)));
        return (zzww) zzwuVarZzf.zzk();
    }
}
