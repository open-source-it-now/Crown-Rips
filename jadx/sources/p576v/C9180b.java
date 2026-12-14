package p576v;

import java.util.ArrayList;
import p527r.C8846d;
import p564u.AbstractC9084k;
import p564u.AbstractC9085l;
import p564u.C9074a;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;
import p564u.C9081h;
import p564u.InterfaceC9082i;

/* JADX INFO: renamed from: v.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9180b {

    /* JADX INFO: renamed from: a */
    private final ArrayList f34426a = new ArrayList();

    /* JADX INFO: renamed from: b */
    private a f34427b = new a();

    /* JADX INFO: renamed from: c */
    private C9079f f34428c;

    /* JADX INFO: renamed from: v.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: k */
        public static int f34429k = 0;

        /* JADX INFO: renamed from: l */
        public static int f34430l = 1;

        /* JADX INFO: renamed from: m */
        public static int f34431m = 2;

        /* JADX INFO: renamed from: a */
        public C9078e.b f34432a;

        /* JADX INFO: renamed from: b */
        public C9078e.b f34433b;

        /* JADX INFO: renamed from: c */
        public int f34434c;

        /* JADX INFO: renamed from: d */
        public int f34435d;

        /* JADX INFO: renamed from: e */
        public int f34436e;

        /* JADX INFO: renamed from: f */
        public int f34437f;

        /* JADX INFO: renamed from: g */
        public int f34438g;

        /* JADX INFO: renamed from: h */
        public boolean f34439h;

        /* JADX INFO: renamed from: i */
        public boolean f34440i;

        /* JADX INFO: renamed from: j */
        public int f34441j;
    }

    /* JADX INFO: renamed from: v.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo14270a();

        /* JADX INFO: renamed from: b */
        void mo14271b(C9078e c9078e, a aVar);
    }

    public C9180b(C9079f c9079f) {
        this.f34428c = c9079f;
    }

    /* JADX INFO: renamed from: a */
    private boolean m39417a(b bVar, C9078e c9078e, int i10) {
        this.f34427b.f34432a = c9078e.m38873A();
        this.f34427b.f34433b = c9078e.m38905Q();
        this.f34427b.f34434c = c9078e.m38911T();
        this.f34427b.f34435d = c9078e.m38972x();
        a aVar = this.f34427b;
        aVar.f34440i = false;
        aVar.f34441j = i10;
        C9078e.b bVar2 = aVar.f34432a;
        C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
        boolean z10 = bVar2 == bVar3;
        boolean z11 = aVar.f34433b == bVar3;
        boolean z12 = z10 && c9078e.f34042c0 > 0.0f;
        boolean z13 = z11 && c9078e.f34042c0 > 0.0f;
        if (z12 && c9078e.f34083x[0] == 4) {
            aVar.f34432a = C9078e.b.FIXED;
        }
        if (z13 && c9078e.f34083x[1] == 4) {
            aVar.f34433b = C9078e.b.FIXED;
        }
        bVar.mo14271b(c9078e, aVar);
        c9078e.m38934e1(this.f34427b.f34436e);
        c9078e.m38884F0(this.f34427b.f34437f);
        c9078e.m38882E0(this.f34427b.f34439h);
        c9078e.m38967u0(this.f34427b.f34438g);
        a aVar2 = this.f34427b;
        aVar2.f34441j = a.f34429k;
        return aVar2.f34440i;
    }

    /* JADX WARN: Code duplicated, block: B:56:0x0097 A[PHI: r10
  0x0097: PHI (r10v2 boolean) = (r10v1 boolean), (r10v1 boolean), (r10v1 boolean), (r10v4 boolean), (r10v4 boolean) binds: [B:32:0x0061, B:34:0x0067, B:36:0x006b, B:54:0x0094, B:52:0x008d] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: b */
    private void m39418b(C9079f c9079f) {
        boolean z10;
        C9190l c9190l;
        C9192n c9192n;
        int size = c9079f.f34193J0.size();
        boolean zM38996N1 = c9079f.m38996N1(64);
        b bVarM38986C1 = c9079f.m38986C1();
        for (int i10 = 0; i10 < size; i10++) {
            C9078e c9078e = (C9078e) c9079f.f34193J0.get(i10);
            if (!(c9078e instanceof C9081h) && !(c9078e instanceof C9074a) && !c9078e.m38942i0() && (!zM38996N1 || (c9190l = c9078e.f34045e) == null || (c9192n = c9078e.f34047f) == null || !c9190l.f34510e.f34462j || !c9192n.f34510e.f34462j)) {
                C9078e.b bVarM38966u = c9078e.m38966u(0);
                C9078e.b bVarM38966u2 = c9078e.m38966u(1);
                C9078e.b bVar = C9078e.b.MATCH_CONSTRAINT;
                boolean z11 = bVarM38966u == bVar && c9078e.f34079v != 1 && bVarM38966u2 == bVar && c9078e.f34081w != 1;
                if (!z11 && c9079f.m38996N1(1) && !(c9078e instanceof AbstractC9085l)) {
                    if (bVarM38966u == bVar && c9078e.f34079v == 0 && bVarM38966u2 != bVar && !c9078e.m38936f0()) {
                        z11 = true;
                    }
                    if (bVarM38966u2 == bVar && c9078e.f34081w == 0 && bVarM38966u != bVar && !c9078e.m38936f0()) {
                        z11 = true;
                    }
                    z10 = (!(bVarM38966u == bVar || bVarM38966u2 == bVar) || c9078e.f34042c0 <= 0.0f) ? z11 : true;
                }
                if (!z10) {
                    m39417a(bVarM38986C1, c9078e, a.f34429k);
                }
            }
        }
        bVarM38986C1.mo14270a();
    }

    /* JADX INFO: renamed from: c */
    private void m39419c(C9079f c9079f, String str, int i10, int i11, int i12) {
        int iM38889I = c9079f.m38889I();
        int iM38887H = c9079f.m38887H();
        c9079f.m38914U0(0);
        c9079f.m38912T0(0);
        c9079f.m38934e1(i11);
        c9079f.m38884F0(i12);
        c9079f.m38914U0(iM38889I);
        c9079f.m38912T0(iM38887H);
        this.f34428c.m38999R1(i10);
        this.f34428c.mo39003m1();
    }

    /* JADX INFO: renamed from: d */
    public long m39420d(C9079f c9079f, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        boolean zM38985B1;
        int i19;
        int i20;
        int i21;
        long j10;
        int i22;
        C9180b c9180b = this;
        b bVarM38986C1 = c9079f.m38986C1();
        int size = c9079f.f34193J0.size();
        int iM38911T = c9079f.m38911T();
        int iM38972x = c9079f.m38972x();
        boolean zM39083b = AbstractC9084k.m39083b(i10, 128);
        boolean z10 = zM39083b || AbstractC9084k.m39083b(i10, 64);
        if (z10) {
            for (int i23 = 0; i23 < size; i23++) {
                C9078e c9078e = (C9078e) c9079f.f34193J0.get(i23);
                C9078e.b bVarM38873A = c9078e.m38873A();
                C9078e.b bVar = C9078e.b.MATCH_CONSTRAINT;
                boolean z11 = (bVarM38873A == bVar) && (c9078e.m38905Q() == bVar) && c9078e.m38968v() > 0.0f;
                if ((c9078e.m38936f0() && z11) || ((c9078e.m38940h0() && z11) || (c9078e instanceof AbstractC9085l) || c9078e.m38936f0() || c9078e.m38940h0())) {
                    z10 = false;
                    break;
                }
            }
        }
        if (z10) {
            boolean z12 = C8846d.f33061r;
        }
        boolean z13 = z10 & ((i13 == 1073741824 && i15 == 1073741824) || zM39083b);
        int i24 = 2;
        if (z13) {
            int iMin = Math.min(c9079f.m38885G(), i14);
            int iMin2 = Math.min(c9079f.m38883F(), i16);
            if (i13 == 1073741824 && c9079f.m38911T() != iMin) {
                c9079f.m38934e1(iMin);
                c9079f.m38990G1();
            }
            if (i15 == 1073741824 && c9079f.m38972x() != iMin2) {
                c9079f.m38884F0(iMin2);
                c9079f.m38990G1();
            }
            if (i13 == 1073741824 && i15 == 1073741824) {
                zM38985B1 = c9079f.m39010z1(zM39083b);
                i19 = 2;
            } else {
                boolean zM38984A1 = c9079f.m38984A1(zM39083b);
                if (i13 == 1073741824) {
                    zM38984A1 &= c9079f.m38985B1(zM39083b, 0);
                    i19 = 1;
                } else {
                    i19 = 0;
                }
                if (i15 == 1073741824) {
                    zM38985B1 = c9079f.m38985B1(zM39083b, 1) & zM38984A1;
                    i19++;
                } else {
                    zM38985B1 = zM38984A1;
                }
            }
            if (zM38985B1) {
                c9079f.mo38946j1(i13 == 1073741824, i15 == 1073741824);
            }
        } else {
            zM38985B1 = false;
            i19 = 0;
        }
        long j11 = 0;
        if (zM38985B1 && i19 == 2) {
            return 0L;
        }
        int iM38987D1 = c9079f.m38987D1();
        if (size > 0) {
            m39418b(c9079f);
        }
        m39421e(c9079f);
        int size2 = c9180b.f34426a.size();
        if (size > 0) {
            c9180b.m39419c(c9079f, "First pass", 0, iM38911T, iM38972x);
            i20 = iM38911T;
            i21 = iM38972x;
        } else {
            i20 = iM38911T;
            i21 = iM38972x;
        }
        if (size2 > 0) {
            C9078e.b bVarM38873A2 = c9079f.m38873A();
            C9078e.b bVar2 = C9078e.b.WRAP_CONTENT;
            boolean z14 = bVarM38873A2 == bVar2;
            boolean z15 = c9079f.m38905Q() == bVar2;
            int iMax = Math.max(c9079f.m38911T(), c9180b.f34428c.m38889I());
            int iMax2 = Math.max(c9079f.m38972x(), c9180b.f34428c.m38887H());
            int i25 = 0;
            boolean zM39104z1 = false;
            while (i25 < size2) {
                long j12 = j11;
                C9078e c9078e2 = (C9078e) c9180b.f34426a.get(i25);
                if (c9078e2 instanceof AbstractC9085l) {
                    int iM38911T2 = c9078e2.m38911T();
                    int iM38972x2 = c9078e2.m38972x();
                    boolean zM39417a = zM39104z1 | c9180b.m39417a(bVarM38986C1, c9078e2, a.f34430l);
                    int iM38911T3 = c9078e2.m38911T();
                    int iM38972x3 = c9078e2.m38972x();
                    if (iM38911T3 != iM38911T2) {
                        c9078e2.m38934e1(iM38911T3);
                        if (z14 && c9078e2.m38897M() > iMax) {
                            iMax = Math.max(iMax, c9078e2.m38897M() + c9078e2.mo38954o(C9077d.b.RIGHT).m38854f());
                        }
                        zM39417a = true;
                    }
                    if (iM38972x3 != iM38972x2) {
                        c9078e2.m38884F0(iM38972x3);
                        if (z15 && c9078e2.m38960r() > iMax2) {
                            iMax2 = Math.max(iMax2, c9078e2.m38960r() + c9078e2.mo38954o(C9077d.b.BOTTOM).m38854f());
                        }
                        zM39417a = true;
                    }
                    zM39104z1 = zM39417a | ((AbstractC9085l) c9078e2).m39104z1();
                }
                i25++;
                i20 = i20;
                j11 = j12;
                z13 = z13;
                i24 = 2;
            }
            int i26 = i20;
            boolean z16 = z13;
            j10 = j11;
            int i27 = i24;
            int i28 = 0;
            while (i28 < i27) {
                int i29 = 0;
                while (i29 < size2) {
                    C9078e c9078e3 = (C9078e) c9180b.f34426a.get(i29);
                    if (((c9078e3 instanceof InterfaceC9082i) && !(c9078e3 instanceof AbstractC9085l)) || (c9078e3 instanceof C9081h) || c9078e3.m38909S() == 8 || ((z16 && c9078e3.f34045e.f34510e.f34462j && c9078e3.f34047f.f34510e.f34462j) || (c9078e3 instanceof AbstractC9085l))) {
                        i22 = i28;
                    } else {
                        int iM38911T4 = c9078e3.m38911T();
                        int iM38972x4 = c9078e3.m38972x();
                        int iM38956p = c9078e3.m38956p();
                        int i30 = a.f34430l;
                        if (i28 == 1) {
                            i30 = a.f34431m;
                        }
                        boolean zM39417a2 = zM39104z1 | c9180b.m39417a(bVarM38986C1, c9078e3, i30);
                        int iM38911T5 = c9078e3.m38911T();
                        i22 = i28;
                        int iM38972x5 = c9078e3.m38972x();
                        if (iM38911T5 != iM38911T4) {
                            c9078e3.m38934e1(iM38911T5);
                            if (z14 && c9078e3.m38897M() > iMax) {
                                iMax = Math.max(iMax, c9078e3.m38897M() + c9078e3.mo38954o(C9077d.b.RIGHT).m38854f());
                            }
                            zM39417a2 = true;
                        }
                        if (iM38972x5 != iM38972x4) {
                            c9078e3.m38884F0(iM38972x5);
                            if (z15 && c9078e3.m38960r() > iMax2) {
                                iMax2 = Math.max(iMax2, c9078e3.m38960r() + c9078e3.mo38954o(C9077d.b.BOTTOM).m38854f());
                            }
                            zM39417a2 = true;
                        }
                        zM39104z1 = (!c9078e3.m38917W() || iM38956p == c9078e3.m38956p()) ? zM39417a2 : true;
                    }
                    i29++;
                    c9180b = this;
                    i28 = i22;
                }
                int i31 = i28;
                if (!zM39104z1) {
                    break;
                }
                i28 = i31 + 1;
                m39419c(c9079f, "intermediate pass", i28, i26, i21);
                i27 = 2;
                zM39104z1 = false;
                c9180b = this;
            }
        } else {
            j10 = 0;
        }
        c9079f.m38998Q1(iM38987D1);
        return j10;
    }

    /* JADX INFO: renamed from: e */
    public void m39421e(C9079f c9079f) {
        this.f34426a.clear();
        int size = c9079f.f34193J0.size();
        for (int i10 = 0; i10 < size; i10++) {
            C9078e c9078e = (C9078e) c9079f.f34193J0.get(i10);
            C9078e.b bVarM38873A = c9078e.m38873A();
            C9078e.b bVar = C9078e.b.MATCH_CONSTRAINT;
            if (bVarM38873A == bVar || c9078e.m38905Q() == bVar) {
                this.f34426a.add(c9078e);
            }
        }
        c9079f.m38990G1();
    }
}
