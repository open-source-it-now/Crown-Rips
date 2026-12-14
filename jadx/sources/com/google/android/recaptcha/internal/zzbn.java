package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbn extends AbstractC8004m implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zzbo zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbn(zzbo zzboVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzboVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzbn zzbnVar = new zzbn(this.zzd, interfaceC8486c);
        zzbnVar.zze = obj;
        return zzbnVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbn) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x00a6, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r13).zza(r1, r12) == r0) goto L29;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzbo zzboVar;
        InterfaceC3057a interfaceC3057a;
        zzhk zzhkVar2;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzc;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhkVar = (zzhk) this.zze;
                zzboVar = this.zzd;
                interfaceC3057a = zzboVar.zzf;
                this.zze = zzhkVar;
                this.zza = interfaceC3057a;
                this.zzb = zzboVar;
                this.zzc = 1;
                if (interfaceC3057a.mo11831a(null, this) != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                zzboVar = (zzbo) this.zzb;
                interfaceC3057a = (InterfaceC3057a) this.zza;
                zzhk zzhkVar3 = (zzhk) this.zze;
                AbstractC8209n.m35242b(obj);
                zzhkVar = zzhkVar3;
            } else if (i10 != 2) {
                AbstractC8209n.m35242b(obj);
            } else {
                zzhkVar2 = (zzhk) this.zze;
                AbstractC8209n.m35242b(obj);
                this.zze = null;
                this.zzc = 3;
            }
            return Unit.f30640a;
            if (!Intrinsics.m34617b(zzboVar.zzc, zzbp.zza)) {
                Unit unit = Unit.f30640a;
                interfaceC3057a.mo11833c(null);
                return unit;
            }
            zzboVar.zzc = zzbp.zzb;
            Unit unit2 = Unit.f30640a;
            interfaceC3057a.mo11833c(null);
            zzbo zzboVar2 = this.zzd;
            zzboVar2.zza = AbstractC2037z.m7851b(null, 1, null);
            AbstractC2007k.m7755d(zzbo.zzb(zzboVar2).zzc(), null, null, new zzbm(zzhkVar, zzboVar2, null), 3, null);
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
            zzhg zzhgVar = new zzhg(new zzbj(zzboVar2, null));
            if (zzhgVar != objE) {
                zzhkVar2 = zzhkVar;
                obj = zzhgVar;
                this.zze = null;
                this.zzc = 3;
            }
            return objE;
        } catch (Throwable th) {
            interfaceC3057a.mo11833c(null);
            throw th;
        }
    }
}
