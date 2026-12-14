package p074G1;

import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import p012B.AbstractC0095f;
import p110J1.AbstractC1026a;

/* JADX INFO: renamed from: G1.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0772b extends AbstractExecutorService implements AutoCloseable {

    /* JADX INFO: renamed from: n */
    private static final Class f2530n = AbstractC0772b.class;

    /* JADX INFO: renamed from: a */
    private final String f2531a;

    /* JADX INFO: renamed from: b */
    private final Executor f2532b;

    /* JADX INFO: renamed from: c */
    private volatile int f2533c;

    /* JADX INFO: renamed from: d */
    private final BlockingQueue f2534d;

    /* JADX INFO: renamed from: e */
    private final a f2535e;

    /* JADX INFO: renamed from: f */
    private final AtomicInteger f2536f;

    /* JADX INFO: renamed from: i */
    private final AtomicInteger f2537i;

    /* JADX INFO: renamed from: G1.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class a implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            try {
                Runnable runnable = (Runnable) AbstractC0772b.this.f2534d.poll();
                if (runnable != null) {
                    runnable.run();
                } else {
                    AbstractC1026a.m3971v(AbstractC0772b.f2530n, "%s: Worker has nothing to run", AbstractC0772b.this.f2531a);
                }
            } finally {
                int iDecrementAndGet = AbstractC0772b.this.f2536f.decrementAndGet();
                if (AbstractC0772b.this.f2534d.isEmpty()) {
                    AbstractC1026a.m3972w(AbstractC0772b.f2530n, "%s: worker finished; %d workers left", AbstractC0772b.this.f2531a, Integer.valueOf(iDecrementAndGet));
                } else {
                    AbstractC0772b.this.m3089v();
                }
            }
        }

        private a() {
        }
    }

    public AbstractC0772b(String str, int i10, Executor executor, BlockingQueue blockingQueue) {
        if (i10 <= 0) {
            throw new IllegalArgumentException("max concurrency must be > 0");
        }
        this.f2531a = str;
        this.f2532b = executor;
        this.f2533c = i10;
        this.f2534d = blockingQueue;
        this.f2535e = new a();
        this.f2536f = new AtomicInteger(0);
        this.f2537i = new AtomicInteger(0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v */
    public void m3089v() {
        int i10 = this.f2536f.get();
        while (i10 < this.f2533c) {
            int i11 = i10 + 1;
            if (this.f2536f.compareAndSet(i10, i11)) {
                AbstractC1026a.m3973x(f2530n, "%s: starting worker %d of %d", this.f2531a, Integer.valueOf(i11), Integer.valueOf(this.f2533c));
                this.f2532b.execute(this.f2535e);
                return;
            } else {
                AbstractC1026a.m3971v(f2530n, "%s: race in startWorkerIfNeeded; retrying", this.f2531a);
                i10 = this.f2536f.get();
            }
        }
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean awaitTermination(long j10, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() {
        AbstractC0095f.m402a(this);
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        if (runnable == null) {
            throw new NullPointerException("runnable parameter is null");
        }
        if (!this.f2534d.offer(runnable)) {
            throw new RejectedExecutionException(this.f2531a + " queue is full, size=" + this.f2534d.size());
        }
        int size = this.f2534d.size();
        int i10 = this.f2537i.get();
        if (size > i10 && this.f2537i.compareAndSet(i10, size)) {
            AbstractC1026a.m3972w(f2530n, "%s: max pending work in queue = %d", this.f2531a, Integer.valueOf(size));
        }
        m3089v();
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException();
    }
}
