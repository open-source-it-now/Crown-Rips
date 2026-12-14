package com.google.android.recaptcha.internal;

import java.util.List;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzio extends AbstractC8004m implements Function2 {
    Object zza;
    Object zzb;
    int zzc;
    final /* synthetic */ zziz zzd;
    final /* synthetic */ zzip zze;
    final /* synthetic */ String zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzio(zziz zzizVar, zzip zzipVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzizVar;
        this.zze = zzipVar;
        this.zzf = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzio(this.zzd, this.zze, this.zzf, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzio) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x007a, code lost:
    
        if (r1.zzh(r7, r2, r6) == r0) goto L19;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzzq zzzqVar;
        zzmf zzmfVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzc;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzmfVar = (zzmf) this.zzb;
                    zzzqVar = (zzzq) this.zza;
                    AbstractC8209n.m35242b(obj);
                }
                return Unit.f30640a;
            }
            AbstractC8209n.m35242b(obj);
            zziz zzizVar = this.zzd;
            zzizVar.zza = new zzcs();
            zzzq zzzqVarZzi = zzzq.zzi(zzpp.zzh().zzj(this.zzf));
            zzzqVarZzi.zzf();
            zzip zzipVar = this.zze;
            zzzo zzzoVarZza = zzipVar.zzc.zza(zzzqVarZzi);
            zzmf zzmfVarZzb = zzmf.zzb();
            List listZzi = zzzoVarZza.zzi();
            this.zza = zzzqVarZzi;
            this.zzb = zzmfVarZzb;
            this.zzc = 1;
            if (zzipVar.zzg(listZzi, zzizVar, this) != objE) {
                zzzqVar = zzzqVarZzi;
                zzmfVar = zzmfVarZzb;
            }
            return objE;
            zzmfVar.zzf();
            AbstractC7993b.m34582d(zzmfVar.zza(TimeUnit.MICROSECONDS));
            zzzqVar.zzf();
        } catch (Exception e10) {
            zzip zzipVar2 = this.zze;
            zziz zzizVar2 = this.zzd;
            this.zza = null;
            this.zzb = null;
            this.zzc = 2;
        }
        return Unit.f30640a;
    }
}
