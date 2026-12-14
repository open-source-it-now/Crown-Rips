package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzfq extends AbstractC8004m implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzgb zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ RecaptchaAction zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzfq(zzgb zzgbVar, long j10, String str, RecaptchaAction recaptchaAction, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzgbVar;
        this.zze = j10;
        this.zzf = str;
        this.zzg = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzfq zzfqVar = new zzfq(this.zzd, this.zze, this.zzf, this.zzg, interfaceC8486c);
        zzfqVar.zzh = obj;
        return zzfqVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzfq) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0096  */
    /* JADX WARN: Code duplicated, block: B:37:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:40:0x00d4  */
    /* JADX WARN: Code duplicated, block: B:43:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:46:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:49:0x010c  */
    /* JADX WARN: Code duplicated, block: B:52:0x0122 A[Catch: Exception -> 0x0139, zzcg -> 0x014d, PHI: r1 r3 r12
  0x0122: PHI (r1v25 com.google.android.recaptcha.internal.zzhk) = (r1v22 com.google.android.recaptcha.internal.zzhk), (r1v27 com.google.android.recaptcha.internal.zzhk) binds: [B:51:0x0120, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r3v21 java.lang.Object) = (r3v20 java.lang.Object), (r3v25 java.lang.Object) binds: [B:51:0x0120, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE]
  0x0122: PHI (r12v24 com.google.android.recaptcha.internal.zzyg) = (r12v23 com.google.android.recaptcha.internal.zzyg), (r12v25 com.google.android.recaptcha.internal.zzyg) binds: [B:51:0x0120, B:9:0x001e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x014d, Exception -> 0x0139, blocks: (B:5:0x000e, B:55:0x0133, B:8:0x001b, B:52:0x0122, B:11:0x0027, B:50:0x010d, B:14:0x0034, B:47:0x00fd, B:17:0x003f, B:41:0x00d5, B:44:0x00e6, B:20:0x004e, B:38:0x00c3, B:23:0x0057, B:35:0x0097, B:26:0x0063, B:32:0x0087, B:29:0x006f), top: B:64:0x0007 }] */
    /* JADX WARN: Code duplicated, block: B:54:0x0132  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        zzhk zzhkVar2;
        zzhk zzhkVar3;
        double d10;
        zzhk zzhkVar4;
        zzhk zzhkVar5;
        zzxn zzxnVar;
        zzhk zzhkVar6;
        zzhk zzhkVar7;
        zzyg zzygVar;
        Object objZzo;
        zzyg zzygVar2;
        Object objE = AbstractC8638b.m37196e();
        try {
            switch (this.zzc) {
                case 0:
                    AbstractC8209n.m35242b(obj);
                    zzhkVar = (zzhk) this.zzh;
                    zzgb zzgbVar = this.zzd;
                    long j10 = this.zze;
                    this.zzh = zzhkVar;
                    this.zza = zzhkVar;
                    this.zzc = 1;
                    obj = new zzhg(new zzfu(zzgbVar, j10, null));
                    if (obj != objE) {
                        zzhkVar2 = zzhkVar;
                        this.zzh = zzhkVar2;
                        this.zza = null;
                        this.zzc = 2;
                        obj = ((zzhg) obj).zza(zzhkVar, this);
                        if (obj != objE) {
                            zzhkVar3 = zzhkVar2;
                            double dLongValue = ((Number) obj).longValue();
                            zzfp zzfpVar = this.zzd.zza;
                            String str = this.zzf;
                            double d11 = 0.45d * dLongValue;
                            this.zzh = zzhkVar3;
                            this.zza = zzhkVar3;
                            d10 = dLongValue * 0.55d;
                            this.zzb = d10;
                            this.zzc = 3;
                            obj = zzfpVar.zzl(str, (long) d11, this);
                            if (obj != objE) {
                                zzhkVar4 = zzhkVar3;
                                this.zzh = zzhkVar4;
                                this.zza = null;
                                this.zzb = d10;
                                this.zzc = 4;
                                obj = ((zzhf) obj).zza(zzhkVar3, this);
                                if (obj != objE) {
                                    zzhkVar5 = zzhkVar4;
                                    zzxx zzxxVar = (zzxx) obj;
                                    zzgb zzgbVar2 = this.zzd;
                                    zzfp zzfpVar2 = zzgbVar2.zza;
                                    RecaptchaAction recaptchaAction = this.zzg;
                                    zzxnVar = zzgbVar2.zze;
                                    if (zzxnVar == null) {
                                        zzxnVar = null;
                                    }
                                    zzye zzyeVarZzk = zzfpVar2.zzk(recaptchaAction, zzxxVar, zzxnVar);
                                    this.zzh = zzhkVar5;
                                    this.zza = zzhkVar5;
                                    this.zzc = 5;
                                    obj = zzgbVar2.zza.zzm(zzyeVarZzk, (long) d10, this);
                                    if (obj != objE) {
                                        zzhkVar6 = zzhkVar5;
                                        this.zzh = zzhkVar6;
                                        this.zza = null;
                                        this.zzc = 6;
                                        obj = ((zzhf) obj).zza(zzhkVar5, this);
                                        if (obj != objE) {
                                            zzhkVar7 = zzhkVar6;
                                            zzygVar = (zzyg) obj;
                                            zzfp zzfpVar3 = this.zzd.zza;
                                            this.zzh = zzygVar;
                                            this.zza = zzhkVar7;
                                            this.zzc = 7;
                                            objZzo = zzfpVar3.zzo(zzygVar, this);
                                            if (objZzo != objE) {
                                                this.zzh = zzygVar;
                                                this.zza = null;
                                                this.zzc = 8;
                                                if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                                    zzygVar2 = zzygVar;
                                                    return zzygVar2.zzj();
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return objE;
                case 1:
                    zzhkVar = (zzhk) this.zza;
                    zzhkVar2 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    this.zzh = zzhkVar2;
                    this.zza = null;
                    this.zzc = 2;
                    obj = ((zzhg) obj).zza(zzhkVar, this);
                    if (obj != objE) {
                        zzhkVar3 = zzhkVar2;
                        double dLongValue2 = ((Number) obj).longValue();
                        zzfp zzfpVar4 = this.zzd.zza;
                        String str2 = this.zzf;
                        double d12 = 0.45d * dLongValue2;
                        this.zzh = zzhkVar3;
                        this.zza = zzhkVar3;
                        d10 = dLongValue2 * 0.55d;
                        this.zzb = d10;
                        this.zzc = 3;
                        obj = zzfpVar4.zzl(str2, (long) d12, this);
                        if (obj != objE) {
                            zzhkVar4 = zzhkVar3;
                            this.zzh = zzhkVar4;
                            this.zza = null;
                            this.zzb = d10;
                            this.zzc = 4;
                            obj = ((zzhf) obj).zza(zzhkVar3, this);
                            if (obj != objE) {
                                zzhkVar5 = zzhkVar4;
                                zzxx zzxxVar2 = (zzxx) obj;
                                zzgb zzgbVar3 = this.zzd;
                                zzfp zzfpVar5 = zzgbVar3.zza;
                                RecaptchaAction recaptchaAction2 = this.zzg;
                                zzxnVar = zzgbVar3.zze;
                                if (zzxnVar == null) {
                                    zzxnVar = null;
                                }
                                zzye zzyeVarZzk2 = zzfpVar5.zzk(recaptchaAction2, zzxxVar2, zzxnVar);
                                this.zzh = zzhkVar5;
                                this.zza = zzhkVar5;
                                this.zzc = 5;
                                obj = zzgbVar3.zza.zzm(zzyeVarZzk2, (long) d10, this);
                                if (obj != objE) {
                                    zzhkVar6 = zzhkVar5;
                                    this.zzh = zzhkVar6;
                                    this.zza = null;
                                    this.zzc = 6;
                                    obj = ((zzhf) obj).zza(zzhkVar5, this);
                                    if (obj != objE) {
                                        zzhkVar7 = zzhkVar6;
                                        zzygVar = (zzyg) obj;
                                        zzfp zzfpVar6 = this.zzd.zza;
                                        this.zzh = zzygVar;
                                        this.zza = zzhkVar7;
                                        this.zzc = 7;
                                        objZzo = zzfpVar6.zzo(zzygVar, this);
                                        if (objZzo != objE) {
                                            this.zzh = zzygVar;
                                            this.zza = null;
                                            this.zzc = 8;
                                            if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                                zzygVar2 = zzygVar;
                                                return zzygVar2.zzj();
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return objE;
                case 2:
                    zzhkVar3 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    double dLongValue3 = ((Number) obj).longValue();
                    zzfp zzfpVar7 = this.zzd.zza;
                    String str3 = this.zzf;
                    double d13 = 0.45d * dLongValue3;
                    this.zzh = zzhkVar3;
                    this.zza = zzhkVar3;
                    d10 = dLongValue3 * 0.55d;
                    this.zzb = d10;
                    this.zzc = 3;
                    obj = zzfpVar7.zzl(str3, (long) d13, this);
                    if (obj != objE) {
                        zzhkVar4 = zzhkVar3;
                        this.zzh = zzhkVar4;
                        this.zza = null;
                        this.zzb = d10;
                        this.zzc = 4;
                        obj = ((zzhf) obj).zza(zzhkVar3, this);
                        if (obj != objE) {
                            zzhkVar5 = zzhkVar4;
                            zzxx zzxxVar3 = (zzxx) obj;
                            zzgb zzgbVar4 = this.zzd;
                            zzfp zzfpVar8 = zzgbVar4.zza;
                            RecaptchaAction recaptchaAction3 = this.zzg;
                            zzxnVar = zzgbVar4.zze;
                            if (zzxnVar == null) {
                                zzxnVar = null;
                            }
                            zzye zzyeVarZzk3 = zzfpVar8.zzk(recaptchaAction3, zzxxVar3, zzxnVar);
                            this.zzh = zzhkVar5;
                            this.zza = zzhkVar5;
                            this.zzc = 5;
                            obj = zzgbVar4.zza.zzm(zzyeVarZzk3, (long) d10, this);
                            if (obj != objE) {
                                zzhkVar6 = zzhkVar5;
                                this.zzh = zzhkVar6;
                                this.zza = null;
                                this.zzc = 6;
                                obj = ((zzhf) obj).zza(zzhkVar5, this);
                                if (obj != objE) {
                                    zzhkVar7 = zzhkVar6;
                                    zzygVar = (zzyg) obj;
                                    zzfp zzfpVar9 = this.zzd.zza;
                                    this.zzh = zzygVar;
                                    this.zza = zzhkVar7;
                                    this.zzc = 7;
                                    objZzo = zzfpVar9.zzo(zzygVar, this);
                                    if (objZzo != objE) {
                                        this.zzh = zzygVar;
                                        this.zza = null;
                                        this.zzc = 8;
                                        if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                            zzygVar2 = zzygVar;
                                            return zzygVar2.zzj();
                                        }
                                    }
                                }
                            }
                        }
                    }
                    return objE;
                case 3:
                    d10 = this.zzb;
                    zzhkVar3 = (zzhk) this.zza;
                    zzhkVar4 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    this.zzh = zzhkVar4;
                    this.zza = null;
                    this.zzb = d10;
                    this.zzc = 4;
                    obj = ((zzhf) obj).zza(zzhkVar3, this);
                    if (obj != objE) {
                        zzhkVar5 = zzhkVar4;
                        zzxx zzxxVar4 = (zzxx) obj;
                        zzgb zzgbVar5 = this.zzd;
                        zzfp zzfpVar10 = zzgbVar5.zza;
                        RecaptchaAction recaptchaAction4 = this.zzg;
                        zzxnVar = zzgbVar5.zze;
                        if (zzxnVar == null) {
                            zzxnVar = null;
                        }
                        zzye zzyeVarZzk4 = zzfpVar10.zzk(recaptchaAction4, zzxxVar4, zzxnVar);
                        this.zzh = zzhkVar5;
                        this.zza = zzhkVar5;
                        this.zzc = 5;
                        obj = zzgbVar5.zza.zzm(zzyeVarZzk4, (long) d10, this);
                        if (obj != objE) {
                            zzhkVar6 = zzhkVar5;
                            this.zzh = zzhkVar6;
                            this.zza = null;
                            this.zzc = 6;
                            obj = ((zzhf) obj).zza(zzhkVar5, this);
                            if (obj != objE) {
                                zzhkVar7 = zzhkVar6;
                                zzygVar = (zzyg) obj;
                                zzfp zzfpVar11 = this.zzd.zza;
                                this.zzh = zzygVar;
                                this.zza = zzhkVar7;
                                this.zzc = 7;
                                objZzo = zzfpVar11.zzo(zzygVar, this);
                                if (objZzo != objE) {
                                    this.zzh = zzygVar;
                                    this.zza = null;
                                    this.zzc = 8;
                                    if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                        zzygVar2 = zzygVar;
                                        return zzygVar2.zzj();
                                    }
                                }
                            }
                        }
                    }
                    return objE;
                case 4:
                    d10 = this.zzb;
                    zzhkVar5 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzxx zzxxVar5 = (zzxx) obj;
                    zzgb zzgbVar6 = this.zzd;
                    zzfp zzfpVar12 = zzgbVar6.zza;
                    RecaptchaAction recaptchaAction5 = this.zzg;
                    zzxnVar = zzgbVar6.zze;
                    if (zzxnVar == null) {
                        zzxnVar = null;
                    }
                    zzye zzyeVarZzk5 = zzfpVar12.zzk(recaptchaAction5, zzxxVar5, zzxnVar);
                    this.zzh = zzhkVar5;
                    this.zza = zzhkVar5;
                    this.zzc = 5;
                    obj = zzgbVar6.zza.zzm(zzyeVarZzk5, (long) d10, this);
                    if (obj != objE) {
                        zzhkVar6 = zzhkVar5;
                        this.zzh = zzhkVar6;
                        this.zza = null;
                        this.zzc = 6;
                        obj = ((zzhf) obj).zza(zzhkVar5, this);
                        if (obj != objE) {
                            zzhkVar7 = zzhkVar6;
                            zzygVar = (zzyg) obj;
                            zzfp zzfpVar13 = this.zzd.zza;
                            this.zzh = zzygVar;
                            this.zza = zzhkVar7;
                            this.zzc = 7;
                            objZzo = zzfpVar13.zzo(zzygVar, this);
                            if (objZzo != objE) {
                                this.zzh = zzygVar;
                                this.zza = null;
                                this.zzc = 8;
                                if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                    zzygVar2 = zzygVar;
                                    return zzygVar2.zzj();
                                }
                            }
                        }
                    }
                    return objE;
                case 5:
                    zzhkVar5 = (zzhk) this.zza;
                    zzhkVar6 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    this.zzh = zzhkVar6;
                    this.zza = null;
                    this.zzc = 6;
                    obj = ((zzhf) obj).zza(zzhkVar5, this);
                    if (obj != objE) {
                        zzhkVar7 = zzhkVar6;
                        zzygVar = (zzyg) obj;
                        zzfp zzfpVar14 = this.zzd.zza;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar7;
                        this.zzc = 7;
                        objZzo = zzfpVar14.zzo(zzygVar, this);
                        if (objZzo != objE) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 8;
                            if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                                zzygVar2 = zzygVar;
                                return zzygVar2.zzj();
                            }
                        }
                    }
                    return objE;
                case 6:
                    zzhkVar7 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzygVar = (zzyg) obj;
                    zzfp zzfpVar15 = this.zzd.zza;
                    this.zzh = zzygVar;
                    this.zza = zzhkVar7;
                    this.zzc = 7;
                    objZzo = zzfpVar15.zzo(zzygVar, this);
                    if (objZzo != objE) {
                        this.zzh = zzygVar;
                        this.zza = null;
                        this.zzc = 8;
                        if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                            zzygVar2 = zzygVar;
                            return zzygVar2.zzj();
                        }
                    }
                    return objE;
                case 7:
                    zzhkVar7 = (zzhk) this.zza;
                    zzyg zzygVar3 = (zzyg) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    objZzo = obj;
                    zzygVar = zzygVar3;
                    this.zzh = zzygVar;
                    this.zza = null;
                    this.zzc = 8;
                    if (zzhj.zzb(zzhkVar7, (zzhf) objZzo, this) != objE) {
                        zzygVar2 = zzygVar;
                        return zzygVar2.zzj();
                    }
                    return objE;
                default:
                    zzygVar2 = (zzyg) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    return zzygVar2.zzj();
            }
        } catch (zzcg e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzcg(zzce.zzb, zzcd.zzaB, e11.getMessage(), null, 8, null);
        }
    }
}
