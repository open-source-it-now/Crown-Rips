package p069F8;

import java.lang.ref.SoftReference;
import kotlin.jvm.functions.Function0;

/* JADX INFO: renamed from: F8.a1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0692a1 {

    /* JADX INFO: renamed from: F8.a1$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends b implements Function0 {

        /* JADX INFO: renamed from: b */
        private final Function0 f2281b;

        /* JADX INFO: renamed from: c */
        private volatile SoftReference f2282c;

        public a(Object obj, Function0 function0) {
            if (function0 == null) {
                m2784d(0);
            }
            this.f2282c = null;
            this.f2281b = function0;
            if (obj != null) {
                this.f2282c = new SoftReference(m2785a(obj));
            }
        }

        /* JADX INFO: renamed from: d */
        private static /* synthetic */ void m2784d(int i10) {
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal", "<init>"));
        }

        @Override // p069F8.AbstractC0692a1.b, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object obj;
            SoftReference softReference = this.f2282c;
            if (softReference != null && (obj = softReference.get()) != null) {
                return m2787c(obj);
            }
            Object objInvoke = this.f2281b.invoke();
            this.f2282c = new SoftReference(m2785a(objInvoke));
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: F8.a1$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class b {

        /* JADX INFO: renamed from: a */
        private static final Object f2283a = new a();

        /* JADX INFO: renamed from: F8.a1$b$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a {
            a() {
            }
        }

        /* JADX INFO: renamed from: a */
        protected Object m2785a(Object obj) {
            return obj == null ? f2283a : obj;
        }

        /* JADX INFO: renamed from: b */
        public final Object m2786b(Object obj, Object obj2) {
            return invoke();
        }

        /* JADX INFO: renamed from: c */
        protected Object m2787c(Object obj) {
            if (obj == f2283a) {
                return null;
            }
            return obj;
        }

        public abstract Object invoke();
    }

    /* JADX INFO: renamed from: a */
    private static /* synthetic */ void m2781a(int i10) {
        throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "initializer", "kotlin/reflect/jvm/internal/ReflectProperties", "lazySoft"));
    }

    /* JADX INFO: renamed from: b */
    public static a m2782b(Object obj, Function0 function0) {
        if (function0 == null) {
            m2781a(0);
        }
        return new a(obj, function0);
    }

    /* JADX INFO: renamed from: c */
    public static a m2783c(Function0 function0) {
        if (function0 == null) {
            m2781a(1);
        }
        return m2782b(null, function0);
    }
}
