package p573u8;

import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: u8.g */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9152g extends IOException {

    /* JADX INFO: renamed from: a */
    private final File f34372a;

    /* JADX INFO: renamed from: b */
    private final File f34373b;

    /* JADX INFO: renamed from: c */
    private final String f34374c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9152g(File file, File file2, String str) {
        super(AbstractC9149d.m39315b(file, file2, str));
        Intrinsics.checkNotNullParameter(file, "file");
        this.f34372a = file;
        this.f34373b = file2;
        this.f34374c = str;
    }
}
