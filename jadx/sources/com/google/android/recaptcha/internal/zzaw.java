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
final class zzaw extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhk zzc;
    final /* synthetic */ zzba zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaw(zzhk zzhkVar, zzba zzbaVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzhkVar;
        this.zzd = zzbaVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzaw(this.zzc, this.zzd, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaw) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhkVar = (zzhk) this.zza;
                    AbstractC8209n.m35242b(obj);
                }
                zzba zzbaVar = this.zzd;
                zzyu zzyuVarZzf = zzyx.zzf();
                zzyv zzyvVarZzf = zzyw.zzf();
                zzyvVarZzf.zzw((String) obj);
                zzyuVarZzf.zzf((zzyw) zzyvVarZzf.zzk());
                return zzas.zzb(zzbaVar, (zzyx) zzyuVarZzf.zzk());
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = this.zzc;
            zzba zzbaVar2 = this.zzd;
            zzbo zzboVar = zzbaVar2.zza;
            String str = zzbaVar2.zzd;
            this.zza = zzhkVar;
            this.zzb = 1;
            obj = new zzhg(new zzbb(zzboVar, str, null));
            if (obj != objE) {
            }
            return objE;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhg) obj).zza(zzhkVar, this);
            if (obj == objE) {
                return objE;
            }
            zzba zzbaVar3 = this.zzd;
            zzyu zzyuVarZzf2 = zzyx.zzf();
            zzyv zzyvVarZzf2 = zzyw.zzf();
            zzyvVarZzf2.zzw((String) obj);
            zzyuVarZzf2.zzf((zzyw) zzyvVarZzf2.zzk());
            return zzas.zzb(zzbaVar3, (zzyx) zzyuVarZzf2.zzk());
        } catch (Exception e10) {
            throw new zzcg(zzce.zzb, zzcd.zzaa, e10.getMessage(), e10);
        }
    }
}
