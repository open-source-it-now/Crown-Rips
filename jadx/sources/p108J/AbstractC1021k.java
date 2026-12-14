package p108J;

import android.os.Handler;
import android.os.Process;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import p144M.AbstractC1455f;
import p144M.InterfaceC1450a;

/* JADX INFO: renamed from: J.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC1021k {

    /* JADX INFO: renamed from: J.k$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private String f3371a;

        /* JADX INFO: renamed from: b */
        private int f3372b;

        /* JADX INFO: renamed from: J.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        private static class C9523a extends Thread {

            /* JADX INFO: renamed from: a */
            private final int f3373a;

            C9523a(Runnable runnable, String str, int i10) {
                super(runnable, str);
                this.f3373a = i10;
            }

            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                Process.setThreadPriority(this.f3373a);
                super.run();
            }
        }

        a(String str, int i10) {
            this.f3371a = str;
            this.f3372b = i10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new C9523a(runnable, this.f3371a, this.f3372b);
        }
    }

    /* JADX INFO: renamed from: J.k$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class b implements Executor {

        /* JADX INFO: renamed from: a */
        private final Handler f3374a;

        b(Handler handler) {
            this.f3374a = (Handler) AbstractC1455f.m5377g(handler);
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            if (this.f3374a.post((Runnable) AbstractC1455f.m5377g(runnable))) {
                return;
            }
            throw new RejectedExecutionException(this.f3374a + " is shutting down");
        }
    }

    /* JADX INFO: renamed from: J.k$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private Callable f3375a;

        /* JADX INFO: renamed from: b */
        private InterfaceC1450a f3376b;

        /* JADX INFO: renamed from: c */
        private Handler f3377c;

        /* JADX INFO: renamed from: J.k$c$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Runnable {

            /* JADX INFO: renamed from: a */
            final /* synthetic */ InterfaceC1450a f3378a;

            /* JADX INFO: renamed from: b */
            final /* synthetic */ Object f3379b;

            a(InterfaceC1450a interfaceC1450a, Object obj) {
                this.f3378a = interfaceC1450a;
                this.f3379b = obj;
            }

            @Override // java.lang.Runnable
            public void run() {
                this.f3378a.accept(this.f3379b);
            }
        }

        c(Handler handler, Callable callable, InterfaceC1450a interfaceC1450a) {
            this.f3375a = callable;
            this.f3376b = interfaceC1450a;
            this.f3377c = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            Object objCall;
            try {
                objCall = this.f3375a.call();
            } catch (Exception unused) {
                objCall = null;
            }
            this.f3377c.post(new a(this.f3376b, objCall));
        }
    }

    /* JADX INFO: renamed from: a */
    static ThreadPoolExecutor m3925a(String str, int i10, int i11) {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(0, 1, i11, TimeUnit.MILLISECONDS, new LinkedBlockingDeque(), new a(str, i10));
        threadPoolExecutor.allowCoreThreadTimeOut(true);
        return threadPoolExecutor;
    }

    /* JADX INFO: renamed from: b */
    static Executor m3926b(Handler handler) {
        return new b(handler);
    }

    /* JADX INFO: renamed from: c */
    static void m3927c(Executor executor, Callable callable, InterfaceC1450a interfaceC1450a) {
        executor.execute(new c(AbstractC1012b.m3870a(), callable, interfaceC1450a));
    }

    /* JADX INFO: renamed from: d */
    static Object m3928d(ExecutorService executorService, Callable callable, int i10) throws InterruptedException {
        try {
            return executorService.submit(callable).get(i10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            throw e10;
        } catch (ExecutionException e11) {
            throw new RuntimeException(e11);
        } catch (TimeoutException unused) {
            throw new InterruptedException("timeout");
        }
    }
}
