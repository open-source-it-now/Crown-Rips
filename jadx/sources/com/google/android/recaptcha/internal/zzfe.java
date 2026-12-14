package com.google.android.recaptcha.internal;

import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.AbstractC8056f;
import p462l8.AbstractC8209n;
import p462l8.AbstractC8213r;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfe extends AbstractC8004m implements Function2 {
    final /* synthetic */ zzyg zza;
    final /* synthetic */ zzfp zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfe(zzyg zzygVar, zzfp zzfpVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = zzygVar;
        this.zzb = zzfpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzfe(this.zza, this.zzb, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfe) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        try {
            zzyg zzygVar = this.zza;
            List<zzyi> listZzk = zzygVar.zzk();
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(listZzk, 10)), 16));
            for (zzyi zzyiVar : listZzk) {
                Pair pairM35247a = AbstractC8213r.m35247a(zzyiVar.zzg(), zzyiVar.zzi());
                linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
            }
            zzfp zzfpVar = this.zzb;
            zzfp.zze(zzfpVar).zzb(linkedHashMap);
            zzfp.zzb(zzfpVar).zze(zzygVar);
            return Unit.f30640a;
        } catch (zzcg e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzcg(zzce.zzb, zzcd.zzav, e11.getMessage(), null, 8, null);
        }
    }
}
