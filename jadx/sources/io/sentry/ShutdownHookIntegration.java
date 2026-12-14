package io.sentry;

import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class ShutdownHookIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final Runtime f27744a;

    /* JADX INFO: renamed from: b */
    private Thread f27745b;

    public ShutdownHookIntegration(Runtime runtime) {
        this.f27744a = (Runtime) AbstractC7706w.m33458c(runtime, "Runtime is required");
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30667c(ShutdownHookIntegration shutdownHookIntegration, C7725w3 c7725w3) {
        shutdownHookIntegration.f27744a.addShutdownHook(shutdownHookIntegration.f27745b);
        c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "ShutdownHookIntegration installed.", new Object[0]);
        AbstractC7691n.m33412a("ShutdownHook");
    }

    /* JADX INFO: renamed from: j */
    private void m30670j(Runnable runnable) {
        try {
            runnable.run();
        } catch (IllegalStateException e10) {
            String message = e10.getMessage();
            if (message == null || !(message.equals("Shutdown in progress") || message.equals("VM already shutting down"))) {
                throw e10;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f27745b != null) {
            m30670j(new Runnable() { // from class: io.sentry.M3
                @Override // java.lang.Runnable
                public final void run() {
                    ShutdownHookIntegration shutdownHookIntegration = this.f27683a;
                    shutdownHookIntegration.f27744a.removeShutdownHook(shutdownHookIntegration.f27745b);
                }
            });
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(final InterfaceC7046a0 interfaceC7046a0, final C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        AbstractC7706w.m33458c(c7725w3, "SentryOptions is required");
        if (!c7725w3.isEnableShutdownHook()) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "enableShutdownHook is disabled.", new Object[0]);
        } else {
            this.f27745b = new Thread(new Runnable() { // from class: io.sentry.N3
                @Override // java.lang.Runnable
                public final void run() {
                    interfaceC7046a0.mo30551b(c7725w3.getFlushTimeoutMillis());
                }
            }, "sentry-shutdownhook");
            m30670j(new Runnable() { // from class: io.sentry.O3
                @Override // java.lang.Runnable
                public final void run() {
                    ShutdownHookIntegration.m30667c(this.f27692a, c7725w3);
                }
            });
        }
    }

    public ShutdownHookIntegration() {
        this(Runtime.getRuntime());
    }
}
