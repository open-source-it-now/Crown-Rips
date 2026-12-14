package io.sentry.transport;

import io.sentry.AbstractC7487l;
import io.sentry.C6922B1;
import io.sentry.C6950H;
import io.sentry.C7580q2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7529p2;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.cache.InterfaceC7367g;
import io.sentry.clientreport.EnumC7390f;
import io.sentry.hints.InterfaceC7444e;
import io.sentry.hints.InterfaceC7445f;
import io.sentry.hints.InterfaceC7446g;
import io.sentry.hints.InterfaceC7451l;
import io.sentry.hints.InterfaceC7456q;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7700t;
import io.sentry.util.AbstractC7706w;
import java.io.IOException;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.transport.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C7641e implements InterfaceC7652p {

    /* JADX INFO: renamed from: a */
    private final C7658v f29774a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7367g f29775b;

    /* JADX INFO: renamed from: c */
    private final C7725w3 f29776c;

    /* JADX INFO: renamed from: d */
    private final C7662z f29777d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC7653q f29778e;

    /* JADX INFO: renamed from: f */
    private final C7650n f29779f;

    /* JADX INFO: renamed from: i */
    private volatile Runnable f29780i;

    /* JADX INFO: renamed from: io.sentry.transport.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private int f29781a;

        private b() {
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append("SentryAsyncConnection-");
            int i10 = this.f29781a;
            this.f29781a = i10 + 1;
            sb2.append(i10);
            Thread thread = new Thread(runnable, sb2.toString());
            thread.setDaemon(true);
            return thread;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: io.sentry.transport.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    final class c implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C7580q2 f29782a;

        /* JADX INFO: renamed from: b */
        private final C6950H f29783b;

        /* JADX INFO: renamed from: c */
        private final InterfaceC7367g f29784c;

        /* JADX INFO: renamed from: d */
        private final AbstractC7636B f29785d = AbstractC7636B.m33262a();

        c(C7580q2 c7580q2, C6950H c6950h, InterfaceC7367g interfaceC7367g) {
            this.f29782a = (C7580q2) AbstractC7706w.m33458c(c7580q2, "Envelope is required.");
            this.f29783b = c6950h;
            this.f29784c = (InterfaceC7367g) AbstractC7706w.m33458c(interfaceC7367g, "EnvelopeCache is required.");
        }

        /* JADX INFO: renamed from: a */
        public static /* synthetic */ void m33282a(c cVar, AbstractC7636B abstractC7636B, InterfaceC7456q interfaceC7456q) {
            C7641e.this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Marking envelope submission result: %s", Boolean.valueOf(abstractC7636B.mo33266d()));
            interfaceC7456q.mo31482b(abstractC7636B.mo33266d());
        }

        /* JADX INFO: renamed from: b */
        public static /* synthetic */ void m33283b(c cVar, InterfaceC7445f interfaceC7445f) {
            if (!interfaceC7445f.mo30744f(cVar.f29782a.m32968b().m32993a())) {
                C7641e.this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Not firing envelope flush as there's an ongoing transaction", new Object[0]);
            } else {
                interfaceC7445f.mo32271c();
                C7641e.this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Disk flush envelope fired", new Object[0]);
            }
        }

        /* JADX INFO: renamed from: d */
        public static /* synthetic */ void m33285d(c cVar, boolean z10, C7580q2 c7580q2, Object obj, Class cls) {
            if (z10) {
                cVar.getClass();
            } else {
                AbstractC7700t.m33429a(cls, obj, C7641e.this.f29776c.getLogger());
                C7641e.this.f29776c.getClientReportRecorder().mo32023b(EnumC7390f.NETWORK_ERROR, c7580q2);
            }
        }

        /* JADX INFO: renamed from: f */
        public static /* synthetic */ void m33287f(c cVar, boolean z10, Object obj, Class cls) {
            if (z10) {
                cVar.getClass();
            } else {
                AbstractC7700t.m33429a(cls, obj, C7641e.this.f29776c.getLogger());
                C7641e.this.f29776c.getClientReportRecorder().mo32023b(EnumC7390f.NETWORK_ERROR, cVar.f29782a);
            }
        }

        /* JADX INFO: renamed from: i */
        private AbstractC7636B m33290i() {
            AbstractC7636B abstractC7636B = this.f29785d;
            this.f29782a.m32968b().m32996d(null);
            final boolean zMo31127x0 = this.f29784c.mo31127x0(this.f29782a, this.f29783b);
            AbstractC7689l.m33399h(this.f29783b, InterfaceC7445f.class, new AbstractC7689l.a() { // from class: io.sentry.transport.g
                @Override // io.sentry.util.AbstractC7689l.a
                public final void accept(Object obj) {
                    C7641e.c.m33283b(this.f29789a, (InterfaceC7445f) obj);
                }
            });
            if (!C7641e.this.f29778e.isConnected()) {
                AbstractC7689l.m33400i(this.f29783b, InterfaceC7451l.class, new AbstractC7689l.a() { // from class: io.sentry.transport.j
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        ((InterfaceC7451l) obj).mo31483c(true);
                    }
                }, new AbstractC7689l.b() { // from class: io.sentry.transport.k
                    @Override // io.sentry.util.AbstractC7689l.b
                    /* JADX INFO: renamed from: a */
                    public final void mo33291a(Object obj, Class cls) {
                        C7641e.c.m33287f(this.f29793a, zMo31127x0, obj, cls);
                    }
                });
                return abstractC7636B;
            }
            final C7580q2 c7580q2Mo32025d = C7641e.this.f29776c.getClientReportRecorder().mo32025d(this.f29782a);
            try {
                c7580q2Mo32025d.m32968b().m32996d(AbstractC7487l.m32414k(C7641e.this.f29776c.getDateProvider().now().mo31898f()));
                AbstractC7636B abstractC7636BM33302h = C7641e.this.f29779f.m33302h(c7580q2Mo32025d);
                if (abstractC7636BM33302h.mo33266d()) {
                    this.f29784c.mo31943F(this.f29782a);
                    return abstractC7636BM33302h;
                }
                String str = "The transport failed to send the envelope with response code " + abstractC7636BM33302h.mo33265c();
                C7641e.this.f29776c.getLogger().mo30530c(EnumC7422f3.ERROR, str, new Object[0]);
                if (abstractC7636BM33302h.mo33265c() >= 400) {
                    this.f29784c.mo31943F(this.f29782a);
                    if (abstractC7636BM33302h.mo33265c() != 429) {
                        C7641e.this.f29776c.getClientReportRecorder().mo32023b(EnumC7390f.NETWORK_ERROR, c7580q2Mo32025d);
                    }
                }
                throw new IllegalStateException(str);
            } catch (IOException e10) {
                AbstractC7689l.m33400i(this.f29783b, InterfaceC7451l.class, new AbstractC7689l.a() { // from class: io.sentry.transport.h
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        ((InterfaceC7451l) obj).mo31483c(true);
                    }
                }, new AbstractC7689l.b() { // from class: io.sentry.transport.i
                    @Override // io.sentry.util.AbstractC7689l.b
                    /* JADX INFO: renamed from: a */
                    public final void mo33291a(Object obj, Class cls) {
                        C7641e.c.m33285d(this.f29790a, zMo31127x0, c7580q2Mo32025d, obj, cls);
                    }
                });
                throw new IllegalStateException("Sending the event failed.", e10);
            }
        }

        @Override // java.lang.Runnable
        public void run() {
            C7641e.this.f29780i = this;
            final AbstractC7636B abstractC7636BM33290i = this.f29785d;
            try {
                abstractC7636BM33290i = m33290i();
                C7641e.this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Envelope flushed", new Object[0]);
                AbstractC7689l.m33399h(this.f29783b, InterfaceC7456q.class, new AbstractC7689l.a() { // from class: io.sentry.transport.f
                    @Override // io.sentry.util.AbstractC7689l.a
                    public final void accept(Object obj) {
                        C7641e.c.m33282a(this.f29787a, abstractC7636BM33290i, (InterfaceC7456q) obj);
                    }
                });
                C7641e.this.f29780i = null;
            } catch (Throwable th) {
                try {
                    C7641e.this.f29776c.getLogger().mo30528a(EnumC7422f3.ERROR, th, "Envelope submission failed", new Object[0]);
                    throw th;
                } catch (Throwable th2) {
                    AbstractC7689l.m33399h(this.f29783b, InterfaceC7456q.class, new AbstractC7689l.a() { // from class: io.sentry.transport.f
                        @Override // io.sentry.util.AbstractC7689l.a
                        public final void accept(Object obj) {
                            C7641e.c.m33282a(this.f29787a, abstractC7636BM33290i, (InterfaceC7456q) obj);
                        }
                    });
                    C7641e.this.f29780i = null;
                    throw th2;
                }
            }
        }
    }

    public C7641e(C7725w3 c7725w3, C7662z c7662z, InterfaceC7653q interfaceC7653q, C6922B1 c6922b1) {
        this(m33267A(c7725w3.getMaxQueueSize(), c7725w3.getEnvelopeDiskCache(), c7725w3.getLogger(), c7725w3.getDateProvider()), c7725w3, c7662z, interfaceC7653q, new C7650n(c7725w3, c6922b1, c7662z));
    }

    /* JADX INFO: renamed from: A */
    private static C7658v m33267A(int i10, final InterfaceC7367g interfaceC7367g, final ILogger iLogger, InterfaceC7529p2 interfaceC7529p2) {
        return new C7658v(1, i10, new b(), new RejectedExecutionHandler() { // from class: io.sentry.transport.a
            @Override // java.util.concurrent.RejectedExecutionHandler
            public final void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
                C7641e.m33272i(interfaceC7367g, iLogger, runnable, threadPoolExecutor);
            }
        }, iLogger, interfaceC7529p2);
    }

    /* JADX INFO: renamed from: B */
    private static void m33268B(C6950H c6950h, final boolean z10) {
        AbstractC7689l.m33399h(c6950h, InterfaceC7456q.class, new AbstractC7689l.a() { // from class: io.sentry.transport.c
            @Override // io.sentry.util.AbstractC7689l.a
            public final void accept(Object obj) {
                ((InterfaceC7456q) obj).mo31482b(false);
            }
        });
        AbstractC7689l.m33399h(c6950h, InterfaceC7451l.class, new AbstractC7689l.a() { // from class: io.sentry.transport.d
            @Override // io.sentry.util.AbstractC7689l.a
            public final void accept(Object obj) {
                ((InterfaceC7451l) obj).mo31483c(z10);
            }
        });
    }

    /* JADX INFO: renamed from: g */
    public static /* synthetic */ void m33270g(C7641e c7641e, InterfaceC7446g interfaceC7446g) {
        c7641e.getClass();
        interfaceC7446g.mo32272d();
        c7641e.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Envelope enqueued", new Object[0]);
    }

    /* JADX INFO: renamed from: i */
    public static /* synthetic */ void m33272i(InterfaceC7367g interfaceC7367g, ILogger iLogger, Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
        if (runnable instanceof c) {
            c cVar = (c) runnable;
            if (!AbstractC7689l.m33397f(cVar.f29783b, InterfaceC7444e.class)) {
                interfaceC7367g.mo31127x0(cVar.f29782a, cVar.f29783b);
            }
            m33268B(cVar.f29783b, true);
            iLogger.mo30530c(EnumC7422f3.WARNING, "Envelope rejected", new Object[0]);
        }
    }

    @Override // io.sentry.transport.InterfaceC7652p
    /* JADX INFO: renamed from: a */
    public void mo33277a(boolean z10) {
        this.f29777d.close();
        this.f29774a.shutdown();
        this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Shutting down", new Object[0]);
        if (z10) {
            return;
        }
        try {
            long flushTimeoutMillis = this.f29776c.getFlushTimeoutMillis();
            if (this.f29774a.awaitTermination(flushTimeoutMillis, TimeUnit.MILLISECONDS)) {
                return;
            }
            this.f29776c.getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to shutdown the async connection async sender  within " + flushTimeoutMillis + " ms. Trying to force it now.", new Object[0]);
            this.f29774a.shutdownNow();
            if (this.f29780i != null) {
                this.f29774a.getRejectedExecutionHandler().rejectedExecution(this.f29780i, this.f29774a);
            }
        } catch (InterruptedException unused) {
            this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Thread interrupted while closing the connection.", new Object[0]);
            Thread.currentThread().interrupt();
        }
    }

    @Override // io.sentry.transport.InterfaceC7652p
    /* JADX INFO: renamed from: b */
    public void mo33278b(long j10) {
        this.f29774a.m33310i(j10);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        mo33277a(false);
    }

    @Override // io.sentry.transport.InterfaceC7652p
    /* JADX INFO: renamed from: d */
    public C7662z mo33279d() {
        return this.f29777d;
    }

    @Override // io.sentry.transport.InterfaceC7652p
    /* JADX INFO: renamed from: e */
    public boolean mo33280e() {
        return (this.f29777d.m33322B() || this.f29774a.m33308g()) ? false : true;
    }

    @Override // io.sentry.transport.InterfaceC7652p
    /* JADX INFO: renamed from: h0 */
    public void mo33281h0(C7580q2 c7580q2, C6950H c6950h) {
        InterfaceC7367g interfaceC7367gM33305a = this.f29775b;
        boolean z10 = false;
        if (AbstractC7689l.m33397f(c6950h, InterfaceC7444e.class)) {
            interfaceC7367gM33305a = C7654r.m33305a();
            this.f29776c.getLogger().mo30530c(EnumC7422f3.DEBUG, "Captured Envelope is already cached", new Object[0]);
            z10 = true;
        }
        C7580q2 c7580q2M33326p = this.f29777d.m33326p(c7580q2, c6950h);
        if (c7580q2M33326p == null) {
            if (z10) {
                this.f29775b.mo31943F(c7580q2);
                return;
            }
            return;
        }
        if (AbstractC7689l.m33397f(c6950h, UncaughtExceptionHandlerIntegration.C7019a.class)) {
            c7580q2M33326p = this.f29776c.getClientReportRecorder().mo32025d(c7580q2M33326p);
        }
        Future futureSubmit = this.f29774a.submit(new c(c7580q2M33326p, c6950h, interfaceC7367gM33305a));
        if (futureSubmit == null || !futureSubmit.isCancelled()) {
            AbstractC7689l.m33399h(c6950h, InterfaceC7446g.class, new AbstractC7689l.a() { // from class: io.sentry.transport.b
                @Override // io.sentry.util.AbstractC7689l.a
                public final void accept(Object obj) {
                    C7641e.m33270g(this.f29772a, (InterfaceC7446g) obj);
                }
            });
        } else {
            this.f29776c.getClientReportRecorder().mo32023b(EnumC7390f.QUEUE_OVERFLOW, c7580q2M33326p);
        }
    }

    public C7641e(C7658v c7658v, C7725w3 c7725w3, C7662z c7662z, InterfaceC7653q interfaceC7653q, C7650n c7650n) {
        this.f29780i = null;
        this.f29774a = (C7658v) AbstractC7706w.m33458c(c7658v, "executor is required");
        this.f29775b = (InterfaceC7367g) AbstractC7706w.m33458c(c7725w3.getEnvelopeDiskCache(), "envelopeCache is required");
        this.f29776c = (C7725w3) AbstractC7706w.m33458c(c7725w3, "options is required");
        this.f29777d = (C7662z) AbstractC7706w.m33458c(c7662z, "rateLimiter is required");
        this.f29778e = (InterfaceC7653q) AbstractC7706w.m33458c(interfaceC7653q, "transportGate is required");
        this.f29779f = (C7650n) AbstractC7706w.m33458c(c7650n, "httpConnection is required");
    }
}
