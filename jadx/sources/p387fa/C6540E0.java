package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.E0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6540E0 extends AbstractC6533B {

    /* JADX INFO: renamed from: c */
    private int f25751c;

    public C6540E0() {
        this.f25751c = -1;
    }

    /* JADX INFO: renamed from: I */
    private int m28850I() {
        if (this.f25751c < 0) {
            int length = this.f25738a.length;
            int iMo28807q = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iMo28807q += this.f25738a[i10].mo811b().mo28822u().mo28807q(true);
            }
            this.f25751c = iMo28807q;
        }
        return this.f25751c;
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: C */
    AbstractC6575b mo28816C() {
        return new C6624z0(C6561P.m28893D(m28823w()), false);
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: D */
    AbstractC6589i mo28817D() {
        return new C6534B0(this);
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
        C6538D0 c6538d0Mo28844e = c6617w.mo28844e();
        int length = this.f25738a.length;
        int i10 = 0;
        if (this.f25751c >= 0 || length > 16) {
            c6617w.m29001k(m28850I());
            while (i10 < length) {
                c6538d0Mo28844e.mo28846u(this.f25738a[i10].mo811b(), true);
                i10++;
            }
            return;
        }
        AbstractC6621y[] abstractC6621yArr = new AbstractC6621y[length];
        int iMo28807q = 0;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC6621y abstractC6621yMo28822u = this.f25738a[i11].mo811b().mo28822u();
            abstractC6621yArr[i11] = abstractC6621yMo28822u;
            iMo28807q += abstractC6621yMo28822u.mo28807q(true);
        }
        this.f25751c = iMo28807q;
        c6617w.m29001k(iMo28807q);
        while (i10 < length) {
            c6538d0Mo28844e.mo28846u(abstractC6621yArr[i10], true);
            i10++;
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, m28850I());
    }

    public C6540E0(InterfaceC6581e interfaceC6581e) {
        super(interfaceC6581e);
        this.f25751c = -1;
    }

    public C6540E0(C6583f c6583f) {
        super(c6583f);
        this.f25751c = -1;
    }

    C6540E0(InterfaceC6581e[] interfaceC6581eArr, boolean z10) {
        super(interfaceC6581eArr, z10);
        this.f25751c = -1;
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
