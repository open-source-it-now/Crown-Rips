package p155Ma;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ma.g */
/* JADX INFO: loaded from: classes.dex */
public class C1577g extends AbstractC1574d {

    /* JADX INFO: renamed from: c */
    final byte[] f5306c;

    /* JADX INFO: renamed from: d */
    final byte[] f5307d;

    public C1577g(C1575e c1575e, byte[] bArr) {
        super(false, c1575e);
        this.f5306c = AbstractC9170a.m39379m(bArr, 0, bArr.length - 32);
        this.f5307d = AbstractC9170a.m39379m(bArr, bArr.length - 32, bArr.length);
    }

    /* JADX INFO: renamed from: c */
    static byte[] m5932c(byte[] bArr, byte[] bArr2) {
        return AbstractC9170a.m39374h(bArr, bArr2);
    }

    public byte[] getEncoded() {
        return m5932c(this.f5306c, this.f5307d);
    }

    public C1577g(C1575e c1575e, byte[] bArr, byte[] bArr2) {
        super(false, c1575e);
        this.f5306c = AbstractC9170a.m39372f(bArr);
        this.f5307d = AbstractC9170a.m39372f(bArr2);
    }
}
