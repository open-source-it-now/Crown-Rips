package com.google.android.gms.internal.measurement;

import com.google.common.util.concurrent.AbstractC5470G;
import com.google.common.util.concurrent.AbstractC5502y;
import com.google.common.util.concurrent.InterfaceC5488k;
import com.google.common.util.concurrent.ListenableFuture;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class zzvb extends zztf {
    private final zzafc zza;

    public zzvb(zzafc zzafcVar) {
        this.zza = zzafcVar;
    }

    @Override // com.google.android.gms.internal.measurement.zztf
    public final ListenableFuture zza(final IOException iOException, zztg zztgVar) {
        return !(iOException.getCause() instanceof zzaeh) ? AbstractC5502y.m24179f(iOException) : AbstractC5502y.m24176c(zztgVar.zza(AbstractC5502y.m24180g(this.zza)), IOException.class, new InterfaceC5488k() { // from class: com.google.android.gms.internal.measurement.zzva
            @Override // com.google.common.util.concurrent.InterfaceC5488k
            public final /* synthetic */ ListenableFuture apply(Object obj) throws IOException {
                IOException iOException2 = iOException;
                iOException2.addSuppressed((IOException) obj);
                throw iOException2;
            }
        }, AbstractC5470G.m24063a());
    }
}
