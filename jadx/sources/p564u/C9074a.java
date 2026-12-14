package p564u;

import p527r.C8846d;
import p527r.C8851i;

/* JADX INFO: renamed from: u.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9074a extends AbstractC9083j {

    /* JADX INFO: renamed from: L0 */
    private int f33956L0 = 0;

    /* JADX INFO: renamed from: M0 */
    private boolean f33957M0 = true;

    /* JADX INFO: renamed from: N0 */
    private int f33958N0 = 0;

    /* JADX INFO: renamed from: O0 */
    boolean f33959O0 = false;

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: g */
    public void mo38831g(C8846d c8846d, boolean z10) {
        C9077d[] c9077dArr;
        boolean z11;
        int i10;
        int i11;
        int i12;
        C9077d[] c9077dArr2 = this.f34032V;
        c9077dArr2[0] = this.f34024N;
        c9077dArr2[2] = this.f34025O;
        c9077dArr2[1] = this.f34026P;
        c9077dArr2[3] = this.f34027Q;
        int i13 = 0;
        while (true) {
            c9077dArr = this.f34032V;
            if (i13 >= c9077dArr.length) {
                break;
            }
            C9077d c9077d = c9077dArr[i13];
            c9077d.f33990i = c8846d.m37831q(c9077d);
            i13++;
        }
        int i14 = this.f33956L0;
        if (i14 < 0 || i14 >= 4) {
            return;
        }
        C9077d c9077d2 = c9077dArr[i14];
        if (!this.f33959O0) {
            m38835n1();
        }
        if (this.f33959O0) {
            this.f33959O0 = false;
            int i15 = this.f33956L0;
            if (i15 == 0 || i15 == 1) {
                c8846d.m37822f(this.f34024N.f33990i, this.f34046e0);
                c8846d.m37822f(this.f34026P.f33990i, this.f34046e0);
                return;
            } else {
                if (i15 == 2 || i15 == 3) {
                    c8846d.m37822f(this.f34025O.f33990i, this.f34048f0);
                    c8846d.m37822f(this.f34027Q.f33990i, this.f34048f0);
                    return;
                }
                return;
            }
        }
        int i16 = 0;
        while (true) {
            if (i16 >= this.f34178K0) {
                z11 = false;
                break;
            }
            C9078e c9078e = this.f34177J0[i16];
            if ((this.f33957M0 || c9078e.mo38832h()) && ((((i11 = this.f33956L0) == 0 || i11 == 1) && c9078e.m38873A() == C9078e.b.MATCH_CONSTRAINT && c9078e.f34024N.f33987f != null && c9078e.f34026P.f33987f != null) || (((i12 = this.f33956L0) == 2 || i12 == 3) && c9078e.m38905Q() == C9078e.b.MATCH_CONSTRAINT && c9078e.f34025O.f33987f != null && c9078e.f34027Q.f33987f != null))) {
                z11 = true;
                break;
            }
            i16++;
        }
        boolean z12 = this.f34024N.m38860l() || this.f34026P.m38860l();
        boolean z13 = this.f34025O.m38860l() || this.f34027Q.m38860l();
        int i17 = !(!z11 && (((i10 = this.f33956L0) == 0 && z12) || ((i10 == 2 && z13) || ((i10 == 1 && z12) || (i10 == 3 && z13))))) ? 4 : 5;
        for (int i18 = 0; i18 < this.f34178K0; i18++) {
            C9078e c9078e2 = this.f34177J0[i18];
            if (this.f33957M0 || c9078e2.mo38832h()) {
                C8851i c8851iM37831q = c8846d.m37831q(c9078e2.f34032V[this.f33956L0]);
                C9077d[] c9077dArr3 = c9078e2.f34032V;
                int i19 = this.f33956L0;
                C9077d c9077d3 = c9077dArr3[i19];
                c9077d3.f33990i = c8851iM37831q;
                C9077d c9077d4 = c9077d3.f33987f;
                int i20 = (c9077d4 == null || c9077d4.f33985d != this) ? 0 : c9077d3.f33988g;
                if (i19 == 0 || i19 == 2) {
                    c8846d.m37825i(c9077d2.f33990i, c8851iM37831q, this.f33958N0 - i20, z11);
                } else {
                    c8846d.m37823g(c9077d2.f33990i, c8851iM37831q, this.f33958N0 + i20, z11);
                }
                c8846d.m37821e(c9077d2.f33990i, c8851iM37831q, this.f33958N0 + i20, i17);
            }
        }
        int i21 = this.f33956L0;
        if (i21 == 0) {
            c8846d.m37821e(this.f34026P.f33990i, this.f34024N.f33990i, 0, 8);
            c8846d.m37821e(this.f34024N.f33990i, this.f34036Z.f34026P.f33990i, 0, 4);
            c8846d.m37821e(this.f34024N.f33990i, this.f34036Z.f34024N.f33990i, 0, 0);
            return;
        }
        if (i21 == 1) {
            c8846d.m37821e(this.f34024N.f33990i, this.f34026P.f33990i, 0, 8);
            c8846d.m37821e(this.f34024N.f33990i, this.f34036Z.f34024N.f33990i, 0, 4);
            c8846d.m37821e(this.f34024N.f33990i, this.f34036Z.f34026P.f33990i, 0, 0);
        } else if (i21 == 2) {
            c8846d.m37821e(this.f34027Q.f33990i, this.f34025O.f33990i, 0, 8);
            c8846d.m37821e(this.f34025O.f33990i, this.f34036Z.f34027Q.f33990i, 0, 4);
            c8846d.m37821e(this.f34025O.f33990i, this.f34036Z.f34025O.f33990i, 0, 0);
        } else if (i21 == 3) {
            c8846d.m37821e(this.f34025O.f33990i, this.f34027Q.f33990i, 0, 8);
            c8846d.m37821e(this.f34025O.f33990i, this.f34036Z.f34025O.f33990i, 0, 4);
            c8846d.m37821e(this.f34025O.f33990i, this.f34036Z.f34027Q.f33990i, 0, 0);
        }
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: h */
    public boolean mo38832h() {
        return true;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: k0 */
    public boolean mo38833k0() {
        return this.f33959O0;
    }

    @Override // p564u.C9078e
    /* JADX INFO: renamed from: l0 */
    public boolean mo38834l0() {
        return this.f33959O0;
    }

    /* JADX INFO: renamed from: n1 */
    public boolean m38835n1() {
        int i10;
        int i11;
        int i12;
        boolean z10 = true;
        int i13 = 0;
        while (true) {
            i10 = this.f34178K0;
            if (i13 >= i10) {
                break;
            }
            C9078e c9078e = this.f34177J0[i13];
            if ((this.f33957M0 || c9078e.mo38832h()) && ((((i11 = this.f33956L0) == 0 || i11 == 1) && !c9078e.mo38833k0()) || (((i12 = this.f33956L0) == 2 || i12 == 3) && !c9078e.mo38834l0()))) {
                z10 = false;
            }
            i13++;
        }
        if (!z10 || i10 <= 0) {
            return false;
        }
        int iMax = 0;
        boolean z11 = false;
        for (int i14 = 0; i14 < this.f34178K0; i14++) {
            C9078e c9078e2 = this.f34177J0[i14];
            if (this.f33957M0 || c9078e2.mo38832h()) {
                if (!z11) {
                    int i15 = this.f33956L0;
                    if (i15 == 0) {
                        iMax = c9078e2.mo38954o(C9077d.b.LEFT).m38853e();
                    } else if (i15 == 1) {
                        iMax = c9078e2.mo38954o(C9077d.b.RIGHT).m38853e();
                    } else if (i15 == 2) {
                        iMax = c9078e2.mo38954o(C9077d.b.TOP).m38853e();
                    } else if (i15 == 3) {
                        iMax = c9078e2.mo38954o(C9077d.b.BOTTOM).m38853e();
                    }
                    z11 = true;
                }
                int i16 = this.f33956L0;
                if (i16 == 0) {
                    iMax = Math.min(iMax, c9078e2.mo38954o(C9077d.b.LEFT).m38853e());
                } else if (i16 == 1) {
                    iMax = Math.max(iMax, c9078e2.mo38954o(C9077d.b.RIGHT).m38853e());
                } else if (i16 == 2) {
                    iMax = Math.min(iMax, c9078e2.mo38954o(C9077d.b.TOP).m38853e());
                } else if (i16 == 3) {
                    iMax = Math.max(iMax, c9078e2.mo38954o(C9077d.b.BOTTOM).m38853e());
                }
            }
        }
        int i17 = iMax + this.f33958N0;
        int i18 = this.f33956L0;
        if (i18 == 0 || i18 == 1) {
            m38977z0(i17, i17);
        } else {
            m38878C0(i17, i17);
        }
        this.f33959O0 = true;
        return true;
    }

    /* JADX INFO: renamed from: o1 */
    public boolean m38836o1() {
        return this.f33957M0;
    }

    /* JADX INFO: renamed from: p1 */
    public int m38837p1() {
        return this.f33956L0;
    }

    /* JADX INFO: renamed from: q1 */
    public int m38838q1() {
        return this.f33958N0;
    }

    /* JADX INFO: renamed from: r1 */
    public int m38839r1() {
        int i10 = this.f33956L0;
        if (i10 == 0 || i10 == 1) {
            return 0;
        }
        return (i10 == 2 || i10 == 3) ? 1 : -1;
    }

    /* JADX INFO: renamed from: s1 */
    protected void m38840s1() {
        for (int i10 = 0; i10 < this.f34178K0; i10++) {
            C9078e c9078e = this.f34177J0[i10];
            if (this.f33957M0 || c9078e.mo38832h()) {
                int i11 = this.f33956L0;
                if (i11 == 0 || i11 == 1) {
                    c9078e.m38898M0(0, true);
                } else if (i11 == 2 || i11 == 3) {
                    c9078e.m38898M0(1, true);
                }
            }
        }
    }

    /* JADX INFO: renamed from: t1 */
    public void m38841t1(boolean z10) {
        this.f33957M0 = z10;
    }

    @Override // p564u.C9078e
    public String toString() {
        String str = "[Barrier] " + m38964t() + " {";
        for (int i10 = 0; i10 < this.f34178K0; i10++) {
            C9078e c9078e = this.f34177J0[i10];
            if (i10 > 0) {
                str = str + ", ";
            }
            str = str + c9078e.m38964t();
        }
        return str + "}";
    }

    /* JADX INFO: renamed from: u1 */
    public void m38842u1(int i10) {
        this.f33956L0 = i10;
    }

    /* JADX INFO: renamed from: v1 */
    public void m38843v1(int i10) {
        this.f33958N0 = i10;
    }
}
