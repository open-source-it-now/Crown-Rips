package p347c9;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0360M0;
import p034C9.AbstractC0367S;
import p034C9.InterfaceC0380c0;
import p094H9.AbstractC0889d;
import p129K8.C1249c;
import p141L8.AbstractC1421s;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1410m0;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p153M8.InterfaceC1541a;
import p153M8.InterfaceC1548h;
import p177O8.C1847K;
import p177O8.C1848L;
import p249U8.AbstractC2540V;
import p249U8.C2554n;
import p249U8.EnumC2543c;
import p273W8.C2771e;
import p273W8.C2772f;
import p273W8.InterfaceC2767a;
import p285X8.AbstractC2865c;
import p285X8.C2873k;
import p297Y8.AbstractC3034d;
import p297Y8.C3040j;
import p297Y8.C3044n;
import p336b9.InterfaceC4013a;
import p359d9.AbstractC6048B;
import p359d9.AbstractC6049C;
import p359d9.C6052F;
import p449k9.C7922f;
import p462l8.AbstractC8213r;
import p537r9.AbstractC8895d;
import p550s9.AbstractC9005e;

/* JADX INFO: renamed from: c9.m0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C4139m0 {

    /* JADX INFO: renamed from: a */
    private final C4126g f16883a;

    public C4139m0(C4126g typeEnhancement) {
        Intrinsics.checkNotNullParameter(typeEnhancement, "typeEnhancement");
        this.f16883a = typeEnhancement;
    }

    /* JADX INFO: renamed from: f */
    private final boolean m18661f(AbstractC0367S abstractC0367S) {
        return AbstractC0354J0.m1342c(abstractC0367S, C4137l0.f16881a);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public static final Boolean m18662g(AbstractC0360M0 abstractC0360M0) {
        InterfaceC1399h interfaceC1399hMo267q = abstractC0360M0.mo1242L0().mo267q();
        if (interfaceC1399hMo267q == null) {
            return Boolean.FALSE;
        }
        C7922f name = interfaceC1399hMo267q.getName();
        C1249c c1249c = C1249c.f4098a;
        return Boolean.valueOf(Intrinsics.m34617b(name, c1249c.m4684h().m34152f()) && Intrinsics.m34617b(AbstractC9005e.m38593k(interfaceC1399hMo267q), c1249c.m4684h()));
    }

    /* JADX INFO: renamed from: h */
    private final AbstractC0367S m18663h(InterfaceC1387b interfaceC1387b, InterfaceC1541a interfaceC1541a, boolean z10, C2873k c2873k, EnumC2543c enumC2543c, C4149r0 c4149r0, boolean z11, Function1 function1) {
        C4143o0 c4143o0 = new C4143o0(interfaceC1541a, z10, c2873k, enumC2543c, false, 16, null);
        AbstractC0367S abstractC0367S = (AbstractC0367S) function1.invoke(interfaceC1387b);
        Collection<InterfaceC1387b> collectionMo2275e = interfaceC1387b.mo2275e();
        Intrinsics.checkNotNullExpressionValue(collectionMo2275e, "getOverriddenDescriptors(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(collectionMo2275e, 10));
        for (InterfaceC1387b interfaceC1387b2 : collectionMo2275e) {
            Intrinsics.m34619d(interfaceC1387b2);
            arrayList.add((AbstractC0367S) function1.invoke(interfaceC1387b2));
        }
        return m18664i(c4143o0, abstractC0367S, arrayList, c4149r0, z11);
    }

    /* JADX INFO: renamed from: i */
    private final AbstractC0367S m18664i(C4143o0 c4143o0, AbstractC0367S abstractC0367S, List list, C4149r0 c4149r0, boolean z10) {
        return this.f16883a.m18629a(abstractC0367S, c4143o0.m18517d(abstractC0367S, list, c4149r0, z10), c4143o0.mo18530z());
    }

    /* JADX INFO: renamed from: j */
    static /* synthetic */ AbstractC0367S m18665j(C4139m0 c4139m0, InterfaceC1387b interfaceC1387b, InterfaceC1541a interfaceC1541a, boolean z10, C2873k c2873k, EnumC2543c enumC2543c, C4149r0 c4149r0, boolean z11, Function1 function1, int i10, Object obj) {
        return c4139m0.m18663h(interfaceC1387b, interfaceC1541a, z10, c2873k, enumC2543c, c4149r0, (i10 & 32) != 0 ? false : z11, function1);
    }

    /* JADX INFO: renamed from: k */
    static /* synthetic */ AbstractC0367S m18666k(C4139m0 c4139m0, C4143o0 c4143o0, AbstractC0367S abstractC0367S, List list, C4149r0 c4149r0, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            c4149r0 = null;
        }
        C4149r0 c4149r1 = c4149r0;
        if ((i10 & 8) != 0) {
            z10 = false;
        }
        return c4139m0.m18664i(c4143o0, abstractC0367S, list, c4149r1, z10);
    }

    /* JADX WARN: Code duplicated, block: B:112:0x01de  */
    /* JADX WARN: Code duplicated, block: B:54:0x00ce  */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0218, code lost:
    
        if (r0 == null) goto L133;
     */
    /* JADX INFO: renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final InterfaceC1387b m18667l(InterfaceC1387b interfaceC1387b, C2873k c2873k) {
        InterfaceC1387b interfaceC1387b2;
        AbstractC0367S abstractC0367SM18672t;
        C4127g0 c4127g0;
        boolean z10;
        boolean z11;
        boolean z12;
        AbstractC0367S type;
        List listM18636b;
        String strM18635a;
        C1847K c1847k;
        C1848L c1848lM7135P0;
        if (!(interfaceC1387b instanceof InterfaceC2767a)) {
            return interfaceC1387b;
        }
        if (interfaceC1387b.mo2280i() != InterfaceC1387b.a.FAKE_OVERRIDE || interfaceC1387b.mo2263a().mo2275e().size() != 1) {
            C2873k c2873kM11188k = AbstractC2865c.m11188k(c2873k, m18673u(interfaceC1387b, c2873k));
            if (!(interfaceC1387b instanceof C2772f) || (c1848lM7135P0 = (c1847k = (C1847K) interfaceC1387b).getGetter()) == null || c1848lM7135P0.mo5199S()) {
                interfaceC1387b2 = interfaceC1387b;
            } else {
                C1848L c1848lM7135P1 = c1847k.getGetter();
                Intrinsics.m34619d(c1848lM7135P1);
                interfaceC1387b2 = c1848lM7135P1;
            }
            AbstractC0367S type2 = null;
            if (interfaceC1387b.mo2279h0() != null) {
                InterfaceC1434z interfaceC1434z = interfaceC1387b2 instanceof InterfaceC1434z ? (InterfaceC1434z) interfaceC1387b2 : null;
                abstractC0367SM18672t = m18672t(interfaceC1387b, interfaceC1434z != null ? (InterfaceC1424t0) interfaceC1434z.mo2235G(C2771e.f9840M) : null, c2873kM11188k, null, false, C4129h0.f16865a);
            } else {
                abstractC0367SM18672t = null;
            }
            C2771e c2771e = interfaceC1387b instanceof C2771e ? (C2771e) interfaceC1387b : null;
            int i10 = 0;
            if (c2771e != null) {
                C6052F c6052f = C6052F.f22910a;
                InterfaceC1409m interfaceC1409mMo230b = c2771e.mo230b();
                Intrinsics.m34620e(interfaceC1409mMo230b, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                String strM25624a = AbstractC6048B.m25624a(c6052f, (InterfaceC1393e) interfaceC1409mMo230b, AbstractC6049C.m25627c(c2771e, false, false, 3, null));
                if (strM25624a != null) {
                    C4127g0 c4127g0M18638d = (C4127g0) AbstractC4125f0.m18557K0().get(strM25624a);
                    if (c4127g0M18638d == null) {
                        c4127g0M18638d = null;
                    } else {
                        if (c4127g0M18638d.m18635a() != null && ((strM18635a = c4127g0M18638d.m18635a()) == null || !StringsKt.m35015K(strM18635a, "2.", false, 2, null))) {
                            throw new IllegalStateException("Check failed.");
                        }
                        if (c4127g0M18638d.m18635a() != null) {
                            c4127g0M18638d = c4127g0M18638d.m18638d();
                        }
                    }
                    c4127g0 = c4127g0M18638d;
                } else {
                    c4127g0 = null;
                }
            } else {
                c4127g0 = null;
            }
            if (c4127g0 != null) {
                c4127g0.m18636b().size();
                ((C2771e) interfaceC1387b).mo2278h().size();
            }
            boolean z13 = (AbstractC2540V.m9898c(c2873k.m11226a().m11199i()) || c2873kM11188k.m11226a().m11207q().mo11216b()) && AbstractC2540V.m9897b(interfaceC1387b);
            List<InterfaceC1424t0> listMo2278h = interfaceC1387b2.mo2278h();
            Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo2278h, 10));
            for (InterfaceC1424t0 interfaceC1424t0 : listMo2278h) {
                arrayList.add(m18672t(interfaceC1387b, interfaceC1424t0, c2873kM11188k, (c4127g0 == null || (listM18636b = c4127g0.m18636b()) == null) ? null : (C4149r0) CollectionsKt.m34290l0(listM18636b, interfaceC1424t0.getIndex()), z13, new C4131i0(interfaceC1424t0)));
            }
            InterfaceC1384Z interfaceC1384Z = interfaceC1387b instanceof InterfaceC1384Z ? (InterfaceC1384Z) interfaceC1387b : null;
            AbstractC0367S abstractC0367SM18665j = m18665j(this, interfaceC1387b, interfaceC1387b2, true, c2873kM11188k, (interfaceC1384Z == null || !AbstractC3034d.m11725a(interfaceC1384Z)) ? EnumC2543c.METHOD_RETURN_TYPE : EnumC2543c.FIELD, c4127g0 != null ? c4127g0.m18637c() : null, false, C4133j0.f16872a, 32, null);
            AbstractC0367S returnType = interfaceC1387b.getReturnType();
            Intrinsics.m34619d(returnType);
            if (m18661f(returnType)) {
                z10 = true;
            } else {
                InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1387b.mo2279h0();
                if ((interfaceC1390c0Mo2279h0 == null || (type = interfaceC1390c0Mo2279h0.getType()) == null) ? false : m18661f(type)) {
                    z10 = true;
                } else {
                    List listMo2278h2 = interfaceC1387b.mo2278h();
                    Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
                    if (listMo2278h2 != null && listMo2278h2.isEmpty()) {
                        z12 = false;
                        break;
                    }
                    Iterator it = listMo2278h2.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            z12 = false;
                            break;
                        }
                        AbstractC0367S type3 = ((InterfaceC1424t0) it.next()).getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                        if (m18661f(type3)) {
                            z12 = true;
                            break;
                        }
                    }
                    if (z12) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                }
            }
            Pair pairM35247a = z10 ? AbstractC8213r.m35247a(AbstractC8895d.m38029a(), new C2554n(interfaceC1387b)) : null;
            if (abstractC0367SM18672t == null && abstractC0367SM18665j == null) {
                if (arrayList.isEmpty()) {
                    z11 = false;
                    break;
                }
                Iterator it2 = arrayList.iterator();
                while (true) {
                    if (!it2.hasNext()) {
                        z11 = false;
                        break;
                    }
                    if (((AbstractC0367S) it2.next()) != null) {
                        z11 = true;
                        break;
                    }
                }
                if (!z11) {
                }
            }
            InterfaceC2767a interfaceC2767a = (InterfaceC2767a) interfaceC1387b;
            if (abstractC0367SM18672t == null) {
                InterfaceC1390c0 interfaceC1390c0Mo2279h1 = interfaceC1387b.mo2279h0();
                if (interfaceC1390c0Mo2279h1 != null) {
                    type2 = interfaceC1390c0Mo2279h1.getType();
                }
            } else {
                type2 = abstractC0367SM18672t;
            }
            ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(arrayList, 10));
            for (Object obj : arrayList) {
                int i11 = i10 + 1;
                if (i10 < 0) {
                    CollectionsKt.m34537w();
                }
                AbstractC0367S type4 = (AbstractC0367S) obj;
                if (type4 == null) {
                    type4 = ((InterfaceC1424t0) interfaceC1387b.mo2278h().get(i10)).getType();
                    Intrinsics.checkNotNullExpressionValue(type4, "getType(...)");
                }
                arrayList2.add(type4);
                i10 = i11;
            }
            if (abstractC0367SM18665j == null) {
                abstractC0367SM18665j = interfaceC1387b.getReturnType();
                Intrinsics.m34619d(abstractC0367SM18665j);
            }
            InterfaceC2767a interfaceC2767aMo10739y = interfaceC2767a.mo10739y(type2, arrayList2, abstractC0367SM18665j, pairM35247a);
            Intrinsics.m34620e(interfaceC2767aMo10739y, "null cannot be cast to non-null type D of org.jetbrains.kotlin.load.java.typeEnhancement.SignatureEnhancement.enhanceSignature");
            return interfaceC2767aMo10739y;
        }
        return interfaceC1387b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final AbstractC0367S m18668m(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC0367S returnType = it.getReturnType();
        Intrinsics.m34619d(returnType);
        return returnType;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: n */
    public static final AbstractC0367S m18669n(InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        InterfaceC1390c0 interfaceC1390c0Mo2279h0 = it.mo2279h0();
        Intrinsics.m34619d(interfaceC1390c0Mo2279h0);
        AbstractC0367S type = interfaceC1390c0Mo2279h0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final AbstractC0367S m18670o(InterfaceC1424t0 interfaceC1424t0, InterfaceC1387b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        AbstractC0367S type = ((InterfaceC1424t0) it.mo2278h().get(interfaceC1424t0.getIndex())).getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return type;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: s */
    public static final boolean m18671s(AbstractC0360M0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it instanceof InterfaceC0380c0;
    }

    /* JADX INFO: renamed from: t */
    private final AbstractC0367S m18672t(InterfaceC1387b interfaceC1387b, InterfaceC1424t0 interfaceC1424t0, C2873k c2873k, C4149r0 c4149r0, boolean z10, Function1 function1) {
        C2873k c2873kM11188k;
        return m18663h(interfaceC1387b, interfaceC1424t0, false, (interfaceC1424t0 == null || (c2873kM11188k = AbstractC2865c.m11188k(c2873k, interfaceC1424t0.getAnnotations())) == null) ? c2873k : c2873kM11188k, EnumC2543c.VALUE_PARAMETER, c4149r0, z10, function1);
    }

    /* JADX INFO: renamed from: u */
    private final InterfaceC1548h m18673u(InterfaceC1387b interfaceC1387b, C2873k c2873k) {
        InterfaceC1399h interfaceC1399hM5250a = AbstractC1421s.m5250a(interfaceC1387b);
        if (interfaceC1399hM5250a == null) {
            return interfaceC1387b.getAnnotations();
        }
        C3044n c3044n = interfaceC1399hM5250a instanceof C3044n ? (C3044n) interfaceC1399hM5250a : null;
        List listM11757R0 = c3044n != null ? c3044n.m11757R0() : null;
        if (listM11757R0 == null || listM11757R0.isEmpty()) {
            return interfaceC1387b.getAnnotations();
        }
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM11757R0, 10));
        Iterator it = listM11757R0.iterator();
        while (it.hasNext()) {
            arrayList.add(new C3040j(c2873k, (InterfaceC4013a) it.next(), true));
        }
        return InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34243A0(interfaceC1387b.getAnnotations(), arrayList));
    }

    /* JADX INFO: renamed from: p */
    public final Collection m18674p(C2873k c10, Collection platformSignatures) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(platformSignatures, "platformSignatures");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(platformSignatures, 10));
        Iterator it = platformSignatures.iterator();
        while (it.hasNext()) {
            arrayList.add(m18667l((InterfaceC1387b) it.next(), c10));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: q */
    public final AbstractC0367S m18675q(AbstractC0367S type, C2873k context) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC0367S abstractC0367SM18666k = m18666k(this, new C4143o0(null, false, context, EnumC2543c.TYPE_USE, true), type, CollectionsKt.m34527m(), null, false, 12, null);
        return abstractC0367SM18666k == null ? type : abstractC0367SM18666k;
    }

    /* JADX INFO: renamed from: r */
    public final List m18676r(InterfaceC1410m0 typeParameter, List bounds, C2873k context) {
        AbstractC0367S abstractC0367S;
        AbstractC0367S abstractC0367SM18666k;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        Intrinsics.checkNotNullParameter(context, "context");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(bounds, 10));
        Iterator it = bounds.iterator();
        while (it.hasNext()) {
            AbstractC0367S abstractC0367S2 = (AbstractC0367S) it.next();
            if (AbstractC0889d.m3408e(abstractC0367S2, C4135k0.f16878a)) {
                abstractC0367S = abstractC0367S2;
            } else {
                abstractC0367S = abstractC0367S2;
                abstractC0367SM18666k = m18666k(this, new C4143o0(typeParameter, false, context, EnumC2543c.TYPE_PARAMETER_BOUNDS, false, 16, null), abstractC0367S, CollectionsKt.m34527m(), null, false, 12, null);
                if (abstractC0367SM18666k == null) {
                }
                arrayList.add(abstractC0367SM18666k);
            }
            abstractC0367SM18666k = abstractC0367S;
            arrayList.add(abstractC0367SM18666k);
        }
        return arrayList;
    }
}
