package p069F8;

import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p010A9.C0056N;
import p010A9.InterfaceC0063b;
import p010A9.InterfaceC0081t;
import p081G8.AbstractC0821o;
import p105I8.C0995o;
import p105I8.EnumC0992l;
import p129K8.C1247a;
import p129K8.C1249c;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1400h0;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p213R8.AbstractC2182f;
import p213R8.C2193q;
import p213R8.C2196t;
import p213R8.C2199w;
import p213R8.C2202z;
import p249U8.AbstractC2538T;
import p249U8.C2527H;
import p273W8.C2768b;
import p273W8.C2771e;
import p273W8.C2772f;
import p322a9.InterfaceC3239a;
import p336b9.InterfaceC4024l;
import p359d9.AbstractC6049C;
import p386f9.C6510e;
import p386f9.C6515j;
import p386f9.C6520o;
import p410h9.AbstractC6771f;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p436j9.C7802h;
import p449k9.C7918b;
import p449k9.C7919c;
import p474m9.AbstractC8296i;
import p474m9.InterfaceC8303p;
import p498o9.AbstractC8497h;
import p498o9.AbstractC8498i;
import p498o9.AbstractC8500k;
import p550s9.AbstractC9005e;
import p561t9.EnumC9062e;

/* JADX INFO: renamed from: F8.f1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0707f1 {

    /* JADX INFO: renamed from: a */
    public static final C0707f1 f2310a = new C0707f1();

    /* JADX INFO: renamed from: b */
    private static final C7918b f2311b = C7918b.f30495d.m34146c(new C7919c("java.lang.Void"));

    private C0707f1() {
    }

    /* JADX INFO: renamed from: a */
    private final EnumC0992l m2845a(Class cls) {
        if (cls.isPrimitive()) {
            return EnumC9062e.m38824c(cls.getSimpleName()).m38827f();
        }
        return null;
    }

    /* JADX INFO: renamed from: b */
    private final boolean m2846b(InterfaceC1434z interfaceC1434z) {
        if (AbstractC8497h.m36711p(interfaceC1434z) || AbstractC8497h.m36712q(interfaceC1434z)) {
            return true;
        }
        return Intrinsics.m34617b(interfaceC1434z.getName(), C1247a.f4094e.m4672a()) && interfaceC1434z.mo2278h().isEmpty();
    }

    /* JADX INFO: renamed from: d */
    private final AbstractC0727n.e m2847d(InterfaceC1434z interfaceC1434z) {
        return new AbstractC0727n.e(new AbstractC7798d.b(m2848e(interfaceC1434z), AbstractC6049C.m25627c(interfaceC1434z, false, false, 1, null)));
    }

    /* JADX INFO: renamed from: e */
    private final String m2848e(InterfaceC1387b interfaceC1387b) {
        String strM9859e = AbstractC2538T.m9859e(interfaceC1387b);
        if (strM9859e != null) {
            return strM9859e;
        }
        if (interfaceC1387b instanceof InterfaceC1386a0) {
            String strM34183b = AbstractC9005e.m38605w(interfaceC1387b).getName().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
            return C2527H.m9819b(strM34183b);
        }
        if (interfaceC1387b instanceof InterfaceC1388b0) {
            String strM34183b2 = AbstractC9005e.m38605w(interfaceC1387b).getName().m34183b();
            Intrinsics.checkNotNullExpressionValue(strM34183b2, "asString(...)");
            return C2527H.m9822e(strM34183b2);
        }
        String strM34183b3 = interfaceC1387b.getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b3, "asString(...)");
        return strM34183b3;
    }

    /* JADX INFO: renamed from: c */
    public final C7918b m2849c(Class klass) {
        C7918b c7918bM4688m;
        Intrinsics.checkNotNullParameter(klass, "klass");
        if (klass.isArray()) {
            Class<?> componentType = klass.getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            EnumC0992l enumC0992lM2845a = m2845a(componentType);
            return enumC0992lM2845a != null ? new C7918b(C0995o.f3102A, enumC0992lM2845a.m3808f()) : C7918b.f30495d.m34146c(C0995o.a.f3202i.m34169m());
        }
        if (Intrinsics.m34617b(klass, Void.TYPE)) {
            return f2311b;
        }
        EnumC0992l enumC0992lM2845a2 = m2845a(klass);
        if (enumC0992lM2845a2 != null) {
            return new C7918b(C0995o.f3102A, enumC0992lM2845a2.m3810j());
        }
        C7918b c7918bM8276e = AbstractC2182f.m8276e(klass);
        return (c7918bM8276e.m34142i() || (c7918bM4688m = C1249c.f4098a.m4688m(c7918bM8276e.m34135a())) == null) ? c7918bM8276e : c7918bM4688m;
    }

    /* JADX INFO: renamed from: f */
    public final AbstractC0731p m2850f(InterfaceC1384Z possiblyOverriddenProperty) {
        Intrinsics.checkNotNullParameter(possiblyOverriddenProperty, "possiblyOverriddenProperty");
        InterfaceC1384Z interfaceC1384ZMo2263a = ((InterfaceC1384Z) AbstractC8498i.m36725L(possiblyOverriddenProperty)).mo2263a();
        Intrinsics.checkNotNullExpressionValue(interfaceC1384ZMo2263a, "getOriginal(...)");
        if (interfaceC1384ZMo2263a instanceof C0056N) {
            C0056N c0056n = (C0056N) interfaceC1384ZMo2263a;
            C6520o c6520oM166d1 = c0056n.mo161D();
            AbstractC8296i.f propertySignature = AbstractC6878a.f27193d;
            Intrinsics.checkNotNullExpressionValue(propertySignature, "propertySignature");
            AbstractC6878a.d dVar = (AbstractC6878a.d) AbstractC6771f.m29646a(c6520oM166d1, propertySignature);
            if (dVar != null) {
                return new AbstractC0731p.c(interfaceC1384ZMo2263a, c6520oM166d1, dVar, c0056n.mo164W(), c0056n.mo163Q());
            }
        } else if (interfaceC1384ZMo2263a instanceof C2772f) {
            C2772f c2772f = (C2772f) interfaceC1384ZMo2263a;
            InterfaceC1400h0 interfaceC1400h0Mo239j = c2772f.mo239j();
            InterfaceC3239a interfaceC3239a = interfaceC1400h0Mo239j instanceof InterfaceC3239a ? (InterfaceC3239a) interfaceC1400h0Mo239j : null;
            InterfaceC4024l interfaceC4024lMo8100b = interfaceC3239a != null ? interfaceC3239a.mo8100b() : null;
            if (interfaceC4024lMo8100b instanceof C2199w) {
                return new AbstractC0731p.a(((C2199w) interfaceC4024lMo8100b).mo8241R());
            }
            if (interfaceC4024lMo8100b instanceof C2202z) {
                Method methodMo8241R = ((C2202z) interfaceC4024lMo8100b).mo8241R();
                InterfaceC1388b0 interfaceC1388b0Mo2277g = c2772f.mo2277g();
                InterfaceC1400h0 interfaceC1400h0Mo239j2 = interfaceC1388b0Mo2277g != null ? interfaceC1388b0Mo2277g.mo239j() : null;
                InterfaceC3239a interfaceC3239a2 = interfaceC1400h0Mo239j2 instanceof InterfaceC3239a ? (InterfaceC3239a) interfaceC1400h0Mo239j2 : null;
                InterfaceC4024l interfaceC4024lMo8100b2 = interfaceC3239a2 != null ? interfaceC3239a2.mo8100b() : null;
                C2202z c2202z = interfaceC4024lMo8100b2 instanceof C2202z ? (C2202z) interfaceC4024lMo8100b2 : null;
                return new AbstractC0731p.b(methodMo8241R, c2202z != null ? c2202z.mo8241R() : null);
            }
            throw new C0687Y0("Incorrect resolution sequence for Java field " + interfaceC1384ZMo2263a + " (source = " + interfaceC4024lMo8100b + ')');
        }
        InterfaceC1386a0 getter = interfaceC1384ZMo2263a.getGetter();
        Intrinsics.m34619d(getter);
        AbstractC0727n.e eVarM2847d = m2847d(getter);
        InterfaceC1388b0 interfaceC1388b0Mo2277g2 = interfaceC1384ZMo2263a.mo2277g();
        return new AbstractC0731p.d(eVarM2847d, interfaceC1388b0Mo2277g2 != null ? m2847d(interfaceC1388b0Mo2277g2) : null);
    }

    /* JADX INFO: renamed from: g */
    public final AbstractC0727n m2851g(InterfaceC1434z possiblySubstitutedFunction) {
        Method methodMo8241R;
        AbstractC7798d.b bVarM33928b;
        AbstractC7798d.b bVarM33930e;
        Intrinsics.checkNotNullParameter(possiblySubstitutedFunction, "possiblySubstitutedFunction");
        InterfaceC1434z interfaceC1434zMo2263a = ((InterfaceC1434z) AbstractC8498i.m36725L(possiblySubstitutedFunction)).mo2263a();
        Intrinsics.checkNotNullExpressionValue(interfaceC1434zMo2263a, "getOriginal(...)");
        if (!(interfaceC1434zMo2263a instanceof InterfaceC0063b)) {
            if (interfaceC1434zMo2263a instanceof C2771e) {
                InterfaceC1400h0 interfaceC1400h0Mo239j = ((C2771e) interfaceC1434zMo2263a).mo239j();
                InterfaceC3239a interfaceC3239a = interfaceC1400h0Mo239j instanceof InterfaceC3239a ? (InterfaceC3239a) interfaceC1400h0Mo239j : null;
                InterfaceC4024l interfaceC4024lMo8100b = interfaceC3239a != null ? interfaceC3239a.mo8100b() : null;
                C2202z c2202z = interfaceC4024lMo8100b instanceof C2202z ? (C2202z) interfaceC4024lMo8100b : null;
                if (c2202z != null && (methodMo8241R = c2202z.mo8241R()) != null) {
                    return new AbstractC0727n.c(methodMo8241R);
                }
                throw new C0687Y0("Incorrect resolution sequence for Java method " + interfaceC1434zMo2263a);
            }
            if (!(interfaceC1434zMo2263a instanceof C2768b)) {
                if (m2846b(interfaceC1434zMo2263a)) {
                    return m2847d(interfaceC1434zMo2263a);
                }
                throw new C0687Y0("Unknown origin of " + interfaceC1434zMo2263a + " (" + interfaceC1434zMo2263a.getClass() + ')');
            }
            InterfaceC1400h0 interfaceC1400h0Mo239j2 = ((C2768b) interfaceC1434zMo2263a).mo239j();
            InterfaceC3239a interfaceC3239a2 = interfaceC1400h0Mo239j2 instanceof InterfaceC3239a ? (InterfaceC3239a) interfaceC1400h0Mo239j2 : null;
            InterfaceC4024l interfaceC4024lMo8100b2 = interfaceC3239a2 != null ? interfaceC3239a2.mo8100b() : null;
            if (interfaceC4024lMo8100b2 instanceof C2196t) {
                return new AbstractC0727n.b(((C2196t) interfaceC4024lMo8100b2).mo8241R());
            }
            if (interfaceC4024lMo8100b2 instanceof C2193q) {
                C2193q c2193q = (C2193q) interfaceC4024lMo8100b2;
                if (c2193q.mo8325s()) {
                    return new AbstractC0727n.a(c2193q.mo8245x());
                }
            }
            throw new C0687Y0("Incorrect resolution sequence for Java constructor " + interfaceC1434zMo2263a + " (" + interfaceC4024lMo8100b2 + ')');
        }
        InterfaceC0081t interfaceC0081t = (InterfaceC0081t) interfaceC1434zMo2263a;
        InterfaceC8303p interfaceC8303pMo161D = interfaceC0081t.mo161D();
        if ((interfaceC8303pMo161D instanceof C6515j) && (bVarM33930e = C7802h.f30168a.m33930e((C6515j) interfaceC8303pMo161D, interfaceC0081t.mo164W(), interfaceC0081t.mo163Q())) != null) {
            return new AbstractC0727n.e(bVarM33930e);
        }
        if (!(interfaceC8303pMo161D instanceof C6510e) || (bVarM33928b = C7802h.f30168a.m33928b((C6510e) interfaceC8303pMo161D, interfaceC0081t.mo164W(), interfaceC0081t.mo163Q())) == null) {
            return m2847d(interfaceC1434zMo2263a);
        }
        InterfaceC1409m interfaceC1409mMo230b = possiblySubstitutedFunction.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
        if (AbstractC8500k.m36754b(interfaceC1409mMo230b)) {
            return new AbstractC0727n.e(bVarM33928b);
        }
        InterfaceC1409m interfaceC1409mMo230b2 = possiblySubstitutedFunction.mo230b();
        Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b2, "getContainingDeclaration(...)");
        if (!AbstractC8500k.m36756d(interfaceC1409mMo230b2)) {
            return new AbstractC0727n.d(bVarM33928b);
        }
        InterfaceC1407l interfaceC1407l = (InterfaceC1407l) possiblySubstitutedFunction;
        if (interfaceC1407l.mo5224A()) {
            if (!Intrinsics.m34617b(bVarM33928b.m33916e(), "constructor-impl") || !StringsKt.m35021v(bVarM33928b.m33915d(), ")V", false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM33928b).toString());
            }
        } else {
            if (!Intrinsics.m34617b(bVarM33928b.m33916e(), "constructor-impl")) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM33928b).toString());
            }
            InterfaceC1393e interfaceC1393eMo5225B = interfaceC1407l.mo5225B();
            Intrinsics.checkNotNullExpressionValue(interfaceC1393eMo5225B, "getConstructedClass(...)");
            String strM3273u = AbstractC0821o.m3273u(interfaceC1393eMo5225B);
            if (StringsKt.m35021v(bVarM33928b.m33915d(), ")V", false, 2, null)) {
                bVarM33928b = AbstractC7798d.b.m33913c(bVarM33928b, null, StringsKt.m34843A0(bVarM33928b.m33915d(), "V") + strM3273u, 1, null);
            } else if (!StringsKt.m35021v(bVarM33928b.m33915d(), strM3273u, false, 2, null)) {
                throw new IllegalArgumentException(("Invalid signature: " + bVarM33928b).toString());
            }
        }
        return new AbstractC0727n.e(bVarM33928b);
    }
}
