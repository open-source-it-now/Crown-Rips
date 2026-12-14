package io.sentry.android.core;

import android.app.Application;
import android.content.Context;
import android.content.pm.PackageInfo;
import io.sentry.C6951H0;
import io.sentry.C6956I0;
import io.sentry.C6961J0;
import io.sentry.C6991P0;
import io.sentry.C7032X1;
import io.sentry.C7037Y1;
import io.sentry.C7357c1;
import io.sentry.C7430g1;
import io.sentry.C7460i1;
import io.sentry.C7500m;
import io.sentry.C7513n;
import io.sentry.C7577q;
import io.sentry.EnumC6957I1;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7581q3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7016U1;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7458i;
import io.sentry.InterfaceC7483k0;
import io.sentry.android.core.cache.C7129f;
import io.sentry.android.core.internal.debugmeta.C7142a;
import io.sentry.android.core.internal.gestures.C7143a;
import io.sentry.android.core.internal.modules.C7154b;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.android.core.internal.util.C7180e;
import io.sentry.android.core.internal.util.C7181f;
import io.sentry.android.core.internal.util.C7183h;
import io.sentry.android.core.internal.util.C7185j;
import io.sentry.android.core.performance.C7223h;
import io.sentry.android.distribution.DistributionIntegration;
import io.sentry.android.fragment.FragmentLifecycleIntegration;
import io.sentry.android.replay.C7266a;
import io.sentry.android.replay.ReplayIntegration;
import io.sentry.android.timber.SentryTimberIntegration;
import io.sentry.cache.C7368h;
import io.sentry.cache.C7380t;
import io.sentry.compose.gestures.ComposeGestureTargetLocator;
import io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter;
import io.sentry.internal.debugmeta.C7466b;
import io.sentry.internal.modules.C7474e;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7649m;
import io.sentry.transport.C7654r;
import io.sentry.transport.C7656t;
import io.sentry.util.AbstractC7706w;
import io.sentry.util.C7694p;
import io.sentry.util.C7699s;
import io.sentry.util.runtime.InterfaceC7697a;
import io.sentry.util.thread.C7702b;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: renamed from: io.sentry.android.core.K */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7078K {
    /* JADX INFO: renamed from: f */
    static File m30969f(Context context) {
        return new File(context.getCacheDir(), "sentry");
    }

    /* JADX INFO: renamed from: g */
    private static String m30970g(PackageInfo packageInfo, String str) {
        return packageInfo.packageName + "@" + packageInfo.versionName + "+" + str;
    }

    /* JADX INFO: renamed from: h */
    static void m30971h(SentryAndroidOptions sentryAndroidOptions, Context context, C7133e0 c7133e0, C7699s c7699s, C7140i c7140i, boolean z10) {
        if (sentryAndroidOptions.getCacheDirPath() != null && (sentryAndroidOptions.getEnvelopeDiskCache() instanceof C7654r)) {
            sentryAndroidOptions.setEnvelopeDiskCache(new C7129f(sentryAndroidOptions));
        }
        if (sentryAndroidOptions.getConnectionStatusProvider() instanceof C6956I0) {
            sentryAndroidOptions.setConnectionStatusProvider(new C7180e(context, sentryAndroidOptions, c7133e0, C7181f.m31303b()));
        }
        if (sentryAndroidOptions.getCacheDirPath() != null) {
            sentryAndroidOptions.addScopeObserver(new C7380t(sentryAndroidOptions));
            sentryAndroidOptions.addOptionsObserver(new C7368h(sentryAndroidOptions));
        }
        sentryAndroidOptions.addEventProcessor(new C7500m(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C7215p0(context, c7133e0, sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C7083M0(sentryAndroidOptions, c7140i));
        sentryAndroidOptions.addEventProcessor(new ScreenshotEventProcessor(sentryAndroidOptions, c7133e0));
        sentryAndroidOptions.addEventProcessor(new ViewHierarchyEventProcessor(sentryAndroidOptions));
        sentryAndroidOptions.addEventProcessor(new C7123c0(context, sentryAndroidOptions, c7133e0));
        if (sentryAndroidOptions.getTransportGate() instanceof C7656t) {
            sentryAndroidOptions.setTransportGate(new C7092Q(sentryAndroidOptions));
        }
        C7223h c7223hM31405q = C7223h.m31405q();
        if (sentryAndroidOptions.getModulesLoader() instanceof C7474e) {
            sentryAndroidOptions.setModulesLoader(new C7154b(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getDebugMetaLoader() instanceof C7466b) {
            sentryAndroidOptions.setDebugMetaLoader(new C7142a(context, sentryAndroidOptions.getLogger()));
        }
        if (sentryAndroidOptions.getVersionDetector() instanceof C7460i1) {
            sentryAndroidOptions.setVersionDetector(new C7577q(sentryAndroidOptions));
        }
        C7694p c7694pM33427f = c7699s.m33427f("androidx.core.view.ScrollingView", sentryAndroidOptions);
        boolean zM33425d = c7699s.m33425d("androidx.compose.ui.node.Owner", sentryAndroidOptions);
        if (sentryAndroidOptions.getGestureTargetLocators().isEmpty()) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(new C7143a(c7694pM33427f));
            if (zM33425d && c7699s.m33425d("io.sentry.compose.gestures.ComposeGestureTargetLocator", sentryAndroidOptions)) {
                arrayList.add(new ComposeGestureTargetLocator(sentryAndroidOptions.getLogger()));
            }
            sentryAndroidOptions.setGestureTargetLocators(arrayList);
        }
        if (sentryAndroidOptions.getViewHierarchyExporters().isEmpty() && zM33425d && c7699s.m33425d("io.sentry.compose.viewhierarchy.ComposeViewHierarchyExporter", sentryAndroidOptions)) {
            ArrayList arrayList2 = new ArrayList(1);
            arrayList2.add(new ComposeViewHierarchyExporter(sentryAndroidOptions.getLogger()));
            sentryAndroidOptions.setViewHierarchyExporters(arrayList2);
        }
        if (sentryAndroidOptions.getThreadChecker() instanceof C7702b) {
            sentryAndroidOptions.setThreadChecker(C7185j.m31308e());
        }
        if (sentryAndroidOptions.getSocketTagger() instanceof C7357c1) {
            sentryAndroidOptions.setSocketTagger(C7084N.m30993c());
        }
        if (sentryAndroidOptions.getPerformanceCollectors().isEmpty()) {
            sentryAndroidOptions.addPerformanceCollector(new C7061C());
            sentryAndroidOptions.addPerformanceCollector(new C7239w(sentryAndroidOptions.getLogger()));
            if (sentryAndroidOptions.isEnablePerformanceV2()) {
                sentryAndroidOptions.addPerformanceCollector(new C7112X0(sentryAndroidOptions, (C7175E) AbstractC7706w.m33458c(sentryAndroidOptions.getFrameMetricsCollector(), "options.getFrameMetricsCollector is required")));
            }
        }
        if (sentryAndroidOptions.getCompositePerformanceCollector() instanceof C6951H0) {
            sentryAndroidOptions.setCompositePerformanceCollector(new C7513n(sentryAndroidOptions));
        }
        if (z10 && (sentryAndroidOptions.getReplayController().getReplayBreadcrumbConverter() instanceof C6991P0)) {
            sentryAndroidOptions.getReplayController().mo30632A(new C7266a(sentryAndroidOptions));
        }
        InterfaceC7411e0 interfaceC7411e0M33360a = C7223h.f28387w.m33360a();
        try {
            InterfaceC7483k0 interfaceC7483k0M31410j = c7223hM31405q.m31410j();
            InterfaceC6980N interfaceC6980NM31409i = c7223hM31405q.m31409i();
            c7223hM31405q.m31423x(null);
            c7223hM31405q.m31422w(null);
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            m30975l(sentryAndroidOptions, context, c7133e0, interfaceC7483k0M31410j, interfaceC6980NM31409i, sentryAndroidOptions.getCompositePerformanceCollector());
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

    /* JADX INFO: renamed from: i */
    static void m30972i(Context context, final SentryAndroidOptions sentryAndroidOptions, C7133e0 c7133e0, C7699s c7699s, C7140i c7140i, boolean z10, boolean z11, boolean z12, boolean z13) {
        C7694p c7694p = new C7694p(new C7694p.a() { // from class: io.sentry.android.core.G
            @Override // io.sentry.util.C7694p.a
            /* JADX INFO: renamed from: a */
            public final Object mo30661a() {
                return Boolean.valueOf(C7129f.m31120Q(sentryAndroidOptions));
            }
        });
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C7032X1(new InterfaceC7016U1() { // from class: io.sentry.android.core.H
            @Override // io.sentry.InterfaceC7016U1
            /* JADX INFO: renamed from: a */
            public final String mo30735a() {
                return sentryAndroidOptions.getCacheDirPath();
            }
        }), c7694p));
        sentryAndroidOptions.addIntegration(new NdkIntegration(c7699s.m33428g("io.sentry.android.ndk.SentryNdk", sentryAndroidOptions.getLogger())));
        if (c7133e0.m31140d() >= 31) {
            sentryAndroidOptions.addIntegration(new TombstoneIntegration(context));
        }
        sentryAndroidOptions.addIntegration(EnvelopeFileObserverIntegration.m30942g());
        sentryAndroidOptions.addIntegration(new SendCachedEnvelopeIntegration(new C7037Y1(new InterfaceC7016U1() { // from class: io.sentry.android.core.I
            @Override // io.sentry.InterfaceC7016U1
            /* JADX INFO: renamed from: a */
            public final String mo30735a() {
                return sentryAndroidOptions.getOutboxPath();
            }
        }), c7694p));
        sentryAndroidOptions.addIntegration(new AppLifecycleIntegration());
        sentryAndroidOptions.addIntegration(AbstractC7105U.m31037a(context, c7133e0));
        if (context instanceof Application) {
            Application application = (Application) context;
            sentryAndroidOptions.addIntegration(new ActivityLifecycleIntegration(application, c7133e0, c7140i));
            sentryAndroidOptions.addIntegration(new ActivityBreadcrumbsIntegration(application));
            sentryAndroidOptions.addIntegration(new UserInteractionIntegration(application, c7699s));
            if (z10) {
                sentryAndroidOptions.addIntegration(new FragmentLifecycleIntegration(application, true, true));
            }
        } else {
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.WARNING, "ActivityLifecycle, FragmentLifecycle and UserInteraction Integrations need an Application class to be installed.", new Object[0]);
        }
        if (z11) {
            sentryAndroidOptions.addIntegration(new SentryTimberIntegration());
        }
        sentryAndroidOptions.addIntegration(new AppComponentsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new SystemEventsBreadcrumbsIntegration(context));
        sentryAndroidOptions.addIntegration(new NetworkBreadcrumbsIntegration(context, c7133e0));
        if (z12) {
            ReplayIntegration replayIntegration = new ReplayIntegration(context, C7649m.m33294b());
            sentryAndroidOptions.addIntegration(replayIntegration);
            sentryAndroidOptions.setReplayController(replayIntegration);
        }
        if (z13) {
            DistributionIntegration distributionIntegration = new DistributionIntegration(context);
            sentryAndroidOptions.setDistributionController(distributionIntegration);
            sentryAndroidOptions.addIntegration(distributionIntegration);
        }
        sentryAndroidOptions.getFeedbackOptions().m30841g(new SentryAndroidOptions.C7097a());
    }

    /* JADX INFO: renamed from: j */
    static void m30973j(SentryAndroidOptions sentryAndroidOptions, Context context, ILogger iLogger, C7133e0 c7133e0) {
        AbstractC7706w.m33458c(context, "The context is required.");
        final Context contextM31348g = AbstractC7205k0.m31348g(context);
        AbstractC7706w.m33458c(sentryAndroidOptions, "The options object is required.");
        AbstractC7706w.m33458c(iLogger, "The ILogger object is required.");
        sentryAndroidOptions.setLogger(iLogger);
        sentryAndroidOptions.setFatalLogger(new C7243y());
        sentryAndroidOptions.setDefaultScopeType(EnumC6957I1.CURRENT);
        sentryAndroidOptions.setOpenTelemetryMode(EnumC7581q3.OFF);
        sentryAndroidOptions.setDateProvider(new C7102T0());
        sentryAndroidOptions.setRuntimeManager(new C7183h());
        sentryAndroidOptions.getLogs().m33621d(new C7059B());
        sentryAndroidOptions.getMetrics().m33625d(new C7065E());
        sentryAndroidOptions.setFlushTimeoutMillis(4000L);
        sentryAndroidOptions.setFrameMetricsCollector(new C7175E(contextM31348g, iLogger, c7133e0));
        AbstractC7077J0.m30955a(contextM31348g, sentryAndroidOptions, c7133e0);
        sentryAndroidOptions.setCacheDirPath((String) sentryAndroidOptions.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.F
            @Override // io.sentry.util.runtime.InterfaceC7697a.a
            public final Object run() {
                return AbstractC7078K.m30969f(contextM31348g).getAbsolutePath();
            }
        }));
        m30974k(sentryAndroidOptions, contextM31348g, c7133e0);
        AppState.m30917p().m30918A(sentryAndroidOptions);
    }

    /* JADX INFO: renamed from: k */
    private static void m30974k(SentryAndroidOptions sentryAndroidOptions, final Context context, C7133e0 c7133e0) {
        PackageInfo packageInfoM31357p = AbstractC7205k0.m31357p(context, c7133e0);
        if (packageInfoM31357p != null) {
            if (sentryAndroidOptions.getRelease() == null) {
                sentryAndroidOptions.setRelease(m30970g(packageInfoM31357p, AbstractC7205k0.m31358q(packageInfoM31357p, c7133e0)));
            }
            String str = packageInfoM31357p.packageName;
            if (str != null && !str.startsWith("android.")) {
                sentryAndroidOptions.addInAppInclude(str);
            }
        }
        if (sentryAndroidOptions.getDistinctId() == null) {
            try {
                sentryAndroidOptions.setDistinctId((String) sentryAndroidOptions.getRuntimeManager().mo31306b(new InterfaceC7697a.a() { // from class: io.sentry.android.core.J
                    @Override // io.sentry.util.runtime.InterfaceC7697a.a
                    public final Object run() {
                        return AbstractC7246z0.m31489a(context);
                    }
                }));
            } catch (RuntimeException e10) {
                sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Could not generate distinct Id.", e10);
            }
        }
    }

    /* JADX INFO: renamed from: l */
    private static void m30975l(SentryAndroidOptions sentryAndroidOptions, Context context, C7133e0 c7133e0, InterfaceC7483k0 interfaceC7483k0, InterfaceC6980N interfaceC6980N, InterfaceC7458i interfaceC7458i) {
        if (sentryAndroidOptions.isProfilingEnabled() || sentryAndroidOptions.getProfilesSampleRate() != null) {
            sentryAndroidOptions.setContinuousProfiler(C6961J0.m30532g());
            if (interfaceC6980N != null) {
                interfaceC6980N.mo30533a(true);
            }
            if (interfaceC7483k0 != null) {
                sentryAndroidOptions.setTransactionProfiler(interfaceC7483k0);
                return;
            } else {
                sentryAndroidOptions.setTransactionProfiler(new C7090P(context, sentryAndroidOptions, c7133e0, (C7175E) AbstractC7706w.m33458c(sentryAndroidOptions.getFrameMetricsCollector(), "options.getFrameMetricsCollector is required")));
                return;
            }
        }
        sentryAndroidOptions.setTransactionProfiler(C7430g1.m32182c());
        if (interfaceC7483k0 != null) {
            interfaceC7483k0.close();
        }
        if (interfaceC6980N == null) {
            sentryAndroidOptions.setContinuousProfiler(new C7237v(c7133e0, (C7175E) AbstractC7706w.m33458c(sentryAndroidOptions.getFrameMetricsCollector(), "options.getFrameMetricsCollector is required"), sentryAndroidOptions.getLogger(), sentryAndroidOptions.getProfilingTracesDirPath(), sentryAndroidOptions.getProfilingTracesHz(), sentryAndroidOptions.getExecutorService()));
            return;
        }
        sentryAndroidOptions.setContinuousProfiler(interfaceC6980N);
        C7574x c7574xMo30534b = interfaceC6980N.mo30534b();
        if (!interfaceC6980N.isRunning() || c7574xMo30534b.equals(C7574x.f29569b)) {
            return;
        }
        interfaceC7458i.mo30455c(c7574xMo30534b.toString());
    }
}
