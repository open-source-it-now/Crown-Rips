package androidx.biometric;

import android.os.Build;
import com.facebook.imageutils.JfifUtil;

/* JADX INFO: renamed from: androidx.biometric.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3458b {
    /* JADX INFO: renamed from: a */
    static String m13873a(int i10) {
        if (i10 == 15) {
            return "BIOMETRIC_STRONG";
        }
        if (i10 == 255) {
            return "BIOMETRIC_WEAK";
        }
        if (i10 == 32768) {
            return "DEVICE_CREDENTIAL";
        }
        if (i10 != 32783) {
            return i10 != 33023 ? String.valueOf(i10) : "BIOMETRIC_WEAK | DEVICE_CREDENTIAL";
        }
        return "BIOMETRIC_STRONG | DEVICE_CREDENTIAL";
    }

    /* JADX INFO: renamed from: b */
    static int m13874b(BiometricPrompt.C3456d c3456d, BiometricPrompt.C3455c c3455c) {
        if (c3456d.m13855a() != 0) {
            return c3456d.m13855a();
        }
        int i10 = c3455c != null ? 15 : JfifUtil.MARKER_FIRST_BYTE;
        return c3456d.m13861g() ? 32768 | i10 : i10;
    }

    /* JADX INFO: renamed from: c */
    static boolean m13875c(int i10) {
        return (i10 & 32768) != 0;
    }

    /* JADX INFO: renamed from: d */
    static boolean m13876d(int i10) {
        return (i10 & 32767) != 0;
    }

    /* JADX INFO: renamed from: e */
    static boolean m13877e(int i10) {
        if (i10 != 15 && i10 != 255) {
            if (i10 == 32768) {
                return Build.VERSION.SDK_INT >= 30;
            }
            if (i10 != 32783) {
                return i10 == 33023 || i10 == 0;
            }
            return Build.VERSION.SDK_INT > 29;
        }
        return true;
    }

    /* JADX INFO: renamed from: f */
    static boolean m13878f(int i10) {
        return (i10 & JfifUtil.MARKER_FIRST_BYTE) == 255;
    }
}
