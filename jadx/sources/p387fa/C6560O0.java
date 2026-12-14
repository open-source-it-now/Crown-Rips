package p387fa;

import java.io.IOException;
import java.util.Enumeration;
import java.util.Iterator;

/* JADX INFO: renamed from: fa.O0 */
/* JADX INFO: loaded from: classes3.dex */
class C6560O0 extends AbstractC6533B {

    /* JADX INFO: renamed from: c */
    private byte[] f25784c;

    C6560O0(byte[] bArr) {
        if (bArr == null) {
            throw new NullPointerException("'encoded' cannot be null");
        }
        this.f25784c = bArr;
    }

    /* JADX INFO: renamed from: I */
    private synchronized void m28891I() {
        if (this.f25784c != null) {
            C6599n c6599n = new C6599n(this.f25784c, true);
            try {
                C6583f c6583fM28950U = c6599n.m28950U();
                c6599n.close();
                this.f25738a = c6583fM28950U.m28925g();
                this.f25784c = null;
            } catch (IOException e10) {
                throw new C6619x("malformed ASN.1: " + e10, e10);
            }
        }
    }

    /* JADX INFO: renamed from: J */
    private synchronized byte[] m28892J() {
        return this.f25784c;
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: A */
    public Enumeration mo28815A() {
        byte[] bArrM28892J = m28892J();
        return bArrM28892J != null ? new C6558N0(bArrM28892J) : super.mo28815A();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: C */
    AbstractC6575b mo28816C() {
        return ((AbstractC6533B) mo28822u()).mo28816C();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: D */
    AbstractC6589i mo28817D() {
        return ((AbstractC6533B) mo28822u()).mo28817D();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: E */
    AbstractC6613u mo28818E() {
        return ((AbstractC6533B) mo28822u()).mo28818E();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: G */
    AbstractC6535C mo28819G() {
        return ((AbstractC6533B) mo28822u()).mo28819G();
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y, p387fa.AbstractC6607r
    public int hashCode() {
        m28891I();
        return super.hashCode();
    }

    @Override // p387fa.AbstractC6533B, java.lang.Iterable
    public Iterator iterator() {
        m28891I();
        return super.iterator();
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: k */
    void mo28805k(C6617w c6617w, boolean z10) {
        byte[] bArrM28892J = m28892J();
        if (bArrM28892J != null) {
            c6617w.m29004o(z10, 48, bArrM28892J);
        } else {
            super.mo28822u().mo28805k(c6617w, z10);
        }
    }

    @Override // p387fa.AbstractC6621y
    /* JADX INFO: renamed from: q */
    int mo28807q(boolean z10) {
        byte[] bArrM28892J = m28892J();
        return bArrM28892J != null ? C6617w.m28996g(z10, bArrM28892J.length) : super.mo28822u().mo28807q(z10);
    }

    @Override // p387fa.AbstractC6533B
    public int size() {
        m28891I();
        return super.size();
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        m28891I();
        return super.mo28821t();
    }

    @Override // p387fa.AbstractC6533B, p387fa.AbstractC6621y
    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        m28891I();
        return super.mo28822u();
    }

    @Override // p387fa.AbstractC6533B
    /* JADX INFO: renamed from: z */
    public InterfaceC6581e mo28825z(int i10) {
        m28891I();
        return super.mo28825z(i10);
    }
}
