package com.google.android.gms.internal.measurement;

import android.os.SystemClock;
import p546s5.AbstractC8993v;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzxh {
    private static final AbstractC8993v zza;

    static {
        AbstractC8993v zzxgVar;
        try {
            SystemClock.elapsedRealtimeNanos();
            zzxgVar = new zzxf();
        } catch (Throwable unused) {
            SystemClock.elapsedRealtime();
            zzxgVar = new zzxg();
        }
        zza = zzxgVar;
    }

    public static AbstractC8993v zza() {
        return zza;
    }
}
