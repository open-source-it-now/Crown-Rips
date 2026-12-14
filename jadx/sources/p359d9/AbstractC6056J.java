package p359d9;

import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p034C9.InterfaceC0350H0;
import p082G9.InterfaceC0830i;
import p082G9.InterfaceC0837p;
import p105I8.EnumC0992l;
import p129K8.C1249c;
import p347c9.AbstractC4153t0;
import p449k9.C7918b;
import p449k9.C7920d;
import p561t9.C9061d;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: d9.J */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6056J {
    /* JADX INFO: renamed from: a */
    public static final Object m25660a(InterfaceC6076t interfaceC6076t, Object possiblyPrimitiveType, boolean z10) {
        Intrinsics.checkNotNullParameter(interfaceC6076t, "<this>");
        Intrinsics.checkNotNullParameter(possiblyPrimitiveType, "possiblyPrimitiveType");
        return z10 ? interfaceC6076t.mo25792d(possiblyPrimitiveType) : possiblyPrimitiveType;
    }

    /* JADX INFO: renamed from: b */
    public static final Object m25661b(InterfaceC0350H0 interfaceC0350H0, InterfaceC0830i type, InterfaceC6076t typeFactory, C6055I mode) {
        List listM4685i;
        Intrinsics.checkNotNullParameter(interfaceC0350H0, "<this>");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(typeFactory, "typeFactory");
        Intrinsics.checkNotNullParameter(mode, "mode");
        InterfaceC0837p interfaceC0837pMo1972u0 = interfaceC0350H0.mo1972u0(type);
        if (!interfaceC0350H0.mo1960n(interfaceC0837pMo1972u0)) {
            return null;
        }
        EnumC0992l enumC0992lMo1330y = interfaceC0350H0.mo1330y(interfaceC0837pMo1972u0);
        if (enumC0992lMo1330y != null) {
            return m25660a(typeFactory, typeFactory.mo25793e(enumC0992lMo1330y), interfaceC0350H0.mo1970t0(type) || AbstractC4153t0.m18705c(interfaceC0350H0, type));
        }
        EnumC0992l enumC0992lMo1323e0 = interfaceC0350H0.mo1323e0(interfaceC0837pMo1972u0);
        if (enumC0992lMo1323e0 != null) {
            return typeFactory.mo25790b('[' + EnumC9062e.m38823b(enumC0992lMo1323e0).m38825d());
        }
        if (interfaceC0350H0.mo1322a0(interfaceC0837pMo1972u0)) {
            C7920d c7920dMo1328v0 = interfaceC0350H0.mo1328v0(interfaceC0837pMo1972u0);
            C7918b c7918bM4689n = c7920dMo1328v0 != null ? C1249c.f4098a.m4689n(c7920dMo1328v0) : null;
            if (c7918bM4689n != null) {
                if (!mode.m25653a() && ((listM4685i = C1249c.f4098a.m4685i()) == null || !listM4685i.isEmpty())) {
                    Iterator it = listM4685i.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.m34617b(((C1249c.a) it.next()).m4695d(), c7918bM4689n)) {
                            return null;
                        }
                    }
                }
                String strM38818h = C9061d.m38818h(c7918bM4689n);
                Intrinsics.checkNotNullExpressionValue(strM38818h, "internalNameByClassId(...)");
                return typeFactory.mo25791c(strM38818h);
            }
        }
        return null;
    }
}
