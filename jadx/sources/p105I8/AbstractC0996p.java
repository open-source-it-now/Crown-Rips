package p105I8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p022B9.InterfaceC0205n;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p058E9.C0564l;
import p094H9.AbstractC0889d;
import p141L8.AbstractC1423t;
import p141L8.EnumC1364E;
import p141L8.EnumC1395f;
import p141L8.InterfaceC1400h0;
import p153M8.InterfaceC1548h;
import p177O8.C1843G;
import p177O8.C1856U;
import p177O8.C1876p;
import p449k9.C7922f;

/* JADX INFO: renamed from: I8.p */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0996p {

    /* JADX INFO: renamed from: a */
    private static final C1843G f3238a;

    static {
        C1876p c1876p = new C1876p(C0564l.f1952a.m2311i(), C0995o.f3130s);
        EnumC1395f enumC1395f = EnumC1395f.INTERFACE;
        C7922f c7922fM34152f = C0995o.f3133v.m34152f();
        InterfaceC1400h0 interfaceC1400h0 = InterfaceC1400h0.f4611a;
        InterfaceC0205n interfaceC0205n = C0197f.f704e;
        C1843G c1843g = new C1843G(c1876p, enumC1395f, false, false, c7922fM34152f, interfaceC1400h0, interfaceC0205n);
        c1843g.m7114K0(EnumC1364E.ABSTRACT);
        c1843g.m7116M0(AbstractC1423t.f4623e);
        c1843g.m7115L0(CollectionsKt.m34519e(C1856U.m7199P0(c1843g, InterfaceC1548h.f5150g.m5836b(), false, EnumC0362N0.IN_VARIANCE, C7922f.m34180f("T"), 0, interfaceC0205n)));
        c1843g.m7112I0();
        f3238a = c1843g;
    }

    /* JADX INFO: renamed from: a */
    public static final AbstractC0382d0 m3832a(AbstractC0367S suspendFunType) {
        Intrinsics.checkNotNullParameter(suspendFunType, "suspendFunType");
        AbstractC0988h.m3709r(suspendFunType);
        AbstractC0989i abstractC0989iM3417n = AbstractC0889d.m3417n(suspendFunType);
        InterfaceC1548h annotations = suspendFunType.getAnnotations();
        AbstractC0367S abstractC0367SM3702k = AbstractC0988h.m3702k(suspendFunType);
        List listM3696e = AbstractC0988h.m3696e(suspendFunType);
        List listM3704m = AbstractC0988h.m3704m(suspendFunType);
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(listM3704m, 10));
        Iterator it = listM3704m.iterator();
        while (it.hasNext()) {
            arrayList.add(((InterfaceC0338B0) it.next()).getType());
        }
        C0410r0 c0410r0M1560k = C0410r0.f1427b.m1560k();
        InterfaceC0418v0 interfaceC0418v0Mo240k = f3238a.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        List listD0 = CollectionsKt.m34246D0(arrayList, C0370V.m1412k(c0410r0M1560k, interfaceC0418v0Mo240k, CollectionsKt.m34519e(AbstractC0889d.m3407d(AbstractC0988h.m3703l(suspendFunType))), false, null, 16, null));
        AbstractC0382d0 abstractC0382d0M3764J = AbstractC0889d.m3417n(suspendFunType).m3764J();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3764J, "getNullableAnyType(...)");
        return AbstractC0988h.m3693b(abstractC0989iM3417n, annotations, abstractC0367SM3702k, listM3696e, listD0, null, abstractC0382d0M3764J, (128 & 128) != 0 ? false : false).mo1262P0(suspendFunType.mo1243M0());
    }
}
