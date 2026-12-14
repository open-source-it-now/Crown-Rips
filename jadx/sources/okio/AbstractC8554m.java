package okio;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8554m implements InterfaceC8537E {
    private final InterfaceC8537E delegate;

    public AbstractC8554m(InterfaceC8537E delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.delegate = delegate;
    }

    /* JADX INFO: renamed from: -deprecated_delegate, reason: not valid java name */
    public final InterfaceC8537E m40556deprecated_delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.delegate.close();
    }

    public final InterfaceC8537E delegate() {
        return this.delegate;
    }

    @Override // okio.InterfaceC8537E, java.io.Flushable
    public void flush() {
        this.delegate.flush();
    }

    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return this.delegate.timeout();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.delegate + ')';
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.delegate.write(source, j10);
    }
}
