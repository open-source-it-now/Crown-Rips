package p201Q8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.AbstractC8021c;
import kotlin.jvm.internal.Intrinsics;
import p213R8.AbstractC2182f;

/* JADX INFO: renamed from: Q8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C2092m {

    /* JADX INFO: renamed from: a */
    public static final C2092m f7225a = new C2092m();

    private C2092m() {
    }

    /* JADX INFO: renamed from: a */
    public final String m8102a(Constructor constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itM34660a = AbstractC8021c.m34660a(constructor.getParameterTypes());
        while (itM34660a.hasNext()) {
            Class cls = (Class) itM34660a.next();
            Intrinsics.m34619d(cls);
            sb2.append(AbstractC2182f.m8277f(cls));
        }
        sb2.append(")V");
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* JADX INFO: renamed from: b */
    public final String m8103b(Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        Class<?> type = field.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return AbstractC2182f.m8277f(type);
    }

    /* JADX INFO: renamed from: c */
    public final String m8104c(Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb2 = new StringBuilder();
        sb2.append("(");
        Iterator itM34660a = AbstractC8021c.m34660a(method.getParameterTypes());
        while (itM34660a.hasNext()) {
            Class cls = (Class) itM34660a.next();
            Intrinsics.m34619d(cls);
            sb2.append(AbstractC2182f.m8277f(cls));
        }
        sb2.append(")");
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb2.append(AbstractC2182f.m8277f(returnType));
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
