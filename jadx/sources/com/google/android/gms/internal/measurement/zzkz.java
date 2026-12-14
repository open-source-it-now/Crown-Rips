package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5479b;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class zzkz extends AbstractC5479b {
    Object zza;

    zzkz(Object obj, Runnable runnable) {
        this.zza = obj;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final void afterDone() {
        this.zza = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    public final String pendingToString() {
        Object obj = this.zza;
        return obj == null ? "" : obj.toString();
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    public final boolean set(Object obj) {
        return super.set(obj);
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    public final boolean setException(Throwable th) {
        return super.setException(th);
    }
}
