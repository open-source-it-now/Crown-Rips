package androidx.lifecycle;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: renamed from: androidx.lifecycle.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C3741b {

    /* JADX INFO: renamed from: c */
    static C3741b f14922c = new C3741b();

    /* JADX INFO: renamed from: a */
    private final Map f14923a = new HashMap();

    /* JADX INFO: renamed from: b */
    private final Map f14924b = new HashMap();

    /* JADX INFO: renamed from: androidx.lifecycle.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        final Map f14925a = new HashMap();

        /* JADX INFO: renamed from: b */
        final Map f14926b;

        a(Map map) {
            this.f14926b = map;
            for (Map.Entry entry : map.entrySet()) {
                AbstractC3745f.a aVar = (AbstractC3745f.a) entry.getValue();
                List arrayList = (List) this.f14925a.get(aVar);
                if (arrayList == null) {
                    arrayList = new ArrayList();
                    this.f14925a.put(aVar, arrayList);
                }
                arrayList.add((b) entry.getKey());
            }
        }

        /* JADX INFO: renamed from: b */
        private static void m16255b(List list, InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar, Object obj) {
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    ((b) list.get(size)).m16257a(interfaceC3752m, aVar, obj);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m16256a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar, Object obj) {
            m16255b((List) this.f14925a.get(aVar), interfaceC3752m, aVar, obj);
            m16255b((List) this.f14925a.get(AbstractC3745f.a.ON_ANY), interfaceC3752m, aVar, obj);
        }
    }

    /* JADX INFO: renamed from: androidx.lifecycle.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b {

        /* JADX INFO: renamed from: a */
        final int f14927a;

        /* JADX INFO: renamed from: b */
        final Method f14928b;

        b(int i10, Method method) {
            this.f14927a = i10;
            this.f14928b = method;
            method.setAccessible(true);
        }

        /* JADX INFO: renamed from: a */
        void m16257a(InterfaceC3752m interfaceC3752m, AbstractC3745f.a aVar, Object obj) {
            try {
                int i10 = this.f14927a;
                if (i10 == 0) {
                    this.f14928b.invoke(obj, null);
                } else if (i10 == 1) {
                    this.f14928b.invoke(obj, interfaceC3752m);
                } else {
                    if (i10 != 2) {
                        return;
                    }
                    this.f14928b.invoke(obj, interfaceC3752m, aVar);
                }
            } catch (IllegalAccessException e10) {
                throw new RuntimeException(e10);
            } catch (InvocationTargetException e11) {
                throw new RuntimeException("Failed to call observer method", e11.getCause());
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return this.f14927a == bVar.f14927a && this.f14928b.getName().equals(bVar.f14928b.getName());
        }

        public int hashCode() {
            return (this.f14927a * 31) + this.f14928b.getName().hashCode();
        }
    }

    C3741b() {
    }

    /* JADX INFO: renamed from: a */
    private a m16250a(Class cls, Method[] methodArr) {
        int i10;
        a aVarM16253c;
        Class superclass = cls.getSuperclass();
        HashMap map = new HashMap();
        if (superclass != null && (aVarM16253c = m16253c(superclass)) != null) {
            map.putAll(aVarM16253c.f14926b);
        }
        for (Class<?> cls2 : cls.getInterfaces()) {
            for (Map.Entry entry : m16253c(cls2).f14926b.entrySet()) {
                m16252e(map, (b) entry.getKey(), (AbstractC3745f.a) entry.getValue(), cls);
            }
        }
        if (methodArr == null) {
            methodArr = m16251b(cls);
        }
        boolean z10 = false;
        for (Method method : methodArr) {
            InterfaceC3760u interfaceC3760u = (InterfaceC3760u) method.getAnnotation(InterfaceC3760u.class);
            if (interfaceC3760u != null) {
                Class<?>[] parameterTypes = method.getParameterTypes();
                if (parameterTypes.length <= 0) {
                    i10 = 0;
                } else {
                    if (!InterfaceC3752m.class.isAssignableFrom(parameterTypes[0])) {
                        throw new IllegalArgumentException("invalid parameter type. Must be one and instanceof LifecycleOwner");
                    }
                    i10 = 1;
                }
                AbstractC3745f.a aVarValue = interfaceC3760u.value();
                if (parameterTypes.length > 1) {
                    if (!AbstractC3745f.a.class.isAssignableFrom(parameterTypes[1])) {
                        throw new IllegalArgumentException("invalid parameter type. second arg must be an event");
                    }
                    if (aVarValue != AbstractC3745f.a.ON_ANY) {
                        throw new IllegalArgumentException("Second arg is supported only for ON_ANY value");
                    }
                    i10 = 2;
                }
                if (parameterTypes.length > 2) {
                    throw new IllegalArgumentException("cannot have more than 2 params");
                }
                m16252e(map, new b(i10, method), aVarValue, cls);
                z10 = true;
            }
        }
        a aVar = new a(map);
        this.f14923a.put(cls, aVar);
        this.f14924b.put(cls, Boolean.valueOf(z10));
        return aVar;
    }

    /* JADX INFO: renamed from: b */
    private Method[] m16251b(Class cls) {
        try {
            return cls.getDeclaredMethods();
        } catch (NoClassDefFoundError e10) {
            throw new IllegalArgumentException("The observer class has some methods that use newer APIs which are not available in the current OS version. Lifecycles cannot access even other methods so you should make sure that your observer classes only access framework classes that are available in your min API level OR use lifecycle:compiler annotation processor.", e10);
        }
    }

    /* JADX INFO: renamed from: e */
    private void m16252e(Map map, b bVar, AbstractC3745f.a aVar, Class cls) {
        AbstractC3745f.a aVar2 = (AbstractC3745f.a) map.get(bVar);
        if (aVar2 == null || aVar == aVar2) {
            if (aVar2 == null) {
                map.put(bVar, aVar);
                return;
            }
            return;
        }
        throw new IllegalArgumentException("Method " + bVar.f14928b.getName() + " in " + cls.getName() + " already declared with different @OnLifecycleEvent value: previous value " + aVar2 + ", new value " + aVar);
    }

    /* JADX INFO: renamed from: c */
    a m16253c(Class cls) {
        a aVar = (a) this.f14923a.get(cls);
        return aVar != null ? aVar : m16250a(cls, null);
    }

    /* JADX INFO: renamed from: d */
    boolean m16254d(Class cls) {
        Boolean bool = (Boolean) this.f14924b.get(cls);
        if (bool != null) {
            return bool.booleanValue();
        }
        Method[] methodArrM16251b = m16251b(cls);
        for (Method method : methodArrM16251b) {
            if (((InterfaceC3760u) method.getAnnotation(InterfaceC3760u.class)) != null) {
                m16250a(cls, methodArrM16251b);
                return true;
            }
        }
        this.f14924b.put(cls, Boolean.FALSE);
        return false;
    }
}
