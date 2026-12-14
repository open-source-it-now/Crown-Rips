package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.recaptchabase.RecaptchaBaseClient;
import kotlin.Lazy;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p190P9.InterfaceC1971W;
import p462l8.AbstractC8202g;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzu extends zzg {
    private final zzcz zza;
    private String zzb;
    private InterfaceC1971W zzc;
    private final Lazy zzd;

    /* JADX WARN: Multi-variable type inference failed */
    public zzu() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    public static final /* synthetic */ Application zzl(zzu zzuVar) {
        return (Application) zzuVar.zzd.getValue();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zza(String str, InterfaceC8486c interfaceC8486c) {
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        return zzxwVarZzf.zzk();
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzb(String str, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzr(this, str, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final Object zzd(zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzs(this, zzxnVar, null));
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzj() {
        return 40;
    }

    @Override // com.google.android.recaptcha.internal.zzg
    protected final int zzk() {
        return 39;
    }

    public zzu(zzcz zzczVar, RecaptchaBaseClient recaptchaBaseClient) {
        this.zza = zzczVar;
        int i10 = zzby.zza;
        this.zzd = AbstractC8202g.m35228a(zzt.zza);
    }

    public /* synthetic */ zzu(zzcz zzczVar, RecaptchaBaseClient recaptchaBaseClient, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(new zzcz(GoogleApiAvailabilityLight.getInstance()), null);
    }
}
