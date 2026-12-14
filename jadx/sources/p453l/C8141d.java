package p453l;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: l.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C8141d extends AbstractC8142e {

    /* JADX INFO: renamed from: a */
    private final Object f30957a = new Object();

    /* JADX INFO: renamed from: b */
    private final ExecutorService f30958b = Executors.newFixedThreadPool(4, new a());

    /* JADX INFO: renamed from: c */
    private volatile Handler f30959c;

    /* JADX INFO: renamed from: l.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f30960a = new AtomicInteger(0);

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread thread = new Thread(runnable);
            thread.setName("arch_disk_io_" + this.f30960a.getAndIncrement());
            return thread;
        }
    }

    /* JADX INFO: renamed from: l.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b {
        /* JADX INFO: renamed from: a */
        public static Handler m35082a(Looper looper) {
            return Handler.createAsync(looper);
        }
    }

    /* JADX INFO: renamed from: d */
    private static Handler m35081d(Looper looper) {
        return b.m35082a(looper);
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: a */
    public void mo35078a(Runnable runnable) {
        this.f30958b.execute(runnable);
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: b */
    public boolean mo35079b() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    @Override // p453l.AbstractC8142e
    /* JADX INFO: renamed from: c */
    public void mo35080c(Runnable runnable) {
        if (this.f30959c == null) {
            synchronized (this.f30957a) {
                try {
                    if (this.f30959c == null) {
                        this.f30959c = m35081d(Looper.getMainLooper());
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        this.f30959c.post(runnable);
    }
}
