package p071Fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Fa.d */
/* JADX INFO: loaded from: classes.dex */
public class C0757d extends AbstractC0755b {

    /* JADX INFO: renamed from: c */
    final byte[] f2436c;

    /* JADX INFO: renamed from: d */
    final byte[] f2437d;

    /* JADX INFO: renamed from: e */
    final byte[] f2438e;

    /* JADX INFO: renamed from: f */
    final byte[] f2439f;

    /* JADX INFO: renamed from: i */
    final byte[] f2440i;

    /* JADX INFO: renamed from: n */
    final byte[] f2441n;

    /* JADX INFO: renamed from: o */
    private final byte[] f2442o;

    public C0757d(C0756c c0756c, byte[] bArr, C0758e c0758e) {
        super(true, c0756c);
        C0754a c0754aM2992a = c0756c.m2992a(null);
        this.f2436c = AbstractC9170a.m39379m(bArr, 0, 32);
        this.f2437d = AbstractC9170a.m39379m(bArr, 32, 64);
        this.f2438e = AbstractC9170a.m39379m(bArr, 64, 128);
        int iM2989b = (c0754aM2992a.m2989b() * c0754aM2992a.m2990c()) + 128;
        this.f2439f = AbstractC9170a.m39379m(bArr, 128, iM2989b);
        int iM2988a = (c0754aM2992a.m2988a() * c0754aM2992a.m2990c()) + iM2989b;
        this.f2440i = AbstractC9170a.m39379m(bArr, iM2989b, iM2988a);
        this.f2441n = AbstractC9170a.m39379m(bArr, iM2988a, (c0754aM2992a.m2988a() * 416) + iM2988a);
        if (c0758e != null) {
            this.f2442o = c0758e.m2996d();
        } else {
            this.f2442o = null;
        }
    }

    /* JADX INFO: renamed from: c */
    public C0758e m2994c() {
        return new C0758e(m2991b(), this.f2436c, this.f2442o);
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39376j(new byte[][]{this.f2436c, this.f2437d, this.f2438e, this.f2439f, this.f2440i, this.f2441n});
    }

    public C0757d(C0756c c0756c, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5, byte[] bArr6, byte[] bArr7) {
        super(true, c0756c);
        this.f2436c = AbstractC9170a.m39372f(bArr);
        this.f2437d = AbstractC9170a.m39372f(bArr2);
        this.f2438e = AbstractC9170a.m39372f(bArr3);
        this.f2439f = AbstractC9170a.m39372f(bArr4);
        this.f2440i = AbstractC9170a.m39372f(bArr5);
        this.f2441n = AbstractC9170a.m39372f(bArr6);
        this.f2442o = AbstractC9170a.m39372f(bArr7);
    }
}
