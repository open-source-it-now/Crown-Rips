package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function0;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgf implements Function0 {
    public static final zzgf zza = new zzgf();

    @Override // kotlin.jvm.functions.Function0
    public final Object invoke() throws zzcg {
        int i10 = zzby.zza;
        Object objZzb = zzbx.zza().zzb(zzch.class.getName().hashCode());
        if (objZzb != null) {
            return (zzch) objZzb;
        }
        throw new zzcg(zzce.zzb, zzcd.zzaA, null, null, 12, null);
    }
}
