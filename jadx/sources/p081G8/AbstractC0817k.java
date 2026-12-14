package p081G8;

import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import kotlin.collections.AbstractC7967j;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: G8.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0817k implements InterfaceC0814h {

    /* JADX INFO: renamed from: a */
    private final Method f2686a;

    /* JADX INFO: renamed from: b */
    private final List f2687b;

    /* JADX INFO: renamed from: c */
    private final Type f2688c;

    /* JADX INFO: renamed from: G8.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC0817k implements InterfaceC0813g {

        /* JADX INFO: renamed from: d */
        private final Object f2689d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Method unboxMethod, Object obj) {
            super(unboxMethod, CollectionsKt.m34527m(), null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
            this.f2689d = obj;
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            m3242e(args);
            return m3241d(this.f2689d, args);
        }
    }

    /* JADX INFO: renamed from: G8.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC0817k {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Method unboxMethod) {
            super(unboxMethod, CollectionsKt.m34519e(unboxMethod.getDeclaringClass()), null);
            Intrinsics.checkNotNullParameter(unboxMethod, "unboxMethod");
        }

        @Override // p081G8.InterfaceC0814h
        public Object call(Object[] args) {
            Intrinsics.checkNotNullParameter(args, "args");
            m3242e(args);
            Object obj = args[0];
            AbstractC0815i.d dVar = AbstractC0815i.f2671e;
            return m3241d(obj, args.length <= 1 ? new Object[0] : AbstractC7967j.m34417m(args, 1, args.length));
        }
    }

    public /* synthetic */ AbstractC0817k(Method method, List list, DefaultConstructorMarker defaultConstructorMarker) {
        this(method, list);
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: a */
    public final List mo3206a() {
        return this.f2687b;
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: c */
    public boolean mo3208c() {
        return InterfaceC0814h.a.m3231b(this);
    }

    /* JADX INFO: renamed from: d */
    protected final Object m3241d(Object obj, Object[] args) {
        Intrinsics.checkNotNullParameter(args, "args");
        return this.f2686a.invoke(obj, Arrays.copyOf(args, args.length));
    }

    /* JADX INFO: renamed from: e */
    public void m3242e(Object[] objArr) {
        InterfaceC0814h.a.m3230a(this, objArr);
    }

    @Override // p081G8.InterfaceC0814h
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public final Method mo3207b() {
        return null;
    }

    @Override // p081G8.InterfaceC0814h
    public final Type getReturnType() {
        return this.f2688c;
    }

    private AbstractC0817k(Method method, List list) {
        this.f2686a = method;
        this.f2687b = list;
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        this.f2688c = returnType;
    }
}
