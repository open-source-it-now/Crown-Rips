package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.C1981a1;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzet extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzet(zzfp zzfpVar, String str, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzfpVar;
        this.zzc = str;
        this.zzd = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzet zzetVar = new zzet(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzetVar.zze = obj;
        return zzetVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzet) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzgrVar = (zzgr) this.zze;
                    AbstractC8209n.m35242b(obj);
                }
                return (zzxx) obj;
            }
            AbstractC8209n.m35242b(obj);
            zzgrVar = (zzgr) this.zze;
            zzq zzqVarZzb = zzfp.zzb(this.zzb);
            String str = this.zzc;
            long j10 = this.zzd;
            this.zze = zzgrVar;
            this.zza = 1;
            obj = zzqVarZzb.zzb(str, j10, this);
            if (obj != objE) {
            }
            return objE;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            if (obj == objE) {
                return objE;
            }
            return (zzxx) obj;
        } catch (C1981a1 e10) {
            throw new zzcg(zzce.zzb, zzcd.zzb, e10.getMessage(), null, 8, null);
        } catch (zzcg e11) {
            throw e11;
        } catch (Exception e12) {
            throw new zzcg(zzce.zzb, zzcd.zzaa, e12.getMessage(), null, 8, null);
        }
    }
}
