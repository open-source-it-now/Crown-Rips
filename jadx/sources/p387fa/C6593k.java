package p387fa;

import p575ub.AbstractC9170a;

/* JADX INFO: renamed from: fa.k */
/* JADX INFO: loaded from: classes3.dex */
public class C6593k extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25839b = new a(C6593k.class, 24);

    /* JADX INFO: renamed from: a */
    final byte[] f25840a;

    /* JADX INFO: renamed from: fa.k$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6593k.m28936w(c6600n0.m28992z());
        }
    }

    C6593k(byte[] bArr) {
        if (bArr.length < 4) {
            throw new IllegalArgumentException("GeneralizedTime string too short");
        }
        this.f25840a = bArr;
        if (!m28935A(0) || !m28935A(1) || !m28935A(2) || !m28935A(3)) {
            throw new IllegalArgumentException("illegal characters in GeneralizedTime string");
        }
    }

    /* JADX INFO: renamed from: A */
    private boolean m28935A(int i10) {
        byte b10;
        byte[] bArr = this.f25840a;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    /* JADX INFO: renamed from: w */
    static C6593k m28936w(byte[] bArr) {
        return new C6593k(bArr);
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25840a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof C6593k) {
            return AbstractC9170a.m39369c(this.f25840a, ((C6593k) abstractC6621y).f25840a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 24, this.f25840a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25840a.length);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return new C6590i0(this.f25840a);
    }

    /* JADX INFO: renamed from: x */
    protected boolean m28937x() {
        int i10 = 0;
        while (true) {
            byte[] bArr = this.f25840a;
            if (i10 == bArr.length) {
                return false;
            }
            if (bArr[i10] == 46 && i10 == 14) {
                return true;
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: y */
    protected boolean m28938y() {
        return m28935A(10) && m28935A(11);
    }

    /* JADX INFO: renamed from: z */
    protected boolean m28939z() {
        return m28935A(12) && m28935A(13);
    }
}
