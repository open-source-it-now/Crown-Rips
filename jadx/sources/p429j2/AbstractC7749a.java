package p429j2;

import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: j2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC7749a {

    /* JADX INFO: renamed from: j2.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class a {

        /* JADX INFO: renamed from: a */
        public int f30052a;

        /* JADX INFO: renamed from: b */
        public int f30053b;
    }

    /* JADX INFO: renamed from: a */
    private static boolean m33750a(int i10) {
        return i10 == 0 || i10 == -2;
    }

    /* JADX INFO: renamed from: b */
    public static void m33751b(a aVar, float f10, ViewGroup.LayoutParams layoutParams, int i10, int i11) {
        if (f10 <= 0.0f || layoutParams == null) {
            return;
        }
        if (m33750a(layoutParams.height)) {
            aVar.f30053b = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(aVar.f30052a) - i10) / f10) + i11), aVar.f30053b), 1073741824);
        } else if (m33750a(layoutParams.width)) {
            aVar.f30052a = View.MeasureSpec.makeMeasureSpec(View.resolveSize((int) (((View.MeasureSpec.getSize(aVar.f30053b) - i11) * f10) + i10), aVar.f30052a), 1073741824);
        }
    }
}
