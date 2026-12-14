package sb;

/* JADX INFO: renamed from: sb.i */
/* JADX INFO: loaded from: classes.dex */
public class C9015i {

    /* JADX INFO: renamed from: a */
    private C9008b f33813a;

    /* JADX INFO: renamed from: b */
    private int f33814b;

    /* JADX INFO: renamed from: c */
    private int[] f33815c;

    public C9015i(C9008b c9008b, int i10) {
        this.f33813a = c9008b;
        this.f33814b = i10;
        int[] iArr = new int[i10 + 1];
        this.f33815c = iArr;
        iArr[i10] = 1;
    }

    /* JADX INFO: renamed from: a */
    private int[] m38637a(int[] iArr, int[] iArr2) {
        int[] iArr3;
        if (iArr.length < iArr2.length) {
            iArr3 = new int[iArr2.length];
            System.arraycopy(iArr2, 0, iArr3, 0, iArr2.length);
        } else {
            iArr3 = new int[iArr.length];
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            iArr = iArr2;
        }
        for (int length = iArr.length - 1; length >= 0; length--) {
            iArr3[length] = this.f33813a.m38615a(iArr3[length], iArr[length]);
        }
        return iArr3;
    }

    /* JADX INFO: renamed from: c */
    private static int m38638c(int[] iArr) {
        int length = iArr.length - 1;
        while (length >= 0 && iArr[length] == 0) {
            length--;
        }
        return length;
    }

    /* JADX INFO: renamed from: d */
    private void m38639d() {
        int length = this.f33815c.length;
        do {
            this.f33814b = length - 1;
            length = this.f33814b;
            if (length < 0) {
                return;
            }
        } while (this.f33815c[length] == 0);
    }

    /* JADX INFO: renamed from: i */
    private static int m38640i(int[] iArr) {
        int iM38638c = m38638c(iArr);
        if (iM38638c == -1) {
            return 0;
        }
        return iArr[iM38638c];
    }

    /* JADX INFO: renamed from: j */
    private static boolean m38641j(int[] iArr, int[] iArr2) {
        int iM38638c = m38638c(iArr);
        if (iM38638c != m38638c(iArr2)) {
            return false;
        }
        for (int i10 = 0; i10 <= iM38638c; i10++) {
            if (iArr[i10] != iArr2[i10]) {
                return false;
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: l */
    private int[] m38642l(int[] iArr, int[] iArr2) {
        int iM38638c = m38638c(iArr2);
        if (iM38638c == -1) {
            throw new ArithmeticException("Division by zero");
        }
        int length = iArr.length;
        int[] iArrM38637a = new int[length];
        int iM38620f = this.f33813a.m38620f(m38640i(iArr2));
        System.arraycopy(iArr, 0, iArrM38637a, 0, length);
        while (iM38638c <= m38638c(iArrM38637a)) {
            iArrM38637a = m38637a(m38643o(m38644p(iArr2, m38638c(iArrM38637a) - iM38638c), this.f33813a.m38622h(m38640i(iArrM38637a), iM38620f)), iArrM38637a);
        }
        return iArrM38637a;
    }

    /* JADX INFO: renamed from: o */
    private int[] m38643o(int[] iArr, int i10) {
        int iM38638c = m38638c(iArr);
        if (iM38638c == -1 || i10 == 0) {
            return new int[1];
        }
        if (i10 == 1) {
            return AbstractC9010d.m38624a(iArr);
        }
        int[] iArr2 = new int[iM38638c + 1];
        while (iM38638c >= 0) {
            iArr2[iM38638c] = this.f33813a.m38622h(iArr[iM38638c], i10);
            iM38638c--;
        }
        return iArr2;
    }

    /* JADX INFO: renamed from: p */
    private static int[] m38644p(int[] iArr, int i10) {
        int iM38638c = m38638c(iArr);
        if (iM38638c == -1) {
            return new int[1];
        }
        int[] iArr2 = new int[iM38638c + i10 + 1];
        System.arraycopy(iArr, 0, iArr2, i10, iM38638c + 1);
        return iArr2;
    }

    /* JADX INFO: renamed from: q */
    private static int[] m38645q(int[] iArr) {
        int iM38638c = m38638c(iArr);
        if (iM38638c == -1) {
            return new int[1];
        }
        int i10 = iM38638c + 1;
        if (iArr.length == i10) {
            return AbstractC9010d.m38624a(iArr);
        }
        int[] iArr2 = new int[i10];
        System.arraycopy(iArr, 0, iArr2, 0, i10);
        return iArr2;
    }

    /* JADX INFO: renamed from: b */
    public void m38646b(C9015i c9015i) {
        this.f33815c = m38637a(this.f33815c, c9015i.f33815c);
        m38639d();
    }

    /* JADX INFO: renamed from: e */
    public int m38647e(int i10) {
        int[] iArr = this.f33815c;
        int i11 = this.f33814b;
        int iM38622h = iArr[i11];
        for (int i12 = i11 - 1; i12 >= 0; i12--) {
            iM38622h = this.f33813a.m38622h(iM38622h, i10) ^ this.f33815c[i12];
        }
        return iM38622h;
    }

    public boolean equals(Object obj) {
        if (obj != null && (obj instanceof C9015i)) {
            C9015i c9015i = (C9015i) obj;
            if (this.f33813a.equals(c9015i.f33813a) && this.f33814b == c9015i.f33814b && m38641j(this.f33815c, c9015i.f33815c)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    public int m38648f(int i10) {
        if (i10 < 0 || i10 > this.f33814b) {
            return 0;
        }
        return this.f33815c[i10];
    }

    /* JADX INFO: renamed from: g */
    public int m38649g() {
        int[] iArr = this.f33815c;
        int length = iArr.length - 1;
        if (iArr[length] == 0) {
            return -1;
        }
        return length;
    }

    /* JADX INFO: renamed from: h */
    public byte[] m38650h() {
        int i10 = 8;
        int i11 = 1;
        while (this.f33813a.m38618d() > i10) {
            i11++;
            i10 += 8;
        }
        byte[] bArr = new byte[this.f33815c.length * i11];
        int i12 = 0;
        for (int i13 = 0; i13 < this.f33815c.length; i13++) {
            int i14 = 0;
            while (i14 < i10) {
                bArr[i12] = (byte) (this.f33815c[i13] >>> i14);
                i14 += 8;
                i12++;
            }
        }
        return bArr;
    }

    public int hashCode() {
        int iHashCode = this.f33813a.hashCode();
        int i10 = 0;
        while (true) {
            int[] iArr = this.f33815c;
            if (i10 >= iArr.length) {
                return iHashCode;
            }
            iHashCode = (iHashCode * 31) + iArr[i10];
            i10++;
        }
    }

    /* JADX INFO: renamed from: k */
    public C9015i m38651k(C9015i c9015i) {
        return new C9015i(this.f33813a, m38642l(this.f33815c, c9015i.f33815c));
    }

    /* JADX INFO: renamed from: m */
    public void m38652m(int i10) {
        if (!this.f33813a.m38621g(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        this.f33815c = m38643o(this.f33815c, i10);
        m38639d();
    }

    /* JADX INFO: renamed from: n */
    public C9015i m38653n(int i10) {
        if (!this.f33813a.m38621g(i10)) {
            throw new ArithmeticException("Not an element of the finite field this polynomial is defined over.");
        }
        return new C9015i(this.f33813a, m38643o(this.f33815c, i10));
    }

    public String toString() {
        String str = " Polynomial over " + this.f33813a.toString() + ": \n";
        for (int i10 = 0; i10 < this.f33815c.length; i10++) {
            str = str + this.f33813a.m38616b(this.f33815c[i10]) + "Y^" + i10 + "+";
        }
        return str + ";";
    }

    public C9015i(C9008b c9008b, byte[] bArr) {
        this.f33813a = c9008b;
        int i10 = 8;
        int i11 = 1;
        while (c9008b.m38618d() > i10) {
            i11++;
            i10 += 8;
        }
        if (bArr.length % i11 != 0) {
            throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
        }
        this.f33815c = new int[bArr.length / i11];
        int i12 = 0;
        int i13 = 0;
        while (true) {
            int[] iArr = this.f33815c;
            if (i12 >= iArr.length) {
                if (iArr.length != 1 && iArr[iArr.length - 1] == 0) {
                    throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
                }
                m38639d();
                return;
            }
            int i14 = 0;
            while (i14 < i10) {
                int[] iArr2 = this.f33815c;
                iArr2[i12] = ((bArr[i13] & 255) << i14) ^ iArr2[i12];
                i14 += 8;
                i13++;
            }
            if (!this.f33813a.m38621g(this.f33815c[i12])) {
                throw new IllegalArgumentException(" Error: byte array is not encoded polynomial over given finite field GF2m");
            }
            i12++;
        }
    }

    public C9015i(C9008b c9008b, int[] iArr) {
        this.f33813a = c9008b;
        this.f33815c = m38645q(iArr);
        m38639d();
    }

    public C9015i(C9015i c9015i) {
        this.f33813a = c9015i.f33813a;
        this.f33814b = c9015i.f33814b;
        this.f33815c = AbstractC9010d.m38624a(c9015i.f33815c);
    }
}
