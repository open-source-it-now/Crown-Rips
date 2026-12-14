package p069F8;

import java.lang.reflect.Array;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.WildcardType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.EnumC8078r;
import kotlin.reflect.InterfaceC8063c;
import kotlin.reflect.InterfaceC8070j;
import kotlin.reflect.InterfaceC8075o;
import p034C9.AbstractC0346F0;
import p034C9.AbstractC0367S;
import p045D8.C0462a;
import p057E8.AbstractC0550b;
import p057E8.AbstractC0551c;
import p081G8.AbstractC0821o;
import p081G8.InterfaceC0814h;
import p141L8.AbstractC1425u;
import p141L8.EnumC1364E;
import p141L8.InterfaceC1381W;
import p141L8.InterfaceC1387b;
import p141L8.InterfaceC1390c0;
import p141L8.InterfaceC1410m0;
import p273W8.InterfaceC2767a;
import p462l8.AbstractC8202g;
import p462l8.EnumC8205j;
import p485n8.AbstractC8343a;
import p497o8.InterfaceC8486c;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: F8.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0639A implements InterfaceC8063c, InterfaceC0685X0 {

    /* JADX INFO: renamed from: a */
    private final AbstractC0692a1.a f2168a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0692a1.a f2169b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0692a1.a f2170c;

    /* JADX INFO: renamed from: d */
    private final AbstractC0692a1.a f2171d;

    /* JADX INFO: renamed from: e */
    private final AbstractC0692a1.a f2172e;

    /* JADX INFO: renamed from: f */
    private final Lazy f2173f;

    /* JADX INFO: renamed from: F8.A$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return AbstractC8343a.m35919a(((InterfaceC8070j) obj).getName(), ((InterfaceC8070j) obj2).getName());
        }
    }

    public AbstractC0639A() {
        AbstractC0692a1.a aVarM2783c = AbstractC0692a1.m2783c(new C0733q(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2783c, "lazySoft(...)");
        this.f2168a = aVarM2783c;
        AbstractC0692a1.a aVarM2783c2 = AbstractC0692a1.m2783c(new C0735r(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2783c2, "lazySoft(...)");
        this.f2169b = aVarM2783c2;
        AbstractC0692a1.a aVarM2783c3 = AbstractC0692a1.m2783c(new C0737s(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2783c3, "lazySoft(...)");
        this.f2170c = aVarM2783c3;
        AbstractC0692a1.a aVarM2783c4 = AbstractC0692a1.m2783c(new C0739t(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2783c4, "lazySoft(...)");
        this.f2171d = aVarM2783c4;
        AbstractC0692a1.a aVarM2783c5 = AbstractC0692a1.m2783c(new C0741u(this));
        Intrinsics.checkNotNullExpressionValue(aVarM2783c5, "lazySoft(...)");
        this.f2172e = aVarM2783c5;
        this.f2173f = AbstractC8202g.m35229b(EnumC8205j.PUBLICATION, new C0743v(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A */
    public static final Type m2600A(AbstractC0639A abstractC0639A) {
        Type typeM2614P = abstractC0639A.m2614P();
        return typeM2614P == null ? abstractC0639A.mo2626R().getReturnType() : typeM2614P;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: B */
    public static final List m2601B(AbstractC0639A abstractC0639A) {
        List<InterfaceC1410m0> typeParameters = abstractC0639A.mo2664Z().getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(typeParameters, 10));
        for (InterfaceC1410m0 interfaceC1410m0 : typeParameters) {
            Intrinsics.m34619d(interfaceC1410m0);
            arrayList.add(new C0683W0(abstractC0639A, interfaceC1410m0));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: M */
    private final Object m2612M(Map map) throws C0462a {
        Object objM2613O;
        List<InterfaceC8070j> parameters = getParameters();
        ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(parameters, 10));
        for (InterfaceC8070j interfaceC8070j : parameters) {
            if (map.containsKey(interfaceC8070j)) {
                objM2613O = map.get(interfaceC8070j);
                if (objM2613O == null) {
                    throw new IllegalArgumentException("Annotation argument value cannot be null (" + interfaceC8070j + ')');
                }
            } else if (interfaceC8070j.mo2986t()) {
                objM2613O = null;
            } else {
                if (!interfaceC8070j.mo2983a()) {
                    throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC8070j);
                }
                objM2613O = m2613O(interfaceC8070j.getType());
            }
            arrayList.add(objM2613O);
        }
        InterfaceC0814h interfaceC0814hMo2628T = mo2628T();
        if (interfaceC0814hMo2628T != null) {
            try {
                return interfaceC0814hMo2628T.call(arrayList.toArray(new Object[0]));
            } catch (IllegalAccessException e10) {
                throw new C0462a(e10);
            }
        }
        throw new C0687Y0("This callable does not support a default call: " + mo2664Z());
    }

    /* JADX INFO: renamed from: O */
    private final Object m2613O(InterfaceC8075o interfaceC8075o) {
        Class clsM39842b = AbstractC9303a.m39842b(AbstractC0550b.m2221b(interfaceC8075o));
        if (clsM39842b.isArray()) {
            Object objNewInstance = Array.newInstance(clsM39842b.getComponentType(), 0);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "run(...)");
            return objNewInstance;
        }
        throw new C0687Y0("Cannot instantiate the default empty array of type " + clsM39842b.getSimpleName() + ", because it is not an array type");
    }

    /* JADX INFO: renamed from: P */
    private final Type m2614P() {
        Type[] lowerBounds;
        if (isSuspend()) {
            Object objW0 = CollectionsKt.m34301w0(mo2626R().mo3206a());
            ParameterizedType parameterizedType = objW0 instanceof ParameterizedType ? (ParameterizedType) objW0 : null;
            if (Intrinsics.m34617b(parameterizedType != null ? parameterizedType.getRawType() : null, InterfaceC8486c.class)) {
                Type[] actualTypeArguments = parameterizedType.getActualTypeArguments();
                Intrinsics.checkNotNullExpressionValue(actualTypeArguments, "getActualTypeArguments(...)");
                Object objT0 = AbstractC7967j.m34504t0(actualTypeArguments);
                WildcardType wildcardType = objT0 instanceof WildcardType ? (WildcardType) objT0 : null;
                if (wildcardType != null && (lowerBounds = wildcardType.getLowerBounds()) != null) {
                    return (Type) AbstractC7967j.m34444G(lowerBounds);
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: Q */
    private final Object[] m2615Q() {
        return (Object[]) ((Object[]) this.f2172e.invoke()).clone();
    }

    /* JADX INFO: renamed from: V */
    private final int m2616V(InterfaceC8070j interfaceC8070j) {
        if (!((Boolean) this.f2173f.getValue()).booleanValue()) {
            throw new IllegalArgumentException("Check if parametersNeedMFVCFlattening is true before");
        }
        if (!AbstractC0719j1.m2900k(interfaceC8070j.getType())) {
            return 1;
        }
        InterfaceC8075o type = interfaceC8070j.getType();
        Intrinsics.m34620e(type, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KTypeImpl");
        List listM3266n = AbstractC0821o.m3266n(AbstractC0346F0.m1287a(((C0679U0) type).m2696y()));
        Intrinsics.m34619d(listM3266n);
        return listM3266n.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public static final boolean m2617Y(AbstractC0639A abstractC0639A) {
        List parameters = abstractC0639A.getParameters();
        if (parameters != null && parameters.isEmpty()) {
            return false;
        }
        Iterator it = parameters.iterator();
        while (it.hasNext()) {
            if (AbstractC0719j1.m2900k(((InterfaceC8070j) it.next()).getType())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Object[] m2618q(AbstractC0639A abstractC0639A) {
        int iM2616V;
        List<InterfaceC8070j> parameters = abstractC0639A.getParameters();
        int size = parameters.size() + (abstractC0639A.isSuspend() ? 1 : 0);
        if (((Boolean) abstractC0639A.f2173f.getValue()).booleanValue()) {
            iM2616V = 0;
            for (InterfaceC8070j interfaceC8070j : parameters) {
                iM2616V += interfaceC8070j.mo2984i() == InterfaceC8070j.a.VALUE ? abstractC0639A.m2616V(interfaceC8070j) : 0;
            }
        } else if (parameters.isEmpty()) {
            iM2616V = 0;
        } else {
            Iterator it = parameters.iterator();
            iM2616V = 0;
            while (it.hasNext()) {
                if (((InterfaceC8070j) it.next()).mo2984i() == InterfaceC8070j.a.VALUE && (iM2616V = iM2616V + 1) < 0) {
                    CollectionsKt.m34536v();
                }
            }
        }
        int i10 = (iM2616V + 31) / 32;
        Object[] objArr = new Object[size + i10 + 1];
        for (InterfaceC8070j interfaceC8070j2 : parameters) {
            if (interfaceC8070j2.mo2986t() && !AbstractC0719j1.m2901l(interfaceC8070j2.getType())) {
                objArr[interfaceC8070j2.getIndex()] = AbstractC0719j1.m2896g(AbstractC0551c.m2227f(interfaceC8070j2.getType()));
            } else if (interfaceC8070j2.mo2983a()) {
                objArr[interfaceC8070j2.getIndex()] = abstractC0639A.m2613O(interfaceC8070j2.getType());
            }
        }
        for (int i11 = 0; i11 < i10; i11++) {
            objArr[size + i11] = 0;
        }
        return objArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: u */
    public static final List m2619u(AbstractC0639A abstractC0639A) {
        return AbstractC0719j1.m2894e(abstractC0639A.mo2664Z());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public static final ArrayList m2620v(AbstractC0639A abstractC0639A) {
        int i10;
        InterfaceC1387b interfaceC1387bMo2629U = abstractC0639A.mo2664Z();
        ArrayList arrayList = new ArrayList();
        int i11 = 0;
        if (abstractC0639A.mo2631X()) {
            i10 = 0;
        } else {
            InterfaceC1390c0 interfaceC1390c0M2898i = AbstractC0719j1.m2898i(interfaceC1387bMo2629U);
            if (interfaceC1390c0M2898i != null) {
                arrayList.add(new C0750y0(abstractC0639A, 0, InterfaceC8070j.a.INSTANCE, new C0745w(interfaceC1390c0M2898i)));
                i10 = 1;
            } else {
                i10 = 0;
            }
            InterfaceC1390c0 interfaceC1390c0Mo2279h0 = interfaceC1387bMo2629U.mo2279h0();
            if (interfaceC1390c0Mo2279h0 != null) {
                arrayList.add(new C0750y0(abstractC0639A, i10, InterfaceC8070j.a.EXTENSION_RECEIVER, new C0747x(interfaceC1390c0Mo2279h0)));
                i10++;
            }
        }
        int size = interfaceC1387bMo2629U.mo2278h().size();
        while (i11 < size) {
            arrayList.add(new C0750y0(abstractC0639A, i10, InterfaceC8070j.a.VALUE, new C0749y(interfaceC1387bMo2629U, i11)));
            i11++;
            i10++;
        }
        if (abstractC0639A.m2630W() && (interfaceC1387bMo2629U instanceof InterfaceC2767a) && arrayList.size() > 1) {
            CollectionsKt.m34542B(arrayList, new a());
        }
        arrayList.trimToSize();
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: y */
    public static final InterfaceC1381W m2623y(InterfaceC1387b interfaceC1387b, int i10) {
        Object obj = interfaceC1387b.mo2278h().get(i10);
        Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
        return (InterfaceC1381W) obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z */
    public static final C0679U0 m2624z(AbstractC0639A abstractC0639A) {
        AbstractC0367S returnType = abstractC0639A.mo2664Z().getReturnType();
        Intrinsics.m34619d(returnType);
        return new C0679U0(returnType, new C0751z(abstractC0639A));
    }

    /* JADX INFO: renamed from: N */
    public final Object m2625N(Map args, InterfaceC8486c interfaceC8486c) throws C0462a {
        Intrinsics.checkNotNullParameter(args, "args");
        List<InterfaceC8070j> parameters = getParameters();
        boolean z10 = false;
        if (parameters.isEmpty()) {
            try {
                return mo2626R().call(isSuspend() ? new InterfaceC8486c[]{interfaceC8486c} : new InterfaceC8486c[0]);
            } catch (IllegalAccessException e10) {
                throw new C0462a(e10);
            }
        }
        int size = parameters.size() + (isSuspend() ? 1 : 0);
        Object[] objArrM2615Q = m2615Q();
        if (isSuspend()) {
            objArrM2615Q[parameters.size()] = interfaceC8486c;
        }
        boolean zBooleanValue = ((Boolean) this.f2173f.getValue()).booleanValue();
        int i10 = 0;
        for (InterfaceC8070j interfaceC8070j : parameters) {
            int iM2616V = zBooleanValue ? m2616V(interfaceC8070j) : 1;
            if (args.containsKey(interfaceC8070j)) {
                objArrM2615Q[interfaceC8070j.getIndex()] = args.get(interfaceC8070j);
            } else if (interfaceC8070j.mo2986t()) {
                if (zBooleanValue) {
                    int i11 = i10 + iM2616V;
                    for (int i12 = i10; i12 < i11; i12++) {
                        int i13 = (i12 / 32) + size;
                        Object obj = objArrM2615Q[i13];
                        Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Int");
                        objArrM2615Q[i13] = Integer.valueOf(((Integer) obj).intValue() | (1 << (i12 % 32)));
                    }
                } else {
                    int i14 = (i10 / 32) + size;
                    Object obj2 = objArrM2615Q[i14];
                    Intrinsics.m34620e(obj2, "null cannot be cast to non-null type kotlin.Int");
                    objArrM2615Q[i14] = Integer.valueOf(((Integer) obj2).intValue() | (1 << (i10 % 32)));
                }
                z10 = true;
            } else if (!interfaceC8070j.mo2983a()) {
                throw new IllegalArgumentException("No argument provided for a required parameter: " + interfaceC8070j);
            }
            if (interfaceC8070j.mo2984i() == InterfaceC8070j.a.VALUE) {
                i10 += iM2616V;
            }
        }
        if (!z10) {
            try {
                InterfaceC0814h interfaceC0814hMo2626R = mo2626R();
                Object[] objArrCopyOf = Arrays.copyOf(objArrM2615Q, size);
                Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(...)");
                return interfaceC0814hMo2626R.call(objArrCopyOf);
            } catch (IllegalAccessException e11) {
                throw new C0462a(e11);
            }
        }
        InterfaceC0814h interfaceC0814hMo2628T = mo2628T();
        if (interfaceC0814hMo2628T != null) {
            try {
                return interfaceC0814hMo2628T.call(objArrM2615Q);
            } catch (IllegalAccessException e12) {
                throw new C0462a(e12);
            }
        }
        throw new C0687Y0("This callable does not support a default call: " + mo2664Z());
    }

    /* JADX INFO: renamed from: R */
    public abstract InterfaceC0814h mo2626R();

    /* JADX INFO: renamed from: S */
    public abstract AbstractC0700d0 mo2627S();

    /* JADX INFO: renamed from: T */
    public abstract InterfaceC0814h mo2628T();

    /* JADX INFO: renamed from: U */
    public abstract InterfaceC1387b mo2664Z();

    /* JADX INFO: renamed from: W */
    protected final boolean m2630W() {
        return Intrinsics.m34617b(getName(), "<init>") && mo2627S().mo2717b().isAnnotation();
    }

    /* JADX INFO: renamed from: X */
    public abstract boolean mo2631X();

    @Override // kotlin.reflect.InterfaceC8063c
    public Object call(Object... args) throws C0462a {
        Intrinsics.checkNotNullParameter(args, "args");
        try {
            return mo2626R().call(args);
        } catch (IllegalAccessException e10) {
            throw new C0462a(e10);
        }
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public Object callBy(Map args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return m2630W() ? m2612M(args) : m2625N(args, null);
    }

    @Override // kotlin.reflect.InterfaceC8062b
    public List getAnnotations() {
        Object objInvoke = this.f2168a.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public List getParameters() {
        Object objInvoke = this.f2169b.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public InterfaceC8075o getReturnType() {
        Object objInvoke = this.f2170c.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (InterfaceC8075o) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public List getTypeParameters() {
        Object objInvoke = this.f2171d.invoke();
        Intrinsics.checkNotNullExpressionValue(objInvoke, "invoke(...)");
        return (List) objInvoke;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public EnumC8078r getVisibility() {
        AbstractC1425u visibility = mo2664Z().getVisibility();
        Intrinsics.checkNotNullExpressionValue(visibility, "getVisibility(...)");
        return AbstractC0719j1.m2907r(visibility);
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isAbstract() {
        return mo2664Z().mo241l() == EnumC1364E.ABSTRACT;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isFinal() {
        return mo2664Z().mo241l() == EnumC1364E.FINAL;
    }

    @Override // kotlin.reflect.InterfaceC8063c
    public boolean isOpen() {
        return mo2664Z().mo241l() == EnumC1364E.OPEN;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: w */
    public static final InterfaceC1381W m2621w(InterfaceC1390c0 interfaceC1390c0) {
        return interfaceC1390c0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: x */
    public static final InterfaceC1381W m2622x(InterfaceC1390c0 interfaceC1390c0) {
        return interfaceC1390c0;
    }
}
