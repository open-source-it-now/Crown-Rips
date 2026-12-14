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
final class zzk extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzgr zzd;
    final /* synthetic */ long zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzk(zzq zzqVar, String str, zzgr zzgrVar, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = zzgrVar;
        this.zze = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzk zzkVar = new zzk(this.zzb, this.zzc, this.zzd, this.zze, interfaceC8486c);
        zzkVar.zzf = obj;
        return zzkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzk) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objM7735b;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            objM7735b = obj;
        } else {
            InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.zzf;
            ArrayList arrayList = new ArrayList();
            for (zzg zzgVar : this.zzb.zzd()) {
                if (zzgVar.zzi()) {
                    arrayList.add(AbstractC2007k.m7753b(interfaceC1956O, null, null, new zzj(this.zzd, zzgVar, this.zzc, this.zze, null), 3, null));
                }
            }
            InterfaceC1971W[] interfaceC1971WArr = (InterfaceC1971W[]) arrayList.toArray(new InterfaceC1971W[0]);
            InterfaceC1971W[] interfaceC1971WArr2 = (InterfaceC1971W[]) Arrays.copyOf(interfaceC1971WArr, interfaceC1971WArr.length);
            this.zza = 1;
            objM7735b = AbstractC1994f.m7735b(interfaceC1971WArr2, this);
            if (objM7735b == objE) {
                return objE;
            }
        }
        String str = this.zzc;
        zzxw zzxwVarZzf = zzxx.zzf();
        zzxwVarZzf.zze(str);
        Iterator it = ((List) objM7735b).iterator();
        while (it.hasNext()) {
            Object objM35240i = ((C8208m) it.next()).m35240i();
            if (C8208m.m35238g(objM35240i)) {
                zzxwVarZzf.zzh((zzxx) objM35240i);
            }
        }
        return (zzxx) zzxwVarZzf.zzk();
    }
}
