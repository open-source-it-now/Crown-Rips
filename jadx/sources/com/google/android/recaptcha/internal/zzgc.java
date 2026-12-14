package com.google.android.recaptcha.internal;

import com.google.android.recaptcha.RecaptchaAction;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzgc extends AbstractC8004m implements Function2 {
    Object zza;
    double zzb;
    int zzc;
    final /* synthetic */ zzge zzd;
    final /* synthetic */ long zze;
    final /* synthetic */ String zzf;
    final /* synthetic */ RecaptchaAction zzg;
    private /* synthetic */ Object zzh;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzgc(zzge zzgeVar, long j10, String str, RecaptchaAction recaptchaAction, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzd = zzgeVar;
        this.zze = j10;
        this.zzf = str;
        this.zzg = recaptchaAction;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzgc zzgcVar = new zzgc(this.zzd, this.zze, this.zzf, this.zzg, interfaceC8486c);
        zzgcVar.zzh = obj;
        return zzgcVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzgc) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:38:0x00cc  */
    /* JADX WARN: Code duplicated, block: B:41:0x00e2  */
    /* JADX WARN: Code duplicated, block: B:44:0x00f1 A[Catch: Exception -> 0x012a, zzcg -> 0x013d, PHI: r2 r5
  0x00f1: PHI (r2v14 java.lang.Object) = (r2v13 java.lang.Object), (r2v27 java.lang.Object) binds: [B:43:0x00ef, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE]
  0x00f1: PHI (r5v5 com.google.android.recaptcha.internal.zzhk) = (r5v4 com.google.android.recaptcha.internal.zzhk), (r5v9 com.google.android.recaptcha.internal.zzhk) binds: [B:43:0x00ef, B:17:0x003b] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x013d, Exception -> 0x012a, blocks: (B:10:0x001e, B:49:0x0115, B:13:0x002b, B:46:0x0105, B:16:0x0038, B:44:0x00f1, B:19:0x0048, B:42:0x00e3, B:22:0x0056, B:36:0x00bc, B:39:0x00cd, B:25:0x0067, B:33:0x00ab, B:28:0x0075, B:30:0x0085, B:52:0x011b, B:53:0x0129), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:46:0x0105 A[Catch: Exception -> 0x012a, zzcg -> 0x013d, PHI: r2 r3 r5
  0x0105: PHI (r2v16 com.google.android.recaptcha.internal.zzyg) = (r2v15 com.google.android.recaptcha.internal.zzyg), (r2v30 com.google.android.recaptcha.internal.zzyg) binds: [B:45:0x0103, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r3v4 java.lang.Object) = (r3v3 java.lang.Object), (r3v8 java.lang.Object) binds: [B:45:0x0103, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE]
  0x0105: PHI (r5v6 com.google.android.recaptcha.internal.zzhk) = (r5v5 com.google.android.recaptcha.internal.zzhk), (r5v10 com.google.android.recaptcha.internal.zzhk) binds: [B:45:0x0103, B:14:0x002e] A[DONT_GENERATE, DONT_INLINE], TryCatch #2 {zzcg -> 0x013d, Exception -> 0x012a, blocks: (B:10:0x001e, B:49:0x0115, B:13:0x002b, B:46:0x0105, B:16:0x0038, B:44:0x00f1, B:19:0x0048, B:42:0x00e3, B:22:0x0056, B:36:0x00bc, B:39:0x00cd, B:25:0x0067, B:33:0x00ab, B:28:0x0075, B:30:0x0085, B:52:0x011b, B:53:0x0129), top: B:59:0x000e }] */
    /* JADX WARN: Code duplicated, block: B:48:0x0114  */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) throws zzcg {
        zzhk zzhkVar;
        Object objZzl;
        double d10;
        zzhk zzhkVar2;
        Object objZza;
        double d11;
        zzxn zzxnVar;
        Object objZzm;
        zzhk zzhkVar3;
        Object objZza2;
        zzyg zzygVar;
        Object objZzo;
        zzyg zzygVar2;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zzc;
        try {
            if (i10 == 0) {
                AbstractC8209n.m35242b(obj);
                zzhkVar = (zzhk) this.zzh;
                zzge zzgeVar = this.zzd;
                if (!Intrinsics.m34617b(zzgeVar.zzb, zzdv.zzb)) {
                    throw new zzcg(zzce.zzb, zzcd.zzas, null, null, 12, null);
                }
                double d12 = this.zze;
                zzfp zzfpVar = zzgeVar.zza;
                String str = this.zzf;
                double d13 = 0.45d * d12;
                this.zzh = zzhkVar;
                this.zza = zzhkVar;
                double d14 = d12 * 0.55d;
                this.zzb = d14;
                this.zzc = 1;
                objZzl = zzfpVar.zzl(str, (long) d13, this);
                if (objZzl != objE) {
                    d10 = d14;
                    zzhkVar2 = zzhkVar;
                }
                return objE;
            }
            if (i10 == 1) {
                d10 = this.zzb;
                zzhkVar = (zzhk) this.zza;
                zzhk zzhkVar4 = (zzhk) this.zzh;
                AbstractC8209n.m35242b(obj);
                zzhkVar2 = zzhkVar4;
                objZzl = obj;
            } else {
                if (i10 == 2) {
                    d11 = this.zzb;
                    zzhk zzhkVar5 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzhkVar2 = zzhkVar5;
                    objZza = obj;
                    zzxx zzxxVar = (zzxx) objZza;
                    zzge zzgeVar2 = this.zzd;
                    zzfp zzfpVar2 = zzgeVar2.zza;
                    RecaptchaAction recaptchaAction = this.zzg;
                    zzxnVar = zzgeVar2.zzc;
                    if (zzxnVar == null) {
                        zzxnVar = null;
                    }
                    zzye zzyeVarZzk = zzfpVar2.zzk(recaptchaAction, zzxxVar, zzxnVar);
                    this.zzh = zzhkVar2;
                    this.zza = zzhkVar2;
                    this.zzc = 3;
                    objZzm = zzgeVar2.zza.zzm(zzyeVarZzk, (long) d11, this);
                    if (objZzm != objE) {
                        zzhkVar3 = zzhkVar2;
                        this.zzh = zzhkVar3;
                        this.zza = null;
                        this.zzc = 4;
                        objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                        if (objZza2 != objE) {
                            zzygVar = (zzyg) objZza2;
                            zzfp zzfpVar3 = this.zzd.zza;
                            this.zzh = zzygVar;
                            this.zza = zzhkVar3;
                            this.zzc = 5;
                            objZzo = zzfpVar3.zzo(zzygVar, this);
                            if (objZzo != objE) {
                                this.zzh = zzygVar;
                                this.zza = null;
                                this.zzc = 6;
                                if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != objE) {
                                    zzygVar2 = zzygVar;
                                }
                            }
                        }
                    }
                    return objE;
                }
                if (i10 == 3) {
                    zzhk zzhkVar6 = (zzhk) this.zza;
                    zzhkVar3 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzhkVar2 = zzhkVar6;
                    objZzm = obj;
                    this.zzh = zzhkVar3;
                    this.zza = null;
                    this.zzc = 4;
                    objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                    if (objZza2 != objE) {
                        zzygVar = (zzyg) objZza2;
                        zzfp zzfpVar4 = this.zzd.zza;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar3;
                        this.zzc = 5;
                        objZzo = zzfpVar4.zzo(zzygVar, this);
                        if (objZzo != objE) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 6;
                            if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != objE) {
                                zzygVar2 = zzygVar;
                            }
                        }
                    }
                    return objE;
                }
                if (i10 == 4) {
                    zzhk zzhkVar7 = (zzhk) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzhkVar3 = zzhkVar7;
                    objZza2 = obj;
                    zzygVar = (zzyg) objZza2;
                    zzfp zzfpVar5 = this.zzd.zza;
                    this.zzh = zzygVar;
                    this.zza = zzhkVar3;
                    this.zzc = 5;
                    objZzo = zzfpVar5.zzo(zzygVar, this);
                    if (objZzo != objE) {
                        this.zzh = zzygVar;
                        this.zza = null;
                        this.zzc = 6;
                        if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != objE) {
                            zzygVar2 = zzygVar;
                        }
                    }
                    return objE;
                }
                if (i10 == 5) {
                    zzhk zzhkVar8 = (zzhk) this.zza;
                    zzyg zzygVar3 = (zzyg) this.zzh;
                    AbstractC8209n.m35242b(obj);
                    zzhkVar3 = zzhkVar8;
                    zzygVar = zzygVar3;
                    objZzo = obj;
                    this.zzh = zzygVar;
                    this.zza = null;
                    this.zzc = 6;
                    if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != objE) {
                        zzygVar2 = zzygVar;
                    }
                    return objE;
                }
                zzygVar2 = (zzyg) this.zzh;
                AbstractC8209n.m35242b(obj);
            }
            return zzygVar2.zzj();
            this.zzh = zzhkVar2;
            this.zza = null;
            this.zzb = d10;
            this.zzc = 2;
            objZza = ((zzhf) objZzl).zza(zzhkVar, this);
            if (objZza != objE) {
                d11 = d10;
                zzxx zzxxVar2 = (zzxx) objZza;
                zzge zzgeVar3 = this.zzd;
                zzfp zzfpVar6 = zzgeVar3.zza;
                RecaptchaAction recaptchaAction2 = this.zzg;
                zzxnVar = zzgeVar3.zzc;
                if (zzxnVar == null) {
                    zzxnVar = null;
                }
                zzye zzyeVarZzk2 = zzfpVar6.zzk(recaptchaAction2, zzxxVar2, zzxnVar);
                this.zzh = zzhkVar2;
                this.zza = zzhkVar2;
                this.zzc = 3;
                objZzm = zzgeVar3.zza.zzm(zzyeVarZzk2, (long) d11, this);
                if (objZzm != objE) {
                    zzhkVar3 = zzhkVar2;
                    this.zzh = zzhkVar3;
                    this.zza = null;
                    this.zzc = 4;
                    objZza2 = ((zzhf) objZzm).zza(zzhkVar2, this);
                    if (objZza2 != objE) {
                        zzygVar = (zzyg) objZza2;
                        zzfp zzfpVar7 = this.zzd.zza;
                        this.zzh = zzygVar;
                        this.zza = zzhkVar3;
                        this.zzc = 5;
                        objZzo = zzfpVar7.zzo(zzygVar, this);
                        if (objZzo != objE) {
                            this.zzh = zzygVar;
                            this.zza = null;
                            this.zzc = 6;
                            if (zzhj.zzb(zzhkVar3, (zzhf) objZzo, this) != objE) {
                                zzygVar2 = zzygVar;
                                return zzygVar2.zzj();
                            }
                        }
                    }
                }
            }
            return objE;
        } catch (zzcg e10) {
            throw e10;
        } catch (Exception e11) {
            throw new zzcg(zzce.zzb, zzcd.zzaC, e11.getMessage(), null, 8, null);
        }
    }
}
