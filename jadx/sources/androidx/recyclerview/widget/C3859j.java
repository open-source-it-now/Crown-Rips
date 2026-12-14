package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.PointF;
import android.util.DisplayMetrics;
import android.view.View;
import com.google.android.gms.common.api.Api;

/* JADX INFO: renamed from: androidx.recyclerview.widget.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3859j extends AbstractC3863n {

    /* JADX INFO: renamed from: d */
    private AbstractC3858i f15553d;

    /* JADX INFO: renamed from: e */
    private AbstractC3858i f15554e;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends C3856g {
        a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.C3856g, androidx.recyclerview.widget.RecyclerView.AbstractC3843z
        /* JADX INFO: renamed from: o */
        protected void mo17063o(View view, RecyclerView.C3814A c3814a, RecyclerView.AbstractC3843z.a aVar) {
            C3859j c3859j = C3859j.this;
            int[] iArrMo17325c = c3859j.mo17325c(c3859j.f15561a.getLayoutManager(), view);
            int i10 = iArrMo17325c[0];
            int i11 = iArrMo17325c[1];
            int iM17290w = m17290w(Math.max(Math.abs(i10), Math.abs(i11)));
            if (iM17290w > 0) {
                aVar.m17071d(i10, i11, iM17290w, this.f15542j);
            }
        }

        @Override // androidx.recyclerview.widget.C3856g
        /* JADX INFO: renamed from: v */
        protected float mo17289v(DisplayMetrics displayMetrics) {
            return 100.0f / displayMetrics.densityDpi;
        }

        @Override // androidx.recyclerview.widget.C3856g
        /* JADX INFO: renamed from: x */
        protected int mo17291x(int i10) {
            return Math.min(100, super.mo17291x(i10));
        }
    }

    /* JADX INFO: renamed from: k */
    private int m17318k(View view, AbstractC3858i abstractC3858i) {
        return (abstractC3858i.mo17305g(view) + (abstractC3858i.mo17303e(view) / 2)) - (abstractC3858i.mo17311m() + (abstractC3858i.mo17312n() / 2));
    }

    /* JADX INFO: renamed from: l */
    private View m17319l(RecyclerView.AbstractC3833p abstractC3833p, AbstractC3858i abstractC3858i) {
        int iM16912O = abstractC3833p.m16912O();
        View view = null;
        if (iM16912O == 0) {
            return null;
        }
        int iMo17311m = abstractC3858i.mo17311m() + (abstractC3858i.mo17312n() / 2);
        int i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        for (int i11 = 0; i11 < iM16912O; i11++) {
            View viewM16910N = abstractC3833p.m16910N(i11);
            int iAbs = Math.abs((abstractC3858i.mo17305g(viewM16910N) + (abstractC3858i.mo17303e(viewM16910N) / 2)) - iMo17311m);
            if (iAbs < i10) {
                view = viewM16910N;
                i10 = iAbs;
            }
        }
        return view;
    }

    /* JADX INFO: renamed from: m */
    private AbstractC3858i m17320m(RecyclerView.AbstractC3833p abstractC3833p) {
        AbstractC3858i abstractC3858i = this.f15554e;
        if (abstractC3858i == null || abstractC3858i.f15550a != abstractC3833p) {
            this.f15554e = AbstractC3858i.m17299a(abstractC3833p);
        }
        return this.f15554e;
    }

    /* JADX INFO: renamed from: n */
    private AbstractC3858i m17321n(RecyclerView.AbstractC3833p abstractC3833p) {
        if (abstractC3833p.mo16597q()) {
            return m17322o(abstractC3833p);
        }
        if (abstractC3833p.mo16595p()) {
            return m17320m(abstractC3833p);
        }
        return null;
    }

    /* JADX INFO: renamed from: o */
    private AbstractC3858i m17322o(RecyclerView.AbstractC3833p abstractC3833p) {
        AbstractC3858i abstractC3858i = this.f15553d;
        if (abstractC3858i == null || abstractC3858i.f15550a != abstractC3833p) {
            this.f15553d = AbstractC3858i.m17301c(abstractC3833p);
        }
        return this.f15553d;
    }

    /* JADX INFO: renamed from: p */
    private boolean m17323p(RecyclerView.AbstractC3833p abstractC3833p, int i10, int i11) {
        if (abstractC3833p.mo16595p()) {
            return i10 > 0;
        }
        return i11 > 0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: q */
    private boolean m17324q(RecyclerView.AbstractC3833p abstractC3833p) {
        PointF pointFMo16586c;
        int iM16933e = abstractC3833p.m16933e();
        if (!(abstractC3833p instanceof RecyclerView.AbstractC3843z.b) || (pointFMo16586c = ((RecyclerView.AbstractC3843z.b) abstractC3833p).mo16586c(iM16933e - 1)) == null) {
            return false;
        }
        return pointFMo16586c.x < 0.0f || pointFMo16586c.y < 0.0f;
    }

    @Override // androidx.recyclerview.widget.AbstractC3863n
    /* JADX INFO: renamed from: c */
    public int[] mo17325c(RecyclerView.AbstractC3833p abstractC3833p, View view) {
        int[] iArr = new int[2];
        if (abstractC3833p.mo16595p()) {
            iArr[0] = m17318k(view, m17320m(abstractC3833p));
        } else {
            iArr[0] = 0;
        }
        if (abstractC3833p.mo16597q()) {
            iArr[1] = m17318k(view, m17322o(abstractC3833p));
            return iArr;
        }
        iArr[1] = 0;
        return iArr;
    }

    @Override // androidx.recyclerview.widget.AbstractC3863n
    /* JADX INFO: renamed from: d */
    protected RecyclerView.AbstractC3843z mo17326d(RecyclerView.AbstractC3833p abstractC3833p) {
        if (abstractC3833p instanceof RecyclerView.AbstractC3843z.b) {
            return new a(this.f15561a.getContext());
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC3863n
    /* JADX INFO: renamed from: f */
    public View mo17327f(RecyclerView.AbstractC3833p abstractC3833p) {
        if (abstractC3833p.mo16597q()) {
            return m17319l(abstractC3833p, m17322o(abstractC3833p));
        }
        if (abstractC3833p.mo16595p()) {
            return m17319l(abstractC3833p, m17320m(abstractC3833p));
        }
        return null;
    }

    @Override // androidx.recyclerview.widget.AbstractC3863n
    /* JADX INFO: renamed from: g */
    public int mo17328g(RecyclerView.AbstractC3833p abstractC3833p, int i10, int i11) {
        AbstractC3858i abstractC3858iM17321n;
        int iM16933e = abstractC3833p.m16933e();
        if (iM16933e == 0 || (abstractC3858iM17321n = m17321n(abstractC3833p)) == null) {
            return -1;
        }
        int iM16912O = abstractC3833p.m16912O();
        View view = null;
        int i12 = Integer.MAX_VALUE;
        int i13 = Integer.MIN_VALUE;
        View view2 = null;
        for (int i14 = 0; i14 < iM16912O; i14++) {
            View viewM16910N = abstractC3833p.m16910N(i14);
            if (viewM16910N != null) {
                int iM17318k = m17318k(viewM16910N, abstractC3858iM17321n);
                if (iM17318k <= 0 && iM17318k > i13) {
                    view2 = viewM16910N;
                    i13 = iM17318k;
                }
                if (iM17318k >= 0 && iM17318k < i12) {
                    view = viewM16910N;
                    i12 = iM17318k;
                }
            }
        }
        boolean zM17323p = m17323p(abstractC3833p, i10, i11);
        if (zM17323p && view != null) {
            return abstractC3833p.m16950l0(view);
        }
        if (!zM17323p && view2 != null) {
            return abstractC3833p.m16950l0(view2);
        }
        if (zM17323p) {
            view = view2;
        }
        if (view == null) {
            return -1;
        }
        int iM16950l0 = abstractC3833p.m16950l0(view) + (m17324q(abstractC3833p) == zM17323p ? -1 : 1);
        if (iM16950l0 < 0 || iM16950l0 >= iM16933e) {
            return -1;
        }
        return iM16950l0;
    }
}
