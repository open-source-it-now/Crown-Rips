package p069F8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8029k;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import kotlin.reflect.InterfaceC8071k;
import kotlin.text.StringsKt;
import p010A9.C0074m;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p105I8.AbstractC0985e;
import p105I8.AbstractC0989i;
import p105I8.C0984d;
import p141L8.AbstractC1433y;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p154M9.AbstractC1559a;
import p177O8.C1871k;
import p177O8.C1876p;
import p201Q8.C2085f;
import p201Q8.C2090k;
import p213R8.AbstractC2182f;
import p237T8.EnumC2380d;
import p372e9.C6200a;
import p386f9.C6508c;
import p386f9.C6520o;
import p410h9.AbstractC6771f;
import p423i9.AbstractC6878a;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p462l8.EnumC8205j;
import p474m9.AbstractC8296i;
import p498o9.AbstractC8498i;
import p550s9.AbstractC9005e;
import p586v9.AbstractC9257f;
import p586v9.InterfaceC9262k;
import p586v9.InterfaceC9265n;
import p597w8.AbstractC9303a;
import p624y9.C9425K;

/* JADX INFO: renamed from: F8.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0684X extends AbstractC0700d0 implements InterfaceC8064d, InterfaceC0686Y, InterfaceC0685X0 {

    /* JADX INFO: renamed from: d */
    private final Class f2254d;

    /* JADX INFO: renamed from: e */
    private final Lazy f2255e;

    /* JADX INFO: renamed from: F8.X$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class a extends AbstractC0700d0.b {

        /* JADX INFO: renamed from: w */
        static final /* synthetic */ InterfaceC8071k[] f2256w = {C8010F.m34605h(new C8042x(a.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", 0)), C8010F.m34605h(new C8042x(a.class, "annotations", "getAnnotations()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(a.class, "simpleName", "getSimpleName()Ljava/lang/String;", 0)), C8010F.m34605h(new C8042x(a.class, "qualifiedName", "getQualifiedName()Ljava/lang/String;", 0)), C8010F.m34605h(new C8042x(a.class, "constructors", "getConstructors()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "nestedClasses", "getNestedClasses()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "typeParameters", "getTypeParameters()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(a.class, "supertypes", "getSupertypes()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(a.class, "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;", 0)), C8010F.m34605h(new C8042x(a.class, "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;", 0)), C8010F.m34605h(new C8042x(a.class, "allMembers", "getAllMembers()Ljava/util/Collection;", 0))};

        /* JADX INFO: renamed from: d */
        private final AbstractC0692a1.a f2257d;

        /* JADX INFO: renamed from: e */
        private final AbstractC0692a1.a f2258e;

        /* JADX INFO: renamed from: f */
        private final AbstractC0692a1.a f2259f;

        /* JADX INFO: renamed from: g */
        private final AbstractC0692a1.a f2260g;

        /* JADX INFO: renamed from: h */
        private final AbstractC0692a1.a f2261h;

        /* JADX INFO: renamed from: i */
        private final AbstractC0692a1.a f2262i;

        /* JADX INFO: renamed from: j */
        private final Lazy f2263j;

        /* JADX INFO: renamed from: k */
        private final AbstractC0692a1.a f2264k;

        /* JADX INFO: renamed from: l */
        private final AbstractC0692a1.a f2265l;

        /* JADX INFO: renamed from: m */
        private final AbstractC0692a1.a f2266m;

        /* JADX INFO: renamed from: n */
        private final AbstractC0692a1.a f2267n;

        /* JADX INFO: renamed from: o */
        private final AbstractC0692a1.a f2268o;

        /* JADX INFO: renamed from: p */
        private final AbstractC0692a1.a f2269p;

        /* JADX INFO: renamed from: q */
        private final AbstractC0692a1.a f2270q;

        /* JADX INFO: renamed from: r */
        private final AbstractC0692a1.a f2271r;

        /* JADX INFO: renamed from: s */
        private final AbstractC0692a1.a f2272s;

        /* JADX INFO: renamed from: t */
        private final AbstractC0692a1.a f2273t;

        /* JADX INFO: renamed from: u */
        private final AbstractC0692a1.a f2274u;

        public a() {
            super();
            this.f2257d = AbstractC0692a1.m2783c(new C0643C(C0684X.this));
            this.f2258e = AbstractC0692a1.m2783c(new C0665N(this));
            this.f2259f = AbstractC0692a1.m2783c(new C0667O(C0684X.this, this));
            this.f2260g = AbstractC0692a1.m2783c(new C0669P(C0684X.this));
            this.f2261h = AbstractC0692a1.m2783c(new C0671Q(C0684X.this));
            this.f2262i = AbstractC0692a1.m2783c(new C0674S(this));
            this.f2263j = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0676T(this, C0684X.this));
            this.f2264k = AbstractC0692a1.m2783c(new C0678U(this, C0684X.this));
            this.f2265l = AbstractC0692a1.m2783c(new C0680V(this, C0684X.this));
            this.f2266m = AbstractC0692a1.m2783c(new C0682W(this));
            this.f2267n = AbstractC0692a1.m2783c(new C0645D(C0684X.this));
            this.f2268o = AbstractC0692a1.m2783c(new C0647E(C0684X.this));
            this.f2269p = AbstractC0692a1.m2783c(new C0649F(C0684X.this));
            this.f2270q = AbstractC0692a1.m2783c(new C0651G(C0684X.this));
            this.f2271r = AbstractC0692a1.m2783c(new C0653H(this));
            this.f2272s = AbstractC0692a1.m2783c(new C0655I(this));
            this.f2273t = AbstractC0692a1.m2783c(new C0657J(this));
            this.f2274u = AbstractC0692a1.m2783c(new C0659K(this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: A */
        public static final List m2725A(a aVar) {
            return AbstractC0719j1.m2894e(aVar.m2774N());
        }

        /* JADX INFO: renamed from: B */
        private final String m2726B(Class cls) {
            String simpleName = cls.getSimpleName();
            Method enclosingMethod = cls.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.m34619d(simpleName);
                return StringsKt.m34867R0(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = cls.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.m34619d(simpleName);
                return StringsKt.m34865Q0(simpleName, '$', null, 2, null);
            }
            Intrinsics.m34619d(simpleName);
            return StringsKt.m34867R0(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: C */
        public static final List m2727C(C0684X c0684x) {
            Collection collectionMo2711H = c0684x.mo2711H();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo2711H, 10));
            Iterator it = collectionMo2711H.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0715i0(c0684x, (InterfaceC1407l) it.next()));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: D */
        public static final List m2728D(a aVar) {
            return CollectionsKt.m34245C0(aVar.m2773L(), aVar.m2732M());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: E */
        public static final Collection m2729E(C0684X c0684x) {
            return c0684x.m2818K(c0684x.m2718b0(), AbstractC0700d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: F */
        public static final Collection m2730F(C0684X c0684x) {
            return c0684x.m2818K(c0684x.m2720c0(), AbstractC0700d0.d.DECLARED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: G */
        public static final InterfaceC1393e m2731G(C0684X c0684x) {
            C7918b c7918bM2710Y = c0684x.m2710Y();
            C2090k c2090kM2826b = ((a) c0684x.m2715Z().getValue()).m2826b();
            InterfaceC1393e interfaceC1393eM40187b = (c7918bM2710Y.m34142i() && c0684x.mo2717b().isAnnotationPresent(Metadata.class)) ? c2090kM2826b.m8095a().m40187b(c7918bM2710Y) : AbstractC1433y.m5290b(c2090kM2826b.m8096b(), c7918bM2710Y);
            return interfaceC1393eM40187b == null ? c0684x.m2708W(c7918bM2710Y, c2090kM2826b) : interfaceC1393eM40187b;
        }

        /* JADX INFO: renamed from: M */
        private final Collection m2732M() {
            Object objM2786b = this.f2268o.m2786b(this, f2256w[10]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: O */
        private final Collection m2733O() {
            Object objM2786b = this.f2269p.m2786b(this, f2256w[11]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: P */
        private final Collection m2734P() {
            Object objM2786b = this.f2270q.m2786b(this, f2256w[12]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: S */
        public static final Collection m2735S(C0684X c0684x) {
            return c0684x.m2818K(c0684x.m2718b0(), AbstractC0700d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: T */
        public static final Collection m2736T(C0684X c0684x) {
            return c0684x.m2818K(c0684x.m2720c0(), AbstractC0700d0.d.INHERITED);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: U */
        public static final List m2737U(a aVar) {
            Collection collectionM39737a = InterfaceC9265n.a.m39737a(aVar.m2774N().mo5209w0(), null, null, 3, null);
            ArrayList<InterfaceC1409m> arrayList = new ArrayList();
            for (Object obj : collectionM39737a) {
                if (!AbstractC8498i.m36715B((InterfaceC1409m) obj)) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (InterfaceC1409m interfaceC1409m : arrayList) {
                InterfaceC1393e interfaceC1393e = interfaceC1409m instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409m : null;
                Class clsM2906q = interfaceC1393e != null ? AbstractC0719j1.m2906q(interfaceC1393e) : null;
                C0684X c0684x = clsM2906q != null ? new C0684X(clsM2906q) : null;
                if (c0684x != null) {
                    arrayList2.add(c0684x);
                }
            }
            return arrayList2;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: V */
        public static final Object m2738V(a aVar, C0684X c0684x) throws IllegalAccessException {
            InterfaceC1393e interfaceC1393eM2774N = aVar.m2774N();
            if (interfaceC1393eM2774N.mo237i() != EnumC1395f.OBJECT) {
                return null;
            }
            Object obj = ((!interfaceC1393eM2774N.mo245z() || AbstractC0985e.m3687a(C0984d.f3050a, interfaceC1393eM2774N)) ? c0684x.mo2717b().getDeclaredField("INSTANCE") : c0684x.mo2717b().getEnclosingClass().getDeclaredField(interfaceC1393eM2774N.getName().m34183b())).get(null);
            Intrinsics.m34620e(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl");
            return obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: W */
        public static final String m2739W(C0684X c0684x) {
            if (c0684x.mo2717b().isAnonymousClass()) {
                return null;
            }
            C7918b c7918bM2710Y = c0684x.m2710Y();
            if (c7918bM2710Y.m34142i()) {
                return null;
            }
            return c7918bM2710Y.m34135a().m34147a();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: X */
        public static final List m2740X(a aVar) {
            Collection<InterfaceC1393e> collectionMo224J = aVar.m2774N().mo224J();
            Intrinsics.checkNotNullExpressionValue(collectionMo224J, "getSealedSubclasses(...)");
            ArrayList arrayList = new ArrayList();
            for (InterfaceC1393e interfaceC1393e : collectionMo224J) {
                Intrinsics.m34620e(interfaceC1393e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class clsM2906q = AbstractC0719j1.m2906q(interfaceC1393e);
                C0684X c0684x = clsM2906q != null ? new C0684X(clsM2906q) : null;
                if (c0684x != null) {
                    arrayList.add(c0684x);
                }
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Y */
        public static final String m2741Y(C0684X c0684x, a aVar) {
            if (c0684x.mo2717b().isAnonymousClass()) {
                return null;
            }
            C7918b c7918bM2710Y = c0684x.m2710Y();
            if (c7918bM2710Y.m34142i()) {
                return aVar.m2726B(c0684x.mo2717b());
            }
            String strM34183b = c7918bM2710Y.m34141h().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            return strM34183b;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: Z */
        public static final List m2742Z(a aVar, C0684X c0684x) {
            Collection<AbstractC0367S> collectionMo1399p = aVar.m2774N().mo240k().mo1399p();
            Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionMo1399p.size());
            for (AbstractC0367S abstractC0367S : collectionMo1399p) {
                Intrinsics.m34619d(abstractC0367S);
                arrayList.add(new C0679U0(abstractC0367S, new C0661L(abstractC0367S, aVar, c0684x)));
            }
            if (!AbstractC0989i.m3750v0(aVar.m2774N())) {
                if (arrayList.isEmpty()) {
                    AbstractC0382d0 abstractC0382d0M3781i = AbstractC9005e.m38595m(aVar.m2774N()).m3781i();
                    Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3781i, "getAnyType(...)");
                    arrayList.add(new C0679U0(abstractC0382d0M3781i, C0663M.f2218a));
                } else {
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        EnumC1395f enumC1395fMo237i = AbstractC8498i.m36731e(((C0679U0) it.next()).m2696y()).mo237i();
                        Intrinsics.checkNotNullExpressionValue(enumC1395fMo237i, "getKind(...)");
                        if (enumC1395fMo237i == EnumC1395f.INTERFACE || enumC1395fMo237i == EnumC1395f.ANNOTATION_CLASS) {
                        }
                    }
                    AbstractC0382d0 abstractC0382d0M3781i2 = AbstractC9005e.m38595m(aVar.m2774N()).m3781i();
                    Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3781i2, "getAnyType(...)");
                    arrayList.add(new C0679U0(abstractC0382d0M3781i2, C0663M.f2218a));
                }
            }
            return AbstractC1559a.m5853c(arrayList);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: a0 */
        public static final Type m2743a0(AbstractC0367S abstractC0367S, a aVar, C0684X c0684x) {
            InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
            if (!(interfaceC1399hMo267q instanceof InterfaceC1393e)) {
                throw new C0687Y0("Supertype not a class: " + interfaceC1399hMo267q);
            }
            Class clsM2906q = AbstractC0719j1.m2906q((InterfaceC1393e) interfaceC1399hMo267q);
            if (clsM2906q == null) {
                throw new C0687Y0("Unsupported superclass of " + aVar + ": " + interfaceC1399hMo267q);
            }
            if (Intrinsics.m34617b(c0684x.mo2717b().getSuperclass(), clsM2906q)) {
                Type genericSuperclass = c0684x.mo2717b().getGenericSuperclass();
                Intrinsics.m34619d(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = c0684x.mo2717b().getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            int iR = AbstractC7967j.m34466R(interfaces, clsM2906q);
            if (iR >= 0) {
                Type type = c0684x.mo2717b().getGenericInterfaces()[iR];
                Intrinsics.m34619d(type);
                return type;
            }
            throw new C0687Y0("No superclass of " + aVar + " in Java reflection for " + interfaceC1399hMo267q);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b0 */
        public static final Type m2744b0() {
            return Object.class;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c0 */
        public static final List m2745c0(a aVar, C0684X c0684x) {
            List<InterfaceC1410m0> listMo243u = aVar.m2774N().mo243u();
            Intrinsics.checkNotNullExpressionValue(listMo243u, "getDeclaredTypeParameters(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo243u, 10));
            for (InterfaceC1410m0 interfaceC1410m0 : listMo243u) {
                Intrinsics.m34619d(interfaceC1410m0);
                arrayList.add(new C0683W0(c0684x, interfaceC1410m0));
            }
            return arrayList;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: x */
        public static final List m2766x(a aVar) {
            return CollectionsKt.m34245C0(aVar.m2769H(), aVar.m2770I());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: y */
        public static final List m2767y(a aVar) {
            return CollectionsKt.m34245C0(aVar.m2773L(), aVar.m2733O());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: z */
        public static final List m2768z(a aVar) {
            return CollectionsKt.m34245C0(aVar.m2732M(), aVar.m2734P());
        }

        /* JADX INFO: renamed from: H */
        public final Collection m2769H() {
            Object objM2786b = this.f2271r.m2786b(this, f2256w[13]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: I */
        public final Collection m2770I() {
            Object objM2786b = this.f2272s.m2786b(this, f2256w[14]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: J */
        public final List m2771J() {
            Object objM2786b = this.f2258e.m2786b(this, f2256w[1]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (List) objM2786b;
        }

        /* JADX INFO: renamed from: K */
        public final Collection m2772K() {
            Object objM2786b = this.f2261h.m2786b(this, f2256w[4]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: L */
        public final Collection m2773L() {
            Object objM2786b = this.f2267n.m2786b(this, f2256w[9]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (Collection) objM2786b;
        }

        /* JADX INFO: renamed from: N */
        public final InterfaceC1393e m2774N() {
            Object objM2786b = this.f2257d.m2786b(this, f2256w[0]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (InterfaceC1393e) objM2786b;
        }

        /* JADX INFO: renamed from: Q */
        public final String m2775Q() {
            return (String) this.f2260g.m2786b(this, f2256w[3]);
        }

        /* JADX INFO: renamed from: R */
        public final String m2776R() {
            return (String) this.f2259f.m2786b(this, f2256w[2]);
        }
    }

    /* JADX INFO: renamed from: F8.X$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f2276a;

        static {
            int[] iArr = new int[C6200a.a.values().length];
            try {
                iArr[C6200a.a.FILE_FACADE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[C6200a.a.MULTIFILE_CLASS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[C6200a.a.MULTIFILE_CLASS_PART.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[C6200a.a.SYNTHETIC_CLASS.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[C6200a.a.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[C6200a.a.CLASS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f2276a = iArr;
        }
    }

    /* JADX INFO: renamed from: F8.X$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC9257f {
        c(C1871k c1871k, InterfaceC0205n interfaceC0205n) {
            super(interfaceC0205n, c1871k);
        }

        @Override // p586v9.AbstractC9257f
        /* JADX INFO: renamed from: j */
        protected List mo2777j() {
            return CollectionsKt.m34527m();
        }
    }

    /* JADX INFO: renamed from: F8.X$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    /* synthetic */ class d extends AbstractC8029k implements Function2 {

        /* JADX INFO: renamed from: a */
        public static final d f2277a = new d();

        d() {
            super(2, C9425K.class, "loadProperty", "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;", 0);
        }

        @Override // kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final InterfaceC1384Z invoke(C9425K p10, C6520o p11) {
            Intrinsics.checkNotNullParameter(p10, "p0");
            Intrinsics.checkNotNullParameter(p11, "p1");
            return p10.m40103u(p11);
        }
    }

    public C0684X(Class jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.f2254d = jClass;
        this.f2255e = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0641B(this));
    }

    /* JADX INFO: renamed from: V */
    private final InterfaceC1393e m2707V(C7918b c7918b, C2090k c2090k) {
        C1871k c1871k = new C1871k(new C1876p(c2090k.m8096b(), c7918b.m34139f()), c7918b.m34141h(), EnumC1364E.FINAL, EnumC1395f.CLASS, CollectionsKt.m34519e(c2090k.m8096b().mo2265o().m3780h().mo180s()), InterfaceC1400h0.f4611a, false, c2090k.m8095a().m40206u());
        c1871k.m7254I0(new c(c1871k, c2090k.m8095a().m40206u()), AbstractC7953V.m34364e(), null);
        return c1871k;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final InterfaceC1393e m2708W(C7918b c7918b, C2090k c2090k) {
        C6200a c6200aMo8082d;
        if (mo2717b().isSynthetic()) {
            return m2707V(c7918b, c2090k);
        }
        C2085f c2085fM8085a = C2085f.f7213c.m8085a(mo2717b());
        C6200a.a aVarM26557c = (c2085fM8085a == null || (c6200aMo8082d = c2085fM8085a.mo8082d()) == null) ? null : c6200aMo8082d.m26557c();
        switch (aVarM26557c == null ? -1 : b.f2276a[aVarM26557c.ordinal()]) {
            case -1:
            case 6:
                throw new C0687Y0("Unresolved class: " + mo2717b() + " (kind = " + aVarM26557c + ')');
            case 0:
            default:
                throw new C8206k();
            case 1:
            case 2:
            case 3:
            case 4:
                return m2707V(c7918b, c2090k);
            case 5:
                throw new C0687Y0("Unknown class: " + mo2717b() + " (kind = " + aVarM26557c + ')');
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: X */
    public static final a m2709X(C0684X c0684x) {
        return c0684x.new a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final C7918b m2710Y() {
        return C0707f1.f2310a.m2849c(mo2717b());
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: H */
    public Collection mo2711H() {
        InterfaceC1393e interfaceC1393eMo2702h = mo2702h();
        if (interfaceC1393eMo2702h.mo237i() == EnumC1395f.INTERFACE || interfaceC1393eMo2702h.mo237i() == EnumC1395f.OBJECT) {
            return CollectionsKt.m34527m();
        }
        Collection collectionMo234f = interfaceC1393eMo2702h.mo234f();
        Intrinsics.checkNotNullExpressionValue(collectionMo234f, "getConstructors(...)");
        return collectionMo234f;
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: I */
    public Collection mo2712I(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC9262k interfaceC9262kM2718b0 = m2718b0();
        EnumC2380d enumC2380d = EnumC2380d.FROM_REFLECTION;
        return CollectionsKt.m34245C0(interfaceC9262kM2718b0.mo257c(name, enumC2380d), m2720c0().mo257c(name, enumC2380d));
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: J */
    public InterfaceC1384Z mo2713J(int i10) {
        Class<?> declaringClass;
        if (Intrinsics.m34617b(mo2717b().getSimpleName(), "DefaultImpls") && (declaringClass = mo2717b().getDeclaringClass()) != null && declaringClass.isInterface()) {
            InterfaceC8064d interfaceC8064dM39845e = AbstractC9303a.m39845e(declaringClass);
            Intrinsics.m34620e(interfaceC8064dM39845e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((C0684X) interfaceC8064dM39845e).mo2713J(i10);
        }
        InterfaceC1393e interfaceC1393eMo2702h = mo2702h();
        C0074m c0074m = interfaceC1393eMo2702h instanceof C0074m ? (C0074m) interfaceC1393eMo2702h : null;
        if (c0074m != null) {
            C6508c c6508cM232c1 = c0074m.m232c1();
            AbstractC8296i.f classLocalVariable = AbstractC6878a.f27199j;
            Intrinsics.checkNotNullExpressionValue(classLocalVariable, "classLocalVariable");
            C6520o c6520o = (C6520o) AbstractC6771f.m29647b(c6508cM232c1, classLocalVariable, i10);
            if (c6520o != null) {
                return (InterfaceC1384Z) AbstractC0719j1.m2897h(mo2717b(), c6520o, c0074m.m231b1().m40221g(), c0074m.m231b1().m40224j(), c0074m.m233e1(), d.f2277a);
            }
        }
        return null;
    }

    @Override // p069F8.AbstractC0700d0
    /* JADX INFO: renamed from: M */
    public Collection mo2714M(C7922f name) {
        Intrinsics.checkNotNullParameter(name, "name");
        InterfaceC9262k interfaceC9262kM2718b0 = m2718b0();
        EnumC2380d enumC2380d = EnumC2380d.FROM_REFLECTION;
        return CollectionsKt.m34245C0(interfaceC9262kM2718b0.mo256a(name, enumC2380d), m2720c0().mo256a(name, enumC2380d));
    }

    /* JADX INFO: renamed from: Z */
    public final Lazy m2715Z() {
        return this.f2255e;
    }

    @Override // p069F8.InterfaceC0686Y
    /* JADX INFO: renamed from: a0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1393e mo2702h() {
        return ((a) this.f2255e.getValue()).m2774N();
    }

    @Override // kotlin.jvm.internal.InterfaceC8023e
    /* JADX INFO: renamed from: b */
    public Class mo2717b() {
        return this.f2254d;
    }

    /* JADX INFO: renamed from: b0 */
    public final InterfaceC9262k m2718b0() {
        return mo2702h().mo180s().mo1249p();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: c */
    public String mo2719c() {
        return ((a) this.f2255e.getValue()).m2775Q();
    }

    /* JADX INFO: renamed from: c0 */
    public final InterfaceC9262k m2720c0() {
        InterfaceC9262k interfaceC9262kMo228P = mo2702h().mo228P();
        Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo228P, "getStaticScope(...)");
        return interfaceC9262kMo228P;
    }

    public boolean equals(Object obj) {
        return (obj instanceof C0684X) && Intrinsics.m34617b(AbstractC9303a.m39843c(this), AbstractC9303a.m39843c((InterfaceC8064d) obj));
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: f */
    public Collection mo2721f() {
        return ((a) this.f2255e.getValue()).m2772K();
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        return ((a) this.f2255e.getValue()).m2771J();
    }

    public int hashCode() {
        return AbstractC9303a.m39843c(this).hashCode();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: l */
    public String mo2722l() {
        return ((a) this.f2255e.getValue()).m2776R();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: m */
    public boolean mo2723m() {
        return mo2702h().mo242m();
    }

    @Override // kotlin.reflect.InterfaceC8064d
    /* JADX INFO: renamed from: r */
    public boolean mo2724r(Object obj) {
        Integer numM8278g = AbstractC2182f.m8278g(mo2717b());
        if (numM8278g != null) {
            return C8015K.m34648m(obj, numM8278g.intValue());
        }
        Class clsM8282k = AbstractC2182f.m8282k(mo2717b());
        if (clsM8282k == null) {
            clsM8282k = mo2717b();
        }
        return clsM8282k.isInstance(obj);
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append("class ");
        C7918b c7918bM2710Y = m2710Y();
        C7919c c7919cM34139f = c7918bM2710Y.m34139f();
        if (c7919cM34139f.m34149c()) {
            str = "";
        } else {
            str = c7919cM34139f.m34147a() + '.';
        }
        sb2.append(str + StringsKt.m35008D(c7918bM2710Y.m34140g().m34147a(), '.', '$', false, 4, null));
        return sb2.toString();
    }
}
