package io.sentry.util;

import io.sentry.EnumC7422f3;
import io.sentry.ILogger;

/* JADX INFO: renamed from: io.sentry.util.t */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7700t {
    /* JADX INFO: renamed from: a */
    public static void m33429a(Class cls, Object obj, ILogger iLogger) {
        iLogger.mo30530c(EnumC7422f3.DEBUG, "%s is not %s", obj != null ? obj.getClass().getCanonicalName() : "Hint", cls.getCanonicalName());
    }
}
