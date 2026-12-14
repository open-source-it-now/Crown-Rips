package p143La;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: La.d */
/* JADX INFO: loaded from: classes.dex */
public class C1439d extends AbstractC1437b {

    /* JADX INFO: renamed from: c */
    final byte[] f4684c;

    /* JADX INFO: renamed from: d */
    final byte[] f4685d;

    /* JADX INFO: renamed from: e */
    final byte[] f4686e;

    /* JADX INFO: renamed from: f */
    final byte[] f4687f;

    /* JADX INFO: renamed from: i */
    final byte[] f4688i;

    /* JADX INFO: renamed from: n */
    final byte[] f4689n;

    /* JADX INFO: renamed from: o */
    private final byte[] f4690o;

    /* JADX INFO: renamed from: p */
    private final byte[] f4691p;

    /* JADX INFO: renamed from: q */
    private final int f4692q;

    public C1439d(C1438c c1438c, byte[] bArr, C1440e c1440e) {
        super(true, c1438c);
        C1436a c1436aM5309a = c1438c.m5309a(null);
        if (bArr.length == 32) {
            byte[][] bArrM5302c = c1436aM5309a.m5302c(bArr);
            this.f4684c = bArrM5302c[0];
            this.f4685d = bArrM5302c[1];
            this.f4686e = bArrM5302c[2];
            this.f4687f = bArrM5302c[3];
            this.f4688i = bArrM5302c[4];
            this.f4689n = bArrM5302c[5];
            this.f4690o = bArrM5302c[6];
            this.f4691p = bArrM5302c[7];
        } else {
            byte[] bArrM39379m = AbstractC9170a.m39379m(bArr, 0, 32);
            this.f4684c = bArrM39379m;
            byte[] bArrM39379m2 = AbstractC9170a.m39379m(bArr, 32, 64);
            this.f4685d = bArrM39379m2;
            byte[] bArrM39379m3 = AbstractC9170a.m39379m(bArr, 64, 128);
            this.f4686e = bArrM39379m3;
            int iM5306g = (c1436aM5309a.m5306g() * c1436aM5309a.m5307h()) + 128;
            byte[] bArrM39379m4 = AbstractC9170a.m39379m(bArr, 128, iM5306g);
            this.f4687f = bArrM39379m4;
            int iM5305f = (c1436aM5309a.m5305f() * c1436aM5309a.m5307h()) + iM5306g;
            byte[] bArrM39379m5 = AbstractC9170a.m39379m(bArr, iM5306g, iM5305f);
            this.f4688i = bArrM39379m5;
            byte[] bArrM39379m6 = AbstractC9170a.m39379m(bArr, iM5305f, (c1436aM5309a.m5305f() * 416) + iM5305f);
            this.f4689n = bArrM39379m6;
            this.f4690o = c1436aM5309a.m5301b(bArrM39379m, bArrM39379m2, bArrM39379m3, bArrM39379m4, bArrM39379m5, bArrM39379m6);
            this.f4691p = null;
        }
        if (c1440e != null && !AbstractC9170a.m39377k(this.f4690o, c1440e.m5314d())) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f4692q = this.f4691p != null ? 0 : 2;
    }

    /* JADX INFO: renamed from: c */
    public int m5311c() {
        return this.f4692q;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m5312d() {
        return AbstractC9170a.m39372f(this.f4691p);
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39376j(new byte[][]{this.f4684c, this.f4685d, this.f4686e, this.f4687f, this.f4688i, this.f4689n});
    }
}
