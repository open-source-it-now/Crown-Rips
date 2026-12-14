package p239Ta;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Ta.g */
/* JADX INFO: loaded from: classes.dex */
public class C2408g extends AbstractC2405d {

    /* JADX INFO: renamed from: c */
    private final C2402a f8274c;

    public C2408g(C2406e c2406e, byte[] bArr) {
        super(false, c2406e);
        int iM9350a = c2406e.m9350a();
        int i10 = iM9350a * 2;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f8274c = new C2402a(AbstractC9170a.m39379m(bArr, 0, iM9350a), AbstractC9170a.m39379m(bArr, iM9350a, i10));
    }

    public byte[] getEncoded() {
        C2402a c2402a = this.f8274c;
        return AbstractC9170a.m39374h(c2402a.f8228a, c2402a.f8229b);
    }
}
