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

/* JADX INFO: renamed from: f9.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6525t extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: t */
    private static final C6525t f25627t;

    /* JADX INFO: renamed from: u */
    public static InterfaceC8305r f25628u = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25629c;

    /* JADX INFO: renamed from: d */
    private int f25630d;

    /* JADX INFO: renamed from: e */
    private int f25631e;

    /* JADX INFO: renamed from: f */
    private int f25632f;

    /* JADX INFO: renamed from: i */
    private boolean f25633i;

    /* JADX INFO: renamed from: n */
    private c f25634n;

    /* JADX INFO: renamed from: o */
    private List f25635o;

    /* JADX INFO: renamed from: p */
    private List f25636p;

    /* JADX INFO: renamed from: q */
    private int f25637q;

    /* JADX INFO: renamed from: r */
    private byte f25638r;

    /* JADX INFO: renamed from: s */
    private int f25639s;

    /* JADX INFO: renamed from: f9.t$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6525t mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6525t(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.t$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c implements AbstractC8297j.a {
        IN(0, 0),
        OUT(1, 1),
        INV(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25650e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25652a;

        /* JADX INFO: renamed from: f9.t$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo27766a(int i10) {
                return c.m28656a(i10);
            }
        }

        c(int i10, int i11) {
            this.f25652a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static c m28656a(int i10) {
            if (i10 == 0) {
                return IN;
            }
            if (i10 == 1) {
                return OUT;
            }
            if (i10 != 2) {
                return null;
            }
            return INV;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25652a;
        }
    }

    static {
        C6525t c6525t = new C6525t(true);
        f25627t = c6525t;
        c6525t.m28623Z();
    }

    /* JADX INFO: renamed from: L */
    public static C6525t m28622L() {
        return f25627t;
    }

    /* JADX INFO: renamed from: Z */
    private void m28623Z() {
        this.f25631e = 0;
        this.f25632f = 0;
        this.f25633i = false;
        this.f25634n = c.INV;
        List list = Collections.EMPTY_LIST;
        this.f25635o = list;
        this.f25636p = list;
    }

    /* JADX INFO: renamed from: a0 */
    public static b m28624a0() {
        return b.m28643u();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m28625b0(C6525t c6525t) {
        return m28624a0().mo27694k(c6525t);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C6525t mo27854a() {
        return f25627t;
    }

    /* JADX INFO: renamed from: N */
    public int m28627N() {
        return this.f25631e;
    }

    /* JADX INFO: renamed from: O */
    public int m28628O() {
        return this.f25632f;
    }

    /* JADX INFO: renamed from: P */
    public boolean m28629P() {
        return this.f25633i;
    }

    /* JADX INFO: renamed from: Q */
    public C6523r m28630Q(int i10) {
        return (C6523r) this.f25635o.get(i10);
    }

    /* JADX INFO: renamed from: R */
    public int m28631R() {
        return this.f25635o.size();
    }

    /* JADX INFO: renamed from: S */
    public List m28632S() {
        return this.f25636p;
    }

    /* JADX INFO: renamed from: T */
    public List m28633T() {
        return this.f25635o;
    }

    /* JADX INFO: renamed from: U */
    public c m28634U() {
        return this.f25634n;
    }

    /* JADX INFO: renamed from: V */
    public boolean m28635V() {
        return (this.f25630d & 1) == 1;
    }

    /* JADX INFO: renamed from: W */
    public boolean m28636W() {
        return (this.f25630d & 2) == 2;
    }

    /* JADX INFO: renamed from: X */
    public boolean m28637X() {
        return (this.f25630d & 4) == 4;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m28638Y() {
        return (this.f25630d & 8) == 8;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25639s;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25630d & 1) == 1 ? C8293f.m35604o(1, this.f25631e) : 0;
        if ((this.f25630d & 2) == 2) {
            iM35604o += C8293f.m35604o(2, this.f25632f);
        }
        if ((this.f25630d & 4) == 4) {
            iM35604o += C8293f.m35590a(3, this.f25633i);
        }
        if ((this.f25630d & 8) == 8) {
            iM35604o += C8293f.m35597h(4, this.f25634n.getNumber());
        }
        for (int i11 = 0; i11 < this.f25635o.size(); i11++) {
            iM35604o += C8293f.m35607r(5, (InterfaceC8303p) this.f25635o.get(i11));
        }
        int iM35605p = 0;
        for (int i12 = 0; i12 < this.f25636p.size(); i12++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25636p.get(i12)).intValue());
        }
        int iM35605p2 = iM35604o + iM35605p;
        if (!m28632S().isEmpty()) {
            iM35605p2 = iM35605p2 + 1 + C8293f.m35605p(iM35605p);
        }
        this.f25637q = iM35605p;
        int iM35710u = iM35605p2 + m35710u() + this.f25629c.size();
        this.f25639s = iM35710u;
        return iM35710u;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28624a0();
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25638r;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m28635V()) {
            this.f25638r = (byte) 0;
            return false;
        }
        if (!m28636W()) {
            this.f25638r = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28631R(); i10++) {
            if (!m28630Q(i10).mo27667d()) {
                this.f25638r = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25638r = (byte) 1;
            return true;
        }
        this.f25638r = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28625b0(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25630d & 1) == 1) {
            c8293f.m35632Z(1, this.f25631e);
        }
        if ((this.f25630d & 2) == 2) {
            c8293f.m35632Z(2, this.f25632f);
        }
        if ((this.f25630d & 4) == 4) {
            c8293f.m35617K(3, this.f25633i);
        }
        if ((this.f25630d & 8) == 8) {
            c8293f.m35624R(4, this.f25634n.getNumber());
        }
        for (int i10 = 0; i10 < this.f25635o.size(); i10++) {
            c8293f.m35635c0(5, (InterfaceC8303p) this.f25635o.get(i10));
        }
        if (m28632S().size() > 0) {
            c8293f.m35646n0(50);
            c8293f.m35646n0(this.f25637q);
        }
        for (int i11 = 0; i11 < this.f25636p.size(); i11++) {
            c8293f.m35633a0(((Integer) this.f25636p.get(i11)).intValue());
        }
        aVarM35715z.m35716a(1000, c8293f);
        c8293f.m35640h0(this.f25629c);
    }

    private C6525t(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25637q = -1;
        this.f25638r = (byte) -1;
        this.f25639s = -1;
        this.f25629c = cVar.m35701j();
    }

    private C6525t(boolean z10) {
        this.f25637q = -1;
        this.f25638r = (byte) -1;
        this.f25639s = -1;
        this.f25629c = AbstractC8291d.f31375a;
    }

    private C6525t(C8292e c8292e, C8294g c8294g) {
        this.f25637q = -1;
        this.f25638r = (byte) -1;
        this.f25639s = -1;
        m28623Z();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 8) {
                            this.f25630d |= 1;
                            this.f25631e = c8292e.m35573r();
                        } else if (iM35554J == 16) {
                            this.f25630d |= 2;
                            this.f25632f = c8292e.m35573r();
                        } else if (iM35554J == 24) {
                            this.f25630d |= 4;
                            this.f25633i = c8292e.m35565j();
                        } else if (iM35554J == 32) {
                            int iM35568m = c8292e.m35568m();
                            c cVarM28656a = c.m28656a(iM35568m);
                            if (cVarM28656a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m);
                            } else {
                                this.f25630d |= 8;
                                this.f25634n = cVarM28656a;
                            }
                        } else if (iM35554J == 42) {
                            if ((i10 & 16) != 16) {
                                this.f25635o = new ArrayList();
                                i10 |= 16;
                            }
                            this.f25635o.add(c8292e.m35575t(C6523r.f25546B, c8294g));
                        } else if (iM35554J == 48) {
                            if ((i10 & 32) != 32) {
                                this.f25636p = new ArrayList();
                                i10 |= 32;
                            }
                            this.f25636p.add(Integer.valueOf(c8292e.m35573r()));
                        } else if (iM35554J != 50) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            int iM35564i = c8292e.m35564i(c8292e.m35580z());
                            if ((i10 & 32) != 32 && c8292e.m35561e() > 0) {
                                this.f25636p = new ArrayList();
                                i10 |= 32;
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25636p.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i);
                        }
                    }
                    z10 = true;
                } catch (C8298k e10) {
                    throw e10.m35737i(this);
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                if ((i10 & 16) == 16) {
                    this.f25635o = Collections.unmodifiableList(this.f25635o);
                }
                if ((i10 & 32) == 32) {
                    this.f25636p = Collections.unmodifiableList(this.f25636p);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25629c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if ((i10 & 16) == 16) {
            this.f25635o = Collections.unmodifiableList(this.f25635o);
        }
        if ((i10 & 32) == 32) {
            this.f25636p = Collections.unmodifiableList(this.f25636p);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25629c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.t$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25640d;

        /* JADX INFO: renamed from: e */
        private int f25641e;

        /* JADX INFO: renamed from: f */
        private int f25642f;

        /* JADX INFO: renamed from: i */
        private boolean f25643i;

        /* JADX INFO: renamed from: n */
        private c f25644n = c.INV;

        /* JADX INFO: renamed from: o */
        private List f25645o;

        /* JADX INFO: renamed from: p */
        private List f25646p;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25645o = list;
            this.f25646p = list;
            m28646x();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28643u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28644v() {
            if ((this.f25640d & 32) != 32) {
                this.f25646p = new ArrayList(this.f25646p);
                this.f25640d |= 32;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m28645w() {
            if ((this.f25640d & 16) != 16) {
                this.f25645o = new ArrayList(this.f25645o);
                this.f25640d |= 16;
            }
        }

        /* JADX INFO: renamed from: A */
        public b m28647A(int i10) {
            this.f25640d |= 1;
            this.f25641e = i10;
            return this;
        }

        /* JADX INFO: renamed from: B */
        public b m28648B(int i10) {
            this.f25640d |= 2;
            this.f25642f = i10;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m28649C(boolean z10) {
            this.f25640d |= 4;
            this.f25643i = z10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public b m28650D(c cVar) {
            cVar.getClass();
            this.f25640d |= 8;
            this.f25644n = cVar;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6525t build() {
            C6525t c6525tM28652s = m28652s();
            if (c6525tM28652s.mo27667d()) {
                return c6525tM28652s;
            }
            throw AbstractC8288a.a.m35499h(c6525tM28652s);
        }

        /* JADX INFO: renamed from: s */
        public C6525t m28652s() {
            C6525t c6525t = new C6525t(this);
            int i10 = this.f25640d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6525t.f25631e = this.f25641e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6525t.f25632f = this.f25642f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6525t.f25633i = this.f25643i;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6525t.f25634n = this.f25644n;
            if ((this.f25640d & 16) == 16) {
                this.f25645o = Collections.unmodifiableList(this.f25645o);
                this.f25640d &= -17;
            }
            c6525t.f25635o = this.f25645o;
            if ((this.f25640d & 32) == 32) {
                this.f25646p = Collections.unmodifiableList(this.f25646p);
                this.f25640d &= -33;
            }
            c6525t.f25636p = this.f25646p;
            c6525t.f25630d = i11;
            return c6525t;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28643u().mo27694k(m28652s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6525t c6525t) {
            if (c6525t == C6525t.m28622L()) {
                return this;
            }
            if (c6525t.m28635V()) {
                m28647A(c6525t.m28627N());
            }
            if (c6525t.m28636W()) {
                m28648B(c6525t.m28628O());
            }
            if (c6525t.m28637X()) {
                m28649C(c6525t.m28629P());
            }
            if (c6525t.m28638Y()) {
                m28650D(c6525t.m28634U());
            }
            if (!c6525t.f25635o.isEmpty()) {
                if (this.f25645o.isEmpty()) {
                    this.f25645o = c6525t.f25635o;
                    this.f25640d &= -17;
                } else {
                    m28645w();
                    this.f25645o.addAll(c6525t.f25635o);
                }
            }
            if (!c6525t.f25636p.isEmpty()) {
                if (this.f25646p.isEmpty()) {
                    this.f25646p = c6525t.f25636p;
                    this.f25640d &= -33;
                } else {
                    m28644v();
                    this.f25646p.addAll(c6525t.f25636p);
                }
            }
            m35706p(c6525t);
            m35702l(m35701j().m35519b(c6525t.f25629c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6525t c6525t = null;
            try {
                try {
                    C6525t c6525t2 = (C6525t) C6525t.f25628u.mo27673c(c8292e, c8294g);
                    if (c6525t2 != null) {
                        mo27694k(c6525t2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6525t c6525t3 = (C6525t) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6525t = c6525t3;
                        if (c6525t != null) {
                            mo27694k(c6525t);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6525t != null) {
                    mo27694k(c6525t);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m28646x() {
        }
    }
}
