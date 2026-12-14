package p065F4;

import android.util.Log;

/* JADX INFO: renamed from: F4.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0616a {
    /* JADX INFO: renamed from: a */
    public static void m2528a(String str, String str2, Object obj) {
        String strM2531d = m2531d(str);
        if (Log.isLoggable(strM2531d, 3)) {
            Log.d(strM2531d, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m2529b(String str, String str2, Object... objArr) {
        String strM2531d = m2531d(str);
        if (Log.isLoggable(strM2531d, 3)) {
            Log.d(strM2531d, String.format(str2, objArr));
        }
    }

    /* JADX INFO: renamed from: c */
    public static void m2530c(String str, String str2, Throwable th) {
        String strM2531d = m2531d(str);
        if (Log.isLoggable(strM2531d, 6)) {
            Log.e(strM2531d, str2, th);
        }
    }

    /* JADX INFO: renamed from: d */
    private static String m2531d(String str) {
        return "TRuntime." + str;
    }

    /* JADX INFO: renamed from: e */
    public static void m2532e(String str, String str2, Object obj) {
        String strM2531d = m2531d(str);
        if (Log.isLoggable(strM2531d, 4)) {
            Log.i(strM2531d, String.format(str2, obj));
        }
    }

    /* JADX INFO: renamed from: f */
    public static void m2533f(String str, String str2, Object obj) {
        String strM2531d = m2531d(str);
        if (Log.isLoggable(strM2531d, 5)) {
            Log.w(strM2531d, String.format(str2, obj));
        }
    }
}
