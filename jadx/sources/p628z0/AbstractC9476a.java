package p628z0;

/* JADX INFO: renamed from: z0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9476a {
    /* JADX INFO: renamed from: a */
    public static void m40297a(String str, int i10) {
        AbstractC9478c.m40305a(m40302f(str), i10);
    }

    /* JADX INFO: renamed from: b */
    public static void m40298b(String str) {
        AbstractC9477b.m40303a(m40302f(str));
    }

    /* JADX INFO: renamed from: c */
    public static void m40299c(String str, int i10) {
        AbstractC9478c.m40306b(m40302f(str), i10);
    }

    /* JADX INFO: renamed from: d */
    public static void m40300d() {
        AbstractC9477b.m40304b();
    }

    /* JADX INFO: renamed from: e */
    public static boolean m40301e() {
        return AbstractC9478c.m40307c();
    }

    /* JADX INFO: renamed from: f */
    private static String m40302f(String str) {
        return str.length() <= 127 ? str : str.substring(0, 127);
    }
}
