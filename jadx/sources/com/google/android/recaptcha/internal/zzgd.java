package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgd extends AbstractC8004m implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzge zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgd(zzge zzgeVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzgeVar;
        this.zze = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzgd zzgdVar = new zzgd(this.zzd, this.zze, interfaceC8486c);
        zzgdVar.zzf = obj;
        return zzgdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgd) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b7 A[Catch: zzcg -> 0x0017, PHI: r1 r13
  0x00b7: PHI (r1v6 com.google.android.recaptcha.internal.zzhk) = (r1v5 com.google.android.recaptcha.internal.zzhk), (r1v12 com.google.android.recaptcha.internal.zzhk) binds: [B:33:0x00b5, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x00b7: PHI (r13v12 java.lang.Object) = (r13v11 java.lang.Object), (r13v0 java.lang.Object) binds: [B:33:0x00b5, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {zzcg -> 0x0017, blocks: (B:7:0x0012, B:37:0x00c5, B:12:0x001e, B:34:0x00b7, B:15:0x0029, B:32:0x00a1, B:18:0x0038, B:29:0x008f, B:26:0x006b), top: B:45:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00c4  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        double d10;
        zzhk zzhkVar2;
        double d11;
        zzhk zzhkVar3;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzc;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhkVar = (zzhk) this.zzf;
                zzge zzgeVar = this.zzd;
                if (Intrinsics.m34617b(zzgeVar.zzb, zzdv.zzb) || Intrinsics.m34617b(zzgeVar.zzb, zzdv.zzd)) {
                    return Unit.f30640a;
                }
                zzgeVar.zzb = zzdv.zzc;
                double d12 = this.zze;
                zzfp zzfpVar = zzgeVar.zza;
                double d13 = 0.6d * d12;
                this.zzf = zzhkVar;
                this.zza = zzhkVar;
                double d14 = d12 * 0.4d;
                this.zzb = d14;
                this.zzc = 1;
                obj = zzfpVar.zzp((long) d13, this);
                if (obj != objE) {
                    d10 = d14;
                    zzhkVar2 = zzhkVar;
                }
                return objE;
            }
            if (i10 == 1) {
                d10 = this.zzb;
                zzhkVar = (zzhk) this.zza;
                zzhkVar2 = (zzhk) this.zzf;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 == 2) {
                    d11 = this.zzb;
                    zzhkVar3 = (zzhk) this.zzf;
                    AbstractC8209n.m35242b(obj);
                    zzxn zzxnVar = (zzxn) obj;
                    zzge zzgeVar2 = this.zzd;
                    zzgeVar2.zzc = zzxnVar;
                    this.zzf = zzhkVar3;
                    this.zzc = 3;
                    obj = zzgeVar2.zza.zzn(zzxnVar, (long) d11, this);
                    if (obj != objE) {
                        this.zzf = null;
                        this.zzc = 4;
                        if (((zzhg) obj).zza(zzhkVar3, this) == objE) {
                        }
                    }
                    return objE;
                }
                if (i10 != 3) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhkVar3 = (zzhk) this.zzf;
                    AbstractC8209n.m35242b(obj);
                    this.zzf = null;
                    this.zzc = 4;
                    if (((zzhg) obj).zza(zzhkVar3, this) == objE) {
                        return objE;
                    }
                }
            }
            this.zzd.zzb = zzdv.zzb;
            return Unit.f30640a;
            this.zzf = zzhkVar2;
            this.zza = null;
            this.zzb = d10;
            this.zzc = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            if (obj != objE) {
                d11 = d10;
                zzhkVar3 = zzhkVar2;
                zzxn zzxnVar2 = (zzxn) obj;
                zzge zzgeVar3 = this.zzd;
                zzgeVar3.zzc = zzxnVar2;
                this.zzf = zzhkVar3;
                this.zzc = 3;
                obj = zzgeVar3.zza.zzn(zzxnVar2, (long) d11, this);
                if (obj != objE) {
                    this.zzf = null;
                    this.zzc = 4;
                    if (((zzhg) obj).zza(zzhkVar3, this) == objE) {
                    }
                    this.zzd.zzb = zzdv.zzb;
                    return Unit.f30640a;
                }
            }
            return objE;
        } catch (zzcg e10) {
            this.zzd.zzb = zzdv.zzd;
            throw e10;
        }
    }
}
