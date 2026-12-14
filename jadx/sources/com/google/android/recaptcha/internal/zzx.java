package com.google.android.recaptcha.internal;

import android.content.ContentResolver;
import android.os.Build;
import kotlin.Lazy;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzx implements zzar {
    private final Lazy zza;

    public zzx() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzw.zza);
    }

    public static final /* synthetic */ ContentResolver zzb(zzx zzxVar) {
        return (ContentResolver) zzxVar.zza.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final int zza() {
        return 17;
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
        return new zzhg(new zzv(this, null));
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ Object zzf(zzxp zzxpVar, InterfaceC8486c interfaceC8486c) {
        return zzam.zzc(this, zzxpVar, interfaceC8486c);
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final Object zzg(Exception exc, InterfaceC8486c interfaceC8486c) {
        int i10 = Build.VERSION.SDK_INT;
        zzys zzysVarZzf = zzyt.zzf();
        zzysVarZzf.zzr(16);
        zzysVarZzf.zzq(i10 > 34 ? 59 : 58);
        return zzas.zza(this, (zzyt) zzysVarZzf.zzk());
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final boolean zzi() {
        return true;
    }

    @Override // com.google.android.recaptcha.internal.zzar
    public final /* synthetic */ void zzh(zzyg zzygVar) {
    }
}
