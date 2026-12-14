package p169O0;

import java.util.ArrayDeque;
import java.util.concurrent.Executor;

/* JADX INFO: renamed from: O0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ExecutorC1772j implements Executor {

    /* JADX INFO: renamed from: b */
    private final Executor f5841b;

    /* JADX INFO: renamed from: d */
    private volatile Runnable f5843d;

    /* JADX INFO: renamed from: a */
    private final ArrayDeque f5840a = new ArrayDeque();

    /* JADX INFO: renamed from: c */
    private final Object f5842c = new Object();

    /* JADX INFO: renamed from: O0.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final ExecutorC1772j f5844a;

        /* JADX INFO: renamed from: b */
        final Runnable f5845b;

        a(ExecutorC1772j executorC1772j, Runnable runnable) {
            this.f5844a = executorC1772j;
            this.f5845b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f5845b.run();
            } finally {
                this.f5844a.m7005b();
            }
        }
    }

    public ExecutorC1772j(Executor executor) {
        this.f5841b = executor;
    }

    /* JADX INFO: renamed from: a */
    public boolean m7004a() {
        boolean z10;
        synchronized (this.f5842c) {
            z10 = !this.f5840a.isEmpty();
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    void m7005b() {
        synchronized (this.f5842c) {
            try {
                Runnable runnable = (Runnable) this.f5840a.poll();
                this.f5843d = runnable;
                if (runnable != null) {
                    this.f5841b.execute(this.f5843d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // java.util.concurrent.Executor
    public void execute(Runnable runnable) {
        synchronized (this.f5842c) {
            try {
                this.f5840a.add(new a(this, runnable));
                if (this.f5843d == null) {
                    m7005b();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
