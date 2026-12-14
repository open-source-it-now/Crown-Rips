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

/* JADX INFO: renamed from: f9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6511f extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: f */
    private static final C6511f f25317f;

    /* JADX INFO: renamed from: i */
    public static InterfaceC8305r f25318i = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25319b;

    /* JADX INFO: renamed from: c */
    private List f25320c;

    /* JADX INFO: renamed from: d */
    private byte f25321d;

    /* JADX INFO: renamed from: e */
    private int f25322e;

    /* JADX INFO: renamed from: f9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6511f mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6511f(c8292e, c8294g);
        }
    }

    static {
        C6511f c6511f = new C6511f(true);
        f25317f = c6511f;
        c6511f.m27988y();
    }

    /* JADX INFO: renamed from: A */
    public static b m27983A(C6511f c6511f) {
        return m27989z().mo27694k(c6511f);
    }

    /* JADX INFO: renamed from: v */
    public static C6511f m27987v() {
        return f25317f;
    }

    /* JADX INFO: renamed from: y */
    private void m27988y() {
        this.f25320c = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: z */
    public static b m27989z() {
        return b.m27996q();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m27989z();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m27983A(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25322e;
        if (i10 != -1) {
            return i10;
        }
        int iM35607r = 0;
        for (int i11 = 0; i11 < this.f25320c.size(); i11++) {
            iM35607r += C8293f.m35607r(1, (InterfaceC8303p) this.f25320c.get(i11));
        }
        int size = iM35607r + this.f25319b.size();
        this.f25322e = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25321d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m27993x(); i10++) {
            if (!m27992w(i10).mo27667d()) {
                this.f25321d = (byte) 0;
                return false;
            }
        }
        this.f25321d = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        for (int i10 = 0; i10 < this.f25320c.size(); i10++) {
            c8293f.m35635c0(1, (InterfaceC8303p) this.f25320c.get(i10));
        }
        c8293f.m35640h0(this.f25319b);
    }

    /* JADX INFO: renamed from: w */
    public C6512g m27992w(int i10) {
        return (C6512g) this.f25320c.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public int m27993x() {
        return this.f25320c.size();
    }

    private C6511f(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25321d = (byte) -1;
        this.f25322e = -1;
        this.f25319b = bVar.m35701j();
    }

    private C6511f(boolean z10) {
        this.f25321d = (byte) -1;
        this.f25322e = -1;
        this.f25319b = AbstractC8291d.f31375a;
    }

    private C6511f(C8292e c8292e, C8294g c8294g) {
        this.f25321d = (byte) -1;
        this.f25322e = -1;
        m27988y();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J != 10) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                if (!z11) {
                                    this.f25320c = new ArrayList();
                                    z11 = true;
                                }
                                this.f25320c.add(c8292e.m35575t(C6512g.f25326q, c8294g));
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
                if (z11) {
                    this.f25320c = Collections.unmodifiableList(this.f25320c);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25319b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25320c = Collections.unmodifiableList(this.f25320c);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25319b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25323b;

        /* JADX INFO: renamed from: c */
        private List f25324c = Collections.EMPTY_LIST;

        private b() {
            m27998s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m27996q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m27997r() {
            if ((this.f25323b & 1) != 1) {
                this.f25324c = new ArrayList(this.f25324c);
                this.f25323b |= 1;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6511f build() {
            C6511f c6511fM28000o = m28000o();
            if (c6511fM28000o.mo27667d()) {
                return c6511fM28000o;
            }
            throw AbstractC8288a.a.m35499h(c6511fM28000o);
        }

        /* JADX INFO: renamed from: o */
        public C6511f m28000o() {
            C6511f c6511f = new C6511f(this);
            if ((this.f25323b & 1) == 1) {
                this.f25324c = Collections.unmodifiableList(this.f25324c);
                this.f25323b &= -2;
            }
            c6511f.f25320c = this.f25324c;
            return c6511f;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m27996q().mo27694k(m28000o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6511f c6511f) {
            if (c6511f == C6511f.m27987v()) {
                return this;
            }
            if (!c6511f.f25320c.isEmpty()) {
                if (this.f25324c.isEmpty()) {
                    this.f25324c = c6511f.f25320c;
                    this.f25323b &= -2;
                } else {
                    m27997r();
                    this.f25324c.addAll(c6511f.f25320c);
                }
            }
            m35702l(m35701j().m35519b(c6511f.f25319b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6511f c6511f = null;
            try {
                try {
                    C6511f c6511f2 = (C6511f) C6511f.f25318i.mo27673c(c8292e, c8294g);
                    if (c6511f2 != null) {
                        mo27694k(c6511f2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6511f c6511f3 = (C6511f) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6511f = c6511f3;
                        if (c6511f != null) {
                            mo27694k(c6511f);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6511f != null) {
                    mo27694k(c6511f);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: s */
        private void m27998s() {
        }
    }
}
