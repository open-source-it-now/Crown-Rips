package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.AbstractC1987c1;
import p190P9.C1981a1;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfo extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ long zzb;
    final /* synthetic */ zzfp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfo(long j10, zzfp zzfpVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = j10;
        this.zzc = zzfpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzfo zzfoVar = new zzfo(this.zzb, this.zzc, interfaceC8486c);
        zzfoVar.zzd = obj;
        return zzfoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfo) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object objE = AbstractC8638b.m37196e();
        try {
            if (this.zza != 0) {
                AbstractC8209n.m35242b(obj);
            } else {
                AbstractC8209n.m35242b(obj);
                zzgr zzgrVar = (zzgr) this.zzd;
                long j10 = this.zzb;
                zzfn zzfnVar = new zzfn(zzgrVar, this.zzc, null);
                this.zza = 1;
                obj = AbstractC1987c1.m7712c(j10, zzfnVar, this);
                if (obj == objE) {
                    return objE;
                }
            }
            return (zzxn) obj;
        } catch (C1981a1 e10) {
            throw this.zzc.zzt(e10, new zzcg(zzce.zzc, zzcd.zzb, e10.getMessage(), null, 8, null));
        } catch (zzcg e11) {
            if (Intrinsics.m34617b(e11.zzb(), zzce.zzc)) {
                throw this.zzc.zzt(e11, e11);
            }
            throw e11;
        } catch (Exception e12) {
            throw this.zzc.zzt(e12, new zzcg(zzce.zzc, zzcd.zzaz, e12.getMessage(), null, 8, null));
        }
    }
}
