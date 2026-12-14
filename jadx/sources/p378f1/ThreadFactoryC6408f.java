package p378f1;

import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: renamed from: f1.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ThreadFactoryC6408f implements ThreadFactory {

    /* JADX INFO: renamed from: d */
    private static final AtomicInteger f24686d = new AtomicInteger(1);

    /* JADX INFO: renamed from: a */
    private final ThreadGroup f24687a;

    /* JADX INFO: renamed from: b */
    private final AtomicInteger f24688b = new AtomicInteger(1);

    /* JADX INFO: renamed from: c */
    private final String f24689c;

    public ThreadFactoryC6408f() {
        SecurityManager securityManager = System.getSecurityManager();
        this.f24687a = securityManager == null ? Thread.currentThread().getThreadGroup() : securityManager.getThreadGroup();
        this.f24689c = "lottie-" + f24686d.getAndIncrement() + "-thread-";
    }

    @Override // java.util.concurrent.ThreadFactory
    public Thread newThread(Runnable runnable) {
        Thread thread = new Thread(this.f24687a, runnable, this.f24689c + this.f24688b.getAndIncrement(), 0L);
        thread.setDaemon(false);
        thread.setPriority(10);
        return thread;
    }
}
