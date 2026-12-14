package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzee extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzeh zzb;
    final /* synthetic */ long zzc;
    final /* synthetic */ zzdw zzd;
    final /* synthetic */ String zze;
    final /* synthetic */ zzhh zzf;
    private /* synthetic */ Object zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzee(zzeh zzehVar, long j10, zzdw zzdwVar, String str, zzhh zzhhVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzehVar;
        this.zzc = j10;
        this.zzd = zzdwVar;
        this.zze = str;
        this.zzf = zzhhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzee zzeeVar = new zzee(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, interfaceC8486c);
        zzeeVar.zzg = obj;
        return zzeeVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzee) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhkVar = (zzhk) this.zzg;
                    AbstractC8209n.m35242b(obj);
                }
                zzeq zzeqVar = new zzeq(this.zzd, this.zze, this.zzf);
                this.zzb.zzc = zzeqVar;
                return zzeqVar;
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zzg;
            zzeh zzehVar = this.zzb;
            long j10 = this.zzc;
            zzeh.zzf(zzehVar, j10);
            zzdw zzdwVar = this.zzd;
            this.zzg = zzhkVar;
            this.zza = 1;
            obj = zzdwVar.zzb(j10, this);
            if (obj != objE) {
            }
            return objE;
            this.zzg = null;
            this.zza = 2;
            if (((zzhg) obj).zza(zzhkVar, this) == objE) {
                return objE;
            }
            zzeq zzeqVar2 = new zzeq(this.zzd, this.zze, this.zzf);
            this.zzb.zzc = zzeqVar2;
            return zzeqVar2;
        } catch (zzcg e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzcg(zzce.zzb, zzcd.zza, e11.getMessage(), null, 8, null);
        }
    }
}
