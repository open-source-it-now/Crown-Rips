package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import p190P9.AbstractC1958P;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzht {
    private final Lazy zza;
    private final Lazy zzb;

    public zzht() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzhr.zza);
        this.zzb = AbstractC8202g.m35228a(zzhs.zza);
    }

    public static final /* synthetic */ zzhn zza(zzht zzhtVar) {
        return (zzhn) zzhtVar.zzb.getValue();
    }

    public static final /* synthetic */ zzig zzb(zzht zzhtVar) {
        return (zzig) zzhtVar.zza.getValue();
    }

    public final Object zzc(String str, zzzd zzzdVar, InterfaceC8486c interfaceC8486c) {
        return AbstractC1958P.m7658e(new zzhq(this, str, zzzdVar, null), interfaceC8486c);
    }
}
