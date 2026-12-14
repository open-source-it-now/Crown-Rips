package io.sentry.util;

import io.sentry.C7415e4;

/* JADX INFO: renamed from: io.sentry.util.A */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7668A {
    /* JADX INFO: renamed from: a */
    public static C7415e4 m33327a(C7415e4 c7415e4) {
        if (c7415e4.m32125c() != null) {
            return c7415e4;
        }
        return new C7415e4(c7415e4.m32127e(), c7415e4.m32126d(), m33328b(null, c7415e4.m32126d(), c7415e4.m32127e()), c7415e4.m32124b(), c7415e4.m32123a());
    }

    /* JADX INFO: renamed from: b */
    public static Double m33328b(Double d10, Double d11, Boolean bool) {
        if (d10 != null) {
            return d10;
        }
        double dM33466c = AbstractC7669B.m33335a().m33466c();
        if (d11 == null || bool == null) {
            return Double.valueOf(dM33466c);
        }
        return bool.booleanValue() ? Double.valueOf(dM33466c * d11.doubleValue()) : Double.valueOf(d11.doubleValue() + (dM33466c * (1.0d - d11.doubleValue())));
    }

    /* JADX INFO: renamed from: c */
    public static boolean m33329c(Double d10) {
        return m33331e(d10, true);
    }

    /* JADX INFO: renamed from: d */
    public static boolean m33330d(Double d10) {
        return m33331e(d10, true);
    }

    /* JADX INFO: renamed from: e */
    private static boolean m33331e(Double d10, boolean z10) {
        if (d10 == null) {
            return z10;
        }
        return !d10.isNaN() && d10.doubleValue() >= 0.0d && d10.doubleValue() <= 1.0d;
    }

    /* JADX INFO: renamed from: f */
    public static boolean m33332f(Double d10) {
        return m33331e(d10, true);
    }

    /* JADX INFO: renamed from: g */
    public static boolean m33333g(Double d10) {
        return m33334h(d10, true);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m33334h(Double d10, boolean z10) {
        return m33331e(d10, z10);
    }
}
