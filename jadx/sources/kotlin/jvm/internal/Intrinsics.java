package kotlin.jvm.internal;

import java.util.Arrays;
import p462l8.C8220y;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class Intrinsics {
    /* JADX INFO: renamed from: a */
    public static boolean m34616a(Float f10, float f11) {
        return f10 != null && f10.floatValue() == f11;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m34617b(Object obj, Object obj2) {
        if (obj == null) {
            return obj2 == null;
        }
        return obj.equals(obj2);
    }

    /* JADX INFO: renamed from: c */
    public static void m34618c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((IllegalStateException) m34626k(new IllegalStateException(str + " must not be null")));
    }

    public static void checkNotNullExpressionValue(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw ((NullPointerException) m34626k(new NullPointerException(str + " must not be null")));
    }

    public static void checkNotNullParameter(Object obj, String str) {
        if (obj == null) {
            m34631p(str);
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m34619d(Object obj) {
        if (obj == null) {
            m34629n();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m34620e(Object obj, String str) {
        if (obj == null) {
            m34630o(str);
        }
    }

    /* JADX INFO: renamed from: f */
    public static int m34621f(int i10, int i11) {
        if (i10 < i11) {
            return -1;
        }
        return i10 == i11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: g */
    public static int m34622g(long j10, long j11) {
        if (j10 < j11) {
            return -1;
        }
        return j10 == j11 ? 0 : 1;
    }

    /* JADX INFO: renamed from: h */
    private static String m34623h(String str) {
        StackTraceElement[] stackTrace = Thread.currentThread().getStackTrace();
        String name = Intrinsics.class.getName();
        int i10 = 0;
        while (!stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        while (stackTrace[i10].getClassName().equals(name)) {
            i10++;
        }
        StackTraceElement stackTraceElement = stackTrace[i10];
        return "Parameter specified as non-null is null: method " + stackTraceElement.getClassName() + "." + stackTraceElement.getMethodName() + ", parameter " + str;
    }

    /* JADX INFO: renamed from: i */
    public static void m34624i() {
        m34632q();
    }

    /* JADX INFO: renamed from: j */
    public static void m34625j(int i10, String str) {
        m34632q();
    }

    /* JADX INFO: renamed from: k */
    private static Throwable m34626k(Throwable th) {
        return m34627l(th, Intrinsics.class.getName());
    }

    /* JADX INFO: renamed from: l */
    static Throwable m34627l(Throwable th, String str) {
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i10 = -1;
        for (int i11 = 0; i11 < length; i11++) {
            if (str.equals(stackTrace[i11].getClassName())) {
                i10 = i11;
            }
        }
        th.setStackTrace((StackTraceElement[]) Arrays.copyOfRange(stackTrace, i10 + 1, length));
        return th;
    }

    /* JADX INFO: renamed from: m */
    public static String m34628m(String str, Object obj) {
        return str + obj;
    }

    /* JADX INFO: renamed from: n */
    public static void m34629n() {
        throw ((NullPointerException) m34626k(new NullPointerException()));
    }

    /* JADX INFO: renamed from: o */
    public static void m34630o(String str) {
        throw ((NullPointerException) m34626k(new NullPointerException(str)));
    }

    /* JADX INFO: renamed from: p */
    private static void m34631p(String str) {
        throw ((NullPointerException) m34626k(new NullPointerException(m34623h(str))));
    }

    /* JADX INFO: renamed from: q */
    public static void m34632q() {
        m34633r("This function has a reified type parameter and thus can only be inlined at compilation time, not called directly.");
    }

    /* JADX INFO: renamed from: r */
    public static void m34633r(String str) {
        throw new UnsupportedOperationException(str);
    }

    /* JADX INFO: renamed from: s */
    public static void m34634s(String str) {
        throw ((C8220y) m34626k(new C8220y(str)));
    }

    /* JADX INFO: renamed from: t */
    public static void m34635t(String str) {
        m34634s("lateinit property " + str + " has not been initialized");
    }
}
