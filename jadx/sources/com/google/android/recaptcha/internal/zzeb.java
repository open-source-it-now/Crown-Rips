package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzeb extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzeh zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ zzdw zzd;
    final /* synthetic */ zzdq zze;
    final /* synthetic */ long zzf;
    final /* synthetic */ zzhh zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzeb(zzeh zzehVar, String str, zzdw zzdwVar, zzdq zzdqVar, long j10, zzhh zzhhVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzehVar;
        this.zzc = str;
        this.zzd = zzdwVar;
        this.zze = zzdqVar;
        this.zzf = j10;
        this.zzg = zzhhVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzeb zzebVar = new zzeb(this.zzb, this.zzc, this.zzd, this.zze, this.zzf, this.zzg, interfaceC8486c);
        zzebVar.zzh = obj;
        return zzebVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzeb) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x005e, code lost:
    
        if (r15 != r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x00b0, code lost:
    
        if (r15 == r0) goto L33;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzgr zzgrVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        if (i10 != 0) {
            if (i10 == 1) {
                zzgrVar = (zzgr) this.zzh;
                AbstractC8209n.m35242b(obj);
                this.zzh = null;
                this.zza = 2;
                obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            } else {
                if (i10 != 2) {
                    if (i10 != 3) {
                        AbstractC8209n.m35242b(obj);
                    } else {
                        zzgrVar = (zzgr) this.zzh;
                        AbstractC8209n.m35242b(obj);
                        this.zzh = null;
                        this.zza = 4;
                        obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
                    }
                    return (zzeq) obj;
                }
                AbstractC8209n.m35242b(obj);
            }
            return (zzeq) obj;
        }
        AbstractC8209n.m35242b(obj);
        zzgrVar = (zzgr) this.zzh;
        zzeh zzehVar = this.zzb;
        zzeq zzeqVar = zzehVar.zzc;
        if (zzeqVar != null) {
            String str = this.zzc;
            this.zzh = zzgrVar;
            this.zza = 1;
            obj = new zzhf(45, new zzeg(zzeqVar, str, null), null);
            if (obj != objE) {
                this.zzh = null;
                this.zza = 2;
                obj = ((zzhf) obj).zza(zzgrVar.zza(), this);
            }
        } else {
            zzdw zzgeVar = this.zzd;
            if (zzgeVar == null) {
                String str2 = this.zzc;
                zzdq zzdqVar = this.zze;
                zzfp zzfpVar = new zzfp(str2);
                zzgeVar = Intrinsics.m34617b(zzdqVar, zzdq.zza) ? new zzge(zzfpVar) : new zzgb(zzfpVar, new zzct());
            }
            zzdw zzdwVar = zzgeVar;
            String str3 = this.zzc;
            long j10 = this.zzf;
            zzhh zzhhVar = this.zzg;
            this.zzh = zzgrVar;
            this.zza = 3;
            obj = new zzhg(new zzee(zzehVar, j10, zzdwVar, str3, zzhhVar, null));
            if (obj != objE) {
                this.zzh = null;
                this.zza = 4;
                obj = ((zzhg) obj).zza(zzgrVar.zza(), this);
            }
        }
        return objE;
    }
}
