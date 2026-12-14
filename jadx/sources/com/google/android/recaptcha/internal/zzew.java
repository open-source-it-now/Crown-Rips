package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8009E;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzew extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzfp zzd;
    final /* synthetic */ zzgr zze;
    final /* synthetic */ zzye zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzew(long j10, zzfp zzfpVar, zzgr zzgrVar, zzye zzyeVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = j10;
        this.zzd = zzfpVar;
        this.zze = zzgrVar;
        this.zzf = zzyeVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzew(this.zzc, this.zzd, this.zze, this.zzf, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzew) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:25:0x0050  */
    /* JADX WARN: Code duplicated, block: B:27:0x0057  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        C8009E c8009e;
        C8009E c8009e2;
        Object objZzc;
        zzcg zzcgVar;
        Object objE = AbstractC8638b.m37196e();
        if (this.zzb != 0) {
            c8009e2 = (C8009E) this.zza;
            try {
                AbstractC8209n.m35242b(obj);
                objZzc = obj;
            } catch (Exception e10) {
                e = e10;
                zzcgVar = (zzcg) c8009e2.f30725a;
                if (zzcgVar == null) {
                    throw zzfp.zzd(this.zzd, e);
                }
                throw zzcgVar;
            }
        } else {
            AbstractC8209n.m35242b(obj);
            C8009E c8009e3 = new C8009E();
            try {
                long j10 = this.zzc;
                zzev zzevVar = new zzev(this.zze, this.zzd, this.zzf, c8009e3, null);
                c8009e = c8009e3;
                try {
                    this.zza = c8009e;
                    this.zzb = 1;
                    objZzc = zzcx.zzc(j10, 20, 100L, 1000L, 2.0d, zzevVar, this);
                    if (objZzc == objE) {
                        return objE;
                    }
                    c8009e2 = c8009e;
                } catch (Exception e11) {
                    e = e11;
                    c8009e2 = c8009e;
                    zzcgVar = (zzcg) c8009e2.f30725a;
                    if (zzcgVar == null) {
                        throw zzfp.zzd(this.zzd, e);
                    }
                    throw zzcgVar;
                }
            } catch (Exception e12) {
                e = e12;
                c8009e = c8009e3;
            }
        }
        return (zzyg) objZzc;
    }
}
