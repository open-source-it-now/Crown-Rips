package p156N;

import android.graphics.Rect;
import android.view.Gravity;

/* JADX INFO: renamed from: N.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC1656r {
    /* JADX INFO: renamed from: a */
    public static void m6369a(int i10, int i11, int i12, Rect rect, Rect rect2, int i13) {
        Gravity.apply(i10, i11, i12, rect, rect2, i13);
    }

    /* JADX INFO: renamed from: b */
    public static int m6370b(int i10, int i11) {
        return Gravity.getAbsoluteGravity(i10, i11);
    }
}
