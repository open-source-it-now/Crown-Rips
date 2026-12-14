package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.X */
/* JADX INFO: loaded from: classes3.dex */
public class C6570X extends AbstractC6535C {
    public C6570X() {
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29007r(z10, 49, this.f25742a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        int iMo28807q = z10 ? 4 : 3;
        int length = this.f25742a.length;
        for (int i10 = 0; i10 < length; i10++) {
            iMo28807q += this.f25742a[i10].mo811b().mo28807q(true);
        }
        return iMo28807q;
    }

    public C6570X(C6583f c6583f) {
        super(c6583f, false);
    }

    C6570X(boolean z10, InterfaceC6581e[] interfaceC6581eArr) {
        super(z10, interfaceC6581eArr);
    }
}
