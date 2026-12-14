package p151M6;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: M6.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC1531e {
    /* JADX INFO: renamed from: a */
    public static final void m5807a(Path source, Path dest) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Files.copy(source, dest, StandardCopyOption.REPLACE_EXISTING);
    }

    /* JADX INFO: renamed from: b */
    public static final void m5808b(Path source, Path dest) throws IOException {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(dest, "dest");
        Files.move(source, dest, StandardCopyOption.REPLACE_EXISTING);
    }
}
