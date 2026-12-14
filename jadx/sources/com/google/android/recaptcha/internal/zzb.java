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
final class zzb extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzg zzb;
    final /* synthetic */ String zzc;
    final /* synthetic */ long zzd;
    private /* synthetic */ Object zze;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzb(zzg zzgVar, String str, long j10, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzgVar;
        this.zzc = str;
        this.zzd = j10;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzb zzbVar = new zzb(this.zzb, this.zzc, this.zzd, interfaceC8486c);
        zzbVar.zze = obj;
        return zzbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzb) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x004d, code lost:
    
        if (r12 != r0) goto L18;
     */
    /* JADX WARN: Code restructure failed: missing block: B:21:0x0065, code lost:
    
        if (r12 == r0) goto L22;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objM35233b;
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    zzhkVar = (zzhk) this.zze;
                    AbstractC8209n.m35242b(obj);
                } else {
                    if (i10 != 2) {
                        AbstractC8209n.m35242b(obj);
                        objM35233b = C8208m.m35233b(obj);
                        return C8208m.m35232a(objM35233b);
                    }
                    AbstractC8209n.m35242b(obj);
                }
                objM35233b = C8208m.m35233b((zzxx) obj);
                return C8208m.m35232a(objM35233b);
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zze;
            zzg zzgVar = this.zzb;
            String str = this.zzc;
            long j10 = this.zzd;
            this.zze = zzhkVar;
            this.zza = 1;
            zzhf zzhfVar = new zzhf(zzgVar.zzj(), new zzf(j10, zzgVar, str, null), null);
            if (zzhfVar != objE) {
                obj = zzhfVar;
            }
            return objE;
            this.zze = null;
            this.zza = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
        } catch (Exception unused) {
            C8208m.a aVar = C8208m.f31136b;
            zzg zzgVar2 = this.zzb;
            String str2 = this.zzc;
            this.zze = null;
            this.zza = 3;
            obj = zzgVar2.zza(str2, this);
        }
    }
}
