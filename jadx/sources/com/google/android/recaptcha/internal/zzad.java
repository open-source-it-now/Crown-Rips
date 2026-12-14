package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzad implements zzar {
    private final Lazy zza;
    private boolean zzb;

    public zzad() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzac.zza);
        this.zzb = true;
    }

    public static final /* synthetic */ zzci zzb(zzad zzadVar) {
        return (zzci) zzadVar.zza.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final int zza() {
        return 25;
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzc(String str, InterfaceC8486c interfaceC8486c) {
        return zzam.zza(this, str, interfaceC8486c);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzd(zzxp zzxpVar, InterfaceC8486c interfaceC8486c) {
        return zzhj.zzd(36, zza(), new zzap(this, zzxpVar, null), interfaceC8486c);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final Object zze(String str, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzaa(this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final Object zzf(zzxp zzxpVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzab(zzxpVar, this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzg(Exception exc, InterfaceC8486c interfaceC8486c) {
        return zzam.zzd(this, exc, interfaceC8486c);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final boolean zzi() {
        return this.zzb;
    }

    public final void zzj(boolean z10) {
        this.zzb = false;
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final void zzh(zzyg zzygVar) {
    }
}
