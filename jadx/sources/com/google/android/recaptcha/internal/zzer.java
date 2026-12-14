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
final class zzer extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzye zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzer(zzfp zzfpVar, zzye zzyeVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzfpVar;
        this.zzc = zzyeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzer(this.zzb, this.zzc, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzer) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object objE = AbstractC8638b.m37196e();
        try {
            if (this.zza != 0) {
                AbstractC8209n.m35242b(obj);
            } else {
                AbstractC8209n.m35242b(obj);
                zzfp zzfpVar = this.zzb;
                zzif zzifVarZzj = zzfp.zzj(zzfpVar);
                zzcy zzcyVarZzg = zzfp.zzg(zzfpVar);
                zzye zzyeVar = this.zzc;
                this.zza = 1;
                obj = zzifVarZzj.zzb(zzcyVarZzg, zzyeVar, this);
                if (obj == objE) {
                    return objE;
                }
            }
            return (zzyg) obj;
        } catch (Exception e10) {
            throw zzfp.zzd(this.zzb, e10);
        }
    }
}
