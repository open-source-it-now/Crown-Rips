package com.google.android.recaptcha.internal;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class zztn {
    zztn() {
    }

    public static final boolean zza(Object obj) {
        return !((zztm) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zztm zztmVarZzb = (zztm) obj;
        zztm zztmVar = (zztm) obj2;
        if (!zztmVar.isEmpty()) {
            if (!zztmVarZzb.zze()) {
                zztmVarZzb = zztmVarZzb.zzb();
            }
            zztmVarZzb.zzd(zztmVar);
        }
        return zztmVarZzb;
    }
}
