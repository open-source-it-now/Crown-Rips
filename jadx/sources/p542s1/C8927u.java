package p542s1;

import android.content.Context;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;
import p430j3.C7754a;

/* JADX INFO: renamed from: s1.u */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8927u {

    /* JADX INFO: renamed from: a */
    public static final C8927u f33452a = new C8927u();

    /* JADX INFO: renamed from: s1.u$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum a {
        NONE(DevicePublicKeyStringDef.NONE),
        V1("Android-GPBL-V1"),
        V2_V4("Android-GPBL-V2-V4"),
        V5_V7("Android-GPBL-V5-V7");


        /* JADX INFO: renamed from: a */
        private final String f33458a;

        a(String str) {
            this.f33458a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m38201b() {
            return this.f33458a;
        }
    }

    /* JADX INFO: renamed from: s1.u$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum b {
        INAPP("inapp"),
        SUBS("subs");


        /* JADX INFO: renamed from: a */
        private final String f33462a;

        b(String str) {
            this.f33462a = str;
        }

        /* JADX INFO: renamed from: b */
        public final String m38203b() {
            return this.f33462a;
        }
    }

    private C8927u() {
    }

    /* JADX INFO: renamed from: a */
    public static final Class m38195a(String className) {
        if (C7754a.m33777c(C8927u.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(className, "className");
            try {
                return Class.forName(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8927u.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    public static final Class m38196b(Context context, String className) {
        if (C7754a.m33777c(C8927u.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(className, "className");
            try {
                return context.getClassLoader().loadClass(className);
            } catch (ClassNotFoundException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8927u.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: c */
    public static final Method m38197c(Class clazz, String methodName, Class... args) {
        if (C7754a.m33777c(C8927u.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getDeclaredMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8927u.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: d */
    public static final Method m38198d(Class clazz, String methodName, Class... args) {
        if (C7754a.m33777c(C8927u.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(methodName, "methodName");
            Intrinsics.checkNotNullParameter(args, "args");
            try {
                return clazz.getMethod(methodName, (Class[]) Arrays.copyOf(args, args.length));
            } catch (NoSuchMethodException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8927u.class);
            return null;
        }
    }

    /* JADX INFO: renamed from: e */
    public static final Object m38199e(Class clazz, Method method, Object obj, Object... args) {
        if (C7754a.m33777c(C8927u.class)) {
            return null;
        }
        try {
            Intrinsics.checkNotNullParameter(clazz, "clazz");
            Intrinsics.checkNotNullParameter(method, "method");
            Intrinsics.checkNotNullParameter(args, "args");
            if (obj != null) {
                obj = clazz.cast(obj);
            }
            try {
                return method.invoke(obj, Arrays.copyOf(args, args.length));
            } catch (IllegalAccessException | InvocationTargetException unused) {
                return null;
            }
        } catch (Throwable th) {
            C7754a.m33776b(th, C8927u.class);
            return null;
        }
    }
}
