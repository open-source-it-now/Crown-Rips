package p215Ra;

import java.security.SecureRandom;
import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ra.d */
/* JADX INFO: loaded from: classes.dex */
class C2229d {

    /* JADX INFO: renamed from: A */
    private short[][][] f7461A;

    /* JADX INFO: renamed from: B */
    private short[][][] f7462B;

    /* JADX INFO: renamed from: b */
    private EnumC2235j f7464b;

    /* JADX INFO: renamed from: c */
    private C2231f f7465c;

    /* JADX INFO: renamed from: e */
    private int f7467e;

    /* JADX INFO: renamed from: f */
    private int f7468f;

    /* JADX INFO: renamed from: g */
    private int f7469g;

    /* JADX INFO: renamed from: h */
    private byte[] f7470h;

    /* JADX INFO: renamed from: i */
    private byte[] f7471i;

    /* JADX INFO: renamed from: j */
    private short[][] f7472j;

    /* JADX INFO: renamed from: k */
    private short[][] f7473k;

    /* JADX INFO: renamed from: l */
    private short[][] f7474l;

    /* JADX INFO: renamed from: m */
    private short[][] f7475m;

    /* JADX INFO: renamed from: n */
    private short[][] f7476n;

    /* JADX INFO: renamed from: o */
    private short[][][] f7477o;

    /* JADX INFO: renamed from: p */
    private short[][][] f7478p;

    /* JADX INFO: renamed from: q */
    private short[][][] f7479q;

    /* JADX INFO: renamed from: r */
    private short[][][] f7480r;

    /* JADX INFO: renamed from: s */
    private short[][][] f7481s;

    /* JADX INFO: renamed from: t */
    private short[][][] f7482t;

    /* JADX INFO: renamed from: u */
    private short[][][] f7483u;

    /* JADX INFO: renamed from: v */
    private short[][][] f7484v;

    /* JADX INFO: renamed from: w */
    private short[][][] f7485w;

    /* JADX INFO: renamed from: x */
    private short[][][] f7486x;

    /* JADX INFO: renamed from: y */
    private short[][][] f7487y;

    /* JADX INFO: renamed from: z */
    private short[][][] f7488z;

    /* JADX INFO: renamed from: d */
    C2226a f7466d = new C2226a();

    /* JADX INFO: renamed from: a */
    private SecureRandom f7463a = null;

    public C2229d(C2231f c2231f, byte[] bArr, byte[] bArr2) {
        this.f7465c = c2231f;
        this.f7464b = c2231f.m8573i();
        this.f7471i = bArr;
        this.f7470h = bArr2;
        this.f7467e = this.f7465c.m8572h();
        this.f7468f = this.f7465c.m8570f();
        this.f7469g = this.f7465c.m8571g();
    }

    /* JADX INFO: renamed from: a */
    private void m8558a() {
        this.f7477o = AbstractC2234i.m8576b(this.f7484v);
        this.f7478p = new short[this.f7468f][][];
        for (int i10 = 0; i10 < this.f7468f; i10++) {
            this.f7478p[i10] = this.f7466d.m8538b(this.f7484v[i10]);
            short[][][] sArr = this.f7478p;
            sArr[i10] = this.f7466d.m8539c(sArr[i10], this.f7473k);
            short[][][] sArr2 = this.f7478p;
            sArr2[i10] = this.f7466d.m8537a(sArr2[i10], this.f7485w[i10]);
        }
        int i11 = this.f7469g;
        this.f7480r = new short[i11][][];
        this.f7481s = new short[i11][][];
        this.f7482t = new short[i11][][];
        this.f7483u = new short[i11][][];
        this.f7479q = AbstractC2234i.m8576b(this.f7486x);
        for (int i12 = 0; i12 < this.f7469g; i12++) {
            short[][] sArrM8538b = this.f7466d.m8538b(this.f7486x[i12]);
            this.f7480r[i12] = this.f7466d.m8539c(sArrM8538b, this.f7473k);
            short[][][] sArr3 = this.f7480r;
            sArr3[i12] = this.f7466d.m8537a(sArr3[i12], this.f7487y[i12]);
            this.f7481s[i12] = this.f7466d.m8539c(sArrM8538b, this.f7476n);
            short[][] sArrM8539c = this.f7466d.m8539c(this.f7487y[i12], this.f7475m);
            short[][][] sArr4 = this.f7481s;
            sArr4[i12] = this.f7466d.m8537a(sArr4[i12], sArrM8539c);
            short[][][] sArr5 = this.f7481s;
            sArr5[i12] = this.f7466d.m8537a(sArr5[i12], this.f7488z[i12]);
            short[][] sArrM8537a = this.f7466d.m8537a(this.f7466d.m8539c(this.f7486x[i12], this.f7473k), this.f7487y[i12]);
            short[][] sArrM8542f = this.f7466d.m8542f(this.f7473k);
            this.f7482t[i12] = this.f7466d.m8539c(sArrM8542f, sArrM8537a);
            short[][][] sArr6 = this.f7482t;
            sArr6[i12] = this.f7466d.m8537a(sArr6[i12], this.f7461A[i12]);
            short[][][] sArr7 = this.f7482t;
            sArr7[i12] = this.f7466d.m8541e(sArr7[i12]);
            this.f7483u[i12] = this.f7466d.m8539c(sArrM8542f, this.f7481s[i12]);
            C2226a c2226a = this.f7466d;
            short[][] sArrM8539c2 = c2226a.m8539c(c2226a.m8542f(this.f7487y[i12]), this.f7476n);
            short[][][] sArr8 = this.f7483u;
            sArr8[i12] = this.f7466d.m8537a(sArr8[i12], sArrM8539c2);
            short[][] sArrM8539c3 = this.f7466d.m8539c(this.f7466d.m8538b(this.f7461A[i12]), this.f7475m);
            short[][][] sArr9 = this.f7483u;
            sArr9[i12] = this.f7466d.m8537a(sArr9[i12], sArrM8539c3);
            short[][][] sArr10 = this.f7483u;
            sArr10[i12] = this.f7466d.m8537a(sArr10[i12], this.f7462B[i12]);
        }
    }

    /* JADX INFO: renamed from: b */
    private void m8559b() {
        this.f7476n = this.f7466d.m8537a(this.f7466d.m8539c(this.f7473k, this.f7475m), this.f7474l);
    }

    /* JADX INFO: renamed from: c */
    private void m8560c() {
        C2228c c2228c = new C2228c(this.f7470h, this.f7465c.m8565a());
        C2228c c2228c2 = new C2228c(this.f7471i, this.f7465c.m8565a());
        m8562f(c2228c);
        m8559b();
        m8561e(c2228c2);
        this.f7484v = this.f7466d.m8540d(this.f7472j, this.f7486x, this.f7484v);
        this.f7485w = this.f7466d.m8540d(this.f7472j, this.f7487y, this.f7485w);
        m8558a();
    }

    /* JADX INFO: renamed from: e */
    private void m8561e(SecureRandom secureRandom) {
        int i10 = this.f7468f;
        int i11 = this.f7467e;
        this.f7484v = AbstractC2234i.m8577c(secureRandom, i10, i11, i11, true);
        int i12 = this.f7468f;
        this.f7485w = AbstractC2234i.m8577c(secureRandom, i12, this.f7467e, i12, false);
        int i13 = this.f7469g;
        int i14 = this.f7467e;
        this.f7486x = AbstractC2234i.m8577c(secureRandom, i13, i14, i14, true);
        this.f7487y = AbstractC2234i.m8577c(secureRandom, this.f7469g, this.f7467e, this.f7468f, false);
        int i15 = this.f7469g;
        this.f7488z = AbstractC2234i.m8577c(secureRandom, i15, this.f7467e, i15, false);
        int i16 = this.f7469g;
        int i17 = this.f7468f;
        this.f7461A = AbstractC2234i.m8577c(secureRandom, i16, i17, i17, true);
        int i18 = this.f7469g;
        this.f7462B = AbstractC2234i.m8577c(secureRandom, i18, this.f7468f, i18, false);
    }

    /* JADX INFO: renamed from: f */
    private void m8562f(SecureRandom secureRandom) {
        this.f7472j = AbstractC2234i.m8578d(secureRandom, this.f7468f, this.f7469g);
        this.f7473k = AbstractC2234i.m8578d(secureRandom, this.f7467e, this.f7468f);
        this.f7474l = AbstractC2234i.m8578d(secureRandom, this.f7467e, this.f7469g);
        this.f7475m = AbstractC2234i.m8578d(secureRandom, this.f7468f, this.f7469g);
    }

    /* JADX INFO: renamed from: d */
    C2232g m8563d() {
        this.f7470h = AbstractC9170a.m39372f(this.f7470h);
        this.f7471i = AbstractC9170a.m39372f(this.f7471i);
        m8560c();
        return new C2232g(this.f7465c, this.f7470h, this.f7472j, this.f7473k, this.f7475m, this.f7476n, this.f7477o, this.f7478p, this.f7479q, this.f7480r, this.f7481s, this.f7482t, this.f7483u, null);
    }
}
