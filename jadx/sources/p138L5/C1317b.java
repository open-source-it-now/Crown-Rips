package p138L5;

/* JADX INFO: renamed from: L5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1317b {

    /* JADX INFO: renamed from: a */
    private final C1316a f4356a;

    /* JADX INFO: renamed from: b */
    private final int[] f4357b;

    C1317b(C1316a c1316a, int[] iArr) {
        if (iArr.length == 0) {
            throw new IllegalArgumentException();
        }
        this.f4356a = c1316a;
        int length = iArr.length;
        int i10 = 1;
        if (length <= 1 || iArr[0] != 0) {
            this.f4357b = iArr;
            return;
        }
        while (i10 < length && iArr[i10] == 0) {
            i10++;
        }
        if (i10 == length) {
            this.f4357b = new int[]{0};
            return;
        }
        int[] iArr2 = new int[length - i10];
        this.f4357b = iArr2;
        System.arraycopy(iArr, i10, iArr2, 0, iArr2.length);
    }

    /* JADX INFO: renamed from: a */
    C1317b m4930a(C1317b c1317b) {
        if (!this.f4356a.equals(c1317b.f4356a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m4935f()) {
            return c1317b;
        }
        if (c1317b.m4935f()) {
            return this;
        }
        int[] iArr = this.f4357b;
        int[] iArr2 = c1317b.f4357b;
        if (iArr.length <= iArr2.length) {
            iArr = iArr2;
            iArr2 = iArr;
        }
        int[] iArr3 = new int[iArr.length];
        int length = iArr.length - iArr2.length;
        System.arraycopy(iArr, 0, iArr3, 0, length);
        for (int i10 = length; i10 < iArr.length; i10++) {
            iArr3[i10] = C1316a.m4922a(iArr2[i10 - length], iArr[i10]);
        }
        return new C1317b(this.f4356a, iArr3);
    }

    /* JADX INFO: renamed from: b */
    C1317b[] m4931b(C1317b c1317b) {
        if (!this.f4356a.equals(c1317b.f4356a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (c1317b.m4935f()) {
            throw new IllegalArgumentException("Divide by 0");
        }
        C1317b c1317bM4926e = this.f4356a.m4926e();
        int iM4927f = this.f4356a.m4927f(c1317b.m4932c(c1317b.m4934e()));
        C1317b c1317bM4930a = this;
        while (c1317bM4930a.m4934e() >= c1317b.m4934e() && !c1317bM4930a.m4935f()) {
            int iM4934e = c1317bM4930a.m4934e() - c1317b.m4934e();
            int iM4929h = this.f4356a.m4929h(c1317bM4930a.m4932c(c1317bM4930a.m4934e()), iM4927f);
            C1317b c1317bM4937h = c1317b.m4937h(iM4934e, iM4929h);
            c1317bM4926e = c1317bM4926e.m4930a(this.f4356a.m4923b(iM4934e, iM4929h));
            c1317bM4930a = c1317bM4930a.m4930a(c1317bM4937h);
        }
        return new C1317b[]{c1317bM4926e, c1317bM4930a};
    }

    /* JADX INFO: renamed from: c */
    int m4932c(int i10) {
        int[] iArr = this.f4357b;
        return iArr[(iArr.length - 1) - i10];
    }

    /* JADX INFO: renamed from: d */
    int[] m4933d() {
        return this.f4357b;
    }

    /* JADX INFO: renamed from: e */
    int m4934e() {
        return this.f4357b.length - 1;
    }

    /* JADX INFO: renamed from: f */
    boolean m4935f() {
        return this.f4357b[0] == 0;
    }

    /* JADX INFO: renamed from: g */
    C1317b m4936g(C1317b c1317b) {
        if (!this.f4356a.equals(c1317b.f4356a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        }
        if (m4935f() || c1317b.m4935f()) {
            return this.f4356a.m4926e();
        }
        int[] iArr = this.f4357b;
        int length = iArr.length;
        int[] iArr2 = c1317b.f4357b;
        int length2 = iArr2.length;
        int[] iArr3 = new int[(length + length2) - 1];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = iArr[i10];
            for (int i12 = 0; i12 < length2; i12++) {
                int i13 = i10 + i12;
                iArr3[i13] = C1316a.m4922a(iArr3[i13], this.f4356a.m4929h(i11, iArr2[i12]));
            }
        }
        return new C1317b(this.f4356a, iArr3);
    }

    /* JADX INFO: renamed from: h */
    C1317b m4937h(int i10, int i11) {
        if (i10 < 0) {
            throw new IllegalArgumentException();
        }
        if (i11 == 0) {
            return this.f4356a.m4926e();
        }
        int length = this.f4357b.length;
        int[] iArr = new int[i10 + length];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = this.f4356a.m4929h(this.f4357b[i12], i11);
        }
        return new C1317b(this.f4356a, iArr);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(m4934e() * 8);
        for (int iM4934e = m4934e(); iM4934e >= 0; iM4934e--) {
            int iM4932c = m4932c(iM4934e);
            if (iM4932c != 0) {
                if (iM4932c < 0) {
                    sb2.append(" - ");
                    iM4932c = -iM4932c;
                } else if (sb2.length() > 0) {
                    sb2.append(" + ");
                }
                if (iM4934e == 0 || iM4932c != 1) {
                    int iM4928g = this.f4356a.m4928g(iM4932c);
                    if (iM4928g == 0) {
                        sb2.append('1');
                    } else if (iM4928g == 1) {
                        sb2.append('a');
                    } else {
                        sb2.append("a^");
                        sb2.append(iM4928g);
                    }
                }
                if (iM4934e != 0) {
                    if (iM4934e == 1) {
                        sb2.append('x');
                    } else {
                        sb2.append("x^");
                        sb2.append(iM4934e);
                    }
                }
            }
        }
        return sb2.toString();
    }
}
