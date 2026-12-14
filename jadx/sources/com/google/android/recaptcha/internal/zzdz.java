package com.google.android.recaptcha.internal;

import android.app.Application;
import com.google.android.gms.tasks.Task;
import p190P9.AbstractC2007k;
import p497o8.InterfaceC8486c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class zzdz {
    private static zzeh zza;

    public static final zzeh zza(Application application) {
        zzeh zzehVar = zza;
        if (zzehVar == null) {
            zzehVar = new zzeh(application);
        }
        if (zza == null) {
            zza = zzehVar;
        }
        return zzehVar;
    }

    public static final Object zzb(Application application, String str, long j10, InterfaceC8486c interfaceC8486c) {
        return zzeh.zzd(zza(application), str, j10, null, null, interfaceC8486c, 12, null);
    }

    public static final Task zzc(Application application, String str, long j10) {
        return zzbv.zza(AbstractC2007k.m7753b(zza(application).zza().zza(), null, null, new zzdx(application, str, j10, null), 3, null));
    }

    public static final Object zzd(Application application, String str, InterfaceC8486c interfaceC8486c) {
        return zzeh.zzd(zza(application), str, 0L, null, zzdq.zzb, interfaceC8486c, 2, null);
    }

    public static final Task zze(Application application, String str) {
        return zzbv.zza(AbstractC2007k.m7753b(zza(application).zza().zza(), null, null, new zzdy(application, str, null), 3, null));
    }
}
