package p564u;

import java.util.ArrayList;
import p527r.C8846d;

/* JADX INFO: renamed from: u.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9080g extends AbstractC9085l {

    /* JADX INFO: renamed from: v1 */
    private C9078e[] f34149v1;

    /* JADX INFO: renamed from: Y0 */
    private int f34126Y0 = -1;

    /* JADX INFO: renamed from: Z0 */
    private int f34127Z0 = -1;

    /* JADX INFO: renamed from: a1 */
    private int f34128a1 = -1;

    /* JADX INFO: renamed from: b1 */
    private int f34129b1 = -1;

    /* JADX INFO: renamed from: c1 */
    private int f34130c1 = -1;

    /* JADX INFO: renamed from: d1 */
    private int f34131d1 = -1;

    /* JADX INFO: renamed from: e1 */
    private float f34132e1 = 0.5f;

    /* JADX INFO: renamed from: f1 */
    private float f34133f1 = 0.5f;

    /* JADX INFO: renamed from: g1 */
    private float f34134g1 = 0.5f;

    /* JADX INFO: renamed from: h1 */
    private float f34135h1 = 0.5f;

    /* JADX INFO: renamed from: i1 */
    private float f34136i1 = 0.5f;

    /* JADX INFO: renamed from: j1 */
    private float f34137j1 = 0.5f;

    /* JADX INFO: renamed from: k1 */
    private int f34138k1 = 0;

    /* JADX INFO: renamed from: l1 */
    private int f34139l1 = 0;

    /* JADX INFO: renamed from: m1 */
    private int f34140m1 = 2;

    /* JADX INFO: renamed from: n1 */
    private int f34141n1 = 2;

    /* JADX INFO: renamed from: o1 */
    private int f34142o1 = 0;

    /* JADX INFO: renamed from: p1 */
    private int f34143p1 = -1;

    /* JADX INFO: renamed from: q1 */
    private int f34144q1 = 0;

    /* JADX INFO: renamed from: r1 */
    private ArrayList f34145r1 = new ArrayList();

    /* JADX INFO: renamed from: s1 */
    private C9078e[] f34146s1 = null;

    /* JADX INFO: renamed from: t1 */
    private C9078e[] f34147t1 = null;

    /* JADX INFO: renamed from: u1 */
    private int[] f34148u1 = null;

    /* JADX INFO: renamed from: w1 */
    private int f34150w1 = 0;

    /* JADX INFO: renamed from: u.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a {

        /* JADX INFO: renamed from: a */
        private int f34151a;

        /* JADX INFO: renamed from: d */
        private C9077d f34154d;

        /* JADX INFO: renamed from: e */
        private C9077d f34155e;

        /* JADX INFO: renamed from: f */
        private C9077d f34156f;

        /* JADX INFO: renamed from: g */
        private C9077d f34157g;

        /* JADX INFO: renamed from: h */
        private int f34158h;

        /* JADX INFO: renamed from: i */
        private int f34159i;

        /* JADX INFO: renamed from: j */
        private int f34160j;

        /* JADX INFO: renamed from: k */
        private int f34161k;

        /* JADX INFO: renamed from: q */
        private int f34167q;

        /* JADX INFO: renamed from: b */
        private C9078e f34152b = null;

        /* JADX INFO: renamed from: c */
        int f34153c = 0;

        /* JADX INFO: renamed from: l */
        private int f34162l = 0;

        /* JADX INFO: renamed from: m */
        private int f34163m = 0;

        /* JADX INFO: renamed from: n */
        private int f34164n = 0;

        /* JADX INFO: renamed from: o */
        private int f34165o = 0;

        /* JADX INFO: renamed from: p */
        private int f34166p = 0;

        public a(int i10, C9077d c9077d, C9077d c9077d2, C9077d c9077d3, C9077d c9077d4, int i11) {
            this.f34158h = 0;
            this.f34159i = 0;
            this.f34160j = 0;
            this.f34161k = 0;
            this.f34167q = 0;
            this.f34151a = i10;
            this.f34154d = c9077d;
            this.f34155e = c9077d2;
            this.f34156f = c9077d3;
            this.f34157g = c9077d4;
            this.f34158h = C9080g.this.m39099t1();
            this.f34159i = C9080g.this.m39101v1();
            this.f34160j = C9080g.this.m39100u1();
            this.f34161k = C9080g.this.m39098s1();
            this.f34167q = i11;
        }

        /* JADX INFO: renamed from: h */
        private void m39058h() {
            this.f34162l = 0;
            this.f34163m = 0;
            this.f34152b = null;
            this.f34153c = 0;
            int i10 = this.f34165o;
            for (int i11 = 0; i11 < i10 && this.f34164n + i11 < C9080g.this.f34150w1; i11++) {
                C9078e c9078e = C9080g.this.f34149v1[this.f34164n + i11];
                if (this.f34151a == 0) {
                    int iM38911T = c9078e.m38911T();
                    int i12 = C9080g.this.f34138k1;
                    if (c9078e.m38909S() == 8) {
                        i12 = 0;
                    }
                    this.f34162l += iM38911T + i12;
                    int iM39032e2 = C9080g.this.m39032e2(c9078e, this.f34167q);
                    if (this.f34152b == null || this.f34153c < iM39032e2) {
                        this.f34152b = c9078e;
                        this.f34153c = iM39032e2;
                        this.f34163m = iM39032e2;
                    }
                } else {
                    int iM39033f2 = C9080g.this.m39033f2(c9078e, this.f34167q);
                    int iM39032e3 = C9080g.this.m39032e2(c9078e, this.f34167q);
                    int i13 = C9080g.this.f34139l1;
                    if (c9078e.m38909S() == 8) {
                        i13 = 0;
                    }
                    this.f34163m += iM39032e3 + i13;
                    if (this.f34152b == null || this.f34153c < iM39033f2) {
                        this.f34152b = c9078e;
                        this.f34153c = iM39033f2;
                        this.f34162l = iM39033f2;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: b */
        public void m39059b(C9078e c9078e) {
            if (this.f34151a == 0) {
                int iM39033f2 = C9080g.this.m39033f2(c9078e, this.f34167q);
                if (c9078e.m38873A() == C9078e.b.MATCH_CONSTRAINT) {
                    this.f34166p++;
                    iM39033f2 = 0;
                }
                this.f34162l += iM39033f2 + (c9078e.m38909S() != 8 ? C9080g.this.f34138k1 : 0);
                int iM39032e2 = C9080g.this.m39032e2(c9078e, this.f34167q);
                if (this.f34152b == null || this.f34153c < iM39032e2) {
                    this.f34152b = c9078e;
                    this.f34153c = iM39032e2;
                    this.f34163m = iM39032e2;
                }
            } else {
                int iM39033f3 = C9080g.this.m39033f2(c9078e, this.f34167q);
                int iM39032e3 = C9080g.this.m39032e2(c9078e, this.f34167q);
                if (c9078e.m38905Q() == C9078e.b.MATCH_CONSTRAINT) {
                    this.f34166p++;
                    iM39032e3 = 0;
                }
                this.f34163m += iM39032e3 + (c9078e.m38909S() != 8 ? C9080g.this.f34139l1 : 0);
                if (this.f34152b == null || this.f34153c < iM39033f3) {
                    this.f34152b = c9078e;
                    this.f34153c = iM39033f3;
                    this.f34162l = iM39033f3;
                }
            }
            this.f34165o++;
        }

        /* JADX INFO: renamed from: c */
        public void m39060c() {
            this.f34153c = 0;
            this.f34152b = null;
            this.f34162l = 0;
            this.f34163m = 0;
            this.f34164n = 0;
            this.f34165o = 0;
            this.f34166p = 0;
        }

        /* JADX INFO: renamed from: d */
        public void m39061d(boolean z10, int i10, boolean z11) {
            C9078e c9078e;
            int i11;
            char c10;
            float f10;
            float f11;
            int i12 = this.f34165o;
            for (int i13 = 0; i13 < i12 && this.f34164n + i13 < C9080g.this.f34150w1; i13++) {
                C9078e c9078e2 = C9080g.this.f34149v1[this.f34164n + i13];
                if (c9078e2 != null) {
                    c9078e2.m38961r0();
                }
            }
            if (i12 == 0 || this.f34152b == null) {
                return;
            }
            boolean z12 = z11 && i10 == 0;
            int i14 = -1;
            int i15 = -1;
            for (int i16 = 0; i16 < i12; i16++) {
                int i17 = z10 ? (i12 - 1) - i16 : i16;
                if (this.f34164n + i17 >= C9080g.this.f34150w1) {
                    break;
                }
                if (C9080g.this.f34149v1[this.f34164n + i17].m38909S() == 0) {
                    if (i14 == -1) {
                        i14 = i16;
                    }
                    i15 = i16;
                }
            }
            C9078e c9078e3 = null;
            if (this.f34151a != 0) {
                C9078e c9078e4 = this.f34152b;
                c9078e4.m38888H0(C9080g.this.f34126Y0);
                int i18 = this.f34158h;
                if (i10 > 0) {
                    i18 += C9080g.this.f34138k1;
                }
                if (z10) {
                    c9078e4.f34026P.m38849a(this.f34156f, i18);
                    if (z11) {
                        c9078e4.f34024N.m38849a(this.f34154d, this.f34160j);
                    }
                    if (i10 > 0) {
                        this.f34156f.f33985d.f34024N.m38849a(c9078e4.f34026P, 0);
                    }
                } else {
                    c9078e4.f34024N.m38849a(this.f34154d, i18);
                    if (z11) {
                        c9078e4.f34026P.m38849a(this.f34156f, this.f34160j);
                    }
                    if (i10 > 0) {
                        this.f34154d.f33985d.f34026P.m38849a(c9078e4.f34024N, 0);
                    }
                }
                int i19 = 0;
                while (i19 < i12 && this.f34164n + i19 < C9080g.this.f34150w1) {
                    C9078e c9078e5 = C9080g.this.f34149v1[this.f34164n + i19];
                    if (i19 == 0) {
                        c9078e5.m38947k(c9078e5.f34025O, this.f34155e, this.f34159i);
                        int i20 = C9080g.this.f34127Z0;
                        float f12 = C9080g.this.f34133f1;
                        if (this.f34164n == 0 && C9080g.this.f34129b1 != -1) {
                            i20 = C9080g.this.f34129b1;
                            f12 = C9080g.this.f34135h1;
                        } else if (z11 && C9080g.this.f34131d1 != -1) {
                            i20 = C9080g.this.f34131d1;
                            f12 = C9080g.this.f34137j1;
                        }
                        c9078e5.m38922Y0(i20);
                        c9078e5.m38920X0(f12);
                    }
                    if (i19 == i12 - 1) {
                        c9078e5.m38947k(c9078e5.f34027Q, this.f34157g, this.f34161k);
                    }
                    if (c9078e3 != null) {
                        c9078e5.f34025O.m38849a(c9078e3.f34027Q, C9080g.this.f34139l1);
                        if (i19 == i14) {
                            c9078e5.f34025O.m38869u(this.f34159i);
                        }
                        c9078e3.f34027Q.m38849a(c9078e5.f34025O, 0);
                        if (i19 == i15 + 1) {
                            c9078e3.f34027Q.m38869u(this.f34161k);
                        }
                    }
                    if (c9078e5 != c9078e4) {
                        if (z10) {
                            int i21 = C9080g.this.f34140m1;
                            if (i21 == 0) {
                                c9078e5.f34026P.m38849a(c9078e4.f34026P, 0);
                            } else if (i21 == 1) {
                                c9078e5.f34024N.m38849a(c9078e4.f34024N, 0);
                            } else if (i21 == 2) {
                                c9078e5.f34024N.m38849a(c9078e4.f34024N, 0);
                                c9078e5.f34026P.m38849a(c9078e4.f34026P, 0);
                            }
                        } else {
                            int i22 = C9080g.this.f34140m1;
                            if (i22 == 0) {
                                c9078e5.f34024N.m38849a(c9078e4.f34024N, 0);
                            } else if (i22 == 1) {
                                c9078e5.f34026P.m38849a(c9078e4.f34026P, 0);
                            } else if (i22 == 2) {
                                if (z12) {
                                    c9078e5.f34024N.m38849a(this.f34154d, this.f34158h);
                                    c9078e5.f34026P.m38849a(this.f34156f, this.f34160j);
                                } else {
                                    c9078e5.f34024N.m38849a(c9078e4.f34024N, 0);
                                    c9078e5.f34026P.m38849a(c9078e4.f34026P, 0);
                                }
                            }
                        }
                    }
                    i19++;
                    c9078e3 = c9078e5;
                }
                return;
            }
            C9078e c9078e6 = this.f34152b;
            c9078e6.m38922Y0(C9080g.this.f34127Z0);
            int i23 = this.f34159i;
            if (i10 > 0) {
                i23 += C9080g.this.f34139l1;
            }
            c9078e6.f34025O.m38849a(this.f34155e, i23);
            if (z11) {
                c9078e6.f34027Q.m38849a(this.f34157g, this.f34161k);
            }
            if (i10 > 0) {
                this.f34155e.f33985d.f34027Q.m38849a(c9078e6.f34025O, 0);
            }
            if (C9080g.this.f34141n1 != 3 || c9078e6.m38917W()) {
                c9078e = c9078e6;
                break;
            }
            int i24 = 0;
            while (true) {
                if (i24 < i12) {
                    int i25 = z10 ? (i12 - 1) - i24 : i24;
                    if (this.f34164n + i25 < C9080g.this.f34150w1) {
                        c9078e = C9080g.this.f34149v1[this.f34164n + i25];
                        if (c9078e.m38917W()) {
                            break;
                        } else {
                            i24++;
                        }
                    }
                }
                c9078e = c9078e6;
                break;
            }
            int i26 = 0;
            while (i26 < i12) {
                int i27 = z10 ? (i12 - 1) - i26 : i26;
                if (this.f34164n + i27 >= C9080g.this.f34150w1) {
                    return;
                }
                C9078e c9078e7 = C9080g.this.f34149v1[this.f34164n + i27];
                if (i26 == 0) {
                    i11 = 1;
                    c9078e7.m38947k(c9078e7.f34024N, this.f34154d, this.f34158h);
                } else {
                    i11 = 1;
                }
                if (i27 == 0) {
                    int i28 = C9080g.this.f34126Y0;
                    float f13 = C9080g.this.f34132e1;
                    if (z10) {
                        f13 = 1.0f - f13;
                    }
                    if (this.f34164n == 0 && C9080g.this.f34128a1 != -1) {
                        i28 = C9080g.this.f34128a1;
                        if (z10) {
                            f11 = C9080g.this.f34134g1;
                            f10 = 1.0f - f11;
                        } else {
                            f10 = C9080g.this.f34134g1;
                        }
                        f13 = f10;
                    } else if (z11 && C9080g.this.f34130c1 != -1) {
                        i28 = C9080g.this.f34130c1;
                        if (z10) {
                            f11 = C9080g.this.f34136i1;
                            f10 = 1.0f - f11;
                        } else {
                            f10 = C9080g.this.f34136i1;
                        }
                        f13 = f10;
                    }
                    c9078e7.m38888H0(i28);
                    c9078e7.m38886G0(f13);
                }
                if (i26 == i12 - 1) {
                    c9078e7.m38947k(c9078e7.f34026P, this.f34156f, this.f34160j);
                }
                if (c9078e3 != null) {
                    c9078e7.f34024N.m38849a(c9078e3.f34026P, C9080g.this.f34138k1);
                    if (i26 == i14) {
                        c9078e7.f34024N.m38869u(this.f34158h);
                    }
                    c9078e3.f34026P.m38849a(c9078e7.f34024N, 0);
                    if (i26 == i15 + 1) {
                        c9078e3.f34026P.m38869u(this.f34160j);
                    }
                }
                if (c9078e7 != c9078e6) {
                    c10 = 3;
                    if (C9080g.this.f34141n1 == 3 && c9078e.m38917W() && c9078e7 != c9078e && c9078e7.m38917W()) {
                        c9078e7.f34028R.m38849a(c9078e.f34028R, 0);
                    } else {
                        int i29 = C9080g.this.f34141n1;
                        if (i29 == 0) {
                            c9078e7.f34025O.m38849a(c9078e6.f34025O, 0);
                        } else if (i29 == i11) {
                            c9078e7.f34027Q.m38849a(c9078e6.f34027Q, 0);
                        } else if (z12) {
                            c9078e7.f34025O.m38849a(this.f34155e, this.f34159i);
                            c9078e7.f34027Q.m38849a(this.f34157g, this.f34161k);
                        } else {
                            c9078e7.f34025O.m38849a(c9078e6.f34025O, 0);
                            c9078e7.f34027Q.m38849a(c9078e6.f34027Q, 0);
                        }
                    }
                } else {
                    c10 = 3;
                }
                i26++;
                c9078e3 = c9078e7;
            }
        }

        /* JADX INFO: renamed from: e */
        public int m39062e() {
            return this.f34151a == 1 ? this.f34163m - C9080g.this.f34139l1 : this.f34163m;
        }

        /* JADX INFO: renamed from: f */
        public int m39063f() {
            return this.f34151a == 0 ? this.f34162l - C9080g.this.f34138k1 : this.f34162l;
        }

        /* JADX INFO: renamed from: g */
        public void m39064g(int i10) {
            int i11 = this.f34166p;
            if (i11 == 0) {
                return;
            }
            int i12 = this.f34165o;
            int i13 = i10 / i11;
            for (int i14 = 0; i14 < i12 && this.f34164n + i14 < C9080g.this.f34150w1; i14++) {
                C9078e c9078e = C9080g.this.f34149v1[this.f34164n + i14];
                if (this.f34151a == 0) {
                    if (c9078e != null && c9078e.m38873A() == C9078e.b.MATCH_CONSTRAINT && c9078e.f34079v == 0) {
                        C9080g.this.m39102x1(c9078e, C9078e.b.FIXED, i13, c9078e.m38905Q(), c9078e.m38972x());
                    }
                } else if (c9078e != null && c9078e.m38905Q() == C9078e.b.MATCH_CONSTRAINT && c9078e.f34081w == 0) {
                    int i15 = i13;
                    C9080g.this.m39102x1(c9078e, c9078e.m38873A(), c9078e.m38911T(), C9078e.b.FIXED, i15);
                    i13 = i15;
                }
            }
            m39058h();
        }

        /* JADX INFO: renamed from: i */
        public void m39065i(int i10) {
            this.f34164n = i10;
        }

        /* JADX INFO: renamed from: j */
        public void m39066j(int i10, C9077d c9077d, C9077d c9077d2, C9077d c9077d3, C9077d c9077d4, int i11, int i12, int i13, int i14, int i15) {
            this.f34151a = i10;
            this.f34154d = c9077d;
            this.f34155e = c9077d2;
            this.f34156f = c9077d3;
            this.f34157g = c9077d4;
            this.f34158h = i11;
            this.f34159i = i12;
            this.f34160j = i13;
            this.f34161k = i14;
            this.f34167q = i15;
        }
    }

    /* JADX INFO: renamed from: d2 */
    private void m39031d2(boolean z10) {
        C9078e c9078e;
        float f10;
        int i10;
        if (this.f34148u1 == null || this.f34147t1 == null || this.f34146s1 == null) {
            return;
        }
        for (int i11 = 0; i11 < this.f34150w1; i11++) {
            this.f34149v1[i11].m38961r0();
        }
        int[] iArr = this.f34148u1;
        int i12 = iArr[0];
        int i13 = iArr[1];
        float f11 = this.f34132e1;
        C9078e c9078e2 = null;
        int i14 = 0;
        while (i14 < i12) {
            if (z10) {
                i10 = (i12 - i14) - 1;
                f10 = 1.0f - this.f34132e1;
            } else {
                f10 = f11;
                i10 = i14;
            }
            C9078e c9078e3 = this.f34147t1[i10];
            if (c9078e3 != null && c9078e3.m38909S() != 8) {
                if (i14 == 0) {
                    c9078e3.m38947k(c9078e3.f34024N, this.f34024N, m39099t1());
                    c9078e3.m38888H0(this.f34126Y0);
                    c9078e3.m38886G0(f10);
                }
                if (i14 == i12 - 1) {
                    c9078e3.m38947k(c9078e3.f34026P, this.f34026P, m39100u1());
                }
                if (i14 > 0 && c9078e2 != null) {
                    c9078e3.m38947k(c9078e3.f34024N, c9078e2.f34026P, this.f34138k1);
                    c9078e2.m38947k(c9078e2.f34026P, c9078e3.f34024N, 0);
                }
                c9078e2 = c9078e3;
            }
            i14++;
            f11 = f10;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            C9078e c9078e4 = this.f34146s1[i15];
            if (c9078e4 != null && c9078e4.m38909S() != 8) {
                if (i15 == 0) {
                    c9078e4.m38947k(c9078e4.f34025O, this.f34025O, m39101v1());
                    c9078e4.m38922Y0(this.f34127Z0);
                    c9078e4.m38920X0(this.f34133f1);
                }
                if (i15 == i13 - 1) {
                    c9078e4.m38947k(c9078e4.f34027Q, this.f34027Q, m39098s1());
                }
                if (i15 > 0 && c9078e2 != null) {
                    c9078e4.m38947k(c9078e4.f34025O, c9078e2.f34027Q, this.f34139l1);
                    c9078e2.m38947k(c9078e2.f34027Q, c9078e4.f34025O, 0);
                }
                c9078e2 = c9078e4;
            }
        }
        for (int i16 = 0; i16 < i12; i16++) {
            for (int i17 = 0; i17 < i13; i17++) {
                int i18 = (i17 * i12) + i16;
                if (this.f34144q1 == 1) {
                    i18 = (i16 * i13) + i17;
                }
                C9078e[] c9078eArr = this.f34149v1;
                if (i18 < c9078eArr.length && (c9078e = c9078eArr[i18]) != null && c9078e.m38909S() != 8) {
                    C9078e c9078e5 = this.f34147t1[i16];
                    C9078e c9078e6 = this.f34146s1[i17];
                    if (c9078e != c9078e5) {
                        c9078e.m38947k(c9078e.f34024N, c9078e5.f34024N, 0);
                        c9078e.m38947k(c9078e.f34026P, c9078e5.f34026P, 0);
                    }
                    if (c9078e != c9078e6) {
                        c9078e.m38947k(c9078e.f34025O, c9078e6.f34025O, 0);
                        c9078e.m38947k(c9078e.f34027Q, c9078e6.f34027Q, 0);
                    }
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e2 */
    public final int m39032e2(C9078e c9078e, int i10) {
        C9078e c9078e2;
        if (c9078e == null) {
            return 0;
        }
        if (c9078e.m38905Q() == C9078e.b.MATCH_CONSTRAINT) {
            int i11 = c9078e.f34081w;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c9078e.f34009D * i10);
                if (i12 != c9078e.m38972x()) {
                    c9078e.m38910S0(true);
                    m39102x1(c9078e, c9078e.m38873A(), c9078e.m38911T(), C9078e.b.FIXED, i12);
                }
                return i12;
            }
            c9078e2 = c9078e;
            if (i11 == 1) {
                return c9078e2.m38972x();
            }
            if (i11 == 3) {
                return (int) ((c9078e2.m38911T() * c9078e2.f34042c0) + 0.5f);
            }
        } else {
            c9078e2 = c9078e;
        }
        return c9078e2.m38972x();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f2 */
    public final int m39033f2(C9078e c9078e, int i10) {
        C9078e c9078e2;
        if (c9078e == null) {
            return 0;
        }
        if (c9078e.m38873A() == C9078e.b.MATCH_CONSTRAINT) {
            int i11 = c9078e.f34079v;
            if (i11 == 0) {
                return 0;
            }
            if (i11 == 2) {
                int i12 = (int) (c9078e.f34003A * i10);
                if (i12 != c9078e.m38911T()) {
                    c9078e.m38910S0(true);
                    m39102x1(c9078e, C9078e.b.FIXED, i12, c9078e.m38905Q(), c9078e.m38972x());
                }
                return i12;
            }
            c9078e2 = c9078e;
            if (i11 == 1) {
                return c9078e2.m38911T();
            }
            if (i11 == 3) {
                return (int) ((c9078e2.m38972x() * c9078e2.f34042c0) + 0.5f);
            }
        } else {
            c9078e2 = c9078e;
        }
        return c9078e2.m38911T();
    }

    /* JADX WARN: Code duplicated, block: B:100:0x00fc  */
    /* JADX WARN: Code duplicated, block: B:106:0x010f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:109:0x0117 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:117:0x011d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:118:0x0115 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:119:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:119:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x010d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x0059 A[ADDED_TO_REGION, EDGE_INSN: B:122:0x0059->B:42:0x0059 BREAK  A[LOOP:1: B:44:0x005c->B:124:0x005c], REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:132:0x00d3 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:136:0x00ed A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:139:0x0104 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:45:0x005e A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:46:0x0060  */
    /* JADX WARN: Code duplicated, block: B:47:0x006a  */
    /* JADX WARN: Code duplicated, block: B:50:0x0078  */
    /* JADX WARN: Code duplicated, block: B:54:0x0080  */
    /* JADX WARN: Code duplicated, block: B:57:0x0088  */
    /* JADX WARN: Code duplicated, block: B:61:0x0090  */
    /* JADX WARN: Code duplicated, block: B:64:0x0097  */
    /* JADX WARN: Code duplicated, block: B:66:0x009a  */
    /* JADX WARN: Code duplicated, block: B:68:0x009f  */
    /* JADX WARN: Code duplicated, block: B:72:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:77:0x00b5  */
    /* JADX WARN: Code duplicated, block: B:79:0x00bb  */
    /* JADX WARN: Code duplicated, block: B:82:0x00c9  */
    /* JADX WARN: Code duplicated, block: B:84:0x00cf  */
    /* JADX WARN: Code duplicated, block: B:89:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:91:0x00e3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x00e5  */
    /* JADX WARN: Code duplicated, block: B:97:0x00f4  */
    /* JADX WARN: Code duplicated, block: B:99:0x00fa A[DONT_INVERT] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:105:0x010d -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:106:0x010f -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:108:0x0115 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:109:0x0117 -> B:42:0x0059). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions count limit reached at block B:45:0x005e
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    /* JADX INFO: renamed from: g2 */
    private void m39034g2(p564u.C9078e[] r11, int r12, int r13, int r14, int[] r15) {
        /*
            Method dump skipped, instruction units count: 292
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p564u.C9080g.m39034g2(u.e[], int, int, int, int[]):void");
    }

    /* JADX INFO: renamed from: h2 */
    private void m39035h2(C9078e[] c9078eArr, int i10, int i11, int i12, int[] iArr) {
        int i13;
        C9080g c9080g;
        int i14;
        C9077d c9077d;
        int i15;
        C9080g c9080g2 = this;
        if (i10 == 0) {
            return;
        }
        c9080g2.f34145r1.clear();
        int i16 = i12;
        a aVar = c9080g2.new a(i11, c9080g2.f34024N, c9080g2.f34025O, c9080g2.f34026P, c9080g2.f34027Q, i16);
        c9080g2.f34145r1.add(aVar);
        if (i11 == 0) {
            i13 = 0;
            int i17 = 0;
            int i18 = 0;
            while (i18 < i10) {
                C9078e c9078e = c9078eArr[i18];
                int iM39033f2 = c9080g2.m39033f2(c9078e, i16);
                if (c9078e.m38873A() == C9078e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i19 = i13;
                boolean z10 = (i17 == i16 || (c9080g2.f34138k1 + i17) + iM39033f2 > i16) && aVar.f34152b != null;
                if (!z10 && i18 > 0 && (i15 = c9080g2.f34143p1) > 0 && i18 % i15 == 0) {
                    z10 = true;
                }
                if (z10) {
                    aVar = c9080g2.new a(i11, c9080g2.f34024N, c9080g2.f34025O, c9080g2.f34026P, c9080g2.f34027Q, i16);
                    aVar.m39065i(i18);
                    c9080g2.f34145r1.add(aVar);
                } else {
                    if (i18 > 0) {
                        i17 += c9080g2.f34138k1 + iM39033f2;
                    }
                    aVar.m39059b(c9078e);
                    i18++;
                    i13 = i19;
                }
                i17 = iM39033f2;
                aVar.m39059b(c9078e);
                i18++;
                i13 = i19;
            }
        } else {
            i13 = 0;
            int i20 = 0;
            int i21 = 0;
            while (i21 < i10) {
                C9078e c9078e2 = c9078eArr[i21];
                int iM39032e2 = c9080g2.m39032e2(c9078e2, i16);
                if (c9078e2.m38905Q() == C9078e.b.MATCH_CONSTRAINT) {
                    i13++;
                }
                int i22 = i13;
                boolean z11 = (i20 == i16 || (c9080g2.f34139l1 + i20) + iM39032e2 > i16) && aVar.f34152b != null;
                if (!z11 && i21 > 0 && (i14 = c9080g2.f34143p1) > 0 && i21 % i14 == 0) {
                    z11 = true;
                }
                if (z11) {
                    aVar = c9080g2.new a(i11, c9080g2.f34024N, c9080g2.f34025O, c9080g2.f34026P, c9080g2.f34027Q, i16);
                    c9080g = c9080g2;
                    aVar.m39065i(i21);
                    c9080g.f34145r1.add(aVar);
                } else {
                    c9080g = c9080g2;
                    if (i21 > 0) {
                        i20 += c9080g.f34139l1 + iM39032e2;
                    }
                    aVar.m39059b(c9078e2);
                    i21++;
                    i16 = i12;
                    i13 = i22;
                    c9080g2 = c9080g;
                }
                i20 = iM39032e2;
                aVar.m39059b(c9078e2);
                i21++;
                i16 = i12;
                i13 = i22;
                c9080g2 = c9080g;
            }
        }
        C9080g c9080g3 = c9080g2;
        int size = c9080g3.f34145r1.size();
        C9077d c9077d2 = c9080g3.f34024N;
        C9077d c9077d3 = c9080g3.f34025O;
        C9077d c9077d4 = c9080g3.f34026P;
        C9077d c9077d5 = c9080g3.f34027Q;
        int iM39099t1 = c9080g3.m39099t1();
        int iM39101v1 = c9080g3.m39101v1();
        int iM39100u1 = c9080g3.m39100u1();
        int iM39098s1 = c9080g3.m39098s1();
        C9078e.b bVarM38873A = c9080g3.m38873A();
        C9078e.b bVar = C9078e.b.WRAP_CONTENT;
        boolean z12 = bVarM38873A == bVar || c9080g3.m38905Q() == bVar;
        if (i13 > 0 && z12) {
            for (int i23 = 0; i23 < size; i23++) {
                a aVar2 = (a) c9080g3.f34145r1.get(i23);
                if (i11 == 0) {
                    aVar2.m39064g(i12 - aVar2.m39063f());
                } else {
                    aVar2.m39064g(i12 - aVar2.m39062e());
                }
            }
        }
        C9077d c9077d6 = c9077d2;
        int iM39098s2 = iM39098s1;
        int i24 = 0;
        int iM39100u2 = iM39100u1;
        int i25 = iM39101v1;
        int i26 = iM39099t1;
        C9077d c9077d7 = c9077d5;
        C9077d c9077d8 = c9077d4;
        C9077d c9077d9 = c9077d3;
        int i27 = 0;
        for (int i28 = 0; i28 < size; i28++) {
            a aVar3 = (a) c9080g3.f34145r1.get(i28);
            if (i11 == 0) {
                if (i28 < size - 1) {
                    c9077d7 = ((a) c9080g3.f34145r1.get(i28 + 1)).f34152b.f34025O;
                    iM39098s2 = 0;
                } else {
                    c9077d7 = c9080g3.f34027Q;
                    iM39098s2 = c9080g3.m39098s1();
                }
                C9077d c9077d10 = aVar3.f34152b.f34027Q;
                int i29 = i27;
                aVar3.m39066j(i11, c9077d6, c9077d9, c9077d8, c9077d7, i26, i25, iM39100u2, iM39098s2, i12);
                int iMax = Math.max(i24, aVar3.m39063f());
                int iM39062e = aVar3.m39062e() + i29;
                if (i28 > 0) {
                    iM39062e += c9080g3.f34139l1;
                }
                i27 = iM39062e;
                i24 = iMax;
                c9077d9 = c9077d10;
                i25 = 0;
            } else {
                int i30 = i24;
                int i31 = i27;
                if (i28 < size - 1) {
                    c9077d = ((a) c9080g3.f34145r1.get(i28 + 1)).f34152b.f34024N;
                    iM39100u2 = 0;
                } else {
                    c9077d = c9080g3.f34026P;
                    iM39100u2 = c9080g3.m39100u1();
                }
                c9077d8 = c9077d;
                C9077d c9077d11 = aVar3.f34152b.f34026P;
                aVar3.m39066j(i11, c9077d6, c9077d9, c9077d8, c9077d7, i26, i25, iM39100u2, iM39098s2, i12);
                int iM39063f = aVar3.m39063f() + i30;
                int iMax2 = Math.max(i31, aVar3.m39062e());
                if (i28 > 0) {
                    iM39063f += c9080g3.f34138k1;
                }
                int i32 = iM39063f;
                i27 = iMax2;
                i24 = i32;
                i26 = 0;
                c9077d6 = c9077d11;
            }
        }
        iArr[0] = i24;
        iArr[1] = i27;
    }

    /* JADX INFO: renamed from: i2 */
    private void m39036i2(C9078e[] c9078eArr, int i10, int i11, int i12, int[] iArr) {
        a aVar;
        if (i10 == 0) {
            return;
        }
        if (this.f34145r1.size() == 0) {
            aVar = new a(i11, this.f34024N, this.f34025O, this.f34026P, this.f34027Q, i12);
            this.f34145r1.add(aVar);
        } else {
            a aVar2 = (a) this.f34145r1.get(0);
            aVar2.m39060c();
            aVar2.m39066j(i11, this.f34024N, this.f34025O, this.f34026P, this.f34027Q, m39099t1(), m39101v1(), m39100u1(), m39098s1(), i12);
            aVar = aVar2;
        }
        for (int i13 = 0; i13 < i10; i13++) {
            aVar.m39059b(c9078eArr[i13]);
        }
        iArr[0] = aVar.m39063f();
        iArr[1] = aVar.m39062e();
    }

    /* JADX INFO: renamed from: A2 */
    public void m39037A2(int i10) {
        this.f34127Z0 = i10;
    }

    /* JADX INFO: renamed from: B2 */
    public void m39038B2(int i10) {
        this.f34142o1 = i10;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: g */
    public void mo38831g(C8846d c8846d, boolean z10) {
        super.mo38831g(c8846d, z10);
        boolean z11 = m38893K() != null && ((C9079f) m38893K()).m38993J1();
        int i10 = this.f34142o1;
        if (i10 != 0) {
            if (i10 == 1) {
                int size = this.f34145r1.size();
                int i11 = 0;
                while (i11 < size) {
                    ((a) this.f34145r1.get(i11)).m39061d(z11, i11, i11 == size + (-1));
                    i11++;
                }
            } else if (i10 == 2) {
                m39031d2(z11);
            }
        } else if (this.f34145r1.size() > 0) {
            ((a) this.f34145r1.get(0)).m39061d(z11, 0, true);
        }
        m39084A1(false);
    }

    /* JADX INFO: renamed from: j2 */
    public void m39039j2(float f10) {
        this.f34134g1 = f10;
    }

    /* JADX INFO: renamed from: k2 */
    public void m39040k2(int i10) {
        this.f34128a1 = i10;
    }

    /* JADX INFO: renamed from: l2 */
    public void m39041l2(float f10) {
        this.f34135h1 = f10;
    }

    /* JADX INFO: renamed from: m2 */
    public void m39042m2(int i10) {
        this.f34129b1 = i10;
    }

    /* JADX INFO: renamed from: n2 */
    public void m39043n2(int i10) {
        this.f34140m1 = i10;
    }

    /* JADX INFO: renamed from: o2 */
    public void m39044o2(float f10) {
        this.f34132e1 = f10;
    }

    /* JADX INFO: renamed from: p2 */
    public void m39045p2(int i10) {
        this.f34138k1 = i10;
    }

    /* JADX INFO: renamed from: q2 */
    public void m39046q2(int i10) {
        this.f34126Y0 = i10;
    }

    /* JADX INFO: renamed from: r2 */
    public void m39047r2(float f10) {
        this.f34136i1 = f10;
    }

    /* JADX INFO: renamed from: s2 */
    public void m39048s2(int i10) {
        this.f34130c1 = i10;
    }

    /* JADX INFO: renamed from: t2 */
    public void m39049t2(float f10) {
        this.f34137j1 = f10;
    }

    /* JADX INFO: renamed from: u2 */
    public void m39050u2(int i10) {
        this.f34131d1 = i10;
    }

    /* JADX INFO: renamed from: v2 */
    public void m39051v2(int i10) {
        this.f34143p1 = i10;
    }

    @Override // p564u.AbstractC9085l
    /* JADX INFO: renamed from: w1 */
    public void mo39052w1(int i10, int i11, int i12, int i13) {
        int i14;
        C9078e[] c9078eArr;
        if (this.f34178K0 > 0 && !m39103y1()) {
            m39085B1(0, 0);
            m39084A1(false);
            return;
        }
        int iM39099t1 = m39099t1();
        int iM39100u1 = m39100u1();
        int iM39101v1 = m39101v1();
        int iM39098s1 = m39098s1();
        int[] iArr = new int[2];
        int i15 = (i11 - iM39099t1) - iM39100u1;
        int i16 = this.f34144q1;
        if (i16 == 1) {
            i15 = (i13 - iM39101v1) - iM39098s1;
        }
        int i17 = i15;
        if (i16 == 0) {
            if (this.f34126Y0 == -1) {
                this.f34126Y0 = 0;
            }
            if (this.f34127Z0 == -1) {
                this.f34127Z0 = 0;
            }
        } else {
            if (this.f34126Y0 == -1) {
                this.f34126Y0 = 0;
            }
            if (this.f34127Z0 == -1) {
                this.f34127Z0 = 0;
            }
        }
        C9078e[] c9078eArr2 = this.f34177J0;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            i14 = this.f34178K0;
            if (i18 >= i14) {
                break;
            }
            if (this.f34177J0[i18].m38909S() == 8) {
                i19++;
            }
            i18++;
        }
        if (i19 > 0) {
            C9078e[] c9078eArr3 = new C9078e[i14 - i19];
            int i20 = 0;
            i14 = 0;
            while (i20 < this.f34178K0) {
                C9078e c9078e = this.f34177J0[i20];
                C9078e[] c9078eArr4 = c9078eArr3;
                if (c9078e.m38909S() != 8) {
                    c9078eArr4[i14] = c9078e;
                    i14++;
                }
                i20++;
                c9078eArr3 = c9078eArr4;
            }
            c9078eArr = c9078eArr3;
        } else {
            c9078eArr = c9078eArr2;
        }
        int i21 = i14;
        this.f34149v1 = c9078eArr;
        this.f34150w1 = i21;
        int i22 = this.f34142o1;
        if (i22 == 0) {
            m39036i2(c9078eArr, i21, this.f34144q1, i17, iArr);
        } else if (i22 == 1) {
            m39035h2(c9078eArr, i21, this.f34144q1, i17, iArr);
        } else if (i22 == 2) {
            m39034g2(c9078eArr, i21, this.f34144q1, i17, iArr);
        }
        int iMin = iArr[0] + iM39099t1 + iM39100u1;
        int iMin2 = iArr[1] + iM39101v1 + iM39098s1;
        if (i10 == 1073741824) {
            iMin = i11;
        } else if (i10 == Integer.MIN_VALUE) {
            iMin = Math.min(iMin, i11);
        } else if (i10 != 0) {
            iMin = 0;
        }
        if (i12 == 1073741824) {
            iMin2 = i13;
        } else if (i12 == Integer.MIN_VALUE) {
            iMin2 = Math.min(iMin2, i13);
        } else if (i12 != 0) {
            iMin2 = 0;
        }
        m39085B1(iMin, iMin2);
        m38934e1(iMin);
        m38884F0(iMin2);
        m39084A1(this.f34178K0 > 0);
    }

    /* JADX INFO: renamed from: w2 */
    public void m39053w2(int i10) {
        this.f34144q1 = i10;
    }

    /* JADX INFO: renamed from: x2 */
    public void m39054x2(int i10) {
        this.f34141n1 = i10;
    }

    /* JADX INFO: renamed from: y2 */
    public void m39055y2(float f10) {
        this.f34133f1 = f10;
    }

    /* JADX INFO: renamed from: z2 */
    public void m39056z2(int i10) {
        this.f34139l1 = i10;
    }
}
