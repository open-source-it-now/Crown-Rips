package com.google.android.recaptcha.internal;

import com.google.android.gms.recaptchabase.ExecuteRequest;
import com.google.android.gms.recaptchabase.ExecuteResult;
import com.google.android.gms.recaptchabase.RecaptchaBase;
import com.google.android.gms.recaptchabase.RecaptchaBaseClient;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p190P9.InterfaceC1971W;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzr extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzu zzb;
    final /* synthetic */ String zzc;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzr(zzu zzuVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzuVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzr(this.zzb, this.zzc, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzr) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:27:0x006c  */
    /* JADX WARN: Code duplicated, block: B:29:0x0094  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        String payload;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            try {
                if (i10 == 0) {
                    AbstractC8209n.m35242b(obj);
                    InterfaceC1971W interfaceC1971W = this.zzb.zzc;
                    if (interfaceC1971W == null) {
                        interfaceC1971W = null;
                    }
                    this.zza = 1;
                    obj = interfaceC1971W.await(this);
                    if (obj != objE) {
                    }
                    return objE;
                }
                if (i10 != 1) {
                    AbstractC8209n.m35242b(obj);
                } else {
                    AbstractC8209n.m35242b(obj);
                }
                payload = ((ExecuteResult) obj).getPayload();
                if (payload != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String str = this.zzc;
                zzxw zzxwVarZzf = zzxx.zzf();
                zzxwVarZzf.zze(str);
                zzxi zzxiVarZzf = zzxj.zzf();
                zzxiVarZzf.zze(payload);
                zzxwVarZzf.zzf((zzxj) zzxiVarZzf.zzk());
                return C8208m.m35232a(C8208m.m35233b((zzxx) zzxwVarZzf.zzk()));
                ExecuteRequest.Builder builder = new ExecuteRequest.Builder();
                zzu zzuVar = this.zzb;
                String str2 = zzuVar.zzb;
                ExecuteRequest executeRequestBuild = builder.setNonce(str2 != null ? str2 : null).setExecuteId(this.zzc).build();
                RecaptchaBaseClient client = RecaptchaBase.getClient(zzu.zzl(zzuVar));
                Intrinsics.m34619d(executeRequestBuild);
                InterfaceC1971W interfaceC1971WZza = zzdf.zza(client.execute(executeRequestBuild));
                this.zza = 2;
                obj = interfaceC1971WZza.await(this);
                if (obj == objE) {
                    return objE;
                }
                payload = ((ExecuteResult) obj).getPayload();
                if (payload != null) {
                    throw new IllegalStateException("Required value was null.");
                }
                String str3 = this.zzc;
                zzxw zzxwVarZzf2 = zzxx.zzf();
                zzxwVarZzf2.zze(str3);
                zzxi zzxiVarZzf2 = zzxj.zzf();
                zzxiVarZzf2.zze(payload);
                zzxwVarZzf2.zzf((zzxj) zzxiVarZzf2.zzk());
                return C8208m.m35232a(C8208m.m35233b((zzxx) zzxwVarZzf2.zzk()));
            } catch (Exception unused) {
                C8208m.a aVar = C8208m.f31136b;
                return C8208m.m35232a(C8208m.m35233b(AbstractC8209n.m35241a(new zzcg(zzce.zzb, zzcd.zzau, null, null, 12, null))));
            }
        } catch (Exception unused2) {
            C8208m.a aVar2 = C8208m.f31136b;
            return C8208m.m35232a(C8208m.m35233b(AbstractC8209n.m35241a(new zzcg(zzce.zzb, zzcd.zzat, null, null, 12, null))));
        }
    }
}
