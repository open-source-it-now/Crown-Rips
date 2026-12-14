package p034C9;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.AbstractC7953V;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.AbstractC8056f;
import p022B9.C0197f;
import p022B9.InterfaceC0198g;
import p046D9.AbstractC0470d;
import p058E9.C0561i;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p462l8.AbstractC8202g;
import p462l8.AbstractC8213r;
import p462l8.C8206k;

/* JADX INFO: renamed from: C9.A0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0336A0 {

    /* JADX INFO: renamed from: f */
    public static final a f1290f = new a(null);

    /* JADX INFO: renamed from: a */
    private final AbstractC0345F f1291a;

    /* JADX INFO: renamed from: b */
    private final C0422x0 f1292b;

    /* JADX INFO: renamed from: c */
    private final C0197f f1293c;

    /* JADX INFO: renamed from: d */
    private final Lazy f1294d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC0198g f1295e;

    /* JADX INFO: renamed from: C9.A0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Code duplicated, block: B:29:0x00a4  */
        /* JADX WARN: Code duplicated, block: B:57:0x0136  */
        /* JADX WARN: Code duplicated, block: B:88:0x01cf  */
        /* JADX INFO: renamed from: a */
        public final AbstractC0367S m1259a(AbstractC0367S abstractC0367S, C0348G0 substitutor, Set set, boolean z10) {
            AbstractC0360M0 abstractC0360M0M1292f;
            AbstractC0367S type;
            AbstractC0367S type2;
            AbstractC0367S type3;
            Intrinsics.checkNotNullParameter(abstractC0367S, "<this>");
            Intrinsics.checkNotNullParameter(substitutor, "substitutor");
            AbstractC0360M0 abstractC0360M0Mo1379O0 = abstractC0367S.mo1379O0();
            if (abstractC0360M0Mo1379O0 instanceof AbstractC0351I) {
                AbstractC0351I abstractC0351I = (AbstractC0351I) abstractC0360M0Mo1379O0;
                AbstractC0382d0 abstractC0382d0M1332T0 = abstractC0351I.m1332T0();
                if (!abstractC0382d0M1332T0.mo1242L0().getParameters().isEmpty() && abstractC0382d0M1332T0.mo1242L0().mo267q() != null) {
                    List<InterfaceC1410m0> parameters = abstractC0382d0M1332T0.mo1242L0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                    ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
                    for (InterfaceC1410m0 interfaceC1410m0 : parameters) {
                        InterfaceC0338B0 c0396k0 = (InterfaceC0338B0) CollectionsKt.m34290l0(abstractC0367S.mo1240J0(), interfaceC1410m0.getIndex());
                        if (!z10 || c0396k0 == null || (type3 = c0396k0.getType()) == null || AbstractC0889d.m3412i(type3)) {
                            boolean z11 = set != null && set.contains(interfaceC1410m0);
                            if (c0396k0 == null || z11) {
                                c0396k0 = new C0396k0(interfaceC1410m0);
                            } else {
                                AbstractC0344E0 abstractC0344E0M1311j = substitutor.m1311j();
                                AbstractC0367S type4 = c0396k0.getType();
                                Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                                if (abstractC0344E0M1311j.mo1276e(type4) == null) {
                                    c0396k0 = new C0396k0(interfaceC1410m0);
                                }
                            }
                        }
                        arrayList.add(c0396k0);
                    }
                    abstractC0382d0M1332T0 = AbstractC0346F0.m1292f(abstractC0382d0M1332T0, arrayList, null, 2, null);
                }
                AbstractC0382d0 abstractC0382d0M1333U0 = abstractC0351I.m1333U0();
                if (!abstractC0382d0M1333U0.mo1242L0().getParameters().isEmpty() && abstractC0382d0M1333U0.mo1242L0().mo267q() != null) {
                    List<InterfaceC1410m0> parameters2 = abstractC0382d0M1333U0.mo1242L0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(parameters2, 10));
                    for (InterfaceC1410m0 interfaceC1410m1 : parameters2) {
                        InterfaceC0338B0 c0396k1 = (InterfaceC0338B0) CollectionsKt.m34290l0(abstractC0367S.mo1240J0(), interfaceC1410m1.getIndex());
                        if (!z10 || c0396k1 == null || (type2 = c0396k1.getType()) == null || AbstractC0889d.m3412i(type2)) {
                            boolean z12 = set != null && set.contains(interfaceC1410m1);
                            if (c0396k1 == null || z12) {
                                c0396k1 = new C0396k0(interfaceC1410m1);
                            } else {
                                AbstractC0344E0 abstractC0344E0M1311j2 = substitutor.m1311j();
                                AbstractC0367S type5 = c0396k1.getType();
                                Intrinsics.checkNotNullExpressionValue(type5, "getType(...)");
                                if (abstractC0344E0M1311j2.mo1276e(type5) == null) {
                                    c0396k1 = new C0396k0(interfaceC1410m1);
                                }
                            }
                        }
                        arrayList2.add(c0396k1);
                    }
                    abstractC0382d0M1333U0 = AbstractC0346F0.m1292f(abstractC0382d0M1333U0, arrayList2, null, 2, null);
                }
                abstractC0360M0M1292f = C0370V.m1406e(abstractC0382d0M1332T0, abstractC0382d0M1333U0);
            } else {
                if (!(abstractC0360M0Mo1379O0 instanceof AbstractC0382d0)) {
                    throw new C8206k();
                }
                AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) abstractC0360M0Mo1379O0;
                if (abstractC0382d0.mo1242L0().getParameters().isEmpty() || abstractC0382d0.mo1242L0().mo267q() == null) {
                    abstractC0360M0M1292f = abstractC0382d0;
                } else {
                    List<InterfaceC1410m0> parameters3 = abstractC0382d0.mo1242L0().getParameters();
                    Intrinsics.checkNotNullExpressionValue(parameters3, "getParameters(...)");
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.m34538x(parameters3, 10));
                    for (InterfaceC1410m0 interfaceC1410m2 : parameters3) {
                        InterfaceC0338B0 c0396k2 = (InterfaceC0338B0) CollectionsKt.m34290l0(abstractC0367S.mo1240J0(), interfaceC1410m2.getIndex());
                        if (!z10 || c0396k2 == null || (type = c0396k2.getType()) == null || AbstractC0889d.m3412i(type)) {
                            boolean z13 = set != null && set.contains(interfaceC1410m2);
                            if (c0396k2 == null || z13) {
                                c0396k2 = new C0396k0(interfaceC1410m2);
                            } else {
                                AbstractC0344E0 abstractC0344E0M1311j3 = substitutor.m1311j();
                                AbstractC0367S type6 = c0396k2.getType();
                                Intrinsics.checkNotNullExpressionValue(type6, "getType(...)");
                                if (abstractC0344E0M1311j3.mo1276e(type6) == null) {
                                    c0396k2 = new C0396k0(interfaceC1410m2);
                                }
                            }
                        }
                        arrayList3.add(c0396k2);
                    }
                    abstractC0360M0M1292f = AbstractC0346F0.m1292f(abstractC0382d0, arrayList3, null, 2, null);
                }
            }
            AbstractC0367S abstractC0367SM1314n = substitutor.m1314n(AbstractC0358L0.m1374b(abstractC0360M0M1292f, abstractC0360M0Mo1379O0), EnumC0362N0.OUT_VARIANCE);
            Intrinsics.checkNotNullExpressionValue(abstractC0367SM1314n, "safeSubstitute(...)");
            return abstractC0367SM1314n;
        }

        private a() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: C9.A0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        private final InterfaceC1410m0 f1296a;

        /* JADX INFO: renamed from: b */
        private final AbstractC0347G f1297b;

        public b(InterfaceC1410m0 typeParameter, AbstractC0347G typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.f1296a = typeParameter;
            this.f1297b = typeAttr;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0347G m1260a() {
            return this.f1297b;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC1410m0 m1261b() {
            return this.f1296a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.m34617b(bVar.f1296a, this.f1296a) && Intrinsics.m34617b(bVar.f1297b, this.f1297b);
        }

        public int hashCode() {
            int iHashCode = this.f1296a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f1297b.hashCode();
        }

        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f1296a + ", typeAttr=" + this.f1297b + ')';
        }
    }

    public C0336A0(AbstractC0345F projectionComputer, C0422x0 options) {
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f1291a = projectionComputer;
        this.f1292b = options;
        C0197f c0197f = new C0197f("Type parameter upper bound erasure results");
        this.f1293c = c0197f;
        this.f1294d = AbstractC8202g.m35228a(new C0424y0(this));
        InterfaceC0198g interfaceC0198gMo771h = c0197f.mo771h(new C0426z0(this));
        Intrinsics.checkNotNullExpressionValue(interfaceC0198gMo771h, "createMemoizedFunction(...)");
        this.f1295e = interfaceC0198gMo771h;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final C0561i m1252c(C0336A0 c0336a0) {
        return C0564l.m2302d(EnumC0563k.f1868B0, c0336a0.toString());
    }

    /* JADX INFO: renamed from: d */
    private final AbstractC0367S m1253d(AbstractC0347G abstractC0347G) {
        AbstractC0367S abstractC0367SM3401D;
        AbstractC0382d0 abstractC0382d0Mo1293a = abstractC0347G.mo1293a();
        return (abstractC0382d0Mo1293a == null || (abstractC0367SM3401D = AbstractC0889d.m3401D(abstractC0382d0Mo1293a)) == null) ? m1256h() : abstractC0367SM3401D;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public static final AbstractC0367S m1254f(C0336A0 c0336a0, b bVar) {
        return c0336a0.m1255g(bVar.m1261b(), bVar.m1260a());
    }

    /* JADX INFO: renamed from: g */
    private final AbstractC0367S m1255g(InterfaceC1410m0 interfaceC1410m0, AbstractC0347G abstractC0347G) {
        InterfaceC0338B0 interfaceC0338B0Mo1286a;
        Set setMo1295c = abstractC0347G.mo1295c();
        if (setMo1295c != null && setMo1295c.contains(interfaceC1410m0.mo2263a())) {
            return m1253d(abstractC0347G);
        }
        AbstractC0382d0 abstractC0382d0Mo180s = interfaceC1410m0.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        Set<InterfaceC1410m0> setM3415l = AbstractC0889d.m3415l(abstractC0382d0Mo180s, setMo1295c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(AbstractC8056f.m34708c(AbstractC7944L.m34329e(CollectionsKt.m34538x(setM3415l, 10)), 16));
        for (InterfaceC1410m0 interfaceC1410m1 : setM3415l) {
            if (setMo1295c == null || !setMo1295c.contains(interfaceC1410m1)) {
                interfaceC0338B0Mo1286a = this.f1291a.mo1286a(interfaceC1410m1, abstractC0347G, this, m1258e(interfaceC1410m1, abstractC0347G.mo1296d(interfaceC1410m0)));
            } else {
                interfaceC0338B0Mo1286a = AbstractC0354J0.m1359t(interfaceC1410m1, abstractC0347G);
                Intrinsics.checkNotNullExpressionValue(interfaceC0338B0Mo1286a, "makeStarProjection(...)");
            }
            Pair pairM35247a = AbstractC8213r.m35247a(interfaceC1410m1.mo240k(), interfaceC0338B0Mo1286a);
            linkedHashMap.put(pairM35247a.m34239c(), pairM35247a.m34240d());
        }
        C0348G0 c0348g0M1303g = C0348G0.m1303g(AbstractC0420w0.a.m1598e(AbstractC0420w0.f1456c, linkedHashMap, false, 2, null));
        Intrinsics.checkNotNullExpressionValue(c0348g0M1303g, "create(...)");
        List upperBounds = interfaceC1410m0.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        Set setM1257i = m1257i(c0348g0M1303g, upperBounds, abstractC0347G);
        if (setM1257i.isEmpty()) {
            return m1253d(abstractC0347G);
        }
        if (!this.f1292b.m1603a()) {
            if (setM1257i.size() == 1) {
                return (AbstractC0367S) CollectionsKt.m34247E0(setM1257i);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listT0 = CollectionsKt.m34262T0(setM1257i);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listT0, 10));
        Iterator it = listT0.iterator();
        while (it.hasNext()) {
            arrayList.add(((AbstractC0367S) it.next()).mo1379O0());
        }
        return AbstractC0470d.m1861a(arrayList);
    }

    /* JADX INFO: renamed from: h */
    private final C0561i m1256h() {
        return (C0561i) this.f1294d.getValue();
    }

    /* JADX INFO: renamed from: i */
    private final Set m1257i(C0348G0 c0348g0, List list, AbstractC0347G abstractC0347G) {
        Set setB = AbstractC7953V.m34361b();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            AbstractC0367S abstractC0367S = (AbstractC0367S) it.next();
            InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
            if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
                setB.add(f1290f.m1259a(abstractC0367S, c0348g0, abstractC0347G.mo1295c(), this.f1292b.m1604b()));
            } else if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
                Set setMo1295c = abstractC0347G.mo1295c();
                if (setMo1295c == null || !setMo1295c.contains(interfaceC1399hMo267q)) {
                    List upperBounds = ((InterfaceC1410m0) interfaceC1399hMo267q).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                    setB.addAll(m1257i(c0348g0, upperBounds, abstractC0347G));
                } else {
                    setB.add(m1253d(abstractC0347G));
                }
            }
            if (!this.f1292b.m1603a()) {
                break;
            }
        }
        return AbstractC7953V.m34360a(setB);
    }

    /* JADX INFO: renamed from: e */
    public final AbstractC0367S m1258e(InterfaceC1410m0 typeParameter, AbstractC0347G typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        Object objInvoke = this.f1295e.invoke(new b(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (AbstractC0367S) objInvoke;
    }

    public /* synthetic */ C0336A0(AbstractC0345F abstractC0345F, C0422x0 c0422x0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0345F, (i10 & 2) != 0 ? new C0422x0(false, false) : c0422x0);
    }
}
