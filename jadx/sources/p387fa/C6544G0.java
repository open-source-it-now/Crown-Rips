package p387fa;

import java.io.IOException;

/* JADX INFO: renamed from: fa.G0 */
/* JADX INFO: loaded from: classes3.dex */
public class C6544G0 extends AbstractC6535C {

    /* JADX INFO: renamed from: d */
    private int f25759d;

    public C6544G0() {
        this.f25759d = -1;
    }

    /* JADX INFO: renamed from: C */
    private int m28864C() {
        if (this.f25759d < 0) {
            int length = this.f25742a.length;
            int iMo28807q = 0;
            for (int i10 = 0; i10 < length; i10++) {
                iMo28807q += this.f25742a[i10].mo811b().mo28822u().mo28807q(true);
            }
            this.f25759d = iMo28807q;
        }
        return this.f25759d;
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) throws IOException {
        c6617w.m29008s(z10, 49);
        C6538D0 c6538d0Mo28844e = c6617w.mo28844e();
        int length = this.f25742a.length;
        int i10 = 0;
        if (this.f25759d >= 0 || length > 16) {
            c6617w.m29001k(m28864C());
            while (i10 < length) {
                c6538d0Mo28844e.mo28846u(this.f25742a[i10].mo811b(), true);
                i10++;
            }
            return;
        }
        AbstractC6621y[] abstractC6621yArr = new AbstractC6621y[length];
        int iMo28807q = 0;
        for (int i11 = 0; i11 < length; i11++) {
            AbstractC6621y abstractC6621yMo28822u = this.f25742a[i11].mo811b().mo28822u();
            abstractC6621yArr[i11] = abstractC6621yMo28822u;
            iMo28807q += abstractC6621yMo28822u.mo28807q(true);
        }
        this.f25759d = iMo28807q;
        c6617w.m29001k(iMo28807q);
        while (i10 < length) {
            c6538d0Mo28844e.mo28846u(abstractC6621yArr[i10], true);
            i10++;
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        return C6617w.m28996g(z10, m28864C());
    }

    public C6544G0(C6583f c6583f) {
        super(c6583f, false);
        this.f25759d = -1;
    }

    C6544G0(boolean z10, InterfaceC6581e[] interfaceC6581eArr) {
        super(z10, interfaceC6581eArr);
        this.f25759d = -1;
    }

    C6544G0(InterfaceC6581e[] interfaceC6581eArr, InterfaceC6581e[] interfaceC6581eArr2) {
        super(interfaceC6581eArr, interfaceC6581eArr2);
        this.f25759d = -1;
    }

    @Override // p387fa.AbstractC6535C, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
