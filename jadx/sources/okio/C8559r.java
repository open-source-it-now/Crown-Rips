package okio;

import java.io.IOException;
import java.io.InputStream;
import kotlin.jvm.internal.Intrinsics;
import p323aa.AbstractC3247g;

/* JADX INFO: renamed from: okio.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class C8559r implements InterfaceC8538F {

    /* JADX INFO: renamed from: a */
    private final InputStream f32306a;

    /* JADX INFO: renamed from: b */
    private final C8539G f32307b;

    public C8559r(InputStream input, C8539G timeout) {
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(timeout, "timeout");
        this.f32306a = input;
        this.f32307b = timeout;
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.f32306a.close();
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 == 0) {
            return 0L;
        }
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        try {
            this.f32307b.throwIfReached();
            C8534B c8534bM36956M1 = sink.m36956M1(1);
            int i10 = this.f32306a.read(c8534bM36956M1.f32251a, c8534bM36956M1.f32253c, (int) Math.min(j10, 8192 - c8534bM36956M1.f32253c));
            if (i10 != -1) {
                c8534bM36956M1.f32253c += i10;
                long j11 = i10;
                sink.m36953J1(sink.size() + j11);
                return j11;
            }
            if (c8534bM36956M1.f32252b != c8534bM36956M1.f32253c) {
                return -1L;
            }
            sink.f32277a = c8534bM36956M1.m36884b();
            C8535C.m36891b(c8534bM36956M1);
            return -1L;
        } catch (AssertionError e10) {
            if (AbstractC3247g.m12584b(e10)) {
                throw new IOException(e10);
            }
            throw e10;
        }
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.f32307b;
    }

    public String toString() {
        return "source(" + this.f32306a + ')';
    }
}
