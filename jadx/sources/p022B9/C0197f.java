package p022B9;

import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.CommonStatusCodes;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.text.StringsKt;
import p154M9.AbstractC1561c;
import p154M9.AbstractC1570l;

/* JADX INFO: renamed from: B9.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C0197f implements InterfaceC0205n {

    /* JADX INFO: renamed from: d */
    private static final String f703d = StringsKt.m34887b1(C0197f.class.getCanonicalName(), ".", "");

    /* JADX INFO: renamed from: e */
    public static final InterfaceC0205n f704e = new a("NO_LOCKS", f.f713a, C0196e.f702b);

    /* JADX INFO: renamed from: a */
    protected final InterfaceC0202k f705a;

    /* JADX INFO: renamed from: b */
    private final f f706b;

    /* JADX INFO: renamed from: c */
    private final String f707c;

    /* JADX INFO: renamed from: B9.f$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a extends C0197f {
        a(String str, f fVar, InterfaceC0202k interfaceC0202k) {
            super(str, fVar, interfaceC0202k, null);
        }

        /* JADX INFO: renamed from: j */
        private static /* synthetic */ void m776j(int i10) {
            String str = i10 != 1 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 1 ? 3 : 2];
            if (i10 != 1) {
                objArr[0] = "source";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            }
            if (i10 != 1) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$1";
            } else {
                objArr[1] = "recursionDetectedDefault";
            }
            if (i10 != 1) {
                objArr[2] = "recursionDetectedDefault";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 1) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p022B9.C0197f
        /* JADX INFO: renamed from: p */
        protected o mo775p(String str, Object obj) {
            if (str == null) {
                m776j(0);
            }
            o oVarM800a = o.m800a();
            if (oVarM800a == null) {
                m776j(1);
            }
            return oVarM800a;
        }
    }

    /* JADX INFO: renamed from: B9.f$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends j {

        /* JADX INFO: renamed from: d */
        final /* synthetic */ Object f708d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(C0197f c0197f, Function0 function0, Object obj) {
            super(c0197f, function0);
            this.f708d = obj;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m777a(int i10) {
            throw new IllegalStateException(String.format("@NotNull method %s.%s must not return null", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$4", "recursionDetected"));
        }

        @Override // p022B9.C0197f.h
        /* JADX INFO: renamed from: c */
        protected o mo778c(boolean z10) {
            o oVarM801d = o.m801d(this.f708d);
            if (oVarM801d == null) {
                m777a(0);
            }
            return oVarM801d;
        }
    }

    /* JADX INFO: renamed from: B9.f$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c extends k {

        /* JADX INFO: renamed from: e */
        final /* synthetic */ Function1 f710e;

        /* JADX INFO: renamed from: f */
        final /* synthetic */ Function1 f711f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(C0197f c0197f, Function0 function0, Function1 function1, Function1 function2) {
            super(c0197f, function0);
            this.f710e = function1;
            this.f711f = function2;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m779a(int i10) {
            String str = i10 != 2 ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[i10 != 2 ? 2 : 3];
            if (i10 != 2) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            } else {
                objArr[0] = "value";
            }
            if (i10 != 2) {
                objArr[1] = "recursionDetected";
            } else {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$5";
            }
            if (i10 == 2) {
                objArr[2] = "doPostCompute";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalArgumentException(str2);
            }
        }

        @Override // p022B9.C0197f.h
        /* JADX INFO: renamed from: c */
        protected o mo778c(boolean z10) {
            Function1 function1 = this.f710e;
            if (function1 == null) {
                o oVarMo778c = super.mo778c(z10);
                if (oVarMo778c == null) {
                    m779a(0);
                }
                return oVarMo778c;
            }
            o oVarM801d = o.m801d(function1.invoke(Boolean.valueOf(z10)));
            if (oVarM801d == null) {
                m779a(1);
            }
            return oVarM801d;
        }

        @Override // p022B9.C0197f.i
        /* JADX INFO: renamed from: d */
        protected void mo780d(Object obj) {
            if (obj == null) {
                m779a(2);
            }
            this.f711f.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: B9.f$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class d extends e implements InterfaceC0192a {
        /* synthetic */ d(C0197f c0197f, ConcurrentMap concurrentMap, a aVar) {
            this(c0197f, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m781b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "computation";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNotNullValuesBasedOnMemoizedFunction";
            } else {
                objArr[1] = "computeIfAbsent";
            }
            if (i10 == 2) {
                objArr[2] = "computeIfAbsent";
            } else if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p022B9.C0197f.e, p022B9.InterfaceC0192a
        /* JADX INFO: renamed from: a */
        public Object mo757a(Object obj, Function0 function0) {
            if (function0 == null) {
                m781b(2);
            }
            Object objMo757a = super.mo757a(obj, function0);
            if (objMo757a == null) {
                m781b(3);
            }
            return objMo757a;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private d(C0197f c0197f, ConcurrentMap concurrentMap) {
            super(c0197f, concurrentMap, null);
            if (c0197f == null) {
                m781b(0);
            }
            if (concurrentMap == null) {
                m781b(1);
            }
        }
    }

    /* JADX INFO: renamed from: B9.f$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class e extends l implements InterfaceC0193b {

        /* JADX INFO: renamed from: B9.f$e$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Function1 {
            a() {
            }

            @Override // kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public Object invoke(g gVar) {
                return gVar.f715b.invoke();
            }
        }

        /* synthetic */ e(C0197f c0197f, ConcurrentMap concurrentMap, a aVar) {
            this(c0197f, concurrentMap);
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m782b(int i10) {
            Object[] objArr = new Object[3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computation";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$CacheWithNullableValuesBasedOnMemoizedFunction";
            if (i10 != 2) {
                objArr[2] = "<init>";
            } else {
                objArr[2] = "computeIfAbsent";
            }
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        /* JADX INFO: renamed from: a */
        public Object mo757a(Object obj, Function0 function0) {
            if (function0 == null) {
                m782b(2);
            }
            return invoke(new g(obj, function0));
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        private e(C0197f c0197f, ConcurrentMap concurrentMap) {
            super(c0197f, concurrentMap, new a());
            if (c0197f == null) {
                m782b(0);
            }
            if (concurrentMap == null) {
                m782b(1);
            }
        }
    }

    /* JADX INFO: renamed from: B9.f$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface f {

        /* JADX INFO: renamed from: a */
        public static final f f713a = new a();

        /* JADX INFO: renamed from: B9.f$f$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a implements f {
            a() {
            }

            /* JADX INFO: renamed from: b */
            private static /* synthetic */ void m785b(int i10) {
                throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", "throwable", "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$ExceptionHandlingStrategy$1", "handleException"));
            }

            @Override // p022B9.C0197f.f
            /* JADX INFO: renamed from: a */
            public RuntimeException mo784a(Throwable th) {
                if (th == null) {
                    m785b(0);
                }
                throw AbstractC1561c.m5868b(th);
            }
        }

        /* JADX INFO: renamed from: a */
        RuntimeException mo784a(Throwable th);
    }

    /* JADX INFO: renamed from: B9.f$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class g {

        /* JADX INFO: renamed from: a */
        private final Object f714a;

        /* JADX INFO: renamed from: b */
        private final Function0 f715b;

        public g(Object obj, Function0 function0) {
            this.f714a = obj;
            this.f715b = function0;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return obj != null && getClass() == obj.getClass() && this.f714a.equals(((g) obj).f714a);
        }

        public int hashCode() {
            return this.f714a.hashCode();
        }
    }

    /* JADX INFO: renamed from: B9.f$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class i extends h {

        /* JADX INFO: renamed from: d */
        private volatile C0203l f719d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public i(C0197f c0197f, Function0 function0) {
            super(c0197f, function0);
            if (c0197f == null) {
                m790a(0);
            }
            if (function0 == null) {
                m790a(1);
            }
            this.f719d = null;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m790a(int i10) {
            Object[] objArr = new Object[3];
            if (i10 != 1) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "computable";
            }
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValueWithPostCompute";
            objArr[2] = "<init>";
            throw new IllegalArgumentException(String.format("Argument for @NotNull parameter '%s' of %s.%s must not be null", objArr));
        }

        @Override // p022B9.C0197f.h
        /* JADX INFO: renamed from: b */
        protected final void mo788b(Object obj) {
            this.f719d = new C0203l(obj);
            try {
                mo780d(obj);
            } finally {
                this.f719d = null;
            }
        }

        /* JADX INFO: renamed from: d */
        protected abstract void mo780d(Object obj);

        @Override // p022B9.C0197f.h, kotlin.jvm.functions.Function0
        public Object invoke() {
            C0203l c0203l = this.f719d;
            return (c0203l == null || !c0203l.m807b()) ? super.invoke() : c0203l.m806a();
        }
    }

    /* JADX INFO: renamed from: B9.f$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class j extends h implements InterfaceC0200i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public j(C0197f c0197f, Function0 function0) {
            super(c0197f, function0);
            if (c0197f == null) {
                m791a(0);
            }
            if (function0 == null) {
                m791a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m791a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValue";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p022B9.C0197f.h, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                m791a(2);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: B9.f$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static abstract class k extends i implements InterfaceC0200i {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C0197f c0197f, Function0 function0) {
            super(c0197f, function0);
            if (c0197f == null) {
                m792a(0);
            }
            if (function0 == null) {
                m792a(1);
            }
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m792a(int i10) {
            String str = i10 != 2 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 2 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 != 2) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            }
            if (i10 != 2) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedNotNullLazyValueWithPostCompute";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 2) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 2) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p022B9.C0197f.i, p022B9.C0197f.h, kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke = super.invoke();
            if (objInvoke == null) {
                m792a(2);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: B9.f$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class l implements InterfaceC0199h {

        /* JADX INFO: renamed from: a */
        private final C0197f f720a;

        /* JADX INFO: renamed from: b */
        private final ConcurrentMap f721b;

        /* JADX INFO: renamed from: c */
        private final Function1 f722c;

        public l(C0197f c0197f, ConcurrentMap concurrentMap, Function1 function1) {
            if (c0197f == null) {
                m793b(0);
            }
            if (concurrentMap == null) {
                m793b(1);
            }
            if (function1 == null) {
                m793b(2);
            }
            this.f720a = c0197f;
            this.f721b = concurrentMap;
            this.f722c = function1;
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m793b(int i10) {
            String str = (i10 == 3 || i10 == 4) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 3 || i10 == 4) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 == 3 || i10 == 4) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 3) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 4) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunction";
            } else {
                objArr[1] = "raceCondition";
            }
            if (i10 != 3 && i10 != 4) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 3 && i10 != 4) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        private AssertionError m794c(Object obj, Object obj2) {
            return (AssertionError) C0197f.m763q(new AssertionError("Inconsistent key detected. " + n.COMPUTING + " is expected, was: " + obj2 + ", most probably race condition detected on input " + obj + " under " + this.f720a));
        }

        /* JADX INFO: renamed from: d */
        private AssertionError m795d(Object obj, Object obj2) {
            AssertionError assertionError = (AssertionError) C0197f.m763q(new AssertionError("Race condition detected on input " + obj + ". Old value is " + obj2 + " under " + this.f720a));
            if (assertionError == null) {
                m793b(4);
            }
            return assertionError;
        }

        /* JADX INFO: renamed from: f */
        private AssertionError m796f(Object obj, Throwable th) {
            return (AssertionError) C0197f.m763q(new AssertionError("Unable to remove " + obj + " under " + this.f720a, th));
        }

        /* JADX INFO: renamed from: e */
        protected o m797e(Object obj, boolean z10) {
            o oVarMo775p = this.f720a.mo775p("", obj);
            if (oVarMo775p == null) {
                m793b(3);
            }
            return oVarMo775p;
        }

        /* JADX WARN: Code duplicated, block: B:18:0x003e A[Catch: all -> 0x003b, PHI: r0
  0x003e: PHI (r0v6 java.lang.Object) = (r0v5 java.lang.Object), (r0v17 java.lang.Object) binds: [B:10:0x0020, B:12:0x002d] A[DONT_GENERATE, DONT_INLINE], TRY_ENTER, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:20:0x0042 A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:22:0x004d A[Catch: all -> 0x003b, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x0052 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:24:0x0054 A[Catch: all -> 0x003b, TRY_LEAVE, TryCatch #1 {all -> 0x003b, blocks: (B:9:0x0018, B:11:0x0022, B:13:0x002f, B:18:0x003e, B:20:0x0042, B:22:0x004d, B:24:0x0054, B:34:0x007f, B:37:0x008b, B:39:0x008f, B:40:0x0093, B:41:0x0094, B:42:0x0096, B:47:0x009f, B:49:0x00ad, B:50:0x00b1, B:51:0x00b2, B:52:0x00bc, B:54:0x00c2, B:55:0x00cc, B:57:0x00ce, B:58:0x00d2, B:44:0x0098, B:45:0x009c, B:36:0x0085, B:53:0x00bd, B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:63:0x0018, inners: #0, #2, #3 }] */
        /* JADX WARN: Code duplicated, block: B:26:0x0059  */
        /* JADX WARN: Code duplicated, block: B:29:0x0071  */
        /* JADX WARN: Code duplicated, block: B:31:0x0079 A[Catch: all -> 0x007e, TRY_ENTER, TryCatch #3 {all -> 0x007e, blocks: (B:27:0x005a, B:31:0x0079, B:32:0x007d), top: B:66:0x005a, outer: #1 }] */
        @Override // kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            AssertionError assertionErrorM795d;
            Object objInvoke;
            Object objPut;
            Object objM5900d;
            o oVarM797e;
            Object obj2 = this.f721b.get(obj);
            if (obj2 != null && obj2 != n.COMPUTING) {
                return AbstractC1570l.m5900d(obj2);
            }
            this.f720a.f705a.lock();
            try {
                Object obj3 = this.f721b.get(obj);
                n nVar = n.COMPUTING;
                if (obj3 == nVar) {
                    obj3 = n.RECURSION_WAS_DETECTED;
                    o oVarM797e2 = m797e(obj, true);
                    if (!oVarM797e2.m803c()) {
                        objM5900d = oVarM797e2.m802b();
                    } else if (obj3 == n.RECURSION_WAS_DETECTED) {
                        oVarM797e = m797e(obj, false);
                        if (!oVarM797e.m803c()) {
                            objM5900d = oVarM797e.m802b();
                        } else {
                            if (obj3 != null) {
                                assertionErrorM795d = null;
                                try {
                                    this.f721b.put(obj, nVar);
                                    objInvoke = this.f722c.invoke(obj);
                                    objPut = this.f721b.put(obj, AbstractC1570l.m5898b(objInvoke));
                                    if (objPut == nVar) {
                                        this.f720a.f705a.unlock();
                                        return objInvoke;
                                    }
                                    assertionErrorM795d = m795d(obj, objPut);
                                    throw assertionErrorM795d;
                                } catch (Throwable th) {
                                    if (AbstractC1561c.m5867a(th)) {
                                        try {
                                            Object objRemove = this.f721b.remove(obj);
                                            if (objRemove != n.COMPUTING) {
                                                throw m794c(obj, objRemove);
                                            }
                                            throw th;
                                        } catch (Throwable th2) {
                                            throw m796f(obj, th2);
                                        }
                                    }
                                    if (th != assertionErrorM795d) {
                                        Object objPut2 = this.f721b.put(obj, AbstractC1570l.m5899c(th));
                                        if (objPut2 != n.COMPUTING) {
                                            throw m795d(obj, objPut2);
                                        }
                                        throw this.f720a.f706b.mo784a(th);
                                    }
                                    try {
                                        this.f721b.remove(obj);
                                        throw this.f720a.f706b.mo784a(th);
                                    } catch (Throwable th3) {
                                        throw m796f(obj, th3);
                                    }
                                }
                                this.f720a.f705a.unlock();
                                throw th;
                            }
                            objM5900d = AbstractC1570l.m5900d(obj3);
                        }
                    } else {
                        if (obj3 != null) {
                            assertionErrorM795d = null;
                            this.f721b.put(obj, nVar);
                            objInvoke = this.f722c.invoke(obj);
                            objPut = this.f721b.put(obj, AbstractC1570l.m5898b(objInvoke));
                            if (objPut == nVar) {
                                this.f720a.f705a.unlock();
                                return objInvoke;
                            }
                            assertionErrorM795d = m795d(obj, objPut);
                            throw assertionErrorM795d;
                            this.f720a.f705a.unlock();
                            throw th;
                        }
                        objM5900d = AbstractC1570l.m5900d(obj3);
                    }
                } else if (obj3 == n.RECURSION_WAS_DETECTED) {
                    oVarM797e = m797e(obj, false);
                    if (!oVarM797e.m803c()) {
                        objM5900d = oVarM797e.m802b();
                    } else {
                        if (obj3 != null) {
                            assertionErrorM795d = null;
                            this.f721b.put(obj, nVar);
                            objInvoke = this.f722c.invoke(obj);
                            objPut = this.f721b.put(obj, AbstractC1570l.m5898b(objInvoke));
                            if (objPut == nVar) {
                                this.f720a.f705a.unlock();
                                return objInvoke;
                            }
                            assertionErrorM795d = m795d(obj, objPut);
                            throw assertionErrorM795d;
                            this.f720a.f705a.unlock();
                            throw th;
                        }
                        objM5900d = AbstractC1570l.m5900d(obj3);
                    }
                } else {
                    if (obj3 != null) {
                        assertionErrorM795d = null;
                        this.f721b.put(obj, nVar);
                        objInvoke = this.f722c.invoke(obj);
                        objPut = this.f721b.put(obj, AbstractC1570l.m5898b(objInvoke));
                        if (objPut == nVar) {
                            this.f720a.f705a.unlock();
                            return objInvoke;
                        }
                        assertionErrorM795d = m795d(obj, objPut);
                        throw assertionErrorM795d;
                        this.f720a.f705a.unlock();
                        throw th;
                    }
                    objM5900d = AbstractC1570l.m5900d(obj3);
                }
                this.f720a.f705a.unlock();
                return objM5900d;
            } catch (Throwable th4) {
                this.f720a.f705a.unlock();
                throw th4;
            }
        }

        @Override // p022B9.InterfaceC0199h
        /* JADX INFO: renamed from: o */
        public boolean mo798o(Object obj) {
            Object obj2 = this.f721b.get(obj);
            return (obj2 == null || obj2 == n.COMPUTING) ? false : true;
        }
    }

    /* JADX INFO: renamed from: B9.f$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class m extends l implements InterfaceC0198g {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public m(C0197f c0197f, ConcurrentMap concurrentMap, Function1 function1) {
            super(c0197f, concurrentMap, function1);
            if (c0197f == null) {
                m799b(0);
            }
            if (concurrentMap == null) {
                m799b(1);
            }
            if (function1 == null) {
                m799b(2);
            }
        }

        /* JADX INFO: renamed from: b */
        private static /* synthetic */ void m799b(int i10) {
            String str = i10 != 3 ? "Argument for @NotNull parameter '%s' of %s.%s must not be null" : "@NotNull method %s.%s must not return null";
            Object[] objArr = new Object[i10 != 3 ? 3 : 2];
            if (i10 == 1) {
                objArr[0] = "map";
            } else if (i10 == 2) {
                objArr[0] = "compute";
            } else if (i10 != 3) {
                objArr[0] = "storageManager";
            } else {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            }
            if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$MapBasedMemoizedFunctionToNotNull";
            } else {
                objArr[1] = "invoke";
            }
            if (i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 == 3) {
                throw new IllegalStateException(str2);
            }
        }

        @Override // p022B9.C0197f.l, kotlin.jvm.functions.Function1
        public Object invoke(Object obj) {
            Object objInvoke = super.invoke(obj);
            if (objInvoke == null) {
                m799b(3);
            }
            return objInvoke;
        }
    }

    /* JADX INFO: renamed from: B9.f$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private enum n {
        NOT_COMPUTED,
        COMPUTING,
        RECURSION_WAS_DETECTED
    }

    /* JADX INFO: renamed from: B9.f$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class o {

        /* JADX INFO: renamed from: a */
        private final Object f727a;

        /* JADX INFO: renamed from: b */
        private final boolean f728b;

        private o(Object obj, boolean z10) {
            this.f727a = obj;
            this.f728b = z10;
        }

        /* JADX INFO: renamed from: a */
        public static o m800a() {
            return new o(null, true);
        }

        /* JADX INFO: renamed from: d */
        public static o m801d(Object obj) {
            return new o(obj, false);
        }

        /* JADX INFO: renamed from: b */
        public Object m802b() {
            return this.f727a;
        }

        /* JADX INFO: renamed from: c */
        public boolean m803c() {
            return this.f728b;
        }

        public String toString() {
            return m803c() ? "FALL_THROUGH" : String.valueOf(this.f727a);
        }
    }

    /* synthetic */ C0197f(String str, f fVar, InterfaceC0202k interfaceC0202k, a aVar) {
        this(str, fVar, interfaceC0202k);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x0065  */
    /* JADX INFO: renamed from: j */
    private static /* synthetic */ void m759j(int i10) {
        String str = (i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
        Object[] objArr = new Object[(i10 == 10 || i10 == 13 || i10 == 20 || i10 == 37) ? 2 : 3];
        if (i10 == 1 || i10 == 3 || i10 == 5) {
            objArr[0] = "exceptionHandlingStrategy";
        } else if (i10 != 6) {
            switch (i10) {
                case 8:
                    objArr[0] = "exceptionHandlingStrategy";
                    break;
                case 9:
                case 11:
                case 14:
                case 16:
                case 19:
                case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
                    objArr[0] = "compute";
                    break;
                case 10:
                case 13:
                case 20:
                case 37:
                    objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
                    break;
                case 12:
                case 17:
                case 25:
                case 27:
                    objArr[0] = "onRecursiveCall";
                    break;
                case 15:
                case ConnectionResult.SERVICE_UPDATING /* 18 */:
                case 22:
                    objArr[0] = "map";
                    break;
                case ConnectionResult.API_DISABLED /* 23 */:
                case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
                case 26:
                case 28:
                case 30:
                case 31:
                case 32:
                case 34:
                    objArr[0] = "computable";
                    break;
                case 29:
                case 33:
                    objArr[0] = "postCompute";
                    break;
                case 35:
                    objArr[0] = "source";
                    break;
                case 36:
                    objArr[0] = "throwable";
                    break;
                default:
                    objArr[0] = "debugText";
                    break;
            }
        } else {
            objArr[0] = "lock";
        }
        if (i10 == 10 || i10 == 13) {
            objArr[1] = "createMemoizedFunction";
        } else if (i10 == 20) {
            objArr[1] = "createMemoizedFunctionWithNullableValues";
        } else if (i10 != 37) {
            objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager";
        } else {
            objArr[1] = "sanitizeStackTrace";
        }
        switch (i10) {
            case 4:
            case 5:
            case 6:
                objArr[2] = "<init>";
                break;
            case 7:
            case 8:
                objArr[2] = "replaceExceptionHandling";
                break;
            case 9:
            case 11:
            case 12:
            case 14:
            case 15:
            case 16:
            case 17:
            case ConnectionResult.SERVICE_UPDATING /* 18 */:
                objArr[2] = "createMemoizedFunction";
                break;
            case 10:
            case 13:
            case 20:
            case 37:
                break;
            case 19:
            case CommonStatusCodes.RECONNECTION_TIMED_OUT_DURING_UPDATE /* 21 */:
            case 22:
                objArr[2] = "createMemoizedFunctionWithNullableValues";
                break;
            case ConnectionResult.API_DISABLED /* 23 */:
            case ConnectionResult.API_DISABLED_FOR_CONNECTION /* 24 */:
            case 25:
                objArr[2] = "createLazyValue";
                break;
            case 26:
            case 27:
                objArr[2] = "createRecursionTolerantLazyValue";
                break;
            case 28:
            case 29:
                objArr[2] = "createLazyValueWithPostCompute";
                break;
            case 30:
                objArr[2] = "createNullableLazyValue";
                break;
            case 31:
                objArr[2] = "createRecursionTolerantNullableLazyValue";
                break;
            case 32:
            case 33:
                objArr[2] = "createNullableLazyValueWithPostCompute";
                break;
            case 34:
                objArr[2] = "compute";
                break;
            case 35:
                objArr[2] = "recursionDetectedDefault";
                break;
            case 36:
                objArr[2] = "sanitizeStackTrace";
                break;
            default:
                objArr[2] = "createWithExceptionHandling";
                break;
        }
        String str2 = String.format(str, objArr);
        if (i10 != 10 && i10 != 13 && i10 != 20 && i10 != 37) {
            throw new IllegalArgumentException(str2);
        }
        throw new IllegalStateException(str2);
    }

    /* JADX INFO: renamed from: m */
    private static ConcurrentMap m762m() {
        return new ConcurrentHashMap(3, 1.0f, 2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q */
    public static Throwable m763q(Throwable th) {
        if (th == null) {
            m759j(36);
        }
        StackTraceElement[] stackTrace = th.getStackTrace();
        int length = stackTrace.length;
        int i10 = 0;
        while (i10 < length) {
            if (!stackTrace[i10].getClassName().startsWith(f703d)) {
                List listSubList = Arrays.asList(stackTrace).subList(i10, length);
                th.setStackTrace((StackTraceElement[]) listSubList.toArray(new StackTraceElement[listSubList.size()]));
                return th;
            }
            i10++;
        }
        i10 = -1;
        List listSubList2 = Arrays.asList(stackTrace).subList(i10, length);
        th.setStackTrace((StackTraceElement[]) listSubList2.toArray(new StackTraceElement[listSubList2.size()]));
        return th;
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: a */
    public InterfaceC0193b mo764a() {
        return new e(this, m762m(), null);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: b */
    public InterfaceC0192a mo765b() {
        return new d(this, m762m(), null);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: c */
    public InterfaceC0200i mo766c(Function0 function0, Object obj) {
        if (function0 == null) {
            m759j(26);
        }
        if (obj == null) {
            m759j(27);
        }
        return new b(this, function0, obj);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: d */
    public InterfaceC0200i mo767d(Function0 function0) {
        if (function0 == null) {
            m759j(23);
        }
        return new j(this, function0);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: e */
    public Object mo768e(Function0 function0) {
        if (function0 == null) {
            m759j(34);
        }
        this.f705a.lock();
        try {
            Object objInvoke = function0.invoke();
            this.f705a.unlock();
            return objInvoke;
        } catch (Throwable th) {
            try {
                throw this.f706b.mo784a(th);
            } catch (Throwable th2) {
                this.f705a.unlock();
                throw th2;
            }
        }
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: f */
    public InterfaceC0201j mo769f(Function0 function0) {
        if (function0 == null) {
            m759j(30);
        }
        return new h(this, function0);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: g */
    public InterfaceC0200i mo770g(Function0 function0, Function1 function1, Function1 function2) {
        if (function0 == null) {
            m759j(28);
        }
        if (function2 == null) {
            m759j(29);
        }
        return new c(this, function0, function1, function2);
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: h */
    public InterfaceC0198g mo771h(Function1 function1) {
        if (function1 == null) {
            m759j(9);
        }
        InterfaceC0198g interfaceC0198gM773n = m773n(function1, m762m());
        if (interfaceC0198gM773n == null) {
            m759j(10);
        }
        return interfaceC0198gM773n;
    }

    @Override // p022B9.InterfaceC0205n
    /* JADX INFO: renamed from: i */
    public InterfaceC0199h mo772i(Function1 function1) {
        if (function1 == null) {
            m759j(19);
        }
        InterfaceC0199h interfaceC0199hM774o = m774o(function1, m762m());
        if (interfaceC0199hM774o == null) {
            m759j(20);
        }
        return interfaceC0199hM774o;
    }

    /* JADX INFO: renamed from: n */
    public InterfaceC0198g m773n(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            m759j(14);
        }
        if (concurrentMap == null) {
            m759j(15);
        }
        return new m(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: o */
    public InterfaceC0199h m774o(Function1 function1, ConcurrentMap concurrentMap) {
        if (function1 == null) {
            m759j(21);
        }
        if (concurrentMap == null) {
            m759j(22);
        }
        return new l(this, concurrentMap, function1);
    }

    /* JADX INFO: renamed from: p */
    protected o mo775p(String str, Object obj) {
        String str2;
        if (str == null) {
            m759j(35);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Recursion detected ");
        sb2.append(str);
        if (obj == null) {
            str2 = "";
        } else {
            str2 = "on input: " + obj;
        }
        sb2.append(str2);
        sb2.append(" under ");
        sb2.append(this);
        throw ((AssertionError) m763q(new AssertionError(sb2.toString())));
    }

    public String toString() {
        return getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + " (" + this.f707c + ")";
    }

    private C0197f(String str, f fVar, InterfaceC0202k interfaceC0202k) {
        if (str == null) {
            m759j(4);
        }
        if (fVar == null) {
            m759j(5);
        }
        if (interfaceC0202k == null) {
            m759j(6);
        }
        this.f705a = interfaceC0202k;
        this.f706b = fVar;
        this.f707c = str;
    }

    public C0197f(String str) {
        this(str, (Runnable) null, (Function1) null);
    }

    public C0197f(String str, Runnable runnable, Function1 function1) {
        this(str, f.f713a, InterfaceC0202k.f729a.m805a(runnable, function1));
    }

    /* JADX INFO: renamed from: B9.f$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class h implements InterfaceC0201j {

        /* JADX INFO: renamed from: a */
        private final C0197f f716a;

        /* JADX INFO: renamed from: b */
        private final Function0 f717b;

        /* JADX INFO: renamed from: c */
        private volatile Object f718c;

        public h(C0197f c0197f, Function0 function0) {
            if (c0197f == null) {
                m787a(0);
            }
            if (function0 == null) {
                m787a(1);
            }
            this.f718c = n.NOT_COMPUTED;
            this.f716a = c0197f;
            this.f717b = function0;
        }

        /* JADX INFO: renamed from: a */
        private static /* synthetic */ void m787a(int i10) {
            String str = (i10 == 2 || i10 == 3) ? "@NotNull method %s.%s must not return null" : "Argument for @NotNull parameter '%s' of %s.%s must not be null";
            Object[] objArr = new Object[(i10 == 2 || i10 == 3) ? 2 : 3];
            if (i10 == 1) {
                objArr[0] = "computable";
            } else if (i10 == 2 || i10 == 3) {
                objArr[0] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[0] = "storageManager";
            }
            if (i10 == 2) {
                objArr[1] = "recursionDetected";
            } else if (i10 != 3) {
                objArr[1] = "kotlin/reflect/jvm/internal/impl/storage/LockBasedStorageManager$LockBasedLazyValue";
            } else {
                objArr[1] = "renderDebugInformation";
            }
            if (i10 != 2 && i10 != 3) {
                objArr[2] = "<init>";
            }
            String str2 = String.format(str, objArr);
            if (i10 != 2 && i10 != 3) {
                throw new IllegalArgumentException(str2);
            }
            throw new IllegalStateException(str2);
        }

        /* JADX INFO: renamed from: c */
        protected o mo778c(boolean z10) {
            o oVarMo775p = this.f716a.mo775p("in a lazy value", null);
            if (oVarMo775p == null) {
                m787a(2);
            }
            return oVarMo775p;
        }

        /* JADX INFO: renamed from: h */
        public boolean m789h() {
            return (this.f718c == n.NOT_COMPUTED || this.f718c == n.COMPUTING) ? false : true;
        }

        /* JADX WARN: Code duplicated, block: B:19:0x003e A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:21:0x0042 A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:23:0x004d A[Catch: all -> 0x0024, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        /* JADX WARN: Code duplicated, block: B:24:0x0052 A[Catch: all -> 0x0024, TRY_LEAVE, TryCatch #1 {all -> 0x0024, blocks: (B:7:0x0012, B:9:0x0018, B:14:0x0026, B:16:0x002a, B:18:0x0039, B:19:0x003e, B:21:0x0042, B:23:0x004d, B:24:0x0052, B:28:0x0061, B:30:0x0067, B:32:0x006d, B:33:0x0073, B:34:0x007d, B:35:0x007e, B:36:0x0084, B:25:0x0054), top: B:41:0x0012, inners: #0 }] */
        @Override // kotlin.jvm.functions.Function0
        public Object invoke() {
            Object objInvoke;
            o oVarMo778c;
            Object obj = this.f718c;
            if (!(obj instanceof n)) {
                return AbstractC1570l.m5902f(obj);
            }
            this.f716a.f705a.lock();
            try {
                Object obj2 = this.f718c;
                if (obj2 instanceof n) {
                    n nVar = n.COMPUTING;
                    if (obj2 == nVar) {
                        this.f718c = n.RECURSION_WAS_DETECTED;
                        o oVarMo778c2 = mo778c(true);
                        if (!oVarMo778c2.m803c()) {
                            objInvoke = oVarMo778c2.m802b();
                        } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                            oVarMo778c = mo778c(false);
                            if (oVarMo778c.m803c()) {
                                this.f718c = nVar;
                                try {
                                    objInvoke = this.f717b.invoke();
                                    mo788b(objInvoke);
                                    this.f718c = objInvoke;
                                } catch (Throwable th) {
                                    if (AbstractC1561c.m5867a(th)) {
                                        this.f718c = n.NOT_COMPUTED;
                                        throw th;
                                    }
                                    if (this.f718c == n.COMPUTING) {
                                        this.f718c = AbstractC1570l.m5899c(th);
                                    }
                                    throw this.f716a.f706b.mo784a(th);
                                }
                            } else {
                                objInvoke = oVarMo778c.m802b();
                            }
                        } else {
                            this.f718c = nVar;
                            objInvoke = this.f717b.invoke();
                            mo788b(objInvoke);
                            this.f718c = objInvoke;
                        }
                    } else if (obj2 == n.RECURSION_WAS_DETECTED) {
                        oVarMo778c = mo778c(false);
                        if (oVarMo778c.m803c()) {
                            objInvoke = oVarMo778c.m802b();
                        } else {
                            this.f718c = nVar;
                            objInvoke = this.f717b.invoke();
                            mo788b(objInvoke);
                            this.f718c = objInvoke;
                        }
                    } else {
                        this.f718c = nVar;
                        objInvoke = this.f717b.invoke();
                        mo788b(objInvoke);
                        this.f718c = objInvoke;
                    }
                } else {
                    objInvoke = AbstractC1570l.m5902f(obj2);
                }
                this.f716a.f705a.unlock();
                return objInvoke;
            } catch (Throwable th2) {
                this.f716a.f705a.unlock();
                throw th2;
            }
        }

        /* JADX INFO: renamed from: b */
        protected void mo788b(Object obj) {
        }
    }
}
