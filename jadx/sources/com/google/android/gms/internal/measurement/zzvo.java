package com.google.android.gms.internal.measurement;

import com.google.common.collect.AbstractC5446i;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzvo extends zzwv {
    private AbstractC5446i zza;
    private AbstractC5446i zzb;
    private UUID zzc;
    private long zzd;
    private byte zze;

    zzvo() {
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zza(AbstractC5446i abstractC5446i) {
        if (abstractC5446i == null) {
            throw new NullPointerException("Null spansNames");
        }
        this.zza = abstractC5446i;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzb(AbstractC5446i abstractC5446i) {
        if (abstractC5446i == null) {
            throw new NullPointerException("Null extras");
        }
        this.zzb = abstractC5446i;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzc(UUID uuid) {
        if (uuid == null) {
            throw new NullPointerException("Null rootTraceId");
        }
        this.zzc = uuid;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzwv zzd(long j10) {
        this.zzd = -1L;
        this.zze = (byte) 1;
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.zzwv
    public final zzww zze() {
        AbstractC5446i abstractC5446i;
        AbstractC5446i abstractC5446i2;
        UUID uuid;
        if (this.zze == 1 && (abstractC5446i = this.zza) != null && (abstractC5446i2 = this.zzb) != null && (uuid = this.zzc) != null) {
            return new zzvp(abstractC5446i, abstractC5446i2, uuid, this.zzd, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.zza == null) {
            sb2.append(" spansNames");
        }
        if (this.zzb == null) {
            sb2.append(" extras");
        }
        if (this.zzc == null) {
            sb2.append(" rootTraceId");
        }
        if (this.zze == 0) {
            sb2.append(" rootDurationMs");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }
}
