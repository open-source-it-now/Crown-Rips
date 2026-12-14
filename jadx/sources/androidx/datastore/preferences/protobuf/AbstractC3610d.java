package androidx.datastore.preferences.protobuf;

/* JADX INFO: renamed from: androidx.datastore.preferences.protobuf.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3610d {

    /* JADX INFO: renamed from: a */
    private static boolean f14154a;

    /* JADX INFO: renamed from: b */
    private static final Class f14155b = m15072a("libcore.io.Memory");

    /* JADX INFO: renamed from: c */
    private static final boolean f14156c;

    static {
        f14156c = (f14154a || m15072a("org.robolectric.Robolectric") == null) ? false : true;
    }

    /* JADX INFO: renamed from: a */
    private static Class m15072a(String str) {
        try {
            return Class.forName(str);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* JADX INFO: renamed from: b */
    static Class m15073b() {
        return f14155b;
    }

    /* JADX INFO: renamed from: c */
    static boolean m15074c() {
        if (f14154a) {
            return true;
        }
        return (f14155b == null || f14156c) ? false : true;
    }
}
