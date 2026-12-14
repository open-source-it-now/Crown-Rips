package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC5446i;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzvp extends zzww {
    private final AbstractC5446i zza;
    private final AbstractC5446i zzb;
    private final UUID zzc;
    private final long zzd;

    /* synthetic */ zzvp(AbstractC5446i abstractC5446i, AbstractC5446i abstractC5446i2, UUID uuid, long j10, byte[] bArr) {
        this.zza = abstractC5446i;
        this.zzb = abstractC5446i2;
        this.zzc = uuid;
        this.zzd = j10;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof zzww) {
            zzww zzwwVar = (zzww) obj;
            if (this.zza.equals(zzwwVar.zza()) && this.zzb.equals(zzwwVar.zzb()) && this.zzc.equals(zzwwVar.zzc()) && this.zzd == zzwwVar.zzd()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int iHashCode = ((((this.zza.hashCode() ^ 1000003) * 1000003) ^ this.zzb.hashCode()) * 1000003) ^ this.zzc.hashCode();
        long j10 = this.zzd;
        return ((int) (j10 ^ (j10 >>> 32))) ^ (iHashCode * 1000003);
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final AbstractC5446i zza() {
        return this.zza;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final AbstractC5446i zzb() {
        return this.zzb;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final UUID zzc() {
        return this.zzc;
    }

    @Override // com.google.android.gms.internal.measurement.zzww
    public final long zzd() {
        return this.zzd;
    }
}
