package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzll extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzxn zzb;
    final /* synthetic */ zzly zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzll(zzxn zzxnVar, zzly zzlyVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzxnVar;
        this.zzc = zzlyVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzll zzllVar = new zzll(this.zzb, this.zzc, interfaceC8486c);
        zzllVar.zzd = obj;
        return zzllVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzll) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:19:0x0056, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r8).zza(r1, r7) == r0) goto L27;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x0070, code lost:
    
        if (r8.zzc(r1, r7) != r0) goto L24;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object objM35233b;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        if (i10 == 0) {
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zzd;
            zzxn zzxnVar = this.zzb;
            if (zzxnVar.zzV() && zzxnVar.zzT() && zzxnVar.zzS()) {
                zzly zzlyVar = this.zzc;
                zzlyVar.zze = zzxnVar;
                this.zzd = zzhkVar;
                this.zza = 2;
                obj = zzly.zzu(zzlyVar, this);
                if (obj != objE) {
                    this.zzd = null;
                    this.zza = 3;
                }
            } else {
                zzdj zzdjVarZzn = this.zzc.zzn();
                zzmc zzmcVar = zzmc.zzd;
                this.zza = 1;
            }
            return objE;
        }
        if (i10 != 1) {
            if (i10 != 2) {
                AbstractC8209n.m35242b(obj);
            } else {
                zzhkVar = (zzhk) this.zzd;
                AbstractC8209n.m35242b(obj);
                this.zzd = null;
                this.zza = 3;
            }
            C8208m.a aVar = C8208m.f31136b;
            objM35233b = C8208m.m35233b(Unit.f30640a);
        } else {
            AbstractC8209n.m35242b(obj);
            C8208m.a aVar2 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null)));
        }
        return C8208m.m35232a(objM35233b);
    }
}
