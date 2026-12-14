package p213R8;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: R8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2179c {

    /* JADX INFO: renamed from: a */
    public static final C2179c f7362a = new C2179c();

    /* JADX INFO: renamed from: b */
    private static a f7363b;

    /* JADX INFO: renamed from: R8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        private final Method f7364a;

        /* JADX INFO: renamed from: b */
        private final Method f7365b;

        public a(Method method, Method method2) {
            this.f7364a = method;
            this.f7365b = method2;
        }

        /* JADX INFO: renamed from: a */
        public final Method m8270a() {
            return this.f7365b;
        }

        /* JADX INFO: renamed from: b */
        public final Method m8271b() {
            return this.f7364a;
        }
    }

    private C2179c() {
    }

    /* JADX INFO: renamed from: a */
    public final a m8268a(Member member) {
        Intrinsics.checkNotNullParameter(member, "member");
        Class<?> cls = member.getClass();
        try {
            return new a(cls.getMethod("getParameters", null), AbstractC2182f.m8281j(cls).loadClass("java.lang.reflect.Parameter").getMethod("getName", null));
        } catch (NoSuchMethodException unused) {
            return new a(null, null);
        }
    }

    /* JADX INFO: renamed from: b */
    public final List m8269b(Member member) throws IllegalAccessException, InvocationTargetException {
        Method methodM8270a;
        Intrinsics.checkNotNullParameter(member, "member");
        a aVarM8268a = f7363b;
        if (aVarM8268a == null) {
            synchronized (this) {
                aVarM8268a = f7363b;
                if (aVarM8268a == null) {
                    aVarM8268a = f7362a.m8268a(member);
                    f7363b = aVarM8268a;
                }
            }
        }
        Method methodM8271b = aVarM8268a.m8271b();
        if (methodM8271b == null || (methodM8270a = aVarM8268a.m8270a()) == null) {
            return null;
        }
        Object objInvoke = methodM8271b.invoke(member, null);
        Intrinsics.m34620e(objInvoke, "null cannot be cast to non-null type kotlin.Array<*>");
        Object[] objArr = (Object[]) objInvoke;
        ArrayList arrayList = new ArrayList(objArr.length);
        for (Object obj : objArr) {
            Object objInvoke2 = methodM8270a.invoke(obj, null);
            Intrinsics.m34620e(objInvoke2, "null cannot be cast to non-null type kotlin.String");
            arrayList.add((String) objInvoke2);
        }
        return arrayList;
    }
}
