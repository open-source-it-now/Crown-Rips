package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzhw extends AbstractC8004m implements Function2 {
    Object zza;
    int zzb;
    final /* synthetic */ zzib zzc;
    final /* synthetic */ String zzd;
    final /* synthetic */ String zze;
    private /* synthetic */ Object zzf;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzhw(zzib zzibVar, String str, String str2, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzc = zzibVar;
        this.zzd = str;
        this.zze = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzhw zzhwVar = new zzhw(this.zzc, this.zzd, this.zze, interfaceC8486c);
        zzhwVar.zzf = obj;
        return zzhwVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzhw) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00bc  */
    /* JADX WARN: Code duplicated, block: B:37:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:40:0x00e8 A[RETURN] */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0089, code lost:
    
        if (r11 != r0) goto L27;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v4, types: [com.google.android.recaptcha.internal.zzhf] */
    /* JADX WARN: Type inference failed for: r1v0, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v2, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v23 */
    /* JADX WARN: Type inference failed for: r1v24 */
    /* JADX WARN: Type inference failed for: r1v25 */
    /* JADX WARN: Type inference failed for: r1v26 */
    /* JADX WARN: Type inference failed for: r1v27 */
    /* JADX WARN: Type inference failed for: r1v28 */
    /* JADX WARN: Type inference failed for: r1v29 */
    /* JADX WARN: Type inference failed for: r1v3, types: [com.google.android.recaptcha.internal.zzhk] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v6, types: [com.google.android.recaptcha.internal.zzhk] */
    /* JADX WARN: Type inference failed for: r4v2 */
    /* JADX WARN: Type inference failed for: r4v3, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r4v8 */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws zzcg {
        ?? r10;
        ?? r11;
        ?? r12;
        String str;
        zzhf zzhfVar;
        String str2;
        ?? r13;
        zzhk zzhkVar;
        zzhk zzhkVar2;
        Object objE = AbstractC8638b.m37196e();
        ?? r14 = this.zzb;
        try {
            if (r14 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhk zzhkVar3 = (zzhk) this.zzf;
                zzib zzibVar = this.zzc;
                String str3 = this.zzd;
                this.zzf = zzhkVar3;
                this.zza = zzhkVar3;
                this.zzb = 1;
                obj = new zzhf(25, new zzhx(zzibVar, str3, null), null);
                if (obj != objE) {
                    zzhkVar = zzhkVar3;
                    zzhkVar2 = zzhkVar3;
                }
                return objE;
            }
            if (r14 == 1) {
                zzhk zzhkVar4 = (zzhk) this.zza;
                zzhk zzhkVar5 = (zzhk) this.zzf;
                try {
                    AbstractC8209n.m35242b(obj);
                    zzhkVar = zzhkVar4;
                    zzhkVar2 = zzhkVar5;
                } catch (Exception unused) {
                    r14 = zzhkVar5;
                    zzib zzibVar2 = this.zzc;
                    zzib.zza(zzibVar2).zzb();
                    String str4 = this.zze;
                    this.zzf = r14;
                    this.zza = r14;
                    this.zzb = 3;
                    obj = new zzhf(23, new zzhu(zzibVar2, str4, null), null);
                    if (obj != objE) {
                        r10 = r14;
                        r11 = r14;
                        this.zzf = r10;
                        this.zza = null;
                        this.zzb = 4;
                        obj = ((zzhf) obj).zza(r11, this);
                        if (obj != objE) {
                            r12 = r10;
                            zzib zzibVar3 = this.zzc;
                            String str5 = this.zzd;
                            str = (String) obj;
                            this.zzf = str;
                            this.zza = r12;
                            this.zzb = 5;
                            zzhfVar = new zzhf(24, new zzhy(zzibVar3, str5, str, null), null);
                            if (zzhfVar != objE) {
                                str2 = str;
                                obj = zzhfVar;
                                r13 = r12;
                                this.zzf = str2;
                                this.zza = null;
                                this.zzb = 6;
                                if (zzhj.zzb(r13, (zzhf) obj, this) != objE) {
                                    return str2;
                                }
                            }
                        }
                    }
                }
            } else {
                if (r14 != 2) {
                    if (r14 == 3) {
                        zzhk zzhkVar6 = (zzhk) this.zza;
                        zzhk zzhkVar7 = (zzhk) this.zzf;
                        AbstractC8209n.m35242b(obj);
                        r11 = zzhkVar6;
                        r10 = zzhkVar7;
                        this.zzf = r10;
                        this.zza = null;
                        this.zzb = 4;
                        obj = ((zzhf) obj).zza(r11, this);
                        if (obj != objE) {
                            r12 = r10;
                            zzib zzibVar4 = this.zzc;
                            String str6 = this.zzd;
                            str = (String) obj;
                            this.zzf = str;
                            this.zza = r12;
                            this.zzb = 5;
                            zzhfVar = new zzhf(24, new zzhy(zzibVar4, str6, str, null), null);
                            if (zzhfVar != objE) {
                                str2 = str;
                                obj = zzhfVar;
                                r13 = r12;
                            }
                        }
                        return objE;
                    }
                    if (r14 == 4) {
                        zzhk zzhkVar8 = (zzhk) this.zzf;
                        AbstractC8209n.m35242b(obj);
                        r12 = zzhkVar8;
                        zzib zzibVar5 = this.zzc;
                        String str7 = this.zzd;
                        str = (String) obj;
                        this.zzf = str;
                        this.zza = r12;
                        this.zzb = 5;
                        zzhfVar = new zzhf(24, new zzhy(zzibVar5, str7, str, null), null);
                        if (zzhfVar != objE) {
                            str2 = str;
                            obj = zzhfVar;
                            r13 = r12;
                        }
                        return objE;
                    }
                    if (r14 != 5) {
                        String str8 = (String) this.zzf;
                        AbstractC8209n.m35242b(obj);
                        return str8;
                    }
                    zzhk zzhkVar9 = (zzhk) this.zza;
                    str2 = (String) this.zzf;
                    AbstractC8209n.m35242b(obj);
                    r13 = zzhkVar9;
                    this.zzf = str2;
                    this.zza = null;
                    this.zzb = 6;
                    if (zzhj.zzb(r13, (zzhf) obj, this) != objE) {
                        return str2;
                    }
                    return objE;
                }
                zzhk zzhkVar10 = (zzhk) this.zzf;
                AbstractC8209n.m35242b(obj);
                r14 = zzhkVar10;
            }
            return (String) obj;
            this.zzf = zzhkVar2;
            this.zza = null;
            this.zzb = 2;
            obj = ((zzhf) obj).zza(zzhkVar, this);
            r14 = zzhkVar2;
        } catch (Exception unused2) {
        }
    }
}
