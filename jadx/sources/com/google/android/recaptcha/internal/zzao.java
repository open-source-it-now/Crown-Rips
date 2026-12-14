package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzao extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzar zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzao(zzar zzarVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzarVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzao zzaoVar = new zzao(this.zzb, this.zzc, interfaceC8486c);
        zzaoVar.zzd = obj;
        return zzaoVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzao) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:12:0x003b, code lost:
    
        if (r8 != r0) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0049, code lost:
    
        if (r8 == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004b, code lost:
    
        return r0;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhk zzhkVar = (zzhk) this.zzd;
                zzar zzarVar = this.zzb;
                int iZza = zzarVar.zza();
                zzan zzanVar = new zzan(zzarVar, this.zzc, null);
                this.zza = 1;
                obj = new zzhf(37, zzanVar, AbstractC7993b.m34581c(iZza)).zza(zzhkVar, this);
            } else {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                    return (zzat) obj;
                }
                AbstractC8209n.m35242b(obj);
            }
            return (zzat) obj;
        } catch (Exception e10) {
            zzar zzarVar2 = this.zzb;
            this.zza = 2;
            obj = zzarVar2.zzg(e10, this);
        }
    }
}
