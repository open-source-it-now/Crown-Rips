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

/* JADX INFO: renamed from: f9.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6529x extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: f */
    private static final C6529x f25714f;

    /* JADX INFO: renamed from: i */
    public static InterfaceC8305r f25715i = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25716b;

    /* JADX INFO: renamed from: c */
    private List f25717c;

    /* JADX INFO: renamed from: d */
    private byte f25718d;

    /* JADX INFO: renamed from: e */
    private int f25719e;

    /* JADX INFO: renamed from: f9.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6529x mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6529x(c8292e, c8294g);
        }
    }

    static {
        C6529x c6529x = new C6529x(true);
        f25714f = c6529x;
        c6529x.m28777y();
    }

    /* JADX INFO: renamed from: A */
    public static b m28772A(C6529x c6529x) {
        return m28778z().mo27694k(c6529x);
    }

    /* JADX INFO: renamed from: v */
    public static C6529x m28776v() {
        return f25714f;
    }

    /* JADX INFO: renamed from: y */
    private void m28777y() {
        this.f25717c = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: z */
    public static b m28778z() {
        return b.m28785q();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28778z();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28772A(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25719e;
        if (i10 != -1) {
            return i10;
        }
        int iM35607r = 0;
        for (int i11 = 0; i11 < this.f25717c.size(); i11++) {
            iM35607r += C8293f.m35607r(1, (InterfaceC8303p) this.f25717c.get(i11));
        }
        int size = iM35607r + this.f25716b.size();
        this.f25719e = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25718d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f25718d = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        for (int i10 = 0; i10 < this.f25717c.size(); i10++) {
            c8293f.m35635c0(1, (InterfaceC8303p) this.f25717c.get(i10));
        }
        c8293f.m35640h0(this.f25716b);
    }

    /* JADX INFO: renamed from: w */
    public int m28781w() {
        return this.f25717c.size();
    }

    /* JADX INFO: renamed from: x */
    public List m28782x() {
        return this.f25717c;
    }

    private C6529x(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25718d = (byte) -1;
        this.f25719e = -1;
        this.f25716b = bVar.m35701j();
    }

    private C6529x(boolean z10) {
        this.f25718d = (byte) -1;
        this.f25719e = -1;
        this.f25716b = AbstractC8291d.f31375a;
    }

    private C6529x(C8292e c8292e, C8294g c8294g) {
        this.f25718d = (byte) -1;
        this.f25719e = -1;
        m28777y();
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
                                    this.f25717c = new ArrayList();
                                    z11 = true;
                                }
                                this.f25717c.add(c8292e.m35575t(C6528w.f25684s, c8294g));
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
                    this.f25717c = Collections.unmodifiableList(this.f25717c);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25716b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25717c = Collections.unmodifiableList(this.f25717c);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25716b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.x$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25720b;

        /* JADX INFO: renamed from: c */
        private List f25721c = Collections.EMPTY_LIST;

        private b() {
            m28787s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28785q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28786r() {
            if ((this.f25720b & 1) != 1) {
                this.f25721c = new ArrayList(this.f25721c);
                this.f25720b |= 1;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6529x build() {
            C6529x c6529xM28789o = m28789o();
            if (c6529xM28789o.mo27667d()) {
                return c6529xM28789o;
            }
            throw AbstractC8288a.a.m35499h(c6529xM28789o);
        }

        /* JADX INFO: renamed from: o */
        public C6529x m28789o() {
            C6529x c6529x = new C6529x(this);
            if ((this.f25720b & 1) == 1) {
                this.f25721c = Collections.unmodifiableList(this.f25721c);
                this.f25720b &= -2;
            }
            c6529x.f25717c = this.f25721c;
            return c6529x;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28785q().mo27694k(m28789o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6529x c6529x) {
            if (c6529x == C6529x.m28776v()) {
                return this;
            }
            if (!c6529x.f25717c.isEmpty()) {
                if (this.f25721c.isEmpty()) {
                    this.f25721c = c6529x.f25717c;
                    this.f25720b &= -2;
                } else {
                    m28786r();
                    this.f25721c.addAll(c6529x.f25717c);
                }
            }
            m35702l(m35701j().m35519b(c6529x.f25716b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6529x c6529x = null;
            try {
                try {
                    C6529x c6529x2 = (C6529x) C6529x.f25715i.mo27673c(c8292e, c8294g);
                    if (c6529x2 != null) {
                        mo27694k(c6529x2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6529x c6529x3 = (C6529x) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6529x = c6529x3;
                        if (c6529x != null) {
                            mo27694k(c6529x);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6529x != null) {
                    mo27694k(c6529x);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: s */
        private void m28787s() {
        }
    }
}
