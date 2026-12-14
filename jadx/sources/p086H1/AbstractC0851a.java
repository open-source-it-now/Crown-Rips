package p086H1;

import java.io.File;

/* JADX INFO: renamed from: H1.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0851a {
    /* JADX INFO: renamed from: a */
    public static boolean m3299a(File file) {
        File[] fileArrListFiles = file.listFiles();
        boolean zM3300b = true;
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                zM3300b &= m3300b(file2);
            }
        }
        return zM3300b;
    }

    /* JADX INFO: renamed from: b */
    public static boolean m3300b(File file) {
        if (file.isDirectory()) {
            m3299a(file);
        }
        return file.delete();
    }

    /* JADX INFO: renamed from: c */
    public static void m3301c(File file, InterfaceC0852b interfaceC0852b) {
        interfaceC0852b.mo1015b(file);
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles != null) {
            for (File file2 : fileArrListFiles) {
                if (file2.isDirectory()) {
                    m3301c(file2, interfaceC0852b);
                } else {
                    interfaceC0852b.mo1014a(file2);
                }
            }
        }
        interfaceC0852b.mo1016c(file);
    }
}
