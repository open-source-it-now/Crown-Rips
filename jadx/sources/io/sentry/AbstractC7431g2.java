package io.sentry;

import com.google.android.gms.common.Scopes;
import io.sentry.backpressure.C7354c;
import io.sentry.backpressure.RunnableC7352a;
import io.sentry.cache.C7366f;
import io.sentry.cache.C7380t;
import io.sentry.config.AbstractC7401g;
import io.sentry.internal.debugmeta.C7466b;
import io.sentry.internal.debugmeta.C7467c;
import io.sentry.internal.modules.C7470a;
import io.sentry.internal.modules.C7472c;
import io.sentry.internal.modules.C7474e;
import io.sentry.internal.modules.C7475f;
import io.sentry.internal.modules.InterfaceC7471b;
import io.sentry.opentelemetry.AbstractC7525a;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7654r;
import io.sentry.util.AbstractC7669B;
import io.sentry.util.AbstractC7681d;
import io.sentry.util.AbstractC7686i;
import io.sentry.util.AbstractC7690m;
import io.sentry.util.AbstractC7708y;
import io.sentry.util.C7678a;
import io.sentry.util.C7699s;
import io.sentry.util.runtime.InterfaceC7697a;
import io.sentry.util.thread.C7702b;
import io.sentry.util.thread.C7703c;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileOutputStream;
import java.io.OutputStreamWriter;
import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: io.sentry.g2 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7431g2 {

    /* JADX INFO: renamed from: a */
    private static volatile InterfaceC7347b0 f29126a = C7026W0.m30783c();

    /* JADX INFO: renamed from: b */
    private static volatile InterfaceC7046a0 f29127b = C7015U0.m30733A();

    /* JADX INFO: renamed from: c */
    private static final InterfaceC7035Y f29128c = new C6937E1(C7725w3.empty());

    /* JADX INFO: renamed from: d */
    private static volatile boolean f29129d = false;

    /* JADX INFO: renamed from: e */
    private static final Charset f29130e = Charset.forName("UTF-8");

    /* JADX INFO: renamed from: f */
    private static final long f29131f = System.currentTimeMillis();

    /* JADX INFO: renamed from: g */
    private static final C7678a f29132g = new C7678a();

    /* JADX INFO: renamed from: io.sentry.g2$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface a {
        /* JADX INFO: renamed from: a */
        void mo31006a(C7725w3 c7725w3);
    }

    /* JADX INFO: renamed from: A */
    private static void m32183A(C7725w3 c7725w3) {
        AbstractC7525a.m32512c(c7725w3, new C7699s());
        if (EnumC7581q3.OFF == c7725w3.getOpenTelemetryMode()) {
            c7725w3.setSpanFactory(new C7526p());
        }
        m32186D(c7725w3);
        AbstractC7525a.m32510a(c7725w3);
    }

    /* JADX INFO: renamed from: B */
    private static void m32184B(C7725w3 c7725w3) {
        AbstractC7690m.m33408c(c7725w3);
        AbstractC7690m.m33407b(c7725w3);
    }

    /* JADX INFO: renamed from: C */
    private static void m32185C(C7725w3 c7725w3) {
        if (c7725w3.isDebug() && (c7725w3.getLogger() instanceof C6981N0)) {
            c7725w3.setLogger(new C7351b4());
        }
    }

    /* JADX INFO: renamed from: D */
    private static void m32186D(C7725w3 c7725w3) {
        m32216u().close();
        if (EnumC7581q3.OFF == c7725w3.getOpenTelemetryMode()) {
            f29126a = new C7520o();
        } else {
            f29126a = AbstractC7001R1.m30662a(new C7699s(), C6981N0.m30595e());
        }
    }

    /* JADX INFO: renamed from: E */
    public static Boolean m32187E() {
        return m32213r().mo30563p();
    }

    /* JADX INFO: renamed from: F */
    public static boolean m32188F() {
        return m32213r().isEnabled();
    }

    /* JADX INFO: renamed from: G */
    public static boolean m32189G() {
        return m32213r().mo30554e();
    }

    /* JADX INFO: renamed from: H */
    private static void m32190H(C7725w3 c7725w3) {
        try {
            c7725w3.getExecutorService().submit(new RunnableC6946G0(c7725w3));
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to move previous session.", th);
        }
    }

    /* JADX INFO: renamed from: I */
    private static void m32191I(final C7725w3 c7725w3) {
        try {
            c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.f2
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC7431g2.m32199d(c7725w3);
                }
            });
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to notify options observers.", th);
        }
    }

    /* JADX INFO: renamed from: J */
    private static boolean m32192J(C7725w3 c7725w3) {
        if (c7725w3.isEnableExternalConfiguration()) {
            c7725w3.merge(C6935E.m30291g(AbstractC7401g.m32043a(), c7725w3.getLogger()));
        }
        String dsn = c7725w3.getDsn();
        if (!c7725w3.isEnabled() || (dsn != null && dsn.isEmpty())) {
            m32206k();
            return false;
        }
        if (dsn == null) {
            throw new IllegalArgumentException("DSN is required. Use empty string or set enabled to false in SentryOptions to disable SDK.");
        }
        c7725w3.retrieveParsedDsn();
        return true;
    }

    /* JADX INFO: renamed from: K */
    private static C7415e4 m32193K(C7725w3 c7725w3) {
        C7423f4 c7423f4 = new C7423f4("app.launch", Scopes.PROFILE);
        c7423f4.m32148B(true);
        return c7725w3.getInternalTracesSampler().m32089a(new C6932D1(c7423f4, null, Double.valueOf(AbstractC7669B.m33335a().m33466c()), null));
    }

    /* JADX INFO: renamed from: L */
    public static void m32194L() {
        m32213r().mo30562n();
    }

    /* JADX INFO: renamed from: M */
    public static InterfaceC7477j0 m32195M(C7423f4 c7423f4, C7439h4 c7439h4) {
        return m32213r().mo30558i(c7423f4, c7439h4);
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ void m32196a(C7725w3 c7725w3) {
        String cacheDirPathWithoutDsn = c7725w3.getCacheDirPathWithoutDsn();
        if (cacheDirPathWithoutDsn != null) {
            File file = new File(cacheDirPathWithoutDsn, "app_start_profiling_config");
            try {
                AbstractC7686i.m33389a(file);
                if (c7725w3.isEnableAppStartProfiling() || c7725w3.isStartProfilerOnAppStart()) {
                    if (!c7725w3.isStartProfilerOnAppStart() && !c7725w3.isTracingEnabled()) {
                        c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Tracing is disabled and app start profiling will not start.", new Object[0]);
                        return;
                    }
                    if (file.createNewFile()) {
                        C7437h2 c7437h2 = new C7437h2(c7725w3, c7725w3.isEnableAppStartProfiling() ? m32193K(c7725w3) : new C7415e4(Boolean.FALSE));
                        FileOutputStream fileOutputStream = new FileOutputStream(file);
                        try {
                            BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(fileOutputStream, f29130e));
                            try {
                                c7725w3.getSerializer().mo30263a(c7437h2, bufferedWriter);
                                bufferedWriter.close();
                                fileOutputStream.close();
                            } catch (Throwable th) {
                                try {
                                    bufferedWriter.close();
                                } catch (Throwable th2) {
                                    th.addSuppressed(th2);
                                }
                                throw th;
                            }
                        } catch (Throwable th3) {
                            try {
                                fileOutputStream.close();
                            } catch (Throwable th4) {
                                th3.addSuppressed(th4);
                            }
                            throw th3;
                        }
                    }
                }
            } catch (Throwable th5) {
                c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Unable to create app start profiling config file. ", th5);
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m32199d(C7725w3 c7725w3) {
        for (InterfaceC7009T interfaceC7009T : c7725w3.getOptionsObservers()) {
            interfaceC7009T.mo30684k(c7725w3.getRelease());
            interfaceC7009T.mo30683j(c7725w3.getProguardUuid());
            interfaceC7009T.mo30679f(c7725w3.getSdkVersion());
            interfaceC7009T.mo30680g(c7725w3.getDist());
            interfaceC7009T.mo30682i(c7725w3.getEnvironment());
            interfaceC7009T.mo30678e(c7725w3.getTags());
            interfaceC7009T.mo30681h(c7725w3.getSessionReplay().m33690l());
        }
        C7380t c7380tFindPersistingScopeObserver = c7725w3.findPersistingScopeObserver();
        if (c7380tFindPersistingScopeObserver != null) {
            c7380tFindPersistingScopeObserver.m31968C();
        }
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m32201f(File file) {
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return;
        }
        for (File file2 : fileArrListFiles) {
            if (file2.lastModified() < f29131f - TimeUnit.MINUTES.toMillis(5L)) {
                AbstractC7686i.m33389a(file2);
            }
        }
    }

    /* JADX INFO: renamed from: h */
    public static void m32203h(C7410e c7410e, C6950H c6950h) {
        m32213r().mo30555f(c7410e, c6950h);
    }

    /* JADX INFO: renamed from: i */
    private static void m32204i(a aVar, C7725w3 c7725w3) {
        try {
            aVar.mo31006a(c7725w3);
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Error in the 'OptionsConfiguration.configure' callback.", th);
        }
    }

    /* JADX INFO: renamed from: j */
    public static C7574x m32205j(C7023V2 c7023v2, C6950H c6950h) {
        return m32213r().mo30570y(c7023v2, c6950h);
    }

    /* JADX INFO: renamed from: k */
    public static void m32206k() {
        InterfaceC7411e0 interfaceC7411e0M33360a = f29132g.m33360a();
        try {
            InterfaceC7046a0 interfaceC7046a0M32213r = m32213r();
            f29127b = C7015U0.m30733A();
            m32216u().close();
            interfaceC7046a0M32213r.mo30550a(false);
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

    /* JADX INFO: renamed from: l */
    public static void m32207l(InterfaceC6947G1 interfaceC6947G1) {
        m32208m(null, interfaceC6947G1);
    }

    /* JADX INFO: renamed from: m */
    public static void m32208m(EnumC6957I1 enumC6957I1, InterfaceC6947G1 interfaceC6947G1) {
        m32213r().mo30564r(enumC6957I1, interfaceC6947G1);
    }

    /* JADX INFO: renamed from: n */
    public static void m32209n() {
        m32213r().mo30561m();
    }

    /* JADX INFO: renamed from: o */
    private static void m32210o(C7725w3 c7725w3, InterfaceC7046a0 interfaceC7046a0) {
        try {
            c7725w3.getExecutorService().submit(new RunnableC7579q1(c7725w3, interfaceC7046a0));
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to finalize previous session.", th);
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m32211p(long j10) {
        m32213r().mo30551b(j10);
    }

    /* JADX INFO: renamed from: q */
    public static InterfaceC7046a0 m32212q(String str) {
        return m32213r().mo30569x(str);
    }

    /* JADX INFO: renamed from: r */
    public static InterfaceC7046a0 m32213r() {
        return m32214s(true);
    }

    /* JADX INFO: renamed from: s */
    public static InterfaceC7046a0 m32214s(boolean z10) {
        if (f29129d) {
            return f29127b;
        }
        InterfaceC7046a0 interfaceC7046a0 = m32216u().get();
        if (interfaceC7046a0 != null && !interfaceC7046a0.mo30594q()) {
            return interfaceC7046a0;
        }
        if (!z10) {
            return C7015U0.m30733A();
        }
        InterfaceC7046a0 interfaceC7046a0Mo30569x = f29127b.mo30569x("getCurrentScopes");
        m32216u().mo30785b(interfaceC7046a0Mo30569x);
        return interfaceC7046a0Mo30569x;
    }

    /* JADX INFO: renamed from: t */
    public static InterfaceC7035Y m32215t() {
        return f29128c;
    }

    /* JADX INFO: renamed from: u */
    private static InterfaceC7347b0 m32216u() {
        return f29126a;
    }

    /* JADX INFO: renamed from: v */
    private static void m32217v(final C7725w3 c7725w3, InterfaceC7405d0 interfaceC7405d0) {
        try {
            interfaceC7405d0.submit(new Runnable() { // from class: io.sentry.a2
                @Override // java.lang.Runnable
                public final void run() {
                    AbstractC7431g2.m32196a(c7725w3);
                }
            });
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. App start profiling config will not be changed. Did you call Sentry.close()?", th);
        }
    }

    /* JADX INFO: renamed from: w */
    public static void m32218w(C7489l1 c7489l1, a aVar, boolean z10) {
        C7725w3 c7725w3 = (C7725w3) c7489l1.m32421b();
        m32204i(aVar, c7725w3);
        m32219x(c7725w3, z10);
    }

    /* JADX INFO: renamed from: x */
    private static void m32219x(final C7725w3 c7725w3, boolean z10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = f29132g.m33360a();
        try {
            if (!c7725w3.getClass().getName().equals("io.sentry.android.core.SentryAndroidOptions") && AbstractC7708y.m33461a()) {
                throw new IllegalArgumentException("You are running Android. Please, use SentryAndroid.init. " + c7725w3.getClass().getName());
            }
            if (!m32192J(c7725w3)) {
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            Boolean boolIsGlobalHubMode = c7725w3.isGlobalHubMode();
            if (boolIsGlobalHubMode != null) {
                z10 = boolIsGlobalHubMode.booleanValue();
            }
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "GlobalHubMode: '%s'", String.valueOf(z10));
            f29129d = z10;
            m32221z(c7725w3);
            InterfaceC7035Y interfaceC7035Y = f29128c;
            if (AbstractC7690m.m33409d(interfaceC7035Y.mo30411j(), c7725w3, m32188F())) {
                if (m32188F()) {
                    c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Sentry has been already initialized. Previous configuration will be overwritten.", new Object[0]);
                }
                m32213r().mo30550a(true);
                interfaceC7035Y.mo30416o(c7725w3);
                f29127b = new C6992P1(new C6937E1(c7725w3), new C6937E1(c7725w3), interfaceC7035Y, "Sentry.init");
                m32185C(c7725w3);
                m32183A(c7725w3);
                m32216u().mo30785b(f29127b);
                m32220y(c7725w3);
                interfaceC7035Y.mo30419r(new C7503m2(c7725w3));
                if (c7725w3.getExecutorService().isClosed()) {
                    c7725w3.setExecutorService(new C7043Z2(c7725w3));
                    c7725w3.getExecutorService().mo30825b();
                }
                try {
                    c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.Z1
                        @Override // java.lang.Runnable
                        public final void run() {
                            c7725w3.loadLazyFields();
                        }
                    });
                } catch (RejectedExecutionException e10) {
                    c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to call the executor. Lazy fields will not be loaded. Did you call Sentry.close()?", e10);
                }
                m32190H(c7725w3);
                for (InterfaceC7527p0 interfaceC7527p0 : c7725w3.getIntegrations()) {
                    try {
                        interfaceC7527p0.mo30671i(C6997Q1.m30636z(), c7725w3);
                    } catch (Throwable th) {
                        c7725w3.getLogger().mo30529b(EnumC7422f3.WARNING, "Failed to register the integration " + interfaceC7527p0.getClass().getName(), th);
                    }
                }
                m32191I(c7725w3);
                m32210o(c7725w3, C6997Q1.m30636z());
                m32217v(c7725w3, c7725w3.getExecutorService());
                ILogger logger = c7725w3.getLogger();
                EnumC7422f3 enumC7422f3 = EnumC7422f3.DEBUG;
                logger.mo30530c(enumC7422f3, "Using openTelemetryMode %s", c7725w3.getOpenTelemetryMode());
                c7725w3.getLogger().mo30530c(enumC7422f3, "Using span factory %s", c7725w3.getSpanFactory().getClass().getName());
                c7725w3.getLogger().mo30530c(enumC7422f3, "Using scopes storage %s", f29126a.getClass().getName());
            } else {
                c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "This init call has been ignored due to priority being too low.", new Object[0]);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th2) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th3) {
                    th2.addSuppressed(th3);
                }
            }
            throw th2;
        }
    }

    /* JADX INFO: renamed from: y */
    private static void m32220y(C7725w3 c7725w3) {
        ILogger logger = c7725w3.getLogger();
        EnumC7422f3 enumC7422f3 = EnumC7422f3.INFO;
        logger.mo30530c(enumC7422f3, "Initializing SDK with DSN: '%s'", c7725w3.getDsn());
        String outboxPath = c7725w3.getOutboxPath();
        if (outboxPath != null) {
            final File file = new File(outboxPath);
            c7725w3.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.b2
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return Boolean.valueOf(file.mkdirs());
                }
            });
        } else {
            logger.mo30530c(enumC7422f3, "No outbox dir path is defined in options.", new Object[0]);
        }
        String cacheDirPath = c7725w3.getCacheDirPath();
        if (cacheDirPath != null) {
            final File file2 = new File(cacheDirPath);
            c7725w3.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.c2
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return Boolean.valueOf(file2.mkdirs());
                }
            });
            if (c7725w3.getEnvelopeDiskCache() instanceof C7654r) {
                c7725w3.setEnvelopeDiskCache(C7366f.m31939w(c7725w3));
            }
        }
        String profilingTracesDirPath = c7725w3.getProfilingTracesDirPath();
        if ((c7725w3.isProfilingEnabled() || c7725w3.isContinuousProfilingEnabled()) && profilingTracesDirPath != null) {
            final File file3 = new File(profilingTracesDirPath);
            c7725w3.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.d2
                @Override // io.sentry.util.runtime.InterfaceC7697a.a
                public final Object run() {
                    return Boolean.valueOf(file3.mkdirs());
                }
            });
            try {
                c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.e2
                    @Override // java.lang.Runnable
                    public final void run() {
                        AbstractC7431g2.m32201f(file3);
                    }
                });
            } catch (RejectedExecutionException e10) {
                c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to call the executor. Old profiles will not be deleted. Did you call Sentry.close()?", e10);
            }
        }
        InterfaceC7471b modulesLoader = c7725w3.getModulesLoader();
        if (!c7725w3.isSendModules()) {
            c7725w3.setModulesLoader(C7474e.m32298b());
        } else if (modulesLoader instanceof C7474e) {
            c7725w3.setModulesLoader(new C7470a(Arrays.asList(new C7472c(c7725w3.getLogger()), new C7475f(c7725w3.getLogger())), c7725w3.getLogger()));
        }
        if (c7725w3.getDebugMetaLoader() instanceof C7466b) {
            c7725w3.setDebugMetaLoader(new C7467c(c7725w3.getLogger()));
        }
        AbstractC7681d.m33367a(c7725w3, c7725w3.getDebugMetaLoader().mo31161a());
        if (c7725w3.getThreadChecker() instanceof C7702b) {
            c7725w3.setThreadChecker(C7703c.m33431d());
        }
        if (c7725w3.getPerformanceCollectors().isEmpty()) {
            c7725w3.addPerformanceCollector(new C7578q0());
        }
        if (c7725w3.isEnableBackpressureHandling() && AbstractC7708y.m33463c()) {
            if (c7725w3.getBackpressureMonitor() instanceof C7354c) {
                c7725w3.setBackpressureMonitor(new RunnableC7352a(c7725w3, C6997Q1.m30636z()));
            }
            c7725w3.getBackpressureMonitor().start();
        }
        m32184B(c7725w3);
        c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Continuous profiler is enabled %s mode: %s", Boolean.valueOf(c7725w3.isContinuousProfilingEnabled()), c7725w3.getProfileLifecycle());
    }

    /* JADX INFO: renamed from: z */
    private static void m32221z(C7725w3 c7725w3) {
        if (c7725w3.getFatalLogger() instanceof C6981N0) {
            c7725w3.setFatalLogger(new C7351b4());
        }
    }
}
