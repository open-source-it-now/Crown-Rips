package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.V */
/* JADX INFO: loaded from: classes3.dex */
public class C6568V extends AbstractC6533B {
    public C6568V() {
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: C */
    AbstractC6575b mo28816C() {
        return new C6561P(m28823w());
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: D */
    AbstractC6589i mo28817D() {
        return ((AbstractC6533B) mo28822u()).mo28817D();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: E */
    AbstractC6613u mo28818E() {
        return new C6566T(m28824x());
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: G */
    AbstractC6535C mo28819G() {
        return new C6570X(false, m28820H());
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29007r(z10, 48, this.f25738a);
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        int iMo28807q = z10 ? 4 : 3;
        int length = this.f25738a.length;
        for (int i10 = 0; i10 < length; i10++) {
            iMo28807q += this.f25738a[i10].mo811b().mo28807q(true);
        }
        return iMo28807q;
    }

    public C6568V(InterfaceC6581e interfaceC6581e) {
        super(interfaceC6581e);
    }

    public C6568V(C6583f c6583f) {
        super(c6583f);
    }
}
