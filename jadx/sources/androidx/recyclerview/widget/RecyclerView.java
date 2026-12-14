package androidx.recyclerview.widget;

import android.R;
import android.animation.LayoutTransition;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.database.Observable;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.support.v4.media.session.AbstractC3267b;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.Display;
import android.view.FocusFinder;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityManager;
import android.view.animation.Interpolator;
import android.widget.EdgeEffect;
import android.widget.OverScroller;
import androidx.core.view.ScrollingView;
import androidx.core.widget.AbstractC3571d;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.fido.fido2.api.common.UserVerificationMethods;
import java.lang.ref.WeakReference;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p096I.AbstractC0909n;
import p144M.AbstractC1455f;
import p156N.AbstractC1583A;
import p156N.AbstractC1618W;
import p156N.AbstractC1621Z;
import p156N.C1585B;
import p156N.C1622a;
import p168O.AbstractC1752b;
import p168O.C1759i;
import p204R.AbstractC2105a;
import p504p0.AbstractC8572a;
import p504p0.AbstractC8573b;
import p504p0.AbstractC8574c;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RecyclerView extends ViewGroup implements ScrollingView {

    /* JADX INFO: renamed from: G0 */
    private static final int[] f15146G0 = {R.attr.nestedScrollingEnabled};

    /* JADX INFO: renamed from: H0 */
    static final boolean f15147H0 = false;

    /* JADX INFO: renamed from: I0 */
    static final boolean f15148I0 = true;

    /* JADX INFO: renamed from: J0 */
    static final boolean f15149J0 = true;

    /* JADX INFO: renamed from: K0 */
    static final boolean f15150K0 = true;

    /* JADX INFO: renamed from: L0 */
    private static final boolean f15151L0 = false;

    /* JADX INFO: renamed from: M0 */
    private static final boolean f15152M0 = false;

    /* JADX INFO: renamed from: N0 */
    private static final Class[] f15153N0;

    /* JADX INFO: renamed from: O0 */
    static final Interpolator f15154O0;

    /* JADX INFO: renamed from: A */
    boolean f15155A;

    /* JADX INFO: renamed from: A0 */
    final List f15156A0;

    /* JADX INFO: renamed from: B */
    private int f15157B;

    /* JADX INFO: renamed from: B0 */
    private Runnable f15158B0;

    /* JADX INFO: renamed from: C */
    boolean f15159C;

    /* JADX INFO: renamed from: C0 */
    private boolean f15160C0;

    /* JADX INFO: renamed from: D */
    boolean f15161D;

    /* JADX INFO: renamed from: D0 */
    private int f15162D0;

    /* JADX INFO: renamed from: E */
    private boolean f15163E;

    /* JADX INFO: renamed from: E0 */
    private int f15164E0;

    /* JADX INFO: renamed from: F */
    private int f15165F;

    /* JADX INFO: renamed from: F0 */
    private final C3865p.b f15166F0;

    /* JADX INFO: renamed from: G */
    boolean f15167G;

    /* JADX INFO: renamed from: H */
    private final AccessibilityManager f15168H;

    /* JADX INFO: renamed from: I */
    private List f15169I;

    /* JADX INFO: renamed from: J */
    boolean f15170J;

    /* JADX INFO: renamed from: K */
    boolean f15171K;

    /* JADX INFO: renamed from: L */
    private int f15172L;

    /* JADX INFO: renamed from: M */
    private int f15173M;

    /* JADX INFO: renamed from: N */
    private C3829l f15174N;

    /* JADX INFO: renamed from: O */
    private EdgeEffect f15175O;

    /* JADX INFO: renamed from: P */
    private EdgeEffect f15176P;

    /* JADX INFO: renamed from: Q */
    private EdgeEffect f15177Q;

    /* JADX INFO: renamed from: R */
    private EdgeEffect f15178R;

    /* JADX INFO: renamed from: S */
    AbstractC3830m f15179S;

    /* JADX INFO: renamed from: T */
    private int f15180T;

    /* JADX INFO: renamed from: U */
    private int f15181U;

    /* JADX INFO: renamed from: V */
    private VelocityTracker f15182V;

    /* JADX INFO: renamed from: W */
    private int f15183W;

    /* JADX INFO: renamed from: a */
    private final C3841x f15184a;

    /* JADX INFO: renamed from: a0 */
    private int f15185a0;

    /* JADX INFO: renamed from: b */
    final C3839v f15186b;

    /* JADX INFO: renamed from: b0 */
    private int f15187b0;

    /* JADX INFO: renamed from: c */
    C3842y f15188c;

    /* JADX INFO: renamed from: c0 */
    private int f15189c0;

    /* JADX INFO: renamed from: d */
    C3850a f15190d;

    /* JADX INFO: renamed from: d0 */
    private int f15191d0;

    /* JADX INFO: renamed from: e */
    C3851b f15192e;

    /* JADX INFO: renamed from: e0 */
    private AbstractC3835r f15193e0;

    /* JADX INFO: renamed from: f */
    final C3865p f15194f;

    /* JADX INFO: renamed from: f0 */
    private final int f15195f0;

    /* JADX INFO: renamed from: g0 */
    private final int f15196g0;

    /* JADX INFO: renamed from: h0 */
    private float f15197h0;

    /* JADX INFO: renamed from: i */
    boolean f15198i;

    /* JADX INFO: renamed from: i0 */
    private float f15199i0;

    /* JADX INFO: renamed from: j0 */
    private boolean f15200j0;

    /* JADX INFO: renamed from: k0 */
    final RunnableC3816C f15201k0;

    /* JADX INFO: renamed from: l0 */
    RunnableC3854e f15202l0;

    /* JADX INFO: renamed from: m0 */
    RunnableC3854e.b f15203m0;

    /* JADX INFO: renamed from: n */
    final Runnable f15204n;

    /* JADX INFO: renamed from: n0 */
    final C3814A f15205n0;

    /* JADX INFO: renamed from: o */
    final Rect f15206o;

    /* JADX INFO: renamed from: o0 */
    private AbstractC3837t f15207o0;

    /* JADX INFO: renamed from: p */
    private final Rect f15208p;

    /* JADX INFO: renamed from: p0 */
    private List f15209p0;

    /* JADX INFO: renamed from: q */
    final RectF f15210q;

    /* JADX INFO: renamed from: q0 */
    boolean f15211q0;

    /* JADX INFO: renamed from: r */
    AbstractC3825h f15212r;

    /* JADX INFO: renamed from: r0 */
    boolean f15213r0;

    /* JADX INFO: renamed from: s */
    AbstractC3833p f15214s;

    /* JADX INFO: renamed from: s0 */
    private AbstractC3830m.a f15215s0;

    /* JADX INFO: renamed from: t */
    final List f15216t;

    /* JADX INFO: renamed from: t0 */
    boolean f15217t0;

    /* JADX INFO: renamed from: u */
    final ArrayList f15218u;

    /* JADX INFO: renamed from: u0 */
    C3860k f15219u0;

    /* JADX INFO: renamed from: v */
    private final ArrayList f15220v;

    /* JADX INFO: renamed from: v0 */
    private final int[] f15221v0;

    /* JADX INFO: renamed from: w */
    private InterfaceC3836s f15222w;

    /* JADX INFO: renamed from: w0 */
    private C1585B f15223w0;

    /* JADX INFO: renamed from: x */
    boolean f15224x;

    /* JADX INFO: renamed from: x0 */
    private final int[] f15225x0;

    /* JADX INFO: renamed from: y */
    boolean f15226y;

    /* JADX INFO: renamed from: y0 */
    private final int[] f15227y0;

    /* JADX INFO: renamed from: z */
    boolean f15228z;

    /* JADX INFO: renamed from: z0 */
    final int[] f15229z0;

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$A */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3814A {

        /* JADX INFO: renamed from: b */
        private SparseArray f15231b;

        /* JADX INFO: renamed from: m */
        int f15242m;

        /* JADX INFO: renamed from: n */
        long f15243n;

        /* JADX INFO: renamed from: o */
        int f15244o;

        /* JADX INFO: renamed from: p */
        int f15245p;

        /* JADX INFO: renamed from: q */
        int f15246q;

        /* JADX INFO: renamed from: a */
        int f15230a = -1;

        /* JADX INFO: renamed from: c */
        int f15232c = 0;

        /* JADX INFO: renamed from: d */
        int f15233d = 0;

        /* JADX INFO: renamed from: e */
        int f15234e = 1;

        /* JADX INFO: renamed from: f */
        int f15235f = 0;

        /* JADX INFO: renamed from: g */
        boolean f15236g = false;

        /* JADX INFO: renamed from: h */
        boolean f15237h = false;

        /* JADX INFO: renamed from: i */
        boolean f15238i = false;

        /* JADX INFO: renamed from: j */
        boolean f15239j = false;

        /* JADX INFO: renamed from: k */
        boolean f15240k = false;

        /* JADX INFO: renamed from: l */
        boolean f15241l = false;

        /* JADX INFO: renamed from: a */
        void m16748a(int i10) {
            if ((this.f15234e & i10) != 0) {
                return;
            }
            throw new IllegalStateException("Layout state should be one of " + Integer.toBinaryString(i10) + " but it is " + Integer.toBinaryString(this.f15234e));
        }

        /* JADX INFO: renamed from: b */
        public int m16749b() {
            return this.f15237h ? this.f15232c - this.f15233d : this.f15235f;
        }

        /* JADX INFO: renamed from: c */
        public int m16750c() {
            return this.f15230a;
        }

        /* JADX INFO: renamed from: d */
        public boolean m16751d() {
            return this.f15230a != -1;
        }

        /* JADX INFO: renamed from: e */
        public boolean m16752e() {
            return this.f15237h;
        }

        /* JADX INFO: renamed from: f */
        void m16753f(AbstractC3825h abstractC3825h) {
            this.f15234e = 1;
            this.f15235f = abstractC3825h.mo16826d();
            this.f15237h = false;
            this.f15238i = false;
            this.f15239j = false;
        }

        /* JADX INFO: renamed from: g */
        public boolean m16754g() {
            return this.f15241l;
        }

        public String toString() {
            return "State{mTargetPosition=" + this.f15230a + ", mData=" + this.f15231b + ", mItemCount=" + this.f15235f + ", mIsMeasuring=" + this.f15239j + ", mPreviousLayoutItemCount=" + this.f15232c + ", mDeletedInvisibleItemCountSincePreviousLayout=" + this.f15233d + ", mStructureChanged=" + this.f15236g + ", mInPreLayout=" + this.f15237h + ", mRunSimpleAnimations=" + this.f15240k + ", mRunPredictiveAnimations=" + this.f15241l + '}';
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$B */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3815B {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$C */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3816C implements Runnable {

        /* JADX INFO: renamed from: a */
        private int f15247a;

        /* JADX INFO: renamed from: b */
        private int f15248b;

        /* JADX INFO: renamed from: c */
        OverScroller f15249c;

        /* JADX INFO: renamed from: d */
        Interpolator f15250d;

        /* JADX INFO: renamed from: e */
        private boolean f15251e;

        /* JADX INFO: renamed from: f */
        private boolean f15252f;

        RunnableC3816C() {
            Interpolator interpolator = RecyclerView.f15154O0;
            this.f15250d = interpolator;
            this.f15251e = false;
            this.f15252f = false;
            this.f15249c = new OverScroller(RecyclerView.this.getContext(), interpolator);
        }

        /* JADX INFO: renamed from: a */
        private int m16755a(int i10, int i11) {
            int iAbs = Math.abs(i10);
            int iAbs2 = Math.abs(i11);
            boolean z10 = iAbs > iAbs2;
            RecyclerView recyclerView = RecyclerView.this;
            int width = z10 ? recyclerView.getWidth() : recyclerView.getHeight();
            if (!z10) {
                iAbs = iAbs2;
            }
            return Math.min((int) (((iAbs / width) + 1.0f) * 300.0f), 2000);
        }

        /* JADX INFO: renamed from: c */
        private void m16756c() {
            RecyclerView.this.removeCallbacks(this);
            AbstractC1618W.m6088a0(RecyclerView.this, this);
        }

        /* JADX INFO: renamed from: b */
        public void m16757b(int i10, int i11) {
            RecyclerView.this.setScrollState(2);
            this.f15248b = 0;
            this.f15247a = 0;
            Interpolator interpolator = this.f15250d;
            Interpolator interpolator2 = RecyclerView.f15154O0;
            if (interpolator != interpolator2) {
                this.f15250d = interpolator2;
                this.f15249c = new OverScroller(RecyclerView.this.getContext(), interpolator2);
            }
            this.f15249c.fling(0, 0, i10, i11, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER, Integer.MIN_VALUE, Api.BaseClientBuilder.API_PRIORITY_OTHER);
            m16758d();
        }

        /* JADX INFO: renamed from: d */
        void m16758d() {
            if (this.f15251e) {
                this.f15252f = true;
            } else {
                m16756c();
            }
        }

        /* JADX INFO: renamed from: e */
        public void m16759e(int i10, int i11, int i12, Interpolator interpolator) {
            if (i12 == Integer.MIN_VALUE) {
                i12 = m16755a(i10, i11);
            }
            int i13 = i12;
            if (interpolator == null) {
                interpolator = RecyclerView.f15154O0;
            }
            if (this.f15250d != interpolator) {
                this.f15250d = interpolator;
                this.f15249c = new OverScroller(RecyclerView.this.getContext(), interpolator);
            }
            this.f15248b = 0;
            this.f15247a = 0;
            RecyclerView.this.setScrollState(2);
            this.f15249c.startScroll(0, 0, i10, i11, i13);
            m16758d();
        }

        /* JADX INFO: renamed from: f */
        public void m16760f() {
            RecyclerView.this.removeCallbacks(this);
            this.f15249c.abortAnimation();
        }

        @Override // java.lang.Runnable
        public void run() {
            int i10;
            int i11;
            int i12;
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15214s == null) {
                m16760f();
                return;
            }
            this.f15252f = false;
            this.f15251e = true;
            recyclerView.m16738u();
            OverScroller overScroller = this.f15249c;
            if (overScroller.computeScrollOffset()) {
                int currX = overScroller.getCurrX();
                int currY = overScroller.getCurrY();
                int i13 = currX - this.f15247a;
                int i14 = currY - this.f15248b;
                this.f15247a = currX;
                this.f15248b = currY;
                RecyclerView recyclerView2 = RecyclerView.this;
                int[] iArr = recyclerView2.f15229z0;
                iArr[0] = 0;
                iArr[1] = 0;
                if (recyclerView2.m16669F(i13, i14, iArr, null, 1)) {
                    int[] iArr2 = RecyclerView.this.f15229z0;
                    i13 -= iArr2[0];
                    i14 -= iArr2[1];
                }
                if (RecyclerView.this.getOverScrollMode() != 2) {
                    RecyclerView.this.m16735t(i13, i14);
                }
                RecyclerView recyclerView3 = RecyclerView.this;
                if (recyclerView3.f15212r != null) {
                    int[] iArr3 = recyclerView3.f15229z0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    recyclerView3.m16708g1(i13, i14, iArr3);
                    RecyclerView recyclerView4 = RecyclerView.this;
                    int[] iArr4 = recyclerView4.f15229z0;
                    int i15 = iArr4[0];
                    int i16 = iArr4[1];
                    i13 -= i15;
                    i14 -= i16;
                    AbstractC3843z abstractC3843z = recyclerView4.f15214s.f15304g;
                    if (abstractC3843z != null && !abstractC3843z.m17055g() && abstractC3843z.m17056h()) {
                        int iM16749b = RecyclerView.this.f15205n0.m16749b();
                        if (iM16749b == 0) {
                            abstractC3843z.m17066r();
                        } else if (abstractC3843z.m17054f() >= iM16749b) {
                            abstractC3843z.m17064p(iM16749b - 1);
                            abstractC3843z.m17058j(i15, i16);
                        } else {
                            abstractC3843z.m17058j(i15, i16);
                        }
                    }
                    i11 = i16;
                    i10 = i15;
                } else {
                    i10 = 0;
                    i11 = 0;
                }
                int i17 = i13;
                int i18 = i14;
                if (!RecyclerView.this.f15218u.isEmpty()) {
                    RecyclerView.this.invalidate();
                }
                RecyclerView recyclerView5 = RecyclerView.this;
                int[] iArr5 = recyclerView5.f15229z0;
                iArr5[0] = 0;
                iArr5[1] = 0;
                recyclerView5.m16671G(i10, i11, i17, i18, null, 1, iArr5);
                RecyclerView recyclerView6 = RecyclerView.this;
                int[] iArr6 = recyclerView6.f15229z0;
                int i19 = i17 - iArr6[0];
                int i20 = i18 - iArr6[1];
                if (i10 != 0 || i11 != 0) {
                    recyclerView6.m16675I(i10, i11);
                }
                if (!RecyclerView.this.awakenScrollBars()) {
                    RecyclerView.this.invalidate();
                }
                boolean z10 = overScroller.isFinished() || (((overScroller.getCurrX() == overScroller.getFinalX()) || i19 != 0) && ((overScroller.getCurrY() == overScroller.getFinalY()) || i20 != 0));
                AbstractC3843z abstractC3843z2 = RecyclerView.this.f15214s.f15304g;
                if ((abstractC3843z2 == null || !abstractC3843z2.m17055g()) && z10) {
                    if (RecyclerView.this.getOverScrollMode() != 2) {
                        int currVelocity = (int) overScroller.getCurrVelocity();
                        if (i19 < 0) {
                            i12 = -currVelocity;
                        } else {
                            i12 = i19 > 0 ? currVelocity : 0;
                        }
                        if (i20 < 0) {
                            currVelocity = -currVelocity;
                        } else if (i20 <= 0) {
                            currVelocity = 0;
                        }
                        RecyclerView.this.m16700a(i12, currVelocity);
                    }
                    if (RecyclerView.f15150K0) {
                        RecyclerView.this.f15203m0.m17275b();
                    }
                } else {
                    m16758d();
                    RecyclerView recyclerView7 = RecyclerView.this;
                    RunnableC3854e runnableC3854e = recyclerView7.f15202l0;
                    if (runnableC3854e != null) {
                        runnableC3854e.m17271f(recyclerView7, i10, i11);
                    }
                }
            }
            AbstractC3843z abstractC3843z3 = RecyclerView.this.f15214s.f15304g;
            if (abstractC3843z3 != null && abstractC3843z3.m17055g()) {
                abstractC3843z3.m17058j(0, 0);
            }
            this.f15251e = false;
            if (this.f15252f) {
                m16756c();
            } else {
                RecyclerView.this.setScrollState(0);
                RecyclerView.this.m16737t1(1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$D */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3817D {

        /* JADX INFO: renamed from: t */
        private static final List f15254t = Collections.EMPTY_LIST;

        /* JADX INFO: renamed from: a */
        public final View f15255a;

        /* JADX INFO: renamed from: b */
        WeakReference f15256b;

        /* JADX INFO: renamed from: j */
        int f15264j;

        /* JADX INFO: renamed from: r */
        RecyclerView f15272r;

        /* JADX INFO: renamed from: s */
        AbstractC3825h f15273s;

        /* JADX INFO: renamed from: c */
        int f15257c = -1;

        /* JADX INFO: renamed from: d */
        int f15258d = -1;

        /* JADX INFO: renamed from: e */
        long f15259e = -1;

        /* JADX INFO: renamed from: f */
        int f15260f = -1;

        /* JADX INFO: renamed from: g */
        int f15261g = -1;

        /* JADX INFO: renamed from: h */
        AbstractC3817D f15262h = null;

        /* JADX INFO: renamed from: i */
        AbstractC3817D f15263i = null;

        /* JADX INFO: renamed from: k */
        List f15265k = null;

        /* JADX INFO: renamed from: l */
        List f15266l = null;

        /* JADX INFO: renamed from: m */
        private int f15267m = 0;

        /* JADX INFO: renamed from: n */
        C3839v f15268n = null;

        /* JADX INFO: renamed from: o */
        boolean f15269o = false;

        /* JADX INFO: renamed from: p */
        private int f15270p = 0;

        /* JADX INFO: renamed from: q */
        int f15271q = -1;

        public AbstractC3817D(View view) {
            if (view == null) {
                throw new IllegalArgumentException("itemView may not be null");
            }
            this.f15255a = view;
        }

        /* JADX INFO: renamed from: g */
        private void m16761g() {
            if (this.f15265k == null) {
                ArrayList arrayList = new ArrayList();
                this.f15265k = arrayList;
                this.f15266l = Collections.unmodifiableList(arrayList);
            }
        }

        /* JADX INFO: renamed from: A */
        void m16762A(int i10, boolean z10) {
            if (this.f15258d == -1) {
                this.f15258d = this.f15257c;
            }
            if (this.f15261g == -1) {
                this.f15261g = this.f15257c;
            }
            if (z10) {
                this.f15261g += i10;
            }
            this.f15257c += i10;
            if (this.f15255a.getLayoutParams() != null) {
                ((C3834q) this.f15255a.getLayoutParams()).f15324c = true;
            }
        }

        /* JADX INFO: renamed from: B */
        void m16763B(RecyclerView recyclerView) {
            int i10 = this.f15271q;
            if (i10 != -1) {
                this.f15270p = i10;
            } else {
                this.f15270p = AbstractC1618W.m6127u(this.f15255a);
            }
            recyclerView.m16714j1(this, 4);
        }

        /* JADX INFO: renamed from: C */
        void m16764C(RecyclerView recyclerView) {
            recyclerView.m16714j1(this, this.f15270p);
            this.f15270p = 0;
        }

        /* JADX INFO: renamed from: D */
        void m16765D() {
            this.f15264j = 0;
            this.f15257c = -1;
            this.f15258d = -1;
            this.f15259e = -1L;
            this.f15261g = -1;
            this.f15267m = 0;
            this.f15262h = null;
            this.f15263i = null;
            m16777d();
            this.f15270p = 0;
            this.f15271q = -1;
            RecyclerView.m16657r(this);
        }

        /* JADX INFO: renamed from: E */
        void m16766E() {
            if (this.f15258d == -1) {
                this.f15258d = this.f15257c;
            }
        }

        /* JADX INFO: renamed from: F */
        void m16767F(int i10, int i11) {
            this.f15264j = (i10 & i11) | (this.f15264j & (~i11));
        }

        /* JADX INFO: renamed from: G */
        public final void m16768G(boolean z10) {
            int i10 = this.f15267m;
            int i11 = z10 ? i10 - 1 : i10 + 1;
            this.f15267m = i11;
            if (i11 < 0) {
                this.f15267m = 0;
                Log.e("View", "isRecyclable decremented below 0: unmatched pair of setIsRecyable() calls for " + this);
                return;
            }
            if (!z10 && i11 == 1) {
                this.f15264j |= 16;
            } else if (z10 && i11 == 0) {
                this.f15264j &= -17;
            }
        }

        /* JADX INFO: renamed from: H */
        void m16769H(C3839v c3839v, boolean z10) {
            this.f15268n = c3839v;
            this.f15269o = z10;
        }

        /* JADX INFO: renamed from: I */
        boolean m16770I() {
            return (this.f15264j & 16) != 0;
        }

        /* JADX INFO: renamed from: J */
        boolean m16771J() {
            return (this.f15264j & 128) != 0;
        }

        /* JADX INFO: renamed from: K */
        void m16772K() {
            this.f15268n.m17018J(this);
        }

        /* JADX INFO: renamed from: L */
        boolean m16773L() {
            return (this.f15264j & 32) != 0;
        }

        /* JADX INFO: renamed from: a */
        void m16774a(Object obj) {
            if (obj == null) {
                m16775b(UserVerificationMethods.USER_VERIFY_ALL);
            } else if ((1024 & this.f15264j) == 0) {
                m16761g();
                this.f15265k.add(obj);
            }
        }

        /* JADX INFO: renamed from: b */
        void m16775b(int i10) {
            this.f15264j = i10 | this.f15264j;
        }

        /* JADX INFO: renamed from: c */
        void m16776c() {
            this.f15258d = -1;
            this.f15261g = -1;
        }

        /* JADX INFO: renamed from: d */
        void m16777d() {
            List list = this.f15265k;
            if (list != null) {
                list.clear();
            }
            this.f15264j &= -1025;
        }

        /* JADX INFO: renamed from: e */
        void m16778e() {
            this.f15264j &= -33;
        }

        /* JADX INFO: renamed from: f */
        void m16779f() {
            this.f15264j &= -257;
        }

        /* JADX INFO: renamed from: h */
        boolean m16780h() {
            return (this.f15264j & 16) == 0 && AbstractC1618W.m6072L(this.f15255a);
        }

        /* JADX INFO: renamed from: i */
        void m16781i(int i10, int i11, boolean z10) {
            m16775b(8);
            m16762A(i11, z10);
            this.f15257c = i10;
        }

        /* JADX INFO: renamed from: j */
        public final int m16782j() {
            RecyclerView recyclerView = this.f15272r;
            if (recyclerView == null) {
                return -1;
            }
            return recyclerView.m16702b0(this);
        }

        /* JADX INFO: renamed from: k */
        public final long m16783k() {
            return this.f15259e;
        }

        /* JADX INFO: renamed from: l */
        public final int m16784l() {
            return this.f15260f;
        }

        /* JADX INFO: renamed from: m */
        public final int m16785m() {
            int i10 = this.f15261g;
            return i10 == -1 ? this.f15257c : i10;
        }

        /* JADX INFO: renamed from: n */
        public final int m16786n() {
            return this.f15258d;
        }

        /* JADX INFO: renamed from: o */
        List m16787o() {
            if ((this.f15264j & UserVerificationMethods.USER_VERIFY_ALL) != 0) {
                return f15254t;
            }
            List list = this.f15265k;
            return (list == null || list.size() == 0) ? f15254t : this.f15266l;
        }

        /* JADX INFO: renamed from: p */
        boolean m16788p(int i10) {
            return (this.f15264j & i10) != 0;
        }

        /* JADX INFO: renamed from: q */
        boolean m16789q() {
            return (this.f15264j & UserVerificationMethods.USER_VERIFY_NONE) != 0 || m16792t();
        }

        /* JADX INFO: renamed from: r */
        boolean m16790r() {
            return (this.f15255a.getParent() == null || this.f15255a.getParent() == this.f15272r) ? false : true;
        }

        /* JADX INFO: renamed from: s */
        boolean m16791s() {
            return (this.f15264j & 1) != 0;
        }

        /* JADX INFO: renamed from: t */
        boolean m16792t() {
            return (this.f15264j & 4) != 0;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder((getClass().isAnonymousClass() ? "ViewHolder" : getClass().getSimpleName()) + "{" + Integer.toHexString(hashCode()) + " position=" + this.f15257c + " id=" + this.f15259e + ", oldPos=" + this.f15258d + ", pLpos:" + this.f15261g);
            if (m16795w()) {
                sb2.append(" scrap ");
                sb2.append(this.f15269o ? "[changeScrap]" : "[attachedScrap]");
            }
            if (m16792t()) {
                sb2.append(" invalid");
            }
            if (!m16791s()) {
                sb2.append(" unbound");
            }
            if (m16798z()) {
                sb2.append(" update");
            }
            if (m16794v()) {
                sb2.append(" removed");
            }
            if (m16771J()) {
                sb2.append(" ignored");
            }
            if (m16796x()) {
                sb2.append(" tmpDetached");
            }
            if (!m16793u()) {
                sb2.append(" not recyclable(" + this.f15267m + ")");
            }
            if (m16789q()) {
                sb2.append(" undefined adapter position");
            }
            if (this.f15255a.getParent() == null) {
                sb2.append(" no parent");
            }
            sb2.append("}");
            return sb2.toString();
        }

        /* JADX INFO: renamed from: u */
        public final boolean m16793u() {
            return (this.f15264j & 16) == 0 && !AbstractC1618W.m6072L(this.f15255a);
        }

        /* JADX INFO: renamed from: v */
        boolean m16794v() {
            return (this.f15264j & 8) != 0;
        }

        /* JADX INFO: renamed from: w */
        boolean m16795w() {
            return this.f15268n != null;
        }

        /* JADX INFO: renamed from: x */
        boolean m16796x() {
            return (this.f15264j & UserVerificationMethods.USER_VERIFY_HANDPRINT) != 0;
        }

        /* JADX INFO: renamed from: y */
        boolean m16797y() {
            return (this.f15264j & 2) != 0;
        }

        /* JADX INFO: renamed from: z */
        boolean m16798z() {
            return (this.f15264j & 2) != 0;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3818a implements Runnable {
        RunnableC3818a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            RecyclerView recyclerView = RecyclerView.this;
            if (!recyclerView.f15155A || recyclerView.isLayoutRequested()) {
                return;
            }
            RecyclerView recyclerView2 = RecyclerView.this;
            if (!recyclerView2.f15224x) {
                recyclerView2.requestLayout();
            } else if (recyclerView2.f15161D) {
                recyclerView2.f15159C = true;
            } else {
                recyclerView2.m16738u();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3819b implements Runnable {
        RunnableC3819b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3830m abstractC3830m = RecyclerView.this.f15179S;
            if (abstractC3830m != null) {
                abstractC3830m.mo16865u();
            }
            RecyclerView.this.f15217t0 = false;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class InterpolatorC3820c implements Interpolator {
        InterpolatorC3820c() {
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f10) {
            float f11 = f10 - 1.0f;
            return (f11 * f11 * f11 * f11 * f11) + 1.0f;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3821d implements C3865p.b {
        C3821d() {
        }

        @Override // androidx.recyclerview.widget.C3865p.b
        /* JADX INFO: renamed from: a */
        public void mo16799a(AbstractC3817D abstractC3817D) {
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f15214s.m16962q1(abstractC3817D.f15255a, recyclerView.f15186b);
        }

        @Override // androidx.recyclerview.widget.C3865p.b
        /* JADX INFO: renamed from: b */
        public void mo16800b(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar, AbstractC3830m.b bVar2) {
            RecyclerView.this.m16717l(abstractC3817D, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.C3865p.b
        /* JADX INFO: renamed from: c */
        public void mo16801c(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar, AbstractC3830m.b bVar2) {
            RecyclerView.this.f15186b.m17018J(abstractC3817D);
            RecyclerView.this.m16721n(abstractC3817D, bVar, bVar2);
        }

        @Override // androidx.recyclerview.widget.C3865p.b
        /* JADX INFO: renamed from: d */
        public void mo16802d(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar, AbstractC3830m.b bVar2) {
            abstractC3817D.m16768G(false);
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15170J) {
                if (recyclerView.f15179S.mo16847b(abstractC3817D, abstractC3817D, bVar, bVar2)) {
                    RecyclerView.this.m16682M0();
                }
            } else if (recyclerView.f15179S.mo16849d(abstractC3817D, bVar, bVar2)) {
                RecyclerView.this.m16682M0();
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$e */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3822e implements C3851b.b {
        C3822e() {
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: a */
        public View mo16803a(int i10) {
            return RecyclerView.this.getChildAt(i10);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: b */
        public void mo16804b(View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0 != null) {
                abstractC3817DM16645f0.m16763B(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: c */
        public int mo16805c() {
            return RecyclerView.this.getChildCount();
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: d */
        public void mo16806d() {
            int iMo16805c = mo16805c();
            for (int i10 = 0; i10 < iMo16805c; i10++) {
                View viewMo16803a = mo16803a(i10);
                RecyclerView.this.m16746z(viewMo16803a);
                viewMo16803a.clearAnimation();
            }
            RecyclerView.this.removeAllViews();
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: e */
        public int mo16807e(View view) {
            return RecyclerView.this.indexOfChild(view);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: f */
        public AbstractC3817D mo16808f(View view) {
            return RecyclerView.m16645f0(view);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: g */
        public void mo16809g(int i10) {
            AbstractC3817D abstractC3817DM16645f0;
            View viewMo16803a = mo16803a(i10);
            if (viewMo16803a != null && (abstractC3817DM16645f0 = RecyclerView.m16645f0(viewMo16803a)) != null) {
                if (abstractC3817DM16645f0.m16796x() && !abstractC3817DM16645f0.m16771J()) {
                    throw new IllegalArgumentException("called detach on an already detached child " + abstractC3817DM16645f0 + RecyclerView.this.m16685P());
                }
                abstractC3817DM16645f0.m16775b(UserVerificationMethods.USER_VERIFY_HANDPRINT);
            }
            RecyclerView.this.detachViewFromParent(i10);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: h */
        public void mo16810h(View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0 != null) {
                abstractC3817DM16645f0.m16764C(RecyclerView.this);
            }
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: i */
        public void mo16811i(View view, int i10) {
            RecyclerView.this.addView(view, i10);
            RecyclerView.this.m16745y(view);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: j */
        public void mo16812j(int i10) {
            View childAt = RecyclerView.this.getChildAt(i10);
            if (childAt != null) {
                RecyclerView.this.m16746z(childAt);
                childAt.clearAnimation();
            }
            RecyclerView.this.removeViewAt(i10);
        }

        @Override // androidx.recyclerview.widget.C3851b.b
        /* JADX INFO: renamed from: k */
        public void mo16813k(View view, int i10, ViewGroup.LayoutParams layoutParams) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0 != null) {
                if (!abstractC3817DM16645f0.m16796x() && !abstractC3817DM16645f0.m16771J()) {
                    throw new IllegalArgumentException("Called attach on a child which is not detached: " + abstractC3817DM16645f0 + RecyclerView.this.m16685P());
                }
                abstractC3817DM16645f0.m16779f();
            }
            RecyclerView.this.attachViewToParent(view, i10, layoutParams);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$f */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3823f implements C3850a.a {
        C3823f() {
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: a */
        public void mo16814a(int i10, int i11) {
            RecyclerView.this.m16666C0(i10, i11);
            RecyclerView.this.f15211q0 = true;
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: b */
        public void mo16815b(C3850a.b bVar) {
            m16822i(bVar);
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: c */
        public void mo16816c(int i10, int i11, Object obj) {
            RecyclerView.this.m16743w1(i10, i11, obj);
            RecyclerView.this.f15213r0 = true;
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: d */
        public void mo16817d(C3850a.b bVar) {
            m16822i(bVar);
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: e */
        public AbstractC3817D mo16818e(int i10) {
            AbstractC3817D abstractC3817DM16698Z = RecyclerView.this.m16698Z(i10, true);
            if (abstractC3817DM16698Z == null || RecyclerView.this.f15192e.m17216n(abstractC3817DM16698Z.f15255a)) {
                return null;
            }
            return abstractC3817DM16698Z;
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: f */
        public void mo16819f(int i10, int i11) {
            RecyclerView.this.m16667D0(i10, i11, false);
            RecyclerView.this.f15211q0 = true;
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: g */
        public void mo16820g(int i10, int i11) {
            RecyclerView.this.m16665B0(i10, i11);
            RecyclerView.this.f15211q0 = true;
        }

        @Override // androidx.recyclerview.widget.C3850a.a
        /* JADX INFO: renamed from: h */
        public void mo16821h(int i10, int i11) {
            RecyclerView.this.m16667D0(i10, i11, true);
            RecyclerView recyclerView = RecyclerView.this;
            recyclerView.f15211q0 = true;
            recyclerView.f15205n0.f15233d += i11;
        }

        /* JADX INFO: renamed from: i */
        void m16822i(C3850a.b bVar) {
            int i10 = bVar.f15421a;
            if (i10 == 1) {
                RecyclerView recyclerView = RecyclerView.this;
                recyclerView.f15214s.mo16518V0(recyclerView, bVar.f15422b, bVar.f15424d);
                return;
            }
            if (i10 == 2) {
                RecyclerView recyclerView2 = RecyclerView.this;
                recyclerView2.f15214s.mo16522Y0(recyclerView2, bVar.f15422b, bVar.f15424d);
            } else if (i10 == 4) {
                RecyclerView recyclerView3 = RecyclerView.this;
                recyclerView3.f15214s.mo16523a1(recyclerView3, bVar.f15422b, bVar.f15424d, bVar.f15423c);
            } else {
                if (i10 != 8) {
                    return;
                }
                RecyclerView recyclerView4 = RecyclerView.this;
                recyclerView4.f15214s.mo16521X0(recyclerView4, bVar.f15422b, bVar.f15424d, 1);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$g */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class C3824g {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f15279a;

        static {
            int[] iArr = new int[AbstractC3825h.a.values().length];
            f15279a = iArr;
            try {
                iArr[AbstractC3825h.a.PREVENT.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15279a[AbstractC3825h.a.PREVENT_WHEN_EMPTY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$i */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static class C3826i extends Observable {
        C3826i() {
        }

        /* JADX INFO: renamed from: a */
        public boolean m16843a() {
            return !((Observable) this).mObservers.isEmpty();
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$j */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3827j {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$k */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3828k {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$l */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3829l {
        /* JADX INFO: renamed from: a */
        protected EdgeEffect m16844a(RecyclerView recyclerView, int i10) {
            return new EdgeEffect(recyclerView.getContext());
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$n */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3831n implements AbstractC3830m.a {
        C3831n() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC3830m.a
        /* JADX INFO: renamed from: a */
        public void mo16867a(AbstractC3817D abstractC3817D) {
            abstractC3817D.m16768G(true);
            if (abstractC3817D.f15262h != null && abstractC3817D.f15263i == null) {
                abstractC3817D.f15262h = null;
            }
            abstractC3817D.f15263i = null;
            if (abstractC3817D.m16770I() || RecyclerView.this.m16692V0(abstractC3817D.f15255a) || !abstractC3817D.m16796x()) {
                return;
            }
            RecyclerView.this.removeDetachedView(abstractC3817D.f15255a, false);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$r */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3835r {
        /* JADX INFO: renamed from: a */
        public abstract boolean mo16988a(int i10, int i11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$s */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3836s {
        /* JADX INFO: renamed from: a */
        void mo16989a(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: b */
        boolean mo16990b(RecyclerView recyclerView, MotionEvent motionEvent);

        /* JADX INFO: renamed from: c */
        void mo16991c(boolean z10);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3838u {

        /* JADX INFO: renamed from: a */
        SparseArray f15326a = new SparseArray();

        /* JADX INFO: renamed from: b */
        private int f15327b = 0;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$u$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        static class a {

            /* JADX INFO: renamed from: a */
            final ArrayList f15328a = new ArrayList();

            /* JADX INFO: renamed from: b */
            int f15329b = 5;

            /* JADX INFO: renamed from: c */
            long f15330c = 0;

            /* JADX INFO: renamed from: d */
            long f15331d = 0;

            a() {
            }
        }

        /* JADX INFO: renamed from: g */
        private a m16994g(int i10) {
            a aVar = (a) this.f15326a.get(i10);
            if (aVar != null) {
                return aVar;
            }
            a aVar2 = new a();
            this.f15326a.put(i10, aVar2);
            return aVar2;
        }

        /* JADX INFO: renamed from: a */
        void m16995a() {
            this.f15327b++;
        }

        /* JADX INFO: renamed from: b */
        public void m16996b() {
            for (int i10 = 0; i10 < this.f15326a.size(); i10++) {
                ((a) this.f15326a.valueAt(i10)).f15328a.clear();
            }
        }

        /* JADX INFO: renamed from: c */
        void m16997c() {
            this.f15327b--;
        }

        /* JADX INFO: renamed from: d */
        void m16998d(int i10, long j10) {
            a aVarM16994g = m16994g(i10);
            aVarM16994g.f15331d = m17003j(aVarM16994g.f15331d, j10);
        }

        /* JADX INFO: renamed from: e */
        void m16999e(int i10, long j10) {
            a aVarM16994g = m16994g(i10);
            aVarM16994g.f15330c = m17003j(aVarM16994g.f15330c, j10);
        }

        /* JADX INFO: renamed from: f */
        public AbstractC3817D m17000f(int i10) {
            a aVar = (a) this.f15326a.get(i10);
            if (aVar == null || aVar.f15328a.isEmpty()) {
                return null;
            }
            ArrayList arrayList = aVar.f15328a;
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                if (!((AbstractC3817D) arrayList.get(size)).m16790r()) {
                    return (AbstractC3817D) arrayList.remove(size);
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: h */
        void m17001h(AbstractC3825h abstractC3825h, AbstractC3825h abstractC3825h2, boolean z10) {
            if (abstractC3825h != null) {
                m16997c();
            }
            if (!z10 && this.f15327b == 0) {
                m16996b();
            }
            if (abstractC3825h2 != null) {
                m16995a();
            }
        }

        /* JADX INFO: renamed from: i */
        public void m17002i(AbstractC3817D abstractC3817D) {
            int iM16784l = abstractC3817D.m16784l();
            ArrayList arrayList = m16994g(iM16784l).f15328a;
            if (((a) this.f15326a.get(iM16784l)).f15329b <= arrayList.size()) {
                return;
            }
            abstractC3817D.m16765D();
            arrayList.add(abstractC3817D);
        }

        /* JADX INFO: renamed from: j */
        long m17003j(long j10, long j11) {
            return j10 == 0 ? j11 : ((j10 / 4) * 3) + (j11 / 4);
        }

        /* JADX INFO: renamed from: k */
        boolean m17004k(int i10, long j10, long j11) {
            long j12 = m16994g(i10).f15331d;
            return j12 == 0 || j10 + j12 < j11;
        }

        /* JADX INFO: renamed from: l */
        boolean m17005l(int i10, long j10, long j11) {
            long j12 = m16994g(i10).f15330c;
            return j12 == 0 || j10 + j12 < j11;
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$w */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface InterfaceC3840w {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$x */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private class C3841x extends AbstractC3827j {
        C3841x() {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3843z {

        /* JADX INFO: renamed from: b */
        private RecyclerView f15343b;

        /* JADX INFO: renamed from: c */
        private AbstractC3833p f15344c;

        /* JADX INFO: renamed from: d */
        private boolean f15345d;

        /* JADX INFO: renamed from: e */
        private boolean f15346e;

        /* JADX INFO: renamed from: f */
        private View f15347f;

        /* JADX INFO: renamed from: h */
        private boolean f15349h;

        /* JADX INFO: renamed from: a */
        private int f15342a = -1;

        /* JADX INFO: renamed from: g */
        private final a f15348g = new a(0, 0);

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class a {

            /* JADX INFO: renamed from: a */
            private int f15350a;

            /* JADX INFO: renamed from: b */
            private int f15351b;

            /* JADX INFO: renamed from: c */
            private int f15352c;

            /* JADX INFO: renamed from: d */
            private int f15353d;

            /* JADX INFO: renamed from: e */
            private Interpolator f15354e;

            /* JADX INFO: renamed from: f */
            private boolean f15355f;

            /* JADX INFO: renamed from: g */
            private int f15356g;

            public a(int i10, int i11) {
                this(i10, i11, Integer.MIN_VALUE, null);
            }

            /* JADX INFO: renamed from: e */
            private void m17067e() {
                if (this.f15354e != null && this.f15352c < 1) {
                    throw new IllegalStateException("If you provide an interpolator, you must set a positive duration");
                }
                if (this.f15352c < 1) {
                    throw new IllegalStateException("Scroll duration must be a positive number");
                }
            }

            /* JADX INFO: renamed from: a */
            boolean m17068a() {
                return this.f15353d >= 0;
            }

            /* JADX INFO: renamed from: b */
            public void m17069b(int i10) {
                this.f15353d = i10;
            }

            /* JADX INFO: renamed from: c */
            void m17070c(RecyclerView recyclerView) {
                int i10 = this.f15353d;
                if (i10 >= 0) {
                    this.f15353d = -1;
                    recyclerView.m16740v0(i10);
                    this.f15355f = false;
                } else {
                    if (!this.f15355f) {
                        this.f15356g = 0;
                        return;
                    }
                    m17067e();
                    recyclerView.f15201k0.m16759e(this.f15350a, this.f15351b, this.f15352c, this.f15354e);
                    int i11 = this.f15356g + 1;
                    this.f15356g = i11;
                    if (i11 > 10) {
                        Log.e("RecyclerView", "Smooth Scroll action is being updated too frequently. Make sure you are not changing it unless necessary");
                    }
                    this.f15355f = false;
                }
            }

            /* JADX INFO: renamed from: d */
            public void m17071d(int i10, int i11, int i12, Interpolator interpolator) {
                this.f15350a = i10;
                this.f15351b = i11;
                this.f15352c = i12;
                this.f15354e = interpolator;
                this.f15355f = true;
            }

            public a(int i10, int i11, int i12, Interpolator interpolator) {
                this.f15353d = -1;
                this.f15355f = false;
                this.f15356g = 0;
                this.f15350a = i10;
                this.f15351b = i11;
                this.f15352c = i12;
                this.f15354e = interpolator;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$z$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public interface b {
            /* JADX INFO: renamed from: c */
            PointF mo16586c(int i10);
        }

        /* JADX INFO: renamed from: a */
        public PointF mo17049a(int i10) {
            Object objM17053e = m17053e();
            if (objM17053e instanceof b) {
                return ((b) objM17053e).mo16586c(i10);
            }
            Log.w("RecyclerView", "You should override computeScrollVectorForPosition when the LayoutManager does not implement " + b.class.getCanonicalName());
            return null;
        }

        /* JADX INFO: renamed from: b */
        public View m17050b(int i10) {
            return this.f15343b.f15214s.mo16574H(i10);
        }

        /* JADX INFO: renamed from: c */
        public int m17051c() {
            return this.f15343b.f15214s.m16912O();
        }

        /* JADX INFO: renamed from: d */
        public int m17052d(View view) {
            return this.f15343b.m16704d0(view);
        }

        /* JADX INFO: renamed from: e */
        public AbstractC3833p m17053e() {
            return this.f15344c;
        }

        /* JADX INFO: renamed from: f */
        public int m17054f() {
            return this.f15342a;
        }

        /* JADX INFO: renamed from: g */
        public boolean m17055g() {
            return this.f15345d;
        }

        /* JADX INFO: renamed from: h */
        public boolean m17056h() {
            return this.f15346e;
        }

        /* JADX INFO: renamed from: i */
        protected void m17057i(PointF pointF) {
            float f10 = pointF.x;
            float f11 = pointF.y;
            float fSqrt = (float) Math.sqrt((f10 * f10) + (f11 * f11));
            pointF.x /= fSqrt;
            pointF.y /= fSqrt;
        }

        /* JADX INFO: renamed from: j */
        void m17058j(int i10, int i11) {
            PointF pointFMo17049a;
            RecyclerView recyclerView = this.f15343b;
            if (this.f15342a == -1 || recyclerView == null) {
                m17066r();
            }
            if (this.f15345d && this.f15347f == null && this.f15344c != null && (pointFMo17049a = mo17049a(this.f15342a)) != null) {
                float f10 = pointFMo17049a.x;
                if (f10 != 0.0f || pointFMo17049a.y != 0.0f) {
                    recyclerView.m16708g1((int) Math.signum(f10), (int) Math.signum(pointFMo17049a.y), null);
                }
            }
            this.f15345d = false;
            View view = this.f15347f;
            if (view != null) {
                if (m17052d(view) == this.f15342a) {
                    mo17063o(this.f15347f, recyclerView.f15205n0, this.f15348g);
                    this.f15348g.m17070c(recyclerView);
                    m17066r();
                } else {
                    Log.e("RecyclerView", "Passed over target position while smooth scrolling.");
                    this.f15347f = null;
                }
            }
            if (this.f15346e) {
                mo17060l(i10, i11, recyclerView.f15205n0, this.f15348g);
                boolean zM17068a = this.f15348g.m17068a();
                this.f15348g.m17070c(recyclerView);
                if (zM17068a && this.f15346e) {
                    this.f15345d = true;
                    recyclerView.f15201k0.m16758d();
                }
            }
        }

        /* JADX INFO: renamed from: k */
        protected void m17059k(View view) {
            if (m17052d(view) == m17054f()) {
                this.f15347f = view;
            }
        }

        /* JADX INFO: renamed from: l */
        protected abstract void mo17060l(int i10, int i11, C3814A c3814a, a aVar);

        /* JADX INFO: renamed from: m */
        protected abstract void mo17061m();

        /* JADX INFO: renamed from: n */
        protected abstract void mo17062n();

        /* JADX INFO: renamed from: o */
        protected abstract void mo17063o(View view, C3814A c3814a, a aVar);

        /* JADX INFO: renamed from: p */
        public void m17064p(int i10) {
            this.f15342a = i10;
        }

        /* JADX INFO: renamed from: q */
        void m17065q(RecyclerView recyclerView, AbstractC3833p abstractC3833p) {
            recyclerView.f15201k0.m16760f();
            if (this.f15349h) {
                Log.w("RecyclerView", "An instance of " + getClass().getSimpleName() + " was started more than once. Each instance of" + getClass().getSimpleName() + " is intended to only be used once. You should create a new instance for each use.");
            }
            this.f15343b = recyclerView;
            this.f15344c = abstractC3833p;
            int i10 = this.f15342a;
            if (i10 == -1) {
                throw new IllegalArgumentException("Invalid target position");
            }
            recyclerView.f15205n0.f15230a = i10;
            this.f15346e = true;
            this.f15345d = true;
            this.f15347f = m17050b(m17054f());
            mo17061m();
            this.f15343b.f15201k0.m16758d();
            this.f15349h = true;
        }

        /* JADX INFO: renamed from: r */
        protected final void m17066r() {
            if (this.f15346e) {
                this.f15346e = false;
                mo17062n();
                this.f15343b.f15205n0.f15230a = -1;
                this.f15347f = null;
                this.f15342a = -1;
                this.f15345d = false;
                this.f15344c.m16947j1(this);
                this.f15344c = null;
                this.f15343b = null;
            }
        }
    }

    static {
        Class cls = Integer.TYPE;
        f15153N0 = new Class[]{Context.class, AttributeSet.class, cls, cls};
        f15154O0 = new InterpolatorC3820c();
    }

    public RecyclerView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC8572a.f32346a);
    }

    /* JADX INFO: renamed from: A */
    private void m16622A() {
        int i10 = this.f15165F;
        this.f15165F = 0;
        if (i10 == 0 || !m16733s0()) {
            return;
        }
        AccessibilityEvent accessibilityEventObtain = AccessibilityEvent.obtain();
        accessibilityEventObtain.setEventType(2048);
        AbstractC1752b.m6834b(accessibilityEventObtain, i10);
        sendAccessibilityEventUnchecked(accessibilityEventObtain);
    }

    /* JADX INFO: renamed from: C */
    private void m16623C() {
        this.f15205n0.m16748a(1);
        m16687Q(this.f15205n0);
        this.f15205n0.f15239j = false;
        m16729q1();
        this.f15194f.m17370f();
        m16672G0();
        m16629O0();
        m16642d1();
        C3814A c3814a = this.f15205n0;
        c3814a.f15238i = c3814a.f15240k && this.f15213r0;
        this.f15213r0 = false;
        this.f15211q0 = false;
        c3814a.f15237h = c3814a.f15241l;
        c3814a.f15235f = this.f15212r.mo16826d();
        m16634U(this.f15221v0);
        if (this.f15205n0.f15240k) {
            int iM17211g = this.f15192e.m17211g();
            for (int i10 = 0; i10 < iM17211g; i10++) {
                AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17210f(i10));
                if (!abstractC3817DM16645f0.m16771J() && (!abstractC3817DM16645f0.m16792t() || this.f15212r.m16830h())) {
                    this.f15194f.m17369e(abstractC3817DM16645f0, this.f15179S.m16864t(this.f15205n0, abstractC3817DM16645f0, AbstractC3830m.m16845e(abstractC3817DM16645f0), abstractC3817DM16645f0.m16787o()));
                    if (this.f15205n0.f15238i && abstractC3817DM16645f0.m16797y() && !abstractC3817DM16645f0.m16794v() && !abstractC3817DM16645f0.m16771J() && !abstractC3817DM16645f0.m16792t()) {
                        this.f15194f.m17367c(m16703c0(abstractC3817DM16645f0), abstractC3817DM16645f0);
                    }
                }
            }
        }
        if (this.f15205n0.f15241l) {
            m16706e1();
            C3814A c3814a2 = this.f15205n0;
            boolean z10 = c3814a2.f15236g;
            c3814a2.f15236g = false;
            this.f15214s.mo16524b1(this.f15186b, c3814a2);
            this.f15205n0.f15236g = z10;
            for (int i11 = 0; i11 < this.f15192e.m17211g(); i11++) {
                AbstractC3817D abstractC3817DM16645f1 = m16645f0(this.f15192e.m17210f(i11));
                if (!abstractC3817DM16645f1.m16771J() && !this.f15194f.m17373i(abstractC3817DM16645f1)) {
                    int iM16845e = AbstractC3830m.m16845e(abstractC3817DM16645f1);
                    boolean zM16788p = abstractC3817DM16645f1.m16788p(8192);
                    if (!zM16788p) {
                        iM16845e |= 4096;
                    }
                    AbstractC3830m.b bVarM16864t = this.f15179S.m16864t(this.f15205n0, abstractC3817DM16645f1, iM16845e, abstractC3817DM16645f1.m16787o());
                    if (zM16788p) {
                        m16689R0(abstractC3817DM16645f1, bVarM16864t);
                    } else {
                        this.f15194f.m17365a(abstractC3817DM16645f1, bVarM16864t);
                    }
                }
            }
            m16732s();
        } else {
            m16732s();
        }
        m16674H0();
        m16734s1(false);
        this.f15205n0.f15234e = 2;
    }

    /* JADX INFO: renamed from: D */
    private void m16624D() {
        m16729q1();
        m16672G0();
        this.f15205n0.m16748a(6);
        this.f15190d.m17191j();
        this.f15205n0.f15235f = this.f15212r.mo16826d();
        this.f15205n0.f15233d = 0;
        if (this.f15188c != null && this.f15212r.m16824b()) {
            Parcelable parcelable = this.f15188c.f15341c;
            if (parcelable != null) {
                this.f15214s.mo16590g1(parcelable);
            }
            this.f15188c = null;
        }
        C3814A c3814a = this.f15205n0;
        c3814a.f15237h = false;
        this.f15214s.mo16524b1(this.f15186b, c3814a);
        C3814A c3814a2 = this.f15205n0;
        c3814a2.f15236g = false;
        c3814a2.f15240k = c3814a2.f15240k && this.f15179S != null;
        c3814a2.f15234e = 4;
        m16674H0();
        m16734s1(false);
    }

    /* JADX INFO: renamed from: E */
    private void m16625E() {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        this.f15205n0.m16748a(4);
        m16729q1();
        m16672G0();
        C3814A c3814a = this.f15205n0;
        c3814a.f15234e = 1;
        if (c3814a.f15240k) {
            int iM17211g = this.f15192e.m17211g() - 1;
            while (iM17211g >= 0) {
                AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17210f(iM17211g));
                if (abstractC3817DM16645f0.m16771J()) {
                    recyclerView2 = this;
                } else {
                    long jM16703c0 = this.m16703c0(abstractC3817DM16645f0);
                    AbstractC3830m.b bVarM16863s = this.f15179S.m16863s(this.f15205n0, abstractC3817DM16645f0);
                    AbstractC3817D abstractC3817DM17371g = this.f15194f.m17371g(jM16703c0);
                    if (abstractC3817DM17371g == null || abstractC3817DM17371g.m16771J()) {
                        recyclerView2 = this;
                        recyclerView2.f15194f.m17368d(abstractC3817DM16645f0, bVarM16863s);
                    } else {
                        boolean zM17372h = this.f15194f.m17372h(abstractC3817DM17371g);
                        boolean zM17372h2 = this.f15194f.m17372h(abstractC3817DM16645f0);
                        if (zM17372h && abstractC3817DM17371g == abstractC3817DM16645f0) {
                            this.f15194f.m17368d(abstractC3817DM16645f0, bVarM16863s);
                        } else {
                            AbstractC3830m.b bVarM17377n = this.f15194f.m17377n(abstractC3817DM17371g);
                            this.f15194f.m17368d(abstractC3817DM16645f0, bVarM16863s);
                            AbstractC3830m.b bVarM17376m = this.f15194f.m17376m(abstractC3817DM16645f0);
                            if (bVarM17377n == null) {
                                this.m16651k0(jM16703c0, abstractC3817DM16645f0, abstractC3817DM17371g);
                            } else {
                                recyclerView2 = this;
                                recyclerView2.m16652m(abstractC3817DM17371g, abstractC3817DM16645f0, bVarM17377n, bVarM17376m, zM17372h, zM17372h2);
                            }
                        }
                        recyclerView2 = this;
                    }
                }
                iM17211g--;
                this = recyclerView2;
            }
            recyclerView = this;
            recyclerView.f15194f.m17378o(recyclerView.f15166F0);
        } else {
            recyclerView = this;
        }
        recyclerView.f15214s.m16960p1(recyclerView.f15186b);
        C3814A c3814a2 = recyclerView.f15205n0;
        c3814a2.f15232c = c3814a2.f15235f;
        recyclerView.f15170J = false;
        recyclerView.f15171K = false;
        c3814a2.f15240k = false;
        c3814a2.f15241l = false;
        recyclerView.f15214s.f15305h = false;
        ArrayList arrayList = recyclerView.f15186b.f15333b;
        if (arrayList != null) {
            arrayList.clear();
        }
        AbstractC3833p abstractC3833p = recyclerView.f15214s;
        if (abstractC3833p.f15311n) {
            abstractC3833p.f15310m = 0;
            abstractC3833p.f15311n = false;
            recyclerView.f15186b.m17019K();
        }
        recyclerView.f15214s.mo16525c1(recyclerView.f15205n0);
        recyclerView.m16674H0();
        recyclerView.m16734s1(false);
        recyclerView.f15194f.m17370f();
        int[] iArr = recyclerView.f15221v0;
        if (recyclerView.m16661x(iArr[0], iArr[1])) {
            recyclerView.m16675I(0, 0);
        }
        recyclerView.m16631S0();
        recyclerView.m16638b1();
    }

    /* JADX INFO: renamed from: J0 */
    private void m16626J0(MotionEvent motionEvent) {
        int actionIndex = motionEvent.getActionIndex();
        if (motionEvent.getPointerId(actionIndex) == this.f15181U) {
            int i10 = actionIndex == 0 ? 1 : 0;
            this.f15181U = motionEvent.getPointerId(i10);
            int x10 = (int) (motionEvent.getX(i10) + 0.5f);
            this.f15187b0 = x10;
            this.f15183W = x10;
            int y10 = (int) (motionEvent.getY(i10) + 0.5f);
            this.f15189c0 = y10;
            this.f15185a0 = y10;
        }
    }

    /* JADX INFO: renamed from: K */
    private boolean m16627K(MotionEvent motionEvent) {
        InterfaceC3836s interfaceC3836s = this.f15222w;
        if (interfaceC3836s == null) {
            if (motionEvent.getAction() == 0) {
                return false;
            }
            return m16632T(motionEvent);
        }
        interfaceC3836s.mo16989a(this, motionEvent);
        int action = motionEvent.getAction();
        if (action == 3 || action == 1) {
            this.f15222w = null;
        }
        return true;
    }

    /* JADX INFO: renamed from: N0 */
    private boolean m16628N0() {
        return this.f15179S != null && this.f15214s.mo16514P1();
    }

    /* JADX INFO: renamed from: O0 */
    private void m16629O0() {
        boolean z10;
        if (this.f15170J) {
            this.f15190d.m17200u();
            if (this.f15171K) {
                this.f15214s.mo16519W0(this);
            }
        }
        if (m16628N0()) {
            this.f15190d.m17198s();
        } else {
            this.f15190d.m17191j();
        }
        boolean z11 = this.f15211q0 || this.f15213r0;
        this.f15205n0.f15240k = this.f15155A && this.f15179S != null && ((z10 = this.f15170J) || z11 || this.f15214s.f15305h) && (!z10 || this.f15212r.m16830h());
        C3814A c3814a = this.f15205n0;
        c3814a.f15241l = c3814a.f15240k && z11 && !this.f15170J && m16628N0();
    }

    /* JADX WARN: Code duplicated, block: B:12:0x0040  */
    /* JADX WARN: Code duplicated, block: B:13:0x0056  */
    /* JADX WARN: Code duplicated, block: B:15:0x005a  */
    /* JADX WARN: Code duplicated, block: B:16:0x0071  */
    /* JADX INFO: renamed from: Q0 */
    private void m16630Q0(float f10, float f11, float f12, float f13) {
        boolean z10;
        boolean z11 = true;
        if (f11 >= 0.0f) {
            if (f11 > 0.0f) {
                m16683N();
                AbstractC3571d.m14752c(this.f15177Q, f11 / getWidth(), f12 / getHeight());
            } else {
                z10 = false;
            }
            if (f13 < 0.0f) {
                m16684O();
                AbstractC3571d.m14752c(this.f15176P, (-f13) / getHeight(), f10 / getWidth());
            } else if (f13 > 0.0f) {
                m16679L();
                AbstractC3571d.m14752c(this.f15178R, f13 / getHeight(), 1.0f - (f10 / getWidth()));
            } else {
                z11 = z10;
            }
            if (z11 && f11 == 0.0f && f13 == 0.0f) {
                return;
            }
            AbstractC1618W.m6086Z(this);
        }
        m16681M();
        AbstractC3571d.m14752c(this.f15175O, (-f11) / getWidth(), 1.0f - (f12 / getHeight()));
        z10 = true;
        if (f13 < 0.0f) {
            m16684O();
            AbstractC3571d.m14752c(this.f15176P, (-f13) / getHeight(), f10 / getWidth());
        } else if (f13 > 0.0f) {
            m16679L();
            AbstractC3571d.m14752c(this.f15178R, f13 / getHeight(), 1.0f - (f10 / getWidth()));
        } else {
            z11 = z10;
        }
        if (z11) {
        }
        AbstractC1618W.m6086Z(this);
    }

    /* JADX INFO: renamed from: S0 */
    private void m16631S0() {
        View viewFindViewById;
        if (!this.f15200j0 || this.f15212r == null || !hasFocus() || getDescendantFocusability() == 393216) {
            return;
        }
        if (getDescendantFocusability() == 131072 && isFocused()) {
            return;
        }
        if (!isFocused()) {
            View focusedChild = getFocusedChild();
            if (!f15152M0 || (focusedChild.getParent() != null && focusedChild.hasFocus())) {
                if (!this.f15192e.m17216n(focusedChild)) {
                    return;
                }
            } else if (this.f15192e.m17211g() == 0) {
                requestFocus();
                return;
            }
        }
        View viewM16636W = null;
        AbstractC3817D abstractC3817DM16696Y = (this.f15205n0.f15243n == -1 || !this.f15212r.m16830h()) ? null : m16696Y(this.f15205n0.f15243n);
        if (abstractC3817DM16696Y != null && !this.f15192e.m17216n(abstractC3817DM16696Y.f15255a) && abstractC3817DM16696Y.f15255a.hasFocusable()) {
            viewM16636W = abstractC3817DM16696Y.f15255a;
        } else if (this.f15192e.m17211g() > 0) {
            viewM16636W = m16636W();
        }
        if (viewM16636W != null) {
            int i10 = this.f15205n0.f15244o;
            if (i10 != -1 && (viewFindViewById = viewM16636W.findViewById(i10)) != null && viewFindViewById.isFocusable()) {
                viewM16636W = viewFindViewById;
            }
            viewM16636W.requestFocus();
        }
    }

    /* JADX INFO: renamed from: T */
    private boolean m16632T(MotionEvent motionEvent) {
        int action = motionEvent.getAction();
        int size = this.f15220v.size();
        for (int i10 = 0; i10 < size; i10++) {
            InterfaceC3836s interfaceC3836s = (InterfaceC3836s) this.f15220v.get(i10);
            if (interfaceC3836s.mo16990b(this, motionEvent) && action != 3) {
                this.f15222w = interfaceC3836s;
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: T0 */
    private void m16633T0() {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f15175O;
        if (edgeEffect != null) {
            edgeEffect.onRelease();
            zIsFinished = this.f15175O.isFinished();
        } else {
            zIsFinished = false;
        }
        EdgeEffect edgeEffect2 = this.f15176P;
        if (edgeEffect2 != null) {
            edgeEffect2.onRelease();
            zIsFinished |= this.f15176P.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15177Q;
        if (edgeEffect3 != null) {
            edgeEffect3.onRelease();
            zIsFinished |= this.f15177Q.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15178R;
        if (edgeEffect4 != null) {
            edgeEffect4.onRelease();
            zIsFinished |= this.f15178R.isFinished();
        }
        if (zIsFinished) {
            AbstractC1618W.m6086Z(this);
        }
    }

    /* JADX INFO: renamed from: U */
    private void m16634U(int[] iArr) {
        int iM17211g = this.f15192e.m17211g();
        if (iM17211g == 0) {
            iArr[0] = -1;
            iArr[1] = -1;
            return;
        }
        int i10 = Api.BaseClientBuilder.API_PRIORITY_OTHER;
        int i11 = Integer.MIN_VALUE;
        for (int i12 = 0; i12 < iM17211g; i12++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17210f(i12));
            if (!abstractC3817DM16645f0.m16771J()) {
                int iM16785m = abstractC3817DM16645f0.m16785m();
                if (iM16785m < i10) {
                    i10 = iM16785m;
                }
                if (iM16785m > i11) {
                    i11 = iM16785m;
                }
            }
        }
        iArr[0] = i10;
        iArr[1] = i11;
    }

    /* JADX INFO: renamed from: V */
    static RecyclerView m16635V(View view) {
        if (!(view instanceof ViewGroup)) {
            return null;
        }
        if (view instanceof RecyclerView) {
            return (RecyclerView) view;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        int childCount = viewGroup.getChildCount();
        for (int i10 = 0; i10 < childCount; i10++) {
            RecyclerView recyclerViewM16635V = m16635V(viewGroup.getChildAt(i10));
            if (recyclerViewM16635V != null) {
                return recyclerViewM16635V;
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: W */
    private View m16636W() {
        AbstractC3817D abstractC3817DM16694X;
        C3814A c3814a = this.f15205n0;
        int i10 = c3814a.f15242m;
        if (i10 == -1) {
            i10 = 0;
        }
        int iM16749b = c3814a.m16749b();
        for (int i11 = i10; i11 < iM16749b; i11++) {
            AbstractC3817D abstractC3817DM16694X2 = m16694X(i11);
            if (abstractC3817DM16694X2 == null) {
                break;
            }
            if (abstractC3817DM16694X2.f15255a.hasFocusable()) {
                return abstractC3817DM16694X2.f15255a;
            }
        }
        int iMin = Math.min(iM16749b, i10);
        do {
            iMin--;
            if (iMin < 0 || (abstractC3817DM16694X = m16694X(iMin)) == null) {
                return null;
            }
        } while (!abstractC3817DM16694X.f15255a.hasFocusable());
        return abstractC3817DM16694X.f15255a;
    }

    /* JADX INFO: renamed from: a1 */
    private void m16637a1(View view, View view2) {
        View view3 = view2 != null ? view2 : view;
        this.f15206o.set(0, 0, view3.getWidth(), view3.getHeight());
        ViewGroup.LayoutParams layoutParams = view3.getLayoutParams();
        if (layoutParams instanceof C3834q) {
            C3834q c3834q = (C3834q) layoutParams;
            if (!c3834q.f15324c) {
                Rect rect = c3834q.f15323b;
                Rect rect2 = this.f15206o;
                rect2.left -= rect.left;
                rect2.right += rect.right;
                rect2.top -= rect.top;
                rect2.bottom += rect.bottom;
            }
        }
        if (view2 != null) {
            offsetDescendantRectToMyCoords(view2, this.f15206o);
            offsetRectIntoDescendantCoords(view, this.f15206o);
        }
        this.f15214s.mo16973w1(this, view, this.f15206o, !this.f15155A, view2 == null);
    }

    /* JADX INFO: renamed from: b1 */
    private void m16638b1() {
        C3814A c3814a = this.f15205n0;
        c3814a.f15243n = -1L;
        c3814a.f15242m = -1;
        c3814a.f15244o = -1;
    }

    /* JADX INFO: renamed from: c1 */
    private void m16640c1() {
        VelocityTracker velocityTracker = this.f15182V;
        if (velocityTracker != null) {
            velocityTracker.clear();
        }
        m16737t1(0);
        m16633T0();
    }

    /* JADX INFO: renamed from: d1 */
    private void m16642d1() {
        int iM16782j;
        View focusedChild = (this.f15200j0 && hasFocus() && this.f15212r != null) ? getFocusedChild() : null;
        AbstractC3817D abstractC3817DM16690S = focusedChild != null ? m16690S(focusedChild) : null;
        if (abstractC3817DM16690S == null) {
            m16638b1();
            return;
        }
        this.f15205n0.f15243n = this.f15212r.m16830h() ? abstractC3817DM16690S.m16783k() : -1L;
        C3814A c3814a = this.f15205n0;
        if (this.f15170J) {
            iM16782j = -1;
        } else {
            iM16782j = abstractC3817DM16690S.m16794v() ? abstractC3817DM16690S.f15258d : abstractC3817DM16690S.m16782j();
        }
        c3814a.f15242m = iM16782j;
        this.f15205n0.f15244o = m16648h0(abstractC3817DM16690S.f15255a);
    }

    /* JADX INFO: renamed from: f0 */
    static AbstractC3817D m16645f0(View view) {
        if (view == null) {
            return null;
        }
        return ((C3834q) view.getLayoutParams()).f15322a;
    }

    /* JADX INFO: renamed from: g */
    private void m16646g(AbstractC3817D abstractC3817D) {
        View view = abstractC3817D.f15255a;
        boolean z10 = view.getParent() == this;
        this.f15186b.m17018J(m16705e0(view));
        if (abstractC3817D.m16796x()) {
            this.f15192e.m17207c(view, -1, view.getLayoutParams(), true);
        } else if (z10) {
            this.f15192e.m17214k(view);
        } else {
            this.f15192e.m17206b(view, true);
        }
    }

    /* JADX INFO: renamed from: g0 */
    static void m16647g0(View view, Rect rect) {
        C3834q c3834q = (C3834q) view.getLayoutParams();
        Rect rect2 = c3834q.f15323b;
        rect.set((view.getLeft() - rect2.left) - ((ViewGroup.MarginLayoutParams) c3834q).leftMargin, (view.getTop() - rect2.top) - ((ViewGroup.MarginLayoutParams) c3834q).topMargin, view.getRight() + rect2.right + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin, view.getBottom() + rect2.bottom + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin);
    }

    private C1585B getScrollingChildHelper() {
        if (this.f15223w0 == null) {
            this.f15223w0 = new C1585B(this);
        }
        return this.f15223w0;
    }

    /* JADX INFO: renamed from: h0 */
    private int m16648h0(View view) {
        int id = view.getId();
        while (!view.isFocused() && (view instanceof ViewGroup) && view.hasFocus()) {
            view = ((ViewGroup) view).getFocusedChild();
            if (view.getId() != -1) {
                id = view.getId();
            }
        }
        return id;
    }

    /* JADX INFO: renamed from: i0 */
    private String m16649i0(Context context, String str) {
        if (str.charAt(0) == '.') {
            return context.getPackageName() + str;
        }
        if (str.contains(".")) {
            return str;
        }
        return RecyclerView.class.getPackage().getName() + '.' + str;
    }

    /* JADX INFO: renamed from: i1 */
    private void m16650i1(AbstractC3825h abstractC3825h, boolean z10, boolean z11) {
        AbstractC3825h abstractC3825h2 = this.f15212r;
        if (abstractC3825h2 != null) {
            abstractC3825h2.m16842t(this.f15184a);
            this.f15212r.m16835m(this);
        }
        if (!z10 || z11) {
            m16691U0();
        }
        this.f15190d.m17200u();
        AbstractC3825h abstractC3825h3 = this.f15212r;
        this.f15212r = abstractC3825h;
        if (abstractC3825h != null) {
            abstractC3825h.m16840r(this.f15184a);
            abstractC3825h.m16831i(this);
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.mo16901I0(abstractC3825h3, this.f15212r);
        }
        this.f15186b.m17042x(abstractC3825h3, this.f15212r, z10);
        this.f15205n0.f15236g = true;
    }

    /* JADX INFO: renamed from: k0 */
    private void m16651k0(long j10, AbstractC3817D abstractC3817D, AbstractC3817D abstractC3817D2) {
        int iM17211g = this.f15192e.m17211g();
        for (int i10 = 0; i10 < iM17211g; i10++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17210f(i10));
            if (abstractC3817DM16645f0 != abstractC3817D && m16703c0(abstractC3817DM16645f0) == j10) {
                AbstractC3825h abstractC3825h = this.f15212r;
                if (abstractC3825h == null || !abstractC3825h.m16830h()) {
                    throw new IllegalStateException("Two different ViewHolders have the same change ID. This might happen due to inconsistent Adapter update events or if the LayoutManager lays out the same View multiple times.\n ViewHolder 1:" + abstractC3817DM16645f0 + " \n View Holder 2:" + abstractC3817D + m16685P());
                }
                throw new IllegalStateException("Two different ViewHolders have the same stable ID. Stable IDs in your adapter MUST BE unique and SHOULD NOT change.\n ViewHolder 1:" + abstractC3817DM16645f0 + " \n View Holder 2:" + abstractC3817D + m16685P());
            }
        }
        Log.e("RecyclerView", "Problem while matching changed view holders with the newones. The pre-layout information for the change holder " + abstractC3817D2 + " cannot be found but it is necessary for " + abstractC3817D + m16685P());
    }

    /* JADX INFO: renamed from: m */
    private void m16652m(AbstractC3817D abstractC3817D, AbstractC3817D abstractC3817D2, AbstractC3830m.b bVar, AbstractC3830m.b bVar2, boolean z10, boolean z11) {
        abstractC3817D.m16768G(false);
        if (z10) {
            m16646g(abstractC3817D);
        }
        if (abstractC3817D != abstractC3817D2) {
            if (z11) {
                m16646g(abstractC3817D2);
            }
            abstractC3817D.f15262h = abstractC3817D2;
            m16646g(abstractC3817D);
            this.f15186b.m17018J(abstractC3817D);
            abstractC3817D2.m16768G(false);
            abstractC3817D2.f15263i = abstractC3817D;
        }
        if (this.f15179S.mo16847b(abstractC3817D, abstractC3817D2, bVar, bVar2)) {
            m16682M0();
        }
    }

    /* JADX INFO: renamed from: m0 */
    private boolean m16653m0() {
        int iM17211g = this.f15192e.m17211g();
        for (int i10 = 0; i10 < iM17211g; i10++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17210f(i10));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16771J() && abstractC3817DM16645f0.m16797y()) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: o0 */
    private void m16654o0() {
        if (AbstractC1618W.m6129v(this) == 0) {
            AbstractC1618W.m6124s0(this, 8);
        }
    }

    /* JADX INFO: renamed from: p0 */
    private void m16655p0() {
        this.f15192e = new C3851b(new C3822e());
    }

    /* JADX INFO: renamed from: q */
    private void m16656q() {
        m16640c1();
        setScrollState(0);
    }

    /* JADX INFO: renamed from: r */
    static void m16657r(AbstractC3817D abstractC3817D) {
        WeakReference weakReference = abstractC3817D.f15256b;
        if (weakReference != null) {
            View view = (View) weakReference.get();
            while (view != null) {
                if (view == abstractC3817D.f15255a) {
                    return;
                }
                Object parent = view.getParent();
                view = parent instanceof View ? (View) parent : null;
            }
            abstractC3817D.f15256b = null;
        }
    }

    /* JADX INFO: renamed from: u0 */
    private boolean m16658u0(View view, View view2, int i10) {
        int i11;
        if (view2 == null || view2 == this || view2 == view || m16688R(view2) == null) {
            return false;
        }
        if (view == null || m16688R(view) == null) {
            return true;
        }
        this.f15206o.set(0, 0, view.getWidth(), view.getHeight());
        this.f15208p.set(0, 0, view2.getWidth(), view2.getHeight());
        offsetDescendantRectToMyCoords(view, this.f15206o);
        offsetDescendantRectToMyCoords(view2, this.f15208p);
        byte b10 = -1;
        int i12 = this.f15214s.m16931d0() == 1 ? -1 : 1;
        Rect rect = this.f15206o;
        int i13 = rect.left;
        Rect rect2 = this.f15208p;
        int i14 = rect2.left;
        if ((i13 < i14 || rect.right <= i14) && rect.right < rect2.right) {
            i11 = 1;
        } else {
            int i15 = rect.right;
            int i16 = rect2.right;
            i11 = ((i15 > i16 || i13 >= i16) && i13 > i14) ? -1 : 0;
        }
        int i17 = rect.top;
        int i18 = rect2.top;
        if ((i17 < i18 || rect.bottom <= i18) && rect.bottom < rect2.bottom) {
            b10 = 1;
        } else {
            int i19 = rect.bottom;
            int i20 = rect2.bottom;
            if ((i19 <= i20 && i17 < i20) || i17 <= i18) {
                b10 = 0;
            }
        }
        if (i10 == 1) {
            return b10 < 0 || (b10 == 0 && i11 * i12 < 0);
        }
        if (i10 == 2) {
            return b10 > 0 || (b10 == 0 && i11 * i12 > 0);
        }
        if (i10 == 17) {
            return i11 < 0;
        }
        if (i10 == 33) {
            return b10 < 0;
        }
        if (i10 == 66) {
            return i11 > 0;
        }
        if (i10 == 130) {
            return b10 > 0;
        }
        throw new IllegalArgumentException("Invalid direction: " + i10 + m16685P());
    }

    /* JADX INFO: renamed from: v */
    private void m16659v(Context context, String str, AttributeSet attributeSet, int i10, int i11) {
        Object[] objArr;
        Constructor constructor;
        if (str != null) {
            String strTrim = str.trim();
            if (strTrim.isEmpty()) {
                return;
            }
            String strM16649i0 = m16649i0(context, strTrim);
            try {
                Class<? extends U> clsAsSubclass = Class.forName(strM16649i0, false, isInEditMode() ? getClass().getClassLoader() : context.getClassLoader()).asSubclass(AbstractC3833p.class);
                try {
                    constructor = clsAsSubclass.getConstructor(f15153N0);
                    objArr = new Object[]{context, attributeSet, Integer.valueOf(i10), Integer.valueOf(i11)};
                } catch (NoSuchMethodException e10) {
                    objArr = null;
                    try {
                        constructor = clsAsSubclass.getConstructor(null);
                    } catch (NoSuchMethodException e11) {
                        e11.initCause(e10);
                        throw new IllegalStateException(attributeSet.getPositionDescription() + ": Error creating LayoutManager " + strM16649i0, e11);
                    }
                }
                constructor.setAccessible(true);
                setLayoutManager((AbstractC3833p) constructor.newInstance(objArr));
            } catch (ClassCastException e12) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Class is not a LayoutManager " + strM16649i0, e12);
            } catch (ClassNotFoundException e13) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Unable to find LayoutManager " + strM16649i0, e13);
            } catch (IllegalAccessException e14) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Cannot access non-public constructor " + strM16649i0, e14);
            } catch (InstantiationException e15) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM16649i0, e15);
            } catch (InvocationTargetException e16) {
                throw new IllegalStateException(attributeSet.getPositionDescription() + ": Could not instantiate the LayoutManager: " + strM16649i0, e16);
            }
        }
    }

    /* JADX INFO: renamed from: v1 */
    private void m16660v1() {
        this.f15201k0.m16760f();
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.m16913O1();
        }
    }

    /* JADX INFO: renamed from: x */
    private boolean m16661x(int i10, int i11) {
        m16634U(this.f15221v0);
        int[] iArr = this.f15221v0;
        return (iArr[0] == i10 && iArr[1] == i11) ? false : true;
    }

    /* JADX INFO: renamed from: y0 */
    private void m16662y0(int i10, int i11, MotionEvent motionEvent, int i12) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15161D) {
            return;
        }
        int[] iArr = this.f15229z0;
        iArr[0] = 0;
        iArr[1] = 0;
        boolean zMo16595p = abstractC3833p.mo16595p();
        boolean zMo16597q = this.f15214s.mo16597q();
        m16731r1(zMo16597q ? (zMo16595p ? 1 : 0) | 2 : zMo16595p ? 1 : 0, i12);
        if (m16669F(zMo16595p ? i10 : 0, zMo16597q ? i11 : 0, this.f15229z0, this.f15225x0, i12)) {
            int[] iArr2 = this.f15229z0;
            i10 -= iArr2[0];
            i11 -= iArr2[1];
        }
        m16707f1(zMo16595p ? i10 : 0, zMo16597q ? i11 : 0, motionEvent, i12);
        RunnableC3854e runnableC3854e = this.f15202l0;
        if (runnableC3854e != null && (i10 != 0 || i11 != 0)) {
            runnableC3854e.m17271f(this, i10, i11);
        }
        m16737t1(i12);
    }

    /* JADX INFO: renamed from: A0 */
    public void m16663A0(int i10) {
        int iM17211g = this.f15192e.m17211g();
        for (int i11 = 0; i11 < iM17211g; i11++) {
            this.f15192e.m17210f(i11).offsetTopAndBottom(i10);
        }
    }

    /* JADX INFO: renamed from: B */
    void m16664B() {
        if (this.f15212r == null) {
            Log.w("RecyclerView", "No adapter attached; skipping layout");
            return;
        }
        if (this.f15214s == null) {
            Log.e("RecyclerView", "No layout manager attached; skipping layout");
            return;
        }
        this.f15205n0.f15239j = false;
        boolean z10 = this.f15160C0 && !(this.f15162D0 == getWidth() && this.f15164E0 == getHeight());
        this.f15162D0 = 0;
        this.f15164E0 = 0;
        this.f15160C0 = false;
        if (this.f15205n0.f15234e == 1) {
            m16623C();
            this.f15214s.m16890D1(this);
            m16624D();
        } else if (this.f15190d.m17197q() || z10 || this.f15214s.m16965s0() != getWidth() || this.f15214s.m16929b0() != getHeight()) {
            this.f15214s.m16890D1(this);
            m16624D();
        } else {
            this.f15214s.m16890D1(this);
        }
        m16625E();
    }

    /* JADX INFO: renamed from: B0 */
    void m16665B0(int i10, int i11) {
        int iM17213j = this.f15192e.m17213j();
        for (int i12 = 0; i12 < iM17213j; i12++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i12));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16771J() && abstractC3817DM16645f0.f15257c >= i10) {
                abstractC3817DM16645f0.m16762A(i11, false);
                this.f15205n0.f15236g = true;
            }
        }
        this.f15186b.m17039u(i10, i11);
        requestLayout();
    }

    /* JADX INFO: renamed from: C0 */
    void m16666C0(int i10, int i11) {
        int i12;
        int i13;
        int i14;
        int i15;
        int iM17213j = this.f15192e.m17213j();
        if (i10 < i11) {
            i14 = -1;
            i13 = i10;
            i12 = i11;
        } else {
            i12 = i10;
            i13 = i11;
            i14 = 1;
        }
        for (int i16 = 0; i16 < iM17213j; i16++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i16));
            if (abstractC3817DM16645f0 != null && (i15 = abstractC3817DM16645f0.f15257c) >= i13 && i15 <= i12) {
                if (i15 == i10) {
                    abstractC3817DM16645f0.m16762A(i11 - i10, false);
                } else {
                    abstractC3817DM16645f0.m16762A(i14, false);
                }
                this.f15205n0.f15236g = true;
            }
        }
        this.f15186b.m17040v(i10, i11);
        requestLayout();
    }

    /* JADX INFO: renamed from: D0 */
    void m16667D0(int i10, int i11, boolean z10) {
        int i12 = i10 + i11;
        int iM17213j = this.f15192e.m17213j();
        for (int i13 = 0; i13 < iM17213j; i13++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i13));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16771J()) {
                int i14 = abstractC3817DM16645f0.f15257c;
                if (i14 >= i12) {
                    abstractC3817DM16645f0.m16762A(-i11, z10);
                    this.f15205n0.f15236g = true;
                } else if (i14 >= i10) {
                    abstractC3817DM16645f0.m16781i(i10 - 1, -i11, z10);
                    this.f15205n0.f15236g = true;
                }
            }
        }
        this.f15186b.m17041w(i10, i11, z10);
        requestLayout();
    }

    /* JADX INFO: renamed from: F */
    public boolean m16669F(int i10, int i11, int[] iArr, int[] iArr2, int i12) {
        return getScrollingChildHelper().m5971d(i10, i11, iArr, iArr2, i12);
    }

    /* JADX INFO: renamed from: G */
    public final void m16671G(int i10, int i11, int i12, int i13, int[] iArr, int i14, int[] iArr2) {
        getScrollingChildHelper().m5972e(i10, i11, i12, i13, iArr, i14, iArr2);
    }

    /* JADX INFO: renamed from: G0 */
    void m16672G0() {
        this.f15172L++;
    }

    /* JADX INFO: renamed from: H */
    void m16673H(int i10) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.mo16944i1(i10);
        }
        m16678K0(i10);
        AbstractC3837t abstractC3837t = this.f15207o0;
        if (abstractC3837t != null) {
            abstractC3837t.mo16992a(this, i10);
        }
        List list = this.f15209p0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC3837t) this.f15209p0.get(size)).mo16992a(this, i10);
            }
        }
    }

    /* JADX INFO: renamed from: H0 */
    void m16674H0() {
        m16676I0(true);
    }

    /* JADX INFO: renamed from: I */
    void m16675I(int i10, int i11) {
        this.f15173M++;
        int scrollX = getScrollX();
        int scrollY = getScrollY();
        onScrollChanged(scrollX, scrollY, scrollX - i10, scrollY - i11);
        m16680L0(i10, i11);
        AbstractC3837t abstractC3837t = this.f15207o0;
        if (abstractC3837t != null) {
            abstractC3837t.mo16993b(this, i10, i11);
        }
        List list = this.f15209p0;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                ((AbstractC3837t) this.f15209p0.get(size)).mo16993b(this, i10, i11);
            }
        }
        this.f15173M--;
    }

    /* JADX INFO: renamed from: I0 */
    void m16676I0(boolean z10) {
        int i10 = this.f15172L - 1;
        this.f15172L = i10;
        if (i10 < 1) {
            this.f15172L = 0;
            if (z10) {
                m16622A();
                m16677J();
            }
        }
    }

    /* JADX INFO: renamed from: J */
    void m16677J() {
        int i10;
        for (int size = this.f15156A0.size() - 1; size >= 0; size--) {
            AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15156A0.get(size);
            if (abstractC3817D.f15255a.getParent() == this && !abstractC3817D.m16771J() && (i10 = abstractC3817D.f15271q) != -1) {
                AbstractC1618W.m6120q0(abstractC3817D.f15255a, i10);
                abstractC3817D.f15271q = -1;
            }
        }
        this.f15156A0.clear();
    }

    /* JADX INFO: renamed from: L */
    void m16679L() {
        if (this.f15178R != null) {
            return;
        }
        EdgeEffect edgeEffectM16844a = this.f15174N.m16844a(this, 3);
        this.f15178R = edgeEffectM16844a;
        if (this.f15198i) {
            edgeEffectM16844a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM16844a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: M */
    void m16681M() {
        if (this.f15175O != null) {
            return;
        }
        EdgeEffect edgeEffectM16844a = this.f15174N.m16844a(this, 0);
        this.f15175O = edgeEffectM16844a;
        if (this.f15198i) {
            edgeEffectM16844a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM16844a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: M0 */
    void m16682M0() {
        if (this.f15217t0 || !this.f15224x) {
            return;
        }
        AbstractC1618W.m6088a0(this, this.f15158B0);
        this.f15217t0 = true;
    }

    /* JADX INFO: renamed from: N */
    void m16683N() {
        if (this.f15177Q != null) {
            return;
        }
        EdgeEffect edgeEffectM16844a = this.f15174N.m16844a(this, 2);
        this.f15177Q = edgeEffectM16844a;
        if (this.f15198i) {
            edgeEffectM16844a.setSize((getMeasuredHeight() - getPaddingTop()) - getPaddingBottom(), (getMeasuredWidth() - getPaddingLeft()) - getPaddingRight());
        } else {
            edgeEffectM16844a.setSize(getMeasuredHeight(), getMeasuredWidth());
        }
    }

    /* JADX INFO: renamed from: O */
    void m16684O() {
        if (this.f15176P != null) {
            return;
        }
        EdgeEffect edgeEffectM16844a = this.f15174N.m16844a(this, 1);
        this.f15176P = edgeEffectM16844a;
        if (this.f15198i) {
            edgeEffectM16844a.setSize((getMeasuredWidth() - getPaddingLeft()) - getPaddingRight(), (getMeasuredHeight() - getPaddingTop()) - getPaddingBottom());
        } else {
            edgeEffectM16844a.setSize(getMeasuredWidth(), getMeasuredHeight());
        }
    }

    /* JADX INFO: renamed from: P */
    String m16685P() {
        return " " + super.toString() + ", adapter:" + this.f15212r + ", layout:" + this.f15214s + ", context:" + getContext();
    }

    /* JADX INFO: renamed from: P0 */
    void m16686P0(boolean z10) {
        this.f15171K = z10 | this.f15171K;
        this.f15170J = true;
        m16744x0();
    }

    /* JADX INFO: renamed from: Q */
    final void m16687Q(C3814A c3814a) {
        if (getScrollState() != 2) {
            c3814a.f15245p = 0;
            c3814a.f15246q = 0;
        } else {
            OverScroller overScroller = this.f15201k0.f15249c;
            c3814a.f15245p = overScroller.getFinalX() - overScroller.getCurrX();
            c3814a.f15246q = overScroller.getFinalY() - overScroller.getCurrY();
        }
    }

    /* JADX INFO: renamed from: R */
    public View m16688R(View view) {
        ViewParent parent = view.getParent();
        while (parent != null && parent != this && (parent instanceof View)) {
            view = parent;
            parent = view.getParent();
        }
        if (parent == this) {
            return view;
        }
        return null;
    }

    /* JADX INFO: renamed from: R0 */
    void m16689R0(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar) {
        abstractC3817D.m16767F(0, 8192);
        if (this.f15205n0.f15238i && abstractC3817D.m16797y() && !abstractC3817D.m16794v() && !abstractC3817D.m16771J()) {
            this.f15194f.m17367c(m16703c0(abstractC3817D), abstractC3817D);
        }
        this.f15194f.m17369e(abstractC3817D, bVar);
    }

    /* JADX INFO: renamed from: S */
    public AbstractC3817D m16690S(View view) {
        View viewM16688R = m16688R(view);
        if (viewM16688R == null) {
            return null;
        }
        return m16705e0(viewM16688R);
    }

    /* JADX INFO: renamed from: U0 */
    void m16691U0() {
        AbstractC3830m abstractC3830m = this.f15179S;
        if (abstractC3830m != null) {
            abstractC3830m.mo16855k();
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.m16958o1(this.f15186b);
            this.f15214s.m16960p1(this.f15186b);
        }
        this.f15186b.m17023c();
    }

    /* JADX INFO: renamed from: V0 */
    boolean m16692V0(View view) {
        m16729q1();
        boolean zM17220r = this.f15192e.m17220r(view);
        if (zM17220r) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(view);
            this.f15186b.m17018J(abstractC3817DM16645f0);
            this.f15186b.m17012C(abstractC3817DM16645f0);
        }
        m16734s1(!zM17220r);
        return zM17220r;
    }

    /* JADX INFO: renamed from: W0 */
    public void m16693W0(AbstractC3832o abstractC3832o) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.mo16593l("Cannot remove item decoration during a scroll  or layout");
        }
        this.f15218u.remove(abstractC3832o);
        if (this.f15218u.isEmpty()) {
            setWillNotDraw(getOverScrollMode() == 2);
        }
        m16742w0();
        requestLayout();
    }

    /* JADX INFO: renamed from: X */
    public AbstractC3817D m16694X(int i10) {
        AbstractC3817D abstractC3817D = null;
        if (this.f15170J) {
            return null;
        }
        int iM17213j = this.f15192e.m17213j();
        for (int i11 = 0; i11 < iM17213j; i11++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i11));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16794v() && m16702b0(abstractC3817DM16645f0) == i10) {
                if (!this.f15192e.m17216n(abstractC3817DM16645f0.f15255a)) {
                    return abstractC3817DM16645f0;
                }
                abstractC3817D = abstractC3817DM16645f0;
            }
        }
        return abstractC3817D;
    }

    /* JADX INFO: renamed from: X0 */
    public void m16695X0(InterfaceC3836s interfaceC3836s) {
        this.f15220v.remove(interfaceC3836s);
        if (this.f15222w == interfaceC3836s) {
            this.f15222w = null;
        }
    }

    /* JADX INFO: renamed from: Y */
    public AbstractC3817D m16696Y(long j10) {
        AbstractC3825h abstractC3825h = this.f15212r;
        AbstractC3817D abstractC3817D = null;
        if (abstractC3825h != null && abstractC3825h.m16830h()) {
            int iM17213j = this.f15192e.m17213j();
            for (int i10 = 0; i10 < iM17213j; i10++) {
                AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i10));
                if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16794v() && abstractC3817DM16645f0.m16783k() == j10) {
                    if (!this.f15192e.m17216n(abstractC3817DM16645f0.f15255a)) {
                        return abstractC3817DM16645f0;
                    }
                    abstractC3817D = abstractC3817DM16645f0;
                }
            }
        }
        return abstractC3817D;
    }

    /* JADX INFO: renamed from: Y0 */
    public void m16697Y0(AbstractC3837t abstractC3837t) {
        List list = this.f15209p0;
        if (list != null) {
            list.remove(abstractC3837t);
        }
    }

    /* JADX WARN: Code duplicated, block: B:15:0x002a  */
    /* JADX WARN: Code duplicated, block: B:17:0x0034  */
    /* JADX WARN: Code duplicated, block: B:22:0x0036 A[SYNTHETIC] */
    /* JADX INFO: renamed from: Z */
    AbstractC3817D m16698Z(int i10, boolean z10) {
        int iM17213j = this.f15192e.m17213j();
        AbstractC3817D abstractC3817D = null;
        for (int i11 = 0; i11 < iM17213j; i11++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i11));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16794v()) {
                if (z10) {
                    if (abstractC3817DM16645f0.f15257c != i10) {
                        continue;
                    } else {
                        if (this.f15192e.m17216n(abstractC3817DM16645f0.f15255a)) {
                            return abstractC3817DM16645f0;
                        }
                        abstractC3817D = abstractC3817DM16645f0;
                    }
                } else if (abstractC3817DM16645f0.m16785m() != i10) {
                    continue;
                } else {
                    if (this.f15192e.m17216n(abstractC3817DM16645f0.f15255a)) {
                        return abstractC3817DM16645f0;
                    }
                    abstractC3817D = abstractC3817DM16645f0;
                }
            }
        }
        return abstractC3817D;
    }

    /* JADX INFO: renamed from: Z0 */
    void m16699Z0() {
        AbstractC3817D abstractC3817D;
        int iM17211g = this.f15192e.m17211g();
        for (int i10 = 0; i10 < iM17211g; i10++) {
            View viewM17210f = this.f15192e.m17210f(i10);
            AbstractC3817D abstractC3817DM16705e0 = m16705e0(viewM17210f);
            if (abstractC3817DM16705e0 != null && (abstractC3817D = abstractC3817DM16705e0.f15263i) != null) {
                View view = abstractC3817D.f15255a;
                int left = viewM17210f.getLeft();
                int top = viewM17210f.getTop();
                if (left != view.getLeft() || top != view.getTop()) {
                    view.layout(left, top, view.getWidth() + left, view.getHeight() + top);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a */
    void m16700a(int i10, int i11) {
        if (i10 < 0) {
            m16681M();
            if (this.f15175O.isFinished()) {
                this.f15175O.onAbsorb(-i10);
            }
        } else if (i10 > 0) {
            m16683N();
            if (this.f15177Q.isFinished()) {
                this.f15177Q.onAbsorb(i10);
            }
        }
        if (i11 < 0) {
            m16684O();
            if (this.f15176P.isFinished()) {
                this.f15176P.onAbsorb(-i11);
            }
        } else if (i11 > 0) {
            m16679L();
            if (this.f15178R.isFinished()) {
                this.f15178R.onAbsorb(i11);
            }
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        AbstractC1618W.m6086Z(this);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX INFO: renamed from: a0 */
    public boolean m16701a0(int i10, int i11) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot fling without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return false;
        }
        if (this.f15161D) {
            return false;
        }
        int iMo16595p = abstractC3833p.mo16595p();
        boolean zMo16597q = this.f15214s.mo16597q();
        if (iMo16595p == 0 || Math.abs(i10) < this.f15195f0) {
            i10 = 0;
        }
        if (!zMo16597q || Math.abs(i11) < this.f15195f0) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return false;
        }
        float f10 = i10;
        float f11 = i11;
        if (!dispatchNestedPreFling(f10, f11)) {
            boolean z10 = iMo16595p != 0 || zMo16597q;
            dispatchNestedFling(f10, f11, z10);
            AbstractC3835r abstractC3835r = this.f15193e0;
            if (abstractC3835r != null && abstractC3835r.mo16988a(i10, i11)) {
                return true;
            }
            if (z10) {
                if (zMo16597q) {
                    iMo16595p = (iMo16595p == true ? 1 : 0) | 2;
                }
                m16731r1(iMo16595p, 1);
                int i12 = this.f15196g0;
                int iMax = Math.max(-i12, Math.min(i10, i12));
                int i13 = this.f15196g0;
                this.f15201k0.m16757b(iMax, Math.max(-i13, Math.min(i11, i13)));
                return true;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void addFocusables(ArrayList arrayList, int i10, int i11) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null || !abstractC3833p.m16903J0(this, arrayList, i10, i11)) {
            super.addFocusables(arrayList, i10, i11);
        }
    }

    /* JADX INFO: renamed from: b0 */
    int m16702b0(AbstractC3817D abstractC3817D) {
        if (abstractC3817D.m16788p(524) || !abstractC3817D.m16791s()) {
            return -1;
        }
        return this.f15190d.m17189e(abstractC3817D.f15257c);
    }

    /* JADX INFO: renamed from: c0 */
    long m16703c0(AbstractC3817D abstractC3817D) {
        return this.f15212r.m16830h() ? abstractC3817D.m16783k() : abstractC3817D.f15257c;
    }

    @Override // android.view.ViewGroup
    protected boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return (layoutParams instanceof C3834q) && this.f15214s.mo16529r((C3834q) layoutParams);
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollExtent() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16595p()) {
            return this.f15214s.mo16602v(this.f15205n0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollOffset() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16595p()) {
            return this.f15214s.mo16532w(this.f15205n0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeHorizontalScrollRange() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16595p()) {
            return this.f15214s.mo16533x(this.f15205n0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollExtent() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16597q()) {
            return this.f15214s.mo16604y(this.f15205n0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollOffset() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16597q()) {
            return this.f15214s.mo16534z(this.f15205n0);
        }
        return 0;
    }

    @Override // android.view.View, androidx.core.view.ScrollingView
    public int computeVerticalScrollRange() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null && abstractC3833p.mo16597q()) {
            return this.f15214s.mo16505A(this.f15205n0);
        }
        return 0;
    }

    /* JADX INFO: renamed from: d0 */
    public int m16704d0(View view) {
        AbstractC3817D abstractC3817DM16645f0 = m16645f0(view);
        if (abstractC3817DM16645f0 != null) {
            return abstractC3817DM16645f0.m16785m();
        }
        return -1;
    }

    @Override // android.view.View
    public boolean dispatchNestedFling(float f10, float f11, boolean z10) {
        return getScrollingChildHelper().m5968a(f10, f11, z10);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreFling(float f10, float f11) {
        return getScrollingChildHelper().m5969b(f10, f11);
    }

    @Override // android.view.View
    public boolean dispatchNestedPreScroll(int i10, int i11, int[] iArr, int[] iArr2) {
        return getScrollingChildHelper().m5970c(i10, i11, iArr, iArr2);
    }

    @Override // android.view.View
    public boolean dispatchNestedScroll(int i10, int i11, int i12, int i13, int[] iArr) {
        return getScrollingChildHelper().m5973f(i10, i11, i12, i13, iArr);
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        onPopulateAccessibilityEvent(accessibilityEvent);
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchRestoreInstanceState(SparseArray sparseArray) {
        dispatchThawSelfOnly(sparseArray);
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void dispatchSaveInstanceState(SparseArray sparseArray) {
        dispatchFreezeSelfOnly(sparseArray);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        boolean z10;
        super.draw(canvas);
        int size = this.f15218u.size();
        boolean z11 = false;
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3832o) this.f15218u.get(i10)).mo16875i(canvas, this, this.f15205n0);
        }
        EdgeEffect edgeEffect = this.f15175O;
        if (edgeEffect == null || edgeEffect.isFinished()) {
            z10 = false;
        } else {
            int iSave = canvas.save();
            int paddingBottom = this.f15198i ? getPaddingBottom() : 0;
            canvas.rotate(270.0f);
            canvas.translate((-getHeight()) + paddingBottom, 0.0f);
            EdgeEffect edgeEffect2 = this.f15175O;
            z10 = edgeEffect2 != null && edgeEffect2.draw(canvas);
            canvas.restoreToCount(iSave);
        }
        EdgeEffect edgeEffect3 = this.f15176P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished()) {
            int iSave2 = canvas.save();
            if (this.f15198i) {
                canvas.translate(getPaddingLeft(), getPaddingTop());
            }
            EdgeEffect edgeEffect4 = this.f15176P;
            z10 |= edgeEffect4 != null && edgeEffect4.draw(canvas);
            canvas.restoreToCount(iSave2);
        }
        EdgeEffect edgeEffect5 = this.f15177Q;
        if (edgeEffect5 != null && !edgeEffect5.isFinished()) {
            int iSave3 = canvas.save();
            int width = getWidth();
            int paddingTop = this.f15198i ? getPaddingTop() : 0;
            canvas.rotate(90.0f);
            canvas.translate(paddingTop, -width);
            EdgeEffect edgeEffect6 = this.f15177Q;
            z10 |= edgeEffect6 != null && edgeEffect6.draw(canvas);
            canvas.restoreToCount(iSave3);
        }
        EdgeEffect edgeEffect7 = this.f15178R;
        if (edgeEffect7 != null && !edgeEffect7.isFinished()) {
            int iSave4 = canvas.save();
            canvas.rotate(180.0f);
            if (this.f15198i) {
                canvas.translate((-getWidth()) + getPaddingRight(), (-getHeight()) + getPaddingBottom());
            } else {
                canvas.translate(-getWidth(), -getHeight());
            }
            EdgeEffect edgeEffect8 = this.f15178R;
            if (edgeEffect8 != null && edgeEffect8.draw(canvas)) {
                z11 = true;
            }
            z10 |= z11;
            canvas.restoreToCount(iSave4);
        }
        if ((z10 || this.f15179S == null || this.f15218u.size() <= 0 || !this.f15179S.mo16860p()) ? z10 : true) {
            AbstractC1618W.m6086Z(this);
        }
    }

    @Override // android.view.ViewGroup
    public boolean drawChild(Canvas canvas, View view, long j10) {
        return super.drawChild(canvas, view, j10);
    }

    /* JADX INFO: renamed from: e0 */
    public AbstractC3817D m16705e0(View view) {
        ViewParent parent = view.getParent();
        if (parent == null || parent == this) {
            return m16645f0(view);
        }
        throw new IllegalArgumentException("View " + view + " is not a direct child of " + this);
    }

    /* JADX INFO: renamed from: e1 */
    void m16706e1() {
        int iM17213j = this.f15192e.m17213j();
        for (int i10 = 0; i10 < iM17213j; i10++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i10));
            if (!abstractC3817DM16645f0.m16771J()) {
                abstractC3817DM16645f0.m16766E();
            }
        }
    }

    /* JADX INFO: renamed from: f1 */
    boolean m16707f1(int i10, int i11, MotionEvent motionEvent, int i12) {
        int i13;
        int i14;
        int i15;
        int i16;
        m16738u();
        if (this.f15212r != null) {
            int[] iArr = this.f15229z0;
            iArr[0] = 0;
            iArr[1] = 0;
            m16708g1(i10, i11, iArr);
            int[] iArr2 = this.f15229z0;
            int i17 = iArr2[0];
            int i18 = iArr2[1];
            i15 = i10 - i17;
            i16 = i11 - i18;
            i14 = i18;
            i13 = i17;
        } else {
            i13 = 0;
            i14 = 0;
            i15 = 0;
            i16 = 0;
        }
        if (!this.f15218u.isEmpty()) {
            invalidate();
        }
        int[] iArr3 = this.f15229z0;
        iArr3[0] = 0;
        iArr3[1] = 0;
        m16671G(i13, i14, i15, i16, this.f15225x0, i12, iArr3);
        int[] iArr4 = this.f15229z0;
        int i19 = iArr4[0];
        int i20 = i15 - i19;
        int i21 = iArr4[1];
        int i22 = i16 - i21;
        boolean z10 = (i19 == 0 && i21 == 0) ? false : true;
        int i23 = this.f15187b0;
        int[] iArr5 = this.f15225x0;
        int i24 = iArr5[0];
        this.f15187b0 = i23 - i24;
        int i25 = this.f15189c0;
        int i26 = iArr5[1];
        this.f15189c0 = i25 - i26;
        int[] iArr6 = this.f15227y0;
        iArr6[0] = iArr6[0] + i24;
        iArr6[1] = iArr6[1] + i26;
        if (getOverScrollMode() != 2) {
            if (motionEvent != null && !AbstractC1583A.m5962a(motionEvent, 8194)) {
                m16630Q0(motionEvent.getX(), i20, motionEvent.getY(), i22);
            }
            m16735t(i10, i11);
        }
        if (i13 != 0 || i14 != 0) {
            m16675I(i13, i14);
        }
        if (!awakenScrollBars()) {
            invalidate();
        }
        return (!z10 && i13 == 0 && i14 == 0) ? false : true;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public View focusSearch(View view, int i10) {
        View viewMo16513N0;
        boolean z10;
        View viewM16921U0 = this.f15214s.m16921U0(view, i10);
        if (viewM16921U0 != null) {
            return viewM16921U0;
        }
        boolean z11 = (this.f15212r == null || this.f15214s == null || m16736t0() || this.f15161D) ? false : true;
        FocusFinder focusFinder = FocusFinder.getInstance();
        if (z11 && (i10 == 2 || i10 == 1)) {
            if (this.f15214s.mo16597q()) {
                int i11 = i10 == 2 ? 130 : 33;
                z10 = focusFinder.findNextFocus(this, view, i11) == null;
                if (f15151L0) {
                    i10 = i11;
                }
            } else {
                z10 = false;
            }
            if (!z10 && this.f15214s.mo16595p()) {
                int i12 = (this.f15214s.m16931d0() == 1) ^ (i10 == 2) ? 66 : 17;
                boolean z12 = focusFinder.findNextFocus(this, view, i12) == null;
                if (f15151L0) {
                    i10 = i12;
                }
                z10 = z12;
            }
            if (z10) {
                m16738u();
                if (m16688R(view) == null) {
                    return null;
                }
                m16729q1();
                this.f15214s.mo16513N0(view, i10, this.f15186b, this.f15205n0);
                m16734s1(false);
            }
            viewMo16513N0 = focusFinder.findNextFocus(this, view, i10);
        } else {
            View viewFindNextFocus = focusFinder.findNextFocus(this, view, i10);
            if (viewFindNextFocus == null && z11) {
                m16738u();
                if (m16688R(view) == null) {
                    return null;
                }
                m16729q1();
                viewMo16513N0 = this.f15214s.mo16513N0(view, i10, this.f15186b, this.f15205n0);
                m16734s1(false);
            } else {
                viewMo16513N0 = viewFindNextFocus;
            }
        }
        if (viewMo16513N0 == null || viewMo16513N0.hasFocusable()) {
            return m16658u0(view, viewMo16513N0, i10) ? viewMo16513N0 : super.focusSearch(view, i10);
        }
        if (getFocusedChild() == null) {
            return super.focusSearch(view, i10);
        }
        m16637a1(viewMo16513N0, null);
        return view;
    }

    /* JADX INFO: renamed from: g1 */
    void m16708g1(int i10, int i11, int[] iArr) {
        m16729q1();
        m16672G0();
        AbstractC0909n.m3462a("RV Scroll");
        m16687Q(this.f15205n0);
        int iMo16506A1 = i10 != 0 ? this.f15214s.mo16506A1(i10, this.f15186b, this.f15205n0) : 0;
        int iMo16507C1 = i11 != 0 ? this.f15214s.mo16507C1(i11, this.f15186b, this.f15205n0) : 0;
        AbstractC0909n.m3463b();
        m16699Z0();
        m16674H0();
        m16734s1(false);
        if (iArr != null) {
            iArr[0] = iMo16506A1;
            iArr[1] = iMo16507C1;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateDefaultLayoutParams() {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            return abstractC3833p.mo16510I();
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m16685P());
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            return abstractC3833p.mo16511J(getContext(), attributeSet);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m16685P());
    }

    @Override // android.view.ViewGroup, android.view.View
    public CharSequence getAccessibilityClassName() {
        return "androidx.recyclerview.widget.RecyclerView";
    }

    public AbstractC3825h getAdapter() {
        return this.f15212r;
    }

    @Override // android.view.View
    public int getBaseline() {
        AbstractC3833p abstractC3833p = this.f15214s;
        return abstractC3833p != null ? abstractC3833p.m16906L() : super.getBaseline();
    }

    @Override // android.view.ViewGroup
    protected int getChildDrawingOrder(int i10, int i11) {
        return super.getChildDrawingOrder(i10, i11);
    }

    @Override // android.view.ViewGroup
    public boolean getClipToPadding() {
        return this.f15198i;
    }

    public C3860k getCompatAccessibilityDelegate() {
        return this.f15219u0;
    }

    public C3829l getEdgeEffectFactory() {
        return this.f15174N;
    }

    public AbstractC3830m getItemAnimator() {
        return this.f15179S;
    }

    public int getItemDecorationCount() {
        return this.f15218u.size();
    }

    public AbstractC3833p getLayoutManager() {
        return this.f15214s;
    }

    public int getMaxFlingVelocity() {
        return this.f15196g0;
    }

    public int getMinFlingVelocity() {
        return this.f15195f0;
    }

    long getNanoTime() {
        if (f15150K0) {
            return System.nanoTime();
        }
        return 0L;
    }

    public AbstractC3835r getOnFlingListener() {
        return this.f15193e0;
    }

    public boolean getPreserveFocusAfterLayout() {
        return this.f15200j0;
    }

    public C3838u getRecycledViewPool() {
        return this.f15186b.m17029i();
    }

    public int getScrollState() {
        return this.f15180T;
    }

    /* JADX INFO: renamed from: h */
    public void m16709h(AbstractC3832o abstractC3832o) {
        m16711i(abstractC3832o, -1);
    }

    /* JADX INFO: renamed from: h1 */
    public void m16710h1(int i10) {
        if (this.f15161D) {
            return;
        }
        m16739u1();
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot scroll to position a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC3833p.mo16570B1(i10);
            awakenScrollBars();
        }
    }

    @Override // android.view.View
    public boolean hasNestedScrollingParent() {
        return getScrollingChildHelper().m5974j();
    }

    /* JADX INFO: renamed from: i */
    public void m16711i(AbstractC3832o abstractC3832o, int i10) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.mo16593l("Cannot add item decoration during a scroll  or layout");
        }
        if (this.f15218u.isEmpty()) {
            setWillNotDraw(false);
        }
        if (i10 < 0) {
            this.f15218u.add(abstractC3832o);
        } else {
            this.f15218u.add(i10, abstractC3832o);
        }
        m16742w0();
        requestLayout();
    }

    @Override // android.view.View
    public boolean isAttachedToWindow() {
        return this.f15224x;
    }

    @Override // android.view.ViewGroup
    public final boolean isLayoutSuppressed() {
        return this.f15161D;
    }

    @Override // android.view.View
    public boolean isNestedScrollingEnabled() {
        return getScrollingChildHelper().m5976l();
    }

    /* JADX INFO: renamed from: j */
    public void m16712j(InterfaceC3836s interfaceC3836s) {
        this.f15220v.add(interfaceC3836s);
    }

    /* JADX INFO: renamed from: j0 */
    Rect m16713j0(View view) {
        C3834q c3834q = (C3834q) view.getLayoutParams();
        if (!c3834q.f15324c) {
            return c3834q.f15323b;
        }
        if (this.f15205n0.m16752e() && (c3834q.m16985b() || c3834q.m16987d())) {
            return c3834q.f15323b;
        }
        Rect rect = c3834q.f15323b;
        rect.set(0, 0, 0, 0);
        int size = this.f15218u.size();
        for (int i10 = 0; i10 < size; i10++) {
            this.f15206o.set(0, 0, 0, 0);
            ((AbstractC3832o) this.f15218u.get(i10)).m16871e(this.f15206o, view, this, this.f15205n0);
            int i11 = rect.left;
            Rect rect2 = this.f15206o;
            rect.left = i11 + rect2.left;
            rect.top += rect2.top;
            rect.right += rect2.right;
            rect.bottom += rect2.bottom;
        }
        c3834q.f15324c = false;
        return rect;
    }

    /* JADX INFO: renamed from: j1 */
    boolean m16714j1(AbstractC3817D abstractC3817D, int i10) {
        if (!m16736t0()) {
            AbstractC1618W.m6120q0(abstractC3817D.f15255a, i10);
            return true;
        }
        abstractC3817D.f15271q = i10;
        this.f15156A0.add(abstractC3817D);
        return false;
    }

    /* JADX INFO: renamed from: k */
    public void m16715k(AbstractC3837t abstractC3837t) {
        if (this.f15209p0 == null) {
            this.f15209p0 = new ArrayList();
        }
        this.f15209p0.add(abstractC3837t);
    }

    /* JADX INFO: renamed from: k1 */
    boolean m16716k1(AccessibilityEvent accessibilityEvent) {
        if (!m16736t0()) {
            return false;
        }
        int iM6833a = accessibilityEvent != null ? AbstractC1752b.m6833a(accessibilityEvent) : 0;
        this.f15165F |= iM6833a != 0 ? iM6833a : 0;
        return true;
    }

    /* JADX INFO: renamed from: l */
    void m16717l(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar, AbstractC3830m.b bVar2) {
        abstractC3817D.m16768G(false);
        if (this.f15179S.mo16846a(abstractC3817D, bVar, bVar2)) {
            m16682M0();
        }
    }

    /* JADX INFO: renamed from: l0 */
    public boolean m16718l0() {
        return !this.f15155A || this.f15170J || this.f15190d.m17196p();
    }

    /* JADX INFO: renamed from: l1 */
    public void m16719l1(int i10, int i11) {
        m16720m1(i10, i11, null);
    }

    /* JADX INFO: renamed from: m1 */
    public void m16720m1(int i10, int i11, Interpolator interpolator) {
        m16723n1(i10, i11, interpolator, Integer.MIN_VALUE);
    }

    /* JADX INFO: renamed from: n */
    void m16721n(AbstractC3817D abstractC3817D, AbstractC3830m.b bVar, AbstractC3830m.b bVar2) {
        m16646g(abstractC3817D);
        abstractC3817D.m16768G(false);
        if (this.f15179S.mo16848c(abstractC3817D, bVar, bVar2)) {
            m16682M0();
        }
    }

    /* JADX INFO: renamed from: n0 */
    void m16722n0() {
        this.f15190d = new C3850a(new C3823f());
    }

    /* JADX INFO: renamed from: n1 */
    public void m16723n1(int i10, int i11, Interpolator interpolator, int i12) {
        m16725o1(i10, i11, interpolator, i12, false);
    }

    /* JADX INFO: renamed from: o */
    void m16724o(String str) {
        if (m16736t0()) {
            if (str != null) {
                throw new IllegalStateException(str);
            }
            throw new IllegalStateException("Cannot call this method while RecyclerView is computing a layout or scrolling" + m16685P());
        }
        if (this.f15173M > 0) {
            Log.w("RecyclerView", "Cannot call this method in a scroll callback. Scroll callbacks mightbe run during a measure & layout pass where you cannot change theRecyclerView data. Any method call that might change the structureof the RecyclerView or the adapter contents should be postponed tothe next frame.", new IllegalStateException("" + m16685P()));
        }
    }

    /* JADX INFO: renamed from: o1 */
    void m16725o1(int i10, int i11, Interpolator interpolator, int i12, boolean z10) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15161D) {
            return;
        }
        if (!abstractC3833p.mo16595p()) {
            i10 = 0;
        }
        if (!this.f15214s.mo16597q()) {
            i11 = 0;
        }
        if (i10 == 0 && i11 == 0) {
            return;
        }
        if (i12 != Integer.MIN_VALUE && i12 <= 0) {
            scrollBy(i10, i11);
            return;
        }
        if (z10) {
            int i13 = i10 != 0 ? 1 : 0;
            if (i11 != 0) {
                i13 |= 2;
            }
            m16731r1(i13, 1);
        }
        this.f15201k0.m16759e(i10, i11, i12, interpolator);
    }

    /* JADX WARN: Code duplicated, block: B:21:0x004e  */
    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        float refreshRate;
        super.onAttachedToWindow();
        this.f15172L = 0;
        this.f15224x = true;
        this.f15155A = this.f15155A && !isLayoutRequested();
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.m16891E(this);
        }
        this.f15217t0 = false;
        if (f15150K0) {
            ThreadLocal threadLocal = RunnableC3854e.f15517e;
            RunnableC3854e runnableC3854e = (RunnableC3854e) threadLocal.get();
            this.f15202l0 = runnableC3854e;
            if (runnableC3854e == null) {
                this.f15202l0 = new RunnableC3854e();
                Display displayM6119q = AbstractC1618W.m6119q(this);
                if (isInEditMode() || displayM6119q == null) {
                    refreshRate = 60.0f;
                } else {
                    refreshRate = displayM6119q.getRefreshRate();
                    if (refreshRate < 30.0f) {
                        refreshRate = 60.0f;
                    }
                }
                RunnableC3854e runnableC3854e2 = this.f15202l0;
                runnableC3854e2.f15521c = (long) (1.0E9f / refreshRate);
                threadLocal.set(runnableC3854e2);
            }
            this.f15202l0.m17270a(this);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        RunnableC3854e runnableC3854e;
        super.onDetachedFromWindow();
        AbstractC3830m abstractC3830m = this.f15179S;
        if (abstractC3830m != null) {
            abstractC3830m.mo16855k();
        }
        m16739u1();
        this.f15224x = false;
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            abstractC3833p.m16894F(this, this.f15186b);
        }
        this.f15156A0.clear();
        removeCallbacks(this.f15158B0);
        this.f15194f.m17374j();
        if (!f15150K0 || (runnableC3854e = this.f15202l0) == null) {
            return;
        }
        runnableC3854e.m17273j(this);
        this.f15202l0 = null;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int size = this.f15218u.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((AbstractC3832o) this.f15218u.get(i10)).mo16873g(canvas, this, this.f15205n0);
        }
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0062  */
    @Override // android.view.View
    public boolean onGenericMotionEvent(MotionEvent motionEvent) {
        float f10;
        float axisValue;
        if (this.f15214s != null && !this.f15161D && motionEvent.getAction() == 8) {
            if ((motionEvent.getSource() & 2) != 0) {
                f10 = this.f15214s.mo16597q() ? -motionEvent.getAxisValue(9) : 0.0f;
                axisValue = this.f15214s.mo16595p() ? motionEvent.getAxisValue(10) : 0.0f;
            } else if ((motionEvent.getSource() & 4194304) != 0) {
                float axisValue2 = motionEvent.getAxisValue(26);
                if (this.f15214s.mo16597q()) {
                    f10 = -axisValue2;
                } else if (this.f15214s.mo16595p()) {
                    axisValue = axisValue2;
                    f10 = 0.0f;
                } else {
                    f10 = 0.0f;
                    axisValue = 0.0f;
                }
            } else {
                f10 = 0.0f;
                axisValue = 0.0f;
            }
            if (f10 != 0.0f || axisValue != 0.0f) {
                m16662y0((int) (axisValue * this.f15197h0), (int) (f10 * this.f15199i0), motionEvent, 1);
            }
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f15161D) {
            return false;
        }
        this.f15222w = null;
        if (m16632T(motionEvent)) {
            m16656q();
            return true;
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            return false;
        }
        boolean zMo16595p = abstractC3833p.mo16595p();
        boolean zMo16597q = this.f15214s.mo16597q();
        if (this.f15182V == null) {
            this.f15182V = VelocityTracker.obtain();
        }
        this.f15182V.addMovement(motionEvent);
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            if (this.f15163E) {
                this.f15163E = false;
            }
            this.f15181U = motionEvent.getPointerId(0);
            int x10 = (int) (motionEvent.getX() + 0.5f);
            this.f15187b0 = x10;
            this.f15183W = x10;
            int y10 = (int) (motionEvent.getY() + 0.5f);
            this.f15189c0 = y10;
            this.f15185a0 = y10;
            if (this.f15180T == 2) {
                getParent().requestDisallowInterceptTouchEvent(true);
                setScrollState(1);
                m16737t1(1);
            }
            int[] iArr = this.f15227y0;
            iArr[1] = 0;
            iArr[0] = 0;
            int i10 = zMo16595p;
            if (zMo16597q) {
                i10 = (zMo16595p ? 1 : 0) | 2;
            }
            m16731r1(i10, 0);
        } else if (actionMasked == 1) {
            this.f15182V.clear();
            m16737t1(0);
        } else if (actionMasked == 2) {
            int iFindPointerIndex = motionEvent.findPointerIndex(this.f15181U);
            if (iFindPointerIndex < 0) {
                Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15181U + " not found. Did any MotionEvents get skipped?");
                return false;
            }
            int x11 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
            int y11 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
            if (this.f15180T != 1) {
                int i11 = x11 - this.f15183W;
                int i12 = y11 - this.f15185a0;
                if (!zMo16595p || Math.abs(i11) <= this.f15191d0) {
                    z10 = false;
                } else {
                    this.f15187b0 = x11;
                    z10 = true;
                }
                if (zMo16597q && Math.abs(i12) > this.f15191d0) {
                    this.f15189c0 = y11;
                    z10 = true;
                }
                if (z10) {
                    setScrollState(1);
                }
            }
        } else if (actionMasked == 3) {
            m16656q();
        } else if (actionMasked == 5) {
            this.f15181U = motionEvent.getPointerId(actionIndex);
            int x12 = (int) (motionEvent.getX(actionIndex) + 0.5f);
            this.f15187b0 = x12;
            this.f15183W = x12;
            int y12 = (int) (motionEvent.getY(actionIndex) + 0.5f);
            this.f15189c0 = y12;
            this.f15185a0 = y12;
        } else if (actionMasked == 6) {
            m16626J0(motionEvent);
        }
        return this.f15180T == 1;
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onLayout(boolean z10, int i10, int i11, int i12, int i13) {
        AbstractC0909n.m3462a("RV OnLayout");
        m16664B();
        AbstractC0909n.m3463b();
        this.f15155A = true;
    }

    @Override // android.view.View
    protected void onMeasure(int i10, int i11) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            m16741w(i10, i11);
            return;
        }
        boolean z10 = false;
        if (abstractC3833p.mo16603w0()) {
            int mode = View.MeasureSpec.getMode(i10);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f15214s.m16932d1(this.f15186b, this.f15205n0, i10, i11);
            if (mode == 1073741824 && mode2 == 1073741824) {
                z10 = true;
            }
            this.f15160C0 = z10;
            if (z10 || this.f15212r == null) {
                return;
            }
            if (this.f15205n0.f15234e == 1) {
                m16623C();
            }
            this.f15214s.m16893E1(i10, i11);
            this.f15205n0.f15239j = true;
            m16624D();
            this.f15214s.m16900H1(i10, i11);
            if (this.f15214s.mo16575K1()) {
                this.f15214s.m16893E1(View.MeasureSpec.makeMeasureSpec(getMeasuredWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(getMeasuredHeight(), 1073741824));
                this.f15205n0.f15239j = true;
                m16624D();
                this.f15214s.m16900H1(i10, i11);
            }
            this.f15162D0 = getMeasuredWidth();
            this.f15164E0 = getMeasuredHeight();
            return;
        }
        if (this.f15226y) {
            this.f15214s.m16932d1(this.f15186b, this.f15205n0, i10, i11);
            return;
        }
        if (this.f15167G) {
            m16729q1();
            m16672G0();
            m16629O0();
            m16674H0();
            C3814A c3814a = this.f15205n0;
            if (c3814a.f15241l) {
                c3814a.f15237h = true;
            } else {
                this.f15190d.m17191j();
                this.f15205n0.f15237h = false;
            }
            this.f15167G = false;
            m16734s1(false);
        } else if (this.f15205n0.f15241l) {
            setMeasuredDimension(getMeasuredWidth(), getMeasuredHeight());
            return;
        }
        AbstractC3825h abstractC3825h = this.f15212r;
        if (abstractC3825h != null) {
            this.f15205n0.f15235f = abstractC3825h.mo16826d();
        } else {
            this.f15205n0.f15235f = 0;
        }
        m16729q1();
        this.f15214s.m16932d1(this.f15186b, this.f15205n0, i10, i11);
        m16734s1(false);
        this.f15205n0.f15237h = false;
    }

    @Override // android.view.ViewGroup
    protected boolean onRequestFocusInDescendants(int i10, Rect rect) {
        if (m16736t0()) {
            return false;
        }
        return super.onRequestFocusInDescendants(i10, rect);
    }

    @Override // android.view.View
    protected void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof C3842y)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        C3842y c3842y = (C3842y) parcelable;
        this.f15188c = c3842y;
        super.onRestoreInstanceState(c3842y.m8120a());
        requestLayout();
    }

    @Override // android.view.View
    protected Parcelable onSaveInstanceState() {
        C3842y c3842y = new C3842y(super.onSaveInstanceState());
        C3842y c3842y2 = this.f15188c;
        if (c3842y2 != null) {
            c3842y.m17045b(c3842y2);
            return c3842y;
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            c3842y.f15341c = abstractC3833p.mo16592h1();
            return c3842y;
        }
        c3842y.f15341c = null;
        return c3842y;
    }

    @Override // android.view.View
    protected void onSizeChanged(int i10, int i11, int i12, int i13) {
        super.onSizeChanged(i10, i11, i12, i13);
        if (i10 == i12 && i11 == i13) {
            return;
        }
        m16730r0();
    }

    /* JADX WARN: Code duplicated, block: B:47:0x00df A[PHI: r1
  0x00df: PHI (r1v44 int) = (r1v25 int), (r1v48 int) binds: [B:41:0x00c8, B:45:0x00db] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Multi-variable type inference failed */
    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        boolean z10;
        if (this.f15161D || this.f15163E) {
            return false;
        }
        if (m16627K(motionEvent)) {
            m16656q();
            return true;
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            return false;
        }
        boolean zMo16595p = abstractC3833p.mo16595p();
        boolean zMo16597q = this.f15214s.mo16597q();
        if (this.f15182V == null) {
            this.f15182V = VelocityTracker.obtain();
        }
        int actionMasked = motionEvent.getActionMasked();
        int actionIndex = motionEvent.getActionIndex();
        if (actionMasked == 0) {
            int[] iArr = this.f15227y0;
            iArr[1] = 0;
            iArr[0] = 0;
        }
        MotionEvent motionEventObtain = MotionEvent.obtain(motionEvent);
        int[] iArr2 = this.f15227y0;
        motionEventObtain.offsetLocation(iArr2[0], iArr2[1]);
        if (actionMasked != 0) {
            if (actionMasked == 1) {
                this.f15182V.addMovement(motionEventObtain);
                this.f15182V.computeCurrentVelocity(1000, this.f15196g0);
                float f10 = zMo16595p ? -this.f15182V.getXVelocity(this.f15181U) : 0.0f;
                float f11 = zMo16597q ? -this.f15182V.getYVelocity(this.f15181U) : 0.0f;
                if ((f10 == 0.0f && f11 == 0.0f) || !m16701a0((int) f10, (int) f11)) {
                    setScrollState(0);
                }
                m16640c1();
            } else if (actionMasked == 2) {
                int iFindPointerIndex = motionEvent.findPointerIndex(this.f15181U);
                if (iFindPointerIndex < 0) {
                    Log.e("RecyclerView", "Error processing scroll; pointer index for id " + this.f15181U + " not found. Did any MotionEvents get skipped?");
                    return false;
                }
                int x10 = (int) (motionEvent.getX(iFindPointerIndex) + 0.5f);
                int y10 = (int) (motionEvent.getY(iFindPointerIndex) + 0.5f);
                int iMax = this.f15187b0 - x10;
                int iMax2 = this.f15189c0 - y10;
                if (this.f15180T != 1) {
                    if (zMo16595p) {
                        iMax = iMax > 0 ? Math.max(0, iMax - this.f15191d0) : Math.min(0, iMax + this.f15191d0);
                        if (iMax != 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                    } else {
                        z10 = false;
                    }
                    if (zMo16597q) {
                        iMax2 = iMax2 > 0 ? Math.max(0, iMax2 - this.f15191d0) : Math.min(0, iMax2 + this.f15191d0);
                        if (iMax2 != 0) {
                            z10 = true;
                        }
                    }
                    if (z10) {
                        setScrollState(1);
                    }
                }
                int i10 = iMax;
                int i11 = iMax2;
                if (this.f15180T == 1) {
                    int[] iArr3 = this.f15229z0;
                    iArr3[0] = 0;
                    iArr3[1] = 0;
                    if (m16669F(zMo16595p ? i10 : 0, zMo16597q ? i11 : 0, iArr3, this.f15225x0, 0)) {
                        int[] iArr4 = this.f15229z0;
                        i10 -= iArr4[0];
                        i11 -= iArr4[1];
                        int[] iArr5 = this.f15227y0;
                        int i12 = iArr5[0];
                        int[] iArr6 = this.f15225x0;
                        iArr5[0] = i12 + iArr6[0];
                        iArr5[1] = iArr5[1] + iArr6[1];
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    int[] iArr7 = this.f15225x0;
                    this.f15187b0 = x10 - iArr7[0];
                    this.f15189c0 = y10 - iArr7[1];
                    if (m16707f1(zMo16595p ? i10 : 0, zMo16597q ? i11 : 0, motionEvent, 0)) {
                        getParent().requestDisallowInterceptTouchEvent(true);
                    }
                    RunnableC3854e runnableC3854e = this.f15202l0;
                    if (runnableC3854e != null && (i10 != 0 || i11 != 0)) {
                        runnableC3854e.m17271f(this, i10, i11);
                    }
                }
            } else if (actionMasked == 3) {
                m16656q();
            } else if (actionMasked == 5) {
                this.f15181U = motionEvent.getPointerId(actionIndex);
                int x11 = (int) (motionEvent.getX(actionIndex) + 0.5f);
                this.f15187b0 = x11;
                this.f15183W = x11;
                int y11 = (int) (motionEvent.getY(actionIndex) + 0.5f);
                this.f15189c0 = y11;
                this.f15185a0 = y11;
            } else if (actionMasked == 6) {
                m16626J0(motionEvent);
            }
            motionEventObtain.recycle();
            return true;
        }
        this.f15181U = motionEvent.getPointerId(0);
        int x12 = (int) (motionEvent.getX() + 0.5f);
        this.f15187b0 = x12;
        this.f15183W = x12;
        int y12 = (int) (motionEvent.getY() + 0.5f);
        this.f15189c0 = y12;
        this.f15185a0 = y12;
        int i13 = zMo16595p;
        if (zMo16597q) {
            i13 = (zMo16595p ? 1 : 0) | 2;
        }
        m16731r1(i13, 0);
        this.f15182V.addMovement(motionEventObtain);
        motionEventObtain.recycle();
        return true;
    }

    /* JADX INFO: renamed from: p */
    boolean m16726p(AbstractC3817D abstractC3817D) {
        AbstractC3830m abstractC3830m = this.f15179S;
        return abstractC3830m == null || abstractC3830m.mo16851g(abstractC3817D, abstractC3817D.m16787o());
    }

    /* JADX INFO: renamed from: p1 */
    public void m16727p1(int i10) {
        if (this.f15161D) {
            return;
        }
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot smooth scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
        } else {
            abstractC3833p.mo16577M1(this, this.f15205n0, i10);
        }
    }

    /* JADX INFO: renamed from: q0 */
    void m16728q0(StateListDrawable stateListDrawable, Drawable drawable, StateListDrawable stateListDrawable2, Drawable drawable2) {
        if (stateListDrawable != null && drawable != null && stateListDrawable2 != null && drawable2 != null) {
            Resources resources = getContext().getResources();
            new C3853d(this, stateListDrawable, drawable, stateListDrawable2, drawable2, resources.getDimensionPixelSize(AbstractC8573b.f32347a), resources.getDimensionPixelSize(AbstractC8573b.f32349c), resources.getDimensionPixelOffset(AbstractC8573b.f32348b));
        } else {
            throw new IllegalArgumentException("Trying to set fast scroller without both required drawables." + m16685P());
        }
    }

    /* JADX INFO: renamed from: q1 */
    void m16729q1() {
        int i10 = this.f15157B + 1;
        this.f15157B = i10;
        if (i10 != 1 || this.f15161D) {
            return;
        }
        this.f15159C = false;
    }

    /* JADX INFO: renamed from: r0 */
    void m16730r0() {
        this.f15178R = null;
        this.f15176P = null;
        this.f15177Q = null;
        this.f15175O = null;
    }

    /* JADX INFO: renamed from: r1 */
    public boolean m16731r1(int i10, int i11) {
        return getScrollingChildHelper().m5979p(i10, i11);
    }

    @Override // android.view.ViewGroup
    protected void removeDetachedView(View view, boolean z10) {
        AbstractC3817D abstractC3817DM16645f0 = m16645f0(view);
        if (abstractC3817DM16645f0 != null) {
            if (abstractC3817DM16645f0.m16796x()) {
                abstractC3817DM16645f0.m16779f();
            } else if (!abstractC3817DM16645f0.m16771J()) {
                throw new IllegalArgumentException("Called removeDetachedView with a view which is not flagged as tmp detached." + abstractC3817DM16645f0 + m16685P());
            }
        }
        view.clearAnimation();
        m16746z(view);
        super.removeDetachedView(view, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestChildFocus(View view, View view2) {
        if (!this.f15214s.m16937f1(this, this.f15205n0, view, view2) && view2 != null) {
            m16637a1(view, view2);
        }
        super.requestChildFocus(view, view2);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public boolean requestChildRectangleOnScreen(View view, Rect rect, boolean z10) {
        return this.f15214s.m16972v1(this, view, rect, z10);
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public void requestDisallowInterceptTouchEvent(boolean z10) {
        int size = this.f15220v.size();
        for (int i10 = 0; i10 < size; i10++) {
            ((InterfaceC3836s) this.f15220v.get(i10)).mo16991c(z10);
        }
        super.requestDisallowInterceptTouchEvent(z10);
    }

    @Override // android.view.View, android.view.ViewParent
    public void requestLayout() {
        if (this.f15157B != 0 || this.f15161D) {
            this.f15159C = true;
        } else {
            super.requestLayout();
        }
    }

    /* JADX INFO: renamed from: s */
    void m16732s() {
        int iM17213j = this.f15192e.m17213j();
        for (int i10 = 0; i10 < iM17213j; i10++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i10));
            if (!abstractC3817DM16645f0.m16771J()) {
                abstractC3817DM16645f0.m16776c();
            }
        }
        this.f15186b.m17024d();
    }

    /* JADX INFO: renamed from: s0 */
    boolean m16733s0() {
        AccessibilityManager accessibilityManager = this.f15168H;
        return accessibilityManager != null && accessibilityManager.isEnabled();
    }

    /* JADX INFO: renamed from: s1 */
    void m16734s1(boolean z10) {
        if (this.f15157B < 1) {
            this.f15157B = 1;
        }
        if (!z10 && !this.f15161D) {
            this.f15159C = false;
        }
        if (this.f15157B == 1) {
            if (z10 && this.f15159C && !this.f15161D && this.f15214s != null && this.f15212r != null) {
                m16664B();
            }
            if (!this.f15161D) {
                this.f15159C = false;
            }
        }
        this.f15157B--;
    }

    @Override // android.view.View
    public void scrollBy(int i10, int i11) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p == null) {
            Log.e("RecyclerView", "Cannot scroll without a LayoutManager set. Call setLayoutManager with a non-null argument.");
            return;
        }
        if (this.f15161D) {
            return;
        }
        boolean zMo16595p = abstractC3833p.mo16595p();
        boolean zMo16597q = this.f15214s.mo16597q();
        if (zMo16595p || zMo16597q) {
            if (!zMo16595p) {
                i10 = 0;
            }
            if (!zMo16597q) {
                i11 = 0;
            }
            m16707f1(i10, i11, null, 0);
        }
    }

    @Override // android.view.View
    public void scrollTo(int i10, int i11) {
        Log.w("RecyclerView", "RecyclerView does not support scrolling to an absolute position. Use scrollToPosition instead");
    }

    @Override // android.view.View, android.view.accessibility.AccessibilityEventSource
    public void sendAccessibilityEventUnchecked(AccessibilityEvent accessibilityEvent) {
        if (m16716k1(accessibilityEvent)) {
            return;
        }
        super.sendAccessibilityEventUnchecked(accessibilityEvent);
    }

    public void setAccessibilityDelegateCompat(C3860k c3860k) {
        this.f15219u0 = c3860k;
        AbstractC1618W.m6104i0(this, c3860k);
    }

    public void setAdapter(AbstractC3825h abstractC3825h) {
        setLayoutFrozen(false);
        m16650i1(abstractC3825h, false, true);
        m16686P0(false);
        requestLayout();
    }

    public void setChildDrawingOrderCallback(InterfaceC3828k interfaceC3828k) {
        if (interfaceC3828k == null) {
            return;
        }
        setChildrenDrawingOrderEnabled(false);
    }

    @Override // android.view.ViewGroup
    public void setClipToPadding(boolean z10) {
        if (z10 != this.f15198i) {
            m16730r0();
        }
        this.f15198i = z10;
        super.setClipToPadding(z10);
        if (this.f15155A) {
            requestLayout();
        }
    }

    public void setEdgeEffectFactory(C3829l c3829l) {
        AbstractC1455f.m5377g(c3829l);
        this.f15174N = c3829l;
        m16730r0();
    }

    public void setHasFixedSize(boolean z10) {
        this.f15226y = z10;
    }

    public void setItemAnimator(AbstractC3830m abstractC3830m) {
        AbstractC3830m abstractC3830m2 = this.f15179S;
        if (abstractC3830m2 != null) {
            abstractC3830m2.mo16855k();
            this.f15179S.m16866v(null);
        }
        this.f15179S = abstractC3830m;
        if (abstractC3830m != null) {
            abstractC3830m.m16866v(this.f15215s0);
        }
    }

    public void setItemViewCacheSize(int i10) {
        this.f15186b.m17016G(i10);
    }

    @Deprecated
    public void setLayoutFrozen(boolean z10) {
        suppressLayout(z10);
    }

    public void setLayoutManager(AbstractC3833p abstractC3833p) {
        if (abstractC3833p == this.f15214s) {
            return;
        }
        m16739u1();
        if (this.f15214s != null) {
            AbstractC3830m abstractC3830m = this.f15179S;
            if (abstractC3830m != null) {
                abstractC3830m.mo16855k();
            }
            this.f15214s.m16958o1(this.f15186b);
            this.f15214s.m16960p1(this.f15186b);
            this.f15186b.m17023c();
            if (this.f15224x) {
                this.f15214s.m16894F(this, this.f15186b);
            }
            this.f15214s.m16902I1(null);
            this.f15214s = null;
        } else {
            this.f15186b.m17023c();
        }
        this.f15192e.m17217o();
        this.f15214s = abstractC3833p;
        if (abstractC3833p != null) {
            if (abstractC3833p.f15299b != null) {
                throw new IllegalArgumentException("LayoutManager " + abstractC3833p + " is already attached to a RecyclerView:" + abstractC3833p.f15299b.m16685P());
            }
            abstractC3833p.m16902I1(this);
            if (this.f15224x) {
                this.f15214s.m16891E(this);
            }
        }
        this.f15186b.m17019K();
        requestLayout();
    }

    @Override // android.view.ViewGroup
    @Deprecated
    public void setLayoutTransition(LayoutTransition layoutTransition) {
        if (layoutTransition != null) {
            throw new IllegalArgumentException("Providing a LayoutTransition into RecyclerView is not supported. Please use setItemAnimator() instead for animating changes to the items in this RecyclerView");
        }
        super.setLayoutTransition(null);
    }

    @Override // android.view.View
    public void setNestedScrollingEnabled(boolean z10) {
        getScrollingChildHelper().m5977m(z10);
    }

    public void setOnFlingListener(AbstractC3835r abstractC3835r) {
        this.f15193e0 = abstractC3835r;
    }

    @Deprecated
    public void setOnScrollListener(AbstractC3837t abstractC3837t) {
        this.f15207o0 = abstractC3837t;
    }

    public void setPreserveFocusAfterLayout(boolean z10) {
        this.f15200j0 = z10;
    }

    public void setRecycledViewPool(C3838u c3838u) {
        this.f15186b.m17014E(c3838u);
    }

    void setScrollState(int i10) {
        if (i10 == this.f15180T) {
            return;
        }
        this.f15180T = i10;
        if (i10 != 2) {
            m16660v1();
        }
        m16673H(i10);
    }

    public void setScrollingTouchSlop(int i10) {
        ViewConfiguration viewConfiguration = ViewConfiguration.get(getContext());
        if (i10 != 0) {
            if (i10 == 1) {
                this.f15191d0 = viewConfiguration.getScaledPagingTouchSlop();
                return;
            }
            Log.w("RecyclerView", "setScrollingTouchSlop(): bad argument constant " + i10 + "; using default value");
        }
        this.f15191d0 = viewConfiguration.getScaledTouchSlop();
    }

    public void setViewCacheExtension(AbstractC3815B abstractC3815B) {
        this.f15186b.m17015F(abstractC3815B);
    }

    @Override // android.view.View
    public boolean startNestedScroll(int i10) {
        return getScrollingChildHelper().m5978o(i10);
    }

    @Override // android.view.View
    public void stopNestedScroll() {
        getScrollingChildHelper().m5980q();
    }

    @Override // android.view.ViewGroup
    public final void suppressLayout(boolean z10) {
        if (z10 != this.f15161D) {
            m16724o("Do not suppressLayout in layout or scroll");
            if (z10) {
                long jUptimeMillis = SystemClock.uptimeMillis();
                onTouchEvent(MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0));
                this.f15161D = true;
                this.f15163E = true;
                m16739u1();
                return;
            }
            this.f15161D = false;
            if (this.f15159C && this.f15214s != null && this.f15212r != null) {
                requestLayout();
            }
            this.f15159C = false;
        }
    }

    /* JADX INFO: renamed from: t */
    void m16735t(int i10, int i11) {
        boolean zIsFinished;
        EdgeEffect edgeEffect = this.f15175O;
        if (edgeEffect == null || edgeEffect.isFinished() || i10 <= 0) {
            zIsFinished = false;
        } else {
            this.f15175O.onRelease();
            zIsFinished = this.f15175O.isFinished();
        }
        EdgeEffect edgeEffect2 = this.f15177Q;
        if (edgeEffect2 != null && !edgeEffect2.isFinished() && i10 < 0) {
            this.f15177Q.onRelease();
            zIsFinished |= this.f15177Q.isFinished();
        }
        EdgeEffect edgeEffect3 = this.f15176P;
        if (edgeEffect3 != null && !edgeEffect3.isFinished() && i11 > 0) {
            this.f15176P.onRelease();
            zIsFinished |= this.f15176P.isFinished();
        }
        EdgeEffect edgeEffect4 = this.f15178R;
        if (edgeEffect4 != null && !edgeEffect4.isFinished() && i11 < 0) {
            this.f15178R.onRelease();
            zIsFinished |= this.f15178R.isFinished();
        }
        if (zIsFinished) {
            AbstractC1618W.m6086Z(this);
        }
    }

    /* JADX INFO: renamed from: t0 */
    public boolean m16736t0() {
        return this.f15172L > 0;
    }

    /* JADX INFO: renamed from: t1 */
    public void m16737t1(int i10) {
        getScrollingChildHelper().m5981r(i10);
    }

    /* JADX INFO: renamed from: u */
    void m16738u() {
        if (!this.f15155A || this.f15170J) {
            AbstractC0909n.m3462a("RV FullInvalidate");
            m16664B();
            AbstractC0909n.m3463b();
            return;
        }
        if (this.f15190d.m17196p()) {
            if (!this.f15190d.m17195o(4) || this.f15190d.m17195o(11)) {
                if (this.f15190d.m17196p()) {
                    AbstractC0909n.m3462a("RV FullInvalidate");
                    m16664B();
                    AbstractC0909n.m3463b();
                    return;
                }
                return;
            }
            AbstractC0909n.m3462a("RV PartialInvalidate");
            m16729q1();
            m16672G0();
            this.f15190d.m17198s();
            if (!this.f15159C) {
                if (m16653m0()) {
                    m16664B();
                } else {
                    this.f15190d.m17190i();
                }
            }
            m16734s1(true);
            m16674H0();
            AbstractC0909n.m3463b();
        }
    }

    /* JADX INFO: renamed from: u1 */
    public void m16739u1() {
        setScrollState(0);
        m16660v1();
    }

    /* JADX INFO: renamed from: v0 */
    void m16740v0(int i10) {
        if (this.f15214s == null) {
            return;
        }
        setScrollState(2);
        this.f15214s.mo16570B1(i10);
        awakenScrollBars();
    }

    /* JADX INFO: renamed from: w */
    void m16741w(int i10, int i11) {
        setMeasuredDimension(AbstractC3833p.m16882s(i10, getPaddingLeft() + getPaddingRight(), AbstractC1618W.m6135y(this)), AbstractC3833p.m16882s(i11, getPaddingTop() + getPaddingBottom(), AbstractC1618W.m6133x(this)));
    }

    /* JADX INFO: renamed from: w0 */
    void m16742w0() {
        int iM17213j = this.f15192e.m17213j();
        for (int i10 = 0; i10 < iM17213j; i10++) {
            ((C3834q) this.f15192e.m17212i(i10).getLayoutParams()).f15324c = true;
        }
        this.f15186b.m17037s();
    }

    /* JADX INFO: renamed from: w1 */
    void m16743w1(int i10, int i11, Object obj) {
        int i12;
        int iM17213j = this.f15192e.m17213j();
        int i13 = i10 + i11;
        for (int i14 = 0; i14 < iM17213j; i14++) {
            View viewM17212i = this.f15192e.m17212i(i14);
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(viewM17212i);
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16771J() && (i12 = abstractC3817DM16645f0.f15257c) >= i10 && i12 < i13) {
                abstractC3817DM16645f0.m16775b(2);
                abstractC3817DM16645f0.m16774a(obj);
                ((C3834q) viewM17212i.getLayoutParams()).f15324c = true;
            }
        }
        this.f15186b.m17021M(i10, i11);
    }

    /* JADX INFO: renamed from: x0 */
    void m16744x0() {
        int iM17213j = this.f15192e.m17213j();
        for (int i10 = 0; i10 < iM17213j; i10++) {
            AbstractC3817D abstractC3817DM16645f0 = m16645f0(this.f15192e.m17212i(i10));
            if (abstractC3817DM16645f0 != null && !abstractC3817DM16645f0.m16771J()) {
                abstractC3817DM16645f0.m16775b(6);
            }
        }
        m16742w0();
        this.f15186b.m17038t();
    }

    /* JADX INFO: renamed from: y */
    void m16745y(View view) {
        int size;
        AbstractC3817D abstractC3817DM16645f0 = m16645f0(view);
        m16668E0(view);
        AbstractC3825h abstractC3825h = this.f15212r;
        if (abstractC3825h != null && abstractC3817DM16645f0 != null) {
            abstractC3825h.m16837o(abstractC3817DM16645f0);
        }
        List list = this.f15169I;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        AbstractC3267b.m12643a(this.f15169I.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: z */
    void m16746z(View view) {
        int size;
        AbstractC3817D abstractC3817DM16645f0 = m16645f0(view);
        m16670F0(view);
        AbstractC3825h abstractC3825h = this.f15212r;
        if (abstractC3825h != null && abstractC3817DM16645f0 != null) {
            abstractC3825h.m16838p(abstractC3817DM16645f0);
        }
        List list = this.f15169I;
        if (list == null || (size = list.size() - 1) < 0) {
            return;
        }
        AbstractC3267b.m12643a(this.f15169I.get(size));
        throw null;
    }

    /* JADX INFO: renamed from: z0 */
    public void m16747z0(int i10) {
        int iM17211g = this.f15192e.m17211g();
        for (int i11 = 0; i11 < iM17211g; i11++) {
            this.f15192e.m17210f(i11).offsetLeftAndRight(i10);
        }
    }

    public RecyclerView(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        this.f15184a = new C3841x();
        this.f15186b = new C3839v();
        this.f15194f = new C3865p();
        this.f15204n = new RunnableC3818a();
        this.f15206o = new Rect();
        this.f15208p = new Rect();
        this.f15210q = new RectF();
        this.f15216t = new ArrayList();
        this.f15218u = new ArrayList();
        this.f15220v = new ArrayList();
        this.f15157B = 0;
        this.f15170J = false;
        this.f15171K = false;
        this.f15172L = 0;
        this.f15173M = 0;
        this.f15174N = new C3829l();
        this.f15179S = new C3852c();
        this.f15180T = 0;
        this.f15181U = -1;
        this.f15197h0 = Float.MIN_VALUE;
        this.f15199i0 = Float.MIN_VALUE;
        this.f15200j0 = true;
        this.f15201k0 = new RunnableC3816C();
        this.f15203m0 = f15150K0 ? new RunnableC3854e.b() : null;
        this.f15205n0 = new C3814A();
        this.f15211q0 = false;
        this.f15213r0 = false;
        this.f15215s0 = new C3831n();
        this.f15217t0 = false;
        this.f15221v0 = new int[2];
        this.f15225x0 = new int[2];
        this.f15227y0 = new int[2];
        this.f15229z0 = new int[2];
        this.f15156A0 = new ArrayList();
        this.f15158B0 = new RunnableC3819b();
        this.f15162D0 = 0;
        this.f15164E0 = 0;
        this.f15166F0 = new C3821d();
        setScrollContainer(true);
        setFocusableInTouchMode(true);
        ViewConfiguration viewConfiguration = ViewConfiguration.get(context);
        this.f15191d0 = viewConfiguration.getScaledTouchSlop();
        this.f15197h0 = AbstractC1621Z.m6205e(viewConfiguration, context);
        this.f15199i0 = AbstractC1621Z.m6208h(viewConfiguration, context);
        this.f15195f0 = viewConfiguration.getScaledMinimumFlingVelocity();
        this.f15196g0 = viewConfiguration.getScaledMaximumFlingVelocity();
        setWillNotDraw(getOverScrollMode() == 2);
        this.f15179S.m16866v(this.f15215s0);
        m16722n0();
        m16655p0();
        m16654o0();
        if (AbstractC1618W.m6127u(this) == 0) {
            AbstractC1618W.m6120q0(this, 1);
        }
        this.f15168H = (AccessibilityManager) getContext().getSystemService("accessibility");
        setAccessibilityDelegateCompat(new C3860k(this));
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8574c.f32355f, i10, 0);
        AbstractC1618W.m6100g0(this, context, AbstractC8574c.f32355f, attributeSet, typedArrayObtainStyledAttributes, i10, 0);
        String string = typedArrayObtainStyledAttributes.getString(AbstractC8574c.f32364o);
        if (typedArrayObtainStyledAttributes.getInt(AbstractC8574c.f32358i, -1) == -1) {
            setDescendantFocusability(262144);
        }
        this.f15198i = typedArrayObtainStyledAttributes.getBoolean(AbstractC8574c.f32357h, true);
        boolean z10 = typedArrayObtainStyledAttributes.getBoolean(AbstractC8574c.f32359j, false);
        this.f15228z = z10;
        if (z10) {
            m16728q0((StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC8574c.f32362m), typedArrayObtainStyledAttributes.getDrawable(AbstractC8574c.f32363n), (StateListDrawable) typedArrayObtainStyledAttributes.getDrawable(AbstractC8574c.f32360k), typedArrayObtainStyledAttributes.getDrawable(AbstractC8574c.f32361l));
        }
        typedArrayObtainStyledAttributes.recycle();
        m16659v(context, string, attributeSet, i10, 0);
        int[] iArr = f15146G0;
        TypedArray typedArrayObtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, iArr, i10, 0);
        AbstractC1618W.m6100g0(this, context, iArr, attributeSet, typedArrayObtainStyledAttributes2, i10, 0);
        boolean z11 = typedArrayObtainStyledAttributes2.getBoolean(0, true);
        typedArrayObtainStyledAttributes2.recycle();
        setNestedScrollingEnabled(z11);
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3842y extends AbstractC2105a {
        public static final Parcelable.Creator<C3842y> CREATOR = new a();

        /* JADX INFO: renamed from: c */
        Parcelable f15341c;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$y$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements Parcelable.ClassLoaderCreator {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public C3842y createFromParcel(Parcel parcel) {
                return new C3842y(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public C3842y createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new C3842y(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
            public C3842y[] newArray(int i10) {
                return new C3842y[i10];
            }
        }

        C3842y(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f15341c = parcel.readParcelable(classLoader == null ? AbstractC3833p.class.getClassLoader() : classLoader);
        }

        /* JADX INFO: renamed from: b */
        void m17045b(C3842y c3842y) {
            this.f15341c = c3842y.f15341c;
        }

        @Override // p204R.AbstractC2105a, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i10) {
            super.writeToParcel(parcel, i10);
            parcel.writeParcelable(this.f15341c, 0);
        }

        C3842y(Parcelable parcelable) {
            super(parcelable);
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$q */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class C3834q extends ViewGroup.MarginLayoutParams {

        /* JADX INFO: renamed from: a */
        AbstractC3817D f15322a;

        /* JADX INFO: renamed from: b */
        final Rect f15323b;

        /* JADX INFO: renamed from: c */
        boolean f15324c;

        /* JADX INFO: renamed from: d */
        boolean f15325d;

        public C3834q(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f15323b = new Rect();
            this.f15324c = true;
            this.f15325d = false;
        }

        /* JADX INFO: renamed from: a */
        public int m16984a() {
            return this.f15322a.m16785m();
        }

        /* JADX INFO: renamed from: b */
        public boolean m16985b() {
            return this.f15322a.m16797y();
        }

        /* JADX INFO: renamed from: c */
        public boolean m16986c() {
            return this.f15322a.m16794v();
        }

        /* JADX INFO: renamed from: d */
        public boolean m16987d() {
            return this.f15322a.m16792t();
        }

        public C3834q(int i10, int i11) {
            super(i10, i11);
            this.f15323b = new Rect();
            this.f15324c = true;
            this.f15325d = false;
        }

        public C3834q(ViewGroup.MarginLayoutParams marginLayoutParams) {
            super(marginLayoutParams);
            this.f15323b = new Rect();
            this.f15324c = true;
            this.f15325d = false;
        }

        public C3834q(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f15323b = new Rect();
            this.f15324c = true;
            this.f15325d = false;
        }

        public C3834q(C3834q c3834q) {
            super((ViewGroup.LayoutParams) c3834q);
            this.f15323b = new Rect();
            this.f15324c = true;
            this.f15325d = false;
        }
    }

    @Override // android.view.ViewGroup
    protected ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        AbstractC3833p abstractC3833p = this.f15214s;
        if (abstractC3833p != null) {
            return abstractC3833p.mo16512K(layoutParams);
        }
        throw new IllegalStateException("RecyclerView has no LayoutManager" + m16685P());
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$o */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3832o {
        /* JADX INFO: renamed from: d */
        public void m16870d(Rect rect, int i10, RecyclerView recyclerView) {
            rect.set(0, 0, 0, 0);
        }

        /* JADX INFO: renamed from: e */
        public void m16871e(Rect rect, View view, RecyclerView recyclerView, C3814A c3814a) {
            m16870d(rect, ((C3834q) view.getLayoutParams()).m16984a(), recyclerView);
        }

        /* JADX INFO: renamed from: g */
        public void mo16873g(Canvas canvas, RecyclerView recyclerView, C3814A c3814a) {
            m16872f(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: i */
        public void mo16875i(Canvas canvas, RecyclerView recyclerView, C3814A c3814a) {
            m16874h(canvas, recyclerView);
        }

        /* JADX INFO: renamed from: f */
        public void m16872f(Canvas canvas, RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: h */
        public void m16874h(Canvas canvas, RecyclerView recyclerView) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3833p {

        /* JADX INFO: renamed from: a */
        C3851b f15298a;

        /* JADX INFO: renamed from: b */
        RecyclerView f15299b;

        /* JADX INFO: renamed from: c */
        private final C3864o.b f15300c;

        /* JADX INFO: renamed from: d */
        private final C3864o.b f15301d;

        /* JADX INFO: renamed from: e */
        C3864o f15302e;

        /* JADX INFO: renamed from: f */
        C3864o f15303f;

        /* JADX INFO: renamed from: g */
        AbstractC3843z f15304g;

        /* JADX INFO: renamed from: h */
        boolean f15305h;

        /* JADX INFO: renamed from: i */
        boolean f15306i;

        /* JADX INFO: renamed from: j */
        boolean f15307j;

        /* JADX INFO: renamed from: k */
        private boolean f15308k;

        /* JADX INFO: renamed from: l */
        private boolean f15309l;

        /* JADX INFO: renamed from: m */
        int f15310m;

        /* JADX INFO: renamed from: n */
        boolean f15311n;

        /* JADX INFO: renamed from: o */
        private int f15312o;

        /* JADX INFO: renamed from: p */
        private int f15313p;

        /* JADX INFO: renamed from: q */
        private int f15314q;

        /* JADX INFO: renamed from: r */
        private int f15315r;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a implements C3864o.b {
            a() {
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: a */
            public View mo16978a(int i10) {
                return AbstractC3833p.this.m16910N(i10);
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: b */
            public int mo16979b(View view) {
                return AbstractC3833p.this.m16922V(view) - ((ViewGroup.MarginLayoutParams) ((C3834q) view.getLayoutParams())).leftMargin;
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: c */
            public int mo16980c() {
                return AbstractC3833p.this.m16943i0();
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: d */
            public int mo16981d() {
                return AbstractC3833p.this.m16965s0() - AbstractC3833p.this.m16946j0();
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: e */
            public int mo16982e(View view) {
                return AbstractC3833p.this.m16925Y(view) + ((ViewGroup.MarginLayoutParams) ((C3834q) view.getLayoutParams())).rightMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class b implements C3864o.b {
            b() {
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: a */
            public View mo16978a(int i10) {
                return AbstractC3833p.this.m16910N(i10);
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: b */
            public int mo16979b(View view) {
                return AbstractC3833p.this.m16926Z(view) - ((ViewGroup.MarginLayoutParams) ((C3834q) view.getLayoutParams())).topMargin;
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: c */
            public int mo16980c() {
                return AbstractC3833p.this.m16948k0();
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: d */
            public int mo16981d() {
                return AbstractC3833p.this.m16929b0() - AbstractC3833p.this.m16941h0();
            }

            @Override // androidx.recyclerview.widget.C3864o.b
            /* JADX INFO: renamed from: e */
            public int mo16982e(View view) {
                return AbstractC3833p.this.m16919T(view) + ((ViewGroup.MarginLayoutParams) ((C3834q) view.getLayoutParams())).bottomMargin;
            }
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$c */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public interface c {
            /* JADX INFO: renamed from: a */
            void mo16983a(int i10, int i11);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$p$d */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class d {

            /* JADX INFO: renamed from: a */
            public int f15318a;

            /* JADX INFO: renamed from: b */
            public int f15319b;

            /* JADX INFO: renamed from: c */
            public boolean f15320c;

            /* JADX INFO: renamed from: d */
            public boolean f15321d;
        }

        public AbstractC3833p() {
            a aVar = new a();
            this.f15300c = aVar;
            b bVar = new b();
            this.f15301d = bVar;
            this.f15302e = new C3864o(aVar);
            this.f15303f = new C3864o(bVar);
            this.f15305h = false;
            this.f15306i = false;
            this.f15307j = false;
            this.f15308k = true;
            this.f15309l = true;
        }

        /* JADX INFO: renamed from: A0 */
        private static boolean m16876A0(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i11);
            int size = View.MeasureSpec.getSize(i11);
            if (i12 > 0 && i10 != i12) {
                return false;
            }
            if (mode == Integer.MIN_VALUE) {
                return size >= i10;
            }
            if (mode != 0) {
                return mode == 1073741824 && size == i10;
            }
            return true;
        }

        /* JADX INFO: renamed from: D */
        private void m16877D(int i10, View view) {
            this.f15298a.m17208d(i10);
        }

        /* JADX WARN: Code duplicated, block: B:10:0x001a  */
        /* JADX WARN: Code duplicated, block: B:14:0x0022  */
        /* JADX WARN: Code duplicated, block: B:5:0x0010  */
        /* JADX INFO: renamed from: P */
        public static int m16878P(int i10, int i11, int i12, int i13, boolean z10) {
            int iMax = Math.max(0, i10 - i12);
            if (z10) {
                if (i13 >= 0) {
                    i11 = 1073741824;
                } else if (i13 != -1 || (i11 != Integer.MIN_VALUE && (i11 == 0 || i11 != 1073741824))) {
                    i11 = 0;
                    i13 = 0;
                } else {
                    i13 = iMax;
                }
            } else if (i13 >= 0) {
                i11 = 1073741824;
            } else if (i13 == -1) {
                i13 = iMax;
            } else if (i13 != -2) {
                i11 = 0;
                i13 = 0;
            } else if (i11 == Integer.MIN_VALUE || i11 == 1073741824) {
                i13 = iMax;
                i11 = Integer.MIN_VALUE;
            } else {
                i13 = iMax;
                i11 = 0;
            }
            return View.MeasureSpec.makeMeasureSpec(i13, i11);
        }

        /* JADX INFO: renamed from: Q */
        private int[] m16879Q(View view, Rect rect) {
            int iM16943i0 = m16943i0();
            int iM16948k0 = m16948k0();
            int iM16965s0 = m16965s0() - m16946j0();
            int iM16929b0 = m16929b0() - m16941h0();
            int left = (view.getLeft() + rect.left) - view.getScrollX();
            int top = (view.getTop() + rect.top) - view.getScrollY();
            int iWidth = rect.width() + left;
            int iHeight = rect.height() + top;
            int i10 = left - iM16943i0;
            int iMin = Math.min(0, i10);
            int i11 = top - iM16948k0;
            int iMin2 = Math.min(0, i11);
            int i12 = iWidth - iM16965s0;
            int iMax = Math.max(0, i12);
            int iMax2 = Math.max(0, iHeight - iM16929b0);
            if (m16931d0() != 1) {
                if (iMin == 0) {
                    iMin = Math.min(i10, iMax);
                }
                iMax = iMin;
            } else if (iMax == 0) {
                iMax = Math.max(iMin, i12);
            }
            if (iMin2 == 0) {
                iMin2 = Math.min(i11, iMax2);
            }
            return new int[]{iMax, iMin2};
        }

        /* JADX INFO: renamed from: k */
        private void m16880k(View view, int i10, boolean z10) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (z10 || abstractC3817DM16645f0.m16794v()) {
                this.f15299b.f15194f.m17366b(abstractC3817DM16645f0);
            } else {
                this.f15299b.f15194f.m17379p(abstractC3817DM16645f0);
            }
            C3834q c3834q = (C3834q) view.getLayoutParams();
            if (abstractC3817DM16645f0.m16773L() || abstractC3817DM16645f0.m16795w()) {
                if (abstractC3817DM16645f0.m16795w()) {
                    abstractC3817DM16645f0.m16772K();
                } else {
                    abstractC3817DM16645f0.m16778e();
                }
                this.f15298a.m17207c(view, i10, view.getLayoutParams(), false);
            } else if (view.getParent() == this.f15299b) {
                int iM17215m = this.f15298a.m17215m(view);
                if (i10 == -1) {
                    i10 = this.f15298a.m17211g();
                }
                if (iM17215m == -1) {
                    throw new IllegalStateException("Added View has RecyclerView as parent but view is not a real child. Unfiltered index:" + this.f15299b.indexOfChild(view) + this.f15299b.m16685P());
                }
                if (iM17215m != i10) {
                    this.f15299b.f15214s.m16895F0(iM17215m, i10);
                }
            } else {
                this.f15298a.m17205a(view, i10, false);
                c3834q.f15324c = true;
                AbstractC3843z abstractC3843z = this.f15304g;
                if (abstractC3843z != null && abstractC3843z.m17056h()) {
                    this.f15304g.m17059k(view);
                }
            }
            if (c3834q.f15325d) {
                abstractC3817DM16645f0.f15255a.invalidate();
                c3834q.f15325d = false;
            }
        }

        /* JADX INFO: renamed from: m0 */
        public static d m16881m0(Context context, AttributeSet attributeSet, int i10, int i11) {
            d dVar = new d();
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8574c.f32355f, i10, i11);
            dVar.f15318a = typedArrayObtainStyledAttributes.getInt(AbstractC8574c.f32356g, 1);
            dVar.f15319b = typedArrayObtainStyledAttributes.getInt(AbstractC8574c.f32366q, 1);
            dVar.f15320c = typedArrayObtainStyledAttributes.getBoolean(AbstractC8574c.f32365p, false);
            dVar.f15321d = typedArrayObtainStyledAttributes.getBoolean(AbstractC8574c.f32367r, false);
            typedArrayObtainStyledAttributes.recycle();
            return dVar;
        }

        /* JADX INFO: renamed from: s */
        public static int m16882s(int i10, int i11, int i12) {
            int mode = View.MeasureSpec.getMode(i10);
            int size = View.MeasureSpec.getSize(i10);
            if (mode != Integer.MIN_VALUE) {
                return mode != 1073741824 ? Math.max(i11, i12) : size;
            }
            return Math.min(size, Math.max(i11, i12));
        }

        /* JADX INFO: renamed from: x0 */
        private boolean m16883x0(RecyclerView recyclerView, int i10, int i11) {
            View focusedChild = recyclerView.getFocusedChild();
            if (focusedChild == null) {
                return false;
            }
            int iM16943i0 = m16943i0();
            int iM16948k0 = m16948k0();
            int iM16965s0 = m16965s0() - m16946j0();
            int iM16929b0 = m16929b0() - m16941h0();
            Rect rect = this.f15299b.f15206o;
            mo16920U(focusedChild, rect);
            return rect.left - i10 < iM16965s0 && rect.right - i10 > iM16943i0 && rect.top - i11 < iM16929b0 && rect.bottom - i11 > iM16948k0;
        }

        /* JADX INFO: renamed from: z1 */
        private void m16884z1(C3839v c3839v, int i10, View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0.m16771J()) {
                return;
            }
            if (abstractC3817DM16645f0.m16792t() && !abstractC3817DM16645f0.m16794v() && !this.f15299b.f15212r.m16830h()) {
                m16970u1(i10);
                c3839v.m17012C(abstractC3817DM16645f0);
            } else {
                m16887C(i10);
                c3839v.m17013D(view);
                this.f15299b.f15194f.m17375k(abstractC3817DM16645f0);
            }
        }

        /* JADX INFO: renamed from: A */
        public abstract int mo16505A(C3814A c3814a);

        /* JADX INFO: renamed from: A1 */
        public abstract int mo16506A1(int i10, C3839v c3839v, C3814A c3814a);

        /* JADX INFO: renamed from: B */
        public void m16885B(C3839v c3839v) {
            for (int iM16912O = m16912O() - 1; iM16912O >= 0; iM16912O--) {
                m16884z1(c3839v, iM16912O, m16910N(iM16912O));
            }
        }

        /* JADX INFO: renamed from: B0 */
        public boolean m16886B0() {
            AbstractC3843z abstractC3843z = this.f15304g;
            return abstractC3843z != null && abstractC3843z.m17056h();
        }

        /* JADX INFO: renamed from: B1 */
        public abstract void mo16570B1(int i10);

        /* JADX INFO: renamed from: C */
        public void m16887C(int i10) {
            m16877D(i10, m16910N(i10));
        }

        /* JADX INFO: renamed from: C0 */
        public boolean m16888C0(View view, boolean z10, boolean z11) {
            boolean z12 = this.f15302e.m17358b(view, 24579) && this.f15303f.m17358b(view, 24579);
            return z10 ? z12 : !z12;
        }

        /* JADX INFO: renamed from: C1 */
        public abstract int mo16507C1(int i10, C3839v c3839v, C3814A c3814a);

        /* JADX INFO: renamed from: D0 */
        public void m16889D0(View view, int i10, int i11, int i12, int i13) {
            C3834q c3834q = (C3834q) view.getLayoutParams();
            Rect rect = c3834q.f15323b;
            view.layout(i10 + rect.left + ((ViewGroup.MarginLayoutParams) c3834q).leftMargin, i11 + rect.top + ((ViewGroup.MarginLayoutParams) c3834q).topMargin, (i12 - rect.right) - ((ViewGroup.MarginLayoutParams) c3834q).rightMargin, (i13 - rect.bottom) - ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin);
        }

        /* JADX INFO: renamed from: D1 */
        void m16890D1(RecyclerView recyclerView) {
            m16893E1(View.MeasureSpec.makeMeasureSpec(recyclerView.getWidth(), 1073741824), View.MeasureSpec.makeMeasureSpec(recyclerView.getHeight(), 1073741824));
        }

        /* JADX INFO: renamed from: E */
        void m16891E(RecyclerView recyclerView) {
            this.f15306i = true;
            mo16905K0(recyclerView);
        }

        /* JADX INFO: renamed from: E0 */
        public void mo16892E0(View view, int i10, int i11) {
            C3834q c3834q = (C3834q) view.getLayoutParams();
            Rect rectM16713j0 = this.f15299b.m16713j0(view);
            int i12 = i10 + rectM16713j0.left + rectM16713j0.right;
            int i13 = i11 + rectM16713j0.top + rectM16713j0.bottom;
            int iM16878P = m16878P(m16965s0(), m16967t0(), m16943i0() + m16946j0() + ((ViewGroup.MarginLayoutParams) c3834q).leftMargin + ((ViewGroup.MarginLayoutParams) c3834q).rightMargin + i12, ((ViewGroup.MarginLayoutParams) c3834q).width, mo16595p());
            int iM16878P2 = m16878P(m16929b0(), m16930c0(), m16948k0() + m16941h0() + ((ViewGroup.MarginLayoutParams) c3834q).topMargin + ((ViewGroup.MarginLayoutParams) c3834q).bottomMargin + i13, ((ViewGroup.MarginLayoutParams) c3834q).height, mo16597q());
            if (m16904J1(view, iM16878P, iM16878P2, c3834q)) {
                view.measure(iM16878P, iM16878P2);
            }
        }

        /* JADX INFO: renamed from: E1 */
        void m16893E1(int i10, int i11) {
            this.f15314q = View.MeasureSpec.getSize(i10);
            int mode = View.MeasureSpec.getMode(i10);
            this.f15312o = mode;
            if (mode == 0 && !RecyclerView.f15148I0) {
                this.f15314q = 0;
            }
            this.f15315r = View.MeasureSpec.getSize(i11);
            int mode2 = View.MeasureSpec.getMode(i11);
            this.f15313p = mode2;
            if (mode2 != 0 || RecyclerView.f15148I0) {
                return;
            }
            this.f15315r = 0;
        }

        /* JADX INFO: renamed from: F */
        void m16894F(RecyclerView recyclerView, C3839v c3839v) {
            this.f15306i = false;
            mo16576M0(recyclerView, c3839v);
        }

        /* JADX INFO: renamed from: F0 */
        public void m16895F0(int i10, int i11) {
            View viewM16910N = m16910N(i10);
            if (viewM16910N != null) {
                m16887C(i10);
                m16952m(viewM16910N, i11);
            } else {
                throw new IllegalArgumentException("Cannot move a child from non-existing index:" + i10 + this.f15299b.toString());
            }
        }

        /* JADX INFO: renamed from: F1 */
        public void m16896F1(int i10, int i11) {
            this.f15299b.setMeasuredDimension(i10, i11);
        }

        /* JADX INFO: renamed from: G */
        public View m16897G(View view) {
            View viewM16688R;
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView == null || (viewM16688R = recyclerView.m16688R(view)) == null || this.f15298a.m17216n(viewM16688R)) {
                return null;
            }
            return viewM16688R;
        }

        /* JADX INFO: renamed from: G0 */
        public void mo16898G0(int i10) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                recyclerView.m16747z0(i10);
            }
        }

        /* JADX INFO: renamed from: G1 */
        public void mo16509G1(Rect rect, int i10, int i11) {
            m16896F1(m16882s(i10, rect.width() + m16943i0() + m16946j0(), m16939g0()), m16882s(i11, rect.height() + m16948k0() + m16941h0(), m16936f0()));
        }

        /* JADX INFO: renamed from: H */
        public View mo16574H(int i10) {
            int iM16912O = m16912O();
            for (int i11 = 0; i11 < iM16912O; i11++) {
                View viewM16910N = m16910N(i11);
                AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(viewM16910N);
                if (abstractC3817DM16645f0 != null && abstractC3817DM16645f0.m16785m() == i10 && !abstractC3817DM16645f0.m16771J() && (this.f15299b.f15205n0.m16752e() || !abstractC3817DM16645f0.m16794v())) {
                    return viewM16910N;
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: H0 */
        public void mo16899H0(int i10) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                recyclerView.m16663A0(i10);
            }
        }

        /* JADX INFO: renamed from: H1 */
        void m16900H1(int i10, int i11) {
            int iM16912O = m16912O();
            if (iM16912O == 0) {
                this.f15299b.m16741w(i10, i11);
                return;
            }
            int i12 = Integer.MIN_VALUE;
            int i13 = Integer.MAX_VALUE;
            int i14 = Integer.MIN_VALUE;
            int i15 = Integer.MAX_VALUE;
            for (int i16 = 0; i16 < iM16912O; i16++) {
                View viewM16910N = m16910N(i16);
                Rect rect = this.f15299b.f15206o;
                mo16920U(viewM16910N, rect);
                int i17 = rect.left;
                if (i17 < i15) {
                    i15 = i17;
                }
                int i18 = rect.right;
                if (i18 > i12) {
                    i12 = i18;
                }
                int i19 = rect.top;
                if (i19 < i13) {
                    i13 = i19;
                }
                int i20 = rect.bottom;
                if (i20 > i14) {
                    i14 = i20;
                }
            }
            this.f15299b.f15206o.set(i15, i13, i12, i14);
            mo16509G1(this.f15299b.f15206o, i10, i11);
        }

        /* JADX INFO: renamed from: I */
        public abstract C3834q mo16510I();

        /* JADX INFO: renamed from: I1 */
        void m16902I1(RecyclerView recyclerView) {
            if (recyclerView == null) {
                this.f15299b = null;
                this.f15298a = null;
                this.f15314q = 0;
                this.f15315r = 0;
            } else {
                this.f15299b = recyclerView;
                this.f15298a = recyclerView.f15192e;
                this.f15314q = recyclerView.getWidth();
                this.f15315r = recyclerView.getHeight();
            }
            this.f15312o = 1073741824;
            this.f15313p = 1073741824;
        }

        /* JADX INFO: renamed from: J */
        public C3834q mo16511J(Context context, AttributeSet attributeSet) {
            return new C3834q(context, attributeSet);
        }

        /* JADX INFO: renamed from: J0 */
        public boolean m16903J0(RecyclerView recyclerView, ArrayList arrayList, int i10, int i11) {
            return false;
        }

        /* JADX INFO: renamed from: J1 */
        boolean m16904J1(View view, int i10, int i11, C3834q c3834q) {
            return (!view.isLayoutRequested() && this.f15308k && m16876A0(view.getWidth(), i10, ((ViewGroup.MarginLayoutParams) c3834q).width) && m16876A0(view.getHeight(), i11, ((ViewGroup.MarginLayoutParams) c3834q).height)) ? false : true;
        }

        /* JADX INFO: renamed from: K */
        public C3834q mo16512K(ViewGroup.LayoutParams layoutParams) {
            if (layoutParams instanceof C3834q) {
                return new C3834q((C3834q) layoutParams);
            }
            return layoutParams instanceof ViewGroup.MarginLayoutParams ? new C3834q((ViewGroup.MarginLayoutParams) layoutParams) : new C3834q(layoutParams);
        }

        /* JADX INFO: renamed from: K1 */
        boolean mo16575K1() {
            return false;
        }

        /* JADX INFO: renamed from: L */
        public int m16906L() {
            return -1;
        }

        /* JADX INFO: renamed from: L1 */
        boolean m16908L1(View view, int i10, int i11, C3834q c3834q) {
            return (this.f15308k && m16876A0(view.getMeasuredWidth(), i10, ((ViewGroup.MarginLayoutParams) c3834q).width) && m16876A0(view.getMeasuredHeight(), i11, ((ViewGroup.MarginLayoutParams) c3834q).height)) ? false : true;
        }

        /* JADX INFO: renamed from: M */
        public int m16909M(View view) {
            return ((C3834q) view.getLayoutParams()).f15323b.bottom;
        }

        /* JADX INFO: renamed from: M0 */
        public void mo16576M0(RecyclerView recyclerView, C3839v c3839v) {
            m16907L0(recyclerView);
        }

        /* JADX INFO: renamed from: M1 */
        public abstract void mo16577M1(RecyclerView recyclerView, C3814A c3814a, int i10);

        /* JADX INFO: renamed from: N */
        public View m16910N(int i10) {
            C3851b c3851b = this.f15298a;
            if (c3851b != null) {
                return c3851b.m17210f(i10);
            }
            return null;
        }

        /* JADX INFO: renamed from: N0 */
        public abstract View mo16513N0(View view, int i10, C3839v c3839v, C3814A c3814a);

        /* JADX INFO: renamed from: N1 */
        public void m16911N1(AbstractC3843z abstractC3843z) {
            AbstractC3843z abstractC3843z2 = this.f15304g;
            if (abstractC3843z2 != null && abstractC3843z != abstractC3843z2 && abstractC3843z2.m17056h()) {
                this.f15304g.m17066r();
            }
            this.f15304g = abstractC3843z;
            abstractC3843z.m17065q(this.f15299b, this);
        }

        /* JADX INFO: renamed from: O */
        public int m16912O() {
            C3851b c3851b = this.f15298a;
            if (c3851b != null) {
                return c3851b.m17211g();
            }
            return 0;
        }

        /* JADX INFO: renamed from: O0 */
        public void mo16578O0(AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f15299b;
            m16914P0(recyclerView.f15186b, recyclerView.f15205n0, accessibilityEvent);
        }

        /* JADX INFO: renamed from: O1 */
        void m16913O1() {
            AbstractC3843z abstractC3843z = this.f15304g;
            if (abstractC3843z != null) {
                abstractC3843z.m17066r();
            }
        }

        /* JADX INFO: renamed from: P0 */
        public void m16914P0(C3839v c3839v, C3814A c3814a, AccessibilityEvent accessibilityEvent) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView == null || accessibilityEvent == null) {
                return;
            }
            boolean z10 = true;
            if (!recyclerView.canScrollVertically(1) && !this.f15299b.canScrollVertically(-1) && !this.f15299b.canScrollHorizontally(-1) && !this.f15299b.canScrollHorizontally(1)) {
                z10 = false;
            }
            accessibilityEvent.setScrollable(z10);
            AbstractC3825h abstractC3825h = this.f15299b.f15212r;
            if (abstractC3825h != null) {
                accessibilityEvent.setItemCount(abstractC3825h.mo16826d());
            }
        }

        /* JADX INFO: renamed from: P1 */
        public boolean mo16514P1() {
            return false;
        }

        /* JADX INFO: renamed from: Q0 */
        void m16915Q0(C1759i c1759i) {
            RecyclerView recyclerView = this.f15299b;
            m16917R0(recyclerView.f15186b, recyclerView.f15205n0, c1759i);
        }

        /* JADX INFO: renamed from: R */
        public boolean m16916R() {
            RecyclerView recyclerView = this.f15299b;
            return recyclerView != null && recyclerView.f15198i;
        }

        /* JADX INFO: renamed from: R0 */
        public void m16917R0(C3839v c3839v, C3814A c3814a, C1759i c1759i) {
            if (this.f15299b.canScrollVertically(-1) || this.f15299b.canScrollHorizontally(-1)) {
                c1759i.m6899a(8192);
                c1759i.m6872K0(true);
            }
            if (this.f15299b.canScrollVertically(1) || this.f15299b.canScrollHorizontally(1)) {
                c1759i.m6899a(4096);
                c1759i.m6872K0(true);
            }
            c1759i.m6926r0(C1759i.f.m6960b(mo16528o0(c3839v, c3814a), mo16516S(c3839v, c3814a), m16977z0(c3839v, c3814a), m16959p0(c3839v, c3814a)));
        }

        /* JADX INFO: renamed from: S */
        public int mo16516S(C3839v c3839v, C3814A c3814a) {
            return -1;
        }

        /* JADX INFO: renamed from: S0 */
        void m16918S0(View view, C1759i c1759i) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0 == null || abstractC3817DM16645f0.m16794v() || this.f15298a.m17216n(abstractC3817DM16645f0.f15255a)) {
                return;
            }
            RecyclerView recyclerView = this.f15299b;
            mo16517T0(recyclerView.f15186b, recyclerView.f15205n0, view, c1759i);
        }

        /* JADX INFO: renamed from: T */
        public int m16919T(View view) {
            return view.getBottom() + m16909M(view);
        }

        /* JADX INFO: renamed from: U */
        public void mo16920U(View view, Rect rect) {
            RecyclerView.m16647g0(view, rect);
        }

        /* JADX INFO: renamed from: U0 */
        public View m16921U0(View view, int i10) {
            return null;
        }

        /* JADX INFO: renamed from: V */
        public int m16922V(View view) {
            return view.getLeft() - m16934e0(view);
        }

        /* JADX INFO: renamed from: W */
        public int m16923W(View view) {
            Rect rect = ((C3834q) view.getLayoutParams()).f15323b;
            return view.getMeasuredHeight() + rect.top + rect.bottom;
        }

        /* JADX INFO: renamed from: X */
        public int m16924X(View view) {
            Rect rect = ((C3834q) view.getLayoutParams()).f15323b;
            return view.getMeasuredWidth() + rect.left + rect.right;
        }

        /* JADX INFO: renamed from: Y */
        public int m16925Y(View view) {
            return view.getRight() + m16955n0(view);
        }

        /* JADX INFO: renamed from: Z */
        public int m16926Z(View view) {
            return view.getTop() - m16961q0(view);
        }

        /* JADX INFO: renamed from: a0 */
        public View m16928a0() {
            View focusedChild;
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView == null || (focusedChild = recyclerView.getFocusedChild()) == null || this.f15298a.m17216n(focusedChild)) {
                return null;
            }
            return focusedChild;
        }

        /* JADX INFO: renamed from: a1 */
        public void mo16523a1(RecyclerView recyclerView, int i10, int i11, Object obj) {
            m16927Z0(recyclerView, i10, i11);
        }

        /* JADX INFO: renamed from: b0 */
        public int m16929b0() {
            return this.f15315r;
        }

        /* JADX INFO: renamed from: b1 */
        public abstract void mo16524b1(C3839v c3839v, C3814A c3814a);

        /* JADX INFO: renamed from: c0 */
        public int m16930c0() {
            return this.f15313p;
        }

        /* JADX INFO: renamed from: d0 */
        public int m16931d0() {
            return AbstractC1618W.m6131w(this.f15299b);
        }

        /* JADX INFO: renamed from: d1 */
        public void m16932d1(C3839v c3839v, C3814A c3814a, int i10, int i11) {
            this.f15299b.m16741w(i10, i11);
        }

        /* JADX INFO: renamed from: e */
        public int m16933e() {
            RecyclerView recyclerView = this.f15299b;
            AbstractC3825h adapter = recyclerView != null ? recyclerView.getAdapter() : null;
            if (adapter != null) {
                return adapter.mo16826d();
            }
            return 0;
        }

        /* JADX INFO: renamed from: e0 */
        public int m16934e0(View view) {
            return ((C3834q) view.getLayoutParams()).f15323b.left;
        }

        /* JADX INFO: renamed from: e1 */
        public boolean m16935e1(RecyclerView recyclerView, View view, View view2) {
            return m16886B0() || recyclerView.m16736t0();
        }

        /* JADX INFO: renamed from: f0 */
        public int m16936f0() {
            return AbstractC1618W.m6133x(this.f15299b);
        }

        /* JADX INFO: renamed from: f1 */
        public boolean m16937f1(RecyclerView recyclerView, C3814A c3814a, View view, View view2) {
            return m16935e1(recyclerView, view, view2);
        }

        /* JADX INFO: renamed from: g */
        public void m16938g(View view) {
            m16940h(view, -1);
        }

        /* JADX INFO: renamed from: g0 */
        public int m16939g0() {
            return AbstractC1618W.m6135y(this.f15299b);
        }

        /* JADX INFO: renamed from: h */
        public void m16940h(View view, int i10) {
            m16880k(view, i10, true);
        }

        /* JADX INFO: renamed from: h0 */
        public int m16941h0() {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                return recyclerView.getPaddingBottom();
            }
            return 0;
        }

        /* JADX INFO: renamed from: h1 */
        public Parcelable mo16592h1() {
            return null;
        }

        /* JADX INFO: renamed from: i */
        public void m16942i(View view) {
            m16945j(view, -1);
        }

        /* JADX INFO: renamed from: i0 */
        public int m16943i0() {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                return recyclerView.getPaddingLeft();
            }
            return 0;
        }

        /* JADX INFO: renamed from: j */
        public void m16945j(View view, int i10) {
            m16880k(view, i10, false);
        }

        /* JADX INFO: renamed from: j0 */
        public int m16946j0() {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                return recyclerView.getPaddingRight();
            }
            return 0;
        }

        /* JADX INFO: renamed from: j1 */
        void m16947j1(AbstractC3843z abstractC3843z) {
            if (this.f15304g == abstractC3843z) {
                this.f15304g = null;
            }
        }

        /* JADX INFO: renamed from: k0 */
        public int m16948k0() {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                return recyclerView.getPaddingTop();
            }
            return 0;
        }

        /* JADX INFO: renamed from: k1 */
        boolean m16949k1(int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f15299b;
            return m16951l1(recyclerView.f15186b, recyclerView.f15205n0, i10, bundle);
        }

        /* JADX INFO: renamed from: l */
        public void mo16593l(String str) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                recyclerView.m16724o(str);
            }
        }

        /* JADX INFO: renamed from: l0 */
        public int m16950l0(View view) {
            return ((C3834q) view.getLayoutParams()).m16984a();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0044 A[PHI: r8
  0x0044: PHI (r8v8 int) = (r8v4 int), (r8v12 int) binds: [B:24:0x0063, B:15:0x0030] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX INFO: renamed from: l1 */
        public boolean m16951l1(C3839v c3839v, C3814A c3814a, int i10, Bundle bundle) {
            int iM16929b0;
            int iM16965s0;
            int i11;
            int i12;
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView == null) {
                return false;
            }
            if (i10 == 4096) {
                iM16929b0 = recyclerView.canScrollVertically(1) ? (m16929b0() - m16948k0()) - m16941h0() : 0;
                if (this.f15299b.canScrollHorizontally(1)) {
                    iM16965s0 = (m16965s0() - m16943i0()) - m16946j0();
                    i11 = iM16929b0;
                    i12 = iM16965s0;
                } else {
                    i11 = iM16929b0;
                    i12 = 0;
                }
            } else if (i10 != 8192) {
                i12 = 0;
                i11 = 0;
            } else {
                iM16929b0 = recyclerView.canScrollVertically(-1) ? -((m16929b0() - m16948k0()) - m16941h0()) : 0;
                if (this.f15299b.canScrollHorizontally(-1)) {
                    iM16965s0 = -((m16965s0() - m16943i0()) - m16946j0());
                    i11 = iM16929b0;
                    i12 = iM16965s0;
                } else {
                    i11 = iM16929b0;
                    i12 = 0;
                }
            }
            if (i11 == 0 && i12 == 0) {
                return false;
            }
            this.f15299b.m16725o1(i12, i11, null, Integer.MIN_VALUE, true);
            return true;
        }

        /* JADX INFO: renamed from: m */
        public void m16952m(View view, int i10) {
            m16954n(view, i10, (C3834q) view.getLayoutParams());
        }

        /* JADX INFO: renamed from: m1 */
        boolean m16953m1(View view, int i10, Bundle bundle) {
            RecyclerView recyclerView = this.f15299b;
            return m16956n1(recyclerView.f15186b, recyclerView.f15205n0, view, i10, bundle);
        }

        /* JADX INFO: renamed from: n */
        public void m16954n(View view, int i10, C3834q c3834q) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0.m16794v()) {
                this.f15299b.f15194f.m17366b(abstractC3817DM16645f0);
            } else {
                this.f15299b.f15194f.m17379p(abstractC3817DM16645f0);
            }
            this.f15298a.m17207c(view, i10, c3834q, abstractC3817DM16645f0.m16794v());
        }

        /* JADX INFO: renamed from: n0 */
        public int m16955n0(View view) {
            return ((C3834q) view.getLayoutParams()).f15323b.right;
        }

        /* JADX INFO: renamed from: n1 */
        public boolean m16956n1(C3839v c3839v, C3814A c3814a, View view, int i10, Bundle bundle) {
            return false;
        }

        /* JADX INFO: renamed from: o */
        public void m16957o(View view, Rect rect) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView == null) {
                rect.set(0, 0, 0, 0);
            } else {
                rect.set(recyclerView.m16713j0(view));
            }
        }

        /* JADX INFO: renamed from: o0 */
        public int mo16528o0(C3839v c3839v, C3814A c3814a) {
            return -1;
        }

        /* JADX INFO: renamed from: o1 */
        public void m16958o1(C3839v c3839v) {
            for (int iM16912O = m16912O() - 1; iM16912O >= 0; iM16912O--) {
                if (!RecyclerView.m16645f0(m16910N(iM16912O)).m16771J()) {
                    m16964r1(iM16912O, c3839v);
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo16595p();

        /* JADX INFO: renamed from: p0 */
        public int m16959p0(C3839v c3839v, C3814A c3814a) {
            return 0;
        }

        /* JADX INFO: renamed from: p1 */
        void m16960p1(C3839v c3839v) {
            int iM17030j = c3839v.m17030j();
            for (int i10 = iM17030j - 1; i10 >= 0; i10--) {
                View viewM17034n = c3839v.m17034n(i10);
                AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(viewM17034n);
                if (!abstractC3817DM16645f0.m16771J()) {
                    abstractC3817DM16645f0.m16768G(false);
                    if (abstractC3817DM16645f0.m16796x()) {
                        this.f15299b.removeDetachedView(viewM17034n, false);
                    }
                    AbstractC3830m abstractC3830m = this.f15299b.f15179S;
                    if (abstractC3830m != null) {
                        abstractC3830m.mo16854j(abstractC3817DM16645f0);
                    }
                    abstractC3817DM16645f0.m16768G(true);
                    c3839v.m17043y(viewM17034n);
                }
            }
            c3839v.m17025e();
            if (iM17030j > 0) {
                this.f15299b.invalidate();
            }
        }

        /* JADX INFO: renamed from: q */
        public abstract boolean mo16597q();

        /* JADX INFO: renamed from: q0 */
        public int m16961q0(View view) {
            return ((C3834q) view.getLayoutParams()).f15323b.top;
        }

        /* JADX INFO: renamed from: q1 */
        public void m16962q1(View view, C3839v c3839v) {
            m16968t1(view);
            c3839v.m17011B(view);
        }

        /* JADX INFO: renamed from: r */
        public boolean mo16529r(C3834q c3834q) {
            return c3834q != null;
        }

        /* JADX INFO: renamed from: r0 */
        public void m16963r0(View view, boolean z10, Rect rect) {
            Matrix matrix;
            if (z10) {
                Rect rect2 = ((C3834q) view.getLayoutParams()).f15323b;
                rect.set(-rect2.left, -rect2.top, view.getWidth() + rect2.right, view.getHeight() + rect2.bottom);
            } else {
                rect.set(0, 0, view.getWidth(), view.getHeight());
            }
            if (this.f15299b != null && (matrix = view.getMatrix()) != null && !matrix.isIdentity()) {
                RectF rectF = this.f15299b.f15210q;
                rectF.set(rect);
                matrix.mapRect(rectF);
                rect.set((int) Math.floor(rectF.left), (int) Math.floor(rectF.top), (int) Math.ceil(rectF.right), (int) Math.ceil(rectF.bottom));
            }
            rect.offset(view.getLeft(), view.getTop());
        }

        /* JADX INFO: renamed from: r1 */
        public void m16964r1(int i10, C3839v c3839v) {
            View viewM16910N = m16910N(i10);
            m16970u1(i10);
            c3839v.m17011B(viewM16910N);
        }

        /* JADX INFO: renamed from: s0 */
        public int m16965s0() {
            return this.f15314q;
        }

        /* JADX INFO: renamed from: s1 */
        public boolean m16966s1(Runnable runnable) {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                return recyclerView.removeCallbacks(runnable);
            }
            return false;
        }

        /* JADX INFO: renamed from: t0 */
        public int m16967t0() {
            return this.f15312o;
        }

        /* JADX INFO: renamed from: t1 */
        public void m16968t1(View view) {
            this.f15298a.m17218p(view);
        }

        /* JADX INFO: renamed from: u0 */
        boolean m16969u0() {
            int iM16912O = m16912O();
            for (int i10 = 0; i10 < iM16912O; i10++) {
                ViewGroup.LayoutParams layoutParams = m16910N(i10).getLayoutParams();
                if (layoutParams.width < 0 && layoutParams.height < 0) {
                    return true;
                }
            }
            return false;
        }

        /* JADX INFO: renamed from: u1 */
        public void m16970u1(int i10) {
            if (m16910N(i10) != null) {
                this.f15298a.m17219q(i10);
            }
        }

        /* JADX INFO: renamed from: v */
        public abstract int mo16602v(C3814A c3814a);

        /* JADX INFO: renamed from: v0 */
        public boolean m16971v0() {
            return this.f15306i;
        }

        /* JADX INFO: renamed from: v1 */
        public boolean m16972v1(RecyclerView recyclerView, View view, Rect rect, boolean z10) {
            return mo16973w1(recyclerView, view, rect, z10, false);
        }

        /* JADX INFO: renamed from: w */
        public abstract int mo16532w(C3814A c3814a);

        /* JADX INFO: renamed from: w0 */
        public abstract boolean mo16603w0();

        /* JADX INFO: renamed from: w1 */
        public boolean mo16973w1(RecyclerView recyclerView, View view, Rect rect, boolean z10, boolean z11) {
            int[] iArrM16879Q = m16879Q(view, rect);
            int i10 = iArrM16879Q[0];
            int i11 = iArrM16879Q[1];
            if ((z11 && !m16883x0(recyclerView, i10, i11)) || (i10 == 0 && i11 == 0)) {
                return false;
            }
            if (z10) {
                recyclerView.scrollBy(i10, i11);
            } else {
                recyclerView.m16719l1(i10, i11);
            }
            return true;
        }

        /* JADX INFO: renamed from: x */
        public abstract int mo16533x(C3814A c3814a);

        /* JADX INFO: renamed from: x1 */
        public void m16974x1() {
            RecyclerView recyclerView = this.f15299b;
            if (recyclerView != null) {
                recyclerView.requestLayout();
            }
        }

        /* JADX INFO: renamed from: y */
        public abstract int mo16604y(C3814A c3814a);

        /* JADX INFO: renamed from: y0 */
        public final boolean m16975y0() {
            return this.f15309l;
        }

        /* JADX INFO: renamed from: y1 */
        public void m16976y1() {
            this.f15305h = true;
        }

        /* JADX INFO: renamed from: z */
        public abstract int mo16534z(C3814A c3814a);

        /* JADX INFO: renamed from: z0 */
        public boolean m16977z0(C3839v c3839v, C3814A c3814a) {
            return false;
        }

        /* JADX INFO: renamed from: I0 */
        public void mo16901I0(AbstractC3825h abstractC3825h, AbstractC3825h abstractC3825h2) {
        }

        /* JADX INFO: renamed from: u */
        public void mo16601u(int i10, c cVar) {
        }

        /* JADX INFO: renamed from: K0 */
        public void mo16905K0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: L0 */
        public void m16907L0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: W0 */
        public void mo16519W0(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: c1 */
        public void mo16525c1(C3814A c3814a) {
        }

        /* JADX INFO: renamed from: g1 */
        public void mo16590g1(Parcelable parcelable) {
        }

        /* JADX INFO: renamed from: i1 */
        public void mo16944i1(int i10) {
        }

        /* JADX INFO: renamed from: T0 */
        public void mo16517T0(C3839v c3839v, C3814A c3814a, View view, C1759i c1759i) {
        }

        /* JADX INFO: renamed from: X0 */
        public void mo16521X0(RecyclerView recyclerView, int i10, int i11, int i12) {
        }

        /* JADX INFO: renamed from: t */
        public void mo16600t(int i10, int i11, C3814A c3814a, c cVar) {
        }

        /* JADX INFO: renamed from: V0 */
        public void mo16518V0(RecyclerView recyclerView, int i10, int i11) {
        }

        /* JADX INFO: renamed from: Y0 */
        public void mo16522Y0(RecyclerView recyclerView, int i10, int i11) {
        }

        /* JADX INFO: renamed from: Z0 */
        public void m16927Z0(RecyclerView recyclerView, int i10, int i11) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$t */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3837t {
        /* JADX INFO: renamed from: b */
        public abstract void mo16993b(RecyclerView recyclerView, int i10, int i11);

        /* JADX INFO: renamed from: a */
        public void mo16992a(RecyclerView recyclerView, int i10) {
        }
    }

    /* JADX INFO: renamed from: L0 */
    public void m16680L0(int i10, int i11) {
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3825h {

        /* JADX INFO: renamed from: a */
        private final C3826i f15280a = new C3826i();

        /* JADX INFO: renamed from: b */
        private boolean f15281b = false;

        /* JADX INFO: renamed from: c */
        private a f15282c = a.ALLOW;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$h$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public enum a {
            ALLOW,
            PREVENT_WHEN_EMPTY,
            PREVENT
        }

        /* JADX INFO: renamed from: a */
        public final void m16823a(AbstractC3817D abstractC3817D, int i10) {
            boolean z10 = abstractC3817D.f15273s == null;
            if (z10) {
                abstractC3817D.f15257c = i10;
                if (m16830h()) {
                    abstractC3817D.f15259e = mo16827e(i10);
                }
                abstractC3817D.m16767F(1, 519);
                AbstractC0909n.m3462a("RV OnBindView");
            }
            abstractC3817D.f15273s = this;
            m16833k(abstractC3817D, i10, abstractC3817D.m16787o());
            if (z10) {
                abstractC3817D.m16777d();
                ViewGroup.LayoutParams layoutParams = abstractC3817D.f15255a.getLayoutParams();
                if (layoutParams instanceof C3834q) {
                    ((C3834q) layoutParams).f15324c = true;
                }
                AbstractC0909n.m3463b();
            }
        }

        /* JADX INFO: renamed from: b */
        boolean m16824b() {
            int i10 = C3824g.f15279a[this.f15282c.ordinal()];
            return i10 != 1 && (i10 != 2 || mo16826d() > 0);
        }

        /* JADX INFO: renamed from: c */
        public final AbstractC3817D m16825c(ViewGroup viewGroup, int i10) {
            try {
                AbstractC0909n.m3462a("RV CreateView");
                AbstractC3817D abstractC3817DMo16834l = mo16834l(viewGroup, i10);
                if (abstractC3817DMo16834l.f15255a.getParent() != null) {
                    throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
                }
                abstractC3817DMo16834l.f15260f = i10;
                AbstractC0909n.m3463b();
                return abstractC3817DMo16834l;
            } catch (Throwable th) {
                AbstractC0909n.m3463b();
                throw th;
            }
        }

        /* JADX INFO: renamed from: d */
        public abstract int mo16826d();

        /* JADX INFO: renamed from: e */
        public long mo16827e(int i10) {
            return -1L;
        }

        /* JADX INFO: renamed from: f */
        public int m16828f(int i10) {
            return 0;
        }

        /* JADX INFO: renamed from: g */
        public final boolean m16829g() {
            return this.f15280a.m16843a();
        }

        /* JADX INFO: renamed from: h */
        public final boolean m16830h() {
            return this.f15281b;
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo16832j(AbstractC3817D abstractC3817D, int i10);

        /* JADX INFO: renamed from: k */
        public void m16833k(AbstractC3817D abstractC3817D, int i10, List list) {
            mo16832j(abstractC3817D, i10);
        }

        /* JADX INFO: renamed from: l */
        public abstract AbstractC3817D mo16834l(ViewGroup viewGroup, int i10);

        /* JADX INFO: renamed from: n */
        public boolean m16836n(AbstractC3817D abstractC3817D) {
            return false;
        }

        /* JADX INFO: renamed from: r */
        public void m16840r(AbstractC3827j abstractC3827j) {
            this.f15280a.registerObserver(abstractC3827j);
        }

        /* JADX INFO: renamed from: s */
        public void m16841s(boolean z10) {
            if (m16829g()) {
                throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
            }
            this.f15281b = z10;
        }

        /* JADX INFO: renamed from: t */
        public void m16842t(AbstractC3827j abstractC3827j) {
            this.f15280a.unregisterObserver(abstractC3827j);
        }

        /* JADX INFO: renamed from: i */
        public void m16831i(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: m */
        public void m16835m(RecyclerView recyclerView) {
        }

        /* JADX INFO: renamed from: o */
        public void m16837o(AbstractC3817D abstractC3817D) {
        }

        /* JADX INFO: renamed from: p */
        public void m16838p(AbstractC3817D abstractC3817D) {
        }

        /* JADX INFO: renamed from: q */
        public void m16839q(AbstractC3817D abstractC3817D) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static abstract class AbstractC3830m {

        /* JADX INFO: renamed from: a */
        private a f15287a = null;

        /* JADX INFO: renamed from: b */
        private ArrayList f15288b = new ArrayList();

        /* JADX INFO: renamed from: c */
        private long f15289c = 120;

        /* JADX INFO: renamed from: d */
        private long f15290d = 120;

        /* JADX INFO: renamed from: e */
        private long f15291e = 250;

        /* JADX INFO: renamed from: f */
        private long f15292f = 250;

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        interface a {
            /* JADX INFO: renamed from: a */
            void mo16867a(AbstractC3817D abstractC3817D);
        }

        /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$m$b */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        public static class b {

            /* JADX INFO: renamed from: a */
            public int f15293a;

            /* JADX INFO: renamed from: b */
            public int f15294b;

            /* JADX INFO: renamed from: c */
            public int f15295c;

            /* JADX INFO: renamed from: d */
            public int f15296d;

            /* JADX INFO: renamed from: a */
            public b m16868a(AbstractC3817D abstractC3817D) {
                return m16869b(abstractC3817D, 0);
            }

            /* JADX INFO: renamed from: b */
            public b m16869b(AbstractC3817D abstractC3817D, int i10) {
                View view = abstractC3817D.f15255a;
                this.f15293a = view.getLeft();
                this.f15294b = view.getTop();
                this.f15295c = view.getRight();
                this.f15296d = view.getBottom();
                return this;
            }
        }

        /* JADX INFO: renamed from: e */
        static int m16845e(AbstractC3817D abstractC3817D) {
            int i10 = abstractC3817D.f15264j;
            int i11 = i10 & 14;
            if (abstractC3817D.m16792t()) {
                return 4;
            }
            if ((i10 & 4) == 0) {
                int iM16786n = abstractC3817D.m16786n();
                int iM16782j = abstractC3817D.m16782j();
                if (iM16786n != -1 && iM16782j != -1 && iM16786n != iM16782j) {
                    return i11 | 2048;
                }
            }
            return i11;
        }

        /* JADX INFO: renamed from: a */
        public abstract boolean mo16846a(AbstractC3817D abstractC3817D, b bVar, b bVar2);

        /* JADX INFO: renamed from: b */
        public abstract boolean mo16847b(AbstractC3817D abstractC3817D, AbstractC3817D abstractC3817D2, b bVar, b bVar2);

        /* JADX INFO: renamed from: c */
        public abstract boolean mo16848c(AbstractC3817D abstractC3817D, b bVar, b bVar2);

        /* JADX INFO: renamed from: d */
        public abstract boolean mo16849d(AbstractC3817D abstractC3817D, b bVar, b bVar2);

        /* JADX INFO: renamed from: f */
        public abstract boolean mo16850f(AbstractC3817D abstractC3817D);

        /* JADX INFO: renamed from: g */
        public boolean mo16851g(AbstractC3817D abstractC3817D, List list) {
            return mo16850f(abstractC3817D);
        }

        /* JADX INFO: renamed from: h */
        public final void m16852h(AbstractC3817D abstractC3817D) {
            m16862r(abstractC3817D);
            a aVar = this.f15287a;
            if (aVar != null) {
                aVar.mo16867a(abstractC3817D);
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m16853i() {
            if (this.f15288b.size() <= 0) {
                this.f15288b.clear();
            } else {
                AbstractC3267b.m12643a(this.f15288b.get(0));
                throw null;
            }
        }

        /* JADX INFO: renamed from: j */
        public abstract void mo16854j(AbstractC3817D abstractC3817D);

        /* JADX INFO: renamed from: k */
        public abstract void mo16855k();

        /* JADX INFO: renamed from: l */
        public long m16856l() {
            return this.f15289c;
        }

        /* JADX INFO: renamed from: m */
        public long m16857m() {
            return this.f15292f;
        }

        /* JADX INFO: renamed from: n */
        public long m16858n() {
            return this.f15291e;
        }

        /* JADX INFO: renamed from: o */
        public long m16859o() {
            return this.f15290d;
        }

        /* JADX INFO: renamed from: p */
        public abstract boolean mo16860p();

        /* JADX INFO: renamed from: q */
        public b m16861q() {
            return new b();
        }

        /* JADX INFO: renamed from: s */
        public b m16863s(C3814A c3814a, AbstractC3817D abstractC3817D) {
            return m16861q().m16868a(abstractC3817D);
        }

        /* JADX INFO: renamed from: t */
        public b m16864t(C3814A c3814a, AbstractC3817D abstractC3817D, int i10, List list) {
            return m16861q().m16868a(abstractC3817D);
        }

        /* JADX INFO: renamed from: u */
        public abstract void mo16865u();

        /* JADX INFO: renamed from: v */
        void m16866v(a aVar) {
            this.f15287a = aVar;
        }

        /* JADX INFO: renamed from: r */
        public void m16862r(AbstractC3817D abstractC3817D) {
        }
    }

    /* JADX INFO: renamed from: androidx.recyclerview.widget.RecyclerView$v */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public final class C3839v {

        /* JADX INFO: renamed from: a */
        final ArrayList f15332a;

        /* JADX INFO: renamed from: b */
        ArrayList f15333b;

        /* JADX INFO: renamed from: c */
        final ArrayList f15334c;

        /* JADX INFO: renamed from: d */
        private final List f15335d;

        /* JADX INFO: renamed from: e */
        private int f15336e;

        /* JADX INFO: renamed from: f */
        int f15337f;

        /* JADX INFO: renamed from: g */
        C3838u f15338g;

        public C3839v() {
            ArrayList arrayList = new ArrayList();
            this.f15332a = arrayList;
            this.f15333b = null;
            this.f15334c = new ArrayList();
            this.f15335d = Collections.unmodifiableList(arrayList);
            this.f15336e = 2;
            this.f15337f = 2;
        }

        /* JADX INFO: renamed from: H */
        private boolean m17006H(AbstractC3817D abstractC3817D, int i10, int i11, long j10) {
            abstractC3817D.f15273s = null;
            abstractC3817D.f15272r = RecyclerView.this;
            int iM16784l = abstractC3817D.m16784l();
            long nanoTime = RecyclerView.this.getNanoTime();
            if (j10 != Long.MAX_VALUE && !this.f15338g.m17004k(iM16784l, nanoTime, j10)) {
                return false;
            }
            RecyclerView.this.f15212r.m16823a(abstractC3817D, i10);
            this.f15338g.m16998d(abstractC3817D.m16784l(), RecyclerView.this.getNanoTime() - nanoTime);
            m17007b(abstractC3817D);
            if (!RecyclerView.this.f15205n0.m16752e()) {
                return true;
            }
            abstractC3817D.f15261g = i11;
            return true;
        }

        /* JADX INFO: renamed from: b */
        private void m17007b(AbstractC3817D abstractC3817D) {
            if (RecyclerView.this.m16733s0()) {
                View view = abstractC3817D.f15255a;
                if (AbstractC1618W.m6127u(view) == 0) {
                    AbstractC1618W.m6120q0(view, 1);
                }
                C3860k c3860k = RecyclerView.this.f15219u0;
                if (c3860k == null) {
                    return;
                }
                C1622a c1622aM17329n = c3860k.m17329n();
                if (c1622aM17329n instanceof C3860k.a) {
                    ((C3860k.a) c1622aM17329n).m17332o(view);
                }
                AbstractC1618W.m6104i0(view, c1622aM17329n);
            }
        }

        /* JADX INFO: renamed from: q */
        private void m17008q(ViewGroup viewGroup, boolean z10) {
            for (int childCount = viewGroup.getChildCount() - 1; childCount >= 0; childCount--) {
                View childAt = viewGroup.getChildAt(childCount);
                if (childAt instanceof ViewGroup) {
                    m17008q((ViewGroup) childAt, true);
                }
            }
            if (z10) {
                if (viewGroup.getVisibility() == 4) {
                    viewGroup.setVisibility(0);
                    viewGroup.setVisibility(4);
                } else {
                    int visibility = viewGroup.getVisibility();
                    viewGroup.setVisibility(4);
                    viewGroup.setVisibility(visibility);
                }
            }
        }

        /* JADX INFO: renamed from: r */
        private void m17009r(AbstractC3817D abstractC3817D) {
            View view = abstractC3817D.f15255a;
            if (view instanceof ViewGroup) {
                m17008q((ViewGroup) view, false);
            }
        }

        /* JADX INFO: renamed from: A */
        void m17010A(int i10) {
            m17022a((AbstractC3817D) this.f15334c.get(i10), true);
            this.f15334c.remove(i10);
        }

        /* JADX INFO: renamed from: B */
        public void m17011B(View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (abstractC3817DM16645f0.m16796x()) {
                RecyclerView.this.removeDetachedView(view, false);
            }
            if (abstractC3817DM16645f0.m16795w()) {
                abstractC3817DM16645f0.m16772K();
            } else if (abstractC3817DM16645f0.m16773L()) {
                abstractC3817DM16645f0.m16778e();
            }
            m17012C(abstractC3817DM16645f0);
            if (RecyclerView.this.f15179S == null || abstractC3817DM16645f0.m16793u()) {
                return;
            }
            RecyclerView.this.f15179S.mo16854j(abstractC3817DM16645f0);
        }

        /* JADX INFO: renamed from: C */
        void m17012C(AbstractC3817D abstractC3817D) {
            boolean z10;
            boolean z11 = false;
            boolean z12 = true;
            if (abstractC3817D.m16795w() || abstractC3817D.f15255a.getParent() != null) {
                StringBuilder sb2 = new StringBuilder();
                sb2.append("Scrapped or attached views may not be recycled. isScrap:");
                sb2.append(abstractC3817D.m16795w());
                sb2.append(" isAttached:");
                sb2.append(abstractC3817D.f15255a.getParent() != null);
                sb2.append(RecyclerView.this.m16685P());
                throw new IllegalArgumentException(sb2.toString());
            }
            if (abstractC3817D.m16796x()) {
                throw new IllegalArgumentException("Tmp detached view should be removed from RecyclerView before it can be recycled: " + abstractC3817D + RecyclerView.this.m16685P());
            }
            if (abstractC3817D.m16771J()) {
                throw new IllegalArgumentException("Trying to recycle an ignored view holder. You should first call stopIgnoringView(view) before calling recycle." + RecyclerView.this.m16685P());
            }
            boolean zM16780h = abstractC3817D.m16780h();
            AbstractC3825h abstractC3825h = RecyclerView.this.f15212r;
            if ((abstractC3825h != null && zM16780h && abstractC3825h.m16836n(abstractC3817D)) || abstractC3817D.m16793u()) {
                if (this.f15337f <= 0 || abstractC3817D.m16788p(526)) {
                    z10 = false;
                } else {
                    int size = this.f15334c.size();
                    if (size >= this.f15337f && size > 0) {
                        m17010A(0);
                        size--;
                    }
                    if (RecyclerView.f15150K0 && size > 0 && !RecyclerView.this.f15203m0.m17277d(abstractC3817D.f15257c)) {
                        int i10 = size - 1;
                        while (i10 >= 0) {
                            if (!RecyclerView.this.f15203m0.m17277d(((AbstractC3817D) this.f15334c.get(i10)).f15257c)) {
                                break;
                            } else {
                                i10--;
                            }
                        }
                        size = i10 + 1;
                    }
                    this.f15334c.add(size, abstractC3817D);
                    z10 = true;
                }
                if (z10) {
                    z12 = false;
                } else {
                    m17022a(abstractC3817D, true);
                }
                z11 = z10;
            } else {
                z12 = false;
            }
            RecyclerView.this.f15194f.m17380q(abstractC3817D);
            if (z11 || z12 || !zM16780h) {
                return;
            }
            abstractC3817D.f15273s = null;
            abstractC3817D.f15272r = null;
        }

        /* JADX INFO: renamed from: D */
        void m17013D(View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            if (!abstractC3817DM16645f0.m16788p(12) && abstractC3817DM16645f0.m16797y() && !RecyclerView.this.m16726p(abstractC3817DM16645f0)) {
                if (this.f15333b == null) {
                    this.f15333b = new ArrayList();
                }
                abstractC3817DM16645f0.m16769H(this, true);
                this.f15333b.add(abstractC3817DM16645f0);
                return;
            }
            if (!abstractC3817DM16645f0.m16792t() || abstractC3817DM16645f0.m16794v() || RecyclerView.this.f15212r.m16830h()) {
                abstractC3817DM16645f0.m16769H(this, false);
                this.f15332a.add(abstractC3817DM16645f0);
            } else {
                throw new IllegalArgumentException("Called scrap view with an invalid view. Invalid views cannot be reused from scrap, they should rebound from recycler pool." + RecyclerView.this.m16685P());
            }
        }

        /* JADX INFO: renamed from: E */
        void m17014E(C3838u c3838u) {
            C3838u c3838u2 = this.f15338g;
            if (c3838u2 != null) {
                c3838u2.m16997c();
            }
            this.f15338g = c3838u;
            if (c3838u == null || RecyclerView.this.getAdapter() == null) {
                return;
            }
            this.f15338g.m16995a();
        }

        /* JADX INFO: renamed from: G */
        public void m17016G(int i10) {
            this.f15336e = i10;
            m17019K();
        }

        /* JADX WARN: Code duplicated, block: B:18:0x0037 A[DONT_INVERT] */
        /* JADX WARN: Code duplicated, block: B:19:0x0039  */
        /* JADX WARN: Code duplicated, block: B:21:0x0043  */
        /* JADX WARN: Code duplicated, block: B:22:0x004e  */
        /* JADX WARN: Code duplicated, block: B:24:0x0054  */
        /* JADX WARN: Code duplicated, block: B:27:0x005c  */
        /* JADX WARN: Code duplicated, block: B:29:0x005f  */
        /* JADX WARN: Code duplicated, block: B:67:0x014a  */
        /* JADX WARN: Code duplicated, block: B:73:0x0176  */
        /* JADX WARN: Code duplicated, block: B:75:0x017c  */
        /* JADX WARN: Code duplicated, block: B:84:0x01a1  */
        /* JADX WARN: Code duplicated, block: B:85:0x01af  */
        /* JADX WARN: Code duplicated, block: B:87:0x01b7  */
        /* JADX WARN: Code duplicated, block: B:88:0x01c5  */
        /* JADX WARN: Code duplicated, block: B:91:0x01cc A[ADDED_TO_REGION] */
        /* JADX WARN: Code duplicated, block: B:93:0x01cf  */
        /* JADX INFO: renamed from: I */
        AbstractC3817D m17017I(int i10, boolean z10, long j10) {
            AbstractC3817D abstractC3817DM16825c;
            boolean z11;
            AbstractC3817D abstractC3817D;
            boolean z12;
            boolean zM17006H;
            ViewGroup.LayoutParams layoutParams;
            C3834q c3834q;
            int iM17193m;
            RecyclerView recyclerViewM16635V;
            if (i10 < 0 || i10 >= RecyclerView.this.f15205n0.m16749b()) {
                throw new IndexOutOfBoundsException("Invalid item position " + i10 + "(" + i10 + "). Item count:" + RecyclerView.this.f15205n0.m16749b() + RecyclerView.this.m16685P());
            }
            if (RecyclerView.this.f15205n0.m16752e()) {
                abstractC3817DM16825c = m17028h(i10);
                if (abstractC3817DM16825c != null) {
                    z11 = true;
                }
                if (abstractC3817DM16825c == null && (abstractC3817DM16825c = m17033m(i10, z10)) != null) {
                    if (m17020L(abstractC3817DM16825c)) {
                        z11 = true;
                    } else {
                        if (!z10) {
                            abstractC3817DM16825c.m16775b(4);
                            if (abstractC3817DM16825c.m16795w()) {
                                RecyclerView.this.removeDetachedView(abstractC3817DM16825c.f15255a, false);
                                abstractC3817DM16825c.m16772K();
                            } else if (abstractC3817DM16825c.m16773L()) {
                                abstractC3817DM16825c.m16778e();
                            }
                            m17012C(abstractC3817DM16825c);
                        }
                        abstractC3817DM16825c = null;
                    }
                }
                if (abstractC3817DM16825c == null) {
                    iM17193m = RecyclerView.this.f15190d.m17193m(i10);
                    if (iM17193m >= 0 || iM17193m >= RecyclerView.this.f15212r.mo16826d()) {
                        throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM17193m + ").state:" + RecyclerView.this.f15205n0.m16749b() + RecyclerView.this.m16685P());
                    }
                    int iM16828f = RecyclerView.this.f15212r.m16828f(iM17193m);
                    if (RecyclerView.this.f15212r.m16830h() && (abstractC3817DM16825c = m17032l(RecyclerView.this.f15212r.mo16827e(iM17193m), iM16828f, z10)) != null) {
                        abstractC3817DM16825c.f15257c = iM17193m;
                        z11 = true;
                    }
                    if (abstractC3817DM16825c == null) {
                        AbstractC3817D abstractC3817DM17000f = m17029i().m17000f(iM16828f);
                        if (abstractC3817DM17000f != null) {
                            abstractC3817DM17000f.m16765D();
                            if (RecyclerView.f15147H0) {
                                m17009r(abstractC3817DM17000f);
                            }
                        }
                        abstractC3817DM16825c = abstractC3817DM17000f;
                    }
                    if (abstractC3817DM16825c == null) {
                        long nanoTime = RecyclerView.this.getNanoTime();
                        if (j10 != Long.MAX_VALUE && !this.f15338g.m17005l(iM16828f, nanoTime, j10)) {
                            return null;
                        }
                        RecyclerView recyclerView = RecyclerView.this;
                        abstractC3817DM16825c = recyclerView.f15212r.m16825c(recyclerView, iM16828f);
                        if (RecyclerView.f15150K0 && (recyclerViewM16635V = RecyclerView.m16635V(abstractC3817DM16825c.f15255a)) != null) {
                            abstractC3817DM16825c.f15256b = new WeakReference(recyclerViewM16635V);
                        }
                        this.f15338g.m16999e(iM16828f, RecyclerView.this.getNanoTime() - nanoTime);
                    }
                }
                abstractC3817D = abstractC3817DM16825c;
                z12 = z11;
                if (z12 && !RecyclerView.this.f15205n0.m16752e() && abstractC3817D.m16788p(8192)) {
                    abstractC3817D.m16767F(0, 8192);
                    if (RecyclerView.this.f15205n0.f15240k) {
                        int iM16845e = AbstractC3830m.m16845e(abstractC3817D) | 4096;
                        RecyclerView recyclerView2 = RecyclerView.this;
                        RecyclerView.this.m16689R0(abstractC3817D, recyclerView2.f15179S.m16864t(recyclerView2.f15205n0, abstractC3817D, iM16845e, abstractC3817D.m16787o()));
                    }
                }
                if (RecyclerView.this.f15205n0.m16752e() || !abstractC3817D.m16791s()) {
                    if (abstractC3817D.m16791s() || abstractC3817D.m16798z() || abstractC3817D.m16792t()) {
                        zM17006H = m17006H(abstractC3817D, RecyclerView.this.f15190d.m17193m(i10), i10, j10);
                    }
                    layoutParams = abstractC3817D.f15255a.getLayoutParams();
                    if (layoutParams == null) {
                        c3834q = (C3834q) RecyclerView.this.generateDefaultLayoutParams();
                        abstractC3817D.f15255a.setLayoutParams(c3834q);
                    } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                        c3834q = (C3834q) layoutParams;
                    } else {
                        c3834q = (C3834q) RecyclerView.this.generateLayoutParams(layoutParams);
                        abstractC3817D.f15255a.setLayoutParams(c3834q);
                    }
                    c3834q.f15322a = abstractC3817D;
                    c3834q.f15325d = !z12 && zM17006H;
                    return abstractC3817D;
                }
                abstractC3817D.f15261g = i10;
                zM17006H = false;
                layoutParams = abstractC3817D.f15255a.getLayoutParams();
                if (layoutParams == null) {
                    c3834q = (C3834q) RecyclerView.this.generateDefaultLayoutParams();
                    abstractC3817D.f15255a.setLayoutParams(c3834q);
                } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                    c3834q = (C3834q) RecyclerView.this.generateLayoutParams(layoutParams);
                    abstractC3817D.f15255a.setLayoutParams(c3834q);
                } else {
                    c3834q = (C3834q) layoutParams;
                }
                c3834q.f15322a = abstractC3817D;
                c3834q.f15325d = !z12 && zM17006H;
                return abstractC3817D;
            }
            abstractC3817DM16825c = null;
            z11 = false;
            if (abstractC3817DM16825c == null) {
                if (m17020L(abstractC3817DM16825c)) {
                    if (!z10) {
                        abstractC3817DM16825c.m16775b(4);
                        if (abstractC3817DM16825c.m16795w()) {
                            RecyclerView.this.removeDetachedView(abstractC3817DM16825c.f15255a, false);
                            abstractC3817DM16825c.m16772K();
                        } else if (abstractC3817DM16825c.m16773L()) {
                            abstractC3817DM16825c.m16778e();
                        }
                        m17012C(abstractC3817DM16825c);
                    }
                    abstractC3817DM16825c = null;
                } else {
                    z11 = true;
                }
            }
            if (abstractC3817DM16825c == null) {
                iM17193m = RecyclerView.this.f15190d.m17193m(i10);
                if (iM17193m >= 0) {
                }
                throw new IndexOutOfBoundsException("Inconsistency detected. Invalid item position " + i10 + "(offset:" + iM17193m + ").state:" + RecyclerView.this.f15205n0.m16749b() + RecyclerView.this.m16685P());
            }
            abstractC3817D = abstractC3817DM16825c;
            z12 = z11;
            if (z12) {
                abstractC3817D.m16767F(0, 8192);
                if (RecyclerView.this.f15205n0.f15240k) {
                    int iM16845e2 = AbstractC3830m.m16845e(abstractC3817D) | 4096;
                    RecyclerView recyclerView3 = RecyclerView.this;
                    RecyclerView.this.m16689R0(abstractC3817D, recyclerView3.f15179S.m16864t(recyclerView3.f15205n0, abstractC3817D, iM16845e2, abstractC3817D.m16787o()));
                }
            }
            if (RecyclerView.this.f15205n0.m16752e()) {
                if (abstractC3817D.m16791s()) {
                }
                zM17006H = m17006H(abstractC3817D, RecyclerView.this.f15190d.m17193m(i10), i10, j10);
            } else {
                if (abstractC3817D.m16791s()) {
                }
                zM17006H = m17006H(abstractC3817D, RecyclerView.this.f15190d.m17193m(i10), i10, j10);
            }
            layoutParams = abstractC3817D.f15255a.getLayoutParams();
            if (layoutParams == null) {
                c3834q = (C3834q) RecyclerView.this.generateDefaultLayoutParams();
                abstractC3817D.f15255a.setLayoutParams(c3834q);
            } else if (RecyclerView.this.checkLayoutParams(layoutParams)) {
                c3834q = (C3834q) RecyclerView.this.generateLayoutParams(layoutParams);
                abstractC3817D.f15255a.setLayoutParams(c3834q);
            } else {
                c3834q = (C3834q) layoutParams;
            }
            c3834q.f15322a = abstractC3817D;
            c3834q.f15325d = !z12 && zM17006H;
            return abstractC3817D;
        }

        /* JADX INFO: renamed from: J */
        void m17018J(AbstractC3817D abstractC3817D) {
            if (abstractC3817D.f15269o) {
                this.f15333b.remove(abstractC3817D);
            } else {
                this.f15332a.remove(abstractC3817D);
            }
            abstractC3817D.f15268n = null;
            abstractC3817D.f15269o = false;
            abstractC3817D.m16778e();
        }

        /* JADX INFO: renamed from: K */
        void m17019K() {
            AbstractC3833p abstractC3833p = RecyclerView.this.f15214s;
            this.f15337f = this.f15336e + (abstractC3833p != null ? abstractC3833p.f15310m : 0);
            for (int size = this.f15334c.size() - 1; size >= 0 && this.f15334c.size() > this.f15337f; size--) {
                m17010A(size);
            }
        }

        /* JADX INFO: renamed from: L */
        boolean m17020L(AbstractC3817D abstractC3817D) {
            if (abstractC3817D.m16794v()) {
                return RecyclerView.this.f15205n0.m16752e();
            }
            int i10 = abstractC3817D.f15257c;
            if (i10 >= 0 && i10 < RecyclerView.this.f15212r.mo16826d()) {
                if (RecyclerView.this.f15205n0.m16752e() || RecyclerView.this.f15212r.m16828f(abstractC3817D.f15257c) == abstractC3817D.m16784l()) {
                    return !RecyclerView.this.f15212r.m16830h() || abstractC3817D.m16783k() == RecyclerView.this.f15212r.mo16827e(abstractC3817D.f15257c);
                }
                return false;
            }
            throw new IndexOutOfBoundsException("Inconsistency detected. Invalid view holder adapter position" + abstractC3817D + RecyclerView.this.m16685P());
        }

        /* JADX INFO: renamed from: M */
        void m17021M(int i10, int i11) {
            int i12;
            int i13 = i11 + i10;
            for (int size = this.f15334c.size() - 1; size >= 0; size--) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15334c.get(size);
                if (abstractC3817D != null && (i12 = abstractC3817D.f15257c) >= i10 && i12 < i13) {
                    abstractC3817D.m16775b(2);
                    m17010A(size);
                }
            }
        }

        /* JADX INFO: renamed from: a */
        void m17022a(AbstractC3817D abstractC3817D, boolean z10) {
            RecyclerView.m16657r(abstractC3817D);
            View view = abstractC3817D.f15255a;
            C3860k c3860k = RecyclerView.this.f15219u0;
            if (c3860k != null) {
                C1622a c1622aM17329n = c3860k.m17329n();
                AbstractC1618W.m6104i0(view, c1622aM17329n instanceof C3860k.a ? ((C3860k.a) c1622aM17329n).m17331n(view) : null);
            }
            if (z10) {
                m17027g(abstractC3817D);
            }
            abstractC3817D.f15273s = null;
            abstractC3817D.f15272r = null;
            m17029i().m17002i(abstractC3817D);
        }

        /* JADX INFO: renamed from: c */
        public void m17023c() {
            this.f15332a.clear();
            m17044z();
        }

        /* JADX INFO: renamed from: d */
        void m17024d() {
            int size = this.f15334c.size();
            for (int i10 = 0; i10 < size; i10++) {
                ((AbstractC3817D) this.f15334c.get(i10)).m16776c();
            }
            int size2 = this.f15332a.size();
            for (int i11 = 0; i11 < size2; i11++) {
                ((AbstractC3817D) this.f15332a.get(i11)).m16776c();
            }
            ArrayList arrayList = this.f15333b;
            if (arrayList != null) {
                int size3 = arrayList.size();
                for (int i12 = 0; i12 < size3; i12++) {
                    ((AbstractC3817D) this.f15333b.get(i12)).m16776c();
                }
            }
        }

        /* JADX INFO: renamed from: e */
        void m17025e() {
            this.f15332a.clear();
            ArrayList arrayList = this.f15333b;
            if (arrayList != null) {
                arrayList.clear();
            }
        }

        /* JADX INFO: renamed from: f */
        public int m17026f(int i10) {
            if (i10 >= 0 && i10 < RecyclerView.this.f15205n0.m16749b()) {
                return !RecyclerView.this.f15205n0.m16752e() ? i10 : RecyclerView.this.f15190d.m17193m(i10);
            }
            throw new IndexOutOfBoundsException("invalid position " + i10 + ". State item count is " + RecyclerView.this.f15205n0.m16749b() + RecyclerView.this.m16685P());
        }

        /* JADX INFO: renamed from: g */
        void m17027g(AbstractC3817D abstractC3817D) {
            RecyclerView.this.getClass();
            if (RecyclerView.this.f15216t.size() > 0) {
                AbstractC3267b.m12643a(RecyclerView.this.f15216t.get(0));
                throw null;
            }
            AbstractC3825h abstractC3825h = RecyclerView.this.f15212r;
            if (abstractC3825h != null) {
                abstractC3825h.m16839q(abstractC3817D);
            }
            RecyclerView recyclerView = RecyclerView.this;
            if (recyclerView.f15205n0 != null) {
                recyclerView.f15194f.m17380q(abstractC3817D);
            }
        }

        /* JADX INFO: renamed from: h */
        AbstractC3817D m17028h(int i10) {
            int size;
            int iM17193m;
            ArrayList arrayList = this.f15333b;
            if (arrayList != null && (size = arrayList.size()) != 0) {
                for (int i11 = 0; i11 < size; i11++) {
                    AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15333b.get(i11);
                    if (!abstractC3817D.m16773L() && abstractC3817D.m16785m() == i10) {
                        abstractC3817D.m16775b(32);
                        return abstractC3817D;
                    }
                }
                if (RecyclerView.this.f15212r.m16830h() && (iM17193m = RecyclerView.this.f15190d.m17193m(i10)) > 0 && iM17193m < RecyclerView.this.f15212r.mo16826d()) {
                    long jMo16827e = RecyclerView.this.f15212r.mo16827e(iM17193m);
                    for (int i12 = 0; i12 < size; i12++) {
                        AbstractC3817D abstractC3817D2 = (AbstractC3817D) this.f15333b.get(i12);
                        if (!abstractC3817D2.m16773L() && abstractC3817D2.m16783k() == jMo16827e) {
                            abstractC3817D2.m16775b(32);
                            return abstractC3817D2;
                        }
                    }
                }
            }
            return null;
        }

        /* JADX INFO: renamed from: i */
        C3838u m17029i() {
            if (this.f15338g == null) {
                this.f15338g = new C3838u();
            }
            return this.f15338g;
        }

        /* JADX INFO: renamed from: j */
        int m17030j() {
            return this.f15332a.size();
        }

        /* JADX INFO: renamed from: k */
        public List m17031k() {
            return this.f15335d;
        }

        /* JADX INFO: renamed from: l */
        AbstractC3817D m17032l(long j10, int i10, boolean z10) {
            for (int size = this.f15332a.size() - 1; size >= 0; size--) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15332a.get(size);
                if (abstractC3817D.m16783k() == j10 && !abstractC3817D.m16773L()) {
                    if (i10 == abstractC3817D.m16784l()) {
                        abstractC3817D.m16775b(32);
                        if (abstractC3817D.m16794v() && !RecyclerView.this.f15205n0.m16752e()) {
                            abstractC3817D.m16767F(2, 14);
                        }
                        return abstractC3817D;
                    }
                    if (!z10) {
                        this.f15332a.remove(size);
                        RecyclerView.this.removeDetachedView(abstractC3817D.f15255a, false);
                        m17043y(abstractC3817D.f15255a);
                    }
                }
            }
            int size2 = this.f15334c.size();
            while (true) {
                size2--;
                if (size2 < 0) {
                    return null;
                }
                AbstractC3817D abstractC3817D2 = (AbstractC3817D) this.f15334c.get(size2);
                if (abstractC3817D2.m16783k() == j10 && !abstractC3817D2.m16790r()) {
                    if (i10 == abstractC3817D2.m16784l()) {
                        if (!z10) {
                            this.f15334c.remove(size2);
                        }
                        return abstractC3817D2;
                    }
                    if (!z10) {
                        m17010A(size2);
                        return null;
                    }
                }
            }
        }

        /* JADX INFO: renamed from: m */
        AbstractC3817D m17033m(int i10, boolean z10) {
            View viewM17209e;
            int size = this.f15332a.size();
            for (int i11 = 0; i11 < size; i11++) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15332a.get(i11);
                if (!abstractC3817D.m16773L() && abstractC3817D.m16785m() == i10 && !abstractC3817D.m16792t() && (RecyclerView.this.f15205n0.f15237h || !abstractC3817D.m16794v())) {
                    abstractC3817D.m16775b(32);
                    return abstractC3817D;
                }
            }
            if (z10 || (viewM17209e = RecyclerView.this.f15192e.m17209e(i10)) == null) {
                int size2 = this.f15334c.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    AbstractC3817D abstractC3817D2 = (AbstractC3817D) this.f15334c.get(i12);
                    if (!abstractC3817D2.m16792t() && abstractC3817D2.m16785m() == i10 && !abstractC3817D2.m16790r()) {
                        if (!z10) {
                            this.f15334c.remove(i12);
                        }
                        return abstractC3817D2;
                    }
                }
                return null;
            }
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(viewM17209e);
            RecyclerView.this.f15192e.m17221s(viewM17209e);
            int iM17215m = RecyclerView.this.f15192e.m17215m(viewM17209e);
            if (iM17215m != -1) {
                RecyclerView.this.f15192e.m17208d(iM17215m);
                m17013D(viewM17209e);
                abstractC3817DM16645f0.m16775b(8224);
                return abstractC3817DM16645f0;
            }
            throw new IllegalStateException("layout index should not be -1 after unhiding a view:" + abstractC3817DM16645f0 + RecyclerView.this.m16685P());
        }

        /* JADX INFO: renamed from: n */
        View m17034n(int i10) {
            return ((AbstractC3817D) this.f15332a.get(i10)).f15255a;
        }

        /* JADX INFO: renamed from: o */
        public View m17035o(int i10) {
            return m17036p(i10, false);
        }

        /* JADX INFO: renamed from: p */
        View m17036p(int i10, boolean z10) {
            return m17017I(i10, z10, Long.MAX_VALUE).f15255a;
        }

        /* JADX INFO: renamed from: s */
        void m17037s() {
            int size = this.f15334c.size();
            for (int i10 = 0; i10 < size; i10++) {
                C3834q c3834q = (C3834q) ((AbstractC3817D) this.f15334c.get(i10)).f15255a.getLayoutParams();
                if (c3834q != null) {
                    c3834q.f15324c = true;
                }
            }
        }

        /* JADX INFO: renamed from: t */
        void m17038t() {
            int size = this.f15334c.size();
            for (int i10 = 0; i10 < size; i10++) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15334c.get(i10);
                if (abstractC3817D != null) {
                    abstractC3817D.m16775b(6);
                    abstractC3817D.m16774a(null);
                }
            }
            AbstractC3825h abstractC3825h = RecyclerView.this.f15212r;
            if (abstractC3825h == null || !abstractC3825h.m16830h()) {
                m17044z();
            }
        }

        /* JADX INFO: renamed from: u */
        void m17039u(int i10, int i11) {
            int size = this.f15334c.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15334c.get(i12);
                if (abstractC3817D != null && abstractC3817D.f15257c >= i10) {
                    abstractC3817D.m16762A(i11, false);
                }
            }
        }

        /* JADX INFO: renamed from: v */
        void m17040v(int i10, int i11) {
            int i12;
            int i13;
            int i14;
            int i15;
            if (i10 < i11) {
                i12 = -1;
                i14 = i10;
                i13 = i11;
            } else {
                i12 = 1;
                i13 = i10;
                i14 = i11;
            }
            int size = this.f15334c.size();
            for (int i16 = 0; i16 < size; i16++) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15334c.get(i16);
                if (abstractC3817D != null && (i15 = abstractC3817D.f15257c) >= i14 && i15 <= i13) {
                    if (i15 == i10) {
                        abstractC3817D.m16762A(i11 - i10, false);
                    } else {
                        abstractC3817D.m16762A(i12, false);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: w */
        void m17041w(int i10, int i11, boolean z10) {
            int i12 = i10 + i11;
            for (int size = this.f15334c.size() - 1; size >= 0; size--) {
                AbstractC3817D abstractC3817D = (AbstractC3817D) this.f15334c.get(size);
                if (abstractC3817D != null) {
                    int i13 = abstractC3817D.f15257c;
                    if (i13 >= i12) {
                        abstractC3817D.m16762A(-i11, z10);
                    } else if (i13 >= i10) {
                        abstractC3817D.m16775b(8);
                        m17010A(size);
                    }
                }
            }
        }

        /* JADX INFO: renamed from: x */
        void m17042x(AbstractC3825h abstractC3825h, AbstractC3825h abstractC3825h2, boolean z10) {
            m17023c();
            m17029i().m17001h(abstractC3825h, abstractC3825h2, z10);
        }

        /* JADX INFO: renamed from: y */
        void m17043y(View view) {
            AbstractC3817D abstractC3817DM16645f0 = RecyclerView.m16645f0(view);
            abstractC3817DM16645f0.f15268n = null;
            abstractC3817DM16645f0.f15269o = false;
            abstractC3817DM16645f0.m16778e();
            m17012C(abstractC3817DM16645f0);
        }

        /* JADX INFO: renamed from: z */
        void m17044z() {
            for (int size = this.f15334c.size() - 1; size >= 0; size--) {
                m17010A(size);
            }
            this.f15334c.clear();
            if (RecyclerView.f15150K0) {
                RecyclerView.this.f15203m0.m17275b();
            }
        }

        /* JADX INFO: renamed from: F */
        void m17015F(AbstractC3815B abstractC3815B) {
        }
    }

    /* JADX INFO: renamed from: E0 */
    public void m16668E0(View view) {
    }

    /* JADX INFO: renamed from: F0 */
    public void m16670F0(View view) {
    }

    /* JADX INFO: renamed from: K0 */
    public void m16678K0(int i10) {
    }

    @Deprecated
    public void setRecyclerListener(InterfaceC3840w interfaceC3840w) {
    }
}
