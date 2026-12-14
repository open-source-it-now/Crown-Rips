package p069F8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.AbstractC7944L;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.C8042x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InterfaceC8023e;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8071k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import p081G8.AbstractC0821o;
import p141L8.AbstractC1423t;
import p141L8.AbstractC1425u;
import p141L8.InterfaceC1384Z;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1401i;
import p141L8.InterfaceC1407l;
import p141L8.InterfaceC1409m;
import p141L8.InterfaceC1434z;
import p201Q8.AbstractC2084e;
import p201Q8.C2090k;
import p213R8.AbstractC2182f;
import p449k9.C7922f;
import p486n9.AbstractC8369n;
import p498o9.AbstractC8500k;
import p524q8.AbstractC8800a;
import p586v9.InterfaceC9262k;
import p586v9.InterfaceC9265n;

/* JADX INFO: renamed from: F8.d0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0700d0 implements InterfaceC8023e {

    /* JADX INFO: renamed from: a */
    public static final a f2289a = new a(null);

    /* JADX INFO: renamed from: b */
    private static final Class f2290b = DefaultConstructorMarker.class;

    /* JADX INFO: renamed from: c */
    private static final Regex f2291c = new Regex("<v#(\\d+)>");

    /* JADX INFO: renamed from: F8.d0$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final Regex m2823a() {
            return AbstractC0700d0.f2291c;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: F8.d0$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public abstract class b {

        /* JADX INFO: renamed from: c */
        static final /* synthetic */ InterfaceC8071k[] f2292c = {C8010F.m34605h(new C8042x(b.class, "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", 0))};

        /* JADX INFO: renamed from: a */
        private final AbstractC0692a1.a f2293a;

        public b() {
            this.f2293a = AbstractC0692a1.m2783c(new C0703e0(AbstractC0700d0.this));
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final C2090k m2825c(AbstractC0700d0 abstractC0700d0) {
            return AbstractC0689Z0.m2779a(abstractC0700d0.mo2717b());
        }

        /* JADX INFO: renamed from: b */
        public final C2090k m2826b() {
            Object objM2786b = this.f2293a.m2786b(this, f2292c[0]);
            Intrinsics.checkNotNullExpressionValue(objM2786b, "getValue(...)");
            return (C2090k) objM2786b;
        }
    }

    /* JADX INFO: renamed from: F8.d0$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c {

        /* JADX INFO: renamed from: a */
        private final List f2295a;

        /* JADX INFO: renamed from: b */
        private final Class f2296b;

        public c(List parameters, Class cls) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f2295a = parameters;
            this.f2296b = cls;
        }

        /* JADX INFO: renamed from: a */
        public final List m2827a() {
            return this.f2295a;
        }

        /* JADX INFO: renamed from: b */
        public final Class m2828b() {
            return this.f2296b;
        }
    }

    /* JADX INFO: renamed from: F8.d0$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    protected enum d {
        DECLARED,
        INHERITED;


        /* JADX INFO: renamed from: d */
        private static final /* synthetic */ EnumEntries f2300d = AbstractC8800a.m37687a(m2829a());

        /* JADX INFO: renamed from: b */
        public final boolean m2830b(InterfaceC1387b member) {
            Intrinsics.checkNotNullParameter(member, "member");
            return member.mo2280i().m5201a() == (this == DECLARED);
        }
    }

    /* JADX INFO: renamed from: F8.d0$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends C0717j {
        e(AbstractC0700d0 abstractC0700d0) {
            super(abstractC0700d0);
        }

        @Override // p177O8.AbstractC1875o, p141L8.InterfaceC1413o
        /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
        public AbstractC0639A mo2831d(InterfaceC1407l descriptor, Unit data) {
            Intrinsics.checkNotNullParameter(descriptor, "descriptor");
            Intrinsics.checkNotNullParameter(data, "data");
            throw new IllegalStateException("No constructors should appear here: " + descriptor);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final CharSequence m2800B(InterfaceC1434z descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return AbstractC8369n.f31653k.mo35969M(descriptor) + " | " + C0707f1.f2310a.m2851g(descriptor).mo2930a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: E */
    public static final int m2801E(AbstractC1425u abstractC1425u, AbstractC1425u abstractC1425u2) {
        Integer numM5257d = AbstractC1423t.m5257d(abstractC1425u, abstractC1425u2);
        if (numM5257d != null) {
            return numM5257d.intValue();
        }
        return 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: F */
    public static final int m2802F(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: G */
    public static final CharSequence m2803G(InterfaceC1384Z descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return AbstractC8369n.f31653k.mo35969M(descriptor) + " | " + C0707f1.f2310a.m2850f(descriptor).mo2947a();
    }

    /* JADX INFO: renamed from: N */
    private final Method m2804N(Class cls, String str, Class[] clsArr, Class cls2, boolean z10) {
        AbstractC0700d0 abstractC0700d0;
        String str2;
        Class[] clsArr2;
        Class cls3;
        boolean z11;
        if (z10) {
            clsArr[0] = cls;
        }
        Method methodM2808R = m2808R(cls, str, clsArr, cls2);
        if (methodM2808R != null) {
            return methodM2808R;
        }
        Class superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodM2804N = m2804N(superclass, str, clsArr, cls2, z10);
            abstractC0700d0 = this;
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
            if (methodM2804N != null) {
                return methodM2804N;
            }
        } else {
            abstractC0700d0 = this;
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z11 = z10;
        }
        Iterator itM34660a = AbstractC8021c.m34660a(cls.getInterfaces());
        while (itM34660a.hasNext()) {
            Class cls4 = (Class) itM34660a.next();
            Intrinsics.m34619d(cls4);
            Method methodM2804N2 = abstractC0700d0.m2804N(cls4, str2, clsArr2, cls3, z11);
            if (methodM2804N2 != null) {
                return methodM2804N2;
            }
            if (z11) {
                Class clsM8078a = AbstractC2084e.m8078a(AbstractC2182f.m8281j(cls4), cls4.getName() + "$DefaultImpls");
                if (clsM8078a != null) {
                    clsArr2[0] = cls4;
                    Method methodM2808R2 = abstractC0700d0.m2808R(clsM8078a, str2, clsArr2, cls3);
                    if (methodM2808R2 != null) {
                        return methodM2808R2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: O */
    private final c m2805O(String str, boolean z10) {
        String str2;
        int iC0;
        ArrayList arrayList = new ArrayList();
        int i10 = 1;
        while (true) {
            if (str.charAt(i10) == ')') {
                String str3 = str;
                return new c(arrayList, z10 ? m2806P(str3, i10 + 1, str3.length()) : null);
            }
            int i11 = i10;
            while (str.charAt(i11) == '[') {
                i11++;
            }
            char cCharAt = str.charAt(i11);
            if (StringsKt.m34862P("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i12 = i11 + 1;
                str2 = str;
                iC0 = i12;
            } else {
                if (cCharAt != 'L') {
                    throw new C0687Y0("Unknown type prefix in the method signature: " + str);
                }
                str2 = str;
                iC0 = StringsKt.m34888c0(str2, ';', i10, false, 4, null) + 1;
            }
            arrayList.add(m2806P(str2, i10, iC0));
            i10 = iC0;
            str = str2;
        }
    }

    /* JADX INFO: renamed from: P */
    private final Class m2806P(String str, int i10, int i11) throws ClassNotFoundException {
        char cCharAt = str.charAt(i10);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderM8281j = AbstractC2182f.m8281j(mo2717b());
            String strSubstring = str.substring(i10 + 1, i11 - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM8281j.loadClass(StringsKt.m35008D(strSubstring, '/', '.', false, 4, null));
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return AbstractC0719j1.m2895f(m2806P(str, i10 + 1, i11));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new C0687Y0("Unknown type prefix in the method signature: " + str);
        }
    }

    /* JADX INFO: renamed from: Q */
    private final Constructor m2807Q(Class cls, List list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: R */
    private final Method m2808R(Class cls, String str, Class[] clsArr, Class cls2) {
        try {
            Method declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
            if (Intrinsics.m34617b(declaredMethod.getReturnType(), cls2)) {
                return declaredMethod;
            }
            Method[] declaredMethods = cls.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            for (Method method : declaredMethods) {
                if (Intrinsics.m34617b(method.getName(), str) && Intrinsics.m34617b(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                    return method;
                }
            }
        } catch (NoSuchMethodException unused) {
        }
        return null;
    }

    /* JADX INFO: renamed from: w */
    private final void m2814w(List list, List list2, boolean z10) {
        if (Intrinsics.m34617b(CollectionsKt.m34301w0(list2), f2290b)) {
            list2 = list2.subList(0, list2.size() - 1);
        }
        list.addAll(list2);
        int size = (list2.size() + 31) / 32;
        for (int i10 = 0; i10 < size; i10++) {
            Class TYPE = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            list.add(TYPE);
        }
        Class<Object> cls = z10 ? f2290b : Object.class;
        Intrinsics.m34619d(cls);
        list.add(cls);
    }

    /* JADX WARN: Code duplicated, block: B:18:0x00ac  */
    /* JADX INFO: renamed from: A */
    public final InterfaceC1434z m2815A(String name, String signature) {
        Collection collectionMo2712I;
        ArrayList arrayList;
        String strMo2930a;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        if (Intrinsics.m34617b(name, "<init>")) {
            collectionMo2712I = CollectionsKt.m34262T0(mo2711H());
            arrayList = new ArrayList();
            for (Object obj : collectionMo2712I) {
                InterfaceC1407l interfaceC1407l = (InterfaceC1407l) obj;
                if (interfaceC1407l.mo5224A()) {
                    InterfaceC1401i interfaceC1401iMo230b = interfaceC1407l.mo230b();
                    Intrinsics.checkNotNullExpressionValue(interfaceC1401iMo230b, "getContainingDeclaration(...)");
                    if (AbstractC8500k.m36756d(interfaceC1401iMo230b)) {
                        String strMo2930a2 = C0707f1.f2310a.m2851g(interfaceC1407l).mo2930a();
                        if (!StringsKt.m35015K(strMo2930a2, "constructor-impl", false, 2, null) || !StringsKt.m35021v(strMo2930a2, ")V", false, 2, null)) {
                            throw new IllegalArgumentException(("Invalid signature of " + interfaceC1407l + ": " + strMo2930a2).toString());
                        }
                        StringBuilder sb2 = new StringBuilder();
                        sb2.append(StringsKt.m34843A0(strMo2930a2, "V"));
                        InterfaceC1401i interfaceC1401iMo230b2 = interfaceC1407l.mo230b();
                        Intrinsics.checkNotNullExpressionValue(interfaceC1401iMo230b2, "getContainingDeclaration(...)");
                        sb2.append(AbstractC0821o.m3273u(interfaceC1401iMo230b2));
                        strMo2930a = sb2.toString();
                    } else {
                        strMo2930a = C0707f1.f2310a.m2851g(interfaceC1407l).mo2930a();
                    }
                } else {
                    strMo2930a = C0707f1.f2310a.m2851g(interfaceC1407l).mo2930a();
                }
                if (Intrinsics.m34617b(strMo2930a, signature)) {
                    arrayList.add(obj);
                }
            }
        } else {
            C7922f c7922fM34180f = C7922f.m34180f(name);
            Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
            collectionMo2712I = mo2712I(c7922fM34180f);
            arrayList = new ArrayList();
            for (Object obj2 : collectionMo2712I) {
                if (Intrinsics.m34617b(C0707f1.f2310a.m2851g((InterfaceC1434z) obj2).mo2930a(), signature)) {
                    arrayList.add(obj2);
                }
            }
        }
        Collection collection = collectionMo2712I;
        if (arrayList.size() == 1) {
            return (InterfaceC1434z) CollectionsKt.m34248F0(arrayList);
        }
        String strS0 = CollectionsKt.m34297s0(collection, "\n", null, null, 0, null, C0697c0.f2286a, 30, null);
        StringBuilder sb3 = new StringBuilder();
        sb3.append("Function '");
        sb3.append(name);
        sb3.append("' (JVM signature: ");
        sb3.append(signature);
        sb3.append(") not resolved in ");
        sb3.append(this);
        sb3.append(':');
        sb3.append(strS0.length() == 0 ? " no members found" : '\n' + strS0);
        throw new C0687Y0(sb3.toString());
    }

    /* JADX INFO: renamed from: C */
    public final Method m2816C(String name, String desc) {
        Method methodM2804N;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.m34617b(name, "<init>")) {
            return null;
        }
        c cVarM2805O = m2805O(desc, true);
        Class[] clsArr = (Class[]) cVarM2805O.m2827a().toArray(new Class[0]);
        Class clsM2828b = cVarM2805O.m2828b();
        Intrinsics.m34619d(clsM2828b);
        Method methodM2804N2 = m2804N(mo2819L(), name, clsArr, clsM2828b, false);
        if (methodM2804N2 != null) {
            return methodM2804N2;
        }
        if (!mo2819L().isInterface() || (methodM2804N = m2804N(Object.class, name, clsArr, clsM2828b, false)) == null) {
            return null;
        }
        return methodM2804N;
    }

    /* JADX INFO: renamed from: D */
    public final InterfaceC1384Z m2817D(String name, String signature) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        MatchResult matchResultM34833c = f2291c.m34833c(signature);
        if (matchResultM34833c != null) {
            String str = (String) matchResultM34833c.mo34825a().m34830a().mo34826b().get(1);
            InterfaceC1384Z interfaceC1384ZMo2713J = mo2713J(Integer.parseInt(str));
            if (interfaceC1384ZMo2713J != null) {
                return interfaceC1384ZMo2713J;
            }
            throw new C0687Y0("Local property #" + str + " not found in " + mo2717b());
        }
        C7922f c7922fM34180f = C7922f.m34180f(name);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f, "identifier(...)");
        Collection collectionMo2714M = mo2714M(c7922fM34180f);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo2714M) {
            if (Intrinsics.m34617b(C0707f1.f2310a.m2850f((InterfaceC1384Z) obj).mo2947a(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new C0687Y0("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (InterfaceC1384Z) CollectionsKt.m34248F0(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            AbstractC1425u visibility = ((InterfaceC1384Z) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = AbstractC7944L.m34332h(linkedHashMap, new C0691a0(C0688Z.f2278a)).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = (List) CollectionsKt.m34298t0(collectionValues);
        if (list.size() == 1) {
            Intrinsics.m34619d(list);
            return (InterfaceC1384Z) CollectionsKt.m34288j0(list);
        }
        C7922f c7922fM34180f2 = C7922f.m34180f(name);
        Intrinsics.checkNotNullExpressionValue(c7922fM34180f2, "identifier(...)");
        String strS0 = CollectionsKt.m34297s0(mo2714M(c7922fM34180f2), "\n", null, null, 0, null, C0694b0.f2284a, 30, null);
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Property '");
        sb2.append(name);
        sb2.append("' (JVM signature: ");
        sb2.append(signature);
        sb2.append(") not resolved in ");
        sb2.append(this);
        sb2.append(':');
        sb2.append(strS0.length() == 0 ? " no members found" : '\n' + strS0);
        throw new C0687Y0(sb2.toString());
    }

    /* JADX INFO: renamed from: H */
    public abstract Collection mo2711H();

    /* JADX INFO: renamed from: I */
    public abstract Collection mo2712I(C7922f c7922f);

    /* JADX INFO: renamed from: J */
    public abstract InterfaceC1384Z mo2713J(int i10);

    /* JADX WARN: Code duplicated, block: B:12:0x004c  */
    /* JADX INFO: renamed from: K */
    protected final Collection m2818K(InterfaceC9262k scope, d belonginess) {
        AbstractC0639A abstractC0639A;
        Intrinsics.checkNotNullParameter(scope, "scope");
        Intrinsics.checkNotNullParameter(belonginess, "belonginess");
        e eVar = new e(this);
        Collection<InterfaceC1409m> collectionM39737a = InterfaceC9265n.a.m39737a(scope, null, null, 3, null);
        ArrayList arrayList = new ArrayList();
        for (InterfaceC1409m interfaceC1409m : collectionM39737a) {
            if (interfaceC1409m instanceof InterfaceC1387b) {
                InterfaceC1387b interfaceC1387b = (InterfaceC1387b) interfaceC1409m;
                if (Intrinsics.m34617b(interfaceC1387b.getVisibility(), AbstractC1423t.f4626h) || !belonginess.m2830b(interfaceC1387b)) {
                    abstractC0639A = null;
                } else {
                    abstractC0639A = (AbstractC0639A) interfaceC1409m.mo2268r0(eVar, Unit.f30640a);
                }
            } else {
                abstractC0639A = null;
            }
            if (abstractC0639A != null) {
                arrayList.add(abstractC0639A);
            }
        }
        return CollectionsKt.m34262T0(arrayList);
    }

    /* JADX INFO: renamed from: L */
    protected Class mo2819L() {
        Class clsM8282k = AbstractC2182f.m8282k(mo2717b());
        return clsM8282k == null ? mo2717b() : clsM8282k;
    }

    /* JADX INFO: renamed from: M */
    public abstract Collection mo2714M(C7922f c7922f);

    /* JADX INFO: renamed from: x */
    public final Constructor m2820x(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return m2807Q(mo2717b(), m2805O(desc, false).m2827a());
    }

    /* JADX INFO: renamed from: y */
    public final Constructor m2821y(String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Class clsMo2717b = mo2717b();
        ArrayList arrayList = new ArrayList();
        m2814w(arrayList, m2805O(desc, false).m2827a(), true);
        Unit unit = Unit.f30640a;
        return m2807Q(clsMo2717b, arrayList);
    }

    /* JADX INFO: renamed from: z */
    public final Method m2822z(String name, String desc, boolean z10) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.m34617b(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (z10) {
            arrayList.add(mo2717b());
        }
        c cVarM2805O = m2805O(desc, true);
        m2814w(arrayList, cVarM2805O.m2827a(), false);
        Class clsMo2819L = mo2819L();
        String str = name + "$default";
        Class[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class clsM2828b = cVarM2805O.m2828b();
        Intrinsics.m34619d(clsM2828b);
        return m2804N(clsMo2819L, str, clsArr, clsM2828b, z10);
    }
}
