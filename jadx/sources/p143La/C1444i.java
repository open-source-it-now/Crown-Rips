package p143La;

/* JADX INFO: renamed from: La.i */
/* JADX INFO: loaded from: classes.dex */
class C1444i {

    /* JADX INFO: renamed from: a */
    private final C1443h[] f4700a;

    C1444i(C1436a c1436a) {
        int iM5305f = c1436a.m5305f();
        this.f4700a = new C1443h[iM5305f];
        for (int i10 = 0; i10 < iM5305f; i10++) {
            this.f4700a[i10] = new C1443h(c1436a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5342a(C1444i c1444i) {
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            m5344c(i10).m5322a(c1444i.m5344c(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5343b() {
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            m5344c(i10).m5323b();
        }
    }

    /* JADX INFO: renamed from: c */
    C1443h m5344c(int i10) {
        return this.f4700a[i10];
    }

    /* JADX INFO: renamed from: d */
    public void m5345d() {
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            m5344c(i10).m5327f();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m5346e(C1444i c1444i) {
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            m5344c(i10).m5336o(c1444i.m5344c(i10));
        }
    }

    /* JADX INFO: renamed from: f */
    public void m5347f() {
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            m5344c(i10).m5337p();
        }
    }

    /* JADX INFO: renamed from: g */
    public void m5348g(byte[] bArr, short s10) {
        int i10 = 0;
        while (true) {
            C1443h[] c1443hArr = this.f4700a;
            if (i10 >= c1443hArr.length) {
                return;
            }
            c1443hArr[i10].m5341v(bArr, s10);
            i10++;
            s10 = (short) (s10 + 1);
        }
    }

    public String toString() {
        String str = "[";
        for (int i10 = 0; i10 < this.f4700a.length; i10++) {
            str = str + i10 + " " + m5344c(i10).toString();
            if (i10 != this.f4700a.length - 1) {
                str = str + ",\n";
            }
        }
        return str + "]";
    }
}
