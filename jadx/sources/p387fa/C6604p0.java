package p387fa;

import java.io.OutputStream;

/* JADX INFO: renamed from: fa.p0 */
/* JADX INFO: loaded from: classes3.dex */
class C6604p0 extends C6538D0 {
    C6604p0(OutputStream outputStream) {
        super(outputStream);
    }

    @Override // p387fa.C6538D0, p387fa.C6617w
    /* JADX INFO: renamed from: l */
    void mo28845l(InterfaceC6581e[] interfaceC6581eArr) {
        for (InterfaceC6581e interfaceC6581e : interfaceC6581eArr) {
            interfaceC6581e.mo811b().mo28821t().mo28805k(this, true);
        }
    }

    @Override // p387fa.C6538D0, p387fa.C6617w
    /* JADX INFO: renamed from: u */
    void mo28846u(AbstractC6621y abstractC6621y, boolean z10) {
        abstractC6621y.mo28821t().mo28805k(this, z10);
    }

    @Override // p387fa.C6538D0, p387fa.C6617w
    /* JADX INFO: renamed from: v */
    void mo28847v(AbstractC6621y[] abstractC6621yArr) {
        for (AbstractC6621y abstractC6621y : abstractC6621yArr) {
            abstractC6621y.mo28821t().mo28805k(this, true);
        }
    }

    @Override // p387fa.C6617w
    /* JADX INFO: renamed from: d */
    C6604p0 mo28970d() {
        return this;
    }
}
