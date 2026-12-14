package p034C9;

import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p082G9.C0822a;
import p082G9.EnumC0823b;
import p082G9.EnumC0843v;
import p082G9.InterfaceC0825d;
import p082G9.InterfaceC0828g;
import p082G9.InterfaceC0829h;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0833l;
import p082G9.InterfaceC0834m;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0838q;
import p082G9.InterfaceC0839r;
import p082G9.InterfaceC0841t;
import p154M9.C1568j;
import p462l8.C8206k;

/* JADX INFO: renamed from: C9.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0387g {

    /* JADX INFO: renamed from: a */
    public static final C0387g f1390a = new C0387g();

    /* JADX INFO: renamed from: b */
    public static boolean f1391b;

    /* JADX INFO: renamed from: C9.g$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f1392a;

        /* JADX INFO: renamed from: b */
        public static final /* synthetic */ int[] f1393b;

        static {
            int[] iArr = new int[EnumC0843v.values().length];
            try {
                iArr[EnumC0843v.INV.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC0843v.OUT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC0843v.IN.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f1392a = iArr;
            int[] iArr2 = new int[C0416u0.b.values().length];
            try {
                iArr2[C0416u0.b.CHECK_ONLY_LOWER.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[C0416u0.b.CHECK_SUBTYPE_AND_LOWER.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[C0416u0.b.SKIP_LOWER.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            f1393b = iArr2;
        }
    }

    private C0387g() {
    }

    /* JADX INFO: renamed from: A */
    private final List m1446A(C0416u0 c0416u0, List list) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if (list.size() >= 2) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                InterfaceC0833l interfaceC0833lMo1939U = interfaceC0839rM1580j.mo1939U((InterfaceC0831j) obj);
                int iMo1954j0 = interfaceC0839rM1580j.mo1954j0(interfaceC0833lMo1939U);
                int i10 = 0;
                while (true) {
                    if (i10 >= iMo1954j0) {
                        arrayList.add(obj);
                        break;
                    }
                    InterfaceC0830i interfaceC0830iMo1928K0 = interfaceC0839rM1580j.mo1928K0(interfaceC0839rM1580j.mo1971u(interfaceC0833lMo1939U, i10));
                    if ((interfaceC0830iMo1928K0 != null ? interfaceC0839rM1580j.mo1966r(interfaceC0830iMo1928K0) : null) != null) {
                        break;
                    }
                    i10++;
                }
            }
            if (!arrayList.isEmpty()) {
                return arrayList;
            }
        }
        return list;
    }

    /* JADX INFO: renamed from: c */
    private final Boolean m1449c(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if (!interfaceC0839rM1580j.mo1962o(interfaceC0831j) && !interfaceC0839rM1580j.mo1962o(interfaceC0831j2)) {
            return null;
        }
        if (m1452f(interfaceC0839rM1580j, interfaceC0831j) && m1452f(interfaceC0839rM1580j, interfaceC0831j2)) {
            return Boolean.TRUE;
        }
        if (interfaceC0839rM1580j.mo1962o(interfaceC0831j)) {
            if (m1453g(interfaceC0839rM1580j, c0416u0, interfaceC0831j, interfaceC0831j2, false)) {
                return Boolean.TRUE;
            }
        } else if (interfaceC0839rM1580j.mo1962o(interfaceC0831j2) && (m1451e(interfaceC0839rM1580j, interfaceC0831j) || m1453g(interfaceC0839rM1580j, c0416u0, interfaceC0831j2, interfaceC0831j, true))) {
            return Boolean.TRUE;
        }
        return null;
    }

    /* JADX INFO: renamed from: d */
    private static final boolean m1450d(InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j) {
        InterfaceC0830i interfaceC0830iMo1928K0;
        InterfaceC0831j interfaceC0831jMo1953j;
        return (interfaceC0831j instanceof InterfaceC0825d) && (interfaceC0830iMo1928K0 = interfaceC0839r.mo1928K0(interfaceC0839r.mo1944Z(interfaceC0839r.mo1958l0((InterfaceC0825d) interfaceC0831j)))) != null && (interfaceC0831jMo1953j = interfaceC0839r.mo1953j(interfaceC0830iMo1928K0)) != null && interfaceC0839r.mo1962o(interfaceC0831jMo1953j);
    }

    /* JADX INFO: renamed from: e */
    private static final boolean m1451e(InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j) {
        InterfaceC0837p interfaceC0837pMo1781b = interfaceC0839r.mo1781b(interfaceC0831j);
        if (!(interfaceC0837pMo1781b instanceof InterfaceC0829h)) {
            return false;
        }
        Collection collectionMo1964p0 = interfaceC0839r.mo1964p0(interfaceC0837pMo1781b);
        if (collectionMo1964p0 != null && collectionMo1964p0.isEmpty()) {
            return false;
        }
        Iterator it = collectionMo1964p0.iterator();
        while (it.hasNext()) {
            InterfaceC0831j interfaceC0831jMo1785f = interfaceC0839r.mo1785f((InterfaceC0830i) it.next());
            if (interfaceC0831jMo1785f != null && interfaceC0839r.mo1962o(interfaceC0831jMo1785f)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: f */
    private static final boolean m1452f(InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j) {
        return interfaceC0839r.mo1962o(interfaceC0831j) || m1450d(interfaceC0839r, interfaceC0831j);
    }

    /* JADX INFO: renamed from: g */
    private static final boolean m1453g(InterfaceC0839r interfaceC0839r, C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2, boolean z10) {
        C0416u0 c0416u1;
        InterfaceC0831j interfaceC0831j3;
        Collection<InterfaceC0830i> collectionMo1924I0 = interfaceC0839r.mo1924I0(interfaceC0831j);
        if (collectionMo1924I0 != null && collectionMo1924I0.isEmpty()) {
            return false;
        }
        for (InterfaceC0830i interfaceC0830i : collectionMo1924I0) {
            if (Intrinsics.m34617b(interfaceC0839r.mo1972u0(interfaceC0830i), interfaceC0839r.mo1781b(interfaceC0831j2))) {
                return true;
            }
            if (z10) {
                c0416u1 = c0416u0;
                interfaceC0831j3 = interfaceC0831j2;
                if (m1462v(f1390a, c0416u1, interfaceC0831j3, interfaceC0830i, false, 8, null)) {
                    return true;
                }
            } else {
                c0416u1 = c0416u0;
                interfaceC0831j3 = interfaceC0831j2;
            }
            c0416u0 = c0416u1;
            interfaceC0831j2 = interfaceC0831j3;
        }
        return false;
    }

    /* JADX WARN: Code duplicated, block: B:80:0x011d  */
    /* JADX WARN: Code duplicated, block: B:82:0x0129  */
    /* JADX INFO: renamed from: h */
    private final Boolean m1454h(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        C0416u0 c0416u1;
        InterfaceC0831j interfaceC0831j3;
        InterfaceC0838q interfaceC0838qM1458o;
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        boolean z10 = false;
        if (interfaceC0839rM1580j.mo1910B0(interfaceC0831j) || interfaceC0839rM1580j.mo1910B0(interfaceC0831j2)) {
            if (c0416u0.m1584n()) {
                return Boolean.TRUE;
            }
            return (!interfaceC0839rM1580j.mo1963o0(interfaceC0831j) || interfaceC0839rM1580j.mo1963o0(interfaceC0831j2)) ? Boolean.valueOf(C0381d.f1375a.m1443b(interfaceC0839rM1580j, interfaceC0839rM1580j.mo1782c(interfaceC0831j, false), interfaceC0839rM1580j.mo1782c(interfaceC0831j2, false))) : Boolean.FALSE;
        }
        if (interfaceC0839rM1580j.mo1943Y(interfaceC0831j) && interfaceC0839rM1580j.mo1943Y(interfaceC0831j2)) {
            return Boolean.valueOf(f1390a.m1461r(interfaceC0839rM1580j, interfaceC0831j, interfaceC0831j2) || c0416u0.m1585o());
        }
        if (interfaceC0839rM1580j.mo1912C0(interfaceC0831j) || interfaceC0839rM1580j.mo1912C0(interfaceC0831j2)) {
            return Boolean.valueOf(c0416u0.m1585o());
        }
        InterfaceC0825d interfaceC0825dMo1917F = interfaceC0839rM1580j.mo1917F(interfaceC0831j2);
        InterfaceC0830i interfaceC0830iMo1933O = interfaceC0825dMo1917F != null ? interfaceC0839rM1580j.mo1933O(interfaceC0825dMo1917F) : null;
        if (interfaceC0825dMo1917F == null || interfaceC0830iMo1933O == null) {
            c0416u1 = c0416u0;
            interfaceC0831j3 = interfaceC0831j;
        } else {
            if (interfaceC0839rM1580j.mo1963o0(interfaceC0831j2)) {
                interfaceC0830iMo1933O = interfaceC0839rM1580j.mo1937S(interfaceC0830iMo1933O, true);
            } else if (interfaceC0839rM1580j.mo1978z0(interfaceC0831j2)) {
                interfaceC0830iMo1933O = interfaceC0839rM1580j.mo1920G0(interfaceC0830iMo1933O);
            }
            InterfaceC0830i interfaceC0830i = interfaceC0830iMo1933O;
            int i10 = a.f1393b[c0416u0.m1577g(interfaceC0831j, interfaceC0825dMo1917F).ordinal()];
            if (i10 == 1) {
                return Boolean.valueOf(m1462v(f1390a, c0416u0, interfaceC0831j, interfaceC0830i, false, 8, null));
            }
            if (i10 != 2) {
                if (i10 != 3) {
                    throw new C8206k();
                }
                c0416u1 = c0416u0;
                interfaceC0831j3 = interfaceC0831j;
            } else {
                c0416u1 = c0416u0;
                interfaceC0831j3 = interfaceC0831j;
                if (m1462v(f1390a, c0416u1, interfaceC0831j3, interfaceC0830i, false, 8, null)) {
                    return Boolean.TRUE;
                }
            }
        }
        InterfaceC0837p interfaceC0837pMo1781b = interfaceC0839rM1580j.mo1781b(interfaceC0831j2);
        if (interfaceC0839rM1580j.mo1974x(interfaceC0837pMo1781b)) {
            interfaceC0839rM1580j.mo1963o0(interfaceC0831j2);
            Collection collectionMo1964p0 = interfaceC0839rM1580j.mo1964p0(interfaceC0837pMo1781b);
            if (collectionMo1964p0 == null || !collectionMo1964p0.isEmpty()) {
                Iterator it = collectionMo1964p0.iterator();
                while (it.hasNext()) {
                    C0416u0 c0416u2 = c0416u1;
                    InterfaceC0831j interfaceC0831j4 = interfaceC0831j3;
                    boolean zM1462v = m1462v(f1390a, c0416u2, interfaceC0831j4, (InterfaceC0830i) it.next(), false, 8, null);
                    interfaceC0831j3 = interfaceC0831j4;
                    c0416u1 = c0416u2;
                    if (!zM1462v) {
                    }
                }
                z10 = true;
            } else {
                z10 = true;
            }
            return Boolean.valueOf(z10);
        }
        InterfaceC0837p interfaceC0837pMo1781b2 = interfaceC0839rM1580j.mo1781b(interfaceC0831j3);
        if (interfaceC0831j3 instanceof InterfaceC0825d) {
            interfaceC0838qM1458o = f1390a.m1458o(c0416u1.m1580j(), interfaceC0831j2, interfaceC0831j3);
            if (interfaceC0838qM1458o != null && interfaceC0839rM1580j.mo1911C(interfaceC0838qM1458o, interfaceC0839rM1580j.mo1781b(interfaceC0831j2))) {
                return Boolean.TRUE;
            }
        } else if (interfaceC0839rM1580j.mo1974x(interfaceC0837pMo1781b2)) {
            Collection collectionMo1964p1 = interfaceC0839rM1580j.mo1964p0(interfaceC0837pMo1781b2);
            if (collectionMo1964p1 == null || !collectionMo1964p1.isEmpty()) {
                Iterator it2 = collectionMo1964p1.iterator();
                while (it2.hasNext()) {
                    if (!(((InterfaceC0830i) it2.next()) instanceof InterfaceC0825d)) {
                    }
                }
                interfaceC0838qM1458o = f1390a.m1458o(c0416u1.m1580j(), interfaceC0831j2, interfaceC0831j3);
                if (interfaceC0838qM1458o != null) {
                    return Boolean.TRUE;
                }
            } else {
                interfaceC0838qM1458o = f1390a.m1458o(c0416u1.m1580j(), interfaceC0831j2, interfaceC0831j3);
                if (interfaceC0838qM1458o != null) {
                    return Boolean.TRUE;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private final List m1455i(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0837p interfaceC0837p) {
        C0416u0.c cVarMo1914D0;
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        List listMo1941W = interfaceC0839rM1580j.mo1941W(interfaceC0831j, interfaceC0837p);
        if (listMo1941W != null) {
            return listMo1941W;
        }
        if (!interfaceC0839rM1580j.mo1960n(interfaceC0837p) && interfaceC0839rM1580j.mo1967r0(interfaceC0831j)) {
            return CollectionsKt.m34527m();
        }
        if (interfaceC0839rM1580j.mo1929L(interfaceC0837p)) {
            if (!interfaceC0839rM1580j.mo1934P(interfaceC0839rM1580j.mo1781b(interfaceC0831j), interfaceC0837p)) {
                return CollectionsKt.m34527m();
            }
            InterfaceC0831j interfaceC0831jMo1936R = interfaceC0839rM1580j.mo1936R(interfaceC0831j, EnumC0823b.FOR_SUBTYPING);
            if (interfaceC0831jMo1936R != null) {
                interfaceC0831j = interfaceC0831jMo1936R;
            }
            return CollectionsKt.m34519e(interfaceC0831j);
        }
        C1568j c1568j = new C1568j();
        c0416u0.m1581k();
        ArrayDeque arrayDequeM1578h = c0416u0.m1578h();
        Intrinsics.m34619d(arrayDequeM1578h);
        Set setM1579i = c0416u0.m1579i();
        Intrinsics.m34619d(setM1579i);
        arrayDequeM1578h.push(interfaceC0831j);
        while (!arrayDequeM1578h.isEmpty()) {
            InterfaceC0831j interfaceC0831j2 = (InterfaceC0831j) arrayDequeM1578h.pop();
            Intrinsics.m34619d(interfaceC0831j2);
            if (setM1579i.add(interfaceC0831j2)) {
                InterfaceC0831j interfaceC0831jMo1936R2 = interfaceC0839rM1580j.mo1936R(interfaceC0831j2, EnumC0823b.FOR_SUBTYPING);
                if (interfaceC0831jMo1936R2 == null) {
                    interfaceC0831jMo1936R2 = interfaceC0831j2;
                }
                if (interfaceC0839rM1580j.mo1934P(interfaceC0839rM1580j.mo1781b(interfaceC0831jMo1936R2), interfaceC0837p)) {
                    c1568j.add(interfaceC0831jMo1936R2);
                    cVarMo1914D0 = C0416u0.c.C9516c.f1453a;
                } else {
                    cVarMo1914D0 = interfaceC0839rM1580j.mo1916E0(interfaceC0831jMo1936R2) == 0 ? C0416u0.c.b.f1452a : c0416u0.m1580j().mo1914D0(interfaceC0831jMo1936R2);
                }
                if (Intrinsics.m34617b(cVarMo1914D0, C0416u0.c.C9516c.f1453a)) {
                    cVarMo1914D0 = null;
                }
                if (cVarMo1914D0 != null) {
                    InterfaceC0839r interfaceC0839rM1580j2 = c0416u0.m1580j();
                    Iterator it = interfaceC0839rM1580j2.mo1964p0(interfaceC0839rM1580j2.mo1781b(interfaceC0831j2)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM1578h.add(cVarMo1914D0.mo1592a(c0416u0, (InterfaceC0830i) it.next()));
                    }
                }
            }
        }
        c0416u0.m1575e();
        return c1568j;
    }

    /* JADX INFO: renamed from: j */
    private final List m1456j(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0837p interfaceC0837p) {
        return m1446A(c0416u0, m1455i(c0416u0, interfaceC0831j, interfaceC0837p));
    }

    /* JADX INFO: renamed from: k */
    private final boolean m1457k(C0416u0 c0416u0, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2, boolean z10) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        InterfaceC0830i interfaceC0830iM1586p = c0416u0.m1586p(c0416u0.m1587q(interfaceC0830i));
        InterfaceC0830i interfaceC0830iM1586p2 = c0416u0.m1586p(c0416u0.m1587q(interfaceC0830i2));
        if (c0416u0.m1583m() && interfaceC0839rM1580j.mo1975x0(interfaceC0830iM1586p) && interfaceC0839rM1580j.mo1925J(interfaceC0830iM1586p2)) {
            C0387g c0387g = f1390a;
            InterfaceC0828g interfaceC0828gMo1966r = interfaceC0839rM1580j.mo1966r(interfaceC0830iM1586p);
            Intrinsics.m34619d(interfaceC0828gMo1966r);
            InterfaceC0831j interfaceC0831jMo1786g = interfaceC0839rM1580j.mo1786g(interfaceC0828gMo1966r);
            InterfaceC0831j interfaceC0831jMo1785f = interfaceC0839rM1580j.mo1785f(interfaceC0830iM1586p2);
            Intrinsics.m34619d(interfaceC0831jMo1785f);
            return c0387g.m1457k(c0416u0, interfaceC0831jMo1786g, interfaceC0839rM1580j.mo1909B(interfaceC0831jMo1785f), z10);
        }
        C0387g c0387g2 = f1390a;
        Boolean boolM1454h = c0387g2.m1454h(c0416u0, interfaceC0839rM1580j.mo1921H(interfaceC0830iM1586p), interfaceC0839rM1580j.mo1953j(interfaceC0830iM1586p2));
        if (boolM1454h == null) {
            Boolean boolM1574c = c0416u0.m1574c(interfaceC0830iM1586p, interfaceC0830iM1586p2, z10);
            return boolM1574c != null ? boolM1574c.booleanValue() : c0387g2.m1463w(c0416u0, interfaceC0839rM1580j.mo1921H(interfaceC0830iM1586p), interfaceC0839rM1580j.mo1953j(interfaceC0830iM1586p2));
        }
        boolean zBooleanValue = boolM1454h.booleanValue();
        c0416u0.m1574c(interfaceC0830iM1586p, interfaceC0830iM1586p2, z10);
        return zBooleanValue;
    }

    /* JADX INFO: renamed from: o */
    private final InterfaceC0838q m1458o(InterfaceC0839r interfaceC0839r, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2) {
        InterfaceC0830i interfaceC0830iMo1928K0;
        int iMo1916E0 = interfaceC0839r.mo1916E0(interfaceC0830i);
        int i10 = 0;
        while (true) {
            if (i10 >= iMo1916E0) {
                return null;
            }
            InterfaceC0834m interfaceC0834mMo1931M = interfaceC0839r.mo1931M(interfaceC0830i, i10);
            InterfaceC0834m interfaceC0834m = interfaceC0839r.mo1783d(interfaceC0834mMo1931M) ? null : interfaceC0834mMo1931M;
            if (interfaceC0834m != null && (interfaceC0830iMo1928K0 = interfaceC0839r.mo1928K0(interfaceC0834m)) != null) {
                boolean z10 = interfaceC0839r.mo1940V(interfaceC0839r.mo1921H(interfaceC0830iMo1928K0)) && interfaceC0839r.mo1940V(interfaceC0839r.mo1921H(interfaceC0830i2));
                if (Intrinsics.m34617b(interfaceC0830iMo1928K0, interfaceC0830i2) || (z10 && Intrinsics.m34617b(interfaceC0839r.mo1972u0(interfaceC0830iMo1928K0), interfaceC0839r.mo1972u0(interfaceC0830i2)))) {
                    return interfaceC0839r.mo1927K(interfaceC0839r.mo1972u0(interfaceC0830i), i10);
                }
                InterfaceC0838q interfaceC0838qM1458o = m1458o(interfaceC0839r, interfaceC0830iMo1928K0, interfaceC0830i2);
                if (interfaceC0838qM1458o != null) {
                    return interfaceC0838qM1458o;
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: p */
    private final boolean m1459p(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j) {
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        InterfaceC0837p interfaceC0837pMo1781b = interfaceC0839rM1580j.mo1781b(interfaceC0831j);
        if (interfaceC0839rM1580j.mo1960n(interfaceC0837pMo1781b)) {
            return interfaceC0839rM1580j.mo1956k0(interfaceC0837pMo1781b);
        }
        if (interfaceC0839rM1580j.mo1956k0(interfaceC0839rM1580j.mo1781b(interfaceC0831j))) {
            return true;
        }
        c0416u0.m1581k();
        ArrayDeque arrayDequeM1578h = c0416u0.m1578h();
        Intrinsics.m34619d(arrayDequeM1578h);
        Set setM1579i = c0416u0.m1579i();
        Intrinsics.m34619d(setM1579i);
        arrayDequeM1578h.push(interfaceC0831j);
        while (!arrayDequeM1578h.isEmpty()) {
            InterfaceC0831j interfaceC0831j2 = (InterfaceC0831j) arrayDequeM1578h.pop();
            Intrinsics.m34619d(interfaceC0831j2);
            if (setM1579i.add(interfaceC0831j2)) {
                C0416u0.c cVar = interfaceC0839rM1580j.mo1967r0(interfaceC0831j2) ? C0416u0.c.C9516c.f1453a : C0416u0.c.b.f1452a;
                if (Intrinsics.m34617b(cVar, C0416u0.c.C9516c.f1453a)) {
                    cVar = null;
                }
                if (cVar == null) {
                    continue;
                } else {
                    InterfaceC0839r interfaceC0839rM1580j2 = c0416u0.m1580j();
                    Iterator it = interfaceC0839rM1580j2.mo1964p0(interfaceC0839rM1580j2.mo1781b(interfaceC0831j2)).iterator();
                    while (it.hasNext()) {
                        InterfaceC0831j interfaceC0831jMo1592a = cVar.mo1592a(c0416u0, (InterfaceC0830i) it.next());
                        if (interfaceC0839rM1580j.mo1956k0(interfaceC0839rM1580j.mo1781b(interfaceC0831jMo1592a))) {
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

    /* JADX INFO: renamed from: q */
    private final boolean m1460q(InterfaceC0839r interfaceC0839r, InterfaceC0830i interfaceC0830i) {
        return (!interfaceC0839r.mo1965q0(interfaceC0839r.mo1972u0(interfaceC0830i)) || interfaceC0839r.mo1948f0(interfaceC0830i) || interfaceC0839r.mo1925J(interfaceC0830i) || interfaceC0839r.mo1961n0(interfaceC0830i) || interfaceC0839r.mo1969s0(interfaceC0830i)) ? false : true;
    }

    /* JADX INFO: renamed from: r */
    private final boolean m1461r(InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        if (interfaceC0839r.mo1781b(interfaceC0831j) != interfaceC0839r.mo1781b(interfaceC0831j2)) {
            return false;
        }
        if (interfaceC0839r.mo1978z0(interfaceC0831j) || !interfaceC0839r.mo1978z0(interfaceC0831j2)) {
            return !interfaceC0839r.mo1963o0(interfaceC0831j) || interfaceC0839r.mo1963o0(interfaceC0831j2);
        }
        return false;
    }

    /* JADX INFO: renamed from: v */
    public static /* synthetic */ boolean m1462v(C0387g c0387g, C0416u0 c0416u0, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2, boolean z10, int i10, Object obj) {
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return c0387g.m1472u(c0416u0, interfaceC0830i, interfaceC0830i2, z10);
    }

    /* JADX WARN: Code duplicated, block: B:105:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:0x00af  */
    /* JADX WARN: Code duplicated, block: B:47:0x00c2  */
    /* JADX WARN: Code duplicated, block: B:50:0x00d3  */
    /* JADX INFO: renamed from: w */
    private final boolean m1463w(C0416u0 c0416u0, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        Collection<InterfaceC0831j> arrayList;
        InterfaceC0831j interfaceC0831jMo1785f;
        boolean z10;
        InterfaceC0830i interfaceC0830iMo1928K0;
        InterfaceC0839r interfaceC0839rM1580j = c0416u0.m1580j();
        if (f1391b) {
            if (!interfaceC0839rM1580j.mo1784e(interfaceC0831j) && !interfaceC0839rM1580j.mo1974x(interfaceC0839rM1580j.mo1781b(interfaceC0831j))) {
                c0416u0.m1582l(interfaceC0831j);
            }
            if (!interfaceC0839rM1580j.mo1784e(interfaceC0831j2)) {
                c0416u0.m1582l(interfaceC0831j2);
            }
        }
        boolean z11 = false;
        if (!C0379c.f1374a.m1440d(c0416u0, interfaceC0831j, interfaceC0831j2)) {
            return false;
        }
        C0387g c0387g = f1390a;
        Boolean boolM1449c = c0387g.m1449c(c0416u0, interfaceC0831j, interfaceC0831j2);
        if (boolM1449c != null) {
            boolean zBooleanValue = boolM1449c.booleanValue();
            C0416u0.m1573d(c0416u0, interfaceC0831j, interfaceC0831j2, false, 4, null);
            return zBooleanValue;
        }
        InterfaceC0837p interfaceC0837pMo1781b = interfaceC0839rM1580j.mo1781b(interfaceC0831j2);
        boolean z12 = true;
        if ((interfaceC0839rM1580j.mo1934P(interfaceC0839rM1580j.mo1781b(interfaceC0831j), interfaceC0837pMo1781b) && interfaceC0839rM1580j.mo1942X(interfaceC0837pMo1781b) == 0) || interfaceC0839rM1580j.mo1977z(interfaceC0839rM1580j.mo1781b(interfaceC0831j2))) {
            return true;
        }
        List<InterfaceC0831j> listM1469n = c0387g.m1469n(c0416u0, interfaceC0831j, interfaceC0837pMo1781b);
        int i10 = 10;
        if (listM1469n.size() > 1) {
            InterfaceC0839r interfaceC0839rM1580j2 = c0416u0.m1580j();
            InterfaceC0841t interfaceC0841t = interfaceC0839rM1580j2 instanceof InterfaceC0841t ? (InterfaceC0841t) interfaceC0839rM1580j2 : null;
            if (interfaceC0841t == null || !interfaceC0841t.mo1950h0()) {
                arrayList = new ArrayList(CollectionsKt.m34538x(listM1469n, 10));
                for (InterfaceC0831j interfaceC0831j3 : listM1469n) {
                    interfaceC0831jMo1785f = interfaceC0839rM1580j.mo1785f(c0416u0.m1586p(interfaceC0831j3));
                    if (interfaceC0831jMo1785f == null) {
                        interfaceC0831j3 = interfaceC0831jMo1785f;
                    }
                    arrayList.add(interfaceC0831j3);
                }
            } else {
                arrayList = new LinkedHashSet();
                for (InterfaceC0831j interfaceC0831j4 : listM1469n) {
                    InterfaceC0831j interfaceC0831jMo1785f2 = interfaceC0839rM1580j.mo1785f(c0416u0.m1586p(interfaceC0831j4));
                    if (interfaceC0831jMo1785f2 != null) {
                        interfaceC0831j4 = interfaceC0831jMo1785f2;
                    }
                    arrayList.add(interfaceC0831j4);
                }
            }
        } else {
            arrayList = new ArrayList(CollectionsKt.m34538x(listM1469n, 10));
            while (r4.hasNext()) {
                interfaceC0831jMo1785f = interfaceC0839rM1580j.mo1785f(c0416u0.m1586p(interfaceC0831j3));
                if (interfaceC0831jMo1785f == null) {
                    interfaceC0831j3 = interfaceC0831jMo1785f;
                }
                arrayList.add(interfaceC0831j3);
            }
        }
        int size = arrayList.size();
        if (size == 0) {
            return f1390a.m1459p(c0416u0, interfaceC0831j);
        }
        if (size == 1) {
            return f1390a.m1470s(c0416u0, interfaceC0839rM1580j.mo1939U((InterfaceC0831j) CollectionsKt.m34287i0(arrayList)), interfaceC0831j2);
        }
        C0822a c0822a = new C0822a(interfaceC0839rM1580j.mo1942X(interfaceC0837pMo1781b));
        int iMo1942X = interfaceC0839rM1580j.mo1942X(interfaceC0837pMo1781b);
        int i11 = 0;
        boolean z13 = false;
        while (i11 < iMo1942X) {
            z13 = (z13 || interfaceC0839rM1580j.mo1973w0(interfaceC0839rM1580j.mo1927K(interfaceC0837pMo1781b, i11)) != EnumC0843v.OUT) ? z12 : z11;
            if (z13) {
                z10 = z12;
            } else {
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, i10));
                for (InterfaceC0831j interfaceC0831j5 : arrayList) {
                    boolean z14 = z12;
                    InterfaceC0834m interfaceC0834mMo1945b0 = interfaceC0839rM1580j.mo1945b0(interfaceC0831j5, i11);
                    if (interfaceC0834mMo1945b0 != null) {
                        if (interfaceC0839rM1580j.mo1926J0(interfaceC0834mMo1945b0) != EnumC0843v.INV) {
                            interfaceC0834mMo1945b0 = null;
                        }
                        if (interfaceC0834mMo1945b0 != null && (interfaceC0830iMo1928K0 = interfaceC0839rM1580j.mo1928K0(interfaceC0834mMo1945b0)) != null) {
                            arrayList2.add(interfaceC0830iMo1928K0);
                            z12 = z14;
                        }
                    }
                    throw new IllegalStateException(("Incorrect type: " + interfaceC0831j5 + ", subType: " + interfaceC0831j + ", superType: " + interfaceC0831j2).toString());
                }
                z10 = z12;
                c0822a.add(interfaceC0839rM1580j.mo1957l(interfaceC0839rM1580j.mo1946c0(arrayList2)));
            }
            i11++;
            z12 = z10;
            z11 = false;
            i10 = 10;
        }
        return (z13 || !f1390a.m1470s(c0416u0, c0822a, interfaceC0831j2)) ? c0416u0.m1588r(new C0383e(arrayList, c0416u0, interfaceC0839rM1580j, interfaceC0831j2)) : z12;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Unit m1464x(Collection collection, C0416u0 c0416u0, InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j, C0416u0.a runForkingPoint) {
        Intrinsics.checkNotNullParameter(runForkingPoint, "$this$runForkingPoint");
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            runForkingPoint.mo1589a(new C0385f(c0416u0, interfaceC0839r, (InterfaceC0831j) it.next(), interfaceC0831j));
        }
        return Unit.f30640a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final boolean m1465y(C0416u0 c0416u0, InterfaceC0839r interfaceC0839r, InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        return f1390a.m1470s(c0416u0, interfaceC0839r.mo1939U(interfaceC0831j), interfaceC0831j2);
    }

    /* JADX INFO: renamed from: z */
    private final boolean m1466z(InterfaceC0839r interfaceC0839r, InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2, InterfaceC0837p interfaceC0837p) {
        InterfaceC0831j interfaceC0831jMo1785f = interfaceC0839r.mo1785f(interfaceC0830i);
        if (interfaceC0831jMo1785f instanceof InterfaceC0825d) {
            InterfaceC0825d interfaceC0825d = (InterfaceC0825d) interfaceC0831jMo1785f;
            if (interfaceC0839r.mo1952i0(interfaceC0825d) || !interfaceC0839r.mo1783d(interfaceC0839r.mo1944Z(interfaceC0839r.mo1958l0(interfaceC0825d))) || interfaceC0839r.mo1923I(interfaceC0825d) != EnumC0823b.FOR_SUBTYPING) {
                return false;
            }
            interfaceC0839r.mo1972u0(interfaceC0830i2);
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final EnumC0843v m1467l(EnumC0843v declared, EnumC0843v useSite) {
        Intrinsics.checkNotNullParameter(declared, "declared");
        Intrinsics.checkNotNullParameter(useSite, "useSite");
        EnumC0843v enumC0843v = EnumC0843v.INV;
        if (declared == enumC0843v) {
            return useSite;
        }
        if (useSite == enumC0843v || declared == useSite) {
            return declared;
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    public final boolean m1468m(C0416u0 state, InterfaceC0830i a10, InterfaceC0830i b10) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(a10, "a");
        Intrinsics.checkNotNullParameter(b10, "b");
        InterfaceC0839r interfaceC0839rM1580j = state.m1580j();
        if (a10 == b10) {
            return true;
        }
        C0387g c0387g = f1390a;
        if (c0387g.m1460q(interfaceC0839rM1580j, a10) && c0387g.m1460q(interfaceC0839rM1580j, b10)) {
            InterfaceC0830i interfaceC0830iM1586p = state.m1586p(state.m1587q(a10));
            InterfaceC0830i interfaceC0830iM1586p2 = state.m1586p(state.m1587q(b10));
            InterfaceC0831j interfaceC0831jMo1921H = interfaceC0839rM1580j.mo1921H(interfaceC0830iM1586p);
            if (!interfaceC0839rM1580j.mo1934P(interfaceC0839rM1580j.mo1972u0(interfaceC0830iM1586p), interfaceC0839rM1580j.mo1972u0(interfaceC0830iM1586p2))) {
                return false;
            }
            if (interfaceC0839rM1580j.mo1916E0(interfaceC0831jMo1921H) == 0) {
                return interfaceC0839rM1580j.mo1915E(interfaceC0830iM1586p) || interfaceC0839rM1580j.mo1915E(interfaceC0830iM1586p2) || interfaceC0839rM1580j.mo1963o0(interfaceC0831jMo1921H) == interfaceC0839rM1580j.mo1963o0(interfaceC0839rM1580j.mo1921H(interfaceC0830iM1586p2));
            }
        }
        return m1462v(c0387g, state, a10, b10, false, 8, null) && m1462v(c0387g, state, b10, a10, false, 8, null);
    }

    /* JADX INFO: renamed from: n */
    public final List m1469n(C0416u0 state, InterfaceC0831j subType, InterfaceC0837p superConstructor) {
        C0416u0.c cVar;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superConstructor, "superConstructor");
        InterfaceC0839r interfaceC0839rM1580j = state.m1580j();
        if (interfaceC0839rM1580j.mo1967r0(subType)) {
            return f1390a.m1456j(state, subType, superConstructor);
        }
        if (!interfaceC0839rM1580j.mo1960n(superConstructor) && !interfaceC0839rM1580j.mo1919G(superConstructor)) {
            return f1390a.m1455i(state, subType, superConstructor);
        }
        C1568j<InterfaceC0831j> c1568j = new C1568j();
        state.m1581k();
        ArrayDeque arrayDequeM1578h = state.m1578h();
        Intrinsics.m34619d(arrayDequeM1578h);
        Set setM1579i = state.m1579i();
        Intrinsics.m34619d(setM1579i);
        arrayDequeM1578h.push(subType);
        while (!arrayDequeM1578h.isEmpty()) {
            InterfaceC0831j interfaceC0831j = (InterfaceC0831j) arrayDequeM1578h.pop();
            Intrinsics.m34619d(interfaceC0831j);
            if (setM1579i.add(interfaceC0831j)) {
                if (interfaceC0839rM1580j.mo1967r0(interfaceC0831j)) {
                    c1568j.add(interfaceC0831j);
                    cVar = C0416u0.c.C9516c.f1453a;
                } else {
                    cVar = C0416u0.c.b.f1452a;
                }
                if (Intrinsics.m34617b(cVar, C0416u0.c.C9516c.f1453a)) {
                    cVar = null;
                }
                if (cVar != null) {
                    InterfaceC0839r interfaceC0839rM1580j2 = state.m1580j();
                    Iterator it = interfaceC0839rM1580j2.mo1964p0(interfaceC0839rM1580j2.mo1781b(interfaceC0831j)).iterator();
                    while (it.hasNext()) {
                        arrayDequeM1578h.add(cVar.mo1592a(state, (InterfaceC0830i) it.next()));
                    }
                }
            }
        }
        state.m1575e();
        ArrayList arrayList = new ArrayList();
        for (InterfaceC0831j interfaceC0831j2 : c1568j) {
            C0387g c0387g = f1390a;
            Intrinsics.m34619d(interfaceC0831j2);
            CollectionsKt.m34543C(arrayList, c0387g.m1456j(state, interfaceC0831j2, superConstructor));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s */
    public final boolean m1470s(C0416u0 c0416u0, InterfaceC0833l capturedSubArguments, InterfaceC0831j superType) {
        boolean zM1468m;
        C0416u0 c0416u1 = c0416u0;
        Intrinsics.checkNotNullParameter(c0416u1, "<this>");
        Intrinsics.checkNotNullParameter(capturedSubArguments, "capturedSubArguments");
        Intrinsics.checkNotNullParameter(superType, "superType");
        InterfaceC0839r interfaceC0839rM1580j = c0416u1.m1580j();
        InterfaceC0837p interfaceC0837pMo1781b = interfaceC0839rM1580j.mo1781b(superType);
        int iMo1954j0 = interfaceC0839rM1580j.mo1954j0(capturedSubArguments);
        int iMo1942X = interfaceC0839rM1580j.mo1942X(interfaceC0837pMo1781b);
        if (iMo1954j0 != iMo1942X || iMo1954j0 != interfaceC0839rM1580j.mo1916E0(superType)) {
            return false;
        }
        for (int i10 = 0; i10 < iMo1942X; i10++) {
            InterfaceC0834m interfaceC0834mMo1931M = interfaceC0839rM1580j.mo1931M(superType, i10);
            InterfaceC0830i interfaceC0830iMo1928K0 = interfaceC0839rM1580j.mo1928K0(interfaceC0834mMo1931M);
            if (interfaceC0830iMo1928K0 != null) {
                InterfaceC0834m interfaceC0834mMo1971u = interfaceC0839rM1580j.mo1971u(capturedSubArguments, i10);
                interfaceC0839rM1580j.mo1926J0(interfaceC0834mMo1971u);
                EnumC0843v enumC0843v = EnumC0843v.INV;
                InterfaceC0830i interfaceC0830iMo1928K1 = interfaceC0839rM1580j.mo1928K0(interfaceC0834mMo1971u);
                Intrinsics.m34619d(interfaceC0830iMo1928K1);
                C0387g c0387g = f1390a;
                EnumC0843v enumC0843vM1467l = c0387g.m1467l(interfaceC0839rM1580j.mo1973w0(interfaceC0839rM1580j.mo1927K(interfaceC0837pMo1781b, i10)), interfaceC0839rM1580j.mo1926J0(interfaceC0834mMo1931M));
                if (enumC0843vM1467l == null) {
                    return c0416u1.m1584n();
                }
                if (enumC0843vM1467l != enumC0843v || (!c0387g.m1466z(interfaceC0839rM1580j, interfaceC0830iMo1928K1, interfaceC0830iMo1928K0, interfaceC0837pMo1781b) && !c0387g.m1466z(interfaceC0839rM1580j, interfaceC0830iMo1928K0, interfaceC0830iMo1928K1, interfaceC0837pMo1781b))) {
                    if (c0416u1.f1442h > 100) {
                        throw new IllegalStateException(("Arguments depth is too high. Some related argument: " + interfaceC0830iMo1928K1).toString());
                    }
                    c0416u1.f1442h++;
                    int i11 = a.f1392a[enumC0843vM1467l.ordinal()];
                    if (i11 == 1) {
                        zM1468m = c0387g.m1468m(c0416u1, interfaceC0830iMo1928K1, interfaceC0830iMo1928K0);
                    } else if (i11 == 2) {
                        c0416u1 = c0416u0;
                        zM1468m = m1462v(c0387g, c0416u1, interfaceC0830iMo1928K1, interfaceC0830iMo1928K0, false, 8, null);
                    } else {
                        if (i11 != 3) {
                            throw new C8206k();
                        }
                        zM1468m = m1462v(c0387g, c0416u1, interfaceC0830iMo1928K0, interfaceC0830iMo1928K1, false, 8, null);
                        c0416u1 = c0416u0;
                    }
                    c0416u1.f1442h--;
                    if (!zM1468m) {
                        return false;
                    }
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: t */
    public final boolean m1471t(C0416u0 state, InterfaceC0830i subType, InterfaceC0830i superType) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        return m1462v(this, state, subType, superType, false, 8, null);
    }

    /* JADX INFO: renamed from: u */
    public final boolean m1472u(C0416u0 state, InterfaceC0830i subType, InterfaceC0830i superType, boolean z10) {
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(subType, "subType");
        Intrinsics.checkNotNullParameter(superType, "superType");
        if (subType == superType) {
            return true;
        }
        if (state.mo1576f(subType, superType)) {
            return m1457k(state, subType, superType, z10);
        }
        return false;
    }
}
