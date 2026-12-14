package p309Z8;

import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0344E0;
import p034C9.AbstractC0345F;
import p034C9.AbstractC0357L;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0371W;
import p034C9.AbstractC0382d0;
import p034C9.C0336A0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0410r0;
import p034C9.EnumC0352I0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p046D9.AbstractC0473g;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p105I8.AbstractC0989i;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p449k9.C7918b;
import p462l8.AbstractC8213r;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: Z8.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3167i extends AbstractC0344E0 {

    /* JADX INFO: renamed from: e */
    public static final a f11291e = new a(null);

    /* JADX INFO: renamed from: f */
    private static final C3159a f11292f;

    /* JADX INFO: renamed from: g */
    private static final C3159a f11293g;

    /* JADX INFO: renamed from: c */
    private final C3165g f11294c;

    /* JADX INFO: renamed from: d */
    private final C0336A0 f11295d;

    /* JADX INFO: renamed from: Z8.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private a() {
        }
    }

    static {
        EnumC0352I0 enumC0352I0 = EnumC0352I0.COMMON;
        f11292f = AbstractC3160b.m12307b(enumC0352I0, false, true, null, 5, null).m12304l(EnumC3161c.FLEXIBLE_LOWER_BOUND);
        f11293g = AbstractC3160b.m12307b(enumC0352I0, false, true, null, 5, null).m12304l(EnumC3161c.FLEXIBLE_UPPER_BOUND);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C3167i(C0336A0 c0336a0) {
        C3165g c3165g = new C3165g();
        this.f11294c = c3165g;
        if (c0336a0 == null) {
            c0336a0 = new C0336A0(c3165g, null, 2, 0 == true ? 1 : 0);
        }
        this.f11295d = c0336a0;
    }

    /* JADX INFO: renamed from: j */
    private final Pair m12328j(AbstractC0382d0 abstractC0382d0, InterfaceC1393e interfaceC1393e, C3159a c3159a) {
        if (abstractC0382d0.mo1242L0().getParameters().isEmpty()) {
            return AbstractC8213r.m35247a(abstractC0382d0, Boolean.FALSE);
        }
        if (AbstractC0989i.m3729d0(abstractC0382d0)) {
            InterfaceC0338B0 interfaceC0338B0 = (InterfaceC0338B0) abstractC0382d0.mo1240J0().get(0);
            EnumC0362N0 enumC0362N0Mo1267b = interfaceC0338B0.mo1267b();
            AbstractC0367S type = interfaceC0338B0.getType();
            Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
            return AbstractC8213r.m35247a(C0370V.m1412k(abstractC0382d0.mo1241K0(), abstractC0382d0.mo1242L0(), CollectionsKt.m34519e(new C0342D0(enumC0362N0Mo1267b, m12330l(type, c3159a))), abstractC0382d0.mo1243M0(), null, 16, null), Boolean.FALSE);
        }
        if (AbstractC0371W.m1420a(abstractC0382d0)) {
            return AbstractC8213r.m35247a(C0564l.m2302d(EnumC0563k.f1895P, abstractC0382d0.mo1242L0().toString()), Boolean.FALSE);
        }
        InterfaceC9262k interfaceC9262kMo5208w = interfaceC1393e.mo5208w(this);
        Intrinsics.checkNotNullExpressionValue(interfaceC9262kMo5208w, "getMemberScope(...)");
        C0410r0 c0410r0Mo1241K0 = abstractC0382d0.mo1241K0();
        InterfaceC0418v0 interfaceC0418v0Mo240k = interfaceC1393e.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        List<InterfaceC1410m0> parameters = interfaceC1393e.mo240k().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
        for (InterfaceC1410m0 interfaceC1410m0 : parameters) {
            C3165g c3165g = this.f11294c;
            Intrinsics.m34619d(interfaceC1410m0);
            arrayList.add(AbstractC0345F.m1285b(c3165g, interfaceC1410m0, c3159a, this.f11295d, null, 8, null));
        }
        return AbstractC8213r.m35247a(C0370V.m1415n(c0410r0Mo1241K0, interfaceC0418v0Mo240k, arrayList, abstractC0382d0.mo1243M0(), interfaceC9262kMo5208w, new C3166h(interfaceC1393e, this, abstractC0382d0, c3159a)), Boolean.TRUE);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k */
    public static final AbstractC0382d0 m12329k(InterfaceC1393e interfaceC1393e, C3167i c3167i, AbstractC0382d0 abstractC0382d0, C3159a c3159a, AbstractC0473g kotlinTypeRefiner) {
        InterfaceC1393e interfaceC1393eMo1868b;
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        C7918b c7918bM38596n = AbstractC9005e.m38596n(interfaceC1393e);
        if (c7918bM38596n == null || (interfaceC1393eMo1868b = kotlinTypeRefiner.mo1868b(c7918bM38596n)) == null || Intrinsics.m34617b(interfaceC1393eMo1868b, interfaceC1393e)) {
            return null;
        }
        return (AbstractC0382d0) c3167i.m12328j(abstractC0382d0, interfaceC1393eMo1868b, c3159a).m34239c();
    }

    /* JADX INFO: renamed from: l */
    private final AbstractC0367S m12330l(AbstractC0367S abstractC0367S, C3159a c3159a) {
        InterfaceC1399h interfaceC1399hMo267q = abstractC0367S.mo1242L0().mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
            return m12330l(this.f11295d.m1258e((InterfaceC1410m0) interfaceC1399hMo267q, c3159a.m12302j(true)), c3159a);
        }
        if (!(interfaceC1399hMo267q instanceof InterfaceC1393e)) {
            throw new IllegalStateException(("Unexpected declaration kind: " + interfaceC1399hMo267q).toString());
        }
        InterfaceC1399h interfaceC1399hMo267q2 = AbstractC0357L.m1372d(abstractC0367S).mo1242L0().mo267q();
        if (interfaceC1399hMo267q2 instanceof InterfaceC1393e) {
            Pair pairM12328j = m12328j(AbstractC0357L.m1371c(abstractC0367S), (InterfaceC1393e) interfaceC1399hMo267q, f11292f);
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) pairM12328j.getFirst();
            boolean zBooleanValue = ((Boolean) pairM12328j.getSecond()).booleanValue();
            Pair pairM12328j2 = m12328j(AbstractC0357L.m1372d(abstractC0367S), (InterfaceC1393e) interfaceC1399hMo267q2, f11293g);
            AbstractC0382d0 abstractC0382d1 = (AbstractC0382d0) pairM12328j2.getFirst();
            return (zBooleanValue || ((Boolean) pairM12328j2.getSecond()).booleanValue()) ? new C3169k(abstractC0382d0, abstractC0382d1) : C0370V.m1406e(abstractC0382d0, abstractC0382d1);
        }
        throw new IllegalStateException(("For some reason declaration for upper bound is not a class but \"" + interfaceC1399hMo267q2 + "\" while for lower it's \"" + interfaceC1399hMo267q + '\"').toString());
    }

    /* JADX INFO: renamed from: m */
    static /* synthetic */ AbstractC0367S m12331m(C3167i c3167i, AbstractC0367S abstractC0367S, C3159a c3159a, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            c3159a = new C3159a(EnumC0352I0.COMMON, null, false, false, null, null, 62, null);
        }
        return c3167i.m12330l(abstractC0367S, c3159a);
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: f */
    public boolean mo1277f() {
        return false;
    }

    @Override // p034C9.AbstractC0344E0
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public C0342D0 mo1276e(AbstractC0367S key) {
        Intrinsics.checkNotNullParameter(key, "key");
        return new C0342D0(m12331m(this, key, null, 2, null));
    }

    public /* synthetic */ C3167i(C0336A0 c0336a0, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this((i10 & 1) != 0 ? null : c0336a0);
    }
}
