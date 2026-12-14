package p474m9;

import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;

/* JADX INFO: renamed from: m9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8293f {

    /* JADX INFO: renamed from: a */
    private final byte[] f31395a;

    /* JADX INFO: renamed from: b */
    private final int f31396b;

    /* JADX INFO: renamed from: e */
    private final OutputStream f31399e;

    /* JADX INFO: renamed from: d */
    private int f31398d = 0;

    /* JADX INFO: renamed from: c */
    private int f31397c = 0;

    /* JADX INFO: renamed from: m9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends IOException {
        a() {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.");
        }
    }

    private C8293f(OutputStream outputStream, byte[] bArr) {
        this.f31399e = outputStream;
        this.f31395a = bArr;
        this.f31396b = bArr.length;
    }

    /* JADX INFO: renamed from: A */
    public static int m35581A(long j10) {
        return m35611v(m35587G(j10));
    }

    /* JADX INFO: renamed from: B */
    public static int m35582B(String str) {
        try {
            byte[] bytes = str.getBytes("UTF-8");
            return m35610u(bytes.length) + bytes.length;
        } catch (UnsupportedEncodingException e10) {
            throw new RuntimeException("UTF-8 not supported.", e10);
        }
    }

    /* JADX INFO: renamed from: C */
    public static int m35583C(int i10) {
        return m35610u(AbstractC8312y.m35811c(i10, 0));
    }

    /* JADX INFO: renamed from: D */
    public static int m35584D(int i10) {
        return m35610u(i10);
    }

    /* JADX INFO: renamed from: E */
    public static int m35585E(long j10) {
        return m35611v(j10);
    }

    /* JADX INFO: renamed from: F */
    public static int m35586F(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: G */
    public static long m35587G(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: I */
    public static C8293f m35588I(OutputStream outputStream, int i10) {
        return new C8293f(outputStream, new byte[i10]);
    }

    /* JADX INFO: renamed from: J */
    private void m35589J() throws IOException {
        OutputStream outputStream = this.f31399e;
        if (outputStream == null) {
            throw new a();
        }
        outputStream.write(this.f31395a, 0, this.f31397c);
        this.f31397c = 0;
    }

    /* JADX INFO: renamed from: a */
    public static int m35590a(int i10, boolean z10) {
        return m35583C(i10) + m35591b(z10);
    }

    /* JADX INFO: renamed from: b */
    public static int m35591b(boolean z10) {
        return 1;
    }

    /* JADX INFO: renamed from: c */
    public static int m35592c(byte[] bArr) {
        return m35610u(bArr.length) + bArr.length;
    }

    /* JADX INFO: renamed from: d */
    public static int m35593d(int i10, AbstractC8291d abstractC8291d) {
        return m35583C(i10) + m35594e(abstractC8291d);
    }

    /* JADX INFO: renamed from: e */
    public static int m35594e(AbstractC8291d abstractC8291d) {
        return m35610u(abstractC8291d.size()) + abstractC8291d.size();
    }

    /* JADX INFO: renamed from: f */
    public static int m35595f(int i10, double d10) {
        return m35583C(i10) + m35596g(d10);
    }

    /* JADX INFO: renamed from: g */
    public static int m35596g(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: h */
    public static int m35597h(int i10, int i11) {
        return m35583C(i10) + m35598i(i11);
    }

    /* JADX INFO: renamed from: i */
    public static int m35598i(int i10) {
        return m35605p(i10);
    }

    /* JADX INFO: renamed from: j */
    public static int m35599j(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: k */
    public static int m35600k(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: l */
    public static int m35601l(int i10, float f10) {
        return m35583C(i10) + m35602m(f10);
    }

    /* JADX INFO: renamed from: m */
    public static int m35602m(float f10) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m35603n(InterfaceC8303p interfaceC8303p) {
        return interfaceC8303p.mo27666c();
    }

    /* JADX INFO: renamed from: o */
    public static int m35604o(int i10, int i11) {
        return m35583C(i10) + m35605p(i11);
    }

    /* JADX INFO: renamed from: p */
    public static int m35605p(int i10) {
        if (i10 >= 0) {
            return m35610u(i10);
        }
        return 10;
    }

    /* JADX INFO: renamed from: q */
    public static int m35606q(long j10) {
        return m35611v(j10);
    }

    /* JADX INFO: renamed from: r */
    public static int m35607r(int i10, InterfaceC8303p interfaceC8303p) {
        return m35583C(i10) + m35608s(interfaceC8303p);
    }

    /* JADX INFO: renamed from: s */
    public static int m35608s(InterfaceC8303p interfaceC8303p) {
        int iMo27666c = interfaceC8303p.mo27666c();
        return m35610u(iMo27666c) + iMo27666c;
    }

    /* JADX INFO: renamed from: t */
    static int m35609t(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    /* JADX INFO: renamed from: u */
    public static int m35610u(int i10) {
        if ((i10 & (-128)) == 0) {
            return 1;
        }
        if ((i10 & (-16384)) == 0) {
            return 2;
        }
        if (((-2097152) & i10) == 0) {
            return 3;
        }
        return (i10 & (-268435456)) == 0 ? 4 : 5;
    }

    /* JADX INFO: renamed from: v */
    public static int m35611v(long j10) {
        if (((-128) & j10) == 0) {
            return 1;
        }
        if (((-16384) & j10) == 0) {
            return 2;
        }
        if (((-2097152) & j10) == 0) {
            return 3;
        }
        if (((-268435456) & j10) == 0) {
            return 4;
        }
        if (((-34359738368L) & j10) == 0) {
            return 5;
        }
        if (((-4398046511104L) & j10) == 0) {
            return 6;
        }
        if (((-562949953421312L) & j10) == 0) {
            return 7;
        }
        if (((-72057594037927936L) & j10) == 0) {
            return 8;
        }
        return (j10 & Long.MIN_VALUE) == 0 ? 9 : 10;
    }

    /* JADX INFO: renamed from: w */
    public static int m35612w(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: x */
    public static int m35613x(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: y */
    public static int m35614y(int i10) {
        return m35610u(m35586F(i10));
    }

    /* JADX INFO: renamed from: z */
    public static int m35615z(int i10, long j10) {
        return m35583C(i10) + m35581A(j10);
    }

    /* JADX INFO: renamed from: H */
    public void m35616H() throws IOException {
        if (this.f31399e != null) {
            m35589J();
        }
    }

    /* JADX INFO: renamed from: K */
    public void m35617K(int i10, boolean z10) throws IOException {
        m35654v0(i10, 0);
        m35618L(z10);
    }

    /* JADX INFO: renamed from: L */
    public void m35618L(boolean z10) throws IOException {
        m35639g0(z10 ? 1 : 0);
    }

    /* JADX INFO: renamed from: M */
    public void m35619M(byte[] bArr) throws IOException {
        m35646n0(bArr.length);
        m35642j0(bArr);
    }

    /* JADX INFO: renamed from: N */
    public void m35620N(int i10, AbstractC8291d abstractC8291d) {
        m35654v0(i10, 2);
        m35621O(abstractC8291d);
    }

    /* JADX INFO: renamed from: O */
    public void m35621O(AbstractC8291d abstractC8291d) {
        m35646n0(abstractC8291d.size());
        m35640h0(abstractC8291d);
    }

    /* JADX INFO: renamed from: P */
    public void m35622P(int i10, double d10) throws IOException {
        m35654v0(i10, 1);
        m35623Q(d10);
    }

    /* JADX INFO: renamed from: Q */
    public void m35623Q(double d10) throws IOException {
        m35645m0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: R */
    public void m35624R(int i10, int i11) throws IOException {
        m35654v0(i10, 0);
        m35625S(i11);
    }

    /* JADX INFO: renamed from: S */
    public void m35625S(int i10) throws IOException {
        m35633a0(i10);
    }

    /* JADX INFO: renamed from: T */
    public void m35626T(int i10) {
        m35644l0(i10);
    }

    /* JADX INFO: renamed from: U */
    public void m35627U(long j10) {
        m35645m0(j10);
    }

    /* JADX INFO: renamed from: V */
    public void m35628V(int i10, float f10) throws IOException {
        m35654v0(i10, 5);
        m35629W(f10);
    }

    /* JADX INFO: renamed from: W */
    public void m35629W(float f10) throws IOException {
        m35644l0(Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: X */
    public void m35630X(int i10, InterfaceC8303p interfaceC8303p) {
        m35654v0(i10, 3);
        m35631Y(interfaceC8303p);
        m35654v0(i10, 4);
    }

    /* JADX INFO: renamed from: Y */
    public void m35631Y(InterfaceC8303p interfaceC8303p) {
        interfaceC8303p.mo27669f(this);
    }

    /* JADX INFO: renamed from: Z */
    public void m35632Z(int i10, int i11) throws IOException {
        m35654v0(i10, 0);
        m35633a0(i11);
    }

    /* JADX INFO: renamed from: a0 */
    public void m35633a0(int i10) throws IOException {
        if (i10 >= 0) {
            m35646n0(i10);
        } else {
            m35647o0(i10);
        }
    }

    /* JADX INFO: renamed from: b0 */
    public void m35634b0(long j10) throws IOException {
        m35647o0(j10);
    }

    /* JADX INFO: renamed from: c0 */
    public void m35635c0(int i10, InterfaceC8303p interfaceC8303p) {
        m35654v0(i10, 2);
        m35636d0(interfaceC8303p);
    }

    /* JADX INFO: renamed from: d0 */
    public void m35636d0(InterfaceC8303p interfaceC8303p) {
        m35646n0(interfaceC8303p.mo27666c());
        interfaceC8303p.mo27669f(this);
    }

    /* JADX INFO: renamed from: e0 */
    public void m35637e0(int i10, InterfaceC8303p interfaceC8303p) {
        m35654v0(1, 3);
        m35655w0(2, i10);
        m35635c0(3, interfaceC8303p);
        m35654v0(1, 4);
    }

    /* JADX INFO: renamed from: f0 */
    public void m35638f0(byte b10) throws IOException {
        if (this.f31397c == this.f31396b) {
            m35589J();
        }
        byte[] bArr = this.f31395a;
        int i10 = this.f31397c;
        this.f31397c = i10 + 1;
        bArr[i10] = b10;
        this.f31398d++;
    }

    /* JADX INFO: renamed from: g0 */
    public void m35639g0(int i10) throws IOException {
        m35638f0((byte) i10);
    }

    /* JADX INFO: renamed from: h0 */
    public void m35640h0(AbstractC8291d abstractC8291d) throws IOException {
        m35641i0(abstractC8291d, 0, abstractC8291d.size());
    }

    /* JADX INFO: renamed from: i0 */
    public void m35641i0(AbstractC8291d abstractC8291d, int i10, int i11) throws IOException {
        int i12 = this.f31396b;
        int i13 = this.f31397c;
        if (i12 - i13 >= i11) {
            abstractC8291d.m35520i(this.f31395a, i10, i13, i11);
            this.f31397c += i11;
            this.f31398d += i11;
            return;
        }
        int i14 = i12 - i13;
        abstractC8291d.m35520i(this.f31395a, i10, i13, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f31397c = this.f31396b;
        this.f31398d += i14;
        m35589J();
        if (i16 <= this.f31396b) {
            abstractC8291d.m35520i(this.f31395a, i15, 0, i16);
            this.f31397c = i16;
        } else {
            abstractC8291d.m35530y(this.f31399e, i15, i16);
        }
        this.f31398d += i16;
    }

    /* JADX INFO: renamed from: j0 */
    public void m35642j0(byte[] bArr) throws IOException {
        m35643k0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: k0 */
    public void m35643k0(byte[] bArr, int i10, int i11) throws IOException {
        int i12 = this.f31396b;
        int i13 = this.f31397c;
        if (i12 - i13 >= i11) {
            System.arraycopy(bArr, i10, this.f31395a, i13, i11);
            this.f31397c += i11;
            this.f31398d += i11;
            return;
        }
        int i14 = i12 - i13;
        System.arraycopy(bArr, i10, this.f31395a, i13, i14);
        int i15 = i10 + i14;
        int i16 = i11 - i14;
        this.f31397c = this.f31396b;
        this.f31398d += i14;
        m35589J();
        if (i16 <= this.f31396b) {
            System.arraycopy(bArr, i15, this.f31395a, 0, i16);
            this.f31397c = i16;
        } else {
            this.f31399e.write(bArr, i15, i16);
        }
        this.f31398d += i16;
    }

    /* JADX INFO: renamed from: l0 */
    public void m35644l0(int i10) throws IOException {
        m35639g0(i10 & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0((i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0((i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0((i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: m0 */
    public void m35645m0(long j10) throws IOException {
        m35639g0(((int) j10) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 8)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 16)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 24)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 32)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 40)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 48)) & JfifUtil.MARKER_FIRST_BYTE);
        m35639g0(((int) (j10 >> 56)) & JfifUtil.MARKER_FIRST_BYTE);
    }

    /* JADX INFO: renamed from: n0 */
    public void m35646n0(int i10) {
        while ((i10 & (-128)) != 0) {
            m35639g0((i10 & 127) | 128);
            i10 >>>= 7;
        }
        m35639g0(i10);
    }

    /* JADX INFO: renamed from: o0 */
    public void m35647o0(long j10) throws IOException {
        while (((-128) & j10) != 0) {
            m35639g0((((int) j10) & 127) | 128);
            j10 >>>= 7;
        }
        m35639g0((int) j10);
    }

    /* JADX INFO: renamed from: p0 */
    public void m35648p0(int i10) throws IOException {
        m35644l0(i10);
    }

    /* JADX INFO: renamed from: q0 */
    public void m35649q0(long j10) throws IOException {
        m35645m0(j10);
    }

    /* JADX INFO: renamed from: r0 */
    public void m35650r0(int i10) {
        m35646n0(m35586F(i10));
    }

    /* JADX INFO: renamed from: s0 */
    public void m35651s0(int i10, long j10) throws IOException {
        m35654v0(i10, 0);
        m35652t0(j10);
    }

    /* JADX INFO: renamed from: t0 */
    public void m35652t0(long j10) throws IOException {
        m35647o0(m35587G(j10));
    }

    /* JADX INFO: renamed from: u0 */
    public void m35653u0(String str) throws IOException {
        byte[] bytes = str.getBytes("UTF-8");
        m35646n0(bytes.length);
        m35642j0(bytes);
    }

    /* JADX INFO: renamed from: v0 */
    public void m35654v0(int i10, int i11) {
        m35646n0(AbstractC8312y.m35811c(i10, i11));
    }

    /* JADX INFO: renamed from: w0 */
    public void m35655w0(int i10, int i11) {
        m35654v0(i10, 0);
        m35656x0(i11);
    }

    /* JADX INFO: renamed from: x0 */
    public void m35656x0(int i10) {
        m35646n0(i10);
    }

    /* JADX INFO: renamed from: y0 */
    public void m35657y0(long j10) {
        m35647o0(j10);
    }
}
