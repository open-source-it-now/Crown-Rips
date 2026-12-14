package p098I1;

import com.google.firebase.analytics.FirebaseAnalytics;

/* JADX INFO: renamed from: I1.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0924k {
    /* JADX INFO: renamed from: a */
    private static String m3496a(int i10, int i11, String str) {
        if (i10 < 0) {
            return m3506k("%s (%s) must not be negative", str, Integer.valueOf(i10));
        }
        if (i11 >= 0) {
            return m3506k("%s (%s) must be less than size (%s)", str, Integer.valueOf(i10), Integer.valueOf(i11));
        }
        throw new IllegalArgumentException("negative size: " + i11);
    }

    /* JADX INFO: renamed from: b */
    public static void m3497b(Boolean bool) {
        if (bool != null && !bool.booleanValue()) {
            throw new IllegalArgumentException();
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m3498c(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalArgumentException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: d */
    public static void m3499d(boolean z10, String str, Object... objArr) {
        if (!z10) {
            throw new IllegalArgumentException(m3506k(str, objArr));
        }
    }

    /* JADX INFO: renamed from: e */
    public static int m3500e(int i10, int i11) {
        return m3501f(i10, i11, FirebaseAnalytics.Param.INDEX);
    }

    /* JADX INFO: renamed from: f */
    public static int m3501f(int i10, int i11, String str) {
        if (i10 < 0 || i10 >= i11) {
            throw new IndexOutOfBoundsException(m3496a(i10, i11, str));
        }
        return i10;
    }

    /* JADX INFO: renamed from: g */
    public static Object m3502g(Object obj) {
        obj.getClass();
        return obj;
    }

    /* JADX INFO: renamed from: h */
    public static Object m3503h(Object obj, Object obj2) {
        if (obj != null) {
            return obj;
        }
        throw new NullPointerException(String.valueOf(obj2));
    }

    /* JADX INFO: renamed from: i */
    public static void m3504i(boolean z10) {
        if (!z10) {
            throw new IllegalStateException();
        }
    }

    /* JADX INFO: renamed from: j */
    public static void m3505j(boolean z10, Object obj) {
        if (!z10) {
            throw new IllegalStateException(String.valueOf(obj));
        }
    }

    /* JADX INFO: renamed from: k */
    static String m3506k(String str, Object... objArr) {
        int iIndexOf;
        String strValueOf = String.valueOf(str);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + (objArr.length * 16));
        int i10 = 0;
        int i11 = 0;
        while (i10 < objArr.length && (iIndexOf = strValueOf.indexOf("%s", i11)) != -1) {
            sb2.append(strValueOf.substring(i11, iIndexOf));
            sb2.append(objArr[i10]);
            i11 = iIndexOf + 2;
            i10++;
        }
        sb2.append(strValueOf.substring(i11));
        if (i10 < objArr.length) {
            sb2.append(" [");
            sb2.append(objArr[i10]);
            for (int i12 = i10 + 1; i12 < objArr.length; i12++) {
                sb2.append(", ");
                sb2.append(objArr[i12]);
            }
            sb2.append(']');
        }
        return sb2.toString();
    }
}
