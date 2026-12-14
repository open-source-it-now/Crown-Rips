package com.google.android.recaptcha.internal;

import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzhf {
    private final Function2 zza;
    private final Integer zzb;
    private final int zzc;

    public zzhf(int i10, Function2 function2, Integer num) {
        this.zzc = i10;
        this.zza = function2;
        this.zzb = num;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(zzhk zzhkVar, InterfaceC8486c interfaceC8486c) throws zzcg {
        zzhe zzheVar;
        zzcg e10;
        zzgr zzgrVar;
        if (interfaceC8486c instanceof zzhe) {
            zzheVar = (zzhe) interfaceC8486c;
            int i10 = zzheVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzheVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzheVar = new zzhe(this, interfaceC8486c);
            }
        } else {
            zzheVar = new zzhe(this, interfaceC8486c);
        }
        Object objInvoke = zzheVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzheVar.zzc;
        if (i11 == 0) {
            AbstractC8209n.m35242b(objInvoke);
            zzgr zzgrVar2 = new zzgr(zzhkVar, this.zzc, this.zzb);
            try {
                Function2 function2 = this.zza;
                zzheVar.zzd = zzgrVar2;
                zzheVar.zzc = 1;
                objInvoke = function2.invoke(zzgrVar2, zzheVar);
                if (objInvoke == objE) {
                    return objE;
                }
                zzgrVar = zzgrVar2;
            } catch (zzcg e11) {
                e10 = e11;
                zzgrVar = zzgrVar2;
                zzgrVar.zzc(e10);
                throw e10;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            zzgrVar = zzheVar.zzd;
            try {
                AbstractC8209n.m35242b(objInvoke);
            } catch (zzcg e12) {
                e10 = e12;
                zzgrVar.zzc(e10);
                throw e10;
            }
        }
        zzgrVar.zzb();
        return objInvoke;
    }
}
