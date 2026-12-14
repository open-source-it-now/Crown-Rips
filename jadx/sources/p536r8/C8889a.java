package p536r8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.AbstractC8048d;
import kotlin.random.C8046b;

/* JADX INFO: renamed from: r8.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8889a {

    /* JADX INFO: renamed from: r8.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public static final a f33266a = new a();

        /* JADX INFO: renamed from: b */
        public static final Method f33267b;

        /* JADX INFO: renamed from: c */
        public static final Method f33268c;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            Intrinsics.m34619d(methods);
            int length = methods.length;
            int i10 = 0;
            while (true) {
                method = null;
                if (i10 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i10];
                if (Intrinsics.m34617b(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (Intrinsics.m34617b(AbstractC7967j.m34505u0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i10++;
            }
            f33267b = method2;
            for (Method method3 : methods) {
                if (Intrinsics.m34617b(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
            }
            f33268c = method;
        }

        private a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public void mo38017a(Throwable cause, Throwable exception) throws IllegalAccessException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Method method = a.f33267b;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    /* JADX INFO: renamed from: b */
    public AbstractC8048d mo38018b() {
        return new C8046b();
    }
}
