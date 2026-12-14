package io.sentry.transport;

import io.sentry.AbstractC7487l;
import io.sentry.AbstractC7523o2;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7529p2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p012B.AbstractC0095f;

/* JADX INFO: renamed from: io.sentry.transport.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7658v extends ThreadPoolExecutor implements AutoCloseable {

    /* JADX INFO: renamed from: f */
    private static final long f29807f = AbstractC7487l.m32412i(2000);

    /* JADX INFO: renamed from: a */
    private final int f29808a;

    /* JADX INFO: renamed from: b */
    private AbstractC7523o2 f29809b;

    /* JADX INFO: renamed from: c */
    private final ILogger f29810c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7529p2 f29811d;

    /* JADX INFO: renamed from: e */
    private final C7635A f29812e;

    /* JADX INFO: renamed from: io.sentry.transport.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class a implements Future {
        a() {
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            return true;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            throw new CancellationException();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return true;
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            throw new CancellationException();
        }
    }

    public C7658v(int i10, int i11, ThreadFactory threadFactory, RejectedExecutionHandler rejectedExecutionHandler, ILogger iLogger, InterfaceC7529p2 interfaceC7529p2) {
        super(i10, i10, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), threadFactory, rejectedExecutionHandler);
        this.f29809b = null;
        this.f29812e = new C7635A();
        this.f29808a = i11;
        this.f29810c = iLogger;
        this.f29811d = interfaceC7529p2;
    }

    @Override // java.util.concurrent.ThreadPoolExecutor
    protected void afterExecute(Runnable runnable, Throwable th) {
        try {
            super.afterExecute(runnable, th);
        } finally {
            this.f29812e.m33252a();
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC0095f.m402a(this);
    }

    /* JADX INFO: renamed from: g */
    public boolean m33308g() {
        AbstractC7523o2 abstractC7523o2 = this.f29809b;
        return abstractC7523o2 != null && this.f29811d.now().mo32505b(abstractC7523o2) < f29807f;
    }

    /* JADX INFO: renamed from: h */
    public boolean m33309h() {
        return this.f29812e.m33253b() < this.f29808a;
    }

    /* JADX INFO: renamed from: i */
    void m33310i(long j10) {
        try {
            this.f29812e.m33255d(j10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            this.f29810c.mo30529b(EnumC7422f3.ERROR, "Failed to wait till idle", e10);
            Thread.currentThread().interrupt();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public Future submit(Runnable runnable) {
        if (!m33309h()) {
            this.f29809b = this.f29811d.now();
            this.f29810c.mo30530c(EnumC7422f3.WARNING, "Submit cancelled", new Object[0]);
            return new a();
        }
        this.f29812e.m33254c();
        try {
            return super.submit(runnable);
        } catch (RejectedExecutionException e10) {
            this.f29812e.m33252a();
            this.f29809b = this.f29811d.now();
            this.f29810c.mo30529b(EnumC7422f3.WARNING, "Submit rejected by thread pool executor", e10);
            return new a();
        }
    }
}
