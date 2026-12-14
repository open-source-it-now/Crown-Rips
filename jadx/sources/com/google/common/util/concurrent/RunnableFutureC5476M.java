package com.google.common.util.concurrent;

import java.util.concurrent.Callable;
import java.util.concurrent.Executors;
import java.util.concurrent.RunnableFuture;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
class RunnableFutureC5476M extends AbstractC5496s.a implements RunnableFuture {

    /* JADX INFO: renamed from: a */
    private volatile AbstractRunnableC5466C f21735a;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.M$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends AbstractRunnableC5466C {

        /* JADX INFO: renamed from: c */
        private final InterfaceC5487j f21736c;

        a(InterfaceC5487j interfaceC5487j) {
            this.f21736c = (InterfaceC5487j) AbstractC8985n.m38504j(interfaceC5487j);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: a */
        void mo24055a(Throwable th) {
            RunnableFutureC5476M.this.setException(th);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: d */
        final boolean mo24058d() {
            return RunnableFutureC5476M.this.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: f */
        String mo24060f() {
            return this.f21736c.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
        public void mo24056b(ListenableFuture listenableFuture) {
            RunnableFutureC5476M.this.setFuture(listenableFuture);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo24059e() {
            return (ListenableFuture) AbstractC8985n.m38506l(this.f21736c.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f21736c);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.M$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends AbstractRunnableC5466C {

        /* JADX INFO: renamed from: c */
        private final Callable f21738c;

        b(Callable callable) {
            this.f21738c = (Callable) AbstractC8985n.m38504j(callable);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: a */
        void mo24055a(Throwable th) {
            RunnableFutureC5476M.this.setException(th);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: b */
        void mo24056b(Object obj) {
            RunnableFutureC5476M.this.set(obj);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: d */
        final boolean mo24058d() {
            return RunnableFutureC5476M.this.isDone();
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: e */
        Object mo24059e() {
            return this.f21738c.call();
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: f */
        String mo24060f() {
            return this.f21738c.toString();
        }
    }

    RunnableFutureC5476M(Callable callable) {
        this.f21735a = new b(callable);
    }

    /* JADX INFO: renamed from: r */
    static RunnableFutureC5476M m24082r(InterfaceC5487j interfaceC5487j) {
        return new RunnableFutureC5476M(interfaceC5487j);
    }

    /* JADX INFO: renamed from: s */
    static RunnableFutureC5476M m24083s(Runnable runnable, Object obj) {
        return new RunnableFutureC5476M(Executors.callable(runnable, obj));
    }

    /* JADX INFO: renamed from: t */
    static RunnableFutureC5476M m24084t(Callable callable) {
        return new RunnableFutureC5476M(callable);
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected void afterDone() {
        AbstractRunnableC5466C abstractRunnableC5466C;
        super.afterDone();
        if (wasInterrupted() && (abstractRunnableC5466C = this.f21735a) != null) {
            abstractRunnableC5466C.m24057c();
        }
        this.f21735a = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected String pendingToString() {
        AbstractRunnableC5466C abstractRunnableC5466C = this.f21735a;
        if (abstractRunnableC5466C == null) {
            return super.pendingToString();
        }
        String strValueOf = String.valueOf(abstractRunnableC5466C);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
        sb2.append("task=[");
        sb2.append(strValueOf);
        sb2.append("]");
        return sb2.toString();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        AbstractRunnableC5466C abstractRunnableC5466C = this.f21735a;
        if (abstractRunnableC5466C != null) {
            abstractRunnableC5466C.run();
        }
        this.f21735a = null;
    }

    RunnableFutureC5476M(InterfaceC5487j interfaceC5487j) {
        this.f21735a = new a(interfaceC5487j);
    }
}
