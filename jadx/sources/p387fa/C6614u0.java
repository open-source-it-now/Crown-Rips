package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.u0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6614u0 extends AbstractC6543G {
    C6614u0(int i10, int i11, int i12, InterfaceC6581e interfaceC6581e) {
        super(i10, i11, i12, interfaceC6581e);
    }

    @Override // p387fa.AbstractC6543G
    /* JADX INFO: renamed from: J */
    AbstractC6533B mo28863J(AbstractC6621y abstractC6621y) {
        return new C6608r0(abstractC6621y);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        AbstractC6621y abstractC6621yMo28821t = this.f25758d.mo811b().mo28821t();
        boolean zM28862I = m28862I();
        if (z10) {
            int i10 = this.f25756b;
            if (zM28862I || abstractC6621yMo28821t.mo28806l()) {
                i10 |= 32;
            }
            c6617w.m29009t(true, i10, this.f25757c);
        }
        if (zM28862I) {
            c6617w.m29001k(abstractC6621yMo28821t.mo28807q(true));
        }
        abstractC6621yMo28821t.mo28805k(c6617w.mo28970d(), zM28862I);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return m28862I() || this.f25758d.mo811b().mo28821t().mo28806l();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        AbstractC6621y abstractC6621yMo28821t = this.f25758d.mo811b().mo28821t();
        boolean zM28862I = m28862I();
        int iMo28807q = abstractC6621yMo28821t.mo28807q(zM28862I);
        if (zM28862I) {
            iMo28807q += C6617w.m28995f(iMo28807q);
        }
        return iMo28807q + (z10 ? C6617w.m28997h(this.f25757c) : 0);
    }

    public C6614u0(boolean z10, int i10, InterfaceC6581e interfaceC6581e) {
        super(z10, i10, interfaceC6581e);
    }

    @Override // p387fa.AbstractC6543G, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    @Override // p387fa.AbstractC6543G, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
