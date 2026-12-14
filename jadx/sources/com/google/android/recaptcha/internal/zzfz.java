package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfz extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ InterfaceC2033x zzc;
    final /* synthetic */ zzhk zzd;
    final /* synthetic */ long zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfz(zzgb zzgbVar, InterfaceC2033x interfaceC2033x, zzhk zzhkVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzgbVar;
        this.zzc = interfaceC2033x;
        this.zzd = zzhkVar;
        this.zze = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzfz(this.zzb, this.zzc, this.zzd, this.zze, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfz) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws Exception {
        zzcg zzcgVar;
        zzfz zzfzVar;
        zzcg e10;
        Object objE = AbstractC8638b.m37196e();
        if (this.zza != 0) {
            try {
                AbstractC8209n.m35242b(obj);
                zzfzVar = this;
            } catch (zzcg e11) {
                zzcgVar = e11;
                zzfzVar = this;
                zzfzVar.zzb.zzf = zzdv.zzd;
                zzfzVar.zzc.mo7849p(zzcgVar);
            }
        } else {
            AbstractC8209n.m35242b(obj);
            try {
                zzcx zzcxVar = zzcx.zza;
                zzgb zzgbVar = this.zzb;
                zzfw zzfwVar = new zzfw(zzgbVar);
                zzfy zzfyVar = new zzfy(this.zzd, zzgbVar, this.zze, this.zzc, null);
                this.zza = 1;
                zzfzVar = this;
                try {
                    obj = zzcxVar.zzb(zzfwVar, 100L, 1000L, 2.0d, zzfyVar, zzfzVar);
                    if (obj == objE) {
                        return objE;
                    }
                } catch (zzcg e12) {
                    e10 = e12;
                    zzcgVar = e10;
                    zzfzVar.zzb.zzf = zzdv.zzd;
                    zzfzVar.zzc.mo7849p(zzcgVar);
                }
            } catch (zzcg e13) {
                e10 = e13;
                zzfzVar = this;
                zzcgVar = e10;
                zzfzVar.zzb.zzf = zzdv.zzd;
                zzfzVar.zzc.mo7849p(zzcgVar);
            }
        }
        ((Boolean) obj).getClass();
        return Unit.f30640a;
    }
}
