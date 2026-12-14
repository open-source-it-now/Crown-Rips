package com.google.android.recaptcha.internal;

import android.app.Application;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import p298Y9.AbstractC3063g;
import p298Y9.InterfaceC3057a;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;
import p627z.AbstractC9471b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzeh {
    private final Application zza;
    private final InterfaceC3057a zzb = AbstractC3063g.m11855b(false, 1, null);
    private zzeq zzc;
    private final Lazy zzd;

    public zzeh(Application application) {
        this.zza = application;
        int i10 = zzby.zza;
        this.zzd = AbstractC8202g.m35228a(zzef.zza);
        zzdp.zza(application);
    }

    public static /* synthetic */ Object zzd(zzeh zzehVar, String str, long j10, zzdw zzdwVar, zzdq zzdqVar, InterfaceC8486c interfaceC8486c, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            zzdqVar = zzdq.zza;
        }
        zzdq zzdqVar2 = zzdqVar;
        if ((i10 & 2) != 0) {
            j10 = 10000;
        }
        return zzehVar.zzc(str, j10, null, zzdqVar2, interfaceC8486c);
    }

    public static final /* synthetic */ void zzf(zzeh zzehVar, long j10) throws zzcg {
        if (j10 < 5000) {
            throw new zzcg(zzce.zzj, zzcd.zzI, null, null, 12, null);
        }
        if (AbstractC9471b.m40252a(zzehVar.zza, "android.permission.INTERNET") != 0) {
            throw new zzcg(zzce.zzc, zzcd.zzao, null, null, 12, null);
        }
    }

    public final zzcr zza() {
        return (zzcr) this.zzd.getValue();
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00a8  */
    /* JADX WARN: Code duplicated, block: B:8:0x0018  */
    public final Object zzc(String str, long j10, zzdw zzdwVar, zzdq zzdqVar, InterfaceC8486c interfaceC8486c) throws Throwable {
        zzea zzeaVar;
        String str2;
        zzdq zzdqVar2;
        long j11;
        InterfaceC3057a interfaceC3057a;
        InterfaceC3057a interfaceC3057a2;
        int i10;
        int i11;
        if (interfaceC8486c instanceof zzea) {
            zzeaVar = (zzea) interfaceC8486c;
            int i12 = zzeaVar.zzg;
            if ((i12 & Integer.MIN_VALUE) != 0) {
                zzeaVar.zzg = i12 - Integer.MIN_VALUE;
            } else {
                zzeaVar = new zzea(this, interfaceC8486c);
            }
        } else {
            zzeaVar = new zzea(this, interfaceC8486c);
        }
        zzea zzeaVar2 = zzeaVar;
        Object objInvoke = zzeaVar2.zze;
        Object objE = AbstractC8638b.m37196e();
        int i13 = zzeaVar2.zzg;
        try {
            if (i13 == 0) {
                AbstractC8209n.m35242b(objInvoke);
                InterfaceC3057a interfaceC3057a3 = this.zzb;
                str2 = str;
                zzeaVar2.zza = str2;
                zzeaVar2.zzb = null;
                zzdqVar2 = zzdqVar;
                zzeaVar2.zzh = zzdqVar2;
                zzeaVar2.zzc = interfaceC3057a3;
                j11 = j10;
                zzeaVar2.zzd = j11;
                zzeaVar2.zzg = 1;
                if (interfaceC3057a3.mo11831a(null, zzeaVar2) != objE) {
                    interfaceC3057a = interfaceC3057a3;
                }
                return objE;
            }
            if (i13 != 1) {
                if (i13 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                interfaceC3057a2 = (InterfaceC3057a) zzeaVar2.zza;
                try {
                    AbstractC8209n.m35242b(objInvoke);
                    zzeq zzeqVar = (zzeq) objInvoke;
                    interfaceC3057a2.mo11833c(null);
                    return zzeqVar;
                } catch (Throwable th) {
                    th = th;
                    interfaceC3057a2.mo11833c(null);
                    throw th;
                }
            }
            long j12 = zzeaVar2.zzd;
            InterfaceC3057a interfaceC3057a4 = (InterfaceC3057a) zzeaVar2.zzc;
            zzdq zzdqVar3 = zzeaVar2.zzh;
            String str3 = (String) zzeaVar2.zza;
            AbstractC8209n.m35242b(objInvoke);
            interfaceC3057a = interfaceC3057a4;
            zzdqVar2 = zzdqVar3;
            str2 = str3;
            j11 = j12;
            if (!Intrinsics.m34617b(zzdqVar2, zzdq.zza)) {
                if (Intrinsics.m34617b(zzdqVar2, zzdq.zzb)) {
                    i11 = 4;
                } else {
                    i10 = 2;
                }
                zzed zzedVar = new zzed(this, str2, null, zzdqVar2, j11, null);
                zzeaVar2.zza = interfaceC3057a;
                zzeaVar2.zzb = null;
                zzeaVar2.zzh = null;
                zzeaVar2.zzc = null;
                zzeaVar2.zzg = 2;
                objInvoke = zzedVar.invoke(new zzhh(str2, i10), zzeaVar2);
                if (objInvoke != objE) {
                    interfaceC3057a2 = interfaceC3057a;
                    zzeq zzeqVar2 = (zzeq) objInvoke;
                    interfaceC3057a2.mo11833c(null);
                    return zzeqVar2;
                }
                return objE;
            }
            i11 = 3;
            i10 = i11;
            zzed zzedVar2 = new zzed(this, str2, null, zzdqVar2, j11, null);
            zzeaVar2.zza = interfaceC3057a;
            zzeaVar2.zzb = null;
            zzeaVar2.zzh = null;
            zzeaVar2.zzc = null;
            zzeaVar2.zzg = 2;
            objInvoke = zzedVar2.invoke(new zzhh(str2, i10), zzeaVar2);
            if (objInvoke != objE) {
                interfaceC3057a2 = interfaceC3057a;
                zzeq zzeqVar3 = (zzeq) objInvoke;
                interfaceC3057a2.mo11833c(null);
                return zzeqVar3;
            }
            return objE;
        } catch (Throwable th2) {
            th = th2;
            interfaceC3057a2 = interfaceC3057a;
            interfaceC3057a2.mo11833c(null);
            throw th;
        }
    }
}
