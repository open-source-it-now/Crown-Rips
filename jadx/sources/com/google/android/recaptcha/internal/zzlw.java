package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlw extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzly zzc;
    final /* synthetic */ zzgr zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlw(zzly zzlyVar, zzgr zzgrVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzlyVar;
        this.zzd = zzgrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzlw(this.zzc, this.zzd, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlw) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0040, code lost:
    
        if (p190P9.AbstractC1987c1.m7712c(20000, r10, r9) == r1) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzly zzlyVar = this.zzc;
                this.zzb = 1;
                if (zzlyVar.zzw(this) != objE) {
                }
                return objE;
            }
            if (i10 == 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                if (i10 != 2) {
                    zzcg zzcgVar = (zzcg) this.zza;
                    AbstractC8209n.m35242b(obj);
                    throw zzcgVar;
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
            zzlv zzlvVar = new zzlv(this.zzc, this.zzd, null);
            this.zzb = 2;
        } catch (Exception e10) {
            e10.getMessage();
            zzcg zzcgVarZza = zzh.zza(e10, new zzcg(zzce.zzb, zzcd.zzV, e10.getMessage(), null, 8, null));
            zzdj zzdjVarZzn = this.zzc.zzn();
            zzmc zzmcVar = zzmc.zza;
            this.zza = zzcgVarZza;
            this.zzb = 3;
            if (zzdjVarZzn.zzc(zzmcVar, this) != objE) {
                throw zzcgVarZza;
            }
        }
    }
}
