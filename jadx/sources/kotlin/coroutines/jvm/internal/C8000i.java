package kotlin.coroutines.jvm.internal;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.lang.reflect.Method;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C8000i {

    /* JADX INFO: renamed from: a */
    public static final C8000i f30711a = new C8000i();

    /* JADX INFO: renamed from: b */
    private static final a f30712b = new a(null, null, null);

    /* JADX INFO: renamed from: c */
    private static a f30713c;

    /* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a {

        /* JADX INFO: renamed from: a */
        public final Method f30714a;

        /* JADX INFO: renamed from: b */
        public final Method f30715b;

        /* JADX INFO: renamed from: c */
        public final Method f30716c;

        public a(Method method, Method method2, Method method3) {
            this.f30714a = method;
            this.f30715b = method2;
            this.f30716c = method3;
        }
    }

    private C8000i() {
    }

    /* JADX INFO: renamed from: a */
    private final a m34594a(AbstractC7992a abstractC7992a) {
        try {
            a aVar = new a(Class.class.getDeclaredMethod("getModule", null), abstractC7992a.getClass().getClassLoader().loadClass("java.lang.Module").getDeclaredMethod("getDescriptor", null), abstractC7992a.getClass().getClassLoader().loadClass("java.lang.module.ModuleDescriptor").getDeclaredMethod(AppMeasurementSdk.ConditionalUserProperty.NAME, null));
            f30713c = aVar;
            return aVar;
        } catch (Exception unused) {
            a aVar2 = f30712b;
            f30713c = aVar2;
            return aVar2;
        }
    }

    /* JADX INFO: renamed from: b */
    public final String m34595b(AbstractC7992a continuation) {
        Method method;
        Object objInvoke;
        Method method2;
        Object objInvoke2;
        Intrinsics.checkNotNullParameter(continuation, "continuation");
        a aVarM34594a = f30713c;
        if (aVarM34594a == null) {
            aVarM34594a = m34594a(continuation);
        }
        if (aVarM34594a != f30712b && (method = aVarM34594a.f30714a) != null && (objInvoke = method.invoke(continuation.getClass(), null)) != null && (method2 = aVarM34594a.f30715b) != null && (objInvoke2 = method2.invoke(objInvoke, null)) != null) {
            Method method3 = aVarM34594a.f30716c;
            Object objInvoke3 = method3 != null ? method3.invoke(objInvoke2, null) : null;
            if (objInvoke3 instanceof String) {
                return (String) objInvoke3;
            }
        }
        return null;
    }
}
