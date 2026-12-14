package io.sentry;

import io.sentry.clientreport.EnumC7390f;
import io.sentry.clientreport.InterfaceC7392h;
import io.sentry.hints.C7453n;
import io.sentry.hints.C7455p;
import io.sentry.logger.C7496e;
import io.sentry.logger.InterfaceC7493b;
import io.sentry.metrics.C7509e;
import io.sentry.metrics.InterfaceC7506b;
import io.sentry.protocol.C7541E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;
import io.sentry.util.AbstractC7670C;
import io.sentry.util.AbstractC7689l;
import io.sentry.util.AbstractC7706w;
import java.io.Closeable;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: renamed from: io.sentry.P1 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C6992P1 implements InterfaceC7046a0 {

    /* JADX INFO: renamed from: a */
    private final InterfaceC7035Y f27695a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC7035Y f27696b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC7035Y f27697c;

    /* JADX INFO: renamed from: d */
    private final C6992P1 f27698d;

    /* JADX INFO: renamed from: e */
    private final String f27699e;

    /* JADX INFO: renamed from: f */
    private final InterfaceC7458i f27700f;

    /* JADX INFO: renamed from: g */
    private final C7434h f27701g;

    /* JADX INFO: renamed from: h */
    private final InterfaceC7493b f27702h;

    /* JADX INFO: renamed from: i */
    private final InterfaceC7506b f27703i;

    public C6992P1(InterfaceC7035Y interfaceC7035Y, InterfaceC7035Y interfaceC7035Y2, InterfaceC7035Y interfaceC7035Y3, String str) {
        this(interfaceC7035Y, interfaceC7035Y2, interfaceC7035Y3, null, str);
    }

    /* JADX INFO: renamed from: F */
    private void m30605F(C7023V2 c7023v2) {
        m30614K().mo30385G(c7023v2);
    }

    /* JADX INFO: renamed from: G */
    private InterfaceC7035Y m30606G(InterfaceC7035Y interfaceC7035Y, InterfaceC6947G1 interfaceC6947G1) {
        if (interfaceC6947G1 != null) {
            try {
                InterfaceC7035Y interfaceC7035YM40418clone = interfaceC7035Y.m40418clone();
                interfaceC6947G1.mo30290a(interfaceC7035YM40418clone);
                return interfaceC7035YM40418clone;
            } catch (Throwable th) {
                mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error in the 'ScopeCallback' callback.", th);
            }
        }
        return interfaceC7035Y;
    }

    /* JADX INFO: renamed from: H */
    private C7574x m30607H(C7023V2 c7023v2, C6950H c6950h, InterfaceC6947G1 interfaceC6947G1) {
        C7574x c7574xMo30816l = C7574x.f29569b;
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'captureEvent' call is a no-op.", new Object[0]);
            return c7574xMo30816l;
        }
        if (c7023v2 == null) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "captureEvent called with null parameter.", new Object[0]);
            return c7574xMo30816l;
        }
        try {
            m30605F(c7023v2);
            c7574xMo30816l = m30613J().mo30816l(c7023v2, m30606G(m30614K(), interfaceC6947G1), c6950h);
            m30610N(c7574xMo30816l);
            return c7574xMo30816l;
        } catch (Throwable th) {
            mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while capturing event with id: " + c7023v2.m32353G(), th);
            return c7574xMo30816l;
        }
    }

    /* JADX INFO: renamed from: I */
    private InterfaceC7477j0 m30608I(C7423f4 c7423f4, C7439h4 c7439h4) {
        InterfaceC7477j0 interfaceC7477j0M32144u;
        AbstractC7706w.m33458c(c7423f4, "transactionContext is required");
        c7423f4.m30656t(c7439h4.m30796a());
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            interfaceC7477j0M32144u = C7420f1.m32144u();
        } else if (AbstractC7670C.m33338b(mo30559j().getIgnoredSpanOrigins(), c7423f4.m30643g())) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "Returning no-op for span origin %s as the SDK has been configured to ignore it", c7423f4.m30643g());
            interfaceC7477j0M32144u = C7420f1.m32144u();
        } else if (!mo30559j().getInstrumenter().equals(c7423f4.m30641e())) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "Returning no-op for instrumenter %s as the SDK has been configured to use instrumenter %s", c7423f4.m30641e(), mo30559j().getInstrumenter());
            interfaceC7477j0M32144u = C7420f1.m32144u();
        } else if (mo30559j().isTracingEnabled()) {
            Double dM30609L = m30609L(c7423f4);
            c7439h4.m32258j();
            C7415e4 c7415e4M32089a = mo30559j().getInternalTracesSampler().m32089a(new C6932D1(c7423f4, null, dM30609L, null));
            c7423f4.m30657u(c7415e4M32089a);
            InterfaceC7459i0 interfaceC7459i0M32261m = c7439h4.m32261m();
            if (interfaceC7459i0M32261m == null) {
                interfaceC7459i0M32261m = mo30559j().getSpanFactory();
            }
            if (c7415e4M32089a.m32127e().booleanValue() && mo30559j().isContinuousProfilingEnabled()) {
                EnumC7632t1 profileLifecycle = mo30559j().getProfileLifecycle();
                EnumC7632t1 enumC7632t1 = EnumC7632t1.TRACE;
                if (profileLifecycle == enumC7632t1 && c7423f4.m30646j().equals(C7574x.f29569b)) {
                    mo30559j().getContinuousProfiler().mo30536d(enumC7632t1, mo30559j().getInternalTracesSampler());
                }
            }
            InterfaceC7477j0 interfaceC7477j0Mo32121a = interfaceC7459i0M32261m.mo32121a(c7423f4, this, c7439h4, this.f27700f);
            if (c7415e4M32089a.m32127e().booleanValue() && c7415e4M32089a.m32124b().booleanValue()) {
                InterfaceC7483k0 transactionProfiler = mo30559j().getTransactionProfiler();
                if (!transactionProfiler.isRunning()) {
                    transactionProfiler.start();
                    transactionProfiler.mo31005b(interfaceC7477j0Mo32121a);
                } else if (c7439h4.m32263o()) {
                    transactionProfiler.mo31005b(interfaceC7477j0Mo32121a);
                }
            }
            interfaceC7477j0M32144u = interfaceC7477j0Mo32121a;
        } else {
            mo30559j().getLogger().mo30530c(EnumC7422f3.INFO, "Tracing is disabled and this 'startTransaction' returns a no-op.", new Object[0]);
            interfaceC7477j0M32144u = C7420f1.m32144u();
        }
        if (c7439h4.m32264p()) {
            interfaceC7477j0M32144u.mo30513j();
        }
        return interfaceC7477j0M32144u;
    }

    /* JADX INFO: renamed from: L */
    private Double m30609L(C7423f4 c7423f4) {
        Double dM32067i;
        C7404d c7404dM30638b = c7423f4.m30638b();
        return (c7404dM30638b == null || (dM32067i = c7404dM30638b.m32067i()) == null) ? m30614K().mo30426y().m33637c() : dM32067i;
    }

    /* JADX INFO: renamed from: N */
    private void m30610N(C7574x c7574x) {
        m30614K().mo30392N(c7574x);
    }

    /* JADX INFO: renamed from: O */
    private static void m30611O(C7725w3 c7725w3) {
        AbstractC7706w.m33458c(c7725w3, "SentryOptions is required.");
        if (c7725w3.getDsn() == null || c7725w3.getDsn().isEmpty()) {
            throw new IllegalArgumentException("Scopes requires a DSN to be instantiated. Considering using the NoOpScopes if no DSN is available.");
        }
    }

    /* JADX INFO: renamed from: J */
    public InterfaceC7356c0 m30613J() {
        return m30614K().mo30380B();
    }

    /* JADX INFO: renamed from: K */
    public InterfaceC7035Y m30614K() {
        return this.f27701g;
    }

    /* JADX INFO: renamed from: M */
    public InterfaceC7035Y m30615M() {
        return this.f27695a;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: a */
    public void mo30550a(final boolean z10) {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'close' call is a no-op.", new Object[0]);
            return;
        }
        try {
            for (InterfaceC7527p0 interfaceC7527p0 : mo30559j().getIntegrations()) {
                if (interfaceC7527p0 instanceof Closeable) {
                    try {
                        ((Closeable) interfaceC7527p0).close();
                    } catch (Throwable th) {
                        mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Failed to close the integration {}.", interfaceC7527p0, th);
                    }
                }
            }
            m30830o(new InterfaceC6947G1() { // from class: io.sentry.J1
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.clear();
                }
            });
            mo30564r(EnumC6957I1.ISOLATION, new InterfaceC6947G1() { // from class: io.sentry.K1
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.clear();
                }
            });
            mo30559j().getBackpressureMonitor().close();
            mo30559j().getTransactionProfiler().close();
            mo30559j().getContinuousProfiler().mo30533a(true);
            mo30559j().getCompositePerformanceCollector().close();
            mo30559j().getConnectionStatusProvider().close();
            final InterfaceC7405d0 executorService = mo30559j().getExecutorService();
            if (z10) {
                try {
                    executorService.submit(new Runnable() { // from class: io.sentry.L1
                        @Override // java.lang.Runnable
                        public final void run() {
                            executorService.mo30824a(this.f27658a.mo30559j().getShutdownTimeoutMillis());
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    mo30559j().getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to submit executor service shutdown task during restart. Shutting down synchronously.", e10);
                    executorService.mo30824a(mo30559j().getShutdownTimeoutMillis());
                }
            } else {
                executorService.mo30824a(mo30559j().getShutdownTimeoutMillis());
            }
            mo30564r(EnumC6957I1.CURRENT, new InterfaceC6947G1() { // from class: io.sentry.M1
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.mo30380B().mo30806a(z10);
                }
            });
            mo30564r(EnumC6957I1.ISOLATION, new InterfaceC6947G1() { // from class: io.sentry.N1
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.mo30380B().mo30806a(z10);
                }
            });
            mo30564r(EnumC6957I1.GLOBAL, new InterfaceC6947G1() { // from class: io.sentry.O1
                @Override // io.sentry.InterfaceC6947G1
                /* JADX INFO: renamed from: a */
                public final void mo30290a(InterfaceC7035Y interfaceC7035Y) {
                    interfaceC7035Y.mo30380B().mo30806a(z10);
                }
            });
        } catch (Throwable th2) {
            mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while closing the Scopes.", th2);
        }
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: b */
    public void mo30551b(long j10) {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'flush' call is a no-op.", new Object[0]);
            return;
        }
        try {
            m30613J().mo30807b(j10);
        } catch (Throwable th) {
            mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error in the 'client.flush'.", th);
        }
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: c */
    public void mo30552c(C7410e c7410e) {
        mo30555f(c7410e, new C6950H());
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: d */
    public C7662z mo30553d() {
        return m30613J().mo30809d();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: e */
    public boolean mo30554e() {
        return m30613J().mo31905e();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: f */
    public void mo30555f(C7410e c7410e, C6950H c6950h) {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'addBreadcrumb' call is a no-op.", new Object[0]);
        } else if (c7410e == null) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "addBreadcrumb called with null parameter.", new Object[0]);
        } else {
            m30614K().mo30407f(c7410e, c6950h);
        }
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: g */
    public C7574x mo30556g(C7580q2 c7580q2, C6950H c6950h) {
        AbstractC7706w.m33458c(c7580q2, "SentryEnvelope is required.");
        C7574x c7574x = C7574x.f29569b;
        if (isEnabled()) {
            try {
                C7574x c7574xMo30811g = m30613J().mo30811g(c7580q2, c6950h);
                if (c7574xMo30811g != null) {
                    return c7574xMo30811g;
                }
            } catch (Throwable th) {
                mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while capturing envelope.", th);
            }
        } else {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'captureEnvelope' call is a no-op.", new Object[0]);
        }
        return c7574x;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: h */
    public void mo30557h(Throwable th, InterfaceC7435h0 interfaceC7435h0, String str) {
        m30614K().mo30409h(th, interfaceC7435h0, str);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: i */
    public InterfaceC7477j0 mo30558i(C7423f4 c7423f4, C7439h4 c7439h4) {
        return m30608I(c7423f4, c7439h4);
    }

    @Override // io.sentry.InterfaceC7046a0
    public boolean isEnabled() {
        return m30613J().isEnabled();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: j */
    public C7725w3 mo30559j() {
        return this.f27701g.mo30411j();
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: l */
    public InterfaceC7477j0 mo30560l() {
        if (isEnabled()) {
            return m30614K().mo30413l();
        }
        mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'getTransaction' call is a no-op.", new Object[0]);
        return null;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: m */
    public void mo30561m() {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'endSession' call is a no-op.", new Object[0]);
            return;
        }
        C6974L3 c6974l3Mo30414m = m30614K().mo30414m();
        if (c6974l3Mo30414m != null) {
            m30613J().mo30808c(c6974l3Mo30414m, AbstractC7689l.m33394c(new C7453n()));
        }
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: n */
    public void mo30562n() {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'startSession' call is a no-op.", new Object[0]);
            return;
        }
        C6937E1.d dVarMo30415n = m30614K().mo30415n();
        if (dVarMo30415n == null) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Session could not be started.", new Object[0]);
            return;
        }
        if (dVarMo30415n.m30432b() != null) {
            m30613J().mo30808c(dVarMo30415n.m30432b(), AbstractC7689l.m33394c(new C7453n()));
        }
        m30613J().mo30808c(dVarMo30415n.m30431a(), AbstractC7689l.m33394c(new C7455p()));
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: p */
    public Boolean mo30563p() {
        return C7516n2.m32479a().m32480b(mo30559j().getCacheDirPath(), !mo30559j().isEnableAutoSessionTracking());
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: r */
    public void mo30564r(EnumC6957I1 enumC6957I1, InterfaceC6947G1 interfaceC6947G1) {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'configureScope' call is a no-op.", new Object[0]);
            return;
        }
        try {
            interfaceC6947G1.mo30290a(this.f27701g.m32237e(enumC6957I1));
        } catch (Throwable th) {
            mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error in the 'configureScope' callback.", th);
        }
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: s */
    public C7574x mo30565s(C7730x3 c7730x3, C6950H c6950h) {
        C7574x c7574x = C7574x.f29569b;
        if (isEnabled()) {
            try {
                return m30613J().mo30812h(c7730x3, m30614K(), c6950h);
            } catch (Throwable th) {
                mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while capturing replay", th);
            }
        } else {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'captureReplay' call is a no-op.", new Object[0]);
        }
        return c7574x;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: t */
    public InterfaceC7035Y mo30566t() {
        return this.f27697c;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: u */
    public C7574x mo30567u(C7541E c7541e, C7360c4 c7360c4, C6950H c6950h, C7712v1 c7712v1) {
        C7541E c7541e2;
        AbstractC7706w.m33458c(c7541e, "transaction is required");
        C7574x c7574x = C7574x.f29569b;
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
        } else if (!c7541e.m32630q0()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Transaction: %s is not finished and this 'captureTransaction' call is a no-op.", c7541e.m32353G());
        } else if (Boolean.TRUE.equals(Boolean.valueOf(c7541e.m32631r0()))) {
            try {
                c7541e2 = c7541e;
                try {
                    return m30613J().mo30813i(c7541e2, c7360c4, m30614K(), c6950h, c7712v1);
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while capturing transaction with id: " + c7541e2.m32353G(), th2);
                    return c7574x;
                }
            } catch (Throwable th3) {
                th = th3;
                c7541e2 = c7541e;
            }
        } else {
            mo30559j().getLogger().mo30530c(EnumC7422f3.DEBUG, "Transaction %s was dropped due to sampling decision.", c7541e.m32353G());
            if (mo30559j().getBackpressureMonitor().mo31902a() > 0) {
                InterfaceC7392h clientReportRecorder = mo30559j().getClientReportRecorder();
                EnumC7390f enumC7390f = EnumC7390f.BACKPRESSURE;
                clientReportRecorder.mo32022a(enumC7390f, EnumC7482k.Transaction);
                mo30559j().getClientReportRecorder().mo32024c(enumC7390f, EnumC7482k.Span, c7541e.m32628o0().size() + 1);
            } else {
                InterfaceC7392h clientReportRecorder2 = mo30559j().getClientReportRecorder();
                EnumC7390f enumC7390f2 = EnumC7390f.SAMPLE_RATE;
                clientReportRecorder2.mo32022a(enumC7390f2, EnumC7482k.Transaction);
                mo30559j().getClientReportRecorder().mo32024c(enumC7390f2, EnumC7482k.Span, c7541e.m32628o0().size() + 1);
            }
        }
        return c7574x;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: v */
    public C7574x mo30568v(C7584r1 c7584r1) {
        AbstractC7706w.m33458c(c7584r1, "profilingContinuousData is required");
        C7574x c7574x = C7574x.f29569b;
        if (isEnabled()) {
            try {
                return m30613J().mo30815k(c7584r1, m30615M());
            } catch (Throwable th) {
                mo30559j().getLogger().mo30529b(EnumC7422f3.ERROR, "Error while capturing profile chunk with id: " + c7584r1.m32983n(), th);
            }
        } else {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Instance is disabled and this 'captureTransaction' call is a no-op.", new Object[0]);
        }
        return c7574x;
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: x */
    public InterfaceC7046a0 mo30569x(String str) {
        return new C6992P1(this.f27695a.m40418clone(), this.f27696b.m40418clone(), this.f27697c, this, str);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: y */
    public C7574x mo30570y(C7023V2 c7023v2, C6950H c6950h) {
        return m30607H(c7023v2, c6950h, null);
    }

    private C6992P1(InterfaceC7035Y interfaceC7035Y, InterfaceC7035Y interfaceC7035Y2, InterfaceC7035Y interfaceC7035Y3, C6992P1 c6992p1, String str) {
        this.f27701g = new C7434h(interfaceC7035Y3, interfaceC7035Y2, interfaceC7035Y);
        this.f27695a = interfaceC7035Y;
        this.f27696b = interfaceC7035Y2;
        this.f27697c = interfaceC7035Y3;
        this.f27698d = c6992p1;
        this.f27699e = str;
        C7725w3 c7725w3Mo30559j = mo30559j();
        m30611O(c7725w3Mo30559j);
        this.f27700f = c7725w3Mo30559j.getCompositePerformanceCollector();
        this.f27702h = new C7496e(this);
        this.f27703i = new C7509e(this);
    }

    @Override // io.sentry.InterfaceC7046a0
    /* JADX INFO: renamed from: clone, reason: merged with bridge method [inline-methods] */
    public InterfaceC7004S m40411clone() {
        if (!isEnabled()) {
            mo30559j().getLogger().mo30530c(EnumC7422f3.WARNING, "Disabled Scopes cloned.", new Object[0]);
        }
        return new C6970L(mo30569x("scopes clone"));
    }
}
