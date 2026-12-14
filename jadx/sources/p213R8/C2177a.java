package p213R8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2177a {

    /* JADX INFO: renamed from: a */
    public static final C2177a f7352a = new C2177a();

    /* JADX INFO: renamed from: b */
    private static a f7353b;

    /* JADX INFO: renamed from: R8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Method f7354a;

        /* JADX INFO: renamed from: b */
        private final Method f7355b;

        public a(Method method, Method method2) {
            this.f7354a = method;
            this.f7355b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m8256a() {
            return this.f7355b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m8257b() {
            return this.f7354a;
        }
    }

    private C2177a() {
    }

    /* JADX INFO: renamed from: a */
    private final a m8252a(Object obj) {
        Class<?> cls = obj.getClass();
        try {
            return new a(cls.getMethod("getType", null), cls.getMethod("getAccessor", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    private final a m8253b(Object obj) {
        a aVar = f7353b;
        if (aVar != null) {
            return aVar;
        }
        a aVarM8252a = m8252a(obj);
        f7353b = aVarM8252a;
        return aVarM8252a;
    }

    /* JADX INFO: renamed from: c */
    public final Method m8254c(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method methodM8256a = m8253b(recordComponent).m8256a();
        if (methodM8256a == null) {
            return null;
        }
        Object objInvoke = methodM8256a.invoke(recordComponent, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type java.lang.reflect.Method");
        return (Method) objInvoke;
    }

    /* JADX INFO: renamed from: d */
    public final Class m8255d(Object recordComponent) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(recordComponent, "recordComponent");
        Method methodM8257b = m8253b(recordComponent).m8257b();
        if (methodM8257b == null) {
            return null;
        }
        Object objInvoke = methodM8257b.invoke(recordComponent, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type java.lang.Class<*>");
        return (Class) objInvoke;
    }
}
