package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzel extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzeq zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ RecaptchaAction zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzel(zzeq zzeqVar, long j10, RecaptchaAction recaptchaAction, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzeqVar;
        this.zzc = j10;
        this.zzd = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzel zzelVar = new zzel(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzelVar.zze = obj;
        return zzelVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzel) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objM35233b;
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhkVar = (zzhk) this.zze;
                    AbstractC8209n.m35242b(obj);
                }
                objM35233b = C8208m.m35233b(obj);
                return C8208m.m35232a(objM35233b);
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zze;
            C8208m.a aVar = C8208m.f31136b;
            zzeq zzeqVar = this.zzb;
            long j10 = this.zzc;
            RecaptchaAction recaptchaAction = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            obj = new zzhf(9, new zzeo(zzeqVar, j10, recaptchaAction, null), null);
            if (obj != objE) {
            }
            return objE;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            if (obj == objE) {
                return objE;
            }
            objM35233b = C8208m.m35233b(obj);
        } catch (zzcg e10) {
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(e10.zzc()));
        }
        return C8208m.m35232a(objM35233b);
    }
}
