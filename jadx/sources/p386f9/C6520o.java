package p386f9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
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

/* JADX INFO: renamed from: f9.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6520o extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: C */
    private static final C6520o f25472C;

    /* JADX INFO: renamed from: D */
    public static InterfaceC8305r f25473D = new a();

    /* JADX INFO: renamed from: A */
    private byte f25474A;

    /* JADX INFO: renamed from: B */
    private int f25475B;

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25476c;

    /* JADX INFO: renamed from: d */
    private int f25477d;

    /* JADX INFO: renamed from: e */
    private int f25478e;

    /* JADX INFO: renamed from: f */
    private int f25479f;

    /* JADX INFO: renamed from: i */
    private int f25480i;

    /* JADX INFO: renamed from: n */
    private C6523r f25481n;

    /* JADX INFO: renamed from: o */
    private int f25482o;

    /* JADX INFO: renamed from: p */
    private List f25483p;

    /* JADX INFO: renamed from: q */
    private C6523r f25484q;

    /* JADX INFO: renamed from: r */
    private int f25485r;

    /* JADX INFO: renamed from: s */
    private List f25486s;

    /* JADX INFO: renamed from: t */
    private List f25487t;

    /* JADX INFO: renamed from: u */
    private int f25488u;

    /* JADX INFO: renamed from: v */
    private C6527v f25489v;

    /* JADX INFO: renamed from: w */
    private int f25490w;

    /* JADX INFO: renamed from: x */
    private int f25491x;

    /* JADX INFO: renamed from: y */
    private List f25492y;

    /* JADX INFO: renamed from: z */
    private List f25493z;

    /* JADX INFO: renamed from: f9.o$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6520o mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6520o(c8292e, c8294g);
        }
    }

    static {
        C6520o c6520o = new C6520o(true);
        f25472C = c6520o;
        c6520o.m28288D0();
    }

    /* JADX INFO: renamed from: D0 */
    private void m28288D0() {
        this.f25478e = 518;
        this.f25479f = 2054;
        this.f25480i = 0;
        this.f25481n = C6523r.m28458Y();
        this.f25482o = 0;
        List list = Collections.EMPTY_LIST;
        this.f25483p = list;
        this.f25484q = C6523r.m28458Y();
        this.f25485r = 0;
        this.f25486s = list;
        this.f25487t = list;
        this.f25489v = C6527v.m28693J();
        this.f25490w = 0;
        this.f25491x = 0;
        this.f25492y = list;
        this.f25493z = list;
    }

    /* JADX INFO: renamed from: E0 */
    public static b m28290E0() {
        return b.m28347u();
    }

    /* JADX INFO: renamed from: F0 */
    public static b m28292F0(C6520o c6520o) {
        return m28290E0().mo27694k(c6520o);
    }

    /* JADX INFO: renamed from: d0 */
    public static C6520o m28310d0() {
        return f25472C;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m28311A0() {
        return (this.f25477d & 16) == 16;
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m28312B0() {
        return (this.f25477d & UserVerificationMethods.USER_VERIFY_NONE) == 512;
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m28313C0() {
        return (this.f25477d & 128) == 128;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: G0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28290E0();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: H0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28292F0(this);
    }

    /* JADX INFO: renamed from: X */
    public C6509d m28316X(int i10) {
        return (C6509d) this.f25493z.get(i10);
    }

    /* JADX INFO: renamed from: Y */
    public int m28317Y() {
        return this.f25493z.size();
    }

    /* JADX INFO: renamed from: Z */
    public C6523r m28318Z(int i10) {
        return (C6523r) this.f25486s.get(i10);
    }

    /* JADX INFO: renamed from: a0 */
    public int m28319a0() {
        return this.f25486s.size();
    }

    /* JADX INFO: renamed from: b0 */
    public List m28320b0() {
        return this.f25487t;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25475B;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25477d & 2) == 2 ? C8293f.m35604o(1, this.f25479f) : 0;
        if ((this.f25477d & 4) == 4) {
            iM35604o += C8293f.m35604o(2, this.f25480i);
        }
        if ((this.f25477d & 8) == 8) {
            iM35604o += C8293f.m35607r(3, this.f25481n);
        }
        for (int i11 = 0; i11 < this.f25483p.size(); i11++) {
            iM35604o += C8293f.m35607r(4, (InterfaceC8303p) this.f25483p.get(i11));
        }
        if ((this.f25477d & 32) == 32) {
            iM35604o += C8293f.m35607r(5, this.f25484q);
        }
        if ((this.f25477d & 128) == 128) {
            iM35604o += C8293f.m35607r(6, this.f25489v);
        }
        if ((this.f25477d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            iM35604o += C8293f.m35604o(7, this.f25490w);
        }
        if ((this.f25477d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            iM35604o += C8293f.m35604o(8, this.f25491x);
        }
        if ((this.f25477d & 16) == 16) {
            iM35604o += C8293f.m35604o(9, this.f25482o);
        }
        if ((this.f25477d & 64) == 64) {
            iM35604o += C8293f.m35604o(10, this.f25485r);
        }
        if ((this.f25477d & 1) == 1) {
            iM35604o += C8293f.m35604o(11, this.f25478e);
        }
        for (int i12 = 0; i12 < this.f25486s.size(); i12++) {
            iM35604o += C8293f.m35607r(12, (InterfaceC8303p) this.f25486s.get(i12));
        }
        int iM35605p = 0;
        for (int i13 = 0; i13 < this.f25487t.size(); i13++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25487t.get(i13)).intValue());
        }
        int iM35605p2 = iM35604o + iM35605p;
        if (!m28320b0().isEmpty()) {
            iM35605p2 = iM35605p2 + 1 + C8293f.m35605p(iM35605p);
        }
        this.f25488u = iM35605p;
        int iM35605p3 = 0;
        for (int i14 = 0; i14 < this.f25492y.size(); i14++) {
            iM35605p3 += C8293f.m35605p(((Integer) this.f25492y.get(i14)).intValue());
        }
        int size = iM35605p2 + iM35605p3 + (m28336s0().size() * 2);
        for (int i15 = 0; i15 < this.f25493z.size(); i15++) {
            size += C8293f.m35607r(32, (InterfaceC8303p) this.f25493z.get(i15));
        }
        int iM35710u = size + m35710u() + this.f25476c.size();
        this.f25475B = iM35710u;
        return iM35710u;
    }

    /* JADX INFO: renamed from: c0 */
    public List m28321c0() {
        return this.f25486s;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25474A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m28339v0()) {
            this.f25474A = (byte) 0;
            return false;
        }
        if (m28343z0() && !m28329l0().mo27667d()) {
            this.f25474A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28334q0(); i10++) {
            if (!m28333p0(i10).mo27667d()) {
                this.f25474A = (byte) 0;
                return false;
            }
        }
        if (m28341x0() && !m28327j0().mo27667d()) {
            this.f25474A = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m28319a0(); i11++) {
            if (!m28318Z(i11).mo27667d()) {
                this.f25474A = (byte) 0;
                return false;
            }
        }
        if (m28313C0() && !m28332o0().mo27667d()) {
            this.f25474A = (byte) 0;
            return false;
        }
        for (int i12 = 0; i12 < m28317Y(); i12++) {
            if (!m28316X(i12).mo27667d()) {
                this.f25474A = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25474A = (byte) 1;
            return true;
        }
        this.f25474A = (byte) 0;
        return false;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: e0, reason: merged with bridge method [inline-methods] */
    public C6520o mo27854a() {
        return f25472C;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25477d & 2) == 2) {
            c8293f.m35632Z(1, this.f25479f);
        }
        if ((this.f25477d & 4) == 4) {
            c8293f.m35632Z(2, this.f25480i);
        }
        if ((this.f25477d & 8) == 8) {
            c8293f.m35635c0(3, this.f25481n);
        }
        for (int i10 = 0; i10 < this.f25483p.size(); i10++) {
            c8293f.m35635c0(4, (InterfaceC8303p) this.f25483p.get(i10));
        }
        if ((this.f25477d & 32) == 32) {
            c8293f.m35635c0(5, this.f25484q);
        }
        if ((this.f25477d & 128) == 128) {
            c8293f.m35635c0(6, this.f25489v);
        }
        if ((this.f25477d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            c8293f.m35632Z(7, this.f25490w);
        }
        if ((this.f25477d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            c8293f.m35632Z(8, this.f25491x);
        }
        if ((this.f25477d & 16) == 16) {
            c8293f.m35632Z(9, this.f25482o);
        }
        if ((this.f25477d & 64) == 64) {
            c8293f.m35632Z(10, this.f25485r);
        }
        if ((this.f25477d & 1) == 1) {
            c8293f.m35632Z(11, this.f25478e);
        }
        for (int i11 = 0; i11 < this.f25486s.size(); i11++) {
            c8293f.m35635c0(12, (InterfaceC8303p) this.f25486s.get(i11));
        }
        if (m28320b0().size() > 0) {
            c8293f.m35646n0(106);
            c8293f.m35646n0(this.f25488u);
        }
        for (int i12 = 0; i12 < this.f25487t.size(); i12++) {
            c8293f.m35633a0(((Integer) this.f25487t.get(i12)).intValue());
        }
        for (int i13 = 0; i13 < this.f25492y.size(); i13++) {
            c8293f.m35632Z(31, ((Integer) this.f25492y.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f25493z.size(); i14++) {
            c8293f.m35635c0(32, (InterfaceC8303p) this.f25493z.get(i14));
        }
        aVarM35715z.m35716a(19000, c8293f);
        c8293f.m35640h0(this.f25476c);
    }

    /* JADX INFO: renamed from: f0 */
    public int m28323f0() {
        return this.f25478e;
    }

    /* JADX INFO: renamed from: g0 */
    public int m28324g0() {
        return this.f25490w;
    }

    /* JADX INFO: renamed from: h0 */
    public int m28325h0() {
        return this.f25480i;
    }

    /* JADX INFO: renamed from: i0 */
    public int m28326i0() {
        return this.f25479f;
    }

    /* JADX INFO: renamed from: j0 */
    public C6523r m28327j0() {
        return this.f25484q;
    }

    /* JADX INFO: renamed from: k0 */
    public int m28328k0() {
        return this.f25485r;
    }

    /* JADX INFO: renamed from: l0 */
    public C6523r m28329l0() {
        return this.f25481n;
    }

    /* JADX INFO: renamed from: m0 */
    public int m28330m0() {
        return this.f25482o;
    }

    /* JADX INFO: renamed from: n0 */
    public int m28331n0() {
        return this.f25491x;
    }

    /* JADX INFO: renamed from: o0 */
    public C6527v m28332o0() {
        return this.f25489v;
    }

    /* JADX INFO: renamed from: p0 */
    public C6525t m28333p0(int i10) {
        return (C6525t) this.f25483p.get(i10);
    }

    /* JADX INFO: renamed from: q0 */
    public int m28334q0() {
        return this.f25483p.size();
    }

    /* JADX INFO: renamed from: r0 */
    public List m28335r0() {
        return this.f25483p;
    }

    /* JADX INFO: renamed from: s0 */
    public List m28336s0() {
        return this.f25492y;
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m28337t0() {
        return (this.f25477d & 1) == 1;
    }

    /* JADX INFO: renamed from: u0 */
    public boolean m28338u0() {
        return (this.f25477d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256;
    }

    /* JADX INFO: renamed from: v0 */
    public boolean m28339v0() {
        return (this.f25477d & 4) == 4;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m28340w0() {
        return (this.f25477d & 2) == 2;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m28341x0() {
        return (this.f25477d & 32) == 32;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m28342y0() {
        return (this.f25477d & 64) == 64;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m28343z0() {
        return (this.f25477d & 8) == 8;
    }

    private C6520o(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25488u = -1;
        this.f25474A = (byte) -1;
        this.f25475B = -1;
        this.f25476c = cVar.m35701j();
    }

    private C6520o(boolean z10) {
        this.f25488u = -1;
        this.f25474A = (byte) -1;
        this.f25475B = -1;
        this.f25476c = AbstractC8291d.f31375a;
    }

    private C6520o(C8292e c8292e, C8294g c8294g) {
        this.f25488u = -1;
        this.f25474A = (byte) -1;
        this.f25475B = -1;
        m28288D0();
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
                            this.f25477d |= 2;
                            this.f25479f = c8292e.m35573r();
                            continue;
                        case 16:
                            this.f25477d |= 4;
                            this.f25480i = c8292e.m35573r();
                            continue;
                        case 26:
                            C6523r.c cVarM28463B0 = (this.f25477d & 8) == 8 ? this.f25481n.mo27668e() : null;
                            C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25481n = c6523r;
                            if (cVarM28463B0 != null) {
                                cVarM28463B0.mo27694k(c6523r);
                                this.f25481n = cVarM28463B0.m28543s();
                            }
                            this.f25477d |= 8;
                            continue;
                        case 34:
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f25483p = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f25483p.add(c8292e.m35575t(C6525t.f25628u, c8294g));
                            continue;
                        case 42:
                            C6523r.c cVarM28463B1 = (this.f25477d & 32) == 32 ? this.f25484q.mo27668e() : null;
                            C6523r c6523r2 = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25484q = c6523r2;
                            if (cVarM28463B1 != null) {
                                cVarM28463B1.mo27694k(c6523r2);
                                this.f25484q = cVarM28463B1.m28543s();
                            }
                            this.f25477d |= 32;
                            continue;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            C6527v.b bVarM28711b0 = (this.f25477d & 128) == 128 ? this.f25489v.mo27668e() : null;
                            C6527v c6527v = (C6527v) c8292e.m35575t(C6527v.f25665t, c8294g);
                            this.f25489v = c6527v;
                            if (bVarM28711b0 != null) {
                                bVarM28711b0.mo27694k(c6527v);
                                this.f25489v = bVarM28711b0.m28721s();
                            }
                            this.f25477d |= 128;
                            continue;
                        case 56:
                            this.f25477d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            this.f25490w = c8292e.m35573r();
                            continue;
                        case 64:
                            this.f25477d |= UserVerificationMethods.USER_VERIFY_NONE;
                            this.f25491x = c8292e.m35573r();
                            continue;
                        case 72:
                            this.f25477d |= 16;
                            this.f25482o = c8292e.m35573r();
                            continue;
                        case 80:
                            this.f25477d |= 64;
                            this.f25485r = c8292e.m35573r();
                            continue;
                        case 88:
                            this.f25477d |= 1;
                            this.f25478e = c8292e.m35573r();
                            continue;
                        case 98:
                            int i12 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            i10 = i10;
                            if (i12 != 256) {
                                this.f25486s = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            this.f25486s.add(c8292e.m35575t(C6523r.f25546B, c8294g));
                            continue;
                        case 104:
                            int i13 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE;
                            i10 = i10;
                            if (i13 != 512) {
                                this.f25487t = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_NONE;
                            }
                            this.f25487t.add(Integer.valueOf(c8292e.m35573r()));
                            continue;
                        case 106:
                            int iM35564i = c8292e.m35564i(c8292e.m35580z());
                            int i14 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE;
                            i10 = i10;
                            if (i14 != 512) {
                                i10 = i10;
                                if (c8292e.m35561e() > 0) {
                                    this.f25487t = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_NONE;
                                }
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25487t.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i);
                            continue;
                        case 248:
                            int i15 = (i10 == true ? 1 : 0) & 8192;
                            i10 = i10;
                            if (i15 != 8192) {
                                this.f25492y = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 8192;
                            }
                            this.f25492y.add(Integer.valueOf(c8292e.m35573r()));
                            continue;
                        case 250:
                            int iM35564i2 = c8292e.m35564i(c8292e.m35580z());
                            int i16 = (i10 == true ? 1 : 0) & 8192;
                            i10 = i10;
                            if (i16 != 8192) {
                                i10 = i10;
                                if (c8292e.m35561e() > 0) {
                                    this.f25492y = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 8192;
                                }
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25492y.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i2);
                            continue;
                        case 258:
                            int i17 = (i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE;
                            i10 = i10;
                            if (i17 != 16384) {
                                this.f25493z = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            this.f25493z.add(c8292e.m35575t(C6509d.f25292o, c8294g));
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
                if (((i10 == true ? 1 : 0) & 32) == 32) {
                    this.f25483p = Collections.unmodifiableList(this.f25483p);
                }
                if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                    this.f25486s = Collections.unmodifiableList(this.f25486s);
                }
                if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                    this.f25487t = Collections.unmodifiableList(this.f25487t);
                }
                if (((i10 == true ? 1 : 0) & 8192) == 8192) {
                    this.f25492y = Collections.unmodifiableList(this.f25492y);
                }
                if (((i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                    this.f25493z = Collections.unmodifiableList(this.f25493z);
                }
                try {
                    c8293fM35588I.m35616H();
                } catch (IOException unused) {
                } finally {
                    this.f25476c = bVarM35518q.m35535i();
                }
                mo35699m();
                throw th;
            }
        }
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f25483p = Collections.unmodifiableList(this.f25483p);
        }
        if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            this.f25486s = Collections.unmodifiableList(this.f25486s);
        }
        if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            this.f25487t = Collections.unmodifiableList(this.f25487t);
        }
        if (((i10 == true ? 1 : 0) & 8192) == 8192) {
            this.f25492y = Collections.unmodifiableList(this.f25492y);
        }
        if (((i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
            this.f25493z = Collections.unmodifiableList(this.f25493z);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25476c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.o$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25494d;

        /* JADX INFO: renamed from: i */
        private int f25497i;

        /* JADX INFO: renamed from: o */
        private int f25499o;

        /* JADX INFO: renamed from: p */
        private List f25500p;

        /* JADX INFO: renamed from: q */
        private C6523r f25501q;

        /* JADX INFO: renamed from: r */
        private int f25502r;

        /* JADX INFO: renamed from: s */
        private List f25503s;

        /* JADX INFO: renamed from: t */
        private List f25504t;

        /* JADX INFO: renamed from: u */
        private C6527v f25505u;

        /* JADX INFO: renamed from: v */
        private int f25506v;

        /* JADX INFO: renamed from: w */
        private int f25507w;

        /* JADX INFO: renamed from: x */
        private List f25508x;

        /* JADX INFO: renamed from: y */
        private List f25509y;

        /* JADX INFO: renamed from: e */
        private int f25495e = 518;

        /* JADX INFO: renamed from: f */
        private int f25496f = 2054;

        /* JADX INFO: renamed from: n */
        private C6523r f25498n = C6523r.m28458Y();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25500p = list;
            this.f25501q = C6523r.m28458Y();
            this.f25503s = list;
            this.f25504t = list;
            this.f25505u = C6527v.m28693J();
            this.f25508x = list;
            this.f25509y = list;
            m28345A();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28347u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28348v() {
            if ((this.f25494d & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                this.f25509y = new ArrayList(this.f25509y);
                this.f25494d |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m28349w() {
            if ((this.f25494d & UserVerificationMethods.USER_VERIFY_NONE) != 512) {
                this.f25504t = new ArrayList(this.f25504t);
                this.f25494d |= UserVerificationMethods.USER_VERIFY_NONE;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m28350x() {
            if ((this.f25494d & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                this.f25503s = new ArrayList(this.f25503s);
                this.f25494d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m28351y() {
            if ((this.f25494d & 32) != 32) {
                this.f25500p = new ArrayList(this.f25500p);
                this.f25494d |= 32;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m28352z() {
            if ((this.f25494d & 8192) != 8192) {
                this.f25508x = new ArrayList(this.f25508x);
                this.f25494d |= 8192;
            }
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6520o c6520o) {
            if (c6520o == C6520o.m28310d0()) {
                return this;
            }
            if (c6520o.m28337t0()) {
                m28358G(c6520o.m28323f0());
            }
            if (c6520o.m28340w0()) {
                m28361J(c6520o.m28326i0());
            }
            if (c6520o.m28339v0()) {
                m28360I(c6520o.m28325h0());
            }
            if (c6520o.m28343z0()) {
                m28356E(c6520o.m28329l0());
            }
            if (c6520o.m28311A0()) {
                m28363L(c6520o.m28330m0());
            }
            if (!c6520o.f25483p.isEmpty()) {
                if (this.f25500p.isEmpty()) {
                    this.f25500p = c6520o.f25483p;
                    this.f25494d &= -33;
                } else {
                    m28351y();
                    this.f25500p.addAll(c6520o.f25483p);
                }
            }
            if (c6520o.m28341x0()) {
                m28355D(c6520o.m28327j0());
            }
            if (c6520o.m28342y0()) {
                m28362K(c6520o.m28328k0());
            }
            if (!c6520o.f25486s.isEmpty()) {
                if (this.f25503s.isEmpty()) {
                    this.f25503s = c6520o.f25486s;
                    this.f25494d &= -257;
                } else {
                    m28350x();
                    this.f25503s.addAll(c6520o.f25486s);
                }
            }
            if (!c6520o.f25487t.isEmpty()) {
                if (this.f25504t.isEmpty()) {
                    this.f25504t = c6520o.f25487t;
                    this.f25494d &= -513;
                } else {
                    m28349w();
                    this.f25504t.addAll(c6520o.f25487t);
                }
            }
            if (c6520o.m28313C0()) {
                m28357F(c6520o.m28332o0());
            }
            if (c6520o.m28338u0()) {
                m28359H(c6520o.m28324g0());
            }
            if (c6520o.m28312B0()) {
                m28364M(c6520o.m28331n0());
            }
            if (!c6520o.f25492y.isEmpty()) {
                if (this.f25508x.isEmpty()) {
                    this.f25508x = c6520o.f25492y;
                    this.f25494d &= -8193;
                } else {
                    m28352z();
                    this.f25508x.addAll(c6520o.f25492y);
                }
            }
            if (!c6520o.f25493z.isEmpty()) {
                if (this.f25509y.isEmpty()) {
                    this.f25509y = c6520o.f25493z;
                    this.f25494d &= -16385;
                } else {
                    m28348v();
                    this.f25509y.addAll(c6520o.f25493z);
                }
            }
            m35706p(c6520o);
            m35702l(m35701j().m35519b(c6520o.f25476c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6520o c6520o = null;
            try {
                try {
                    C6520o c6520o2 = (C6520o) C6520o.f25473D.mo27673c(c8292e, c8294g);
                    if (c6520o2 != null) {
                        mo27694k(c6520o2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6520o c6520o3 = (C6520o) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6520o = c6520o3;
                        if (c6520o != null) {
                            mo27694k(c6520o);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6520o != null) {
                    mo27694k(c6520o);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: D */
        public b m28355D(C6523r c6523r) {
            if ((this.f25494d & 64) != 64 || this.f25501q == C6523r.m28458Y()) {
                this.f25501q = c6523r;
            } else {
                this.f25501q = C6523r.m28461z0(this.f25501q).mo27694k(c6523r).m28543s();
            }
            this.f25494d |= 64;
            return this;
        }

        /* JADX INFO: renamed from: E */
        public b m28356E(C6523r c6523r) {
            if ((this.f25494d & 8) != 8 || this.f25498n == C6523r.m28458Y()) {
                this.f25498n = c6523r;
            } else {
                this.f25498n = C6523r.m28461z0(this.f25498n).mo27694k(c6523r).m28543s();
            }
            this.f25494d |= 8;
            return this;
        }

        /* JADX INFO: renamed from: F */
        public b m28357F(C6527v c6527v) {
            if ((this.f25494d & UserVerificationMethods.USER_VERIFY_ALL) != 1024 || this.f25505u == C6527v.m28693J()) {
                this.f25505u = c6527v;
            } else {
                this.f25505u = C6527v.m28696Z(this.f25505u).mo27694k(c6527v).m28721s();
            }
            this.f25494d |= UserVerificationMethods.USER_VERIFY_ALL;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m28358G(int i10) {
            this.f25494d |= 1;
            this.f25495e = i10;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m28359H(int i10) {
            this.f25494d |= 2048;
            this.f25506v = i10;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m28360I(int i10) {
            this.f25494d |= 4;
            this.f25497i = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m28361J(int i10) {
            this.f25494d |= 2;
            this.f25496f = i10;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m28362K(int i10) {
            this.f25494d |= 128;
            this.f25502r = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m28363L(int i10) {
            this.f25494d |= 16;
            this.f25499o = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m28364M(int i10) {
            this.f25494d |= 4096;
            this.f25507w = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6520o build() {
            C6520o c6520oM28366s = m28366s();
            if (c6520oM28366s.mo27667d()) {
                return c6520oM28366s;
            }
            throw AbstractC8288a.a.m35499h(c6520oM28366s);
        }

        /* JADX INFO: renamed from: s */
        public C6520o m28366s() {
            C6520o c6520o = new C6520o(this);
            int i10 = this.f25494d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6520o.f25478e = this.f25495e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6520o.f25479f = this.f25496f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6520o.f25480i = this.f25497i;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6520o.f25481n = this.f25498n;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c6520o.f25482o = this.f25499o;
            if ((this.f25494d & 32) == 32) {
                this.f25500p = Collections.unmodifiableList(this.f25500p);
                this.f25494d &= -33;
            }
            c6520o.f25483p = this.f25500p;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c6520o.f25484q = this.f25501q;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c6520o.f25485r = this.f25502r;
            if ((this.f25494d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                this.f25503s = Collections.unmodifiableList(this.f25503s);
                this.f25494d &= -257;
            }
            c6520o.f25486s = this.f25503s;
            if ((this.f25494d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                this.f25504t = Collections.unmodifiableList(this.f25504t);
                this.f25494d &= -513;
            }
            c6520o.f25487t = this.f25504t;
            if ((i10 & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                i11 |= 128;
            }
            c6520o.f25489v = this.f25505u;
            if ((i10 & 2048) == 2048) {
                i11 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
            c6520o.f25490w = this.f25506v;
            if ((i10 & 4096) == 4096) {
                i11 |= UserVerificationMethods.USER_VERIFY_NONE;
            }
            c6520o.f25491x = this.f25507w;
            if ((this.f25494d & 8192) == 8192) {
                this.f25508x = Collections.unmodifiableList(this.f25508x);
                this.f25494d &= -8193;
            }
            c6520o.f25492y = this.f25508x;
            if ((this.f25494d & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                this.f25509y = Collections.unmodifiableList(this.f25509y);
                this.f25494d &= -16385;
            }
            c6520o.f25493z = this.f25509y;
            c6520o.f25477d = i11;
            return c6520o;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28347u().mo27694k(m28366s());
        }

        /* JADX INFO: renamed from: A */
        private void m28345A() {
        }
    }
}
