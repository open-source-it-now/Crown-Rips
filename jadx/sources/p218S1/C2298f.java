package p218S1;

import java.util.List;
import p074G1.C0771a;
import p098I1.AbstractC0922i;
import p098I1.AbstractC0924k;
import p098I1.InterfaceC0927n;

/* JADX INFO: renamed from: S1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C2298f implements InterfaceC0927n {

    /* JADX INFO: renamed from: a */
    private final List f7873a;

    /* JADX INFO: renamed from: S1.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a extends AbstractC2293a {

        /* JADX INFO: renamed from: h */
        private int f7874h = 0;

        /* JADX INFO: renamed from: i */
        private InterfaceC2295c f7875i = null;

        /* JADX INFO: renamed from: j */
        private InterfaceC2295c f7876j = null;

        /* JADX INFO: renamed from: S1.f$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private class C9532a implements InterfaceC2297e {
            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: a */
            public void mo8973a(InterfaceC2295c interfaceC2295c) {
                if (interfaceC2295c.mo8959b()) {
                    a.this.m8989E(interfaceC2295c);
                } else if (interfaceC2295c.mo8958a()) {
                    a.this.m8988D(interfaceC2295c);
                }
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: c */
            public void mo8975c(InterfaceC2295c interfaceC2295c) {
                a.this.m8988D(interfaceC2295c);
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: d */
            public void mo8976d(InterfaceC2295c interfaceC2295c) {
                a.this.m8971r(Math.max(a.this.mo8961d(), interfaceC2295c.mo8961d()));
            }

            private C9532a() {
            }

            @Override // p218S1.InterfaceC2297e
            /* JADX INFO: renamed from: b */
            public void mo8974b(InterfaceC2295c interfaceC2295c) {
            }
        }

        public a() {
            if (m8991G()) {
                return;
            }
            mo8969o(new RuntimeException("No data source supplier or supplier returned null."));
        }

        /* JADX INFO: renamed from: A */
        private synchronized InterfaceC2295c m8985A() {
            return this.f7876j;
        }

        /* JADX INFO: renamed from: B */
        private synchronized InterfaceC0927n m8986B() {
            if (m8965j() || this.f7874h >= C2298f.this.f7873a.size()) {
                return null;
            }
            List list = C2298f.this.f7873a;
            int i10 = this.f7874h;
            this.f7874h = i10 + 1;
            return (InterfaceC0927n) list.get(i10);
        }

        /* JADX INFO: renamed from: C */
        private void m8987C(InterfaceC2295c interfaceC2295c, boolean z10) {
            InterfaceC2295c interfaceC2295c2;
            synchronized (this) {
                if (interfaceC2295c == this.f7875i && interfaceC2295c != (interfaceC2295c2 = this.f7876j)) {
                    if (interfaceC2295c2 == null || z10) {
                        this.f7876j = interfaceC2295c;
                    } else {
                        interfaceC2295c2 = null;
                    }
                    m8995z(interfaceC2295c2);
                }
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public void m8988D(InterfaceC2295c interfaceC2295c) {
            if (m8994y(interfaceC2295c)) {
                if (interfaceC2295c != m8985A()) {
                    m8995z(interfaceC2295c);
                }
                if (m8991G()) {
                    return;
                }
                m8970p(interfaceC2295c.mo8960c(), interfaceC2295c.getExtras());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public void m8989E(InterfaceC2295c interfaceC2295c) {
            m8987C(interfaceC2295c, interfaceC2295c.mo8958a());
            if (interfaceC2295c == m8985A()) {
                m8972t(null, interfaceC2295c.mo8958a(), interfaceC2295c.getExtras());
            }
        }

        /* JADX INFO: renamed from: F */
        private synchronized boolean m8990F(InterfaceC2295c interfaceC2295c) {
            if (m8965j()) {
                return false;
            }
            this.f7875i = interfaceC2295c;
            return true;
        }

        /* JADX INFO: renamed from: G */
        private boolean m8991G() {
            InterfaceC0927n interfaceC0927nM8986B = m8986B();
            InterfaceC2295c interfaceC2295c = interfaceC0927nM8986B != null ? (InterfaceC2295c) interfaceC0927nM8986B.get() : null;
            if (!m8990F(interfaceC2295c) || interfaceC2295c == null) {
                m8995z(interfaceC2295c);
                return false;
            }
            interfaceC2295c.mo8962e(new C9532a(), C0771a.m3083g());
            return true;
        }

        /* JADX INFO: renamed from: y */
        private synchronized boolean m8994y(InterfaceC2295c interfaceC2295c) {
            if (!m8965j() && interfaceC2295c == this.f7875i) {
                this.f7875i = null;
                return true;
            }
            return false;
        }

        /* JADX INFO: renamed from: z */
        private void m8995z(InterfaceC2295c interfaceC2295c) {
            if (interfaceC2295c != null) {
                interfaceC2295c.close();
            }
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        /* JADX INFO: renamed from: b */
        public synchronized boolean mo8959b() {
            InterfaceC2295c interfaceC2295cM8985A;
            interfaceC2295cM8985A = m8985A();
            return interfaceC2295cM8985A != null && interfaceC2295cM8985A.mo8959b();
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        public boolean close() {
            synchronized (this) {
                try {
                    if (!super.close()) {
                        return false;
                    }
                    InterfaceC2295c interfaceC2295c = this.f7875i;
                    this.f7875i = null;
                    InterfaceC2295c interfaceC2295c2 = this.f7876j;
                    this.f7876j = null;
                    m8995z(interfaceC2295c2);
                    m8995z(interfaceC2295c);
                    return true;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // p218S1.AbstractC2293a, p218S1.InterfaceC2295c
        public synchronized Object getResult() {
            InterfaceC2295c interfaceC2295cM8985A;
            interfaceC2295cM8985A = m8985A();
            return interfaceC2295cM8985A != null ? interfaceC2295cM8985A.getResult() : null;
        }
    }

    private C2298f(List list) {
        AbstractC0924k.m3498c(!list.isEmpty(), "List of suppliers is empty!");
        this.f7873a = list;
    }

    /* JADX INFO: renamed from: b */
    public static C2298f m8983b(List list) {
        return new C2298f(list);
    }

    @Override // p098I1.InterfaceC0927n
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public InterfaceC2295c get() {
        return new a();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C2298f) {
            return AbstractC0922i.m3489a(this.f7873a, ((C2298f) obj).f7873a);
        }
        return false;
    }

    public int hashCode() {
        return this.f7873a.hashCode();
    }

    public String toString() {
        return AbstractC0922i.m3490b(this).m3494b("list", this.f7873a).toString();
    }
}
