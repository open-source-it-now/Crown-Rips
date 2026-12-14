package p576v;

import java.util.ArrayList;
import p564u.C9074a;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;
import p564u.C9081h;

/* JADX INFO: renamed from: v.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9186h {

    /* JADX INFO: renamed from: a */
    private static C9180b.a f34475a = new C9180b.a();

    /* JADX INFO: renamed from: b */
    private static int f34476b = 0;

    /* JADX INFO: renamed from: c */
    private static int f34477c = 0;

    /* JADX INFO: renamed from: a */
    private static boolean m39448a(int i10, C9078e c9078e) {
        C9078e.b bVar;
        C9078e.b bVar2;
        C9078e.b bVarM38873A = c9078e.m38873A();
        C9078e.b bVarM38905Q = c9078e.m38905Q();
        C9079f c9079f = c9078e.m38893K() != null ? (C9079f) c9078e.m38893K() : null;
        if (c9079f != null) {
            c9079f.m38873A();
            C9078e.b bVar3 = C9078e.b.FIXED;
        }
        if (c9079f != null) {
            c9079f.m38905Q();
            C9078e.b bVar4 = C9078e.b.FIXED;
        }
        C9078e.b bVar5 = C9078e.b.FIXED;
        boolean z10 = bVarM38873A == bVar5 || c9078e.mo38833k0() || bVarM38873A == C9078e.b.WRAP_CONTENT || (bVarM38873A == (bVar2 = C9078e.b.MATCH_CONSTRAINT) && c9078e.f34079v == 0 && c9078e.f34042c0 == 0.0f && c9078e.m38919X(0)) || (bVarM38873A == bVar2 && c9078e.f34079v == 1 && c9078e.m38925a0(0, c9078e.m38911T()));
        boolean z11 = bVarM38905Q == bVar5 || c9078e.mo38834l0() || bVarM38905Q == C9078e.b.WRAP_CONTENT || (bVarM38905Q == (bVar = C9078e.b.MATCH_CONSTRAINT) && c9078e.f34081w == 0 && c9078e.f34042c0 == 0.0f && c9078e.m38919X(1)) || (bVarM38873A == bVar && c9078e.f34081w == 1 && c9078e.m38925a0(1, c9078e.m38972x()));
        if (c9078e.f34042c0 <= 0.0f || !(z10 || z11)) {
            return z10 && z11;
        }
        return true;
    }

    /* JADX INFO: renamed from: b */
    private static void m39449b(int i10, C9078e c9078e, C9180b.b bVar, boolean z10) {
        C9077d c9077d;
        C9077d c9077d2;
        C9077d c9077d3;
        C9077d c9077d4;
        C9077d c9077d5;
        if (c9078e.m38930d0()) {
            return;
        }
        f34476b++;
        if (!(c9078e instanceof C9079f) && c9078e.m38945j0()) {
            int i11 = i10 + 1;
            if (m39448a(i11, c9078e)) {
                C9079f.m38978M1(i11, c9078e, bVar, new C9180b.a(), C9180b.a.f34429k);
            }
        }
        C9077d c9077dMo38954o = c9078e.mo38954o(C9077d.b.LEFT);
        C9077d c9077dMo38954o2 = c9078e.mo38954o(C9077d.b.RIGHT);
        int iM38853e = c9077dMo38954o.m38853e();
        int iM38853e2 = c9077dMo38954o2.m38853e();
        if (c9077dMo38954o.m38852d() != null && c9077dMo38954o.m38862n()) {
            for (C9077d c9077d6 : c9077dMo38954o.m38852d()) {
                C9078e c9078e2 = c9077d6.f33985d;
                int i12 = i10 + 1;
                boolean zM39448a = m39448a(i12, c9078e2);
                if (c9078e2.m38945j0() && zM39448a) {
                    C9079f.m38978M1(i12, c9078e2, bVar, new C9180b.a(), C9180b.a.f34429k);
                }
                C9078e.b bVarM38873A = c9078e2.m38873A();
                C9078e.b bVar2 = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38873A != bVar2 || zM39448a) {
                    if (!c9078e2.m38945j0()) {
                        C9077d c9077d7 = c9078e2.f34024N;
                        if (c9077d6 == c9077d7 && c9078e2.f34026P.f33987f == null) {
                            int iM38854f = c9077d7.m38854f() + iM38853e;
                            c9078e2.m38977z0(iM38854f, c9078e2.m38911T() + iM38854f);
                            m39449b(i12, c9078e2, bVar, z10);
                        } else {
                            C9077d c9077d8 = c9078e2.f34026P;
                            if (c9077d6 == c9077d8 && c9077d7.f33987f == null) {
                                int iM38854f2 = iM38853e - c9077d8.m38854f();
                                c9078e2.m38977z0(iM38854f2 - c9078e2.m38911T(), iM38854f2);
                                m39449b(i12, c9078e2, bVar, z10);
                            } else if (c9077d6 == c9077d7 && (c9077d3 = c9077d8.f33987f) != null && c9077d3.m38862n() && !c9078e2.m38936f0()) {
                                m39451d(i12, bVar, c9078e2, z10);
                            }
                        }
                    }
                } else if (c9078e2.m38873A() == bVar2 && c9078e2.f34087z >= 0 && c9078e2.f34085y >= 0 && (c9078e2.m38909S() == 8 || (c9078e2.f34079v == 0 && c9078e2.m38968v() == 0.0f))) {
                    if (!c9078e2.m38936f0() && !c9078e2.m38942i0() && ((c9077d6 == c9078e2.f34024N && (c9077d5 = c9078e2.f34026P.f33987f) != null && c9077d5.m38862n()) || (c9077d6 == c9078e2.f34026P && (c9077d4 = c9078e2.f34024N.f33987f) != null && c9077d4.m38862n()))) {
                        if (!c9078e2.m38936f0()) {
                            m39452e(i12, c9078e, bVar, c9078e2, z10);
                        }
                    }
                }
            }
        }
        if (c9078e instanceof C9081h) {
            return;
        }
        if (c9077dMo38954o2.m38852d() != null && c9077dMo38954o2.m38862n()) {
            for (C9077d c9077d9 : c9077dMo38954o2.m38852d()) {
                C9078e c9078e3 = c9077d9.f33985d;
                int i13 = i10 + 1;
                boolean zM39448a2 = m39448a(i13, c9078e3);
                if (c9078e3.m38945j0() && zM39448a2) {
                    C9079f.m38978M1(i13, c9078e3, bVar, new C9180b.a(), C9180b.a.f34429k);
                }
                boolean z11 = (c9077d9 == c9078e3.f34024N && (c9077d2 = c9078e3.f34026P.f33987f) != null && c9077d2.m38862n()) || (c9077d9 == c9078e3.f34026P && (c9077d = c9078e3.f34024N.f33987f) != null && c9077d.m38862n());
                C9078e.b bVarM38873A2 = c9078e3.m38873A();
                C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38873A2 != bVar3 || zM39448a2) {
                    if (!c9078e3.m38945j0()) {
                        C9077d c9077d10 = c9078e3.f34024N;
                        if (c9077d9 == c9077d10 && c9078e3.f34026P.f33987f == null) {
                            int iM38854f3 = c9077d10.m38854f() + iM38853e2;
                            c9078e3.m38977z0(iM38854f3, c9078e3.m38911T() + iM38854f3);
                            m39449b(i13, c9078e3, bVar, z10);
                        } else {
                            C9077d c9077d11 = c9078e3.f34026P;
                            if (c9077d9 == c9077d11 && c9077d10.f33987f == null) {
                                int iM38854f4 = iM38853e2 - c9077d11.m38854f();
                                c9078e3.m38977z0(iM38854f4 - c9078e3.m38911T(), iM38854f4);
                                m39449b(i13, c9078e3, bVar, z10);
                            } else if (z11 && !c9078e3.m38936f0()) {
                                m39451d(i13, bVar, c9078e3, z10);
                            }
                        }
                    }
                } else if (c9078e3.m38873A() == bVar3 && c9078e3.f34087z >= 0 && c9078e3.f34085y >= 0 && (c9078e3.m38909S() == 8 || (c9078e3.f34079v == 0 && c9078e3.m38968v() == 0.0f))) {
                    if (!c9078e3.m38936f0() && !c9078e3.m38942i0() && z11 && !c9078e3.m38936f0()) {
                        m39452e(i13, c9078e, bVar, c9078e3, z10);
                    }
                }
            }
        }
        c9078e.m38953n0();
    }

    /* JADX INFO: renamed from: c */
    private static void m39450c(int i10, C9074a c9074a, C9180b.b bVar, int i11, boolean z10) {
        if (c9074a.m38835n1()) {
            if (i11 == 0) {
                m39449b(i10 + 1, c9074a, bVar, z10);
            } else {
                m39456i(i10 + 1, c9074a, bVar);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    private static void m39451d(int i10, C9180b.b bVar, C9078e c9078e, boolean z10) {
        float fM38974y = c9078e.m38974y();
        int iM38853e = c9078e.f34024N.f33987f.m38853e();
        int iM38853e2 = c9078e.f34026P.f33987f.m38853e();
        int iM38854f = c9078e.f34024N.m38854f() + iM38853e;
        int iM38854f2 = iM38853e2 - c9078e.f34026P.m38854f();
        if (iM38853e == iM38853e2) {
            fM38974y = 0.5f;
        } else {
            iM38853e = iM38854f;
            iM38853e2 = iM38854f2;
        }
        int iM38911T = c9078e.m38911T();
        int i11 = (iM38853e2 - iM38853e) - iM38911T;
        if (iM38853e > iM38853e2) {
            i11 = (iM38853e - iM38853e2) - iM38911T;
        }
        int i12 = ((int) (i11 > 0 ? (fM38974y * i11) + 0.5f : fM38974y * i11)) + iM38853e;
        int i13 = i12 + iM38911T;
        if (iM38853e > iM38853e2) {
            i13 = i12 - iM38911T;
        }
        c9078e.m38977z0(i12, i13);
        m39449b(i10 + 1, c9078e, bVar, z10);
    }

    /* JADX INFO: renamed from: e */
    private static void m39452e(int i10, C9078e c9078e, C9180b.b bVar, C9078e c9078e2, boolean z10) {
        float fM38974y = c9078e2.m38974y();
        int iM38853e = c9078e2.f34024N.f33987f.m38853e() + c9078e2.f34024N.m38854f();
        int iM38853e2 = c9078e2.f34026P.f33987f.m38853e() - c9078e2.f34026P.m38854f();
        if (iM38853e2 >= iM38853e) {
            int iM38911T = c9078e2.m38911T();
            if (c9078e2.m38909S() != 8) {
                int i11 = c9078e2.f34079v;
                if (i11 == 2) {
                    iM38911T = (int) (c9078e2.m38974y() * 0.5f * (c9078e instanceof C9079f ? c9078e.m38911T() : c9078e.m38893K().m38911T()));
                } else if (i11 == 0) {
                    iM38911T = iM38853e2 - iM38853e;
                }
                iM38911T = Math.max(c9078e2.f34085y, iM38911T);
                int i12 = c9078e2.f34087z;
                if (i12 > 0) {
                    iM38911T = Math.min(i12, iM38911T);
                }
            }
            int i13 = iM38853e + ((int) ((fM38974y * ((iM38853e2 - iM38853e) - iM38911T)) + 0.5f));
            c9078e2.m38977z0(i13, iM38911T + i13);
            m39449b(i10 + 1, c9078e2, bVar, z10);
        }
    }

    /* JADX INFO: renamed from: f */
    private static void m39453f(int i10, C9180b.b bVar, C9078e c9078e) {
        float fM38901O = c9078e.m38901O();
        int iM38853e = c9078e.f34025O.f33987f.m38853e();
        int iM38853e2 = c9078e.f34027Q.f33987f.m38853e();
        int iM38854f = c9078e.f34025O.m38854f() + iM38853e;
        int iM38854f2 = iM38853e2 - c9078e.f34027Q.m38854f();
        if (iM38853e == iM38853e2) {
            fM38901O = 0.5f;
        } else {
            iM38853e = iM38854f;
            iM38853e2 = iM38854f2;
        }
        int iM38972x = c9078e.m38972x();
        int i11 = (iM38853e2 - iM38853e) - iM38972x;
        if (iM38853e > iM38853e2) {
            i11 = (iM38853e - iM38853e2) - iM38972x;
        }
        int i12 = (int) (i11 > 0 ? (fM38901O * i11) + 0.5f : fM38901O * i11);
        int i13 = iM38853e + i12;
        int i14 = i13 + iM38972x;
        if (iM38853e > iM38853e2) {
            i13 = iM38853e - i12;
            i14 = i13 - iM38972x;
        }
        c9078e.m38878C0(i13, i14);
        m39456i(i10 + 1, c9078e, bVar);
    }

    /* JADX INFO: renamed from: g */
    private static void m39454g(int i10, C9078e c9078e, C9180b.b bVar, C9078e c9078e2) {
        float fM38901O = c9078e2.m38901O();
        int iM38853e = c9078e2.f34025O.f33987f.m38853e() + c9078e2.f34025O.m38854f();
        int iM38853e2 = c9078e2.f34027Q.f33987f.m38853e() - c9078e2.f34027Q.m38854f();
        if (iM38853e2 >= iM38853e) {
            int iM38972x = c9078e2.m38972x();
            if (c9078e2.m38909S() != 8) {
                int i11 = c9078e2.f34081w;
                if (i11 == 2) {
                    iM38972x = (int) (fM38901O * 0.5f * (c9078e instanceof C9079f ? c9078e.m38972x() : c9078e.m38893K().m38972x()));
                } else if (i11 == 0) {
                    iM38972x = iM38853e2 - iM38853e;
                }
                iM38972x = Math.max(c9078e2.f34005B, iM38972x);
                int i12 = c9078e2.f34007C;
                if (i12 > 0) {
                    iM38972x = Math.min(i12, iM38972x);
                }
            }
            int i13 = iM38853e + ((int) ((fM38901O * ((iM38853e2 - iM38853e) - iM38972x)) + 0.5f));
            c9078e2.m38878C0(i13, iM38972x + i13);
            m39456i(i10 + 1, c9078e2, bVar);
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m39455h(C9079f c9079f, C9180b.b bVar) {
        C9078e.b bVarM38873A = c9079f.m38873A();
        C9078e.b bVarM38905Q = c9079f.m38905Q();
        f34476b = 0;
        f34477c = 0;
        c9079f.m38963s0();
        ArrayList arrayListM39106l1 = c9079f.m39106l1();
        int size = arrayListM39106l1.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((C9078e) arrayListM39106l1.get(i10)).m38963s0();
        }
        boolean zM38993J1 = c9079f.m38993J1();
        if (bVarM38873A == C9078e.b.FIXED) {
            c9079f.m38977z0(0, c9079f.m38911T());
        } else {
            c9079f.m38874A0(0);
        }
        boolean z10 = false;
        boolean z11 = false;
        for (int i11 = 0; i11 < size; i11++) {
            C9078e c9078e = (C9078e) arrayListM39106l1.get(i11);
            if (c9078e instanceof C9081h) {
                C9081h c9081h = (C9081h) c9078e;
                if (c9081h.m39068m1() == 1) {
                    if (c9081h.m39069n1() != -1) {
                        c9081h.m39072q1(c9081h.m39069n1());
                    } else if (c9081h.m39070o1() != -1 && c9079f.mo38833k0()) {
                        c9081h.m39072q1(c9079f.m38911T() - c9081h.m39070o1());
                    } else if (c9079f.mo38833k0()) {
                        c9081h.m39072q1((int) ((c9081h.m39071p1() * c9079f.m38911T()) + 0.5f));
                    }
                    z10 = true;
                }
            } else if ((c9078e instanceof C9074a) && ((C9074a) c9078e).m38839r1() == 0) {
                z11 = true;
            }
        }
        if (z10) {
            for (int i12 = 0; i12 < size; i12++) {
                C9078e c9078e2 = (C9078e) arrayListM39106l1.get(i12);
                if (c9078e2 instanceof C9081h) {
                    C9081h c9081h2 = (C9081h) c9078e2;
                    if (c9081h2.m39068m1() == 1) {
                        m39449b(0, c9081h2, bVar, zM38993J1);
                    }
                }
            }
        }
        m39449b(0, c9079f, bVar, zM38993J1);
        if (z11) {
            for (int i13 = 0; i13 < size; i13++) {
                C9078e c9078e3 = (C9078e) arrayListM39106l1.get(i13);
                if (c9078e3 instanceof C9074a) {
                    C9074a c9074a = (C9074a) c9078e3;
                    if (c9074a.m38839r1() == 0) {
                        m39450c(0, c9074a, bVar, 0, zM38993J1);
                    }
                }
            }
        }
        if (bVarM38905Q == C9078e.b.FIXED) {
            c9079f.m38878C0(0, c9079f.m38972x());
        } else {
            c9079f.m38876B0(0);
        }
        boolean z12 = false;
        boolean z13 = false;
        for (int i14 = 0; i14 < size; i14++) {
            C9078e c9078e4 = (C9078e) arrayListM39106l1.get(i14);
            if (c9078e4 instanceof C9081h) {
                C9081h c9081h3 = (C9081h) c9078e4;
                if (c9081h3.m39068m1() == 0) {
                    if (c9081h3.m39069n1() != -1) {
                        c9081h3.m39072q1(c9081h3.m39069n1());
                    } else if (c9081h3.m39070o1() != -1 && c9079f.mo38834l0()) {
                        c9081h3.m39072q1(c9079f.m38972x() - c9081h3.m39070o1());
                    } else if (c9079f.mo38834l0()) {
                        c9081h3.m39072q1((int) ((c9081h3.m39071p1() * c9079f.m38972x()) + 0.5f));
                    }
                    z12 = true;
                }
            } else if ((c9078e4 instanceof C9074a) && ((C9074a) c9078e4).m38839r1() == 1) {
                z13 = true;
            }
        }
        if (z12) {
            for (int i15 = 0; i15 < size; i15++) {
                C9078e c9078e5 = (C9078e) arrayListM39106l1.get(i15);
                if (c9078e5 instanceof C9081h) {
                    C9081h c9081h4 = (C9081h) c9078e5;
                    if (c9081h4.m39068m1() == 0) {
                        m39456i(1, c9081h4, bVar);
                    }
                }
            }
        }
        m39456i(0, c9079f, bVar);
        if (z13) {
            for (int i16 = 0; i16 < size; i16++) {
                C9078e c9078e6 = (C9078e) arrayListM39106l1.get(i16);
                if (c9078e6 instanceof C9074a) {
                    C9074a c9074a2 = (C9074a) c9078e6;
                    if (c9074a2.m38839r1() == 1) {
                        m39450c(0, c9074a2, bVar, 1, zM38993J1);
                    }
                }
            }
        }
        for (int i17 = 0; i17 < size; i17++) {
            C9078e c9078e7 = (C9078e) arrayListM39106l1.get(i17);
            if (c9078e7.m38945j0() && m39448a(0, c9078e7)) {
                C9079f.m38978M1(0, c9078e7, bVar, f34475a, C9180b.a.f34429k);
                if (!(c9078e7 instanceof C9081h)) {
                    m39449b(0, c9078e7, bVar, zM38993J1);
                    m39456i(0, c9078e7, bVar);
                } else if (((C9081h) c9078e7).m39068m1() == 0) {
                    m39456i(0, c9078e7, bVar);
                } else {
                    m39449b(0, c9078e7, bVar, zM38993J1);
                }
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private static void m39456i(int i10, C9078e c9078e, C9180b.b bVar) {
        C9077d c9077d;
        C9077d c9077d2;
        C9077d c9077d3;
        C9077d c9077d4;
        C9077d c9077d5;
        if (c9078e.m38951m0()) {
            return;
        }
        f34477c++;
        if (!(c9078e instanceof C9079f) && c9078e.m38945j0()) {
            int i11 = i10 + 1;
            if (m39448a(i11, c9078e)) {
                C9079f.m38978M1(i11, c9078e, bVar, new C9180b.a(), C9180b.a.f34429k);
            }
        }
        C9077d c9077dMo38954o = c9078e.mo38954o(C9077d.b.TOP);
        C9077d c9077dMo38954o2 = c9078e.mo38954o(C9077d.b.BOTTOM);
        int iM38853e = c9077dMo38954o.m38853e();
        int iM38853e2 = c9077dMo38954o2.m38853e();
        if (c9077dMo38954o.m38852d() != null && c9077dMo38954o.m38862n()) {
            for (C9077d c9077d6 : c9077dMo38954o.m38852d()) {
                C9078e c9078e2 = c9077d6.f33985d;
                int i12 = i10 + 1;
                boolean zM39448a = m39448a(i12, c9078e2);
                if (c9078e2.m38945j0() && zM39448a) {
                    C9079f.m38978M1(i12, c9078e2, bVar, new C9180b.a(), C9180b.a.f34429k);
                }
                C9078e.b bVarM38905Q = c9078e2.m38905Q();
                C9078e.b bVar2 = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38905Q != bVar2 || zM39448a) {
                    if (!c9078e2.m38945j0()) {
                        C9077d c9077d7 = c9078e2.f34025O;
                        if (c9077d6 == c9077d7 && c9078e2.f34027Q.f33987f == null) {
                            int iM38854f = c9077d7.m38854f() + iM38853e;
                            c9078e2.m38878C0(iM38854f, c9078e2.m38972x() + iM38854f);
                            m39456i(i12, c9078e2, bVar);
                        } else {
                            C9077d c9077d8 = c9078e2.f34027Q;
                            if (c9077d6 == c9077d8 && c9077d8.f33987f == null) {
                                int iM38854f2 = iM38853e - c9077d8.m38854f();
                                c9078e2.m38878C0(iM38854f2 - c9078e2.m38972x(), iM38854f2);
                                m39456i(i12, c9078e2, bVar);
                            } else if (c9077d6 == c9077d7 && (c9077d3 = c9077d8.f33987f) != null && c9077d3.m38862n()) {
                                m39453f(i12, bVar, c9078e2);
                            }
                        }
                    }
                } else if (c9078e2.m38905Q() == bVar2 && c9078e2.f34007C >= 0 && c9078e2.f34005B >= 0 && (c9078e2.m38909S() == 8 || (c9078e2.f34081w == 0 && c9078e2.m38968v() == 0.0f))) {
                    if (!c9078e2.m38940h0() && !c9078e2.m38942i0() && ((c9077d6 == c9078e2.f34025O && (c9077d5 = c9078e2.f34027Q.f33987f) != null && c9077d5.m38862n()) || (c9077d6 == c9078e2.f34027Q && (c9077d4 = c9078e2.f34025O.f33987f) != null && c9077d4.m38862n()))) {
                        if (!c9078e2.m38940h0()) {
                            m39454g(i12, c9078e, bVar, c9078e2);
                        }
                    }
                }
            }
        }
        if (c9078e instanceof C9081h) {
            return;
        }
        if (c9077dMo38954o2.m38852d() != null && c9077dMo38954o2.m38862n()) {
            for (C9077d c9077d9 : c9077dMo38954o2.m38852d()) {
                C9078e c9078e3 = c9077d9.f33985d;
                int i13 = i10 + 1;
                boolean zM39448a2 = m39448a(i13, c9078e3);
                if (c9078e3.m38945j0() && zM39448a2) {
                    C9079f.m38978M1(i13, c9078e3, bVar, new C9180b.a(), C9180b.a.f34429k);
                }
                boolean z10 = (c9077d9 == c9078e3.f34025O && (c9077d2 = c9078e3.f34027Q.f33987f) != null && c9077d2.m38862n()) || (c9077d9 == c9078e3.f34027Q && (c9077d = c9078e3.f34025O.f33987f) != null && c9077d.m38862n());
                C9078e.b bVarM38905Q2 = c9078e3.m38905Q();
                C9078e.b bVar3 = C9078e.b.MATCH_CONSTRAINT;
                if (bVarM38905Q2 != bVar3 || zM39448a2) {
                    if (!c9078e3.m38945j0()) {
                        C9077d c9077d10 = c9078e3.f34025O;
                        if (c9077d9 == c9077d10 && c9078e3.f34027Q.f33987f == null) {
                            int iM38854f3 = c9077d10.m38854f() + iM38853e2;
                            c9078e3.m38878C0(iM38854f3, c9078e3.m38972x() + iM38854f3);
                            m39456i(i13, c9078e3, bVar);
                        } else {
                            C9077d c9077d11 = c9078e3.f34027Q;
                            if (c9077d9 == c9077d11 && c9077d10.f33987f == null) {
                                int iM38854f4 = iM38853e2 - c9077d11.m38854f();
                                c9078e3.m38878C0(iM38854f4 - c9078e3.m38972x(), iM38854f4);
                                m39456i(i13, c9078e3, bVar);
                            } else if (z10 && !c9078e3.m38940h0()) {
                                m39453f(i13, bVar, c9078e3);
                            }
                        }
                    }
                } else if (c9078e3.m38905Q() == bVar3 && c9078e3.f34007C >= 0 && c9078e3.f34005B >= 0 && (c9078e3.m38909S() == 8 || (c9078e3.f34081w == 0 && c9078e3.m38968v() == 0.0f))) {
                    if (!c9078e3.m38940h0() && !c9078e3.m38942i0() && z10 && !c9078e3.m38940h0()) {
                        m39454g(i13, c9078e, bVar, c9078e3);
                    }
                }
            }
        }
        C9077d c9077dMo38954o3 = c9078e.mo38954o(C9077d.b.BASELINE);
        if (c9077dMo38954o3.m38852d() != null && c9077dMo38954o3.m38862n()) {
            int iM38853e3 = c9077dMo38954o3.m38853e();
            for (C9077d c9077d12 : c9077dMo38954o3.m38852d()) {
                C9078e c9078e4 = c9077d12.f33985d;
                int i14 = i10 + 1;
                boolean zM39448a3 = m39448a(i14, c9078e4);
                if (c9078e4.m38945j0() && zM39448a3) {
                    C9079f.m38978M1(i14, c9078e4, bVar, new C9180b.a(), C9180b.a.f34429k);
                }
                if (c9078e4.m38905Q() != C9078e.b.MATCH_CONSTRAINT || zM39448a3) {
                    if (!c9078e4.m38945j0() && c9077d12 == c9078e4.f34028R) {
                        c9078e4.m38975y0(c9077d12.m38854f() + iM38853e3);
                        m39456i(i14, c9078e4, bVar);
                    }
                }
            }
        }
        c9078e.m38955o0();
    }
}
