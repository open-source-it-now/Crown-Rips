package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8009E;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzev extends AbstractC8004m implements Function1 {
    Object zza;
    int zzb;
    final /* synthetic */ zzgr zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzye zze;
    final /* synthetic */ C8009E zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzev(zzgr zzgrVar, zzfp zzfpVar, zzye zzyeVar, C8009E c8009e, InterfaceC8486c interfaceC8486c) {
        super(1, interfaceC8486c);
        this.zzc = zzgrVar;
        this.zzd = zzfpVar;
        this.zze = zzyeVar;
        this.zzf = c8009e;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(InterfaceC8486c interfaceC8486c) {
        return new zzev(this.zzc, this.zzd, this.zze, this.zzf, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function1
    public final /* bridge */ /* synthetic */ Object invoke(Object obj) {
        return ((zzev) create((InterfaceC8486c) obj)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzb;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzgrVar = (zzgr) this.zza;
                    AbstractC8209n.m35242b(obj);
                }
                return (zzyg) obj;
            }
            AbstractC8209n.m35242b(obj);
            zzgrVar = this.zzc;
            zzfp zzfpVar = this.zzd;
            zzye zzyeVar = this.zze;
            this.zza = zzgrVar;
            this.zzb = 1;
            obj = new zzhf(48, new zzes(zzfpVar, zzyeVar, null), null);
            if (obj != objE) {
            }
            return objE;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj == objE) {
                return objE;
            }
            return (zzyg) obj;
        } catch (zzcg e10) {
            this.zzf.f30725a = e10;
            throw e10;
        }
    }
}
