package p275Wa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Wa.f */
/* JADX INFO: loaded from: classes.dex */
public class C2792f extends AbstractC2790d {

    /* JADX INFO: renamed from: c */
    final C2788b f9973c;

    /* JADX INFO: renamed from: d */
    final C2787a f9974d;

    public C2792f(C2791e c2791e, byte[] bArr) {
        super(true, c2791e);
        int iM10827b = c2791e.m10827b();
        int i10 = iM10827b * 4;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i11 = iM10827b * 2;
        this.f9973c = new C2788b(AbstractC9170a.m39379m(bArr, 0, iM10827b), AbstractC9170a.m39379m(bArr, iM10827b, i11));
        int i12 = iM10827b * 3;
        this.f9974d = new C2787a(AbstractC9170a.m39379m(bArr, i11, i12), AbstractC9170a.m39379m(bArr, i12, i10));
    }

    /* JADX INFO: renamed from: c */
    public byte[] m10829c() {
        C2787a c2787a = this.f9974d;
        return AbstractC9170a.m39374h(c2787a.f9907a, c2787a.f9908b);
    }

    public byte[] getEncoded() {
        C2788b c2788b = this.f9973c;
        byte[] bArr = c2788b.f9909a;
        byte[] bArr2 = c2788b.f9910b;
        C2787a c2787a = this.f9974d;
        return AbstractC9170a.m39376j(new byte[][]{bArr, bArr2, c2787a.f9907a, c2787a.f9908b});
    }

    public C2792f(C2791e c2791e, byte[] bArr, byte[] bArr2, byte[] bArr3, byte[] bArr4) {
        super(true, c2791e);
        this.f9973c = new C2788b(bArr, bArr2);
        this.f9974d = new C2787a(bArr3, bArr4);
    }
}
