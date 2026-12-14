package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
abstract class AbstractC3861l {
    /* JADX INFO: renamed from: a */
    static int m17333a(RecyclerView.C3814A c3814a, AbstractC3858i abstractC3858i, View view, View view2, RecyclerView.AbstractC3833p abstractC3833p, boolean z10) {
        if (abstractC3833p.m16912O() == 0 || c3814a.m16749b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return Math.abs(abstractC3833p.m16950l0(view) - abstractC3833p.m16950l0(view2)) + 1;
        }
        return Math.min(abstractC3858i.mo17312n(), abstractC3858i.mo17302d(view2) - abstractC3858i.mo17305g(view));
    }

    /* JADX INFO: renamed from: b */
    static int m17334b(RecyclerView.C3814A c3814a, AbstractC3858i abstractC3858i, View view, View view2, RecyclerView.AbstractC3833p abstractC3833p, boolean z10, boolean z11) {
        if (abstractC3833p.m16912O() == 0 || c3814a.m16749b() == 0 || view == null || view2 == null) {
            return 0;
        }
        int iMax = z11 ? Math.max(0, (c3814a.m16749b() - Math.max(abstractC3833p.m16950l0(view), abstractC3833p.m16950l0(view2))) - 1) : Math.max(0, Math.min(abstractC3833p.m16950l0(view), abstractC3833p.m16950l0(view2)));
        if (z10) {
            return Math.round((iMax * (Math.abs(abstractC3858i.mo17302d(view2) - abstractC3858i.mo17305g(view)) / (Math.abs(abstractC3833p.m16950l0(view) - abstractC3833p.m16950l0(view2)) + 1))) + (abstractC3858i.mo17311m() - abstractC3858i.mo17305g(view)));
        }
        return iMax;
    }

    /* JADX INFO: renamed from: c */
    static int m17335c(RecyclerView.C3814A c3814a, AbstractC3858i abstractC3858i, View view, View view2, RecyclerView.AbstractC3833p abstractC3833p, boolean z10) {
        if (abstractC3833p.m16912O() == 0 || c3814a.m16749b() == 0 || view == null || view2 == null) {
            return 0;
        }
        if (!z10) {
            return c3814a.m16749b();
        }
        return (int) (((abstractC3858i.mo17302d(view2) - abstractC3858i.mo17305g(view)) / (Math.abs(abstractC3833p.m16950l0(view) - abstractC3833p.m16950l0(view2)) + 1)) * c3814a.m16749b());
    }
}
