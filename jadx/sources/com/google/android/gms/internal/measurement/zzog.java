package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzog {
    private final String zza = "com.google.android.gms.measurement";
    private final zzph zzb;

    public zzog(String str, zzph zzphVar) {
        this.zzb = zzphVar;
    }

    public final zzom zza(String str, boolean z10) {
        return new zznx(this.zza, str, this.zzb, z10);
    }

    public final zzom zzb(String str, long j10) {
        return new zzob(this.zza, str, this.zzb, j10);
    }

    public final zzom zzc(String str, double d10) {
        return new zznz(this.zza, "measurement.test.double_flag", this.zzb, -3.0d);
    }

    public final zzom zzd(String str, String str2) {
        return new zzod(this.zza, str, this.zzb, str2);
    }
}
