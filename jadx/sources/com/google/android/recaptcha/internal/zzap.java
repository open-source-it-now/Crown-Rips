package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzap extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ zzxp zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzap(zzar zzarVar, zzxp zzxpVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzarVar;
        this.zzc = zzxpVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzap zzapVar = new zzap(this.zzb, this.zzc, interfaceC8486c);
        zzapVar.zzd = obj;
        return zzapVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzap) create((zzgr) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x003d, code lost:
    
        if (((com.google.android.recaptcha.internal.zzhg) r5).zza(r1.zza(), r4) == r0) goto L14;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzgr zzgrVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        if (i10 != 0) {
            if (i10 != 1) {
                AbstractC8209n.m35242b(obj);
            } else {
                zzgrVar = (zzgr) this.zzd;
                AbstractC8209n.m35242b(obj);
            }
            return Unit.f30640a;
        }
        AbstractC8209n.m35242b(obj);
        zzgrVar = (zzgr) this.zzd;
        zzar zzarVar = this.zzb;
        zzxp zzxpVar = this.zzc;
        this.zzd = zzgrVar;
        this.zza = 1;
        obj = zzarVar.zzf(zzxpVar, this);
        if (obj != objE) {
        }
        return objE;
        this.zzd = null;
        this.zza = 2;
    }
}
