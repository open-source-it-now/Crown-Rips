package p213R8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R8.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2178b {

    /* JADX INFO: renamed from: a */
    public static final C2178b f7356a = new C2178b();

    /* JADX INFO: renamed from: b */
    private static a f7357b;

    /* JADX INFO: renamed from: R8.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Method f7358a;

        /* JADX INFO: renamed from: b */
        private final Method f7359b;

        /* JADX INFO: renamed from: c */
        private final Method f7360c;

        /* JADX INFO: renamed from: d */
        private final Method f7361d;

        public a(Method method, Method method2, Method method3, Method method4) {
            this.f7358a = method;
            this.f7359b = method2;
            this.f7360c = method3;
            this.f7361d = method4;
        }

        /* JADX INFO: renamed from: a */
        public final Method m8264a() {
            return this.f7359b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m8265b() {
            return this.f7361d;
        }

        /* JADX INFO: renamed from: c */
        public final Method m8266c() {
            return this.f7360c;
        }

        /* JADX INFO: renamed from: d */
        public final Method m8267d() {
            return this.f7358a;
        }
    }

    private C2178b() {
    }

    /* JADX INFO: renamed from: a */
    private final a m8258a() {
        try {
            return new a(Class.class.getMethod("isSealed", null), Class.class.getMethod("getPermittedSubclasses", null), Class.class.getMethod("isRecord", null), Class.class.getMethod("getRecordComponents", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null, null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private final a m8259b() {
        a aVar = f7357b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM8258a = m8258a();
        f7357b = aVarM8258a;
        return aVarM8258a;
    }

    /* JADX INFO: renamed from: c */
    public final Class[] m8260c(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM8264a = m8259b().m8264a();
        if (methodM8264a == null) {
            return null;
        }
        Object objInvoke = methodM8264a.invoke(clazz, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Array<java.lang.Class<*>>");
        return (Class[]) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Object[] m8261d(Class clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM8265b = m8259b().m8265b();
        if (methodM8265b == null) {
            return null;
        }
        return (Object[]) methodM8265b.invoke(clazz, null);
    }

    /* JADX INFO: renamed from: e */
    public final Boolean m8262e(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM8266c = m8259b().m8266c();
        if (methodM8266c == null) {
            return null;
        }
        Object objInvoke = methodM8266c.invoke(clazz, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }

    /* JADX INFO: renamed from: f */
    public final Boolean m8263f(Class clazz) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        Method methodM8267d = m8259b().m8267d();
        if (methodM8267d == null) {
            return null;
        }
        Object objInvoke = methodM8267d.invoke(clazz, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Boolean");
        return (Boolean) objInvoke;
    }
}
