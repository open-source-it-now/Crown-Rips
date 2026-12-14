package p573u8;

import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p452io.FileWalkDirection;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: renamed from: u8.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C9158m extends C9157l {
    /* JADX INFO: renamed from: o */
    public static C9153h m39341o(File file, FileWalkDirection direction) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        Intrinsics.checkNotNullParameter(direction, "direction");
        return new C9153h(file, direction);
    }

    /* JADX INFO: renamed from: p */
    public static final C9153h m39342p(File file) {
        Intrinsics.checkNotNullParameter(file, "<this>");
        return m39341o(file, FileWalkDirection.BOTTOM_UP);
    }
}
