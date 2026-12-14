package com.google.android.recaptcha.internal;

import android.app.Application;
import android.os.Build;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzey extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzfp zzb;
    final /* synthetic */ zzhk zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzey(zzfp zzfpVar, zzhk zzhkVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzfpVar;
        this.zzc = zzhkVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzey(this.zzb, this.zzc, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzey) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        AbstractC8209n.m35242b(obj);
        if (i10 != 0) {
            return obj;
        }
        zzfp zzfpVar = this.zzb;
        String str = zzfpVar.zza;
        String packageName = zzfpVar.zzs().getPackageName();
        String strZza = this.zzc.zza().zza();
        zzci zzciVarZze = zzfp.zze(zzfpVar);
        zzda zzdaVarZzh = zzfp.zzh(zzfpVar);
        Application applicationZzs = zzfpVar.zzs();
        int i11 = Build.VERSION.SDK_INT;
        String strZza2 = zzciVarZze.zza();
        zzzc zzzcVarZzf = zzzd.zzf();
        zzzcVarZzf.zzw(str);
        zzzcVarZzf.zzt(packageName);
        zzzcVarZzf.zzx(zzdaVarZzh.zzd(applicationZzs));
        zzzcVarZzf.zzu("18.7.1");
        zzzcVarZzf.zzv(strZza);
        zzzcVarZzf.zzs(String.valueOf(i11));
        zzzcVarZzf.zzr(strZza2);
        zzzcVarZzf.zzf(zzdaVarZzh.zzb(applicationZzs));
        zzzcVarZzf.zzq(zzdaVarZzh.zzc(applicationZzs));
        zzzcVarZzf.zze(zzdaVarZzh.zza(applicationZzs));
        zzzd zzzdVar = (zzzd) zzzcVarZzf.zzk();
        zzzd zzzdVarZza = zzfp.zzb(zzfpVar).zza();
        zzzc zzzcVar = (zzzc) zzzdVar.zzr();
        zzzcVar.zzh(zzzdVarZza);
        zzzd zzzdVar2 = (zzzd) zzzcVar.zzk();
        zzht zzhtVarZzi = zzfp.zzi(zzfpVar);
        String strZzb = zzfp.zzg(zzfpVar).zzb();
        this.zza = 1;
        Object objZzc = zzhtVarZzi.zzc(strZzb, zzzdVar2, this);
        return objZzc == objE ? objE : objZzc;
    }
}
