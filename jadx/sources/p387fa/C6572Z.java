package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.Z */
/* JADX INFO: loaded from: classes3.dex */
public class C6572Z extends AbstractC6543G {
    C6572Z(int i10, int i11, int i12, InterfaceC6581e interfaceC6581e) {
        super(i10, i11, i12, interfaceC6581e);
    }

    @Override // p387fa.AbstractC6543G
    /* JADX INFO: renamed from: J */
    AbstractC6533B mo28863J(AbstractC6621y abstractC6621y) {
        return new C6568V(abstractC6621y);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        AbstractC6621y abstractC6621yMo811b = this.f25758d.mo811b();
        boolean zM28862I = m28862I();
        if (z10) {
            int i10 = this.f25756b;
            if (zM28862I || abstractC6621yMo811b.mo28806l()) {
                i10 |= 32;
            }
            c6617w.m29009t(true, i10, this.f25757c);
        }
        if (!zM28862I) {
            abstractC6621yMo811b.mo28805k(c6617w, false);
            return;
        }
        c6617w.m28999i(128);
        abstractC6621yMo811b.mo28805k(c6617w, true);
        c6617w.m28999i(0);
        c6617w.m28999i(0);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: l */
    boolean mo28806l() {
        return m28862I() || this.f25758d.mo811b().mo28806l();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        AbstractC6621y abstractC6621yMo811b = this.f25758d.mo811b();
        boolean zM28862I = m28862I();
        int iMo28807q = abstractC6621yMo811b.mo28807q(zM28862I);
        if (zM28862I) {
            iMo28807q += 3;
        }
        return iMo28807q + (z10 ? C6617w.m28997h(this.f25757c) : 0);
    }
}
