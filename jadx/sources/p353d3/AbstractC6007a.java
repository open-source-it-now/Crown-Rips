package p353d3;

/* JADX INFO: renamed from: d3.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC6007a {
    /* JADX INFO: renamed from: a */
    public static void m25535a(boolean z10) {
        if (!z10) {
            throw new AssertionError();
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m25536b(boolean z10, String str) {
        if (!z10) {
            throw new AssertionError(str);
        }
    }

    /* JADX INFO: renamed from: c */
    public static Object m25537c(Object obj) {
        if (obj != null) {
            return obj;
        }
        throw new AssertionError();
    }

    /* JADX INFO: renamed from: d */
    public static Object m25538d(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        throw new AssertionError(str);
    }

    /* JADX INFO: renamed from: e */
    public static Object m25539e(Object obj) {
        return obj;
    }
}
