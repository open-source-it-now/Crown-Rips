package p177O8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import p022B9.InterfaceC0201j;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0390h0;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p449k9.C7922f;
import p449k9.C7924h;
import p498o9.AbstractC8497h;
import p598w9.InterfaceC9310f;
import p598w9.InterfaceC9311g;

/* JADX INFO: renamed from: O8.T */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1855T extends AbstractC1879s implements InterfaceC1853Q {

    /* JADX INFO: renamed from: K */
    private final InterfaceC0205n f6612K;

    /* JADX INFO: renamed from: L */
    private final InterfaceC1408l0 f6613L;

    /* JADX INFO: renamed from: M */
    private final InterfaceC0201j f6614M;

    /* JADX INFO: renamed from: N */
    private InterfaceC1391d f6615N;

    /* JADX INFO: renamed from: P */
    static final /* synthetic */ InterfaceC8071k[] f6611P = {C8010F.m34605h(new C8042x(C1855T.class, "withDispatchReceiver", "getWithDispatchReceiver()Lorg/jetbrains/kotlin/descriptors/impl/TypeAliasConstructorDescriptor;", 0))};

    /* JADX INFO: renamed from: O */
    public static final a f6610O = new a(null);

    /* JADX INFO: renamed from: O8.T$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public final C0348G0 m7193c(InterfaceC1408l0 interfaceC1408l0) {
            if (interfaceC1408l0.mo179q() == null) {
                return null;
            }
            return C0348G0.m1302f(interfaceC1408l0.mo173T());
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1853Q m7194b(InterfaceC0205n storageManager, InterfaceC1408l0 typeAliasDescriptor, InterfaceC1391d constructor) {
            InterfaceC1391d interfaceC1391dMo177c;
            List listM;
            Intrinsics.checkNotNullParameter(storageManager, "storageManager");
            Intrinsics.checkNotNullParameter(typeAliasDescriptor, "typeAliasDescriptor");
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            C0348G0 c0348g0M7193c = m7193c(typeAliasDescriptor);
            if (c0348g0M7193c == null || (interfaceC1391dMo177c = constructor.mo177c(c0348g0M7193c)) == null) {
                return null;
            }
            InterfaceC1548h annotations = constructor.getAnnotations();
            InterfaceC1387b.a aVarMo2280i = constructor.mo2280i();
            Intrinsics.checkNotNullExpressionValue(aVarMo2280i, "getKind(...)");
            InterfaceC1400h0 interfaceC1400h0Mo239j = typeAliasDescriptor.mo239j();
            Intrinsics.checkNotNullExpressionValue(interfaceC1400h0Mo239j, "getSource(...)");
            C1855T c1855t = new C1855T(storageManager, typeAliasDescriptor, interfaceC1391dMo177c, null, annotations, aVarMo2280i, interfaceC1400h0Mo239j, null);
            List listM7279M0 = AbstractC1879s.m7279M0(c1855t, constructor.mo2278h(), c0348g0M7193c);
            if (listM7279M0 == null) {
                return null;
            }
            AbstractC0382d0 abstractC0382d0M1371c = AbstractC0357L.m1371c(interfaceC1391dMo177c.getReturnType().mo1379O0());
            AbstractC0382d0 abstractC0382d0Mo180s = typeAliasDescriptor.mo180s();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
            AbstractC0382d0 abstractC0382d0M1485j = AbstractC0390h0.m1485j(abstractC0382d0M1371c, abstractC0382d0Mo180s);
            InterfaceC1390c0 interfaceC1390c0Mo2274b0 = constructor.mo2274b0();
            InterfaceC1390c0 interfaceC1390c0M36704i = interfaceC1390c0Mo2274b0 != null ? AbstractC8497h.m36704i(c1855t, c0348g0M7193c.m1314n(interfaceC1390c0Mo2274b0.getType(), EnumC0362N0.INVARIANT), InterfaceC1548h.f5150g.m5836b()) : null;
            InterfaceC1393e interfaceC1393eMo179q = typeAliasDescriptor.mo179q();
            if (interfaceC1393eMo179q != null) {
                List listMo2283n0 = constructor.mo2283n0();
                Intrinsics.checkNotNullExpressionValue(listMo2283n0, "getContextReceiverParameters(...)");
                listM = new ArrayList(CollectionsKt.m34538x(listMo2283n0, 10));
                int i10 = 0;
                for (Object obj : listMo2283n0) {
                    int i11 = i10 + 1;
                    if (i10 < 0) {
                        CollectionsKt.m34537w();
                    }
                    InterfaceC1390c0 interfaceC1390c0 = (InterfaceC1390c0) obj;
                    AbstractC0367S abstractC0367SM1314n = c0348g0M7193c.m1314n(interfaceC1390c0.getType(), EnumC0362N0.INVARIANT);
                    InterfaceC9311g value = interfaceC1390c0.getValue();
                    Intrinsics.m34620e(value, "null cannot be cast to non-null type org.jetbrains.kotlin.resolve.scopes.receivers.ImplicitContextReceiver");
                    listM.add(AbstractC8497h.m36698c(interfaceC1393eMo179q, abstractC0367SM1314n, ((InterfaceC9310f) value).mo39847a(), InterfaceC1548h.f5150g.m5836b(), i10));
                    i10 = i11;
                }
            } else {
                listM = CollectionsKt.m34527m();
            }
            c1855t.mo7178P0(interfaceC1390c0M36704i, null, listM, typeAliasDescriptor.mo243u(), listM7279M0, abstractC0382d0M1485j, EnumC1364E.FINAL, typeAliasDescriptor.getVisibility());
            return c1855t;
        }

        private a() {
        }
    }

    public /* synthetic */ C1855T(InterfaceC0205n interfaceC0205n, InterfaceC1408l0 interfaceC1408l0, InterfaceC1391d interfaceC1391d, InterfaceC1853Q interfaceC1853Q, InterfaceC1548h interfaceC1548h, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC0205n, interfaceC1408l0, interfaceC1391d, interfaceC1853Q, interfaceC1548h, aVar, interfaceC1400h0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p1 */
    public static final C1855T m7185p1(C1855T c1855t, InterfaceC1391d interfaceC1391d) {
        InterfaceC0205n interfaceC0205n = c1855t.f6612K;
        InterfaceC1408l0 interfaceC1408l0M7190n1 = c1855t.m7190n1();
        InterfaceC1548h annotations = interfaceC1391d.getAnnotations();
        InterfaceC1387b.a aVarMo2280i = interfaceC1391d.mo2280i();
        Intrinsics.checkNotNullExpressionValue(aVarMo2280i, "getKind(...)");
        InterfaceC1400h0 interfaceC1400h0Mo239j = c1855t.m7190n1().mo239j();
        Intrinsics.checkNotNullExpressionValue(interfaceC1400h0Mo239j, "getSource(...)");
        C1855T c1855t2 = new C1855T(interfaceC0205n, interfaceC1408l0M7190n1, interfaceC1391d, c1855t, annotations, aVarMo2280i, interfaceC1400h0Mo239j);
        C0348G0 c0348g0M7193c = f6610O.m7193c(c1855t.m7190n1());
        if (c0348g0M7193c == null) {
            return null;
        }
        InterfaceC1390c0 interfaceC1390c0Mo2274b0 = interfaceC1391d.mo2274b0();
        InterfaceC1390c0 interfaceC1390c0Mo177c = interfaceC1390c0Mo2274b0 != null ? interfaceC1390c0Mo2274b0.mo177c(c0348g0M7193c) : null;
        List listMo2283n0 = interfaceC1391d.mo2283n0();
        Intrinsics.checkNotNullExpressionValue(listMo2283n0, "getContextReceiverParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2283n0, 10));
        Iterator it = listMo2283n0.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC1390c0) it.next()).mo177c(c0348g0M7193c));
        }
        c1855t2.mo7178P0(null, interfaceC1390c0Mo177c, arrayList, c1855t.m7190n1().mo243u(), c1855t.mo2278h(), c1855t.getReturnType(), EnumC1364E.FINAL, c1855t.m7190n1().getVisibility());
        return c1855t2;
    }

    @Override // p141L8.InterfaceC1407l
    /* JADX INFO: renamed from: A */
    public boolean mo5224A() {
        return mo7183l0().mo5224A();
    }

    @Override // p141L8.InterfaceC1407l
    /* JADX INFO: renamed from: B */
    public InterfaceC1393e mo5225B() {
        InterfaceC1393e interfaceC1393eMo5225B = mo7183l0().mo5225B();
        Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo5225B, "getConstructedClass(...)");
        return interfaceC1393eMo5225B;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1385a
    public AbstractC0367S getReturnType() {
        AbstractC0367S returnType = super.getReturnType();
        Intrinsics.m34619d(returnType);
        return returnType;
    }

    @Override // p141L8.InterfaceC1387b
    /* JADX INFO: renamed from: j1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1853Q mo2234C0(InterfaceC1409m newOwner, EnumC1364E modality, AbstractC1425u visibility, InterfaceC1387b.a kind, boolean z10) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(modality, "modality");
        Intrinsics.checkNotNullParameter(visibility, "visibility");
        Intrinsics.checkNotNullParameter(kind, "kind");
        InterfaceC1434z interfaceC1434zBuild = mo2237t().mo2256r(newOwner).mo2248j(modality).mo2253o(visibility).mo2242d(kind).mo2247i(z10).build();
        Intrinsics.m34620e(interfaceC1434zBuild, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC1853Q) interfaceC1434zBuild;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: k1, reason: merged with bridge method [inline-methods] */
    public C1855T mo168J0(InterfaceC1409m newOwner, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a kind, C7922f c7922f, InterfaceC1548h annotations, InterfaceC1400h0 source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        InterfaceC1387b.a aVar = InterfaceC1387b.a.DECLARATION;
        if (kind != aVar) {
            InterfaceC1387b.a aVar2 = InterfaceC1387b.a.SYNTHESIZED;
        }
        return new C1855T(this.f6612K, m7190n1(), mo7183l0(), this, annotations, aVar, source);
    }

    @Override // p177O8.InterfaceC1853Q
    /* JADX INFO: renamed from: l0 */
    public InterfaceC1391d mo7183l0() {
        return this.f6615N;
    }

    @Override // p177O8.AbstractC1874n, p141L8.InterfaceC1409m
    /* JADX INFO: renamed from: l1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1408l0 mo230b() {
        return m7190n1();
    }

    @Override // p177O8.AbstractC1874n
    /* JADX INFO: renamed from: m1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1853Q mo2263a() {
        InterfaceC1434z interfaceC1434zMo2263a = super.mo2263a();
        Intrinsics.m34620e(interfaceC1434zMo2263a, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptor");
        return (InterfaceC1853Q) interfaceC1434zMo2263a;
    }

    /* JADX INFO: renamed from: n1 */
    public InterfaceC1408l0 m7190n1() {
        return this.f6613L;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z, p141L8.InterfaceC1404j0
    /* JADX INFO: renamed from: o1, reason: merged with bridge method [inline-methods] */
    public InterfaceC1853Q mo177c(C0348G0 substitutor) {
        Intrinsics.checkNotNullParameter(substitutor, "substitutor");
        InterfaceC1434z interfaceC1434zMo177c = super.mo177c(substitutor);
        Intrinsics.m34620e(interfaceC1434zMo177c, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.impl.TypeAliasConstructorDescriptorImpl");
        C1855T c1855t = (C1855T) interfaceC1434zMo177c;
        C0348G0 c0348g0M1302f = C0348G0.m1302f(c1855t.getReturnType());
        Intrinsics.checkNotNullExpressionValue(c0348g0M1302f, "create(...)");
        InterfaceC1391d interfaceC1391dMo177c = mo7183l0().mo2263a().mo177c(c0348g0M1302f);
        if (interfaceC1391dMo177c == null) {
            return null;
        }
        c1855t.f6615N = interfaceC1391dMo177c;
        return c1855t;
    }

    private C1855T(InterfaceC0205n interfaceC0205n, InterfaceC1408l0 interfaceC1408l0, InterfaceC1391d interfaceC1391d, InterfaceC1853Q interfaceC1853Q, InterfaceC1548h interfaceC1548h, InterfaceC1387b.a aVar, InterfaceC1400h0 interfaceC1400h0) {
        super(interfaceC1408l0, interfaceC1853Q, interfaceC1548h, C7924h.f30525j, aVar, interfaceC1400h0);
        this.f6612K = interfaceC0205n;
        this.f6613L = interfaceC1408l0;
        m7290T0(m7190n1().mo220D0());
        this.f6614M = interfaceC0205n.mo769f(new C1854S(this, interfaceC1391d));
        this.f6615N = interfaceC1391d;
    }
}
