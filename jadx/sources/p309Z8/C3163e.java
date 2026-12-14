package p309Z8;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IndexedValue;
import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0354J0;
import p034C9.AbstractC0367S;
import p034C9.AbstractC0382d0;
import p034C9.AbstractC0412s0;
import p034C9.C0336A0;
import p034C9.C0342D0;
import p034C9.C0370V;
import p034C9.C0373Y;
import p034C9.C0410r0;
import p034C9.EnumC0352I0;
import p034C9.EnumC0362N0;
import p034C9.InterfaceC0338B0;
import p034C9.InterfaceC0418v0;
import p058E9.C0561i;
import p058E9.C0564l;
import p058E9.EnumC0563k;
import p094H9.AbstractC0889d;
import p105I8.EnumC0992l;
import p129K8.C1250d;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1410m0;
import p153M8.C1555o;
import p153M8.InterfaceC1543c;
import p153M8.InterfaceC1548h;
import p249U8.AbstractC2540V;
import p285X8.C2869g;
import p285X8.C2873k;
import p285X8.InterfaceC2878p;
import p336b9.AbstractC4009A;
import p336b9.InterfaceC4011C;
import p336b9.InterfaceC4018f;
import p336b9.InterfaceC4019g;
import p336b9.InterfaceC4021i;
import p336b9.InterfaceC4022j;
import p336b9.InterfaceC4034v;
import p336b9.InterfaceC4036x;
import p336b9.InterfaceC4037y;
import p449k9.C7918b;
import p449k9.C7919c;

/* JADX INFO: renamed from: Z8.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C3163e {

    /* JADX INFO: renamed from: a */
    private final C2873k f11281a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC2878p f11282b;

    /* JADX INFO: renamed from: c */
    private final C3165g f11283c;

    /* JADX INFO: renamed from: d */
    private final C0336A0 f11284d;

    /* JADX WARN: Multi-variable type inference failed */
    public C3163e(C2873k c10, InterfaceC2878p typeParameterResolver) {
        Intrinsics.checkNotNullParameter(c10, "c");
        Intrinsics.checkNotNullParameter(typeParameterResolver, "typeParameterResolver");
        this.f11281a = c10;
        this.f11282b = typeParameterResolver;
        C3165g c3165g = new C3165g();
        this.f11283c = c3165g;
        this.f11284d = new C0336A0(c3165g, null, 2, 0 == true ? 1 : 0);
    }

    /* JADX INFO: renamed from: b */
    private final boolean m12310b(InterfaceC4022j interfaceC4022j, InterfaceC1393e interfaceC1393e) {
        EnumC0362N0 enumC0362N0Mo5205n;
        if (!AbstractC4009A.m18263a((InterfaceC4036x) CollectionsKt.m34301w0(interfaceC4022j.mo8334F()))) {
            return false;
        }
        List parameters = C1250d.f4118a.m4698b(interfaceC1393e).mo240k().getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
        InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) CollectionsKt.m34301w0(parameters);
        return (interfaceC1410m0 == null || (enumC0362N0Mo5205n = interfaceC1410m0.mo5205n()) == null || enumC0362N0Mo5205n == EnumC0362N0.OUT_VARIANCE) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:10:0x0022  */
    /* JADX INFO: renamed from: c */
    private final List m12311c(InterfaceC4022j interfaceC4022j, C3159a c3159a, InterfaceC0418v0 interfaceC0418v0) {
        boolean z10;
        if (!interfaceC4022j.mo8337y()) {
            if (interfaceC4022j.mo8334F().isEmpty()) {
                List parameters = interfaceC0418v0.getParameters();
                Intrinsics.checkNotNullExpressionValue(parameters, "getParameters(...)");
                z10 = parameters.isEmpty() ? false : true;
            }
        }
        List parameters2 = interfaceC0418v0.getParameters();
        Intrinsics.checkNotNullExpressionValue(parameters2, "getParameters(...)");
        if (z10) {
            return m12312d(interfaceC4022j, parameters2, interfaceC0418v0, c3159a);
        }
        if (parameters2.size() != interfaceC4022j.mo8334F().size()) {
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters2, 10));
            Iterator it = parameters2.iterator();
            while (it.hasNext()) {
                arrayList.add(new C0342D0(C0564l.m2302d(EnumC0563k.f1907b0, ((InterfaceC1410m0) it.next()).getName().m34183b())));
            }
            return CollectionsKt.m34262T0(arrayList);
        }
        Iterable<IndexedValue> iterableB1 = CollectionsKt.m34278b1(interfaceC4022j.mo8334F());
        ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(iterableB1, 10));
        for (IndexedValue indexedValue : iterableB1) {
            int index = indexedValue.getIndex();
            InterfaceC4036x interfaceC4036x = (InterfaceC4036x) indexedValue.getValue();
            parameters2.size();
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) parameters2.get(index);
            C3159a c3159aM12307b = AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 7, null);
            Intrinsics.m34619d(interfaceC1410m0);
            arrayList2.add(m12323q(interfaceC4036x, c3159aM12307b, interfaceC1410m0));
        }
        return CollectionsKt.m34262T0(arrayList2);
    }

    /* JADX INFO: renamed from: d */
    private final List m12312d(InterfaceC4022j interfaceC4022j, List list, InterfaceC0418v0 interfaceC0418v0, C3159a c3159a) {
        C3163e c3163e;
        InterfaceC4022j interfaceC4022j2;
        InterfaceC0418v0 interfaceC0418v1;
        C3159a c3159a2;
        InterfaceC0338B0 interfaceC0338B0Mo1286a;
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC1410m0 interfaceC1410m0 = (InterfaceC1410m0) it.next();
            if (AbstractC0889d.m3420q(interfaceC1410m0, null, c3159a.mo1295c())) {
                interfaceC0338B0Mo1286a = AbstractC0354J0.m1359t(interfaceC1410m0, c3159a);
                c3163e = this;
                interfaceC4022j2 = interfaceC4022j;
                interfaceC0418v1 = interfaceC0418v0;
                c3159a2 = c3159a;
            } else {
                c3163e = this;
                interfaceC4022j2 = interfaceC4022j;
                interfaceC0418v1 = interfaceC0418v0;
                c3159a2 = c3159a;
                interfaceC0338B0Mo1286a = c3163e.f11283c.mo1286a(interfaceC1410m0, c3159a2.m12302j(interfaceC4022j2.mo8337y()), c3163e.f11284d, new C0373Y(this.f11281a.m11230e(), new C3162d(c3163e, interfaceC1410m0, c3159a2, interfaceC0418v1, interfaceC4022j2)));
            }
            arrayList.add(interfaceC0338B0Mo1286a);
            this = c3163e;
            c3159a = c3159a2;
            interfaceC0418v0 = interfaceC0418v1;
            interfaceC4022j = interfaceC4022j2;
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e */
    public static final AbstractC0367S m12313e(C3163e c3163e, InterfaceC1410m0 interfaceC1410m0, C3159a c3159a, InterfaceC0418v0 interfaceC0418v0, InterfaceC4022j interfaceC4022j) {
        C0336A0 c0336a0 = c3163e.f11284d;
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0.mo267q();
        return c0336a0.m1258e(interfaceC1410m0, c3159a.m12303k(interfaceC1399hMo267q != null ? interfaceC1399hMo267q.mo180s() : null).m12302j(interfaceC4022j.mo8337y()));
    }

    /* JADX INFO: renamed from: f */
    private final AbstractC0382d0 m12314f(InterfaceC4022j interfaceC4022j, C3159a c3159a, AbstractC0382d0 abstractC0382d0) {
        InterfaceC4022j interfaceC4022j2;
        C0410r0 c0410r0M1565b;
        if (abstractC0382d0 == null || (c0410r0M1565b = abstractC0382d0.mo1241K0()) == null) {
            interfaceC4022j2 = interfaceC4022j;
            c0410r0M1565b = AbstractC0412s0.m1565b(new C2869g(this.f11281a, interfaceC4022j2, false, 4, null));
        } else {
            interfaceC4022j2 = interfaceC4022j;
        }
        C0410r0 c0410r0 = c0410r0M1565b;
        InterfaceC0418v0 interfaceC0418v0M12315g = m12315g(interfaceC4022j2, c3159a);
        if (interfaceC0418v0M12315g == null) {
            return null;
        }
        boolean zM12318j = m12318j(c3159a);
        return (Intrinsics.m34617b(abstractC0382d0 != null ? abstractC0382d0.mo1242L0() : null, interfaceC0418v0M12315g) && !interfaceC4022j2.mo8337y() && zM12318j) ? abstractC0382d0.mo1262P0(true) : C0370V.m1412k(c0410r0, interfaceC0418v0M12315g, m12311c(interfaceC4022j2, c3159a, interfaceC0418v0M12315g), zM12318j, null, 16, null);
    }

    /* JADX INFO: renamed from: g */
    private final InterfaceC0418v0 m12315g(InterfaceC4022j interfaceC4022j, C3159a c3159a) {
        InterfaceC0418v0 interfaceC0418v0Mo240k;
        InterfaceC4021i interfaceC4021iMo8335j = interfaceC4022j.mo8335j();
        if (interfaceC4021iMo8335j == null) {
            return m12316h(interfaceC4022j);
        }
        if (!(interfaceC4021iMo8335j instanceof InterfaceC4019g)) {
            if (interfaceC4021iMo8335j instanceof InterfaceC4037y) {
                InterfaceC1410m0 interfaceC1410m0Mo11235a = this.f11282b.mo11235a((InterfaceC4037y) interfaceC4021iMo8335j);
                if (interfaceC1410m0Mo11235a != null) {
                    return interfaceC1410m0Mo11235a.mo240k();
                }
                return null;
            }
            throw new IllegalStateException("Unknown classifier kind: " + interfaceC4021iMo8335j);
        }
        InterfaceC4019g interfaceC4019g = (InterfaceC4019g) interfaceC4021iMo8335j;
        C7919c c7919cMo8319d = interfaceC4019g.mo8319d();
        if (c7919cMo8319d != null) {
            InterfaceC1393e interfaceC1393eM12319k = m12319k(interfaceC4022j, c3159a, c7919cMo8319d);
            if (interfaceC1393eM12319k == null) {
                interfaceC1393eM12319k = this.f11281a.m11226a().m11204n().mo11236a(interfaceC4019g);
            }
            return (interfaceC1393eM12319k == null || (interfaceC0418v0Mo240k = interfaceC1393eM12319k.mo240k()) == null) ? m12316h(interfaceC4022j) : interfaceC0418v0Mo240k;
        }
        throw new AssertionError("Class type should have a FQ name: " + interfaceC4021iMo8335j);
    }

    /* JADX INFO: renamed from: h */
    private final InterfaceC0418v0 m12316h(InterfaceC4022j interfaceC4022j) {
        InterfaceC0418v0 interfaceC0418v0Mo240k = this.f11281a.m11226a().m11192b().m25757f().m40203r().m5174d(C7918b.f30495d.m34146c(new C7919c(interfaceC4022j.mo8338z())), CollectionsKt.m34519e(0)).mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return interfaceC0418v0Mo240k;
    }

    /* JADX INFO: renamed from: i */
    private final boolean m12317i(EnumC0362N0 enumC0362N0, InterfaceC1410m0 interfaceC1410m0) {
        return (interfaceC1410m0.mo5205n() == EnumC0362N0.INVARIANT || enumC0362N0 == interfaceC1410m0.mo5205n()) ? false : true;
    }

    /* JADX INFO: renamed from: j */
    private final boolean m12318j(C3159a c3159a) {
        return (c3159a.m12299g() == EnumC3161c.FLEXIBLE_LOWER_BOUND || c3159a.m12300h() || c3159a.mo1294b() == EnumC0352I0.SUPERTYPE) ? false : true;
    }

    /* JADX INFO: renamed from: k */
    private final InterfaceC1393e m12319k(InterfaceC4022j interfaceC4022j, C3159a c3159a, C7919c c7919c) {
        if (c3159a.m12300h() && Intrinsics.m34617b(c7919c, AbstractC3164f.f11285a)) {
            return this.f11281a.m11226a().m11206p().m3816d();
        }
        C1250d c1250d = C1250d.f4118a;
        InterfaceC1393e interfaceC1393eM4696f = C1250d.m4696f(c1250d, c7919c, this.f11281a.m11229d().mo2265o(), null, 4, null);
        if (interfaceC1393eM4696f == null) {
            return null;
        }
        return (c1250d.m4700d(interfaceC1393eM4696f) && (c3159a.m12299g() == EnumC3161c.FLEXIBLE_LOWER_BOUND || c3159a.mo1294b() == EnumC0352I0.SUPERTYPE || m12310b(interfaceC4022j, interfaceC1393eM4696f))) ? c1250d.m4698b(interfaceC1393eM4696f) : interfaceC1393eM4696f;
    }

    /* JADX INFO: renamed from: m */
    public static /* synthetic */ AbstractC0367S m12320m(C3163e c3163e, InterfaceC4018f interfaceC4018f, C3159a c3159a, boolean z10, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            z10 = false;
        }
        return c3163e.m12324l(interfaceC4018f, c3159a, z10);
    }

    /* JADX INFO: renamed from: n */
    private final AbstractC0367S m12321n(InterfaceC4022j interfaceC4022j, C3159a c3159a) {
        boolean z10 = (c3159a.m12300h() || c3159a.mo1294b() == EnumC0352I0.SUPERTYPE) ? false : true;
        boolean zMo8337y = interfaceC4022j.mo8337y();
        if (!zMo8337y && !z10) {
            AbstractC0382d0 abstractC0382d0M12314f = m12314f(interfaceC4022j, c3159a, null);
            return abstractC0382d0M12314f != null ? abstractC0382d0M12314f : m12322o(interfaceC4022j);
        }
        AbstractC0382d0 abstractC0382d0M12314f2 = m12314f(interfaceC4022j, c3159a.m12304l(EnumC3161c.FLEXIBLE_LOWER_BOUND), null);
        if (abstractC0382d0M12314f2 == null) {
            return m12322o(interfaceC4022j);
        }
        AbstractC0382d0 abstractC0382d0M12314f3 = m12314f(interfaceC4022j, c3159a.m12304l(EnumC3161c.FLEXIBLE_UPPER_BOUND), abstractC0382d0M12314f2);
        if (abstractC0382d0M12314f3 == null) {
            return m12322o(interfaceC4022j);
        }
        return zMo8337y ? new C3169k(abstractC0382d0M12314f2, abstractC0382d0M12314f3) : C0370V.m1406e(abstractC0382d0M12314f2, abstractC0382d0M12314f3);
    }

    /* JADX INFO: renamed from: o */
    private static final C0561i m12322o(InterfaceC4022j interfaceC4022j) {
        return C0564l.m2302d(EnumC0563k.f1914f, interfaceC4022j.mo8336q());
    }

    /* JADX INFO: renamed from: q */
    private final InterfaceC0338B0 m12323q(InterfaceC4036x interfaceC4036x, C3159a c3159a, InterfaceC1410m0 interfaceC1410m0) {
        if (!(interfaceC4036x instanceof InterfaceC4011C)) {
            return new C0342D0(EnumC0362N0.INVARIANT, m12325p(interfaceC4036x, c3159a));
        }
        InterfaceC4011C interfaceC4011C = (InterfaceC4011C) interfaceC4036x;
        InterfaceC4036x interfaceC4036xMo8248C = interfaceC4011C.mo8248C();
        EnumC0362N0 enumC0362N0 = interfaceC4011C.mo8249J() ? EnumC0362N0.OUT_VARIANCE : EnumC0362N0.IN_VARIANCE;
        if (interfaceC4036xMo8248C == null || m12317i(enumC0362N0, interfaceC1410m0)) {
            InterfaceC0338B0 interfaceC0338B0M1359t = AbstractC0354J0.m1359t(interfaceC1410m0, c3159a);
            Intrinsics.checkNotNullExpressionValue(interfaceC0338B0M1359t, "makeStarProjection(...)");
            return interfaceC0338B0M1359t;
        }
        InterfaceC1543c interfaceC1543cM9896a = AbstractC2540V.m9896a(this.f11281a, interfaceC4011C);
        AbstractC0367S abstractC0367SM12325p = m12325p(interfaceC4036xMo8248C, AbstractC3160b.m12307b(EnumC0352I0.COMMON, false, false, null, 7, null));
        if (interfaceC1543cM9896a != null) {
            abstractC0367SM12325p = AbstractC0889d.m3400C(abstractC0367SM12325p, InterfaceC1548h.f5150g.m5835a(CollectionsKt.m34244B0(abstractC0367SM12325p.getAnnotations(), interfaceC1543cM9896a)));
        }
        return AbstractC0889d.m3414k(abstractC0367SM12325p, enumC0362N0, interfaceC1410m0);
    }

    /* JADX INFO: renamed from: l */
    public final AbstractC0367S m12324l(InterfaceC4018f arrayType, C3159a attr, boolean z10) {
        Intrinsics.checkNotNullParameter(arrayType, "arrayType");
        Intrinsics.checkNotNullParameter(attr, "attr");
        InterfaceC4036x interfaceC4036xMo8297o = arrayType.mo8297o();
        InterfaceC4034v interfaceC4034v = interfaceC4036xMo8297o instanceof InterfaceC4034v ? (InterfaceC4034v) interfaceC4036xMo8297o : null;
        EnumC0992l type = interfaceC4034v != null ? interfaceC4034v.getType() : null;
        C2869g c2869g = new C2869g(this.f11281a, arrayType, true);
        if (type != null) {
            AbstractC0382d0 abstractC0382d0M3769P = this.f11281a.m11229d().mo2265o().m3769P(type);
            Intrinsics.m34619d(abstractC0382d0M3769P);
            AbstractC0367S abstractC0367SM3400C = AbstractC0889d.m3400C(abstractC0382d0M3769P, new C1555o(abstractC0382d0M3769P.getAnnotations(), c2869g));
            Intrinsics.m34620e(abstractC0367SM3400C, "null cannot be cast to non-null type org.jetbrains.kotlin.types.SimpleType");
            AbstractC0382d0 abstractC0382d0 = (AbstractC0382d0) abstractC0367SM3400C;
            return attr.m12300h() ? abstractC0382d0 : C0370V.m1406e(abstractC0382d0, abstractC0382d0.mo1262P0(true));
        }
        AbstractC0367S abstractC0367SM12325p = m12325p(interfaceC4036xMo8297o, AbstractC3160b.m12307b(EnumC0352I0.COMMON, attr.m12300h(), false, null, 6, null));
        if (attr.m12300h()) {
            AbstractC0382d0 abstractC0382d0M3786n = this.f11281a.m11229d().mo2265o().m3786n(z10 ? EnumC0362N0.OUT_VARIANCE : EnumC0362N0.INVARIANT, abstractC0367SM12325p, c2869g);
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3786n, "getArrayType(...)");
            return abstractC0382d0M3786n;
        }
        AbstractC0382d0 abstractC0382d0M3786n2 = this.f11281a.m11229d().mo2265o().m3786n(EnumC0362N0.INVARIANT, abstractC0367SM12325p, c2869g);
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3786n2, "getArrayType(...)");
        return C0370V.m1406e(abstractC0382d0M3786n2, this.f11281a.m11229d().mo2265o().m3786n(EnumC0362N0.OUT_VARIANCE, abstractC0367SM12325p, c2869g).mo1262P0(true));
    }

    /* JADX INFO: renamed from: p */
    public final AbstractC0367S m12325p(InterfaceC4036x interfaceC4036x, C3159a attr) {
        AbstractC0367S abstractC0367SM12325p;
        Intrinsics.checkNotNullParameter(attr, "attr");
        if (interfaceC4036x instanceof InterfaceC4034v) {
            EnumC0992l type = ((InterfaceC4034v) interfaceC4036x).getType();
            AbstractC0382d0 abstractC0382d0M3770S = type != null ? this.f11281a.m11229d().mo2265o().m3770S(type) : this.f11281a.m11229d().mo2265o().m3777a0();
            Intrinsics.m34619d(abstractC0382d0M3770S);
            return abstractC0382d0M3770S;
        }
        if (interfaceC4036x instanceof InterfaceC4022j) {
            return m12321n((InterfaceC4022j) interfaceC4036x, attr);
        }
        if (interfaceC4036x instanceof InterfaceC4018f) {
            return m12320m(this, (InterfaceC4018f) interfaceC4036x, attr, false, 4, null);
        }
        if (interfaceC4036x instanceof InterfaceC4011C) {
            InterfaceC4036x interfaceC4036xMo8248C = ((InterfaceC4011C) interfaceC4036x).mo8248C();
            if (interfaceC4036xMo8248C != null && (abstractC0367SM12325p = m12325p(interfaceC4036xMo8248C, attr)) != null) {
                return abstractC0367SM12325p;
            }
            AbstractC0382d0 abstractC0382d0M3796z = this.f11281a.m11229d().mo2265o().m3796z();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3796z, "getDefaultBound(...)");
            return abstractC0382d0M3796z;
        }
        if (interfaceC4036x == null) {
            AbstractC0382d0 abstractC0382d0M3796z2 = this.f11281a.m11229d().mo2265o().m3796z();
            Intrinsics.checkNotNullExpressionValue(abstractC0382d0M3796z2, "getDefaultBound(...)");
            return abstractC0382d0M3796z2;
        }
        throw new UnsupportedOperationException("Unsupported type: " + interfaceC4036x);
    }
}
