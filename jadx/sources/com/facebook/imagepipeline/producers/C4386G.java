package com.facebook.imagepipeline.producers;

import android.os.SystemClock;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import p207R2.C2141k;
import p219S2.C2302a;

/* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C4386G {

    /* JADX INFO: renamed from: a */
    private final Executor f17728a;

    /* JADX INFO: renamed from: b */
    private final d f17729b;

    /* JADX INFO: renamed from: e */
    private final int f17732e;

    /* JADX INFO: renamed from: c */
    private final Runnable f17730c = new a();

    /* JADX INFO: renamed from: d */
    private final Runnable f17731d = new b();

    /* JADX INFO: renamed from: f */
    C2141k f17733f = null;

    /* JADX INFO: renamed from: g */
    int f17734g = 0;

    /* JADX INFO: renamed from: h */
    f f17735h = f.IDLE;

    /* JADX INFO: renamed from: i */
    long f17736i = 0;

    /* JADX INFO: renamed from: j */
    long f17737j = 0;

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4386G.this.m19500d();
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C4386G.this.m19504j();
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f17740a;

        static {
            int[] iArr = new int[f.values().length];
            f17740a = iArr;
            try {
                iArr[f.IDLE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f17740a[f.QUEUED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f17740a[f.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f17740a[f.RUNNING_AND_PENDING.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface d {
        /* JADX INFO: renamed from: a */
        void mo19509a(C2141k c2141k, int i10);
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class e {

        /* JADX INFO: renamed from: a */
        private static ScheduledExecutorService f17741a;

        /* JADX INFO: renamed from: a */
        static ScheduledExecutorService m19510a() {
            if (f17741a == null) {
                f17741a = Executors.newSingleThreadScheduledExecutor();
            }
            return f17741a;
        }
    }

    /* JADX INFO: renamed from: com.facebook.imagepipeline.producers.G$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    enum f {
        IDLE,
        QUEUED,
        RUNNING,
        RUNNING_AND_PENDING
    }

    public C4386G(Executor executor, d dVar, int i10) {
        this.f17728a = executor;
        this.f17729b = dVar;
        this.f17732e = i10;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d */
    public void m19500d() {
        C2141k c2141k;
        int i10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            c2141k = this.f17733f;
            i10 = this.f17734g;
            this.f17733f = null;
            this.f17734g = 0;
            this.f17735h = f.RUNNING;
            this.f17737j = jUptimeMillis;
        }
        try {
            if (m19503i(c2141k, i10)) {
                this.f17729b.mo19509a(c2141k, i10);
            }
        } finally {
            C2141k.m8189h(c2141k);
            m19502g();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m19501e(long j10) {
        Runnable runnableM9013a = C2302a.m9013a(this.f17731d, "JobScheduler_enqueueJob");
        if (j10 > 0) {
            e.m19510a().schedule(runnableM9013a, j10, TimeUnit.MILLISECONDS);
        } else {
            runnableM9013a.run();
        }
    }

    /* JADX INFO: renamed from: g */
    private void m19502g() {
        long jMax;
        boolean z10;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                if (this.f17735h == f.RUNNING_AND_PENDING) {
                    jMax = Math.max(this.f17737j + ((long) this.f17732e), jUptimeMillis);
                    this.f17736i = jUptimeMillis;
                    this.f17735h = f.QUEUED;
                    z10 = true;
                } else {
                    this.f17735h = f.IDLE;
                    jMax = 0;
                    z10 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        if (z10) {
            m19501e(jMax - jUptimeMillis);
        }
    }

    /* JADX INFO: renamed from: i */
    private static boolean m19503i(C2141k c2141k, int i10) {
        return AbstractC4411c.m19659d(i10) || AbstractC4411c.m19663m(i10, 4) || C2141k.m8191q1(c2141k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: j */
    public void m19504j() {
        this.f17728a.execute(C2302a.m9013a(this.f17730c, "JobScheduler_submitJob"));
    }

    /* JADX INFO: renamed from: c */
    public void m19505c() {
        C2141k c2141k;
        synchronized (this) {
            c2141k = this.f17733f;
            this.f17733f = null;
            this.f17734g = 0;
        }
        C2141k.m8189h(c2141k);
    }

    /* JADX INFO: renamed from: f */
    public synchronized long m19506f() {
        return this.f17737j - this.f17736i;
    }

    /* JADX INFO: renamed from: h */
    public boolean m19507h() {
        long jMax;
        long jUptimeMillis = SystemClock.uptimeMillis();
        synchronized (this) {
            try {
                boolean z10 = false;
                if (!m19503i(this.f17733f, this.f17734g)) {
                    return false;
                }
                int i10 = c.f17740a[this.f17735h.ordinal()];
                if (i10 != 1) {
                    if (i10 == 3) {
                        this.f17735h = f.RUNNING_AND_PENDING;
                    }
                    jMax = 0;
                } else {
                    jMax = Math.max(this.f17737j + ((long) this.f17732e), jUptimeMillis);
                    this.f17736i = jUptimeMillis;
                    this.f17735h = f.QUEUED;
                    z10 = true;
                }
                if (z10) {
                    m19501e(jMax - jUptimeMillis);
                }
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: k */
    public boolean m19508k(C2141k c2141k, int i10) {
        C2141k c2141k2;
        if (!m19503i(c2141k, i10)) {
            return false;
        }
        synchronized (this) {
            c2141k2 = this.f17733f;
            this.f17733f = C2141k.m8188g(c2141k);
            this.f17734g = i10;
        }
        C2141k.m8189h(c2141k2);
        return true;
    }
}
