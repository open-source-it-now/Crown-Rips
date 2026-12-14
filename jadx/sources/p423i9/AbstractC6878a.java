package p423i9;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p386f9.C6507b;
import p386f9.C6508c;
import p386f9.C6510e;
import p386f9.C6515j;
import p386f9.C6518m;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6525t;
import p474m9.AbstractC8288a;
import p474m9.AbstractC8289b;
import p474m9.AbstractC8291d;
import p474m9.AbstractC8296i;
import p474m9.AbstractC8297j;
import p474m9.AbstractC8312y;
import p474m9.C8292e;
import p474m9.C8293f;
import p474m9.C8294g;
import p474m9.C8298k;
import p474m9.InterfaceC8303p;
import p474m9.InterfaceC8304q;
import p474m9.InterfaceC8305r;

/* JADX INFO: renamed from: i9.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6878a {

    /* JADX INFO: renamed from: a */
    public static final AbstractC8296i.f f27190a;

    /* JADX INFO: renamed from: b */
    public static final AbstractC8296i.f f27191b;

    /* JADX INFO: renamed from: c */
    public static final AbstractC8296i.f f27192c;

    /* JADX INFO: renamed from: d */
    public static final AbstractC8296i.f f27193d;

    /* JADX INFO: renamed from: e */
    public static final AbstractC8296i.f f27194e;

    /* JADX INFO: renamed from: f */
    public static final AbstractC8296i.f f27195f;

    /* JADX INFO: renamed from: g */
    public static final AbstractC8296i.f f27196g;

    /* JADX INFO: renamed from: h */
    public static final AbstractC8296i.f f27197h;

    /* JADX INFO: renamed from: i */
    public static final AbstractC8296i.f f27198i;

    /* JADX INFO: renamed from: j */
    public static final AbstractC8296i.f f27199j;

    /* JADX INFO: renamed from: k */
    public static final AbstractC8296i.f f27200k;

    /* JADX INFO: renamed from: l */
    public static final AbstractC8296i.f f27201l;

    /* JADX INFO: renamed from: m */
    public static final AbstractC8296i.f f27202m;

    /* JADX INFO: renamed from: n */
    public static final AbstractC8296i.f f27203n;

    /* JADX INFO: renamed from: i9.a$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: n */
        private static final e f27243n;

        /* JADX INFO: renamed from: o */
        public static InterfaceC8305r f27244o = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f27245b;

        /* JADX INFO: renamed from: c */
        private List f27246c;

        /* JADX INFO: renamed from: d */
        private List f27247d;

        /* JADX INFO: renamed from: e */
        private int f27248e;

        /* JADX INFO: renamed from: f */
        private byte f27249f;

        /* JADX INFO: renamed from: i */
        private int f27250i;

        /* JADX INFO: renamed from: i9.a$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a extends AbstractC8289b {
            a() {
            }

            @Override // p474m9.InterfaceC8305r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public e mo27673c(C8292e c8292e, C8294g c8294g) {
                return new e(c8292e, c8294g);
            }
        }

        static {
            e eVar = new e(true);
            f27243n = eVar;
            eVar.m30066A();
        }

        /* JADX INFO: renamed from: A */
        private void m30066A() {
            List list = Collections.EMPTY_LIST;
            this.f27246c = list;
            this.f27247d = list;
        }

        /* JADX INFO: renamed from: B */
        public static b m30067B() {
            return b.m30082q();
        }

        /* JADX INFO: renamed from: C */
        public static b m30068C(e eVar) {
            return m30067B().mo27694k(eVar);
        }

        /* JADX INFO: renamed from: E */
        public static e m30069E(InputStream inputStream, C8294g c8294g) {
            return (e) f27244o.mo35503b(inputStream, c8294g);
        }

        /* JADX INFO: renamed from: x */
        public static e m30075x() {
            return f27243n;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo27665b() {
            return m30067B();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b mo27668e() {
            return m30068C(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f27250i;
            if (i10 != -1) {
                return i10;
            }
            int iM35607r = 0;
            for (int i11 = 0; i11 < this.f27246c.size(); i11++) {
                iM35607r += C8293f.m35607r(1, (InterfaceC8303p) this.f27246c.get(i11));
            }
            int iM35605p = 0;
            for (int i12 = 0; i12 < this.f27247d.size(); i12++) {
                iM35605p += C8293f.m35605p(((Integer) this.f27247d.get(i12)).intValue());
            }
            int iM35605p2 = iM35607r + iM35605p;
            if (!m30078y().isEmpty()) {
                iM35605p2 = iM35605p2 + 1 + C8293f.m35605p(iM35605p);
            }
            this.f27248e = iM35605p;
            int size = iM35605p2 + this.f27245b.size();
            this.f27250i = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f27249f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f27249f = (byte) 1;
            return true;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            for (int i10 = 0; i10 < this.f27246c.size(); i10++) {
                c8293f.m35635c0(1, (InterfaceC8303p) this.f27246c.get(i10));
            }
            if (m30078y().size() > 0) {
                c8293f.m35646n0(42);
                c8293f.m35646n0(this.f27248e);
            }
            for (int i11 = 0; i11 < this.f27247d.size(); i11++) {
                c8293f.m35633a0(((Integer) this.f27247d.get(i11)).intValue());
            }
            c8293f.m35640h0(this.f27245b);
        }

        /* JADX INFO: renamed from: y */
        public List m30078y() {
            return this.f27247d;
        }

        /* JADX INFO: renamed from: z */
        public List m30079z() {
            return this.f27246c;
        }

        /* JADX INFO: renamed from: i9.a$e$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends AbstractC8296i implements InterfaceC8304q {

            /* JADX INFO: renamed from: t */
            private static final c f27254t;

            /* JADX INFO: renamed from: u */
            public static InterfaceC8305r f27255u = new a();

            /* JADX INFO: renamed from: b */
            private final AbstractC8291d f27256b;

            /* JADX INFO: renamed from: c */
            private int f27257c;

            /* JADX INFO: renamed from: d */
            private int f27258d;

            /* JADX INFO: renamed from: e */
            private int f27259e;

            /* JADX INFO: renamed from: f */
            private Object f27260f;

            /* JADX INFO: renamed from: i */
            private EnumC9615c f27261i;

            /* JADX INFO: renamed from: n */
            private List f27262n;

            /* JADX INFO: renamed from: o */
            private int f27263o;

            /* JADX INFO: renamed from: p */
            private List f27264p;

            /* JADX INFO: renamed from: q */
            private int f27265q;

            /* JADX INFO: renamed from: r */
            private byte f27266r;

            /* JADX INFO: renamed from: s */
            private int f27267s;

            /* JADX INFO: renamed from: i9.a$e$c$a */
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

            /* JADX INFO: renamed from: i9.a$e$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public enum EnumC9615c implements AbstractC8297j.a {
                NONE(0, 0),
                INTERNAL_TO_CLASS_ID(1, 1),
                DESC_TO_CLASS_ID(2, 2);


                /* JADX INFO: renamed from: e */
                private static AbstractC8297j.b f27278e = new a();

                /* JADX INFO: renamed from: a */
                private final int f27280a;

                /* JADX INFO: renamed from: i9.a$e$c$c$a */
                /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
                static class a implements AbstractC8297j.b {
                    a() {
                    }

                    @Override // p474m9.AbstractC8297j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC9615c mo27766a(int i10) {
                        return EnumC9615c.m30135a(i10);
                    }
                }

                EnumC9615c(int i10, int i11) {
                    this.f27280a = i11;
                }

                /* JADX INFO: renamed from: a */
                public static EnumC9615c m30135a(int i10) {
                    if (i10 == 0) {
                        return NONE;
                    }
                    if (i10 == 1) {
                        return INTERNAL_TO_CLASS_ID;
                    }
                    if (i10 != 2) {
                        return null;
                    }
                    return DESC_TO_CLASS_ID;
                }

                @Override // p474m9.AbstractC8297j.a
                public final int getNumber() {
                    return this.f27280a;
                }
            }

            static {
                c cVar = new c(true);
                f27254t = cVar;
                cVar.m30095R();
            }

            /* JADX INFO: renamed from: D */
            public static c m30094D() {
                return f27254t;
            }

            /* JADX INFO: renamed from: R */
            private void m30095R() {
                this.f27258d = 1;
                this.f27259e = 0;
                this.f27260f = "";
                this.f27261i = EnumC9615c.NONE;
                List list = Collections.EMPTY_LIST;
                this.f27262n = list;
                this.f27264p = list;
            }

            /* JADX INFO: renamed from: S */
            public static b m30096S() {
                return b.m30123q();
            }

            /* JADX INFO: renamed from: T */
            public static b m30097T(c cVar) {
                return m30096S().mo27694k(cVar);
            }

            /* JADX INFO: renamed from: E */
            public EnumC9615c m30106E() {
                return this.f27261i;
            }

            /* JADX INFO: renamed from: F */
            public int m30107F() {
                return this.f27259e;
            }

            /* JADX INFO: renamed from: G */
            public int m30108G() {
                return this.f27258d;
            }

            /* JADX INFO: renamed from: H */
            public int m30109H() {
                return this.f27264p.size();
            }

            /* JADX INFO: renamed from: I */
            public List m30110I() {
                return this.f27264p;
            }

            /* JADX INFO: renamed from: J */
            public String m30111J() {
                Object obj = this.f27260f;
                if (obj instanceof String) {
                    return (String) obj;
                }
                AbstractC8291d abstractC8291d = (AbstractC8291d) obj;
                String strM35529x = abstractC8291d.m35529x();
                if (abstractC8291d.mo35523n()) {
                    this.f27260f = strM35529x;
                }
                return strM35529x;
            }

            /* JADX INFO: renamed from: K */
            public AbstractC8291d m30112K() {
                Object obj = this.f27260f;
                if (!(obj instanceof String)) {
                    return (AbstractC8291d) obj;
                }
                AbstractC8291d abstractC8291dM35517g = AbstractC8291d.m35517g((String) obj);
                this.f27260f = abstractC8291dM35517g;
                return abstractC8291dM35517g;
            }

            /* JADX INFO: renamed from: L */
            public int m30113L() {
                return this.f27262n.size();
            }

            /* JADX INFO: renamed from: M */
            public List m30114M() {
                return this.f27262n;
            }

            /* JADX INFO: renamed from: N */
            public boolean m30115N() {
                return (this.f27257c & 8) == 8;
            }

            /* JADX INFO: renamed from: O */
            public boolean m30116O() {
                return (this.f27257c & 2) == 2;
            }

            /* JADX INFO: renamed from: P */
            public boolean m30117P() {
                return (this.f27257c & 1) == 1;
            }

            /* JADX INFO: renamed from: Q */
            public boolean m30118Q() {
                return (this.f27257c & 4) == 4;
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: U, reason: merged with bridge method [inline-methods] */
            public b mo27665b() {
                return m30096S();
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
            public b mo27668e() {
                return m30097T(this);
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: c */
            public int mo27666c() {
                int i10 = this.f27267s;
                if (i10 != -1) {
                    return i10;
                }
                int iM35604o = (this.f27257c & 1) == 1 ? C8293f.m35604o(1, this.f27258d) : 0;
                if ((this.f27257c & 2) == 2) {
                    iM35604o += C8293f.m35604o(2, this.f27259e);
                }
                if ((this.f27257c & 8) == 8) {
                    iM35604o += C8293f.m35597h(3, this.f27261i.getNumber());
                }
                int iM35605p = 0;
                for (int i11 = 0; i11 < this.f27262n.size(); i11++) {
                    iM35605p += C8293f.m35605p(((Integer) this.f27262n.get(i11)).intValue());
                }
                int iM35605p2 = iM35604o + iM35605p;
                if (!m30114M().isEmpty()) {
                    iM35605p2 = iM35605p2 + 1 + C8293f.m35605p(iM35605p);
                }
                this.f27263o = iM35605p;
                int iM35605p3 = 0;
                for (int i12 = 0; i12 < this.f27264p.size(); i12++) {
                    iM35605p3 += C8293f.m35605p(((Integer) this.f27264p.get(i12)).intValue());
                }
                int iM35593d = iM35605p2 + iM35605p3;
                if (!m30110I().isEmpty()) {
                    iM35593d = iM35593d + 1 + C8293f.m35605p(iM35605p3);
                }
                this.f27265q = iM35605p3;
                if ((this.f27257c & 4) == 4) {
                    iM35593d += C8293f.m35593d(6, m30112K());
                }
                int size = iM35593d + this.f27256b.size();
                this.f27267s = size;
                return size;
            }

            @Override // p474m9.InterfaceC8304q
            /* JADX INFO: renamed from: d */
            public final boolean mo27667d() {
                byte b10 = this.f27266r;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                this.f27266r = (byte) 1;
                return true;
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: f */
            public void mo27669f(C8293f c8293f) throws IOException {
                mo27666c();
                if ((this.f27257c & 1) == 1) {
                    c8293f.m35632Z(1, this.f27258d);
                }
                if ((this.f27257c & 2) == 2) {
                    c8293f.m35632Z(2, this.f27259e);
                }
                if ((this.f27257c & 8) == 8) {
                    c8293f.m35624R(3, this.f27261i.getNumber());
                }
                if (m30114M().size() > 0) {
                    c8293f.m35646n0(34);
                    c8293f.m35646n0(this.f27263o);
                }
                for (int i10 = 0; i10 < this.f27262n.size(); i10++) {
                    c8293f.m35633a0(((Integer) this.f27262n.get(i10)).intValue());
                }
                if (m30110I().size() > 0) {
                    c8293f.m35646n0(42);
                    c8293f.m35646n0(this.f27265q);
                }
                for (int i11 = 0; i11 < this.f27264p.size(); i11++) {
                    c8293f.m35633a0(((Integer) this.f27264p.get(i11)).intValue());
                }
                if ((this.f27257c & 4) == 4) {
                    c8293f.m35620N(6, m30112K());
                }
                c8293f.m35640h0(this.f27256b);
            }

            private c(AbstractC8296i.b bVar) {
                super(bVar);
                this.f27263o = -1;
                this.f27265q = -1;
                this.f27266r = (byte) -1;
                this.f27267s = -1;
                this.f27256b = bVar.m35701j();
            }

            private c(boolean z10) {
                this.f27263o = -1;
                this.f27265q = -1;
                this.f27266r = (byte) -1;
                this.f27267s = -1;
                this.f27256b = AbstractC8291d.f31375a;
            }

            private c(C8292e c8292e, C8294g c8294g) {
                this.f27263o = -1;
                this.f27265q = -1;
                this.f27266r = (byte) -1;
                this.f27267s = -1;
                m30095R();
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
                                    this.f27257c |= 1;
                                    this.f27258d = c8292e.m35573r();
                                } else if (iM35554J == 16) {
                                    this.f27257c |= 2;
                                    this.f27259e = c8292e.m35573r();
                                } else if (iM35554J == 24) {
                                    int iM35568m = c8292e.m35568m();
                                    EnumC9615c enumC9615cM30135a = EnumC9615c.m30135a(iM35568m);
                                    if (enumC9615cM30135a == null) {
                                        c8293fM35588I.m35646n0(iM35554J);
                                        c8293fM35588I.m35646n0(iM35568m);
                                    } else {
                                        this.f27257c |= 8;
                                        this.f27261i = enumC9615cM30135a;
                                    }
                                } else if (iM35554J == 32) {
                                    if ((i10 & 16) != 16) {
                                        this.f27262n = new ArrayList();
                                        i10 |= 16;
                                    }
                                    this.f27262n.add(Integer.valueOf(c8292e.m35573r()));
                                } else if (iM35554J == 34) {
                                    int iM35564i = c8292e.m35564i(c8292e.m35580z());
                                    if ((i10 & 16) != 16 && c8292e.m35561e() > 0) {
                                        this.f27262n = new ArrayList();
                                        i10 |= 16;
                                    }
                                    while (c8292e.m35561e() > 0) {
                                        this.f27262n.add(Integer.valueOf(c8292e.m35573r()));
                                    }
                                    c8292e.m35563h(iM35564i);
                                } else if (iM35554J == 40) {
                                    if ((i10 & 32) != 32) {
                                        this.f27264p = new ArrayList();
                                        i10 |= 32;
                                    }
                                    this.f27264p.add(Integer.valueOf(c8292e.m35573r()));
                                } else if (iM35554J == 42) {
                                    int iM35564i2 = c8292e.m35564i(c8292e.m35580z());
                                    if ((i10 & 32) != 32 && c8292e.m35561e() > 0) {
                                        this.f27264p = new ArrayList();
                                        i10 |= 32;
                                    }
                                    while (c8292e.m35561e() > 0) {
                                        this.f27264p.add(Integer.valueOf(c8292e.m35573r()));
                                    }
                                    c8292e.m35563h(iM35564i2);
                                } else if (iM35554J != 50) {
                                    if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                    }
                                } else {
                                    AbstractC8291d abstractC8291dM35566k = c8292e.m35566k();
                                    this.f27257c |= 4;
                                    this.f27260f = abstractC8291dM35566k;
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
                            this.f27262n = Collections.unmodifiableList(this.f27262n);
                        }
                        if ((i10 & 32) == 32) {
                            this.f27264p = Collections.unmodifiableList(this.f27264p);
                        }
                        try {
                            c8293fM35588I.m35616H();
                        } catch (IOException unused) {
                        } finally {
                            this.f27256b = bVarM35518q.m35535i();
                        }
                        mo35699m();
                        throw th;
                    }
                }
                if ((i10 & 16) == 16) {
                    this.f27262n = Collections.unmodifiableList(this.f27262n);
                }
                if ((i10 & 32) == 32) {
                    this.f27264p = Collections.unmodifiableList(this.f27264p);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused2) {
                } finally {
                    this.f27256b = bVarM35518q.m35535i();
                }
                mo35699m();
            }

            /* JADX INFO: renamed from: i9.a$e$c$b */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

                /* JADX INFO: renamed from: b */
                private int f27268b;

                /* JADX INFO: renamed from: d */
                private int f27270d;

                /* JADX INFO: renamed from: i */
                private List f27273i;

                /* JADX INFO: renamed from: n */
                private List f27274n;

                /* JADX INFO: renamed from: c */
                private int f27269c = 1;

                /* JADX INFO: renamed from: e */
                private Object f27271e = "";

                /* JADX INFO: renamed from: f */
                private EnumC9615c f27272f = EnumC9615c.NONE;

                private b() {
                    List list = Collections.EMPTY_LIST;
                    this.f27273i = list;
                    this.f27274n = list;
                    m30126t();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: q */
                public static b m30123q() {
                    return new b();
                }

                /* JADX INFO: renamed from: r */
                private void m30124r() {
                    if ((this.f27268b & 32) != 32) {
                        this.f27274n = new ArrayList(this.f27274n);
                        this.f27268b |= 32;
                    }
                }

                /* JADX INFO: renamed from: s */
                private void m30125s() {
                    if ((this.f27268b & 16) != 16) {
                        this.f27273i = new ArrayList(this.f27273i);
                        this.f27268b |= 16;
                    }
                }

                @Override // p474m9.InterfaceC8303p.a
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM30128o = m30128o();
                    if (cVarM30128o.mo27667d()) {
                        return cVarM30128o;
                    }
                    throw AbstractC8288a.a.m35499h(cVarM30128o);
                }

                /* JADX INFO: renamed from: o */
                public c m30128o() {
                    c cVar = new c(this);
                    int i10 = this.f27268b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f27258d = this.f27269c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f27259e = this.f27270d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f27260f = this.f27271e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f27261i = this.f27272f;
                    if ((this.f27268b & 16) == 16) {
                        this.f27273i = Collections.unmodifiableList(this.f27273i);
                        this.f27268b &= -17;
                    }
                    cVar.f27262n = this.f27273i;
                    if ((this.f27268b & 32) == 32) {
                        this.f27274n = Collections.unmodifiableList(this.f27274n);
                        this.f27268b &= -33;
                    }
                    cVar.f27264p = this.f27274n;
                    cVar.f27257c = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public b clone() {
                    return m30123q().mo27694k(m30128o());
                }

                @Override // p474m9.AbstractC8296i.b
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public b mo27694k(c cVar) {
                    if (cVar == c.m30094D()) {
                        return this;
                    }
                    if (cVar.m30117P()) {
                        m30134y(cVar.m30108G());
                    }
                    if (cVar.m30116O()) {
                        m30133x(cVar.m30107F());
                    }
                    if (cVar.m30118Q()) {
                        this.f27268b |= 4;
                        this.f27271e = cVar.f27260f;
                    }
                    if (cVar.m30115N()) {
                        m30132w(cVar.m30106E());
                    }
                    if (!cVar.f27262n.isEmpty()) {
                        if (this.f27273i.isEmpty()) {
                            this.f27273i = cVar.f27262n;
                            this.f27268b &= -17;
                        } else {
                            m30125s();
                            this.f27273i.addAll(cVar.f27262n);
                        }
                    }
                    if (!cVar.f27264p.isEmpty()) {
                        if (this.f27274n.isEmpty()) {
                            this.f27274n = cVar.f27264p;
                            this.f27268b &= -33;
                        } else {
                            m30124r();
                            this.f27274n.addAll(cVar.f27264p);
                        }
                    }
                    m35702l(m35701j().m35519b(cVar.f27256b));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p474m9.InterfaceC8303p.a
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVar2 = (c) c.f27255u.mo27673c(c8292e, c8294g);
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

                /* JADX INFO: renamed from: w */
                public b m30132w(EnumC9615c enumC9615c) {
                    enumC9615c.getClass();
                    this.f27268b |= 8;
                    this.f27272f = enumC9615c;
                    return this;
                }

                /* JADX INFO: renamed from: x */
                public b m30133x(int i10) {
                    this.f27268b |= 2;
                    this.f27270d = i10;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public b m30134y(int i10) {
                    this.f27268b |= 1;
                    this.f27269c = i10;
                    return this;
                }

                /* JADX INFO: renamed from: t */
                private void m30126t() {
                }
            }
        }

        private e(AbstractC8296i.b bVar) {
            super(bVar);
            this.f27248e = -1;
            this.f27249f = (byte) -1;
            this.f27250i = -1;
            this.f27245b = bVar.m35701j();
        }

        private e(boolean z10) {
            this.f27248e = -1;
            this.f27249f = (byte) -1;
            this.f27250i = -1;
            this.f27245b = AbstractC8291d.f31375a;
        }

        private e(C8292e c8292e, C8294g c8294g) {
            this.f27248e = -1;
            this.f27249f = (byte) -1;
            this.f27250i = -1;
            m30066A();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            int i10 = 0;
            while (!z10) {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J == 10) {
                                if ((i10 & 1) != 1) {
                                    this.f27246c = new ArrayList();
                                    i10 |= 1;
                                }
                                this.f27246c.add(c8292e.m35575t(c.f27255u, c8294g));
                            } else if (iM35554J == 40) {
                                if ((i10 & 2) != 2) {
                                    this.f27247d = new ArrayList();
                                    i10 |= 2;
                                }
                                this.f27247d.add(Integer.valueOf(c8292e.m35573r()));
                            } else if (iM35554J != 42) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                int iM35564i = c8292e.m35564i(c8292e.m35580z());
                                if ((i10 & 2) != 2 && c8292e.m35561e() > 0) {
                                    this.f27247d = new ArrayList();
                                    i10 |= 2;
                                }
                                while (c8292e.m35561e() > 0) {
                                    this.f27247d.add(Integer.valueOf(c8292e.m35573r()));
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
                    if ((i10 & 1) == 1) {
                        this.f27246c = Collections.unmodifiableList(this.f27246c);
                    }
                    if ((i10 & 2) == 2) {
                        this.f27247d = Collections.unmodifiableList(this.f27247d);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f27245b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            if ((i10 & 1) == 1) {
                this.f27246c = Collections.unmodifiableList(this.f27246c);
            }
            if ((i10 & 2) == 2) {
                this.f27247d = Collections.unmodifiableList(this.f27247d);
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f27245b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: i9.a$e$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f27251b;

            /* JADX INFO: renamed from: c */
            private List f27252c;

            /* JADX INFO: renamed from: d */
            private List f27253d;

            private b() {
                List list = Collections.EMPTY_LIST;
                this.f27252c = list;
                this.f27253d = list;
                m30085t();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static b m30082q() {
                return new b();
            }

            /* JADX INFO: renamed from: r */
            private void m30083r() {
                if ((this.f27251b & 2) != 2) {
                    this.f27253d = new ArrayList(this.f27253d);
                    this.f27251b |= 2;
                }
            }

            /* JADX INFO: renamed from: s */
            private void m30084s() {
                if ((this.f27251b & 1) != 1) {
                    this.f27252c = new ArrayList(this.f27252c);
                    this.f27251b |= 1;
                }
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public e build() {
                e eVarM30087o = m30087o();
                if (eVarM30087o.mo27667d()) {
                    return eVarM30087o;
                }
                throw AbstractC8288a.a.m35499h(eVarM30087o);
            }

            /* JADX INFO: renamed from: o */
            public e m30087o() {
                e eVar = new e(this);
                if ((this.f27251b & 1) == 1) {
                    this.f27252c = Collections.unmodifiableList(this.f27252c);
                    this.f27251b &= -2;
                }
                eVar.f27246c = this.f27252c;
                if ((this.f27251b & 2) == 2) {
                    this.f27253d = Collections.unmodifiableList(this.f27253d);
                    this.f27251b &= -3;
                }
                eVar.f27247d = this.f27253d;
                return eVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return m30082q().mo27694k(m30087o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo27694k(e eVar) {
                if (eVar == e.m30075x()) {
                    return this;
                }
                if (!eVar.f27246c.isEmpty()) {
                    if (this.f27252c.isEmpty()) {
                        this.f27252c = eVar.f27246c;
                        this.f27251b &= -2;
                    } else {
                        m30084s();
                        this.f27252c.addAll(eVar.f27246c);
                    }
                }
                if (!eVar.f27247d.isEmpty()) {
                    if (this.f27253d.isEmpty()) {
                        this.f27253d = eVar.f27247d;
                        this.f27251b &= -3;
                    } else {
                        m30083r();
                        this.f27253d.addAll(eVar.f27247d);
                    }
                }
                m35702l(m35701j().m35519b(eVar.f27245b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                e eVar = null;
                try {
                    try {
                        e eVar2 = (e) e.f27244o.mo27673c(c8292e, c8294g);
                        if (eVar2 != null) {
                            mo27694k(eVar2);
                        }
                        return this;
                    } catch (C8298k e10) {
                        e eVar3 = (e) e10.m35736a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            eVar = eVar3;
                            if (eVar != null) {
                                mo27694k(eVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (eVar != null) {
                        mo27694k(eVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: t */
            private void m30085t() {
            }
        }
    }

    static {
        C6510e c6510eM27955M = C6510e.m27955M();
        c cVarM30011w = c.m30011w();
        c cVarM30011w2 = c.m30011w();
        AbstractC8312y.b bVar = AbstractC8312y.b.f31492s;
        f27190a = AbstractC8296i.m35697o(c6510eM27955M, cVarM30011w, cVarM30011w2, null, 100, bVar, c.class);
        f27191b = AbstractC8296i.m35697o(C6515j.m28140f0(), c.m30011w(), c.m30011w(), null, 100, bVar, c.class);
        C6515j c6515jM28140f0 = C6515j.m28140f0();
        AbstractC8312y.b bVar2 = AbstractC8312y.b.f31486i;
        f27192c = AbstractC8296i.m35697o(c6515jM28140f0, 0, null, null, 101, bVar2, Integer.class);
        f27193d = AbstractC8296i.m35697o(C6520o.m28310d0(), d.m30039z(), d.m30039z(), null, 100, bVar, d.class);
        f27194e = AbstractC8296i.m35697o(C6520o.m28310d0(), 0, null, null, 101, bVar2, Integer.class);
        f27195f = AbstractC8296i.m35696n(C6523r.m28458Y(), C6507b.m27652A(), null, 100, bVar, false, C6507b.class);
        f27196g = AbstractC8296i.m35697o(C6523r.m28458Y(), Boolean.FALSE, null, null, 101, AbstractC8312y.b.f31489p, Boolean.class);
        f27197h = AbstractC8296i.m35696n(C6525t.m28622L(), C6507b.m27652A(), null, 100, bVar, false, C6507b.class);
        f27198i = AbstractC8296i.m35697o(C6508c.m27782D0(), 0, null, null, 101, bVar2, Integer.class);
        f27199j = AbstractC8296i.m35696n(C6508c.m27782D0(), C6520o.m28310d0(), null, 102, bVar, false, C6520o.class);
        f27200k = AbstractC8296i.m35697o(C6508c.m27782D0(), 0, null, null, 103, bVar2, Integer.class);
        f27201l = AbstractC8296i.m35697o(C6508c.m27782D0(), 0, null, null, 104, bVar2, Integer.class);
        f27202m = AbstractC8296i.m35697o(C6518m.m28213L(), 0, null, null, 101, bVar2, Integer.class);
        f27203n = AbstractC8296i.m35696n(C6518m.m28213L(), C6520o.m28310d0(), null, 102, bVar, false, C6520o.class);
    }

    /* JADX INFO: renamed from: a */
    public static void m29978a(C8294g c8294g) {
        c8294g.m35660a(f27190a);
        c8294g.m35660a(f27191b);
        c8294g.m35660a(f27192c);
        c8294g.m35660a(f27193d);
        c8294g.m35660a(f27194e);
        c8294g.m35660a(f27195f);
        c8294g.m35660a(f27196g);
        c8294g.m35660a(f27197h);
        c8294g.m35660a(f27198i);
        c8294g.m35660a(f27199j);
        c8294g.m35660a(f27200k);
        c8294g.m35660a(f27201l);
        c8294g.m35660a(f27202m);
        c8294g.m35660a(f27203n);
    }

    /* JADX INFO: renamed from: i9.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: n */
        private static final b f27204n;

        /* JADX INFO: renamed from: o */
        public static InterfaceC8305r f27205o = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f27206b;

        /* JADX INFO: renamed from: c */
        private int f27207c;

        /* JADX INFO: renamed from: d */
        private int f27208d;

        /* JADX INFO: renamed from: e */
        private int f27209e;

        /* JADX INFO: renamed from: f */
        private byte f27210f;

        /* JADX INFO: renamed from: i */
        private int f27211i;

        /* JADX INFO: renamed from: i9.a$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a extends AbstractC8289b {
            a() {
            }

            @Override // p474m9.InterfaceC8305r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public b mo27673c(C8292e c8292e, C8294g c8294g) {
                return new b(c8292e, c8294g);
            }
        }

        static {
            b bVar = new b(true);
            f27204n = bVar;
            bVar.m29979B();
        }

        /* JADX INFO: renamed from: B */
        private void m29979B() {
            this.f27208d = 0;
            this.f27209e = 0;
        }

        /* JADX INFO: renamed from: C */
        public static C9614b m29980C() {
            return C9614b.m29995q();
        }

        /* JADX INFO: renamed from: D */
        public static C9614b m29981D(b bVar) {
            return m29980C().mo27694k(bVar);
        }

        /* JADX INFO: renamed from: w */
        public static b m29986w() {
            return f27204n;
        }

        /* JADX INFO: renamed from: A */
        public boolean m29987A() {
            return (this.f27207c & 1) == 1;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C9614b mo27665b() {
            return m29980C();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public C9614b mo27668e() {
            return m29981D(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f27211i;
            if (i10 != -1) {
                return i10;
            }
            int iM35604o = (this.f27207c & 1) == 1 ? C8293f.m35604o(1, this.f27208d) : 0;
            if ((this.f27207c & 2) == 2) {
                iM35604o += C8293f.m35604o(2, this.f27209e);
            }
            int size = iM35604o + this.f27206b.size();
            this.f27211i = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f27210f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f27210f = (byte) 1;
            return true;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f27207c & 1) == 1) {
                c8293f.m35632Z(1, this.f27208d);
            }
            if ((this.f27207c & 2) == 2) {
                c8293f.m35632Z(2, this.f27209e);
            }
            c8293f.m35640h0(this.f27206b);
        }

        /* JADX INFO: renamed from: x */
        public int m29990x() {
            return this.f27209e;
        }

        /* JADX INFO: renamed from: y */
        public int m29991y() {
            return this.f27208d;
        }

        /* JADX INFO: renamed from: z */
        public boolean m29992z() {
            return (this.f27207c & 2) == 2;
        }

        private b(AbstractC8296i.b bVar) {
            super(bVar);
            this.f27210f = (byte) -1;
            this.f27211i = -1;
            this.f27206b = bVar.m35701j();
        }

        private b(boolean z10) {
            this.f27210f = (byte) -1;
            this.f27211i = -1;
            this.f27206b = AbstractC8291d.f31375a;
        }

        private b(C8292e c8292e, C8294g c8294g) {
            this.f27210f = (byte) -1;
            this.f27211i = -1;
            m29979B();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J == 8) {
                                this.f27207c |= 1;
                                this.f27208d = c8292e.m35573r();
                            } else if (iM35554J != 16) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                this.f27207c |= 2;
                                this.f27209e = c8292e.m35573r();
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
                        this.f27206b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f27206b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: i9.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9614b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f27212b;

            /* JADX INFO: renamed from: c */
            private int f27213c;

            /* JADX INFO: renamed from: d */
            private int f27214d;

            private C9614b() {
                m29996r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static C9614b m29995q() {
                return new C9614b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM29998o = m29998o();
                if (bVarM29998o.mo27667d()) {
                    return bVarM29998o;
                }
                throw AbstractC8288a.a.m35499h(bVarM29998o);
            }

            /* JADX INFO: renamed from: o */
            public b m29998o() {
                b bVar = new b(this);
                int i10 = this.f27212b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f27208d = this.f27213c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f27209e = this.f27214d;
                bVar.f27207c = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C9614b clone() {
                return m29995q().mo27694k(m29998o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C9614b mo27694k(b bVar) {
                if (bVar == b.m29986w()) {
                    return this;
                }
                if (bVar.m29987A()) {
                    m30003v(bVar.m29991y());
                }
                if (bVar.m29992z()) {
                    m30002u(bVar.m29990x());
                }
                m35702l(m35701j().m35519b(bVar.f27206b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C9614b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVar2 = (b) b.f27205o.mo27673c(c8292e, c8294g);
                        if (bVar2 != null) {
                            mo27694k(bVar2);
                        }
                        return this;
                    } catch (C8298k e10) {
                        b bVar3 = (b) e10.m35736a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            bVar = bVar3;
                            if (bVar != null) {
                                mo27694k(bVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (bVar != null) {
                        mo27694k(bVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: u */
            public C9614b m30002u(int i10) {
                this.f27212b |= 2;
                this.f27214d = i10;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public C9614b m30003v(int i10) {
                this.f27212b |= 1;
                this.f27213c = i10;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m29996r() {
            }
        }
    }

    /* JADX INFO: renamed from: i9.a$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: n */
        private static final c f27215n;

        /* JADX INFO: renamed from: o */
        public static InterfaceC8305r f27216o = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f27217b;

        /* JADX INFO: renamed from: c */
        private int f27218c;

        /* JADX INFO: renamed from: d */
        private int f27219d;

        /* JADX INFO: renamed from: e */
        private int f27220e;

        /* JADX INFO: renamed from: f */
        private byte f27221f;

        /* JADX INFO: renamed from: i */
        private int f27222i;

        /* JADX INFO: renamed from: i9.a$c$a */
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

        static {
            c cVar = new c(true);
            f27215n = cVar;
            cVar.m30004B();
        }

        /* JADX INFO: renamed from: B */
        private void m30004B() {
            this.f27219d = 0;
            this.f27220e = 0;
        }

        /* JADX INFO: renamed from: C */
        public static b m30005C() {
            return b.m30020q();
        }

        /* JADX INFO: renamed from: D */
        public static b m30006D(c cVar) {
            return m30005C().mo27694k(cVar);
        }

        /* JADX INFO: renamed from: w */
        public static c m30011w() {
            return f27215n;
        }

        /* JADX INFO: renamed from: A */
        public boolean m30012A() {
            return (this.f27218c & 1) == 1;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo27665b() {
            return m30005C();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public b mo27668e() {
            return m30006D(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f27222i;
            if (i10 != -1) {
                return i10;
            }
            int iM35604o = (this.f27218c & 1) == 1 ? C8293f.m35604o(1, this.f27219d) : 0;
            if ((this.f27218c & 2) == 2) {
                iM35604o += C8293f.m35604o(2, this.f27220e);
            }
            int size = iM35604o + this.f27217b.size();
            this.f27222i = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f27221f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f27221f = (byte) 1;
            return true;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f27218c & 1) == 1) {
                c8293f.m35632Z(1, this.f27219d);
            }
            if ((this.f27218c & 2) == 2) {
                c8293f.m35632Z(2, this.f27220e);
            }
            c8293f.m35640h0(this.f27217b);
        }

        /* JADX INFO: renamed from: x */
        public int m30015x() {
            return this.f27220e;
        }

        /* JADX INFO: renamed from: y */
        public int m30016y() {
            return this.f27219d;
        }

        /* JADX INFO: renamed from: z */
        public boolean m30017z() {
            return (this.f27218c & 2) == 2;
        }

        private c(AbstractC8296i.b bVar) {
            super(bVar);
            this.f27221f = (byte) -1;
            this.f27222i = -1;
            this.f27217b = bVar.m35701j();
        }

        private c(boolean z10) {
            this.f27221f = (byte) -1;
            this.f27222i = -1;
            this.f27217b = AbstractC8291d.f31375a;
        }

        private c(C8292e c8292e, C8294g c8294g) {
            this.f27221f = (byte) -1;
            this.f27222i = -1;
            m30004B();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J == 8) {
                                this.f27218c |= 1;
                                this.f27219d = c8292e.m35573r();
                            } else if (iM35554J != 16) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                this.f27218c |= 2;
                                this.f27220e = c8292e.m35573r();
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
                        this.f27217b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f27217b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: i9.a$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f27223b;

            /* JADX INFO: renamed from: c */
            private int f27224c;

            /* JADX INFO: renamed from: d */
            private int f27225d;

            private b() {
                m30021r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static b m30020q() {
                return new b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public c build() {
                c cVarM30023o = m30023o();
                if (cVarM30023o.mo27667d()) {
                    return cVarM30023o;
                }
                throw AbstractC8288a.a.m35499h(cVarM30023o);
            }

            /* JADX INFO: renamed from: o */
            public c m30023o() {
                c cVar = new c(this);
                int i10 = this.f27223b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                cVar.f27219d = this.f27224c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                cVar.f27220e = this.f27225d;
                cVar.f27218c = i11;
                return cVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return m30020q().mo27694k(m30023o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public b mo27694k(c cVar) {
                if (cVar == c.m30011w()) {
                    return this;
                }
                if (cVar.m30012A()) {
                    m30028v(cVar.m30016y());
                }
                if (cVar.m30017z()) {
                    m30027u(cVar.m30015x());
                }
                m35702l(m35701j().m35519b(cVar.f27217b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                c cVar = null;
                try {
                    try {
                        c cVar2 = (c) c.f27216o.mo27673c(c8292e, c8294g);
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
            public b m30027u(int i10) {
                this.f27223b |= 2;
                this.f27225d = i10;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public b m30028v(int i10) {
                this.f27223b |= 1;
                this.f27224c = i10;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m30021r() {
            }
        }
    }

    /* JADX INFO: renamed from: i9.a$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: q */
        private static final d f27226q;

        /* JADX INFO: renamed from: r */
        public static InterfaceC8305r f27227r = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f27228b;

        /* JADX INFO: renamed from: c */
        private int f27229c;

        /* JADX INFO: renamed from: d */
        private b f27230d;

        /* JADX INFO: renamed from: e */
        private c f27231e;

        /* JADX INFO: renamed from: f */
        private c f27232f;

        /* JADX INFO: renamed from: i */
        private c f27233i;

        /* JADX INFO: renamed from: n */
        private c f27234n;

        /* JADX INFO: renamed from: o */
        private byte f27235o;

        /* JADX INFO: renamed from: p */
        private int f27236p;

        /* JADX INFO: renamed from: i9.a$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a extends AbstractC8289b {
            a() {
            }

            @Override // p474m9.InterfaceC8305r
            /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
            public d mo27673c(C8292e c8292e, C8294g c8294g) {
                return new d(c8292e, c8294g);
            }
        }

        static {
            d dVar = new d(true);
            f27226q = dVar;
            dVar.m30029K();
        }

        /* JADX INFO: renamed from: K */
        private void m30029K() {
            this.f27230d = b.m29986w();
            this.f27231e = c.m30011w();
            this.f27232f = c.m30011w();
            this.f27233i = c.m30011w();
            this.f27234n = c.m30011w();
        }

        /* JADX INFO: renamed from: L */
        public static b m30030L() {
            return b.m30054q();
        }

        /* JADX INFO: renamed from: M */
        public static b m30031M(d dVar) {
            return m30030L().mo27694k(dVar);
        }

        /* JADX INFO: renamed from: z */
        public static d m30039z() {
            return f27226q;
        }

        /* JADX INFO: renamed from: A */
        public c m30040A() {
            return this.f27234n;
        }

        /* JADX INFO: renamed from: B */
        public b m30041B() {
            return this.f27230d;
        }

        /* JADX INFO: renamed from: C */
        public c m30042C() {
            return this.f27232f;
        }

        /* JADX INFO: renamed from: D */
        public c m30043D() {
            return this.f27233i;
        }

        /* JADX INFO: renamed from: E */
        public c m30044E() {
            return this.f27231e;
        }

        /* JADX INFO: renamed from: F */
        public boolean m30045F() {
            return (this.f27229c & 16) == 16;
        }

        /* JADX INFO: renamed from: G */
        public boolean m30046G() {
            return (this.f27229c & 1) == 1;
        }

        /* JADX INFO: renamed from: H */
        public boolean m30047H() {
            return (this.f27229c & 4) == 4;
        }

        /* JADX INFO: renamed from: I */
        public boolean m30048I() {
            return (this.f27229c & 8) == 8;
        }

        /* JADX INFO: renamed from: J */
        public boolean m30049J() {
            return (this.f27229c & 2) == 2;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b mo27665b() {
            return m30030L();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b mo27668e() {
            return m30031M(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f27236p;
            if (i10 != -1) {
                return i10;
            }
            int iM35607r = (this.f27229c & 1) == 1 ? C8293f.m35607r(1, this.f27230d) : 0;
            if ((this.f27229c & 2) == 2) {
                iM35607r += C8293f.m35607r(2, this.f27231e);
            }
            if ((this.f27229c & 4) == 4) {
                iM35607r += C8293f.m35607r(3, this.f27232f);
            }
            if ((this.f27229c & 8) == 8) {
                iM35607r += C8293f.m35607r(4, this.f27233i);
            }
            if ((this.f27229c & 16) == 16) {
                iM35607r += C8293f.m35607r(5, this.f27234n);
            }
            int size = iM35607r + this.f27228b.size();
            this.f27236p = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f27235o;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            this.f27235o = (byte) 1;
            return true;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f27229c & 1) == 1) {
                c8293f.m35635c0(1, this.f27230d);
            }
            if ((this.f27229c & 2) == 2) {
                c8293f.m35635c0(2, this.f27231e);
            }
            if ((this.f27229c & 4) == 4) {
                c8293f.m35635c0(3, this.f27232f);
            }
            if ((this.f27229c & 8) == 8) {
                c8293f.m35635c0(4, this.f27233i);
            }
            if ((this.f27229c & 16) == 16) {
                c8293f.m35635c0(5, this.f27234n);
            }
            c8293f.m35640h0(this.f27228b);
        }

        private d(AbstractC8296i.b bVar) {
            super(bVar);
            this.f27235o = (byte) -1;
            this.f27236p = -1;
            this.f27228b = bVar.m35701j();
        }

        private d(boolean z10) {
            this.f27235o = (byte) -1;
            this.f27236p = -1;
            this.f27228b = AbstractC8291d.f31375a;
        }

        private d(C8292e c8292e, C8294g c8294g) {
            this.f27235o = (byte) -1;
            this.f27236p = -1;
            m30029K();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J == 10) {
                                b.C9614b c9614bMo27668e = (this.f27229c & 1) == 1 ? this.f27230d.mo27668e() : null;
                                b bVar = (b) c8292e.m35575t(b.f27205o, c8294g);
                                this.f27230d = bVar;
                                if (c9614bMo27668e != null) {
                                    c9614bMo27668e.mo27694k(bVar);
                                    this.f27230d = c9614bMo27668e.m29998o();
                                }
                                this.f27229c |= 1;
                            } else if (iM35554J == 18) {
                                c.b bVarMo27668e = (this.f27229c & 2) == 2 ? this.f27231e.mo27668e() : null;
                                c cVar = (c) c8292e.m35575t(c.f27216o, c8294g);
                                this.f27231e = cVar;
                                if (bVarMo27668e != null) {
                                    bVarMo27668e.mo27694k(cVar);
                                    this.f27231e = bVarMo27668e.m30023o();
                                }
                                this.f27229c |= 2;
                            } else if (iM35554J == 26) {
                                c.b bVarMo27668e2 = (this.f27229c & 4) == 4 ? this.f27232f.mo27668e() : null;
                                c cVar2 = (c) c8292e.m35575t(c.f27216o, c8294g);
                                this.f27232f = cVar2;
                                if (bVarMo27668e2 != null) {
                                    bVarMo27668e2.mo27694k(cVar2);
                                    this.f27232f = bVarMo27668e2.m30023o();
                                }
                                this.f27229c |= 4;
                            } else if (iM35554J == 34) {
                                c.b bVarMo27668e3 = (this.f27229c & 8) == 8 ? this.f27233i.mo27668e() : null;
                                c cVar3 = (c) c8292e.m35575t(c.f27216o, c8294g);
                                this.f27233i = cVar3;
                                if (bVarMo27668e3 != null) {
                                    bVarMo27668e3.mo27694k(cVar3);
                                    this.f27233i = bVarMo27668e3.m30023o();
                                }
                                this.f27229c |= 8;
                            } else if (iM35554J != 42) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                c.b bVarMo27668e4 = (this.f27229c & 16) == 16 ? this.f27234n.mo27668e() : null;
                                c cVar4 = (c) c8292e.m35575t(c.f27216o, c8294g);
                                this.f27234n = cVar4;
                                if (bVarMo27668e4 != null) {
                                    bVarMo27668e4.mo27694k(cVar4);
                                    this.f27234n = bVarMo27668e4.m30023o();
                                }
                                this.f27229c |= 16;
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
                        this.f27228b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f27228b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: i9.a$d$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f27237b;

            /* JADX INFO: renamed from: c */
            private b f27238c = b.m29986w();

            /* JADX INFO: renamed from: d */
            private c f27239d = c.m30011w();

            /* JADX INFO: renamed from: e */
            private c f27240e = c.m30011w();

            /* JADX INFO: renamed from: f */
            private c f27241f = c.m30011w();

            /* JADX INFO: renamed from: i */
            private c f27242i = c.m30011w();

            private b() {
                m30055r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static b m30054q() {
                return new b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public d build() {
                d dVarM30057o = m30057o();
                if (dVarM30057o.mo27667d()) {
                    return dVarM30057o;
                }
                throw AbstractC8288a.a.m35499h(dVarM30057o);
            }

            /* JADX INFO: renamed from: o */
            public d m30057o() {
                d dVar = new d(this);
                int i10 = this.f27237b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                dVar.f27230d = this.f27238c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                dVar.f27231e = this.f27239d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                dVar.f27232f = this.f27240e;
                if ((i10 & 8) == 8) {
                    i11 |= 8;
                }
                dVar.f27233i = this.f27241f;
                if ((i10 & 16) == 16) {
                    i11 |= 16;
                }
                dVar.f27234n = this.f27242i;
                dVar.f27229c = i11;
                return dVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public b clone() {
                return m30054q().mo27694k(m30057o());
            }

            /* JADX INFO: renamed from: s */
            public b m30059s(c cVar) {
                if ((this.f27237b & 16) != 16 || this.f27242i == c.m30011w()) {
                    this.f27242i = cVar;
                } else {
                    this.f27242i = c.m30006D(this.f27242i).mo27694k(cVar).m30023o();
                }
                this.f27237b |= 16;
                return this;
            }

            /* JADX INFO: renamed from: t */
            public b m30060t(b bVar) {
                if ((this.f27237b & 1) != 1 || this.f27238c == b.m29986w()) {
                    this.f27238c = bVar;
                } else {
                    this.f27238c = b.m29981D(this.f27238c).mo27694k(bVar).m29998o();
                }
                this.f27237b |= 1;
                return this;
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
            public b mo27694k(d dVar) {
                if (dVar == d.m30039z()) {
                    return this;
                }
                if (dVar.m30046G()) {
                    m30060t(dVar.m30041B());
                }
                if (dVar.m30049J()) {
                    m30065y(dVar.m30044E());
                }
                if (dVar.m30047H()) {
                    m30063w(dVar.m30042C());
                }
                if (dVar.m30048I()) {
                    m30064x(dVar.m30043D());
                }
                if (dVar.m30045F()) {
                    m30059s(dVar.m30040A());
                }
                m35702l(m35701j().m35519b(dVar.f27228b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
            public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                d dVar = null;
                try {
                    try {
                        d dVar2 = (d) d.f27227r.mo27673c(c8292e, c8294g);
                        if (dVar2 != null) {
                            mo27694k(dVar2);
                        }
                        return this;
                    } catch (C8298k e10) {
                        d dVar3 = (d) e10.m35736a();
                        try {
                            throw e10;
                        } catch (Throwable th) {
                            th = th;
                            dVar = dVar3;
                            if (dVar != null) {
                                mo27694k(dVar);
                            }
                            throw th;
                        }
                    }
                } catch (Throwable th2) {
                    th = th2;
                    if (dVar != null) {
                        mo27694k(dVar);
                    }
                    throw th;
                }
            }

            /* JADX INFO: renamed from: w */
            public b m30063w(c cVar) {
                if ((this.f27237b & 4) != 4 || this.f27240e == c.m30011w()) {
                    this.f27240e = cVar;
                } else {
                    this.f27240e = c.m30006D(this.f27240e).mo27694k(cVar).m30023o();
                }
                this.f27237b |= 4;
                return this;
            }

            /* JADX INFO: renamed from: x */
            public b m30064x(c cVar) {
                if ((this.f27237b & 8) != 8 || this.f27241f == c.m30011w()) {
                    this.f27241f = cVar;
                } else {
                    this.f27241f = c.m30006D(this.f27241f).mo27694k(cVar).m30023o();
                }
                this.f27237b |= 8;
                return this;
            }

            /* JADX INFO: renamed from: y */
            public b m30065y(c cVar) {
                if ((this.f27237b & 2) != 2 || this.f27239d == c.m30011w()) {
                    this.f27239d = cVar;
                } else {
                    this.f27239d = c.m30006D(this.f27239d).mo27694k(cVar).m30023o();
                }
                this.f27237b |= 2;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m30055r() {
            }
        }
    }
}
