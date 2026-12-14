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

/* JADX INFO: renamed from: f9.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6521p extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: f */
    private static final C6521p f25510f;

    /* JADX INFO: renamed from: i */
    public static InterfaceC8305r f25511i = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25512b;

    /* JADX INFO: renamed from: c */
    private List f25513c;

    /* JADX INFO: renamed from: d */
    private byte f25514d;

    /* JADX INFO: renamed from: e */
    private int f25515e;

    /* JADX INFO: renamed from: f9.p$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6521p mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6521p(c8292e, c8294g);
        }
    }

    static {
        C6521p c6521p = new C6521p(true);
        f25510f = c6521p;
        c6521p.m28373y();
    }

    /* JADX INFO: renamed from: A */
    public static b m28368A(C6521p c6521p) {
        return m28374z().mo27694k(c6521p);
    }

    /* JADX INFO: renamed from: v */
    public static C6521p m28372v() {
        return f25510f;
    }

    /* JADX INFO: renamed from: y */
    private void m28373y() {
        this.f25513c = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: z */
    public static b m28374z() {
        return b.m28381q();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28374z();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28368A(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25515e;
        if (i10 != -1) {
            return i10;
        }
        int iM35607r = 0;
        for (int i11 = 0; i11 < this.f25513c.size(); i11++) {
            iM35607r += C8293f.m35607r(1, (InterfaceC8303p) this.f25513c.get(i11));
        }
        int size = iM35607r + this.f25512b.size();
        this.f25515e = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25514d;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m28378x(); i10++) {
            if (!m28377w(i10).mo27667d()) {
                this.f25514d = (byte) 0;
                return false;
            }
        }
        this.f25514d = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        for (int i10 = 0; i10 < this.f25513c.size(); i10++) {
            c8293f.m35635c0(1, (InterfaceC8303p) this.f25513c.get(i10));
        }
        c8293f.m35640h0(this.f25512b);
    }

    /* JADX INFO: renamed from: w */
    public c m28377w(int i10) {
        return (c) this.f25513c.get(i10);
    }

    /* JADX INFO: renamed from: x */
    public int m28378x() {
        return this.f25513c.size();
    }

    /* JADX INFO: renamed from: f9.p$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: o */
        private static final c f25518o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC8305r f25519p = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f25520b;

        /* JADX INFO: renamed from: c */
        private int f25521c;

        /* JADX INFO: renamed from: d */
        private int f25522d;

        /* JADX INFO: renamed from: e */
        private int f25523e;

        /* JADX INFO: renamed from: f */
        private EnumC9603c f25524f;

        /* JADX INFO: renamed from: i */
        private byte f25525i;

        /* JADX INFO: renamed from: n */
        private int f25526n;

        /* JADX INFO: renamed from: f9.p$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a extends AbstractC8289b {
            a() {
            }

            @Override // p474m9.InterfaceC8305r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public c mo27673c(C8292e c8292e, C8294g c8294g) {
                return new c(c8292e, c8294g);
            }
        }

        /* JADX INFO: renamed from: f9.p$c$c, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum EnumC9603c implements AbstractC8297j.a {
            CLASS(0, 0),
            PACKAGE(1, 1),
            LOCAL(2, 2);


            /* JADX INFO: renamed from: e */
            private static AbstractC8297j.b f25534e = new a();

            /* JADX INFO: renamed from: a */
            private final int f25536a;

            /* JADX INFO: renamed from: f9.p$c$c$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static class a implements AbstractC8297j.b {
                a() {
                }

                @Override // p474m9.AbstractC8297j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public EnumC9603c mo27766a(int i10) {
                    return EnumC9603c.m28418a(i10);
                }
            }

            EnumC9603c(int i10, int i11) {
                this.f25536a = i11;
            }

            /* JADX INFO: renamed from: a */
            public static EnumC9603c m28418a(int i10) {
                if (i10 == 0) {
                    return CLASS;
                }
                if (i10 == 1) {
                    return PACKAGE;
                }
                if (i10 != 2) {
                    return null;
                }
                return LOCAL;
            }

            @Override // p474m9.AbstractC8297j.a
            public final int getNumber() {
                return this.f25536a;
            }
        }

        static {
            c cVar = new c(true);
            f25518o = cVar;
            cVar.m28389E();
        }

        /* JADX INFO: renamed from: E */
        private void m28389E() {
            this.f25522d = -1;
            this.f25523e = 0;
            this.f25524f = EnumC9603c.PACKAGE;
        }

        /* JADX INFO: renamed from: F */
        public static b m28390F() {
            return b.m28408q();
        }

        /* JADX INFO: renamed from: G */
        public static b m28391G(c cVar) {
            return m28390F().mo27694k(cVar);
        }

        /* JADX INFO: renamed from: x */
        public static c m28397x() {
            return f25518o;
        }

        /* JADX INFO: renamed from: A */
        public int m28398A() {
            return this.f25523e;
        }

        /* JADX INFO: renamed from: B */
        public boolean m28399B() {
            return (this.f25521c & 4) == 4;
        }

        /* JADX INFO: renamed from: C */
        public boolean m28400C() {
            return (this.f25521c & 1) == 1;
        }

        /* JADX INFO: renamed from: D */
        public boolean m28401D() {
            return (this.f25521c & 2) == 2;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public b mo27665b() {
            return m28390F();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public b mo27668e() {
            return m28391G(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f25526n;
            if (i10 != -1) {
                return i10;
            }
            int iM35604o = (this.f25521c & 1) == 1 ? C8293f.m35604o(1, this.f25522d) : 0;
            if ((this.f25521c & 2) == 2) {
                iM35604o += C8293f.m35604o(2, this.f25523e);
            }
            if ((this.f25521c & 4) == 4) {
                iM35604o += C8293f.m35597h(3, this.f25524f.getNumber());
            }
            int size = iM35604o + this.f25520b.size();
            this.f25526n = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f25525i;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (m28401D()) {
                this.f25525i = (byte) 1;
                return true;
            }
            this.f25525i = (byte) 0;
            return false;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f25521c & 1) == 1) {
                c8293f.m35632Z(1, this.f25522d);
            }
            if ((this.f25521c & 2) == 2) {
                c8293f.m35632Z(2, this.f25523e);
            }
            if ((this.f25521c & 4) == 4) {
                c8293f.m35624R(3, this.f25524f.getNumber());
            }
            c8293f.m35640h0(this.f25520b);
        }

        /* JADX INFO: renamed from: y */
        public EnumC9603c m28404y() {
            return this.f25524f;
        }

        /* JADX INFO: renamed from: z */
        public int m28405z() {
            return this.f25522d;
        }

        private c(AbstractC8296i.b bVar) {
            super(bVar);
            this.f25525i = (byte) -1;
            this.f25526n = -1;
            this.f25520b = bVar.m35701j();
        }

        private c(boolean z10) {
            this.f25525i = (byte) -1;
            this.f25526n = -1;
            this.f25520b = AbstractC8291d.f31375a;
        }

        private c(C8292e c8292e, C8294g c8294g) {
            this.f25525i = (byte) -1;
            this.f25526n = -1;
            m28389E();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        try {
                            int iM35554J = c8292e.m35554J();
                            if (iM35554J != 0) {
                                if (iM35554J == 8) {
                                    this.f25521c |= 1;
                                    this.f25522d = c8292e.m35573r();
                                } else if (iM35554J == 16) {
                                    this.f25521c |= 2;
                                    this.f25523e = c8292e.m35573r();
                                } else if (iM35554J != 24) {
                                    if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                    }
                                } else {
                                    int iM35568m = c8292e.m35568m();
                                    EnumC9603c enumC9603cM28418a = EnumC9603c.m28418a(iM35568m);
                                    if (enumC9603cM28418a == null) {
                                        c8293fM35588I.m35646n0(iM35554J);
                                        c8293fM35588I.m35646n0(iM35568m);
                                    } else {
                                        this.f25521c |= 4;
                                        this.f25524f = enumC9603cM28418a;
                                    }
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
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25520b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f25520b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: f9.p$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f25527b;

            /* JADX INFO: renamed from: d */
            private int f25529d;

            /* JADX INFO: renamed from: c */
            private int f25528c = -1;

            /* JADX INFO: renamed from: e */
            private EnumC9603c f25530e = EnumC9603c.PACKAGE;

            private b() {
                m28409r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static b m28408q() {
                return new b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM28411o = m28411o();
                if (cVarM28411o.mo27667d()) {
                    return cVarM28411o;
                }
                throw AbstractC8288a.a.m35499h(cVarM28411o);
            }

            /* JADX INFO: renamed from: o */
            public c m28411o() {
                c cVar = new c(this);
                int i10 = this.f25527b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f25522d = this.f25528c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f25523e = this.f25529d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                cVar.f25524f = this.f25530e;
                cVar.f25521c = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return m28408q().mo27694k(m28411o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public b mo27694k(c cVar) {
                if (cVar == c.m28397x()) {
                    return this;
                }
                if (cVar.m28400C()) {
                    m28416v(cVar.m28405z());
                }
                if (cVar.m28401D()) {
                    m28417w(cVar.m28398A());
                }
                if (cVar.m28399B()) {
                    m28415u(cVar.m28404y());
                }
                m35702l(m35701j().m35519b(cVar.f25520b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVar2 = (c) c.f25519p.mo27673c(c8292e, c8294g);
                        if (cVar2 != null) {
                            mo27694k(cVar2);
                        }
                        return this;
                    } catch (C8298k e10) {
                        c cVar3 = (c) e10.m35736a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            cVar = cVar3;
                            if (cVar != null) {
                                mo27694k(cVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (cVar != null) {
                        mo27694k(cVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            public b m28415u(EnumC9603c enumC9603c) {
                enumC9603c.getClass();
                this.f25527b |= 4;
                this.f25530e = enumC9603c;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public b m28416v(int i10) {
                this.f25527b |= 1;
                this.f25528c = i10;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public b m28417w(int i10) {
                this.f25527b |= 2;
                this.f25529d = i10;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m28409r() {
            }
        }
    }

    private C6521p(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25514d = (byte) -1;
        this.f25515e = -1;
        this.f25512b = bVar.m35701j();
    }

    private C6521p(boolean z10) {
        this.f25514d = (byte) -1;
        this.f25515e = -1;
        this.f25512b = AbstractC8291d.f31375a;
    }

    private C6521p(C8292e c8292e, C8294g c8294g) {
        this.f25514d = (byte) -1;
        this.f25515e = -1;
        m28373y();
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
                                    this.f25513c = new ArrayList();
                                    z11 = true;
                                }
                                this.f25513c.add(c8292e.m35575t(c.f25519p, c8294g));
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
                    this.f25513c = Collections.unmodifiableList(this.f25513c);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25512b = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25513c = Collections.unmodifiableList(this.f25513c);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25512b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.p$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25516b;

        /* JADX INFO: renamed from: c */
        private List f25517c = Collections.EMPTY_LIST;

        private b() {
            m28383s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static b m28381q() {
            return new b();
        }

        /* JADX INFO: renamed from: r */
        private void m28382r() {
            if ((this.f25516b & 1) != 1) {
                this.f25517c = new ArrayList(this.f25517c);
                this.f25516b |= 1;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6521p build() {
            C6521p c6521pM28385o = m28385o();
            if (c6521pM28385o.mo27667d()) {
                return c6521pM28385o;
            }
            throw AbstractC8288a.a.m35499h(c6521pM28385o);
        }

        /* JADX INFO: renamed from: o */
        public C6521p m28385o() {
            C6521p c6521p = new C6521p(this);
            if ((this.f25516b & 1) == 1) {
                this.f25517c = Collections.unmodifiableList(this.f25517c);
                this.f25516b &= -2;
            }
            c6521p.f25513c = this.f25517c;
            return c6521p;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28381q().mo27694k(m28385o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6521p c6521p) {
            if (c6521p == C6521p.m28372v()) {
                return this;
            }
            if (!c6521p.f25513c.isEmpty()) {
                if (this.f25517c.isEmpty()) {
                    this.f25517c = c6521p.f25513c;
                    this.f25516b &= -2;
                } else {
                    m28382r();
                    this.f25517c.addAll(c6521p.f25513c);
                }
            }
            m35702l(m35701j().m35519b(c6521p.f25512b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6521p c6521p = null;
            try {
                try {
                    C6521p c6521p2 = (C6521p) C6521p.f25511i.mo27673c(c8292e, c8294g);
                    if (c6521p2 != null) {
                        mo27694k(c6521p2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6521p c6521p3 = (C6521p) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6521p = c6521p3;
                        if (c6521p != null) {
                            mo27694k(c6521p);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6521p != null) {
                    mo27694k(c6521p);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: s */
        private void m28383s() {
        }
    }
}
