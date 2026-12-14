package com.google.android.recaptcha.internal;

import java.util.Arrays;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8010F;
import p190P9.AbstractC1958P;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzin extends AbstractC8004m implements Function2 {
    final /* synthetic */ Exception zza;
    final /* synthetic */ zziz zzb;
    final /* synthetic */ zzip zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzin(Exception exc, zziz zzizVar, zzip zzipVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = exc;
        this.zzb = zzizVar;
        this.zzc = zzipVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzin zzinVar = new zzin(this.zza, this.zzb, this.zzc, interfaceC8486c);
        zzinVar.zzd = obj;
        return zzinVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzin) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        zzys zzysVarZza;
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        InterfaceC1956O interfaceC1956O = (InterfaceC1956O) this.zzd;
        Exception exc = this.zza;
        if (exc instanceof zzdm) {
            zzysVarZza = ((zzdm) exc).zza();
            zzysVarZza.zze(this.zzb.zza());
        } else {
            zziz zzizVar = this.zzb;
            zzys zzysVarZzf = zzyt.zzf();
            zzysVarZzf.zze(zzizVar.zza());
            zzysVarZzf.zzr(2);
            zzysVarZzf.zzq(2);
            zzysVarZza = zzysVarZzf;
        }
        zzyt zzytVar = (zzyt) zzysVarZza.zzk();
        zzytVar.zzl();
        zzytVar.zzk();
        C8010F.m34599b(exc.getClass()).mo2722l();
        exc.getMessage();
        zziz zzizVar2 = this.zzb;
        zzcs zzcsVarZzb = zzizVar2.zzb();
        zzcs zzcsVar = zzizVar2.zza;
        if (zzcsVar == null) {
            zzcsVar = null;
        }
        zzww zzwwVarZza = zzhd.zza(zzcsVarZzb, zzcsVar);
        String strZzd = zzizVar2.zzd();
        if (strZzd.length() == 0) {
            strZzd = "recaptcha.m.Main.rge";
        }
        if (AbstractC1958P.m7660g(interfaceC1956O)) {
            zzip zzipVar = this.zzc;
            zzpp zzppVarZzh = zzpp.zzh();
            byte[] bArrZzd = zzytVar.zzd();
            String strZzi = zzppVarZzh.zzi(bArrZzd, 0, bArrZzd.length);
            zzpp zzppVarZzh2 = zzpp.zzh();
            byte[] bArrZzd2 = zzwwVarZza.zzd();
            zzipVar.zzb.zzd().zzb(strZzd, (String[]) Arrays.copyOf(new String[]{strZzi, zzppVarZzh2.zzi(bArrZzd2, 0, bArrZzd2.length)}, 2));
        }
        return Unit.f30640a;
    }
}
