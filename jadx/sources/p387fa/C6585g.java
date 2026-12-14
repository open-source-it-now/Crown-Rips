package p387fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.g */
/* JADX INFO: loaded from: classes3.dex */
public class C6585g extends AbstractC6621y {

    /* JADX INFO: renamed from: c */
    static final AbstractC6553L f25825c = new a(C6585g.class, 10);

    /* JADX INFO: renamed from: d */
    private static final C6585g[] f25826d = new C6585g[12];

    /* JADX INFO: renamed from: a */
    private final byte[] f25827a;

    /* JADX INFO: renamed from: b */
    private final int f25828b;

    /* JADX INFO: renamed from: fa.g$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6585g.m28926w(c6600n0.m28992z(), false);
        }
    }

    C6585g(byte[] bArr, boolean z10) {
        if (C6601o.m28959E(bArr)) {
            throw new IllegalArgumentException("malformed enumerated");
        }
        if ((bArr[0] & 128) != 0) {
            throw new IllegalArgumentException("enumerated must be non-negative");
        }
        this.f25827a = z10 ? AbstractC9170a.m39372f(bArr) : bArr;
        this.f25828b = C6601o.m28961I(bArr);
    }

    /* JADX INFO: renamed from: w */
    static C6585g m28926w(byte[] bArr, boolean z10) {
        if (bArr.length > 1) {
            return new C6585g(bArr, z10);
        }
        if (bArr.length == 0) {
            throw new IllegalArgumentException("ENUMERATED has zero length");
        }
        int i10 = bArr[0] & 255;
        C6585g[] c6585gArr = f25826d;
        if (i10 >= c6585gArr.length) {
            return new C6585g(bArr, z10);
        }
        C6585g c6585g = c6585gArr[i10];
        if (c6585g != null) {
            return c6585g;
        }
        C6585g c6585g2 = new C6585g(bArr, z10);
        c6585gArr[i10] = c6585g2;
        return c6585g2;
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25827a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof C6585g) {
            return AbstractC9170a.m39369c(this.f25827a, ((C6585g) abstractC6621y).f25827a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 10, this.f25827a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25827a.length);
    }
}
