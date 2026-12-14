package io.sentry;

import io.sentry.exception.C7416a;
import io.sentry.hints.AbstractC7443d;
import io.sentry.hints.EnumC7447h;
import io.sentry.hints.InterfaceC7452m;
import io.sentry.hints.InterfaceC7457r;
import io.sentry.protocol.C7559l;
import io.sentry.protocol.C7574x;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7691n;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7678a;
import java.io.Closeable;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class UncaughtExceptionHandlerIntegration implements InterfaceC7527p0, Thread.UncaughtExceptionHandler, Closeable {

    /* JADX INFO: renamed from: f */
    private static final C7678a f27767f = new C7678a();

    /* JADX INFO: renamed from: a */
    private Thread.UncaughtExceptionHandler f27768a;

    /* JADX INFO: renamed from: b */
    private InterfaceC7046a0 f27769b;

    /* JADX INFO: renamed from: c */
    private C7725w3 f27770c;

    /* JADX INFO: renamed from: d */
    private boolean f27771d;

    /* JADX INFO: renamed from: e */
    private final InterfaceC7463i4 f27772e;

    /* JADX INFO: renamed from: io.sentry.UncaughtExceptionHandlerIntegration$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C7019a extends AbstractC7443d implements InterfaceC7452m, InterfaceC7457r {

        /* JADX INFO: renamed from: d */
        private final AtomicReference f27773d;

        public C7019a(long j10, ILogger iLogger) {
            super(j10, iLogger);
            this.f27773d = new AtomicReference();
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: f */
        public boolean mo30744f(C7574x c7574x) {
            C7574x c7574x2 = (C7574x) this.f27773d.get();
            return c7574x2 != null && c7574x2.equals(c7574x);
        }

        @Override // io.sentry.hints.InterfaceC7445f
        /* JADX INFO: renamed from: h */
        public void mo30745h(C7574x c7574x) {
            this.f27773d.set(c7574x);
        }
    }

    public UncaughtExceptionHandlerIntegration() {
        this(InterfaceC7463i4.a.m32279c());
    }

    /* JADX INFO: renamed from: c */
    static Throwable m30741c(Thread thread, Throwable th) {
        C7559l c7559l = new C7559l();
        c7559l.m32843n(Boolean.FALSE);
        c7559l.m32847r("UncaughtExceptionHandler");
        return new C7416a(c7559l, th, thread);
    }

    /* JADX INFO: renamed from: g */
    private void m30742g(Thread.UncaughtExceptionHandler uncaughtExceptionHandler) {
        m30743h(uncaughtExceptionHandler, new HashSet());
    }

    /* JADX INFO: renamed from: h */
    private void m30743h(Thread.UncaughtExceptionHandler uncaughtExceptionHandler, Set set) {
        if (uncaughtExceptionHandler == null) {
            C7725w3 c7725w3 = this.f27770c;
            if (c7725w3 != null) {
                c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "Found no UncaughtExceptionHandler to remove.", new Object[0]);
                return;
            }
            return;
        }
        if (!set.add(uncaughtExceptionHandler)) {
            C7725w3 c7725w4 = this.f27770c;
            if (c7725w4 != null) {
                c7725w4.getLogger().mo30530c(EnumC7422f3.WARNING, "Cycle detected in UncaughtExceptionHandler chain while removing handler.", new Object[0]);
                return;
            }
            return;
        }
        if (uncaughtExceptionHandler instanceof UncaughtExceptionHandlerIntegration) {
            UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandler;
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = uncaughtExceptionHandlerIntegration.f27768a;
            if (this != uncaughtExceptionHandler2) {
                m30743h(uncaughtExceptionHandler2, set);
                return;
            }
            uncaughtExceptionHandlerIntegration.f27768a = this.f27768a;
            C7725w3 c7725w5 = this.f27770c;
            if (c7725w5 != null) {
                c7725w5.getLogger().mo30530c(EnumC7422f3.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        InterfaceC7411e0 interfaceC7411e0M33360a = f27767f.m33360a();
        try {
            if (this == this.f27772e.mo32278b()) {
                this.f27772e.mo32277a(this.f27768a);
                C7725w3 c7725w3 = this.f27770c;
                if (c7725w3 != null) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.DEBUG, "UncaughtExceptionHandlerIntegration removed.", new Object[0]);
                }
            } else {
                m30742g(this.f27772e.mo32278b());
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

    @Override // io.sentry.InterfaceC7527p0
    /* JADX INFO: renamed from: i */
    public final void mo30671i(InterfaceC7046a0 interfaceC7046a0, C7725w3 c7725w3) {
        if (this.f27771d) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.ERROR, "Attempt to register a UncaughtExceptionHandlerIntegration twice.", new Object[0]);
            return;
        }
        this.f27771d = true;
        this.f27769b = (InterfaceC7046a0) AbstractC7706w.m33458c(interfaceC7046a0, "Scopes are required");
        C7725w3 c7725w4 = (C7725w3) AbstractC7706w.m33458c(c7725w3, "SentryOptions is required");
        this.f27770c = c7725w4;
        ILogger logger = c7725w4.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
        logger.mo30530c(enumC7422f3, "UncaughtExceptionHandlerIntegration enabled: %s", Boolean.valueOf(this.f27770c.isEnableUncaughtExceptionHandler()));
        if (this.f27770c.isEnableUncaughtExceptionHandler()) {
            InterfaceC7411e0 interfaceC7411e0M33360a = f27767f.m33360a();
            try {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandlerMo32278b = this.f27772e.mo32278b();
                if (uncaughtExceptionHandlerMo32278b != null) {
                    this.f27770c.getLogger().mo30530c(enumC7422f3, "default UncaughtExceptionHandler class='" + uncaughtExceptionHandlerMo32278b.getClass().getName() + "'", new Object[0]);
                    if (uncaughtExceptionHandlerMo32278b instanceof UncaughtExceptionHandlerIntegration) {
                        UncaughtExceptionHandlerIntegration uncaughtExceptionHandlerIntegration = (UncaughtExceptionHandlerIntegration) uncaughtExceptionHandlerMo32278b;
                        if (uncaughtExceptionHandlerIntegration.f27769b == null || interfaceC7046a0.mo30566t() != uncaughtExceptionHandlerIntegration.f27769b.mo30566t()) {
                            this.f27768a = uncaughtExceptionHandlerMo32278b;
                        } else {
                            this.f27768a = uncaughtExceptionHandlerIntegration.f27768a;
                        }
                    } else {
                        this.f27768a = uncaughtExceptionHandlerMo32278b;
                    }
                }
                this.f27772e.mo32277a(this);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                }
                this.f27770c.getLogger().mo30530c(enumC7422f3, "UncaughtExceptionHandlerIntegration installed.", new Object[0]);
                AbstractC7691n.m33412a("UncaughtExceptionHandler");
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

    @Override // java.lang.Thread.UncaughtExceptionHandler
    public void uncaughtException(Thread thread, Throwable th) {
        C7725w3 c7725w3 = this.f27770c;
        if (c7725w3 == null || this.f27769b == null) {
            return;
        }
        c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Uncaught exception received.", new Object[0]);
        try {
            C7019a c7019a = new C7019a(this.f27770c.getFlushTimeoutMillis(), this.f27770c.getLogger());
            C7023V2 c7023v2 = new C7023V2(m30741c(thread, th));
            c7023v2.m30760C0(EnumC7422f3.FATAL);
            if (this.f27769b.mo30560l() == null && c7023v2.m32353G() != null) {
                c7019a.mo30745h(c7023v2.m32353G());
            }
            C6950H c6950hM33394c = AbstractC7689l.m33394c(c7019a);
            boolean zEquals = this.f27769b.mo30570y(c7023v2, c6950hM33394c).equals(C7574x.f29569b);
            EnumC7447h enumC7447hM33395d = AbstractC7689l.m33395d(c6950hM33394c);
            if ((!zEquals || EnumC7447h.MULTITHREADED_DEDUPLICATION.equals(enumC7447hM33395d)) && !c7019a.mo31484e()) {
                this.f27770c.getLogger().mo30530c(EnumC7422f3.WARNING, "Timed out waiting to flush event to disk before crashing. Event: %s", c7023v2.m32353G());
            }
        } catch (Throwable th2) {
            this.f27770c.getLogger().mo30529b(EnumC7422f3.ERROR, "Error sending uncaught exception to Sentry.", th2);
        }
        if (this.f27768a != null) {
            this.f27770c.getLogger().mo30530c(EnumC7422f3.INFO, "Invoking inner uncaught exception handler.", new Object[0]);
            this.f27768a.uncaughtException(thread, th);
        } else if (this.f27770c.isPrintUncaughtStackTrace()) {
            th.printStackTrace();
        }
    }

    UncaughtExceptionHandlerIntegration(InterfaceC7463i4 interfaceC7463i4) {
        this.f27771d = false;
        this.f27772e = (InterfaceC7463i4) AbstractC7706w.m33458c(interfaceC7463i4, "threadAdapter is required.");
    }
}
