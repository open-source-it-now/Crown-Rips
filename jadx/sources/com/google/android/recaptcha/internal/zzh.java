package com.google.android.recaptcha.internal;

import p190P9.C1981a1;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzh {
    public static final zzcg zza(Exception exc, zzcg zzcgVar) {
        if (exc instanceof C1981a1) {
            return new zzcg(zzce.zzb, zzcd.zzb, exc.getMessage(), null, 8, null);
        }
        return exc instanceof zzcg ? (zzcg) exc : zzcgVar;
    }
}
