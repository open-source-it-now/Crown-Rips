package p556t4;

/* JADX INFO: renamed from: t4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC9044a {

    /* JADX INFO: renamed from: a */
    private static InterfaceC9045b f33914a;

    /* JADX INFO: renamed from: a */
    public static void m38763a(InterfaceC9045b interfaceC9045b) {
        synchronized (AbstractC9044a.class) {
            try {
                if (f33914a != null) {
                    throw new IllegalStateException("Cannot re-initialize NativeLoader.");
                }
                f33914a = interfaceC9045b;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m38764b(InterfaceC9045b interfaceC9045b) {
        if (m38765c()) {
            return;
        }
        m38763a(interfaceC9045b);
    }

    /* JADX INFO: renamed from: c */
    public static boolean m38765c() {
        boolean z10;
        synchronized (AbstractC9044a.class) {
            z10 = f33914a != null;
        }
        return z10;
    }

    /* JADX INFO: renamed from: d */
    public static boolean m38766d(String str) {
        return m38767e(str, 0);
    }

    /* JADX INFO: renamed from: e */
    public static boolean m38767e(String str, int i10) {
        InterfaceC9045b interfaceC9045b;
        synchronized (AbstractC9044a.class) {
            interfaceC9045b = f33914a;
            if (interfaceC9045b == null) {
                throw new IllegalStateException("NativeLoader has not been initialized.  To use standard native library loading, call NativeLoader.init(new SystemDelegate()).");
            }
        }
        return interfaceC9045b.mo22213a(str, i10);
    }
}
