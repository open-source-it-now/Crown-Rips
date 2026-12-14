package androidx.biometric;

import android.content.Context;
import android.os.Build;

/* JADX INFO: renamed from: androidx.biometric.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3465i {
    /* JADX INFO: renamed from: a */
    static boolean m14025a(Context context, String str) {
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        return m14026b(context, str, AbstractC3469m.f12914a);
    }

    /* JADX INFO: renamed from: b */
    private static boolean m14026b(Context context, String str, int i10) {
        if (str == null) {
            return false;
        }
        for (String str2 : context.getResources().getStringArray(i10)) {
            if (str.equals(str2)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: c */
    static boolean m14027c(Context context, String str) {
        if (Build.VERSION.SDK_INT != 29) {
            return false;
        }
        return m14026b(context, str, AbstractC3469m.f12915b);
    }

    /* JADX INFO: renamed from: d */
    static boolean m14028d(Context context, String str) {
        return false;
    }

    /* JADX INFO: renamed from: e */
    static boolean m14029e(Context context, String str, String str2) {
        return false;
    }
}
