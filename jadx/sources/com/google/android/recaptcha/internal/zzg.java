package com.google.android.recaptcha.internal;

import kotlin.Unit;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class zzg {
    private boolean zza;

    protected abstract Object zza(String str, InterfaceC8486c interfaceC8486c);

    protected abstract Object zzb(String str, InterfaceC8486c interfaceC8486c);

    protected Object zzc(zzcg zzcgVar, InterfaceC8486c interfaceC8486c) {
        return Unit.f30640a;
    }

    protected abstract Object zzd(zzxn zzxnVar, InterfaceC8486c interfaceC8486c);

    protected Object zze(String str, long j10, Exception exc, InterfaceC8486c interfaceC8486c) {
        return Unit.f30640a;
    }

    protected Object zzf(Exception exc, InterfaceC8486c interfaceC8486c) {
        return zzh.zza(exc, new zzcg(zzce.zzb, zzcd.zzap, exc.getMessage(), null, 8, null));
    }

    public final boolean zzi() {
        return this.zza;
    }

    protected abstract int zzj();

    protected abstract int zzk();

    protected void zzh(zzyg zzygVar) {
    }
}
