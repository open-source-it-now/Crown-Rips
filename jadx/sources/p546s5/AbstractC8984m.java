package p546s5;

import java.util.Locale;
import java.util.logging.Logger;

/* JADX INFO: renamed from: s5.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractC8984m {

    /* JADX INFO: renamed from: a */
    private static final Logger f33724a = Logger.getLogger(AbstractC8984m.class.getName());

    /* JADX INFO: renamed from: b */
    private static final InterfaceC8983l f33725b = m38491c();

    /* JADX INFO: renamed from: s5.m$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b implements InterfaceC8983l {
        private b() {
        }
    }

    /* JADX INFO: renamed from: a */
    static String m38489a(String str) {
        if (m38493e(str)) {
            return null;
        }
        return str;
    }

    /* JADX INFO: renamed from: b */
    static String m38490b(double d10) {
        return String.format(Locale.ROOT, "%.4g", Double.valueOf(d10));
    }

    /* JADX INFO: renamed from: c */
    private static InterfaceC8983l m38491c() {
        return new b();
    }

    /* JADX INFO: renamed from: d */
    static String m38492d(String str) {
        return str == null ? "" : str;
    }

    /* JADX INFO: renamed from: e */
    static boolean m38493e(String str) {
        return str == null || str.isEmpty();
    }

    /* JADX INFO: renamed from: f */
    static long m38494f() {
        return System.nanoTime();
    }
}
