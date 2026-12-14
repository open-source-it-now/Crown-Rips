package com.google.common.util.concurrent;

import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p546s5.AbstractC8985n;
import p546s5.AbstractC8992u;

/* JADX INFO: renamed from: com.google.common.util.concurrent.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC5470G {

    /* JADX INFO: renamed from: com.google.common.util.concurrent.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Executor {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Executor f21715a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ AbstractC5479b f21716b;

        a(Executor executor, AbstractC5479b abstractC5479b) {
            this.f21715a = executor;
            this.f21716b = abstractC5479b;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.f21715a.execute(runnable);
            } catch (RejectedExecutionException e10) {
                this.f21716b.setException(e10);
            }
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b extends AbstractC5481d {

        /* JADX INFO: renamed from: a */
        private final ExecutorService f21717a;

        b(ExecutorService executorService) {
            this.f21717a = (ExecutorService) AbstractC8985n.m38504j(executorService);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean awaitTermination(long j10, TimeUnit timeUnit) {
            return this.f21717a.awaitTermination(j10, timeUnit);
        }

        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            this.f21717a.execute(runnable);
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isShutdown() {
            return this.f21717a.isShutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final boolean isTerminated() {
            return this.f21717a.isTerminated();
        }

        @Override // java.util.concurrent.ExecutorService
        public final void shutdown() {
            this.f21717a.shutdown();
        }

        @Override // java.util.concurrent.ExecutorService
        public final List shutdownNow() {
            return this.f21717a.shutdownNow();
        }

        public final String toString() {
            String string = super.toString();
            String strValueOf = String.valueOf(this.f21717a);
            StringBuilder sb2 = new StringBuilder(String.valueOf(string).length() + 2 + strValueOf.length());
            sb2.append(string);
            sb2.append("[");
            sb2.append(strValueOf);
            sb2.append("]");
            return sb2.toString();
        }
    }

    /* JADX INFO: renamed from: a */
    public static Executor m24063a() {
        return EnumC5492o.INSTANCE;
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceScheduledExecutorServiceC5469F m24064b(ScheduledExecutorService scheduledExecutorService) {
        return scheduledExecutorService instanceof InterfaceScheduledExecutorServiceC5469F ? (InterfaceScheduledExecutorServiceC5469F) scheduledExecutorService : new c(scheduledExecutorService);
    }

    /* JADX INFO: renamed from: c */
    public static Executor m24065c(Executor executor) {
        return new ExecutorC5474K(executor);
    }

    /* JADX INFO: renamed from: d */
    static Executor m24066d(Executor executor, AbstractC5479b abstractC5479b) {
        AbstractC8985n.m38504j(executor);
        AbstractC8985n.m38504j(abstractC5479b);
        return executor == m24063a() ? executor : new a(executor, abstractC5479b);
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class c extends b implements InterfaceScheduledExecutorServiceC5469F {

        /* JADX INFO: renamed from: b */
        final ScheduledExecutorService f21718b;

        /* JADX INFO: renamed from: com.google.common.util.concurrent.G$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class a extends AbstractC5499v.a implements InterfaceScheduledFutureC5467D {

            /* JADX INFO: renamed from: b */
            private final ScheduledFuture f21719b;

            public a(ListenableFuture listenableFuture, ScheduledFuture scheduledFuture) {
                super(listenableFuture);
                this.f21719b = scheduledFuture;
            }

            @Override // com.google.common.util.concurrent.AbstractFutureC5498u, java.util.concurrent.Future
            public boolean cancel(boolean z10) {
                boolean zCancel = super.cancel(z10);
                if (zCancel) {
                    this.f21719b.cancel(z10);
                }
                return zCancel;
            }

            @Override // java.lang.Comparable
            /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
            public int compareTo(Delayed delayed) {
                return this.f21719b.compareTo(delayed);
            }

            @Override // java.util.concurrent.Delayed
            public long getDelay(TimeUnit timeUnit) {
                return this.f21719b.getDelay(timeUnit);
            }
        }

        /* JADX INFO: renamed from: com.google.common.util.concurrent.G$c$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static final class b extends AbstractC5479b.j implements Runnable {

            /* JADX INFO: renamed from: a */
            private final Runnable f21720a;

            public b(Runnable runnable) {
                this.f21720a = (Runnable) AbstractC8985n.m38504j(runnable);
            }

            @Override // com.google.common.util.concurrent.AbstractC5479b
            protected String pendingToString() {
                String strValueOf = String.valueOf(this.f21720a);
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 7);
                sb2.append("task=[");
                sb2.append(strValueOf);
                sb2.append("]");
                return sb2.toString();
            }

            @Override // java.lang.Runnable
            public void run() {
                try {
                    this.f21720a.run();
                } catch (Throwable th) {
                    setException(th);
                    throw AbstractC8992u.m38546e(th);
                }
            }
        }

        c(ScheduledExecutorService scheduledExecutorService) {
            super(scheduledExecutorService);
            this.f21718b = (ScheduledExecutorService) AbstractC8985n.m38504j(scheduledExecutorService);
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC5467D scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f21718b.scheduleAtFixedRate(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
        public InterfaceScheduledFutureC5467D scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
            b bVar = new b(runnable);
            return new a(bVar, this.f21718b.scheduleWithFixedDelay(bVar, j10, j11, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public InterfaceScheduledFutureC5467D schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
            RunnableFutureC5476M runnableFutureC5476MM24083s = RunnableFutureC5476M.m24083s(runnable, null);
            return new a(runnableFutureC5476MM24083s, this.f21718b.schedule(runnableFutureC5476MM24083s, j10, timeUnit));
        }

        @Override // java.util.concurrent.ScheduledExecutorService
        public InterfaceScheduledFutureC5467D schedule(Callable callable, long j10, TimeUnit timeUnit) {
            RunnableFutureC5476M runnableFutureC5476MM24084t = RunnableFutureC5476M.m24084t(callable);
            return new a(runnableFutureC5476MM24084t, this.f21718b.schedule(runnableFutureC5476MM24084t, j10, timeUnit));
        }
    }
}
