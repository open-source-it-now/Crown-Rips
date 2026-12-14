package androidx.biometric;

import android.content.Context;
import android.util.Log;

/* JADX INFO: renamed from: androidx.biometric.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3466j {
    /* JADX INFO: renamed from: a */
    static String m14030a(Context context, int i10) {
        if (context == null) {
            return "";
        }
        if (i10 == 1) {
            return context.getString(AbstractC3474r.f12927d);
        }
        if (i10 != 7) {
            switch (i10) {
                case 9:
                    break;
                case 10:
                    return context.getString(AbstractC3474r.f12931h);
                case 11:
                    return context.getString(AbstractC3474r.f12930g);
                case 12:
                    return context.getString(AbstractC3474r.f12928e);
                default:
                    Log.e("BiometricUtils", "Unknown error code: " + i10);
                    return context.getString(AbstractC3474r.f12925b);
            }
        }
        return context.getString(AbstractC3474r.f12929f);
    }

    /* JADX INFO: renamed from: b */
    static boolean m14031b(int i10) {
        switch (i10) {
            case 1:
            case 2:
            case 3:
            case 4:
            case 5:
            case 7:
            case 8:
            case 9:
            case 10:
            case 11:
            case 12:
            case 13:
            case 14:
            case 15:
                return true;
            case 6:
            default:
                return false;
        }
    }
}
