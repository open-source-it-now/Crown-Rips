package p146M1;

import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: M1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1462c extends AbstractC1460a {
    C1462c(Object obj, InterfaceC1467h interfaceC1467h, AbstractC1460a.c cVar, Throwable th) {
        super(obj, interfaceC1467h, cVar, th, true);
    }

    protected void finalize() throws Throwable {
        try {
            synchronized (this) {
                if (this.f4714a) {
                    super.finalize();
                    return;
                }
                Object objM5410f = this.f4715b.m5410f();
                AbstractC1026a.m3946H("FinalizerCloseableReference", "Finalized without closing: %x %x (type = %s)", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f4715b)), objM5410f == null ? null : objM5410f.getClass().getName());
                this.f4715b.m5409d();
                super.finalize();
            }
        } catch (Throwable th) {
            super.finalize();
            throw th;
        }
    }

    @Override // p146M1.AbstractC1460a, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // p146M1.AbstractC1460a
    /* JADX INFO: renamed from: h */
    public AbstractC1460a clone() {
        return this;
    }
}
