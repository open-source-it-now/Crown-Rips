package p067F6;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F6.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C0619b {

    /* JADX INFO: renamed from: a */
    public static final C0619b f2116a = new C0619b();

    private C0619b() {
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0618a m2539a(String category) {
        Intrinsics.checkNotNullParameter(category, "category");
        return new C0624g(category);
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0618a m2540b(File filesDirectory, String category) {
        Intrinsics.checkNotNullParameter(filesDirectory, "filesDirectory");
        Intrinsics.checkNotNullParameter(category, "category");
        return new C0630m(category, filesDirectory);
    }
}
