package p299Ya;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ya.k */
/* JADX INFO: loaded from: classes.dex */
final class C3081k {

    /* JADX INFO: renamed from: a */
    private final C3083m f11015a;

    /* JADX INFO: renamed from: b */
    private final C3078h f11016b;

    /* JADX INFO: renamed from: c */
    private byte[] f11017c;

    /* JADX INFO: renamed from: d */
    private byte[] f11018d;

    C3081k(C3083m c3083m) {
        if (c3083m == null) {
            throw new NullPointerException("params == null");
        }
        this.f11015a = c3083m;
        int iM11985c = c3083m.m11985c();
        this.f11016b = new C3078h(c3083m.m11984b(), iM11985c);
        this.f11017c = new byte[iM11985c];
        this.f11018d = new byte[iM11985c];
    }

    /* JADX INFO: renamed from: a */
    private byte[] m11973a(byte[] bArr, int i10, int i11, C3080j c3080j) {
        int iM11985c = this.f11015a.m11985c();
        if (bArr == null) {
            throw new NullPointerException("startHash == null");
        }
        if (bArr.length != iM11985c) {
            throw new IllegalArgumentException("startHash needs to be " + iM11985c + "bytes");
        }
        if (c3080j == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        if (c3080j.mo11937d() == null) {
            throw new NullPointerException("otsHashAddress byte array == null");
        }
        int i12 = i10 + i11;
        if (i12 > this.f11015a.m11986d() - 1) {
            throw new IllegalArgumentException("max chain length must not be greater than w");
        }
        if (i11 == 0) {
            return bArr;
        }
        byte[] bArrM11973a = m11973a(bArr, i10, i11 - 1, c3080j);
        C3080j c3080j2 = (C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(c3080j.m11964g()).m11970n(c3080j.m11962e()).m11971o(i12 - 1).m11995f(0)).m11968l();
        byte[] bArrM11950c = this.f11016b.m11950c(this.f11018d, c3080j2.mo11937d());
        byte[] bArrM11950c2 = this.f11016b.m11950c(this.f11018d, ((C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j2.m11989b())).m11997h(c3080j2.m11990c())).m11972p(c3080j2.m11964g()).m11970n(c3080j2.m11962e()).m11971o(c3080j2.m11963f()).m11995f(1)).m11968l()).mo11937d());
        byte[] bArr2 = new byte[iM11985c];
        for (int i13 = 0; i13 < iM11985c; i13++) {
            bArr2[i13] = (byte) (bArrM11973a[i13] ^ bArrM11950c2[i13]);
        }
        return this.f11016b.m11948a(bArrM11950c, bArr2);
    }

    /* JADX INFO: renamed from: b */
    private byte[] m11974b(int i10) {
        if (i10 < 0 || i10 >= this.f11015a.m11983a()) {
            throw new IllegalArgumentException("index out of bounds");
        }
        return this.f11016b.m11950c(this.f11017c, AbstractC3070A.m11905q(i10, 32));
    }

    /* JADX INFO: renamed from: c */
    protected C3078h m11975c() {
        return this.f11016b;
    }

    /* JADX INFO: renamed from: d */
    protected C3083m m11976d() {
        return this.f11015a;
    }

    /* JADX INFO: renamed from: e */
    C3084n m11977e(C3080j c3080j) {
        if (c3080j == null) {
            throw new NullPointerException("otsHashAddress == null");
        }
        byte[][] bArr = new byte[this.f11015a.m11983a()][];
        for (int i10 = 0; i10 < this.f11015a.m11983a(); i10++) {
            c3080j = (C3080j) ((C3080j.b) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(c3080j.m11964g()).m11970n(i10).m11971o(c3080j.m11963f()).m11995f(c3080j.m11988a())).m11968l();
            bArr[i10] = m11973a(m11974b(i10), 0, this.f11015a.m11986d() - 1, c3080j);
        }
        return new C3084n(this.f11015a, bArr);
    }

    /* JADX INFO: renamed from: f */
    protected byte[] m11978f() {
        return AbstractC9170a.m39372f(this.f11018d);
    }

    /* JADX INFO: renamed from: g */
    protected byte[] m11979g(byte[] bArr, C3080j c3080j) {
        return this.f11016b.m11950c(bArr, ((C3080j) ((C3080j.b) ((C3080j.b) new C3080j.b().m11996g(c3080j.m11989b())).m11997h(c3080j.m11990c())).m11972p(c3080j.m11964g()).m11968l()).mo11937d());
    }

    /* JADX INFO: renamed from: h */
    void m11980h(byte[] bArr, byte[] bArr2) {
        if (bArr == null) {
            throw new NullPointerException("secretKeySeed == null");
        }
        if (bArr.length != this.f11015a.m11985c()) {
            throw new IllegalArgumentException("size of secretKeySeed needs to be equal to size of digest");
        }
        if (bArr2 == null) {
            throw new NullPointerException("publicSeed == null");
        }
        if (bArr2.length != this.f11015a.m11985c()) {
            throw new IllegalArgumentException("size of publicSeed needs to be equal to size of digest");
        }
        this.f11017c = bArr;
        this.f11018d = bArr2;
    }
}
