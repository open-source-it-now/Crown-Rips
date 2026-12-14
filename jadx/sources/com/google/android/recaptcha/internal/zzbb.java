package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzbb extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzbo zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzbb(zzbo zzboVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzboVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzbb zzbbVar = new zzbb(this.zzb, this.zzc, interfaceC8486c);
        zzbbVar.zzd = obj;
        return zzbbVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzbb) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:23:0x0058  */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0039, code lost:
    
        if (r7 != r0) goto L16;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0063, code lost:
    
        if (r7 == r0) goto L28;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v6 */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzhk zzhkVar;
        Object objE = AbstractC8638b.m37196e();
        Object obj2 = this.zza;
        try {
            if (obj2 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhk zzhkVar2 = (zzhk) this.zzd;
                zzbo zzboVar = this.zzb;
                String str = this.zzc;
                this.zzd = zzhkVar2;
                this.zza = 1;
                obj = zzboVar.zzm(str, this);
                obj2 = zzhkVar2;
            } else {
                if (obj2 != 1) {
                    if (obj2 == 2) {
                        zzhk zzhkVar3 = (zzhk) this.zzd;
                        AbstractC8209n.m35242b(obj);
                        zzhkVar = zzhkVar3;
                        this.zzd = null;
                        this.zza = 3;
                        if (((zzhg) obj).zza(zzhkVar, this) != objE) {
                            zzbo zzboVar2 = this.zzb;
                            String str2 = this.zzc;
                            this.zza = 4;
                            obj = zzboVar2.zzm(str2, this);
                        }
                        return objE;
                    }
                    AbstractC8209n.m35242b(obj);
                    if (obj2 == 3) {
                        zzbo zzboVar3 = this.zzb;
                        String str3 = this.zzc;
                        this.zza = 4;
                        obj = zzboVar3.zzm(str3, this);
                    }
                    return (String) obj;
                }
                zzhk zzhkVar4 = (zzhk) this.zzd;
                AbstractC8209n.m35242b(obj);
                obj2 = zzhkVar4;
            }
            return (String) obj;
        } catch (Exception unused) {
            zzbo zzboVar4 = this.zzb;
            this.zzd = obj2;
            this.zza = 2;
            obj = zzboVar4.zze(this);
            zzhkVar = obj2;
            if (obj != objE) {
                this.zzd = null;
                this.zza = 3;
                if (((zzhg) obj).zza(zzhkVar, this) != objE) {
                    zzbo zzboVar5 = this.zzb;
                    String str4 = this.zzc;
                    this.zza = 4;
                    obj = zzboVar5.zzm(str4, this);
                }
            }
        }
    }
}
