package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC1958P;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzl extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzq zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzl(zzq zzqVar, String str, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzqVar;
        this.zzc = str;
        this.zzd = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzl zzlVar = new zzl(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzlVar.zze = obj;
        return zzlVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzl) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            return obj;
        }
        zzk zzkVar = new zzk(this.zzb, this.zzc, (zzgr) this.zze, this.zzd, null);
        this.zza = 1;
        Object objM7658e = AbstractC1958P.m7658e(zzkVar, this);
        return objM7658e == objE ? objE : objM7658e;
    }
}
