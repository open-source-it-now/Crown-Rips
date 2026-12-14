package p010A9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AbstractC8019a;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p022B9.InterfaceC0199h;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0201j;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0377b;
import p034C9.AbstractC0382d0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p141L8.AbstractC1418q0;
import p141L8.AbstractC1420r0;
import p141L8.AbstractC1425u;
import p141L8.C1360A;
import p141L8.C1372M;
import p141L8.C1396f0;
import p141L8.C1427v;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1406k0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1861a;
import p177O8.AbstractC1879s;
import p177O8.C1850N;
import p177O8.C1869i;
import p177O8.C1877q;
import p225S8.AbstractC2320a;
import p237T8.EnumC2380d;
import p237T8.InterfaceC2378b;
import p386f9.C6508c;
import p386f9.C6510e;
import p386f9.C6513h;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6526u;
import p386f9.C6529x;
import p386f9.EnumC6517l;
import p386f9.EnumC6530y;
import p410h9.AbstractC6766a;
import p410h9.AbstractC6767b;
import p410h9.AbstractC6772g;
import p410h9.C6773h;
import p410h9.C6774i;
import p410h9.InterfaceC6769d;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p498o9.AbstractC8497h;
import p498o9.AbstractC8502m;
import p498o9.C8490a;
import p498o9.C8504o;
import p550s9.AbstractC9005e;
import p586v9.AbstractC9263l;
import p586v9.C9255d;
import p586v9.C9268q;
import p586v9.InterfaceC9262k;
import p586v9.InterfaceC9265n;
import p598w9.C9306b;
import p624y9.AbstractC9426L;
import p624y9.AbstractC9428N;
import p624y9.AbstractC9430P;
import p624y9.AbstractC9439Z;
import p624y9.C9425K;
import p624y9.C9429O;
import p624y9.C9437X;
import p624y9.C9453n;
import p624y9.C9455p;
import p624y9.InterfaceC9462w;

/* JADX INFO: renamed from: A9.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0074m extends AbstractC1861a implements InterfaceC1409m {

    /* JADX INFO: renamed from: A */
    private final InterfaceC0200i f316A;

    /* JADX INFO: renamed from: B */
    private final InterfaceC0201j f317B;

    /* JADX INFO: renamed from: C */
    private final InterfaceC0200i f318C;

    /* JADX INFO: renamed from: D */
    private final InterfaceC0201j f319D;

    /* JADX INFO: renamed from: E */
    private final AbstractC9428N.a f320E;

    /* JADX INFO: renamed from: F */
    private final InterfaceC1548h f321F;

    /* JADX INFO: renamed from: f */
    private final C6508c f322f;

    /* JADX INFO: renamed from: i */
    private final AbstractC6766a f323i;

    /* JADX INFO: renamed from: n */
    private final InterfaceC1400h0 f324n;

    /* JADX INFO: renamed from: o */
    private final C7918b f325o;

    /* JADX INFO: renamed from: p */
    private final EnumC1364E f326p;

    /* JADX INFO: renamed from: q */
    private final AbstractC1425u f327q;

    /* JADX INFO: renamed from: r */
    private final EnumC1395f f328r;

    /* JADX INFO: renamed from: s */
    private final C9455p f329s;

    /* JADX INFO: renamed from: t */
    private final boolean f330t;

    /* JADX INFO: renamed from: u */
    private final AbstractC9263l f331u;

    /* JADX INFO: renamed from: v */
    private final b f332v;

    /* JADX INFO: renamed from: w */
    private final C1396f0 f333w;

    /* JADX INFO: renamed from: x */
    private final c f334x;

    /* JADX INFO: renamed from: y */
    private final InterfaceC1409m f335y;

    /* JADX INFO: renamed from: z */
    private final InterfaceC0201j f336z;

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A9.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class b extends AbstractC0377b {

        /* JADX INFO: renamed from: d */
        private final InterfaceC0200i f342d;

        public b() {
            super(C0074m.this.m231b1().m40222h());
            this.f342d = C0074m.this.m231b1().m40222h().mo767d(new C0075n(C0074m.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: L */
        public static final List m263L(C0074m c0074m) {
            return AbstractC1418q0.m5242g(c0074m);
        }

        @Override // p034C9.AbstractC0417v, p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public C0074m mo267q() {
            return C0074m.this;
        }

        @Override // p034C9.InterfaceC0418v0
        public List getParameters() {
            return (List) this.f342d.invoke();
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: n */
        protected Collection mo266n() {
            String strM34183b;
            C7919c c7919cM34135a;
            List listM29662o = AbstractC6772g.m29662o(C0074m.this.m232c1(), C0074m.this.m231b1().m40224j());
            C0074m c0074m = C0074m.this;
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM29662o, 10));
            Iterator it = listM29662o.iterator();
            while (it.hasNext()) {
                arrayList.add(c0074m.m231b1().m40223i().m40149u((C6523r) it.next()));
            }
            List listC0 = CollectionsKt.m34245C0(arrayList, C0074m.this.m231b1().m40217c().m40188c().mo4756d(C0074m.this));
            ArrayList<C1372M.b> arrayList2 = new ArrayList();
            Iterator it2 = listC0.iterator();
            while (it2.hasNext()) {
                InterfaceC1399h interfaceC1399hMo267q = ((AbstractC0367S) it2.next()).mo1242L0().mo267q();
                C1372M.b bVar = interfaceC1399hMo267q instanceof C1372M.b ? (C1372M.b) interfaceC1399hMo267q : null;
                if (bVar != null) {
                    arrayList2.add(bVar);
                }
            }
            if (!arrayList2.isEmpty()) {
                InterfaceC9462w interfaceC9462wM40195j = C0074m.this.m231b1().m40217c().m40195j();
                C0074m c0074m2 = C0074m.this;
                ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(arrayList2, 10));
                for (C1372M.b bVar2 : arrayList2) {
                    C7918b c7918bM38596n = AbstractC9005e.m38596n(bVar2);
                    if (c7918bM38596n == null || (c7919cM34135a = c7918bM38596n.m34135a()) == null || (strM34183b = c7919cM34135a.m34147a()) == null) {
                        strM34183b = bVar2.getName().m34183b();
                        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
                    }
                    arrayList3.add(strM34183b);
                }
                interfaceC9462wM40195j.mo8094b(c0074m2, arrayList3);
            }
            return CollectionsKt.m34262T0(listC0);
        }

        @Override // p034C9.InterfaceC0418v0
        /* JADX INFO: renamed from: r */
        public boolean mo268r() {
            return true;
        }

        public String toString() {
            String string = C0074m.this.getName().toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return string;
        }

        @Override // p034C9.AbstractC0405p
        /* JADX INFO: renamed from: v */
        protected InterfaceC1406k0 mo269v() {
            return InterfaceC1406k0.a.f4614a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A9.m$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c {

        /* JADX INFO: renamed from: a */
        private final Map f344a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0199h f345b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC0200i f346c;

        public c() {
            List listM27835H0 = C0074m.this.m232c1().m27835H0();
            Intrinsics.checkNotNullExpressionValue(listM27835H0, "getEnumEntryList(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(listM27835H0, 10)), 16));
            for (Object obj : listM27835H0) {
                linkedHashMap.put(AbstractC9426L.m40106b(C0074m.this.m231b1().m40221g(), ((C6513h) obj).m28050G()), obj);
            }
            this.f344a = linkedHashMap;
            this.f345b = C0074m.this.m231b1().m40222h().mo772i(new C0076o(this, C0074m.this));
            this.f346c = C0074m.this.m231b1().m40222h().mo767d(new C0077p(this));
        }

        /* JADX INFO: renamed from: e */
        private final Set m273e() {
            HashSet hashSet = new HashSet();
            Iterator it = C0074m.this.mo240k().mo1399p().iterator();
            while (it.hasNext()) {
                for (InterfaceC1409m interfaceC1409m : InterfaceC9265n.a.m39737a(((AbstractC0367S) it.next()).mo1249p(), null, null, 3, null)) {
                    if ((interfaceC1409m instanceof InterfaceC1398g0) || (interfaceC1409m instanceof InterfaceC1384Z)) {
                        hashSet.add(((InterfaceC1387b) interfaceC1409m).getName());
                    }
                }
            }
            List listM27840M0 = C0074m.this.m232c1().m27840M0();
            Intrinsics.checkNotNullExpressionValue(listM27840M0, "getFunctionList(...)");
            C0074m c0074m = C0074m.this;
            Iterator it2 = listM27840M0.iterator();
            while (it2.hasNext()) {
                hashSet.add(AbstractC9426L.m40106b(c0074m.m231b1().m40221g(), ((C6515j) it2.next()).m28157i0()));
            }
            List listM27855a1 = C0074m.this.m232c1().m27855a1();
            Intrinsics.checkNotNullExpressionValue(listM27855a1, "getPropertyList(...)");
            C0074m c0074m2 = C0074m.this;
            Iterator it3 = listM27855a1.iterator();
            while (it3.hasNext()) {
                hashSet.add(AbstractC9426L.m40106b(c0074m2.m231b1().m40221g(), ((C6520o) it3.next()).m28325h0()));
            }
            return AbstractC7953V.m34372m(hashSet, hashSet);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final InterfaceC1393e m274f(c cVar, C0074m c0074m, C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            C6513h c6513h = (C6513h) cVar.f344a.get(name);
            if (c6513h != null) {
                return C1877q.m7262J0(c0074m.m231b1().m40222h(), c0074m, name, cVar.f346c, new C0062a(c0074m.m231b1().m40222h(), new C0078q(c0074m, c6513h)), InterfaceC1400h0.f4611a);
            }
            return null;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: g */
        public static final List m275g(C0074m c0074m, C6513h c6513h) {
            return CollectionsKt.m34262T0(c0074m.m231b1().m40217c().m40189d().mo25690f(c0074m.m236g1(), c6513h));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: h */
        public static final Set m276h(c cVar) {
            return cVar.m273e();
        }

        /* JADX INFO: renamed from: d */
        public final Collection m277d() {
            Set setKeySet = this.f344a.keySet();
            ArrayList arrayList = new ArrayList();
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                InterfaceC1393e interfaceC1393eM278i = m278i((C7922f) it.next());
                if (interfaceC1393eM278i != null) {
                    arrayList.add(interfaceC1393eM278i);
                }
            }
            return arrayList;
        }

        /* JADX INFO: renamed from: i */
        public final InterfaceC1393e m278i(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return (InterfaceC1393e) this.f345b.invoke(name);
        }
    }

    /* JADX INFO: renamed from: A9.m$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class d extends AbstractC8019a implements Function1 {
        d(Object obj) {
            super(1, obj, C9437X.class, "simpleType", "simpleType(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Type;Z)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AbstractC0382d0 invoke(C6523r p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return C9437X.m40138q((C9437X) this.f30739a, p10, false, 2, null);
        }
    }

    /* JADX INFO: renamed from: A9.m$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class e extends AbstractC8029k implements Function1 {
        e(Object obj) {
            super(1, obj, C0074m.class, "getValueClassPropertyType", "getValueClassPropertyType(Lorg/jetbrains/kotlin/name/Name;)Lorg/jetbrains/kotlin/types/SimpleType;", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AbstractC0382d0 invoke(C7922f p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return ((C0074m) this.receiver).m215h1(p10);
        }
    }

    /* JADX INFO: renamed from: A9.m$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class f extends AbstractC8029k implements Function1 {
        f(Object obj) {
            super(1, obj, a.class, "<init>", "<init>(Lorg/jetbrains/kotlin/serialization/deserialization/descriptors/DeserializedClassDescriptor;Lorg/jetbrains/kotlin/types/checker/KotlinTypeRefiner;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final a invoke(AbstractC0473g p10) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            return new a((C0074m) this.receiver, p10);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0074m(C9455p outerContext, C6508c classProto, InterfaceC6769d nameResolver, AbstractC6766a metadataVersion, InterfaceC1400h0 sourceElement) {
        AbstractC9263l c9268q;
        super(outerContext.m40222h(), AbstractC9426L.m40105a(nameResolver, classProto.m27837J0()).m34141h());
        Intrinsics.checkNotNullParameter(outerContext, "outerContext");
        Intrinsics.checkNotNullParameter(classProto, "classProto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
        Intrinsics.checkNotNullParameter(sourceElement, "sourceElement");
        this.f322f = classProto;
        this.f323i = metadataVersion;
        this.f324n = sourceElement;
        this.f325o = AbstractC9426L.m40105a(nameResolver, classProto.m27837J0());
        C9429O c9429o = C9429O.f35324a;
        this.f326p = c9429o.m40118b((EnumC6517l) AbstractC6767b.f26818e.mo29626d(classProto.m27836I0()));
        this.f327q = AbstractC9430P.m40121a(c9429o, (EnumC6530y) AbstractC6767b.f26817d.mo29626d(classProto.m27836I0()));
        EnumC1395f enumC1395fM40117a = c9429o.m40117a((C6508c.c) AbstractC6767b.f26819f.mo29626d(classProto.m27836I0()));
        this.f328r = enumC1395fM40117a;
        List listM27866l1 = classProto.m27866l1();
        Intrinsics.checkNotNullExpressionValue(listM27866l1, "getTypeParameterList(...)");
        C6526u c6526uM27867m1 = classProto.m27867m1();
        Intrinsics.checkNotNullExpressionValue(c6526uM27867m1, "getTypeTable(...)");
        C6773h c6773h = new C6773h(c6526uM27867m1);
        C6774i.a aVar = C6774i.f26852b;
        C6529x c6529xM27869o1 = classProto.m27869o1();
        Intrinsics.checkNotNullExpressionValue(c6529xM27869o1, "getVersionRequirementTable(...)");
        C9455p c9455pM40216a = outerContext.m40216a(this, listM27866l1, nameResolver, c6773h, aVar.m29670a(c6529xM27869o1), metadataVersion);
        this.f329s = c9455pM40216a;
        Boolean boolMo29626d = AbstractC6767b.f26826m.mo29626d(classProto.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        boolean zBooleanValue = boolMo29626d.booleanValue();
        this.f330t = zBooleanValue;
        EnumC1395f enumC1395f = EnumC1395f.ENUM_CLASS;
        if (enumC1395fM40117a == enumC1395f) {
            c9268q = new C9268q(c9455pM40216a.m40222h(), this, zBooleanValue || Intrinsics.m34617b(c9455pM40216a.m40217c().m40194i().mo40234a(), Boolean.TRUE));
        } else {
            c9268q = InterfaceC9262k.b.f34826b;
        }
        this.f331u = c9268q;
        this.f332v = new b();
        this.f333w = C1396f0.f4605e.m5218a(this, c9455pM40216a.m40222h(), c9455pM40216a.m40217c().m40199n().mo1901c(), new f(this));
        this.f334x = enumC1395fM40117a == enumC1395f ? new c() : null;
        InterfaceC1409m interfaceC1409mM40219e = outerContext.m40219e();
        this.f335y = interfaceC1409mM40219e;
        this.f336z = c9455pM40216a.m40222h().mo769f(new C0065d(this));
        this.f316A = c9455pM40216a.m40222h().mo767d(new C0066e(this));
        this.f317B = c9455pM40216a.m40222h().mo769f(new C0067f(this));
        this.f318C = c9455pM40216a.m40222h().mo767d(new C0068g(this));
        this.f319D = c9455pM40216a.m40222h().mo769f(new C0069h(this));
        InterfaceC6769d interfaceC6769dM40221g = c9455pM40216a.m40221g();
        C6773h c6773hM40224j = c9455pM40216a.m40224j();
        C0074m c0074m = interfaceC1409mM40219e instanceof C0074m ? (C0074m) interfaceC1409mM40219e : null;
        this.f320E = new AbstractC9428N.a(classProto, interfaceC6769dM40221g, c6773hM40224j, sourceElement, c0074m != null ? c0074m.f320E : null);
        this.f321F = !AbstractC6767b.f26816c.mo29626d(classProto.m27836I0()).booleanValue() ? InterfaceC1548h.f5150g.m5836b() : new C0061T(c9455pM40216a.m40222h(), new C0070i(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S0 */
    public static final List m205S0(C0074m c0074m) {
        return CollectionsKt.m34262T0(c0074m.f329s.m40217c().m40189d().mo25695k(c0074m.f320E));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T0 */
    public static final InterfaceC1393e m206T0(C0074m c0074m) {
        return c0074m.m207U0();
    }

    /* JADX INFO: renamed from: U0 */
    private final InterfaceC1393e m207U0() {
        if (!this.f322f.m27870p1()) {
            return null;
        }
        InterfaceC1399h interfaceC1399hMo153e = m214d1().mo153e(AbstractC9426L.m40106b(this.f329s.m40221g(), this.f322f.m27874t0()), EnumC2380d.FROM_DESERIALIZATION);
        if (interfaceC1399hMo153e instanceof InterfaceC1393e) {
            return (InterfaceC1393e) interfaceC1399hMo153e;
        }
        return null;
    }

    /* JADX INFO: renamed from: V0 */
    private final Collection m208V0() {
        return CollectionsKt.m34245C0(CollectionsKt.m34245C0(m210X0(), CollectionsKt.m34531q(mo227O())), this.f329s.m40217c().m40188c().mo4757e(this));
    }

    /* JADX INFO: renamed from: W0 */
    private final InterfaceC1391d m209W0() {
        Object next;
        if (this.f328r.m5211b()) {
            C1869i c1869iM36707l = AbstractC8497h.m36707l(this, InterfaceC1400h0.f4611a);
            c1869iM36707l.m7298e1(mo180s());
            return c1869iM36707l;
        }
        List listM27883y0 = this.f322f.m27883y0();
        Intrinsics.checkNotNullExpressionValue(listM27883y0, "getConstructorList(...)");
        Iterator it = listM27883y0.iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (AbstractC6767b.f26827n.mo29626d(((C6510e) next).m27962O()).booleanValue());
        C6510e c6510e = (C6510e) next;
        if (c6510e != null) {
            return this.f329s.m40220f().m40101r(c6510e, true);
        }
        return null;
    }

    /* JADX INFO: renamed from: X0 */
    private final List m210X0() {
        List listM27883y0 = this.f322f.m27883y0();
        Intrinsics.checkNotNullExpressionValue(listM27883y0, "getConstructorList(...)");
        ArrayList<C6510e> arrayList = new ArrayList();
        for (Object obj : listM27883y0) {
            Boolean boolMo29626d = AbstractC6767b.f26827n.mo29626d(((C6510e) obj).m27962O());
            Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
            if (boolMo29626d.booleanValue()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        for (C6510e c6510e : arrayList) {
            C9425K c9425kM40220f = this.f329s.m40220f();
            Intrinsics.m34619d(c6510e);
            arrayList2.add(c9425kM40220f.m40101r(c6510e, false));
        }
        return arrayList2;
    }

    /* JADX INFO: renamed from: Y0 */
    private final Collection m211Y0() {
        if (this.f326p != EnumC1364E.SEALED) {
            return CollectionsKt.m34527m();
        }
        List<Integer> listM27856b1 = this.f322f.m27856b1();
        Intrinsics.m34619d(listM27856b1);
        if (listM27856b1.isEmpty()) {
            return C8490a.f32181a.m36676a(this, false);
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : listM27856b1) {
            C9453n c9453nM40217c = this.f329s.m40217c();
            InterfaceC6769d interfaceC6769dM40221g = this.f329s.m40221g();
            Intrinsics.m34619d(num);
            InterfaceC1393e interfaceC1393eM40187b = c9453nM40217c.m40187b(AbstractC9426L.m40105a(interfaceC6769dM40221g, num.intValue()));
            if (interfaceC1393eM40187b != null) {
                arrayList.add(interfaceC1393eM40187b);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Z0 */
    private final AbstractC1420r0 m212Z0() {
        if (!isInline() && !mo242m()) {
            return null;
        }
        AbstractC1420r0 abstractC1420r0M40152b = AbstractC9439Z.m40152b(this.f322f, this.f329s.m40221g(), this.f329s.m40224j(), new d(this.f329s.m40223i()), new e(this));
        if (abstractC1420r0M40152b != null) {
            return abstractC1420r0M40152b;
        }
        if (this.f323i.m29619c(1, 5, 1)) {
            return null;
        }
        InterfaceC1391d interfaceC1391dMo227O = mo227O();
        if (interfaceC1391dMo227O == null) {
            throw new IllegalStateException(("Inline class has no primary constructor: " + this).toString());
        }
        List listMo2278h = interfaceC1391dMo227O.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        C7922f name = ((InterfaceC1424t0) CollectionsKt.m34288j0(listMo2278h)).getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        AbstractC0382d0 abstractC0382d0M215h1 = m215h1(name);
        if (abstractC0382d0M215h1 != null) {
            return new C1360A(name, abstractC0382d0M215h1);
        }
        throw new IllegalStateException(("Value class has no underlying property: " + this).toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a1 */
    public static final Collection m213a1(C0074m c0074m) {
        return c0074m.m208V0();
    }

    /* JADX INFO: renamed from: d1 */
    private final a m214d1() {
        return (a) this.f333w.m5217c(this.f329s.m40217c().m40199n().mo1901c());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h1 */
    public final AbstractC0382d0 m215h1(C7922f c7922f) {
        Iterator it = m214d1().mo256a(c7922f, EnumC2380d.FROM_DESERIALIZATION).iterator();
        boolean z10 = false;
        Object obj = null;
        while (true) {
            if (!it.hasNext()) {
                if (!z10) {
                    break;
                }
                break;
            }
            Object next = it.next();
            if (((InterfaceC1384Z) next).mo2279h0() == null) {
                if (!z10) {
                    z10 = true;
                    obj = next;
                }
            }
            obj = null;
            break;
        }
        InterfaceC1384Z interfaceC1384Z = (InterfaceC1384Z) obj;
        return (AbstractC0382d0) (interfaceC1384Z != null ? interfaceC1384Z.getType() : null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j1 */
    public static final InterfaceC1391d m216j1(C0074m c0074m) {
        return c0074m.m209W0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k1 */
    public static final Collection m217k1(C0074m c0074m) {
        return c0074m.m211Y0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l1 */
    public static final AbstractC1420r0 m218l1(C0074m c0074m) {
        return c0074m.m212Z0();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: C */
    public boolean mo219C() {
        Boolean boolMo29626d = AbstractC6767b.f26825l.mo29626d(this.f322f.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: D0 */
    public boolean mo220D0() {
        return false;
    }

    @Override // p177O8.AbstractC1861a, p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: F0 */
    public List mo221F0() {
        List listM29649b = AbstractC6772g.m29649b(this.f322f, this.f329s.m40224j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM29649b, 10));
        Iterator it = listM29649b.iterator();
        while (it.hasNext()) {
            arrayList.add(new C1850N(mo5207H0(), new C9306b(this, this.f329s.m40223i().m40149u((C6523r) it.next()), null, null), InterfaceC1548h.f5150g.m5836b()));
        }
        return arrayList;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: G0 */
    public boolean mo222G0() {
        Boolean boolMo29626d = AbstractC6767b.f26821h.mo29626d(this.f322f.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    @Override // p177O8.AbstractC1886z
    /* JADX INFO: renamed from: H */
    protected InterfaceC9262k mo223H(AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        return this.f333w.m5217c(kotlinTypeRefiner);
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: J */
    public Collection mo224J() {
        return (Collection) this.f318C.invoke();
    }

    @Override // p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: K */
    public boolean mo225K() {
        Boolean boolMo29626d = AbstractC6767b.f26823j.mo29626d(this.f322f.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    @Override // p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: L */
    public boolean mo226L() {
        Boolean boolMo29626d = AbstractC6767b.f26820g.mo29626d(this.f322f.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: O */
    public InterfaceC1391d mo227O() {
        return (InterfaceC1391d) this.f336z.invoke();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: R */
    public InterfaceC1393e mo229R() {
        return (InterfaceC1393e) this.f317B.invoke();
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1411n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: b */
    public InterfaceC1409m mo230b() {
        return this.f335y;
    }

    /* JADX INFO: renamed from: b1 */
    public final C9455p m231b1() {
        return this.f329s;
    }

    /* JADX INFO: renamed from: c1 */
    public final C6508c m232c1() {
        return this.f322f;
    }

    /* JADX INFO: renamed from: e1 */
    public final AbstractC6766a m233e1() {
        return this.f323i;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: f */
    public Collection mo234f() {
        return (Collection) this.f316A.invoke();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: f1, reason: merged with bridge method [inline-methods] */
    public AbstractC9263l mo228P() {
        return this.f331u;
    }

    /* JADX INFO: renamed from: g1 */
    public final AbstractC9428N.a m236g1() {
        return this.f320E;
    }

    @Override // p153M8.InterfaceC1541a
    public InterfaceC1548h getAnnotations() {
        return this.f321F;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D, p141L8.InterfaceC1417q
    public AbstractC1425u getVisibility() {
        return this.f327q;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: i */
    public EnumC1395f mo237i() {
        return this.f328r;
    }

    /* JADX INFO: renamed from: i1 */
    public final boolean m238i1(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return m214d1().m297t().contains(name);
    }

    @Override // p141L8.InterfaceC1363D
    public boolean isExternal() {
        Boolean boolMo29626d = AbstractC6767b.f26822i.mo29626d(this.f322f.m27836I0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        return boolMo29626d.booleanValue();
    }

    @Override // p141L8.InterfaceC1393e
    public boolean isInline() {
        return AbstractC6767b.f26824k.mo29626d(this.f322f.m27836I0()).booleanValue() && this.f323i.m29621e(1, 4, 1);
    }

    @Override // p141L8.InterfaceC1415p
    /* JADX INFO: renamed from: j */
    public InterfaceC1400h0 mo239j() {
        return this.f324n;
    }

    @Override // p141L8.InterfaceC1399h
    /* JADX INFO: renamed from: k */
    public InterfaceC0418v0 mo240k() {
        return this.f332v;
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1363D
    /* JADX INFO: renamed from: l */
    public EnumC1364E mo241l() {
        return this.f326p;
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: m */
    public boolean mo242m() {
        return AbstractC6767b.f26824k.mo29626d(this.f322f.m27836I0()).booleanValue() && this.f323i.m29619c(1, 4, 2);
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("deserialized ");
        sb2.append(mo225K() ? "expect " : "");
        sb2.append("class ");
        sb2.append(getName());
        return sb2.toString();
    }

    @Override // p141L8.InterfaceC1393e, p141L8.InterfaceC1401i
    /* JADX INFO: renamed from: u */
    public List mo243u() {
        return this.f329s.m40223i().m40147m();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: x0 */
    public AbstractC1420r0 mo244x0() {
        return (AbstractC1420r0) this.f319D.invoke();
    }

    @Override // p141L8.InterfaceC1393e
    /* JADX INFO: renamed from: z */
    public boolean mo245z() {
        return AbstractC6767b.f26819f.mo29626d(this.f322f.m27836I0()) == C6508c.c.COMPANION_OBJECT;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A9.m$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class a extends AbstractC0084w {

        /* JADX INFO: renamed from: g */
        private final AbstractC0473g f337g;

        /* JADX INFO: renamed from: h */
        private final InterfaceC0200i f338h;

        /* JADX INFO: renamed from: i */
        private final InterfaceC0200i f339i;

        /* JADX INFO: renamed from: j */
        final /* synthetic */ C0074m f340j;

        /* JADX INFO: renamed from: A9.m$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9513a extends AbstractC8502m {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ List f341a;

            C9513a(List list) {
                this.f341a = list;
            }

            @Override // p498o9.AbstractC8503n
            /* JADX INFO: renamed from: a */
            public void mo260a(InterfaceC1387b fakeOverride) {
                Intrinsics.checkNotNullParameter(fakeOverride, "fakeOverride");
                C8504o.m36776K(fakeOverride, null);
                this.f341a.add(fakeOverride);
            }

            @Override // p498o9.AbstractC8502m
            /* JADX INFO: renamed from: e */
            protected void mo261e(InterfaceC1387b fromSuper, InterfaceC1387b fromCurrent) {
                Intrinsics.checkNotNullParameter(fromSuper, "fromSuper");
                Intrinsics.checkNotNullParameter(fromCurrent, "fromCurrent");
                if (fromCurrent instanceof AbstractC1879s) {
                    ((AbstractC1879s) fromCurrent).m7289S0(C1427v.f4636a, fromSuper);
                }
            }
        }

        public a(C0074m c0074m, AbstractC0473g kotlinTypeRefiner) {
            Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
            this.f340j = c0074m;
            C9455p c9455pM231b1 = c0074m.m231b1();
            List listM27840M0 = c0074m.m232c1().m27840M0();
            Intrinsics.checkNotNullExpressionValue(listM27840M0, "getFunctionList(...)");
            List listM27855a1 = c0074m.m232c1().m27855a1();
            Intrinsics.checkNotNullExpressionValue(listM27855a1, "getPropertyList(...)");
            List listM27863i1 = c0074m.m232c1().m27863i1();
            Intrinsics.checkNotNullExpressionValue(listM27863i1, "getTypeAliasList(...)");
            List listM27851X0 = c0074m.m232c1().m27851X0();
            Intrinsics.checkNotNullExpressionValue(listM27851X0, "getNestedClassNameList(...)");
            InterfaceC6769d interfaceC6769dM40221g = c0074m.m231b1().m40221g();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM27851X0, 10));
            Iterator it = listM27851X0.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC9426L.m40106b(interfaceC6769dM40221g, ((Number) it.next()).intValue()));
            }
            super(c9455pM231b1, listM27840M0, listM27855a1, listM27863i1, new C0071j(arrayList));
            this.f337g = kotlinTypeRefiner;
            this.f338h = m296s().m40222h().mo767d(new C0072k(this));
            this.f339i = m296s().m40222h().mo767d(new C0073l(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F */
        public static final Collection m250F(a aVar) {
            return aVar.m295m(C9255d.f34797o, InterfaceC9262k.f34823a.m39735c(), EnumC2380d.WHEN_GET_ALL_DESCRIPTORS);
        }

        /* JADX INFO: renamed from: G */
        private final void m251G(C7922f c7922f, Collection collection, List list) {
            m296s().m40217c().m40199n().mo1900a().m36806v(c7922f, collection, new ArrayList(list), m252H(), new C9513a(list));
        }

        /* JADX INFO: renamed from: H */
        private final C0074m m252H() {
            return this.f340j;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: J */
        public static final Collection m253J(a aVar) {
            return aVar.f337g.mo1873g(aVar.m252H());
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: A */
        protected boolean mo254A(InterfaceC1398g0 function) {
            Intrinsics.checkNotNullParameter(function, "function");
            return m296s().m40217c().m40205t().mo4753a(this.f340j, function);
        }

        /* JADX INFO: renamed from: I */
        public void m255I(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            AbstractC2320a.m9100a(m296s().m40217c().m40201p(), location, m252H(), name);
        }

        @Override // p010A9.AbstractC0084w, p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: a */
        public Collection mo256a(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m255I(name, location);
            return super.mo256a(name, location);
        }

        @Override // p010A9.AbstractC0084w, p586v9.AbstractC9263l, p586v9.InterfaceC9262k
        /* JADX INFO: renamed from: c */
        public Collection mo257c(C7922f name, InterfaceC2378b location) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m255I(name, location);
            return super.mo257c(name, location);
        }

        @Override // p010A9.AbstractC0084w, p586v9.AbstractC9263l, p586v9.InterfaceC9265n
        /* JADX INFO: renamed from: e */
        public InterfaceC1399h mo153e(C7922f name, InterfaceC2378b location) {
            InterfaceC1393e interfaceC1393eM278i;
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(location, "location");
            m255I(name, location);
            c cVar = m252H().f334x;
            return (cVar == null || (interfaceC1393eM278i = cVar.m278i(name)) == null) ? super.mo153e(name, location) : interfaceC1393eM278i;
        }

        @Override // p586v9.AbstractC9263l, p586v9.InterfaceC9265n
        /* JADX INFO: renamed from: f */
        public Collection mo154f(C9255d kindFilter, Function1 nameFilter) {
            Intrinsics.checkNotNullParameter(kindFilter, "kindFilter");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            return (Collection) this.f338h.invoke();
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: j */
        protected void mo155j(Collection result, Function1 nameFilter) {
            Intrinsics.checkNotNullParameter(result, "result");
            Intrinsics.checkNotNullParameter(nameFilter, "nameFilter");
            c cVar = m252H().f334x;
            Collection collectionM277d = cVar != null ? cVar.m277d() : null;
            if (collectionM277d == null) {
                collectionM277d = CollectionsKt.m34527m();
            }
            result.addAll(collectionM277d);
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: n */
        protected void mo258n(C7922f name, List functions) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(functions, "functions");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f339i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((AbstractC0367S) it.next()).mo1249p().mo257c(name, EnumC2380d.FOR_ALREADY_TRACKED));
            }
            functions.addAll(m296s().m40217c().m40188c().mo4754b(name, this.f340j));
            m251G(name, arrayList, functions);
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: o */
        protected void mo259o(C7922f name, List descriptors) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(descriptors, "descriptors");
            ArrayList arrayList = new ArrayList();
            Iterator it = ((Collection) this.f339i.invoke()).iterator();
            while (it.hasNext()) {
                arrayList.addAll(((AbstractC0367S) it.next()).mo1249p().mo256a(name, EnumC2380d.FOR_ALREADY_TRACKED));
            }
            m251G(name, arrayList, descriptors);
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: p */
        protected C7918b mo156p(C7922f name) {
            Intrinsics.checkNotNullParameter(name, "name");
            return this.f340j.f325o.m34137d(name);
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: v */
        protected Set mo157v() {
            List listMo1399p = m252H().f332v.mo1399p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo1399p.iterator();
            while (it.hasNext()) {
                Set setMo294g = ((AbstractC0367S) it.next()).mo1249p().mo294g();
                if (setMo294g == null) {
                    return null;
                }
                CollectionsKt.m34543C(linkedHashSet, setMo294g);
            }
            return linkedHashSet;
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: w */
        protected Set mo158w() {
            List listMo1399p = m252H().f332v.mo1399p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo1399p.iterator();
            while (it.hasNext()) {
                CollectionsKt.m34543C(linkedHashSet, ((AbstractC0367S) it.next()).mo1249p().mo292b());
            }
            linkedHashSet.addAll(m296s().m40217c().m40188c().mo4755c(this.f340j));
            return linkedHashSet;
        }

        @Override // p010A9.AbstractC0084w
        /* JADX INFO: renamed from: x */
        protected Set mo159x() {
            List listMo1399p = m252H().f332v.mo1399p();
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Iterator it = listMo1399p.iterator();
            while (it.hasNext()) {
                CollectionsKt.m34543C(linkedHashSet, ((AbstractC0367S) it.next()).mo1249p().mo293d());
            }
            return linkedHashSet;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: B */
        public static final List m246B(List list) {
            return list;
        }
    }
}
