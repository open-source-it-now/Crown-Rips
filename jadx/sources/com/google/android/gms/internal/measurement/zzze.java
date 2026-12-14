package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzze {
    public static /* synthetic */ boolean zza(int i10, zzyc zzycVar, StringBuilder sb2) {
        if (i10 - 1 != 0 || zzycVar == zzyc.zza) {
            return false;
        }
        sb2.append(zzycVar.zza());
        sb2.append('.');
        sb2.append(zzycVar.zzb());
        sb2.append(':');
        sb2.append(zzycVar.zzc());
        return true;
    }
}
