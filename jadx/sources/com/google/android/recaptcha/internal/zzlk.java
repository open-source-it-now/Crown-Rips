package com.google.android.recaptcha.internal;

import java.util.Map;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.AbstractC2007k;
import p190P9.AbstractC2037z;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlk extends AbstractC8004m implements Function2 {
    int zza;
    final /* synthetic */ zzly zzb;
    final /* synthetic */ String zzc;
    private /* synthetic */ Object zzd;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlk(zzly zzlyVar, String str, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzb = zzlyVar;
        this.zzc = str;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        zzlk zzlkVar = new zzlk(this.zzb, this.zzc, interfaceC8486c);
        zzlkVar.zzd = obj;
        return zzlkVar;
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlk) create((zzhk) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:36:0x0115  */
    /* JADX WARN: Code duplicated, block: B:49:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:51:? A[RETURN, SYNTHETIC] */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final Object invokeSuspend(Object obj) {
        Object objM35233b;
        zzhk zzhkVar;
        Object objZza;
        Object objZza2;
        Object objZzu;
        InterfaceC2033x interfaceC2033xZzz;
        Object objAwait;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zza;
        try {
            if (i10 != 0) {
                if (i10 == 1) {
                    zzhkVar = (zzhk) this.zzd;
                    AbstractC8209n.m35242b(obj);
                    objZza = obj;
                } else if (i10 == 2) {
                    zzhkVar = (zzhk) this.zzd;
                    AbstractC8209n.m35242b(obj);
                    objZza2 = obj;
                    if (!((Boolean) objZza2).booleanValue()) {
                        zzly zzlyVar = this.zzb;
                        this.zzd = zzhkVar;
                        this.zza = 3;
                        objZzu = zzly.zzu(zzlyVar, this);
                        if (objZzu == objE) {
                            return objE;
                        }
                        this.zzd = null;
                        this.zza = 4;
                        if (((zzhg) objZzu).zza(zzhkVar, this) == objE) {
                            return objE;
                        }
                    }
                    interfaceC2033xZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (interfaceC2033xZzz.await(this) == objE) {
                        return objE;
                    }
                    InterfaceC2033x interfaceC2033xM7851b = AbstractC2037z.m7851b(null, 1, null);
                    zzly zzlyVar2 = this.zzb;
                    Map map = zzlyVar2.zzd;
                    String str = this.zzc;
                    map.put(str, interfaceC2033xM7851b);
                    zzze zzzeVarZzf = zzzf.zzf();
                    zzzeVarZzf.zze(str);
                    byte[] bArrZzd = ((zzzf) zzzeVarZzf.zzk()).zzd();
                    AbstractC2007k.m7755d(zzlyVar2.zzD().zzb(), null, null, new zzlj(zzlyVar2, zzpp.zzh().zzi(bArrZzd, 0, bArrZzd.length), null), 3, null);
                    this.zza = 6;
                    objAwait = interfaceC2033xM7851b.await(this);
                    if (objAwait == objE) {
                        return objE;
                    }
                } else if (i10 == 3) {
                    zzhkVar = (zzhk) this.zzd;
                    AbstractC8209n.m35242b(obj);
                    objZzu = obj;
                    this.zzd = null;
                    this.zza = 4;
                    if (((zzhg) objZzu).zza(zzhkVar, this) == objE) {
                        return objE;
                    }
                    interfaceC2033xZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (interfaceC2033xZzz.await(this) == objE) {
                        return objE;
                    }
                    InterfaceC2033x interfaceC2033xM7851b2 = AbstractC2037z.m7851b(null, 1, null);
                    zzly zzlyVar3 = this.zzb;
                    Map map2 = zzlyVar3.zzd;
                    String str2 = this.zzc;
                    map2.put(str2, interfaceC2033xM7851b2);
                    zzze zzzeVarZzf2 = zzzf.zzf();
                    zzzeVarZzf2.zze(str2);
                    byte[] bArrZzd2 = ((zzzf) zzzeVarZzf2.zzk()).zzd();
                    AbstractC2007k.m7755d(zzlyVar3.zzD().zzb(), null, null, new zzlj(zzlyVar3, zzpp.zzh().zzi(bArrZzd2, 0, bArrZzd2.length), null), 3, null);
                    this.zza = 6;
                    objAwait = interfaceC2033xM7851b2.await(this);
                    if (objAwait == objE) {
                        return objE;
                    }
                } else if (i10 == 4) {
                    AbstractC8209n.m35242b(obj);
                    interfaceC2033xZzz = this.zzb.zzz();
                    this.zzd = null;
                    this.zza = 5;
                    if (interfaceC2033xZzz.await(this) == objE) {
                        return objE;
                    }
                    InterfaceC2033x interfaceC2033xM7851b3 = AbstractC2037z.m7851b(null, 1, null);
                    zzly zzlyVar4 = this.zzb;
                    Map map3 = zzlyVar4.zzd;
                    String str3 = this.zzc;
                    map3.put(str3, interfaceC2033xM7851b3);
                    zzze zzzeVarZzf3 = zzzf.zzf();
                    zzzeVarZzf3.zze(str3);
                    byte[] bArrZzd3 = ((zzzf) zzzeVarZzf3.zzk()).zzd();
                    AbstractC2007k.m7755d(zzlyVar4.zzD().zzb(), null, null, new zzlj(zzlyVar4, zzpp.zzh().zzi(bArrZzd3, 0, bArrZzd3.length), null), 3, null);
                    this.zza = 6;
                    objAwait = interfaceC2033xM7851b3.await(this);
                    if (objAwait == objE) {
                        return objE;
                    }
                } else if (i10 != 5) {
                    AbstractC8209n.m35242b(obj);
                    objAwait = obj;
                } else {
                    AbstractC8209n.m35242b(obj);
                    InterfaceC2033x interfaceC2033xM7851b4 = AbstractC2037z.m7851b(null, 1, null);
                    zzly zzlyVar5 = this.zzb;
                    Map map4 = zzlyVar5.zzd;
                    String str4 = this.zzc;
                    map4.put(str4, interfaceC2033xM7851b4);
                    zzze zzzeVarZzf4 = zzzf.zzf();
                    zzzeVarZzf4.zze(str4);
                    byte[] bArrZzd4 = ((zzzf) zzzeVarZzf4.zzk()).zzd();
                    AbstractC2007k.m7755d(zzlyVar5.zzD().zzb(), null, null, new zzlj(zzlyVar5, zzpp.zzh().zzi(bArrZzd4, 0, bArrZzd4.length), null), 3, null);
                    this.zza = 6;
                    objAwait = interfaceC2033xM7851b4.await(this);
                    if (objAwait == objE) {
                        return objE;
                    }
                }
                zzxx zzxxVar = (zzxx) objAwait;
                zzxw zzxwVarZzf = zzxx.zzf();
                zzxwVarZzf.zze(this.zzc);
                zzya zzyaVarZzf = zzyb.zzf();
                zzyaVarZzf.zze(zzxxVar.zzl());
                zzxwVarZzf.zzr(zzyaVarZzf);
                zzxy zzxyVarZzf = zzxz.zzf();
                zzxyVarZzf.zze(zzxxVar.zzj());
                zzxyVarZzf.zzf(zzxxVar.zzM());
                zzxwVarZzf.zzs(zzxyVarZzf);
                C8208m.a aVar = C8208m.f31136b;
                objM35233b = C8208m.m35233b(zzxwVarZzf.zzk());
                return C8208m.m35232a(objM35233b);
            }
            AbstractC8209n.m35242b(obj);
            zzhkVar = (zzhk) this.zzd;
            zzdj zzdjVarZzn = this.zzb.zzn();
            zzmc zzmcVar = zzmc.zzd;
            this.zzd = zzhkVar;
            this.zza = 1;
            objZza = zzdjVarZzn.zza(zzmcVar, this);
            if (objZza == objE) {
                return objE;
            }
            if (((Boolean) objZza).booleanValue()) {
                zzcg zzcgVar = new zzcg(zzce.zzb, zzcd.zzay, null, null, 12, null);
                C8208m.a aVar2 = C8208m.f31136b;
                return C8208m.m35232a(C8208m.m35233b(AbstractC8209n.m35241a(zzcgVar)));
            }
            zzdj zzdjVarZzn2 = this.zzb.zzn();
            zzmc zzmcVar2 = zzmc.zzc;
            this.zzd = zzhkVar;
            this.zza = 2;
            objZza2 = zzdjVarZzn2.zza(zzmcVar2, this);
            if (objZza2 == objE) {
                return objE;
            }
            if (!((Boolean) objZza2).booleanValue()) {
                zzly zzlyVar6 = this.zzb;
                this.zzd = zzhkVar;
                this.zza = 3;
                objZzu = zzly.zzu(zzlyVar6, this);
                if (objZzu == objE) {
                    return objE;
                }
                this.zzd = null;
                this.zza = 4;
                if (((zzhg) objZzu).zza(zzhkVar, this) == objE) {
                    return objE;
                }
            }
            interfaceC2033xZzz = this.zzb.zzz();
            this.zzd = null;
            this.zza = 5;
            if (interfaceC2033xZzz.await(this) == objE) {
                return objE;
            }
            InterfaceC2033x interfaceC2033xM7851b5 = AbstractC2037z.m7851b(null, 1, null);
            zzly zzlyVar7 = this.zzb;
            Map map5 = zzlyVar7.zzd;
            String str5 = this.zzc;
            map5.put(str5, interfaceC2033xM7851b5);
            zzze zzzeVarZzf5 = zzzf.zzf();
            zzzeVarZzf5.zze(str5);
            byte[] bArrZzd5 = ((zzzf) zzzeVarZzf5.zzk()).zzd();
            AbstractC2007k.m7755d(zzlyVar7.zzD().zzb(), null, null, new zzlj(zzlyVar7, zzpp.zzh().zzi(bArrZzd5, 0, bArrZzd5.length), null), 3, null);
            this.zza = 6;
            objAwait = interfaceC2033xM7851b5.await(this);
            if (objAwait == objE) {
                return objE;
            }
            zzxx zzxxVar2 = (zzxx) objAwait;
            zzxw zzxwVarZzf2 = zzxx.zzf();
            zzxwVarZzf2.zze(this.zzc);
            zzya zzyaVarZzf2 = zzyb.zzf();
            zzyaVarZzf2.zze(zzxxVar2.zzl());
            zzxwVarZzf2.zzr(zzyaVarZzf2);
            zzxy zzxyVarZzf2 = zzxz.zzf();
            zzxyVarZzf2.zze(zzxxVar2.zzj());
            zzxyVarZzf2.zzf(zzxxVar2.zzM());
            zzxwVarZzf2.zzs(zzxyVarZzf2);
            C8208m.a aVar3 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(zzxwVarZzf2.zzk());
            return C8208m.m35232a(objM35233b);
        } catch (Exception e10) {
            zzcg zzcgVarZza = zzh.zza(e10, new zzcg(zzce.zzb, zzcd.zzW, e10.getMessage(), null, 8, null));
            zzly zzlyVar8 = this.zzb;
            InterfaceC2033x interfaceC2033x = (InterfaceC2033x) zzlyVar8.zzd.remove(this.zzc);
            if (interfaceC2033x != null) {
                AbstractC7993b.m34579a(interfaceC2033x.mo7849p(zzcgVarZza));
            }
            C8208m.a aVar4 = C8208m.f31136b;
            objM35233b = C8208m.m35233b(AbstractC8209n.m35241a(zzcgVarZza));
        }
    }
}
