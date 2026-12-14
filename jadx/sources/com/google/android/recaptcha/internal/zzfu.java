package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfu extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzgb zzb;
    final /* synthetic */ long zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfu(zzgb zzgbVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzgbVar;
        this.zzc = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzfu zzfuVar = new zzfu(this.zzb, this.zzc, interfaceC8486c);
        zzfuVar.zzd = obj;
        return zzfuVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfu) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x0056  */
    /* JADX WARN: Code duplicated, block: B:22:0x0066  */
    /* JADX WARN: Code duplicated, block: B:24:0x006b A[Catch: Exception -> 0x0013, TRY_ENTER, TryCatch #0 {Exception -> 0x0013, blocks: (B:6:0x000f, B:19:0x0057, B:24:0x006b, B:25:0x0079, B:16:0x0044), top: B:42:0x0009 }] */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzcg zzcgVar;
        zzhk zzhkVar;
        long jLongValue;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhkVar = (zzhk) this.zzd;
                zzgb zzgbVar = this.zzb;
                long j10 = this.zzc;
                this.zzd = zzhkVar;
                this.zza = 1;
                obj = zzgbVar.zzq(j10, this);
                if (obj != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                zzhkVar = (zzhk) this.zzd;
                AbstractC8209n.m35242b(obj);
            } else if (i10 != 2) {
                AbstractC8209n.m35242b(obj);
            } else {
                AbstractC8209n.m35242b(obj);
                zzgb zzgbVar2 = this.zzb;
                zzft zzftVar = new zzft(this.zzc, zzgbVar2, null);
                this.zza = 3;
                obj = zzgbVar2.zzp(zzftVar, this);
                if (obj == objE) {
                    return objE;
                }
            }
            jLongValue = this.zzc - ((Number) obj).longValue();
            if (jLongValue >= 500) {
                return AbstractC7993b.m34582d(jLongValue);
            }
            throw new zzcg(zzce.zzc, zzcd.zzas, null, null, 12, null);
            this.zzd = null;
            this.zza = 2;
            if (((zzhg) obj).zza(zzhkVar, this) != objE) {
                zzgb zzgbVar3 = this.zzb;
                zzft zzftVar2 = new zzft(this.zzc, zzgbVar3, null);
                this.zza = 3;
                obj = zzgbVar3.zzp(zzftVar2, this);
                if (obj == objE) {
                }
                jLongValue = this.zzc - ((Number) obj).longValue();
                if (jLongValue >= 500) {
                    return AbstractC7993b.m34582d(jLongValue);
                }
                throw new zzcg(zzce.zzc, zzcd.zzas, null, null, 12, null);
            }
            return objE;
        } catch (Exception e10) {
            zzcg zzcgVar2 = e10 instanceof zzcg ? (zzcg) e10 : null;
            if (zzcgVar2 == null) {
                zzcgVar2 = new zzcg(zzce.zzc, zzcd.zzas, e10.getMessage(), null, 8, null);
            }
            zzgb zzgbVar4 = this.zzb;
            if ((Intrinsics.m34617b(zzgbVar4.zze(), zzdv.zzd) || Intrinsics.m34617b(zzgbVar4.zze(), zzdv.zzc)) && (zzcgVar = zzgbVar4.zzd) != null) {
                throw zzcgVar;
            }
            throw zzcgVar2;
        }
    }
}
