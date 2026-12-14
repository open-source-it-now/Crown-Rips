package okio;

import java.io.EOFException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8548g implements InterfaceC8537E {
    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return C8539G.NONE;
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        source.skip(j10);
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC8537E, java.io.Flushable
    public void flush() {
    }
}
