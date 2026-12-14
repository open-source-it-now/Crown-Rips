package p239Ta;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ta.f */
/* JADX INFO: loaded from: classes.dex */
public class C2407f extends AbstractC2405d {

    /* JADX INFO: renamed from: c */
    final C2403b f8272c;

    /* JADX INFO: renamed from: d */
    final C2402a f8273d;

    public C2407f(C2406e c2406e, byte[] bArr) {
        super(true, c2406e);
        int iM9350a = c2406e.m9350a();
        int i10 = iM9350a * 4;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("private key encoding does not match parameters");
        }
        int i11 = iM9350a * 2;
        this.f8272c = new C2403b(AbstractC9170a.m39379m(bArr, 0, iM9350a), AbstractC9170a.m39379m(bArr, iM9350a, i11));
        int i12 = iM9350a * 3;
        this.f8273d = new C2402a(AbstractC9170a.m39379m(bArr, i11, i12), AbstractC9170a.m39379m(bArr, i12, i10));
    }

    public byte[] getEncoded() {
        C2403b c2403b = this.f8272c;
        byte[] bArr = c2403b.f8230a;
        byte[] bArr2 = c2403b.f8231b;
        C2402a c2402a = this.f8273d;
        return AbstractC9170a.m39376j(new byte[][]{bArr, bArr2, c2402a.f8228a, c2402a.f8229b});
    }
}
