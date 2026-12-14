package io.sentry.logger;

import io.sentry.C7043Z2;
import io.sentry.C7438h3;
import io.sentry.C7480j3;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7356c0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.transport.C7635A;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Queue;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.logger.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7498g implements InterfaceC7494c {

    /* JADX INFO: renamed from: a */
    protected final C7725w3 f29236a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7356c0 f29237b;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7405d0 f29239d;

    /* JADX INFO: renamed from: e */
    private volatile Future f29240e;

    /* JADX INFO: renamed from: f */
    private final C7678a f29241f = new C7678a();

    /* JADX INFO: renamed from: i */
    private volatile boolean f29242i = false;

    /* JADX INFO: renamed from: n */
    private volatile boolean f29243n = false;

    /* JADX INFO: renamed from: o */
    private final C7635A f29244o = new C7635A();

    /* JADX INFO: renamed from: c */
    private final Queue f29238c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: io.sentry.logger.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7498g.this.m32425f();
        }
    }

    public C7498g(C7725w3 c7725w3, InterfaceC7356c0 interfaceC7356c0) {
        this.f29236a = c7725w3;
        this.f29237b = interfaceC7356c0;
        this.f29239d = new C7043Z2(c7725w3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m32425f() {
        m32427i();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29241f.m33360a();
        try {
            if (this.f29238c.isEmpty()) {
                this.f29242i = false;
            } else {
                m32428j(true, false);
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

    /* JADX INFO: renamed from: h */
    private void m32426h() {
        ArrayList arrayList = new ArrayList(100);
        do {
            C7438h3 c7438h3 = (C7438h3) this.f29238c.poll();
            if (c7438h3 != null) {
                arrayList.add(c7438h3);
            }
            if (this.f29238c.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 100);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f29237b.mo30810f(new C7480j3(arrayList));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            this.f29244o.m33252a();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m32427i() {
        do {
            m32426h();
        } while (this.f29238c.size() >= 100);
    }

    /* JADX INFO: renamed from: j */
    private void m32428j(boolean z10, boolean z11) {
        if (!this.f29242i || z10) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29241f.m33360a();
            try {
                Future future = this.f29240e;
                if (z10 || future == null || future.isDone() || future.isCancelled()) {
                    this.f29242i = true;
                    try {
                        this.f29240e = this.f29239d.mo30826c(new b(), z11 ? 0 : 5000);
                    } catch (RejectedExecutionException e10) {
                        this.f29242i = false;
                        this.f29236a.getLogger().mo30529b(EnumC7422f3.WARNING, "Logs batch processor flush task rejected", e10);
                    }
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
    }

    @Override // io.sentry.logger.InterfaceC7494c
    /* JADX INFO: renamed from: a */
    public void mo30850a(boolean z10) {
        this.f29243n = true;
        if (z10) {
            m32428j(true, true);
            this.f29239d.submit(new Runnable() { // from class: io.sentry.logger.f
                @Override // java.lang.Runnable
                public final void run() {
                    C7498g c7498g = this.f29235a;
                    c7498g.f29239d.mo30824a(c7498g.f29236a.getShutdownTimeoutMillis());
                }
            });
        } else {
            this.f29239d.mo30824a(this.f29236a.getShutdownTimeoutMillis());
            while (!this.f29238c.isEmpty()) {
                m32426h();
            }
        }
    }

    @Override // io.sentry.logger.InterfaceC7494c
    /* JADX INFO: renamed from: b */
    public void mo32422b(long j10) {
        m32428j(true, true);
        try {
            this.f29244o.m33255d(j10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            this.f29236a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to flush log events", e10);
            Thread.currentThread().interrupt();
        }
    }
}
