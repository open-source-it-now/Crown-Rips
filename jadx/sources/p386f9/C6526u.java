package p386f9;

import java.io.IOException;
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

/* JADX INFO: renamed from: f9.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6526u extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: n */
    private static final C6526u f25653n;

    /* JADX INFO: renamed from: o */
    public static InterfaceC8305r f25654o = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25655b;

    /* JADX INFO: renamed from: c */
    private int f25656c;

    /* JADX INFO: renamed from: d */
    private List f25657d;

    /* JADX INFO: renamed from: e */
    private int f25658e;

    /* JADX INFO: renamed from: f */
    private byte f25659f;

    /* JADX INFO: renamed from: i */
    private int f25660i;

    /* JADX INFO: renamed from: f9.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6526u mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6526u(c8292e, c8294g);
        }
    }

    static {
        C6526u c6526u = new C6526u(true);
        f25653n = c6526u;
        c6526u.m28658D();
    }

    /* JADX INFO: renamed from: D */
    private void m28658D() {
        this.f25657d = Collections.EMPTY_LIST;
        this.f25658e = -1;
    }

    /* JADX INFO: renamed from: E */
    public static b m28659E() {
        return b.m28676q();
    }

    /* JADX INFO: renamed from: F */
    public static b m28660F(C6526u c6526u) {
        return m28659E().mo27694k(c6526u);
    }

    /* JADX INFO: renamed from: x */
    public static C6526u m28666x() {
        return f25653n;
    }

    /* JADX INFO: renamed from: A */
    public int m28667A() {
        return this.f25657d.size();
    }

    /* JADX INFO: renamed from: B */
    public List m28668B() {
        return this.f25657d;
    }

    /* JADX INFO: renamed from: C */
    public boolean m28669C() {
        return (this.f25656c & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28659E();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28660F(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25660i;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = 0;
        for (int i11 = 0; i11 < this.f25657d.size(); i11++) {
            iM35604o += C8293f.m35607r(1, (InterfaceC8303p) this.f25657d.get(i11));
        }
        if ((this.f25656c & 1) == 1) {
            iM35604o += C8293f.m35604o(2, this.f25658e);
        }
        int size = iM35604o + this.f25655b.size();
        this.f25660i = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25659f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m28667A(); i10++) {
            if (!m28673z(i10).mo27667d()) {
                this.f25659f = (byte) 0;
                return false;
            }
        }
        this.f25659f = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        for (int i10 = 0; i10 < this.f25657d.size(); i10++) {
            c8293f.m35635c0(1, (InterfaceC8303p) this.f25657d.get(i10));
        }
        if ((this.f25656c & 1) == 1) {
            c8293f.m35632Z(2, this.f25658e);
        }
        c8293f.m35640h0(this.f25655b);
    }

    /* JADX INFO: renamed from: y */
    public int m28672y() {
        return this.f25658e;
    }

    /* JADX INFO: renamed from: z */
    public C6523r m28673z(int i10) {
        return (C6523r) this.f25657d.get(i10);
    }

    private C6526u(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25659f = (byte) -1;
        this.f25660i = -1;
        this.f25655b = bVar.m35701j();
    }

    private C6526u(boolean z10) {
        this.f25659f = (byte) -1;
        this.f25660i = -1;
        this.f25655b = AbstractC8291d.f31375a;
    }

    private C6526u(C8292e c8292e, C8294g c8294g) {
        this.f25659f = (byte) -1;
        this.f25660i = -1;
        m28658D();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 10) {
                            if (!z11) {
                                this.f25657d = new ArrayList();
                                z11 = true;
                            }
                            this.f25657d.add(c8292e.m35575t(C6523r.f25546B, c8294g));
                        } else if (iM35554J != 16) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            this.f25656c |= 1;
                            this.f25658e = c8292e.m35573r();
                        }
                    }
                    z10 = true;
                } catch (C8298k e10) {
                    throw e10.m35737i(this);
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f25657d = Collections.unmodifiableList(this.f25657d);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25655b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25657d = Collections.unmodifiableList(this.f25657d);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25655b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25661b;

        /* JADX INFO: renamed from: c */
        private List f25662c = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: d */
        private int f25663d = -1;

        private b() {
            m28678s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28676q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28677r() {
            if ((this.f25661b & 1) != 1) {
                this.f25662c = new ArrayList(this.f25662c);
                this.f25661b |= 1;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6526u build() {
            C6526u c6526uM28680o = m28680o();
            if (c6526uM28680o.mo27667d()) {
                return c6526uM28680o;
            }
            throw AbstractC8288a.a.m35499h(c6526uM28680o);
        }

        /* JADX INFO: renamed from: o */
        public C6526u m28680o() {
            C6526u c6526u = new C6526u(this);
            int i10 = this.f25661b;
            if ((i10 & 1) == 1) {
                this.f25662c = Collections.unmodifiableList(this.f25662c);
                this.f25661b &= -2;
            }
            c6526u.f25657d = this.f25662c;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c6526u.f25658e = this.f25663d;
            c6526u.f25656c = i11;
            return c6526u;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28676q().mo27694k(m28680o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6526u c6526u) {
            if (c6526u == C6526u.m28666x()) {
                return this;
            }
            if (!c6526u.f25657d.isEmpty()) {
                if (this.f25662c.isEmpty()) {
                    this.f25662c = c6526u.f25657d;
                    this.f25661b &= -2;
                } else {
                    m28677r();
                    this.f25662c.addAll(c6526u.f25657d);
                }
            }
            if (c6526u.m28669C()) {
                m28684v(c6526u.m28672y());
            }
            m35702l(m35701j().m35519b(c6526u.f25655b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6526u c6526u = null;
            try {
                try {
                    C6526u c6526u2 = (C6526u) C6526u.f25654o.mo27673c(c8292e, c8294g);
                    if (c6526u2 != null) {
                        mo27694k(c6526u2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6526u c6526u3 = (C6526u) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6526u = c6526u3;
                        if (c6526u != null) {
                            mo27694k(c6526u);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6526u != null) {
                    mo27694k(c6526u);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: v */
        public b m28684v(int i10) {
            this.f25661b |= 2;
            this.f25663d = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        private void m28678s() {
        }
    }
}
