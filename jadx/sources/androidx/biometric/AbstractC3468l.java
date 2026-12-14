package androidx.biometric;

import android.app.KeyguardManager;
import android.content.Context;

/* JADX INFO: renamed from: androidx.biometric.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3468l {

    /* JADX INFO: renamed from: androidx.biometric.l$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static KeyguardManager m14047a(Context context) {
            return (KeyguardManager) context.getSystemService(KeyguardManager.class);
        }

        /* JADX INFO: renamed from: b */
        static boolean m14048b(KeyguardManager keyguardManager) {
            return keyguardManager.isDeviceSecure();
        }
    }

    /* JADX INFO: renamed from: a */
    static KeyguardManager m14045a(Context context) {
        return a.m14047a(context);
    }

    /* JADX INFO: renamed from: b */
    static boolean m14046b(Context context) {
        KeyguardManager keyguardManagerM14045a = m14045a(context);
        if (keyguardManagerM14045a == null) {
            return false;
        }
        return a.m14048b(keyguardManagerM14045a);
    }
}
