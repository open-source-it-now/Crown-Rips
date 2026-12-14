package io.sentry;

import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.net.InetAddress;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6965K {

    /* JADX INFO: renamed from: i */
    private static volatile C6965K f27644i;

    /* JADX INFO: renamed from: a */
    private final long f27646a;

    /* JADX INFO: renamed from: b */
    private volatile String f27647b;

    /* JADX INFO: renamed from: c */
    private volatile long f27648c;

    /* JADX INFO: renamed from: d */
    private final AtomicBoolean f27649d;

    /* JADX INFO: renamed from: e */
    private final Callable f27650e;

    /* JADX INFO: renamed from: f */
    private final ExecutorService f27651f;

    /* JADX INFO: renamed from: g */
    private static final long f27642g = TimeUnit.HOURS.toMillis(5);

    /* JADX INFO: renamed from: h */
    private static final long f27643h = TimeUnit.SECONDS.toMillis(1);

    /* JADX INFO: renamed from: j */
    private static final C7678a f27645j = new C7678a();

    /* JADX INFO: renamed from: io.sentry.K$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f27652a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryHostnameCache-");
            int i10 = this.f27652a;
            this.f27652a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(runnable, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    private C6965K() {
        this(f27642g);
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ Void m30542b(C6965K c6965k) {
        c6965k.getClass();
        try {
            c6965k.f27647b = ((InetAddress) c6965k.f27650e.call()).getCanonicalHostName();
            c6965k.f27648c = System.currentTimeMillis() + c6965k.f27646a;
            return null;
        } finally {
            c6965k.f27649d.set(false);
        }
    }

    /* JADX INFO: renamed from: e */
    public static C6965K m30543e() {
        if (f27644i == null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f27645j.m33360a();
            try {
                if (f27644i == null) {
                    f27644i = new C6965K();
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a != null) {
                    try {
                        interfaceC7411e0M33360a.close();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                }
                throw th;
            }
        }
        return f27644i;
    }

    /* JADX INFO: renamed from: f */
    private void m30544f() {
        this.f27648c = System.currentTimeMillis() + TimeUnit.SECONDS.toMillis(1L);
    }

    /* JADX INFO: renamed from: g */
    private void m30545g() {
        try {
            this.f27651f.submit(new Callable() { // from class: io.sentry.J
                @Override // java.util.concurrent.Callable
                public final Object call() {
                    return C6965K.m30542b(this.f27639a);
                }
            }).get(f27643h, TimeUnit.MILLISECONDS);
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
            m30544f();
        } catch (RuntimeException | ExecutionException | TimeoutException unused2) {
            m30544f();
        }
    }

    /* JADX INFO: renamed from: c */
    void m30546c() {
        this.f27651f.shutdown();
    }

    /* JADX INFO: renamed from: d */
    public String m30547d() {
        if (this.f27648c < System.currentTimeMillis() && this.f27649d.compareAndSet(false, true)) {
            m30545g();
        }
        return this.f27647b;
    }

    C6965K(long j10) {
        this(j10, new Callable() { // from class: io.sentry.I
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return InetAddress.getLocalHost();
            }
        });
    }

    C6965K(long j10, Callable callable) {
        this.f27649d = new AtomicBoolean(false);
        this.f27651f = Executors.newSingleThreadExecutor(new b());
        this.f27646a = j10;
        this.f27650e = (Callable) AbstractC7706w.m33458c(callable, "getLocalhost is required");
        m30545g();
    }
}
