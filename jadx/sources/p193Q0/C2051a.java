package p193Q0;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: Q0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C2051a {

    /* JADX INFO: renamed from: b */
    private static final C2051a f7081b = new C2051a();

    /* JADX INFO: renamed from: c */
    private static final int f7082c;

    /* JADX INFO: renamed from: d */
    static final int f7083d;

    /* JADX INFO: renamed from: e */
    static final int f7084e;

    /* JADX INFO: renamed from: a */
    private final Executor f7085a = new b();

    /* JADX INFO: renamed from: Q0.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Executor {
        private b() {
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            new Handler(Looper.getMainLooper()).post(runnable);
        }
    }

    static {
        int iAvailableProcessors = Runtime.getRuntime().availableProcessors();
        f7082c = iAvailableProcessors;
        f7083d = iAvailableProcessors + 1;
        f7084e = (iAvailableProcessors * 2) + 1;
    }

    private C2051a() {
    }

    /* JADX INFO: renamed from: a */
    public static void m7889a(ThreadPoolExecutor threadPoolExecutor, boolean z10) {
        threadPoolExecutor.allowCoreThreadTimeOut(z10);
    }

    /* JADX INFO: renamed from: b */
    public static ExecutorService m7890b() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(f7083d, f7084e, 1L, TimeUnit.SECONDS, new LinkedBlockingQueue());
        m7889a(threadPoolExecutor, true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: c */
    public static Executor m7891c() {
        return f7081b.f7085a;
    }
}
