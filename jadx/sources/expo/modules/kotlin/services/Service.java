package expo.modules.kotlin.services;

import android.content.Context;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.collections.AbstractC7967j;
import kotlin.jvm.internal.Intrinsics;
import p259V6.C2676d;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34230d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\bf\u0018\u0000 \u00022\u00020\u0001:\u0001\u0002¨\u0006\u0003"}, m34231d2 = {"Lexpo/modules/kotlin/services/Service;", "", "a", "expo-modules-core_release"}, m34232k = 1, m34233mv = {2, 1, 0}, m34235xi = 48)
public interface Service {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public static final Companion INSTANCE = Companion.f23941a;

    /* JADX INFO: renamed from: expo.modules.kotlin.services.Service$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class Companion {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ Companion f23941a = new Companion();

        private Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final Service m26933a(Class serviceClass, C2676d appContext) throws IllegalAccessException, InstantiationException, InvocationTargetException {
            Intrinsics.checkNotNullParameter(serviceClass, "serviceClass");
            Intrinsics.checkNotNullParameter(appContext, "appContext");
            Context contextM10378z = appContext.m10378z();
            if (contextM10378z == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            Constructor<?>[] constructors = serviceClass.getConstructors();
            Intrinsics.checkNotNullExpressionValue(constructors, "getConstructors(...)");
            Constructor constructor = (Constructor) AbstractC7967j.m34504t0(constructors);
            Class<?>[] parameterTypes = constructor.getParameterTypes();
            Intrinsics.m34619d(parameterTypes);
            if (parameterTypes.length == 0) {
                Object objNewInstance = constructor.newInstance(null);
                Intrinsics.m34620e(objNewInstance, "null cannot be cast to non-null type expo.modules.kotlin.services.Service");
                return (Service) objNewInstance;
            }
            if (parameterTypes.length != 1) {
                throw new IllegalArgumentException("Service " + serviceClass.getSimpleName() + " has an invalid constructor.");
            }
            Class cls = (Class) AbstractC7967j.m34504t0(parameterTypes);
            if (Intrinsics.m34617b(cls, Context.class)) {
                Object objNewInstance2 = constructor.newInstance(contextM10378z);
                Intrinsics.m34620e(objNewInstance2, "null cannot be cast to non-null type expo.modules.kotlin.services.Service");
                return (Service) objNewInstance2;
            }
            if (Intrinsics.m34617b(cls, C2676d.class)) {
                Object objNewInstance3 = constructor.newInstance(appContext);
                Intrinsics.m34620e(objNewInstance3, "null cannot be cast to non-null type expo.modules.kotlin.services.Service");
                return (Service) objNewInstance3;
            }
            throw new IllegalArgumentException("Service " + serviceClass.getSimpleName() + " has an invalid constructor.");
        }
    }
}
