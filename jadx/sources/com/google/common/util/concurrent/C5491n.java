package com.google.common.util.concurrent;

import com.google.common.collect.AbstractC5445h;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import p546s5.AbstractC8985n;

/* JADX INFO: renamed from: com.google.common.util.concurrent.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C5491n extends AbstractC5485h {

    /* JADX INFO: renamed from: o */
    private c f21790o;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class a extends c {

        /* JADX INFO: renamed from: e */
        private final InterfaceC5487j f21791e;

        a(InterfaceC5487j interfaceC5487j, Executor executor) {
            super(executor);
            this.f21791e = (InterfaceC5487j) AbstractC8985n.m38504j(interfaceC5487j);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: f */
        String mo24060f() {
            return this.f21791e.toString();
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo24059e() {
            return (ListenableFuture) AbstractC8985n.m38506l(this.f21791e.call(), "AsyncCallable.call returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", this.f21791e);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.C5491n.c
        /* JADX INFO: renamed from: k, reason: merged with bridge method [inline-methods] */
        public void mo24153i(ListenableFuture listenableFuture) {
            C5491n.this.setFuture(listenableFuture);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.n$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private final class b extends c {

        /* JADX INFO: renamed from: e */
        private final Callable f21793e;

        b(Callable callable, Executor executor) {
            super(executor);
            this.f21793e = (Callable) AbstractC8985n.m38504j(callable);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: e */
        Object mo24059e() {
            return this.f21793e.call();
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: f */
        String mo24060f() {
            return this.f21793e.toString();
        }

        @Override // com.google.common.util.concurrent.C5491n.c
        /* JADX INFO: renamed from: i */
        void mo24153i(Object obj) {
            C5491n.this.set(obj);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.n$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private abstract class c extends AbstractRunnableC5466C {

        /* JADX INFO: renamed from: c */
        private final Executor f21795c;

        c(Executor executor) {
            this.f21795c = (Executor) AbstractC8985n.m38504j(executor);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: a */
        final void mo24055a(Throwable th) {
            C5491n.this.f21790o = null;
            if (th instanceof ExecutionException) {
                C5491n.this.setException(((ExecutionException) th).getCause());
            } else if (th instanceof CancellationException) {
                C5491n.this.cancel(false);
            } else {
                C5491n.this.setException(th);
            }
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: b */
        final void mo24056b(Object obj) {
            C5491n.this.f21790o = null;
            mo24153i(obj);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5466C
        /* JADX INFO: renamed from: d */
        final boolean mo24058d() {
            return C5491n.this.isDone();
        }

        /* JADX INFO: renamed from: h */
        final void m24156h() {
            try {
                this.f21795c.execute(this);
            } catch (RejectedExecutionException e10) {
                C5491n.this.setException(e10);
            }
        }

        /* JADX INFO: renamed from: i */
        abstract void mo24153i(Object obj);
    }

    C5491n(AbstractC5445h abstractC5445h, boolean z10, Executor executor, InterfaceC5487j interfaceC5487j) {
        super(abstractC5445h, z10, false);
        this.f21790o = new a(interfaceC5487j, executor);
        m24137C();
    }

    @Override // com.google.common.util.concurrent.AbstractC5485h
    /* JADX INFO: renamed from: A */
    void mo24136A() {
        c cVar = this.f21790o;
        if (cVar != null) {
            cVar.m24156h();
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC5485h
    /* JADX INFO: renamed from: F */
    void mo24138F(AbstractC5485h.a aVar) {
        super.mo24138F(aVar);
        if (aVar == AbstractC5485h.a.OUTPUT_FUTURE_DONE) {
            this.f21790o = null;
        }
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected void interruptTask() {
        c cVar = this.f21790o;
        if (cVar != null) {
            cVar.m24057c();
        }
    }

    C5491n(AbstractC5445h abstractC5445h, boolean z10, Executor executor, Callable callable) {
        super(abstractC5445h, z10, false);
        this.f21790o = new b(callable, executor);
        m24137C();
    }

    @Override // com.google.common.util.concurrent.AbstractC5485h
    /* JADX INFO: renamed from: x */
    void mo24140x(int i10, Object obj) {
    }
}
