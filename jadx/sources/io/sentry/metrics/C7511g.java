package io.sentry.metrics;

import io.sentry.C7043Z2;
import io.sentry.C7504m3;
import io.sentry.C7517n3;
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

/* JADX INFO: renamed from: io.sentry.metrics.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7511g implements InterfaceC7507c {

    /* JADX INFO: renamed from: a */
    protected final C7725w3 f29268a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7356c0 f29269b;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7405d0 f29271d;

    /* JADX INFO: renamed from: e */
    private volatile Future f29272e;

    /* JADX INFO: renamed from: f */
    private final C7678a f29273f = new C7678a();

    /* JADX INFO: renamed from: i */
    private volatile boolean f29274i = false;

    /* JADX INFO: renamed from: n */
    private volatile boolean f29275n = false;

    /* JADX INFO: renamed from: o */
    private final C7635A f29276o = new C7635A();

    /* JADX INFO: renamed from: c */
    private final Queue f29270c = new ConcurrentLinkedQueue();

    /* JADX INFO: renamed from: io.sentry.metrics.g$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class b implements Runnable {
        private b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            C7511g.this.m32466f();
        }
    }

    public C7511g(C7725w3 c7725w3, InterfaceC7356c0 interfaceC7356c0) {
        this.f29268a = c7725w3;
        this.f29269b = interfaceC7356c0;
        this.f29271d = new C7043Z2(c7725w3);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f */
    public void m32466f() {
        m32468i();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f29273f.m33360a();
        try {
            if (this.f29270c.isEmpty()) {
                this.f29274i = false;
            } else {
                m32469j(true, false);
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
    private void m32467h() {
        ArrayList arrayList = new ArrayList(1000);
        do {
            C7504m3 c7504m3 = (C7504m3) this.f29270c.poll();
            if (c7504m3 != null) {
                arrayList.add(c7504m3);
            }
            if (this.f29270c.isEmpty()) {
                break;
            }
        } while (arrayList.size() < 1000);
        if (arrayList.isEmpty()) {
            return;
        }
        this.f29269b.mo30814j(new C7517n3(arrayList));
        for (int i10 = 0; i10 < arrayList.size(); i10++) {
            this.f29276o.m33252a();
        }
    }

    /* JADX INFO: renamed from: i */
    private void m32468i() {
        do {
            m32467h();
        } while (this.f29270c.size() >= 1000);
    }

    /* JADX INFO: renamed from: j */
    private void m32469j(boolean z10, boolean z11) {
        if (!this.f29274i || z10) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f29273f.m33360a();
            try {
                Future future = this.f29272e;
                if (z10 || future == null || future.isDone() || future.isCancelled()) {
                    this.f29274i = true;
                    try {
                        this.f29272e = this.f29271d.mo30826c(new b(), z11 ? 0 : 5000);
                    } catch (RejectedExecutionException e10) {
                        this.f29274i = false;
                        this.f29268a.getLogger().mo30529b(EnumC7422f3.WARNING, "Metrics batch processor flush task rejected", e10);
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

    @Override // io.sentry.metrics.InterfaceC7507c
    /* JADX INFO: renamed from: a */
    public void mo30927a(boolean z10) {
        this.f29275n = true;
        if (z10) {
            m32469j(true, true);
            this.f29271d.submit(new Runnable() { // from class: io.sentry.metrics.f
                @Override // java.lang.Runnable
                public final void run() {
                    C7511g c7511g = this.f29267a;
                    c7511g.f29271d.mo30824a(c7511g.f29268a.getShutdownTimeoutMillis());
                }
            });
        } else {
            this.f29271d.mo30824a(this.f29268a.getShutdownTimeoutMillis());
            while (!this.f29270c.isEmpty()) {
                m32467h();
            }
        }
    }

    @Override // io.sentry.metrics.InterfaceC7507c
    /* JADX INFO: renamed from: b */
    public void mo32463b(long j10) {
        m32469j(true, true);
        try {
            this.f29276o.m33255d(j10, TimeUnit.MILLISECONDS);
        } catch (InterruptedException e10) {
            this.f29268a.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to flush metrics events", e10);
            Thread.currentThread().interrupt();
        }
    }
}
