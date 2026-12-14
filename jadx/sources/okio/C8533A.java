package okio;

import com.google.android.gms.common.api.Api;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;
import p323aa.AbstractC3241a;
import p323aa.AbstractC3244d;

/* JADX INFO: renamed from: okio.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8533A implements InterfaceC8551j {

    /* JADX INFO: renamed from: a */
    public final InterfaceC8538F f32246a;

    /* JADX INFO: renamed from: b */
    public final C8549h f32247b;

    /* JADX INFO: renamed from: c */
    public boolean f32248c;

    public C8533A(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.f32246a = source;
        this.f32247b = new C8549h();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: C */
    public InputStream mo36853C() {
        return new a();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: E1 */
    public long mo36854E1() throws EOFException {
        mo36882y1(1L);
        int i10 = 0;
        while (true) {
            int i11 = i10 + 1;
            if (!mo36861X0(i11)) {
                break;
            }
            byte bM36950F = this.f32247b.m36950F(i10);
            if ((bM36950F < 48 || bM36950F > 57) && ((bM36950F < 97 || bM36950F > 102) && (bM36950F < 65 || bM36950F > 70))) {
                if (i10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected leading [0-9a-fA-F] character but was 0x");
                String string = Integer.toString(bM36950F, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            i10 = i11;
        }
        return this.f32247b.mo36854E1();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: G0 */
    public boolean mo36855G0(long j10, C8552k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36877o(j10, bytes, 0, bytes.m37013x());
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: G1 */
    public int mo36856G1(C8563v options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        do {
            int iM12570j = AbstractC3241a.m12570j(this.f32247b, options, true);
            if (iM12570j != -2) {
                if (iM12570j == -1) {
                    return -1;
                }
                this.f32247b.skip(options.m37062i()[iM12570j].m37013x());
                return iM12570j;
            }
        } while (this.f32246a.read(this.f32247b, 8192L) != -1);
        return -1;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: H0 */
    public String mo36857H0(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        this.f32247b.mo36961P0(this.f32246a);
        return this.f32247b.mo36857H0(charset);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: J */
    public C8549h mo36858J() {
        return this.f32247b;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: K */
    public C8552k mo36859K(long j10) throws EOFException {
        mo36882y1(j10);
        return this.f32247b.mo36859K(j10);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: R0 */
    public C8552k mo36860R0() {
        this.f32247b.mo36961P0(this.f32246a);
        return this.f32247b.mo36860R0();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: X0 */
    public boolean mo36861X0(long j10) {
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        while (this.f32247b.size() < j10) {
            if (this.f32246a.read(this.f32247b, 8192L) == -1) {
                return false;
            }
        }
        return true;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: Y */
    public byte[] mo36862Y() {
        this.f32247b.mo36961P0(this.f32246a);
        return this.f32247b.mo36862Y();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: Z */
    public long mo36863Z(C8552k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36868h(bytes, 0L);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: b0 */
    public boolean mo36864b0() {
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        return this.f32247b.mo36864b0() && this.f32246a.read(this.f32247b, 8192L) == -1;
    }

    /* JADX INFO: renamed from: c */
    public long m36865c(byte b10) {
        return m36867g(b10, 0L, Long.MAX_VALUE);
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws EOFException {
        if (this.f32248c) {
            return;
        }
        this.f32248c = true;
        this.f32246a.close();
        this.f32247b.m36982h();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: e1 */
    public String mo36866e1() {
        return mo36878o0(Long.MAX_VALUE);
    }

    /* JADX INFO: renamed from: g */
    public long m36867g(byte b10, long j10, long j11) {
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        long jMax = j10;
        while (jMax < j11) {
            byte b11 = b10;
            long j12 = j11;
            long jM36968U = this.f32247b.m36968U(b11, jMax, j12);
            if (jM36968U != -1) {
                return jM36968U;
            }
            long size = this.f32247b.size();
            if (size >= j12 || this.f32246a.read(this.f32247b, 8192L) == -1) {
                break;
            }
            jMax = Math.max(jMax, size);
            b10 = b11;
            j11 = j12;
        }
        return -1L;
    }

    /* JADX INFO: renamed from: h */
    public long m36868h(C8552k bytes, long j10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36870i(bytes, j10, Long.MAX_VALUE);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: h1 */
    public byte[] mo36869h1(long j10) throws EOFException {
        mo36882y1(j10);
        return this.f32247b.mo36869h1(j10);
    }

    /* JADX INFO: renamed from: i */
    public long m36870i(C8552k bytes, long j10, long j11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return AbstractC3244d.m12579b(this, bytes, 0, 0, j10, j11, 6, null);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: i0 */
    public void mo36871i0(C8549h sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            mo36882y1(j10);
            this.f32247b.mo36871i0(sink, j10);
        } catch (EOFException e10) {
            sink.mo36961P0(this.f32247b);
            throw e10;
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return !this.f32248c;
    }

    /* JADX INFO: renamed from: j */
    public long m36872j(C8552k targetBytes, long j10) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        while (true) {
            long jM36973Y0 = this.f32247b.m36973Y0(targetBytes, j10);
            if (jM36973Y0 != -1) {
                return jM36973Y0;
            }
            long size = this.f32247b.size();
            if (this.f32246a.read(this.f32247b, 8192L) == -1) {
                return -1L;
            }
            j10 = Math.max(j10, size);
        }
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: k0 */
    public long mo36873k0(C8552k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m36872j(targetBytes, 0L);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: l */
    public C8549h mo36874l() {
        return this.f32247b;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: l1 */
    public String mo36875l1() {
        this.f32247b.mo36961P0(this.f32246a);
        return this.f32247b.mo36875l1();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: m0 */
    public long mo36876m0() throws EOFException {
        mo36882y1(1L);
        long j10 = 0;
        while (true) {
            long j11 = j10 + 1;
            if (!mo36861X0(j11)) {
                break;
            }
            byte bM36950F = this.f32247b.m36950F(j10);
            if ((bM36950F < 48 || bM36950F > 57) && !(j10 == 0 && bM36950F == 45)) {
                if (j10 != 0) {
                    break;
                }
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Expected a digit or '-' but was 0x");
                String string = Integer.toString(bM36950F, CharsKt.checkRadix(16));
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                sb2.append(string);
                throw new NumberFormatException(sb2.toString());
            }
            j10 = j11;
        }
        return this.f32247b.mo36876m0();
    }

    /* JADX INFO: renamed from: o */
    public boolean m36877o(long j10, C8552k bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        return i11 >= 0 && j10 >= 0 && i10 >= 0 && i10 + i11 <= bytes.m37013x() && (i11 == 0 || AbstractC3244d.m12578a(this, bytes, i10, i11, j10, j10 + 1) != -1);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: o0 */
    public String mo36878o0(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 == Long.MAX_VALUE ? Long.MAX_VALUE : j10 + 1;
        long jM36867g = m36867g((byte) 10, 0L, j11);
        if (jM36867g != -1) {
            return AbstractC3241a.m12569i(this.f32247b, jM36867g);
        }
        if (j11 < Long.MAX_VALUE && mo36861X0(j11) && this.f32247b.m36950F(j11 - 1) == 13 && mo36861X0(j11 + 1) && this.f32247b.m36950F(j11) == 10) {
            return AbstractC3241a.m12569i(this.f32247b, j11);
        }
        C8549h c8549h = new C8549h();
        C8549h c8549h2 = this.f32247b;
        c8549h2.m36990v(c8549h, 0L, Math.min(32, c8549h2.size()));
        throw new EOFException("\\n not found: limit=" + Math.min(this.f32247b.size(), j10) + " content=" + c8549h.mo36860R0().mo36901m() + (char) 8230);
    }

    /* JADX INFO: renamed from: p */
    public int m36879p() throws EOFException {
        mo36882y1(4L);
        return this.f32247b.m36985m1();
    }

    @Override // okio.InterfaceC8551j
    public InterfaceC8551j peek() {
        return AbstractC8560s.m37040d(new C8565x(this));
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        if (this.f32247b.size() == 0) {
            if (j10 == 0) {
                return 0L;
            }
            if (this.f32246a.read(this.f32247b, 8192L) == -1) {
                return -1L;
            }
        }
        return this.f32247b.read(sink, Math.min(j10, this.f32247b.size()));
    }

    @Override // okio.InterfaceC8551j
    public byte readByte() throws EOFException {
        mo36882y1(1L);
        return this.f32247b.readByte();
    }

    @Override // okio.InterfaceC8551j
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        try {
            mo36882y1(sink.length);
            this.f32247b.readFully(sink);
        } catch (EOFException e10) {
            int i10 = 0;
            while (this.f32247b.size() > 0) {
                C8549h c8549h = this.f32247b;
                int i11 = c8549h.read(sink, i10, (int) c8549h.size());
                if (i11 == -1) {
                    throw new AssertionError();
                }
                i10 += i11;
            }
            throw e10;
        }
    }

    @Override // okio.InterfaceC8551j
    public int readInt() throws EOFException {
        mo36882y1(4L);
        return this.f32247b.readInt();
    }

    @Override // okio.InterfaceC8551j
    public long readLong() throws EOFException {
        mo36882y1(8L);
        return this.f32247b.readLong();
    }

    @Override // okio.InterfaceC8551j
    public short readShort() throws EOFException {
        mo36882y1(2L);
        return this.f32247b.readShort();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: s1 */
    public long mo36880s1(InterfaceC8537E sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long j10 = 0;
        while (this.f32246a.read(this.f32247b, 8192L) != -1) {
            long jM36986o = this.f32247b.m36986o();
            if (jM36986o > 0) {
                j10 += jM36986o;
                sink.write(this.f32247b, jM36986o);
            }
        }
        if (this.f32247b.size() <= 0) {
            return j10;
        }
        long size = j10 + this.f32247b.size();
        C8549h c8549h = this.f32247b;
        sink.write(c8549h, c8549h.size());
        return size;
    }

    @Override // okio.InterfaceC8551j
    public void skip(long j10) throws EOFException {
        if (this.f32248c) {
            throw new IllegalStateException("closed");
        }
        while (j10 > 0) {
            if (this.f32247b.size() == 0 && this.f32246a.read(this.f32247b, 8192L) == -1) {
                throw new EOFException();
            }
            long jMin = Math.min(j10, this.f32247b.size());
            this.f32247b.skip(jMin);
            j10 -= jMin;
        }
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return this.f32246a.timeout();
    }

    public String toString() {
        return "buffer(" + this.f32246a + ')';
    }

    /* JADX INFO: renamed from: v */
    public short m36881v() throws EOFException {
        mo36882y1(2L);
        return this.f32247b.m36989q1();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: y1 */
    public void mo36882y1(long j10) throws EOFException {
        if (!mo36861X0(j10)) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: okio.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends InputStream {
        a() {
        }

        @Override // java.io.InputStream
        public int available() throws IOException {
            C8533A c8533a = C8533A.this;
            if (c8533a.f32248c) {
                throw new IOException("closed");
            }
            return (int) Math.min(c8533a.f32247b.size(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws EOFException {
            C8533A.this.close();
        }

        @Override // java.io.InputStream
        public int read() throws IOException {
            C8533A c8533a = C8533A.this;
            if (c8533a.f32248c) {
                throw new IOException("closed");
            }
            if (c8533a.f32247b.size() == 0) {
                C8533A c8533a2 = C8533A.this;
                if (c8533a2.f32246a.read(c8533a2.f32247b, 8192L) == -1) {
                    return -1;
                }
            }
            return C8533A.this.f32247b.readByte() & 255;
        }

        public String toString() {
            return C8533A.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public long transferTo(OutputStream out) throws IOException {
            Intrinsics.checkNotNullParameter(out, "out");
            if (C8533A.this.f32248c) {
                throw new IOException("closed");
            }
            long size = 0;
            while (true) {
                if (C8533A.this.f32247b.size() == 0) {
                    C8533A c8533a = C8533A.this;
                    if (c8533a.f32246a.read(c8533a.f32247b, 8192L) == -1) {
                        return size;
                    }
                }
                size += C8533A.this.f32247b.size();
                C8549h.m36942a2(C8533A.this.f32247b, out, 0L, 2, null);
            }
        }

        @Override // java.io.InputStream
        public int read(byte[] data, int i10, int i11) throws IOException {
            Intrinsics.checkNotNullParameter(data, "data");
            if (!C8533A.this.f32248c) {
                AbstractC8546e.m36922b(data.length, i10, i11);
                if (C8533A.this.f32247b.size() == 0) {
                    C8533A c8533a = C8533A.this;
                    if (c8533a.f32246a.read(c8533a.f32247b, 8192L) == -1) {
                        return -1;
                    }
                }
                return C8533A.this.f32247b.read(data, i10, i11);
            }
            throw new IOException("closed");
        }
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (this.f32247b.size() == 0 && this.f32246a.read(this.f32247b, 8192L) == -1) {
            return -1;
        }
        return this.f32247b.read(sink);
    }
}
