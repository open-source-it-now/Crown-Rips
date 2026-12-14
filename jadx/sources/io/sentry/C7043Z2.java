package io.sentry;

import io.sentry.util.C7678a;
import java.util.concurrent.CancellationException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.Z2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7043Z2 implements InterfaceC7405d0 {

    /* JADX INFO: renamed from: a */
    private final ScheduledThreadPoolExecutor f27807a;

    /* JADX INFO: renamed from: b */
    private final C7678a f27808b;

    /* JADX INFO: renamed from: c */
    private final Runnable f27809c;

    /* JADX INFO: renamed from: d */
    private final C7725w3 f27810d;

    /* JADX INFO: renamed from: io.sentry.Z2$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements Future {
        private b() {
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

    /* JADX INFO: renamed from: io.sentry.Z2$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f27811a;

        private c() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryExecutorServiceThreadFactory-");
            int i10 = this.f27811a;
            this.f27811a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(runnable, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    C7043Z2(ScheduledThreadPoolExecutor scheduledThreadPoolExecutor, C7725w3 c7725w3) {
        this.f27808b = new C7678a();
        this.f27809c = new Runnable() { // from class: io.sentry.X2
            @Override // java.lang.Runnable
            public final void run() {
                C7043Z2.m30822e();
            }
        };
        this.f27807a = scheduledThreadPoolExecutor;
        this.f27810d = c7725w3;
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m30821d(C7043Z2 c7043z2) {
        c7043z2.getClass();
        for (int i10 = 0; i10 < 40; i10++) {
            try {
                c7043z2.f27807a.schedule(c7043z2.f27809c, 365L, TimeUnit.DAYS).cancel(true);
            } catch (RejectedExecutionException unused) {
                return;
            }
        }
        c7043z2.f27807a.purge();
    }

    /* JADX INFO: renamed from: f */
    private boolean m30823f() {
        if (this.f27807a.getQueue().size() >= 271) {
            this.f27807a.purge();
        }
        return this.f27807a.getQueue().size() < 271;
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: a */
    public void mo30824a(long j10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27808b.m33360a();
        try {
            if (!this.f27807a.isShutdown()) {
                this.f27807a.shutdown();
                try {
                    if (!this.f27807a.awaitTermination(j10, TimeUnit.MILLISECONDS)) {
                        this.f27807a.shutdownNow();
                    }
                } catch (InterruptedException unused) {
                    this.f27807a.shutdownNow();
                    Thread.currentThread().interrupt();
                }
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: b */
    public void mo30825b() {
        try {
            this.f27807a.submit(new Runnable() { // from class: io.sentry.Y2
                @Override // java.lang.Runnable
                public final void run() {
                    C7043Z2.m30821d(this.f27803a);
                }
            });
        } catch (RejectedExecutionException e10) {
            C7725w3 c7725w3 = this.f27810d;
            if (c7725w3 != null) {
                c7725w3.getLogger().mo30529b(EnumC7422f3.WARNING, "Prewarm task rejected from " + this.f27807a, e10);
            }
        }
    }

    @Override // io.sentry.InterfaceC7405d0
    /* JADX INFO: renamed from: c */
    public Future mo30826c(Runnable runnable, long j10) {
        return this.f27807a.schedule(runnable, j10, TimeUnit.MILLISECONDS);
    }

    @Override // io.sentry.InterfaceC7405d0
    public boolean isClosed() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27808b.m33360a();
        try {
            boolean zIsShutdown = this.f27807a.isShutdown();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            return zIsShutdown;
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC7405d0
    public Future submit(Runnable runnable) {
        if (m30823f()) {
            return this.f27807a.submit(runnable);
        }
        C7725w3 c7725w3 = this.f27810d;
        if (c7725w3 != null) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Task " + runnable + " rejected from " + this.f27807a, new Object[0]);
        }
        return new b();
    }

    public C7043Z2(C7725w3 c7725w3) {
        this(new ScheduledThreadPoolExecutor(1, new c()), c7725w3);
    }

    public C7043Z2() {
        this(new ScheduledThreadPoolExecutor(1, new c()), null);
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m30822e() {
    }
}
