package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzaex {
    zzaex() {
    }

    public static final boolean zza(Object obj) {
        return !((zzaew) obj).zze();
    }

    public static final Object zzb(Object obj, Object obj2) {
        zzaew zzaewVarZzc = (zzaew) obj;
        zzaew zzaewVar = (zzaew) obj2;
        if (!zzaewVar.isEmpty()) {
            if (!zzaewVarZzc.zze()) {
                zzaewVarZzc = zzaewVarZzc.zzc();
            }
            zzaewVarZzc.zzb(zzaewVar);
        }
        return zzaewVarZzc;
    }
}
