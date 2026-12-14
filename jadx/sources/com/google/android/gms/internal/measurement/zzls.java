package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzls {
    private static final Object zza = new Object();
    private static volatile boolean zzb = false;
    private static volatile zzlr zzc = null;
    private static volatile boolean zzd = false;
    private static volatile zzlr zze;

    static void zza() {
        zzd = true;
    }

    static boolean zzb() {
        synchronized (zza) {
        }
        return false;
    }

    static void zzc() {
        if (zze == null) {
            zze = new zzlr(null);
        }
    }

    static void zzd() {
        if (zzc == null) {
            zzc = new zzlr(null);
        }
    }
}
