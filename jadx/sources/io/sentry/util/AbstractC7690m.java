package io.sentry.util;

import io.sentry.C6936E0;
import io.sentry.C6961J0;
import io.sentry.C6986O0;
import io.sentry.C7460i1;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7030X;
import io.sentry.profiling.AbstractC7535c;
import java.io.File;

/* JADX INFO: renamed from: io.sentry.util.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7690m {
    /* JADX INFO: renamed from: a */
    private static String m33406a(C7725w3 c7725w3) {
        String profilingTracesDirPath = c7725w3.getProfilingTracesDirPath();
        if (profilingTracesDirPath != null) {
            return profilingTracesDirPath;
        }
        File file = new File(System.getProperty("java.io.tmpdir"), "sentry_profiling_traces");
        if (file.mkdirs() || file.exists()) {
            String absolutePath = file.getAbsolutePath();
            c7725w3.setProfilingTracesDirPath(absolutePath);
            return absolutePath;
        }
        throw new IllegalArgumentException("Creating a fallback directory for profiling failed in " + file.getAbsolutePath());
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7030X m33407b(C7725w3 c7725w3) {
        if (!m33410e(c7725w3)) {
            return c7725w3.getProfilerConverter();
        }
        InterfaceC7030X interfaceC7030XM32531b = AbstractC7535c.m32531b();
        if (interfaceC7030XM32531b instanceof C6986O0) {
            c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Could not load profile converter. If you are using Spring or Spring Boot with the OTEL Agent, profile converter init will be retried.", new Object[0]);
        } else {
            c7725w3.setProfilerConverter(interfaceC7030XM32531b);
            c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Successfully loaded profile converter", new Object[0]);
        }
        return c7725w3.getProfilerConverter();
    }

    /* JADX INFO: renamed from: c */
    public static InterfaceC6980N m33408c(C7725w3 c7725w3) {
        if (!m33411f(c7725w3)) {
            return c7725w3.getContinuousProfiler();
        }
        try {
            InterfaceC6980N interfaceC6980NM32530a = AbstractC7535c.m32530a(c7725w3.getLogger(), m33406a(c7725w3), c7725w3.getProfilingTracesHz(), c7725w3.getExecutorService());
            if (interfaceC6980NM32530a instanceof C6961J0) {
                c7725w3.getLogger().mo30530c(EnumC7422f3.WARNING, "Could not load profiler, profiling will be disabled. If you are using Spring or Spring Boot with the OTEL Agent profiler init will be retried.", new Object[0]);
            } else {
                c7725w3.setContinuousProfiler(interfaceC6980NM32530a);
                c7725w3.getLogger().mo30530c(EnumC7422f3.INFO, "Successfully loaded profiler", new Object[0]);
            }
        } catch (Exception e10) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.ERROR, "Failed to create default profiling traces directory", e10);
        }
        return c7725w3.getContinuousProfiler();
    }

    /* JADX INFO: renamed from: d */
    public static boolean m33409d(C7725w3 c7725w3, C7725w3 c7725w4, boolean z10) {
        if (AbstractC7708y.m33463c() && (c7725w4.getVersionDetector() instanceof C7460i1)) {
            c7725w4.setVersionDetector(new C6936E0(c7725w4));
        }
        if (!c7725w4.getVersionDetector().mo30376a()) {
            return !z10 || c7725w3 == null || c7725w4.isForceInit() || c7725w3.getInitPriority().ordinal() <= c7725w4.getInitPriority().ordinal();
        }
        c7725w4.getLogger().mo30530c(EnumC7422f3.ERROR, "Not initializing Sentry because mixed SDK versions have been detected.", new Object[0]);
        throw new IllegalStateException("Sentry SDK has detected a mix of versions. This is not supported and likely leads to crashes. Please always use the same version of all SDK modules (dependencies). See " + (AbstractC7708y.m33461a() ? "https://docs.sentry.io/platforms/android/troubleshooting/mixed-versions" : "https://docs.sentry.io/platforms/java/troubleshooting/mixed-versions") + " for more details.");
    }

    /* JADX INFO: renamed from: e */
    private static boolean m33410e(C7725w3 c7725w3) {
        return AbstractC7708y.m33463c() && c7725w3.isContinuousProfilingEnabled() && (c7725w3.getProfilerConverter() instanceof C6986O0);
    }

    /* JADX INFO: renamed from: f */
    private static boolean m33411f(C7725w3 c7725w3) {
        return AbstractC7708y.m33463c() && c7725w3.isContinuousProfilingEnabled() && (c7725w3.getContinuousProfiler() instanceof C6961J0);
    }
}
