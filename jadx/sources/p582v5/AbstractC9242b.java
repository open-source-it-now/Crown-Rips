package p582v5;

import java.io.File;
import java.io.IOException;
import p546s5.AbstractC8985n;
import p557t5.InterfaceC9047a;

/* JADX INFO: renamed from: v5.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC9242b {

    /* JADX INFO: renamed from: a */
    private static final InterfaceC9047a f34760a = new a();

    /* JADX INFO: renamed from: v5.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements InterfaceC9047a {
        a() {
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m39660a(File file) throws IOException {
        AbstractC8985n.m38504j(file);
        File parentFile = file.getCanonicalFile().getParentFile();
        if (parentFile == null) {
            return;
        }
        parentFile.mkdirs();
        if (parentFile.isDirectory()) {
            return;
        }
        String strValueOf = String.valueOf(file);
        StringBuilder sb2 = new StringBuilder(strValueOf.length() + 39);
        sb2.append("Unable to create parent directories of ");
        sb2.append(strValueOf);
        throw new IOException(sb2.toString());
    }
}
