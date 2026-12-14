package p474m9;

import com.google.android.gms.common.api.Api;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;

/* JADX INFO: renamed from: m9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C8292e {

    /* JADX INFO: renamed from: d */
    private int f31385d;

    /* JADX INFO: renamed from: f */
    private final InputStream f31387f;

    /* JADX INFO: renamed from: g */
    private int f31388g;

    /* JADX INFO: renamed from: k */
    private int f31392k;

    /* JADX INFO: renamed from: h */
    private boolean f31389h = false;

    /* JADX INFO: renamed from: j */
    private int f31391j = Api.BaseClientBuilder.API_PRIORITY_OTHER;

    /* JADX INFO: renamed from: l */
    private int f31393l = 64;

    /* JADX INFO: renamed from: m */
    private int f31394m = 67108864;

    /* JADX INFO: renamed from: a */
    private final byte[] f31382a = new byte[4096];

    /* JADX INFO: renamed from: c */
    private int f31384c = 0;

    /* JADX INFO: renamed from: e */
    private int f31386e = 0;

    /* JADX INFO: renamed from: i */
    private int f31390i = 0;

    /* JADX INFO: renamed from: b */
    private final boolean f31383b = false;

    private C8292e(InputStream inputStream) {
        this.f31387f = inputStream;
    }

    /* JADX INFO: renamed from: A */
    public static int m35536A(int i10, InputStream inputStream) throws IOException {
        if ((i10 & 128) == 0) {
            return i10;
        }
        int i11 = i10 & 127;
        int i12 = 7;
        while (i12 < 32) {
            int i13 = inputStream.read();
            if (i13 == -1) {
                throw C8298k.m35735k();
            }
            i11 |= (i13 & 127) << i12;
            if ((i13 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        while (i12 < 64) {
            int i14 = inputStream.read();
            if (i14 == -1) {
                throw C8298k.m35735k();
            }
            if ((i14 & 128) == 0) {
                return i11;
            }
            i12 += 7;
        }
        throw C8298k.m35731f();
    }

    /* JADX INFO: renamed from: M */
    private void m35537M() {
        int i10 = this.f31384c + this.f31385d;
        this.f31384c = i10;
        int i11 = this.f31390i + i10;
        int i12 = this.f31391j;
        if (i11 <= i12) {
            this.f31385d = 0;
            return;
        }
        int i13 = i11 - i12;
        this.f31385d = i13;
        this.f31384c = i10 - i13;
    }

    /* JADX INFO: renamed from: N */
    private void m35538N(int i10) throws C8298k {
        if (!m35540S(i10)) {
            throw C8298k.m35735k();
        }
    }

    /* JADX INFO: renamed from: R */
    private void m35539R(int i10) throws C8298k {
        if (i10 < 0) {
            throw C8298k.m35732g();
        }
        int i11 = this.f31390i;
        int i12 = this.f31386e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f31391j;
        if (i13 > i14) {
            m35559Q((i14 - i11) - i12);
            throw C8298k.m35735k();
        }
        int i15 = this.f31384c;
        int i16 = i15 - i12;
        this.f31386e = i15;
        m35538N(1);
        while (true) {
            int i17 = i10 - i16;
            int i18 = this.f31384c;
            if (i17 <= i18) {
                this.f31386e = i17;
                return;
            } else {
                i16 += i18;
                this.f31386e = i18;
                m35538N(1);
            }
        }
    }

    /* JADX INFO: renamed from: S */
    private boolean m35540S(int i10) throws IOException {
        int i11 = this.f31386e;
        int i12 = i11 + i10;
        int i13 = this.f31384c;
        if (i12 <= i13) {
            StringBuilder sb2 = new StringBuilder(77);
            sb2.append("refillBuffer() called when ");
            sb2.append(i10);
            sb2.append(" bytes were already available in buffer");
            throw new IllegalStateException(sb2.toString());
        }
        if (this.f31390i + i11 + i10 <= this.f31391j && this.f31387f != null) {
            if (i11 > 0) {
                if (i13 > i11) {
                    byte[] bArr = this.f31382a;
                    System.arraycopy(bArr, i11, bArr, 0, i13 - i11);
                }
                this.f31390i += i11;
                this.f31384c -= i11;
                this.f31386e = 0;
            }
            InputStream inputStream = this.f31387f;
            byte[] bArr2 = this.f31382a;
            int i14 = this.f31384c;
            int i15 = inputStream.read(bArr2, i14, bArr2.length - i14);
            if (i15 == 0 || i15 < -1 || i15 > this.f31382a.length) {
                StringBuilder sb3 = new StringBuilder(102);
                sb3.append("InputStream#read(byte[]) returned invalid result: ");
                sb3.append(i15);
                sb3.append("\nThe InputStream implementation is buggy.");
                throw new IllegalStateException(sb3.toString());
            }
            if (i15 > 0) {
                this.f31384c += i15;
                if ((this.f31390i + i10) - this.f31394m > 0) {
                    throw C8298k.m35734j();
                }
                m35537M();
                if (this.f31384c >= i10) {
                    return true;
                }
                return m35540S(i10);
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: b */
    public static int m35541b(int i10) {
        return (-(i10 & 1)) ^ (i10 >>> 1);
    }

    /* JADX INFO: renamed from: c */
    public static long m35542c(long j10) {
        return (-(j10 & 1)) ^ (j10 >>> 1);
    }

    /* JADX INFO: renamed from: d */
    private void m35543d(int i10) throws C8298k {
        if (this.f31384c - this.f31386e < i10) {
            m35538N(i10);
        }
    }

    /* JADX INFO: renamed from: g */
    public static C8292e m35544g(InputStream inputStream) {
        return new C8292e(inputStream);
    }

    /* JADX INFO: renamed from: w */
    private byte[] m35545w(int i10) throws C8298k {
        if (i10 <= 0) {
            if (i10 == 0) {
                return AbstractC8297j.f31430a;
            }
            throw C8298k.m35732g();
        }
        int i11 = this.f31390i;
        int i12 = this.f31386e;
        int i13 = i11 + i12 + i10;
        int i14 = this.f31391j;
        if (i13 > i14) {
            m35559Q((i14 - i11) - i12);
            throw C8298k.m35735k();
        }
        if (i10 < 4096) {
            byte[] bArr = new byte[i10];
            int i15 = this.f31384c - i12;
            System.arraycopy(this.f31382a, i12, bArr, 0, i15);
            this.f31386e = this.f31384c;
            int i16 = i10 - i15;
            m35543d(i16);
            System.arraycopy(this.f31382a, 0, bArr, i15, i16);
            this.f31386e = i16;
            return bArr;
        }
        int i17 = this.f31384c;
        this.f31390i = i11 + i17;
        this.f31386e = 0;
        this.f31384c = 0;
        int length = i17 - i12;
        int i18 = i10 - length;
        ArrayList<byte[]> arrayList = new ArrayList();
        while (i18 > 0) {
            int iMin = Math.min(i18, 4096);
            byte[] bArr2 = new byte[iMin];
            int i19 = 0;
            while (i19 < iMin) {
                InputStream inputStream = this.f31387f;
                int i20 = inputStream == null ? -1 : inputStream.read(bArr2, i19, iMin - i19);
                if (i20 == -1) {
                    throw C8298k.m35735k();
                }
                this.f31390i += i20;
                i19 += i20;
            }
            i18 -= iMin;
            arrayList.add(bArr2);
        }
        byte[] bArr3 = new byte[i10];
        System.arraycopy(this.f31382a, i12, bArr3, 0, length);
        for (byte[] bArr4 : arrayList) {
            System.arraycopy(bArr4, 0, bArr3, length, bArr4.length);
            length += bArr4.length;
        }
        return bArr3;
    }

    /* JADX INFO: renamed from: B */
    public long m35546B() {
        long j10;
        long j11;
        long j12;
        int i10 = this.f31386e;
        int i11 = this.f31384c;
        if (i11 != i10) {
            byte[] bArr = this.f31382a;
            int i12 = i10 + 1;
            byte b10 = bArr[i10];
            if (b10 >= 0) {
                this.f31386e = i12;
                return b10;
            }
            if (i11 - i12 >= 9) {
                int i13 = i10 + 2;
                long j13 = (bArr[i12] << 7) ^ b10;
                if (j13 >= 0) {
                    int i14 = i10 + 3;
                    long j14 = j13 ^ ((long) (bArr[i13] << 14));
                    if (j14 >= 0) {
                        j12 = 16256;
                    } else {
                        i13 = i10 + 4;
                        j13 = j14 ^ ((long) (bArr[i14] << 21));
                        if (j13 < 0) {
                            j11 = -2080896;
                        } else {
                            i14 = i10 + 5;
                            j14 = j13 ^ (((long) bArr[i13]) << 28);
                            if (j14 >= 0) {
                                j12 = 266354560;
                            } else {
                                i13 = i10 + 6;
                                j13 = j14 ^ (((long) bArr[i14]) << 35);
                                if (j13 >= 0) {
                                    i14 = i10 + 7;
                                    j14 = j13 ^ (((long) bArr[i13]) << 42);
                                    if (j14 >= 0) {
                                        j12 = 4363953127296L;
                                    } else {
                                        i13 = i10 + 8;
                                        j13 = j14 ^ (((long) bArr[i14]) << 49);
                                        if (j13 < 0) {
                                            j11 = -558586000294016L;
                                        } else {
                                            i14 = i10 + 9;
                                            long j15 = (j13 ^ (((long) bArr[i13]) << 56)) ^ 71499008037633920L;
                                            if (j15 < 0) {
                                                i13 = i10 + 10;
                                                if (bArr[i14] >= 0) {
                                                    j10 = j15;
                                                }
                                            } else {
                                                j10 = j15;
                                                i13 = i14;
                                            }
                                        }
                                    }
                                    this.f31386e = i13;
                                    return j10;
                                }
                                j11 = -34093383808L;
                            }
                        }
                    }
                    j10 = j14 ^ j12;
                    i13 = i14;
                    this.f31386e = i13;
                    return j10;
                }
                j11 = -128;
                j10 = j13 ^ j11;
                this.f31386e = i13;
                return j10;
            }
        }
        return m35547C();
    }

    /* JADX INFO: renamed from: C */
    long m35547C() throws C8298k {
        long j10 = 0;
        for (int i10 = 0; i10 < 64; i10 += 7) {
            byte bM35577v = m35577v();
            j10 |= ((long) (bM35577v & 127)) << i10;
            if ((bM35577v & 128) == 0) {
                return j10;
            }
        }
        throw C8298k.m35731f();
    }

    /* JADX INFO: renamed from: D */
    public int m35548D() {
        return m35578x();
    }

    /* JADX INFO: renamed from: E */
    public long m35549E() {
        return m35579y();
    }

    /* JADX INFO: renamed from: F */
    public int m35550F() {
        return m35541b(m35580z());
    }

    /* JADX INFO: renamed from: G */
    public long m35551G() {
        return m35542c(m35546B());
    }

    /* JADX INFO: renamed from: H */
    public String m35552H() {
        int iM35580z = m35580z();
        int i10 = this.f31384c;
        int i11 = this.f31386e;
        if (iM35580z > i10 - i11 || iM35580z <= 0) {
            return iM35580z == 0 ? "" : new String(m35545w(iM35580z), "UTF-8");
        }
        String str = new String(this.f31382a, i11, iM35580z, "UTF-8");
        this.f31386e += iM35580z;
        return str;
    }

    /* JADX INFO: renamed from: I */
    public String m35553I() throws C8298k {
        byte[] bArrM35545w;
        int iM35580z = m35580z();
        int i10 = this.f31386e;
        if (iM35580z <= this.f31384c - i10 && iM35580z > 0) {
            bArrM35545w = this.f31382a;
            this.f31386e = i10 + iM35580z;
        } else {
            if (iM35580z == 0) {
                return "";
            }
            bArrM35545w = m35545w(iM35580z);
            i10 = 0;
        }
        if (AbstractC8311x.m35805f(bArrM35545w, i10, i10 + iM35580z)) {
            return new String(bArrM35545w, i10, iM35580z, "UTF-8");
        }
        throw C8298k.m35729d();
    }

    /* JADX INFO: renamed from: J */
    public int m35554J() throws C8298k {
        if (m35562f()) {
            this.f31388g = 0;
            return 0;
        }
        int iM35580z = m35580z();
        this.f31388g = iM35580z;
        if (AbstractC8312y.m35809a(iM35580z) != 0) {
            return this.f31388g;
        }
        throw C8298k.m35728c();
    }

    /* JADX INFO: renamed from: K */
    public int m35555K() {
        return m35580z();
    }

    /* JADX INFO: renamed from: L */
    public long m35556L() {
        return m35546B();
    }

    /* JADX INFO: renamed from: O */
    public boolean m35557O(int i10, C8293f c8293f) throws C8298k {
        int iM35810b = AbstractC8312y.m35810b(i10);
        if (iM35810b == 0) {
            long jM35574s = m35574s();
            c8293f.m35646n0(i10);
            c8293f.m35657y0(jM35574s);
            return true;
        }
        if (iM35810b == 1) {
            long jM35579y = m35579y();
            c8293f.m35646n0(i10);
            c8293f.m35627U(jM35579y);
            return true;
        }
        if (iM35810b == 2) {
            AbstractC8291d abstractC8291dM35566k = m35566k();
            c8293f.m35646n0(i10);
            c8293f.m35621O(abstractC8291dM35566k);
            return true;
        }
        if (iM35810b == 3) {
            c8293f.m35646n0(i10);
            m35558P(c8293f);
            int iM35811c = AbstractC8312y.m35811c(AbstractC8312y.m35809a(i10), 4);
            m35560a(iM35811c);
            c8293f.m35646n0(iM35811c);
            return true;
        }
        if (iM35810b == 4) {
            return false;
        }
        if (iM35810b != 5) {
            throw C8298k.m35730e();
        }
        int iM35578x = m35578x();
        c8293f.m35646n0(i10);
        c8293f.m35626T(iM35578x);
        return true;
    }

    /* JADX INFO: renamed from: P */
    public void m35558P(C8293f c8293f) throws C8298k {
        int iM35554J;
        do {
            iM35554J = m35554J();
            if (iM35554J == 0) {
                return;
            }
        } while (m35557O(iM35554J, c8293f));
    }

    /* JADX INFO: renamed from: Q */
    public void m35559Q(int i10) throws C8298k {
        int i11 = this.f31384c;
        int i12 = this.f31386e;
        if (i10 > i11 - i12 || i10 < 0) {
            m35539R(i10);
        } else {
            this.f31386e = i12 + i10;
        }
    }

    /* JADX INFO: renamed from: a */
    public void m35560a(int i10) throws C8298k {
        if (this.f31388g != i10) {
            throw C8298k.m35727b();
        }
    }

    /* JADX INFO: renamed from: e */
    public int m35561e() {
        int i10 = this.f31391j;
        if (i10 == Integer.MAX_VALUE) {
            return -1;
        }
        return i10 - (this.f31390i + this.f31386e);
    }

    /* JADX INFO: renamed from: f */
    public boolean m35562f() {
        return this.f31386e == this.f31384c && !m35540S(1);
    }

    /* JADX INFO: renamed from: h */
    public void m35563h(int i10) {
        this.f31391j = i10;
        m35537M();
    }

    /* JADX INFO: renamed from: i */
    public int m35564i(int i10) throws C8298k {
        if (i10 < 0) {
            throw C8298k.m35732g();
        }
        int i11 = i10 + this.f31390i + this.f31386e;
        int i12 = this.f31391j;
        if (i11 > i12) {
            throw C8298k.m35735k();
        }
        this.f31391j = i11;
        m35537M();
        return i12;
    }

    /* JADX INFO: renamed from: j */
    public boolean m35565j() {
        return m35546B() != 0;
    }

    /* JADX INFO: renamed from: k */
    public AbstractC8291d m35566k() {
        int iM35580z = m35580z();
        int i10 = this.f31384c;
        int i11 = this.f31386e;
        if (iM35580z > i10 - i11 || iM35580z <= 0) {
            return iM35580z == 0 ? AbstractC8291d.f31375a : new C8302o(m35545w(iM35580z));
        }
        AbstractC8291d c8290c = (this.f31383b && this.f31389h) ? new C8290c(this.f31382a, this.f31386e, iM35580z) : AbstractC8291d.m35516f(this.f31382a, i11, iM35580z);
        this.f31386e += iM35580z;
        return c8290c;
    }

    /* JADX INFO: renamed from: l */
    public double m35567l() {
        return Double.longBitsToDouble(m35579y());
    }

    /* JADX INFO: renamed from: m */
    public int m35568m() {
        return m35580z();
    }

    /* JADX INFO: renamed from: n */
    public int m35569n() {
        return m35578x();
    }

    /* JADX INFO: renamed from: o */
    public long m35570o() {
        return m35579y();
    }

    /* JADX INFO: renamed from: p */
    public float m35571p() {
        return Float.intBitsToFloat(m35578x());
    }

    /* JADX INFO: renamed from: q */
    public void m35572q(int i10, InterfaceC8303p.a aVar, C8294g c8294g) throws C8298k {
        int i11 = this.f31392k;
        if (i11 >= this.f31393l) {
            throw C8298k.m35733h();
        }
        this.f31392k = i11 + 1;
        aVar.mo27693i(this, c8294g);
        m35560a(AbstractC8312y.m35811c(i10, 4));
        this.f31392k--;
    }

    /* JADX INFO: renamed from: r */
    public int m35573r() {
        return m35580z();
    }

    /* JADX INFO: renamed from: s */
    public long m35574s() {
        return m35546B();
    }

    /* JADX INFO: renamed from: t */
    public InterfaceC8303p m35575t(InterfaceC8305r interfaceC8305r, C8294g c8294g) throws C8298k {
        int iM35580z = m35580z();
        if (this.f31392k >= this.f31393l) {
            throw C8298k.m35733h();
        }
        int iM35564i = m35564i(iM35580z);
        this.f31392k++;
        InterfaceC8303p interfaceC8303p = (InterfaceC8303p) interfaceC8305r.mo27673c(this, c8294g);
        m35560a(0);
        this.f31392k--;
        m35563h(iM35564i);
        return interfaceC8303p;
    }

    /* JADX INFO: renamed from: u */
    public void m35576u(InterfaceC8303p.a aVar, C8294g c8294g) throws C8298k {
        int iM35580z = m35580z();
        if (this.f31392k >= this.f31393l) {
            throw C8298k.m35733h();
        }
        int iM35564i = m35564i(iM35580z);
        this.f31392k++;
        aVar.mo27693i(this, c8294g);
        m35560a(0);
        this.f31392k--;
        m35563h(iM35564i);
    }

    /* JADX INFO: renamed from: v */
    public byte m35577v() throws C8298k {
        if (this.f31386e == this.f31384c) {
            m35538N(1);
        }
        byte[] bArr = this.f31382a;
        int i10 = this.f31386e;
        this.f31386e = i10 + 1;
        return bArr[i10];
    }

    /* JADX INFO: renamed from: x */
    public int m35578x() throws C8298k {
        int i10 = this.f31386e;
        if (this.f31384c - i10 < 4) {
            m35538N(4);
            i10 = this.f31386e;
        }
        byte[] bArr = this.f31382a;
        this.f31386e = i10 + 4;
        return (bArr[i10] & 255) | ((bArr[i10 + 1] & 255) << 8) | ((bArr[i10 + 2] & 255) << 16) | ((bArr[i10 + 3] & 255) << 24);
    }

    /* JADX INFO: renamed from: y */
    public long m35579y() throws C8298k {
        int i10 = this.f31386e;
        if (this.f31384c - i10 < 8) {
            m35538N(8);
            i10 = this.f31386e;
        }
        byte[] bArr = this.f31382a;
        this.f31386e = i10 + 8;
        return ((((long) bArr[i10 + 7]) & 255) << 56) | (((long) bArr[i10]) & 255) | ((((long) bArr[i10 + 1]) & 255) << 8) | ((((long) bArr[i10 + 2]) & 255) << 16) | ((((long) bArr[i10 + 3]) & 255) << 24) | ((((long) bArr[i10 + 4]) & 255) << 32) | ((((long) bArr[i10 + 5]) & 255) << 40) | ((((long) bArr[i10 + 6]) & 255) << 48);
    }

    /* JADX INFO: renamed from: z */
    public int m35580z() {
        int i10;
        int i11 = this.f31386e;
        int i12 = this.f31384c;
        if (i12 != i11) {
            byte[] bArr = this.f31382a;
            int i13 = i11 + 1;
            byte b10 = bArr[i11];
            if (b10 >= 0) {
                this.f31386e = i13;
                return b10;
            }
            if (i12 - i13 >= 9) {
                int i14 = i11 + 2;
                int i15 = (bArr[i13] << 7) ^ b10;
                long j10 = i15;
                if (j10 < 0) {
                    i10 = (int) ((-128) ^ j10);
                } else {
                    int i16 = i11 + 3;
                    int i17 = (bArr[i14] << 14) ^ i15;
                    long j11 = i17;
                    if (j11 >= 0) {
                        i10 = (int) (16256 ^ j11);
                    } else {
                        int i18 = i11 + 4;
                        int i19 = i17 ^ (bArr[i16] << 21);
                        long j12 = i19;
                        if (j12 < 0) {
                            i10 = (int) ((-2080896) ^ j12);
                        } else {
                            i16 = i11 + 5;
                            byte b11 = bArr[i18];
                            int i20 = (int) (((long) (i19 ^ (b11 << 28))) ^ 266354560);
                            if (b11 < 0) {
                                i18 = i11 + 6;
                                if (bArr[i16] < 0) {
                                    i16 = i11 + 7;
                                    if (bArr[i18] < 0) {
                                        i18 = i11 + 8;
                                        if (bArr[i16] < 0) {
                                            i16 = i11 + 9;
                                            if (bArr[i18] < 0) {
                                                int i21 = i11 + 10;
                                                if (bArr[i16] >= 0) {
                                                    i14 = i21;
                                                    i10 = i20;
                                                }
                                            }
                                        }
                                    }
                                }
                                i10 = i20;
                            }
                            i10 = i20;
                        }
                        i14 = i18;
                    }
                    i14 = i16;
                }
                this.f31386e = i14;
                return i10;
            }
        }
        return (int) m35547C();
    }
}
