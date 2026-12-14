package p386f9;

import com.google.android.gms.common.ConnectionResult;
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

/* JADX INFO: renamed from: f9.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6523r extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: A */
    private static final C6523r f25545A;

    /* JADX INFO: renamed from: B */
    public static InterfaceC8305r f25546B = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25547c;

    /* JADX INFO: renamed from: d */
    private int f25548d;

    /* JADX INFO: renamed from: e */
    private List f25549e;

    /* JADX INFO: renamed from: f */
    private boolean f25550f;

    /* JADX INFO: renamed from: i */
    private int f25551i;

    /* JADX INFO: renamed from: n */
    private C6523r f25552n;

    /* JADX INFO: renamed from: o */
    private int f25553o;

    /* JADX INFO: renamed from: p */
    private int f25554p;

    /* JADX INFO: renamed from: q */
    private int f25555q;

    /* JADX INFO: renamed from: r */
    private int f25556r;

    /* JADX INFO: renamed from: s */
    private int f25557s;

    /* JADX INFO: renamed from: t */
    private C6523r f25558t;

    /* JADX INFO: renamed from: u */
    private int f25559u;

    /* JADX INFO: renamed from: v */
    private C6523r f25560v;

    /* JADX INFO: renamed from: w */
    private int f25561w;

    /* JADX INFO: renamed from: x */
    private int f25562x;

    /* JADX INFO: renamed from: y */
    private byte f25563y;

    /* JADX INFO: renamed from: z */
    private int f25564z;

    /* JADX INFO: renamed from: f9.r$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6523r mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6523r(c8292e, c8294g);
        }
    }

    static {
        C6523r c6523r = new C6523r(true);
        f25545A = c6523r;
        c6523r.m28459x0();
    }

    /* JADX INFO: renamed from: Y */
    public static C6523r m28458Y() {
        return f25545A;
    }

    /* JADX INFO: renamed from: x0 */
    private void m28459x0() {
        this.f25549e = Collections.EMPTY_LIST;
        this.f25550f = false;
        this.f25551i = 0;
        this.f25552n = m28458Y();
        this.f25553o = 0;
        this.f25554p = 0;
        this.f25555q = 0;
        this.f25556r = 0;
        this.f25557s = 0;
        this.f25558t = m28458Y();
        this.f25559u = 0;
        this.f25560v = m28458Y();
        this.f25561w = 0;
        this.f25562x = 0;
    }

    /* JADX INFO: renamed from: y0 */
    public static c m28460y0() {
        return c.m28527u();
    }

    /* JADX INFO: renamed from: z0 */
    public static c m28461z0(C6523r c6523r) {
        return m28460y0().mo27694k(c6523r);
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: A0, reason: merged with bridge method [inline-methods] */
    public c mo27665b() {
        return m28460y0();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: B0, reason: merged with bridge method [inline-methods] */
    public c mo27668e() {
        return m28461z0(this);
    }

    /* JADX INFO: renamed from: S */
    public C6523r m28464S() {
        return this.f25560v;
    }

    /* JADX INFO: renamed from: T */
    public int m28465T() {
        return this.f25561w;
    }

    /* JADX INFO: renamed from: U */
    public b m28466U(int i10) {
        return (b) this.f25549e.get(i10);
    }

    /* JADX INFO: renamed from: V */
    public int m28467V() {
        return this.f25549e.size();
    }

    /* JADX INFO: renamed from: W */
    public List m28468W() {
        return this.f25549e;
    }

    /* JADX INFO: renamed from: X */
    public int m28469X() {
        return this.f25554p;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public C6523r mo27854a() {
        return f25545A;
    }

    /* JADX INFO: renamed from: a0 */
    public int m28471a0() {
        return this.f25562x;
    }

    /* JADX INFO: renamed from: b0 */
    public int m28472b0() {
        return this.f25551i;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25564z;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25548d & 4096) == 4096 ? C8293f.m35604o(1, this.f25562x) : 0;
        for (int i11 = 0; i11 < this.f25549e.size(); i11++) {
            iM35604o += C8293f.m35607r(2, (InterfaceC8303p) this.f25549e.get(i11));
        }
        if ((this.f25548d & 1) == 1) {
            iM35604o += C8293f.m35590a(3, this.f25550f);
        }
        if ((this.f25548d & 2) == 2) {
            iM35604o += C8293f.m35604o(4, this.f25551i);
        }
        if ((this.f25548d & 4) == 4) {
            iM35604o += C8293f.m35607r(5, this.f25552n);
        }
        if ((this.f25548d & 16) == 16) {
            iM35604o += C8293f.m35604o(6, this.f25554p);
        }
        if ((this.f25548d & 32) == 32) {
            iM35604o += C8293f.m35604o(7, this.f25555q);
        }
        if ((this.f25548d & 8) == 8) {
            iM35604o += C8293f.m35604o(8, this.f25553o);
        }
        if ((this.f25548d & 64) == 64) {
            iM35604o += C8293f.m35604o(9, this.f25556r);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            iM35604o += C8293f.m35607r(10, this.f25558t);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            iM35604o += C8293f.m35604o(11, this.f25559u);
        }
        if ((this.f25548d & 128) == 128) {
            iM35604o += C8293f.m35604o(12, this.f25557s);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
            iM35604o += C8293f.m35607r(13, this.f25560v);
        }
        if ((this.f25548d & 2048) == 2048) {
            iM35604o += C8293f.m35604o(14, this.f25561w);
        }
        int iM35710u = iM35604o + m35710u() + this.f25547c.size();
        this.f25564z = iM35710u;
        return iM35710u;
    }

    /* JADX INFO: renamed from: c0 */
    public C6523r m28473c0() {
        return this.f25552n;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25563y;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        for (int i10 = 0; i10 < m28467V(); i10++) {
            if (!m28466U(i10).mo27667d()) {
                this.f25563y = (byte) 0;
                return false;
            }
        }
        if (m28486p0() && !m28473c0().mo27667d()) {
            this.f25563y = (byte) 0;
            return false;
        }
        if (m28489s0() && !m28476f0().mo27667d()) {
            this.f25563y = (byte) 0;
            return false;
        }
        if (m28481k0() && !m28464S().mo27667d()) {
            this.f25563y = (byte) 0;
            return false;
        }
        if (m35709t()) {
            this.f25563y = (byte) 1;
            return true;
        }
        this.f25563y = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public int m28474d0() {
        return this.f25553o;
    }

    /* JADX INFO: renamed from: e0 */
    public boolean m28475e0() {
        return this.f25550f;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25548d & 4096) == 4096) {
            c8293f.m35632Z(1, this.f25562x);
        }
        for (int i10 = 0; i10 < this.f25549e.size(); i10++) {
            c8293f.m35635c0(2, (InterfaceC8303p) this.f25549e.get(i10));
        }
        if ((this.f25548d & 1) == 1) {
            c8293f.m35617K(3, this.f25550f);
        }
        if ((this.f25548d & 2) == 2) {
            c8293f.m35632Z(4, this.f25551i);
        }
        if ((this.f25548d & 4) == 4) {
            c8293f.m35635c0(5, this.f25552n);
        }
        if ((this.f25548d & 16) == 16) {
            c8293f.m35632Z(6, this.f25554p);
        }
        if ((this.f25548d & 32) == 32) {
            c8293f.m35632Z(7, this.f25555q);
        }
        if ((this.f25548d & 8) == 8) {
            c8293f.m35632Z(8, this.f25553o);
        }
        if ((this.f25548d & 64) == 64) {
            c8293f.m35632Z(9, this.f25556r);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            c8293f.m35635c0(10, this.f25558t);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            c8293f.m35632Z(11, this.f25559u);
        }
        if ((this.f25548d & 128) == 128) {
            c8293f.m35632Z(12, this.f25557s);
        }
        if ((this.f25548d & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
            c8293f.m35635c0(13, this.f25560v);
        }
        if ((this.f25548d & 2048) == 2048) {
            c8293f.m35632Z(14, this.f25561w);
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25547c);
    }

    /* JADX INFO: renamed from: f0 */
    public C6523r m28476f0() {
        return this.f25558t;
    }

    /* JADX INFO: renamed from: g0 */
    public int m28477g0() {
        return this.f25559u;
    }

    /* JADX INFO: renamed from: h0 */
    public int m28478h0() {
        return this.f25557s;
    }

    /* JADX INFO: renamed from: i0 */
    public int m28479i0() {
        return this.f25555q;
    }

    /* JADX INFO: renamed from: j0 */
    public int m28480j0() {
        return this.f25556r;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m28481k0() {
        return (this.f25548d & UserVerificationMethods.USER_VERIFY_ALL) == 1024;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m28482l0() {
        return (this.f25548d & 2048) == 2048;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m28483m0() {
        return (this.f25548d & 16) == 16;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m28484n0() {
        return (this.f25548d & 4096) == 4096;
    }

    /* JADX INFO: renamed from: o0 */
    public boolean m28485o0() {
        return (this.f25548d & 2) == 2;
    }

    /* JADX INFO: renamed from: p0 */
    public boolean m28486p0() {
        return (this.f25548d & 4) == 4;
    }

    /* JADX INFO: renamed from: q0 */
    public boolean m28487q0() {
        return (this.f25548d & 8) == 8;
    }

    /* JADX INFO: renamed from: r0 */
    public boolean m28488r0() {
        return (this.f25548d & 1) == 1;
    }

    /* JADX INFO: renamed from: s0 */
    public boolean m28489s0() {
        return (this.f25548d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m28490t0() {
        return (this.f25548d & UserVerificationMethods.USER_VERIFY_NONE) == 512;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m28491u0() {
        return (this.f25548d & 128) == 128;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m28492v0() {
        return (this.f25548d & 32) == 32;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m28493w0() {
        return (this.f25548d & 64) == 64;
    }

    /* JADX INFO: renamed from: f9.r$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i implements InterfaceC8304q {

        /* JADX INFO: renamed from: o */
        private static final b f25565o;

        /* JADX INFO: renamed from: p */
        public static InterfaceC8305r f25566p = new a();

        /* JADX INFO: renamed from: b */
        private final AbstractC8291d f25567b;

        /* JADX INFO: renamed from: c */
        private int f25568c;

        /* JADX INFO: renamed from: d */
        private c f25569d;

        /* JADX INFO: renamed from: e */
        private C6523r f25570e;

        /* JADX INFO: renamed from: f */
        private int f25571f;

        /* JADX INFO: renamed from: i */
        private byte f25572i;

        /* JADX INFO: renamed from: n */
        private int f25573n;

        /* JADX INFO: renamed from: f9.r$b$a */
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

        /* JADX INFO: renamed from: f9.r$b$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum c implements AbstractC8297j.a {
            IN(0, 0),
            OUT(1, 1),
            INV(2, 2),
            STAR(3, 3);


            /* JADX INFO: renamed from: f */
            private static AbstractC8297j.b f25582f = new a();

            /* JADX INFO: renamed from: a */
            private final int f25584a;

            /* JADX INFO: renamed from: f9.r$b$c$a */
            /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
            static class a implements AbstractC8297j.b {
                a() {
                }

                @Override // p474m9.AbstractC8297j.b
                /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
                public c mo27766a(int i10) {
                    return c.m28524a(i10);
                }
            }

            c(int i10, int i11) {
                this.f25584a = i11;
            }

            /* JADX INFO: renamed from: a */
            public static c m28524a(int i10) {
                if (i10 == 0) {
                    return IN;
                }
                if (i10 == 1) {
                    return OUT;
                }
                if (i10 == 2) {
                    return INV;
                }
                if (i10 != 3) {
                    return null;
                }
                return STAR;
            }

            @Override // p474m9.AbstractC8297j.a
            public final int getNumber() {
                return this.f25584a;
            }
        }

        static {
            b bVar = new b(true);
            f25565o = bVar;
            bVar.m28495E();
        }

        /* JADX INFO: renamed from: E */
        private void m28495E() {
            this.f25569d = c.INV;
            this.f25570e = C6523r.m28458Y();
            this.f25571f = 0;
        }

        /* JADX INFO: renamed from: F */
        public static C9604b m28496F() {
            return C9604b.m28514q();
        }

        /* JADX INFO: renamed from: G */
        public static C9604b m28497G(b bVar) {
            return m28496F().mo27694k(bVar);
        }

        /* JADX INFO: renamed from: x */
        public static b m28503x() {
            return f25565o;
        }

        /* JADX INFO: renamed from: A */
        public int m28504A() {
            return this.f25571f;
        }

        /* JADX INFO: renamed from: B */
        public boolean m28505B() {
            return (this.f25568c & 1) == 1;
        }

        /* JADX INFO: renamed from: C */
        public boolean m28506C() {
            return (this.f25568c & 2) == 2;
        }

        /* JADX INFO: renamed from: D */
        public boolean m28507D() {
            return (this.f25568c & 4) == 4;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: H, reason: merged with bridge method [inline-methods] */
        public C9604b mo27665b() {
            return m28496F();
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
        public C9604b mo27668e() {
            return m28497G(this);
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: c */
        public int mo27666c() {
            int i10 = this.f25573n;
            if (i10 != -1) {
                return i10;
            }
            int iM35597h = (this.f25568c & 1) == 1 ? C8293f.m35597h(1, this.f25569d.getNumber()) : 0;
            if ((this.f25568c & 2) == 2) {
                iM35597h += C8293f.m35607r(2, this.f25570e);
            }
            if ((this.f25568c & 4) == 4) {
                iM35597h += C8293f.m35604o(3, this.f25571f);
            }
            int size = iM35597h + this.f25567b.size();
            this.f25573n = size;
            return size;
        }

        @Override // p474m9.InterfaceC8304q
        /* JADX INFO: renamed from: d */
        public final boolean mo27667d() {
            byte b10 = this.f25572i;
            if (b10 == 1) {
                return true;
            }
            if (b10 == 0) {
                return false;
            }
            if (!m28506C() || m28511z().mo27667d()) {
                this.f25572i = (byte) 1;
                return true;
            }
            this.f25572i = (byte) 0;
            return false;
        }

        @Override // p474m9.InterfaceC8303p
        /* JADX INFO: renamed from: f */
        public void mo27669f(C8293f c8293f) throws IOException {
            mo27666c();
            if ((this.f25568c & 1) == 1) {
                c8293f.m35624R(1, this.f25569d.getNumber());
            }
            if ((this.f25568c & 2) == 2) {
                c8293f.m35635c0(2, this.f25570e);
            }
            if ((this.f25568c & 4) == 4) {
                c8293f.m35632Z(3, this.f25571f);
            }
            c8293f.m35640h0(this.f25567b);
        }

        /* JADX INFO: renamed from: y */
        public c m28510y() {
            return this.f25569d;
        }

        /* JADX INFO: renamed from: z */
        public C6523r m28511z() {
            return this.f25570e;
        }

        private b(AbstractC8296i.b bVar) {
            super(bVar);
            this.f25572i = (byte) -1;
            this.f25573n = -1;
            this.f25567b = bVar.m35701j();
        }

        private b(boolean z10) {
            this.f25572i = (byte) -1;
            this.f25573n = -1;
            this.f25567b = AbstractC8291d.f31375a;
        }

        private b(C8292e c8292e, C8294g c8294g) {
            this.f25572i = (byte) -1;
            this.f25573n = -1;
            m28495E();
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
                                    int iM35568m = c8292e.m35568m();
                                    c cVarM28524a = c.m28524a(iM35568m);
                                    if (cVarM28524a == null) {
                                        c8293fM35588I.m35646n0(iM35554J);
                                        c8293fM35588I.m35646n0(iM35568m);
                                    } else {
                                        this.f25568c |= 1;
                                        this.f25569d = cVarM28524a;
                                    }
                                } else if (iM35554J == 18) {
                                    c cVarMo27668e = (this.f25568c & 2) == 2 ? this.f25570e.mo27668e() : null;
                                    C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                                    this.f25570e = c6523r;
                                    if (cVarMo27668e != null) {
                                        cVarMo27668e.mo27694k(c6523r);
                                        this.f25570e = cVarMo27668e.m28543s();
                                    }
                                    this.f25568c |= 2;
                                } else if (iM35554J != 24) {
                                    if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                    }
                                } else {
                                    this.f25568c |= 4;
                                    this.f25571f = c8292e.m35573r();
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
                        this.f25567b = bVarM35518q.m35535i();
                    }
                    mo35699m();
                    throw th;
                }
            }
            try {
                c8293fM35588I.m35616H();
            } catch (IOException unused2) {
            } finally {
                this.f25567b = bVarM35518q.m35535i();
            }
            mo35699m();
        }

        /* JADX INFO: renamed from: f9.r$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9604b extends AbstractC8296i.b implements InterfaceC8304q {

            /* JADX INFO: renamed from: b */
            private int f25574b;

            /* JADX INFO: renamed from: c */
            private c f25575c = c.INV;

            /* JADX INFO: renamed from: d */
            private C6523r f25576d = C6523r.m28458Y();

            /* JADX INFO: renamed from: e */
            private int f25577e;

            private C9604b() {
                m28515r();
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: q */
            public static C9604b m28514q() {
                return new C9604b();
            }

            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
            public b build() {
                b bVarM28517o = m28517o();
                if (bVarM28517o.mo27667d()) {
                    return bVarM28517o;
                }
                throw AbstractC8288a.a.m35499h(bVarM28517o);
            }

            /* JADX INFO: renamed from: o */
            public b m28517o() {
                b bVar = new b(this);
                int i10 = this.f25574b;
                int i11 = (i10 & 1) != 1 ? 0 : 1;
                bVar.f25569d = this.f25575c;
                if ((i10 & 2) == 2) {
                    i11 |= 2;
                }
                bVar.f25570e = this.f25576d;
                if ((i10 & 4) == 4) {
                    i11 |= 4;
                }
                bVar.f25571f = this.f25577e;
                bVar.f25568c = i11;
                return bVar;
            }

            /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
            public C9604b clone() {
                return m28514q().mo27694k(m28517o());
            }

            @Override // p474m9.AbstractC8296i.b
            /* JADX INFO: renamed from: s, reason: merged with bridge method [inline-methods] */
            public C9604b mo27694k(b bVar) {
                if (bVar == b.m28503x()) {
                    return this;
                }
                if (bVar.m28505B()) {
                    m28522v(bVar.m28510y());
                }
                if (bVar.m28506C()) {
                    m28521u(bVar.m28511z());
                }
                if (bVar.m28507D()) {
                    m28523w(bVar.m28504A());
                }
                m35702l(m35701j().m35519b(bVar.f25567b));
                return this;
            }

            /* JADX WARN: Code duplicated, block: B:15:0x001d  */
            @Override // p474m9.InterfaceC8303p.a
            /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
            public C9604b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
                b bVar = null;
                try {
                    try {
                        b bVar2 = (b) b.f25566p.mo27673c(c8292e, c8294g);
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
            public C9604b m28521u(C6523r c6523r) {
                if ((this.f25574b & 2) != 2 || this.f25576d == C6523r.m28458Y()) {
                    this.f25576d = c6523r;
                } else {
                    this.f25576d = C6523r.m28461z0(this.f25576d).mo27694k(c6523r).m28543s();
                }
                this.f25574b |= 2;
                return this;
            }

            /* JADX INFO: renamed from: v */
            public C9604b m28522v(c cVar) {
                cVar.getClass();
                this.f25574b |= 1;
                this.f25575c = cVar;
                return this;
            }

            /* JADX INFO: renamed from: w */
            public C9604b m28523w(int i10) {
                this.f25574b |= 4;
                this.f25577e = i10;
                return this;
            }

            /* JADX INFO: renamed from: r */
            private void m28515r() {
            }
        }
    }

    private C6523r(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25563y = (byte) -1;
        this.f25564z = -1;
        this.f25547c = cVar.m35701j();
    }

    private C6523r(boolean z10) {
        this.f25563y = (byte) -1;
        this.f25564z = -1;
        this.f25547c = AbstractC8291d.f31375a;
    }

    private C6523r(C8292e c8292e, C8294g c8294g) {
        c cVarMo27668e;
        this.f25563y = (byte) -1;
        this.f25564z = -1;
        m28459x0();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        boolean z11 = false;
        while (!z10) {
            try {
                try {
                    try {
                        int iM35554J = c8292e.m35554J();
                        switch (iM35554J) {
                            case 0:
                                break;
                            case 8:
                                this.f25548d |= 4096;
                                this.f25562x = c8292e.m35573r();
                                continue;
                            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                                if (!z11) {
                                    this.f25549e = new ArrayList();
                                    z11 = true;
                                }
                                this.f25549e.add(c8292e.m35575t(b.f25566p, c8294g));
                                continue;
                            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                                this.f25548d |= 1;
                                this.f25550f = c8292e.m35565j();
                                continue;
                            case 32:
                                this.f25548d |= 2;
                                this.f25551i = c8292e.m35573r();
                                continue;
                            case 42:
                                cVarMo27668e = (this.f25548d & 4) == 4 ? this.f25552n.mo27668e() : null;
                                C6523r c6523r = (C6523r) c8292e.m35575t(f25546B, c8294g);
                                this.f25552n = c6523r;
                                if (cVarMo27668e != null) {
                                    cVarMo27668e.mo27694k(c6523r);
                                    this.f25552n = cVarMo27668e.m28543s();
                                }
                                this.f25548d |= 4;
                                continue;
                            case 48:
                                this.f25548d |= 16;
                                this.f25554p = c8292e.m35573r();
                                continue;
                            case 56:
                                this.f25548d |= 32;
                                this.f25555q = c8292e.m35573r();
                                continue;
                            case 64:
                                this.f25548d |= 8;
                                this.f25553o = c8292e.m35573r();
                                continue;
                            case 72:
                                this.f25548d |= 64;
                                this.f25556r = c8292e.m35573r();
                                continue;
                            case 82:
                                cVarMo27668e = (this.f25548d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256 ? this.f25558t.mo27668e() : null;
                                C6523r c6523r2 = (C6523r) c8292e.m35575t(f25546B, c8294g);
                                this.f25558t = c6523r2;
                                if (cVarMo27668e != null) {
                                    cVarMo27668e.mo27694k(c6523r2);
                                    this.f25558t = cVarMo27668e.m28543s();
                                }
                                this.f25548d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                                continue;
                            case 88:
                                this.f25548d |= UserVerificationMethods.USER_VERIFY_NONE;
                                this.f25559u = c8292e.m35573r();
                                continue;
                            case 96:
                                this.f25548d |= 128;
                                this.f25557s = c8292e.m35573r();
                                continue;
                            case 106:
                                cVarMo27668e = (this.f25548d & UserVerificationMethods.USER_VERIFY_ALL) == 1024 ? this.f25560v.mo27668e() : null;
                                C6523r c6523r3 = (C6523r) c8292e.m35575t(f25546B, c8294g);
                                this.f25560v = c6523r3;
                                if (cVarMo27668e != null) {
                                    cVarMo27668e.mo27694k(c6523r3);
                                    this.f25560v = cVarMo27668e.m28543s();
                                }
                                this.f25548d |= UserVerificationMethods.USER_VERIFY_ALL;
                                continue;
                            case 112:
                                this.f25548d |= 2048;
                                this.f25561w = c8292e.m35573r();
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
                    }
                } catch (IOException e11) {
                    throw new C8298k(e11.getMessage()).m35737i(this);
                }
            } catch (Throwable th) {
                if (z11) {
                    this.f25549e = Collections.unmodifiableList(this.f25549e);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25547c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (z11) {
            this.f25549e = Collections.unmodifiableList(this.f25549e);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25547c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.r$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25585d;

        /* JADX INFO: renamed from: f */
        private boolean f25587f;

        /* JADX INFO: renamed from: i */
        private int f25588i;

        /* JADX INFO: renamed from: o */
        private int f25590o;

        /* JADX INFO: renamed from: p */
        private int f25591p;

        /* JADX INFO: renamed from: q */
        private int f25592q;

        /* JADX INFO: renamed from: r */
        private int f25593r;

        /* JADX INFO: renamed from: s */
        private int f25594s;

        /* JADX INFO: renamed from: u */
        private int f25596u;

        /* JADX INFO: renamed from: w */
        private int f25598w;

        /* JADX INFO: renamed from: x */
        private int f25599x;

        /* JADX INFO: renamed from: e */
        private List f25586e = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: n */
        private C6523r f25589n = C6523r.m28458Y();

        /* JADX INFO: renamed from: t */
        private C6523r f25595t = C6523r.m28458Y();

        /* JADX INFO: renamed from: v */
        private C6523r f25597v = C6523r.m28458Y();

        private c() {
            m28529w();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static c m28527u() {
            return new c();
        }

        /* JADX INFO: renamed from: v */
        private void m28528v() {
            if ((this.f25585d & 1) != 1) {
                this.f25586e = new ArrayList(this.f25586e);
                this.f25585d |= 1;
            }
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
        public c mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6523r c6523r = null;
            try {
                try {
                    C6523r c6523r2 = (C6523r) C6523r.f25546B.mo27673c(c8292e, c8294g);
                    if (c6523r2 != null) {
                        mo27694k(c6523r2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6523r c6523r3 = (C6523r) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6523r = c6523r3;
                        if (c6523r != null) {
                            mo27694k(c6523r);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6523r != null) {
                    mo27694k(c6523r);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: B */
        public c m28531B(C6523r c6523r) {
            if ((this.f25585d & UserVerificationMethods.USER_VERIFY_NONE) != 512 || this.f25595t == C6523r.m28458Y()) {
                this.f25595t = c6523r;
            } else {
                this.f25595t = C6523r.m28461z0(this.f25595t).mo27694k(c6523r).m28543s();
            }
            this.f25585d |= UserVerificationMethods.USER_VERIFY_NONE;
            return this;
        }

        /* JADX INFO: renamed from: C */
        public c m28532C(int i10) {
            this.f25585d |= 4096;
            this.f25598w = i10;
            return this;
        }

        /* JADX INFO: renamed from: D */
        public c m28533D(int i10) {
            this.f25585d |= 32;
            this.f25591p = i10;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public c m28534E(int i10) {
            this.f25585d |= 8192;
            this.f25599x = i10;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public c m28535F(int i10) {
            this.f25585d |= 4;
            this.f25588i = i10;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public c m28536G(int i10) {
            this.f25585d |= 16;
            this.f25590o = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public c m28537H(boolean z10) {
            this.f25585d |= 2;
            this.f25587f = z10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public c m28538I(int i10) {
            this.f25585d |= UserVerificationMethods.USER_VERIFY_ALL;
            this.f25596u = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public c m28539J(int i10) {
            this.f25585d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            this.f25594s = i10;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public c m28540K(int i10) {
            this.f25585d |= 64;
            this.f25592q = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public c m28541L(int i10) {
            this.f25585d |= 128;
            this.f25593r = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6523r build() {
            C6523r c6523rM28543s = m28543s();
            if (c6523rM28543s.mo27667d()) {
                return c6523rM28543s;
            }
            throw AbstractC8288a.a.m35499h(c6523rM28543s);
        }

        /* JADX INFO: renamed from: s */
        public C6523r m28543s() {
            C6523r c6523r = new C6523r(this);
            int i10 = this.f25585d;
            if ((i10 & 1) == 1) {
                this.f25586e = Collections.unmodifiableList(this.f25586e);
                this.f25585d &= -2;
            }
            c6523r.f25549e = this.f25586e;
            int i11 = (i10 & 2) != 2 ? 0 : 1;
            c6523r.f25550f = this.f25587f;
            if ((i10 & 4) == 4) {
                i11 |= 2;
            }
            c6523r.f25551i = this.f25588i;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c6523r.f25552n = this.f25589n;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c6523r.f25553o = this.f25590o;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c6523r.f25554p = this.f25591p;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c6523r.f25555q = this.f25592q;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c6523r.f25556r = this.f25593r;
            if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                i11 |= 128;
            }
            c6523r.f25557s = this.f25594s;
            if ((i10 & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                i11 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
            c6523r.f25558t = this.f25595t;
            if ((i10 & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                i11 |= UserVerificationMethods.USER_VERIFY_NONE;
            }
            c6523r.f25559u = this.f25596u;
            if ((i10 & 2048) == 2048) {
                i11 |= UserVerificationMethods.USER_VERIFY_ALL;
            }
            c6523r.f25560v = this.f25597v;
            if ((i10 & 4096) == 4096) {
                i11 |= 2048;
            }
            c6523r.f25561w = this.f25598w;
            if ((i10 & 8192) == 8192) {
                i11 |= 4096;
            }
            c6523r.f25562x = this.f25599x;
            c6523r.f25548d = i11;
            return c6523r;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public c clone() {
            return m28527u().mo27694k(m28543s());
        }

        /* JADX INFO: renamed from: x */
        public c m28545x(C6523r c6523r) {
            if ((this.f25585d & 2048) != 2048 || this.f25597v == C6523r.m28458Y()) {
                this.f25597v = c6523r;
            } else {
                this.f25597v = C6523r.m28461z0(this.f25597v).mo27694k(c6523r).m28543s();
            }
            this.f25585d |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: y */
        public c m28546y(C6523r c6523r) {
            if ((this.f25585d & 8) != 8 || this.f25589n == C6523r.m28458Y()) {
                this.f25589n = c6523r;
            } else {
                this.f25589n = C6523r.m28461z0(this.f25589n).mo27694k(c6523r).m28543s();
            }
            this.f25585d |= 8;
            return this;
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
        public c mo27694k(C6523r c6523r) {
            if (c6523r == C6523r.m28458Y()) {
                return this;
            }
            if (!c6523r.f25549e.isEmpty()) {
                if (this.f25586e.isEmpty()) {
                    this.f25586e = c6523r.f25549e;
                    this.f25585d &= -2;
                } else {
                    m28528v();
                    this.f25586e.addAll(c6523r.f25549e);
                }
            }
            if (c6523r.m28488r0()) {
                m28537H(c6523r.m28475e0());
            }
            if (c6523r.m28485o0()) {
                m28535F(c6523r.m28472b0());
            }
            if (c6523r.m28486p0()) {
                m28546y(c6523r.m28473c0());
            }
            if (c6523r.m28487q0()) {
                m28536G(c6523r.m28474d0());
            }
            if (c6523r.m28483m0()) {
                m28533D(c6523r.m28469X());
            }
            if (c6523r.m28492v0()) {
                m28540K(c6523r.m28479i0());
            }
            if (c6523r.m28493w0()) {
                m28541L(c6523r.m28480j0());
            }
            if (c6523r.m28491u0()) {
                m28539J(c6523r.m28478h0());
            }
            if (c6523r.m28489s0()) {
                m28531B(c6523r.m28476f0());
            }
            if (c6523r.m28490t0()) {
                m28538I(c6523r.m28477g0());
            }
            if (c6523r.m28481k0()) {
                m28545x(c6523r.m28464S());
            }
            if (c6523r.m28482l0()) {
                m28532C(c6523r.m28465T());
            }
            if (c6523r.m28484n0()) {
                m28534E(c6523r.m28471a0());
            }
            m35706p(c6523r);
            m35702l(m35701j().m35519b(c6523r.f25547c));
            return this;
        }

        /* JADX INFO: renamed from: w */
        private void m28529w() {
        }
    }
}
