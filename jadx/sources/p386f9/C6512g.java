package p386f9;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p474m9.AbstractC8288a;
import p474m9.AbstractC8289b;
import p474m9.AbstractC8291d;
import p474m9.AbstractC8296i;
import p474m9.AbstractC8297j;
import p474m9.C8292e;
import p474m9.C8293f;
import p474m9.C8294g;
import p474m9.C8298k;
import p474m9.InterfaceC8303p;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;

/* JADX INFO: renamed from: f9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6512g extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: p */
    private static final C6512g f25325p;

    /* JADX INFO: renamed from: q */
    public static InterfaceC8305r f25326q = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25327b;

    /* JADX INFO: renamed from: c */
    private int f25328c;

    /* JADX INFO: renamed from: d */
    private c f25329d;

    /* JADX INFO: renamed from: e */
    private List f25330e;

    /* JADX INFO: renamed from: f */
    private C6514i f25331f;

    /* JADX INFO: renamed from: i */
    private d f25332i;

    /* JADX INFO: renamed from: n */
    private byte f25333n;

    /* JADX INFO: renamed from: o */
    private int f25334o;

    /* JADX INFO: renamed from: f9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6512g mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6512g(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.g$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c implements AbstractC8297j.a {
        RETURNS_CONSTANT(0, 0),
        CALLS(1, 1),
        RETURNS_NOT_NULL(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25343e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25345a;

        /* JADX INFO: renamed from: f9.g$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo27766a(int i10) {
                return c.m28038a(i10);
            }
        }

        c(int i10, int i11) {
            this.f25345a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static c m28038a(int i10) {
            if (i10 == 0) {
                return RETURNS_CONSTANT;
            }
            if (i10 == 1) {
                return CALLS;
            }
            if (i10 != 2) {
                return null;
            }
            return RETURNS_NOT_NULL;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25345a;
        }
    }

    /* JADX INFO: renamed from: f9.g$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum d implements AbstractC8297j.a {
        AT_MOST_ONCE(0, 0),
        EXACTLY_ONCE(1, 1),
        AT_LEAST_ONCE(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25349e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25351a;

        /* JADX INFO: renamed from: f9.g$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d mo27766a(int i10) {
                return d.m28040a(i10);
            }
        }

        d(int i10, int i11) {
            this.f25351a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static d m28040a(int i10) {
            if (i10 == 0) {
                return AT_MOST_ONCE;
            }
            if (i10 == 1) {
                return EXACTLY_ONCE;
            }
            if (i10 != 2) {
                return null;
            }
            return AT_LEAST_ONCE;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25351a;
        }
    }

    static {
        C6512g c6512g = new C6512g(true);
        f25325p = c6512g;
        c6512g.m28005I();
    }

    /* JADX INFO: renamed from: A */
    public static C6512g m28004A() {
        return f25325p;
    }

    /* JADX INFO: renamed from: I */
    private void m28005I() {
        this.f25329d = c.RETURNS_CONSTANT;
        this.f25330e = Collections.EMPTY_LIST;
        this.f25331f = C6514i.m28067G();
        this.f25332i = d.AT_MOST_ONCE;
    }

    /* JADX INFO: renamed from: J */
    public static b m28006J() {
        return b.m28027q();
    }

    /* JADX INFO: renamed from: K */
    public static b m28007K(C6512g c6512g) {
        return m28006J().mo27694k(c6512g);
    }

    /* JADX INFO: renamed from: B */
    public C6514i m28015B(int i10) {
        return (C6514i) this.f25330e.get(i10);
    }

    /* JADX INFO: renamed from: C */
    public int m28016C() {
        return this.f25330e.size();
    }

    /* JADX INFO: renamed from: D */
    public c m28017D() {
        return this.f25329d;
    }

    /* JADX INFO: renamed from: E */
    public d m28018E() {
        return this.f25332i;
    }

    /* JADX INFO: renamed from: F */
    public boolean m28019F() {
        return (this.f25328c & 2) == 2;
    }

    /* JADX INFO: renamed from: G */
    public boolean m28020G() {
        return (this.f25328c & 1) == 1;
    }

    /* JADX INFO: renamed from: H */
    public boolean m28021H() {
        return (this.f25328c & 4) == 4;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: L, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28006J();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28007K(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25334o;
        if (i10 != -1) {
            return i10;
        }
        int iM35597h = (this.f25328c & 1) == 1 ? C8293f.m35597h(1, this.f25329d.getNumber()) : 0;
        for (int i11 = 0; i11 < this.f25330e.size(); i11++) {
            iM35597h += C8293f.m35607r(2, (InterfaceC8303p) this.f25330e.get(i11));
        }
        if ((this.f25328c & 2) == 2) {
            iM35597h += C8293f.m35607r(3, this.f25331f);
        }
        if ((this.f25328c & 4) == 4) {
            iM35597h += C8293f.m35597h(4, this.f25332i.getNumber());
        }
        int size = iM35597h + this.f25327b.size();
        this.f25334o = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25333n;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m28016C(); i10++) {
            if (!m28015B(i10).mo27667d()) {
                this.f25333n = (byte) 0;
                return false;
            }
        }
        if (!m28019F() || m28024z().mo27667d()) {
            this.f25333n = (byte) 1;
            return true;
        }
        this.f25333n = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        if ((this.f25328c & 1) == 1) {
            c8293f.m35624R(1, this.f25329d.getNumber());
        }
        for (int i10 = 0; i10 < this.f25330e.size(); i10++) {
            c8293f.m35635c0(2, (InterfaceC8303p) this.f25330e.get(i10));
        }
        if ((this.f25328c & 2) == 2) {
            c8293f.m35635c0(3, this.f25331f);
        }
        if ((this.f25328c & 4) == 4) {
            c8293f.m35624R(4, this.f25332i.getNumber());
        }
        c8293f.m35640h0(this.f25327b);
    }

    /* JADX INFO: renamed from: z */
    public C6514i m28024z() {
        return this.f25331f;
    }

    private C6512g(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25333n = (byte) -1;
        this.f25334o = -1;
        this.f25327b = bVar.m35701j();
    }

    private C6512g(boolean z10) {
        this.f25333n = (byte) -1;
        this.f25334o = -1;
        this.f25327b = AbstractC8291d.f31375a;
    }

    private C6512g(C8292e c8292e, C8294g c8294g) {
        this.f25333n = (byte) -1;
        this.f25334o = -1;
        m28005I();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        char c10 = 0;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 8) {
                            int iM35568m = c8292e.m35568m();
                            c cVarM28038a = c.m28038a(iM35568m);
                            if (cVarM28038a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m);
                            } else {
                                this.f25328c |= 1;
                                this.f25329d = cVarM28038a;
                            }
                        } else if (iM35554J == 18) {
                            if ((c10 & 2) != 2) {
                                this.f25330e = new ArrayList();
                                c10 = 2;
                            }
                            this.f25330e.add(c8292e.m35575t(C6514i.f25362t, c8294g));
                        } else if (iM35554J == 26) {
                            C6514i.b bVarMo27668e = (this.f25328c & 2) == 2 ? this.f25331f.mo27668e() : null;
                            C6514i c6514i = (C6514i) c8292e.m35575t(C6514i.f25362t, c8294g);
                            this.f25331f = c6514i;
                            if (bVarMo27668e != null) {
                                bVarMo27668e.mo27694k(c6514i);
                                this.f25331f = bVarMo27668e.m28103o();
                            }
                            this.f25328c |= 2;
                        } else if (iM35554J != 32) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            int iM35568m2 = c8292e.m35568m();
                            d dVarM28040a = d.m28040a(iM35568m2);
                            if (dVarM28040a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m2);
                            } else {
                                this.f25328c |= 4;
                                this.f25332i = dVarM28040a;
                            }
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f25330e = Collections.unmodifiableList(this.f25330e);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25327b = bVarM35518q.m35535i();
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
        if ((c10 & 2) == 2) {
            this.f25330e = Collections.unmodifiableList(this.f25330e);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25327b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25335b;

        /* JADX INFO: renamed from: c */
        private c f25336c = c.RETURNS_CONSTANT;

        /* JADX INFO: renamed from: d */
        private List f25337d = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: e */
        private C6514i f25338e = C6514i.m28067G();

        /* JADX INFO: renamed from: f */
        private d f25339f = d.AT_MOST_ONCE;

        private b() {
            m28029s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28027q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28028r() {
            if ((this.f25335b & 2) != 2) {
                this.f25337d = new ArrayList(this.f25337d);
                this.f25335b |= 2;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6512g build() {
            C6512g c6512gM28031o = m28031o();
            if (c6512gM28031o.mo27667d()) {
                return c6512gM28031o;
            }
            throw AbstractC8288a.a.m35499h(c6512gM28031o);
        }

        /* JADX INFO: renamed from: o */
        public C6512g m28031o() {
            C6512g c6512g = new C6512g(this);
            int i10 = this.f25335b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6512g.f25329d = this.f25336c;
            if ((this.f25335b & 2) == 2) {
                this.f25337d = Collections.unmodifiableList(this.f25337d);
                this.f25335b &= -3;
            }
            c6512g.f25330e = this.f25337d;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c6512g.f25331f = this.f25338e;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c6512g.f25332i = this.f25339f;
            c6512g.f25328c = i11;
            return c6512g;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28027q().mo27694k(m28031o());
        }

        /* JADX INFO: renamed from: t */
        public b m28033t(C6514i c6514i) {
            if ((this.f25335b & 4) != 4 || this.f25338e == C6514i.m28067G()) {
                this.f25338e = c6514i;
            } else {
                this.f25338e = C6514i.m28070U(this.f25338e).mo27694k(c6514i).m28103o();
            }
            this.f25335b |= 4;
            return this;
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6512g c6512g) {
            if (c6512g == C6512g.m28004A()) {
                return this;
            }
            if (c6512g.m28020G()) {
                m28036w(c6512g.m28017D());
            }
            if (!c6512g.f25330e.isEmpty()) {
                if (this.f25337d.isEmpty()) {
                    this.f25337d = c6512g.f25330e;
                    this.f25335b &= -3;
                } else {
                    m28028r();
                    this.f25337d.addAll(c6512g.f25330e);
                }
            }
            if (c6512g.m28019F()) {
                m28033t(c6512g.m28024z());
            }
            if (c6512g.m28021H()) {
                m28037x(c6512g.m28018E());
            }
            m35702l(m35701j().m35519b(c6512g.f25327b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6512g c6512g = null;
            try {
                try {
                    C6512g c6512g2 = (C6512g) C6512g.f25326q.mo27673c(c8292e, c8294g);
                    if (c6512g2 != null) {
                        mo27694k(c6512g2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6512g c6512g3 = (C6512g) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6512g = c6512g3;
                        if (c6512g != null) {
                            mo27694k(c6512g);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6512g != null) {
                    mo27694k(c6512g);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public b m28036w(c cVar) {
            cVar.getClass();
            this.f25335b |= 1;
            this.f25336c = cVar;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m28037x(d dVar) {
            dVar.getClass();
            this.f25335b |= 8;
            this.f25339f = dVar;
            return this;
        }

        /* JADX INFO: renamed from: s */
        private void m28029s() {
        }
    }
}
