package com.google.android.recaptcha.internal;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC1994f;
import p190P9.AbstractC2007k;
import p190P9.InterfaceC1931B0;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzaf extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzhk zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzaf(zzaj zzajVar, String str, zzhk zzhkVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzajVar;
        this.zzc = str;
        this.zzd = zzhkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzafVar.zze = obj;
        return zzafVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzaf) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 == 0) {
            InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.zze;
            ArrayList arrayList = new ArrayList();
            zzaj zzajVar = this.zzb;
            String str = this.zzc;
            zzajVar.zzn().put(str, arrayList);
            ArrayList arrayList2 = new ArrayList();
            List list = zzajVar.zza;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : list) {
                if (((zzar) obj2).zzi()) {
                    arrayList3.add(obj2);
                }
            }
            Iterator it = arrayList3.iterator();
            while (it.hasNext()) {
                arrayList2.add(AbstractC2007k.m7755d(interfaceC1956O, null, null, new zzae(this.zzd, (zzar) it.next(), str, arrayList, null), 3, null));
                arrayList = arrayList;
                str = str;
            }
            InterfaceC1931B0[] interfaceC1931B0Arr = (InterfaceC1931B0[]) arrayList2.toArray(new InterfaceC1931B0[0]);
            InterfaceC1931B0[] interfaceC1931B0Arr2 = (InterfaceC1931B0[]) Arrays.copyOf(interfaceC1931B0Arr, interfaceC1931B0Arr.length);
            this.zza = 1;
            if (AbstractC1994f.m7737d(interfaceC1931B0Arr2, this) == objE) {
                return objE;
            }
        }
        C8208m.a aVar = C8208m.f31136b;
        return C8208m.m35232a(C8208m.m35233b(this.zzb.zzp(this.zzc)));
    }
}
