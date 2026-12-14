package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlu extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    private /* synthetic */ Object zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlu(zzly zzlyVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzlyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzlu zzluVar = new zzlu(this.zzb, interfaceC8486c);
        zzluVar.zzc = obj;
        return zzluVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlu) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        if (i10 != 0) {
            if (i10 != 1) {
                zzhkVar2 = (zzhk) this.zzc;
                AbstractC8209n.m35242b(obj);
            } else {
                zzhkVar = (zzhk) this.zzc;
                AbstractC8209n.m35242b(obj);
            }
            zzly zzlyVar = this.zzb;
            zzlyVar.zza = AbstractC2037z.m7851b(null, 1, null);
            AbstractC2007k.m7755d(zzlyVar.zzD().zza(), null, null, new zzlt(zzhkVar2, zzlyVar, null), 3, null);
            return Unit.f30640a;
        }
        AbstractC8209n.m35242b(obj);
        zzhk zzhkVar3 = (zzhk) this.zzc;
        zzdj zzdjVarZzn = this.zzb.zzn();
        zzmc[] zzmcVarArr = {zzmc.zzd, zzmc.zzc, zzmc.zzb};
        this.zzc = zzhkVar3;
        this.zza = 1;
        Object objZzb = zzdjVarZzn.zzb(zzmcVarArr, this);
        if (objZzb != objE) {
            zzhkVar = zzhkVar3;
            obj = objZzb;
        }
        return objE;
        if (((Boolean) obj).booleanValue()) {
            return Unit.f30640a;
        }
        zzdj zzdjVarZzn2 = this.zzb.zzn();
        zzmc zzmcVar = zzmc.zzb;
        this.zzc = zzhkVar;
        this.zza = 2;
        if (zzdjVarZzn2.zzc(zzmcVar, this) != objE) {
            zzhkVar2 = zzhkVar;
            zzly zzlyVar2 = this.zzb;
            zzlyVar2.zza = AbstractC2037z.m7851b(null, 1, null);
            AbstractC2007k.m7755d(zzlyVar2.zzD().zza(), null, null, new zzlt(zzhkVar2, zzlyVar2, null), 3, null);
            return Unit.f30640a;
        }
        return objE;
    }
}
