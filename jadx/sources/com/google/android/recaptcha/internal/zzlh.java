package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC2007k;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlh extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlh(zzly zzlyVar, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzlyVar;
        this.zzd = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzlh zzlhVar = new zzlh(this.zzc, this.zzd, interfaceC8486c);
        zzlhVar.zze = obj;
        return zzlhVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlh) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzhk zzhkVar3;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    zzhkVar3 = (zzhk) this.zze;
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhk zzhkVar4 = (zzhk) this.zza;
                    zzhk zzhkVar5 = (zzhk) this.zze;
                    AbstractC8209n.m35242b(obj);
                    zzhkVar2 = zzhkVar4;
                    zzhkVar = zzhkVar5;
                }
                zzly zzlyVar = this.zzc;
                AbstractC2007k.m7755d(zzlyVar.zzD().zzb(), null, null, new zzlg(zzlyVar, zzhkVar3, (String) obj, null), 3, null);
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zze;
            zzib zzibVarZzp = zzly.zzp(this.zzc);
            zzxn zzxnVar = this.zzd;
            this.zze = zzhkVar;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = zzibVarZzp.zzc(zzxnVar, this);
            if (obj != objE) {
                zzhkVar2 = zzhkVar;
            }
            return objE;
            this.zze = zzhkVar;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhg) obj).zza(zzhkVar2, this);
            if (obj == objE) {
                return objE;
            }
            zzhkVar3 = zzhkVar;
            zzly zzlyVar2 = this.zzc;
            AbstractC2007k.m7755d(zzlyVar2.zzD().zzb(), null, null, new zzlg(zzlyVar2, zzhkVar3, (String) obj, null), 3, null);
            return Unit.f30640a;
        } catch (zzcg e10) {
            this.zzc.zzz().mo7849p(e10);
        }
    }
}
