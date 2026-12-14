package p129K8;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8009E;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p010A9.C0074m;
import p022B9.AbstractC0204m;
import p022B9.InterfaceC0192a;
import p022B9.InterfaceC0198g;
import p022B9.InterfaceC0200i;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.C0373Y;
import p105I8.AbstractC0989i;
import p141L8.AbstractC1365F;
import p141L8.AbstractC1421s;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1433y;
import p141L8.C1372M;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1367H;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p153M8.AbstractC1547g;
import p153M8.InterfaceC1548h;
import p154M9.AbstractC1560b;
import p154M9.C1569k;
import p165N8.AbstractC1747d;
import p165N8.InterfaceC1744a;
import p165N8.InterfaceC1746c;
import p177O8.AbstractC1844H;
import p177O8.C1871k;
import p237T8.EnumC2380d;
import p261V8.InterfaceC2732j;
import p297Y8.C3044n;
import p297Y8.C3056z;
import p359d9.AbstractC6048B;
import p359d9.AbstractC6049C;
import p359d9.C6052F;
import p386f9.C6515j;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7920d;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p462l8.C8206k;
import p498o9.C8504o;
import p524q8.AbstractC8800a;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;
import p624y9.AbstractC9426L;

/* JADX INFO: renamed from: K8.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1267u implements InterfaceC1744a, InterfaceC1746c {

    /* JADX INFO: renamed from: i */
    static final /* synthetic */ InterfaceC8071k[] f4158i = {C8010F.m34605h(new C8042x(C1267u.class, "settings", "getSettings()Lorg/jetbrains/kotlin/builtins/jvm/JvmBuiltIns$Settings;", 0)), C8010F.m34605h(new C8042x(C1267u.class, "cloneableType", "getCloneableType()Lorg/jetbrains/kotlin/types/SimpleType;", 0)), C8010F.m34605h(new C8042x(C1267u.class, "notConsideredDeprecation", "getNotConsideredDeprecation()Lorg/jetbrains/kotlin/descriptors/annotations/Annotations;", 0))};

    /* JADX INFO: renamed from: a */
    private final InterfaceC1367H f4159a;

    /* JADX INFO: renamed from: b */
    private final C1250d f4160b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0200i f4161c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0367S f4162d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0200i f4163e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC0192a f4164f;

    /* JADX INFO: renamed from: g */
    private final InterfaceC0200i f4165g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC0198g f4166h;

    /* JADX INFO: renamed from: K8.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum a {
        HIDDEN,
        VISIBLE,
        DEPRECATED_LIST_METHODS,
        NOT_CONSIDERED,
        DROP;


        /* JADX INFO: renamed from: i */
        private static final /* synthetic */ EnumEntries f4173i = AbstractC8800a.m37687a(m4759a());
    }

    /* JADX INFO: renamed from: K8.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f4174a;

        static {
            int[] iArr = new int[a.values().length];
            try {
                iArr[a.HIDDEN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[a.DEPRECATED_LIST_METHODS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[a.NOT_CONSIDERED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[a.DROP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[a.VISIBLE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            f4174a = iArr;
        }
    }

    /* JADX INFO: renamed from: K8.u$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC1844H {
        c(InterfaceC1367H interfaceC1367H, C7919c c7919c) {
            super(interfaceC1367H, c7919c);
        }

        @Override // p141L8.InterfaceC1373N
        /* JADX INFO: renamed from: E0, reason: merged with bridge method [inline-methods] */
        public InterfaceC9262k.b mo4761p() {
            return InterfaceC9262k.b.f34826b;
        }
    }

    /* JADX INFO: renamed from: K8.u$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC1560b.b {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ String f4175a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C8009E f4176b;

        d(String str, C8009E c8009e) {
            this.f4175a = str;
            this.f4176b = c8009e;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean mo4763c(InterfaceC1393e javaClassDescriptor) {
            Intrinsics.checkNotNullParameter(javaClassDescriptor, "javaClassDescriptor");
            String strM25624a = AbstractC6048B.m25624a(C6052F.f22910a, javaClassDescriptor, this.f4175a);
            C1270x c1270x = C1270x.f4180a;
            if (c1270x.m4774f().contains(strM25624a)) {
                this.f4176b.f30725a = a.HIDDEN;
            } else if (c1270x.m4777i().contains(strM25624a)) {
                this.f4176b.f30725a = a.VISIBLE;
            } else if (c1270x.m4771c().contains(strM25624a)) {
                this.f4176b.f30725a = a.DEPRECATED_LIST_METHODS;
            } else if (c1270x.m4772d().contains(strM25624a)) {
                this.f4176b.f30725a = a.DROP;
            }
            return this.f4176b.f30725a == null;
        }

        @Override // p154M9.AbstractC1560b.d
        /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
        public a mo4762a() {
            a aVar = (a) this.f4176b.f30725a;
            return aVar == null ? a.NOT_CONSIDERED : aVar;
        }
    }

    public C1267u(InterfaceC1367H moduleDescriptor, InterfaceC0205n storageManager, Function0 settingsComputation) {
        Intrinsics.checkNotNullParameter(moduleDescriptor, "moduleDescriptor");
        Intrinsics.checkNotNullParameter(storageManager, "storageManager");
        Intrinsics.checkNotNullParameter(settingsComputation, "settingsComputation");
        this.f4159a = moduleDescriptor;
        this.f4160b = C1250d.f4118a;
        this.f4161c = storageManager.mo767d(settingsComputation);
        this.f4162d = m4744q(storageManager);
        this.f4163e = storageManager.mo767d(new C1258l(this, storageManager));
        this.f4164f = storageManager.mo765b();
        this.f4165g = storageManager.mo767d(new C1259m(this));
        this.f4166h = storageManager.mo771h(new C1260n(this));
    }

    /* JADX INFO: renamed from: A */
    private final a m4724A(InterfaceC1434z interfaceC1434z) {
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1434z.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        Object objM5859b = AbstractC1560b.m5859b(CollectionsKt.m34519e((InterfaceC1393e) interfaceC1409mMo230b), new C1266t(this), new d(AbstractC6049C.m25627c(interfaceC1434z, false, false, 3, null), new C8009E()));
        Intrinsics.checkNotNullExpressionValue(objM5859b, "dfs(...)");
        return (a) objM5859b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final Iterable m4725B(C1267u c1267u, InterfaceC1393e interfaceC1393e) {
        Collection collectionMo1399p = interfaceC1393e.mo240k().mo1399p();
        Intrinsics.checkNotNullExpressionValue(collectionMo1399p, "getSupertypes(...)");
        ArrayList arrayList = new ArrayList();
        Iterator it = collectionMo1399p.iterator();
        while (it.hasNext()) {
            InterfaceC1399h interfaceC1399hMo267q = ((AbstractC0367S) it.next()).mo1242L0().mo267q();
            InterfaceC1393e interfaceC1393eM4752z = null;
            InterfaceC1399h interfaceC1399hMo2263a = interfaceC1399hMo267q != null ? interfaceC1399hMo267q.mo2263a() : null;
            InterfaceC1393e interfaceC1393e2 = interfaceC1399hMo2263a instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1399hMo2263a : null;
            if (interfaceC1393e2 != null && (interfaceC1393eM4752z = c1267u.m4752z(interfaceC1393e2)) == null) {
                interfaceC1393eM4752z = interfaceC1393e2;
            }
            if (interfaceC1393eM4752z != null) {
                arrayList.add(interfaceC1393eM4752z);
            }
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: C */
    private final InterfaceC1548h m4726C() {
        return (InterfaceC1548h) AbstractC0204m.m808a(this.f4165g, this, f4158i[2]);
    }

    /* JADX INFO: renamed from: D */
    private final C1257k.b m4727D() {
        return (C1257k.b) AbstractC0204m.m808a(this.f4161c, this, f4158i[0]);
    }

    /* JADX INFO: renamed from: E */
    private final boolean m4728E(InterfaceC1398g0 interfaceC1398g0, boolean z10) {
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1398g0.mo230b();
        Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        String strM25627c = AbstractC6049C.m25627c(interfaceC1398g0, false, false, 3, null);
        if (z10 ^ C1270x.f4180a.m4775g().contains(AbstractC6048B.m25624a(C6052F.f22910a, (InterfaceC1393e) interfaceC1409mMo230b, strM25627c))) {
            return true;
        }
        Boolean boolM5862e = AbstractC1560b.m5862e(CollectionsKt.m34519e(interfaceC1398g0), C1264r.f4155a, new C1265s(this));
        Intrinsics.checkNotNullExpressionValue(boolM5862e, "ifAny(...)");
        return boolM5862e.booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final Iterable m4729F(InterfaceC1387b interfaceC1387b) {
        return interfaceC1387b.mo2263a().mo2275e();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x001d  */
    /* JADX INFO: renamed from: G */
    public static final Boolean m4730G(C1267u c1267u, InterfaceC1387b interfaceC1387b) {
        boolean z10;
        if (interfaceC1387b.mo2280i() == InterfaceC1387b.a.DECLARATION) {
            C1250d c1250d = c1267u.f4160b;
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1387b.mo230b();
            Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (c1250d.m4699c((InterfaceC1393e) interfaceC1409mMo230b)) {
                z10 = true;
            } else {
                z10 = false;
            }
        } else {
            z10 = false;
        }
        return Boolean.valueOf(z10);
    }

    /* JADX INFO: renamed from: H */
    private final boolean m4731H(InterfaceC1407l interfaceC1407l, InterfaceC1393e interfaceC1393e) {
        if (interfaceC1407l.mo2278h().size() != 1) {
            return false;
        }
        List listMo2278h = interfaceC1407l.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        InterfaceC1399h interfaceC1399hMo267q = ((InterfaceC1424t0) CollectionsKt.m34248F0(listMo2278h)).getType().mo1242L0().mo267q();
        return Intrinsics.m34617b(interfaceC1399hMo267q != null ? AbstractC9005e.m38598p(interfaceC1399hMo267q) : null, AbstractC9005e.m38598p(interfaceC1393e));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public static final InterfaceC1548h m4732I(C1267u c1267u) {
        return InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34519e(AbstractC1547g.m5833c(c1267u.f4159a.mo2265o(), "This member is not fully supported by Kotlin compiler, so it may be absent or have different signature in next major version", null, null, true, 6, null)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final AbstractC0382d0 m4742o(C1267u c1267u, InterfaceC0205n interfaceC0205n) {
        return AbstractC1433y.m5292d(c1267u.m4727D().m4721a(), C1253g.f4122d.m4709a(), new C1372M(interfaceC0205n, c1267u.m4727D().m4721a())).mo180s();
    }

    /* JADX INFO: renamed from: p */
    private final InterfaceC1398g0 m4743p(C0074m c0074m, InterfaceC1398g0 interfaceC1398g0) {
        InterfaceC1434z.a aVarMo2237t = interfaceC1398g0.mo2237t();
        aVarMo2237t.mo2256r(c0074m);
        aVarMo2237t.mo2253o(AbstractC1423t.f4623e);
        aVarMo2237t.mo2245g(c0074m.mo180s());
        aVarMo2237t.mo2257s(c0074m.mo5207H0());
        InterfaceC1434z interfaceC1434zBuild = aVarMo2237t.build();
        Intrinsics.m34619d(interfaceC1434zBuild);
        return (InterfaceC1398g0) interfaceC1434zBuild;
    }

    /* JADX INFO: renamed from: q */
    private final AbstractC0367S m4744q(InterfaceC0205n interfaceC0205n) {
        C1871k c1871k = new C1871k(new c(this.f4159a, new C7919c("java.io")), C7922f.m34180f("Serializable"), EnumC1364E.ABSTRACT, EnumC1395f.INTERFACE, CollectionsKt.m34519e(new C0373Y(interfaceC0205n, new C1261o(this))), InterfaceC1400h0.f4611a, false, interfaceC0205n);
        c1871k.m7254I0(InterfaceC9262k.b.f34826b, AbstractC7953V.m34364e(), null);
        AbstractC0382d0 abstractC0382d0Mo180s = c1871k.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final AbstractC0367S m4745r(C1267u c1267u) {
        AbstractC0382d0 abstractC0382d0M3781i = c1267u.f4159a.mo2265o().m3781i();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3781i, "getAnyType(...)");
        return abstractC0382d0M3781i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final InterfaceC1548h m4746s(C1267u c1267u, Pair pair) {
        Intrinsics.checkNotNullParameter(pair, "<destruct>");
        String str = (String) pair.getFirst();
        String str2 = (String) pair.getSecond();
        return InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34519e(AbstractC1547g.m5832b(c1267u.f4159a.mo2265o(), '\'' + str + "()' member of List is redundant in Kotlin and might be removed soon. Please use '" + str2 + "()' stdlib extension instead", str2 + "()", "HIDDEN", false)));
    }

    /* JADX INFO: renamed from: t */
    private final Collection m4747t(InterfaceC1393e interfaceC1393e, Function1 function1) {
        C3044n c3044nM4752z = m4752z(interfaceC1393e);
        if (c3044nM4752z == null) {
            return CollectionsKt.m34527m();
        }
        Collection collectionM4702g = this.f4160b.m4702g(AbstractC9005e.m38597o(c3044nM4752z), C1248b.f4096h.m4675a());
        InterfaceC1393e interfaceC1393e2 = (InterfaceC1393e) CollectionsKt.m34300v0(collectionM4702g);
        if (interfaceC1393e2 == null) {
            return CollectionsKt.m34527m();
        }
        C1569k.b bVar = C1569k.f5256c;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionM4702g, 10));
        Iterator it = collectionM4702g.iterator();
        while (it.hasNext()) {
            arrayList.add(AbstractC9005e.m38597o((InterfaceC1393e) it.next()));
        }
        C1569k c1569kM5895b = bVar.m5895b(arrayList);
        boolean zM4699c = this.f4160b.m4699c(interfaceC1393e);
        InterfaceC9262k interfaceC9262kMo5206B0 = ((InterfaceC1393e) this.f4164f.mo757a(AbstractC9005e.m38597o(c3044nM4752z), new C1263q(c3044nM4752z, interfaceC1393e2))).mo5206B0();
        Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5206B0, "getUnsubstitutedMemberScope(...)");
        Iterable iterable = (Iterable) function1.invoke(interfaceC9262kMo5206B0);
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : iterable) {
            InterfaceC1398g0 interfaceC1398g0 = (InterfaceC1398g0) obj;
            if (interfaceC1398g0.mo2280i() == InterfaceC1387b.a.DECLARATION && interfaceC1398g0.getVisibility().m5282d() && !AbstractC0989i.m3738l0(interfaceC1398g0)) {
                Collection collectionMo2275e = interfaceC1398g0.mo2275e();
                Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
                if (collectionMo2275e == null || !collectionMo2275e.isEmpty()) {
                    Iterator it2 = collectionMo2275e.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            InterfaceC1409m interfaceC1409mMo230b = ((InterfaceC1434z) it2.next()).mo230b();
                            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
                            if (c1569kM5895b.contains(AbstractC9005e.m38597o(interfaceC1409mMo230b))) {
                            }
                        }
                    }
                }
                if (!m4728E(interfaceC1398g0, zM4699c)) {
                    arrayList2.add(obj);
                }
            }
        }
        return arrayList2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final InterfaceC1393e m4748u(C3044n c3044n, InterfaceC1393e interfaceC1393e) {
        InterfaceC2732j EMPTY = InterfaceC2732j.f9752a;
        Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
        return c3044n.m11754N0(EMPTY, interfaceC1393e);
    }

    /* JADX INFO: renamed from: v */
    private final AbstractC0382d0 m4749v() {
        return (AbstractC0382d0) AbstractC0204m.m808a(this.f4163e, this, f4158i[1]);
    }

    /* JADX INFO: renamed from: w */
    private static final boolean m4750w(InterfaceC1407l interfaceC1407l, C0348G0 c0348g0, InterfaceC1407l interfaceC1407l2) {
        return C8504o.m36800x(interfaceC1407l, interfaceC1407l2.mo177c(c0348g0)) == C8504o.i.a.OVERRIDABLE;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final Collection m4751x(C7922f c7922f, InterfaceC9262k it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.mo257c(c7922f, EnumC2380d.FROM_BUILTINS);
    }

    /* JADX INFO: renamed from: z */
    private final C3044n m4752z(InterfaceC1393e interfaceC1393e) {
        C7918b c7918bM4689n;
        C7919c c7919cM34135a;
        if (AbstractC0989i.m3725b0(interfaceC1393e) || !AbstractC0989i.m3716C0(interfaceC1393e)) {
            return null;
        }
        C7920d c7920dM38598p = AbstractC9005e.m38598p(interfaceC1393e);
        if (c7920dM38598p.m34163f() && (c7918bM4689n = C1249c.f4098a.m4689n(c7920dM38598p)) != null && (c7919cM34135a = c7918bM4689n.m34135a()) != null) {
            InterfaceC1393e interfaceC1393eM5253d = AbstractC1421s.m5253d(m4727D().m4721a(), c7919cM34135a, EnumC2380d.FROM_BUILTINS);
            if (interfaceC1393eM5253d instanceof C3044n) {
                return (C3044n) interfaceC1393eM5253d;
            }
        }
        return null;
    }

    @Override // p165N8.InterfaceC1746c
    /* JADX INFO: renamed from: a */
    public boolean mo4753a(InterfaceC1393e classDescriptor, InterfaceC1398g0 functionDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        Intrinsics.checkNotNullParameter(functionDescriptor, "functionDescriptor");
        C3044n c3044nM4752z = m4752z(classDescriptor);
        if (c3044nM4752z == null || !functionDescriptor.getAnnotations().mo188C0(AbstractC1747d.m6828a())) {
            return true;
        }
        if (!m4727D().m4722b()) {
            return false;
        }
        String strM25627c = AbstractC6049C.m25627c(functionDescriptor, false, false, 3, null);
        C3056z c3056zM11758S0 = c3044nM4752z.mo5206B0();
        C7922f name = functionDescriptor.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Collection collectionMo257c = c3056zM11758S0.mo257c(name, EnumC2380d.FROM_BUILTINS);
        if (collectionMo257c != null && collectionMo257c.isEmpty()) {
            return false;
        }
        Iterator it = collectionMo257c.iterator();
        while (it.hasNext()) {
            if (Intrinsics.m34617b(AbstractC6049C.m25627c((InterfaceC1398g0) it.next(), false, false, 3, null), strM25627c)) {
                return true;
            }
        }
        return false;
    }

    @Override // p165N8.InterfaceC1744a
    /* JADX INFO: renamed from: b */
    public Collection mo4754b(C7922f name, InterfaceC1393e classDescriptor) {
        InterfaceC1548h interfaceC1548h;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (Intrinsics.m34617b(name, C1247a.f4094e.m4672a()) && (classDescriptor instanceof C0074m) && AbstractC0989i.m3732f0(classDescriptor)) {
            C0074m c0074m = (C0074m) classDescriptor;
            List listM27840M0 = c0074m.m232c1().m27840M0();
            Intrinsics.checkNotNullExpressionValue(listM27840M0, "getFunctionList(...)");
            if (listM27840M0 == null || !listM27840M0.isEmpty()) {
                Iterator it = listM27840M0.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.m34617b(AbstractC9426L.m40106b(c0074m.m231b1().m40221g(), ((C6515j) it.next()).m28157i0()), C1247a.f4094e.m4672a())) {
                        return CollectionsKt.m34527m();
                    }
                }
            }
            return CollectionsKt.m34519e(m4743p(c0074m, (InterfaceC1398g0) CollectionsKt.m34247E0(m4749v().mo1249p().mo257c(name, EnumC2380d.FROM_BUILTINS))));
        }
        if (!m4727D().m4722b()) {
            return CollectionsKt.m34527m();
        }
        Collection<InterfaceC1398g0> collectionM4747t = m4747t(classDescriptor, new C1262p(name));
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1398g0 interfaceC1398g0 : collectionM4747t) {
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1398g0.mo230b();
            Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            InterfaceC1434z interfaceC1434zMo177c = interfaceC1398g0.mo177c(AbstractC1271y.m4780a((InterfaceC1393e) interfaceC1409mMo230b, classDescriptor).m1282c());
            Intrinsics.m34620e(interfaceC1434zMo177c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.SimpleFunctionDescriptor");
            InterfaceC1434z.a aVarMo2237t = ((InterfaceC1398g0) interfaceC1434zMo177c).mo2237t();
            aVarMo2237t.mo2256r(classDescriptor);
            aVarMo2237t.mo2257s(classDescriptor.mo5207H0());
            aVarMo2237t.mo2244f();
            int i10 = b.f4174a[m4724A(interfaceC1398g0).ordinal()];
            InterfaceC1398g0 interfaceC1398g1 = null;
            if (i10 != 1) {
                if (i10 == 2) {
                    C7922f name2 = interfaceC1398g0.getName();
                    if (Intrinsics.m34617b(name2, AbstractC1268v.f4177a)) {
                        interfaceC1548h = (InterfaceC1548h) this.f4166h.invoke(AbstractC8213r.m35247a(interfaceC1398g0.getName().m34183b(), "first"));
                    } else {
                        if (!Intrinsics.m34617b(name2, AbstractC1268v.f4178b)) {
                            throw new IllegalStateException(("Unexpected name: " + interfaceC1398g0.getName()).toString());
                        }
                        interfaceC1548h = (InterfaceC1548h) this.f4166h.invoke(AbstractC8213r.m35247a(interfaceC1398g0.getName().m34183b(), "last"));
                    }
                    aVarMo2237t.mo2250l(interfaceC1548h);
                } else if (i10 == 3) {
                    aVarMo2237t.mo2250l(m4726C());
                } else if (i10 != 4) {
                    if (i10 != 5) {
                        throw new C8206k();
                    }
                    Unit unit = Unit.f30640a;
                }
                InterfaceC1434z interfaceC1434zBuild = aVarMo2237t.build();
                Intrinsics.m34619d(interfaceC1434zBuild);
                interfaceC1398g1 = (InterfaceC1398g0) interfaceC1434zBuild;
            } else if (!AbstractC1365F.m5166a(classDescriptor)) {
                aVarMo2237t.mo2246h();
                InterfaceC1434z interfaceC1434zBuild2 = aVarMo2237t.build();
                Intrinsics.m34619d(interfaceC1434zBuild2);
                interfaceC1398g1 = (InterfaceC1398g0) interfaceC1434zBuild2;
            }
            if (interfaceC1398g1 != null) {
                arrayList.add(interfaceC1398g1);
            }
        }
        return arrayList;
    }

    @Override // p165N8.InterfaceC1744a
    /* JADX INFO: renamed from: d */
    public Collection mo4756d(InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        C7920d c7920dM38598p = AbstractC9005e.m38598p(classDescriptor);
        C1270x c1270x = C1270x.f4180a;
        if (c1270x.m4778j(c7920dM38598p)) {
            return CollectionsKt.m34530p(m4749v(), this.f4162d);
        }
        return c1270x.m4779k(c7920dM38598p) ? CollectionsKt.m34519e(this.f4162d) : CollectionsKt.m34527m();
    }

    @Override // p165N8.InterfaceC1744a
    /* JADX INFO: renamed from: e */
    public Collection mo4757e(InterfaceC1393e classDescriptor) {
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (classDescriptor.mo237i() != EnumC1395f.CLASS || !m4727D().m4722b()) {
            return CollectionsKt.m34527m();
        }
        C3044n c3044nM4752z = m4752z(classDescriptor);
        if (c3044nM4752z == null) {
            return CollectionsKt.m34527m();
        }
        InterfaceC1393e interfaceC1393eM4696f = C1250d.m4696f(this.f4160b, AbstractC9005e.m38597o(c3044nM4752z), C1248b.f4096h.m4675a(), null, 4, null);
        if (interfaceC1393eM4696f == null) {
            return CollectionsKt.m34527m();
        }
        C0348G0 c0348g0M1282c = AbstractC1271y.m4780a(interfaceC1393eM4696f, c3044nM4752z).m1282c();
        List listM11755P0 = c3044nM4752z.mo234f();
        ArrayList<InterfaceC1391d> arrayList = new ArrayList();
        for (Object obj : listM11755P0) {
            InterfaceC1391d interfaceC1391d = (InterfaceC1391d) obj;
            if (interfaceC1391d.getVisibility().m5282d()) {
                Collection collectionMo234f = interfaceC1393eM4696f.mo234f();
                Intrinsics.checkNotNullExpressionValue(collectionMo234f, "getConstructors(...)");
                if (collectionMo234f == null || !collectionMo234f.isEmpty()) {
                    Iterator it = collectionMo234f.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            InterfaceC1391d interfaceC1391d2 = (InterfaceC1391d) it.next();
                            Intrinsics.m34619d(interfaceC1391d2);
                            if (m4750w(interfaceC1391d2, c0348g0M1282c, interfaceC1391d)) {
                            }
                        }
                    }
                }
                if (!m4731H(interfaceC1391d, classDescriptor) && !AbstractC0989i.m3738l0(interfaceC1391d) && !C1270x.f4180a.m4773e().contains(AbstractC6048B.m25624a(C6052F.f22910a, c3044nM4752z, AbstractC6049C.m25627c(interfaceC1391d, false, false, 3, null)))) {
                    arrayList.add(obj);
                }
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
        for (InterfaceC1391d interfaceC1391d3 : arrayList) {
            InterfaceC1434z.a aVarMo2237t = interfaceC1391d3.mo2237t();
            aVarMo2237t.mo2256r(classDescriptor);
            aVarMo2237t.mo2245g(classDescriptor.mo180s());
            aVarMo2237t.mo2244f();
            aVarMo2237t.mo2240b(c0348g0M1282c.m1311j());
            if (!C1270x.f4180a.m4776h().contains(AbstractC6048B.m25624a(C6052F.f22910a, c3044nM4752z, AbstractC6049C.m25627c(interfaceC1391d3, false, false, 3, null)))) {
                aVarMo2237t.mo2250l(m4726C());
            }
            InterfaceC1434z interfaceC1434zBuild = aVarMo2237t.build();
            Intrinsics.m34620e(interfaceC1434zBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassConstructorDescriptor");
            arrayList2.add((InterfaceC1391d) interfaceC1434zBuild);
        }
        return arrayList2;
    }

    @Override // p165N8.InterfaceC1744a
    /* JADX INFO: renamed from: y, reason: merged with bridge method [inline-methods] */
    public Set mo4755c(InterfaceC1393e classDescriptor) {
        C3056z c3056zM11758S0;
        Set setMo292b;
        Intrinsics.checkNotNullParameter(classDescriptor, "classDescriptor");
        if (!m4727D().m4722b()) {
            return AbstractC7953V.m34364e();
        }
        C3044n c3044nM4752z = m4752z(classDescriptor);
        return (c3044nM4752z == null || (c3056zM11758S0 = c3044nM4752z.mo5206B0()) == null || (setMo292b = c3056zM11758S0.mo292b()) == null) ? AbstractC7953V.m34364e() : setMo292b;
    }
}
