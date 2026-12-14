package androidx.recyclerview.widget;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;

/* JADX INFO: renamed from: androidx.recyclerview.widget.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3858i {

    /* JADX INFO: renamed from: a */
    protected final RecyclerView.AbstractC3833p f15550a;

    /* JADX INFO: renamed from: b */
    private int f15551b;

    /* JADX INFO: renamed from: c */
    final Rect f15552c;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a extends AbstractC3858i {
        a(RecyclerView.AbstractC3833p abstractC3833p) {
            super(abstractC3833p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: d */
        public int mo17302d(View view) {
            return this.f15550a.m16925Y(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C3834q) view.getLayoutParams())).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: e */
        public int mo17303e(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f15550a.m16924X(view) + ((ViewGroup.MarginLayoutParams) c3834q).leftMargin + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: f */
        public int mo17304f(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f15550a.m16923W(view) + ((ViewGroup.MarginLayoutParams) c3834q).topMargin + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: g */
        public int mo17305g(View view) {
            return this.f15550a.m16922V(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C3834q) view.getLayoutParams())).leftMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: h */
        public int mo17306h() {
            return this.f15550a.m16965s0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: i */
        public int mo17307i() {
            return this.f15550a.m16965s0() - this.f15550a.m16946j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: j */
        public int mo17308j() {
            return this.f15550a.m16946j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: k */
        public int mo17309k() {
            return this.f15550a.m16967t0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: l */
        public int mo17310l() {
            return this.f15550a.m16930c0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: m */
        public int mo17311m() {
            return this.f15550a.m16943i0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: n */
        public int mo17312n() {
            return (this.f15550a.m16965s0() - this.f15550a.m16943i0()) - this.f15550a.m16946j0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: p */
        public int mo17314p(View view) {
            this.f15550a.m16963r0(view, true, this.f15552c);
            return this.f15552c.right;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: q */
        public int mo17315q(View view) {
            this.f15550a.m16963r0(view, true, this.f15552c);
            return this.f15552c.left;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: r */
        public void mo17316r(int i10) {
            this.f15550a.mo16898G0(i10);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.i$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b extends AbstractC3858i {
        b(RecyclerView.AbstractC3833p abstractC3833p) {
            super(abstractC3833p, null);
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: d */
        public int mo17302d(View view) {
            return this.f15550a.m16919T(view) + ((ViewGroup.MarginLayoutParams) ((RecyclerView.C3834q) view.getLayoutParams())).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: e */
        public int mo17303e(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f15550a.m16923W(view) + ((ViewGroup.MarginLayoutParams) c3834q).topMargin + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: f */
        public int mo17304f(View view) {
            RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
            return this.f15550a.m16924X(view) + ((ViewGroup.MarginLayoutParams) c3834q).leftMargin + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: g */
        public int mo17305g(View view) {
            return this.f15550a.m16926Z(view) - ((ViewGroup.MarginLayoutParams) ((RecyclerView.C3834q) view.getLayoutParams())).topMargin;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: h */
        public int mo17306h() {
            return this.f15550a.m16929b0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: i */
        public int mo17307i() {
            return this.f15550a.m16929b0() - this.f15550a.m16941h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: j */
        public int mo17308j() {
            return this.f15550a.m16941h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: k */
        public int mo17309k() {
            return this.f15550a.m16930c0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: l */
        public int mo17310l() {
            return this.f15550a.m16967t0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: m */
        public int mo17311m() {
            return this.f15550a.m16948k0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: n */
        public int mo17312n() {
            return (this.f15550a.m16929b0() - this.f15550a.m16948k0()) - this.f15550a.m16941h0();
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: p */
        public int mo17314p(View view) {
            this.f15550a.m16963r0(view, true, this.f15552c);
            return this.f15552c.bottom;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: q */
        public int mo17315q(View view) {
            this.f15550a.m16963r0(view, true, this.f15552c);
            return this.f15552c.top;
        }

        @Override // androidx.recyclerview.widget.AbstractC3858i
        /* JADX INFO: renamed from: r */
        public void mo17316r(int i10) {
            this.f15550a.mo16899H0(i10);
        }
    }

    /* synthetic */ AbstractC3858i(RecyclerView.AbstractC3833p abstractC3833p, a aVar) {
        this(abstractC3833p);
    }

    /* JADX INFO: renamed from: a */
    public static AbstractC3858i m17299a(RecyclerView.AbstractC3833p abstractC3833p) {
        return new a(abstractC3833p);
    }

    /* JADX INFO: renamed from: b */
    public static AbstractC3858i m17300b(RecyclerView.AbstractC3833p abstractC3833p, int i10) {
        if (i10 == 0) {
            return m17299a(abstractC3833p);
        }
        if (i10 == 1) {
            return m17301c(abstractC3833p);
        }
        throw new IllegalArgumentException("invalid orientation");
    }

    /* JADX INFO: renamed from: c */
    public static AbstractC3858i m17301c(RecyclerView.AbstractC3833p abstractC3833p) {
        return new b(abstractC3833p);
    }

    /* JADX INFO: renamed from: d */
    public abstract int mo17302d(View view);

    /* JADX INFO: renamed from: e */
    public abstract int mo17303e(View view);

    /* JADX INFO: renamed from: f */
    public abstract int mo17304f(View view);

    /* JADX INFO: renamed from: g */
    public abstract int mo17305g(View view);

    /* JADX INFO: renamed from: h */
    public abstract int mo17306h();

    /* JADX INFO: renamed from: i */
    public abstract int mo17307i();

    /* JADX INFO: renamed from: j */
    public abstract int mo17308j();

    /* JADX INFO: renamed from: k */
    public abstract int mo17309k();

    /* JADX INFO: renamed from: l */
    public abstract int mo17310l();

    /* JADX INFO: renamed from: m */
    public abstract int mo17311m();

    /* JADX INFO: renamed from: n */
    public abstract int mo17312n();

    /* JADX INFO: renamed from: o */
    public int m17313o() {
        if (Integer.MIN_VALUE == this.f15551b) {
            return 0;
        }
        return mo17312n() - this.f15551b;
    }

    /* JADX INFO: renamed from: p */
    public abstract int mo17314p(View view);

    /* JADX INFO: renamed from: q */
    public abstract int mo17315q(View view);

    /* JADX INFO: renamed from: r */
    public abstract void mo17316r(int i10);

    /* JADX INFO: renamed from: s */
    public void m17317s() {
        this.f15551b = mo17312n();
    }

    private AbstractC3858i(RecyclerView.AbstractC3833p abstractC3833p) {
        this.f15551b = Integer.MIN_VALUE;
        this.f15552c = new Rect();
        this.f15550a = abstractC3833p;
    }
}
