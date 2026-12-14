package p491o2;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: o2.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8398b {

    /* JADX INFO: renamed from: a */
    public static final C8398b f31817a = new C8398b();

    /* JADX INFO: renamed from: b */
    private static final ThreadFactory f31818b;

    /* JADX INFO: renamed from: c */
    private static final ExecutorService f31819c;

    static {
        ThreadFactory threadFactory = new ThreadFactory() { // from class: o2.a
            @Override // java.util.concurrent.ThreadFactory
            public final Thread newThread(Runnable runnable) {
                return C8398b.m36272c(runnable);
            }
        };
        f31818b = threadFactory;
        f31819c = Executors.newCachedThreadPool(threadFactory);
    }

    private C8398b() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Thread m36272c(Runnable runnable) {
        Thread thread = new Thread(runnable);
        thread.setPriority(1);
        return thread;
    }

    /* JADX INFO: renamed from: b */
    public final void m36273b(Runnable task) {
        Intrinsics.checkNotNullParameter(task, "task");
        f31819c.execute(task);
    }
}
