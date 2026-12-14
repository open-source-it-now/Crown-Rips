package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzga extends AbstractC8004m implements Function2 {
    final /* synthetic */ zzgb zza;
    final /* synthetic */ long zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzga(zzgb zzgbVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = zzgbVar;
        this.zzb = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzga zzgaVar = new zzga(this.zza, this.zzb, interfaceC8486c);
        zzgaVar.zzc = obj;
        return zzgaVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzga) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        zzhk zzhkVar = (zzhk) this.zzc;
        zzgb zzgbVar = this.zza;
        if (Intrinsics.m34617b(zzgbVar.zze(), zzdv.zzb) || Intrinsics.m34617b(zzgbVar.zze(), zzdv.zzc)) {
            return Unit.f30640a;
        }
        if (Intrinsics.m34617b(zzgbVar.zze(), zzdv.zzd) && !zzgb.zzo(zzgbVar, zzgbVar.zzd)) {
            return Unit.f30640a;
        }
        zzgbVar.zzf = zzdv.zzc;
        InterfaceC2033x interfaceC2033xM7851b = AbstractC2037z.m7851b(null, 1, null);
        zzgbVar.zzb = interfaceC2033xM7851b;
        AbstractC2007k.m7755d(zzgb.zzd(zzgbVar).zza(), null, null, new zzfz(zzgbVar, interfaceC2033xM7851b, zzhkVar, this.zzb, null), 3, null);
        return Unit.f30640a;
    }
}
