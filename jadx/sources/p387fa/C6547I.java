package p387fa;

import p575ub.AbstractC9170a;
import p575ub.AbstractC9178i;

/* JADX INFO: renamed from: fa.I */
/* JADX INFO: loaded from: classes3.dex */
public class C6547I extends AbstractC6621y {

    /* JADX INFO: renamed from: b */
    static final AbstractC6553L f25762b = new a(C6547I.class, 23);

    /* JADX INFO: renamed from: a */
    final byte[] f25763a;

    /* JADX INFO: renamed from: fa.I$a */
    static class a extends AbstractC6553L {
        a(Class cls, int i10) {
            super(cls, i10);
        }

        @Override // p387fa.AbstractC6553L
        /* JADX INFO: renamed from: d */
        AbstractC6621y mo28809d(C6600n0 c6600n0) {
            return C6547I.m28865w(c6600n0.m28992z());
        }
    }

    C6547I(byte[] bArr) {
        if (bArr.length < 2) {
            throw new IllegalArgumentException("UTCTime string too short");
        }
        this.f25763a = bArr;
        if (!m28866x(0) || !m28866x(1)) {
            throw new IllegalArgumentException("illegal characters in UTCTime string");
        }
    }

    /* JADX INFO: renamed from: w */
    static C6547I m28865w(byte[] bArr) {
        return new C6547I(bArr);
    }

    /* JADX INFO: renamed from: x */
    private boolean m28866x(int i10) {
        byte b10;
        byte[] bArr = this.f25763a;
        return bArr.length > i10 && (b10 = bArr[i10]) >= 48 && b10 <= 57;
    }

    @Override // p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        return AbstractC9170a.m39383q(this.f25763a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: i */
    boolean mo28804i(AbstractC6621y abstractC6621y) {
        if (abstractC6621y instanceof C6547I) {
            return AbstractC9170a.m39369c(this.f25763a, ((C6547I) abstractC6621y).f25763a);
        }
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        c6617w.m29004o(z10, 23, this.f25763a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    final boolean mo28806l() {
        return false;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, this.f25763a.length);
    }

    public String toString() {
        return AbstractC9178i.m39410b(this.f25763a);
    }
}
