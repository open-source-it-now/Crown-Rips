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
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC1971W;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzn extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ zzxn zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzn(zzq zzqVar, zzgr zzgrVar, long j10, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzqVar;
        this.zzc = zzgrVar;
        this.zzd = j10;
        this.zze = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzn zznVar = new zzn(this.zzb, this.zzc, this.zzd, this.zze, interfaceC8486c);
        zznVar.zzf = obj;
        return zznVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzn) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object objM7735b;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            objM7735b = obj;
        } else {
            InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.zzf;
            ArrayList arrayList = new ArrayList();
            Iterator it = this.zzb.zzd().iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC2007k.m7753b(interfaceC1956O, null, null, new zzm(this.zzc, (zzg) it.next(), this.zzd, this.zze, null), 3, null));
            }
            InterfaceC1971W[] interfaceC1971WArr = (InterfaceC1971W[]) arrayList.toArray(new InterfaceC1971W[0]);
            InterfaceC1971W[] interfaceC1971WArr2 = (InterfaceC1971W[]) Arrays.copyOf(interfaceC1971WArr, interfaceC1971WArr.length);
            this.zza = 1;
            objM7735b = AbstractC1994f.m7735b(interfaceC1971WArr2, this);
            if (objM7735b == objE) {
                return objE;
            }
        }
        List list = (List) objM7735b;
        if (list == null || !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (!C8208m.m35237f(((C8208m) it2.next()).m35240i())) {
                    return Unit.f30640a;
                }
            }
        }
        throw new zzcg(zzce.zzb, zzcd.zzY, null, null, 12, null);
    }
}
