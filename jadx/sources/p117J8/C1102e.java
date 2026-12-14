package p117J8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0348G0;
import p034C9.EnumC0362N0;
import p105I8.AbstractC0988h;
import p118J9.C1125t;
import p141L8.AbstractC1423t;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1548h;
import p177O8.AbstractC1879s;
import p177O8.C1851O;
import p177O8.C1857V;
import p449k9.C7922f;

/* JADX INFO: renamed from: J8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C1102e extends C1851O {

    /* JADX INFO: renamed from: K */
    public static final a f3541K = new a(null);

    /* JADX INFO: renamed from: J8.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: b */
        private final InterfaceC1424t0 m4197b(C1102e c1102e, int i10, InterfaceC1410m0 interfaceC1410m0) {
            String lowerCase;
            String strM34183b = interfaceC1410m0.getName().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            if (Intrinsics.m34617b(strM34183b, "T")) {
                lowerCase = "instance";
            } else if (Intrinsics.m34617b(strM34183b, "E")) {
                lowerCase = "receiver";
            } else {
                lowerCase = strM34183b.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            }
            InterfaceC1548h interfaceC1548hM5836b = InterfaceC1548h.f5150g.m5836b();
            C7922f c7922fM34180f = C7922f.m34180f(lowerCase);
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            AbstractC0382d0 abstractC0382d0Mo180s = interfaceC1410m0.mo180s();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
            InterfaceC1400h0 NO_SOURCE = InterfaceC1400h0.f4611a;
            Intrinsics.checkNotNullExpressionValue(NO_SOURCE, "NO_SOURCE");
            return new C1857V(c1102e, null, i10, interfaceC1548hM5836b, c7922fM34180f, abstractC0382d0Mo180s, false, false, false, null, NO_SOURCE);
        }

        /* JADX INFO: renamed from: a */
        public final C1102e m4198a(C1099b functionClass, boolean z10) {
            Intrinsics.checkNotNullParameter(functionClass, "functionClass");
            List listMo243u = functionClass.mo243u();
            C1102e c1102e = new C1102e(functionClass, null, InterfaceC1387b.a.DECLARATION, z10, null);
            InterfaceC1390c0 interfaceC1390c0Mo5207H0 = functionClass.mo5207H0();
            List listM = CollectionsKt.m34527m();
            List listM2 = CollectionsKt.m34527m();
            ArrayList arrayList = new ArrayList();
            for (Object obj : listMo243u) {
                if (((InterfaceC1410m0) obj).mo5205n() != EnumC0362N0.IN_VARIANCE) {
                    break;
                }
                arrayList.add(obj);
            }
            Iterable<IndexedValue> iterableB1 = CollectionsKt.m34278b1(arrayList);
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(iterableB1, 10));
            for (IndexedValue indexedValue : iterableB1) {
                arrayList2.add(C1102e.f3541K.m4197b(c1102e, indexedValue.m34322c(), (InterfaceC1410m0) indexedValue.m34323d()));
            }
            c1102e.mo7178P0(null, interfaceC1390c0Mo5207H0, listM, listM2, arrayList2, ((InterfaceC1410m0) CollectionsKt.m34299u0(listMo243u)).mo180s(), EnumC1364E.ABSTRACT, AbstractC1423t.f4623e);
            c1102e.mo7294X0(true);
            return c1102e;
        }

        private a() {
        }
    }

    public /* synthetic */ C1102e(InterfaceC1409m interfaceC1409m, C1102e c1102e, InterfaceC1387b.a aVar, boolean z10, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC1409m, c1102e, aVar, z10);
    }

    /* JADX INFO: renamed from: n1 */
    private final InterfaceC1434z m4195n1(List list) {
        C7922f c7922f;
        int size = mo2278h().size() - list.size();
        boolean z10 = true;
        if (size == 0) {
            List listMo2278h = mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            List<Pair> listD1 = CollectionsKt.m34282d1(list, listMo2278h);
            if (listD1 != null && listD1.isEmpty()) {
                return this;
            }
            for (Pair pair : listD1) {
                if (!Intrinsics.m34617b((C7922f) pair.getFirst(), ((InterfaceC1424t0) pair.getSecond()).getName())) {
                }
            }
            return this;
        }
        List<InterfaceC1424t0> listMo2278h2 = mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2278h2, 10));
        for (InterfaceC1424t0 interfaceC1424t0 : listMo2278h2) {
            C7922f name = interfaceC1424t0.getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            int index = interfaceC1424t0.getIndex();
            int i10 = index - size;
            if (i10 >= 0 && (c7922f = (C7922f) list.get(i10)) != null) {
                name = c7922f;
            }
            arrayList.add(interfaceC1424t0.mo5279i0(this, name, index));
        }
        AbstractC1879s.c cVarM7288Q0 = m7288Q0(C0348G0.f1310b);
        if (list.isEmpty()) {
            z10 = false;
        } else {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                if (((C7922f) it.next()) == null) {
                }
            }
            z10 = false;
        }
        AbstractC1879s.c cVarMo2249k = cVarM7288Q0.m7316G(z10).mo2241c(arrayList).mo2249k(mo2263a());
        Intrinsics.checkNotNullExpressionValue(cVarMo2249k, "setOriginal(...)");
        InterfaceC1434z interfaceC1434zMo4196K0 = super.mo4196K0(cVarMo2249k);
        Intrinsics.m34619d(interfaceC1434zMo4196K0);
        return interfaceC1434zMo4196K0;
    }

    @Override // p177O8.C1851O, p177O8.AbstractC1879s
    /* JADX INFO: renamed from: J0 */
    protected AbstractC1879s mo191m1(InterfaceC1409m newOwner, InterfaceC1434z interfaceC1434z, InterfaceC1387b.a kind, C7922f c7922f, InterfaceC1548h annotations, InterfaceC1400h0 source) {
        Intrinsics.checkNotNullParameter(newOwner, "newOwner");
        Intrinsics.checkNotNullParameter(kind, "kind");
        Intrinsics.checkNotNullParameter(annotations, "annotations");
        Intrinsics.checkNotNullParameter(source, "source");
        return new C1102e(newOwner, (C1102e) interfaceC1434z, kind, isSuspend());
    }

    @Override // p177O8.AbstractC1879s
    /* JADX INFO: renamed from: K0 */
    protected InterfaceC1434z mo4196K0(AbstractC1879s.c configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        C1102e c1102e = (C1102e) super.mo4196K0(configuration);
        if (c1102e == null) {
            return null;
        }
        List listMo2278h = c1102e.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
        if (listMo2278h != null && listMo2278h.isEmpty()) {
            return c1102e;
        }
        Iterator it = listMo2278h.iterator();
        while (it.hasNext()) {
            AbstractC0367S type = ((InterfaceC1424t0) it.next()).getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            if (AbstractC0988h.m3695d(type) != null) {
                List listMo2278h2 = c1102e.mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2278h2, 10));
                Iterator it2 = listMo2278h2.iterator();
                while (it2.hasNext()) {
                    AbstractC0367S type2 = ((InterfaceC1424t0) it2.next()).getType();
                    Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                    arrayList.add(AbstractC0988h.m3695d(type2));
                }
                return c1102e.m4195n1(arrayList);
            }
        }
        return c1102e;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z
    /* JADX INFO: renamed from: N */
    public boolean mo190N() {
        return false;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1363D
    public boolean isExternal() {
        return false;
    }

    @Override // p177O8.AbstractC1879s, p141L8.InterfaceC1434z
    public boolean isInline() {
        return false;
    }

    private C1102e(InterfaceC1409m interfaceC1409m, C1102e c1102e, InterfaceC1387b.a aVar, boolean z10) {
        super(interfaceC1409m, c1102e, InterfaceC1548h.f5150g.m5836b(), C1125t.f3640i, aVar, InterfaceC1400h0.f4611a);
        m7297d1(true);
        m7299f1(z10);
        mo7293W0(false);
    }
}
