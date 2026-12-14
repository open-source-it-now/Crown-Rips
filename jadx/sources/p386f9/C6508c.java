package p386f9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import okhttp3.internal.http2.Http2;
import okhttp3.internal.http2.Http2Connection;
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

/* JADX INFO: renamed from: f9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6508c extends AbstractC8296i.d implements InterfaceC8304q {

    /* JADX INFO: renamed from: R */
    private static final C6508c f25218R;

    /* JADX INFO: renamed from: S */
    public static InterfaceC8305r f25219S = new a();

    /* JADX INFO: renamed from: A */
    private List f25220A;

    /* JADX INFO: renamed from: B */
    private List f25221B;

    /* JADX INFO: renamed from: C */
    private int f25222C;

    /* JADX INFO: renamed from: D */
    private int f25223D;

    /* JADX INFO: renamed from: E */
    private C6523r f25224E;

    /* JADX INFO: renamed from: F */
    private int f25225F;

    /* JADX INFO: renamed from: G */
    private List f25226G;

    /* JADX INFO: renamed from: H */
    private int f25227H;

    /* JADX INFO: renamed from: I */
    private List f25228I;

    /* JADX INFO: renamed from: J */
    private List f25229J;

    /* JADX INFO: renamed from: K */
    private int f25230K;

    /* JADX INFO: renamed from: L */
    private C6526u f25231L;

    /* JADX INFO: renamed from: M */
    private List f25232M;

    /* JADX INFO: renamed from: N */
    private C6529x f25233N;

    /* JADX INFO: renamed from: O */
    private List f25234O;

    /* JADX INFO: renamed from: P */
    private byte f25235P;

    /* JADX INFO: renamed from: Q */
    private int f25236Q;

    /* JADX INFO: renamed from: c */
    private final AbstractC8291d f25237c;

    /* JADX INFO: renamed from: d */
    private int f25238d;

    /* JADX INFO: renamed from: e */
    private int f25239e;

    /* JADX INFO: renamed from: f */
    private int f25240f;

    /* JADX INFO: renamed from: i */
    private int f25241i;

    /* JADX INFO: renamed from: n */
    private List f25242n;

    /* JADX INFO: renamed from: o */
    private List f25243o;

    /* JADX INFO: renamed from: p */
    private List f25244p;

    /* JADX INFO: renamed from: q */
    private int f25245q;

    /* JADX INFO: renamed from: r */
    private List f25246r;

    /* JADX INFO: renamed from: s */
    private int f25247s;

    /* JADX INFO: renamed from: t */
    private List f25248t;

    /* JADX INFO: renamed from: u */
    private List f25249u;

    /* JADX INFO: renamed from: v */
    private int f25250v;

    /* JADX INFO: renamed from: w */
    private List f25251w;

    /* JADX INFO: renamed from: x */
    private List f25252x;

    /* JADX INFO: renamed from: y */
    private List f25253y;

    /* JADX INFO: renamed from: z */
    private List f25254z;

    /* JADX INFO: renamed from: f9.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends AbstractC8289b {
        a() {
        }

        @Override // p474m9.InterfaceC8305r
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public C6508c mo27673c(C8292e c8292e, C8294g c8294g) {
            return new C6508c(c8292e, c8294g);
        }
    }

    /* JADX INFO: renamed from: f9.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum c implements AbstractC8297j.a {
        CLASS(0, 0),
        INTERFACE(1, 1),
        ENUM_CLASS(2, 2),
        ENUM_ENTRY(3, 3),
        ANNOTATION_CLASS(4, 4),
        OBJECT(5, 5),
        COMPANION_OBJECT(6, 6);


        /* JADX INFO: renamed from: o */
        private static AbstractC8297j.b f25288o = new a();

        /* JADX INFO: renamed from: a */
        private final int f25290a;

        /* JADX INFO: renamed from: f9.c$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements AbstractC8297j.b {
            a() {
            }

            @Override // p474m9.AbstractC8297j.b
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public c mo27766a(int i10) {
                return c.m27919a(i10);
            }
        }

        c(int i10, int i11) {
            this.f25290a = i11;
        }

        /* JADX INFO: renamed from: a */
        public static c m27919a(int i10) {
            switch (i10) {
                case 0:
                    return CLASS;
                case 1:
                    return INTERFACE;
                case 2:
                    return ENUM_CLASS;
                case 3:
                    return ENUM_ENTRY;
                case 4:
                    return ANNOTATION_CLASS;
                case 5:
                    return OBJECT;
                case 6:
                    return COMPANION_OBJECT;
                default:
                    return null;
            }
        }

        @Override // p474m9.AbstractC8297j.a
        public final int getNumber() {
            return this.f25290a;
        }
    }

    static {
        C6508c c6508c = new C6508c(true);
        f25218R = c6508c;
        c6508c.m27824x1();
    }

    /* JADX INFO: renamed from: B1 */
    public static C6508c m27779B1(InputStream inputStream, C8294g c8294g) {
        return (C6508c) f25219S.mo35502a(inputStream, c8294g);
    }

    /* JADX INFO: renamed from: D0 */
    public static C6508c m27782D0() {
        return f25218R;
    }

    /* JADX INFO: renamed from: x1 */
    private void m27824x1() {
        this.f25239e = 6;
        this.f25240f = 0;
        this.f25241i = 0;
        List list = Collections.EMPTY_LIST;
        this.f25242n = list;
        this.f25243o = list;
        this.f25244p = list;
        this.f25246r = list;
        this.f25248t = list;
        this.f25249u = list;
        this.f25251w = list;
        this.f25252x = list;
        this.f25253y = list;
        this.f25254z = list;
        this.f25220A = list;
        this.f25221B = list;
        this.f25223D = 0;
        this.f25224E = C6523r.m28458Y();
        this.f25225F = 0;
        this.f25226G = list;
        this.f25228I = list;
        this.f25229J = list;
        this.f25231L = C6526u.m28666x();
        this.f25232M = list;
        this.f25233N = C6529x.m28776v();
        this.f25234O = list;
    }

    /* JADX INFO: renamed from: y1 */
    public static b m27825y1() {
        return b.m27900u();
    }

    /* JADX INFO: renamed from: z1 */
    public static b m27826z1(C6508c c6508c) {
        return m27825y1().mo27694k(c6508c);
    }

    /* JADX INFO: renamed from: A0 */
    public int m27827A0() {
        return this.f25248t.size();
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: A1, reason: merged with bridge method [inline-methods] */
    public b mo27665b() {
        return m27825y1();
    }

    /* JADX INFO: renamed from: B0 */
    public List m27829B0() {
        return this.f25249u;
    }

    /* JADX INFO: renamed from: C0 */
    public List m27830C0() {
        return this.f25248t;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: C1, reason: merged with bridge method [inline-methods] */
    public b mo27668e() {
        return m27826z1(this);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
    public C6508c mo27854a() {
        return f25218R;
    }

    /* JADX INFO: renamed from: F0 */
    public C6513h m27833F0(int i10) {
        return (C6513h) this.f25220A.get(i10);
    }

    /* JADX INFO: renamed from: G0 */
    public int m27834G0() {
        return this.f25220A.size();
    }

    /* JADX INFO: renamed from: H0 */
    public List m27835H0() {
        return this.f25220A;
    }

    /* JADX INFO: renamed from: I0 */
    public int m27836I0() {
        return this.f25239e;
    }

    /* JADX INFO: renamed from: J0 */
    public int m27837J0() {
        return this.f25240f;
    }

    /* JADX INFO: renamed from: K0 */
    public C6515j m27838K0(int i10) {
        return (C6515j) this.f25252x.get(i10);
    }

    /* JADX INFO: renamed from: L0 */
    public int m27839L0() {
        return this.f25252x.size();
    }

    /* JADX INFO: renamed from: M0 */
    public List m27840M0() {
        return this.f25252x;
    }

    /* JADX INFO: renamed from: N0 */
    public int m27841N0() {
        return this.f25223D;
    }

    /* JADX INFO: renamed from: O0 */
    public C6523r m27842O0() {
        return this.f25224E;
    }

    /* JADX INFO: renamed from: P0 */
    public int m27843P0() {
        return this.f25225F;
    }

    /* JADX INFO: renamed from: Q0 */
    public int m27844Q0() {
        return this.f25226G.size();
    }

    /* JADX INFO: renamed from: R0 */
    public List m27845R0() {
        return this.f25226G;
    }

    /* JADX INFO: renamed from: S0 */
    public C6523r m27846S0(int i10) {
        return (C6523r) this.f25228I.get(i10);
    }

    /* JADX INFO: renamed from: T0 */
    public int m27847T0() {
        return this.f25228I.size();
    }

    /* JADX INFO: renamed from: U0 */
    public int m27848U0() {
        return this.f25229J.size();
    }

    /* JADX INFO: renamed from: V0 */
    public List m27849V0() {
        return this.f25229J;
    }

    /* JADX INFO: renamed from: W0 */
    public List m27850W0() {
        return this.f25228I;
    }

    /* JADX INFO: renamed from: X0 */
    public List m27851X0() {
        return this.f25246r;
    }

    /* JADX INFO: renamed from: Y0 */
    public C6520o m27852Y0(int i10) {
        return (C6520o) this.f25253y.get(i10);
    }

    /* JADX INFO: renamed from: Z0 */
    public int m27853Z0() {
        return this.f25253y.size();
    }

    /* JADX INFO: renamed from: a1 */
    public List m27855a1() {
        return this.f25253y;
    }

    /* JADX INFO: renamed from: b1 */
    public List m27856b1() {
        return this.f25221B;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: c */
    public int mo27666c() {
        int i10 = this.f25236Q;
        if (i10 != -1) {
            return i10;
        }
        int iM35604o = (this.f25238d & 1) == 1 ? C8293f.m35604o(1, this.f25239e) : 0;
        int iM35605p = 0;
        for (int i11 = 0; i11 < this.f25244p.size(); i11++) {
            iM35605p += C8293f.m35605p(((Integer) this.f25244p.get(i11)).intValue());
        }
        int iM35607r = iM35604o + iM35605p;
        if (!m27859e1().isEmpty()) {
            iM35607r = iM35607r + 1 + C8293f.m35605p(iM35605p);
        }
        this.f25245q = iM35605p;
        if ((this.f25238d & 2) == 2) {
            iM35607r += C8293f.m35604o(3, this.f25240f);
        }
        if ((this.f25238d & 4) == 4) {
            iM35607r += C8293f.m35604o(4, this.f25241i);
        }
        for (int i12 = 0; i12 < this.f25242n.size(); i12++) {
            iM35607r += C8293f.m35607r(5, (InterfaceC8303p) this.f25242n.get(i12));
        }
        for (int i13 = 0; i13 < this.f25243o.size(); i13++) {
            iM35607r += C8293f.m35607r(6, (InterfaceC8303p) this.f25243o.get(i13));
        }
        int iM35605p2 = 0;
        for (int i14 = 0; i14 < this.f25246r.size(); i14++) {
            iM35605p2 += C8293f.m35605p(((Integer) this.f25246r.get(i14)).intValue());
        }
        int iM35607r2 = iM35607r + iM35605p2;
        if (!m27851X0().isEmpty()) {
            iM35607r2 = iM35607r2 + 1 + C8293f.m35605p(iM35605p2);
        }
        this.f25247s = iM35605p2;
        for (int i15 = 0; i15 < this.f25251w.size(); i15++) {
            iM35607r2 += C8293f.m35607r(8, (InterfaceC8303p) this.f25251w.get(i15));
        }
        for (int i16 = 0; i16 < this.f25252x.size(); i16++) {
            iM35607r2 += C8293f.m35607r(9, (InterfaceC8303p) this.f25252x.get(i16));
        }
        for (int i17 = 0; i17 < this.f25253y.size(); i17++) {
            iM35607r2 += C8293f.m35607r(10, (InterfaceC8303p) this.f25253y.get(i17));
        }
        for (int i18 = 0; i18 < this.f25254z.size(); i18++) {
            iM35607r2 += C8293f.m35607r(11, (InterfaceC8303p) this.f25254z.get(i18));
        }
        for (int i19 = 0; i19 < this.f25220A.size(); i19++) {
            iM35607r2 += C8293f.m35607r(13, (InterfaceC8303p) this.f25220A.get(i19));
        }
        int iM35605p3 = 0;
        for (int i20 = 0; i20 < this.f25221B.size(); i20++) {
            iM35605p3 += C8293f.m35605p(((Integer) this.f25221B.get(i20)).intValue());
        }
        int iM35607r3 = iM35607r2 + iM35605p3;
        if (!m27856b1().isEmpty()) {
            iM35607r3 = iM35607r3 + 2 + C8293f.m35605p(iM35605p3);
        }
        this.f25222C = iM35605p3;
        if ((this.f25238d & 8) == 8) {
            iM35607r3 += C8293f.m35604o(17, this.f25223D);
        }
        if ((this.f25238d & 16) == 16) {
            iM35607r3 += C8293f.m35607r(18, this.f25224E);
        }
        if ((this.f25238d & 32) == 32) {
            iM35607r3 += C8293f.m35604o(19, this.f25225F);
        }
        for (int i21 = 0; i21 < this.f25248t.size(); i21++) {
            iM35607r3 += C8293f.m35607r(20, (InterfaceC8303p) this.f25248t.get(i21));
        }
        int iM35605p4 = 0;
        for (int i22 = 0; i22 < this.f25249u.size(); i22++) {
            iM35605p4 += C8293f.m35605p(((Integer) this.f25249u.get(i22)).intValue());
        }
        int iM35605p5 = iM35607r3 + iM35605p4;
        if (!m27829B0().isEmpty()) {
            iM35605p5 = iM35605p5 + 2 + C8293f.m35605p(iM35605p4);
        }
        this.f25250v = iM35605p4;
        int iM35605p6 = 0;
        for (int i23 = 0; i23 < this.f25226G.size(); i23++) {
            iM35605p6 += C8293f.m35605p(((Integer) this.f25226G.get(i23)).intValue());
        }
        int iM35607r4 = iM35605p5 + iM35605p6;
        if (!m27845R0().isEmpty()) {
            iM35607r4 = iM35607r4 + 2 + C8293f.m35605p(iM35605p6);
        }
        this.f25227H = iM35605p6;
        for (int i24 = 0; i24 < this.f25228I.size(); i24++) {
            iM35607r4 += C8293f.m35607r(23, (InterfaceC8303p) this.f25228I.get(i24));
        }
        int iM35605p7 = 0;
        for (int i25 = 0; i25 < this.f25229J.size(); i25++) {
            iM35605p7 += C8293f.m35605p(((Integer) this.f25229J.get(i25)).intValue());
        }
        int iM35607r5 = iM35607r4 + iM35605p7;
        if (!m27849V0().isEmpty()) {
            iM35607r5 = iM35607r5 + 2 + C8293f.m35605p(iM35605p7);
        }
        this.f25230K = iM35605p7;
        if ((this.f25238d & 64) == 64) {
            iM35607r5 += C8293f.m35607r(30, this.f25231L);
        }
        int iM35605p8 = 0;
        for (int i26 = 0; i26 < this.f25232M.size(); i26++) {
            iM35605p8 += C8293f.m35605p(((Integer) this.f25232M.get(i26)).intValue());
        }
        int size = iM35607r5 + iM35605p8 + (m27868n1().size() * 2);
        if ((this.f25238d & 128) == 128) {
            size += C8293f.m35607r(32, this.f25233N);
        }
        for (int i27 = 0; i27 < this.f25234O.size(); i27++) {
            size += C8293f.m35607r(33, (InterfaceC8303p) this.f25234O.get(i27));
        }
        int iM35710u = size + m35710u() + this.f25237c.size();
        this.f25236Q = iM35710u;
        return iM35710u;
    }

    /* JADX INFO: renamed from: c1 */
    public C6523r m27857c1(int i10) {
        return (C6523r) this.f25243o.get(i10);
    }

    @Override // p474m9.InterfaceC8304q
    /* JADX INFO: renamed from: d */
    public final boolean mo27667d() {
        byte b10 = this.f25235P;
        if (b10 == 1) {
            return true;
        }
        if (b10 == 0) {
            return false;
        }
        if (!m27872r1()) {
            this.f25235P = (byte) 0;
            return false;
        }
        for (int i10 = 0; i10 < m27865k1(); i10++) {
            if (!m27864j1(i10).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i11 = 0; i11 < m27858d1(); i11++) {
            if (!m27857c1(i11).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i12 = 0; i12 < m27827A0(); i12++) {
            if (!m27884z0(i12).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i13 = 0; i13 < m27882x0(); i13++) {
            if (!m27880w0(i13).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i14 = 0; i14 < m27839L0(); i14++) {
            if (!m27838K0(i14).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i15 = 0; i15 < m27853Z0(); i15++) {
            if (!m27852Y0(i15).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i16 = 0; i16 < m27862h1(); i16++) {
            if (!m27861g1(i16).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        for (int i17 = 0; i17 < m27834G0(); i17++) {
            if (!m27833F0(i17).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        if (m27875t1() && !m27842O0().mo27667d()) {
            this.f25235P = (byte) 0;
            return false;
        }
        for (int i18 = 0; i18 < m27847T0(); i18++) {
            if (!m27846S0(i18).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        if (m27879v1() && !m27867m1().mo27667d()) {
            this.f25235P = (byte) 0;
            return false;
        }
        for (int i19 = 0; i19 < m27878v0(); i19++) {
            if (!m27876u0(i19).mo27667d()) {
                this.f25235P = (byte) 0;
                return false;
            }
        }
        if (m35709t()) {
            this.f25235P = (byte) 1;
            return true;
        }
        this.f25235P = (byte) 0;
        return false;
    }

    /* JADX INFO: renamed from: d1 */
    public int m27858d1() {
        return this.f25243o.size();
    }

    /* JADX INFO: renamed from: e1 */
    public List m27859e1() {
        return this.f25244p;
    }

    @Override // p474m9.InterfaceC8303p
    /* JADX INFO: renamed from: f */
    public void mo27669f(C8293f c8293f) throws IOException {
        mo27666c();
        AbstractC8296i.d.a aVarM35715z = m35715z();
        if ((this.f25238d & 1) == 1) {
            c8293f.m35632Z(1, this.f25239e);
        }
        if (m27859e1().size() > 0) {
            c8293f.m35646n0(18);
            c8293f.m35646n0(this.f25245q);
        }
        for (int i10 = 0; i10 < this.f25244p.size(); i10++) {
            c8293f.m35633a0(((Integer) this.f25244p.get(i10)).intValue());
        }
        if ((this.f25238d & 2) == 2) {
            c8293f.m35632Z(3, this.f25240f);
        }
        if ((this.f25238d & 4) == 4) {
            c8293f.m35632Z(4, this.f25241i);
        }
        for (int i11 = 0; i11 < this.f25242n.size(); i11++) {
            c8293f.m35635c0(5, (InterfaceC8303p) this.f25242n.get(i11));
        }
        for (int i12 = 0; i12 < this.f25243o.size(); i12++) {
            c8293f.m35635c0(6, (InterfaceC8303p) this.f25243o.get(i12));
        }
        if (m27851X0().size() > 0) {
            c8293f.m35646n0(58);
            c8293f.m35646n0(this.f25247s);
        }
        for (int i13 = 0; i13 < this.f25246r.size(); i13++) {
            c8293f.m35633a0(((Integer) this.f25246r.get(i13)).intValue());
        }
        for (int i14 = 0; i14 < this.f25251w.size(); i14++) {
            c8293f.m35635c0(8, (InterfaceC8303p) this.f25251w.get(i14));
        }
        for (int i15 = 0; i15 < this.f25252x.size(); i15++) {
            c8293f.m35635c0(9, (InterfaceC8303p) this.f25252x.get(i15));
        }
        for (int i16 = 0; i16 < this.f25253y.size(); i16++) {
            c8293f.m35635c0(10, (InterfaceC8303p) this.f25253y.get(i16));
        }
        for (int i17 = 0; i17 < this.f25254z.size(); i17++) {
            c8293f.m35635c0(11, (InterfaceC8303p) this.f25254z.get(i17));
        }
        for (int i18 = 0; i18 < this.f25220A.size(); i18++) {
            c8293f.m35635c0(13, (InterfaceC8303p) this.f25220A.get(i18));
        }
        if (m27856b1().size() > 0) {
            c8293f.m35646n0(130);
            c8293f.m35646n0(this.f25222C);
        }
        for (int i19 = 0; i19 < this.f25221B.size(); i19++) {
            c8293f.m35633a0(((Integer) this.f25221B.get(i19)).intValue());
        }
        if ((this.f25238d & 8) == 8) {
            c8293f.m35632Z(17, this.f25223D);
        }
        if ((this.f25238d & 16) == 16) {
            c8293f.m35635c0(18, this.f25224E);
        }
        if ((this.f25238d & 32) == 32) {
            c8293f.m35632Z(19, this.f25225F);
        }
        for (int i20 = 0; i20 < this.f25248t.size(); i20++) {
            c8293f.m35635c0(20, (InterfaceC8303p) this.f25248t.get(i20));
        }
        if (m27829B0().size() > 0) {
            c8293f.m35646n0(170);
            c8293f.m35646n0(this.f25250v);
        }
        for (int i21 = 0; i21 < this.f25249u.size(); i21++) {
            c8293f.m35633a0(((Integer) this.f25249u.get(i21)).intValue());
        }
        if (m27845R0().size() > 0) {
            c8293f.m35646n0(178);
            c8293f.m35646n0(this.f25227H);
        }
        for (int i22 = 0; i22 < this.f25226G.size(); i22++) {
            c8293f.m35633a0(((Integer) this.f25226G.get(i22)).intValue());
        }
        for (int i23 = 0; i23 < this.f25228I.size(); i23++) {
            c8293f.m35635c0(23, (InterfaceC8303p) this.f25228I.get(i23));
        }
        if (m27849V0().size() > 0) {
            c8293f.m35646n0(194);
            c8293f.m35646n0(this.f25230K);
        }
        for (int i24 = 0; i24 < this.f25229J.size(); i24++) {
            c8293f.m35633a0(((Integer) this.f25229J.get(i24)).intValue());
        }
        if ((this.f25238d & 64) == 64) {
            c8293f.m35635c0(30, this.f25231L);
        }
        for (int i25 = 0; i25 < this.f25232M.size(); i25++) {
            c8293f.m35632Z(31, ((Integer) this.f25232M.get(i25)).intValue());
        }
        if ((this.f25238d & 128) == 128) {
            c8293f.m35635c0(32, this.f25233N);
        }
        for (int i26 = 0; i26 < this.f25234O.size(); i26++) {
            c8293f.m35635c0(33, (InterfaceC8303p) this.f25234O.get(i26));
        }
        aVarM35715z.m35716a(19000, c8293f);
        c8293f.m35640h0(this.f25237c);
    }

    /* JADX INFO: renamed from: f1 */
    public List m27860f1() {
        return this.f25243o;
    }

    /* JADX INFO: renamed from: g1 */
    public C6524s m27861g1(int i10) {
        return (C6524s) this.f25254z.get(i10);
    }

    /* JADX INFO: renamed from: h1 */
    public int m27862h1() {
        return this.f25254z.size();
    }

    /* JADX INFO: renamed from: i1 */
    public List m27863i1() {
        return this.f25254z;
    }

    /* JADX INFO: renamed from: j1 */
    public C6525t m27864j1(int i10) {
        return (C6525t) this.f25242n.get(i10);
    }

    /* JADX INFO: renamed from: k1 */
    public int m27865k1() {
        return this.f25242n.size();
    }

    /* JADX INFO: renamed from: l1 */
    public List m27866l1() {
        return this.f25242n;
    }

    /* JADX INFO: renamed from: m1 */
    public C6526u m27867m1() {
        return this.f25231L;
    }

    /* JADX INFO: renamed from: n1 */
    public List m27868n1() {
        return this.f25232M;
    }

    /* JADX INFO: renamed from: o1 */
    public C6529x m27869o1() {
        return this.f25233N;
    }

    /* JADX INFO: renamed from: p1 */
    public boolean m27870p1() {
        return (this.f25238d & 4) == 4;
    }

    /* JADX INFO: renamed from: q1 */
    public boolean m27871q1() {
        return (this.f25238d & 1) == 1;
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m27872r1() {
        return (this.f25238d & 2) == 2;
    }

    /* JADX INFO: renamed from: s1 */
    public boolean m27873s1() {
        return (this.f25238d & 8) == 8;
    }

    /* JADX INFO: renamed from: t0 */
    public int m27874t0() {
        return this.f25241i;
    }

    /* JADX INFO: renamed from: t1 */
    public boolean m27875t1() {
        return (this.f25238d & 16) == 16;
    }

    /* JADX INFO: renamed from: u0 */
    public C6509d m27876u0(int i10) {
        return (C6509d) this.f25234O.get(i10);
    }

    /* JADX INFO: renamed from: u1 */
    public boolean m27877u1() {
        return (this.f25238d & 32) == 32;
    }

    /* JADX INFO: renamed from: v0 */
    public int m27878v0() {
        return this.f25234O.size();
    }

    /* JADX INFO: renamed from: v1 */
    public boolean m27879v1() {
        return (this.f25238d & 64) == 64;
    }

    /* JADX INFO: renamed from: w0 */
    public C6510e m27880w0(int i10) {
        return (C6510e) this.f25251w.get(i10);
    }

    /* JADX INFO: renamed from: w1 */
    public boolean m27881w1() {
        return (this.f25238d & 128) == 128;
    }

    /* JADX INFO: renamed from: x0 */
    public int m27882x0() {
        return this.f25251w.size();
    }

    /* JADX INFO: renamed from: y0 */
    public List m27883y0() {
        return this.f25251w;
    }

    /* JADX INFO: renamed from: z0 */
    public C6523r m27884z0(int i10) {
        return (C6523r) this.f25248t.get(i10);
    }

    private C6508c(AbstractC8296i.c cVar) {
        super(cVar);
        this.f25245q = -1;
        this.f25247s = -1;
        this.f25250v = -1;
        this.f25222C = -1;
        this.f25227H = -1;
        this.f25230K = -1;
        this.f25235P = (byte) -1;
        this.f25236Q = -1;
        this.f25237c = cVar.m35701j();
    }

    private C6508c(boolean z10) {
        this.f25245q = -1;
        this.f25247s = -1;
        this.f25250v = -1;
        this.f25222C = -1;
        this.f25227H = -1;
        this.f25230K = -1;
        this.f25235P = (byte) -1;
        this.f25236Q = -1;
        this.f25237c = AbstractC8291d.f31375a;
    }

    /*  JADX ERROR: Types fix failed
        jadx.core.utils.exceptions.JadxRuntimeException: Type update failed for variable: r7v0 ??, new type: int
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:109)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:59)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryPossibleTypes(FixTypesVisitor.java:186)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.deduceType(FixTypesVisitor.java:245)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryDeduceTypes(FixTypesVisitor.java:224)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
        Caused by: java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.InsnArg.getType()" because "arg" is null
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.verifyType(TypeUpdate.java:210)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.queueTypeUpdate(TypeUpdate.java:171)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.sameFirstArgListener(TypeUpdate.java:454)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.requestUpdate(TypeUpdate.java:310)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.runUpdate(TypeUpdate.java:124)
        	at jadx.core.dex.visitors.typeinference.TypeUpdate.apply(TypeUpdate.java:91)
        	... 5 more
        */
    private C6508c(p474m9.C8292e r23, p474m9.C8294g r24) {
        /*
            Method dump skipped, instruction units count: 1858
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p386f9.C6508c.<init>(m9.e, m9.g):void");
    }

    /* JADX INFO: renamed from: f9.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC8296i.c implements InterfaceC8304q {

        /* JADX INFO: renamed from: A */
        private C6523r f25255A;

        /* JADX INFO: renamed from: B */
        private int f25256B;

        /* JADX INFO: renamed from: C */
        private List f25257C;

        /* JADX INFO: renamed from: D */
        private List f25258D;

        /* JADX INFO: renamed from: E */
        private List f25259E;

        /* JADX INFO: renamed from: F */
        private C6526u f25260F;

        /* JADX INFO: renamed from: G */
        private List f25261G;

        /* JADX INFO: renamed from: H */
        private C6529x f25262H;

        /* JADX INFO: renamed from: I */
        private List f25263I;

        /* JADX INFO: renamed from: d */
        private int f25264d;

        /* JADX INFO: renamed from: e */
        private int f25265e = 6;

        /* JADX INFO: renamed from: f */
        private int f25266f;

        /* JADX INFO: renamed from: i */
        private int f25267i;

        /* JADX INFO: renamed from: n */
        private List f25268n;

        /* JADX INFO: renamed from: o */
        private List f25269o;

        /* JADX INFO: renamed from: p */
        private List f25270p;

        /* JADX INFO: renamed from: q */
        private List f25271q;

        /* JADX INFO: renamed from: r */
        private List f25272r;

        /* JADX INFO: renamed from: s */
        private List f25273s;

        /* JADX INFO: renamed from: t */
        private List f25274t;

        /* JADX INFO: renamed from: u */
        private List f25275u;

        /* JADX INFO: renamed from: v */
        private List f25276v;

        /* JADX INFO: renamed from: w */
        private List f25277w;

        /* JADX INFO: renamed from: x */
        private List f25278x;

        /* JADX INFO: renamed from: y */
        private List f25279y;

        /* JADX INFO: renamed from: z */
        private int f25280z;

        private b() {
            List list = Collections.EMPTY_LIST;
            this.f25268n = list;
            this.f25269o = list;
            this.f25270p = list;
            this.f25271q = list;
            this.f25272r = list;
            this.f25273s = list;
            this.f25274t = list;
            this.f25275u = list;
            this.f25276v = list;
            this.f25277w = list;
            this.f25278x = list;
            this.f25279y = list;
            this.f25255A = C6523r.m28458Y();
            this.f25257C = list;
            this.f25258D = list;
            this.f25259E = list;
            this.f25260F = C6526u.m28666x();
            this.f25261G = list;
            this.f25262H = C6529x.m28776v();
            this.f25263I = list;
            m27898M();
        }

        /* JADX INFO: renamed from: A */
        private void m27886A() {
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_ALL) != 1024) {
                this.f25275u = new ArrayList(this.f25275u);
                this.f25264d |= UserVerificationMethods.USER_VERIFY_ALL;
            }
        }

        /* JADX INFO: renamed from: B */
        private void m27887B() {
            if ((this.f25264d & 262144) != 262144) {
                this.f25257C = new ArrayList(this.f25257C);
                this.f25264d |= 262144;
            }
        }

        /* JADX INFO: renamed from: C */
        private void m27888C() {
            if ((this.f25264d & 1048576) != 1048576) {
                this.f25259E = new ArrayList(this.f25259E);
                this.f25264d |= 1048576;
            }
        }

        /* JADX INFO: renamed from: D */
        private void m27889D() {
            if ((this.f25264d & 524288) != 524288) {
                this.f25258D = new ArrayList(this.f25258D);
                this.f25264d |= 524288;
            }
        }

        /* JADX INFO: renamed from: E */
        private void m27890E() {
            if ((this.f25264d & 64) != 64) {
                this.f25271q = new ArrayList(this.f25271q);
                this.f25264d |= 64;
            }
        }

        /* JADX INFO: renamed from: F */
        private void m27891F() {
            if ((this.f25264d & 2048) != 2048) {
                this.f25276v = new ArrayList(this.f25276v);
                this.f25264d |= 2048;
            }
        }

        /* JADX INFO: renamed from: G */
        private void m27892G() {
            if ((this.f25264d & Http2.INITIAL_MAX_FRAME_SIZE) != 16384) {
                this.f25279y = new ArrayList(this.f25279y);
                this.f25264d |= Http2.INITIAL_MAX_FRAME_SIZE;
            }
        }

        /* JADX INFO: renamed from: H */
        private void m27893H() {
            if ((this.f25264d & 32) != 32) {
                this.f25270p = new ArrayList(this.f25270p);
                this.f25264d |= 32;
            }
        }

        /* JADX INFO: renamed from: I */
        private void m27894I() {
            if ((this.f25264d & 16) != 16) {
                this.f25269o = new ArrayList(this.f25269o);
                this.f25264d |= 16;
            }
        }

        /* JADX INFO: renamed from: J */
        private void m27895J() {
            if ((this.f25264d & 4096) != 4096) {
                this.f25277w = new ArrayList(this.f25277w);
                this.f25264d |= 4096;
            }
        }

        /* JADX INFO: renamed from: K */
        private void m27896K() {
            if ((this.f25264d & 8) != 8) {
                this.f25268n = new ArrayList(this.f25268n);
                this.f25264d |= 8;
            }
        }

        /* JADX INFO: renamed from: L */
        private void m27897L() {
            if ((this.f25264d & 4194304) != 4194304) {
                this.f25261G = new ArrayList(this.f25261G);
                this.f25264d |= 4194304;
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: u */
        public static b m27900u() {
            return new b();
        }

        /* JADX INFO: renamed from: v */
        private void m27901v() {
            if ((this.f25264d & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) != 16777216) {
                this.f25263I = new ArrayList(this.f25263I);
                this.f25264d |= Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE;
            }
        }

        /* JADX INFO: renamed from: w */
        private void m27902w() {
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_NONE) != 512) {
                this.f25274t = new ArrayList(this.f25274t);
                this.f25264d |= UserVerificationMethods.USER_VERIFY_NONE;
            }
        }

        /* JADX INFO: renamed from: x */
        private void m27903x() {
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 256) {
                this.f25273s = new ArrayList(this.f25273s);
                this.f25264d |= UserVerificationMethods.USER_VERIFY_HANDPRINT;
            }
        }

        /* JADX INFO: renamed from: y */
        private void m27904y() {
            if ((this.f25264d & 128) != 128) {
                this.f25272r = new ArrayList(this.f25272r);
                this.f25264d |= 128;
            }
        }

        /* JADX INFO: renamed from: z */
        private void m27905z() {
            if ((this.f25264d & 8192) != 8192) {
                this.f25278x = new ArrayList(this.f25278x);
                this.f25264d |= 8192;
            }
        }

        @Override // p474m9.AbstractC8296i.b
        /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
        public b mo27694k(C6508c c6508c) {
            if (c6508c == C6508c.m27782D0()) {
                return this;
            }
            if (c6508c.m27871q1()) {
                m27912T(c6508c.m27836I0());
            }
            if (c6508c.m27872r1()) {
                m27913U(c6508c.m27837J0());
            }
            if (c6508c.m27870p1()) {
                m27911S(c6508c.m27874t0());
            }
            if (!c6508c.f25242n.isEmpty()) {
                if (this.f25268n.isEmpty()) {
                    this.f25268n = c6508c.f25242n;
                    this.f25264d &= -9;
                } else {
                    m27896K();
                    this.f25268n.addAll(c6508c.f25242n);
                }
            }
            if (!c6508c.f25243o.isEmpty()) {
                if (this.f25269o.isEmpty()) {
                    this.f25269o = c6508c.f25243o;
                    this.f25264d &= -17;
                } else {
                    m27894I();
                    this.f25269o.addAll(c6508c.f25243o);
                }
            }
            if (!c6508c.f25244p.isEmpty()) {
                if (this.f25270p.isEmpty()) {
                    this.f25270p = c6508c.f25244p;
                    this.f25264d &= -33;
                } else {
                    m27893H();
                    this.f25270p.addAll(c6508c.f25244p);
                }
            }
            if (!c6508c.f25246r.isEmpty()) {
                if (this.f25271q.isEmpty()) {
                    this.f25271q = c6508c.f25246r;
                    this.f25264d &= -65;
                } else {
                    m27890E();
                    this.f25271q.addAll(c6508c.f25246r);
                }
            }
            if (!c6508c.f25248t.isEmpty()) {
                if (this.f25272r.isEmpty()) {
                    this.f25272r = c6508c.f25248t;
                    this.f25264d &= -129;
                } else {
                    m27904y();
                    this.f25272r.addAll(c6508c.f25248t);
                }
            }
            if (!c6508c.f25249u.isEmpty()) {
                if (this.f25273s.isEmpty()) {
                    this.f25273s = c6508c.f25249u;
                    this.f25264d &= -257;
                } else {
                    m27903x();
                    this.f25273s.addAll(c6508c.f25249u);
                }
            }
            if (!c6508c.f25251w.isEmpty()) {
                if (this.f25274t.isEmpty()) {
                    this.f25274t = c6508c.f25251w;
                    this.f25264d &= -513;
                } else {
                    m27902w();
                    this.f25274t.addAll(c6508c.f25251w);
                }
            }
            if (!c6508c.f25252x.isEmpty()) {
                if (this.f25275u.isEmpty()) {
                    this.f25275u = c6508c.f25252x;
                    this.f25264d &= -1025;
                } else {
                    m27886A();
                    this.f25275u.addAll(c6508c.f25252x);
                }
            }
            if (!c6508c.f25253y.isEmpty()) {
                if (this.f25276v.isEmpty()) {
                    this.f25276v = c6508c.f25253y;
                    this.f25264d &= -2049;
                } else {
                    m27891F();
                    this.f25276v.addAll(c6508c.f25253y);
                }
            }
            if (!c6508c.f25254z.isEmpty()) {
                if (this.f25277w.isEmpty()) {
                    this.f25277w = c6508c.f25254z;
                    this.f25264d &= -4097;
                } else {
                    m27895J();
                    this.f25277w.addAll(c6508c.f25254z);
                }
            }
            if (!c6508c.f25220A.isEmpty()) {
                if (this.f25278x.isEmpty()) {
                    this.f25278x = c6508c.f25220A;
                    this.f25264d &= -8193;
                } else {
                    m27905z();
                    this.f25278x.addAll(c6508c.f25220A);
                }
            }
            if (!c6508c.f25221B.isEmpty()) {
                if (this.f25279y.isEmpty()) {
                    this.f25279y = c6508c.f25221B;
                    this.f25264d &= -16385;
                } else {
                    m27892G();
                    this.f25279y.addAll(c6508c.f25221B);
                }
            }
            if (c6508c.m27873s1()) {
                m27914V(c6508c.m27841N0());
            }
            if (c6508c.m27875t1()) {
                m27908P(c6508c.m27842O0());
            }
            if (c6508c.m27877u1()) {
                m27915W(c6508c.m27843P0());
            }
            if (!c6508c.f25226G.isEmpty()) {
                if (this.f25257C.isEmpty()) {
                    this.f25257C = c6508c.f25226G;
                    this.f25264d &= -262145;
                } else {
                    m27887B();
                    this.f25257C.addAll(c6508c.f25226G);
                }
            }
            if (!c6508c.f25228I.isEmpty()) {
                if (this.f25258D.isEmpty()) {
                    this.f25258D = c6508c.f25228I;
                    this.f25264d &= -524289;
                } else {
                    m27889D();
                    this.f25258D.addAll(c6508c.f25228I);
                }
            }
            if (!c6508c.f25229J.isEmpty()) {
                if (this.f25259E.isEmpty()) {
                    this.f25259E = c6508c.f25229J;
                    this.f25264d &= -1048577;
                } else {
                    m27888C();
                    this.f25259E.addAll(c6508c.f25229J);
                }
            }
            if (c6508c.m27879v1()) {
                m27909Q(c6508c.m27867m1());
            }
            if (!c6508c.f25232M.isEmpty()) {
                if (this.f25261G.isEmpty()) {
                    this.f25261G = c6508c.f25232M;
                    this.f25264d &= -4194305;
                } else {
                    m27897L();
                    this.f25261G.addAll(c6508c.f25232M);
                }
            }
            if (c6508c.m27881w1()) {
                m27910R(c6508c.m27869o1());
            }
            if (!c6508c.f25234O.isEmpty()) {
                if (this.f25263I.isEmpty()) {
                    this.f25263I = c6508c.f25234O;
                    this.f25264d &= -16777217;
                } else {
                    m27901v();
                    this.f25263I.addAll(c6508c.f25234O);
                }
            }
            m35706p(c6508c);
            m35702l(m35701j().m35519b(c6508c.f25237c));
            return this;
        }

        /* JADX WARN: Code duplicated, block: B:15:0x001d  */
        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: O, reason: merged with bridge method [inline-methods] */
        public b mo27693i(C8292e c8292e, C8294g c8294g) throws Throwable {
            C6508c c6508c = null;
            try {
                try {
                    C6508c c6508c2 = (C6508c) C6508c.f25219S.mo27673c(c8292e, c8294g);
                    if (c6508c2 != null) {
                        mo27694k(c6508c2);
                    }
                    return this;
                } catch (C8298k e10) {
                    C6508c c6508c3 = (C6508c) e10.m35736a();
                    try {
                        throw e10;
                    } catch (Throwable th) {
                        th = th;
                        c6508c = c6508c3;
                        if (c6508c != null) {
                            mo27694k(c6508c);
                        }
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                if (c6508c != null) {
                    mo27694k(c6508c);
                }
                throw th;
            }
        }

        /* JADX INFO: renamed from: P */
        public b m27908P(C6523r c6523r) {
            if ((this.f25264d & 65536) != 65536 || this.f25255A == C6523r.m28458Y()) {
                this.f25255A = c6523r;
            } else {
                this.f25255A = C6523r.m28461z0(this.f25255A).mo27694k(c6523r).m28543s();
            }
            this.f25264d |= 65536;
            return this;
        }

        /* JADX INFO: renamed from: Q */
        public b m27909Q(C6526u c6526u) {
            if ((this.f25264d & 2097152) != 2097152 || this.f25260F == C6526u.m28666x()) {
                this.f25260F = c6526u;
            } else {
                this.f25260F = C6526u.m28660F(this.f25260F).mo27694k(c6526u).m28680o();
            }
            this.f25264d |= 2097152;
            return this;
        }

        /* JADX INFO: renamed from: R */
        public b m27910R(C6529x c6529x) {
            if ((this.f25264d & 8388608) != 8388608 || this.f25262H == C6529x.m28776v()) {
                this.f25262H = c6529x;
            } else {
                this.f25262H = C6529x.m28772A(this.f25262H).mo27694k(c6529x).m28789o();
            }
            this.f25264d |= 8388608;
            return this;
        }

        /* JADX INFO: renamed from: S */
        public b m27911S(int i10) {
            this.f25264d |= 4;
            this.f25267i = i10;
            return this;
        }

        /* JADX INFO: renamed from: T */
        public b m27912T(int i10) {
            this.f25264d |= 1;
            this.f25265e = i10;
            return this;
        }

        /* JADX INFO: renamed from: U */
        public b m27913U(int i10) {
            this.f25264d |= 2;
            this.f25266f = i10;
            return this;
        }

        /* JADX INFO: renamed from: V */
        public b m27914V(int i10) {
            this.f25264d |= 32768;
            this.f25280z = i10;
            return this;
        }

        /* JADX INFO: renamed from: W */
        public b m27915W(int i10) {
            this.f25264d |= 131072;
            this.f25256B = i10;
            return this;
        }

        @Override // p474m9.InterfaceC8303p.a
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public C6508c build() {
            C6508c c6508cM27917s = m27917s();
            if (c6508cM27917s.mo27667d()) {
                return c6508cM27917s;
            }
            throw AbstractC8288a.a.m35499h(c6508cM27917s);
        }

        /* JADX INFO: renamed from: s */
        public C6508c m27917s() {
            C6508c c6508c = new C6508c(this);
            int i10 = this.f25264d;
            int i11 = (i10 & 1) != 1 ? 0 : 1;
            c6508c.f25239e = this.f25265e;
            if ((i10 & 2) == 2) {
                i11 |= 2;
            }
            c6508c.f25240f = this.f25266f;
            if ((i10 & 4) == 4) {
                i11 |= 4;
            }
            c6508c.f25241i = this.f25267i;
            if ((this.f25264d & 8) == 8) {
                this.f25268n = Collections.unmodifiableList(this.f25268n);
                this.f25264d &= -9;
            }
            c6508c.f25242n = this.f25268n;
            if ((this.f25264d & 16) == 16) {
                this.f25269o = Collections.unmodifiableList(this.f25269o);
                this.f25264d &= -17;
            }
            c6508c.f25243o = this.f25269o;
            if ((this.f25264d & 32) == 32) {
                this.f25270p = Collections.unmodifiableList(this.f25270p);
                this.f25264d &= -33;
            }
            c6508c.f25244p = this.f25270p;
            if ((this.f25264d & 64) == 64) {
                this.f25271q = Collections.unmodifiableList(this.f25271q);
                this.f25264d &= -65;
            }
            c6508c.f25246r = this.f25271q;
            if ((this.f25264d & 128) == 128) {
                this.f25272r = Collections.unmodifiableList(this.f25272r);
                this.f25264d &= -129;
            }
            c6508c.f25248t = this.f25272r;
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_HANDPRINT) == 256) {
                this.f25273s = Collections.unmodifiableList(this.f25273s);
                this.f25264d &= -257;
            }
            c6508c.f25249u = this.f25273s;
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_NONE) == 512) {
                this.f25274t = Collections.unmodifiableList(this.f25274t);
                this.f25264d &= -513;
            }
            c6508c.f25251w = this.f25274t;
            if ((this.f25264d & UserVerificationMethods.USER_VERIFY_ALL) == 1024) {
                this.f25275u = Collections.unmodifiableList(this.f25275u);
                this.f25264d &= -1025;
            }
            c6508c.f25252x = this.f25275u;
            if ((this.f25264d & 2048) == 2048) {
                this.f25276v = Collections.unmodifiableList(this.f25276v);
                this.f25264d &= -2049;
            }
            c6508c.f25253y = this.f25276v;
            if ((this.f25264d & 4096) == 4096) {
                this.f25277w = Collections.unmodifiableList(this.f25277w);
                this.f25264d &= -4097;
            }
            c6508c.f25254z = this.f25277w;
            if ((this.f25264d & 8192) == 8192) {
                this.f25278x = Collections.unmodifiableList(this.f25278x);
                this.f25264d &= -8193;
            }
            c6508c.f25220A = this.f25278x;
            if ((this.f25264d & Http2.INITIAL_MAX_FRAME_SIZE) == 16384) {
                this.f25279y = Collections.unmodifiableList(this.f25279y);
                this.f25264d &= -16385;
            }
            c6508c.f25221B = this.f25279y;
            if ((i10 & 32768) == 32768) {
                i11 |= 8;
            }
            c6508c.f25223D = this.f25280z;
            if ((i10 & 65536) == 65536) {
                i11 |= 16;
            }
            c6508c.f25224E = this.f25255A;
            if ((i10 & 131072) == 131072) {
                i11 |= 32;
            }
            c6508c.f25225F = this.f25256B;
            if ((this.f25264d & 262144) == 262144) {
                this.f25257C = Collections.unmodifiableList(this.f25257C);
                this.f25264d &= -262145;
            }
            c6508c.f25226G = this.f25257C;
            if ((this.f25264d & 524288) == 524288) {
                this.f25258D = Collections.unmodifiableList(this.f25258D);
                this.f25264d &= -524289;
            }
            c6508c.f25228I = this.f25258D;
            if ((this.f25264d & 1048576) == 1048576) {
                this.f25259E = Collections.unmodifiableList(this.f25259E);
                this.f25264d &= -1048577;
            }
            c6508c.f25229J = this.f25259E;
            if ((i10 & 2097152) == 2097152) {
                i11 |= 64;
            }
            c6508c.f25231L = this.f25260F;
            if ((this.f25264d & 4194304) == 4194304) {
                this.f25261G = Collections.unmodifiableList(this.f25261G);
                this.f25264d &= -4194305;
            }
            c6508c.f25232M = this.f25261G;
            if ((i10 & 8388608) == 8388608) {
                i11 |= 128;
            }
            c6508c.f25233N = this.f25262H;
            if ((this.f25264d & Http2Connection.OKHTTP_CLIENT_WINDOW_SIZE) == 16777216) {
                this.f25263I = Collections.unmodifiableList(this.f25263I);
                this.f25264d &= -16777217;
            }
            c6508c.f25234O = this.f25263I;
            c6508c.f25238d = i11;
            return c6508c;
        }

        /* JADX INFO: renamed from: t, reason: merged with bridge method [inline-methods] */
        public b clone() {
            return m27900u().mo27694k(m27917s());
        }

        /* JADX INFO: renamed from: M */
        private void m27898M() {
        }
    }
}
