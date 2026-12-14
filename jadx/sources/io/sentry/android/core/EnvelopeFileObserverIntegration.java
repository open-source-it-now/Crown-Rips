package io.sentry.android.core;

import io.sentry.C7522o1;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class EnvelopeFileObserverIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private FileObserverC7240w0 f27902a;

    /* JADX INFO: renamed from: b */
    private ILogger f27903b;

    /* JADX INFO: renamed from: c */
    private boolean f27904c = false;

    /* JADX INFO: renamed from: d */
    protected final C7678a f27905d = new C7678a();

    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class OutboxEnvelopeFileObserverIntegration extends EnvelopeFileObserverIntegration {
        private OutboxEnvelopeFileObserverIntegration() {
        }

        @Override // io.sentry.android.core.EnvelopeFileObserverIntegration
        /* JADX INFO: renamed from: h */
        protected String mo30944h(C7725w3 c7725w3) {
            return c7725w3.getOutboxPath();
        }
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30941c(EnvelopeFileObserverIntegration envelopeFileObserverIntegration, InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3, String str) {
        InterfaceC7411e0 interfaceC7411e0M33360a = envelopeFileObserverIntegration.f27905d.m33360a();
        try {
            if (!envelopeFileObserverIntegration.f27904c) {
                envelopeFileObserverIntegration.m30943j(interfaceC7046a0, c7725w3, str);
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

    /* JADX INFO: renamed from: g */
    public static EnvelopeFileObserverIntegration m30942g() {
        return new OutboxEnvelopeFileObserverIntegration();
    }

    /* JADX INFO: renamed from: j */
    private void m30943j(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3, String str) {
        FileObserverC7240w0 fileObserverC7240w0 = new FileObserverC7240w0(str, new C7522o1(interfaceC7046a0, c7725w3.getEnvelopeReader(), c7725w3.getSerializer(), c7725w3.getLogger(), c7725w3.getFlushTimeoutMillis(), c7725w3.getMaxQueueSize()), c7725w3.getLogger(), c7725w3.getFlushTimeoutMillis());
        this.f27902a = fileObserverC7240w0;
        try {
            fileObserverC7240w0.startWatching();
            c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "EnvelopeFileObserverIntegration installed.", new Object[0]);
            AbstractC7691n.m33412a("EnvelopeFileObserver");
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to initialize EnvelopeFileObserverIntegration.", th);
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27905d.m33360a();
        try {
            this.f27904c = true;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            FileObserverC7240w0 fileObserverC7240w0 = this.f27902a;
            if (fileObserverC7240w0 != null) {
                fileObserverC7240w0.stopWatching();
                ILogger iLogger = this.f27903b;
                if (iLogger != null) {
                    iLogger.mo30530c(EnumC7422f3.DEBUG, "EnvelopeFileObserverIntegration removed.", new Object[0]);
                }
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
    abstract String mo30944h(C7725w3 c7725w3);

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public final void mo30671i(final InterfaceC7046a0 interfaceC7046a0, final C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        AbstractC7706w.m33458c(c7725w3, "SentryOptions is required");
        this.f27903b = c7725w3.getLogger();
        final String strMo30944h = mo30944h(c7725w3);
        if (strMo30944h == null) {
            this.f27903b.mo30530c(EnumC7422f3.WARNING, "Null given as a path to EnvelopeFileObserverIntegration. Nothing will be registered.", new Object[0]);
            return;
        }
        this.f27903b.mo30530c(EnumC7422f3.DEBUG, "Registering EnvelopeFileObserverIntegration for path: %s", strMo30944h);
        try {
            c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.x0
                @Override // java.lang.Runnable
                public final void run() {
                    EnvelopeFileObserverIntegration.m30941c(this.f28481a, interfaceC7046a0, c7725w3, strMo30944h);
                }
            });
        } catch (Throwable th) {
            this.f27903b.mo30529b(EnumC7422f3.DEBUG, "Failed to start EnvelopeFileObserverIntegration on executor thread.", th);
        }
    }
}
