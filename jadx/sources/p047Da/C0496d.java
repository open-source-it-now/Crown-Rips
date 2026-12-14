package p047Da;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Da.d */
/* JADX INFO: loaded from: classes.dex */
public class C0496d extends AbstractC0494b {

    /* JADX INFO: renamed from: c */
    private byte[] f1620c;

    /* JADX INFO: renamed from: d */
    private byte[] f1621d;

    /* JADX INFO: renamed from: e */
    private byte[] f1622e;

    public C0496d(C0495c c0495c, byte[] bArr, byte[] bArr2, byte[] bArr3) {
        super(true, c0495c);
        this.f1620c = AbstractC9170a.m39372f(bArr);
        this.f1621d = AbstractC9170a.m39372f(bArr2);
        this.f1622e = AbstractC9170a.m39372f(bArr3);
    }

    public byte[] getEncoded() {
        return AbstractC9170a.m39375i(this.f1620c, this.f1621d, this.f1622e);
    }
}
