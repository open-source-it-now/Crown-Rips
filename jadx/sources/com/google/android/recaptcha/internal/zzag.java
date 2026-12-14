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
final class zzag extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzaj zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzag(zzaj zzajVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzajVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzag zzagVar = new zzag(this.zzb, this.zzc, interfaceC8486c);
        zzagVar.zzd = obj;
        return zzagVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzag) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            return obj;
        }
        zzaf zzafVar = new zzaf(this.zzb, this.zzc, (zzhk) this.zzd, null);
        this.zza = 1;
        Object objM7658e = AbstractC1958P.m7658e(zzafVar, this);
        return objM7658e == objE ? objE : objM7658e;
    }
}
