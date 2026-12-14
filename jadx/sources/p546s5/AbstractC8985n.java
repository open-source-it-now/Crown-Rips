package p546s5;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: s5.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC8985n {
    /* JADX INFO: renamed from: a */
    private static String m38495a(int i10, int i11, String str) {
        if (i10 < 0) {
            return AbstractC8989r.m38537c("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return AbstractC8989r.m38537c("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("negative size: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: b */
    private static String m38496b(int i10, int i11, String str) {
        if (i10 < 0) {
            return AbstractC8989r.m38537c("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return AbstractC8989r.m38537c("%s (%s) must not be greater than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        StringBuilder sb2 = new StringBuilder(26);
        sb2.append("negative size: ");
        sb2.append(i11);
        throw new IllegalArgumentException(sb2.toString());
    }

    /* JADX INFO: renamed from: c */
    private static String m38497c(int i10, int i11, int i12) {
        if (i10 < 0 || i10 > i12) {
            return m38496b(i10, i12, "start index");
        }
        return (i11 < 0 || i11 > i12) ? m38496b(i11, i12, "end index") : AbstractC8989r.m38537c("end index (%s) must not be less than start index (%s)", Integer.valueOf(i11), Integer.valueOf(i10));
    }

    /* JADX INFO: renamed from: d */
    public static void m38498d(boolean z10) {
        if (!z10) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: e */
    public static void m38499e(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m38500f(boolean z10, String str, char c10) {
        if (!z10) {
            throw new IllegalArgumentException(AbstractC8989r.m38537c(str, Character.valueOf(c10)));
        }
    }

    /* JADX INFO: renamed from: g */
    public static void m38501g(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(AbstractC8989r.m38537c(str, obj));
        }
    }

    /* JADX INFO: renamed from: h */
    public static int m38502h(int i10, int i11) {
        return m38503i(i10, i11, FirebaseAnalytics.Param.INDEX);
    }

    /* JADX INFO: renamed from: i */
    public static int m38503i(int i10, int i11, String str) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(m38495a(i10, i11, str));
        }
        return i10;
    }

    /* JADX INFO: renamed from: j */
    public static Object m38504j(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: k */
    public static Object m38505k(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: l */
    public static Object m38506l(Object obj, String str, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(AbstractC8989r.m38537c(str, obj2));
    }

    /* JADX INFO: renamed from: m */
    public static int m38507m(int i10, int i11) {
        return m38508n(i10, i11, FirebaseAnalytics.Param.INDEX);
    }

    /* JADX INFO: renamed from: n */
    public static int m38508n(int i10, int i11, String str) {
        if (i10 < 0 || i10 > i11) {
            throw new IndexOutOfBoundsException(m38496b(i10, i11, str));
        }
        return i10;
    }

    /* JADX INFO: renamed from: o */
    public static void m38509o(int i10, int i11, int i12) {
        if (i10 < 0 || i11 < i10 || i11 > i12) {
            throw new IndexOutOfBoundsException(m38497c(i10, i11, i12));
        }
    }

    /* JADX INFO: renamed from: p */
    public static void m38510p(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: q */
    public static void m38511q(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: r */
    public static void m38512r(boolean z10, String str, int i10) {
        if (!z10) {
            throw new IllegalStateException(AbstractC8989r.m38537c(str, Integer.valueOf(i10)));
        }
    }

    /* JADX INFO: renamed from: s */
    public static void m38513s(boolean z10, String str, Object obj) {
        if (!z10) {
            throw new IllegalStateException(AbstractC8989r.m38537c(str, obj));
        }
    }
}
