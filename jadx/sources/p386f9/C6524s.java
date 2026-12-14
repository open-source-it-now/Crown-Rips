package p386f9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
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

/* JADX INFO: renamed from: f9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6524s extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: w */
    private static final C6524s f25600w;

    /* JADX INFO: renamed from: x */
    public static InterfaceC8305r f25601x = new a();

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25602c;

    /* JADX INFO: renamed from: d */
    private int f25603d;

    /* JADX INFO: renamed from: e */
    private int f25604e;

    /* JADX INFO: renamed from: f */
    private int f25605f;

    /* JADX INFO: renamed from: i */
    private List f25606i;

    /* JADX INFO: renamed from: n */
    private C6523r f25607n;

    /* JADX INFO: renamed from: o */
    private int f25608o;

    /* JADX INFO: renamed from: p */
    private C6523r f25609p;

    /* JADX INFO: renamed from: q */
    private int f25610q;

    /* JADX INFO: renamed from: r */
    private List f25611r;

    /* JADX INFO: renamed from: s */
    private List f25612s;

    /* JADX INFO: renamed from: t */
    private List f25613t;

    /* JADX INFO: renamed from: u */
    private byte f25614u;

    /* JADX INFO: renamed from: v */
    private int f25615v;

    /* JADX INFO: renamed from: f9.s$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6524s mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6524s(c8292e, c8294g);
        }
    }

    static {
        C6524s c6524s = new C6524s(true);
        f25600w = c6524s;
        c6524s.m28565o0();
    }

    /* JADX INFO: renamed from: W */
    public static C6524s m28564W() {
        return f25600w;
    }

    /* JADX INFO: renamed from: o0 */
    private void m28565o0() {
        this.f25604e = 6;
        this.f25605f = 0;
        List list = Collections.EMPTY_LIST;
        this.f25606i = list;
        this.f25607n = C6523r.m28458Y();
        this.f25608o = 0;
        this.f25609p = C6523r.m28458Y();
        this.f25610q = 0;
        this.f25611r = list;
        this.f25612s = list;
        this.f25613t = list;
    }

    /* JADX INFO: renamed from: p0 */
    public static b m28566p0() {
        return b.m28595u();
    }

    /* JADX INFO: renamed from: q0 */
    public static b m28567q0(C6524s c6524s) {
        return m28566p0().mo27694k(c6524s);
    }

    /* JADX INFO: renamed from: s0 */
    public static C6524s m28568s0(InputStream inputStream, C8294g c8294g) {
        return (C6524s) f25601x.mo35503b(inputStream, c8294g);
    }

    /* JADX INFO: renamed from: R */
    public C6507b m28569R(int i10) {
        return (C6507b) this.f25611r.get(i10);
    }

    /* JADX INFO: renamed from: S */
    public int m28570S() {
        return this.f25611r.size();
    }

    /* JADX INFO: renamed from: T */
    public List m28571T() {
        return this.f25611r;
    }

    /* JADX INFO: renamed from: U */
    public C6509d m28572U(int i10) {
        return (C6509d) this.f25613t.get(i10);
    }

    /* JADX INFO: renamed from: V */
    public int m28573V() {
        return this.f25613t.size();
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public C6524s mo27854a() {
        return f25600w;
    }

    /* JADX INFO: renamed from: Y */
    public C6523r m28575Y() {
        return this.f25609p;
    }

    /* JADX INFO: renamed from: Z */
    public int m28576Z() {
        return this.f25610q;
    }

    /* JADX INFO: renamed from: a0 */
    public int m28577a0() {
        return this.f25604e;
    }

    /* JADX INFO: renamed from: b0 */
    public int m28578b0() {
        return this.f25605f;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25615v;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25603d & 1) == 1 ? C8293f.m35604o(1, this.f25604e) : 0;
        if ((this.f25603d & 2) == 2) {
            iM35604o += C8293f.m35604o(2, this.f25605f);
        }
        for (int i11 = 0; i11 < this.f25606i.size(); i11++) {
            iM35604o += C8293f.m35607r(3, (InterfaceC8303p) this.f25606i.get(i11));
        }
        if ((this.f25603d & 4) == 4) {
            iM35604o += C8293f.m35607r(4, this.f25607n);
        }
        if ((this.f25603d & 8) == 8) {
            iM35604o += C8293f.m35604o(5, this.f25608o);
        }
        if ((this.f25603d & 16) == 16) {
            iM35604o += C8293f.m35607r(6, this.f25609p);
        }
        if ((this.f25603d & 32) == 32) {
            iM35604o += C8293f.m35604o(7, this.f25610q);
        }
        for (int i12 = 0; i12 < this.f25611r.size(); i12++) {
            iM35604o += C8293f.m35607r(8, (InterfaceC8303p) this.f25611r.get(i12));
        }
        int iM35605p = 0;
        for (int i13 = 0; i13 < this.f25612s.size(); i13++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25612s.get(i13)).intValue());
        }
        int size = iM35604o + iM35605p + (m28584h0().size() * 2);
        for (int i14 = 0; i14 < this.f25613t.size(); i14++) {
            size += C8293f.m35607r(32, (InterfaceC8303p) this.f25613t.get(i14));
        }
        int iM35710u = size + m35710u() + this.f25602c.size();
        this.f25615v = iM35710u;
        return iM35710u;
    }

    /* JADX INFO: renamed from: c0 */
    public C6525t m28579c0(int i10) {
        return (C6525t) this.f25606i.get(i10);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25614u;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m28588l0()) {
            this.f25614u = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28580d0(); i10++) {
            if (!m28579c0(i10).mo27667d()) {
                this.f25614u = (byte) 0;
                return false;
            }
        }
        if (m28589m0() && !m28582f0().mo27667d()) {
            this.f25614u = (byte) 0;
            return false;
        }
        if (m28585i0() && !m28575Y().mo27667d()) {
            this.f25614u = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m28570S(); i11++) {
            if (!m28569R(i11).mo27667d()) {
                this.f25614u = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m28573V(); i12++) {
            if (!m28572U(i12).mo27667d()) {
                this.f25614u = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25614u = (byte) 1;
            return true;
        }
        this.f25614u = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public int m28580d0() {
        return this.f25606i.size();
    }

    /* JADX INFO: renamed from: e0 */
    public List m28581e0() {
        return this.f25606i;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25603d & 1) == 1) {
            c8293f.m35632Z(1, this.f25604e);
        }
        if ((this.f25603d & 2) == 2) {
            c8293f.m35632Z(2, this.f25605f);
        }
        for (int i10 = 0; i10 < this.f25606i.size(); i10++) {
            c8293f.m35635c0(3, (InterfaceC8303p) this.f25606i.get(i10));
        }
        if ((this.f25603d & 4) == 4) {
            c8293f.m35635c0(4, this.f25607n);
        }
        if ((this.f25603d & 8) == 8) {
            c8293f.m35632Z(5, this.f25608o);
        }
        if ((this.f25603d & 16) == 16) {
            c8293f.m35635c0(6, this.f25609p);
        }
        if ((this.f25603d & 32) == 32) {
            c8293f.m35632Z(7, this.f25610q);
        }
        for (int i11 = 0; i11 < this.f25611r.size(); i11++) {
            c8293f.m35635c0(8, (InterfaceC8303p) this.f25611r.get(i11));
        }
        for (int i12 = 0; i12 < this.f25612s.size(); i12++) {
            c8293f.m35632Z(31, ((Integer) this.f25612s.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f25613t.size(); i13++) {
            c8293f.m35635c0(32, (InterfaceC8303p) this.f25613t.get(i13));
        }
        aVarM35715z.m35716a(200, c8293f);
        c8293f.m35640h0(this.f25602c);
    }

    /* JADX INFO: renamed from: f0 */
    public C6523r m28582f0() {
        return this.f25607n;
    }

    /* JADX INFO: renamed from: g0 */
    public int m28583g0() {
        return this.f25608o;
    }

    /* JADX INFO: renamed from: h0 */
    public List m28584h0() {
        return this.f25612s;
    }

    /* JADX INFO: renamed from: i0 */
    public boolean m28585i0() {
        return (this.f25603d & 16) == 16;
    }

    /* JADX INFO: renamed from: j0 */
    public boolean m28586j0() {
        return (this.f25603d & 32) == 32;
    }

    /* JADX INFO: renamed from: k0 */
    public boolean m28587k0() {
        return (this.f25603d & 1) == 1;
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m28588l0() {
        return (this.f25603d & 2) == 2;
    }

    /* JADX INFO: renamed from: m0 */
    public boolean m28589m0() {
        return (this.f25603d & 4) == 4;
    }

    /* JADX INFO: renamed from: n0 */
    public boolean m28590n0() {
        return (this.f25603d & 8) == 8;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: r0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28566p0();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: t0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28567q0(this);
    }

    private C6524s(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25614u = (byte) -1;
        this.f25615v = -1;
        this.f25602c = cVar.m35701j();
    }

    private C6524s(boolean z10) {
        this.f25614u = (byte) -1;
        this.f25615v = -1;
        this.f25602c = AbstractC8291d.f31375a;
    }

    private C6524s(C8292e c8292e, C8294g c8294g) {
        C6523r.c cVarMo27668e;
        this.f25614u = (byte) -1;
        this.f25615v = -1;
        m28565o0();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z10 = false;
        int i10 = 0;
        while (!z10) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    switch (iM35554J) {
                        case 0:
                            break;
                        case 8:
                            this.f25603d |= 1;
                            this.f25604e = c8292e.m35573r();
                            continue;
                        case 16:
                            this.f25603d |= 2;
                            this.f25605f = c8292e.m35573r();
                            continue;
                        case 26:
                            if ((i10 & 4) != 4) {
                                this.f25606i = new ArrayList();
                                i10 |= 4;
                            }
                            this.f25606i.add(c8292e.m35575t(C6525t.f25628u, c8294g));
                            continue;
                        case 34:
                            cVarMo27668e = (this.f25603d & 4) == 4 ? this.f25607n.mo27668e() : null;
                            C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25607n = c6523r;
                            if (cVarMo27668e != null) {
                                cVarMo27668e.mo27694k(c6523r);
                                this.f25607n = cVarMo27668e.m28543s();
                            }
                            this.f25603d |= 4;
                            continue;
                        case RequestError.NETWORK_FAILURE /* 40 */:
                            this.f25603d |= 8;
                            this.f25608o = c8292e.m35573r();
                            continue;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            cVarMo27668e = (this.f25603d & 16) == 16 ? this.f25609p.mo27668e() : null;
                            C6523r c6523r2 = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25609p = c6523r2;
                            if (cVarMo27668e != null) {
                                cVarMo27668e.mo27694k(c6523r2);
                                this.f25609p = cVarMo27668e.m28543s();
                            }
                            this.f25603d |= 16;
                            continue;
                        case 56:
                            this.f25603d |= 32;
                            this.f25610q = c8292e.m35573r();
                            continue;
                        case 66:
                            if ((i10 & 128) != 128) {
                                this.f25611r = new ArrayList();
                                i10 |= 128;
                            }
                            this.f25611r.add(c8292e.m35575t(C6507b.f25152o, c8294g));
                            continue;
                        case 248:
                            if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                                this.f25612s = new ArrayList();
                                i10 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            this.f25612s.add(Integer.valueOf(c8292e.m35573r()));
                            continue;
                        case 250:
                            int iM35564i = c8292e.m35564i(c8292e.m35580z());
                            if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256 && c8292e.m35561e() > 0) {
                                this.f25612s = new ArrayList();
                                i10 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25612s.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i);
                            continue;
                        case 258:
                            if ((i10 & UserVerificationMethods.USER_VERIFY_NONE) != 512) {
                                this.f25613t = new ArrayList();
                                i10 |= UserVerificationMethods.USER_VERIFY_NONE;
                            }
                            this.f25613t.add(c8292e.m35575t(C6509d.f25292o, c8294g));
                            continue;
                        default:
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                break;
                            }
                            break;
                    }
                    z10 = true;
                } catch (Throwable th) {
                    if ((i10 & 4) == 4) {
                        this.f25606i = Collections.unmodifiableList(this.f25606i);
                    }
                    if ((i10 & 128) == 128) {
                        this.f25611r = Collections.unmodifiableList(this.f25611r);
                    }
                    if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                        this.f25612s = Collections.unmodifiableList(this.f25612s);
                    }
                    if ((i10 & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                        this.f25613t = Collections.unmodifiableList(this.f25613t);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25602c = bVarM35518q.m35535i();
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
        if ((i10 & 4) == 4) {
            this.f25606i = Collections.unmodifiableList(this.f25606i);
        }
        if ((i10 & 128) == 128) {
            this.f25611r = Collections.unmodifiableList(this.f25611r);
        }
        if ((i10 & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            this.f25612s = Collections.unmodifiableList(this.f25612s);
        }
        if ((i10 & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            this.f25613t = Collections.unmodifiableList(this.f25613t);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25602c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.s$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25616d;

        /* JADX INFO: renamed from: e */
        private int f25617e = 6;

        /* JADX INFO: renamed from: f */
        private int f25618f;

        /* JADX INFO: renamed from: i */
        private List f25619i;

        /* JADX INFO: renamed from: n */
        private C6523r f25620n;

        /* JADX INFO: renamed from: o */
        private int f25621o;

        /* JADX INFO: renamed from: p */
        private C6523r f25622p;

        /* JADX INFO: renamed from: q */
        private int f25623q;

        /* JADX INFO: renamed from: r */
        private List f25624r;

        /* JADX INFO: renamed from: s */
        private List f25625s;

        /* JADX INFO: renamed from: t */
        private List f25626t;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25619i = list;
            this.f25620n = C6523r.m28458Y();
            this.f25622p = C6523r.m28458Y();
            this.f25624r = list;
            this.f25625s = list;
            this.f25626t = list;
            m28600z();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28595u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28596v() {
            if ((this.f25616d & 128) != 128) {
                this.f25624r = new ArrayList(this.f25624r);
                this.f25616d |= 128;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m28597w() {
            if ((this.f25616d & UserVerificationMethods.USER_VERIFY_NONE) != 512) {
                this.f25626t = new ArrayList(this.f25626t);
                this.f25616d |= UserVerificationMethods.USER_VERIFY_NONE;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m28598x() {
            if ((this.f25616d & 4) != 4) {
                this.f25619i = new ArrayList(this.f25619i);
                this.f25616d |= 4;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m28599y() {
            if ((this.f25616d & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                this.f25625s = new ArrayList(this.f25625s);
                this.f25616d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
        }

        /* JADX INFO: renamed from: A */
        public b m28601A(C6523r c6523r) {
            if ((this.f25616d & 32) != 32 || this.f25622p == C6523r.m28458Y()) {
                this.f25622p = c6523r;
            } else {
                this.f25622p = C6523r.m28461z0(this.f25622p).mo27694k(c6523r).m28543s();
            }
            this.f25616d |= 32;
            return this;
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6524s c6524s) {
            if (c6524s == C6524s.m28564W()) {
                return this;
            }
            if (c6524s.m28587k0()) {
                m28606F(c6524s.m28577a0());
            }
            if (c6524s.m28588l0()) {
                m28607G(c6524s.m28578b0());
            }
            if (!c6524s.f25606i.isEmpty()) {
                if (this.f25619i.isEmpty()) {
                    this.f25619i = c6524s.f25606i;
                    this.f25616d &= -5;
                } else {
                    m28598x();
                    this.f25619i.addAll(c6524s.f25606i);
                }
            }
            if (c6524s.m28589m0()) {
                m28604D(c6524s.m28582f0());
            }
            if (c6524s.m28590n0()) {
                m28608H(c6524s.m28583g0());
            }
            if (c6524s.m28585i0()) {
                m28601A(c6524s.m28575Y());
            }
            if (c6524s.m28586j0()) {
                m28605E(c6524s.m28576Z());
            }
            if (!c6524s.f25611r.isEmpty()) {
                if (this.f25624r.isEmpty()) {
                    this.f25624r = c6524s.f25611r;
                    this.f25616d &= -129;
                } else {
                    m28596v();
                    this.f25624r.addAll(c6524s.f25611r);
                }
            }
            if (!c6524s.f25612s.isEmpty()) {
                if (this.f25625s.isEmpty()) {
                    this.f25625s = c6524s.f25612s;
                    this.f25616d &= -257;
                } else {
                    m28599y();
                    this.f25625s.addAll(c6524s.f25612s);
                }
            }
            if (!c6524s.f25613t.isEmpty()) {
                if (this.f25626t.isEmpty()) {
                    this.f25626t = c6524s.f25613t;
                    this.f25616d &= -513;
                } else {
                    m28597w();
                    this.f25626t.addAll(c6524s.f25613t);
                }
            }
            m35706p(c6524s);
            m35702l(m35701j().m35519b(c6524s.f25602c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6524s c6524s = null;
            try {
                try {
                    C6524s c6524s2 = (C6524s) C6524s.f25601x.mo27673c(c8292e, c8294g);
                    if (c6524s2 != null) {
                        mo27694k(c6524s2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6524s c6524s3 = (C6524s) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6524s = c6524s3;
                        if (c6524s != null) {
                            mo27694k(c6524s);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6524s != null) {
                    mo27694k(c6524s);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m28604D(C6523r c6523r) {
            if ((this.f25616d & 8) != 8 || this.f25620n == C6523r.m28458Y()) {
                this.f25620n = c6523r;
            } else {
                this.f25620n = C6523r.m28461z0(this.f25620n).mo27694k(c6523r).m28543s();
            }
            this.f25616d |= 8;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m28605E(int i10) {
            this.f25616d |= 64;
            this.f25623q = i10;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m28606F(int i10) {
            this.f25616d |= 1;
            this.f25617e = i10;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m28607G(int i10) {
            this.f25616d |= 2;
            this.f25618f = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m28608H(int i10) {
            this.f25616d |= 16;
            this.f25621o = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6524s build() {
            C6524s c6524sM28610s = m28610s();
            if (c6524sM28610s.mo27667d()) {
                return c6524sM28610s;
            }
            throw AbstractC8288a.a.m35499h(c6524sM28610s);
        }

        /* JADX INFO: renamed from: s */
        public C6524s m28610s() {
            C6524s c6524s = new C6524s(this);
            int i10 = this.f25616d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6524s.f25604e = this.f25617e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6524s.f25605f = this.f25618f;
            if ((this.f25616d & 4) == 4) {
                this.f25619i = Collections.unmodifiableList(this.f25619i);
                this.f25616d &= -5;
            }
            c6524s.f25606i = this.f25619i;
            if ((i10 & 8) == 8) {
                i11 |= 4;
            }
            c6524s.f25607n = this.f25620n;
            if ((i10 & 16) == 16) {
                i11 |= 8;
            }
            c6524s.f25608o = this.f25621o;
            if ((i10 & 32) == 32) {
                i11 |= 16;
            }
            c6524s.f25609p = this.f25622p;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c6524s.f25610q = this.f25623q;
            if ((this.f25616d & 128) == 128) {
                this.f25624r = Collections.unmodifiableList(this.f25624r);
                this.f25616d &= -129;
            }
            c6524s.f25611r = this.f25624r;
            if ((this.f25616d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                this.f25625s = Collections.unmodifiableList(this.f25625s);
                this.f25616d &= -257;
            }
            c6524s.f25612s = this.f25625s;
            if ((this.f25616d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                this.f25626t = Collections.unmodifiableList(this.f25626t);
                this.f25616d &= -513;
            }
            c6524s.f25613t = this.f25626t;
            c6524s.f25603d = i11;
            return c6524s;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28595u().mo27694k(m28610s());
        }

        /* JADX INFO: renamed from: z */
        private void m28600z() {
        }
    }
}
