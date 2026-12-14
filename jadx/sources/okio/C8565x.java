package okio;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: okio.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8565x implements InterfaceC8538F {

    /* JADX INFO: renamed from: a */
    private final InterfaceC8551j f32313a;

    /* JADX INFO: renamed from: b */
    private final C8549h f32314b;

    /* JADX INFO: renamed from: c */
    private C8534B f32315c;

    /* JADX INFO: renamed from: d */
    private int f32316d;

    /* JADX INFO: renamed from: e */
    private boolean f32317e;

    /* JADX INFO: renamed from: f */
    private long f32318f;

    public C8565x(InterfaceC8551j upstream) {
        Intrinsics.checkNotNullParameter(upstream, "upstream");
        this.f32313a = upstream;
        C8549h c8549hMo36874l = upstream.mo36874l();
        this.f32314b = c8549hMo36874l;
        C8534B c8534b = c8549hMo36874l.f32277a;
        this.f32315c = c8534b;
        this.f32316d = c8534b != null ? c8534b.f32252b : -1;
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f32317e = true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0020, code lost:
    
        if (r3 == r4.f32252b) goto L15;
     */
    @Override // okio.InterfaceC8538F
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public long read(C8549h sink, long j10) {
        C8534B c8534b;
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f32317e) {
            throw new IllegalStateException("closed");
        }
        C8534B c8534b2 = this.f32315c;
        if (c8534b2 != null) {
            C8534B c8534b3 = this.f32314b.f32277a;
            if (c8534b2 == c8534b3) {
                int i10 = this.f32316d;
                Intrinsics.m34619d(c8534b3);
            }
            throw new IllegalStateException("Peek source is invalid because upstream source was used");
        }
        if (j10 == 0) {
            return 0L;
        }
        if (!this.f32313a.mo36861X0(this.f32318f + 1)) {
            return -1L;
        }
        if (this.f32315c == null && (c8534b = this.f32314b.f32277a) != null) {
            this.f32315c = c8534b;
            Intrinsics.m34619d(c8534b);
            this.f32316d = c8534b.f32252b;
        }
        long jMin = Math.min(j10, this.f32314b.size() - this.f32318f);
        this.f32314b.m36990v(sink, this.f32318f, jMin);
        this.f32318f += jMin;
        return jMin;
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.f32313a.timeout();
    }
}
