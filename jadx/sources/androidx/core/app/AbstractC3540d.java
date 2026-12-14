package androidx.core.app;

import android.app.AppOpsManager;
import android.content.Context;
import android.os.Binder;

/* JADX INFO: renamed from: androidx.core.app.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3540d {

    /* JADX INFO: renamed from: androidx.core.app.d$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static Object m14474a(Context context, Class cls) {
            return context.getSystemService(cls);
        }

        /* JADX INFO: renamed from: b */
        static int m14475b(AppOpsManager appOpsManager, String str, String str2) {
            return appOpsManager.noteProxyOpNoThrow(str, str2);
        }

        /* JADX INFO: renamed from: c */
        static String m14476c(String str) {
            return AppOpsManager.permissionToOp(str);
        }
    }

    /* JADX INFO: renamed from: androidx.core.app.d$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b {
        /* JADX INFO: renamed from: a */
        static int m14477a(AppOpsManager appOpsManager, String str, int i10, String str2) {
            if (appOpsManager == null) {
                return 1;
            }
            return appOpsManager.checkOpNoThrow(str, i10, str2);
        }

        /* JADX INFO: renamed from: b */
        static String m14478b(Context context) {
            return context.getOpPackageName();
        }

        /* JADX INFO: renamed from: c */
        static AppOpsManager m14479c(Context context) {
            return (AppOpsManager) context.getSystemService(AppOpsManager.class);
        }
    }

    /* JADX INFO: renamed from: a */
    public static int m14471a(Context context, int i10, String str, String str2) {
        AppOpsManager appOpsManagerM14479c = b.m14479c(context);
        int iM14477a = b.m14477a(appOpsManagerM14479c, str, Binder.getCallingUid(), str2);
        return iM14477a != 0 ? iM14477a : b.m14477a(appOpsManagerM14479c, str, i10, b.m14478b(context));
    }

    /* JADX INFO: renamed from: b */
    public static int m14472b(Context context, String str, String str2) {
        return a.m14475b((AppOpsManager) a.m14474a(context, AppOpsManager.class), str, str2);
    }

    /* JADX INFO: renamed from: c */
    public static String m14473c(String str) {
        return a.m14476c(str);
    }
}
