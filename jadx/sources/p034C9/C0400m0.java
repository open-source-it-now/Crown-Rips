package p034C9;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.m0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0400m0 {

    /* JADX INFO: renamed from: c */
    public static final a f1407c = new a(null);

    /* JADX INFO: renamed from: d */
    private static final C0400m0 f1408d = new C0400m0(InterfaceC0404o0.a.f1419a, false);

    /* JADX INFO: renamed from: a */
    private final InterfaceC0404o0 f1409a;

    /* JADX INFO: renamed from: b */
    private final boolean f1410b;

    /* JADX INFO: renamed from: C9.m0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: b */
        public final void m1506b(int i10, InterfaceC1408l0 interfaceC1408l0) {
            if (i10 <= 100) {
                return;
            }
            throw new AssertionError("Too deep recursion while expanding type alias " + interfaceC1408l0.getName());
        }

        private a() {
        }
    }

    public C0400m0(InterfaceC0404o0 reportStrategy, boolean z10) {
        Intrinsics.checkNotNullParameter(reportStrategy, "reportStrategy");
        this.f1409a = reportStrategy;
        this.f1410b = z10;
    }

    /* JADX INFO: renamed from: a */
    private final void m1493a(InterfaceC1548h interfaceC1548h, InterfaceC1548h interfaceC1548h2) {
        HashSet hashSet = new HashSet();
        Iterator it = interfaceC1548h.iterator();
        while (it.hasNext()) {
            hashSet.add(((InterfaceC1543c) it.next()).mo5825d());
        }
        Iterator it2 = interfaceC1548h2.iterator();
        while (it2.hasNext()) {
            InterfaceC1543c interfaceC1543c = (InterfaceC1543c) it2.next();
            if (hashSet.contains(interfaceC1543c.mo5825d())) {
                this.f1409a.mo1514c(interfaceC1543c);
            }
        }
    }

    /* JADX INFO: renamed from: b */
    private final void m1494b(AbstractC0367S abstractC0367S, AbstractC0367S abstractC0367S2) {
        C0348G0 c0348g0M1302f = C0348G0.m1302f(abstractC0367S2);
        Intrinsics.checkNotNullExpressionValue(c0348g0M1302f, "create(...)");
        int i10 = 0;
        for (Object obj : abstractC0367S2.mo1240J0()) {
            int i11 = i10 + 1;
            if (i10 < 0) {
                CollectionsKt.m34537w();
            }
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) obj;
            if (!interfaceC0338B0.mo1268c()) {
                AbstractC0367S type = interfaceC0338B0.getType();
                Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
                if (!AbstractC0889d.m3410g(type)) {
                    InterfaceC0338B0 interfaceC0338B1 = (InterfaceC0338B0) abstractC0367S.mo1240J0().get(i10);
                    InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) abstractC0367S.mo1242L0().getParameters().get(i10);
                    if (this.f1410b) {
                        InterfaceC0404o0 interfaceC0404o0 = this.f1409a;
                        AbstractC0367S type2 = interfaceC0338B1.getType();
                        Intrinsics.checkNotNullExpressionValue(type2, "getType(...)");
                        AbstractC0367S type3 = interfaceC0338B0.getType();
                        Intrinsics.checkNotNullExpressionValue(type3, "getType(...)");
                        Intrinsics.m34619d(interfaceC1410m0);
                        interfaceC0404o0.mo1515d(c0348g0M1302f, type2, type3, interfaceC1410m0);
                    }
                }
            }
            i10 = i11;
        }
    }

    /* JADX INFO: renamed from: c */
    private final AbstractC0382d0 m1495c(AbstractC0382d0 abstractC0382d0, C0410r0 c0410r0) {
        return AbstractC0371W.m1420a(abstractC0382d0) ? abstractC0382d0 : AbstractC0346F0.m1292f(abstractC0382d0, null, m1499g(abstractC0382d0, c0410r0), 1, null);
    }

    /* JADX INFO: renamed from: d */
    private final AbstractC0382d0 m1496d(AbstractC0382d0 abstractC0382d0, AbstractC0367S abstractC0367S) {
        AbstractC0382d0 abstractC0382d0M1357r = AbstractC0354J0.m1357r(abstractC0382d0, abstractC0367S.mo1243M0());
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M1357r, "makeNullableIfNeeded(...)");
        return abstractC0382d0M1357r;
    }

    /* JADX INFO: renamed from: e */
    private final AbstractC0382d0 m1497e(AbstractC0382d0 abstractC0382d0, AbstractC0367S abstractC0367S) {
        return m1495c(m1496d(abstractC0382d0, abstractC0367S), abstractC0367S.mo1241K0());
    }

    /* JADX INFO: renamed from: f */
    private final AbstractC0382d0 m1498f(C0402n0 c0402n0, C0410r0 c0410r0, boolean z10) {
        InterfaceC0418v0 interfaceC0418v0Mo240k = c0402n0.m1508b().mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return C0370V.m1414m(c0410r0, interfaceC0418v0Mo240k, c0402n0.m1507a(), z10, InterfaceC9262k.b.f34826b);
    }

    /* JADX INFO: renamed from: g */
    private final C0410r0 m1499g(AbstractC0367S abstractC0367S, C0410r0 c0410r0) {
        return AbstractC0371W.m1420a(abstractC0367S) ? abstractC0367S.mo1241K0() : c0410r0.m1552k(abstractC0367S.mo1241K0());
    }

    /* JADX INFO: renamed from: i */
    private final InterfaceC0338B0 m1500i(InterfaceC0338B0 interfaceC0338B0, C0402n0 c0402n0, int i10) {
        AbstractC0360M0 abstractC0360M0Mo1379O0 = interfaceC0338B0.getType().mo1379O0();
        if (!AbstractC0343E.m1281a(abstractC0360M0Mo1379O0)) {
            AbstractC0382d0 abstractC0382d0M1287a = AbstractC0346F0.m1287a(abstractC0360M0Mo1379O0);
            if (!AbstractC0371W.m1420a(abstractC0382d0M1287a) && AbstractC0889d.m3402E(abstractC0382d0M1287a)) {
                InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0382d0M1287a.mo1242L0();
                InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0Mo1242L0.mo267q();
                interfaceC0418v0Mo1242L0.getParameters().size();
                abstractC0382d0M1287a.mo1240J0().size();
                if (!(interfaceC1399hMo267q instanceof InterfaceC1410m0)) {
                    if (!(interfaceC1399hMo267q instanceof InterfaceC1408l0)) {
                        AbstractC0382d0 abstractC0382d0M1503l = m1503l(abstractC0382d0M1287a, c0402n0, i10);
                        m1494b(abstractC0382d0M1287a, abstractC0382d0M1503l);
                        return new C0342D0(interfaceC0338B0.mo1267b(), abstractC0382d0M1503l);
                    }
                    InterfaceC1408l0 interfaceC1408l0 = (InterfaceC1408l0) interfaceC1399hMo267q;
                    if (c0402n0.m1510d(interfaceC1408l0)) {
                        this.f1409a.mo1513b(interfaceC1408l0);
                        return new C0342D0(EnumC0362N0.INVARIANT, C0564l.m2302d(EnumC0563k.f1946y, interfaceC1408l0.getName().toString()));
                    }
                    List listMo1240J0 = abstractC0382d0M1287a.mo1240J0();
                    ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo1240J0, 10));
                    int i11 = 0;
                    for (Object obj : listMo1240J0) {
                        int i12 = i11 + 1;
                        if (i11 < 0) {
                            CollectionsKt.m34537w();
                        }
                        arrayList.add(m1502k((InterfaceC0338B0) obj, c0402n0, (InterfaceC1410m0) interfaceC0418v0Mo1242L0.getParameters().get(i11), i10 + 1));
                        i11 = i12;
                    }
                    AbstractC0382d0 abstractC0382d0M1501j = m1501j(C0402n0.f1412e.m1511a(c0402n0, interfaceC1408l0, arrayList), abstractC0382d0M1287a.mo1241K0(), abstractC0382d0M1287a.mo1243M0(), i10 + 1, false);
                    AbstractC0382d0 abstractC0382d0M1503l2 = m1503l(abstractC0382d0M1287a, c0402n0, i10);
                    if (!AbstractC0343E.m1281a(abstractC0382d0M1501j)) {
                        abstractC0382d0M1501j = AbstractC0390h0.m1485j(abstractC0382d0M1501j, abstractC0382d0M1503l2);
                    }
                    return new C0342D0(interfaceC0338B0.mo1267b(), abstractC0382d0M1501j);
                }
            }
        }
        return interfaceC0338B0;
    }

    /* JADX INFO: renamed from: j */
    private final AbstractC0382d0 m1501j(C0402n0 c0402n0, C0410r0 c0410r0, boolean z10, int i10, boolean z11) {
        InterfaceC0338B0 interfaceC0338B0M1502k = m1502k(new C0342D0(EnumC0362N0.INVARIANT, c0402n0.m1508b().mo178d0()), c0402n0, null, i10);
        AbstractC0367S type = interfaceC0338B0M1502k.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        AbstractC0382d0 abstractC0382d0M1287a = AbstractC0346F0.m1287a(type);
        if (AbstractC0371W.m1420a(abstractC0382d0M1287a)) {
            return abstractC0382d0M1287a;
        }
        interfaceC0338B0M1502k.mo1267b();
        m1493a(abstractC0382d0M1287a.getAnnotations(), AbstractC0413t.m1566a(c0410r0));
        AbstractC0382d0 abstractC0382d0M1357r = AbstractC0354J0.m1357r(m1495c(abstractC0382d0M1287a, c0410r0), z10);
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M1357r, "let(...)");
        return z11 ? AbstractC0390h0.m1485j(abstractC0382d0M1357r, m1498f(c0402n0, c0410r0, z10)) : abstractC0382d0M1357r;
    }

    /* JADX INFO: renamed from: k */
    private final InterfaceC0338B0 m1502k(InterfaceC0338B0 interfaceC0338B0, C0402n0 c0402n0, InterfaceC1410m0 interfaceC1410m0, int i10) {
        EnumC0362N0 enumC0362N0Mo5205n;
        EnumC0362N0 enumC0362N0;
        EnumC0362N0 enumC0362N1;
        f1407c.m1506b(i10, c0402n0.m1508b());
        if (interfaceC0338B0.mo1268c()) {
            Intrinsics.m34619d(interfaceC1410m0);
            InterfaceC0338B0 interfaceC0338B0M1358s = AbstractC0354J0.m1358s(interfaceC1410m0);
            Intrinsics.checkNotNullExpressionValue(interfaceC0338B0M1358s, "makeStarProjection(...)");
            return interfaceC0338B0M1358s;
        }
        AbstractC0367S type = interfaceC0338B0.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        InterfaceC0338B0 interfaceC0338B0M1509c = c0402n0.m1509c(type.mo1242L0());
        if (interfaceC0338B0M1509c == null) {
            return m1500i(interfaceC0338B0, c0402n0, i10);
        }
        if (interfaceC0338B0M1509c.mo1268c()) {
            Intrinsics.m34619d(interfaceC1410m0);
            InterfaceC0338B0 interfaceC0338B0M1358s2 = AbstractC0354J0.m1358s(interfaceC1410m0);
            Intrinsics.checkNotNullExpressionValue(interfaceC0338B0M1358s2, "makeStarProjection(...)");
            return interfaceC0338B0M1358s2;
        }
        AbstractC0360M0 abstractC0360M0Mo1379O0 = interfaceC0338B0M1509c.getType().mo1379O0();
        EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0M1509c.mo1267b();
        Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b, "getProjectionKind(...)");
        EnumC0362N0 enumC0362N0Mo1267b2 = interfaceC0338B0.mo1267b();
        Intrinsics.checkNotNullExpressionValue(enumC0362N0Mo1267b2, "getProjectionKind(...)");
        if (enumC0362N0Mo1267b2 != enumC0362N0Mo1267b && enumC0362N0Mo1267b2 != (enumC0362N1 = EnumC0362N0.INVARIANT)) {
            if (enumC0362N0Mo1267b == enumC0362N1) {
                enumC0362N0Mo1267b = enumC0362N0Mo1267b2;
            } else {
                this.f1409a.mo1512a(c0402n0.m1508b(), interfaceC1410m0, abstractC0360M0Mo1379O0);
            }
        }
        if (interfaceC1410m0 == null || (enumC0362N0Mo5205n = interfaceC1410m0.mo5205n()) == null) {
            enumC0362N0Mo5205n = EnumC0362N0.INVARIANT;
        }
        if (enumC0362N0Mo5205n != enumC0362N0Mo1267b && enumC0362N0Mo5205n != (enumC0362N0 = EnumC0362N0.INVARIANT)) {
            if (enumC0362N0Mo1267b == enumC0362N0) {
                enumC0362N0Mo1267b = enumC0362N0;
            } else {
                this.f1409a.mo1512a(c0402n0.m1508b(), interfaceC1410m0, abstractC0360M0Mo1379O0);
            }
        }
        m1493a(type.getAnnotations(), abstractC0360M0Mo1379O0.getAnnotations());
        return new C0342D0(enumC0362N0Mo1267b, m1497e(AbstractC0346F0.m1287a(abstractC0360M0Mo1379O0), type));
    }

    /* JADX INFO: renamed from: l */
    private final AbstractC0382d0 m1503l(AbstractC0382d0 abstractC0382d0, C0402n0 c0402n0, int i10) {
        InterfaceC0418v0 interfaceC0418v0Mo1242L0 = abstractC0382d0.mo1242L0();
        List listMo1240J0 = abstractC0382d0.mo1240J0();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listMo1240J0, 10));
        int i11 = 0;
        for (Object obj : listMo1240J0) {
            int i12 = i11 + 1;
            if (i11 < 0) {
                CollectionsKt.m34537w();
            }
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) obj;
            InterfaceC0338B0 interfaceC0338B0M1502k = m1502k(interfaceC0338B0, c0402n0, (InterfaceC1410m0) interfaceC0418v0Mo1242L0.getParameters().get(i11), i10 + 1);
            if (!interfaceC0338B0M1502k.mo1268c()) {
                interfaceC0338B0M1502k = new C0342D0(interfaceC0338B0M1502k.mo1267b(), AbstractC0354J0.m1356q(interfaceC0338B0M1502k.getType(), interfaceC0338B0.getType().mo1243M0()));
            }
            arrayList.add(interfaceC0338B0M1502k);
            i11 = i12;
        }
        return AbstractC0346F0.m1292f(abstractC0382d0, arrayList, null, 2, null);
    }

    /* JADX INFO: renamed from: h */
    public final AbstractC0382d0 m1504h(C0402n0 typeAliasExpansion, C0410r0 attributes) {
        Intrinsics.checkNotNullParameter(typeAliasExpansion, "typeAliasExpansion");
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        return m1501j(typeAliasExpansion, attributes, false, 0, true);
    }
}
