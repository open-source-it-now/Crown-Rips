package p624y9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.AbstractC8092j;
import p010A9.C0060S;
import p010A9.C0062a;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0390h0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0392i0;
import p034C9.C0396k0;
import p034C9.C0410r0;
import p034C9.C0423y;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0408q0;
import p034C9.InterfaceC0418v0;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p105I8.AbstractC0988h;
import p105I8.AbstractC0989i;
import p105I8.C0995o;
import p141L8.AbstractC1433y;
import p141L8.InterfaceC1385a;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1548h;
import p386f9.C6523r;
import p386f9.C6525t;
import p410h9.AbstractC6767b;
import p410h9.AbstractC6772g;
import p449k9.C7918b;
import p449k9.C7919c;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: y9.X */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C9437X {

    /* JADX INFO: renamed from: a */
    private final C9455p f35344a;

    /* JADX INFO: renamed from: b */
    private final C9437X f35345b;

    /* JADX INFO: renamed from: c */
    private final String f35346c;

    /* JADX INFO: renamed from: d */
    private final String f35347d;

    /* JADX INFO: renamed from: e */
    private final Function1 f35348e;

    /* JADX INFO: renamed from: f */
    private final Function1 f35349f;

    /* JADX INFO: renamed from: g */
    private final Map f35350g;

    public C9437X(C9455p c10, C9437X c9437x, List typeParameterProtos, String debugName, String containerPresentableName) {
        Map linkedHashMap;
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(typeParameterProtos, "typeParameterProtos");
        Intrinsics.checkNotNullParameter(debugName, "debugName");
        Intrinsics.checkNotNullParameter(containerPresentableName, "containerPresentableName");
        this.f35344a = c10;
        this.f35345b = c9437x;
        this.f35346c = debugName;
        this.f35347d = containerPresentableName;
        this.f35348e = c10.m40222h().mo772i(new C9432S(this));
        this.f35349f = c10.m40222h().mo772i(new C9433T(this));
        if (typeParameterProtos.isEmpty()) {
            linkedHashMap = AbstractC7944L.m34333i();
        } else {
            linkedHashMap = new LinkedHashMap();
            Iterator it = typeParameterProtos.iterator();
            int i10 = 0;
            while (it.hasNext()) {
                C6525t c6525t = (C6525t) it.next();
                linkedHashMap.put(Integer.valueOf(c6525t.m28627N()), new C0060S(this.f35344a, c6525t, i10));
                i10++;
            }
        }
        this.f35350g = linkedHashMap;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final int m40123A(C6523r it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.m28467V();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final InterfaceC1399h m40129f(C9437X c9437x, int i10) {
        return c9437x.m40130g(i10);
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC1399h m40130g(int i10) {
        C7918b c7918bM40105a = AbstractC9426L.m40105a(this.f35344a.m40221g(), i10);
        return c7918bM40105a.m34142i() ? this.f35344a.m40217c().m40187b(c7918bM40105a) : AbstractC1433y.m5291c(this.f35344a.m40217c().m40202q(), c7918bM40105a);
    }

    /* JADX INFO: renamed from: h */
    private final AbstractC0382d0 m40131h(int i10) {
        if (AbstractC9426L.m40105a(this.f35344a.m40221g(), i10).m34142i()) {
            return this.f35344a.m40217c().m40200o().mo40075a();
        }
        return null;
    }

    /* JADX INFO: renamed from: i */
    private final InterfaceC1399h m40132i(int i10) {
        C7918b c7918bM40105a = AbstractC9426L.m40105a(this.f35344a.m40221g(), i10);
        if (c7918bM40105a.m34142i()) {
            return null;
        }
        return AbstractC1433y.m5294f(this.f35344a.m40217c().m40202q(), c7918bM40105a);
    }

    /* JADX INFO: renamed from: j */
    private final AbstractC0382d0 m40133j(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2) {
        AbstractC0989i abstractC0989iM3417n = AbstractC0889d.m3417n(abstractC0367S);
        InterfaceC1548h annotations = abstractC0367S.getAnnotations();
        AbstractC0367S abstractC0367SM3702k = AbstractC0988h.m3702k(abstractC0367S);
        List listM3696e = AbstractC0988h.m3696e(abstractC0367S);
        List listB0 = CollectionsKt.m34277b0(AbstractC0988h.m3704m(abstractC0367S), 1);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listB0, 10));
        Iterator it = listB0.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0338B0) it.next()).getType());
        }
        return AbstractC0988h.m3693b(abstractC0989iM3417n, annotations, abstractC0367SM3702k, listM3696e, arrayList, null, abstractC0367S2, true).mo1262P0(abstractC0367S.mo1243M0());
    }

    /* JADX INFO: renamed from: k */
    private final AbstractC0382d0 m40134k(C0410r0 c0410r0, InterfaceC0418v0 interfaceC0418v0, List list, boolean z10) {
        List list2;
        AbstractC0382d0 abstractC0382d0M40135l;
        int size;
        int size2 = interfaceC0418v0.getParameters().size() - list.size();
        if (size2 != 0) {
            abstractC0382d0M40135l = null;
            if (size2 == 1 && (size = list.size() - 1) >= 0) {
                InterfaceC0418v0 interfaceC0418v0Mo240k = interfaceC0418v0.mo1398o().m3775Y(size).mo240k();
                Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
                list2 = list;
                abstractC0382d0M40135l = C0370V.m1412k(c0410r0, interfaceC0418v0Mo240k, list2, z10, null, 16, null);
            } else {
                list2 = list;
            }
        } else {
            list2 = list;
            abstractC0382d0M40135l = m40135l(c0410r0, interfaceC0418v0, list2, z10);
        }
        return abstractC0382d0M40135l == null ? C0564l.f1952a.m2308f(EnumC0563k.f1900U, list2, interfaceC0418v0, new String[0]) : abstractC0382d0M40135l;
    }

    /* JADX INFO: renamed from: l */
    private final AbstractC0382d0 m40135l(C0410r0 c0410r0, InterfaceC0418v0 interfaceC0418v0, List list, boolean z10) {
        AbstractC0382d0 abstractC0382d0M1412k = C0370V.m1412k(c0410r0, interfaceC0418v0, list, z10, null, 16, null);
        if (AbstractC0988h.m3708q(abstractC0382d0M1412k)) {
            return m40141t(abstractC0382d0M1412k);
        }
        return null;
    }

    /* JADX INFO: renamed from: n */
    private final InterfaceC1410m0 m40136n(int i10) {
        InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) this.f35350g.get(Integer.valueOf(i10));
        if (interfaceC1410m0 != null) {
            return interfaceC1410m0;
        }
        C9437X c9437x = this.f35345b;
        if (c9437x != null) {
            return c9437x.m40136n(i10);
        }
        return null;
    }

    /* JADX INFO: renamed from: p */
    private static final List m40137p(C6523r c6523r, C9437X c9437x) {
        List listM28468W = c6523r.m28468W();
        Intrinsics.checkNotNullExpressionValue(listM28468W, "getArgumentList(...)");
        C6523r c6523rM29657j = AbstractC6772g.m29657j(c6523r, c9437x.f35344a.m40224j());
        List listM40137p = c6523rM29657j != null ? m40137p(c6523rM29657j, c9437x) : null;
        if (listM40137p == null) {
            listM40137p = CollectionsKt.m34527m();
        }
        return CollectionsKt.m34245C0(listM28468W, listM40137p);
    }

    /* JADX INFO: renamed from: q */
    public static /* synthetic */ AbstractC0382d0 m40138q(C9437X c9437x, C6523r c6523r, boolean z10, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            z10 = true;
        }
        return c9437x.m40148o(c6523r, z10);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: r */
    public static final List m40139r(C9437X c9437x, C6523r c6523r) {
        return c9437x.f35344a.m40217c().m40189d().mo25694j(c6523r, c9437x.f35344a.m40221g());
    }

    /* JADX INFO: renamed from: s */
    private final C0410r0 m40140s(List list, InterfaceC1548h interfaceC1548h, InterfaceC0418v0 interfaceC0418v0, InterfaceC1409m interfaceC1409m) {
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0408q0) it.next()).mo1547a(interfaceC1548h, interfaceC0418v0, interfaceC1409m));
        }
        return C0410r0.f1427b.m1559j(CollectionsKt.m34540z(arrayList));
    }

    /* JADX INFO: renamed from: t */
    private final AbstractC0382d0 m40141t(AbstractC0367S abstractC0367S) {
        AbstractC0367S type;
        InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) CollectionsKt.m34301w0(AbstractC0988h.m3704m(abstractC0367S));
        if (interfaceC0338B0 == null || (type = interfaceC0338B0.getType()) == null) {
            return null;
        }
        InterfaceC1399h interfaceC1399hMo267q = type.mo1242L0().mo267q();
        C7919c c7919cM38597o = interfaceC1399hMo267q != null ? AbstractC9005e.m38597o(interfaceC1399hMo267q) : null;
        if (type.mo1240J0().size() != 1 || (!Intrinsics.m34617b(c7919cM38597o, C0995o.f3133v) && !Intrinsics.m34617b(c7919cM38597o, AbstractC9438Y.f35352a))) {
            return (AbstractC0382d0) abstractC0367S;
        }
        AbstractC0367S type2 = ((InterfaceC0338B0) CollectionsKt.m34248F0(type.mo1240J0())).getType();
        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
        InterfaceC1409m interfaceC1409mM40219e = this.f35344a.m40219e();
        InterfaceC1385a interfaceC1385a = interfaceC1409mM40219e instanceof InterfaceC1385a ? (InterfaceC1385a) interfaceC1409mM40219e : null;
        return Intrinsics.m34617b(interfaceC1385a != null ? AbstractC9005e.m38593k(interfaceC1385a) : null, AbstractC9431Q.f35336a) ? m40133j(abstractC0367S, type2) : m40133j(abstractC0367S, type2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final InterfaceC1399h m40142v(C9437X c9437x, int i10) {
        return c9437x.m40132i(i10);
    }

    /* JADX INFO: renamed from: w */
    private final InterfaceC0338B0 m40143w(InterfaceC1410m0 interfaceC1410m0, C6523r.b bVar) {
        if (bVar.m28510y() == C6523r.b.c.STAR) {
            return interfaceC1410m0 == null ? new C0392i0(this.f35344a.m40217c().m40202q().mo2265o()) : new C0396k0(interfaceC1410m0);
        }
        C9429O c9429o = C9429O.f35324a;
        C6523r.b.c cVarM28510y = bVar.m28510y();
        Intrinsics.checkNotNullExpressionValue(cVarM28510y, "getProjection(...)");
        EnumC0362N0 enumC0362N0M40119c = c9429o.m40119c(cVarM28510y);
        C6523r c6523rM29663p = AbstractC6772g.m29663p(bVar, this.f35344a.m40224j());
        return c6523rM29663p == null ? new C0342D0(C0564l.m2302d(EnumC0563k.f1874E0, bVar.toString())) : new C0342D0(enumC0362N0M40119c, m40149u(c6523rM29663p));
    }

    /* JADX INFO: renamed from: x */
    private final InterfaceC0418v0 m40144x(C6523r c6523r) {
        InterfaceC1399h interfaceC1399hM40145y;
        Object next;
        if (c6523r.m28483m0()) {
            interfaceC1399hM40145y = (InterfaceC1399h) this.f35348e.invoke(Integer.valueOf(c6523r.m28469X()));
            if (interfaceC1399hM40145y == null) {
                interfaceC1399hM40145y = m40145y(this, c6523r, c6523r.m28469X());
            }
        } else if (c6523r.m28492v0()) {
            interfaceC1399hM40145y = m40136n(c6523r.m28479i0());
            if (interfaceC1399hM40145y == null) {
                return C0564l.f1952a.m2307e(EnumC0563k.f1898S, String.valueOf(c6523r.m28479i0()), this.f35347d);
            }
        } else if (c6523r.m28493w0()) {
            String string = this.f35344a.m40221g().getString(c6523r.m28480j0());
            Iterator it = m40147m().iterator();
            do {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
            } while (!Intrinsics.m34617b(((InterfaceC1410m0) next).getName().m34183b(), string));
            interfaceC1399hM40145y = (InterfaceC1410m0) next;
            if (interfaceC1399hM40145y == null) {
                return C0564l.f1952a.m2307e(EnumC0563k.f1899T, string, this.f35344a.m40219e().toString());
            }
        } else {
            if (!c6523r.m28491u0()) {
                return C0564l.f1952a.m2307e(EnumC0563k.f1902W, new String[0]);
            }
            interfaceC1399hM40145y = (InterfaceC1399h) this.f35349f.invoke(Integer.valueOf(c6523r.m28478h0()));
            if (interfaceC1399hM40145y == null) {
                interfaceC1399hM40145y = m40145y(this, c6523r, c6523r.m28478h0());
            }
        }
        InterfaceC0418v0 interfaceC0418v0Mo240k = interfaceC1399hM40145y.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return interfaceC0418v0Mo240k;
    }

    /* JADX INFO: renamed from: y */
    private static final InterfaceC1393e m40145y(C9437X c9437x, C6523r c6523r, int i10) {
        C7918b c7918bM40105a = AbstractC9426L.m40105a(c9437x.f35344a.m40221g(), i10);
        List listR = AbstractC8092j.m34804R(AbstractC8092j.m34795I(AbstractC8092j.m34781n(c6523r, new C9435V(c9437x)), C9436W.f35343a));
        int iV = AbstractC8092j.m34807v(AbstractC8092j.m34781n(c7918bM40105a, new C8042x() { // from class: y9.X.a
            @Override // kotlin.jvm.internal.C8042x, kotlin.reflect.InterfaceC8073m
            public Object get(Object obj) {
                return ((C7918b) obj).m34138e();
            }
        }));
        while (listR.size() < iV) {
            listR.add(0);
        }
        return c9437x.f35344a.m40217c().m40203r().m5174d(c7918bM40105a, listR);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final C6523r m40146z(C9437X c9437x, C6523r it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return AbstractC6772g.m29657j(it, c9437x.f35344a.m40224j());
    }

    /* JADX INFO: renamed from: m */
    public final List m40147m() {
        return CollectionsKt.m34262T0(this.f35350g.values());
    }

    /* JADX INFO: renamed from: o */
    public final AbstractC0382d0 m40148o(C6523r proto, boolean z10) {
        AbstractC0382d0 abstractC0382d0M1608c;
        AbstractC0382d0 abstractC0382d0M1485j;
        Intrinsics.checkNotNullParameter(proto, "proto");
        AbstractC0382d0 abstractC0382d0M40131h = proto.m28483m0() ? m40131h(proto.m28469X()) : proto.m28491u0() ? m40131h(proto.m28478h0()) : null;
        if (abstractC0382d0M40131h != null) {
            return abstractC0382d0M40131h;
        }
        InterfaceC0418v0 interfaceC0418v0M40144x = m40144x(proto);
        if (C0564l.m2303m(interfaceC0418v0M40144x.mo267q())) {
            return C0564l.f1952a.m2306c(EnumC0563k.f1949z0, interfaceC0418v0M40144x, interfaceC0418v0M40144x.toString());
        }
        C0062a c0062a = new C0062a(this.f35344a.m40222h(), new C9434U(this, proto));
        C0410r0 c0410r0M40140s = m40140s(this.f35344a.m40217c().m40207v(), c0062a, interfaceC0418v0M40144x, this.f35344a.m40219e());
        List listM40137p = m40137p(proto, this);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM40137p, 10));
        int i10 = 0;
        for (Object obj : listM40137p) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            List parameters = interfaceC0418v0M40144x.getParameters();
            Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
            arrayList.add(m40143w((InterfaceC1410m0) CollectionsKt.m34290l0(parameters, i10), (C6523r.b) obj));
            i10 = i11;
        }
        List listT0 = CollectionsKt.m34262T0(arrayList);
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0M40144x.mo267q();
        if (z10 && (interfaceC1399hMo267q instanceof InterfaceC1408l0)) {
            AbstractC0382d0 abstractC0382d0M1404c = C0370V.m1404c((InterfaceC1408l0) interfaceC1399hMo267q, listT0);
            abstractC0382d0M1608c = abstractC0382d0M1404c.mo1262P0(AbstractC0371W.m1421b(abstractC0382d0M1404c) || proto.m28475e0()).mo1263R0(m40140s(this.f35344a.m40217c().m40207v(), InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34243A0(c0062a, abstractC0382d0M1404c.getAnnotations())), interfaceC0418v0M40144x, this.f35344a.m40219e()));
        } else if (AbstractC6767b.f26814a.mo29626d(proto.m28471a0()).booleanValue()) {
            abstractC0382d0M1608c = m40134k(c0410r0M40140s, interfaceC0418v0M40144x, listT0, proto.m28475e0());
        } else {
            AbstractC0382d0 abstractC0382d0M1412k = C0370V.m1412k(c0410r0M40140s, interfaceC0418v0M40144x, listT0, proto.m28475e0(), null, 16, null);
            if (AbstractC6767b.f26815b.mo29626d(proto.m28471a0()).booleanValue()) {
                abstractC0382d0M1608c = C0423y.a.m1608c(C0423y.f1462d, abstractC0382d0M1412k, true, false, 4, null);
                if (abstractC0382d0M1608c == null) {
                    throw new IllegalStateException(("null DefinitelyNotNullType for '" + abstractC0382d0M1412k + '\'').toString());
                }
            } else {
                abstractC0382d0M1608c = abstractC0382d0M1412k;
            }
        }
        C6523r c6523rM29648a = AbstractC6772g.m29648a(proto, this.f35344a.m40224j());
        return (c6523rM29648a == null || (abstractC0382d0M1485j = AbstractC0390h0.m1485j(abstractC0382d0M1608c, m40148o(c6523rM29648a, false))) == null) ? abstractC0382d0M1608c : abstractC0382d0M1485j;
    }

    public String toString() {
        String str;
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f35346c);
        if (this.f35345b == null) {
            str = "";
        } else {
            str = ". Child of " + this.f35345b.f35346c;
        }
        sb2.append(str);
        return sb2.toString();
    }

    /* JADX INFO: renamed from: u */
    public final AbstractC0367S m40149u(C6523r proto) {
        Intrinsics.checkNotNullParameter(proto, "proto");
        if (!proto.m28485o0()) {
            return m40148o(proto, true);
        }
        String string = this.f35344a.m40221g().getString(proto.m28472b0());
        AbstractC0382d0 abstractC0382d0M40138q = m40138q(this, proto, false, 2, null);
        C6523r c6523rM29653f = AbstractC6772g.m29653f(proto, this.f35344a.m40224j());
        Intrinsics.m34619d(c6523rM29653f);
        return this.f35344a.m40217c().m40198m().mo25764a(proto, string, abstractC0382d0M40138q, m40138q(this, c6523rM29653f, false, 2, null));
    }
}
