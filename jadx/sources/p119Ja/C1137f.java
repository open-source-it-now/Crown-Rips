package p119Ja;

import la.InterfaceC8232j;

/* JADX INFO: renamed from: Ja.f */
/* JADX INFO: loaded from: classes.dex */
class C1137f {

    /* JADX INFO: renamed from: a */
    private final C1136e f3706a;

    /* JADX INFO: renamed from: b */
    private final byte[] f3707b;

    /* JADX INFO: renamed from: c */
    private final int f3708c;

    /* JADX INFO: renamed from: d */
    private final byte[] f3709d;

    C1137f(C1136e c1136e, byte[] bArr, int i10, byte[] bArr2) {
        this.f3706a = c1136e;
        this.f3707b = bArr;
        this.f3708c = i10;
        this.f3709d = bArr2;
    }

    /* JADX INFO: renamed from: a */
    C1148q m4298a() {
        C1148q c1148q = new C1148q(this.f3707b, this.f3709d, AbstractC1133b.m4271c(this.f3706a));
        c1148q.m4347e(this.f3708c);
        return c1148q;
    }

    /* JADX INFO: renamed from: b */
    public byte[] m4299b() {
        return this.f3707b;
    }

    /* JADX INFO: renamed from: c */
    public C1136e m4300c() {
        return this.f3706a;
    }

    /* JADX INFO: renamed from: d */
    public int m4301d() {
        return this.f3708c;
    }

    /* JADX INFO: renamed from: e */
    C1140i m4302e(C1145n c1145n, byte[][] bArr) {
        byte[] bArr2 = new byte[this.f3706a.m4294d()];
        C1148q c1148qM4298a = m4298a();
        c1148qM4298a.m4346d(-3);
        c1148qM4298a.m4343a(bArr2, false);
        InterfaceC8232j interfaceC8232jM4271c = AbstractC1133b.m4271c(this.f3706a);
        AbstractC1147p.m4340a(m4299b(), interfaceC8232jM4271c);
        AbstractC1147p.m4342c(m4301d(), interfaceC8232jM4271c);
        AbstractC1147p.m4341b((short) -32383, interfaceC8232jM4271c);
        AbstractC1147p.m4340a(bArr2, interfaceC8232jM4271c);
        return new C1140i(this, c1145n, interfaceC8232jM4271c, bArr2, bArr);
    }
}
