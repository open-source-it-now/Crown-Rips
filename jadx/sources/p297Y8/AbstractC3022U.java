package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0201j;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.EnumC0352I0;
import p105I8.AbstractC0989i;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1426u0;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p154M9.AbstractC1559a;
import p177O8.C1847K;
import p177O8.C1857V;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p249U8.AbstractC2540V;
import p273W8.C2771e;
import p273W8.C2772f;
import p285X8.AbstractC2865c;
import p285X8.AbstractC2870h;
import p285X8.C2873k;
import p309Z8.AbstractC3160b;
import p309Z8.C3159a;
import p336b9.InterfaceC4010B;
import p336b9.InterfaceC4018f;
import p336b9.InterfaceC4026n;
import p336b9.InterfaceC4030r;
import p336b9.InterfaceC4036x;
import p336b9.InterfaceC4037y;
import p359d9.AbstractC6049C;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p498o9.AbstractC8497h;
import p498o9.AbstractC8498i;
import p498o9.AbstractC8507r;
import p525q9.AbstractC8814g;
import p586v9.AbstractC9254c;
import p586v9.AbstractC9263l;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Y8.U */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC3022U extends AbstractC9263l {

    /* JADX INFO: renamed from: m */
    static final /* synthetic */ InterfaceC8071k[] f10830m = {C8010F.m34605h(new C8042x(AbstractC3022U.class, "functionNamesLazy", "getFunctionNamesLazy()Ljava/util/Set;", 0)), C8010F.m34605h(new C8042x(AbstractC3022U.class, "propertyNamesLazy", "getPropertyNamesLazy()Ljava/util/Set;", 0)), C8010F.m34605h(new C8042x(AbstractC3022U.class, "classNamesLazy", "getClassNamesLazy()Ljava/util/Set;", 0))};

    /* JADX INFO: renamed from: b */
    private final C2873k f10831b;

    /* JADX INFO: renamed from: c */
    private final AbstractC3022U f10832c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0200i f10833d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f10834e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0198g f10835f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0199h f10836g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0198g f10837h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC0200i f10838i;

    /* JADX INFO: renamed from: j */
    private final InterfaceC0200i f10839j;

    /* JADX INFO: renamed from: k */
    private final InterfaceC0200i f10840k;

    /* JADX INFO: renamed from: l */
    private final InterfaceC0198g f10841l;

    /* JADX INFO: renamed from: Y8.U$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static final class a {

        /* JADX INFO: renamed from: a */
        private final AbstractC0367S f10842a;

        /* JADX INFO: renamed from: b */
        private final AbstractC0367S f10843b;

        /* JADX INFO: renamed from: c */
        private final List f10844c;

        /* JADX INFO: renamed from: d */
        private final List f10845d;

        /* JADX INFO: renamed from: e */
        private final boolean f10846e;

        /* JADX INFO: renamed from: f */
        private final List f10847f;

        public a(AbstractC0367S returnType, AbstractC0367S abstractC0367S, List valueParameters, List typeParameters, boolean z10, List errors) {
            Intrinsics.checkNotNullParameter(returnType, "returnType");
            Intrinsics.checkNotNullParameter(valueParameters, "valueParameters");
            Intrinsics.checkNotNullParameter(typeParameters, "typeParameters");
            Intrinsics.checkNotNullParameter(errors, "errors");
            this.f10842a = returnType;
            this.f10843b = abstractC0367S;
            this.f10844c = valueParameters;
            this.f10845d = typeParameters;
            this.f10846e = z10;
            this.f10847f = errors;
        }

        /* JADX INFO: renamed from: a */
        public final List m11690a() {
            return this.f10847f;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m11691b() {
            return this.f10846e;
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC0367S m11692c() {
            return this.f10843b;
        }

        /* JADX INFO: renamed from: d */
        public final AbstractC0367S m11693d() {
            return this.f10842a;
        }

        /* JADX INFO: renamed from: e */
        public final List m11694e() {
            return this.f10845d;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.m34617b(this.f10842a, aVar.f10842a) && Intrinsics.m34617b(this.f10843b, aVar.f10843b) && Intrinsics.m34617b(this.f10844c, aVar.f10844c) && Intrinsics.m34617b(this.f10845d, aVar.f10845d) && this.f10846e == aVar.f10846e && Intrinsics.m34617b(this.f10847f, aVar.f10847f);
        }

        /* JADX INFO: renamed from: f */
        public final List m11695f() {
            return this.f10844c;
        }

        public int hashCode() {
            int iHashCode = this.f10842a.hashCode() * 31;
            AbstractC0367S abstractC0367S = this.f10843b;
            return ((((((((iHashCode + (abstractC0367S == null ? 0 : abstractC0367S.hashCode())) * 31) + this.f10844c.hashCode()) * 31) + this.f10845d.hashCode()) * 31) + Boolean.hashCode(this.f10846e)) * 31) + this.f10847f.hashCode();
        }

        public String toString() {
            return "MethodSignatureData(returnType=" + this.f10842a + ", receiverType=" + this.f10843b + ", valueParameters=" + this.f10844c + ", typeParameters=" + this.f10845d + ", hasStableParameterNames=" + this.f10846e + ", errors=" + this.f10847f + ')';
        }
    }

    /* JADX INFO: renamed from: Y8.U$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected static final class b {

        /* JADX INFO: renamed from: a */
        private final List f10848a;

        /* JADX INFO: renamed from: b */
        private final boolean f10849b;

        public b(List descriptors, boolean z10) {
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            this.f10848a = descriptors;
            this.f10849b = z10;
        }

        /* JADX INFO: renamed from: a */
        public final List m11696a() {
            return this.f10848a;
        }

        /* JADX INFO: renamed from: b */
        public final boolean m11697b() {
            return this.f10849b;
        }
    }

    public /* synthetic */ AbstractC3022U(C2873k c2873k, AbstractC3022U abstractC3022U, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(c2873k, (i10 & 2) != 0 ? null : abstractC3022U);
    }

    /* JADX INFO: renamed from: E */
    private final C1847K m11645E(InterfaceC4026n interfaceC4026n) {
        C2772f c2772fM10752d1 = C2772f.m10752d1(mo11635R(), AbstractC2870h.m11221a(this.f10831b, interfaceC4026n), EnumC1364E.FINAL, AbstractC2540V.m9899d(interfaceC4026n.getVisibility()), !interfaceC4026n.isFinal(), interfaceC4026n.getName(), this.f10831b.m11226a().m11210t().mo8099a(interfaceC4026n), m11655U(interfaceC4026n));
        Intrinsics.checkNotNullExpressionValue(c2772fM10752d1, "create(...)");
        return c2772fM10752d1;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final InterfaceC1384Z m11646F(AbstractC3022U abstractC3022U, C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC3022U abstractC3022U2 = abstractC3022U.f10832c;
        if (abstractC3022U2 != null) {
            return (InterfaceC1384Z) abstractC3022U2.f10836g.invoke(name);
        }
        InterfaceC4026n interfaceC4026nMo11719c = ((InterfaceC3032c) abstractC3022U.f10834e.invoke()).mo11719c(name);
        if (interfaceC4026nMo11719c == null || interfaceC4026nMo11719c.mo8343G()) {
            return null;
        }
        return abstractC3022U.m11658a0(interfaceC4026nMo11719c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final Collection m11647G(AbstractC3022U abstractC3022U, C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        AbstractC3022U abstractC3022U2 = abstractC3022U.f10832c;
        if (abstractC3022U2 != null) {
            return (Collection) abstractC3022U2.f10835f.invoke(name);
        }
        ArrayList arrayList = new ArrayList();
        for (InterfaceC4030r interfaceC4030r : ((InterfaceC3032c) abstractC3022U.f10834e.invoke()).mo11718b(name)) {
            C2771e c2771eM11686Z = abstractC3022U.m11686Z(interfaceC4030r);
            if (abstractC3022U.mo11684V(c2771eM11686Z)) {
                abstractC3022U.f10831b.m11226a().m11198h().mo10631a(interfaceC4030r, c2771eM11686Z);
                arrayList.add(c2771eM11686Z);
            }
        }
        abstractC3022U.mo11689y(arrayList, name);
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public static final InterfaceC3032c m11648H(AbstractC3022U abstractC3022U) {
        return abstractC3022U.mo11641z();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final Set m11649I(AbstractC3022U abstractC3022U) {
        return abstractC3022U.mo11640x(C9255d.f34804v, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public static final Collection m11650J(AbstractC3022U abstractC3022U, C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        LinkedHashSet linkedHashSet = new LinkedHashSet((Collection) abstractC3022U.f10835f.invoke(name));
        abstractC3022U.m11661e0(linkedHashSet);
        abstractC3022U.mo11633B(linkedHashSet, name);
        return CollectionsKt.m34262T0(abstractC3022U.f10831b.m11226a().m11208r().m18674p(abstractC3022U.f10831b, linkedHashSet));
    }

    /* JADX INFO: renamed from: M */
    private final Set m11651M() {
        return (Set) AbstractC0204m.m808a(this.f10840k, this, f10830m[2]);
    }

    /* JADX INFO: renamed from: P */
    private final Set m11652P() {
        return (Set) AbstractC0204m.m808a(this.f10838i, this, f10830m[0]);
    }

    /* JADX INFO: renamed from: S */
    private final Set m11653S() {
        return (Set) AbstractC0204m.m808a(this.f10839j, this, f10830m[1]);
    }

    /* JADX INFO: renamed from: T */
    private final AbstractC0367S m11654T(InterfaceC4026n interfaceC4026n) {
        AbstractC0367S abstractC0367SM12325p = this.f10831b.m11232g().m12325p(interfaceC4026n.getType(), AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 7, null));
        if ((!AbstractC0989i.m3748t0(abstractC0367SM12325p) && !AbstractC0989i.m3751w0(abstractC0367SM12325p)) || !m11655U(interfaceC4026n) || !interfaceC4026n.mo8344O()) {
            return abstractC0367SM12325p;
        }
        AbstractC0367S abstractC0367SM1353n = AbstractC0354J0.m1353n(abstractC0367SM12325p);
        Intrinsics.checkNotNullExpressionValue(abstractC0367SM1353n, "makeNotNullable(...)");
        return abstractC0367SM1353n;
    }

    /* JADX INFO: renamed from: U */
    private final boolean m11655U(InterfaceC4026n interfaceC4026n) {
        return interfaceC4026n.isFinal() && interfaceC4026n.mo8321k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public static final List m11656W(AbstractC3022U abstractC3022U, C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        ArrayList arrayList = new ArrayList();
        AbstractC1559a.m5851a(arrayList, abstractC3022U.f10836g.invoke(name));
        abstractC3022U.mo11678C(name, arrayList);
        return AbstractC8498i.m36746t(abstractC3022U.mo11635R()) ? CollectionsKt.m34262T0(arrayList) : CollectionsKt.m34262T0(abstractC3022U.f10831b.m11226a().m11208r().m18674p(abstractC3022U.f10831b, arrayList));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final Set m11657X(AbstractC3022U abstractC3022U) {
        return abstractC3022U.mo11634D(C9255d.f34805w, null);
    }

    /* JADX INFO: renamed from: a0 */
    private final InterfaceC1384Z m11658a0(InterfaceC4026n interfaceC4026n) {
        C8009E c8009e = new C8009E();
        C1847K c1847kM11645E = m11645E(interfaceC4026n);
        c8009e.f30725a = c1847kM11645E;
        c1847kM11645E.m7137T0(null, null, null, null);
        ((C1847K) c8009e.f30725a).m7142Z0(m11654T(interfaceC4026n), CollectionsKt.m34527m(), mo11682O(), null, CollectionsKt.m34527m());
        InterfaceC1409m interfaceC1409mMo11635R = mo11635R();
        InterfaceC1393e interfaceC1393e = interfaceC1409mMo11635R instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mMo11635R : null;
        if (interfaceC1393e != null) {
            c8009e.f30725a = this.f10831b.m11226a().m11213w().mo38803f(interfaceC1393e, (C1847K) c8009e.f30725a, this.f10831b);
        }
        Object obj = c8009e.f30725a;
        if (AbstractC8498i.m36724K((InterfaceC1426u0) obj, ((C1847K) obj).getType())) {
            ((C1847K) c8009e.f30725a).m7217J0(new C3011I(this, interfaceC4026n, c8009e));
        }
        this.f10831b.m11226a().m11198h().mo10633c(interfaceC4026n, (InterfaceC1384Z) c8009e.f30725a);
        return (InterfaceC1384Z) c8009e.f30725a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: b0 */
    public static final InterfaceC0201j m11659b0(AbstractC3022U abstractC3022U, InterfaceC4026n interfaceC4026n, C8009E c8009e) {
        return abstractC3022U.f10831b.m11230e().mo769f(new C3012J(abstractC3022U, interfaceC4026n, c8009e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final AbstractC8814g m11660c0(AbstractC3022U abstractC3022U, InterfaceC4026n interfaceC4026n, C8009E c8009e) {
        return abstractC3022U.f10831b.m11226a().m11197g().mo10630a(interfaceC4026n, (InterfaceC1384Z) c8009e.f30725a);
    }

    /* JADX INFO: renamed from: e0 */
    private final void m11661e0(Set set) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : set) {
            String strM25627c = AbstractC6049C.m25627c((InterfaceC1398g0) obj, false, false, 2, null);
            Object arrayList = linkedHashMap.get(strM25627c);
            if (arrayList == null) {
                arrayList = new ArrayList();
                linkedHashMap.put(strM25627c, arrayList);
            }
            ((List) arrayList).add(obj);
        }
        for (List list : linkedHashMap.values()) {
            if (list.size() != 1) {
                Collection collectionM36823b = AbstractC8507r.m36823b(list, C3021T.f10829a);
                set.removeAll(list);
                set.addAll(collectionM36823b);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final InterfaceC1385a m11662f0(InterfaceC1398g0 selectMostSpecificInEachOverridableGroup) {
        Intrinsics.checkNotNullParameter(selectMostSpecificInEachOverridableGroup, "$this$selectMostSpecificInEachOverridableGroup");
        return selectMostSpecificInEachOverridableGroup;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: t */
    public static final Collection m11675t(AbstractC3022U abstractC3022U) {
        return abstractC3022U.m11688w(C9255d.f34797o, InterfaceC9262k.f34823a.m39735c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final Set m11676u(AbstractC3022U abstractC3022U) {
        return abstractC3022U.mo11639v(C9255d.f34802t, null);
    }

    /* JADX INFO: renamed from: A */
    protected final AbstractC0367S m11677A(InterfaceC4030r method, C2873k c10) {
        Intrinsics.checkNotNullParameter(method, "method");
        Intrinsics.checkNotNullParameter(c10, "c");
        return c10.m11232g().m12325p(method.getReturnType(), AbstractC3160b.m12307b(EnumC0352I0.COMMON, method.mo8347P().mo8325s(), false, null, 6, null));
    }

    /* JADX INFO: renamed from: B */
    protected abstract void mo11633B(Collection collection, C7922f c7922f);

    /* JADX INFO: renamed from: C */
    protected abstract void mo11678C(C7922f c7922f, Collection collection);

    /* JADX INFO: renamed from: D */
    protected abstract Set mo11634D(C9255d c9255d, Function1 function1);

    /* JADX INFO: renamed from: K */
    protected final InterfaceC0200i m11679K() {
        return this.f10833d;
    }

    /* JADX INFO: renamed from: L */
    protected final C2873k m11680L() {
        return this.f10831b;
    }

    /* JADX INFO: renamed from: N */
    protected final InterfaceC0200i m11681N() {
        return this.f10834e;
    }

    /* JADX INFO: renamed from: O */
    protected abstract InterfaceC1390c0 mo11682O();

    /* JADX INFO: renamed from: Q */
    protected final AbstractC3022U m11683Q() {
        return this.f10832c;
    }

    /* JADX INFO: renamed from: R */
    protected abstract InterfaceC1409m mo11635R();

    /* JADX INFO: renamed from: V */
    protected boolean mo11684V(C2771e c2771e) {
        Intrinsics.checkNotNullParameter(c2771e, "<this>");
        return true;
    }

    /* JADX INFO: renamed from: Y */
    protected abstract a mo11685Y(InterfaceC4030r interfaceC4030r, List list, AbstractC0367S abstractC0367S, List list2);

    /* JADX INFO: renamed from: Z */
    protected final C2771e m11686Z(InterfaceC4030r method) {
        Intrinsics.checkNotNullParameter(method, "method");
        C2771e c2771eM10745n1 = C2771e.m10745n1(mo11635R(), AbstractC2870h.m11221a(this.f10831b, method), method.getName(), this.f10831b.m11226a().m11210t().mo8099a(method), ((InterfaceC3032c) this.f10834e.invoke()).mo11722f(method.getName()) != null && method.mo8353h().isEmpty());
        Intrinsics.checkNotNullExpressionValue(c2771eM10745n1, "createJavaMethod(...)");
        C2873k c2873kM11186i = AbstractC2865c.m11186i(this.f10831b, c2771eM10745n1, method, 0, 4, null);
        List typeParameters = method.getTypeParameters();
        List arrayList = new ArrayList(CollectionsKt.m34538x(typeParameters, 10));
        Iterator it = typeParameters.iterator();
        while (it.hasNext()) {
            InterfaceC1410m0 interfaceC1410m0Mo11235a = c2873kM11186i.m11231f().mo11235a((InterfaceC4037y) it.next());
            Intrinsics.m34619d(interfaceC1410m0Mo11235a);
            arrayList.add(interfaceC1410m0Mo11235a);
        }
        b bVarM11687d0 = m11687d0(c2873kM11186i, c2771eM10745n1, method.mo8353h());
        a aVarMo11685Y = mo11685Y(method, arrayList, m11677A(method, c2873kM11186i), bVarM11687d0.m11696a());
        AbstractC0367S abstractC0367SM11692c = aVarMo11685Y.m11692c();
        c2771eM10745n1.mo7181m1(abstractC0367SM11692c != null ? AbstractC8497h.m36704i(c2771eM10745n1, abstractC0367SM11692c, InterfaceC1548h.f5150g.m5836b()) : null, mo11682O(), CollectionsKt.m34527m(), aVarMo11685Y.m11694e(), aVarMo11685Y.m11695f(), aVarMo11685Y.m11693d(), EnumC1364E.f4558a.m5165a(false, method.isAbstract(), true ^ method.isFinal()), AbstractC2540V.m9899d(method.getVisibility()), aVarMo11685Y.m11692c() != null ? AbstractC7944L.m34330f(AbstractC8213r.m35247a(C2771e.f9840M, CollectionsKt.m34288j0(bVarM11687d0.m11696a()))) : AbstractC7944L.m34333i());
        c2771eM10745n1.m10749q1(aVarMo11685Y.m11691b(), bVarM11687d0.m11697b());
        if (!aVarMo11685Y.m11690a().isEmpty()) {
            c2873kM11186i.m11226a().m11209s().mo10642b(c2771eM10745n1, aVarMo11685Y.m11690a());
        }
        return c2771eM10745n1;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: a */
    public Collection mo256a(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !mo293d().contains(name) ? CollectionsKt.m34527m() : (Collection) this.f10841l.invoke(name);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: b */
    public Set mo292b() {
        return m11652P();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: c */
    public Collection mo257c(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return !mo292b().contains(name) ? CollectionsKt.m34527m() : (Collection) this.f10837h.invoke(name);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: d */
    public Set mo293d() {
        return m11653S();
    }

    /* JADX INFO: renamed from: d0 */
    protected final b m11687d0(C2873k c10, InterfaceC1434z interfaceC1434z, List jValueParameters) {
        Pair pairM35247a;
        C7922f name;
        Intrinsics.checkNotNullParameter(c10, "c");
        InterfaceC1434z function = interfaceC1434z;
        Intrinsics.checkNotNullParameter(function, "function");
        Intrinsics.checkNotNullParameter(jValueParameters, "jValueParameters");
        Iterable<IndexedValue> iterableB1 = CollectionsKt.m34278b1(jValueParameters);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterableB1, 10));
        boolean z10 = false;
        for (IndexedValue indexedValue : iterableB1) {
            int index = indexedValue.getIndex();
            InterfaceC4010B interfaceC4010B = (InterfaceC4010B) indexedValue.getValue();
            InterfaceC1548h interfaceC1548hM11221a = AbstractC2870h.m11221a(c10, interfaceC4010B);
            C3159a c3159aM12307b = AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 7, null);
            if (interfaceC4010B.mo8247a()) {
                InterfaceC4036x type = interfaceC4010B.getType();
                InterfaceC4018f interfaceC4018f = type instanceof InterfaceC4018f ? (InterfaceC4018f) type : null;
                if (interfaceC4018f == null) {
                    throw new AssertionError("Vararg parameter should be an array: " + interfaceC4010B);
                }
                AbstractC0367S abstractC0367SM12324l = c10.m11232g().m12324l(interfaceC4018f, c3159aM12307b, true);
                pairM35247a = AbstractC8213r.m35247a(abstractC0367SM12324l, c10.m11229d().mo2265o().m3783k(abstractC0367SM12324l));
            } else {
                pairM35247a = AbstractC8213r.m35247a(c10.m11232g().m12325p(interfaceC4010B.getType(), c3159aM12307b), null);
            }
            AbstractC0367S abstractC0367S = (AbstractC0367S) pairM35247a.getFirst();
            AbstractC0367S abstractC0367S2 = (AbstractC0367S) pairM35247a.getSecond();
            if (Intrinsics.m34617b(function.getName().m34183b(), "equals") && jValueParameters.size() == 1 && Intrinsics.m34617b(c10.m11229d().mo2265o().m3764J(), abstractC0367S)) {
                name = C7922f.m34180f("other");
            } else {
                name = interfaceC4010B.getName();
                if (name == null) {
                    z10 = true;
                }
                if (name == null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append('p');
                    sb2.append(index);
                    name = C7922f.m34180f(sb2.toString());
                    Intrinsics.checkNotNullExpressionValue(name, "identifier(...)");
                }
            }
            boolean z11 = z10;
            Intrinsics.m34619d(name);
            arrayList.add(new C1857V(function, null, index, interfaceC1548hM11221a, name, abstractC0367S, false, false, false, abstractC0367S2, c10.m11226a().m11210t().mo8099a(interfaceC4010B)));
            function = interfaceC1434z;
            z10 = z11;
        }
        return new b(CollectionsKt.m34262T0(arrayList), z10);
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: f */
    public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        return (Collection) this.f10833d.invoke();
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9262k
    /* JADX INFO: renamed from: g */
    public Set mo294g() {
        return m11651M();
    }

    public String toString() {
        return "Lazy scope for " + mo11635R();
    }

    /* JADX INFO: renamed from: v */
    protected abstract Set mo11639v(C9255d c9255d, Function1 function1);

    /* JADX INFO: renamed from: w */
    protected final List m11688w(C9255d kindFilter, Function1 nameFilter) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
        EnumC2380d enumC2380d = EnumC2380d.WHEN_GET_ALL_DESCRIPTORS;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        if (kindFilter.m39709a(C9255d.f34785c.m39716c())) {
            for (C7922f c7922f : mo11639v(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(c7922f)).booleanValue()) {
                    AbstractC1559a.m5851a(linkedHashSet, mo153e(c7922f, enumC2380d));
                }
            }
        }
        if (kindFilter.m39709a(C9255d.f34785c.m39717d()) && !kindFilter.m39710l().contains(AbstractC9254c.a.f34782a)) {
            for (C7922f c7922f2 : mo11640x(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(c7922f2)).booleanValue()) {
                    linkedHashSet.addAll(mo257c(c7922f2, enumC2380d));
                }
            }
        }
        if (kindFilter.m39709a(C9255d.f34785c.m39722i()) && !kindFilter.m39710l().contains(AbstractC9254c.a.f34782a)) {
            for (C7922f c7922f3 : mo11634D(kindFilter, nameFilter)) {
                if (((Boolean) nameFilter.invoke(c7922f3)).booleanValue()) {
                    linkedHashSet.addAll(mo256a(c7922f3, enumC2380d));
                }
            }
        }
        return CollectionsKt.m34262T0(linkedHashSet);
    }

    /* JADX INFO: renamed from: x */
    protected abstract Set mo11640x(C9255d c9255d, Function1 function1);

    /* JADX INFO: renamed from: y */
    protected void mo11689y(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
    }

    /* JADX INFO: renamed from: z */
    protected abstract InterfaceC3032c mo11641z();

    public AbstractC3022U(C2873k c10, AbstractC3022U abstractC3022U) {
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f10831b = c10;
        this.f10832c = abstractC3022U;
        this.f10833d = c10.m11230e().mo766c(new C3010H(this), CollectionsKt.m34527m());
        this.f10834e = c10.m11230e().mo767d(new C3013K(this));
        this.f10835f = c10.m11230e().mo771h(new C3014L(this));
        this.f10836g = c10.m11230e().mo772i(new C3015M(this));
        this.f10837h = c10.m11230e().mo771h(new C3016N(this));
        this.f10838i = c10.m11230e().mo767d(new C3017O(this));
        this.f10839j = c10.m11230e().mo767d(new C3018P(this));
        this.f10840k = c10.m11230e().mo767d(new C3019Q(this));
        this.f10841l = c10.m11230e().mo771h(new C3020S(this));
    }
}
