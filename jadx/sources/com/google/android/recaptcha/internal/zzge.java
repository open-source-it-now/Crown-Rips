package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzge implements zzdw {
    private final zzfp zza;
    private zzdv zzb = zzdv.zza;
    private zzxn zzc;

    public zzge(zzfp zzfpVar) {
        this.zza = zzfpVar;
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j10, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzgc(this, j10, str, recaptchaAction, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zzb(long j10, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzgd(this, j10, null));
    }
}
