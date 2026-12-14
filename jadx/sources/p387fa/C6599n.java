package p387fa;

import com.facebook.imageutils.JfifUtil;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.io.ByteArrayInputStream;
import java.io.EOFException;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import p600wb.AbstractC9315a;

/* JADX INFO: renamed from: fa.n */
/* JADX INFO: loaded from: classes3.dex */
public class C6599n extends FilterInputStream {

    /* JADX INFO: renamed from: a */
    private final int f25847a;

    /* JADX INFO: renamed from: b */
    private final boolean f25848b;

    /* JADX INFO: renamed from: c */
    private final byte[][] f25849c;

    public C6599n(InputStream inputStream, int i10) {
        this(inputStream, i10, false);
    }

    /* JADX INFO: renamed from: B */
    static int m28943B(InputStream inputStream, int i10) throws IOException {
        int i11 = i10 & 31;
        if (i11 != 31) {
            return i11;
        }
        int i12 = inputStream.read();
        if (i12 < 31) {
            if (i12 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            throw new IOException("corrupted stream - high tag number < 31 found");
        }
        int i13 = i12 & 127;
        if (i13 == 0) {
            throw new IOException("corrupted stream - invalid high tag number found");
        }
        while ((i12 & 128) != 0) {
            if ((i13 >>> 24) != 0) {
                throw new IOException("Tag number more than 31 bits");
            }
            int i14 = i13 << 7;
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found inside tag value.");
            }
            i13 = i14 | (i15 & 127);
            i12 = i15;
        }
        return i13;
    }

    /* JADX INFO: renamed from: i */
    static AbstractC6621y m28944i(int i10, C6552K0 c6552k0, byte[][] bArr) throws IOException {
        try {
            switch (i10) {
                case 1:
                    return C6579d.m28917w(m28946o(c6552k0, bArr));
                case 2:
                    return C6601o.m28962w(c6552k0.m28875j());
                case 3:
                    return AbstractC6575b.m28908w(c6552k0.m28875j());
                case 4:
                    return AbstractC6613u.m28989w(c6552k0.m28875j());
                case 5:
                    return AbstractC6603p.m28969w(c6552k0.m28875j());
                case 6:
                    C6611t.m28982x(c6552k0.m28873h());
                    return C6611t.m28984z(m28946o(c6552k0, bArr), true);
                case 7:
                    return C6609s.m28975w(c6552k0.m28875j());
                case 8:
                case 9:
                case 11:
                case 15:
                case 16:
                case 17:
                case 29:
                default:
                    throw new IOException("unknown tag " + i10 + " encountered");
                case 10:
                    return C6585g.m28926w(m28946o(c6552k0, bArr), true);
                case 12:
                    return AbstractC6549J.m28867w(c6552k0.m28875j());
                case 13:
                    C6531A.m28801w(c6552k0.m28873h());
                    return C6531A.m28803y(m28946o(c6552k0, bArr), true);
                case 14:
                case 31:
                case 32:
                case 33:
                case 34:
                case 35:
                case 36:
                    throw new IOException("unsupported tag " + i10 + " encountered");
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                    return AbstractC6605q.m28971w(c6552k0.m28875j());
                case 19:
                    return AbstractC6623z.m29014w(c6552k0.m28875j());
                case 20:
                    return AbstractC6539E.m28848w(c6552k0.m28875j());
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    return AbstractC6557N.m28887w(c6552k0.m28875j());
                case 22:
                    return AbstractC6597m.m28941w(c6552k0.m28875j());
                case ConnectionResult.API_DISABLED /* 23 */:
                    return C6547I.m28865w(c6552k0.m28875j());
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                    return C6593k.m28936w(c6552k0.m28875j());
                case 25:
                    return AbstractC6595l.m28940w(c6552k0.m28875j());
                case 26:
                    return AbstractC6559O.m28889w(c6552k0.m28875j());
                case 27:
                    return AbstractC6591j.m28933w(c6552k0.m28875j());
                case 28:
                    return AbstractC6551K.m28869w(c6552k0.m28875j());
                case 30:
                    return AbstractC6573a.m28906x(m28945j(c6552k0));
            }
        } catch (IllegalArgumentException e10) {
            throw new C6587h(e10.getMessage(), e10);
        } catch (IllegalStateException e11) {
            throw new C6587h(e11.getMessage(), e11);
        }
    }

    /* JADX INFO: renamed from: j */
    private static char[] m28945j(C6552K0 c6552k0) throws IOException {
        int iM28873h = c6552k0.m28873h();
        if ((iM28873h & 1) != 0) {
            throw new IOException("malformed BMPString encoding encountered");
        }
        int i10 = iM28873h / 2;
        char[] cArr = new char[i10];
        byte[] bArr = new byte[8];
        int i11 = 0;
        int i12 = 0;
        while (iM28873h >= 8) {
            if (AbstractC9315a.m39857d(c6552k0, bArr, 0, 8) != 8) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            cArr[i12] = (char) ((bArr[0] << 8) | (bArr[1] & 255));
            cArr[i12 + 1] = (char) ((bArr[2] << 8) | (bArr[3] & 255));
            cArr[i12 + 2] = (char) ((bArr[4] << 8) | (bArr[5] & 255));
            cArr[i12 + 3] = (char) ((bArr[6] << 8) | (bArr[7] & 255));
            i12 += 4;
            iM28873h -= 8;
        }
        if (iM28873h > 0) {
            if (AbstractC9315a.m39857d(c6552k0, bArr, 0, iM28873h) != iM28873h) {
                throw new EOFException("EOF encountered in middle of BMPString");
            }
            do {
                int i13 = i11 + 1;
                int i14 = bArr[i11] << 8;
                i11 += 2;
                cArr[i12] = (char) ((bArr[i13] & 255) | i14);
                i12++;
            } while (i11 < iM28873h);
        }
        if (c6552k0.m28873h() == 0 && i10 == i12) {
            return cArr;
        }
        throw new IllegalStateException();
    }

    /* JADX INFO: renamed from: o */
    private static byte[] m28946o(C6552K0 c6552k0, byte[][] bArr) throws IOException {
        int iM28873h = c6552k0.m28873h();
        if (iM28873h >= bArr.length) {
            return c6552k0.m28875j();
        }
        byte[] bArr2 = bArr[iM28873h];
        if (bArr2 == null) {
            bArr2 = new byte[iM28873h];
            bArr[iM28873h] = bArr2;
        }
        c6552k0.m28874i(bArr2);
        return bArr2;
    }

    /* JADX INFO: renamed from: v */
    static int m28947v(InputStream inputStream, int i10, boolean z10) throws IOException {
        int i11 = inputStream.read();
        if ((i11 >>> 7) == 0) {
            return i11;
        }
        if (128 == i11) {
            return -1;
        }
        if (i11 < 0) {
            throw new EOFException("EOF found when length expected");
        }
        if (255 == i11) {
            throw new IOException("invalid long form definite-length 0xFF");
        }
        int i12 = i11 & 127;
        int i13 = 0;
        int i14 = 0;
        do {
            int i15 = inputStream.read();
            if (i15 < 0) {
                throw new EOFException("EOF found reading length");
            }
            if ((i13 >>> 23) != 0) {
                throw new IOException("long form definite-length more than 31 bits");
            }
            i13 = (i13 << 8) + i15;
            i14++;
        } while (i14 < i12);
        if (i13 < i10 || z10) {
            return i13;
        }
        throw new IOException("corrupted stream - out of bounds length found: " + i13 + " >= " + i10);
    }

    /* JADX INFO: renamed from: A */
    public AbstractC6621y m28948A() {
        int i10 = read();
        if (i10 <= 0) {
            if (i10 != 0) {
                return null;
            }
            throw new IOException("unexpected end-of-contents marker");
        }
        int iM28943B = m28943B(this, i10);
        int iM28954p = m28954p();
        if (iM28954p >= 0) {
            try {
                return m28953h(i10, iM28943B, iM28954p);
            } catch (IllegalArgumentException e10) {
                throw new C6587h("corrupted stream detected", e10);
            }
        }
        if ((i10 & 32) == 0) {
            throw new IOException("indefinite-length primitive encoding encountered");
        }
        C6537D c6537d = new C6537D(new C6556M0(this, this.f25847a), this.f25847a, this.f25849c);
        int i11 = i10 & JfifUtil.MARKER_SOFn;
        if (i11 != 0) {
            return c6537d.m28838c(i11, iM28943B);
        }
        if (iM28943B == 3) {
            return C6563Q.m28896c(c6537d);
        }
        if (iM28943B == 4) {
            return C6567U.m28901c(c6537d);
        }
        if (iM28943B == 8) {
            return C6586g0.m28927c(c6537d);
        }
        if (iM28943B == 16) {
            return C6569W.m28903c(c6537d);
        }
        if (iM28943B == 17) {
            return C6571Y.m28904c(c6537d);
        }
        throw new IOException("unknown BER object encountered");
    }

    /* JADX INFO: renamed from: F */
    AbstractC6621y m28949F(int i10, int i11, boolean z10, C6552K0 c6552k0) {
        return !z10 ? AbstractC6543G.m28856z(i10, i11, c6552k0.m28875j()) : AbstractC6543G.m28854x(i10, i11, m28955x0(c6552k0));
    }

    /* JADX INFO: renamed from: U */
    C6583f m28950U() {
        AbstractC6621y abstractC6621yM28948A = m28948A();
        if (abstractC6621yM28948A == null) {
            return new C6583f(0);
        }
        C6583f c6583f = new C6583f();
        do {
            c6583f.m28921a(abstractC6621yM28948A);
            abstractC6621yM28948A = m28948A();
        } while (abstractC6621yM28948A != null);
        return c6583f;
    }

    /* JADX INFO: renamed from: c */
    AbstractC6575b m28951c(C6583f c6583f) throws C6587h {
        int iM28924f = c6583f.m28924f();
        AbstractC6575b[] abstractC6575bArr = new AbstractC6575b[iM28924f];
        for (int i10 = 0; i10 != iM28924f; i10++) {
            InterfaceC6581e interfaceC6581eM28923d = c6583f.m28923d(i10);
            if (!(interfaceC6581eM28923d instanceof AbstractC6575b)) {
                throw new C6587h("unknown object encountered in constructed BIT STRING: " + interfaceC6581eM28923d.getClass());
            }
            abstractC6575bArr[i10] = (AbstractC6575b) interfaceC6581eM28923d;
        }
        return new C6561P(abstractC6575bArr);
    }

    /* JADX INFO: renamed from: g */
    AbstractC6613u m28952g(C6583f c6583f) throws C6587h {
        int iM28924f = c6583f.m28924f();
        AbstractC6613u[] abstractC6613uArr = new AbstractC6613u[iM28924f];
        for (int i10 = 0; i10 != iM28924f; i10++) {
            InterfaceC6581e interfaceC6581eM28923d = c6583f.m28923d(i10);
            if (!(interfaceC6581eM28923d instanceof AbstractC6613u)) {
                throw new C6587h("unknown object encountered in constructed OCTET STRING: " + interfaceC6581eM28923d.getClass());
            }
            abstractC6613uArr[i10] = (AbstractC6613u) interfaceC6581eM28923d;
        }
        return new C6566T(abstractC6613uArr);
    }

    /* JADX INFO: renamed from: h */
    protected AbstractC6621y m28953h(int i10, int i11, int i12) throws IOException {
        C6552K0 c6552k0 = new C6552K0(this, i12, this.f25847a);
        if ((i10 & 224) == 0) {
            return m28944i(i11, c6552k0, this.f25849c);
        }
        int i13 = i10 & JfifUtil.MARKER_SOFn;
        if (i13 != 0) {
            return m28949F(i13, i11, (i10 & 32) != 0, c6552k0);
        }
        if (i11 == 3) {
            return m28951c(m28955x0(c6552k0));
        }
        if (i11 == 4) {
            return m28952g(m28955x0(c6552k0));
        }
        if (i11 == 8) {
            return AbstractC6536C0.m28833a(m28955x0(c6552k0)).mo28817D();
        }
        if (i11 == 16) {
            if (c6552k0.m28873h() < 1) {
                return AbstractC6536C0.f25744a;
            }
            return this.f25848b ? new C6560O0(c6552k0.m28875j()) : AbstractC6536C0.m28833a(m28955x0(c6552k0));
        }
        if (i11 == 17) {
            return AbstractC6536C0.m28834b(m28955x0(c6552k0));
        }
        throw new IOException("unknown tag " + i11 + " encountered");
    }

    /* JADX INFO: renamed from: p */
    protected int m28954p() {
        return m28947v(this, this.f25847a, false);
    }

    /* JADX INFO: renamed from: x0 */
    C6583f m28955x0(C6552K0 c6552k0) {
        int iM28873h = c6552k0.m28873h();
        return iM28873h < 1 ? new C6583f(0) : new C6599n(c6552k0, iM28873h, this.f25848b, this.f25849c).m28950U();
    }

    public C6599n(InputStream inputStream, int i10, boolean z10) {
        this(inputStream, i10, z10, new byte[11][]);
    }

    private C6599n(InputStream inputStream, int i10, boolean z10, byte[][] bArr) {
        super(inputStream);
        this.f25847a = i10;
        this.f25848b = z10;
        this.f25849c = bArr;
    }

    public C6599n(byte[] bArr) {
        this(new ByteArrayInputStream(bArr), bArr.length);
    }

    public C6599n(byte[] bArr, boolean z10) {
        this(new ByteArrayInputStream(bArr), bArr.length, z10);
    }
}
