package p387fa;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: renamed from: fa.y */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6621y extends AbstractC6607r {
    AbstractC6621y() {
    }

    /* JADX INFO: renamed from: s */
    public static AbstractC6621y m29010s(byte[] bArr) throws IOException {
        C6599n c6599n = new C6599n(bArr);
        try {
            AbstractC6621y abstractC6621yM28948A = c6599n.m28948A();
            if (c6599n.available() == 0) {
                return abstractC6621yM28948A;
            }
            throw new IOException("Extra data detected in stream");
        } catch (ClassCastException unused) {
            throw new IOException("cannot recognise object in stream");
        }
    }

    @Override // p387fa.AbstractC6607r
    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterfaceC6581e) && mo28804i(((InterfaceC6581e) obj).mo811b());
    }

    @Override // p387fa.AbstractC6607r
    public abstract int hashCode();

    /* JADX INFO: renamed from: i */
    abstract boolean mo28804i(AbstractC6621y abstractC6621y);

    /* JADX INFO: renamed from: k */
    abstract void mo28805k(C6617w c6617w, boolean z10);

    /* JADX INFO: renamed from: l */
    abstract boolean mo28806l();

    /* JADX INFO: renamed from: m */
    public void m29011m(OutputStream outputStream) {
        C6617w c6617wM28993a = C6617w.m28993a(outputStream);
        c6617wM28993a.mo28846u(this, true);
        c6617wM28993a.m28998c();
    }

    /* JADX INFO: renamed from: n */
    public void m29012n(OutputStream outputStream, String str) {
        C6617w c6617wM28994b = C6617w.m28994b(outputStream, str);
        c6617wM28994b.mo28846u(this, true);
        c6617wM28994b.m28998c();
    }

    /* JADX INFO: renamed from: q */
    abstract int mo28807q(boolean z10);

    /* JADX INFO: renamed from: r */
    public final boolean m29013r(AbstractC6621y abstractC6621y) {
        return this == abstractC6621y || mo28804i(abstractC6621y);
    }

    @Override // p387fa.AbstractC6607r, p387fa.InterfaceC6581e
    /* JADX INFO: renamed from: b */
    public final AbstractC6621y mo811b() {
        return this;
    }

    /* JADX INFO: renamed from: t */
    AbstractC6621y mo28821t() {
        return this;
    }

    /* JADX INFO: renamed from: u */
    AbstractC6621y mo28822u() {
        return this;
    }
}
