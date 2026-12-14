package androidx.recyclerview.widget;

import android.content.Context;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import java.util.Arrays;
import p168O.C1759i;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class GridLayoutManager extends LinearLayoutManager {

    /* JADX INFO: renamed from: I */
    boolean f15090I;

    /* JADX INFO: renamed from: J */
    int f15091J;

    /* JADX INFO: renamed from: K */
    int[] f15092K;

    /* JADX INFO: renamed from: L */
    View[] f15093L;

    /* JADX INFO: renamed from: M */
    final SparseIntArray f15094M;

    /* JADX INFO: renamed from: N */
    final SparseIntArray f15095N;

    /* JADX INFO: renamed from: O */
    AbstractC3809c f15096O;

    /* JADX INFO: renamed from: P */
    final Rect f15097P;

    /* JADX INFO: renamed from: Q */
    private boolean f15098Q;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class C3807a extends AbstractC3809c {
        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC3809c
        /* JADX INFO: renamed from: e */
        public int mo16535e(int i10, int i11) {
            return i10 % i11;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC3809c
        /* JADX INFO: renamed from: f */
        public int mo16536f(int i10) {
            return 1;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3809c {

        /* JADX INFO: renamed from: a */
        final SparseIntArray f15101a = new SparseIntArray();

        /* JADX INFO: renamed from: b */
        final SparseIntArray f15102b = new SparseIntArray();

        /* JADX INFO: renamed from: c */
        private boolean f15103c = false;

        /* JADX INFO: renamed from: d */
        private boolean f15104d = false;

        /* JADX INFO: renamed from: a */
        static int m16539a(SparseIntArray sparseIntArray, int i10) {
            int size = sparseIntArray.size() - 1;
            int i11 = 0;
            while (i11 <= size) {
                int i12 = (i11 + size) >>> 1;
                if (sparseIntArray.keyAt(i12) < i10) {
                    i11 = i12 + 1;
                } else {
                    size = i12 - 1;
                }
            }
            int i13 = i11 - 1;
            if (i13 < 0 || i13 >= sparseIntArray.size()) {
                return -1;
            }
            return sparseIntArray.keyAt(i13);
        }

        /* JADX INFO: renamed from: b */
        int m16540b(int i10, int i11) {
            if (!this.f15104d) {
                return m16542d(i10, i11);
            }
            int i12 = this.f15102b.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iM16542d = m16542d(i10, i11);
            this.f15102b.put(i10, iM16542d);
            return iM16542d;
        }

        /* JADX INFO: renamed from: c */
        int m16541c(int i10, int i11) {
            if (!this.f15103c) {
                return mo16535e(i10, i11);
            }
            int i12 = this.f15101a.get(i10, -1);
            if (i12 != -1) {
                return i12;
            }
            int iMo16535e = mo16535e(i10, i11);
            this.f15101a.put(i10, iMo16535e);
            return iMo16535e;
        }

        /* JADX INFO: renamed from: d */
        public int m16542d(int i10, int i11) {
            int i12;
            int i13;
            int iM16541c;
            int iM16539a;
            if (!this.f15104d || (iM16539a = m16539a(this.f15102b, i10)) == -1) {
                i12 = 0;
                i13 = 0;
                iM16541c = 0;
            } else {
                i12 = this.f15102b.get(iM16539a);
                i13 = iM16539a + 1;
                iM16541c = m16541c(iM16539a, i11) + mo16536f(iM16539a);
                if (iM16541c == i11) {
                    i12++;
                    iM16541c = 0;
                }
            }
            int iMo16536f = mo16536f(i10);
            while (i13 < i10) {
                int iMo16536f2 = mo16536f(i13);
                iM16541c += iMo16536f2;
                if (iM16541c == i11) {
                    i12++;
                    iM16541c = 0;
                } else if (iM16541c > i11) {
                    i12++;
                    iM16541c = iMo16536f2;
                }
                i13++;
            }
            return iM16541c + iMo16536f > i11 ? i12 + 1 : i12;
        }

        /* JADX INFO: renamed from: e */
        public abstract int mo16535e(int i10, int i11);

        /* JADX INFO: renamed from: f */
        public abstract int mo16536f(int i10);

        /* JADX INFO: renamed from: g */
        public void m16543g() {
            this.f15102b.clear();
        }

        /* JADX INFO: renamed from: h */
        public void m16544h() {
            this.f15101a.clear();
        }
    }

    public GridLayoutManager(Context context, AttributeSet attributeSet, int i10, int i11) {
        super(context, attributeSet, i10, i11);
        this.f15090I = false;
        this.f15091J = -1;
        this.f15094M = new SparseIntArray();
        this.f15095N = new SparseIntArray();
        this.f15096O = new C3807a();
        this.f15097P = new Rect();
        m16526d3(RecyclerView.AbstractC3833p.m16881m0(context, attributeSet, i10, i11).f15319b);
    }

    /* JADX INFO: renamed from: N2 */
    private void m16489N2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10, boolean z10) {
        int i11;
        int i12;
        int i13;
        int i14 = 0;
        if (z10) {
            i13 = 1;
            i12 = i10;
            i11 = 0;
        } else {
            i11 = i10 - 1;
            i12 = -1;
            i13 = -1;
        }
        while (i11 != i12) {
            View view = this.f15093L[i11];
            C3808b c3808b = (C3808b) view.getLayoutParams();
            int iM16500Z2 = m16500Z2(c3839v, c3814a, m16950l0(view));
            c3808b.f15100f = iM16500Z2;
            c3808b.f15099e = i14;
            i14 += iM16500Z2;
            i11 += i13;
        }
    }

    /* JADX INFO: renamed from: O2 */
    private void m16490O2() {
        int iM16912O = m16912O();
        for (int i10 = 0; i10 < iM16912O; i10++) {
            C3808b c3808b = (C3808b) m16910N(i10).getLayoutParams();
            int iM16984a = c3808b.m16984a();
            this.f15094M.put(iM16984a, c3808b.m16538f());
            this.f15095N.put(iM16984a, c3808b.m16537e());
        }
    }

    /* JADX INFO: renamed from: P2 */
    private void m16491P2(int i10) {
        this.f15092K = m16492Q2(this.f15092K, this.f15091J, i10);
    }

    /* JADX INFO: renamed from: Q2 */
    static int[] m16492Q2(int[] iArr, int i10, int i11) {
        int i12;
        if (iArr == null || iArr.length != i10 + 1 || iArr[iArr.length - 1] != i11) {
            iArr = new int[i10 + 1];
        }
        int i13 = 0;
        iArr[0] = 0;
        int i14 = i11 / i10;
        int i15 = i11 % i10;
        int i16 = 0;
        for (int i17 = 1; i17 <= i10; i17++) {
            i13 += i15;
            if (i13 <= 0 || i10 - i13 >= i15) {
                i12 = i14;
            } else {
                i12 = i14 + 1;
                i13 -= i10;
            }
            i16 += i12;
            iArr[i17] = i16;
        }
        return iArr;
    }

    /* JADX INFO: renamed from: R2 */
    private void m16493R2() {
        this.f15094M.clear();
        this.f15095N.clear();
    }

    /* JADX INFO: renamed from: S2 */
    private int m16494S2(RecyclerView.C3814A c3814a) {
        if (m16912O() != 0 && c3814a.m16749b() != 0) {
            m16582X1();
            boolean zM16599r2 = m16599r2();
            View viewM16585b2 = m16585b2(!zM16599r2, true);
            View viewM16584a2 = m16584a2(!zM16599r2, true);
            if (viewM16585b2 != null && viewM16584a2 != null) {
                int iM16540b = this.f15096O.m16540b(m16950l0(viewM16585b2), this.f15091J);
                int iM16540b2 = this.f15096O.m16540b(m16950l0(viewM16584a2), this.f15091J);
                int iMax = this.f15118x ? Math.max(0, ((this.f15096O.m16540b(c3814a.m16749b() - 1, this.f15091J) + 1) - Math.max(iM16540b, iM16540b2)) - 1) : Math.max(0, Math.min(iM16540b, iM16540b2));
                if (zM16599r2) {
                    return Math.round((iMax * (Math.abs(this.f15115u.mo17302d(viewM16584a2) - this.f15115u.mo17305g(viewM16585b2)) / ((this.f15096O.m16540b(m16950l0(viewM16584a2), this.f15091J) - this.f15096O.m16540b(m16950l0(viewM16585b2), this.f15091J)) + 1))) + (this.f15115u.mo17311m() - this.f15115u.mo17305g(viewM16585b2)));
                }
                return iMax;
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: T2 */
    private int m16495T2(RecyclerView.C3814A c3814a) {
        if (m16912O() != 0 && c3814a.m16749b() != 0) {
            m16582X1();
            View viewM16585b2 = m16585b2(!m16599r2(), true);
            View viewM16584a2 = m16584a2(!m16599r2(), true);
            if (viewM16585b2 != null && viewM16584a2 != null) {
                if (!m16599r2()) {
                    return this.f15096O.m16540b(c3814a.m16749b() - 1, this.f15091J) + 1;
                }
                return (int) (((this.f15115u.mo17302d(viewM16584a2) - this.f15115u.mo17305g(viewM16585b2)) / ((this.f15096O.m16540b(m16950l0(viewM16584a2), this.f15091J) - this.f15096O.m16540b(m16950l0(viewM16585b2), this.f15091J)) + 1)) * (this.f15096O.m16540b(c3814a.m16749b() - 1, this.f15091J) + 1));
            }
        }
        return 0;
    }

    /* JADX INFO: renamed from: U2 */
    private void m16496U2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, LinearLayoutManager.C3810a c3810a, int i10) {
        boolean z10 = i10 == 1;
        int iM16499Y2 = m16499Y2(c3839v, c3814a, c3810a.f15122b);
        if (z10) {
            while (iM16499Y2 > 0) {
                int i11 = c3810a.f15122b;
                if (i11 <= 0) {
                    return;
                }
                int i12 = i11 - 1;
                c3810a.f15122b = i12;
                iM16499Y2 = m16499Y2(c3839v, c3814a, i12);
            }
            return;
        }
        int iM16749b = c3814a.m16749b() - 1;
        int i13 = c3810a.f15122b;
        while (i13 < iM16749b) {
            int i14 = i13 + 1;
            int iM16499Y3 = m16499Y2(c3839v, c3814a, i14);
            if (iM16499Y3 <= iM16499Y2) {
                break;
            }
            i13 = i14;
            iM16499Y2 = iM16499Y3;
        }
        c3810a.f15122b = i13;
    }

    /* JADX INFO: renamed from: V2 */
    private void m16497V2() {
        View[] viewArr = this.f15093L;
        if (viewArr == null || viewArr.length != this.f15091J) {
            this.f15093L = new View[this.f15091J];
        }
    }

    /* JADX INFO: renamed from: X2 */
    private int m16498X2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10) {
        if (!c3814a.m16752e()) {
            return this.f15096O.m16540b(i10, this.f15091J);
        }
        int iM17026f = c3839v.m17026f(i10);
        if (iM17026f != -1) {
            return this.f15096O.m16540b(iM17026f, this.f15091J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. " + i10);
        return 0;
    }

    /* JADX INFO: renamed from: Y2 */
    private int m16499Y2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10) {
        if (!c3814a.m16752e()) {
            return this.f15096O.m16541c(i10, this.f15091J);
        }
        int i11 = this.f15095N.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM17026f = c3839v.m17026f(i10);
        if (iM17026f != -1) {
            return this.f15096O.m16541c(iM17026f, this.f15091J);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 0;
    }

    /* JADX INFO: renamed from: Z2 */
    private int m16500Z2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, int i10) {
        if (!c3814a.m16752e()) {
            return this.f15096O.mo16536f(i10);
        }
        int i11 = this.f15094M.get(i10, -1);
        if (i11 != -1) {
            return i11;
        }
        int iM17026f = c3839v.m17026f(i10);
        if (iM17026f != -1) {
            return this.f15096O.mo16536f(iM17026f);
        }
        Log.w("GridLayoutManager", "Cannot find span size for pre layout position. It is not cached, not in the adapter. Pos:" + i10);
        return 1;
    }

    /* JADX INFO: renamed from: a3 */
    private void m16501a3(float f10, int i10) {
        m16491P2(Math.max(Math.round(f10 * this.f15091J), i10));
    }

    /* JADX INFO: renamed from: b3 */
    private void m16502b3(View view, int i10, boolean z10) {
        int iM16878P;
        int iM16878P2;
        C3808b c3808b = (C3808b) view.getLayoutParams();
        Rect rect = c3808b.f15323b;
        int i11 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c3808b).topMargin + ((ViewGroup.MarginLayoutParams) c3808b).bottomMargin;
        int i12 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c3808b).leftMargin + ((ViewGroup.MarginLayoutParams) c3808b).rightMargin;
        int iM16520W2 = m16520W2(c3808b.f15099e, c3808b.f15100f);
        if (this.f15113s == 1) {
            iM16878P2 = RecyclerView.AbstractC3833p.m16878P(iM16520W2, i10, i12, ((ViewGroup.MarginLayoutParams) c3808b).width, false);
            iM16878P = RecyclerView.AbstractC3833p.m16878P(this.f15115u.mo17312n(), m16930c0(), i11, ((ViewGroup.MarginLayoutParams) c3808b).height, true);
        } else {
            int iM16878P3 = RecyclerView.AbstractC3833p.m16878P(iM16520W2, i10, i11, ((ViewGroup.MarginLayoutParams) c3808b).height, false);
            int iM16878P4 = RecyclerView.AbstractC3833p.m16878P(this.f15115u.mo17312n(), m16967t0(), i12, ((ViewGroup.MarginLayoutParams) c3808b).width, true);
            iM16878P = iM16878P3;
            iM16878P2 = iM16878P4;
        }
        m16503c3(view, iM16878P2, iM16878P, z10);
    }

    /* JADX INFO: renamed from: c3 */
    private void m16503c3(View view, int i10, int i11, boolean z10) {
        RecyclerView.C3834q c3834q = (RecyclerView.C3834q) view.getLayoutParams();
        if (z10 ? m16908L1(view, i10, i11, c3834q) : m16904J1(view, i10, i11, c3834q)) {
            view.measure(i10, i11);
        }
    }

    /* JADX INFO: renamed from: e3 */
    private void m16504e3() {
        int iM16929b0;
        int iM16948k0;
        if (m16596p2() == 1) {
            iM16929b0 = m16965s0() - m16946j0();
            iM16948k0 = m16943i0();
        } else {
            iM16929b0 = m16929b0() - m16941h0();
            iM16948k0 = m16948k0();
        }
        m16491P2(iM16929b0 - iM16948k0);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A */
    public int mo16505A(RecyclerView.C3814A c3814a) {
        return this.f15098Q ? m16495T2(c3814a) : super.mo16505A(c3814a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: A1 */
    public int mo16506A1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        m16504e3();
        m16497V2();
        return super.mo16506A1(i10, c3839v, c3814a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: C1 */
    public int mo16507C1(int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        m16504e3();
        m16497V2();
        return super.mo16507C1(i10, c3839v, c3814a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: E2 */
    public void mo16508E2(boolean z10) {
        if (z10) {
            throw new UnsupportedOperationException("GridLayoutManager does not support stack from end. Consider using reverse layout");
        }
        super.mo16508E2(false);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: G1 */
    public void mo16509G1(Rect rect, int i10, int i11) {
        int iM16882s;
        int iM16882s2;
        if (this.f15092K == null) {
            super.mo16509G1(rect, i10, i11);
        }
        int iM16943i0 = m16943i0() + m16946j0();
        int iM16948k0 = m16948k0() + m16941h0();
        if (this.f15113s == 1) {
            iM16882s2 = RecyclerView.AbstractC3833p.m16882s(i11, rect.height() + iM16948k0, m16936f0());
            int[] iArr = this.f15092K;
            iM16882s = RecyclerView.AbstractC3833p.m16882s(i10, iArr[iArr.length - 1] + iM16943i0, m16939g0());
        } else {
            iM16882s = RecyclerView.AbstractC3833p.m16882s(i10, rect.width() + iM16943i0, m16939g0());
            int[] iArr2 = this.f15092K;
            iM16882s2 = RecyclerView.AbstractC3833p.m16882s(i11, iArr2[iArr2.length - 1] + iM16948k0, m16936f0());
        }
        m16896F1(iM16882s, iM16882s2);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: I */
    public RecyclerView.C3834q mo16510I() {
        return this.f15113s == 0 ? new C3808b(-2, -1) : new C3808b(-1, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: J */
    public RecyclerView.C3834q mo16511J(Context context, AttributeSet attributeSet) {
        return new C3808b(context, attributeSet);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: K */
    public RecyclerView.C3834q mo16512K(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3808b((ViewGroup.MarginLayoutParams) layoutParams) : new C3808b(layoutParams);
    }

    /* JADX WARN: Code duplicated, block: B:72:0x00fb  */
    /* JADX WARN: Code duplicated, block: B:73:0x0111  */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00d3, code lost:
    
        if (r13 == (r2 > r15)) goto L47;
     */
    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: N0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public View mo16513N0(View view, int i10, RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        int iM16912O;
        int i11;
        int iM16912O2;
        View view2;
        View view3;
        View view4;
        int i12;
        int i13;
        int i14;
        RecyclerView.C3839v c3839v2 = c3839v;
        RecyclerView.C3814A c3814a2 = c3814a;
        View viewM16897G = m16897G(view);
        View view5 = null;
        if (viewM16897G == null) {
            return null;
        }
        C3808b c3808b = (C3808b) viewM16897G.getLayoutParams();
        int i15 = c3808b.f15099e;
        int i16 = c3808b.f15100f + i15;
        if (super.mo16513N0(view, i10, c3839v, c3814a) == null) {
            return null;
        }
        if ((m16580V1(i10) == 1) != this.f15118x) {
            iM16912O2 = m16912O() - 1;
            iM16912O = -1;
            i11 = -1;
        } else {
            iM16912O = m16912O();
            i11 = 1;
            iM16912O2 = 0;
        }
        boolean z10 = this.f15113s == 1 && m16598q2();
        int iM16498X2 = m16498X2(c3839v2, c3814a2, iM16912O2);
        int i17 = -1;
        int i18 = -1;
        int iMin = 0;
        int iMin2 = 0;
        int i19 = iM16912O2;
        View view6 = null;
        while (i19 != iM16912O) {
            int iM16498X3 = m16498X2(c3839v2, c3814a2, i19);
            View viewM16910N = m16910N(i19);
            if (viewM16910N == viewM16897G) {
                break;
            }
            if (!viewM16910N.hasFocusable() || iM16498X3 == iM16498X2) {
                C3808b c3808b2 = (C3808b) viewM16910N.getLayoutParams();
                int i20 = c3808b2.f15099e;
                view2 = viewM16897G;
                int i21 = c3808b2.f15100f + i20;
                if (viewM16910N.hasFocusable() && i20 == i15 && i21 == i16) {
                    return viewM16910N;
                }
                if (!(viewM16910N.hasFocusable() && view5 == null) && (viewM16910N.hasFocusable() || view6 != null)) {
                    view3 = view5;
                    int iMin3 = Math.min(i21, i16) - Math.max(i20, i15);
                    if (!viewM16910N.hasFocusable()) {
                        if (view3 == null) {
                            view4 = view6;
                            i12 = iMin;
                            if (m16888C0(viewM16910N, false, true)) {
                                i13 = iMin2;
                                if (iMin3 > i13) {
                                    i14 = i18;
                                } else if (iMin3 == i13) {
                                    i14 = i18;
                                    if (z10 == (i20 > i14)) {
                                    }
                                    iMin = i12;
                                    view5 = view3;
                                    i19 += i11;
                                    c3839v2 = c3839v;
                                    c3814a2 = c3814a;
                                    viewM16897G = view2;
                                } else {
                                    i14 = i18;
                                }
                                if (viewM16910N.hasFocusable()) {
                                    i18 = i14;
                                    iMin2 = i13;
                                    i17 = c3808b2.f15099e;
                                    view6 = view4;
                                    view5 = viewM16910N;
                                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                                } else {
                                    int i22 = c3808b2.f15099e;
                                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                                    view6 = viewM16910N;
                                    i18 = i22;
                                    iMin = i12;
                                    view5 = view3;
                                }
                                i19 += i11;
                                c3839v2 = c3839v;
                                c3814a2 = c3814a;
                                viewM16897G = view2;
                            }
                            i18 = i14;
                            iMin2 = i13;
                            view6 = view4;
                            iMin = i12;
                            view5 = view3;
                            i19 += i11;
                            c3839v2 = c3839v;
                            c3814a2 = c3814a;
                            viewM16897G = view2;
                        }
                        i14 = i18;
                        i13 = iMin2;
                        i18 = i14;
                        iMin2 = i13;
                        view6 = view4;
                        iMin = i12;
                        view5 = view3;
                        i19 += i11;
                        c3839v2 = c3839v;
                        c3814a2 = c3814a;
                        viewM16897G = view2;
                    } else if (iMin3 <= iMin) {
                        if (iMin3 == iMin) {
                        }
                    }
                } else {
                    view3 = view5;
                }
                view4 = view6;
                i12 = iMin;
                i14 = i18;
                i13 = iMin2;
                if (viewM16910N.hasFocusable()) {
                    i18 = i14;
                    iMin2 = i13;
                    i17 = c3808b2.f15099e;
                    view6 = view4;
                    view5 = viewM16910N;
                    iMin = Math.min(i21, i16) - Math.max(i20, i15);
                } else {
                    int i23 = c3808b2.f15099e;
                    iMin2 = Math.min(i21, i16) - Math.max(i20, i15);
                    view6 = viewM16910N;
                    i18 = i23;
                    iMin = i12;
                    view5 = view3;
                }
                i19 += i11;
                c3839v2 = c3839v;
                c3814a2 = c3814a;
                viewM16897G = view2;
            } else {
                if (view5 != null) {
                    break;
                }
                view2 = viewM16897G;
                view3 = view5;
            }
            view4 = view6;
            i12 = iMin;
            i14 = i18;
            i13 = iMin2;
            i18 = i14;
            iMin2 = i13;
            view6 = view4;
            iMin = i12;
            view5 = view3;
            i19 += i11;
            c3839v2 = c3839v;
            c3814a2 = c3814a;
            viewM16897G = view2;
        }
        View view7 = view5;
        return view7 != null ? view7 : view6;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: P1 */
    public boolean mo16514P1() {
        return this.f15108D == null && !this.f15090I;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: R1 */
    void mo16515R1(RecyclerView.C3814A c3814a, LinearLayoutManager.C3812c c3812c, RecyclerView.AbstractC3833p.c cVar) {
        int iMo16536f = this.f15091J;
        for (int i10 = 0; i10 < this.f15091J && c3812c.m16615c(c3814a) && iMo16536f > 0; i10++) {
            int i11 = c3812c.f15133d;
            cVar.mo16983a(i11, Math.max(0, c3812c.f15136g));
            iMo16536f -= this.f15096O.mo16536f(i11);
            c3812c.f15133d += c3812c.f15134e;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: S */
    public int mo16516S(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (this.f15113s == 1) {
            return this.f15091J;
        }
        if (c3814a.m16749b() < 1) {
            return 0;
        }
        return m16498X2(c3839v, c3814a, c3814a.m16749b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: T0 */
    public void mo16517T0(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, View view, C1759i c1759i) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        if (!(layoutParams instanceof C3808b)) {
            super.m16918S0(view, c1759i);
            return;
        }
        C3808b c3808b = (C3808b) layoutParams;
        int iM16498X2 = m16498X2(c3839v, c3814a, c3808b.m16984a());
        if (this.f15113s == 0) {
            c1759i.m6928s0(C1759i.g.m6962b(c3808b.m16537e(), c3808b.m16538f(), iM16498X2, 1, false, false));
        } else {
            c1759i.m6928s0(C1759i.g.m6962b(iM16498X2, 1, c3808b.m16537e(), c3808b.m16538f(), false, false));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: V0 */
    public void mo16518V0(RecyclerView recyclerView, int i10, int i11) {
        this.f15096O.m16544h();
        this.f15096O.m16543g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: W0 */
    public void mo16519W0(RecyclerView recyclerView) {
        this.f15096O.m16544h();
        this.f15096O.m16543g();
    }

    /* JADX INFO: renamed from: W2 */
    int m16520W2(int i10, int i11) {
        if (this.f15113s != 1 || !m16598q2()) {
            int[] iArr = this.f15092K;
            return iArr[i11 + i10] - iArr[i10];
        }
        int[] iArr2 = this.f15092K;
        int i12 = this.f15091J;
        return iArr2[i12 - i10] - iArr2[(i12 - i10) - i11];
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: X0 */
    public void mo16521X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        this.f15096O.m16544h();
        this.f15096O.m16543g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: Y0 */
    public void mo16522Y0(RecyclerView recyclerView, int i10, int i11) {
        this.f15096O.m16544h();
        this.f15096O.m16543g();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: a1 */
    public void mo16523a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
        this.f15096O.m16544h();
        this.f15096O.m16543g();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: b1 */
    public void mo16524b1(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (c3814a.m16752e()) {
            m16490O2();
        }
        super.mo16524b1(c3839v, c3814a);
        m16493R2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: c1 */
    public void mo16525c1(RecyclerView.C3814A c3814a) {
        super.mo16525c1(c3814a);
        this.f15090I = false;
    }

    /* JADX INFO: renamed from: d3 */
    public void m16526d3(int i10) {
        if (i10 == this.f15091J) {
            return;
        }
        this.f15090I = true;
        if (i10 >= 1) {
            this.f15091J = i10;
            this.f15096O.m16544h();
            m16974x1();
        } else {
            throw new IllegalArgumentException("Span count should be at least 1. Provided " + i10);
        }
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: j2 */
    View mo16527j2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, boolean z10, boolean z11) {
        int i10;
        int iM16912O;
        int iM16912O2 = m16912O();
        int i11 = 1;
        if (z11) {
            iM16912O = m16912O() - 1;
            i10 = -1;
            i11 = -1;
        } else {
            i10 = iM16912O2;
            iM16912O = 0;
        }
        int iM16749b = c3814a.m16749b();
        m16582X1();
        int iMo17311m = this.f15115u.mo17311m();
        int iMo17307i = this.f15115u.mo17307i();
        View view = null;
        View view2 = null;
        while (iM16912O != i10) {
            View viewM16910N = m16910N(iM16912O);
            int iM16950l0 = m16950l0(viewM16910N);
            if (iM16950l0 >= 0 && iM16950l0 < iM16749b && m16499Y2(c3839v, c3814a, iM16950l0) == 0) {
                if (((RecyclerView.C3834q) viewM16910N.getLayoutParams()).m16986c()) {
                    if (view2 == null) {
                        view2 = viewM16910N;
                    }
                } else {
                    if (this.f15115u.mo17305g(viewM16910N) < iMo17307i && this.f15115u.mo17302d(viewM16910N) >= iMo17311m) {
                        return viewM16910N;
                    }
                    if (view == null) {
                        view = viewM16910N;
                    }
                }
            }
            iM16912O += i11;
        }
        return view != null ? view : view2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: o0 */
    public int mo16528o0(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a) {
        if (this.f15113s == 0) {
            return this.f15091J;
        }
        if (c3814a.m16749b() < 1) {
            return 0;
        }
        return m16498X2(c3839v, c3814a, c3814a.m16749b() - 1) + 1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: r */
    public boolean mo16529r(RecyclerView.C3834q c3834q) {
        return c3834q instanceof C3808b;
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: s2 */
    void mo16530s2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, LinearLayoutManager.C3812c c3812c, LinearLayoutManager.C3811b c3811b) {
        int i10;
        int i11;
        int iM16943i0;
        int iM16948k0;
        int iMo17304f;
        int iMo17304f2;
        int i12;
        int iM16878P;
        int iM16878P2;
        View viewM16616d;
        int iMo17310l = this.f15115u.mo17310l();
        boolean z10 = iMo17310l != 1073741824;
        int i13 = m16912O() > 0 ? this.f15092K[this.f15091J] : 0;
        if (z10) {
            m16504e3();
        }
        boolean z11 = c3812c.f15134e == 1;
        int iM16499Y2 = this.f15091J;
        if (!z11) {
            iM16499Y2 = m16499Y2(c3839v, c3814a, c3812c.f15133d) + m16500Z2(c3839v, c3814a, c3812c.f15133d);
        }
        int i14 = 0;
        while (i14 < this.f15091J && c3812c.m16615c(c3814a) && iM16499Y2 > 0) {
            int i15 = c3812c.f15133d;
            int iM16500Z2 = m16500Z2(c3839v, c3814a, i15);
            if (iM16500Z2 > this.f15091J) {
                throw new IllegalArgumentException("Item at position " + i15 + " requires " + iM16500Z2 + " spans but GridLayoutManager has only " + this.f15091J + " spans.");
            }
            iM16499Y2 -= iM16500Z2;
            if (iM16499Y2 < 0 || (viewM16616d = c3812c.m16616d(c3839v)) == null) {
                break;
            }
            this.f15093L[i14] = viewM16616d;
            i14++;
        }
        if (i14 == 0) {
            c3811b.f15127b = true;
            return;
        }
        m16489N2(c3839v, c3814a, i14, z11);
        float f10 = 0.0f;
        int i16 = 0;
        for (int i17 = 0; i17 < i14; i17++) {
            View view = this.f15093L[i17];
            if (c3812c.f15141l == null) {
                if (z11) {
                    m16942i(view);
                } else {
                    m16945j(view, 0);
                }
            } else if (z11) {
                m16938g(view);
            } else {
                m16940h(view, 0);
            }
            m16957o(view, this.f15097P);
            m16502b3(view, iMo17310l, false);
            int iMo17303e = this.f15115u.mo17303e(view);
            if (iMo17303e > i16) {
                i16 = iMo17303e;
            }
            float fMo17304f = (this.f15115u.mo17304f(view) * 1.0f) / ((C3808b) view.getLayoutParams()).f15100f;
            if (fMo17304f > f10) {
                f10 = fMo17304f;
            }
        }
        if (z10) {
            m16501a3(f10, i13);
            i16 = 0;
            for (int i18 = 0; i18 < i14; i18++) {
                View view2 = this.f15093L[i18];
                m16502b3(view2, 1073741824, true);
                int iMo17303e2 = this.f15115u.mo17303e(view2);
                if (iMo17303e2 > i16) {
                    i16 = iMo17303e2;
                }
            }
        }
        for (int i19 = 0; i19 < i14; i19++) {
            View view3 = this.f15093L[i19];
            if (this.f15115u.mo17303e(view3) != i16) {
                C3808b c3808b = (C3808b) view3.getLayoutParams();
                Rect rect = c3808b.f15323b;
                int i20 = rect.top + rect.bottom + ((ViewGroup.MarginLayoutParams) c3808b).topMargin + ((ViewGroup.MarginLayoutParams) c3808b).bottomMargin;
                int i21 = rect.left + rect.right + ((ViewGroup.MarginLayoutParams) c3808b).leftMargin + ((ViewGroup.MarginLayoutParams) c3808b).rightMargin;
                int iM16520W2 = m16520W2(c3808b.f15099e, c3808b.f15100f);
                if (this.f15113s == 1) {
                    iM16878P2 = RecyclerView.AbstractC3833p.m16878P(iM16520W2, 1073741824, i21, ((ViewGroup.MarginLayoutParams) c3808b).width, false);
                    iM16878P = View.MeasureSpec.makeMeasureSpec(i16 - i20, 1073741824);
                } else {
                    int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(i16 - i21, 1073741824);
                    iM16878P = RecyclerView.AbstractC3833p.m16878P(iM16520W2, 1073741824, i20, ((ViewGroup.MarginLayoutParams) c3808b).height, false);
                    iM16878P2 = iMakeMeasureSpec;
                }
                m16503c3(view3, iM16878P2, iM16878P, true);
            }
        }
        c3811b.f15126a = i16;
        if (this.f15113s == 1) {
            if (c3812c.f15135f == -1) {
                iMo17304f2 = c3812c.f15131b;
                i12 = iMo17304f2 - i16;
            } else {
                i12 = c3812c.f15131b;
                iMo17304f2 = i12 + i16;
            }
            iM16948k0 = i12;
            iMo17304f = 0;
            iM16943i0 = 0;
        } else {
            if (c3812c.f15135f == -1) {
                i11 = c3812c.f15131b;
                i10 = i11 - i16;
            } else {
                i10 = c3812c.f15131b;
                i11 = i10 + i16;
            }
            iM16943i0 = i10;
            iM16948k0 = 0;
            iMo17304f = i11;
            iMo17304f2 = 0;
        }
        for (int i22 = 0; i22 < i14; i22++) {
            View view4 = this.f15093L[i22];
            C3808b c3808b2 = (C3808b) view4.getLayoutParams();
            if (this.f15113s != 1) {
                iM16948k0 = this.f15092K[c3808b2.f15099e] + m16948k0();
                iMo17304f2 = this.f15115u.mo17304f(view4) + iM16948k0;
            } else if (m16598q2()) {
                iMo17304f = m16943i0() + this.f15092K[this.f15091J - c3808b2.f15099e];
                iM16943i0 = iMo17304f - this.f15115u.mo17304f(view4);
            } else {
                iM16943i0 = this.f15092K[c3808b2.f15099e] + m16943i0();
                iMo17304f = this.f15115u.mo17304f(view4) + iM16943i0;
            }
            int i23 = iMo17304f2;
            int i24 = iM16948k0;
            int i25 = iMo17304f;
            int i26 = iM16943i0;
            m16889D0(view4, i26, i24, i25, i23);
            iMo17304f2 = i23;
            iM16943i0 = i26;
            iMo17304f = i25;
            iM16948k0 = i24;
            if (c3808b2.m16986c() || c3808b2.m16985b()) {
                c3811b.f15128c = true;
            }
            c3811b.f15129d = view4.hasFocusable() | c3811b.f15129d;
        }
        Arrays.fill(this.f15093L, (Object) null);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager
    /* JADX INFO: renamed from: u2 */
    void mo16531u2(RecyclerView.C3839v c3839v, RecyclerView.C3814A c3814a, LinearLayoutManager.C3810a c3810a, int i10) {
        super.mo16531u2(c3839v, c3814a, c3810a, i10);
        m16504e3();
        if (c3814a.m16749b() > 0 && !c3814a.m16752e()) {
            m16496U2(c3839v, c3814a, c3810a, i10);
        }
        m16497V2();
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: w */
    public int mo16532w(RecyclerView.C3814A c3814a) {
        return this.f15098Q ? m16494S2(c3814a) : super.mo16532w(c3814a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: x */
    public int mo16533x(RecyclerView.C3814A c3814a) {
        return this.f15098Q ? m16495T2(c3814a) : super.mo16533x(c3814a);
    }

    @Override // androidx.recyclerview.widget.LinearLayoutManager, androidx.recyclerview.widget.RecyclerView.AbstractC3833p
    /* JADX INFO: renamed from: z */
    public int mo16534z(RecyclerView.C3814A c3814a) {
        return this.f15098Q ? m16494S2(c3814a) : super.mo16534z(c3814a);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.GridLayoutManager$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3808b extends RecyclerView.C3834q {

        /* JADX INFO: renamed from: e */
        int f15099e;

        /* JADX INFO: renamed from: f */
        int f15100f;

        public C3808b(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15099e = -1;
            this.f15100f = 0;
        }

        /* JADX INFO: renamed from: e */
        public int m16537e() {
            return this.f15099e;
        }

        /* JADX INFO: renamed from: f */
        public int m16538f() {
            return this.f15100f;
        }

        public C3808b(int i10, int i11) {
            super(i10, i11);
            this.f15099e = -1;
            this.f15100f = 0;
        }

        public C3808b(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f15099e = -1;
            this.f15100f = 0;
        }

        public C3808b(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15099e = -1;
            this.f15100f = 0;
        }
    }

    public GridLayoutManager(Context context, int i10, int i11, boolean z10) {
        super(context, i11, z10);
        this.f15090I = false;
        this.f15091J = -1;
        this.f15094M = new SparseIntArray();
        this.f15095N = new SparseIntArray();
        this.f15096O = new C3807a();
        this.f15097P = new Rect();
        m16526d3(i10);
    }
}
