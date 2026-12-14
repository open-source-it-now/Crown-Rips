package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfx extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ InterfaceC2033x zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfx(zzgb zzgbVar, long j10, InterfaceC2033x interfaceC2033x, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzgbVar;
        this.zzd = j10;
        this.zze = interfaceC2033x;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, interfaceC8486c);
        zzfxVar.zzf = obj;
        return zzfxVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfx) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x007e A[Catch: zzcg -> 0x0017, PHI: r1 r9
  0x007e: PHI (r1v7 com.google.android.recaptcha.internal.zzgr) = (r1v6 com.google.android.recaptcha.internal.zzgr), (r1v14 com.google.android.recaptcha.internal.zzgr) binds: [B:29:0x007c, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x007e: PHI (r9v12 java.lang.Object) = (r9v11 java.lang.Object), (r9v0 java.lang.Object) binds: [B:29:0x007c, B:12:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #0 {zzcg -> 0x0017, blocks: (B:7:0x0012, B:33:0x0090, B:12:0x001e, B:30:0x007e, B:15:0x0026, B:28:0x0067, B:18:0x0032, B:25:0x0054, B:21:0x003e), top: B:39:0x000a }] */
    /* JADX WARN: Code duplicated, block: B:32:0x008f  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        zzgr zzgrVar2;
        zzgr zzgrVar3;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzgrVar = (zzgr) this.zzf;
                zzfp zzfpVar = this.zzc.zza;
                long j10 = this.zzd;
                this.zzf = zzgrVar;
                this.zza = zzgrVar;
                this.zzb = 1;
                obj = zzfpVar.zzp(j10, this);
                if (obj != objE) {
                    zzgrVar2 = zzgrVar;
                }
                return objE;
            }
            if (i10 == 1) {
                zzgrVar = (zzgr) this.zza;
                zzgrVar2 = (zzgr) this.zzf;
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 == 2) {
                    zzgrVar3 = (zzgr) this.zzf;
                    AbstractC8209n.m35242b(obj);
                    zzxn zzxnVar = (zzxn) obj;
                    zzgb zzgbVar = this.zzc;
                    zzgbVar.zze = zzxnVar;
                    zzfp zzfpVar2 = zzgbVar.zza;
                    long j11 = this.zzd;
                    this.zzf = zzgrVar3;
                    this.zzb = 3;
                    obj = zzfpVar2.zzn(zzxnVar, j11, this);
                    if (obj != objE) {
                        this.zzf = null;
                        this.zzb = 4;
                        if (((zzhg) obj).zza(zzgrVar3.zza(), this) == objE) {
                        }
                    }
                    return objE;
                }
                if (i10 != 3) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzgrVar3 = (zzgr) this.zzf;
                    AbstractC8209n.m35242b(obj);
                    this.zzf = null;
                    this.zzb = 4;
                    if (((zzhg) obj).zza(zzgrVar3.zza(), this) == objE) {
                        return objE;
                    }
                }
            }
            this.zzc.zzf = zzdv.zzb;
            return AbstractC7993b.m34579a(this.zze.mo7848A(Unit.f30640a));
            this.zzf = zzgrVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj != objE) {
                zzgrVar3 = zzgrVar2;
                zzxn zzxnVar2 = (zzxn) obj;
                zzgb zzgbVar2 = this.zzc;
                zzgbVar2.zze = zzxnVar2;
                zzfp zzfpVar3 = zzgbVar2.zza;
                long j12 = this.zzd;
                this.zzf = zzgrVar3;
                this.zzb = 3;
                obj = zzfpVar3.zzn(zzxnVar2, j12, this);
                if (obj != objE) {
                    this.zzf = null;
                    this.zzb = 4;
                    if (((zzhg) obj).zza(zzgrVar3.zza(), this) == objE) {
                    }
                    this.zzc.zzf = zzdv.zzb;
                    return AbstractC7993b.m34579a(this.zze.mo7848A(Unit.f30640a));
                }
            }
            return objE;
        } catch (zzcg e10) {
            this.zzc.zzd = e10;
            throw e10;
        }
    }
}
