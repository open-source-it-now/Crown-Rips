package io.sentry.android.core;

import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7482k;
import io.sentry.InterfaceC6975M;
import io.sentry.InterfaceC7011T1;
import io.sentry.InterfaceC7027W1;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.transport.C7662z;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import io.sentry.util.C7694p;
import java.io.Closeable;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class SendCachedEnvelopeIntegration implements InterfaceC7527p0, InterfaceC6975M.b, Closeable {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7027W1 f28008a;

    /* JADX INFO: renamed from: b */
    private final C7694p f28009b;

    /* JADX INFO: renamed from: d */
    private InterfaceC6975M f28011d;

    /* JADX INFO: renamed from: e */
    private InterfaceC7046a0 f28012e;

    /* JADX INFO: renamed from: f */
    private SentryAndroidOptions f28013f;

    /* JADX INFO: renamed from: i */
    private InterfaceC7011T1 f28014i;

    /* JADX INFO: renamed from: c */
    private final AtomicBoolean f28010c = new AtomicBoolean(false);

    /* JADX INFO: renamed from: n */
    private final AtomicBoolean f28015n = new AtomicBoolean(false);

    /* JADX INFO: renamed from: o */
    private final AtomicBoolean f28016o = new AtomicBoolean(false);

    /* JADX INFO: renamed from: p */
    private final C7678a f28017p = new C7678a();

    public SendCachedEnvelopeIntegration(InterfaceC7027W1 interfaceC7027W1, C7694p c7694p) {
        this.f28008a = (InterfaceC7027W1) AbstractC7706w.m33458c(interfaceC7027W1, "SendFireAndForgetFactory is required");
        this.f28009b = c7694p;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m31016c(SendCachedEnvelopeIntegration sendCachedEnvelopeIntegration, SentryAndroidOptions sentryAndroidOptions, InterfaceC7046a0 interfaceC7046a0) {
        sendCachedEnvelopeIntegration.getClass();
        try {
            if (sendCachedEnvelopeIntegration.f28016o.get()) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "SendCachedEnvelopeIntegration, not trying to send after closing.", new Object[0]);
                return;
            }
            if (!sendCachedEnvelopeIntegration.f28015n.getAndSet(true)) {
                InterfaceC6975M connectionStatusProvider = sentryAndroidOptions.getConnectionStatusProvider();
                sendCachedEnvelopeIntegration.f28011d = connectionStatusProvider;
                connectionStatusProvider.mo30471T0(sendCachedEnvelopeIntegration);
                sendCachedEnvelopeIntegration.f28014i = sendCachedEnvelopeIntegration.f28008a.mo30788c(interfaceC7046a0, sentryAndroidOptions);
            }
            InterfaceC6975M interfaceC6975M = sendCachedEnvelopeIntegration.f28011d;
            if (interfaceC6975M != null && interfaceC6975M.mo30469O0() == InterfaceC6975M.a.DISCONNECTED) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "SendCachedEnvelopeIntegration, no connection.", new Object[0]);
                return;
            }
            C7662z c7662zMo30553d = interfaceC7046a0.mo30553d();
            if (c7662zMo30553d != null && c7662zMo30553d.m33321A(EnumC7482k.All)) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "SendCachedEnvelopeIntegration, rate limiting active.", new Object[0]);
                return;
            }
            InterfaceC7011T1 interfaceC7011T1 = sendCachedEnvelopeIntegration.f28014i;
            if (interfaceC7011T1 == null) {
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.ERROR, "SendCachedEnvelopeIntegration factory is null.", new Object[0]);
            } else {
                interfaceC7011T1.mo30685a();
            }
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed trying to send cached events.", th);
        }
    }

    /* JADX INFO: renamed from: g */
    private void m31017g(final InterfaceC7046a0 interfaceC7046a0, final SentryAndroidOptions sentryAndroidOptions) {
        try {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f28017p.m33360a();
            try {
                Future futureSubmit = sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.O0
                    @Override // java.lang.Runnable
                    public final void run() {
                        SendCachedEnvelopeIntegration.m31016c(this.f27975a, sentryAndroidOptions, interfaceC7046a0);
                    }
                });
                if (((Boolean) this.f28009b.m33419a()).booleanValue() && this.f28010c.compareAndSet(false, true)) {
                    sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Startup Crash marker exists, blocking flush.", new Object[0]);
                    try {
                        futureSubmit.get(sentryAndroidOptions.getStartupCrashFlushTimeoutMillis(), TimeUnit.MILLISECONDS);
                    } catch (TimeoutException unused) {
                        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Synchronous send timed out, continuing in the background.", new Object[0]);
                    }
                }
                sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "SendCachedEnvelopeIntegration installed.", new Object[0]);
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
        } catch (RejectedExecutionException e10) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. Cached events will not be sent. Did you call Sentry.close()?", e10);
        } catch (Throwable th3) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. Cached events will not be sent", th3);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f28016o.set(true);
        InterfaceC6975M interfaceC6975M = this.f28011d;
        if (interfaceC6975M != null) {
            interfaceC6975M.mo30472o1(this);
        }
    }

    @Override // io.sentry.InterfaceC6975M.b
    /* JADX INFO: renamed from: h */
    public void mo30592h(InterfaceC6975M.a aVar) {
        SentryAndroidOptions sentryAndroidOptions;
        InterfaceC7046a0 interfaceC7046a0 = this.f28012e;
        if (interfaceC7046a0 == null || (sentryAndroidOptions = this.f28013f) == null || aVar == InterfaceC6975M.a.DISCONNECTED) {
            return;
        }
        m31017g(interfaceC7046a0, sentryAndroidOptions);
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f28012e = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        this.f28013f = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        if (!this.f28008a.m30789d(c7725w3.getCacheDirPath(), c7725w3.getLogger())) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.ERROR, "No cache dir path is defined in options.", new Object[0]);
        } else {
            AbstractC7691n.m33412a("SendCachedEnvelope");
            m31017g(interfaceC7046a0, this.f28013f);
        }
    }
}
