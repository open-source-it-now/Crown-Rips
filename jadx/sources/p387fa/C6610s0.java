package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.s0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6610s0 extends AbstractC6535C {

    /* JADX INFO: renamed from: d */
    private int f25860d;

    C6610s0(boolean z10, InterfaceC6581e[] interfaceC6581eArr) {
        super(m28976C(z10), interfaceC6581eArr);
        this.f25860d = -1;
    }

    /* JADX INFO: renamed from: C */
    private static boolean m28976C(boolean z10) {
        if (z10) {
            return z10;
        }
        throw new IllegalStateException("DERSet elements should always be in sorted order");
    }

    /* JADX INFO: renamed from: D */
    private int m28977D() {
        if (this.f25860d < 0) {
            int length = this.f25742a.length;
            int iMo28807q = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iMo28807q += this.f25742a[i10].mo811b().mo28821t().mo28807q(true);
            }
            this.f25860d = iMo28807q;
        }
        return this.f25860d;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 49);
        C6604p0 c6604p0Mo28970d = c6617w.mo28970d();
        int length = this.f25742a.length;
        int i10 = 0;
        if (this.f25860d >= 0 || length > 16) {
            c6617w.m29001k(m28977D());
            while (i10 < length) {
                this.f25742a[i10].mo811b().mo28821t().mo28805k(c6604p0Mo28970d, true);
                i10++;
            }
            return;
        }
        AbstractC6621y[] abstractC6621yArr = new AbstractC6621y[length];
        int iMo28807q = 0;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC6621y abstractC6621yMo28821t = this.f25742a[i11].mo811b().mo28821t();
            abstractC6621yArr[i11] = abstractC6621yMo28821t;
            iMo28807q += abstractC6621yMo28821t.mo28807q(true);
        }
        this.f25860d = iMo28807q;
        c6617w.m29001k(iMo28807q);
        while (i10 < length) {
            abstractC6621yArr[i10].mo28805k(c6604p0Mo28970d, true);
            i10++;
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, m28977D());
    }

    @Override // p387fa.AbstractC6535C, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this.f25743b != null ? this : super.mo28821t();
    }

    @Override // p387fa.AbstractC6535C, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
