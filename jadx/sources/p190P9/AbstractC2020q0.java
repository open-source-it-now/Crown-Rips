package p190P9;

import java.util.concurrent.CancellationException;

/* JADX INFO: renamed from: P9.q0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC2020q0 {
    /* JADX INFO: renamed from: a */
    public static final CancellationException m7834a(String str, Throwable th) {
        CancellationException cancellationException = new CancellationException(str);
        cancellationException.initCause(th);
        return cancellationException;
    }
}
