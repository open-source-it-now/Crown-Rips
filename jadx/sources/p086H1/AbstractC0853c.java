package p086H1;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import p098I1.AbstractC0924k;

/* JADX INFO: renamed from: H1.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0853c {

    /* JADX INFO: renamed from: H1.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a extends IOException {
        public a(String str) {
            super(str);
        }

        public a(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    /* JADX INFO: renamed from: H1.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class b extends IOException {
        public b(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: H1.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c extends FileNotFoundException {
        public c(String str) {
            super(str);
        }
    }

    /* JADX INFO: renamed from: H1.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class d extends IOException {
        public d(String str, Throwable th) {
            super(str);
            initCause(th);
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m3302a(File file) throws a {
        if (file.exists()) {
            if (file.isDirectory()) {
                return;
            }
            if (!file.delete()) {
                throw new a(file.getAbsolutePath(), new b(file.getAbsolutePath()));
            }
        }
        if (!file.mkdirs() && !file.isDirectory()) {
            throw new a(file.getAbsolutePath());
        }
    }

    /* JADX INFO: renamed from: b */
    public static void m3303b(File file, File file2) throws d {
        Throwable bVar;
        AbstractC0924k.m3502g(file);
        AbstractC0924k.m3502g(file2);
        file2.delete();
        if (file.renameTo(file2)) {
            return;
        }
        if (file2.exists()) {
            bVar = new b(file2.getAbsolutePath());
        } else if (file.getParentFile().exists()) {
            bVar = !file.exists() ? new FileNotFoundException(file.getAbsolutePath()) : null;
        } else {
            bVar = new c(file.getAbsolutePath());
        }
        throw new d("Unknown error renaming " + file.getAbsolutePath() + " to " + file2.getAbsolutePath(), bVar);
    }
}
