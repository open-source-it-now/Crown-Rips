package p275Wa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: Wa.g */
/* JADX INFO: loaded from: classes.dex */
public class C2793g extends AbstractC2790d {

    /* JADX INFO: renamed from: c */
    private final C2787a f9975c;

    public C2793g(C2791e c2791e, byte[] bArr) {
        super(false, c2791e);
        int iM10827b = c2791e.m10827b();
        int i10 = iM10827b * 2;
        if (bArr.length != i10) {
            throw new IllegalArgumentException("public key encoding does not match parameters");
        }
        this.f9975c = new C2787a(AbstractC9170a.m39379m(bArr, 0, iM10827b), AbstractC9170a.m39379m(bArr, iM10827b, i10));
    }

    public byte[] getEncoded() {
        C2787a c2787a = this.f9975c;
        return AbstractC9170a.m39374h(c2787a.f9907a, c2787a.f9908b);
    }
}
