package p576v;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p564u.AbstractC9083j;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;
import p564u.C9081h;

/* JADX INFO: renamed from: v.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C9183e {

    /* JADX INFO: renamed from: a */
    private C9079f f34444a;

    /* JADX INFO: renamed from: d */
    private C9079f f34447d;

    /* JADX INFO: renamed from: b */
    private boolean f34445b = true;

    /* JADX INFO: renamed from: c */
    private boolean f34446c = true;

    /* JADX INFO: renamed from: e */
    private ArrayList f34448e = new ArrayList();

    /* JADX INFO: renamed from: f */
    private ArrayList f34449f = new ArrayList();

    /* JADX INFO: renamed from: g */
    private C9180b.b f34450g = null;

    /* JADX INFO: renamed from: h */
    private C9180b.a f34451h = new C9180b.a();

    /* JADX INFO: renamed from: i */
    ArrayList f34452i = new ArrayList();

    public C9183e(C9079f c9079f) {
        this.f34444a = c9079f;
        this.f34447d = c9079f;
    }

    /* JADX INFO: renamed from: a */
    private void m39431a(C9184f c9184f, int i10, int i11, C9184f c9184f2, ArrayList arrayList, C9191m c9191m) {
        C9183e c9183e;
        int i12;
        C9184f c9184f3;
        ArrayList arrayList2;
        AbstractC9194p abstractC9194p = c9184f.f34456d;
        if (abstractC9194p.f34508c == null) {
            C9079f c9079f = this.f34444a;
            if (abstractC9194p == c9079f.f34045e || abstractC9194p == c9079f.f34047f) {
                return;
            }
            if (c9191m == null) {
                c9191m = new C9191m(abstractC9194p, i11);
                arrayList.add(c9191m);
            }
            C9191m c9191m2 = c9191m;
            abstractC9194p.f34508c = c9191m2;
            c9191m2.m39467a(abstractC9194p);
            for (InterfaceC9182d interfaceC9182d : abstractC9194p.f34513h.f34463k) {
                if (interfaceC9182d instanceof C9184f) {
                    c9183e = this;
                    i12 = i10;
                    c9184f3 = c9184f2;
                    arrayList2 = arrayList;
                    c9183e.m39431a((C9184f) interfaceC9182d, i12, 0, c9184f3, arrayList2, c9191m2);
                } else {
                    c9183e = this;
                    i12 = i10;
                    c9184f3 = c9184f2;
                    arrayList2 = arrayList;
                }
                this = c9183e;
                i10 = i12;
                c9184f2 = c9184f3;
                arrayList = arrayList2;
            }
            C9183e c9183e2 = this;
            int i13 = i10;
            C9184f c9184f4 = c9184f2;
            ArrayList arrayList3 = arrayList;
            for (InterfaceC9182d interfaceC9182d2 : abstractC9194p.f34514i.f34463k) {
                if (interfaceC9182d2 instanceof C9184f) {
                    c9183e2.m39431a((C9184f) interfaceC9182d2, i13, 1, c9184f4, arrayList3, c9191m2);
                }
            }
            if (i13 == 1 && (abstractC9194p instanceof C9192n)) {
                for (InterfaceC9182d interfaceC9182d3 : ((C9192n) abstractC9194p).f34488k.f34463k) {
                    if (interfaceC9182d3 instanceof C9184f) {
                        c9183e2.m39431a((C9184f) interfaceC9182d3, i13, 2, c9184f4, arrayList3, c9191m2);
                    }
                }
            }
            for (C9184f c9184f5 : abstractC9194p.f34513h.f34464l) {
                if (c9184f5 == c9184f4) {
                    c9191m2.f34482b = true;
                }
                c9183e2.m39431a(c9184f5, i13, 0, c9184f4, arrayList3, c9191m2);
            }
            for (C9184f c9184f6 : abstractC9194p.f34514i.f34464l) {
                if (c9184f6 == c9184f4) {
                    c9191m2.f34482b = true;
                }
                c9183e2.m39431a(c9184f6, i13, 1, c9184f4, arrayList3, c9191m2);
            }
            if (i13 == 1 && (abstractC9194p instanceof C9192n)) {
                Iterator it = ((C9192n) abstractC9194p).f34488k.f34464l.iterator();
                while (it.hasNext()) {
                    c9183e2.m39431a((C9184f) it.next(), i13, 2, c9184f4, arrayList3, c9191m2);
                }
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:169:0x0284 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:194:0x0008 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX INFO: renamed from: b */
    private boolean m39432b(C9079f c9079f) {
        C9078e.b bVar;
        int i10;
        char c10;
        C9078e.b bVar2;
        C9078e.b bVar3;
        C9078e.b bVar4;
        C9078e.b bVar5;
        for (C9078e c9078e : c9079f.f34193J0) {
            C9078e.b[] bVarArr = c9078e.f34035Y;
            C9078e.b bVar6 = bVarArr[0];
            C9078e.b bVar7 = bVarArr[1];
            if (c9078e.m38909S() == 8) {
                c9078e.f34037a = true;
            } else {
                if (c9078e.f34003A < 1.0f && bVar6 == C9078e.b.MATCH_CONSTRAINT) {
                    c9078e.f34079v = 2;
                }
                if (c9078e.f34009D < 1.0f && bVar7 == C9078e.b.MATCH_CONSTRAINT) {
                    c9078e.f34081w = 2;
                }
                if (c9078e.m38968v() > 0.0f) {
                    C9078e.b bVar8 = C9078e.b.MATCH_CONSTRAINT;
                    if (bVar6 == bVar8 && (bVar7 == C9078e.b.WRAP_CONTENT || bVar7 == C9078e.b.FIXED)) {
                        c9078e.f34079v = 3;
                    } else if (bVar7 == bVar8 && (bVar6 == C9078e.b.WRAP_CONTENT || bVar6 == C9078e.b.FIXED)) {
                        c9078e.f34081w = 3;
                    } else if (bVar6 == bVar8 && bVar7 == bVar8) {
                        if (c9078e.f34079v == 0) {
                            c9078e.f34079v = 3;
                        }
                        if (c9078e.f34081w == 0) {
                            c9078e.f34081w = 3;
                        }
                    }
                }
                C9078e.b bVar9 = C9078e.b.MATCH_CONSTRAINT;
                if (bVar6 == bVar9 && c9078e.f34079v == 1 && (c9078e.f34024N.f33987f == null || c9078e.f34026P.f33987f == null)) {
                    bVar6 = C9078e.b.WRAP_CONTENT;
                }
                if (bVar7 == bVar9 && c9078e.f34081w == 1 && (c9078e.f34025O.f33987f == null || c9078e.f34027Q.f33987f == null)) {
                    bVar7 = C9078e.b.WRAP_CONTENT;
                }
                C9190l c9190l = c9078e.f34045e;
                c9190l.f34509d = bVar6;
                int i11 = c9078e.f34079v;
                c9190l.f34506a = i11;
                C9192n c9192n = c9078e.f34047f;
                c9192n.f34509d = bVar7;
                int i12 = c9078e.f34081w;
                c9192n.f34506a = i12;
                C9078e.b bVar10 = C9078e.b.MATCH_PARENT;
                if ((bVar6 == bVar10 || bVar6 == C9078e.b.FIXED || bVar6 == C9078e.b.WRAP_CONTENT) && (bVar7 == bVar10 || bVar7 == C9078e.b.FIXED || bVar7 == C9078e.b.WRAP_CONTENT)) {
                    C9078e.b bVar11 = bVar7;
                    C9078e.b bVar12 = bVar6;
                    int iM38911T = c9078e.m38911T();
                    if (bVar12 == bVar10) {
                        iM38911T = (c9079f.m38911T() - c9078e.f34024N.f33988g) - c9078e.f34026P.f33988g;
                        bVar12 = C9078e.b.FIXED;
                    }
                    int i13 = iM38911T;
                    int iM38972x = c9078e.m38972x();
                    if (bVar11 == bVar10) {
                        iM38972x = (c9079f.m38972x() - c9078e.f34025O.f33988g) - c9078e.f34027Q.f33988g;
                        bVar11 = C9078e.b.FIXED;
                    }
                    m39435l(c9078e, bVar12, i13, bVar11, iM38972x);
                    c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                    c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                    c9078e.f34037a = true;
                } else {
                    if (bVar6 == bVar9) {
                        bVar2 = bVar9;
                        C9078e.b bVar13 = C9078e.b.WRAP_CONTENT;
                        c10 = 0;
                        if (bVar7 != bVar13 && bVar7 != C9078e.b.FIXED) {
                            bVar = bVar7;
                            i10 = 3;
                        } else if (i11 == 3) {
                            if (bVar7 == bVar13) {
                                m39435l(c9078e, bVar13, 0, bVar13, 0);
                            }
                            int iM38972x2 = c9078e.m38972x();
                            int i14 = (int) ((iM38972x2 * c9078e.f34042c0) + 0.5f);
                            C9078e.b bVar14 = C9078e.b.FIXED;
                            m39435l(c9078e, bVar14, i14, bVar14, iM38972x2);
                            c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                            c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                            c9078e.f34037a = true;
                        } else if (i11 == 1) {
                            m39435l(c9078e, bVar13, 0, bVar7, 0);
                            c9078e.f34045e.f34510e.f34474m = c9078e.m38911T();
                        } else {
                            bVar = bVar7;
                            i10 = 3;
                            if (i11 == 2) {
                                C9078e.b bVar15 = c9079f.f34035Y[0];
                                C9078e.b bVar16 = C9078e.b.FIXED;
                                if (bVar15 == bVar16 || bVar15 == bVar10) {
                                    m39435l(c9078e, bVar16, (int) ((c9078e.f34003A * c9079f.m38911T()) + 0.5f), bVar, c9078e.m38972x());
                                    c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                    c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                    c9078e.f34037a = true;
                                }
                            } else {
                                C9077d[] c9077dArr = c9078e.f34032V;
                                if (c9077dArr[0].f33987f == null || c9077dArr[1].f33987f == null) {
                                    m39435l(c9078e, bVar13, 0, bVar, 0);
                                    c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                    c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                    c9078e.f34037a = true;
                                } else if (bVar == bVar2 || !(bVar6 == (bVar4 = C9078e.b.WRAP_CONTENT) || bVar6 == C9078e.b.FIXED)) {
                                    bVar3 = bVar6;
                                    if (bVar3 != bVar2 && bVar == bVar2) {
                                        if (i11 == 1 || i12 == 1) {
                                            C9078e.b bVar17 = C9078e.b.WRAP_CONTENT;
                                            m39435l(c9078e, bVar17, 0, bVar17, 0);
                                            c9078e.f34045e.f34510e.f34474m = c9078e.m38911T();
                                            c9078e.f34047f.f34510e.f34474m = c9078e.m38972x();
                                        } else if (i12 == 2 && i11 == 2) {
                                            C9078e.b[] bVarArr2 = c9079f.f34035Y;
                                            C9078e.b bVar18 = bVarArr2[c10];
                                            C9078e.b bVar19 = C9078e.b.FIXED;
                                            if (bVar18 == bVar19 && bVarArr2[1] == bVar19) {
                                                m39435l(c9078e, bVar19, (int) ((c9078e.f34003A * c9079f.m38911T()) + 0.5f), bVar19, (int) ((c9078e.f34009D * c9079f.m38972x()) + 0.5f));
                                                c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                                c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                                c9078e.f34037a = true;
                                            }
                                        }
                                    }
                                } else if (i12 == i10) {
                                    if (bVar6 == bVar4) {
                                        m39435l(c9078e, bVar4, 0, bVar4, 0);
                                    }
                                    int iM38911T2 = c9078e.m38911T();
                                    float f10 = c9078e.f34042c0;
                                    if (c9078e.m38970w() == -1) {
                                        f10 = 1.0f / f10;
                                    }
                                    C9078e.b bVar20 = C9078e.b.FIXED;
                                    m39435l(c9078e, bVar20, iM38911T2, bVar20, (int) ((iM38911T2 * f10) + 0.5f));
                                    c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                    c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                    c9078e.f34037a = true;
                                } else if (i12 == 1) {
                                    m39435l(c9078e, bVar6, 0, bVar4, 0);
                                    c9078e.f34047f.f34510e.f34474m = c9078e.m38972x();
                                } else {
                                    bVar3 = bVar6;
                                    if (i12 == 2) {
                                        C9078e.b bVar21 = c9079f.f34035Y[1];
                                        bVar5 = bVar;
                                        C9078e.b bVar22 = C9078e.b.FIXED;
                                        if (bVar21 == bVar22 || bVar21 == bVar10) {
                                            m39435l(c9078e, bVar3, c9078e.m38911T(), bVar22, (int) ((c9078e.f34009D * c9079f.m38972x()) + 0.5f));
                                            c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                            c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                            c9078e.f34037a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    } else {
                                        bVar5 = bVar;
                                        C9077d[] c9077dArr2 = c9078e.f34032V;
                                        if (c9077dArr2[2].f33987f == null || c9077dArr2[i10].f33987f == null) {
                                            m39435l(c9078e, bVar4, 0, bVar5, 0);
                                            c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                                            c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                                            c9078e.f34037a = true;
                                        } else {
                                            bVar = bVar5;
                                            if (bVar3 != bVar2) {
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    } else {
                        bVar = bVar7;
                        i10 = 3;
                        c10 = 0;
                        bVar2 = bVar9;
                    }
                    if (bVar == bVar2) {
                    }
                    bVar3 = bVar6;
                    if (bVar3 != bVar2) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    private int m39433e(C9079f c9079f, int i10) {
        int size = this.f34452i.size();
        long jMax = 0;
        for (int i11 = 0; i11 < size; i11++) {
            jMax = Math.max(jMax, ((C9191m) this.f34452i.get(i11)).m39468b(c9079f, i10));
        }
        return (int) jMax;
    }

    /* JADX INFO: renamed from: i */
    private void m39434i(AbstractC9194p abstractC9194p, int i10, ArrayList arrayList) {
        for (InterfaceC9182d interfaceC9182d : abstractC9194p.f34513h.f34463k) {
            if (interfaceC9182d instanceof C9184f) {
                m39431a((C9184f) interfaceC9182d, i10, 0, abstractC9194p.f34514i, arrayList, null);
            } else if (interfaceC9182d instanceof AbstractC9194p) {
                m39431a(((AbstractC9194p) interfaceC9182d).f34513h, i10, 0, abstractC9194p.f34514i, arrayList, null);
            }
        }
        for (InterfaceC9182d interfaceC9182d2 : abstractC9194p.f34514i.f34463k) {
            if (interfaceC9182d2 instanceof C9184f) {
                m39431a((C9184f) interfaceC9182d2, i10, 1, abstractC9194p.f34513h, arrayList, null);
            } else if (interfaceC9182d2 instanceof AbstractC9194p) {
                m39431a(((AbstractC9194p) interfaceC9182d2).f34514i, i10, 1, abstractC9194p.f34513h, arrayList, null);
            }
        }
        int i11 = i10;
        if (i11 == 1) {
            for (InterfaceC9182d interfaceC9182d3 : ((C9192n) abstractC9194p).f34488k.f34463k) {
                if (interfaceC9182d3 instanceof C9184f) {
                    m39431a((C9184f) interfaceC9182d3, i11, 2, null, arrayList, null);
                }
                i11 = i10;
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private void m39435l(C9078e c9078e, C9078e.b bVar, int i10, C9078e.b bVar2, int i11) {
        C9180b.a aVar = this.f34451h;
        aVar.f34432a = bVar;
        aVar.f34433b = bVar2;
        aVar.f34434c = i10;
        aVar.f34435d = i11;
        this.f34450g.mo14271b(c9078e, aVar);
        c9078e.m38934e1(this.f34451h.f34436e);
        c9078e.m38884F0(this.f34451h.f34437f);
        c9078e.m38882E0(this.f34451h.f34439h);
        c9078e.m38967u0(this.f34451h.f34438g);
    }

    /* JADX INFO: renamed from: c */
    public void m39436c() {
        m39437d(this.f34448e);
        this.f34452i.clear();
        C9191m.f34480h = 0;
        m39434i(this.f34444a.f34045e, 0, this.f34452i);
        m39434i(this.f34444a.f34047f, 1, this.f34452i);
        this.f34445b = false;
    }

    /* JADX INFO: renamed from: d */
    public void m39437d(ArrayList arrayList) {
        arrayList.clear();
        this.f34447d.f34045e.mo39428f();
        this.f34447d.f34047f.mo39428f();
        arrayList.add(this.f34447d.f34045e);
        arrayList.add(this.f34447d.f34047f);
        HashSet hashSet = null;
        for (C9078e c9078e : this.f34447d.f34193J0) {
            if (c9078e instanceof C9081h) {
                arrayList.add(new C9188j(c9078e));
            } else {
                if (c9078e.m38936f0()) {
                    if (c9078e.f34041c == null) {
                        c9078e.f34041c = new C9181c(c9078e, 0);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c9078e.f34041c);
                } else {
                    arrayList.add(c9078e.f34045e);
                }
                if (c9078e.m38940h0()) {
                    if (c9078e.f34043d == null) {
                        c9078e.f34043d = new C9181c(c9078e, 1);
                    }
                    if (hashSet == null) {
                        hashSet = new HashSet();
                    }
                    hashSet.add(c9078e.f34043d);
                } else {
                    arrayList.add(c9078e.f34047f);
                }
                if (c9078e instanceof AbstractC9083j) {
                    arrayList.add(new C9189k(c9078e));
                }
            }
        }
        if (hashSet != null) {
            arrayList.addAll(hashSet);
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            ((AbstractC9194p) it.next()).mo39428f();
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            AbstractC9194p abstractC9194p = (AbstractC9194p) it2.next();
            if (abstractC9194p.f34507b != this.f34447d) {
                abstractC9194p.mo39426d();
            }
        }
    }

    /* JADX INFO: renamed from: f */
    public boolean m39438f(boolean z10) {
        boolean z11;
        boolean z12 = false;
        if (this.f34445b || this.f34446c) {
            for (C9078e c9078e : this.f34444a.f34193J0) {
                c9078e.m38952n();
                c9078e.f34037a = false;
                c9078e.f34045e.m39464r();
                c9078e.f34047f.m39469q();
            }
            this.f34444a.m38952n();
            C9079f c9079f = this.f34444a;
            c9079f.f34037a = false;
            c9079f.f34045e.m39464r();
            this.f34444a.f34047f.m39469q();
            this.f34446c = false;
        }
        if (m39432b(this.f34447d)) {
            return false;
        }
        this.f34444a.m38939g1(0);
        this.f34444a.m38941h1(0);
        C9078e.b bVarM38966u = this.f34444a.m38966u(0);
        C9078e.b bVarM38966u2 = this.f34444a.m38966u(1);
        if (this.f34445b) {
            m39436c();
        }
        int iM38913U = this.f34444a.m38913U();
        int iM38915V = this.f34444a.m38915V();
        this.f34444a.f34045e.f34513h.mo39447d(iM38913U);
        this.f34444a.f34047f.f34513h.mo39447d(iM38915V);
        m39443m();
        C9078e.b bVar = C9078e.b.WRAP_CONTENT;
        if (bVarM38966u == bVar || bVarM38966u2 == bVar) {
            if (z10) {
                Iterator it = this.f34448e.iterator();
                while (it.hasNext()) {
                    if (!((AbstractC9194p) it.next()).mo39430m()) {
                        z10 = false;
                        break;
                    }
                }
            }
            if (z10 && bVarM38966u == C9078e.b.WRAP_CONTENT) {
                this.f34444a.m38892J0(C9078e.b.FIXED);
                C9079f c9079f2 = this.f34444a;
                c9079f2.m38934e1(m39433e(c9079f2, 0));
                C9079f c9079f3 = this.f34444a;
                c9079f3.f34045e.f34510e.mo39447d(c9079f3.m38911T());
            }
            if (z10 && bVarM38966u2 == C9078e.b.WRAP_CONTENT) {
                this.f34444a.m38926a1(C9078e.b.FIXED);
                C9079f c9079f4 = this.f34444a;
                c9079f4.m38884F0(m39433e(c9079f4, 1));
                C9079f c9079f5 = this.f34444a;
                c9079f5.f34047f.f34510e.mo39447d(c9079f5.m38972x());
            }
        }
        C9079f c9079f6 = this.f34444a;
        C9078e.b bVar2 = c9079f6.f34035Y[0];
        C9078e.b bVar3 = C9078e.b.FIXED;
        if (bVar2 == bVar3 || bVar2 == C9078e.b.MATCH_PARENT) {
            int iM38911T = c9079f6.m38911T() + iM38913U;
            this.f34444a.f34045e.f34514i.mo39447d(iM38911T);
            this.f34444a.f34045e.f34510e.mo39447d(iM38911T - iM38913U);
            m39443m();
            C9079f c9079f7 = this.f34444a;
            C9078e.b bVar4 = c9079f7.f34035Y[1];
            if (bVar4 == bVar3 || bVar4 == C9078e.b.MATCH_PARENT) {
                int iM38972x = c9079f7.m38972x() + iM38915V;
                this.f34444a.f34047f.f34514i.mo39447d(iM38972x);
                this.f34444a.f34047f.f34510e.mo39447d(iM38972x - iM38915V);
            }
            m39443m();
            z11 = true;
        } else {
            z11 = false;
        }
        for (AbstractC9194p abstractC9194p : this.f34448e) {
            if (abstractC9194p.f34507b != this.f34444a || abstractC9194p.f34512g) {
                abstractC9194p.mo39427e();
            }
        }
        for (AbstractC9194p abstractC9194p2 : this.f34448e) {
            if (z11 || abstractC9194p2.f34507b != this.f34444a) {
                if (!abstractC9194p2.f34513h.f34462j || ((!abstractC9194p2.f34514i.f34462j && !(abstractC9194p2 instanceof C9188j)) || (!abstractC9194p2.f34510e.f34462j && !(abstractC9194p2 instanceof C9181c) && !(abstractC9194p2 instanceof C9188j)))) {
                    this.f34444a.m38892J0(bVarM38966u);
                    this.f34444a.m38926a1(bVarM38966u2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f34444a.m38892J0(bVarM38966u);
        this.f34444a.m38926a1(bVarM38966u2);
        return z12;
    }

    /* JADX INFO: renamed from: g */
    public boolean m39439g(boolean z10) {
        if (this.f34445b) {
            for (C9078e c9078e : this.f34444a.f34193J0) {
                c9078e.m38952n();
                c9078e.f34037a = false;
                C9190l c9190l = c9078e.f34045e;
                c9190l.f34510e.f34462j = false;
                c9190l.f34512g = false;
                c9190l.m39464r();
                C9192n c9192n = c9078e.f34047f;
                c9192n.f34510e.f34462j = false;
                c9192n.f34512g = false;
                c9192n.m39469q();
            }
            this.f34444a.m38952n();
            C9079f c9079f = this.f34444a;
            c9079f.f34037a = false;
            C9190l c9190l2 = c9079f.f34045e;
            c9190l2.f34510e.f34462j = false;
            c9190l2.f34512g = false;
            c9190l2.m39464r();
            C9192n c9192n2 = this.f34444a.f34047f;
            c9192n2.f34510e.f34462j = false;
            c9192n2.f34512g = false;
            c9192n2.m39469q();
            m39436c();
        }
        if (m39432b(this.f34447d)) {
            return false;
        }
        this.f34444a.m38939g1(0);
        this.f34444a.m38941h1(0);
        this.f34444a.f34045e.f34513h.mo39447d(0);
        this.f34444a.f34047f.f34513h.mo39447d(0);
        return true;
    }

    /* JADX WARN: Code duplicated, block: B:36:0x00c1  */
    /* JADX INFO: renamed from: h */
    public boolean m39440h(boolean z10, int i10) {
        boolean z11;
        C9078e.b bVar;
        boolean z12 = false;
        C9078e.b bVarM38966u = this.f34444a.m38966u(0);
        C9078e.b bVarM38966u2 = this.f34444a.m38966u(1);
        int iM38913U = this.f34444a.m38913U();
        int iM38915V = this.f34444a.m38915V();
        if (z10 && (bVarM38966u == (bVar = C9078e.b.WRAP_CONTENT) || bVarM38966u2 == bVar)) {
            for (AbstractC9194p abstractC9194p : this.f34448e) {
                if (abstractC9194p.f34511f == i10 && !abstractC9194p.mo39430m()) {
                    z10 = false;
                    break;
                }
            }
            if (i10 == 0) {
                if (z10 && bVarM38966u == C9078e.b.WRAP_CONTENT) {
                    this.f34444a.m38892J0(C9078e.b.FIXED);
                    C9079f c9079f = this.f34444a;
                    c9079f.m38934e1(m39433e(c9079f, 0));
                    C9079f c9079f2 = this.f34444a;
                    c9079f2.f34045e.f34510e.mo39447d(c9079f2.m38911T());
                }
            } else if (z10 && bVarM38966u2 == C9078e.b.WRAP_CONTENT) {
                this.f34444a.m38926a1(C9078e.b.FIXED);
                C9079f c9079f3 = this.f34444a;
                c9079f3.m38884F0(m39433e(c9079f3, 1));
                C9079f c9079f4 = this.f34444a;
                c9079f4.f34047f.f34510e.mo39447d(c9079f4.m38972x());
            }
        }
        if (i10 == 0) {
            C9079f c9079f5 = this.f34444a;
            C9078e.b bVar2 = c9079f5.f34035Y[0];
            if (bVar2 == C9078e.b.FIXED || bVar2 == C9078e.b.MATCH_PARENT) {
                int iM38911T = c9079f5.m38911T() + iM38913U;
                this.f34444a.f34045e.f34514i.mo39447d(iM38911T);
                this.f34444a.f34045e.f34510e.mo39447d(iM38911T - iM38913U);
                z11 = true;
            } else {
                z11 = false;
            }
        } else {
            C9079f c9079f6 = this.f34444a;
            C9078e.b bVar3 = c9079f6.f34035Y[1];
            if (bVar3 == C9078e.b.FIXED || bVar3 == C9078e.b.MATCH_PARENT) {
                int iM38972x = c9079f6.m38972x() + iM38915V;
                this.f34444a.f34047f.f34514i.mo39447d(iM38972x);
                this.f34444a.f34047f.f34510e.mo39447d(iM38972x - iM38915V);
                z11 = true;
            } else {
                z11 = false;
            }
        }
        m39443m();
        for (AbstractC9194p abstractC9194p2 : this.f34448e) {
            if (abstractC9194p2.f34511f == i10 && (abstractC9194p2.f34507b != this.f34444a || abstractC9194p2.f34512g)) {
                abstractC9194p2.mo39427e();
            }
        }
        for (AbstractC9194p abstractC9194p3 : this.f34448e) {
            if (abstractC9194p3.f34511f == i10 && (z11 || abstractC9194p3.f34507b != this.f34444a)) {
                if (!abstractC9194p3.f34513h.f34462j || !abstractC9194p3.f34514i.f34462j || (!(abstractC9194p3 instanceof C9181c) && !abstractC9194p3.f34510e.f34462j)) {
                    this.f34444a.m38892J0(bVarM38966u);
                    this.f34444a.m38926a1(bVarM38966u2);
                    return z12;
                }
            }
        }
        z12 = true;
        this.f34444a.m38892J0(bVarM38966u);
        this.f34444a.m38926a1(bVarM38966u2);
        return z12;
    }

    /* JADX INFO: renamed from: j */
    public void m39441j() {
        this.f34445b = true;
    }

    /* JADX INFO: renamed from: k */
    public void m39442k() {
        this.f34446c = true;
    }

    /* JADX INFO: renamed from: m */
    public void m39443m() {
        C9183e c9183e;
        C9185g c9185g;
        for (C9078e c9078e : this.f34444a.f34193J0) {
            if (!c9078e.f34037a) {
                C9078e.b[] bVarArr = c9078e.f34035Y;
                boolean z10 = false;
                C9078e.b bVar = bVarArr[0];
                C9078e.b bVar2 = bVarArr[1];
                int i10 = c9078e.f34079v;
                int i11 = c9078e.f34081w;
                C9078e.b bVar3 = C9078e.b.WRAP_CONTENT;
                boolean z11 = bVar == bVar3 || (bVar == C9078e.b.MATCH_CONSTRAINT && i10 == 1);
                if (bVar2 == bVar3 || (bVar2 == C9078e.b.MATCH_CONSTRAINT && i11 == 1)) {
                    z10 = true;
                }
                C9185g c9185g2 = c9078e.f34045e.f34510e;
                boolean z12 = c9185g2.f34462j;
                C9185g c9185g3 = c9078e.f34047f.f34510e;
                boolean z13 = c9185g3.f34462j;
                if (z12 && z13) {
                    C9078e.b bVar4 = C9078e.b.FIXED;
                    c9183e = this;
                    c9183e.m39435l(c9078e, bVar4, c9185g2.f34459g, bVar4, c9185g3.f34459g);
                    c9078e.f34037a = true;
                } else if (z12 && z10) {
                    c9183e = this;
                    c9183e.m39435l(c9078e, C9078e.b.FIXED, c9185g2.f34459g, bVar3, c9185g3.f34459g);
                    if (bVar2 == C9078e.b.MATCH_CONSTRAINT) {
                        c9078e.f34047f.f34510e.f34474m = c9078e.m38972x();
                    } else {
                        c9078e.f34047f.f34510e.mo39447d(c9078e.m38972x());
                        c9078e.f34037a = true;
                    }
                } else {
                    c9183e = this;
                    if (z13 && z11) {
                        c9183e.m39435l(c9078e, bVar3, c9185g2.f34459g, C9078e.b.FIXED, c9185g3.f34459g);
                        if (bVar == C9078e.b.MATCH_CONSTRAINT) {
                            c9078e.f34045e.f34510e.f34474m = c9078e.m38911T();
                        } else {
                            c9078e.f34045e.f34510e.mo39447d(c9078e.m38911T());
                            c9078e.f34037a = true;
                        }
                    }
                }
                if (c9078e.f34037a && (c9185g = c9078e.f34047f.f34489l) != null) {
                    c9185g.mo39447d(c9078e.m38956p());
                }
                this = c9183e;
            }
        }
    }

    /* JADX INFO: renamed from: n */
    public void m39444n(C9180b.b bVar) {
        this.f34450g = bVar;
    }
}
