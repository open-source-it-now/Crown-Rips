package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzay extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzba zzb;
    final /* synthetic */ zzxp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzay(zzba zzbaVar, zzxp zzxpVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzbaVar;
        this.zzc = zzxpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzay zzayVar = new zzay(this.zzb, this.zzc, interfaceC8486c);
        zzayVar.zzd = obj;
        return zzayVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzay) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x006b, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r9).zza(r1, r8) == r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        if (i10 != 0) {
            if (i10 != 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                zzhkVar = (zzhk) this.zzd;
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
        AbstractC8209n.m35242b(obj);
        zzhkVar = (zzhk) this.zzd;
        zzba zzbaVar = this.zzb;
        if (zzbaVar.zzb.zzb(zzba.zzb(zzbaVar))) {
            zzxp zzxpVar = this.zzc;
            if (zzxpVar.zzf() != 0) {
                zzbaVar.zzd = zzba.zzp(zzxpVar.zzg());
                zzbaVar.zza.zzj(zzxpVar.zzf());
                zzbo zzboVar = zzbaVar.zza;
                this.zzd = zzhkVar;
                this.zza = 1;
                obj = zzboVar.zze(this);
                if (obj != objE) {
                }
                return objE;
            }
        }
        zzbaVar.zzo(false);
        throw new zzcg(zzce.zzb, zzcd.zzab, null, null, 12, null);
        this.zzd = null;
        this.zza = 2;
    }
}
