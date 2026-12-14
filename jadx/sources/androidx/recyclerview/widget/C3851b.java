package androidx.recyclerview.widget;

import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: renamed from: androidx.recyclerview.widget.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
class C3851b {

    /* JADX INFO: renamed from: a */
    final b f15425a;

    /* JADX INFO: renamed from: b */
    final a f15426b = new a();

    /* JADX INFO: renamed from: c */
    final List f15427c = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class a {

        /* JADX INFO: renamed from: a */
        long f15428a = 0;

        /* JADX INFO: renamed from: b */
        a f15429b;

        a() {
        }

        /* JADX INFO: renamed from: c */
        private void m17222c() {
            if (this.f15429b == null) {
                this.f15429b = new a();
            }
        }

        /* JADX INFO: renamed from: a */
        void m17223a(int i10) {
            if (i10 < 64) {
                this.f15428a &= ~(1 << i10);
                return;
            }
            a aVar = this.f15429b;
            if (aVar != null) {
                aVar.m17223a(i10 - 64);
            }
        }

        /* JADX INFO: renamed from: b */
        int m17224b(int i10) {
            a aVar = this.f15429b;
            if (aVar == null) {
                if (i10 >= 64) {
                    return Long.bitCount(this.f15428a);
                }
                return Long.bitCount(((1 << i10) - 1) & this.f15428a);
            }
            if (i10 >= 64) {
                return aVar.m17224b(i10 - 64) + Long.bitCount(this.f15428a);
            }
            return Long.bitCount(((1 << i10) - 1) & this.f15428a);
        }

        /* JADX INFO: renamed from: d */
        boolean m17225d(int i10) {
            if (i10 < 64) {
                return ((1 << i10) & this.f15428a) != 0;
            }
            m17222c();
            return this.f15429b.m17225d(i10 - 64);
        }

        /* JADX INFO: renamed from: e */
        void m17226e(int i10, boolean z10) {
            if (i10 >= 64) {
                m17222c();
                this.f15429b.m17226e(i10 - 64, z10);
                return;
            }
            long j10 = this.f15428a;
            boolean z11 = (Long.MIN_VALUE & j10) != 0;
            long j11 = (1 << i10) - 1;
            this.f15428a = ((j10 & (~j11)) << 1) | (j10 & j11);
            if (z10) {
                m17229h(i10);
            } else {
                m17223a(i10);
            }
            if (z11 || this.f15429b != null) {
                m17222c();
                this.f15429b.m17226e(0, z11);
            }
        }

        /* JADX INFO: renamed from: f */
        boolean m17227f(int i10) {
            if (i10 >= 64) {
                m17222c();
                return this.f15429b.m17227f(i10 - 64);
            }
            long j10 = 1 << i10;
            long j11 = this.f15428a;
            boolean z10 = (j11 & j10) != 0;
            long j12 = j11 & (~j10);
            this.f15428a = j12;
            long j13 = j10 - 1;
            this.f15428a = (j12 & j13) | Long.rotateRight((~j13) & j12, 1);
            a aVar = this.f15429b;
            if (aVar != null) {
                if (aVar.m17225d(0)) {
                    m17229h(63);
                }
                this.f15429b.m17227f(0);
            }
            return z10;
        }

        /* JADX INFO: renamed from: g */
        void m17228g() {
            this.f15428a = 0L;
            a aVar = this.f15429b;
            if (aVar != null) {
                aVar.m17228g();
            }
        }

        /* JADX INFO: renamed from: h */
        void m17229h(int i10) {
            if (i10 < 64) {
                this.f15428a |= 1 << i10;
            } else {
                m17222c();
                this.f15429b.m17229h(i10 - 64);
            }
        }

        public String toString() {
            if (this.f15429b == null) {
                return Long.toBinaryString(this.f15428a);
            }
            return this.f15429b.toString() + "xx" + Long.toBinaryString(this.f15428a);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    interface b {
        /* JADX INFO: renamed from: a */
        View mo16803a(int i10);

        /* JADX INFO: renamed from: b */
        void mo16804b(View view);

        /* JADX INFO: renamed from: c */
        int mo16805c();

        /* JADX INFO: renamed from: d */
        void mo16806d();

        /* JADX INFO: renamed from: e */
        int mo16807e(View view);

        /* JADX INFO: renamed from: f */
        RecyclerView.AbstractC3817D mo16808f(View view);

        /* JADX INFO: renamed from: g */
        void mo16809g(int i10);

        /* JADX INFO: renamed from: h */
        void mo16810h(View view);

        /* JADX INFO: renamed from: i */
        void mo16811i(View view, int i10);

        /* JADX INFO: renamed from: j */
        void mo16812j(int i10);

        /* JADX INFO: renamed from: k */
        void mo16813k(View view, int i10, ViewGroup.LayoutParams layoutParams);
    }

    C3851b(b bVar) {
        this.f15425a = bVar;
    }

    /* JADX INFO: renamed from: h */
    private int m17202h(int i10) {
        if (i10 < 0) {
            return -1;
        }
        int iMo16805c = this.f15425a.mo16805c();
        int i11 = i10;
        while (i11 < iMo16805c) {
            int iM17224b = i10 - (i11 - this.f15426b.m17224b(i11));
            if (iM17224b == 0) {
                while (this.f15426b.m17225d(i11)) {
                    i11++;
                }
                return i11;
            }
            i11 += iM17224b;
        }
        return -1;
    }

    /* JADX INFO: renamed from: l */
    private void m17203l(View view) {
        this.f15427c.add(view);
        this.f15425a.mo16804b(view);
    }

    /* JADX INFO: renamed from: t */
    private boolean m17204t(View view) {
        if (!this.f15427c.remove(view)) {
            return false;
        }
        this.f15425a.mo16810h(view);
        return true;
    }

    /* JADX INFO: renamed from: a */
    void m17205a(View view, int i10, boolean z10) {
        int iMo16805c = i10 < 0 ? this.f15425a.mo16805c() : m17202h(i10);
        this.f15426b.m17226e(iMo16805c, z10);
        if (z10) {
            m17203l(view);
        }
        this.f15425a.mo16811i(view, iMo16805c);
    }

    /* JADX INFO: renamed from: b */
    void m17206b(View view, boolean z10) {
        m17205a(view, -1, z10);
    }

    /* JADX INFO: renamed from: c */
    void m17207c(View view, int i10, ViewGroup.LayoutParams layoutParams, boolean z10) {
        int iMo16805c = i10 < 0 ? this.f15425a.mo16805c() : m17202h(i10);
        this.f15426b.m17226e(iMo16805c, z10);
        if (z10) {
            m17203l(view);
        }
        this.f15425a.mo16813k(view, iMo16805c, layoutParams);
    }

    /* JADX INFO: renamed from: d */
    void m17208d(int i10) {
        int iM17202h = m17202h(i10);
        this.f15426b.m17227f(iM17202h);
        this.f15425a.mo16809g(iM17202h);
    }

    /* JADX INFO: renamed from: e */
    View m17209e(int i10) {
        int size = this.f15427c.size();
        for (int i11 = 0; i11 < size; i11++) {
            View view = (View) this.f15427c.get(i11);
            RecyclerView.AbstractC3817D abstractC3817DMo16808f = this.f15425a.mo16808f(view);
            if (abstractC3817DMo16808f.m16785m() == i10 && !abstractC3817DMo16808f.m16792t() && !abstractC3817DMo16808f.m16794v()) {
                return view;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: f */
    View m17210f(int i10) {
        return this.f15425a.mo16803a(m17202h(i10));
    }

    /* JADX INFO: renamed from: g */
    int m17211g() {
        return this.f15425a.mo16805c() - this.f15427c.size();
    }

    /* JADX INFO: renamed from: i */
    View m17212i(int i10) {
        return this.f15425a.mo16803a(i10);
    }

    /* JADX INFO: renamed from: j */
    int m17213j() {
        return this.f15425a.mo16805c();
    }

    /* JADX INFO: renamed from: k */
    void m17214k(View view) {
        int iMo16807e = this.f15425a.mo16807e(view);
        if (iMo16807e >= 0) {
            this.f15426b.m17229h(iMo16807e);
            m17203l(view);
        } else {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
    }

    /* JADX INFO: renamed from: m */
    int m17215m(View view) {
        int iMo16807e = this.f15425a.mo16807e(view);
        if (iMo16807e == -1 || this.f15426b.m17225d(iMo16807e)) {
            return -1;
        }
        return iMo16807e - this.f15426b.m17224b(iMo16807e);
    }

    /* JADX INFO: renamed from: n */
    boolean m17216n(View view) {
        return this.f15427c.contains(view);
    }

    /* JADX INFO: renamed from: o */
    void m17217o() {
        this.f15426b.m17228g();
        for (int size = this.f15427c.size() - 1; size >= 0; size--) {
            this.f15425a.mo16810h((View) this.f15427c.get(size));
            this.f15427c.remove(size);
        }
        this.f15425a.mo16806d();
    }

    /* JADX INFO: renamed from: p */
    void m17218p(View view) {
        int iMo16807e = this.f15425a.mo16807e(view);
        if (iMo16807e < 0) {
            return;
        }
        if (this.f15426b.m17227f(iMo16807e)) {
            m17204t(view);
        }
        this.f15425a.mo16812j(iMo16807e);
    }

    /* JADX INFO: renamed from: q */
    void m17219q(int i10) {
        int iM17202h = m17202h(i10);
        View viewMo16803a = this.f15425a.mo16803a(iM17202h);
        if (viewMo16803a == null) {
            return;
        }
        if (this.f15426b.m17227f(iM17202h)) {
            m17204t(viewMo16803a);
        }
        this.f15425a.mo16812j(iM17202h);
    }

    /* JADX INFO: renamed from: r */
    boolean m17220r(View view) {
        int iMo16807e = this.f15425a.mo16807e(view);
        if (iMo16807e == -1) {
            m17204t(view);
            return true;
        }
        if (!this.f15426b.m17225d(iMo16807e)) {
            return false;
        }
        this.f15426b.m17227f(iMo16807e);
        m17204t(view);
        this.f15425a.mo16812j(iMo16807e);
        return true;
    }

    /* JADX INFO: renamed from: s */
    void m17221s(View view) {
        int iMo16807e = this.f15425a.mo16807e(view);
        if (iMo16807e < 0) {
            throw new IllegalArgumentException("view is not a child, cannot hide " + view);
        }
        if (this.f15426b.m17225d(iMo16807e)) {
            this.f15426b.m17223a(iMo16807e);
            m17204t(view);
        } else {
            throw new RuntimeException("trying to unhide a view that was not hidden" + view);
        }
    }

    public String toString() {
        return this.f15426b.toString() + ", hidden list:" + this.f15427c.size();
    }
}
