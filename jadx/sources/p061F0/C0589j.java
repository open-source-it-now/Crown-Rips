package p061F0;

import android.view.DisplayCutout;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C0589j {

    /* JADX INFO: renamed from: a */
    public static final C0589j f2016a = new C0589j();

    private C0589j() {
    }

    /* JADX INFO: renamed from: a */
    public final int m2364a(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetBottom();
    }

    /* JADX INFO: renamed from: b */
    public final int m2365b(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetLeft();
    }

    /* JADX INFO: renamed from: c */
    public final int m2366c(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetRight();
    }

    /* JADX INFO: renamed from: d */
    public final int m2367d(DisplayCutout displayCutout) {
        Intrinsics.checkNotNullParameter(displayCutout, "displayCutout");
        return displayCutout.getSafeInsetTop();
    }
}
