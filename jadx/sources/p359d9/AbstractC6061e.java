package p359d9;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p093H8.C0885a;
import p141L8.InterfaceC1400h0;
import p386f9.C6507b;
import p386f9.C6508c;
import p386f9.C6510e;
import p386f9.C6513h;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6525t;
import p386f9.C6527v;
import p410h9.AbstractC6767b;
import p410h9.AbstractC6771f;
import p410h9.AbstractC6772g;
import p410h9.C6768c;
import p410h9.C6773h;
import p410h9.InterfaceC6769d;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p436j9.C7796b;
import p436j9.C7802h;
import p449k9.C7918b;
import p449k9.C7919c;
import p449k9.C7922f;
import p474m9.AbstractC8296i;
import p474m9.InterfaceC8303p;
import p524q8.AbstractC8800a;
import p561t9.C9061d;
import p624y9.AbstractC9428N;
import p624y9.EnumC9443d;
import p624y9.InterfaceC9447h;

/* JADX INFO: renamed from: d9.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6061e implements InterfaceC9447h {

    /* JADX INFO: renamed from: b */
    public static final b f22946b = new b(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC6078v f22947a;

    /* JADX INFO: renamed from: d9.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a {
        /* JADX INFO: renamed from: a */
        public abstract Map mo25705a();
    }

    /* JADX INFO: renamed from: d9.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final InterfaceC6080x m25706a(AbstractC9428N container, boolean z10, boolean z11, Boolean bool, boolean z12, InterfaceC6078v kotlinClassFinder, C6768c metadataVersion) {
            AbstractC9428N.a aVarM40115h;
            Intrinsics.checkNotNullParameter(container, "container");
            Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
            Intrinsics.checkNotNullParameter(metadataVersion, "metadataVersion");
            if (z10) {
                if (bool == null) {
                    throw new IllegalStateException(("isConst should not be null for property (container=" + container + ')').toString());
                }
                if (container instanceof AbstractC9428N.a) {
                    AbstractC9428N.a aVar = (AbstractC9428N.a) container;
                    if (aVar.m40114g() == C6508c.c.INTERFACE) {
                        C7918b c7918bM40112e = aVar.m40112e();
                        C7922f c7922fM34180f = C7922f.m34180f("DefaultImpls");
                        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
                        return AbstractC6079w.m25804b(kotlinClassFinder, c7918bM40112e.m34137d(c7922fM34180f), metadataVersion);
                    }
                }
                if (bool.booleanValue() && (container instanceof AbstractC9428N.b)) {
                    InterfaceC1400h0 interfaceC1400h0M40110c = container.m40110c();
                    C6074r c6074r = interfaceC1400h0M40110c instanceof C6074r ? (C6074r) interfaceC1400h0M40110c : null;
                    C9061d c9061dM25767f = c6074r != null ? c6074r.m25767f() : null;
                    if (c9061dM25767f != null) {
                        C7918b.a aVar2 = C7918b.f30495d;
                        String strM38820f = c9061dM25767f.m38820f();
                        Intrinsics.checkNotNullExpressionValue(strM38820f, "getInternalName(...)");
                        return AbstractC6079w.m25804b(kotlinClassFinder, aVar2.m34146c(new C7919c(StringsKt.m35008D(strM38820f, '/', '.', false, 4, null))), metadataVersion);
                    }
                }
            }
            if (z11 && (container instanceof AbstractC9428N.a)) {
                AbstractC9428N.a aVar3 = (AbstractC9428N.a) container;
                if (aVar3.m40114g() == C6508c.c.COMPANION_OBJECT && (aVarM40115h = aVar3.m40115h()) != null && (aVarM40115h.m40114g() == C6508c.c.CLASS || aVarM40115h.m40114g() == C6508c.c.ENUM_CLASS || (z12 && (aVarM40115h.m40114g() == C6508c.c.INTERFACE || aVarM40115h.m40114g() == C6508c.c.ANNOTATION_CLASS)))) {
                    InterfaceC1400h0 interfaceC1400h0M40110c2 = aVarM40115h.m40110c();
                    C6082z c6082z = interfaceC1400h0M40110c2 instanceof C6082z ? (C6082z) interfaceC1400h0M40110c2 : null;
                    if (c6082z != null) {
                        return c6082z.m25805d();
                    }
                    return null;
                }
            }
            if (!(container instanceof AbstractC9428N.b) || !(container.m40110c() instanceof C6074r)) {
                return null;
            }
            InterfaceC1400h0 interfaceC1400h0M40110c3 = container.m40110c();
            Intrinsics.m34620e(interfaceC1400h0M40110c3, "null cannot be cast to non-null type org.jetbrains.kotlin.load.kotlin.JvmPackagePartSource");
            C6074r c6074r2 = (C6074r) interfaceC1400h0M40110c3;
            InterfaceC6080x interfaceC6080xM25768g = c6074r2.m25768g();
            return interfaceC6080xM25768g == null ? AbstractC6079w.m25804b(kotlinClassFinder, c6074r2.m25765d(), metadataVersion) : interfaceC6080xM25768g;
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: d9.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum c {
        PROPERTY,
        BACKING_FIELD,
        DELEGATE_FIELD;


        /* JADX INFO: renamed from: e */
        private static final /* synthetic */ EnumEntries f22952e = AbstractC8800a.m37687a(m25707a());
    }

    /* JADX INFO: renamed from: d9.e$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22953a;

        static {
            int[] iArr = new int[EnumC9443d.values().length];
            try {
                iArr[EnumC9443d.PROPERTY_GETTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC9443d.PROPERTY_SETTER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC9443d.PROPERTY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f22953a = iArr;
        }
    }

    public AbstractC6061e(InterfaceC6078v kotlinClassFinder) {
        Intrinsics.checkNotNullParameter(kotlinClassFinder, "kotlinClassFinder");
        this.f22947a = kotlinClassFinder;
    }

    /* JADX INFO: renamed from: A */
    private final InterfaceC6080x m25681A(AbstractC9428N.a aVar) {
        InterfaceC1400h0 interfaceC1400h0M40110c = aVar.m40110c();
        C6082z c6082z = interfaceC1400h0M40110c instanceof C6082z ? (C6082z) interfaceC1400h0M40110c : null;
        if (c6082z != null) {
            return c6082z.m25805d();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private final int m25682m(AbstractC9428N abstractC9428N, InterfaceC8303p interfaceC8303p) {
        if (interfaceC8303p instanceof C6515j) {
            return AbstractC6772g.m29654g((C6515j) interfaceC8303p) ? 1 : 0;
        }
        if (interfaceC8303p instanceof C6520o) {
            return AbstractC6772g.m29655h((C6520o) interfaceC8303p) ? 1 : 0;
        }
        if (!(interfaceC8303p instanceof C6510e)) {
            throw new UnsupportedOperationException("Unsupported message: " + interfaceC8303p.getClass());
        }
        Intrinsics.m34620e(abstractC9428N, "null cannot be cast to non-null type org.jetbrains.kotlin.serialization.deserialization.ProtoContainer.Class");
        AbstractC9428N.a aVar = (AbstractC9428N.a) abstractC9428N;
        if (aVar.m40114g() == C6508c.c.ENUM_CLASS) {
            return 2;
        }
        return aVar.m40116i() ? 1 : 0;
    }

    /* JADX INFO: renamed from: n */
    private final List m25683n(AbstractC9428N abstractC9428N, C6047A c6047a, boolean z10, boolean z11, Boolean bool, boolean z12) {
        InterfaceC6080x interfaceC6080xM25697p = m25697p(abstractC9428N, f22946b.m25706a(abstractC9428N, z10, z11, bool, z12, this.f22947a, mo25701v()));
        if (interfaceC6080xM25697p == null) {
            return CollectionsKt.m34527m();
        }
        List list = (List) mo25676q(interfaceC6080xM25697p).mo25705a().get(c6047a);
        return list == null ? CollectionsKt.m34527m() : list;
    }

    /* JADX INFO: renamed from: o */
    static /* synthetic */ List m25684o(AbstractC6061e abstractC6061e, AbstractC9428N abstractC9428N, C6047A c6047a, boolean z10, boolean z11, Boolean bool, boolean z12, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findClassAndLoadMemberAnnotations");
        }
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        if ((i10 & 8) != 0) {
            z11 = false;
        }
        if ((i10 & 16) != 0) {
            bool = null;
        }
        if ((i10 & 32) != 0) {
            z12 = false;
        }
        return abstractC6061e.m25683n(abstractC9428N, c6047a, z10, z11, bool, z12);
    }

    /* JADX INFO: renamed from: t */
    public static /* synthetic */ C6047A m25685t(AbstractC6061e abstractC6061e, InterfaceC8303p interfaceC8303p, InterfaceC6769d interfaceC6769d, C6773h c6773h, EnumC9443d enumC9443d, boolean z10, int i10, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getCallableSignature");
        }
        if ((i10 & 16) != 0) {
            z10 = false;
        }
        return abstractC6061e.m25699s(interfaceC8303p, interfaceC6769d, c6773h, enumC9443d, z10);
    }

    /* JADX INFO: renamed from: z */
    private final List m25686z(AbstractC9428N abstractC9428N, C6520o c6520o, c cVar) {
        Boolean boolMo29626d = AbstractC6767b.f26799B.mo29626d(c6520o.m28323f0());
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        boolMo29626d.booleanValue();
        boolean zM33919f = C7802h.m33919f(c6520o);
        if (cVar == c.PROPERTY) {
            C6047A c6047aM25709b = AbstractC6062f.m25709b(c6520o, abstractC9428N.m40109b(), abstractC9428N.m40111d(), false, true, false, 40, null);
            return c6047aM25709b == null ? CollectionsKt.m34527m() : m25684o(this, abstractC9428N, c6047aM25709b, true, false, boolMo29626d, zM33919f, 8, null);
        }
        C6047A c6047aM25709b2 = AbstractC6062f.m25709b(c6520o, abstractC9428N.m40109b(), abstractC9428N.m40111d(), true, false, false, 48, null);
        if (c6047aM25709b2 == null) {
            return CollectionsKt.m34527m();
        }
        return StringsKt.m34864Q(c6047aM25709b2.m25618a(), "$delegate", false, 2, null) != (cVar == c.DELEGATE_FIELD) ? CollectionsKt.m34527m() : m25683n(abstractC9428N, c6047aM25709b2, true, true, boolMo29626d, zM33919f);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: a */
    public List mo25687a(AbstractC9428N container, InterfaceC8303p proto, EnumC9443d kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        C6047A c6047aM25685t = m25685t(this, proto, container.m40109b(), container.m40111d(), kind, false, 16, null);
        return c6047aM25685t != null ? m25684o(this, container, C6047A.f22906b.m25623e(c6047aM25685t, 0), false, false, null, false, 60, null) : CollectionsKt.m34527m();
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: c */
    public List mo25688c(AbstractC9428N container, C6520o proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m25686z(container, proto, c.DELEGATE_FIELD);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: e */
    public List mo25689e(AbstractC9428N container, C6520o proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m25686z(container, proto, c.BACKING_FIELD);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: f */
    public List mo25690f(AbstractC9428N container, C6513h proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        return m25684o(this, container, C6047A.f22906b.m25619a(container.m40109b().getString(proto.m28050G()), C7796b.m33906b(((AbstractC9428N.a) container).m40112e().m34136b())), false, false, null, false, 60, null);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: g */
    public abstract Object mo25691g(C6507b c6507b, InterfaceC6769d interfaceC6769d);

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: h */
    public List mo25692h(AbstractC9428N container, InterfaceC8303p proto, EnumC9443d kind) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (kind == EnumC9443d.PROPERTY) {
            return m25686z(container, (C6520o) proto, c.PROPERTY);
        }
        C6047A c6047aM25685t = m25685t(this, proto, container.m40109b(), container.m40111d(), kind, false, 16, null);
        return c6047aM25685t == null ? CollectionsKt.m34527m() : m25684o(this, container, c6047aM25685t, false, false, null, false, 60, null);
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: i */
    public List mo25693i(C6525t proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objM35711v = proto.m35711v(AbstractC6878a.f27197h);
        Intrinsics.checkNotNullExpressionValue(objM35711v, "getExtension(...)");
        Iterable<C6507b> iterable = (Iterable) objM35711v;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterable, 10));
        for (C6507b c6507b : iterable) {
            Intrinsics.m34619d(c6507b);
            arrayList.add(mo25691g(c6507b, nameResolver));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: j */
    public List mo25694j(C6523r proto, InterfaceC6769d nameResolver) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Object objM35711v = proto.m35711v(AbstractC6878a.f27195f);
        Intrinsics.checkNotNullExpressionValue(objM35711v, "getExtension(...)");
        Iterable<C6507b> iterable = (Iterable) objM35711v;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(iterable, 10));
        for (C6507b c6507b : iterable) {
            Intrinsics.m34619d(c6507b);
            arrayList.add(mo25691g(c6507b, nameResolver));
        }
        return arrayList;
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: k */
    public List mo25695k(AbstractC9428N.a container) {
        Intrinsics.checkNotNullParameter(container, "container");
        InterfaceC6080x interfaceC6080xM25681A = m25681A(container);
        if (interfaceC6080xM25681A != null) {
            ArrayList arrayList = new ArrayList(1);
            interfaceC6080xM25681A.mo8080b(new e(arrayList), m25698r(interfaceC6080xM25681A));
            return arrayList;
        }
        throw new IllegalStateException(("Class for loading annotations is not found: " + container.mo40108a()).toString());
    }

    @Override // p624y9.InterfaceC9447h
    /* JADX INFO: renamed from: l */
    public List mo25696l(AbstractC9428N container, InterfaceC8303p callableProto, EnumC9443d kind, int i10, C6527v proto) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(callableProto, "callableProto");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(proto, "proto");
        C6047A c6047aM25685t = m25685t(this, callableProto, container.m40109b(), container.m40111d(), kind, false, 16, null);
        if (c6047aM25685t == null) {
            return CollectionsKt.m34527m();
        }
        return m25684o(this, container, C6047A.f22906b.m25623e(c6047aM25685t, i10 + m25682m(container, callableProto)), false, false, null, false, 60, null);
    }

    /* JADX INFO: renamed from: p */
    protected final InterfaceC6080x m25697p(AbstractC9428N container, InterfaceC6080x interfaceC6080x) {
        Intrinsics.checkNotNullParameter(container, "container");
        if (interfaceC6080x != null) {
            return interfaceC6080x;
        }
        if (container instanceof AbstractC9428N.a) {
            return m25681A((AbstractC9428N.a) container);
        }
        return null;
    }

    /* JADX INFO: renamed from: q */
    protected abstract a mo25676q(InterfaceC6080x interfaceC6080x);

    /* JADX INFO: renamed from: r */
    protected byte[] m25698r(InterfaceC6080x kotlinClass) {
        Intrinsics.checkNotNullParameter(kotlinClass, "kotlinClass");
        return null;
    }

    /* JADX INFO: renamed from: s */
    protected final C6047A m25699s(InterfaceC8303p proto, InterfaceC6769d nameResolver, C6773h typeTable, EnumC9443d kind, boolean z10) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        Intrinsics.checkNotNullParameter(nameResolver, "nameResolver");
        Intrinsics.checkNotNullParameter(typeTable, "typeTable");
        Intrinsics.checkNotNullParameter(kind, "kind");
        if (proto instanceof C6510e) {
            C6047A.a aVar = C6047A.f22906b;
            AbstractC7798d.b bVarM33928b = C7802h.f30168a.m33928b((C6510e) proto, nameResolver, typeTable);
            if (bVarM33928b == null) {
                return null;
            }
            return aVar.m25620b(bVarM33928b);
        }
        if (proto instanceof C6515j) {
            C6047A.a aVar2 = C6047A.f22906b;
            AbstractC7798d.b bVarM33930e = C7802h.f30168a.m33930e((C6515j) proto, nameResolver, typeTable);
            if (bVarM33930e == null) {
                return null;
            }
            return aVar2.m25620b(bVarM33930e);
        }
        if (proto instanceof C6520o) {
            AbstractC8296i.f propertySignature = AbstractC6878a.f27193d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            AbstractC6878a.d dVar = (AbstractC6878a.d) AbstractC6771f.m29646a((AbstractC8296i.d) proto, propertySignature);
            if (dVar == null) {
                return null;
            }
            int i10 = d.f22953a[kind.ordinal()];
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return AbstractC6062f.m25708a((C6520o) proto, nameResolver, typeTable, true, true, z10);
                }
                if (!dVar.m30048I()) {
                    return null;
                }
                C6047A.a aVar3 = C6047A.f22906b;
                AbstractC6878a.c cVarM30043D = dVar.m30043D();
                Intrinsics.checkNotNullExpressionValue(cVarM30043D, "getSetter(...)");
                return aVar3.m25621c(nameResolver, cVarM30043D);
            }
            if (dVar.m30047H()) {
                C6047A.a aVar4 = C6047A.f22906b;
                AbstractC6878a.c cVarM30042C = dVar.m30042C();
                Intrinsics.checkNotNullExpressionValue(cVarM30042C, "getGetter(...)");
                return aVar4.m25621c(nameResolver, cVarM30042C);
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: u */
    protected final InterfaceC6078v m25700u() {
        return this.f22947a;
    }

    /* JADX INFO: renamed from: v */
    public abstract C6768c mo25701v();

    /* JADX INFO: renamed from: w */
    protected final boolean m25702w(C7918b classId) {
        InterfaceC6080x interfaceC6080xM25804b;
        Intrinsics.checkNotNullParameter(classId, "classId");
        return classId.m34138e() != null && Intrinsics.m34617b(classId.m34141h().m34183b(), "Container") && (interfaceC6080xM25804b = AbstractC6079w.m25804b(this.f22947a, classId, mo25701v())) != null && C0885a.f2843a.m3395c(interfaceC6080xM25804b);
    }

    /* JADX INFO: renamed from: x */
    protected abstract InterfaceC6080x.a mo25703x(C7918b c7918b, InterfaceC1400h0 interfaceC1400h0, List list);

    /* JADX INFO: renamed from: y */
    protected final InterfaceC6080x.a m25704y(C7918b annotationClassId, InterfaceC1400h0 source, List result) {
        Intrinsics.checkNotNullParameter(annotationClassId, "annotationClassId");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(result, "result");
        if (C0885a.f2843a.m3394b().contains(annotationClassId)) {
            return null;
        }
        return mo25703x(annotationClassId, source, result);
    }

    /* JADX INFO: renamed from: d9.e$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e implements InterfaceC6080x.c {

        /* JADX INFO: renamed from: b */
        final /* synthetic */ ArrayList f22955b;

        e(ArrayList arrayList) {
            this.f22955b = arrayList;
        }

        @Override // p359d9.InterfaceC6080x.c
        /* JADX INFO: renamed from: b */
        public InterfaceC6080x.a mo3397b(C7918b classId, InterfaceC1400h0 source) {
            Intrinsics.checkNotNullParameter(classId, "classId");
            Intrinsics.checkNotNullParameter(source, "source");
            return AbstractC6061e.this.m25704y(classId, source, this.f22955b);
        }

        @Override // p359d9.InterfaceC6080x.c
        /* JADX INFO: renamed from: a */
        public void mo3396a() {
        }
    }
}
