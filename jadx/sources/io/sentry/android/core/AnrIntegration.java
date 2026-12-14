package io.sentry.android.core;

import android.content.Context;
import io.sentry.C7023V2;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7527p0;
import io.sentry.exception.C7416a;
import io.sentry.hints.InterfaceC7440a;
import io.sentry.hints.InterfaceC7457r;
import io.sentry.protocol.C7559l;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class AnrIntegration implements InterfaceC7527p0, Closeable {

    /* JADX INFO: renamed from: e */
    private static C7122c f27860e;

    /* JADX INFO: renamed from: f */
    protected static final C7678a f27861f = new C7678a();

    /* JADX INFO: renamed from: a */
    private final Context f27862a;

    /* JADX INFO: renamed from: b */
    private boolean f27863b = false;

    /* JADX INFO: renamed from: c */
    private final C7678a f27864c = new C7678a();

    /* JADX INFO: renamed from: d */
    private C7725w3 f27865d;

    /* JADX INFO: renamed from: io.sentry.android.core.AnrIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class C7053a implements InterfaceC7440a, InterfaceC7457r {

        /* JADX INFO: renamed from: a */
        private final boolean f27866a;

        C7053a(boolean z10) {
            this.f27866a = z10;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: a */
        public Long mo30894a() {
            return null;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: d */
        public boolean mo30895d() {
            return true;
        }

        @Override // io.sentry.hints.InterfaceC7440a
        /* JADX INFO: renamed from: g */
        public String mo30896g() {
            return this.f27866a ? "anr_background" : "anr_foreground";
        }
    }

    public AnrIntegration(Context context) {
        this.f27862a = AbstractC7205k0.m31348g(context);
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m30888c(AnrIntegration anrIntegration, InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions) {
        InterfaceC7411e0 interfaceC7411e0M33360a = anrIntegration.f27864c.m33360a();
        try {
            if (!anrIntegration.f27863b) {
                anrIntegration.m30892p(interfaceC7046a0, sentryAndroidOptions);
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
    private Throwable m30890h(boolean z10, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        String str = "ANR for at least " + sentryAndroidOptions.getAnrTimeoutIntervalMillis() + " ms.";
        if (z10) {
            str = "Background " + str;
        }
        ApplicationNotResponding applicationNotResponding2 = new ApplicationNotResponding(str, applicationNotResponding.m30925a());
        C7559l c7559l = new C7559l();
        c7559l.m32847r("ANR");
        return new C7416a(c7559l, applicationNotResponding2, applicationNotResponding2.m30925a(), true);
    }

    /* JADX INFO: renamed from: j */
    private void m30891j(final InterfaceC7046a0 interfaceC7046a0, final SentryAndroidOptions sentryAndroidOptions) {
        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "AnrIntegration enabled: %s", Boolean.valueOf(sentryAndroidOptions.isAnrEnabled()));
        if (sentryAndroidOptions.isAnrEnabled()) {
            AbstractC7691n.m33412a("Anr");
            try {
                sentryAndroidOptions.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.S
                    @Override // java.lang.Runnable
                    public final void run() {
                        AnrIntegration.m30888c(this.f28000a, interfaceC7046a0, sentryAndroidOptions);
                    }
                });
            } catch (Throwable th) {
                sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to start AnrIntegration on executor thread.", th);
            }
        }
    }

    /* JADX INFO: renamed from: p */
    private void m30892p(final InterfaceC7046a0 interfaceC7046a0, final SentryAndroidOptions sentryAndroidOptions) {
        InterfaceC7411e0 interfaceC7411e0M33360a = f27861f.m33360a();
        try {
            if (f27860e == null) {
                ILogger logger = sentryAndroidOptions.getLogger();
                EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
                logger.mo30530c(enumC7422f3, "ANR timeout in milliseconds: %d", Long.valueOf(sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                C7122c c7122c = new C7122c(sentryAndroidOptions.getAnrTimeoutIntervalMillis(), sentryAndroidOptions.isAnrReportInDebug(), new C7122c.a() { // from class: io.sentry.android.core.T
                    @Override // io.sentry.android.core.C7122c.a
                    /* JADX INFO: renamed from: a */
                    public final void mo31035a(ApplicationNotResponding applicationNotResponding) {
                        this.f28043a.m30893o(interfaceC7046a0, sentryAndroidOptions, applicationNotResponding);
                    }
                }, sentryAndroidOptions.getLogger(), this.f27862a);
                f27860e = c7122c;
                c7122c.start();
                sentryAndroidOptions.getLogger().mo30530c(enumC7422f3, "AnrIntegration installed.", new Object[0]);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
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

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f27864c.m33360a();
        try {
            this.f27863b = true;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            interfaceC7411e0M33360a = f27861f.m33360a();
            try {
                C7122c c7122c = f27860e;
                if (c7122c != null) {
                    c7122c.interrupt();
                    f27860e = null;
                    C7725w3 c7725w3 = this.f27865d;
                    if (c7725w3 != null) {
                        c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "AnrIntegration removed.", new Object[0]);
                    }
                }
                if (interfaceC7411e0M33360a != null) {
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
        } finally {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                }
            }
        }
    }

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public final void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        this.f27865d = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required");
        m30891j(interfaceC7046a0, (SentryAndroidOptions) c7725w3);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* JADX INFO: renamed from: o */
    public void m30893o(InterfaceC7046a0 interfaceC7046a0, SentryAndroidOptions sentryAndroidOptions, ApplicationNotResponding applicationNotResponding) {
        sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "ANR triggered with message: %s", applicationNotResponding.getMessage());
        boolean zEquals = Boolean.TRUE.equals(AppState.m30917p().m30922v());
        C7023V2 c7023v2 = new C7023V2(m30890h(zEquals, sentryAndroidOptions, applicationNotResponding));
        c7023v2.m30760C0(EnumC7422f3.ERROR);
        interfaceC7046a0.mo30570y(c7023v2, AbstractC7689l.m33394c(new C7053a(zEquals)));
    }
}
