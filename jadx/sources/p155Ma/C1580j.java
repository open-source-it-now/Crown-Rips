package p155Ma;

/* JADX INFO: renamed from: Ma.j */
/* JADX INFO: loaded from: classes.dex */
class C1580j {

    /* JADX INFO: renamed from: a */
    C1579i[] f5316a;

    /* JADX INFO: renamed from: b */
    private C1572b f5317b;

    /* JADX INFO: renamed from: c */
    private int f5318c;

    /* JADX INFO: renamed from: d */
    private int f5319d;

    public C1580j(C1572b c1572b) {
        this.f5317b = c1572b;
        this.f5318c = c1572b.m5914g();
        this.f5319d = c1572b.m5916i();
        this.f5316a = new C1579i[this.f5318c];
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            this.f5316a[i10] = new C1579i(c1572b);
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m5948c(C1579i c1579i, C1580j c1580j, C1580j c1580j2, C1572b c1572b) {
        C1579i c1579i2 = new C1579i(c1572b);
        C1579i.m5936b(c1579i, c1580j.m5950b(0), c1580j2.m5950b(0));
        for (int i10 = 1; i10 < c1572b.m5914g(); i10++) {
            C1579i.m5936b(c1579i2, c1580j.m5950b(i10), c1580j2.m5950b(i10));
            c1579i.m5937a(c1579i2);
        }
        c1579i.m5944i();
    }

    /* JADX INFO: renamed from: a */
    public void m5949a(C1580j c1580j) {
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            m5950b(i10).m5937a(c1580j.m5950b(i10));
        }
    }

    /* JADX INFO: renamed from: b */
    public C1579i m5950b(int i10) {
        return this.f5316a[i10];
    }

    /* JADX INFO: renamed from: d */
    public void m5951d() {
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            m5950b(i10).m5943h();
        }
    }

    /* JADX INFO: renamed from: e */
    public void m5952e() {
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            m5950b(i10).m5944i();
        }
    }

    /* JADX INFO: renamed from: f */
    public byte[] m5953f() {
        byte[] bArr = new byte[this.f5319d];
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            System.arraycopy(this.f5316a[i10].m5947l(), 0, bArr, i10 * 384, 384);
        }
        return bArr;
    }

    public String toString() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append("[");
        for (int i10 = 0; i10 < this.f5318c; i10++) {
            stringBuffer.append(this.f5316a[i10].toString());
            if (i10 != this.f5318c - 1) {
                stringBuffer.append(", ");
            }
        }
        stringBuffer.append("]");
        return stringBuffer.toString();
    }
}
