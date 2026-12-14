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

/* JADX INFO: renamed from: f9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6518m extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: r */
    private static final C6518m f25440r;

    /* JADX INFO: renamed from: s */
    public static InterfaceC8305r f25441s = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25442c;

    /* JADX INFO: renamed from: d */
    private int f25443d;

    /* JADX INFO: renamed from: e */
    private List f25444e;

    /* JADX INFO: renamed from: f */
    private List f25445f;

    /* JADX INFO: renamed from: i */
    private List f25446i;

    /* JADX INFO: renamed from: n */
    private C6526u f25447n;

    /* JADX INFO: renamed from: o */
    private C6529x f25448o;

    /* JADX INFO: renamed from: p */
    private byte f25449p;

    /* JADX INFO: renamed from: q */
    private int f25450q;

    /* JADX INFO: renamed from: f9.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6518m mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6518m(c8292e, c8294g);
        }
    }

    static {
        C6518m c6518m = new C6518m(true);
        f25440r = c6518m;
        c6518m.m28214a0();
    }

    /* JADX INFO: renamed from: L */
    public static C6518m m28213L() {
        return f25440r;
    }

    /* JADX INFO: renamed from: a0 */
    private void m28214a0() {
        List list = Collections.EMPTY_LIST;
        this.f25444e = list;
        this.f25445f = list;
        this.f25446i = list;
        this.f25447n = C6526u.m28666x();
        this.f25448o = C6529x.m28776v();
    }

    /* JADX INFO: renamed from: b0 */
    public static b m28215b0() {
        return b.m28236u();
    }

    /* JADX INFO: renamed from: c0 */
    public static b m28216c0(C6518m c6518m) {
        return m28215b0().mo27694k(c6518m);
    }

    /* JADX INFO: renamed from: e0 */
    public static C6518m m28217e0(InputStream inputStream, C8294g c8294g) {
        return (C6518m) f25441s.mo35502a(inputStream, c8294g);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public C6518m mo27854a() {
        return f25440r;
    }

    /* JADX INFO: renamed from: N */
    public C6515j m28219N(int i10) {
        return (C6515j) this.f25444e.get(i10);
    }

    /* JADX INFO: renamed from: O */
    public int m28220O() {
        return this.f25444e.size();
    }

    /* JADX INFO: renamed from: P */
    public List m28221P() {
        return this.f25444e;
    }

    /* JADX INFO: renamed from: Q */
    public C6520o m28222Q(int i10) {
        return (C6520o) this.f25445f.get(i10);
    }

    /* JADX INFO: renamed from: R */
    public int m28223R() {
        return this.f25445f.size();
    }

    /* JADX INFO: renamed from: S */
    public List m28224S() {
        return this.f25445f;
    }

    /* JADX INFO: renamed from: T */
    public C6524s m28225T(int i10) {
        return (C6524s) this.f25446i.get(i10);
    }

    /* JADX INFO: renamed from: U */
    public int m28226U() {
        return this.f25446i.size();
    }

    /* JADX INFO: renamed from: V */
    public List m28227V() {
        return this.f25446i;
    }

    /* JADX INFO: renamed from: W */
    public C6526u m28228W() {
        return this.f25447n;
    }

    /* JADX INFO: renamed from: X */
    public C6529x m28229X() {
        return this.f25448o;
    }

    /* JADX INFO: renamed from: Y */
    public boolean m28230Y() {
        return (this.f25443d & 1) == 1;
    }

    /* JADX INFO: renamed from: Z */
    public boolean m28231Z() {
        return (this.f25443d & 2) == 2;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25450q;
        if (i10 != -1) {
            return i10;
        }
        int iM35607r = 0;
        for (int i11 = 0; i11 < this.f25444e.size(); i11++) {
            iM35607r += C8293f.m35607r(3, (InterfaceC8303p) this.f25444e.get(i11));
        }
        for (int i12 = 0; i12 < this.f25445f.size(); i12++) {
            iM35607r += C8293f.m35607r(4, (InterfaceC8303p) this.f25445f.get(i12));
        }
        for (int i13 = 0; i13 < this.f25446i.size(); i13++) {
            iM35607r += C8293f.m35607r(5, (InterfaceC8303p) this.f25446i.get(i13));
        }
        if ((this.f25443d & 1) == 1) {
            iM35607r += C8293f.m35607r(30, this.f25447n);
        }
        if ((this.f25443d & 2) == 2) {
            iM35607r += C8293f.m35607r(32, this.f25448o);
        }
        int iM35710u = iM35607r + m35710u() + this.f25442c.size();
        this.f25450q = iM35710u;
        return iM35710u;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25449p;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m28220O(); i10++) {
            if (!m28219N(i10).mo27667d()) {
                this.f25449p = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m28223R(); i11++) {
            if (!m28222Q(i11).mo27667d()) {
                this.f25449p = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m28226U(); i12++) {
            if (!m28225T(i12).mo27667d()) {
                this.f25449p = (byte) 0;
                return false;
            }
        }
        if (m28230Y() && !m28228W().mo27667d()) {
            this.f25449p = (byte) 0;
            return false;
        }
        if (m35709t()) {
            this.f25449p = (byte) 1;
            return true;
        }
        this.f25449p = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: d0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28215b0();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        for (int i10 = 0; i10 < this.f25444e.size(); i10++) {
            c8293f.m35635c0(3, (InterfaceC8303p) this.f25444e.get(i10));
        }
        for (int i11 = 0; i11 < this.f25445f.size(); i11++) {
            c8293f.m35635c0(4, (InterfaceC8303p) this.f25445f.get(i11));
        }
        for (int i12 = 0; i12 < this.f25446i.size(); i12++) {
            c8293f.m35635c0(5, (InterfaceC8303p) this.f25446i.get(i12));
        }
        if ((this.f25443d & 1) == 1) {
            c8293f.m35635c0(30, this.f25447n);
        }
        if ((this.f25443d & 2) == 2) {
            c8293f.m35635c0(32, this.f25448o);
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25442c);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28216c0(this);
    }

    private C6518m(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25449p = (byte) -1;
        this.f25450q = -1;
        this.f25442c = cVar.m35701j();
    }

    private C6518m(boolean z10) {
        this.f25449p = (byte) -1;
        this.f25450q = -1;
        this.f25442c = AbstractC8291d.f31375a;
    }

    private C6518m(C8292e c8292e, C8294g c8294g) {
        this.f25449p = (byte) -1;
        this.f25450q = -1;
        m28214a0();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    if (iM35554J != 0) {
                        if (iM35554J == 26) {
                            int i11 = (i10 == true ? 1 : 0) & 1;
                            i10 = i10;
                            if (i11 != 1) {
                                this.f25444e = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 1;
                            }
                            this.f25444e.add(c8292e.m35575t(C6515j.f25389D, c8294g));
                        } else if (iM35554J == 34) {
                            int i12 = (i10 == true ? 1 : 0) & 2;
                            i10 = i10;
                            if (i12 != 2) {
                                this.f25445f = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 2;
                            }
                            this.f25445f.add(c8292e.m35575t(C6520o.f25473D, c8294g));
                        } else if (iM35554J != 42) {
                            if (iM35554J == 242) {
                                C6526u.b bVarM28671H = (this.f25443d & 1) == 1 ? this.f25447n.mo27668e() : null;
                                C6526u c6526u = (C6526u) c8292e.m35575t(C6526u.f25654o, c8294g);
                                this.f25447n = c6526u;
                                if (bVarM28671H != null) {
                                    bVarM28671H.mo27694k(c6526u);
                                    this.f25447n = bVarM28671H.m28680o();
                                }
                                this.f25443d |= 1;
                            } else if (iM35554J != 258) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                C6529x.b bVarM28780C = (this.f25443d & 2) == 2 ? this.f25448o.mo27668e() : null;
                                C6529x c6529x = (C6529x) c8292e.m35575t(C6529x.f25715i, c8294g);
                                this.f25448o = c6529x;
                                if (bVarM28780C != null) {
                                    bVarM28780C.mo27694k(c6529x);
                                    this.f25448o = bVarM28780C.m28789o();
                                }
                                this.f25443d |= 2;
                            }
                        } else {
                            int i13 = (i10 == true ? 1 : 0) & 4;
                            i10 = i10;
                            if (i13 != 4) {
                                this.f25446i = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4;
                            }
                            this.f25446i.add(c8292e.m35575t(C6524s.f25601x, c8294g));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if (((i10 == true ? 1 : 0) & 1) == 1) {
                        this.f25444e = Collections.unmodifiableList(this.f25444e);
                    }
                    if (((i10 == true ? 1 : 0) & 2) == 2) {
                        this.f25445f = Collections.unmodifiableList(this.f25445f);
                    }
                    if (((i10 == true ? 1 : 0) & 4) == 4) {
                        this.f25446i = Collections.unmodifiableList(this.f25446i);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25442c = bVarM35518q.m35535i();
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
        if (((i10 == true ? 1 : 0) & 1) == 1) {
            this.f25444e = Collections.unmodifiableList(this.f25444e);
        }
        if (((i10 == true ? 1 : 0) & 2) == 2) {
            this.f25445f = Collections.unmodifiableList(this.f25445f);
        }
        if (((i10 == true ? 1 : 0) & 4) == 4) {
            this.f25446i = Collections.unmodifiableList(this.f25446i);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25442c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25451d;

        /* JADX INFO: renamed from: e */
        private List f25452e;

        /* JADX INFO: renamed from: f */
        private List f25453f;

        /* JADX INFO: renamed from: i */
        private List f25454i;

        /* JADX INFO: renamed from: n */
        private C6526u f25455n;

        /* JADX INFO: renamed from: o */
        private C6529x f25456o;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25452e = list;
            this.f25453f = list;
            this.f25454i = list;
            this.f25455n = C6526u.m28666x();
            this.f25456o = C6529x.m28776v();
            m28240y();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28236u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28237v() {
            if ((this.f25451d & 1) != 1) {
                this.f25452e = new ArrayList(this.f25452e);
                this.f25451d |= 1;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m28238w() {
            if ((this.f25451d & 2) != 2) {
                this.f25453f = new ArrayList(this.f25453f);
                this.f25451d |= 2;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m28239x() {
            if ((this.f25451d & 4) != 4) {
                this.f25454i = new ArrayList(this.f25454i);
                this.f25451d |= 4;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6518m c6518m = null;
            try {
                try {
                    C6518m c6518m2 = (C6518m) C6518m.f25441s.mo27673c(c8292e, c8294g);
                    if (c6518m2 != null) {
                        mo27694k(c6518m2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6518m c6518m3 = (C6518m) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6518m = c6518m3;
                        if (c6518m != null) {
                            mo27694k(c6518m);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6518m != null) {
                    mo27694k(c6518m);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: B */
        public b m28242B(C6526u c6526u) {
            if ((this.f25451d & 8) != 8 || this.f25455n == C6526u.m28666x()) {
                this.f25455n = c6526u;
            } else {
                this.f25455n = C6526u.m28660F(this.f25455n).mo27694k(c6526u).m28680o();
            }
            this.f25451d |= 8;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public b m28243C(C6529x c6529x) {
            if ((this.f25451d & 16) != 16 || this.f25456o == C6529x.m28776v()) {
                this.f25456o = c6529x;
            } else {
                this.f25456o = C6529x.m28772A(this.f25456o).mo27694k(c6529x).m28789o();
            }
            this.f25451d |= 16;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6518m build() {
            C6518m c6518mM28245s = m28245s();
            if (c6518mM28245s.mo27667d()) {
                return c6518mM28245s;
            }
            throw AbstractC8288a.a.m35499h(c6518mM28245s);
        }

        /* JADX INFO: renamed from: s */
        public C6518m m28245s() {
            C6518m c6518m = new C6518m(this);
            int i10 = this.f25451d;
            if ((i10 & 1) == 1) {
                this.f25452e = Collections.unmodifiableList(this.f25452e);
                this.f25451d &= -2;
            }
            c6518m.f25444e = this.f25452e;
            if ((this.f25451d & 2) == 2) {
                this.f25453f = Collections.unmodifiableList(this.f25453f);
                this.f25451d &= -3;
            }
            c6518m.f25445f = this.f25453f;
            if ((this.f25451d & 4) == 4) {
                this.f25454i = Collections.unmodifiableList(this.f25454i);
                this.f25451d &= -5;
            }
            c6518m.f25446i = this.f25454i;
            int i11 = (i10 & 8) != 8 ? 0 : 1;
            c6518m.f25447n = this.f25455n;
            if ((i10 & 16) == 16) {
                i11 |= 2;
            }
            c6518m.f25448o = this.f25456o;
            c6518m.f25443d = i11;
            return c6518m;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28236u().mo27694k(m28245s());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6518m c6518m) {
            if (c6518m == C6518m.m28213L()) {
                return this;
            }
            if (!c6518m.f25444e.isEmpty()) {
                if (this.f25452e.isEmpty()) {
                    this.f25452e = c6518m.f25444e;
                    this.f25451d &= -2;
                } else {
                    m28237v();
                    this.f25452e.addAll(c6518m.f25444e);
                }
            }
            if (!c6518m.f25445f.isEmpty()) {
                if (this.f25453f.isEmpty()) {
                    this.f25453f = c6518m.f25445f;
                    this.f25451d &= -3;
                } else {
                    m28238w();
                    this.f25453f.addAll(c6518m.f25445f);
                }
            }
            if (!c6518m.f25446i.isEmpty()) {
                if (this.f25454i.isEmpty()) {
                    this.f25454i = c6518m.f25446i;
                    this.f25451d &= -5;
                } else {
                    m28239x();
                    this.f25454i.addAll(c6518m.f25446i);
                }
            }
            if (c6518m.m28230Y()) {
                m28242B(c6518m.m28228W());
            }
            if (c6518m.m28231Z()) {
                m28243C(c6518m.m28229X());
            }
            m35706p(c6518m);
            m35702l(m35701j().m35519b(c6518m.f25442c));
            return this;
        }

        /* JADX INFO: renamed from: y */
        private void m28240y() {
        }
    }
}
