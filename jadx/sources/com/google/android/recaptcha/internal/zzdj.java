package com.google.android.recaptcha.internal;

import kotlin.Unit;
import kotlin.collections.AbstractC7967j;
import kotlin.coroutines.jvm.internal.AbstractC7993b;
import kotlin.jvm.internal.Intrinsics;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdj {
    private Object zza;
    private final InterfaceC3057a zzb = AbstractC3063g.m11855b(false, 1, null);

    public zzdj(Object obj) {
        this.zza = obj;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zza(Object obj, InterfaceC8486c interfaceC8486c) {
        zzdg zzdgVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof zzdg) {
            zzdgVar = (zzdg) interfaceC8486c;
            int i10 = zzdgVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdgVar.zzd = i10 - Integer.MIN_VALUE;
            } else {
                zzdgVar = new zzdg(this, interfaceC8486c);
            }
        } else {
            zzdgVar = new zzdg(this, interfaceC8486c);
        }
        Object obj2 = zzdgVar.zzb;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzdgVar.zzd;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj2);
            interfaceC3057a = this.zzb;
            zzdgVar.zze = (zzmc) obj;
            zzdgVar.zza = interfaceC3057a;
            zzdgVar.zzd = 1;
            if (interfaceC3057a.mo11831a(null, zzdgVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) zzdgVar.zza;
            zzmc zzmcVar = zzdgVar.zze;
            AbstractC8209n.m35242b(obj2);
            interfaceC3057a = interfaceC3057a2;
            obj = zzmcVar;
        }
        try {
            return AbstractC7993b.m34579a(Intrinsics.m34617b(this.zza, obj));
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzb(Object[] objArr, InterfaceC8486c interfaceC8486c) {
        zzdh zzdhVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof zzdh) {
            zzdhVar = (zzdh) interfaceC8486c;
            int i10 = zzdhVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdhVar.zzd = i10 - Integer.MIN_VALUE;
            } else {
                zzdhVar = new zzdh(this, interfaceC8486c);
            }
        } else {
            zzdhVar = new zzdh(this, interfaceC8486c);
        }
        Object obj = zzdhVar.zzb;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzdhVar.zzd;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = this.zzb;
            zzdhVar.zze = (zzmc[]) objArr;
            zzdhVar.zza = interfaceC3057a;
            zzdhVar.zzd = 1;
            if (interfaceC3057a.mo11831a(null, zzdhVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) zzdhVar.zza;
            zzmc[] zzmcVarArr = zzdhVar.zze;
            AbstractC8209n.m35242b(obj);
            interfaceC3057a = interfaceC3057a2;
            objArr = zzmcVarArr;
        }
        try {
            return AbstractC7993b.m34579a(AbstractC7967j.m34436C(objArr, this.zza));
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object zzc(Object obj, InterfaceC8486c interfaceC8486c) {
        zzdi zzdiVar;
        InterfaceC3057a interfaceC3057a;
        if (interfaceC8486c instanceof zzdi) {
            zzdiVar = (zzdi) interfaceC8486c;
            int i10 = zzdiVar.zzd;
            if ((i10 & Integer.MIN_VALUE) != 0) {
                zzdiVar.zzd = i10 - Integer.MIN_VALUE;
            } else {
                zzdiVar = new zzdi(this, interfaceC8486c);
            }
        } else {
            zzdiVar = new zzdi(this, interfaceC8486c);
        }
        Object obj2 = zzdiVar.zzb;
        Object objE = AbstractC8638b.m37196e();
        int i11 = zzdiVar.zzd;
        if (i11 == 0) {
            AbstractC8209n.m35242b(obj2);
            interfaceC3057a = this.zzb;
            zzdiVar.zze = (zzmc) obj;
            zzdiVar.zza = interfaceC3057a;
            zzdiVar.zzd = 1;
            if (interfaceC3057a.mo11831a(null, zzdiVar) == objE) {
                return objE;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            InterfaceC3057a interfaceC3057a2 = (InterfaceC3057a) zzdiVar.zza;
            zzmc zzmcVar = zzdiVar.zze;
            AbstractC8209n.m35242b(obj2);
            interfaceC3057a = interfaceC3057a2;
            obj = zzmcVar;
        }
        try {
            this.zza = obj;
            Unit unit = Unit.f30640a;
            return Unit.f30640a;
        } finally {
            interfaceC3057a.mo11833c(null);
        }
    }
}
