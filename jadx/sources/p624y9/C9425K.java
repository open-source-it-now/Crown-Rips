package p624y9;

import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p010A9.C0056N;
import p010A9.C0057O;
import p010A9.C0058P;
import p010A9.C0061T;
import p010A9.C0062a;
import p010A9.C0064c;
import p010A9.C0074m;
import p022B9.InterfaceC0201j;
import p034C9.AbstractC0367S;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1373N;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1391d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1398g0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p153M8.InterfaceC1548h;
import p177O8.C1848L;
import p177O8.C1849M;
import p177O8.C1857V;
import p177O8.C1878r;
import p386f9.C6507b;
import p386f9.C6510e;
import p386f9.C6515j;
import p386f9.C6520o;
import p386f9.C6523r;
import p386f9.C6524s;
import p386f9.C6527v;
import p386f9.EnumC6516k;
import p386f9.EnumC6517l;
import p386f9.EnumC6530y;
import p410h9.AbstractC6767b;
import p410h9.AbstractC6772g;
import p410h9.C6774i;
import p449k9.C7922f;
import p474m9.InterfaceC8303p;
import p498o9.AbstractC8497h;
import p525q9.AbstractC8814g;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: y9.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9425K {

    /* JADX INFO: renamed from: a */
    private final C9455p f35308a;

    /* JADX INFO: renamed from: b */
    private final C9446g f35309b;

    public C9425K(C9455p c10) {
        Intrinsics.checkNotNullParameter(c10, "c");
        this.f35308a = c10;
        this.f35309b = new C9446g(c10.m40217c().m40202q(), c10.m40217c().m40203r());
    }

    /* JADX INFO: renamed from: A */
    private final InterfaceC1390c0 m40076A(C6523r c6523r, C9455p c9455p, InterfaceC1385a interfaceC1385a, int i10) {
        return AbstractC8497h.m36697b(interfaceC1385a, c9455p.m40223i().m40149u(c6523r), null, InterfaceC1548h.f5150g.m5836b(), i10);
    }

    /* JADX INFO: renamed from: B */
    private final List m40077B(List list, InterfaceC8303p interfaceC8303p, EnumC9443d enumC9443d) {
        InterfaceC1409m interfaceC1409mM40219e = this.f35308a.m40219e();
        Intrinsics.m34620e(interfaceC1409mM40219e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.CallableDescriptor");
        InterfaceC1385a interfaceC1385a = (InterfaceC1385a) interfaceC1409mM40219e;
        InterfaceC1409m interfaceC1409mMo230b = interfaceC1385a.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        AbstractC9428N abstractC9428NM40087i = m40087i(interfaceC1409mMo230b);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        int i10 = 0;
        for (Object obj : list) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            C6527v c6527v = (C6527v) obj;
            int iM28698L = c6527v.m28704R() ? c6527v.m28698L() : 0;
            InterfaceC1548h interfaceC1548hM5836b = (abstractC9428NM40087i == null || !AbstractC6767b.f26816c.mo29626d(iM28698L).booleanValue()) ? InterfaceC1548h.f5150g.m5836b() : new C0061T(this.f35308a.m40222h(), new C9422H(this, abstractC9428NM40087i, interfaceC8303p, enumC9443d, i10, c6527v));
            C7922f c7922fM40106b = AbstractC9426L.m40106b(this.f35308a.m40221g(), c6527v.m28699M());
            AbstractC0367S abstractC0367SM40149u = this.f35308a.m40223i().m40149u(AbstractC6772g.m29664q(c6527v, this.f35308a.m40224j()));
            Boolean boolMo29626d = AbstractC6767b.f26805H.mo29626d(iM28698L);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
            boolean zBooleanValue = boolMo29626d.booleanValue();
            Boolean boolMo29626d2 = AbstractC6767b.f26806I.mo29626d(iM28698L);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d2, "get(...)");
            boolean zBooleanValue2 = boolMo29626d2.booleanValue();
            Boolean boolMo29626d3 = AbstractC6767b.f26807J.mo29626d(iM28698L);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d3, "get(...)");
            boolean zBooleanValue3 = boolMo29626d3.booleanValue();
            C6523r c6523rM29667t = AbstractC6772g.m29667t(c6527v, this.f35308a.m40224j());
            AbstractC0367S abstractC0367SM40149u2 = c6523rM29667t != null ? this.f35308a.m40223i().m40149u(c6523rM29667t) : null;
            InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            InterfaceC1385a interfaceC1385a2 = interfaceC1385a;
            arrayList.add(new C1857V(interfaceC1385a2, null, i10, interfaceC1548hM5836b, c7922fM40106b, abstractC0367SM40149u, zBooleanValue, zBooleanValue2, zBooleanValue3, abstractC0367SM40149u2, NO_SOURCE));
            interfaceC1385a = interfaceC1385a2;
            i10 = i11;
        }
        return CollectionsKt.m34262T0(arrayList);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C */
    public static final List m40078C(C9425K c9425k, AbstractC9428N abstractC9428N, InterfaceC8303p interfaceC8303p, EnumC9443d enumC9443d, int i10, C6527v c6527v) {
        return CollectionsKt.m34262T0(c9425k.f35308a.m40217c().m40189d().mo25696l(abstractC9428N, interfaceC8303p, enumC9443d, i10, c6527v));
    }

    /* JADX INFO: renamed from: i */
    private final AbstractC9428N m40087i(InterfaceC1409m interfaceC1409m) {
        if (interfaceC1409m instanceof InterfaceC1373N) {
            return new AbstractC9428N.b(((InterfaceC1373N) interfaceC1409m).mo5180d(), this.f35308a.m40221g(), this.f35308a.m40224j(), this.f35308a.m40218d());
        }
        if (interfaceC1409m instanceof C0074m) {
            return ((C0074m) interfaceC1409m).m236g1();
        }
        return null;
    }

    /* JADX INFO: renamed from: j */
    private final InterfaceC1548h m40088j(InterfaceC8303p interfaceC8303p, int i10, EnumC9443d enumC9443d) {
        return !AbstractC6767b.f26816c.mo29626d(i10).booleanValue() ? InterfaceC1548h.f5150g.m5836b() : new C0061T(this.f35308a.m40222h(), new C9419E(this, interfaceC8303p, enumC9443d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final List m40089k(C9425K c9425k, InterfaceC8303p interfaceC8303p, EnumC9443d enumC9443d) {
        AbstractC9428N abstractC9428NM40087i = c9425k.m40087i(c9425k.f35308a.m40219e());
        List listT0 = abstractC9428NM40087i != null ? CollectionsKt.m34262T0(c9425k.f35308a.m40217c().m40189d().mo25692h(abstractC9428NM40087i, interfaceC8303p, enumC9443d)) : null;
        return listT0 == null ? CollectionsKt.m34527m() : listT0;
    }

    /* JADX INFO: renamed from: l */
    private final InterfaceC1390c0 m40090l() {
        InterfaceC1409m interfaceC1409mM40219e = this.f35308a.m40219e();
        InterfaceC1393e interfaceC1393e = interfaceC1409mM40219e instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mM40219e : null;
        if (interfaceC1393e != null) {
            return interfaceC1393e.mo5207H0();
        }
        return null;
    }

    /* JADX INFO: renamed from: m */
    private final InterfaceC1548h m40091m(C6520o c6520o, boolean z10) {
        return !AbstractC6767b.f26816c.mo29626d(c6520o.m28323f0()).booleanValue() ? InterfaceC1548h.f5150g.m5836b() : new C0061T(this.f35308a.m40222h(), new C9420F(this, z10, c6520o));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final List m40092n(C9425K c9425k, boolean z10, C6520o c6520o) {
        List listT0;
        AbstractC9428N abstractC9428NM40087i = c9425k.m40087i(c9425k.f35308a.m40219e());
        if (abstractC9428NM40087i != null) {
            listT0 = z10 ? CollectionsKt.m34262T0(c9425k.f35308a.m40217c().m40189d().mo25688c(abstractC9428NM40087i, c6520o)) : CollectionsKt.m34262T0(c9425k.f35308a.m40217c().m40189d().mo25689e(abstractC9428NM40087i, c6520o));
        } else {
            listT0 = null;
        }
        return listT0 == null ? CollectionsKt.m34527m() : listT0;
    }

    /* JADX INFO: renamed from: o */
    private final InterfaceC1548h m40093o(InterfaceC8303p interfaceC8303p, EnumC9443d enumC9443d) {
        return new C0062a(this.f35308a.m40222h(), new C9421G(this, interfaceC8303p, enumC9443d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final List m40094p(C9425K c9425k, InterfaceC8303p interfaceC8303p, EnumC9443d enumC9443d) {
        AbstractC9428N abstractC9428NM40087i = c9425k.m40087i(c9425k.f35308a.m40219e());
        List listMo25687a = abstractC9428NM40087i != null ? c9425k.f35308a.m40217c().m40189d().mo25687a(abstractC9428NM40087i, interfaceC8303p, enumC9443d) : null;
        return listMo25687a == null ? CollectionsKt.m34527m() : listMo25687a;
    }

    /* JADX INFO: renamed from: q */
    private final void m40095q(C0057O c0057o, InterfaceC1390c0 interfaceC1390c0, InterfaceC1390c0 interfaceC1390c1, List list, List list2, List list3, AbstractC0367S abstractC0367S, EnumC1364E enumC1364E, AbstractC1425u abstractC1425u, Map map) {
        c0057o.mo7181m1(interfaceC1390c0, interfaceC1390c1, list, list2, list3, abstractC0367S, enumC1364E, abstractC1425u, map);
    }

    /* JADX INFO: renamed from: t */
    private final int m40096t(int i10) {
        return (i10 & 63) + ((i10 >> 8) << 6);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final InterfaceC0201j m40097v(C9425K c9425k, C6520o c6520o, C0056N c0056n) {
        return c9425k.f35308a.m40222h().mo769f(new C9423I(c9425k, c6520o, c0056n));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final AbstractC8814g m40098w(C9425K c9425k, C6520o c6520o, C0056N c0056n) {
        AbstractC9428N abstractC9428NM40087i = c9425k.m40087i(c9425k.f35308a.m40219e());
        Intrinsics.m34619d(abstractC9428NM40087i);
        InterfaceC9444e interfaceC9444eM40189d = c9425k.f35308a.m40217c().m40189d();
        AbstractC0367S returnType = c0056n.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return (AbstractC8814g) interfaceC9444eM40189d.mo25674b(abstractC9428NM40087i, c6520o, returnType);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final InterfaceC0201j m40099x(C9425K c9425k, C6520o c6520o, C0056N c0056n) {
        return c9425k.f35308a.m40222h().mo769f(new C9424J(c9425k, c6520o, c0056n));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final AbstractC8814g m40100y(C9425K c9425k, C6520o c6520o, C0056N c0056n) {
        AbstractC9428N abstractC9428NM40087i = c9425k.m40087i(c9425k.f35308a.m40219e());
        Intrinsics.m34619d(abstractC9428NM40087i);
        InterfaceC9444e interfaceC9444eM40189d = c9425k.f35308a.m40217c().m40189d();
        AbstractC0367S returnType = c0056n.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        return (AbstractC8814g) interfaceC9444eM40189d.mo25675d(abstractC9428NM40087i, c6520o, returnType);
    }

    /* JADX INFO: renamed from: r */
    public final InterfaceC1391d m40101r(C6510e proto, boolean z10) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        InterfaceC1409m interfaceC1409mM40219e = this.f35308a.m40219e();
        Intrinsics.m34620e(interfaceC1409mM40219e, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
        InterfaceC1393e interfaceC1393e = (InterfaceC1393e) interfaceC1409mM40219e;
        int iM27962O = proto.m27962O();
        EnumC9443d enumC9443d = EnumC9443d.FUNCTION;
        C0064c c0064c = new C0064c(interfaceC1393e, null, m40088j(proto, iM27962O, enumC9443d), z10, InterfaceC1387b.a.DECLARATION, proto, this.f35308a.m40221g(), this.f35308a.m40224j(), this.f35308a.m40225k(), this.f35308a.m40218d(), null, UserVerificationMethods.USER_VERIFY_ALL, null);
        C9425K c9425kM40220f = C9455p.m40215b(this.f35308a, c0064c, CollectionsKt.m34527m(), null, null, null, null, 60, null).m40220f();
        List listM27965R = proto.m27965R();
        Intrinsics.checkNotNullExpressionValue(listM27965R, "getValueParameterList(...)");
        c0064c.m7250o1(c9425kM40220f.m40077B(listM27965R, proto, enumC9443d), AbstractC9430P.m40121a(C9429O.f35324a, (EnumC6530y) AbstractC6767b.f26817d.mo29626d(proto.m27962O())));
        c0064c.m7298e1(interfaceC1393e.mo180s());
        c0064c.m7291U0(interfaceC1393e.mo225K());
        c0064c.mo7293W0(!AbstractC6767b.f26828o.mo29626d(proto.m27962O()).booleanValue());
        return c0064c;
    }

    /* JADX INFO: renamed from: s */
    public final InterfaceC1398g0 m40102s(C6515j proto) {
        AbstractC0367S abstractC0367SM40149u;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int iM28156h0 = proto.m28172x0() ? proto.m28156h0() : m40096t(proto.m28158j0());
        EnumC9443d enumC9443d = EnumC9443d.FUNCTION;
        InterfaceC1548h interfaceC1548hM40088j = m40088j(proto, iM28156h0, enumC9443d);
        InterfaceC1548h interfaceC1548hM40093o = AbstractC6772g.m29654g(proto) ? m40093o(proto, enumC9443d) : InterfaceC1548h.f5150g.m5836b();
        C0057O c0057o = new C0057O(this.f35308a.m40219e(), null, interfaceC1548hM40088j, AbstractC9426L.m40106b(this.f35308a.m40221g(), proto.m28157i0()), AbstractC9430P.m40122b(C9429O.f35324a, (EnumC6516k) AbstractC6767b.f26829p.mo29626d(iM28156h0)), proto, this.f35308a.m40221g(), this.f35308a.m40224j(), Intrinsics.m34617b(AbstractC9005e.m38597o(this.f35308a.m40219e()).m34148b(AbstractC9426L.m40106b(this.f35308a.m40221g(), proto.m28157i0())), AbstractC9431Q.f35336a) ? C6774i.f26852b.m29671b() : this.f35308a.m40225k(), this.f35308a.m40218d(), null, UserVerificationMethods.USER_VERIFY_ALL, null);
        C9455p c9455p = this.f35308a;
        List listM28165q0 = proto.m28165q0();
        Intrinsics.checkNotNullExpressionValue(listM28165q0, "getTypeParameterList(...)");
        C9455p c9455pM40215b = C9455p.m40215b(c9455p, c0057o, listM28165q0, null, null, null, null, 60, null);
        C6523r c6523rM29658k = AbstractC6772g.m29658k(proto, this.f35308a.m40224j());
        InterfaceC1390c0 interfaceC1390c0M36704i = (c6523rM29658k == null || (abstractC0367SM40149u = c9455pM40215b.m40223i().m40149u(c6523rM29658k)) == null) ? null : AbstractC8497h.m36704i(c0057o, abstractC0367SM40149u, interfaceC1548hM40093o);
        InterfaceC1390c0 interfaceC1390c0M40090l = m40090l();
        List listM29650c = AbstractC6772g.m29650c(proto, this.f35308a.m40224j());
        ArrayList arrayList = new ArrayList();
        int i10 = 0;
        for (Object obj : listM29650c) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            InterfaceC1390c0 interfaceC1390c0M40076A = m40076A((C6523r) obj, c9455pM40215b, c0057o, i10);
            if (interfaceC1390c0M40076A != null) {
                arrayList.add(interfaceC1390c0M40076A);
            }
            i10 = i11;
        }
        List listM40147m = c9455pM40215b.m40223i().m40147m();
        C9425K c9425kM40220f = c9455pM40215b.m40220f();
        List listM28169u0 = proto.m28169u0();
        Intrinsics.checkNotNullExpressionValue(listM28169u0, "getValueParameterList(...)");
        List listM40077B = c9425kM40220f.m40077B(listM28169u0, proto, EnumC9443d.FUNCTION);
        AbstractC0367S abstractC0367SM40149u2 = c9455pM40215b.m40223i().m40149u(AbstractC6772g.m29660m(proto, this.f35308a.m40224j()));
        C9429O c9429o = C9429O.f35324a;
        m40095q(c0057o, interfaceC1390c0M36704i, interfaceC1390c0M40090l, arrayList, listM40147m, listM40077B, abstractC0367SM40149u2, c9429o.m40118b((EnumC6517l) AbstractC6767b.f26818e.mo29626d(iM28156h0)), AbstractC9430P.m40121a(c9429o, (EnumC6530y) AbstractC6767b.f26817d.mo29626d(iM28156h0)), AbstractC7944L.m34333i());
        Boolean boolMo29626d = AbstractC6767b.f26830q.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        c0057o.m7297d1(boolMo29626d.booleanValue());
        Boolean boolMo29626d2 = AbstractC6767b.f26831r.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d2, "get(...)");
        c0057o.m7295a1(boolMo29626d2.booleanValue());
        Boolean boolMo29626d3 = AbstractC6767b.f26834u.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d3, "get(...)");
        c0057o.m7292V0(boolMo29626d3.booleanValue());
        Boolean boolMo29626d4 = AbstractC6767b.f26832s.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d4, "get(...)");
        c0057o.m7296c1(boolMo29626d4.booleanValue());
        Boolean boolMo29626d5 = AbstractC6767b.f26833t.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d5, "get(...)");
        c0057o.m7300g1(boolMo29626d5.booleanValue());
        Boolean boolMo29626d6 = AbstractC6767b.f26835v.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d6, "get(...)");
        c0057o.m7299f1(boolMo29626d6.booleanValue());
        Boolean boolMo29626d7 = AbstractC6767b.f26836w.mo29626d(iM28156h0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d7, "get(...)");
        c0057o.m7291U0(boolMo29626d7.booleanValue());
        c0057o.mo7293W0(!AbstractC6767b.f26837x.mo29626d(iM28156h0).booleanValue());
        Pair pairMo40184a = this.f35308a.m40217c().m40193h().mo40184a(proto, c0057o, this.f35308a.m40224j(), c9455pM40215b.m40223i());
        if (pairMo40184a != null) {
            c0057o.m7289S0((InterfaceC1385a.a) pairMo40184a.m34239c(), pairMo40184a.m34240d());
        }
        return c0057o;
    }

    /* JADX INFO: renamed from: u */
    public final InterfaceC1384Z m40103u(C6520o proto) {
        AbstractC6767b.d dVar;
        C1848L c1848lM36699d;
        C1848L c1848l;
        boolean z10;
        C1849M c1849m;
        AbstractC0367S abstractC0367SM40149u;
        Intrinsics.checkNotNullParameter(proto, "proto");
        int iM28323f0 = proto.m28337t0() ? proto.m28323f0() : m40096t(proto.m28326i0());
        InterfaceC1409m interfaceC1409mM40219e = this.f35308a.m40219e();
        InterfaceC1548h interfaceC1548hM40088j = m40088j(proto, iM28323f0, EnumC9443d.PROPERTY);
        C9429O c9429o = C9429O.f35324a;
        EnumC1364E enumC1364EM40118b = c9429o.m40118b((EnumC6517l) AbstractC6767b.f26818e.mo29626d(iM28323f0));
        AbstractC1425u abstractC1425uM40121a = AbstractC9430P.m40121a(c9429o, (EnumC6530y) AbstractC6767b.f26817d.mo29626d(iM28323f0));
        Boolean boolMo29626d = AbstractC6767b.f26838y.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d, "get(...)");
        boolean zBooleanValue = boolMo29626d.booleanValue();
        C7922f c7922fM40106b = AbstractC9426L.m40106b(this.f35308a.m40221g(), proto.m28325h0());
        InterfaceC1387b.a aVarM40122b = AbstractC9430P.m40122b(c9429o, (EnumC6516k) AbstractC6767b.f26829p.mo29626d(iM28323f0));
        Boolean boolMo29626d2 = AbstractC6767b.f26800C.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d2, "get(...)");
        boolean zBooleanValue2 = boolMo29626d2.booleanValue();
        Boolean boolMo29626d3 = AbstractC6767b.f26799B.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d3, "get(...)");
        boolean zBooleanValue3 = boolMo29626d3.booleanValue();
        Boolean boolMo29626d4 = AbstractC6767b.f26802E.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d4, "get(...)");
        boolean zBooleanValue4 = boolMo29626d4.booleanValue();
        Boolean boolMo29626d5 = AbstractC6767b.f26803F.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d5, "get(...)");
        boolean zBooleanValue5 = boolMo29626d5.booleanValue();
        Boolean boolMo29626d6 = AbstractC6767b.f26804G.mo29626d(iM28323f0);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d6, "get(...)");
        int i10 = iM28323f0;
        C0056N c0056n = new C0056N(interfaceC1409mM40219e, null, interfaceC1548hM40088j, enumC1364EM40118b, abstractC1425uM40121a, zBooleanValue, c7922fM40106b, aVarM40122b, zBooleanValue2, zBooleanValue3, zBooleanValue4, zBooleanValue5, boolMo29626d6.booleanValue(), proto, this.f35308a.m40221g(), this.f35308a.m40224j(), this.f35308a.m40225k(), this.f35308a.m40218d());
        C9455p c9455p = this.f35308a;
        List listM28335r0 = proto.m28335r0();
        Intrinsics.checkNotNullExpressionValue(listM28335r0, "getTypeParameterList(...)");
        C9455p c9455pM40215b = C9455p.m40215b(c9455p, c0056n, listM28335r0, null, null, null, null, 60, null);
        Boolean boolMo29626d7 = AbstractC6767b.f26839z.mo29626d(i10);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d7, "get(...)");
        boolean zBooleanValue6 = boolMo29626d7.booleanValue();
        InterfaceC1548h interfaceC1548hM40093o = (zBooleanValue6 && AbstractC6772g.m29655h(proto)) ? m40093o(proto, EnumC9443d.PROPERTY_GETTER) : InterfaceC1548h.f5150g.m5836b();
        AbstractC0367S abstractC0367SM40149u2 = c9455pM40215b.m40223i().m40149u(AbstractC6772g.m29661n(proto, this.f35308a.m40224j()));
        List listM40147m = c9455pM40215b.m40223i().m40147m();
        InterfaceC1390c0 interfaceC1390c0M40090l = m40090l();
        C6523r c6523rM29659l = AbstractC6772g.m29659l(proto, this.f35308a.m40224j());
        InterfaceC1390c0 interfaceC1390c0M36704i = (c6523rM29659l == null || (abstractC0367SM40149u = c9455pM40215b.m40223i().m40149u(c6523rM29659l)) == null) ? null : AbstractC8497h.m36704i(c0056n, abstractC0367SM40149u, interfaceC1548hM40093o);
        List listM29651d = AbstractC6772g.m29651d(proto, this.f35308a.m40224j());
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM29651d, 10));
        int i11 = 0;
        for (Object obj : listM29651d) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.m34537w();
            }
            arrayList.add(m40076A((C6523r) obj, c9455pM40215b, c0056n, i11));
            i11 = i12;
        }
        c0056n.m7142Z0(abstractC0367SM40149u2, listM40147m, interfaceC1390c0M40090l, interfaceC1390c0M36704i, arrayList);
        Boolean boolMo29626d8 = AbstractC6767b.f26816c.mo29626d(i10);
        Intrinsics.checkNotNullExpressionValue(boolMo29626d8, "get(...)");
        boolean zBooleanValue7 = boolMo29626d8.booleanValue();
        AbstractC6767b.d dVar2 = AbstractC6767b.f26817d;
        EnumC6530y enumC6530y = (EnumC6530y) dVar2.mo29626d(i10);
        AbstractC6767b.d dVar3 = AbstractC6767b.f26818e;
        int iM29625b = AbstractC6767b.m29625b(zBooleanValue7, enumC6530y, (EnumC6517l) dVar3.mo29626d(i10), false, false, false);
        if (zBooleanValue6) {
            int iM28324g0 = proto.m28338u0() ? proto.m28324g0() : iM29625b;
            Boolean boolMo29626d9 = AbstractC6767b.f26808K.mo29626d(iM28324g0);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d9, "get(...)");
            boolean zBooleanValue8 = boolMo29626d9.booleanValue();
            Boolean boolMo29626d10 = AbstractC6767b.f26809L.mo29626d(iM28324g0);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d10, "get(...)");
            boolean zBooleanValue9 = boolMo29626d10.booleanValue();
            Boolean boolMo29626d11 = AbstractC6767b.f26810M.mo29626d(iM28324g0);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d11, "get(...)");
            boolean zBooleanValue10 = boolMo29626d11.booleanValue();
            InterfaceC1548h interfaceC1548hM40088j2 = m40088j(proto, iM28324g0, EnumC9443d.PROPERTY_GETTER);
            if (zBooleanValue8) {
                C9429O c9429o2 = C9429O.f35324a;
                dVar = dVar3;
                c1848lM36699d = new C1848L(c0056n, interfaceC1548hM40088j2, c9429o2.m40118b((EnumC6517l) dVar3.mo29626d(iM28324g0)), AbstractC9430P.m40121a(c9429o2, (EnumC6530y) dVar2.mo29626d(iM28324g0)), !zBooleanValue8, zBooleanValue9, zBooleanValue10, c0056n.mo2280i(), null, InterfaceC1400h0.f4611a);
            } else {
                dVar = dVar3;
                c1848lM36699d = AbstractC8497h.m36699d(c0056n, interfaceC1548hM40088j2);
                Intrinsics.m34619d(c1848lM36699d);
            }
            c1848lM36699d.m7170N0(c0056n.getReturnType());
        } else {
            c9455pM40215b = c9455pM40215b;
            dVar2 = dVar2;
            dVar = dVar3;
            c1848lM36699d = null;
        }
        if (AbstractC6767b.f26798A.mo29626d(i10).booleanValue()) {
            if (proto.m28312B0()) {
                iM29625b = proto.m28331n0();
            }
            int i13 = iM29625b;
            Boolean boolMo29626d12 = AbstractC6767b.f26808K.mo29626d(i13);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d12, "get(...)");
            boolean zBooleanValue11 = boolMo29626d12.booleanValue();
            Boolean boolMo29626d13 = AbstractC6767b.f26809L.mo29626d(i13);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d13, "get(...)");
            boolean zBooleanValue12 = boolMo29626d13.booleanValue();
            Boolean boolMo29626d14 = AbstractC6767b.f26810M.mo29626d(i13);
            Intrinsics.checkNotNullExpressionValue(boolMo29626d14, "get(...)");
            boolean zBooleanValue13 = boolMo29626d14.booleanValue();
            EnumC9443d enumC9443d = EnumC9443d.PROPERTY_SETTER;
            InterfaceC1548h interfaceC1548hM40088j3 = m40088j(proto, i13, enumC9443d);
            if (zBooleanValue11) {
                C9429O c9429o3 = C9429O.f35324a;
                c1848l = c1848lM36699d;
                z10 = true;
                C1849M c1849m2 = new C1849M(c0056n, interfaceC1548hM40088j3, c9429o3.m40118b((EnumC6517l) dVar.mo29626d(i13)), AbstractC9430P.m40121a(c9429o3, (EnumC6530y) dVar2.mo29626d(i13)), !zBooleanValue11, zBooleanValue12, zBooleanValue13, c0056n.mo2280i(), null, InterfaceC1400h0.f4611a);
                c1849m = c1849m2;
                c1849m.m7174O0((InterfaceC1424t0) CollectionsKt.m34248F0(C9455p.m40215b(c9455pM40215b, c1849m2, CollectionsKt.m34527m(), null, null, null, null, 60, null).m40220f().m40077B(CollectionsKt.m34519e(proto.m28332o0()), proto, enumC9443d)));
            } else {
                c1848l = c1848lM36699d;
                z10 = true;
                C1849M c1849mM36700e = AbstractC8497h.m36700e(c0056n, interfaceC1548hM40088j3, InterfaceC1548h.f5150g.m5836b());
                Intrinsics.m34619d(c1849mM36700e);
                c1849m = c1849mM36700e;
            }
        } else {
            c1848l = c1848lM36699d;
            z10 = true;
            c1849m = null;
        }
        if (AbstractC6767b.f26801D.mo29626d(i10).booleanValue()) {
            c0056n.m7217J0(new C9417C(this, proto, c0056n));
        }
        InterfaceC1409m interfaceC1409mM40219e2 = this.f35308a.m40219e();
        InterfaceC1393e interfaceC1393e = interfaceC1409mM40219e2 instanceof InterfaceC1393e ? (InterfaceC1393e) interfaceC1409mM40219e2 : null;
        if ((interfaceC1393e != null ? interfaceC1393e.mo237i() : null) == EnumC1395f.ANNOTATION_CLASS) {
            c0056n.m7217J0(new C9418D(this, proto, c0056n));
        }
        c0056n.m7137T0(c1848l, c1849m, new C1878r(m40091m(proto, false), c0056n), new C1878r(m40091m(proto, z10), c0056n));
        return c0056n;
    }

    /* JADX INFO: renamed from: z */
    public final InterfaceC1408l0 m40104z(C6524s proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        InterfaceC1548h.a aVar = InterfaceC1548h.f5150g;
        List<C6507b> listM28571T = proto.m28571T();
        Intrinsics.checkNotNullExpressionValue(listM28571T, "getAnnotationList(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM28571T, 10));
        for (C6507b c6507b : listM28571T) {
            C9446g c9446g = this.f35309b;
            Intrinsics.m34619d(c6507b);
            arrayList.add(c9446g.m40169a(c6507b, this.f35308a.m40221g()));
        }
        C0058P c0058p = new C0058P(this.f35308a.m40222h(), this.f35308a.m40219e(), aVar.m5835a(arrayList), AbstractC9426L.m40106b(this.f35308a.m40221g(), proto.m28578b0()), AbstractC9430P.m40121a(C9429O.f35324a, (EnumC6530y) AbstractC6767b.f26817d.mo29626d(proto.m28577a0())), proto, this.f35308a.m40221g(), this.f35308a.m40224j(), this.f35308a.m40225k(), this.f35308a.m40218d());
        C9455p c9455p = this.f35308a;
        List listM28581e0 = proto.m28581e0();
        Intrinsics.checkNotNullExpressionValue(listM28581e0, "getTypeParameterList(...)");
        C9455p c9455pM40215b = C9455p.m40215b(c9455p, c0058p, listM28581e0, null, null, null, null, 60, null);
        c0058p.m175U0(c9455pM40215b.m40223i().m40147m(), c9455pM40215b.m40223i().m40148o(AbstractC6772g.m29665r(proto, this.f35308a.m40224j()), false), c9455pM40215b.m40223i().m40148o(AbstractC6772g.m29652e(proto, this.f35308a.m40224j()), false));
        return c0058p;
    }
}
