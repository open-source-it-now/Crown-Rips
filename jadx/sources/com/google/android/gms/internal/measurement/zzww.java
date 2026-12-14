package com.google.android.gms.internal.measurement;

import android.text.TextUtils;
import com.google.common.collect.AbstractC5446i;
import java.util.UUID;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class zzww {
    zzww() {
    }

    public final String toString() {
        return TextUtils.join(" -> ", zza());
    }

    public abstract AbstractC5446i zza();

    public abstract AbstractC5446i zzb();

    public abstract UUID zzc();

    public abstract long zzd();
}
