package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfy extends AbstractC8004m implements Function1 {
    int zza;
    final /* synthetic */ zzhk zzb;
    final /* synthetic */ zzgb zzc;
    final /* synthetic */ long zzd;
    final /* synthetic */ InterfaceC2033x zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfy(zzhk zzhkVar, zzgb zzgbVar, long j10, InterfaceC2033x interfaceC2033x, InterfaceC8486c interfaceC8486c) {
        super(1, interfaceC8486c);
        this.zzb = zzhkVar;
        this.zzc = zzgbVar;
        this.zzd = j10;
        this.zze = interfaceC2033x;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
        return new zzfy(this.zzb, this.zzc, this.zzd, this.zze, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzfy) create((InterfaceC8486c) obj)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            return obj;
        }
        zzhk zzhkVar = this.zzb;
        zzfx zzfxVar = new zzfx(this.zzc, this.zzd, this.zze, null);
        this.zza = 1;
        Object objZze = zzhj.zze(zzhkVar, 41, zzfxVar, this);
        return objZze == objE ? objE : objZze;
    }
}
