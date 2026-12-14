package p546s5;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* JADX INFO: renamed from: s5.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8992u {

    /* JADX INFO: renamed from: a */
    private static final Object f33754a;

    /* JADX INFO: renamed from: b */
    private static final Method f33755b;

    /* JADX INFO: renamed from: c */
    private static final Method f33756c;

    static {
        Object objM38543b = m38543b();
        f33754a = objM38543b;
        f33755b = objM38543b == null ? null : m38542a();
        f33756c = objM38543b != null ? m38545d(objM38543b) : null;
    }

    /* JADX INFO: renamed from: a */
    private static Method m38542a() {
        return m38544c("getStackTraceElement", Throwable.class, Integer.TYPE);
    }

    /* JADX INFO: renamed from: b */
    private static Object m38543b() {
        try {
            return Class.forName("sun.misc.SharedSecrets", false, null).getMethod("getJavaLangAccess", null).invoke(null, null);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    private static Method m38544c(String str, Class... clsArr) {
        try {
            return Class.forName("sun.misc.JavaLangAccess", false, null).getMethod(str, clsArr);
        } catch (ThreadDeath e10) {
            throw e10;
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    private static Method m38545d(Object obj) {
        try {
            Method methodM38544c = m38544c("getStackTraceDepth", Throwable.class);
            if (methodM38544c == null) {
                return null;
            }
            methodM38544c.invoke(obj, new Throwable());
            return methodM38544c;
        } catch (IllegalAccessException | UnsupportedOperationException | InvocationTargetException unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static RuntimeException m38546e(Throwable th) {
        m38547f(th);
        throw new RuntimeException(th);
    }

    /* JADX INFO: renamed from: f */
    public static void m38547f(Throwable th) {
        AbstractC8985n.m38504j(th);
        if (th instanceof RuntimeException) {
            throw ((RuntimeException) th);
        }
        if (th instanceof Error) {
            throw ((Error) th);
        }
    }
}
