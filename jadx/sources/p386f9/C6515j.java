package p386f9;

import com.appsflyer.attribution.RequestError;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;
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

/* JADX INFO: renamed from: f9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6515j extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: C */
    private static final C6515j f25388C;

    /* JADX INFO: renamed from: D */
    public static InterfaceC8305r f25389D = new a();

    /* JADX INFO: renamed from: A */
    private byte f25390A;

    /* JADX INFO: renamed from: B */
    private int f25391B;

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25392c;

    /* JADX INFO: renamed from: d */
    private int f25393d;

    /* JADX INFO: renamed from: e */
    private int f25394e;

    /* JADX INFO: renamed from: f */
    private int f25395f;

    /* JADX INFO: renamed from: i */
    private int f25396i;

    /* JADX INFO: renamed from: n */
    private C6523r f25397n;

    /* JADX INFO: renamed from: o */
    private int f25398o;

    /* JADX INFO: renamed from: p */
    private List f25399p;

    /* JADX INFO: renamed from: q */
    private C6523r f25400q;

    /* JADX INFO: renamed from: r */
    private int f25401r;

    /* JADX INFO: renamed from: s */
    private List f25402s;

    /* JADX INFO: renamed from: t */
    private List f25403t;

    /* JADX INFO: renamed from: u */
    private int f25404u;

    /* JADX INFO: renamed from: v */
    private List f25405v;

    /* JADX INFO: renamed from: w */
    private C6526u f25406w;

    /* JADX INFO: renamed from: x */
    private List f25407x;

    /* JADX INFO: renamed from: y */
    private C6511f f25408y;

    /* JADX INFO: renamed from: z */
    private List f25409z;

    /* JADX INFO: renamed from: f9.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6515j mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6515j(c8292e, c8294g);
        }
    }

    static {
        C6515j c6515j = new C6515j(true);
        f25388C = c6515j;
        c6515j.m28118F0();
    }

    /* JADX INFO: renamed from: F0 */
    private void m28118F0() {
        this.f25394e = 6;
        this.f25395f = 6;
        this.f25396i = 0;
        this.f25397n = C6523r.m28458Y();
        this.f25398o = 0;
        List list = Collections.EMPTY_LIST;
        this.f25399p = list;
        this.f25400q = C6523r.m28458Y();
        this.f25401r = 0;
        this.f25402s = list;
        this.f25403t = list;
        this.f25405v = list;
        this.f25406w = C6526u.m28666x();
        this.f25407x = list;
        this.f25408y = C6511f.m27987v();
        this.f25409z = list;
    }

    /* JADX INFO: renamed from: G0 */
    public static b m28120G0() {
        return b.m28179u();
    }

    /* JADX INFO: renamed from: H0 */
    public static b m28122H0(C6515j c6515j) {
        return m28120G0().mo27694k(c6515j);
    }

    /* JADX INFO: renamed from: J0 */
    public static C6515j m28125J0(InputStream inputStream, C8294g c8294g) {
        return (C6515j) f25389D.mo35502a(inputStream, c8294g);
    }

    /* JADX INFO: renamed from: f0 */
    public static C6515j m28140f0() {
        return f25388C;
    }

    /* JADX INFO: renamed from: A0 */
    public boolean m28141A0() {
        return (this.f25393d & 32) == 32;
    }

    /* JADX INFO: renamed from: B0 */
    public boolean m28142B0() {
        return (this.f25393d & 64) == 64;
    }

    /* JADX INFO: renamed from: C0 */
    public boolean m28143C0() {
        return (this.f25393d & 8) == 8;
    }

    /* JADX INFO: renamed from: D0 */
    public boolean m28144D0() {
        return (this.f25393d & 16) == 16;
    }

    /* JADX INFO: renamed from: E0 */
    public boolean m28145E0() {
        return (this.f25393d & 128) == 128;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: I0, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m28120G0();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: K0, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m28122H0(this);
    }

    /* JADX INFO: renamed from: Y */
    public C6509d m28148Y(int i10) {
        return (C6509d) this.f25409z.get(i10);
    }

    /* JADX INFO: renamed from: Z */
    public int m28149Z() {
        return this.f25409z.size();
    }

    /* JADX INFO: renamed from: a0 */
    public C6523r m28150a0(int i10) {
        return (C6523r) this.f25402s.get(i10);
    }

    /* JADX INFO: renamed from: b0 */
    public int m28151b0() {
        return this.f25402s.size();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25391B;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25393d & 2) == 2 ? C8293f.m35604o(1, this.f25395f) : 0;
        if ((this.f25393d & 4) == 4) {
            iM35604o += C8293f.m35604o(2, this.f25396i);
        }
        if ((this.f25393d & 8) == 8) {
            iM35604o += C8293f.m35607r(3, this.f25397n);
        }
        for (int i11 = 0; i11 < this.f25399p.size(); i11++) {
            iM35604o += C8293f.m35607r(4, (InterfaceC8303p) this.f25399p.get(i11));
        }
        if ((this.f25393d & 32) == 32) {
            iM35604o += C8293f.m35607r(5, this.f25400q);
        }
        for (int i12 = 0; i12 < this.f25405v.size(); i12++) {
            iM35604o += C8293f.m35607r(6, (InterfaceC8303p) this.f25405v.get(i12));
        }
        if ((this.f25393d & 16) == 16) {
            iM35604o += C8293f.m35604o(7, this.f25398o);
        }
        if ((this.f25393d & 64) == 64) {
            iM35604o += C8293f.m35604o(8, this.f25401r);
        }
        if ((this.f25393d & 1) == 1) {
            iM35604o += C8293f.m35604o(9, this.f25394e);
        }
        for (int i13 = 0; i13 < this.f25402s.size(); i13++) {
            iM35604o += C8293f.m35607r(10, (InterfaceC8303p) this.f25402s.get(i13));
        }
        int iM35605p = 0;
        for (int i14 = 0; i14 < this.f25403t.size(); i14++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25403t.get(i14)).intValue());
        }
        int iM35607r = iM35604o + iM35605p;
        if (!m28152c0().isEmpty()) {
            iM35607r = iM35607r + 1 + C8293f.m35605p(iM35605p);
        }
        this.f25404u = iM35605p;
        if ((this.f25393d & 128) == 128) {
            iM35607r += C8293f.m35607r(30, this.f25406w);
        }
        int iM35605p2 = 0;
        for (int i15 = 0; i15 < this.f25407x.size(); i15++) {
            iM35605p2 += C8293f.m35605p(((Integer) this.f25407x.get(i15)).intValue());
        }
        int size = iM35607r + iM35605p2 + (m28170v0().size() * 2);
        if ((this.f25393d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            size += C8293f.m35607r(32, this.f25408y);
        }
        for (int i16 = 0; i16 < this.f25409z.size(); i16++) {
            size += C8293f.m35607r(33, (InterfaceC8303p) this.f25409z.get(i16));
        }
        int iM35710u = size + m35710u() + this.f25392c.size();
        this.f25391B = iM35710u;
        return iM35710u;
    }

    /* JADX INFO: renamed from: c0 */
    public List m28152c0() {
        return this.f25403t;
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25390A;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m28173y0()) {
            this.f25390A = (byte) 0;
            return false;
        }
        if (m28143C0() && !m28161m0().mo27667d()) {
            this.f25390A = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m28164p0(); i10++) {
            if (!m28163o0(i10).mo27667d()) {
                this.f25390A = (byte) 0;
                return false;
            }
        }
        if (m28141A0() && !m28159k0().mo27667d()) {
            this.f25390A = (byte) 0;
            return false;
        }
        for (int i11 = 0; i11 < m28151b0(); i11++) {
            if (!m28150a0(i11).mo27667d()) {
                this.f25390A = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m28168t0(); i12++) {
            if (!m28167s0(i12).mo27667d()) {
                this.f25390A = (byte) 0;
                return false;
            }
        }
        if (m28145E0() && !m28166r0().mo27667d()) {
            this.f25390A = (byte) 0;
            return false;
        }
        if (m28171w0() && !m28154e0().mo27667d()) {
            this.f25390A = (byte) 0;
            return false;
        }
        for (int i13 = 0; i13 < m28149Z(); i13++) {
            if (!m28148Y(i13).mo27667d()) {
                this.f25390A = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25390A = (byte) 1;
            return true;
        }
        this.f25390A = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: d0 */
    public List m28153d0() {
        return this.f25402s;
    }

    /* JADX INFO: renamed from: e0 */
    public C6511f m28154e0() {
        return this.f25408y;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25393d & 2) == 2) {
            c8293f.m35632Z(1, this.f25395f);
        }
        if ((this.f25393d & 4) == 4) {
            c8293f.m35632Z(2, this.f25396i);
        }
        if ((this.f25393d & 8) == 8) {
            c8293f.m35635c0(3, this.f25397n);
        }
        for (int i10 = 0; i10 < this.f25399p.size(); i10++) {
            c8293f.m35635c0(4, (InterfaceC8303p) this.f25399p.get(i10));
        }
        if ((this.f25393d & 32) == 32) {
            c8293f.m35635c0(5, this.f25400q);
        }
        for (int i11 = 0; i11 < this.f25405v.size(); i11++) {
            c8293f.m35635c0(6, (InterfaceC8303p) this.f25405v.get(i11));
        }
        if ((this.f25393d & 16) == 16) {
            c8293f.m35632Z(7, this.f25398o);
        }
        if ((this.f25393d & 64) == 64) {
            c8293f.m35632Z(8, this.f25401r);
        }
        if ((this.f25393d & 1) == 1) {
            c8293f.m35632Z(9, this.f25394e);
        }
        for (int i12 = 0; i12 < this.f25402s.size(); i12++) {
            c8293f.m35635c0(10, (InterfaceC8303p) this.f25402s.get(i12));
        }
        if (m28152c0().size() > 0) {
            c8293f.m35646n0(90);
            c8293f.m35646n0(this.f25404u);
        }
        for (int i13 = 0; i13 < this.f25403t.size(); i13++) {
            c8293f.m35633a0(((Integer) this.f25403t.get(i13)).intValue());
        }
        if ((this.f25393d & 128) == 128) {
            c8293f.m35635c0(30, this.f25406w);
        }
        for (int i14 = 0; i14 < this.f25407x.size(); i14++) {
            c8293f.m35632Z(31, ((Integer) this.f25407x.get(i14)).intValue());
        }
        if ((this.f25393d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            c8293f.m35635c0(32, this.f25408y);
        }
        for (int i15 = 0; i15 < this.f25409z.size(); i15++) {
            c8293f.m35635c0(33, (InterfaceC8303p) this.f25409z.get(i15));
        }
        aVarM35715z.m35716a(19000, c8293f);
        c8293f.m35640h0(this.f25392c);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public C6515j mo27854a() {
        return f25388C;
    }

    /* JADX INFO: renamed from: h0 */
    public int m28156h0() {
        return this.f25394e;
    }

    /* JADX INFO: renamed from: i0 */
    public int m28157i0() {
        return this.f25396i;
    }

    /* JADX INFO: renamed from: j0 */
    public int m28158j0() {
        return this.f25395f;
    }

    /* JADX INFO: renamed from: k0 */
    public C6523r m28159k0() {
        return this.f25400q;
    }

    /* JADX INFO: renamed from: l0 */
    public int m28160l0() {
        return this.f25401r;
    }

    /* JADX INFO: renamed from: m0 */
    public C6523r m28161m0() {
        return this.f25397n;
    }

    /* JADX INFO: renamed from: n0 */
    public int m28162n0() {
        return this.f25398o;
    }

    /* JADX INFO: renamed from: o0 */
    public C6525t m28163o0(int i10) {
        return (C6525t) this.f25399p.get(i10);
    }

    /* JADX INFO: renamed from: p0 */
    public int m28164p0() {
        return this.f25399p.size();
    }

    /* JADX INFO: renamed from: q0 */
    public List m28165q0() {
        return this.f25399p;
    }

    /* JADX INFO: renamed from: r0 */
    public C6526u m28166r0() {
        return this.f25406w;
    }

    /* JADX INFO: renamed from: s0 */
    public C6527v m28167s0(int i10) {
        return (C6527v) this.f25405v.get(i10);
    }

    /* JADX INFO: renamed from: t0 */
    public int m28168t0() {
        return this.f25405v.size();
    }

    /* JADX INFO: renamed from: u0 */
    public List m28169u0() {
        return this.f25405v;
    }

    /* JADX INFO: renamed from: v0 */
    public List m28170v0() {
        return this.f25407x;
    }

    /* JADX INFO: renamed from: w0 */
    public boolean m28171w0() {
        return (this.f25393d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256;
    }

    /* JADX INFO: renamed from: x0 */
    public boolean m28172x0() {
        return (this.f25393d & 1) == 1;
    }

    /* JADX INFO: renamed from: y0 */
    public boolean m28173y0() {
        return (this.f25393d & 4) == 4;
    }

    /* JADX INFO: renamed from: z0 */
    public boolean m28174z0() {
        return (this.f25393d & 2) == 2;
    }

    private C6515j(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25404u = -1;
        this.f25390A = (byte) -1;
        this.f25391B = -1;
        this.f25392c = cVar.m35701j();
    }

    private C6515j(boolean z10) {
        this.f25404u = -1;
        this.f25390A = (byte) -1;
        this.f25391B = -1;
        this.f25392c = AbstractC8291d.f31375a;
    }

    private C6515j(C8292e c8292e, C8294g c8294g) {
        boolean z10;
        this.f25404u = -1;
        this.f25390A = (byte) -1;
        this.f25391B = -1;
        m28118F0();
        AbstractC8291d.b bVarM35518q = AbstractC8291d.m35518q();
        boolean z11 = true;
        C8293f c8293fM35588I = C8293f.m35588I(bVarM35518q, 1);
        boolean z12 = false;
        int i10 = 0;
        while (!z12) {
            try {
                try {
                    int iM35554J = c8292e.m35554J();
                    switch (iM35554J) {
                        case 0:
                            z10 = z11;
                            z12 = z10;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 8:
                            z10 = z11;
                            this.f25393d |= 2;
                            this.f25395f = c8292e.m35573r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 16:
                            z10 = z11;
                            this.f25393d |= 4;
                            this.f25396i = c8292e.m35573r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 26:
                            z10 = z11;
                            C6523r.c cVarM28463B0 = (this.f25393d & 8) == 8 ? this.f25397n.mo27668e() : null;
                            C6523r c6523r = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25397n = c6523r;
                            if (cVarM28463B0 != null) {
                                cVarM28463B0.mo27694k(c6523r);
                                this.f25397n = cVarM28463B0.m28543s();
                            }
                            this.f25393d |= 8;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 34:
                            z10 = z11;
                            int i11 = (i10 == true ? 1 : 0) & 32;
                            i10 = i10;
                            if (i11 != 32) {
                                this.f25399p = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 32;
                            }
                            this.f25399p.add(c8292e.m35575t(C6525t.f25628u, c8294g));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 42:
                            z10 = z11;
                            C6523r.c cVarM28463B1 = (this.f25393d & 32) == 32 ? this.f25400q.mo27668e() : null;
                            C6523r c6523r2 = (C6523r) c8292e.m35575t(C6523r.f25546B, c8294g);
                            this.f25400q = c6523r2;
                            if (cVarM28463B1 != null) {
                                cVarM28463B1.mo27694k(c6523r2);
                                this.f25400q = cVarM28463B1.m28543s();
                            }
                            this.f25393d |= 32;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case RequestError.RESPONSE_CODE_FAILURE /* 50 */:
                            z10 = z11;
                            int i12 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_ALL;
                            i10 = i10;
                            if (i12 != 1024) {
                                this.f25405v = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_ALL;
                            }
                            this.f25405v.add(c8292e.m35575t(C6527v.f25665t, c8294g));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 56:
                            z10 = z11;
                            this.f25393d |= 16;
                            this.f25398o = c8292e.m35573r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 64:
                            z10 = z11;
                            this.f25393d |= 64;
                            this.f25401r = c8292e.m35573r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 72:
                            z10 = z11;
                            this.f25393d |= 1;
                            this.f25394e = c8292e.m35573r();
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 82:
                            z10 = z11;
                            int i13 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            i10 = i10;
                            if (i13 != 256) {
                                this.f25402s = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            }
                            this.f25402s.add(c8292e.m35575t(C6523r.f25546B, c8294g));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 88:
                            z10 = z11;
                            int i14 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE;
                            i10 = i10;
                            if (i14 != 512) {
                                this.f25403t = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_NONE;
                            }
                            this.f25403t.add(Integer.valueOf(c8292e.m35573r()));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 90:
                            z10 = z11;
                            int iM35564i = c8292e.m35564i(c8292e.m35580z());
                            int i15 = (i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE;
                            i10 = i10;
                            if (i15 != 512) {
                                i10 = i10;
                                if (c8292e.m35561e() > 0) {
                                    this.f25403t = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | UserVerificationMethods.USER_VERIFY_NONE;
                                }
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25403t.add(Integer.valueOf(c8292e.m35573r()));
                            }
                            c8292e.m35563h(iM35564i);
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 242:
                            z10 = z11;
                            C6526u.b bVarM28671H = (this.f25393d & 128) == 128 ? this.f25406w.mo27668e() : null;
                            C6526u c6526u = (C6526u) c8292e.m35575t(C6526u.f25654o, c8294g);
                            this.f25406w = c6526u;
                            if (bVarM28671H != null) {
                                bVarM28671H.mo27694k(c6526u);
                                this.f25406w = bVarM28671H.m28680o();
                            }
                            this.f25393d |= 128;
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 248:
                            z10 = z11;
                            int i16 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i16 != 4096) {
                                this.f25407x = new ArrayList();
                                i10 = (i10 == true ? 1 : 0) | 4096;
                            }
                            this.f25407x.add(Integer.valueOf(c8292e.m35573r()));
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 250:
                            int iM35564i2 = c8292e.m35564i(c8292e.m35580z());
                            int i17 = (i10 == true ? 1 : 0) & 4096;
                            i10 = i10;
                            if (i17 != 4096) {
                                i10 = i10;
                                if (c8292e.m35561e() > 0) {
                                    this.f25407x = new ArrayList();
                                    i10 = (i10 == true ? 1 : 0) | 4096;
                                }
                            }
                            while (c8292e.m35561e() > 0) {
                                this.f25407x.add(Integer.valueOf(c8292e.m35573r()));
                                z11 = z11;
                            }
                            z10 = z11;
                            c8292e.m35563h(iM35564i2);
                            continue;
                            z11 = z10;
                            i10 = i10;
                            break;
                        case 258:
                            C6511f.b bVarM27991C = (this.f25393d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256 ? this.f25408y.mo27668e() : null;
                            C6511f c6511f = (C6511f) c8292e.m35575t(C6511f.f25318i, c8294g);
                            this.f25408y = c6511f;
                            if (bVarM27991C != null) {
                                bVarM27991C.mo27694k(c6511f);
                                this.f25408y = bVarM27991C.m28000o();
                            }
                            this.f25393d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
                            i10 = i10;
                            break;
                        case 266:
                            int i18 = (i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE;
                            int i19 = i10;
                            if (i18 != 16384) {
                                this.f25409z = new ArrayList();
                                i19 = (i10 == true ? 1 : 0) | Http2.INITIAL_MAX_FRAME_SIZE;
                            }
                            this.f25409z.add(c8292e.m35575t(C6509d.f25292o, c8294g));
                            i10 = i19;
                            break;
                        default:
                            i10 = i10;
                            if (!mo35700p(c8292e, c8293fM35588I, c8294g, iM35554J)) {
                                z12 = z11;
                                z10 = z12;
                            }
                            z11 = z10;
                            i10 = i10;
                            break;
                    }
                    z10 = z11;
                    z11 = z10;
                    i10 = i10;
                } catch (Throwable th) {
                    if (((i10 == true ? 1 : 0) & 32) == 32) {
                        this.f25399p = Collections.unmodifiableList(this.f25399p);
                    }
                    if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                        this.f25405v = Collections.unmodifiableList(this.f25405v);
                    }
                    if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                        this.f25402s = Collections.unmodifiableList(this.f25402s);
                    }
                    if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                        this.f25403t = Collections.unmodifiableList(this.f25403t);
                    }
                    if (((i10 == true ? 1 : 0) & 4096) == 4096) {
                        this.f25407x = Collections.unmodifiableList(this.f25407x);
                    }
                    if (((i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                        this.f25409z = Collections.unmodifiableList(this.f25409z);
                    }
                    try {
                        c8293fM35588I.m35616H();
                    } catch (IOException unused) {
                    } finally {
                        this.f25392c = bVarM35518q.m35535i();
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
        if (((i10 == true ? 1 : 0) & 32) == 32) {
            this.f25399p = Collections.unmodifiableList(this.f25399p);
        }
        if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
            this.f25405v = Collections.unmodifiableList(this.f25405v);
        }
        if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
            this.f25402s = Collections.unmodifiableList(this.f25402s);
        }
        if (((i10 == true ? 1 : 0) & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
            this.f25403t = Collections.unmodifiableList(this.f25403t);
        }
        if (((i10 == true ? 1 : 0) & 4096) == 4096) {
            this.f25407x = Collections.unmodifiableList(this.f25407x);
        }
        if (((i10 == true ? 1 : 0) & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
            this.f25409z = Collections.unmodifiableList(this.f25409z);
        }
        try {
            c8293fM35588I.m35616H();
        } catch (IOException unused2) {
        } finally {
            this.f25392c = bVarM35518q.m35535i();
        }
        mo35699m();
    }

    /* JADX INFO: renamed from: f9.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: d */
        private int f25410d;

        /* JADX INFO: renamed from: i */
        private int f25413i;

        /* JADX INFO: renamed from: o */
        private int f25415o;

        /* JADX INFO: renamed from: p */
        private List f25416p;

        /* JADX INFO: renamed from: q */
        private C6523r f25417q;

        /* JADX INFO: renamed from: r */
        private int f25418r;

        /* JADX INFO: renamed from: s */
        private List f25419s;

        /* JADX INFO: renamed from: t */
        private List f25420t;

        /* JADX INFO: renamed from: u */
        private List f25421u;

        /* JADX INFO: renamed from: v */
        private C6526u f25422v;

        /* JADX INFO: renamed from: w */
        private List f25423w;

        /* JADX INFO: renamed from: x */
        private C6511f f25424x;

        /* JADX INFO: renamed from: y */
        private List f25425y;

        /* JADX INFO: renamed from: e */
        private int f25411e = 6;

        /* JADX INFO: renamed from: f */
        private int f25412f = 6;

        /* JADX INFO: renamed from: n */
        private C6523r f25414n = C6523r.m28458Y();

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25416p = list;
            this.f25417q = C6523r.m28458Y();
            this.f25419s = list;
            this.f25420t = list;
            this.f25421u = list;
            this.f25422v = C6526u.m28666x();
            this.f25423w = list;
            this.f25424x = C6511f.m27987v();
            this.f25425y = list;
            m28177B();
        }

        /* JADX INFO: renamed from: A */
        private void m28176A() {
            if ((this.f25410d & 4096) != 4096) {
                this.f25423w = new ArrayList(this.f25423w);
                this.f25410d |= 4096;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m28179u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m28180v() {
            if ((this.f25410d & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                this.f25425y = new ArrayList(this.f25425y);
                this.f25410d |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m28181w() {
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_NONE) != 512) {
                this.f25420t = new ArrayList(this.f25420t);
                this.f25410d |= UserVerificationMethods.USER_VERIFY_NONE;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m28182x() {
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                this.f25419s = new ArrayList(this.f25419s);
                this.f25410d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m28183y() {
            if ((this.f25410d & 32) != 32) {
                this.f25416p = new ArrayList(this.f25416p);
                this.f25410d |= 32;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m28184z() {
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_ALL) != 1024) {
                this.f25421u = new ArrayList(this.f25421u);
                this.f25410d |= UserVerificationMethods.USER_VERIFY_ALL;
            }
        }

        /* JADX INFO: renamed from: C */
        public b m28185C(C6511f c6511f) {
            if ((this.f25410d & 8192) != 8192 || this.f25424x == C6511f.m27987v()) {
                this.f25424x = c6511f;
            } else {
                this.f25424x = C6511f.m27983A(this.f25424x).mo27694k(c6511f).m28000o();
            }
            this.f25410d |= 8192;
            return this;
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6515j c6515j) {
            if (c6515j == C6515j.m28140f0()) {
                return this;
            }
            if (c6515j.m28172x0()) {
                m28191I(c6515j.m28156h0());
            }
            if (c6515j.m28174z0()) {
                m28193K(c6515j.m28158j0());
            }
            if (c6515j.m28173y0()) {
                m28192J(c6515j.m28157i0());
            }
            if (c6515j.m28143C0()) {
                m28189G(c6515j.m28161m0());
            }
            if (c6515j.m28144D0()) {
                m28195M(c6515j.m28162n0());
            }
            if (!c6515j.f25399p.isEmpty()) {
                if (this.f25416p.isEmpty()) {
                    this.f25416p = c6515j.f25399p;
                    this.f25410d &= -33;
                } else {
                    m28183y();
                    this.f25416p.addAll(c6515j.f25399p);
                }
            }
            if (c6515j.m28141A0()) {
                m28188F(c6515j.m28159k0());
            }
            if (c6515j.m28142B0()) {
                m28194L(c6515j.m28160l0());
            }
            if (!c6515j.f25402s.isEmpty()) {
                if (this.f25419s.isEmpty()) {
                    this.f25419s = c6515j.f25402s;
                    this.f25410d &= -257;
                } else {
                    m28182x();
                    this.f25419s.addAll(c6515j.f25402s);
                }
            }
            if (!c6515j.f25403t.isEmpty()) {
                if (this.f25420t.isEmpty()) {
                    this.f25420t = c6515j.f25403t;
                    this.f25410d &= -513;
                } else {
                    m28181w();
                    this.f25420t.addAll(c6515j.f25403t);
                }
            }
            if (!c6515j.f25405v.isEmpty()) {
                if (this.f25421u.isEmpty()) {
                    this.f25421u = c6515j.f25405v;
                    this.f25410d &= -1025;
                } else {
                    m28184z();
                    this.f25421u.addAll(c6515j.f25405v);
                }
            }
            if (c6515j.m28145E0()) {
                m28190H(c6515j.m28166r0());
            }
            if (!c6515j.f25407x.isEmpty()) {
                if (this.f25423w.isEmpty()) {
                    this.f25423w = c6515j.f25407x;
                    this.f25410d &= -4097;
                } else {
                    m28176A();
                    this.f25423w.addAll(c6515j.f25407x);
                }
            }
            if (c6515j.m28171w0()) {
                m28185C(c6515j.m28154e0());
            }
            if (!c6515j.f25409z.isEmpty()) {
                if (this.f25425y.isEmpty()) {
                    this.f25425y = c6515j.f25409z;
                    this.f25410d &= -16385;
                } else {
                    m28180v();
                    this.f25425y.addAll(c6515j.f25409z);
                }
            }
            m35706p(c6515j);
            m35702l(m35701j().m35519b(c6515j.f25392c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6515j c6515j = null;
            try {
                try {
                    C6515j c6515j2 = (C6515j) C6515j.f25389D.mo27673c(c8292e, c8294g);
                    if (c6515j2 != null) {
                        mo27694k(c6515j2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6515j c6515j3 = (C6515j) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6515j = c6515j3;
                        if (c6515j != null) {
                            mo27694k(c6515j);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6515j != null) {
                    mo27694k(c6515j);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: F */
        public b m28188F(C6523r c6523r) {
            if ((this.f25410d & 64) != 64 || this.f25417q == C6523r.m28458Y()) {
                this.f25417q = c6523r;
            } else {
                this.f25417q = C6523r.m28461z0(this.f25417q).mo27694k(c6523r).m28543s();
            }
            this.f25410d |= 64;
            return this;
        }

        /* JADX INFO: renamed from: G */
        public b m28189G(C6523r c6523r) {
            if ((this.f25410d & 8) != 8 || this.f25414n == C6523r.m28458Y()) {
                this.f25414n = c6523r;
            } else {
                this.f25414n = C6523r.m28461z0(this.f25414n).mo27694k(c6523r).m28543s();
            }
            this.f25410d |= 8;
            return this;
        }

        /* JADX INFO: renamed from: H */
        public b m28190H(C6526u c6526u) {
            if ((this.f25410d & 2048) != 2048 || this.f25422v == C6526u.m28666x()) {
                this.f25422v = c6526u;
            } else {
                this.f25422v = C6526u.m28660F(this.f25422v).mo27694k(c6526u).m28680o();
            }
            this.f25410d |= 2048;
            return this;
        }

        /* JADX INFO: renamed from: I */
        public b m28191I(int i10) {
            this.f25410d |= 1;
            this.f25411e = i10;
            return this;
        }

        /* JADX INFO: renamed from: J */
        public b m28192J(int i10) {
            this.f25410d |= 4;
            this.f25413i = i10;
            return this;
        }

        /* JADX INFO: renamed from: K */
        public b m28193K(int i10) {
            this.f25410d |= 2;
            this.f25412f = i10;
            return this;
        }

        /* JADX INFO: renamed from: L */
        public b m28194L(int i10) {
            this.f25410d |= 128;
            this.f25418r = i10;
            return this;
        }

        /* JADX INFO: renamed from: M */
        public b m28195M(int i10) {
            this.f25410d |= 16;
            this.f25415o = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6515j build() {
            C6515j c6515jM28197s = m28197s();
            if (c6515jM28197s.mo27667d()) {
                return c6515jM28197s;
            }
            throw AbstractC8288a.a.m35499h(c6515jM28197s);
        }

        /* JADX INFO: renamed from: s */
        public C6515j m28197s() {
            C6515j c6515j = new C6515j(this);
            int i10 = this.f25410d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6515j.f25394e = this.f25411e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6515j.f25395f = this.f25412f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6515j.f25396i = this.f25413i;
            if ((i10 & 8) == 8) {
                i11 |= 8;
            }
            c6515j.f25397n = this.f25414n;
            if ((i10 & 16) == 16) {
                i11 |= 16;
            }
            c6515j.f25398o = this.f25415o;
            if ((this.f25410d & 32) == 32) {
                this.f25416p = Collections.unmodifiableList(this.f25416p);
                this.f25410d &= -33;
            }
            c6515j.f25399p = this.f25416p;
            if ((i10 & 64) == 64) {
                i11 |= 32;
            }
            c6515j.f25400q = this.f25417q;
            if ((i10 & 128) == 128) {
                i11 |= 64;
            }
            c6515j.f25401r = this.f25418r;
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                this.f25419s = Collections.unmodifiableList(this.f25419s);
                this.f25410d &= -257;
            }
            c6515j.f25402s = this.f25419s;
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                this.f25420t = Collections.unmodifiableList(this.f25420t);
                this.f25410d &= -513;
            }
            c6515j.f25403t = this.f25420t;
            if ((this.f25410d & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                this.f25421u = Collections.unmodifiableList(this.f25421u);
                this.f25410d &= -1025;
            }
            c6515j.f25405v = this.f25421u;
            if ((i10 & 2048) == 2048) {
                i11 |= 128;
            }
            c6515j.f25406w = this.f25422v;
            if ((this.f25410d & 4096) == 4096) {
                this.f25423w = Collections.unmodifiableList(this.f25423w);
                this.f25410d &= -4097;
            }
            c6515j.f25407x = this.f25423w;
            if ((i10 & 8192) == 8192) {
                i11 |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
            c6515j.f25408y = this.f25424x;
            if ((this.f25410d & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                this.f25425y = Collections.unmodifiableList(this.f25425y);
                this.f25410d &= -16385;
            }
            c6515j.f25409z = this.f25425y;
            c6515j.f25393d = i11;
            return c6515j;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m28179u().mo27694k(m28197s());
        }

        /* JADX INFO: renamed from: B */
        private void m28177B() {
        }
    }
}
