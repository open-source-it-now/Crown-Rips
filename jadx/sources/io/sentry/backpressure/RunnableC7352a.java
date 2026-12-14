package io.sentry.backpressure;

import com.google.firebase.messaging.ServiceStarter;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.util.C7678a;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: io.sentry.backpressure.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class RunnableC7352a implements InterfaceC7353b, Runnable {

    /* JADX INFO: renamed from: a */
    private final C7725w3 f28951a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7046a0 f28952b;

    /* JADX INFO: renamed from: c */
    private int f28953c = 0;

    /* JADX INFO: renamed from: d */
    private volatile Future f28954d = null;

    /* JADX INFO: renamed from: e */
    private final C7678a f28955e = new C7678a();

    public RunnableC7352a(C7725w3 c7725w3, InterfaceC7046a0 interfaceC7046a0) {
        this.f28951a = c7725w3;
        this.f28952b = interfaceC7046a0;
    }

    /* JADX INFO: renamed from: c */
    private boolean m31900c() {
        return this.f28952b.mo30554e();
    }

    /* JADX INFO: renamed from: d */
    private void m31901d(int i10) {
        InterfaceC7405d0 executorService = this.f28951a.getExecutorService();
        if (executorService.isClosed()) {
            return;
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28955e.m33360a();
        try {
            try {
                this.f28954d = executorService.mo30826c(this, i10);
            } catch (RejectedExecutionException e10) {
                this.f28951a.getLogger().mo30529b(EnumC7422f3.WARNING, "Backpressure monitor reschedule task rejected", e10);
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

    @Override // io.sentry.backpressure.InterfaceC7353b
    /* JADX INFO: renamed from: a */
    public int mo31902a() {
        return this.f28953c;
    }

    /* JADX INFO: renamed from: b */
    void m31903b() {
        if (m31900c()) {
            if (this.f28953c > 0) {
                this.f28951a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Health check positive, reverting to normal sampling.", new Object[0]);
            }
            this.f28953c = 0;
        } else {
            int i10 = this.f28953c;
            if (i10 < 10) {
                this.f28953c = i10 + 1;
                this.f28951a.getLogger().mo30530c(EnumC7422f3.DEBUG, "Health check negative, downsampling with a factor of %d", Integer.valueOf(this.f28953c));
            }
        }
    }

    @Override // io.sentry.backpressure.InterfaceC7353b
    public void close() {
        Future future = this.f28954d;
        if (future != null) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f28955e.m33360a();
            try {
                future.cancel(true);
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

    @Override // java.lang.Runnable
    public void run() {
        m31903b();
        m31901d(10000);
    }

    @Override // io.sentry.backpressure.InterfaceC7353b
    public void start() {
        m31901d(ServiceStarter.ERROR_UNKNOWN);
    }
}
