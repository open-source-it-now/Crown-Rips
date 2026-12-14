package p512p8;

import kotlin.coroutines.C7991e;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.AbstractC7992a;
import kotlin.coroutines.jvm.internal.AbstractC7995d;
import kotlin.coroutines.jvm.internal.AbstractC7999h;
import kotlin.coroutines.jvm.internal.AbstractC8001j;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.C8015K;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p497o8.InterfaceC8486c;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: p8.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C8639c {

    /* JADX INFO: renamed from: p8.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a extends AbstractC8001j {

        /* JADX INFO: renamed from: a */
        private int f32478a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function2 f32479b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f32480c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC8486c interfaceC8486c, Function2 function2, Object obj) {
            super(interfaceC8486c);
            this.f32479b = function2;
            this.f32480c = obj;
            Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f32478a;
            if (i10 == 0) {
                this.f32478a = 1;
                AbstractC8209n.m35242b(obj);
                Intrinsics.m34620e(this.f32479b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) C8015K.m34641f(this.f32479b, 2)).invoke(this.f32480c, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f32478a = 2;
            AbstractC8209n.m35242b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: p8.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b extends AbstractC7995d {

        /* JADX INFO: renamed from: a */
        private int f32481a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ Function2 f32482b;

        /* JADX INFO: renamed from: c */
        final /* synthetic */ Object f32483c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC8486c interfaceC8486c, CoroutineContext coroutineContext, Function2 function2, Object obj) {
            super(interfaceC8486c, coroutineContext);
            this.f32482b = function2;
            this.f32483c = obj;
            Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        protected Object invokeSuspend(Object obj) {
            int i10 = this.f32481a;
            if (i10 == 0) {
                this.f32481a = 1;
                AbstractC8209n.m35242b(obj);
                Intrinsics.m34620e(this.f32482b, "null cannot be cast to non-null type kotlin.Function2<R of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted, kotlin.coroutines.Continuation<T of kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt.createCoroutineUnintercepted>, kotlin.Any?>");
                return ((Function2) C8015K.m34641f(this.f32482b, 2)).invoke(this.f32483c, this);
            }
            if (i10 != 1) {
                throw new IllegalStateException("This coroutine had already completed");
            }
            this.f32481a = 2;
            AbstractC8209n.m35242b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: p8.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class c extends AbstractC8001j {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(InterfaceC8486c interfaceC8486c) {
            super(interfaceC8486c);
            Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        protected Object invokeSuspend(Object obj) {
            AbstractC8209n.m35242b(obj);
            return obj;
        }
    }

    /* JADX INFO: renamed from: p8.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class d extends AbstractC7995d {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(InterfaceC8486c interfaceC8486c, CoroutineContext coroutineContext) {
            super(interfaceC8486c, coroutineContext);
            Intrinsics.m34620e(interfaceC8486c, "null cannot be cast to non-null type kotlin.coroutines.Continuation<kotlin.Any?>");
        }

        @Override // kotlin.coroutines.jvm.internal.AbstractC7992a
        protected Object invokeSuspend(Object obj) {
            AbstractC8209n.m35242b(obj);
            return obj;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: a */
    public static InterfaceC8486c m37192a(Function2 function2, Object obj, InterfaceC8486c completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        InterfaceC8486c interfaceC8486cM34591a = AbstractC7999h.m34591a(completion);
        if (function2 instanceof AbstractC7992a) {
            return ((AbstractC7992a) function2).create(obj, interfaceC8486cM34591a);
        }
        CoroutineContext context = interfaceC8486cM34591a.getContext();
        return context == C7991e.f30709a ? new a(interfaceC8486cM34591a, function2, obj) : new b(interfaceC8486cM34591a, context, function2, obj);
    }

    /* JADX INFO: renamed from: b */
    private static final InterfaceC8486c m37193b(InterfaceC8486c interfaceC8486c) {
        CoroutineContext context = interfaceC8486c.getContext();
        return context == C7991e.f30709a ? new c(interfaceC8486c) : new d(interfaceC8486c, context);
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC8486c m37194c(InterfaceC8486c interfaceC8486c) {
        InterfaceC8486c interfaceC8486cIntercepted;
        Intrinsics.checkNotNullParameter(interfaceC8486c, "<this>");
        AbstractC7995d abstractC7995d = interfaceC8486c instanceof AbstractC7995d ? (AbstractC7995d) interfaceC8486c : null;
        return (abstractC7995d == null || (interfaceC8486cIntercepted = abstractC7995d.intercepted()) == null) ? interfaceC8486c : interfaceC8486cIntercepted;
    }

    /* JADX INFO: renamed from: d */
    public static Object m37195d(Function2 function2, Object obj, InterfaceC8486c completion) {
        Intrinsics.checkNotNullParameter(function2, "<this>");
        Intrinsics.checkNotNullParameter(completion, "completion");
        return ((Function2) C8015K.m34641f(function2, 2)).invoke(obj, m37193b(AbstractC7999h.m34591a(completion)));
    }
}
