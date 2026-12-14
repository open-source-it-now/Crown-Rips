package p069F8;

import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Field;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import kotlin.Lazy;
import kotlin.jvm.internal.AbstractC8022d;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8068h;
import kotlin.reflect.InterfaceC8071k;
import p045D8.C0463b;
import p057E8.AbstractC0549a;
import p081G8.AbstractC0821o;
import p081G8.InterfaceC0814h;
import p141L8.InterfaceC1383Y;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1386a0;
import p141L8.InterfaceC1388b0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1409m;
import p153M8.InterfaceC1548h;
import p177O8.C1848L;
import p177O8.C1849M;
import p249U8.AbstractC2555o;
import p423i9.AbstractC6878a;
import p436j9.AbstractC7798d;
import p436j9.C7802h;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p462l8.EnumC8205j;
import p498o9.AbstractC8497h;

/* JADX INFO: renamed from: F8.K0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0660K0 extends AbstractC0639A implements InterfaceC8071k {

    /* JADX INFO: renamed from: s */
    public static final b f2200s = new b(null);

    /* JADX INFO: renamed from: t */
    private static final Object f2201t = new Object();

    /* JADX INFO: renamed from: i */
    private final AbstractC0700d0 f2202i;

    /* JADX INFO: renamed from: n */
    private final String f2203n;

    /* JADX INFO: renamed from: o */
    private final String f2204o;

    /* JADX INFO: renamed from: p */
    private final Object f2205p;

    /* JADX INFO: renamed from: q */
    private final Lazy f2206q;

    /* JADX INFO: renamed from: r */
    private final AbstractC0692a1.a f2207r;

    /* JADX INFO: renamed from: F8.K0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class a extends AbstractC0639A implements InterfaceC8067g, InterfaceC8071k.a {
        @Override // p069F8.AbstractC0639A
        /* JADX INFO: renamed from: S */
        public AbstractC0700d0 mo2627S() {
            return mo2639b().mo2627S();
        }

        @Override // p069F8.AbstractC0639A
        /* JADX INFO: renamed from: T */
        public InterfaceC0814h mo2628T() {
            return null;
        }

        @Override // p069F8.AbstractC0639A
        /* JADX INFO: renamed from: X */
        public boolean mo2631X() {
            return mo2639b().mo2631X();
        }

        /* JADX INFO: renamed from: Z */
        public abstract InterfaceC1383Y mo2664Z();

        /* JADX INFO: renamed from: a0 */
        public abstract AbstractC0660K0 mo2639b();

        @Override // kotlin.reflect.InterfaceC8067g
        public boolean isExternal() {
            return mo2664Z().isExternal();
        }

        @Override // kotlin.reflect.InterfaceC8067g
        public boolean isInfix() {
            return mo2664Z().isInfix();
        }

        @Override // kotlin.reflect.InterfaceC8067g
        public boolean isInline() {
            return mo2664Z().isInline();
        }

        @Override // kotlin.reflect.InterfaceC8067g
        public boolean isOperator() {
            return mo2664Z().isOperator();
        }

        @Override // kotlin.reflect.InterfaceC8063c
        public boolean isSuspend() {
            return mo2664Z().isSuspend();
        }
    }

    /* JADX INFO: renamed from: F8.K0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {
        public /* synthetic */ b(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private b() {
        }
    }

    /* JADX INFO: renamed from: F8.K0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class c extends a implements InterfaceC8071k.b {

        /* JADX INFO: renamed from: o */
        static final /* synthetic */ InterfaceC8071k[] f2208o = {C8010F.m34605h(new C8042x(c.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertyGetterDescriptor;", 0))};

        /* JADX INFO: renamed from: i */
        private final AbstractC0692a1.a f2209i = AbstractC0692a1.m2783c(new C0662L0(this));

        /* JADX INFO: renamed from: n */
        private final Lazy f2210n = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0664M0(this));

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d0 */
        public static final InterfaceC0814h m2667d0(c cVar) {
            return AbstractC0670P0.m2676b(cVar, true);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e0 */
        public static final InterfaceC1386a0 m2668e0(c cVar) {
            InterfaceC1386a0 getter = cVar.mo2639b().mo2664Z().getGetter();
            if (getter != null) {
                return getter;
            }
            C1848L c1848lM36699d = AbstractC8497h.m36699d(cVar.mo2639b().mo2664Z(), InterfaceC1548h.f5150g.m5836b());
            Intrinsics.checkNotNullExpressionValue(c1848lM36699d, "createDefaultGetter(...)");
            return c1848lM36699d;
        }

        @Override // p069F8.AbstractC0639A
        /* JADX INFO: renamed from: R */
        public InterfaceC0814h mo2626R() {
            return (InterfaceC0814h) this.f2210n.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof c) && Intrinsics.m34617b(mo2639b(), ((c) obj).mo2639b());
        }

        @Override // p069F8.AbstractC0660K0.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
        public InterfaceC1386a0 mo2664Z() {
            Object objM2786b = this.f2209i.m2786b(this, f2208o[0]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (InterfaceC1386a0) objM2786b;
        }

        @Override // kotlin.reflect.InterfaceC8063c
        public String getName() {
            return "<get-" + mo2639b().getName() + '>';
        }

        public int hashCode() {
            return mo2639b().hashCode();
        }

        public String toString() {
            return "getter of " + mo2639b();
        }
    }

    /* JADX INFO: renamed from: F8.K0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class d extends a implements InterfaceC8068h.a {

        /* JADX INFO: renamed from: o */
        static final /* synthetic */ InterfaceC8071k[] f2211o = {C8010F.m34605h(new C8042x(d.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/PropertySetterDescriptor;", 0))};

        /* JADX INFO: renamed from: i */
        private final AbstractC0692a1.a f2212i = AbstractC0692a1.m2783c(new C0666N0(this));

        /* JADX INFO: renamed from: n */
        private final Lazy f2213n = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0668O0(this));

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: d0 */
        public static final InterfaceC0814h m2672d0(d dVar) {
            return AbstractC0670P0.m2676b(dVar, false);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e0 */
        public static final InterfaceC1388b0 m2673e0(d dVar) {
            InterfaceC1388b0 interfaceC1388b0Mo2277g = dVar.mo2639b().mo2664Z().mo2277g();
            if (interfaceC1388b0Mo2277g != null) {
                return interfaceC1388b0Mo2277g;
            }
            InterfaceC1384Z interfaceC1384ZMo2664Z = dVar.mo2639b().mo2664Z();
            InterfaceC1548h.a aVar = InterfaceC1548h.f5150g;
            C1849M c1849mM36700e = AbstractC8497h.m36700e(interfaceC1384ZMo2664Z, aVar.m5836b(), aVar.m5836b());
            Intrinsics.checkNotNullExpressionValue(c1849mM36700e, "createDefaultSetter(...)");
            return c1849mM36700e;
        }

        @Override // p069F8.AbstractC0639A
        /* JADX INFO: renamed from: R */
        public InterfaceC0814h mo2626R() {
            return (InterfaceC0814h) this.f2213n.getValue();
        }

        public boolean equals(Object obj) {
            return (obj instanceof d) && Intrinsics.m34617b(mo2639b(), ((d) obj).mo2639b());
        }

        @Override // p069F8.AbstractC0660K0.a
        /* JADX INFO: renamed from: f0, reason: merged with bridge method [inline-methods] */
        public InterfaceC1388b0 mo2664Z() {
            Object objM2786b = this.f2212i.m2786b(this, f2211o[0]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (InterfaceC1388b0) objM2786b;
        }

        @Override // kotlin.reflect.InterfaceC8063c
        public String getName() {
            return "<set-" + mo2639b().getName() + '>';
        }

        public int hashCode() {
            return mo2639b().hashCode();
        }

        public String toString() {
            return "setter of " + mo2639b();
        }
    }

    private AbstractC0660K0(AbstractC0700d0 abstractC0700d0, String str, String str2, InterfaceC1384Z interfaceC1384Z, Object obj) {
        this.f2202i = abstractC0700d0;
        this.f2203n = str;
        this.f2204o = str2;
        this.f2205p = obj;
        this.f2206q = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0656I0(this));
        AbstractC0692a1.a aVarM2782b = AbstractC0692a1.m2782b(interfaceC1384Z, new C0658J0(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2782b, "lazySoft(...)");
        this.f2207r = aVarM2782b;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public static final InterfaceC1384Z m2654Z(AbstractC0660K0 abstractC0660K0) {
        return abstractC0660K0.mo2627S().m2817D(abstractC0660K0.getName(), abstractC0660K0.f2204o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final Field m2655a0(AbstractC0660K0 abstractC0660K0) {
        Class<?> enclosingClass;
        AbstractC0731p abstractC0731pM2850f = C0707f1.f2310a.m2850f(abstractC0660K0.mo2664Z());
        if (!(abstractC0731pM2850f instanceof AbstractC0731p.c)) {
            if (abstractC0731pM2850f instanceof AbstractC0731p.a) {
                return ((AbstractC0731p.a) abstractC0731pM2850f).m2948b();
            }
            if ((abstractC0731pM2850f instanceof AbstractC0731p.b) || (abstractC0731pM2850f instanceof AbstractC0731p.d)) {
                return null;
            }
            throw new C8206k();
        }
        AbstractC0731p.c cVar = (AbstractC0731p.c) abstractC0731pM2850f;
        InterfaceC1384Z interfaceC1384ZM2952b = cVar.m2952b();
        AbstractC7798d.a aVarM33918d = C7802h.m33918d(C7802h.f30168a, cVar.m2954e(), cVar.m2953d(), cVar.m2956g(), false, 8, null);
        if (aVarM33918d == null) {
            return null;
        }
        if (AbstractC2555o.m9961e(interfaceC1384ZM2952b) || C7802h.m33919f(cVar.m2954e())) {
            enclosingClass = abstractC0660K0.mo2627S().mo2717b().getEnclosingClass();
        } else {
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1384ZM2952b.mo230b();
            enclosingClass = interfaceC1409mMo230b instanceof InterfaceC1393e ? AbstractC0719j1.m2906q((InterfaceC1393e) interfaceC1409mMo230b) : abstractC0660K0.mo2627S().mo2717b();
        }
        if (enclosingClass == null) {
            return null;
        }
        try {
            return enclosingClass.getDeclaredField(aVarM33918d.m33912e());
        } catch (NoSuchFieldException unused) {
            return null;
        }
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: R */
    public InterfaceC0814h mo2626R() {
        return mo2636h0().mo2626R();
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: S */
    public AbstractC0700d0 mo2627S() {
        return this.f2202i;
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: T */
    public InterfaceC0814h mo2628T() {
        return mo2636h0().mo2628T();
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: X */
    public boolean mo2631X() {
        return this.f2205p != AbstractC8022d.NO_RECEIVER;
    }

    /* JADX INFO: renamed from: d0 */
    protected final Member m2658d0() {
        if (!mo2664Z().mo2272M()) {
            return null;
        }
        AbstractC0731p abstractC0731pM2850f = C0707f1.f2310a.m2850f(mo2664Z());
        if (abstractC0731pM2850f instanceof AbstractC0731p.c) {
            AbstractC0731p.c cVar = (AbstractC0731p.c) abstractC0731pM2850f;
            if (cVar.m2955f().m30045F()) {
                AbstractC6878a.c cVarM30040A = cVar.m2955f().m30040A();
                if (!cVarM30040A.m30012A() || !cVarM30040A.m30017z()) {
                    return null;
                }
                return mo2627S().m2816C(cVar.m2953d().getString(cVarM30040A.m30016y()), cVar.m2953d().getString(cVarM30040A.m30015x()));
            }
        }
        return m2662i0();
    }

    /* JADX INFO: renamed from: e0 */
    public final Object m2659e0() {
        return AbstractC0821o.m3260h(this.f2205p, mo2664Z());
    }

    public boolean equals(Object obj) {
        AbstractC0660K0 abstractC0660K0M2893d = AbstractC0719j1.m2893d(obj);
        return abstractC0660K0M2893d != null && Intrinsics.m34617b(mo2627S(), abstractC0660K0M2893d.mo2627S()) && Intrinsics.m34617b(getName(), abstractC0660K0M2893d.getName()) && Intrinsics.m34617b(this.f2204o, abstractC0660K0M2893d.f2204o) && Intrinsics.m34617b(this.f2205p, abstractC0660K0M2893d.f2205p);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: f0 */
    protected final Object m2660f0(Member member, Object obj, Object obj2) throws C0463b {
        try {
            Object obj3 = f2201t;
            if ((obj == obj3 || obj2 == obj3) && mo2664Z().mo2279h0() == null) {
                throw new RuntimeException('\'' + this + "' is not an extension property and thus getExtensionDelegate() is not going to work, use getDelegate() instead");
            }
            Object objM2659e0 = mo2631X() ? m2659e0() : obj;
            if (objM2659e0 == obj3) {
                objM2659e0 = null;
            }
            if (!mo2631X()) {
                obj = obj2;
            }
            if (obj == obj3) {
                obj = null;
            }
            AccessibleObject accessibleObject = member instanceof AccessibleObject ? (AccessibleObject) member : null;
            if (accessibleObject != null) {
                accessibleObject.setAccessible(AbstractC0549a.m2218a(this));
            }
            if (member == 0) {
                return null;
            }
            if (member instanceof Field) {
                return ((Field) member).get(objM2659e0);
            }
            if (!(member instanceof Method)) {
                throw new AssertionError("delegate field/method " + member + " neither field nor method");
            }
            int length = ((Method) member).getParameterTypes().length;
            if (length == 0) {
                return ((Method) member).invoke(null, null);
            }
            if (length == 1) {
                Method method = (Method) member;
                if (objM2659e0 == null) {
                    Class<?> cls = ((Method) member).getParameterTypes()[0];
                    Intrinsics.checkNotNullExpressionValue(cls, "get(...)");
                    objM2659e0 = AbstractC0719j1.m2896g(cls);
                }
                return method.invoke(null, objM2659e0);
            }
            if (length != 2) {
                throw new AssertionError("delegate method " + member + " should take 0, 1, or 2 parameters");
            }
            Method method2 = (Method) member;
            if (obj == null) {
                Class<?> cls2 = ((Method) member).getParameterTypes()[1];
                Intrinsics.checkNotNullExpressionValue(cls2, "get(...)");
                obj = AbstractC0719j1.m2896g(cls2);
            }
            return method2.invoke(null, objM2659e0, obj);
        } catch (IllegalAccessException e10) {
            throw new C0463b(e10);
        }
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: g0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1384Z mo2664Z() {
        Object objInvoke = this.f2207r.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (InterfaceC1384Z) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public String getName() {
        return this.f2203n;
    }

    /* JADX INFO: renamed from: h0 */
    public abstract c mo2636h0();

    public int hashCode() {
        return (((mo2627S().hashCode() * 31) + getName().hashCode()) * 31) + this.f2204o.hashCode();
    }

    /* JADX INFO: renamed from: i0 */
    public final Field m2662i0() {
        return (Field) this.f2206q.getValue();
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public boolean isConst() {
        return mo2664Z().isConst();
    }

    @Override // kotlin.reflect.InterfaceC8071k
    public boolean isLateinit() {
        return mo2664Z().mo2284o0();
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isSuspend() {
        return false;
    }

    /* JADX INFO: renamed from: j0 */
    public final String m2663j0() {
        return this.f2204o;
    }

    public String toString() {
        return C0704e1.f2304a.m2843k(mo2664Z());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AbstractC0660K0(AbstractC0700d0 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public AbstractC0660K0(AbstractC0700d0 container, InterfaceC1384Z descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strM34183b = descriptor.getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        this(container, strM34183b, C0707f1.f2310a.m2850f(descriptor).mo2947a(), descriptor, AbstractC8022d.NO_RECEIVER);
    }
}
