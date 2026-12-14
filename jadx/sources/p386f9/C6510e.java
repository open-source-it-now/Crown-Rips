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

/* JADX INFO: renamed from: f9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6510e extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: q */
    private static final C6510e f25302q;

    /* JADX INFO: renamed from: r */
    public static InterfaceC8305r f25303r = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25304c;

    /* JADX INFO: renamed from: d */
    private int f25305d;

    /* JADX INFO: renamed from: e */
    private int f25306e;

    /* JADX INFO: renamed from: f */
    private List f25307f;

    /* JADX INFO: renamed from: i */
    private List f25308i;

    /* JADX INFO: renamed from: n */
    private List f25309n;

    /* JADX INFO: renamed from: o */
    private byte f25310o;

    /* JADX INFO: renamed from: p */
    private int f25311p;

    /* JADX INFO: renamed from: f9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6510e mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6510e(c8292e, c8294g);
        }
    }

    static {
        C6510e c6510e = new C6510e(true);
        f25302q = c6510e;
        c6510e.m27956U();
    }

    /* JADX INFO: renamed from: M */
    public static C6510e m27955M() {
        return f25302q;
    }

    /* JADX INFO: renamed from: U */
    private void m27956U() {
        this.f25306e = 6;
        List list = Collections.EMPTY_LIST;
        this.f25307f = list;
        this.f25308i = list;
        this.f25309n = list;
    }

    /* JADX INFO: renamed from: V */
    public static b m27957V() {
        return b.m27972u();
    }

    /* JADX INFO: renamed from: W */
    public static b m27958W(C6510e c6510e) {
        return m27957V().mo27694k(c6510e);
    }

    /* JADX INFO: renamed from: K */
    public C6509d m27959K(int i10) {
        return (C6509d) this.f25309n.get(i10);
    }

    /* JADX INFO: renamed from: L */
    public int m27960L() {
        return this.f25309n.size();
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public C6510e mo27854a() {
        return f25302q;
    }

    /* JADX INFO: renamed from: O */
    public int m27962O() {
        return this.f25306e;
    }

    /* JADX INFO: renamed from: P */
    public C6527v m27963P(int i10) {
        return (C6527v) this.f25307f.get(i10);
    }

    /* JADX INFO: renamed from: Q */
    public int m27964Q() {
        return this.f25307f.size();
    }

    /* JADX INFO: renamed from: R */
    public List m27965R() {
        return this.f25307f;
    }

    /* JADX INFO: renamed from: S */
    public List m27966S() {
        return this.f25308i;
    }

    /* JADX INFO: renamed from: T */
    public boolean m27967T() {
        return (this.f25305d & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m27957V();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m27958W(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25311p;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25305d & 1) == 1 ? C8293f.m35604o(1, this.f25306e) : 0;
        for (int i11 = 0; i11 < this.f25307f.size(); i11++) {
            iM35604o += C8293f.m35607r(2, (InterfaceC8303p) this.f25307f.get(i11));
        }
        int iM35605p = 0;
        for (int i12 = 0; i12 < this.f25308i.size(); i12++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25308i.get(i12)).intValue());
        }
        int size = iM35604o + iM35605p + (m27966S().size() * 2);
        for (int i13 = 0; i13 < this.f25309n.size(); i13++) {
            size += C8293f.m35607r(32, (InterfaceC8303p) this.f25309n.get(i13));
        }
        int iM35710u = size + m35710u() + this.f25304c.size();
        this.f25311p = iM35710u;
        return iM35710u;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25310o;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m27964Q(); i10++) {
            if (!m27963P(i10).mo27667d()) {
                this.f25310o = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m27960L(); i11++) {
            if (!m27959K(i11).mo27667d()) {
                this.f25310o = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25310o = (byte) 1;
            return true;
        }
        this.f25310o = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25305d & 1) == 1) {
            c8293f.m35632Z(1, this.f25306e);
        }
        for (int i10 = 0; i10 < this.f25307f.size(); i10++) {
            c8293f.m35635c0(2, (InterfaceC8303p) this.f25307f.get(i10));
        }
        for (int i11 = 0; i11 < this.f25308i.size(); i11++) {
            c8293f.m35632Z(31, ((Integer) this.f25308i.get(i11)).intValue());
        }
        for (int i12 = 0; i12 < this.f25309n.size(); i12++) {
            c8293f.m35635c0(32, (InterfaceC8303p) this.f25309n.get(i12));
        }
        aVarM35715z.m35716a(19000, c8293f);
        c8293f.m35640h0(this.f25304c);
    }

    private C6510e(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25310o = (byte) -1;
        this.f25311p = -1;
        this.f25304c = cVar.m35701j();
    }

    private C6510e(boolean z10) {
        this.f25310o = (byte) -1;
        this.f25311p = -1;
        this.f25304c = AbstractC8291d.f31375a;
    }

    private C6510e(C8292e c8292e, C8294g c8294g) {
        this.f25310o = (byte) -1;
        this.f25311p = -1;
        m27956U();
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
                            this.f25305d |= 1;
                            this.f25306e = c8292e.m35573r();
                        } else if (iM35554J == 18) {
                            if ((i10 & 2) != 2) {
                                this.f25307f = new ArrayList();
                                i10 |= 2;
                            }
                            this.f25307f.add(c8292e.m35575t(C6527v.f25665t, c8294g));
                        } else if (iM35554J == 248) {
                            if ((i10 & 4) != 4) {
                                this.f25308i = new ArrayList();
                                i10 |= 4;
                            }
                            this.f25308i.add(Integer.valueOf(c8292e.m35573r()));
                        } else if (iM35554J == 250) {
                            int iM35564i = c8292e.m35564i(c8292e.m35580z());
                            if ((i10 & 4) != 4 && c8292e.m35561e() > 0) {
                                this.f25308i = new ArrayList();
                                i10 |= 4;
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25308i.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i);
                        } else if (iM35554J != 258) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            if ((i10 & 8) != 8) {
                                this.f25309n = new ArrayList();
                                i10 |= 8;
                            }
                            this.f25309n.add(c8292e.m35575t(C6509d.f25292o, c8294g));
                        }
                    }
                    z10 = true;
                } catch (C8298k e10) {
                    throw e10.m35737i(this);
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                if ((i10 & 2) == 2) {
                    this.f25307f = Collections.unmodifiableList(this.f25307f);
                }
                if ((i10 & 4) == 4) {
                    this.f25308i = Collections.unmodifiableList(this.f25308i);
                }
                if ((i10 & 8) == 8) {
                    this.f25309n = Collections.unmodifiableList(this.f25309n);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25304c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if ((i10 & 2) == 2) {
            this.f25307f = Collections.unmodifiableList(this.f25307f);
        }
        if ((i10 & 4) == 4) {
            this.f25308i = Collections.unmodifiableList(this.f25308i);
        }
        if ((i10 & 8) == 8) {
            this.f25309n = Collections.unmodifiableList(this.f25309n);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25304c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25312d;

        /* JADX INFO: renamed from: e */
        private int f25313e = 6;

        /* JADX INFO: renamed from: f */
        private List f25314f;

        /* JADX INFO: renamed from: i */
        private List f25315i;

        /* JADX INFO: renamed from: n */
        private List f25316n;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25314f = list;
            this.f25315i = list;
            this.f25316n = list;
            m27976y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m27972u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m27973v() {
            if ((this.f25312d & 8) != 8) {
                this.f25316n = new ArrayList(this.f25316n);
                this.f25312d |= 8;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m27974w() {
            if ((this.f25312d & 2) != 2) {
                this.f25314f = new ArrayList(this.f25314f);
                this.f25312d |= 2;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m27975x() {
            if ((this.f25312d & 4) != 4) {
                this.f25315i = new ArrayList(this.f25315i);
                this.f25312d |= 4;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6510e c6510e = null;
            try {
                try {
                    C6510e c6510e2 = (C6510e) C6510e.f25303r.mo27673c(c8292e, c8294g);
                    if (c6510e2 != null) {
                        mo27694k(c6510e2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6510e c6510e3 = (C6510e) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6510e = c6510e3;
                        if (c6510e != null) {
                            mo27694k(c6510e);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6510e != null) {
                    mo27694k(c6510e);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m27978B(int i10) {
            this.f25312d |= 1;
            this.f25313e = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6510e build() {
            C6510e c6510eM27980s = m27980s();
            if (c6510eM27980s.mo27667d()) {
                return c6510eM27980s;
            }
            throw AbstractC8288a.a.m35499h(c6510eM27980s);
        }

        /* JADX INFO: renamed from: s */
        public C6510e m27980s() {
            C6510e c6510e = new C6510e(this);
            int i10 = (this.f25312d & 1) != 1 ? 0 : 1;
            c6510e.f25306e = this.f25313e;
            if ((this.f25312d & 2) == 2) {
                this.f25314f = Collections.unmodifiableList(this.f25314f);
                this.f25312d &= -3;
            }
            c6510e.f25307f = this.f25314f;
            if ((this.f25312d & 4) == 4) {
                this.f25315i = Collections.unmodifiableList(this.f25315i);
                this.f25312d &= -5;
            }
            c6510e.f25308i = this.f25315i;
            if ((this.f25312d & 8) == 8) {
                this.f25316n = Collections.unmodifiableList(this.f25316n);
                this.f25312d &= -9;
            }
            c6510e.f25309n = this.f25316n;
            c6510e.f25305d = i10;
            return c6510e;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m27972u().mo27694k(m27980s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6510e c6510e) {
            if (c6510e == C6510e.m27955M()) {
                return this;
            }
            if (c6510e.m27967T()) {
                m27978B(c6510e.m27962O());
            }
            if (!c6510e.f25307f.isEmpty()) {
                if (this.f25314f.isEmpty()) {
                    this.f25314f = c6510e.f25307f;
                    this.f25312d &= -3;
                } else {
                    m27974w();
                    this.f25314f.addAll(c6510e.f25307f);
                }
            }
            if (!c6510e.f25308i.isEmpty()) {
                if (this.f25315i.isEmpty()) {
                    this.f25315i = c6510e.f25308i;
                    this.f25312d &= -5;
                } else {
                    m27975x();
                    this.f25315i.addAll(c6510e.f25308i);
                }
            }
            if (!c6510e.f25309n.isEmpty()) {
                if (this.f25316n.isEmpty()) {
                    this.f25316n = c6510e.f25309n;
                    this.f25312d &= -9;
                } else {
                    m27973v();
                    this.f25316n.addAll(c6510e.f25309n);
                }
            }
            m35706p(c6510e);
            m35702l(m35701j().m35519b(c6510e.f25304c));
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m27976y() {
        }
    }
}
