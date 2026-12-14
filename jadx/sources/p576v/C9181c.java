package p576v;

import java.util.ArrayList;
import java.util.Iterator;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;

/* JADX INFO: renamed from: v.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9181c extends AbstractC9194p {

    /* JADX INFO: renamed from: k */
    ArrayList f34442k;

    /* JADX INFO: renamed from: l */
    private int f34443l;

    public C9181c(C9078e c9078e, int i10) {
        super(c9078e);
        this.f34442k = new ArrayList();
        this.f34511f = i10;
        m39422q();
    }

    /* JADX INFO: renamed from: q */
    private void m39422q() {
        C9078e c9078e;
        C9078e c9078e2 = this.f34507b;
        C9078e c9078eM38895L = c9078e2.m38895L(this.f34511f);
        while (true) {
            C9078e c9078e3 = c9078eM38895L;
            c9078e = c9078e2;
            c9078e2 = c9078e3;
            if (c9078e2 == null) {
                break;
            } else {
                c9078eM38895L = c9078e2.m38895L(this.f34511f);
            }
        }
        this.f34507b = c9078e;
        this.f34442k.add(c9078e.m38899N(this.f34511f));
        C9078e c9078eM38891J = c9078e.m38891J(this.f34511f);
        while (c9078eM38891J != null) {
            this.f34442k.add(c9078eM38891J.m38899N(this.f34511f));
            c9078eM38891J = c9078eM38891J.m38891J(this.f34511f);
        }
        for (AbstractC9194p abstractC9194p : this.f34442k) {
            int i10 = this.f34511f;
            if (i10 == 0) {
                abstractC9194p.f34507b.f34041c = this;
            } else if (i10 == 1) {
                abstractC9194p.f34507b.f34043d = this;
            }
        }
        if (this.f34511f == 0 && ((C9079f) this.f34507b.m38893K()).m38993J1() && this.f34442k.size() > 1) {
            ArrayList arrayList = this.f34442k;
            this.f34507b = ((AbstractC9194p) arrayList.get(arrayList.size() - 1)).f34507b;
        }
        this.f34443l = this.f34511f == 0 ? this.f34507b.m38976z() : this.f34507b.m38903P();
    }

    /* JADX INFO: renamed from: r */
    private C9078e m39423r() {
        for (int i10 = 0; i10 < this.f34442k.size(); i10++) {
            AbstractC9194p abstractC9194p = (AbstractC9194p) this.f34442k.get(i10);
            if (abstractC9194p.f34507b.m38909S() != 8) {
                return abstractC9194p.f34507b;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: s */
    private C9078e m39424s() {
        for (int size = this.f34442k.size() - 1; size >= 0; size--) {
            AbstractC9194p abstractC9194p = (AbstractC9194p) this.f34442k.get(size);
            if (abstractC9194p.f34507b.m38909S() != 8) {
                return abstractC9194p.f34507b;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:90:0x0160  */
    @Override // p576v.AbstractC9194p, p576v.InterfaceC9182d
    /* JADX INFO: renamed from: a */
    public void mo39425a(InterfaceC9182d interfaceC9182d) {
        int i10;
        int i11;
        boolean z10;
        float f10;
        float f11;
        int i12;
        int i13;
        int i14;
        int i15;
        float f12;
        int i16;
        int i17;
        int i18;
        int i19;
        boolean z11;
        if (this.f34513h.f34462j && this.f34514i.f34462j) {
            C9078e c9078eM38893K = this.f34507b.m38893K();
            boolean zM38993J1 = c9078eM38893K instanceof C9079f ? ((C9079f) c9078eM38893K).m38993J1() : false;
            int i20 = this.f34514i.f34459g - this.f34513h.f34459g;
            int size = this.f34442k.size();
            int i21 = 0;
            while (true) {
                i10 = -1;
                i11 = 8;
                if (i21 >= size) {
                    i21 = -1;
                    break;
                } else if (((AbstractC9194p) this.f34442k.get(i21)).f34507b.m38909S() != 8) {
                    break;
                } else {
                    i21++;
                }
            }
            int i22 = size - 1;
            for (int i23 = i22; i23 >= 0; i23--) {
                if (((AbstractC9194p) this.f34442k.get(i23)).f34507b.m38909S() != 8) {
                    i10 = i23;
                    break;
                }
            }
            int i24 = 0;
            while (true) {
                if (i24 >= 2) {
                    z10 = zM38993J1;
                    f10 = 0.0f;
                    f11 = 0.0f;
                    i12 = 0;
                    i13 = 0;
                    i14 = 0;
                    break;
                }
                int i25 = 0;
                i13 = 0;
                i14 = 0;
                int i26 = 0;
                f11 = 0.0f;
                while (i25 < size) {
                    AbstractC9194p abstractC9194p = (AbstractC9194p) this.f34442k.get(i25);
                    if (abstractC9194p.f34507b.m38909S() == i11) {
                        z11 = zM38993J1;
                    } else {
                        i26++;
                        if (i25 > 0 && i25 >= i21) {
                            i13 += abstractC9194p.f34513h.f34458f;
                        }
                        C9185g c9185g = abstractC9194p.f34510e;
                        int i27 = c9185g.f34459g;
                        boolean z12 = abstractC9194p.f34509d != C9078e.b.MATCH_CONSTRAINT;
                        if (z12) {
                            int i28 = this.f34511f;
                            if (i28 == 0 && !abstractC9194p.f34507b.f34045e.f34510e.f34462j) {
                                return;
                            }
                            if (i28 == 1 && !abstractC9194p.f34507b.f34047f.f34510e.f34462j) {
                                return;
                            } else {
                                z11 = zM38993J1;
                            }
                        } else {
                            z11 = zM38993J1;
                            if (abstractC9194p.f34506a == 1 && i24 == 0) {
                                i27 = c9185g.f34474m;
                                i14++;
                            } else if (c9185g.f34462j) {
                            }
                            z12 = true;
                        }
                        if (z12) {
                            i13 += i27;
                        } else {
                            i14++;
                            float f13 = abstractC9194p.f34507b.f34006B0[this.f34511f];
                            if (f13 >= 0.0f) {
                                f11 += f13;
                            }
                        }
                        if (i25 < i22 && i25 < i10) {
                            i13 += -abstractC9194p.f34514i.f34458f;
                        }
                    }
                    i25++;
                    zM38993J1 = z11;
                    i11 = 8;
                }
                z10 = zM38993J1;
                f10 = 0.0f;
                if (i13 < i20 || i14 == 0) {
                    i12 = i26;
                    break;
                } else {
                    i24++;
                    zM38993J1 = z10;
                    i11 = 8;
                }
            }
            int i29 = this.f34513h.f34459g;
            if (z10) {
                i29 = this.f34514i.f34459g;
            }
            float f14 = 0.5f;
            if (i13 > i20) {
                i29 = z10 ? i29 + ((int) (((i13 - i20) / 2.0f) + 0.5f)) : i29 - ((int) (((i13 - i20) / 2.0f) + 0.5f));
            }
            if (i14 > 0) {
                float f15 = i20 - i13;
                int i30 = (int) ((f15 / i14) + 0.5f);
                int i31 = 0;
                int i32 = 0;
                while (i31 < size) {
                    AbstractC9194p abstractC9194p2 = (AbstractC9194p) this.f34442k.get(i31);
                    float f16 = f14;
                    int i33 = i29;
                    if (abstractC9194p2.f34507b.m38909S() != 8 && abstractC9194p2.f34509d == C9078e.b.MATCH_CONSTRAINT) {
                        C9185g c9185g2 = abstractC9194p2.f34510e;
                        if (c9185g2.f34462j) {
                            i30 = i30;
                            i32 = i32;
                        } else {
                            int i34 = f11 > f10 ? (int) (((abstractC9194p2.f34507b.f34006B0[this.f34511f] * f15) / f11) + f16) : i30;
                            if (this.f34511f == 0) {
                                C9078e c9078e = abstractC9194p2.f34507b;
                                i18 = c9078e.f34087z;
                                i19 = c9078e.f34085y;
                            } else {
                                C9078e c9078e2 = abstractC9194p2.f34507b;
                                i18 = c9078e2.f34007C;
                                i19 = c9078e2.f34005B;
                            }
                            int i35 = i32;
                            int iMax = Math.max(i19, abstractC9194p2.f34506a == 1 ? Math.min(i34, c9185g2.f34474m) : i34);
                            if (i18 > 0) {
                                iMax = Math.min(i18, iMax);
                            }
                            if (iMax != i34) {
                                i32 = i35 + 1;
                                i34 = iMax;
                            } else {
                                i32 = i35;
                            }
                            abstractC9194p2.f34510e.mo39447d(i34);
                        }
                    } else {
                        i30 = i30;
                        i32 = i32;
                    }
                    i31++;
                    f14 = f16;
                    i29 = i33;
                    f15 = f15;
                    i30 = i30;
                }
                i15 = i29;
                f12 = f14;
                int i36 = i32;
                if (i36 > 0) {
                    i14 -= i36;
                    i13 = 0;
                    for (int i37 = 0; i37 < size; i37++) {
                        AbstractC9194p abstractC9194p3 = (AbstractC9194p) this.f34442k.get(i37);
                        if (abstractC9194p3.f34507b.m38909S() != 8) {
                            if (i37 > 0 && i37 >= i21) {
                                i13 += abstractC9194p3.f34513h.f34458f;
                            }
                            i13 += abstractC9194p3.f34510e.f34459g;
                            if (i37 < i22 && i37 < i10) {
                                i13 += -abstractC9194p3.f34514i.f34458f;
                            }
                        }
                    }
                }
                i17 = 2;
                if (this.f34443l == 2 && i36 == 0) {
                    i16 = 0;
                    this.f34443l = 0;
                } else {
                    i16 = 0;
                }
            } else {
                i15 = i29;
                f12 = 0.5f;
                i16 = 0;
                i17 = 2;
            }
            if (i13 > i20) {
                this.f34443l = i17;
            }
            if (i12 > 0 && i14 == 0 && i21 == i10) {
                this.f34443l = i17;
            }
            int i38 = this.f34443l;
            if (i38 == 1) {
                int i39 = i12 > 1 ? (i20 - i13) / (i12 - 1) : i12 == 1 ? (i20 - i13) / 2 : i16;
                if (i14 > 0) {
                    i39 = i16;
                }
                int i40 = i15;
                while (i16 < size) {
                    AbstractC9194p abstractC9194p4 = (AbstractC9194p) this.f34442k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC9194p4.f34507b.m38909S() == 8) {
                        abstractC9194p4.f34513h.mo39447d(i40);
                        abstractC9194p4.f34514i.mo39447d(i40);
                    } else {
                        if (i16 > 0) {
                            i40 = z10 ? i40 - i39 : i40 + i39;
                        }
                        if (i16 > 0 && i16 >= i21) {
                            i40 = z10 ? i40 - abstractC9194p4.f34513h.f34458f : i40 + abstractC9194p4.f34513h.f34458f;
                        }
                        if (z10) {
                            abstractC9194p4.f34514i.mo39447d(i40);
                        } else {
                            abstractC9194p4.f34513h.mo39447d(i40);
                        }
                        C9185g c9185g3 = abstractC9194p4.f34510e;
                        int i41 = c9185g3.f34459g;
                        if (abstractC9194p4.f34509d == C9078e.b.MATCH_CONSTRAINT && abstractC9194p4.f34506a == 1) {
                            i41 = c9185g3.f34474m;
                        }
                        i40 = z10 ? i40 - i41 : i40 + i41;
                        if (z10) {
                            abstractC9194p4.f34513h.mo39447d(i40);
                        } else {
                            abstractC9194p4.f34514i.mo39447d(i40);
                        }
                        abstractC9194p4.f34512g = true;
                        if (i16 < i22 && i16 < i10) {
                            i40 = z10 ? i40 - (-abstractC9194p4.f34514i.f34458f) : i40 + (-abstractC9194p4.f34514i.f34458f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 0) {
                int i42 = (i20 - i13) / (i12 + 1);
                if (i14 > 0) {
                    i42 = i16;
                }
                int i43 = i15;
                while (i16 < size) {
                    AbstractC9194p abstractC9194p5 = (AbstractC9194p) this.f34442k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC9194p5.f34507b.m38909S() == 8) {
                        abstractC9194p5.f34513h.mo39447d(i43);
                        abstractC9194p5.f34514i.mo39447d(i43);
                    } else {
                        int i44 = z10 ? i43 - i42 : i43 + i42;
                        if (i16 > 0 && i16 >= i21) {
                            i44 = z10 ? i44 - abstractC9194p5.f34513h.f34458f : i44 + abstractC9194p5.f34513h.f34458f;
                        }
                        if (z10) {
                            abstractC9194p5.f34514i.mo39447d(i44);
                        } else {
                            abstractC9194p5.f34513h.mo39447d(i44);
                        }
                        C9185g c9185g4 = abstractC9194p5.f34510e;
                        int iMin = c9185g4.f34459g;
                        if (abstractC9194p5.f34509d == C9078e.b.MATCH_CONSTRAINT && abstractC9194p5.f34506a == 1) {
                            iMin = Math.min(iMin, c9185g4.f34474m);
                        }
                        i43 = z10 ? i44 - iMin : i44 + iMin;
                        if (z10) {
                            abstractC9194p5.f34513h.mo39447d(i43);
                        } else {
                            abstractC9194p5.f34514i.mo39447d(i43);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i43 = z10 ? i43 - (-abstractC9194p5.f34514i.f34458f) : i43 + (-abstractC9194p5.f34514i.f34458f);
                        }
                    }
                    i16++;
                }
                return;
            }
            if (i38 == 2) {
                float fM38974y = this.f34511f == 0 ? this.f34507b.m38974y() : this.f34507b.m38901O();
                if (z10) {
                    fM38974y = 1.0f - fM38974y;
                }
                int i45 = (int) (((i20 - i13) * fM38974y) + f12);
                if (i45 < 0 || i14 > 0) {
                    i45 = i16;
                }
                int i46 = z10 ? i15 - i45 : i15 + i45;
                while (i16 < size) {
                    AbstractC9194p abstractC9194p6 = (AbstractC9194p) this.f34442k.get(z10 ? size - (i16 + 1) : i16);
                    if (abstractC9194p6.f34507b.m38909S() == 8) {
                        abstractC9194p6.f34513h.mo39447d(i46);
                        abstractC9194p6.f34514i.mo39447d(i46);
                    } else {
                        if (i16 > 0 && i16 >= i21) {
                            i46 = z10 ? i46 - abstractC9194p6.f34513h.f34458f : i46 + abstractC9194p6.f34513h.f34458f;
                        }
                        if (z10) {
                            abstractC9194p6.f34514i.mo39447d(i46);
                        } else {
                            abstractC9194p6.f34513h.mo39447d(i46);
                        }
                        C9185g c9185g5 = abstractC9194p6.f34510e;
                        int i47 = c9185g5.f34459g;
                        if (abstractC9194p6.f34509d == C9078e.b.MATCH_CONSTRAINT && abstractC9194p6.f34506a == 1) {
                            i47 = c9185g5.f34474m;
                        }
                        i46 = z10 ? i46 - i47 : i46 + i47;
                        if (z10) {
                            abstractC9194p6.f34513h.mo39447d(i46);
                        } else {
                            abstractC9194p6.f34514i.mo39447d(i46);
                        }
                        if (i16 < i22 && i16 < i10) {
                            i46 = z10 ? i46 - (-abstractC9194p6.f34514i.f34458f) : i46 + (-abstractC9194p6.f34514i.f34458f);
                        }
                    }
                    i16++;
                }
            }
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: d */
    void mo39426d() {
        Iterator it = this.f34442k.iterator();
        while (it.hasNext()) {
            ((AbstractC9194p) it.next()).mo39426d();
        }
        int size = this.f34442k.size();
        if (size < 1) {
            return;
        }
        C9078e c9078e = ((AbstractC9194p) this.f34442k.get(0)).f34507b;
        C9078e c9078e2 = ((AbstractC9194p) this.f34442k.get(size - 1)).f34507b;
        if (this.f34511f == 0) {
            C9077d c9077d = c9078e.f34024N;
            C9077d c9077d2 = c9078e2.f34026P;
            C9184f c9184fM39485i = m39485i(c9077d, 0);
            int iM38854f = c9077d.m38854f();
            C9078e c9078eM39423r = m39423r();
            if (c9078eM39423r != null) {
                iM38854f = c9078eM39423r.f34024N.m38854f();
            }
            if (c9184fM39485i != null) {
                m39481b(this.f34513h, c9184fM39485i, iM38854f);
            }
            C9184f c9184fM39485i2 = m39485i(c9077d2, 0);
            int iM38854f2 = c9077d2.m38854f();
            C9078e c9078eM39424s = m39424s();
            if (c9078eM39424s != null) {
                iM38854f2 = c9078eM39424s.f34026P.m38854f();
            }
            if (c9184fM39485i2 != null) {
                m39481b(this.f34514i, c9184fM39485i2, -iM38854f2);
            }
        } else {
            C9077d c9077d3 = c9078e.f34025O;
            C9077d c9077d4 = c9078e2.f34027Q;
            C9184f c9184fM39485i3 = m39485i(c9077d3, 1);
            int iM38854f3 = c9077d3.m38854f();
            C9078e c9078eM39423r2 = m39423r();
            if (c9078eM39423r2 != null) {
                iM38854f3 = c9078eM39423r2.f34025O.m38854f();
            }
            if (c9184fM39485i3 != null) {
                m39481b(this.f34513h, c9184fM39485i3, iM38854f3);
            }
            C9184f c9184fM39485i4 = m39485i(c9077d4, 1);
            int iM38854f4 = c9077d4.m38854f();
            C9078e c9078eM39424s2 = m39424s();
            if (c9078eM39424s2 != null) {
                iM38854f4 = c9078eM39424s2.f34027Q.m38854f();
            }
            if (c9184fM39485i4 != null) {
                m39481b(this.f34514i, c9184fM39485i4, -iM38854f4);
            }
        }
        this.f34513h.f34453a = this;
        this.f34514i.f34453a = this;
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: e */
    public void mo39427e() {
        for (int i10 = 0; i10 < this.f34442k.size(); i10++) {
            ((AbstractC9194p) this.f34442k.get(i10)).mo39427e();
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: f */
    void mo39428f() {
        this.f34508c = null;
        Iterator it = this.f34442k.iterator();
        while (it.hasNext()) {
            ((AbstractC9194p) it.next()).mo39428f();
        }
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: j */
    public long mo39429j() {
        int size = this.f34442k.size();
        long jMo39429j = 0;
        for (int i10 = 0; i10 < size; i10++) {
            AbstractC9194p abstractC9194p = (AbstractC9194p) this.f34442k.get(i10);
            jMo39429j = jMo39429j + ((long) abstractC9194p.f34513h.f34458f) + abstractC9194p.mo39429j() + ((long) abstractC9194p.f34514i.f34458f);
        }
        return jMo39429j;
    }

    @Override // p576v.AbstractC9194p
    /* JADX INFO: renamed from: m */
    boolean mo39430m() {
        int size = this.f34442k.size();
        for (int i10 = 0; i10 < size; i10++) {
            if (!((AbstractC9194p) this.f34442k.get(i10)).mo39430m()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder("ChainRun ");
        sb2.append(this.f34511f == 0 ? "horizontal : " : "vertical : ");
        for (AbstractC9194p abstractC9194p : this.f34442k) {
            sb2.append("<");
            sb2.append(abstractC9194p);
            sb2.append("> ");
        }
        return sb2.toString();
    }
}
