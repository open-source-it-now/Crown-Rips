package p074G1;

import android.os.Handler;
import java.util.List;
import java.util.concurrent.AbstractExecutorService;
import java.util.concurrent.Callable;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import p012B.AbstractC0095f;

/* JADX INFO: renamed from: G1.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractScheduledExecutorServiceC0775e extends AbstractExecutorService implements ScheduledExecutorService, AutoCloseable {

    /* JADX INFO: renamed from: a */
    private final Handler f2539a;

    public AbstractScheduledExecutorServiceC0775e(Handler handler) {
        this.f2539a = handler;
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
        this.f2539a.post(runnable);
    }

    /* JADX INFO: renamed from: g */
    public boolean m3090g() {
        return Thread.currentThread() == this.f2539a.getLooper().getThread();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.util.concurrent.AbstractExecutorService
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public RunnableFutureC0776f newTaskFor(Runnable runnable, Object obj) {
        return new RunnableFutureC0776f(this.f2539a, runnable, obj);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // java.util.concurrent.AbstractExecutorService
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public RunnableFutureC0776f newTaskFor(Callable callable) {
        return new RunnableFutureC0776f(this.f2539a, callable);
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isShutdown() {
        return false;
    }

    @Override // java.util.concurrent.ExecutorService
    public boolean isTerminated() {
        return false;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public ScheduledFuture submit(Runnable runnable) {
        return submit(runnable, null);
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: p, reason: merged with bridge method [inline-methods] */
    public ScheduledFuture submit(Runnable runnable, Object obj) {
        runnable.getClass();
        RunnableFutureC0776f runnableFutureC0776fNewTaskFor = newTaskFor(runnable, obj);
        execute(runnableFutureC0776fNewTaskFor);
        return runnableFutureC0776fNewTaskFor;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Runnable runnable, long j10, TimeUnit timeUnit) {
        RunnableFutureC0776f runnableFutureC0776fNewTaskFor = newTaskFor(runnable, null);
        this.f2539a.postDelayed(runnableFutureC0776fNewTaskFor, timeUnit.toMillis(j10));
        return runnableFutureC0776fNewTaskFor;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleAtFixedRate(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture scheduleWithFixedDelay(Runnable runnable, long j10, long j11, TimeUnit timeUnit) {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public void shutdown() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.ExecutorService
    public List shutdownNow() {
        throw new UnsupportedOperationException();
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
    public ScheduledFuture submit(Callable callable) {
        callable.getClass();
        RunnableFutureC0776f runnableFutureC0776fNewTaskFor = newTaskFor(callable);
        execute(runnableFutureC0776fNewTaskFor);
        return runnableFutureC0776fNewTaskFor;
    }

    @Override // java.util.concurrent.ScheduledExecutorService
    public ScheduledFuture schedule(Callable callable, long j10, TimeUnit timeUnit) {
        RunnableFutureC0776f runnableFutureC0776fNewTaskFor = newTaskFor(callable);
        this.f2539a.postDelayed(runnableFutureC0776fNewTaskFor, timeUnit.toMillis(j10));
        return runnableFutureC0776fNewTaskFor;
    }
}
