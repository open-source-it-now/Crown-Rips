package com.google.android.recaptcha.internal;

import java.math.BigInteger;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzkr {
    private static final zzkq zza;
    private final zzkq zzb;
    private long zzc;

    static {
        long jPow = (long) Math.pow(2.0d, 32.0d);
        zza = new zzkq(11L, 20919936621L ^ jPow, (long) Math.pow(2.0d, 48.0d));
    }

    public zzkr(long j10, long j11, zzkq zzkqVar) {
        this.zzb = zzkqVar;
        this.zzc = Math.abs(j10);
    }

    public final long zza() {
        zzkq zzkqVar = this.zzb;
        long jLongValue = (BigInteger.valueOf(zzkqVar.zzb()).multiply(BigInteger.valueOf(this.zzc)).mod(BigInteger.valueOf(zzkqVar.zza())).longValue() + 11) % zzkqVar.zza();
        this.zzc = jLongValue;
        return jLongValue % 255;
    }
}
