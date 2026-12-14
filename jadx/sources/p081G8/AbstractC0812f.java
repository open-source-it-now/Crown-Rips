package p081G8;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.C8010F;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.InterfaceC8064d;
import p069F8.C0687Y0;
import p462l8.AbstractC8202g;
import p597w8.AbstractC9303a;

/* JADX INFO: renamed from: G8.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0812f {
    /* JADX INFO: renamed from: g */
    public static final Object m3219g(Class annotationClass, Map values, List methods) {
        Intrinsics.checkNotNullParameter(annotationClass, "annotationClass");
        Intrinsics.checkNotNullParameter(values, "values");
        Intrinsics.checkNotNullParameter(methods, "methods");
        Lazy lazyA = AbstractC8202g.m35228a(new C0808b(values));
        Object objNewProxyInstance = Proxy.newProxyInstance(annotationClass.getClassLoader(), new Class[]{annotationClass}, new C0810d(annotationClass, values, AbstractC8202g.m35228a(new C0809c(annotationClass, values)), lazyA, methods));
        Intrinsics.m34620e(objNewProxyInstance, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.calls.AnnotationConstructorCallerKt.createAnnotationInstance");
        return objNewProxyInstance;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ Object m3220h(Class cls, Map map, List list, int i10, Object obj) {
        if ((i10 & 4) != 0) {
            Set setKeySet = map.keySet();
            ArrayList arrayList = new ArrayList(CollectionsKt.m34538x(setKeySet, 10));
            Iterator it = setKeySet.iterator();
            while (it.hasNext()) {
                arrayList.add(cls.getDeclaredMethod((String) it.next(), null));
            }
            list = arrayList;
        }
        return m3219g(cls, map, list);
    }

    /* JADX INFO: renamed from: i */
    private static final boolean m3221i(Class cls, List list, Map map, Object obj) throws IllegalAccessException, InvocationTargetException {
        boolean zM34617b;
        boolean z10;
        InterfaceC8064d interfaceC8064dM39841a;
        Annotation annotation = obj instanceof Annotation ? (Annotation) obj : null;
        if (Intrinsics.m34617b((annotation == null || (interfaceC8064dM39841a = AbstractC9303a.m39841a(annotation)) == null) ? null : AbstractC9303a.m39842b(interfaceC8064dM39841a), cls)) {
            if (list == null || !list.isEmpty()) {
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    Method method = (Method) it.next();
                    Object obj2 = map.get(method.getName());
                    Object objInvoke = method.invoke(obj, null);
                    if (obj2 instanceof boolean[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.BooleanArray");
                        zM34617b = Arrays.equals((boolean[]) obj2, (boolean[]) objInvoke);
                    } else if (obj2 instanceof char[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.CharArray");
                        zM34617b = Arrays.equals((char[]) obj2, (char[]) objInvoke);
                    } else if (obj2 instanceof byte[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.ByteArray");
                        zM34617b = Arrays.equals((byte[]) obj2, (byte[]) objInvoke);
                    } else if (obj2 instanceof short[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.ShortArray");
                        zM34617b = Arrays.equals((short[]) obj2, (short[]) objInvoke);
                    } else if (obj2 instanceof int[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.IntArray");
                        zM34617b = Arrays.equals((int[]) obj2, (int[]) objInvoke);
                    } else if (obj2 instanceof float[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.FloatArray");
                        zM34617b = Arrays.equals((float[]) obj2, (float[]) objInvoke);
                    } else if (obj2 instanceof long[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.LongArray");
                        zM34617b = Arrays.equals((long[]) obj2, (long[]) objInvoke);
                    } else if (obj2 instanceof double[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.DoubleArray");
                        zM34617b = Arrays.equals((double[]) obj2, (double[]) objInvoke);
                    } else if (obj2 instanceof Object[]) {
                        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
                        zM34617b = Arrays.equals((Object[]) obj2, (Object[]) objInvoke);
                    } else {
                        zM34617b = Intrinsics.m34617b(obj2, objInvoke);
                    }
                    if (!zM34617b) {
                        z10 = false;
                    }
                }
                z10 = true;
            } else {
                z10 = true;
            }
            if (z10) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public static final int m3222j(Map map) {
        int iHashCode;
        int iHashCode2 = 0;
        for (Map.Entry entry : map.entrySet()) {
            String str = (String) entry.getKey();
            Object value = entry.getValue();
            if (value instanceof boolean[]) {
                iHashCode = Arrays.hashCode((boolean[]) value);
            } else if (value instanceof char[]) {
                iHashCode = Arrays.hashCode((char[]) value);
            } else if (value instanceof byte[]) {
                iHashCode = Arrays.hashCode((byte[]) value);
            } else if (value instanceof short[]) {
                iHashCode = Arrays.hashCode((short[]) value);
            } else if (value instanceof int[]) {
                iHashCode = Arrays.hashCode((int[]) value);
            } else if (value instanceof float[]) {
                iHashCode = Arrays.hashCode((float[]) value);
            } else if (value instanceof long[]) {
                iHashCode = Arrays.hashCode((long[]) value);
            } else if (value instanceof double[]) {
                iHashCode = Arrays.hashCode((double[]) value);
            } else {
                iHashCode = value instanceof Object[] ? Arrays.hashCode((Object[]) value) : value.hashCode();
            }
            iHashCode2 += iHashCode ^ (str.hashCode() * 127);
        }
        return iHashCode2;
    }

    /* JADX INFO: renamed from: k */
    private static final int m3223k(Lazy lazy) {
        return ((Number) lazy.getValue()).intValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l */
    public static final String m3224l(Class cls, Map map) throws IOException {
        StringBuilder sb2 = new StringBuilder();
        sb2.append('@');
        sb2.append(cls.getCanonicalName());
        CollectionsKt___CollectionsKt.m34294p0(map.entrySet(), sb2, (124 & 2) != 0 ? ", " : ", ", (124 & 4) != 0 ? "" : "(", (124 & 8) == 0 ? ")" : "", (124 & 16) != 0 ? -1 : 0, (124 & 32) != 0 ? "..." : null, (124 & 64) != 0 ? null : C0811e.f2670a);
        return sb2.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public static final CharSequence m3225m(Map.Entry entry) {
        String string;
        Intrinsics.checkNotNullParameter(entry, "entry");
        String str = (String) entry.getKey();
        Object value = entry.getValue();
        if (value instanceof boolean[]) {
            string = Arrays.toString((boolean[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof char[]) {
            string = Arrays.toString((char[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof byte[]) {
            string = Arrays.toString((byte[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof short[]) {
            string = Arrays.toString((short[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof int[]) {
            string = Arrays.toString((int[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof float[]) {
            string = Arrays.toString((float[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof long[]) {
            string = Arrays.toString((long[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof double[]) {
            string = Arrays.toString((double[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else if (value instanceof Object[]) {
            string = Arrays.toString((Object[]) value);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        } else {
            string = value.toString();
        }
        return str + '=' + string;
    }

    /* JADX INFO: renamed from: n */
    private static final String m3226n(Lazy lazy) {
        return (String) lazy.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: o */
    public static final Object m3227o(Class cls, Map map, Lazy lazy, Lazy lazy2, List list, Object obj, Method method, Object[] objArr) {
        String name = method.getName();
        if (name != null) {
            int iHashCode = name.hashCode();
            if (iHashCode != -1776922004) {
                if (iHashCode != 147696667) {
                    if (iHashCode == 1444986633 && name.equals("annotationType")) {
                        return cls;
                    }
                } else if (name.equals("hashCode")) {
                    return Integer.valueOf(m3223k(lazy2));
                }
            } else if (name.equals("toString")) {
                return m3226n(lazy);
            }
        }
        if (Intrinsics.m34617b(name, "equals") && objArr != null && objArr.length == 1) {
            return Boolean.valueOf(m3221i(cls, list, map, AbstractC7967j.m34504t0(objArr)));
        }
        if (map.containsKey(name)) {
            return map.get(name);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Method is not supported: ");
        sb2.append(method);
        sb2.append(" (args: ");
        if (objArr == null) {
            objArr = new Object[0];
        }
        sb2.append(AbstractC7967j.m34449I0(objArr));
        sb2.append(')');
        throw new C0687Y0(sb2.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: p */
    public static final Void m3228p(int i10, String str, Class cls) {
        InterfaceC8064d interfaceC8064dM34599b;
        String strMo2719c;
        if (Intrinsics.m34617b(cls, Class.class)) {
            interfaceC8064dM34599b = C8010F.m34599b(InterfaceC8064d.class);
        } else {
            interfaceC8064dM34599b = (cls.isArray() && Intrinsics.m34617b(cls.getComponentType(), Class.class)) ? C8010F.m34599b(InterfaceC8064d[].class) : AbstractC9303a.m39845e(cls);
        }
        if (Intrinsics.m34617b(interfaceC8064dM34599b.mo2719c(), C8010F.m34599b(Object[].class).mo2719c())) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(interfaceC8064dM34599b.mo2719c());
            sb2.append('<');
            Class<?> componentType = AbstractC9303a.m39842b(interfaceC8064dM34599b).getComponentType();
            Intrinsics.checkNotNullExpressionValue(componentType, "getComponentType(...)");
            sb2.append(AbstractC9303a.m39845e(componentType).mo2719c());
            sb2.append('>');
            strMo2719c = sb2.toString();
        } else {
            strMo2719c = interfaceC8064dM34599b.mo2719c();
        }
        throw new IllegalArgumentException("Argument #" + i10 + ' ' + str + " is not of the required type " + strMo2719c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static final Object m3229q(Object obj, Class cls) {
        if (obj instanceof Class) {
            return null;
        }
        if (obj instanceof InterfaceC8064d) {
            obj = AbstractC9303a.m39842b((InterfaceC8064d) obj);
        } else if (obj instanceof Object[]) {
            Object[] objArr = (Object[]) obj;
            if (objArr instanceof Class[]) {
                return null;
            }
            if (objArr instanceof InterfaceC8064d[]) {
                Intrinsics.m34620e(obj, "null cannot be cast to non-null type kotlin.Array<kotlin.reflect.KClass<*>>");
                InterfaceC8064d[] interfaceC8064dArr = (InterfaceC8064d[]) obj;
                ArrayList arrayList = new ArrayList(interfaceC8064dArr.length);
                for (InterfaceC8064d interfaceC8064d : interfaceC8064dArr) {
                    arrayList.add(AbstractC9303a.m39842b(interfaceC8064d));
                }
                obj = arrayList.toArray(new Class[0]);
            } else {
                obj = objArr;
            }
        }
        if (cls.isInstance(obj)) {
            return obj;
        }
        return null;
    }
}
