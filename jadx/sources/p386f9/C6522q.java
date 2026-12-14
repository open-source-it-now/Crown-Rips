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
import p474m9.C8300m;
import p474m9.InterfaceC8301n;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;
import p474m9.InterfaceC8306s;

/* JADX INFO: renamed from: f9.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6522q extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: f */
    private static final C6522q f25537f;

    /* JADX INFO: renamed from: i */
    public static InterfaceC8305r f25538i = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25539b;

    /* JADX INFO: renamed from: c */
    private InterfaceC8301n f25540c;

    /* JADX INFO: renamed from: d */
    private byte f25541d;

    /* JADX INFO: renamed from: e */
    private int f25542e;

    /* JADX INFO: renamed from: f9.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6522q mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6522q(c8292e, c8294g);
        }
    }

    static {
        C6522q c6522q = new C6522q(true);
        f25537f = c6522q;
        c6522q.m28425y();
    }

    /* JADX INFO: renamed from: A */
    public static b m28420A(C6522q c6522q) {
        return m28426z().mo27694k(c6522q);
    }

    /* JADX INFO: renamed from: v */
    public static C6522q m28424v() {
        return f25537f;
    }

    /* JADX INFO: renamed from: y */
    private void m28425y() {
        this.f25540c = C8300m.f31434b;
    }

    /* JADX INFO: renamed from: z */
    public static b m28426z() {
        return b.m28433q();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28426z();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28420A(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25542e;
        if (i10 != -1) {
            return i10;
        }
        int iM35594e = 0;
        for (int i11 = 0; i11 < this.f25540c.size(); i11++) {
            iM35594e += C8293f.m35594e(this.f25540c.mo35745g1(i11));
        }
        int size = iM35594e + m28430x().size() + this.f25539b.size();
        this.f25542e = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25541d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f25541d = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        for (int i10 = 0; i10 < this.f25540c.size(); i10++) {
            c8293f.m35620N(1, this.f25540c.mo35745g1(i10));
        }
        c8293f.m35640h0(this.f25539b);
    }

    /* JADX INFO: renamed from: w */
    public String m28429w(int i10) {
        return (String) this.f25540c.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public InterfaceC8306s m28430x() {
        return this.f25540c;
    }

    private C6522q(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25541d = (byte) -1;
        this.f25542e = -1;
        this.f25539b = bVar.m35701j();
    }

    private C6522q(boolean z10) {
        this.f25541d = (byte) -1;
        this.f25542e = -1;
        this.f25539b = AbstractC8291d.f31375a;
    }

    private C6522q(C8292e c8292e, C8294g c8294g) {
        this.f25541d = (byte) -1;
        this.f25542e = -1;
        m28425y();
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
                                AbstractC8291d abstractC8291dM35566k = c8292e.m35566k();
                                if (!z11) {
                                    this.f25540c = new C8300m();
                                    z11 = true;
                                }
                                this.f25540c.mo35747q1(abstractC8291dM35566k);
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
                    this.f25540c = this.f25540c.mo35748v();
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25539b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25540c = this.f25540c.mo35748v();
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25539b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25543b;

        /* JADX INFO: renamed from: c */
        private InterfaceC8301n f25544c = C8300m.f31434b;

        private b() {
            m28435s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28433q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28434r() {
            if ((this.f25543b & 1) != 1) {
                this.f25544c = new C8300m(this.f25544c);
                this.f25543b |= 1;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6522q build() {
            C6522q c6522qM28437o = m28437o();
            if (c6522qM28437o.mo27667d()) {
                return c6522qM28437o;
            }
            throw AbstractC8288a.a.m35499h(c6522qM28437o);
        }

        /* JADX INFO: renamed from: o */
        public C6522q m28437o() {
            C6522q c6522q = new C6522q(this);
            if ((this.f25543b & 1) == 1) {
                this.f25544c = this.f25544c.mo35748v();
                this.f25543b &= -2;
            }
            c6522q.f25540c = this.f25544c;
            return c6522q;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28433q().mo27694k(m28437o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6522q c6522q) {
            if (c6522q == C6522q.m28424v()) {
                return this;
            }
            if (!c6522q.f25540c.isEmpty()) {
                if (this.f25544c.isEmpty()) {
                    this.f25544c = c6522q.f25540c;
                    this.f25543b &= -2;
                } else {
                    m28434r();
                    this.f25544c.addAll(c6522q.f25540c);
                }
            }
            m35702l(m35701j().m35519b(c6522q.f25539b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6522q c6522q = null;
            try {
                try {
                    C6522q c6522q2 = (C6522q) C6522q.f25538i.mo27673c(c8292e, c8294g);
                    if (c6522q2 != null) {
                        mo27694k(c6522q2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6522q c6522q3 = (C6522q) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6522q = c6522q3;
                        if (c6522q != null) {
                            mo27694k(c6522q);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6522q != null) {
                    mo27694k(c6522q);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: s */
        private void m28435s() {
        }
    }
}
