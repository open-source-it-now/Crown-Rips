package p071Fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Fa.e */
/* JADX INFO: loaded from: classes.dex */
public class C0758e extends AbstractC0755b {

    /* JADX INFO: renamed from: c */
    final byte[] f2443c;

    /* JADX INFO: renamed from: d */
    final byte[] f2444d;

    public C0758e(C0756c c0756c, byte[] bArr) {
        super(false, c0756c);
        this.f2443c = AbstractC9170a.m39379m(bArr, 0, 32);
        this.f2444d = AbstractC9170a.m39379m(bArr, 32, bArr.length);
    }

    /* JADX INFO: renamed from: c */
    static byte[] m2995c(byte[] bArr, byte[] bArr2) {
        return AbstractC9170a.m39374h(bArr, bArr2);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m2996d() {
        return AbstractC9170a.m39372f(this.f2444d);
    }

    public byte[] getEncoded() {
        return m2995c(this.f2443c, this.f2444d);
    }

    public C0758e(C0756c c0756c, byte[] bArr, byte[] bArr2) {
        super(false, c0756c);
        this.f2443c = AbstractC9170a.m39372f(bArr);
        this.f2444d = AbstractC9170a.m39372f(bArr2);
    }
}
