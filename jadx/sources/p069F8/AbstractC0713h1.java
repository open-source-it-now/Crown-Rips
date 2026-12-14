package p069F8;

import java.lang.reflect.Method;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p213R8.AbstractC2182f;

/* JADX INFO: renamed from: F8.h1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0713h1 {
    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a */
    public static final CharSequence m2866a(Class cls) {
        Intrinsics.m34619d(cls);
        return AbstractC2182f.m8277f(cls);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public static final String m2869d(Method method) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        sb2.append(AbstractC7967j.m34497m0(parameterTypes, "", "(", ")", 0, null, C0710g1.f2314a, 24, null));
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb2.append(AbstractC2182f.m8277f(returnType));
        return sb2.toString();
    }
}
