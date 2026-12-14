package androidx.recyclerview.widget;

import android.view.View;

/* JADX INFO: renamed from: androidx.recyclerview.widget.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3855f {

    /* JADX INFO: renamed from: b */
    int f15533b;

    /* JADX INFO: renamed from: c */
    int f15534c;

    /* JADX INFO: renamed from: d */
    int f15535d;

    /* JADX INFO: renamed from: e */
    int f15536e;

    /* JADX INFO: renamed from: h */
    boolean f15539h;

    /* JADX INFO: renamed from: i */
    boolean f15540i;

    /* JADX INFO: renamed from: a */
    boolean f15532a = true;

    /* JADX INFO: renamed from: f */
    int f15537f = 0;

    /* JADX INFO: renamed from: g */
    int f15538g = 0;

    C3855f() {
    }

    /* JADX INFO: renamed from: a */
    boolean m17280a(RecyclerView.C3814A c3814a) {
        int i10 = this.f15534c;
        return i10 >= 0 && i10 < c3814a.m16749b();
    }

    /* JADX INFO: renamed from: b */
    View m17281b(RecyclerView.C3839v c3839v) {
        View viewM17035o = c3839v.m17035o(this.f15534c);
        this.f15534c += this.f15535d;
        return viewM17035o;
    }

    public String toString() {
        return "LayoutState{mAvailable=" + this.f15533b + ", mCurrentPosition=" + this.f15534c + ", mItemDirection=" + this.f15535d + ", mLayoutDirection=" + this.f15536e + ", mStartLine=" + this.f15537f + ", mEndLine=" + this.f15538g + '}';
    }
}
