package okio;

import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.jvm.internal.Intrinsics;
import p323aa.AbstractC3248h;

/* JADX INFO: renamed from: okio.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8553l implements InterfaceC8537E {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8550i f32293a;

    /* JADX INFO: renamed from: b */
    private final Deflater f32294b;

    /* JADX INFO: renamed from: c */
    private boolean f32295c;

    public C8553l(InterfaceC8550i sink, Deflater deflater) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
        this.f32293a = sink;
        this.f32294b = deflater;
    }

    /* JADX INFO: renamed from: c */
    private final void m37026c(boolean z10) throws IOException {
        C8534B c8534bM36956M1;
        int iDeflate;
        C8549h c8549hMo36999l = this.f32293a.mo36999l();
        while (true) {
            c8534bM36956M1 = c8549hMo36999l.m36956M1(1);
            if (z10) {
                try {
                    Deflater deflater = this.f32294b;
                    byte[] bArr = c8534bM36956M1.f32251a;
                    int i10 = c8534bM36956M1.f32253c;
                    iDeflate = deflater.deflate(bArr, i10, 8192 - i10, 2);
                } catch (NullPointerException e10) {
                    throw new IOException("Deflater already closed", e10);
                }
            } else {
                Deflater deflater2 = this.f32294b;
                byte[] bArr2 = c8534bM36956M1.f32251a;
                int i11 = c8534bM36956M1.f32253c;
                iDeflate = deflater2.deflate(bArr2, i11, 8192 - i11);
            }
            if (iDeflate > 0) {
                c8534bM36956M1.f32253c += iDeflate;
                c8549hMo36999l.m36953J1(c8549hMo36999l.size() + ((long) iDeflate));
                this.f32293a.mo36984l0();
            } else if (this.f32294b.needsInput()) {
                break;
            }
        }
        if (c8534bM36956M1.f32252b == c8534bM36956M1.f32253c) {
            c8549hMo36999l.f32277a = c8534bM36956M1.m36884b();
            C8535C.m36891b(c8534bM36956M1);
        }
    }

    @Override // okio.InterfaceC8537E, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.f32295c) {
            return;
        }
        m37027g();
        th = null;
        try {
            this.f32294b.end();
        } catch (Throwable th) {
            if (th == null) {
                th = th;
            }
        }
        try {
            this.f32293a.close();
        } catch (Throwable th2) {
            if (th == null) {
                th = th2;
            }
        }
        this.f32295c = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // okio.InterfaceC8537E, java.io.Flushable
    public void flush() throws IOException {
        m37026c(true);
        this.f32293a.flush();
    }

    /* JADX INFO: renamed from: g */
    public final void m37027g() throws IOException {
        this.f32294b.finish();
        m37026c(false);
    }

    @Override // okio.InterfaceC8537E
    public C8539G timeout() {
        return this.f32293a.timeout();
    }

    public String toString() {
        return "DeflaterSink(" + this.f32293a + ')';
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        AbstractC8546e.m36922b(source.size(), 0L, j10);
        while (j10 > 0) {
            C8534B c8534b = source.f32277a;
            Intrinsics.m34619d(c8534b);
            int iMin = (int) Math.min(j10, c8534b.f32253c - c8534b.f32252b);
            this.f32294b.setInput(c8534b.f32251a, c8534b.f32252b, iMin);
            m37026c(false);
            long j11 = iMin;
            source.m36953J1(source.size() - j11);
            int i10 = c8534b.f32252b + iMin;
            c8534b.f32252b = i10;
            if (i10 == c8534b.f32253c) {
                source.f32277a = c8534b.m36884b();
                C8535C.m36891b(c8534b);
            }
            j10 -= j11;
        }
        this.f32294b.setInput(AbstractC3248h.m12585a(), 0, 0);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C8553l(InterfaceC8537E sink, Deflater deflater) {
        this(AbstractC8560s.m37039c(sink), deflater);
        Intrinsics.checkNotNullParameter(sink, "sink");
        Intrinsics.checkNotNullParameter(deflater, "deflater");
    }
}
