package p386f9;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p474m9.AbstractC8288a;
import p474m9.AbstractC8289b;
import p474m9.AbstractC8291d;
import p474m9.AbstractC8296i;
import p474m9.C8292e;
import p474m9.C8293f;
import p474m9.C8294g;
import p474m9.C8298k;
import p474m9.InterfaceC8303p;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;

/* JADX INFO: renamed from: f9.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6519n extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: q */
    private static final C6519n f25457q;

    /* JADX INFO: renamed from: r */
    public static InterfaceC8305r f25458r = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25459c;

    /* JADX INFO: renamed from: d */
    private int f25460d;

    /* JADX INFO: renamed from: e */
    private C6522q f25461e;

    /* JADX INFO: renamed from: f */
    private C6521p f25462f;

    /* JADX INFO: renamed from: i */
    private C6518m f25463i;

    /* JADX INFO: renamed from: n */
    private List f25464n;

    /* JADX INFO: renamed from: o */
    private byte f25465o;

    /* JADX INFO: renamed from: p */
    private int f25466p;

    /* JADX INFO: renamed from: f9.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6519n mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6519n(c8292e, c8294g);
        }
    }

    static {
        C6519n c6519n = new C6519n(true);
        f25457q = c6519n;
        c6519n.m28256T();
    }

    /* JADX INFO: renamed from: L */
    public static C6519n m28255L() {
        return f25457q;
    }

    /* JADX INFO: renamed from: T */
    private void m28256T() {
        this.f25461e = C6522q.m28424v();
        this.f25462f = C6521p.m28372v();
        this.f25463i = C6518m.m28213L();
        this.f25464n = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: U */
    public static b m28257U() {
        return b.m28274u();
    }

    /* JADX INFO: renamed from: V */
    public static b m28258V(C6519n c6519n) {
        return m28257U().mo27694k(c6519n);
    }

    /* JADX INFO: renamed from: X */
    public static C6519n m28259X(InputStream inputStream, C8294g c8294g) {
        return (C6519n) f25458r.mo35502a(inputStream, c8294g);
    }

    /* JADX INFO: renamed from: I */
    public C6508c m28260I(int i10) {
        return (C6508c) this.f25464n.get(i10);
    }

    /* JADX INFO: renamed from: J */
    public int m28261J() {
        return this.f25464n.size();
    }

    /* JADX INFO: renamed from: K */
    public List m28262K() {
        return this.f25464n;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C6519n mo27854a() {
        return f25457q;
    }

    /* JADX INFO: renamed from: N */
    public C6518m m28264N() {
        return this.f25463i;
    }

    /* JADX INFO: renamed from: O */
    public C6521p m28265O() {
        return this.f25462f;
    }

    /* JADX INFO: renamed from: P */
    public C6522q m28266P() {
        return this.f25461e;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m28267Q() {
        return (this.f25460d & 4) == 4;
    }

    /* JADX INFO: renamed from: R */
    public boolean m28268R() {
        return (this.f25460d & 2) == 2;
    }

    /* JADX INFO: renamed from: S */
    public boolean m28269S() {
        return (this.f25460d & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28257U();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28258V(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25466p;
        if (i10 != -1) {
            return i10;
        }
        int iM35607r = (this.f25460d & 1) == 1 ? C8293f.m35607r(1, this.f25461e) : 0;
        if ((this.f25460d & 2) == 2) {
            iM35607r += C8293f.m35607r(2, this.f25462f);
        }
        if ((this.f25460d & 4) == 4) {
            iM35607r += C8293f.m35607r(3, this.f25463i);
        }
        for (int i11 = 0; i11 < this.f25464n.size(); i11++) {
            iM35607r += C8293f.m35607r(4, (InterfaceC8303p) this.f25464n.get(i11));
        }
        int iM35710u = iM35607r + m35710u() + this.f25459c.size();
        this.f25466p = iM35710u;
        return iM35710u;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25465o;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m28268R() && !m28265O().mo27667d()) {
            this.f25465o = (byte) 0;
            return false;
        }
        if (m28267Q() && !m28264N().mo27667d()) {
            this.f25465o = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28261J(); i10++) {
            if (!m28260I(i10).mo27667d()) {
                this.f25465o = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25465o = (byte) 1;
            return true;
        }
        this.f25465o = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25460d & 1) == 1) {
            c8293f.m35635c0(1, this.f25461e);
        }
        if ((this.f25460d & 2) == 2) {
            c8293f.m35635c0(2, this.f25462f);
        }
        if ((this.f25460d & 4) == 4) {
            c8293f.m35635c0(3, this.f25463i);
        }
        for (int i10 = 0; i10 < this.f25464n.size(); i10++) {
            c8293f.m35635c0(4, (InterfaceC8303p) this.f25464n.get(i10));
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25459c);
    }

    private C6519n(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25465o = (byte) -1;
        this.f25466p = -1;
        this.f25459c = cVar.m35701j();
    }

    private C6519n(boolean z10) {
        this.f25465o = (byte) -1;
        this.f25466p = -1;
        this.f25459c = AbstractC8291d.f31375a;
    }

    private C6519n(C8292e c8292e, C8294g c8294g) {
        this.f25465o = (byte) -1;
        this.f25466p = -1;
        m28256T();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 10) {
                            C6522q.b bVarM28428C = (this.f25460d & 1) == 1 ? this.f25461e.mo27668e() : null;
                            C6522q c6522q = (C6522q) c8292e.m35575t(C6522q.f25538i, c8294g);
                            this.f25461e = c6522q;
                            if (bVarM28428C != null) {
                                bVarM28428C.mo27694k(c6522q);
                                this.f25461e = bVarM28428C.m28437o();
                            }
                            this.f25460d |= 1;
                        } else if (iM35554J == 18) {
                            C6521p.b bVarM28376C = (this.f25460d & 2) == 2 ? this.f25462f.mo27668e() : null;
                            C6521p c6521p = (C6521p) c8292e.m35575t(C6521p.f25511i, c8294g);
                            this.f25462f = c6521p;
                            if (bVarM28376C != null) {
                                bVarM28376C.mo27694k(c6521p);
                                this.f25462f = bVarM28376C.m28385o();
                            }
                            this.f25460d |= 2;
                        } else if (iM35554J == 26) {
                            C6518m.b bVarMo27668e = (this.f25460d & 4) == 4 ? this.f25463i.mo27668e() : null;
                            C6518m c6518m = (C6518m) c8292e.m35575t(C6518m.f25441s, c8294g);
                            this.f25463i = c6518m;
                            if (bVarMo27668e != null) {
                                bVarMo27668e.mo27694k(c6518m);
                                this.f25463i = bVarMo27668e.m28245s();
                            }
                            this.f25460d |= 4;
                        } else if (iM35554J != 34) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            int i10 = (c10 == true ? 1 : 0) & '\b';
                            c10 = c10;
                            if (i10 != 8) {
                                this.f25464n = new ArrayList();
                                c10 = '\b';
                            }
                            this.f25464n.add(c8292e.m35575t(C6508c.f25219S, c8294g));
                        }
                    }
                    z10 = true;
                } catch (C8298k e10) {
                    throw e10.m35737i(this);
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                if (((c10 == true ? 1 : 0) & '\b') == 8) {
                    this.f25464n = Collections.unmodifiableList(this.f25464n);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25459c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (((c10 == true ? 1 : 0) & '\b') == 8) {
            this.f25464n = Collections.unmodifiableList(this.f25464n);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25459c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25467d;

        /* JADX INFO: renamed from: e */
        private C6522q f25468e = C6522q.m28424v();

        /* JADX INFO: renamed from: f */
        private C6521p f25469f = C6521p.m28372v();

        /* JADX INFO: renamed from: i */
        private C6518m f25470i = C6518m.m28213L();

        /* JADX INFO: renamed from: n */
        private List f25471n = Collections.EMPTY_LIST;

        private b() {
            m28276w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28274u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28275v() {
            if ((this.f25467d & 8) != 8) {
                this.f25471n = new ArrayList(this.f25471n);
                this.f25467d |= 8;
            }
        }

        /* JADX INFO: renamed from: A */
        public b m28277A(C6521p c6521p) {
            if ((this.f25467d & 2) != 2 || this.f25469f == C6521p.m28372v()) {
                this.f25469f = c6521p;
            } else {
                this.f25469f = C6521p.m28368A(this.f25469f).mo27694k(c6521p).m28385o();
            }
            this.f25467d |= 2;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m28278B(C6522q c6522q) {
            if ((this.f25467d & 1) != 1 || this.f25468e == C6522q.m28424v()) {
                this.f25468e = c6522q;
            } else {
                this.f25468e = C6522q.m28420A(this.f25468e).mo27694k(c6522q).m28437o();
            }
            this.f25467d |= 1;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6519n build() {
            C6519n c6519nM28280s = m28280s();
            if (c6519nM28280s.mo27667d()) {
                return c6519nM28280s;
            }
            throw AbstractC8288a.a.m35499h(c6519nM28280s);
        }

        /* JADX INFO: renamed from: s */
        public C6519n m28280s() {
            C6519n c6519n = new C6519n(this);
            int i10 = this.f25467d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6519n.f25461e = this.f25468e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6519n.f25462f = this.f25469f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6519n.f25463i = this.f25470i;
            if ((this.f25467d & 8) == 8) {
                this.f25471n = Collections.unmodifiableList(this.f25471n);
                this.f25467d &= -9;
            }
            c6519n.f25464n = this.f25471n;
            c6519n.f25460d = i11;
            return c6519n;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28274u().mo27694k(m28280s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6519n c6519n) {
            if (c6519n == C6519n.m28255L()) {
                return this;
            }
            if (c6519n.m28269S()) {
                m28278B(c6519n.m28266P());
            }
            if (c6519n.m28268R()) {
                m28277A(c6519n.m28265O());
            }
            if (c6519n.m28267Q()) {
                m28284z(c6519n.m28264N());
            }
            if (!c6519n.f25464n.isEmpty()) {
                if (this.f25471n.isEmpty()) {
                    this.f25471n = c6519n.f25464n;
                    this.f25467d &= -9;
                } else {
                    m28275v();
                    this.f25471n.addAll(c6519n.f25464n);
                }
            }
            m35706p(c6519n);
            m35702l(m35701j().m35519b(c6519n.f25459c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6519n c6519n = null;
            try {
                try {
                    C6519n c6519n2 = (C6519n) C6519n.f25458r.mo27673c(c8292e, c8294g);
                    if (c6519n2 != null) {
                        mo27694k(c6519n2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6519n c6519n3 = (C6519n) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6519n = c6519n3;
                        if (c6519n != null) {
                            mo27694k(c6519n);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6519n != null) {
                    mo27694k(c6519n);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: z */
        public b m28284z(C6518m c6518m) {
            if ((this.f25467d & 4) != 4 || this.f25470i == C6518m.m28213L()) {
                this.f25470i = c6518m;
            } else {
                this.f25470i = C6518m.m28216c0(this.f25470i).mo27694k(c6518m).m28245s();
            }
            this.f25467d |= 4;
            return this;
        }

        /* JADX INFO: renamed from: w */
        private void m28276w() {
        }
    }
}
