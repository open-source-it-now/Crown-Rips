package p069F8;

import java.lang.reflect.Constructor;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.AbstractC8022d;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC8027i;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8067g;
import kotlin.reflect.InterfaceC8070j;
import kotlin.reflect.InterfaceC8071k;
import p034C9.AbstractC0367S;
import p081G8.AbstractC0815i;
import p081G8.AbstractC0816j;
import p081G8.AbstractC0821o;
import p081G8.C0807a;
import p081G8.C0820n;
import p081G8.InterfaceC0814h;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1393e;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1424t0;
import p141L8.InterfaceC1434z;
import p462l8.AbstractC8202g;
import p462l8.C8206k;
import p462l8.EnumC8205j;
import p498o9.AbstractC8500k;
import p550s9.AbstractC9005e;
import p561t9.AbstractC9059b;

/* JADX INFO: renamed from: F8.i0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0715i0 extends AbstractC0639A implements InterfaceC8027i, InterfaceC8067g, InterfaceC0723l {

    /* JADX INFO: renamed from: s */
    static final /* synthetic */ InterfaceC8071k[] f2323s = {C8010F.m34605h(new C8042x(C0715i0.class, "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/FunctionDescriptor;", 0))};

    /* JADX INFO: renamed from: i */
    private final AbstractC0700d0 f2324i;

    /* JADX INFO: renamed from: n */
    private final String f2325n;

    /* JADX INFO: renamed from: o */
    private final Object f2326o;

    /* JADX INFO: renamed from: p */
    private final AbstractC0692a1.a f2327p;

    /* JADX INFO: renamed from: q */
    private final Lazy f2328q;

    /* JADX INFO: renamed from: r */
    private final Lazy f2329r;

    /* synthetic */ C0715i0(AbstractC0700d0 abstractC0700d0, String str, String str2, InterfaceC1434z interfaceC1434z, Object obj, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC0700d0, str, str2, interfaceC1434z, (i10 & 16) != 0 ? AbstractC8022d.NO_RECEIVER : obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final InterfaceC0814h m2873c0(C0715i0 c0715i0) {
        Object objM2936d;
        InterfaceC0814h interfaceC0814hM2876f0;
        AbstractC0727n abstractC0727nM2851g = C0707f1.f2310a.m2851g(c0715i0.mo2664Z());
        if (abstractC0727nM2851g instanceof AbstractC0727n.d) {
            if (c0715i0.m2630W()) {
                Class clsMo2717b = c0715i0.mo2627S().mo2717b();
                List parameters = c0715i0.getParameters();
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((InterfaceC8070j) it.next()).getName();
                    Intrinsics.m34619d(name);
                    arrayList.add(name);
                }
                return new C0807a(clsMo2717b, arrayList, C0807a.a.POSITIONAL_CALL, C0807a.b.KOTLIN, null, 16, null);
            }
            objM2936d = c0715i0.mo2627S().m2820x(((AbstractC0727n.d) abstractC0727nM2851g).m2938b());
        } else if (abstractC0727nM2851g instanceof AbstractC0727n.e) {
            InterfaceC1434z interfaceC1434zMo2664Z = c0715i0.mo2664Z();
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1434zMo2664Z.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (AbstractC8500k.m36756d(interfaceC1409mMo230b) && (interfaceC1434zMo2664Z instanceof InterfaceC1407l) && ((InterfaceC1407l) interfaceC1434zMo2664Z).mo5224A()) {
                InterfaceC1434z interfaceC1434zMo2664Z2 = c0715i0.mo2664Z();
                AbstractC0700d0 abstractC0700d0Mo2627S = c0715i0.mo2627S();
                String strM2939b = ((AbstractC0727n.e) abstractC0727nM2851g).m2939b();
                List listMo2278h = c0715i0.mo2664Z().mo2278h();
                Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                return new C0820n.b(interfaceC1434zMo2664Z2, abstractC0700d0Mo2627S, strM2939b, listMo2278h);
            }
            AbstractC0727n.e eVar = (AbstractC0727n.e) abstractC0727nM2851g;
            objM2936d = c0715i0.mo2627S().m2816C(eVar.m2940c(), eVar.m2939b());
        } else if (abstractC0727nM2851g instanceof AbstractC0727n.c) {
            objM2936d = ((AbstractC0727n.c) abstractC0727nM2851g).m2937b();
            Intrinsics.m34620e(objM2936d, "null cannot be cast to non-null type java.lang.reflect.Member");
        } else {
            if (!(abstractC0727nM2851g instanceof AbstractC0727n.b)) {
                if (!(abstractC0727nM2851g instanceof AbstractC0727n.a)) {
                    throw new C8206k();
                }
                List listM2933d = ((AbstractC0727n.a) abstractC0727nM2851g).m2933d();
                Class clsMo2717b2 = c0715i0.mo2627S().mo2717b();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM2933d, 10));
                Iterator it2 = listM2933d.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new C0807a(clsMo2717b2, arrayList2, C0807a.a.POSITIONAL_CALL, C0807a.b.JAVA, listM2933d);
            }
            objM2936d = ((AbstractC0727n.b) abstractC0727nM2851g).m2936d();
            Intrinsics.m34620e(objM2936d, "null cannot be cast to non-null type java.lang.reflect.Member");
        }
        if (objM2936d instanceof Constructor) {
            interfaceC0814hM2876f0 = c0715i0.m2874d0((Constructor) objM2936d, c0715i0.mo2664Z(), false);
        } else {
            if (!(objM2936d instanceof Method)) {
                throw new C0687Y0("Could not compute caller for function: " + c0715i0.mo2664Z() + " (member = " + objM2936d + ')');
            }
            Method method = (Method) objM2936d;
            if (Modifier.isStatic(method.getModifiers())) {
                interfaceC0814hM2876f0 = c0715i0.mo2664Z().getAnnotations().mo189c(AbstractC0719j1.m2899j()) != null ? c0715i0.m2876f0(method) : c0715i0.m2877g0(method, false);
            } else {
                interfaceC0814hM2876f0 = c0715i0.m2875e0(method);
            }
        }
        return AbstractC0821o.m3262j(interfaceC0814hM2876f0, c0715i0.mo2664Z(), false, 2, null);
    }

    /* JADX INFO: renamed from: d0 */
    private final AbstractC0815i m2874d0(Constructor constructor, InterfaceC1434z interfaceC1434z, boolean z10) {
        if (z10 || !AbstractC9059b.m38811f(interfaceC1434z)) {
            return mo2631X() ? new AbstractC0815i.c(constructor, m2880j0()) : new AbstractC0815i.e(constructor);
        }
        return mo2631X() ? new AbstractC0815i.a(constructor, m2880j0()) : new AbstractC0815i.b(constructor);
    }

    /* JADX INFO: renamed from: e0 */
    private final AbstractC0815i.h m2875e0(Method method) {
        return mo2631X() ? new AbstractC0815i.h.a(method, m2880j0()) : new AbstractC0815i.h.e(method);
    }

    /* JADX INFO: renamed from: f0 */
    private final AbstractC0815i.h m2876f0(Method method) {
        return mo2631X() ? new AbstractC0815i.h.b(method) : new AbstractC0815i.h.f(method);
    }

    /* JADX INFO: renamed from: g0 */
    private final InterfaceC0814h m2877g0(Method method, boolean z10) {
        if (mo2631X()) {
            return new AbstractC0815i.h.c(method, z10, m2882m0(method) ? this.f2326o : m2880j0());
        }
        return new AbstractC0815i.h.g(method);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:47:0x0176  */
    /* JADX INFO: renamed from: h0 */
    public static final InterfaceC0814h m2878h0(C0715i0 c0715i0) {
        GenericDeclaration genericDeclarationM2821y;
        InterfaceC0814h interfaceC0814hM2877g0;
        C0707f1 c0707f1 = C0707f1.f2310a;
        AbstractC0727n abstractC0727nM2851g = c0707f1.m2851g(c0715i0.mo2664Z());
        if (abstractC0727nM2851g instanceof AbstractC0727n.e) {
            InterfaceC1434z interfaceC1434zMo2664Z = c0715i0.mo2664Z();
            InterfaceC1409m interfaceC1409mMo230b = interfaceC1434zMo2664Z.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (AbstractC8500k.m36756d(interfaceC1409mMo230b) && (interfaceC1434zMo2664Z instanceof InterfaceC1407l) && ((InterfaceC1407l) interfaceC1434zMo2664Z).mo5224A()) {
                throw new C0687Y0(c0715i0.mo2664Z().mo230b() + " cannot have default arguments");
            }
            InterfaceC1434z interfaceC1434zM2881l0 = c0715i0.m2881l0(c0715i0.mo2664Z());
            if (interfaceC1434zM2881l0 != null) {
                AbstractC0727n abstractC0727nM2851g2 = c0707f1.m2851g(interfaceC1434zM2881l0);
                Intrinsics.m34620e(abstractC0727nM2851g2, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.JvmFunctionSignature.KotlinFunction");
                AbstractC0727n.e eVar = (AbstractC0727n.e) abstractC0727nM2851g2;
                genericDeclarationM2821y = c0715i0.mo2627S().m2822z(eVar.m2940c(), eVar.m2939b(), true);
            } else {
                AbstractC0700d0 abstractC0700d0Mo2627S = c0715i0.mo2627S();
                AbstractC0727n.e eVar2 = (AbstractC0727n.e) abstractC0727nM2851g;
                String strM2940c = eVar2.m2940c();
                String strM2939b = eVar2.m2939b();
                Member memberMo3207b = c0715i0.mo2626R().mo3207b();
                Intrinsics.m34619d(memberMo3207b);
                genericDeclarationM2821y = abstractC0700d0Mo2627S.m2822z(strM2940c, strM2939b, !Modifier.isStatic(memberMo3207b.getModifiers()));
            }
        } else if (abstractC0727nM2851g instanceof AbstractC0727n.d) {
            if (c0715i0.m2630W()) {
                Class clsMo2717b = c0715i0.mo2627S().mo2717b();
                List parameters = c0715i0.getParameters();
                ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
                Iterator it = parameters.iterator();
                while (it.hasNext()) {
                    String name = ((InterfaceC8070j) it.next()).getName();
                    Intrinsics.m34619d(name);
                    arrayList.add(name);
                }
                return new C0807a(clsMo2717b, arrayList, C0807a.a.CALL_BY_NAME, C0807a.b.KOTLIN, null, 16, null);
            }
            genericDeclarationM2821y = c0715i0.mo2627S().m2821y(((AbstractC0727n.d) abstractC0727nM2851g).m2938b());
        } else {
            if (abstractC0727nM2851g instanceof AbstractC0727n.a) {
                List listM2933d = ((AbstractC0727n.a) abstractC0727nM2851g).m2933d();
                Class clsMo2717b2 = c0715i0.mo2627S().mo2717b();
                ArrayList arrayList2 = new ArrayList(CollectionsKt.m34538x(listM2933d, 10));
                Iterator it2 = listM2933d.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(((Method) it2.next()).getName());
                }
                return new C0807a(clsMo2717b2, arrayList2, C0807a.a.CALL_BY_NAME, C0807a.b.JAVA, listM2933d);
            }
            genericDeclarationM2821y = null;
        }
        if (genericDeclarationM2821y instanceof Constructor) {
            interfaceC0814hM2877g0 = c0715i0.m2874d0((Constructor) genericDeclarationM2821y, c0715i0.mo2664Z(), true);
        } else if (!(genericDeclarationM2821y instanceof Method)) {
            interfaceC0814hM2877g0 = null;
        } else if (c0715i0.mo2664Z().getAnnotations().mo189c(AbstractC0719j1.m2899j()) != null) {
            InterfaceC1409m interfaceC1409mMo230b2 = c0715i0.mo2664Z().mo230b();
            Intrinsics.m34620e(interfaceC1409mMo230b2, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
            if (((InterfaceC1393e) interfaceC1409mMo230b2).mo245z()) {
                interfaceC0814hM2877g0 = c0715i0.m2877g0((Method) genericDeclarationM2821y, c0715i0.mo2626R().mo3208c());
            } else {
                interfaceC0814hM2877g0 = c0715i0.m2876f0((Method) genericDeclarationM2821y);
            }
        } else {
            interfaceC0814hM2877g0 = c0715i0.m2877g0((Method) genericDeclarationM2821y, c0715i0.mo2626R().mo3208c());
        }
        if (interfaceC0814hM2877g0 != null) {
            return AbstractC0821o.m3261i(interfaceC0814hM2877g0, c0715i0.mo2664Z(), true);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i0 */
    public static final InterfaceC1434z m2879i0(C0715i0 c0715i0, String str) {
        return c0715i0.mo2627S().m2815A(str, c0715i0.f2325n);
    }

    /* JADX INFO: renamed from: j0 */
    private final Object m2880j0() {
        return AbstractC0821o.m3260h(this.f2326o, mo2664Z());
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0039  */
    /* JADX WARN: Code duplicated, block: B:17:0x004e  */
    /* JADX WARN: Code duplicated, block: B:20:0x005d  */
    /* JADX WARN: Code duplicated, block: B:28:0x007e  */
    /* JADX WARN: Code duplicated, block: B:34:0x0090  */
    /* JADX WARN: Code duplicated, block: B:37:0x008b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:40:0x008c A[EDGE_INSN: B:40:0x008c->B:32:0x008c BREAK  A[LOOP:0: B:18:0x0057->B:41:0x0057, LOOP_LABEL: LOOP:0: B:18:0x0057->B:41:0x0057], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:44:? A[LOOP:1: B:26:0x0078->B:44:?, LOOP_END, SYNTHETIC] */
    /* JADX INFO: renamed from: l0 */
    private final InterfaceC1434z m2881l0(InterfaceC1434z interfaceC1434z) {
        InterfaceC1409m interfaceC1409mMo230b;
        Member memberMo3207b;
        Iterator it;
        Object next;
        List listMo2278h;
        Iterator it2;
        List listMo2278h2 = interfaceC1434z.mo2278h();
        Intrinsics.checkNotNullExpressionValue(listMo2278h2, "getValueParameters(...)");
        if (listMo2278h2 == null || !listMo2278h2.isEmpty()) {
            Iterator it3 = listMo2278h2.iterator();
            while (it3.hasNext()) {
                if (((InterfaceC1424t0) it3.next()).mo5280q0()) {
                }
            }
            interfaceC1409mMo230b = interfaceC1434z.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (AbstractC8500k.m36759g(interfaceC1409mMo230b)) {
                memberMo3207b = mo2626R().mo3207b();
                Intrinsics.m34619d(memberMo3207b);
                if (Modifier.isStatic(memberMo3207b.getModifiers())) {
                    it = AbstractC9005e.m38608z(interfaceC1434z, false).iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listMo2278h = ((InterfaceC1387b) next).mo2278h();
                        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                        if (listMo2278h != null || !listMo2278h.isEmpty()) {
                            it2 = listMo2278h.iterator();
                            while (it2.hasNext()) {
                                if (((InterfaceC1424t0) it2.next()).mo5280q0()) {
                                    break loop0;
                                }
                            }
                        }
                    }
                    if (next instanceof InterfaceC1434z) {
                        return (InterfaceC1434z) next;
                    }
                }
            }
        } else {
            interfaceC1409mMo230b = interfaceC1434z.mo230b();
            Intrinsics.checkNotNullExpressionValue(interfaceC1409mMo230b, "getContainingDeclaration(...)");
            if (AbstractC8500k.m36759g(interfaceC1409mMo230b)) {
                memberMo3207b = mo2626R().mo3207b();
                Intrinsics.m34619d(memberMo3207b);
                if (Modifier.isStatic(memberMo3207b.getModifiers())) {
                    it = AbstractC9005e.m38608z(interfaceC1434z, false).iterator();
                    loop0: while (true) {
                        if (it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        listMo2278h = ((InterfaceC1387b) next).mo2278h();
                        Intrinsics.checkNotNullExpressionValue(listMo2278h, "getValueParameters(...)");
                        if (listMo2278h != null) {
                        }
                        it2 = listMo2278h.iterator();
                        while (it2.hasNext()) {
                            if (((InterfaceC1424t0) it2.next()).mo5280q0()) {
                                break loop0;
                                break loop0;
                            }
                        }
                    }
                    if (next instanceof InterfaceC1434z) {
                        return (InterfaceC1434z) next;
                    }
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: m0 */
    private final boolean m2882m0(Method method) {
        AbstractC0367S type;
        InterfaceC1390c0 interfaceC1390c0Mo2274b0 = mo2664Z().mo2274b0();
        if (interfaceC1390c0Mo2274b0 == null || (type = interfaceC1390c0Mo2274b0.getType()) == null || !AbstractC8500k.m36755c(type)) {
            return false;
        }
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        Class cls = (Class) AbstractC7967j.m34446H(parameterTypes);
        return cls != null && cls.isInterface();
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: R */
    public InterfaceC0814h mo2626R() {
        return (InterfaceC0814h) this.f2328q.getValue();
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: S */
    public AbstractC0700d0 mo2627S() {
        return this.f2324i;
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: T */
    public InterfaceC0814h mo2628T() {
        return (InterfaceC0814h) this.f2329r.getValue();
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: X */
    public boolean mo2631X() {
        return this.f2326o != AbstractC8022d.NO_RECEIVER;
    }

    public boolean equals(Object obj) {
        C0715i0 c0715i0M2892c = AbstractC0719j1.m2892c(obj);
        return c0715i0M2892c != null && Intrinsics.m34617b(mo2627S(), c0715i0M2892c.mo2627S()) && Intrinsics.m34617b(getName(), c0715i0M2892c.getName()) && Intrinsics.m34617b(this.f2325n, c0715i0M2892c.f2325n) && Intrinsics.m34617b(this.f2326o, c0715i0M2892c.f2326o);
    }

    @Override // kotlin.jvm.internal.InterfaceC8027i
    public int getArity() {
        return AbstractC0816j.m3240a(mo2626R());
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public String getName() {
        String strM34183b = mo2664Z().getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        return strM34183b;
    }

    public int hashCode() {
        return (((mo2627S().hashCode() * 31) + getName().hashCode()) * 31) + this.f2325n.hashCode();
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return InterfaceC0723l.a.m2919a(this);
    }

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

    @Override // p610x8.InterfaceC9350n
    /* JADX INFO: renamed from: k */
    public Object mo741k(Object obj, Object obj2, Object obj3) {
        return InterfaceC0723l.a.m2922d(this, obj, obj2, obj3);
    }

    @Override // p069F8.AbstractC0639A
    /* JADX INFO: renamed from: k0, reason: merged with bridge method [inline-methods] */
    public InterfaceC1434z mo2664Z() {
        Object objM2786b = this.f2327p.m2786b(this, f2323s[0]);
        Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
        return (InterfaceC1434z) objM2786b;
    }

    @Override // p610x8.InterfaceC9351o
    /* JADX INFO: renamed from: n */
    public Object mo2884n(Object obj, Object obj2, Object obj3, Object obj4) {
        return InterfaceC0723l.a.m2923e(this, obj, obj2, obj3, obj4);
    }

    public String toString() {
        return C0704e1.f2304a.m2840f(mo2664Z());
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return InterfaceC0723l.a.m2920b(this, obj);
    }

    private C0715i0(AbstractC0700d0 abstractC0700d0, String str, String str2, InterfaceC1434z interfaceC1434z, Object obj) {
        this.f2324i = abstractC0700d0;
        this.f2325n = str2;
        this.f2326o = obj;
        this.f2327p = AbstractC0692a1.m2782b(interfaceC1434z, new C0706f0(this, str));
        EnumC8205j enumC8205j = EnumC8205j.PUBLICATION;
        this.f2328q = AbstractC8202g.m35229b(enumC8205j, new C0709g0(this));
        this.f2329r = AbstractC8202g.m35229b(enumC8205j, new C0712h0(this));
    }

    @Override // kotlin.jvm.functions.Function2
    public Object invoke(Object obj, Object obj2) {
        return InterfaceC0723l.a.m2921c(this, obj, obj2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C0715i0(AbstractC0700d0 container, String name, String signature, Object obj) {
        this(container, name, signature, null, obj);
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C0715i0(AbstractC0700d0 container, InterfaceC1434z descriptor) {
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        String strM34183b = descriptor.getName().m34183b();
        Intrinsics.checkNotNullExpressionValue(strM34183b, "asString(...)");
        this(container, strM34183b, C0707f1.f2310a.m2851g(descriptor).mo2930a(), descriptor, null, 16, null);
    }
}
