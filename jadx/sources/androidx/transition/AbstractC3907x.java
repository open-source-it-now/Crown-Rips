package androidx.transition;

import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.transition.x */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3907x {

    /* JADX INFO: renamed from: androidx.transition.x$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {
        /* JADX INFO: renamed from: a */
        static int m17664a(ViewGroup viewGroup, int i10) {
            return viewGroup.getChildDrawingOrder(i10);
        }

        /* JADX INFO: renamed from: b */
        static void m17665b(ViewGroup viewGroup, boolean z10) {
            viewGroup.suppressLayout(z10);
        }
    }

    /* JADX INFO: renamed from: a */
    static void m17663a(ViewGroup viewGroup, boolean z10) {
        a.m17665b(viewGroup, z10);
    }
}
