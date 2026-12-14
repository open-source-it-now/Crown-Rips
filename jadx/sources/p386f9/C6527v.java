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

/* JADX INFO: renamed from: f9.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6527v extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: s */
    private static final C6527v f25664s;

    /* JADX INFO: renamed from: t */
    public static InterfaceC8305r f25665t = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25666c;

    /* JADX INFO: renamed from: d */
    private int f25667d;

    /* JADX INFO: renamed from: e */
    private int f25668e;

    /* JADX INFO: renamed from: f */
    private int f25669f;

    /* JADX INFO: renamed from: i */
    private C6523r f25670i;

    /* JADX INFO: renamed from: n */
    private int f25671n;

    /* JADX INFO: renamed from: o */
    private C6523r f25672o;

    /* JADX INFO: renamed from: p */
    private int f25673p;

    /* JADX INFO: renamed from: q */
    private byte f25674q;

    /* JADX INFO: renamed from: r */
    private int f25675r;

    /* JADX INFO: renamed from: f9.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6527v mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6527v(c8292e, c8294g);
        }
    }

    static {
        C6527v c6527v = new C6527v(true);
        f25664s = c6527v;
        c6527v.m28694X();
    }

    /* JADX INFO: renamed from: J */
    public static C6527v m28693J() {
        return f25664s;
    }

    /* JADX INFO: renamed from: X */
    private void m28694X() {
        this.f25668e = 0;
        this.f25669f = 0;
        this.f25670i = C6523r.m28458Y();
        this.f25671n = 0;
        this.f25672o = C6523r.m28458Y();
        this.f25673p = 0;
    }

    /* JADX INFO: renamed from: Y */
    public static b m28695Y() {
        return b.m28714u();
    }

    /* JADX INFO: renamed from: Z */
    public static b m28696Z(C6527v c6527v) {
        return m28695Y().mo27694k(c6527v);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public C6527v mo27854a() {
        return f25664s;
    }

    /* JADX INFO: renamed from: L */
    public int m28698L() {
        return this.f25668e;
    }

    /* JADX INFO: renamed from: M */
    public int m28699M() {
        return this.f25669f;
    }

    /* JADX INFO: renamed from: N */
    public C6523r m28700N() {
        return this.f25670i;
    }

    /* JADX INFO: renamed from: O */
    public int m28701O() {
        return this.f25671n;
    }

    /* JADX INFO: renamed from: P */
    public C6523r m28702P() {
        return this.f25672o;
    }

    /* JADX INFO: renamed from: Q */
    public int m28703Q() {
        return this.f25673p;
    }

    /* JADX INFO: renamed from: R */
    public boolean m28704R() {
        return (this.f25667d & 1) == 1;
    }

    /* JADX INFO: renamed from: S */
    public boolean m28705S() {
        return (this.f25667d & 2) == 2;
    }

    /* JADX INFO: renamed from: T */
    public boolean m28706T() {
        return (this.f25667d & 4) == 4;
    }

    /* JADX INFO: renamed from: U */
    public boolean m28707U() {
        return (this.f25667d & 8) == 8;
    }

    /* JADX INFO: renamed from: V */
    public boolean m28708V() {
        return (this.f25667d & 16) == 16;
    }

    /* JADX INFO: renamed from: W */
    public boolean m28709W() {
        return (this.f25667d & 32) == 32;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28695Y();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: b0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28696Z(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25675r;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25667d & 1) == 1 ? C8293f.m35604o(1, this.f25668e) : 0;
        if ((this.f25667d & 2) == 2) {
            iM35604o += C8293f.m35604o(2, this.f25669f);
        }
        if ((this.f25667d & 4) == 4) {
            iM35604o += C8293f.m35607r(3, this.f25670i);
        }
        if ((this.f25667d & 16) == 16) {
            iM35604o += C8293f.m35607r(4, this.f25672o);
        }
        if ((this.f25667d & 8) == 8) {
            iM35604o += C8293f.m35604o(5, this.f25671n);
        }
        if ((this.f25667d & 32) == 32) {
            iM35604o += C8293f.m35604o(6, this.f25673p);
        }
        int iM35710u = iM35604o + m35710u() + this.f25666c.size();
        this.f25675r = iM35710u;
        return iM35710u;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25674q;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m28705S()) {
            this.f25674q = (byte) 0;
            return false;
        }
        if (m28706T() && !m28700N().mo27667d()) {
            this.f25674q = (byte) 0;
            return false;
        }
        if (m28708V() && !m28702P().mo27667d()) {
            this.f25674q = (byte) 0;
            return false;
        }
        if (m35709t()) {
            this.f25674q = (byte) 1;
            return true;
        }
        this.f25674q = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25667d & 1) == 1) {
            c8293f.m35632Z(1, this.f25668e);
        }
        if ((this.f25667d & 2) == 2) {
            c8293f.m35632Z(2, this.f25669f);
        }
        if ((this.f25667d & 4) == 4) {
            c8293f.m35635c0(3, this.f25670i);
        }
        if ((this.f25667d & 16) == 16) {
            c8293f.m35635c0(4, this.f25672o);
        }
        if ((this.f25667d & 8) == 8) {
            c8293f.m35632Z(5, this.f25671n);
        }
        if ((this.f25667d & 32) == 32) {
            c8293f.m35632Z(6, this.f25673p);
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25666c);
    }

    private C6527v(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25674q = (byte) -1;
        this.f25675r = -1;
        this.f25666c = cVar.m35701j();
    }

    private C6527v(boolean z10) {
        this.f25674q = (byte) -1;
        this.f25675r = -1;
        this.f25666c = AbstractC8291d.f31375a;
    }

    private C6527v(C8292e c8292e, C8294g c8294g) {
        C6523r.c cVarMo27668e;
        this.f25674q = (byte) -1;
        this.f25675r = -1;
        m28694X();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 8) {
                            this.f25667d |= 1;
                            this.f25668e = c8292e.m35573r();
                        } else if (iM35554J != 16) {
                            if (iM35554J == 26) {
                                cVarMo27668e = (this.f25667d & 4) == 4 ? this.f25670i.mo27668e() : null;
                                C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                                this.f25670i = c6523r;
                                if (cVarMo27668e != null) {
                                    cVarMo27668e.mo27694k(c6523r);
                                    this.f25670i = cVarMo27668e.m28543s();
                                }
                                this.f25667d |= 4;
                            } else if (iM35554J == 34) {
                                cVarMo27668e = (this.f25667d & 16) == 16 ? this.f25672o.mo27668e() : null;
                                C6523r c6523r2 = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                                this.f25672o = c6523r2;
                                if (cVarMo27668e != null) {
                                    cVarMo27668e.mo27694k(c6523r2);
                                    this.f25672o = cVarMo27668e.m28543s();
                                }
                                this.f25667d |= 16;
                            } else if (iM35554J == 40) {
                                this.f25667d |= 8;
                                this.f25671n = c8292e.m35573r();
                            } else if (iM35554J != 48) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                this.f25667d |= 32;
                                this.f25673p = c8292e.m35573r();
                            }
                        } else {
                            this.f25667d |= 2;
                            this.f25669f = c8292e.m35573r();
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25666c = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            } catch (C8298k e10) {
                throw e10.m35737i(this);
            } catch (IOException e11) {
                throw new C8298k(e11.getMessage()).m35737i(this);
            }
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25666c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.v$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25676d;

        /* JADX INFO: renamed from: e */
        private int f25677e;

        /* JADX INFO: renamed from: f */
        private int f25678f;

        /* JADX INFO: renamed from: n */
        private int f25680n;

        /* JADX INFO: renamed from: p */
        private int f25682p;

        /* JADX INFO: renamed from: i */
        private C6523r f25679i = C6523r.m28458Y();

        /* JADX INFO: renamed from: o */
        private C6523r f25681o = C6523r.m28458Y();

        private b() {
            m28715v();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28714u() {
            return new b();
        }

        /* JADX INFO: renamed from: A */
        public b m28716A(int i10) {
            this.f25676d |= 1;
            this.f25677e = i10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m28717B(int i10) {
            this.f25676d |= 2;
            this.f25678f = i10;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m28718C(int i10) {
            this.f25676d |= 8;
            this.f25680n = i10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m28719D(int i10) {
            this.f25676d |= 32;
            this.f25682p = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6527v build() {
            C6527v c6527vM28721s = m28721s();
            if (c6527vM28721s.mo27667d()) {
                return c6527vM28721s;
            }
            throw AbstractC8288a.a.m35499h(c6527vM28721s);
        }

        /* JADX INFO: renamed from: s */
        public C6527v m28721s() {
            C6527v c6527v = new C6527v(this);
            int i10 = this.f25676d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6527v.f25668e = this.f25677e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6527v.f25669f = this.f25678f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6527v.f25670i = this.f25679i;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6527v.f25671n = this.f25680n;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c6527v.f25672o = this.f25681o;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c6527v.f25673p = this.f25682p;
            c6527v.f25667d = i11;
            return c6527v;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28714u().mo27694k(m28721s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6527v c6527v) {
            if (c6527v == C6527v.m28693J()) {
                return this;
            }
            if (c6527v.m28704R()) {
                m28716A(c6527v.m28698L());
            }
            if (c6527v.m28705S()) {
                m28717B(c6527v.m28699M());
            }
            if (c6527v.m28706T()) {
                m28725y(c6527v.m28700N());
            }
            if (c6527v.m28707U()) {
                m28718C(c6527v.m28701O());
            }
            if (c6527v.m28708V()) {
                m28726z(c6527v.m28702P());
            }
            if (c6527v.m28709W()) {
                m28719D(c6527v.m28703Q());
            }
            m35706p(c6527v);
            m35702l(m35701j().m35519b(c6527v.f25666c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6527v c6527v = null;
            try {
                try {
                    C6527v c6527v2 = (C6527v) C6527v.f25665t.mo27673c(c8292e, c8294g);
                    if (c6527v2 != null) {
                        mo27694k(c6527v2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6527v c6527v3 = (C6527v) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6527v = c6527v3;
                        if (c6527v != null) {
                            mo27694k(c6527v);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6527v != null) {
                    mo27694k(c6527v);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: y */
        public b m28725y(C6523r c6523r) {
            if ((this.f25676d & 4) != 4 || this.f25679i == C6523r.m28458Y()) {
                this.f25679i = c6523r;
            } else {
                this.f25679i = C6523r.m28461z0(this.f25679i).mo27694k(c6523r).m28543s();
            }
            this.f25676d |= 4;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m28726z(C6523r c6523r) {
            if ((this.f25676d & 16) != 16 || this.f25681o == C6523r.m28458Y()) {
                this.f25681o = c6523r;
            } else {
                this.f25681o = C6523r.m28461z0(this.f25681o).mo27694k(c6523r).m28543s();
            }
            this.f25676d |= 16;
            return this;
        }

        /* JADX INFO: renamed from: v */
        private void m28715v() {
        }
    }
}
