package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.r0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6608r0 extends AbstractC6533B {

    /* JADX INFO: renamed from: c */
    private int f25857c;

    public C6608r0(InterfaceC6581e interfaceC6581e) {
        super(interfaceC6581e);
        this.f25857c = -1;
    }

    /* JADX INFO: renamed from: I */
    private int m28974I() {
        if (this.f25857c < 0) {
            int length = this.f25738a.length;
            int iMo28807q = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iMo28807q += this.f25738a[i10].mo811b().mo28821t().mo28807q(true);
            }
            this.f25857c = iMo28807q;
        }
        return this.f25857c;
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: C */
    AbstractC6575b mo28816C() {
        return new C6582e0(C6561P.m28893D(m28823w()), false);
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: D */
    AbstractC6589i mo28817D() {
        return new C6584f0(this);
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: E */
    AbstractC6613u mo28818E() {
        return new C6600n0(C6566T.m28900A(m28824x()));
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: G */
    AbstractC6535C mo28819G() {
        return new C6544G0(false, m28820H());
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 48);
        C6604p0 c6604p0Mo28970d = c6617w.mo28970d();
        int length = this.f25738a.length;
        int i10 = 0;
        if (this.f25857c >= 0 || length > 16) {
            c6617w.m29001k(m28974I());
            while (i10 < length) {
                this.f25738a[i10].mo811b().mo28821t().mo28805k(c6604p0Mo28970d, true);
                i10++;
            }
            return;
        }
        AbstractC6621y[] abstractC6621yArr = new AbstractC6621y[length];
        int iMo28807q = 0;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC6621y abstractC6621yMo28821t = this.f25738a[i11].mo811b().mo28821t();
            abstractC6621yArr[i11] = abstractC6621yMo28821t;
            iMo28807q += abstractC6621yMo28821t.mo28807q(true);
        }
        this.f25857c = iMo28807q;
        c6617w.m29001k(iMo28807q);
        while (i10 < length) {
            abstractC6621yArr[i10].mo28805k(c6604p0Mo28970d, true);
            i10++;
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, m28974I());
    }

    public C6608r0(InterfaceC6581e interfaceC6581e, InterfaceC6581e interfaceC6581e2) {
        super(interfaceC6581e, interfaceC6581e2);
        this.f25857c = -1;
    }

    public C6608r0(C6583f c6583f) {
        super(c6583f);
        this.f25857c = -1;
    }

    C6608r0(InterfaceC6581e[] interfaceC6581eArr, boolean z10) {
        super(interfaceC6581eArr, z10);
        this.f25857c = -1;
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
