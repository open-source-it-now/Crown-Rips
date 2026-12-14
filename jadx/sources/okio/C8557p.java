package okio;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.CRC32;
import java.util.zip.Inflater;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: okio.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8557p implements InterfaceC8538F {

    /* JADX INFO: renamed from: a */
    private byte f32297a;

    /* JADX INFO: renamed from: b */
    private final C8533A f32298b;

    /* JADX INFO: renamed from: c */
    private final Inflater f32299c;

    /* JADX INFO: renamed from: d */
    private final C8558q f32300d;

    /* JADX INFO: renamed from: e */
    private final CRC32 f32301e;

    public C8557p(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        C8533A c8533a = new C8533A(source);
        this.f32298b = c8533a;
        Inflater inflater = new Inflater(true);
        this.f32299c = inflater;
        this.f32300d = new C8558q((InterfaceC8551j) c8533a, inflater);
        this.f32301e = new CRC32();
    }

    /* JADX INFO: renamed from: c */
    private final void m37030c(String str, int i10, int i11) throws IOException {
        if (i11 == i10) {
            return;
        }
        throw new IOException(str + ": actual 0x" + StringsKt.m34907r0(AbstractC8546e.m36931k(i11), 8, '0') + " != expected 0x" + StringsKt.m34907r0(AbstractC8546e.m36931k(i10), 8, '0'));
    }

    /* JADX INFO: renamed from: g */
    private final void m37031g() throws IOException {
        this.f32298b.mo36882y1(10L);
        byte bM36950F = this.f32298b.f32247b.m36950F(3L);
        boolean z10 = ((bM36950F >> 1) & 1) == 1;
        if (z10) {
            m37033i(this.f32298b.f32247b, 0L, 10L);
        }
        m37030c("ID1ID2", 8075, this.f32298b.readShort());
        this.f32298b.skip(8L);
        if (((bM36950F >> 2) & 1) == 1) {
            this.f32298b.mo36882y1(2L);
            if (z10) {
                m37033i(this.f32298b.f32247b, 0L, 2L);
            }
            long jM36989q1 = this.f32298b.f32247b.m36989q1() & 65535;
            this.f32298b.mo36882y1(jM36989q1);
            if (z10) {
                m37033i(this.f32298b.f32247b, 0L, jM36989q1);
            }
            this.f32298b.skip(jM36989q1);
        }
        if (((bM36950F >> 3) & 1) == 1) {
            long jM36865c = this.f32298b.m36865c((byte) 0);
            if (jM36865c == -1) {
                throw new EOFException();
            }
            if (z10) {
                m37033i(this.f32298b.f32247b, 0L, jM36865c + 1);
            }
            this.f32298b.skip(jM36865c + 1);
        }
        if (((bM36950F >> 4) & 1) == 1) {
            long jM36865c2 = this.f32298b.m36865c((byte) 0);
            if (jM36865c2 == -1) {
                throw new EOFException();
            }
            if (z10) {
                m37033i(this.f32298b.f32247b, 0L, jM36865c2 + 1);
            }
            this.f32298b.skip(jM36865c2 + 1);
        }
        if (z10) {
            m37030c("FHCRC", this.f32298b.m36881v(), (short) this.f32301e.getValue());
            this.f32301e.reset();
        }
    }

    /* JADX INFO: renamed from: h */
    private final void m37032h() throws IOException {
        m37030c("CRC", this.f32298b.m36879p(), (int) this.f32301e.getValue());
        m37030c("ISIZE", this.f32298b.m36879p(), (int) this.f32299c.getBytesWritten());
    }

    /* JADX INFO: renamed from: i */
    private final void m37033i(C8549h c8549h, long j10, long j11) {
        C8534B c8534b = c8549h.f32277a;
        Intrinsics.m34619d(c8534b);
        while (true) {
            int i10 = c8534b.f32253c;
            int i11 = c8534b.f32252b;
            if (j10 < i10 - i11) {
                break;
            }
            j10 -= (long) (i10 - i11);
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
        }
        while (j11 > 0) {
            int i12 = (int) (((long) c8534b.f32252b) + j10);
            int iMin = (int) Math.min(c8534b.f32253c - i12, j11);
            this.f32301e.update(c8534b.f32251a, i12, iMin);
            j11 -= (long) iMin;
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            j10 = 0;
        }
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32300d.close();
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) throws IOException {
        C8557p c8557p;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (j10 == 0) {
            return 0L;
        }
        if (this.f32297a == 0) {
            m37031g();
            this.f32297a = (byte) 1;
        }
        if (this.f32297a == 1) {
            long size = sink.size();
            long j11 = this.f32300d.read(sink, j10);
            if (j11 != -1) {
                m37033i(sink, size, j11);
                return j11;
            }
            c8557p = this;
            c8557p.f32297a = (byte) 2;
        } else {
            c8557p = this;
        }
        if (c8557p.f32297a == 2) {
            c8557p.m37032h();
            c8557p.f32297a = (byte) 3;
            if (!c8557p.f32298b.mo36864b0()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.f32298b.timeout();
    }
}
