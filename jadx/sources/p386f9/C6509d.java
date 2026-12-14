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

/* JADX INFO: renamed from: f9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6509d extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: n */
    private static final C6509d f25291n;

    /* JADX INFO: renamed from: o */
    public static InterfaceC8305r f25292o = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25293b;

    /* JADX INFO: renamed from: c */
    private int f25294c;

    /* JADX INFO: renamed from: d */
    private int f25295d;

    /* JADX INFO: renamed from: e */
    private AbstractC8291d f25296e;

    /* JADX INFO: renamed from: f */
    private byte f25297f;

    /* JADX INFO: renamed from: i */
    private int f25298i;

    /* JADX INFO: renamed from: f9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6509d mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6509d(c8292e, c8294g);
        }
    }

    static {
        C6509d c6509d = new C6509d(true);
        f25291n = c6509d;
        c6509d.m27921B();
    }

    /* JADX INFO: renamed from: B */
    private void m27921B() {
        this.f25295d = 0;
        this.f25296e = AbstractC8291d.f31375a;
    }

    /* JADX INFO: renamed from: C */
    public static b m27922C() {
        return b.m27937q();
    }

    /* JADX INFO: renamed from: D */
    public static b m27923D(C6509d c6509d) {
        return m27922C().mo27694k(c6509d);
    }

    /* JADX INFO: renamed from: x */
    public static C6509d m27928x() {
        return f25291n;
    }

    /* JADX INFO: renamed from: A */
    public boolean m27929A() {
        return (this.f25294c & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m27922C();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m27923D(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25298i;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25294c & 1) == 1 ? C8293f.m35604o(1, this.f25295d) : 0;
        if ((this.f25294c & 2) == 2) {
            iM35604o += C8293f.m35593d(2, this.f25296e);
        }
        int size = iM35604o + this.f25293b.size();
        this.f25298i = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25297f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27929A()) {
            this.f25297f = (byte) 0;
            return false;
        }
        if (m27934z()) {
            this.f25297f = (byte) 1;
            return true;
        }
        this.f25297f = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        if ((this.f25294c & 1) == 1) {
            c8293f.m35632Z(1, this.f25295d);
        }
        if ((this.f25294c & 2) == 2) {
            c8293f.m35620N(2, this.f25296e);
        }
        c8293f.m35640h0(this.f25293b);
    }

    /* JADX INFO: renamed from: w */
    public AbstractC8291d m27932w() {
        return this.f25296e;
    }

    /* JADX INFO: renamed from: y */
    public int m27933y() {
        return this.f25295d;
    }

    /* JADX INFO: renamed from: z */
    public boolean m27934z() {
        return (this.f25294c & 2) == 2;
    }

    private C6509d(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25297f = (byte) -1;
        this.f25298i = -1;
        this.f25293b = bVar.m35701j();
    }

    private C6509d(boolean z10) {
        this.f25297f = (byte) -1;
        this.f25298i = -1;
        this.f25293b = AbstractC8291d.f31375a;
    }

    private C6509d(C8292e c8292e, C8294g c8294g) {
        this.f25297f = (byte) -1;
        this.f25298i = -1;
        m27921B();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 8) {
                            this.f25294c |= 1;
                            this.f25295d = c8292e.m35573r();
                        } else if (iM35554J != 18) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            this.f25294c |= 2;
                            this.f25296e = c8292e.m35566k();
                        }
                    }
                    z10 = true;
                } catch (C8298k e10) {
                    throw e10.m35737i(this);
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25293b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25293b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25299b;

        /* JADX INFO: renamed from: c */
        private int f25300c;

        /* JADX INFO: renamed from: d */
        private AbstractC8291d f25301d = AbstractC8291d.f31375a;

        private b() {
            m27938r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m27937q() {
            return new b();
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6509d build() {
            C6509d c6509dM27940o = m27940o();
            if (c6509dM27940o.mo27667d()) {
                return c6509dM27940o;
            }
            throw AbstractC8288a.a.m35499h(c6509dM27940o);
        }

        /* JADX INFO: renamed from: o */
        public C6509d m27940o() {
            C6509d c6509d = new C6509d(this);
            int i10 = this.f25299b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6509d.f25295d = this.f25300c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6509d.f25296e = this.f25301d;
            c6509d.f25294c = i11;
            return c6509d;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m27937q().mo27694k(m27940o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6509d c6509d) {
            if (c6509d == C6509d.m27928x()) {
                return this;
            }
            if (c6509d.m27929A()) {
                m27945v(c6509d.m27933y());
            }
            if (c6509d.m27934z()) {
                m27944u(c6509d.m27932w());
            }
            m35702l(m35701j().m35519b(c6509d.f25293b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6509d c6509d = null;
            try {
                try {
                    C6509d c6509d2 = (C6509d) C6509d.f25292o.mo27673c(c8292e, c8294g);
                    if (c6509d2 != null) {
                        mo27694k(c6509d2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6509d c6509d3 = (C6509d) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6509d = c6509d3;
                        if (c6509d != null) {
                            mo27694k(c6509d);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6509d != null) {
                    mo27694k(c6509d);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: u */
        public b m27944u(AbstractC8291d abstractC8291d) {
            abstractC8291d.getClass();
            this.f25299b |= 2;
            this.f25301d = abstractC8291d;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m27945v(int i10) {
            this.f25299b |= 1;
            this.f25300c = i10;
            return this;
        }

        /* JADX INFO: renamed from: r */
        private void m27938r() {
        }
    }
}
