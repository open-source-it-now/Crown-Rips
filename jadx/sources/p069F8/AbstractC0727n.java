package p069F8;

import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.Comparator;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p213R8.AbstractC2182f;
import p436j9.AbstractC7798d;
import p485n8.AbstractC8343a;

/* JADX INFO: renamed from: F8.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0727n {

    /* JADX INFO: renamed from: F8.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0727n {

        /* JADX INFO: renamed from: a */
        private final Class f2344a;

        /* JADX INFO: renamed from: b */
        private final List f2345b;

        /* JADX INFO: renamed from: F8.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static final class C9521a implements Comparator {
            @Override // java.util.Comparator
            public final int compare(Object obj, Object obj2) {
                return AbstractC8343a.m35919a(((Method) obj).getName(), ((Method) obj2).getName());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Class jClass) {
            super(null);
            Intrinsics.checkNotNullParameter(jClass, "jClass");
            this.f2344a = jClass;
            Method[] declaredMethods = jClass.getDeclaredMethods();
            Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
            this.f2345b = AbstractC7967j.m34507w0(declaredMethods, new C9521a());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final CharSequence m2932c(Method method) {
            Class<?> returnType = method.getReturnType();
            Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
            return AbstractC2182f.m8277f(returnType);
        }

        @Override // p069F8.AbstractC0727n
        /* JADX INFO: renamed from: a */
        public String mo2930a() {
            return CollectionsKt.m34297s0(this.f2345b, "", "<init>(", ")V", 0, null, C0725m.f2341a, 24, null);
        }

        /* JADX INFO: renamed from: d */
        public final List m2933d() {
            return this.f2345b;
        }
    }

    /* JADX INFO: renamed from: F8.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0727n {

        /* JADX INFO: renamed from: a */
        private final Constructor f2346a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Constructor constructor) {
            super(null);
            Intrinsics.checkNotNullParameter(constructor, "constructor");
            this.f2346a = constructor;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: c */
        public static final CharSequence m2935c(Class cls) {
            Intrinsics.m34619d(cls);
            return AbstractC2182f.m8277f(cls);
        }

        @Override // p069F8.AbstractC0727n
        /* JADX INFO: renamed from: a */
        public String mo2930a() {
            Class<?>[] parameterTypes = this.f2346a.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            return AbstractC7967j.m34497m0(parameterTypes, "", "<init>(", ")V", 0, null, C0729o.f2353a, 24, null);
        }

        /* JADX INFO: renamed from: d */
        public final Constructor m2936d() {
            return this.f2346a;
        }
    }

    /* JADX INFO: renamed from: F8.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC0727n {

        /* JADX INFO: renamed from: a */
        private final Method f2347a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Method method) {
            super(null);
            Intrinsics.checkNotNullParameter(method, "method");
            this.f2347a = method;
        }

        @Override // p069F8.AbstractC0727n
        /* JADX INFO: renamed from: a */
        public String mo2930a() {
            return AbstractC0713h1.m2869d(this.f2347a);
        }

        /* JADX INFO: renamed from: b */
        public final Method m2937b() {
            return this.f2347a;
        }
    }

    /* JADX INFO: renamed from: F8.n$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC0727n {

        /* JADX INFO: renamed from: a */
        private final AbstractC7798d.b f2348a;

        /* JADX INFO: renamed from: b */
        private final String f2349b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(AbstractC7798d.b signature) {
            super(null);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f2348a = signature;
            this.f2349b = signature.mo33908a();
        }

        @Override // p069F8.AbstractC0727n
        /* JADX INFO: renamed from: a */
        public String mo2930a() {
            return this.f2349b;
        }

        /* JADX INFO: renamed from: b */
        public final String m2938b() {
            return this.f2348a.m33915d();
        }
    }

    /* JADX INFO: renamed from: F8.n$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class e extends AbstractC0727n {

        /* JADX INFO: renamed from: a */
        private final AbstractC7798d.b f2350a;

        /* JADX INFO: renamed from: b */
        private final String f2351b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(AbstractC7798d.b signature) {
            super(null);
            Intrinsics.checkNotNullParameter(signature, "signature");
            this.f2350a = signature;
            this.f2351b = signature.mo33908a();
        }

        @Override // p069F8.AbstractC0727n
        /* JADX INFO: renamed from: a */
        public String mo2930a() {
            return this.f2351b;
        }

        /* JADX INFO: renamed from: b */
        public final String m2939b() {
            return this.f2350a.m33915d();
        }

        /* JADX INFO: renamed from: c */
        public final String m2940c() {
            return this.f2350a.m33916e();
        }
    }

    public /* synthetic */ AbstractC0727n(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    /* JADX INFO: renamed from: a */
    public abstract String mo2930a();

    private AbstractC0727n() {
    }
}
