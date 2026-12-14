package p008A7;

import android.graphics.Color;
import android.view.Window;
import com.facebook.imageutils.JfifUtil;
import kotlin.jvm.internal.Intrinsics;
import p156N.C1604K0;
import p156N.C1669x0;

/* JADX INFO: renamed from: A7.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC0035c {

    /* JADX INFO: renamed from: a */
    private static final int f253a = Color.argb(230, JfifUtil.MARKER_FIRST_BYTE, JfifUtil.MARKER_FIRST_BYTE, JfifUtil.MARKER_FIRST_BYTE);

    /* JADX INFO: renamed from: b */
    private static final int f254b = Color.argb(128, 27, 27, 27);

    /* JADX INFO: renamed from: a */
    public static final void m142a(Window window, boolean z10) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        C1604K0 c1604k0 = new C1604K0(window, window.getDecorView());
        c1604k0.m6015f(2);
        if (z10) {
            c1604k0.m6010a(C1669x0.o.m6460f());
        } else {
            c1604k0.m6016g(C1669x0.o.m6460f());
        }
    }

    /* JADX INFO: renamed from: b */
    public static final void m143b(Window window, boolean z10, boolean z11) {
        Intrinsics.checkNotNullParameter(window, "<this>");
        window.setNavigationBarContrastEnforced(z11);
        new C1604K0(window, window.getDecorView()).m6013d(z10);
    }
}
