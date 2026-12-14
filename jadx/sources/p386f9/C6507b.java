package p386f9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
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

/* JADX INFO: renamed from: f9.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6507b extends AbstractC8296i implements InterfaceC8304q {

    /* JADX INFO: renamed from: n */
    private static final C6507b f25151n;

    /* JADX INFO: renamed from: o */
    public static InterfaceC8305r f25152o = new a();

    /* JADX INFO: renamed from: b */
    private final AbstractC8291d f25153b;

    /* JADX INFO: renamed from: c */
    private int f25154c;

    /* JADX INFO: renamed from: d */
    private int f25155d;

    /* JADX INFO: renamed from: e */
    private List f25156e;

    /* JADX INFO: renamed from: f */
    private byte f25157f;

    /* JADX INFO: renamed from: i */
    private int f25158i;

    /* JADX INFO: renamed from: f9.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6507b mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6507b(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: n */
        private static final b f25159n;

        /* JADX INFO: renamed from: o */
        public static InterfaceC8305r f25160o = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f25161b;

        /* JADX INFO: renamed from: c */
        private int f25162c;

        /* JADX INFO: renamed from: d */
        private int f25163d;

        /* JADX INFO: renamed from: e */
        private c f25164e;

        /* JADX INFO: renamed from: f */
        private byte f25165f;

        /* JADX INFO: renamed from: i */
        private int f25166i;

        /* JADX INFO: renamed from: f9.b$b$a */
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
            f25159n = bVar;
            bVar.m27675B();
        }

        /* JADX INFO: renamed from: B */
        private void m27675B() {
            this.f25163d = 0;
            this.f25164e = c.m27708M();
        }

        /* JADX INFO: renamed from: C */
        public static C9600b m27676C() {
            return C9600b.m27691q();
        }

        /* JADX INFO: renamed from: D */
        public static C9600b m27677D(b bVar) {
            return m27676C().mo27694k(bVar);
        }

        /* JADX INFO: renamed from: w */
        public static b m27682w() {
            return f25159n;
        }

        /* JADX INFO: renamed from: A */
        public boolean m27683A() {
            return (this.f25162c & 2) == 2;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public C9600b mo27665b() {
            return m27676C();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: F, reason: merged with bridge method [inline-methods] */
        public C9600b mo27668e() {
            return m27677D(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f25166i;
            if (i10 != -1) {
                return i10;
            }
            int iM35604o = (this.f25162c & 1) == 1 ? C8293f.m35604o(1, this.f25163d) : 0;
            if ((this.f25162c & 2) == 2) {
                iM35604o += C8293f.m35607r(2, this.f25164e);
            }
            int size = iM35604o + this.f25161b.size();
            this.f25166i = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f25165f;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!m27688z()) {
                this.f25165f = (byte) 0;
                return false;
            }
            if (!m27683A()) {
                this.f25165f = (byte) 0;
                return false;
            }
            if (m27687y().mo27667d()) {
                this.f25165f = (byte) 1;
                return true;
            }
            this.f25165f = (byte) 0;
            return false;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f25162c & 1) == 1) {
                c8293f.m35632Z(1, this.f25163d);
            }
            if ((this.f25162c & 2) == 2) {
                c8293f.m35635c0(2, this.f25164e);
            }
            c8293f.m35640h0(this.f25161b);
        }

        /* JADX INFO: renamed from: x */
        public int m27686x() {
            return this.f25163d;
        }

        /* JADX INFO: renamed from: y */
        public c m27687y() {
            return this.f25164e;
        }

        /* JADX INFO: renamed from: z */
        public boolean m27688z() {
            return (this.f25162c & 1) == 1;
        }

        /* JADX INFO: renamed from: f9.b$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class c extends AbstractC8296i implements InterfaceC8304q {

            /* JADX INFO: renamed from: w */
            private static final c f25170w;

            /* JADX INFO: renamed from: x */
            public static InterfaceC8305r f25171x = new a();

            /* JADX INFO: renamed from: b */
            private final AbstractC8291d f25172b;

            /* JADX INFO: renamed from: c */
            private int f25173c;

            /* JADX INFO: renamed from: d */
            private EnumC9602c f25174d;

            /* JADX INFO: renamed from: e */
            private long f25175e;

            /* JADX INFO: renamed from: f */
            private float f25176f;

            /* JADX INFO: renamed from: i */
            private double f25177i;

            /* JADX INFO: renamed from: n */
            private int f25178n;

            /* JADX INFO: renamed from: o */
            private int f25179o;

            /* JADX INFO: renamed from: p */
            private int f25180p;

            /* JADX INFO: renamed from: q */
            private C6507b f25181q;

            /* JADX INFO: renamed from: r */
            private List f25182r;

            /* JADX INFO: renamed from: s */
            private int f25183s;

            /* JADX INFO: renamed from: t */
            private int f25184t;

            /* JADX INFO: renamed from: u */
            private byte f25185u;

            /* JADX INFO: renamed from: v */
            private int f25186v;

            /* JADX INFO: renamed from: f9.b$b$c$a */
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

            /* JADX INFO: renamed from: f9.b$b$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public enum EnumC9602c implements AbstractC8297j.a {
                BYTE(0, 0),
                CHAR(1, 1),
                SHORT(2, 2),
                INT(3, 3),
                LONG(4, 4),
                FLOAT(5, 5),
                DOUBLE(6, 6),
                BOOLEAN(7, 7),
                STRING(8, 8),
                CLASS(9, 9),
                ENUM(10, 10),
                ANNOTATION(11, 11),
                ARRAY(12, 12);


                /* JADX INFO: renamed from: u */
                private static AbstractC8297j.b f25212u = new a();

                /* JADX INFO: renamed from: a */
                private final int f25214a;

                /* JADX INFO: renamed from: f9.b$b$c$c$a */
                /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
                static class a implements AbstractC8297j.b {
                    a() {
                    }

                    @Override // p474m9.AbstractC8297j.b
                    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                    public EnumC9602c mo27766a(int i10) {
                        return EnumC9602c.m27765a(i10);
                    }
                }

                EnumC9602c(int i10, int i11) {
                    this.f25214a = i11;
                }

                /* JADX INFO: renamed from: a */
                public static EnumC9602c m27765a(int i10) {
                    switch (i10) {
                        case 0:
                            return BYTE;
                        case 1:
                            return CHAR;
                        case 2:
                            return SHORT;
                        case 3:
                            return INT;
                        case 4:
                            return LONG;
                        case 5:
                            return FLOAT;
                        case 6:
                            return DOUBLE;
                        case 7:
                            return BOOLEAN;
                        case 8:
                            return STRING;
                        case 9:
                            return CLASS;
                        case 10:
                            return ENUM;
                        case 11:
                            return ANNOTATION;
                        case 12:
                            return ARRAY;
                        default:
                            return null;
                    }
                }

                @Override // p474m9.AbstractC8297j.a
                public final int getNumber() {
                    return this.f25214a;
                }
            }

            static {
                c cVar = new c(true);
                f25170w = cVar;
                cVar.m27709e0();
            }

            /* JADX INFO: renamed from: M */
            public static c m27708M() {
                return f25170w;
            }

            /* JADX INFO: renamed from: e0 */
            private void m27709e0() {
                this.f25174d = EnumC9602c.BYTE;
                this.f25175e = 0L;
                this.f25176f = 0.0f;
                this.f25177i = 0.0d;
                this.f25178n = 0;
                this.f25179o = 0;
                this.f25180p = 0;
                this.f25181q = C6507b.m27652A();
                this.f25182r = Collections.EMPTY_LIST;
                this.f25183s = 0;
                this.f25184t = 0;
            }

            /* JADX INFO: renamed from: f0 */
            public static C9601b m27710f0() {
                return C9601b.m27747q();
            }

            /* JADX INFO: renamed from: g0 */
            public static C9601b m27711g0(c cVar) {
                return m27710f0().mo27694k(cVar);
            }

            /* JADX INFO: renamed from: G */
            public C6507b m27720G() {
                return this.f25181q;
            }

            /* JADX INFO: renamed from: H */
            public int m27721H() {
                return this.f25183s;
            }

            /* JADX INFO: renamed from: I */
            public c m27722I(int i10) {
                return (c) this.f25182r.get(i10);
            }

            /* JADX INFO: renamed from: J */
            public int m27723J() {
                return this.f25182r.size();
            }

            /* JADX INFO: renamed from: K */
            public List m27724K() {
                return this.f25182r;
            }

            /* JADX INFO: renamed from: L */
            public int m27725L() {
                return this.f25179o;
            }

            /* JADX INFO: renamed from: N */
            public double m27726N() {
                return this.f25177i;
            }

            /* JADX INFO: renamed from: O */
            public int m27727O() {
                return this.f25180p;
            }

            /* JADX INFO: renamed from: P */
            public int m27728P() {
                return this.f25184t;
            }

            /* JADX INFO: renamed from: Q */
            public float m27729Q() {
                return this.f25176f;
            }

            /* JADX INFO: renamed from: R */
            public long m27730R() {
                return this.f25175e;
            }

            /* JADX INFO: renamed from: S */
            public int m27731S() {
                return this.f25178n;
            }

            /* JADX INFO: renamed from: T */
            public EnumC9602c m27732T() {
                return this.f25174d;
            }

            /* JADX INFO: renamed from: U */
            public boolean m27733U() {
                return (this.f25173c & 128) == 128;
            }

            /* JADX INFO: renamed from: V */
            public boolean m27734V() {
                return (this.f25173c & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256;
            }

            /* JADX INFO: renamed from: W */
            public boolean m27735W() {
                return (this.f25173c & 32) == 32;
            }

            /* JADX INFO: renamed from: X */
            public boolean m27736X() {
                return (this.f25173c & 8) == 8;
            }

            /* JADX INFO: renamed from: Y */
            public boolean m27737Y() {
                return (this.f25173c & 64) == 64;
            }

            /* JADX INFO: renamed from: Z */
            public boolean m27738Z() {
                return (this.f25173c & UserVerificationMethods.USER_VERIFY_NONE) == 512;
            }

            /* JADX INFO: renamed from: a0 */
            public boolean m27739a0() {
                return (this.f25173c & 4) == 4;
            }

            /* JADX INFO: renamed from: b0 */
            public boolean m27740b0() {
                return (this.f25173c & 2) == 2;
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: c */
            public int mo27666c() {
                int i10 = this.f25186v;
                if (i10 != -1) {
                    return i10;
                }
                int iM35597h = (this.f25173c & 1) == 1 ? C8293f.m35597h(1, this.f25174d.getNumber()) : 0;
                if ((this.f25173c & 2) == 2) {
                    iM35597h += C8293f.m35615z(2, this.f25175e);
                }
                if ((this.f25173c & 4) == 4) {
                    iM35597h += C8293f.m35601l(3, this.f25176f);
                }
                if ((this.f25173c & 8) == 8) {
                    iM35597h += C8293f.m35595f(4, this.f25177i);
                }
                if ((this.f25173c & 16) == 16) {
                    iM35597h += C8293f.m35604o(5, this.f25178n);
                }
                if ((this.f25173c & 32) == 32) {
                    iM35597h += C8293f.m35604o(6, this.f25179o);
                }
                if ((this.f25173c & 64) == 64) {
                    iM35597h += C8293f.m35604o(7, this.f25180p);
                }
                if ((this.f25173c & 128) == 128) {
                    iM35597h += C8293f.m35607r(8, this.f25181q);
                }
                for (int i11 = 0; i11 < this.f25182r.size(); i11++) {
                    iM35597h += C8293f.m35607r(9, (InterfaceC8303p) this.f25182r.get(i11));
                }
                if ((this.f25173c & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                    iM35597h += C8293f.m35604o(10, this.f25184t);
                }
                if ((this.f25173c & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                    iM35597h += C8293f.m35604o(11, this.f25183s);
                }
                int size = iM35597h + this.f25172b.size();
                this.f25186v = size;
                return size;
            }

            /* JADX INFO: renamed from: c0 */
            public boolean m27741c0() {
                return (this.f25173c & 16) == 16;
            }

            @Override // p474m9.InterfaceC8304q
            /* JADX INFO: renamed from: d */
            public final boolean mo27667d() {
                byte b10 = this.f25185u;
                if (b10 == 1) {
                    return true;
                }
                if (b10 == 0) {
                    return false;
                }
                if (m27733U() && !m27720G().mo27667d()) {
                    this.f25185u = (byte) 0;
                    return false;
                }
                for (int i10 = 0; i10 < m27723J(); i10++) {
                    if (!m27722I(i10).mo27667d()) {
                        this.f25185u = (byte) 0;
                        return false;
                    }
                }
                this.f25185u = (byte) 1;
                return true;
            }

            /* JADX INFO: renamed from: d0 */
            public boolean m27742d0() {
                return (this.f25173c & 1) == 1;
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: f */
            public void mo27669f(C8293f c8293f) throws IOException {
                mo27666c();
                if ((this.f25173c & 1) == 1) {
                    c8293f.m35624R(1, this.f25174d.getNumber());
                }
                if ((this.f25173c & 2) == 2) {
                    c8293f.m35651s0(2, this.f25175e);
                }
                if ((this.f25173c & 4) == 4) {
                    c8293f.m35628V(3, this.f25176f);
                }
                if ((this.f25173c & 8) == 8) {
                    c8293f.m35622P(4, this.f25177i);
                }
                if ((this.f25173c & 16) == 16) {
                    c8293f.m35632Z(5, this.f25178n);
                }
                if ((this.f25173c & 32) == 32) {
                    c8293f.m35632Z(6, this.f25179o);
                }
                if ((this.f25173c & 64) == 64) {
                    c8293f.m35632Z(7, this.f25180p);
                }
                if ((this.f25173c & 128) == 128) {
                    c8293f.m35635c0(8, this.f25181q);
                }
                for (int i10 = 0; i10 < this.f25182r.size(); i10++) {
                    c8293f.m35635c0(9, (InterfaceC8303p) this.f25182r.get(i10));
                }
                if ((this.f25173c & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                    c8293f.m35632Z(10, this.f25184t);
                }
                if ((this.f25173c & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                    c8293f.m35632Z(11, this.f25183s);
                }
                c8293f.m35640h0(this.f25172b);
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: h0, reason: merged with bridge method [inline-methods] */
            public C9601b mo27665b() {
                return m27710f0();
            }

            @Override // p474m9.InterfaceC8303p
            /* JADX INFO: renamed from: i0, reason: merged with bridge method [inline-methods] */
            public C9601b mo27668e() {
                return m27711g0(this);
            }

            private c(AbstractC8296i.b bVar) {
                super(bVar);
                this.f25185u = (byte) -1;
                this.f25186v = -1;
                this.f25172b = bVar.m35701j();
            }

            private c(boolean z10) {
                this.f25185u = (byte) -1;
                this.f25186v = -1;
                this.f25172b = AbstractC8291d.f31375a;
            }

            private c(C8292e c8292e, C8294g c8294g) {
                this.f25185u = (byte) -1;
                this.f25186v = -1;
                m27709e0();
                AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
                C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
                boolean z10 = false;
                char c10 = 0;
                while (!z10) {
                    try {
                        try {
                            int iM35554J = c8292e.m35554J();
                            switch (iM35554J) {
                                case 0:
                                    break;
                                case 8:
                                    int iM35568m = c8292e.m35568m();
                                    EnumC9602c enumC9602cM27765a = EnumC9602c.m27765a(iM35568m);
                                    if (enumC9602cM27765a == null) {
                                        c8293fM35588I.m35646n0(iM35554J);
                                        c8293fM35588I.m35646n0(iM35568m);
                                    } else {
                                        this.f25173c |= 1;
                                        this.f25174d = enumC9602cM27765a;
                                        continue;
                                    }
                                    break;
                                case 16:
                                    this.f25173c |= 2;
                                    this.f25175e = c8292e.m35551G();
                                    continue;
                                case 29:
                                    this.f25173c |= 4;
                                    this.f25176f = c8292e.m35571p();
                                    continue;
                                case 33:
                                    this.f25173c |= 8;
                                    this.f25177i = c8292e.m35567l();
                                    continue;
                                case RequestError.NETWORK_FAILURE /* 40 */:
                                    this.f25173c |= 16;
                                    this.f25178n = c8292e.m35573r();
                                    continue;
                                case 48:
                                    this.f25173c |= 32;
                                    this.f25179o = c8292e.m35573r();
                                    continue;
                                case 56:
                                    this.f25173c |= 64;
                                    this.f25180p = c8292e.m35573r();
                                    continue;
                                case 66:
                                    c cVarMo27668e = (this.f25173c & 128) == 128 ? this.f25181q.mo27668e() : null;
                                    C6507b c6507b = (C6507b) c8292e.m35575t(C6507b.f25152o, c8294g);
                                    this.f25181q = c6507b;
                                    if (cVarMo27668e != null) {
                                        cVarMo27668e.mo27694k(c6507b);
                                        this.f25181q = cVarMo27668e.m27773o();
                                    }
                                    this.f25173c |= 128;
                                    continue;
                                case 74:
                                    if ((c10 & 256) != 256) {
                                        this.f25182r = new ArrayList();
                                        c10 = 256;
                                    }
                                    this.f25182r.add(c8292e.m35575t(f25171x, c8294g));
                                    continue;
                                case 80:
                                    this.f25173c |= UserVerificationMethods.USER_VERIFY_NONE;
                                    this.f25184t = c8292e.m35573r();
                                    continue;
                                case 88:
                                    this.f25173c |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                    this.f25183s = c8292e.m35573r();
                                    continue;
                                default:
                                    if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                        break;
                                    }
                                    break;
                            }
                            z10 = true;
                        } catch (C8298k e10) {
                            throw e10.m35737i(this);
                        } catch (IOException e11) {
                            throw new C8298k(e11.getMessage()).m35737i(this);
                        }
                    } catch (Throwable th) {
                        if ((c10 & 256) == 256) {
                            this.f25182r = Collections.unmodifiableList(this.f25182r);
                        }
                        try {
                            c8293fM35588I.m35616H();
                        } catch (IOException unused) {
                        } finally {
                            this.f25172b = bVarM35518q.m35535i();
                        }
                        mo35699m();
                        throw th;
                    }
                }
                if ((c10 & 256) == 256) {
                    this.f25182r = Collections.unmodifiableList(this.f25182r);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused2) {
                } finally {
                    this.f25172b = bVarM35518q.m35535i();
                }
                mo35699m();
            }

            /* JADX INFO: renamed from: f9.b$b$c$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            public static final class C9601b extends AbstractC8296i.b implements InterfaceC8304q {

                /* JADX INFO: renamed from: b */
                private int f25187b;

                /* JADX INFO: renamed from: d */
                private long f25189d;

                /* JADX INFO: renamed from: e */
                private float f25190e;

                /* JADX INFO: renamed from: f */
                private double f25191f;

                /* JADX INFO: renamed from: i */
                private int f25192i;

                /* JADX INFO: renamed from: n */
                private int f25193n;

                /* JADX INFO: renamed from: o */
                private int f25194o;

                /* JADX INFO: renamed from: r */
                private int f25197r;

                /* JADX INFO: renamed from: s */
                private int f25198s;

                /* JADX INFO: renamed from: c */
                private EnumC9602c f25188c = EnumC9602c.BYTE;

                /* JADX INFO: renamed from: p */
                private C6507b f25195p = C6507b.m27652A();

                /* JADX INFO: renamed from: q */
                private List f25196q = Collections.EMPTY_LIST;

                private C9601b() {
                    m27749s();
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: q */
                public static C9601b m27747q() {
                    return new C9601b();
                }

                /* JADX INFO: renamed from: r */
                private void m27748r() {
                    if ((this.f25187b & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                        this.f25196q = new ArrayList(this.f25196q);
                        this.f25187b |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    }
                }

                /* JADX INFO: renamed from: A */
                public C9601b m27750A(int i10) {
                    this.f25187b |= UserVerificationMethods.USER_VERIFY_ALL;
                    this.f25198s = i10;
                    return this;
                }

                /* JADX INFO: renamed from: B */
                public C9601b m27751B(float f10) {
                    this.f25187b |= 4;
                    this.f25190e = f10;
                    return this;
                }

                /* JADX INFO: renamed from: C */
                public C9601b m27752C(long j10) {
                    this.f25187b |= 2;
                    this.f25189d = j10;
                    return this;
                }

                /* JADX INFO: renamed from: D */
                public C9601b m27753D(int i10) {
                    this.f25187b |= 16;
                    this.f25192i = i10;
                    return this;
                }

                /* JADX INFO: renamed from: E */
                public C9601b m27754E(EnumC9602c enumC9602c) {
                    enumC9602c.getClass();
                    this.f25187b |= 1;
                    this.f25188c = enumC9602c;
                    return this;
                }

                @Override // p474m9.InterfaceC8303p.a
                /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
                public c build() {
                    c cVarM27756o = m27756o();
                    if (cVarM27756o.mo27667d()) {
                        return cVarM27756o;
                    }
                    throw AbstractC8288a.a.m35499h(cVarM27756o);
                }

                /* JADX INFO: renamed from: o */
                public c m27756o() {
                    c cVar = new c(this);
                    int i10 = this.f25187b;
                    int i11 = (i10 & 1) != 1 ? 0 : 1;
                    cVar.f25174d = this.f25188c;
                    if ((i10 & 2) == 2) {
                        i11 |= 2;
                    }
                    cVar.f25175e = this.f25189d;
                    if ((i10 & 4) == 4) {
                        i11 |= 4;
                    }
                    cVar.f25176f = this.f25190e;
                    if ((i10 & 8) == 8) {
                        i11 |= 8;
                    }
                    cVar.f25177i = this.f25191f;
                    if ((i10 & 16) == 16) {
                        i11 |= 16;
                    }
                    cVar.f25178n = this.f25192i;
                    if ((i10 & 32) == 32) {
                        i11 |= 32;
                    }
                    cVar.f25179o = this.f25193n;
                    if ((i10 & 64) == 64) {
                        i11 |= 64;
                    }
                    cVar.f25180p = this.f25194o;
                    if ((i10 & 128) == 128) {
                        i11 |= 128;
                    }
                    cVar.f25181q = this.f25195p;
                    if ((this.f25187b & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                        this.f25196q = Collections.unmodifiableList(this.f25196q);
                        this.f25187b &= -257;
                    }
                    cVar.f25182r = this.f25196q;
                    if ((i10 & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                        i11 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                    }
                    cVar.f25183s = this.f25197r;
                    if ((i10 & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                        i11 |= UserVerificationMethods.USER_VERIFY_NONE;
                    }
                    cVar.f25184t = this.f25198s;
                    cVar.f25173c = i11;
                    return cVar;
                }

                /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
                public C9601b clone() {
                    return m27747q().mo27694k(m27756o());
                }

                /* JADX INFO: renamed from: t */
                public C9601b m27758t(C6507b c6507b) {
                    if ((this.f25187b & 128) != 128 || this.f25195p == C6507b.m27652A()) {
                        this.f25195p = c6507b;
                    } else {
                        this.f25195p = C6507b.m27655F(this.f25195p).mo27694k(c6507b).m27773o();
                    }
                    this.f25187b |= 128;
                    return this;
                }

                @Override // p474m9.AbstractC8296i.b
                /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
                public C9601b mo27694k(c cVar) {
                    if (cVar == c.m27708M()) {
                        return this;
                    }
                    if (cVar.m27742d0()) {
                        m27754E(cVar.m27732T());
                    }
                    if (cVar.m27740b0()) {
                        m27752C(cVar.m27730R());
                    }
                    if (cVar.m27739a0()) {
                        m27751B(cVar.m27729Q());
                    }
                    if (cVar.m27736X()) {
                        m27763y(cVar.m27726N());
                    }
                    if (cVar.m27741c0()) {
                        m27753D(cVar.m27731S());
                    }
                    if (cVar.m27735W()) {
                        m27762x(cVar.m27725L());
                    }
                    if (cVar.m27737Y()) {
                        m27764z(cVar.m27727O());
                    }
                    if (cVar.m27733U()) {
                        m27758t(cVar.m27720G());
                    }
                    if (!cVar.f25182r.isEmpty()) {
                        if (this.f25196q.isEmpty()) {
                            this.f25196q = cVar.f25182r;
                            this.f25187b &= -257;
                        } else {
                            m27748r();
                            this.f25196q.addAll(cVar.f25182r);
                        }
                    }
                    if (cVar.m27734V()) {
                        m27761w(cVar.m27721H());
                    }
                    if (cVar.m27738Z()) {
                        m27750A(cVar.m27728P());
                    }
                    m35702l(m35701j().m35519b(cVar.f25172b));
                    return this;
                }

                /* JADX WARN: Code duplicated, block: B:15:0x001d  */
                @Override // p474m9.InterfaceC8303p.a
                /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
                public C9601b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                    c cVar = null;
                    try {
                        try {
                            c cVar2 = (c) c.f25171x.mo27673c(c8292e, c8294g);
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
                public C9601b m27761w(int i10) {
                    this.f25187b |= UserVerificationMethods.USER_VERIFY_NONE;
                    this.f25197r = i10;
                    return this;
                }

                /* JADX INFO: renamed from: x */
                public C9601b m27762x(int i10) {
                    this.f25187b |= 32;
                    this.f25193n = i10;
                    return this;
                }

                /* JADX INFO: renamed from: y */
                public C9601b m27763y(double d10) {
                    this.f25187b |= 8;
                    this.f25191f = d10;
                    return this;
                }

                /* JADX INFO: renamed from: z */
                public C9601b m27764z(int i10) {
                    this.f25187b |= 64;
                    this.f25194o = i10;
                    return this;
                }

                /* JADX INFO: renamed from: s */
                private void m27749s() {
                }
            }
        }

        private b(AbstractC8296i.b bVar) {
            super(bVar);
            this.f25165f = (byte) -1;
            this.f25166i = -1;
            this.f25161b = bVar.m35701j();
        }

        private b(boolean z10) {
            this.f25165f = (byte) -1;
            this.f25166i = -1;
            this.f25161b = AbstractC8291d.f31375a;
        }

        private b(C8292e c8292e, C8294g c8294g) {
            this.f25165f = (byte) -1;
            this.f25166i = -1;
            m27675B();
            AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
            C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
            boolean z10 = false;
            while (!z10) {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        if (iM35554J != 0) {
                            if (iM35554J == 8) {
                                this.f25162c |= 1;
                                this.f25163d = c8292e.m35573r();
                            } else if (iM35554J != 18) {
                                if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                }
                            } else {
                                c.C9601b c9601bMo27668e = (this.f25162c & 2) == 2 ? this.f25164e.mo27668e() : null;
                                c cVar = (c) c8292e.m35575t(c.f25171x, c8294g);
                                this.f25164e = cVar;
                                if (c9601bMo27668e != null) {
                                    c9601bMo27668e.mo27694k(cVar);
                                    this.f25164e = c9601bMo27668e.m27756o();
                                }
                                this.f25162c |= 2;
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
                        this.f25161b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f25161b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: f9.b$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9600b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f25167b;

            /* JADX INFO: renamed from: c */
            private int f25168c;

            /* JADX INFO: renamed from: d */
            private c f25169d = c.m27708M();

            private C9600b() {
                m27692r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static C9600b m27691q() {
                return new C9600b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM27696o = m27696o();
                if (bVarM27696o.mo27667d()) {
                    return bVarM27696o;
                }
                throw AbstractC8288a.a.m35499h(bVarM27696o);
            }

            /* JADX INFO: renamed from: o */
            public b m27696o() {
                b bVar = new b(this);
                int i10 = this.f25167b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f25163d = this.f25168c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f25164e = this.f25169d;
                bVar.f25162c = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C9600b clone() {
                return m27691q().mo27694k(m27696o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C9600b mo27694k(b bVar) {
                if (bVar == b.m27682w()) {
                    return this;
                }
                if (bVar.m27688z()) {
                    m27701v(bVar.m27686x());
                }
                if (bVar.m27683A()) {
                    m27700u(bVar.m27687y());
                }
                m35702l(m35701j().m35519b(bVar.f25161b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C9600b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVar2 = (b) b.f25160o.mo27673c(c8292e, c8294g);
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
            public C9600b m27700u(c cVar) {
                if ((this.f25167b & 2) != 2 || this.f25169d == c.m27708M()) {
                    this.f25169d = cVar;
                } else {
                    this.f25169d = c.m27711g0(this.f25169d).mo27694k(cVar).m27756o();
                }
                this.f25167b |= 2;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public C9600b m27701v(int i10) {
                this.f25167b |= 1;
                this.f25168c = i10;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m27692r() {
            }
        }
    }

    static {
        C6507b c6507b = new C6507b(true);
        f25151n = c6507b;
        c6507b.m27653D();
    }

    /* JADX INFO: renamed from: A */
    public static C6507b m27652A() {
        return f25151n;
    }

    /* JADX INFO: renamed from: D */
    private void m27653D() {
        this.f25155d = 0;
        this.f25156e = Collections.EMPTY_LIST;
    }

    /* JADX INFO: renamed from: E */
    public static c m27654E() {
        return c.m27769q();
    }

    /* JADX INFO: renamed from: F */
    public static c m27655F(C6507b c6507b) {
        return m27654E().mo27694k(c6507b);
    }

    /* JADX INFO: renamed from: B */
    public int m27661B() {
        return this.f25155d;
    }

    /* JADX INFO: renamed from: C */
    public boolean m27662C() {
        return (this.f25154c & 1) == 1;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: G, reason: merged with bridge method [inline-methods] */
    public c mo27665b() {
        return m27654E();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
    public c mo27668e() {
        return m27655F(this);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25158i;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25154c & 1) == 1 ? C8293f.m35604o(1, this.f25155d) : 0;
        for (int i11 = 0; i11 < this.f25156e.size(); i11++) {
            iM35604o += C8293f.m35607r(2, (InterfaceC8303p) this.f25156e.get(i11));
        }
        int size = iM35604o + this.f25153b.size();
        this.f25158i = size;
        return size;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25157f;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27662C()) {
            this.f25157f = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27671y(); i10++) {
            if (!m27670x(i10).mo27667d()) {
                this.f25157f = (byte) 0;
                return false;
            }
        }
        this.f25157f = (byte) 1;
        return true;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        if ((this.f25154c & 1) == 1) {
            c8293f.m35632Z(1, this.f25155d);
        }
        for (int i10 = 0; i10 < this.f25156e.size(); i10++) {
            c8293f.m35635c0(2, (InterfaceC8303p) this.f25156e.get(i10));
        }
        c8293f.m35640h0(this.f25153b);
    }

    /* JADX INFO: renamed from: x */
    public b m27670x(int i10) {
        return (b) this.f25156e.get(i10);
    }

    /* JADX INFO: renamed from: y */
    public int m27671y() {
        return this.f25156e.size();
    }

    /* JADX INFO: renamed from: z */
    public List m27672z() {
        return this.f25156e;
    }

    private C6507b(AbstractC8296i.b bVar) {
        super(bVar);
        this.f25157f = (byte) -1;
        this.f25158i = -1;
        this.f25153b = bVar.m35701j();
    }

    private C6507b(boolean z10) {
        this.f25157f = (byte) -1;
        this.f25158i = -1;
        this.f25153b = AbstractC8291d.f31375a;
    }

    private C6507b(C8292e c8292e, C8294g c8294g) {
        this.f25157f = (byte) -1;
        this.f25158i = -1;
        m27653D();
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
                            this.f25154c |= 1;
                            this.f25155d = c8292e.m35573r();
                        } else if (iM35554J != 18) {
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                            }
                        } else {
                            if ((c10 & 2) != 2) {
                                this.f25156e = new ArrayList();
                                c10 = 2;
                            }
                            this.f25156e.add(c8292e.m35575t(b.f25160o, c8294g));
                        }
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((c10 & 2) == 2) {
                        this.f25156e = Collections.unmodifiableList(this.f25156e);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25153b = bVarM35518q.m35535i();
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
            this.f25156e = Collections.unmodifiableList(this.f25156e);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25153b = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.b$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8296i.b implements InterfaceC8304q {

        /* JADX INFO: renamed from: b */
        private int f25215b;

        /* JADX INFO: renamed from: c */
        private int f25216c;

        /* JADX INFO: renamed from: d */
        private List f25217d = Collections.EMPTY_LIST;

        private c() {
            m27771s();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: q */
        public static c m27769q() {
            return new c();
        }

        /* JADX INFO: renamed from: r */
        private void m27770r() {
            if ((this.f25215b & 2) != 2) {
                this.f25217d = new ArrayList(this.f25217d);
                this.f25215b |= 2;
            }
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
        public C6507b build() {
            C6507b c6507bM27773o = m27773o();
            if (c6507bM27773o.mo27667d()) {
                return c6507bM27773o;
            }
            throw AbstractC8288a.a.m35499h(c6507bM27773o);
        }

        /* JADX INFO: renamed from: o */
        public C6507b m27773o() {
            C6507b c6507b = new C6507b(this);
            int i10 = (this.f25215b & 1) != 1 ? 0 : 1;
            c6507b.f25155d = this.f25216c;
            if ((this.f25215b & 2) == 2) {
                this.f25217d = Collections.unmodifiableList(this.f25217d);
                this.f25215b &= -3;
            }
            c6507b.f25156e = this.f25217d;
            c6507b.f25154c = i10;
            return c6507b;
        }

        /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
        public c clone() {
            return m27769q().mo27694k(m27773o());
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public c mo27694k(C6507b c6507b) {
            if (c6507b == C6507b.m27652A()) {
                return this;
            }
            if (c6507b.m27662C()) {
                m27777v(c6507b.m27661B());
            }
            if (!c6507b.f25156e.isEmpty()) {
                if (this.f25217d.isEmpty()) {
                    this.f25217d = c6507b.f25156e;
                    this.f25215b &= -3;
                } else {
                    m27770r();
                    this.f25217d.addAll(c6507b.f25156e);
                }
            }
            m35702l(m35701j().m35519b(c6507b.f25153b));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: u, reason: merged with bridge method [inline-methods] */
        public c mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6507b c6507b = null;
            try {
                try {
                    C6507b c6507b2 = (C6507b) C6507b.f25152o.mo27673c(c8292e, c8294g);
                    if (c6507b2 != null) {
                        mo27694k(c6507b2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6507b c6507b3 = (C6507b) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6507b = c6507b3;
                        if (c6507b != null) {
                            mo27694k(c6507b);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6507b != null) {
                    mo27694k(c6507b);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: v */
        public c m27777v(int i10) {
            this.f25215b |= 1;
            this.f25216c = i10;
            return this;
        }

        /* JADX INFO: renamed from: s */
        private void m27771s() {
        }
    }
}
