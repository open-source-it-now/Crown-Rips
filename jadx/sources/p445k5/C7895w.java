package p445k5;

import android.content.Context;
import java.io.File;

/* JADX INFO: renamed from: k5.w */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C7895w {

    /* JADX INFO: renamed from: a */
    private final Context f30452a;

    C7895w(Context context) {
        this.f30452a = context;
    }

    /* JADX INFO: renamed from: b */
    private static long m34100b(File file) {
        if (!file.isDirectory()) {
            return file.length();
        }
        File[] fileArrListFiles = file.listFiles();
        long jM34100b = 0;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                jM34100b += m34100b(file2);
            }
        }
        return jM34100b;
    }

    /* JADX INFO: renamed from: a */
    final long m34101a() {
        return m34100b(new File(this.f30452a.getFilesDir(), "assetpacks"));
    }
}
