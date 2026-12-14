package p386f9;

import java.io.IOException;
import p474m9.AbstractC8288a;
import p474m9.AbstractC8289b;
import p474m9.AbstractC8291d;
import p474m9.AbstractC8296i;
import p474m9.AbstractC8297j;
import p474m9.C8292e;
import p474m9.C8293f;
import p474m9.C8294g;
import p474m9.C8298k;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;

/* JADX INFO: renamed from: f9.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6528w extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: r */
    private static final C6528w f25683r;

    /* JADX INFO: renamed from: s */
    public static InterfaceC8305r f25684s = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25685b;

    /* JADX INFO: renamed from: c */
    private int f25686c;

    /* JADX INFO: renamed from: d */
    private int f25687d;

    /* JADX INFO: renamed from: e */
    private int f25688e;

    /* JADX INFO: renamed from: f */
    private c f25689f;

    /* JADX INFO: renamed from: i */
    private int f25690i;

    /* JADX INFO: renamed from: n */
    private int f25691n;

    /* JADX INFO: renamed from: o */
    private d f25692o;

    /* JADX INFO: renamed from: p */
    private byte f25693p;

    /* JADX INFO: renamed from: q */
    private int f25694q;

    /* JADX INFO: renamed from: f9.w$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6528w mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6528w(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.w$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c implements AbstractC8297j.a {
        WARNING(0, 0),
        ERROR(1, 1),
        HIDDEN(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25705e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25707a;

        /* JADX INFO: renamed from: f9.w$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo27766a(int i10) {
                return c.m28768a(i10);
            }
        }

        c(int i10, int i11) {
            this.f25707a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static c m28768a(int i10) {
            if (i10 == 0) {
                return WARNING;
            }
            if (i10 == 1) {
                return ERROR;
            }
            if (i10 != 2) {
                return null;
            }
            return HIDDEN;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25707a;
        }
    }

    /* JADX INFO: renamed from: f9.w$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d implements AbstractC8297j.a {
        LANGUAGE_VERSION(0, 0),
        COMPILER_VERSION(1, 1),
        API_VERSION(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25711e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25713a;

        /* JADX INFO: renamed from: f9.w$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d mo27766a(int i10) {
                return d.m28770a(i10);
            }
        }

        d(int i10, int i11) {
            this.f25713a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static d m28770a(int i10) {
            if (i10 == 0) {
                return LANGUAGE_VERSION;
            }
            if (i10 == 1) {
                return COMPILER_VERSION;
            }
            if (i10 != 2) {
                return null;
            }
            return API_VERSION;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25713a;
        }
    }

    static {
        C6528w c6528w = new C6528w(true);
        f25683r = c6528w;
        c6528w.m28728N();
    }

    /* JADX INFO: renamed from: A */
    public static C6528w m28727A() {
        return f25683r;
    }

    /* JADX INFO: renamed from: N */
    private void m28728N() {
        this.f25687d = 0;
        this.f25688e = 0;
        this.f25689f = c.ERROR;
        this.f25690i = 0;
        this.f25691n = 0;
        this.f25692o = d.LANGUAGE_VERSION;
    }

    /* JADX INFO: renamed from: O */
    public static b m28729O() {
        return b.m28755q();
    }

    /* JADX INFO: renamed from: P */
    public static b m28730P(C6528w c6528w) {
        return m28729O().mo27694k(c6528w);
    }

    /* JADX INFO: renamed from: B */
    public int m28739B() {
        return this.f25690i;
    }

    /* JADX INFO: renamed from: C */
    public c m28740C() {
        return this.f25689f;
    }

    /* JADX INFO: renamed from: D */
    public int m28741D() {
        return this.f25691n;
    }

    /* JADX INFO: renamed from: E */
    public int m28742E() {
        return this.f25687d;
    }

    /* JADX INFO: renamed from: F */
    public int m28743F() {
        return this.f25688e;
    }

    /* JADX INFO: renamed from: G */
    public d m28744G() {
        return this.f25692o;
    }

    /* JADX INFO: renamed from: H */
    public boolean m28745H() {
        return (this.f25686c & 8) == 8;
    }

    /* JADX INFO: renamed from: I */
    public boolean m28746I() {
        return (this.f25686c & 4) == 4;
    }

    /* JADX INFO: renamed from: J */
    public boolean m28747J() {
        return (this.f25686c & 16) == 16;
    }

    /* JADX INFO: renamed from: K */
    public boolean m28748K() {
        return (this.f25686c & 1) == 1;
    }

    /* JADX INFO: renamed from: L */
    public boolean m28749L() {
        return (this.f25686c & 2) == 2;
    }

    /* JADX INFO: renamed from: M */
    public boolean m28750M() {
        return (this.f25686c & 32) == 32;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: Q, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28729O();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28730P(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25694q;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25686c & 1) == 1 ? C8293f.m35604o(1, this.f25687d) : 0;
        if ((this.f25686c & 2) == 2) {
            iM35604o += C8293f.m35604o(2, this.f25688e);
        }
        if ((this.f25686c & 4) == 4) {
            iM35604o += C8293f.m35597h(3, this.f25689f.getNumber());
        }
        if ((this.f25686c & 8) == 8) {
            iM35604o += C8293f.m35604o(4, this.f25690i);
        }
        if ((this.f25686c & 16) == 16) {
            iM35604o += C8293f.m35604o(5, this.f25691n);
        }
        if ((this.f25686c & 32) == 32) {
            iM35604o += C8293f.m35597h(6, this.f25692o.getNumber());
        }
        int size = iM35604o + this.f25685b.size();
        this.f25694q = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25693p;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        this.f25693p = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        if ((this.f25686c & 1) == 1) {
            c8293f.m35632Z(1, this.f25687d);
        }
        if ((this.f25686c & 2) == 2) {
            c8293f.m35632Z(2, this.f25688e);
        }
        if ((this.f25686c & 4) == 4) {
            c8293f.m35624R(3, this.f25689f.getNumber());
        }
        if ((this.f25686c & 8) == 8) {
            c8293f.m35632Z(4, this.f25690i);
        }
        if ((this.f25686c & 16) == 16) {
            c8293f.m35632Z(5, this.f25691n);
        }
        if ((this.f25686c & 32) == 32) {
            c8293f.m35624R(6, this.f25692o.getNumber());
        }
        c8293f.m35640h0(this.f25685b);
    }

    private C6528w(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25693p = (byte) -1;
        this.f25694q = -1;
        this.f25685b = bVar.m35701j();
    }

    private C6528w(boolean z10) {
        this.f25693p = (byte) -1;
        this.f25694q = -1;
        this.f25685b = AbstractC8291d.f31375a;
    }

    private C6528w(C8292e c8292e, C8294g c8294g) {
        this.f25693p = (byte) -1;
        this.f25694q = -1;
        m28728N();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 8) {
                            this.f25686c |= 1;
                            this.f25687d = c8292e.m35573r();
                        } else if (iM35554J == 16) {
                            this.f25686c |= 2;
                            this.f25688e = c8292e.m35573r();
                        } else if (iM35554J == 24) {
                            int iM35568m = c8292e.m35568m();
                            c cVarM28768a = c.m28768a(iM35568m);
                            if (cVarM28768a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m);
                            } else {
                                this.f25686c |= 4;
                                this.f25689f = cVarM28768a;
                            }
                        } else if (iM35554J == 32) {
                            this.f25686c |= 8;
                            this.f25690i = c8292e.m35573r();
                        } else if (iM35554J == 40) {
                            this.f25686c |= 16;
                            this.f25691n = c8292e.m35573r();
                        } else if (iM35554J != 48) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            int iM35568m2 = c8292e.m35568m();
                            d dVarM28770a = d.m28770a(iM35568m2);
                            if (dVarM28770a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m2);
                            } else {
                                this.f25686c |= 32;
                                this.f25692o = dVarM28770a;
                            }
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
                    this.f25685b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25685b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.w$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25695b;

        /* JADX INFO: renamed from: c */
        private int f25696c;

        /* JADX INFO: renamed from: d */
        private int f25697d;

        /* JADX INFO: renamed from: f */
        private int f25699f;

        /* JADX INFO: renamed from: i */
        private int f25700i;

        /* JADX INFO: renamed from: e */
        private c f25698e = c.ERROR;

        /* JADX INFO: renamed from: n */
        private d f25701n = d.LANGUAGE_VERSION;

        private b() {
            m28756r();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28755q() {
            return new b();
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6528w build() {
            C6528w c6528wM28758o = m28758o();
            if (c6528wM28758o.mo27667d()) {
                return c6528wM28758o;
            }
            throw AbstractC8288a.a.m35499h(c6528wM28758o);
        }

        /* JADX INFO: renamed from: o */
        public C6528w m28758o() {
            C6528w c6528w = new C6528w(this);
            int i10 = this.f25695b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6528w.f25687d = this.f25696c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6528w.f25688e = this.f25697d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6528w.f25689f = this.f25698e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6528w.f25690i = this.f25699f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c6528w.f25691n = this.f25700i;
            if ((i10 & 32) == 32) {
                i11 |= 32;
            }
            c6528w.f25692o = this.f25701n;
            c6528w.f25686c = i11;
            return c6528w;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28755q().mo27694k(m28758o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6528w c6528w) {
            if (c6528w == C6528w.m28727A()) {
                return this;
            }
            if (c6528w.m28748K()) {
                m28765x(c6528w.m28742E());
            }
            if (c6528w.m28749L()) {
                m28766y(c6528w.m28743F());
            }
            if (c6528w.m28746I()) {
                m28763v(c6528w.m28740C());
            }
            if (c6528w.m28745H()) {
                m28762u(c6528w.m28739B());
            }
            if (c6528w.m28747J()) {
                m28764w(c6528w.m28741D());
            }
            if (c6528w.m28750M()) {
                m28767z(c6528w.m28744G());
            }
            m35702l(m35701j().m35519b(c6528w.f25685b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6528w c6528w = null;
            try {
                try {
                    C6528w c6528w2 = (C6528w) C6528w.f25684s.mo27673c(c8292e, c8294g);
                    if (c6528w2 != null) {
                        mo27694k(c6528w2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6528w c6528w3 = (C6528w) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6528w = c6528w3;
                        if (c6528w != null) {
                            mo27694k(c6528w);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6528w != null) {
                    mo27694k(c6528w);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: u */
        public b m28762u(int i10) {
            this.f25695b |= 8;
            this.f25699f = i10;
            return this;
        }

        /* JADX INFO: renamed from: v */
        public b m28763v(c cVar) {
            cVar.getClass();
            this.f25695b |= 4;
            this.f25698e = cVar;
            return this;
        }

        /* JADX INFO: renamed from: w */
        public b m28764w(int i10) {
            this.f25695b |= 16;
            this.f25700i = i10;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m28765x(int i10) {
            this.f25695b |= 1;
            this.f25696c = i10;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m28766y(int i10) {
            this.f25695b |= 2;
            this.f25697d = i10;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m28767z(d dVar) {
            dVar.getClass();
            this.f25695b |= 32;
            this.f25701n = dVar;
            return this;
        }

        /* JADX INFO: renamed from: r */
        private void m28756r() {
        }
    }
}
