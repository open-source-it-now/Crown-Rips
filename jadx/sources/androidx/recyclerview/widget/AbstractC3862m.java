package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.m */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3862m extends RecyclerView.AbstractC3830m {

    /* JADX INFO: renamed from: g */
    boolean f15560g = true;

    /* JADX INFO: renamed from: A */
    public final void m17336A(RecyclerView.AbstractC3817D abstractC3817D) {
        m17344I(abstractC3817D);
        m16852h(abstractC3817D);
    }

    /* JADX INFO: renamed from: B */
    public final void m17337B(RecyclerView.AbstractC3817D abstractC3817D) {
        m17345J(abstractC3817D);
    }

    /* JADX INFO: renamed from: C */
    public final void m17338C(RecyclerView.AbstractC3817D abstractC3817D, boolean z10) {
        m17346K(abstractC3817D, z10);
        m16852h(abstractC3817D);
    }

    /* JADX INFO: renamed from: D */
    public final void m17339D(RecyclerView.AbstractC3817D abstractC3817D, boolean z10) {
        m17347L(abstractC3817D, z10);
    }

    /* JADX INFO: renamed from: E */
    public final void m17340E(RecyclerView.AbstractC3817D abstractC3817D) {
        m17348M(abstractC3817D);
        m16852h(abstractC3817D);
    }

    /* JADX INFO: renamed from: F */
    public final void m17341F(RecyclerView.AbstractC3817D abstractC3817D) {
        m17349N(abstractC3817D);
    }

    /* JADX INFO: renamed from: G */
    public final void m17342G(RecyclerView.AbstractC3817D abstractC3817D) {
        m17350O(abstractC3817D);
        m16852h(abstractC3817D);
    }

    /* JADX INFO: renamed from: H */
    public final void m17343H(RecyclerView.AbstractC3817D abstractC3817D) {
        m17351P(abstractC3817D);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: a */
    public boolean mo16846a(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2) {
        int i10;
        int i11;
        return (bVar == null || ((i10 = bVar.f15293a) == (i11 = bVar2.f15293a) && bVar.f15294b == bVar2.f15294b)) ? mo17240w(abstractC3817D) : mo17242y(abstractC3817D, i10, bVar.f15294b, i11, bVar2.f15294b);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: b */
    public boolean mo16847b(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3817D abstractC3817D2, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2) {
        int i10;
        int i11;
        int i12 = bVar.f15293a;
        int i13 = bVar.f15294b;
        if (abstractC3817D2.m16771J()) {
            int i14 = bVar.f15293a;
            i11 = bVar.f15294b;
            i10 = i14;
        } else {
            i10 = bVar2.f15293a;
            i11 = bVar2.f15294b;
        }
        return mo17241x(abstractC3817D, abstractC3817D2, i12, i13, i10, i11);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: c */
    public boolean mo16848c(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2) {
        int i10 = bVar.f15293a;
        int i11 = bVar.f15294b;
        View view = abstractC3817D.f15255a;
        int left = bVar2 == null ? view.getLeft() : bVar2.f15293a;
        int top = bVar2 == null ? view.getTop() : bVar2.f15294b;
        if (abstractC3817D.m16794v() || (i10 == left && i11 == top)) {
            return mo17243z(abstractC3817D);
        }
        view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
        return mo17242y(abstractC3817D, i10, i11, left, top);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: d */
    public boolean mo16849d(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3830m.b bVar, RecyclerView.AbstractC3830m.b bVar2) {
        int i10 = bVar.f15293a;
        int i11 = bVar2.f15293a;
        if (i10 != i11 || bVar.f15294b != bVar2.f15294b) {
            return mo17242y(abstractC3817D, i10, bVar.f15294b, i11, bVar2.f15294b);
        }
        m17340E(abstractC3817D);
        return false;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m
    /* JADX INFO: renamed from: f */
    public boolean mo16850f(RecyclerView.AbstractC3817D abstractC3817D) {
        return !this.f15560g || abstractC3817D.m16792t();
    }

    /* JADX INFO: renamed from: w */
    public abstract boolean mo17240w(RecyclerView.AbstractC3817D abstractC3817D);

    /* JADX INFO: renamed from: x */
    public abstract boolean mo17241x(RecyclerView.AbstractC3817D abstractC3817D, RecyclerView.AbstractC3817D abstractC3817D2, int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: y */
    public abstract boolean mo17242y(RecyclerView.AbstractC3817D abstractC3817D, int i10, int i11, int i12, int i13);

    /* JADX INFO: renamed from: z */
    public abstract boolean mo17243z(RecyclerView.AbstractC3817D abstractC3817D);

    /* JADX INFO: renamed from: K */
    public void m17346K(RecyclerView.AbstractC3817D abstractC3817D, boolean z10) {
    }

    /* JADX INFO: renamed from: L */
    public void m17347L(RecyclerView.AbstractC3817D abstractC3817D, boolean z10) {
    }

    /* JADX INFO: renamed from: I */
    public void m17344I(RecyclerView.AbstractC3817D abstractC3817D) {
    }

    /* JADX INFO: renamed from: J */
    public void m17345J(RecyclerView.AbstractC3817D abstractC3817D) {
    }

    /* JADX INFO: renamed from: M */
    public void m17348M(RecyclerView.AbstractC3817D abstractC3817D) {
    }

    /* JADX INFO: renamed from: N */
    public void m17349N(RecyclerView.AbstractC3817D abstractC3817D) {
    }

    /* JADX INFO: renamed from: O */
    public void m17350O(RecyclerView.AbstractC3817D abstractC3817D) {
    }

    /* JADX INFO: renamed from: P */
    public void m17351P(RecyclerView.AbstractC3817D abstractC3817D) {
    }
}
