package com.google.android.recaptcha.internal;

import android.webkit.WebView;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.coroutines.jvm.internal.AbstractC8004m;
import kotlin.jvm.functions.Function2;
import p190P9.InterfaceC1956O;
import p190P9.InterfaceC2033x;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zzlv extends AbstractC8004m implements Function2 {
    Object zza;
    Object zzb;
    Object zzc;
    Object zzd;
    int zze;
    final /* synthetic */ zzly zzf;
    final /* synthetic */ zzgr zzg;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    zzlv(zzly zzlyVar, zzgr zzgrVar, InterfaceC8486c interfaceC8486c) {
        super(2, interfaceC8486c);
        this.zzf = zzlyVar;
        this.zzg = zzgrVar;
    }

    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    public final InterfaceC8486c create(Object obj, InterfaceC8486c interfaceC8486c) {
        return new zzlv(this.zzf, this.zzg, interfaceC8486c);
    }

    @Override // kotlin.jvm.functions.Function2
    public final /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return ((zzlv) create((InterfaceC1956O) obj, (InterfaceC8486c) obj2)).invokeSuspend(Unit.f30640a);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:30:0x00ce  */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00dd, code lost:
    
        if (r10.zzc(r1, r9) == r0) goto L35;
     */
    @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        zzly zzlyVar;
        zzdo zzdoVar;
        zzxn zzxnVar;
        zzly zzlyVar2;
        zzgr zzgrVar;
        InterfaceC2033x interfaceC2033xZzz;
        Object objE = AbstractC8638b.m37196e();
        int i10 = this.zze;
        if (i10 == 0) {
            AbstractC8209n.m35242b(obj);
            zzlyVar = this.zzf;
            zzxn zzxnVar2 = zzlyVar.zze;
            if (zzxnVar2 == null) {
                zzxnVar2 = null;
            }
            zzxn zzxnVar3 = zzlyVar.zze;
            if (zzxnVar3 == null) {
                zzxnVar3 = null;
            }
            zzdoVar = new zzdo(zzxnVar3.zzf());
            this.zza = zzlyVar;
            this.zzb = zzlyVar;
            this.zzc = zzxnVar2;
            this.zzd = zzdoVar;
            this.zze = 1;
            Object objZzv = zzlyVar.zzv(this);
            if (objZzv != objE) {
                zzxnVar = zzxnVar2;
                obj = objZzv;
                zzlyVar2 = zzlyVar;
            }
            return objE;
        }
        if (i10 == 1) {
            zzdoVar = (zzdo) this.zzd;
            zzxnVar = (zzxn) this.zzc;
            zzlyVar = (zzly) this.zzb;
            zzlyVar2 = (zzly) this.zza;
            AbstractC8209n.m35242b(obj);
        } else {
            if (i10 == 2) {
                zzgrVar = (zzgr) this.zza;
                AbstractC8209n.m35242b(obj);
                this.zza = null;
                this.zze = 3;
                if (zzhj.zzc(zzgrVar, (zzhg) obj, this) != objE) {
                    zzly zzlyVar3 = this.zzf;
                    AbstractC7993b.m34581c(zzlyVar3.zzz().hashCode());
                    interfaceC2033xZzz = zzlyVar3.zzz();
                    this.zze = 4;
                    if (interfaceC2033xZzz.await(this) != objE) {
                        zzdj zzdjVarZzn = this.zzf.zzn();
                        zzmc zzmcVar = zzmc.zzc;
                        this.zze = 5;
                    }
                }
                return objE;
            }
            AbstractC8209n.m35242b(obj);
            if (i10 == 3) {
                zzly zzlyVar4 = this.zzf;
                AbstractC7993b.m34581c(zzlyVar4.zzz().hashCode());
                interfaceC2033xZzz = zzlyVar4.zzz();
                this.zze = 4;
                if (interfaceC2033xZzz.await(this) != objE) {
                }
                return objE;
            }
            if (i10 == 4) {
            }
            zzdj zzdjVarZzn2 = this.zzf.zzn();
            zzmc zzmcVar2 = zzmc.zzc;
            this.zze = 5;
        }
        return Unit.f30640a;
        zzlyVar2.zzb = zzlyVar.zzB(zzxnVar, zzdoVar, (WebView) obj);
        zzly zzlyVar5 = this.zzf;
        AbstractC7993b.m34581c(zzlyVar5.zzz().hashCode());
        zzlyVar5.zzg.zzd();
        zzlyVar5.zzg.zze();
        zzgrVar = this.zzg;
        zzxn zzxnVar4 = zzlyVar5.zze;
        if (zzxnVar4 == null) {
            zzxnVar4 = null;
        }
        this.zza = zzgrVar;
        this.zzb = null;
        this.zzc = null;
        this.zzd = null;
        this.zze = 2;
        obj = new zzhg(new zzlh(zzlyVar5, zzxnVar4, null));
        if (obj != objE) {
            this.zza = null;
            this.zze = 3;
            if (zzhj.zzc(zzgrVar, (zzhg) obj, this) != objE) {
                zzly zzlyVar6 = this.zzf;
                AbstractC7993b.m34581c(zzlyVar6.zzz().hashCode());
                interfaceC2033xZzz = zzlyVar6.zzz();
                this.zze = 4;
                if (interfaceC2033xZzz.await(this) != objE) {
                    zzdj zzdjVarZzn3 = this.zzf.zzn();
                    zzmc zzmcVar3 = zzmc.zzc;
                    this.zze = 5;
                }
            }
        }
        return objE;
    }
}
