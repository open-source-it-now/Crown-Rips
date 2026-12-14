package p410h9;

import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: h9.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC6775j {
    /* JADX INFO: renamed from: a */
    public static final boolean m29672a(AbstractC6766a version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return (version.m29617a() == 1 && version.m29618b() >= 4) || version.m29617a() > 1;
    }

    /* JADX INFO: renamed from: b */
    public static final boolean m29673b(AbstractC6766a version) {
        Intrinsics.checkNotNullParameter(version, "version");
        return m29672a(version);
    }
}
