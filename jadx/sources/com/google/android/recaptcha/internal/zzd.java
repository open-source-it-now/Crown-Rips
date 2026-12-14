package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC1987c1;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzd extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzxn zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzd(zzg zzgVar, long j10, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzgVar;
        this.zzc = j10;
        this.zzd = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzd zzdVar = new zzd(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzdVar.zze = obj;
        return zzdVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzd) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0042, code lost:
    
        if (r10 != r0) goto L18;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzgr zzgrVar = (zzgr) this.zze;
                zzg zzgVar = this.zzb;
                if (zzgVar.zzi()) {
                    return Unit.f30640a;
                }
                long j10 = this.zzc;
                zzc zzcVar = new zzc(zzgrVar, zzgVar, this.zzd, null);
                this.zza = 1;
                obj = AbstractC1987c1.m7712c(j10, zzcVar, this);
            } else {
                if (i10 != 1) {
                    if (i10 != 2) {
                        zzcg zzcgVar = (zzcg) this.zze;
                        AbstractC8209n.m35242b(obj);
                        throw zzcgVar;
                    }
                    AbstractC8209n.m35242b(obj);
                    zzg zzgVar2 = this.zzb;
                    zzcg zzcgVar2 = (zzcg) obj;
                    this.zze = zzcgVar2;
                    this.zza = 3;
                    if (zzgVar2.zzc(zzcgVar2, this) != objE) {
                        throw zzcgVar2;
                    }
                    return objE;
                }
                AbstractC8209n.m35242b(obj);
            }
            AbstractC8209n.m35242b(((C8208m) obj).m35240i());
            this.zzb.zza = true;
            return Unit.f30640a;
        } catch (Exception e10) {
            zzg zzgVar3 = this.zzb;
            zzgVar3.zza = false;
            this.zza = 2;
            obj = zzgVar3.zzf(e10, this);
            if (obj != objE) {
            }
        }
    }
}
