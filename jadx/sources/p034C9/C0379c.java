package p034C9;

import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import p082G9.InterfaceC0825d;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0839r;

/* JADX INFO: renamed from: C9.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0379c {

    /* JADX INFO: renamed from: a */
    public static final C0379c f1374a = new C0379c();

    private C0379c() {
    }

    /* JADX INFO: renamed from: c */
    private final boolean m1436c(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0837p interfaceC0837p) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if (interfaceC0839rM1580j.mo1913D(interfaceC0831j)) {
            return true;
        }
        if (interfaceC0839rM1580j.mo1963o0(interfaceC0831j)) {
            return false;
        }
        if (c0416u0.m1585o() && interfaceC0839rM1580j.mo1912C0(interfaceC0831j)) {
            return true;
        }
        return interfaceC0839rM1580j.mo1934P(interfaceC0839rM1580j.mo1781b(interfaceC0831j), interfaceC0837p);
    }

    /* JADX INFO: renamed from: e */
    private final boolean m1437e(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if (C0387g.f1391b) {
            if (!interfaceC0839rM1580j.mo1784e(interfaceC0831j) && !interfaceC0839rM1580j.mo1974x(interfaceC0839rM1580j.mo1781b(interfaceC0831j))) {
                c0416u0.m1582l(interfaceC0831j);
            }
            if (!interfaceC0839rM1580j.mo1784e(interfaceC0831j2)) {
                c0416u0.m1582l(interfaceC0831j2);
            }
        }
        if (interfaceC0839rM1580j.mo1963o0(interfaceC0831j2) || interfaceC0839rM1580j.mo1978z0(interfaceC0831j) || interfaceC0839rM1580j.mo1961n0(interfaceC0831j)) {
            return true;
        }
        if ((interfaceC0831j instanceof InterfaceC0825d) && interfaceC0839rM1580j.mo1907A((InterfaceC0825d) interfaceC0831j)) {
            return true;
        }
        C0379c c0379c = f1374a;
        if (c0379c.m1438a(c0416u0, interfaceC0831j, C0416u0.c.b.f1452a)) {
            return true;
        }
        if (interfaceC0839rM1580j.mo1978z0(interfaceC0831j2) || c0379c.m1438a(c0416u0, interfaceC0831j2, C0416u0.c.d.f1454a) || interfaceC0839rM1580j.mo1967r0(interfaceC0831j)) {
            return false;
        }
        return c0379c.m1439b(c0416u0, interfaceC0831j, interfaceC0839rM1580j.mo1781b(interfaceC0831j2));
    }

    /* JADX INFO: renamed from: a */
    public final boolean m1438a(C0416u0 c0416u0, InterfaceC0831j type, C0416u0.c supertypesPolicy) {
        Intrinsics.checkNotNullParameter(c0416u0, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(supertypesPolicy, "supertypesPolicy");
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if ((interfaceC0839rM1580j.mo1967r0(type) && !interfaceC0839rM1580j.mo1963o0(type)) || interfaceC0839rM1580j.mo1978z0(type)) {
            return true;
        }
        c0416u0.m1581k();
        ArrayDeque arrayDequeM1578h = c0416u0.m1578h();
        Intrinsics.m34619d(arrayDequeM1578h);
        Set setM1579i = c0416u0.m1579i();
        Intrinsics.m34619d(setM1579i);
        arrayDequeM1578h.push(type);
        while (!arrayDequeM1578h.isEmpty()) {
            InterfaceC0831j interfaceC0831j = (InterfaceC0831j) arrayDequeM1578h.pop();
            Intrinsics.m34619d(interfaceC0831j);
            if (setM1579i.add(interfaceC0831j)) {
                C0416u0.c cVar = interfaceC0839rM1580j.mo1963o0(interfaceC0831j) ? C0416u0.c.C9516c.f1453a : supertypesPolicy;
                if (Intrinsics.m34617b(cVar, C0416u0.c.C9516c.f1453a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0839r interfaceC0839rM1580j2 = c0416u0.m1580j();
                    Iterator it = interfaceC0839rM1580j2.mo1964p0(interfaceC0839rM1580j2.mo1781b(interfaceC0831j)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0831j interfaceC0831jMo1592a = cVar.mo1592a(c0416u0, (InterfaceC0830i) it.next());
                        if ((interfaceC0839rM1580j.mo1967r0(interfaceC0831jMo1592a) && !interfaceC0839rM1580j.mo1963o0(interfaceC0831jMo1592a)) || interfaceC0839rM1580j.mo1978z0(interfaceC0831jMo1592a)) {
                            c0416u0.m1575e();
                            return true;
                        }
                        arrayDequeM1578h.add(interfaceC0831jMo1592a);
                    }
                }
            }
        }
        c0416u0.m1575e();
        return false;
    }

    /* JADX INFO: renamed from: b */
    public final boolean m1439b(C0416u0 state, InterfaceC0831j start, InterfaceC0837p end) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        InterfaceC0839r interfaceC0839rM1580j = state.m1580j();
        if (f1374a.m1436c(state, start, end)) {
            return true;
        }
        state.m1581k();
        ArrayDeque arrayDequeM1578h = state.m1578h();
        Intrinsics.m34619d(arrayDequeM1578h);
        Set setM1579i = state.m1579i();
        Intrinsics.m34619d(setM1579i);
        arrayDequeM1578h.push(start);
        while (!arrayDequeM1578h.isEmpty()) {
            InterfaceC0831j interfaceC0831j = (InterfaceC0831j) arrayDequeM1578h.pop();
            Intrinsics.m34619d(interfaceC0831j);
            if (setM1579i.add(interfaceC0831j)) {
                C0416u0.c cVar = interfaceC0839rM1580j.mo1963o0(interfaceC0831j) ? C0416u0.c.C9516c.f1453a : C0416u0.c.b.f1452a;
                if (Intrinsics.m34617b(cVar, C0416u0.c.C9516c.f1453a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0839r interfaceC0839rM1580j2 = state.m1580j();
                    Iterator it = interfaceC0839rM1580j2.mo1964p0(interfaceC0839rM1580j2.mo1781b(interfaceC0831j)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0831j interfaceC0831jMo1592a = cVar.mo1592a(state, (InterfaceC0830i) it.next());
                        if (f1374a.m1436c(state, interfaceC0831jMo1592a, end)) {
                            state.m1575e();
                            return true;
                        }
                        arrayDequeM1578h.add(interfaceC0831jMo1592a);
                    }
                }
            }
        }
        state.m1575e();
        return false;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m1440d(C0416u0 state, InterfaceC0831j subType, InterfaceC0831j superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return m1437e(state, subType, superType);
    }
}
