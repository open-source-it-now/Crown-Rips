package io.sentry.android.core;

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
public final class AppLifecycleIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: a */
    private final C7678a f27883a = new C7678a();

    /* JADX INFO: renamed from: b */
    volatile C7073H0 f27884b;

    /* JADX INFO: renamed from: c */
    private SentryAndroidOptions f27885c;

    /* JADX INFO: renamed from: c */
    private void m30910c() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27883a.m33360a();
        try {
            C7073H0 c7073h0 = this.f27884b;
            this.f27884b = null;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            if (c7073h0 != null) {
                AppState.m30917p().m30919B(c7073h0);
                SentryAndroidOptions sentryAndroidOptions = this.f27885c;
                if (sentryAndroidOptions != null) {
                    sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "AppLifecycleIntegration removed.", new Object[0]);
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        m30910c();
        AppState.m30917p().m30923x0();
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        SentryAndroidOptions sentryAndroidOptions = (SentryAndroidOptions) AbstractC7706w.m33458c(c7725w3 instanceof SentryAndroidOptions ? (SentryAndroidOptions) c7725w3 : null, "SentryAndroidOptions is required");
        this.f27885c = sentryAndroidOptions;
        ILogger logger = sentryAndroidOptions.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "enableSessionTracking enabled: %s", Boolean.valueOf(this.f27885c.isEnableAutoSessionTracking()));
        this.f27885c.getLogger().mo30530c(enumC7422f3, "enableAppLifecycleBreadcrumbs enabled: %s", Boolean.valueOf(this.f27885c.isEnableAppLifecycleBreadcrumbs()));
        if (this.f27885c.isEnableAutoSessionTracking() || this.f27885c.isEnableAppLifecycleBreadcrumbs()) {
            InterfaceC7411e0 interfaceC7411e0M33360a = this.f27883a.m33360a();
            try {
                if (this.f27884b != null) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                    }
                } else {
                    this.f27884b = new C7073H0(interfaceC7046a0, this.f27885c.getSessionTrackingIntervalMillis(), this.f27885c.isEnableAutoSessionTracking(), this.f27885c.isEnableAppLifecycleBreadcrumbs());
                    AppState.m30917p().m30921i(this.f27884b);
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                    }
                    c7725w3.getLogger().mo30530c(enumC7422f3, "AppLifecycleIntegration installed.", new Object[0]);
                    AbstractC7691n.m33412a("AppLifecycle");
                }
            } catch (Throwable th) {
                if (interfaceC7411e0M33360a == null) {
                    throw th;
                }
                try {
                    interfaceC7411e0M33360a.close();
                    throw th;
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                    throw th;
                }
            }
        }
    }
}
