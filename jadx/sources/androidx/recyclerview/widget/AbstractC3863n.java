package androidx.recyclerview.widget;

import android.view.View;
import android.view.animation.DecelerateInterpolator;
import android.widget.Scroller;

/* JADX INFO: renamed from: androidx.recyclerview.widget.n */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3863n extends RecyclerView.AbstractC3835r {

    /* JADX INFO: renamed from: a */
    RecyclerView f15561a;

    /* JADX INFO: renamed from: b */
    private Scroller f15562b;

    /* JADX INFO: renamed from: c */
    private final RecyclerView.AbstractC3837t f15563c = new a();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.n$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends RecyclerView.AbstractC3837t {

        /* JADX INFO: renamed from: a */
        boolean f15564a = false;

        a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3837t
        /* JADX INFO: renamed from: a */
        public void mo16992a(RecyclerView recyclerView, int i10) {
            super.mo16992a(recyclerView, i10);
            if (i10 == 0 && this.f15564a) {
                this.f15564a = false;
                AbstractC3863n.this.m17356j();
            }
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3837t
        /* JADX INFO: renamed from: b */
        public void mo16993b(RecyclerView recyclerView, int i10, int i11) {
            if (i10 == 0 && i11 == 0) {
                return;
            }
            this.f15564a = true;
        }
    }

    /* JADX INFO: renamed from: e */
    private void m17352e() {
        this.f15561a.m16697Y0(this.f15563c);
        this.f15561a.setOnFlingListener(null);
    }

    /* JADX INFO: renamed from: h */
    private void m17353h() {
        if (this.f15561a.getOnFlingListener() != null) {
            throw new IllegalStateException("An instance of OnFlingListener already set.");
        }
        this.f15561a.m16715k(this.f15563c);
        this.f15561a.setOnFlingListener(this);
    }

    /* JADX INFO: renamed from: i */
    private boolean m17354i(RecyclerView.AbstractC3833p abstractC3833p, int i10, int i11) {
        RecyclerView.AbstractC3843z abstractC3843zMo17326d;
        int iMo17328g;
        if (!(abstractC3833p instanceof RecyclerView.AbstractC3843z.b) || (abstractC3843zMo17326d = mo17326d(abstractC3833p)) == null || (iMo17328g = mo17328g(abstractC3833p, i10, i11)) == -1) {
            return false;
        }
        abstractC3843zMo17326d.m17064p(iMo17328g);
        abstractC3833p.m16911N1(abstractC3843zMo17326d);
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3835r
    /* JADX INFO: renamed from: a */
    public boolean mo16988a(int i10, int i11) {
        RecyclerView.AbstractC3833p layoutManager = this.f15561a.getLayoutManager();
        if (layoutManager == null || this.f15561a.getAdapter() == null) {
            return false;
        }
        int minFlingVelocity = this.f15561a.getMinFlingVelocity();
        return (Math.abs(i11) > minFlingVelocity || Math.abs(i10) > minFlingVelocity) && m17354i(layoutManager, i10, i11);
    }

    /* JADX INFO: renamed from: b */
    public void m17355b(RecyclerView recyclerView) {
        RecyclerView recyclerView2 = this.f15561a;
        if (recyclerView2 == recyclerView) {
            return;
        }
        if (recyclerView2 != null) {
            m17352e();
        }
        this.f15561a = recyclerView;
        if (recyclerView != null) {
            m17353h();
            this.f15562b = new Scroller(this.f15561a.getContext(), new DecelerateInterpolator());
            m17356j();
        }
    }

    /* JADX INFO: renamed from: c */
    public abstract int[] mo17325c(RecyclerView.AbstractC3833p abstractC3833p, View view);

    /* JADX INFO: renamed from: d */
    protected abstract RecyclerView.AbstractC3843z mo17326d(RecyclerView.AbstractC3833p abstractC3833p);

    /* JADX INFO: renamed from: f */
    public abstract View mo17327f(RecyclerView.AbstractC3833p abstractC3833p);

    /* JADX INFO: renamed from: g */
    public abstract int mo17328g(RecyclerView.AbstractC3833p abstractC3833p, int i10, int i11);

    /* JADX INFO: renamed from: j */
    void m17356j() {
        RecyclerView.AbstractC3833p layoutManager;
        View viewMo17327f;
        RecyclerView recyclerView = this.f15561a;
        if (recyclerView == null || (layoutManager = recyclerView.getLayoutManager()) == null || (viewMo17327f = mo17327f(layoutManager)) == null) {
            return;
        }
        int[] iArrMo17325c = mo17325c(layoutManager, viewMo17327f);
        int i10 = iArrMo17325c[0];
        if (i10 == 0 && iArrMo17325c[1] == 0) {
            return;
        }
        this.f15561a.m16719l1(i10, iArrMo17325c[1]);
    }
}
