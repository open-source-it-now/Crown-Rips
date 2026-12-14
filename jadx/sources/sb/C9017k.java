package sb;

/* JADX INFO: renamed from: sb.k */
/* JADX INFO: loaded from: classes.dex */
public class C9017k {

    /* JADX INFO: renamed from: a */
    private C9008b f33816a;

    /* JADX INFO: renamed from: b */
    private C9015i f33817b;

    /* JADX INFO: renamed from: c */
    protected C9015i[] f33818c;

    /* JADX INFO: renamed from: d */
    protected C9015i[] f33819d;

    public C9017k(C9008b c9008b, C9015i c9015i) {
        this.f33816a = c9008b;
        this.f33817b = c9015i;
        m38660b();
        m38659a();
    }

    /* JADX INFO: renamed from: a */
    private void m38659a() {
        int iM38648f;
        int iM38649g = this.f33817b.m38649g();
        C9015i[] c9015iArr = new C9015i[iM38649g];
        int i10 = iM38649g - 1;
        for (int i11 = i10; i11 >= 0; i11--) {
            c9015iArr[i11] = new C9015i(this.f33818c[i11]);
        }
        this.f33819d = new C9015i[iM38649g];
        while (i10 >= 0) {
            this.f33819d[i10] = new C9015i(this.f33816a, i10);
            i10--;
        }
        for (int i12 = 0; i12 < iM38649g; i12++) {
            if (c9015iArr[i12].m38648f(i12) == 0) {
                int i13 = i12 + 1;
                boolean z10 = false;
                while (i13 < iM38649g) {
                    if (c9015iArr[i13].m38648f(i12) != 0) {
                        m38661d(c9015iArr, i12, i13);
                        m38661d(this.f33819d, i12, i13);
                        i13 = iM38649g;
                        z10 = true;
                    }
                    i13++;
                }
                if (!z10) {
                    throw new ArithmeticException("Squaring matrix is not invertible.");
                }
            }
            int iM38620f = this.f33816a.m38620f(c9015iArr[i12].m38648f(i12));
            c9015iArr[i12].m38652m(iM38620f);
            this.f33819d[i12].m38652m(iM38620f);
            for (int i14 = 0; i14 < iM38649g; i14++) {
                if (i14 != i12 && (iM38648f = c9015iArr[i14].m38648f(i12)) != 0) {
                    C9015i c9015iM38653n = c9015iArr[i12].m38653n(iM38648f);
                    C9015i c9015iM38653n2 = this.f33819d[i12].m38653n(iM38648f);
                    c9015iArr[i14].m38646b(c9015iM38653n);
                    this.f33819d[i14].m38646b(c9015iM38653n2);
                }
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private void m38660b() {
        int i10;
        int iM38649g = this.f33817b.m38649g();
        this.f33818c = new C9015i[iM38649g];
        int i11 = 0;
        while (true) {
            i10 = iM38649g >> 1;
            if (i11 >= i10) {
                break;
            }
            int i12 = i11 << 1;
            int[] iArr = new int[i12 + 1];
            iArr[i12] = 1;
            this.f33818c[i11] = new C9015i(this.f33816a, iArr);
            i11++;
        }
        while (i10 < iM38649g) {
            int i13 = i10 << 1;
            int[] iArr2 = new int[i13 + 1];
            iArr2[i13] = 1;
            this.f33818c[i10] = new C9015i(this.f33816a, iArr2).m38651k(this.f33817b);
            i10++;
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m38661d(C9015i[] c9015iArr, int i10, int i11) {
        C9015i c9015i = c9015iArr[i10];
        c9015iArr[i10] = c9015iArr[i11];
        c9015iArr[i11] = c9015i;
    }

    /* JADX INFO: renamed from: c */
    public C9015i[] m38662c() {
        return this.f33819d;
    }
}
