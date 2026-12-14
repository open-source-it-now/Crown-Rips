package okio;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.api.Api;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.nio.ByteBuffer;
import java.nio.channels.ByteChannel;
import java.nio.charset.Charset;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import p323aa.AbstractC3241a;

/* JADX INFO: renamed from: okio.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8549h implements InterfaceC8551j, InterfaceC8550i, Cloneable, ByteChannel {

    /* JADX INFO: renamed from: a */
    public C8534B f32277a;

    /* JADX INFO: renamed from: b */
    private long f32278b;

    /* JADX INFO: renamed from: okio.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Closeable {

        /* JADX INFO: renamed from: a */
        public C8549h f32279a;

        /* JADX INFO: renamed from: b */
        public boolean f32280b;

        /* JADX INFO: renamed from: c */
        private C8534B f32281c;

        /* JADX INFO: renamed from: e */
        public byte[] f32283e;

        /* JADX INFO: renamed from: d */
        public long f32282d = -1;

        /* JADX INFO: renamed from: f */
        public int f32284f = -1;

        /* JADX INFO: renamed from: i */
        public int f32285i = -1;

        /* JADX INFO: renamed from: c */
        public final long m36993c(int i10) {
            if (i10 <= 0) {
                throw new IllegalArgumentException(("minByteCount <= 0: " + i10).toString());
            }
            if (i10 > 8192) {
                throw new IllegalArgumentException(("minByteCount > Segment.SIZE: " + i10).toString());
            }
            C8549h c8549h = this.f32279a;
            if (c8549h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f32280b) {
                throw new IllegalStateException("expandBuffer() only permitted for read/write buffers");
            }
            long size = c8549h.size();
            C8534B c8534bM36956M1 = c8549h.m36956M1(i10);
            int i11 = 8192 - c8534bM36956M1.f32253c;
            c8534bM36956M1.f32253c = 8192;
            long j10 = i11;
            c8549h.m36953J1(size + j10);
            m36998o(c8534bM36956M1);
            this.f32282d = size;
            this.f32283e = c8534bM36956M1.f32251a;
            this.f32284f = 8192 - i11;
            this.f32285i = 8192;
            return j10;
        }

        @Override // java.io.Closeable, java.lang.AutoCloseable
        public void close() {
            if (this.f32279a == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            this.f32279a = null;
            m36998o(null);
            this.f32282d = -1L;
            this.f32283e = null;
            this.f32284f = -1;
            this.f32285i = -1;
        }

        /* JADX INFO: renamed from: g */
        public final C8534B m36994g() {
            return this.f32281c;
        }

        /* JADX INFO: renamed from: h */
        public final int m36995h() {
            long j10 = this.f32282d;
            C8549h c8549h = this.f32279a;
            Intrinsics.m34619d(c8549h);
            if (j10 == c8549h.size()) {
                throw new IllegalStateException("no more bytes");
            }
            long j11 = this.f32282d;
            return m36997j(j11 == -1 ? 0L : j11 + ((long) (this.f32285i - this.f32284f)));
        }

        /* JADX INFO: renamed from: i */
        public final long m36996i(long j10) {
            C8549h c8549h = this.f32279a;
            if (c8549h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (!this.f32280b) {
                throw new IllegalStateException("resizeBuffer() only permitted for read/write buffers");
            }
            long size = c8549h.size();
            if (j10 <= size) {
                if (j10 < 0) {
                    throw new IllegalArgumentException(("newSize < 0: " + j10).toString());
                }
                long j11 = size - j10;
                while (j11 > 0) {
                    C8534B c8534b = c8549h.f32277a;
                    Intrinsics.m34619d(c8534b);
                    C8534B c8534b2 = c8534b.f32257g;
                    Intrinsics.m34619d(c8534b2);
                    int i10 = c8534b2.f32253c;
                    long j12 = i10 - c8534b2.f32252b;
                    if (j12 > j11) {
                        c8534b2.f32253c = i10 - ((int) j11);
                        break;
                    }
                    c8549h.f32277a = c8534b2.m36884b();
                    C8535C.m36891b(c8534b2);
                    j11 -= j12;
                }
                m36998o(null);
                this.f32282d = j10;
                this.f32283e = null;
                this.f32284f = -1;
                this.f32285i = -1;
            } else if (j10 > size) {
                long j13 = j10 - size;
                boolean z10 = true;
                while (j13 > 0) {
                    C8534B c8534bM36956M1 = c8549h.m36956M1(1);
                    int iMin = (int) Math.min(j13, 8192 - c8534bM36956M1.f32253c);
                    c8534bM36956M1.f32253c += iMin;
                    j13 -= (long) iMin;
                    if (z10) {
                        m36998o(c8534bM36956M1);
                        this.f32282d = size;
                        this.f32283e = c8534bM36956M1.f32251a;
                        int i11 = c8534bM36956M1.f32253c;
                        this.f32284f = i11 - iMin;
                        this.f32285i = i11;
                        z10 = false;
                    }
                }
            }
            c8549h.m36953J1(j10);
            return size;
        }

        /* JADX INFO: renamed from: j */
        public final int m36997j(long j10) {
            C8534B c8534bM36885c;
            C8549h c8549h = this.f32279a;
            if (c8549h == null) {
                throw new IllegalStateException("not attached to a buffer");
            }
            if (j10 < -1 || j10 > c8549h.size()) {
                throw new ArrayIndexOutOfBoundsException("offset=" + j10 + " > size=" + c8549h.size());
            }
            if (j10 == -1 || j10 == c8549h.size()) {
                m36998o(null);
                this.f32282d = j10;
                this.f32283e = null;
                this.f32284f = -1;
                this.f32285i = -1;
                return -1;
            }
            long size = c8549h.size();
            C8534B c8534bM36994g = c8549h.f32277a;
            long j11 = 0;
            if (m36994g() != null) {
                long j12 = this.f32282d;
                int i10 = this.f32284f;
                C8534B c8534bM36994g2 = m36994g();
                Intrinsics.m34619d(c8534bM36994g2);
                long j13 = j12 - ((long) (i10 - c8534bM36994g2.f32252b));
                if (j13 > j10) {
                    c8534bM36885c = c8534bM36994g;
                    c8534bM36994g = m36994g();
                    size = j13;
                } else {
                    c8534bM36885c = m36994g();
                    j11 = j13;
                }
            } else {
                c8534bM36885c = c8534bM36994g;
            }
            if (size - j10 > j10 - j11) {
                while (true) {
                    Intrinsics.m34619d(c8534bM36885c);
                    int i11 = c8534bM36885c.f32253c;
                    int i12 = c8534bM36885c.f32252b;
                    if (j10 < ((long) (i11 - i12)) + j11) {
                        break;
                    }
                    j11 += (long) (i11 - i12);
                    c8534bM36885c = c8534bM36885c.f32256f;
                }
            } else {
                while (size > j10) {
                    Intrinsics.m34619d(c8534bM36994g);
                    c8534bM36994g = c8534bM36994g.f32257g;
                    Intrinsics.m34619d(c8534bM36994g);
                    size -= (long) (c8534bM36994g.f32253c - c8534bM36994g.f32252b);
                }
                j11 = size;
                c8534bM36885c = c8534bM36994g;
            }
            if (this.f32280b) {
                Intrinsics.m34619d(c8534bM36885c);
                if (c8534bM36885c.f32254d) {
                    C8534B c8534bM36888f = c8534bM36885c.m36888f();
                    if (c8549h.f32277a == c8534bM36885c) {
                        c8549h.f32277a = c8534bM36888f;
                    }
                    c8534bM36885c = c8534bM36885c.m36885c(c8534bM36888f);
                    C8534B c8534b = c8534bM36885c.f32257g;
                    Intrinsics.m34619d(c8534b);
                    c8534b.m36884b();
                }
            }
            m36998o(c8534bM36885c);
            this.f32282d = j10;
            Intrinsics.m34619d(c8534bM36885c);
            this.f32283e = c8534bM36885c.f32251a;
            int i13 = c8534bM36885c.f32252b + ((int) (j10 - j11));
            this.f32284f = i13;
            int i14 = c8534bM36885c.f32253c;
            this.f32285i = i14;
            return i14 - i13;
        }

        /* JADX INFO: renamed from: o */
        public final void m36998o(C8534B c8534b) {
            this.f32281c = c8534b;
        }
    }

    /* JADX INFO: renamed from: okio.h$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends OutputStream {
        c() {
        }

        public String toString() {
            return C8549h.this + ".outputStream()";
        }

        @Override // java.io.OutputStream
        public void write(int i10) {
            C8549h.this.writeByte(i10);
        }

        @Override // java.io.OutputStream
        public void write(byte[] data, int i10, int i11) {
            Intrinsics.checkNotNullParameter(data, "data");
            C8549h.this.write(data, i10, i11);
        }

        @Override // java.io.OutputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }

        @Override // java.io.OutputStream, java.io.Flushable
        public void flush() {
        }
    }

    /* JADX INFO: renamed from: a2 */
    public static /* synthetic */ C8549h m36942a2(C8549h c8549h, OutputStream outputStream, long j10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            j10 = c8549h.f32278b;
        }
        return c8549h.m36975Z1(outputStream, j10);
    }

    /* JADX INFO: renamed from: k1 */
    public static /* synthetic */ a m36943k1(C8549h c8549h, a aVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            aVar = AbstractC8546e.m36924d();
        }
        return c8549h.m36981g1(aVar);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: C */
    public InputStream mo36853C() {
        return new b();
    }

    /* JADX INFO: renamed from: C0 */
    public long m36948C0(C8552k bytes, long j10, long j11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return AbstractC3241a.m12563c(this, bytes, j10, j11, 0, 0, 24, null);
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: C1 */
    public OutputStream mo36949C1() {
        return new c();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: E1 */
    public long mo36854E1() throws EOFException {
        int i10;
        if (size() == 0) {
            throw new EOFException();
        }
        int i11 = 0;
        boolean z10 = false;
        long j10 = 0;
        do {
            C8534B c8534b = this.f32277a;
            Intrinsics.m34619d(c8534b);
            byte[] bArr = c8534b.f32251a;
            int i12 = c8534b.f32252b;
            int i13 = c8534b.f32253c;
            while (i12 < i13) {
                byte b10 = bArr[i12];
                if (b10 >= 48 && b10 <= 57) {
                    i10 = b10 - 48;
                } else if (b10 >= 97 && b10 <= 102) {
                    i10 = b10 - 87;
                } else {
                    if (b10 < 65 || b10 > 70) {
                        if (i11 != 0) {
                            z10 = true;
                            break;
                        }
                        throw new NumberFormatException("Expected leading [0-9a-fA-F] character but was 0x" + AbstractC8546e.m36930j(b10));
                    }
                    i10 = b10 - 55;
                }
                if (((-1152921504606846976L) & j10) != 0) {
                    throw new NumberFormatException("Number too large: " + new C8549h().mo36963Q0(j10).writeByte(b10).mo36875l1());
                }
                j10 = (j10 << 4) | ((long) i10);
                i12++;
                i11++;
            }
            if (i12 == i13) {
                this.f32277a = c8534b.m36884b();
                C8535C.m36891b(c8534b);
            } else {
                c8534b.f32252b = i12;
            }
            if (z10) {
                break;
            }
        } while (this.f32277a != null);
        m36953J1(size() - ((long) i11));
        return j10;
    }

    /* JADX INFO: renamed from: F */
    public final byte m36950F(long j10) {
        AbstractC8546e.m36922b(size(), j10, 1L);
        C8534B c8534b = this.f32277a;
        if (c8534b == null) {
            Intrinsics.m34619d(null);
            throw null;
        }
        if (size() - j10 < j10) {
            long size = size();
            while (size > j10) {
                c8534b = c8534b.f32257g;
                Intrinsics.m34619d(c8534b);
                size -= (long) (c8534b.f32253c - c8534b.f32252b);
            }
            Intrinsics.m34619d(c8534b);
            return c8534b.f32251a[(int) ((((long) c8534b.f32252b) + j10) - size)];
        }
        long j11 = 0;
        while (true) {
            long j12 = ((long) (c8534b.f32253c - c8534b.f32252b)) + j11;
            if (j12 > j10) {
                Intrinsics.m34619d(c8534b);
                return c8534b.f32251a[(int) ((((long) c8534b.f32252b) + j10) - j11)];
            }
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            j11 = j12;
        }
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: G0 */
    public boolean mo36855G0(long j10, C8552k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36980f1(j10, bytes, 0, bytes.m37013x());
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: G1 */
    public int mo36856G1(C8563v options) throws EOFException {
        Intrinsics.checkNotNullParameter(options, "options");
        int iM12571k = AbstractC3241a.m12571k(this, options, false, 2, null);
        if (iM12571k == -1) {
            return -1;
        }
        skip(options.m37062i()[iM12571k].m37013x());
        return iM12571k;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: H0 */
    public String mo36857H0(Charset charset) {
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m36991v1(this.f32278b, charset);
    }

    /* JADX INFO: renamed from: H1 */
    public final a m36951H1(a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return AbstractC3241a.m12565e(this, unsafeCursor);
    }

    /* JADX INFO: renamed from: I1 */
    public String m36952I1(long j10) throws EOFException {
        return m36991v1(j10, Charsets.UTF_8);
    }

    /* JADX INFO: renamed from: J1 */
    public final void m36953J1(long j10) {
        this.f32278b = j10;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: K */
    public C8552k mo36859K(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        if (j10 < 4096) {
            return new C8552k(mo36869h1(j10));
        }
        C8552k c8552kM36955L1 = m36955L1((int) j10);
        skip(j10);
        return c8552kM36955L1;
    }

    /* JADX INFO: renamed from: K1 */
    public final C8552k m36954K1() {
        if (size() <= 2147483647L) {
            return m36955L1((int) size());
        }
        throw new IllegalStateException(("size > Int.MAX_VALUE: " + size()).toString());
    }

    /* JADX INFO: renamed from: L1 */
    public final C8552k m36955L1(int i10) {
        if (i10 == 0) {
            return C8552k.f32289e;
        }
        AbstractC8546e.m36922b(size(), 0L, i10);
        C8534B c8534b = this.f32277a;
        int i11 = 0;
        int i12 = 0;
        int i13 = 0;
        while (i12 < i10) {
            Intrinsics.m34619d(c8534b);
            int i14 = c8534b.f32253c;
            int i15 = c8534b.f32252b;
            if (i14 == i15) {
                throw new AssertionError("s.limit == s.pos");
            }
            i12 += i14 - i15;
            i13++;
            c8534b = c8534b.f32256f;
        }
        byte[][] bArr = new byte[i13][];
        int[] iArr = new int[i13 * 2];
        C8534B c8534b2 = this.f32277a;
        int i16 = 0;
        while (i11 < i10) {
            Intrinsics.m34619d(c8534b2);
            bArr[i16] = c8534b2.f32251a;
            i11 += c8534b2.f32253c - c8534b2.f32252b;
            iArr[i16] = Math.min(i11, i10);
            iArr[i16 + i13] = c8534b2.f32252b;
            c8534b2.f32254d = true;
            i16++;
            c8534b2 = c8534b2.f32256f;
        }
        return new C8536D(bArr, iArr);
    }

    /* JADX INFO: renamed from: M1 */
    public final C8534B m36956M1(int i10) {
        if (i10 < 1 || i10 > 8192) {
            throw new IllegalArgumentException("unexpected capacity");
        }
        C8534B c8534b = this.f32277a;
        if (c8534b != null) {
            Intrinsics.m34619d(c8534b);
            C8534B c8534b2 = c8534b.f32257g;
            Intrinsics.m34619d(c8534b2);
            return (c8534b2.f32253c + i10 > 8192 || !c8534b2.f32255e) ? c8534b2.m36885c(C8535C.m36892c()) : c8534b2;
        }
        C8534B c8534bM36892c = C8535C.m36892c();
        this.f32277a = c8534bM36892c;
        c8534bM36892c.f32257g = c8534bM36892c;
        c8534bM36892c.f32256f = c8534bM36892c;
        return c8534bM36892c;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: N1, reason: merged with bridge method [inline-methods] */
    public C8549h mo36988p1(C8552k byteString) {
        Intrinsics.checkNotNullParameter(byteString, "byteString");
        byteString.mo36895D(this, 0, byteString.m37013x());
        return this;
    }

    /* JADX INFO: renamed from: O1 */
    public C8549h m36960O1(InterfaceC8538F source, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(source, "source");
        while (j10 > 0) {
            long j11 = source.read(this, j10);
            if (j11 == -1) {
                throw new EOFException();
            }
            j10 -= j11;
        }
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: P0 */
    public long mo36961P0(InterfaceC8538F source) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = 0;
        while (true) {
            long j11 = source.read(this, 8192L);
            if (j11 == -1) {
                return j10;
            }
            j10 += j11;
        }
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: P1, reason: merged with bridge method [inline-methods] */
    public C8549h write(byte[] source) {
        Intrinsics.checkNotNullParameter(source, "source");
        return write(source, 0, source.length);
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: Q1, reason: merged with bridge method [inline-methods] */
    public C8549h write(byte[] source, int i10, int i11) {
        Intrinsics.checkNotNullParameter(source, "source");
        long j10 = i11;
        AbstractC8546e.m36922b(source.length, i10, j10);
        int i12 = i11 + i10;
        while (i10 < i12) {
            C8534B c8534bM36956M1 = m36956M1(1);
            int iMin = Math.min(i12 - i10, 8192 - c8534bM36956M1.f32253c);
            int i13 = i10 + iMin;
            AbstractC7967j.m34409e(source, c8534bM36956M1.f32251a, c8534bM36956M1.f32253c, i10, i13);
            c8534bM36956M1.f32253c += iMin;
            i10 = i13;
        }
        m36953J1(size() + j10);
        return this;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: R0 */
    public C8552k mo36860R0() {
        return mo36859K(size());
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: R1, reason: merged with bridge method [inline-methods] */
    public C8549h writeByte(int i10) {
        C8534B c8534bM36956M1 = m36956M1(1);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i11 = c8534bM36956M1.f32253c;
        c8534bM36956M1.f32253c = i11 + 1;
        bArr[i11] = (byte) i10;
        m36953J1(size() + 1);
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: S1, reason: merged with bridge method [inline-methods] */
    public C8549h mo36945A1(long j10) {
        boolean z10;
        if (j10 == 0) {
            return writeByte(48);
        }
        if (j10 < 0) {
            j10 = -j10;
            if (j10 < 0) {
                return mo36947B0("-9223372036854775808");
            }
            z10 = true;
        } else {
            z10 = false;
        }
        int iM12566f = AbstractC3241a.m12566f(j10);
        if (z10) {
            iM12566f++;
        }
        C8534B c8534bM36956M1 = m36956M1(iM12566f);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i10 = c8534bM36956M1.f32253c + iM12566f;
        while (j10 != 0) {
            long j11 = 10;
            i10--;
            bArr[i10] = AbstractC3241a.m12567g()[(int) (j10 % j11)];
            j10 /= j11;
        }
        if (z10) {
            bArr[i10 - 1] = 45;
        }
        c8534bM36956M1.f32253c += iM12566f;
        m36953J1(size() + ((long) iM12566f));
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: T1, reason: merged with bridge method [inline-methods] */
    public C8549h mo36963Q0(long j10) {
        if (j10 == 0) {
            return writeByte(48);
        }
        long j11 = (j10 >>> 1) | j10;
        long j12 = j11 | (j11 >>> 2);
        long j13 = j12 | (j12 >>> 4);
        long j14 = j13 | (j13 >>> 8);
        long j15 = j14 | (j14 >>> 16);
        long j16 = j15 | (j15 >>> 32);
        long j17 = j16 - ((j16 >>> 1) & 6148914691236517205L);
        long j18 = ((j17 >>> 2) & 3689348814741910323L) + (j17 & 3689348814741910323L);
        long j19 = ((j18 >>> 4) + j18) & 1085102592571150095L;
        long j20 = j19 + (j19 >>> 8);
        long j21 = j20 + (j20 >>> 16);
        int i10 = (int) ((((j21 & 63) + ((j21 >>> 32) & 63)) + ((long) 3)) / ((long) 4));
        C8534B c8534bM36956M1 = m36956M1(i10);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i11 = c8534bM36956M1.f32253c;
        for (int i12 = (i11 + i10) - 1; i12 >= i11; i12--) {
            bArr[i12] = AbstractC3241a.m12567g()[(int) (15 & j10)];
            j10 >>>= 4;
        }
        c8534bM36956M1.f32253c += i10;
        m36953J1(size() + ((long) i10));
        return this;
    }

    /* JADX INFO: renamed from: U */
    public long m36968U(byte b10, long j10, long j11) {
        C8534B c8534b;
        int i10;
        long size = 0;
        if (0 > j10 || j10 > j11) {
            throw new IllegalArgumentException(("size=" + size() + " fromIndex=" + j10 + " toIndex=" + j11).toString());
        }
        if (j11 > size()) {
            j11 = size();
        }
        if (j10 == j11 || (c8534b = this.f32277a) == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                c8534b = c8534b.f32257g;
                Intrinsics.m34619d(c8534b);
                size -= (long) (c8534b.f32253c - c8534b.f32252b);
            }
            while (size < j11) {
                byte[] bArr = c8534b.f32251a;
                int iMin = (int) Math.min(c8534b.f32253c, (((long) c8534b.f32252b) + j11) - size);
                i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
                while (i10 < iMin) {
                    if (bArr[i10] != b10) {
                        i10++;
                    }
                }
                size += (long) (c8534b.f32253c - c8534b.f32252b);
                c8534b = c8534b.f32256f;
                Intrinsics.m34619d(c8534b);
                j10 = size;
            }
            return -1L;
        }
        while (true) {
            long j12 = ((long) (c8534b.f32253c - c8534b.f32252b)) + size;
            if (j12 > j10) {
                break;
            }
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            size = j12;
        }
        while (size < j11) {
            byte[] bArr2 = c8534b.f32251a;
            int iMin2 = (int) Math.min(c8534b.f32253c, (((long) c8534b.f32252b) + j11) - size);
            i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
            while (i10 < iMin2) {
                if (bArr2[i10] != b10) {
                    i10++;
                }
            }
            size += (long) (c8534b.f32253c - c8534b.f32252b);
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            j10 = size;
        }
        return -1L;
        return ((long) (i10 - c8534b.f32252b)) + size;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: U1, reason: merged with bridge method [inline-methods] */
    public C8549h writeInt(int i10) {
        C8534B c8534bM36956M1 = m36956M1(4);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i11 = c8534bM36956M1.f32253c;
        bArr[i11] = (byte) ((i10 >>> 24) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[i11 + 1] = (byte) ((i10 >>> 16) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[i11 + 2] = (byte) ((i10 >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[i11 + 3] = (byte) (i10 & JfifUtil.MARKER_FIRST_BYTE);
        c8534bM36956M1.f32253c = i11 + 4;
        m36953J1(size() + 4);
        return this;
    }

    /* JADX INFO: renamed from: V1 */
    public C8549h m36970V1(long j10) {
        C8534B c8534bM36956M1 = m36956M1(8);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i10 = c8534bM36956M1.f32253c;
        bArr[i10] = (byte) ((j10 >>> 56) & 255);
        bArr[i10 + 1] = (byte) ((j10 >>> 48) & 255);
        bArr[i10 + 2] = (byte) ((j10 >>> 40) & 255);
        bArr[i10 + 3] = (byte) ((j10 >>> 32) & 255);
        bArr[i10 + 4] = (byte) ((j10 >>> 24) & 255);
        bArr[i10 + 5] = (byte) ((j10 >>> 16) & 255);
        bArr[i10 + 6] = (byte) ((j10 >>> 8) & 255);
        bArr[i10 + 7] = (byte) (j10 & 255);
        c8534bM36956M1.f32253c = i10 + 8;
        m36953J1(size() + 8);
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: W1, reason: merged with bridge method [inline-methods] */
    public C8549h writeShort(int i10) {
        C8534B c8534bM36956M1 = m36956M1(2);
        byte[] bArr = c8534bM36956M1.f32251a;
        int i11 = c8534bM36956M1.f32253c;
        bArr[i11] = (byte) ((i10 >>> 8) & JfifUtil.MARKER_FIRST_BYTE);
        bArr[i11 + 1] = (byte) (i10 & JfifUtil.MARKER_FIRST_BYTE);
        c8534bM36956M1.f32253c = i11 + 2;
        m36953J1(size() + 2);
        return this;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: X0 */
    public boolean mo36861X0(long j10) {
        return this.f32278b >= j10;
    }

    /* JADX INFO: renamed from: X1 */
    public C8549h m36972X1(String string, int i10, int i11, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        if (Intrinsics.m34617b(charset, Charsets.UTF_8)) {
            return mo36958N0(string, i10, i11);
        }
        String strSubstring = string.substring(i10, i11);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        byte[] bytes = strSubstring.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        return write(bytes, 0, bytes.length);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: Y */
    public byte[] mo36862Y() {
        return mo36869h1(size());
    }

    /* JADX INFO: renamed from: Y0 */
    public long m36973Y0(C8552k targetBytes, long j10) {
        int i10;
        int i11;
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        long size = 0;
        if (j10 < 0) {
            throw new IllegalArgumentException(("fromIndex < 0: " + j10).toString());
        }
        C8534B c8534b = this.f32277a;
        if (c8534b == null) {
            return -1L;
        }
        if (size() - j10 < j10) {
            size = size();
            while (size > j10) {
                c8534b = c8534b.f32257g;
                Intrinsics.m34619d(c8534b);
                size -= (long) (c8534b.f32253c - c8534b.f32252b);
            }
            if (targetBytes.m37013x() == 2) {
                byte bM37004f = targetBytes.m37004f(0);
                byte bM37004f2 = targetBytes.m37004f(1);
                while (size < size()) {
                    byte[] bArr = c8534b.f32251a;
                    i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
                    int i12 = c8534b.f32253c;
                    while (true) {
                        if (i10 >= i12) {
                            size += (long) (c8534b.f32253c - c8534b.f32252b);
                            c8534b = c8534b.f32256f;
                            Intrinsics.m34619d(c8534b);
                            j10 = size;
                        } else {
                            byte b10 = bArr[i10];
                            if (b10 == bM37004f || b10 == bM37004f2) {
                                i11 = c8534b.f32252b;
                            } else {
                                i10++;
                            }
                        }
                    }
                }
            } else {
                byte[] bArrMo36902n = targetBytes.mo36902n();
                while (size < size()) {
                    byte[] bArr2 = c8534b.f32251a;
                    i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
                    int i13 = c8534b.f32253c;
                    while (true) {
                        if (i10 < i13) {
                            byte b11 = bArr2[i10];
                            int length = bArrMo36902n.length;
                            int i14 = 0;
                            while (true) {
                                if (i14 >= length) {
                                    i10++;
                                } else if (b11 == bArrMo36902n[i14]) {
                                    i11 = c8534b.f32252b;
                                } else {
                                    i14++;
                                }
                            }
                        } else {
                            size += (long) (c8534b.f32253c - c8534b.f32252b);
                            c8534b = c8534b.f32256f;
                            Intrinsics.m34619d(c8534b);
                            j10 = size;
                        }
                    }
                }
            }
            return -1L;
        }
        while (true) {
            long j11 = ((long) (c8534b.f32253c - c8534b.f32252b)) + size;
            if (j11 > j10) {
                break;
            }
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
            size = j11;
        }
        if (targetBytes.m37013x() == 2) {
            byte bM37004f3 = targetBytes.m37004f(0);
            byte bM37004f4 = targetBytes.m37004f(1);
            while (size < size()) {
                byte[] bArr3 = c8534b.f32251a;
                i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
                int i15 = c8534b.f32253c;
                while (true) {
                    if (i10 >= i15) {
                        size += (long) (c8534b.f32253c - c8534b.f32252b);
                        c8534b = c8534b.f32256f;
                        Intrinsics.m34619d(c8534b);
                        j10 = size;
                    } else {
                        byte b12 = bArr3[i10];
                        if (b12 == bM37004f3 || b12 == bM37004f4) {
                            i11 = c8534b.f32252b;
                        } else {
                            i10++;
                        }
                    }
                }
            }
        } else {
            byte[] bArrMo36902n2 = targetBytes.mo36902n();
            while (size < size()) {
                byte[] bArr4 = c8534b.f32251a;
                i10 = (int) ((((long) c8534b.f32252b) + j10) - size);
                int i16 = c8534b.f32253c;
                while (true) {
                    if (i10 < i16) {
                        byte b13 = bArr4[i10];
                        int length2 = bArrMo36902n2.length;
                        int i17 = 0;
                        while (true) {
                            if (i17 >= length2) {
                                i10++;
                            } else if (b13 == bArrMo36902n2[i17]) {
                                i11 = c8534b.f32252b;
                            } else {
                                i17++;
                            }
                        }
                    } else {
                        size += (long) (c8534b.f32253c - c8534b.f32252b);
                        c8534b = c8534b.f32256f;
                        Intrinsics.m34619d(c8534b);
                        j10 = size;
                    }
                }
            }
        }
        return -1L;
        return ((long) (i10 - i11)) + size;
    }

    /* JADX INFO: renamed from: Y1 */
    public C8549h m36974Y1(String string, Charset charset) {
        Intrinsics.checkNotNullParameter(string, "string");
        Intrinsics.checkNotNullParameter(charset, "charset");
        return m36972X1(string, 0, string.length(), charset);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: Z */
    public long mo36863Z(C8552k bytes) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36992x0(bytes, 0L);
    }

    /* JADX INFO: renamed from: Z1 */
    public final C8549h m36975Z1(OutputStream out, long j10) throws IOException {
        Intrinsics.checkNotNullParameter(out, "out");
        AbstractC8546e.m36922b(this.f32278b, 0L, j10);
        C8534B c8534b = this.f32277a;
        long j11 = j10;
        while (j11 > 0) {
            Intrinsics.m34619d(c8534b);
            int iMin = (int) Math.min(j11, c8534b.f32253c - c8534b.f32252b);
            out.write(c8534b.f32251a, c8534b.f32252b, iMin);
            int i10 = c8534b.f32252b + iMin;
            c8534b.f32252b = i10;
            long j12 = iMin;
            this.f32278b -= j12;
            j11 -= j12;
            if (i10 == c8534b.f32253c) {
                C8534B c8534bM36884b = c8534b.m36884b();
                this.f32277a = c8534bM36884b;
                C8535C.m36891b(c8534b);
                c8534b = c8534bM36884b;
            }
        }
        return this;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: b0 */
    public boolean mo36864b0() {
        return this.f32278b == 0;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: b2, reason: merged with bridge method [inline-methods] */
    public C8549h mo36947B0(String string) {
        Intrinsics.checkNotNullParameter(string, "string");
        return mo36958N0(string, 0, string.length());
    }

    /* JADX INFO: renamed from: c */
    public final long m36977c() {
        return this.f32278b;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: c2, reason: merged with bridge method [inline-methods] */
    public C8549h mo36958N0(String string, int i10, int i11) {
        char cCharAt;
        Intrinsics.checkNotNullParameter(string, "string");
        if (i10 < 0) {
            throw new IllegalArgumentException(("beginIndex < 0: " + i10).toString());
        }
        if (i11 < i10) {
            throw new IllegalArgumentException(("endIndex < beginIndex: " + i11 + " < " + i10).toString());
        }
        if (i11 > string.length()) {
            throw new IllegalArgumentException(("endIndex > string.length: " + i11 + " > " + string.length()).toString());
        }
        while (i10 < i11) {
            char cCharAt2 = string.charAt(i10);
            if (cCharAt2 < 128) {
                C8534B c8534bM36956M1 = m36956M1(1);
                byte[] bArr = c8534bM36956M1.f32251a;
                int i12 = c8534bM36956M1.f32253c - i10;
                int iMin = Math.min(i11, 8192 - i12);
                int i13 = i10 + 1;
                bArr[i10 + i12] = (byte) cCharAt2;
                while (true) {
                    i10 = i13;
                    if (i10 >= iMin || (cCharAt = string.charAt(i10)) >= 128) {
                        break;
                    }
                    i13 = i10 + 1;
                    bArr[i10 + i12] = (byte) cCharAt;
                }
                int i14 = c8534bM36956M1.f32253c;
                int i15 = (i12 + i10) - i14;
                c8534bM36956M1.f32253c = i14 + i15;
                m36953J1(size() + ((long) i15));
            } else {
                if (cCharAt2 < 2048) {
                    C8534B c8534bM36956M2 = m36956M1(2);
                    byte[] bArr2 = c8534bM36956M2.f32251a;
                    int i16 = c8534bM36956M2.f32253c;
                    bArr2[i16] = (byte) ((cCharAt2 >> 6) | JfifUtil.MARKER_SOFn);
                    bArr2[i16 + 1] = (byte) ((cCharAt2 & '?') | 128);
                    c8534bM36956M2.f32253c = i16 + 2;
                    m36953J1(size() + 2);
                } else if (cCharAt2 < 55296 || cCharAt2 > 57343) {
                    C8534B c8534bM36956M3 = m36956M1(3);
                    byte[] bArr3 = c8534bM36956M3.f32251a;
                    int i17 = c8534bM36956M3.f32253c;
                    bArr3[i17] = (byte) ((cCharAt2 >> '\f') | 224);
                    bArr3[i17 + 1] = (byte) ((63 & (cCharAt2 >> 6)) | 128);
                    bArr3[i17 + 2] = (byte) ((cCharAt2 & '?') | 128);
                    c8534bM36956M3.f32253c = i17 + 3;
                    m36953J1(size() + 3);
                } else {
                    int i18 = i10 + 1;
                    char cCharAt3 = i18 < i11 ? string.charAt(i18) : (char) 0;
                    if (cCharAt2 > 56319 || 56320 > cCharAt3 || cCharAt3 >= 57344) {
                        writeByte(63);
                        i10 = i18;
                    } else {
                        int i19 = (((cCharAt2 & 1023) << 10) | (cCharAt3 & 1023)) + 65536;
                        C8534B c8534bM36956M4 = m36956M1(4);
                        byte[] bArr4 = c8534bM36956M4.f32251a;
                        int i20 = c8534bM36956M4.f32253c;
                        bArr4[i20] = (byte) ((i19 >> 18) | 240);
                        bArr4[i20 + 1] = (byte) (((i19 >> 12) & 63) | 128);
                        bArr4[i20 + 2] = (byte) (((i19 >> 6) & 63) | 128);
                        bArr4[i20 + 3] = (byte) ((i19 & 63) | 128);
                        c8534bM36956M4.f32253c = i20 + 4;
                        m36953J1(size() + 4);
                        i10 += 2;
                    }
                }
                i10++;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: d2 */
    public C8549h m36979d2(int i10) {
        if (i10 < 128) {
            writeByte(i10);
            return this;
        }
        if (i10 < 2048) {
            C8534B c8534bM36956M1 = m36956M1(2);
            byte[] bArr = c8534bM36956M1.f32251a;
            int i11 = c8534bM36956M1.f32253c;
            bArr[i11] = (byte) ((i10 >> 6) | JfifUtil.MARKER_SOFn);
            bArr[i11 + 1] = (byte) ((i10 & 63) | 128);
            c8534bM36956M1.f32253c = i11 + 2;
            m36953J1(size() + 2);
            return this;
        }
        if (55296 <= i10 && i10 < 57344) {
            writeByte(63);
            return this;
        }
        if (i10 < 65536) {
            C8534B c8534bM36956M2 = m36956M1(3);
            byte[] bArr2 = c8534bM36956M2.f32251a;
            int i12 = c8534bM36956M2.f32253c;
            bArr2[i12] = (byte) ((i10 >> 12) | 224);
            bArr2[i12 + 1] = (byte) (((i10 >> 6) & 63) | 128);
            bArr2[i12 + 2] = (byte) ((i10 & 63) | 128);
            c8534bM36956M2.f32253c = i12 + 3;
            m36953J1(size() + 3);
            return this;
        }
        if (i10 > 1114111) {
            throw new IllegalArgumentException("Unexpected code point: 0x" + AbstractC8546e.m36931k(i10));
        }
        C8534B c8534bM36956M3 = m36956M1(4);
        byte[] bArr3 = c8534bM36956M3.f32251a;
        int i13 = c8534bM36956M3.f32253c;
        bArr3[i13] = (byte) ((i10 >> 18) | 240);
        bArr3[i13 + 1] = (byte) (((i10 >> 12) & 63) | 128);
        bArr3[i13 + 2] = (byte) (((i10 >> 6) & 63) | 128);
        bArr3[i13 + 3] = (byte) ((i10 & 63) | 128);
        c8534bM36956M3.f32253c = i13 + 4;
        m36953J1(size() + 4);
        return this;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: e1 */
    public String mo36866e1() {
        return mo36878o0(Long.MAX_VALUE);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C8549h)) {
            return false;
        }
        C8549h c8549h = (C8549h) obj;
        if (size() != c8549h.size()) {
            return false;
        }
        if (size() == 0) {
            return true;
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        C8534B c8534b2 = c8549h.f32277a;
        Intrinsics.m34619d(c8534b2);
        int i10 = c8534b.f32252b;
        int i11 = c8534b2.f32252b;
        long j10 = 0;
        while (j10 < size()) {
            long jMin = Math.min(c8534b.f32253c - i10, c8534b2.f32253c - i11);
            long j11 = 0;
            while (j11 < jMin) {
                int i12 = i10 + 1;
                int i13 = i11 + 1;
                if (c8534b.f32251a[i10] != c8534b2.f32251a[i11]) {
                    return false;
                }
                j11++;
                i10 = i12;
                i11 = i13;
            }
            if (i10 == c8534b.f32253c) {
                c8534b = c8534b.f32256f;
                Intrinsics.m34619d(c8534b);
                i10 = c8534b.f32252b;
            }
            if (i11 == c8534b2.f32253c) {
                c8534b2 = c8534b2.f32256f;
                Intrinsics.m34619d(c8534b2);
                i11 = c8534b2.f32252b;
            }
            j10 += jMin;
        }
        return true;
    }

    /* JADX INFO: renamed from: f1 */
    public boolean m36980f1(long j10, C8552k bytes, int i10, int i11) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return i11 >= 0 && j10 >= 0 && ((long) i11) + j10 <= size() && i10 >= 0 && i10 + i11 <= bytes.m37013x() && (i11 == 0 || AbstractC3241a.m12562b(this, bytes, j10, j10 + 1, i10, i11) != -1);
    }

    /* JADX INFO: renamed from: g1 */
    public final a m36981g1(a unsafeCursor) {
        Intrinsics.checkNotNullParameter(unsafeCursor, "unsafeCursor");
        return AbstractC3241a.m12564d(this, unsafeCursor);
    }

    /* JADX INFO: renamed from: h */
    public final void m36982h() throws EOFException {
        skip(size());
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: h1 */
    public byte[] mo36869h1(long j10) throws EOFException {
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (size() < j10) {
            throw new EOFException();
        }
        byte[] bArr = new byte[(int) j10];
        readFully(bArr);
        return bArr;
    }

    public int hashCode() {
        C8534B c8534b = this.f32277a;
        if (c8534b == null) {
            return 0;
        }
        int i10 = 1;
        do {
            int i11 = c8534b.f32253c;
            for (int i12 = c8534b.f32252b; i12 < i11; i12++) {
                i10 = (i10 * 31) + c8534b.f32251a[i12];
            }
            c8534b = c8534b.f32256f;
            Intrinsics.m34619d(c8534b);
        } while (c8534b != this.f32277a);
        return i10;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: i0 */
    public void mo36871i0(C8549h sink, long j10) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (size() >= j10) {
            sink.write(this, j10);
        } else {
            sink.write(this, size());
            throw new EOFException();
        }
    }

    @Override // java.nio.channels.Channel
    public boolean isOpen() {
        return true;
    }

    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public C8549h clone() {
        return m36987p();
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: k0 */
    public long mo36873k0(C8552k targetBytes) {
        Intrinsics.checkNotNullParameter(targetBytes, "targetBytes");
        return m36973Y0(targetBytes, 0L);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: l1 */
    public String mo36875l1() {
        return m36991v1(this.f32278b, Charsets.UTF_8);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: m0 */
    public long mo36876m0() throws EOFException {
        long j10;
        byte b10;
        long j11 = 0;
        if (size() == 0) {
            throw new EOFException();
        }
        int i10 = 0;
        boolean z10 = false;
        long j12 = 0;
        long j13 = -7;
        boolean z11 = false;
        loop0: while (true) {
            C8534B c8534b = this.f32277a;
            Intrinsics.m34619d(c8534b);
            byte[] bArr = c8534b.f32251a;
            int i11 = c8534b.f32252b;
            int i12 = c8534b.f32253c;
            while (true) {
                if (i11 >= i12) {
                    j10 = j11;
                    break;
                }
                b10 = bArr[i11];
                if (b10 >= 48 && b10 <= 57) {
                    int i13 = 48 - b10;
                    if (j12 < -922337203685477580L) {
                        break loop0;
                    }
                    j10 = j11;
                    if (j12 == -922337203685477580L && i13 < j13) {
                        break loop0;
                    }
                    j12 = (j12 * 10) + ((long) i13);
                } else {
                    j10 = j11;
                    if (b10 != 45 || i10 != 0) {
                        z11 = true;
                        break;
                    }
                    j13--;
                    z10 = true;
                }
                i11++;
                i10++;
                j11 = j10;
            }
            if (i11 == i12) {
                this.f32277a = c8534b.m36884b();
                C8535C.m36891b(c8534b);
            } else {
                c8534b.f32252b = i11;
            }
            if (z11 || this.f32277a == null) {
                m36953J1(size() - ((long) i10));
                if (i10 >= (z10 ? 2 : 1)) {
                    return z10 ? j12 : -j12;
                }
                if (size() == j10) {
                    throw new EOFException();
                }
                throw new NumberFormatException((z10 ? "Expected a digit" : "Expected a digit or '-'") + " but was 0x" + AbstractC8546e.m36930j(m36950F(j10)));
            }
            j11 = j10;
        }
        C8549h c8549hWriteByte = new C8549h().mo36945A1(j12).writeByte(b10);
        if (!z10) {
            c8549hWriteByte.readByte();
        }
        throw new NumberFormatException("Number too large: " + c8549hWriteByte.mo36875l1());
    }

    /* JADX INFO: renamed from: m1 */
    public int m36985m1() {
        return AbstractC8546e.m36928h(readInt());
    }

    /* JADX INFO: renamed from: o */
    public final long m36986o() {
        long size = size();
        if (size == 0) {
            return 0L;
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        C8534B c8534b2 = c8534b.f32257g;
        Intrinsics.m34619d(c8534b2);
        int i10 = c8534b2.f32253c;
        return (i10 >= 8192 || !c8534b2.f32255e) ? size : size - ((long) (i10 - c8534b2.f32252b));
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: o0 */
    public String mo36878o0(long j10) throws EOFException {
        if (j10 < 0) {
            throw new IllegalArgumentException(("limit < 0: " + j10).toString());
        }
        long j11 = j10 != Long.MAX_VALUE ? j10 + 1 : Long.MAX_VALUE;
        long jM36968U = m36968U((byte) 10, 0L, j11);
        if (jM36968U != -1) {
            return AbstractC3241a.m12569i(this, jM36968U);
        }
        if (j11 < size() && m36950F(j11 - 1) == 13 && m36950F(j11) == 10) {
            return AbstractC3241a.m12569i(this, j11);
        }
        C8549h c8549h = new C8549h();
        m36990v(c8549h, 0L, Math.min(32, size()));
        throw new EOFException("\\n not found: limit=" + Math.min(size(), j10) + " content=" + c8549h.mo36860R0().mo36901m() + (char) 8230);
    }

    /* JADX INFO: renamed from: p */
    public final C8549h m36987p() {
        C8549h c8549h = new C8549h();
        if (size() == 0) {
            return c8549h;
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        C8534B c8534bM36886d = c8534b.m36886d();
        c8549h.f32277a = c8534bM36886d;
        c8534bM36886d.f32257g = c8534bM36886d;
        c8534bM36886d.f32256f = c8534bM36886d;
        for (C8534B c8534b2 = c8534b.f32256f; c8534b2 != c8534b; c8534b2 = c8534b2.f32256f) {
            C8534B c8534b3 = c8534bM36886d.f32257g;
            Intrinsics.m34619d(c8534b3);
            Intrinsics.m34619d(c8534b2);
            c8534b3.m36885c(c8534b2.m36886d());
        }
        c8549h.m36953J1(size());
        return c8549h;
    }

    @Override // okio.InterfaceC8551j
    public InterfaceC8551j peek() {
        return AbstractC8560s.m37040d(new C8565x(this));
    }

    /* JADX INFO: renamed from: q1 */
    public short m36989q1() {
        return AbstractC8546e.m36929i(readShort());
    }

    @Override // java.nio.channels.ReadableByteChannel
    public int read(ByteBuffer sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        C8534B c8534b = this.f32277a;
        if (c8534b == null) {
            return -1;
        }
        int iMin = Math.min(sink.remaining(), c8534b.f32253c - c8534b.f32252b);
        sink.put(c8534b.f32251a, c8534b.f32252b, iMin);
        int i10 = c8534b.f32252b + iMin;
        c8534b.f32252b = i10;
        this.f32278b -= (long) iMin;
        if (i10 == c8534b.f32253c) {
            this.f32277a = c8534b.m36884b();
            C8535C.m36891b(c8534b);
        }
        return iMin;
    }

    @Override // okio.InterfaceC8551j
    public byte readByte() throws EOFException {
        if (size() == 0) {
            throw new EOFException();
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32252b;
        int i11 = c8534b.f32253c;
        int i12 = i10 + 1;
        byte b10 = c8534b.f32251a[i10];
        m36953J1(size() - 1);
        if (i12 != i11) {
            c8534b.f32252b = i12;
            return b10;
        }
        this.f32277a = c8534b.m36884b();
        C8535C.m36891b(c8534b);
        return b10;
    }

    @Override // okio.InterfaceC8551j
    public void readFully(byte[] sink) throws EOFException {
        Intrinsics.checkNotNullParameter(sink, "sink");
        int i10 = 0;
        while (i10 < sink.length) {
            int i11 = read(sink, i10, sink.length - i10);
            if (i11 == -1) {
                throw new EOFException();
            }
            i10 += i11;
        }
    }

    @Override // okio.InterfaceC8551j
    public int readInt() throws EOFException {
        if (size() < 4) {
            throw new EOFException();
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32252b;
        int i11 = c8534b.f32253c;
        if (i11 - i10 < 4) {
            return (readByte() & 255) | ((readByte() & 255) << 24) | ((readByte() & 255) << 16) | ((readByte() & 255) << 8);
        }
        byte[] bArr = c8534b.f32251a;
        int i12 = i10 + 3;
        int i13 = ((bArr[i10 + 1] & 255) << 16) | ((bArr[i10] & 255) << 24) | ((bArr[i10 + 2] & 255) << 8);
        int i14 = i10 + 4;
        int i15 = (bArr[i12] & 255) | i13;
        m36953J1(size() - 4);
        if (i14 != i11) {
            c8534b.f32252b = i14;
            return i15;
        }
        this.f32277a = c8534b.m36884b();
        C8535C.m36891b(c8534b);
        return i15;
    }

    @Override // okio.InterfaceC8551j
    public long readLong() throws EOFException {
        if (size() < 8) {
            throw new EOFException();
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32252b;
        int i11 = c8534b.f32253c;
        if (i11 - i10 < 8) {
            return ((((long) readInt()) & 4294967295L) << 32) | (4294967295L & ((long) readInt()));
        }
        byte[] bArr = c8534b.f32251a;
        int i12 = i10 + 7;
        long j10 = ((((long) bArr[i10]) & 255) << 56) | ((((long) bArr[i10 + 1]) & 255) << 48) | ((((long) bArr[i10 + 2]) & 255) << 40) | ((((long) bArr[i10 + 3]) & 255) << 32) | ((((long) bArr[i10 + 4]) & 255) << 24) | ((((long) bArr[i10 + 5]) & 255) << 16) | ((((long) bArr[i10 + 6]) & 255) << 8);
        int i13 = i10 + 8;
        long j11 = j10 | (((long) bArr[i12]) & 255);
        m36953J1(size() - 8);
        if (i13 != i11) {
            c8534b.f32252b = i13;
            return j11;
        }
        this.f32277a = c8534b.m36884b();
        C8535C.m36891b(c8534b);
        return j11;
    }

    @Override // okio.InterfaceC8551j
    public short readShort() throws EOFException {
        if (size() < 2) {
            throw new EOFException();
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32252b;
        int i11 = c8534b.f32253c;
        if (i11 - i10 < 2) {
            return (short) ((readByte() & 255) | ((readByte() & 255) << 8));
        }
        byte[] bArr = c8534b.f32251a;
        int i12 = i10 + 1;
        int i13 = (bArr[i10] & 255) << 8;
        int i14 = i10 + 2;
        int i15 = (bArr[i12] & 255) | i13;
        m36953J1(size() - 2);
        if (i14 == i11) {
            this.f32277a = c8534b.m36884b();
            C8535C.m36891b(c8534b);
        } else {
            c8534b.f32252b = i14;
        }
        return (short) i15;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: s1 */
    public long mo36880s1(InterfaceC8537E sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        long size = size();
        if (size > 0) {
            sink.write(this, size);
        }
        return size;
    }

    public final long size() {
        return this.f32278b;
    }

    @Override // okio.InterfaceC8551j
    public void skip(long j10) throws EOFException {
        while (j10 > 0) {
            C8534B c8534b = this.f32277a;
            if (c8534b == null) {
                throw new EOFException();
            }
            int iMin = (int) Math.min(j10, c8534b.f32253c - c8534b.f32252b);
            long j11 = iMin;
            m36953J1(size() - j11);
            j10 -= j11;
            int i10 = c8534b.f32252b + iMin;
            c8534b.f32252b = i10;
            if (i10 == c8534b.f32253c) {
                this.f32277a = c8534b.m36884b();
                C8535C.m36891b(c8534b);
            }
        }
    }

    @Override // okio.InterfaceC8538F
    public C8539G timeout() {
        return C8539G.NONE;
    }

    public String toString() {
        return m36954K1().toString();
    }

    /* JADX INFO: renamed from: v */
    public final C8549h m36990v(C8549h out, long j10, long j11) {
        Intrinsics.checkNotNullParameter(out, "out");
        long j12 = j10;
        AbstractC8546e.m36922b(size(), j12, j11);
        if (j11 != 0) {
            out.m36953J1(out.size() + j11);
            C8534B c8534b = this.f32277a;
            while (true) {
                Intrinsics.m34619d(c8534b);
                int i10 = c8534b.f32253c;
                int i11 = c8534b.f32252b;
                if (j12 < i10 - i11) {
                    break;
                }
                j12 -= (long) (i10 - i11);
                c8534b = c8534b.f32256f;
            }
            C8534B c8534b2 = c8534b;
            long j13 = j11;
            while (j13 > 0) {
                Intrinsics.m34619d(c8534b2);
                C8534B c8534bM36886d = c8534b2.m36886d();
                int i12 = c8534bM36886d.f32252b + ((int) j12);
                c8534bM36886d.f32252b = i12;
                c8534bM36886d.f32253c = Math.min(i12 + ((int) j13), c8534bM36886d.f32253c);
                C8534B c8534b3 = out.f32277a;
                if (c8534b3 == null) {
                    c8534bM36886d.f32257g = c8534bM36886d;
                    c8534bM36886d.f32256f = c8534bM36886d;
                    out.f32277a = c8534bM36886d;
                } else {
                    Intrinsics.m34619d(c8534b3);
                    C8534B c8534b4 = c8534b3.f32257g;
                    Intrinsics.m34619d(c8534b4);
                    c8534b4.m36885c(c8534bM36886d);
                }
                j13 -= (long) (c8534bM36886d.f32253c - c8534bM36886d.f32252b);
                c8534b2 = c8534b2.f32256f;
                j12 = 0;
            }
        }
        return this;
    }

    /* JADX INFO: renamed from: v1 */
    public String m36991v1(long j10, Charset charset) throws EOFException {
        Intrinsics.checkNotNullParameter(charset, "charset");
        if (j10 < 0 || j10 > 2147483647L) {
            throw new IllegalArgumentException(("byteCount: " + j10).toString());
        }
        if (this.f32278b < j10) {
            throw new EOFException();
        }
        if (j10 == 0) {
            return "";
        }
        C8534B c8534b = this.f32277a;
        Intrinsics.m34619d(c8534b);
        int i10 = c8534b.f32252b;
        if (((long) i10) + j10 > c8534b.f32253c) {
            return new String(mo36869h1(j10), charset);
        }
        int i11 = (int) j10;
        String str = new String(c8534b.f32251a, i10, i11, charset);
        int i12 = c8534b.f32252b + i11;
        c8534b.f32252b = i12;
        this.f32278b -= j10;
        if (i12 == c8534b.f32253c) {
            this.f32277a = c8534b.m36884b();
            C8535C.m36891b(c8534b);
        }
        return str;
    }

    /* JADX INFO: renamed from: x0 */
    public long m36992x0(C8552k bytes, long j10) {
        Intrinsics.checkNotNullParameter(bytes, "bytes");
        return m36948C0(bytes, j10, Long.MAX_VALUE);
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: y1 */
    public void mo36882y1(long j10) throws EOFException {
        if (this.f32278b < j10) {
            throw new EOFException();
        }
    }

    /* JADX INFO: renamed from: okio.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends InputStream {
        b() {
        }

        @Override // java.io.InputStream
        public int available() {
            return (int) Math.min(C8549h.this.size(), Api.BaseClientBuilder.API_PRIORITY_OTHER);
        }

        @Override // java.io.InputStream
        public int read() {
            if (C8549h.this.size() > 0) {
                return C8549h.this.readByte() & 255;
            }
            return -1;
        }

        public String toString() {
            return C8549h.this + ".inputStream()";
        }

        @Override // java.io.InputStream
        public int read(byte[] sink, int i10, int i11) {
            Intrinsics.checkNotNullParameter(sink, "sink");
            return C8549h.this.read(sink, i10, i11);
        }

        @Override // java.io.InputStream, java.io.Closeable, java.lang.AutoCloseable
        public void close() {
        }
    }

    @Override // java.nio.channels.WritableByteChannel
    public int write(ByteBuffer source) {
        Intrinsics.checkNotNullParameter(source, "source");
        int iRemaining = source.remaining();
        int i10 = iRemaining;
        while (i10 > 0) {
            C8534B c8534bM36956M1 = m36956M1(1);
            int iMin = Math.min(i10, 8192 - c8534bM36956M1.f32253c);
            source.get(c8534bM36956M1.f32251a, c8534bM36956M1.f32253c, iMin);
            i10 -= iMin;
            c8534bM36956M1.f32253c += iMin;
        }
        this.f32278b += (long) iRemaining;
        return iRemaining;
    }

    public int read(byte[] sink, int i10, int i11) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        AbstractC8546e.m36922b(sink.length, i10, i11);
        C8534B c8534b = this.f32277a;
        if (c8534b == null) {
            return -1;
        }
        int iMin = Math.min(i11, c8534b.f32253c - c8534b.f32252b);
        byte[] bArr = c8534b.f32251a;
        int i12 = c8534b.f32252b;
        AbstractC7967j.m34409e(bArr, sink, i10, i12, i12 + iMin);
        c8534b.f32252b += iMin;
        m36953J1(size() - ((long) iMin));
        if (c8534b.f32252b == c8534b.f32253c) {
            this.f32277a = c8534b.m36884b();
            C8535C.m36891b(c8534b);
        }
        return iMin;
    }

    @Override // okio.InterfaceC8537E
    public void write(C8549h source, long j10) {
        C8534B c8534b;
        Intrinsics.checkNotNullParameter(source, "source");
        if (source != this) {
            AbstractC8546e.m36922b(source.size(), 0L, j10);
            while (j10 > 0) {
                C8534B c8534b2 = source.f32277a;
                Intrinsics.m34619d(c8534b2);
                int i10 = c8534b2.f32253c;
                C8534B c8534b3 = source.f32277a;
                Intrinsics.m34619d(c8534b3);
                if (j10 < i10 - c8534b3.f32252b) {
                    C8534B c8534b4 = this.f32277a;
                    if (c8534b4 != null) {
                        Intrinsics.m34619d(c8534b4);
                        c8534b = c8534b4.f32257g;
                    } else {
                        c8534b = null;
                    }
                    if (c8534b != null && c8534b.f32255e) {
                        if ((((long) c8534b.f32253c) + j10) - ((long) (c8534b.f32254d ? 0 : c8534b.f32252b)) <= 8192) {
                            C8534B c8534b5 = source.f32277a;
                            Intrinsics.m34619d(c8534b5);
                            c8534b5.m36889g(c8534b, (int) j10);
                            source.m36953J1(source.size() - j10);
                            m36953J1(size() + j10);
                            return;
                        }
                    }
                    C8534B c8534b6 = source.f32277a;
                    Intrinsics.m34619d(c8534b6);
                    source.f32277a = c8534b6.m36887e((int) j10);
                }
                C8534B c8534b7 = source.f32277a;
                Intrinsics.m34619d(c8534b7);
                long j11 = c8534b7.f32253c - c8534b7.f32252b;
                source.f32277a = c8534b7.m36884b();
                C8534B c8534b8 = this.f32277a;
                if (c8534b8 == null) {
                    this.f32277a = c8534b7;
                    c8534b7.f32257g = c8534b7;
                    c8534b7.f32256f = c8534b7;
                } else {
                    Intrinsics.m34619d(c8534b8);
                    C8534B c8534b9 = c8534b8.f32257g;
                    Intrinsics.m34619d(c8534b9);
                    c8534b9.m36885c(c8534b7).m36883a();
                }
                source.m36953J1(source.size() - j11);
                m36953J1(size() + j11);
                j10 -= j11;
            }
            return;
        }
        throw new IllegalArgumentException("source == this");
    }

    @Override // okio.InterfaceC8538F
    public long read(C8549h sink, long j10) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        if (j10 < 0) {
            throw new IllegalArgumentException(("byteCount < 0: " + j10).toString());
        }
        if (size() == 0) {
            return -1L;
        }
        if (j10 > size()) {
            j10 = size();
        }
        sink.write(this, j10);
        return j10;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public C8549h mo36957N() {
        return this;
    }

    @Override // okio.InterfaceC8550i
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public C8549h mo36984l0() {
        return this;
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: J */
    public C8549h mo36858J() {
        return this;
    }

    @Override // okio.InterfaceC8538F, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // okio.InterfaceC8550i, okio.InterfaceC8537E, java.io.Flushable
    public void flush() {
    }

    @Override // okio.InterfaceC8551j
    /* JADX INFO: renamed from: l */
    public C8549h mo36874l() {
        return this;
    }
}
