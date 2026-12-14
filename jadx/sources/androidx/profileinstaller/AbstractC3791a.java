package androidx.profileinstaller;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: androidx.profileinstaller.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3791a {

    /* JADX INFO: renamed from: androidx.profileinstaller.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static class a {
        /* JADX INFO: renamed from: a */
        static File m16396a(Context context) {
            return context.createDeviceProtectedStorageContext().getCodeCacheDir();
        }
    }

    /* JADX INFO: renamed from: a */
    static boolean m16394a(File file) {
        if (!file.isDirectory()) {
            file.delete();
            return true;
        }
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            return false;
        }
        boolean z10 = true;
        for (File file2 : fileArrListFiles) {
            z10 = m16394a(file2) && z10;
        }
        return z10;
    }

    /* JADX INFO: renamed from: b */
    static void m16395b(Context context, ProfileInstallReceiver.C3787a c3787a) {
        if (m16394a(a.m16396a(context))) {
            c3787a.mo16383b(14, null);
        } else {
            c3787a.mo16383b(15, null);
        }
    }
}
