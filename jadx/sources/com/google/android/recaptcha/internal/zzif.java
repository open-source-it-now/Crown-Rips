package com.google.android.recaptcha.internal;

import kotlin.Lazy;
import p190P9.AbstractC1958P;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzif {
    private final Lazy zza;

    public zzif() {
        int i10 = zzby.zza;
        this.zza = AbstractC8202g.m35228a(zzie.zza);
    }

    public static final /* synthetic */ zzhm zza(zzif zzifVar) {
        return (zzhm) zzifVar.zza.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    static /* synthetic */ Object zzc(zzif zzifVar, zzcy zzcyVar, zzye zzyeVar, InterfaceC8486c interfaceC8486c) {
        zzic zzicVar;
        if (interfaceC8486c instanceof zzic) {
            zzicVar = (zzic) interfaceC8486c;
            int i10 = zzicVar.zzc;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzicVar.zzc = i10 - Integer.MIN_VALUE;
            } else {
                zzicVar = new zzic(zzifVar, interfaceC8486c);
            }
        } else {
            zzicVar = new zzic(zzifVar, interfaceC8486c);
        }
        Object obj = zzicVar.zza;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzicVar.zzc;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            AbstractC8209n.m35242b(obj);
            return obj;
        }
        AbstractC8209n.m35242b(obj);
        zzid zzidVar = new zzid(zzifVar, zzcyVar, zzyeVar, null);
        zzicVar.zzc = 1;
        Object objM7658e = AbstractC1958P.m7658e(zzidVar, zzicVar);
        return objM7658e == objE ? objE : objM7658e;
    }

    public final Object zzb(zzcy zzcyVar, zzye zzyeVar, InterfaceC8486c interfaceC8486c) {
        return zzc(this, zzcyVar, zzyeVar, interfaceC8486c);
    }
}
