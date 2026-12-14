package io.sentry.util;

import java.util.Set;

/* JADX INFO: renamed from: io.sentry.util.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7685h {
    /* JADX INFO: renamed from: a */
    public static Throwable m33387a(Throwable th) {
        AbstractC7706w.m33458c(th, "throwable cannot be null");
        while (th.getCause() != null && th.getCause() != th) {
            th = th.getCause();
        }
        return th;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33388b(Set set, Throwable th) {
        return set.contains(th.getClass());
    }
}
