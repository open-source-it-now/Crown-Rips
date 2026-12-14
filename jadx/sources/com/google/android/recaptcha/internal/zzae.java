package com.google.android.recaptcha.internal;

import java.util.List;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzae extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzhk zzc;
    final /* synthetic */ zzar zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ List zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzae(zzhk zzhkVar, zzar zzarVar, String str, List list, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzhkVar;
        this.zzd = zzarVar;
        this.zze = str;
        this.zzf = list;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzae(this.zzc, this.zzd, this.zze, this.zzf, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzae) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0036, code lost:
    
        if (r5 == r0) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        if (i10 != 0) {
            if (i10 != 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                zzhkVar = (zzhk) this.zza;
                AbstractC8209n.m35242b(obj);
            }
            this.zzf.add((zzat) obj);
            return Unit.f30640a;
        }
        AbstractC8209n.m35242b(obj);
        zzhkVar = this.zzc;
        zzar zzarVar = this.zzd;
        String str = this.zze;
        this.zza = zzhkVar;
        this.zzb = 1;
        obj = zzarVar.zzc(str, this);
        if (obj != objE) {
        }
        return objE;
        this.zza = null;
        this.zzb = 2;
        obj = ((zzhg) obj).zza(zzhkVar, this);
    }
}
