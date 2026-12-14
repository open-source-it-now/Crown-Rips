package p387fa;

import com.facebook.imageutils.JfifUtil;
import java.math.BigInteger;
import p575ub.AbstractC9170a;
import p575ub.AbstractC9177h;

/* JADX INFO: renamed from: fa.o */
/* JADX INFO: loaded from: classes3.dex */
public class C6601o extends AbstractC6621y {

    /* JADX INFO: renamed from: c */
    static final AbstractC6553L f25850c = new a(C6601o.class, 2);

    /* JADX INFO: renamed from: a */
    private final byte[] f25851a;

    /* JADX INFO: renamed from: b */
    private final int f25852b;

    /* JADX INFO: renamed from: fa.o$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6601o.m28962w(c6600n0.m28992z());
        }
    }

    public C6601o(long j10) {
        this.f25851a = BigInteger.valueOf(j10).toByteArray();
        this.f25852b = 0;
    }

    /* JADX INFO: renamed from: C */
    static int m28958C(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 4);
        int i12 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return i12;
            }
            i12 = (i12 << 8) | (bArr[iMax] & JfifUtil.MARKER_FIRST_BYTE);
        }
    }

    /* JADX INFO: renamed from: E */
    static boolean m28959E(byte[] bArr) {
        int length = bArr.length;
        if (length != 0) {
            return (length == 1 || bArr[0] != (bArr[1] >> 7) || AbstractC9177h.m39407b("org.bouncycastle.asn1.allow_unsafe_integer")) ? false : true;
        }
        return true;
    }

    /* JADX INFO: renamed from: G */
    static long m28960G(byte[] bArr, int i10, int i11) {
        int length = bArr.length;
        int iMax = Math.max(i10, length - 8);
        long j10 = i11 & bArr[iMax];
        while (true) {
            iMax++;
            if (iMax >= length) {
                return j10;
            }
            j10 = (j10 << 8) | ((long) (bArr[iMax] & 255));
        }
    }

    /* JADX INFO: renamed from: I */
    static int m28961I(byte[] bArr) {
        int length = bArr.length - 1;
        int i10 = 0;
        while (i10 < length) {
            int i11 = i10 + 1;
            if (bArr[i10] != (bArr[i11] >> 7)) {
                break;
            }
            i10 = i11;
        }
        return i10;
    }

    /* JADX INFO: renamed from: w */
    static C6601o m28962w(byte[] bArr) {
        return new C6601o(bArr, false);
    }

    /* JADX INFO: renamed from: x */
    public static C6601o m28963x(AbstractC6543G abstractC6543G, boolean z10) {
        return (C6601o) f25850c.m28878e(abstractC6543G, z10);
    }

    /* JADX INFO: renamed from: y */
    public static C6601o m28964y(Object obj) {
        if (obj == null || (obj instanceof C6601o)) {
            return (C6601o) obj;
        }
        if (!(obj instanceof byte[])) {
            throw new IllegalArgumentException("illegal object in getInstance: " + obj.getClass().getName());
        }
        try {
            return (C6601o) f25850c.m28877b((byte[]) obj);
        } catch (Exception e10) {
            throw new IllegalArgumentException("encoding error in getInstance: " + e10.toString());
        }
    }

    /* JADX INFO: renamed from: A */
    public boolean m28965A(int i10) {
        byte[] bArr = this.f25851a;
        int length = bArr.length;
        int i11 = this.f25852b;
        return length - i11 <= 4 && m28958C(bArr, i11, -1) == i10;
    }

    /* JADX INFO: renamed from: D */
    public int m28966D() {
        byte[] bArr = this.f25851a;
        int length = bArr.length;
        int i10 = this.f25852b;
        if (length - i10 <= 4) {
            return m28958C(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of int range");
    }

    /* JADX INFO: renamed from: H */
    public long m28967H() {
        byte[] bArr = this.f25851a;
        int length = bArr.length;
        int i10 = this.f25852b;
        if (length - i10 <= 8) {
            return m28960G(bArr, i10, -1);
        }
        throw new ArithmeticException("ASN.1 Integer out of long range");
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25851a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof C6601o) {
            return AbstractC9170a.m39369c(this.f25851a, ((C6601o) abstractC6621y).f25851a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 2, this.f25851a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25851a.length);
    }

    public String toString() {
        return m28968z().toString();
    }

    /* JADX INFO: renamed from: z */
    public BigInteger m28968z() {
        return new BigInteger(this.f25851a);
    }

    public C6601o(BigInteger bigInteger) {
        this.f25851a = bigInteger.toByteArray();
        this.f25852b = 0;
    }

    C6601o(byte[] bArr, boolean z10) {
        if (m28959E(bArr)) {
            throw new IllegalArgumentException("malformed integer");
        }
        this.f25851a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
        this.f25852b = m28961I(bArr);
    }
}
