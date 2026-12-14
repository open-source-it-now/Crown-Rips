package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzib {
    private final Lazy zza;
    private final Lazy zzb;

    public zzib() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzhz.zza);
        this.zzb = AbstractC8202g.m35228a(zzia.zza);
    }

    public static final /* synthetic */ zzbt zza(zzib zzibVar) {
        return (zzbt) zzibVar.zza.getValue();
    }

    public static final /* synthetic */ zzhn zzb(zzib zzibVar) {
        return (zzhn) zzibVar.zzb.getValue();
    }

    public final Object zzc(zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzhv(this, zzxnVar, null));
    }
}
