package p046D9;

import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0382d0;
import p034C9.C0416u0;
import p082G9.C0822a;
import p082G9.EnumC0823b;
import p082G9.EnumC0843v;
import p082G9.InterfaceC0824c;
import p082G9.InterfaceC0825d;
import p082G9.InterfaceC0826e;
import p082G9.InterfaceC0827f;
import p082G9.InterfaceC0828g;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0831j;
import p082G9.InterfaceC0832k;
import p082G9.InterfaceC0833l;
import p082G9.InterfaceC0834m;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0838q;
import p105I8.EnumC0992l;
import p449k9.C7919c;
import p449k9.C7920d;

/* JADX INFO: renamed from: D9.s */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0485s implements InterfaceC0468b {

    /* JADX INFO: renamed from: a */
    public static final C0485s f1585a = new C0485s();

    private C0485s() {
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: A */
    public boolean mo1907A(InterfaceC0825d interfaceC0825d) {
        return InterfaceC0468b.a.m1808T(this, interfaceC0825d);
    }

    @Override // p082G9.InterfaceC0836o
    /* JADX INFO: renamed from: A0 */
    public C0416u0 mo1908A0(boolean z10, boolean z11, boolean z12) {
        return InterfaceC0468b.a.m1826f0(this, z10, z11, z12);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: B */
    public InterfaceC0832k mo1909B(InterfaceC0831j interfaceC0831j) {
        InterfaceC0832k interfaceC0832kMo1955k;
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        InterfaceC0826e interfaceC0826eMo1947d0 = mo1947d0(interfaceC0831j);
        return (interfaceC0826eMo1947d0 == null || (interfaceC0832kMo1955k = mo1955k(interfaceC0826eMo1947d0)) == null) ? (InterfaceC0832k) interfaceC0831j : interfaceC0832kMo1955k;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: B0 */
    public boolean mo1910B0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1797I(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: C */
    public boolean mo1911C(InterfaceC0838q interfaceC0838q, InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1790B(this, interfaceC0838q, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: C0 */
    public boolean mo1912C0(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1813Y(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: D */
    public boolean mo1913D(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return mo1956k0(mo1972u0(interfaceC0830i)) && !mo1970t0(interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: D0 */
    public C0416u0.c mo1914D0(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1836k0(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: E */
    public boolean mo1915E(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return mo1963o0(mo1921H(interfaceC0830i)) != mo1963o0(mo1953j(interfaceC0830i));
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: E0 */
    public int mo1916E0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1817b(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: F */
    public InterfaceC0825d mo1917F(InterfaceC0831j interfaceC0831j) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        return mo1780a(mo1909B(interfaceC0831j));
    }

    @Override // p082G9.InterfaceC0842u
    /* JADX INFO: renamed from: F0 */
    public boolean mo1918F0(InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        return InterfaceC0468b.a.m1791C(this, interfaceC0831j, interfaceC0831j2);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: G */
    public boolean mo1919G(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1799K(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: G0 */
    public InterfaceC0830i mo1920G0(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return mo1935Q(interfaceC0830i, false);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: H */
    public InterfaceC0831j mo1921H(InterfaceC0830i interfaceC0830i) {
        InterfaceC0831j interfaceC0831jMo1786g;
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0828g interfaceC0828gMo1966r = mo1966r(interfaceC0830i);
        if (interfaceC0828gMo1966r != null && (interfaceC0831jMo1786g = mo1786g(interfaceC0828gMo1966r)) != null) {
            return interfaceC0831jMo1786g;
        }
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        Intrinsics.m34619d(interfaceC0831jMo1785f);
        return interfaceC0831jMo1785f;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: H0 */
    public InterfaceC0827f mo1922H0(InterfaceC0828g interfaceC0828g) {
        InterfaceC0468b.a.m1825f(this, interfaceC0828g);
        return null;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: I */
    public EnumC0823b mo1923I(InterfaceC0825d interfaceC0825d) {
        return InterfaceC0468b.a.m1835k(this, interfaceC0825d);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: I0 */
    public Collection mo1924I0(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1832i0(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: J */
    public boolean mo1925J(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        return (interfaceC0831jMo1785f != null ? mo1947d0(interfaceC0831jMo1785f) : null) != null;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: J0 */
    public EnumC0843v mo1926J0(InterfaceC0834m interfaceC0834m) {
        return InterfaceC0468b.a.m1856y(this, interfaceC0834m);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: K */
    public InterfaceC0838q mo1927K(InterfaceC0837p interfaceC0837p, int i10) {
        return InterfaceC0468b.a.m1845p(this, interfaceC0837p, i10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: K0 */
    public InterfaceC0830i mo1928K0(InterfaceC0834m interfaceC0834m) {
        return InterfaceC0468b.a.m1852u(this, interfaceC0834m);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: L */
    public boolean mo1929L(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1795G(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: L0, reason: merged with bridge method [inline-methods] */
    public AbstractC0382d0 mo1936R(InterfaceC0831j interfaceC0831j, EnumC0823b enumC0823b) {
        return InterfaceC0468b.a.m1833j(this, interfaceC0831j, enumC0823b);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: M */
    public InterfaceC0834m mo1931M(InterfaceC0830i interfaceC0830i, int i10) {
        return InterfaceC0468b.a.m1839m(this, interfaceC0830i, i10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: N */
    public List mo1932N(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1841n(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: O */
    public InterfaceC0830i mo1933O(InterfaceC0825d interfaceC0825d) {
        return InterfaceC0468b.a.m1822d0(this, interfaceC0825d);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: P */
    public boolean mo1934P(InterfaceC0837p interfaceC0837p, InterfaceC0837p interfaceC0837p2) {
        return InterfaceC0468b.a.m1815a(this, interfaceC0837p, interfaceC0837p2);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: Q */
    public InterfaceC0830i mo1935Q(InterfaceC0830i interfaceC0830i, boolean z10) {
        return InterfaceC0468b.a.m1824e0(this, interfaceC0830i, z10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: S */
    public InterfaceC0830i mo1937S(InterfaceC0830i interfaceC0830i, boolean z10) {
        return InterfaceC0468b.a.m1846p0(this, interfaceC0830i, z10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: T */
    public List mo1938T(InterfaceC0838q interfaceC0838q) {
        return InterfaceC0468b.a.m1855x(this, interfaceC0838q);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: U */
    public InterfaceC0833l mo1939U(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1819c(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: V */
    public boolean mo1940V(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        return (interfaceC0831jMo1785f != null ? mo1917F(interfaceC0831jMo1785f) : null) != null;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: W */
    public List mo1941W(InterfaceC0831j interfaceC0831j, InterfaceC0837p constructor) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        return null;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: X */
    public int mo1942X(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1830h0(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: Y */
    public boolean mo1943Y(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1814Z(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: Z */
    public InterfaceC0834m mo1944Z(InterfaceC0824c interfaceC0824c) {
        return InterfaceC0468b.a.m1834j0(this, interfaceC0824c);
    }

    @Override // p046D9.InterfaceC0468b, p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: a */
    public InterfaceC0825d mo1780a(InterfaceC0832k interfaceC0832k) {
        return InterfaceC0468b.a.m1821d(this, interfaceC0832k);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: a0 */
    public boolean mo1322a0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1818b0(this, interfaceC0837p);
    }

    @Override // p046D9.InterfaceC0468b, p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: b */
    public InterfaceC0837p mo1781b(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1842n0(this, interfaceC0831j);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: b0 */
    public InterfaceC0834m mo1945b0(InterfaceC0831j interfaceC0831j, int i10) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        if (i10 < 0 || i10 >= mo1916E0(interfaceC0831j)) {
            return null;
        }
        return mo1931M(interfaceC0831j, i10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: c0 */
    public InterfaceC0830i mo1946c0(Collection collection) {
        return InterfaceC0468b.a.m1792D(this, collection);
    }

    @Override // p046D9.InterfaceC0468b, p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: d */
    public boolean mo1783d(InterfaceC0834m interfaceC0834m) {
        return InterfaceC0468b.a.m1812X(this, interfaceC0834m);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: d0 */
    public InterfaceC0826e mo1947d0(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1823e(this, interfaceC0831j);
    }

    @Override // p046D9.InterfaceC0468b, p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: e */
    public boolean mo1784e(InterfaceC0831j interfaceC0831j) {
        return InterfaceC0468b.a.m1810V(this, interfaceC0831j);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: e0 */
    public EnumC0992l mo1323e0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1849r(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: f0 */
    public boolean mo1948f0(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0828g interfaceC0828gMo1966r = mo1966r(interfaceC0830i);
        if (interfaceC0828gMo1966r == null) {
            return false;
        }
        mo1922H0(interfaceC0828gMo1966r);
        return false;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: g0 */
    public boolean mo1949g0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1809U(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0841t
    /* JADX INFO: renamed from: h0 */
    public boolean mo1950h0() {
        return InterfaceC0468b.a.m1801M(this);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: i */
    public boolean mo1951i(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1816a0(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: i0 */
    public boolean mo1952i0(InterfaceC0825d interfaceC0825d) {
        return InterfaceC0468b.a.m1806R(this, interfaceC0825d);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: j */
    public InterfaceC0831j mo1953j(InterfaceC0830i interfaceC0830i) {
        InterfaceC0831j interfaceC0831jMo1787h;
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0828g interfaceC0828gMo1966r = mo1966r(interfaceC0830i);
        if (interfaceC0828gMo1966r != null && (interfaceC0831jMo1787h = mo1787h(interfaceC0828gMo1966r)) != null) {
            return interfaceC0831jMo1787h;
        }
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        Intrinsics.m34619d(interfaceC0831jMo1785f);
        return interfaceC0831jMo1785f;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: j0 */
    public int mo1954j0(InterfaceC0833l interfaceC0833l) {
        Intrinsics.checkNotNullParameter(interfaceC0833l, "<this>");
        if (interfaceC0833l instanceof InterfaceC0831j) {
            return mo1916E0((InterfaceC0830i) interfaceC0833l);
        }
        if (interfaceC0833l instanceof C0822a) {
            return ((C0822a) interfaceC0833l).size();
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC0833l + ", " + C8010F.m34599b(interfaceC0833l.getClass())).toString());
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: k */
    public InterfaceC0832k mo1955k(InterfaceC0826e interfaceC0826e) {
        return InterfaceC0468b.a.m1828g0(this, interfaceC0826e);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: k0 */
    public boolean mo1956k0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1804P(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: l */
    public InterfaceC0834m mo1957l(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1831i(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: l0 */
    public InterfaceC0824c mo1958l0(InterfaceC0825d interfaceC0825d) {
        return InterfaceC0468b.a.m1840m0(this, interfaceC0825d);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: m */
    public boolean mo1959m(InterfaceC0832k interfaceC0832k) {
        return InterfaceC0468b.a.m1807S(this, interfaceC0832k);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: m0 */
    public boolean mo1324m0(InterfaceC0830i interfaceC0830i, C7919c c7919c) {
        return InterfaceC0468b.a.m1789A(this, interfaceC0830i, c7919c);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: n */
    public boolean mo1960n(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1794F(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: n0 */
    public boolean mo1961n0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1803O(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: o */
    public boolean mo1962o(InterfaceC0831j interfaceC0831j) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        return mo1919G(mo1781b(interfaceC0831j));
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: o0 */
    public boolean mo1963o0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1802N(this, interfaceC0830i);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: p */
    public InterfaceC0830i mo1325p(InterfaceC0830i interfaceC0830i) {
        InterfaceC0831j interfaceC0831jMo1782c;
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        return (interfaceC0831jMo1785f == null || (interfaceC0831jMo1782c = mo1782c(interfaceC0831jMo1785f, true)) == null) ? interfaceC0830i : interfaceC0831jMo1782c;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: p0 */
    public Collection mo1964p0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1838l0(this, interfaceC0837p);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: q */
    public InterfaceC0830i mo1326q(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1854w(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: q0 */
    public boolean mo1965q0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1796H(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: r */
    public InterfaceC0828g mo1966r(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1827g(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: r0 */
    public boolean mo1967r0(InterfaceC0831j interfaceC0831j) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        return mo1960n(mo1781b(interfaceC0831j));
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: s */
    public List mo1968s(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1847q(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: s0 */
    public boolean mo1969s0(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return !Intrinsics.m34617b(mo1781b(mo1921H(interfaceC0830i)), mo1781b(mo1953j(interfaceC0830i)));
    }

    @Override // p046D9.InterfaceC0468b
    /* JADX INFO: renamed from: t */
    public InterfaceC0830i mo1788t(InterfaceC0831j interfaceC0831j, InterfaceC0831j interfaceC0831j2) {
        return InterfaceC0468b.a.m1837l(this, interfaceC0831j, interfaceC0831j2);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: t0 */
    public boolean mo1970t0(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1805Q(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: u */
    public InterfaceC0834m mo1971u(InterfaceC0833l interfaceC0833l, int i10) {
        Intrinsics.checkNotNullParameter(interfaceC0833l, "<this>");
        if (interfaceC0833l instanceof InterfaceC0832k) {
            return mo1931M((InterfaceC0830i) interfaceC0833l, i10);
        }
        if (interfaceC0833l instanceof C0822a) {
            E e10 = ((C0822a) interfaceC0833l).get(i10);
            Intrinsics.checkNotNullExpressionValue(e10, "get(...)");
            return (InterfaceC0834m) e10;
        }
        throw new IllegalStateException(("unknown type argument list type: " + interfaceC0833l + ", " + C8010F.m34599b(interfaceC0833l.getClass())).toString());
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: u0 */
    public InterfaceC0837p mo1972u0(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        InterfaceC0831j interfaceC0831jMo1785f = mo1785f(interfaceC0830i);
        if (interfaceC0831jMo1785f == null) {
            interfaceC0831jMo1785f = mo1921H(interfaceC0830i);
        }
        return mo1781b(interfaceC0831jMo1785f);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: v */
    public boolean mo1327v(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1798J(this, interfaceC0837p);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: v0 */
    public C7920d mo1328v0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1843o(this, interfaceC0837p);
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: w */
    public InterfaceC0830i mo1329w(InterfaceC0838q interfaceC0838q) {
        return InterfaceC0468b.a.m1851t(this, interfaceC0838q);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: w0 */
    public EnumC0843v mo1973w0(InterfaceC0838q interfaceC0838q) {
        return InterfaceC0468b.a.m1857z(this, interfaceC0838q);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: x */
    public boolean mo1974x(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1800L(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: x0 */
    public boolean mo1975x0(InterfaceC0830i interfaceC0830i) {
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        return mo1966r(interfaceC0830i) != null;
    }

    @Override // p034C9.InterfaceC0350H0
    /* JADX INFO: renamed from: y */
    public EnumC0992l mo1330y(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1850s(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: y0 */
    public InterfaceC0838q mo1976y0(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1853v(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: z */
    public boolean mo1977z(InterfaceC0837p interfaceC0837p) {
        return InterfaceC0468b.a.m1793E(this, interfaceC0837p);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: z0 */
    public boolean mo1978z0(InterfaceC0831j interfaceC0831j) {
        Intrinsics.checkNotNullParameter(interfaceC0831j, "<this>");
        return mo1947d0(interfaceC0831j) != null;
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: c */
    public InterfaceC0832k mo1782c(InterfaceC0831j interfaceC0831j, boolean z10) {
        return InterfaceC0468b.a.m1848q0(this, interfaceC0831j, z10);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: f */
    public InterfaceC0832k mo1785f(InterfaceC0830i interfaceC0830i) {
        return InterfaceC0468b.a.m1829h(this, interfaceC0830i);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: g */
    public InterfaceC0832k mo1786g(InterfaceC0828g interfaceC0828g) {
        return InterfaceC0468b.a.m1820c0(this, interfaceC0828g);
    }

    @Override // p082G9.InterfaceC0839r
    /* JADX INFO: renamed from: h */
    public InterfaceC0832k mo1787h(InterfaceC0828g interfaceC0828g) {
        return InterfaceC0468b.a.m1844o0(this, interfaceC0828g);
    }
}
