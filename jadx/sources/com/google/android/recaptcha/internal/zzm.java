package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzm extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzg zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ zzxn zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzm(zzgr zzgrVar, zzg zzgVar, long j10, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzgrVar;
        this.zzd = zzgVar;
        this.zze = j10;
        this.zzf = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzm(this.zzc, this.zzd, this.zze, this.zzf, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzm) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objM35233b;
        zzgr zzgrVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzgrVar = (zzgr) this.zza;
                    AbstractC8209n.m35242b(obj);
                }
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(Unit.f30640a);
                return C8208m.m35232a(objM35233b);
            }
            AbstractC8209n.m35242b(obj);
            zzgrVar = this.zzc;
            zzg zzgVar = this.zzd;
            long j10 = this.zze;
            zzxn zzxnVar = this.zzf;
            this.zza = zzgrVar;
            this.zzb = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzk(), new zzd(zzgVar, j10, zzxnVar, null), null);
            if (zzhfVar != objE) {
                obj = zzhfVar;
            }
            return objE;
            this.zza = null;
            this.zzb = 2;
            if (((zzhf) obj).zza(zzgrVar.zza(), this) == objE) {
                return objE;
            }
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(Unit.f30640a);
        } catch (zzcg e10) {
            C8208m.a aVar3 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(e10));
        }
        return C8208m.m35232a(objM35233b);
    }
}
