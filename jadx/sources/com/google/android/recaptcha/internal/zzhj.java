package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhj {
    public static final Object zza(zzhh zzhhVar, Function2 function2, InterfaceC8486c interfaceC8486c) {
        return function2.invoke(new zzhk(zzhhVar), interfaceC8486c);
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object zzb(zzhk zzhkVar, zzhf zzhfVar, InterfaceC8486c interfaceC8486c) {
        zzhi zzhiVar;
        if (interfaceC8486c instanceof zzhi) {
            zzhiVar = (zzhi) interfaceC8486c;
            int i10 = zzhiVar.zzb;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzhiVar.zzb = i10 - Integer.MIN_VALUE;
            } else {
                zzhiVar = new zzhi(interfaceC8486c);
            }
        } else {
            zzhiVar = new zzhi(interfaceC8486c);
        }
        Object obj = zzhiVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzhiVar.zzb;
        try {
            if (i11 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhiVar.zzb = 1;
                if (zzhfVar.zza(zzhkVar, zzhiVar) == objE) {
                    return objE;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        } catch (Exception unused) {
            return Unit.f30640a;
        }
    }

    public static final Object zzc(zzgr zzgrVar, zzhg zzhgVar, InterfaceC8486c interfaceC8486c) {
        Object objZza = zzhgVar.zza(zzgrVar.zza(), interfaceC8486c);
        return objZza == AbstractC8638b.m37196e() ? objZza : Unit.f30640a;
    }

    public static final Object zzd(int i10, int i11, Function2 function2, InterfaceC8486c interfaceC8486c) {
        return new zzhf(i10, function2, AbstractC7993b.m34581c(i11));
    }

    public static final Object zze(zzhk zzhkVar, int i10, Function2 function2, InterfaceC8486c interfaceC8486c) {
        return new zzhf(i10, function2, null).zza(zzhkVar, interfaceC8486c);
    }
}
