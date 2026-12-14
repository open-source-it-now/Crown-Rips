package androidx.loader.content;

import android.os.Binder;
import android.os.Handler;
import android.os.Looper;
import android.os.Process;
import android.util.Log;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.FutureTask;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: androidx.loader.content.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3771d {

    /* JADX INFO: renamed from: e */
    private static Handler f14997e;

    /* JADX INFO: renamed from: b */
    private volatile e f14999b = e.PENDING;

    /* JADX INFO: renamed from: c */
    final AtomicBoolean f15000c = new AtomicBoolean();

    /* JADX INFO: renamed from: d */
    final AtomicBoolean f15001d = new AtomicBoolean();

    /* JADX INFO: renamed from: a */
    private final FutureTask f14998a = new b(new a());

    /* JADX INFO: renamed from: androidx.loader.content.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Callable {
        a() {
        }

        @Override // java.util.concurrent.Callable
        public Object call() {
            AbstractC3771d.this.f15001d.set(true);
            Object objMo16339b = null;
            try {
                Process.setThreadPriority(10);
                objMo16339b = AbstractC3771d.this.mo16339b();
                Binder.flushPendingCommands();
                AbstractC3771d.this.m16350i(objMo16339b);
                return objMo16339b;
            } catch (Throwable th) {
                try {
                    AbstractC3771d.this.f15000c.set(true);
                    throw th;
                } catch (Throwable th2) {
                    AbstractC3771d.this.m16350i(objMo16339b);
                    throw th2;
                }
            }
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends FutureTask {
        b(Callable callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        protected void done() {
            try {
                AbstractC3771d.this.m16351j(get());
            } catch (InterruptedException e10) {
                Log.w("AsyncTask", e10);
            } catch (CancellationException unused) {
                AbstractC3771d.this.m16351j(null);
            } catch (ExecutionException e11) {
                throw new RuntimeException("An error occurred while executing doInBackground()", e11.getCause());
            } catch (Throwable th) {
                throw new RuntimeException("An error occurred while executing doInBackground()", th);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class c implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Object f15004a;

        c(Object obj) {
            this.f15004a = obj;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3771d.this.m16348d(this.f15004a);
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class d {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15006a;

        static {
            int[] iArr = new int[e.values().length];
            f15006a = iArr;
            try {
                iArr[e.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15006a[e.FINISHED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.loader.content.d$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public enum e {
        PENDING,
        RUNNING,
        FINISHED
    }

    AbstractC3771d() {
    }

    /* JADX INFO: renamed from: e */
    private static Handler m16345e() {
        Handler handler;
        synchronized (AbstractC3771d.class) {
            try {
                if (f14997e == null) {
                    f14997e = new Handler(Looper.getMainLooper());
                }
                handler = f14997e;
            } catch (Throwable th) {
                throw th;
            }
        }
        return handler;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m16346a(boolean z10) {
        this.f15000c.set(true);
        return this.f14998a.cancel(z10);
    }

    /* JADX INFO: renamed from: b */
    protected abstract Object mo16339b();

    /* JADX INFO: renamed from: c */
    public final void m16347c(Executor executor) {
        if (this.f14999b == e.PENDING) {
            this.f14999b = e.RUNNING;
            executor.execute(this.f14998a);
            return;
        }
        int i10 = d.f15006a[this.f14999b.ordinal()];
        if (i10 == 1) {
            throw new IllegalStateException("Cannot execute task: the task is already running.");
        }
        if (i10 == 2) {
            throw new IllegalStateException("Cannot execute task: the task has already been executed (a task can be executed only once)");
        }
        throw new IllegalStateException("We should never reach this state");
    }

    /* JADX INFO: renamed from: d */
    void m16348d(Object obj) {
        if (m16349f()) {
            mo16340g(obj);
        } else {
            mo16341h(obj);
        }
        this.f14999b = e.FINISHED;
    }

    /* JADX INFO: renamed from: f */
    public final boolean m16349f() {
        return this.f15000c.get();
    }

    /* JADX INFO: renamed from: g */
    protected abstract void mo16340g(Object obj);

    /* JADX INFO: renamed from: h */
    protected abstract void mo16341h(Object obj);

    /* JADX INFO: renamed from: i */
    void m16350i(Object obj) {
        m16345e().post(new c(obj));
    }

    /* JADX INFO: renamed from: j */
    void m16351j(Object obj) {
        if (this.f15001d.get()) {
            return;
        }
        m16350i(obj);
    }
}
