package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhy extends AbstractC8004m implements Function2 {
    final /* synthetic */ zzib zza;
    final /* synthetic */ String zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhy(zzib zzibVar, String str, String str2, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = zzibVar;
        this.zzb = str;
        this.zzc = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzhy(this.zza, this.zzb, this.zzc, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhy) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        try {
            zzib.zza(this.zza).zzc(this.zzb, this.zzc);
            return Unit.f30640a;
        } catch (Exception e10) {
            throw new zzcg(zzce.zzk, zzcd.zzT, e10.getMessage(), null, 8, null);
        }
    }
}
