package p191Pa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Pa.d */
/* JADX INFO: loaded from: classes.dex */
public class C2042d extends AbstractC2039a {

    /* JADX INFO: renamed from: c */
    private final byte[] f7052c;

    /* JADX INFO: renamed from: d */
    private final byte[] f7053d;

    public C2042d(C2040b c2040b, byte[] bArr) {
        super(false, c2040b);
        byte[] bArrM39379m = AbstractC9170a.m39379m(bArr, 0, 32);
        this.f7052c = bArrM39379m;
        this.f7053d = AbstractC9170a.m39379m(bArr, bArrM39379m.length, bArr.length);
    }

    public byte[] getEncoded() {
        byte[] bArr = new byte[m7854b().m7855a()];
        byte[] bArr2 = this.f7052c;
        System.arraycopy(bArr2, 0, bArr, 0, bArr2.length);
        byte[] bArr3 = this.f7053d;
        System.arraycopy(bArr3, 0, bArr, this.f7052c.length, bArr3.length);
        return bArr;
    }
}
