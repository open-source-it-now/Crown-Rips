package p386f9;

import java.io.IOException;
import p474m9.AbstractC8288a;
import p474m9.AbstractC8289b;
import p474m9.AbstractC8291d;
import p474m9.AbstractC8296i;
import p474m9.C8292e;
import p474m9.C8293f;
import p474m9.C8294g;
import p474m9.C8298k;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;

/* JADX INFO: renamed from: f9.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6513h extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: n */
    private static final C6513h f25352n;

    /* JADX INFO: renamed from: o */
    public static InterfaceC8305r f25353o = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25354c;

    /* JADX INFO: renamed from: d */
    private int f25355d;

    /* JADX INFO: renamed from: e */
    private int f25356e;

    /* JADX INFO: renamed from: f */
    private byte f25357f;

    /* JADX INFO: renamed from: i */
    private int f25358i;

    /* JADX INFO: renamed from: f9.h$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6513h mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6513h(c8292e, c8294g);
        }
    }

    static {
        C6513h c6513h = new C6513h(true);
        f25352n = c6513h;
        c6513h.m28046I();
    }

    /* JADX INFO: renamed from: E */
    public static C6513h m28045E() {
        return f25352n;
    }

    /* JADX INFO: renamed from: I */
    private void m28046I() {
        this.f25356e = 0;
    }

    /* JADX INFO: renamed from: J */
    public static b m28047J() {
        return b.m28056u();
    }

    /* JADX INFO: renamed from: K */
    public static b m28048K(C6513h c6513h) {
        return m28047J().mo27694k(c6513h);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public C6513h mo27854a() {
        return f25352n;
    }

    /* JADX INFO: renamed from: G */
    public int m28050G() {
        return this.f25356e;
    }

    /* JADX INFO: renamed from: H */
    public boolean m28051H() {
        return (this.f25355d & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28047J();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28048K(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25358i;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = ((this.f25355d & 1) == 1 ? C8293f.m35604o(1, this.f25356e) : 0) + m35710u() + this.f25354c.size();
        this.f25358i = iM35604o;
        return iM35604o;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25357f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m35709t()) {
            this.f25357f = (byte) 1;
            return true;
        }
        this.f25357f = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25355d & 1) == 1) {
            c8293f.m35632Z(1, this.f25356e);
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25354c);
    }

    private C6513h(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25357f = (byte) -1;
        this.f25358i = -1;
        this.f25354c = cVar.m35701j();
    }

    private C6513h(boolean z10) {
        this.f25357f = (byte) -1;
        this.f25358i = -1;
        this.f25354c = AbstractC8291d.f31375a;
    }

    private C6513h(C8292e c8292e, C8294g c8294g) {
        this.f25357f = (byte) -1;
        this.f25358i = -1;
        m28046I();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J != 8) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                this.f25355d |= 1;
                                this.f25356e = c8292e.m35573r();
                            }
                        }
                        z10 = true;
                    } catch (C8298k e10) {
                        throw e10.m35737i(this);
                    }
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25354c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25354c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.h$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25359d;

        /* JADX INFO: renamed from: e */
        private int f25360e;

        private b() {
            m28057v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28056u() {
            return new b();
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6513h build() {
            C6513h c6513hM28059s = m28059s();
            if (c6513hM28059s.mo27667d()) {
                return c6513hM28059s;
            }
            throw AbstractC8288a.a.m35499h(c6513hM28059s);
        }

        /* JADX INFO: renamed from: s */
        public C6513h m28059s() {
            C6513h c6513h = new C6513h(this);
            int i10 = (this.f25359d & 1) != 1 ? 0 : 1;
            c6513h.f25356e = this.f25360e;
            c6513h.f25355d = i10;
            return c6513h;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28056u().mo27694k(m28059s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6513h c6513h) {
            if (c6513h == C6513h.m28045E()) {
                return this;
            }
            if (c6513h.m28051H()) {
                m28063y(c6513h.m28050G());
            }
            m35706p(c6513h);
            m35702l(m35701j().m35519b(c6513h.f25354c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6513h c6513h = null;
            try {
                try {
                    C6513h c6513h2 = (C6513h) C6513h.f25353o.mo27673c(c8292e, c8294g);
                    if (c6513h2 != null) {
                        mo27694k(c6513h2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6513h c6513h3 = (C6513h) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6513h = c6513h3;
                        if (c6513h != null) {
                            mo27694k(c6513h);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6513h != null) {
                    mo27694k(c6513h);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: y */
        public b m28063y(int i10) {
            this.f25359d |= 1;
            this.f25360e = i10;
            return this;
        }

        /* JADX INFO: renamed from: v */
        private void m28057v() {
        }
    }
}
