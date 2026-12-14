package p214R9;

import java.util.concurrent.CancellationException;
import p190P9.AbstractC2020q0;

/* JADX INFO: renamed from: R9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract /* synthetic */ class AbstractC2216n {
    /* JADX INFO: renamed from: a */
    public static final void m8529a(InterfaceC2223u interfaceC2223u, Throwable th) {
        CancellationException cancellationExceptionM7834a = null;
        if (th != null) {
            cancellationExceptionM7834a = th instanceof CancellationException ? (CancellationException) th : null;
            if (cancellationExceptionM7834a == null) {
                cancellationExceptionM7834a = AbstractC2020q0.m7834a("Channel was consumed, consumer had failed", th);
            }
        }
        interfaceC2223u.cancel(cancellationExceptionM7834a);
    }
}
