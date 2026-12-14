package io.sentry.util;

/* JADX INFO: renamed from: io.sentry.util.y */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7708y {

    /* JADX INFO: renamed from: a */
    static boolean f29856a;

    /* JADX INFO: renamed from: b */
    static boolean f29857b;

    static {
        try {
            f29856a = "The Android Project".equals(System.getProperty("java.vendor"));
        } catch (Throwable unused) {
            f29856a = false;
        }
        try {
            String property = System.getProperty("java.specification.version");
            if (property != null) {
                f29857b = Double.valueOf(property).doubleValue() >= 9.0d;
            } else {
                f29857b = false;
            }
        } catch (Throwable unused2) {
            f29857b = false;
        }
    }

    /* JADX INFO: renamed from: a */
    public static boolean m33461a() {
        return f29856a;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m33462b() {
        return f29857b;
    }

    /* JADX INFO: renamed from: c */
    public static boolean m33463c() {
        return !f29856a;
    }
}
