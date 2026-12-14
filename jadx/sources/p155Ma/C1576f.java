package p155Ma;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ma.f */
/* JADX INFO: loaded from: classes.dex */
public class C1576f extends AbstractC1574d {

    /* JADX INFO: renamed from: c */
    final byte[] f5299c;

    /* JADX INFO: renamed from: d */
    final byte[] f5300d;

    /* JADX INFO: renamed from: e */
    final byte[] f5301e;

    /* JADX INFO: renamed from: f */
    final byte[] f5302f;

    /* JADX INFO: renamed from: i */
    final byte[] f5303i;

    /* JADX INFO: renamed from: n */
    final byte[] f5304n;

    /* JADX INFO: renamed from: o */
    private final int f5305o;

    public C1576f(C1575e c1575e, byte[] bArr) {
        this(c1575e, bArr, null);
    }

    /* JADX INFO: renamed from: c */
    public int m5928c() {
        return this.f5305o;
    }

    /* JADX INFO: renamed from: d */
    public byte[] m5929d() {
        return C1577g.m5932c(this.f5302f, this.f5303i);
    }

    /* JADX INFO: renamed from: e */
    public C1577g m5930e() {
        return new C1577g(m5925b(), this.f5302f, this.f5303i);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m5931f() {
        return AbstractC9170a.m39372f(this.f5304n);
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39376j(new byte[][]{this.f5299c, this.f5302f, this.f5303i, this.f5300d, this.f5301e});
    }

    public C1576f(C1575e c1575e, byte[] bArr, C1577g c1577g) {
        super(true, c1575e);
        C1572b c1572bM5926a = c1575e.m5926a();
        if (bArr.length == 64) {
            byte[][] bArrM5909a = c1572bM5926a.m5909a(AbstractC9170a.m39379m(bArr, 0, 32), AbstractC9170a.m39379m(bArr, 32, bArr.length));
            this.f5299c = bArrM5909a[2];
            this.f5300d = bArrM5909a[3];
            this.f5301e = bArrM5909a[4];
            this.f5302f = bArrM5909a[0];
            this.f5303i = bArrM5909a[1];
            this.f5304n = bArrM5909a[5];
        } else {
            this.f5299c = AbstractC9170a.m39379m(bArr, 0, c1572bM5926a.m5913f());
            int iM5913f = c1572bM5926a.m5913f();
            this.f5302f = AbstractC9170a.m39379m(bArr, iM5913f, (c1572bM5926a.m5912e() + iM5913f) - 32);
            int iM5912e = iM5913f + (c1572bM5926a.m5912e() - 32);
            int i10 = iM5912e + 32;
            this.f5303i = AbstractC9170a.m39379m(bArr, iM5912e, i10);
            int i11 = iM5912e + 64;
            this.f5300d = AbstractC9170a.m39379m(bArr, i10, i11);
            this.f5301e = AbstractC9170a.m39379m(bArr, i11, iM5912e + 96);
            this.f5304n = null;
        }
        if (c1577g != null && (!AbstractC9170a.m39377k(this.f5302f, c1577g.f5306c) || !AbstractC9170a.m39377k(this.f5303i, c1577g.f5307d))) {
            throw new IllegalArgumentException("passed in public key does not match private values");
        }
        this.f5305o = this.f5304n != null ? 0 : 2;
    }
}
