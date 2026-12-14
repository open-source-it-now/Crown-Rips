package androidx.lifecycle;

import android.support.v4.media.session.AbstractC3267b;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* JADX INFO: renamed from: androidx.lifecycle.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3756q {

    /* JADX INFO: renamed from: a */
    public static final C3756q f14952a = new C3756q();

    /* JADX INFO: renamed from: b */
    private static final Map f14953b = new HashMap();

    /* JADX INFO: renamed from: c */
    private static final Map f14954c = new HashMap();

    private C3756q() {
    }

    /* JADX INFO: renamed from: a */
    private final InterfaceC3743d m16289a(Constructor constructor, Object obj) {
        try {
            Object objNewInstance = constructor.newInstance(obj);
            Intrinsics.checkNotNullExpressionValue(objNewInstance, "{\n            constructo…tance(`object`)\n        }");
            AbstractC3267b.m12643a(objNewInstance);
            return null;
        } catch (IllegalAccessException e10) {
            throw new RuntimeException(e10);
        } catch (InstantiationException e11) {
            throw new RuntimeException(e11);
        } catch (InvocationTargetException e12) {
            throw new RuntimeException(e12);
        }
    }

    /* JADX INFO: renamed from: b */
    private final Constructor m16290b(Class cls) {
        try {
            Package r10 = cls.getPackage();
            String name = cls.getCanonicalName();
            String fullPackage = r10 != null ? r10.getName() : "";
            Intrinsics.checkNotNullExpressionValue(fullPackage, "fullPackage");
            if (fullPackage.length() != 0) {
                Intrinsics.checkNotNullExpressionValue(name, "name");
                name = name.substring(fullPackage.length() + 1);
                Intrinsics.checkNotNullExpressionValue(name, "this as java.lang.String).substring(startIndex)");
            }
            Intrinsics.checkNotNullExpressionValue(name, "if (fullPackage.isEmpty(…g(fullPackage.length + 1)");
            String strM16291c = m16291c(name);
            if (fullPackage.length() != 0) {
                strM16291c = fullPackage + '.' + strM16291c;
            }
            Class<?> cls2 = Class.forName(strM16291c);
            Intrinsics.m34620e(cls2, "null cannot be cast to non-null type java.lang.Class<out androidx.lifecycle.GeneratedAdapter>");
            Constructor<?> declaredConstructor = cls2.getDeclaredConstructor(cls);
            if (!declaredConstructor.isAccessible()) {
                declaredConstructor.setAccessible(true);
            }
            return declaredConstructor;
        } catch (ClassNotFoundException unused) {
            return null;
        } catch (NoSuchMethodException e10) {
            throw new RuntimeException(e10);
        }
    }

    /* JADX INFO: renamed from: c */
    public static final String m16291c(String className) {
        Intrinsics.checkNotNullParameter(className, "className");
        return StringsKt.m35009E(className, ".", "_", false, 4, null) + "_LifecycleAdapter";
    }

    /* JADX INFO: renamed from: d */
    private final int m16292d(Class cls) {
        Map map = f14953b;
        Integer num = (Integer) map.get(cls);
        if (num != null) {
            return num.intValue();
        }
        int iM16295g = m16295g(cls);
        map.put(cls, Integer.valueOf(iM16295g));
        return iM16295g;
    }

    /* JADX INFO: renamed from: e */
    private final boolean m16293e(Class cls) {
        return cls != null && InterfaceC3751l.class.isAssignableFrom(cls);
    }

    /* JADX INFO: renamed from: f */
    public static final InterfaceC3748i m16294f(Object object) {
        Intrinsics.checkNotNullParameter(object, "object");
        boolean z10 = object instanceof InterfaceC3748i;
        boolean z11 = object instanceof DefaultLifecycleObserver;
        if (z10 && z11) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, (InterfaceC3748i) object);
        }
        if (z11) {
            return new DefaultLifecycleObserverAdapter((DefaultLifecycleObserver) object, null);
        }
        if (z10) {
            return (InterfaceC3748i) object;
        }
        Class<?> cls = object.getClass();
        C3756q c3756q = f14952a;
        if (c3756q.m16292d(cls) != 2) {
            return new ReflectiveGenericLifecycleObserver(object);
        }
        Object obj = f14954c.get(cls);
        Intrinsics.m34619d(obj);
        List list = (List) obj;
        if (list.size() == 1) {
            c3756q.m16289a((Constructor) list.get(0), object);
            return new SingleGeneratedAdapterObserver(null);
        }
        int size = list.size();
        InterfaceC3743d[] interfaceC3743dArr = new InterfaceC3743d[size];
        for (int i10 = 0; i10 < size; i10++) {
            f14952a.m16289a((Constructor) list.get(i10), object);
            interfaceC3743dArr[i10] = null;
        }
        return new CompositeGeneratedAdaptersObserver(interfaceC3743dArr);
    }

    /* JADX INFO: renamed from: g */
    private final int m16295g(Class cls) {
        ArrayList arrayList;
        if (cls.getCanonicalName() == null) {
            return 1;
        }
        Constructor constructorM16290b = m16290b(cls);
        if (constructorM16290b != null) {
            f14954c.put(cls, CollectionsKt.m34519e(constructorM16290b));
            return 2;
        }
        if (C3741b.f14922c.m16254d(cls)) {
            return 1;
        }
        Class superclass = cls.getSuperclass();
        if (m16293e(superclass)) {
            Intrinsics.checkNotNullExpressionValue(superclass, "superclass");
            if (m16292d(superclass) == 1) {
                return 1;
            }
            Object obj = f14954c.get(superclass);
            Intrinsics.m34619d(obj);
            arrayList = new ArrayList((Collection) obj);
        } else {
            arrayList = null;
        }
        Class<?>[] interfaces = cls.getInterfaces();
        Intrinsics.checkNotNullExpressionValue(interfaces, "klass.interfaces");
        for (Class<?> intrface : interfaces) {
            if (m16293e(intrface)) {
                Intrinsics.checkNotNullExpressionValue(intrface, "intrface");
                if (m16292d(intrface) == 1) {
                    return 1;
                }
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                Object obj2 = f14954c.get(intrface);
                Intrinsics.m34619d(obj2);
                arrayList.addAll((Collection) obj2);
            }
        }
        if (arrayList == null) {
            return 1;
        }
        f14954c.put(cls, arrayList);
        return 2;
    }
}
