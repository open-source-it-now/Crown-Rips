package p143La;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: La.e */
/* JADX INFO: loaded from: classes.dex */
public class C1440e extends AbstractC1437b {

    /* JADX INFO: renamed from: c */
    final byte[] f4693c;

    /* JADX INFO: renamed from: d */
    final byte[] f4694d;

    public C1440e(C1438c c1438c, byte[] bArr) {
        super(false, c1438c);
        this.f4693c = AbstractC9170a.m39379m(bArr, 0, 32);
        byte[] bArrM39379m = AbstractC9170a.m39379m(bArr, 32, bArr.length);
        this.f4694d = bArrM39379m;
        if (bArrM39379m.length == 0) {
            throw new IllegalArgumentException("encoding too short");
        }
    }

    /* JADX INFO: renamed from: c */
    static byte[] m5313c(byte[] bArr, byte[] bArr2) {
        return AbstractC9170a.m39374h(bArr, bArr2);
    }

    /* JADX INFO: renamed from: d */
    public byte[] m5314d() {
        return AbstractC9170a.m39372f(this.f4694d);
    }

    public byte[] getEncoded() {
        return m5313c(this.f4693c, this.f4694d);
    }

    public C1440e(C1438c c1438c, byte[] bArr, byte[] bArr2) {
        super(false, c1438c);
        if (bArr == null) {
            throw new NullPointerException("rho cannot be null");
        }
        if (bArr2 == null) {
            throw new NullPointerException("t1 cannot be null");
        }
        this.f4693c = AbstractC9170a.m39372f(bArr);
        this.f4694d = AbstractC9170a.m39372f(bArr2);
    }
}
