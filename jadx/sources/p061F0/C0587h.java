package p061F0;

import android.content.Context;
import android.view.WindowManager;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class C0587h implements InterfaceC0586g {

    /* JADX INFO: renamed from: b */
    public static final C0587h f2014b = new C0587h();

    private C0587h() {
    }

    @Override // p061F0.InterfaceC0586g
    /* JADX INFO: renamed from: a */
    public float mo2362a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return ((WindowManager) context.getSystemService(WindowManager.class)).getCurrentWindowMetrics().getDensity();
    }
}
