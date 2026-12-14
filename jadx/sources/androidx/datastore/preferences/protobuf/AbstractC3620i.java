package androidx.datastore.preferences.protobuf;

import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.io.OutputStream;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3620i extends AbstractC3612e {

    /* JADX INFO: renamed from: c */
    private static final Logger f14204c = Logger.getLogger(AbstractC3620i.class.getName());

    /* JADX INFO: renamed from: d */
    private static final boolean f14205d = AbstractC3621i0.m15345B();

    /* JADX INFO: renamed from: a */
    C3622j f14206a;

    /* JADX INFO: renamed from: b */
    private boolean f14207b;

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class b extends AbstractC3620i {

        /* JADX INFO: renamed from: e */
        final byte[] f14208e;

        /* JADX INFO: renamed from: f */
        final int f14209f;

        /* JADX INFO: renamed from: g */
        int f14210g;

        /* JADX INFO: renamed from: h */
        int f14211h;

        b(int i10) {
            super();
            if (i10 < 0) {
                throw new IllegalArgumentException("bufferSize must be >= 0");
            }
            byte[] bArr = new byte[Math.max(i10, 20)];
            this.f14208e = bArr;
            this.f14209f = bArr.length;
        }

        /* JADX INFO: renamed from: R0 */
        final void m15332R0(byte b10) {
            byte[] bArr = this.f14208e;
            int i10 = this.f14210g;
            this.f14210g = i10 + 1;
            bArr[i10] = b10;
            this.f14211h++;
        }

        /* JADX INFO: renamed from: S0 */
        final void m15333S0(int i10) {
            byte[] bArr = this.f14208e;
            int i11 = this.f14210g;
            int i12 = i11 + 1;
            this.f14210g = i12;
            bArr[i11] = (byte) (i10 & JfifUtil.MARKER_FIRST_BYTE);
            int i13 = i11 + 2;
            this.f14210g = i13;
            bArr[i12] = (byte) ((i10 >> 8) & JfifUtil.MARKER_FIRST_BYTE);
            int i14 = i11 + 3;
            this.f14210g = i14;
            bArr[i13] = (byte) ((i10 >> 16) & JfifUtil.MARKER_FIRST_BYTE);
            this.f14210g = i11 + 4;
            bArr[i14] = (byte) ((i10 >> 24) & JfifUtil.MARKER_FIRST_BYTE);
            this.f14211h += 4;
        }

        /* JADX INFO: renamed from: T0 */
        final void m15334T0(long j10) {
            byte[] bArr = this.f14208e;
            int i10 = this.f14210g;
            int i11 = i10 + 1;
            this.f14210g = i11;
            bArr[i10] = (byte) (j10 & 255);
            int i12 = i10 + 2;
            this.f14210g = i12;
            bArr[i11] = (byte) ((j10 >> 8) & 255);
            int i13 = i10 + 3;
            this.f14210g = i13;
            bArr[i12] = (byte) ((j10 >> 16) & 255);
            int i14 = i10 + 4;
            this.f14210g = i14;
            bArr[i13] = (byte) (255 & (j10 >> 24));
            int i15 = i10 + 5;
            this.f14210g = i15;
            bArr[i14] = (byte) (((int) (j10 >> 32)) & JfifUtil.MARKER_FIRST_BYTE);
            int i16 = i10 + 6;
            this.f14210g = i16;
            bArr[i15] = (byte) (((int) (j10 >> 40)) & JfifUtil.MARKER_FIRST_BYTE);
            int i17 = i10 + 7;
            this.f14210g = i17;
            bArr[i16] = (byte) (((int) (j10 >> 48)) & JfifUtil.MARKER_FIRST_BYTE);
            this.f14210g = i10 + 8;
            bArr[i17] = (byte) (((int) (j10 >> 56)) & JfifUtil.MARKER_FIRST_BYTE);
            this.f14211h += 8;
        }

        /* JADX INFO: renamed from: U0 */
        final void m15335U0(int i10) {
            if (i10 >= 0) {
                m15337W0(i10);
            } else {
                m15338X0(i10);
            }
        }

        /* JADX INFO: renamed from: V0 */
        final void m15336V0(int i10, int i11) {
            m15337W0(AbstractC3625k0.m15494c(i10, i11));
        }

        /* JADX INFO: renamed from: W0 */
        final void m15337W0(int i10) {
            if (!AbstractC3620i.f14205d) {
                while ((i10 & (-128)) != 0) {
                    byte[] bArr = this.f14208e;
                    int i11 = this.f14210g;
                    this.f14210g = i11 + 1;
                    bArr[i11] = (byte) ((i10 | 128) & JfifUtil.MARKER_FIRST_BYTE);
                    this.f14211h++;
                    i10 >>>= 7;
                }
                byte[] bArr2 = this.f14208e;
                int i12 = this.f14210g;
                this.f14210g = i12 + 1;
                bArr2[i12] = (byte) i10;
                this.f14211h++;
                return;
            }
            long j10 = this.f14210g;
            while ((i10 & (-128)) != 0) {
                byte[] bArr3 = this.f14208e;
                int i13 = this.f14210g;
                this.f14210g = i13 + 1;
                AbstractC3621i0.m15351H(bArr3, i13, (byte) ((i10 | 128) & JfifUtil.MARKER_FIRST_BYTE));
                i10 >>>= 7;
            }
            byte[] bArr4 = this.f14208e;
            int i14 = this.f14210g;
            this.f14210g = i14 + 1;
            AbstractC3621i0.m15351H(bArr4, i14, (byte) i10);
            this.f14211h += (int) (((long) this.f14210g) - j10);
        }

        /* JADX INFO: renamed from: X0 */
        final void m15338X0(long j10) {
            if (!AbstractC3620i.f14205d) {
                while ((j10 & (-128)) != 0) {
                    byte[] bArr = this.f14208e;
                    int i10 = this.f14210g;
                    this.f14210g = i10 + 1;
                    bArr[i10] = (byte) ((((int) j10) | 128) & JfifUtil.MARKER_FIRST_BYTE);
                    this.f14211h++;
                    j10 >>>= 7;
                }
                byte[] bArr2 = this.f14208e;
                int i11 = this.f14210g;
                this.f14210g = i11 + 1;
                bArr2[i11] = (byte) j10;
                this.f14211h++;
                return;
            }
            long j11 = this.f14210g;
            while ((j10 & (-128)) != 0) {
                byte[] bArr3 = this.f14208e;
                int i12 = this.f14210g;
                this.f14210g = i12 + 1;
                AbstractC3621i0.m15351H(bArr3, i12, (byte) ((((int) j10) | 128) & JfifUtil.MARKER_FIRST_BYTE));
                j10 >>>= 7;
            }
            byte[] bArr4 = this.f14208e;
            int i13 = this.f14210g;
            this.f14210g = i13 + 1;
            AbstractC3621i0.m15351H(bArr4, i13, (byte) j10);
            this.f14211h += (int) (((long) this.f14210g) - j11);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends IOException {
        private static final long serialVersionUID = -6947486886997889499L;

        c(Throwable th) {
            super("CodedOutputStream was writing to a flat byte array and ran out of space.", th);
        }
    }

    /* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.i$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d extends b {

        /* JADX INFO: renamed from: i */
        private final OutputStream f14212i;

        d(OutputStream outputStream, int i10) {
            super(i10);
            if (outputStream == null) {
                throw new NullPointerException("out");
            }
            this.f14212i = outputStream;
        }

        /* JADX INFO: renamed from: Y0 */
        private void m15339Y0() throws IOException {
            this.f14212i.write(this.f14208e, 0, this.f14210g);
            this.f14210g = 0;
        }

        /* JADX INFO: renamed from: Z0 */
        private void m15340Z0(int i10) throws IOException {
            if (this.f14209f - this.f14210g < i10) {
                m15339Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: A0 */
        public void mo15285A0(int i10, InterfaceC3588J interfaceC3588J) throws IOException {
            mo15297M0(1, 3);
            mo15298N0(2, i10);
            m15342b1(3, interfaceC3588J);
            mo15297M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: B0 */
        public void mo15286B0(int i10, AbstractC3614f abstractC3614f) throws IOException {
            mo15297M0(1, 3);
            mo15298N0(2, i10);
            mo15310e0(3, abstractC3614f);
            mo15297M0(1, 4);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: K0 */
        public void mo15295K0(int i10, String str) throws IOException {
            mo15297M0(i10, 2);
            mo15296L0(str);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: L0 */
        public void mo15296L0(String str) throws IOException {
            int iM15469c;
            try {
                int length = str.length() * 3;
                int iM15254Q = AbstractC3620i.m15254Q(length);
                int i10 = iM15254Q + length;
                int i11 = this.f14209f;
                if (i10 > i11) {
                    byte[] bArr = new byte[length];
                    int iM15468b = AbstractC3623j0.m15468b(str, bArr, 0, length);
                    mo15299O0(iM15468b);
                    mo15079a(bArr, 0, iM15468b);
                    return;
                }
                if (i10 > i11 - this.f14210g) {
                    m15339Y0();
                }
                int iM15254Q2 = AbstractC3620i.m15254Q(str.length());
                int i12 = this.f14210g;
                try {
                    if (iM15254Q2 == iM15254Q) {
                        int i13 = i12 + iM15254Q2;
                        this.f14210g = i13;
                        int iM15468b2 = AbstractC3623j0.m15468b(str, this.f14208e, i13, this.f14209f - i13);
                        this.f14210g = i12;
                        iM15469c = (iM15468b2 - i12) - iM15254Q2;
                        m15337W0(iM15469c);
                        this.f14210g = iM15468b2;
                    } else {
                        iM15469c = AbstractC3623j0.m15469c(str);
                        m15337W0(iM15469c);
                        this.f14210g = AbstractC3623j0.m15468b(str, this.f14208e, this.f14210g, iM15469c);
                    }
                    this.f14211h += iM15469c;
                } catch (AbstractC3623j0.d e10) {
                    this.f14211h -= this.f14210g - i12;
                    this.f14210g = i12;
                    throw e10;
                } catch (ArrayIndexOutOfBoundsException e11) {
                    throw new c(e11);
                }
            } catch (AbstractC3623j0.d e12) {
                m15303W(str, e12);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: M0 */
        public void mo15297M0(int i10, int i11) throws IOException {
            mo15299O0(AbstractC3625k0.m15494c(i10, i11));
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: N0 */
        public void mo15298N0(int i10, int i11) throws IOException {
            m15340Z0(20);
            m15336V0(i10, 0);
            m15337W0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: O0 */
        public void mo15299O0(int i10) throws IOException {
            m15340Z0(5);
            m15337W0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: P0 */
        public void mo15300P0(int i10, long j10) throws IOException {
            m15340Z0(20);
            m15336V0(i10, 0);
            m15338X0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: Q0 */
        public void mo15301Q0(long j10) throws IOException {
            m15340Z0(10);
            m15338X0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: V */
        public void mo15302V() throws IOException {
            if (this.f14210g > 0) {
                m15339Y0();
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: Z */
        public void mo15305Z(byte b10) throws IOException {
            if (this.f14210g == this.f14209f) {
                m15339Y0();
            }
            m15332R0(b10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i, androidx.datastore.preferences.protobuf.AbstractC3612e
        /* JADX INFO: renamed from: a */
        public void mo15079a(byte[] bArr, int i10, int i11) throws IOException {
            m15341a1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: a0 */
        public void mo15306a0(int i10, boolean z10) throws IOException {
            m15340Z0(11);
            m15336V0(i10, 0);
            m15332R0(z10 ? (byte) 1 : (byte) 0);
        }

        /* JADX INFO: renamed from: a1 */
        public void m15341a1(byte[] bArr, int i10, int i11) throws IOException {
            int i12 = this.f14209f;
            int i13 = this.f14210g;
            if (i12 - i13 >= i11) {
                System.arraycopy(bArr, i10, this.f14208e, i13, i11);
                this.f14210g += i11;
                this.f14211h += i11;
                return;
            }
            int i14 = i12 - i13;
            System.arraycopy(bArr, i10, this.f14208e, i13, i14);
            int i15 = i10 + i14;
            int i16 = i11 - i14;
            this.f14210g = this.f14209f;
            this.f14211h += i14;
            m15339Y0();
            if (i16 <= this.f14209f) {
                System.arraycopy(bArr, i15, this.f14208e, 0, i16);
                this.f14210g = i16;
            } else {
                this.f14212i.write(bArr, i15, i16);
            }
            this.f14211h += i16;
        }

        /* JADX INFO: renamed from: b1 */
        public void m15342b1(int i10, InterfaceC3588J interfaceC3588J) throws IOException {
            mo15297M0(i10, 2);
            mo15331z0(interfaceC3588J);
        }

        /* JADX INFO: renamed from: c1 */
        void m15343c1(InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) throws IOException {
            mo15299O0(((AbstractC3604a) interfaceC3588J).mo14981f(interfaceC3602Y));
            interfaceC3602Y.mo14917h(interfaceC3588J, this.f14206a);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: d0 */
        public void mo15309d0(byte[] bArr, int i10, int i11) throws IOException {
            mo15299O0(i11);
            m15341a1(bArr, i10, i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: e0 */
        public void mo15310e0(int i10, AbstractC3614f abstractC3614f) throws IOException {
            mo15297M0(i10, 2);
            mo15311f0(abstractC3614f);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: f0 */
        public void mo15311f0(AbstractC3614f abstractC3614f) throws IOException {
            mo15299O0(abstractC3614f.size());
            abstractC3614f.mo15099z(this);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: k0 */
        public void mo15316k0(int i10, int i11) throws IOException {
            m15340Z0(14);
            m15336V0(i10, 5);
            m15333S0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: l0 */
        public void mo15317l0(int i10) throws IOException {
            m15340Z0(4);
            m15333S0(i10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: m0 */
        public void mo15318m0(int i10, long j10) throws IOException {
            m15340Z0(18);
            m15336V0(i10, 1);
            m15334T0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: n0 */
        public void mo15319n0(long j10) throws IOException {
            m15340Z0(8);
            m15334T0(j10);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: u0 */
        public void mo15326u0(int i10, int i11) throws IOException {
            m15340Z0(20);
            m15336V0(i10, 0);
            m15335U0(i11);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: v0 */
        public void mo15327v0(int i10) throws IOException {
            if (i10 >= 0) {
                mo15299O0(i10);
            } else {
                mo15301Q0(i10);
            }
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: y0 */
        void mo15330y0(int i10, InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) throws IOException {
            mo15297M0(i10, 2);
            m15343c1(interfaceC3588J, interfaceC3602Y);
        }

        @Override // androidx.datastore.preferences.protobuf.AbstractC3620i
        /* JADX INFO: renamed from: z0 */
        public void mo15331z0(InterfaceC3588J interfaceC3588J) throws IOException {
            mo15299O0(interfaceC3588J.mo14841c());
            interfaceC3588J.mo14842d(this);
        }
    }

    /* JADX INFO: renamed from: A */
    public static int m15238A(InterfaceC3588J interfaceC3588J) {
        return m15283y(interfaceC3588J.mo14841c());
    }

    /* JADX INFO: renamed from: B */
    static int m15239B(InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        return m15283y(((AbstractC3604a) interfaceC3588J).mo14981f(interfaceC3602Y));
    }

    /* JADX INFO: renamed from: C */
    static int m15240C(int i10) {
        if (i10 > 4096) {
            return 4096;
        }
        return i10;
    }

    /* JADX INFO: renamed from: D */
    public static int m15241D(int i10, AbstractC3614f abstractC3614f) {
        return (m15252O(1) * 2) + m15253P(2, i10) + m15264f(3, abstractC3614f);
    }

    /* JADX INFO: renamed from: E */
    public static int m15242E(int i10, int i11) {
        return m15252O(i10) + m15243F(i11);
    }

    /* JADX INFO: renamed from: F */
    public static int m15243F(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: G */
    public static int m15244G(int i10, long j10) {
        return m15252O(i10) + m15245H(j10);
    }

    /* JADX INFO: renamed from: H */
    public static int m15245H(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: I */
    public static int m15246I(int i10, int i11) {
        return m15252O(i10) + m15247J(i11);
    }

    /* JADX INFO: renamed from: J */
    public static int m15247J(int i10) {
        return m15254Q(m15257T(i10));
    }

    /* JADX INFO: renamed from: K */
    public static int m15248K(int i10, long j10) {
        return m15252O(i10) + m15249L(j10);
    }

    /* JADX INFO: renamed from: L */
    public static int m15249L(long j10) {
        return m15256S(m15258U(j10));
    }

    /* JADX INFO: renamed from: M */
    public static int m15250M(int i10, String str) {
        return m15252O(i10) + m15251N(str);
    }

    /* JADX INFO: renamed from: N */
    public static int m15251N(String str) {
        int length;
        try {
            length = AbstractC3623j0.m15469c(str);
        } catch (AbstractC3623j0.d unused) {
            length = str.getBytes(AbstractC3636u.f14373b).length;
        }
        return m15283y(length);
    }

    /* JADX INFO: renamed from: O */
    public static int m15252O(int i10) {
        return m15254Q(AbstractC3625k0.m15494c(i10, 0));
    }

    /* JADX INFO: renamed from: P */
    public static int m15253P(int i10, int i11) {
        return m15252O(i10) + m15254Q(i11);
    }

    /* JADX INFO: renamed from: Q */
    public static int m15254Q(int i10) {
        return (352 - (Integer.numberOfLeadingZeros(i10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: R */
    public static int m15255R(int i10, long j10) {
        return m15252O(i10) + m15256S(j10);
    }

    /* JADX INFO: renamed from: S */
    public static int m15256S(long j10) {
        return (640 - (Long.numberOfLeadingZeros(j10) * 9)) >>> 6;
    }

    /* JADX INFO: renamed from: T */
    public static int m15257T(int i10) {
        return (i10 >> 31) ^ (i10 << 1);
    }

    /* JADX INFO: renamed from: U */
    public static long m15258U(long j10) {
        return (j10 >> 63) ^ (j10 << 1);
    }

    /* JADX INFO: renamed from: Y */
    public static AbstractC3620i m15259Y(OutputStream outputStream, int i10) {
        return new d(outputStream, i10);
    }

    /* JADX INFO: renamed from: c */
    public static int m15261c(int i10, boolean z10) {
        return m15252O(i10) + m15262d(z10);
    }

    /* JADX INFO: renamed from: d */
    public static int m15262d(boolean z10) {
        return 1;
    }

    /* JADX INFO: renamed from: e */
    public static int m15263e(byte[] bArr) {
        return m15283y(bArr.length);
    }

    /* JADX INFO: renamed from: f */
    public static int m15264f(int i10, AbstractC3614f abstractC3614f) {
        return m15252O(i10) + m15265g(abstractC3614f);
    }

    /* JADX INFO: renamed from: g */
    public static int m15265g(AbstractC3614f abstractC3614f) {
        return m15283y(abstractC3614f.size());
    }

    /* JADX INFO: renamed from: h */
    public static int m15266h(int i10, double d10) {
        return m15252O(i10) + m15267i(d10);
    }

    /* JADX INFO: renamed from: i */
    public static int m15267i(double d10) {
        return 8;
    }

    /* JADX INFO: renamed from: j */
    public static int m15268j(int i10, int i11) {
        return m15252O(i10) + m15269k(i11);
    }

    /* JADX INFO: renamed from: k */
    public static int m15269k(int i10) {
        return m15280v(i10);
    }

    /* JADX INFO: renamed from: l */
    public static int m15270l(int i10, int i11) {
        return m15252O(i10) + m15271m(i11);
    }

    /* JADX INFO: renamed from: m */
    public static int m15271m(int i10) {
        return 4;
    }

    /* JADX INFO: renamed from: n */
    public static int m15272n(int i10, long j10) {
        return m15252O(i10) + m15273o(j10);
    }

    /* JADX INFO: renamed from: o */
    public static int m15273o(long j10) {
        return 8;
    }

    /* JADX INFO: renamed from: p */
    public static int m15274p(int i10, float f10) {
        return m15252O(i10) + m15275q(f10);
    }

    /* JADX INFO: renamed from: q */
    public static int m15275q(float f10) {
        return 4;
    }

    /* JADX INFO: renamed from: r */
    static int m15276r(int i10, InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        return (m15252O(i10) * 2) + m15278t(interfaceC3588J, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: s */
    public static int m15277s(InterfaceC3588J interfaceC3588J) {
        return interfaceC3588J.mo14841c();
    }

    /* JADX INFO: renamed from: t */
    static int m15278t(InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        return ((AbstractC3604a) interfaceC3588J).mo14981f(interfaceC3602Y);
    }

    /* JADX INFO: renamed from: u */
    public static int m15279u(int i10, int i11) {
        return m15252O(i10) + m15280v(i11);
    }

    /* JADX INFO: renamed from: v */
    public static int m15280v(int i10) {
        return m15256S(i10);
    }

    /* JADX INFO: renamed from: w */
    public static int m15281w(int i10, long j10) {
        return m15252O(i10) + m15282x(j10);
    }

    /* JADX INFO: renamed from: x */
    public static int m15282x(long j10) {
        return m15256S(j10);
    }

    /* JADX INFO: renamed from: y */
    static int m15283y(int i10) {
        return m15254Q(i10) + i10;
    }

    /* JADX INFO: renamed from: z */
    static int m15284z(int i10, InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        return m15252O(i10) + m15239B(interfaceC3588J, interfaceC3602Y);
    }

    /* JADX INFO: renamed from: A0 */
    public abstract void mo15285A0(int i10, InterfaceC3588J interfaceC3588J);

    /* JADX INFO: renamed from: B0 */
    public abstract void mo15286B0(int i10, AbstractC3614f abstractC3614f);

    /* JADX INFO: renamed from: C0 */
    public final void m15287C0(int i10, int i11) {
        mo15316k0(i10, i11);
    }

    /* JADX INFO: renamed from: D0 */
    public final void m15288D0(int i10) {
        mo15317l0(i10);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m15289E0(int i10, long j10) {
        mo15318m0(i10, j10);
    }

    /* JADX INFO: renamed from: F0 */
    public final void m15290F0(long j10) {
        mo15319n0(j10);
    }

    /* JADX INFO: renamed from: G0 */
    public final void m15291G0(int i10, int i11) {
        mo15298N0(i10, m15257T(i11));
    }

    /* JADX INFO: renamed from: H0 */
    public final void m15292H0(int i10) {
        mo15299O0(m15257T(i10));
    }

    /* JADX INFO: renamed from: I0 */
    public final void m15293I0(int i10, long j10) {
        mo15300P0(i10, m15258U(j10));
    }

    /* JADX INFO: renamed from: J0 */
    public final void m15294J0(long j10) {
        mo15301Q0(m15258U(j10));
    }

    /* JADX INFO: renamed from: K0 */
    public abstract void mo15295K0(int i10, String str);

    /* JADX INFO: renamed from: L0 */
    public abstract void mo15296L0(String str);

    /* JADX INFO: renamed from: M0 */
    public abstract void mo15297M0(int i10, int i11);

    /* JADX INFO: renamed from: N0 */
    public abstract void mo15298N0(int i10, int i11);

    /* JADX INFO: renamed from: O0 */
    public abstract void mo15299O0(int i10);

    /* JADX INFO: renamed from: P0 */
    public abstract void mo15300P0(int i10, long j10);

    /* JADX INFO: renamed from: Q0 */
    public abstract void mo15301Q0(long j10);

    /* JADX INFO: renamed from: V */
    public abstract void mo15302V();

    /* JADX INFO: renamed from: W */
    final void m15303W(String str, AbstractC3623j0.d dVar) throws c {
        f14204c.log(Level.WARNING, "Converting ill-formed UTF-16. Your Protocol Buffer will not round trip correctly!", (Throwable) dVar);
        byte[] bytes = str.getBytes(AbstractC3636u.f14373b);
        try {
            mo15299O0(bytes.length);
            mo15079a(bytes, 0, bytes.length);
        } catch (IndexOutOfBoundsException e10) {
            throw new c(e10);
        }
    }

    /* JADX INFO: renamed from: X */
    boolean m15304X() {
        return this.f14207b;
    }

    /* JADX INFO: renamed from: Z */
    public abstract void mo15305Z(byte b10);

    @Override // androidx.datastore.preferences.protobuf.AbstractC3612e
    /* JADX INFO: renamed from: a */
    public abstract void mo15079a(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: a0 */
    public abstract void mo15306a0(int i10, boolean z10);

    /* JADX INFO: renamed from: b0 */
    public final void m15307b0(boolean z10) {
        mo15305Z(z10 ? (byte) 1 : (byte) 0);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m15308c0(byte[] bArr) {
        mo15309d0(bArr, 0, bArr.length);
    }

    /* JADX INFO: renamed from: d0 */
    abstract void mo15309d0(byte[] bArr, int i10, int i11);

    /* JADX INFO: renamed from: e0 */
    public abstract void mo15310e0(int i10, AbstractC3614f abstractC3614f);

    /* JADX INFO: renamed from: f0 */
    public abstract void mo15311f0(AbstractC3614f abstractC3614f);

    /* JADX INFO: renamed from: g0 */
    public final void m15312g0(int i10, double d10) {
        mo15318m0(i10, Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: h0 */
    public final void m15313h0(double d10) {
        mo15319n0(Double.doubleToRawLongBits(d10));
    }

    /* JADX INFO: renamed from: i0 */
    public final void m15314i0(int i10, int i11) {
        mo15326u0(i10, i11);
    }

    /* JADX INFO: renamed from: j0 */
    public final void m15315j0(int i10) {
        mo15327v0(i10);
    }

    /* JADX INFO: renamed from: k0 */
    public abstract void mo15316k0(int i10, int i11);

    /* JADX INFO: renamed from: l0 */
    public abstract void mo15317l0(int i10);

    /* JADX INFO: renamed from: m0 */
    public abstract void mo15318m0(int i10, long j10);

    /* JADX INFO: renamed from: n0 */
    public abstract void mo15319n0(long j10);

    /* JADX INFO: renamed from: o0 */
    public final void m15320o0(int i10, float f10) {
        mo15316k0(i10, Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: p0 */
    public final void m15321p0(float f10) {
        mo15317l0(Float.floatToRawIntBits(f10));
    }

    /* JADX INFO: renamed from: q0 */
    public final void m15322q0(int i10, InterfaceC3588J interfaceC3588J) {
        mo15297M0(i10, 3);
        m15324s0(interfaceC3588J);
        mo15297M0(i10, 4);
    }

    /* JADX INFO: renamed from: r0 */
    final void m15323r0(int i10, InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        mo15297M0(i10, 3);
        m15325t0(interfaceC3588J, interfaceC3602Y);
        mo15297M0(i10, 4);
    }

    /* JADX INFO: renamed from: s0 */
    public final void m15324s0(InterfaceC3588J interfaceC3588J) {
        interfaceC3588J.mo14842d(this);
    }

    /* JADX INFO: renamed from: t0 */
    final void m15325t0(InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y) {
        interfaceC3602Y.mo14917h(interfaceC3588J, this.f14206a);
    }

    /* JADX INFO: renamed from: u0 */
    public abstract void mo15326u0(int i10, int i11);

    /* JADX INFO: renamed from: v0 */
    public abstract void mo15327v0(int i10);

    /* JADX INFO: renamed from: w0 */
    public final void m15328w0(int i10, long j10) {
        mo15300P0(i10, j10);
    }

    /* JADX INFO: renamed from: x0 */
    public final void m15329x0(long j10) {
        mo15301Q0(j10);
    }

    /* JADX INFO: renamed from: y0 */
    abstract void mo15330y0(int i10, InterfaceC3588J interfaceC3588J, InterfaceC3602Y interfaceC3602Y);

    /* JADX INFO: renamed from: z0 */
    public abstract void mo15331z0(InterfaceC3588J interfaceC3588J);

    private AbstractC3620i() {
    }
}
