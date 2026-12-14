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

/* JADX INFO: renamed from: f9.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6514i extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: s */
    private static final C6514i f25361s;

    /* JADX INFO: renamed from: t */
    public static InterfaceC8305r f25362t = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25363b;

    /* JADX INFO: renamed from: c */
    private int f25364c;

    /* JADX INFO: renamed from: d */
    private int f25365d;

    /* JADX INFO: renamed from: e */
    private int f25366e;

    /* JADX INFO: renamed from: f */
    private c f25367f;

    /* JADX INFO: renamed from: i */
    private C6523r f25368i;

    /* JADX INFO: renamed from: n */
    private int f25369n;

    /* JADX INFO: renamed from: o */
    private List f25370o;

    /* JADX INFO: renamed from: p */
    private List f25371p;

    /* JADX INFO: renamed from: q */
    private byte f25372q;

    /* JADX INFO: renamed from: r */
    private int f25373r;

    /* JADX INFO: renamed from: f9.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6514i mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6514i(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.i$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c implements AbstractC8297j.a {
        TRUE(0, 0),
        FALSE(1, 1),
        NULL(2, 2);


        /* JADX INFO: renamed from: e */
        private static AbstractC8297j.b f25385e = new a();

        /* JADX INFO: renamed from: a */
        private final int f25387a;

        /* JADX INFO: renamed from: f9.i$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo27766a(int i10) {
                return c.m28111a(i10);
            }
        }

        c(int i10, int i11) {
            this.f25387a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static c m28111a(int i10) {
            if (i10 == 0) {
                return TRUE;
            }
            if (i10 == 1) {
                return FALSE;
            }
            if (i10 != 2) {
                return null;
            }
            return NULL;
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25387a;
        }
    }

    static {
        C6514i c6514i = new C6514i(true);
        f25361s = c6514i;
        c6514i.m28068S();
    }

    /* JADX INFO: renamed from: G */
    public static C6514i m28067G() {
        return f25361s;
    }

    /* JADX INFO: renamed from: S */
    private void m28068S() {
        this.f25365d = 0;
        this.f25366e = 0;
        this.f25367f = c.TRUE;
        this.f25368i = C6523r.m28458Y();
        this.f25369n = 0;
        List list = Collections.EMPTY_LIST;
        this.f25370o = list;
        this.f25371p = list;
    }

    /* JADX INFO: renamed from: T */
    public static b m28069T() {
        return b.m28097q();
    }

    /* JADX INFO: renamed from: U */
    public static b m28070U(C6514i c6514i) {
        return m28069T().mo27694k(c6514i);
    }

    /* JADX INFO: renamed from: D */
    public C6514i m28079D(int i10) {
        return (C6514i) this.f25370o.get(i10);
    }

    /* JADX INFO: renamed from: E */
    public int m28080E() {
        return this.f25370o.size();
    }

    /* JADX INFO: renamed from: F */
    public c m28081F() {
        return this.f25367f;
    }

    /* JADX INFO: renamed from: H */
    public int m28082H() {
        return this.f25365d;
    }

    /* JADX INFO: renamed from: I */
    public C6523r m28083I() {
        return this.f25368i;
    }

    /* JADX INFO: renamed from: J */
    public int m28084J() {
        return this.f25369n;
    }

    /* JADX INFO: renamed from: K */
    public C6514i m28085K(int i10) {
        return (C6514i) this.f25371p.get(i10);
    }

    /* JADX INFO: renamed from: L */
    public int m28086L() {
        return this.f25371p.size();
    }

    /* JADX INFO: renamed from: M */
    public int m28087M() {
        return this.f25366e;
    }

    /* JADX INFO: renamed from: N */
    public boolean m28088N() {
        return (this.f25364c & 4) == 4;
    }

    /* JADX INFO: renamed from: O */
    public boolean m28089O() {
        return (this.f25364c & 1) == 1;
    }

    /* JADX INFO: renamed from: P */
    public boolean m28090P() {
        return (this.f25364c & 8) == 8;
    }

    /* JADX INFO: renamed from: Q */
    public boolean m28091Q() {
        return (this.f25364c & 16) == 16;
    }

    /* JADX INFO: renamed from: R */
    public boolean m28092R() {
        return (this.f25364c & 2) == 2;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28069T();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28070U(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25373r;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25364c & 1) == 1 ? C8293f.m35604o(1, this.f25365d) : 0;
        if ((this.f25364c & 2) == 2) {
            iM35604o += C8293f.m35604o(2, this.f25366e);
        }
        if ((this.f25364c & 4) == 4) {
            iM35604o += C8293f.m35597h(3, this.f25367f.getNumber());
        }
        if ((this.f25364c & 8) == 8) {
            iM35604o += C8293f.m35607r(4, this.f25368i);
        }
        if ((this.f25364c & 16) == 16) {
            iM35604o += C8293f.m35604o(5, this.f25369n);
        }
        for (int i11 = 0; i11 < this.f25370o.size(); i11++) {
            iM35604o += C8293f.m35607r(6, (InterfaceC8303p) this.f25370o.get(i11));
        }
        for (int i12 = 0; i12 < this.f25371p.size(); i12++) {
            iM35604o += C8293f.m35607r(7, (InterfaceC8303p) this.f25371p.get(i12));
        }
        int size = iM35604o + this.f25363b.size();
        this.f25373r = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25372q;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (m28090P() && !m28083I().mo27667d()) {
            this.f25372q = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28080E(); i10++) {
            if (!m28079D(i10).mo27667d()) {
                this.f25372q = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m28086L(); i11++) {
            if (!m28085K(i11).mo27667d()) {
                this.f25372q = (byte) 0;
                return false;
            }
        }
        this.f25372q = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        if ((this.f25364c & 1) == 1) {
            c8293f.m35632Z(1, this.f25365d);
        }
        if ((this.f25364c & 2) == 2) {
            c8293f.m35632Z(2, this.f25366e);
        }
        if ((this.f25364c & 4) == 4) {
            c8293f.m35624R(3, this.f25367f.getNumber());
        }
        if ((this.f25364c & 8) == 8) {
            c8293f.m35635c0(4, this.f25368i);
        }
        if ((this.f25364c & 16) == 16) {
            c8293f.m35632Z(5, this.f25369n);
        }
        for (int i10 = 0; i10 < this.f25370o.size(); i10++) {
            c8293f.m35635c0(6, (InterfaceC8303p) this.f25370o.get(i10));
        }
        for (int i11 = 0; i11 < this.f25371p.size(); i11++) {
            c8293f.m35635c0(7, (InterfaceC8303p) this.f25371p.get(i11));
        }
        c8293f.m35640h0(this.f25363b);
    }

    private C6514i(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25372q = (byte) -1;
        this.f25373r = -1;
        this.f25363b = bVar.m35701j();
    }

    private C6514i(boolean z10) {
        this.f25372q = (byte) -1;
        this.f25373r = -1;
        this.f25363b = AbstractC8291d.f31375a;
    }

    private C6514i(C8292e c8292e, C8294g c8294g) {
        this.f25372q = (byte) -1;
        this.f25373r = -1;
        m28068S();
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
                            this.f25364c |= 1;
                            this.f25365d = c8292e.m35573r();
                        } else if (iM35554J == 16) {
                            this.f25364c |= 2;
                            this.f25366e = c8292e.m35573r();
                        } else if (iM35554J == 24) {
                            int iM35568m = c8292e.m35568m();
                            c cVarM28111a = c.m28111a(iM35568m);
                            if (cVarM28111a == null) {
                                c8293fM35588I.m35646n0(iM35554J);
                                c8293fM35588I.m35646n0(iM35568m);
                            } else {
                                this.f25364c |= 4;
                                this.f25367f = cVarM28111a;
                            }
                        } else if (iM35554J == 34) {
                            C6523r.c cVarMo27668e = (this.f25364c & 8) == 8 ? this.f25368i.mo27668e() : null;
                            C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25368i = c6523r;
                            if (cVarMo27668e != null) {
                                cVarMo27668e.mo27694k(c6523r);
                                this.f25368i = cVarMo27668e.m28543s();
                            }
                            this.f25364c |= 8;
                        } else if (iM35554J == 40) {
                            this.f25364c |= 16;
                            this.f25369n = c8292e.m35573r();
                        } else if (iM35554J == 50) {
                            if ((i10 & 32) != 32) {
                                this.f25370o = new ArrayList();
                                i10 |= 32;
                            }
                            this.f25370o.add(c8292e.m35575t(f25362t, c8294g));
                        } else if (iM35554J != 58) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            if ((i10 & 64) != 64) {
                                this.f25371p = new ArrayList();
                                i10 |= 64;
                            }
                            this.f25371p.add(c8292e.m35575t(f25362t, c8294g));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 32) == 32) {
                        this.f25370o = Collections.unmodifiableList(this.f25370o);
                    }
                    if ((i10 & 64) == 64) {
                        this.f25371p = Collections.unmodifiableList(this.f25371p);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25363b = bVarM35518q.m35535i();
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
        if ((i10 & 32) == 32) {
            this.f25370o = Collections.unmodifiableList(this.f25370o);
        }
        if ((i10 & 64) == 64) {
            this.f25371p = Collections.unmodifiableList(this.f25371p);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25363b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25374b;

        /* JADX INFO: renamed from: c */
        private int f25375c;

        /* JADX INFO: renamed from: d */
        private int f25376d;

        /* JADX INFO: renamed from: e */
        private c f25377e = c.TRUE;

        /* JADX INFO: renamed from: f */
        private C6523r f25378f = C6523r.m28458Y();

        /* JADX INFO: renamed from: i */
        private int f25379i;

        /* JADX INFO: renamed from: n */
        private List f25380n;

        /* JADX INFO: renamed from: o */
        private List f25381o;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25380n = list;
            this.f25381o = list;
            m28100t();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28097q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28098r() {
            if ((this.f25374b & 32) != 32) {
                this.f25380n = new ArrayList(this.f25380n);
                this.f25374b |= 32;
            }
        }

        /* JADX INFO: renamed from: s */
        private void m28099s() {
            if ((this.f25374b & 64) != 64) {
                this.f25381o = new ArrayList(this.f25381o);
                this.f25374b |= 64;
            }
        }

        /* JADX INFO: renamed from: A */
        public b m28101A(int i10) {
            this.f25374b |= 2;
            this.f25376d = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6514i build() {
            C6514i c6514iM28103o = m28103o();
            if (c6514iM28103o.mo27667d()) {
                return c6514iM28103o;
            }
            throw AbstractC8288a.a.m35499h(c6514iM28103o);
        }

        /* JADX INFO: renamed from: o */
        public C6514i m28103o() {
            C6514i c6514i = new C6514i(this);
            int i10 = this.f25374b;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6514i.f25365d = this.f25375c;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6514i.f25366e = this.f25376d;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6514i.f25367f = this.f25377e;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6514i.f25368i = this.f25378f;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c6514i.f25369n = this.f25379i;
            if ((this.f25374b & 32) == 32) {
                this.f25380n = Collections.unmodifiableList(this.f25380n);
                this.f25374b &= -33;
            }
            c6514i.f25370o = this.f25380n;
            if ((this.f25374b & 64) == 64) {
                this.f25381o = Collections.unmodifiableList(this.f25381o);
                this.f25374b &= -65;
            }
            c6514i.f25371p = this.f25381o;
            c6514i.f25364c = i11;
            return c6514i;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28097q().mo27694k(m28103o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6514i c6514i) {
            if (c6514i == C6514i.m28067G()) {
                return this;
            }
            if (c6514i.m28089O()) {
                m28109y(c6514i.m28082H());
            }
            if (c6514i.m28092R()) {
                m28101A(c6514i.m28087M());
            }
            if (c6514i.m28088N()) {
                m28108x(c6514i.m28081F());
            }
            if (c6514i.m28090P()) {
                m28107w(c6514i.m28083I());
            }
            if (c6514i.m28091Q()) {
                m28110z(c6514i.m28084J());
            }
            if (!c6514i.f25370o.isEmpty()) {
                if (this.f25380n.isEmpty()) {
                    this.f25380n = c6514i.f25370o;
                    this.f25374b &= -33;
                } else {
                    m28098r();
                    this.f25380n.addAll(c6514i.f25370o);
                }
            }
            if (!c6514i.f25371p.isEmpty()) {
                if (this.f25381o.isEmpty()) {
                    this.f25381o = c6514i.f25371p;
                    this.f25374b &= -65;
                } else {
                    m28099s();
                    this.f25381o.addAll(c6514i.f25371p);
                }
            }
            m35702l(m35701j().m35519b(c6514i.f25363b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6514i c6514i = null;
            try {
                try {
                    C6514i c6514i2 = (C6514i) C6514i.f25362t.mo27673c(c8292e, c8294g);
                    if (c6514i2 != null) {
                        mo27694k(c6514i2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6514i c6514i3 = (C6514i) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6514i = c6514i3;
                        if (c6514i != null) {
                            mo27694k(c6514i);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6514i != null) {
                    mo27694k(c6514i);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: w */
        public b m28107w(C6523r c6523r) {
            if ((this.f25374b & 8) != 8 || this.f25378f == C6523r.m28458Y()) {
                this.f25378f = c6523r;
            } else {
                this.f25378f = C6523r.m28461z0(this.f25378f).mo27694k(c6523r).m28543s();
            }
            this.f25374b |= 8;
            return this;
        }

        /* JADX INFO: renamed from: x */
        public b m28108x(c cVar) {
            cVar.getClass();
            this.f25374b |= 4;
            this.f25377e = cVar;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public b m28109y(int i10) {
            this.f25374b |= 1;
            this.f25375c = i10;
            return this;
        }

        /* JADX INFO: renamed from: z */
        public b m28110z(int i10) {
            this.f25374b |= 16;
            this.f25379i = i10;
            return this;
        }

        /* JADX INFO: renamed from: t */
        private void m28100t() {
        }
    }
}
