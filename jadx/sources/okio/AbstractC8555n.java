package okio;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8555n implements InterfaceC8538F {
    private final InterfaceC8538F delegate;

    public AbstractC8555n(InterfaceC8538F delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC8538F m40557deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final InterfaceC8538F delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        return this.delegate.read(sink, j10);
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }
}
