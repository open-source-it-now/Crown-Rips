package p074G1;

import android.os.Handler;
import java.util.concurrent.Callable;
import java.util.concurrent.Delayed;
import java.util.concurrent.FutureTask;
import java.util.concurrent.RunnableFuture;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: G1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableFutureC0776f implements RunnableFuture, ScheduledFuture {

    /* JADX INFO: renamed from: a */
    private final Handler f2540a;

    /* JADX INFO: renamed from: b */
    private final FutureTask f2541b;

    public RunnableFutureC0776f(Handler handler, Callable callable) {
        this.f2540a = handler;
        this.f2541b = new FutureTask(callable);
    }

    @Override // java.lang.Comparable
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(Delayed delayed) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z10) {
        return this.f2541b.cancel(z10);
    }

    @Override // java.util.concurrent.Future
    public Object get() {
        return this.f2541b.get();
    }

    @Override // java.util.concurrent.Delayed
    public long getDelay(TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return this.f2541b.isCancelled();
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.f2541b.isDone();
    }

    @Override // java.util.concurrent.RunnableFuture, java.lang.Runnable
    public void run() {
        this.f2541b.run();
    }

    @Override // java.util.concurrent.Future
    public Object get(long j10, TimeUnit timeUnit) {
        return this.f2541b.get(j10, timeUnit);
    }

    public RunnableFutureC0776f(Handler handler, Runnable runnable, Object obj) {
        this.f2540a = handler;
        this.f2541b = new FutureTask(runnable, obj);
    }
}
