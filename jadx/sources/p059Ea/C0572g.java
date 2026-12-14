package p059Ea;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ea.g */
/* JADX INFO: loaded from: classes.dex */
public class C0572g extends AbstractC0570e {

    /* JADX INFO: renamed from: c */
    private final byte[] f2003c;

    public C0572g(C0571f c0571f, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4, byte[] bArr5) {
        super(true, c0571f);
        byte[] bArr6 = new byte[bArr.length + bArr2.length + bArr3.length + bArr4.length + bArr5.length];
        this.f2003c = bArr6;
        System.arraycopy(bArr, 0, bArr6, 0, bArr.length);
        int length = bArr.length;
        System.arraycopy(bArr2, 0, bArr6, length, bArr2.length);
        int length2 = length + bArr2.length;
        System.arraycopy(bArr3, 0, bArr6, length2, bArr3.length);
        int length3 = length2 + bArr3.length;
        System.arraycopy(bArr4, 0, bArr6, length3, bArr4.length);
        System.arraycopy(bArr5, 0, bArr6, length3 + bArr4.length, bArr5.length);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m2329c() {
        return AbstractC9170a.m39379m(this.f2003c, (m2325b().m2328c() * 2) + 40, this.f2003c.length - 32);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m2330d() {
        return AbstractC9170a.m39379m(this.f2003c, 32, 40);
    }

    /* JADX INFO: renamed from: e */
    public byte[] m2331e() {
        return AbstractC9170a.m39379m(this.f2003c, 0, 32);
    }

    /* JADX INFO: renamed from: f */
    public byte[] m2332f() {
        return AbstractC9170a.m39379m(this.f2003c, 40, (m2325b().m2328c() * 2) + 40);
    }

    /* JADX INFO: renamed from: g */
    public byte[] m2333g() {
        byte[] bArr = this.f2003c;
        return AbstractC9170a.m39379m(bArr, bArr.length - 32, bArr.length);
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39372f(this.f2003c);
    }

    /* JADX INFO: renamed from: h */
    public byte[] m2334h() {
        C0569d c0569dM2326a = m2325b().m2326a();
        byte[] bArr = new byte[c0569dM2326a.m2324d()];
        c0569dM2326a.m2323c(this.f2003c);
        return bArr;
    }
}
