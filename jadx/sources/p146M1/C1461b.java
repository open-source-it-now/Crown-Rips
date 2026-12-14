package p146M1;

import p098I1.AbstractC0924k;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: M1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1461b extends AbstractC1460a {
    private C1461b(C1468i c1468i, AbstractC1460a.c cVar, Throwable th) {
        super(c1468i, cVar, th);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f4714a) {
                    super.finalize();
                    return;
                }
                Object objM5410f = this.f4715b.m5410f();
                AbstractC1026a.m3946H("DefaultCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f4715b)), objM5410f == null ? null : objM5410f.getClass().getName());
                AbstractC1460a.c cVar = this.f4716c;
                if (cVar != null) {
                    cVar.mo5398a(this.f4715b, this.f4717d);
                }
                close();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p146M1.AbstractC1460a
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public AbstractC1460a clone() {
        AbstractC0924k.m3504i(mo5394U());
        return new C1461b(this.f4715b, this.f4716c, this.f4717d != null ? new Throwable() : null);
    }

    C1461b(Object obj, InterfaceC1467h interfaceC1467h, AbstractC1460a.c cVar, Throwable th) {
        super(obj, interfaceC1467h, cVar, th, true);
    }
}
