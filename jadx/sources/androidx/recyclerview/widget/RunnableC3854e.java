package androidx.recyclerview.widget;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.concurrent.TimeUnit;
import p096I.AbstractC0909n;

/* JADX INFO: renamed from: androidx.recyclerview.widget.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
final class RunnableC3854e implements Runnable {

    /* JADX INFO: renamed from: e */
    static final ThreadLocal f15517e = new ThreadLocal();

    /* JADX INFO: renamed from: f */
    static Comparator f15518f = new a();

    /* JADX INFO: renamed from: b */
    long f15520b;

    /* JADX INFO: renamed from: c */
    long f15521c;

    /* JADX INFO: renamed from: a */
    ArrayList f15519a = new ArrayList();

    /* JADX INFO: renamed from: d */
    private ArrayList f15522d = new ArrayList();

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Comparator {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(c cVar, c cVar2) {
            RecyclerView recyclerView = cVar.f15530d;
            if ((recyclerView == null) != (cVar2.f15530d == null)) {
                return recyclerView == null ? 1 : -1;
            }
            boolean z10 = cVar.f15527a;
            if (z10 != cVar2.f15527a) {
                return z10 ? -1 : 1;
            }
            int i10 = cVar2.f15528b - cVar.f15528b;
            if (i10 != 0) {
                return i10;
            }
            int i11 = cVar.f15529c - cVar2.f15529c;
            if (i11 != 0) {
                return i11;
            }
            return 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class b implements RecyclerView.AbstractC3833p.c {

        /* JADX INFO: renamed from: a */
        int f15523a;

        /* JADX INFO: renamed from: b */
        int f15524b;

        /* JADX INFO: renamed from: c */
        int[] f15525c;

        /* JADX INFO: renamed from: d */
        int f15526d;

        b() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p.c
        /* JADX INFO: renamed from: a */
        public void mo16983a(int i10, int i11) {
            if (i10 < 0) {
                throw new IllegalArgumentException("Layout positions must be non-negative");
            }
            if (i11 < 0) {
                throw new IllegalArgumentException("Pixel distance must be non-negative");
            }
            int i12 = this.f15526d;
            int i13 = i12 * 2;
            int[] iArr = this.f15525c;
            if (iArr == null) {
                int[] iArr2 = new int[4];
                this.f15525c = iArr2;
                Arrays.fill(iArr2, -1);
            } else if (i13 >= iArr.length) {
                int[] iArr3 = new int[i12 * 4];
                this.f15525c = iArr3;
                System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            }
            int[] iArr4 = this.f15525c;
            iArr4[i13] = i10;
            iArr4[i13 + 1] = i11;
            this.f15526d++;
        }

        /* JADX INFO: renamed from: b */
        void m17275b() {
            int[] iArr = this.f15525c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            this.f15526d = 0;
        }

        /* JADX INFO: renamed from: c */
        void m17276c(RecyclerView recyclerView, boolean z10) {
            this.f15526d = 0;
            int[] iArr = this.f15525c;
            if (iArr != null) {
                Arrays.fill(iArr, -1);
            }
            RecyclerView.AbstractC3833p abstractC3833p = recyclerView.f15214s;
            if (recyclerView.f15212r == null || abstractC3833p == null || !abstractC3833p.m16975y0()) {
                return;
            }
            if (z10) {
                if (!recyclerView.f15190d.m17196p()) {
                    abstractC3833p.mo16601u(recyclerView.f15212r.mo16826d(), this);
                }
            } else if (!recyclerView.m16718l0()) {
                abstractC3833p.mo16600t(this.f15523a, this.f15524b, recyclerView.f15205n0, this);
            }
            int i10 = this.f15526d;
            if (i10 > abstractC3833p.f15310m) {
                abstractC3833p.f15310m = i10;
                abstractC3833p.f15311n = z10;
                recyclerView.f15186b.m17019K();
            }
        }

        /* JADX INFO: renamed from: d */
        boolean m17277d(int i10) {
            if (this.f15525c != null) {
                int i11 = this.f15526d * 2;
                for (int i12 = 0; i12 < i11; i12 += 2) {
                    if (this.f15525c[i12] == i10) {
                        return true;
                    }
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: e */
        void m17278e(int i10, int i11) {
            this.f15523a = i10;
            this.f15524b = i11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.e$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class c {

        /* JADX INFO: renamed from: a */
        public boolean f15527a;

        /* JADX INFO: renamed from: b */
        public int f15528b;

        /* JADX INFO: renamed from: c */
        public int f15529c;

        /* JADX INFO: renamed from: d */
        public RecyclerView f15530d;

        /* JADX INFO: renamed from: e */
        public int f15531e;

        c() {
        }

        /* JADX INFO: renamed from: a */
        public void m17279a() {
            this.f15527a = false;
            this.f15528b = 0;
            this.f15529c = 0;
            this.f15530d = null;
            this.f15531e = 0;
        }
    }

    RunnableC3854e() {
    }

    /* JADX INFO: renamed from: b */
    private void m17264b() {
        c cVar;
        int size = this.f15519a.size();
        int i10 = 0;
        for (int i11 = 0; i11 < size; i11++) {
            RecyclerView recyclerView = (RecyclerView) this.f15519a.get(i11);
            if (recyclerView.getWindowVisibility() == 0) {
                recyclerView.f15203m0.m17276c(recyclerView, false);
                i10 += recyclerView.f15203m0.f15526d;
            }
        }
        this.f15522d.ensureCapacity(i10);
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            RecyclerView recyclerView2 = (RecyclerView) this.f15519a.get(i13);
            if (recyclerView2.getWindowVisibility() == 0) {
                b bVar = recyclerView2.f15203m0;
                int iAbs = Math.abs(bVar.f15523a) + Math.abs(bVar.f15524b);
                for (int i14 = 0; i14 < bVar.f15526d * 2; i14 += 2) {
                    if (i12 >= this.f15522d.size()) {
                        cVar = new c();
                        this.f15522d.add(cVar);
                    } else {
                        cVar = (c) this.f15522d.get(i12);
                    }
                    int[] iArr = bVar.f15525c;
                    int i15 = iArr[i14 + 1];
                    cVar.f15527a = i15 <= iAbs;
                    cVar.f15528b = iAbs;
                    cVar.f15529c = i15;
                    cVar.f15530d = recyclerView2;
                    cVar.f15531e = iArr[i14];
                    i12++;
                }
            }
        }
        Collections.sort(this.f15522d, f15518f);
    }

    /* JADX INFO: renamed from: c */
    private void m17265c(c cVar, long j10) {
        RecyclerView.AbstractC3817D abstractC3817DM17269i = m17269i(cVar.f15530d, cVar.f15531e, cVar.f15527a ? Long.MAX_VALUE : j10);
        if (abstractC3817DM17269i == null || abstractC3817DM17269i.f15256b == null || !abstractC3817DM17269i.m16791s() || abstractC3817DM17269i.m16792t()) {
            return;
        }
        m17268h((RecyclerView) abstractC3817DM17269i.f15256b.get(), j10);
    }

    /* JADX INFO: renamed from: d */
    private void m17266d(long j10) {
        for (int i10 = 0; i10 < this.f15522d.size(); i10++) {
            c cVar = (c) this.f15522d.get(i10);
            if (cVar.f15530d == null) {
                return;
            }
            m17265c(cVar, j10);
            cVar.m17279a();
        }
    }

    /* JADX INFO: renamed from: e */
    static boolean m17267e(RecyclerView recyclerView, int i10) {
        int iM17213j = recyclerView.f15192e.m17213j();
        for (int i11 = 0; i11 < iM17213j; i11++) {
            RecyclerView.AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(recyclerView.f15192e.m17212i(i11));
            if (abstractC3817DM16645f0.f15257c == i10 && !abstractC3817DM16645f0.m16792t()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: h */
    private void m17268h(RecyclerView recyclerView, long j10) {
        if (recyclerView == null) {
            return;
        }
        if (recyclerView.f15170J && recyclerView.f15192e.m17213j() != 0) {
            recyclerView.m16691U0();
        }
        b bVar = recyclerView.f15203m0;
        bVar.m17276c(recyclerView, true);
        if (bVar.f15526d != 0) {
            try {
                AbstractC0909n.m3462a("RV Nested Prefetch");
                recyclerView.f15205n0.m16753f(recyclerView.f15212r);
                for (int i10 = 0; i10 < bVar.f15526d * 2; i10 += 2) {
                    m17269i(recyclerView, bVar.f15525c[i10], j10);
                }
                AbstractC0909n.m3463b();
            } catch (Throwable th) {
                AbstractC0909n.m3463b();
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: i */
    private RecyclerView.AbstractC3817D m17269i(RecyclerView recyclerView, int i10, long j10) {
        if (m17267e(recyclerView, i10)) {
            return null;
        }
        RecyclerView.C3839v c3839v = recyclerView.f15186b;
        try {
            recyclerView.m16672G0();
            RecyclerView.AbstractC3817D abstractC3817DM17017I = c3839v.m17017I(i10, false, j10);
            if (abstractC3817DM17017I != null) {
                if (!abstractC3817DM17017I.m16791s() || abstractC3817DM17017I.m16792t()) {
                    c3839v.m17022a(abstractC3817DM17017I, false);
                } else {
                    c3839v.m17011B(abstractC3817DM17017I.f15255a);
                }
            }
            return abstractC3817DM17017I;
        } finally {
            recyclerView.m16676I0(false);
        }
    }

    /* JADX INFO: renamed from: a */
    public void m17270a(RecyclerView recyclerView) {
        this.f15519a.add(recyclerView);
    }

    /* JADX INFO: renamed from: f */
    void m17271f(RecyclerView recyclerView, int i10, int i11) {
        if (recyclerView.isAttachedToWindow() && this.f15520b == 0) {
            this.f15520b = recyclerView.getNanoTime();
            recyclerView.post(this);
        }
        recyclerView.f15203m0.m17278e(i10, i11);
    }

    /* JADX INFO: renamed from: g */
    void m17272g(long j10) {
        m17264b();
        m17266d(j10);
    }

    /* JADX INFO: renamed from: j */
    public void m17273j(RecyclerView recyclerView) {
        this.f15519a.remove(recyclerView);
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            AbstractC0909n.m3462a("RV Prefetch");
            if (!this.f15519a.isEmpty()) {
                int size = this.f15519a.size();
                long jMax = 0;
                for (int i10 = 0; i10 < size; i10++) {
                    RecyclerView recyclerView = (RecyclerView) this.f15519a.get(i10);
                    if (recyclerView.getWindowVisibility() == 0) {
                        jMax = Math.max(recyclerView.getDrawingTime(), jMax);
                    }
                }
                if (jMax != 0) {
                    m17272g(TimeUnit.MILLISECONDS.toNanos(jMax) + this.f15521c);
                }
            }
        } finally {
            this.f15520b = 0L;
            AbstractC0909n.m3463b();
        }
    }
}
