package okio;

import java.io.IOException;
import java.io.OutputStream;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8564w implements InterfaceC8537E {

    /* JADX INFO: renamed from: a */
    private final OutputStream f32311a;

    /* JADX INFO: renamed from: b */
    private final C8539G f32312b;

    public C8564w(OutputStream out, C8539G timeout) {
        Intrinsics.checkNotNullParameter(out, "out");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f32311a = out;
        this.f32312b = timeout;
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32311a.close();
    }

    @Override // okio.InterfaceC8537E, java.io.Flushable
    public void flush() throws IOException {
        this.f32311a.flush();
    }

    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return this.f32312b;
    }

    public String toString() {
        return "sink(" + this.f32311a + ')';
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        AbstractC8546e.m36922b(source.size(), 0L, j10);
        while (j10 > 0) {
            this.f32312b.throwIfReached();
            C8534B c8534b = source.f32277a;
            Intrinsics.m34619d(c8534b);
            int iMin = (int) Math.min(j10, c8534b.f32253c - c8534b.f32252b);
            this.f32311a.write(c8534b.f32251a, c8534b.f32252b, iMin);
            c8534b.f32252b += iMin;
            long j11 = iMin;
            j10 -= j11;
            source.m36953J1(source.size() - j11);
            if (c8534b.f32252b == c8534b.f32253c) {
                source.f32277a = c8534b.m36884b();
                C8535C.m36891b(c8534b);
            }
        }
    }
}
