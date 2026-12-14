package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.text.StringsKt;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhv extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzib zzb;
    final /* synthetic */ zzxn zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhv(zzib zzibVar, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzibVar;
        this.zzc = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzhv zzhvVar = new zzhv(this.zzb, this.zzc, interfaceC8486c);
        zzhvVar.zzd = obj;
        return zzhvVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhv) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws Exception {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    zzhkVar = (zzhk) this.zzd;
                    AbstractC8209n.m35242b(obj);
                }
                return StringsKt.m35009E(this.zzc.zzl(), "JAVASCRIPT_TAG", (String) obj, false, 4, null);
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zzd;
            zzib zzibVar = this.zzb;
            zzxn zzxnVar = this.zzc;
            String strZzM = zzxnVar.zzM();
            String strZzN = zzxnVar.zzN();
            this.zzd = zzhkVar;
            this.zza = 1;
            obj = new zzhg(new zzhw(zzibVar, strZzN, strZzM, null));
            if (obj != objE) {
            }
            return objE;
            this.zzd = null;
            this.zza = 2;
            obj = ((zzhg) obj).zza(zzhkVar, this);
            if (obj == objE) {
                return objE;
            }
            return StringsKt.m35009E(this.zzc.zzl(), "JAVASCRIPT_TAG", (String) obj, false, 4, null);
        } catch (Exception e10) {
            if (e10 instanceof zzcg) {
                throw e10;
            }
            throw new zzcg(zzce.zzb, zzcd.zzL, e10.getMessage(), null, 8, null);
        }
    }
}
