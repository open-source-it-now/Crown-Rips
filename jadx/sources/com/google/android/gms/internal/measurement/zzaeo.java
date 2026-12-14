package com.google.android.gms.internal.measurement;

import java.util.List;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzaeo {
    zzaeo() {
    }

    public static final List zza(Object obj, long j10) {
        zzaef zzaefVar = (zzaef) zzagg.zzm(obj, j10);
        if (zzaefVar.zza()) {
            return zzaefVar;
        }
        int size = zzaefVar.size();
        zzaef zzaefVarZzg = zzaefVar.zzg(size == 0 ? 10 : size + size);
        zzagg.zzn(obj, j10, zzaefVarZzg);
        return zzaefVarZzg;
    }
}
