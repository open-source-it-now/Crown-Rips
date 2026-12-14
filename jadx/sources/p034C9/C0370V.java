package p034C9;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import p046D9.AbstractC0473g;
import p058E9.C0564l;
import p058E9.EnumC0560h;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1399h;
import p141L8.InterfaceC1408l0;
import p141L8.InterfaceC1410m0;
import p177O8.AbstractC1837A;
import p525q9.C8824q;
import p550s9.AbstractC9005e;
import p586v9.InterfaceC9262k;

/* JADX INFO: renamed from: C9.V */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0370V {

    /* JADX INFO: renamed from: a */
    public static final C0370V f1362a = new C0370V();

    /* JADX INFO: renamed from: b */
    private static final Function1 f1363b = a.f1364a;

    /* JADX INFO: renamed from: C9.V$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Function1 {

        /* JADX INFO: renamed from: a */
        public static final a f1364a = new a();

        a() {
        }

        @Override // kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void invoke(AbstractC0473g abstractC0473g) {
            Intrinsics.checkNotNullParameter(abstractC0473g, "<unused var>");
            return null;
        }
    }

    /* JADX INFO: renamed from: C9.V$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final AbstractC0382d0 f1365a;

        /* JADX INFO: renamed from: b */
        private final InterfaceC0418v0 f1366b;

        public b(AbstractC0382d0 abstractC0382d0, InterfaceC0418v0 interfaceC0418v0) {
            this.f1365a = abstractC0382d0;
            this.f1366b = interfaceC0418v0;
        }

        /* JADX INFO: renamed from: a */
        public final AbstractC0382d0 m1418a() {
            return this.f1365a;
        }

        /* JADX INFO: renamed from: b */
        public final InterfaceC0418v0 m1419b() {
            return this.f1366b;
        }
    }

    private C0370V() {
    }

    /* JADX INFO: renamed from: c */
    public static final AbstractC0382d0 m1404c(InterfaceC1408l0 interfaceC1408l0, List arguments) {
        Intrinsics.checkNotNullParameter(interfaceC1408l0, "<this>");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return new C0400m0(InterfaceC0404o0.a.f1419a, false).m1504h(C0402n0.f1412e.m1511a(null, interfaceC1408l0, arguments), C0410r0.f1427b.m1560k());
    }

    /* JADX INFO: renamed from: d */
    private final InterfaceC9262k m1405d(InterfaceC0418v0 interfaceC0418v0, List list, AbstractC0473g abstractC0473g) {
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0.mo267q();
        if (interfaceC1399hMo267q instanceof InterfaceC1410m0) {
            return ((InterfaceC1410m0) interfaceC1399hMo267q).mo180s().mo1249p();
        }
        if (interfaceC1399hMo267q instanceof InterfaceC1393e) {
            if (abstractC0473g == null) {
                abstractC0473g = AbstractC9005e.m38600r(AbstractC9005e.m38601s(interfaceC1399hMo267q));
            }
            return list.isEmpty() ? AbstractC1837A.m7092b((InterfaceC1393e) interfaceC1399hMo267q, abstractC0473g) : AbstractC1837A.m7091a((InterfaceC1393e) interfaceC1399hMo267q, AbstractC0420w0.f1456c.m1600b(interfaceC0418v0, list), abstractC0473g);
        }
        if (interfaceC1399hMo267q instanceof InterfaceC1408l0) {
            return C0564l.m2300a(EnumC0560h.SCOPE_FOR_ABBREVIATION_TYPE, true, ((InterfaceC1408l0) interfaceC1399hMo267q).getName().toString());
        }
        if (interfaceC0418v0 instanceof C0366Q) {
            return ((C0366Q) interfaceC0418v0).m1393f();
        }
        throw new IllegalStateException("Unsupported classifier: " + interfaceC1399hMo267q + " for constructor: " + interfaceC0418v0);
    }

    /* JADX INFO: renamed from: e */
    public static final AbstractC0360M0 m1406e(AbstractC0382d0 lowerBound, AbstractC0382d0 upperBound) {
        Intrinsics.checkNotNullParameter(lowerBound, "lowerBound");
        Intrinsics.checkNotNullParameter(upperBound, "upperBound");
        return Intrinsics.m34617b(lowerBound, upperBound) ? lowerBound : new C0353J(lowerBound, upperBound);
    }

    /* JADX INFO: renamed from: f */
    public static final AbstractC0382d0 m1407f(C0410r0 attributes, C8824q constructor, boolean z10) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        return m1414m(attributes, constructor, CollectionsKt.m34527m(), z10, C0564l.m2300a(EnumC0560h.INTEGER_LITERAL_TYPE_SCOPE, true, "unknown integer literal type"));
    }

    /* JADX INFO: renamed from: g */
    private final b m1408g(InterfaceC0418v0 interfaceC0418v0, AbstractC0473g abstractC0473g, List list) {
        InterfaceC1399h interfaceC1399hMo1872f;
        InterfaceC1399h interfaceC1399hMo267q = interfaceC0418v0.mo267q();
        if (interfaceC1399hMo267q == null || (interfaceC1399hMo1872f = abstractC0473g.mo1872f(interfaceC1399hMo267q)) == null) {
            return null;
        }
        if (interfaceC1399hMo1872f instanceof InterfaceC1408l0) {
            return new b(m1404c((InterfaceC1408l0) interfaceC1399hMo1872f, list), null);
        }
        InterfaceC0418v0 interfaceC0418v0Mo1392a = interfaceC1399hMo1872f.mo240k().mo1392a(abstractC0473g);
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo1392a, "refine(...)");
        return new b(null, interfaceC0418v0Mo1392a);
    }

    /* JADX INFO: renamed from: h */
    public static final AbstractC0382d0 m1409h(C0410r0 attributes, InterfaceC1393e descriptor, List arguments) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        InterfaceC0418v0 interfaceC0418v0Mo240k = descriptor.mo240k();
        Intrinsics.checkNotNullExpressionValue(interfaceC0418v0Mo240k, "getTypeConstructor(...)");
        return m1412k(attributes, interfaceC0418v0Mo240k, arguments, false, null, 16, null);
    }

    /* JADX INFO: renamed from: i */
    public static final AbstractC0382d0 m1410i(C0410r0 attributes, InterfaceC0418v0 constructor, List arguments, boolean z10) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return m1412k(attributes, constructor, arguments, z10, null, 16, null);
    }

    /* JADX INFO: renamed from: j */
    public static final AbstractC0382d0 m1411j(C0410r0 attributes, InterfaceC0418v0 constructor, List arguments, boolean z10, AbstractC0473g abstractC0473g) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        if (!attributes.isEmpty() || !arguments.isEmpty() || z10 || constructor.mo267q() == null) {
            return m1415n(attributes, constructor, arguments, z10, f1362a.m1405d(constructor, arguments, abstractC0473g), new C0368T(constructor, arguments, attributes, z10));
        }
        InterfaceC1399h interfaceC1399hMo267q = constructor.mo267q();
        Intrinsics.m34619d(interfaceC1399hMo267q);
        AbstractC0382d0 abstractC0382d0Mo180s = interfaceC1399hMo267q.mo180s();
        Intrinsics.checkNotNullExpressionValue(abstractC0382d0Mo180s, "getDefaultType(...)");
        return abstractC0382d0Mo180s;
    }

    /* JADX INFO: renamed from: k */
    public static /* synthetic */ AbstractC0382d0 m1412k(C0410r0 c0410r0, InterfaceC0418v0 interfaceC0418v0, List list, boolean z10, AbstractC0473g abstractC0473g, int i10, Object obj) {
        if ((i10 & 16) != 0) {
            abstractC0473g = null;
        }
        return m1411j(c0410r0, interfaceC0418v0, list, z10, abstractC0473g);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final AbstractC0382d0 m1413l(InterfaceC0418v0 interfaceC0418v0, List list, C0410r0 c0410r0, boolean z10, AbstractC0473g refiner) {
        Intrinsics.checkNotNullParameter(refiner, "refiner");
        b bVarM1408g = f1362a.m1408g(interfaceC0418v0, refiner, list);
        if (bVarM1408g == null) {
            return null;
        }
        AbstractC0382d0 abstractC0382d0M1418a = bVarM1408g.m1418a();
        if (abstractC0382d0M1418a != null) {
            return abstractC0382d0M1418a;
        }
        InterfaceC0418v0 interfaceC0418v0M1419b = bVarM1408g.m1419b();
        Intrinsics.m34619d(interfaceC0418v0M1419b);
        return m1411j(c0410r0, interfaceC0418v0M1419b, list, z10, refiner);
    }

    /* JADX INFO: renamed from: m */
    public static final AbstractC0382d0 m1414m(C0410r0 attributes, InterfaceC0418v0 constructor, List arguments, boolean z10, InterfaceC9262k memberScope) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        C0384e0 c0384e0 = new C0384e0(constructor, arguments, z10, memberScope, new C0369U(constructor, arguments, attributes, z10, memberScope));
        return attributes.isEmpty() ? c0384e0 : new C0386f0(c0384e0, attributes);
    }

    /* JADX INFO: renamed from: n */
    public static final AbstractC0382d0 m1415n(C0410r0 attributes, InterfaceC0418v0 constructor, List arguments, boolean z10, InterfaceC9262k memberScope, Function1 refinedTypeFactory) {
        Intrinsics.checkNotNullParameter(attributes, "attributes");
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        Intrinsics.checkNotNullParameter(memberScope, "memberScope");
        Intrinsics.checkNotNullParameter(refinedTypeFactory, "refinedTypeFactory");
        C0384e0 c0384e0 = new C0384e0(constructor, arguments, z10, memberScope, refinedTypeFactory);
        return attributes.isEmpty() ? c0384e0 : new C0386f0(c0384e0, attributes);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final AbstractC0382d0 m1416o(InterfaceC0418v0 interfaceC0418v0, List list, C0410r0 c0410r0, boolean z10, InterfaceC9262k interfaceC9262k, AbstractC0473g kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        b bVarM1408g = f1362a.m1408g(interfaceC0418v0, kotlinTypeRefiner, list);
        if (bVarM1408g == null) {
            return null;
        }
        AbstractC0382d0 abstractC0382d0M1418a = bVarM1408g.m1418a();
        if (abstractC0382d0M1418a != null) {
            return abstractC0382d0M1418a;
        }
        InterfaceC0418v0 interfaceC0418v0M1419b = bVarM1408g.m1419b();
        Intrinsics.m34619d(interfaceC0418v0M1419b);
        return m1414m(c0410r0, interfaceC0418v0M1419b, list, z10, interfaceC9262k);
    }
}
