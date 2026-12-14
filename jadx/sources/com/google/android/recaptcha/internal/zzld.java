package com.google.android.recaptcha.internal;

import android.webkit.JavascriptInterface;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import p190P9.InterfaceC2033x;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzld {
    final /* synthetic */ zzly zza;
    private Long zzb;
    private final zzmf zzc = zzmf.zzb();

    public zzld(zzly zzlyVar) {
        this.zza = zzlyVar;
    }

    private final void zzb() {
        if (this.zzb == null) {
            zzmf zzmfVar = this.zzc;
            zzmfVar.zzf();
            this.zzb = Long.valueOf(zzmfVar.zza(TimeUnit.MILLISECONDS));
        }
    }

    public final Long zza() {
        return this.zzb;
    }

    @JavascriptInterface
    public final void zzlce(String str) {
        zzly zzlyVar = this.zza;
        Long l10 = zzlyVar.zzr().zzb;
        zzb();
        zzwn zzwnVarZzM = zzwn.zzM(zzdb.zza(str));
        zzzl zzzlVarZzi = zzzm.zzi();
        zzzlVarZzi.zzf(zzwnVarZzM);
        zzly.zzo(zzlyVar).zza((zzzm) zzzlVarZzi.zzk());
    }

    @JavascriptInterface
    public final void zzlsm(String str) {
        zzb();
        zzzl zzzlVarZzi = zzzm.zzi();
        zzzlVarZzi.zzq(zzxc.zzi(zzdb.zza(str)));
        zzly.zzo(this.zza).zza((zzzm) zzzlVarZzi.zzk());
    }

    @JavascriptInterface
    public final void zzoid(String str) {
        zzb();
        zzzh zzzhVarZzg = zzzh.zzg(zzdb.zza(str));
        zzzhVarZzg.zzi().name();
        if (zzzhVarZzg.zzi() == zzzk.JS_CODE_SUCCESS) {
            zzly zzlyVar = this.zza;
            zzlyVar.zzz().hashCode();
            if (zzlyVar.zzz().mo7848A(Unit.f30640a)) {
                return;
            }
            zzlyVar.zzz().hashCode();
            return;
        }
        zzzhVarZzg.zzi().name();
        int i10 = zzcg.zza;
        zzcg zzcgVarZza = zzcf.zza(zzzhVarZzg.zzi());
        zzly zzlyVar2 = this.zza;
        zzlyVar2.zzz().hashCode();
        zzlyVar2.zzz().mo7849p(zzcgVarZza);
    }

    @JavascriptInterface
    public final void zzrp(String str) {
        zzb();
        zzik zzikVar = this.zza.zzb;
        if (zzikVar == null) {
            zzikVar = null;
        }
        zzikVar.zza(str);
    }

    @JavascriptInterface
    public final void zzscd(String str) {
        zzb();
        zzxx zzxxVarZzi = zzxx.zzi(zzdb.zza(str));
        zzxxVarZzi.toString();
        InterfaceC2033x interfaceC2033x = (InterfaceC2033x) this.zza.zzd.remove(zzxxVarZzi.zzk());
        if (interfaceC2033x != null) {
            interfaceC2033x.mo7848A(zzxxVarZzi);
        }
    }
}
