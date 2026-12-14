package p297Y8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p034C9.AbstractC0367S;
import p105I8.C0995o;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p154M9.AbstractC1559a;
import p154M9.AbstractC1560b;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p261V8.AbstractC2723a;
import p273W8.AbstractC2774h;
import p273W8.InterfaceC2769c;
import p285X8.C2873k;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4029q;
import p449k9.C7922f;
import p498o9.AbstractC8497h;
import p586v9.C9255d;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Y8.a0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3029a0 extends AbstractC3031b0 {

    /* JADX INFO: renamed from: n */
    private final InterfaceC4019g f10856n;

    /* JADX INFO: renamed from: o */
    private final InterfaceC2769c f10857o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C3029a0(C2873k c10, InterfaceC4019g jClass, InterfaceC2769c ownerDescriptor) {
        super(c10);
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(ownerDescriptor, "ownerDescriptor");
        this.f10856n = jClass;
        this.f10857o = ownerDescriptor;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m0 */
    public static final boolean m11703m0(InterfaceC4029q it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo8321k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n0 */
    public static final Collection m11704n0(C7922f c7922f, InterfaceC9262k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo256a(c7922f, EnumC2380d.WHEN_GET_SUPER_MEMBERS);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o0 */
    public static final Collection m11705o0(InterfaceC9262k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo293d();
    }

    /* JADX INFO: renamed from: p0 */
    private final Set m11706p0(InterfaceC1393e interfaceC1393e, Set set, Function1 function1) {
        AbstractC1560b.m5859b(CollectionsKt.m34519e(interfaceC1393e), C3026Y.f10853a, new a(interfaceC1393e, set, function1));
        return set;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public static final Iterable m11707q0(InterfaceC1393e interfaceC1393e) {
        Collection collectionMo1399p = interfaceC1393e.mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        return AbstractC8092j.m34806u(AbstractC8092j.m34796J(CollectionsKt.m34269X(collectionMo1399p), C3027Z.f10854a));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r0 */
    public static final InterfaceC1393e m11708r0(AbstractC0367S abstractC0367S) {
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo267q;
        }
        return null;
    }

    /* JADX INFO: renamed from: t0 */
    private final InterfaceC1384Z m11709t0(InterfaceC1384Z interfaceC1384Z) {
        if (interfaceC1384Z.mo2280i().m5201a()) {
            return interfaceC1384Z;
        }
        Collection<InterfaceC1384Z> collectionMo2275e = interfaceC1384Z.mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo2275e, 10));
        for (InterfaceC1384Z interfaceC1384Z2 : collectionMo2275e) {
            Intrinsics.m34619d(interfaceC1384Z2);
            arrayList.add(m11709t0(interfaceC1384Z2));
        }
        return (InterfaceC1384Z) CollectionsKt.m34248F0(CollectionsKt.m34273Z(arrayList));
    }

    /* JADX INFO: renamed from: u0 */
    private final Set m11710u0(C7922f c7922f, InterfaceC1393e interfaceC1393e) {
        C3029a0 c3029a0M10755b = AbstractC2774h.m10755b(interfaceC1393e);
        return c3029a0M10755b == null ? AbstractC7953V.m34364e() : CollectionsKt.m34272Y0(c3029a0M10755b.mo257c(c7922f, EnumC2380d.WHEN_GET_SUPER_MEMBERS));
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: B */
    protected void mo11633B(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        Collection collectionM10607e = AbstractC2723a.m10607e(name, m11710u0(name, mo11635R()), result, mo11635R(), m11680L().m11226a().m11193c(), m11680L().m11226a().m11201k().mo1900a());
        Intrinsics.checkNotNullExpressionValue(collectionM10607e, "resolveOverridesForStaticMembers(...)");
        result.addAll(collectionM10607e);
        if (this.f10856n.mo8305B()) {
            if (Intrinsics.m34617b(name, C0995o.f3117f)) {
                InterfaceC1398g0 interfaceC1398g0M36702g = AbstractC8497h.m36702g(mo11635R());
                Intrinsics.checkNotNullExpressionValue(interfaceC1398g0M36702g, "createEnumValueOfMethod(...)");
                result.add(interfaceC1398g0M36702g);
            } else if (Intrinsics.m34617b(name, C0995o.f3115d)) {
                InterfaceC1398g0 interfaceC1398g0M36703h = AbstractC8497h.m36703h(mo11635R());
                Intrinsics.checkNotNullExpressionValue(interfaceC1398g0M36703h, "createEnumValuesMethod(...)");
                result.add(interfaceC1398g0M36703h);
            }
        }
    }

    @Override // p297Y8.AbstractC3031b0, p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: C */
    protected void mo11678C(C7922f name, Collection result) {
        C7922f c7922f;
        Collection collection;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(result, "result");
        Set setM11706p0 = m11706p0(mo11635R(), new LinkedHashSet(), new C3025X(name));
        if (result.isEmpty()) {
            c7922f = name;
            collection = result;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Object obj : setM11706p0) {
                InterfaceC1384Z interfaceC1384ZM11709t0 = m11709t0((InterfaceC1384Z) obj);
                Object arrayList = linkedHashMap.get(interfaceC1384ZM11709t0);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    linkedHashMap.put(interfaceC1384ZM11709t0, arrayList);
                }
                ((List) arrayList).add(obj);
            }
            ArrayList arrayList2 = new ArrayList();
            Iterator it = linkedHashMap.entrySet().iterator();
            while (it.hasNext()) {
                Collection collectionM10607e = AbstractC2723a.m10607e(c7922f, (Collection) ((Map.Entry) it.next()).getValue(), collection, mo11635R(), m11680L().m11226a().m11193c(), m11680L().m11226a().m11201k().mo1900a());
                Intrinsics.checkNotNullExpressionValue(collectionM10607e, "resolveOverridesForStaticMembers(...)");
                CollectionsKt.m34543C(arrayList2, collectionM10607e);
            }
            collection.addAll(arrayList2);
        } else {
            Collection collectionM10607e2 = AbstractC2723a.m10607e(name, setM11706p0, result, mo11635R(), m11680L().m11226a().m11193c(), m11680L().m11226a().m11201k().mo1900a());
            c7922f = name;
            collection = result;
            Intrinsics.checkNotNullExpressionValue(collectionM10607e2, "resolveOverridesForStaticMembers(...)");
            collection.addAll(collectionM10607e2);
        }
        if (this.f10856n.mo8305B() && Intrinsics.m34617b(c7922f, C0995o.f3116e)) {
            AbstractC1559a.m5851a(collection, AbstractC8497h.m36701f(mo11635R()));
        }
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: D */
    protected Set mo11634D(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set setX0 = CollectionsKt.m34270X0(((InterfaceC3032c) m11681N().invoke()).mo11721e());
        m11706p0(mo11635R(), setX0, C3024W.f10851a);
        if (this.f10856n.mo8305B()) {
            setX0.add(C0995o.f3116e);
        }
        return setX0;
    }

    @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
    /* JADX INFO: renamed from: e */
    public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(location, "location");
        return null;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: l0, reason: merged with bridge method [inline-methods] */
    public C3030b mo11641z() {
        return new C3030b(this.f10856n, C3023V.f10850a);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: s0, reason: merged with bridge method [inline-methods] */
    public InterfaceC2769c mo11635R() {
        return this.f10857o;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: v */
    protected Set mo11639v(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        return AbstractC7953V.m34364e();
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: x */
    protected Set mo11640x(C9255d kindFilter, Function1 function1) {
        Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
        Set setX0 = CollectionsKt.m34270X0(((InterfaceC3032c) m11681N().invoke()).mo11717a());
        C3029a0 c3029a0M10755b = AbstractC2774h.m10755b(mo11635R());
        Set setMo292b = c3029a0M10755b != null ? c3029a0M10755b.mo292b() : null;
        if (setMo292b == null) {
            setMo292b = AbstractC7953V.m34364e();
        }
        setX0.addAll(setMo292b);
        if (this.f10856n.mo8305B()) {
            setX0.addAll(CollectionsKt.m34530p(C0995o.f3117f, C0995o.f3115d));
        }
        setX0.addAll(m11680L().m11226a().m11213w().mo38804g(mo11635R(), m11680L()));
        return setX0;
    }

    @Override // p297Y8.AbstractC3022U
    /* JADX INFO: renamed from: y */
    protected void mo11689y(Collection result, C7922f name) {
        Intrinsics.checkNotNullParameter(result, "result");
        Intrinsics.checkNotNullParameter(name, "name");
        m11680L().m11226a().m11213w().mo38802e(mo11635R(), name, result, m11680L());
    }

    /* JADX INFO: renamed from: Y8.a0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC1560b.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ InterfaceC1393e f10858a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Set f10859b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Function1 f10860c;

        a(InterfaceC1393e interfaceC1393e, Set set, Function1 function1) {
            this.f10858a = interfaceC1393e;
            this.f10859b = set;
            this.f10860c = function1;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: a */
        public /* bridge */ /* synthetic */ Object mo4762a() {
            m11714e();
            return Unit.f30640a;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo4763c(InterfaceC1393e current) {
            Intrinsics.checkNotNullParameter(current, "current");
            if (current == this.f10858a) {
                return true;
            }
            InterfaceC9262k interfaceC9262kMo228P = current.mo228P();
            Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo228P, "getStaticScope(...)");
            if (!(interfaceC9262kMo228P instanceof AbstractC3031b0)) {
                return true;
            }
            this.f10859b.addAll((Collection) this.f10860c.invoke(interfaceC9262kMo228P));
            return false;
        }

        /* JADX INFO: renamed from: e */
        public void m11714e() {
        }
    }
}
