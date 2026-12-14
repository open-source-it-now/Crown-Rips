package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC5446i;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import p546s5.AbstractC8979h;
import p546s5.AbstractC8985n;
import p546s5.InterfaceC8976e;
import p620y5.AbstractC9392a;
import p620y5.AbstractC9393b;

/* JADX INFO: renamed from: com.google.common.util.concurrent.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5502y extends AbstractC5464A {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.y$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final Future f21821a;

        /* JADX INFO: renamed from: b */
        final InterfaceC5500w f21822b;

        a(Future future, InterfaceC5500w interfaceC5500w) {
            this.f21821a = future;
            this.f21822b = interfaceC5500w;
        }

        @Override // java.lang.Runnable
        public void run() {
            Throwable thM40029a;
            Object obj = this.f21821a;
            if ((obj instanceof AbstractC9392a) && (thM40029a = AbstractC9393b.m40029a((AbstractC9392a) obj)) != null) {
                this.f21822b.onFailure(thM40029a);
                return;
            }
            try {
                this.f21822b.onSuccess(AbstractC5502y.m24177d(this.f21821a));
            } catch (Error | RuntimeException e10) {
                this.f21822b.onFailure(e10);
            } catch (ExecutionException e11) {
                this.f21822b.onFailure(e11.getCause());
            }
        }

        public String toString() {
            return AbstractC8979h.m38479a(this).m38483c(this.f21822b).toString();
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.y$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        private final boolean f21823a;

        /* JADX INFO: renamed from: b */
        private final AbstractC5446i f21824b;

        /* synthetic */ b(boolean z10, AbstractC5446i abstractC5446i, AbstractRunnableC5501x abstractRunnableC5501x) {
            this(z10, abstractC5446i);
        }

        /* JADX INFO: renamed from: a */
        public ListenableFuture m24189a(Callable callable, Executor executor) {
            return new C5491n(this.f21824b, this.f21823a, executor, callable);
        }

        /* JADX INFO: renamed from: b */
        public ListenableFuture m24190b(InterfaceC5487j interfaceC5487j, Executor executor) {
            return new C5491n(this.f21824b, this.f21823a, executor, interfaceC5487j);
        }

        private b(boolean z10, AbstractC5446i abstractC5446i) {
            this.f21823a = z10;
            this.f21824b = abstractC5446i;
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.y$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends AbstractC5479b.j implements Runnable {

        /* JADX INFO: renamed from: a */
        private ListenableFuture f21825a;

        c(ListenableFuture listenableFuture) {
            this.f21825a = listenableFuture;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b
        protected void afterDone() {
            this.f21825a = null;
        }

        @Override // com.google.common.util.concurrent.AbstractC5479b
        protected String pendingToString() {
            ListenableFuture listenableFuture = this.f21825a;
            if (listenableFuture == null) {
                return null;
            }
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 11);
            sb2.append("delegate=[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }

        @Override // java.lang.Runnable
        public void run() {
            ListenableFuture listenableFuture = this.f21825a;
            if (listenableFuture != null) {
                setFuture(listenableFuture);
            }
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m24174a(ListenableFuture listenableFuture, InterfaceC5500w interfaceC5500w, Executor executor) {
        AbstractC8985n.m38504j(interfaceC5500w);
        listenableFuture.addListener(new a(listenableFuture, interfaceC5500w), executor);
    }

    /* JADX INFO: renamed from: b */
    public static ListenableFuture m24175b(ListenableFuture listenableFuture, Class cls, InterfaceC8976e interfaceC8976e, Executor executor) {
        return AbstractRunnableC5478a.m24089s(listenableFuture, cls, interfaceC8976e, executor);
    }

    /* JADX INFO: renamed from: c */
    public static ListenableFuture m24176c(ListenableFuture listenableFuture, Class cls, InterfaceC5488k interfaceC5488k, Executor executor) {
        return AbstractRunnableC5478a.m24088r(listenableFuture, cls, interfaceC5488k, executor);
    }

    /* JADX INFO: renamed from: d */
    public static Object m24177d(Future future) {
        AbstractC8985n.m38513s(future.isDone(), "Future was expected to be done: %s", future);
        return AbstractC5477N.m24087a(future);
    }

    /* JADX INFO: renamed from: e */
    public static ListenableFuture m24178e() {
        C5465B.a aVar = C5465B.a.f21711a;
        return aVar != null ? aVar : new C5465B.a();
    }

    /* JADX INFO: renamed from: f */
    public static ListenableFuture m24179f(Throwable th) {
        AbstractC8985n.m38504j(th);
        return new C5465B.b(th);
    }

    /* JADX INFO: renamed from: g */
    public static ListenableFuture m24180g(Object obj) {
        return obj == null ? C5465B.f21708b : new C5465B(obj);
    }

    /* JADX INFO: renamed from: h */
    public static ListenableFuture m24181h() {
        return C5465B.f21708b;
    }

    /* JADX INFO: renamed from: i */
    public static ListenableFuture m24182i(ListenableFuture listenableFuture) {
        if (listenableFuture.isDone()) {
            return listenableFuture;
        }
        c cVar = new c(listenableFuture);
        listenableFuture.addListener(cVar, AbstractC5470G.m24063a());
        return cVar;
    }

    /* JADX INFO: renamed from: j */
    public static ListenableFuture m24183j(Callable callable, Executor executor) {
        RunnableFutureC5476M runnableFutureC5476MM24084t = RunnableFutureC5476M.m24084t(callable);
        executor.execute(runnableFutureC5476MM24084t);
        return runnableFutureC5476MM24084t;
    }

    /* JADX INFO: renamed from: k */
    public static ListenableFuture m24184k(InterfaceC5487j interfaceC5487j, Executor executor) {
        RunnableFutureC5476M runnableFutureC5476MM24082r = RunnableFutureC5476M.m24082r(interfaceC5487j);
        executor.execute(runnableFutureC5476MM24082r);
        return runnableFutureC5476MM24082r;
    }

    /* JADX INFO: renamed from: l */
    public static ListenableFuture m24185l(ListenableFuture listenableFuture, InterfaceC8976e interfaceC8976e, Executor executor) {
        return AbstractRunnableC5482e.m24122s(listenableFuture, interfaceC8976e, executor);
    }

    /* JADX INFO: renamed from: m */
    public static ListenableFuture m24186m(ListenableFuture listenableFuture, InterfaceC5488k interfaceC5488k, Executor executor) {
        return AbstractRunnableC5482e.m24121r(listenableFuture, interfaceC5488k, executor);
    }

    /* JADX INFO: renamed from: n */
    public static b m24187n(Iterable iterable) {
        return new b(false, AbstractC5446i.m23930s(iterable), null);
    }

    /* JADX INFO: renamed from: o */
    public static b m24188o(Iterable iterable) {
        return new b(true, AbstractC5446i.m23930s(iterable), null);
    }
}
