package p169O0;

import androidx.work.AbstractC3953m;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: O0.q */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C1779q {

    /* JADX INFO: renamed from: f */
    private static final String f5882f = AbstractC3953m.m17986f("WorkTimer");

    /* JADX INFO: renamed from: a */
    private final ThreadFactory f5883a;

    /* JADX INFO: renamed from: b */
    private final ScheduledExecutorService f5884b;

    /* JADX INFO: renamed from: c */
    final Map f5885c;

    /* JADX INFO: renamed from: d */
    final Map f5886d;

    /* JADX INFO: renamed from: e */
    final Object f5887e;

    /* JADX INFO: renamed from: O0.q$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f5888a = 0;

        a() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            Thread threadNewThread = Executors.defaultThreadFactory().newThread(runnable);
            threadNewThread.setName("WorkManager-WorkTimer-thread-" + this.f5888a);
            this.f5888a = this.f5888a + 1;
            return threadNewThread;
        }
    }

    /* JADX INFO: renamed from: O0.q$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface b {
        /* JADX INFO: renamed from: a */
        void mo7014a(String str);
    }

    /* JADX INFO: renamed from: O0.q$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C1779q f5890a;

        /* JADX INFO: renamed from: b */
        private final String f5891b;

        c(C1779q c1779q, String str) {
            this.f5890a = c1779q;
            this.f5891b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.f5890a.f5887e) {
                try {
                    if (((c) this.f5890a.f5885c.remove(this.f5891b)) != null) {
                        b bVar = (b) this.f5890a.f5886d.remove(this.f5891b);
                        if (bVar != null) {
                            bVar.mo7014a(this.f5891b);
                        }
                    } else {
                        AbstractC3953m.m17984c().mo17987a("WrkTimerRunnable", String.format("Timer with %s is already marked as complete.", this.f5891b), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public C1779q() {
        a aVar = new a();
        this.f5883a = aVar;
        this.f5885c = new HashMap();
        this.f5886d = new HashMap();
        this.f5887e = new Object();
        this.f5884b = Executors.newSingleThreadScheduledExecutor(aVar);
    }

    /* JADX INFO: renamed from: a */
    public void m7011a() {
        if (this.f5884b.isShutdown()) {
            return;
        }
        this.f5884b.shutdownNow();
    }

    /* JADX INFO: renamed from: b */
    public void m7012b(String str, long j10, b bVar) {
        synchronized (this.f5887e) {
            AbstractC3953m.m17984c().mo17987a(f5882f, String.format("Starting timer for %s", str), new Throwable[0]);
            m7013c(str);
            c cVar = new c(this, str);
            this.f5885c.put(str, cVar);
            this.f5886d.put(str, bVar);
            this.f5884b.schedule(cVar, j10, TimeUnit.MILLISECONDS);
        }
    }

    /* JADX INFO: renamed from: c */
    public void m7013c(String str) {
        synchronized (this.f5887e) {
            try {
                if (((c) this.f5885c.remove(str)) != null) {
                    AbstractC3953m.m17984c().mo17987a(f5882f, String.format("Stopping timer for %s", str), new Throwable[0]);
                    this.f5886d.remove(str);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
