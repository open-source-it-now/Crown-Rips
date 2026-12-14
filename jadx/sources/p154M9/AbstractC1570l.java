package p154M9;

/* JADX INFO: renamed from: M9.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1570l {

    /* JADX INFO: renamed from: a */
    private static final Object f5262a = new a();

    /* JADX INFO: renamed from: b */
    public static volatile boolean f5263b = false;

    /* JADX INFO: renamed from: M9.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        a() {
        }

        public String toString() {
            return "NULL_VALUE";
        }
    }

    /* JADX INFO: renamed from: M9.l$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b {

        /* JADX INFO: renamed from: a */
        private final Throwable f5264a;

        /* synthetic */ b(Throwable th, a aVar) {
            this(th);
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m5903a(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "throwable";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues$ThrowableWrapper";
            } else {
                objArr[1] = "getThrowable";
            }
            if (i10 != 1) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        /* JADX INFO: renamed from: b */
        public Throwable m5904b() {
            Throwable th = this.f5264a;
            if (th == null) {
                m5903a(1);
            }
            return th;
        }

        public String toString() {
            return this.f5264a.toString();
        }

        private b(Throwable th) {
            if (th == null) {
                m5903a(0);
            }
            this.f5264a = th;
        }
    }

    /* JADX INFO: renamed from: M9.l$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends RuntimeException {
        public c(Throwable th) {
            super("Rethrow stored exception", th);
        }
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m5897a(int i10) {
        String str = (i10 == 1 || i10 == 2) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 1 || i10 == 2) ? 2 : 3];
        if (i10 == 1 || i10 == 2) {
            objArr[0] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        } else if (i10 != 3) {
            objArr[0] = "value";
        } else {
            objArr[0] = "throwable";
        }
        if (i10 == 1 || i10 == 2) {
            objArr[1] = "escapeNull";
        } else {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/utils/WrappedValues";
        }
        if (i10 != 1 && i10 != 2) {
            if (i10 == 3) {
                objArr[2] = "escapeThrowable";
            } else if (i10 != 4) {
                objArr[2] = "unescapeNull";
            } else {
                objArr[2] = "unescapeExceptionOrNull";
            }
        }
        String str2 = String.format(str, objArr);
        if (i10 != 1 && i10 != 2) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: b */
    public static Object m5898b(Object obj) {
        if (obj == null && (obj = f5262a) == null) {
            m5897a(1);
        }
        return obj;
    }

    /* JADX INFO: renamed from: c */
    public static Object m5899c(Throwable th) {
        if (th == null) {
            m5897a(3);
        }
        return new b(th, null);
    }

    /* JADX INFO: renamed from: d */
    public static Object m5900d(Object obj) {
        if (obj == null) {
            m5897a(4);
        }
        return m5901e(m5902f(obj));
    }

    /* JADX INFO: renamed from: e */
    public static Object m5901e(Object obj) {
        if (obj == null) {
            m5897a(0);
        }
        if (obj == f5262a) {
            return null;
        }
        return obj;
    }

    /* JADX INFO: renamed from: f */
    public static Object m5902f(Object obj) {
        if (!(obj instanceof b)) {
            return obj;
        }
        Throwable thM5904b = ((b) obj).m5904b();
        if (f5263b && AbstractC1561c.m5867a(thM5904b)) {
            throw new c(thM5904b);
        }
        throw AbstractC1561c.m5868b(thM5904b);
    }
}
