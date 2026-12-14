package p576v;

import java.util.ArrayList;
import java.util.Iterator;
import p564u.AbstractC9083j;
import p564u.C9074a;
import p564u.C9077d;
import p564u.C9078e;
import p564u.C9079f;
import p564u.C9080g;
import p564u.C9081h;

/* JADX INFO: renamed from: v.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9187i {
    /* JADX INFO: renamed from: a */
    public static C9193o m39457a(C9078e c9078e, int i10, ArrayList arrayList, C9193o c9193o) {
        int iM39081m1;
        int i11 = i10 == 0 ? c9078e.f34016G0 : c9078e.f34018H0;
        if (i11 != -1 && (c9193o == null || i11 != c9193o.f34493b)) {
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                C9193o c9193o2 = (C9193o) arrayList.get(i12);
                if (c9193o2.m39474c() == i11) {
                    if (c9193o != null) {
                        c9193o.m39477g(i10, c9193o2);
                        arrayList.remove(c9193o);
                    }
                    c9193o = c9193o2;
                    break;
                }
            }
        } else if (i11 != -1) {
            return c9193o;
        }
        if (c9193o == null) {
            if ((c9078e instanceof AbstractC9083j) && (iM39081m1 = ((AbstractC9083j) c9078e).m39081m1(i10)) != -1) {
                for (int i13 = 0; i13 < arrayList.size(); i13++) {
                    C9193o c9193o3 = (C9193o) arrayList.get(i13);
                    if (c9193o3.m39474c() == iM39081m1) {
                        c9193o = c9193o3;
                        break;
                    }
                }
            }
            if (c9193o == null) {
                c9193o = new C9193o(i10);
            }
            arrayList.add(c9193o);
        }
        if (c9193o.m39472a(c9078e)) {
            if (c9078e instanceof C9081h) {
                C9081h c9081h = (C9081h) c9078e;
                c9081h.m39067l1().m38851c(c9081h.m39068m1() == 0 ? 1 : 0, arrayList, c9193o);
            }
            if (i10 == 0) {
                c9078e.f34016G0 = c9193o.m39474c();
                c9078e.f34024N.m38851c(i10, arrayList, c9193o);
                c9078e.f34026P.m38851c(i10, arrayList, c9193o);
            } else {
                c9078e.f34018H0 = c9193o.m39474c();
                c9078e.f34025O.m38851c(i10, arrayList, c9193o);
                c9078e.f34028R.m38851c(i10, arrayList, c9193o);
                c9078e.f34027Q.m38851c(i10, arrayList, c9193o);
            }
            c9078e.f34031U.m38851c(i10, arrayList, c9193o);
        }
        return c9193o;
    }

    /* JADX INFO: renamed from: b */
    private static C9193o m39458b(ArrayList arrayList, int i10) {
        int size = arrayList.size();
        for (int i11 = 0; i11 < size; i11++) {
            C9193o c9193o = (C9193o) arrayList.get(i11);
            if (i10 == c9193o.f34493b) {
                return c9193o;
            }
        }
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:176:0x0349  */
    /* JADX INFO: renamed from: c */
    public static boolean m39459c(C9079f c9079f, C9180b.b bVar) {
        C9193o c9193o;
        boolean z10;
        C9193o c9193o2;
        ArrayList arrayListM39106l1 = c9079f.m39106l1();
        int size = arrayListM39106l1.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            C9078e c9078e = (C9078e) arrayListM39106l1.get(i11);
            if (!m39460d(c9079f.m38873A(), c9079f.m38905Q(), c9078e.m38873A(), c9078e.m38905Q()) || (c9078e instanceof C9080g)) {
                return false;
            }
        }
        int i12 = 0;
        ArrayList arrayList = null;
        ArrayList<AbstractC9083j> arrayList2 = null;
        ArrayList arrayList3 = null;
        ArrayList<AbstractC9083j> arrayList4 = null;
        ArrayList arrayList5 = null;
        ArrayList arrayList6 = null;
        while (i12 < size) {
            C9078e c9078e2 = (C9078e) arrayListM39106l1.get(i12);
            if (!m39460d(c9079f.m38873A(), c9079f.m38905Q(), c9078e2.m38873A(), c9078e2.m38905Q())) {
                C9079f.m38978M1(i10, c9078e2, bVar, c9079f.f34125n1, C9180b.a.f34429k);
            }
            boolean z11 = c9078e2 instanceof C9081h;
            if (z11) {
                C9081h c9081h = (C9081h) c9078e2;
                if (c9081h.m39068m1() == 0) {
                    if (arrayList3 == null) {
                        arrayList3 = new ArrayList();
                    }
                    arrayList3.add(c9081h);
                }
                if (c9081h.m39068m1() == 1) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    arrayList.add(c9081h);
                }
            }
            if (c9078e2 instanceof AbstractC9083j) {
                if (c9078e2 instanceof C9074a) {
                    C9074a c9074a = (C9074a) c9078e2;
                    if (c9074a.m38839r1() == 0) {
                        if (arrayList2 == null) {
                            arrayList2 = new ArrayList();
                        }
                        arrayList2.add(c9074a);
                    }
                    if (c9074a.m38839r1() == 1) {
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(c9074a);
                    }
                } else {
                    AbstractC9083j abstractC9083j = (AbstractC9083j) c9078e2;
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList();
                    }
                    arrayList2.add(abstractC9083j);
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList();
                    }
                    arrayList4.add(abstractC9083j);
                }
            }
            if (c9078e2.f34024N.f33987f == null && c9078e2.f34026P.f33987f == null && !z11 && !(c9078e2 instanceof C9074a)) {
                if (arrayList5 == null) {
                    arrayList5 = new ArrayList();
                }
                arrayList5.add(c9078e2);
            }
            if (c9078e2.f34025O.f33987f == null && c9078e2.f34027Q.f33987f == null && c9078e2.f34028R.f33987f == null && !z11 && !(c9078e2 instanceof C9074a)) {
                if (arrayList6 == null) {
                    arrayList6 = new ArrayList();
                }
                arrayList6.add(c9078e2);
            }
            i12++;
            i10 = 0;
        }
        ArrayList<C9193o> arrayList7 = new ArrayList();
        if (arrayList != null) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                m39457a((C9081h) it.next(), 0, arrayList7, null);
            }
        }
        C9193o c9193o3 = null;
        int i13 = 0;
        if (arrayList2 != null) {
            for (AbstractC9083j abstractC9083j2 : arrayList2) {
                C9193o c9193oM39457a = m39457a(abstractC9083j2, i13, arrayList7, c9193o3);
                abstractC9083j2.m39080l1(arrayList7, i13, c9193oM39457a);
                c9193oM39457a.m39473b(arrayList7);
                c9193o3 = null;
                i13 = 0;
            }
        }
        C9077d c9077dMo38954o = c9079f.mo38954o(C9077d.b.LEFT);
        if (c9077dMo38954o.m38852d() != null) {
            Iterator it2 = c9077dMo38954o.m38852d().iterator();
            while (it2.hasNext()) {
                m39457a(((C9077d) it2.next()).f33985d, 0, arrayList7, null);
            }
        }
        C9077d c9077dMo38954o2 = c9079f.mo38954o(C9077d.b.RIGHT);
        if (c9077dMo38954o2.m38852d() != null) {
            Iterator it3 = c9077dMo38954o2.m38852d().iterator();
            while (it3.hasNext()) {
                m39457a(((C9077d) it3.next()).f33985d, 0, arrayList7, null);
            }
        }
        C9077d c9077dMo38954o3 = c9079f.mo38954o(C9077d.b.CENTER);
        if (c9077dMo38954o3.m38852d() != null) {
            Iterator it4 = c9077dMo38954o3.m38852d().iterator();
            while (it4.hasNext()) {
                m39457a(((C9077d) it4.next()).f33985d, 0, arrayList7, null);
            }
        }
        C9193o c9193o4 = null;
        if (arrayList5 != null) {
            Iterator it5 = arrayList5.iterator();
            while (it5.hasNext()) {
                m39457a((C9078e) it5.next(), 0, arrayList7, null);
            }
        }
        if (arrayList3 != null) {
            Iterator it6 = arrayList3.iterator();
            while (it6.hasNext()) {
                m39457a((C9081h) it6.next(), 1, arrayList7, null);
            }
        }
        int i14 = 1;
        if (arrayList4 != null) {
            for (AbstractC9083j abstractC9083j3 : arrayList4) {
                C9193o c9193oM39457a2 = m39457a(abstractC9083j3, i14, arrayList7, c9193o4);
                abstractC9083j3.m39080l1(arrayList7, i14, c9193oM39457a2);
                c9193oM39457a2.m39473b(arrayList7);
                c9193o4 = null;
                i14 = 1;
            }
        }
        C9077d c9077dMo38954o4 = c9079f.mo38954o(C9077d.b.TOP);
        if (c9077dMo38954o4.m38852d() != null) {
            Iterator it7 = c9077dMo38954o4.m38852d().iterator();
            while (it7.hasNext()) {
                m39457a(((C9077d) it7.next()).f33985d, 1, arrayList7, null);
            }
        }
        C9077d c9077dMo38954o5 = c9079f.mo38954o(C9077d.b.BASELINE);
        if (c9077dMo38954o5.m38852d() != null) {
            Iterator it8 = c9077dMo38954o5.m38852d().iterator();
            while (it8.hasNext()) {
                m39457a(((C9077d) it8.next()).f33985d, 1, arrayList7, null);
            }
        }
        C9077d c9077dMo38954o6 = c9079f.mo38954o(C9077d.b.BOTTOM);
        if (c9077dMo38954o6.m38852d() != null) {
            Iterator it9 = c9077dMo38954o6.m38852d().iterator();
            while (it9.hasNext()) {
                m39457a(((C9077d) it9.next()).f33985d, 1, arrayList7, null);
            }
        }
        C9077d c9077dMo38954o7 = c9079f.mo38954o(C9077d.b.CENTER);
        if (c9077dMo38954o7.m38852d() != null) {
            Iterator it10 = c9077dMo38954o7.m38852d().iterator();
            while (it10.hasNext()) {
                m39457a(((C9077d) it10.next()).f33985d, 1, arrayList7, null);
            }
        }
        if (arrayList6 != null) {
            Iterator it11 = arrayList6.iterator();
            while (it11.hasNext()) {
                m39457a((C9078e) it11.next(), 1, arrayList7, null);
            }
        }
        for (int i15 = 0; i15 < size; i15++) {
            C9078e c9078e3 = (C9078e) arrayListM39106l1.get(i15);
            if (c9078e3.m38957p0()) {
                C9193o c9193oM39458b = m39458b(arrayList7, c9078e3.f34016G0);
                C9193o c9193oM39458b2 = m39458b(arrayList7, c9078e3.f34018H0);
                if (c9193oM39458b != null && c9193oM39458b2 != null) {
                    c9193oM39458b.m39477g(0, c9193oM39458b2);
                    c9193oM39458b2.m39479i(2);
                    arrayList7.remove(c9193oM39458b);
                }
            }
        }
        if (arrayList7.size() <= 1) {
            return false;
        }
        if (c9079f.m38873A() == C9078e.b.WRAP_CONTENT) {
            c9193o = null;
            int i16 = 0;
            for (C9193o c9193o5 : arrayList7) {
                if (c9193o5.m39475d() != 1) {
                    c9193o5.m39478h(false);
                    int iM39476f = c9193o5.m39476f(c9079f.m38988E1(), 0);
                    if (iM39476f > i16) {
                        c9193o = c9193o5;
                        i16 = iM39476f;
                    }
                }
            }
            if (c9193o != null) {
                c9079f.m38892J0(C9078e.b.FIXED);
                c9079f.m38934e1(i16);
                c9193o.m39478h(true);
            } else {
                c9193o = null;
            }
        } else {
            c9193o = null;
        }
        if (c9079f.m38905Q() == C9078e.b.WRAP_CONTENT) {
            C9193o c9193o6 = null;
            int i17 = 0;
            for (C9193o c9193o7 : arrayList7) {
                if (c9193o7.m39475d() != 0) {
                    c9193o7.m39478h(false);
                    int iM39476f2 = c9193o7.m39476f(c9079f.m38988E1(), 1);
                    if (iM39476f2 > i17) {
                        c9193o6 = c9193o7;
                        i17 = iM39476f2;
                    }
                }
            }
            z10 = true;
            if (c9193o6 != null) {
                c9079f.m38926a1(C9078e.b.FIXED);
                c9079f.m38884F0(i17);
                c9193o6.m39478h(true);
                c9193o2 = c9193o6;
            }
            if (c9193o == null || c9193o2 != null) {
                return z10;
            }
            return false;
        }
        z10 = true;
        c9193o2 = null;
        if (c9193o == null) {
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m39460d(C9078e.b bVar, C9078e.b bVar2, C9078e.b bVar3, C9078e.b bVar4) {
        C9078e.b bVar5;
        C9078e.b bVar6;
        C9078e.b bVar7 = C9078e.b.FIXED;
        return (bVar3 == bVar7 || bVar3 == (bVar6 = C9078e.b.WRAP_CONTENT) || (bVar3 == C9078e.b.MATCH_PARENT && bVar != bVar6)) || (bVar4 == bVar7 || bVar4 == (bVar5 = C9078e.b.WRAP_CONTENT) || (bVar4 == C9078e.b.MATCH_PARENT && bVar2 != bVar5));
    }
}
