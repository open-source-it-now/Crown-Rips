package io.sentry.profiling;

import android.support.v4.media.session.AbstractC3267b;
import io.sentry.C6961J0;
import io.sentry.C6986O0;
import io.sentry.C6997Q1;
import io.sentry.EnumC7422f3;
import io.sentry.ILogger;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7030X;
import io.sentry.InterfaceC7405d0;
import java.util.Iterator;
import java.util.ServiceLoader;

/* JADX INFO: renamed from: io.sentry.profiling.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7535c {
    /* JADX INFO: renamed from: a */
    public static InterfaceC6980N m32530a(ILogger iLogger, String str, int i10, InterfaceC7405d0 interfaceC7405d0) {
        try {
            AbstractC3267b.m12643a(m32532c(InterfaceC7533a.class));
            iLogger.mo30530c(EnumC7422f3.DEBUG, "No continuous profiler provider found, using NoOpContinuousProfiler", new Object[0]);
            return C6961J0.m30532g();
        } catch (Throwable th) {
            iLogger.mo30529b(EnumC7422f3.ERROR, "Failed to load continuous profiler provider, using NoOpContinuousProfiler", th);
            return C6961J0.m30532g();
        }
    }

    /* JADX INFO: renamed from: b */
    public static InterfaceC7030X m32531b() {
        ILogger logger = C6997Q1.m30636z().mo30566t().mo30411j().getLogger();
        try {
            AbstractC3267b.m12643a(m32532c(InterfaceC7534b.class));
            logger.mo30530c(EnumC7422f3.DEBUG, "No profile converter provider found, using NoOpProfileConverter", new Object[0]);
            return C6986O0.m30596b();
        } catch (Throwable th) {
            logger.mo30529b(EnumC7422f3.ERROR, "Failed to load profile converter provider, using NoOpProfileConverter", th);
            return C6986O0.m30596b();
        }
    }

    /* JADX INFO: renamed from: c */
    private static Object m32532c(Class cls) {
        Iterator it = ServiceLoader.load(cls).iterator();
        if (it.hasNext()) {
            return it.next();
        }
        return null;
    }
}
