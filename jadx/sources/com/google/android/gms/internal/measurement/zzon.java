package com.google.android.gms.internal.measurement;

import android.content.Context;
import com.google.common.collect.AbstractC5448k;
import p546s5.InterfaceC8976e;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzon {
    private final InterfaceC8976e zza;
    private final boolean zzb;
    private final AbstractC5448k zzc;
    private volatile String zzd = null;

    zzon(InterfaceC8976e interfaceC8976e, boolean z10, boolean z11, boolean z12, boolean z13, AbstractC5448k abstractC5448k) {
        this.zza = interfaceC8976e;
        this.zzb = z12;
        this.zzc = abstractC5448k;
    }

    final String zza(Context context) {
        String str = this.zzd;
        if (str != null) {
            return str;
        }
        String str2 = (String) this.zza.apply(context);
        this.zzd = str2;
        return str2;
    }

    final boolean zzb() {
        return this.zzb;
    }

    final AbstractC5448k zzc() {
        return this.zzc;
    }
}
