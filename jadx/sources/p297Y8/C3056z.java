package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0200i;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.EnumC0352I0;
import p034C9.InterfaceC0338B0;
import p046D9.InterfaceC0471e;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p154M9.AbstractC1559a;
import p154M9.C1569k;
import p177O8.C1848L;
import p177O8.C1849M;
import p177O8.C1851O;
import p177O8.C1857V;
import p177O8.C1869i;
import p177O8.C1877q;
import p225S8.AbstractC2320a;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p249U8.AbstractC2528I;
import p249U8.AbstractC2533N;
import p249U8.AbstractC2538T;
import p249U8.AbstractC2539U;
import p249U8.AbstractC2540V;
import p249U8.AbstractC2565y;
import p249U8.C2527H;
import p249U8.C2546f;
import p249U8.C2549i;
import p249U8.C2553m;
import p249U8.C2566z;
import p249U8.InterfaceC2561u;
import p261V8.AbstractC2723a;
import p261V8.InterfaceC2737o;
import p273W8.AbstractC2774h;
import p273W8.C2768b;
import p273W8.C2770d;
import p273W8.C2771e;
import p273W8.C2772f;
import p285X8.AbstractC2865c;
import p285X8.AbstractC2870h;
import p285X8.C2873k;
import p309Z8.AbstractC3160b;
import p309Z8.C3159a;
import p336b9.InterfaceC4018f;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4023k;
import p336b9.InterfaceC4026n;
import p336b9.InterfaceC4029q;
import p336b9.InterfaceC4030r;
import p336b9.InterfaceC4035w;
import p336b9.InterfaceC4036x;
import p336b9.InterfaceC4037y;
import p347c9.C4139m0;
import p359d9.AbstractC6049C;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p498o9.AbstractC8497h;
import p498o9.AbstractC8498i;
import p498o9.C8504o;
import p550s9.AbstractC9005e;
import p586v9.C9255d;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: Y8.z */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3056z extends AbstractC3022U {

    /* JADX INFO: renamed from: n */
    private final InterfaceC1393e f10926n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC4019g f10927o;

    /* JADX INFO: renamed from: p */
    private final boolean f10928p;

    /* JADX INFO: renamed from: q */
    private final InterfaceC0200i f10929q;

    /* JADX INFO: renamed from: r */
    private final InterfaceC0200i f10930r;

    /* JADX INFO: renamed from: s */
    private final InterfaceC0200i f10931s;

    /* JADX INFO: renamed from: t */
    private final InterfaceC0200i f10932t;

    /* JADX INFO: renamed from: u */
    private final InterfaceC0199h f10933u;

    /* JADX INFO: renamed from: Y8.z$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class a extends AbstractC8029k implements Function1 {
        a(Object obj) {
            super(1, obj, C3056z.class, "searchMethodsByNameWithoutBuiltinMagic", "searchMethodsByNameWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Collection invoke(C7922f p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((C3056z) this.receiver).m11814q1(p10);
        }
    }

    /* JADX INFO: renamed from: Y8.z$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class b extends AbstractC8029k implements Function1 {
        b(Object obj) {
            super(1, obj, C3056z.class, "searchMethodsInSupertypesWithoutBuiltinMagic", "searchMethodsInSupertypesWithoutBuiltinMagic(Lorg/jetbrains/kotlin/name/Name;)Ljava/util/Collection;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Collection invoke(C7922f p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((C3056z) this.receiver).m11816r1(p10);
        }
    }

    public /* synthetic */ C3056z(C2873k c2873k, InterfaceC1393e interfaceC1393e, InterfaceC4019g interfaceC4019g, boolean z10, C3056z c3056z, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2873k, interfaceC1393e, interfaceC4019g, z10, (i10 & 16) != 0 ? null : c3056z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public static final Collection m11764A0(C3056z c3056z, C7922f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c3056z.m11814q1(it);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B0 */
    public static final Collection m11765B0(C3056z c3056z, C7922f it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return c3056z.m11816r1(it);
    }

    /* JADX INFO: renamed from: C0 */
    private final Collection m11766C0() {
        if (!this.f10928p) {
            return m11680L().m11226a().m11201k().mo1901c().mo1873g(mo11635R());
        }
        Collection collectionMo1399p = mo11635R().mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        return collectionMo1399p;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: D0 */
    public static final List m11767D0(C3056z c3056z, C2873k c2873k) {
        Collection collectionMo8320f = c3056z.f10927o.mo8320f();
        ArrayList arrayList = new ArrayList(collectionMo8320f.size());
        Iterator it = collectionMo8320f.iterator();
        while (it.hasNext()) {
            arrayList.add(c3056z.m11810o1((InterfaceC4023k) it.next()));
        }
        if (c3056z.f10927o.mo8326u()) {
            InterfaceC1391d interfaceC1391dM11770G0 = c3056z.m11770G0();
            String strM25627c = AbstractC6049C.m25627c(interfaceC1391dM11770G0, false, false, 2, null);
            if (!arrayList.isEmpty()) {
                Iterator it2 = arrayList.iterator();
                do {
                    if (!it2.hasNext()) {
                        arrayList.add(interfaceC1391dM11770G0);
                        c2873k.m11226a().m11198h().mo10635e(c3056z.f10927o, interfaceC1391dM11770G0);
                        break;
                    }
                } while (!Intrinsics.m34617b(AbstractC6049C.m25627c((InterfaceC1391d) it2.next(), false, false, 2, null), strM25627c));
            } else {
                arrayList.add(interfaceC1391dM11770G0);
                c2873k.m11226a().m11198h().mo10635e(c3056z.f10927o, interfaceC1391dM11770G0);
                break;
            }
        }
        c2873k.m11226a().m11213w().mo38801d(c3056z.mo11635R(), arrayList, c2873k);
        C4139m0 c4139m0M11208r = c2873k.m11226a().m11208r();
        boolean zIsEmpty = arrayList.isEmpty();
        List listQ = arrayList;
        if (zIsEmpty) {
            listQ = CollectionsKt.m34531q(c3056z.m11769F0());
        }
        return CollectionsKt.m34262T0(c4139m0M11208r.m18674p(c2873k, listQ));
    }

    /* JADX INFO: renamed from: E0 */
    private final List m11768E0(C1869i c1869i) {
        C3056z c3056z;
        C1869i c1869i2;
        Pair pair;
        Collection collectionMo8311M = this.f10927o.mo8311M();
        ArrayList arrayList = new ArrayList(collectionMo8311M.size());
        C3159a c3159aM12307b = AbstractC3160b.m12307b(EnumC0352I0.COMMON, true, false, null, 6, null);
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        for (Object obj : collectionMo8311M) {
            if (Intrinsics.m34617b(((InterfaceC4030r) obj).getName(), AbstractC2528I.f8994c)) {
                arrayList2.add(obj);
            } else {
                arrayList3.add(obj);
            }
        }
        Pair pair2 = new Pair(arrayList2, arrayList3);
        List list = (List) pair2.getFirst();
        List<InterfaceC4030r> list2 = (List) pair2.getSecond();
        list.size();
        InterfaceC4030r interfaceC4030r = (InterfaceC4030r) CollectionsKt.firstOrNull(list);
        if (interfaceC4030r != null) {
            InterfaceC4036x returnType = interfaceC4030r.getReturnType();
            if (returnType instanceof InterfaceC4018f) {
                InterfaceC4018f interfaceC4018f = (InterfaceC4018f) returnType;
                pair = new Pair(m11680L().m11232g().m12324l(interfaceC4018f, c3159aM12307b, true), m11680L().m11232g().m12325p(interfaceC4018f.mo8297o(), c3159aM12307b));
            } else {
                pair = new Pair(m11680L().m11232g().m12325p(returnType, c3159aM12307b), null);
            }
            AbstractC0367S abstractC0367S = (AbstractC0367S) pair.getFirst();
            AbstractC0367S abstractC0367S2 = (AbstractC0367S) pair.getSecond();
            c3056z = this;
            c1869i2 = c1869i;
            c3056z.m11817s0(arrayList, c1869i2, 0, interfaceC4030r, abstractC0367S, abstractC0367S2);
        } else {
            c3056z = this;
            c1869i2 = c1869i;
        }
        int i10 = 0;
        int i11 = interfaceC4030r == null ? 0 : 1;
        for (InterfaceC4030r interfaceC4030r2 : list2) {
            c3056z.m11817s0(arrayList, c1869i2, i10 + i11, interfaceC4030r2, c3056z.m11680L().m11232g().m12325p(interfaceC4030r2.getReturnType(), c3159aM12307b), null);
            i10++;
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: F0 */
    private final InterfaceC1391d m11769F0() {
        boolean zMo8325s = this.f10927o.mo8325s();
        if ((this.f10927o.mo8308H() || !this.f10927o.mo8327v()) && !zMo8325s) {
            return null;
        }
        InterfaceC1393e interfaceC1393eMo11635R = mo11635R();
        C2768b c2768bM10740r1 = C2768b.m10740r1(interfaceC1393eMo11635R, InterfaceC1548h.f5150g.m5836b(), true, m11680L().m11226a().m11210t().mo8099a(this.f10927o));
        Intrinsics.checkNotNullExpressionValue(c2768bM10740r1, "createJavaConstructor(...)");
        List listM11768E0 = zMo8325s ? m11768E0(c2768bM10740r1) : Collections.EMPTY_LIST;
        c2768bM10740r1.mo7294X0(false);
        c2768bM10740r1.m7250o1(listM11768E0, m11789Z0(interfaceC1393eMo11635R));
        c2768bM10740r1.mo7293W0(true);
        c2768bM10740r1.m7298e1(interfaceC1393eMo11635R.mo180s());
        m11680L().m11226a().m11198h().mo10635e(this.f10927o, c2768bM10740r1);
        return c2768bM10740r1;
    }

    /* JADX INFO: renamed from: G0 */
    private final InterfaceC1391d m11770G0() {
        InterfaceC1393e interfaceC1393eMo11635R = mo11635R();
        C2768b c2768bM10740r1 = C2768b.m10740r1(interfaceC1393eMo11635R, InterfaceC1548h.f5150g.m5836b(), true, m11680L().m11226a().m11210t().mo8099a(this.f10927o));
        Intrinsics.checkNotNullExpressionValue(c2768bM10740r1, "createJavaConstructor(...)");
        List listM11776M0 = m11776M0(c2768bM10740r1);
        c2768bM10740r1.mo7294X0(false);
        c2768bM10740r1.m7250o1(listM11776M0, m11789Z0(interfaceC1393eMo11635R));
        c2768bM10740r1.mo7293W0(false);
        c2768bM10740r1.m7298e1(interfaceC1393eMo11635R.mo180s());
        return c2768bM10740r1;
    }

    /* JADX INFO: renamed from: H0 */
    private final InterfaceC1398g0 m11771H0(InterfaceC1398g0 interfaceC1398g0, InterfaceC1385a interfaceC1385a, Collection collection) {
        if (collection != null && collection.isEmpty()) {
            return interfaceC1398g0;
        }
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            InterfaceC1398g0 interfaceC1398g1 = (InterfaceC1398g0) it.next();
            if (!Intrinsics.m34617b(interfaceC1398g0, interfaceC1398g1) && interfaceC1398g1.mo5296a0() == null && m11780Q0(interfaceC1398g1, interfaceC1385a)) {
                InterfaceC1434z interfaceC1434zBuild = interfaceC1398g0.mo2237t().mo2255q().build();
                Intrinsics.m34619d(interfaceC1434zBuild);
                return (InterfaceC1398g0) interfaceC1434zBuild;
            }
        }
        return interfaceC1398g0;
    }

    /* JADX INFO: renamed from: I0 */
    private final InterfaceC1398g0 m11772I0(InterfaceC1434z interfaceC1434z, Function1 function1) {
        Object next;
        C7922f name = interfaceC1434z.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!m11792e1((InterfaceC1398g0) next, interfaceC1434z));
        InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) next;
        if (interfaceC1398g0 == null) {
            return null;
        }
        InterfaceC1434z.a aVarMo2237t = interfaceC1398g0.mo2237t();
        List listMo2278h = interfaceC1434z.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2278h, 10));
        Iterator it2 = listMo2278h.iterator();
        while (it2.hasNext()) {
            arrayList.add(((InterfaceC1424t0) it2.next()).getType());
        }
        List listMo2278h2 = interfaceC1398g0.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
        aVarMo2237t.mo2241c(AbstractC2774h.m10754a(arrayList, listMo2278h2, interfaceC1434z));
        aVarMo2237t.mo2258t();
        aVarMo2237t.mo2244f();
        aVarMo2237t.mo2243e(C2771e.f9841N, Boolean.TRUE);
        return (InterfaceC1398g0) aVarMo2237t.build();
    }

    /* JADX INFO: renamed from: J0 */
    private final C2772f m11773J0(InterfaceC1384Z interfaceC1384Z, Function1 function1) {
        InterfaceC1398g0 interfaceC1398g0M11787X0;
        C1849M c1849mM36708m = null;
        if (!m11779P0(interfaceC1384Z, function1)) {
            return null;
        }
        InterfaceC1398g0 interfaceC1398g0M11786W0 = m11786W0(interfaceC1384Z, function1);
        Intrinsics.m34619d(interfaceC1398g0M11786W0);
        if (interfaceC1384Z.mo2276f0()) {
            interfaceC1398g0M11787X0 = m11787X0(interfaceC1384Z, function1);
            Intrinsics.m34619d(interfaceC1398g0M11787X0);
        } else {
            interfaceC1398g0M11787X0 = null;
        }
        if (interfaceC1398g0M11787X0 != null) {
            interfaceC1398g0M11787X0.mo241l();
            interfaceC1398g0M11786W0.mo241l();
        }
        C2770d c2770d = new C2770d(mo11635R(), interfaceC1398g0M11786W0, interfaceC1398g0M11787X0, interfaceC1384Z);
        AbstractC0367S returnType = interfaceC1398g0M11786W0.getReturnType();
        Intrinsics.m34619d(returnType);
        c2770d.m7142Z0(returnType, CollectionsKt.m34527m(), mo11682O(), null, CollectionsKt.m34527m());
        C1848L c1848lM36706k = AbstractC8497h.m36706k(c2770d, interfaceC1398g0M11786W0.getAnnotations(), false, false, false, interfaceC1398g0M11786W0.mo239j());
        c1848lM36706k.m7123K0(interfaceC1398g0M11786W0);
        c1848lM36706k.m7170N0(c2770d.getType());
        Intrinsics.checkNotNullExpressionValue(c1848lM36706k, "apply(...)");
        if (interfaceC1398g0M11787X0 != null) {
            List listMo2278h = interfaceC1398g0M11787X0.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) CollectionsKt.firstOrNull(listMo2278h);
            if (interfaceC1424t0 == null) {
                throw new AssertionError("No parameter found for " + interfaceC1398g0M11787X0);
            }
            c1849mM36708m = AbstractC8497h.m36708m(c2770d, interfaceC1398g0M11787X0.getAnnotations(), interfaceC1424t0.getAnnotations(), false, false, false, interfaceC1398g0M11787X0.getVisibility(), interfaceC1398g0M11787X0.mo239j());
            c1849mM36708m.m7123K0(interfaceC1398g0M11787X0);
        }
        c2770d.m7136S0(c1848lM36706k, c1849mM36708m);
        return c2770d;
    }

    /* JADX INFO: renamed from: K0 */
    private final C2772f m11774K0(InterfaceC4030r interfaceC4030r, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E) {
        C3056z c3056z;
        AbstractC0367S abstractC0367SM11677A;
        C2772f c2772fM10752d1 = C2772f.m10752d1(mo11635R(), AbstractC2870h.m11221a(m11680L(), interfaceC4030r), enumC1364E, AbstractC2540V.m9899d(interfaceC4030r.getVisibility()), false, interfaceC4030r.getName(), m11680L().m11226a().m11210t().mo8099a(interfaceC4030r), false);
        Intrinsics.checkNotNullExpressionValue(c2772fM10752d1, "create(...)");
        C1848L c1848lM36699d = AbstractC8497h.m36699d(c2772fM10752d1, InterfaceC1548h.f5150g.m5836b());
        Intrinsics.checkNotNullExpressionValue(c1848lM36699d, "createDefaultGetter(...)");
        c2772fM10752d1.m7136S0(c1848lM36699d, null);
        if (abstractC0367S == null) {
            C2873k c2873kM11186i = AbstractC2865c.m11186i(m11680L(), c2772fM10752d1, interfaceC4030r, 0, 4, null);
            c3056z = this;
            abstractC0367SM11677A = c3056z.m11677A(interfaceC4030r, c2873kM11186i);
        } else {
            c3056z = this;
            abstractC0367SM11677A = abstractC0367S;
        }
        c2772fM10752d1.m7142Z0(abstractC0367SM11677A, CollectionsKt.m34527m(), c3056z.mo11682O(), null, CollectionsKt.m34527m());
        c1848lM36699d.m7170N0(abstractC0367SM11677A);
        return c2772fM10752d1;
    }

    /* JADX INFO: renamed from: L0 */
    static /* synthetic */ C2772f m11775L0(C3056z c3056z, InterfaceC4030r interfaceC4030r, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            abstractC0367S = null;
        }
        return c3056z.m11774K0(interfaceC4030r, abstractC0367S, enumC1364E);
    }

    /* JADX INFO: renamed from: M0 */
    private final List m11776M0(C1869i c1869i) {
        Collection collectionMo8323m = this.f10927o.mo8323m();
        ArrayList arrayList = new ArrayList(collectionMo8323m.size());
        C3159a c3159aM12307b = AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 6, null);
        Iterator it = collectionMo8323m.iterator();
        int i10 = 0;
        while (true) {
            int i11 = i10;
            if (!it.hasNext()) {
                return arrayList;
            }
            i10 = i11 + 1;
            InterfaceC4035w interfaceC4035w = (InterfaceC4035w) it.next();
            AbstractC0367S abstractC0367SM12325p = m11680L().m11232g().m12325p(interfaceC4035w.getType(), c3159aM12307b);
            arrayList.add(new C1857V(c1869i, null, i11, InterfaceC1548h.f5150g.m5836b(), interfaceC4035w.getName(), abstractC0367SM12325p, false, false, false, interfaceC4035w.mo8242a() ? m11680L().m11226a().m11203m().mo2265o().m3783k(abstractC0367SM12325p) : null, m11680L().m11226a().m11210t().mo8099a(interfaceC4035w)));
        }
    }

    /* JADX INFO: renamed from: N0 */
    private final InterfaceC1398g0 m11777N0(InterfaceC1398g0 interfaceC1398g0, C7922f c7922f) {
        InterfaceC1434z.a aVarMo2237t = interfaceC1398g0.mo2237t();
        aVarMo2237t.mo2254p(c7922f);
        aVarMo2237t.mo2258t();
        aVarMo2237t.mo2244f();
        InterfaceC1434z interfaceC1434zBuild = aVarMo2237t.build();
        Intrinsics.m34619d(interfaceC1434zBuild);
        return (InterfaceC1398g0) interfaceC1434zBuild;
    }

    /* JADX WARN: Code duplicated, block: B:14:0x0035  */
    /* JADX INFO: renamed from: O0 */
    private final InterfaceC1398g0 m11778O0(InterfaceC1398g0 interfaceC1398g0) {
        C7919c c7919cM34169m;
        C7920d c7920dM38598p;
        List listMo2278h = interfaceC1398g0.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        InterfaceC1424t0 interfaceC1424t0 = (InterfaceC1424t0) CollectionsKt.m34301w0(listMo2278h);
        if (interfaceC1424t0 != null) {
            InterfaceC1399h interfaceC1399hMo267q = interfaceC1424t0.getType().mo1242L0().mo267q();
            if (interfaceC1399hMo267q == null || (c7920dM38598p = AbstractC9005e.m38598p(interfaceC1399hMo267q)) == null) {
                c7919cM34169m = null;
            } else {
                if (!c7920dM38598p.m34163f()) {
                    c7920dM38598p = null;
                }
                if (c7920dM38598p != null) {
                    c7919cM34169m = c7920dM38598p.m34169m();
                } else {
                    c7919cM34169m = null;
                }
            }
            if (!Intrinsics.m34617b(c7919cM34169m, C0995o.f3133v)) {
                interfaceC1424t0 = null;
            }
            if (interfaceC1424t0 != null) {
                InterfaceC1434z.a aVarMo2237t = interfaceC1398g0.mo2237t();
                List listMo2278h2 = interfaceC1398g0.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
                InterfaceC1398g0 interfaceC1398g1 = (InterfaceC1398g0) aVarMo2237t.mo2241c(CollectionsKt.m34277b0(listMo2278h2, 1)).mo2245g(((InterfaceC0338B0) interfaceC1424t0.getType().mo1240J0().get(0)).getType()).build();
                C1851O c1851o = (C1851O) interfaceC1398g1;
                if (c1851o != null) {
                    c1851o.m7299f1(true);
                }
                return interfaceC1398g1;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: P0 */
    private final boolean m11779P0(InterfaceC1384Z interfaceC1384Z, Function1 function1) {
        if (AbstractC3034d.m11725a(interfaceC1384Z)) {
            return false;
        }
        InterfaceC1398g0 interfaceC1398g0M11786W0 = m11786W0(interfaceC1384Z, function1);
        InterfaceC1398g0 interfaceC1398g0M11787X0 = m11787X0(interfaceC1384Z, function1);
        if (interfaceC1398g0M11786W0 == null) {
            return false;
        }
        if (interfaceC1384Z.mo2276f0()) {
            return interfaceC1398g0M11787X0 != null && interfaceC1398g0M11787X0.mo241l() == interfaceC1398g0M11786W0.mo241l();
        }
        return true;
    }

    /* JADX INFO: renamed from: Q0 */
    private final boolean m11780Q0(InterfaceC1385a interfaceC1385a, InterfaceC1385a interfaceC1385a2) {
        C8504o.i.a aVarM36818c = C8504o.f32204f.m36805F(interfaceC1385a2, interfaceC1385a, true).m36818c();
        Intrinsics.checkNotNullExpressionValue(aVarM36818c, "getResult(...)");
        return aVarM36818c == C8504o.i.a.OVERRIDABLE && !C2566z.f9139a.m9992a(interfaceC1385a2, interfaceC1385a);
    }

    /* JADX INFO: renamed from: R0 */
    private final boolean m11781R0(InterfaceC1398g0 interfaceC1398g0) {
        AbstractC2539U.a aVar = AbstractC2539U.f9057a;
        C7922f name = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        C7922f c7922fM9879b = aVar.m9879b(name);
        if (c7922fM9879b == null) {
            return false;
        }
        Set setM11790b1 = m11790b1(c7922fM9879b);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM11790b1) {
            if (AbstractC2538T.m9858d((InterfaceC1398g0) obj)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        InterfaceC1398g0 interfaceC1398g0M11777N0 = m11777N0(interfaceC1398g0, c7922fM9879b);
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (m11782S0((InterfaceC1398g0) it.next(), interfaceC1398g0M11777N0)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: S0 */
    private final boolean m11782S0(InterfaceC1398g0 interfaceC1398g0, InterfaceC1434z interfaceC1434z) {
        if (C2546f.f9105o.m9934m(interfaceC1398g0)) {
            interfaceC1434z = interfaceC1434z.mo2263a();
        }
        Intrinsics.m34619d(interfaceC1434z);
        return m11780Q0(interfaceC1434z, interfaceC1398g0);
    }

    /* JADX INFO: renamed from: T0 */
    private final boolean m11783T0(InterfaceC1398g0 interfaceC1398g0) {
        InterfaceC1398g0 interfaceC1398g0M11778O0 = m11778O0(interfaceC1398g0);
        if (interfaceC1398g0M11778O0 == null) {
            return false;
        }
        C7922f name = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Set<InterfaceC1398g0> setM11790b1 = m11790b1(name);
        if (setM11790b1 != null && setM11790b1.isEmpty()) {
            return false;
        }
        for (InterfaceC1398g0 interfaceC1398g1 : setM11790b1) {
            if (interfaceC1398g1.isSuspend() && m11780Q0(interfaceC1398g0M11778O0, interfaceC1398g1)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U0 */
    public static final Map m11784U0(C3056z c3056z) {
        Collection collectionMo8306D = c3056z.f10927o.mo8306D();
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo8306D) {
            if (((InterfaceC4026n) obj).mo8343G()) {
                arrayList.add(obj);
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(arrayList, 10)), 16));
        for (Object obj2 : arrayList) {
            linkedHashMap.put(((InterfaceC4026n) obj2).getName(), obj2);
        }
        return linkedHashMap;
    }

    /* JADX INFO: renamed from: V0 */
    private final InterfaceC1398g0 m11785V0(InterfaceC1384Z interfaceC1384Z, String str, Function1 function1) {
        InterfaceC1398g0 interfaceC1398g0;
        C7922f c7922fM34180f = C7922f.m34180f(str);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(c7922fM34180f)).iterator();
        do {
            interfaceC1398g0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1398g0 interfaceC1398g1 = (InterfaceC1398g0) it.next();
            if (interfaceC1398g1.mo2278h().size() == 0) {
                InterfaceC0471e interfaceC0471e = InterfaceC0471e.f1558a;
                AbstractC0367S returnType = interfaceC1398g1.getReturnType();
                if (returnType == null ? false : interfaceC0471e.mo1862b(returnType, interfaceC1384Z.getType())) {
                    interfaceC1398g0 = interfaceC1398g1;
                }
            }
        } while (interfaceC1398g0 == null);
        return interfaceC1398g0;
    }

    /* JADX INFO: renamed from: W0 */
    private final InterfaceC1398g0 m11786W0(InterfaceC1384Z interfaceC1384Z, Function1 function1) {
        InterfaceC1386a0 getter = interfaceC1384Z.getGetter();
        InterfaceC1386a0 interfaceC1386a0 = getter != null ? (InterfaceC1386a0) AbstractC2538T.m9861g(getter) : null;
        String strM9954b = interfaceC1386a0 != null ? C2553m.f9116a.m9954b(interfaceC1386a0) : null;
        if (strM9954b != null && !AbstractC2538T.m9866l(mo11635R(), interfaceC1386a0)) {
            return m11785V0(interfaceC1384Z, strM9954b, function1);
        }
        String strM34183b = interfaceC1384Z.getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return m11785V0(interfaceC1384Z, C2527H.m9819b(strM34183b), function1);
    }

    /* JADX INFO: renamed from: X0 */
    private final InterfaceC1398g0 m11787X0(InterfaceC1384Z interfaceC1384Z, Function1 function1) {
        InterfaceC1398g0 interfaceC1398g0;
        AbstractC0367S returnType;
        String strM34183b = interfaceC1384Z.getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        C7922f c7922fM34180f = C7922f.m34180f(C2527H.m9822e(strM34183b));
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        Iterator it = ((Iterable) function1.invoke(c7922fM34180f)).iterator();
        do {
            interfaceC1398g0 = null;
            if (!it.hasNext()) {
                break;
            }
            InterfaceC1398g0 interfaceC1398g1 = (InterfaceC1398g0) it.next();
            if (interfaceC1398g1.mo2278h().size() == 1 && (returnType = interfaceC1398g1.getReturnType()) != null && AbstractC0989i.m3717D0(returnType)) {
                InterfaceC0471e interfaceC0471e = InterfaceC0471e.f1558a;
                List listMo2278h = interfaceC1398g1.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                if (interfaceC0471e.mo1863d(((InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h)).getType(), interfaceC1384Z.getType())) {
                    interfaceC1398g0 = interfaceC1398g1;
                }
            }
        } while (interfaceC1398g0 == null);
        return interfaceC1398g0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y0 */
    public static final Set m11788Y0(C2873k c2873k, C3056z c3056z) {
        return CollectionsKt.m34272Y0(c2873k.m11226a().m11213w().mo38800c(c3056z.mo11635R(), c2873k));
    }

    /* JADX INFO: renamed from: Z0 */
    private final AbstractC1425u m11789Z0(InterfaceC1393e interfaceC1393e) {
        AbstractC1425u visibility = interfaceC1393e.getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        if (!Intrinsics.m34617b(visibility, AbstractC2565y.f9136b)) {
            return visibility;
        }
        AbstractC1425u PROTECTED_AND_PACKAGE = AbstractC2565y.f9137c;
        Intrinsics.checkNotNullExpressionValue(PROTECTED_AND_PACKAGE, "PROTECTED_AND_PACKAGE");
        return PROTECTED_AND_PACKAGE;
    }

    /* JADX INFO: renamed from: b1 */
    private final Set m11790b1(C7922f c7922f) {
        Collection collectionM11766C0 = m11766C0();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionM11766C0.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(linkedHashSet, ((AbstractC0367S) it.next()).mo1249p().mo257c(c7922f, EnumC2380d.WHEN_GET_SUPER_MEMBERS));
        }
        return linkedHashSet;
    }

    /* JADX INFO: renamed from: d1 */
    private final Set m11791d1(C7922f c7922f) {
        Collection collectionM11766C0 = m11766C0();
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionM11766C0.iterator();
        while (it.hasNext()) {
            Collection collectionMo256a = ((AbstractC0367S) it.next()).mo1249p().mo256a(c7922f, EnumC2380d.WHEN_GET_SUPER_MEMBERS);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(collectionMo256a, 10));
            Iterator it2 = collectionMo256a.iterator();
            while (it2.hasNext()) {
                arrayList2.add((InterfaceC1384Z) it2.next());
            }
            CollectionsKt.m34543C(arrayList, arrayList2);
        }
        return CollectionsKt.m34272Y0(arrayList);
    }

    /* JADX INFO: renamed from: e1 */
    private final boolean m11792e1(InterfaceC1398g0 interfaceC1398g0, InterfaceC1434z interfaceC1434z) {
        String strM25627c = AbstractC6049C.m25627c(interfaceC1398g0, false, false, 2, null);
        InterfaceC1434z interfaceC1434zMo2263a = interfaceC1434z.mo2263a();
        Intrinsics.checkNotNullExpressionValue(interfaceC1434zMo2263a, "getOriginal(...)");
        return Intrinsics.m34617b(strM25627c, AbstractC6049C.m25627c(interfaceC1434zMo2263a, false, false, 2, null)) && !m11780Q0(interfaceC1398g0, interfaceC1434z);
    }

    /* JADX INFO: renamed from: f1 */
    private final boolean m11793f1(InterfaceC1398g0 interfaceC1398g0) {
        C7922f name = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        List listM9845a = AbstractC2533N.m9845a(name);
        if (listM9845a == null || !listM9845a.isEmpty()) {
            Iterator it = listM9845a.iterator();
            while (it.hasNext()) {
                Set<InterfaceC1384Z> setM11791d1 = m11791d1((C7922f) it.next());
                if (setM11791d1 == null || !setM11791d1.isEmpty()) {
                    for (InterfaceC1384Z interfaceC1384Z : setM11791d1) {
                        if (m11779P0(interfaceC1384Z, new C3052v(interfaceC1398g0, this))) {
                            if (!interfaceC1384Z.mo2276f0()) {
                                String strM34183b = interfaceC1398g0.getName().m34183b();
                                Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
                                if (!C2527H.m9821d(strM34183b)) {
                                }
                            }
                            return false;
                        }
                    }
                }
            }
        }
        return (m11781R0(interfaceC1398g0) || m11818s1(interfaceC1398g0) || m11783T0(interfaceC1398g0)) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g1 */
    public static final Collection m11795g1(InterfaceC1398g0 interfaceC1398g0, C3056z c3056z, C7922f accessorName) {
        Intrinsics.checkNotNullParameter(accessorName, "accessorName");
        return Intrinsics.m34617b(interfaceC1398g0.getName(), accessorName) ? CollectionsKt.m34519e(interfaceC1398g0) : CollectionsKt.m34245C0(c3056z.m11814q1(accessorName), c3056z.m11816r1(accessorName));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public static final Set m11797h1(C3056z c3056z) {
        return CollectionsKt.m34272Y0(c3056z.f10927o.mo8310K());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i1 */
    public static final InterfaceC1393e m11799i1(C3056z c3056z, C2873k c2873k, C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (((Set) c3056z.f10930r.invoke()).contains(name)) {
            InterfaceC2561u interfaceC2561uM11194d = c2873k.m11226a().m11194d();
            C7918b c7918bM38596n = AbstractC9005e.m38596n(c3056z.mo11635R());
            Intrinsics.m34619d(c7918bM38596n);
            InterfaceC4019g interfaceC4019gMo8075a = interfaceC2561uM11194d.mo8075a(new InterfaceC2561u.a(c7918bM38596n.m34137d(name), null, c3056z.f10927o, 2, null));
            if (interfaceC4019gMo8075a == null) {
                return null;
            }
            C3044n c3044n = new C3044n(c2873k, c3056z.mo11635R(), interfaceC4019gMo8075a, null, 8, null);
            c2873k.m11226a().m11195e().mo9971a(c3044n);
            return c3044n;
        }
        if (!((Set) c3056z.f10931s.invoke()).contains(name)) {
            InterfaceC4026n interfaceC4026n = (InterfaceC4026n) ((Map) c3056z.f10932t.invoke()).get(name);
            if (interfaceC4026n == null) {
                return null;
            }
            return C1877q.m7262J0(c2873k.m11230e(), c3056z.mo11635R(), name, c2873k.m11230e().mo767d(new C3055y(c3056z)), AbstractC2870h.m11221a(c2873k, interfaceC4026n), c2873k.m11226a().m11210t().mo8099a(interfaceC4026n));
        }
        List listC = CollectionsKt.m34517c();
        c2873k.m11226a().m11213w().mo38805h(c3056z.mo11635R(), name, listC, c2873k);
        List listA = CollectionsKt.m34515a(listC);
        int size = listA.size();
        if (size == 0) {
            return null;
        }
        if (size == 1) {
            return (InterfaceC1393e) CollectionsKt.m34248F0(listA);
        }
        throw new IllegalStateException(("Multiple classes with same name are generated: " + listA).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final Set m11801j1(C3056z c3056z) {
        return AbstractC7953V.m34372m(c3056z.mo292b(), c3056z.mo293d());
    }

    /* JADX INFO: renamed from: k1 */
    private final InterfaceC1398g0 m11803k1(InterfaceC1398g0 interfaceC1398g0, Function1 function1, Collection collection) {
        InterfaceC1398g0 interfaceC1398g0M11772I0;
        InterfaceC1434z interfaceC1434zM9938l = C2549i.m9938l(interfaceC1398g0);
        if (interfaceC1434zM9938l != null && (interfaceC1398g0M11772I0 = m11772I0(interfaceC1434zM9938l, function1)) != null) {
            if (!m11793f1(interfaceC1398g0M11772I0)) {
                interfaceC1398g0M11772I0 = null;
            }
            if (interfaceC1398g0M11772I0 != null) {
                return m11771H0(interfaceC1398g0M11772I0, interfaceC1434zM9938l, collection);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: l1 */
    private final InterfaceC1398g0 m11805l1(InterfaceC1398g0 interfaceC1398g0, Function1 function1, C7922f c7922f, Collection collection) {
        InterfaceC1398g0 interfaceC1398g1 = (InterfaceC1398g0) AbstractC2538T.m9861g(interfaceC1398g0);
        if (interfaceC1398g1 == null) {
            return null;
        }
        String strM9859e = AbstractC2538T.m9859e(interfaceC1398g1);
        Intrinsics.m34619d(strM9859e);
        C7922f c7922fM34180f = C7922f.m34180f(strM9859e);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        Iterator it = ((Collection) function1.invoke(c7922fM34180f)).iterator();
        while (it.hasNext()) {
            InterfaceC1398g0 interfaceC1398g0M11777N0 = m11777N0((InterfaceC1398g0) it.next(), c7922f);
            if (m11782S0(interfaceC1398g1, interfaceC1398g0M11777N0)) {
                return m11771H0(interfaceC1398g0M11777N0, interfaceC1398g1, collection);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m1 */
    private final InterfaceC1398g0 m11807m1(InterfaceC1398g0 interfaceC1398g0, Function1 function1) {
        if (!interfaceC1398g0.isSuspend()) {
            return null;
        }
        C7922f name = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Iterator it = ((Iterable) function1.invoke(name)).iterator();
        while (it.hasNext()) {
            InterfaceC1398g0 interfaceC1398g0M11778O0 = m11778O0((InterfaceC1398g0) it.next());
            if (interfaceC1398g0M11778O0 == null || !m11780Q0(interfaceC1398g0M11778O0, interfaceC1398g0)) {
                interfaceC1398g0M11778O0 = null;
            }
            if (interfaceC1398g0M11778O0 != null) {
                return interfaceC1398g0M11778O0;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: o1 */
    private final C2768b m11810o1(InterfaceC4023k interfaceC4023k) {
        InterfaceC1393e interfaceC1393eMo11635R = mo11635R();
        C2768b c2768bM10740r1 = C2768b.m10740r1(interfaceC1393eMo11635R, AbstractC2870h.m11221a(m11680L(), interfaceC4023k), false, m11680L().m11226a().m11210t().mo8099a(interfaceC4023k));
        Intrinsics.checkNotNullExpressionValue(c2768bM10740r1, "createJavaConstructor(...)");
        C2873k c2873kM11185h = AbstractC2865c.m11185h(m11680L(), c2768bM10740r1, interfaceC4023k, interfaceC1393eMo11635R.mo243u().size());
        AbstractC3022U.b bVarM11687d0 = m11687d0(c2873kM11185h, c2768bM10740r1, interfaceC4023k.mo8340h());
        List listMo243u = interfaceC1393eMo11635R.mo243u();
        Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
        List typeParameters = interfaceC4023k.getTypeParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC1410m0 interfaceC1410m0Mo11235a = c2873kM11185h.m11231f().mo11235a((InterfaceC4037y) it.next());
            Intrinsics.m34619d(interfaceC1410m0Mo11235a);
            arrayList.add(interfaceC1410m0Mo11235a);
        }
        c2768bM10740r1.m7251p1(bVarM11687d0.m11696a(), AbstractC2540V.m9899d(interfaceC4023k.getVisibility()), CollectionsKt.m34245C0(listMo243u, arrayList));
        c2768bM10740r1.mo7293W0(false);
        c2768bM10740r1.mo7294X0(bVarM11687d0.m11697b());
        c2768bM10740r1.m7298e1(interfaceC1393eMo11635R.mo180s());
        c2873kM11185h.m11226a().m11198h().mo10635e(interfaceC4023k, c2768bM10740r1);
        return c2768bM10740r1;
    }

    /* JADX INFO: renamed from: p1 */
    private final C2771e m11812p1(InterfaceC4035w interfaceC4035w) {
        C2771e c2771eM10745n1 = C2771e.m10745n1(mo11635R(), AbstractC2870h.m11221a(m11680L(), interfaceC4035w), interfaceC4035w.getName(), m11680L().m11226a().m11210t().mo8099a(interfaceC4035w), true);
        Intrinsics.checkNotNullExpressionValue(c2771eM10745n1, "createJavaMethod(...)");
        c2771eM10745n1.mo7181m1(null, mo11682O(), CollectionsKt.m34527m(), CollectionsKt.m34527m(), CollectionsKt.m34527m(), m11680L().m11232g().m12325p(interfaceC4035w.getType(), AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 6, null)), EnumC1364E.f4558a.m5165a(false, false, true), AbstractC1423t.f4623e, null);
        c2771eM10745n1.m10749q1(false, false);
        m11680L().m11226a().m11198h().mo10631a(interfaceC4035w, c2771eM10745n1);
        return c2771eM10745n1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q1 */
    public final Collection m11814q1(C7922f c7922f) {
        Collection collectionMo11718b = ((InterfaceC3032c) m11681N().invoke()).mo11718b(c7922f);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo11718b, 10));
        Iterator it = collectionMo11718b.iterator();
        while (it.hasNext()) {
            arrayList.add(m11686Z((InterfaceC4030r) it.next()));
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r1 */
    public final Collection m11816r1(C7922f c7922f) {
        Set setM11790b1 = m11790b1(c7922f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : setM11790b1) {
            InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) obj;
            if (!AbstractC2538T.m9858d(interfaceC1398g0) && C2549i.m9938l(interfaceC1398g0) == null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: s0 */
    private final void m11817s0(List list, InterfaceC1407l interfaceC1407l, int i10, InterfaceC4030r interfaceC4030r, AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2) {
        InterfaceC1548h interfaceC1548hM5836b = InterfaceC1548h.f5150g.m5836b();
        C7922f name = interfaceC4030r.getName();
        AbstractC0367S abstractC0367SM1353n = AbstractC0354J0.m1353n(abstractC0367S);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1353n, "makeNotNullable(...)");
        list.add(new C1857V(interfaceC1407l, null, i10, interfaceC1548hM5836b, name, abstractC0367SM1353n, interfaceC4030r.mo8350L(), false, false, abstractC0367S2 != null ? AbstractC0354J0.m1353n(abstractC0367S2) : null, m11680L().m11226a().m11210t().mo8099a(interfaceC4030r)));
    }

    /* JADX INFO: renamed from: s1 */
    private final boolean m11818s1(InterfaceC1398g0 interfaceC1398g0) {
        C2549i c2549i = C2549i.f9108o;
        C7922f name = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        if (!c2549i.m9942n(name)) {
            return false;
        }
        C7922f name2 = interfaceC1398g0.getName();
        Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
        Set setM11790b1 = m11790b1(name2);
        ArrayList arrayList = new ArrayList();
        Iterator it = setM11790b1.iterator();
        while (it.hasNext()) {
            InterfaceC1434z interfaceC1434zM9938l = C2549i.m9938l((InterfaceC1398g0) it.next());
            if (interfaceC1434zM9938l != null) {
                arrayList.add(interfaceC1434zM9938l);
            }
        }
        if (arrayList.isEmpty()) {
            return false;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            if (m11792e1(interfaceC1398g0, (InterfaceC1434z) it2.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: t0 */
    private final void m11819t0(Collection collection, C7922f c7922f, Collection collection2, boolean z10) {
        Collection<InterfaceC1398g0> collectionM10606d = AbstractC2723a.m10606d(c7922f, collection2, collection, mo11635R(), m11680L().m11226a().m11193c(), m11680L().m11226a().m11201k().mo1900a());
        Intrinsics.checkNotNullExpressionValue(collectionM10606d, "resolveOverridesForNonStaticMembers(...)");
        if (!z10) {
            collection.addAll(collectionM10606d);
            return;
        }
        List listC0 = CollectionsKt.m34245C0(collection, collectionM10606d);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionM10606d, 10));
        for (InterfaceC1398g0 interfaceC1398g0M11771H0 : collectionM10606d) {
            InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) AbstractC2538T.m9864j(interfaceC1398g0M11771H0);
            if (interfaceC1398g0 == null) {
                Intrinsics.m34619d(interfaceC1398g0M11771H0);
            } else {
                Intrinsics.m34619d(interfaceC1398g0M11771H0);
                interfaceC1398g0M11771H0 = m11771H0(interfaceC1398g0M11771H0, interfaceC1398g0, listC0);
            }
            arrayList.add(interfaceC1398g0M11771H0);
        }
        collection.addAll(arrayList);
    }

    /* JADX INFO: renamed from: u0 */
    private final void m11820u0(C7922f c7922f, Collection collection, Collection collection2, Collection collection3, Function1 function1) {
        Iterator it = collection2.iterator();
        while (it.hasNext()) {
            InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) it.next();
            AbstractC1559a.m5851a(collection3, m11805l1(interfaceC1398g0, function1, c7922f, collection));
            AbstractC1559a.m5851a(collection3, m11803k1(interfaceC1398g0, function1, collection));
            AbstractC1559a.m5851a(collection3, m11807m1(interfaceC1398g0, function1));
        }
    }

    /* JADX INFO: renamed from: v0 */
    private final void m11821v0(Set set, Collection collection, Set set2, Function1 function1) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC1384Z interfaceC1384Z = (InterfaceC1384Z) it.next();
            C2772f c2772fM11773J0 = m11773J0(interfaceC1384Z, function1);
            if (c2772fM11773J0 != null) {
                collection.add(c2772fM11773J0);
                if (set2 != null) {
                    set2.add(interfaceC1384Z);
                    return;
                }
                return;
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    private final void m11822w0(C7922f c7922f, Collection collection) {
        InterfaceC4030r interfaceC4030r = (InterfaceC4030r) CollectionsKt.m34249G0(((InterfaceC3032c) m11681N().invoke()).mo11718b(c7922f));
        if (interfaceC4030r == null) {
            return;
        }
        collection.add(m11775L0(this, interfaceC4030r, null, EnumC1364E.FINAL, 2, null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public static final boolean m11823z0(InterfaceC4029q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return !it.mo8321k();
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: B */
    protected void mo11633B(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        Set setM11790b1 = m11790b1(name);
        if (!AbstractC2539U.f9057a.m9888k(name) && !C2549i.f9108o.m9942n(name)) {
            if (setM11790b1 == null || !setM11790b1.isEmpty()) {
                Iterator it = setM11790b1.iterator();
                while (true) {
                    if (it.hasNext()) {
                        if (((InterfaceC1434z) it.next()).isSuspend()) {
                        }
                    }
                }
            }
            ArrayList arrayList = new ArrayList();
            for (Object obj : setM11790b1) {
                if (m11793f1((InterfaceC1398g0) obj)) {
                    arrayList.add(obj);
                }
            }
            m11819t0(result, name, arrayList, false);
            return;
        }
        C1569k c1569kM5894a = C1569k.f5256c.m5894a();
        Collection collectionM10606d = AbstractC2723a.m10606d(name, setM11790b1, CollectionsKt.m34527m(), mo11635R(), InterfaceC9462w.f35426a, m11680L().m11226a().m11201k().mo1900a());
        Intrinsics.checkNotNullExpressionValue(collectionM10606d, "resolveOverridesForNonStaticMembers(...)");
        m11820u0(name, result, collectionM10606d, result, new a(this));
        m11820u0(name, result, collectionM10606d, c1569kM5894a, new b(this));
        ArrayList arrayList2 = new ArrayList();
        for (Object obj2 : setM11790b1) {
            if (m11793f1((InterfaceC1398g0) obj2)) {
                arrayList2.add(obj2);
            }
        }
        m11819t0(result, name, CollectionsKt.m34245C0(arrayList2, c1569kM5894a), true);
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: C */
    protected void mo11678C(C7922f name, Collection result) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        if (this.f10927o.mo8325s()) {
            m11822w0(name, result);
        }
        Set setM11791d1 = m11791d1(name);
        if (setM11791d1.isEmpty()) {
            return;
        }
        C1569k.b bVar = C1569k.f5256c;
        C1569k c1569kM5894a = bVar.m5894a();
        C1569k c1569kM5894a2 = bVar.m5894a();
        m11821v0(setM11791d1, result, c1569kM5894a, new C3053w(this));
        m11821v0(AbstractC7953V.m34370k(setM11791d1, c1569kM5894a), c1569kM5894a2, null, new C3054x(this));
        Collection collectionM10606d = AbstractC2723a.m10606d(name, AbstractC7953V.m34372m(setM11791d1, c1569kM5894a2), result, mo11635R(), m11680L().m11226a().m11193c(), m11680L().m11226a().m11201k().mo1900a());
        Intrinsics.checkNotNullExpressionValue(collectionM10606d, "resolveOverridesForNonStaticMembers(...)");
        result.addAll(collectionM10606d);
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: D */
    protected Set mo11634D(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        if (this.f10927o.mo8325s()) {
            return mo292b();
        }
        LinkedHashSet linkedHashSet = new LinkedHashSet(((InterfaceC3032c) m11681N().invoke()).mo11721e());
        Collection collectionMo1399p = mo11635R().mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        Iterator it = collectionMo1399p.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(linkedHashSet, ((AbstractC0367S) it.next()).mo1249p().mo293d());
        }
        return linkedHashSet;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: O */
    protected InterfaceC1390c0 mo11682O() {
        return AbstractC8498i.m36738l(mo11635R());
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: V */
    protected boolean mo11684V(C2771e c2771e) {
        Intrinsics.checkNotNullParameter(c2771e, "<this>");
        if (this.f10927o.mo8325s()) {
            return false;
        }
        return m11793f1(c2771e);
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: Y */
    protected AbstractC3022U.a mo11685Y(InterfaceC4030r method, List methodTypeParameters, AbstractC0367S returnType, List valueParameters) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(methodTypeParameters, "methodTypeParameters");
        Intrinsics.checkNotNullParameter(returnType, "returnType");
        Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
        InterfaceC2737o.b bVarMo10641a = m11680L().m11226a().m11209s().mo10641a(method, mo11635R(), returnType, null, valueParameters, methodTypeParameters);
        Intrinsics.checkNotNullExpressionValue(bVarMo10641a, "resolvePropagatedSignature(...)");
        AbstractC0367S abstractC0367SM10647d = bVarMo10641a.m10647d();
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM10647d, "getReturnType(...)");
        AbstractC0367S abstractC0367SM10646c = bVarMo10641a.m10646c();
        List listM10649f = bVarMo10641a.m10649f();
        Intrinsics.checkNotNullExpressionValue(listM10649f, "getValueParameters(...)");
        List listM10648e = bVarMo10641a.m10648e();
        Intrinsics.checkNotNullExpressionValue(listM10648e, "getTypeParameters(...)");
        boolean zM10650g = bVarMo10641a.m10650g();
        List listM10645b = bVarMo10641a.m10645b();
        Intrinsics.checkNotNullExpressionValue(listM10645b, "getErrors(...)");
        return new AbstractC3022U.a(abstractC0367SM10647d, abstractC0367SM10646c, listM10649f, listM10648e, zM10650g, listM10645b);
    }

    @Override // p297Y8.AbstractC3022U, p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11826n1(name, location);
        return super.mo256a(name, location);
    }

    /* JADX INFO: renamed from: a1 */
    public final InterfaceC0200i m11824a1() {
        return this.f10929q;
    }

    @Override // p297Y8.AbstractC3022U, p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11826n1(name, location);
        return super.mo257c(name, location);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: c1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo11635R() {
        return this.f10926n;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        InterfaceC0199h interfaceC0199h;
        InterfaceC1393e interfaceC1393e;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        m11826n1(name, location);
        C3056z c3056z = (C3056z) m11683Q();
        return (c3056z == null || (interfaceC0199h = c3056z.f10933u) == null || (interfaceC1393e = (InterfaceC1393e) interfaceC0199h.invoke(name)) == null) ? (InterfaceC1399h) this.f10933u.invoke(name) : interfaceC1393e;
    }

    /* JADX INFO: renamed from: n1 */
    public void m11826n1(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        AbstractC2320a.m9100a(m11680L().m11226a().m11202l(), location, mo11635R(), name);
    }

    @Override // p297Y8.AbstractC3022U
    public String toString() {
        return "Lazy Java member scope for " + this.f10927o.mo8319d();
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: v */
    protected Set mo11639v(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return AbstractC7953V.m34372m((Set) this.f10930r.invoke(), ((Map) this.f10932t.invoke()).keySet());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: x0, reason: merged with bridge method [inline-methods] */
    public LinkedHashSet mo11640x(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Collection collectionMo1399p = mo11635R().mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Iterator it = collectionMo1399p.iterator();
        while (it.hasNext()) {
            CollectionsKt.m34543C(linkedHashSet, ((AbstractC0367S) it.next()).mo1249p().mo292b());
        }
        linkedHashSet.addAll(((InterfaceC3032c) m11681N().invoke()).mo11717a());
        linkedHashSet.addAll(((InterfaceC3032c) m11681N().invoke()).mo11720d());
        linkedHashSet.addAll(mo11639v(kindFilter, function1));
        linkedHashSet.addAll(m11680L().m11226a().m11213w().mo38798a(mo11635R(), m11680L()));
        return linkedHashSet;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: y */
    protected void mo11689y(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        if (this.f10927o.mo8326u() && ((InterfaceC3032c) m11681N().invoke()).mo11722f(name) != null) {
            if (result.isEmpty()) {
                InterfaceC4035w interfaceC4035wMo11722f = ((InterfaceC3032c) m11681N().invoke()).mo11722f(name);
                Intrinsics.m34619d(interfaceC4035wMo11722f);
                result.add(m11812p1(interfaceC4035wMo11722f));
            } else {
                Iterator it = result.iterator();
                while (it.hasNext()) {
                    if (((InterfaceC1398g0) it.next()).mo2278h().isEmpty()) {
                    }
                }
                InterfaceC4035w interfaceC4035wMo11722f2 = ((InterfaceC3032c) m11681N().invoke()).mo11722f(name);
                Intrinsics.m34619d(interfaceC4035wMo11722f2);
                result.add(m11812p1(interfaceC4035wMo11722f2));
            }
        }
        m11680L().m11226a().m11213w().mo38799b(mo11635R(), name, result, m11680L());
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: y0, reason: merged with bridge method [inline-methods] */
    public C3030b mo11641z() {
        return new C3030b(this.f10927o, C3051u.f10920a);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3056z(C2873k c10, InterfaceC1393e ownerDescriptor, InterfaceC4019g jClass, boolean z10, C3056z c3056z) {
        super(c10, c3056z);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f10926n = ownerDescriptor;
        this.f10927o = jClass;
        this.f10928p = z10;
        this.f10929q = c10.m11230e().mo767d(new C3046p(this, c10));
        this.f10930r = c10.m11230e().mo767d(new C3047q(this));
        this.f10931s = c10.m11230e().mo767d(new C3048r(c10, this));
        this.f10932t = c10.m11230e().mo767d(new C3049s(this));
        this.f10933u = c10.m11230e().mo772i(new C3050t(this, c10));
    }
}
