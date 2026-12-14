package p107Ia;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ia.f */
/* JADX INFO: loaded from: classes.dex */
public class C1009f extends AbstractC1006c {

    /* JADX INFO: renamed from: c */
    private byte[] f3324c;

    public C1009f(C1007d c1007d, byte[] bArr) {
        super(true, c1007d);
        this.f3324c = AbstractC9170a.m39372f(bArr);
    }

    /* JADX INFO: renamed from: c */
    public byte[] m3864c() {
        return AbstractC9170a.m39372f(this.f3324c);
    }

    public byte[] getEncoded() {
        return m3864c();
    }
}
