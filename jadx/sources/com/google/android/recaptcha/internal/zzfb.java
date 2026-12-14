package com.google.android.recaptcha.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.sequences.AbstractC8092j;
import p190P9.AbstractC1937E0;
import p190P9.AbstractC1939F0;
import p190P9.AbstractC1994f;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfb extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzxn zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfb(zzfp zzfpVar, zzxn zzxnVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzfpVar;
        this.zzc = zzxnVar;
        this.zzd = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzfb zzfbVar = new zzfb(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzfbVar.zze = obj;
        return zzfbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfb) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0052, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhf) r9).zza(r1, r8) == r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    zzhkVar = (zzhk) this.zze;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        zzcg zzcgVar = (zzcg) this.zze;
                        AbstractC8209n.m35242b(obj);
                        throw zzcgVar;
                    }
                    AbstractC8209n.m35242b(obj);
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zze;
            zzfp zzfpVar = this.zzb;
            zzxn zzxnVar = this.zzc;
            zzfp.zzv(zzxnVar.zzP());
            zzq zzqVarZzb = zzfp.zzb(zzfpVar);
            long j10 = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            obj = zzqVarZzb.zzc(j10, zzxnVar, this);
            if (obj != objE) {
            }
            return objE;
            this.zze = null;
            this.zza = 2;
        } catch (zzcg e10) {
            zzfp zzfpVar2 = this.zzb;
            AbstractC1939F0.m7521f(zzfp.zzf(zzfpVar2).zzd().getCoroutineContext(), null, 1, null);
            List listQ = AbstractC8092j.m34803Q(AbstractC1937E0.m7513j(zzfp.zzf(zzfpVar2).zzd().getCoroutineContext()).getChildren());
            this.zze = e10;
            this.zza = 3;
            if (AbstractC1994f.m7736c(listQ, this) != objE) {
                throw e10;
            }
        }
    }
}
