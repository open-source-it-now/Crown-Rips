package p387fa;

import com.facebook.imageutils.JfifUtil;
import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: renamed from: fa.D */
/* JADX INFO: loaded from: classes3.dex */
public class C6537D {

    /* JADX INFO: renamed from: a */
    private final InputStream f25746a;

    /* JADX INFO: renamed from: b */
    private final int f25747b;

    /* JADX INFO: renamed from: c */
    private final byte[][] f25748c;

    C6537D(InputStream inputStream, int i10, byte[][] bArr) {
        this.f25746a = inputStream;
        this.f25747b = i10;
        this.f25748c = bArr;
    }

    /* JADX INFO: renamed from: i */
    private void m28835i(boolean z10) {
        InputStream inputStream = this.f25746a;
        if (inputStream instanceof C6556M0) {
            ((C6556M0) inputStream).m28886i(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    InterfaceC6581e m28836a(int i10) throws IOException {
        m28835i(false);
        int iM28943B = C6599n.m28943B(this.f25746a, i10);
        int iM28947v = C6599n.m28947v(this.f25746a, this.f25747b, iM28943B == 3 || iM28943B == 4 || iM28943B == 16 || iM28943B == 17 || iM28943B == 8);
        if (iM28947v < 0) {
            if ((i10 & 32) == 0) {
                throw new IOException("indefinite-length primitive encoding encountered");
            }
            C6537D c6537d = new C6537D(new C6556M0(this.f25746a, this.f25747b), this.f25747b, this.f25748c);
            int i11 = i10 & JfifUtil.MARKER_SOFn;
            return i11 != 0 ? new C6574a0(i11, iM28943B, c6537d) : c6537d.m28840e(iM28943B);
        }
        C6552K0 c6552k0 = new C6552K0(this.f25746a, iM28947v, this.f25747b);
        if ((i10 & 224) == 0) {
            return m28841f(iM28943B, c6552k0);
        }
        C6537D c6537d2 = new C6537D(c6552k0, c6552k0.m28894c(), this.f25748c);
        int i12 = i10 & JfifUtil.MARKER_SOFn;
        if (i12 != 0) {
            return new C6550J0(i12, iM28943B, (i10 & 32) != 0, c6537d2);
        }
        return c6537d2.m28839d(iM28943B);
    }

    /* JADX INFO: renamed from: b */
    AbstractC6621y m28837b(int i10, int i11, boolean z10) {
        return !z10 ? AbstractC6543G.m28856z(i10, i11, ((C6552K0) this.f25746a).m28875j()) : AbstractC6543G.m28854x(i10, i11, m28843h());
    }

    /* JADX INFO: renamed from: c */
    AbstractC6621y m28838c(int i10, int i11) {
        return AbstractC6543G.m28855y(i10, i11, m28843h());
    }

    /* JADX INFO: renamed from: d */
    InterfaceC6581e m28839d(int i10) throws C6587h {
        if (i10 == 3) {
            return new C6563Q(this);
        }
        if (i10 == 4) {
            return new C6567U(this);
        }
        if (i10 == 8) {
            return new C6586g0(this);
        }
        if (i10 == 16) {
            return new C6542F0(this);
        }
        if (i10 == 17) {
            return new C6546H0(this);
        }
        throw new C6587h("unknown DL object encountered: 0x" + Integer.toHexString(i10));
    }

    /* JADX INFO: renamed from: e */
    InterfaceC6581e m28840e(int i10) throws C6587h {
        if (i10 == 3) {
            return new C6563Q(this);
        }
        if (i10 == 4) {
            return new C6567U(this);
        }
        if (i10 == 8) {
            return new C6586g0(this);
        }
        if (i10 == 16) {
            return new C6569W(this);
        }
        if (i10 == 17) {
            return new C6571Y(this);
        }
        throw new C6587h("unknown BER object encountered: 0x" + Integer.toHexString(i10));
    }

    /* JADX INFO: renamed from: f */
    InterfaceC6581e m28841f(int i10, C6552K0 c6552k0) throws C6587h {
        if (i10 == 3) {
            return new C6532A0(c6552k0);
        }
        if (i10 == 4) {
            return new C6602o0(c6552k0);
        }
        if (i10 == 8) {
            throw new C6587h("externals must use constructed encoding (see X.690 8.18)");
        }
        if (i10 == 16) {
            throw new C6587h("sets must use constructed encoding (see X.690 8.11.1/8.12.1)");
        }
        if (i10 == 17) {
            throw new C6587h("sequences must use constructed encoding (see X.690 8.9.1/8.10.1)");
        }
        try {
            return C6599n.m28944i(i10, c6552k0, this.f25748c);
        } catch (IllegalArgumentException e10) {
            throw new C6587h("corrupted stream detected", e10);
        }
    }

    /* JADX INFO: renamed from: g */
    public InterfaceC6581e m28842g() throws IOException {
        int i10 = this.f25746a.read();
        if (i10 < 0) {
            return null;
        }
        return m28836a(i10);
    }

    /* JADX INFO: renamed from: h */
    C6583f m28843h() throws IOException {
        int i10 = this.f25746a.read();
        if (i10 < 0) {
            return new C6583f(0);
        }
        C6583f c6583f = new C6583f();
        do {
            InterfaceC6581e interfaceC6581eM28836a = m28836a(i10);
            c6583f.m28921a(interfaceC6581eM28836a instanceof InterfaceC6554L0 ? ((InterfaceC6554L0) interfaceC6581eM28836a).mo28813f() : interfaceC6581eM28836a.mo811b());
            i10 = this.f25746a.read();
        } while (i10 >= 0);
        return c6583f;
    }
}
