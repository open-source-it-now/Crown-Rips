package p626yb;

import android.os.Build;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;
import java.util.Collection;

/* JADX INFO: renamed from: yb.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9469a {

    /* JADX INFO: renamed from: yb.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements InvocationHandler {

        /* JADX INFO: renamed from: a */
        private final Object f35446a;

        public a(Object obj) {
            this.f35446a = obj;
        }

        public boolean equals(Object obj) {
            if (obj == null) {
                return false;
            }
            return obj instanceof a ? this.f35446a.equals(((a) obj).f35446a) : this.f35446a.equals(obj);
        }

        public int hashCode() {
            return this.f35446a.hashCode();
        }

        @Override // java.lang.reflect.InvocationHandler
        public Object invoke(Object obj, Method method, Object[] objArr) throws Throwable {
            try {
                return AbstractC9469a.m40248d(method, this.f35446a.getClass().getClassLoader()).invoke(this.f35446a, objArr);
            } catch (InvocationTargetException e10) {
                throw e10.getTargetException();
            } catch (ReflectiveOperationException e11) {
                throw new RuntimeException("Reflection failed for method " + method, e11);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static Object m40245a(Class cls, InvocationHandler invocationHandler) {
        if (invocationHandler == null) {
            return null;
        }
        return cls.cast(Proxy.newProxyInstance(AbstractC9469a.class.getClassLoader(), new Class[]{cls}, invocationHandler));
    }

    /* JADX INFO: renamed from: b */
    public static boolean m40246b(Collection collection, String str) {
        if (collection.contains(str)) {
            return true;
        }
        if (!m40249e()) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(str);
        sb2.append(":dev");
        return collection.contains(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    public static InvocationHandler m40247c(Object obj) {
        if (obj == null) {
            return null;
        }
        return new a(obj);
    }

    /* JADX INFO: renamed from: d */
    public static Method m40248d(Method method, ClassLoader classLoader) throws ClassNotFoundException {
        return Class.forName(method.getDeclaringClass().getName(), true, classLoader).getDeclaredMethod(method.getName(), method.getParameterTypes());
    }

    /* JADX INFO: renamed from: e */
    private static boolean m40249e() {
        String str = Build.TYPE;
        return "eng".equals(str) || "userdebug".equals(str);
    }
}
