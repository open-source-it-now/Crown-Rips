package p435j8;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: j8.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7792o {

    /* JADX INFO: renamed from: e */
    private static final Map f30136e = new HashMap();

    /* JADX INFO: renamed from: f */
    private static final RejectedExecutionHandler f30137f = new RejectedExecutionHandler() { // from class: j8.n
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            C7792o.m33882b(runnable, threadPoolExecutor);
        }
    };

    /* JADX INFO: renamed from: a */
    private final String f30138a;

    /* JADX INFO: renamed from: b */
    private final int f30139b;

    /* JADX INFO: renamed from: c */
    private final int f30140c;

    /* JADX INFO: renamed from: d */
    private final RejectedExecutionHandler f30141d = new RejectedExecutionHandler() { // from class: j8.m
        @Override // java.util.concurrent.RejectedExecutionHandler
        public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            this.f30135a.m33884i(runnable, threadPoolExecutor);
        }
    };

    public C7792o(String str) {
        this.f30138a = str;
        C7786i c7786iM33853g = C7786i.m33853g();
        this.f30139b = c7786iM33853g.m33857d("android_task_executor_maximum_pool_size", 1);
        this.f30140c = c7786iM33853g.m33857d("android_task_executor_keep_alive_seconds", 3);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ void m33882b(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor.isShutdown()) {
            return;
        }
        throw new RejectedExecutionException("Task " + runnable + " rejected from " + threadPoolExecutor);
    }

    /* JADX INFO: renamed from: f */
    private ExecutorService m33883f(boolean z10) {
        if (z10) {
            ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(1, 1, 0L, TimeUnit.MILLISECONDS, new LinkedBlockingQueue());
            threadPoolExecutor.setRejectedExecutionHandler(f30137f);
            return threadPoolExecutor;
        }
        ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(0, this.f30139b, this.f30140c, TimeUnit.SECONDS, new SynchronousQueue());
        threadPoolExecutor2.setRejectedExecutionHandler(this.f30141d);
        return threadPoolExecutor2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: i */
    public /* synthetic */ void m33884i(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (threadPoolExecutor.isShutdown()) {
            return;
        }
        m33888g().execute(runnable);
    }

    /* JADX INFO: renamed from: c */
    public ExecutorService m33885c() {
        return m33886d(this.f30139b <= 1, "");
    }

    /* JADX INFO: renamed from: d */
    public ExecutorService m33886d(boolean z10, String str) {
        String strM33887e = m33887e(z10, str);
        Map map = f30136e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(strM33887e);
                if (executorService != null) {
                    return executorService;
                }
                ExecutorService executorServiceM33883f = m33883f(z10);
                map.put(strM33887e, executorServiceM33883f);
                return executorServiceM33883f;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: e */
    public String m33887e(boolean z10, String str) {
        if (z10) {
            return this.f30138a + "TransactionalExecutor" + str;
        }
        return this.f30138a + "Executor" + str;
    }

    /* JADX INFO: renamed from: g */
    public ExecutorService m33888g() {
        return m33886d(true, "");
    }

    /* JADX INFO: renamed from: h */
    public ExecutorService m33889h(String str) {
        if (this.f30139b == 0) {
            str = "";
        }
        return m33886d(true, str);
    }

    /* JADX INFO: renamed from: j */
    public void m33890j(String str) {
        Map map = f30136e;
        synchronized (map) {
            try {
                ExecutorService executorService = (ExecutorService) map.get(str);
                if (executorService != null) {
                    executorService.shutdownNow();
                    map.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public void m33891k() {
        Map map = f30136e;
        synchronized (map) {
            try {
                for (String str : new ArrayList(map.keySet())) {
                    if (str.startsWith(this.f30138a)) {
                        m33890j(str);
                    } else {
                        f30136e.remove(str);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
