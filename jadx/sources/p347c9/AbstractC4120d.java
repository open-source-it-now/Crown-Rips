package p347c9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p082G9.EnumC0843v;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0834m;
import p082G9.InterfaceC0837p;
import p082G9.InterfaceC0838q;
import p082G9.InterfaceC0839r;
import p129K8.C1249c;
import p249U8.AbstractC2542b;
import p249U8.C2524E;
import p249U8.C2563w;
import p249U8.EnumC2543c;
import p449k9.C7920d;

/* JADX INFO: renamed from: c9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC4120d {

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c9.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a {

        /* JADX INFO: renamed from: a */
        private final InterfaceC0830i f16838a;

        /* JADX INFO: renamed from: b */
        private final C2524E f16839b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC0838q f16840c;

        public a(InterfaceC0830i interfaceC0830i, C2524E c2524e, InterfaceC0838q interfaceC0838q) {
            this.f16838a = interfaceC0830i;
            this.f16839b = c2524e;
            this.f16840c = interfaceC0838q;
        }

        /* JADX INFO: renamed from: a */
        public final C2524E m18531a() {
            return this.f16839b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC0830i m18532b() {
            return this.f16838a;
        }

        /* JADX INFO: renamed from: c */
        public final InterfaceC0838q m18533c() {
            return this.f16840c;
        }
    }

    /* JADX INFO: renamed from: G */
    private final C4136l m18496G(C4136l c4136l, C4136l c4136l2) {
        if (c4136l == null) {
            return c4136l2;
        }
        return (c4136l2 != null && ((c4136l.m18655d() && !c4136l2.m18655d()) || ((c4136l.m18655d() || !c4136l2.m18655d()) && (c4136l.m18654c().compareTo(c4136l2.m18654c()) < 0 || c4136l.m18654c().compareTo(c4136l2.m18654c()) <= 0)))) ? c4136l2 : c4136l;
    }

    /* JADX INFO: renamed from: H */
    private final List m18497H(InterfaceC0830i interfaceC0830i) {
        return m18507j(new a(interfaceC0830i, m18503f(interfaceC0830i, mo18523r()), null), new C4118c(this, mo18511A()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Iterable m18498I(AbstractC4120d abstractC4120d, InterfaceC0839r interfaceC0839r, a it) {
        InterfaceC0830i interfaceC0830iM18532b;
        InterfaceC0837p interfaceC0837pMo1972u0;
        List listMo1968s;
        InterfaceC0830i interfaceC0830iM18532b2;
        Intrinsics.checkNotNullParameter(it, "it");
        if ((abstractC4120d.mo18530z() && (interfaceC0830iM18532b2 = it.m18532b()) != null && interfaceC0839r.mo1949g0(interfaceC0830iM18532b2)) || (interfaceC0830iM18532b = it.m18532b()) == null || (interfaceC0837pMo1972u0 = interfaceC0839r.mo1972u0(interfaceC0830iM18532b)) == null || (listMo1968s = interfaceC0839r.mo1968s(interfaceC0837pMo1972u0)) == null) {
            return null;
        }
        List listMo1932N = interfaceC0839r.mo1932N(it.m18532b());
        Iterator it2 = listMo1968s.iterator();
        Iterator it3 = listMo1932N.iterator();
        ArrayList arrayList = new ArrayList(Math.min(CollectionsKt.m34538x(listMo1968s, 10), CollectionsKt.m34538x(listMo1932N, 10)));
        while (it2.hasNext() && it3.hasNext()) {
            InterfaceC0838q interfaceC0838q = (InterfaceC0838q) it2.next();
            InterfaceC0830i interfaceC0830iMo1928K0 = interfaceC0839r.mo1928K0((InterfaceC0834m) it3.next());
            arrayList.add(interfaceC0830iMo1928K0 == null ? new a(null, it.m18531a(), interfaceC0838q) : new a(interfaceC0830iMo1928K0, abstractC4120d.m18503f(interfaceC0830iMo1928K0, it.m18531a()), interfaceC0838q));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final C4128h m18502e(C4149r0 c4149r0, C4128h[] c4128hArr, int i10) {
        Map mapM18693b;
        C4128h c4128h;
        if (c4149r0 == null || (mapM18693b = c4149r0.m18693b()) == null || (c4128h = (C4128h) mapM18693b.get(Integer.valueOf(i10))) == null) {
            return (i10 < 0 || i10 >= c4128hArr.length) ? C4128h.f16859e.m18646a() : c4128hArr[i10];
        }
        return c4128h;
    }

    /* JADX INFO: renamed from: f */
    private final C2524E m18503f(InterfaceC0830i interfaceC0830i, C2524E c2524e) {
        return mo18519m().m9914d(c2524e, mo18520n(interfaceC0830i));
    }

    /* JADX INFO: renamed from: g */
    private final C4128h m18504g(InterfaceC0830i interfaceC0830i) {
        EnumC4134k enumC4134kM18510y;
        EnumC4134k enumC4134kM18510y2 = m18510y(interfaceC0830i);
        EnumC4130i enumC4130i = null;
        if (enumC4134kM18510y2 == null) {
            InterfaceC0830i interfaceC0830iMo18527v = mo18527v(interfaceC0830i);
            enumC4134kM18510y = interfaceC0830iMo18527v != null ? m18510y(interfaceC0830iMo18527v) : null;
        } else {
            enumC4134kM18510y = enumC4134kM18510y2;
        }
        InterfaceC0839r interfaceC0839rMo18511A = mo18511A();
        C1249c c1249c = C1249c.f4098a;
        if (c1249c.m4687l(mo18529x(interfaceC0839rMo18511A.mo1921H(interfaceC0830i)))) {
            enumC4130i = EnumC4130i.READ_ONLY;
        } else if (c1249c.m4686k(mo18529x(interfaceC0839rMo18511A.mo1953j(interfaceC0830i)))) {
            enumC4130i = EnumC4130i.MUTABLE;
        }
        return new C4128h(enumC4134kM18510y, enumC4130i, mo18511A().mo1925J(interfaceC0830i) || mo18516F(interfaceC0830i), enumC4134kM18510y != enumC4134kM18510y2);
    }

    /* JADX INFO: renamed from: h */
    private final C4128h m18505h(a aVar) {
        Iterable iterableM;
        C4136l c4136lM18509o;
        InterfaceC0830i interfaceC0830iM18532b;
        InterfaceC0837p interfaceC0837pMo1972u0;
        if (aVar.m18532b() == null) {
            InterfaceC0839r interfaceC0839rMo18511A = mo18511A();
            InterfaceC0838q interfaceC0838qM18533c = aVar.m18533c();
            if ((interfaceC0838qM18533c != null ? interfaceC0839rMo18511A.mo1973w0(interfaceC0838qM18533c) : null) == EnumC0843v.IN) {
                return C4128h.f16859e.m18646a();
            }
        }
        boolean z10 = false;
        boolean z11 = aVar.m18533c() == null;
        InterfaceC0830i interfaceC0830iM18532b2 = aVar.m18532b();
        if (interfaceC0830iM18532b2 == null || (iterableM = mo18520n(interfaceC0830iM18532b2)) == null) {
            iterableM = CollectionsKt.m34527m();
        }
        InterfaceC0839r interfaceC0839rMo18511A2 = mo18511A();
        InterfaceC0830i interfaceC0830iM18532b3 = aVar.m18532b();
        InterfaceC0838q interfaceC0838qMo1976y0 = (interfaceC0830iM18532b3 == null || (interfaceC0837pMo1972u0 = interfaceC0839rMo18511A2.mo1972u0(interfaceC0830iM18532b3)) == null) ? null : interfaceC0839rMo18511A2.mo1976y0(interfaceC0837pMo1972u0);
        boolean z12 = mo18522q() == EnumC2543c.TYPE_PARAMETER_BOUNDS;
        if (z11) {
            if (z12 || !mo18526u() || (interfaceC0830iM18532b = aVar.m18532b()) == null || !mo18512B(interfaceC0830iM18532b)) {
                iterableM = CollectionsKt.m34243A0(mo18521p(), iterableM);
            } else {
                Iterable iterableMo18521p = mo18521p();
                ArrayList arrayList = new ArrayList();
                for (Object obj : iterableMo18521p) {
                    if (!mo18519m().m9921p(obj)) {
                        arrayList.add(obj);
                    }
                }
                iterableM = CollectionsKt.m34245C0(arrayList, iterableM);
            }
        }
        EnumC4130i enumC4130iM9915g = mo18519m().m9915g(iterableM);
        C4136l c4136lM9916h = mo18519m().m9916h(iterableM, new C4114a(this, aVar));
        if (c4136lM9916h != null) {
            EnumC4134k enumC4134kM18654c = c4136lM9916h.m18654c();
            if (c4136lM9916h.m18654c() == EnumC4134k.NOT_NULL && interfaceC0838qMo1976y0 != null) {
                z10 = true;
            }
            return new C4128h(enumC4134kM18654c, enumC4130iM9915g, z10, c4136lM9916h.m18655d());
        }
        EnumC2543c enumC2543cMo18522q = (z11 || z12) ? mo18522q() : EnumC2543c.TYPE_USE;
        C2524E c2524eM18531a = aVar.m18531a();
        C2563w c2563wM9811a = c2524eM18531a != null ? c2524eM18531a.m9811a(enumC2543cMo18522q) : null;
        C4136l c4136lM18509o2 = interfaceC0838qMo1976y0 != null ? m18509o(interfaceC0838qMo1976y0) : null;
        C4136l c4136lMo18525t = mo18525t(c4136lM18509o2, c2563wM9811a);
        boolean z13 = (c4136lM18509o2 != null ? c4136lM18509o2.m18654c() : null) == EnumC4134k.NOT_NULL || !(interfaceC0838qMo1976y0 == null || c2563wM9811a == null || !c2563wM9811a.m9974c());
        InterfaceC0838q interfaceC0838qM18533c2 = aVar.m18533c();
        if (interfaceC0838qM18533c2 == null || (c4136lM18509o = m18509o(interfaceC0838qM18533c2)) == null) {
            c4136lM18509o = null;
        } else if (c4136lM18509o.m18654c() == EnumC4134k.NULLABLE) {
            c4136lM18509o = C4136l.m18652b(c4136lM18509o, EnumC4134k.FORCE_FLEXIBILITY, false, 2, null);
        }
        C4136l c4136lM18496G = m18496G(c4136lM18509o, c4136lMo18525t);
        EnumC4134k enumC4134kM18654c2 = c4136lM18496G != null ? c4136lM18496G.m18654c() : null;
        if (c4136lM18496G != null && c4136lM18496G.m18655d()) {
            z10 = true;
        }
        return new C4128h(enumC4134kM18654c2, enumC4130iM9915g, z13, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public static final boolean m18506i(AbstractC4120d abstractC4120d, a aVar, Object extractNullability) {
        Intrinsics.checkNotNullParameter(extractNullability, "$this$extractNullability");
        return abstractC4120d.mo18518l(extractNullability, aVar.m18532b());
    }

    /* JADX INFO: renamed from: j */
    private final List m18507j(Object obj, Function1 function1) {
        ArrayList arrayList = new ArrayList(1);
        m18508k(obj, arrayList, function1);
        return arrayList;
    }

    /* JADX INFO: renamed from: k */
    private final void m18508k(Object obj, List list, Function1 function1) {
        list.add(obj);
        Iterable iterable = (Iterable) function1.invoke(obj);
        if (iterable != null) {
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                m18508k(it.next(), list, function1);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:44:0x0098  */
    /* JADX WARN: Code duplicated, block: B:47:0x00a2  */
    /* JADX WARN: Code duplicated, block: B:53:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:54:0x00b9  */
    /* JADX WARN: Code duplicated, block: B:69:0x00ae A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:70:0x00b1 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:71:? A[LOOP:3: B:45:0x009c->B:71:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: o */
    private final C4136l m18509o(InterfaceC0838q interfaceC0838q) {
        List arrayList;
        Iterator it;
        EnumC4134k enumC4134k;
        boolean z10;
        InterfaceC0839r interfaceC0839rMo18511A = mo18511A();
        if (!mo18515E(interfaceC0838q)) {
            return null;
        }
        List listMo1938T = interfaceC0839rMo18511A.mo1938T(interfaceC0838q);
        if (listMo1938T == null || !listMo1938T.isEmpty()) {
            Iterator it2 = listMo1938T.iterator();
            while (it2.hasNext()) {
                if (!interfaceC0839rMo18511A.mo1910B0((InterfaceC0830i) it2.next())) {
                    if (listMo1938T == null || !listMo1938T.isEmpty()) {
                        Iterator it3 = listMo1938T.iterator();
                        while (true) {
                            if (it3.hasNext()) {
                                if (m18510y((InterfaceC0830i) it3.next()) != null) {
                                    arrayList = listMo1938T;
                                }
                            }
                            if (arrayList == null || !arrayList.isEmpty()) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        enumC4134k = EnumC4134k.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC0839rMo18511A.mo1970t0((InterfaceC0830i) it.next())) {
                                        enumC4134k = EnumC4134k.NOT_NULL;
                                        break;
                                    }
                                }
                            } else {
                                enumC4134k = EnumC4134k.NULLABLE;
                                break;
                            }
                            if (arrayList != listMo1938T) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return new C4136l(enumC4134k, z10);
                        }
                    }
                    if (listMo1938T != null && listMo1938T.isEmpty()) {
                        break;
                    }
                    Iterator it4 = listMo1938T.iterator();
                    while (it4.hasNext()) {
                        if (mo18527v((InterfaceC0830i) it4.next()) != null) {
                            arrayList = new ArrayList();
                            Iterator it5 = listMo1938T.iterator();
                            while (it5.hasNext()) {
                                InterfaceC0830i interfaceC0830iMo18527v = mo18527v((InterfaceC0830i) it5.next());
                                if (interfaceC0830iMo18527v != null) {
                                    arrayList.add(interfaceC0830iMo18527v);
                                }
                            }
                            if (arrayList == null) {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        enumC4134k = EnumC4134k.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC0839rMo18511A.mo1970t0((InterfaceC0830i) it.next())) {
                                        enumC4134k = EnumC4134k.NOT_NULL;
                                        break;
                                    }
                                }
                            } else {
                                it = arrayList.iterator();
                                while (true) {
                                    if (!it.hasNext()) {
                                        enumC4134k = EnumC4134k.NULLABLE;
                                        break;
                                    }
                                    if (!interfaceC0839rMo18511A.mo1970t0((InterfaceC0830i) it.next())) {
                                        enumC4134k = EnumC4134k.NOT_NULL;
                                        break;
                                    }
                                }
                            }
                            if (arrayList != listMo1938T) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            return new C4136l(enumC4134k, z10);
                        }
                    }
                    break;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: y */
    private final EnumC4134k m18510y(InterfaceC0830i interfaceC0830i) {
        InterfaceC0839r interfaceC0839rMo18511A = mo18511A();
        if (interfaceC0839rMo18511A.mo1963o0(interfaceC0839rMo18511A.mo1921H(interfaceC0830i))) {
            return EnumC4134k.NULLABLE;
        }
        if (interfaceC0839rMo18511A.mo1963o0(interfaceC0839rMo18511A.mo1953j(interfaceC0830i))) {
            return null;
        }
        return EnumC4134k.NOT_NULL;
    }

    /* JADX INFO: renamed from: A */
    public abstract InterfaceC0839r mo18511A();

    /* JADX INFO: renamed from: B */
    public abstract boolean mo18512B(InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: C */
    public abstract boolean mo18513C();

    /* JADX INFO: renamed from: D */
    public abstract boolean mo18514D(InterfaceC0830i interfaceC0830i, InterfaceC0830i interfaceC0830i2);

    /* JADX INFO: renamed from: E */
    public abstract boolean mo18515E(InterfaceC0838q interfaceC0838q);

    /* JADX INFO: renamed from: F */
    public abstract boolean mo18516F(InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: d */
    public final Function1 m18517d(InterfaceC0830i interfaceC0830i, Iterable overrides, C4149r0 c4149r0, boolean z10) {
        int size;
        InterfaceC0830i interfaceC0830iM18532b;
        Intrinsics.checkNotNullParameter(interfaceC0830i, "<this>");
        Intrinsics.checkNotNullParameter(overrides, "overrides");
        List listM18497H = m18497H(interfaceC0830i);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(overrides, 10));
        Iterator it = overrides.iterator();
        while (it.hasNext()) {
            arrayList.add(m18497H((InterfaceC0830i) it.next()));
        }
        if (m18528w()) {
            size = 1;
        } else {
            if (mo18513C() && (!(overrides instanceof Collection) || !((Collection) overrides).isEmpty())) {
                Iterator it2 = overrides.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        if (!mo18514D(interfaceC0830i, (InterfaceC0830i) it2.next())) {
                            size = 1;
                        }
                    }
                }
            }
            size = listM18497H.size();
        }
        C4128h[] c4128hArr = new C4128h[size];
        int i10 = 0;
        while (i10 < size) {
            C4128h c4128hM18505h = m18505h((a) listM18497H.get(i10));
            ArrayList arrayList2 = new ArrayList();
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                a aVar = (a) CollectionsKt.m34290l0((List) it3.next(), i10);
                C4128h c4128hM18504g = (aVar == null || (interfaceC0830iM18532b = aVar.m18532b()) == null) ? null : m18504g(interfaceC0830iM18532b);
                if (c4128hM18504g != null) {
                    arrayList2.add(c4128hM18504g);
                }
            }
            c4128hArr[i10] = AbstractC4153t0.m18703a(c4128hM18505h, arrayList2, i10 == 0 && mo18513C(), i10 == 0 && mo18524s(), z10);
            i10++;
        }
        return new C4116b(c4149r0, c4128hArr);
    }

    /* JADX INFO: renamed from: l */
    public abstract boolean mo18518l(Object obj, InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: m */
    public abstract AbstractC2542b mo18519m();

    /* JADX INFO: renamed from: n */
    public abstract Iterable mo18520n(InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: p */
    public abstract Iterable mo18521p();

    /* JADX INFO: renamed from: q */
    public abstract EnumC2543c mo18522q();

    /* JADX INFO: renamed from: r */
    public abstract C2524E mo18523r();

    /* JADX INFO: renamed from: s */
    public abstract boolean mo18524s();

    /* JADX INFO: renamed from: t */
    protected abstract C4136l mo18525t(C4136l c4136l, C2563w c2563w);

    /* JADX INFO: renamed from: u */
    public abstract boolean mo18526u();

    /* JADX INFO: renamed from: v */
    public abstract InterfaceC0830i mo18527v(InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: w */
    public boolean m18528w() {
        return false;
    }

    /* JADX INFO: renamed from: x */
    public abstract C7920d mo18529x(InterfaceC0830i interfaceC0830i);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo18530z();
}
