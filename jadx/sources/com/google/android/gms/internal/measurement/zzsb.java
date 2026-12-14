package com.google.android.gms.internal.measurement;

import android.net.Uri;
import com.google.common.collect.AbstractC5446i;
import java.io.File;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzsb {
    private final Uri.Builder zza = new Uri.Builder().scheme("file").authority("").path("/");
    private final AbstractC5446i.a zzb = AbstractC5446i.m23927m();

    private zzsb() {
    }

    public final zzsb zza(File file) {
        this.zza.path(file.getAbsolutePath());
        return this;
    }

    public final Uri zzb() {
        return this.zza.encodedFragment(zzsp.zzb(this.zzb.m23943k())).build();
    }

    /* synthetic */ zzsb(byte[] bArr) {
    }
}
