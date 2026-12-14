package p143La;

/* JADX INFO: renamed from: La.k */
/* JADX INFO: loaded from: classes.dex */
class C1446k {

    /* JADX INFO: renamed from: a */
    private final C1445j[] f4702a;

    C1446k(C1436a c1436a) {
        int iM5305f = c1436a.m5305f();
        this.f4702a = new C1445j[iM5305f];
        for (int i10 = 0; i10 < iM5305f; i10++) {
            this.f4702a[i10] = new C1445j(c1436a);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m5354a(byte[] bArr) {
        int i10 = 0;
        while (true) {
            C1445j[] c1445jArr = this.f4702a;
            if (i10 >= c1445jArr.length) {
                return;
            }
            c1445jArr[i10].m5352d(bArr, i10 << 8);
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public void m5355b(C1444i c1444i, C1445j c1445j) {
        for (int i10 = 0; i10 < this.f4702a.length; i10++) {
            c1444i.m5344c(i10).m5328g(this.f4702a[i10], c1445j);
        }
    }
}
