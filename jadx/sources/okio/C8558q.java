package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8558q implements InterfaceC8538F {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8551j f32302a;

    /* JADX INFO: renamed from: b */
    private final Inflater f32303b;

    /* JADX INFO: renamed from: c */
    private int f32304c;

    /* JADX INFO: renamed from: d */
    private boolean f32305d;

    public C8558q(InterfaceC8551j source, Inflater inflater) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        this.f32302a = source;
        this.f32303b = inflater;
    }

    /* JADX INFO: renamed from: h */
    private final void m37034h() {
        int i10 = this.f32304c;
        if (i10 == 0) {
            return;
        }
        int remaining = i10 - this.f32303b.getRemaining();
        this.f32304c -= remaining;
        this.f32302a.skip(remaining);
    }

    /* JADX INFO: renamed from: c */
    public final long m37035c(C8549h sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f32305d) {
            throw new IllegalStateException("closed");
        }
        if (j10 == 0) {
            return 0L;
        }
        try {
            C8534B c8534bM36956M1 = sink.m36956M1(1);
            int iMin = (int) Math.min(j10, 8192 - c8534bM36956M1.f32253c);
            m37036g();
            int iInflate = this.f32303b.inflate(c8534bM36956M1.f32251a, c8534bM36956M1.f32253c, iMin);
            m37034h();
            if (iInflate > 0) {
                c8534bM36956M1.f32253c += iInflate;
                long j11 = iInflate;
                sink.m36953J1(sink.size() + j11);
                return j11;
            }
            if (c8534bM36956M1.f32252b == c8534bM36956M1.f32253c) {
                sink.f32277a = c8534bM36956M1.m36884b();
                C8535C.m36891b(c8534bM36956M1);
            }
            return 0L;
        } catch (DataFormatException e10) {
            throw new IOException(e10);
        }
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f32305d) {
            return;
        }
        this.f32303b.end();
        this.f32305d = true;
        this.f32302a.close();
    }

    /* JADX INFO: renamed from: g */
    public final boolean m37036g() {
        if (!this.f32303b.needsInput()) {
            return false;
        }
        if (this.f32302a.mo36864b0()) {
            return true;
        }
        C8534B c8534b = this.f32302a.mo36874l().f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32253c;
        int i11 = c8534b.f32252b;
        int i12 = i10 - i11;
        this.f32304c = i12;
        this.f32303b.setInput(c8534b.f32251a, i11, i12);
        return false;
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        do {
            long jM37035c = m37035c(sink, j10);
            if (jM37035c > 0) {
                return jM37035c;
            }
            if (this.f32303b.finished() || this.f32303b.needsDictionary()) {
                return -1L;
            }
        } while (!this.f32302a.mo36864b0());
        throw new EOFException("source exhausted prematurely");
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.f32302a.timeout();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8558q(InterfaceC8538F source, Inflater inflater) {
        this(AbstractC8560s.m37040d(source), inflater);
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
    }
}
