package com.google.android.recaptcha.internal;

import com.google.android.gms.recaptchabase.InitRequest;
import com.google.android.gms.recaptchabase.RecaptchaBase;
import com.google.android.gms.recaptchabase.RecaptchaBaseClient;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzs extends AbstractC8004m implements Function2 {
    final /* synthetic */ zzu zza;
    final /* synthetic */ zzxn zzb;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzs(zzu zzuVar, zzxn zzxnVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zza = zzuVar;
        this.zzb = zzxnVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzs(this.zza, this.zzb, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzs) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        AbstractC8638b.m37196e();
        AbstractC8209n.m35242b(obj);
        zzu zzuVar = this.zza;
        if (!zzuVar.zza.zzb(zzu.zzl(zzuVar))) {
            C8208m.a aVar = C8208m.f31136b;
            return C8208m.m35232a(C8208m.m35233b(AbstractC8209n.m35241a(new zzcg(zzce.zzb, zzcd.zzar, null, null, 12, null))));
        }
        zzxn zzxnVar = this.zzb;
        if (!zzxnVar.zzR() || zzxnVar.zzg().zzf().zzn()) {
            C8208m.a aVar2 = C8208m.f31136b;
            return C8208m.m35232a(C8208m.m35233b(AbstractC8209n.m35241a(new zzcg(zzce.zzb, zzcd.zzaD, null, null, 12, null))));
        }
        zzuVar.zzb = zzxnVar.zzg().zzf().zzm();
        InitRequest initRequestBuild = new InitRequest.Builder().build();
        RecaptchaBaseClient client = RecaptchaBase.getClient(zzu.zzl(zzuVar));
        Intrinsics.m34619d(initRequestBuild);
        zzuVar.zzc = zzdf.zza(client.init(initRequestBuild));
        C8208m.a aVar3 = C8208m.f31136b;
        return C8208m.m35232a(C8208m.m35233b(Unit.f30640a));
    }
}
