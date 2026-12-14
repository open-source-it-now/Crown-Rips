package p155Ma;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ma.b */
/* JADX INFO: loaded from: classes.dex */
class C1572b {

    /* JADX INFO: renamed from: a */
    private C1573c f5265a;

    /* JADX INFO: renamed from: b */
    private final int f5266b;

    /* JADX INFO: renamed from: c */
    private final int f5267c;

    /* JADX INFO: renamed from: d */
    private final int f5268d;

    /* JADX INFO: renamed from: e */
    private final int f5269e;

    /* JADX INFO: renamed from: f */
    private final int f5270f;

    /* JADX INFO: renamed from: g */
    private final int f5271g;

    /* JADX INFO: renamed from: h */
    private final int f5272h;

    /* JADX INFO: renamed from: i */
    private final int f5273i;

    /* JADX INFO: renamed from: j */
    private final int f5274j;

    /* JADX INFO: renamed from: k */
    private final int f5275k;

    /* JADX INFO: renamed from: l */
    private final int f5276l;

    /* JADX INFO: renamed from: m */
    private final int f5277m;

    /* JADX INFO: renamed from: n */
    private final int f5278n;

    /* JADX INFO: renamed from: o */
    private final int f5279o;

    /* JADX INFO: renamed from: p */
    private final int f5280p;

    /* JADX INFO: renamed from: q */
    private final int f5281q;

    /* JADX INFO: renamed from: r */
    private final AbstractC1582l f5282r;

    public C1572b(int i10) {
        int i11;
        this.f5266b = i10;
        if (i10 != 2) {
            if (i10 == 3) {
                this.f5270f = 2;
            } else {
                if (i10 != 4) {
                    throw new IllegalArgumentException("K: " + i10 + " is not supported for Crystals Kyber");
                }
                this.f5270f = 2;
                this.f5268d = 160;
                i11 = i10 * 352;
            }
            this.f5269e = i11;
            this.f5281q = 32;
            int i12 = i10 * 384;
            this.f5267c = i12;
            int i13 = i12 + 32;
            this.f5271g = i13;
            this.f5272h = i12;
            int i14 = this.f5269e + this.f5268d;
            this.f5273i = i14;
            this.f5274j = i13;
            int i15 = i12 + i13 + 64;
            this.f5275k = i15;
            this.f5276l = i14;
            this.f5277m = 32;
            this.f5278n = i15;
            this.f5279o = i13;
            this.f5280p = i14;
            this.f5282r = new AbstractC1582l.a();
            this.f5265a = new C1573c(this);
        }
        this.f5270f = 3;
        this.f5268d = 128;
        i11 = i10 * 320;
        this.f5269e = i11;
        this.f5281q = 32;
        int i16 = i10 * 384;
        this.f5267c = i16;
        int i17 = i16 + 32;
        this.f5271g = i17;
        this.f5272h = i16;
        int i18 = this.f5269e + this.f5268d;
        this.f5273i = i18;
        this.f5274j = i17;
        int i19 = i16 + i17 + 64;
        this.f5275k = i19;
        this.f5276l = i18;
        this.f5277m = 32;
        this.f5278n = i19;
        this.f5279o = i17;
        this.f5280p = i18;
        this.f5282r = new AbstractC1582l.a();
        this.f5265a = new C1573c(this);
    }

    /* JADX INFO: renamed from: c */
    public static int m5908c() {
        return 2;
    }

    /* JADX INFO: renamed from: a */
    public byte[][] m5909a(byte[] bArr, byte[] bArr2) {
        byte[][] bArrM5921a = this.f5265a.m5921a(bArr);
        int i10 = this.f5272h;
        byte[] bArr3 = new byte[i10];
        System.arraycopy(bArrM5921a[1], 0, bArr3, 0, i10);
        byte[] bArr4 = new byte[32];
        this.f5282r.mo5958b(bArr4, bArrM5921a[0], 0);
        int i11 = this.f5271g;
        byte[] bArr5 = new byte[i11];
        System.arraycopy(bArrM5921a[0], 0, bArr5, 0, i11);
        int i12 = i11 - 32;
        return new byte[][]{AbstractC9170a.m39379m(bArr5, 0, i12), AbstractC9170a.m39379m(bArr5, i12, i11), bArr3, bArr4, bArr2, AbstractC9170a.m39374h(bArr, bArr2)};
    }

    /* JADX INFO: renamed from: b */
    public int m5910b() {
        return this.f5270f;
    }

    /* JADX INFO: renamed from: d */
    public int m5911d() {
        return this.f5273i;
    }

    /* JADX INFO: renamed from: e */
    public int m5912e() {
        return this.f5271g;
    }

    /* JADX INFO: renamed from: f */
    public int m5913f() {
        return this.f5272h;
    }

    /* JADX INFO: renamed from: g */
    public int m5914g() {
        return this.f5266b;
    }

    /* JADX INFO: renamed from: h */
    public int m5915h() {
        return this.f5268d;
    }

    /* JADX INFO: renamed from: i */
    public int m5916i() {
        return this.f5267c;
    }

    /* JADX INFO: renamed from: j */
    public int m5917j() {
        return this.f5269e;
    }

    /* JADX INFO: renamed from: k */
    public int m5918k() {
        return this.f5274j;
    }

    /* JADX INFO: renamed from: l */
    public AbstractC1582l m5919l() {
        return this.f5282r;
    }
}
