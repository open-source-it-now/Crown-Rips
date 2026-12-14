package com.google.android.recaptcha.internal;

import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhk {
    private final zzhh zza;
    private final String zzb = UUID.randomUUID().toString();

    public zzhk(zzhh zzhhVar) {
        this.zza = zzhhVar;
    }

    public final zzhh zza() {
        return this.zza;
    }

    public final String zzb() {
        return this.zzb;
    }
}
