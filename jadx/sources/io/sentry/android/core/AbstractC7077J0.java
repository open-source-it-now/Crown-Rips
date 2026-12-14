package io.sentry.android.core;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.os.Bundle;
import io.sentry.C7049a3;
import io.sentry.C7408d3;
import io.sentry.C7735y3;
import io.sentry.EnumC7006S1;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7514n0;
import io.sentry.EnumC7632t1;
import io.sentry.ILogger;
import io.sentry.protocol.C7568r;
import io.sentry.util.AbstractC7706w;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* JADX INFO: renamed from: io.sentry.android.core.J0 */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC7077J0 {
    /* JADX INFO: renamed from: a */
    static void m30955a(Context context, SentryAndroidOptions sentryAndroidOptions, C7133e0 c7133e0) {
        List listM30960f;
        List listM30960f2;
        List listM30960f3;
        List listM30960f4;
        AbstractC7706w.m33458c(context, "The application context is required.");
        AbstractC7706w.m33458c(sentryAndroidOptions, "The options object is required.");
        try {
            Bundle bundleM30956b = m30956b(context, sentryAndroidOptions.getLogger(), c7133e0);
            ILogger logger = sentryAndroidOptions.getLogger();
            if (bundleM30956b != null) {
                sentryAndroidOptions.setDebug(m30958d(bundleM30956b, logger, "io.sentry.debug", sentryAndroidOptions.isDebug()));
                if (sentryAndroidOptions.isDebug()) {
                    String strName = sentryAndroidOptions.getDiagnosticLevel().name();
                    Locale locale = Locale.ROOT;
                    String strM30962h = m30962h(bundleM30956b, logger, "io.sentry.debug.level", strName.toLowerCase(locale));
                    if (strM30962h != null) {
                        sentryAndroidOptions.setDiagnosticLevel(EnumC7422f3.valueOf(strM30962h.toUpperCase(locale)));
                    }
                }
                sentryAndroidOptions.setAnrEnabled(m30958d(bundleM30956b, logger, "io.sentry.anr.enable", sentryAndroidOptions.isAnrEnabled()));
                sentryAndroidOptions.setEnableAutoSessionTracking(m30958d(bundleM30956b, logger, "io.sentry.auto-session-tracking.enable", sentryAndroidOptions.isEnableAutoSessionTracking()));
                if (sentryAndroidOptions.getSampleRate() == null) {
                    double dM30959e = m30959e(bundleM30956b, logger, "io.sentry.sample-rate");
                    if (dM30959e != -1.0d) {
                        sentryAndroidOptions.setSampleRate(Double.valueOf(dM30959e));
                    }
                }
                sentryAndroidOptions.setAnrReportInDebug(m30958d(bundleM30956b, logger, "io.sentry.anr.report-debug", sentryAndroidOptions.isAnrReportInDebug()));
                sentryAndroidOptions.setAnrTimeoutIntervalMillis(m30961g(bundleM30956b, logger, "io.sentry.anr.timeout-interval-millis", sentryAndroidOptions.getAnrTimeoutIntervalMillis()));
                sentryAndroidOptions.setAttachAnrThreadDump(m30958d(bundleM30956b, logger, "io.sentry.anr.attach-thread-dumps", sentryAndroidOptions.isAttachAnrThreadDump()));
                String strM30962h2 = m30962h(bundleM30956b, logger, "io.sentry.dsn", sentryAndroidOptions.getDsn());
                boolean zM30958d = m30958d(bundleM30956b, logger, "io.sentry.enabled", sentryAndroidOptions.isEnabled());
                if (!zM30958d || (strM30962h2 != null && strM30962h2.isEmpty())) {
                    sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.DEBUG, "Sentry enabled flag set to false or DSN is empty: disabling sentry-android", new Object[0]);
                } else if (strM30962h2 == null) {
                    sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.FATAL, "DSN is required. Use empty string to disable SDK.", new Object[0]);
                }
                sentryAndroidOptions.setEnabled(zM30958d);
                sentryAndroidOptions.setDsn(strM30962h2);
                sentryAndroidOptions.setEnableNdk(m30958d(bundleM30956b, logger, "io.sentry.ndk.enable", sentryAndroidOptions.isEnableNdk()));
                sentryAndroidOptions.setEnableScopeSync(m30958d(bundleM30956b, logger, "io.sentry.ndk.scope-sync.enable", sentryAndroidOptions.isEnableScopeSync()));
                String strM30962h3 = m30962h(bundleM30956b, logger, "io.sentry.ndk.sdk-name", sentryAndroidOptions.getNativeSdkName());
                if (strM30962h3 != null) {
                    sentryAndroidOptions.setNativeSdkName(strM30962h3);
                }
                sentryAndroidOptions.setRelease(m30962h(bundleM30956b, logger, "io.sentry.release", sentryAndroidOptions.getRelease()));
                sentryAndroidOptions.setEnvironment(m30962h(bundleM30956b, logger, "io.sentry.environment", sentryAndroidOptions.getEnvironment()));
                sentryAndroidOptions.setSessionTrackingIntervalMillis(m30961g(bundleM30956b, logger, "io.sentry.session-tracking.timeout-interval-millis", sentryAndroidOptions.getSessionTrackingIntervalMillis()));
                sentryAndroidOptions.setMaxBreadcrumbs((int) m30961g(bundleM30956b, logger, "io.sentry.max-breadcrumbs", sentryAndroidOptions.getMaxBreadcrumbs()));
                sentryAndroidOptions.setEnableActivityLifecycleBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.activity-lifecycle", sentryAndroidOptions.isEnableActivityLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableAppLifecycleBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.app-lifecycle", sentryAndroidOptions.isEnableAppLifecycleBreadcrumbs()));
                sentryAndroidOptions.setEnableSystemEventBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.system-events", sentryAndroidOptions.isEnableSystemEventBreadcrumbs()));
                sentryAndroidOptions.setEnableAppComponentBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.app-components", sentryAndroidOptions.isEnableAppComponentBreadcrumbs()));
                sentryAndroidOptions.setEnableUserInteractionBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.user-interaction", sentryAndroidOptions.isEnableUserInteractionBreadcrumbs()));
                sentryAndroidOptions.setEnableNetworkEventBreadcrumbs(m30958d(bundleM30956b, logger, "io.sentry.breadcrumbs.network-events", sentryAndroidOptions.isEnableNetworkEventBreadcrumbs()));
                sentryAndroidOptions.setEnableUncaughtExceptionHandler(m30958d(bundleM30956b, logger, "io.sentry.uncaught-exception-handler.enable", sentryAndroidOptions.isEnableUncaughtExceptionHandler()));
                sentryAndroidOptions.setAttachThreads(m30958d(bundleM30956b, logger, "io.sentry.attach-threads", sentryAndroidOptions.isAttachThreads()));
                sentryAndroidOptions.setAttachScreenshot(m30958d(bundleM30956b, logger, "io.sentry.attach-screenshot", sentryAndroidOptions.isAttachScreenshot()));
                sentryAndroidOptions.setAttachViewHierarchy(m30958d(bundleM30956b, logger, "io.sentry.attach-view-hierarchy", sentryAndroidOptions.isAttachViewHierarchy()));
                sentryAndroidOptions.setSendClientReports(m30958d(bundleM30956b, logger, "io.sentry.send-client-reports", sentryAndroidOptions.isSendClientReports()));
                if (m30958d(bundleM30956b, logger, "io.sentry.auto-init", true)) {
                    sentryAndroidOptions.setInitPriority(EnumC7514n0.LOW);
                }
                sentryAndroidOptions.setForceInit(m30958d(bundleM30956b, logger, "io.sentry.force-init", sentryAndroidOptions.isForceInit()));
                sentryAndroidOptions.setCollectAdditionalContext(m30958d(bundleM30956b, logger, "io.sentry.additional-context", sentryAndroidOptions.isCollectAdditionalContext()));
                sentryAndroidOptions.setCollectExternalStorageContext(m30958d(bundleM30956b, logger, "io.sentry.external-storage-context", sentryAndroidOptions.isCollectExternalStorageContext()));
                if (sentryAndroidOptions.getTracesSampleRate() == null) {
                    double dM30959e2 = m30959e(bundleM30956b, logger, "io.sentry.traces.sample-rate");
                    if (dM30959e2 != -1.0d) {
                        sentryAndroidOptions.setTracesSampleRate(Double.valueOf(dM30959e2));
                    }
                }
                sentryAndroidOptions.setTraceSampling(m30958d(bundleM30956b, logger, "io.sentry.traces.trace-sampling", sentryAndroidOptions.isTraceSampling()));
                sentryAndroidOptions.setEnableAutoActivityLifecycleTracing(m30958d(bundleM30956b, logger, "io.sentry.traces.activity.enable", sentryAndroidOptions.isEnableAutoActivityLifecycleTracing()));
                sentryAndroidOptions.setEnableActivityLifecycleTracingAutoFinish(m30958d(bundleM30956b, logger, "io.sentry.traces.activity.auto-finish.enable", sentryAndroidOptions.isEnableActivityLifecycleTracingAutoFinish()));
                if (sentryAndroidOptions.getProfilesSampleRate() == null) {
                    double dM30959e3 = m30959e(bundleM30956b, logger, "io.sentry.traces.profiling.sample-rate");
                    if (dM30959e3 != -1.0d) {
                        sentryAndroidOptions.setProfilesSampleRate(Double.valueOf(dM30959e3));
                    }
                }
                if (sentryAndroidOptions.getProfileSessionSampleRate() == null) {
                    double dM30959e4 = m30959e(bundleM30956b, logger, "io.sentry.traces.profiling.session-sample-rate");
                    if (dM30959e4 != -1.0d) {
                        sentryAndroidOptions.setProfileSessionSampleRate(Double.valueOf(dM30959e4));
                    }
                }
                String strName2 = sentryAndroidOptions.getProfileLifecycle().name();
                Locale locale2 = Locale.ROOT;
                String strM30962h4 = m30962h(bundleM30956b, logger, "io.sentry.traces.profiling.lifecycle", strName2.toLowerCase(locale2));
                if (strM30962h4 != null) {
                    sentryAndroidOptions.setProfileLifecycle(EnumC7632t1.valueOf(strM30962h4.toUpperCase(locale2)));
                }
                sentryAndroidOptions.setStartProfilerOnAppStart(m30958d(bundleM30956b, logger, "io.sentry.traces.profiling.start-on-app-start", sentryAndroidOptions.isStartProfilerOnAppStart()));
                sentryAndroidOptions.setEnableUserInteractionTracing(m30958d(bundleM30956b, logger, "io.sentry.traces.user-interaction.enable", sentryAndroidOptions.isEnableUserInteractionTracing()));
                sentryAndroidOptions.setEnableTimeToFullDisplayTracing(m30958d(bundleM30956b, logger, "io.sentry.traces.time-to-full-display.enable", sentryAndroidOptions.isEnableTimeToFullDisplayTracing()));
                long jM30961g = m30961g(bundleM30956b, logger, "io.sentry.traces.idle-timeout", -1L);
                if (jM30961g != -1) {
                    sentryAndroidOptions.setIdleTimeout(Long.valueOf(jM30961g));
                }
                List<String> listM30960f5 = m30960f(bundleM30956b, logger, "io.sentry.traces.trace-propagation-targets");
                if (bundleM30956b.containsKey("io.sentry.traces.trace-propagation-targets") && listM30960f5 == null) {
                    sentryAndroidOptions.setTracePropagationTargets(Collections.EMPTY_LIST);
                } else if (listM30960f5 != null) {
                    sentryAndroidOptions.setTracePropagationTargets(listM30960f5);
                }
                sentryAndroidOptions.setEnableFramesTracking(m30958d(bundleM30956b, logger, "io.sentry.traces.frames-tracking", true));
                sentryAndroidOptions.setProguardUuid(m30962h(bundleM30956b, logger, "io.sentry.proguard-uuid", sentryAndroidOptions.getProguardUuid()));
                C7568r sdkVersion = sentryAndroidOptions.getSdkVersion();
                if (sdkVersion == null) {
                    sdkVersion = new C7568r("", "");
                }
                sdkVersion.m32925i(m30963i(bundleM30956b, logger, "io.sentry.sdk.name", sdkVersion.m32922f()));
                sdkVersion.m32927k(m30963i(bundleM30956b, logger, "io.sentry.sdk.version", sdkVersion.m32924h()));
                sentryAndroidOptions.setSdkVersion(sdkVersion);
                sentryAndroidOptions.setSendDefaultPii(m30958d(bundleM30956b, logger, "io.sentry.send-default-pii", sentryAndroidOptions.isSendDefaultPii()));
                List listM30960f6 = m30960f(bundleM30956b, logger, "io.sentry.gradle-plugin-integrations");
                if (listM30960f6 != null) {
                    Iterator it = listM30960f6.iterator();
                    while (it.hasNext()) {
                        C7408d3.m32082d().m32083a((String) it.next());
                    }
                }
                sentryAndroidOptions.setEnableRootCheck(m30958d(bundleM30956b, logger, "io.sentry.enable-root-check", sentryAndroidOptions.isEnableRootCheck()));
                sentryAndroidOptions.setSendModules(m30958d(bundleM30956b, logger, "io.sentry.send-modules", sentryAndroidOptions.isSendModules()));
                sentryAndroidOptions.setEnablePerformanceV2(m30958d(bundleM30956b, logger, "io.sentry.performance-v2.enable", sentryAndroidOptions.isEnablePerformanceV2()));
                sentryAndroidOptions.setEnableAppStartProfiling(m30958d(bundleM30956b, logger, "io.sentry.profiling.enable-app-start", sentryAndroidOptions.isEnableAppStartProfiling()));
                sentryAndroidOptions.setEnableScopePersistence(m30958d(bundleM30956b, logger, "io.sentry.enable-scope-persistence", sentryAndroidOptions.isEnableScopePersistence()));
                sentryAndroidOptions.setEnableAutoTraceIdGeneration(m30958d(bundleM30956b, logger, "io.sentry.traces.enable-auto-id-generation", sentryAndroidOptions.isEnableAutoTraceIdGeneration()));
                sentryAndroidOptions.setDeadlineTimeout(m30961g(bundleM30956b, logger, "io.sentry.traces.deadline-timeout", sentryAndroidOptions.getDeadlineTimeout()));
                if (sentryAndroidOptions.getSessionReplay().m33695q() == null) {
                    double dM30959e5 = m30959e(bundleM30956b, logger, "io.sentry.session-replay.session-sample-rate");
                    if (dM30959e5 != -1.0d) {
                        sentryAndroidOptions.getSessionReplay().m33678N(Double.valueOf(dM30959e5));
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().m33690l() == null) {
                    double dM30959e6 = m30959e(bundleM30956b, logger, "io.sentry.session-replay.on-error-sample-rate");
                    if (dM30959e6 != -1.0d) {
                        sentryAndroidOptions.getSessionReplay().m33674J(Double.valueOf(dM30959e6));
                    }
                }
                sentryAndroidOptions.getSessionReplay().m33667C(m30958d(bundleM30956b, logger, "io.sentry.session-replay.mask-all-text", true));
                sentryAndroidOptions.getSessionReplay().m33666B(m30958d(bundleM30956b, logger, "io.sentry.session-replay.mask-all-images", true));
                sentryAndroidOptions.getSessionReplay().m33665A(m30958d(bundleM30956b, logger, "io.sentry.session-replay.debug", false));
                String strM30962h5 = m30962h(bundleM30956b, logger, "io.sentry.session-replay.screenshot-strategy", null);
                if (strM30962h5 != null) {
                    if ("canvas".equals(strM30962h5.toLowerCase(Locale.ROOT))) {
                        sentryAndroidOptions.getSessionReplay().m33676L(EnumC7006S1.CANVAS);
                    } else {
                        sentryAndroidOptions.getSessionReplay().m33676L(EnumC7006S1.PIXEL_COPY);
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().m33686g().isEmpty() && (listM30960f4 = m30960f(bundleM30956b, logger, "io.sentry.session-replay.network-detail-allow-urls")) != null && !listM30960f4.isEmpty()) {
                    ArrayList arrayList = new ArrayList();
                    Iterator it2 = listM30960f4.iterator();
                    while (it2.hasNext()) {
                        String strTrim = ((String) it2.next()).trim();
                        if (!strTrim.isEmpty()) {
                            arrayList.add(strTrim);
                        }
                    }
                    if (!arrayList.isEmpty()) {
                        sentryAndroidOptions.getSessionReplay().m33670F(arrayList);
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().m33687h().isEmpty() && (listM30960f3 = m30960f(bundleM30956b, logger, "io.sentry.session-replay.network-detail-deny-urls")) != null && !listM30960f3.isEmpty()) {
                    ArrayList arrayList2 = new ArrayList();
                    Iterator it3 = listM30960f3.iterator();
                    while (it3.hasNext()) {
                        String strTrim2 = ((String) it3.next()).trim();
                        if (!strTrim2.isEmpty()) {
                            arrayList2.add(strTrim2);
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        sentryAndroidOptions.getSessionReplay().m33671G(arrayList2);
                    }
                }
                sentryAndroidOptions.getSessionReplay().m33669E(m30958d(bundleM30956b, logger, "io.sentry.session-replay.network-capture-bodies", sentryAndroidOptions.getSessionReplay().m33700v()));
                if (sentryAndroidOptions.getSessionReplay().m33688j().size() == C7735y3.m33663i().size() && (listM30960f2 = m30960f(bundleM30956b, logger, "io.sentry.session-replay.network-request-headers")) != null) {
                    ArrayList arrayList3 = new ArrayList();
                    Iterator it4 = listM30960f2.iterator();
                    while (it4.hasNext()) {
                        String strTrim3 = ((String) it4.next()).trim();
                        if (!strTrim3.isEmpty()) {
                            arrayList3.add(strTrim3);
                        }
                    }
                    if (!arrayList3.isEmpty()) {
                        sentryAndroidOptions.getSessionReplay().m33672H(arrayList3);
                    }
                }
                if (sentryAndroidOptions.getSessionReplay().m33689k().size() == C7735y3.m33663i().size() && (listM30960f = m30960f(bundleM30956b, logger, "io.sentry.session-replay.network-response-headers")) != null && !listM30960f.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    Iterator it5 = listM30960f.iterator();
                    while (it5.hasNext()) {
                        String strTrim4 = ((String) it5.next()).trim();
                        if (!strTrim4.isEmpty()) {
                            arrayList4.add(strTrim4);
                        }
                    }
                    if (!arrayList4.isEmpty()) {
                        sentryAndroidOptions.getSessionReplay().m33673I(arrayList4);
                    }
                }
                sentryAndroidOptions.setIgnoredErrors(m30960f(bundleM30956b, logger, "io.sentry.ignored-errors"));
                List listM30960f7 = m30960f(bundleM30956b, logger, "io.sentry.in-app-includes");
                if (listM30960f7 != null && !listM30960f7.isEmpty()) {
                    Iterator it6 = listM30960f7.iterator();
                    while (it6.hasNext()) {
                        sentryAndroidOptions.addInAppInclude((String) it6.next());
                    }
                }
                List listM30960f8 = m30960f(bundleM30956b, logger, "io.sentry.in-app-excludes");
                if (listM30960f8 != null && !listM30960f8.isEmpty()) {
                    Iterator it7 = listM30960f8.iterator();
                    while (it7.hasNext()) {
                        sentryAndroidOptions.addInAppExclude((String) it7.next());
                    }
                }
                sentryAndroidOptions.getLogs().m33620c(m30958d(bundleM30956b, logger, "io.sentry.logs.enabled", sentryAndroidOptions.getLogs().m33619b()));
                sentryAndroidOptions.getMetrics().m33624c(m30958d(bundleM30956b, logger, "io.sentry.metrics.enabled", sentryAndroidOptions.getMetrics().m33623b()));
                C7049a3 feedbackOptions = sentryAndroidOptions.getFeedbackOptions();
                feedbackOptions.m30843i(m30958d(bundleM30956b, logger, "io.sentry.feedback.is-name-required", feedbackOptions.m30836b()));
                feedbackOptions.m30846l(m30958d(bundleM30956b, logger, "io.sentry.feedback.show-name", feedbackOptions.m30839e()));
                feedbackOptions.m30842h(m30958d(bundleM30956b, logger, "io.sentry.feedback.is-email-required", feedbackOptions.m30835a()));
                feedbackOptions.m30845k(m30958d(bundleM30956b, logger, "io.sentry.feedback.show-email", feedbackOptions.m30838d()));
                feedbackOptions.m30847m(m30958d(bundleM30956b, logger, "io.sentry.feedback.use-sentry-user", feedbackOptions.m30840f()));
                feedbackOptions.m30844j(m30958d(bundleM30956b, logger, "io.sentry.feedback.show-branding", feedbackOptions.m30837c()));
            }
            sentryAndroidOptions.getLogger().mo30530c(EnumC7422f3.INFO, "Retrieving configuration from AndroidManifest.xml", new Object[0]);
        } catch (Throwable th) {
            sentryAndroidOptions.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to read configuration from android manifest metadata.", th);
        }
    }

    /* JADX INFO: renamed from: b */
    private static Bundle m30956b(Context context, ILogger iLogger, C7133e0 c7133e0) {
        if (c7133e0 == null) {
            c7133e0 = new C7133e0(iLogger);
        }
        ApplicationInfo applicationInfoM31349h = AbstractC7205k0.m31349h(context, c7133e0);
        if (applicationInfoM31349h != null) {
            return applicationInfoM31349h.metaData;
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    static boolean m30957c(Context context, ILogger iLogger) {
        AbstractC7706w.m33458c(context, "The application context is required.");
        try {
            Bundle bundleM30956b = m30956b(context, iLogger, null);
            if (bundleM30956b != null) {
                return m30958d(bundleM30956b, iLogger, "io.sentry.auto-init", true);
            }
            return true;
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to read auto-init from android manifest metadata.", th);
            return true;
        }
    }

    /* JADX INFO: renamed from: d */
    private static boolean m30958d(Bundle bundle, ILogger iLogger, String str, boolean z10) {
        boolean z11 = bundle.getBoolean(str, z10);
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + z11, new Object[0]);
        return z11;
    }

    /* JADX INFO: renamed from: e */
    private static double m30959e(Bundle bundle, ILogger iLogger, String str) {
        double dDoubleValue = Float.valueOf(bundle.getFloat(str, -1.0f)).doubleValue();
        if (dDoubleValue == -1.0d) {
            dDoubleValue = Integer.valueOf(bundle.getInt(str, -1)).doubleValue();
        }
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + dDoubleValue, new Object[0]);
        return dDoubleValue;
    }

    /* JADX INFO: renamed from: f */
    private static List m30960f(Bundle bundle, ILogger iLogger, String str) {
        String string = bundle.getString(str);
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + string, new Object[0]);
        if (string != null) {
            return Arrays.asList(string.split(",", -1));
        }
        return null;
    }

    /* JADX INFO: renamed from: g */
    private static long m30961g(Bundle bundle, ILogger iLogger, String str, long j10) {
        long j11 = bundle.getInt(str, (int) j10);
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + j11, new Object[0]);
        return j11;
    }

    /* JADX INFO: renamed from: h */
    private static String m30962h(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }

    /* JADX INFO: renamed from: i */
    private static String m30963i(Bundle bundle, ILogger iLogger, String str, String str2) {
        String string = bundle.getString(str, str2);
        iLogger.mo30530c(EnumC7422f3.DEBUG, str + " read: " + string, new Object[0]);
        return string;
    }
}
