package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzgb implements zzdw {
    private final zzfp zza;
    private InterfaceC2033x zzb = AbstractC2037z.m7851b(null, 1, null);
    private final Lazy zzc;
    private zzcg zzd;
    private zzxn zze;
    private zzdv zzf;

    public zzgb(zzfp zzfpVar, zzct zzctVar) {
        this.zza = zzfpVar;
        int i10 = zzby.zza;
        this.zzc = AbstractC8202g.m35228a(zzfv.zza);
        this.zzf = zzdv.zza;
    }

    public static final /* synthetic */ zzcr zzd(zzgb zzgbVar) {
        return (zzcr) zzgbVar.zzc.getValue();
    }

    public static final /* synthetic */ boolean zzo(zzgb zzgbVar, Exception exc) {
        if (!(exc instanceof zzcg)) {
            return true;
        }
        zzcg zzcgVar = (zzcg) exc;
        return (Intrinsics.m34617b(zzcgVar.zzb(), zzce.zzd) || Intrinsics.m34617b(zzcgVar.zzb(), zzce.zze) || Intrinsics.m34617b(zzcgVar.zzb(), zzce.zzf)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzp(Function1 function1, InterfaceC8486c interfaceC8486c) {
        zzfr zzfrVar;
        zzcs zzcsVar;
        if (interfaceC8486c instanceof zzfr) {
            zzfrVar = (zzfr) interfaceC8486c;
            int i10 = zzfrVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzfrVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzfrVar = new zzfr(this, interfaceC8486c);
            }
        } else {
            zzfrVar = new zzfr(this, interfaceC8486c);
        }
        Object obj = zzfrVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzfrVar.zzc;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            zzcs zzcsVar2 = new zzcs();
            zzfrVar.zzd = zzcsVar2;
            zzfrVar.zzc = 1;
            if (function1.invoke(zzfrVar) == objE) {
                return objE;
            }
            zzcsVar = zzcsVar2;
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzcsVar = zzfrVar.zzd;
            AbstractC8209n.m35242b(obj);
        }
        zzcsVar.zzc();
        return AbstractC7993b.m34582d(zzcsVar.zza(TimeUnit.MILLISECONDS));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Object zzq(long j10, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzga(this, j10, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zza(String str, RecaptchaAction recaptchaAction, long j10, InterfaceC8486c interfaceC8486c) {
        return new zzhg(new zzfq(this, j10, str, recaptchaAction, null));
    }

    @Override // com.google.android.recaptcha.internal.zzdw
    public final Object zzb(long j10, InterfaceC8486c interfaceC8486c) {
        return zzq(j10, interfaceC8486c);
    }

    public final zzdv zze() {
        return this.zzf;
    }
}
